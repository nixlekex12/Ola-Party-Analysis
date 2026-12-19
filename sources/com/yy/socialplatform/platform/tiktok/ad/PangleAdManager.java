package com.yy.socialplatform.platform.tiktok.ad;

import android.app.Activity;
import android.content.Context;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAd;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdInteractionListener;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdLoadListener;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerRequest;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerSize;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAd;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdInteractionListener;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdLoadListener;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialRequest;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardItem;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAd;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdInteractionListener;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdLoadListener;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedRequest;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.a1;
import com.yy.socialplatformbase.data.AdvertiseType;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.e0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class PangleAdManager {

    @NotNull
    private final Context a;

    @NotNull
    private final Map<String, PAGBannerAd> b;

    @NotNull
    private final PangleAppOpenAdManager c;

    public static final class a extends u.i {
        final /* synthetic */ String a;
        final /* synthetic */ com.yy.socialplatformbase.callback.a b;
        final /* synthetic */ int c;
        final /* synthetic */ PangleAdManager d;

        a(String r1, com.yy.socialplatformbase.callback.a r2, int r3, PangleAdManager r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        @Override // java.lang.Runnable
        public void run() {
            String r0 = this.a;
            if (r0 != null) goto L5;
        L8:
            boolean r1 = true;
        L10:
            if (r1 == false) goto L16;
            com.yy.socialplatformbase.callback.a r2 = this.b;
            if (r2 == null) goto L35;
            r2.onError(99999992, "");
            return;
        L35:
            return;
        L16:
            if (this.c != AdvertiseType.nativeBanner.getValue()) goto L18;
            return;
        L18:
            if (this.c != AdvertiseType.nativeAd.getValue()) goto L21;
            PangleNativeAdManager.a.a(this.a, this.b);
            return;
        L21:
            if (this.c != AdvertiseType.smallBanner.getValue()) goto L23;
            return;
        L23:
            if (this.c != AdvertiseType.motivation.getValue()) goto L26;
            PangleAdManager.b(this.d, this.a, this.b);
            return;
        L26:
            if (this.c != AdvertiseType.interstitial.getValue()) goto L29;
            PangleAdManager.a(this.d, this.a, this.b);
            return;
        L29:
            if (this.c != AdvertiseType.AppOpen.getValue()) goto L31;
            PangleAdManager.c(this.d).g(this.a, this.b);
            return;
        L31:
            com.yy.socialplatformbase.callback.a r3 = this.b;
            if (r3 == null) goto L42;
            r3.onError(99999993, "");
            return;
        L42:
            return;
        L5:
            if (r0.length() == 0) goto L8;
            r1 = false;
            goto L10
        }
    }

    public static final class b implements PAGInterstitialAdLoadListener {
        final /* synthetic */ String a;
        final /* synthetic */ com.yy.socialplatformbase.callback.a b;

        b(String r1, com.yy.socialplatformbase.callback.a r2) {
            this.a = r1;
            this.b = r2;
        }

        public void a(@NotNull PAGInterstitialAd r4) {
            Intrinsics.checkNotNullParameter(r4, "interstitialAd");
            if (this.b == null) goto L6;
            com.yy.socialplatformbase.data.a r0 = new com.yy.socialplatformbase.data.a(this.a, r4);
            com.yy.base.featurelog.d.b("FTAdvPangle", "cacheInterstitialAd onInterstitialAdLoaded placementId =%s", new Object[]{this.a});
            this.b.n(r0);
            return;
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener
        public /* bridge */ /* synthetic */ void onAdLoaded(PAGInterstitialAd r1) {
            a(r1);
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener, com.bytedance.sdk.openadsdk.common.Jd
        public void onError(int r4, @NotNull String r5) {
            Intrinsics.checkNotNullParameter(r5, CrashHianalyticsData.MESSAGE);
            com.yy.base.featurelog.d.a("FTAdvPangle", "cacheInterstitialAd %s onInterstitialAdFailedToLoadcode=%d， msg =%s", new Object[]{this.a, Integer.valueOf(r4), r5});
            com.yy.socialplatformbase.callback.a r0 = this.b;
            if (r0 == null) goto L6;
            r0.onError(r4, r5);
            return;
        }
    }

    public static final class c implements PAGRewardedAdLoadListener {
        final /* synthetic */ String a;
        final /* synthetic */ com.yy.socialplatformbase.callback.a b;

        c(String r1, com.yy.socialplatformbase.callback.a r2) {
            this.a = r1;
            this.b = r2;
        }

        public void a(@NotNull PAGRewardedAd r4) {
            Intrinsics.checkNotNullParameter(r4, "rewardedAd");
            if (this.b == null) goto L6;
            com.yy.socialplatformbase.data.a r0 = new com.yy.socialplatformbase.data.a(this.a, r4);
            com.yy.base.featurelog.d.b("FTAdvPangle", "cacheRewardedAd onRewardedVideoAdLoaded placementId =%s", new Object[]{this.a});
            this.b.n(r0);
            return;
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener
        public /* bridge */ /* synthetic */ void onAdLoaded(PAGRewardedAd r1) {
            a(r1);
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener, com.bytedance.sdk.openadsdk.common.Jd
        public void onError(int r4, @NotNull String r5) {
            Intrinsics.checkNotNullParameter(r5, CrashHianalyticsData.MESSAGE);
            com.yy.base.featurelog.d.a("FTAdvPangle", "cacheRewardedAd %s onRewardedVideoAdFailedToLoadcode=%d， msg =%s", new Object[]{this.a, Integer.valueOf(r4), r5});
            com.yy.socialplatformbase.callback.a r0 = this.b;
            if (r0 == null) goto L6;
            r0.onError(r4, r5);
            return;
        }
    }

    @SourceDebugExtension
    public static final class d extends u.i {
        final /* synthetic */ String a;
        final /* synthetic */ com.yy.socialplatformbase.data.a b;
        final /* synthetic */ int c;
        final /* synthetic */ com.yy.socialplatformbase.callback.c d;
        final /* synthetic */ ViewGroup f;
        final /* synthetic */ PangleAdManager g;
        final /* synthetic */ int h;

        d(String r1, com.yy.socialplatformbase.data.a r2, int r3, com.yy.socialplatformbase.callback.c r4, ViewGroup r5, PangleAdManager r6, int r7) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
            this.f = r5;
            this.g = r6;
            this.h = r7;
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean r1 = false;
            m.l("FTAdvPangle", "loadAd runnable run, " + this.a + ", " + this.b + ", " + this.c, new Object[0]);
            String r0 = this.a;
            if (r0 != null) goto L5;
        L6:
            r1 = true;
        L8:
            if (r1 == false) goto L14;
            com.yy.socialplatformbase.callback.c r2 = this.d;
            if (r2 == null) goto L56;
            r2.onError(99999992, "");
            return;
        L56:
            return;
        L14:
            if (this.c != AdvertiseType.nativeBanner.getValue()) goto L16;
            return;
        L16:
            if (this.c != AdvertiseType.nativeAd.getValue()) goto L31;
            ViewGroup r3 = this.f;
            if (r3 != null) goto L23;
            com.yy.socialplatformbase.callback.c r4 = this.d;
            if (r4 == null) goto L57;
            r4.onError(100000015, "container is null");
            return;
        L57:
            return;
        L23:
            com.yy.socialplatformbase.data.a r5 = this.b;
            if (r5 != null) goto L29;
            com.yy.socialplatformbase.callback.c r6 = this.d;
            if (r6 == null) goto L58;
            r6.onError(100000015, "adEntity is null");
            return;
        L58:
            return;
        L29:
            PangleNativeAdManager.a.c(this.a, r3, r5, this.d);
            return;
        L31:
            if (this.c != AdvertiseType.smallBanner.getValue()) goto L34;
            PangleAdManager.e(this.g, this.a, this.f, this.d, this.h);
            return;
        L34:
            if (this.c != AdvertiseType.motivation.getValue()) goto L42;
            com.yy.socialplatformbase.data.a r7 = this.b;
            if (r7 == null) goto L38;
            PangleAdManager.g(this.g, r7, this.d);
            return;
        L38:
            com.yy.socialplatformbase.callback.c r8 = this.d;
            if (r8 == null) goto L63;
        L40:
            r8.onError(99999996, "no cache");
            return;
        L63:
            return;
        L42:
            if (this.c != AdvertiseType.interstitial.getValue()) goto L50;
            com.yy.socialplatformbase.data.a r9 = this.b;
            if (r9 == null) goto L46;
            PangleAdManager.f(this.g, r9, this.d);
            return;
        L46:
            r8 = this.d;
            if (r8 != null) goto L40;
            return;
        L50:
            if (this.c != AdvertiseType.AppOpen.getValue()) goto L52;
            PangleAdManager.c(this.g).o(this.a, this.b, this.d);
            return;
        L52:
            com.yy.socialplatformbase.callback.c r10 = this.d;
            if (r10 == null) goto L68;
            r10.onError(99999993, "");
            return;
        L68:
            return;
        L5:
            if (r0.length() != 0) goto L8;
            goto L6
        }
    }

    public static final class e implements PAGBannerAdLoadListener {
        final /* synthetic */ ViewGroup a;
        final /* synthetic */ com.yy.socialplatformbase.callback.c b;
        final /* synthetic */ String c;
        final /* synthetic */ PangleAdManager d;

        public static final class a implements PAGBannerAdInteractionListener {
            final /* synthetic */ com.yy.socialplatformbase.callback.c a;

            a(com.yy.socialplatformbase.callback.c r1) {
                this.a = r1;
            }

            @Override // com.bytedance.sdk.openadsdk.api.PAGAdListener
            public void onAdClicked() {
                com.yy.base.featurelog.d.b("FTAdvPangle", "loadBannerAd onAdClicked", new Object[0]);
            }

            @Override // com.bytedance.sdk.openadsdk.api.PAGAdListener
            public void onAdDismissed() {
                com.yy.base.featurelog.d.b("FTAdvPangle", "loadBannerAd onAdDismissed", new Object[0]);
            }

            @Override // com.bytedance.sdk.openadsdk.api.PAGAdListener
            public void onAdShowed() {
                com.yy.base.featurelog.d.b("FTAdvPangle", "loadBannerAd onAdShowed", new Object[0]);
                com.yy.socialplatformbase.callback.c r0 = this.a;
                if (r0 == null) goto L6;
                r0.h();
                return;
            }
        }

        e(ViewGroup r1, com.yy.socialplatformbase.callback.c r2, String r3, PangleAdManager r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        public static /* synthetic */ void a(PAGBannerAd r0) {
            c(r0);
        }

        private static final void c(PAGBannerAd r4) {
            Intrinsics.checkNotNullParameter(r4, "$bannerAd");
            ViewGroup.LayoutParams r0 = r4.getBannerView().getLayoutParams();
            RelativeLayout.LayoutParams r2 = null;
            if ((r0 instanceof FrameLayout.LayoutParams) == false) goto L5;
            FrameLayout.LayoutParams r1 = (FrameLayout.LayoutParams) r0;
        L7:
            if (r1 == null) goto L10;
            r1.gravity = 1;
        L10:
            ViewGroup.LayoutParams r3 = r4.getBannerView().getLayoutParams();
            if ((r3 instanceof LinearLayout.LayoutParams) == false) goto L13;
            LinearLayout.LayoutParams r5 = (LinearLayout.LayoutParams) r3;
        L14:
            if (r5 == null) goto L17;
            r5.gravity = 1;
        L17:
            ViewGroup.LayoutParams r6 = r4.getBannerView().getLayoutParams();
            if ((r6 instanceof RelativeLayout.LayoutParams) == false) goto L20;
            r2 = (RelativeLayout.LayoutParams) r6;
        L20:
            if (r2 == null) goto L23;
            r2.addRule(14);
            return;
        L23:
            return;
        L13:
            r5 = null;
            goto L14
        L5:
            r1 = null;
            goto L7
        }

        public void b(@NotNull final PAGBannerAd r6) {
            Intrinsics.checkNotNullParameter(r6, "bannerAd");
            com.yy.base.featurelog.d.b("FTAdvPangle", "loadBannerAd onAdLoaded", new Object[0]);
            com.yy.socialplatformbase.callback.c r1 = this.b;
            if (r1 == null) goto L6;
            r1.n(new com.yy.socialplatformbase.data.a(this.c, null));
        L6:
            if (this.a.getParent() != null) goto L8;
        L11:
            PangleAdManager.d(this.d).put(this.c, r6);
            r6.setAdInteractionListener(new a(this.b));
            return;
        L8:
            if (this.a.getChildCount() <= 1) goto L10;
            this.a.removeViewAt(0);
            goto L8
        L10:
            this.a.setVisibility(0);
            this.a.addView(r6.getBannerView());
            r6.getBannerView().post(new com.yy.socialplatform.platform.tiktok.ad.c(r6));
            goto L11
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener
        public /* bridge */ /* synthetic */ void onAdLoaded(PAGBannerAd r1) {
            b(r1);
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener, com.bytedance.sdk.openadsdk.common.Jd
        public void onError(int r4, @NotNull String r5) {
            Intrinsics.checkNotNullParameter(r5, CrashHianalyticsData.MESSAGE);
            com.yy.base.featurelog.d.b("FTAdvPangle", "loadBannerAd onAdFailedToLoad %d", new Object[]{Integer.valueOf(r4)});
            this.a.removeAllViews();
            com.yy.socialplatformbase.callback.c r0 = this.b;
            if (r0 == null) goto L6;
            r0.onError(r4, r5);
            return;
        }
    }

    public static final class f implements PAGInterstitialAdInteractionListener {
        private boolean a;
        final /* synthetic */ com.yy.socialplatformbase.callback.c b;

        f(com.yy.socialplatformbase.callback.c r1) {
            this.b = r1;
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGAdListener
        public void onAdClicked() {
            com.yy.base.featurelog.d.b("FTAdvPangle", "showInterstitialAd onAdClicked", new Object[0]);
            com.yy.socialplatformbase.callback.c r0 = this.b;
            if (r0 == null) goto L6;
            r0.onAdClicked();
            return;
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGAdListener
        public void onAdDismissed() {
            com.yy.base.featurelog.d.b("FTAdvPangle", "showInterstitialAd onAdDismissed", new Object[0]);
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

        @Override // com.bytedance.sdk.openadsdk.api.PAGAdListener
        public void onAdShowed() {
            com.yy.base.featurelog.d.b("FTAdvPangle", "showInterstitialAd onAdshow", new Object[0]);
            this.a = true;
            com.yy.socialplatformbase.callback.c r0 = this.b;
            if (r0 == null) goto L6;
            r0.m();
            return;
        }
    }

    public static final class g implements PAGRewardedAdInteractionListener {
        private boolean a;
        final /* synthetic */ com.yy.socialplatformbase.callback.c b;

        g(com.yy.socialplatformbase.callback.c r1) {
            this.b = r1;
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGAdListener
        public void onAdClicked() {
            com.yy.base.featurelog.d.b("FTAdvPangle", "showRewardedAd onAdClicked", new Object[0]);
            com.yy.socialplatformbase.callback.c r0 = this.b;
            if (r0 == null) goto L6;
            r0.onAdClicked();
            return;
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGAdListener
        public void onAdDismissed() {
            com.yy.base.featurelog.d.b("FTAdvPangle", "showRewardedAd onRewardedVideoAdClosed", new Object[0]);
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

        @Override // com.bytedance.sdk.openadsdk.api.PAGAdListener
        public void onAdShowed() {
            com.yy.base.featurelog.d.b("FTAdvPangle", "showRewardedAd onRewarded", new Object[0]);
            this.a = true;
            com.yy.socialplatformbase.callback.c r0 = this.b;
            if (r0 == null) goto L6;
            r0.h();
            return;
        }

        @Override // com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdInteractionListener
        public void onUserEarnedReward(@NotNull PAGRewardItem r3) {
            Intrinsics.checkNotNullParameter(r3, "pagRewardItem");
            com.yy.base.featurelog.d.b("FTAdvPangle", "showRewardedAd onUserEarnedReward", new Object[0]);
        }

        @Override // com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdInteractionListener
        public void onUserEarnedRewardFail(int r4, @NotNull String r5) {
            Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.MessageBody.MSG);
            com.yy.base.featurelog.d.a("FTAdvPangle", "showRewardedAd onRewardedVideoAdFailedToLoad code=%d", new Object[]{Integer.valueOf(r4)});
            com.yy.socialplatformbase.callback.c r0 = this.b;
            if (r0 == null) goto L6;
            r0.onError(r4, r5);
            return;
        }
    }

    public PangleAdManager(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "mContext");
        this.a = r2;
        this.b = new HashMap();
        this.c = new PangleAppOpenAdManager();
    }

    public static final /* synthetic */ void a(PangleAdManager r0, String r1, com.yy.socialplatformbase.callback.a r2) {
        r0.i(r1, r2);
    }

    public static final /* synthetic */ void b(PangleAdManager r0, String r1, com.yy.socialplatformbase.callback.a r2) {
        r0.j(r1, r2);
    }

    public static final /* synthetic */ PangleAppOpenAdManager c(PangleAdManager r0) {
        return r0.c;
    }

    public static final /* synthetic */ Map d(PangleAdManager r0) {
        return r0.b;
    }

    public static final /* synthetic */ void e(PangleAdManager r0, String r1, ViewGroup r2, com.yy.socialplatformbase.callback.c r3, int r4) {
        r0.n(r1, r2, r3, r4);
    }

    public static final /* synthetic */ void f(PangleAdManager r0, com.yy.socialplatformbase.data.a r1, com.yy.socialplatformbase.callback.c r2) {
        r0.q(r1, r2);
    }

    public static final /* synthetic */ void g(PangleAdManager r0, com.yy.socialplatformbase.data.a r1, com.yy.socialplatformbase.callback.c r2) {
        r0.r(r1, r2);
    }

    private final void i(String r3, com.yy.socialplatformbase.callback.a r4) {
        PAGInterstitialAd.loadAd(r3, new PAGInterstitialRequest(), new b(r3, r4));
        com.yy.base.featurelog.d.b("FTAdvPangle", "cacheInterstitialAd interstitialAd=%s", new Object[]{r3});
    }

    private final void j(String r3, com.yy.socialplatformbase.callback.a r4) {
        PAGRewardedAd.loadAd(r3, new PAGRewardedRequest(), new c(r3, r4));
        com.yy.base.featurelog.d.b("FTAdvPangle", "cacheRewardedAd rewardedVideoAd=%s", new Object[]{r3});
    }

    private final void n(String r2, ViewGroup r3, com.yy.socialplatformbase.callback.c r4, int r5) {
        if (a1.f().m() > 480) goto L6;
        if (r4 == null) goto L6;
        r4.onError(100000002, "small screen");
    L6:
        if (r3 != null) goto L10;
        if (r4 == null) goto L12;
        r4.onError(99999994, "loadBannerAd adContainer is null");
        return;
    L12:
        return;
    L10:
        PAGBannerAd.loadAd(r2, new PAGBannerRequest(PAGBannerSize.BANNER_W_320_H_50), new e(r3, r4, r2, this));
    }

    private final void q(com.yy.socialplatformbase.data.a r5, com.yy.socialplatformbase.callback.c r6) {
        com.yy.base.featurelog.d.b("FTAdvPangle", "showInterstitialAd start", new Object[0]);
        if (r5 != null) goto L8;
        if (r6 == null) goto L14;
        r6.onError(99999996, "no cache");
        return;
    L14:
        return;
    L8:
        if ((r5.f() instanceof PAGInterstitialAd) == true) goto L12;
        if (r6 == null) goto L15;
        r6.onError(99999999, "");
        return;
    L15:
        return;
    L12:
        Object r1 = r5.f();
        Intrinsics.f(r1, "null cannot be cast to non-null type com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAd");
        PAGInterstitialAd r2 = (PAGInterstitialAd) r1;
        com.yy.base.featurelog.d.b("FTAdvPangle", "showInterstitialAd InterstitialAd=%s", new Object[]{r5.g()});
        r2.setAdInteractionListener(new f(r6));
        Context r7 = this.a;
        Intrinsics.f(r7, "null cannot be cast to non-null type android.app.Activity");
        r2.show((Activity) r7);
    }

    private final void r(com.yy.socialplatformbase.data.a r5, com.yy.socialplatformbase.callback.c r6) {
        com.yy.base.featurelog.d.b("FTAdvPangle", "showRewardedAd start", new Object[0]);
        if (r5 != null) goto L8;
        if (r6 == null) goto L14;
        r6.onError(99999996, "no cache");
        return;
    L14:
        return;
    L8:
        if ((r5.f() instanceof PAGRewardedAd) == true) goto L12;
        if (r6 == null) goto L15;
        r6.onError(99999999, "");
        return;
    L15:
        return;
    L12:
        Object r1 = r5.f();
        Intrinsics.f(r1, "null cannot be cast to non-null type com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAd");
        PAGRewardedAd r2 = (PAGRewardedAd) r1;
        com.yy.base.featurelog.d.b("FTAdvPangle", "showRewardedAd rewardedVideoAd=%s", new Object[]{r5.g()});
        r2.setAdInteractionListener(new g(r6));
        Context r7 = this.a;
        Intrinsics.f(r7, "null cannot be cast to non-null type android.app.Activity");
        r2.show((Activity) r7);
    }

    public final void h(@Nullable String r4, int r5, @Nullable final com.yy.socialplatformbase.callback.a r6) {
        m.l("FTAdvPangle", "cacheAd " + r4 + ", " + r5, new Object[0]);
        final a r0 = new a(r4, r6, r5, this);
        com.yy.socialplatform.platform.tiktok.ad.f.a.e(new PangleAdManager$cacheAd$1(r0, r6));
    }

    public final void k(@Nullable String r7) {
        if (this.b.containsKey(r7) == false) goto L15;
        PAGBannerAd r0 = this.b.get(r7);
        if (r0 == null) goto L11;
        com.yy.base.featurelog.d.b("FTAdvPangle", "destroyAdView destroy %s", new Object[]{r7});
        r0.destroy();     // Catch: Exception -> L9
    L9:
        e = move-exception;
        com.yy.base.featurelog.d.a("FTAdvPangle", "destroyAdView exception=%s", new Object[]{e.toString()});
    L11:
        e0.d(this.b).remove(r7);
        return;
    }

    public final boolean l(@Nullable com.yy.socialplatformbase.data.a r4) {
        if (r4 != null) goto L5;
    L8:
        return false;
    L5:
        if ((r4.f() instanceof PAGRewardedAd) == false) goto L8;
        Object r5 = r4.f();
        Intrinsics.f(r5, "null cannot be cast to non-null type com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAd");
        com.yy.base.featurelog.d.b("FTAdvPangle", "isRewardVideoAdLoaded=%b", new Object[]{(PAGRewardedAd) r5});
        return true;
    }

    public final void m(@Nullable String r11, @Nullable com.yy.socialplatformbase.data.a r12, int r13, @Nullable ViewGroup r14, @Nullable final com.yy.socialplatformbase.callback.c r15, int r16) {
        m.l("FTAdvPangle", "loadAd " + r11 + ", " + r12 + ", " + r13, new Object[0]);
        final d r0 = new d(r11, r12, r13, r15, r14, this, r16);
        com.yy.socialplatform.platform.tiktok.ad.f.a.e(new PangleAdManager$loadAd$1(r15, r0));
    }

    public final void o(@Nullable String r3) {
        if (this.b.containsKey(r3) == true) goto L5;
        return;
    L5:
        if (this.b.get(r3) == null) goto L9;
        com.yy.base.featurelog.d.b("FTAdvPangle", "pauseAdView pause %s", new Object[]{r3});
        return;
    }

    public final void p(@Nullable String r3) {
        if (this.b.containsKey(r3) == true) goto L5;
        return;
    L5:
        if (this.b.get(r3) == null) goto L9;
        com.yy.base.featurelog.d.b("FTAdvPangle", "resumeAdView resume %s", new Object[]{r3});
        return;
    }
}
