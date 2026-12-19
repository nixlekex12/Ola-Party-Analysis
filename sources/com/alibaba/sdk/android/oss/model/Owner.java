package com.alibaba.sdk.android.oss.model;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public class Owner implements Serializable {
    private static final long serialVersionUID = -1942759024112448066L;
    private String displayName;
    private String id;

    public Owner() {
        this(null, null);
    }

    public Owner(String r1, String r2) {
        this.id = r1;
        this.displayName = r2;
    }

    public boolean equals(Object r6) {
        if ((r6 instanceof Owner) == true) goto L5;
        return false;
    L5:
        Owner r7 = (Owner) r6;
        String r0 = r7.getId();
        String r8 = r7.getDisplayName();
        String r2 = getId();
        String r3 = getDisplayName();
        if (r0 != null) goto L8;
        r0 = "";
    L8:
        if (r8 != null) goto L10;
        r8 = "";
    L10:
        if (r2 != null) goto L12;
        r2 = "";
    L12:
        if (r3 != null) goto L15;
        r3 = "";
    L15:
        if (r0.equals(r2) == true) goto L17;
        return false;
    L17:
        if (r8.equals(r3) == false) goto L21;
        return true;
    L21:
        return false;
    }

    public String getDisplayName() {
        return this.displayName;
    }

    public String getId() {
        return this.id;
    }

    public int hashCode() {
        String r0 = this.id;
        if (r0 != null) goto L5;
        return 0;
    L5:
        return r0.hashCode();
    }

    public void setDisplayName(String r1) {
        this.displayName = r1;
    }

    public void setId(String r1) {
        this.id = r1;
    }

    public String toString() {
        return "Owner [name=" + getDisplayName() + ",id=" + getId() + "]";
    }
}
