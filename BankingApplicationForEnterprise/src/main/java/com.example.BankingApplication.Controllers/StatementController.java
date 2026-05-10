package com.example.BankingApplication.Controllers;

import com.example.BankingApplication.ServiceLayer.StatementService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;

@RestController
@RequestMapping("/api/statements")
public class StatementController {
    @Autowired
    private StatementService statementService;

@GetMapping("/download")
    public ResponseEntity<byte[]> downloadStatement(@RequestParam Long accountId, @RequestParam @DateTimeFormat(iso=DateTimeFormat.ISO.DATE)LocalDate startDate,@RequestParam @DateTimeFormat(iso=DateTimeFormat.ISO.DATE)LocalDate endDate){
        byte[] pdfDetails=statementService.generateStatement(accountId,startDate,endDate);
        return ResponseEntity.ok().header(HttpHeaders.CONTENT_DISPOSITION,"attachment; ,filename=statement.pdf").contentType(MediaType.APPLICATION_PDF).body(pdfDetails);

}


}
