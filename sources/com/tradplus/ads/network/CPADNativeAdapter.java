package com.tradplus.ads.network;

import android.content.Context;
import android.util.Log;
import com.tradplus.ads.base.adapter.TPLoadAdapterListener;
import com.tradplus.ads.base.adapter.nativead.TPNativeAdapter;
import com.tradplus.ads.base.common.TPError;
import com.tradplus.crosspro.network.nativead.CPNativeAd;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class CPADNativeAdapter extends TPNativeAdapter {
    private String adSourceId;
    private String campaignId;
    private CPNativeAd cpNativeAd;
    private CPADNativeAd cpadNativeAd;
    private boolean mNeedDownloadImg;
    private int mVideoMute;
    private String name;
    private long timeoutValue;

    public CPADNativeAdapter() {
        this.timeoutValue = 10800000;
        this.mVideoMute = 1;
    }

    static /* synthetic */ CPADNativeAd access$000(CPADNativeAdapter r0) {
        return r0.cpadNativeAd;
    }

    static /* synthetic */ CPADNativeAd access$002(CPADNativeAdapter r0, CPADNativeAd r1) {
        r0.cpadNativeAd = r1;
        return r1;
    }

    static /* synthetic */ CPNativeAd access$100(CPADNativeAdapter r0) {
        return r0.cpNativeAd;
    }

    static /* synthetic */ boolean access$200(CPADNativeAdapter r0) {
        return r0.mNeedDownloadImg;
    }

    @Override // com.tradplus.ads.base.adapter.TPBaseAdapter
    public void clean() {
        CPNativeAd r0 = this.cpNativeAd;
        if (r0 == null) goto L6;
        r0.setCpNativeAdListener(null);
        this.cpNativeAd = null;
        return;
    }

    @Override // com.tradplus.ads.base.adapter.TPBaseAdapter
    public String getNetworkName() {
        return this.name;
    }

    @Override // com.tradplus.ads.base.adapter.TPBaseAdapter
    public String getNetworkVersion() {
        return null;
    }

    @Override // com.tradplus.ads.base.adapter.TPBaseAdapter
    public void loadCustomAd(final Context r3, Map<String, Object> r4, Map<String, String> r5) {
        TPLoadAdapterListener r0 = this.mLoadAdapterListener;
        if (r0 == null) goto L6;
        r0.loadAdapterLoadFailed(new TPError("Unable to support Native."));
        return;
    L6:
        if (r5 != null) goto L8;
    L12:
        TPLoadAdapterListener r6 = this.mLoadAdapterListener;
        if (r6 == null) goto L16;
        r6.loadAdapterLoadFailed(new TPError("Native Network or Custom Event adapter was configured incorrectly."));
        return;
    L16:
        if (r4 != null) goto L18;
    L25:
        CPNativeAd r7 = new CPNativeAd(r3, this.campaignId, getAdUnitId(), this.adSourceId);
        this.cpNativeAd = r7;
        r7.setCpNativeAdListener(new AnonymousClass1(this, r3));
        CPNativeAd r8 = this.cpNativeAd;
        boolean r9 = true;
        if (this.mVideoMute == 1) goto L29;
        r9 = false;
    L29:
        r8.setVideoMute(r9);
        this.cpNativeAd.load();
        return;
    L18:
        if (r4.size() <= 0) goto L25;
        if (r4.containsKey("need_down_load_img") == false) goto L23;
        this.mNeedDownloadImg = "true".equals((String) r4.get("need_down_load_img"));
    L23:
        if (r4.containsKey("video_mute") == false) goto L25;
        this.mVideoMute = ((Integer) r4.get("video_mute")).intValue();
        Log.i("CrossProNative", "VideoMute: " + this.mVideoMute);
        goto L25
    L8:
        if (r5.size() <= 0) goto L12;
        this.campaignId = r5.get("placementId");
        this.name = r5.get("name");
        if (r5.containsKey("adsource_placement_id") == false) goto L16;
        this.adSourceId = r5.get("adsource_placement_id");
        goto L16
    }
}
