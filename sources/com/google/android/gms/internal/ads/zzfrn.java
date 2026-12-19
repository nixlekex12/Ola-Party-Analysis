package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import android.os.HandlerThread;
import androidx.annotation.VisibleForTesting;
import com.facebook.ads.AdError;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.BaseGmsClient;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
@VisibleForTesting
final class zzfrn implements BaseGmsClient.BaseConnectionCallbacks, BaseGmsClient.BaseOnConnectionFailedListener {

    @VisibleForTesting
    protected final zzfsp zza;
    private final String zzb;
    private final String zzc;
    private final zzazw zzd;
    private final LinkedBlockingQueue zze;
    private final HandlerThread zzf;
    private final zzfre zzg;
    private final long zzh;

    public zzfrn(Context r7, int r8, zzazw r9, String r10, String r11, String r12, zzfre r13) {
        this.zzb = r10;
        this.zzd = r9;
        this.zzc = r11;
        this.zzg = r13;
        com.yy.base.taskexecutor.hook.b r14 = new com.yy.base.taskexecutor.hook.b("GassDGClient", "\u200bcom.google.android.gms.internal.ads.zzfrn", "com.google.android.gms.internal.ads.zzfrn#<init>");
        this.zzf = r14;
        com.yy.base.taskexecutor.hook.f.h(r14, "\u200bcom.google.android.gms.internal.ads.zzfrn").start();
        this.zzh = System.currentTimeMillis();
        zzfsp r15 = new zzfsp(r7, r14.getLooper(), this, this, 19621000);
        this.zza = r15;
        this.zze = new LinkedBlockingQueue();
        r15.checkAvailabilityAndConnect();
    }

    @VisibleForTesting
    static zzftb zza() {
        return new zzftb(null, 1);
    }

    private final void zze(int r3, long r4, Exception r6) {
        long r0 = System.currentTimeMillis() - r4;
        this.zzg.zzc(r3, r0, r6);
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient.BaseConnectionCallbacks
    public final void onConnected(Bundle r6) {
        zzfsu r7 = zzd();
        if (r7 != null) goto L16;
        return;
    L16:
        zzftb r8 = r7.zzf(new zzfsz(1, this.zzd, this.zzb, this.zzc));     // Catch: Throwable -> L7
        zze(5011, this.zzh, null);     // Catch: Throwable -> L7
        this.zze.put(r8);     // Catch: Throwable -> L7
    L5:
        zzc();
        this.zzf.quit();
        return;
    L7:
        th = move-exception;
        Exception r0 = new Exception(th);     // Catch: Throwable -> L10
        zze(2010, this.zzh, r0);     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        zzc();
        this.zzf.quit();
        throw th;
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient.BaseOnConnectionFailedListener
    public final void onConnectionFailed(ConnectionResult r4) {
        zze(4012, this.zzh, null);     // Catch: InterruptedException -> L4
        this.zze.put(zza());     // Catch: InterruptedException -> L4
        return;
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient.BaseConnectionCallbacks
    public final void onConnectionSuspended(int r4) {
        zze(4011, this.zzh, null);     // Catch: InterruptedException -> L4
        this.zze.put(zza());     // Catch: InterruptedException -> L4
        return;
    }

    public final zzftb zzb(int r5) {
        zzftb r0 = (zzftb) this.zze.poll(50000, TimeUnit.MILLISECONDS);     // Catch: InterruptedException -> L5
    L7:
        zze(3004, this.zzh, null);
        if (r0 != null) goto L10;
    L14:
        if (r0 == null) goto L16;
        return r0;
    L16:
        return zza();
    L10:
        if (r0.zzc != 7) goto L12;
        zzatc r6 = zzatc.zzc;
    L13:
        zzfre.zzg(r6);
        goto L14
    L12:
        r6 = zzatc.zzb;
    L5:
        e = move-exception;
        zze(AdError.INTERSTITIAL_AD_TIMEOUT, this.zzh, e);
        r0 = null;
        goto L7
    }

    public final void zzc() {
        zzfsp r0 = this.zza;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.isConnected() == false) goto L7;
    L8:
        this.zza.disconnect();
        return;
    L7:
        if (this.zza.isConnecting() == true) goto L8;
    }

    protected final zzfsu zzd() {
        return this.zza.zzp();
    L4:
        return null;
    }
}
