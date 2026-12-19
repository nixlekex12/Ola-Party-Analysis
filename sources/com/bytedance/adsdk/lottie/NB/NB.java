package com.bytedance.adsdk.lottie.NB;

import android.util.JsonReader;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
class NB {
    private static com.bytedance.adsdk.lottie.vG.icD.pvs icD(JsonReader r5, com.bytedance.adsdk.lottie.sUS r6) throws IOException {
        r5.beginObject();
        com.bytedance.adsdk.lottie.vG.icD.pvs r1 = null;
    L3:
        boolean r2 = false;
    L5:
        if (r5.hasNext() == false) goto L16;
        String r3 = r5.nextName();
        r3.hashCode();
        if (r3.equals("v") == false) goto L9;
        if (r2 == false) goto L10;
        r1 = new com.bytedance.adsdk.lottie.vG.icD.pvs(Jd.pvs(r5, r6));
    L10:
        r5.skipValue();
        goto L5
    L9:
        if (r3.equals("ty") == false) goto L10;
        if (r5.nextInt() != 0) goto L3;
        r2 = true;
        goto L5
    L16:
        r5.endObject();
        return r1;
    }

    static com.bytedance.adsdk.lottie.vG.icD.pvs pvs(JsonReader r3, com.bytedance.adsdk.lottie.sUS r4) throws IOException {
        com.bytedance.adsdk.lottie.vG.icD.pvs r0 = null;
    L4:
        if (r3.hasNext() == false) goto L15;
        String r1 = r3.nextName();
        r1.hashCode();
        if (r1.equals("ef") == false) goto L7;
        r3.beginArray();
    L10:
        if (r3.hasNext() == false) goto L14;
        com.bytedance.adsdk.lottie.vG.icD.pvs r2 = icD(r3, r4);
        if (r2 == null) goto L10;
        r0 = r2;
        goto L10
    L14:
        r3.endArray();
        goto L4
    L7:
        r3.skipValue();
        goto L4
    L15:
        return r0;
    }
}
