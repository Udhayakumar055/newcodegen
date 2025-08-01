package com.bsit.codegeneration.dto;

import java.util.List;

public class EmpInfoDTO {

    private Long ID;

    private String name;

    private List<AddInfoDTO> addInfoList;

    public Long getID() {
        return ID;
    }

    public void setID(Long ID) {
        this.ID = ID;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<AddInfoDTO> getAddInfoList() {
        return addInfoList;
    }

    public void setAddInfoList(List<AddInfoDTO> addInfoList) {
        this.addInfoList = addInfoList;
    }

    public static class Builder {

        private EmpInfoDTO instance = new EmpInfoDTO();;

        public Builder ID(Long ID) {
            instance.setID(ID);
            return this;
        }

        public Builder name(String name) {
            instance.setName(name);
            return this;
        }

        public Builder addInfoList(List<AddInfoDTO> addInfoList) {
            instance.setAddInfoList(addInfoList);
            return this;
        }

        public EmpInfoDTO build() {
            return instance;
        }
    }
}
