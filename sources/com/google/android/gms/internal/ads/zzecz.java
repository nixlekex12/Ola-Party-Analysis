package com.google.android.gms.internal.ads;

import android.os.ParcelFileDescriptor;

/* JADX INFO: loaded from: classes3.dex */
public final class zzecz extends zzbxj {
    final /* synthetic */ zzeda zza;

    protected zzecz(zzeda r1) {
        this.zza = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzbxk
    public final void zze(com.google.android.gms.ads.internal.util.zzbb r2) {
        this.zza.zza.zzd(r2.zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbxk
    public final void zzf(ParcelFileDescriptor r2) {
        ParcelFileDescriptor.AutoCloseInputStream r0 = new ParcelFileDescriptor.AutoCloseInputStream(r2);
        this.zza.zza.zzc(r0);
    }
}
