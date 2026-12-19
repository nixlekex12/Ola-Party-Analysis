package com.bytedance.adsdk.lottie.NB;

import android.util.JsonReader;
import android.util.JsonToken;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class cRf implements SE<com.bytedance.adsdk.lottie.yiw.vG> {
    public static final cRf pvs = null;

    static {
        pvs = new cRf();
    }

    private cRf() {
    }

    @Override // com.bytedance.adsdk.lottie.NB.SE
    public /* synthetic */ com.bytedance.adsdk.lottie.yiw.vG icD(JsonReader r1, float r2) throws IOException {
        return pvs(r1, r2);
    }

    public com.bytedance.adsdk.lottie.yiw.vG pvs(JsonReader r5, float r6) throws IOException {
        if (r5.peek() != JsonToken.BEGIN_ARRAY) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L8;
        r5.beginArray();
    L8:
        float r1 = (float) r5.nextDouble();
        float r2 = (float) r5.nextDouble();
    L10:
        if (r5.hasNext() == false) goto L12;
        r5.skipValue();
        goto L10
    L12:
        if (r0 == false) goto L15;
        r5.endArray();
    L15:
        return new com.bytedance.adsdk.lottie.yiw.vG((r1 / 100.0f) * r6, (r2 / 100.0f) * r6);
    L5:
        r0 = false;
        goto L6
    }
}
