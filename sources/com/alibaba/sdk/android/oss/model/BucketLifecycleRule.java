package com.alibaba.sdk.android.oss.model;

/* JADX INFO: loaded from: classes.dex */
public class BucketLifecycleRule {
    private String mArchiveDays;
    private String mArchiveExpireDate;
    private String mDays;
    private String mExpireDate;
    private String mIADays;
    private String mIAExpireDate;
    private String mIdentifier;
    private String mMultipartDays;
    private String mMultipartExpireDate;
    private String mPrefix;
    private boolean mStatus;

    public BucketLifecycleRule() {
    }

    public String getArchiveDays() {
        return this.mArchiveDays;
    }

    public String getArchiveExpireDate() {
        return this.mArchiveExpireDate;
    }

    public String getDays() {
        return this.mDays;
    }

    public String getExpireDate() {
        return this.mExpireDate;
    }

    public String getIADays() {
        return this.mIADays;
    }

    public String getIAExpireDate() {
        return this.mIAExpireDate;
    }

    public String getIdentifier() {
        return this.mIdentifier;
    }

    public String getMultipartDays() {
        return this.mMultipartDays;
    }

    public String getMultipartExpireDate() {
        return this.mMultipartExpireDate;
    }

    public String getPrefix() {
        return this.mPrefix;
    }

    public boolean getStatus() {
        return this.mStatus;
    }

    public void setArchiveDays(String r1) {
        this.mArchiveDays = r1;
    }

    public void setArchiveExpireDate(String r1) {
        this.mArchiveExpireDate = r1;
    }

    public void setDays(String r1) {
        this.mDays = r1;
    }

    public void setExpireDate(String r1) {
        this.mExpireDate = r1;
    }

    public void setIADays(String r1) {
        this.mIADays = r1;
    }

    public void setIAExpireDate(String r1) {
        this.mIAExpireDate = r1;
    }

    public void setIdentifier(String r1) {
        this.mIdentifier = r1;
    }

    public void setMultipartDays(String r1) {
        this.mMultipartDays = r1;
    }

    public void setMultipartExpireDate(String r1) {
        this.mMultipartExpireDate = r1;
    }

    public void setPrefix(String r1) {
        this.mPrefix = r1;
    }

    public void setStatus(boolean r1) {
        this.mStatus = r1;
    }
}
