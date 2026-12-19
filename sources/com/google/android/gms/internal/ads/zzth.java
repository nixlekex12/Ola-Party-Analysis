package com.google.android.gms.internal.ads;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.HandlerThread;
import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.applovin.impl.yx;
import java.util.ArrayDeque;

/* JADX INFO: loaded from: classes3.dex */
@RequiresApi
final class zzth extends MediaCodec.Callback {
    private final Object zza;
    private final HandlerThread zzb;
    private Handler zzc;

    @GuardedBy
    private final androidx.collection.c zzd;

    @GuardedBy
    private final androidx.collection.c zze;

    @GuardedBy
    private final ArrayDeque zzf;

    @GuardedBy
    private final ArrayDeque zzg;

    @Nullable
    @GuardedBy
    private MediaFormat zzh;

    @Nullable
    @GuardedBy
    private MediaFormat zzi;

    @Nullable
    @GuardedBy
    private MediaCodec.CodecException zzj;

    @Nullable
    @GuardedBy
    private MediaCodec.CryptoException zzk;

    @GuardedBy
    private long zzl;

    @GuardedBy
    private boolean zzm;

    @Nullable
    @GuardedBy
    private IllegalStateException zzn;

    zzth(HandlerThread r2) {
        this.zza = new Object();
        this.zzb = r2;
        this.zzd = new androidx.collection.c();
        this.zze = new androidx.collection.c();
        this.zzf = new ArrayDeque();
        this.zzg = new ArrayDeque();
    }

    public static /* synthetic */ void zzd(zzth r6) {
        Object r0 = r6.zza;
        monitor-enter(r0);
    L25:
        th = move-exception;
        throw th;
    L5:
        if (r6.zzm == false) goto L8;
        monitor-exit(r0);     // Catch: Throwable -> L25
        return;
    L8:
        long r1 = r6.zzl - 1;     // Catch: Throwable -> L25
        r6.zzl = r1;     // Catch: Throwable -> L25
        if (r1 <= 0) goto L12;
        monitor-exit(r0);     // Catch: Throwable -> L25
        return;
    L12:
        if (r1 >= 0) goto L22;
        IllegalStateException r2 = new IllegalStateException();     // Catch: Throwable -> L25
        Object r3 = r6.zza;     // Catch: Throwable -> L25
        monitor-enter(r3);     // Catch: Throwable -> L25
        r6.zzn = r2;     // Catch: Throwable -> L19
        monitor-exit(r3);     // Catch: Throwable -> L19
        monitor-exit(r0);     // Catch: Throwable -> L25
        return;
    L19:
        th = move-exception;
        throw th;     // Catch: Throwable -> L25
    L22:
        r6.zzi();     // Catch: Throwable -> L25
        monitor-exit(r0);     // Catch: Throwable -> L25
    }

    @GuardedBy
    private final void zzh(MediaFormat r3) {
        this.zze.a(-2);
        this.zzg.add(r3);
    }

    @GuardedBy
    private final void zzi() {
        if (this.zzg.isEmpty() == true) goto L5;
        this.zzi = (MediaFormat) this.zzg.getLast();
    L5:
        this.zzd.b();
        this.zze.b();
        this.zzf.clear();
        this.zzg.clear();
    }

    @GuardedBy
    private final void zzj() {
        IllegalStateException r0 = this.zzn;
        if (r0 != null) goto L13;
        MediaCodec.CodecException r1 = this.zzj;
        if (r1 != null) goto L11;
        MediaCodec.CryptoException r2 = this.zzk;
        if (r2 != null) goto L9;
        return;
    L9:
        this.zzk = null;
        throw r2;
    L11:
        this.zzj = null;
        throw r1;
    L13:
        this.zzn = null;
        throw r0;
    }

    @GuardedBy
    private final boolean zzk() {
        if (this.zzl <= 0) goto L5;
        return true;
    L5:
        if (this.zzm == true) goto L11;
        return false;
    L11:
        return true;
    }

    @Override // android.media.MediaCodec.Callback
    public final void onCryptoError(MediaCodec r1, MediaCodec.CryptoException r2) {
        Object r3 = this.zza;
        monitor-enter(r3);
        this.zzk = r2;     // Catch: Throwable -> L7
        monitor-exit(r3);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // android.media.MediaCodec.Callback
    public final void onError(MediaCodec r1, MediaCodec.CodecException r2) {
        Object r3 = this.zza;
        monitor-enter(r3);
        this.zzj = r2;     // Catch: Throwable -> L7
        monitor-exit(r3);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // android.media.MediaCodec.Callback
    public final void onInputBufferAvailable(MediaCodec r2, int r3) {
        Object r4 = this.zza;
        monitor-enter(r4);
        this.zzd.a(r3);     // Catch: Throwable -> L7
        monitor-exit(r4);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // android.media.MediaCodec.Callback
    public final void onOutputBufferAvailable(MediaCodec r2, int r3, MediaCodec.BufferInfo r4) {
        Object r5 = this.zza;
        monitor-enter(r5);
        MediaFormat r0 = this.zzi;     // Catch: Throwable -> L10
        if (r0 == null) goto L7;
        zzh(r0);     // Catch: Throwable -> L10
        this.zzi = null;     // Catch: Throwable -> L10
    L7:
        this.zze.a(r3);     // Catch: Throwable -> L10
        this.zzf.add(r4);     // Catch: Throwable -> L10
        monitor-exit(r5);     // Catch: Throwable -> L10
        return;
    L10:
        th = move-exception;
        throw th;
    }

    @Override // android.media.MediaCodec.Callback
    public final void onOutputFormatChanged(MediaCodec r1, MediaFormat r2) {
        Object r3 = this.zza;
        monitor-enter(r3);
        zzh(r2);     // Catch: Throwable -> L7
        this.zzi = null;     // Catch: Throwable -> L7
        monitor-exit(r3);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public final int zza() {
        Object r0 = this.zza;
        monitor-enter(r0);
        zzj();     // Catch: Throwable -> L14
        int r2 = -1;
        if (zzk() == false) goto L9;
        monitor-exit(r0);     // Catch: Throwable -> L14
        return -1;
    L9:
        if (this.zzd.d() == true) goto L12;
        r2 = this.zzd.e();     // Catch: Throwable -> L14
    L12:
        monitor-exit(r0);     // Catch: Throwable -> L14
        return r2;
    L14:
        th = move-exception;
        throw th;
    }

    public final int zzb(MediaCodec.BufferInfo r10) {
        Object r0 = this.zza;
        monitor-enter(r0);
        zzj();     // Catch: Throwable -> L19
        if (zzk() == false) goto L9;
        monitor-exit(r0);     // Catch: Throwable -> L19
        return -1;
    L9:
        if (this.zze.d() == false) goto L12;
        monitor-exit(r0);     // Catch: Throwable -> L19
        return -1;
    L12:
        int r1 = this.zze.e();     // Catch: Throwable -> L19
        if (r1 < 0) goto L15;
        zzeq.zzb(this.zzh);     // Catch: Throwable -> L19
        MediaCodec.BufferInfo r2 = (MediaCodec.BufferInfo) this.zzf.remove();     // Catch: Throwable -> L19
        r10.set(r2.offset, r2.size, r2.presentationTimeUs, r2.flags);     // Catch: Throwable -> L19
    L17:
        monitor-exit(r0);     // Catch: Throwable -> L19
        return r1;
    L15:
        if (r1 != (-2)) goto L17;
        this.zzh = (MediaFormat) this.zzg.remove();     // Catch: Throwable -> L19
        r1 = -2;
    L19:
        th = move-exception;
        throw th;
    }

    public final MediaFormat zzc() {
        Object r0 = this.zza;
        monitor-enter(r0);
        MediaFormat r1 = this.zzh;     // Catch: Throwable -> L10
        if (r1 == null) goto L9;
        monitor-exit(r0);     // Catch: Throwable -> L10
        return r1;
    L9:
        throw new IllegalStateException();     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        throw th;
    }

    public final void zze() {
        Object r0 = this.zza;
        monitor-enter(r0);
        this.zzl++;     // Catch: Throwable -> L7
        Handler r1 = this.zzc;     // Catch: Throwable -> L7
        int r2 = zzgd.zza;     // Catch: Throwable -> L7
        r1.post(new zztg(this));     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public final void zzf(MediaCodec r3) {
        if (this.zzc != null) goto L5;
        boolean r0 = true;
    L6:
        zzeq.zzf(r0);
        com.yy.base.taskexecutor.hook.f.h(this.zzb, "\u200bcom.google.android.gms.internal.ads.zzth").start();
        Handler r1 = new Handler(this.zzb.getLooper());
        yx.a(r3, this, r1);
        this.zzc = r1;
        return;
    L5:
        r0 = false;
        goto L6
    }

    public final void zzg() {
        Object r0 = this.zza;
        monitor-enter(r0);
        this.zzm = true;     // Catch: Throwable -> L8
        this.zzb.quit();     // Catch: Throwable -> L8
        zzi();     // Catch: Throwable -> L8
        monitor-exit(r0);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        throw th;
    }
}
