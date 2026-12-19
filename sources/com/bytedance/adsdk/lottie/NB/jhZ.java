package com.bytedance.adsdk.lottie.NB;

import android.util.JsonReader;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
class jhZ {
    static com.bytedance.adsdk.lottie.vG.icD.zM pvs(JsonReader r10, com.bytedance.adsdk.lottie.sUS r11) throws IOException {
        String r3 = null;
        com.bytedance.adsdk.lottie.vG.icD.zM.pvs r4 = null;
        com.bytedance.adsdk.lottie.vG.pvs.icD r5 = null;
        com.bytedance.adsdk.lottie.vG.pvs.icD r6 = null;
        com.bytedance.adsdk.lottie.vG.pvs.icD r7 = null;
        boolean r8 = false;
    L4:
        if (r10.hasNext() == false) goto L41;
        String r1 = r10.nextName();
        r1.hashCode();
        byte r2 = -1;
        switch(r1.hashCode()) {
            case 101: goto L29;
            case 109: goto L25;
            case 111: goto L21;
            case 115: goto L17;
            case 3324: goto L13;
            case 3519: goto L9;
            default: goto L32;
        };
    L32:
        switch(r2) {
            case 0: goto L39;
            case 1: goto L38;
            case 2: goto L37;
            case 3: goto L36;
            case 4: goto L35;
            case 5: goto L34;
            default: goto L33;
        };
    L34:
        r3 = r10.nextString();
        goto L4
    L35:
        r8 = r10.nextBoolean();
        goto L4
    L36:
        r5 = Jd.pvs(r10, r11, false);
        goto L4
    L37:
        r7 = Jd.pvs(r10, r11, false);
        goto L4
    L38:
        r4 = com.bytedance.adsdk.lottie.vG.icD.zM.pvs.pvs(r10.nextInt());
        goto L4
    L39:
        r6 = Jd.pvs(r10, r11, false);
        goto L4
    L33:
        r10.skipValue();
        goto L4
    L9:
        if (r1.equals("nm") == false) goto L32;
        r2 = 5;
        goto L32
    L13:
        if (r1.equals("hd") == false) goto L32;
        r2 = 4;
        goto L32
    L17:
        if (r1.equals("s") == false) goto L32;
        r2 = 3;
        goto L32
    L21:
        if (r1.equals("o") == false) goto L32;
        r2 = 2;
        goto L32
    L25:
        if (r1.equals("m") == false) goto L32;
        r2 = 1;
        goto L32
    L29:
        if (r1.equals("e") == false) goto L32;
        r2 = 0;
        goto L32
    L41:
        return new com.bytedance.adsdk.lottie.vG.icD.zM(r3, r4, r5, r6, r7, r8);
    }
}
