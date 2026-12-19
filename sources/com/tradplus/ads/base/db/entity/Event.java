package com.tradplus.ads.base.db.entity;

/* JADX INFO: loaded from: classes4.dex */
public class Event extends BaseEntity {
    private String content;
    private String extra;

    public Event() {
    }

    public String getContent() {
        return this.content;
    }

    public String getExtra() {
        return this.extra;
    }

    public void setContent(String r1) {
        this.content = r1;
    }

    public void setExtra(String r1) {
        this.extra = r1;
    }
}
