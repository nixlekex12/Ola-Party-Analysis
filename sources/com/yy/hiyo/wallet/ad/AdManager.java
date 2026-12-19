package com.yy.hiyo.wallet.ad;

import android.os.SystemClock;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.base.utils.ToastUtils;
import com.yy.socialplatformbase.data.AdPlatform;
import com.yy.socialplatformbase.data.AdShowConfigData;
import com.yy.socialplatformbase.data.AdvertiseType;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes9.dex */
public final enum AdManager extends Enum<AdManager> implements com.yy.hiyo.wallet.ad.config.g {
    private static final /* synthetic */ AdManager[] $VALUES = null;
    public static final AdManager INSTANCE = null;
    private h mAdModel;
    private final Map<Integer, Long> mCacheingMap;

    class a implements com.yy.socialplatformbase.callback.a {
        final /* synthetic */ int a;
        final /* synthetic */ com.yy.socialplatformbase.callback.c b;
        final /* synthetic */ int c;
        final /* synthetic */ com.yy.hiyo.wallet.base.bean.a d;
        final /* synthetic */ int e;
        final /* synthetic */ boolean f;
        final /* synthetic */ AdManager g;

        a(AdManager r1, int r2, com.yy.socialplatformbase.callback.c r3, int r4, com.yy.hiyo.wallet.base.bean.a r5, int r6, boolean r7) {
            this.g = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
            this.e = r6;
            this.f = r7;
        }

        @Override // com.yy.socialplatformbase.callback.e
        public void n(com.yy.socialplatformbase.data.a r5) {
            com.yy.base.featurelog.d.b("FTAdv.AdManager", "AdManager cacheAd onAdLoadSuccess localAdId=%d", new Object[]{Integer.valueOf(this.a)});
            if (com.yy.base.g.f == true) goto L5;
        L7:
            if (r5 == null) goto L9;
            AdManager.access$000(this.g, this.a, r5);
        L9:
            AdManager.access$100(this.g).remove(Integer.valueOf(this.a));
            com.yy.socialplatformbase.callback.c r0 = this.b;
            if (r0 == null) goto L13;
            r0.n(r5);
            return;
        L13:
            return;
        L5:
            if (AdConfigureManager.INSTANCE.canShowToast(this.a) == false) goto L7;
            ToastUtils.q(com.yy.base.g.b, "缓存广告成功，localAdId=" + this.a, 0);
            goto L7
        }

        @Override // com.yy.socialplatformbase.callback.e
        public void onError(int r12, String r13) {
            com.yy.base.featurelog.d.a("FTAdv.AdManager", "AdManager cacheAd onError localAdId=%d, error=%s", new Object[]{Integer.valueOf(this.a), r13});
            if (com.yy.base.g.f == false) goto L5;
            ToastUtils.q(com.yy.base.g.b, "只在Debug下显示：获取广告失败:" + r13, 0);
        L5:
            AdManager.access$100(this.g).remove(Integer.valueOf(this.a));
            AdConfigureManager r1 = AdConfigureManager.INSTANCE;
            com.yy.hiyo.wallet.base.bean.a r5 = r1.getLocalAdPlacementMap().get(Integer.valueOf(this.c));
            if (r1.updateAdIdConfig(this.a, r12) == false) goto L8;
            com.yy.base.logger.m.d("FTAdv.AdManager", "cacheAd onError localAdId=%d, code=%d, cache next, updateAdIdConfig from %s, now %s, to %s", new Object[]{Integer.valueOf(this.a), Integer.valueOf(r12), this.d, r5, r1.getLocalAdPlacementMap().get(Integer.valueOf(this.c))});
            this.g.cacheAd(this.a, this.e, false, this.f, this.b);
            return;
        L8:
            com.yy.socialplatformbase.callback.c r0 = this.b;
            if (r0 == null) goto L13;
            r0.onError(r12, r13);
            return;
        }
    }

    class b implements com.yy.socialplatformbase.callback.c {
        final /* synthetic */ int a;
        final /* synthetic */ com.yy.socialplatformbase.callback.c b;
        final /* synthetic */ com.yy.socialplatformbase.data.a c;
        final /* synthetic */ ViewGroup d;
        final /* synthetic */ com.yy.socialplatformbase.callback.c e;
        final /* synthetic */ int f;
        final /* synthetic */ AdManager g;

        b(AdManager r1, int r2, com.yy.socialplatformbase.callback.c r3, com.yy.socialplatformbase.data.a r4, ViewGroup r5, com.yy.socialplatformbase.callback.c r6, int r7) {
            this.g = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
            this.e = r6;
            this.f = r7;
        }

        @Override // com.yy.socialplatformbase.callback.c
        public void a() {
            com.yy.socialplatformbase.callback.c r0 = this.b;
            if (r0 == null) goto L6;
            r0.a();
            return;
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void b(com.yy.socialplatformbase.data.a r1) {
            com.yy.socialplatformbase.callback.b.k(this, r1);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public void c(long r2, long r4) {
            com.yy.socialplatformbase.callback.c r0 = this.b;
            if (r0 == null) goto L6;
            r0.c(r2, r4);
            return;
        }

        @Override // com.yy.socialplatformbase.callback.c
        public void d() {
            com.yy.socialplatformbase.callback.c r0 = this.b;
            if (r0 == null) goto L6;
            r0.d();
            return;
        }

        @Override // com.yy.socialplatformbase.callback.c
        public void e(long r2, long r4) {
            com.yy.socialplatformbase.callback.c r0 = this.b;
            if (r0 == null) goto L6;
            r0.e(r2, r4);
            return;
        }

        @Override // com.yy.socialplatformbase.callback.c
        public void f(long r2, long r4) {
            com.yy.socialplatformbase.callback.c r0 = this.b;
            if (r0 == null) goto L6;
            r0.f(r2, r4);
            return;
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ Map g() {
            return com.yy.socialplatformbase.callback.b.c(this);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public void h() {
            com.yy.base.featurelog.d.b("FTAdv.AdManager", "AdManager loadPlatformAd onLoggingImpression localAdId=%s", new Object[]{Integer.valueOf(this.a)});
            com.yy.socialplatformbase.callback.c r0 = this.b;
            if (r0 == null) goto L6;
            r0.h();
            return;
        }

        @Override // com.yy.socialplatformbase.callback.c
        public String i() {
            com.yy.socialplatformbase.callback.c r0 = this.b;
            if (r0 != null) goto L5;
            return "";
        L5:
            return r0.i();
        }

        @Override // com.yy.socialplatformbase.callback.c
        public void j() {
            com.yy.socialplatformbase.callback.c r0 = this.b;
            if (r0 == null) goto L6;
            r0.j();
            return;
        }

        @Override // com.yy.socialplatformbase.callback.c
        public void k(@Nullable com.yy.socialplatformbase.data.a r2) {
            com.yy.socialplatformbase.callback.c r0 = this.b;
            if (r0 == null) goto L6;
            r0.k(r2);
            return;
        }

        @Override // com.yy.socialplatformbase.callback.c
        public int l() {
            com.yy.socialplatformbase.callback.c r0 = this.b;
            if (r0 != null) goto L5;
            return 0;
        L5:
            return r0.l();
        }

        @Override // com.yy.socialplatformbase.callback.c
        public void m() {
            com.yy.base.featurelog.d.b("FTAdv.AdManager", "AdManager loadPlatformAd onInterstitialDisplayed localAdId=%s", new Object[]{Integer.valueOf(this.a)});
            com.yy.socialplatformbase.callback.c r0 = this.b;
            if (r0 == null) goto L6;
            r0.m();
            return;
        }

        @Override // com.yy.socialplatformbase.callback.e
        public void n(com.yy.socialplatformbase.data.a r4) {
            com.yy.base.featurelog.d.b("FTAdv.AdManager", "AdManager loadPlatformAd onAdLoadSuccess localAdId=%s", new Object[]{Integer.valueOf(this.a)});
            com.yy.socialplatformbase.callback.c r0 = this.b;
            if (r0 == null) goto L5;
            r0.n(r4);
        L5:
            AdConfigureManager.INSTANCE.setRequestTimestamp(this.a, System.currentTimeMillis());
        }

        @Override // com.yy.socialplatformbase.callback.c
        public void onAdClicked() {
            com.yy.base.featurelog.d.b("FTAdv.AdManager", "AdManager loadPlatformAd onAdClicked localAdId=%s", new Object[]{Integer.valueOf(this.a)});
            ViewGroup r0 = this.d;
            if (r0 != null) goto L5;
        L7:
            com.yy.socialplatformbase.callback.c r1 = this.b;
            if (r1 != null) goto L10;
            return;
        L10:
            if (this.f == AdvertiseType.nativeAd.type) goto L12;
            r1.a();
        L12:
            this.b.onAdClicked();
            return;
        L5:
            if (this.f == AdvertiseType.nativeAd.type) goto L7;
            r0.setVisibility(8);
            goto L7
        }

        @Override // com.yy.socialplatformbase.callback.e
        public void onError(int r8, String r9) {
            com.yy.base.featurelog.d.a("FTAdv.AdManager", "AdManager loadPlatformAd onError localAdId=%s, code=%d, error=%s", new Object[]{Integer.valueOf(this.a), Integer.valueOf(r8), r9});
            if (com.yy.base.g.f == false) goto L13;
            com.yy.socialplatformbase.data.a r0 = this.c;
            if (r0 == null) goto L7;
            String r1 = r0.g();
        L11:
            ToastUtils.q(com.yy.base.g.b, "获取广告失败,localAdId=" + this.a + ",error=" + r9 + ",placeId=" + r1, 0);
            goto L13
        L7:
            com.yy.hiyo.wallet.base.bean.a r2 = AdConfigureManager.INSTANCE.getLocalAdPlacementMap().get(Integer.valueOf(this.a));
            if (r2 == null) goto L10;
            r1 = r2.e();
            goto L11
        L10:
            r1 = "";
        L13:
            if (r8 != 100000004) goto L16;
            com.yy.base.featurelog.d.a("FTAdv.AdManager", "AdManager loadPlatformAd onError localAdId=%s, ERROR_TYPE_CACHE_NOT_UPDATE", new Object[]{Integer.valueOf(this.a)});
            AdCachePool.a.l(this.a);
            AdConfigureManager.INSTANCE.removeCacheTimestamp(this.a);
        L16:
            if (this.c == null) goto L18;
        L20:
            com.yy.socialplatformbase.callback.c r3 = this.b;
            if (r3 == null) goto L25;
            r3.onError(r8, r9);
            return;
        L25:
            return;
        L18:
            if (AdConfigureManager.INSTANCE.updateAdIdConfig(this.a, r8) == false) goto L20;
            this.g.loadAd(this.a, this.d, this.e, false);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public void onInterstitialDismissed() {
            com.yy.base.featurelog.d.b("FTAdv.AdManager", "AdManager loadPlatformAd onInterstitialDismissed localAdId=%s", new Object[]{Integer.valueOf(this.a)});
            com.yy.socialplatformbase.callback.c r0 = this.b;
            if (r0 == null) goto L6;
            r0.onInterstitialDismissed();
        L6:
            if (this.a != 101) goto L9;
            AdConfigureManager.INSTANCE.setInterstitialAdDismissTimeStamp(SystemClock.elapsedRealtime());
            return;
        }

        @Override // com.yy.socialplatformbase.callback.c
        public void onRewardedVideoClosed() {
            com.yy.base.featurelog.d.b("FTAdv.AdManager", "AdManager loadPlatformAd onRewardedVideoClosed localAdId=%s", new Object[]{Integer.valueOf(this.a)});
            com.yy.socialplatformbase.callback.c r0 = this.b;
            if (r0 == null) goto L6;
            r0.onRewardedVideoClosed();
        L6:
            if (AdConfigureManager.INSTANCE.needCacheAfterShowAd(this.a) == false) goto L9;
            this.g.cacheAd(this.a, null);
            return;
        }

        @Override // com.yy.socialplatformbase.callback.c
        public void onRewardedVideoCompleted() {
            com.yy.base.featurelog.d.b("FTAdv.AdManager", "AdManager loadPlatformAd onRewardedVideoCompleted localAdId=%s", new Object[]{Integer.valueOf(this.a)});
            com.yy.socialplatformbase.callback.c r0 = this.b;
            if (r0 == null) goto L6;
            r0.onRewardedVideoCompleted();
            return;
        }
    }

    static {
        AdManager r0 = new AdManager("INSTANCE", 0);
        INSTANCE = r0;
        $VALUES = new AdManager[]{r0};
    }

    private AdManager(String r1, int r2) {
        super(r1, r2);
        this.mCacheingMap = new HashMap();
    }

    static /* synthetic */ void access$000(AdManager r0, int r1, com.yy.socialplatformbase.data.a r2) {
        r0.setAdCache(r1, r2);
    }

    static /* synthetic */ Map access$100(AdManager r0) {
        return r0.mCacheingMap;
    }

    private boolean canRequestAdInInterval(int r8) {
        if (this.mCacheingMap.containsKey(Integer.valueOf(r8)) == true) goto L5;
        return true;
    L5:
        if ((SystemClock.elapsedRealtime() - this.mCacheingMap.get(Integer.valueOf(r8)).longValue()) <= 4000) goto L8;
        com.yy.base.featurelog.d.b("FTAdv.AdManager", "AdManager canRequestAdInInterval=%s", new Object[]{Integer.valueOf(r8)});
        return true;
    L8:
        return false;
    }

    private synchronized void initAdSdkConfig() {
        monitor-enter(this);
        com.yy.hiyo.wallet.ad.config.d r0 = com.yy.hiyo.wallet.ad.config.a.s().p();     // Catch: Throwable -> L15
        if (r0 != null) goto L6;
    L12:
        setAllAdPlatform();     // Catch: Throwable -> L15
        monitor-exit(this);
        return;
    L6:
        if (r0.c() == false) goto L12;
        if (com.yy.base.g.a() != 1) goto L12;
        AdConfigureManager r1 = AdConfigureManager.INSTANCE;     // Catch: Throwable -> L15
        r1.getAllowedAdPlatformConfigList().clear();     // Catch: Throwable -> L15
        r1.setAllowedAdPlatformConfigList(r0.b());     // Catch: Throwable -> L15
        monitor-exit(this);
        return;
    L15:
        th = move-exception;
        throw th;
    }

    private boolean judgeAdConfig(int r5, int r6, com.yy.socialplatformbase.callback.c r7) {
        if (com.yy.hiyo.wallet.ad.a.d().e(r5) == true) goto L21;
        if (r6 > 0) goto L18;
        if (com.yy.hiyo.wallet.ad.config.a.s().o().isEmpty() == false) goto L8;
    L9:
        if (r7 == null) goto L11;
        r7.onError(100000008, "not_contain_config_it");
    L11:
        com.yy.base.logger.m.d("FTAdv.AdManager", "loadAd localAdId=%s not_contain_config_it", new Object[]{Integer.valueOf(r5)});
        if (com.yy.base.g.f == true) goto L14;
    L16:
        return false;
    L14:
        if (r5 <= 300) goto L16;
        ToastUtils.q(com.yy.base.g.b, "没有配置该广告 " + r5, 1);
        goto L16
    L8:
        if (com.yy.hiyo.wallet.ad.config.a.s().o().containsKey(Integer.valueOf(r5)) == true) goto L21;
    L18:
        if (com.yy.hiyo.wallet.ad.a.d().f(r5) == false) goto L21;
        com.yy.hiyo.wallet.ad.a.d().a(r5, r6);
    L21:
        if (com.yy.hiyo.wallet.ad.a.d().c().isEmpty() == false) goto L23;
    L26:
        if (r7 == null) goto L28;
        r7.onError(100000009, "not_contain_local_config_it");
    L28:
        com.yy.base.logger.m.d("FTAdv.AdManager", "loadAd localAdId=%s not_contain_local_config_it", new Object[]{Integer.valueOf(r5)});
        return false;
    L23:
        if (com.yy.hiyo.wallet.ad.a.d().c().containsKey(Integer.valueOf(r5)) == false) goto L26;
        return true;
    }

    private void loadPlatformAd(int r14, ViewGroup r15, com.yy.socialplatformbase.data.a r16, int r17, com.yy.socialplatformbase.callback.c r18, AdShowConfigData r19) {
        if (r16 != null) goto L18;
        AdConfigureManager r0 = AdConfigureManager.INSTANCE;
        if (r0.isUnityRewardVideoAd(r14) == true) goto L14;
        if (r0.canRequestAd(r14) == true) goto L14;
        if (r17 == AdvertiseType.AppOpen.type) goto L14;
        if (r18 == null) goto L20;
        r18.onError(99999991, "Invalid Ad id");
        return;
    L20:
        return;
    L14:
        if (r17 != AdvertiseType.nativeAd.type) goto L18;
        if (r18 == null) goto L21;
        r18.onError(99999991, "Ad Entity null");
        return;
    L21:
        return;
    L18:
        com.yy.socialplatformbase.callback.c r3 = AdStatisHelper.m(r14, r16, r18);
        this.mAdModel.d(r14, r15, r16, r19, new b(this, r14, r3, r16, r15, r18, r17));
    }

    private void setAdCache(int r4, com.yy.socialplatformbase.data.a r5) {
        AdCachePool.a.k(r4, r5);
        com.yy.base.featurelog.d.b("FTAdv.AdManager", "AdManager setAdCache localAdId=%d, getPlacementId=%s", new Object[]{Integer.valueOf(r4), r5.g()});
        AdConfigureManager r6 = AdConfigureManager.INSTANCE;
        r6.setAdCacheTimestamp(r4, SystemClock.elapsedRealtime());
        r6.setRequestTimestamp(r4, System.currentTimeMillis());
    }

    private void setAllAdPlatform() {
        AdConfigureManager r0 = AdConfigureManager.INSTANCE;
        r0.getAllowedAdPlatformConfigList().clear();
        r0.getAllowedAdPlatformConfigList().add(AdPlatform.facebook);
        r0.getAllowedAdPlatformConfigList().add(AdPlatform.google);
        r0.getAllowedAdPlatformConfigList().add(AdPlatform.vungle);
        r0.getAllowedAdPlatformConfigList().add(AdPlatform.unity);
        r0.getAllowedAdPlatformConfigList().add(AdPlatform.pangle);
        r0.getAllowedAdPlatformConfigList().add(AdPlatform.topon);
        r0.getAllowedAdPlatformConfigList().add(AdPlatform.tradplus);
        com.yy.appbase.unifyconfig.config.g r1 = (com.yy.appbase.unifyconfig.config.g) UnifyConfig.INSTANCE.getConfigData(BssCode.AD_CONFIG);
        if (r1 != null) goto L5;
        return;
    L5:
        if (r1.b() != null) goto L7;
        return;
    L7:
        if (r1.b().a() == null) goto L15;
        Iterator<Integer> r2 = r1.b().a().iterator();
    L10:
        if (r2.hasNext() == false) goto L16;
        int r3 = r2.next().intValue();
        AdConfigureManager.INSTANCE.getAllowedAdPlatformConfigList().remove(AdPlatform.platform(r3));
        goto L10
    L16:
        return;
    }

    public static AdManager valueOf(String r1) {
        return (AdManager) Enum.valueOf(AdManager.class, r1);
    }

    public static AdManager[] values() {
        return (AdManager[]) $VALUES.clone();
    }

    public void cacheAd(int r13, int r14, boolean r15, boolean r16, com.yy.socialplatformbase.callback.c r17) {
        com.yy.base.featurelog.d.b("FTAdv.AdManager", "AdManager cacheAd localAdId=%d, isRefreshConfig=%s", new Object[]{Integer.valueOf(r13), Boolean.valueOf(r15)});
        if (com.yy.base.utils.network.g.N(com.yy.base.g.b) == true) goto L12;
        if (com.yy.base.g.f == false) goto L7;
        ToastUtils.q(com.yy.base.g.b, "Network unavailable", 0);
    L7:
        if (r17 == null) goto L9;
        r17.onError(100000013, "no network");
    L9:
        com.yy.base.featurelog.d.b("FTAdv.AdManager", "AdManager no network localAdId=%d", new Object[]{Integer.valueOf(r13)});
        return;
    L12:
        if (judgeAdConfig(r13, r14, r17) == true) goto L14;
        return;
    L14:
        AdConfigureManager r1 = AdConfigureManager.INSTANCE;
        int r9 = r1.dealWithGoogleRewardVideoAd(r13);
        if (r1.canAdvertiseTypeCache(r9) == true) goto L21;
        if (r17 == null) goto L18;
        r17.onError(99999995, "error_type_banner_no_need_cache");
    L18:
        com.yy.base.featurelog.d.b("FTAdv.AdManager", "AdManager no type cacheAd localAdId=%d", new Object[]{Integer.valueOf(r9)});
        return;
    L21:
        if (com.yy.base.g.f == false) goto L33;
        if (r1.canRequestAd(r9) == true) goto L28;
        if (r1.canShowToast(r9) == false) goto L28;
        ToastUtils.q(com.yy.base.g.b, "时间间隔太短不能再请求缓存广告，localAdId=" + r9, 0);
    L28:
        if (r1.isAdCacheExpired(r9) == true) goto L33;
        if (r1.canShowToast(r9) == false) goto L33;
        ToastUtils.q(com.yy.base.g.b, "缓存未过期不能请求缓存广告，localAdId=" + r9, 0);
    L33:
        if (canRequestAdInInterval(r9) == true) goto L38;
        if (r17 == null) goto L73;
        r17.onError(99999998, "error_type_request_interval_short");
        return;
    L73:
        return;
    L38:
        if (r1.canRequestAd(r9) == true) goto L43;
        if (r17 == null) goto L74;
        r17.onError(100000006, "error_type_request_interval_limited");
        return;
    L74:
        return;
    L43:
        if (r1.isAdCacheExpired(r9) == true) goto L55;
        if (r16 == true) goto L55;
        com.yy.socialplatformbase.data.a r2 = AdCachePool.a.d(r9);
        if (r2 != null) goto L48;
    L51:
        if (r17 == null) goto L77;
        r17.onError(100000007, "error_type_cache_not_expired");
        return;
    L77:
        return;
    L48:
        if (hasAdCache(r9) == false) goto L51;
        if (r17 == null) goto L75;
        r17.n(r2);
        return;
    L75:
        return;
    L55:
        if (r1.canRequestAd(r9) == true) goto L57;
        return;
    L57:
        if (com.yy.base.g.f == true) goto L59;
    L61:
        if (r15 == false) goto L63;
        r1.refreshAdConfig(r13);
    L63:
        if (r16 == false) goto L71;
        com.yy.socialplatformbase.data.a r3 = AdCachePool.a.d(r9);
        if (r3 == null) goto L71;
        if (r1.isCurCacheHigherPlacement(r9, r3) == false) goto L71;
        if (r17 == null) goto L78;
        r17.n(r3);
        return;
    L78:
        return;
    L71:
        com.yy.socialplatformbase.callback.c r4 = AdStatisHelper.l(r9, r17);
        this.mCacheingMap.put(Integer.valueOf(r9), Long.valueOf(SystemClock.elapsedRealtime()));
        this.mAdModel.a(r9, new a(this, r9, r4, r13, com.yy.hiyo.wallet.base.bean.a.a(r1.getLocalAdPlacementMap().get(Integer.valueOf(r13))), r14, r16));
        return;
    L59:
        if (r1.canShowToast(r9) == false) goto L61;
        ToastUtils.q(com.yy.base.g.b, "开始请求缓存广告，localAdId=" + r9, 0);
        goto L61
    }

    public void cacheAd(int r7, com.yy.socialplatformbase.callback.c r8) {
        cacheAd(r7, -1, true, false, r8);
    }

    public void clearAdCache() {
        AdConfigureManager.INSTANCE.clearAdCacheTimestampMap();
    }

    @Nullable
    public com.yy.hiyo.wallet.base.bean.a getAdConfigBeanByLocalAdId(int r2) {
        return this.mAdModel.b(r2);
    }

    public int getAdLineNumber(int r2) {
        return AdConfigureManager.INSTANCE.getAdLineNumber(r2);
    }

    public boolean hasAdCache(int r2) {
        int r3 = AdConfigureManager.INSTANCE.dealWithGoogleRewardVideoAd(r2);
        return AdCachePool.a.h(r3);
    }

    public void init() {
        this.mAdModel = new h();
        com.yy.hiyo.wallet.ad.config.a.s().k(this);
        com.yy.hiyo.wallet.ad.config.a.s().u();
    }

    public void loadAd(int r9, ViewGroup r10, int r11, com.yy.socialplatformbase.callback.c r12, boolean r13, boolean r14) {
        loadAd(r9, r10, -1, r12, r13, false, null);
    }

    public void loadAd(int r14, ViewGroup r15, int r16, com.yy.socialplatformbase.callback.c r17, boolean r18, boolean r19, AdShowConfigData r20) {
        int r1 = r16;
        com.yy.base.featurelog.d.b("FTAdv.AdManager", "AdManager loadAd localAdId=%d", new Object[]{Integer.valueOf(r14)});
        if (judgeAdConfig(r14, r1, r17) == true) goto L6;
        return;
    L6:
        if (r1 != (-1)) goto L13;
        com.yy.hiyo.wallet.base.bean.a r2 = AdConfigureManager.INSTANCE.getLocalAdPlacementMap().get(Integer.valueOf(r14));
        if (r2 != null) goto L12;
        if (r17 == null) goto L32;
        r17.onError(99999991, "native ad no cache entity");
        return;
    L32:
        return;
    L12:
        r1 = r2.b();
    L13:
        int r10 = r1;
        if (r19 == false) goto L16;
        AdConfigureManager.INSTANCE.refreshAdConfig(r14);
    L16:
        AdConfigureManager r11 = AdConfigureManager.INSTANCE;
        int r12 = r11.dealWithGoogleRewardVideoAd(r14);
        com.yy.socialplatformbase.data.a r3 = AdCachePool.a.j(r12);
        if (r3 == null) goto L22;
        com.yy.base.featurelog.d.b("FTAdv.AdManager", "AdManager loadAd isAdCacheExpired=no, localAdId=%d", new Object[]{Integer.valueOf(r12)});
        if (r17 == null) goto L21;
        r17.b(r3);
    L21:
        loadPlatformAd(r12, r15, r3, r10, r17, r20);
        AdStatisHelper.k(r12, r11.removeCacheTimestamp(r12));
        return;
    L22:
        if (r18 == false) goto L27;
        cacheAd(r12, null);
        if (r17 == null) goto L34;
        r17.onError(99999991, "");
        return;
    L34:
        return;
    L27:
        if (r10 == AdvertiseType.nativeAd.type) goto L29;
        loadPlatformAd(r12, r15, null, r10, r17, r20);
        return;
    L29:
        if (r17 == null) goto L37;
        r17.onError(99999991, "native ad no cache entity");
        return;
    }

    public void loadAd(int r8, ViewGroup r9, com.yy.socialplatformbase.callback.c r10, boolean r11) {
        loadAd(r8, r9, -1, r10, r11, false);
    }

    public void loadAdForceUseCache(int r12, @Nullable ViewGroup r13, int r14, @Nullable com.yy.socialplatformbase.callback.c r15, @Nullable AdShowConfigData r16) {
        com.yy.base.featurelog.d.b("FTAdv.AdManager", "AdManager loadAdForceUseCache localAdId=%d", new Object[]{Integer.valueOf(r12)});
        if (judgeAdConfig(r12, r14, r15) == true) goto L5;
        return;
    L5:
        AdConfigureManager r8 = AdConfigureManager.INSTANCE;
        int r9 = r8.dealWithGoogleRewardVideoAd(r12);
        com.yy.socialplatformbase.data.a r10 = AdCachePool.a.j(r9);
        if (r10 == null) goto L11;
        com.yy.base.featurelog.d.b("FTAdv.AdManager", "AdManager loadAd isAdCacheExpired=no, localAdId=%d", new Object[]{Integer.valueOf(r9)});
        if (r15 == null) goto L10;
        r15.b(r10);
    L10:
        loadPlatformAd(r9, r13, r10, r14, r15, r16);
        AdStatisHelper.k(r9, r8.removeCacheTimestamp(r9));
        return;
    L11:
        if (r15 == null) goto L15;
        r15.onError(99999987, "no cache");
        return;
    }

    @Override // com.yy.hiyo.wallet.ad.config.g
    public void onAdConfigChanged(@NonNull Map<Integer, com.yy.hiyo.wallet.ad.config.e> r4) {
        if (r4 == null) goto L4;
        com.yy.base.featurelog.d.b("FTAdv.AdManager", "AdManager onAdConfigChanged %d", new Object[]{Integer.valueOf(r4.size())});
    L4:
        AdConfigureManager r5 = AdConfigureManager.INSTANCE;
        r5.getAllowedAdPlatformConfigList().clear();
        initAdSdkConfig();
        r5.updateConfigBean();
        Set<AdPlatform> r6 = r5.getInitAdPlatformList();
        if (r6 != null) goto L7;
        return;
    L7:
        if (r6.size() <= 0) goto L20;
        Iterator<AdPlatform> r7 = r6.iterator();
    L10:
        if (r7.hasNext() == false) goto L21;
        AdPlatform r0 = r7.next();
        AdConfigureManager r1 = AdConfigureManager.INSTANCE;
        if (r1.getAllowedAdPlatformConfigList().contains(r0) == false) goto L10;
        this.mAdModel.c(r1.getConstDefPlatformId(r0));
        goto L10
    L21:
        return;
    }

    public void removeAdCache(int r4) {
        com.yy.base.logger.m.l("FTAdv.AdManager", "removeAdCache localAdId=%d", new Object[]{Integer.valueOf(r4)});
        AdConfigureManager.INSTANCE.removeCacheTimestamp(r4);
    }
}
