package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class zzchr implements Runnable {
    public final /* synthetic */ zzchd zza;

    public /* synthetic */ zzchr(zzchd r1) {
        this.zza = r1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zza.destroy();
    }
}
