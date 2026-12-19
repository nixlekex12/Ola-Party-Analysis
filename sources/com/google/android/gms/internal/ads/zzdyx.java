package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.ViewGroup;
import androidx.annotation.VisibleForTesting;
import com.google.ads.mediation.admob.AdMobAdapter;
import com.google.android.gms.ads.AdLoader;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.ResponseInfo;
import com.google.android.gms.ads.appopen.AppOpenAd;
import com.google.android.gms.ads.interstitial.InterstitialAd;
import com.google.android.gms.ads.nativead.NativeAd;
import com.google.android.gms.ads.rewarded.RewardedAd;
import com.google.android.gms.ads.rewardedinterstitial.RewardedInterstitialAd;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdyx extends com.google.android.gms.ads.internal.client.zzdi {

    @VisibleForTesting
    final Map zza;
    private final Context zzb;
    private final WeakReference zzc;
    private final zzdyl zzd;
    private final zzgge zze;
    private final zzdyy zzf;
    private zzdya zzg;

    zzdyx(Context r2, WeakReference r3, zzdyl r4, zzdyy r5, zzgge r6) {
        this.zza = new HashMap();
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
        this.zze = r6;
        this.zzf = r5;
    }

    static /* bridge */ /* synthetic */ zzdyl zzb(zzdyx r0) {
        return r0.zzd;
    }

    static /* bridge */ /* synthetic */ String zzc(Object r0) {
        return zzl(r0);
    }

    static /* bridge */ /* synthetic */ void zzd(zzdyx r0, String r1, String r2) {
        r0.zzm(r1, r2);
    }

    private final Context zzj() {
        Context r0 = (Context) this.zzc.get();
        if (r0 == null) goto L5;
        return r0;
    L5:
        return this.zzb;
    }

    private static AdRequest zzk() {
        Bundle r0 = new Bundle();
        r0.putString("request_origin", "inspector_ooct");
        return new AdRequest.Builder().addNetworkExtrasBundle(AdMobAdapter.class, r0).build();
    }

    private static String zzl(Object r1) {
        if ((r1 instanceof LoadAdError) == false) goto L6;
        ResponseInfo r2 = ((LoadAdError) r1).getResponseInfo();
    L23:
        if (r2 == null) goto L35;
        com.google.android.gms.ads.internal.client.zzdn r3 = r2.zzc();
        if (r3 == null) goto L34;
        return r3.zzh();
    L36:
        return "";
    L34:
        return "";
    L35:
        return "";
    L6:
        if ((r1 instanceof AppOpenAd) == false) goto L9;
        r2 = ((AppOpenAd) r1).getResponseInfo();
        goto L23
    L9:
        if ((r1 instanceof InterstitialAd) == false) goto L12;
        r2 = ((InterstitialAd) r1).getResponseInfo();
        goto L23
    L12:
        if ((r1 instanceof RewardedAd) == false) goto L15;
        r2 = ((RewardedAd) r1).getResponseInfo();
        goto L23
    L15:
        if ((r1 instanceof RewardedInterstitialAd) == false) goto L18;
        r2 = ((RewardedInterstitialAd) r1).getResponseInfo();
        goto L23
    L18:
        if ((r1 instanceof AdView) == false) goto L21;
        r2 = ((AdView) r1).getResponseInfo();
        goto L23
    L21:
        if ((r1 instanceof NativeAd) == false) goto L29;
        r2 = ((NativeAd) r1).getResponseInfo();
        goto L23
    L29:
        return "";
    }

    private final synchronized void zzm(String r3, String r4) {
        monitor-enter(this);
        com.google.common.util.concurrent.m r5 = this.zzg.zzb(r3);     // Catch: Throwable -> L7 NullPointerException -> L9
        zzgft.zzr(r5, new zzdyv(this, r4), this.zze);     // Catch: Throwable -> L7
        monitor-exit(this);
        return;
    L7:
        th = move-exception;
        throw th;
    L9:
        e = move-exception;
        com.google.android.gms.ads.internal.zzu.zzo().zzw(e, "OutOfContextTester.setAdAsOutOfContext");     // Catch: Throwable -> L7
        this.zzd.zzk(r4);     // Catch: Throwable -> L7
    }

    private final synchronized void zzn(String r3, String r4) {
        monitor-enter(this);
        com.google.common.util.concurrent.m r5 = this.zzg.zzb(r3);     // Catch: Throwable -> L7 NullPointerException -> L9
        zzgft.zzr(r5, new zzdyw(this, r4), this.zze);     // Catch: Throwable -> L7
        monitor-exit(this);
        return;
    L7:
        th = move-exception;
        throw th;
    L9:
        e = move-exception;
        com.google.android.gms.ads.internal.zzu.zzo().zzw(e, "OutOfContextTester.setAdAsShown");     // Catch: Throwable -> L7
        this.zzd.zzk(r4);     // Catch: Throwable -> L7
    }

    @Override // com.google.android.gms.ads.internal.client.zzdj
    public final void zze(String r3, IObjectWrapper r4, IObjectWrapper r5) {
        Context r6 = (Context) ObjectWrapper.unwrap(r4);
        ViewGroup r7 = (ViewGroup) ObjectWrapper.unwrap(r5);
        if (r6 == null) goto L17;
        if (r7 == null) goto L19;
        Object r0 = this.zza.get(r3);
        if (r0 == null) goto L10;
        this.zza.remove(r3);
    L10:
        if ((r0 instanceof AdView) == false) goto L14;
        zzdyy.zza(r6, r7, (AdView) r0);
        return;
    L14:
        if ((r0 instanceof NativeAd) == false) goto L18;
        zzdyy.zzb(r6, r7, (NativeAd) r0);
        return;
    L18:
        return;
    L19:
        return;
    }

    public final void zzf(zzdya r1) {
        this.zzg = r1;
    }

    protected final synchronized void zzg(String r2, Object r3, String r4) {
        monitor-enter(this);
        this.zza.put(r2, r3);     // Catch: Throwable -> L6
        zzm(zzl(r3), r4);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized void zzh(final String r7, String r8, final String r9) {
        monitor-enter(this);
    L51:
        th = move-exception;
        throw th;
    L4:
        switch(r8.hashCode()) {
            case -1999289321: goto L22;
            case -1372958932: goto L19;
            case -428325382: goto L16;
            case 543046670: goto L13;
            case 1854800829: goto L10;
            case 1951953708: goto L7;
            default: goto L24;
        };     // Catch: Throwable -> L51
    L24:
        byte r10 = -1;
    L25:
        if (r10 == 0) goto L48;
        if (r10 == 1) goto L45;
        if (r10 == 2) goto L42;
        if (r10 == 3) goto L39;
        if (r10 == 4) goto L36;
        if (r10 == 5) goto L33;
        monitor-exit(this);
        return;
    L33:
        RewardedInterstitialAd.load(zzj(), r7, zzk(), new zzdyt(this, r7, r9));     // Catch: Throwable -> L51
        monitor-exit(this);
        return;
    L36:
        RewardedAd.load(zzj(), r7, zzk(), new zzdys(this, r7, r9));     // Catch: Throwable -> L51
        monitor-exit(this);
        return;
    L39:
        AdLoader.Builder r11 = new AdLoader.Builder(zzj(), r7);     // Catch: Throwable -> L51
        r11.forNativeAd(new zzdym(this, r7, r9));     // Catch: Throwable -> L51
        r11.withAdListener(new zzdyu(this, r9));     // Catch: Throwable -> L51
        r11.build().loadAd(zzk());     // Catch: Throwable -> L51
        monitor-exit(this);
        return;
    L42:
        InterstitialAd.load(zzj(), r7, zzk(), new zzdyr(this, r7, r9));     // Catch: Throwable -> L51
        monitor-exit(this);
        return;
    L45:
        AdView r12 = new AdView(zzj());     // Catch: Throwable -> L51
        r12.setAdSize(AdSize.BANNER);     // Catch: Throwable -> L51
        r12.setAdUnitId(r7);     // Catch: Throwable -> L51
        r12.setAdListener(new zzdyq(this, r7, r12, r9));     // Catch: Throwable -> L51
        r12.loadAd(zzk());     // Catch: Throwable -> L51
        monitor-exit(this);
        return;
    L48:
        AppOpenAd.load(zzj(), r7, zzk(), 1, new zzdyp(this, r7, r9));     // Catch: Throwable -> L51
        monitor-exit(this);
        return;
    L7:
        if (r8.equals("BANNER") == false) goto L24;
        r10 = 1;
        goto L25
    L10:
        if (r8.equals("REWARDED_INTERSTITIAL") == false) goto L24;
        r10 = 5;
        goto L25
    L13:
        if (r8.equals("REWARDED") == false) goto L24;
        r10 = 4;
        goto L25
    L16:
        if (r8.equals("APP_OPEN_AD") == false) goto L24;
        r10 = 0;
        goto L25
    L19:
        if (r8.equals("INTERSTITIAL") == false) goto L24;
        r10 = 2;
        goto L25
    L22:
        if (r8.equals("NATIVE") == false) goto L24;
        r10 = 3;
        goto L25
    }

    public final synchronized void zzi(String r5, String r6) {
        monitor-enter(this);
        Activity r0 = this.zzd.zzg();     // Catch: Throwable -> L50
        if (r0 == null) goto L48;
        Object r1 = this.zza.get(r5);     // Catch: Throwable -> L50
        if (r1 == null) goto L48;
        zzbeg r2 = zzbep.zzjt;     // Catch: Throwable -> L50
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r2)).booleanValue() == true) goto L11;
    L18:
        this.zza.remove(r5);     // Catch: Throwable -> L50
    L19:
        zzn(zzl(r1), r6);     // Catch: Throwable -> L50
        if ((r1 instanceof AppOpenAd) == false) goto L25;
        ((AppOpenAd) r1).show(r0);     // Catch: Throwable -> L50
        monitor-exit(this);
        return;
    L25:
        if ((r1 instanceof InterstitialAd) == false) goto L30;
        ((InterstitialAd) r1).show(r0);     // Catch: Throwable -> L50
        monitor-exit(this);
        return;
    L30:
        if ((r1 instanceof RewardedAd) == false) goto L35;
        ((RewardedAd) r1).show(r0, new zzdyn());     // Catch: Throwable -> L50
        monitor-exit(this);
        return;
    L35:
        if ((r1 instanceof RewardedInterstitialAd) == false) goto L40;
        ((RewardedInterstitialAd) r1).show(r0, new zzdyo());     // Catch: Throwable -> L50
        monitor-exit(this);
        return;
    L40:
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r2)).booleanValue() == false) goto L48;
        if ((r1 instanceof AdView) == false) goto L44;
    L45:
        Intent r7 = new Intent();     // Catch: Throwable -> L50
        Context r3 = zzj();     // Catch: Throwable -> L50
        r7.setClassName(r3, "com.google.android.gms.ads.OutOfContextTestingActivity");     // Catch: Throwable -> L50
        r7.putExtra("adUnit", r5);     // Catch: Throwable -> L50
        com.google.android.gms.ads.internal.zzu.zzp();     // Catch: Throwable -> L50
        com.google.android.gms.ads.internal.util.zzt.zzT(r3, r7);     // Catch: Throwable -> L50
        monitor-exit(this);
        return;
    L44:
        if ((r1 instanceof NativeAd) == false) goto L48;
    L11:
        if ((r1 instanceof AppOpenAd) == true) goto L18;
        if ((r1 instanceof InterstitialAd) == true) goto L18;
        if ((r1 instanceof RewardedAd) == true) goto L18;
        if ((r1 instanceof RewardedInterstitialAd) == false) goto L19;
    L48:
        monitor-exit(this);
        return;
    L50:
        th = move-exception;
        throw th;
    }
}
