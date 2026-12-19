package com.tradplus.ads.core;

import android.app.Activity;
import android.text.TextUtils;
import android.widget.Toast;
import com.tradplus.ads.base.GlobalTradPlus;
import com.tradplus.ads.base.TradPlus;
import com.tradplus.ads.base.common.IntervalLock;
import com.tradplus.ads.base.common.LoadMode;
import com.tradplus.ads.base.common.TPTaskManager;
import com.tradplus.ads.base.common.ValidBoolean;
import com.tradplus.ads.base.config.ConfigLoadManager;
import com.tradplus.ads.base.filter.FrequencyUtils;
import com.tradplus.ads.base.filter.NetWorkFrequencyUtils;
import com.tradplus.ads.base.network.TPSettingManager;
import com.tradplus.ads.base.network.response.ConfigResponse;
import com.tradplus.ads.base.util.TradPlusDataConstants;
import com.tradplus.ads.common.serialization.JSON;
import com.tradplus.ads.common.util.CustomLogUtils;
import com.tradplus.ads.common.util.DeviceUtils;
import com.tradplus.ads.common.util.LogUtil;
import com.tradplus.ads.core.cache.AdCache;
import com.tradplus.ads.core.track.LoadLifecycleCallback;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes4.dex */
public class AdMediationManager {
    private static ConcurrentHashMap<String, AdMediationManager> adMediationManagerMap;
    private final long LOAD_FAIL_TIME_INTERVAL;
    private final long LOAD_SUCCESS_BUT_NOT_SHOW_VALID;
    private String bidFloorCurrency;
    private double bidFloorPrice;
    private int cacheNumber;
    private IntervalLock intervalLock;
    private boolean isLoading;
    private LoadLifecycleCallback loadCallback;
    private ValidBoolean loadSuccess;
    private String mAdUnitId;

    class a implements ConfigLoadManager.ConfigLoadListener {
        final /* synthetic */ LoadLifecycleCallback a;
        final /* synthetic */ int b;
        final /* synthetic */ AdMediationManager c;

        a(AdMediationManager r1, LoadLifecycleCallback r2, int r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.tradplus.ads.base.config.ConfigLoadManager.ConfigLoadListener
        public void onFailed(int r1, String r2) {
            this.a.loadEndNoConfig();
        }

        @Override // com.tradplus.ads.base.config.ConfigLoadManager.ConfigLoadListener
        public void onSuccess(ConfigResponse r4) {
            if (r4 != null) goto L5;
            this.a.loadEndNoConfig();
            return;
        L5:
            AdMediationManager.access$000(this.c, r4, this.a);
            AdMediationManager.access$100(this.c, r4, this.a, this.b);
        }
    }

    class b implements Runnable {
        final /* synthetic */ LoadLifecycleCallback a;
        final /* synthetic */ int b;
        final /* synthetic */ ConfigResponse c;
        final /* synthetic */ AdMediationManager d;

        b(AdMediationManager r1, LoadLifecycleCallback r2, int r3, ConfigResponse r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // java.lang.Runnable
        public void run() {
            AdMediationManager r0 = this.d;
            monitor-enter(r0);
            this.a.loadStart(this.b);     // Catch: Throwable -> L7
            AdMediationManager.access$200(this.d, this.b);     // Catch: Throwable -> L7
            ConfigResponse r1 = AdMediationManager.access$300(this.d, this.c);     // Catch: Throwable -> L7
            AdMediationManager.access$400(this.d, r1, this.a, this.b);     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return;
        L7:
            th = move-exception;
            throw th;
        }
    }

    class c implements Runnable {
        final /* synthetic */ AdMediationManager a;

        c(AdMediationManager r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            Activity r0 = GlobalTradPlus.getInstance().getActivity();
            if (r0 == null) goto L6;
            Toast.makeText(r0, "TradPlus TestMode Is On", 1).show();
            return;
        }
    }

    class d implements HbTokenManager.e {
        final /* synthetic */ LoadLifecycleCallback a;
        final /* synthetic */ int b;
        final /* synthetic */ ConfigResponse c;
        final /* synthetic */ int d;
        final /* synthetic */ int e;
        final /* synthetic */ LoadMode f;
        final /* synthetic */ AdMediationManager g;

        d(AdMediationManager r1, LoadLifecycleCallback r2, int r3, ConfigResponse r4, int r5, int r6, LoadMode r7) {
            this.g = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
            this.e = r6;
            this.f = r7;
        }

        @Override // com.tradplus.ads.core.HbTokenManager.e
        public void a(ArrayList<ConfigResponse.WaterfallBean> r13, String r14) {
            if (r13 != null) goto L5;
        L23:
            LoadLifecycleCallback r15 = this.a;
            r15.loadAllNetwork(AdMediationManager.access$500(this.g, r15, r14), AdMediationManager.isReload(this.b), this.b, 0);
            return;
        L5:
            if (r13.size() <= 0) goto L23;
            ArrayList r6 = AdMediationManager.access$600(this.g, this.c, r13, AdMediationManager.isReload(this.b));
            if (r6.size() != 0) goto L11;
            LoadLifecycleCallback r16 = this.a;
            r16.loadAllNetwork(AdMediationManager.access$500(this.g, r16, r14), AdMediationManager.isReload(this.b), this.b, 0);
            return;
        L11:
            int r17 = this.d;
            if (r6.size() > 0) goto L14;
        L16:
            int r7 = r17;
        L17:
            LogUtil.ownShow("AdMediationManager needParallelNum(并行数):" + r7);
            LogUtil.ownShow("mediation reload = " + this.b);
            String r5 = AdMediationManager.access$700(this.g);
            int r8 = this.e;
            int r9 = this.b;
            LoadMode r10 = this.f;
            if (this.c.getNobid() == 0) goto L20;
            boolean r11 = true;
        L21:
            new AdLoadManager(r5, r6, r7, r8, r9, r10, r11).loadWaterfall(this.a);
            return;
        L20:
            r11 = false;
            goto L21
        L14:
            if (AdMediationManager.isReload(this.b) == false) goto L16;
            r7 = 1;
            goto L17
        }
    }

    static {
        adMediationManagerMap = new ConcurrentHashMap();
    }

    private AdMediationManager(String r6) {
        this.LOAD_FAIL_TIME_INTERVAL = 10000;
        this.LOAD_SUCCESS_BUT_NOT_SHOW_VALID = 240000;
        this.isLoading = false;
        this.mAdUnitId = r6;
        this.intervalLock = new IntervalLock(10000);
        this.loadSuccess = new ValidBoolean(240000);
    }

    static /* synthetic */ void access$000(AdMediationManager r0, ConfigResponse r1, LoadLifecycleCallback r2) {
        r0.setUserValueRange(r1, r2);
    }

    static /* synthetic */ void access$100(AdMediationManager r0, ConfigResponse r1, LoadLifecycleCallback r2, int r3) {
        r0.changeThreadAndLoadAd(r1, r2, r3);
    }

    static /* synthetic */ void access$200(AdMediationManager r0, int r1) {
        r0.putBidFloorByAdExpired(r1);
    }

    static /* synthetic */ ConfigResponse access$300(AdMediationManager r0, ConfigResponse r1) {
        return r0.checkBidPrice(r1);
    }

    static /* synthetic */ void access$400(AdMediationManager r0, ConfigResponse r1, LoadLifecycleCallback r2, int r3) {
        r0.checkAndLoadAd(r1, r2, r3);
    }

    static /* synthetic */ String access$500(AdMediationManager r0, LoadLifecycleCallback r1, String r2) {
        return r0.getBiddingNoResultStatus(r1, r2);
    }

    static /* synthetic */ ArrayList access$600(AdMediationManager r0, ConfigResponse r1, ArrayList r2, boolean r3) {
        return r0.getLoadWaterfalls(r1, r2, r3);
    }

    static /* synthetic */ String access$700(AdMediationManager r0) {
        return r0.mAdUnitId;
    }

    private void changeThreadAndLoadAd(ConfigResponse r3, LoadLifecycleCallback r4, int r5) {
        TPTaskManager.getInstance().getLoadThreadHandler().post(new b(this, r4, r5, r3));
    }

    private void checkAndLoadAd(ConfigResponse r18, LoadLifecycleCallback r19, int r20) {
        int r0 = this.cacheNumber;
        if (r0 != 0) goto L6;
        r0 = r18.getCacheNum();
    L6:
        LogUtil.ownShow("AdMediationManager 并行数ParallelNum:" + r0);
        int r1 = this.cacheNumber;
        if (r1 != 0) goto L10;
        r1 = r18.getMinCache();
    L10:
        int r6 = r1;
        LogUtil.ownShow("AdMediationManager 最小缓存数minCache:" + r6);
        ArrayList<ConfigResponse.WaterfallBean> r2 = r18.getWaterfall();
        if (r2 == null) goto L13;
        int r4 = r2.size();
    L14:
        ArrayList<ConfigResponse.WaterfallBean> r5 = r18.getBiddingwaterfall();
        if (r5 == null) goto L17;
        int r7 = r5.size();
    L18:
        ArrayList<ConfigResponse.WaterfallBean> r10 = r18.getC2sbiddingwaterfall();
        if (r10 == null) goto L21;
        int r11 = r10.size();
    L22:
        int r12 = r18.getIs_test_mode();
        String r13 = r18.getAdType();
        if (r12 != 1) goto L32;
        if (r7 <= 0) goto L27;
        ConfigResponse.WaterfallBean r3 = r5.get(0);
    L26:
        isTestMode(r13, r3);
        goto L32
    L27:
        if (r11 <= 0) goto L29;
        r3 = r10.get(0);
        goto L26
    L29:
        if (r4 <= 0) goto L32;
        r3 = r2.get(0);
    L32:
        if (r0 <= 0) goto L87;
        if (r6 <= 0) goto L87;
        if (r4 > 0) goto L39;
        if (r7 > 0) goto L39;
        if (r11 <= 0) goto L87;
    L39:
        if (checkFilter() == false) goto L43;
        r19.loadEnd("4", r20);
        return;
    L43:
        if (NetWorkFrequencyUtils.getInstance().checkGroupFrequency(this.mAdUnitId) == true) goto L46;
        r19.loadEnd("4", r20);
        return;
    L46:
        int r8 = Math.min(r0, (r4 + r7) + r11);
        int r9 = AdCacheManager.getInstance().getReadyAdNum(this.mAdUnitId);
        LogUtil.ownShow("AdMediationManager checkCacheFill hasCache(已有缓存数):" + r9 + " needParallelNum(实际并行数):" + r8 + " minCache(最小缓存数):" + r6);
        LoadMode r14 = getLoadedType(r18.getAd_fill_callback());
        if (this.bidFloorPrice > 0.0d) goto L49;
    L50:
        if (r9 < r6) goto L56;
        if (isReload(r20) == true) goto L56;
        r19.loadEnd("8", r20);
        return;
    L56:
        if (checkHadCache() == true) goto L58;
    L62:
        if (checkHasExclusiveCache() == false) goto L66;
        r19.loadEnd("20", r20);
        return;
    L66:
        if (checkNetwork() == false) goto L69;
        r19.loadEnd("7", r20);
        return;
    L69:
        this.intervalLock.setExpireSecond(r18.getLoadFailedInterval());
        if (this.intervalLock.isLocked() == true) goto L72;
    L75:
        r19.loadEnd("1", r20);
        checkAndLoadBottomWaterfall(r18, r19, r20);
        GlobalTradPlus.getInstance().setConfigParam(this.mAdUnitId, r18);
        if (LoadMode.ECPM != r14) goto L78;
    L84:
        new HbTokenManager(this.mAdUnitId).startBidding(r18, this.bidFloorPrice, this.bidFloorCurrency, r19, r14, new d(this, r19, r20, r18, r8, r6, r14));
        return;
    L78:
        if (r18.getNobid() == 0) goto L84;
        LogUtil.ownShow("AdMediationManager open No Bid Mode");
        AdCache r15 = AdCacheManager.getInstance().getReadyAd(this.mAdUnitId);
        if (r15 == null) goto L84;
        if (r15.getConfigBean() == null) goto L84;
        r19.currentLayerHasCache(r15);
        goto L84
    L72:
        if (TPSettingManager.getInstance().isGlobalCloseLimitReload() == true) goto L75;
        r19.loadEnd("15", r20);
        return;
    L58:
        if (LoadMode.ECPM == r14) goto L62;
        r19.loadEnd("19", r20);
        return;
    L49:
        if (AdCacheManager.getInstance().hasBiddingAdByCaches(this.mAdUnitId) == true) goto L62;
    L87:
        if (hasBottomWaterfall(r18) == true) goto L89;
        r19.loadEnd("9", r20);
        return;
    L89:
        r19.loadEnd("1", r20);
        return;
    L21:
        r11 = 0;
        goto L22
    L17:
        r7 = 0;
        goto L18
    L13:
        r4 = 0;
        goto L14
    }

    private void checkAndLoadBottomWaterfall(ConfigResponse r8, LoadLifecycleCallback r9, int r10) {
        LogUtil.ownShow("TradPlusLog----- LoadMode -----" + getLoadedType(r8.getAd_fill_callback()));
        if (hasBottomWaterfall(r8) == true) goto L6;
        return;
    L6:
        if (AdCacheManager.getInstance().getIncludeBottomReadyNum(this.mAdUnitId) <= 0) goto L8;
        return;
    L8:
        new BottomAdLoadManager(this.mAdUnitId, r8.getBottomwaterfall(), r10, getLoadedType(r8.getAd_fill_callback()), r8.getBottomWaitTime()).loadWaterfall(r9);
    }

    private ConfigResponse checkBidPrice(ConfigResponse r12) {
        Map<String, Object> r3 = GlobalTradPlus.getInstance().getUserLoadParam(this.mAdUnitId);
        Object r6 = r3.get("customBidPrice");     // Catch: Throwable -> L18
        if (r6 == null) goto L6;
        double r7 = Double.parseDouble((String) r6);     // Catch: Throwable -> L18
    L7:
        Object r8 = r3.get("customBidPriceCurrency");     // Catch: Throwable -> L18
        if (r8 == null) goto L10;
        String r9 = (String) r8;     // Catch: Throwable -> L18
    L11:
        String r10 = r9.toUpperCase(Locale.ENGLISH);     // Catch: Throwable -> L18
        if (TPSettingManager.getInstance().isOpenAutoLoad(this.mAdUnitId) == true) goto L14;
    L16:
        this.bidFloorPrice = r7;     // Catch: Throwable -> L18
        this.bidFloorCurrency = r10;     // Catch: Throwable -> L18
        ConfigResponse r11 = checkBidPriceWaterfall(r12, r7, r10);     // Catch: Throwable -> L18
        r3.put("customBidPrice", "0");     // Catch: Throwable -> L18
        r3.put("customBidPriceCurrency", "");     // Catch: Throwable -> L18
        GlobalTradPlus.getInstance().setUserLoadParam(this.mAdUnitId, r3);     // Catch: Throwable -> L18
        return r11;
    L14:
        if (r7 <= 0.0d) goto L16;
        CustomLogUtils.getInstance().logWarn(CustomLogUtils.TradPlusLog.NOT_BIDDING_BY_AUTOLOAD_OPEN, this.mAdUnitId);     // Catch: Throwable -> L18
        r10 = "";
        r7 = 0.0d;
        goto L16
    L10:
        r9 = "";
        goto L11
    L6:
        r7 = 0.0d;
    L18:
        this.bidFloorPrice = 0.0d;
        this.bidFloorCurrency = "";
        r3.put("customBidPrice", this.bidFloorPrice + "");
        r3.put("customBidPriceCurrency", this.bidFloorCurrency);
        GlobalTradPlus.getInstance().setUserLoadParam(this.mAdUnitId, r3);
        return checkBidPriceWaterfall(r12, this.bidFloorPrice, this.bidFloorCurrency);
    }

    private ConfigResponse checkBidPriceWaterfall(ConfigResponse r9, double r10, String r12) {
        if (r9 != null) goto L29;
        return null;
    L29:
        ConfigResponse r0 = (ConfigResponse) JSON.parseObject(JSON.toJSONString(r9), ConfigResponse.class);     // Catch: Throwable -> L28
        if (r10 > 0.0d) goto L10;
        return r0;
    L10:
        if (TextUtils.isEmpty(r12) == false) goto L12;
        r12 = "USD";
    L12:
        int r1 = 0;
        ArrayList<ConfigResponse.WaterfallBean> r3 = r0.getWaterfall();     // Catch: Throwable -> L28
    L15:
        if (r1 >= r3.size()) goto L25;
        ConfigResponse.WaterfallBean r4 = r3.get(r1);     // Catch: Throwable -> L28
        if ("USD".equals(r12) == false) goto L19;
        double r5 = r4.getEcpm();     // Catch: Throwable -> L28
    L21:
        if (r5 >= r10) goto L22;
        AdCacheManager.getInstance().removeCache(this.mAdUnitId, r4.getAdsource_placement_id());     // Catch: Throwable -> L28
        r0.getWaterfall().remove(r4);     // Catch: Throwable -> L28
        goto L15
    L22:
        r1 = r1 + 1;     // Catch: Throwable -> L28
        goto L15
    L19:
        r5 = r4.getEcpm_cny();     // Catch: Throwable -> L28
        goto L21
    L25:
        if (r0.getWaterfall().size() != 0) goto L27;
        CustomLogUtils.getInstance().log(CustomLogUtils.TradPlusLog.LOAD_NORMAL_WATERFALL_HAS_NO_SIZE, this.mAdUnitId);     // Catch: Throwable -> L28
    L27:
        return r0;
    L28:
        return r9;
    }

    private boolean checkFilter() {
        return !FrequencyUtils.getInstance().needFrequencyShow(GlobalTradPlus.getInstance().getContext(), this.mAdUnitId, TradPlusDataConstants.CACHETRADPLUSTYPE);
    }

    private boolean checkHadCache() {
        int r0 = AdCacheManager.getInstance().getReadyAdNum(this.mAdUnitId);
        LogUtil.ownShow("AdMediationManager checkHadCache hasCache:" + r0 + " loadSuccessButNotShow:" + checkHasLoadSuccess());
        if (r0 > 0) goto L5;
    L7:
        return false;
    L5:
        if (checkHasLoadSuccess() == false) goto L7;
        return true;
    }

    private boolean checkHasExclusiveCache() {
        return AdCacheManager.getInstance().hasExclusiveAds(this.mAdUnitId);
    }

    private boolean checkNetwork() {
        return !DeviceUtils.isNetworkAvailable(GlobalTradPlus.getInstance().getContext());
    }

    private String getBiddingNoResultStatus(LoadLifecycleCallback r4, String r5) {
        AdCache r0 = AdCacheManager.getInstance().getBottomCacheAd(this.mAdUnitId);
        if (r0 != null) goto L5;
    L7:
        String r6 = "103";
    L9:
        if (TextUtils.equals("105", r5) == true) goto L11;
        return r6;
    L11:
        return "105";
    L5:
        if (r0.isBottomWaterfall() == false) goto L7;
        r0.setEffectTime(0);
        r4.loadAdLoaded(r0);
        r6 = "1";
        goto L9
    }

    public static synchronized AdMediationManager getInstance(String r3) {
        monitor-enter(AdMediationManager.class);
        AdMediationManager r1 = adMediationManagerMap.get(r3);     // Catch: Throwable -> L9
        if (r1 != null) goto L7;
        r1 = new AdMediationManager(r3);     // Catch: Throwable -> L9
        adMediationManagerMap.put(r3, r1);     // Catch: Throwable -> L9
    L7:
        monitor-exit(AdMediationManager.class);
        return r1;
    L9:
        th = move-exception;
        throw th;
    }

    private ArrayList<ConfigResponse.WaterfallBean> getLoadWaterfalls(ConfigResponse r3, ArrayList<ConfigResponse.WaterfallBean> r4, boolean r5) {
        ArrayList<ConfigResponse.WaterfallBean> r0 = new ArrayList();
        ConfigResponse.ReloadBean r6 = r3.getReload_config();
        if (r5 == false) goto L14;
        if (r6 == null) goto L14;
        int r7 = r6.getRequest_layer();
        if (r7 > 0) goto L9;
        return r0;
    L9:
        if (r7 <= r4.size()) goto L11;
        r7 = r4.size();
    L11:
        int r8 = 0;
    L12:
        if (r8 >= r7) goto L15;
        r0.add(r4.get(r8));
        r8 = r8 + 1;
    L15:
        return r0;
    L14:
        r0.addAll(r4);
        goto L15
    }

    private boolean hasBottomWaterfall(ConfigResponse r2) {
        if (r2.getBottomwaterfall() != null) goto L5;
    L7:
        return false;
    L5:
        if (r2.getBottomwaterfall().size() <= 0) goto L7;
        return true;
    }

    public static boolean isReload(int r1) {
        if (r1 != 9) goto L5;
    L10:
        return true;
    L5:
        if (r1 == 7) goto L10;
        if (r1 == 8) goto L10;
        return false;
    }

    private void isTestMode(String r6, ConfigResponse.WaterfallBean r7) {
        if (r7.getConfigBean() == null) goto L5;
        String r0 = r7.getConfigBean().getPlacementId();
    L6:
        String r8 = r7.getName();
        CustomLogUtils.getInstance().log(CustomLogUtils.TradPlusLog.TPTESTMODE_ON, "");
        if (TextUtils.isEmpty(r6) == true) goto L10;
        CustomLogUtils.getInstance().log(CustomLogUtils.TradPlusLog.TPTESTMODE_TPYE, r6 + " ----- ");
    L10:
        if (TextUtils.isEmpty(r0) == true) goto L13;
        CustomLogUtils.getInstance().log(CustomLogUtils.TradPlusLog.TPTESTMODE_ADSOURCE_PID, r0 + " ----- ");
    L13:
        if (TextUtils.isEmpty(r8) == true) goto L15;
        CustomLogUtils.getInstance().log(CustomLogUtils.TradPlusLog.TPTESTMODE_ADSOURCE_NAME, r8 + " ----- ");
    L15:
        TPTaskManager.getInstance().runOnMainThread(new c(this));
        return;
    L5:
        r0 = "";
        goto L6
    }

    private void load(LoadLifecycleCallback r4, int r5) {
        TradPlus.invoker().checkSDKInit();
        ConfigLoadManager.getInstance().loadConfig(this.mAdUnitId, new a(this, r4, r5));
    }

    private void putBidFloorByAdExpired(int r4) {
        if (12 != r4) goto L6;
        Map<String, Object> r5 = GlobalTradPlus.getInstance().getUserLoadParam(this.mAdUnitId);
        r5.put("customBidPrice", this.bidFloorPrice + "");
        r5.put("customBidPriceCurrency", this.bidFloorCurrency);
        GlobalTradPlus.getInstance().setUserLoadParam(this.mAdUnitId, r5);
        return;
    }

    private void setUserValueRange(ConfigResponse r3, LoadLifecycleCallback r4) {
        ConfigResponse.UvaEcpmBean r5 = r3.getUva_config();
        if (r5 != null) goto L5;
        return;
    L5:
        if (r5.getStatus() == 0) goto L9;
        float r0 = r5.getEcpm_max();
        r4.setUva_ecpm_range(r5.getEcpm_min() + "-" + r0);
        return;
    }

    public boolean checkHasLoadSuccess() {
        return this.loadSuccess.checkResult();
    }

    public boolean checkIsLoading() {
        return this.isLoading;
    }

    public int getCacheNumber() {
        return this.cacheNumber;
    }

    public LoadLifecycleCallback getLoadCallback() {
        return this.loadCallback;
    }

    public LoadMode getLoadedType(int r2) {
        if (r2 != 1) goto L7;
        return LoadMode.ECPM;
    L7:
        return LoadMode.SPEED;
    }

    public void loadAd(LoadLifecycleCallback r1, int r2) {
        this.loadCallback = r1;
        load(r1, r2);
    }

    public synchronized void setAllLoadFail() {
        monitor-enter(this);
        this.intervalLock.tryLock();     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public void setCacheNumber(int r1) {
        this.cacheNumber = r1;
    }

    public synchronized void setLoadSuccess(boolean r2) {
        monitor-enter(this);
        this.loadSuccess.setResult(r2);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public synchronized void setLoading(boolean r1) {
        monitor-enter(this);
        this.isLoading = r1;     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }
}
