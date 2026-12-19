package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
final class zzvh extends zzvc {
    public static final Object zzd = null;

    @Nullable
    private final Object zze;

    @Nullable
    private final Object zzf;

    static {
        zzd = new Object();
    }

    private zzvh(zzdc r1, @Nullable Object r2, @Nullable Object r3) {
        super(r1);
        this.zze = r2;
        this.zzf = r3;
    }

    public static zzvh zzq(zzbu r3) {
        return new zzvh(new zzvi(r3), zzdb.zza, zzd);
    }

    public static zzvh zzr(zzdc r1, @Nullable Object r2, @Nullable Object r3) {
        return new zzvh(r1, r2, r3);
    }

    static /* bridge */ /* synthetic */ Object zzs(zzvh r0) {
        return r0.zzf;
    }

    @Override // com.google.android.gms.internal.ads.zzvc, com.google.android.gms.internal.ads.zzdc
    public final int zza(Object r2) {
        if (zzd.equals(r2) == false) goto L8;
        Object r0 = this.zzf;
        if (r0 == null) goto L8;
        r2 = r0;
    L8:
        return this.zzc.zza(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzvc, com.google.android.gms.internal.ads.zzdc
    public final zzcz zzd(int r2, zzcz r3, boolean r4) {
        this.zzc.zzd(r2, r3, r4);
        if (zzgd.zzG(r3.zzc, this.zzf) == false) goto L6;
        if (r4 == false) goto L6;
        r3.zzc = zzd;
    L6:
        return r3;
    }

    @Override // com.google.android.gms.internal.ads.zzvc, com.google.android.gms.internal.ads.zzdc
    public final zzdb zze(int r2, zzdb r3, long r4) {
        this.zzc.zze(r2, r3, r4);
        if (zzgd.zzG(r3.zzc, this.zze) == false) goto L5;
        r3.zzc = zzdb.zza;
    L5:
        return r3;
    }

    @Override // com.google.android.gms.internal.ads.zzvc, com.google.android.gms.internal.ads.zzdc
    public final Object zzf(int r2) {
        Object r3 = this.zzc.zzf(r2);
        if (zzgd.zzG(r3, this.zzf) == true) goto L5;
        return r3;
    L5:
        return zzd;
    }

    public final zzvh zzp(zzdc r4) {
        return new zzvh(r4, this.zze, this.zzf);
    }
}
