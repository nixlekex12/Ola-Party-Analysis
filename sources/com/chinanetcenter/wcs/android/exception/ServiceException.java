package com.chinanetcenter.wcs.android.exception;

/* JADX INFO: loaded from: classes2.dex */
public class ServiceException extends Exception {
    private String requestId;
    private int statusCode;

    public ServiceException(int r1, String r2, String r3) {
        super(r3);
        this.statusCode = r1;
        this.requestId = r2;
    }

    public String getRequestId() {
        return this.requestId;
    }

    public int getStatusCode() {
        return this.statusCode;
    }

    public void setRequestId(String r1) {
        this.requestId = r1;
    }

    public void setStatusCode(int r1) {
        this.statusCode = r1;
    }
}
