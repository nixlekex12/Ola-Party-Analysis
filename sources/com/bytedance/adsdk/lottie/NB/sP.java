package com.bytedance.adsdk.lottie.NB;

import android.graphics.PointF;
import android.util.JsonReader;
import android.util.JsonToken;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class sP implements SE<com.bytedance.adsdk.lottie.vG.icD.IP> {
    public static final sP pvs = null;

    static {
        pvs = new sP();
    }

    private sP() {
    }

    @Override // com.bytedance.adsdk.lottie.NB.SE
    public /* synthetic */ com.bytedance.adsdk.lottie.vG.icD.IP icD(JsonReader r1, float r2) throws IOException {
        return pvs(r1, r2);
    }

    public com.bytedance.adsdk.lottie.vG.icD.IP pvs(JsonReader r13, float r14) throws IOException {
        if (r13.peek() != JsonToken.BEGIN_ARRAY) goto L5;
        r13.beginArray();
    L5:
        r13.beginObject();
        List<PointF> r0 = null;
        List<PointF> r2 = null;
        List<PointF> r3 = null;
        boolean r4 = false;
    L6:
        byte r6 = 1;
        if (r13.hasNext() == false) goto L32;
        String r5 = r13.nextName();
        r5.hashCode();
        switch(r5.hashCode()) {
            case 99: goto L23;
            case 105: goto L20;
            case 111: goto L16;
            case 118: goto L12;
            default: goto L10;
        };
    L10:
        r6 = -1;
    L26:
        switch(r6) {
            case 0: goto L31;
            case 1: goto L30;
            case 2: goto L29;
            case 3: goto L28;
            default: goto L27;
        };
    L28:
        r0 = zM.pvs(r13, r14);
        goto L6
    L29:
        r3 = zM.pvs(r13, r14);
        goto L6
    L30:
        r2 = zM.pvs(r13, r14);
        goto L6
    L31:
        r4 = r13.nextBoolean();
        goto L6
    L27:
        r13.skipValue();
        goto L6
    L12:
        if (r5.equals("v") == false) goto L10;
        r6 = 3;
        goto L26
    L16:
        if (r5.equals("o") == false) goto L10;
        r6 = 2;
        goto L26
    L20:
        if (r5.equals("i") == true) goto L26;
    L23:
        if (r5.equals("c") == false) goto L10;
        r6 = 0;
        goto L26
    L32:
        r13.endObject();
        if (r13.peek() != JsonToken.END_ARRAY) goto L35;
        r13.endArray();
    L35:
        if (r0 == null) goto L50;
        if (r2 == null) goto L50;
        if (r3 == null) goto L50;
        if (r0.isEmpty() == true) goto L41;
        int r15 = r0.size();
        PointF r16 = r0.get(0);
        ArrayList r7 = new ArrayList(r15);
        int r8 = 1;
    L43:
        if (r8 >= r15) goto L45;
        PointF r9 = r0.get(r8);
        int r10 = r8 - 1;
        r7.add(new com.bytedance.adsdk.lottie.vG.pvs(com.bytedance.adsdk.lottie.sUS.NB.pvs(r0.get(r10), r3.get(r10)), com.bytedance.adsdk.lottie.sUS.NB.pvs(r9, r2.get(r8)), r9));
        r8 = r8 + 1;
        goto L43
    L45:
        if (r4 == false) goto L48;
        PointF r11 = r0.get(0);
        int r17 = r15 - 1;
        r7.add(new com.bytedance.adsdk.lottie.vG.pvs(com.bytedance.adsdk.lottie.sUS.NB.pvs(r0.get(r17), r3.get(r17)), com.bytedance.adsdk.lottie.sUS.NB.pvs(r11, r2.get(0)), r11));
    L48:
        return new com.bytedance.adsdk.lottie.vG.icD.IP(r16, r4, r7);
    L41:
        return new com.bytedance.adsdk.lottie.vG.icD.IP(new PointF(), false, Collections.emptyList());
    L50:
        throw new IllegalArgumentException("Shape data was missing information.");
    }
}
