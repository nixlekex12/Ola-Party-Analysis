package com.google.android.gms.internal.ads;

import android.os.RemoteException;

/* JADX INFO: loaded from: classes3.dex */
public class zzely extends zzemz {
    private final zzdhr zza;

    public zzely(zzczj r12, zzdhg r13, zzdad r14, zzdas r15, zzdax r16, zzczy r17, zzdef r18, zzdid r19, zzdbr r20, zzdhr r21, zzdeb r22) {
        super(r12, r13, r14, r15, r16, r18, r20, r19, r22, r17);
        this.zza = r21;
    }

    @Override // com.google.android.gms.internal.ads.zzemz, com.google.android.gms.internal.ads.zzbrl
    public final void zzs(zzbyt r2) {
        this.zza.zza(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzemz, com.google.android.gms.internal.ads.zzbrl
    public final void zzt(zzbyx r3) throws RemoteException {
        zzbyt r0 = new zzbyt(r3.zzf(), r3.zze());
        this.zza.zza(r0);
    }

    @Override // com.google.android.gms.internal.ads.zzemz, com.google.android.gms.internal.ads.zzbrl
    public final void zzu() throws RemoteException {
        this.zza.zzb();
    }

    @Override // com.google.android.gms.internal.ads.zzemz, com.google.android.gms.internal.ads.zzbrl
    public final void zzv() {
        this.zza.zzb();
    }

    @Override // com.google.android.gms.internal.ads.zzemz, com.google.android.gms.internal.ads.zzbrl
    public final void zzy() {
        this.zza.zzc();
    }
}
