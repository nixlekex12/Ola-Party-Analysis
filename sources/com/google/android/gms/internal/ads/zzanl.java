package com.google.android.gms.internal.ads;

import android.graphics.Color;
import android.text.SpannableStringBuilder;
import android.text.SpannedString;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import androidx.annotation.Nullable;
import java.nio.charset.Charset;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
public final class zzanl {
    public static final Pattern zza = null;
    private static final Pattern zzb = null;
    private static final Map zzc = null;
    private static final Map zzd = null;

    static {
        zza = Pattern.compile("^(\\S+)\\s+-->\\s+(\\S+)(.*)?$");
        zzb = Pattern.compile("(\\S+?):(\\S+)");
        HashMap r0 = new HashMap();
        r0.put("white", Integer.valueOf(Color.rgb(255, 255, 255)));
        r0.put("lime", Integer.valueOf(Color.rgb(0, 255, 0)));
        r0.put("cyan", Integer.valueOf(Color.rgb(0, 255, 255)));
        r0.put("red", Integer.valueOf(Color.rgb(255, 0, 0)));
        r0.put("yellow", Integer.valueOf(Color.rgb(255, 255, 0)));
        r0.put("magenta", Integer.valueOf(Color.rgb(255, 0, 255)));
        r0.put("blue", Integer.valueOf(Color.rgb(0, 0, 255)));
        r0.put("black", Integer.valueOf(Color.rgb(0, 0, 0)));
        zzc = Collections.unmodifiableMap(r0);
        HashMap r1 = new HashMap();
        r1.put("bg_white", Integer.valueOf(Color.rgb(255, 255, 255)));
        r1.put("bg_lime", Integer.valueOf(Color.rgb(0, 255, 0)));
        r1.put("bg_cyan", Integer.valueOf(Color.rgb(0, 255, 255)));
        r1.put("bg_red", Integer.valueOf(Color.rgb(255, 0, 0)));
        r1.put("bg_yellow", Integer.valueOf(Color.rgb(255, 255, 0)));
        r1.put("bg_magenta", Integer.valueOf(Color.rgb(255, 0, 255)));
        r1.put("bg_blue", Integer.valueOf(Color.rgb(0, 0, 255)));
        r1.put("bg_black", Integer.valueOf(Color.rgb(0, 0, 0)));
        zzd = Collections.unmodifiableMap(r1);
    }

    static SpannedString zza(@Nullable String r17, String r18, List r19) {
        SpannableStringBuilder r3 = new SpannableStringBuilder();
        ArrayDeque r4 = new ArrayDeque();
        ArrayList r5 = new ArrayList();
        char r6 = 0;
        int r7 = 0;
    L4:
        if (r7 >= r18.length()) goto L6;
        int r8 = r7 + 1;
        char r9 = r18.charAt(r7);
        if (r9 == '&') goto L92;
        if (r9 == '<') goto L15;
    L13:
        r3.append(r9);
    L134:
        r7 = r8;
    L135:
        r6 = 0;
        goto L4
    L15:
        if (r8 >= r18.length()) goto L134;
        char r10 = r18.charAt(r8);
        int r11 = r18.indexOf(62, r8);
        if (r11 != (-1)) goto L20;
        r8 = r18.length();
    L21:
        int r12 = r8 - 2;
        if (r18.charAt(r12) != '/') goto L24;
        boolean r13 = true;
    L25:
        if (r10 != '/') goto L27;
        int r16 = 2;
    L28:
        int r14 = r7 + r16;
        if (r13 == true) goto L32;
        r12 = r8 - 1;
    L32:
        String r15 = r18.substring(r14, r12);
        if (r15.trim().isEmpty() == true) goto L134;
        String r110 = r15.trim();
        zzeq.zzd(!r110.isEmpty());
        int r111 = zzgd.zza;
        String r112 = r110.split("[ \\.]", 2)[r6];
        int r113 = r112.hashCode();
        if (r113 == 98) goto L74;
        if (r113 == 99) goto L71;
        if (r113 == 105) goto L68;
        if (r113 == 3650) goto L65;
        if (r113 == 3314158) goto L62;
        if (r113 == 3511770) goto L59;
        if (r113 == 117) goto L56;
        if (r113 == 118) goto L53;
    L76:
        byte r114 = -1;
    L77:
        switch(r114) {
            case 0: goto L79;
            case 1: goto L79;
            case 2: goto L79;
            case 3: goto L79;
            case 4: goto L79;
            case 5: goto L79;
            case 6: goto L79;
            case 7: goto L79;
            default: goto L134;
        };
    L79:
        if (r10 == '/') goto L81;
        if (r13 == true) goto L134;
        r4.push(zzani.zza(r15, r3.length()));
    L81:
        if (r4.isEmpty() == true) goto L134;
        zzani r20 = (zzani) r4.pop();
        zzg(r17, r20, r5, r3, r19);
        if (r4.isEmpty() == true) goto L86;
        r5.add(new zzanh(r20, r3.length(), null));
    L88:
        if (r20.zza.equals(r112) == false) goto L81;
    L86:
        r5.clear();
        goto L88
    L53:
        if (r112.equals("v") == false) goto L76;
        r114 = 7;
        goto L77
    L56:
        if (r112.equals("u") == false) goto L76;
        r114 = 6;
        goto L77
    L59:
        if (r112.equals("ruby") == false) goto L76;
        r114 = 4;
        goto L77
    L62:
        if (r112.equals("lang") == false) goto L76;
        r114 = 3;
        goto L77
    L65:
        if (r112.equals("rt") == false) goto L76;
        r114 = 5;
        goto L77
    L68:
        if (r112.equals("i") == false) goto L76;
        r114 = 2;
        goto L77
    L71:
        if (r112.equals("c") == false) goto L76;
        r114 = 1;
        goto L77
    L74:
        if (r112.equals("b") == false) goto L76;
        r114 = 0;
        goto L77
    L27:
        r16 = 1;
        goto L28
    L24:
        r13 = false;
        goto L25
    L20:
        r8 = r11 + 1;
        goto L21
    L92:
        int r21 = r18.indexOf(59, r8);
        int r115 = r18.indexOf(32, r8);
        if (r21 != (-1)) goto L95;
        r21 = r115;
    L97:
        if (r21 == (-1)) goto L13;
        String r22 = r18.substring(r8, r21);
        int r23 = r22.hashCode();
        if (r23 == 3309) goto L117;
        if (r23 == 3464) goto L114;
        if (r23 == 96708) goto L111;
        if (r23 == 3374865) goto L108;
    L119:
        byte r116 = -1;
    L120:
        if (r116 != 0) goto L122;
        r3.append('<');
    L131:
        if (r21 != r115) goto L133;
        r3.append(" ");
    L133:
        r7 = r21 + 1;
        goto L135
    L122:
        if (r116 == 1) goto L129;
        if (r116 != 2) goto L125;
        r3.append(' ');
        goto L131
    L125:
        if (r116 == 3) goto L127;
        zzfk.zzf("WebvttCueParser", "ignoring unsupported entity: '&" + r22 + ";'");
        goto L131
    L127:
        r3.append('&');
        goto L131
    L129:
        r3.append('>');
        goto L131
    L108:
        if (r22.equals("nbsp") == false) goto L119;
        r116 = 2;
        goto L120
    L111:
        if (r22.equals("amp") == false) goto L119;
        r116 = 3;
        goto L120
    L114:
        if (r22.equals("lt") == false) goto L119;
        r116 = 0;
        goto L120
    L117:
        if (r22.equals("gt") == false) goto L119;
        r116 = 1;
        goto L120
    L95:
        if (r115 == (-1)) goto L97;
        r21 = Math.min(r21, r115);
    L6:
        if (r4.isEmpty() == true) goto L8;
        zzg(r17, (zzani) r4.pop(), r5, r3, r19);
        goto L6
    L8:
        zzg(r17, zzani.zzb(), Collections.emptyList(), r3, r19);
        return SpannedString.valueOf(r3);
    }

    static zzeg zzb(String r1) {
        zzank r0 = new zzank();
        zzh(r1, r0);
        return r0.zza();
    }

    @Nullable
    public static zzane zzc(zzfu r6, List r7) {
        Charset r0 = zzfxs.zzc;
        String r1 = r6.zzy(r0);
        if (r1 == null) goto L13;
        Pattern r3 = zza;
        Matcher r4 = r3.matcher(r1);
        if (r4.matches() == true) goto L15;
        String r2 = r6.zzy(r0);
        if (r2 == null) goto L13;
        Matcher r5 = r3.matcher(r2);
        if (r5.matches() == false) goto L13;
        return zze(r1.trim(), r5, r6, r7);
    L15:
        return zze(null, r4, r6, r7);
    L13:
        return null;
    }

    private static int zzd(List r2, @Nullable String r3, zzani r4) {
        List r5 = zzf(r2, r3, r4);
        int r6 = 0;
    L4:
        if (r6 >= r5.size()) goto L10;
        zzand r7 = ((zzanj) r5.get(r6)).zzb;
        if (r7.zze() != (-1)) goto L8;
        r6 = r6 + 1;
        goto L4
    L8:
        return r7.zze();
    L10:
        return -1;
    }

    @Nullable
    private static zzane zze(@Nullable String r7, Matcher r8, zzfu r9, List r10) {
        zzank r0 = new zzank();
        String r1 = r8.group(1);     // Catch: NumberFormatException -> L17
        r1.getClass();
        r0.zza = zzann.zzb(r1);     // Catch: NumberFormatException -> L17
        String r2 = r8.group(2);     // Catch: NumberFormatException -> L17
        r2.getClass();
        r0.zzb = zzann.zzb(r2);     // Catch: NumberFormatException -> L17
        String r11 = r8.group(3);
        r11.getClass();
        zzh(r11, r0);
        StringBuilder r12 = new StringBuilder();
    L9:
        String r3 = r9.zzy(zzfxs.zzc);
        if (TextUtils.isEmpty(r3) == true) goto L15;
        if (r12.length() <= 0) goto L14;
        r12.append("\n");
    L14:
        r12.append(r3.trim());
        goto L9
    L15:
        r0.zzc = zza(r7, r12.toString(), r10);
        return new zzane(r0.zza().zzp(), r0.zza, r0.zzb);
    L17:
        zzfk.zzf("WebvttCueParser", "Skipping cue with bad header: ".concat(String.valueOf(r8.group())));
        return null;
    }

    private static List zzf(List r6, @Nullable String r7, zzani r8) {
        ArrayList r0 = new ArrayList();
        int r1 = 0;
    L4:
        if (r1 >= r6.size()) goto L9;
        zzand r2 = (zzand) r6.get(r1);
        int r3 = r2.zzf(r7, r8.zza, r8.zzd, r8.zzc);
        if (r3 <= 0) goto L8;
        r0.add(new zzanj(r3, r2));
    L8:
        r1 = r1 + 1;
        goto L4
    L9:
        Collections.sort(r0);
        return r0;
    }

    private static void zzg(@Nullable String r18, zzani r19, List r20, SpannableStringBuilder r21, List r22) {
        int r4 = r19.zzb;
        int r5 = r21.length();
        String r6 = r19.zza;
        int r7 = r6.hashCode();
        int r11 = -1;
        if (r7 == 0) goto L41;
        if (r7 == 105) goto L38;
        if (r7 == 3314158) goto L35;
        if (r7 == 3511770) goto L32;
        if (r7 == 98) goto L29;
        if (r7 == 99) goto L26;
        if (r7 == 117) goto L23;
        if (r7 == 118) goto L20;
    L43:
        byte r8 = -1;
    L45:
        switch(r8) {
            case 0: goto L72;
            case 1: goto L71;
            case 2: goto L58;
            case 3: goto L57;
            case 4: goto L47;
            case 5: goto L74;
            case 6: goto L74;
            case 7: goto L74;
            default: goto L109;
        };
    L47:
        Iterator r9 = r19.zzd.iterator();
    L49:
        if (r9.hasNext() == false) goto L74;
        String r13 = (String) r9.next();
        Map r14 = zzc;
        if (r14.containsKey(r13) == true) goto L52;
        Map r15 = zzd;
        if (r15.containsKey(r13) == false) goto L49;
        Object r16 = new BackgroundColorSpan(((Integer) r15.get(r13)).intValue());
    L53:
        r21.setSpan(r16, r4, r5, 33);
        goto L49
    L52:
        r16 = new ForegroundColorSpan(((Integer) r14.get(r13)).intValue());
        goto L53
    L57:
        Object r10 = new UnderlineSpan();
    L73:
        r21.setSpan(r10, r4, r5, 33);
        goto L74
    L58:
        int r12 = zzd(r22, r18, r19);
        ArrayList r17 = new ArrayList(r20.size());
        r17.addAll(r20);
        Collections.sort(r17, zzanh.zzd());
        int r110 = r19.zzb;
        int r111 = 0;
        int r112 = 0;
    L60:
        if (r111 >= r17.size()) goto L74;
        if ("rt".equals(zzanh.zzc((zzanh) r17.get(r111)).zza) == false) goto L70;
        zzanh r23 = (zzanh) r17.get(r111);
        int r113 = zzd(r22, r18, zzanh.zzc(r23));
        if (r113 != r11) goto L69;
        if (r12 == r11) goto L68;
        r113 = r12;
        goto L69
    L68:
        r113 = 1;
    L69:
        int r114 = zzanh.zzc(r23).zzb - r112;
        int r24 = zzanh.zza(r23) - r112;
        CharSequence r115 = r21.subSequence(r114, r24);
        r21.delete(r114, r24);
        r21.setSpan(new zzen(r115.toString(), r113), r110, r114, 33);
        r112 = r112 + r115.length();
        r110 = r114;
    L70:
        r111 = r111 + 1;
        r11 = -1;
        goto L60
    L71:
        r10 = new StyleSpan(2);
        goto L73
    L72:
        r10 = new StyleSpan(1);
    L74:
        List r0 = zzf(r22, r18, r19);
        int r116 = 0;
    L76:
        if (r116 >= r0.size()) goto L123;
        zzand r1 = ((zzanj) r0.get(r116)).zzb;
        if (r1 != null) goto L81;
    L108:
        r116 = r116 + 1;
        goto L76
    L81:
        if (r1.zzg() == (-1)) goto L84;
        zzeo.zza(r21, new StyleSpan(r1.zzg()), r4, r5, 33);
    L84:
        if (r1.zzz() == false) goto L87;
        r21.setSpan(new UnderlineSpan(), r4, r5, 33);
    L87:
        if (r1.zzy() == false) goto L90;
        zzeo.zza(r21, new ForegroundColorSpan(r1.zzc()), r4, r5, 33);
    L90:
        if (r1.zzx() == false) goto L93;
        zzeo.zza(r21, new BackgroundColorSpan(r1.zzb()), r4, r5, 33);
    L93:
        if (r1.zzr() == null) goto L95;
        zzeo.zza(r21, new TypefaceSpan(r1.zzr()), r4, r5, 33);
    L95:
        int r3 = r1.zzd();
        if (r3 != 1) goto L98;
        zzeo.zza(r21, new AbsoluteSizeSpan((int) r1.zza(), true), r4, r5, 33);
    L106:
        if (r1.zzw() == false) goto L108;
        r21.setSpan(new zzem(), r4, r5, 33);
        goto L108
    L98:
        if (r3 == 2) goto L102;
        if (r3 != 3) goto L106;
        RelativeSizeSpan r25 = new RelativeSizeSpan(r1.zza() / 100.0f);
    L103:
        zzeo.zza(r21, r25, r4, r5, 33);
        goto L106
    L102:
        r25 = new RelativeSizeSpan(r1.zza());
        goto L103
    L123:
        return;
    L109:
        return;
    L20:
        if (r6.equals("v") == false) goto L43;
        r8 = 6;
        goto L45
    L23:
        if (r6.equals("u") == false) goto L43;
        r8 = 3;
        goto L45
    L26:
        if (r6.equals("c") == false) goto L43;
        r8 = 4;
        goto L45
    L29:
        if (r6.equals("b") == false) goto L43;
        r8 = 0;
        goto L45
    L32:
        if (r6.equals("ruby") == false) goto L43;
        r8 = 2;
        goto L45
    L35:
        if (r6.equals("lang") == false) goto L43;
        r8 = 5;
        goto L45
    L38:
        if (r6.equals("i") == false) goto L43;
        r8 = 1;
        goto L45
    L41:
        if (r6.equals("") == false) goto L43;
        r8 = 7;
        goto L45
    }

    private static void zzh(String r16, zzank r17) {
        Matcher r2 = zzb.matcher(r16);
    L4:
        if (r2.find() == false) goto L139;
        int r3 = 1;
        String r4 = r2.group(1);
        r4.getClass();
        int r5 = 2;
        String r6 = r2.group(2);
        r6.getClass();
        byte r15 = -1;
        if ("line".equals(r4) == false) goto L10;
        int r7 = r6.indexOf(44);     // Catch: NumberFormatException -> L138
        if (r7 == (-1)) goto L133;
        String r8 = r6.substring(r7 + 1);     // Catch: NumberFormatException -> L138
        switch(r8.hashCode()) {
            case -1364013995: goto L121;
            case -1074341483: goto L118;
            case 100571: goto L115;
            case 109757538: goto L112;
            default: goto L123;
        };
    L123:
        if (r15 == 0) goto L130;
        if (r15 == 1) goto L129;
        if (r15 == 2) goto L129;
        if (r15 == 3) goto L131;
        zzfk.zzf("WebvttCueParser", "Invalid anchor value: ".concat(r8));     // Catch: NumberFormatException -> L138
        r5 = Integer.MIN_VALUE;
    L131:
        r17.zzg = r5;     // Catch: NumberFormatException -> L138
        r6 = r6.substring(0, r7);     // Catch: NumberFormatException -> L138
    L129:
        r5 = 1;
        goto L131
    L130:
        r5 = 0;
        goto L131
    L112:
        if (r8.equals("start") == false) goto L123;
        r15 = 0;
        goto L123
    L115:
        if (r8.equals("end") == false) goto L123;
        r15 = 3;
        goto L123
    L118:
        if (r8.equals("middle") == false) goto L123;
        r15 = 2;
        goto L123
    L121:
        if (r8.equals("center") == false) goto L123;
        r15 = 1;
    L133:
        if (r6.endsWith("%") == false) goto L136;
        r17.zze = zzann.zza(r6);     // Catch: NumberFormatException -> L138
        r3 = 0;
    L135:
        r17.zzf = r3;     // Catch: NumberFormatException -> L138
        goto L4
    L136:
        r17.zze = Integer.parseInt(r6);     // Catch: NumberFormatException -> L138
        goto L135
    L10:
        if ("align".equals(r4) == false) goto L12;
        switch(r6.hashCode()) {
            case -1364013995: goto L91;
            case -1074341483: goto L88;
            case 100571: goto L85;
            case 3317767: goto L82;
            case 108511772: goto L79;
            case 109757538: goto L76;
            default: goto L93;
        };
    L93:
        if (r15 == 0) goto L105;
        if (r15 == 1) goto L104;
        if (r15 != 2) goto L97;
    L103:
        r3 = 2;
        goto L105
    L97:
        if (r15 == 3) goto L103;
        if (r15 == 4) goto L102;
        r3 = 5;
        if (r15 == 5) goto L105;
        zzfk.zzf("WebvttCueParser", "Invalid alignment value: ".concat(r6));     // Catch: NumberFormatException -> L138
        goto L103
    L102:
        r3 = 3;
        goto L105
    L104:
        r3 = 4;
    L105:
        r17.zzd = r3;     // Catch: NumberFormatException -> L138
        goto L4
    L76:
        if (r6.equals("start") == false) goto L93;
        r15 = 0;
        goto L93
    L79:
        if (r6.equals("right") == false) goto L93;
        r15 = 5;
        goto L93
    L82:
        if (r6.equals("left") == false) goto L93;
        r15 = 1;
        goto L93
    L85:
        if (r6.equals("end") == false) goto L93;
        r15 = 4;
        goto L93
    L88:
        if (r6.equals("middle") == false) goto L93;
        r15 = 3;
        goto L93
    L91:
        if (r6.equals("center") == false) goto L93;
        r15 = 2;
        goto L93
    L12:
        if ("position".equals(r4) == false) goto L14;
        int r9 = r6.indexOf(44);     // Catch: NumberFormatException -> L138
        if (r9 == (-1)) goto L71;
        String r10 = r6.substring(r9 + 1);     // Catch: NumberFormatException -> L138
        switch(r10.hashCode()) {
            case -1842484672: goto L57;
            case -1364013995: goto L54;
            case -1276788989: goto L51;
            case -1074341483: goto L48;
            case 100571: goto L45;
            case 109757538: goto L42;
            default: goto L59;
        };
    L59:
        if (r15 == 0) goto L69;
        if (r15 == 1) goto L69;
        if (r15 != 2) goto L63;
    L70:
        r17.zzi = r3;     // Catch: NumberFormatException -> L138
        r6 = r6.substring(0, r9);     // Catch: NumberFormatException -> L138
        goto L71
    L63:
        if (r15 == 3) goto L70;
        if (r15 != 4) goto L66;
    L68:
        r3 = 2;
        goto L70
    L66:
        if (r15 == 5) goto L68;
        zzfk.zzf("WebvttCueParser", "Invalid anchor value: ".concat(r10));     // Catch: NumberFormatException -> L138
        r3 = Integer.MIN_VALUE;
    L69:
        r3 = 0;
        goto L70
    L42:
        if (r10.equals("start") == false) goto L59;
        r15 = 1;
        goto L59
    L45:
        if (r10.equals("end") == false) goto L59;
        r15 = 5;
        goto L59
    L48:
        if (r10.equals("middle") == false) goto L59;
        r15 = 3;
        goto L59
    L51:
        if (r10.equals("line-right") == false) goto L59;
        r15 = 4;
        goto L59
    L54:
        if (r10.equals("center") == false) goto L59;
        r15 = 2;
        goto L59
    L57:
        if (r10.equals("line-left") == false) goto L59;
        r15 = 0;
    L71:
        r17.zzh = zzann.zza(r6);     // Catch: NumberFormatException -> L138
        goto L4
    L14:
        if ("size".equals(r4) == true) goto L15;
        if ("vertical".equals(r4) == false) goto L18;
        int r11 = r6.hashCode();     // Catch: NumberFormatException -> L138
        if (r11 == 3462) goto L29;
        if (r11 == 3642) goto L26;
    L31:
        if (r15 == 0) goto L35;
        if (r15 == 1) goto L34;
        zzfk.zzf("WebvttCueParser", "Invalid 'vertical' value: ".concat(r6));     // Catch: NumberFormatException -> L138
        r3 = Integer.MIN_VALUE;
        goto L35
    L34:
        r3 = 2;
    L35:
        r17.zzk = r3;     // Catch: NumberFormatException -> L138
        goto L4
    L26:
        if (r6.equals("rl") == false) goto L31;
        r15 = 0;
        goto L31
    L29:
        if (r6.equals("lr") == false) goto L31;
        r15 = 1;
        goto L31
    L18:
        zzfk.zzf("WebvttCueParser", "Unknown cue setting " + r4 + ":" + r6);     // Catch: NumberFormatException -> L138
        goto L4
    L15:
        r17.zzj = zzann.zza(r6);     // Catch: NumberFormatException -> L138
    L138:
        zzfk.zzf("WebvttCueParser", "Skipping bad cue setting: ".concat(String.valueOf(r2.group())));
        goto L4
    }
}
