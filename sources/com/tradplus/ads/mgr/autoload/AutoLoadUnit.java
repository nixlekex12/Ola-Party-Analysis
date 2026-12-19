package com.tradplus.ads.mgr.autoload;

import com.tradplus.ads.base.common.TPDataManager;
import com.tradplus.ads.base.common.TPTaskManager;
import com.tradplus.ads.base.config.ConfigLoadManager;
import com.tradplus.ads.base.network.response.ConfigResponse;
import com.tradplus.ads.common.util.CustomLogUtils;
import com.tradplus.ads.common.util.LogUtil;
import com.tradplus.ads.core.AdCacheManager;
import com.tradplus.ads.core.track.LoadLifecycleCallback;

/* JADX INFO: loaded from: classes4.dex */
public abstract class AutoLoadUnit {
    private static final int[] k = null;
    private final long a;
    private boolean b;
    private String c;
    private long d;
    private long e;
    private int f;
    private boolean g;
    private final long h;
    private Runnable i;
    private Runnable j;

    class a implements ConfigLoadManager.ConfigLoadListener {
        final /* synthetic */ AutoLoadUnit a;

        a(AutoLoadUnit r1) {
            this.a = r1;
        }

        @Override // com.tradplus.ads.base.config.ConfigLoadManager.ConfigLoadListener
        public void onFailed(int r1, String r2) {
            this.a.loadAdFailed();
        }

        @Override // com.tradplus.ads.base.config.ConfigLoadManager.ConfigLoadListener
        public void onSuccess(ConfigResponse r2) {
            if (r2 != null) goto L5;
            this.a.loadAdFailed();
            return;
        L5:
            this.a.timeToLoadAd(1);
        }
    }

    class b implements Runnable {
        final /* synthetic */ AutoLoadUnit a;

        b(AutoLoadUnit r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            CustomLogUtils.getInstance().log(CustomLogUtils.TradPlusLog.AUTORELOAD_BEGIN);     // Catch: Exception -> L4
            this.a.checkReloadAdExpired(8);     // Catch: Exception -> L4
        L8:
            this.a.startAutoReloadRunnable();
            return;
        L4:
            e = move-exception;
            if (TPDataManager.getInstance().isDebugMode() == false) goto L8;
            e.printStackTrace();
            goto L8
        }
    }

    class c implements Runnable {
        final /* synthetic */ AutoLoadUnit a;

        c(AutoLoadUnit r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            AutoLoadUnit r0 = this.a;
            r0.timeToLoadAd(AutoLoadUnit.a(r0) + 500);
        }
    }

    static {
        k = new int[]{15, 30, 60, 90, 120, 120};
    }

    public AutoLoadUnit(String r3, boolean r4) {
        this.a = 5000;
        this.h = 300000;
        this.j = new c(this);
        this.c = r3;
        this.g = r4;
    }

    static /* synthetic */ int a(AutoLoadUnit r0) {
        return r0.f;
    }

    private void a(boolean r4, int r5) {
        LoadLifecycleCallback r0 = new LoadLifecycleCallback(this.c, null);
        if (r5 != 7) goto L5;
        if (r4 == false) goto L17;
        String r6 = "301";
    L18:
        r0.reloadEvent(r6);
        return;
    L17:
        r6 = "300";
        goto L18
    L5:
        if (r5 != 8) goto L7;
        if (r4 == false) goto L14;
        r6 = "201";
        goto L18
    L14:
        r6 = "200";
        goto L18
    L7:
        if (r5 != 9) goto L20;
        if (r4 == false) goto L11;
        r6 = "101";
        goto L18
    L11:
        r6 = "100";
        goto L18
    }

    public void adClose() {
        CustomLogUtils.getInstance().log(CustomLogUtils.TradPlusLog.AUTOLOAD_ADCLOSED, ":" + this.c);
        loadAd(4);     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        if (TPDataManager.getInstance().isDebugMode() == false) goto L12;
        e.printStackTrace();
        return;
    }

    public void autoLoadStart() {
        if (this.g == true) goto L5;
        return;
    L5:
        CustomLogUtils.getInstance().log(CustomLogUtils.TradPlusLog.OPEN_AUTOLOAD, this.c);
        ConfigLoadManager.getInstance().loadConfig(this.c, new a(this));
    }

    public void checkAdExpired() {
        if (AdCacheManager.getInstance().checkAdCacheTimeout(this.c) == false) goto L6;
        CustomLogUtils.getInstance().log(CustomLogUtils.TradPlusLog.AUTOLOAD_CHECK_EXPIRED, ":" + this.c);
        timeToLoadAd(12);
        return;
    }

    public boolean checkReloadAdExpired(int r8) {
        ConfigResponse r0 = ConfigLoadManager.getInstance().getLocalConfigResponse(this.c);
        boolean r1 = false;
        if (r0 != null) goto L6;
        a(false, r8);
        return false;
    L6:
        ConfigResponse.ReloadBean r2 = r0.getReload_config();
        if (r2 != null) goto L11;
        a(false, r8);
        return false;
    L11:
        if (Math.abs(System.currentTimeMillis() - this.e) >= (r2.getLast_reload_interval() * 1000)) goto L15;
        a(false, r8);
        return false;
    L15:
        if (r8 == 7) goto L30;
        if (r8 == 8) goto L27;
        if (r8 == 9) goto L22;
    L32:
        a(r1, r8);
        if (r1 == false) goto L35;
        loadAd(r8);
    L35:
        return r1;
    L22:
        if (r2.getAdscene_reload() != 1) goto L24;
        r1 = true;
    L24:
        if (r1 == false) goto L32;
        CustomLogUtils.getInstance().log(CustomLogUtils.TradPlusLog.RELOAD_INTO_SCENE);
        goto L32
    L27:
        if (r2.getAuto_reload() != 1) goto L32;
    L31:
        r1 = true;
        goto L32
    L30:
        if (r2.getManual_reload() != 1) goto L32;
        goto L31
    }

    public Runnable createAutoReloadRunnable() {
        return new b(this);
    }

    public boolean isAutoLoad() {
        return this.g;
    }

    public boolean isNeedChangeNetworkAutoLoad() {
        return this.b;
    }

    public void isReadyFailed(int r5) {
        CustomLogUtils.getInstance().log(CustomLogUtils.TradPlusLog.AUTOLOAD_ISRADEYFALSE, ":" + this.c);
        timeToLoadAd(r5);
    }

    public abstract void loadAd(int r1);

    public void loadAdFailed() {
        startAutoReloadRunnable();
        this.e = System.currentTimeMillis();
        LogUtil.ownShow("checkReloadAdExpired reload lastLoadedTime = " + this.e);
        if (this.g == true) goto L5;
        return;
    L5:
        int r0 = this.f;
        int[] r1 = k;
        if (r0 < r1.length) goto L10;
        CustomLogUtils.getInstance().log(CustomLogUtils.TradPlusLog.AUTOLOAD_ALLFAILED, ":" + this.c + " don't load, but reset num to 0, max num:" + this.f);
        int r2 = 0;
    L8:
        this.f = r2;
        return;
    L10:
        CustomLogUtils.getInstance().log(CustomLogUtils.TradPlusLog.AUTOLOAD_ALLFAILED, ":" + this.c + " failed num:" + this.f + " delay time:" + (r1[this.f] * 1000));
        TPTaskManager.getInstance().getAutoThreadHandler().postDelayed(this.j, (long) (r1[this.f] * 1000));
        r2 = this.f + 1;
        goto L8
    }

    public void loadAdLoaded() {
        startAutoReloadRunnable();
        this.e = System.currentTimeMillis();
        LogUtil.ownShow("checkReloadAdExpired reload lastLoadedTime = " + this.e);
        this.f = 0;
    }

    public void loadAdStart() {
        this.d = System.currentTimeMillis();
    }

    public void setAutoLoad(boolean r1) {
        this.g = r1;
    }

    public void setNeedChangeNetworkAutoLoad(boolean r1) {
        this.b = r1;
    }

    public void startAutoReloadRunnable() {
        if (this.i != null) goto L5;
        this.i = createAutoReloadRunnable();
    L5:
        LogUtil.ownShow("startAutoReloadRunnable reload = ");
        TPTaskManager.getInstance().getAutoThreadHandler().removeCallbacks(this.i);
        ConfigResponse r0 = ConfigLoadManager.getInstance().getLocalConfigResponse(this.c);
        if (r0 == null) goto L16;
        ConfigResponse.ReloadBean r1 = r0.getReload_config();
        if (r1 != null) goto L10;
        return;
    L10:
        if (r1.getAuto_reload() != 1) goto L18;
        long r2 = r1.getAuto_check_interval() * 1000;
        if (r2 > 0) goto L14;
        r2 = 300000;
    L14:
        TPTaskManager.getInstance().getAutoThreadHandler().postDelayed(this.i, r2);
        return;
    L18:
        return;
    }

    public void timeToLoadAd(int r6) {
        if (Math.abs(System.currentTimeMillis() - this.d) >= 5000) goto L12;
        return;
    L12:
        loadAd(r6);     // Catch: Exception -> L7
        return;
    L7:
        e = move-exception;
        if (TPDataManager.getInstance().isDebugMode() == false) goto L14;
        e.printStackTrace();
        return;
    }
}
