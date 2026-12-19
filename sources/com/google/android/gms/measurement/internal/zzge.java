package com.google.android.gms.measurement.internal;

import android.os.Process;
import androidx.annotation.GuardedBy;
import com.google.android.gms.common.internal.Preconditions;
import com.inmobi.commons.core.configs.CrashConfig;
import com.yy.base.taskexecutor.hook.f;
import java.util.concurrent.BlockingQueue;

/* JADX INFO: loaded from: classes3.dex */
final class zzge extends Thread {
    final /* synthetic */ zzgf zza;
    private final Object zzb;
    private final BlockingQueue zzc;

    @GuardedBy
    private boolean zzd;

    public zzge(zzgf r2, String r3, BlockingQueue r4) {
        this.zza = r2;
        super("\u200bcom.google.android.gms.measurement.internal.zzge");
        Preconditions.checkNotNull(r3);
        Preconditions.checkNotNull(r4);
        this.zzb = new Object();
        this.zzc = r4;
        setName(f.f(r3, "\u200bcom.google.android.gms.measurement.internal.zzge"));
    }

    private final void zzb() {
        Object r0 = zzgf.zzc(this.zza);
        monitor-enter(r0);
    L16:
        th = move-exception;
        throw th;
    L5:
        if (this.zzd == true) goto L14;
        zzgf.zzj(this.zza).release();     // Catch: Throwable -> L16
        zzgf.zzc(this.zza).notifyAll();     // Catch: Throwable -> L16
        zzgf r1 = this.zza;     // Catch: Throwable -> L16
        if (this != zzgf.zzb(r1)) goto L10;
        zzgf.zzm(r1, null);     // Catch: Throwable -> L16
    L13:
        this.zzd = true;     // Catch: Throwable -> L16
        goto L14
    L10:
        if (this != zzgf.zza(r1)) goto L12;
        zzgf.zzl(r1, null);     // Catch: Throwable -> L16
        goto L13
    L12:
        r1.zzs.zzaz().zzd().zza("Current scheduler thread is neither worker nor network");     // Catch: Throwable -> L16
    L14:
        monitor-exit(r0);     // Catch: Throwable -> L16
    }

    private final void zzc(InterruptedException r4) {
        this.zza.zzs.zzaz().zzk().zzb(String.valueOf(getName()).concat(" was interrupted"), r4);
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        boolean r1 = false;
    L3:
        if (r1 == false) goto L48;
        int r2 = Process.getThreadPriority(Process.myTid());     // Catch: Throwable -> L44
    L9:
        zzgd r3 = (zzgd) this.zzc.poll();     // Catch: Throwable -> L44
        if (r3 != null) goto L12;
        Object r4 = this.zzb;     // Catch: Throwable -> L44
        monitor-enter(r4);     // Catch: Throwable -> L44
        if (this.zzc.peek() != null) goto L25;
        zzgf.zzr(this.zza);     // Catch: Throwable -> L41
        this.zzb.wait(CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL);     // Catch: InterruptedException -> L23 Throwable -> L41
    L23:
        e = move-exception;
        zzc(e);     // Catch: Throwable -> L41
    L25:
        monitor-exit(r4);     // Catch: Throwable -> L41
        Object r5 = zzgf.zzc(this.zza);     // Catch: Throwable -> L44
        monitor-enter(r5);     // Catch: Throwable -> L44
    L38:
        th = move-exception;
        throw th;     // Catch: Throwable -> L44
    L29:
        if (this.zzc.peek() == null) goto L31;
        monitor-exit(r5);     // Catch: Throwable -> L38
        goto L9
    L31:
        if (this.zza.zzs.zzf().zzs(null, zzel.zzaf) == false) goto L33;
        zzb();     // Catch: Throwable -> L38
    L33:
        monitor-exit(r5);     // Catch: Throwable -> L38
        zzb();
        return;
    L41:
        th = move-exception;
        throw th;     // Catch: Throwable -> L44
    L12:
        if (true == r3.zza) goto L14;
        int r6 = 10;
    L15:
        Process.setThreadPriority(r6);     // Catch: Throwable -> L44
        r3.run();     // Catch: Throwable -> L44
        goto L9
    L14:
        r6 = r2;
    L44:
        th = move-exception;
        zzb();
        throw th;
    L48:
        zzgf.zzj(this.zza).acquire();     // Catch: InterruptedException -> L6
        r1 = true;
    L6:
        e = move-exception;
        zzc(e);
        goto L3
    }

    public final void zza() {
        Object r0 = this.zzb;
        monitor-enter(r0);
        this.zzb.notifyAll();     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }
}
