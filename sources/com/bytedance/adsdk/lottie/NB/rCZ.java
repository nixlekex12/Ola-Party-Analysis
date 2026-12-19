package com.bytedance.adsdk.lottie.NB;

import android.util.JsonReader;
import android.util.JsonToken;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
class rCZ {
    static <T> List<com.bytedance.adsdk.lottie.yiw.pvs<T>> pvs(JsonReader r9, com.bytedance.adsdk.lottie.sUS r10, float r11, SE<T> r12, boolean r13) throws IOException {
        ArrayList r0 = new ArrayList();
        if (r9.peek() != JsonToken.STRING) goto L6;
        r10.pvs("Lottie doesn't support expressions.");
        return r0;
    L6:
        r9.beginObject();
    L8:
        if (r9.hasNext() == false) goto L22;
        String r1 = r9.nextName();
        r1.hashCode();
        if (r1.equals("k") == false) goto L11;
        if (r9.peek() == JsonToken.BEGIN_ARRAY) goto L14;
        r0.add(uc.pvs(r9, r10, r11, r12, false, r13));
        goto L8
    L14:
        r9.beginArray();
        if (r9.peek() != JsonToken.NUMBER) goto L18;
        r0.add(uc.pvs(r9, r10, r11, r12, false, r13));
    L20:
        r9.endArray();
    L18:
        if (r9.hasNext() == false) goto L20;
        r0.add(uc.pvs(r9, r10, r11, r12, true, r13));
        goto L18
    L11:
        r9.skipValue();
        goto L8
    L22:
        r9.endObject();
        pvs(r0);
        return r0;
    }

    public static <T> void pvs(List<? extends com.bytedance.adsdk.lottie.yiw.pvs<T>> r5) {
        int r0 = r5.size();
        int r1 = 0;
    L3:
        int r3 = r0 - 1;
        if (r1 >= r3) goto L12;
        com.bytedance.adsdk.lottie.yiw.pvs<T> r2 = r5.get(r1);
        r1 = r1 + 1;
        com.bytedance.adsdk.lottie.yiw.pvs<T> r4 = r5.get(r1);
        r2.yiw = Float.valueOf(r4.sUS);
        if (r2.icD != null) goto L3;
        T r6 = r4.pvs;
        if (r6 == null) goto L3;
        r2.icD = r6;
        if ((r2 instanceof com.bytedance.adsdk.lottie.pvs.icD.Mxy) == false) goto L3;
        ((com.bytedance.adsdk.lottie.pvs.icD.Mxy) r2).pvs();
        goto L3
    L12:
        com.bytedance.adsdk.lottie.yiw.pvs<T> r7 = r5.get(r3);
        if (r7.pvs == null) goto L17;
        if (r7.icD == null) goto L17;
        return;
    L17:
        if (r5.size() <= 1) goto L30;
        r5.remove(r7);
        return;
    }
}
