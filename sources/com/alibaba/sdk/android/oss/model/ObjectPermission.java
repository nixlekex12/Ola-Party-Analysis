package com.alibaba.sdk.android.oss.model;

import com.yy.appbase.unifyconfig.config.ChangedBindAccount;

/* JADX INFO: loaded from: classes.dex */
public final enum ObjectPermission extends Enum<ObjectPermission> {
    private static final /* synthetic */ ObjectPermission[] $VALUES = null;
    public static final ObjectPermission Default = null;
    public static final ObjectPermission Private = null;
    public static final ObjectPermission PublicRead = null;
    public static final ObjectPermission PublicReadWrite = null;
    public static final ObjectPermission Unknown = null;
    private String permissionString;

    static {
        ObjectPermission r0 = new ObjectPermission("Private", 0, "private");
        Private = r0;
        ObjectPermission r1 = new ObjectPermission("PublicRead", 1, "public-read");
        PublicRead = r1;
        ObjectPermission r3 = new ObjectPermission("PublicReadWrite", 2, "public-read-write");
        PublicReadWrite = r3;
        ObjectPermission r5 = new ObjectPermission("Default", 3, "default");
        Default = r5;
        ObjectPermission r7 = new ObjectPermission(ChangedBindAccount.PayPlatform.UNKNOWN, 4, "");
        Unknown = r7;
        $VALUES = new ObjectPermission[]{r0, r1, r3, r5, r7};
    }

    private ObjectPermission(String r1, int r2, String r3) {
        super(r1, r2);
        this.permissionString = r3;
    }

    public static ObjectPermission parsePermission(String r5) {
        int r3 = 0;
        ObjectPermission[] r1 = {Private, PublicRead, PublicReadWrite, Default};
    L3:
        if (r3 >= 4) goto L9;
        ObjectPermission r2 = r1[r3];
        if (r2.permissionString.equals(r5) == true) goto L6;
        r3 = r3 + 1;
        goto L3
    L6:
        return r2;
    L9:
        return Unknown;
    }

    public static ObjectPermission valueOf(String r1) {
        return (ObjectPermission) Enum.valueOf(ObjectPermission.class, r1);
    }

    public static ObjectPermission[] values() {
        return (ObjectPermission[]) $VALUES.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.permissionString;
    }
}
