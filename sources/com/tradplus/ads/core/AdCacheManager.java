package com.tradplus.ads.core;

import android.util.SparseArray;
import com.tradplus.ads.base.adapter.TPBaseAdapter;
import com.tradplus.ads.base.adapter.banner.TPBannerAdapter;
import com.tradplus.ads.base.adapter.interactive.TPInterActiveAdapter;
import com.tradplus.ads.base.adapter.interstitial.TPInterstitialAdapter;
import com.tradplus.ads.base.adapter.mediavideo.TPMediaVideoAdapter;
import com.tradplus.ads.base.adapter.nativead.TPNativeAdapter;
import com.tradplus.ads.base.adapter.offerwall.TPOfferWallAdapter;
import com.tradplus.ads.base.adapter.reward.TPRewardAdapter;
import com.tradplus.ads.base.adapter.splash.TPSplashAdapter;
import com.tradplus.ads.base.config.response.BiddingResponse;
import com.tradplus.ads.base.filter.NetWorkFrequencyUtils;
import com.tradplus.ads.base.network.response.ConfigResponse;
import com.tradplus.ads.common.util.CustomLogUtils;
import com.tradplus.ads.core.cache.AdCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes4.dex */
public class AdCacheManager {
    private static AdCacheManager mInstance;
    private ConcurrentHashMap<String, b> allAdCaches;

    static /* synthetic */ class a {
    }

    class b {
        volatile SparseArray<AdCache> a;
        volatile ArrayList<AdCache> b;
        private volatile AdCache c;
        final /* synthetic */ AdCacheManager d;

        private b(AdCacheManager r1) {
            this.d = r1;
            this.a = new SparseArray();
            this.b = new ArrayList();
        }

        /* synthetic */ b(AdCacheManager r1, a r2) {
            this(r1);
        }

        public AdCache a() {
            return this.c;
        }

        synchronized void a(int r2) {
            monitor-enter(this);
        L10:
            th = move-exception;
            throw th;
        L4:
            if (r2 < this.a.size()) goto L7;
            monitor-exit(this);
            return;
        L7:
            this.a.removeAt(r2);     // Catch: Throwable -> L10
            monitor-exit(this);
        }

        synchronized void a(int r2, AdCache r3) {
            monitor-enter(this);
            this.b.add(r2, r3);     // Catch: Throwable -> L6
            monitor-exit(this);
            return;
        L6:
            th = move-exception;
            throw th;
        }

        public void a(AdCache r1) {
            this.c = r1;
        }

        AdCache b(int r2) {
            return this.a.get(r2);
        L4:
            return null;
        }

        synchronized void b(int r2, AdCache r3) {
            monitor-enter(this);
            this.a.put(r2, r3);     // Catch: Throwable -> L6
            monitor-exit(this);
            return;
        L6:
            th = move-exception;
            throw th;
        }

        int c(int r2) {
            return this.a.keyAt(r2);
        }

        AdCache d(int r2) {
            return this.a.valueAt(r2);
        L4:
            return null;
        }
    }

    private AdCacheManager() {
        this.allAdCaches = new ConcurrentHashMap();
    }

    private boolean checkAdCacheValid(AdCache r5) {
        if (r5 != null) goto L6;
        return false;
    L6:
        if (r5.getCallback() != null) goto L9;
        return false;
    L9:
        if (r5.getConfigBean() != null) goto L12;
        return false;
    L12:
        if (r5.isBottomWaterfall() == true) goto L14;
    L16:
        TPBaseAdapter r1 = r5.getAdapter();
        if (r1 != null) goto L20;
        return false;
    L20:
        if ((r1 instanceof TPInterstitialAdapter) == false) goto L28;
        if (r1.isReady() == true) goto L24;
        return false;
    L24:
        if (((TPInterstitialAdapter) r1).isAdsTimeOut() == true) goto L88;
        return true;
    L88:
        return false;
    L28:
        if ((r1 instanceof TPRewardAdapter) == false) goto L36;
        if (r1.isReady() == true) goto L32;
        return false;
    L32:
        if (((TPRewardAdapter) r1).isAdsTimeOut() == true) goto L90;
        return true;
    L90:
        return false;
    L36:
        if ((r1 instanceof TPInterActiveAdapter) == false) goto L44;
        if (r1.isReady() == true) goto L40;
        return false;
    L40:
        if (((TPInterActiveAdapter) r1).isAdsTimeOut() == true) goto L92;
        return true;
    L92:
        return false;
    L44:
        if ((r1 instanceof TPOfferWallAdapter) == false) goto L52;
        if (r1.isReady() == true) goto L48;
        return false;
    L48:
        if (((TPOfferWallAdapter) r1).isAdsTimeOut() == true) goto L94;
        return true;
    L94:
        return false;
    L52:
        if ((r1 instanceof TPSplashAdapter) == false) goto L60;
        if (r1.isReady() == true) goto L56;
        return false;
    L56:
        if (((TPSplashAdapter) r1).isAdsTimeOut() == true) goto L96;
        return true;
    L96:
        return false;
    L60:
        if ((r1 instanceof TPMediaVideoAdapter) == false) goto L68;
        if (r1.isReady() == true) goto L64;
        return false;
    L64:
        if (((TPMediaVideoAdapter) r1).isAdsTimeOut() == true) goto L98;
        return true;
    L98:
        return false;
    L68:
        if ((r1 instanceof TPNativeAdapter) == false) goto L78;
        if (r5.getAdObj() != null) goto L72;
        return false;
    L72:
        if (r5.getAdObj().hasShown() == false) goto L74;
        return false;
    L74:
        if (((TPNativeAdapter) r1).isAdsTimeOut() == true) goto L101;
        return true;
    L101:
        return false;
    L78:
        if ((r1 instanceof TPBannerAdapter) == true) goto L80;
        return false;
    L80:
        if (r5.getAdObj() != null) goto L82;
        return false;
    L82:
        if (r5.getAdObj().hasShown() == false) goto L84;
        return false;
    L84:
        if (((TPBannerAdapter) r1).isAdsTimeOut() == true) goto L105;
        return true;
    L105:
        return false;
    L14:
        if (r5.isEffect() == true) goto L16;
        return false;
    }

    private void checkAndPushLossNotification(String r3, AdCache r4) {
        if (r4 != null) goto L5;
        return;
    L5:
        if (r4.getConfigBean() != null) goto L7;
        return;
    L7:
        if (r4.getConfigBean().getPayLoadInfo() == null) goto L11;
        HbTokenManager.sendLosNotification("4902", r4.getConfigBean(), r4.getCallback());
        r4.getConfigBean().setPayLoadInfo(null);
        return;
    }

    public static synchronized AdCacheManager getInstance() {
        monitor-enter(AdCacheManager.class);
    L16:
        th = move-exception;
        throw th;
    L5:
        if (mInstance != null) goto L13;
        monitor-enter(AdCacheManager.class);     // Catch: Throwable -> L16
        mInstance = new AdCacheManager();     // Catch: Throwable -> L10
        monitor-exit(AdCacheManager.class);     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        throw th;     // Catch: Throwable -> L16
    L13:
        AdCacheManager r1 = mInstance;     // Catch: Throwable -> L16
        monitor-exit(AdCacheManager.class);
        return r1;
    }

    private AdCache getShowCache(String r7, b r8, boolean r9) {
        int r0 = 0;
    L3:
        AdCache r1 = null;
    L37:
        th = th;
    L38:
        th.printStackTrace();
        return r1;
    L5:
        if (r0 >= r8.a.size()) goto L18;
        AdCache r2 = r8.b(r8.c(r0));     // Catch: Throwable -> L37
    L24:
        th = th;
        r1 = r2;
        goto L38
    L8:
        if (checkAdCacheValid(r2) == true) goto L10;
        checkAndPushLossNotification(r7, r2);     // Catch: Throwable -> L24
        r8.a(r0);     // Catch: Throwable -> L24
        goto L3
    L10:
        if (NetWorkFrequencyUtils.getInstance().checkNetworkFrequency(r2.getConfigBean()) == true) goto L12;
    L16:
        r0 = r0 + 1;     // Catch: Throwable -> L24
        goto L3
    L12:
        if (NetWorkFrequencyUtils.getInstance().checkAdSourceFilter(r2.getConfigBean()) == false) goto L16;
        if (NetWorkFrequencyUtils.getInstance().checkGroupFrequency(r7) == false) goto L16;
    L19:
        if (r2 != null) goto L27;
        AdCache r10 = r8.a();     // Catch: Throwable -> L24
        if (checkAdCacheValid(r10) == false) goto L23;
        r2 = r10;
        goto L27
    L23:
        return null;
    L27:
        if (r9 == false) goto L34;
        NetWorkFrequencyUtils.getInstance().saveNetworkFrequency(r2.getConfigBean());     // Catch: Throwable -> L24
        NetWorkFrequencyUtils.getInstance().addAdSourceIdShowCount(r2.getConfigBean());     // Catch: Throwable -> L24
        if (r2.isBottomWaterfall() == false) goto L31;
        r8.a(null);     // Catch: Throwable -> L24
    L32:
        CustomLogUtils r11 = CustomLogUtils.getInstance();     // Catch: Throwable -> L24
        CustomLogUtils.TradPlusLog r3 = CustomLogUtils.TradPlusLog.GET_NETWORK_SUCCESS;     // Catch: Throwable -> L24
        StringBuilder r4 = new StringBuilder();     // Catch: Throwable -> L24
        r4.append(r2.getConfigBean().getName());     // Catch: Throwable -> L24
        r4.append(" ");     // Catch: Throwable -> L24
        r4.append(r2.getAdapter().getAdUnitId());     // Catch: Throwable -> L24
        r4.append(" isShow :");     // Catch: Throwable -> L24
        r4.append(r9);     // Catch: Throwable -> L24
    L35:
        r11.log(r3, r4.toString());     // Catch: Throwable -> L24
        return r2;
    L31:
        r8.a(r0);     // Catch: Throwable -> L24
        goto L32
    L34:
        r11 = CustomLogUtils.getInstance();     // Catch: Throwable -> L24
        r3 = CustomLogUtils.TradPlusLog.CHECK_FROM_CACHE;     // Catch: Throwable -> L24
        r4 = new StringBuilder();     // Catch: Throwable -> L24
        r4.append(r2.getConfigBean().getName());     // Catch: Throwable -> L24
        r4.append(" ");     // Catch: Throwable -> L24
        r4.append(r2.getAdapter().getAdUnitId());     // Catch: Throwable -> L24
        r4.append(" isShow :");     // Catch: Throwable -> L24
        r4.append(r9);     // Catch: Throwable -> L24
        goto L35
    L18:
        r2 = null;
        goto L19
    }

    private void saveFirstLoadTime(AdCache r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        TPBaseAdapter r3 = r2.getAdapter();
        if (r3 != null) goto L8;
        return;
    L8:
        if ((r3 instanceof TPInterstitialAdapter) == false) goto L11;
        ((TPInterstitialAdapter) r3).setFirstLoadedTime();
    L11:
        if ((r3 instanceof TPInterActiveAdapter) == false) goto L14;
        ((TPInterActiveAdapter) r3).setFirstLoadedTime();
    L14:
        if ((r3 instanceof TPRewardAdapter) == false) goto L17;
        ((TPRewardAdapter) r3).setFirstLoadedTime();
    L17:
        if ((r3 instanceof TPBannerAdapter) == false) goto L20;
        ((TPBannerAdapter) r3).setFirstLoadedTime();
    L20:
        if ((r3 instanceof TPSplashAdapter) == false) goto L23;
        ((TPSplashAdapter) r3).setFirstLoadedTime();
    L23:
        if ((r3 instanceof TPMediaVideoAdapter) == false) goto L26;
        ((TPMediaVideoAdapter) r3).setFirstLoadedTime();
    L26:
        if ((r3 instanceof TPNativeAdapter) == false) goto L29;
        ((TPNativeAdapter) r3).setFirstLoadedTime();
    L29:
        if ((r3 instanceof TPOfferWallAdapter) == false) goto L32;
        ((TPOfferWallAdapter) r3).setFirstLoadedTime();
        return;
    }

    public boolean checkAdCacheTimeout(String r7) {
        if (r7 != null) goto L5;
        return false;
    L5:
        b r1 = this.allAdCaches.get(r7);
        if (r1 != null) goto L8;
        return false;
    L8:
        int r2 = 0;
        int r3 = 0;
    L10:
        if (r2 >= r1.a.size()) goto L15;
        AdCache r4 = r1.d(r2);
        if (checkAdCacheValid(r4) == false) goto L13;
        r2 = r2 + 1;
        goto L10
    L13:
        r3 = r3 + 1;
        checkAndPushLossNotification(r7, r4);
        r1.a(r2);
        goto L10
    L15:
        AdCache r8 = r1.a();
        if (r8 != null) goto L18;
    L20:
        if (r3 <= 0) goto L29;
        return true;
    L29:
        return false;
    L18:
        if (checkAdCacheValid(r8) == true) goto L20;
        r3 = r3 + 1;
        r1.a(null);
        goto L20
    }

    public AdCache getAdCacheToShow(String r3) {
        if (r3 != null) goto L5;
        return null;
    L5:
        b r1 = this.allAdCaches.get(r3);
        if (r1 != null) goto L9;
        return null;
    L9:
        return getShowCache(r3, r1, true);
    }

    public AdCache getBottomCacheAd(String r3) {
        if (r3 != null) goto L5;
        return null;
    L5:
        b r4 = this.allAdCaches.get(r3);
        if (r4 != null) goto L9;
        return null;
    L9:
        return r4.a();
    }

    public int getIncludeBottomReadyNum(String r3) {
        int r0 = getReadyAdNum(r3);
        b r4 = this.allAdCaches.get(r3);
        if (r4 != null) goto L5;
        return r0;
    L5:
        if (checkAdCacheValid(r4.a()) == true) goto L7;
        return r0;
    L7:
        return r0 + 1;
    }

    public AdCache getReadyAd(String r3) {
        if (r3 != null) goto L5;
        return null;
    L5:
        b r1 = this.allAdCaches.get(r3);
        if (r1 != null) goto L9;
        return null;
    L9:
        return getShowCache(r3, r1, false);
    }

    public int getReadyAdNum(String r7) {
        int r0 = 0;
        if (r7 != null) goto L5;
        return 0;
    L5:
        b r1 = this.allAdCaches.get(r7);
        if (r1 != null) goto L8;
        return 0;
    L8:
        int r2 = 0;
    L10:
        if (r0 >= r1.a.size()) goto L22;
        AdCache r3 = r1.d(r0);
        if (checkAdCacheValid(r3) == true) goto L14;
        checkAndPushLossNotification(r7, r3);
        r1.a(r0);
        goto L10
    L14:
        if (NetWorkFrequencyUtils.getInstance().checkNetworkFrequency(r3.getConfigBean()) == true) goto L16;
    L20:
        r0 = r0 + 1;
        goto L10
    L16:
        if (NetWorkFrequencyUtils.getInstance().checkAdSourceFilter(r3.getConfigBean()) == false) goto L20;
        if (NetWorkFrequencyUtils.getInstance().checkGroupFrequency(r7) == false) goto L20;
        r2 = r2 + 1;
        goto L20
    L22:
        return r2;
    }

    public SparseArray<AdCache> getWaterFallCaches(String r3) {
        if (r3 != null) goto L5;
        return null;
    L5:
        b r4 = this.allAdCaches.get(r3);
        if (r4 != null) goto L9;
        return null;
    L9:
        return r4.a;
    }

    public boolean hasBiddingAdByCaches(String r5) {
        if (r5 != null) goto L5;
        return false;
    L5:
        b r6 = this.allAdCaches.get(r5);
        if (r6 != null) goto L8;
        return false;
    L8:
        int r1 = 0;
    L10:
        if (r1 >= r6.a.size()) goto L22;
        AdCache r2 = r6.d(r1);
        if (checkAdCacheValid(r2) == false) goto L16;
        if (r2.getConfigBean().getNew_sort_type() != 9) goto L16;
        return true;
    L16:
        r1 = r1 + 1;
        goto L10
    L22:
        return false;
    }

    public ArrayList<AdCache> hasBiddingAdByCachesList(String r6) {
        if (r6 != null) goto L5;
        return null;
    L5:
        b r7 = this.allAdCaches.get(r6);
        if (r7 != null) goto L8;
        return null;
    L8:
        ArrayList<AdCache> r0 = new ArrayList();
        int r1 = 0;
    L10:
        if (r1 >= r7.a.size()) goto L17;
        AdCache r2 = r7.d(r1);
        if (checkAdCacheValid(r2) == false) goto L16;
        if (r2.getConfigBean().getNew_sort_type() != 9) goto L16;
        r0.add(r2);
    L16:
        r1 = r1 + 1;
        goto L10
    L17:
        return r0;
    }

    public boolean hasExclusiveAds(String r5) {
        if (r5 != null) goto L5;
        return false;
    L5:
        b r6 = this.allAdCaches.get(r5);
        if (r6 != null) goto L8;
        return false;
    L8:
        int r1 = 0;
    L10:
        if (r1 >= r6.a.size()) goto L17;
        AdCache r2 = r6.a.get(r1);
        if (r2 == null) goto L16;
        if (r2.isExclusive() != 1) goto L16;
        return true;
    L16:
        r1 = r1 + 1;
        goto L10
    L17:
        return false;
    }

    public AdCache isExistCache(String r7, ConfigResponse.WaterfallBean r8) {
        if (r7 != null) goto L5;
        return null;
    L5:
        if (r8 != null) goto L7;
        return null;
    L7:
        b r1 = this.allAdCaches.get(r7);
        if (r1 != null) goto L10;
        return null;
    L10:
        int r2 = 0;
    L12:
        if (r2 >= r1.a.size()) goto L23;
        AdCache r3 = r1.d(r2);
        if (r3 == null) goto L22;
        if (r3.getConfigBean().getAdsource_placement_id().equals(r8.getAdsource_placement_id()) == false) goto L22;
        if (checkAdCacheValid(r3) == true) goto L20;
        checkAndPushLossNotification(r7, r3);
        r1.a(r2);
        goto L12
    L20:
        return r3;
    L22:
        r2 = r2 + 1;
        goto L12
    L23:
        return null;
    }

    public AdCache isExistHbCache(String r7, BiddingResponse.PayLoadInfo r8) {
        if (r7 != null) goto L5;
        return null;
    L5:
        if (r8 != null) goto L7;
        return null;
    L7:
        b r1 = this.allAdCaches.get(r7);
        if (r1 != null) goto L10;
        return null;
    L10:
        int r2 = 0;
    L12:
        if (r2 >= r1.a.size()) goto L24;
        AdCache r3 = r1.d(r2);
        if (r3 == null) goto L23;
        if (r3.getConfigBean().getAdsource_placement_id().equals(String.valueOf(r8.getId())) == false) goto L23;
        if (checkAdCacheValid(r3) == false) goto L21;
        return r3;
    L21:
        checkAndPushLossNotification(r7, r3);
        r1.a(r2);
        return null;
    L23:
        r2 = r2 + 1;
        goto L12
    L24:
        return null;
    }

    @Deprecated
    public AdCache isExistHbCache(String r5, ConfigResponse.WaterfallBean r6) {
        if (r5 != null) goto L5;
        return null;
    L5:
        if (r6 != null) goto L7;
        return null;
    L7:
        b r7 = this.allAdCaches.get(r5);
        if (r7 != null) goto L10;
        return null;
    L10:
        Iterator<AdCache> r8 = r7.b.iterator();
    L12:
        if (r8.hasNext() == false) goto L20;
        AdCache r1 = r8.next();
        if (r1.getConfigBean().getAdsource_placement_id().equals(r6.getAdsource_placement_id()) == false) goto L12;
        if (checkAdCacheValid(r1) == true) goto L18;
        r8.remove();
        goto L12
    L18:
        return r1;
    L20:
        return null;
    }

    public synchronized boolean removeCache(String r4, String r5) {
        monitor-enter(this);
        if (r4 == null) goto L28;
        if (r5 == null) goto L28;
        b r6 = this.allAdCaches.get(r4);     // Catch: Throwable -> L25
        if (r6 != null) goto L11;
        monitor-exit(this);
        return false;
    L11:
        int r1 = 0;
    L13:
        if (r1 >= r6.a.size()) goto L23;
        AdCache r2 = r6.d(r1);     // Catch: Throwable -> L25
        if (r2 == null) goto L22;
        if (r2.getConfigBean().getAdsource_placement_id().equals(r5) == false) goto L22;
        r6.a(r1);     // Catch: Throwable -> L25
        monitor-exit(this);
        return true;
    L22:
        r1 = r1 + 1;
        goto L13
    L23:
        monitor-exit(this);
        return false;
    L25:
        th = move-exception;
        throw th;
    L28:
        monitor-exit(this);
        return false;
    }

    public synchronized void removeEndCache(String r3, int r4) {
        monitor-enter(this);
        if (r3 != null) goto L20;
        if (r4 > 0) goto L20;
        monitor-exit(this);
        return;
    L20:
        b r5 = this.allAdCaches.get(r3);     // Catch: Throwable -> L17
        if (r5 != null) goto L11;
        monitor-exit(this);
        return;
    L11:
        int r0 = 0;
    L12:
        if (r0 >= r4) goto L14;
        r5.a(r5.a.size() - 1);     // Catch: Throwable -> L17
        r0 = r0 + 1;     // Catch: Throwable -> L17
        goto L12
    L14:
        r5.a(null);     // Catch: Throwable -> L17
        monitor-exit(this);
        return;
    L17:
        th = move-exception;
        throw th;
    }

    public synchronized boolean removeHbCache(String r1, BiddingResponse.PayLoadInfo r2) {
        monitor-enter(this);
        if (r1 == null) goto L13;
        if (r2 == null) goto L13;
        boolean r3 = removeCache(r1, String.valueOf(r2.getId()));     // Catch: Throwable -> L9
        monitor-exit(this);
        return r3;
    L9:
        th = move-exception;
        throw th;
    L13:
        monitor-exit(this);
        return false;
    }

    synchronized void saveBottomCache(String r4, AdCache r5) {
        monitor-enter(this);
        if (r4 != null) goto L6;
        monitor-exit(this);
        return;
    L6:
        if (r5 != null) goto L18;
        monitor-exit(this);
        return;
    L18:
        saveFirstLoadTime(r5);     // Catch: Throwable -> L15
        b r0 = this.allAdCaches.get(r4);     // Catch: Throwable -> L15
        if (r0 != null) goto L12;
        r0 = new b(this, null);     // Catch: Throwable -> L15
        this.allAdCaches.put(r4, r0);     // Catch: Throwable -> L15
    L12:
        r0.a(r5);     // Catch: Throwable -> L15
        CustomLogUtils.getInstance().log(CustomLogUtils.TradPlusLog.SAVE_NETWORK_SUCCESS, r5.getConfigBean().getName() + " " + r4);     // Catch: Throwable -> L15
        monitor-exit(this);
        return;
    L15:
        th = move-exception;
        throw th;
    }

    @Deprecated
    synchronized void saveHbCache(String r8, AdCache r9) {
        monitor-enter(this);
        if (r8 != null) goto L30;
        monitor-exit(this);
        return;
    L30:
    L27:
        th = move-exception;
        throw th;
    L7:
        if (checkAdCacheValid(r9) == true) goto L11;
        monitor-exit(this);
        return;
    L11:
        if (r9.getConfigBean().getPayLoadInfo() != null) goto L14;
        monitor-exit(this);
        return;
    L14:
        b r0 = this.allAdCaches.get(r8);     // Catch: Throwable -> L27
        if (r0 != null) goto L17;
        r0 = new b(this, null);     // Catch: Throwable -> L27
        this.allAdCaches.put(r8, r0);     // Catch: Throwable -> L27
    L17:
        int r10 = 0;
        int r1 = 0;
    L19:
        if (r1 >= r0.b.size()) goto L24;
        BiddingResponse.PayLoadInfo r2 = r0.b.get(r1).getConfigBean().getPayLoadInfo();     // Catch: Throwable -> L27
        BiddingResponse.PayLoadInfo r3 = r9.getConfigBean().getPayLoadInfo();     // Catch: Throwable -> L27
        if (r2.getPrice() <= r3.getPrice()) goto L22;
        r1 = r1 + 1;     // Catch: Throwable -> L27
        goto L19
    L22:
        r10 = r1;
    L24:
        r0.a(r10, r9);     // Catch: Throwable -> L27
        monitor-exit(this);
    }

    synchronized void saveWaterfallCache(String r3, AdCache r4, int r5) {
        monitor-enter(this);
        if (r3 != null) goto L22;
        monitor-exit(this);
        return;
    L22:
        saveFirstLoadTime(r4);     // Catch: Throwable -> L19
        if (checkAdCacheValid(r4) == true) goto L10;
        monitor-exit(this);
        return;
    L10:
        if (r5 >= 0) goto L13;
        monitor-exit(this);
        return;
    L13:
        b r0 = this.allAdCaches.get(r3);     // Catch: Throwable -> L19
        if (r0 != null) goto L16;
        r0 = new b(this, null);     // Catch: Throwable -> L19
        this.allAdCaches.put(r3, r0);     // Catch: Throwable -> L19
    L16:
        r0.b(r5, r4);     // Catch: Throwable -> L19
        CustomLogUtils.getInstance().log(CustomLogUtils.TradPlusLog.SAVE_NETWORK_SUCCESS, r4.getConfigBean().getName() + " " + r3);     // Catch: Throwable -> L19
        monitor-exit(this);
        return;
    L19:
        th = move-exception;
        throw th;
    }

    synchronized void sortWaterfallCacheByResult(String r9, ArrayList<ConfigResponse.WaterfallBean> r10) {
        monitor-enter(this);
        if (r9 != null) goto L39;
        monitor-exit(this);
        return;
    L39:
        b r0 = this.allAdCaches.get(r9);     // Catch: Throwable -> L36
        if (r0 != null) goto L9;
        r0 = new b(this, null);     // Catch: Throwable -> L36
        this.allAdCaches.put(r9, r0);     // Catch: Throwable -> L36
    L9:
        ArrayList r11 = new ArrayList();     // Catch: Throwable -> L36
        int r2 = 0;
    L11:
        if (r2 >= r0.a.size()) goto L16;
        AdCache r3 = r0.d(r2);     // Catch: Throwable -> L36
        if (checkAdCacheValid(r3) == false) goto L15;
        r11.add(r3);     // Catch: Throwable -> L36
    L15:
        r2 = r2 + 1;     // Catch: Throwable -> L36
        goto L11
    L16:
        r0.a.clear();     // Catch: Throwable -> L36
        int r4 = 0;
    L17:
        if (r4 >= r10.size()) goto L34;
        ConfigResponse.WaterfallBean r5 = r10.get(r4);     // Catch: Throwable -> L36
        if (r5 == null) goto L33;
        int r6 = 0;
    L23:
        if (r6 >= r11.size()) goto L33;
        AdCache r7 = (AdCache) r11.get(r6);     // Catch: Throwable -> L36
        if (r7 == null) goto L32;
        ConfigResponse.WaterfallBean r8 = r7.getConfigBean();     // Catch: Throwable -> L36
        if (r8 == null) goto L32;
        if (r8.getAdsource_placement_id().equals(r5.getAdsource_placement_id()) == false) goto L32;
        r0.b(r4, r7);     // Catch: Throwable -> L36
    L32:
        r6 = r6 + 1;
    L33:
        r4 = r4 + 1;
        goto L17
    L34:
        monitor-exit(this);
        return;
    L36:
        th = move-exception;
        throw th;
    }
}
