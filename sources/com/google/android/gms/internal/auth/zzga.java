package com.google.android.gms.internal.auth;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
final class zzga implements zzgh {
    private final zzfw zza;
    private final zzgy zzb;
    private final zzel zzc;

    private zzga(zzgy r1, zzel r2, zzfw r3) {
        this.zzb = r1;
        this.zzc = r2;
        this.zza = r3;
    }

    static zzga zzb(zzgy r1, zzel r2, zzfw r3) {
        return new zzga(r1, r2, r3);
    }

    @Override // com.google.android.gms.internal.auth.zzgh
    public final int zza(Object r2) {
        return this.zzb.zza(r2).hashCode();
    }

    @Override // com.google.android.gms.internal.auth.zzgh
    public final Object zzd() {
        return ((zzes) ((zzeu) this.zza).zzi(5, null, null)).zzg();
    }

    @Override // com.google.android.gms.internal.auth.zzgh
    public final void zze(Object r2) {
        this.zzb.zze(r2);
        this.zzc.zzb(r2);
    }

    @Override // com.google.android.gms.internal.auth.zzgh
    public final void zzf(Object r2, Object r3) {
        zzgj.zzf(this.zzb, r2, r3);
    }

    @Override // com.google.android.gms.internal.auth.zzgh
    public final void zzg(Object r1, byte[] r2, int r3, int r4, zzds r5) throws IOException {
        zzeu r6 = (zzeu) r1;
        if (r6.zzc != zzgz.zza()) goto L6;
        r6.zzc = zzgz.zzc();
    L6:
        zzet r7 = (zzet) r1;
        throw null;
    }

    @Override // com.google.android.gms.internal.auth.zzgh
    public final boolean zzh(Object r2, Object r3) {
        if (this.zzb.zza(r2).equals(this.zzb.zza(r3)) == true) goto L6;
        return false;
    L6:
        return true;
    }

    @Override // com.google.android.gms.internal.auth.zzgh
    public final boolean zzi(Object r2) {
        this.zzc.zza(r2);
        throw null;
    }
}
