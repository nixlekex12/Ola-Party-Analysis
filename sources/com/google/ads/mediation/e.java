package com.google.ads.mediation;

import androidx.annotation.VisibleForTesting;
import com.google.android.gms.ads.AdListener;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.formats.UnifiedNativeAd;
import com.google.android.gms.ads.formats.zzf;
import com.google.android.gms.ads.formats.zzg;
import com.google.android.gms.ads.formats.zzi;
import com.google.android.gms.ads.mediation.MediationNativeListener;
import com.google.android.gms.internal.ads.zzbiq;

/* JADX INFO: loaded from: classes2.dex */
@VisibleForTesting
final class e extends AdListener implements zzi, zzg, zzf {

    @VisibleForTesting
    final AbstractAdViewAdapter a;

    @VisibleForTesting
    final MediationNativeListener b;

    public e(AbstractAdViewAdapter r1, MediationNativeListener r2) {
        this.a = r1;
        this.b = r2;
    }

    @Override // com.google.android.gms.ads.AdListener, com.google.android.gms.ads.internal.client.zza
    public final void onAdClicked() {
        this.b.onAdClicked(this.a);
    }

    @Override // com.google.android.gms.ads.AdListener
    public final void onAdClosed() {
        this.b.onAdClosed(this.a);
    }

    @Override // com.google.android.gms.ads.AdListener
    public final void onAdFailedToLoad(LoadAdError r3) {
        this.b.onAdFailedToLoad(this.a, r3);
    }

    @Override // com.google.android.gms.ads.AdListener
    public final void onAdImpression() {
        this.b.onAdImpression(this.a);
    }

    @Override // com.google.android.gms.ads.AdListener
    public final void onAdLoaded() {
    }

    @Override // com.google.android.gms.ads.AdListener
    public final void onAdOpened() {
        this.b.onAdOpened(this.a);
    }

    @Override // com.google.android.gms.ads.formats.zzi
    public final void zza(UnifiedNativeAd r3) {
        a r0 = new a(r3);
        this.b.onAdLoaded(this.a, r0);
    }

    @Override // com.google.android.gms.ads.formats.zzf
    public final void zzb(zzbiq r3, String r4) {
        this.b.zze(this.a, r3, r4);
    }

    @Override // com.google.android.gms.ads.formats.zzg
    public final void zzc(zzbiq r3) {
        this.b.zzd(this.a, r3);
    }
}
