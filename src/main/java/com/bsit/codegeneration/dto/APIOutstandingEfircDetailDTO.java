package com.bsit.codegeneration.dto;

import java.time.LocalDateTime;

public class APIOutstandingEfircDetailDTO {

    private String fircNumber;

    private Long remittanceAmount;

    private Long amountUtilized;

    private Long amountOutstanding;

    private String swiftCode;

    private java.time.LocalDateTime fircIssueDate;

    private String ieCode;

    private String remitterName;

    private String remitterCountry;

    private String remitterBankCountry;

    private String fircAdCode;

    public String getFircNumber() {
        return fircNumber;
    }

    public void setFircNumber(String fircNumber) {
        this.fircNumber = fircNumber;
    }

    public Long getRemittanceAmount() {
        return remittanceAmount;
    }

    public void setRemittanceAmount(Long remittanceAmount) {
        this.remittanceAmount = remittanceAmount;
    }

    public Long getAmountUtilized() {
        return amountUtilized;
    }

    public void setAmountUtilized(Long amountUtilized) {
        this.amountUtilized = amountUtilized;
    }

    public Long getAmountOutstanding() {
        return amountOutstanding;
    }

    public void setAmountOutstanding(Long amountOutstanding) {
        this.amountOutstanding = amountOutstanding;
    }

    public String getSwiftCode() {
        return swiftCode;
    }

    public void setSwiftCode(String swiftCode) {
        this.swiftCode = swiftCode;
    }

    public java.time.LocalDateTime getFircIssueDate() {
        return fircIssueDate;
    }

    public void setFircIssueDate(java.time.LocalDateTime fircIssueDate) {
        this.fircIssueDate = fircIssueDate;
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

    public String getRemitterCountry() {
        return remitterCountry;
    }

    public void setRemitterCountry(String remitterCountry) {
        this.remitterCountry = remitterCountry;
    }

    public String getRemitterBankCountry() {
        return remitterBankCountry;
    }

    public void setRemitterBankCountry(String remitterBankCountry) {
        this.remitterBankCountry = remitterBankCountry;
    }

    public String getFircAdCode() {
        return fircAdCode;
    }

    public void setFircAdCode(String fircAdCode) {
        this.fircAdCode = fircAdCode;
    }

    public static class Builder {

        private APIOutstandingEfircDetailDTO instance = new APIOutstandingEfircDetailDTO();;

        public Builder fircNumber(String fircNumber) {
            instance.setFircNumber(fircNumber);
            return this;
        }

        public Builder remittanceAmount(Long remittanceAmount) {
            instance.setRemittanceAmount(remittanceAmount);
            return this;
        }

        public Builder amountUtilized(Long amountUtilized) {
            instance.setAmountUtilized(amountUtilized);
            return this;
        }

        public Builder amountOutstanding(Long amountOutstanding) {
            instance.setAmountOutstanding(amountOutstanding);
            return this;
        }

        public Builder swiftCode(String swiftCode) {
            instance.setSwiftCode(swiftCode);
            return this;
        }

        public Builder fircIssueDate(java.time.LocalDateTime fircIssueDate) {
            instance.setFircIssueDate(fircIssueDate);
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

        public Builder remitterCountry(String remitterCountry) {
            instance.setRemitterCountry(remitterCountry);
            return this;
        }

        public Builder remitterBankCountry(String remitterBankCountry) {
            instance.setRemitterBankCountry(remitterBankCountry);
            return this;
        }

        public Builder fircAdCode(String fircAdCode) {
            instance.setFircAdCode(fircAdCode);
            return this;
        }

        public APIOutstandingEfircDetailDTO build() {
            return instance;
        }
    }
}
