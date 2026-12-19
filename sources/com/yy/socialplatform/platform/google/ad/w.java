package com.yy.socialplatform.platform.google.ad;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.appsflyer.adrevenue.adnetworks.admob.AppsFlyerAdMobWrapper;
import com.google.ads.mediation.admob.AdMobAdapter;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.AdInspectorError;
import com.google.android.gms.ads.AdListener;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.AdValue;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.FullScreenContentCallback;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.MobileAds;
import com.google.android.gms.ads.OnUserEarnedRewardListener;
import com.google.android.gms.ads.interstitial.InterstitialAd;
import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback;
import com.google.android.gms.ads.rewarded.RewardItem;
import com.google.android.gms.ads.rewarded.RewardedAd;
import com.google.android.gms.ads.rewarded.RewardedAdLoadCallback;
import com.google.android.gms.ads.rewarded.ServerSideVerificationOptions;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.base.utils.a1;
import com.yy.base.utils.p1;
import com.yy.base.utils.w0;
import com.yy.hiyo.proto.p0;
import com.yy.socialplatform.platform.appsflyer.AppsFlyerAdRevenueManager;
import com.yy.socialplatform.platform.google.ad.appopen.GoogleAppOpenAdManager;
import com.yy.socialplatformbase.data.AdvertiseType;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import net.matrix.advert.api.mgr.WatchAdReportReq;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public class w {
    private final String a;
    private final Context b;
    private final Map<String, AdView> c;

    class a extends AdListener {
        final /* synthetic */ AdView a;
        final /* synthetic */ String b;
        final /* synthetic */ ViewGroup c;
        final /* synthetic */ com.yy.socialplatformbase.callback.c d;
        final /* synthetic */ com.yy.socialplatformbase.data.a f;
        final /* synthetic */ w g;

        a(w r1, AdView r2, String r3, ViewGroup r4, com.yy.socialplatformbase.callback.c r5, com.yy.socialplatformbase.data.a r6) {
            this.g = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
            this.f = r6;
        }

        public static /* synthetic */ void a(View r0) {
            e(r0);
        }

        public static /* synthetic */ void b(String r0, ViewGroup r1, AdView r2) {
            d(r0, r1, r2);
        }

        public static /* synthetic */ void c(ViewGroup r0, AdView r1) {
            f(r0, r1);
        }

        private static /* synthetic */ void d(String r2, ViewGroup r3, AdView r4) {
            com.yy.base.featurelog.d.b("FTAdvGoogle", "loadBannerAd fail and remove views placementId: %s", new Object[]{r2});
            r3.removeView(r4);
        }

        private static /* synthetic */ void e(View r0) {
            com.yy.framework.extension.d.a(r0);
        }

        private static /* synthetic */ void f(ViewGroup r3, AdView r4) {
            int r0 = r3.getChildCount();
            int r1 = 0;
        L3:
            if (r1 >= r0) goto L10;
            final View r2 = r3.getChildAt(r1);
            if (r2 == null) goto L9;
            if (r2 == r4) goto L9;
            r2.setVisibility(8);
            r2.post(new v(r2));
            return;
        L9:
            r1 = r1 + 1;
            goto L3
        }

        @Override // com.google.android.gms.ads.AdListener, com.google.android.gms.ads.internal.client.zza
        public void onAdClicked() {
            com.yy.base.featurelog.d.b("FTAdvGoogle", "loadBannerAd onAdClicked", new Object[0]);
            com.yy.socialplatformbase.callback.c r0 = this.d;
            if (r0 == null) goto L6;
            r0.onAdClicked();
            return;
        }

        @Override // com.google.android.gms.ads.AdListener
        public void onAdClosed() {
            com.yy.base.featurelog.d.b("FTAdvGoogle", "loadBannerAd onAdClosed", new Object[0]);
            this.a.destroy();
            w.n(this.g).remove(this.b);
        }

        @Override // com.google.android.gms.ads.AdListener
        public void onAdFailedToLoad(LoadAdError r5) {
            com.yy.base.featurelog.d.b("FTAdvGoogle", "loadBannerAd %s onAdFailedToLoad %d", new Object[]{this.b, Integer.valueOf(r5.getCode())});
            this.a.setVisibility(8);
            final ViewGroup r0 = this.c;
            final String r1 = this.b;
            final AdView r2 = this.a;
            r0.post(new t(r1, r0, r2));
            com.yy.socialplatformbase.callback.c r3 = this.d;
            if (r3 == null) goto L6;
            r3.onError(r5.getCode(), r5.getMessage());
            return;
        }

        @Override // com.google.android.gms.ads.AdListener
        public void onAdImpression() {
            com.yy.base.featurelog.d.b("FTAdvGoogle", "loadBannerAd onAdImpression", new Object[0]);
            com.yy.socialplatformbase.callback.c r0 = this.d;
            if (r0 == null) goto L6;
            r0.h();
            return;
        }

        @Override // com.google.android.gms.ads.AdListener
        public void onAdLoaded() {
            com.yy.base.featurelog.d.b("FTAdvGoogle", "loadBannerAd onAdLoaded", new Object[0]);
            com.yy.socialplatformbase.callback.c r1 = this.d;
            if (r1 == null) goto L5;
            r1.n(this.f);
        L5:
            this.c.setVisibility(0);
            w.n(this.g).put(this.b, this.a);
            final ViewGroup r0 = this.c;
            final AdView r2 = this.a;
            r0.post(new u(r0, r2));
        }

        @Override // com.google.android.gms.ads.AdListener
        public void onAdOpened() {
            com.yy.base.featurelog.d.b("FTAdvGoogle", "loadBannerAd onAdOpened", new Object[0]);
        }
    }

    class b extends InterstitialAdLoadCallback {
        final /* synthetic */ com.yy.socialplatformbase.callback.a a;
        final /* synthetic */ String b;
        final /* synthetic */ w c;

        b(w r1, com.yy.socialplatformbase.callback.a r2, String r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.google.android.gms.ads.AdLoadCallback
        public void onAdFailedToLoad(@NonNull @NotNull LoadAdError r4) {
            super.onAdFailedToLoad(r4);
            com.yy.base.featurelog.d.a("FTAdvGoogle", "cacheInterstitialAd %s onInterstitialAdFailedToLoadcode=%d， domain=%s, reponseInfo=%s，cause=%s, msg =%s", new Object[]{this.b, Integer.valueOf(r4.getCode()), r4.getDomain(), r4.getResponseInfo(), r4.getCause(), r4.getMessage()});
            com.yy.socialplatformbase.callback.a r0 = this.a;
            if (r0 == null) goto L6;
            r0.onError(r4.getCode(), r4.getMessage());
            return;
        }

        /* JADX INFO: renamed from: onAdLoaded, reason: avoid collision after fix types in other method */
        public void onAdLoaded2(@NonNull @NotNull InterstitialAd r3) {
            super.onAdLoaded(r3);
            if (this.a == null) goto L6;
            com.yy.socialplatformbase.data.a r0 = new com.yy.socialplatformbase.data.a(this.b, r3);
            this.a.n(r0);
            return;
        }

        @Override // com.google.android.gms.ads.AdLoadCallback
        public /* bridge */ /* synthetic */ void onAdLoaded(@NonNull @NotNull InterstitialAd r1) {
            onAdLoaded2(r1);
        }
    }

    class c extends RewardedAdLoadCallback {
        final /* synthetic */ com.yy.socialplatformbase.callback.a a;
        final /* synthetic */ String b;
        final /* synthetic */ w c;

        c(w r1, com.yy.socialplatformbase.callback.a r2, String r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.google.android.gms.ads.AdLoadCallback
        public void onAdFailedToLoad(@NonNull @NotNull LoadAdError r4) {
            super.onAdFailedToLoad(r4);
            com.yy.base.featurelog.d.a("FTAdvGoogle", "cacheRewardedAd %s onRewardedVideoAdFailedToLoadcode=%d， domain=%s, reponseInfo=%s，cause=%s, msg =%s", new Object[]{this.b, Integer.valueOf(r4.getCode()), r4.getDomain(), r4.getResponseInfo(), r4.getCause(), r4.getMessage()});
            com.yy.socialplatformbase.callback.a r0 = this.a;
            if (r0 == null) goto L6;
            r0.onError(r4.getCode(), r4.getMessage());
            return;
        }

        /* JADX INFO: renamed from: onAdLoaded, reason: avoid collision after fix types in other method */
        public void onAdLoaded2(@NonNull @NotNull RewardedAd r3) {
            super.onAdLoaded(r3);
            if (this.a == null) goto L6;
            com.yy.socialplatformbase.data.a r0 = new com.yy.socialplatformbase.data.a(this.b, r3);
            this.a.n(r0);
            return;
        }

        @Override // com.google.android.gms.ads.AdLoadCallback
        public /* bridge */ /* synthetic */ void onAdLoaded(@NonNull @NotNull RewardedAd r1) {
            onAdLoaded2(r1);
        }
    }

    class d extends FullScreenContentCallback {
        boolean a;
        final /* synthetic */ com.yy.socialplatformbase.callback.c b;
        final /* synthetic */ w c;

        d(w r1, com.yy.socialplatformbase.callback.c r2) {
            this.c = r1;
            this.b = r2;
        }

        @Override // com.google.android.gms.ads.FullScreenContentCallback
        public void onAdClicked() {
            super.onAdClicked();
            com.yy.socialplatformbase.callback.c r0 = this.b;
            if (r0 == null) goto L6;
            r0.onAdClicked();
            return;
        }

        @Override // com.google.android.gms.ads.FullScreenContentCallback
        public void onAdDismissedFullScreenContent() {
            super.onAdDismissedFullScreenContent();
            com.yy.base.featurelog.d.b("FTAdvGoogle", "showRewardedAd onRewardedVideoAdClosed", new Object[0]);
            com.yy.socialplatformbase.callback.c r0 = this.b;
            if (r0 != null) goto L5;
            return;
        L5:
            if (this.a == false) goto L7;
            r0.onRewardedVideoClosed();
            return;
        L7:
            r0.onError(100000001, "reward failed");
        }

        @Override // com.google.android.gms.ads.FullScreenContentCallback
        public void onAdFailedToShowFullScreenContent(@NonNull @NotNull AdError r4) {
            super.onAdFailedToShowFullScreenContent(r4);
            com.yy.base.featurelog.d.a("FTAdvGoogle", "showRewardedAd onRewardedVideoAdFailedToLoad code=%d", new Object[]{Integer.valueOf(r4.getCode())});
            com.yy.socialplatformbase.callback.c r0 = this.b;
            if (r0 == null) goto L6;
            r0.onError(r4.getCode(), r4.getMessage());
            return;
        }

        @Override // com.google.android.gms.ads.FullScreenContentCallback
        public void onAdImpression() {
            super.onAdImpression();
            com.yy.base.featurelog.d.b("FTAdvGoogle", "showRewardedAd onRewardedVideoAdOpened", new Object[0]);
            com.yy.socialplatformbase.callback.c r0 = this.b;
            if (r0 == null) goto L6;
            r0.h();
            return;
        }

        @Override // com.google.android.gms.ads.FullScreenContentCallback
        public void onAdShowedFullScreenContent() {
            super.onAdShowedFullScreenContent();
            com.yy.base.featurelog.d.b("FTAdvGoogle", "showRewardedAd onRewarded", new Object[0]);
            this.a = true;
        }
    }

    class e implements OnUserEarnedRewardListener {
        final /* synthetic */ WatchAdReportReq a;
        final /* synthetic */ w b;

        e(w r1, WatchAdReportReq r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.google.android.gms.ads.OnUserEarnedRewardListener
        public void onUserEarnedReward(@NonNull @NotNull RewardItem r2) {
            r2.getAmount();
            r2.getType();
            w.o(this.b, this.a);
        }
    }

    class f extends FullScreenContentCallback {
        boolean a;
        final /* synthetic */ com.yy.socialplatformbase.callback.c b;
        final /* synthetic */ w c;

        f(w r1, com.yy.socialplatformbase.callback.c r2) {
            this.c = r1;
            this.b = r2;
        }

        @Override // com.google.android.gms.ads.FullScreenContentCallback
        public void onAdClicked() {
            super.onAdClicked();
            com.yy.socialplatformbase.callback.c r0 = this.b;
            if (r0 == null) goto L6;
            r0.onAdClicked();
            return;
        }

        @Override // com.google.android.gms.ads.FullScreenContentCallback
        public void onAdDismissedFullScreenContent() {
            super.onAdDismissedFullScreenContent();
            com.yy.base.featurelog.d.b("FTAdvGoogle", "showInterstitialAd onAdDismissedFullScreenContent", new Object[0]);
            com.yy.socialplatformbase.callback.c r0 = this.b;
            if (r0 != null) goto L5;
            return;
        L5:
            if (this.a == false) goto L7;
            r0.onInterstitialDismissed();
            return;
        L7:
            r0.onError(100000001, "reward failed");
        }

        @Override // com.google.android.gms.ads.FullScreenContentCallback
        public void onAdFailedToShowFullScreenContent(@NonNull @NotNull AdError r4) {
            super.onAdFailedToShowFullScreenContent(r4);
            com.yy.base.featurelog.d.a("FTAdvGoogle", "showInterstitialAd onAdFailedToShowFullScreenContent code=%d", new Object[]{Integer.valueOf(r4.getCode())});
            com.yy.socialplatformbase.callback.c r0 = this.b;
            if (r0 == null) goto L6;
            r0.onError(r4.getCode(), r4.getMessage());
            return;
        }

        @Override // com.google.android.gms.ads.FullScreenContentCallback
        public void onAdImpression() {
            super.onAdImpression();
            com.yy.base.featurelog.d.b("FTAdvGoogle", "showInterstitialAd onAdImpression", new Object[0]);
            com.yy.socialplatformbase.callback.c r0 = this.b;
            if (r0 == null) goto L6;
            r0.h();
            return;
        }

        @Override // com.google.android.gms.ads.FullScreenContentCallback
        public void onAdShowedFullScreenContent() {
            super.onAdShowedFullScreenContent();
            com.yy.base.featurelog.d.b("FTAdvGoogle", "showInterstitialAd onInterstitial", new Object[0]);
            this.a = true;
            com.yy.socialplatformbase.callback.c r0 = this.b;
            if (r0 == null) goto L6;
            r0.m();
            return;
        }
    }

    public interface g {
        void onError(Throwable r1);
    }

    public w(Context r4) {
        this.a = "FTAdvGoogle.GoogleAdManager";
        this.c = new HashMap();
        com.yy.base.logger.m.l("FTAdvGoogle.GoogleAdManager", "new instance", new Object[0]);
        this.b = r4;
    }

    private /* synthetic */ Unit A(String r1, com.yy.socialplatformbase.a.b r2, com.yy.socialplatformbase.callback.a r3, Bundle r4) {
        t(r1, r2, r3, r4);
        return Unit.a;
    }

    private /* synthetic */ Unit B(com.yy.socialplatformbase.callback.c r8, int r9, com.yy.socialplatformbase.data.a r10, String r11, ViewGroup r12, int r13, com.yy.socialplatformbase.a.b r14, Boolean r15) {
        com.yy.base.logger.m.l("FTAdvGoogle.GoogleAdManager", "loadAd afterInit %s", new Object[]{r15});
        if (r15.booleanValue() == true) goto L8;
        if (r8 == null) goto L6;
        r8.onError(99999997, "sdk init error");
    L6:
        return null;
    L8:
        if (r9 != AdvertiseType.nativeBanner.getValue()) goto L11;
    L36:
        return null;
    L11:
        if (r9 != AdvertiseType.nativeAd.getValue()) goto L17;
        if (r10 == null) goto L14;
        GoogleNativeAdManager.a.l(r11, r12, r8, r10);
        goto L36
    L14:
        if (r8 == null) goto L36;
    L15:
        r8.onError(99999996, "no cache");
        goto L36
    L17:
        if (r9 != AdvertiseType.smallBanner.getValue()) goto L20;
        M(r11, r12, r8, r13, r14);
        goto L36
    L20:
        if (r9 != AdvertiseType.motivation.getValue()) goto L26;
        if (r10 == null) goto L23;
        U(r10, r8, r14.c, r14.d);
        goto L36
    L23:
        if (r8 == null) goto L36;
    L26:
        if (r9 != AdvertiseType.interstitial.getValue()) goto L32;
        if (r10 == null) goto L29;
        T(r10, r8);
        goto L36
    L29:
        if (r8 == null) goto L36;
    L32:
        if (r9 != AdvertiseType.AppOpen.getValue()) goto L34;
        GoogleAppOpenAdManager.a.u(r11, this.b, r8);
        goto L36
    L34:
        if (r8 == null) goto L36;
        r8.onError(99999993, "");
        goto L36
    }

    private static /* synthetic */ Unit C(AdView r0, AdValue r1, AppsFlyerAdMobWrapper r2) {
        r2.recordImpression(r0, r1);
        return Unit.a;
    }

    private static /* synthetic */ void D(final AdView r2, com.yy.socialplatformbase.data.a r3, final AdValue r4) {
        AppsFlyerAdRevenueManager.a.c(new s(r2, r4));
        GoogleAdHelperKt.a(r4, r3, r2.getResponseInfo());
    }

    private static /* synthetic */ Unit E(AdRequest.Builder r1, AdView r2, Bundle r3) {
        if (r3 == null) goto L11;
        r1.addNetworkExtrasBundle(AdMobAdapter.class, r3);
    L11:
        r2.loadAd(r1.build());     // Catch: Exception -> L7
    L10:
        return Unit.a;
    L7:
        e = move-exception;
        com.yy.base.featurelog.d.a("FTAdvGoogle", "loadBannerAd exception=%s", new Object[]{e.toString()});
        goto L10
    }

    private static /* synthetic */ void F(AdInspectorError r2) {
        com.yy.base.logger.m.d("FTAdvGoogle", "openAdInspector error%s", new Object[]{r2});
    }

    private /* synthetic */ Unit G(Boolean r2) {
        if (r2.booleanValue() == false) goto L7;
        MobileAds.openAdInspector(this.b, new j());
        return null;
    L7:
        return null;
    }

    private static /* synthetic */ void H(final InterstitialAd r2, com.yy.socialplatformbase.data.a r3, final AdValue r4) {
        AppsFlyerAdRevenueManager.a.c(new h(r2, r4));
        GoogleAdHelperKt.a(r4, r3, r2.getResponseInfo());
    }

    private static /* synthetic */ Unit I(InterstitialAd r0, AdValue r1, AppsFlyerAdMobWrapper r2) {
        r2.recordImpression(r0, r1);
        return Unit.a;
    }

    private static /* synthetic */ Unit J(RewardedAd r0, AdValue r1, AppsFlyerAdMobWrapper r2) {
        r2.recordImpression(r0, r1);
        return null;
    }

    private static /* synthetic */ void K(final RewardedAd r2, com.yy.socialplatformbase.data.a r3, final AdValue r4) {
        AppsFlyerAdRevenueManager.a.c(new r(r2, r4));
        GoogleAdHelperKt.a(r4, r3, r2.getResponseInfo());
    }

    private void M(String r11, ViewGroup r12, com.yy.socialplatformbase.callback.c r13, int r14, com.yy.socialplatformbase.a.b r15) {
        if (a1.f().m() > 480) goto L6;
        if (r13 == null) goto L6;
        r13.onError(100000002, "small screen");
    L6:
        if (r12 != null) goto L10;
        if (r13 == null) goto L27;
        r13.onError(99999994, "loadBannerAd adContainer is null");
        return;
    L27:
        return;
    L10:
        final AdView r7 = new AdView(this.b);
        if (r14 != 1) goto L14;
        AdSize r16 = AdSize.SMART_BANNER;
    L13:
        r7.setAdSize(r16);
    L25:
        r7.setAdUnitId(r11);
        r12.addView(r7);
        final com.yy.socialplatformbase.data.a r17 = new com.yy.socialplatformbase.data.a(r11, null);
        r7.setAdListener(new a(this, r7, r11, r12, r13, r17));
        r17.l(true);
        r7.setOnPaidEventListener(new l(r7, r17));
        final AdRequest.Builder r18 = v(r15);
        GoogleAdHelperKt.b(new m(r18, r7));
        return;
    L14:
        if (r14 != 0) goto L17;
        r16 = AdSize.BANNER;
        goto L13
    L17:
        if (r14 != 3) goto L20;
        r16 = new AdSize(250, 50);
        goto L13
    L20:
        if (r14 != 4) goto L23;
        r16 = new AdSize(320, 50);
        goto L13
    L23:
        if (r14 != 2) goto L25;
        int r19 = r12.getMeasuredWidth();
        com.yy.base.featurelog.d.b("FTAdvGoogle", "width=%d,%d", new Object[]{Integer.valueOf(r19), Integer.valueOf(w0.k(r19))});
        r16 = new AdSize(300, 50);
        goto L13
    }

    public static void R(g r1) {
        GoogleAdInitor.a.n(r1);
    }

    private void S(RewardedAd r2, String r3) {
        if (r2 != null) goto L4;
        return;
    L4:
        r2.setServerSideVerificationOptions(new ServerSideVerificationOptions.Builder().setCustomData(r3).build());
    }

    private void T(final com.yy.socialplatformbase.data.a r6, com.yy.socialplatformbase.callback.c r7) {
        if (r6 != null) goto L7;
        if (r7 == null) goto L13;
        r7.onError(99999996, "no cache");
        return;
    L13:
        return;
    L7:
        if ((r6.f() instanceof InterstitialAd) == true) goto L11;
        if (r7 == null) goto L14;
        r7.onError(99999999, "");
        return;
    L14:
        return;
    L11:
        final InterstitialAd r0 = (InterstitialAd) r6.f();
        com.yy.base.featurelog.d.b("FTAdvGoogle", "showInterstitialAd interstitialAd=%s, %s", new Object[]{r0, r0.getResponseInfo()});
        r0.setFullScreenContentCallback(new f(this, r7));
        r6.l(true);
        r0.setOnPaidEventListener(new q(r0, r6));
        r0.show((Activity) this.b);
    }

    private void U(final com.yy.socialplatformbase.data.a r5, com.yy.socialplatformbase.callback.c r6, String r7, WatchAdReportReq r8) {
        if (r5 != null) goto L7;
        if (r6 == null) goto L13;
        r6.onError(99999996, "no cache");
        return;
    L13:
        return;
    L7:
        if ((r5.f() instanceof RewardedAd) == true) goto L11;
        if (r6 == null) goto L14;
        r6.onError(99999999, "");
        return;
    L14:
        return;
    L11:
        final RewardedAd r0 = (RewardedAd) r5.f();
        S(r0, r7);
        com.yy.base.featurelog.d.b("FTAdvGoogle", "showRewardedAd rewardedVideoAd=%s, %s", new Object[]{r0, r0.getResponseInfo()});
        r0.setFullScreenContentCallback(new d(this, r6));
        r5.l(true);
        r0.setOnPaidEventListener(new p(r0, r5));
        r0.show((Activity) this.b, new e(this, r8));
    }

    public static /* synthetic */ Unit a(w r0, String r1, com.yy.socialplatformbase.a.b r2, com.yy.socialplatformbase.callback.a r3, Bundle r4) {
        return r0.A(r1, r2, r3, r4);
    }

    public static /* synthetic */ Unit b(w r0, com.yy.socialplatformbase.callback.a r1, int r2, String r3, com.yy.socialplatformbase.a.b r4, Boolean r5) {
        return r0.y(r1, r2, r3, r4, r5);
    }

    public static /* synthetic */ Unit c(AdView r0, AdValue r1, AppsFlyerAdMobWrapper r2) {
        return C(r0, r1, r2);
    }

    public static /* synthetic */ void d(AdInspectorError r0) {
        F(r0);
    }

    public static /* synthetic */ Unit e(w r0, String r1, com.yy.socialplatformbase.a.b r2, com.yy.socialplatformbase.callback.a r3, Bundle r4) {
        return r0.z(r1, r2, r3, r4);
    }

    public static /* synthetic */ Unit f(InterstitialAd r0, AdValue r1, AppsFlyerAdMobWrapper r2) {
        return I(r0, r1, r2);
    }

    public static /* synthetic */ Unit g(AdRequest.Builder r0, AdView r1, Bundle r2) {
        return E(r0, r1, r2);
    }

    public static /* synthetic */ void h(AdView r0, com.yy.socialplatformbase.data.a r1, AdValue r2) {
        D(r0, r1, r2);
    }

    public static /* synthetic */ void i(RewardedAd r0, com.yy.socialplatformbase.data.a r1, AdValue r2) {
        K(r0, r1, r2);
    }

    public static /* synthetic */ Unit j(w r0, com.yy.socialplatformbase.callback.c r1, int r2, com.yy.socialplatformbase.data.a r3, String r4, ViewGroup r5, int r6, com.yy.socialplatformbase.a.b r7, Boolean r8) {
        return r0.B(r1, r2, r3, r4, r5, r6, r7, r8);
    }

    public static /* synthetic */ Unit k(RewardedAd r0, AdValue r1, AppsFlyerAdMobWrapper r2) {
        return J(r0, r1, r2);
    }

    public static /* synthetic */ Unit l(w r0, Boolean r1) {
        return r0.G(r1);
    }

    public static /* synthetic */ void m(InterstitialAd r0, com.yy.socialplatformbase.data.a r1, AdValue r2) {
        H(r0, r1, r2);
    }

    static /* synthetic */ Map n(w r0) {
        return r0.c;
    }

    static /* synthetic */ void o(w r0, WatchAdReportReq r1) {
        r0.w(r1);
    }

    private void q(final String r2, final com.yy.socialplatformbase.a.b r3, final com.yy.socialplatformbase.callback.a r4) {
        GoogleAdHelperKt.b(new o(this, r2, r3, r4));
    }

    private void r(String r2, com.yy.socialplatformbase.a.b r3, com.yy.socialplatformbase.callback.a r4, @Nullable Bundle r5) {
        AdRequest.Builder r6 = v(r3);
        if (r5 == null) goto L5;
        r6.addNetworkExtrasBundle(AdMobAdapter.class, r5);
    L5:
        InterstitialAd.load(this.b, r2, r6.build(), new b(this, r4, r2));
        com.yy.base.featurelog.d.b("FTAdvGoogle", "cacheInterstitialAd InterstitialAd=%s", new Object[]{r2});
    }

    private void s(final String r2, final com.yy.socialplatformbase.a.b r3, final com.yy.socialplatformbase.callback.a r4) {
        GoogleAdHelperKt.b(new n(this, r2, r3, r4));
    }

    private void t(String r4, com.yy.socialplatformbase.a.b r5, com.yy.socialplatformbase.callback.a r6, @Nullable Bundle r7) {
        AdRequest.Builder r8 = v(r5);
        if (r7 == null) goto L14;
        r8.addNetworkExtrasBundle(AdMobAdapter.class, r7);
    L14:
        RewardedAd.load(this.b, r4, r8.build(), new c(this, r6, r4));     // Catch: Exception -> L8
    L12:
        com.yy.base.featurelog.d.b("FTAdvGoogle", "cacheRewardedAd rewardedVideoAd=%s", new Object[]{r4});
        return;
    L8:
        e = move-exception;
        com.yy.base.logger.m.c("FTAdvGoogle.GoogleAdManager", "cacheRewardedAd error", e, new Object[0]);
        if (r6 == null) goto L12;
        r6.onError(99999992, e.toString());
        goto L12
    }

    @NonNull
    private AdRequest.Builder v(com.yy.socialplatformbase.a.b r6) {
        if (r6 != null) goto L4;
        String r0 = "";
    L5:
        AdRequest.Builder r1 = new AdRequest.Builder();
        if (p1.G(r0) == false) goto L17;
        ArrayList r2 = new ArrayList();
        r2.add(r0);
        String r3 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(com.yy.appbase.account.b.n()).avatar;
        if (p1.G(r3) == false) goto L10;
        r2.add(r3);
    L10:
        if (r6 == null) goto L16;
        List<String> r4 = r6.b;
        if (r4 == null) goto L16;
        if (r4.isEmpty() == true) goto L16;
        r2.addAll(r6.b);
    L16:
        r1.setNeighboringContentUrls(r2);
    L17:
        return r1;
    L4:
        r0 = r6.a;
        goto L5
    }

    private void w(WatchAdReportReq r2) {
        ((net.matrix.advert.api.mgr.a) p0.a(net.matrix.advert.api.mgr.a.class)).e(r2).a();
    }

    private /* synthetic */ Unit y(com.yy.socialplatformbase.callback.a r4, int r5, String r6, com.yy.socialplatformbase.a.b r7, Boolean r8) {
        com.yy.base.logger.m.l("FTAdvGoogle.GoogleAdManager", "cacheAd afterInit %s", new Object[]{r8});
        if (r8.booleanValue() == true) goto L8;
        if (r4 == null) goto L6;
        r4.onError(99999997, "sdk not init");
    L6:
        return null;
    L8:
        if (r5 != AdvertiseType.nativeBanner.getValue()) goto L11;
    L27:
        return null;
    L11:
        if (r5 != AdvertiseType.nativeAd.getValue()) goto L14;
        GoogleNativeAdManager.a.h(r6, r4);
        goto L27
    L14:
        if (r5 == AdvertiseType.smallBanner.getValue()) goto L27;
        if (r5 != AdvertiseType.motivation.getValue()) goto L20;
        s(r6, r7, r4);
        goto L27
    L20:
        if (r5 != AdvertiseType.interstitial.getValue()) goto L23;
        q(r6, r7, r4);
        goto L27
    L23:
        if (r5 != AdvertiseType.AppOpen.getValue()) goto L25;
        GoogleAppOpenAdManager.a.l(r6, r4);
        goto L27
    L25:
        if (r4 == null) goto L27;
        r4.onError(99999993, "");
        goto L27
    }

    private /* synthetic */ Unit z(String r1, com.yy.socialplatformbase.a.b r2, com.yy.socialplatformbase.callback.a r3, Bundle r4) {
        r(r1, r2, r3, r4);
        return Unit.a;
    }

    public void L(final String r12, final com.yy.socialplatformbase.data.a r13, final int r14, final ViewGroup r15, final com.yy.socialplatformbase.callback.c r16, final int r17, final com.yy.socialplatformbase.a.b r18) {
        com.yy.base.logger.m.l("FTAdvGoogle.GoogleAdManager", "loadAd %s, %s", new Object[]{r13, Integer.valueOf(r14)});
        GoogleAdInitor.a.f(new com.yy.socialplatform.platform.google.ad.g(this, r16, r14, r13, r12, r15, r17, r18));
    }

    public void N() {
    }

    public void O() {
        GoogleAdInitor.a.f(new i(this));
    }

    public void P(String r6) {
        if (this.c.containsKey(r6) == false) goto L14;
        AdView r0 = this.c.get(r6);
        if (r0 == null) goto L15;
        com.yy.base.featurelog.d.b("FTAdvGoogle", "pauseAdView pause %s", new Object[]{r6});
        r0.pause();     // Catch: Exception -> L9
        return;
    L9:
        e = move-exception;
        com.yy.base.featurelog.d.a("FTAdvGoogle", "pauseAdView exception=%s", new Object[]{e.toString()});
        return;
    L15:
        return;
    }

    public void Q(String r6) {
        if (this.c.containsKey(r6) == false) goto L14;
        AdView r0 = this.c.get(r6);
        if (r0 == null) goto L15;
        com.yy.base.featurelog.d.b("FTAdvGoogle", "resumeAdView resume %s", new Object[]{r6});
        r0.resume();     // Catch: Exception -> L9
        return;
    L9:
        e = move-exception;
        com.yy.base.featurelog.d.a("FTAdvGoogle", "resumeAdView exception=%s", new Object[]{e.toString()});
        return;
    L15:
        return;
    }

    public void p(final String r9, final int r10, final com.yy.socialplatformbase.a.b r11, final com.yy.socialplatformbase.callback.a r12) {
        com.yy.base.logger.m.l("FTAdvGoogle.GoogleAdManager", "cacheAd %s, %s", new Object[]{r9, Integer.valueOf(r10)});
        GoogleAdInitor.a.f(new k(this, r12, r10, r9, r11));
    }

    public void u(String r7) {
        if (this.c.containsKey(r7) == false) goto L15;
        AdView r0 = this.c.get(r7);
        if (r0 == null) goto L11;
        com.yy.base.featurelog.d.b("FTAdvGoogle", "destroyAdView destroy %s", new Object[]{r7});
        r0.destroy();     // Catch: Exception -> L9
    L9:
        e = move-exception;
        com.yy.base.featurelog.d.a("FTAdvGoogle", "destroyAdView exception=%s", new Object[]{e.toString()});
    L11:
        this.c.remove(r7);
        return;
    }

    public boolean x(com.yy.socialplatformbase.data.a r4) {
        if (r4 != null) goto L5;
    L8:
        return false;
    L5:
        if ((r4.f() instanceof RewardedAd) == false) goto L8;
        com.yy.base.featurelog.d.b("FTAdvGoogle", "isRewardVideoAdLoaded=%b", new Object[]{((RewardedAd) r4.f()).getAdUnitId()});
        return true;
    }
}
