package com.alibaba.sdk.android.oss.model;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class ListObjectsResult extends OSSResult {
    private String bucketName;
    private List<String> commonPrefixes;
    private String delimiter;
    private String encodingType;
    private boolean isTruncated;
    private String marker;
    private int maxKeys;
    private String nextMarker;
    private List<OSSObjectSummary> objectSummaries;
    private String prefix;

    public ListObjectsResult() {
        this.objectSummaries = new ArrayList();
        this.commonPrefixes = new ArrayList();
    }

    public void addCommonPrefix(String r2) {
        this.commonPrefixes.add(r2);
    }

    public void addObjectSummary(OSSObjectSummary r2) {
        this.objectSummaries.add(r2);
    }

    public void clearCommonPrefixes() {
        this.commonPrefixes.clear();
    }

    public void clearObjectSummaries() {
        this.objectSummaries.clear();
    }

    public String getBucketName() {
        return this.bucketName;
    }

    public List<String> getCommonPrefixes() {
        return this.commonPrefixes;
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

    public int getMaxKeys() {
        return this.maxKeys;
    }

    public String getNextMarker() {
        return this.nextMarker;
    }

    public List<OSSObjectSummary> getObjectSummaries() {
        return this.objectSummaries;
    }

    public String getPrefix() {
        return this.prefix;
    }

    public boolean isTruncated() {
        return this.isTruncated;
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

    public void setMaxKeys(int r1) {
        this.maxKeys = r1;
    }

    public void setNextMarker(String r1) {
        this.nextMarker = r1;
    }

    public void setPrefix(String r1) {
        this.prefix = r1;
    }

    public void setTruncated(boolean r1) {
        this.isTruncated = r1;
    }
}
