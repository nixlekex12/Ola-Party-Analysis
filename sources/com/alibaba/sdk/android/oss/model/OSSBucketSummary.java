package com.alibaba.sdk.android.oss.model;

import java.util.Date;

/* JADX INFO: loaded from: classes.dex */
public class OSSBucketSummary {
    private CannedAccessControlList acl;
    public Date createDate;
    public String extranetEndpoint;
    public String intranetEndpoint;
    public String location;
    public String name;
    public Owner owner;
    public String storageClass;

    public OSSBucketSummary() {
    }

    public String getAcl() {
        CannedAccessControlList r0 = this.acl;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.toString();
    }

    public void setAcl(String r1) {
        this.acl = CannedAccessControlList.parseACL(r1);
    }

    public String toString() {
        if (this.storageClass != null) goto L7;
        StringBuilder r0 = new StringBuilder();
        r0.append("OSSBucket [name=");
        r0.append(this.name);
        r0.append(", creationDate=");
        r0.append(this.createDate);
        r0.append(", owner=");
        r0.append(this.owner.toString());
        r0.append(", location=");
        String r2 = this.location;
    L5:
        r0.append(r2);
        r0.append("]");
        return r0.toString();
    L7:
        r0 = new StringBuilder();
        r0.append("OSSBucket [name=");
        r0.append(this.name);
        r0.append(", creationDate=");
        r0.append(this.createDate);
        r0.append(", owner=");
        r0.append(this.owner.toString());
        r0.append(", location=");
        r0.append(this.location);
        r0.append(", storageClass=");
        r2 = this.storageClass;
        goto L5
    }
}
