package com.bytedance.adsdk.lottie.NB;

import android.util.JsonReader;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class icD {
    private static com.bytedance.adsdk.lottie.vG.pvs.qh icD(JsonReader r7, com.bytedance.adsdk.lottie.sUS r8) throws IOException {
        r7.beginObject();
        com.bytedance.adsdk.lottie.vG.pvs.pvs r0 = null;
        com.bytedance.adsdk.lottie.vG.pvs.pvs r1 = null;
        com.bytedance.adsdk.lottie.vG.pvs.icD r2 = null;
        com.bytedance.adsdk.lottie.vG.pvs.icD r3 = null;
    L4:
        if (r7.hasNext() == false) goto L30;
        String r4 = r7.nextName();
        r4.hashCode();
        byte r5 = -1;
        switch(r4.hashCode()) {
            case 116: goto L21;
            case 3261: goto L17;
            case 3664: goto L13;
            case 3684: goto L9;
            default: goto L24;
        };
    L24:
        switch(r5) {
            case 0: goto L29;
            case 1: goto L28;
            case 2: goto L27;
            case 3: goto L26;
            default: goto L25;
        };
    L26:
        r2 = Jd.pvs(r7, r8);
        goto L4
    L27:
        r1 = Jd.yiw(r7, r8);
        goto L4
    L28:
        r0 = Jd.yiw(r7, r8);
        goto L4
    L29:
        r3 = Jd.pvs(r7, r8);
        goto L4
    L25:
        r7.skipValue();
        goto L4
    L9:
        if (r4.equals("sw") == false) goto L24;
        r5 = 3;
        goto L24
    L13:
        if (r4.equals("sc") == false) goto L24;
        r5 = 2;
        goto L24
    L17:
        if (r4.equals("fc") == false) goto L24;
        r5 = 1;
        goto L24
    L21:
        if (r4.equals("t") == false) goto L24;
        r5 = 0;
        goto L24
    L30:
        r7.endObject();
        return new com.bytedance.adsdk.lottie.vG.pvs.qh(r0, r1, r2, r3);
    }

    public static com.bytedance.adsdk.lottie.vG.pvs.qh pvs(JsonReader r4, com.bytedance.adsdk.lottie.sUS r5) throws IOException {
        r4.beginObject();
        com.bytedance.adsdk.lottie.vG.pvs.qh r1 = null;
    L4:
        if (r4.hasNext() == false) goto L9;
        String r2 = r4.nextName();
        r2.hashCode();
        if (r2.equals("a") == false) goto L7;
        r1 = icD(r4, r5);
        goto L4
    L7:
        r4.skipValue();
        goto L4
    L9:
        r4.endObject();
        if (r1 == null) goto L12;
        return r1;
    L12:
        return new com.bytedance.adsdk.lottie.vG.pvs.qh(null, null, null, null);
    }
}
