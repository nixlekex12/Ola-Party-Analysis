package com.alibaba.sdk.android.oss.model;

/* JADX INFO: loaded from: classes.dex */
public final enum CannedAccessControlList extends Enum<CannedAccessControlList> {
    private static final /* synthetic */ CannedAccessControlList[] $VALUES = null;
    public static final CannedAccessControlList Default = null;
    public static final CannedAccessControlList Private = null;
    public static final CannedAccessControlList PublicRead = null;
    public static final CannedAccessControlList PublicReadWrite = null;
    private String ACLString;

    static {
        CannedAccessControlList r0 = new CannedAccessControlList("Private", 0, "private");
        Private = r0;
        CannedAccessControlList r1 = new CannedAccessControlList("PublicRead", 1, "public-read");
        PublicRead = r1;
        CannedAccessControlList r3 = new CannedAccessControlList("PublicReadWrite", 2, "public-read-write");
        PublicReadWrite = r3;
        CannedAccessControlList r5 = new CannedAccessControlList("Default", 3, "default");
        Default = r5;
        $VALUES = new CannedAccessControlList[]{r0, r1, r3, r5};
    }

    private CannedAccessControlList(String r1, int r2, String r3) {
        super(r1, r2);
        this.ACLString = r3;
    }

    public static CannedAccessControlList parseACL(String r5) {
        CannedAccessControlList[] r0 = values();
        int r1 = r0.length;
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L8;
        CannedAccessControlList r3 = r0[r2];
        if (r3.toString().equals(r5) == true) goto L12;
        r2 = r2 + 1;
        goto L3
    L12:
        return r3;
    L8:
        return null;
    }

    public static CannedAccessControlList valueOf(String r1) {
        return (CannedAccessControlList) Enum.valueOf(CannedAccessControlList.class, r1);
    }

    public static CannedAccessControlList[] values() {
        return (CannedAccessControlList[]) $VALUES.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.ACLString;
    }
}
