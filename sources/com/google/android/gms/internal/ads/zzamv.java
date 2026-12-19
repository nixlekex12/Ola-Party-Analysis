package com.google.android.gms.internal.ads;

import android.text.Layout;
import androidx.annotation.Nullable;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* JADX INFO: loaded from: classes3.dex */
public final class zzamv implements zzalv {
    static final Pattern zza = null;
    static final Pattern zzb = null;
    private static final Pattern zzc = null;
    private static final Pattern zzd = null;
    private static final Pattern zze = null;
    private static final Pattern zzf = null;
    private static final Pattern zzg = null;
    private static final zzamt zzh = null;
    private final XmlPullParserFactory zzi;

    static {
        zzc = Pattern.compile("^([0-9][0-9]+):([0-9][0-9]):([0-9][0-9])(?:(\\.[0-9]+)|:([0-9][0-9])(?:\\.([0-9]+))?)?$");
        zzd = Pattern.compile("^([0-9]+(?:\\.[0-9]+)?)(h|m|s|ms|f|t)$");
        zze = Pattern.compile("^(([0-9]*.)?[0-9]+)(px|em|%)$");
        zza = Pattern.compile("^([-+]?\\d+\\.?\\d*?)%$");
        zzb = Pattern.compile("^(\\d+\\.?\\d*?)% (\\d+\\.?\\d*?)%$");
        zzf = Pattern.compile("^(\\d+\\.?\\d*?)px (\\d+\\.?\\d*?)px$");
        zzg = Pattern.compile("^(\\d+) (\\d+)$");
        zzh = new zzamt(30.0f, 1, 1);
    }

    public zzamv() {
        XmlPullParserFactory r0 = XmlPullParserFactory.newInstance();     // Catch: XmlPullParserException -> L5
        this.zzi = r0;     // Catch: XmlPullParserException -> L5
        r0.setNamespaceAware(true);     // Catch: XmlPullParserException -> L5
        return;
    L5:
        e = move-exception;
        throw new RuntimeException("Couldn't create XmlPullParserFactory instance", e);
    }

    private static long zzc(String r13, zzamt r14) throws zzalr {
        Matcher r0 = zzc.matcher(r13);
        byte r7 = 2;
        if (r0.matches() == false) goto L17;
        String r15 = r0.group(1);
        r15.getClass();
        long r8 = Long.parseLong(r15) * 3600;
        String r16 = r0.group(2);
        r16.getClass();
        long r9 = Long.parseLong(r16) * 60;
        String r17 = r0.group(3);
        r17.getClass();
        double r10 = r8 + r9;
        double r11 = Long.parseLong(r17);
        String r18 = r0.group(4);
        double r5 = 0.0d;
        if (r18 == null) goto L7;
        double r12 = Double.parseDouble(r18);
    L8:
        double r19 = r10 + r11;
        String r110 = r0.group(5);
        if (r110 == null) goto L11;
        double r20 = Long.parseLong(r110) / r14.zza;
    L12:
        double r21 = r19 + r12;
        String r111 = r0.group(6);
        if (r111 == null) goto L16;
        r5 = (Long.parseLong(r111) / r14.zzb) / ((double) r14.zza);
    L16:
        return (long) (((r21 + r20) + r5) * 1000000.0d);
    L11:
        r20 = 0.0d;
        goto L12
    L7:
        r12 = 0.0d;
        goto L8
    L17:
        Matcher r1 = zzd.matcher(r13);
        if (r1.matches() == false) goto L67;
        String r112 = r1.group(1);
        r112.getClass();
        double r22 = Double.parseDouble(r112);
        String r113 = r1.group(2);
        r113.getClass();
        int r2 = r113.hashCode();
        if (r2 == 102) goto L48;
        if (r2 == 104) goto L45;
        if (r2 == 109) goto L42;
        if (r2 == 3494) goto L39;
        if (r2 == 115) goto L36;
        if (r2 == 116) goto L33;
    L50:
        r7 = -1;
    L51:
        if (r7 == 0) goto L62;
        if (r7 == 1) goto L61;
        if (r7 == 3) goto L59;
        if (r7 == 4) goto L58;
        if (r7 != 5) goto L65;
        double r114 = r14.zzc;
    L60:
        r22 = r22 / r114;
    L65:
        return (long) (r22 * 1000000.0d);
    L58:
        r114 = r14.zza;
        goto L60
    L59:
        r114 = 1000.0d;
        goto L60
    L61:
        double r115 = 60.0d;
    L63:
        r22 = r22 * r115;
        goto L65
    L62:
        r115 = 3600.0d;
        goto L63
    L33:
        if (r113.equals("t") == false) goto L50;
        r7 = 5;
        goto L51
    L36:
        if (r113.equals("s") == false) goto L50;
    L39:
        if (r113.equals("ms") == false) goto L50;
        r7 = 3;
        goto L51
    L42:
        if (r113.equals("m") == false) goto L50;
        r7 = 1;
        goto L51
    L45:
        if (r113.equals("h") == false) goto L50;
        r7 = 0;
        goto L51
    L48:
        if (r113.equals("f") == false) goto L50;
        r7 = 4;
        goto L51
    L67:
        throw new zzalr("Malformed time expression: ".concat(String.valueOf(r13)));
    }

    @Nullable
    private static Layout.Alignment zzd(String r5) {
        String r6 = zzfxm.zza(r5);
        switch(r6.hashCode()) {
            case -1364013995: goto L18;
            case 100571: goto L15;
            case 3317767: goto L12;
            case 108511772: goto L9;
            case 109757538: goto L6;
            default: goto L20;
        };
    L20:
        byte r7 = -1;
    L21:
        if (r7 == 0) goto L33;
        if (r7 == 1) goto L33;
        if (r7 == 2) goto L31;
        if (r7 == 3) goto L31;
        if (r7 == 4) goto L29;
        return null;
    L29:
        return Layout.Alignment.ALIGN_CENTER;
    L31:
        return Layout.Alignment.ALIGN_OPPOSITE;
    L33:
        return Layout.Alignment.ALIGN_NORMAL;
    L6:
        if (r6.equals("start") == false) goto L20;
        r7 = 1;
        goto L21
    L9:
        if (r6.equals("right") == false) goto L20;
        r7 = 2;
        goto L21
    L12:
        if (r6.equals("left") == false) goto L20;
        r7 = 0;
        goto L21
    L15:
        if (r6.equals("end") == false) goto L20;
        r7 = 3;
        goto L21
    L18:
        if (r6.equals("center") == false) goto L20;
        r7 = 4;
        goto L21
    }

    private static zzamy zze(@Nullable zzamy r0) {
        if (r0 == null) goto L4;
        return r0;
    L4:
        return new zzamy();
    }

    private static zzamy zzf(XmlPullParser r14, zzamy r15) {
        int r0 = r14.getAttributeCount();
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L216;
        String r3 = r14.getAttributeValue(r2);
        String r4 = r14.getAttributeName(r2);
        byte r8 = -1;
        switch(r4.hashCode()) {
            case -1550943582: goto L50;
            case -1224696685: goto L47;
            case -1065511464: goto L44;
            case -879295043: goto L41;
            case -734428249: goto L38;
            case 3355: goto L35;
            case 3511770: goto L32;
            case 94842723: goto L29;
            case 109403361: goto L26;
            case 110138194: goto L23;
            case 365601008: goto L20;
            case 921125321: goto L17;
            case 1115953443: goto L14;
            case 1287124693: goto L11;
            case 1754920356: goto L8;
            default: goto L52;
        };
    L52:
        byte r5 = -1;
    L54:
        switch(r5) {
            case 0: goto L213;
            case 1: goto L208;
            case 2: goto L204;
            case 3: goto L203;
            case 4: goto L221;
            case 5: goto L158;
            case 6: goto L157;
            case 7: goto L156;
            case 8: goto L155;
            case 9: goto L139;
            case 10: goto L107;
            case 11: goto L91;
            case 12: goto L67;
            case 13: goto L66;
            case 14: goto L56;
            default: goto L215;
        };
    L56:
        r15 = zze(r15);
        Matcher r6 = zza.matcher(r3);
        float r7 = Float.MAX_VALUE;
        if (r6.matches() == true) goto L219;
        zzfk.zzf("TtmlParser", "Invalid value for shear: ".concat(String.valueOf(r3)));
    L65:
        r15.zzy(r7);
        goto L215
    L219:
        String r9 = r6.group(1);     // Catch: NumberFormatException -> L63
        r9.getClass();
        r7 = Math.min(100.0f, Math.max(-100.0f, Float.parseFloat(r9)));     // Catch: NumberFormatException -> L63
    L63:
        e = move-exception;
        zzfk.zzg("TtmlParser", "Failed to parse shear: ".concat(String.valueOf(r3)), e);
        goto L65
    L66:
        r15 = zze(r15);
        r15.zzB(zzamr.zza(r3));
        goto L215
    L67:
        String r10 = zzfxm.zza(r3);
        switch(r10.hashCode()) {
            case -1461280213: goto L80;
            case -1026963764: goto L77;
            case 913457136: goto L74;
            case 1679736913: goto L71;
            default: goto L82;
        };
    L82:
        if (r8 == 0) goto L90;
        if (r8 == 1) goto L89;
        if (r8 == 2) goto L88;
        if (r8 != 3) goto L215;
        r15 = zze(r15);
        r15.zzC(false);
        goto L215
    L88:
        r15 = zze(r15);
        r15.zzC(true);
        goto L215
    L89:
        r15 = zze(r15);
        r15.zzu(false);
        goto L215
    L90:
        r15 = zze(r15);
        r15.zzu(true);
        goto L215
    L71:
        if (r10.equals("linethrough") == false) goto L82;
        r8 = 0;
        goto L82
    L74:
        if (r10.equals("nolinethrough") == false) goto L82;
        r8 = 1;
        goto L82
    L77:
        if (r10.equals("underline") == false) goto L82;
        r8 = 2;
        goto L82
    L80:
        if (r10.equals("nounderline") == false) goto L82;
        r8 = 3;
        goto L82
    L91:
        String r11 = zzfxm.zza(r3);
        int r12 = r11.hashCode();
        if (r12 == (-1392885889)) goto L100;
        if (r12 == 92734940) goto L97;
    L102:
        if (r8 == 0) goto L106;
        if (r8 != 1) goto L215;
        r15 = zze(r15);
        r15.zzw(2);
        goto L215
    L106:
        r15 = zze(r15);
        r15.zzw(1);
        goto L215
    L97:
        if (r11.equals("after") == false) goto L102;
        r8 = 1;
        goto L102
    L100:
        if (r11.equals("before") == false) goto L102;
        r8 = 0;
        goto L102
    L107:
        String r13 = zzfxm.zza(r3);
        switch(r13.hashCode()) {
            case -618561360: goto L126;
            case -410956671: goto L123;
            case -250518009: goto L120;
            case -136074796: goto L117;
            case 3016401: goto L114;
            case 3556653: goto L111;
            default: goto L128;
        };
    L128:
        if (r8 == 0) goto L138;
        if (r8 == 1) goto L137;
        if (r8 == 2) goto L137;
        if (r8 == 3) goto L136;
        if (r8 == 4) goto L136;
        if (r8 != 5) goto L215;
        r15 = zze(r15);
        r15.zzx(4);
    L136:
        r15 = zze(r15);
        r15.zzx(3);
    L137:
        r15 = zze(r15);
        r15.zzx(2);
        goto L215
    L138:
        r15 = zze(r15);
        r15.zzx(1);
        goto L215
    L111:
        if (r13.equals("text") == false) goto L128;
        r8 = 3;
        goto L128
    L114:
        if (r13.equals("base") == false) goto L128;
        r8 = 1;
        goto L128
    L117:
        if (r13.equals("textContainer") == false) goto L128;
        r8 = 4;
        goto L128
    L120:
        if (r13.equals("delimiter") == false) goto L128;
        r8 = 5;
        goto L128
    L123:
        if (r13.equals("container") == false) goto L128;
        r8 = 0;
        goto L128
    L126:
        if (r13.equals("baseContainer") == false) goto L128;
        r8 = 2;
        goto L128
    L139:
        String r16 = zzfxm.zza(r3);
        int r17 = r16.hashCode();
        if (r17 == 96673) goto L148;
        if (r17 == 3387192) goto L145;
    L150:
        if (r8 == 0) goto L154;
        if (r8 != 1) goto L215;
        r15 = zze(r15);
        r15.zzA(true);
        goto L215
    L154:
        r15 = zze(r15);
        r15.zzA(false);
        goto L215
    L145:
        if (r16.equals("none") == false) goto L150;
        r8 = 0;
        goto L150
    L148:
        if (r16.equals("all") == false) goto L150;
        r8 = 1;
        goto L150
    L155:
        r15 = zze(r15);
        r15.zzv(zzd(r3));
        goto L215
    L156:
        r15 = zze(r15);
        r15.zzz(zzd(r3));
        goto L215
    L157:
        r15 = zze(r15);
        r15.zzt("italic".equalsIgnoreCase(r3));
        goto L215
    L158:
        r15 = zze(r15);
        r15.zzn("bold".equalsIgnoreCase(r3));
        goto L215
    L203:
        r15 = zze(r15);
        r15.zzp(r3);
        goto L215
    L204:
        r15 = zze(r15);
        r15.zzo(zzet.zzb(r3));     // Catch: IllegalArgumentException -> L207
    L207:
        String r18 = String.valueOf(r3);
        String r19 = "Failed parsing color value: ";
    L202:
        zzfk.zzf("TtmlParser", r19.concat(r18));
        goto L215
    L208:
        r15 = zze(r15);
        r15.zzm(zzet.zzb(r3));     // Catch: IllegalArgumentException -> L211
    L211:
        r18 = String.valueOf(r3);
        r19 = "Failed parsing background value: ";
        goto L202
    L221:
        r15 = zze(r15);     // Catch: zzalr -> L201
        int r20 = zzgd.zza;     // Catch: zzalr -> L201
        String[] r21 = r3.split("\\s+", -1);     // Catch: zzalr -> L201
        int r22 = r21.length;     // Catch: zzalr -> L201
        if (r22 != 1) goto L162;
        Matcher r23 = zze.matcher(r3);     // Catch: zzalr -> L201
    L166:
        if (r23.matches() == false) goto L198;
        String r24 = r23.group(3);     // Catch: zzalr -> L201
        r24.getClass();
        int r110 = r24.hashCode();     // Catch: zzalr -> L201
        if (r110 == 37) goto L184;
        if (r110 == 3240) goto L181;
        if (r110 == 3592) goto L178;
    L186:
        if (r8 == 0) goto L193;
        if (r8 == 1) goto L192;
        if (r8 != 2) goto L191;
        r15.zzr(3);     // Catch: zzalr -> L201
    L194:
        String r25 = r23.group(1);     // Catch: zzalr -> L201
        r25.getClass();
        r15.zzq(Float.parseFloat(r25));     // Catch: zzalr -> L201
        goto L215
    L191:
        throw new zzalr("Invalid unit for fontSize: '" + r24 + "'.");     // Catch: zzalr -> L201
    L192:
        r15.zzr(2);     // Catch: zzalr -> L201
        goto L194
    L193:
        r15.zzr(1);     // Catch: zzalr -> L201
        goto L194
    L178:
        if (r24.equals("px") == false) goto L186;
        r8 = 0;
        goto L186
    L181:
        if (r24.equals("em") == false) goto L186;
        r8 = 1;
        goto L186
    L184:
        if (r24.equals("%") == false) goto L186;
        r8 = 2;
        goto L186
    L198:
        throw new zzalr("Invalid expression for fontSize: '" + r3 + "'.");     // Catch: zzalr -> L201
    L162:
        if (r22 != 2) goto L200;
        r23 = zze.matcher(r21[1]);     // Catch: zzalr -> L201
        zzfk.zzf("TtmlParser", "Multiple values in fontSize attribute. Picking the second value for vertical font size and ignoring the first.");     // Catch: zzalr -> L201
        goto L166
    L200:
        throw new zzalr("Invalid number of entries for fontSize: " + r22 + ".");     // Catch: zzalr -> L201
    L201:
        r18 = String.valueOf(r3);
        r19 = "Failed parsing fontSize value: ";
        goto L202
    L213:
        if ("style".equals(r14.getName()) == false) goto L215;
        r15 = zze(r15);
        r15.zzs(r3);
    L215:
        r2 = r2 + 1;
        goto L3
    L8:
        if (r4.equals("multiRowAlign") == false) goto L52;
        r5 = 8;
        goto L54
    L11:
        if (r4.equals("backgroundColor") == false) goto L52;
        r5 = 1;
        goto L54
    L14:
        if (r4.equals("rubyPosition") == false) goto L52;
        r5 = 11;
        goto L54
    L17:
        if (r4.equals("textEmphasis") == false) goto L52;
        r5 = 13;
        goto L54
    L20:
        if (r4.equals("fontSize") == false) goto L52;
        r5 = 4;
        goto L54
    L23:
        if (r4.equals("textCombine") == false) goto L52;
        r5 = 9;
        goto L54
    L26:
        if (r4.equals("shear") == false) goto L52;
        r5 = 14;
        goto L54
    L29:
        if (r4.equals(RemoteMessageConst.Notification.COLOR) == false) goto L52;
        r5 = 2;
        goto L54
    L32:
        if (r4.equals("ruby") == false) goto L52;
        r5 = 10;
        goto L54
    L35:
        if (r4.equals("id") == false) goto L52;
        r5 = 0;
        goto L54
    L38:
        if (r4.equals("fontWeight") == false) goto L52;
        r5 = 5;
        goto L54
    L41:
        if (r4.equals("textDecoration") == false) goto L52;
        r5 = 12;
        goto L54
    L44:
        if (r4.equals("textAlign") == false) goto L52;
        r5 = 7;
        goto L54
    L47:
        if (r4.equals("fontFamily") == false) goto L52;
        r5 = 3;
        goto L54
    L50:
        if (r4.equals("fontStyle") == false) goto L52;
        r5 = 6;
        goto L54
    L216:
        return r15;
    }

    private static String[] zzg(String r2) {
        String r3 = r2.trim();
        if (r3.isEmpty() == true) goto L7;
        int r0 = zzgd.zza;
        return r3.split("\\s+", -1);
    L7:
        return new String[0];
    }

    @Override // com.google.android.gms.internal.ads.zzalv
    public final void zza(byte[] r1, int r2, int r3, zzalu r4, zzev r5) {
        zzalp.zza(zzb(r1, r2, r3), r4, r5);
    }

    public final zzalq zzb(byte[] r42, int r43, int r44) {
        String r1 = "";
        String r2 = "http://www.w3.org/ns/ttml#parameter";
        XmlPullParser r4 = this.zzi.newPullParser();     // Catch: IOException -> L391 XmlPullParserException -> L394
        HashMap r5 = new HashMap();     // Catch: IOException -> L391 XmlPullParserException -> L394
        HashMap r6 = new HashMap();     // Catch: IOException -> L391 XmlPullParserException -> L394
        HashMap r7 = new HashMap();     // Catch: IOException -> L391 XmlPullParserException -> L394
        r6.put("", new zzamw("", -3.4028235E38f, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, Integer.MIN_VALUE, -3.4028235E38f, Integer.MIN_VALUE));     // Catch: IOException -> L391 XmlPullParserException -> L394
        r4.setInput(new ByteArrayInputStream(r42, r43, r44), null);     // Catch: IOException -> L391 XmlPullParserException -> L394
        ArrayDeque r8 = new ArrayDeque();     // Catch: IOException -> L391 XmlPullParserException -> L394
        int r10 = r4.getEventType();     // Catch: IOException -> L391 XmlPullParserException -> L394
        zzamt r11 = zzh;     // Catch: IOException -> L391 XmlPullParserException -> L394
        zzamz r14 = null;
        zzamu r16 = null;
        int r15 = 0;
        int r17 = 15;
    L5:
        if (r10 == 1) goto L389;
        zzams r9 = (zzams) r8.peek();     // Catch: IOException -> L391 XmlPullParserException -> L394
        if (r15 != 0) goto L378;
        String r13 = r4.getName();     // Catch: IOException -> L391 XmlPullParserException -> L394
        String r20 = r1;
        if (r10 == 2) goto L13;
        String r26 = r2;
        HashMap r38 = r5;
        ArrayDeque r3 = r8;
        zzamz r23 = r14;
        int r24 = r15;
        if (r10 != 4) goto L369;
        r9.getClass();
        r9.zzf(zzams.zzc(r4.getText()));     // Catch: IOException -> L391 XmlPullParserException -> L394
    L377:
        HashMap r12 = r38;
    L385:
        r14 = r23;
    L386:
        r15 = r24;
    L387:
        r4.next();     // Catch: IOException -> L391 XmlPullParserException -> L394
        r10 = r4.getEventType();     // Catch: IOException -> L391 XmlPullParserException -> L394
        r5 = r12;
        r8 = r3;
        r1 = r20;
        r2 = r26;
        goto L5
    L369:
        if (r10 != 3) goto L377;
        if (r4.getName().equals("tt") == false) goto L375;
        zzams r18 = (zzams) r3.peek();     // Catch: IOException -> L391 XmlPullParserException -> L394
        r18.getClass();
        r12 = r38;
        r14 = new zzamz(r18, r12, r6, r7);     // Catch: IOException -> L391 XmlPullParserException -> L394
    L376:
        r3.pop();     // Catch: IOException -> L391 XmlPullParserException -> L394
        goto L386
    L375:
        r12 = r38;
        r14 = r23;
        goto L376
    L13:
        if ("tt".equals(r13) == false) goto L79;
        String r19 = r4.getAttributeValue(r2, "frameRate");     // Catch: IOException -> L391 XmlPullParserException -> L394
        if (r19 == null) goto L17;
        int r110 = Integer.parseInt(r19);     // Catch: IOException -> L391 XmlPullParserException -> L394
    L18:
        String r111 = r4.getAttributeValue(r2, "frameRateMultiplier");     // Catch: IOException -> L391 XmlPullParserException -> L394
        if (r111 == null) goto L26;
        int r112 = zzgd.zza;     // Catch: IOException -> L391 XmlPullParserException -> L394
        String[] r113 = r111.split(" ", -1);     // Catch: IOException -> L391 XmlPullParserException -> L394
        if (r113.length != 2) goto L24;
        boolean r114 = true;
    L25:
        zzeq.zze(r114, "frameRateMultiplier doesn't have 2 parts");     // Catch: IOException -> L391 XmlPullParserException -> L394
        float r115 = Integer.parseInt(r113[0]) / Integer.parseInt(r113[1]);     // Catch: IOException -> L391 XmlPullParserException -> L394
    L27:
        zzamt r116 = zzh;     // Catch: IOException -> L391 XmlPullParserException -> L394
        int r117 = r116.zzb;     // Catch: IOException -> L391 XmlPullParserException -> L394
        String r118 = r4.getAttributeValue(r2, "subFrameRate");     // Catch: IOException -> L391 XmlPullParserException -> L394
        if (r118 == null) goto L30;
        int r119 = Integer.parseInt(r118);     // Catch: IOException -> L391 XmlPullParserException -> L394
    L31:
        int r120 = r116.zzc;     // Catch: IOException -> L391 XmlPullParserException -> L394
        String r121 = r4.getAttributeValue(r2, "tickRate");     // Catch: IOException -> L391 XmlPullParserException -> L394
        if (r121 == null) goto L34;
        int r122 = Integer.parseInt(r121);     // Catch: IOException -> L391 XmlPullParserException -> L394
    L35:
        zzamt r21 = new zzamt(r110 * r115, r119, r122);     // Catch: IOException -> L391 XmlPullParserException -> L394
        String r123 = r4.getAttributeValue(r2, "cellResolution");     // Catch: IOException -> L391 XmlPullParserException -> L394
        if (r123 != null) goto L39;
    L37:
        r26 = r2;
        zzamt r124 = r21;
    L38:
        r17 = 15;
    L62:
        String r22 = zzge.zza(r4, "extent");     // Catch: IOException -> L391 XmlPullParserException -> L394
        if (r22 != null) goto L65;
    L64:
        r16 = null;
    L78:
        r11 = r124;
    L81:
        String r25 = "metadata";
        if (r13.equals("tt") == true) goto L114;
        if (r13.equals("head") == true) goto L114;
        if (r13.equals("body") == true) goto L114;
        if (r13.equals("div") == true) goto L114;
        if (r13.equals("p") == true) goto L114;
        if (r13.equals("span") == true) goto L114;
        if (r13.equals("br") == true) goto L114;
        if (r13.equals("style") == true) goto L114;
        if (r13.equals("styling") == true) goto L114;
        if (r13.equals("layout") == true) goto L114;
        if (r13.equals("region") == true) goto L114;
        if (r13.equals("metadata") == true) goto L114;
        if (r13.equals("image") == true) goto L114;
        if (r13.equals(RemoteMessageConst.DATA) == true) goto L114;
        if (r13.equals("information") == true) goto L114;
        zzfk.zze("TtmlParser", "Ignoring unsupported tag: " + r4.getName());     // Catch: IOException -> L391 XmlPullParserException -> L394
        r12 = r5;
        r3 = r8;
    L363:
        r15 = 1;
    L114:
        if ("head".equals(r13) == false) goto L258;
    L115:
        r4.next();     // Catch: IOException -> L391 XmlPullParserException -> L394
        if (zzge.zzc(r4, "style") == false) goto L126;
        String r27 = zzge.zza(r4, "style");     // Catch: IOException -> L391 XmlPullParserException -> L394
        zzamy r28 = zzf(r4, new zzamy());     // Catch: IOException -> L391 XmlPullParserException -> L394
        if (r27 == null) goto L123;
        String[] r29 = zzg(r27);     // Catch: IOException -> L391 XmlPullParserException -> L394
        int r125 = r29.length;     // Catch: IOException -> L391 XmlPullParserException -> L394
        int r126 = 0;
    L120:
        if (r126 >= r125) goto L123;
        r28.zzl((zzamy) r5.get(r29[r126]));     // Catch: IOException -> L391 XmlPullParserException -> L394
        r126 = r126 + 1;     // Catch: IOException -> L391 XmlPullParserException -> L394
        r125 = r125;
    L123:
        String r30 = r28.zzE();     // Catch: IOException -> L391 XmlPullParserException -> L394
        if (r30 == null) goto L138;
        r5.put(r30, r28);     // Catch: IOException -> L391 XmlPullParserException -> L394
    L138:
        String r127 = r25;
        HashMap r39 = r5;
    L255:
        if (zzge.zzb(r4, "head") == true) goto L256;
        r11 = r11;
        r25 = r127;
        r5 = r39;
        goto L115
    L256:
        zzamt r31 = r11;
        r3 = r8;
    L353:
        r11 = r31;
        r16 = r16;
        r17 = r17;
        r14 = r14;
        r15 = r15;
        r12 = r39;
        goto L387
    L126:
        r11 = r11;
        if (zzge.zzc(r4, "region") == false) goto L130;
        String r210 = zzge.zza(r4, "id");     // Catch: IOException -> L391 XmlPullParserException -> L394
        if (r210 != null) goto L143;
        r127 = r25;
        r39 = r5;
    L142:
        zzamw r32 = null;
    L252:
        if (r32 == null) goto L255;
        r6.put(r32.zza, r32);     // Catch: IOException -> L391 XmlPullParserException -> L394
        goto L255
    L143:
        String r33 = zzge.zza(r4, "origin");     // Catch: IOException -> L391 XmlPullParserException -> L394
        if (r33 == null) goto L251;
        Pattern r34 = zzb;     // Catch: IOException -> L391 XmlPullParserException -> L394
        Matcher r128 = r34.matcher(r33);     // Catch: IOException -> L391 XmlPullParserException -> L394
        Pattern r129 = zzf;     // Catch: IOException -> L391 XmlPullParserException -> L394
        r127 = r25;
        Matcher r35 = r129.matcher(r33);     // Catch: IOException -> L391 XmlPullParserException -> L394
        if (r128.matches() == false) goto L157;
        r39 = r5;
        String r36 = r128.group(1);     // Catch: NumberFormatException -> L155 IOException -> L391 XmlPullParserException -> L394
        r36.getClass();
        float r37 = Float.parseFloat(r36) / 100.0f;     // Catch: NumberFormatException -> L155 IOException -> L391 XmlPullParserException -> L394
        String r130 = r128.group(2);     // Catch: NumberFormatException -> L155 IOException -> L391 XmlPullParserException -> L394
        r130.getClass();
        float r40 = Float.parseFloat(r130) / 100.0f;
        float r211 = r37;
    L169:
        String r41 = zzge.zza(r4, "extent");     // Catch: IOException -> L391 XmlPullParserException -> L394
        if (r41 == null) goto L248;
        Matcher r45 = r34.matcher(r41);     // Catch: IOException -> L391 XmlPullParserException -> L394
        Matcher r46 = r129.matcher(r41);     // Catch: IOException -> L391 XmlPullParserException -> L394
        if (r45.matches() == false) goto L182;
        String r47 = r45.group(1);     // Catch: NumberFormatException -> L180 IOException -> L391 XmlPullParserException -> L394
        r47.getClass();
        float r48 = Float.parseFloat(r47) / 100.0f;     // Catch: NumberFormatException -> L180 IOException -> L391 XmlPullParserException -> L394
        String r49 = r45.group(2);     // Catch: NumberFormatException -> L180 IOException -> L391 XmlPullParserException -> L394
        r49.getClass();
        float r310 = Float.parseFloat(r49) / 100.0f;
        float r311 = r48;
    L193:
        String r50 = zzge.zza(r4, "displayAlign");     // Catch: IOException -> L391 XmlPullParserException -> L394
        if (r50 == null) goto L214;
        String r51 = zzfxm.zza(r50);     // Catch: IOException -> L391 XmlPullParserException -> L394
        int r52 = r51.hashCode();     // Catch: IOException -> L391 XmlPullParserException -> L394
        if (r52 == (-1364013995)) goto L205;
        if (r52 == 92734940) goto L202;
    L207:
        byte r53 = -1;
    L208:
        if (r53 != 0) goto L210;
        float r312 = r40 + (r310 / 2.0f);
        int r313 = 1;
    L215:
        float r314 = 1.0f / r17;
        String r54 = zzge.zza(r4, "writingMode");     // Catch: IOException -> L391 XmlPullParserException -> L394
        if (r54 == null) goto L244;
        String r55 = zzfxm.zza(r54);     // Catch: IOException -> L391 XmlPullParserException -> L394
        int r56 = r55.hashCode();     // Catch: IOException -> L391 XmlPullParserException -> L394
        if (r56 == 3694) goto L233;
        if (r56 == 3553396) goto L230;
        if (r56 == 3553576) goto L227;
    L235:
        byte r57 = -1;
    L236:
        if (r57 != 0) goto L238;
    L243:
        int r315 = 2;
    L245:
        r32 = new zzamw(r210, r211, r312, 0, r313, r311, r310, 1, r314, r315);     // Catch: IOException -> L391 XmlPullParserException -> L394
        goto L252
    L238:
        if (r57 == 1) goto L243;
        if (r57 != 2) goto L244;
        r315 = 1;
        goto L245
    L227:
        if (r55.equals("tbrl") == false) goto L235;
        r57 = 2;
        goto L236
    L230:
        if (r55.equals("tblr") == false) goto L235;
        r57 = 1;
        goto L236
    L233:
        if (r55.equals("tb") == false) goto L235;
        r57 = 0;
    L244:
        r315 = Integer.MIN_VALUE;
        goto L245
    L210:
        if (r53 != 1) goto L214;
        r312 = r40 + r310;
        r313 = 2;
        goto L215
    L202:
        if (r51.equals("after") == false) goto L207;
        r53 = 1;
        goto L208
    L205:
        if (r51.equals("center") == false) goto L207;
        r53 = 0;
    L214:
        r312 = r40;
        r313 = 0;
        goto L215
    L180:
        String r58 = "Ignoring region with malformed extent: ".concat(r33);     // Catch: IOException -> L391 XmlPullParserException -> L394
    L156:
        zzfk.zzf("TtmlParser", r58);     // Catch: IOException -> L391 XmlPullParserException -> L394
        goto L142
    L182:
        if (r46.matches() == false) goto L247;
        if (r16 != null) goto L401;
        r58 = "Ignoring region with missing tts:extent: ".concat(r33);     // Catch: IOException -> L391 XmlPullParserException -> L394
        goto L156
    L401:
        String r131 = r46.group(1);     // Catch: NumberFormatException -> L246 IOException -> L391 XmlPullParserException -> L394
        r131.getClass();
        int r59 = Integer.parseInt(r131);     // Catch: NumberFormatException -> L246 IOException -> L391 XmlPullParserException -> L394
        String r60 = r46.group(2);     // Catch: NumberFormatException -> L246 IOException -> L391 XmlPullParserException -> L394
        r60.getClass();
        int r61 = Integer.parseInt(r60);     // Catch: NumberFormatException -> L246 IOException -> L391 XmlPullParserException -> L394
        float r62 = r59 / r16.zza;     // Catch: NumberFormatException -> L246 IOException -> L391 XmlPullParserException -> L394
        r310 = r61 / r16.zzb;
        r311 = r62;
        goto L193
    L246:
        r58 = "Ignoring region with malformed extent: ".concat(r33);     // Catch: IOException -> L391 XmlPullParserException -> L394
        goto L156
    L247:
        r58 = "Ignoring region with unsupported extent: ".concat(r33);     // Catch: IOException -> L391 XmlPullParserException -> L394
        goto L156
    L248:
        r58 = "Ignoring region without an extent";
        goto L156
    L155:
        r58 = "Ignoring region with malformed origin: ".concat(r33);     // Catch: IOException -> L391 XmlPullParserException -> L394
        goto L156
    L157:
        r39 = r5;
        if (r35.matches() == false) goto L250;
        if (r16 != null) goto L415;
        r58 = "Ignoring region with missing tts:extent: ".concat(r33);     // Catch: IOException -> L391 XmlPullParserException -> L394
        goto L156
    L415:
        String r132 = r35.group(1);     // Catch: NumberFormatException -> L249 IOException -> L391 XmlPullParserException -> L394
        r132.getClass();
        int r63 = Integer.parseInt(r132);     // Catch: NumberFormatException -> L249 IOException -> L391 XmlPullParserException -> L394
        String r64 = r35.group(2);     // Catch: NumberFormatException -> L249 IOException -> L391 XmlPullParserException -> L394
        r64.getClass();
        int r65 = Integer.parseInt(r64);     // Catch: NumberFormatException -> L249 IOException -> L391 XmlPullParserException -> L394
        float r66 = r65;
        r211 = r63 / r16.zza;     // Catch: NumberFormatException -> L249 IOException -> L391 XmlPullParserException -> L394
        r40 = r66 / r16.zzb;
        goto L169
    L249:
        r58 = "Ignoring region with malformed origin: ".concat(r33);     // Catch: IOException -> L391 XmlPullParserException -> L394
        goto L156
    L250:
        r58 = "Ignoring region with unsupported origin: ".concat(r33);     // Catch: IOException -> L391 XmlPullParserException -> L394
        goto L156
    L251:
        r127 = r25;
        r39 = r5;
        r58 = "Ignoring region without an origin";
        goto L156
    L130:
        if (zzge.zzc(r4, r25) == false) goto L138;
    L131:
        r4.next();     // Catch: IOException -> L391 XmlPullParserException -> L394
        if (zzge.zzc(r4, "image") == false) goto L137;
        String r67 = zzge.zza(r4, "id");     // Catch: IOException -> L391 XmlPullParserException -> L394
        if (r67 == null) goto L137;
        r7.put(r67, r4.nextText());     // Catch: IOException -> L391 XmlPullParserException -> L394
    L137:
        if (zzge.zzb(r4, r25) == false) goto L131;
    L258:
        r39 = r5;
        zzamt r133 = r11;
        int r68 = r4.getAttributeCount();     // Catch: zzalr -> L358 IOException -> L391 XmlPullParserException -> L394
        zzamy r316 = zzf(r4, null);     // Catch: zzalr -> L358 IOException -> L391 XmlPullParserException -> L394
        String[] r317 = null;
        String r318 = null;
        String r319 = r20;
        long r212 = -9223372036854775807L;
        long r320 = -9223372036854775807L;
        long r321 = -9223372036854775807L;
        int r69 = 0;
    L261:
        if (r69 >= r68) goto L320;
        String r70 = r4.getAttributeName(r69);     // Catch: zzalr -> L316 IOException -> L391 XmlPullParserException -> L394
        String r134 = r4.getAttributeValue(r69);     // Catch: zzalr -> L316 IOException -> L391 XmlPullParserException -> L394
        switch(r70.hashCode()) {
            case -934795532: goto L282;
            case 99841: goto L279;
            case 100571: goto L276;
            case 93616297: goto L273;
            case 109780401: goto L270;
            case 1292595405: goto L267;
            default: goto L284;
        };
    L284:
        byte r71 = -1;
    L285:
        if (r71 != 0) goto L287;
        r31 = r133;
        r320 = zzc(r134, r31);     // Catch: zzalr -> L333 IOException -> L391 XmlPullParserException -> L394
    L417:
        r69 = r69 + 1;     // Catch: zzalr -> L333 IOException -> L391 XmlPullParserException -> L394
        r133 = r31;
    L333:
        e = e;
    L318:
        zzalr r72 = e;
    L319:
        r3 = r8;
    L361:
        zzfk.zzg("TtmlParser", "Suppressing parser error", r72);     // Catch: IOException -> L391 XmlPullParserException -> L394
        r11 = r31;
        r12 = r39;
        goto L363
    L287:
        if (r71 != 1) goto L289;
        r31 = r133;
        r212 = zzc(r134, r31);     // Catch: zzalr -> L333 IOException -> L391 XmlPullParserException -> L394
        goto L417
    L289:
        if (r71 != 2) goto L291;
        r31 = r133;
        r321 = zzc(r134, r31);     // Catch: zzalr -> L333 IOException -> L391 XmlPullParserException -> L394
        goto L417
    L291:
        if (r71 != 3) goto L293;
        String[] r73 = zzg(r134);     // Catch: zzalr -> L309 IOException -> L391 XmlPullParserException -> L394
        if (r73.length <= 0) goto L308;
        r317 = r73;
    L308:
        r31 = r133;
        goto L417
    L293:
        if (r71 == 4) goto L303;
        if (r71 != 5) goto L308;
        if (r134.startsWith("#") == false) goto L308;
        r318 = r134.substring(1);     // Catch: zzalr -> L309 IOException -> L391 XmlPullParserException -> L394
    L309:
        e = e;
    L310:
        r72 = e;
        r31 = r133;
    L300:
        e = e;
        goto L310
    L303:
        if (r6.containsKey(r134) == false) goto L308;
        r319 = r134;
        goto L308
    L267:
        if (r70.equals("backgroundImage") == false) goto L284;
        r71 = 5;
        goto L285
    L270:
        if (r70.equals("style") == false) goto L284;
        r71 = 3;
        goto L285
    L273:
        if (r70.equals("begin") == false) goto L284;
        r71 = 0;
        goto L285
    L276:
        if (r70.equals("end") == false) goto L284;
        r71 = 1;
        goto L285
    L279:
        if (r70.equals("dur") == false) goto L284;
        r71 = 2;
        goto L285
    L282:
        if (r70.equals("region") == false) goto L284;
        r71 = 4;
    L316:
        e = e;
        r31 = r133;
        goto L318
    L320:
        r31 = r133;
        if (r9 == null) goto L335;
        long r135 = r9.zzd;     // Catch: zzalr -> L333 IOException -> L391 XmlPullParserException -> L394
        if (r135 != (-9223372036854775807L)) goto L325;
    L332:
        zzams r74 = r9;
    L337:
        if (r212 == (-9223372036854775807L)) goto L339;
        long r322 = r212;
    L421:
        zzams r75 = zzams.zzb(r4.getName(), r320, r322, r316, r317, r319, r318, r74);     // Catch: zzalr -> L356 IOException -> L391 XmlPullParserException -> L394
        r3 = r8;
        r3.push(r75);     // Catch: zzalr -> L354 IOException -> L391 XmlPullParserException -> L394
        if (r9 == null) goto L353;
        r9.zzf(r75);     // Catch: zzalr -> L354 IOException -> L391 XmlPullParserException -> L394
    L354:
        e = e;
    L360:
        r72 = e;
    L356:
        e = e;
        r3 = r8;
        goto L360
    L339:
        if (r321 == (-9223372036854775807L)) goto L341;
        r322 = r320 + r321;     // Catch: zzalr -> L333 IOException -> L391 XmlPullParserException -> L394
        goto L421
    L341:
        if (r74 == null) goto L346;
        long r136 = r74.zze;     // Catch: zzalr -> L333 IOException -> L391 XmlPullParserException -> L394
        if (r136 == (-9223372036854775807L)) goto L346;
        r322 = r136;
    L346:
        r322 = -9223372036854775807L;
        goto L421
    L325:
        if (r320 == (-9223372036854775807L)) goto L327;
        r320 = r320 + r135;     // Catch: zzalr -> L333 IOException -> L391 XmlPullParserException -> L394
    L329:
        if (r212 == (-9223372036854775807L)) goto L331;
        r212 = r212 + r135;     // Catch: zzalr -> L333 IOException -> L391 XmlPullParserException -> L394
        goto L332
    L331:
        r74 = r9;
        r212 = -9223372036854775807L;
        goto L337
    L327:
        r320 = -9223372036854775807L;
        goto L329
    L335:
        r74 = null;
    L358:
        e = e;
        r31 = r133;
        r3 = r8;
        goto L360
    L65:
        Matcher r76 = zzf.matcher(r22);     // Catch: IOException -> L391 XmlPullParserException -> L394
        if (r76.matches() == true) goto L419;
        String r77 = "Ignoring non-pixel tts extent: ".concat(r22);     // Catch: IOException -> L391 XmlPullParserException -> L394
    L68:
        zzfk.zzf("TtmlParser", r77);     // Catch: IOException -> L391 XmlPullParserException -> L394
        goto L64
    L419:
        String r137 = r76.group(1);     // Catch: NumberFormatException -> L77 IOException -> L391 XmlPullParserException -> L394
        r137.getClass();
        int r78 = Integer.parseInt(r137);     // Catch: NumberFormatException -> L77 IOException -> L391 XmlPullParserException -> L394
        String r79 = r76.group(2);     // Catch: NumberFormatException -> L77 IOException -> L391 XmlPullParserException -> L394
        r79.getClass();
        r16 = new zzamu(r78, Integer.parseInt(r79));     // Catch: NumberFormatException -> L77 IOException -> L391 XmlPullParserException -> L394
    L77:
        r77 = "Ignoring malformed tts extent: ".concat(r22);     // Catch: IOException -> L391 XmlPullParserException -> L394
        goto L68
    L39:
        Matcher r138 = zzg.matcher(r123);     // Catch: IOException -> L391 XmlPullParserException -> L394
        if (r138.matches() == true) goto L399;
        zzfk.zzf("TtmlParser", "Ignoring malformed cell resolution: ".concat(r123));     // Catch: IOException -> L391 XmlPullParserException -> L394
        goto L37
    L399:
        String r139 = r138.group(1);     // Catch: NumberFormatException -> L59 IOException -> L391 XmlPullParserException -> L394
        r139.getClass();
        int r140 = Integer.parseInt(r139);     // Catch: NumberFormatException -> L59 IOException -> L391 XmlPullParserException -> L394
        String r141 = r138.group(2);     // Catch: NumberFormatException -> L59 IOException -> L391 XmlPullParserException -> L394
        r141.getClass();
        int r142 = Integer.parseInt(r141);     // Catch: NumberFormatException -> L59 IOException -> L391 XmlPullParserException -> L394
        r26 = r2;
        if (r140 == 0) goto L54;
        if (r142 == 0) goto L53;
        r17 = r142;
        boolean r143 = true;
    L403:
        StringBuilder r80 = new StringBuilder();     // Catch: NumberFormatException -> L398 IOException -> L391 XmlPullParserException -> L394
        r124 = r21;
        r80.append("Invalid cell resolution ");     // Catch: NumberFormatException -> L397 IOException -> L391 XmlPullParserException -> L394
        r80.append(r140);     // Catch: NumberFormatException -> L397 IOException -> L391 XmlPullParserException -> L394
        r80.append(" ");     // Catch: NumberFormatException -> L397 IOException -> L391 XmlPullParserException -> L394
        r80.append(r17);     // Catch: NumberFormatException -> L397 IOException -> L391 XmlPullParserException -> L394
        zzeq.zze(r143, r80.toString());     // Catch: NumberFormatException -> L397 IOException -> L391 XmlPullParserException -> L394
    L61:
        zzfk.zzf("TtmlParser", "Ignoring malformed cell resolution: ".concat(r123));     // Catch: IOException -> L391 XmlPullParserException -> L394
    L60:
        r124 = r21;
        goto L61
    L53:
        r143 = false;
        r17 = 0;
        goto L403
    L54:
        r17 = r142;
        r143 = false;
    L59:
        r26 = r2;
        goto L60
    L34:
        r122 = r120;
        goto L35
    L30:
        r119 = r117;
        goto L31
    L24:
        r114 = false;
        goto L25
    L26:
        r115 = 1.0f;
        goto L27
    L17:
        r110 = 30;
        goto L18
    L79:
        r26 = r2;
        r8 = r8;
        r14 = r14;
        r15 = r15;
        r16 = r16;
        r17 = r17;
        goto L81
    L378:
        r20 = r1;
        r26 = r2;
        r12 = r5;
        r3 = r8;
        r23 = r14;
        r24 = r15;
        if (r10 != 2) goto L383;
        r15 = r24 + 1;     // Catch: IOException -> L391 XmlPullParserException -> L394
    L381:
        r14 = r23;
        goto L387
    L383:
        if (r10 != 3) goto L385;
        r15 = r24 - 1;     // Catch: IOException -> L391 XmlPullParserException -> L394
        goto L381
    L389:
        zzamz r213 = r14;
        r213.getClass();
        return r213;
    L391:
        e = move-exception;
        throw new IllegalStateException("Unexpected error when reading input.", e);
    L394:
        e = move-exception;
        throw new IllegalStateException("Unable to decode source", e);
    }
}
