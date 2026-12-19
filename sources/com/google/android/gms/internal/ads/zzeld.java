package com.google.android.gms.internal.ads;

import java.util.LinkedHashMap;
import java.util.concurrent.CancellationException;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes3.dex */
final class zzeld implements zzgfp {
    final /* synthetic */ long zza;
    final /* synthetic */ zzfgw zzb;
    final /* synthetic */ zzfgt zzc;
    final /* synthetic */ String zzd;
    final /* synthetic */ zzfoa zze;
    final /* synthetic */ zzfhf zzf;
    final /* synthetic */ zzelf zzg;

    zzeld(zzelf r1, long r2, zzfgw r4, zzfgt r5, String r6, zzfoa r7, zzfhf r8) {
        this.zza = r2;
        this.zzb = r4;
        this.zzc = r5;
        this.zzd = r6;
        this.zze = r7;
        this.zzf = r8;
        this.zzg = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzgfp
    public final void zza(Throwable r17) {
        long r2 = zzelf.zze(this.zzg).elapsedRealtime() - this.zza;
        int r5 = 6;
        zzehp r6 = null;
        if ((r17 instanceof TimeoutException) == false) goto L6;
        Integer r4 = null;
        r5 = 2;
    L27:
        zzelf r14 = this.zzg;
        monitor-enter(r14);
        zzelf r7 = this.zzg;     // Catch: Throwable -> L53
        if (zzelf.zzn(r7) == false) goto L36;
        zzelh r8 = zzelf.zzc(r7);     // Catch: Throwable -> L53
        zzfgw r9 = this.zzb;     // Catch: Throwable -> L53
        zzfgt r10 = this.zzc;     // Catch: Throwable -> L53
        if ((r17 instanceof zzehp) == false) goto L34;
        r6 = (zzehp) r17;     // Catch: Throwable -> L53
    L34:
        r8.zza(r9, r10, r5, r6, r2);     // Catch: Throwable -> L53
    L36:
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zziu)).booleanValue() == false) goto L38;
        zzfoe r11 = zzelf.zzd(this.zzg);     // Catch: Throwable -> L53
        zzfoa r12 = this.zze;     // Catch: Throwable -> L53
        zzfhf r13 = this.zzf;     // Catch: Throwable -> L53
        zzfgt r15 = this.zzc;     // Catch: Throwable -> L53
        r11.zzd(r12.zzc(r13, r15, r15.zzo));     // Catch: Throwable -> L53
    L38:
        zzelf r16 = this.zzg;     // Catch: Throwable -> L53
        if (zzelf.zzo(r16) == false) goto L42;
        monitor-exit(r14);     // Catch: Throwable -> L53
        return;
    L42:
        LinkedHashMap r18 = zzelf.zzh(r16);     // Catch: Throwable -> L53
        zzfgt r19 = this.zzc;     // Catch: Throwable -> L53
        r18.put(r19, new zzele(this.zzd, r19.zzag, r5, r2, r4));     // Catch: Throwable -> L53
        com.google.android.gms.ads.internal.client.zze r0 = zzfiq.zza(r17);     // Catch: Throwable -> L53
        int r20 = r0.zza;     // Catch: Throwable -> L53
        if (r20 == 3) goto L45;
        if (r20 == 0) goto L45;
    L50:
        zzelf.zzb(this.zzg).zzf(this.zzc, r2, r0);     // Catch: Throwable -> L53
        monitor-exit(r14);     // Catch: Throwable -> L53
        return;
    L45:
        com.google.android.gms.ads.internal.client.zze r21 = r0.zzd;     // Catch: Throwable -> L53
        if (r21 == null) goto L50;
        if (r21.zzc.equals("com.google.android.gms.ads") == true) goto L50;
        r0 = zzfiq.zza(new zzehp(13, r0.zzd));     // Catch: Throwable -> L53
    L53:
        th = move-exception;
        throw th;
    L6:
        if ((r17 instanceof zzekn) == false) goto L9;
        r4 = null;
        r5 = 3;
        goto L27
    L9:
        if ((r17 instanceof CancellationException) == false) goto L12;
        r4 = null;
        r5 = 4;
        goto L27
    L12:
        if ((r17 instanceof zzfhv) == false) goto L15;
        r4 = null;
        r5 = 5;
        goto L27
    L15:
        if ((r17 instanceof zzdzd) == true) goto L17;
    L26:
        r4 = null;
        goto L27
    L17:
        if (zzfiq.zza(r17).zza != 3) goto L20;
        r5 = 1;
    L20:
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzbD)).booleanValue() == false) goto L26;
        if ((r17 instanceof zzehp) == false) goto L26;
        com.google.android.gms.ads.internal.client.zze r22 = ((zzehp) r17).zzb();
        if (r22 == null) goto L26;
        r4 = Integer.valueOf(r22.zza);
        goto L27
    }

    @Override // com.google.android.gms.internal.ads.zzgfp
    public final void zzb(Object r13) {
        long r0 = zzelf.zze(this.zzg).elapsedRealtime() - this.zza;
        zzelf r14 = this.zzg;
        monitor-enter(r14);
        zzelf r2 = this.zzg;     // Catch: Throwable -> L18
        if (zzelf.zzn(r2) == false) goto L7;
        zzelf.zzc(r2).zza(this.zzb, this.zzc, 0, null, r0);     // Catch: Throwable -> L18
    L7:
        zzelf r3 = this.zzg;     // Catch: Throwable -> L18
        if (zzelf.zzo(r3) == false) goto L12;
        monitor-exit(r14);     // Catch: Throwable -> L18
        return;
    L12:
        if (zzelf.zzp(r3, this.zzc) == false) goto L14;
        ((zzele) zzelf.zzh(this.zzg).get(this.zzc)).zzd = r0;     // Catch: Throwable -> L18
    L15:
        zzelf.zzb(this.zzg).zzg(this.zzc, r0, null);     // Catch: Throwable -> L18
        monitor-exit(r14);     // Catch: Throwable -> L18
        return;
    L14:
        LinkedHashMap r4 = zzelf.zzh(this.zzg);     // Catch: Throwable -> L18
        zzfgt r5 = this.zzc;     // Catch: Throwable -> L18
        r4.put(r5, new zzele(this.zzd, r5.zzag, 0, r0, null));     // Catch: Throwable -> L18
    L18:
        th = move-exception;
        throw th;
    }
}
