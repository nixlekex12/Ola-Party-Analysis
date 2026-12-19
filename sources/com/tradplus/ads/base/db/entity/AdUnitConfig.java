package com.tradplus.ads.base.db.entity;

/* JADX INFO: loaded from: classes4.dex */
public class AdUnitConfig extends BaseEntity {
    private String bean;
    private String version_name;

    public AdUnitConfig() {
    }

    public String getBean() {
        return this.bean;
    }

    public String getVersion_name() {
        return this.version_name;
    }

    public void setBean(String r1) {
        this.bean = r1;
    }

    public void setVersion_name(String r1) {
        this.version_name = r1;
    }
}
