package com.alibaba.sdk.android.oss.model;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class ListPartsResult extends OSSResult {
    private String bucketName;
    private boolean isTruncated;
    private String key;
    private int maxParts;
    private int nextPartNumberMarker;
    private int partNumberMarker;
    private List<PartSummary> parts;
    private String storageClass;
    private String uploadId;

    public ListPartsResult() {
        this.parts = new ArrayList();
    }

    public String getBucketName() {
        return this.bucketName;
    }

    public String getKey() {
        return this.key;
    }

    public int getMaxParts() {
        return this.maxParts;
    }

    public int getNextPartNumberMarker() {
        return this.nextPartNumberMarker;
    }

    public int getPartNumberMarker() {
        return this.partNumberMarker;
    }

    public List<PartSummary> getParts() {
        return this.parts;
    }

    public String getStorageClass() {
        return this.storageClass;
    }

    public String getUploadId() {
        return this.uploadId;
    }

    public boolean isTruncated() {
        return this.isTruncated;
    }

    public void setBucketName(String r1) {
        this.bucketName = r1;
    }

    public void setKey(String r1) {
        this.key = r1;
    }

    public void setMaxParts(int r1) {
        this.maxParts = r1;
    }

    public void setNextPartNumberMarker(int r1) {
        this.nextPartNumberMarker = r1;
    }

    public void setPartNumberMarker(int r1) {
        this.partNumberMarker = r1;
    }

    public void setParts(List<PartSummary> r2) {
        this.parts.clear();
        if (r2 != null) goto L5;
        return;
    L5:
        if (r2.isEmpty() == true) goto L9;
        this.parts.addAll(r2);
        return;
    }

    public void setStorageClass(String r1) {
        this.storageClass = r1;
    }

    public void setTruncated(boolean r1) {
        this.isTruncated = r1;
    }

    public void setUploadId(String r1) {
        this.uploadId = r1;
    }
}
