package com.bytedance.adsdk.lottie.NB;

import android.util.JsonReader;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
class jlb {
    static com.bytedance.adsdk.lottie.vG.icD.kj pvs(JsonReader r9, com.bytedance.adsdk.lottie.sUS r10) throws IOException {
        String r3 = null;
        com.bytedance.adsdk.lottie.vG.pvs.icD r4 = null;
        com.bytedance.adsdk.lottie.vG.pvs.icD r5 = null;
        com.bytedance.adsdk.lottie.vG.pvs.kj r6 = null;
        boolean r7 = false;
    L4:
        if (r9.hasNext() == false) goto L36;
        String r1 = r9.nextName();
        r1.hashCode();
        byte r2 = -1;
        switch(r1.hashCode()) {
            case 99: goto L25;
            case 111: goto L21;
            case 3324: goto L17;
            case 3519: goto L13;
            case 3710: goto L9;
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
        r6 = vG.pvs(r9, r10);
        goto L4
    L31:
        r3 = r9.nextString();
        goto L4
    L32:
        r7 = r9.nextBoolean();
        goto L4
    L33:
        r5 = Jd.pvs(r9, r10, false);
        goto L4
    L34:
        r4 = Jd.pvs(r9, r10, false);
        goto L4
    L29:
        r9.skipValue();
        goto L4
    L9:
        if (r1.equals("tr") == false) goto L28;
        r2 = 4;
        goto L28
    L13:
        if (r1.equals("nm") == false) goto L28;
        r2 = 3;
        goto L28
    L17:
        if (r1.equals("hd") == false) goto L28;
        r2 = 2;
        goto L28
    L21:
        if (r1.equals("o") == false) goto L28;
        r2 = 1;
        goto L28
    L25:
        if (r1.equals("c") == false) goto L28;
        r2 = 0;
        goto L28
    L36:
        return new com.bytedance.adsdk.lottie.vG.icD.kj(r3, r4, r5, r6, r7);
    }
}
