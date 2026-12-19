package com.bytedance.adsdk.pvs.icD.Jd;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes.dex */
public final enum Jd extends Enum<Jd> implements NB {
    public static final Jd Jd = null;
    public static final Jd NB = null;
    public static final Jd icD = null;
    public static final Jd pvs = null;
    private static final Map<String, Jd> sUS = null;
    private static final /* synthetic */ Jd[] so = null;
    public static final Jd vG = null;
    private final String yiw;

    static {
        Jd r0 = new Jd("LEFT_PAREN", 0, "(");
        pvs = r0;
        Jd r1 = new Jd("RIGHT_PAREN", 1, ")");
        icD = r1;
        Jd r3 = new Jd("LEFT_BRACKET", 2, "[");
        vG = r3;
        Jd r5 = new Jd("RIGHT_BRACKET", 3, "]");
        Jd = r5;
        Jd r7 = new Jd("COMMA", 4, ",");
        NB = r7;
        so = new Jd[]{r0, r1, r3, r5, r7};
        HashMap r2 = new HashMap(TJ.FLAG_FORCESSE3);
        sUS = r2;
        Iterator r4 = r2.values().iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        Jd r6 = (Jd) r4.next();
        sUS.put(r6.pvs(), r6);
        goto L4
    }

    private Jd(String r1, int r2, String r3) {
        super(r1, r2);
        this.yiw = r3;
    }

    public static boolean pvs(NB r0) {
        return r0 instanceof Jd;
    }

    public static Jd valueOf(String r1) {
        return (Jd) Enum.valueOf(Jd.class, r1);
    }

    public static Jd[] values() {
        return (Jd[]) so.clone();
    }

    public String pvs() {
        return this.yiw;
    }
}
