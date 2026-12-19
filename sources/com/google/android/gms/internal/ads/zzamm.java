package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
final class zzamm {
    public final int zza;
    public final int zzb;
    public final int zzc;
    public final int zzd;
    public final int zze;
    public final int zzf;
    public final int zzg;
    public final int zzh;
    public final int zzi;
    public final int zzj;
    public final int zzk;

    private zzamm(int r1, int r2, int r3, int r4, int r5, int r6, int r7, int r8, int r9, int r10, int r11) {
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
        this.zzk = r11;
    }

    @Nullable
    public static zzamm zza(String r17) {
        String[] r1 = TextUtils.split(r17.substring(7), ",");
        int r4 = 0;
        int r6 = -1;
        int r7 = -1;
        int r8 = -1;
        int r9 = -1;
        int r10 = -1;
        int r11 = -1;
        int r12 = -1;
        int r13 = -1;
        int r14 = -1;
        int r15 = -1;
    L3:
        int r5 = r1.length;
        if (r4 >= r5) goto L52;
        String r16 = zzfxm.zza(r1[r4].trim());
        switch(r16.hashCode()) {
            case -1178781136: goto L36;
            case -1026963764: goto L33;
            case -192095652: goto L30;
            case -70925746: goto L27;
            case 3029637: goto L24;
            case 3373707: goto L21;
            case 366554320: goto L18;
            case 767321349: goto L15;
            case 1767875043: goto L12;
            case 1988365454: goto L9;
            default: goto L38;
        };
    L38:
        byte r0 = -1;
    L39:
        switch(r0) {
            case 0: goto L50;
            case 1: goto L49;
            case 2: goto L48;
            case 3: goto L47;
            case 4: goto L46;
            case 5: goto L45;
            case 6: goto L44;
            case 7: goto L43;
            case 8: goto L42;
            case 9: goto L41;
            default: goto L51;
        };
    L41:
        r15 = r4;
        goto L51
    L42:
        r14 = r4;
        goto L51
    L43:
        r13 = r4;
        goto L51
    L44:
        r12 = r4;
        goto L51
    L45:
        r11 = r4;
        goto L51
    L46:
        r10 = r4;
        goto L51
    L47:
        r9 = r4;
        goto L51
    L48:
        r8 = r4;
        goto L51
    L49:
        r7 = r4;
        goto L51
    L50:
        r6 = r4;
    L51:
        r4 = r4 + 1;
        goto L3
    L9:
        if (r16.equals("outlinecolour") == false) goto L38;
        r0 = 3;
        goto L39
    L12:
        if (r16.equals("alignment") == false) goto L38;
        r0 = 1;
        goto L39
    L15:
        if (r16.equals("borderstyle") == false) goto L38;
        r0 = 9;
        goto L39
    L18:
        if (r16.equals("fontsize") == false) goto L38;
        r0 = 4;
        goto L39
    L21:
        if (r16.equals("name") == false) goto L38;
        r0 = 0;
        goto L39
    L24:
        if (r16.equals("bold") == false) goto L38;
        r0 = 5;
        goto L39
    L27:
        if (r16.equals("primarycolour") == false) goto L38;
        r0 = 2;
        goto L39
    L30:
        if (r16.equals("strikeout") == false) goto L38;
        r0 = 8;
        goto L39
    L33:
        if (r16.equals("underline") == false) goto L38;
        r0 = 7;
        goto L39
    L36:
        if (r16.equals("italic") == false) goto L38;
        r0 = 6;
        goto L39
    L52:
        if (r6 != (-1)) goto L54;
        return null;
    L54:
        return new zzamm(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r5);
    }
}
