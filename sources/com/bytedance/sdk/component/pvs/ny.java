package com.bytedance.sdk.component.pvs;

/* JADX INFO: loaded from: classes.dex */
public final enum ny extends Enum<ny> {
    private static final /* synthetic */ ny[] Jd = null;
    public static final ny icD = null;
    public static final ny pvs = null;
    public static final ny vG = null;

    static {
        ny r0 = new ny("PUBLIC", 0);
        pvs = r0;
        ny r1 = new ny("PROTECTED", 1);
        icD = r1;
        ny r3 = new ny("PRIVATE", 2);
        vG = r3;
        Jd = new ny[]{r0, r1, r3};
    }

    private ny(String r1, int r2) {
        super(r1, r2);
    }

    public static ny valueOf(String r1) {
        return (ny) Enum.valueOf(ny.class, r1);
    }

    public static ny[] values() {
        return (ny[]) Jd.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        if (this != vG) goto L7;
        return "private";
    L7:
        if (this != icD) goto L10;
        return "protected";
    L10:
        return "public";
    }
}
