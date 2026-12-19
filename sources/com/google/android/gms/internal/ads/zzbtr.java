package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.AdFormat;
import com.google.android.gms.ads.mediation.MediationAppOpenAd;
import com.google.android.gms.ads.mediation.MediationAppOpenAdConfiguration;
import com.google.android.gms.ads.mediation.MediationBannerAdConfiguration;
import com.google.android.gms.ads.mediation.MediationConfiguration;
import com.google.android.gms.ads.mediation.MediationExtrasReceiver;
import com.google.android.gms.ads.mediation.MediationInterstitialAd;
import com.google.android.gms.ads.mediation.MediationInterstitialAdConfiguration;
import com.google.android.gms.ads.mediation.MediationNativeAdConfiguration;
import com.google.android.gms.ads.mediation.MediationRewardedAd;
import com.google.android.gms.ads.mediation.MediationRewardedAdConfiguration;
import com.google.android.gms.ads.mediation.rtb.RtbAdapter;
import com.google.android.gms.ads.mediation.rtb.RtbSignalData;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbtr extends zzbtd {
    private final RtbAdapter zza;
    private MediationInterstitialAd zzb;
    private MediationRewardedAd zzc;
    private MediationAppOpenAd zzd;
    private String zze;

    public zzbtr(RtbAdapter r2) {
        this.zze = "";
        this.zza = r2;
    }

    static /* bridge */ /* synthetic */ void zzc(zzbtr r0, MediationAppOpenAd r1) {
        r0.zzd = r1;
    }

    static /* bridge */ /* synthetic */ void zzd(zzbtr r0, MediationInterstitialAd r1) {
        r0.zzb = r1;
    }

    static /* bridge */ /* synthetic */ void zzu(zzbtr r0, MediationRewardedAd r1) {
        r0.zzc = r1;
    }

    private final Bundle zzv(com.google.android.gms.ads.internal.client.zzl r2) {
        Bundle r3 = r2.zzm;
        if (r3 == null) goto L8;
        Bundle r4 = r3.getBundle(this.zza.getClass().getName());
        if (r4 == null) goto L8;
        return r4;
    L8:
        return new Bundle();
    }

    private static final Bundle zzw(String r4) throws RemoteException {
        com.google.android.gms.ads.internal.util.client.zzm.zzj("Server parameters: ".concat(String.valueOf(r4)));
        Bundle r0 = new Bundle();     // Catch: JSONException -> L12
        if (r4 == null) goto L19;
        JSONObject r1 = new JSONObject(r4);     // Catch: JSONException -> L12
        Bundle r5 = new Bundle();     // Catch: JSONException -> L12
        Iterator<String> r2 = r1.keys();     // Catch: JSONException -> L12
    L7:
        if (r2.hasNext() == false) goto L11;
        String r3 = r2.next();     // Catch: JSONException -> L12
        r5.putString(r3, r1.getString(r3));     // Catch: JSONException -> L12
        goto L7
    L11:
        return r5;
    L19:
        return r0;
    L12:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("", e);
        throw new RemoteException();
    }

    private static final boolean zzx(com.google.android.gms.ads.internal.client.zzl r0) {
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
    private static final String zzy(String r1, com.google.android.gms.ads.internal.client.zzl r2) {
        String r3 = r2.zzu;
        return new JSONObject(r1).getString("max_ad_content_rating");
    L8:
        return r3;
    }

    @Override // com.google.android.gms.internal.ads.zzbte
    @Nullable
    public final com.google.android.gms.ads.internal.client.zzdq zze() {
        MediationExtrasReceiver r0 = this.zza;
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

    @Override // com.google.android.gms.internal.ads.zzbte
    public final zzbtt zzf() throws RemoteException {
        return zzbtt.zza(this.zza.getVersionInfo());
    }

    @Override // com.google.android.gms.internal.ads.zzbte
    public final zzbtt zzg() throws RemoteException {
        return zzbtt.zza(this.zza.getSDKVersionInfo());
    }

    @Override // com.google.android.gms.internal.ads.zzbte
    public final void zzh(IObjectWrapper r5, String r6, Bundle r7, Bundle r8, com.google.android.gms.ads.internal.client.zzq r9, zzbth r10) throws RemoteException {
        zzbtp r0 = new zzbtp(this, r10);     // Catch: Throwable -> L41
        RtbAdapter r11 = this.zza;     // Catch: Throwable -> L41
        switch(r6.hashCode()) {
            case -1396342996: goto L24;
            case -1052618729: goto L21;
            case -239580146: goto L18;
            case 604727084: goto L15;
            case 1167692200: goto L12;
            case 1778294298: goto L9;
            case 1911491517: goto L6;
            default: goto L26;
        };
    L26:
        byte r12 = -1;
    L27:
        switch(r12) {
            case 0: goto L36;
            case 1: goto L35;
            case 2: goto L34;
            case 3: goto L33;
            case 4: goto L32;
            case 5: goto L31;
            case 6: goto L29;
            default: goto L40;
        };
    L29:
        zzbeg r13 = zzbep.zzlN;     // Catch: Throwable -> L41
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r13)).booleanValue() == false) goto L40;
    L31:
        AdFormat r14 = AdFormat.APP_OPEN_AD;     // Catch: Throwable -> L41
    L37:
        MediationConfiguration r1 = new MediationConfiguration(r14, r8);     // Catch: Throwable -> L41
        ArrayList r15 = new ArrayList();     // Catch: Throwable -> L41
        r15.add(r1);     // Catch: Throwable -> L41
        r11.collectSignals(new RtbSignalData((Context) ObjectWrapper.unwrap(r5), r15, r7, com.google.android.gms.ads.zzb.zzc(r9.zze, r9.zzb, r9.zza)), r0);     // Catch: Throwable -> L41
        return;
    L32:
        r14 = AdFormat.NATIVE;     // Catch: Throwable -> L41
        goto L37
    L33:
        r14 = AdFormat.REWARDED_INTERSTITIAL;     // Catch: Throwable -> L41
        goto L37
    L34:
        r14 = AdFormat.REWARDED;     // Catch: Throwable -> L41
        goto L37
    L35:
        r14 = AdFormat.INTERSTITIAL;     // Catch: Throwable -> L41
        goto L37
    L36:
        r14 = AdFormat.BANNER;     // Catch: Throwable -> L41
    L40:
        throw new IllegalArgumentException("Internal Error");     // Catch: Throwable -> L41
    L6:
        if (r6.equals("rewarded_interstitial") == false) goto L26;
        r12 = 3;
        goto L27
    L9:
        if (r6.equals("app_open_ad") == false) goto L26;
        r12 = 6;
        goto L27
    L12:
        if (r6.equals("app_open") == false) goto L26;
        r12 = 5;
        goto L27
    L15:
        if (r6.equals("interstitial") == false) goto L26;
        r12 = 1;
        goto L27
    L18:
        if (r6.equals("rewarded") == false) goto L26;
        r12 = 2;
        goto L27
    L21:
        if (r6.equals("native") == false) goto L26;
        r12 = 4;
        goto L27
    L24:
        if (r6.equals("banner") == false) goto L26;
        r12 = 0;
    L41:
        th = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("Error generating signals for RTB", th);
        zzbrc.zza(r5, th, "adapter.collectSignals");
        throw new RemoteException();
    }

    @Override // com.google.android.gms.internal.ads.zzbte
    public final void zzi(String r17, String r18, com.google.android.gms.ads.internal.client.zzl r19, IObjectWrapper r20, zzbsp r21, zzbrl r22) throws RemoteException {
        zzbto r2 = new zzbto(this, r21, r22);     // Catch: Throwable -> L5
        this.zza.loadRtbAppOpenAd(new MediationAppOpenAdConfiguration((Context) ObjectWrapper.unwrap(r20), r17, zzw(r18), zzv(r19), zzx(r19), r19.zzk, r19.zzg, r19.zzt, zzy(r18, r19), this.zze), r2);     // Catch: Throwable -> L5
        return;
    L5:
        th = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("Adapter failed to render app open ad.", th);
        zzbrc.zza(r20, th, "adapter.loadRtbAppOpenAd");
        throw new RemoteException();
    }

    @Override // com.google.android.gms.internal.ads.zzbte
    public final void zzj(String r18, String r19, com.google.android.gms.ads.internal.client.zzl r20, IObjectWrapper r21, zzbss r22, zzbrl r23, com.google.android.gms.ads.internal.client.zzq r24) throws RemoteException {
        zzbtj r3 = new zzbtj(this, r22, r23);     // Catch: Throwable -> L5
        this.zza.loadRtbBannerAd(new MediationBannerAdConfiguration((Context) ObjectWrapper.unwrap(r21), r18, zzw(r19), zzv(r20), zzx(r20), r20.zzk, r20.zzg, r20.zzt, zzy(r19, r20), com.google.android.gms.ads.zzb.zzc(r24.zze, r24.zzb, r24.zza), this.zze), r3);     // Catch: Throwable -> L5
        return;
    L5:
        th = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("Adapter failed to render banner ad.", th);
        zzbrc.zza(r21, th, "adapter.loadRtbBannerAd");
        throw new RemoteException();
    }

    @Override // com.google.android.gms.internal.ads.zzbte
    public final void zzk(String r18, String r19, com.google.android.gms.ads.internal.client.zzl r20, IObjectWrapper r21, zzbss r22, zzbrl r23, com.google.android.gms.ads.internal.client.zzq r24) throws RemoteException {
        zzbtk r3 = new zzbtk(this, r22, r23);     // Catch: Throwable -> L5
        this.zza.loadRtbInterscrollerAd(new MediationBannerAdConfiguration((Context) ObjectWrapper.unwrap(r21), r18, zzw(r19), zzv(r20), zzx(r20), r20.zzk, r20.zzg, r20.zzt, zzy(r19, r20), com.google.android.gms.ads.zzb.zzc(r24.zze, r24.zzb, r24.zza), this.zze), r3);     // Catch: Throwable -> L5
        return;
    L5:
        th = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("Adapter failed to render interscroller ad.", th);
        zzbrc.zza(r21, th, "adapter.loadRtbInterscrollerAd");
        throw new RemoteException();
    }

    @Override // com.google.android.gms.internal.ads.zzbte
    public final void zzl(String r17, String r18, com.google.android.gms.ads.internal.client.zzl r19, IObjectWrapper r20, zzbsv r21, zzbrl r22) throws RemoteException {
        zzbtl r2 = new zzbtl(this, r21, r22);     // Catch: Throwable -> L5
        this.zza.loadRtbInterstitialAd(new MediationInterstitialAdConfiguration((Context) ObjectWrapper.unwrap(r20), r17, zzw(r18), zzv(r19), zzx(r19), r19.zzk, r19.zzg, r19.zzt, zzy(r18, r19), this.zze), r2);     // Catch: Throwable -> L5
        return;
    L5:
        th = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("Adapter failed to render interstitial ad.", th);
        zzbrc.zza(r20, th, "adapter.loadRtbInterstitialAd");
        throw new RemoteException();
    }

    @Override // com.google.android.gms.internal.ads.zzbte
    public final void zzm(String r9, String r10, com.google.android.gms.ads.internal.client.zzl r11, IObjectWrapper r12, zzbsy r13, zzbrl r14) throws RemoteException {
        zzn(r9, r10, r11, r12, r13, r14, null);
    }

    @Override // com.google.android.gms.internal.ads.zzbte
    public final void zzn(String r20, String r21, com.google.android.gms.ads.internal.client.zzl r22, IObjectWrapper r23, zzbsy r24, zzbrl r25, zzbhk r26) throws RemoteException {
        zzbtm r0 = new zzbtm(this, r24, r25);     // Catch: Throwable -> L5
        this.zza.loadRtbNativeAdMapper(new MediationNativeAdConfiguration((Context) ObjectWrapper.unwrap(r23), r20, zzw(r21), zzv(r22), zzx(r22), r22.zzk, r22.zzg, r22.zzt, zzy(r21, r22), this.zze, r26), r0);     // Catch: Throwable -> L5
        return;
    L5:
        th = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("Adapter failed to render native ad.", th);
        zzbrc.zza(r23, th, "adapter.loadRtbNativeAdMapper");
        String r1 = th.getMessage();
        if (TextUtils.isEmpty(r1) == true) goto L16;
        if (r1.equals("Method is not found") == false) goto L16;
        zzbtn r2 = new zzbtn(this, r24, r25);     // Catch: Throwable -> L12
        this.zza.loadRtbNativeAd(new MediationNativeAdConfiguration((Context) ObjectWrapper.unwrap(r23), r20, zzw(r21), zzv(r22), zzx(r22), r22.zzk, r22.zzg, r22.zzt, zzy(r21, r22), this.zze, r26), r2);     // Catch: Throwable -> L12
        return;
    L12:
        th = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("Adapter failed to render native ad.", th);
        zzbrc.zza(r23, th, "adapter.loadRtbNativeAd");
        throw new RemoteException();
    L16:
        throw new RemoteException();
    }

    @Override // com.google.android.gms.internal.ads.zzbte
    public final void zzo(String r17, String r18, com.google.android.gms.ads.internal.client.zzl r19, IObjectWrapper r20, zzbtb r21, zzbrl r22) throws RemoteException {
        zzbtq r2 = new zzbtq(this, r21, r22);     // Catch: Throwable -> L5
        this.zza.loadRtbRewardedInterstitialAd(new MediationRewardedAdConfiguration((Context) ObjectWrapper.unwrap(r20), r17, zzw(r18), zzv(r19), zzx(r19), r19.zzk, r19.zzg, r19.zzt, zzy(r18, r19), this.zze), r2);     // Catch: Throwable -> L5
        return;
    L5:
        th = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("Adapter failed to render rewarded interstitial ad.", th);
        zzbrc.zza(r20, th, "adapter.loadRtbRewardedInterstitialAd");
        throw new RemoteException();
    }

    @Override // com.google.android.gms.internal.ads.zzbte
    public final void zzp(String r17, String r18, com.google.android.gms.ads.internal.client.zzl r19, IObjectWrapper r20, zzbtb r21, zzbrl r22) throws RemoteException {
        zzbtq r2 = new zzbtq(this, r21, r22);     // Catch: Throwable -> L5
        this.zza.loadRtbRewardedAd(new MediationRewardedAdConfiguration((Context) ObjectWrapper.unwrap(r20), r17, zzw(r18), zzv(r19), zzx(r19), r19.zzk, r19.zzg, r19.zzt, zzy(r18, r19), this.zze), r2);     // Catch: Throwable -> L5
        return;
    L5:
        th = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("Adapter failed to render rewarded ad.", th);
        zzbrc.zza(r20, th, "adapter.loadRtbRewardedAd");
        throw new RemoteException();
    }

    @Override // com.google.android.gms.internal.ads.zzbte
    public final void zzq(String r1) {
        this.zze = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzbte
    public final boolean zzr(IObjectWrapper r3) throws RemoteException {
        MediationAppOpenAd r0 = this.zzd;
        if (r0 != null) goto L12;
        return false;
    L12:
        r0.showAd((Context) ObjectWrapper.unwrap(r3));     // Catch: Throwable -> L6
        return true;
    L6:
        th = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("", th);
        zzbrc.zza(r3, th, "adapter.showRtbAppOpenAd");
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzbte
    public final boolean zzs(IObjectWrapper r3) throws RemoteException {
        MediationInterstitialAd r0 = this.zzb;
        if (r0 != null) goto L12;
        return false;
    L12:
        r0.showAd((Context) ObjectWrapper.unwrap(r3));     // Catch: Throwable -> L6
        return true;
    L6:
        th = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("", th);
        zzbrc.zza(r3, th, "adapter.showRtbInterstitialAd");
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzbte
    public final boolean zzt(IObjectWrapper r3) throws RemoteException {
        MediationRewardedAd r0 = this.zzc;
        if (r0 != null) goto L12;
        return false;
    L12:
        r0.showAd((Context) ObjectWrapper.unwrap(r3));     // Catch: Throwable -> L6
        return true;
    L6:
        th = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("", th);
        zzbrc.zza(r3, th, "adapter.showRtbRewardedAd");
        return true;
    }
}
