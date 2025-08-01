package com.bsit.codegeneration.dto;

import java.time.LocalDateTime;

public class ActiveTdDTO {

    private java.time.LocalDateTime effectiveDate;

    private Long availableAmount;

    private java.time.LocalDateTime endDate;

    private java.time.LocalDateTime maturityDate;

    private String accountName;

    private Long maturityAmount;

    private String tdAccountNo;

    private Long interestRate;

    private String linkedAccount;

    private String rn;

    private Long depositAmount;

    public java.time.LocalDateTime getEffectiveDate() {
        return effectiveDate;
    }

    public void setEffectiveDate(java.time.LocalDateTime effectiveDate) {
        this.effectiveDate = effectiveDate;
    }

    public Long getAvailableAmount() {
        return availableAmount;
    }

    public void setAvailableAmount(Long availableAmount) {
        this.availableAmount = availableAmount;
    }

    public java.time.LocalDateTime getEndDate() {
        return endDate;
    }

    public void setEndDate(java.time.LocalDateTime endDate) {
        this.endDate = endDate;
    }

    public java.time.LocalDateTime getMaturityDate() {
        return maturityDate;
    }

    public void setMaturityDate(java.time.LocalDateTime maturityDate) {
        this.maturityDate = maturityDate;
    }

    public String getAccountName() {
        return accountName;
    }

    public void setAccountName(String accountName) {
        this.accountName = accountName;
    }

    public Long getMaturityAmount() {
        return maturityAmount;
    }

    public void setMaturityAmount(Long maturityAmount) {
        this.maturityAmount = maturityAmount;
    }

    public String getTdAccountNo() {
        return tdAccountNo;
    }

    public void setTdAccountNo(String tdAccountNo) {
        this.tdAccountNo = tdAccountNo;
    }

    public Long getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(Long interestRate) {
        this.interestRate = interestRate;
    }

    public String getLinkedAccount() {
        return linkedAccount;
    }

    public void setLinkedAccount(String linkedAccount) {
        this.linkedAccount = linkedAccount;
    }

    public String getRn() {
        return rn;
    }

    public void setRn(String rn) {
        this.rn = rn;
    }

    public Long getDepositAmount() {
        return depositAmount;
    }

    public void setDepositAmount(Long depositAmount) {
        this.depositAmount = depositAmount;
    }

    public static class Builder {

        private ActiveTdDTO instance = new ActiveTdDTO();;

        public Builder effectiveDate(java.time.LocalDateTime effectiveDate) {
            instance.setEffectiveDate(effectiveDate);
            return this;
        }

        public Builder availableAmount(Long availableAmount) {
            instance.setAvailableAmount(availableAmount);
            return this;
        }

        public Builder endDate(java.time.LocalDateTime endDate) {
            instance.setEndDate(endDate);
            return this;
        }

        public Builder maturityDate(java.time.LocalDateTime maturityDate) {
            instance.setMaturityDate(maturityDate);
            return this;
        }

        public Builder accountName(String accountName) {
            instance.setAccountName(accountName);
            return this;
        }

        public Builder maturityAmount(Long maturityAmount) {
            instance.setMaturityAmount(maturityAmount);
            return this;
        }

        public Builder tdAccountNo(String tdAccountNo) {
            instance.setTdAccountNo(tdAccountNo);
            return this;
        }

        public Builder interestRate(Long interestRate) {
            instance.setInterestRate(interestRate);
            return this;
        }

        public Builder linkedAccount(String linkedAccount) {
            instance.setLinkedAccount(linkedAccount);
            return this;
        }

        public Builder rn(String rn) {
            instance.setRn(rn);
            return this;
        }

        public Builder depositAmount(Long depositAmount) {
            instance.setDepositAmount(depositAmount);
            return this;
        }

        public ActiveTdDTO build() {
            return instance;
        }
    }
}
