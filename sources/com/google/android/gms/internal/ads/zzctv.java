package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.WorkerThread;
import com.google.android.gms.dynamic.ObjectWrapper;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes3.dex */
public final class zzctv extends zzcsf {
    private final zzbjm zzc;
    private final Runnable zzd;
    private final Executor zze;

    public zzctv(zzcuo r1, zzbjm r2, Runnable r3, Executor r4) {
        super(r1);
        this.zzc = r2;
        this.zzd = r3;
        this.zze = r4;
    }

    static /* synthetic */ void zzi(AtomicReference r1) {
        Runnable r2 = (Runnable) r1.getAndSet(null);
        if (r2 == null) goto L6;
        r2.run();
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzcsf
    public final int zza() {
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzcsf
    public final View zzc() {
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzcsf
    public final com.google.android.gms.ads.internal.client.zzdq zzd() {
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzcsf
    public final zzfgu zze() {
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzcsf
    public final zzfgu zzf() {
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzcsf
    public final void zzg() {
    }

    @Override // com.google.android.gms.internal.ads.zzcsf
    public final void zzh(ViewGroup r1, com.google.android.gms.ads.internal.client.zzq r2) {
    }

    @Override // com.google.android.gms.internal.ads.zzcup
    @WorkerThread
    public final void zzj() {
        final zzctt r1 = new zzctt(new AtomicReference(this.zzd));
        Runnable r0 = new zzctu(this, r1);
        this.zze.execute(r0);
    }

    final /* synthetic */ void zzk(Runnable r3) {
    L6:
        zzi(((zzctt) r3).zza);
        return;
    L3:
        if (this.zzc.zze(ObjectWrapper.wrap(r3)) == true) goto L10;
        zzi(((zzctt) r3).zza);     // Catch: RemoteException -> L6
        return;
    }
}
