package com.alibaba.sdk.android.oss.model;

/* JADX INFO: loaded from: classes.dex */
public class ListObjectsRequest extends OSSRequest {
    private String bucketName;
    private String delimiter;
    private String encodingType;
    private String marker;
    private Integer maxKeys;
    private String prefix;

    public ListObjectsRequest() {
        this(null);
    }

    public ListObjectsRequest(String r7) {
        this(r7, null, null, null, null);
    }

    public ListObjectsRequest(String r1, String r2, String r3, String r4, Integer r5) {
        setBucketName(r1);
        setPrefix(r2);
        setMarker(r3);
        setDelimiter(r4);
        if (r5 == null) goto L6;
        setMaxKeys(r5);
        return;
    }

    public String getBucketName() {
        return this.bucketName;
    }

    public String getDelimiter() {
        return this.delimiter;
    }

    public String getEncodingType() {
        return this.encodingType;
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

    public void setBucketName(String r1) {
        this.bucketName = r1;
    }

    public void setDelimiter(String r1) {
        this.delimiter = r1;
    }

    public void setEncodingType(String r1) {
        this.encodingType = r1;
    }

    public void setMarker(String r1) {
        this.marker = r1;
    }

    public void setMaxKeys(Integer r3) {
        if (r3.intValue() < 0) goto L9;
        if (r3.intValue() > 1000) goto L9;
        this.maxKeys = r3;
        return;
    L9:
        throw new IllegalArgumentException("Maxkeys should less can not exceed 1000.");
    }

    public void setPrefix(String r1) {
        this.prefix = r1;
    }
}
