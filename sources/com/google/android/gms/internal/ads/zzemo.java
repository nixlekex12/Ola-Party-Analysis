package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public final class zzemo implements zzehr {
    private final Context zza;
    private final Executor zzb;
    private final zzdrm zzc;

    public zzemo(Context r1, Executor r2, zzdrm r3) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
    }

    static /* bridge */ /* synthetic */ Executor zzc(zzemo r0) {
        return r0.zzb;
    }

    static /* bridge */ /* synthetic */ void zzd(zzemo r0, zzfhf r1, zzfgt r2, zzeho r3) {
        zze(r1, r2, r3);
    }

    private static final void zze(zzfhf r1, zzfgt r2, zzeho r3) {
        ((zzfim) r3.zzb).zzk(r1.zza.zza.zzd, r2.zzw.toString());     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzk("Fail to load ad from adapter ".concat(String.valueOf(r3.zza)), e);
    }

    @Override // com.google.android.gms.internal.ads.zzehr
    public final /* bridge */ /* synthetic */ Object zza(zzfhf r9, zzfgt r10, final zzeho r11) throws zzfhv, zzelj {
        zzcvf r0 = new zzcvf(r9, r10, r11.zza);
        zzdrj r12 = new zzdrj(new zzemk(r11));
        zzdri r13 = this.zzc.zze(r0, r12);
        r13.zzd().zzo(new zzcpt((zzfim) r11.zzb), this.zzb);
        zzdas r6 = r13.zze();
        zzczj r5 = r13.zzb();
        zzdbr r4 = r13.zza();
        zzdhr r7 = r13.zzg();
        ((zzeji) r11.zzc).zzc(new zzemn(this, r4, r5, r6, r7));
        return r13.zzi();
    }

    @Override // com.google.android.gms.internal.ads.zzehr
    public final void zzb(zzfhf r8, zzfgt r9, zzeho r10) throws zzfhv {
        if (((zzfim) r10.zzb).zzC() == true) goto L6;
        zzemm r0 = new zzemm(this, r8, r9, r10);
        ((zzeji) r10.zzc).zzd(r0);
        Object r1 = r10.zzb;
        Context r2 = this.zza;
        zzfho r11 = r8.zza.zza;
        zzbys r5 = (zzbys) r10.zzc;
        String r6 = r9.zzw.toString();
        ((zzfim) r1).zzh(r2, r11.zzd, null, r5, r6);
        return;
    L6:
        zze(r8, r9, r10);
    }
}
