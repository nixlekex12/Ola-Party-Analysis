package com.alibaba.sdk.android.oss.model;

/* JADX INFO: loaded from: classes.dex */
public class ListBucketsRequest extends OSSRequest {
    private String marker;
    private Integer maxKeys;
    private String prefix;

    public ListBucketsRequest() {
    }

    public ListBucketsRequest(String r2) {
        this(r2, null);
    }

    public ListBucketsRequest(String r2, String r3) {
        this(r2, r3, 100);
    }

    public ListBucketsRequest(String r1, String r2, Integer r3) {
        this.prefix = r1;
        this.marker = r2;
        this.maxKeys = r3;
    }

    public String getMarker() {
        return this.marker;
    }

    public Integer getMaxKeys() {
        return this.maxKeys;
    }

    public String getPrefix() {
        return this.prefix;
    }

    public void setMarker(String r1) {
        this.marker = r1;
    }

    public void setMaxKeys(Integer r1) {
        this.maxKeys = r1;
    }

    public void setPrefix(String r1) {
        this.prefix = r1;
    }
}
