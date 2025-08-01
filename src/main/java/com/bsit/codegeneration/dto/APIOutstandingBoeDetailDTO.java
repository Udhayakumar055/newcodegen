package com.bsit.codegeneration.dto;

import java.time.LocalDateTime;

public class APIOutstandingBoeDetailDTO {

    private String boeNumber;

    private java.time.LocalDateTime boeDate;

    private String dischargePort;

    private String importAgency;

    private String ieCode;

    private Long invoiceSerialNumber;

    private String invoiceNumber;

    private String invoiceTerm;

    private String supplierName;

    private String supplierAddress;

    private String supplierCountry;

    private String sellerName;

    private String sellerAddress;

    private String sellerCountry;

    private String fobCurrency;

    private Long fobValue;

    private Long utilizedFobValue;

    private String referenceID;

    public String getBoeNumber() {
        return boeNumber;
    }

    public void setBoeNumber(String boeNumber) {
        this.boeNumber = boeNumber;
    }

    public java.time.LocalDateTime getBoeDate() {
        return boeDate;
    }

    public void setBoeDate(java.time.LocalDateTime boeDate) {
        this.boeDate = boeDate;
    }

    public String getDischargePort() {
        return dischargePort;
    }

    public void setDischargePort(String dischargePort) {
        this.dischargePort = dischargePort;
    }

    public String getImportAgency() {
        return importAgency;
    }

    public void setImportAgency(String importAgency) {
        this.importAgency = importAgency;
    }

    public String getIeCode() {
        return ieCode;
    }

    public void setIeCode(String ieCode) {
        this.ieCode = ieCode;
    }

    public Long getInvoiceSerialNumber() {
        return invoiceSerialNumber;
    }

    public void setInvoiceSerialNumber(Long invoiceSerialNumber) {
        this.invoiceSerialNumber = invoiceSerialNumber;
    }

    public String getInvoiceNumber() {
        return invoiceNumber;
    }

    public void setInvoiceNumber(String invoiceNumber) {
        this.invoiceNumber = invoiceNumber;
    }

    public String getInvoiceTerm() {
        return invoiceTerm;
    }

    public void setInvoiceTerm(String invoiceTerm) {
        this.invoiceTerm = invoiceTerm;
    }

    public String getSupplierName() {
        return supplierName;
    }

    public void setSupplierName(String supplierName) {
        this.supplierName = supplierName;
    }

    public String getSupplierAddress() {
        return supplierAddress;
    }

    public void setSupplierAddress(String supplierAddress) {
        this.supplierAddress = supplierAddress;
    }

    public String getSupplierCountry() {
        return supplierCountry;
    }

    public void setSupplierCountry(String supplierCountry) {
        this.supplierCountry = supplierCountry;
    }

    public String getSellerName() {
        return sellerName;
    }

    public void setSellerName(String sellerName) {
        this.sellerName = sellerName;
    }

    public String getSellerAddress() {
        return sellerAddress;
    }

    public void setSellerAddress(String sellerAddress) {
        this.sellerAddress = sellerAddress;
    }

    public String getSellerCountry() {
        return sellerCountry;
    }

    public void setSellerCountry(String sellerCountry) {
        this.sellerCountry = sellerCountry;
    }

    public String getFobCurrency() {
        return fobCurrency;
    }

    public void setFobCurrency(String fobCurrency) {
        this.fobCurrency = fobCurrency;
    }

    public Long getFobValue() {
        return fobValue;
    }

    public void setFobValue(Long fobValue) {
        this.fobValue = fobValue;
    }

    public Long getUtilizedFobValue() {
        return utilizedFobValue;
    }

    public void setUtilizedFobValue(Long utilizedFobValue) {
        this.utilizedFobValue = utilizedFobValue;
    }

    public String getReferenceID() {
        return referenceID;
    }

    public void setReferenceID(String referenceID) {
        this.referenceID = referenceID;
    }

    public static class Builder {

        private APIOutstandingBoeDetailDTO instance = new APIOutstandingBoeDetailDTO();;

        public Builder boeNumber(String boeNumber) {
            instance.setBoeNumber(boeNumber);
            return this;
        }

        public Builder boeDate(java.time.LocalDateTime boeDate) {
            instance.setBoeDate(boeDate);
            return this;
        }

        public Builder dischargePort(String dischargePort) {
            instance.setDischargePort(dischargePort);
            return this;
        }

        public Builder importAgency(String importAgency) {
            instance.setImportAgency(importAgency);
            return this;
        }

        public Builder ieCode(String ieCode) {
            instance.setIeCode(ieCode);
            return this;
        }

        public Builder invoiceSerialNumber(Long invoiceSerialNumber) {
            instance.setInvoiceSerialNumber(invoiceSerialNumber);
            return this;
        }

        public Builder invoiceNumber(String invoiceNumber) {
            instance.setInvoiceNumber(invoiceNumber);
            return this;
        }

        public Builder invoiceTerm(String invoiceTerm) {
            instance.setInvoiceTerm(invoiceTerm);
            return this;
        }

        public Builder supplierName(String supplierName) {
            instance.setSupplierName(supplierName);
            return this;
        }

        public Builder supplierAddress(String supplierAddress) {
            instance.setSupplierAddress(supplierAddress);
            return this;
        }

        public Builder supplierCountry(String supplierCountry) {
            instance.setSupplierCountry(supplierCountry);
            return this;
        }

        public Builder sellerName(String sellerName) {
            instance.setSellerName(sellerName);
            return this;
        }

        public Builder sellerAddress(String sellerAddress) {
            instance.setSellerAddress(sellerAddress);
            return this;
        }

        public Builder sellerCountry(String sellerCountry) {
            instance.setSellerCountry(sellerCountry);
            return this;
        }

        public Builder fobCurrency(String fobCurrency) {
            instance.setFobCurrency(fobCurrency);
            return this;
        }

        public Builder fobValue(Long fobValue) {
            instance.setFobValue(fobValue);
            return this;
        }

        public Builder utilizedFobValue(Long utilizedFobValue) {
            instance.setUtilizedFobValue(utilizedFobValue);
            return this;
        }

        public Builder referenceID(String referenceID) {
            instance.setReferenceID(referenceID);
            return this;
        }

        public APIOutstandingBoeDetailDTO build() {
            return instance;
        }
    }
}
