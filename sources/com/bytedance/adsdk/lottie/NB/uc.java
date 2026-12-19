package com.bytedance.adsdk.lottie.NB;

import android.graphics.PointF;
import android.util.JsonReader;
import android.util.JsonToken;
import android.util.SparseArray;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.io.IOException;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
class uc {
    private static SparseArray<WeakReference<Interpolator>> icD;
    private static final Interpolator pvs = null;

    static {
        pvs = new LinearInterpolator();
    }

    uc() {
    }

    private static <T> com.bytedance.adsdk.lottie.yiw.pvs<T> icD(com.bytedance.adsdk.lottie.sUS r23, JsonReader r24, float r25, SE<T> r26) throws IOException {
        r24.beginObject();
        PointF r3 = null;
        boolean r6 = false;
        PointF r7 = null;
        PointF r8 = null;
        PointF r9 = null;
        T r10 = null;
        PointF r11 = null;
        PointF r12 = null;
        PointF r13 = null;
        float r14 = 0.0f;
        PointF r15 = null;
        T r16 = null;
    L4:
        if (r24.hasNext() == false) goto L113;
        String r4 = r24.nextName();
        r4.hashCode();
        byte r18 = -1;
        switch(r4.hashCode()) {
            case 101: goto L37;
            case 104: goto L33;
            case 105: goto L29;
            case 111: goto L25;
            case 115: goto L21;
            case 116: goto L17;
            case 3701: goto L13;
            case 3707: goto L9;
            default: goto L40;
        };
    L40:
        String r5 = "y";
        String r17 = "x";
        switch(r18) {
            case 0: goto L111;
            case 1: goto L107;
            case 2: goto L78;
            case 3: goto L47;
            case 4: goto L46;
            case 5: goto L45;
            case 6: goto L44;
            case 7: goto L43;
            default: goto L42;
        };
    L43:
        r15 = zM.icD(r24, r25);
        goto L4
    L44:
        r3 = zM.icD(r24, r25);
        goto L4
    L45:
        r14 = (float) r24.nextDouble();
        goto L4
    L46:
        r10 = r26.icD(r24, r25);
        goto L4
    L47:
        PointF r19 = r15;
        PointF r20 = r3;
        if (r24.peek() != JsonToken.BEGIN_OBJECT) goto L76;
        r24.beginObject();
        float r21 = 0.0f;
        float r22 = 0.0f;
        float r110 = 0.0f;
        float r111 = 0.0f;
    L50:
        float r27 = r14;
        if (r24.hasNext() == false) goto L75;
        String r112 = r24.nextName();
        r112.hashCode();
        if (r112.equals("x") == false) goto L55;
        T r113 = r10;
        if (r24.peek() != JsonToken.NUMBER) goto L70;
        r110 = (float) r24.nextDouble();
        r21 = r110;
    L69:
        r10 = r113;
    L57:
        r14 = r27;
        goto L50
    L70:
        r24.beginArray();
        r21 = (float) r24.nextDouble();
        if (r24.peek() != JsonToken.NUMBER) goto L73;
        r110 = (float) r24.nextDouble();
    L74:
        r24.endArray();
        goto L69
    L73:
        r110 = r21;
        goto L74
    L55:
        if (r112.equals("y") == true) goto L59;
        r24.skipValue();
        goto L57
    L59:
        if (r24.peek() != JsonToken.NUMBER) goto L61;
        r111 = (float) r24.nextDouble();
        r22 = r111;
        goto L57
    L61:
        r24.beginArray();
        r22 = (float) r24.nextDouble();
        if (r24.peek() != JsonToken.NUMBER) goto L64;
        r111 = (float) r24.nextDouble();
    L65:
        r24.endArray();
        goto L57
    L64:
        r111 = r22;
        goto L65
    L75:
        PointF r28 = new PointF(r21, r22);
        PointF r29 = new PointF(r110, r111);
        r24.endObject();
        r11 = r29;
        r9 = r28;
    L77:
        r15 = r19;
        r3 = r20;
    L112:
        r14 = r27;
        goto L4
    L76:
        r27 = r14;
        r7 = zM.icD(r24, r25);
        goto L77
    L78:
        r20 = r3;
        r27 = r14;
        r19 = r15;
        T r114 = r10;
        if (r24.peek() != JsonToken.BEGIN_OBJECT) goto L105;
        r24.beginObject();
        float r30 = 0.0f;
        float r115 = 0.0f;
        float r116 = 0.0f;
        float r117 = 0.0f;
    L82:
        if (r24.hasNext() == false) goto L104;
        String r118 = r24.nextName();
        r118.hashCode();
        if (r118.equals(r17) == true) goto L95;
        if (r118.equals(r5) == false) goto L87;
        String r119 = r5;
        String r210 = r17;
        if (r24.peek() != JsonToken.NUMBER) goto L91;
        r117 = (float) r24.nextDouble();
        r115 = r117;
    L98:
        r5 = r119;
        r17 = r210;
        goto L82
    L91:
        r24.beginArray();
        r115 = (float) r24.nextDouble();
        if (r24.peek() != JsonToken.NUMBER) goto L94;
        r117 = (float) r24.nextDouble();
    L103:
        r24.endArray();
        goto L98
    L94:
        r117 = r115;
        goto L103
    L87:
        r24.skipValue();
        goto L82
    L95:
        r119 = r5;
        r210 = r17;
        if (r24.peek() != JsonToken.NUMBER) goto L99;
        r116 = (float) r24.nextDouble();
        r30 = r116;
        goto L98
    L99:
        r24.beginArray();
        r30 = (float) r24.nextDouble();
        if (r24.peek() != JsonToken.NUMBER) goto L102;
        r116 = (float) r24.nextDouble();
        goto L103
    L102:
        r116 = r30;
        goto L103
    L104:
        PointF r31 = new PointF(r30, r115);
        PointF r32 = new PointF(r116, r117);
        r24.endObject();
        r13 = r32;
        r12 = r31;
    L106:
        r10 = r114;
        goto L77
    L105:
        r8 = zM.icD(r24, r25);
        goto L106
    L107:
        r20 = r3;
        r27 = r14;
        r19 = r15;
        r114 = r10;
        if (r24.nextInt() != 1) goto L110;
        r6 = true;
        goto L106
    L110:
        r6 = false;
        goto L106
    L111:
        r27 = r14;
        r16 = r26.icD(r24, r25);
        goto L112
    L42:
        r24.skipValue();
        goto L4
    L9:
        if (r4.equals(RemoteMessageConst.TO) == false) goto L40;
        r18 = 7;
        goto L40
    L13:
        if (r4.equals("ti") == false) goto L40;
        r18 = 6;
        goto L40
    L17:
        if (r4.equals("t") == false) goto L40;
        r18 = 5;
        goto L40
    L21:
        if (r4.equals("s") == false) goto L40;
        r18 = 4;
        goto L40
    L25:
        if (r4.equals("o") == false) goto L40;
        r18 = 3;
        goto L40
    L29:
        if (r4.equals("i") == false) goto L40;
        r18 = 2;
        goto L40
    L33:
        if (r4.equals("h") == false) goto L40;
        r18 = 1;
        goto L40
    L37:
        if (r4.equals("e") == false) goto L40;
        r18 = 0;
        goto L40
    L113:
        PointF r211 = r3;
        float r212 = r14;
        PointF r120 = r15;
        T r121 = r10;
        r24.endObject();
        if (r6 == false) goto L116;
        r16 = r121;
    L124:
        Interpolator r0 = pvs;
    L125:
        T r122 = r16;
        Interpolator r123 = null;
        Interpolator r124 = null;
    L126:
        if (r123 == null) goto L129;
        if (r124 == null) goto L129;
        com.bytedance.adsdk.lottie.yiw.pvs<T> r1 = new com.bytedance.adsdk.lottie.yiw.pvs(r23, r121, r122, r123, r124, r212, null);
    L130:
        r1.so = r120;
        r1.Mxy = r211;
        return r1;
    L129:
        r1 = new com.bytedance.adsdk.lottie.yiw.pvs(r23, r121, r122, r0, r212, null);
        goto L130
    L116:
        if (r7 == null) goto L119;
        if (r8 == null) goto L119;
        r0 = pvs(r7, r8);
    L119:
        if (r9 == null) goto L124;
        if (r11 == null) goto L124;
        if (r12 == null) goto L124;
        if (r13 == null) goto L124;
        Interpolator r2 = pvs(r9, r12);
        r123 = r2;
        r124 = pvs(r11, r13);
        r122 = r16;
        r0 = null;
        goto L126
    }

    private static SparseArray<WeakReference<Interpolator>> pvs() {
        if (icD != null) goto L6;
        icD = new SparseArray();
    L6:
        return icD;
    }

    private static Interpolator pvs(PointF r6, PointF r7) {
        r6.x = com.bytedance.adsdk.lottie.sUS.NB.icD(r6.x, -1.0f, 1.0f);
        r6.y = com.bytedance.adsdk.lottie.sUS.NB.icD(r6.y, -100.0f, 100.0f);
        r7.x = com.bytedance.adsdk.lottie.sUS.NB.icD(r7.x, -1.0f, 1.0f);
        float r0 = com.bytedance.adsdk.lottie.sUS.NB.icD(r7.y, -100.0f, 100.0f);
        r7.y = r0;
        int r1 = com.bytedance.adsdk.lottie.sUS.sUS.pvs(r6.x, r6.y, r7.x, r0);
        Interpolator r3 = null;
        if (com.bytedance.adsdk.lottie.NB.pvs() == false) goto L5;
        WeakReference<Interpolator> r2 = null;
    L6:
        if (r2 == null) goto L8;
        r3 = r2.get();
    L8:
        if (r2 == null) goto L24;
        if (r3 == null) goto L24;
    L20:
        return r3;
    L24:
        Interpolator r8 = com.bytedance.adsdk.lottie.mnm.pvs(r6.x, r6.y, r7.x, r7.y);     // Catch: IllegalArgumentException -> L12
    L17:
        r3 = r8;
        if (com.bytedance.adsdk.lottie.NB.pvs() == true) goto L20;
        pvs(r1, new WeakReference(r3));     // Catch: ArrayIndexOutOfBoundsException -> L21
    L12:
        e = move-exception;
        if ("The Path cannot loop back on itself.".equals(e.getMessage()) == false) goto L16;
        r8 = com.bytedance.adsdk.lottie.mnm.pvs(Math.min(r6.x, 1.0f), r6.y, Math.max(r7.x, 0.0f), r7.y);
        goto L17
    L16:
        r8 = new LinearInterpolator();
        goto L17
    L5:
        r2 = pvs(r1);
        goto L6
    }

    private static <T> com.bytedance.adsdk.lottie.yiw.pvs<T> pvs(JsonReader r0, float r1, SE<T> r2) throws IOException {
        return new com.bytedance.adsdk.lottie.yiw.pvs(r2.icD(r0, r1));
    }

    static <T> com.bytedance.adsdk.lottie.yiw.pvs<T> pvs(JsonReader r0, com.bytedance.adsdk.lottie.sUS r1, float r2, SE<T> r3, boolean r4, boolean r5) throws IOException {
        if (r4 == false) goto L6;
        if (r5 == false) goto L6;
        return icD(r1, r0, r2, r3);
    L6:
        if (r4 == false) goto L10;
        return pvs(r1, r0, r2, r3);
    L10:
        return pvs(r0, r2, r3);
    }

    private static <T> com.bytedance.adsdk.lottie.yiw.pvs<T> pvs(com.bytedance.adsdk.lottie.sUS r16, JsonReader r17, float r18, SE<T> r19) throws IOException {
        r17.beginObject();
        PointF r4 = null;
        PointF r5 = null;
        T r6 = null;
        T r7 = null;
        PointF r12 = null;
        PointF r13 = null;
        boolean r8 = false;
        float r10 = 0.0f;
    L4:
        if (r17.hasNext() == false) goto L54;
        String r9 = r17.nextName();
        r9.hashCode();
        byte r11 = -1;
        switch(r9.hashCode()) {
            case 101: goto L37;
            case 104: goto L33;
            case 105: goto L29;
            case 111: goto L25;
            case 115: goto L21;
            case 116: goto L17;
            case 3701: goto L13;
            case 3707: goto L9;
            default: goto L41;
        };
    L9:
        if (r9.equals(RemoteMessageConst.TO) == false) goto L41;
        r11 = 7;
        goto L41
    L13:
        if (r9.equals("ti") == false) goto L41;
        r11 = 6;
        goto L41
    L17:
        if (r9.equals("t") == false) goto L41;
        r11 = 5;
        goto L41
    L21:
        if (r9.equals("s") == false) goto L41;
        r11 = 4;
        goto L41
    L25:
        if (r9.equals("o") == false) goto L41;
        r11 = 3;
        goto L41
    L29:
        if (r9.equals("i") == false) goto L41;
        r11 = 2;
        goto L41
    L33:
        if (r9.equals("h") == false) goto L41;
        r11 = 1;
        goto L41
    L37:
        if (r9.equals("e") == false) goto L41;
        r11 = 0;
    L41:
        switch(r11) {
            case 0: goto L53;
            case 1: goto L50;
            case 2: goto L48;
            case 3: goto L47;
            case 4: goto L46;
            case 5: goto L45;
            case 6: goto L44;
            case 7: goto L43;
            default: goto L42;
        };
    L43:
        r12 = zM.icD(r17, r18);
        goto L4
    L44:
        r13 = zM.icD(r17, r18);
        goto L4
    L45:
        r10 = (float) r17.nextDouble();
        goto L4
    L46:
        r7 = r19.icD(r17, r18);
        goto L4
    L47:
        r4 = zM.icD(r17, 1.0f);
        goto L4
    L48:
        r5 = zM.icD(r17, 1.0f);
        goto L4
    L50:
        if (r17.nextInt() == 1) goto L51;
        r8 = false;
        goto L4
    L51:
        r8 = true;
        goto L4
    L53:
        r6 = r19.icD(r17, r18);
        goto L4
    L42:
        r17.skipValue();
        goto L4
    L54:
        r17.endObject();
        if (r8 == false) goto L57;
        r6 = r7;
    L60:
        Interpolator r0 = pvs;
    L61:
        com.bytedance.adsdk.lottie.yiw.pvs<T> r1 = new com.bytedance.adsdk.lottie.yiw.pvs(r16, r7, r6, r0, r10, null);
        r1.so = r12;
        r1.Mxy = r13;
        return r1;
    L57:
        if (r4 == null) goto L60;
        if (r5 == null) goto L60;
        r0 = pvs(r4, r5);
        goto L61
    }

    private static WeakReference<Interpolator> pvs(int r2) {
        monitor-enter(uc.class);
        WeakReference<Interpolator> r3 = pvs().get(r2);     // Catch: Throwable -> L7
        monitor-exit(uc.class);     // Catch: Throwable -> L7
        return r3;
    L7:
        th = move-exception;
        throw th;
    }

    private static void pvs(int r2, WeakReference<Interpolator> r3) {
        monitor-enter(uc.class);
        icD.put(r2, r3);     // Catch: Throwable -> L7
        monitor-exit(uc.class);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }
}
