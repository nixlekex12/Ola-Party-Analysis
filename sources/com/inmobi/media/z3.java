package com.inmobi.media;

/* JADX INFO: loaded from: classes4.dex */
public final enum z3 extends Enum<z3> {
    public static final z3 a = null;
    public static final z3 b = null;
    public static final /* synthetic */ z3[] c = null;

    static {
        z3 r0 = new z3("URL", 0);
        a = r0;
        z3 r1 = new z3("HTML", 1);
        b = r1;
        c = new z3[]{r0, r1};
    }

    public z3(String r1, int r2) {
        super(r1, r2);
    }

    public static z3 valueOf(String r1) {
        return (z3) Enum.valueOf(z3.class, r1);
    }

    public static z3[] values() {
        return (z3[]) c.clone();
    }
}
