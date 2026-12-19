package com.inmobi.media;

/* JADX INFO: loaded from: classes4.dex */
public final enum va extends Enum<va> {
    public static final va a = null;
    public static final va b = null;
    public static final va c = null;
    public static final va d = null;
    public static final /* synthetic */ va[] e = null;

    static {
        va r0 = new va("PORTRAIT", 0);
        a = r0;
        va r1 = new va("LANDSCAPE", 1);
        b = r1;
        va r3 = new va("REVERSE_PORTRAIT", 2);
        c = r3;
        va r5 = new va("REVERSE_LANDSCAPE", 3);
        d = r5;
        e = new va[]{r0, r1, r3, r5};
    }

    public va(String r1, int r2) {
        super(r1, r2);
    }

    public static va valueOf(String r1) {
        return (va) Enum.valueOf(va.class, r1);
    }

    public static va[] values() {
        return (va[]) e.clone();
    }
}
