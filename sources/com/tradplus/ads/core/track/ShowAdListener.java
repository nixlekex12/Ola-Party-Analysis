package com.tradplus.ads.core.track;

import com.tradplus.ads.base.adapter.TPBaseAdapter;
import com.tradplus.ads.base.adapter.TPShowAdapterListener;
import com.tradplus.ads.base.common.TPError;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class ShowAdListener implements TPShowAdapterListener {
    private boolean isCallbackAgainShow;
    private boolean isCallbackShow;
    private String mAdSceneId;
    private TPBaseAdapter mAdapter;
    private LoadLifecycleCallback mCallback;

    public ShowAdListener(LoadLifecycleCallback r1, TPBaseAdapter r2, String r3) {
        this.mCallback = r1;
        this.mAdSceneId = r3;
        this.mAdapter = r2;
    }

    @Override // com.tradplus.ads.base.adapter.TPShowAdapterListener
    public void onAdAgainShown() {
        if (this.isCallbackAgainShow == false) goto L5;
        return;
    L5:
        this.isCallbackAgainShow = true;
        LoadLifecycleCallback r1 = this.mCallback;
        if (r1 == null) goto L9;
        r1.adImpression(this.mAdapter, this.mAdSceneId, true);
        return;
    }

    @Override // com.tradplus.ads.base.adapter.TPShowAdapterListener
    public void onAdAgainVideoClicked() {
        LoadLifecycleCallback r0 = this.mCallback;
        if (r0 == null) goto L6;
        r0.adClicked(this.mAdapter, this.mAdSceneId, true);
        return;
    }

    @Override // com.tradplus.ads.base.adapter.TPShowAdapterListener
    public void onAdAgainVideoEnd() {
        LoadLifecycleCallback r0 = this.mCallback;
        if (r0 == null) goto L6;
        r0.onAdVideoEnd(this.mAdapter, this.mAdSceneId, true);
        return;
    }

    @Override // com.tradplus.ads.base.adapter.TPShowAdapterListener
    public void onAdAgainVideoStart() {
        LoadLifecycleCallback r0 = this.mCallback;
        if (r0 == null) goto L6;
        r0.onAdVideoStart(this.mAdapter, this.mAdSceneId, true);
        return;
    }

    @Override // com.tradplus.ads.base.adapter.TPShowAdapterListener
    public void onAdClicked() {
        LoadLifecycleCallback r0 = this.mCallback;
        if (r0 == null) goto L6;
        r0.adClicked(this.mAdapter, this.mAdSceneId, false);
        return;
    }

    @Override // com.tradplus.ads.base.adapter.TPShowAdapterListener
    public void onAdClosed() {
        LoadLifecycleCallback r0 = this.mCallback;
        if (r0 == null) goto L10;
        r0.videoEnd(this.mAdapter, this.mAdSceneId);
    L10:
        this.mAdapter.clean();     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        th.printStackTrace();
    }

    @Override // com.tradplus.ads.base.adapter.TPShowAdapterListener
    public void onAdDislikeButtonClick() {
        LoadLifecycleCallback r0 = this.mCallback;
        if (r0 == null) goto L6;
        r0.dislikeClicked();
        return;
    }

    @Override // com.tradplus.ads.base.adapter.TPShowAdapterListener
    public void onAdImpPaid(Map<String, Object> r5) {
        LoadLifecycleCallback r0 = this.mCallback;
        if (r0 == null) goto L6;
        r0.adImpressionEcpm(this.mAdapter, this.mAdSceneId, false, r5);
        return;
    }

    @Override // com.tradplus.ads.base.adapter.TPShowAdapterListener
    public void onAdPause() {
        LoadLifecycleCallback r0 = this.mCallback;
        if (r0 == null) goto L6;
        r0.onAdPause(this.mAdapter);
        return;
    }

    @Override // com.tradplus.ads.base.adapter.TPShowAdapterListener
    public void onAdProgress(float r3, double r4) {
        LoadLifecycleCallback r0 = this.mCallback;
        if (r0 == null) goto L6;
        r0.onAdProgress(this.mAdapter, r3, r4);
        return;
    }

    @Override // com.tradplus.ads.base.adapter.TPShowAdapterListener
    public void onAdResume() {
        LoadLifecycleCallback r0 = this.mCallback;
        if (r0 == null) goto L6;
        r0.onAdResume(this.mAdapter);
        return;
    }

    @Override // com.tradplus.ads.base.adapter.TPShowAdapterListener
    public void onAdShown() {
        if (this.isCallbackShow == false) goto L5;
        return;
    L5:
        this.isCallbackShow = true;
        LoadLifecycleCallback r0 = this.mCallback;
        if (r0 == null) goto L9;
        r0.adImpression(this.mAdapter, this.mAdSceneId, false);
        return;
    }

    @Override // com.tradplus.ads.base.adapter.TPShowAdapterListener
    public void onAdSkiped() {
        LoadLifecycleCallback r0 = this.mCallback;
        if (r0 == null) goto L6;
        r0.onAdSkiped(this.mAdapter);
        return;
    }

    @Override // com.tradplus.ads.base.adapter.TPShowAdapterListener
    public void onAdTapped() {
        LoadLifecycleCallback r0 = this.mCallback;
        if (r0 == null) goto L6;
        r0.onAdTapped(this.mAdapter);
        return;
    }

    @Override // com.tradplus.ads.base.adapter.TPShowAdapterListener
    public void onAdVideoClicked() {
        LoadLifecycleCallback r0 = this.mCallback;
        if (r0 == null) goto L6;
        r0.adClicked(this.mAdapter, this.mAdSceneId, false);
        return;
    }

    @Override // com.tradplus.ads.base.adapter.TPShowAdapterListener
    public void onAdVideoEnd() {
        LoadLifecycleCallback r0 = this.mCallback;
        if (r0 == null) goto L6;
        r0.onAdVideoEnd(this.mAdapter, this.mAdSceneId, false);
        return;
    }

    @Override // com.tradplus.ads.base.adapter.TPShowAdapterListener
    public void onAdVideoError(TPError r5) {
        if (this.mCallback == null) goto L8;
        if (r5 != null) goto L6;
        r5 = new TPError("Unspecified error.");
    L6:
        this.mCallback.videoError(this.mAdapter, this.mAdSceneId, r5.getTpErrorCode(), r5.getErrorMessage());
        return;
    }

    @Override // com.tradplus.ads.base.adapter.TPShowAdapterListener
    public void onAdVideoProgress(int r1) {
        LoadLifecycleCallback r2 = this.mCallback;
        if (r2 == null) goto L6;
        r2.videoProgress();
        return;
    }

    @Override // com.tradplus.ads.base.adapter.TPShowAdapterListener
    public void onAdVideoStart() {
        LoadLifecycleCallback r0 = this.mCallback;
        if (r0 == null) goto L6;
        r0.onAdVideoStart(this.mAdapter, this.mAdSceneId, false);
        return;
    }

    public void onEventCallBack(String r1, HashMap<String, Object> r2) {
    }

    @Override // com.tradplus.ads.base.adapter.TPShowAdapterListener
    public void onPlayAgainReward() {
        LoadLifecycleCallback r0 = this.mCallback;
        if (r0 == null) goto L6;
        r0.reward(this.mAdapter, this.mAdSceneId, true);
        return;
    }

    @Override // com.tradplus.ads.base.adapter.TPShowAdapterListener
    public void onPlayAgainReward(String r8, int r9) {
        LoadLifecycleCallback r0 = this.mCallback;
        if (r0 == null) goto L6;
        r0.reward(this.mAdapter, this.mAdSceneId, r8, r9, null, true);
        return;
    }

    @Override // com.tradplus.ads.base.adapter.TPShowAdapterListener
    public void onPlayAgainReward(Map<String, Object> r5) {
        LoadLifecycleCallback r0 = this.mCallback;
        if (r0 == null) goto L6;
        r0.reward(this.mAdapter, this.mAdSceneId, r5, true);
        return;
    }

    @Override // com.tradplus.ads.base.adapter.TPShowAdapterListener
    public void onReward() {
        LoadLifecycleCallback r0 = this.mCallback;
        if (r0 == null) goto L6;
        r0.reward(this.mAdapter, this.mAdSceneId);
        return;
    }

    @Override // com.tradplus.ads.base.adapter.TPShowAdapterListener
    public void onReward(String r8, int r9) {
        LoadLifecycleCallback r0 = this.mCallback;
        if (r0 == null) goto L6;
        r0.reward(this.mAdapter, this.mAdSceneId, r8, r9, null, false);
        return;
    }

    @Override // com.tradplus.ads.base.adapter.TPShowAdapterListener
    public void onReward(Map<String, Object> r4) {
        LoadLifecycleCallback r0 = this.mCallback;
        if (r0 == null) goto L6;
        r0.reward(this.mAdapter, this.mAdSceneId, r4);
        return;
    }

    @Override // com.tradplus.ads.base.adapter.TPShowAdapterListener
    public void onRewardSkip() {
        LoadLifecycleCallback r0 = this.mCallback;
        if (r0 == null) goto L6;
        r0.rewardSkip(this.mAdapter);
        return;
    }

    @Override // com.tradplus.ads.base.adapter.TPShowAdapterListener
    public void onTick(long r2) {
        LoadLifecycleCallback r0 = this.mCallback;
        if (r0 == null) goto L6;
        r0.splashAdTick(r2);
        return;
    }

    @Override // com.tradplus.ads.base.adapter.TPShowAdapterListener
    public void onZoomOutEnd() {
        LoadLifecycleCallback r0 = this.mCallback;
        if (r0 == null) goto L6;
        r0.zoomOutEnd(this.mAdapter);
        return;
    }

    @Override // com.tradplus.ads.base.adapter.TPShowAdapterListener
    public void onZoomOutStart() {
        LoadLifecycleCallback r0 = this.mCallback;
        if (r0 == null) goto L6;
        r0.zoomOutStart(this.mAdapter);
        return;
    }
}
