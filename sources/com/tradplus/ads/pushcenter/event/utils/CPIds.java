package com.tradplus.ads.pushcenter.event.utils;

import java.util.UUID;

/* JADX INFO: loaded from: classes4.dex */
public class CPIds {
    private String click_id;
    private String impression_id;
    private String request_id;

    public CPIds() {
        this.request_id = UUID.randomUUID().toString();
        this.impression_id = UUID.randomUUID().toString();
        this.click_id = "";
    }

    public String getClick_id() {
        return this.click_id;
    }

    public String getImpression_id() {
        return this.impression_id;
    }

    public String getRequest_id() {
        return this.request_id;
    }

    public void resetClickId() {
        this.click_id = UUID.randomUUID().toString();
    }

    public void setClick_id(String r1) {
        this.click_id = r1;
    }

    public void setImpression_id(String r1) {
        this.impression_id = r1;
    }

    public void setRequest_id(String r1) {
        this.request_id = r1;
    }
}
