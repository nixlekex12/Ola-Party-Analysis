package com.google.android.gms.internal.ads;

import android.util.Pair;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzio extends zzdc {
    private final int zzc;
    private final zzxi zzd;

    public zzio(boolean r1, zzxi r2) {
        this.zzd = r2;
        this.zzc = r2.zzc();
    }

    private final int zzw(int r2, boolean r3) {
        if (r3 == false) goto L6;
        return this.zzd.zzd(r2);
    L6:
        if (r2 < (this.zzc - 1)) goto L9;
        return -1;
    L9:
        return r2 + 1;
    }

    private final int zzx(int r2, boolean r3) {
        if (r3 == true) goto L6;
        if (r2 > 0) goto L8;
        return -1;
    L8:
        return r2 - 1;
    L6:
        return this.zzd.zze(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzdc
    public final int zza(Object r4) {
        if ((r4 instanceof Pair) == false) goto L11;
        Pair r5 = (Pair) r4;
        Object r0 = r5.first;
        Object r6 = r5.second;
        int r1 = zzp(r0);
        if (r1 == (-1)) goto L11;
        int r7 = zzu(r1).zza(r6);
        if (r7 == (-1)) goto L11;
        return zzs(r1) + r7;
    L11:
        return -1;
    }

    @Override // com.google.android.gms.internal.ads.zzdc
    public final zzcz zzd(int r5, zzcz r6, boolean r7) {
        int r0 = zzq(r5);
        int r1 = zzt(r0);
        zzu(r0).zzd(r5 - zzs(r0), r6, r7);
        r6.zzd += r1;
        if (r7 == false) goto L5;
        Object r8 = zzv(r0);
        Object r9 = r6.zzc;
        r9.getClass();
        r6.zzc = Pair.create(r8, r9);
    L5:
        return r6;
    }

    @Override // com.google.android.gms.internal.ads.zzdc
    public final zzdb zze(int r5, zzdb r6, long r7) {
        int r0 = zzr(r5);
        int r1 = zzt(r0);
        int r2 = zzs(r0);
        zzu(r0).zze(r5 - r1, r6, r7);
        Object r8 = zzv(r0);
        if (zzdb.zza.equals(r6.zzc) == true) goto L5;
        r8 = Pair.create(r8, r6.zzc);
    L5:
        r6.zzc = r8;
        r6.zzp += r2;
        r6.zzq += r2;
        return r6;
    }

    @Override // com.google.android.gms.internal.ads.zzdc
    public final Object zzf(int r4) {
        int r0 = zzq(r4);
        int r1 = zzs(r0);
        Object r5 = zzu(r0).zzf(r4 - r1);
        return Pair.create(zzv(r0), r5);
    }

    @Override // com.google.android.gms.internal.ads.zzdc
    public final int zzg(boolean r4) {
        if (this.zzc == 0) goto L12;
        if (r4 == false) goto L7;
        int r0 = this.zzd.zza();
    L9:
        if (zzu(r0).zzo() == false) goto L14;
        r0 = zzw(r0, r4);
        if (r0 != (-1)) goto L9;
    L14:
        return zzt(r0) + zzu(r0).zzg(r4);
    L7:
        r0 = 0;
    L12:
        return -1;
    }

    @Override // com.google.android.gms.internal.ads.zzdc
    public final int zzh(boolean r4) {
        int r0 = this.zzc;
        if (r0 == 0) goto L12;
        if (r4 == false) goto L7;
        int r1 = this.zzd.zzb();
    L9:
        if (zzu(r1).zzo() == false) goto L14;
        r1 = zzx(r1, r4);
        if (r1 != (-1)) goto L9;
    L14:
        return zzt(r1) + zzu(r1).zzh(r4);
    L7:
        r1 = r0 - 1;
    L12:
        return -1;
    }

    @Override // com.google.android.gms.internal.ads.zzdc
    public final int zzj(int r6, int r7, boolean r8) {
        int r0 = zzr(r6);
        int r1 = zzt(r0);
        zzdc r2 = zzu(r0);
        int r9 = r6 - r1;
        if (r7 != 2) goto L5;
        int r4 = 0;
    L6:
        int r10 = r2.zzj(r9, r4, r8);
        if (r10 != (-1)) goto L9;
        int r11 = zzw(r0, r8);
    L11:
        if (r11 == (-1)) goto L15;
        if (zzu(r11).zzo() == false) goto L15;
        r11 = zzw(r11, r8);
    L15:
        if (r11 != (-1)) goto L17;
        if (r7 == 2) goto L20;
        return -1;
    L20:
        return zzg(r8);
    L17:
        return zzt(r11) + zzu(r11).zzg(r8);
    L9:
        return r1 + r10;
    L5:
        r4 = r7;
        goto L6
    }

    @Override // com.google.android.gms.internal.ads.zzdc
    public final int zzk(int r3, int r4, boolean r5) {
        int r6 = zzr(r3);
        int r7 = zzt(r6);
        int r8 = zzu(r6).zzk(r3 - r7, 0, false);
        if (r8 != (-1)) goto L5;
        int r9 = zzx(r6, false);
    L7:
        if (r9 == (-1)) goto L11;
        if (zzu(r9).zzo() == false) goto L11;
        r9 = zzx(r9, false);
    L11:
        if (r9 != (-1)) goto L13;
        return -1;
    L13:
        return zzt(r9) + zzu(r9).zzh(false);
    L5:
        return r7 + r8;
    }

    @Override // com.google.android.gms.internal.ads.zzdc
    public final zzcz zzn(Object r4, zzcz r5) {
        Pair r0 = (Pair) r4;
        Object r1 = r0.first;
        Object r2 = r0.second;
        int r3 = zzp(r1);
        int r6 = zzt(r3);
        zzu(r3).zzn(r2, r5);
        r5.zzd += r6;
        r5.zzc = r4;
        return r5;
    }

    protected abstract int zzp(Object r1);

    protected abstract int zzq(int r1);

    protected abstract int zzr(int r1);

    protected abstract int zzs(int r1);

    protected abstract int zzt(int r1);

    protected abstract zzdc zzu(int r1);

    protected abstract Object zzv(int r1);
}
