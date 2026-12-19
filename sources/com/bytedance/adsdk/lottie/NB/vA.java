package com.bytedance.adsdk.lottie.NB;

import android.util.JsonReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: loaded from: classes.dex */
class vA {
    static com.bytedance.adsdk.lottie.vG.icD.sUS pvs(JsonReader r23, com.bytedance.adsdk.lottie.sUS r24) throws IOException {
        ArrayList r11 = new ArrayList();
        String r3 = null;
        com.bytedance.adsdk.lottie.vG.icD.yiw r4 = null;
        com.bytedance.adsdk.lottie.vG.pvs.vG r5 = null;
        com.bytedance.adsdk.lottie.vG.pvs.sUS r6 = null;
        com.bytedance.adsdk.lottie.vG.pvs.sUS r7 = null;
        com.bytedance.adsdk.lottie.vG.pvs.icD r8 = null;
        com.bytedance.adsdk.lottie.vG.icD.cR.pvs r9 = null;
        com.bytedance.adsdk.lottie.vG.icD.cR.icD r10 = null;
        float r12 = 0.0f;
        com.bytedance.adsdk.lottie.vG.pvs.icD r13 = null;
        boolean r14 = false;
        com.bytedance.adsdk.lottie.vG.pvs.Jd r15 = null;
    L4:
        if (r23.hasNext() == false) goto L116;
        String r2 = r23.nextName();
        r2.hashCode();
        r14 = r14;
        com.bytedance.adsdk.lottie.vG.pvs.icD r19 = r13;
        float r21 = r12;
        switch(r2.hashCode()) {
            case 100: goto L53;
            case 101: goto L49;
            case 103: goto L45;
            case 111: goto L41;
            case 115: goto L37;
            case 116: goto L33;
            case 119: goto L29;
            case 3324: goto L25;
            case 3447: goto L21;
            case 3454: goto L17;
            case 3487: goto L13;
            case 3519: goto L9;
            default: goto L7;
        };
    L7:
        byte r16 = -1;
    L56:
        switch(r16) {
            case 0: goto L85;
            case 1: goto L84;
            case 2: goto L73;
            case 3: goto L72;
            case 4: goto L71;
            case 5: goto L67;
            case 6: goto L65;
            case 7: goto L64;
            case 8: goto L63;
            case 9: goto L62;
            case 10: goto L61;
            case 11: goto L58;
            default: goto L57;
        };
    L58:
        r3 = r23.nextString();
    L59:
        r14 = r14;
    L60:
        r13 = r19;
        r12 = r21;
        goto L4
    L61:
        r12 = (float) r23.nextDouble();
        r14 = r14;
        r13 = r19;
        goto L4
    L62:
        r10 = com.bytedance.adsdk.lottie.vG.icD.cR.icD.values()[r23.nextInt() - 1];
        goto L59
    L63:
        r9 = com.bytedance.adsdk.lottie.vG.icD.cR.pvs.values()[r23.nextInt() - 1];
        goto L59
    L64:
        r14 = r23.nextBoolean();
        goto L60
    L65:
        r8 = Jd.pvs(r23, r24);
        goto L59
    L67:
        if (r23.nextInt() != 1) goto L69;
        com.bytedance.adsdk.lottie.vG.icD.yiw r1 = com.bytedance.adsdk.lottie.vG.icD.yiw.pvs;
    L70:
        r4 = r1;
        goto L59
    L69:
        r1 = com.bytedance.adsdk.lottie.vG.icD.yiw.icD;
        goto L70
    L71:
        r6 = Jd.vG(r23, r24);
        goto L59
    L72:
        r15 = Jd.icD(r23, r24);
        goto L59
    L73:
        r23.beginObject();
        int r17 = -1;
    L75:
        if (r23.hasNext() == false) goto L83;
        String r18 = r23.nextName();
        r18.hashCode();
        if (r18.equals("k") == false) goto L79;
        r5 = Jd.pvs(r23, r24, r17);
        goto L75
    L79:
        if (r18.equals("p") == false) goto L80;
        r17 = r23.nextInt();
        goto L75
    L80:
        r23.skipValue();
        goto L75
    L83:
        r23.endObject();
        goto L59
    L84:
        r7 = Jd.vG(r23, r24);
        goto L59
    L57:
        r23.skipValue();
        com.bytedance.adsdk.lottie.vG.icD.cR.pvs r22 = r9;
        com.bytedance.adsdk.lottie.vG.icD.cR.icD r20 = r10;
        r13 = r19;
    L115:
        r10 = r20;
        r12 = r21;
        r9 = r22;
        goto L4
    L85:
        r23.beginArray();
    L87:
        if (r23.hasNext() == false) goto L110;
        r23.beginObject();
        com.bytedance.adsdk.lottie.vG.pvs.icD r25 = null;
        String r110 = null;
    L90:
        if (r23.hasNext() == false) goto L99;
        com.bytedance.adsdk.lottie.vG.icD.cR.icD r26 = r10;
        String r111 = r23.nextName();
        r111.hashCode();
        com.bytedance.adsdk.lottie.vG.icD.cR.pvs r27 = r9;
        if (r111.equals("n") == false) goto L94;
        r110 = r23.nextString();
    L98:
        r10 = r26;
        r9 = r27;
        goto L90
    L94:
        if (r111.equals("v") == true) goto L96;
        r23.skipValue();
        goto L98
    L96:
        r25 = Jd.pvs(r23, r24);
        goto L98
    L99:
        r9 = r9;
        r10 = r10;
        r23.endObject();
        if (r110.equals("o") == true) goto L101;
        if (r110.equals("d") == false) goto L105;
    L108:
        r24.pvs(true);
        r11.add(r25);
        goto L87
    L105:
        if (r110.equals("g") == false) goto L87;
    L101:
        r19 = r25;
        goto L87
    L110:
        r22 = r9;
        r20 = r10;
        r23.endArray();
        if (r11.size() != 1) goto L113;
        r11.add(r11.get(0));
        r13 = r19;
        goto L115
    L113:
        r13 = r19;
        goto L115
    L9:
        if (r2.equals("nm") == false) goto L7;
        r16 = 11;
        goto L56
    L13:
        if (r2.equals("ml") == false) goto L7;
        r16 = 10;
        goto L56
    L17:
        if (r2.equals("lj") == false) goto L7;
        r16 = 9;
        goto L56
    L21:
        if (r2.equals("lc") == false) goto L7;
        r16 = 8;
        goto L56
    L25:
        if (r2.equals("hd") == false) goto L7;
        r16 = 7;
        goto L56
    L29:
        if (r2.equals("w") == false) goto L7;
        r16 = 6;
        goto L56
    L33:
        if (r2.equals("t") == false) goto L7;
        r16 = 5;
        goto L56
    L37:
        if (r2.equals("s") == false) goto L7;
        r16 = 4;
        goto L56
    L41:
        if (r2.equals("o") == false) goto L7;
        r16 = 3;
        goto L56
    L45:
        if (r2.equals("g") == false) goto L7;
        r16 = 2;
        goto L56
    L49:
        if (r2.equals("e") == false) goto L7;
        r16 = 1;
        goto L56
    L53:
        if (r2.equals("d") == false) goto L7;
        r16 = 0;
        goto L56
    L116:
        com.bytedance.adsdk.lottie.vG.icD.cR.pvs r28 = r9;
        com.bytedance.adsdk.lottie.vG.icD.cR.icD r29 = r10;
        float r210 = r12;
        com.bytedance.adsdk.lottie.vG.pvs.icD r112 = r13;
        boolean r113 = r14;
        if (r15 != null) goto L120;
        r15 = new com.bytedance.adsdk.lottie.vG.pvs.Jd(Collections.singletonList(new com.bytedance.adsdk.lottie.yiw.pvs(100)));
    L120:
        return new com.bytedance.adsdk.lottie.vG.icD.sUS(r3, r4, r5, r15, r6, r7, r8, r28, r29, r210, r11, r112, r113);
    }
}
