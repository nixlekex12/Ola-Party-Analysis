package com.xiaomi.push;

/* JADX INFO: loaded from: classes4.dex */
public final enum dc extends Enum<dc> {
    public static final dc a = null;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final /* synthetic */ dc[] f288a = null;
    public static final dc b = null;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private final int f289a;

    static {
        dc r0 = new dc("MISC_CONFIG", 0, 1);
        a = r0;
        dc r1 = new dc("PLUGIN_CONFIG", 1, 2);
        b = r1;
        f288a = new dc[]{r0, r1};
    }

    private dc(String r1, int r2, int r3) {
        super(r1, r2);
        this.f289a = r3;
    }

    public static dc a(int r1) {
        if (r1 == 1) goto L11;
        if (r1 == 2) goto L9;
        return null;
    L9:
        return b;
    L11:
        return a;
    }

    public static dc valueOf(String r1) {
        return (dc) Enum.valueOf(dc.class, r1);
    }

    public static dc[] values() {
        return (dc[]) f288a.clone();
    }

    public int a() {
        return this.f289a;
    }
}
