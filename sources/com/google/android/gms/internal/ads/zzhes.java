package com.google.android.gms.internal.ads;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
final class zzhes extends zzheq {
    zzhes() {
    }

    @Override // com.google.android.gms.internal.ads.zzheq
    final /* synthetic */ int zza(Object r1) {
        return ((zzher) r1).zza();
    }

    @Override // com.google.android.gms.internal.ads.zzheq
    final /* synthetic */ int zzb(Object r1) {
        return ((zzher) r1).zzb();
    }

    @Override // com.google.android.gms.internal.ads.zzheq
    final /* bridge */ /* synthetic */ Object zzc(Object r3) {
        zzhbo r4 = (zzhbo) r3;
        zzher r0 = r4.zzt;
        if (r0 != zzher.zzc()) goto L6;
        zzher r1 = zzher.zzf();
        r4.zzt = r1;
        return r1;
    L6:
        return r0;
    }

    @Override // com.google.android.gms.internal.ads.zzheq
    final /* synthetic */ Object zzd(Object r1) {
        return ((zzhbo) r1).zzt;
    }

    @Override // com.google.android.gms.internal.ads.zzheq
    final /* bridge */ /* synthetic */ Object zze(Object r2, Object r3) {
        if (zzher.zzc().equals(r3) == true) goto L9;
        zzher r4 = (zzher) r3;
        if (zzher.zzc().equals(r2) == true) goto L10;
        ((zzher) r2).zzd(r4);
        return r2;
    L10:
        return zzher.zze((zzher) r2, r4);
    L9:
        return r2;
    }

    @Override // com.google.android.gms.internal.ads.zzheq
    final /* synthetic */ Object zzf() {
        return zzher.zzf();
    }

    @Override // com.google.android.gms.internal.ads.zzheq
    final /* synthetic */ Object zzg(Object r2) {
        ((zzher) r2).zzh();
        return r2;
    }

    @Override // com.google.android.gms.internal.ads.zzheq
    final /* bridge */ /* synthetic */ void zzh(Object r1, int r2, int r3) {
        zzher r4 = (zzher) r1;
        r4.zzj((r2 << 3) | 5, Integer.valueOf(r3));
    }

    @Override // com.google.android.gms.internal.ads.zzheq
    final /* bridge */ /* synthetic */ void zzi(Object r1, int r2, long r3) {
        zzher r4 = (zzher) r1;
        r4.zzj((r2 << 3) | 1, Long.valueOf(r3));
    }

    @Override // com.google.android.gms.internal.ads.zzheq
    final /* bridge */ /* synthetic */ void zzj(Object r1, int r2, Object r3) {
        ((zzher) r1).zzj((r2 << 3) | 3, r3);
    }

    @Override // com.google.android.gms.internal.ads.zzheq
    final /* bridge */ /* synthetic */ void zzk(Object r1, int r2, zzhac r3) {
        ((zzher) r1).zzj((r2 << 3) | 2, r3);
    }

    @Override // com.google.android.gms.internal.ads.zzheq
    final /* bridge */ /* synthetic */ void zzl(Object r1, int r2, long r3) {
        zzher r4 = (zzher) r1;
        r4.zzj(r2 << 3, Long.valueOf(r3));
    }

    @Override // com.google.android.gms.internal.ads.zzheq
    final void zzm(Object r1) {
        ((zzhbo) r1).zzt.zzh();
    }

    @Override // com.google.android.gms.internal.ads.zzheq
    final /* synthetic */ void zzn(Object r1, Object r2) {
        zzher r3 = (zzher) r2;
        ((zzhbo) r1).zzt = r3;
    }

    @Override // com.google.android.gms.internal.ads.zzheq
    final /* synthetic */ void zzo(Object r1, Object r2) {
        zzher r3 = (zzher) r2;
        ((zzhbo) r1).zzt = r3;
    }

    @Override // com.google.android.gms.internal.ads.zzheq
    final /* synthetic */ void zzp(Object r1, zzhfi r2) throws IOException {
        ((zzher) r1).zzk(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzheq
    final /* synthetic */ void zzq(Object r1, zzhfi r2) throws IOException {
        ((zzher) r1).zzl(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzheq
    final boolean zzs(zzhdr r1) {
        return false;
    }
}
