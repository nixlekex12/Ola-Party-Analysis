package com.tradplus.ads.base.db.entity;

/* JADX INFO: loaded from: classes4.dex */
public class UvaEcpmConfig extends BaseEntity {
    private String bean;
    private String show_ecpm;
    private String uva_ecpm;

    public UvaEcpmConfig() {
    }

    public String getBean() {
        return this.bean;
    }

    public String getShow_ecpm() {
        return this.show_ecpm;
    }

    public String getUva_ecpm() {
        return this.uva_ecpm;
    }

    public void setBean(String r1) {
        this.bean = r1;
    }

    public void setShow_ecpm(String r1) {
        this.show_ecpm = r1;
    }

    public void setUva_ecpm(String r1) {
        this.uva_ecpm = r1;
    }

    public String toString() {
        return "UvaEcpmConfig{bean='" + this.bean + "', uva_ecpm='" + this.uva_ecpm + "', show_ecpm='" + this.show_ecpm + "'}";
    }
}
