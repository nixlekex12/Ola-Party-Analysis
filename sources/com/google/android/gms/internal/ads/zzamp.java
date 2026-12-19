package com.google.android.gms.internal.ads;

import android.text.Html;
import android.text.Spanned;
import android.text.TextUtils;
import androidx.annotation.VisibleForTesting;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
public final class zzamp implements zzalv {
    private static final Pattern zza = null;
    private static final Pattern zzb = null;
    private final StringBuilder zzc;
    private final ArrayList zzd;
    private final zzfu zze;

    static {
        zza = Pattern.compile("\\s*((?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d+))?)\\s*-->\\s*((?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d+))?)\\s*");
        zzb = Pattern.compile("\\{\\\\.*?\\}");
    }

    public zzamp() {
        this.zzc = new StringBuilder();
        this.zzd = new ArrayList();
        this.zze = new zzfu();
    }

    @VisibleForTesting
    public static float zzb(int r1) {
        if (r1 != 0) goto L4;
        return 0.08f;
    L4:
        if (r1 != 1) goto L6;
        return 0.5f;
    L6:
        if (r1 != 2) goto L10;
        return 0.92f;
    L10:
        throw new IllegalArgumentException();
    }

    private static long zzc(Matcher r6, int r7) {
        String r0 = r6.group(r7 + 1);
        if (r0 == null) goto L5;
        long r1 = Long.parseLong(r0) * 3600000;
    L6:
        String r2 = r6.group(r7 + 2);
        r2.getClass();
        long r3 = r1 + (Long.parseLong(r2) * 60000);
        String r4 = r6.group(r7 + 3);
        r4.getClass();
        long r5 = r3 + (Long.parseLong(r4) * 1000);
        String r8 = r6.group(r7 + 4);
        if (r8 == null) goto L10;
        r5 = r5 + Long.parseLong(r8);
    L10:
        return r5 * 1000;
    L5:
        r1 = 0;
        goto L6
    }

    @Override // com.google.android.gms.internal.ads.zzalv
    public final void zza(byte[] r17, int r18, int r19, zzalu r20, zzev r21) {
        zzamp r0 = this;
        zzfu r4 = r0.zze;
        r4.zzI(r17, r18 + r19);
        r0.zze.zzK(r18);
        Charset r1 = r0.zze.zzB();
        if (r1 != null) goto L5;
        r1 = zzfxs.zzc;
    L5:
        String r3 = r0.zze.zzy(r1);
        if (r3 == null) goto L117;
        if (r3.length() == 0) goto L116;
        Integer.parseInt(r3);     // Catch: NumberFormatException -> L113
        r3 = r0.zze.zzy(r1);
        if (r3 == null) goto L12;
        Matcher r5 = zza.matcher(r3);
        if (r5.matches() == false) goto L112;
        long r7 = zzc(r5, 1);
        long r6 = zzc(r5, 6);
        r0.zzc.setLength(0);
        r0.zzd.clear();
        String r8 = r0.zze.zzy(r1);
    L18:
        if (TextUtils.isEmpty(r8) == true) goto L27;
        if (r0.zzc.length() <= 0) goto L22;
        r0.zzc.append("<br>");
    L22:
        StringBuilder r10 = r0.zzc;
        ArrayList r11 = r0.zzd;
        String r9 = r8.trim();
        StringBuilder r12 = new StringBuilder(r9);
        Matcher r13 = zzb.matcher(r9);
        int r14 = 0;
    L24:
        if (r13.find() == false) goto L26;
        String r15 = r13.group();
        r11.add(r15);
        int r16 = r13.start() - r14;
        int r110 = r15.length();
        r12.replace(r16, r16 + r110, "");
        r14 = r14 + r110;
        goto L24
    L26:
        r10.append(r12.toString());
        r8 = r0.zze.zzy(r1);
        goto L18
    L27:
        Spanned r22 = Html.fromHtml(r0.zzc.toString());
        int r23 = 0;
    L29:
        if (r23 >= r0.zzd.size()) goto L34;
        String r24 = (String) r0.zzd.get(r23);
        if (r24.matches("\\{\\\\an[1-9]\\}") == true) goto L35;
        r23 = r23 + 1;
    L35:
        zzeg r25 = new zzeg();
        r25.zzl(r22);
        if (r24 != null) goto L39;
    L111:
        zzgbc r26 = zzgbc.zzn(r25.zzp());
        r21.zza(new zzaln(r26, r7, r6 - r7));
        goto L116
    L39:
        switch(r24.hashCode()) {
            case -685620710: goto L57;
            case -685620648: goto L54;
            case -685620617: goto L51;
            case -685620555: goto L48;
            case -685620524: goto L45;
            case -685620462: goto L42;
            default: goto L59;
        };
    L59:
        byte r27 = -1;
    L60:
        if (r27 == 0) goto L72;
        int r2 = 1;
        if (r27 == 1) goto L72;
        if (r27 == 2) goto L72;
        if (r27 != 3) goto L67;
    L71:
        r2 = 2;
    L73:
        r25.zzi(r2);
        switch(r24.hashCode()) {
            case -685620710: goto L92;
            case -685620679: goto L89;
            case -685620648: goto L86;
            case -685620524: goto L83;
            case -685620493: goto L80;
            case -685620462: goto L77;
            default: goto L94;
        };
    L94:
        byte r28 = -1;
    L95:
        if (r28 != 0) goto L97;
    L108:
        int r29 = 2;
    L109:
        r25.zzf(r29);
    L110:
        r25.zzh(zzb(r25.zzb()));
        r25.zze(zzb(r25.zza()), 0);
        goto L111
    L97:
        if (r28 == 1) goto L108;
        if (r28 == 2) goto L108;
        if (r28 != 3) goto L103;
    L107:
        r29 = 0;
        goto L109
    L103:
        if (r28 == 4) goto L107;
        if (r28 == 5) goto L107;
        r25.zzf(1);
        goto L110
    L77:
        if (r24.equals("{\\an9}") == false) goto L94;
        r28 = 5;
        goto L95
    L80:
        if (r24.equals("{\\an8}") == false) goto L94;
        r28 = 4;
        goto L95
    L83:
        if (r24.equals("{\\an7}") == false) goto L94;
        r28 = 3;
        goto L95
    L86:
        if (r24.equals("{\\an3}") == false) goto L94;
        r28 = 2;
        goto L95
    L89:
        if (r24.equals("{\\an2}") == false) goto L94;
        r28 = 1;
        goto L95
    L92:
        if (r24.equals("{\\an1}") == false) goto L94;
        r28 = 0;
        goto L95
    L67:
        if (r27 == 4) goto L71;
        if (r27 == 5) goto L71;
    L72:
        r2 = 0;
        goto L73
    L42:
        if (r24.equals("{\\an9}") == false) goto L59;
        r27 = 5;
        goto L60
    L45:
        if (r24.equals("{\\an7}") == false) goto L59;
        r27 = 2;
        goto L60
    L48:
        if (r24.equals("{\\an6}") == false) goto L59;
        r27 = 4;
        goto L60
    L51:
        if (r24.equals("{\\an4}") == false) goto L59;
        r27 = 1;
        goto L60
    L54:
        if (r24.equals("{\\an3}") == false) goto L59;
        r27 = 3;
        goto L60
    L57:
        if (r24.equals("{\\an1}") == false) goto L59;
        r27 = 0;
        goto L60
    L34:
        r24 = null;
        goto L35
    L112:
        String r30 = "Skipping invalid timing: ";
    L114:
        zzfk.zzf("SubripParser", r30.concat(r3));
        goto L116
    L12:
        zzfk.zzf("SubripParser", "Unexpected end");
        return;
    L113:
        r30 = "Skipping invalid index: ";
    L116:
        r0 = this;
        goto L5
    }
}
