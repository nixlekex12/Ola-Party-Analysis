package com.tradplus.ads.base.db.entity;

import com.tradplus.ads.base.db.annotation.Column;

/* JADX INFO: loaded from: classes4.dex */
public class BaseEntity {
    private long create_time;

    @Column(isId = true)
    private String id;

    public BaseEntity() {
        this.create_time = System.currentTimeMillis();
    }

    public long getCreate_time() {
        return this.create_time;
    }

    public String getId() {
        return this.id;
    }

    public void setCreate_time(long r1) {
        this.create_time = r1;
    }

    public void setId(String r1) {
        this.id = r1;
    }
}
