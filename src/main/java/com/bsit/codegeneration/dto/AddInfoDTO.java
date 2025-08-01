package com.bsit.codegeneration.dto;

public class AddInfoDTO {

    private EmpInfoDTO employee;

    private Long ID;

    private String address;

    public EmpInfoDTO getEmployee() {
        return employee;
    }

    public void setEmployee(EmpInfoDTO employee) {
        this.employee = employee;
    }

    public Long getID() {
        return ID;
    }

    public void setID(Long ID) {
        this.ID = ID;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public static class Builder {

        private AddInfoDTO instance = new AddInfoDTO();;

        public Builder employee(EmpInfoDTO employee) {
            instance.setEmployee(employee);
            return this;
        }

        public Builder ID(Long ID) {
            instance.setID(ID);
            return this;
        }

        public Builder address(String address) {
            instance.setAddress(address);
            return this;
        }

        public AddInfoDTO build() {
            return instance;
        }
    }
}
