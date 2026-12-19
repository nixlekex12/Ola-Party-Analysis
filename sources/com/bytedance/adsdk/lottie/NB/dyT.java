package com.bytedance.adsdk.lottie.NB;

import android.util.JsonReader;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
class dyT {
    static com.bytedance.adsdk.lottie.vG.icD.Mxy pvs(JsonReader r7) throws IOException {
        String r1 = null;
        com.bytedance.adsdk.lottie.vG.icD.Mxy.pvs r2 = null;
        boolean r3 = false;
    L4:
        if (r7.hasNext() == false) goto L26;
        String r4 = r7.nextName();
        r4.hashCode();
        byte r5 = -1;
        switch(r4.hashCode()) {
            case 3324: goto L17;
            case 3488: goto L13;
            case 3519: goto L9;
            default: goto L20;
        };
    L20:
        switch(r5) {
            case 0: goto L24;
            case 1: goto L23;
            case 2: goto L22;
            default: goto L21;
        };
    L22:
        r1 = r7.nextString();
        goto L4
    L23:
        r2 = com.bytedance.adsdk.lottie.vG.icD.Mxy.pvs.pvs(r7.nextInt());
        goto L4
    L24:
        r3 = r7.nextBoolean();
        goto L4
    L21:
        r7.skipValue();
        goto L4
    L9:
        if (r4.equals("nm") == false) goto L20;
        r5 = 2;
        goto L20
    L13:
        if (r4.equals("mm") == false) goto L20;
        r5 = 1;
        goto L20
    L17:
        if (r4.equals("hd") == false) goto L20;
        r5 = 0;
        goto L20
    L26:
        return new com.bytedance.adsdk.lottie.vG.icD.Mxy(r1, r2, r3);
    }
}
