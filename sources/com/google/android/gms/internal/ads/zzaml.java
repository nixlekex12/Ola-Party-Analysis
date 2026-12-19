package com.google.android.gms.internal.ads;

import android.graphics.PointF;
import android.text.Layout;
import android.text.SpannableString;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import androidx.annotation.Nullable;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
public final class zzaml implements zzalv {
    private static final Pattern zza = null;
    private final boolean zzb;

    @Nullable
    private final zzamk zzc;
    private final zzfu zzd;
    private Map zze;
    private float zzf;
    private float zzg;

    static {
        zza = Pattern.compile("(?:(\\d+):)?(\\d+):(\\d+)[:.](\\d+)");
    }

    public zzaml() {
        this(null);
    }

    public zzaml(@Nullable List r4) {
        this.zzf = -3.4028235E38f;
        this.zzg = -3.4028235E38f;
        this.zzd = new zzfu();
        if (r4 != null) goto L5;
    L8:
        this.zzb = false;
        this.zzc = null;
        return;
    L5:
        if (r4.isEmpty() == true) goto L8;
        this.zzb = true;
        String r0 = zzgd.zzA((byte[]) r4.get(0));
        zzeq.zzd(r0.startsWith("Format:"));
        zzamk r1 = zzamk.zza(r0);
        r1.getClass();
        this.zzc = r1;
        zze(new zzfu((byte[]) r4.get(1)), zzfxs.zzc);
    }

    private static float zzb(int r1) {
        if (r1 != 0) goto L4;
        return 0.05f;
    L4:
        if (r1 != 1) goto L6;
        return 0.5f;
    L6:
        if (r1 == 2) goto L9;
        return -3.4028235E38f;
    L9:
        return 0.95f;
    }

    private static int zzc(long r4, List r6, List r7) {
        int r0 = r6.size();
    L3:
        r0 = r0 - 1;
        if (r0 < 0) goto L11;
        if (((Long) r6.get(r0)).longValue() == r4) goto L7;
        if (((Long) r6.get(r0)).longValue() >= r4) goto L3;
        int r1 = r0 + 1;
    L12:
        r6.add(r1, Long.valueOf(r4));
        if (r1 != 0) goto L15;
        ArrayList r5 = new ArrayList();
    L16:
        r7.add(r1, r5);
        return r1;
    L15:
        r5 = new ArrayList((Collection) r7.get(r1 - 1));
        goto L16
    L7:
        return r0;
    L11:
        r1 = 0;
        goto L12
    }

    private static long zzd(String r10) {
        Matcher r11 = zza.matcher(r10.trim());
        if (r11.matches() == true) goto L6;
        return -9223372036854775807L;
    L6:
        String r0 = r11.group(1);
        int r1 = zzgd.zza;
        long r2 = Long.parseLong(r0) * 3600000000L;
        long r3 = Long.parseLong(r11.group(2)) * 60000000;
        long r4 = Long.parseLong(r11.group(3)) * 1000000;
        long r5 = (r2 + r3) + r4;
        return r5 + (Long.parseLong(r11.group(4)) * 10000);
    }

    private final void zze(zzfu r7, Charset r8) {
    L2:
        String r0 = r7.zzy(r8);
        if (r0 == null) goto L56;
        if ("[Script Info]".equalsIgnoreCase(r0) == true) goto L6;
        if ("[V4+ Styles]".equalsIgnoreCase(r0) == true) goto L33;
        if ("[V4 Styles]".equalsIgnoreCase(r0) == true) goto L53;
        if ("[Events]".equalsIgnoreCase(r0) == false) goto L2;
        return;
    L53:
        zzfk.zze("SsaParser", "[V4 Styles] are not supported");
        goto L2
    L33:
        LinkedHashMap r1 = new LinkedHashMap();
        zzamm r2 = null;
    L34:
        String r4 = r7.zzy(r8);
        if (r4 == null) goto L50;
        if (r7.zzb() == 0) goto L41;
        if (r7.zza(r8) == '[') goto L50;
    L41:
        if (r4.startsWith("Format:") == true) goto L42;
        if (r4.startsWith("Style:") == false) goto L34;
        if (r2 == null) goto L46;
        zzamo r5 = zzamo.zzb(r4, r2);
        if (r5 == null) goto L34;
        r1.put(r5.zza, r5);
        goto L34
    L46:
        zzfk.zzf("SsaParser", "Skipping 'Style:' line before 'Format:' line: ".concat(r4));
        goto L34
    L42:
        r2 = zzamm.zza(r4);
    L50:
        this.zze = r1;
    L6:
        String r3 = r7.zzy(r8);
        if (r3 == null) goto L2;
        if (r7.zzb() != 0) goto L11;
    L12:
        String[] r6 = r3.split(":");
        if (r6.length != 2) goto L6;
        byte r9 = 0;
        String r10 = zzfxm.zza(r6[0].trim());
        switch(r10.hashCode()) {
            case 1879649548: goto L21;
            case 1879649549: goto L18;
            default: goto L23;
        };
    L23:
        r9 = -1;
    L24:
        if (r9 != 0) goto L25;
        this.zzf = Float.parseFloat(r6[1].trim());     // Catch: NumberFormatException -> L28
        goto L6
    L25:
        if (r9 != 1) goto L6;
        this.zzg = Float.parseFloat(r6[1].trim());     // Catch: NumberFormatException -> L28
        goto L6
    L18:
        if (r10.equals("playresy") == false) goto L23;
        r9 = 1;
        goto L24
    L21:
        if (r10.equals("playresx") == false) goto L23;
    L11:
        if (r7.zza(r8) == '[') goto L2;
    }

    @Override // com.google.android.gms.internal.ads.zzalv
    public final void zza(byte[] r24, int r25, int r26, zzalu r27, zzev r28) {
        zzaml r0 = this;
        ArrayList r2 = new ArrayList();
        ArrayList r3 = new ArrayList();
        r0.zzd.zzI(r24, r25 + r26);
        r0.zzd.zzK(r25);
        Charset r1 = r0.zzd.zzB();
        if (r1 != null) goto L6;
        r1 = zzfxs.zzc;
    L6:
        if (r0.zzb == true) goto L8;
        r0.zze(r0.zzd, r1);
    L8:
        zzfu r4 = r0.zzd;
        if (r0.zzb == false) goto L11;
        zzamk r5 = r0.zzc;
    L12:
        String r7 = r4.zzy(r1);
        if (r7 == null) goto L112;
        if (r7.startsWith("Format:") == true) goto L16;
        if (r7.startsWith("Dialogue:") == true) goto L20;
    L110:
        zzfu r19 = r4;
        r5 = r5;
    L111:
        r0 = this;
        r1 = r1;
        r4 = r19;
        r5 = r5;
        goto L12
    L20:
        if (r5 != null) goto L24;
        String r8 = "Skipping dialogue line before complete format: ";
    L22:
        String r9 = r8.concat(r7);
    L23:
        zzfk.zzf("SsaParser", r9);
        goto L110
    L24:
        zzeq.zzd(r7.startsWith("Dialogue:"));
        String[] r11 = r7.substring(9).split(",", r5.zze);
        if (r11.length == r5.zze) goto L27;
        r8 = "Skipping dialogue line with fewer columns than format: ";
        goto L22
    L27:
        long r13 = zzd(r11[r5.zza]);
        if (r13 != (-9223372036854775807L)) goto L30;
        r9 = "Skipping invalid timing: ".concat(r7);
        goto L23
    L30:
        long r10 = zzd(r11[r5.zzb]);
        if (r10 != (-9223372036854775807L)) goto L33;
        zzfk.zzf("SsaParser", "Skipping invalid timing: ".concat(r7));
        goto L110
    L33:
        Map r6 = r0.zze;
        if (r6 == null) goto L38;
        int r12 = r5.zzc;
        if (r12 == (-1)) goto L38;
        zzamo r14 = (zzamo) r6.get(r11[r12].trim());
    L39:
        String r15 = r11[r5.zzd];
        zzamn r16 = zzamn.zza(r15);
        String r17 = zzamn.zzb(r15).replace("\\N", "\n").replace("\\n", "\n").replace("\\h", " ");
        float r18 = r0.zzf;
        float r110 = r0.zzg;
        SpannableString r20 = new SpannableString(r17);
        zzeg r21 = new zzeg();
        r21.zzl(r20);
        if (r14 == null) goto L72;
        Integer r22 = r14.zzc;
        r19 = r4;
        if (r22 == null) goto L46;
        r20.setSpan(new ForegroundColorSpan(r22.intValue()), 0, r20.length(), 33);
    L46:
        if (r14.zzj != 3) goto L50;
        Integer r23 = r14.zzd;
        if (r23 == null) goto L50;
        r20.setSpan(new BackgroundColorSpan(r23.intValue()), 0, r20.length(), 33);
    L50:
        float r29 = r14.zze;
        if (r29 == (-3.4028235E38f)) goto L56;
        if (r110 == (-3.4028235E38f)) goto L56;
        r21.zzn(r29 / r110, 1);
    L56:
        if (r14.zzf == true) goto L58;
        int r30 = 33;
        int r31 = 0;
        if (r14.zzg == false) goto L67;
        r20.setSpan(new StyleSpan(2), 0, r20.length(), 33);
    L67:
        if (r14.zzh == false) goto L70;
        r20.setSpan(new UnderlineSpan(), r31, r20.length(), r30);
    L70:
        if (r14.zzi == false) goto L73;
        r20.setSpan(new StrikethroughSpan(), r31, r20.length(), r30);
    L73:
        int r32 = r16.zza;
        if (r32 != (-1)) goto L80;
        if (r14 == null) goto L78;
        r32 = r14.zzb;
        goto L80
    L78:
        r32 = -1;
    L80:
        switch(r32) {
            case -1: goto L85;
            case 0: goto L81;
            case 1: goto L84;
            case 2: goto L83;
            case 3: goto L82;
            case 4: goto L84;
            case 5: goto L83;
            case 6: goto L82;
            case 7: goto L84;
            case 8: goto L83;
            case 9: goto L82;
            default: goto L81;
        };
    L81:
        zzfk.zzf("SsaParser", "Unknown alignment: " + r32);
        goto L85
    L82:
        Layout.Alignment r33 = Layout.Alignment.ALIGN_OPPOSITE;
    L86:
        r21.zzm(r33);
        int r34 = Integer.MIN_VALUE;
        switch(r32) {
            case -1: goto L92;
            case 0: goto L88;
            case 1: goto L91;
            case 2: goto L90;
            case 3: goto L89;
            case 4: goto L91;
            case 5: goto L90;
            case 6: goto L89;
            case 7: goto L91;
            case 8: goto L90;
            case 9: goto L89;
            default: goto L88;
        };
    L88:
        zzfk.zzf("SsaParser", "Unknown alignment: " + r32);
        goto L92
    L89:
        int r35 = 2;
    L93:
        r21.zzi(r35);
        switch(r32) {
            case -1: goto L99;
            case 0: goto L95;
            case 1: goto L98;
            case 2: goto L98;
            case 3: goto L98;
            case 4: goto L97;
            case 5: goto L97;
            case 6: goto L97;
            case 7: goto L96;
            case 8: goto L96;
            case 9: goto L96;
            default: goto L95;
        };
    L95:
        zzfk.zzf("SsaParser", "Unknown alignment: " + r32);
        goto L99
    L96:
        r34 = 0;
        goto L99
    L97:
        r34 = 1;
        goto L99
    L98:
        r34 = 2;
    L99:
        r21.zzf(r34);
        PointF r36 = r16.zzb;
        if (r36 != null) goto L102;
    L106:
        int r37 = 0;
        r21.zzh(zzb(r21.zzb()));
        float r38 = zzb(r21.zza());
    L107:
        r21.zze(r38, r37);
        zzei r39 = r21.zzp();
        int r40 = zzc(r13, r3, r2);
        int r41 = zzc(r10, r3, r2);
    L108:
        if (r40 >= r41) goto L111;
        ((List) r2.get(r40)).add(r39);
        r40 = r40 + 1;
        goto L108
    L102:
        if (r110 == (-3.4028235E38f)) goto L106;
        if (r18 == (-3.4028235E38f)) goto L106;
        r21.zzh(r36.x / r18);
        r38 = r16.zzb.y / r110;
        r37 = 0;
        goto L107
    L90:
        r35 = 1;
        goto L93
    L91:
        r35 = 0;
    L92:
        r35 = Integer.MIN_VALUE;
        goto L93
    L83:
        r33 = Layout.Alignment.ALIGN_CENTER;
        goto L86
    L84:
        r33 = Layout.Alignment.ALIGN_NORMAL;
    L85:
        r33 = null;
        goto L86
    L58:
        if (r14.zzg == false) goto L60;
        StyleSpan r42 = new StyleSpan(3);
        int r43 = r20.length();
        r30 = 33;
        r31 = 0;
    L61:
        r20.setSpan(r42, r31, r43, r30);
        goto L67
    L60:
        r30 = 33;
        r31 = 0;
        r42 = new StyleSpan(1);
        r43 = r20.length();
        goto L61
    L72:
        r19 = r4;
        r5 = r5;
        r10 = r10;
    L38:
        r14 = null;
        goto L39
    L16:
        r5 = zzamk.zza(r7);
        goto L12
    L112:
        int r44 = 0;
    L114:
        if (r44 >= r2.size()) goto L126;
        List r111 = (List) r2.get(r44);
        if (r111.isEmpty() == false) goto L121;
        if (r44 == 0) goto L119;
        int r45 = 1;
    L123:
        r44 = r44 + r45;
        goto L114
    L119:
        r44 = 0;
    L121:
        if (r44 == (r2.size() - 1)) goto L125;
        r28.zza(new zzaln(r111, ((Long) r3.get(r44)).longValue(), ((Long) r3.get(r44 + 1)).longValue() - ((Long) r3.get(r44)).longValue()));
        r45 = 1;
        goto L123
    L125:
        throw new IllegalStateException();
    L126:
        return;
    L11:
        r5 = null;
        goto L12
    }
}
