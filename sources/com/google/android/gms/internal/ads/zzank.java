package com.google.android.gms.internal.ads;

import android.text.Layout;

/* JADX INFO: loaded from: classes3.dex */
final class zzank {
    public long zza;
    public long zzb;
    public CharSequence zzc;
    public int zzd;
    public float zze;
    public int zzf;
    public int zzg;
    public float zzh;
    public int zzi;
    public float zzj;
    public int zzk;

    public zzank() {
        this.zzd = 2;
        this.zze = -3.4028235E38f;
        this.zzf = 1;
        this.zzh = -3.4028235E38f;
        this.zzi = Integer.MIN_VALUE;
        this.zzj = 1.0f;
        this.zzk = Integer.MIN_VALUE;
    }

    public final zzeg zza() {
        float r0 = this.zzh;
        float r5 = -3.4028235E38f;
        if (r0 != (-3.4028235E38f)) goto L11;
        int r1 = this.zzd;
        if (r1 == 4) goto L10;
        if (r1 == 5) goto L9;
        r0 = 0.5f;
        goto L11
    L9:
        r0 = 1.0f;
        goto L11
    L10:
        r0 = 0.0f;
    L11:
        int r7 = this.zzi;
        if (r7 != Integer.MIN_VALUE) goto L22;
        int r8 = this.zzd;
        if (r8 == 1) goto L21;
        if (r8 == 3) goto L20;
        if (r8 == 4) goto L21;
        if (r8 == 5) goto L20;
        r7 = 1;
    L20:
        r7 = 2;
    L21:
        r7 = 0;
    L22:
        zzeg r9 = new zzeg();
        int r12 = this.zzd;
        if (r12 == 1) goto L31;
        if (r12 == 2) goto L30;
        if (r12 == 3) goto L29;
        if (r12 == 4) goto L31;
        if (r12 == 5) goto L29;
        zzfk.zzf("WebvttCueParser", "Unknown textAlignment: " + r12);
        Layout.Alignment r3 = null;
    L32:
        r9.zzm(r3);
        float r4 = this.zze;
        int r6 = this.zzf;
        if (r4 == (-3.4028235E38f)) goto L40;
        if (r6 != 0) goto L40;
        if (r4 >= 0.0f) goto L38;
    L42:
        r5 = 1.0f;
    L44:
        r9.zze(r5, r6);
        r9.zzf(this.zzg);
        r9.zzh(r0);
        r9.zzi(r7);
        float r2 = this.zzj;
        if (r7 == 0) goto L55;
        if (r7 == 1) goto L52;
        if (r7 != 2) goto L50;
    L56:
        r9.zzk(Math.min(r2, r0));
        r9.zzo(this.zzk);
        CharSequence r10 = this.zzc;
        if (r10 == null) goto L59;
        r9.zzl(r10);
    L59:
        return r9;
    L50:
        throw new IllegalStateException(String.valueOf(r7));
    L52:
        if (r0 > 0.5f) goto L54;
        r0 = r0 + r0;
        goto L56
    L54:
        float r11 = 1.0f - r0;
        r0 = r11 + r11;
        goto L56
    L55:
        r0 = 1.0f - r0;
        goto L56
    L38:
        if (r4 > 1.0f) goto L42;
    L40:
        if (r4 != (-3.4028235E38f)) goto L43;
        if (r6 != 0) goto L44;
    L43:
        r5 = r4;
    L29:
        r3 = Layout.Alignment.ALIGN_OPPOSITE;
        goto L32
    L30:
        r3 = Layout.Alignment.ALIGN_CENTER;
    L31:
        r3 = Layout.Alignment.ALIGN_NORMAL;
        goto L32
    }
}
