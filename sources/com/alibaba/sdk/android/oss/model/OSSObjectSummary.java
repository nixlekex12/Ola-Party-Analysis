package com.alibaba.sdk.android.oss.model;

import java.util.Date;

/* JADX INFO: loaded from: classes.dex */
public class OSSObjectSummary {
    private String bucketName;
    private String eTag;
    private String key;
    private Date lastModified;
    private Owner owner;
    private long size;
    private String storageClass;
    private String type;

    public OSSObjectSummary() {
    }

    public String getBucketName() {
        return this.bucketName;
    }

    public String getETag() {
        return this.eTag;
    }

    public String getKey() {
        return this.key;
    }

    public Date getLastModified() {
        return this.lastModified;
    }

    public Owner getOwner() {
        return this.owner;
    }

    public long getSize() {
        return this.size;
    }

    public String getStorageClass() {
        return this.storageClass;
    }

    public String getType() {
        return this.type;
    }

    public void setBucketName(String r1) {
        this.bucketName = r1;
    }

    public void setETag(String r1) {
        this.eTag = r1;
    }

    public void setKey(String r1) {
        this.key = r1;
    }

    public void setLastModified(Date r1) {
        this.lastModified = r1;
    }

    public void setOwner(Owner r1) {
        this.owner = r1;
    }

    public void setSize(long r1) {
        this.size = r1;
    }

    public void setStorageClass(String r1) {
        this.storageClass = r1;
    }

    public void setType(String r1) {
        this.type = r1;
    }
}
