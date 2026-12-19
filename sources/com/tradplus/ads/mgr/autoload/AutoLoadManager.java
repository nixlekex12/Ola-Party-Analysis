package com.tradplus.ads.mgr.autoload;

import android.os.Handler;
import com.tradplus.ads.base.GlobalTradPlus;
import com.tradplus.ads.base.common.TPDataManager;
import com.tradplus.ads.base.common.TPTaskManager;
import com.tradplus.ads.base.network.NetStateChangeObserver;
import com.tradplus.ads.base.network.NetworkChangeManager;
import com.tradplus.ads.base.network.TPSettingManager;
import com.tradplus.ads.common.util.CustomLogUtils;
import com.tradplus.ads.common.util.LogUtil;
import com.tradplus.ads.open.banner.TPBanner;
import com.tradplus.ads.open.interstitial.TPInterstitial;
import com.tradplus.ads.open.mediavideo.TPMediaVideo;
import com.tradplus.ads.open.nativead.TPNative;
import com.tradplus.ads.open.nativead.TPNativeBanner;
import com.tradplus.ads.open.offerwall.TPOfferWall;
import com.tradplus.ads.open.reward.TPReward;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes4.dex */
public class AutoLoadManager {
    private static AutoLoadManager f;
    private final long a;
    private ConcurrentHashMap<String, AutoLoadUnit> b;
    private NetStateChangeObserver c;
    private boolean d;
    private Runnable e;

    class a implements NetStateChangeObserver {
        final /* synthetic */ AutoLoadManager a;

        a(AutoLoadManager r1) {
            this.a = r1;
        }

        @Override // com.tradplus.ads.base.network.NetStateChangeObserver
        public void onConnect() {
            LogUtil.ownShow("network connect");
            AutoLoadManager.a(this.a);
        }

        @Override // com.tradplus.ads.base.network.NetStateChangeObserver
        public void onDisconnect() {
            LogUtil.ownShow("network disconnect");
        }
    }

    class b implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ AutoLoadManager b;

        b(AutoLoadManager r1, String r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            AutoLoadManager.a(this.b, this.a);
        }
    }

    class c implements Runnable {
        final /* synthetic */ AutoLoadManager a;

        c(AutoLoadManager r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            CustomLogUtils.getInstance().log(CustomLogUtils.TradPlusLog.AUTOLOAD_BEGIN, "interval time:300000");     // Catch: Exception -> L4
            this.a.timeToLoadAd();     // Catch: Exception -> L4
        L8:
            TPTaskManager.getInstance().getAutoThreadHandler().postDelayed(AutoLoadManager.b(this.a), 300000);
            return;
        L4:
            e = move-exception;
            if (TPDataManager.getInstance().isDebugMode() == false) goto L8;
            e.printStackTrace();
            goto L8
        }
    }

    private AutoLoadManager() {
        this.a = 300000;
        this.e = new c(this);
        this.b = new ConcurrentHashMap();
        this.c = new a(this);
        NetworkChangeManager.getInstance().setNetStateChangeObserver(this.c);
        NetworkChangeManager.getInstance().startConnectivityNetwork(GlobalTradPlus.getInstance().getContext());
        startAutoLoadRunnable();
    }

    private void a() {
        Iterator<Map.Entry<String, AutoLoadUnit>> r0 = this.b.entrySet().iterator();
    L4:
        if (r0.hasNext() == false) goto L11;
        AutoLoadUnit r1 = r0.next().getValue();
        if (r1.isAutoLoad() == false) goto L4;
        if (r1.isNeedChangeNetworkAutoLoad() == false) goto L4;
        r1.setNeedChangeNetworkAutoLoad(false);
        r1.loadAd(13);
        goto L4
    }

    static /* synthetic */ void a(AutoLoadManager r0) {
        r0.a();
    }

    static /* synthetic */ void a(AutoLoadManager r0, String r1) {
        r0.a(r1);
    }

    private void a(AutoLoadUnit r2, String r3) {
        if (r2 == null) goto L5;
        r2.setAutoLoad(TPSettingManager.getInstance().isOpenAutoLoad(r3));
        return;
    }

    private void a(String r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        if (r2.length() <= 0) goto L15;
        AutoLoadUnit r0 = this.b.get(r2);
        a(r0, r2);
        if (r0 != null) goto L9;
        return;
    L9:
        if (r0.isAutoLoad() == false) goto L16;
        r0.adClose();
        return;
    L16:
        return;
    }

    static /* synthetic */ Runnable b(AutoLoadManager r0) {
        return r0.e;
    }

    public static synchronized AutoLoadManager getInstance() {
        monitor-enter(AutoLoadManager.class);
    L18:
        th = move-exception;
        throw th;
    L5:
        if (f != null) goto L15;
        monitor-enter(AutoLoadManager.class);     // Catch: Throwable -> L18
    L12:
        th = move-exception;
        throw th;     // Catch: Throwable -> L18
    L8:
        if (f != null) goto L10;
        f = new AutoLoadManager();     // Catch: Throwable -> L12
    L10:
        monitor-exit(AutoLoadManager.class);     // Catch: Throwable -> L12
    L15:
        AutoLoadManager r1 = f;     // Catch: Throwable -> L18
        monitor-exit(AutoLoadManager.class);
        return r1;
    }

    public void adClose(String r5) {
        Handler r0 = TPTaskManager.getInstance().getAutoThreadHandler();
        b r1 = new b(this, r5);
        if (this.d == false) goto L5;
        long r2 = 2000;
    L6:
        r0.postDelayed(r1, r2);
        return;
    L5:
        r2 = 0;
        goto L6
    }

    public boolean checkReloadAdExpired(String r3, int r4) {
        LogUtil.ownShow("checkReloadAdExpired reload type = " + r4);
        AutoLoadUnit r5 = this.b.get(r3);
        if (r5 != null) goto L5;
        return false;
    L5:
        return r5.checkReloadAdExpired(r4);
    }

    public boolean isOpenDelayLoadAds() {
        return this.d;
    }

    public void isReadyFailed(String r2, int r3) {
        if (r2 != null) goto L4;
        return;
    L4:
        if (r2.length() <= 0) goto L15;
        AutoLoadUnit r0 = this.b.get(r2);
        a(r0, r2);
        if (r0 != null) goto L9;
        return;
    L9:
        if (r0.isAutoLoad() == false) goto L16;
        r0.isReadyFailed(r3);
        return;
    L16:
        return;
    }

    public void loadAdFailed(String r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        if (r2.length() <= 0) goto L12;
        AutoLoadUnit r0 = this.b.get(r2);
        a(r0, r2);
        if (r0 != null) goto L9;
        return;
    L9:
        r0.loadAdFailed();
        return;
    }

    public void loadAdLoaded(String r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        if (r2.length() <= 0) goto L12;
        AutoLoadUnit r3 = this.b.get(r2);
        if (r3 != null) goto L9;
        return;
    L9:
        r3.loadAdLoaded();
        return;
    }

    public void loadAdNoConnect(String r2, String r3) {
        if (r2 != null) goto L4;
        return;
    L4:
        if (r2.length() > 0) goto L6;
        return;
    L6:
        if (r3.equals("7") == false) goto L15;
        AutoLoadUnit r4 = this.b.get(r2);
        if (r4 != null) goto L11;
        return;
    L11:
        r4.setNeedChangeNetworkAutoLoad(true);
        return;
    }

    public void loadAdStart(String r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        if (r2.length() <= 0) goto L15;
        AutoLoadUnit r3 = this.b.get(r2);
        if (r3 != null) goto L9;
        return;
    L9:
        if (r3.isAutoLoad() == false) goto L16;
        r3.loadAdStart();
        return;
    L16:
        return;
    }

    public void removeAutoLoadRunnable() {
        TPTaskManager.getInstance().getAutoThreadHandler().removeCallbacks(this.e);
    }

    public void setBannerAutoLoad(String r2, TPBanner r3, boolean r4) {
        if (r2 != null) goto L4;
        return;
    L4:
        if (r2.length() <= 0) goto L16;
        AutoLoadUnit r0 = this.b.get(r2);
        if (r0 != null) goto L10;
        AutoLoadBanner r1 = new AutoLoadBanner(r2, r3, r4);
        this.b.put(r2, r1);
        return;
    L10:
        if ((r0 instanceof AutoLoadBanner) == false) goto L15;
        ((AutoLoadBanner) r0).refreshBanner(r3);
        return;
    L15:
        return;
    }

    public void setInterstitialAutoLoad(String r3, TPInterstitial r4) {
        if (r3 != null) goto L4;
        return;
    L4:
        if (r3.length() <= 0) goto L16;
        boolean r0 = TPSettingManager.getInstance().isOpenAutoLoad(r3);
        AutoLoadUnit r1 = this.b.get(r3);
        if (r1 != null) goto L10;
        AutoLoadInterstitial r2 = new AutoLoadInterstitial(r3, r4, r0);
        this.b.put(r3, r2);
        r2.autoLoadStart();
        return;
    L10:
        if ((r1 instanceof AutoLoadInterstitial) == false) goto L15;
        r1.setAutoLoad(r0);
        ((AutoLoadInterstitial) r1).refreshTpInterstitial(r4);
        return;
    L15:
        return;
    }

    public void setMediaVideoAutoLoad(String r3, TPMediaVideo r4) {
        if (r3 != null) goto L4;
        return;
    L4:
        if (r3.length() <= 0) goto L16;
        TPSettingManager.getInstance().isOpenAutoLoad(r3);
        AutoLoadUnit r0 = this.b.get(r3);
        if (r0 != null) goto L10;
        AutoLoadMediaVideo r1 = new AutoLoadMediaVideo(r3, r4, false);
        this.b.put(r3, r1);
        r1.autoLoadStart();
        return;
    L10:
        if ((r0 instanceof AutoLoadMediaVideo) == false) goto L15;
        r0.setAutoLoad(false);
        ((AutoLoadMediaVideo) r0).refreshMediaVideo(r4);
        return;
    L15:
        return;
    }

    public void setNativeAutoLoad(String r3, TPNative r4) {
        if (r3 != null) goto L4;
        return;
    L4:
        if (r3.length() <= 0) goto L16;
        boolean r0 = TPSettingManager.getInstance().isOpenAutoLoad(r3);
        AutoLoadUnit r1 = this.b.get(r3);
        if (r1 != null) goto L10;
        AutoLoadNative r2 = new AutoLoadNative(r3, r4, r0);
        this.b.put(r3, r2);
        r2.autoLoadStart();
        return;
    L10:
        if ((r1 instanceof AutoLoadNative) == false) goto L15;
        r1.setAutoLoad(r0);
        ((AutoLoadNative) r1).refreshNative(r4);
        return;
    L15:
        return;
    }

    public void setNativeBannerAutoLoad(String r2, TPNativeBanner r3, boolean r4) {
        if (r2 != null) goto L4;
        return;
    L4:
        if (r2.length() <= 0) goto L16;
        AutoLoadUnit r0 = this.b.get(r2);
        if (r0 != null) goto L10;
        AutoLoadNativeBanner r1 = new AutoLoadNativeBanner(r2, r3, r4);
        this.b.put(r2, r1);
        return;
    L10:
        if ((r0 instanceof AutoLoadNativeBanner) == false) goto L15;
        ((AutoLoadNativeBanner) r0).refreshNativeBanner(r3);
        return;
    L15:
        return;
    }

    public void setOfferWallAutoLoad(String r3, TPOfferWall r4) {
        if (r3 != null) goto L4;
        return;
    L4:
        if (r3.length() <= 0) goto L16;
        boolean r0 = TPSettingManager.getInstance().isOpenAutoLoad(r3);
        AutoLoadUnit r1 = this.b.get(r3);
        if (r1 != null) goto L10;
        AutoLoadOfferWall r2 = new AutoLoadOfferWall(r3, r4, r0);
        this.b.put(r3, r2);
        r2.autoLoadStart();
        return;
    L10:
        if ((r1 instanceof AutoLoadOfferWall) == false) goto L15;
        r1.setAutoLoad(r0);
        ((AutoLoadOfferWall) r1).refreshOfferWall(r4);
        return;
    L15:
        return;
    }

    public void setOpenDelayLoadAds(boolean r1) {
        this.d = r1;
    }

    public void setRewardAutoLoad(String r3, TPReward r4) {
        if (r3 != null) goto L4;
        return;
    L4:
        if (r3.length() <= 0) goto L16;
        boolean r0 = TPSettingManager.getInstance().isOpenAutoLoad(r3);
        AutoLoadUnit r1 = this.b.get(r3);
        if (r1 != null) goto L10;
        AutoLoadReward r2 = new AutoLoadReward(r3, r4, r0);
        this.b.put(r3, r2);
        r2.autoLoadStart();
        return;
    L10:
        if ((r1 instanceof AutoLoadReward) == false) goto L15;
        r1.setAutoLoad(r0);
        ((AutoLoadReward) r1).refreshReward(r4);
        return;
    L15:
        return;
    }

    public void startAutoLoadRunnable() {
        TPTaskManager.getInstance().getAutoThreadHandler().removeCallbacks(this.e);
        TPTaskManager.getInstance().getAutoThreadHandler().postDelayed(this.e, 300000);
    }

    public void timeToLoadAd() {
        Iterator<Map.Entry<String, AutoLoadUnit>> r0 = this.b.entrySet().iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().getValue().checkAdExpired();
        goto L4
    }
}
