package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.admanager.AppEventListener;
import java.util.Collections;
import java.util.List;
import javax.annotation.ParametersAreNonnullByDefault;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdwa implements AppEventListener, zzdcg, com.google.android.gms.ads.internal.client.zza, zzczl, zzdaf, zzdag, zzdaz, zzczo, zzflu {
    private final List zza;
    private final zzdvo zzb;
    private long zzc;

    public zzdwa(zzdvo r1, zzcjd r2) {
        this.zzb = r1;
        this.zza = Collections.singletonList(r2);
    }

    private final void zzg(Class r4, String r5, Object... r6) {
        String r7 = r4.getSimpleName();
        this.zzb.zza(this.zza, "Event-".concat(r7), r5, r6);
    }

    @Override // com.google.android.gms.ads.internal.client.zza
    public final void onAdClicked() {
        zzg(com.google.android.gms.ads.internal.client.zza.class, "onAdClicked", new Object[0]);
    }

    @Override // com.google.android.gms.ads.admanager.AppEventListener
    public final void onAppEvent(String r3, String r4) {
        zzg(AppEventListener.class, "onAppEvent", new Object[]{r3, r4});
    }

    @Override // com.google.android.gms.internal.ads.zzczl
    public final void zza() {
        zzg(zzczl.class, "onAdClosed", new Object[0]);
    }

    @Override // com.google.android.gms.internal.ads.zzczl
    public final void zzb() {
        zzg(zzczl.class, "onAdLeftApplication", new Object[0]);
    }

    @Override // com.google.android.gms.internal.ads.zzczl
    public final void zzc() {
        zzg(zzczl.class, "onAdOpened", new Object[0]);
    }

    @Override // com.google.android.gms.internal.ads.zzflu
    public final void zzd(zzfln r2, String r3) {
        zzg(zzflm.class, "onTaskSucceeded", new Object[]{r3});
    }

    @Override // com.google.android.gms.internal.ads.zzczo
    public final void zzdB(com.google.android.gms.ads.internal.client.zze r4) {
        zzg(zzczo.class, "onAdFailedToLoad", new Object[]{Integer.valueOf(r4.zza), r4.zzb, r4.zzc});
    }

    @Override // com.google.android.gms.internal.ads.zzflu
    public final void zzdC(zzfln r2, String r3) {
        zzg(zzflm.class, "onTaskCreated", new Object[]{r3});
    }

    @Override // com.google.android.gms.internal.ads.zzflu
    public final void zzdD(zzfln r2, String r3, Throwable r4) {
        zzg(zzflm.class, "onTaskFailed", new Object[]{r3, r4.getClass().getSimpleName()});
    }

    @Override // com.google.android.gms.internal.ads.zzflu
    public final void zzdE(zzfln r2, String r3) {
        zzg(zzflm.class, "onTaskStarted", new Object[]{r3});
    }

    @Override // com.google.android.gms.internal.ads.zzdag
    public final void zzdj(Context r3) {
        zzg(zzdag.class, "onDestroy", new Object[]{r3});
    }

    @Override // com.google.android.gms.internal.ads.zzdag
    public final void zzdl(Context r3) {
        zzg(zzdag.class, "onPause", new Object[]{r3});
    }

    @Override // com.google.android.gms.internal.ads.zzdag
    public final void zzdm(Context r3) {
        zzg(zzdag.class, "onResume", new Object[]{r3});
    }

    @Override // com.google.android.gms.internal.ads.zzdcg
    public final void zzdn(zzbxu r3) {
        this.zzc = com.google.android.gms.ads.internal.zzu.zzB().elapsedRealtime();
        zzg(zzdcg.class, "onAdRequest", new Object[0]);
    }

    @Override // com.google.android.gms.internal.ads.zzdcg
    public final void zzdo(zzfhf r1) {
    }

    @Override // com.google.android.gms.internal.ads.zzczl
    @ParametersAreNonnullByDefault
    public final void zzds(zzbyh r3, String r4, String r5) {
        zzg(zzczl.class, "onRewarded", new Object[]{r3, r4, r5});
    }

    @Override // com.google.android.gms.internal.ads.zzczl
    public final void zze() {
        zzg(zzczl.class, "onRewardedVideoCompleted", new Object[0]);
    }

    @Override // com.google.android.gms.internal.ads.zzczl
    public final void zzf() {
        zzg(zzczl.class, "onRewardedVideoStarted", new Object[0]);
    }

    @Override // com.google.android.gms.internal.ads.zzdaf
    public final void zzr() {
        zzg(zzdaf.class, "onAdImpression", new Object[0]);
    }

    @Override // com.google.android.gms.internal.ads.zzdaz
    public final void zzs() {
        com.google.android.gms.ads.internal.util.zze.zza("Ad Request Latency : " + (com.google.android.gms.ads.internal.zzu.zzB().elapsedRealtime() - this.zzc));
        zzg(zzdaz.class, "onAdLoaded", new Object[0]);
    }
}
