package com.bytedance.adsdk.lottie.NB;

import android.graphics.PointF;
import android.util.JsonReader;
import android.util.JsonToken;
import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class pvs {
    static com.bytedance.adsdk.lottie.vG.pvs.Ju<PointF, PointF> icD(JsonReader r9, com.bytedance.adsdk.lottie.sUS r10) throws IOException {
        r9.beginObject();
        com.bytedance.adsdk.lottie.vG.pvs.NB r1 = null;
        com.bytedance.adsdk.lottie.vG.pvs.icD r2 = null;
        com.bytedance.adsdk.lottie.vG.pvs.icD r3 = null;
        boolean r4 = false;
    L4:
        if (r9.peek() == JsonToken.END_OBJECT) goto L32;
        String r5 = r9.nextName();
        r5.hashCode();
        byte r6 = -1;
        switch(r5.hashCode()) {
            case 107: goto L17;
            case 120: goto L13;
            case 121: goto L9;
            default: goto L20;
        };
    L20:
        switch(r6) {
            case 0: goto L31;
            case 1: goto L27;
            case 2: goto L23;
            default: goto L29;
        };
    L27:
        if (r9.peek() == JsonToken.STRING) goto L28;
        r2 = Jd.pvs(r9, r10);
    L28:
        r4 = true;
        goto L29
    L31:
        r1 = pvs(r9, r10);
    L29:
        r9.skipValue();
        goto L4
    L23:
        if (r9.peek() == JsonToken.STRING) goto L28;
        r3 = Jd.pvs(r9, r10);
        goto L4
    L9:
        if (r5.equals("y") == false) goto L20;
        r6 = 2;
        goto L20
    L13:
        if (r5.equals("x") == false) goto L20;
        r6 = 1;
        goto L20
    L17:
        if (r5.equals("k") == false) goto L20;
        r6 = 0;
        goto L20
    L32:
        r9.endObject();
        if (r4 == false) goto L35;
        r10.pvs("Lottie doesn't support expressions.");
    L35:
        if (r1 == null) goto L38;
        return r1;
    L38:
        return new com.bytedance.adsdk.lottie.vG.pvs.Mxy(r2, r3);
    }

    public static com.bytedance.adsdk.lottie.vG.pvs.NB pvs(JsonReader r3, com.bytedance.adsdk.lottie.sUS r4) throws IOException {
        ArrayList r0 = new ArrayList();
        if (r3.peek() != JsonToken.BEGIN_ARRAY) goto L9;
        r3.beginArray();
    L6:
        if (r3.hasNext() == false) goto L8;
        r0.add(dX.pvs(r3, r4));
        goto L6
    L8:
        r3.endArray();
        rCZ.pvs(r0);
    L11:
        return new com.bytedance.adsdk.lottie.vG.pvs.NB(r0);
    L9:
        r0.add(new com.bytedance.adsdk.lottie.yiw.pvs(zM.icD(r3, com.bytedance.adsdk.lottie.sUS.sUS.pvs())));
        goto L11
    }
}
