package com.alibaba.sdk.android.oss.model;

/* JADX INFO: loaded from: classes.dex */
public class GetBucketACLResult extends OSSResult {
    private CannedAccessControlList bucketACL;
    private Owner bucketOwner;

    public GetBucketACLResult() {
        this.bucketOwner = new Owner();
    }

    public String getBucketACL() {
        CannedAccessControlList r0 = this.bucketACL;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.toString();
    }

    public String getBucketOwner() {
        return this.bucketOwner.getDisplayName();
    }

    public String getBucketOwnerID() {
        return this.bucketOwner.getId();
    }

    public Owner getOwner() {
        return this.bucketOwner;
    }

    public void setBucketACL(String r1) {
        this.bucketACL = CannedAccessControlList.parseACL(r1);
    }

    public void setBucketOwner(String r2) {
        this.bucketOwner.setDisplayName(r2);
    }

    public void setBucketOwnerID(String r2) {
        this.bucketOwner.setId(r2);
    }
}
