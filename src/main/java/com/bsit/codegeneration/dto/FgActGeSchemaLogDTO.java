package com.bsit.codegeneration.dto;

public class FgActGeSchemaLogDTO {

    private String ID;

    private String timestamp;

    private String version;

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public String getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(String timestamp) {
        this.timestamp = timestamp;
    }

    public String getVersion() {
        return version;
    }

    public void setVersion(String version) {
        this.version = version;
    }

    public static class Builder {

        private FgActGeSchemaLogDTO instance = new FgActGeSchemaLogDTO();;

        public Builder ID(String ID) {
            instance.setID(ID);
            return this;
        }

        public Builder timestamp(String timestamp) {
            instance.setTimestamp(timestamp);
            return this;
        }

        public Builder version(String version) {
            instance.setVersion(version);
            return this;
        }

        public FgActGeSchemaLogDTO build() {
            return instance;
        }
    }
}
