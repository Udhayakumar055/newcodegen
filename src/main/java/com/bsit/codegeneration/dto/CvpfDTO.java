package com.bsit.codegeneration.dto;

public class CvpfDTO {

    private Long cvyoc;

    private String cvccy;

    private String cvcna;

    private String cvcld;

    private String cvdiw;

    private String cvdiy;

    private Long cvdoo;

    private String mntInBo;

    public Long getCvyoc() {
        return cvyoc;
    }

    public void setCvyoc(Long cvyoc) {
        this.cvyoc = cvyoc;
    }

    public String getCvccy() {
        return cvccy;
    }

    public void setCvccy(String cvccy) {
        this.cvccy = cvccy;
    }

    public String getCvcna() {
        return cvcna;
    }

    public void setCvcna(String cvcna) {
        this.cvcna = cvcna;
    }

    public String getCvcld() {
        return cvcld;
    }

    public void setCvcld(String cvcld) {
        this.cvcld = cvcld;
    }

    public String getCvdiw() {
        return cvdiw;
    }

    public void setCvdiw(String cvdiw) {
        this.cvdiw = cvdiw;
    }

    public String getCvdiy() {
        return cvdiy;
    }

    public void setCvdiy(String cvdiy) {
        this.cvdiy = cvdiy;
    }

    public Long getCvdoo() {
        return cvdoo;
    }

    public void setCvdoo(Long cvdoo) {
        this.cvdoo = cvdoo;
    }

    public String getMntInBo() {
        return mntInBo;
    }

    public void setMntInBo(String mntInBo) {
        this.mntInBo = mntInBo;
    }

    public static class Builder {

        private CvpfDTO instance = new CvpfDTO();;

        public Builder cvyoc(Long cvyoc) {
            instance.setCvyoc(cvyoc);
            return this;
        }

        public Builder cvccy(String cvccy) {
            instance.setCvccy(cvccy);
            return this;
        }

        public Builder cvcna(String cvcna) {
            instance.setCvcna(cvcna);
            return this;
        }

        public Builder cvcld(String cvcld) {
            instance.setCvcld(cvcld);
            return this;
        }

        public Builder cvdiw(String cvdiw) {
            instance.setCvdiw(cvdiw);
            return this;
        }

        public Builder cvdiy(String cvdiy) {
            instance.setCvdiy(cvdiy);
            return this;
        }

        public Builder cvdoo(Long cvdoo) {
            instance.setCvdoo(cvdoo);
            return this;
        }

        public Builder mntInBo(String mntInBo) {
            instance.setMntInBo(mntInBo);
            return this;
        }

        public CvpfDTO build() {
            return instance;
        }
    }
}
