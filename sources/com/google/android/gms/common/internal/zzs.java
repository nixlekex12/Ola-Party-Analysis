package com.google.android.gms.common.internal;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.Nullable;
import com.google.android.gms.common.stats.ConnectionTracker;
import com.google.errorprone.annotations.concurrent.GuardedBy;
import java.util.HashMap;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
final class zzs extends GmsClientSupervisor {

    @GuardedBy
    private final HashMap zzb;
    private final Context zzc;
    private volatile Handler zzd;
    private final zzr zze;
    private final ConnectionTracker zzf;
    private final long zzg;
    private final long zzh;

    @Nullable
    private volatile Executor zzi;

    zzs(Context r3, Looper r4, @Nullable Executor r5) {
        this.zzb = new HashMap();
        zzr r0 = new zzr(this, null);
        this.zze = r0;
        this.zzc = r3.getApplicationContext();
        this.zzd = new com.google.android.gms.internal.common.zzi(r4, r0);
        this.zzf = ConnectionTracker.getInstance();
        this.zzg = 5000;
        this.zzh = 300000;
        this.zzi = r5;
    }

    static /* bridge */ /* synthetic */ long zzd(zzs r2) {
        return r2.zzh;
    }

    static /* bridge */ /* synthetic */ Context zze(zzs r0) {
        return r0.zzc;
    }

    static /* bridge */ /* synthetic */ Handler zzf(zzs r0) {
        return r0.zzd;
    }

    static /* bridge */ /* synthetic */ ConnectionTracker zzg(zzs r0) {
        return r0.zzf;
    }

    static /* bridge */ /* synthetic */ HashMap zzh(zzs r0) {
        return r0.zzb;
    }

    @Override // com.google.android.gms.common.internal.GmsClientSupervisor
    protected final void zza(zzo r4, ServiceConnection r5, String r6) {
        Preconditions.checkNotNull(r5, "ServiceConnection must not be null");
        HashMap r0 = this.zzb;
        monitor-enter(r0);
        zzp r1 = (zzp) this.zzb.get(r4);     // Catch: Throwable -> L17
        if (r1 == null) goto L16;
        if (r1.zzh(r5) == false) goto L14;
        r1.zzf(r5, r6);     // Catch: Throwable -> L17
        if (r1.zzi() == false) goto L11;
        this.zzd.sendMessageDelayed(this.zzd.obtainMessage(0, r4), this.zzg);     // Catch: Throwable -> L17
    L11:
        monitor-exit(r0);     // Catch: Throwable -> L17
        return;
    L14:
        throw new IllegalStateException("Trying to unbind a GmsServiceConnection  that was not bound before.  config=" + r4.toString());     // Catch: Throwable -> L17
    L16:
        throw new IllegalStateException("Nonexistent connection status for service config: " + r4.toString());     // Catch: Throwable -> L17
    L17:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.common.internal.GmsClientSupervisor
    protected final boolean zzc(zzo r5, ServiceConnection r6, String r7, @Nullable Executor r8) {
        Preconditions.checkNotNull(r6, "ServiceConnection must not be null");
        HashMap r0 = this.zzb;
        monitor-enter(r0);
        zzp r1 = (zzp) this.zzb.get(r5);     // Catch: Throwable -> L23
        if (r8 != null) goto L7;
        r8 = this.zzi;     // Catch: Throwable -> L23
    L7:
        if (r1 != null) goto L9;
        r1 = new zzp(this, r5);     // Catch: Throwable -> L23
        r1.zzd(r6, r6, r7);     // Catch: Throwable -> L23
        r1.zze(r7, r8);     // Catch: Throwable -> L23
        this.zzb.put(r5, r1);     // Catch: Throwable -> L23
    L18:
        boolean r9 = r1.zzj();     // Catch: Throwable -> L23
        monitor-exit(r0);     // Catch: Throwable -> L23
        return r9;
    L9:
        this.zzd.removeMessages(0, r5);     // Catch: Throwable -> L23
        if (r1.zzh(r6) == true) goto L22;
        r1.zzd(r6, r6, r7);     // Catch: Throwable -> L23
        int r10 = r1.zza();     // Catch: Throwable -> L23
        if (r10 != 1) goto L14;
        r6.onServiceConnected(r1.zzb(), r1.zzc());     // Catch: Throwable -> L23
        goto L18
    L14:
        if (r10 != 2) goto L18;
        r1.zze(r7, r8);     // Catch: Throwable -> L23
        goto L18
    L22:
        throw new IllegalStateException("Trying to bind a GmsServiceConnection that was already connected before.  config=" + r5.toString());     // Catch: Throwable -> L23
    L23:
        th = move-exception;
        throw th;
    }

    final void zzi(@Nullable Executor r2) {
        HashMap r0 = this.zzb;
        monitor-enter(r0);
        this.zzi = r2;     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    final void zzj(Looper r4) {
        HashMap r0 = this.zzb;
        monitor-enter(r0);
        this.zzd = new com.google.android.gms.internal.common.zzi(r4, this.zze);     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }
}
