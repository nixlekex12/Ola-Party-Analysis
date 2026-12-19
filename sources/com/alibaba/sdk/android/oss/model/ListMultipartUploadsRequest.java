package com.alibaba.sdk.android.oss.model;

/* JADX INFO: loaded from: classes.dex */
public class ListMultipartUploadsRequest extends OSSRequest {
    private String bucketName;
    private String delimiter;
    private String encodingType;
    private String keyMarker;
    private Integer maxUploads;
    private String prefix;
    private String uploadIdMarker;

    public ListMultipartUploadsRequest(String r1) {
        this.bucketName = r1;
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

    public String getKeyMarker() {
        return this.keyMarker;
    }

    public Integer getMaxUploads() {
        return this.maxUploads;
    }

    public String getPrefix() {
        return this.prefix;
    }

    public String getUploadIdMarker() {
        return this.uploadIdMarker;
    }

    public void setDelimiter(String r1) {
        this.delimiter = r1;
    }

    public void setEncodingType(String r1) {
        this.encodingType = r1;
    }

    public void setKeyMarker(String r1) {
        this.keyMarker = r1;
    }

    public void setMaxUploads(Integer r1) {
        this.maxUploads = r1;
    }

    public void setPrefix(String r1) {
        this.prefix = r1;
    }

    public void setUploadIdMarker(String r1) {
        this.uploadIdMarker = r1;
    }
}
