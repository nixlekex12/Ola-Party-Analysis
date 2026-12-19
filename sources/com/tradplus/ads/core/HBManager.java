package com.tradplus.ads.core;

import android.text.TextUtils;
import android.util.Log;
import com.tradplus.ads.base.adapter.TPBaseAdapter;
import com.tradplus.ads.base.common.LoadMode;
import com.tradplus.ads.base.common.TPTaskManager;
import com.tradplus.ads.base.common.Util;
import com.tradplus.ads.base.config.request.BiddingRequestInfo;
import com.tradplus.ads.base.config.response.BiddingResponse;
import com.tradplus.ads.base.filter.NetWorkFrequencyUtils;
import com.tradplus.ads.base.network.response.ConfigResponse;
import com.tradplus.ads.base.util.TradPlusInterstitialConstants;
import com.tradplus.ads.common.serialization.JSON;
import com.tradplus.ads.common.util.CustomLogUtils;
import com.tradplus.ads.common.util.LogUtil;
import com.tradplus.ads.core.cache.AdCache;
import com.tradplus.ads.core.factory.CustomEventFactory;
import com.tradplus.ads.core.track.LoadLifecycleCallback;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes4.dex */
public class HBManager {
    private String adUnitId;
    private int biddingCount;
    private volatile int biddingEndCount;
    private boolean isEnd;
    private volatile AtomicBoolean isTimeOut;
    private LoadLifecycleCallback loadCallback;
    public final String[] needTokenListenerArray;
    private OnBiddingSuccess onBiddingSuccess;
    private BiddingRequestInfo requestInfo;
    private ConfigResponse response;
    private long timeOutValue;
    public Runnable timeoutRunnable;
    private ConcurrentHashMap<ConfigResponse.WaterfallBean, TrackInfo> trackMap;

    public interface OnBiddingSuccess {
        void biddingEnd();
    }

    public static class TrackInfo {
        private long endTime;
        private String msg;
        private long startTime;
        private String status;

        public TrackInfo() {
            this.startTime = System.currentTimeMillis();
        }

        public long getEndTime() {
            return this.endTime;
        }

        public String getMsg() {
            return this.msg;
        }

        public String getStatus() {
            return this.status;
        }

        public void setEndTime() {
            this.endTime = System.currentTimeMillis() - this.startTime;
        }

        public void setMsg(String r1) {
            this.msg = r1;
        }

        public void setStatus(String r1) {
            this.status = r1;
        }
    }

    class a implements Runnable {
        final /* synthetic */ HBManager a;

        a(HBManager r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            HBManager.access$000(this.a).set(true);
            HBManager.access$100(this.a);
            this.a.endCallBack();
        }
    }

    class b implements Runnable {
        final /* synthetic */ ConfigResponse.WaterfallBean a;
        final /* synthetic */ HBManager b;

        b(HBManager r1, ConfigResponse.WaterfallBean r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.b.getC2SBidding(this.a);
        }
    }

    class c implements TPBaseAdapter.OnC2STokenListener {
        final /* synthetic */ TPBaseAdapter a;
        final /* synthetic */ ConfigResponse.WaterfallBean b;
        final /* synthetic */ TrackInfo c;
        final /* synthetic */ HBManager d;

        c(HBManager r1, TPBaseAdapter r2, ConfigResponse.WaterfallBean r3, TrackInfo r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // com.tradplus.ads.base.adapter.TPBaseAdapter.OnC2STokenListener
        public void onC2SBiddingFailed(String r3, String r4) {
            LogUtil.ownShow("C2S FAILED,code:" + r3 + ",msg:" + r4);
            if (HBManager.access$000(this.d).get() == false) goto L5;
            return;
        L5:
            HBManager r5 = this.d;
            TrackInfo r0 = this.c;
            if (TextUtils.isEmpty(r4) == false) goto L8;
            r4 = "C2S Bidding failed.No price.";
        L8:
            HBManager.access$300(r5, "2", r0, r4);
        }

        @Override // com.tradplus.ads.base.adapter.TPBaseAdapter.OnC2STokenListener
        public void onC2SBiddingResult(double r1) {
        }

        @Override // com.tradplus.ads.base.adapter.TPBaseAdapter.OnC2STokenListener
        public void onC2SBiddingResult(Map<String, Object> r6) {
            if (HBManager.access$000(this.d).get() == false) goto L5;
            return;
        L5:
            double r0 = 0.0d;
            if (r6 == null) goto L14;
            if (r6.containsKey("ecpm") == false) goto L14;
            Object r2 = r6.get("ecpm");
            if ((r2 instanceof Double) == false) goto L12;
            r0 = ((Double) r2).doubleValue();
        L12:
            this.a.setC2sprice(r0);
        L14:
            if (r6 != null) goto L16;
        L20:
            String r7 = "";
        L21:
            HBManager.access$200(this.d, this.a, r0, r7);
            this.b.setC2sAdapter(this.a);
            HBManager.access$300(this.d, "1", this.c, "");
            return;
        L16:
            if (r6.containsKey("encrypted_ecpm") == false) goto L20;
            Object r8 = r6.get("encrypted_ecpm");
            if ((r8 instanceof String) == false) goto L20;
            r7 = (String) r8;
            this.a.setEncodec2sPrice(r7);
            goto L21
        }
    }

    class d implements Runnable {
        final /* synthetic */ ConfigResponse.WaterfallBean a;
        final /* synthetic */ HBManager b;

        d(HBManager r1, ConfigResponse.WaterfallBean r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (HBManager.access$400(this.b, this.a) == false) goto L5;
            HBManager.access$500(this.b, this.a);
            return;
        L5:
            HBManager.access$600(this.b, this.a);
        }
    }

    class e implements TPBaseAdapter.OnS2STokenListener {
        final /* synthetic */ ConfigResponse.WaterfallBean a;
        final /* synthetic */ TPBaseAdapter b;
        final /* synthetic */ TrackInfo c;
        final /* synthetic */ HBManager d;

        class a implements Runnable {
            final /* synthetic */ String a;
            final /* synthetic */ long b;
            final /* synthetic */ Map c;
            final /* synthetic */ e d;

            a(e r1, String r2, long r3, Map r5) {
                this.d = r1;
                this.a = r2;
                this.b = r3;
                this.c = r5;
            }

            @Override // java.lang.Runnable
            public void run() {
                LogUtil.ownShow("bidding token = " + this.a);
                if (TextUtils.isEmpty(this.a) == true) goto L9;
                long r0 = this.b;
                e r1 = this.d;
                HBManager r2 = r1.d;
                ConfigResponse.WaterfallBean r3 = r1.a;
                String r4 = this.a;
                TPBaseAdapter r5 = r1.b;
                if (r0 <= 0) goto L7;
                String r6 = r5.getNetworkVersion();
                String r7 = String.valueOf(this.b);
            L8:
                HBManager.access$700(r2, r3, r4, r6, r7, this.c);
                goto L9
            L7:
                r6 = r5.getNetworkVersion();
                r7 = this.d.b.getBiddingNetworkInfo();
            L9:
                e r8 = this.d;
                HBManager.access$300(r8.d, "1", r8.c, "");
            }
        }

        e(HBManager r1, ConfigResponse.WaterfallBean r2, TPBaseAdapter r3, TrackInfo r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // com.tradplus.ads.base.adapter.TPBaseAdapter.OnS2STokenListener
        public void onTokenResult(String r9, Map<String, Object> r10) {
            if (HBManager.access$000(this.d).get() == false) goto L5;
            return;
        L5:
            long r0 = 0;
            if (r10 != null) goto L8;
        L10:
            long r5 = r0;
            TPTaskManager.getInstance().runDyCorePool(new a(this, r9, r5, r10));
            return;
        L8:
            if (r10.containsKey("time_stamp") == false) goto L10;
            r0 = ((Long) r10.get("time_stamp")).longValue();
            goto L10
        }
    }

    public HBManager(String r10, ConfigResponse r11, LoadLifecycleCallback r12, OnBiddingSuccess r13) {
        this.needTokenListenerArray = new String[]{"18", "19", "50", "55", "57", "2", "74", "23", "76"};
        this.isTimeOut = new AtomicBoolean(false);
        this.timeoutRunnable = new a(this);
        this.loadCallback = r12;
        this.response = r11;
        this.adUnitId = r10;
        this.onBiddingSuccess = r13;
    }

    static /* synthetic */ AtomicBoolean access$000(HBManager r0) {
        return r0.isTimeOut;
    }

    static /* synthetic */ void access$100(HBManager r0) {
        r0.checkTimeOutWaterfall();
    }

    static /* synthetic */ void access$200(HBManager r0, TPBaseAdapter r1, double r2, String r4) {
        r0.setC2sAdsourcement(r1, r2, r4);
    }

    static /* synthetic */ void access$300(HBManager r0, String r1, TrackInfo r2, String r3) {
        r0.setBiddingResult(r1, r2, r3);
    }

    static /* synthetic */ boolean access$400(HBManager r0, ConfigResponse.WaterfallBean r1) {
        return r0.needTokenListener(r1);
    }

    static /* synthetic */ void access$500(HBManager r0, ConfigResponse.WaterfallBean r1) {
        r0.needTokenCallback(r1);
    }

    static /* synthetic */ void access$600(HBManager r0, ConfigResponse.WaterfallBean r1) {
        r0.normalToken(r1);
    }

    static /* synthetic */ void access$700(HBManager r0, ConfigResponse.WaterfallBean r1, String r2, String r3, String r4, Map r5) {
        r0.setS2sAdsourcement(r1, r2, r3, r4, r5);
    }

    private void addExtraLocalParms(Map<String, Object> r3) {
        if (r3.containsKey("country") == false) goto L12;
        Object r0 = r3.get("country");
        if ((r0 instanceof String) == false) goto L12;
        String r1 = (String) r0;
        BiddingRequestInfo.Device r2 = this.requestInfo.getDevice();
        if (r2 == null) goto L12;
        BiddingRequestInfo.Device.Ext r4 = r2.getExt();
        if (r4 == null) goto L12;
        r4.setCountry(r1);
    L12:
        if (r3.containsKey("miui_version_name") == false) goto L21;
        Object r5 = r3.get("miui_version_name");
        if ((r5 instanceof String) == false) goto L21;
        String r6 = (String) r5;
        BiddingRequestInfo.Device r7 = this.requestInfo.getDevice();
        if (r7 == null) goto L21;
        BiddingRequestInfo.Device.Ext r8 = r7.getExt();
        if (r8 == null) goto L21;
        r8.setMiui_version_name(r6);
    L21:
        if (r3.containsKey("mimarket_version") == false) goto L30;
        Object r9 = r3.get("mimarket_version");
        if ((r9 instanceof String) == false) goto L30;
        String r10 = (String) r9;
        BiddingRequestInfo.App r11 = this.requestInfo.getApp();
        if (r11 == null) goto L30;
        BiddingRequestInfo.App.Ext r12 = r11.getExt();
        if (r12 == null) goto L30;
        r12.setMimarket_version(r10);
    L30:
        if (r3.containsKey("googleplay_version") == false) goto L39;
        Object r13 = r3.get("googleplay_version");
        if ((r13 instanceof String) == false) goto L40;
        String r14 = (String) r13;
        BiddingRequestInfo.App r15 = this.requestInfo.getApp();
        if (r15 == null) goto L41;
        BiddingRequestInfo.App.Ext r16 = r15.getExt();
        if (r16 == null) goto L42;
        r16.setGoogleplay_version(r14);
        return;
    L42:
        return;
    L41:
        return;
    L40:
        return;
    }

    private void checkTimeOutWaterfall() {
        Iterator<Map.Entry<ConfigResponse.WaterfallBean, TrackInfo>> r0 = this.trackMap.entrySet().iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        TrackInfo r1 = r0.next().getValue();
        if (r1.getEndTime() != 0) goto L4;
        r1.setEndTime();
        r1.setStatus("3");
        goto L4
    }

    private long getTimeOutValue() {
        ArrayList<ConfigResponse.WaterfallBean> r0 = this.response.getBiddingwaterfall();
        if (r0 != null) goto L5;
    L7:
        long r5 = 0;
    L9:
        if (r5 <= 0) goto L11;
        return r5;
    L11:
        ArrayList<ConfigResponse.WaterfallBean> r1 = this.response.getC2sbiddingwaterfall();
        if (r1 == null) goto L17;
        if (r1.size() <= 0) goto L17;
        r5 = (long) (r1.get(0).getBuyeruidTimeout() * 1000.0f);
    L17:
        if (r5 > 0) goto L21;
        return 5000;
    L21:
        return r5;
    L5:
        if (r0.size() <= 0) goto L7;
        r5 = (long) (r0.get(0).getBuyeruidTimeout() * 1000.0f);
        goto L9
    }

    private void logNotFoundAdater(String r5) {
        Log.w("TradPlusLog", "****************");
        CustomLogUtils.getInstance().logWarn(CustomLogUtils.TradPlusLog.NOTFOUNT_ADAPTER, r5);
        Log.w("TradPlusLog", "****************");
    }

    private void needTokenCallback(ConfigResponse.WaterfallBean r6) {
        TrackInfo r0 = new TrackInfo();
        String r1 = r6.getCustomClassName();     // Catch: Throwable -> L9
        this.trackMap.put(r6, r0);     // Catch: Throwable -> L9
        this.loadCallback.startBiddingEvent(r6);     // Catch: Throwable -> L9
        TPBaseAdapter r2 = CustomEventFactory.create(r1);     // Catch: Throwable -> L9
        if (r2 != null) goto L7;
        setBiddingResult("13", r0, "");     // Catch: Throwable -> L9
        logNotFoundAdater(r1);     // Catch: Throwable -> L9
        return;
    L7:
        r2.initAdapter(this.adUnitId, r6, -1, null);     // Catch: Throwable -> L9
        r2.getBiddingToken(new e(this, r6, r2, r0));     // Catch: Throwable -> L9
        return;
    L9:
        th = move-exception;
        setBiddingResult("2", r0, "Bidding Crash.unknow error");
        th.printStackTrace();
    }

    private boolean needTokenListener(ConfigResponse.WaterfallBean r5) {
        int r1 = 0;
    L4:
        if (r1 >= this.needTokenListenerArray.length) goto L10;
        if (TextUtils.equals(r5.getId(), this.needTokenListenerArray[r1]) == true) goto L7;
        r1 = r1 + 1;
        goto L4
    L7:
        return true;
    L10:
        return false;
    }

    private void normalToken(ConfigResponse.WaterfallBean r13) {
        TrackInfo r0 = new TrackInfo();
        String r1 = r13.getCustomClassName();     // Catch: Throwable -> L10
        this.trackMap.put(r13, r0);     // Catch: Throwable -> L10
        this.loadCallback.startBiddingEvent(r13);     // Catch: Throwable -> L10
        TPBaseAdapter r2 = CustomEventFactory.create(r1);     // Catch: Throwable -> L10
        if (r2 != null) goto L8;
        setBiddingResult("13", r0, "");     // Catch: Throwable -> L10
        logNotFoundAdater(r1);     // Catch: Throwable -> L10
        return;
    L8:
        r2.initAdapter(this.adUnitId, r13, -1, null);     // Catch: Throwable -> L10
        String r8 = r2.getBiddingToken();     // Catch: Throwable -> L10
        LogUtil.ownShow("bidding token = " + r8);     // Catch: Throwable -> L10
        setS2sAdsourcement(r13, r8, r2.getNetworkVersion(), r2.getBiddingNetworkInfo(), null);     // Catch: Throwable -> L10
        setBiddingResult("1", r0, "");     // Catch: Throwable -> L10
        return;
    L10:
        th = move-exception;
        setBiddingResult("2", r0, "Bidding Crash.unknow error");
        th.printStackTrace();
    }

    private void prepareRequestInfo(BiddingRequestInfo r3, ConfigResponse.WaterfallBean r4) {
        if (TradPlusInterstitialConstants.isBannerType(this.response.getAdType()) == false) goto L7;
        BiddingRequestInfo.Imp.Banner r5 = new BiddingRequestInfo.Imp.Banner();
    L5:
        r3.getImp().get(0).setBanner(r5);
        return;
    L7:
        if (TradPlusInterstitialConstants.isRewardType(this.response.getAdType()) == true) goto L15;
        if (TradPlusInterstitialConstants.isInterstitialType(this.response.getAdType()) == true) goto L15;
        if (TradPlusInterstitialConstants.isNativeType(this.response.getAdType()) == false) goto L20;
        BiddingRequestInfo.Imp.NativeAd r6 = new BiddingRequestInfo.Imp.NativeAd();
        r3.getImp().get(0).setNativead(r6);
        return;
    L20:
        return;
    L15:
        if (TradPlusInterstitialConstants.isInterstitialType(this.response.getAdType()) == false) goto L17;
        r3.getImp().get(0).setInstl(1);
    L18:
        r5 = new BiddingRequestInfo.Imp.Banner();
        goto L5
    L17:
        BiddingRequestInfo.Imp.Video r7 = new BiddingRequestInfo.Imp.Video(TradPlusInterstitialConstants.isRewardType(this.response.getAdType()) ? 1 : 0);
        r3.getImp().get(0).setVideo(r7);
        goto L18
    }

    private void setBiddingResult(String r2, TrackInfo r3, String r4) {
        if (this.isTimeOut.get() == true) goto L6;
        r3.setEndTime();
        r3.setStatus(r2);
        r3.setMsg(r4);
        checkBiddingEnd();
        return;
    }

    private synchronized void setC2sAdsourcement(TPBaseAdapter r6, double r7, String r9) {
        monitor-enter(this);
        List<BiddingRequestInfo.C2SBiddingWaterfall> r0 = this.requestInfo.getC2sadsourceplacements();     // Catch: Throwable -> L6
        int r1 = Util.parseToInteger(r6.getWaterfallBean().getAdsource_placement_id());     // Catch: Throwable -> L6
        int r2 = Util.parseToInteger(r6.getNetworkId());     // Catch: Throwable -> L6
        String r3 = r6.getNetworkVersion();     // Catch: Throwable -> L6
        String r8 = r6.getNetworkName();     // Catch: Throwable -> L6
        BiddingRequestInfo.C2SBiddingWaterfall r4 = new BiddingRequestInfo.C2SBiddingWaterfall();     // Catch: Throwable -> L6
        r4.setId(r1);     // Catch: Throwable -> L6
        r4.setNetworkid(r2);     // Catch: Throwable -> L6
        r4.setNetworkname(r8);     // Catch: Throwable -> L6
        r4.setNetworksdkver(r3);     // Catch: Throwable -> L6
        r4.setPrice(r7);     // Catch: Throwable -> L6
        r4.setEncrypted_ecpm(r9);     // Catch: Throwable -> L6
        r0.add(r4);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    private synchronized void setS2sAdsourcement(ConfigResponse.WaterfallBean r10, String r11, String r12, String r13, Map<String, Object> r14) {
        monitor-enter(this);
        int r0 = 0;
        if (r14 != null) goto L31;
        int r5 = 0;
        int r6 = 0;
        int r7 = 0;
    L25:
        this.requestInfo.getAdsourceplacements().add(new BiddingRequestInfo.AdSourcePlacements(r10, r11, r12, r13, r5, r6, r7));     // Catch: Throwable -> L28
        monitor-exit(this);
        return;
    L28:
        th = move-exception;
        throw th;
    L31:
        if (r14.containsKey("bid_banner_w") == true) goto L8;
    L16:
        int r1 = 0;
    L17:
        int r2 = 0;
    L19:
        if (r14.containsKey("is_hybrid_setup") == true) goto L21;
    L23:
        addExtraLocalParms(r14);     // Catch: Throwable -> L28
        r7 = r0;
        r5 = r1;
        r6 = r2;
        goto L25
    L21:
        if ((r14.get("is_hybrid_setup") instanceof Integer) == false) goto L23;
        r0 = ((Integer) r14.get("is_hybrid_setup")).intValue();     // Catch: Throwable -> L28
        goto L23
    L8:
        if (r14.containsKey("bid_banner_h") == false) goto L16;
        Object r3 = r14.get("bid_banner_w");     // Catch: Throwable -> L28
        if ((r3 instanceof Integer) == false) goto L12;
        r1 = ((Integer) r3).intValue();     // Catch: Throwable -> L28
    L13:
        Object r4 = r14.get("bid_banner_h");     // Catch: Throwable -> L28
        if ((r4 instanceof Integer) == false) goto L17;
        r2 = ((Integer) r4).intValue();     // Catch: Throwable -> L28
        goto L19
    L12:
        r1 = 0;
        goto L13
    }

    public void checkBiddingEnd() {
        this.biddingEndCount++;
        if (this.biddingEndCount >= this.biddingCount) goto L5;
        return;
    L5:
        if (this.isTimeOut.get() == true) goto L9;
        endCallBack();
        return;
    }

    public synchronized void endCallBack() {
        monitor-enter(this);
    L8:
        th = move-exception;
        throw th;
    L4:
        if (this.isEnd == true) goto L6;
        this.isEnd = true;     // Catch: Throwable -> L8
        this.onBiddingSuccess.biddingEnd();     // Catch: Throwable -> L8
    L6:
        monitor-exit(this);
    }

    public void getC2S() {
        ArrayList<ConfigResponse.WaterfallBean> r0 = this.response.getC2sbiddingwaterfall();
        if (r0 != null) goto L5;
        return;
    L5:
        Iterator r1 = new ArrayList(r0).iterator();
    L7:
        if (r1.hasNext() == false) goto L34;
        ConfigResponse.WaterfallBean r2 = (ConfigResponse.WaterfallBean) r1.next();
        AdCache r3 = AdCacheManager.getInstance().isExistCache(this.adUnitId, r2);
        if (r3 != null) goto L10;
        if (NetWorkFrequencyUtils.getInstance().checkNetworkFrequency(r2) == false) goto L32;
        if (NetWorkFrequencyUtils.getInstance().checkAdSourceFilter(r2) == false) goto L32;
        TPTaskManager.getInstance().runDyCorePool(new b(this, r2));
    L32:
        checkBiddingEnd();
        goto L7
    L10:
        ConfigResponse.WaterfallBean r4 = r3.getConfigBean();
        if (r2.getAdsource_placement_id().equals(r4.getAdsource_placement_id()) == false) goto L16;
        BiddingResponse.PayLoadInfo r5 = r4.getPayLoadInfo();
        if (r5 == null) goto L16;
        r2.setPayLoadInfo(r5);
        r2.setC2sAdapter(r4.getC2sAdapter());
    L16:
        if (LoadMode.ECPM != getLoadedType(this.response.getAd_fill_callback())) goto L18;
    L20:
        TPBaseAdapter r6 = r3.getAdapter();
        if (r6 == null) goto L32;
        ConfigResponse.WaterfallBean r7 = r6.getWaterfallBean();
        if (r7 == null) goto L32;
        if (r7.getPayLoadInfo() == null) goto L32;
        setC2sAdsourcement(r6, r6.getC2sprice(), "");
        goto L32
    L18:
        if (this.response.getNobid() == 0) goto L20;
    }

    public void getC2SBidding(ConfigResponse.WaterfallBean r6) {
        TrackInfo r0 = new TrackInfo();
        String r1 = r6.getCustomClassName();     // Catch: Throwable -> L9
        this.trackMap.put(r6, r0);     // Catch: Throwable -> L9
        this.loadCallback.startBiddingEvent(r6);     // Catch: Throwable -> L9
        TPBaseAdapter r2 = CustomEventFactory.create(r1);     // Catch: Throwable -> L9
        if (r2 != null) goto L7;
        setBiddingResult("13", r0, "");     // Catch: Throwable -> L9
        logNotFoundAdater(r1);     // Catch: Throwable -> L9
        return;
    L7:
        r2.initAdapter(this.adUnitId, r6, -1, null);     // Catch: Throwable -> L9
        r2.C2SBidding(this.adUnitId, r6, new c(this, r2, r6, r0));     // Catch: Throwable -> L9
        return;
    L9:
        th = move-exception;
        setBiddingResult("2", r0, "Bidding Crash.unknow error");
        th.printStackTrace();
    }

    public LoadMode getLoadedType(int r2) {
        if (r2 != 1) goto L7;
        return LoadMode.ECPM;
    L7:
        return LoadMode.SPEED;
    }

    public void getS2SToken() {
        ArrayList<ConfigResponse.WaterfallBean> r0 = this.response.getBiddingwaterfall();
        if (r0 != null) goto L5;
        return;
    L5:
        Iterator r1 = new ArrayList(r0).iterator();
    L7:
        if (r1.hasNext() == false) goto L30;
        ConfigResponse.WaterfallBean r2 = (ConfigResponse.WaterfallBean) r1.next();
        AdCache r3 = AdCacheManager.getInstance().isExistCache(this.adUnitId, r2);
        if (r3 == null) goto L21;
        ConfigResponse.WaterfallBean r4 = r3.getConfigBean();
        if (r2.getAdsource_placement_id().equals(r4.getAdsource_placement_id()) == false) goto L16;
        BiddingResponse.PayLoadInfo r5 = r4.getPayLoadInfo();
        if (r5 == null) goto L16;
        r2.setPayLoadInfo(r5);
    L16:
        if (LoadMode.ECPM == getLoadedType(this.response.getAd_fill_callback())) goto L21;
        if (this.response.getNobid() == 0) goto L21;
    L25:
        checkBiddingEnd();
    L21:
        if (NetWorkFrequencyUtils.getInstance().checkNetworkFrequency(r2) == false) goto L25;
        if (NetWorkFrequencyUtils.getInstance().checkAdSourceFilter(r2) == false) goto L25;
        if (r2.getIs_adx() != 1) goto L29;
        prepareRequestInfo(this.requestInfo, r2);
    L29:
        LogUtil.ownShow("requestInfo = " + JSON.toJSONString(this.requestInfo));
        TPTaskManager.getInstance().runDyCorePool(new d(this, r2));
        goto L7
    }

    public void startBidding(BiddingRequestInfo r3, ConcurrentHashMap<ConfigResponse.WaterfallBean, TrackInfo> r4) {
        this.trackMap = r4;
        this.requestInfo = r3;
        this.timeOutValue = getTimeOutValue();
        TPTaskManager.getInstance().getThresholdThreadHandler().postDelayed(this.timeoutRunnable, this.timeOutValue);
        int r5 = 0;
        if (this.response.getBiddingwaterfall() != null) goto L5;
        int r6 = 0;
    L7:
        if (this.response.getC2sbiddingwaterfall() == null) goto L10;
        r5 = this.response.getC2sbiddingwaterfall().size();
    L10:
        this.biddingCount = r6 + r5;
        getS2SToken();
        getC2S();
        return;
    L5:
        r6 = this.response.getBiddingwaterfall().size();
        goto L7
    }
}
