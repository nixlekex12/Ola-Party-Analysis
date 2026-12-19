package com.google.android.gms.internal.ads;

import android.media.MediaCodec;
import android.media.MediaCodec$CryptoInfo$Pattern;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.applovin.impl.jx;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes3.dex */
@RequiresApi
final class zztf implements zztn {

    @GuardedBy
    private static final ArrayDeque zza = null;
    private static final Object zzb = null;
    private final MediaCodec zzc;
    private final HandlerThread zzd;
    private Handler zze;
    private final AtomicReference zzf;
    private final zzeu zzg;
    private boolean zzh;

    static {
        zza = new ArrayDeque();
        zzb = new Object();
    }

    public zztf(MediaCodec r3, HandlerThread r4) {
        zzeu r0 = new zzeu(zzer.zza);
        this.zzc = r3;
        this.zzd = r4;
        this.zzg = r0;
        this.zzf = new AtomicReference();
    }

    static /* bridge */ /* synthetic */ void zza(zztf r9, Message r10) {
        int r0 = r10.what;
        zzte r1 = null;
        if (r0 != 0) goto L5;
        zzte r11 = (zzte) r10.obj;
        int r3 = r11.zza;
        int r5 = r11.zzc;
        long r6 = r11.zze;
        int r8 = r11.zzf;
        r9.zzc.queueInputBuffer(r3, 0, r5, r6, r8);     // Catch: RuntimeException -> L31
    L33:
        r1 = r11;
    L34:
        if (r1 == null) goto L43;
        ArrayDeque r12 = zza;
        monitor-enter(r12);
        r12.add(r1);     // Catch: Throwable -> L40
        monitor-exit(r12);     // Catch: Throwable -> L40
        return;
    L40:
        th = move-exception;
        throw th;
    L43:
        return;
    L31:
        e = e;
    L32:
        zztc.zza(r9.zzf, null, e);
        goto L33
    L5:
        if (r0 != 1) goto L7;
        r11 = (zzte) r10.obj;
        int r4 = r11.zza;
        MediaCodec.CryptoInfo r7 = r11.zzd;
        long r13 = r11.zze;
        int r14 = r11.zzf;
        Object r2 = zzb;     // Catch: RuntimeException -> L26
        monitor-enter(r2);     // Catch: RuntimeException -> L26
        r9.zzc.queueSecureInputBuffer(r4, 0, r7, r13, r14);     // Catch: Throwable -> L23
        monitor-exit(r2);     // Catch: Throwable -> L23
    L23:
        th = move-exception;
        throw th;     // Catch: RuntimeException -> L26
    L26:
        e = e;
        goto L32
    L7:
        if (r0 != 2) goto L9;
        r9.zzg.zze();
        goto L34
    L9:
        if (r0 == 3) goto L11;
        zztc.zza(r9.zzf, null, new IllegalStateException(String.valueOf(r10.what)));
        goto L34
    L11:
        Bundle r15 = (Bundle) r10.obj;
        r9.zzc.setParameters(r15);     // Catch: RuntimeException -> L14
    L14:
        e = move-exception;
        zztc.zza(r9.zzf, null, e);
        goto L34
    }

    private static zzte zzi() {
        ArrayDeque r0 = zza;
        monitor-enter(r0);
    L12:
        th = move-exception;
        throw th;
    L5:
        if (r0.isEmpty() == false) goto L9;
        zzte r1 = new zzte();     // Catch: Throwable -> L12
        monitor-exit(r0);     // Catch: Throwable -> L12
        return r1;
    L9:
        zzte r2 = (zzte) r0.removeFirst();     // Catch: Throwable -> L12
        monitor-exit(r0);     // Catch: Throwable -> L12
        return r2;
    }

    @Nullable
    private static byte[] zzj(@Nullable byte[] r2, @Nullable byte[] r3) {
        if (r2 != null) goto L4;
        return r3;
    L4:
        if (r3 == null) goto L11;
        int r0 = r2.length;
        if (r3.length < r0) goto L11;
        System.arraycopy(r2, 0, r3, 0, r0);
        return r3;
    L11:
        return Arrays.copyOf(r2, r2.length);
    }

    @Nullable
    private static int[] zzk(@Nullable int[] r2, @Nullable int[] r3) {
        if (r2 != null) goto L4;
        return r3;
    L4:
        if (r3 == null) goto L11;
        int r0 = r2.length;
        if (r3.length < r0) goto L11;
        System.arraycopy(r2, 0, r3, 0, r0);
        return r3;
    L11:
        return Arrays.copyOf(r2, r2.length);
    }

    @Override // com.google.android.gms.internal.ads.zztn
    public final void zzb() {
        if (this.zzh == true) goto L14;
        return;
    L14:
        Handler r0 = this.zze;     // Catch: InterruptedException -> L10
        r0.getClass();
        r0.removeCallbacksAndMessages(null);     // Catch: InterruptedException -> L10
        this.zzg.zzc();     // Catch: InterruptedException -> L10
        Handler r1 = this.zze;     // Catch: InterruptedException -> L10
        r1.getClass();
        r1.obtainMessage(2).sendToTarget();     // Catch: InterruptedException -> L10
        this.zzg.zza();     // Catch: InterruptedException -> L10
        return;
    L10:
        e = move-exception;
        Thread.currentThread().interrupt();
        throw new IllegalStateException(e);
    }

    @Override // com.google.android.gms.internal.ads.zztn
    public final void zzc() {
        RuntimeException r0 = (RuntimeException) this.zzf.getAndSet(null);
        if (r0 != null) goto L5;
        return;
    L5:
        throw r0;
    }

    @Override // com.google.android.gms.internal.ads.zztn
    public final void zzd(int r8, int r9, int r10, long r11, int r13) {
        zzc();
        zzte r12 = zzi();
        r12.zza(r8, 0, r10, r11, r13);
        Handler r14 = this.zze;
        int r15 = zzgd.zza;
        r14.obtainMessage(0, r12).sendToTarget();
    }

    @Override // com.google.android.gms.internal.ads.zztn
    public final void zze(int r8, int r9, zzik r10, long r11, int r13) {
        zzc();
        zzte r12 = zzi();
        r12.zza(r8, 0, 0, r11, 0);
        MediaCodec.CryptoInfo r14 = r12.zzd;
        r14.numSubSamples = r10.zzf;
        r14.numBytesOfClearData = zzk(r10.zzd, r14.numBytesOfClearData);
        r14.numBytesOfEncryptedData = zzk(r10.zze, r14.numBytesOfEncryptedData);
        byte[] r15 = zzj(r10.zzb, r14.key);
        r15.getClass();
        r14.key = r15;
        byte[] r16 = zzj(r10.zza, r14.iv);
        r16.getClass();
        r14.iv = r16;
        r14.mode = r10.zzc;
        if (zzgd.zza < 24) goto L5;
        jx.a(r14, new MediaCodec$CryptoInfo$Pattern(r10.zzg, r10.zzh));
    L5:
        this.zze.obtainMessage(1, r12).sendToTarget();
    }

    @Override // com.google.android.gms.internal.ads.zztn
    public final void zzf(Bundle r3) {
        zzc();
        Handler r0 = this.zze;
        int r1 = zzgd.zza;
        r0.obtainMessage(3, r3).sendToTarget();
    }

    @Override // com.google.android.gms.internal.ads.zztn
    public final void zzg() {
        if (this.zzh == false) goto L5;
        zzb();
        this.zzd.quit();
    L5:
        this.zzh = false;
    }

    @Override // com.google.android.gms.internal.ads.zztn
    public final void zzh() {
        if (this.zzh == true) goto L6;
        com.yy.base.taskexecutor.hook.f.h(this.zzd, "\u200bcom.google.android.gms.internal.ads.zztf").start();
        this.zze = new zztd(this, this.zzd.getLooper());
        this.zzh = true;
        return;
    }
}
