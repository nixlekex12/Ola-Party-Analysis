package com.iab.omid.library.bytedance2.walking;

/* JADX INFO: loaded from: classes4.dex */
public final enum c extends Enum<c> {
    public static final c a = null;
    public static final c b = null;
    public static final c c = null;
    private static final /* synthetic */ c[] d = null;

    static {
        c r0 = new c("PARENT_VIEW", 0);
        a = r0;
        c r1 = new c("OBSTRUCTION_VIEW", 1);
        b = r1;
        c r3 = new c("UNDERLYING_VIEW", 2);
        c = r3;
        d = new c[]{r0, r1, r3};
    }

    private c(String r1, int r2) {
        super(r1, r2);
    }

    public static c valueOf(String r1) {
        return (c) Enum.valueOf(c.class, r1);
    }

    public static c[] values() {
        return (c[]) d.clone();
    }
}
