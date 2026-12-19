package com.alibaba.sdk.android.oss.model;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class OSSResult {
    private Long clientCRC;
    private String requestId;
    private Map<String, String> responseHeader;
    private Long serverCRC;
    private int statusCode;

    public OSSResult() {
    }

    public Long getClientCRC() {
        return this.clientCRC;
    }

    public String getRequestId() {
        return this.requestId;
    }

    public Map<String, String> getResponseHeader() {
        return this.responseHeader;
    }

    public Long getServerCRC() {
        return this.serverCRC;
    }

    public int getStatusCode() {
        return this.statusCode;
    }

    public void setClientCRC(Long r6) {
        if (r6 != null) goto L4;
        return;
    L4:
        if (r6.longValue() == 0) goto L8;
        this.clientCRC = r6;
        return;
    }

    public void setRequestId(String r1) {
        this.requestId = r1;
    }

    public void setResponseHeader(Map<String, String> r1) {
        this.responseHeader = r1;
    }

    public void setServerCRC(Long r6) {
        if (r6 != null) goto L4;
        return;
    L4:
        if (r6.longValue() == 0) goto L8;
        this.serverCRC = r6;
        return;
    }

    public void setStatusCode(int r1) {
        this.statusCode = r1;
    }

    public String toString() {
        return String.format("OSSResult<%s>: \nstatusCode:%d,\nresponseHeader:%s,\nrequestId:%s", new Object[]{super.toString(), Integer.valueOf(this.statusCode), this.responseHeader.toString(), this.requestId});
    }
}
