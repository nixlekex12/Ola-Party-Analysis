package com.bytedance.adsdk.lottie.NB;

import android.graphics.Path;
import android.util.JsonReader;
import java.io.IOException;
import java.util.Collections;

/* JADX INFO: loaded from: classes.dex */
class mnm {
    static com.bytedance.adsdk.lottie.vG.icD.NB pvs(JsonReader r14, com.bytedance.adsdk.lottie.sUS r15) throws IOException {
        com.bytedance.adsdk.lottie.vG.pvs.Jd r2 = null;
        Path.FillType r6 = Path.FillType.WINDING;
        String r4 = null;
        com.bytedance.adsdk.lottie.vG.icD.yiw r5 = null;
        com.bytedance.adsdk.lottie.vG.pvs.vG r7 = null;
        com.bytedance.adsdk.lottie.vG.pvs.sUS r9 = null;
        com.bytedance.adsdk.lottie.vG.pvs.sUS r10 = null;
        boolean r13 = false;
    L4:
        if (r14.hasNext() == false) goto L68;
        String r0 = r14.nextName();
        r0.hashCode();
        int r8 = -1;
        switch(r0.hashCode()) {
            case 101: goto L37;
            case 103: goto L33;
            case 111: goto L29;
            case 114: goto L25;
            case 115: goto L21;
            case 116: goto L17;
            case 3324: goto L13;
            case 3519: goto L9;
            default: goto L7;
        };
    L7:
        byte r1 = -1;
    L40:
        switch(r1) {
            case 0: goto L67;
            case 1: goto L56;
            case 2: goto L55;
            case 3: goto L51;
            case 4: goto L49;
            case 5: goto L45;
            case 6: goto L43;
            case 7: goto L42;
            default: goto L41;
        };
    L42:
        r4 = r14.nextString();
        goto L4
    L43:
        r13 = r14.nextBoolean();
        goto L4
    L45:
        if (r14.nextInt() != 1) goto L47;
        com.bytedance.adsdk.lottie.vG.icD.yiw r3 = com.bytedance.adsdk.lottie.vG.icD.yiw.pvs;
    L48:
        r5 = r3;
        goto L4
    L47:
        r3 = com.bytedance.adsdk.lottie.vG.icD.yiw.icD;
        goto L48
    L49:
        r9 = Jd.vG(r14, r15);
        goto L4
    L51:
        if (r14.nextInt() != 1) goto L53;
        Path.FillType r11 = Path.FillType.WINDING;
    L54:
        r6 = r11;
        goto L4
    L53:
        r11 = Path.FillType.EVEN_ODD;
        goto L54
    L55:
        r2 = Jd.icD(r14, r15);
        goto L4
    L56:
        r14.beginObject();
    L58:
        if (r14.hasNext() == false) goto L66;
        String r12 = r14.nextName();
        r12.hashCode();
        if (r12.equals("k") == false) goto L62;
        r7 = Jd.pvs(r14, r15, r8);
        goto L58
    L62:
        if (r12.equals("p") == false) goto L63;
        r8 = r14.nextInt();
        goto L58
    L63:
        r14.skipValue();
        goto L58
    L66:
        r14.endObject();
        goto L4
    L67:
        r10 = Jd.vG(r14, r15);
        goto L4
    L41:
        r14.skipValue();
        goto L4
    L9:
        if (r0.equals("nm") == false) goto L7;
        r1 = 7;
        goto L40
    L13:
        if (r0.equals("hd") == false) goto L7;
        r1 = 6;
        goto L40
    L17:
        if (r0.equals("t") == false) goto L7;
        r1 = 5;
        goto L40
    L21:
        if (r0.equals("s") == false) goto L7;
        r1 = 4;
        goto L40
    L25:
        if (r0.equals("r") == false) goto L7;
        r1 = 3;
        goto L40
    L29:
        if (r0.equals("o") == false) goto L7;
        r1 = 2;
        goto L40
    L33:
        if (r0.equals("g") == false) goto L7;
        r1 = 1;
        goto L40
    L37:
        if (r0.equals("e") == false) goto L7;
        r1 = 0;
        goto L40
    L68:
        if (r2 != null) goto L70;
        com.bytedance.adsdk.lottie.vG.pvs.Jd r16 = new com.bytedance.adsdk.lottie.vG.pvs.Jd(Collections.singletonList(new com.bytedance.adsdk.lottie.yiw.pvs(100)));
    L72:
        return new com.bytedance.adsdk.lottie.vG.icD.NB(r4, r5, r6, r7, r16, r9, r10, null, null, r13);
    L70:
        r16 = r2;
        goto L72
    }
}
