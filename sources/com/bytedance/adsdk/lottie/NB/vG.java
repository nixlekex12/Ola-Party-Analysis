package com.bytedance.adsdk.lottie.NB;

import android.graphics.PointF;
import android.util.JsonReader;
import android.util.JsonToken;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class vG {
    /* JADX WARN: Multi-variable type inference failed */
    private static boolean icD(com.bytedance.adsdk.lottie.vG.pvs.icD r2) {
        if (r2 != null) goto L4;
        return true;
    L4:
        if (r2.icD() == true) goto L6;
    L8:
        return false;
    L6:
        if (((Float) ((com.bytedance.adsdk.lottie.yiw.pvs) r2.vG().get(0)).pvs).floatValue() != 0.0f) goto L8;
        return true;
    }

    public static com.bytedance.adsdk.lottie.vG.pvs.kj pvs(JsonReader r28, com.bytedance.adsdk.lottie.sUS r29) throws IOException {
        if (r28.peek() != JsonToken.BEGIN_OBJECT) goto L5;
        boolean r11 = true;
    L6:
        if (r11 == false) goto L8;
        r28.beginObject();
    L8:
        com.bytedance.adsdk.lottie.vG.pvs.icD r1 = null;
        com.bytedance.adsdk.lottie.vG.pvs.NB r13 = null;
        com.bytedance.adsdk.lottie.vG.pvs.Ju<PointF, PointF> r14 = null;
        com.bytedance.adsdk.lottie.vG.pvs.yiw r15 = null;
        com.bytedance.adsdk.lottie.vG.pvs.icD r16 = null;
        com.bytedance.adsdk.lottie.vG.pvs.icD r17 = null;
        com.bytedance.adsdk.lottie.vG.pvs.Jd r23 = null;
        com.bytedance.adsdk.lottie.vG.pvs.icD r24 = null;
        com.bytedance.adsdk.lottie.vG.pvs.icD r25 = null;
    L10:
        if (r28.hasNext() == false) goto L79;
        String r2 = r28.nextName();
        r2.hashCode();
        byte r3 = -1;
        switch(r2.hashCode()) {
            case 97: goto L51;
            case 111: goto L47;
            case 112: goto L43;
            case 114: goto L39;
            case 115: goto L35;
            case 3242: goto L31;
            case 3656: goto L27;
            case 3662: goto L23;
            case 3672: goto L19;
            case 3676: goto L15;
            default: goto L54;
        };
    L54:
        switch(r3) {
            case 0: goto L71;
            case 1: goto L70;
            case 2: goto L69;
            case 3: goto L62;
            case 4: goto L61;
            case 5: goto L60;
            case 6: goto L59;
            case 7: goto L58;
            case 8: goto L57;
            case 9: goto L56;
            default: goto L55;
        };
    L56:
        r24 = Jd.pvs(r28, r29, false);
        goto L10
    L57:
        r16 = Jd.pvs(r28, r29, false);
        goto L10
    L58:
        r17 = Jd.pvs(r28, r29, false);
        goto L10
    L59:
        r29.pvs("Lottie doesn't support 3D layers.");
        goto L62
    L60:
        r25 = Jd.pvs(r28, r29, false);
        goto L10
    L61:
        r15 = Jd.Jd(r28, r29);
    L62:
        com.bytedance.adsdk.lottie.vG.pvs.icD r18 = Jd.pvs(r28, r29, false);
        if (r18.vG().isEmpty() == false) goto L66;
        r18.vG().add(new com.bytedance.adsdk.lottie.yiw.pvs(r29, Float.valueOf(0.0f), Float.valueOf(0.0f), null, 0.0f, Float.valueOf(r29.yiw())));
    L68:
        r1 = r18;
        goto L10
    L66:
        if (((com.bytedance.adsdk.lottie.yiw.pvs) r18.vG().get(0)).pvs != 0) goto L68;
        r18.vG().set(0, new com.bytedance.adsdk.lottie.yiw.pvs(r29, Float.valueOf(0.0f), Float.valueOf(0.0f), null, 0.0f, Float.valueOf(r29.yiw())));
        goto L68
    L69:
        r14 = pvs.icD(r28, r29);
        goto L10
    L70:
        r23 = Jd.icD(r28, r29);
        goto L10
    L71:
        r28.beginObject();
    L73:
        if (r28.hasNext() == false) goto L78;
        String r4 = r28.nextName();
        r4.hashCode();
        if (r4.equals("k") == false) goto L76;
        r13 = pvs.pvs(r28, r29);
        goto L73
    L76:
        r28.skipValue();
        goto L73
    L78:
        r28.endObject();
        goto L10
    L55:
        r28.skipValue();
        goto L10
    L15:
        if (r2.equals("so") == false) goto L54;
        r3 = 9;
        goto L54
    L19:
        if (r2.equals("sk") == false) goto L54;
        r3 = 8;
        goto L54
    L23:
        if (r2.equals("sa") == false) goto L54;
        r3 = 7;
        goto L54
    L27:
        if (r2.equals("rz") == false) goto L54;
        r3 = 6;
        goto L54
    L31:
        if (r2.equals("eo") == false) goto L54;
        r3 = 5;
        goto L54
    L35:
        if (r2.equals("s") == false) goto L54;
        r3 = 4;
        goto L54
    L39:
        if (r2.equals("r") == false) goto L54;
        r3 = 3;
        goto L54
    L43:
        if (r2.equals("p") == false) goto L54;
        r3 = 2;
        goto L54
    L47:
        if (r2.equals("o") == false) goto L54;
        r3 = 1;
        goto L54
    L51:
        if (r2.equals("a") == false) goto L54;
        r3 = 0;
        goto L54
    L79:
        if (r11 == false) goto L82;
        r28.endObject();
    L82:
        if (pvs(r13) == false) goto L85;
        r13 = null;
    L85:
        if (pvs(r14) == false) goto L87;
        com.bytedance.adsdk.lottie.vG.pvs.Ju<PointF, PointF> r20 = null;
    L89:
        if (pvs(r1) == false) goto L91;
        com.bytedance.adsdk.lottie.vG.pvs.icD r22 = null;
    L93:
        if (pvs(r15) == false) goto L95;
        com.bytedance.adsdk.lottie.vG.pvs.yiw r21 = null;
    L97:
        if (icD(r16) == false) goto L99;
        com.bytedance.adsdk.lottie.vG.pvs.icD r26 = null;
    L101:
        if (vG(r17) == false) goto L103;
        com.bytedance.adsdk.lottie.vG.pvs.icD r27 = null;
    L105:
        return new com.bytedance.adsdk.lottie.vG.pvs.kj(r13, r20, r21, r22, r23, r24, r25, r26, r27);
    L103:
        r27 = r17;
        goto L105
    L99:
        r26 = r16;
        goto L101
    L95:
        r21 = r15;
        goto L97
    L91:
        r22 = r1;
        goto L93
    L87:
        r20 = r14;
        goto L89
    L5:
        r11 = false;
        goto L6
    }

    private static boolean pvs(com.bytedance.adsdk.lottie.vG.pvs.Ju<PointF, PointF> r2) {
        if (r2 != null) goto L4;
        return true;
    L4:
        if ((r2 instanceof com.bytedance.adsdk.lottie.vG.pvs.Mxy) == false) goto L6;
    L10:
        return false;
    L6:
        if (r2.icD() == false) goto L10;
        if (r2.vG().get(0).pvs.equals(0.0f, 0.0f) == false) goto L10;
        return true;
    }

    private static boolean pvs(com.bytedance.adsdk.lottie.vG.pvs.NB r2) {
        if (r2 != null) goto L4;
        return true;
    L4:
        if (r2.icD() == true) goto L6;
    L8:
        return false;
    L6:
        if (r2.vG().get(0).pvs.equals(0.0f, 0.0f) == false) goto L8;
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean pvs(com.bytedance.adsdk.lottie.vG.pvs.icD r2) {
        if (r2 != null) goto L4;
        return true;
    L4:
        if (r2.icD() == true) goto L6;
    L8:
        return false;
    L6:
        if (((Float) ((com.bytedance.adsdk.lottie.yiw.pvs) r2.vG().get(0)).pvs).floatValue() != 0.0f) goto L8;
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean pvs(com.bytedance.adsdk.lottie.vG.pvs.yiw r2) {
        if (r2 != null) goto L4;
        return true;
    L4:
        if (r2.icD() == true) goto L6;
    L8:
        return false;
    L6:
        if (((com.bytedance.adsdk.lottie.yiw.vG) ((com.bytedance.adsdk.lottie.yiw.pvs) r2.vG().get(0)).pvs).icD(1.0f, 1.0f) == false) goto L8;
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean vG(com.bytedance.adsdk.lottie.vG.pvs.icD r2) {
        if (r2 != null) goto L4;
        return true;
    L4:
        if (r2.icD() == true) goto L6;
    L8:
        return false;
    L6:
        if (((Float) ((com.bytedance.adsdk.lottie.yiw.pvs) r2.vG().get(0)).pvs).floatValue() != 0.0f) goto L8;
        return true;
    }
}
