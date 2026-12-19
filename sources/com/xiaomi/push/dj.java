package com.xiaomi.push;

/* JADX INFO: loaded from: classes4.dex */
public final enum dj extends Enum<dj> {
    public static final dj a = null;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final /* synthetic */ dj[] f343a = null;
    public static final dj b = null;
    public static final dj c = null;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private final int f344a;

    static {
        dj r0 = new dj("RegIdExpired", 0, 0);
        a = r0;
        dj r1 = new dj("PackageUnregistered", 1, 1);
        b = r1;
        dj r3 = new dj("Init", 2, 2);
        c = r3;
        f343a = new dj[]{r0, r1, r3};
    }

    private dj(String r1, int r2, int r3) {
        super(r1, r2);
        this.f344a = r3;
    }

    public static dj a(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return null;
    L10:
        return c;
    L12:
        return b;
    L14:
        return a;
    }

    public static dj valueOf(String r1) {
        return (dj) Enum.valueOf(dj.class, r1);
    }

    public static dj[] values() {
        return (dj[]) f343a.clone();
    }

    public int a() {
        return this.f344a;
    }
}
