package com.google.android.gms.internal.ads;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public class zzaeh implements zzadv {
    private final zzadv zza;

    public zzaeh(zzadv r1) {
        this.zza = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzadv, com.google.android.gms.internal.ads.zzu
    public final int zza(byte[] r2, int r3, int r4) throws IOException {
        return this.zza.zza(r2, r3, r4);
    }

    @Override // com.google.android.gms.internal.ads.zzadv
    public final int zzb(byte[] r1, int r2, int r3) throws IOException {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzadv
    public final int zzc(int r1) throws IOException {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzadv
    public long zzd() {
        return this.zza.zzd();
    }

    @Override // com.google.android.gms.internal.ads.zzadv
    public long zze() {
        return this.zza.zze();
    }

    @Override // com.google.android.gms.internal.ads.zzadv
    public long zzf() {
        return this.zza.zzf();
    }

    @Override // com.google.android.gms.internal.ads.zzadv
    public final void zzg(int r3) throws IOException {
        ((zzadi) this.zza).zzl(r3, false);
    }

    @Override // com.google.android.gms.internal.ads.zzadv
    public final void zzh(byte[] r3, int r4, int r5) throws IOException {
        ((zzadi) this.zza).zzm(r3, r4, r5, false);
    }

    @Override // com.google.android.gms.internal.ads.zzadv
    public final void zzi(byte[] r3, int r4, int r5) throws IOException {
        ((zzadi) this.zza).zzn(r3, r4, r5, false);
    }

    @Override // com.google.android.gms.internal.ads.zzadv
    public final void zzj() {
        this.zza.zzj();
    }

    @Override // com.google.android.gms.internal.ads.zzadv
    public final void zzk(int r3) throws IOException {
        ((zzadi) this.zza).zzo(r3, false);
    }

    @Override // com.google.android.gms.internal.ads.zzadv
    public final boolean zzm(byte[] r2, int r3, int r4, boolean r5) throws IOException {
        return this.zza.zzm(r2, 0, 8, true);
    }

    @Override // com.google.android.gms.internal.ads.zzadv
    public final boolean zzn(byte[] r2, int r3, int r4, boolean r5) throws IOException {
        return this.zza.zzn(r2, 0, 8, true);
    }
}
