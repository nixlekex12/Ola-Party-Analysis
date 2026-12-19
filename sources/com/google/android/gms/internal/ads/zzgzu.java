package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
final class zzgzu extends zzgzy {
    private final int zzc;
    private final int zzd;

    zzgzu(byte[] r2, int r3, int r4) {
        super(r2);
        zzhac.zzq(r3, r3 + r4, r2.length);
        this.zzc = r3;
        this.zzd = r4;
    }

    @Override // com.google.android.gms.internal.ads.zzgzy, com.google.android.gms.internal.ads.zzhac
    public final byte zza(int r3) {
        zzhac.zzz(r3, this.zzd);
        return this.zza[this.zzc + r3];
    }

    @Override // com.google.android.gms.internal.ads.zzgzy, com.google.android.gms.internal.ads.zzhac
    final byte zzb(int r3) {
        int r0 = this.zzc;
        return this.zza[r0 + r3];
    }

    @Override // com.google.android.gms.internal.ads.zzgzy
    protected final int zzc() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzgzy, com.google.android.gms.internal.ads.zzhac
    public final int zzd() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.ads.zzgzy, com.google.android.gms.internal.ads.zzhac
    protected final void zze(byte[] r3, int r4, int r5, int r6) {
        int r0 = this.zzc;
        System.arraycopy(this.zza, r0 + r4, r3, r5, r6);
    }
}
