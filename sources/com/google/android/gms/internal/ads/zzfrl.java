package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import android.os.HandlerThread;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.BaseGmsClient;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
@VisibleForTesting
final class zzfrl implements BaseGmsClient.BaseConnectionCallbacks, BaseGmsClient.BaseOnConnectionFailedListener {

    @VisibleForTesting
    protected final zzfsp zza;
    private final String zzb;
    private final String zzc;
    private final LinkedBlockingQueue zzd;
    private final HandlerThread zze;

    public zzfrl(Context r7, String r8, String r9) {
        this.zzb = r8;
        this.zzc = r9;
        com.yy.base.taskexecutor.hook.b r10 = new com.yy.base.taskexecutor.hook.b("GassClient", "\u200bcom.google.android.gms.internal.ads.zzfrl", "com.google.android.gms.internal.ads.zzfrl#<init>");
        this.zze = r10;
        com.yy.base.taskexecutor.hook.f.h(r10, "\u200bcom.google.android.gms.internal.ads.zzfrl").start();
        zzfsp r11 = new zzfsp(r7, r10.getLooper(), this, this, 9200000);
        this.zza = r11;
        this.zzd = new LinkedBlockingQueue();
        r11.checkAvailabilityAndConnect();
    }

    @VisibleForTesting
    static zzaus zza() {
        zzatp r0 = zzaus.zza();
        r0.zzJ(32768);
        return (zzaus) r0.zzbn();
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient.BaseConnectionCallbacks
    public final void onConnected(Bundle r4) {
        zzfsu r5 = zzd();
        if (r5 != null) goto L14;
        return;
    L14:
        zzaus r6 = r5.zze(new zzfsq(this.zzb, this.zzc)).zza();     // Catch: Throwable -> L7
        this.zzd.put(r6);     // Catch: Throwable -> L7
    L7:
        this.zzd.put(zza());     // Catch: InterruptedException -> L13 Throwable -> L9
    L9:
        th = move-exception;
        zzc();
        this.zze.quit();
        throw th;
    L5:
        zzc();
        this.zze.quit();
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient.BaseOnConnectionFailedListener
    public final void onConnectionFailed(ConnectionResult r2) {
        this.zzd.put(zza());     // Catch: InterruptedException -> L4
        return;
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient.BaseConnectionCallbacks
    public final void onConnectionSuspended(int r2) {
        this.zzd.put(zza());     // Catch: InterruptedException -> L4
        return;
    }

    public final zzaus zzb(int r4) {
        zzaus r5 = (zzaus) this.zzd.poll(5000, TimeUnit.MILLISECONDS);     // Catch: InterruptedException -> L4
    L5:
        if (r5 == null) goto L7;
        return r5;
    L7:
        return zza();
    L4:
        r5 = null;
        goto L5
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
