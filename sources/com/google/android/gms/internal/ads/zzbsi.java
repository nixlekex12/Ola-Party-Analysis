package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import com.google.ads.mediation.admob.AdMobAdapter;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.VideoController;
import com.google.android.gms.ads.mediation.MediationBannerAdapter;
import com.google.android.gms.ads.mediation.MediationBannerListener;
import com.google.android.gms.ads.mediation.MediationInterstitialAdapter;
import com.google.android.gms.ads.mediation.MediationInterstitialListener;
import com.google.android.gms.ads.mediation.MediationNativeAdapter;
import com.google.android.gms.ads.mediation.MediationNativeListener;
import com.google.android.gms.ads.mediation.UnifiedNativeAdMapper;
import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbsi implements MediationBannerListener, MediationInterstitialListener, MediationNativeListener {
    private final zzbrl zza;
    private UnifiedNativeAdMapper zzb;
    private zzbiq zzc;

    public zzbsi(zzbrl r1) {
        this.zza = r1;
    }

    @Override // com.google.android.gms.ads.mediation.MediationBannerListener
    public final void onAdClicked(MediationBannerAdapter r2) {
        Preconditions.checkMainThread("#008 Must be called on the main UI thread.");
        com.google.android.gms.ads.internal.util.client.zzm.zze("Adapter called onAdClicked.");
        this.zza.zze();     // Catch: RemoteException -> L5
        return;
    L5:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzl("#007 Could not call remote method.", e);
    }

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialListener
    public final void onAdClicked(MediationInterstitialAdapter r2) {
        Preconditions.checkMainThread("#008 Must be called on the main UI thread.");
        com.google.android.gms.ads.internal.util.client.zzm.zze("Adapter called onAdClicked.");
        this.zza.zze();     // Catch: RemoteException -> L5
        return;
    L5:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzl("#007 Could not call remote method.", e);
    }

    @Override // com.google.android.gms.ads.mediation.MediationNativeListener
    public final void onAdClicked(MediationNativeAdapter r3) {
        Preconditions.checkMainThread("#008 Must be called on the main UI thread.");
        UnifiedNativeAdMapper r4 = this.zzb;
        if (this.zzc != null) goto L12;
        if (r4 != null) goto L8;
        com.google.android.gms.ads.internal.util.client.zzm.zzl("#007 Could not call remote method.", null);
        return;
    L8:
        if (r4.getOverrideClickHandling() == true) goto L12;
        com.google.android.gms.ads.internal.util.client.zzm.zze("Could not call onAdClicked since setOverrideClickHandling is not set to true");
        return;
    L12:
        com.google.android.gms.ads.internal.util.client.zzm.zze("Adapter called onAdClicked.");
        this.zza.zze();     // Catch: RemoteException -> L15
        return;
    L15:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzl("#007 Could not call remote method.", e);
    }

    @Override // com.google.android.gms.ads.mediation.MediationBannerListener
    public final void onAdClosed(MediationBannerAdapter r2) {
        Preconditions.checkMainThread("#008 Must be called on the main UI thread.");
        com.google.android.gms.ads.internal.util.client.zzm.zze("Adapter called onAdClosed.");
        this.zza.zzf();     // Catch: RemoteException -> L5
        return;
    L5:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzl("#007 Could not call remote method.", e);
    }

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialListener
    public final void onAdClosed(MediationInterstitialAdapter r2) {
        Preconditions.checkMainThread("#008 Must be called on the main UI thread.");
        com.google.android.gms.ads.internal.util.client.zzm.zze("Adapter called onAdClosed.");
        this.zza.zzf();     // Catch: RemoteException -> L5
        return;
    L5:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzl("#007 Could not call remote method.", e);
    }

    @Override // com.google.android.gms.ads.mediation.MediationNativeListener
    public final void onAdClosed(MediationNativeAdapter r2) {
        Preconditions.checkMainThread("#008 Must be called on the main UI thread.");
        com.google.android.gms.ads.internal.util.client.zzm.zze("Adapter called onAdClosed.");
        this.zza.zzf();     // Catch: RemoteException -> L5
        return;
    L5:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzl("#007 Could not call remote method.", e);
    }

    @Override // com.google.android.gms.ads.mediation.MediationBannerListener
    public final void onAdFailedToLoad(MediationBannerAdapter r2, int r3) {
        Preconditions.checkMainThread("#008 Must be called on the main UI thread.");
        com.google.android.gms.ads.internal.util.client.zzm.zze("Adapter called onAdFailedToLoad with error. " + r3);
        this.zza.zzg(r3);     // Catch: RemoteException -> L5
        return;
    L5:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzl("#007 Could not call remote method.", e);
    }

    @Override // com.google.android.gms.ads.mediation.MediationBannerListener
    public final void onAdFailedToLoad(MediationBannerAdapter r5, AdError r6) {
        Preconditions.checkMainThread("#008 Must be called on the main UI thread.");
        com.google.android.gms.ads.internal.util.client.zzm.zze("Adapter called onAdFailedToLoad with error. ErrorCode: " + r6.getCode() + ". ErrorMessage: " + r6.getMessage() + ". ErrorDomain: " + r6.getDomain());
        this.zza.zzh(r6.zza());     // Catch: RemoteException -> L5
        return;
    L5:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzl("#007 Could not call remote method.", e);
    }

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialListener
    public final void onAdFailedToLoad(MediationInterstitialAdapter r2, int r3) {
        Preconditions.checkMainThread("#008 Must be called on the main UI thread.");
        com.google.android.gms.ads.internal.util.client.zzm.zze("Adapter called onAdFailedToLoad with error " + r3 + ".");
        this.zza.zzg(r3);     // Catch: RemoteException -> L5
        return;
    L5:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzl("#007 Could not call remote method.", e);
    }

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialListener
    public final void onAdFailedToLoad(MediationInterstitialAdapter r5, AdError r6) {
        Preconditions.checkMainThread("#008 Must be called on the main UI thread.");
        com.google.android.gms.ads.internal.util.client.zzm.zze("Adapter called onAdFailedToLoad with error. ErrorCode: " + r6.getCode() + ". ErrorMessage: " + r6.getMessage() + ". ErrorDomain: " + r6.getDomain());
        this.zza.zzh(r6.zza());     // Catch: RemoteException -> L5
        return;
    L5:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzl("#007 Could not call remote method.", e);
    }

    @Override // com.google.android.gms.ads.mediation.MediationNativeListener
    public final void onAdFailedToLoad(MediationNativeAdapter r2, int r3) {
        Preconditions.checkMainThread("#008 Must be called on the main UI thread.");
        com.google.android.gms.ads.internal.util.client.zzm.zze("Adapter called onAdFailedToLoad with error " + r3 + ".");
        this.zza.zzg(r3);     // Catch: RemoteException -> L5
        return;
    L5:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzl("#007 Could not call remote method.", e);
    }

    @Override // com.google.android.gms.ads.mediation.MediationNativeListener
    public final void onAdFailedToLoad(MediationNativeAdapter r5, AdError r6) {
        Preconditions.checkMainThread("#008 Must be called on the main UI thread.");
        com.google.android.gms.ads.internal.util.client.zzm.zze("Adapter called onAdFailedToLoad with error. ErrorCode: " + r6.getCode() + ". ErrorMessage: " + r6.getMessage() + ". ErrorDomain: " + r6.getDomain());
        this.zza.zzh(r6.zza());     // Catch: RemoteException -> L5
        return;
    L5:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzl("#007 Could not call remote method.", e);
    }

    @Override // com.google.android.gms.ads.mediation.MediationNativeListener
    public final void onAdImpression(MediationNativeAdapter r3) {
        Preconditions.checkMainThread("#008 Must be called on the main UI thread.");
        UnifiedNativeAdMapper r4 = this.zzb;
        if (this.zzc != null) goto L12;
        if (r4 != null) goto L8;
        com.google.android.gms.ads.internal.util.client.zzm.zzl("#007 Could not call remote method.", null);
        return;
    L8:
        if (r4.getOverrideImpressionRecording() == true) goto L12;
        com.google.android.gms.ads.internal.util.client.zzm.zze("Could not call onAdImpression since setOverrideImpressionRecording is not set to true");
        return;
    L12:
        com.google.android.gms.ads.internal.util.client.zzm.zze("Adapter called onAdImpression.");
        this.zza.zzm();     // Catch: RemoteException -> L15
        return;
    L15:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzl("#007 Could not call remote method.", e);
    }

    @Override // com.google.android.gms.ads.mediation.MediationBannerListener
    public final void onAdLeftApplication(MediationBannerAdapter r2) {
        Preconditions.checkMainThread("#008 Must be called on the main UI thread.");
        com.google.android.gms.ads.internal.util.client.zzm.zze("Adapter called onAdLeftApplication.");
        this.zza.zzn();     // Catch: RemoteException -> L5
        return;
    L5:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzl("#007 Could not call remote method.", e);
    }

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialListener
    public final void onAdLeftApplication(MediationInterstitialAdapter r2) {
        Preconditions.checkMainThread("#008 Must be called on the main UI thread.");
        com.google.android.gms.ads.internal.util.client.zzm.zze("Adapter called onAdLeftApplication.");
        this.zza.zzn();     // Catch: RemoteException -> L5
        return;
    L5:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzl("#007 Could not call remote method.", e);
    }

    @Override // com.google.android.gms.ads.mediation.MediationNativeListener
    public final void onAdLeftApplication(MediationNativeAdapter r2) {
        Preconditions.checkMainThread("#008 Must be called on the main UI thread.");
        com.google.android.gms.ads.internal.util.client.zzm.zze("Adapter called onAdLeftApplication.");
        this.zza.zzn();     // Catch: RemoteException -> L5
        return;
    L5:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzl("#007 Could not call remote method.", e);
    }

    @Override // com.google.android.gms.ads.mediation.MediationBannerListener
    public final void onAdLoaded(MediationBannerAdapter r2) {
        Preconditions.checkMainThread("#008 Must be called on the main UI thread.");
        com.google.android.gms.ads.internal.util.client.zzm.zze("Adapter called onAdLoaded.");
        this.zza.zzo();     // Catch: RemoteException -> L5
        return;
    L5:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzl("#007 Could not call remote method.", e);
    }

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialListener
    public final void onAdLoaded(MediationInterstitialAdapter r2) {
        Preconditions.checkMainThread("#008 Must be called on the main UI thread.");
        com.google.android.gms.ads.internal.util.client.zzm.zze("Adapter called onAdLoaded.");
        this.zza.zzo();     // Catch: RemoteException -> L5
        return;
    L5:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzl("#007 Could not call remote method.", e);
    }

    @Override // com.google.android.gms.ads.mediation.MediationNativeListener
    public final void onAdLoaded(MediationNativeAdapter r2, UnifiedNativeAdMapper r3) {
        Preconditions.checkMainThread("#008 Must be called on the main UI thread.");
        com.google.android.gms.ads.internal.util.client.zzm.zze("Adapter called onAdLoaded.");
        this.zzb = r3;
        if ((r2 instanceof AdMobAdapter) == true) goto L15;
        VideoController r4 = new VideoController();
        r4.zzb(new zzbrv());
        if (r3 == null) goto L15;
        if (r3.hasVideoContent() == false) goto L15;
        r3.zze(r4);
    L15:
        this.zza.zzo();     // Catch: RemoteException -> L12
        return;
    L12:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzl("#007 Could not call remote method.", e);
    }

    @Override // com.google.android.gms.ads.mediation.MediationBannerListener
    public final void onAdOpened(MediationBannerAdapter r2) {
        Preconditions.checkMainThread("#008 Must be called on the main UI thread.");
        com.google.android.gms.ads.internal.util.client.zzm.zze("Adapter called onAdOpened.");
        this.zza.zzp();     // Catch: RemoteException -> L5
        return;
    L5:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzl("#007 Could not call remote method.", e);
    }

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialListener
    public final void onAdOpened(MediationInterstitialAdapter r2) {
        Preconditions.checkMainThread("#008 Must be called on the main UI thread.");
        com.google.android.gms.ads.internal.util.client.zzm.zze("Adapter called onAdOpened.");
        this.zza.zzp();     // Catch: RemoteException -> L5
        return;
    L5:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzl("#007 Could not call remote method.", e);
    }

    @Override // com.google.android.gms.ads.mediation.MediationNativeListener
    public final void onAdOpened(MediationNativeAdapter r2) {
        Preconditions.checkMainThread("#008 Must be called on the main UI thread.");
        com.google.android.gms.ads.internal.util.client.zzm.zze("Adapter called onAdOpened.");
        this.zza.zzp();     // Catch: RemoteException -> L5
        return;
    L5:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzl("#007 Could not call remote method.", e);
    }

    @Override // com.google.android.gms.ads.mediation.MediationNativeListener
    public final void onVideoEnd(MediationNativeAdapter r2) {
        Preconditions.checkMainThread("#008 Must be called on the main UI thread.");
        com.google.android.gms.ads.internal.util.client.zzm.zze("Adapter called onVideoEnd.");
        this.zza.zzv();     // Catch: RemoteException -> L5
        return;
    L5:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzl("#007 Could not call remote method.", e);
    }

    public final UnifiedNativeAdMapper zza() {
        return this.zzb;
    }

    @Override // com.google.android.gms.ads.mediation.MediationBannerListener
    public final void zzb(MediationBannerAdapter r1, String r2, String r3) {
        Preconditions.checkMainThread("#008 Must be called on the main UI thread.");
        com.google.android.gms.ads.internal.util.client.zzm.zze("Adapter called onAppEvent.");
        this.zza.zzq(r2, r3);     // Catch: RemoteException -> L5
        return;
    L5:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzl("#007 Could not call remote method.", e);
    }

    public final zzbiq zzc() {
        return this.zzc;
    }

    @Override // com.google.android.gms.ads.mediation.MediationNativeListener
    public final void zzd(MediationNativeAdapter r2, zzbiq r3) {
        Preconditions.checkMainThread("#008 Must be called on the main UI thread.");
        com.google.android.gms.ads.internal.util.client.zzm.zze("Adapter called onAdLoaded with template id ".concat(String.valueOf(r3.zzb())));
        this.zzc = r3;
        this.zza.zzo();     // Catch: RemoteException -> L5
        return;
    L5:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzl("#007 Could not call remote method.", e);
    }

    @Override // com.google.android.gms.ads.mediation.MediationNativeListener
    public final void zze(MediationNativeAdapter r1, zzbiq r2, String r3) {
        this.zza.zzr(r2.zza(), r3);     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzl("#007 Could not call remote method.", e);
    }
}
