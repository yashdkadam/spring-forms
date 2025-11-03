package com.yashdkadam.forms.controller;

import com.yashdkadam.forms.constants.FormConstants;
import com.yashdkadam.forms.dto.ResponseColumnBodyDto;
import com.yashdkadam.forms.dto.ResponseDto;
import com.yashdkadam.forms.dto.ResponseRowBodyDto;
import com.yashdkadam.forms.dto.ResponseTableBodyDto;
import com.yashdkadam.forms.service.IFormService;
import org.hibernate.mapping.Any;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@CrossOrigin
@RequestMapping(path="/api", produces={MediaType.APPLICATION_JSON_VALUE})
public class FormController {
    private final IFormService iFormService;


    @Autowired
    public FormController(IFormService iFormService) {
        this.iFormService = iFormService;
    }

    @PostMapping("/form/create")
    public ResponseEntity<ResponseDto> createFormTable(@RequestBody ResponseTableBodyDto responseTableBodyDto){
        iFormService.createFormTable(responseTableBodyDto.getFormName());
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ResponseDto(FormConstants.STATUS_201, FormConstants.MESSAGE_201));
    }

    @DeleteMapping("/form/delete")
    public ResponseEntity<ResponseDto> deleteFormTable(@RequestBody ResponseTableBodyDto responseTableBodyDto){
        iFormService.deleteFormTable(responseTableBodyDto.getFormName());
        return ResponseEntity.status(HttpStatus.ACCEPTED)
                .body(new ResponseDto(FormConstants.STATUS_200, FormConstants.MESSAGE_200));
    }

    @PostMapping("/column/create")
    public ResponseEntity<ResponseDto> createFormTableColumn(@RequestBody ResponseColumnBodyDto responseColumnBodyDto){
        iFormService.createFormTableColumn(responseColumnBodyDto.getFormName(), responseColumnBodyDto.getColumnName(), responseColumnBodyDto.getDatatype());
        return ResponseEntity.status(HttpStatus.ACCEPTED)
                .body(new ResponseDto(FormConstants.STATUS_200, FormConstants.MESSAGE_200));
    }

    @DeleteMapping("/column/delete")
    public ResponseEntity<ResponseDto> deleteFormTableColumn(@RequestBody ResponseColumnBodyDto responseColumnBodyDto){
        iFormService.deleteFormTableColumn(responseColumnBodyDto.getFormName(), responseColumnBodyDto.getColumnName());
        return ResponseEntity.status(HttpStatus.ACCEPTED)
                .body(new ResponseDto(FormConstants.STATUS_200, FormConstants.MESSAGE_200));
    }

    @PostMapping("/form/addData/{formName}")
    public ResponseEntity<ResponseDto> addFormTableData(@RequestBody Map<String, String> data, @RequestParam String formName){
        System.out.println(data);
        Map<String, String> m = new HashMap<>();

        for (Map.Entry<String, String> entry : data.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }

        data.remove("formName");
        iFormService.addFormTableData(formName, data);
        return ResponseEntity.status(HttpStatus.ACCEPTED)
                .body(new ResponseDto(FormConstants.STATUS_200, FormConstants.MESSAGE_200));
    }

    @DeleteMapping("/form/deleteData")
    public ResponseEntity<ResponseDto> deleteFormTableData(@RequestBody ResponseRowBodyDto responseRowBodyDto){
        iFormService.deleteFormTableData(responseRowBodyDto.getFormName(), responseRowBodyDto.getId());
        return ResponseEntity.status(HttpStatus.ACCEPTED)
                .body(new ResponseDto(FormConstants.STATUS_200, FormConstants.MESSAGE_200));
    }

    @GetMapping("/form/emails/{formName}")
    public ResponseEntity<ResponseDto> getFormEmails(@RequestParam String formName){
        List<String> list = iFormService.getAllEmails(formName);
        ResponseDto response = new ResponseDto("Emails fetched successfully", list);
        return ResponseEntity.status(HttpStatus.ACCEPTED)
                .body(response);
    }

    @GetMapping("/forms/all")
    public ResponseEntity<ResponseDto> getFormsList(){
        List<String> list = iFormService.getAllForms();
        ResponseDto response = new ResponseDto("Forms fetched successfully", list);
        return ResponseEntity.status(HttpStatus.ACCEPTED)
                .body(response);
    }

    @GetMapping("/columns/{formName}")
    public ResponseEntity<Map<String, Object>> getFormColumns(@PathVariable String formName) {
        List<ResponseColumnBodyDto> columns = iFormService.getFormColumns(formName);

        Map<String, Object> response = new HashMap<>();
        response.put("statusCode", "Columns fetched successfully");
        response.put("statusMsg", columns);

        return ResponseEntity.status(HttpStatus.ACCEPTED).body(response);
    }
}
