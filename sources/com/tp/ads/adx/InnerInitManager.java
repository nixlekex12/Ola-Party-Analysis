package com.tp.ads.adx;

import android.content.Context;
import com.tp.adx.open.InnerSdk;
import com.tradplus.ads.base.GlobalTradPlus;
import com.tradplus.ads.base.TradPlus;
import com.tradplus.ads.base.adapter.TPInitMediation;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class InnerInitManager extends TPInitMediation {
    private static InnerInitManager sInstance;
    private String mName;

    public InnerInitManager() {
        this.mName = "";
    }

    public static synchronized InnerInitManager getInstance() {
        monitor-enter(InnerInitManager.class);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (sInstance != null) goto L7;
        sInstance = new InnerInitManager();     // Catch: Throwable -> L10
    L7:
        InnerInitManager r1 = sInstance;     // Catch: Throwable -> L10
        monitor-exit(InnerInitManager.class);
        return r1;
    }

    @Override // com.tradplus.ads.base.adapter.TPInitMediation
    public String getNetworkVersionCode() {
        return "40.12.3.0.1";
    }

    @Override // com.tradplus.ads.base.adapter.TPInitMediation
    public String getNetworkVersionName() {
        return this.mName;
    }

    @Override // com.tradplus.ads.base.adapter.TPInitMediation
    public void initSDK(Context r5, Map<String, Object> r6, Map<String, String> r7, TPInitMediation.InitCallback r8) {
        String r0 = r7.get("placementId");
        String r1 = r7.get("ADX-Payload");
        if (r7.size() <= 0) goto L8;
        if (r7.containsKey("name") == false) goto L8;
        this.mName = r7.get("name");
    L8:
        if (TPInitMediation.isInited("tpx") == false) goto L12;
        r8.onSuccess();
        return;
    L12:
        if (hasInit("tpx", r8) == false) goto L14;
        return;
    L14:
        suportGDPR(r5, r6);
        InnerSdk.setOtherSDKUUId(r5, TradPlus.getDId());
        InnerSdk.setOtherSDKVersion(r5, GlobalTradPlus.getInstance().getSdkVersion());
        InnerSdk.setInnerEventPushListener(new AnonymousClass1(this));
        InnerSdk.initSdk(r5, r0, r1, new AnonymousClass2(this));
    }

    @Override // com.tradplus.ads.base.adapter.TPInitMediation
    public void suportGDPR(Context r1, Map<String, Object> r2) {
        InnerSdk.setOpenPersonalizedAd(r1, GlobalTradPlus.getInstance().isOpenPersonalizedAd());
        if (TradPlus.getGDPRDataCollection(r1) != 0) goto L5;
        boolean r3 = true;
    L6:
        InnerSdk.setGDPRDataCollection(r1, r3);
        InnerSdk.setGDPRChild(r1, TradPlus.getGDPRChild(r1));
        return;
    L5:
        r3 = false;
        goto L6
    }
}
