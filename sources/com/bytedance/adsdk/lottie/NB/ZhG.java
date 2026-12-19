package com.bytedance.adsdk.lottie.NB;

import android.util.JsonReader;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
class ZhG {
    static com.bytedance.adsdk.lottie.vG.icD.so pvs(JsonReader r11, com.bytedance.adsdk.lottie.sUS r12) throws IOException {
        r11.beginObject();
        com.bytedance.adsdk.lottie.vG.icD.so.pvs r1 = null;
        com.bytedance.adsdk.lottie.vG.pvs.so r2 = null;
        com.bytedance.adsdk.lottie.vG.pvs.Jd r3 = null;
        boolean r4 = false;
    L4:
        if (r11.hasNext() == false) goto L53;
        String r5 = r11.nextName();
        r5.hashCode();
        byte r7 = 3;
        switch(r5.hashCode()) {
            case 111: goto L21;
            case 3588: goto L17;
            case 104433: goto L13;
            case 3357091: goto L9;
            default: goto L7;
        };
    L7:
        byte r6 = -1;
    L24:
        switch(r6) {
            case 0: goto L52;
            case 1: goto L51;
            case 2: goto L50;
            case 3: goto L26;
            default: goto L25;
        };
    L26:
        String r8 = r11.nextString();
        r8.hashCode();
        switch(r8.hashCode()) {
            case 97: goto L41;
            case 105: goto L37;
            case 110: goto L33;
            case 115: goto L30;
            default: goto L28;
        };
    L28:
        r7 = -1;
    L44:
        switch(r7) {
            case 0: goto L49;
            case 1: goto L48;
            case 2: goto L47;
            case 3: goto L46;
            default: goto L49;
        };
    L47:
        r1 = com.bytedance.adsdk.lottie.vG.icD.so.pvs.Jd;
        goto L4
    L48:
        r12.pvs("Animation contains intersect masks. They are not supported but will be treated like add masks.");
        r1 = com.bytedance.adsdk.lottie.vG.icD.so.pvs.vG;
        goto L4
    L49:
        r1 = com.bytedance.adsdk.lottie.vG.icD.so.pvs.pvs;
        goto L4
    L46:
        r1 = com.bytedance.adsdk.lottie.vG.icD.so.pvs.icD;
        goto L4
    L30:
        if (r8.equals("s") == true) goto L44;
    L33:
        if (r8.equals("n") == false) goto L28;
        r7 = 2;
        goto L44
    L37:
        if (r8.equals("i") == false) goto L28;
        r7 = 1;
        goto L44
    L41:
        if (r8.equals("a") == false) goto L28;
        r7 = 0;
        goto L44
    L50:
        r4 = r11.nextBoolean();
        goto L4
    L51:
        r2 = Jd.NB(r11, r12);
        goto L4
    L52:
        r3 = Jd.icD(r11, r12);
        goto L4
    L25:
        r11.skipValue();
        goto L4
    L9:
        if (r5.equals("mode") == false) goto L7;
        r6 = 3;
        goto L24
    L13:
        if (r5.equals("inv") == false) goto L7;
        r6 = 2;
        goto L24
    L17:
        if (r5.equals("pt") == false) goto L7;
        r6 = 1;
        goto L24
    L21:
        if (r5.equals("o") == false) goto L7;
        r6 = 0;
        goto L24
    L53:
        r11.endObject();
        return new com.bytedance.adsdk.lottie.vG.icD.so(r1, r2, r3, r4);
    }
}
