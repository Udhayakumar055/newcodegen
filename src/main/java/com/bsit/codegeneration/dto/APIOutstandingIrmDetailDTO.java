package com.bsit.codegeneration.dto;

import java.time.LocalDateTime;

public class APIOutstandingIrmDetailDTO {

    private String irmNumber;

    private String adCode;

    private Long remittanceAmount;

    private Long amountOutstanding;

    private String remittanceCurrency;

    private java.time.LocalDateTime remittanceDate;

    private String ieCode;

    private String remitterName;

    public String getIrmNumber() {
        return irmNumber;
    }

    public void setIrmNumber(String irmNumber) {
        this.irmNumber = irmNumber;
    }

    public String getAdCode() {
        return adCode;
    }

    public void setAdCode(String adCode) {
        this.adCode = adCode;
    }

    public Long getRemittanceAmount() {
        return remittanceAmount;
    }

    public void setRemittanceAmount(Long remittanceAmount) {
        this.remittanceAmount = remittanceAmount;
    }

    public Long getAmountOutstanding() {
        return amountOutstanding;
    }

    public void setAmountOutstanding(Long amountOutstanding) {
        this.amountOutstanding = amountOutstanding;
    }

    public String getRemittanceCurrency() {
        return remittanceCurrency;
    }

    public void setRemittanceCurrency(String remittanceCurrency) {
        this.remittanceCurrency = remittanceCurrency;
    }

    public java.time.LocalDateTime getRemittanceDate() {
        return remittanceDate;
    }

    public void setRemittanceDate(java.time.LocalDateTime remittanceDate) {
        this.remittanceDate = remittanceDate;
    }

    public String getIeCode() {
        return ieCode;
    }

    public void setIeCode(String ieCode) {
        this.ieCode = ieCode;
    }

    public String getRemitterName() {
        return remitterName;
    }

    public void setRemitterName(String remitterName) {
        this.remitterName = remitterName;
    }

    public static class Builder {

        private APIOutstandingIrmDetailDTO instance = new APIOutstandingIrmDetailDTO();;

        public Builder irmNumber(String irmNumber) {
            instance.setIrmNumber(irmNumber);
            return this;
        }

        public Builder adCode(String adCode) {
            instance.setAdCode(adCode);
            return this;
        }

        public Builder remittanceAmount(Long remittanceAmount) {
            instance.setRemittanceAmount(remittanceAmount);
            return this;
        }

        public Builder amountOutstanding(Long amountOutstanding) {
            instance.setAmountOutstanding(amountOutstanding);
            return this;
        }

        public Builder remittanceCurrency(String remittanceCurrency) {
            instance.setRemittanceCurrency(remittanceCurrency);
            return this;
        }

        public Builder remittanceDate(java.time.LocalDateTime remittanceDate) {
            instance.setRemittanceDate(remittanceDate);
            return this;
        }

        public Builder ieCode(String ieCode) {
            instance.setIeCode(ieCode);
            return this;
        }

        public Builder remitterName(String remitterName) {
            instance.setRemitterName(remitterName);
            return this;
        }

        public APIOutstandingIrmDetailDTO build() {
            return instance;
        }
    }
}
