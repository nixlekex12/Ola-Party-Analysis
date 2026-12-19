package com.bytedance.adsdk.lottie.NB;

import android.graphics.PointF;
import android.util.JsonReader;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
class ae {
    static com.bytedance.adsdk.lottie.vG.icD.Wyp pvs(JsonReader r19, com.bytedance.adsdk.lottie.sUS r20, int r21) throws IOException {
        if (r21 != 3) goto L5;
        boolean r5 = true;
    L6:
        boolean r18 = r5;
        String r8 = null;
        com.bytedance.adsdk.lottie.vG.icD.Wyp.pvs r9 = null;
        com.bytedance.adsdk.lottie.vG.pvs.icD r10 = null;
        com.bytedance.adsdk.lottie.vG.pvs.Ju<PointF, PointF> r11 = null;
        com.bytedance.adsdk.lottie.vG.pvs.icD r12 = null;
        com.bytedance.adsdk.lottie.vG.pvs.icD r13 = null;
        com.bytedance.adsdk.lottie.vG.pvs.icD r14 = null;
        com.bytedance.adsdk.lottie.vG.pvs.icD r15 = null;
        com.bytedance.adsdk.lottie.vG.pvs.icD r16 = null;
        boolean r17 = false;
    L8:
        if (r19.hasNext() == false) goto L73;
        String r6 = r19.nextName();
        r6.hashCode();
        byte r7 = -1;
        switch(r6.hashCode()) {
            case 100: goto L53;
            case 112: goto L49;
            case 114: goto L45;
            case 3324: goto L41;
            case 3369: goto L37;
            case 3370: goto L33;
            case 3519: goto L29;
            case 3555: goto L25;
            case 3556: goto L21;
            case 3588: goto L17;
            case 3686: goto L13;
            default: goto L56;
        };
    L56:
        switch(r7) {
            case 0: goto L69;
            case 1: goto L67;
            case 2: goto L66;
            case 3: goto L65;
            case 4: goto L64;
            case 5: goto L63;
            case 6: goto L62;
            case 7: goto L61;
            case 8: goto L60;
            case 9: goto L59;
            case 10: goto L58;
            default: goto L57;
        };
    L58:
        r9 = com.bytedance.adsdk.lottie.vG.icD.Wyp.pvs.pvs(r19.nextInt());
        goto L8
    L59:
        r10 = Jd.pvs(r19, r20, false);
        goto L8
    L60:
        r16 = Jd.pvs(r19, r20, false);
        goto L8
    L61:
        r14 = Jd.pvs(r19, r20);
        goto L8
    L62:
        r8 = r19.nextString();
        goto L8
    L63:
        r15 = Jd.pvs(r19, r20, false);
        goto L8
    L64:
        r13 = Jd.pvs(r19, r20);
        goto L8
    L65:
        r17 = r19.nextBoolean();
        goto L8
    L66:
        r12 = Jd.pvs(r19, r20, false);
        goto L8
    L67:
        r11 = pvs.icD(r19, r20);
        goto L8
    L69:
        if (r19.nextInt() == 3) goto L70;
        r18 = false;
        goto L8
    L70:
        r18 = true;
        goto L8
    L57:
        r19.skipValue();
        goto L8
    L13:
        if (r6.equals("sy") == false) goto L56;
        r7 = 10;
        goto L56
    L17:
        if (r6.equals("pt") == false) goto L56;
        r7 = 9;
        goto L56
    L21:
        if (r6.equals("os") == false) goto L56;
        r7 = 8;
        goto L56
    L25:
        if (r6.equals("or") == false) goto L56;
        r7 = 7;
        goto L56
    L29:
        if (r6.equals("nm") == false) goto L56;
        r7 = 6;
        goto L56
    L33:
        if (r6.equals("is") == false) goto L56;
        r7 = 5;
        goto L56
    L37:
        if (r6.equals("ir") == false) goto L56;
        r7 = 4;
        goto L56
    L41:
        if (r6.equals("hd") == false) goto L56;
        r7 = 3;
        goto L56
    L45:
        if (r6.equals("r") == false) goto L56;
        r7 = 2;
        goto L56
    L49:
        if (r6.equals("p") == false) goto L56;
        r7 = 1;
        goto L56
    L53:
        if (r6.equals("d") == false) goto L56;
        r7 = 0;
        goto L56
    L73:
        return new com.bytedance.adsdk.lottie.vG.icD.Wyp(r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18);
    L5:
        r5 = false;
        goto L6
    }
}
