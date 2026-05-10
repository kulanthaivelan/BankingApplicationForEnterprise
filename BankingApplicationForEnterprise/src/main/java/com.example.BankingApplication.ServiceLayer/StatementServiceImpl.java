package com.example.BankingApplication.ServiceLayer;

import com.example.BankingApplication.Entity.Account;
import com.example.BankingApplication.Entity.TransactionProcess;
import com.example.BankingApplication.Entity.TransactionType;
import com.example.BankingApplication.Repositories.AccountRepository;
import com.example.BankingApplication.Repositories.TransactionProcessRepository;
import com.itextpdf.kernel.pdf.PdfDocument;

import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.layout.element.Paragraph;
import com.itextpdf.layout.element.Table;
import com.itextpdf.layout.properties.UnitValue;
import org.springframework.beans.factory.annotation.Autowired;
import java.io.ByteArrayOutputStream;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import com.itextpdf.layout.Document;          // <- THIS is the right Document
import org.springframework.stereotype.Service;

@Service
public class StatementServiceImpl implements StatementService{
    @Autowired
    private TransactionProcessRepository transactionRepo;
    @Autowired
    private AccountRepository accountRepo;
    @Override
    public byte[] generateStatement(Long accountId, LocalDate startDate, LocalDate endDate) {
        Account account=accountRepo.findById(accountId).orElseThrow(()->new RuntimeException("Account not found"));
        List<TransactionProcess> transactions=transactionRepo.findStatementTransactions(accountId,startDate.atStartOfDay(),endDate.atTime(LocalTime.MAX));
        return generatePdfStatements(account,transactions,startDate,endDate);
    }

//    private byte[] generatePdfStatements
//            (Account account,
//             List<TransactionProcess> transactions,
//             LocalDate startDate,
//             LocalDate endDate) {
//            try{
//                ByteArrayOutputStream outputStream=new ByteArrayOutputStream();
//                PdfWriter writer=new PdfWriter(outputStream);
//                PdfDocument pdfDocumentDetails=new PdfDocument(writer);
//                Document documentDetails=new Document(pdfDocumentDetails);
//                documentDetails.add(new Paragraph("BANK ACCOUNT STATEMENT").setBold().setFontSize(18));
//                documentDetails.add(new Paragraph("------------------------"));
//                documentDetails.add(new Paragraph("Account Number: "+account.getAccountNumber()));
//                documentDetails.add(new Paragraph("Statement period: "+startDate+" to "+endDate));
//                documentDetails.add(new Paragraph(" "));
//                Table TableContents=new Table(5);
//                TableContents.addHeaderCell("Date");
//                TableContents.addHeaderCell("Type");
//                TableContents.addHeaderCell("Flow");
//                TableContents.addHeaderCell("Amount");
//                TableContents.addHeaderCell("Status");
//                for(TransactionProcess transProcess:transactions){
//                    TableContents.addCell(transProcess.getTimeStamp().toString());
//                    TableContents.addCell(transProcess.getTransactiontype().toString());
////                    if(transProcess.getDestinationAccount()!=null && transProcess.getDestinationAccount().getId().equals(account.getId())){
////                        TableContents.addCell("CREDIT");
////                    }
////                    else{
////                        TableContents.addCell("DEBIT");
////                    }
//                    if (transProcess.getTransactiontype() == TransactionType.DEPOSIT) {
//
//                        TableContents.addCell("CREDIT");
//
//                    } else if (transProcess.getTransactiontype() == TransactionType.WITHDRAW) {
//
//                        TableContents.addCell("DEBIT");
//
//                    } else if (transProcess.getTransactiontype() == TransactionType.TRANSFER) {
//
//                        if (transProcess.getDestinationAccount() != null
//                                &&
//                                transProcess.getDestinationAccount()
//                                        .getId()
//                                        .equals(account.getId())) {
//
//                            TableContents.addCell("CREDIT");
//
//                        } else {
//
//                            TableContents.addCell("DEBIT");
//                        }
//                    }
//                    TableContents.addCell(String.valueOf(transProcess.getAmount()));
//                    TableContents.addCell(transProcess.getStatus().toString());
//                }
//                documentDetails.add(TableContents);
//                documentDetails.close();
//                return outputStream.toByteArray();
//            }
//            catch(Exception e){
//                throw new RuntimeException("PDF Generation failed: ", e);
//            }
//
//    }
private byte[] generatePdfStatements(
        Account account,
        List<TransactionProcess> transactions,
        LocalDate startDate,
        LocalDate endDate) {

    try {

        ByteArrayOutputStream out =
                new ByteArrayOutputStream();

        PdfWriter writer = new PdfWriter(out);

        PdfDocument pdfDocument =
                new PdfDocument(writer);

        Document document =
                new Document(pdfDocument);

        // TITLE
        Paragraph title = new Paragraph(
                "BANK ACCOUNT STATEMENT")
                .setBold()
                .setFontSize(20);

        document.add(title);

        document.add(new Paragraph("\n"));

        // ACCOUNT DETAILS
        document.add(new Paragraph(
                "Account Number : "
                        + account.getAccountNumber()));

        document.add(new Paragraph(
                "Account Holder : "
                        + account.getUser().getName()));

        document.add(new Paragraph(
                "Statement Period : "
                        + startDate
                        + " to "
                        + endDate));

        document.add(new Paragraph("\n"));

        // TABLE
        Table table = new Table(
                UnitValue.createPercentArray(
                        new float[]{4, 3, 3, 3, 3}))
                .useAllAvailableWidth();

        // HEADER
        table.addHeaderCell("Date");
        table.addHeaderCell("Type");
        table.addHeaderCell("Flow");
        table.addHeaderCell("Amount");
        table.addHeaderCell("Status");

        // TRANSACTION ROWS
        for (TransactionProcess tx : transactions) {

            table.addCell(
                    tx.getTimeStamp().toString());

            table.addCell(
                    tx.getTransactiontype().toString());

            // FLOW LOGIC
            if (tx.getTransactiontype()
                    == TransactionType.DEPOSIT) {

                table.addCell("CREDIT");

            } else if (tx.getTransactiontype()
                    == TransactionType.WITHDRAW) {

                table.addCell("DEBIT");

            } else if (tx.getTransactiontype()
                    == TransactionType.TRANSFER) {

                if (tx.getDestinationAccount() != null
                        &&
                        tx.getDestinationAccount()
                                .getId()
                                .equals(account.getId())) {

                    table.addCell("CREDIT");

                } else {

                    table.addCell("DEBIT");
                }
            }

            table.addCell(
                    String.valueOf(tx.getAmount()));

            table.addCell(
                    tx.getStatus().toString());
        }

        document.add(table);

        document.close();

        return out.toByteArray();

    } catch (Exception e) {

        throw new RuntimeException(
                "PDF generation failed", e);
    }
}
}
