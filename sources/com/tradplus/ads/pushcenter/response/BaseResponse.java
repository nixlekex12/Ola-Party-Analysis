package com.tradplus.ads.pushcenter.response;

/* JADX INFO: loaded from: classes4.dex */
public class BaseResponse {
    private int statusCode;

    public BaseResponse(int r1) {
        this.statusCode = r1;
    }

    public int getStatusCode() {
        return this.statusCode;
    }

    public void setStatusCode(int r1) {
        this.statusCode = r1;
    }
}
