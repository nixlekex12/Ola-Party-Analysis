package com.applovin.impl;

import android.text.Layout;
import com.applovin.exoplayer2.common.base.Ascii;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* JADX INFO: loaded from: classes.dex */
public final class gp extends bk {
    private static final Pattern p = null;
    private static final Pattern q = null;
    private static final Pattern r = null;
    static final Pattern s = null;
    static final Pattern t = null;
    private static final Pattern u = null;
    private static final Pattern v = null;
    private static final b w = null;
    private static final a x = null;
    private final XmlPullParserFactory o;

    private static final class a {
        final int a;
        final int b;

        a(int r1, int r2) {
            this.a = r1;
            this.b = r2;
        }
    }

    private static final class b {
        final float a;
        final int b;
        final int c;

        b(float r1, int r2, int r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }
    }

    private static final class c {
        final int a;
        final int b;

        c(int r1, int r2) {
            this.a = r1;
            this.b = r2;
        }
    }

    static {
        p = Pattern.compile("^([0-9][0-9]+):([0-9][0-9]):([0-9][0-9])(?:(\\.[0-9]+)|:([0-9][0-9])(?:\\.([0-9]+))?)?$");
        q = Pattern.compile("^([0-9]+(?:\\.[0-9]+)?)(h|m|s|ms|f|t)$");
        r = Pattern.compile("^(([0-9]*.)?[0-9]+)(px|em|%)$");
        s = Pattern.compile("^([-+]?\\d+\\.?\\d*?)%$");
        t = Pattern.compile("^(\\d+\\.?\\d*?)% (\\d+\\.?\\d*?)%$");
        u = Pattern.compile("^(\\d+\\.?\\d*?)px (\\d+\\.?\\d*?)px$");
        v = Pattern.compile("^(\\d+) (\\d+)$");
        w = new b(30.0f, 1, 1);
        x = new a(32, 15);
    }

    public gp() {
        super("TtmlDecoder");
        XmlPullParserFactory r0 = XmlPullParserFactory.newInstance();     // Catch: XmlPullParserException -> L5
        this.o = r0;     // Catch: XmlPullParserException -> L5
        r0.setNamespaceAware(true);     // Catch: XmlPullParserException -> L5
        return;
    L5:
        e = move-exception;
        throw new RuntimeException("Couldn't create XmlPullParserFactory instance", e);
    }

    private static long a(String r13, b r14) {
        Matcher r0 = p.matcher(r13);
        byte r4 = 4;
        if (r0.matches() == false) goto L17;
        double r7 = ((Long.parseLong((String) a1.a(r0.group(1))) * 3600) + (Long.parseLong((String) a1.a(r0.group(2))) * 60)) + Long.parseLong((String) a1.a(r0.group(3)));
        String r15 = r0.group(4);
        double r5 = 0.0d;
        if (r15 == null) goto L7;
        double r9 = Double.parseDouble(r15);
    L8:
        double r8 = r7 + r9;
        String r16 = r0.group(5);
        if (r16 == null) goto L11;
        double r10 = Long.parseLong(r16) / r14.a;
    L12:
        double r11 = r8 + r10;
        String r17 = r0.group(6);
        if (r17 == null) goto L16;
        r5 = (Long.parseLong(r17) / ((double) r14.b)) / ((double) r14.a);
    L16:
        return (long) ((r11 + r5) * 1000000.0d);
    L11:
        r10 = 0.0d;
        goto L12
    L7:
        r9 = 0.0d;
        goto L8
    L17:
        Matcher r1 = q.matcher(r13);
        if (r1.matches() == false) goto L53;
        double r12 = Double.parseDouble((String) a1.a(r1.group(1)));
        String r18 = (String) a1.a(r1.group(2));
        r18.hashCode();
        switch(r18.hashCode()) {
            case 102: goto L38;
            case 104: goto L34;
            case 109: goto L30;
            case 116: goto L26;
            case 3494: goto L23;
            default: goto L21;
        };
    L21:
        r4 = -1;
    L41:
        switch(r4) {
            case 0: goto L48;
            case 1: goto L46;
            case 2: goto L45;
            case 3: goto L44;
            case 4: goto L43;
            default: goto L51;
        };
    L43:
        double r19 = 1000.0d;
    L49:
        r12 = r12 / r19;
        goto L51
    L44:
        r19 = r14.c;
        goto L49
    L45:
        double r110 = 60.0d;
    L47:
        r12 = r12 * r110;
        goto L51
    L46:
        r110 = 3600.0d;
        goto L47
    L48:
        r19 = r14.a;
    L51:
        return (long) (r12 * 1000000.0d);
    L23:
        if (r18.equals("ms") == true) goto L41;
    L26:
        if (r18.equals("t") == false) goto L21;
        r4 = 3;
        goto L41
    L30:
        if (r18.equals("m") == false) goto L21;
        r4 = 2;
        goto L41
    L34:
        if (r18.equals("h") == false) goto L21;
        r4 = 1;
        goto L41
    L38:
        if (r18.equals("f") == false) goto L21;
        r4 = 0;
        goto L41
    L53:
        throw new ml("Malformed time expression: " + r13);
    }

    private static a a(XmlPullParser r7, a r8) {
        String r9 = r7.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "cellResolution");
        if (r9 != null) goto L5;
        return r8;
    L5:
        Matcher r0 = v.matcher(r9);
        if (r0.matches() == true) goto L19;
        StringBuilder r1 = new StringBuilder();
    L8:
        r1.append("Ignoring malformed cell resolution: ");
        r1.append(r9);
        kc.d("TtmlDecoder", r1.toString());
        return r8;
    L19:
        int r2 = Integer.parseInt((String) a1.a(r0.group(1)));     // Catch: NumberFormatException -> L18
        int r3 = Integer.parseInt((String) a1.a(r0.group(2)));     // Catch: NumberFormatException -> L18
        if (r2 == 0) goto L17;
        if (r3 == 0) goto L17;
        return new a(r2, r3);
    L17:
        throw new ml("Invalid cell resolution " + r2 + " " + r3);     // Catch: NumberFormatException -> L18
    L18:
        r1 = new StringBuilder();
        goto L8
    }

    private static b a(XmlPullParser r6) {
        String r1 = r6.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "frameRate");
        if (r1 == null) goto L5;
        int r2 = Integer.parseInt(r1);
    L6:
        float r3 = 1.0f;
        String r4 = r6.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "frameRateMultiplier");
        if (r4 == null) goto L13;
        String[] r5 = yp.a(r4, " ");
        if (r5.length != 2) goto L12;
        r3 = Integer.parseInt(r5[0]) / Integer.parseInt(r5[1]);
        goto L13
    L12:
        throw new ml("frameRateMultiplier doesn't have 2 parts");
    L13:
        b r7 = w;
        int r8 = r7.b;
        String r9 = r6.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "subFrameRate");
        if (r9 == null) goto L16;
        r8 = Integer.parseInt(r9);
    L16:
        int r10 = r7.c;
        String r11 = r6.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "tickRate");
        if (r11 == null) goto L20;
        r10 = Integer.parseInt(r11);
    L20:
        return new b(r2 * r3, r8, r10);
    L5:
        r2 = 30;
        goto L6
    }

    private static hp a(XmlPullParser r19, hp r20, Map r21, b r22) {
        int r2 = r19.getAttributeCount();
        kp r5 = a(r19, null);
        String r11 = null;
        String r10 = "";
        long r12 = -9223372036854775807L;
        long r14 = -9223372036854775807L;
        long r16 = -9223372036854775807L;
        String[] r8 = null;
        int r3 = 0;
    L3:
        if (r3 >= r2) goto L47;
        String r4 = r19.getAttributeName(r3);
        String r6 = r19.getAttributeValue(r3);
        r4.hashCode();
        switch(r4.hashCode()) {
            case -934795532: goto L28;
            case 99841: goto L24;
            case 100571: goto L20;
            case 93616297: goto L16;
            case 109780401: goto L12;
            case 1292595405: goto L8;
            default: goto L6;
        };
    L6:
        byte r7 = -1;
    L31:
        switch(r7) {
            case 0: goto L44;
            case 1: goto L41;
            case 2: goto L40;
            case 3: goto L39;
            case 4: goto L36;
            case 5: goto L34;
            default: goto L46;
        };
    L36:
        String[] r9 = d(r6);
        if (r9.length <= 0) goto L46;
        r8 = r9;
        goto L46
    L39:
        r12 = a(r6, r22);
        goto L46
    L40:
        r14 = a(r6, r22);
        goto L46
    L41:
        r16 = a(r6, r22);
        goto L46
    L34:
        if (r6.startsWith("#") == false) goto L46;
        r11 = r6.substring(1);
        goto L46
    L44:
        if (r21.containsKey(r6) == false) goto L46;
        r10 = r6;
    L46:
        r3 = r3 + 1;
        goto L3
    L8:
        if (r4.equals("backgroundImage") == false) goto L6;
        r7 = 5;
        goto L31
    L12:
        if (r4.equals("style") == false) goto L6;
        r7 = 4;
        goto L31
    L16:
        if (r4.equals("begin") == false) goto L6;
        r7 = 3;
        goto L31
    L20:
        if (r4.equals("end") == false) goto L6;
        r7 = 2;
        goto L31
    L24:
        if (r4.equals("dur") == false) goto L6;
        r7 = 1;
        goto L31
    L28:
        if (r4.equals("region") == false) goto L6;
        r7 = 0;
        goto L31
    L47:
        if (r20 == null) goto L56;
        long r1 = r20.d;
        long r13 = -9223372036854775807L;
        if (r1 != (-9223372036854775807L)) goto L51;
    L57:
        long r15 = r12;
        if (r14 == r13) goto L60;
    L66:
        long r17 = r14;
    L68:
        return hp.a(r19.getName(), r15, r17, r5, r8, r10, r11, r20);
    L60:
        if (r16 == r13) goto L62;
        r17 = r15 + r16;
        goto L68
    L62:
        if (r20 == null) goto L66;
        long r18 = r20.e;
        if (r18 == r13) goto L66;
        r17 = r18;
        goto L68
    L51:
        if (r12 == (-9223372036854775807L)) goto L54;
        r12 = r12 + r1;
    L54:
        if (r14 == (-9223372036854775807L)) goto L57;
        r14 = r14 + r1;
        goto L57
    L56:
        r13 = -9223372036854775807L;
        goto L57
    }

    private static ip a(XmlPullParser r17, a r18, c r19) {
        String r4 = hs.a(r17, "id");
        if (r4 != null) goto L5;
        return null;
    L5:
        String r3 = hs.a(r17, "origin");
        if (r3 == null) goto L75;
        Pattern r6 = t;
        Matcher r7 = r6.matcher(r3);
        Pattern r8 = u;
        Matcher r9 = r8.matcher(r3);
        String r11 = "Ignoring region with malformed origin: ";
        if (r7.matches() == false) goto L17;
        float r10 = Float.parseFloat((String) a1.a(r7.group(1))) / 100.0f;     // Catch: NumberFormatException -> L11
        float r12 = Float.parseFloat((String) a1.a(r7.group(2))) / 100.0f;
        float r13 = r10;
    L23:
        String r14 = hs.a(r17, "extent");
        if (r14 == null) goto L72;
        Matcher r15 = r6.matcher(r14);
        Matcher r16 = r8.matcher(r14);
        r11 = "Ignoring region with malformed extent: ";
        if (r15.matches() == false) goto L31;
        float r1 = Float.parseFloat((String) a1.a(r15.group(1))) / 100.0f;     // Catch: NumberFormatException -> L29
        float r110 = Float.parseFloat((String) a1.a(r15.group(2))) / 100.0f;
    L36:
        String r2 = hs.a(r17, "displayAlign");
        byte r5 = 0;
        if (r2 == null) goto L45;
        String r20 = Ascii.toLowerCase(r2);
        r20.hashCode();
        if (r20.equals("center") == false) goto L41;
        float r21 = r12 + (r110 / 2.0f);
        int r22 = 1;
    L46:
        float r111 = 1.0f / r18.b;
        String r0 = hs.a(r17, "writingMode");
        if (r0 == null) goto L66;
        String r23 = Ascii.toLowerCase(r0);
        r23.hashCode();
        switch(r23.hashCode()) {
            case 3694: goto L60;
            case 3553396: goto L56;
            case 3553576: goto L52;
            default: goto L50;
        };
    L50:
        r5 = -1;
    L62:
        switch(r5) {
            case 0: goto L65;
            case 1: goto L65;
            case 2: goto L64;
            default: goto L66;
        };
    L64:
        int r112 = 1;
    L68:
        return new ip(r4, r13, r21, 0, r22, r1, r110, 1, r111, r112);
    L65:
        r112 = 2;
        goto L68
    L52:
        if (r23.equals("tbrl") == false) goto L50;
        r5 = 2;
        goto L62
    L56:
        if (r23.equals("tblr") == false) goto L50;
        r5 = 1;
        goto L62
    L60:
        if (r23.equals("tb") == true) goto L62;
    L66:
        r112 = Integer.MIN_VALUE;
        goto L68
    L41:
        if (r20.equals("after") == false) goto L45;
        r21 = r12 + r110;
        r22 = 2;
    L45:
        r21 = r12;
        r22 = 0;
    L29:
        StringBuilder r24 = new StringBuilder();
    L12:
        r24.append(r11);
    L13:
        r24.append(r3);
        String r25 = r24.toString();
    L14:
        kc.d("TtmlDecoder", r25);
        return null;
    L31:
        if (r16.matches() == false) goto L70;
        if (r19 != null) goto L82;
        r24 = new StringBuilder();
    L20:
        r24.append("Ignoring region with missing tts:extent: ");
        goto L13
    L82:
        int r26 = Integer.parseInt((String) a1.a(r16.group(1)));     // Catch: NumberFormatException -> L69
        int r27 = Integer.parseInt((String) a1.a(r16.group(2)));     // Catch: NumberFormatException -> L69
        float r28 = r26 / r19.a;     // Catch: NumberFormatException -> L69
        r1 = r28;
        r110 = r27 / r19.b;
    L69:
        r24 = new StringBuilder();
        goto L12
    L70:
        r24 = new StringBuilder();
        String r29 = "Ignoring region with unsupported extent: ";
    L71:
        r24.append(r29);
        goto L13
    L72:
        r25 = "Ignoring region without an extent";
    L11:
        r24 = new StringBuilder();
        goto L12
    L17:
        if (r9.matches() == false) goto L74;
        if (r19 != null) goto L78;
        r24 = new StringBuilder();
        goto L20
    L78:
        int r30 = Integer.parseInt((String) a1.a(r9.group(1)));     // Catch: NumberFormatException -> L73
        int r31 = Integer.parseInt((String) a1.a(r9.group(2)));     // Catch: NumberFormatException -> L73
        r13 = r30 / r19.a;     // Catch: NumberFormatException -> L73
        r12 = r31 / r19.b;
    L73:
        r24 = new StringBuilder();
        goto L12
    L74:
        r24 = new StringBuilder();
        r29 = "Ignoring region with unsupported origin: ";
        goto L71
    L75:
        r25 = "Ignoring region without an origin";
        goto L14
    }

    private static kp a(kp r0) {
        if (r0 == null) goto L4;
        return r0;
    L4:
        return new kp();
    }

    private static kp a(XmlPullParser r12, kp r13) {
        int r0 = r12.getAttributeCount();
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L164;
        String r3 = r12.getAttributeValue(r2);
        String r4 = r12.getAttributeName(r2);
        r4.hashCode();
        byte r6 = 5;
        byte r8 = -1;
        switch(r4.hashCode()) {
            case -1550943582: goto L64;
            case -1224696685: goto L60;
            case -1065511464: goto L56;
            case -879295043: goto L52;
            case -734428249: goto L48;
            case 3355: goto L44;
            case 3511770: goto L40;
            case 94842723: goto L36;
            case 109403361: goto L32;
            case 110138194: goto L28;
            case 365601008: goto L24;
            case 921125321: goto L20;
            case 1115953443: goto L16;
            case 1287124693: goto L12;
            case 1754920356: goto L8;
            default: goto L6;
        };
    L6:
        byte r5 = -1;
    L68:
        switch(r5) {
            case 0: goto L162;
            case 1: goto L161;
            case 2: goto L160;
            case 3: goto L135;
            case 4: goto L134;
            case 5: goto L132;
            case 6: goto L99;
            case 7: goto L95;
            case 8: goto L94;
            case 9: goto L87;
            case 10: goto L165;
            case 11: goto L82;
            case 12: goto L75;
            case 13: goto L71;
            case 14: goto L70;
            default: goto L163;
        };
    L70:
        r13 = a(r13).a(b(r3));
        goto L163
    L71:
        r13 = a(r13);
        r13.a(q3.b(r3));     // Catch: IllegalArgumentException -> L74
    L74:
        StringBuilder r7 = new StringBuilder();
        String r9 = "Failed parsing background value: ";
    L86:
        r7.append(r9);
        r7.append(r3);
        kc.d("TtmlDecoder", r7.toString());
        goto L163
    L75:
        String r10 = Ascii.toLowerCase(r3);
        r10.hashCode();
        if (r10.equals("before") == false) goto L78;
        r13 = a(r13).d(1);
        goto L163
    L78:
        if (r10.equals("after") == false) goto L163;
        r13 = a(r13).d(2);
        goto L163
    L82:
        r13 = a(r13).a(yn.a(r3));
        goto L163
    L87:
        String r11 = Ascii.toLowerCase(r3);
        r11.hashCode();
        if (r11.equals("all") == false) goto L90;
        r13 = a(r13).d(true);
        goto L163
    L90:
        if (r11.equals("none") == false) goto L163;
        r13 = a(r13).d(false);
        goto L163
    L94:
        r13 = a(r13).b(c(r3));
        goto L163
    L95:
        r13 = a(r13);
        r13.b(q3.b(r3));     // Catch: IllegalArgumentException -> L98
    L98:
        r7 = new StringBuilder();
        r9 = "Failed parsing color value: ";
        goto L86
    L99:
        String r14 = Ascii.toLowerCase(r3);
        r14.hashCode();
        switch(r14.hashCode()) {
            case -618561360: goto L122;
            case -410956671: goto L118;
            case -250518009: goto L114;
            case -136074796: goto L110;
            case 3016401: goto L106;
            case 3556653: goto L103;
            default: goto L101;
        };
    L101:
        r6 = -1;
    L125:
        switch(r6) {
            case 0: goto L130;
            case 1: goto L129;
            case 2: goto L128;
            case 3: goto L127;
            case 4: goto L130;
            case 5: goto L127;
            default: goto L163;
        };
    L127:
        r13 = a(r13).e(3);
        goto L163
    L128:
        r13 = a(r13).e(4);
        goto L163
    L129:
        r13 = a(r13).e(1);
        goto L163
    L130:
        r13 = a(r13).e(2);
        goto L163
    L103:
        if (r14.equals("text") == true) goto L125;
    L106:
        if (r14.equals("base") == false) goto L101;
        r6 = 4;
        goto L125
    L110:
        if (r14.equals("textContainer") == false) goto L101;
        r6 = 3;
        goto L125
    L114:
        if (r14.equals("delimiter") == false) goto L101;
        r6 = 2;
        goto L125
    L118:
        if (r14.equals("container") == false) goto L101;
        r6 = 1;
        goto L125
    L122:
        if (r14.equals("baseContainer") == false) goto L101;
        r6 = 0;
        goto L125
    L134:
        r13 = a(r13).a("bold".equalsIgnoreCase(r3));
        goto L163
    L135:
        String r15 = Ascii.toLowerCase(r3);
        r15.hashCode();
        switch(r15.hashCode()) {
            case -1461280213: goto L151;
            case -1026963764: goto L147;
            case 913457136: goto L143;
            case 1679736913: goto L139;
            default: goto L154;
        };
    L154:
        switch(r8) {
            case 0: goto L159;
            case 1: goto L158;
            case 2: goto L157;
            case 3: goto L156;
            default: goto L163;
        };
    L156:
        r13 = a(r13).c(true);
        goto L163
    L157:
        r13 = a(r13).c(false);
        goto L163
    L158:
        r13 = a(r13).e(true);
        goto L163
    L159:
        r13 = a(r13).e(false);
        goto L163
    L139:
        if (r15.equals("linethrough") == false) goto L154;
        r8 = 3;
        goto L154
    L143:
        if (r15.equals("nolinethrough") == false) goto L154;
        r8 = 2;
        goto L154
    L147:
        if (r15.equals("underline") == false) goto L154;
        r8 = 1;
        goto L154
    L151:
        if (r15.equals("nounderline") == false) goto L154;
        r8 = 0;
        goto L154
    L160:
        r13 = a(r13).b(b(r3));
        goto L163
    L161:
        r13 = a(r13).a(r3);
        goto L163
    L162:
        r13 = a(r13).b("italic".equalsIgnoreCase(r3));
        goto L163
    L165:
        r13 = a(r13);     // Catch: ml -> L85
        a(r3, r13);     // Catch: ml -> L85
    L85:
        r7 = new StringBuilder();
        r9 = "Failed parsing fontSize value: ";
        goto L86
    L132:
        if ("style".equals(r12.getName()) == false) goto L163;
        r13 = a(r13).b(r3);
    L163:
        r2 = r2 + 1;
        goto L3
    L8:
        if (r4.equals("multiRowAlign") == false) goto L6;
        r5 = 14;
        goto L68
    L12:
        if (r4.equals("backgroundColor") == false) goto L6;
        r5 = 13;
        goto L68
    L16:
        if (r4.equals("rubyPosition") == false) goto L6;
        r5 = 12;
        goto L68
    L20:
        if (r4.equals("textEmphasis") == false) goto L6;
        r5 = 11;
        goto L68
    L24:
        if (r4.equals("fontSize") == false) goto L6;
        r5 = 10;
        goto L68
    L28:
        if (r4.equals("textCombine") == false) goto L6;
        r5 = 9;
        goto L68
    L32:
        if (r4.equals("shear") == false) goto L6;
        r5 = 8;
        goto L68
    L36:
        if (r4.equals(RemoteMessageConst.Notification.COLOR) == false) goto L6;
        r5 = 7;
        goto L68
    L40:
        if (r4.equals("ruby") == false) goto L6;
        r5 = 6;
        goto L68
    L44:
        if (r4.equals("id") == false) goto L6;
        r5 = 5;
        goto L68
    L48:
        if (r4.equals("fontWeight") == false) goto L6;
        r5 = 4;
        goto L68
    L52:
        if (r4.equals("textDecoration") == false) goto L6;
        r5 = 3;
        goto L68
    L56:
        if (r4.equals("textAlign") == false) goto L6;
        r5 = 2;
        goto L68
    L60:
        if (r4.equals("fontFamily") == false) goto L6;
        r5 = 1;
        goto L68
    L64:
        if (r4.equals("fontStyle") == false) goto L6;
        r5 = 0;
        goto L68
    L164:
        return r13;
    }

    private static Map a(XmlPullParser r5, Map r6, a r7, c r8, Map r9, Map r10) {
    L2:
        r5.next();
        if (hs.c(r5, "style") == false) goto L13;
        String r0 = hs.a(r5, "style");
        kp r1 = a(r5, new kp());
        if (r0 == null) goto L9;
        String[] r2 = d(r0);
        int r3 = r2.length;
        int r4 = 0;
    L7:
        if (r4 >= r3) goto L9;
        r1.a((kp) r6.get(r2[r4]));
        r4 = r4 + 1;
    L9:
        String r11 = r1.f();
        if (r11 == null) goto L21;
        r6.put(r11, r1);
    L21:
        if (hs.b(r5, "head") == false) goto L2;
        return r6;
    L13:
        if (hs.c(r5, "region") == false) goto L18;
        ip r12 = a(r5, r7, r8);
        if (r12 == null) goto L21;
        r9.put(r12.a, r12);
        goto L21
    L18:
        if (hs.c(r5, "metadata") == false) goto L21;
        a(r5, r10);
        goto L21
    }

    private static void a(String r7, kp r8) {
        String[] r0 = yp.a(r7, "\\s+");
        if (r0.length != 1) goto L6;
        Matcher r1 = r.matcher(r7);
    L9:
        if (r1.matches() == false) goto L34;
        String r2 = (String) a1.a(r1.group(3));
        r2.hashCode();
        byte r5 = -1;
        switch(r2.hashCode()) {
            case 37: goto L22;
            case 3240: goto L18;
            case 3592: goto L14;
            default: goto L25;
        };
    L25:
        switch(r5) {
            case 0: goto L30;
            case 1: goto L29;
            case 2: goto L28;
            default: goto L27;
        };
    L28:
        r8.c(1);
    L31:
        r8.a(Float.parseFloat((String) a1.a(r1.group(1))));
        return;
    L29:
        r8.c(2);
        goto L31
    L30:
        r8.c(3);
        goto L31
    L27:
        throw new ml("Invalid unit for fontSize: '" + r2 + "'.");
    L14:
        if (r2.equals("px") == false) goto L25;
        r5 = 2;
        goto L25
    L18:
        if (r2.equals("em") == false) goto L25;
        r5 = 1;
        goto L25
    L22:
        if (r2.equals("%") == false) goto L25;
        r5 = 0;
        goto L25
    L34:
        throw new ml("Invalid expression for fontSize: '" + r7 + "'.");
    L6:
        if (r0.length != 2) goto L36;
        r1 = r.matcher(r0[1]);
        kc.d("TtmlDecoder", "Multiple values in fontSize attribute. Picking the second value for vertical font size and ignoring the first.");
        goto L9
    L36:
        throw new ml("Invalid number of entries for fontSize: " + r0.length + ".");
    }

    private static void a(XmlPullParser r2, Map r3) {
    L2:
        r2.next();
        if (hs.c(r2, "image") == false) goto L8;
        String r0 = hs.a(r2, "id");
        if (r0 == null) goto L8;
        r3.put(r0, r2.nextText());
    L8:
        if (hs.b(r2, "metadata") == false) goto L2;
    }

    private static boolean a(String r1) {
        if (r1.equals("tt") == false) goto L5;
    L34:
        return true;
    L5:
        if (r1.equals("head") == true) goto L34;
        if (r1.equals("body") == true) goto L34;
        if (r1.equals("div") == true) goto L34;
        if (r1.equals("p") == true) goto L34;
        if (r1.equals("span") == true) goto L34;
        if (r1.equals("br") == true) goto L34;
        if (r1.equals("style") == true) goto L34;
        if (r1.equals("styling") == true) goto L34;
        if (r1.equals("layout") == true) goto L34;
        if (r1.equals("region") == true) goto L34;
        if (r1.equals("metadata") == true) goto L34;
        if (r1.equals("image") == true) goto L34;
        if (r1.equals(RemoteMessageConst.DATA) == true) goto L34;
        if (r1.equals("information") == true) goto L34;
        return false;
    }

    private static Layout.Alignment b(String r2) {
        String r3 = Ascii.toLowerCase(r2);
        r3.hashCode();
        byte r1 = -1;
        switch(r3.hashCode()) {
            case -1364013995: goto L22;
            case 100571: goto L18;
            case 3317767: goto L14;
            case 108511772: goto L10;
            case 109757538: goto L6;
            default: goto L25;
        };
    L25:
        switch(r1) {
            case 0: goto L33;
            case 1: goto L31;
            case 2: goto L29;
            case 3: goto L31;
            case 4: goto L29;
            default: goto L26;
        };
    L26:
        return null;
    L29:
        return Layout.Alignment.ALIGN_NORMAL;
    L31:
        return Layout.Alignment.ALIGN_OPPOSITE;
    L33:
        return Layout.Alignment.ALIGN_CENTER;
    L6:
        if (r3.equals("start") == false) goto L25;
        r1 = 4;
        goto L25
    L10:
        if (r3.equals("right") == false) goto L25;
        r1 = 3;
        goto L25
    L14:
        if (r3.equals("left") == false) goto L25;
        r1 = 2;
        goto L25
    L18:
        if (r3.equals("end") == false) goto L25;
        r1 = 1;
        goto L25
    L22:
        if (r3.equals("center") == false) goto L25;
        r1 = 0;
        goto L25
    }

    private static c b(XmlPullParser r5) {
        String r6 = hs.a(r5, "extent");
        if (r6 != null) goto L5;
        return null;
    L5:
        Matcher r1 = u.matcher(r6);
        if (r1.matches() == true) goto L14;
        StringBuilder r2 = new StringBuilder();
        String r3 = "Ignoring non-pixel tts extent: ";
    L8:
        r2.append(r3);
        r2.append(r6);
        kc.d("TtmlDecoder", r2.toString());
        return null;
    L14:
        return new c(Integer.parseInt((String) a1.a(r1.group(1))), Integer.parseInt((String) a1.a(r1.group(2))));
    L13:
        r2 = new StringBuilder();
        r3 = "Ignoring malformed tts extent: ";
        goto L8
    }

    private static float c(String r5) {
        Matcher r0 = s.matcher(r5);
        if (r0.matches() == true) goto L12;
        kc.d("TtmlDecoder", "Invalid value for shear: " + r5);
        return Float.MAX_VALUE;
    L12:
        return Math.min(100.0f, Math.max(-100.0f, Float.parseFloat((String) a1.a(r0.group(1)))));
    L9:
        e = move-exception;
        kc.c("TtmlDecoder", "Failed to parse shear: " + r5, e);
        return Float.MAX_VALUE;
    }

    private static String[] d(String r1) {
        String r2 = r1.trim();
        if (r2.isEmpty() == false) goto L6;
        return new String[0];
    L6:
        return yp.a(r2, "\\s+");
    }

    @Override // com.applovin.impl.bk
    protected kl a(byte[] r19, int r20, boolean r21) {
        XmlPullParser r2 = this.o.newPullParser();     // Catch: IOException -> L49 XmlPullParserException -> L52
        HashMap r9 = new HashMap();     // Catch: IOException -> L49 XmlPullParserException -> L52
        HashMap r10 = new HashMap();     // Catch: IOException -> L49 XmlPullParserException -> L52
        HashMap r11 = new HashMap();     // Catch: IOException -> L49 XmlPullParserException -> L52
        r10.put("", new ip(""));     // Catch: IOException -> L49 XmlPullParserException -> L52
        c r4 = null;
        r2.setInput(new ByteArrayInputStream(r19, 0, r20), null);     // Catch: IOException -> L49 XmlPullParserException -> L52
        ArrayDeque r12 = new ArrayDeque();     // Catch: IOException -> L49 XmlPullParserException -> L52
        int r0 = r2.getEventType();     // Catch: IOException -> L49 XmlPullParserException -> L52
        b r5 = w;     // Catch: IOException -> L49 XmlPullParserException -> L52
        a r6 = x;     // Catch: IOException -> L49 XmlPullParserException -> L52
        lp r14 = null;
        int r13 = 0;
    L5:
        if (r0 == 1) goto L45;
        hp r3 = (hp) r12.peek();     // Catch: IOException -> L49 XmlPullParserException -> L52
        if (r13 != 0) goto L39;
        String r15 = r2.getName();     // Catch: IOException -> L49 XmlPullParserException -> L52
        if (r0 != 2) goto L31;
        if ("tt".equals(r15) == false) goto L14;
        r5 = a(r2);     // Catch: IOException -> L49 XmlPullParserException -> L52
        r6 = a(r2, x);     // Catch: IOException -> L49 XmlPullParserException -> L52
        r4 = b(r2);     // Catch: IOException -> L49 XmlPullParserException -> L52
    L14:
        c r16 = r4;
        b r8 = r5;
        a r17 = r6;
        if (a(r15) == true) goto L19;
        kc.c("TtmlDecoder", "Ignoring unsupported tag: " + r2.getName());     // Catch: IOException -> L49 XmlPullParserException -> L52
        b r18 = r8;
    L29:
        r5 = r18;
        r4 = r16;
        r6 = r17;
    L40:
        r13 = r13 + 1;     // Catch: IOException -> L49 XmlPullParserException -> L52
    L44:
        r2.next();     // Catch: IOException -> L49 XmlPullParserException -> L52
        r0 = r2.getEventType();     // Catch: IOException -> L49 XmlPullParserException -> L52
        goto L5
    L19:
        if ("head".equals(r15) == false) goto L22;
        r18 = r8;
        a(r2, r9, r17, r16, r10, r11);     // Catch: IOException -> L49 XmlPullParserException -> L52
    L26:
        r5 = r18;
        r4 = r16;
        r6 = r17;
        goto L44
    L22:
        r18 = r8;
        hp r1 = a(r2, r3, r10, r18);     // Catch: ml -> L27 IOException -> L49 XmlPullParserException -> L52
        r12.push(r1);     // Catch: ml -> L27 IOException -> L49 XmlPullParserException -> L52
        if (r3 == null) goto L26;
        r3.a(r1);     // Catch: ml -> L27 IOException -> L49 XmlPullParserException -> L52
    L27:
        e = move-exception;
        kc.c("TtmlDecoder", "Suppressing parser error", e);     // Catch: IOException -> L49 XmlPullParserException -> L52
        goto L29
    L31:
        if (r0 != 4) goto L34;
        ((hp) a1.a(r3)).a(hp.a(r2.getText()));     // Catch: IOException -> L49 XmlPullParserException -> L52
        goto L44
    L34:
        if (r0 != 3) goto L44;
        if (r2.getName().equals("tt") == false) goto L38;
        r14 = new lp((hp) a1.a((hp) r12.peek()), r9, r10, r11);     // Catch: IOException -> L49 XmlPullParserException -> L52
    L38:
        r12.pop();     // Catch: IOException -> L49 XmlPullParserException -> L52
        goto L44
    L39:
        if (r0 == 2) goto L40;
        if (r0 != 3) goto L44;
        r13 = r13 - 1;     // Catch: IOException -> L49 XmlPullParserException -> L52
        goto L44
    L45:
        if (r14 == null) goto L48;
        return r14;
    L48:
        throw new ml("No TTML subtitles found");     // Catch: IOException -> L49 XmlPullParserException -> L52
    L49:
        e = move-exception;
        throw new IllegalStateException("Unexpected error when reading input.", e);
    L52:
        e = move-exception;
        throw new ml("Unable to decode source", e);
    }
}
