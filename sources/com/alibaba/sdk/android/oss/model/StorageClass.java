package com.alibaba.sdk.android.oss.model;

import com.yy.appbase.unifyconfig.config.ChangedBindAccount;

/* JADX INFO: loaded from: classes.dex */
public final enum StorageClass extends Enum<StorageClass> {
    private static final /* synthetic */ StorageClass[] $VALUES = null;
    public static final StorageClass Archive = null;
    public static final StorageClass IA = null;
    public static final StorageClass Standard = null;
    public static final StorageClass Unknown = null;
    private String storageClassString;

    static {
        StorageClass r0 = new StorageClass("Standard", 0, "Standard");
        Standard = r0;
        StorageClass r1 = new StorageClass("IA", 1, "IA");
        IA = r1;
        StorageClass r3 = new StorageClass("Archive", 2, "Archive");
        Archive = r3;
        StorageClass r5 = new StorageClass(ChangedBindAccount.PayPlatform.UNKNOWN, 3, ChangedBindAccount.PayPlatform.UNKNOWN);
        Unknown = r5;
        $VALUES = new StorageClass[]{r0, r1, r3, r5};
    }

    private StorageClass(String r1, int r2, String r3) {
        super(r1, r2);
        this.storageClassString = r3;
    }

    public static StorageClass parse(String r5) {
        StorageClass[] r0 = values();
        int r1 = r0.length;
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L9;
        StorageClass r3 = r0[r2];
        if (r3.toString().equals(r5) == true) goto L6;
        r2 = r2 + 1;
        goto L3
    L6:
        return r3;
    L9:
        throw new IllegalArgumentException("Unable to parse " + r5);
    }

    public static StorageClass valueOf(String r1) {
        return (StorageClass) Enum.valueOf(StorageClass.class, r1);
    }

    public static StorageClass[] values() {
        return (StorageClass[]) $VALUES.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.storageClassString;
    }
}
