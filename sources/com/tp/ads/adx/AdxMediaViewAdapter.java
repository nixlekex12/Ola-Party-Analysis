package com.tp.ads.adx;

import android.content.Context;
import android.text.TextUtils;
import com.tp.ads.a;
import com.tp.adx.open.TPAdOptions;
import com.tp.adx.open.TPInnerMediaVideo;
import com.tradplus.ads.base.adapter.mediavideo.TPMediaVideoAdapter;
import com.tradplus.ads.base.common.TPError;
import com.tradplus.ads.base.common.TPVideoAdPlayer;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class AdxMediaViewAdapter extends TPMediaVideoAdapter {
    private a innerVideoAdPlayer;
    private TPInnerMediaVideo tpInnerMediaVideo;
    private TPVideoAdPlayer tpVideoAdPlayer;
    private TPVideoAdPlayer.TPVideoAdPlayerCallback tpVideoAdPlayerCallback;

    public AdxMediaViewAdapter() {
    }

    public static /* synthetic */ void access$000(AdxMediaViewAdapter r0, Map r1, Map r2) {
        r0.requestAd(r1, r2);
    }

    public static /* synthetic */ TPInnerMediaVideo access$100(AdxMediaViewAdapter r0) {
        return r0.tpInnerMediaVideo;
    }

    public static /* synthetic */ TPVideoAdPlayer.TPVideoAdPlayerCallback access$200(AdxMediaViewAdapter r0) {
        return r0.tpVideoAdPlayerCallback;
    }

    public static /* synthetic */ TPVideoAdPlayer access$300(AdxMediaViewAdapter r0) {
        return r0.tpVideoAdPlayer;
    }

    private void initVideoPlayerCallback() {
        this.innerVideoAdPlayer = new AnonymousClass3(this);
        this.tpVideoAdPlayerCallback = new AnonymousClass4(this);
    }

    private void requestAd(Map<String, String> r9, Map<String, Object> r10) {
        String r0 = r9.get("placementId");
        String r1 = r9.get("ADX-Payload");
        String r2 = r9.get("video_mute");
        String r11 = r9.get("ADX-Payload_Start_time");
        this.tpVideoAdPlayer = (TPVideoAdPlayer) this.mVideoObject;
        boolean r4 = true;
        if (TextUtils.isEmpty(r2) == false) goto L6;
    L7:
        boolean r3 = true;
    L9:
        long r5 = 0;
        if (r11 != null) goto L27;
    L15:
        String r12 = "";
        if (r10 != null) goto L18;
    L25:
        TPInnerMediaVideo r13 = new TPInnerMediaVideo(r0, r1);
        this.tpInnerMediaVideo = r13;
        r13.setAdOptions(new TPAdOptions.Builder().setPayloadStartTime(r5).setMute(r3).build());
        initVideoPlayerCallback();
        this.tpInnerMediaVideo.setPreload(r4);
        this.tpInnerMediaVideo.setInnerVideoAdPlayer(this.innerVideoAdPlayer);
        this.tpInnerMediaVideo.setAdContainerView(this.mAdContainerView);
        this.tpInnerMediaVideo.setDetailLayoutId(r12);
        this.tpInnerMediaVideo.setAdListener(new AnonymousClass2(this));
        this.tpInnerMediaVideo.loadAd();
        return;
    L18:
        if (r10.size() <= 0) goto L25;
        if (r10.containsKey("tp_inner_mediaview_layout_id") == false) goto L23;
        r12 = (String) r10.get("tp_inner_mediaview_layout_id");
    L23:
        if (r10.containsKey("tp_inner_mediaview_preload") == false) goto L25;
        r4 = ((Boolean) r10.get("tp_inner_mediaview_preload")).booleanValue();
        goto L25
    L27:
        r5 = Long.parseLong(r11);     // Catch: Exception -> L14
        goto L15
    L6:
        if (TextUtils.equals("1", r2) == true) goto L7;
        r3 = false;
        goto L9
    }

    @Override // com.tradplus.ads.base.adapter.TPBaseAdapter
    public String getNetworkName() {
        return InnerInitManager.getInstance().getNetworkVersionName();
    }

    @Override // com.tradplus.ads.base.adapter.TPBaseAdapter
    public String getNetworkVersion() {
        return InnerInitManager.getInstance().getNetworkVersionCode();
    }

    @Override // com.tradplus.ads.base.adapter.TPBaseAdapter
    public boolean isReady() {
        if (this.tpInnerMediaVideo != null) goto L5;
        return false;
    L5:
        if (isAdsTimeOut() == false) goto L7;
        return false;
    L7:
        if (this.tpInnerMediaVideo.isReady() == false) goto L12;
        return true;
    L12:
        return false;
    }

    @Override // com.tradplus.ads.base.adapter.TPBaseAdapter
    public void loadCustomAd(Context r3, final Map<String, Object> r4, final Map<String, String> r5) {
        Object r0 = this.mVideoObject;
        if (r0 != null) goto L9;
        if ((r0 instanceof TPVideoAdPlayer) == true) goto L9;
        this.mLoadAdapterListener.loadAdapterLoadFailed(new TPError("Video object is null"));
        return;
    L9:
        if ((r0 instanceof TPVideoAdPlayer) == true) goto L12;
        this.mLoadAdapterListener.loadAdapterLoadFailed(new TPError("Video object is not TPVideoAdPlayer"));
        return;
    L12:
        InnerInitManager.getInstance().initSDK(r3, r4, r5, new AnonymousClass1(this, r5, r4));
    }
}
