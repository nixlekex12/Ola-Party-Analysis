package com.google.android.gms.internal.ads;

import android.graphics.Color;
import android.text.TextUtils;
import androidx.annotation.ColorInt;
import androidx.annotation.Nullable;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
final class zzamo {
    public final String zza;
    public final int zzb;

    @Nullable
    @ColorInt
    public final Integer zzc;

    @Nullable
    @ColorInt
    public final Integer zzd;
    public final float zze;
    public final boolean zzf;
    public final boolean zzg;
    public final boolean zzh;
    public final boolean zzi;
    public final int zzj;

    private zzamo(String r1, int r2, @Nullable @ColorInt Integer r3, @Nullable @ColorInt Integer r4, float r5, boolean r6, boolean r7, boolean r8, boolean r9, int r10) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
        this.zze = r5;
        this.zzf = r6;
        this.zzg = r7;
        this.zzh = r8;
        this.zzi = r9;
        this.zzj = r10;
    }

    static /* bridge */ /* synthetic */ int zza(String r0) {
        return zzd(r0);
    }

    @Nullable
    public static zzamo zzb(String r20, zzamm r21) {
        zzeq.zzd(r20.startsWith("Style:"));
        String[] r4 = TextUtils.split(r20.substring(6), ",");
        int r0 = r4.length;
        int r5 = r21.zzk;
        if (r0 == r5) goto L67;
        zzfk.zzf("SsaStyle", String.format(Locale.US, "Skipping malformed 'Style:' line (expected %s values, found %s): '%s'", new Object[]{Integer.valueOf(r5), Integer.valueOf(r0), r20}));
        return null;
    L67:
        String r11 = r4[r21.zza].trim();     // Catch: RuntimeException -> L61
        int r1 = r21.zzb;     // Catch: RuntimeException -> L61
        if (r1 == (-1)) goto L9;
        int r13 = zzd(r4[r1].trim());     // Catch: RuntimeException -> L61
    L10:
        int r2 = r21.zzc;     // Catch: RuntimeException -> L61
        if (r2 == (-1)) goto L13;
        Integer r14 = zzc(r4[r2].trim());     // Catch: RuntimeException -> L61
    L14:
        int r3 = r21.zzd;     // Catch: RuntimeException -> L61
        if (r3 == (-1)) goto L17;
        Integer r15 = zzc(r4[r3].trim());     // Catch: RuntimeException -> L61
    L18:
        int r6 = r21.zze;     // Catch: RuntimeException -> L61
        float r16 = -3.4028235E38f;
        if (r6 == (-1)) goto L26;
        String r10 = r4[r6].trim();     // Catch: RuntimeException -> L61
        r16 = Float.parseFloat(r10);     // Catch: NumberFormatException -> L23 RuntimeException -> L61
        goto L26
    L23:
        e = move-exception;
        zzfk.zzg("SsaStyle", "Failed to parse font size: '" + r10 + "'", e);     // Catch: RuntimeException -> L61
    L26:
        int r7 = r21.zzf;     // Catch: RuntimeException -> L61
        if (r7 != (-1)) goto L29;
    L31:
        boolean r8 = false;
    L32:
        int r9 = r21.zzg;     // Catch: RuntimeException -> L61
        if (r9 != (-1)) goto L35;
    L37:
        boolean r12 = false;
    L38:
        int r17 = r21.zzh;     // Catch: RuntimeException -> L61
        if (r17 != (-1)) goto L41;
    L43:
        boolean r18 = false;
    L44:
        int r19 = r21.zzi;     // Catch: RuntimeException -> L61
        if (r19 != (-1)) goto L47;
    L49:
        boolean r110 = false;
    L50:
        int r22 = r21.zzj;     // Catch: RuntimeException -> L61
        if (r22 == (-1)) goto L58;
        String r23 = r4[r22].trim();     // Catch: RuntimeException -> L61
        int r24 = Integer.parseInt(r23.trim());     // Catch: NumberFormatException -> L64 RuntimeException -> L61
        if (r24 != 1) goto L56;
    L59:
        return new zzamo(r11, r13, r14, r15, r16, r8, r12, r18, r110, r24);
    L56:
        if (r24 == 3) goto L59;
    L57:
        zzfk.zzf("SsaStyle", "Ignoring unknown BorderStyle: ".concat(String.valueOf(r23)));     // Catch: RuntimeException -> L61
    L58:
        r24 = -1;
        goto L59
    L47:
        if (zze(r4[r19].trim()) == false) goto L49;
        r110 = true;
        goto L50
    L41:
        if (zze(r4[r17].trim()) == false) goto L43;
        r18 = true;
        goto L44
    L35:
        if (zze(r4[r9].trim()) == false) goto L37;
        r12 = true;
        goto L38
    L29:
        if (zze(r4[r7].trim()) == false) goto L31;
        r8 = true;
        goto L32
    L17:
        r15 = null;
        goto L18
    L13:
        r14 = null;
        goto L14
    L9:
        r13 = -1;
    L61:
        e = move-exception;
        zzfk.zzg("SsaStyle", "Skipping malformed 'Style:' line: '" + r20 + "'", e);
        return null;
    }

    @Nullable
    @ColorInt
    public static Integer zzc(String r10) {
    L13:
        e = move-exception;
        zzfk.zzg("SsaStyle", "Failed to parse color expression: '" + r10 + "'", e);
        return null;
    L3:
        if (r10.startsWith("&H") == false) goto L5;
        long r2 = Long.parseLong(r10.substring(2), 16);     // Catch: IllegalArgumentException -> L13
    L7:
        if (r2 > 4294967295L) goto L9;
        boolean r0 = true;
    L10:
        zzeq.zzd(r0);     // Catch: IllegalArgumentException -> L13
        int r11 = zzgea.zzb(((r2 >> 24) & 255) ^ 255);
        int r1 = zzgea.zzb((r2 >> 16) & 255);
        return Integer.valueOf(Color.argb(r11, zzgea.zzb(r2 & 255), zzgea.zzb((r2 >> 8) & 255), r1));
    L9:
        r0 = false;
        goto L10
    L5:
        r2 = Long.parseLong(r10);     // Catch: IllegalArgumentException -> L13
        goto L7
    }

    private static int zzd(String r1) {
        int r0 = Integer.parseInt(r1.trim());     // Catch: NumberFormatException -> L8
        switch(r0) {
            case 1: goto L5;
            case 2: goto L5;
            case 3: goto L5;
            case 4: goto L5;
            case 5: goto L5;
            case 6: goto L5;
            case 7: goto L5;
            case 8: goto L5;
            case 9: goto L5;
            default: goto L6;
        };
    L5:
        return r0;
    L6:
        zzfk.zzf("SsaStyle", "Ignoring unknown alignment: ".concat(String.valueOf(r1)));
        return -1;
    }

    private static boolean zze(String r4) {
        int r5 = Integer.parseInt(r4);     // Catch: NumberFormatException -> L11
        if (r5 != 1) goto L7;
    L10:
        return true;
    L7:
        if (r5 == (-1)) goto L10;
        return false;
    L11:
        e = move-exception;
        zzfk.zzg("SsaStyle", "Failed to parse boolean value: '" + r4 + "'", e);
        return false;
    }
}
