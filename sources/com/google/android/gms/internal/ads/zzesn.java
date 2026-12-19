package com.google.android.gms.internal.ads;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.BatteryManager;
import android.os.Build;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzesn implements zzexw {
    private final zzgge zza;
    private final Context zzb;

    zzesn(zzgge r1, Context r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    @SuppressLint({"UnprotectedReceiver"})
    private final Intent zzd() {
        IntentFilter r0 = new IntentFilter("android.intent.action.BATTERY_CHANGED");
        zzbeg r1 = zzbep.zzkW;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r1)).booleanValue() == false) goto L8;
        if (Build.VERSION.SDK_INT < 33) goto L8;
        return com.android.billingclient.api.i1.a(this.zzb, null, r0, 4);
    L8:
        return this.zzb.registerReceiver(null, r0);
    }

    private static final boolean zze(Intent r3) {
        if (r3 == null) goto L12;
        int r4 = r3.getIntExtra("status", -1);
        if (r4 != 2) goto L7;
        return true;
    L7:
        if (r4 == 5) goto L13;
        return false;
    L13:
        return true;
    L12:
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzexw
    public final int zza() {
        return 14;
    }

    @Override // com.google.android.gms.internal.ads.zzexw
    @SuppressLint({"UnprotectedReceiver"})
    public final com.google.common.util.concurrent.m zzb() {
        Callable r0 = new zzesm(this);
        return this.zza.zzb(r0);
    }

    final /* synthetic */ zzeso zzc() throws Exception {
        zzbeg r0 = zzbep.zzlX;
        double r1 = -1.0d;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == false) goto L12;
        BatteryManager r2 = (BatteryManager) this.zzb.getSystemService("batterymanager");
        if (r2 == null) goto L8;
        r1 = ((double) r2.getIntProperty(4)) / 100.0d;
    L8:
        if (Build.VERSION.SDK_INT < 23) goto L11;
        if (r2 == null) goto L11;
        boolean r3 = n.a(r2);
    L17:
        return new zzeso(r1, r3);
    L11:
        r3 = zze(zzd());
        goto L17
    L12:
        Intent r4 = zzd();
        boolean r5 = zze(r4);
        if (r4 == null) goto L15;
        int r6 = r4.getIntExtra("level", -1);
        r1 = ((double) r6) / ((double) r4.getIntExtra("scale", -1));
    L15:
        r3 = r5;
        goto L17
    }
}
