package com.bsit.codegeneration.dto;

public class ExtportdestinationDTO {

    private String portOfDest;

    private String description;

    public String getPortOfDest() {
        return portOfDest;
    }

    public void setPortOfDest(String portOfDest) {
        this.portOfDest = portOfDest;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public static class Builder {

        private ExtportdestinationDTO instance = new ExtportdestinationDTO();;

        public Builder portOfDest(String portOfDest) {
            instance.setPortOfDest(portOfDest);
            return this;
        }

        public Builder description(String description) {
            instance.setDescription(description);
            return this;
        }

        public ExtportdestinationDTO build() {
            return instance;
        }
    }
}
