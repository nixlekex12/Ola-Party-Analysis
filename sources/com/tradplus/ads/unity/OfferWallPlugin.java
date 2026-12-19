package com.tradplus.ads.unity;

import android.app.Activity;
import android.text.TextUtils;
import android.util.Log;
import com.tradplus.ads.base.bean.TPAdError;
import com.tradplus.ads.base.bean.TPAdInfo;
import com.tradplus.ads.common.serialization.JSON;
import com.tradplus.ads.open.LoadAdEveryLayerListener;
import com.tradplus.ads.open.offerwall.OffWallBalanceListener;
import com.tradplus.ads.open.offerwall.OfferWallAdListener;
import com.tradplus.ads.open.offerwall.TPOfferWall;
import java.util.HashMap;

/* JADX INFO: loaded from: classes4.dex */
public class OfferWallPlugin extends TradplusUnityPlugin implements OfferWallAdListener, LoadAdEveryLayerListener, OffWallBalanceListener {
    private HashMap<String, Object> hashMap;
    private TPOfferWall tpOfferWall;

    public OfferWallPlugin(String r1) {
        super(r1);
        this.hashMap = new HashMap();
    }

    private void requestOfferWall(Activity r2, String r3) {
        if (this.tpOfferWall != null) goto L5;
        this.tpOfferWall = new TPOfferWall(r2, this.mAdUnitId);
    L5:
        this.tpOfferWall.setAdListener(this);
        this.tpOfferWall.setAllAdLoadListener(this);
        this.tpOfferWall.setOffWallBalanceListener(this);
        if (this.hashMap.isEmpty() == true) goto L8;
        this.tpOfferWall.setCustomParams(this.hashMap);
    L8:
        this.tpOfferWall.loadAd();
    }

    public void awardCurrency(int r2) {
        TPOfferWall r0 = this.tpOfferWall;
        if (r0 == null) goto L6;
        r0.awardCurrency(r2);
        return;
    }

    @Override // com.tradplus.ads.open.offerwall.OffWallBalanceListener
    public void awardCurrencyFailed(String r4) {
        TradplusUnityPlugin.UnityEvent.awardCurrencyFailed.Emit(new String[]{r4});
    }

    @Override // com.tradplus.ads.open.offerwall.OffWallBalanceListener
    public void awardCurrencySuccess(int r4, String r5) {
        TradplusUnityPlugin.UnityEvent.awardCurrencySuccess.Emit(new String[]{r4 + "", r5});
    }

    @Override // com.tradplus.ads.open.offerwall.OffWallBalanceListener
    public void currencyBalanceFailed(String r4) {
        TradplusUnityPlugin.UnityEvent.currencyBalanceFailed.Emit(new String[]{r4});
    }

    @Override // com.tradplus.ads.open.offerwall.OffWallBalanceListener
    public void currencyBalanceSuccess(int r4, String r5) {
        TradplusUnityPlugin.UnityEvent.currencyBalanceSuccess.Emit(new String[]{r4 + "", r5});
    }

    public void entryAdScenario() {
        TPOfferWall r0 = this.tpOfferWall;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.entryAdScenario("");
    }

    public void entryAdScenario(String r2) {
        TPOfferWall r0 = this.tpOfferWall;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.entryAdScenario(r2);
    }

    public void getCurrencyBalance() {
        TPOfferWall r0 = this.tpOfferWall;
        if (r0 == null) goto L6;
        r0.getCurrencyBalance();
        return;
    }

    public boolean isReady() {
        TPOfferWall r0 = this.tpOfferWall;
        if (r0 != null) goto L7;
        return false;
    L7:
        return r0.isReady();
    }

    @Override // com.tradplus.ads.open.LoadAdEveryLayerListener
    public void onAdAllLoaded(boolean r4) {
        Log.i("OfferWallPlugin", "onAdAllLoaded: ");
        TradplusUnityPlugin.UnityEvent.onOfferWallAdAllLoaded.Emit(new String[]{String.valueOf(r4), this.mAdUnitId});
    }

    @Override // com.tradplus.ads.open.offerwall.OfferWallAdListener
    public void onAdClicked(TPAdInfo r4) {
        Log.i("OfferWallPlugin", "onAdClicked: ");
        TradplusUnityPlugin.UnityEvent.onOfferWallAdClicked.Emit(new String[]{JSON.toJSONString(r4)});
    }

    @Override // com.tradplus.ads.open.offerwall.OfferWallAdListener
    public void onAdClosed(TPAdInfo r4) {
        Log.i("OfferWallPlugin", "onAdClosed: ");
        TradplusUnityPlugin.UnityEvent.onOfferWallAdClosed.Emit(new String[]{JSON.toJSONString(r4)});
    }

    @Override // com.tradplus.ads.open.offerwall.OfferWallAdListener
    public void onAdFailed(TPAdError r5) {
        Log.i("OfferWallPlugin", "onAdFailed: ");
        TradplusUnityPlugin.UnityEvent.onOfferWallAdFailed.Emit(new String[]{this.mAdUnitId, r5.getErrorMsg()});
    }

    @Override // com.tradplus.ads.open.offerwall.OfferWallAdListener
    public void onAdImpression(TPAdInfo r4) {
        Log.i("OfferWallPlugin", "onAdImpression: ");
        TradplusUnityPlugin.UnityEvent.onOfferWallAdImpression.Emit(new String[]{JSON.toJSONString(r4)});
    }

    @Override // com.tradplus.ads.open.LoadAdEveryLayerListener
    public void onAdIsLoading(String r3) {
        Log.i("OfferWallPlugin", "onAdIsLoading Data : " + r3);
    }

    @Override // com.tradplus.ads.open.offerwall.OfferWallAdListener
    public void onAdLoaded(TPAdInfo r4) {
        Log.i("OfferWallPlugin", "onAdLoaded: ");
        TradplusUnityPlugin.UnityEvent.onOfferWallAdLoaded.Emit(new String[]{JSON.toJSONString(r4)});
    }

    @Override // com.tradplus.ads.open.offerwall.OfferWallAdListener
    public void onAdReward(TPAdInfo r4) {
        Log.i("OfferWallPlugin", "onAdReward: ");
        TradplusUnityPlugin.UnityEvent.onOfferWallAdReward.Emit(new String[]{JSON.toJSONString(r4)});
    }

    @Override // com.tradplus.ads.open.LoadAdEveryLayerListener
    public void onAdStartLoad(String r4) {
        Log.i("OfferWallPlugin", "onAdStartLoad: ");
        TradplusUnityPlugin.UnityEvent.onOfferWallAdStartLoad.Emit(new String[]{r4});
    }

    @Override // com.tradplus.ads.open.offerwall.OfferWallAdListener
    public void onAdVideoError(TPAdInfo r4, TPAdError r5) {
        Log.i("OfferWallPlugin", "onAdVideoError: ");
        TradplusUnityPlugin.UnityEvent.onOfferWallAdVideoError.Emit(new String[]{JSON.toJSONString(r4), r5.getErrorMsg()});
    }

    @Override // com.tradplus.ads.open.LoadAdEveryLayerListener
    public void onBiddingEnd(TPAdInfo r1, TPAdError r2) {
    }

    @Override // com.tradplus.ads.open.LoadAdEveryLayerListener
    public void onBiddingStart(TPAdInfo r1) {
    }

    public void onDestroy() {
        TPOfferWall r0 = this.tpOfferWall;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.onDestroy();
    }

    @Override // com.tradplus.ads.open.LoadAdEveryLayerListener
    public void oneLayerLoadFailed(TPAdError r4, TPAdInfo r5) {
        Log.i("OfferWallPlugin", "oneLayerLoadFailed: ");
        TradplusUnityPlugin.UnityEvent.oneOfferWallLayerLoadFailed.Emit(new String[]{JSON.toJSONString(r5), r4.getErrorMsg()});
    }

    @Override // com.tradplus.ads.open.LoadAdEveryLayerListener
    public void oneLayerLoadStart(TPAdInfo r4) {
        Log.i("OfferWallPlugin", "oneLayerLoadStart: ");
        TradplusUnityPlugin.UnityEvent.oneOfferWallLayerStartLoad.Emit(new String[]{JSON.toJSONString(r4)});
    }

    @Override // com.tradplus.ads.open.LoadAdEveryLayerListener
    public void oneLayerLoaded(TPAdInfo r4) {
        Log.i("OfferWallPlugin", "oneLayerLoaded: ");
        TradplusUnityPlugin.UnityEvent.oneOfferWallLayerLoaded.Emit(new String[]{JSON.toJSONString(r4)});
    }

    public void request() {
        requestOfferWall(TradplusUnityPlugin.getActivity(), this.mAdUnitId);
    }

    public void setCustomParams(String r3) {
        Log.i("OfferWallPlugin", "setCustomParams: map" + r3);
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

    public void setOfferWallUserId(String r3) {
        Log.i("OfferWallPlugin", "setOfferWallUserId: " + r3);
        if (this.tpOfferWall != null) goto L5;
        return;
    L5:
        if (TextUtils.isEmpty(r3) == false) goto L9;
        this.tpOfferWall.setUserId(r3);
        return;
    }

    @Override // com.tradplus.ads.open.offerwall.OffWallBalanceListener
    public void setUserIdFailed(String r4) {
        TradplusUnityPlugin.UnityEvent.setUserIdFailed.Emit(new String[]{r4});
    }

    @Override // com.tradplus.ads.open.offerwall.OffWallBalanceListener
    public void setUserIdSuccess() {
        TradplusUnityPlugin.UnityEvent.setUserIdSuccess.Emit(new String[]{this.mAdUnitId});
    }

    public void show() {
        show("");
    }

    public void show(String r3) {
        TPOfferWall r0 = this.tpOfferWall;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.showAd(TradplusUnityPlugin.getActivity(), r3);
    }

    public void spendCurrency(int r2) {
        TPOfferWall r0 = this.tpOfferWall;
        if (r0 == null) goto L6;
        r0.spendCurrency(r2);
        return;
    }

    @Override // com.tradplus.ads.open.offerwall.OffWallBalanceListener
    public void spendCurrencyFailed(String r4) {
        TradplusUnityPlugin.UnityEvent.spendCurrencyFailed.Emit(new String[]{r4});
    }

    @Override // com.tradplus.ads.open.offerwall.OffWallBalanceListener
    public void spendCurrencySuccess(int r4, String r5) {
        TradplusUnityPlugin.UnityEvent.spendCurrencySuccess.Emit(new String[]{r4 + "", r5});
    }
}
