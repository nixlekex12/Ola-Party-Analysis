package com.inmobi.media;

/* JADX INFO: loaded from: classes4.dex */
public final enum i7 extends Enum<i7> {
    public static final i7 a = null;
    public static final i7 b = null;
    public static final i7 c = null;
    public static final i7 d = null;
    public static final /* synthetic */ i7[] e = null;

    static {
        i7 r0 = new i7("INFO", 0);
        a = r0;
        i7 r1 = new i7("DEBUG", 1);
        b = r1;
        i7 r3 = new i7("ERROR", 2);
        c = r3;
        i7 r5 = new i7("STATE", 3);
        d = r5;
        e = new i7[]{r0, r1, r3, r5};
    }

    public i7(String r1, int r2) {
        super(r1, r2);
    }

    public static i7 valueOf(String r1) {
        return (i7) Enum.valueOf(i7.class, r1);
    }

    public static i7[] values() {
        return (i7[]) e.clone();
    }
}
