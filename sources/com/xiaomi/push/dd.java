package com.xiaomi.push;

/* JADX INFO: loaded from: classes4.dex */
public final enum dd extends Enum<dd> {
    public static final dd a = null;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final /* synthetic */ dd[] f290a = null;
    public static final dd b = null;
    public static final dd c = null;
    public static final dd d = null;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private final int f291a;

    static {
        dd r0 = new dd("INT", 0, 1);
        a = r0;
        dd r1 = new dd("LONG", 1, 2);
        b = r1;
        dd r4 = new dd("STRING", 2, 3);
        c = r4;
        dd r6 = new dd("BOOLEAN", 3, 4);
        d = r6;
        f290a = new dd[]{r0, r1, r4, r6};
    }

    private dd(String r1, int r2, int r3) {
        super(r1, r2);
        this.f291a = r3;
    }

    public static dd a(int r1) {
        if (r1 == 1) goto L19;
        if (r1 == 2) goto L17;
        if (r1 == 3) goto L15;
        if (r1 == 4) goto L13;
        return null;
    L13:
        return d;
    L15:
        return c;
    L17:
        return b;
    L19:
        return a;
    }

    public static dd valueOf(String r1) {
        return (dd) Enum.valueOf(dd.class, r1);
    }

    public static dd[] values() {
        return (dd[]) f290a.clone();
    }
}
