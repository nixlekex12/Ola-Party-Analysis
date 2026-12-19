package com.bytedance.adsdk.lottie.NB;

import android.graphics.PointF;
import android.util.JsonReader;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
class gA {
    static com.bytedance.adsdk.lottie.vG.icD.qh pvs(JsonReader r9, com.bytedance.adsdk.lottie.sUS r10) throws IOException {
        String r3 = null;
        com.bytedance.adsdk.lottie.vG.pvs.Ju<PointF, PointF> r4 = null;
        com.bytedance.adsdk.lottie.vG.pvs.sUS r5 = null;
        com.bytedance.adsdk.lottie.vG.pvs.icD r6 = null;
        boolean r7 = false;
    L4:
        if (r9.hasNext() == false) goto L36;
        String r1 = r9.nextName();
        r1.hashCode();
        byte r2 = -1;
        switch(r1.hashCode()) {
            case 112: goto L25;
            case 114: goto L21;
            case 115: goto L17;
            case 3324: goto L13;
            case 3519: goto L9;
            default: goto L28;
        };
    L28:
        switch(r2) {
            case 0: goto L34;
            case 1: goto L33;
            case 2: goto L32;
            case 3: goto L31;
            case 4: goto L30;
            default: goto L29;
        };
    L30:
        r3 = r9.nextString();
        goto L4
    L31:
        r7 = r9.nextBoolean();
        goto L4
    L32:
        r5 = Jd.vG(r9, r10);
        goto L4
    L33:
        r6 = Jd.pvs(r9, r10);
        goto L4
    L34:
        r4 = pvs.icD(r9, r10);
        goto L4
    L29:
        r9.skipValue();
        goto L4
    L9:
        if (r1.equals("nm") == false) goto L28;
        r2 = 4;
        goto L28
    L13:
        if (r1.equals("hd") == false) goto L28;
        r2 = 3;
        goto L28
    L17:
        if (r1.equals("s") == false) goto L28;
        r2 = 2;
        goto L28
    L21:
        if (r1.equals("r") == false) goto L28;
        r2 = 1;
        goto L28
    L25:
        if (r1.equals("p") == false) goto L28;
        r2 = 0;
        goto L28
    L36:
        return new com.bytedance.adsdk.lottie.vG.icD.qh(r3, r4, r5, r6, r7);
    }
}
