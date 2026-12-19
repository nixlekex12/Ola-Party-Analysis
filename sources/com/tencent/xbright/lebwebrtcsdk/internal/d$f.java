package com.tencent.xbright.lebwebrtcsdk.internal;

/* JADX INFO: loaded from: classes4.dex */
public final enum d$f extends Enum<d$f> {
    public static final d$f b = null;
    public static final d$f c = null;
    public static final d$f d = null;
    public static final /* synthetic */ d$f[] e = null;
    public final int a;

    static {
        d$f r0 = new d$f("END_BY_NORMAL_EXIT", 0, 0);
        b = r0;
        d$f r1 = new d$f("END_BY_START_FAILED", 1, 1);
        c = r1;
        d$f r3 = new d$f("END_BY_PLAYBACK_FAILED", 2, 2);
        d = r3;
        e = new d$f[]{r0, r1, r3};
    }

    public d$f(String r1, int r2, int r3) {
        super(r1, r2);
        this.a = r3;
    }

    public static d$f valueOf(String r1) {
        return (d$f) Enum.valueOf(d$f.class, r1);
    }

    public static d$f[] values() {
        return (d$f[]) e.clone();
    }

    public int a() {
        return this.a;
    }
}
