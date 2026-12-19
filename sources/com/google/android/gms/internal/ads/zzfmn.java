package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.gms.ads.AdFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfmn implements Runnable {
    private final List zza;
    private final zzfmq zzb;
    private zzfmw zzc;
    private String zzd;
    private zzfnc zze;
    private String zzf;
    private zzfhe zzg;
    private com.google.android.gms.ads.internal.client.zze zzh;
    private Future zzi;

    zzfmn(zzfmq r2) {
        this.zza = new ArrayList();
        this.zzc = zzfmw.zza;
        this.zze = zzfnc.zzb;
        this.zzb = r2;
    }

    @Override // java.lang.Runnable
    public final synchronized void run() {
        monitor-enter(this);
        zzi();     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized zzfmn zza(zzfmc r4) {
        monitor-enter(this);
    L11:
        th = move-exception;
        throw th;
    L4:
        if (((Boolean) zzbgd.zzc.zze()).booleanValue() == false) goto L9;
        List r0 = this.zza;     // Catch: Throwable -> L11
        r4.zzk();     // Catch: Throwable -> L11
        r0.add(r4);     // Catch: Throwable -> L11
        Future r5 = this.zzi;     // Catch: Throwable -> L11
        if (r5 == null) goto L8;
        r5.cancel(false);     // Catch: Throwable -> L11
    L8:
        this.zzi = zzcci.zzd.schedule(this, ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zziN)).intValue(), TimeUnit.MILLISECONDS);     // Catch: Throwable -> L11
    L9:
        monitor-exit(this);
        return this;
    }

    public final synchronized zzfmn zzb(String r2) {
        monitor-enter(this);
    L10:
        th = move-exception;
        throw th;
    L4:
        if (((Boolean) zzbgd.zzc.zze()).booleanValue() == true) goto L6;
    L8:
        monitor-exit(this);
        return this;
    L6:
        if (zzfmm.zzf(r2) == false) goto L8;
        this.zzd = r2;     // Catch: Throwable -> L10
        goto L8
    }

    public final synchronized zzfmn zzc(com.google.android.gms.ads.internal.client.zze r2) {
        monitor-enter(this);
    L8:
        th = move-exception;
        throw th;
    L4:
        if (((Boolean) zzbgd.zzc.zze()).booleanValue() == false) goto L6;
        this.zzh = r2;     // Catch: Throwable -> L8
    L6:
        monitor-exit(this);
        return this;
    }

    public final synchronized zzfmn zzd(zzfmw r2) {
        monitor-enter(this);
    L8:
        th = move-exception;
        throw th;
    L4:
        if (((Boolean) zzbgd.zzc.zze()).booleanValue() == false) goto L6;
        this.zzc = r2;     // Catch: Throwable -> L8
    L6:
        monitor-exit(this);
        return this;
    }

    public final synchronized zzfmn zze(ArrayList r2) {
        monitor-enter(this);
    L41:
        th = move-exception;
        throw th;
    L4:
        if (((Boolean) zzbgd.zzc.zze()).booleanValue() == true) goto L6;
    L39:
        monitor-exit(this);
        return this;
    L6:
        if (r2.contains("banner") == false) goto L8;
    L37:
        zzfmw r3 = zzfmw.zzb;     // Catch: Throwable -> L41
    L28:
        this.zzc = r3;     // Catch: Throwable -> L41
        goto L39
    L8:
        if (r2.contains(AdFormat.BANNER.name()) == true) goto L37;
        if (r2.contains("interstitial") == false) goto L13;
    L36:
        r3 = zzfmw.zzc;     // Catch: Throwable -> L41
        goto L28
    L13:
        if (r2.contains(AdFormat.INTERSTITIAL.name()) == true) goto L36;
        if (r2.contains("native") == false) goto L18;
    L35:
        r3 = zzfmw.zzg;     // Catch: Throwable -> L41
        goto L28
    L18:
        if (r2.contains(AdFormat.NATIVE.name()) == true) goto L35;
        if (r2.contains("rewarded") == false) goto L23;
    L34:
        r3 = zzfmw.zzd;     // Catch: Throwable -> L41
        goto L28
    L23:
        if (r2.contains(AdFormat.REWARDED.name()) == true) goto L34;
        if (r2.contains("app_open_ad") == false) goto L30;
        r3 = zzfmw.zzf;     // Catch: Throwable -> L41
        goto L28
    L30:
        if (r2.contains("rewarded_interstitial") == false) goto L32;
    L33:
        r3 = zzfmw.zze;     // Catch: Throwable -> L41
        goto L28
    L32:
        if (r2.contains(AdFormat.REWARDED_INTERSTITIAL.name()) == false) goto L39;
        goto L33
    }

    public final synchronized zzfmn zzf(String r2) {
        monitor-enter(this);
    L8:
        th = move-exception;
        throw th;
    L4:
        if (((Boolean) zzbgd.zzc.zze()).booleanValue() == false) goto L6;
        this.zzf = r2;     // Catch: Throwable -> L8
    L6:
        monitor-exit(this);
        return this;
    }

    public final synchronized zzfmn zzg(Bundle r2) {
        monitor-enter(this);
    L8:
        th = move-exception;
        throw th;
    L4:
        if (((Boolean) zzbgd.zzc.zze()).booleanValue() == false) goto L6;
        this.zze = com.google.android.gms.ads.nonagon.signalgeneration.zzp.zza(r2);     // Catch: Throwable -> L8
    L6:
        monitor-exit(this);
        return this;
    }

    public final synchronized zzfmn zzh(zzfhe r2) {
        monitor-enter(this);
    L8:
        th = move-exception;
        throw th;
    L4:
        if (((Boolean) zzbgd.zzc.zze()).booleanValue() == false) goto L6;
        this.zzg = r2;     // Catch: Throwable -> L8
    L6:
        monitor-exit(this);
        return this;
    }

    public final synchronized void zzi() {
        monitor-enter(this);
    L34:
        th = move-exception;
        throw th;
    L4:
        if (((Boolean) zzbgd.zzc.zze()).booleanValue() == true) goto L7;
        monitor-exit(this);
        return;
    L7:
        Future r0 = this.zzi;     // Catch: Throwable -> L34
        if (r0 == null) goto L10;
        r0.cancel(false);     // Catch: Throwable -> L34
    L10:
        Iterator r1 = this.zza.iterator();     // Catch: Throwable -> L34
    L12:
        if (r1.hasNext() == false) goto L31;
        zzfmc r2 = (zzfmc) r1.next();     // Catch: Throwable -> L34
        zzfmw r3 = this.zzc;     // Catch: Throwable -> L34
        if (r3 == zzfmw.zza) goto L17;
        r2.zzd(r3);     // Catch: Throwable -> L34
    L17:
        if (TextUtils.isEmpty(this.zzd) == true) goto L20;
        r2.zzf(this.zzd);     // Catch: Throwable -> L34
    L20:
        if (TextUtils.isEmpty(this.zzf) == false) goto L22;
    L24:
        zzfhe r4 = this.zzg;     // Catch: Throwable -> L34
        if (r4 == null) goto L27;
        r2.zzb(r4);     // Catch: Throwable -> L34
    L30:
        r2.zzg(this.zze);     // Catch: Throwable -> L34
        this.zzb.zzb(r2.zzn());     // Catch: Throwable -> L34
        goto L12
    L27:
        com.google.android.gms.ads.internal.client.zze r5 = this.zzh;     // Catch: Throwable -> L34
        if (r5 == null) goto L30;
        r2.zza(r5);     // Catch: Throwable -> L34
        goto L30
    L22:
        if (r2.zzm() == true) goto L24;
        r2.zze(this.zzf);     // Catch: Throwable -> L34
        goto L24
    L31:
        this.zza.clear();     // Catch: Throwable -> L34
        monitor-exit(this);
    }
}
