package com.bsit.codegeneration.dto;

import java.time.LocalDateTime;

public class APIOutstandingBillDetailDTO {

    private Long insuranceAmount;

    private Long utilizedInsuranceAmount;

    private String billID;

    private String invoiceID;

    private String shippingBillStatus;

    private String shippingbillNo;

    private String formNo;

    private java.time.LocalDateTime shippingbillDate;

    private java.time.LocalDateTime leoDate;

    private String adCode;

    private String portOfLoading;

    private String exportAgency;

    private String exportType;

    private String ieCode;

    private String adBillNumber;

    private String invoiceStatus;

    private String invoiceNo;

    private java.time.LocalDateTime invoiceDate;

    private String invoiceSerialNo;

    private String fobCurrency;

    private String frieghtCurrency;

    private String insuranceCurrency;

    private Long fobAmount;

    private Long utilizedFobAmount;

    private Long freightAmount;

    private Long utilizedFreightAmount;

    public Long getInsuranceAmount() {
        return insuranceAmount;
    }

    public void setInsuranceAmount(Long insuranceAmount) {
        this.insuranceAmount = insuranceAmount;
    }

    public Long getUtilizedInsuranceAmount() {
        return utilizedInsuranceAmount;
    }

    public void setUtilizedInsuranceAmount(Long utilizedInsuranceAmount) {
        this.utilizedInsuranceAmount = utilizedInsuranceAmount;
    }

    public String getBillID() {
        return billID;
    }

    public void setBillID(String billID) {
        this.billID = billID;
    }

    public String getInvoiceID() {
        return invoiceID;
    }

    public void setInvoiceID(String invoiceID) {
        this.invoiceID = invoiceID;
    }

    public String getShippingBillStatus() {
        return shippingBillStatus;
    }

    public void setShippingBillStatus(String shippingBillStatus) {
        this.shippingBillStatus = shippingBillStatus;
    }

    public String getShippingbillNo() {
        return shippingbillNo;
    }

    public void setShippingbillNo(String shippingbillNo) {
        this.shippingbillNo = shippingbillNo;
    }

    public String getFormNo() {
        return formNo;
    }

    public void setFormNo(String formNo) {
        this.formNo = formNo;
    }

    public java.time.LocalDateTime getShippingbillDate() {
        return shippingbillDate;
    }

    public void setShippingbillDate(java.time.LocalDateTime shippingbillDate) {
        this.shippingbillDate = shippingbillDate;
    }

    public java.time.LocalDateTime getLeoDate() {
        return leoDate;
    }

    public void setLeoDate(java.time.LocalDateTime leoDate) {
        this.leoDate = leoDate;
    }

    public String getAdCode() {
        return adCode;
    }

    public void setAdCode(String adCode) {
        this.adCode = adCode;
    }

    public String getPortOfLoading() {
        return portOfLoading;
    }

    public void setPortOfLoading(String portOfLoading) {
        this.portOfLoading = portOfLoading;
    }

    public String getExportAgency() {
        return exportAgency;
    }

    public void setExportAgency(String exportAgency) {
        this.exportAgency = exportAgency;
    }

    public String getExportType() {
        return exportType;
    }

    public void setExportType(String exportType) {
        this.exportType = exportType;
    }

    public String getIeCode() {
        return ieCode;
    }

    public void setIeCode(String ieCode) {
        this.ieCode = ieCode;
    }

    public String getAdBillNumber() {
        return adBillNumber;
    }

    public void setAdBillNumber(String adBillNumber) {
        this.adBillNumber = adBillNumber;
    }

    public String getInvoiceStatus() {
        return invoiceStatus;
    }

    public void setInvoiceStatus(String invoiceStatus) {
        this.invoiceStatus = invoiceStatus;
    }

    public String getInvoiceNo() {
        return invoiceNo;
    }

    public void setInvoiceNo(String invoiceNo) {
        this.invoiceNo = invoiceNo;
    }

    public java.time.LocalDateTime getInvoiceDate() {
        return invoiceDate;
    }

    public void setInvoiceDate(java.time.LocalDateTime invoiceDate) {
        this.invoiceDate = invoiceDate;
    }

    public String getInvoiceSerialNo() {
        return invoiceSerialNo;
    }

    public void setInvoiceSerialNo(String invoiceSerialNo) {
        this.invoiceSerialNo = invoiceSerialNo;
    }

    public String getFobCurrency() {
        return fobCurrency;
    }

    public void setFobCurrency(String fobCurrency) {
        this.fobCurrency = fobCurrency;
    }

    public String getFrieghtCurrency() {
        return frieghtCurrency;
    }

    public void setFrieghtCurrency(String frieghtCurrency) {
        this.frieghtCurrency = frieghtCurrency;
    }

    public String getInsuranceCurrency() {
        return insuranceCurrency;
    }

    public void setInsuranceCurrency(String insuranceCurrency) {
        this.insuranceCurrency = insuranceCurrency;
    }

    public Long getFobAmount() {
        return fobAmount;
    }

    public void setFobAmount(Long fobAmount) {
        this.fobAmount = fobAmount;
    }

    public Long getUtilizedFobAmount() {
        return utilizedFobAmount;
    }

    public void setUtilizedFobAmount(Long utilizedFobAmount) {
        this.utilizedFobAmount = utilizedFobAmount;
    }

    public Long getFreightAmount() {
        return freightAmount;
    }

    public void setFreightAmount(Long freightAmount) {
        this.freightAmount = freightAmount;
    }

    public Long getUtilizedFreightAmount() {
        return utilizedFreightAmount;
    }

    public void setUtilizedFreightAmount(Long utilizedFreightAmount) {
        this.utilizedFreightAmount = utilizedFreightAmount;
    }

    public static class Builder {

        private APIOutstandingBillDetailDTO instance = new APIOutstandingBillDetailDTO();;

        public Builder insuranceAmount(Long insuranceAmount) {
            instance.setInsuranceAmount(insuranceAmount);
            return this;
        }

        public Builder utilizedInsuranceAmount(Long utilizedInsuranceAmount) {
            instance.setUtilizedInsuranceAmount(utilizedInsuranceAmount);
            return this;
        }

        public Builder billID(String billID) {
            instance.setBillID(billID);
            return this;
        }

        public Builder invoiceID(String invoiceID) {
            instance.setInvoiceID(invoiceID);
            return this;
        }

        public Builder shippingBillStatus(String shippingBillStatus) {
            instance.setShippingBillStatus(shippingBillStatus);
            return this;
        }

        public Builder shippingbillNo(String shippingbillNo) {
            instance.setShippingbillNo(shippingbillNo);
            return this;
        }

        public Builder formNo(String formNo) {
            instance.setFormNo(formNo);
            return this;
        }

        public Builder shippingbillDate(java.time.LocalDateTime shippingbillDate) {
            instance.setShippingbillDate(shippingbillDate);
            return this;
        }

        public Builder leoDate(java.time.LocalDateTime leoDate) {
            instance.setLeoDate(leoDate);
            return this;
        }

        public Builder adCode(String adCode) {
            instance.setAdCode(adCode);
            return this;
        }

        public Builder portOfLoading(String portOfLoading) {
            instance.setPortOfLoading(portOfLoading);
            return this;
        }

        public Builder exportAgency(String exportAgency) {
            instance.setExportAgency(exportAgency);
            return this;
        }

        public Builder exportType(String exportType) {
            instance.setExportType(exportType);
            return this;
        }

        public Builder ieCode(String ieCode) {
            instance.setIeCode(ieCode);
            return this;
        }

        public Builder adBillNumber(String adBillNumber) {
            instance.setAdBillNumber(adBillNumber);
            return this;
        }

        public Builder invoiceStatus(String invoiceStatus) {
            instance.setInvoiceStatus(invoiceStatus);
            return this;
        }

        public Builder invoiceNo(String invoiceNo) {
            instance.setInvoiceNo(invoiceNo);
            return this;
        }

        public Builder invoiceDate(java.time.LocalDateTime invoiceDate) {
            instance.setInvoiceDate(invoiceDate);
            return this;
        }

        public Builder invoiceSerialNo(String invoiceSerialNo) {
            instance.setInvoiceSerialNo(invoiceSerialNo);
            return this;
        }

        public Builder fobCurrency(String fobCurrency) {
            instance.setFobCurrency(fobCurrency);
            return this;
        }

        public Builder frieghtCurrency(String frieghtCurrency) {
            instance.setFrieghtCurrency(frieghtCurrency);
            return this;
        }

        public Builder insuranceCurrency(String insuranceCurrency) {
            instance.setInsuranceCurrency(insuranceCurrency);
            return this;
        }

        public Builder fobAmount(Long fobAmount) {
            instance.setFobAmount(fobAmount);
            return this;
        }

        public Builder utilizedFobAmount(Long utilizedFobAmount) {
            instance.setUtilizedFobAmount(utilizedFobAmount);
            return this;
        }

        public Builder freightAmount(Long freightAmount) {
            instance.setFreightAmount(freightAmount);
            return this;
        }

        public Builder utilizedFreightAmount(Long utilizedFreightAmount) {
            instance.setUtilizedFreightAmount(utilizedFreightAmount);
            return this;
        }

        public APIOutstandingBillDetailDTO build() {
            return instance;
        }
    }
}
