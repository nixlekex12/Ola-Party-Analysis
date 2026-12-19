package com.alibaba.sdk.android.oss.model;

import java.util.Date;

/* JADX INFO: loaded from: classes.dex */
public class PartSummary {
    private String eTag;
    private Date lastModified;
    private int partNumber;
    private long size;

    public PartSummary() {
    }

    public String getETag() {
        return this.eTag;
    }

    public Date getLastModified() {
        return this.lastModified;
    }

    public int getPartNumber() {
        return this.partNumber;
    }

    public long getSize() {
        return this.size;
    }

    public void setETag(String r1) {
        this.eTag = r1;
    }

    public void setLastModified(Date r1) {
        this.lastModified = r1;
    }

    public void setPartNumber(int r1) {
        this.partNumber = r1;
    }

    public void setSize(long r1) {
        this.size = r1;
    }
}
