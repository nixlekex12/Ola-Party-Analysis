package com.bytedance.adsdk.lottie.NB;

import android.graphics.PointF;
import android.util.JsonReader;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
class sUS {
    static com.bytedance.adsdk.lottie.vG.icD.icD pvs(JsonReader r10, com.bytedance.adsdk.lottie.sUS r11, int r12) throws IOException {
        if (r12 != 3) goto L5;
        boolean r13 = true;
    L6:
        boolean r8 = r13;
        String r5 = null;
        com.bytedance.adsdk.lottie.vG.pvs.Ju<PointF, PointF> r6 = null;
        com.bytedance.adsdk.lottie.vG.pvs.sUS r7 = null;
        boolean r9 = false;
    L8:
        if (r10.hasNext() == false) goto L43;
        String r14 = r10.nextName();
        r14.hashCode();
        byte r3 = -1;
        switch(r14.hashCode()) {
            case 100: goto L29;
            case 112: goto L25;
            case 115: goto L21;
            case 3324: goto L17;
            case 3519: goto L13;
            default: goto L32;
        };
    L32:
        switch(r3) {
            case 0: goto L39;
            case 1: goto L37;
            case 2: goto L36;
            case 3: goto L35;
            case 4: goto L34;
            default: goto L33;
        };
    L34:
        r5 = r10.nextString();
        goto L8
    L35:
        r9 = r10.nextBoolean();
        goto L8
    L36:
        r7 = Jd.vG(r10, r11);
        goto L8
    L37:
        r6 = pvs.icD(r10, r11);
        goto L8
    L39:
        if (r10.nextInt() == 3) goto L40;
        r8 = false;
        goto L8
    L40:
        r8 = true;
        goto L8
    L33:
        r10.skipValue();
        goto L8
    L13:
        if (r14.equals("nm") == false) goto L32;
        r3 = 4;
        goto L32
    L17:
        if (r14.equals("hd") == false) goto L32;
        r3 = 3;
        goto L32
    L21:
        if (r14.equals("s") == false) goto L32;
        r3 = 2;
        goto L32
    L25:
        if (r14.equals("p") == false) goto L32;
        r3 = 1;
        goto L32
    L29:
        if (r14.equals("d") == false) goto L32;
        r3 = 0;
        goto L32
    L43:
        return new com.bytedance.adsdk.lottie.vG.icD.icD(r5, r6, r7, r8, r9);
    L5:
        r13 = false;
        goto L6
    }
}
