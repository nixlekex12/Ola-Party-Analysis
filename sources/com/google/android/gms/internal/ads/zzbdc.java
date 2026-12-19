package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
final class zzbdc extends zzccn {
    final /* synthetic */ zzbdi zza;

    zzbdc(zzbdi r1) {
        this.zza = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzccn, java.util.concurrent.Future
    public final boolean cancel(boolean r2) {
        zzbdi.zze(this.zza);
        return super.cancel(r2);
    }
}
