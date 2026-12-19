package com.google.android.gms.common.internal;

import android.util.Log;
import androidx.annotation.Nullable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzc {

    @Nullable
    private Object zza;
    private boolean zzb;
    final /* synthetic */ BaseGmsClient zzd;

    public zzc(BaseGmsClient r1, Object r2) {
        this.zzd = r1;
        this.zza = r2;
    }

    protected abstract void zza(Object r1);

    protected abstract void zzc();

    public final void zze() {
        monitor-enter(this);
        Object r0 = this.zza;     // Catch: Throwable -> L21
        if (this.zzb == false) goto L6;
        Log.w("GmsClient", "Callback proxy " + toString() + " being reused. This is not safe.");     // Catch: Throwable -> L21
    L6:
        monitor-exit(this);     // Catch: Throwable -> L21
        if (r0 != null) goto L26;
    L12:
        monitor-enter(this);
        this.zzb = true;     // Catch: Throwable -> L18
        monitor-exit(this);     // Catch: Throwable -> L18
        zzg();
        return;
    L18:
        th = move-exception;
        throw th;
    L26:
        zza(r0);     // Catch: RuntimeException -> L10
    L10:
        e = move-exception;
        throw e;
    L21:
        th = move-exception;
        throw th;
    }

    public final void zzf() {
        monitor-enter(this);
        this.zza = null;     // Catch: Throwable -> L7
        monitor-exit(this);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public final void zzg() {
        zzf();
        ArrayList r0 = BaseGmsClient.zzf(this.zzd);
        monitor-enter(r0);
        BaseGmsClient.zzf(this.zzd).remove(this);     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }
}
