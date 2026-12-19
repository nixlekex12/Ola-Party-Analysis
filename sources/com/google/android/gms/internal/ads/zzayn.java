package com.google.android.gms.internal.ads;

import android.app.AppOpsManager;
import android.content.Context;
import android.os.Build;
import androidx.annotation.NonNull;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public final class zzayn {
    private static final String[] zza = null;
    private long zzb;
    private long zzc;
    private long zzd;
    private boolean zze;

    static {
        zza = new String[]{"android:establish_vpn_service", "android:establish_vpn_manager"};
    }

    zzayn(@NonNull Context r3, @NonNull Executor r4, @NonNull String[] r5) {
        this.zzd = -1;
        if (Build.VERSION.SDK_INT >= 30) goto L5;
        return;
    L5:
        zzaym r0 = new zzaym(this);
        f.a((AppOpsManager) r3.getSystemService("appops"), r5, r4, r0);     // Catch: Throwable -> L8
        return;
    }

    static /* bridge */ /* synthetic */ long zza(zzayn r2) {
        return r2.zzc;
    }

    public static zzayn zzd(@NonNull Context r2, @NonNull Executor r3) {
        return new zzayn(r2, r3, zza);
    }

    static /* bridge */ /* synthetic */ void zze(zzayn r0, long r1) {
        r0.zzd = r1;
    }

    static /* bridge */ /* synthetic */ void zzf(zzayn r0, boolean r1) {
        r0.zze = r1;
    }

    static /* bridge */ /* synthetic */ void zzg(zzayn r0, long r1) {
        r0.zzb = r1;
    }

    public final long zzb() {
        long r0 = this.zzd;
        this.zzd = -1;
        return r0;
    }

    public final long zzc() {
        if (this.zze == true) goto L5;
        return -1;
    L5:
        return this.zzc - this.zzb;
    }

    public final void zzh() {
        if (this.zze == false) goto L6;
        this.zzc = System.currentTimeMillis();
        return;
    }
}
