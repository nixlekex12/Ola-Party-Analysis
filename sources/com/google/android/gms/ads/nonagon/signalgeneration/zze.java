package com.google.android.gms.ads.nonagon.signalgeneration;

import android.content.Context;
import android.os.Bundle;
import android.util.Pair;
import android.webkit.CookieManager;
import android.webkit.WebView;
import com.google.ads.mediation.admob.AdMobAdapter;
import com.google.android.gms.ads.AdFormat;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.query.QueryInfo;
import com.google.android.gms.ads.query.QueryInfoGenerationCallback;
import com.google.android.gms.internal.ads.zzbeg;
import com.google.android.gms.internal.ads.zzbep;
import com.google.android.gms.internal.ads.zzcci;
import com.google.android.gms.internal.ads.zzdvh;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public final class zze {
    private final Map zza;
    private final Map zzb;
    private final Context zzc;
    private final zzdvh zzd;
    private final ExecutorService zze;

    zze(Context r2, zzdvh r3, ExecutorService r4) {
        this.zza = new HashMap();
        this.zzb = new HashMap();
        this.zzc = r2;
        this.zzd = r3;
        this.zze = r4;
    }

    private final void zzh(final boolean r4) {
        Map r0 = this.zzb;
        Boolean r1 = Boolean.valueOf(r4);
        if (r0.containsKey(r1) == true) goto L6;
        this.zzb.put(r1, new ArrayList());
        this.zze.submit(new zzc(this, r4));
        return;
    }

    private final void zzi(zzg r12, Pair r13, boolean r14) {
        r12.zzd();
        QueryInfo r0 = r12.zzb();
        if (r0 == null) goto L5;
        ((QueryInfoGenerationCallback) r13.first).onSuccess(r0);
    L6:
        zzdvh r1 = this.zzd;
        Pair[] r2 = new Pair[7];
        boolean r3 = false;
        r2[0] = new Pair("se", "query_g");
        r2[1] = new Pair("ad_format", AdFormat.BANNER.name());
        r2[2] = new Pair("rtype", Integer.toString(6));
        r2[3] = new Pair("scar", "true");
        r2[4] = new Pair("lat_ms", Long.toString(com.google.android.gms.ads.internal.zzu.zzB().currentTimeMillis() - ((Long) r13.second).longValue()));
        r2[5] = new Pair("sgpc_h", Boolean.toString(r14));
        if (r12.zzb() == null) goto L9;
        r3 = true;
    L9:
        r2[6] = new Pair("sgpc_rs", Boolean.toString(r3));
        zzp.zzd(r1, null, "sgpcr", r2);
        return;
    L5:
        ((QueryInfoGenerationCallback) r13.first).onFailure(r12.zzc());
        goto L6
    }

    private final synchronized void zzj(boolean r8, boolean r9) {
        monitor-enter(this);
        Bundle r0 = new Bundle();     // Catch: Throwable -> L22
        r0.putString("query_info_type", "requester_type_6");     // Catch: Throwable -> L22
        r0.putBoolean("accept_3p_cookie", r8);     // Catch: Throwable -> L22
        Map r1 = this.zza;     // Catch: Throwable -> L22
        Boolean r2 = Boolean.valueOf(r8);     // Catch: Throwable -> L22
        zzg r3 = (zzg) r1.get(r2);     // Catch: Throwable -> L22
        if (r9 == false) goto L8;
        if (r3 == null) goto L8;
        int r4 = r3.zza() + 1;     // Catch: Throwable -> L22
    L9:
        zzg r10 = (zzg) this.zza.get(r2);     // Catch: Throwable -> L22
        if (r10 != null) goto L13;
        Boolean r11 = null;
    L12:
        Boolean r5 = r11;
        final zzf r12 = new zzf(this, r8, r4, r5, this.zzd);     // Catch: Throwable -> L22
        final AdRequest r13 = new AdRequest.Builder().addNetworkExtrasBundle(AdMobAdapter.class, r0).build();     // Catch: Throwable -> L22
        zzbeg r6 = zzbep.zzlb;     // Catch: Throwable -> L22
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r6)).booleanValue() == false) goto L19;
        this.zze.submit(new zzd(this, r13, r12));     // Catch: Throwable -> L22
        monitor-exit(this);
        return;
    L19:
        QueryInfo.generate(this.zzc, AdFormat.BANNER, r13, r12);     // Catch: Throwable -> L22
        monitor-exit(this);
        return;
    L13:
        r11 = Boolean.valueOf(r10.zzf());     // Catch: Throwable -> L22
    L8:
        r4 = 0;
    L22:
        th = move-exception;
        throw th;
    }

    final /* synthetic */ Object zza(AdRequest r3, zzf r4) throws Exception {
        QueryInfo.generate(this.zzc, AdFormat.BANNER, r3, r4);
        return Boolean.TRUE;
    }

    public final synchronized void zzb() {
        monitor-enter(this);
        zzh(true);     // Catch: Throwable -> L7
        zzh(false);     // Catch: Throwable -> L7
        monitor-exit(this);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    final /* synthetic */ void zzc(boolean r2) {
        zzj(r2, false);
    }

    final /* synthetic */ void zzd(boolean r1, boolean r2) {
        zzj(r1, r2);
    }

    final /* synthetic */ void zze(Object r4, Pair r5) {
        boolean r1 = false;
        if ((r4 instanceof WebView) == false) goto L9;
        Context r0 = this.zzc;
        CookieManager r2 = com.google.android.gms.ads.internal.zzu.zzq().zza(r0);
        if (r2 == null) goto L9;
        r1 = r2.acceptThirdPartyCookies((WebView) r4);
    L9:
        Map r6 = this.zza;
        Boolean r3 = Boolean.valueOf(r1);
        zzg r7 = (zzg) r6.get(r3);
        if (r7 != null) goto L12;
    L16:
        List r8 = (List) this.zzb.get(r3);
        if (r8 != null) goto L19;
        r8 = new ArrayList();
        this.zzb.put(r3, r8);
    L19:
        r8.add(r5);
        return;
    L12:
        if (r7.zze() == true) goto L16;
        zzi(r7, r5, true);
    }

    final synchronized void zzf(final boolean r9, zzg r10) {
        monitor-enter(this);
        Map r0 = this.zza;     // Catch: Throwable -> L31
        Boolean r1 = Boolean.valueOf(r9);     // Catch: Throwable -> L31
        zzg r2 = (zzg) r0.get(r1);     // Catch: Throwable -> L31
        if (r2 != null) goto L6;
    L11:
        this.zza.put(r1, r10);     // Catch: Throwable -> L31
    L13:
        if (r10.zzb() == null) goto L16;
        Object r3 = com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzjS);     // Catch: Throwable -> L31
    L17:
        int r4 = ((Integer) r3).intValue();     // Catch: Throwable -> L31
        if (r10.zzb() != null) goto L20;
        final boolean r5 = true;
    L21:
        zzcci.zzd.schedule(new zzb(this, r9, r5), r4, TimeUnit.SECONDS);     // Catch: Throwable -> L31
        List r11 = (List) this.zzb.get(r1);     // Catch: Throwable -> L31
        this.zzb.put(r1, new ArrayList());     // Catch: Throwable -> L31
        if (r11 == null) goto L29;
        Iterator r12 = r11.iterator();     // Catch: Throwable -> L31
    L25:
        if (r12.hasNext() == false) goto L29;
        zzi(r10, (Pair) r12.next(), false);     // Catch: Throwable -> L31
    L29:
        monitor-exit(this);
        return;
    L20:
        r5 = false;
        goto L21
    L16:
        r3 = com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzjT);     // Catch: Throwable -> L31
        goto L17
    L6:
        if (r2.zze() == true) goto L11;
        if (r2.zzb() == null) goto L11;
        if (r10.zzb() == null) goto L13;
    L31:
        th = move-exception;
        throw th;
    }

    public final synchronized void zzg(final Object r4, QueryInfoGenerationCallback r5) {
        monitor-enter(this);
        final Pair r0 = new Pair(r5, Long.valueOf(com.google.android.gms.ads.internal.zzu.zzB().currentTimeMillis()));     // Catch: Throwable -> L6
        zzcci.zze.execute(new zza(this, r4, r0));     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }
}
