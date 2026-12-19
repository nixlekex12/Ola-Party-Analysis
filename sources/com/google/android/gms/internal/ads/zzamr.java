package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
final class zzamr {
    private static final Pattern zzd = null;
    private static final zzgbh zze = null;
    private static final zzgbh zzf = null;
    private static final zzgbh zzg = null;
    private static final zzgbh zzh = null;
    public final int zza;
    public final int zzb;
    public final int zzc;

    static {
        zzd = Pattern.compile("\\s+");
        zze = zzgbh.zzp("auto", "none");
        zzf = zzgbh.zzq("dot", "sesame", "circle");
        zzg = zzgbh.zzp("filled", "open");
        zzh = zzgbh.zzq("after", "before", "outside");
    }

    private zzamr(int r1, int r2, int r3) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
    }

    @Nullable
    public static zzamr zza(@Nullable String r8) {
        if (r8 == null) goto L71;
        String r9 = zzfxm.zza(r8.trim());
        if (r9.isEmpty() == true) goto L69;
        zzgbh r10 = zzgbh.zzm(TextUtils.split(r9, zzd));
        String r0 = (String) zzgbi.zza(zzgde.zzb(zzh, r10), "outside");
        int r2 = r0.hashCode();
        int r4 = -1;
        int r6 = 0;
        if (r2 == (-1106037339)) goto L15;
        if (r2 == 92734940) goto L12;
    L17:
        byte r1 = -1;
    L19:
        if (r1 == 0) goto L23;
        if (r1 == 1) goto L22;
        int r3 = 1;
    L24:
        zzgdd r5 = zzgde.zzb(zze, r10);
        if (r5.isEmpty() == true) goto L36;
        String r11 = (String) r5.iterator().next();
        if (r11.hashCode() == 3387192) goto L30;
    L32:
        byte r12 = -1;
    L33:
        if (r12 != 0) goto L68;
        r4 = 0;
    L68:
        return new zzamr(r4, r6, r3);
    L30:
        if (r11.equals("none") == false) goto L32;
        r12 = 0;
        goto L33
    L36:
        zzgdd r7 = zzgde.zzb(zzg, r10);
        zzgdd r13 = zzgde.zzb(zzf, r10);
        if (r7.isEmpty() == true) goto L39;
    L41:
        String r14 = (String) zzgbi.zza(r7, "filled");
        if (r14.hashCode() == 3417674) goto L45;
    L47:
        byte r15 = -1;
    L48:
        if (r15 == 0) goto L50;
        int r16 = 1;
    L51:
        String r17 = (String) zzgbi.zza(r13, "circle");
        int r18 = r17.hashCode();
        if (r18 == (-905816648)) goto L60;
        if (r18 == 99657) goto L57;
    L62:
        if (r4 == 0) goto L66;
        if (r4 == 1) goto L65;
        r6 = r16;
        r4 = 1;
        goto L68
    L65:
        r4 = 3;
        r6 = r16;
        goto L68
    L66:
        r6 = r16;
        r4 = 2;
        goto L68
    L57:
        if (r17.equals("dot") == false) goto L62;
        r4 = 0;
        goto L62
    L60:
        if (r17.equals("sesame") == false) goto L62;
        r4 = 1;
        goto L62
    L50:
        r16 = 2;
        goto L51
    L45:
        if (r14.equals("open") == false) goto L47;
        r15 = 0;
        goto L48
    L39:
        if (r13.isEmpty() == false) goto L41;
    L22:
        r3 = -2;
        goto L24
    L23:
        r3 = 2;
        goto L24
    L12:
        if (r0.equals("after") == false) goto L17;
        r1 = 0;
        goto L19
    L15:
        if (r0.equals("outside") == false) goto L17;
        r1 = 1;
        goto L19
    L69:
        return null;
    L71:
        return null;
    }
}
