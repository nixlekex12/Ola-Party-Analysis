package com.google.android.gms.ads.internal.util;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import com.android.billingclient.api.i1;
import com.google.android.gms.internal.ads.zzbeg;
import com.google.android.gms.internal.ads.zzbep;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class zzcm {
    private final BroadcastReceiver zza;
    private final Map zzb;
    private boolean zzc;
    private boolean zzd;
    private Context zze;

    public zzcm() {
        this.zzb = new WeakHashMap();
        this.zza = new zzcl(this);
    }

    static /* bridge */ /* synthetic */ void zza(zzcm r0, Context r1, Intent r2) {
        r0.zze(r1, r2);
    }

    private final synchronized void zze(Context r6, Intent r7) {
        monitor-enter(this);
        ArrayList r0 = new ArrayList();     // Catch: Throwable -> L15
        Iterator r1 = this.zzb.entrySet().iterator();     // Catch: Throwable -> L15
    L5:
        if (r1.hasNext() == false) goto L9;
        Map.Entry r2 = (Map.Entry) r1.next();     // Catch: Throwable -> L15
        if (((IntentFilter) r2.getValue()).hasAction(r7.getAction()) == false) goto L5;
        r0.add((BroadcastReceiver) r2.getKey());     // Catch: Throwable -> L15
        goto L5
    L9:
        int r3 = r0.size();     // Catch: Throwable -> L15
        int r4 = 0;
    L10:
        if (r4 >= r3) goto L13;
        ((BroadcastReceiver) r0.get(r4)).onReceive(r6, r7);     // Catch: Throwable -> L15
        r4 = r4 + 1;
        goto L10
    L13:
        monitor-exit(this);
        return;
    L15:
        th = move-exception;
        throw th;
    }

    @SuppressLint({"UnprotectedReceiver"})
    public final synchronized void zzb(Context r4) {
        monitor-enter(this);
    L19:
        th = move-exception;
        throw th;
    L4:
        if (this.zzc == false) goto L7;
        monitor-exit(this);
        return;
    L7:
        Context r0 = r4.getApplicationContext();     // Catch: Throwable -> L19
        this.zze = r0;     // Catch: Throwable -> L19
        if (r0 != null) goto L10;
        this.zze = r4;     // Catch: Throwable -> L19
    L10:
        zzbep.zza(this.zze);     // Catch: Throwable -> L19
        zzbeg r5 = zzbep.zzdP;     // Catch: Throwable -> L19
        this.zzd = ((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r5)).booleanValue();     // Catch: Throwable -> L19
        IntentFilter r6 = new IntentFilter();     // Catch: Throwable -> L19
        r6.addAction("android.intent.action.SCREEN_ON");     // Catch: Throwable -> L19
        r6.addAction("android.intent.action.SCREEN_OFF");     // Catch: Throwable -> L19
        r6.addAction("android.intent.action.USER_PRESENT");     // Catch: Throwable -> L19
        zzbeg r1 = zzbep.zzkW;     // Catch: Throwable -> L19
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r1)).booleanValue() == true) goto L13;
    L15:
        this.zze.registerReceiver(this.zza, r6);     // Catch: Throwable -> L19
    L16:
        this.zzc = true;     // Catch: Throwable -> L19
        monitor-exit(this);
        return;
    L13:
        if (Build.VERSION.SDK_INT < 33) goto L15;
        i1.a(this.zze, this.zza, r6, 4);     // Catch: Throwable -> L19
        goto L16
    }

    @SuppressLint({"UnprotectedReceiver"})
    public final synchronized void zzc(Context r3, BroadcastReceiver r4, IntentFilter r5) {
        monitor-enter(this);
    L18:
        th = move-exception;
        throw th;
    L4:
        if (this.zzd == false) goto L8;
        this.zzb.put(r4, r5);     // Catch: Throwable -> L18
        monitor-exit(this);
        return;
    L8:
        zzbep.zza(r3);     // Catch: Throwable -> L18
        zzbeg r0 = zzbep.zzkW;     // Catch: Throwable -> L18
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == true) goto L11;
    L15:
        r3.registerReceiver(r4, r5);     // Catch: Throwable -> L18
        monitor-exit(this);
        return;
    L11:
        if (Build.VERSION.SDK_INT < 33) goto L15;
        i1.a(r3, r4, r5, 4);     // Catch: Throwable -> L18
        monitor-exit(this);
    }

    public final synchronized void zzd(Context r2, BroadcastReceiver r3) {
        monitor-enter(this);
    L11:
        th = move-exception;
        throw th;
    L4:
        if (this.zzd == false) goto L8;
        this.zzb.remove(r3);     // Catch: Throwable -> L11
        monitor-exit(this);
        return;
    L8:
        r2.unregisterReceiver(r3);     // Catch: Throwable -> L11
        monitor-exit(this);
    }
}
