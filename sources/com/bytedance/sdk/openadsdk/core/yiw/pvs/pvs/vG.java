package com.bytedance.sdk.openadsdk.core.yiw.pvs.pvs;

import android.text.TextUtils;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes2.dex */
public class vG {
    public static double icD(XmlPullParser r2) throws IOException, XmlPullParserException {
        String[] r3 = NB.icD(r2, "Duration").split(":");
        if (r3.length == 3) goto L11;
        return 0.0d;
    L11:
        return (((Integer.parseInt(r3[0].trim()) * 60) * 60) + (Integer.parseInt(r3[1].trim()) * 60)) + Float.parseFloat(r3[2].trim());
    L13:
        return 0.0d;
    }

    public static com.bytedance.sdk.openadsdk.core.yiw.icD pvs(XmlPullParser r22) throws XmlPullParserException, IOException {
        com.bytedance.sdk.openadsdk.core.yiw.icD r2 = null;
    L3:
        int r5 = 3;
        if (r22.getEventType() == 3) goto L6;
    L9:
        r22.next();
        int r6 = 2;
        if (r22.getEventType() != 2) goto L3;
        if (r22.getName().equals("Icon") == false) goto L3;
        String r3 = NB.yiw;
        int r10 = NB.icD(r22.getAttributeValue(r3, "width"));
        int r11 = NB.icD(r22.getAttributeValue(r3, "height"));
        if (r10 <= 0) goto L99;
        if (r10 > 300) goto L99;
        if (r11 <= 0) goto L99;
        if (r11 > 300) goto L99;
        int r8 = com.bytedance.sdk.openadsdk.core.yiw.icD.pvs.pvs(r22.getAttributeValue(r3, "offset"));
        int r4 = com.bytedance.sdk.openadsdk.core.yiw.icD.pvs.pvs(r22.getAttributeValue(r3, "duration"));
        ArrayList r14 = new ArrayList();
        ArrayList r15 = new ArrayList();
        NB.pvs r9 = null;
        String r21 = null;
    L22:
        if (r22.next() == r5) goto L24;
    L31:
        ArrayList r19 = r14;
        ArrayList r20 = r15;
        if (r22.getEventType() != r6) goto L97;
        String r12 = r22.getName();
        r12.hashCode();
        switch(r12.hashCode()) {
            case -1044238411: goto L53;
            case -375340334: goto L49;
            case 676623548: goto L45;
            case 1030746596: goto L41;
            case 1928285401: goto L37;
            default: goto L35;
        };
    L35:
        byte r17 = -1;
    L56:
        switch(r17) {
            case 0: goto L96;
            case 1: goto L90;
            case 2: goto L78;
            case 3: goto L63;
            case 4: goto L58;
            default: goto L57;
        };
    L96:
        ArrayList r7 = r20;
        r7.add(new com.bytedance.sdk.openadsdk.core.yiw.icD.vG.pvs(NB.icD(r22, "IconViewTracking")).pvs());
    L98:
        r14 = r19;
        r6 = 2;
        r15 = r7;
        r5 = 3;
    L57:
        ArrayList r16 = r19;
    L93:
        NB.pvs(r22);
    L94:
        r14 = r16;
    L95:
        r15 = r20;
        r5 = 3;
        r6 = 2;
        goto L22
    L58:
        if (r9 != null) goto L60;
    L61:
        r9 = new NB.pvs(NB.icD(r22, "HTMLResource"), com.bytedance.sdk.openadsdk.core.yiw.vG.pvs.EnumC0253pvs.pvs, com.bytedance.sdk.openadsdk.core.yiw.vG.pvs.icD.pvs);
        r14 = r19;
        goto L95
    L60:
        if (r9.vG != com.bytedance.sdk.openadsdk.core.yiw.vG.pvs.icD.vG) goto L57;
    L63:
        if (r22.next() != 3) goto L69;
        if (r22.getName().equals("IconClicks") == false) goto L69;
        r16 = r19;
    L69:
        if (r22.getEventType() != 2) goto L76;
        if (r22.getName().equals("IconClickThrough") == true) goto L72;
        if (r22.getName().equals("IconClickTracking") == false) goto L76;
        ArrayList r18 = r19;
        r18.add(new com.bytedance.sdk.openadsdk.core.yiw.icD.vG.pvs(NB.icD(r22, "IconClickTracking")).pvs());
    L77:
        r19 = r18;
        goto L63
    L72:
        r21 = NB.icD(r22, "IconClickThrough");
    L76:
        r18 = r19;
        goto L77
    L78:
        r16 = r19;
        com.bytedance.sdk.openadsdk.core.yiw.vG.pvs.EnumC0253pvs r1 = com.bytedance.sdk.openadsdk.core.yiw.vG.pvs.EnumC0253pvs.pvs;
        String r13 = r22.getAttributeValue(NB.yiw, "creativeType").toLowerCase();
        Set<String> r23 = com.bytedance.sdk.openadsdk.core.yiw.vG.pvs.pvs;
        if (r23.contains(r13) == false) goto L81;
    L84:
        String r24 = NB.icD(r22, "StaticResource");
    L86:
        if (r23.contains(r13) == false) goto L88;
        com.bytedance.sdk.openadsdk.core.yiw.vG.pvs.EnumC0253pvs r25 = com.bytedance.sdk.openadsdk.core.yiw.vG.pvs.EnumC0253pvs.icD;
    L89:
        r9 = new NB.pvs(r24, r25, com.bytedance.sdk.openadsdk.core.yiw.vG.pvs.icD.icD);
        goto L94
    L88:
        r25 = com.bytedance.sdk.openadsdk.core.yiw.vG.pvs.EnumC0253pvs.vG;
        goto L89
    L81:
        if (com.bytedance.sdk.openadsdk.core.yiw.vG.pvs.icD.contains(r13) == true) goto L84;
        r24 = null;
        goto L86
    L90:
        r16 = r19;
        if (r9 != null) goto L93;
        r9 = new NB.pvs(NB.icD(r22, "IFrameResource"), com.bytedance.sdk.openadsdk.core.yiw.vG.pvs.EnumC0253pvs.pvs, com.bytedance.sdk.openadsdk.core.yiw.vG.pvs.icD.vG);
        goto L94
    L37:
        if (r12.equals("HTMLResource") == false) goto L35;
        r17 = 4;
        goto L56
    L41:
        if (r12.equals("IconClicks") == false) goto L35;
        r17 = 3;
        goto L56
    L45:
        if (r12.equals("StaticResource") == false) goto L35;
        r17 = 2;
        goto L56
    L49:
        if (r12.equals("IFrameResource") == false) goto L35;
        r17 = 1;
        goto L56
    L53:
        if (r12.equals("IconViewTracking") == false) goto L35;
        r17 = 0;
        goto L56
    L97:
        r7 = r20;
        goto L98
    L24:
        if (r22.getName().equals("Icon") == false) goto L31;
        if (r9 == null) goto L3;
        if (r2 == null) goto L30;
        if (TextUtils.isEmpty(r2.sUS()) == false) goto L3;
    L30:
        r2 = new com.bytedance.sdk.openadsdk.core.yiw.icD(r10, r11, r8, r4, r9.icD, r9.vG, r9.pvs, r14, r15, r21);
        NB.pvs(r22, "Icons", r5);
    L99:
        NB.pvs(r22);
        goto L3
    L6:
        if (r22.getName().equals("Icons") == false) goto L9;
        return r2;
    }

    private static String pvs(XmlPullParser r19, int r20, double r21, com.bytedance.sdk.openadsdk.core.yiw.pvs r23) throws IOException, XmlPullParserException {
        int r2 = Integer.MIN_VALUE;
        String r6 = null;
        double r4 = Double.NEGATIVE_INFINITY;
        int r3 = Integer.MIN_VALUE;
    L4:
        if (r19.next() != 3) goto L13;
        if (r19.getName().equals("MediaFiles") == false) goto L13;
        if (TextUtils.isEmpty(r6) == true) goto L11;
        r23.Jd(r6);
        r23.pvs(r2);
        r23.icD(r3);
    L11:
        return r6;
    L13:
        if (r19.getEventType() != 2) goto L4;
        if (r19.getName().equals("MediaFile") == false) goto L4;
        String r7 = NB.yiw;
        String r9 = r19.getAttributeValue(r7, "type");
        int r17 = NB.icD(r19.getAttributeValue(r7, "width"));
        int r18 = NB.icD(r19.getAttributeValue(r7, "height"));
        int r15 = NB.icD(r19.getAttributeValue(r7, "bitrate"));
        String r8 = NB.icD(r19, "MediaFile");
        if (r17 <= 0) goto L4;
        if (r18 <= 0) goto L4;
        if (com.bytedance.sdk.openadsdk.core.yiw.vG.Jd.pvs.contains(r9) == false) goto L4;
        if (TextUtils.isEmpty(r8) == true) goto L4;
        double r10 = com.bytedance.sdk.openadsdk.core.yiw.vG.Jd.pvs(r20, r21, r17, r18, r15, r9);
        if (r10 <= r4) goto L4;
        r6 = r8;
        r4 = r10;
        r2 = r17;
        r3 = r18;
        goto L4
    }

    public static void pvs(XmlPullParser r7, com.bytedance.sdk.openadsdk.core.yiw.Jd r8) throws IOException, XmlPullParserException {
    L2:
        byte r1 = 3;
        if (r7.next() != 3) goto L9;
        if (r7.getName().equals("TrackingEvents") == false) goto L9;
        return;
    L9:
        if (r7.getEventType() != 2) goto L2;
        if ("Tracking".equals(r7.getName()) == true) goto L12;
        if (r7.getEventType() == 4) goto L81;
        NB.pvs(r7);
        goto L2
    L81:
        r7.nextTag();
        goto L2
    L12:
        String r0 = r7.getAttributeValue(NB.yiw, "event");
        if (TextUtils.isEmpty(r0) == true) goto L14;
        r0.hashCode();
        switch(r0.hashCode()) {
            case -1638835128: goto L62;
            case -1337830390: goto L58;
            case -934426579: goto L54;
            case -840405966: goto L51;
            case -599445191: goto L47;
            case 3363353: goto L43;
            case 3532159: goto L39;
            case 94756344: goto L35;
            case 106440182: goto L31;
            case 109757538: goto L27;
            case 560220243: goto L23;
            case 1778167540: goto L19;
            default: goto L17;
        };
    L17:
        r1 = -1;
    L65:
        switch(r1) {
            case 0: goto L78;
            case 1: goto L77;
            case 2: goto L76;
            case 3: goto L75;
            case 4: goto L74;
            case 5: goto L73;
            case 6: goto L72;
            case 7: goto L71;
            case 8: goto L70;
            case 9: goto L69;
            case 10: goto L67;
            case 11: goto L69;
            default: goto L2;
        };
    L67:
        String r2 = NB.icD(r7, "Tracking");
        float r3 = 0.25f;
    L68:
        r8.pvs(r2, r3);
        goto L2
    L69:
        r8.pvs(NB.icD(r7, "Tracking"), 0);
        goto L2
    L70:
        r8.icD(vG(r7));
        goto L2
    L71:
        r8.NB(vG(r7));
        goto L2
    L72:
        r8.sUS(vG(r7));
        goto L2
    L73:
        r8.qh(vG(r7));
        goto L2
    L74:
        r8.Jd(vG(r7));
        goto L2
    L75:
        r8.kj(vG(r7));
        goto L2
    L76:
        r8.vG(vG(r7));
        goto L2
    L77:
        r2 = NB.icD(r7, "Tracking");
        r3 = 0.75f;
        goto L68
    L78:
        r2 = NB.icD(r7, "Tracking");
        r3 = 0.5f;
        goto L68
    L19:
        if (r0.equals("creativeView") == false) goto L17;
        r1 = 11;
        goto L65
    L23:
        if (r0.equals("firstQuartile") == false) goto L17;
        r1 = 10;
        goto L65
    L27:
        if (r0.equals("start") == false) goto L17;
        r1 = 9;
        goto L65
    L31:
        if (r0.equals("pause") == false) goto L17;
        r1 = 8;
        goto L65
    L35:
        if (r0.equals("close") == false) goto L17;
        r1 = 7;
        goto L65
    L39:
        if (r0.equals("skip") == false) goto L17;
        r1 = 6;
        goto L65
    L43:
        if (r0.equals("mute") == false) goto L17;
        r1 = 5;
        goto L65
    L47:
        if (r0.equals("complete") == false) goto L17;
        r1 = 4;
        goto L65
    L51:
        if (r0.equals("unmute") == true) goto L65;
    L54:
        if (r0.equals("resume") == false) goto L17;
        r1 = 2;
        goto L65
    L58:
        if (r0.equals("thirdQuartile") == false) goto L17;
        r1 = 1;
        goto L65
    L62:
        if (r0.equals("midpoint") == false) goto L17;
        r1 = 0;
        goto L65
    L14:
        NB.pvs(r7, "Tracking", 3);
        goto L2
    }

    private static void pvs(XmlPullParser r3, com.bytedance.sdk.openadsdk.core.yiw.pvs r4) throws IOException, XmlPullParserException {
    L3:
        if (r3.next() != 3) goto L9;
        if (r3.getName().equals("VideoClicks") == false) goto L9;
        return;
    L9:
        if (r3.getEventType() != 2) goto L3;
        String r0 = r3.getName();
        r0.hashCode();
        if (r0.equals("ClickThrough") == false) goto L13;
        r4.vG(NB.icD(r3, "ClickThrough"));
        goto L3
    L13:
        if (r0.equals("ClickTracking") == false) goto L14;
        r4.pvs().yiw(NB.pvs(r3, "ClickTracking"));
        goto L3
    L14:
        NB.pvs(r3);
        goto L3
    }

    public static void pvs(XmlPullParser r8, com.bytedance.sdk.openadsdk.core.yiw.pvs r9, int r10, double r11) throws IOException, XmlPullParserException {
        boolean r2 = false;
    L3:
        byte r4 = 3;
        if (r8.next() != 3) goto L10;
        if (r8.getName().equals("Linear") == false) goto L10;
        return;
    L10:
        if (r8.getEventType() != 2) goto L3;
        if (r2 == true) goto L13;
    L15:
        String r3 = r8.getName();
        r3.hashCode();
        switch(r3.hashCode()) {
            case -2049897434: goto L34;
            case -1927368268: goto L30;
            case -385055469: goto L26;
            case 70476538: goto L23;
            case 611554000: goto L19;
            default: goto L17;
        };
    L17:
        r4 = -1;
    L37:
        switch(r4) {
            case 0: goto L47;
            case 1: goto L46;
            case 2: goto L45;
            case 3: goto L40;
            case 4: goto L39;
            default: goto L38;
        };
    L39:
        pvs(r8, r9.pvs());
        goto L3
    L40:
        com.bytedance.sdk.openadsdk.core.yiw.icD r5 = pvs(r8);
        if (r5 == null) goto L3;
        if (r9.icD() != null) goto L3;
        r9.pvs(r5);
        goto L3
    L45:
        pvs(r8, r10, r11, r9);
        r2 = true;
        goto L3
    L46:
        r9.pvs(icD(r8));
        goto L3
    L47:
        pvs(r8, r9);
        goto L3
    L38:
        NB.pvs(r8);
        goto L3
    L19:
        if (r3.equals("TrackingEvents") == false) goto L17;
        r4 = 4;
        goto L37
    L23:
        if (r3.equals("Icons") == true) goto L37;
    L26:
        if (r3.equals("MediaFiles") == false) goto L17;
        r4 = 2;
        goto L37
    L30:
        if (r3.equals("Duration") == false) goto L17;
        r4 = 1;
        goto L37
    L34:
        if (r3.equals("VideoClicks") == false) goto L17;
        r4 = 0;
        goto L37
    L13:
        if (TextUtils.isEmpty(r9.yiw()) == false) goto L15;
        NB.pvs(r8);
        goto L15
    }

    private static List<com.bytedance.sdk.openadsdk.core.yiw.icD.vG> vG(XmlPullParser r1) throws IOException, XmlPullParserException {
        return NB.pvs(r1, "Tracking");
    }
}
