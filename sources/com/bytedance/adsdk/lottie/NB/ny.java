package com.bytedance.adsdk.lottie.NB;

import android.graphics.Rect;
import android.util.JsonReader;
import android.util.LongSparseArray;
import android.util.SparseArray;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class ny {
    public static com.bytedance.adsdk.lottie.sUS pvs(JsonReader r28) throws IOException {
        float r1 = com.bytedance.adsdk.lottie.sUS.sUS.pvs();
        LongSparseArray<com.bytedance.adsdk.lottie.vG.vG.Jd> r8 = new LongSparseArray();
        ArrayList r7 = new ArrayList();
        HashMap r9 = new HashMap();
        HashMap r10 = new HashMap();
        HashMap r12 = new HashMap();
        ArrayList r13 = new ArrayList();
        SparseArray<com.bytedance.adsdk.lottie.vG.Jd> r11 = new SparseArray();
        com.bytedance.adsdk.lottie.sUS r14 = new com.bytedance.adsdk.lottie.sUS();
        r28.beginObject();
        int r2 = 0;
        float r4 = 0.0f;
        float r5 = 0.0f;
        float r6 = 0.0f;
        int r15 = 0;
    L4:
        if (r28.hasNext() == false) goto L71;
        String r3 = r28.nextName();
        r3.hashCode();
        byte r17 = -1;
        switch(r3.hashCode()) {
            case -1408207997: goto L48;
            case -1109732030: goto L44;
            case 104: goto L40;
            case 118: goto L36;
            case 119: goto L32;
            case 3276: goto L28;
            case 3367: goto L24;
            case 3553: goto L20;
            case 94623709: goto L16;
            case 97615364: goto L12;
            case 839250809: goto L8;
            default: goto L7;
        };
    L7:
        float r18 = r6;
    L52:
        switch(r17) {
            case 0: goto L69;
            case 1: goto L68;
            case 2: goto L67;
            case 3: goto L64;
            case 4: goto L62;
            case 5: goto L60;
            case 6: goto L59;
            case 7: goto L58;
            case 8: goto L57;
            case 9: goto L55;
            case 10: goto L54;
            default: goto L53;
        };
    L58:
        r5 = ((float) r28.nextDouble()) - 0.01f;
    L63:
        r6 = r18;
        goto L4
    L59:
        r4 = (float) r28.nextDouble();
        goto L63
    L62:
        r2 = r28.nextInt();
        goto L63
    L67:
        r15 = r28.nextInt();
        goto L63
    L53:
        r28.skipValue();
    L56:
        HashMap r19 = r12;
        ArrayList r21 = r13;
    L70:
        r12 = r19;
        r6 = r18;
    L61:
        r13 = r21;
        goto L4
    L54:
        pvs(r28, r13);
        goto L56
    L55:
        pvs(r28, r12);
        goto L56
    L57:
        pvs(r28, r14, r11);
        goto L56
    L60:
        r21 = r13;
        r6 = (float) r28.nextDouble();
        r12 = r12;
        goto L61
    L64:
        r19 = r12;
        r21 = r13;
        String[] r16 = r28.nextString().split("\\.");
        if (com.bytedance.adsdk.lottie.sUS.sUS.pvs(Integer.parseInt(r16[0]), Integer.parseInt(r16[1]), Integer.parseInt(r16[2]), 4, 4, 0) == true) goto L70;
        r14.pvs("Lottie only supports bodymovin >= 4.4.0");
        goto L70
    L68:
        r19 = r12;
        r21 = r13;
        pvs(r28, r14, r7, r8);
        goto L70
    L69:
        r19 = r12;
        r21 = r13;
        pvs(r28, r14, r9, r10);
        goto L70
    L8:
        r18 = r6;
        if (r3.equals("markers") == false) goto L52;
        r17 = 10;
        goto L52
    L12:
        r18 = r6;
        if (r3.equals("fonts") == false) goto L52;
        r17 = 9;
        goto L52
    L16:
        r18 = r6;
        if (r3.equals("chars") == false) goto L52;
        r17 = 8;
        goto L52
    L20:
        r18 = r6;
        if (r3.equals("op") == false) goto L52;
        r17 = 7;
        goto L52
    L24:
        r18 = r6;
        if (r3.equals("ip") == false) goto L52;
        r17 = 6;
        goto L52
    L28:
        r18 = r6;
        if (r3.equals("fr") == false) goto L52;
        r17 = 5;
        goto L52
    L32:
        r18 = r6;
        if (r3.equals("w") == false) goto L52;
        r17 = 4;
        goto L52
    L36:
        r18 = r6;
        if (r3.equals("v") == false) goto L52;
        r17 = 3;
        goto L52
    L40:
        r18 = r6;
        if (r3.equals("h") == false) goto L52;
        r17 = 2;
        goto L52
    L44:
        r18 = r6;
        if (r3.equals("layers") == false) goto L52;
        r17 = 1;
        goto L52
    L48:
        r18 = r6;
        if (r3.equals("assets") == false) goto L52;
        r17 = 0;
        goto L52
    L71:
        r28.endObject();
        r14.pvs(new Rect(0, 0, (int) (r2 * r1), (int) (r15 * r1)), r4, r5, r6, r7, r8, r9, r10, r11, r12, r13);
        return r14;
    }

    private static void pvs(JsonReader r2, com.bytedance.adsdk.lottie.sUS r3, SparseArray<com.bytedance.adsdk.lottie.vG.Jd> r4) throws IOException {
        r2.beginArray();
    L4:
        if (r2.hasNext() == false) goto L6;
        com.bytedance.adsdk.lottie.vG.Jd r0 = Ju.pvs(r2, r3);
        r4.put(r0.hashCode(), r0);
        goto L4
    L6:
        r2.endArray();
    }

    private static void pvs(JsonReader r3, com.bytedance.adsdk.lottie.sUS r4, List<com.bytedance.adsdk.lottie.vG.vG.Jd> r5, LongSparseArray<com.bytedance.adsdk.lottie.vG.vG.Jd> r6) throws IOException {
        r3.beginArray();
    L4:
        if (r3.hasNext() == false) goto L6;
        com.bytedance.adsdk.lottie.vG.vG.Jd r0 = OT.pvs(r3, r4);
        r0.qh();
        com.bytedance.adsdk.lottie.vG.vG.Jd.pvs r1 = com.bytedance.adsdk.lottie.vG.vG.Jd.pvs.pvs;
        r5.add(r0);
        r6.put(r0.NB(), r0);
        goto L4
    L6:
        r3.endArray();
    }

    private static void pvs(JsonReader r12, com.bytedance.adsdk.lottie.sUS r13, Map<String, List<com.bytedance.adsdk.lottie.vG.vG.Jd>> r14, Map<String, com.bytedance.adsdk.lottie.Mxy> r15) throws IOException {
        r12.beginArray();
    L4:
        if (r12.hasNext() == false) goto L51;
        ArrayList r0 = new ArrayList();
        LongSparseArray r1 = new LongSparseArray();
        r12.beginObject();
        String r7 = null;
        String r8 = null;
        String r9 = null;
        int r5 = 0;
        int r6 = 0;
    L7:
        if (r12.hasNext() == false) goto L47;
        String r3 = r12.nextName();
        r3.hashCode();
        byte r4 = -1;
        switch(r3.hashCode()) {
            case -1109732030: goto L32;
            case 104: goto L28;
            case 112: goto L24;
            case 117: goto L20;
            case 119: goto L16;
            case 3355: goto L12;
            default: goto L35;
        };
    L35:
        switch(r4) {
            case 0: goto L42;
            case 1: goto L41;
            case 2: goto L40;
            case 3: goto L39;
            case 4: goto L38;
            case 5: goto L37;
            default: goto L36;
        };
    L37:
        r7 = r12.nextString();
        goto L7
    L38:
        r5 = r12.nextInt();
        goto L7
    L39:
        r9 = r12.nextString();
        goto L7
    L40:
        r8 = r12.nextString();
        goto L7
    L41:
        r6 = r12.nextInt();
        goto L7
    L42:
        r12.beginArray();
    L44:
        if (r12.hasNext() == false) goto L46;
        com.bytedance.adsdk.lottie.vG.vG.Jd r10 = OT.pvs(r12, r13);
        r1.put(r10.NB(), r10);
        r0.add(r10);
        goto L44
    L46:
        r12.endArray();
        goto L7
    L36:
        r12.skipValue();
        goto L7
    L12:
        if (r3.equals("id") == false) goto L35;
        r4 = 5;
        goto L35
    L16:
        if (r3.equals("w") == false) goto L35;
        r4 = 4;
        goto L35
    L20:
        if (r3.equals("u") == false) goto L35;
        r4 = 3;
        goto L35
    L24:
        if (r3.equals("p") == false) goto L35;
        r4 = 2;
        goto L35
    L28:
        if (r3.equals("h") == false) goto L35;
        r4 = 1;
        goto L35
    L32:
        if (r3.equals("layers") == false) goto L35;
        r4 = 0;
        goto L35
    L47:
        r12.endObject();
        if (r8 != null) goto L49;
        r14.put(r7, r0);
        goto L4
    L49:
        com.bytedance.adsdk.lottie.Mxy r2 = new com.bytedance.adsdk.lottie.Mxy(r5, r6, r7, r8, r9);
        r15.put(r2.vG(), r2);
        goto L4
    L51:
        r12.endArray();
    }

    private static void pvs(JsonReader r6, List<com.bytedance.adsdk.lottie.vG.sUS> r7) throws IOException {
        r6.beginArray();
    L4:
        if (r6.hasNext() == false) goto L29;
        String r0 = null;
        r6.beginObject();
        float r1 = 0.0f;
        float r2 = 0.0f;
    L7:
        if (r6.hasNext() == false) goto L28;
        String r3 = r6.nextName();
        r3.hashCode();
        byte r4 = -1;
        switch(r3.hashCode()) {
            case 3178: goto L20;
            case 3214: goto L16;
            case 3705: goto L12;
            default: goto L23;
        };
    L23:
        switch(r4) {
            case 0: goto L27;
            case 1: goto L26;
            case 2: goto L25;
            default: goto L24;
        };
    L25:
        r1 = (float) r6.nextDouble();
        goto L7
    L26:
        r2 = (float) r6.nextDouble();
        goto L7
    L27:
        r0 = r6.nextString();
        goto L7
    L24:
        r6.skipValue();
        goto L7
    L12:
        if (r3.equals("tm") == false) goto L23;
        r4 = 2;
        goto L23
    L16:
        if (r3.equals("dr") == false) goto L23;
        r4 = 1;
        goto L23
    L20:
        if (r3.equals("cm") == false) goto L23;
        r4 = 0;
        goto L23
    L28:
        r6.endObject();
        r7.add(new com.bytedance.adsdk.lottie.vG.sUS(r0, r1, r2));
        goto L4
    L29:
        r6.endArray();
    }

    private static void pvs(JsonReader r2, Map<String, com.bytedance.adsdk.lottie.vG.vG> r3) throws IOException {
        r2.beginObject();
    L4:
        if (r2.hasNext() == false) goto L13;
        String r0 = r2.nextName();
        r0.hashCode();
        if (r0.equals("list") == false) goto L7;
        r2.beginArray();
    L10:
        if (r2.hasNext() == false) goto L12;
        com.bytedance.adsdk.lottie.vG.vG r1 = IP.pvs(r2);
        r3.put(r1.icD(), r1);
        goto L10
    L12:
        r2.endArray();
        goto L4
    L7:
        r2.skipValue();
        goto L4
    L13:
        r2.endObject();
    }
}
