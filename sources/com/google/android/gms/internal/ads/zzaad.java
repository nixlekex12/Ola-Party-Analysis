package com.google.android.gms.internal.ads;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.os.Trace;
import androidx.annotation.Nullable;
import com.inmobi.commons.core.configs.AdConfig;
import java.io.IOException;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes3.dex */
@SuppressLint({"HandlerLeak"})
final class zzaad extends Handler implements Runnable {
    final /* synthetic */ zzaai zza;
    private final zzaae zzb;
    private final long zzc;

    @Nullable
    private zzaaa zzd;

    @Nullable
    private IOException zze;
    private int zzf;

    @Nullable
    private Thread zzg;
    private boolean zzh;
    private volatile boolean zzi;

    public zzaad(zzaai r1, Looper r2, zzaae r3, zzaaa r4, int r5, long r6) {
        this.zza = r1;
        super(r2);
        this.zzb = r3;
        this.zzd = r4;
        this.zzc = r6;
    }

    private final void zzd() {
        this.zze = null;
        zzaai r0 = this.zza;
        ExecutorService r1 = zzaai.zzd(r0);
        zzaad r2 = zzaai.zzc(r0);
        r2.getClass();
        r1.execute(r2);
    }

    @Override // android.os.Handler
    public final void handleMessage(Message r13) {
        if (this.zzi == true) goto L45;
        int r0 = r13.what;
        if (r0 != 0) goto L10;
        zzd();
        return;
    L10:
        if (r0 == 3) goto L41;
        zzaai.zze(this.zza, null);
        long r2 = this.zzc;
        long r6 = SystemClock.elapsedRealtime();
        long r8 = r6 - r2;
        zzaaa r4 = this.zzd;
        r4.getClass();
        if (this.zzh == false) goto L15;
        r4.zzJ(this.zzb, r6, r8, false);
        return;
    L15:
        int r1 = r13.what;
        if (r1 != 1) goto L18;
        r4.zzK(this.zzb, r6, r8);     // Catch: RuntimeException -> L37
        return;
    L37:
        e = move-exception;
        zzfk.zzd("LoadTask", "Unexpected exception handling load completed", e);
        zzaai.zzf(this.zza, new zzaah(e));
        return;
    L18:
        if (r1 != 2) goto L46;
        IOException r10 = (IOException) r13.obj;
        this.zze = r10;
        int r11 = this.zzf + 1;
        this.zzf = r11;
        zzaac r14 = r4.zzu(this.zzb, r6, r8, r10, r11);
        if (zzaac.zza(r14) != 3) goto L25;
        zzaai.zzf(this.zza, this.zze);
        return;
    L25:
        if (zzaac.zza(r14) != 2) goto L27;
        return;
    L27:
        if (zzaac.zza(r14) != 1) goto L30;
        this.zzf = 1;
    L30:
        if (zzaac.zzb(r14) == (-9223372036854775807L)) goto L32;
        long r3 = zzaac.zzb(r14);
    L33:
        zzc(r3);
        return;
    L32:
        r3 = Math.min((this.zzf - 1) * 1000, AdConfig.DEFAULT_AD_QUALITY_RETRY_INTERVAL);
        goto L33
    L46:
        return;
    L41:
        throw ((Error) r13.obj);
    }

    @Override // java.lang.Runnable
    public final void run() {
        monitor-enter(this);     // Catch: Error -> L27 OutOfMemoryError -> L32 Exception -> L39 IOException -> L43
        boolean r1 = !this.zzh;     // Catch: Throwable -> L24
        this.zzg = Thread.currentThread();     // Catch: Throwable -> L24
        monitor-exit(this);     // Catch: Throwable -> L24
        if (r1 == false) goto L13;
        Trace.beginSection("load:" + this.zzb.getClass().getSimpleName());     // Catch: Error -> L27 OutOfMemoryError -> L32 Exception -> L39 IOException -> L43
        this.zzb.zzh();     // Catch: Throwable -> L10
        Trace.endSection();     // Catch: Error -> L27 OutOfMemoryError -> L32 Exception -> L39 IOException -> L43
    L10:
        th = move-exception;
        Trace.endSection();     // Catch: Error -> L27 OutOfMemoryError -> L32 Exception -> L39 IOException -> L43
        throw th;     // Catch: Error -> L27 OutOfMemoryError -> L32 Exception -> L39 IOException -> L43
    L13:
        monitor-enter(this);     // Catch: Error -> L27 OutOfMemoryError -> L32 Exception -> L39 IOException -> L43
        this.zzg = null;     // Catch: Throwable -> L21
        Thread.interrupted();     // Catch: Throwable -> L21
        monitor-exit(this);     // Catch: Throwable -> L21
        if (this.zzi == true) goto L47;
        sendEmptyMessage(1);     // Catch: Error -> L27 OutOfMemoryError -> L32 Exception -> L39 IOException -> L43
        return;
    L47:
        return;
    L21:
        th = move-exception;
        throw th;     // Catch: Error -> L27 OutOfMemoryError -> L32 Exception -> L39 IOException -> L43
    L24:
        th = move-exception;
        throw th;     // Catch: Error -> L27 OutOfMemoryError -> L32 Exception -> L39 IOException -> L43
    L43:
        e = move-exception;
        if (this.zzi == true) goto L57;
        Message r0 = obtainMessage(2, e);
    L37:
        r0.sendToTarget();
        return;
    L57:
        return;
    L32:
        e = move-exception;
        if (this.zzi == true) goto L55;
        zzfk.zzd("LoadTask", "OutOfMemory error loading stream", e);
        Object r2 = new zzaah(e);
    L36:
        r0 = obtainMessage(2, r2);
        goto L37
    L55:
        return;
    L27:
        e = move-exception;
        if (this.zzi == true) goto L31;
        zzfk.zzd("LoadTask", "Unexpected error loading stream", e);
        obtainMessage(3, e).sendToTarget();
    L31:
        throw e;
    L39:
        e = move-exception;
        if (this.zzi == true) goto L56;
        zzfk.zzd("LoadTask", "Unexpected exception loading stream", e);
        r2 = new zzaah(e);
        goto L36
    }

    public final void zza(boolean r9) {
        this.zzi = r9;
        this.zze = null;
        if (hasMessages(0) == false) goto L7;
        this.zzh = true;
        removeMessages(0);
        if (r9 == true) goto L12;
        sendEmptyMessage(1);
    L12:
        if (r9 == false) goto L20;
        zzaai.zze(this.zza, null);
        long r3 = SystemClock.elapsedRealtime();
        zzaaa r1 = this.zzd;
        r1.getClass();
        r1.zzJ(this.zzb, r3, r3 - this.zzc, true);
        this.zzd = null;
        return;
    L20:
        return;
    L7:
        monitor-enter(this);
        this.zzh = true;     // Catch: Throwable -> L15
        this.zzb.zzg();     // Catch: Throwable -> L15
        Thread r2 = this.zzg;     // Catch: Throwable -> L15
        if (r2 == null) goto L11;
        r2.interrupt();     // Catch: Throwable -> L15
    L11:
        monitor-exit(this);     // Catch: Throwable -> L15
    L15:
        th = move-exception;
        throw th;
    }

    public final void zzb(int r3) throws IOException {
        IOException r0 = this.zze;
        if (r0 != null) goto L5;
        return;
    L5:
        if (this.zzf <= r3) goto L9;
        throw r0;
    }

    public final void zzc(long r5) {
        if (zzaai.zzc(this.zza) != null) goto L5;
        boolean r0 = true;
    L6:
        zzeq.zzf(r0);
        zzaai.zze(this.zza, this);
        if (r5 <= 0) goto L10;
        sendEmptyMessageDelayed(0, r5);
        return;
    L10:
        zzd();
        return;
    L5:
        r0 = false;
        goto L6
    }
}
