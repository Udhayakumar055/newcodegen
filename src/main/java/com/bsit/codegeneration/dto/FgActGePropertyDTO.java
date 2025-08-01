package com.bsit.codegeneration.dto;

public class FgActGePropertyDTO {

    private String name;

    private String value;

    private Long rev;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        this.value = value;
    }

    public Long getRev() {
        return rev;
    }

    public void setRev(Long rev) {
        this.rev = rev;
    }

    public static class Builder {

        private FgActGePropertyDTO instance = new FgActGePropertyDTO();;

        public Builder name(String name) {
            instance.setName(name);
            return this;
        }

        public Builder value(String value) {
            instance.setValue(value);
            return this;
        }

        public Builder rev(Long rev) {
            instance.setRev(rev);
            return this;
        }

        public FgActGePropertyDTO build() {
            return instance;
        }
    }
}
