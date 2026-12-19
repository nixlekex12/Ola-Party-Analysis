package com.inmobi.media;

/* JADX INFO: loaded from: classes4.dex */
public final enum hb extends Enum<hb> {
    public static final hb b = null;
    public static final hb c = null;
    public static final hb d = null;
    public static final hb e = null;
    public static final hb f = null;
    public static final /* synthetic */ hb[] g = null;
    public final int a;

    static {
        hb r0 = new hb("HIGHEST", 0, 0);
        b = r0;
        hb r1 = new hb("HIGH", 1, 1);
        c = r1;
        hb r3 = new hb("MEDIUM", 2, 2);
        d = r3;
        hb r5 = new hb("LOW", 3, 3);
        e = r5;
        hb r7 = new hb("LOWEST", 4, 4);
        f = r7;
        g = new hb[]{r0, r1, r3, r5, r7};
    }

    public hb(String r1, int r2, int r3) {
        super(r1, r2);
        this.a = r3;
    }

    public static hb valueOf(String r1) {
        return (hb) Enum.valueOf(hb.class, r1);
    }

    public static hb[] values() {
        return (hb[]) g.clone();
    }
}
