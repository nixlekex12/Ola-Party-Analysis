package com.bytedance.adsdk.lottie.NB;

import android.graphics.PointF;
import android.util.JsonReader;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class Mxy implements SE<com.bytedance.adsdk.lottie.vG.icD> {
    public static final Mxy pvs = null;

    static {
        pvs = new Mxy();
    }

    private Mxy() {
    }

    @Override // com.bytedance.adsdk.lottie.NB.SE
    public /* synthetic */ com.bytedance.adsdk.lottie.vG.icD icD(JsonReader r1, float r2) throws IOException {
        return pvs(r1, r2);
    }

    public com.bytedance.adsdk.lottie.vG.icD pvs(JsonReader r20, float r21) throws IOException {
        com.bytedance.adsdk.lottie.vG.icD.pvs r0 = com.bytedance.adsdk.lottie.vG.icD.pvs.vG;
        r20.beginObject();
        com.bytedance.adsdk.lottie.vG.icD.pvs r9 = r0;
        String r6 = null;
        String r7 = null;
        PointF r17 = null;
        PointF r18 = null;
        float r8 = 0.0f;
        int r10 = 0;
        float r11 = 0.0f;
        float r12 = 0.0f;
        int r13 = 0;
        int r14 = 0;
        float r15 = 0.0f;
        boolean r16 = true;
    L4:
        if (r20.hasNext() == false) goto L79;
        String r1 = r20.nextName();
        r1.hashCode();
        byte r3 = -1;
        switch(r1.hashCode()) {
            case 102: goto L57;
            case 106: goto L53;
            case 115: goto L49;
            case 116: goto L45;
            case 3261: goto L41;
            case 3452: goto L37;
            case 3463: goto L33;
            case 3543: goto L29;
            case 3587: goto L25;
            case 3664: goto L21;
            case 3684: goto L17;
            case 3687: goto L13;
            case 3710: goto L9;
            default: goto L60;
        };
    L60:
        switch(r3) {
            case 0: goto L78;
            case 1: goto L73;
            case 2: goto L72;
            case 3: goto L71;
            case 4: goto L70;
            case 5: goto L69;
            case 6: goto L68;
            case 7: goto L67;
            case 8: goto L66;
            case 9: goto L65;
            case 10: goto L64;
            case 11: goto L63;
            case 12: goto L62;
            default: goto L61;
        };
    L62:
        r10 = r20.nextInt();
        goto L4
    L63:
        r20.beginArray();
        PointF r2 = new PointF(((float) r20.nextDouble()) * r21, ((float) r20.nextDouble()) * r21);
        r20.endArray();
        r18 = r2;
        goto L4
    L64:
        r15 = (float) r20.nextDouble();
        goto L4
    L65:
        r14 = zM.pvs(r20);
        goto L4
    L66:
        r20.beginArray();
        PointF r4 = new PointF(((float) r20.nextDouble()) * r21, ((float) r20.nextDouble()) * r21);
        r20.endArray();
        r17 = r4;
        goto L4
    L67:
        r16 = r20.nextBoolean();
        goto L4
    L68:
        r12 = (float) r20.nextDouble();
        goto L4
    L69:
        r11 = (float) r20.nextDouble();
        goto L4
    L70:
        r13 = zM.pvs(r20);
        goto L4
    L71:
        r6 = r20.nextString();
        goto L4
    L72:
        r8 = (float) r20.nextDouble();
        goto L4
    L73:
        int r5 = r20.nextInt();
        r9 = com.bytedance.adsdk.lottie.vG.icD.pvs.vG;
        if (r5 > r9.ordinal()) goto L4;
        if (r5 < 0) goto L4;
        r9 = com.bytedance.adsdk.lottie.vG.icD.pvs.values()[r5];
        goto L4
    L78:
        r7 = r20.nextString();
        goto L4
    L61:
        r20.skipValue();
        goto L4
    L9:
        if (r1.equals("tr") == false) goto L60;
        r3 = 12;
        goto L60
    L13:
        if (r1.equals("sz") == false) goto L60;
        r3 = 11;
        goto L60
    L17:
        if (r1.equals("sw") == false) goto L60;
        r3 = 10;
        goto L60
    L21:
        if (r1.equals("sc") == false) goto L60;
        r3 = 9;
        goto L60
    L25:
        if (r1.equals("ps") == false) goto L60;
        r3 = 8;
        goto L60
    L29:
        if (r1.equals("of") == false) goto L60;
        r3 = 7;
        goto L60
    L33:
        if (r1.equals("ls") == false) goto L60;
        r3 = 6;
        goto L60
    L37:
        if (r1.equals("lh") == false) goto L60;
        r3 = 5;
        goto L60
    L41:
        if (r1.equals("fc") == false) goto L60;
        r3 = 4;
        goto L60
    L45:
        if (r1.equals("t") == false) goto L60;
        r3 = 3;
        goto L60
    L49:
        if (r1.equals("s") == false) goto L60;
        r3 = 2;
        goto L60
    L53:
        if (r1.equals("j") == false) goto L60;
        r3 = 1;
        goto L60
    L57:
        if (r1.equals("f") == false) goto L60;
        r3 = 0;
        goto L60
    L79:
        r20.endObject();
        return new com.bytedance.adsdk.lottie.vG.icD(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18);
    }
}
