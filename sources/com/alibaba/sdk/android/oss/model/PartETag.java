package com.alibaba.sdk.android.oss.model;

/* JADX INFO: loaded from: classes.dex */
public class PartETag {
    private long crc64;
    private String eTag;
    private int partNumber;
    private long partSize;

    public PartETag(int r1, String r2) {
        setPartNumber(r1);
        setETag(r2);
    }

    public long getCRC64() {
        return this.crc64;
    }

    public String getETag() {
        return this.eTag;
    }

    public int getPartNumber() {
        return this.partNumber;
    }

    public long getPartSize() {
        return this.partSize;
    }

    public void setCRC64(long r1) {
        this.crc64 = r1;
    }

    public void setETag(String r1) {
        this.eTag = r1;
    }

    public void setPartNumber(int r1) {
        this.partNumber = r1;
    }

    public void setPartSize(long r1) {
        this.partSize = r1;
    }
}
