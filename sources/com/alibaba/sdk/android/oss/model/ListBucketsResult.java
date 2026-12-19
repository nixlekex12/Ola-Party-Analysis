package com.alibaba.sdk.android.oss.model;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class ListBucketsResult extends OSSResult {
    private List<OSSBucketSummary> buckets;
    private boolean isTruncated;
    private String marker;
    private int maxKeys;
    private String nextMarker;
    private String ownerDisplayName;
    private String ownerId;
    private String prefix;

    public ListBucketsResult() {
        this.buckets = new ArrayList();
    }

    public void addBucket(OSSBucketSummary r2) {
        this.buckets.add(r2);
    }

    public void clearBucketList() {
        this.buckets.clear();
    }

    public List<OSSBucketSummary> getBuckets() {
        return this.buckets;
    }

    public String getMarker() {
        return this.marker;
    }

    public int getMaxKeys() {
        return this.maxKeys;
    }

    public String getNextMarker() {
        return this.nextMarker;
    }

    public String getOwnerDisplayName() {
        return this.ownerDisplayName;
    }

    public String getOwnerId() {
        return this.ownerId;
    }

    public String getPrefix() {
        return this.prefix;
    }

    public boolean getTruncated() {
        return this.isTruncated;
    }

    public void setBuckets(List<OSSBucketSummary> r1) {
        this.buckets = r1;
    }

    public void setMarker(String r1) {
        this.marker = r1;
    }

    public void setMaxKeys(int r1) {
        this.maxKeys = r1;
    }

    public void setNextMarker(String r1) {
        this.nextMarker = r1;
    }

    public void setOwnerDisplayName(String r1) {
        this.ownerDisplayName = r1;
    }

    public void setOwnerId(String r1) {
        this.ownerId = r1;
    }

    public void setPrefix(String r1) {
        this.prefix = r1;
    }

    public void setTruncated(boolean r1) {
        this.isTruncated = r1;
    }
}
