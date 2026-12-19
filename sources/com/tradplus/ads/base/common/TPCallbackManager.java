package com.tradplus.ads.base.common;

import com.tradplus.ads.base.GlobalTradPlus;
import com.tradplus.ads.base.adapter.TPBaseAdapter;
import com.tradplus.ads.base.bean.TPAdInfo;
import com.tradplus.ads.base.bean.TPImpCallbackInfo;
import com.tradplus.ads.base.bean.TPRewardCallbackInfo;
import com.tradplus.ads.base.config.ConfigLoadManager;
import com.tradplus.ads.base.network.BaseHttpRequest;
import com.tradplus.ads.base.network.TPRequestManager;
import com.tradplus.ads.base.network.TPUrlGenerator;
import com.tradplus.ads.base.network.response.ConfigResponse;
import com.tradplus.ads.common.serialization.JSON;
import com.tradplus.ads.common.serialization.parser.Feature;
import com.tradplus.ads.common.util.LogUtil;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class TPCallbackManager implements BaseHttpRequest.OnHttpLoaderListener {
    private static OnCallbackPrintListener onCallbackPrintListener;
    private TPBaseAdapter baseAdapter;
    private int callbackType;
    private int restartCount;
    private TPAdInfo tpAdInfo;
    private String unitId;
    private String url;
    private ConfigResponse.WaterfallBean waterfallBean;

    public TPCallbackManager(String r1, int r2, TPBaseAdapter r3, TPAdInfo r4) {
        this.tpAdInfo = r4;
        this.callbackType = r2;
        this.unitId = r1;
        this.waterfallBean = r3.getWaterfallBean();
        this.url = getCallbackUrl(r1, r3);
        this.baseAdapter = r3;
    }

    public static void setOnCallbackPrintListener(OnCallbackPrintListener r0) {
        onCallbackPrintListener = r0;
    }

    public Map<String, String> getCallbackParams() {
        int r0 = this.callbackType;
        if (r0 != 0) goto L7;
        Object r1 = JSON.parseObject(JSON.toJSONString(new TPRewardCallbackInfo(this.unitId, this.baseAdapter, this.tpAdInfo)), new AnonymousClass1(this), new Feature[0]);
    L11:
        return (Map) r1;
    L7:
        if (r0 != 1) goto L9;
        r1 = JSON.parseObject(JSON.toJSONString(new TPImpCallbackInfo(this.unitId, this.baseAdapter, this.tpAdInfo)), new AnonymousClass2(this), new Feature[0]);
        goto L11
    L9:
        return null;
    }

    public String getCallbackUrl(String r2, TPBaseAdapter r3) {
        int r4 = this.callbackType;
        if (r4 != 0) goto L6;
        String r5 = TPURLManager.getInstance().getRewardCallbackHost();
    L9:
        LogUtil.ownShow("callback url = " + r5);
        return r5;
    L6:
        if (r4 != 1) goto L8;
        r5 = TPURLManager.getInstance().getImpCallbackHost();
        goto L9
    L8:
        r5 = "";
        goto L9
    }

    @Override // com.tradplus.ads.base.network.BaseHttpRequest.OnHttpLoaderListener
    public void loadCanceled() {
    }

    @Override // com.tradplus.ads.base.network.BaseHttpRequest.OnHttpLoaderListener
    public void loadError(int r1, String r2) {
        int r3 = this.restartCount + 1;
        this.restartCount = r3;
        if (r3 > 2) goto L6;
        startCallbackRequest();
        return;
    }

    @Override // com.tradplus.ads.base.network.BaseHttpRequest.OnHttpLoaderListener
    public void loadSuccess(Object r1) {
    }

    public void startCallbackRequest() {
        ConfigResponse r0 = ConfigLoadManager.getInstance().getLocalConfigResponse(this.unitId);
        if (r0 != null) goto L5;
        return;
    L5:
        int r1 = this.callbackType;
        if (r1 != 0) goto L11;
        if (r0.getIs_server_callback() != 0) goto L23;
        return;
    L23:
        TPUrlGenerator r2 = new TPUrlGenerator(GlobalTradPlus.getInstance().getContext());
        r2.generateCallback(getCallbackParams());
        TPRequestManager.getInstance().requestCallback(this.url, r2, this);
        return;
    L11:
        if (r1 != 1) goto L23;
        OnCallbackPrintListener r3 = onCallbackPrintListener;
        if (r3 == null) goto L21;
        TPBaseAdapter r4 = this.baseAdapter;
        if (r4 == null) goto L21;
        r3.onPrint(r4, this.tpAdInfo);     // Catch: Throwable -> L18
    L18:
        th = move-exception;
        th.printStackTrace();
    L21:
        if (r0.getIs_server_imp_callback() != 0) goto L23;
    }
}
