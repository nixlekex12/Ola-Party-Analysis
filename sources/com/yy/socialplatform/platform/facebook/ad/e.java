package com.yy.socialplatform.platform.facebook.ad;

import android.content.Context;
import android.view.ViewGroup;
import com.facebook.ads.AbstractAdListener;
import com.facebook.ads.Ad;
import com.facebook.ads.AdError;
import com.facebook.ads.AdListener;
import com.facebook.ads.AdSize;
import com.facebook.ads.AdView;
import com.facebook.ads.CacheFlag;
import com.facebook.ads.InterstitialAd;
import com.facebook.ads.NativeAd;
import com.facebook.ads.NativeAdBase;
import com.facebook.ads.NativeAdListener;
import com.facebook.ads.NativeBannerAd;
import com.facebook.ads.RewardedVideoAd;
import com.facebook.ads.RewardedVideoAdListener;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.socialplatformbase.data.AdvertiseType;
import java.util.EnumSet;
import java.util.Map;

/* JADX INFO: loaded from: classes10.dex */
public class e {
    private Context a;

    class a implements com.yy.socialplatform.platform.facebook.ad.f.a {
        final /* synthetic */ String a;
        final /* synthetic */ com.yy.socialplatformbase.callback.a b;
        final /* synthetic */ e c;

        a(e r1, String r2, com.yy.socialplatformbase.callback.a r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.socialplatform.platform.facebook.ad.f.a
        public void a() {
            e.i(this.c, this.a, this.b);
        }

        @Override // com.yy.socialplatform.platform.facebook.ad.f.a
        public void b(String r3) {
            com.yy.socialplatformbase.callback.a r0 = this.b;
            if (r0 == null) goto L6;
            r0.onError(100000010, r3);
            return;
        }
    }

    class b implements com.yy.socialplatform.platform.facebook.ad.f.a {
        final /* synthetic */ String a;
        final /* synthetic */ ViewGroup b;
        final /* synthetic */ com.yy.socialplatformbase.callback.c c;
        final /* synthetic */ e d;

        b(e r1, String r2, ViewGroup r3, com.yy.socialplatformbase.callback.c r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // com.yy.socialplatform.platform.facebook.ad.f.a
        public void a() {
            e.k(this.d, this.a, this.b, this.c);
        }

        @Override // com.yy.socialplatform.platform.facebook.ad.f.a
        public void b(String r3) {
            com.yy.socialplatformbase.callback.c r0 = this.c;
            if (r0 == null) goto L6;
            r0.onError(100000010, r3);
            return;
        }
    }

    class c implements AdListener {
        final /* synthetic */ String a;
        final /* synthetic */ com.yy.socialplatformbase.callback.c b;
        final /* synthetic */ ViewGroup c;
        final /* synthetic */ e d;

        c(e r1, String r2, com.yy.socialplatformbase.callback.c r3, ViewGroup r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // com.facebook.ads.AdListener
        public void onAdClicked(Ad r3) {
            com.yy.base.featurelog.d.b("FTAdvFacebook", "fb loadBannerAd onAdClicked %s", new Object[]{this.a});
            com.yy.socialplatformbase.callback.c r4 = this.b;
            if (r4 == null) goto L6;
            r4.onAdClicked();
            return;
        }

        @Override // com.facebook.ads.AdListener
        public void onAdLoaded(Ad r6) {
            com.yy.base.featurelog.d.b("FTAdvFacebook", "fb loadBannerAd onAdLoaded %s", new Object[]{this.a});
            if (this.c != null) goto L5;
        L8:
            com.yy.socialplatformbase.callback.c r0 = this.b;
            if (r0 == null) goto L14;
            if (r6 == null) goto L15;
            r0.n(new com.yy.socialplatformbase.data.a(r6.getPlacementId(), r6));
            return;
        L15:
            return;
        L14:
            return;
        L5:
            if (this.c.getChildCount() <= 1) goto L7;
            this.c.removeViewAt(0);
            goto L5
        L7:
            this.c.setVisibility(0);
            goto L8
        }

        @Override // com.facebook.ads.AdListener
        public void onError(Ad r3, AdError r4) {
            com.yy.base.featurelog.d.b("FTAdvFacebook", "fb loadBannerAd onError %s", new Object[]{this.a});
            com.yy.socialplatformbase.callback.c r5 = this.b;
            if (r5 == null) goto L7;
            if (r4 == null) goto L8;
            r5.onError(r4.getErrorCode(), r4.getErrorMessage());
            return;
        L8:
            return;
        }

        @Override // com.facebook.ads.AdListener
        public void onLoggingImpression(Ad r3) {
            com.yy.base.featurelog.d.b("FTAdvFacebook", "fb loadBannerAd onLoggingImpression %s", new Object[]{this.a});
            com.yy.socialplatformbase.callback.c r4 = this.b;
            if (r4 == null) goto L6;
            r4.h();
            return;
        }
    }

    class d implements com.yy.socialplatformbase.callback.c {
        final /* synthetic */ com.yy.socialplatformbase.callback.a a;
        final /* synthetic */ e b;

        d(e r1, com.yy.socialplatformbase.callback.a r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void a() {
            com.yy.socialplatformbase.callback.b.i(this);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void b(com.yy.socialplatformbase.data.a r1) {
            com.yy.socialplatformbase.callback.b.k(this, r1);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void c(long r1, long r3) {
            com.yy.socialplatformbase.callback.b.d(this, r1, r3);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void d() {
            com.yy.socialplatformbase.callback.b.e(this);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void e(long r1, long r3) {
            com.yy.socialplatformbase.callback.b.f(this, r1, r3);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void f(long r1, long r3) {
            com.yy.socialplatformbase.callback.b.h(this, r1, r3);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ Map g() {
            return com.yy.socialplatformbase.callback.b.c(this);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void h() {
            com.yy.socialplatformbase.callback.b.n(this);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ String i() {
            return com.yy.socialplatformbase.callback.b.b(this);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void j() {
            com.yy.socialplatformbase.callback.b.o(this);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void k(com.yy.socialplatformbase.data.a r1) {
            com.yy.socialplatformbase.callback.b.g(this, r1);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ int l() {
            return com.yy.socialplatformbase.callback.b.a(this);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void m() {
            com.yy.socialplatformbase.callback.b.m(this);
        }

        @Override // com.yy.socialplatformbase.callback.e
        public void n(com.yy.socialplatformbase.data.a r2) {
            com.yy.socialplatformbase.callback.a r0 = this.a;
            if (r0 == null) goto L6;
            r0.n(r2);
            return;
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void onAdClicked() {
            com.yy.socialplatformbase.callback.b.j(this);
        }

        @Override // com.yy.socialplatformbase.callback.e
        public void onError(int r2, String r3) {
            com.yy.socialplatformbase.callback.a r0 = this.a;
            if (r0 == null) goto L6;
            r0.onError(r2, r3);
            return;
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void onInterstitialDismissed() {
            com.yy.socialplatformbase.callback.b.l(this);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void onRewardedVideoClosed() {
            com.yy.socialplatformbase.callback.b.p(this);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void onRewardedVideoCompleted() {
            com.yy.socialplatformbase.callback.b.q(this);
        }
    }

    /* JADX INFO: renamed from: com.yy.socialplatform.platform.facebook.ad.e$e, reason: collision with other inner class name */
    class C2696e implements com.yy.socialplatform.platform.facebook.ad.f.a {
        final /* synthetic */ String a;
        final /* synthetic */ com.yy.socialplatformbase.data.a b;
        final /* synthetic */ com.yy.socialplatformbase.callback.c c;
        final /* synthetic */ e d;

        C2696e(e r1, String r2, com.yy.socialplatformbase.data.a r3, com.yy.socialplatformbase.callback.c r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // com.yy.socialplatform.platform.facebook.ad.f.a
        public void a() {
            e.e(this.d, this.a, this.b, this.c);
        }

        @Override // com.yy.socialplatform.platform.facebook.ad.f.a
        public void b(String r3) {
            com.yy.socialplatformbase.callback.c r0 = this.c;
            if (r0 == null) goto L6;
            r0.onError(100000010, r3);
            return;
        }
    }

    class f implements NativeAdListener {
        final /* synthetic */ com.yy.socialplatformbase.callback.c a;
        final /* synthetic */ e b;

        f(e r1, com.yy.socialplatformbase.callback.c r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.facebook.ads.AdListener
        public void onAdClicked(Ad r3) {
            if (r3 == null) goto L4;
            com.yy.base.featurelog.d.b("FTAdvFacebook", "fb onAdClicked %s", new Object[]{r3.getPlacementId()});
        L4:
            com.yy.socialplatformbase.callback.c r4 = this.a;
            if (r4 == null) goto L8;
            r4.onAdClicked();
            return;
        }

        @Override // com.facebook.ads.AdListener
        public void onAdLoaded(Ad r4) {
            if (r4 != null) goto L4;
        L8:
            com.yy.socialplatformbase.callback.c r5 = this.a;
            if (r5 == null) goto L14;
            r5.onError(99999992, "");
            return;
        L14:
            return;
        L4:
            if (r4.isAdInvalidated() == true) goto L8;
            com.yy.base.featurelog.d.b("FTAdvFacebook", "fb onAdLoaded %s", new Object[]{r4.getPlacementId()});
            if (this.a == null) goto L12;
            com.yy.socialplatformbase.data.a r0 = new com.yy.socialplatformbase.data.a(r4.getPlacementId(), r4);
            NativeBannerAd r6 = (NativeBannerAd) r4;
            r0.c = r6.getAdCallToAction();
            r0.d = r6.hasCallToAction();
            r0.e = r6.getAdvertiserName();
            r0.f = r6.getAdSocialContext();
            r0.g = r6.getSponsoredTranslation();
            this.a.n(r0);
            return;
        }

        @Override // com.facebook.ads.AdListener
        public void onError(Ad r3, AdError r4) {
            if (r3 == null) goto L5;
            if (r4 == null) goto L5;
            com.yy.base.featurelog.d.b("FTAdvFacebook", "fb onError %s, %s", new Object[]{r3.getPlacementId(), r4.getErrorMessage()});
        L5:
            com.yy.socialplatformbase.callback.c r5 = this.a;
            if (r5 == null) goto L11;
            if (r4 == null) goto L9;
            r5.onError(r4.getErrorCode(), r4.getErrorMessage());
            return;
        L9:
            r5.onError(-1, "");
            return;
        }

        @Override // com.facebook.ads.AdListener
        public void onLoggingImpression(Ad r3) {
            if (r3 == null) goto L4;
            com.yy.base.featurelog.d.b("FTAdvFacebook", "fb onLoggingImpression %s", new Object[]{r3.getPlacementId()});
        L4:
            com.yy.socialplatformbase.callback.c r4 = this.a;
            if (r4 == null) goto L8;
            r4.h();
            return;
        }

        @Override // com.facebook.ads.NativeAdListener
        public void onMediaDownloaded(Ad r3) {
            if (r3 == null) goto L4;
            com.yy.base.featurelog.d.b("FTAdvFacebook", "fb onMediaDownloaded %s", new Object[]{r3.getPlacementId()});
        L4:
            com.yy.socialplatformbase.callback.c r4 = this.a;
            if (r4 == null) goto L8;
            r4.j();
            return;
        }
    }

    class g implements com.yy.socialplatform.platform.facebook.ad.f.a {
        final /* synthetic */ String a;
        final /* synthetic */ com.yy.socialplatformbase.data.a b;
        final /* synthetic */ ViewGroup c;
        final /* synthetic */ com.yy.socialplatformbase.callback.c d;
        final /* synthetic */ e e;

        g(e r1, String r2, com.yy.socialplatformbase.data.a r3, ViewGroup r4, com.yy.socialplatformbase.callback.c r5) {
            this.e = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
        }

        @Override // com.yy.socialplatform.platform.facebook.ad.f.a
        public void a() {
            e.f(this.e, this.a, this.b, this.c, this.d);
        }

        @Override // com.yy.socialplatform.platform.facebook.ad.f.a
        public void b(String r3) {
            com.yy.socialplatformbase.callback.c r0 = this.d;
            if (r0 == null) goto L6;
            r0.onError(100000010, r3);
            return;
        }
    }

    class h implements NativeAdListener {
        final /* synthetic */ com.yy.socialplatformbase.callback.c a;
        final /* synthetic */ e b;

        h(e r1, com.yy.socialplatformbase.callback.c r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.facebook.ads.AdListener
        public void onAdClicked(Ad r3) {
            if (r3 == null) goto L4;
            com.yy.base.featurelog.d.b("FTAdvFacebook", "fb loadNativeAd onAdClicked %s", new Object[]{r3.getPlacementId()});
        L4:
            com.yy.socialplatformbase.callback.c r4 = this.a;
            if (r4 == null) goto L8;
            r4.onAdClicked();
            return;
        }

        @Override // com.facebook.ads.AdListener
        public void onAdLoaded(Ad r4) {
            if (r4 != null) goto L4;
        L8:
            com.yy.socialplatformbase.callback.c r5 = this.a;
            if (r5 == null) goto L14;
            r5.onError(99999992, "");
            return;
        L14:
            return;
        L4:
            if (r4.isAdInvalidated() == true) goto L8;
            com.yy.base.featurelog.d.b("FTAdvFacebook", "fb loadNativeAd onAdLoaded %s", new Object[]{r4.getPlacementId()});
            if (this.a == null) goto L12;
            com.yy.socialplatformbase.data.a r0 = new com.yy.socialplatformbase.data.a(r4.getPlacementId(), r4);
            NativeAd r6 = (NativeAd) r4;
            r0.c = r6.getAdCallToAction();
            r0.d = r6.hasCallToAction();
            r0.e = r6.getAdvertiserName();
            r0.f = r6.getAdSocialContext();
            r0.g = r6.getSponsoredTranslation();
            this.a.n(r0);
            return;
        }

        @Override // com.facebook.ads.AdListener
        public void onError(Ad r3, AdError r4) {
            if (r3 == null) goto L5;
            if (r4 == null) goto L5;
            com.yy.base.featurelog.d.b("FTAdvFacebook", "fb loadNativeAd onError %s, %s", new Object[]{r3.getPlacementId(), r4.getErrorMessage()});
        L5:
            com.yy.socialplatformbase.callback.c r5 = this.a;
            if (r5 == null) goto L11;
            if (r4 == null) goto L9;
            r5.onError(r4.getErrorCode(), r4.getErrorMessage());
            return;
        L9:
            r5.onError(-1, "");
            return;
        }

        @Override // com.facebook.ads.AdListener
        public void onLoggingImpression(Ad r3) {
            if (r3 == null) goto L4;
            com.yy.base.featurelog.d.b("FTAdvFacebook", "fb loadNativeAd onLoggingImpression %s", new Object[]{r3.getPlacementId()});
        L4:
            com.yy.socialplatformbase.callback.c r4 = this.a;
            if (r4 == null) goto L8;
            r4.h();
            return;
        }

        @Override // com.facebook.ads.NativeAdListener
        public void onMediaDownloaded(Ad r3) {
            if (r3 == null) goto L4;
            com.yy.base.featurelog.d.b("FTAdvFacebook", "fb loadNativeAd onMediaDownloaded %s", new Object[]{r3.getPlacementId()});
        L4:
            com.yy.socialplatformbase.callback.c r4 = this.a;
            if (r4 == null) goto L8;
            r4.j();
            return;
        }
    }

    class i implements com.yy.socialplatform.platform.facebook.ad.f.a {
        final /* synthetic */ String a;
        final /* synthetic */ com.yy.socialplatformbase.callback.a b;
        final /* synthetic */ e c;

        i(e r1, String r2, com.yy.socialplatformbase.callback.a r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.socialplatform.platform.facebook.ad.f.a
        public void a() {
            e.g(this.c, this.a, this.b);
        }

        @Override // com.yy.socialplatform.platform.facebook.ad.f.a
        public void b(String r3) {
            com.yy.socialplatformbase.callback.a r0 = this.b;
            if (r0 == null) goto L6;
            r0.onError(100000010, r3);
            return;
        }
    }

    class j implements Runnable {
        final /* synthetic */ InterstitialAd a;
        final /* synthetic */ com.yy.socialplatformbase.callback.a b;
        final /* synthetic */ e c;

        class a extends AbstractAdListener {
            final /* synthetic */ j a;

            a(j r1) {
                this.a = r1;
            }

            @Override // com.facebook.ads.AbstractAdListener, com.facebook.ads.AdListener
            public void onAdClicked(Ad r3) {
                super.onAdClicked(r3);
                if (r3 == null) goto L6;
                com.yy.base.featurelog.d.b("FTAdvFacebook", "cacheInterstitialAd onAdClicked %s", new Object[]{r3.getPlacementId()});
                return;
            }

            @Override // com.facebook.ads.AbstractAdListener, com.facebook.ads.AdListener
            public void onAdLoaded(Ad r4) {
                super.onAdLoaded(r4);
                if (r4 == null) goto L5;
                com.yy.base.featurelog.d.b("FTAdvFacebook", "cacheInterstitialAd onAdLoaded %s", new Object[]{r4.getPlacementId()});
            L5:
                if (r4 != null) goto L7;
            L11:
                com.yy.socialplatformbase.callback.a r5 = this.a.b;
                if (r5 == null) goto L17;
                r5.onError(99999992, "");
                return;
            L17:
                return;
            L7:
                if (r4.isAdInvalidated() == true) goto L11;
                com.yy.socialplatformbase.callback.a r0 = this.a.b;
                if (r0 == null) goto L15;
                r0.n(new com.yy.socialplatformbase.data.a(r4.getPlacementId(), r4));
                return;
            }

            @Override // com.facebook.ads.AbstractAdListener, com.facebook.ads.AdListener
            public void onError(Ad r3, AdError r4) {
                super.onError(r3, r4);
                if (r4 == null) goto L5;
                com.yy.base.featurelog.d.a("FTAdvFacebook", "cacheInterstitialAd errorCode=%d,errorMessage=%s", new Object[]{Integer.valueOf(r4.getErrorCode()), r4.getErrorMessage()});
            L5:
                com.yy.socialplatformbase.callback.a r5 = this.a.b;
                if (r5 == null) goto L11;
                if (r4 == null) goto L9;
                r5.onError(r4.getErrorCode(), r4.getErrorMessage());
                return;
            L9:
                r5.onError(-1, "");
                return;
            }

            @Override // com.facebook.ads.AbstractAdListener, com.facebook.ads.InterstitialAdListener
            public void onInterstitialDismissed(Ad r3) {
                super.onInterstitialDismissed(r3);
                if (r3 == null) goto L6;
                com.yy.base.featurelog.d.b("FTAdvFacebook", "cacheInterstitialAd onInterstitialDismissed %s", new Object[]{r3.getPlacementId()});
                return;
            }

            @Override // com.facebook.ads.AbstractAdListener, com.facebook.ads.InterstitialAdListener
            public void onInterstitialDisplayed(Ad r3) {
                super.onInterstitialDisplayed(r3);
                if (r3 == null) goto L6;
                com.yy.base.featurelog.d.b("FTAdvFacebook", "cacheInterstitialAd onInterstitialDisplayed %s", new Object[]{r3.getPlacementId()});
                return;
            }

            @Override // com.facebook.ads.AbstractAdListener, com.facebook.ads.AdListener
            public void onLoggingImpression(Ad r3) {
                super.onLoggingImpression(r3);
                if (r3 == null) goto L6;
                com.yy.base.featurelog.d.b("FTAdvFacebook", "cacheInterstitialAd onLoggingImpression %s", new Object[]{r3.getPlacementId()});
                return;
            }
        }

        j(e r1, InterstitialAd r2, com.yy.socialplatformbase.callback.a r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            InterstitialAd r0 = this.a;
            r0.loadAd(r0.buildLoadAdConfig().withAdListener(new a(this)).withCacheFlags(EnumSet.of(CacheFlag.VIDEO)).build());
        }
    }

    class k extends AbstractAdListener {
        final /* synthetic */ com.yy.socialplatformbase.callback.c a;
        final /* synthetic */ e b;

        k(e r1, com.yy.socialplatformbase.callback.c r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.facebook.ads.AbstractAdListener, com.facebook.ads.AdListener
        public void onAdClicked(Ad r3) {
            super.onAdClicked(r3);
            if (r3 == null) goto L5;
            com.yy.base.featurelog.d.b("FTAdvFacebook", "fb showInterstitialAd onAdClicked %s", new Object[]{r3.getPlacementId()});
        L5:
            com.yy.socialplatformbase.callback.c r4 = this.a;
            if (r4 == null) goto L9;
            r4.onAdClicked();
            return;
        }

        @Override // com.facebook.ads.AbstractAdListener, com.facebook.ads.AdListener
        public void onAdLoaded(Ad r4) {
            super.onAdLoaded(r4);
            if (r4 == null) goto L5;
            com.yy.base.featurelog.d.b("FTAdvFacebook", "showInterstitialAd onAdLoaded %s", new Object[]{r4.getPlacementId()});
        L5:
            com.yy.socialplatformbase.callback.c r0 = this.a;
            if (r0 == null) goto L9;
            r0.n(new com.yy.socialplatformbase.data.a(r4.getPlacementId(), r4));
            return;
        }

        @Override // com.facebook.ads.AbstractAdListener, com.facebook.ads.AdListener
        public void onError(Ad r3, AdError r4) {
            super.onError(r3, r4);
            if (r4 == null) goto L5;
            com.yy.base.featurelog.d.a("FTAdvFacebook", "showInterstitialAd errorCode=%d, errorMessage=%s", new Object[]{Integer.valueOf(r4.getErrorCode()), r4.getErrorMessage()});
        L5:
            com.yy.socialplatformbase.callback.c r5 = this.a;
            if (r5 == null) goto L11;
            if (r4 == null) goto L9;
            r5.onError(r4.getErrorCode(), r4.getErrorMessage());
            return;
        L9:
            r5.onError(-1, "");
            return;
        }

        @Override // com.facebook.ads.AbstractAdListener, com.facebook.ads.InterstitialAdListener
        public void onInterstitialDismissed(Ad r4) {
            super.onInterstitialDismissed(r4);
            if (r4 == null) goto L5;
            com.yy.base.featurelog.d.b("FTAdvFacebook", "fb showInterstitialAd onInterstitialDismissed %s", new Object[]{r4.getPlacementId()});
            e.h(this.b, r4);
        L5:
            com.yy.socialplatformbase.callback.c r5 = this.a;
            if (r5 == null) goto L9;
            r5.onInterstitialDismissed();
            return;
        }

        @Override // com.facebook.ads.AbstractAdListener, com.facebook.ads.InterstitialAdListener
        public void onInterstitialDisplayed(Ad r3) {
            super.onInterstitialDisplayed(r3);
            if (r3 == null) goto L5;
            com.yy.base.featurelog.d.b("FTAdvFacebook", "fb showInterstitialAd onInterstitialDisplayed %s", new Object[]{r3.getPlacementId()});
        L5:
            com.yy.socialplatformbase.callback.c r4 = this.a;
            if (r4 == null) goto L9;
            r4.m();
            return;
        }

        @Override // com.facebook.ads.AbstractAdListener, com.facebook.ads.AdListener
        public void onLoggingImpression(Ad r3) {
            super.onLoggingImpression(r3);
            if (r3 == null) goto L5;
            com.yy.base.featurelog.d.b("FTAdvFacebook", "fb showInterstitialAd onLoggingImpression %s", new Object[]{r3.getPlacementId()});
        L5:
            com.yy.socialplatformbase.callback.c r4 = this.a;
            if (r4 == null) goto L9;
            r4.h();
            return;
        }
    }

    private class l implements RewardedVideoAdListener {
        com.yy.socialplatformbase.callback.a a;
        com.yy.socialplatformbase.callback.c b;
        RewardedVideoAd c;
        final /* synthetic */ e d;

        public l(e r1, com.yy.socialplatformbase.callback.a r2, RewardedVideoAd r3) {
            this.d = r1;
            this.a = r2;
            this.c = r3;
        }

        public l(e r1, com.yy.socialplatformbase.callback.c r2, RewardedVideoAd r3) {
            this.d = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.facebook.ads.AdListener
        public void onAdClicked(Ad r1) {
            com.yy.socialplatformbase.callback.c r2 = this.b;
            if (r2 == null) goto L6;
            r2.onAdClicked();
            return;
        }

        @Override // com.facebook.ads.AdListener
        public void onAdLoaded(Ad r4) {
            if (r4 == null) goto L4;
            com.yy.base.featurelog.d.b("FTAdvFacebook", "fb cacheRewardedAd onAdLoaded %s", new Object[]{r4.getPlacementId()});
        L4:
            if (r4 != null) goto L6;
        L10:
            com.yy.socialplatformbase.callback.a r5 = this.a;
            if (r5 == null) goto L16;
            r5.onError(99999992, "");
            return;
        L16:
            return;
        L6:
            if (r4.isAdInvalidated() == true) goto L10;
            com.yy.socialplatformbase.callback.a r0 = this.a;
            if (r0 == null) goto L14;
            r0.n(new com.yy.socialplatformbase.data.a(r4.getPlacementId(), r4));
            return;
        }

        @Override // com.facebook.ads.AdListener
        public void onError(Ad r5, AdError r6) {
            if (r5 == null) goto L5;
            if (r6 == null) goto L5;
            com.yy.base.featurelog.d.a("FTAdvFacebook", "fb cacheRewardedAd onError %s, %s", new Object[]{r5.getPlacementId(), r6.getErrorMessage()});
        L5:
            com.yy.socialplatformbase.callback.a r7 = this.a;
            if (r7 == null) goto L10;
            if (r6 == null) goto L9;
            r7.onError(r6.getErrorCode(), r6.getErrorMessage());
            goto L10
        L9:
            r7.onError(-1, "");
        L10:
            com.yy.socialplatformbase.callback.c r8 = this.b;
            if (r8 == null) goto L16;
            if (r6 == null) goto L14;
            r8.onError(r6.getErrorCode(), r6.getErrorMessage());
            return;
        L14:
            r8.onError(-1, "");
            return;
        }

        @Override // com.facebook.ads.AdListener
        public void onLoggingImpression(Ad r1) {
            com.yy.socialplatformbase.callback.c r2 = this.b;
            if (r2 == null) goto L6;
            r2.h();
            return;
        }

        @Override // com.facebook.ads.RewardedVideoAdListener
        public void onRewardedVideoClosed() {
            e.j(this.d, this.c);
            this.c = null;
            com.yy.socialplatformbase.callback.c r0 = this.b;
            if (r0 == null) goto L6;
            r0.onRewardedVideoClosed();
            return;
        }

        @Override // com.facebook.ads.RewardedVideoAdListener
        public void onRewardedVideoCompleted() {
            com.yy.socialplatformbase.callback.c r0 = this.b;
            if (r0 == null) goto L6;
            r0.onRewardedVideoCompleted();
            return;
        }
    }

    public e(Context r1) {
        this.a = r1;
        com.yy.socialplatform.platform.facebook.h.a();
    }

    private void B(String r2, com.yy.socialplatformbase.data.a r3, ViewGroup r4, final com.yy.socialplatformbase.callback.c r5) {
        if (r3 != null) goto L4;
    L6:
        final NativeAd r6 = new NativeAd(this.a, r2);
    L7:
        if (r3 != null) goto L9;
        u.q(new com.yy.socialplatform.platform.facebook.ad.c(this, r6, r5));
        return;
    L9:
        if (r5 == null) goto L13;
        r5.n(r3);
        return;
    L13:
        return;
    L4:
        if (r3.f() == null) goto L6;
        r6 = (NativeAd) r3.f();
        goto L7
    }

    private void D(String r3, com.yy.socialplatformbase.data.a r4, final com.yy.socialplatformbase.callback.c r5) {
        if (r4 != null) goto L4;
    L6:
        final NativeBannerAd r6 = new NativeBannerAd(this.a, r3);
    L7:
        if (r4 != null) goto L9;
        u.q(new com.yy.socialplatform.platform.facebook.ad.b(this, r6, r5));
        return;
    L9:
        if (r5 == null) goto L13;
        r5.n(r4);
        return;
    L13:
        return;
    L4:
        if ((r4.f() instanceof NativeBannerAd) == false) goto L6;
        r6 = (NativeBannerAd) r4.f();
        goto L7
    }

    public static /* synthetic */ void a(e r0, NativeAd r1, com.yy.socialplatformbase.callback.c r2) {
        r0.v(r1, r2);
    }

    public static /* synthetic */ void b(e r0, RewardedVideoAd r1, com.yy.socialplatformbase.callback.a r2) {
        r0.t(r1, r2);
    }

    public static /* synthetic */ void c(e r0, AdView r1, String r2, com.yy.socialplatformbase.callback.c r3, ViewGroup r4) {
        r0.u(r1, r2, r3, r4);
    }

    public static /* synthetic */ void d(e r0, NativeBannerAd r1, com.yy.socialplatformbase.callback.c r2) {
        r0.w(r1, r2);
    }

    static /* synthetic */ void e(e r0, String r1, com.yy.socialplatformbase.data.a r2, com.yy.socialplatformbase.callback.c r3) {
        r0.D(r1, r2, r3);
    }

    static /* synthetic */ void f(e r0, String r1, com.yy.socialplatformbase.data.a r2, ViewGroup r3, com.yy.socialplatformbase.callback.c r4) {
        r0.B(r1, r2, r3, r4);
    }

    static /* synthetic */ void g(e r0, String r1, com.yy.socialplatformbase.callback.a r2) {
        r0.n(r1, r2);
    }

    static /* synthetic */ void h(e r0, Ad r1) {
        r0.q(r1);
    }

    static /* synthetic */ void i(e r0, String r1, com.yy.socialplatformbase.callback.a r2) {
        r0.p(r1, r2);
    }

    static /* synthetic */ void j(e r0, Ad r1) {
        r0.r(r1);
    }

    static /* synthetic */ void k(e r0, String r1, ViewGroup r2, com.yy.socialplatformbase.callback.c r3) {
        r0.z(r1, r2, r3);
    }

    private void n(String r3, com.yy.socialplatformbase.callback.a r4) {
        u.q(new j(this, new InterstitialAd(this.a, r3), r4));
    }

    private void p(String r3, final com.yy.socialplatformbase.callback.a r4) {
        final RewardedVideoAd r0 = new RewardedVideoAd(this.a, r3);
        u.q(new com.yy.socialplatform.platform.facebook.ad.d(this, r0, r4));     // Catch: Throwable -> L5
        return;
    L5:
        th = move-exception;
        m.e("FacebookAdManager", th);
    }

    private void q(Ad r1) {
        if (r1 == null) goto L5;
        r1.destroy();
        return;
    }

    private void r(Ad r1) {
        if (r1 == null) goto L5;
        r1.destroy();
        return;
    }

    private boolean s() {
        return d1.g("key_disable_fb_ad_init_use", false);
    }

    private /* synthetic */ void t(RewardedVideoAd r3, com.yy.socialplatformbase.callback.a r4) {
        r3.loadAd(r3.buildLoadAdConfig().withAdListener(new l(this, r4, r3)).build());
    }

    private /* synthetic */ void u(AdView r3, String r4, com.yy.socialplatformbase.callback.c r5, ViewGroup r6) {
        r3.loadAd(r3.buildLoadAdConfig().withAdListener(new c(this, r4, r5, r6)).build());
    }

    private /* synthetic */ void v(NativeAd r3, com.yy.socialplatformbase.callback.c r4) {
        r3.loadAd(r3.buildLoadAdConfig().withAdListener(new h(this, r4)).build());
    }

    private /* synthetic */ void w(NativeBannerAd r3, com.yy.socialplatformbase.callback.c r4) {
        r3.loadAd(r3.buildLoadAdConfig().withAdListener(new f(this, r4)).withMediaCacheFlag(NativeAdBase.MediaCacheFlag.NONE).build());
    }

    private void z(final String r8, final ViewGroup r9, final com.yy.socialplatformbase.callback.c r10) {
        if (r9 != null) goto L6;
        if (r10 == null) goto L14;
        r10.onError(99999994, "loadBannerAd adContainer is null");
        return;
    L14:
        return;
    L6:
        final AdView r2 = new AdView(this.a, r8, AdSize.BANNER_HEIGHT_50);
        r9.addView(r2);
        u.q(new com.yy.socialplatform.platform.facebook.ad.a(this, r2, r8, r10, r9));     // Catch: Throwable -> L9
        return;
    L9:
        th = move-exception;
        m.e("FacebookAdManager", th);
    }

    public void A(String r10, com.yy.socialplatformbase.data.a r11, ViewGroup r12, com.yy.socialplatformbase.callback.c r13) {
        if (s() == false) goto L5;
        B(r10, r11, r12, r13);
        return;
    L5:
        com.yy.socialplatform.platform.facebook.ad.f.a().b(this.a, r10, new g(this, r10, r11, r12, r13));
    }

    public void C(String r4, com.yy.socialplatformbase.data.a r5, com.yy.socialplatformbase.callback.c r6) {
        if (s() == false) goto L5;
        D(r4, r5, r6);
        return;
    L5:
        com.yy.socialplatform.platform.facebook.ad.f.a().b(this.a, r4, new C2696e(this, r4, r5, r6));
    }

    public void E(com.yy.socialplatformbase.data.a r5, com.yy.socialplatformbase.callback.c r6) {
        if (r5 != null) goto L8;
        if (r6 == null) goto L20;
        r6.onError(99999996, "no cache");
        return;
    L20:
        return;
    L8:
        if ((r5.f() instanceof InterstitialAd) == true) goto L12;
        if (r6 == null) goto L21;
        r6.onError(99999999, "error_type_inconsistent");
        return;
    L21:
        return;
    L12:
        InterstitialAd r7 = (InterstitialAd) r5.f();
        r7.loadAd(r7.buildLoadAdConfig().withAdListener(new k(this, r6)).build());
        if (r7.isAdLoaded() == true) goto L15;
    L17:
        if (r6 == null) goto L23;
        r6.onError(99999996, "no cache");
        return;
    L23:
        return;
    L15:
        if (r7.isAdInvalidated() == true) goto L17;
        r7.show();
    }

    public void F(com.yy.socialplatformbase.data.a r5, com.yy.socialplatformbase.callback.c r6) {
        if (r5 != null) goto L8;
        if (r6 == null) goto L20;
        r6.onError(99999996, "no cache");
        return;
    L20:
        return;
    L8:
        if ((r5.f() instanceof RewardedVideoAd) == true) goto L12;
        if (r6 == null) goto L21;
        r6.onError(99999999, "");
        return;
    L21:
        return;
    L12:
        RewardedVideoAd r7 = (RewardedVideoAd) r5.f();
        r7.loadAd(r7.buildLoadAdConfig().withAdListener(new l(this, r6, r7)).build());
        if (r7.isAdLoaded() == true) goto L15;
    L17:
        if (r6 == null) goto L23;
        r6.onError(99999996, "no cache");
        return;
    L23:
        return;
    L15:
        if (r7.isAdInvalidated() == true) goto L17;
        r7.show();
    }

    public void l(String r4, int r5, com.yy.socialplatformbase.callback.a r6) {
        d r0 = new d(this, r6);
        if (r5 != AdvertiseType.nativeBanner.getValue()) goto L6;
        C(r4, null, r0);
        return;
    L6:
        if (r5 != AdvertiseType.interstitial.getValue()) goto L9;
        m(r4, r6);
        return;
    L9:
        if (r5 != AdvertiseType.nativeAd.getValue()) goto L12;
        A(r4, null, null, r0);
        return;
    L12:
        if (r5 != AdvertiseType.smallBanner.getValue()) goto L15;
        return;
    L15:
        if (r5 != AdvertiseType.motivation.getValue()) goto L17;
        o(r4, r6);
        return;
    L17:
        if (r6 == null) goto L24;
        r6.onError(99999993, "");
        return;
    }

    public void m(String r4, com.yy.socialplatformbase.callback.a r5) {
        if (s() == false) goto L5;
        n(r4, r5);
        return;
    L5:
        com.yy.socialplatform.platform.facebook.ad.f.a().b(this.a, r4, new i(this, r4, r5));
    }

    public void o(String r4, com.yy.socialplatformbase.callback.a r5) {
        com.yy.base.featurelog.d.a("FTAdvFacebook", "fb cacheRewardedAd placementId=%s", new Object[]{r4});
        if (s() == false) goto L5;
        p(r4, r5);
        return;
    L5:
        com.yy.socialplatform.platform.facebook.ad.f.a().b(this.a, r4, new a(this, r4, r5));
    }

    public void x(String r2, com.yy.socialplatformbase.data.a r3, int r4, ViewGroup r5, com.yy.socialplatformbase.callback.c r6, int r7, com.yy.socialplatformbase.a.b r8) {
        if (r4 != AdvertiseType.nativeBanner.getValue()) goto L6;
        C(r2, r3, r6);
        return;
    L6:
        if (r4 != AdvertiseType.interstitial.getValue()) goto L12;
        if (r3 == null) goto L9;
        E(r3, r6);
        return;
    L9:
        if (r6 == null) goto L28;
    L10:
        r6.onError(99999996, "no cache");
        return;
    L28:
        return;
    L12:
        if (r4 != AdvertiseType.nativeAd.getValue()) goto L15;
        A(r2, r3, r5, r6);
        return;
    L15:
        if (r4 != AdvertiseType.smallBanner.getValue()) goto L18;
        y(r2, r5, r6);
        return;
    L18:
        if (r4 != AdvertiseType.motivation.getValue()) goto L23;
        if (r3 == null) goto L21;
        F(r3, r6);
        return;
    L21:
        if (r6 != null) goto L10;
        return;
    L23:
        if (r6 == null) goto L34;
        r6.onError(99999993, "");
        return;
    }

    public void y(String r4, ViewGroup r5, com.yy.socialplatformbase.callback.c r6) {
        if (s() == false) goto L5;
        z(r4, r5, r6);
        return;
    L5:
        com.yy.socialplatform.platform.facebook.ad.f.a().b(this.a, r4, new b(this, r4, r5, r6));
    }
}
