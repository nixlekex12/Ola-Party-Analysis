package com.bytedance.sdk.openadsdk.core.yiw.pvs.pvs;

import android.content.Context;
import android.graphics.Point;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import java.io.IOException;
import java.util.Set;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes2.dex */
public class pvs {
    public static com.bytedance.sdk.openadsdk.core.yiw.vG pvs(Context r25, XmlPullParser r26) throws IOException, XmlPullParserException {
        if (r25 != null) goto L6;
        NB.pvs(r26);
        return null;
    L6:
        DisplayMetrics r3 = r25.getResources().getDisplayMetrics();
        int r4 = r3.widthPixels;
        int r5 = r3.heightPixels;
        float r6 = r3.density;
        int r7 = (int) (r4 / r6);
        int r8 = (int) (r5 / r6);
        float r9 = Float.MIN_VALUE;
        com.bytedance.sdk.openadsdk.core.yiw.vG r12 = null;
    L7:
        int r13 = 3;
        if (r26.getEventType() == 3) goto L10;
    L13:
        r26.next();
        int r14 = 2;
        if (r26.getEventType() != 2) goto L124;
        String r15 = "Companion";
        if (r26.getName().equals("Companion") == false) goto L124;
        String r10 = NB.yiw;
        int r11 = NB.icD(r26.getAttributeValue(r10, "width"));
        int r16 = NB.icD(r26.getAttributeValue(r10, "height"));
        if (r11 < 300) goto L122;
        if (r16 < 250) goto L122;
        NB.pvs r17 = new NB.pvs();
    L24:
        if (r26.getEventType() == r13) goto L26;
    L33:
        r26.next();
        if (r26.getEventType() == r14) goto L35;
        r13 = 3;
        goto L24
    L35:
        String r18 = r26.getName();
        r18.hashCode();
        r12 = r12;
        r15 = r15;
        switch(r18.hashCode()) {
            case -375340334: goto L59;
            case -348198615: goto L55;
            case 611554000: goto L51;
            case 676623548: goto L47;
            case 1877773523: goto L43;
            case 1928285401: goto L39;
            default: goto L37;
        };
    L37:
        byte r19 = -1;
    L62:
        switch(r19) {
            case 0: goto L111;
            case 1: goto L108;
            case 2: goto L96;
            case 3: goto L76;
            case 4: goto L74;
            case 5: goto L64;
            default: goto L63;
        };
    L63:
        NB.pvs(r26);
        int r23 = r8;
        NB.pvs r110 = r17;
        int r2 = r16;
        int r111 = r11;
    L102:
        r16 = r2;
        r11 = r111;
        r17 = r110;
    L109:
        r8 = r23;
    L110:
        r13 = 3;
        r14 = 2;
        goto L24
    L64:
        com.bytedance.sdk.openadsdk.core.yiw.vG.pvs.icD r20 = com.bytedance.sdk.openadsdk.core.yiw.vG.pvs.icD.pvs;
        Point r21 = com.bytedance.sdk.openadsdk.core.yiw.vG.pvs.pvs(r25, r11, r16, r20);
        int r22 = r21.x;
        int r112 = r21.y;
        com.bytedance.sdk.openadsdk.core.yiw.vG.pvs.EnumC0253pvs r113 = com.bytedance.sdk.openadsdk.core.yiw.vG.pvs.EnumC0253pvs.pvs;
        NB.pvs r114 = r17;
        int r115 = r16;
        int r116 = r11;
        float r24 = com.bytedance.sdk.openadsdk.core.yiw.vG.pvs(r7, r8, r22, r112, r20, r113);
        String r27 = NB.icD(r26, "HTMLResource");
        if (TextUtils.isEmpty(r27) == false) goto L67;
    L72:
        NB.pvs(r26, "HTMLResource", 3);
    L73:
        r11 = r116;
        r17 = r114;
        r16 = r115;
        goto L110
    L67:
        if (r24 <= r114.yiw) goto L72;
        if (r24 <= r9) goto L72;
        r114.yiw = r24;
        r114.pvs(r27, r113, r20);
        goto L73
    L74:
        r17.pvs(NB.icD(r26, "CompanionClickTracking"));
        goto L110
    L76:
        r110 = r17;
        r2 = r16;
        r111 = r11;
        com.bytedance.sdk.openadsdk.core.yiw.vG.pvs.EnumC0253pvs r28 = com.bytedance.sdk.openadsdk.core.yiw.vG.pvs.EnumC0253pvs.pvs;
        String r117 = r26.getAttributeValue(NB.yiw, "creativeType").toLowerCase();
        Set<String> r118 = com.bytedance.sdk.openadsdk.core.yiw.vG.pvs.pvs;
        if (r118.contains(r117) == false) goto L79;
        com.bytedance.sdk.openadsdk.core.yiw.vG.pvs.EnumC0253pvs r29 = com.bytedance.sdk.openadsdk.core.yiw.vG.pvs.EnumC0253pvs.icD;
    L80:
        com.bytedance.sdk.openadsdk.core.yiw.vG.pvs.EnumC0253pvs r119 = r29;
        com.bytedance.sdk.openadsdk.core.yiw.vG.pvs.icD r30 = com.bytedance.sdk.openadsdk.core.yiw.vG.pvs.icD.icD;
        Point r31 = com.bytedance.sdk.openadsdk.core.yiw.vG.pvs.pvs(r25, r111, r2, r30);
        r23 = r8;
        float r32 = com.bytedance.sdk.openadsdk.core.yiw.vG.pvs(r7, r8, r31.x, r31.y, r30, r119);
        if (r118.contains(r117) == false) goto L83;
    L86:
        String r33 = NB.icD(r26, "StaticResource");
    L88:
        if (r32 >= r110.yiw) goto L90;
    L95:
        NB.pvs(r26, "StaticResource", 3);
        goto L102
    L90:
        if (r32 <= r9) goto L95;
        if (TextUtils.isEmpty(r33) == true) goto L95;
        r110.yiw = r32;
        r110.pvs(r33, r119, r30);
        goto L102
    L83:
        if (com.bytedance.sdk.openadsdk.core.yiw.vG.pvs.icD.contains(r117) == true) goto L86;
        r33 = null;
        goto L88
    L79:
        r29 = com.bytedance.sdk.openadsdk.core.yiw.vG.pvs.EnumC0253pvs.vG;
        goto L80
    L96:
        r23 = r8;
        r110 = r17;
        r2 = r16;
        r111 = r11;
    L98:
        if (r26.next() != 3) goto L104;
        if (r26.getName().equals("TrackingEvents") == true) goto L102;
    L104:
        if (r26.getEventType() != 2) goto L98;
        if (r26.getName().equals("Tracking") == false) goto L98;
        r110.icD(NB.icD(r26, "Tracking"));
        goto L98
    L108:
        r23 = r8;
        r17.Jd = NB.icD(r26, "CompanionClickThrough");
        goto L109
    L111:
        r23 = r8;
        NB.pvs r34 = r17;
        int r35 = r16;
        int r120 = r11;
        Point r36 = com.bytedance.sdk.openadsdk.core.yiw.vG.pvs.pvs(r25, r120, r35, com.bytedance.sdk.openadsdk.core.yiw.vG.pvs.icD.pvs);
        int r37 = r36.x;
        int r38 = r36.y;
        com.bytedance.sdk.openadsdk.core.yiw.vG.pvs.icD r121 = com.bytedance.sdk.openadsdk.core.yiw.vG.pvs.icD.vG;
        com.bytedance.sdk.openadsdk.core.yiw.vG.pvs.EnumC0253pvs r122 = com.bytedance.sdk.openadsdk.core.yiw.vG.pvs.EnumC0253pvs.pvs;
        float r39 = com.bytedance.sdk.openadsdk.core.yiw.vG.pvs(r7, r23, r37, r38, r121, r122);
        String r40 = NB.icD(r26, "IFrameResource");
        if (TextUtils.isEmpty(r40) == false) goto L114;
    L119:
        NB.pvs(r26, "IFrameResource", 3);
    L120:
        r16 = r35;
        r17 = r34;
        r11 = r120;
        goto L109
    L114:
        if (r39 <= r34.yiw) goto L119;
        if (r39 <= r9) goto L119;
        r34.yiw = r39;
        r34.pvs(r40, r122, r121);
        goto L120
    L39:
        if (r18.equals("HTMLResource") == false) goto L37;
        r19 = 5;
        goto L62
    L43:
        if (r18.equals("CompanionClickTracking") == false) goto L37;
        r19 = 4;
        goto L62
    L47:
        if (r18.equals("StaticResource") == false) goto L37;
        r19 = 3;
        goto L62
    L51:
        if (r18.equals("TrackingEvents") == false) goto L37;
        r19 = 2;
        goto L62
    L55:
        if (r18.equals("CompanionClickThrough") == false) goto L37;
        r19 = 1;
        goto L62
    L59:
        if (r18.equals("IFrameResource") == false) goto L37;
        r19 = 0;
        goto L62
    L26:
        if (r26.getName().equals(r15) == false) goto L33;
        if (TextUtils.isEmpty(r17.pvs) == true) goto L7;
        if (r17.yiw < r9) goto L7;
        r12 = new com.bytedance.sdk.openadsdk.core.yiw.vG(r11, r16, r17.icD, r17.vG, r17.pvs, r17.NB, r17.sUS, r17.Jd);
        r9 = r17.yiw;
    L122:
        NB.pvs(r26);
    L124:
        r12 = r12;
        r8 = r8;
        goto L7
    L10:
        if (r26.getName().equals("CompanionAds") == false) goto L13;
        return r12;
    }
}
