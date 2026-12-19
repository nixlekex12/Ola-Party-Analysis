package com.tradplus.ads.base.network.util;

import android.content.Context;
import com.tradplus.ads.base.TradPlus;
import com.tradplus.ads.base.common.TPDataManager;
import com.tradplus.ads.base.common.TPTaskManager;
import com.tradplus.ads.base.config.TradPlusConfigUtils;
import com.tradplus.ads.base.config.UserValueGroupManager;
import com.tradplus.ads.base.event.TPPushCenter;
import com.tradplus.ads.base.network.OnConfigListener;
import com.tradplus.ads.base.network.TPRequestManager;
import com.tradplus.ads.base.network.response.ConfigResponse;
import com.tradplus.ads.common.util.LogUtil;
import com.tradplus.ads.pushcenter.event.request.SimplifyUvaEvent;
import com.tradplus.ads.pushcenter.reqeust.AdconfRequest;
import com.tradplus.ads.pushcenter.utils.PushMessageUtils;
import com.tradplus.ads.pushcenter.utils.RequestUtils;
import com.tradplus.ads.pushcenter.utils.SendMessageUtil;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public class TradPlusConfigLoadUtils {
    private AdconfRequest adconfRequest;
    private SimplifyUvaEvent adconfSimplifyLoadRequest;
    private SimplifyUvaEvent adconfSimplifyStillLoadRequest;
    private AdconfRequest adconfStillLoadRequest;
    private Context context;
    private OnConfigListener onConfigListener;
    private long respTime;
    private String respUid;
    private long startTime;
    private String unitId;

    public TradPlusConfigLoadUtils(Context r1, String r2, String r3, long r4) {
        this.unitId = r2;
        this.context = r1;
        this.respUid = r3;
        this.respTime = r4;
        this.startTime = System.currentTimeMillis();
    }

    static /* synthetic */ String access$000(TradPlusConfigLoadUtils r0) {
        return r0.unitId;
    }

    static /* synthetic */ AdconfRequest access$100(TradPlusConfigLoadUtils r0) {
        return r0.adconfRequest;
    }

    static /* synthetic */ long access$200(TradPlusConfigLoadUtils r2) {
        return r2.startTime;
    }

    static /* synthetic */ SimplifyUvaEvent access$300(TradPlusConfigLoadUtils r0) {
        return r0.adconfSimplifyLoadRequest;
    }

    static /* synthetic */ Context access$400(TradPlusConfigLoadUtils r0) {
        return r0.context;
    }

    static /* synthetic */ OnConfigListener access$500(TradPlusConfigLoadUtils r0) {
        return r0.onConfigListener;
    }

    static /* synthetic */ AdconfRequest access$600(TradPlusConfigLoadUtils r0) {
        return r0.adconfStillLoadRequest;
    }

    static /* synthetic */ SimplifyUvaEvent access$700(TradPlusConfigLoadUtils r0) {
        return r0.adconfSimplifyStillLoadRequest;
    }

    private void initData(boolean r5) {
        float r0 = UserValueGroupManager.getInstance(this.unitId).getUvaEcpm();
        SendMessageUtil.getInstance().sendLoadAdconfStart(this.context, this.unitId, r5, r0);
        Context r1 = this.context;
        PushMessageUtils.PushStatus r2 = PushMessageUtils.PushStatus.EV_PRE_LOAD_ADCONF;
        this.adconfRequest = new AdconfRequest(r1, r2.getValue());
        this.adconfSimplifyLoadRequest = new SimplifyUvaEvent(r2.getValue());
        TradPlus.invoker().checkTestMode(false);
    }

    public static boolean isConfigExpires(long r2, long r4) {
        if ((System.currentTimeMillis() - r2) < (r4 * 1000)) goto L5;
        return true;
    L5:
        return false;
    }

    public void load(final boolean r3) {
        initData(r3);
        TPTaskManager.getInstance().runDyCorePool(new AnonymousClass1(this, r3));
    }

    public void loadConfig(final boolean r11) {
        ConfigResponse r0 = TradPlusConfigUtils.getInstance().getConfigByUnitId(UserValueGroupManager.getInstance(this.unitId).matchConfigByEcpmUid());
        final float r1 = UserValueGroupManager.getInstance(this.unitId).getUvaEcpm();
        if (r0 != null) goto L5;
    L10:
        LogUtil.ownShow("config request unitid = " + this.unitId, "TradPlus");
        TPRequestManager.getInstance().requestConf(this.context, this.unitId, this.respTime, this.respUid, new AnonymousClass2(this, r1, r11));
        return;
    L5:
        if (r0.getIs_nothing() == 1) goto L10;
        LogUtil.ownShow("config local unitid = " + this.unitId, "TradPlus");
        TPDataManager.getInstance().putSegmentIds(this.unitId, r0.getBucket_id(), r0.getSegment_id());
        this.adconfRequest.setLuid(this.unitId);
        this.adconfRequest.setRt(RequestUtils.getInstance().countRuntime(this.adconfRequest.getCreateTime()) + "");
        this.adconfRequest.setEc("1");
        this.adconfRequest.setCf("2");
        this.adconfRequest.setUva_ecpm(r1);
        this.adconfSimplifyLoadRequest.setLuid(this.unitId);
        this.adconfSimplifyLoadRequest.setLt(RequestUtils.getInstance().countRuntime(this.adconfRequest.getCreateTime()) + "");
        this.adconfSimplifyLoadRequest.setEc("1");
        this.adconfSimplifyLoadRequest.setUva_ecpm(r1);
        TPPushCenter.getInstance().saveEvent(this.adconfRequest);
        TPPushCenter.getInstance().saveEvent(this.adconfSimplifyLoadRequest);
        OnConfigListener r12 = this.onConfigListener;
        if (r12 == null) goto L12;
        r12.onSuccess(r0);
        return;
    }

    public void removeNothingWaterfall(ConfigResponse r3) {
        if (r3 != null) goto L16;
        return;
    L16:
        ArrayList<ConfigResponse.WaterfallBean> r4 = r3.getWaterfall();     // Catch: Exception -> L15
        if (r4 != null) goto L7;
        return;
    L7:
        Iterator<ConfigResponse.WaterfallBean> r5 = r4.iterator();     // Catch: Exception -> L15
    L9:
        if (r5.hasNext() == false) goto L23;
        if ("nothing".equals(r5.next().getName()) == false) goto L9;
        r5.remove();     // Catch: Exception -> L15
    L23:
        return;
    }

    public void setOnConfigListener(OnConfigListener r1) {
        this.onConfigListener = r1;
    }

    public void stillLoadConfig() {
        final float r0 = UserValueGroupManager.getInstance(this.unitId).getUvaEcpm();
        SendMessageUtil.getInstance().sendLoadAdconfStart(this.context, this.unitId, true, r0);
        Context r2 = this.context;
        PushMessageUtils.PushStatus r3 = PushMessageUtils.PushStatus.EV_PRE_LOAD_ADCONF;
        this.adconfStillLoadRequest = new AdconfRequest(r2, r3.getValue());
        this.adconfSimplifyStillLoadRequest = new SimplifyUvaEvent(r3.getValue());
        TPRequestManager.getInstance().requestConf(this.context, this.unitId, this.respTime, this.respUid, new AnonymousClass3(this, r0));
    }
}
