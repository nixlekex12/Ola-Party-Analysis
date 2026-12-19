package com.bytedance.adsdk.pvs.icD.Jd;

import java.util.HashMap;
import java.util.Map;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes.dex */
public final enum pvs extends Enum<pvs> implements NB {
    private static final Map<String, pvs> Jd = null;
    private static final /* synthetic */ pvs[] NB = null;
    public static final pvs icD = null;
    public static final pvs pvs = null;
    public static final pvs vG = null;

    static {
        int r2 = 0;
        pvs r0 = new pvs("TRUE", 0);
        pvs = r0;
        pvs r1 = new pvs("FALSE", 1);
        icD = r1;
        pvs r3 = new pvs("NULL", 2);
        vG = r3;
        NB = new pvs[]{r0, r1, r3};
        Jd = new HashMap(TJ.FLAG_FORCESSE3);
        pvs[] r4 = values();
        int r5 = r4.length;
    L3:
        if (r2 >= r5) goto L5;
        pvs r6 = r4[r2];
        Jd.put(r6.name().toLowerCase(), r6);
        r2 = r2 + 1;
        goto L3
    }

    private pvs(String r1, int r2) {
        super(r1, r2);
    }

    public static pvs pvs(String r1) {
        return Jd.get(r1.toLowerCase());
    }

    public static pvs valueOf(String r1) {
        return (pvs) Enum.valueOf(pvs.class, r1);
    }

    public static pvs[] values() {
        return (pvs[]) NB.clone();
    }
}
