package com.tradplus.ads.fpangolin;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.bytedance.sdk.openadsdk.api.init.PAGSdk;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeRequest;
import com.tradplus.ads.base.adapter.TPBaseAdapter;
import com.tradplus.ads.base.adapter.nativead.TPNativeAdapter;
import com.tradplus.ads.base.common.TPError;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class TouTiaoRenderNativeVideo extends TPNativeAdapter {
    private String mName;
    private ToutiaoNativeAd mNativeAd;
    private boolean mNeedDownloadImg;
    private PAGNativeAd mPagNativeAd;
    private String mPlacementId;

    public TouTiaoRenderNativeVideo() {
    }

    static /* synthetic */ void access$000(TouTiaoRenderNativeVideo r0, String r1) {
        r0.requestNative(r1);
    }

    static /* synthetic */ PAGNativeAd access$100(TouTiaoRenderNativeVideo r0) {
        return r0.mPagNativeAd;
    }

    static /* synthetic */ PAGNativeAd access$102(TouTiaoRenderNativeVideo r0, PAGNativeAd r1) {
        r0.mPagNativeAd = r1;
        return r1;
    }

    static /* synthetic */ ToutiaoNativeAd access$200(TouTiaoRenderNativeVideo r0) {
        return r0.mNativeAd;
    }

    static /* synthetic */ ToutiaoNativeAd access$202(TouTiaoRenderNativeVideo r0, ToutiaoNativeAd r1) {
        r0.mNativeAd = r1;
        return r1;
    }

    static /* synthetic */ boolean access$300(TouTiaoRenderNativeVideo r0) {
        return r0.mNeedDownloadImg;
    }

    private void requestNative(String r3) {
        PAGNativeRequest r0 = new PAGNativeRequest();
        if (TextUtils.isEmpty(r3) == true) goto L5;
        r0.setAdString(r3);
    L5:
        PAGNativeAd.loadAd(this.mPlacementId, r0, new AnonymousClass2(this));
    }

    @Override // com.tradplus.ads.base.adapter.TPBaseAdapter
    public void clean() {
        Log.i("PangleNative", "clean: ");
        if (this.mPagNativeAd == null) goto L6;
        this.mPagNativeAd = null;
        return;
    }

    @Override // com.tradplus.ads.base.adapter.TPBaseAdapter
    public void getBiddingToken(Context r3, Map<String, String> r4, Map<String, Object> r5, final TPBaseAdapter.OnS2STokenListener r6) {
        PangleInitManager.getInstance().setInitState("2");
        PangleInitManager.getInstance().initSDK(r3, r5, r4, new AnonymousClass3(this, r6));
    }

    @Override // com.tradplus.ads.base.adapter.TPBaseAdapter
    public String getNetworkName() {
        if (TextUtils.isEmpty(this.mName) == false) goto L6;
        return "Pangle";
    L6:
        return this.mName;
    }

    @Override // com.tradplus.ads.base.adapter.TPBaseAdapter
    public String getNetworkVersion() {
        return PAGSdk.getSDKVersion();
    }

    @Override // com.tradplus.ads.base.adapter.TPBaseAdapter
    public void loadCustomAd(Context r4, Map<String, Object> r5, Map<String, String> r6) {
        if (this.mLoadAdapterListener != null) goto L5;
        return;
    L5:
        if (r6 != null) goto L7;
    L21:
        this.mLoadAdapterListener.loadAdapterLoadFailed(new TPError("Native Network or Custom Event adapter was configured incorrectly."));
        return;
    L7:
        if (r6.size() <= 0) goto L21;
        this.mPlacementId = r6.get("placementId");
        final String r0 = r6.get("Bidding-Payload");
        if (r6.containsKey("name") == false) goto L11;
        this.mName = r6.get("name");
    L11:
        if (r5 != null) goto L13;
    L19:
        PangleInitManager.getInstance().initSDK(r4, r5, r6, new AnonymousClass1(this, r0));
        return;
    L13:
        if (r5.size() <= 0) goto L19;
        if (r5.containsKey("need_down_load_img") == false) goto L19;
        if (((String) r5.get("need_down_load_img")).equals("true") == false) goto L19;
        this.mNeedDownloadImg = true;
        goto L19
    }
}
