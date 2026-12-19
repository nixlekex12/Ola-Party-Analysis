package com.bykv.vk.openvk.preload.a.d;

/* JADX INFO: loaded from: classes.dex */
public final enum b extends Enum<b> {
    public static final b a = null;
    public static final b b = null;
    public static final b c = null;
    public static final b d = null;
    public static final b e = null;
    public static final b f = null;
    public static final b g = null;
    public static final b h = null;
    public static final b i = null;
    public static final b j = null;
    private static final /* synthetic */ b[] k = null;

    static {
        b r0 = new b("BEGIN_ARRAY", 0);
        a = r0;
        b r1 = new b("END_ARRAY", 1);
        b = r1;
        b r3 = new b("BEGIN_OBJECT", 2);
        c = r3;
        b r5 = new b("END_OBJECT", 3);
        d = r5;
        b r7 = new b("NAME", 4);
        e = r7;
        b r9 = new b("STRING", 5);
        f = r9;
        b r11 = new b("NUMBER", 6);
        g = r11;
        b r13 = new b("BOOLEAN", 7);
        h = r13;
        b r15 = new b("NULL", 8);
        i = r15;
        b r14 = new b("END_DOCUMENT", 9);
        j = r14;
        k = new b[]{r0, r1, r3, r5, r7, r9, r11, r13, r15, r14};
    }

    private b(String r1, int r2) {
        super(r1, r2);
    }

    public static b valueOf(String r1) {
        return (b) Enum.valueOf(b.class, r1);
    }

    public static b[] values() {
        return (b[]) k.clone();
    }
}
