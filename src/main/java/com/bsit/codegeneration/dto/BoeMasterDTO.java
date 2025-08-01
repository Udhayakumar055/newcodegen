package com.bsit.codegeneration.dto;

public class BoeMasterDTO {

    private String boeNumber;

    private String adCodeID;

    public String getBoeNumber() {
        return boeNumber;
    }

    public void setBoeNumber(String boeNumber) {
        this.boeNumber = boeNumber;
    }

    public String getAdCodeID() {
        return adCodeID;
    }

    public void setAdCodeID(String adCodeID) {
        this.adCodeID = adCodeID;
    }

    public static class Builder {

        private BoeMasterDTO instance = new BoeMasterDTO();;

        public Builder boeNumber(String boeNumber) {
            instance.setBoeNumber(boeNumber);
            return this;
        }

        public Builder adCodeID(String adCodeID) {
            instance.setAdCodeID(adCodeID);
            return this;
        }

        public BoeMasterDTO build() {
            return instance;
        }
    }
}
