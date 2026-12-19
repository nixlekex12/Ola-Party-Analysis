package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.ads.mediation.admob.AdMobAdapter;
import com.google.android.gms.ads.AdFormat;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.mediation.Adapter;
import com.google.android.gms.ads.mediation.MediationAdapter;
import com.google.android.gms.ads.mediation.MediationAppOpenAd;
import com.google.android.gms.ads.mediation.MediationAppOpenAdConfiguration;
import com.google.android.gms.ads.mediation.MediationBannerAdConfiguration;
import com.google.android.gms.ads.mediation.MediationBannerAdapter;
import com.google.android.gms.ads.mediation.MediationConfiguration;
import com.google.android.gms.ads.mediation.MediationInterscrollerAd;
import com.google.android.gms.ads.mediation.MediationInterstitialAd;
import com.google.android.gms.ads.mediation.MediationInterstitialAdConfiguration;
import com.google.android.gms.ads.mediation.MediationInterstitialAdapter;
import com.google.android.gms.ads.mediation.MediationNativeAdConfiguration;
import com.google.android.gms.ads.mediation.MediationNativeAdapter;
import com.google.android.gms.ads.mediation.MediationRewardedAd;
import com.google.android.gms.ads.mediation.MediationRewardedAdConfiguration;
import com.google.android.gms.ads.mediation.NativeAdMapper;
import com.google.android.gms.ads.mediation.OnContextChangedListener;
import com.google.android.gms.ads.mediation.OnImmersiveModeUpdatedListener;
import com.google.android.gms.ads.mediation.UnifiedNativeAdMapper;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbsg extends zzbrh {
    private final Object zza;
    private zzbsi zzb;
    private zzbys zzc;
    private IObjectWrapper zzd;
    private View zze;
    private MediationInterstitialAd zzf;
    private UnifiedNativeAdMapper zzg;
    private NativeAdMapper zzh;
    private MediationRewardedAd zzi;
    private MediationInterscrollerAd zzj;
    private MediationAppOpenAd zzk;
    private final String zzl;

    public zzbsg(@NonNull Adapter r2) {
        this.zzl = "";
        this.zza = r2;
    }

    public zzbsg(@NonNull MediationAdapter r2) {
        this.zzl = "";
        this.zza = r2;
    }

    static /* bridge */ /* synthetic */ void zzQ(zzbsg r0, MediationInterstitialAd r1) {
        r0.zzf = r1;
    }

    static /* bridge */ /* synthetic */ void zzR(zzbsg r0, NativeAdMapper r1) {
        r0.zzh = r1;
    }

    static /* bridge */ /* synthetic */ void zzS(zzbsg r0, MediationRewardedAd r1) {
        r0.zzi = r1;
    }

    static /* bridge */ /* synthetic */ void zzT(zzbsg r0, UnifiedNativeAdMapper r1) {
        r0.zzg = r1;
    }

    static /* bridge */ /* synthetic */ void zzU(zzbsg r0, View r1) {
        r0.zze = r1;
    }

    private final Bundle zzV(com.google.android.gms.ads.internal.client.zzl r2) {
        Bundle r3 = r2.zzm;
        if (r3 == null) goto L8;
        Bundle r4 = r3.getBundle(this.zza.getClass().getName());
        if (r4 == null) goto L8;
        return r4;
    L8:
        return new Bundle();
    }

    private final Bundle zzW(String r5, com.google.android.gms.ads.internal.client.zzl r6, String r7) throws RemoteException {
        com.google.android.gms.ads.internal.util.client.zzm.zze("Server parameters: ".concat(String.valueOf(r5)));
        Bundle r0 = new Bundle();     // Catch: Throwable -> L17
        if (r5 == null) goto L11;
        JSONObject r1 = new JSONObject(r5);     // Catch: Throwable -> L17
        Bundle r8 = new Bundle();     // Catch: Throwable -> L17
        Iterator<String> r2 = r1.keys();     // Catch: Throwable -> L17
    L7:
        if (r2.hasNext() == false) goto L9;
        String r3 = r2.next();     // Catch: Throwable -> L17
        r8.putString(r3, r1.getString(r3));     // Catch: Throwable -> L17
        goto L7
    L9:
        r0 = r8;
    L11:
        if ((this.zza instanceof AdMobAdapter) == false) goto L15;
        r0.putString("adJson", r7);     // Catch: Throwable -> L17
        if (r6 == null) goto L15;
        r0.putInt("tagForChildDirectedTreatment", r6.zzg);     // Catch: Throwable -> L17
    L15:
        r0.remove("max_ad_content_rating");     // Catch: Throwable -> L17
        return r0;
    L17:
        th = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("", th);
        throw new RemoteException();
    }

    private static final boolean zzX(com.google.android.gms.ads.internal.client.zzl r0) {
        if (r0.zzf == true) goto L9;
        com.google.android.gms.ads.internal.client.zzay.zzb();
        if (com.google.android.gms.ads.internal.util.client.zzf.zzs() == true) goto L11;
        return false;
    L11:
        return true;
    L9:
        return true;
    }

    @Nullable
    private static final String zzY(String r1, com.google.android.gms.ads.internal.client.zzl r2) {
        String r3 = r2.zzu;
        return new JSONObject(r1).getString("max_ad_content_rating");
    L8:
        return r3;
    }

    static /* bridge */ /* synthetic */ Object zzb(zzbsg r0) {
        return r0.zza;
    }

    static /* bridge */ /* synthetic */ void zzc(zzbsg r0, MediationAppOpenAd r1) {
        r0.zzk = r1;
    }

    static /* bridge */ /* synthetic */ void zzd(zzbsg r0, MediationInterscrollerAd r1) {
        r0.zzj = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzbri
    public final void zzA(IObjectWrapper r17, com.google.android.gms.ads.internal.client.zzl r18, String r19, zzbrl r20) throws RemoteException {
        Object r3 = this.zza;
        if ((r3 instanceof Adapter) == false) goto L10;
        com.google.android.gms.ads.internal.util.client.zzm.zze("Requesting rewarded ad from adapter.");
        ((Adapter) this.zza).loadRewardedAd(new MediationRewardedAdConfiguration((Context) ObjectWrapper.unwrap(r17), "", zzW(r19, r18, null), zzV(r18), zzX(r18), r18.zzk, r18.zzg, r18.zzt, zzY(r19, r18), ""), new zzbse(this, r20));     // Catch: Exception -> L7
        return;
    L7:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("", e);
        zzbrc.zza(r17, e, "adapter.loadRewardedAd");
        throw new RemoteException();
    L10:
        com.google.android.gms.ads.internal.util.client.zzm.zzj(Adapter.class.getCanonicalName() + " #009 Class mismatch: " + r3.getClass().getCanonicalName());
        throw new RemoteException();
    }

    @Override // com.google.android.gms.internal.ads.zzbri
    public final void zzB(com.google.android.gms.ads.internal.client.zzl r4, String r5, String r6) throws RemoteException {
        Object r7 = this.zza;
        if ((r7 instanceof Adapter) == false) goto L6;
        zzA(this.zzd, r4, r5, new zzbsj((Adapter) r7, this.zzc));
        return;
    L6:
        com.google.android.gms.ads.internal.util.client.zzm.zzj(Adapter.class.getCanonicalName() + " #009 Class mismatch: " + r7.getClass().getCanonicalName());
        throw new RemoteException();
    }

    @Override // com.google.android.gms.internal.ads.zzbri
    public final void zzC(IObjectWrapper r17, com.google.android.gms.ads.internal.client.zzl r18, String r19, zzbrl r20) throws RemoteException {
        Object r3 = this.zza;
        if ((r3 instanceof Adapter) == false) goto L10;
        com.google.android.gms.ads.internal.util.client.zzm.zze("Requesting rewarded interstitial ad from adapter.");
        ((Adapter) this.zza).loadRewardedInterstitialAd(new MediationRewardedAdConfiguration((Context) ObjectWrapper.unwrap(r17), "", zzW(r19, r18, null), zzV(r18), zzX(r18), r18.zzk, r18.zzg, r18.zzt, zzY(r19, r18), ""), new zzbse(this, r20));     // Catch: Exception -> L7
        return;
    L7:
        e = move-exception;
        zzbrc.zza(r17, e, "adapter.loadRewardedInterstitialAd");
        throw new RemoteException();
    L10:
        com.google.android.gms.ads.internal.util.client.zzm.zzj(Adapter.class.getCanonicalName() + " #009 Class mismatch: " + r3.getClass().getCanonicalName());
        throw new RemoteException();
    }

    @Override // com.google.android.gms.internal.ads.zzbri
    public final void zzD(IObjectWrapper r3) throws RemoteException {
        Context r4 = (Context) ObjectWrapper.unwrap(r3);
        Object r0 = this.zza;
        if ((r0 instanceof OnContextChangedListener) == false) goto L6;
        ((OnContextChangedListener) r0).onContextChanged(r4);
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzbri
    public final void zzE() throws RemoteException {
        Object r0 = this.zza;
        if ((r0 instanceof MediationAdapter) == true) goto L10;
        return;
    L10:
        ((MediationAdapter) r0).onPause();     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("", th);
        throw new RemoteException();
    }

    @Override // com.google.android.gms.internal.ads.zzbri
    public final void zzF() throws RemoteException {
        Object r0 = this.zza;
        if ((r0 instanceof MediationAdapter) == true) goto L10;
        return;
    L10:
        ((MediationAdapter) r0).onResume();     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("", th);
        throw new RemoteException();
    }

    @Override // com.google.android.gms.internal.ads.zzbri
    public final void zzG(boolean r3) throws RemoteException {
        Object r0 = this.zza;
        if ((r0 instanceof OnImmersiveModeUpdatedListener) == true) goto L11;
        com.google.android.gms.ads.internal.util.client.zzm.zze(OnImmersiveModeUpdatedListener.class.getCanonicalName() + " #009 Class mismatch: " + r0.getClass().getCanonicalName());
        return;
    L11:
        ((OnImmersiveModeUpdatedListener) r0).onImmersiveModeUpdated(r3);     // Catch: Throwable -> L6
        return;
    L6:
        th = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("", th);
    }

    @Override // com.google.android.gms.internal.ads.zzbri
    public final void zzH(IObjectWrapper r3) throws RemoteException {
        Object r0 = this.zza;
        if ((r0 instanceof Adapter) == false) goto L13;
        com.google.android.gms.ads.internal.util.client.zzm.zze("Show app open ad from adapter.");
        MediationAppOpenAd r1 = this.zzk;
        if (r1 != null) goto L15;
        com.google.android.gms.ads.internal.util.client.zzm.zzg("Can not show null mediation app open ad.");
        throw new RemoteException();
    L15:
        r1.showAd((Context) ObjectWrapper.unwrap(r3));     // Catch: RuntimeException -> L8
        return;
    L8:
        e = move-exception;
        zzbrc.zza(r3, e, "adapter.appOpen.showAd");
        throw e;
    L13:
        com.google.android.gms.ads.internal.util.client.zzm.zzj(Adapter.class.getCanonicalName() + " #009 Class mismatch: " + r0.getClass().getCanonicalName());
        throw new RemoteException();
    }

    @Override // com.google.android.gms.internal.ads.zzbri
    public final void zzI() throws RemoteException {
        Object r0 = this.zza;
        if ((r0 instanceof MediationInterstitialAdapter) == false) goto L10;
        com.google.android.gms.ads.internal.util.client.zzm.zze("Showing interstitial from adapter.");
        ((MediationInterstitialAdapter) this.zza).showInterstitial();     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("", th);
        throw new RemoteException();
    L10:
        com.google.android.gms.ads.internal.util.client.zzm.zzj(MediationInterstitialAdapter.class.getCanonicalName() + " #009 Class mismatch: " + r0.getClass().getCanonicalName());
        throw new RemoteException();
    }

    @Override // com.google.android.gms.internal.ads.zzbri
    public final void zzJ(IObjectWrapper r4) throws RemoteException {
        Object r0 = this.zza;
        if ((r0 instanceof Adapter) == true) goto L10;
        if ((r0 instanceof MediationInterstitialAdapter) == true) goto L10;
        com.google.android.gms.ads.internal.util.client.zzm.zzj(MediationInterstitialAdapter.class.getCanonicalName() + " or " + Adapter.class.getCanonicalName() + " #009 Class mismatch: " + r0.getClass().getCanonicalName());
        throw new RemoteException();
    L10:
        if ((r0 instanceof MediationInterstitialAdapter) == false) goto L13;
        zzI();
        return;
    L13:
        com.google.android.gms.ads.internal.util.client.zzm.zze("Show interstitial ad from adapter.");
        MediationInterstitialAd r1 = this.zzf;
        if (r1 != null) goto L22;
        com.google.android.gms.ads.internal.util.client.zzm.zzg("Can not show null mediation interstitial ad.");
        throw new RemoteException();
    L22:
        r1.showAd((Context) ObjectWrapper.unwrap(r4));     // Catch: RuntimeException -> L17
        return;
    L17:
        e = move-exception;
        zzbrc.zza(r4, e, "adapter.interstitial.showAd");
        throw e;
    }

    @Override // com.google.android.gms.internal.ads.zzbri
    public final void zzK(IObjectWrapper r3) throws RemoteException {
        Object r0 = this.zza;
        if ((r0 instanceof Adapter) == false) goto L13;
        com.google.android.gms.ads.internal.util.client.zzm.zze("Show rewarded ad from adapter.");
        MediationRewardedAd r1 = this.zzi;
        if (r1 != null) goto L15;
        com.google.android.gms.ads.internal.util.client.zzm.zzg("Can not show null mediation rewarded ad.");
        throw new RemoteException();
    L15:
        r1.showAd((Context) ObjectWrapper.unwrap(r3));     // Catch: RuntimeException -> L8
        return;
    L8:
        e = move-exception;
        zzbrc.zza(r3, e, "adapter.rewarded.showAd");
        throw e;
    L13:
        com.google.android.gms.ads.internal.util.client.zzm.zzj(Adapter.class.getCanonicalName() + " #009 Class mismatch: " + r0.getClass().getCanonicalName());
        throw new RemoteException();
    }

    @Override // com.google.android.gms.internal.ads.zzbri
    public final void zzL() throws RemoteException {
        Object r0 = this.zza;
        if ((r0 instanceof Adapter) == false) goto L13;
        MediationRewardedAd r1 = this.zzi;
        if (r1 != null) goto L15;
        com.google.android.gms.ads.internal.util.client.zzm.zzg("Can not show null mediated rewarded ad.");
        throw new RemoteException();
    L15:
        r1.showAd((Context) ObjectWrapper.unwrap(this.zzd));     // Catch: RuntimeException -> L8
        return;
    L8:
        e = move-exception;
        zzbrc.zza(this.zzd, e, "adapter.showVideo");
        throw e;
    L13:
        com.google.android.gms.ads.internal.util.client.zzm.zzj(Adapter.class.getCanonicalName() + " #009 Class mismatch: " + r0.getClass().getCanonicalName());
        throw new RemoteException();
    }

    @Override // com.google.android.gms.internal.ads.zzbri
    public final boolean zzM() {
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzbri
    public final boolean zzN() throws RemoteException {
        Object r0 = this.zza;
        if ((r0 instanceof Adapter) == true) goto L10;
        if (Objects.equals(r0.getClass().getCanonicalName(), "com.google.ads.mediation.admob.AdMobAdapter") == true) goto L10;
        Object r1 = this.zza;
        com.google.android.gms.ads.internal.util.client.zzm.zzj(Adapter.class.getCanonicalName() + " #009 Class mismatch: " + r1.getClass().getCanonicalName());
        throw new RemoteException();
    L10:
        if (this.zzc == null) goto L13;
        return true;
    L13:
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzbri
    @Nullable
    public final zzbrq zzO() {
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzbri
    @Nullable
    public final zzbrr zzP() {
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzbri
    public final Bundle zze() {
        return new Bundle();
    }

    @Override // com.google.android.gms.internal.ads.zzbri
    public final Bundle zzf() {
        return new Bundle();
    }

    @Override // com.google.android.gms.internal.ads.zzbri
    public final Bundle zzg() {
        return new Bundle();
    }

    @Override // com.google.android.gms.internal.ads.zzbri
    @Nullable
    public final com.google.android.gms.ads.internal.client.zzdq zzh() {
        Object r0 = this.zza;
        if ((r0 instanceof com.google.android.gms.ads.mediation.zza) == true) goto L9;
    L8:
        return null;
    L9:
        return ((com.google.android.gms.ads.mediation.zza) r0).getVideoController();
    L6:
        th = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("", th);
        goto L8
    }

    @Override // com.google.android.gms.internal.ads.zzbri
    @Nullable
    public final zzbip zzi() {
        zzbsi r0 = this.zzb;
        if (r0 == null) goto L8;
        zzbiq r1 = r0.zzc();
        if ((r1 instanceof zzbiq) == true) goto L7;
        return null;
    L7:
        return r1.zza();
    L8:
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzbri
    @Nullable
    public final zzbro zzj() {
        MediationInterscrollerAd r0 = this.zzj;
        if (r0 != null) goto L5;
        return null;
    L5:
        return new zzbsh(r0);
    }

    @Override // com.google.android.gms.internal.ads.zzbri
    @Nullable
    public final zzbru zzk() {
        Object r0 = this.zza;
        if ((r0 instanceof MediationNativeAdapter) == false) goto L11;
        zzbsi r1 = this.zzb;
        if (r1 == null) goto L20;
        UnifiedNativeAdMapper r2 = r1.zza();
        if (r2 != null) goto L9;
        return null;
    L9:
        return new zzbsm(r2);
    L20:
        return null;
    L11:
        if ((r0 instanceof Adapter) == false) goto L23;
        NativeAdMapper r3 = this.zzh;
        if (r3 != null) goto L15;
        UnifiedNativeAdMapper r4 = this.zzg;
        if (r4 != null) goto L19;
        return null;
    L19:
        return new zzbsm(r4);
    L15:
        return new zzbsk(r3);
    L23:
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzbri
    @Nullable
    public final zzbtt zzl() {
        Object r0 = this.zza;
        if ((r0 instanceof Adapter) == true) goto L7;
        return null;
    L7:
        return zzbtt.zza(((Adapter) r0).getVersionInfo());
    }

    @Override // com.google.android.gms.internal.ads.zzbri
    @Nullable
    public final zzbtt zzm() {
        Object r0 = this.zza;
        if ((r0 instanceof Adapter) == true) goto L7;
        return null;
    L7:
        return zzbtt.zza(((Adapter) r0).getSDKVersionInfo());
    }

    @Override // com.google.android.gms.internal.ads.zzbri
    public final IObjectWrapper zzn() throws RemoteException {
        Object r0 = this.zza;
        if ((r0 instanceof MediationBannerAdapter) == false) goto L10;
        return ObjectWrapper.wrap(((MediationBannerAdapter) r0).getBannerView());
    L6:
        th = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("", th);
        throw new RemoteException();
    L10:
        if ((r0 instanceof Adapter) == true) goto L12;
        com.google.android.gms.ads.internal.util.client.zzm.zzj(MediationBannerAdapter.class.getCanonicalName() + " or " + Adapter.class.getCanonicalName() + " #009 Class mismatch: " + r0.getClass().getCanonicalName());
        throw new RemoteException();
    L12:
        return ObjectWrapper.wrap(this.zze);
    }

    @Override // com.google.android.gms.internal.ads.zzbri
    public final void zzo() throws RemoteException {
        Object r0 = this.zza;
        if ((r0 instanceof MediationAdapter) == true) goto L10;
        return;
    L10:
        ((MediationAdapter) r0).onDestroy();     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("", th);
        throw new RemoteException();
    }

    @Override // com.google.android.gms.internal.ads.zzbri
    public final void zzp(IObjectWrapper r1, com.google.android.gms.ads.internal.client.zzl r2, String r3, zzbys r4, String r5) throws RemoteException {
        Object r6 = this.zza;
        if ((r6 instanceof Adapter) == false) goto L5;
    L9:
        this.zzd = r1;
        this.zzc = r4;
        r4.zzl(ObjectWrapper.wrap(this.zza));
        return;
    L5:
        if (Objects.equals(r6.getClass().getCanonicalName(), "com.google.ads.mediation.admob.AdMobAdapter") == true) goto L9;
        Object r7 = this.zza;
        com.google.android.gms.ads.internal.util.client.zzm.zzj(Adapter.class.getCanonicalName() + " #009 Class mismatch: " + r7.getClass().getCanonicalName());
        throw new RemoteException();
    }

    @Override // com.google.android.gms.internal.ads.zzbri
    public final void zzq(IObjectWrapper r6, zzbnr r7, List r8) throws RemoteException {
        if ((this.zza instanceof Adapter) == false) goto L48;
        zzbrz r0 = new zzbrz(this, r7);
        ArrayList r9 = new ArrayList();
        Iterator r10 = r8.iterator();
    L6:
        if (r10.hasNext() == false) goto L45;
        zzbnx r1 = (zzbnx) r10.next();
        String r2 = r1.zza;
        switch(r2.hashCode()) {
            case -1396342996: goto L29;
            case -1052618729: goto L26;
            case -239580146: goto L23;
            case 604727084: goto L20;
            case 1167692200: goto L17;
            case 1778294298: goto L14;
            case 1911491517: goto L11;
            default: goto L31;
        };
    L31:
        byte r3 = -1;
    L32:
        AdFormat r4 = null;
        switch(r3) {
            case 0: goto L42;
            case 1: goto L41;
            case 2: goto L40;
            case 3: goto L39;
            case 4: goto L38;
            case 5: goto L37;
            case 6: goto L35;
            default: goto L43;
        };
    L35:
        zzbeg r5 = zzbep.zzlN;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r5)).booleanValue() == false) goto L43;
    L37:
        r4 = AdFormat.APP_OPEN_AD;
        goto L43
    L38:
        r4 = AdFormat.NATIVE;
        goto L43
    L39:
        r4 = AdFormat.REWARDED_INTERSTITIAL;
        goto L43
    L40:
        r4 = AdFormat.REWARDED;
        goto L43
    L41:
        r4 = AdFormat.INTERSTITIAL;
        goto L43
    L42:
        r4 = AdFormat.BANNER;
    L43:
        if (r4 == null) goto L6;
        r9.add(new MediationConfiguration(r4, r1.zzb));
        goto L6
    L11:
        if (r2.equals("rewarded_interstitial") == false) goto L31;
        r3 = 3;
        goto L32
    L14:
        if (r2.equals("app_open_ad") == false) goto L31;
        r3 = 6;
        goto L32
    L17:
        if (r2.equals("app_open") == false) goto L31;
        r3 = 5;
        goto L32
    L20:
        if (r2.equals("interstitial") == false) goto L31;
        r3 = 1;
        goto L32
    L23:
        if (r2.equals("rewarded") == false) goto L31;
        r3 = 2;
        goto L32
    L26:
        if (r2.equals("native") == false) goto L31;
        r3 = 4;
        goto L32
    L29:
        if (r2.equals("banner") == false) goto L31;
        r3 = 0;
        goto L32
    L45:
        ((Adapter) this.zza).initialize((Context) ObjectWrapper.unwrap(r6), r0, r9);
        return;
    L48:
        throw new RemoteException();
    }

    @Override // com.google.android.gms.internal.ads.zzbri
    public final void zzr(IObjectWrapper r1, zzbys r2, List r3) throws RemoteException {
        com.google.android.gms.ads.internal.util.client.zzm.zzj("Could not initialize rewarded video adapter.");
        throw new RemoteException();
    }

    @Override // com.google.android.gms.internal.ads.zzbri
    public final void zzs(com.google.android.gms.ads.internal.client.zzl r2, String r3) throws RemoteException {
        zzB(r2, r3, null);
    }

    @Override // com.google.android.gms.internal.ads.zzbri
    public final void zzt(IObjectWrapper r17, com.google.android.gms.ads.internal.client.zzl r18, String r19, zzbrl r20) throws RemoteException {
        Object r3 = this.zza;
        if ((r3 instanceof Adapter) == false) goto L10;
        com.google.android.gms.ads.internal.util.client.zzm.zze("Requesting app open ad from adapter.");
        ((Adapter) this.zza).loadAppOpenAd(new MediationAppOpenAdConfiguration((Context) ObjectWrapper.unwrap(r17), "", zzW(r19, r18, null), zzV(r18), zzX(r18), r18.zzk, r18.zzg, r18.zzt, zzY(r19, r18), ""), new zzbsf(this, r20));     // Catch: Exception -> L7
        return;
    L7:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("", e);
        zzbrc.zza(r17, e, "adapter.loadAppOpenAd");
        throw new RemoteException();
    L10:
        com.google.android.gms.ads.internal.util.client.zzm.zzj(Adapter.class.getCanonicalName() + " #009 Class mismatch: " + r3.getClass().getCanonicalName());
        throw new RemoteException();
    }

    @Override // com.google.android.gms.internal.ads.zzbri
    public final void zzu(IObjectWrapper r8, com.google.android.gms.ads.internal.client.zzq r9, com.google.android.gms.ads.internal.client.zzl r10, String r11, zzbrl r12) throws RemoteException {
        zzv(r8, r9, r10, r11, null, r12);
    }

    @Override // com.google.android.gms.internal.ads.zzbri
    public final void zzv(IObjectWrapper r27, com.google.android.gms.ads.internal.client.zzq r28, com.google.android.gms.ads.internal.client.zzl r29, String r30, String r31, zzbrl r32) throws RemoteException {
        Object r7 = this.zza;
        if ((r7 instanceof MediationBannerAdapter) == false) goto L5;
    L9:
        com.google.android.gms.ads.internal.util.client.zzm.zze("Requesting banner ad from adapter.");
        if (r28.zzn == false) goto L12;
        AdSize r0 = com.google.android.gms.ads.zzb.zzd(r28.zze, r28.zzb);
    L13:
        AdSize r13 = r0;
        Object r1 = this.zza;
        if ((r1 instanceof MediationBannerAdapter) == false) goto L33;
        MediationBannerAdapter r2 = (MediationBannerAdapter) r1;     // Catch: Throwable -> L29
        List r8 = r29.zze;     // Catch: Throwable -> L29
        if (r8 == null) goto L18;
        HashSet r19 = new HashSet(r8);     // Catch: Throwable -> L29
    L19:
        long r10 = r29.zzb;     // Catch: Throwable -> L29
        if (r10 != (-1)) goto L22;
        Date r17 = null;
    L23:
        zzbrx r9 = new zzbrx(r17, r29.zzd, r19, r29.zzk, zzX(r29), r29.zzg, r29.zzr, r29.zzt, zzY(r30, r29));     // Catch: Throwable -> L29
        Bundle r11 = r29.zzm;     // Catch: Throwable -> L29
        if (r11 == null) goto L26;
        Bundle r12 = r11.getBundle(r2.getClass().getName());     // Catch: Throwable -> L29
    L27:
        r2.requestBannerAd((Context) ObjectWrapper.unwrap(r27), new zzbsi(r32), zzW(r30, r29, r31), r13, r9, r12);     // Catch: Throwable -> L29
        return;
    L26:
        r12 = null;
        goto L27
    L22:
        r17 = new Date(r10);     // Catch: Throwable -> L29
        goto L23
    L18:
        r19 = null;
    L29:
        th = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("", th);
        zzbrc.zza(r27, th, "adapter.requestBannerAd");
        throw new RemoteException();
    L33:
        if ((r1 instanceof Adapter) == true) goto L40;
        return;
    L40:
        ((Adapter) r1).loadBannerAd(new MediationBannerAdConfiguration((Context) ObjectWrapper.unwrap(r27), "", zzW(r30, r29, r31), zzV(r29), zzX(r29), r29.zzk, r29.zzg, r29.zzt, zzY(r30, r29), r13, this.zzl), new zzbsa(this, r32));     // Catch: Throwable -> L36
        return;
    L36:
        th = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("", th);
        zzbrc.zza(r27, th, "adapter.loadBannerAd");
        throw new RemoteException();
    L12:
        r0 = com.google.android.gms.ads.zzb.zzc(r28.zze, r28.zzb, r28.zza);
        goto L13
    L5:
        if ((r7 instanceof Adapter) == true) goto L9;
        com.google.android.gms.ads.internal.util.client.zzm.zzj(MediationBannerAdapter.class.getCanonicalName() + " or " + Adapter.class.getCanonicalName() + " #009 Class mismatch: " + r7.getClass().getCanonicalName());
        throw new RemoteException();
    }

    @Override // com.google.android.gms.internal.ads.zzbri
    public final void zzw(IObjectWrapper r19, com.google.android.gms.ads.internal.client.zzq r20, com.google.android.gms.ads.internal.client.zzl r21, String r22, String r23, zzbrl r24) throws RemoteException {
        Object r4 = this.zza;
        if ((r4 instanceof Adapter) == false) goto L10;
        com.google.android.gms.ads.internal.util.client.zzm.zze("Requesting interscroller ad from adapter.");
        Adapter r5 = (Adapter) this.zza;     // Catch: Exception -> L7
        r5.loadInterscrollerAd(new MediationBannerAdConfiguration((Context) ObjectWrapper.unwrap(r19), "", zzW(r22, r21, r23), zzV(r21), zzX(r21), r21.zzk, r21.zzg, r21.zzt, zzY(r22, r21), com.google.android.gms.ads.zzb.zze(r20.zze, r20.zzb), ""), new zzbry(this, r24, r5));     // Catch: Exception -> L7
        return;
    L7:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("", e);
        zzbrc.zza(r19, e, "adapter.loadInterscrollerAd");
        throw new RemoteException();
    L10:
        com.google.android.gms.ads.internal.util.client.zzm.zzj(Adapter.class.getCanonicalName() + " #009 Class mismatch: " + r4.getClass().getCanonicalName());
        throw new RemoteException();
    }

    @Override // com.google.android.gms.internal.ads.zzbri
    public final void zzx(IObjectWrapper r7, com.google.android.gms.ads.internal.client.zzl r8, String r9, zzbrl r10) throws RemoteException {
        zzy(r7, r8, r9, null, r10);
    }

    @Override // com.google.android.gms.internal.ads.zzbri
    public final void zzy(IObjectWrapper r22, com.google.android.gms.ads.internal.client.zzl r23, String r24, String r25, zzbrl r26) throws RemoteException {
        Object r6 = this.zza;
        if ((r6 instanceof MediationInterstitialAdapter) == false) goto L5;
    L9:
        com.google.android.gms.ads.internal.util.client.zzm.zze("Requesting interstitial ad from adapter.");
        Object r7 = this.zza;
        if ((r7 instanceof MediationInterstitialAdapter) == false) goto L29;
        MediationInterstitialAdapter r9 = (MediationInterstitialAdapter) r7;     // Catch: Throwable -> L25
        List r8 = r23.zze;     // Catch: Throwable -> L25
        if (r8 == null) goto L14;
        HashSet r14 = new HashSet(r8);     // Catch: Throwable -> L25
    L15:
        long r10 = r23.zzb;     // Catch: Throwable -> L25
        if (r10 != (-1)) goto L18;
        Date r12 = null;
    L19:
        zzbrx r11 = new zzbrx(r12, r23.zzd, r14, r23.zzk, zzX(r23), r23.zzg, r23.zzr, r23.zzt, zzY(r24, r23));     // Catch: Throwable -> L25
        Bundle r13 = r23.zzm;     // Catch: Throwable -> L25
        if (r13 == null) goto L22;
        Bundle r15 = r13.getBundle(r9.getClass().getName());     // Catch: Throwable -> L25
    L23:
        r9.requestInterstitialAd((Context) ObjectWrapper.unwrap(r22), new zzbsi(r26), zzW(r24, r23, r25), r11, r15);     // Catch: Throwable -> L25
        return;
    L22:
        r15 = null;
        goto L23
    L18:
        r12 = new Date(r10);     // Catch: Throwable -> L25
        goto L19
    L14:
        r14 = null;
    L25:
        th = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("", th);
        zzbrc.zza(r22, th, "adapter.requestInterstitialAd");
        throw new RemoteException();
    L29:
        if ((r7 instanceof Adapter) == true) goto L38;
        return;
    L38:
        ((Adapter) r7).loadInterstitialAd(new MediationInterstitialAdConfiguration((Context) ObjectWrapper.unwrap(r22), "", zzW(r24, r23, r25), zzV(r23), zzX(r23), r23.zzk, r23.zzg, r23.zzt, zzY(r24, r23), this.zzl), new zzbsb(this, r26));     // Catch: Throwable -> L32
        return;
    L32:
        th = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("", th);
        zzbrc.zza(r22, th, "adapter.loadInterstitialAd");
        throw new RemoteException();
    L5:
        if ((r6 instanceof Adapter) == true) goto L9;
        com.google.android.gms.ads.internal.util.client.zzm.zzj(MediationInterstitialAdapter.class.getCanonicalName() + " or " + Adapter.class.getCanonicalName() + " #009 Class mismatch: " + r6.getClass().getCanonicalName());
        throw new RemoteException();
    }

    @Override // com.google.android.gms.internal.ads.zzbri
    public final void zzz(IObjectWrapper r24, com.google.android.gms.ads.internal.client.zzl r25, String r26, String r27, zzbrl r28, zzbhk r29, List r30) throws RemoteException {
        Object r0 = this.zza;
        if ((r0 instanceof MediationNativeAdapter) == false) goto L5;
    L9:
        com.google.android.gms.ads.internal.util.client.zzm.zze("Requesting native ad from adapter.");
        Object r1 = this.zza;
        if ((r1 instanceof MediationNativeAdapter) == false) goto L29;
        MediationNativeAdapter r2 = (MediationNativeAdapter) r1;     // Catch: Throwable -> L25
        List r7 = r25.zze;     // Catch: Throwable -> L25
        if (r7 == null) goto L14;
        HashSet r14 = new HashSet(r7);     // Catch: Throwable -> L25
    L15:
        long r10 = r25.zzb;     // Catch: Throwable -> L25
        if (r10 != (-1)) goto L18;
        Date r12 = null;
    L19:
        zzbsl r8 = new zzbsl(r12, r25.zzd, r14, r25.zzk, zzX(r25), r25.zzg, r29, r30, r25.zzr, r25.zzt, zzY(r26, r25));     // Catch: Throwable -> L25
        Bundle r9 = r25.zzm;     // Catch: Throwable -> L25
        if (r9 == null) goto L22;
        Bundle r11 = r9.getBundle(r2.getClass().getName());     // Catch: Throwable -> L25
    L23:
        this.zzb = new zzbsi(r28);     // Catch: Throwable -> L25
        r2.requestNativeAd((Context) ObjectWrapper.unwrap(r24), this.zzb, zzW(r26, r25, r27), r8, r11);     // Catch: Throwable -> L25
        return;
    L22:
        r11 = null;
        goto L23
    L18:
        r12 = new Date(r10);     // Catch: Throwable -> L25
        goto L19
    L14:
        r14 = null;
    L25:
        th = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("", th);
        zzbrc.zza(r24, th, "adapter.requestNativeAd");
        throw new RemoteException();
    L29:
        if ((r1 instanceof Adapter) == true) goto L49;
        return;
    L49:
        ((Adapter) r1).loadNativeAdMapper(new MediationNativeAdConfiguration((Context) ObjectWrapper.unwrap(r24), "", zzW(r26, r25, r27), zzV(r25), zzX(r25), r25.zzk, r25.zzg, r25.zzt, zzY(r26, r25), this.zzl, r29), new zzbsd(this, r28));     // Catch: Throwable -> L32
        return;
    L32:
        th = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("", th);
        zzbrc.zza(r24, th, "adapter.loadNativeAdMapper");
        String r3 = th.getMessage();
        if (TextUtils.isEmpty(r3) == true) goto L43;
        if (r3.equals("Method is not found") == false) goto L43;
        ((Adapter) this.zza).loadNativeAd(new MediationNativeAdConfiguration((Context) ObjectWrapper.unwrap(r24), "", zzW(r26, r25, r27), zzV(r25), zzX(r25), r25.zzk, r25.zzg, r25.zzt, zzY(r26, r25), this.zzl, r29), new zzbsc(this, r28));     // Catch: Throwable -> L39
        return;
    L39:
        th = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("", th);
        zzbrc.zza(r24, th, "adapter.loadNativeAd");
        throw new RemoteException();
    L43:
        throw new RemoteException();
    L5:
        if ((r0 instanceof Adapter) == true) goto L9;
        com.google.android.gms.ads.internal.util.client.zzm.zzj(MediationNativeAdapter.class.getCanonicalName() + " or " + Adapter.class.getCanonicalName() + " #009 Class mismatch: " + r0.getClass().getCanonicalName());
        throw new RemoteException();
    }
}
