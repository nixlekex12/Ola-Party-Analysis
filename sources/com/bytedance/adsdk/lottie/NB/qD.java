package com.bytedance.adsdk.lottie.NB;

import android.util.JsonReader;
import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
class qD {
    static com.bytedance.adsdk.lottie.vG.icD.mnm pvs(JsonReader r7, com.bytedance.adsdk.lottie.sUS r8) throws IOException {
        ArrayList r0 = new ArrayList();
        String r2 = null;
        boolean r3 = false;
    L4:
        if (r7.hasNext() == false) goto L32;
        String r4 = r7.nextName();
        r4.hashCode();
        byte r5 = -1;
        switch(r4.hashCode()) {
            case 3324: goto L17;
            case 3371: goto L13;
            case 3519: goto L9;
            default: goto L20;
        };
    L20:
        switch(r5) {
            case 0: goto L30;
            case 1: goto L23;
            case 2: goto L22;
            default: goto L21;
        };
    L22:
        r2 = r7.nextString();
        goto L4
    L23:
        r7.beginArray();
    L25:
        if (r7.hasNext() == false) goto L29;
        com.bytedance.adsdk.lottie.vG.icD.vG r6 = so.pvs(r7, r8);
        if (r6 == null) goto L25;
        r0.add(r6);
        goto L25
    L29:
        r7.endArray();
        goto L4
    L30:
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
        if (r4.equals("it") == false) goto L20;
        r5 = 1;
        goto L20
    L17:
        if (r4.equals("hd") == false) goto L20;
        r5 = 0;
        goto L20
    L32:
        return new com.bytedance.adsdk.lottie.vG.icD.mnm(r2, r0, r3);
    }
}
