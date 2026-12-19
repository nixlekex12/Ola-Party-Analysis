package com.tradplus.ads.unity;

import android.app.Activity;
import android.text.TextUtils;
import android.util.Log;
import com.tradplus.ads.base.bean.TPAdError;
import com.tradplus.ads.base.bean.TPAdInfo;
import com.tradplus.ads.common.serialization.JSON;
import com.tradplus.ads.open.DownloadListener;
import com.tradplus.ads.open.LoadAdEveryLayerListener;
import com.tradplus.ads.open.interstitial.InterstitialAdListener;
import com.tradplus.ads.open.interstitial.TPInterstitial;
import java.util.HashMap;

/* JADX INFO: loaded from: classes4.dex */
public class InterstitialUnityPlugin extends TradplusUnityPlugin implements InterstitialAdListener, LoadAdEveryLayerListener, DownloadListener {
    private HashMap<String, Object> hashMap;
    TPInterstitial tpInterstitial;

    public InterstitialUnityPlugin(String r1) {
        super(r1);
        this.hashMap = new HashMap();
    }

    public void entryAdScenario() {
        TPInterstitial r0 = this.tpInterstitial;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.entryAdScenario("");
    }

    public void entryAdScenario(String r2) {
        TPInterstitial r0 = this.tpInterstitial;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.entryAdScenario(r2);
    }

    public boolean isReady() {
        TPInterstitial r0 = this.tpInterstitial;
        if (r0 != null) goto L7;
        return false;
    L7:
        return r0.isReady();
    }

    @Override // com.tradplus.ads.open.LoadAdEveryLayerListener
    public void onAdAllLoaded(boolean r4) {
        Log.i("InterstitialUnityPlugin", "onAdAllLoaded: isSuccess :" + r4);
        TradplusUnityPlugin.UnityEvent.onInterstitialAdAllLoaded.Emit(new String[]{String.valueOf(r4), this.mAdUnitId});
    }

    @Override // com.tradplus.ads.open.interstitial.InterstitialAdListener
    public void onAdClicked(TPAdInfo r4) {
        Log.i("InterstitialUnityPlugin", "onAdClicked: ");
        TradplusUnityPlugin.UnityEvent.onInterstitialAdClicked.Emit(new String[]{JSON.toJSONString(r4)});
    }

    @Override // com.tradplus.ads.open.interstitial.InterstitialAdListener
    public void onAdClosed(TPAdInfo r4) {
        Log.i("InterstitialUnityPlugin", "onAdClosed: ");
        TradplusUnityPlugin.UnityEvent.onInterstitialAdClosed.Emit(new String[]{JSON.toJSONString(r4)});
    }

    @Override // com.tradplus.ads.open.interstitial.InterstitialAdListener
    public void onAdFailed(TPAdError r5) {
        Log.i("InterstitialUnityPlugin", "onAdFailed: msg :" + r5.getErrorMsg());
        String r0 = this.mAdUnitId;
        if (r0 != null) goto L5;
        return;
    L5:
        TradplusUnityPlugin.UnityEvent.onInterstitialAdFailed.Emit(new String[]{r0, r5.getErrorMsg()});
    }

    @Override // com.tradplus.ads.open.interstitial.InterstitialAdListener
    public void onAdImpression(TPAdInfo r4) {
        Log.i("InterstitialUnityPlugin", "onAdImpression: ");
        TradplusUnityPlugin.UnityEvent.onInterstitialAdImpression.Emit(new String[]{JSON.toJSONString(r4)});
    }

    @Override // com.tradplus.ads.open.LoadAdEveryLayerListener
    public void onAdIsLoading(String r3) {
        Log.i("InterstitialUnityPlugin", "onAdIsLoading Data : " + r3);
    }

    @Override // com.tradplus.ads.open.interstitial.InterstitialAdListener
    public void onAdLoaded(TPAdInfo r4) {
        Log.i("InterstitialUnityPlugin", "onAdLoaded: ");
        TradplusUnityPlugin.UnityEvent.onInterstitialAdLoaded.Emit(new String[]{JSON.toJSONString(r4)});
    }

    @Override // com.tradplus.ads.open.LoadAdEveryLayerListener
    public void onAdStartLoad(String r4) {
        Log.i("InterstitialUnityPlugin", "onAdStartLoad: ");
        TradplusUnityPlugin.UnityEvent.onInterstitialAdStartLoad.Emit(new String[]{r4});
    }

    @Override // com.tradplus.ads.open.interstitial.InterstitialAdListener
    public void onAdVideoEnd(TPAdInfo r4) {
        Log.i("InterstitialUnityPlugin", "onAdVideoEnd: ");
        TradplusUnityPlugin.UnityEvent.onInterstitialVideoPlayEnd.Emit(new String[]{JSON.toJSONString(r4)});
    }

    @Override // com.tradplus.ads.open.interstitial.InterstitialAdListener
    public void onAdVideoError(TPAdInfo r4, TPAdError r5) {
        Log.i("InterstitialUnityPlugin", "onAdVideoError: ");
        TradplusUnityPlugin.UnityEvent.onInterstitialAdVideoError.Emit(new String[]{JSON.toJSONString(r4), r5.getErrorMsg()});
    }

    @Override // com.tradplus.ads.open.interstitial.InterstitialAdListener
    public void onAdVideoStart(TPAdInfo r4) {
        Log.i("InterstitialUnityPlugin", "onAdVideoStart: ");
        TradplusUnityPlugin.UnityEvent.onInterstitialVideoPlayStart.Emit(new String[]{JSON.toJSONString(r4)});
    }

    @Override // com.tradplus.ads.open.LoadAdEveryLayerListener
    public void onBiddingEnd(TPAdInfo r4, TPAdError r5) {
        Log.i("InterstitialUnityPlugin", "onBiddingEnd: adError :" + r5.getErrorCode());
        TradplusUnityPlugin.UnityEvent.onInterstitialBiddingEnd.Emit(new String[]{JSON.toJSONString(r4), r5.getErrorCode() + ""});
    }

    @Override // com.tradplus.ads.open.LoadAdEveryLayerListener
    public void onBiddingStart(TPAdInfo r4) {
        Log.i("InterstitialUnityPlugin", "onBiddingStart: ");
        TradplusUnityPlugin.UnityEvent.onInterstitialBiddingStart.Emit(new String[]{JSON.toJSONString(r4)});
    }

    public void onDestroy() {
        TPInterstitial r0 = this.tpInterstitial;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.onDestroy();
    }

    @Override // com.tradplus.ads.open.DownloadListener
    public void onDownloadFail(TPAdInfo r9, long r10, long r12, String r14, String r15) {
        NetworkInfo r7 = new NetworkInfo(r10, r12, r14, r15);
        TradplusUnityPlugin.UnityEvent.onInterstitialDownloadFail.Emit(new String[]{JSON.toJSONString(r9), JSON.toJSONString(r7)});
    }

    @Override // com.tradplus.ads.open.DownloadListener
    public void onDownloadFinish(TPAdInfo r9, long r10, long r12, String r14, String r15) {
        NetworkInfo r7 = new NetworkInfo(r10, r12, r14, r15);
        TradplusUnityPlugin.UnityEvent.onInterstitialDownloadFinish.Emit(new String[]{JSON.toJSONString(r9), JSON.toJSONString(r7)});
    }

    @Override // com.tradplus.ads.open.DownloadListener
    public void onDownloadPause(TPAdInfo r9, long r10, long r12, String r14, String r15) {
        NetworkInfo r7 = new NetworkInfo(r10, r12, r14, r15);
        TradplusUnityPlugin.UnityEvent.onInterstitialDownloadPause.Emit(new String[]{JSON.toJSONString(r9), JSON.toJSONString(r7)});
    }

    @Override // com.tradplus.ads.open.DownloadListener
    public void onDownloadStart(TPAdInfo r9, long r10, long r12, String r14, String r15) {
        NetworkInfo r7 = new NetworkInfo(r10, r12, r14, r15);
        TradplusUnityPlugin.UnityEvent.onInterstitialDownloadStart.Emit(new String[]{JSON.toJSONString(r9), JSON.toJSONString(r7)});
    }

    @Override // com.tradplus.ads.open.DownloadListener
    public void onDownloadUpdate(TPAdInfo r10, long r11, long r13, String r15, String r16, int r17) {
        NetworkInfo r8 = new NetworkInfo(r11, r13, r15, r16, r17);
        TradplusUnityPlugin.UnityEvent.onInterstitialDownloadUpdate.Emit(new String[]{JSON.toJSONString(r10), JSON.toJSONString(r8)});
    }

    @Override // com.tradplus.ads.open.DownloadListener
    public void onInstalled(TPAdInfo r9, long r10, long r12, String r14, String r15) {
        NetworkInfo r7 = new NetworkInfo(r10, r12, r14, r15);
        TradplusUnityPlugin.UnityEvent.onInterstitialInstalled.Emit(new String[]{JSON.toJSONString(r9), JSON.toJSONString(r7)});
    }

    @Override // com.tradplus.ads.open.LoadAdEveryLayerListener
    public void oneLayerLoadFailed(TPAdError r4, TPAdInfo r5) {
        Log.i("InterstitialUnityPlugin", "oneLayerLoadFailed: ");
        TradplusUnityPlugin.UnityEvent.oneInterstitialLayerLoadFailed.Emit(new String[]{JSON.toJSONString(r5), r4.getErrorMsg()});
    }

    @Override // com.tradplus.ads.open.LoadAdEveryLayerListener
    public void oneLayerLoadStart(TPAdInfo r4) {
        Log.i("InterstitialUnityPlugin", "oneLayerLoadStart: ");
        TradplusUnityPlugin.UnityEvent.oneInterstitialLayerStartLoad.Emit(new String[]{JSON.toJSONString(r4)});
    }

    @Override // com.tradplus.ads.open.LoadAdEveryLayerListener
    public void oneLayerLoaded(TPAdInfo r4) {
        Log.i("InterstitialUnityPlugin", "oneLayerLoaded: ");
        TradplusUnityPlugin.UnityEvent.oneInterstitialLayerLoaded.Emit(new String[]{JSON.toJSONString(r4)});
    }

    public void reloadInterstitialAd() {
        TPInterstitial r0 = this.tpInterstitial;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.reloadAd();
    }

    public void request() {
        if (this.mAdUnitId != null) goto L5;
        return;
    L5:
        requestInterstitial(TradplusUnityPlugin.getActivity(), this.mAdUnitId, this.mAutoload);
    }

    public void request(boolean r3) {
        if (this.mAdUnitId != null) goto L5;
        return;
    L5:
        requestInterstitial(TradplusUnityPlugin.getActivity(), this.mAdUnitId, r3);
    }

    public void requestInterstitial(Activity r3, String r4, boolean r5) {
        Log.i("InterstitialUnityPlugin", "autoReload: " + r5);
        if (this.tpInterstitial != null) goto L5;
        this.tpInterstitial = new TPInterstitial(r3, r4);
    L5:
        this.tpInterstitial.setAdListener(this);
        this.tpInterstitial.setAllAdLoadListener(this);
        this.tpInterstitial.setDownloadListener(this);
        if (this.hashMap.isEmpty() == true) goto L8;
        this.tpInterstitial.setCustomParams(this.hashMap);
    L8:
        this.tpInterstitial.loadAd();
    }

    public void setCustomParams(String r3) {
        Log.i("InterstitialUnityPlugin", "setCustomParams: map" + r3);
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
        TPInterstitial r0 = this.tpInterstitial;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.showAd(TradplusUnityPlugin.getActivity(), "");
    }

    public void show(String r3) {
        TPInterstitial r0 = this.tpInterstitial;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.showAd(TradplusUnityPlugin.getActivity(), r3);
    }
}
