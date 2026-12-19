package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
final class zzpc {
    final /* synthetic */ zzpd zza;
    private final String zzb;
    private int zzc;
    private long zzd;
    private zzvo zze;
    private boolean zzf;
    private boolean zzg;

    public zzpc(zzpd r1, String r2, @Nullable int r3, zzvo r4) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        if (r4 != null) goto L5;
        long r5 = -1;
    L6:
        this.zzd = r5;
        if (r4 != null) goto L9;
        return;
    L9:
        if (r4.zzb() == false) goto L13;
        this.zze = r4;
        return;
    L13:
        return;
    L5:
        r5 = r4.zzd;
        goto L6
    }

    static /* bridge */ /* synthetic */ int zza(zzpc r0) {
        return r0.zzc;
    }

    static /* bridge */ /* synthetic */ long zzb(zzpc r2) {
        return r2.zzd;
    }

    static /* bridge */ /* synthetic */ zzvo zzc(zzpc r0) {
        return r0.zze;
    }

    static /* bridge */ /* synthetic */ String zzd(zzpc r0) {
        return r0.zzb;
    }

    static /* bridge */ /* synthetic */ void zze(zzpc r0, boolean r1) {
        r0.zzg = true;
    }

    static /* bridge */ /* synthetic */ void zzf(zzpc r0, boolean r1) {
        r0.zzf = true;
    }

    static /* bridge */ /* synthetic */ boolean zzh(zzpc r0) {
        return r0.zzg;
    }

    static /* bridge */ /* synthetic */ boolean zzi(zzpc r0) {
        return r0.zzf;
    }

    public final void zzg(int r6, @Nullable zzvo r7) {
        if (this.zzd == (-1)) goto L5;
        return;
    L5:
        if (r6 != this.zzc) goto L12;
        if (r7 == null) goto L13;
        zzpd r8 = this.zza;
        long r0 = r7.zzd;
        if (r0 < zzpd.zza(r8)) goto L14;
        this.zzd = r0;
        return;
    L14:
        return;
    L13:
        return;
    }

    public final boolean zzj(int r8, @Nullable zzvo r9) {
        if (r9 == null) goto L5;
        zzvo r10 = this.zze;
        if (r10 != null) goto L17;
        if (r9.zzb() == false) goto L13;
    L15:
        return false;
    L13:
        if (r9.zzd != this.zzd) goto L15;
        return true;
    L17:
        if (r9.zzd == r10.zzd) goto L19;
    L23:
        return false;
    L19:
        if (r9.zzb != r10.zzb) goto L23;
        if (r9.zzc != r10.zzc) goto L23;
        return true;
    L5:
        if (r8 != this.zzc) goto L7;
        return true;
    L7:
        return false;
    }

    public final boolean zzk(zzmy r11) {
        zzvo r0 = r11.zzd;
        if (r0 == null) goto L5;
        long r3 = this.zzd;
        if (r3 != (-1)) goto L12;
        return false;
    L12:
        if (r0.zzd <= r3) goto L15;
        return true;
    L15:
        if (this.zze != null) goto L17;
        return false;
    L17:
        zzdc r4 = r11.zzb;
        int r1 = r4.zza(r0.zza);
        int r5 = r4.zza(this.zze.zza);
        zzvo r6 = r11.zzd;
        if (r6.zzd < this.zze.zzd) goto L41;
        if (r1 < r5) goto L41;
        if (r1 <= r5) goto L23;
        return true;
    L23:
        boolean r2 = r6.zzb();
        zzvo r12 = r11.zzd;
        if (r2 == false) goto L34;
        int r7 = r12.zzb;
        int r13 = r12.zzc;
        zzvo r8 = this.zze;
        int r9 = r8.zzb;
        if (r7 > r9) goto L42;
        if (r7 == r9) goto L29;
        return false;
    L29:
        if (r13 > r8.zzc) goto L43;
        return false;
    L43:
        return true;
    L42:
        return true;
    L34:
        int r14 = r12.zze;
        if (r14 != (-1)) goto L37;
    L40:
        return true;
    L37:
        if (r14 > this.zze.zzb) goto L40;
        return false;
    L41:
        return false;
    L5:
        if (this.zzc == r11.zzc) goto L7;
        return true;
    L7:
        return false;
    }

    public final boolean zzl(zzdc r7, zzdc r8) {
        int r0 = this.zzc;
        if (r0 >= r7.zzc()) goto L5;
        r7.zze(r0, zzpd.zzc(this.zza), 0);
        int r1 = zzpd.zzc(this.zza).zzp;
    L10:
        if (r1 > zzpd.zzc(this.zza).zzq) goto L7;
        int r2 = r8.zza(r7.zzf(r1));
        if (r2 != (-1)) goto L13;
        r1 = r1 + 1;
        goto L10
    L13:
        r0 = r8.zzd(r2, zzpd.zzb(this.zza), false).zzd;
    L15:
        this.zzc = r0;
        if (r0 != (-1)) goto L18;
        return false;
    L18:
        zzvo r9 = this.zze;
        if (r9 != null) goto L22;
        return true;
    L22:
        if (r8.zza(r9.zza) == (-1)) goto L24;
        return true;
    L24:
        return false;
    L7:
        r0 = -1;
        goto L15
    L5:
        if (r0 >= r8.zzc()) goto L7;
        goto L7
    }
}
