package com.yashdkadam.forms.service.impl;

import com.yashdkadam.forms.dto.ResponseColumnBodyDto;
import com.yashdkadam.forms.service.IFormService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class FormServiceImpl implements IFormService {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Override
    public void createFormTable(String formName) {
        StringBuilder sql = new StringBuilder("CREATE TABLE IF NOT EXISTS " + formName + " (");
        sql.append("id INT AUTO_INCREMENT PRIMARY KEY");
        sql.append(");");


        jdbcTemplate.execute(sql.toString());
    }

    @Override
    public boolean deleteFormTable(String formName) {
        StringBuilder sql = new StringBuilder("DROP TABLE IF EXISTS " + formName + ";");
        jdbcTemplate.execute(sql.toString());
        return true;
    }

    @Override
    public void createFormTableColumn(String formName, String columnName, String datatype) {
        String sql = "ALTER TABLE " + formName + " ADD COLUMN " + columnName + " " + datatype + ";";
        jdbcTemplate.execute(sql);
    }

    @Override
    public void deleteFormTableColumn(String formName, String columnName) {
        String sql = "ALTER TABLE " + formName + " DROP COLUMN " + columnName + ";";
        jdbcTemplate.execute(sql);
    }

    @Override
    public void addFormTableData(String formName, Map<String, String> rowData) {

        // Build column names and placeholders
        String columns = String.join(", ", rowData.keySet());
        String placeholders = rowData.keySet().stream()
                .map(key -> "?")
                .collect(Collectors.joining(", "));

        // Construct SQL query
        String sql = "INSERT INTO " + formName + " (" + columns + ") VALUES (" + placeholders + ")";
        System.out.println(sql);

        // Execute the query
        jdbcTemplate.update(sql, rowData.values().toArray());
    }

    @Override
    public boolean deleteFormTableData(String formName, Long id) {
        try {
            String sql = "DELETE FROM " + formName + " WHERE id = ?;";
            jdbcTemplate.update(sql, id);
            return true;
        } catch (Exception e) {
            // Log error if needed
            System.out.println(e.toString());
        }
        return false;
    }

    @Override
    public List<String> getAllEmails(String formName) {
        try {
            String sql = "SELECT email FROM " + formName + ";";
            return jdbcTemplate.query(sql, (rs, rowNum) -> rs.getString("email"));
        } catch (Exception e) {
            // Log error if needed
            System.out.println(e.toString());
            return List.of(); // Return empty list in case of error
        }
    }

    @Override
    public List<String> getAllForms() {
        List<String> tableNames = new ArrayList<>();
        try {
            Connection connection = jdbcTemplate.getDataSource().getConnection();
            DatabaseMetaData metaData = connection.getMetaData();

            // H2 user tables are usually in the 'PUBLIC' schema
            ResultSet tables = metaData.getTables(null, "PUBLIC", "%", new String[]{"TABLE"});
            while (tables.next()) {
                String tableName = tables.getString("TABLE_NAME");
                tableNames.add(tableName);
            }

            tables.close();
            connection.close();
        } catch (Exception e) {
            System.out.println("Error fetching table names: " + e.getMessage());
        }

        return tableNames;
    }

    @Override
    public List<ResponseColumnBodyDto> getFormColumns(String formName) {
        List<ResponseColumnBodyDto> columns = new ArrayList<>();
        try {
            Connection connection = jdbcTemplate.getDataSource().getConnection();
            DatabaseMetaData metaData = connection.getMetaData();

            ResultSet rs = metaData.getColumns(null, "PUBLIC", formName, null);
            while (rs.next()) {
                ResponseColumnBodyDto column = new ResponseColumnBodyDto();
                column.setFormName(formName);
                column.setColumnName(rs.getString("COLUMN_NAME"));
                column.setDatatype(rs.getString("TYPE_NAME"));
                columns.add(column);
            }

            rs.close();
            connection.close();
        } catch (Exception e) {
            System.out.println("Error fetching columns for form " + formName + ": " + e.getMessage());
        }

        return columns;
    }
}
