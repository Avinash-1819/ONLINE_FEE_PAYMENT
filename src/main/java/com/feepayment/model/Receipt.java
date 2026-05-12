package com.feepayment.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;

@Document(collection = "receipts")
public class Receipt {

    @Id
    private String id;

    private String paymentId;
    private String receiptNo;
    private Instant issueDate;
    private String pdfLink;

    public Receipt() {
    }

    public Receipt(String paymentId, String receiptNo, Instant issueDate, String pdfLink) {
        this.paymentId = paymentId;
        this.receiptNo = receiptNo;
        this.issueDate = issueDate;
        this.pdfLink = pdfLink;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getPaymentId() {
        return paymentId;
    }

    public void setPaymentId(String paymentId) {
        this.paymentId = paymentId;
    }

    public String getReceiptNo() {
        return receiptNo;
    }

    public void setReceiptNo(String receiptNo) {
        this.receiptNo = receiptNo;
    }

    public Instant getIssueDate() {
        return issueDate;
    }

    public void setIssueDate(Instant issueDate) {
        this.issueDate = issueDate;
    }

    public String getPdfLink() {
        return pdfLink;
    }

    public void setPdfLink(String pdfLink) {
        this.pdfLink = pdfLink;
    }
}

