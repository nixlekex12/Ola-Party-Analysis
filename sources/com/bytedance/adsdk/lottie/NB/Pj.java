package com.bytedance.adsdk.lottie.NB;

import android.util.JsonReader;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class Pj {
    static com.bytedance.adsdk.lottie.vG.icD.Ju pvs(JsonReader r9, com.bytedance.adsdk.lottie.sUS r10) throws IOException {
        String r3 = null;
        com.bytedance.adsdk.lottie.vG.pvs.icD r4 = null;
        boolean r2 = false;
    L4:
        if (r9.hasNext() == false) goto L25;
        String r5 = r9.nextName();
        r5.hashCode();
        byte r6 = -1;
        switch(r5.hashCode()) {
            case 114: goto L17;
            case 3324: goto L13;
            case 3519: goto L9;
            default: goto L20;
        };
    L20:
        switch(r6) {
            case 0: goto L24;
            case 1: goto L23;
            case 2: goto L22;
            default: goto L21;
        };
    L22:
        r3 = r9.nextString();
        goto L4
    L23:
        r2 = r9.nextBoolean();
        goto L4
    L24:
        r4 = Jd.pvs(r9, r10, true);
        goto L4
    L21:
        r9.skipValue();
        goto L4
    L9:
        if (r5.equals("nm") == false) goto L20;
        r6 = 2;
        goto L20
    L13:
        if (r5.equals("hd") == false) goto L20;
        r6 = 1;
        goto L20
    L17:
        if (r5.equals("r") == false) goto L20;
        r6 = 0;
        goto L20
    L25:
        if (r2 == false) goto L28;
        return null;
    L28:
        return new com.bytedance.adsdk.lottie.vG.icD.Ju(r3, r4);
    }
}
