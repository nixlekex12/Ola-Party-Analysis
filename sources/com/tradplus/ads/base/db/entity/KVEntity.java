package com.tradplus.ads.base.db.entity;

import com.tradplus.ads.base.db.annotation.Column;

/* JADX INFO: loaded from: classes4.dex */
public class KVEntity {

    @Column(isId = true)
    private String key;
    private String type;
    private String value;

    public KVEntity() {
    }

    public String getKey() {
        return this.key;
    }

    public String getType() {
        return this.type;
    }

    public String getValue() {
        return this.value;
    }

    public void setKey(String r1) {
        this.key = r1;
    }

    public void setType(String r1) {
        this.type = r1;
    }

    public void setValue(String r1) {
        this.value = r1;
    }
}
