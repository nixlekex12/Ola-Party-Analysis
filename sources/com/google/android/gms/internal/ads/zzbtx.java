package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.browser.customtabs.CustomTabsIntent;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.ads.mediation.MediationAdRequest;
import com.google.android.gms.ads.mediation.MediationInterstitialAdapter;
import com.google.android.gms.ads.mediation.MediationInterstitialListener;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbtx implements MediationInterstitialAdapter {
    private Activity zza;
    private MediationInterstitialListener zzb;
    private Uri zzc;

    public zzbtx() {
    }

    static /* bridge */ /* synthetic */ Activity zza(zzbtx r0) {
        return r0.zza;
    }

    static /* bridge */ /* synthetic */ MediationInterstitialListener zzb(zzbtx r0) {
        return r0.zzb;
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdapter
    public final void onDestroy() {
        com.google.android.gms.ads.internal.util.client.zzm.zze("Destroying AdMobCustomTabsAdapter adapter.");
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdapter
    public final void onPause() {
        com.google.android.gms.ads.internal.util.client.zzm.zze("Pausing AdMobCustomTabsAdapter adapter.");
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdapter
    public final void onResume() {
        com.google.android.gms.ads.internal.util.client.zzm.zze("Resuming AdMobCustomTabsAdapter adapter.");
    }

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialAdapter
    public final void requestInterstitialAd(Context r1, MediationInterstitialListener r2, Bundle r3, MediationAdRequest r4, Bundle r5) {
        this.zzb = r2;
        if (r2 != null) goto L7;
        com.google.android.gms.ads.internal.util.client.zzm.zzj("Listener not set for mediation. Returning.");
        return;
    L7:
        if ((r1 instanceof Activity) == true) goto L9;
        com.google.android.gms.ads.internal.util.client.zzm.zzj("AdMobCustomTabs can only work with Activity context. Bailing out.");
        this.zzb.onAdFailedToLoad(this, 0);
        return;
    L9:
        if (zzbfm.zzg(r1) == true) goto L12;
        com.google.android.gms.ads.internal.util.client.zzm.zzj("Default browser does not support custom tabs. Bailing out.");
        this.zzb.onAdFailedToLoad(this, 0);
        return;
    L12:
        String r6 = r3.getString("tab_url");
        if (TextUtils.isEmpty(r6) == false) goto L16;
        com.google.android.gms.ads.internal.util.client.zzm.zzj("The tab_url retrieved from mediation metadata is empty. Bailing out.");
        this.zzb.onAdFailedToLoad(this, 0);
        return;
    L16:
        this.zza = (Activity) r1;
        this.zzc = Uri.parse(r6);
        this.zzb.onAdLoaded(this);
    }

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialAdapter
    public final void showInterstitial() {
        CustomTabsIntent r0 = new CustomTabsIntent.b().a();
        r0.a.setData(this.zzc);
        AdOverlayInfoParcel r1 = new AdOverlayInfoParcel(new com.google.android.gms.ads.internal.overlay.zzc(r0.a, null), null, new zzbtv(this), null, new VersionInfoParcel(0, 0, false), null, null);
        com.google.android.gms.ads.internal.util.zzt.zza.post(new zzbtw(this, r1));
        com.google.android.gms.ads.internal.zzu.zzo().zzq();
    }
}
