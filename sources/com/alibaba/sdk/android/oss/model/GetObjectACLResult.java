package com.alibaba.sdk.android.oss.model;

/* JADX INFO: loaded from: classes.dex */
public class GetObjectACLResult extends OSSResult {
    private CannedAccessControlList objectACL;
    private Owner objectOwner;

    public GetObjectACLResult() {
        this.objectOwner = new Owner();
    }

    public String getObjectACL() {
        CannedAccessControlList r0 = this.objectACL;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.toString();
    }

    public String getObjectOwner() {
        return this.objectOwner.getDisplayName();
    }

    public String getObjectOwnerID() {
        return this.objectOwner.getId();
    }

    public Owner getOwner() {
        return this.objectOwner;
    }

    public void setObjectACL(String r1) {
        this.objectACL = CannedAccessControlList.parseACL(r1);
    }

    public void setObjectOwner(String r2) {
        this.objectOwner.setDisplayName(r2);
    }

    public void setObjectOwnerID(String r2) {
        this.objectOwner.setId(r2);
    }
}
