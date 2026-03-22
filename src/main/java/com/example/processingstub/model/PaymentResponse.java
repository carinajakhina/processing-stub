package com.example.processingstub.model;

import java.util.List;

public class PaymentResponse {
    private String transactionId;
    private String bankBik;
    private String status;
    private List<Contact> contact;

    public String getTransactionId() { return transactionId; }
    public void setTransactionId(String transactionId) { this.transactionId = transactionId; }
    public String getBankBik() { return bankBik; }
    public void setBankBik(String bankBik) { this.bankBik = bankBik; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public List<Contact> getContact() { return contact; }
    public void setContact(List<Contact> contact) { this.contact = contact; }

    public static class Contact {
        private String name;
        private List<String> telecom;

        public String getName() { return name; }
        public void setName(String name) { this.name = name; }
        public List<String> getTelecom() { return telecom; }
        public void setTelecom(List<String> telecom) { this.telecom = telecom; }
    }
}