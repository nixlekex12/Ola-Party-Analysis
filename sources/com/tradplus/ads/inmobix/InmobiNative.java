package com.tradplus.ads.inmobix;

import android.content.Context;
import android.text.TextUtils;
import com.inmobi.ads.InMobiNative;
import com.inmobi.ads.listeners.NativeAdEventListener;
import com.inmobi.sdk.InMobiSdk;
import com.tradplus.ads.base.adapter.TPBaseAdapter;
import com.tradplus.ads.base.adapter.TPLoadAdapterListener;
import com.tradplus.ads.base.adapter.nativead.TPNativeAdapter;
import com.tradplus.ads.base.common.TPError;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class InmobiNative extends TPNativeAdapter {
    private InMobiNative inmobiNative;
    private Context mContext;
    private InmobiNativeAd mInmobiNativeAd;
    private String mName;
    private boolean mNeedDownloadImg;
    private String mPlacementId;
    private NativeAdEventListener nativeAdEventListener;
    private String payload;

    public InmobiNative() {
        this.nativeAdEventListener = new AnonymousClass2(this);
    }

    static /* synthetic */ InMobiNative access$000(InmobiNative r0) {
        return r0.inmobiNative;
    }

    static /* synthetic */ void access$100(InmobiNative r0) {
        r0.requestInmobiBiddingNative();
    }

    static /* synthetic */ void access$200(InmobiNative r0, Context r1) {
        r0.requestInmobiNative(r1);
    }

    static /* synthetic */ InmobiNativeAd access$300(InmobiNative r0) {
        return r0.mInmobiNativeAd;
    }

    static /* synthetic */ InmobiNativeAd access$302(InmobiNative r0, InmobiNativeAd r1) {
        r0.mInmobiNativeAd = r1;
        return r1;
    }

    static /* synthetic */ Context access$400(InmobiNative r0) {
        return r0.mContext;
    }

    static /* synthetic */ boolean access$500(InmobiNative r0) {
        return r0.mNeedDownloadImg;
    }

    private void requestInmobiBiddingNative() {
        this.inmobiNative.setListener(this.nativeAdEventListener);
        Map<String, String> r0 = InmobiInitManager.getInstance().getParameters();
        if (r0 == null) goto L5;
        this.inmobiNative.setExtras(r0);
    L5:
        this.inmobiNative.load();
    }

    private void requestInmobiNative(Context r5) {
        long r0 = Long.parseLong(this.mPlacementId);     // Catch: Throwable -> L4
    L9:
        this.inmobiNative = new InMobiNative(r5, r0, this.nativeAdEventListener);
        Map<String, String> r6 = InmobiInitManager.getInstance().getParameters();
        if (r6 == null) goto L13;
        this.inmobiNative.setExtras(r6);
    L13:
        if (TextUtils.isEmpty(this.payload) == false) goto L15;
        this.inmobiNative.load();
        return;
    L15:
        this.inmobiNative.load(this.payload.getBytes());
        return;
    L4:
        TPLoadAdapterListener r1 = this.mLoadAdapterListener;
        if (r1 == null) goto L8;
        r1.loadAdapterLoadFailed(new TPError("Unspecified error."));
        return;
    L8:
        r0 = 0;
        goto L9
    }

    @Override // com.tradplus.ads.base.adapter.TPBaseAdapter
    public void clean() {
    }

    @Override // com.tradplus.ads.base.adapter.TPBaseAdapter
    public void getBiddingToken(Context r3, Map<String, String> r4, Map<String, Object> r5, final TPBaseAdapter.OnS2STokenListener r6) {
        InmobiInitManager.getInstance().setInitState("2");
        InmobiInitManager.getInstance().initSDK(r3, r5, r4, new AnonymousClass5(this, r6));
    }

    @Override // com.tradplus.ads.base.adapter.TPBaseAdapter
    public void getC2SBidding(final Context r9, final Map<String, Object> r10, final Map<String, String> r11, final TPBaseAdapter.OnC2STokenListener r12) {
        InmobiInitManager.getInstance().initSDK(r9, r10, r11, new AnonymousClass3(this, r9, r10, r11, r12));
    }

    @Override // com.tradplus.ads.base.adapter.TPBaseAdapter
    public String getNetworkName() {
        if (TextUtils.isEmpty(this.mName) == false) goto L6;
        return "InMobi";
    L6:
        return this.mName;
    }

    @Override // com.tradplus.ads.base.adapter.TPBaseAdapter
    public String getNetworkVersion() {
        return InMobiSdk.getVersion();
    }

    @Override // com.tradplus.ads.base.adapter.TPBaseAdapter
    public void loadCustomAd(final Context r3, Map<String, Object> r4, Map<String, String> r5) {
        if (this.mLoadAdapterListener != null) goto L5;
        return;
    L5:
        if (r5 != null) goto L7;
    L21:
        this.mLoadAdapterListener.loadAdapterLoadFailed(new TPError("Native Network or Custom Event adapter was configured incorrectly."));
        return;
    L7:
        if (r5.size() <= 0) goto L21;
        this.mPlacementId = r5.get("placementId");
        this.payload = r5.get("Bidding-Payload");
        if (r5.containsKey("name") == false) goto L11;
        this.mName = r5.get("name");
    L11:
        if (r4 != null) goto L13;
    L19:
        this.mContext = r3;
        InmobiInitManager.getInstance().initSDK(r3, r4, r5, new AnonymousClass1(this, r3));
        return;
    L13:
        if (r4.size() <= 0) goto L19;
        if (r4.containsKey("need_down_load_img") == false) goto L19;
        if (((String) r4.get("need_down_load_img")).equals("true") == false) goto L19;
        this.mNeedDownloadImg = true;
        goto L19
    }

    public void requestBid(Context r3, Map<String, Object> r4, Map<String, String> r5, final TPBaseAdapter.OnC2STokenListener r6) {
        if (r5 != null) goto L4;
    L15:
        long r7 = Long.parseLong(this.mPlacementId);     // Catch: Throwable -> L12
        this.inmobiNative = new InMobiNative(r3, r7, new AnonymousClass4(this, r6));
        Map<String, String> r8 = InmobiInitManager.getInstance().getParameters();
        if (r8 == null) goto L10;
        this.inmobiNative.setExtras(r8);
    L10:
        this.inmobiNative.load();
        return;
    L12:
        th = move-exception;
        r6.onC2SBiddingFailed("", th.getMessage());
        return;
    L4:
        if (r5.size() <= 0) goto L15;
        this.mPlacementId = r5.get("placementId");
        goto L15
    }
}
