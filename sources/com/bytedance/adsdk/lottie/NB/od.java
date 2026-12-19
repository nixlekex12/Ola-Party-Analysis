package com.bytedance.adsdk.lottie.NB;

import android.util.JsonReader;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
class od {
    static com.bytedance.adsdk.lottie.vG.icD.vA pvs(JsonReader r8, com.bytedance.adsdk.lottie.sUS r9) throws IOException {
        String r0 = null;
        com.bytedance.adsdk.lottie.vG.pvs.so r2 = null;
        int r3 = 0;
        boolean r4 = false;
    L4:
        if (r8.hasNext() == false) goto L31;
        String r5 = r8.nextName();
        r5.hashCode();
        byte r6 = -1;
        switch(r5.hashCode()) {
            case 3324: goto L21;
            case 3432: goto L17;
            case 3519: goto L13;
            case 104415: goto L9;
            default: goto L24;
        };
    L24:
        switch(r6) {
            case 0: goto L29;
            case 1: goto L28;
            case 2: goto L27;
            case 3: goto L26;
            default: goto L25;
        };
    L26:
        r3 = r8.nextInt();
        goto L4
    L27:
        r0 = r8.nextString();
        goto L4
    L28:
        r2 = Jd.NB(r8, r9);
        goto L4
    L29:
        r4 = r8.nextBoolean();
        goto L4
    L25:
        r8.skipValue();
        goto L4
    L9:
        if (r5.equals("ind") == false) goto L24;
        r6 = 3;
        goto L24
    L13:
        if (r5.equals("nm") == false) goto L24;
        r6 = 2;
        goto L24
    L17:
        if (r5.equals("ks") == false) goto L24;
        r6 = 1;
        goto L24
    L21:
        if (r5.equals("hd") == false) goto L24;
        r6 = 0;
        goto L24
    L31:
        return new com.bytedance.adsdk.lottie.vG.icD.vA(r0, r3, r2, r4);
    }
}
