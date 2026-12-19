package com.bytedance.adsdk.lottie.NB;

import android.util.JsonReader;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
class IP {
    static com.bytedance.adsdk.lottie.vG.vG pvs(JsonReader r7) throws IOException {
        r7.beginObject();
        String r0 = null;
        String r1 = null;
        String r2 = null;
        float r3 = 0.0f;
    L4:
        if (r7.hasNext() == false) goto L30;
        String r4 = r7.nextName();
        r4.hashCode();
        byte r5 = -1;
        switch(r4.hashCode()) {
            case -1866931350: goto L21;
            case -1408684838: goto L17;
            case -1294566165: goto L13;
            case 96619537: goto L9;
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
        r1 = r7.nextString();
        goto L4
    L27:
        r2 = r7.nextString();
        goto L4
    L28:
        r3 = (float) r7.nextDouble();
        goto L4
    L29:
        r0 = r7.nextString();
        goto L4
    L25:
        r7.skipValue();
        goto L4
    L9:
        if (r4.equals("fName") == false) goto L24;
        r5 = 3;
        goto L24
    L13:
        if (r4.equals("fStyle") == false) goto L24;
        r5 = 2;
        goto L24
    L17:
        if (r4.equals("ascent") == false) goto L24;
        r5 = 1;
        goto L24
    L21:
        if (r4.equals("fFamily") == false) goto L24;
        r5 = 0;
        goto L24
    L30:
        r7.endObject();
        return new com.bytedance.adsdk.lottie.vG.vG(r0, r1, r2, r3);
    }
}
