package com.bytedance.adsdk.lottie.NB;

import android.graphics.Color;
import android.graphics.Rect;
import android.util.JsonReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: loaded from: classes.dex */
public class OT {

    /* JADX INFO: renamed from: com.bytedance.adsdk.lottie.NB.OT$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] pvs = null;

        static {
            int[] r0 = new int[com.bytedance.adsdk.lottie.vG.vG.Jd.icD.values().length];
            pvs = r0;
            r0[com.bytedance.adsdk.lottie.vG.vG.Jd.icD.Jd.ordinal()] = 1;     // Catch: NoSuchFieldError -> L6
        L8:
            pvs[com.bytedance.adsdk.lottie.vG.vG.Jd.icD.NB.ordinal()] = 2;     // Catch: NoSuchFieldError -> L7
            return;
        }
    }

    public static com.bytedance.adsdk.lottie.vG.vG.Jd pvs(JsonReader r40, com.bytedance.adsdk.lottie.sUS r41) throws IOException {
        com.bytedance.adsdk.lottie.vG.vG.Jd.icD r1 = com.bytedance.adsdk.lottie.vG.vG.Jd.icD.pvs;
        ArrayList r10 = new ArrayList();
        ArrayList r8 = new ArrayList();
        r40.beginObject();
        Float r9 = Float.valueOf(1.0f);
        Float r12 = Float.valueOf(0.0f);
        com.bytedance.adsdk.lottie.vG.vG.Jd.icD r32 = r1;
        com.bytedance.adsdk.lottie.vG.vG.Jd.pvs r18 = null;
        String r21 = null;
        com.bytedance.adsdk.lottie.vG.pvs.kj r22 = null;
        com.bytedance.adsdk.lottie.vG.pvs.Wyp r30 = null;
        com.bytedance.adsdk.lottie.vG.pvs.qh r31 = null;
        com.bytedance.adsdk.lottie.vG.pvs.icD r33 = null;
        com.bytedance.adsdk.lottie.vG.icD.pvs r35 = null;
        Wyp r36 = null;
        long r19 = -1;
        float r17 = 0.0f;
        int r23 = 0;
        int r24 = 0;
        int r25 = 0;
        float r26 = 1.0f;
        float r27 = 0.0f;
        float r28 = 0.0f;
        float r29 = 0.0f;
        boolean r34 = false;
        float r37 = 0.0f;
        long r15 = 0;
        String r14 = null;
        String r13 = "UNSET";
    L4:
        if (r40.hasNext() == false) goto L184;
        String r2 = r40.nextName();
        r2.hashCode();
        switch(r2.hashCode()) {
            case -995424086: goto L97;
            case -903568142: goto L93;
            case 104: goto L89;
            case 116: goto L85;
            case 119: goto L81;
            case 3177: goto L77;
            case 3233: goto L73;
            case 3324: goto L69;
            case 3367: goto L65;
            case 3432: goto L61;
            case 3519: goto L57;
            case 3553: goto L53;
            case 3664: goto L49;
            case 3669: goto L45;
            case 3679: goto L41;
            case 3681: goto L37;
            case 3684: goto L33;
            case 3705: goto L29;
            case 3712: goto L25;
            case 3717: goto L21;
            case 104415: goto L17;
            case 108390670: goto L13;
            case 1441620890: goto L9;
            default: goto L7;
        };
    L7:
        byte r38 = -1;
    L100:
        switch(r38) {
            case 0: goto L183;
            case 1: goto L177;
            case 2: goto L176;
            case 3: goto L159;
            case 4: goto L158;
            case 5: goto L157;
            case 6: goto L136;
            case 7: goto L135;
            case 8: goto L134;
            case 9: goto L133;
            case 10: goto L131;
            case 11: goto L130;
            case 12: goto L129;
            case 13: goto L128;
            case 14: goto L127;
            case 15: goto L126;
            case 16: goto L125;
            case 17: goto L124;
            case 18: goto L113;
            case 19: goto L110;
            case 20: goto L109;
            case 21: goto L108;
            case 22: goto L102;
            default: goto L101;
        };
    L101:
        r40.skipValue();
        goto L4
    L102:
        r40.beginArray();
    L104:
        if (r40.hasNext() == false) goto L106;
        r10.add(ZhG.pvs(r40, r41));
        goto L104
    L106:
        r41.pvs(r10.size());
    L107:
        r40.endArray();
        goto L4
    L108:
        r21 = r40.nextString();
        goto L4
    L109:
        r15 = r40.nextInt();
        goto L4
    L110:
        int r3 = r40.nextInt();
        r18 = com.bytedance.adsdk.lottie.vG.vG.Jd.pvs.yiw;
        if (r3 >= r18.ordinal()) goto L4;
        r18 = com.bytedance.adsdk.lottie.vG.vG.Jd.pvs.values()[r3];
        goto L4
    L113:
        int r4 = r40.nextInt();
        if (r4 < com.bytedance.adsdk.lottie.vG.vG.Jd.icD.values().length) goto L116;
        String r5 = String.valueOf(r4);
        String r6 = "Unsupported matte type: ";
    L156:
        r41.pvs(r6.concat(r5));
        goto L4
    L116:
        r32 = com.bytedance.adsdk.lottie.vG.vG.Jd.icD.values()[r4];
        int r7 = AnonymousClass1.pvs[r32.ordinal()];
        if (r7 == 1) goto L121;
        if (r7 != 2) goto L123;
        String r11 = "Unsupported matte type: Luma Inverted";
    L122:
        r41.pvs(r11);
    L123:
        r41.pvs(1);
        goto L4
    L121:
        r11 = "Unsupported matte type: Luma";
        goto L122
    L124:
        r33 = Jd.pvs(r40, r41, false);
        goto L4
    L125:
        r23 = (int) (r40.nextInt() * com.bytedance.adsdk.lottie.sUS.sUS.pvs());
        goto L4
    L126:
        r27 = (float) r40.nextDouble();
        goto L4
    L127:
        r26 = (float) r40.nextDouble();
        goto L4
    L128:
        r24 = (int) (r40.nextInt() * com.bytedance.adsdk.lottie.sUS.sUS.pvs());
        goto L4
    L129:
        r25 = Color.parseColor(r40.nextString());
        goto L4
    L130:
        r37 = (float) r40.nextDouble();
        goto L4
    L131:
        r13 = r40.nextString();
        goto L4
    L133:
        r22 = vG.pvs(r40, r41);
        goto L4
    L134:
        r17 = (float) r40.nextDouble();
        goto L4
    L135:
        r34 = r40.nextBoolean();
        goto L4
    L136:
        r40.beginArray();
        ArrayList r16 = new ArrayList();
    L138:
        if (r40.hasNext() == false) goto L155;
        r40.beginObject();
    L141:
        if (r40.hasNext() == false) goto L154;
        String r20 = r40.nextName();
        r20.hashCode();
        if (r20.equals("nm") == false) goto L145;
        r16.add(r40.nextString());
        goto L141
    L145:
        if (r20.equals("ty") == false) goto L146;
        int r39 = r40.nextInt();
        if (r39 == 29) goto L149;
        if (r39 != 25) goto L141;
        r36 = new qh().pvs(r40, r41);
        goto L141
    L149:
        r35 = NB.pvs(r40, r41);
        goto L141
    L146:
        r40.skipValue();
        goto L141
    L154:
        r40.endObject();
        goto L138
    L155:
        r40.endArray();
        r5 = String.valueOf(r16);
        r6 = "Lottie doesn't support layer effects. If you are using them for  fills, strokes, trim paths etc. then try adding them directly as contents  in your shape. Found: ";
        goto L156
    L157:
        r14 = r40.nextString();
        goto L4
    L158:
        r28 = (float) (r40.nextDouble() * ((double) com.bytedance.adsdk.lottie.sUS.sUS.pvs()));
        goto L4
    L159:
        r40.beginObject();
    L161:
        if (r40.hasNext() == false) goto L175;
        String r42 = r40.nextName();
        r42.hashCode();
        if (r42.equals("a") == false) goto L165;
        r40.beginArray();
        if (r40.hasNext() == false) goto L172;
        r31 = icD.pvs(r40, r41);
    L172:
        if (r40.hasNext() == false) goto L174;
        r40.skipValue();
        goto L172
    L174:
        r40.endArray();
        goto L161
    L165:
        if (r42.equals("d") == false) goto L166;
        r30 = Jd.sUS(r40, r41);
        goto L161
    L166:
        r40.skipValue();
        goto L161
    L175:
        r40.endObject();
        goto L4
    L176:
        r29 = (float) (r40.nextDouble() * ((double) com.bytedance.adsdk.lottie.sUS.sUS.pvs()));
        goto L4
    L177:
        r40.beginArray();
    L179:
        if (r40.hasNext() == false) goto L107;
        com.bytedance.adsdk.lottie.vG.icD.vG r43 = so.pvs(r40, r41);
        if (r43 == null) goto L179;
        r8.add(r43);
        goto L179
    L183:
        r19 = r40.nextInt();
        goto L4
    L9:
        if (r2.equals("masksProperties") == false) goto L7;
        r38 = 22;
        goto L100
    L13:
        if (r2.equals("refId") == false) goto L7;
        r38 = 21;
        goto L100
    L17:
        if (r2.equals("ind") == false) goto L7;
        r38 = 20;
        goto L100
    L21:
        if (r2.equals("ty") == false) goto L7;
        r38 = 19;
        goto L100
    L25:
        if (r2.equals("tt") == false) goto L7;
        r38 = 18;
        goto L100
    L29:
        if (r2.equals("tm") == false) goto L7;
        r38 = 17;
        goto L100
    L33:
        if (r2.equals("sw") == false) goto L7;
        r38 = 16;
        goto L100
    L37:
        if (r2.equals("st") == false) goto L7;
        r38 = 15;
        goto L100
    L41:
        if (r2.equals("sr") == false) goto L7;
        r38 = 14;
        goto L100
    L45:
        if (r2.equals("sh") == false) goto L7;
        r38 = 13;
        goto L100
    L49:
        if (r2.equals("sc") == false) goto L7;
        r38 = 12;
        goto L100
    L53:
        if (r2.equals("op") == false) goto L7;
        r38 = 11;
        goto L100
    L57:
        if (r2.equals("nm") == false) goto L7;
        r38 = 10;
        goto L100
    L61:
        if (r2.equals("ks") == false) goto L7;
        r38 = 9;
        goto L100
    L65:
        if (r2.equals("ip") == false) goto L7;
        r38 = 8;
        goto L100
    L69:
        if (r2.equals("hd") == false) goto L7;
        r38 = 7;
        goto L100
    L73:
        if (r2.equals("ef") == false) goto L7;
        r38 = 6;
        goto L100
    L77:
        if (r2.equals("cl") == false) goto L7;
        r38 = 5;
        goto L100
    L81:
        if (r2.equals("w") == false) goto L7;
        r38 = 4;
        goto L100
    L85:
        if (r2.equals("t") == false) goto L7;
        r38 = 3;
        goto L100
    L89:
        if (r2.equals("h") == false) goto L7;
        r38 = 2;
        goto L100
    L93:
        if (r2.equals("shapes") == false) goto L7;
        r38 = 1;
        goto L100
    L97:
        if (r2.equals("parent") == false) goto L7;
        r38 = 0;
        goto L100
    L184:
        r40.endObject();
        ArrayList r110 = new ArrayList();
        if (r17 <= 0.0f) goto L189;
        r110.add(new com.bytedance.adsdk.lottie.yiw.pvs(r41, r12, r12, null, 0.0f, Float.valueOf(r17)));
    L189:
        if (r37 > 0.0f) goto L192;
        r37 = r41.yiw();
    L192:
        r110.add(new com.bytedance.adsdk.lottie.yiw.pvs(r41, r9, r9, null, r17, Float.valueOf(r37)));
        r110.add(new com.bytedance.adsdk.lottie.yiw.pvs(r41, r12, r12, null, r37, Float.valueOf(Float.MAX_VALUE)));
        if (r13.endsWith(".ai") == false) goto L195;
    L196:
        r41.pvs("Convert your Illustrator layers to shape layers.");
    L198:
        return new com.bytedance.adsdk.lottie.vG.vG.Jd(r8, r41, r13, r15, r18, r19, r21, r10, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r110, r32, r33, r34, r35, r36);
    L195:
        if ("ai".equals(r14) == false) goto L198;
        goto L196
    }

    public static com.bytedance.adsdk.lottie.vG.vG.Jd pvs(com.bytedance.adsdk.lottie.sUS r28) {
        Rect r3 = r28.Jd();
        return new com.bytedance.adsdk.lottie.vG.vG.Jd(Collections.emptyList(), r28, "__container", -1, com.bytedance.adsdk.lottie.vG.vG.Jd.pvs.pvs, -1, null, Collections.emptyList(), new com.bytedance.adsdk.lottie.vG.pvs.kj(), 0, 0, 0, 0.0f, 0.0f, r3.width(), r3.height(), null, null, Collections.emptyList(), com.bytedance.adsdk.lottie.vG.vG.Jd.icD.pvs, null, false, null, null);
    }
}
