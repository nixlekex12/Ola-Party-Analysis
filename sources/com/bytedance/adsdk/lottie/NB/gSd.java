package com.bytedance.adsdk.lottie.NB;

import android.graphics.Path;
import android.util.JsonReader;
import java.io.IOException;
import java.util.Collections;

/* JADX INFO: loaded from: classes.dex */
class gSd {
    static com.bytedance.adsdk.lottie.vG.icD.bNS pvs(JsonReader r11, com.bytedance.adsdk.lottie.sUS r12) throws IOException {
        com.bytedance.adsdk.lottie.vG.pvs.Jd r2 = null;
        String r4 = null;
        com.bytedance.adsdk.lottie.vG.pvs.pvs r7 = null;
        int r3 = 1;
        boolean r5 = false;
        boolean r9 = false;
    L4:
        if (r11.hasNext() == false) goto L40;
        String r6 = r11.nextName();
        r6.hashCode();
        byte r8 = -1;
        switch(r6.hashCode()) {
            case -396065730: goto L29;
            case 99: goto L25;
            case 111: goto L21;
            case 114: goto L17;
            case 3324: goto L13;
            case 3519: goto L9;
            default: goto L32;
        };
    L32:
        switch(r8) {
            case 0: goto L39;
            case 1: goto L38;
            case 2: goto L37;
            case 3: goto L36;
            case 4: goto L35;
            case 5: goto L34;
            default: goto L33;
        };
    L34:
        r4 = r11.nextString();
        goto L4
    L35:
        r9 = r11.nextBoolean();
        goto L4
    L36:
        r3 = r11.nextInt();
        goto L4
    L37:
        r2 = Jd.icD(r11, r12);
        goto L4
    L38:
        r7 = Jd.yiw(r11, r12);
        goto L4
    L39:
        r5 = r11.nextBoolean();
        goto L4
    L33:
        r11.skipValue();
        goto L4
    L9:
        if (r6.equals("nm") == false) goto L32;
        r8 = 5;
        goto L32
    L13:
        if (r6.equals("hd") == false) goto L32;
        r8 = 4;
        goto L32
    L17:
        if (r6.equals("r") == false) goto L32;
        r8 = 3;
        goto L32
    L21:
        if (r6.equals("o") == false) goto L32;
        r8 = 2;
        goto L32
    L25:
        if (r6.equals("c") == false) goto L32;
        r8 = 1;
        goto L32
    L29:
        if (r6.equals("fillEnabled") == false) goto L32;
        r8 = 0;
        goto L32
    L40:
        if (r2 != null) goto L42;
        r2 = new com.bytedance.adsdk.lottie.vG.pvs.Jd(Collections.singletonList(new com.bytedance.adsdk.lottie.yiw.pvs(100)));
    L42:
        com.bytedance.adsdk.lottie.vG.pvs.Jd r10 = r2;
        if (r3 != 1) goto L45;
        Path.FillType r13 = Path.FillType.WINDING;
    L47:
        return new com.bytedance.adsdk.lottie.vG.icD.bNS(r4, r5, r13, r7, r10, r9);
    L45:
        r13 = Path.FillType.EVEN_ODD;
        goto L47
    }
}
