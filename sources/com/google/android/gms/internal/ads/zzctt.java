package com.google.android.gms.internal.ads;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class zzctt implements Runnable {
    public final /* synthetic */ AtomicReference zza;

    public /* synthetic */ zzctt(AtomicReference r1) {
        this.zza = r1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzctv.zzi(this.zza);
    }
}
