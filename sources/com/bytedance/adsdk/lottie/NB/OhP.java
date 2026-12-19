package com.bytedance.adsdk.lottie.NB;

import android.util.JsonReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: loaded from: classes.dex */
class OhP {
    static com.bytedance.adsdk.lottie.vG.icD.cR pvs(JsonReader r18, com.bytedance.adsdk.lottie.sUS r19) throws IOException {
        ArrayList r3 = new ArrayList();
        String r2 = null;
        com.bytedance.adsdk.lottie.vG.pvs.icD r4 = null;
        com.bytedance.adsdk.lottie.vG.pvs.pvs r5 = null;
        com.bytedance.adsdk.lottie.vG.pvs.icD r6 = null;
        com.bytedance.adsdk.lottie.vG.icD.cR.pvs r7 = null;
        com.bytedance.adsdk.lottie.vG.icD.cR.icD r8 = null;
        float r9 = 0.0f;
        boolean r10 = false;
        com.bytedance.adsdk.lottie.vG.pvs.Jd r11 = null;
    L4:
        if (r18.hasNext() == false) goto L92;
        String r12 = r18.nextName();
        r12.hashCode();
        switch(r12.hashCode()) {
            case 99: goto L41;
            case 100: goto L37;
            case 111: goto L33;
            case 119: goto L29;
            case 3324: goto L25;
            case 3447: goto L21;
            case 3454: goto L17;
            case 3487: goto L13;
            case 3519: goto L9;
            default: goto L7;
        };
    L7:
        byte r13 = -1;
    L44:
        switch(r13) {
            case 0: goto L91;
            case 1: goto L54;
            case 2: goto L53;
            case 3: goto L52;
            case 4: goto L51;
            case 5: goto L50;
            case 6: goto L49;
            case 7: goto L48;
            case 8: goto L47;
            default: goto L45;
        };
    L47:
        r2 = r18.nextString();
        goto L4
    L48:
        r9 = (float) r18.nextDouble();
        goto L4
    L49:
        r8 = com.bytedance.adsdk.lottie.vG.icD.cR.icD.values()[r18.nextInt() - 1];
        goto L4
    L50:
        r7 = com.bytedance.adsdk.lottie.vG.icD.cR.pvs.values()[r18.nextInt() - 1];
        goto L4
    L51:
        r10 = r18.nextBoolean();
        goto L4
    L52:
        r6 = Jd.pvs(r18, r19);
        goto L4
    L53:
        r11 = Jd.icD(r18, r19);
        goto L4
    L91:
        r5 = Jd.yiw(r18, r19);
        goto L4
    L45:
        r18.skipValue();
        goto L4
    L54:
        r18.beginArray();
    L56:
        if (r18.hasNext() == false) goto L88;
        r18.beginObject();
        String r14 = null;
        com.bytedance.adsdk.lottie.vG.pvs.icD r15 = null;
    L59:
        if (r18.hasNext() == false) goto L68;
        String r0 = r18.nextName();
        r0.hashCode();
        if (r0.equals("n") == false) goto L63;
        r14 = r18.nextString();
        goto L59
    L63:
        if (r0.equals("v") == true) goto L65;
        r18.skipValue();
        goto L59
    L65:
        r15 = Jd.pvs(r18, r19);
        goto L59
    L68:
        r18.endObject();
        r14.hashCode();
        switch(r14.hashCode()) {
            case 100: goto L80;
            case 103: goto L76;
            case 111: goto L72;
            default: goto L70;
        };
    L70:
        byte r1 = -1;
    L83:
        switch(r1) {
            case 0: goto L86;
            case 1: goto L86;
            case 2: goto L85;
            default: goto L56;
        };
    L85:
        r4 = r15;
        goto L56
    L86:
        r19.pvs(true);
        r3.add(r15);
        goto L56
    L72:
        if (r14.equals("o") == false) goto L70;
        r1 = 2;
        goto L83
    L76:
        if (r14.equals("g") == false) goto L70;
        r1 = 1;
        goto L83
    L80:
        if (r14.equals("d") == false) goto L70;
        r1 = 0;
        goto L83
    L88:
        r18.endArray();
        if (r3.size() != 1) goto L4;
        r3.add(r3.get(0));
        goto L4
    L9:
        if (r12.equals("nm") == false) goto L7;
        r13 = 8;
        goto L44
    L13:
        if (r12.equals("ml") == false) goto L7;
        r13 = 7;
        goto L44
    L17:
        if (r12.equals("lj") == false) goto L7;
        r13 = 6;
        goto L44
    L21:
        if (r12.equals("lc") == false) goto L7;
        r13 = 5;
        goto L44
    L25:
        if (r12.equals("hd") == false) goto L7;
        r13 = 4;
        goto L44
    L29:
        if (r12.equals("w") == false) goto L7;
        r13 = 3;
        goto L44
    L33:
        if (r12.equals("o") == false) goto L7;
        r13 = 2;
        goto L44
    L37:
        if (r12.equals("d") == false) goto L7;
        r13 = 1;
        goto L44
    L41:
        if (r12.equals("c") == false) goto L7;
        r13 = 0;
        goto L44
    L92:
        if (r11 != null) goto L95;
        r11 = new com.bytedance.adsdk.lottie.vG.pvs.Jd(Collections.singletonList(new com.bytedance.adsdk.lottie.yiw.pvs(100)));
    L95:
        return new com.bytedance.adsdk.lottie.vG.icD.cR(r2, r4, r3, r5, r11, r6, r7, r8, r9, r10);
    }
}
