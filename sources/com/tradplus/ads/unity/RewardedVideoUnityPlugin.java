package com.tradplus.ads.unity;

import android.app.Activity;
import android.text.TextUtils;
import android.util.Log;
import com.tradplus.ads.base.bean.TPAdError;
import com.tradplus.ads.base.bean.TPAdInfo;
import com.tradplus.ads.common.serialization.JSON;
import com.tradplus.ads.open.DownloadListener;
import com.tradplus.ads.open.LoadAdEveryLayerListener;
import com.tradplus.ads.open.RewardAdExListener;
import com.tradplus.ads.open.reward.RewardAdListener;
import com.tradplus.ads.open.reward.TPReward;
import java.util.HashMap;

/* JADX INFO: loaded from: classes4.dex */
public class RewardedVideoUnityPlugin extends TradplusUnityPlugin implements RewardAdListener, LoadAdEveryLayerListener, RewardAdExListener, DownloadListener {
    private HashMap<String, Object> hashMap;
    TPReward tpReward;

    public RewardedVideoUnityPlugin(String r1) {
        super(r1);
        this.hashMap = new HashMap();
    }

    public void clearCacheAd() {
        TPReward r0 = this.tpReward;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.clearCacheAd();
    }

    public void entryAdScenario() {
        TPReward r0 = this.tpReward;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.entryAdScenario("");
    }

    public void entryAdScenario(String r2) {
        TPReward r0 = this.tpReward;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.entryAdScenario(r2);
    }

    public boolean isReady() {
        TPReward r0 = this.tpReward;
        if (r0 != null) goto L7;
        return false;
    L7:
        return r0.isReady();
    }

    @Override // com.tradplus.ads.open.RewardAdExListener
    public void onAdAgainImpression(TPAdInfo r4) {
        Log.i("RewardedVideoPlugin", "onAdAgainImpression: ");
        TradplusUnityPlugin.UnityEvent.onRewardedVideoAgainImpression.Emit(new String[]{JSON.toJSONString(r4)});
    }

    @Override // com.tradplus.ads.open.RewardAdExListener
    public void onAdAgainVideoClicked(TPAdInfo r4) {
        Log.i("RewardedVideoPlugin", "onAdAgainVideoClicked: ");
        TradplusUnityPlugin.UnityEvent.onRewardedVideoAgainVideoClicked.Emit(new String[]{JSON.toJSONString(r4)});
    }

    @Override // com.tradplus.ads.open.RewardAdExListener
    public void onAdAgainVideoEnd(TPAdInfo r4) {
        Log.i("RewardedVideoPlugin", "onAdAgainVideoEnd: ");
        TradplusUnityPlugin.UnityEvent.onRewardedVideoAgainVideoEnd.Emit(new String[]{JSON.toJSONString(r4)});
    }

    @Override // com.tradplus.ads.open.RewardAdExListener
    public void onAdAgainVideoStart(TPAdInfo r4) {
        Log.i("RewardedVideoPlugin", "onAdAgainVideoStart: ");
        TradplusUnityPlugin.UnityEvent.onRewardedVideoAgainVideoStart.Emit(new String[]{JSON.toJSONString(r4)});
    }

    @Override // com.tradplus.ads.open.LoadAdEveryLayerListener
    public void onAdAllLoaded(boolean r4) {
        Log.i("RewardedVideoPlugin", "onAdAllLoaded: isSuccess :" + r4);
        if (this.mAdUnitId != null) goto L5;
        return;
    L5:
        TradplusUnityPlugin.UnityEvent.onRewardedVideoAdAllLoaded.Emit(new String[]{String.valueOf(r4), this.mAdUnitId});
    }

    @Override // com.tradplus.ads.open.reward.RewardAdListener
    public void onAdClicked(TPAdInfo r4) {
        Log.i("RewardedVideoPlugin", "onAdClicked: ");
        TradplusUnityPlugin.UnityEvent.onRewardedVideoAdClicked.Emit(new String[]{JSON.toJSONString(r4)});
    }

    @Override // com.tradplus.ads.open.reward.RewardAdListener
    public void onAdClosed(TPAdInfo r4) {
        Log.i("RewardedVideoPlugin", "onAdClosed: ");
        TradplusUnityPlugin.UnityEvent.onRewardedVideoAdClosed.Emit(new String[]{JSON.toJSONString(r4)});
    }

    @Override // com.tradplus.ads.open.reward.RewardAdListener
    public void onAdFailed(TPAdError r5) {
        Log.i("RewardedVideoPlugin", "onAdFailed: msg :" + r5.getErrorMsg());
        String r0 = this.mAdUnitId;
        if (r0 != null) goto L5;
        return;
    L5:
        TradplusUnityPlugin.UnityEvent.onRewardedVideoAdFailed.Emit(new String[]{r0, r5.getErrorMsg()});
    }

    @Override // com.tradplus.ads.open.reward.RewardAdListener
    public void onAdImpression(TPAdInfo r4) {
        Log.i("RewardedVideoPlugin", "onAdImpression: ");
        TradplusUnityPlugin.UnityEvent.onRewardedVideoAdImpression.Emit(new String[]{JSON.toJSONString(r4)});
    }

    @Override // com.tradplus.ads.open.LoadAdEveryLayerListener
    public void onAdIsLoading(String r3) {
        Log.i("RewardedVideoPlugin", "onAdIsLoading Data : " + r3);
    }

    @Override // com.tradplus.ads.open.reward.RewardAdListener
    public void onAdLoaded(TPAdInfo r4) {
        Log.i("RewardedVideoPlugin", "onAdLoaded: ");
        TradplusUnityPlugin.UnityEvent.onRewardedVideoAdLoaded.Emit(new String[]{JSON.toJSONString(r4)});
    }

    @Override // com.tradplus.ads.open.RewardAdExListener
    public void onAdPlayAgainReward(TPAdInfo r4) {
        Log.i("RewardedVideoPlugin", "onAdPlayAgainReward: ");
        TradplusUnityPlugin.UnityEvent.onRewardedVideoPlayAgainReward.Emit(new String[]{JSON.toJSONString(r4)});
    }

    @Override // com.tradplus.ads.open.reward.RewardAdListener
    public void onAdReward(TPAdInfo r4) {
        Log.i("RewardedVideoPlugin", "onAdReward: ");
        TradplusUnityPlugin.UnityEvent.onRewardedVideoAdReward.Emit(new String[]{JSON.toJSONString(r4)});
    }

    @Override // com.tradplus.ads.open.LoadAdEveryLayerListener
    public void onAdStartLoad(String r4) {
        Log.i("RewardedVideoPlugin", "onAdStartLoad: ");
        TradplusUnityPlugin.UnityEvent.onRewardedVideoAdStartLoad.Emit(new String[]{this.mAdUnitId});
    }

    @Override // com.tradplus.ads.open.reward.RewardAdListener
    public void onAdVideoEnd(TPAdInfo r4) {
        Log.i("RewardedVideoPlugin", "onAdVideoEnd: ");
        TradplusUnityPlugin.UnityEvent.onRewardedVideoPlayEnd.Emit(new String[]{JSON.toJSONString(r4)});
    }

    @Override // com.tradplus.ads.open.reward.RewardAdListener
    public void onAdVideoError(TPAdInfo r4, TPAdError r5) {
        Log.i("RewardedVideoPlugin", "onAdVideoError: ");
        TradplusUnityPlugin.UnityEvent.onRewardedVideoAdVideoError.Emit(new String[]{JSON.toJSONString(r4), r5.getErrorMsg()});
    }

    @Override // com.tradplus.ads.open.reward.RewardAdListener
    public void onAdVideoStart(TPAdInfo r4) {
        Log.i("RewardedVideoPlugin", "onAdVideoStart: ");
        TradplusUnityPlugin.UnityEvent.onRewardedVideoPlayStart.Emit(new String[]{JSON.toJSONString(r4)});
    }

    @Override // com.tradplus.ads.open.LoadAdEveryLayerListener
    public void onBiddingEnd(TPAdInfo r4, TPAdError r5) {
        Log.i("RewardedVideoPlugin", "onBiddingEnd: adError :" + r5.getErrorCode());
        TradplusUnityPlugin.UnityEvent.onRewardedVideoBiddingEnd.Emit(new String[]{JSON.toJSONString(r4), r5.getErrorCode() + ""});
    }

    @Override // com.tradplus.ads.open.LoadAdEveryLayerListener
    public void onBiddingStart(TPAdInfo r4) {
        Log.i("RewardedVideoPlugin", "onBiddingStart: ");
        TradplusUnityPlugin.UnityEvent.onRewardedVideoBiddingStart.Emit(new String[]{JSON.toJSONString(r4)});
    }

    public void onDestroy() {
        TPReward r0 = this.tpReward;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.onDestroy();
    }

    @Override // com.tradplus.ads.open.DownloadListener
    public void onDownloadFail(TPAdInfo r9, long r10, long r12, String r14, String r15) {
        NetworkInfo r7 = new NetworkInfo(r10, r12, r14, r15);
        TradplusUnityPlugin.UnityEvent.onRewardedVideoDownloadFail.Emit(new String[]{JSON.toJSONString(r9), JSON.toJSONString(r7)});
    }

    @Override // com.tradplus.ads.open.DownloadListener
    public void onDownloadFinish(TPAdInfo r9, long r10, long r12, String r14, String r15) {
        NetworkInfo r7 = new NetworkInfo(r10, r12, r14, r15);
        TradplusUnityPlugin.UnityEvent.onRewardedVideoDownloadFinish.Emit(new String[]{JSON.toJSONString(r9), JSON.toJSONString(r7)});
    }

    @Override // com.tradplus.ads.open.DownloadListener
    public void onDownloadPause(TPAdInfo r9, long r10, long r12, String r14, String r15) {
        NetworkInfo r7 = new NetworkInfo(r10, r12, r14, r15);
        TradplusUnityPlugin.UnityEvent.onRewardedVideoDownloadPause.Emit(new String[]{JSON.toJSONString(r9), JSON.toJSONString(r7)});
    }

    @Override // com.tradplus.ads.open.DownloadListener
    public void onDownloadStart(TPAdInfo r9, long r10, long r12, String r14, String r15) {
        NetworkInfo r7 = new NetworkInfo(r10, r12, r14, r15);
        TradplusUnityPlugin.UnityEvent.onRewardedVideoDownloadStart.Emit(new String[]{JSON.toJSONString(r9), JSON.toJSONString(r7)});
    }

    @Override // com.tradplus.ads.open.DownloadListener
    public void onDownloadUpdate(TPAdInfo r10, long r11, long r13, String r15, String r16, int r17) {
        NetworkInfo r8 = new NetworkInfo(r11, r13, r15, r16, r17);
        TradplusUnityPlugin.UnityEvent.onRewardedVideoDownloadUpdate.Emit(new String[]{JSON.toJSONString(r10), JSON.toJSONString(r8)});
    }

    @Override // com.tradplus.ads.open.DownloadListener
    public void onInstalled(TPAdInfo r9, long r10, long r12, String r14, String r15) {
        NetworkInfo r7 = new NetworkInfo(r10, r12, r14, r15);
        TradplusUnityPlugin.UnityEvent.onRewardedVideoInstalled.Emit(new String[]{JSON.toJSONString(r9), JSON.toJSONString(r7)});
    }

    @Override // com.tradplus.ads.open.LoadAdEveryLayerListener
    public void oneLayerLoadFailed(TPAdError r4, TPAdInfo r5) {
        Log.i("RewardedVideoPlugin", "oneLayerLoadFailed: msg :" + r4.getErrorMsg());
        TradplusUnityPlugin.UnityEvent.oneRewardedVideoLayerLoadFailed.Emit(new String[]{JSON.toJSONString(r5), r4.getErrorMsg()});
    }

    @Override // com.tradplus.ads.open.LoadAdEveryLayerListener
    public void oneLayerLoadStart(TPAdInfo r4) {
        Log.i("RewardedVideoPlugin", "oneLayerLoadStart: ");
        TradplusUnityPlugin.UnityEvent.oneRewardedVideoLayerStartLoad.Emit(new String[]{JSON.toJSONString(r4)});
    }

    @Override // com.tradplus.ads.open.LoadAdEveryLayerListener
    public void oneLayerLoaded(TPAdInfo r4) {
        Log.i("RewardedVideoPlugin", "oneLayerLoaded: ");
        TradplusUnityPlugin.UnityEvent.oneRewardedVideoLayerLoaded.Emit(new String[]{JSON.toJSONString(r4)});
    }

    public void reloadRewardedVideoAd() {
        TPReward r0 = this.tpReward;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.reloadAd();
    }

    public void request() {
        requestRewardVideo(TradplusUnityPlugin.getActivity(), this.mAdUnitId, this.mAutoload);
    }

    public void request(boolean r3) {
        requestRewardVideo(TradplusUnityPlugin.getActivity(), this.mAdUnitId, r3);
    }

    public void requestRewardVideo(Activity r3, String r4, boolean r5) {
        Log.i("RewardedVideoPlugin", "autoReload: " + r5);
        if (this.tpReward != null) goto L5;
        this.tpReward = new TPReward(r3, r4);
    L5:
        this.tpReward.setAdListener(this);
        this.tpReward.setAllAdLoadListener(this);
        this.tpReward.setRewardAdExListener(this);
        this.tpReward.setDownloadListener(this);
        if (this.hashMap.isEmpty() == true) goto L8;
        this.tpReward.setCustomParams(this.hashMap);
    L8:
        this.tpReward.loadAd();
    }

    public void setCustomParams(String r3) {
        Log.i("RewardedVideoPlugin", "setCustomParams: map" + r3);
    L7:
        e = move-exception;
        e.printStackTrace();
        Log.e("UnityPlugin", "Exception: " + e.getLocalizedMessage());
        return;
    L4:
        if (TextUtils.isEmpty(r3) == true) goto L12;
        this.hashMap = (HashMap) JSON.parseObject(r3, HashMap.class);     // Catch: Exception -> L7
        return;
    }

    public void show() {
        TPReward r0 = this.tpReward;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.showAd(TradplusUnityPlugin.getActivity(), "");
    }

    public void show(String r3) {
        TPReward r0 = this.tpReward;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.showAd(TradplusUnityPlugin.getActivity(), r3);
    }
}
