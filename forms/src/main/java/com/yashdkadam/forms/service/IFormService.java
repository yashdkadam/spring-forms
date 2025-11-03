package com.yashdkadam.forms.service;

import com.yashdkadam.forms.dto.ResponseColumnBodyDto;

import java.util.List;
import java.util.Map;

public interface IFormService {
    // create table
    public void createFormTable(String formName);

    // delete table
    public boolean deleteFormTable(String formName);

    // create column
    public void createFormTableColumn(String formName, String columnName, String datatype);

    // delete column
    public void deleteFormTableColumn(String formName, String columnName);

    // add data to table
    void addFormTableData(String formName, Map<String, String> rowData);

    // delete row
    public boolean deleteFormTableData(String formName, Long id);

    public List<String> getAllEmails(String formName);

    public List<String> getAllForms();

    public List<ResponseColumnBodyDto> getFormColumns(String formName);
}
