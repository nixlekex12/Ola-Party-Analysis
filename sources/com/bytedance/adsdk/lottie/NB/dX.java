package com.bytedance.adsdk.lottie.NB;

import android.util.JsonReader;
import android.util.JsonToken;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
class dX {
    static com.bytedance.adsdk.lottie.pvs.icD.Mxy pvs(JsonReader r7, com.bytedance.adsdk.lottie.sUS r8) throws IOException {
        if (r7.peek() != JsonToken.BEGIN_OBJECT) goto L5;
        boolean r5 = true;
    L7:
        return new com.bytedance.adsdk.lottie.pvs.icD.Mxy(r8, uc.pvs(r7, r8, com.bytedance.adsdk.lottie.sUS.sUS.pvs(), CvL.pvs, r5, false));
    L5:
        r5 = false;
        goto L7
    }
}
