package com.google.android.gms.internal.ads;

import android.os.ParcelFileDescriptor;

/* JADX INFO: loaded from: classes3.dex */
public final class zzear extends zzbxm {
    final /* synthetic */ zzeas zza;

    protected zzear(zzeas r1) {
        this.zza = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzbxn
    public final void zze(com.google.android.gms.ads.internal.util.zzbb r2) {
        this.zza.zza.zzd(r2.zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbxn
    public final void zzf(ParcelFileDescriptor r4) {
        ParcelFileDescriptor.AutoCloseInputStream r1 = new ParcelFileDescriptor.AutoCloseInputStream(r4);
        zzeas r5 = this.zza;
        zzebi r0 = new zzebi(r1, r5.zze);
        r5.zza.zzc(r0);
    }

    @Override // com.google.android.gms.internal.ads.zzbxn
    public final void zzg(ParcelFileDescriptor r3, zzbxu r4) {
        zzebi r0 = new zzebi(new ParcelFileDescriptor.AutoCloseInputStream(r3), r4);
        this.zza.zza.zzc(r0);
    }
}
