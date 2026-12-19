package com.tradplus.ads.core;

import android.text.TextUtils;
import com.tradplus.ads.base.adapter.TPBaseAdapter;
import com.tradplus.ads.base.common.LoadMode;
import com.tradplus.ads.base.common.TPDataManager;
import com.tradplus.ads.base.common.TPError;
import com.tradplus.ads.base.common.Util;
import com.tradplus.ads.base.config.BiddingLoadManager;
import com.tradplus.ads.base.config.request.BiddingRequestInfo;
import com.tradplus.ads.base.config.response.BiddingResponse;
import com.tradplus.ads.base.network.response.ConfigResponse;
import com.tradplus.ads.common.serialization.JSON;
import com.tradplus.ads.common.util.LogUtil;
import com.tradplus.ads.core.cache.AdCache;
import com.tradplus.ads.core.track.LoadLifecycleCallback;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes4.dex */
public class HbTokenManager {
    private int is_test_mode;
    private LoadMode loaded_type;
    private String mAdUnitId;
    private e mListener;
    private ConfigResponse mResponse;
    private BiddingRequestInfo requestInfo;
    private ConcurrentHashMap<ConfigResponse.WaterfallBean, HBManager.TrackInfo> trackMap;

    class a implements HBManager.OnBiddingSuccess {
        final /* synthetic */ BiddingRequestInfo a;
        final /* synthetic */ ArrayList b;
        final /* synthetic */ LoadLifecycleCallback c;
        final /* synthetic */ HbTokenManager d;

        a(HbTokenManager r1, BiddingRequestInfo r2, ArrayList r3, LoadLifecycleCallback r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // com.tradplus.ads.core.HBManager.OnBiddingSuccess
        public void biddingEnd() {
            List<BiddingRequestInfo.BiddingWaterfall> r0 = this.a.getBiddingwaterfall();
            Iterator<ConfigResponse.WaterfallBean> r1 = HbTokenManager.access$000(this.d).getWaterfall().iterator();
        L4:
            if (r1.hasNext() == false) goto L6;
            ConfigResponse.WaterfallBean r2 = r1.next();
            BiddingRequestInfo.BiddingWaterfall r3 = new BiddingRequestInfo.BiddingWaterfall();
            r3.setId(Util.parseToInteger(r2.getAdsource_placement_id()));
            r3.setValue(String.valueOf(r2.getEcpm()));
            r0.add(r3);
            goto L4
        L6:
            Iterator r4 = this.b.iterator();
        L8:
            if (r4.hasNext() == false) goto L19;
            ConfigResponse.WaterfallBean r5 = (ConfigResponse.WaterfallBean) r4.next();
            BiddingResponse.PayLoadInfo r6 = r5.getPayLoadInfo();
            if (HbTokenManager.access$100(this.d, r6) == true) goto L11;
            if (r6 == null) goto L8;
            HbTokenManager.sendLosNotification("102", r5, this.c);
            goto L8
        L11:
            BiddingRequestInfo.BiddingWaterfall r7 = new BiddingRequestInfo.BiddingWaterfall();
            r7.setId(r6.getId());
            r7.setValue(r6.getExt().getValue());
            if (LoadMode.ECPM != HbTokenManager.access$200(this.d)) goto L14;
        L16:
            r0.add(r7);
            r5.setPayLoadInfo(r6);
            goto L8
        L14:
            if (HbTokenManager.access$000(this.d).getNobid() == 0) goto L16;
            r7.setBid_cache(1);
            goto L16
        L19:
            ArrayList<AdCache> r8 = AdCacheManager.getInstance().hasBiddingAdByCachesList(HbTokenManager.access$300(this.d));
            ArrayList<ConfigResponse.WaterfallBean> r9 = HbTokenManager.access$000(this.d).getC2sbiddingwaterfall();
            if (LoadMode.ECPM != HbTokenManager.access$200(this.d)) goto L22;
        L35:
            List<BiddingRequestInfo.C2SBiddingWaterfall> r10 = this.a.getC2sadsourceplacements();
            List<BiddingRequestInfo.AdSourcePlacements> r11 = this.a.getAdsourceplacements();
            if (r11 != null) goto L38;
        L39:
            if (r10 != null) goto L41;
        L45:
            Iterator r12 = HbTokenManager.access$400(this.d).entrySet().iterator();
        L47:
            if (r12.hasNext() == false) goto L49;
            Map.Entry r13 = (Map.Entry) r12.next();
            this.c.endBiddingEvent((ConfigResponse.WaterfallBean) r13.getKey(), null, (HBManager.TrackInfo) r13.getValue(), ((HBManager.TrackInfo) r13.getValue()).getStatus());
            goto L47
        L49:
            HbTokenManager.access$500(this.d);
            LogUtil.ownShow("HbTokenManager startRequestToken request list is null");
            return;
        L41:
            if (r10.size() <= 0) goto L45;
        L43:
            HbTokenManager r14 = this.d;
            HbTokenManager.access$600(r14, this.a, this.c, HbTokenManager.access$400(r14));
            return;
        L38:
            if (r11.size() > 0) goto L43;
        L22:
            if (HbTokenManager.access$000(this.d).getNobid() == 0) goto L35;
            if (r8 == null) goto L35;
            if (r8.size() <= 0) goto L35;
            if (r9 == null) goto L35;
            Iterator<ConfigResponse.WaterfallBean> r15 = r9.iterator();
        L29:
            if (r15.hasNext() == false) goto L35;
            ConfigResponse.WaterfallBean r16 = r15.next();
            BiddingResponse.PayLoadInfo r17 = r16.getPayLoadInfo();
            if (HbTokenManager.access$100(this.d, r17) == true) goto L32;
            if (r17 == null) goto L29;
            HbTokenManager.sendLosNotification("102", r16, this.c);
            goto L29
        L32:
            BiddingRequestInfo.BiddingWaterfall r18 = new BiddingRequestInfo.BiddingWaterfall();
            r18.setId(r17.getId());
            r18.setValue(r17.getExt().getValue());
            r18.setBid_cache(1);
            r0.add(r18);
            r16.setPayLoadInfo(r17);
            r16.setC2sAdapter(r16.getC2sAdapter());
            goto L29
        }
    }

    class b implements BiddingLoadManager.BiddingLoadListener {
        final /* synthetic */ LoadLifecycleCallback a;
        final /* synthetic */ ConcurrentHashMap b;
        final /* synthetic */ long c;
        final /* synthetic */ HbTokenManager d;

        b(HbTokenManager r1, LoadLifecycleCallback r2, ConcurrentHashMap r3, long r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // com.tradplus.ads.base.config.BiddingLoadManager.BiddingLoadListener
        public void onFailed(int r4, String r5) {
            this.a.endBiddingServiceEvent(this.c, false);
            HbTokenManager.access$800(this.d, null, this.b, this.a, TPError.parseErrorCode(r4));
            HbTokenManager.access$500(this.d);
        }

        @Override // com.tradplus.ads.base.config.BiddingLoadManager.BiddingLoadListener
        public void onSuccess(BiddingResponse r5) {
            HbTokenManager.access$700(this.d, r5, this.a);
            HbTokenManager.access$800(this.d, r5, this.b, this.a, null);
            this.a.endBiddingServiceEvent(this.c, true);
        }
    }

    class c implements BiddingLoadManager.BiddingNotificationListener {
        final /* synthetic */ LoadLifecycleCallback a;
        final /* synthetic */ ConfigResponse.WaterfallBean b;
        final /* synthetic */ String c;

        c(LoadLifecycleCallback r1, ConfigResponse.WaterfallBean r2, String r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.tradplus.ads.base.config.BiddingLoadManager.BiddingNotificationListener
        public void onFailed(int r3, String r4) {
            this.a.sendLossNotification(this.b, TPError.parseErrorCode(r3), this.c);
        }

        @Override // com.tradplus.ads.base.config.BiddingLoadManager.BiddingNotificationListener
        public void onSuccess(String r4) {
            this.a.sendLossNotification(this.b, "1", this.c);
        }
    }

    class d implements BiddingLoadManager.BiddingNotificationListener {
        final /* synthetic */ boolean a;
        final /* synthetic */ LoadLifecycleCallback b;
        final /* synthetic */ ConfigResponse.WaterfallBean c;

        d(boolean r1, LoadLifecycleCallback r2, ConfigResponse.WaterfallBean r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.tradplus.ads.base.config.BiddingLoadManager.BiddingNotificationListener
        public void onFailed(int r2, String r3) {
            if (this.a == false) goto L5;
            this.b.sendWinNotification(this.c, TPError.parseErrorCode(r2));
            return;
        L5:
            this.b.sendDisPlayNotification(this.c, TPError.parseErrorCode(r2));
        }

        @Override // com.tradplus.ads.base.config.BiddingLoadManager.BiddingNotificationListener
        public void onSuccess(String r3) {
            if (this.a == false) goto L5;
            this.b.sendWinNotification(this.c, "1");
            return;
        L5:
            this.b.sendDisPlayNotification(this.c, "1");
        }
    }

    interface e {
        void a(ArrayList<ConfigResponse.WaterfallBean> r1, String r2);
    }

    public HbTokenManager(String r2) {
        this.trackMap = new ConcurrentHashMap();
        this.mAdUnitId = r2;
    }

    static /* synthetic */ ConfigResponse access$000(HbTokenManager r0) {
        return r0.mResponse;
    }

    static /* synthetic */ boolean access$100(HbTokenManager r0, BiddingResponse.PayLoadInfo r1) {
        return r0.checkPayLoadInfoValid(r1);
    }

    static /* synthetic */ LoadMode access$200(HbTokenManager r0) {
        return r0.loaded_type;
    }

    static /* synthetic */ String access$300(HbTokenManager r0) {
        return r0.mAdUnitId;
    }

    static /* synthetic */ ConcurrentHashMap access$400(HbTokenManager r0) {
        return r0.trackMap;
    }

    static /* synthetic */ void access$500(HbTokenManager r0) {
        r0.biddingFailedOrTokenFailed();
    }

    static /* synthetic */ void access$600(HbTokenManager r0, BiddingRequestInfo r1, LoadLifecycleCallback r2, ConcurrentHashMap r3) {
        r0.startBidding(r1, r2, r3);
    }

    static /* synthetic */ void access$700(HbTokenManager r0, BiddingResponse r1, LoadLifecycleCallback r2) {
        r0.mergeHbWaterfall(r1, r2);
    }

    static /* synthetic */ void access$800(HbTokenManager r0, BiddingResponse r1, ConcurrentHashMap r2, LoadLifecycleCallback r3, String r4) {
        r0.trackBiddingEndEvent(r1, r2, r3, r4);
    }

    private void biddingFailedOrTokenFailed() {
        if (LoadMode.ECPM != this.loaded_type) goto L5;
    L20:
        this.mListener.a(this.mResponse.getWaterfall(), "2");
        return;
    L5:
        if (this.mResponse.getNobid() == 0) goto L20;
        ArrayList<AdCache> r0 = AdCacheManager.getInstance().hasBiddingAdByCachesList(this.mAdUnitId);
        ArrayList<ConfigResponse.WaterfallBean> r1 = new ArrayList();
        if (r0 != null) goto L9;
    L19:
        r1.addAll(this.mResponse.getWaterfall());
        LastRoundResultManager r2 = LastRoundResultManager.getInstance(this.mAdUnitId);
        this.mListener.a(r2.mergeHBWaterFallResults(r1), "2");
        return;
    L9:
        if (r0.size() <= 0) goto L19;
        int r3 = 0;
    L12:
        if (r3 >= r0.size()) goto L19;
        AdCache r4 = r0.get(r3);
        if (r4 == null) goto L18;
        ConfigResponse.WaterfallBean r5 = r4.getConfigBean();
        if (r5 == null) goto L18;
        r1.add(r5);
    L18:
        r3 = r3 + 1;
        goto L12
    }

    private boolean checkAndStartCountdown(ConfigResponse.WaterfallBean r5, BiddingResponse.PayLoadInfo r6, LoadLifecycleCallback r7) {
        if (checkNbrStatus(r5, r6, r7) == true) goto L6;
        return false;
    L6:
        long r0 = r5.getPayloadTimeout() * 1000;
        if (TPDataManager.getInstance().isDebugMode() == false) goto L9;
        r0 = 300000;
    L9:
        r6.setValidTime(r0);
        r6.setStartTime(System.currentTimeMillis());
        BiddingResponse.PayLoadInfo r1 = r5.getPayLoadInfo();
        if (r1 == null) goto L16;
        r1.setHighPrice(r6.getExt().getValue());
        r1.setHighaspid(r5.getAdsource_placement_id());
        if (AdCacheManager.getInstance().removeHbCache(this.mAdUnitId, r1) == false) goto L14;
        String r2 = "4902";
    L15:
        sendLosNotification(r2, r5, r7);
        goto L16
    L14:
        r2 = "102";
    L16:
        r5.setPayLoadInfo(r6);
        return true;
    }

    private boolean checkNbrStatus(ConfigResponse.WaterfallBean r10, BiddingResponse.PayLoadInfo r11, LoadLifecycleCallback r12) {
        if (r11 != null) goto L5;
    L10:
        String r4 = "4902";
        if (r11 != null) goto L13;
    L18:
        if (r11 == null) goto L38;
        if (r11.getNbr() != 40) goto L38;
        if (r10.getC2sAdapter() == null) goto L24;
        boolean r5 = true;
    L25:
        BiddingResponse.PayLoadInfo r6 = r10.getPayLoadInfo();
        if (r6 == null) goto L33;
        if (AdCacheManager.getInstance().removeHbCache(this.mAdUnitId, r6) == true) goto L31;
        r4 = "102";
    L31:
        sendLosNotification(r4, r10, r12);
    L33:
        if (r11.getIsbid() != 1) goto L36;
        if (r5 == true) goto L36;
        r12.sendLossNotification(r10, "1", "102");
    L36:
        return false;
    L24:
        r5 = false;
    L38:
        if (checkPayLoadInfoValid(r11) == true) goto L40;
        return false;
    L40:
        return true;
    L13:
        if (r11.getNbr() != 41) goto L18;
        if (AdCacheManager.getInstance().isExistCache(this.mAdUnitId, r10) == null) goto L17;
        sendLosNotification("4902", r10, r12);
    L17:
        return false;
    L5:
        if (r11.getIsbid() != 1) goto L10;
        if (r11.getNbr() != 35) goto L10;
        r12.sendLossNotification(r10, "1", "102");
        return false;
    }

    public static boolean checkPayLoadInfoExist(ConfigResponse.WaterfallBean r3) {
        if (r3 != null) goto L6;
        return false;
    L6:
        if (r3.getPayLoadInfo() == null) goto L15;
        BiddingResponse.PayLoadInfo r4 = r3.getPayLoadInfo();
        if (r4 != null) goto L11;
        return false;
    L11:
        if (r4.getAdm() != null) goto L15;
        if (r4.getPayload() != null) goto L15;
        return false;
    L15:
        return true;
    }

    private boolean checkPayLoadInfoValid(BiddingResponse.PayLoadInfo r10) {
        if (r10 != null) goto L6;
        return false;
    L6:
        if (r10.getAdm() != null) goto L11;
        if (r10.getPayload() != null) goto L11;
        return false;
    L11:
        if (r10.getIsbid() == 1) goto L14;
        return false;
    L14:
        if (AdCacheManager.getInstance().isExistHbCache(this.mAdUnitId, r10) == null) goto L16;
        return true;
    L16:
        long r3 = r10.getStartTime();
        long r5 = r10.getValidTime();
        if (r3 != 0) goto L19;
        return true;
    L19:
        LogUtil.ownShow("HbTokenManager checkPayLoadInfoValid startTime:" + r3 + " validTime:" + r5);
        if ((r3 + r5) >= System.currentTimeMillis()) goto L22;
        return false;
    L22:
        return true;
    }

    private void mergeHbWaterfall(BiddingResponse r13, LoadLifecycleCallback r14) {
        if (r13 != null) goto L6;
        biddingFailedOrTokenFailed();
        String r15 = "HbTokenManager mergeHbWaterfall response is null";
    L4:
        LogUtil.ownShow(r15);
        return;
    L6:
        ArrayList<BiddingResponse.PayLoadInfo> r0 = r13.getAdsourceplacements();
        ArrayList<BiddingResponse.PayLoadInfo> r1 = r13.getC2sadsourceplacements();
        if (r0 != null) goto L9;
    L10:
        if (r1 != null) goto L12;
    L84:
        biddingFailedOrTokenFailed();
        r15 = "HbTokenManager mergeHbWaterfall response Adsourceplacements is null";
        goto L4
    L12:
        if (r1.size() <= 0) goto L84;
    L14:
        boolean r2 = false;
        Iterator<ConfigResponse.WaterfallBean> r3 = this.mResponse.getBiddingwaterfall().iterator();
    L16:
        if (r3.hasNext() == false) goto L27;
        ConfigResponse.WaterfallBean r4 = r3.next();
        Iterator<BiddingResponse.PayLoadInfo> r6 = r0.iterator();
    L19:
        if (r6.hasNext() == false) goto L16;
        BiddingResponse.PayLoadInfo r7 = r6.next();
        if (r4.getAdsource_placement_id().equals(String.valueOf(r7.getId())) == false) goto L19;
        if (r7.getIs_exclusive() != 1) goto L26;
        if (r2 == true) goto L26;
        r2 = true;
    L26:
        LogUtil.ownShow("HbTokenManager mergeHbWaterfall");
        checkAndStartCountdown(r4, r7, r14);
        goto L19
    L27:
        ArrayList<ConfigResponse.WaterfallBean> r5 = this.mResponse.getC2sbiddingwaterfall();
        if (r5 == null) goto L43;
        Iterator<ConfigResponse.WaterfallBean> r8 = r5.iterator();
    L31:
        if (r8.hasNext() == false) goto L43;
        ConfigResponse.WaterfallBean r9 = r8.next();
        Iterator<BiddingResponse.PayLoadInfo> r10 = r1.iterator();
    L34:
        if (r10.hasNext() == false) goto L31;
        BiddingResponse.PayLoadInfo r11 = r10.next();
        if (r9.getAdsource_placement_id().equals(String.valueOf(r11.getId())) == false) goto L34;
        if (checkNbrStatus(r9, r11, r14) == false) goto L34;
        r9.setPayLoadInfo(r11);
        if (r11.getIs_exclusive() != 1) goto L34;
        if (r2 == true) goto L34;
        r2 = true;
    L43:
        ArrayList r16 = new ArrayList();
        ArrayList<ConfigResponse.WaterfallBean> r12 = new ArrayList();
        r16.addAll(this.mResponse.getWaterfall());
        r16.addAll(this.mResponse.getBiddingwaterfall());
        if (this.mResponse.getC2sbiddingwaterfall() == null) goto L46;
        r16.addAll(this.mResponse.getC2sbiddingwaterfall());
    L46:
        if (r2 == false) goto L48;
        AdCacheManager.getInstance().removeEndCache(this.mAdUnitId, AdCacheManager.getInstance().getReadyAdNum(this.mAdUnitId));
    L48:
        ArrayList<BiddingResponse.BiddingWaterfall> r17 = r13.getBiddingWaterfall();
        String r18 = "105";
        if (r17 != null) goto L51;
    L79:
        e r19 = this.mListener;
        ArrayList<ConfigResponse.WaterfallBean> r110 = this.mResponse.getWaterfall();
        if (r2 == true) goto L83;
        r18 = "2";
    L83:
        r19.a(r110, r18);
        r15 = "HbTokenManager mergeHbWaterfall response biddingWaterfall is null";
        goto L4
    L51:
        if (r17.size() <= 0) goto L79;
        String r111 = r13.getBidid();
        Iterator<BiddingResponse.BiddingWaterfall> r20 = r17.iterator();
    L55:
        if (r20.hasNext() == false) goto L68;
        BiddingResponse.BiddingWaterfall r21 = r20.next();
        Iterator r22 = r16.iterator();
    L58:
        if (r22.hasNext() == false) goto L55;
        ConfigResponse.WaterfallBean r23 = (ConfigResponse.WaterfallBean) r22.next();
        boolean r24 = checkPayLoadInfoValid(r23.getPayLoadInfo());
        if (r23.getNew_sort_type() != 9) goto L64;
        if (r24 == true) goto L64;
        LogUtil.ownShow("HbTokenManager mergeHbWaterfall bidWaterfall payload is null break：" + r23.getAdsource_placement_id());
    L64:
        if (r23.getAdsource_placement_id().equals(String.valueOf(r21.getId())) == false) goto L58;
        r12.add(r23);
        if (TextUtils.isEmpty(r111) == true) goto L55;
        r23.setTPbidid(r111);
        goto L55
    L68:
        LogUtil.ownShow("HbTokenManager mergeHbWaterfall result waterfall:");
        if (LoadMode.ECPM != this.loaded_type) goto L71;
    L73:
        e r112 = this.mListener;
        if (r2 == true) goto L77;
        r18 = "2";
    L77:
        r112.a(r12, r18);
        return;
    L71:
        if (this.mResponse.getNobid() == 0) goto L73;
        LastRoundResultManager.getInstance(this.mAdUnitId).saveBidResult(r17);
        goto L73
    L9:
        if (r0.size() > 0) goto L14;
        goto L10
    }

    public static void removeUnLoadBiddingPayload(String r7, int r8, ArrayList<ConfigResponse.WaterfallBean> r9, LoadLifecycleCallback r10) {
        LogUtil.ownShow("waterfallBeans = " + r9.size() + " index = " + r8);
        if (r8 < r9.size()) goto L5;
        return;
    L5:
        LogUtil.ownShow("waterfallBeans1 = " + r9.size() + " index = " + r8);
        AdCacheManager.getInstance().checkAdCacheTimeout(r7);
    L7:
        if (r8 >= r9.size()) goto L21;
        ConfigResponse.WaterfallBean r0 = r9.get(r8);
        if (r0.getNew_sort_type() != 9) goto L20;
        r0.setTPbidid(null);
        if (AdCacheManager.getInstance().isExistCache(r7, r0) != null) goto L20;
        BiddingResponse.PayLoadInfo r2 = r0.getPayLoadInfo();
        if (r2 == null) goto L20;
        sendLosNotification("102", r0, r10);
        TPBaseAdapter r3 = r0.getC2sAdapter();
        if (r3 == null) goto L19;
        String r4 = r2.getHighPrice();
        float r5 = r2.getPrice_cny();
        if (TextUtils.isEmpty(r4) == true) goto L19;
        r3.setLossNotifications(r4, String.valueOf(r5), null);
        LogUtil.ownShow("c2sAdapter :" + r3 + ", highPrice :" + r4 + ", highPriceCny :" + r5);
    L19:
        r0.setPayLoadInfo(null);
    L20:
        r8 = r8 + 1;
        goto L7
    }

    private void removeWaterfallTPBidId() {
        ArrayList<ConfigResponse.WaterfallBean> r0 = this.mResponse.getWaterfall();
        if (r0 == null) goto L8;
        Iterator<ConfigResponse.WaterfallBean> r1 = r0.iterator();
    L6:
        if (r1.hasNext() == false) goto L10;
        r1.next().setTPbidid(null);
        goto L6
    L10:
        return;
    }

    public static void sendLosNotification(String r11, ConfigResponse.WaterfallBean r12, LoadLifecycleCallback r13) {
        if (r12 != null) goto L4;
        return;
    L4:
        BiddingResponse.PayLoadInfo r0 = r12.getPayLoadInfo();
        if (r0 == null) goto L14;
        BiddingResponse.PayLoadInfo.Ext r1 = r0.getExt();
        String r2 = "";
        if (r1 == null) goto L10;
        r2 = r1.getValue() + "";
    L10:
        if ("102".equals(r11) == false) goto L12;
        r2 = r0.getHighPrice();
    L12:
        String r6 = r0.getSecondPrice();
        String r7 = r0.getSecondAspid();
        BiddingLoadManager.getInstance().biddingNotification(r11, r2, r6, r7, r0.getHighaspid(), r0.getLurl(), new c(r13, r12, r11));
        return;
    }

    public static void sendWinOrDisplayNotification(boolean r10, TPBaseAdapter r11, LoadLifecycleCallback r12) {
        BiddingResponse.PayLoadInfo r0 = (BiddingResponse.PayLoadInfo) JSON.parseObject(r11.getPayLoadStr(), BiddingResponse.PayLoadInfo.class);
        if (r0 != null) goto L5;
        return;
    L5:
        BiddingResponse.PayLoadInfo.Ext r1 = r0.getExt();
        if (r1 != null) goto L8;
        return;
    L8:
        String r4 = r1.getValue();
        BiddingLoadManager r2 = BiddingLoadManager.getInstance();
        if (r10 == false) goto L11;
        r0.setWined(true);
    L11:
        ConfigResponse.WaterfallBean r13 = r11.getWaterfallBean();
        if (r13 != null) goto L14;
    L16:
        String r5 = null;
        String r6 = null;
        String r7 = null;
    L17:
        if (r10 == false) goto L19;
        String r3 = r0.getNurl();
    L20:
        r2.biddingNotification("0", r4, r5, r6, r7, r3, new d(r10, r12, r13));
        return;
    L19:
        r3 = r0.getImpurl();
        goto L20
    L14:
        if (r13.getPayLoadInfo() == null) goto L16;
        BiddingResponse.PayLoadInfo r8 = r13.getPayLoadInfo();
        String r9 = r8.getSecondPrice();
        String r14 = r8.getSecondAspid();
        r7 = r8.getHighaspid();
        r6 = r14;
        r5 = r9;
        goto L17
    }

    private void startBidding(BiddingRequestInfo r9, LoadLifecycleCallback r10, ConcurrentHashMap<ConfigResponse.WaterfallBean, HBManager.TrackInfo> r11) {
        long r4 = System.currentTimeMillis();
        BiddingLoadManager.getInstance().loadBiddingRequest(r9, new b(this, r10, r11, r4));
    }

    @Deprecated
    private void startLoadHbAd(ArrayList<ConfigResponse.WaterfallBean> r5, LoadLifecycleCallback r6) {
        new HbLoadManager(this.mAdUnitId, r5, this.mResponse.getCacheNum(), this.mResponse.getHbCacheNum()).loadHbAd(r6);
    }

    private synchronized void startRequestToken(ArrayList<ConfigResponse.WaterfallBean> r6, double r7, String r9, LoadLifecycleCallback r10) {
        monitor-enter(this);
        removeUnBiddingC2SNetwork();     // Catch: Throwable -> L6
        removeUnLoadBiddingPayload(this.mAdUnitId, 0, this.mResponse.getBiddingwaterfall(), r10);     // Catch: Throwable -> L6
        removeWaterfallTPBidId();     // Catch: Throwable -> L6
        long r0 = (long) (this.mResponse.getBiddingTimeout() * 1000.0f);     // Catch: Throwable -> L6
        BiddingRequestInfo r1 = BiddingRequestInfo.getBiddingInfo(this.mAdUnitId, (int) r0, r10.getRequestId(), this.is_test_mode);     // Catch: Throwable -> L6
        r1.getImp().get(0).setBidfloor(r7);     // Catch: Throwable -> L6
        r1.getImp().get(0).setBidfloorcur(r9);     // Catch: Throwable -> L6
        new HBManager(this.mAdUnitId, this.mResponse, r10, new a(this, r1, r6, r10)).startBidding(r1, this.trackMap);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    private void trackBiddingEndEvent(BiddingResponse r10, ConcurrentHashMap<ConfigResponse.WaterfallBean, HBManager.TrackInfo> r11, LoadLifecycleCallback r12, String r13) {
        Iterator<Map.Entry<ConfigResponse.WaterfallBean, HBManager.TrackInfo>> r14 = r11.entrySet().iterator();
    L4:
        if (r14.hasNext() == false) goto L32;
        Map.Entry<ConfigResponse.WaterfallBean, HBManager.TrackInfo> r0 = r14.next();
        if (r10 == null) goto L7;
        boolean r2 = false;
        ArrayList<BiddingResponse.PayLoadInfo> r3 = r10.getAdsourceplacements();
        ArrayList<BiddingResponse.PayLoadInfo> r4 = r10.getC2sadsourceplacements();
        if (r3 == null) goto L20;
        if (r3.size() <= 0) goto L20;
        Iterator<BiddingResponse.PayLoadInfo> r5 = r3.iterator();
    L14:
        if (r5.hasNext() == false) goto L18;
        BiddingResponse.PayLoadInfo r6 = r5.next();
        if (r0.getKey().getAdsource_placement_id().equals(String.valueOf(r6.getId())) == false) goto L14;
        r12.endBiddingEvent(r0.getKey(), r6, r0.getValue(), r13);
        r2 = true;
        goto L14
    L18:
        if (r2 == true) goto L4;
    L20:
        if (r4 == null) goto L31;
        if (r4.size() <= 0) goto L31;
        Iterator<BiddingResponse.PayLoadInfo> r7 = r4.iterator();
    L25:
        if (r7.hasNext() == false) goto L29;
        BiddingResponse.PayLoadInfo r8 = r7.next();
        if (r0.getKey().getAdsource_placement_id().equals(String.valueOf(r8.getId())) == false) goto L25;
        r12.endBiddingEvent(r0.getKey(), r8, r0.getValue(), r13);
        r2 = true;
        goto L25
    L29:
        if (r2 == true) goto L4;
    L31:
        r12.endBiddingEvent(r0.getKey(), null, r0.getValue(), "2");
        goto L4
    L7:
        r12.endBiddingEvent(r0.getKey(), null, r0.getValue(), r13);
        goto L4
    }

    public void removeUnBiddingC2SNetwork() {
        ArrayList<ConfigResponse.WaterfallBean> r0 = this.mResponse.getC2sbiddingwaterfall();
        if (r0 == null) goto L10;
        Iterator<ConfigResponse.WaterfallBean> r1 = r0.iterator();
    L6:
        if (r1.hasNext() == false) goto L16;
        ConfigResponse.WaterfallBean r2 = r1.next();
        r2.setTPbidid(null);
        if (AdCacheManager.getInstance().isExistCache(this.mAdUnitId, r2) != null) goto L6;
        r2.setPayLoadInfo(null);
        r2.setC2sAdapter(null);
        goto L6
    L16:
        return;
    }

    void startBidding(ConfigResponse r7, double r8, String r10, LoadLifecycleCallback r11, LoadMode r12, e r13) {
        this.mResponse = r7;
        this.mListener = r13;
        this.is_test_mode = r7.getIs_test_mode();
        this.loaded_type = r12;
        ArrayList<ConfigResponse.WaterfallBean> r14 = this.mResponse.getBiddingwaterfall();
        ArrayList<ConfigResponse.WaterfallBean> r0 = this.mResponse.getC2sbiddingwaterfall();
        if (r14 != null) goto L5;
    L6:
        if (r0 != null) goto L8;
    L41:
        r13.a(r7.getWaterfall(), "2");
        String r9 = "HbTokenManager startBidding hbBeans is null";
    L30:
        LogUtil.ownShow(r9);
        return;
    L8:
        if (r0.size() <= 0) goto L41;
    L11:
        if (LoadMode.ECPM != this.loaded_type) goto L13;
    L32:
        ArrayList<ConfigResponse.WaterfallBean> r1 = new ArrayList(r14);
        monitor-enter(this);
        startRequestToken(r1, r8, r10, r11);     // Catch: Throwable -> L38
        monitor-exit(this);     // Catch: Throwable -> L38
        return;
    L38:
        th = move-exception;
        throw th;
    L13:
        if (r7.getNobid() == 0) goto L32;
        ArrayList<AdCache> r2 = AdCacheManager.getInstance().hasBiddingAdByCachesList(this.mAdUnitId);
        if (r2 == null) goto L32;
        if (r2.size() <= 0) goto L32;
        ArrayList<ConfigResponse.WaterfallBean> r3 = new ArrayList();
        int r4 = 0;
        if (r14 != null) goto L21;
    L23:
        if (r0 != null) goto L25;
    L27:
        r3.addAll(r7.getWaterfall());
        if (r2.size() != r4) goto L32;
        r13.a(LastRoundResultManager.getInstance(this.mAdUnitId).mergeHBWaterFallResults(r3), "2");
        r9 = "HbTokenManager startBidding hbBeans is full";
        goto L30
    L25:
        if (r0.size() <= 0) goto L27;
        r4 = r4 + r0.size();
        r3.addAll(r0);
        goto L27
    L21:
        if (r14.size() <= 0) goto L23;
        r4 = r14.size();
        r3.addAll(r14);
        goto L23
    L5:
        if (r14.size() > 0) goto L11;
        goto L6
    }
}
