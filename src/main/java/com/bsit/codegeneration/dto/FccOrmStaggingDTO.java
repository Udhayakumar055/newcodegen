package com.bsit.codegeneration.dto;

public class FccOrmStaggingDTO {

    private Long seqID;

    private String referenceid;

    private String uploadRefID;

    private String uploadTnxID;

    private String request;

    private String response;

    private String errorMsg;

    private String insertedOn;

    private String tnxStatCode;

    private String prodStatCode;

    public Long getSeqID() {
        return seqID;
    }

    public void setSeqID(Long seqID) {
        this.seqID = seqID;
    }

    public String getReferenceid() {
        return referenceid;
    }

    public void setReferenceid(String referenceid) {
        this.referenceid = referenceid;
    }

    public String getUploadRefID() {
        return uploadRefID;
    }

    public void setUploadRefID(String uploadRefID) {
        this.uploadRefID = uploadRefID;
    }

    public String getUploadTnxID() {
        return uploadTnxID;
    }

    public void setUploadTnxID(String uploadTnxID) {
        this.uploadTnxID = uploadTnxID;
    }

    public String getRequest() {
        return request;
    }

    public void setRequest(String request) {
        this.request = request;
    }

    public String getResponse() {
        return response;
    }

    public void setResponse(String response) {
        this.response = response;
    }

    public String getErrorMsg() {
        return errorMsg;
    }

    public void setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
    }

    public String getInsertedOn() {
        return insertedOn;
    }

    public void setInsertedOn(String insertedOn) {
        this.insertedOn = insertedOn;
    }

    public String getTnxStatCode() {
        return tnxStatCode;
    }

    public void setTnxStatCode(String tnxStatCode) {
        this.tnxStatCode = tnxStatCode;
    }

    public String getProdStatCode() {
        return prodStatCode;
    }

    public void setProdStatCode(String prodStatCode) {
        this.prodStatCode = prodStatCode;
    }

    public static class Builder {

        private FccOrmStaggingDTO instance = new FccOrmStaggingDTO();;

        public Builder seqID(Long seqID) {
            instance.setSeqID(seqID);
            return this;
        }

        public Builder referenceid(String referenceid) {
            instance.setReferenceid(referenceid);
            return this;
        }

        public Builder uploadRefID(String uploadRefID) {
            instance.setUploadRefID(uploadRefID);
            return this;
        }

        public Builder uploadTnxID(String uploadTnxID) {
            instance.setUploadTnxID(uploadTnxID);
            return this;
        }

        public Builder request(String request) {
            instance.setRequest(request);
            return this;
        }

        public Builder response(String response) {
            instance.setResponse(response);
            return this;
        }

        public Builder errorMsg(String errorMsg) {
            instance.setErrorMsg(errorMsg);
            return this;
        }

        public Builder insertedOn(String insertedOn) {
            instance.setInsertedOn(insertedOn);
            return this;
        }

        public Builder tnxStatCode(String tnxStatCode) {
            instance.setTnxStatCode(tnxStatCode);
            return this;
        }

        public Builder prodStatCode(String prodStatCode) {
            instance.setProdStatCode(prodStatCode);
            return this;
        }

        public FccOrmStaggingDTO build() {
            return instance;
        }
    }
}
