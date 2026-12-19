package com.tradplus.ads.unity;

import android.text.TextUtils;
import android.util.Log;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.tradplus.ads.base.bean.TPAdError;
import com.tradplus.ads.base.bean.TPAdInfo;
import com.tradplus.ads.common.serialization.JSON;
import com.tradplus.ads.common.util.ScreenUtil;
import com.tradplus.ads.open.DownloadListener;
import com.tradplus.ads.open.LoadAdEveryLayerListener;
import com.tradplus.ads.open.banner.BannerAdListener;
import com.tradplus.ads.open.banner.TPBanner;
import java.util.HashMap;

/* JADX INFO: loaded from: classes4.dex */
public class BannerUnityPlugin extends TradplusUnityPlugin implements DownloadListener {
    private HashMap<String, Object> hashMap;
    private String mAdSceneId;
    private BannerAdListener mBannerAdListener;
    private int mHeight;
    private RelativeLayout mLayout;
    private LoadAdEveryLayerListener mLoadAdEveryLayerListener;
    private int mWidth;
    private TPBanner tpBanner;

    class a implements Runnable {
        final /* synthetic */ int a;
        final /* synthetic */ BannerUnityPlugin b;

        a(BannerUnityPlugin r1, int r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            BannerUnityPlugin r0 = this.b;
            BannerUnityPlugin.access$002(r0, ScreenUtil.prepLayout(this.a, BannerUnityPlugin.access$000(r0), TradplusUnityPlugin.getActivity()));
            TradplusUnityPlugin.getActivity().addContentView(BannerUnityPlugin.access$000(this.b), new FrameLayout.LayoutParams(-1, -1));
            BannerUnityPlugin.access$000(this.b).removeAllViews();
            BannerUnityPlugin.access$000(this.b).addView(BannerUnityPlugin.access$100(this.b));
            BannerUnityPlugin.access$000(this.b).setVisibility(0);
        }
    }

    class b extends BannerAdListener {
        final /* synthetic */ BannerUnityPlugin a;

        b(BannerUnityPlugin r1) {
            this.a = r1;
        }

        @Override // com.tradplus.ads.open.banner.BannerAdListener
        public void onAdClicked(TPAdInfo r4) {
            Log.i("BannerUnityPlugin", "onAdClicked: ");
            TradplusUnityPlugin.UnityEvent.onAdClicked.Emit(new String[]{JSON.toJSONString(r4)});
        }

        @Override // com.tradplus.ads.open.banner.BannerAdListener
        public void onAdClosed(TPAdInfo r4) {
            Log.i("BannerUnityPlugin", "onAdClosed: ");
            TradplusUnityPlugin.UnityEvent.onAdClosed.Emit(new String[]{JSON.toJSONString(r4)});
        }

        @Override // com.tradplus.ads.open.banner.BannerAdListener
        public void onAdImpression(TPAdInfo r4) {
            Log.i("BannerUnityPlugin", "onAdImpression: ");
            TradplusUnityPlugin.UnityEvent.onAdImpression.Emit(new String[]{JSON.toJSONString(r4)});
        }

        @Override // com.tradplus.ads.open.banner.BannerAdListener
        public void onAdLoadFailed(TPAdError r5) {
            Log.i("BannerUnityPlugin", "onAdLoadFailed: msg : " + r5.getErrorMsg());
            String r0 = this.a.mAdUnitId;
            if (r0 != null) goto L5;
            return;
        L5:
            TradplusUnityPlugin.UnityEvent.onAdLoadFailed.Emit(new String[]{r0, r5.getErrorMsg()});
        }

        @Override // com.tradplus.ads.open.banner.BannerAdListener
        public void onAdLoaded(TPAdInfo r5) {
            TradplusUnityPlugin.UnityEvent.onAdLoaded.Emit(new String[]{JSON.toJSONString(r5), String.valueOf(r5.height)});
            Log.i("BannerUnityPlugin", "onAdLoaded: mWidth ： " + BannerUnityPlugin.access$200(this.a) + " ， tpAdInfo.adViewWidth ：" + r5.adViewWidth);
            int r0 = r5.adViewWidth;
            if (r0 != 0) goto L7;
            r0 = r5.width;
            if (r0 != 0) goto L7;
            BannerUnityPlugin.access$202(this.a, 320);
        L8:
            int r1 = r5.adViewHeight;
            if (r1 != 0) goto L13;
            r1 = r5.height;
            if (r1 != 0) goto L13;
            BannerUnityPlugin.access$302(this.a, 50);
        L14:
            Log.i("BannerUnityPlugin", "onAdLoaded: width :" + BannerUnityPlugin.access$300(this.a) + " , height : " + r5.height);
            RelativeLayout.LayoutParams r6 = (RelativeLayout.LayoutParams) BannerUnityPlugin.access$100(this.a).getLayoutParams();
            float r2 = ScreenUtil.getScreenDensity(TradplusUnityPlugin.getActivity());
            r6.width = (int) (((float) BannerUnityPlugin.access$200(this.a)) * r2);
            r6.height = (int) (((float) BannerUnityPlugin.access$300(this.a)) * r2);
            BannerUnityPlugin.access$100(this.a).setLayoutParams(r6);
            return;
        L13:
            BannerUnityPlugin.access$302(this.a, r1);
        L7:
            BannerUnityPlugin.access$202(this.a, r0);
            goto L8
        }

        @Override // com.tradplus.ads.open.banner.BannerAdListener
        public void onAdShowFailed(TPAdError r4, TPAdInfo r5) {
            Log.i("BannerUnityPlugin", "onAdShowFailed: ");
            TradplusUnityPlugin.UnityEvent.onAdShowFailed.Emit(new String[]{JSON.toJSONString(r5), r4.getErrorMsg()});
        }
    }

    class c implements LoadAdEveryLayerListener {
        final /* synthetic */ BannerUnityPlugin a;

        c(BannerUnityPlugin r1) {
            this.a = r1;
        }

        @Override // com.tradplus.ads.open.LoadAdEveryLayerListener
        public void onAdAllLoaded(boolean r4) {
            Log.i("BannerUnityPlugin", "onAdAllLoaded: isSuccess : " + r4);
            if (this.a.mAdUnitId != null) goto L5;
            return;
        L5:
            TradplusUnityPlugin.UnityEvent.onAdAllLoaded.Emit(new String[]{String.valueOf(r4), this.a.mAdUnitId});
        }

        @Override // com.tradplus.ads.open.LoadAdEveryLayerListener
        public void onAdIsLoading(String r3) {
            Log.i("BannerUnityPlugin", "onAdIsLoading Data : " + r3);
        }

        @Override // com.tradplus.ads.open.LoadAdEveryLayerListener
        public void onAdStartLoad(String r4) {
            Log.i("BannerUnityPlugin", "onAdStartLoad: ");
            TradplusUnityPlugin.UnityEvent.onAdStartLoad.Emit(new String[]{r4});
        }

        @Override // com.tradplus.ads.open.LoadAdEveryLayerListener
        public void onBiddingEnd(TPAdInfo r4, TPAdError r5) {
            Log.i("BannerUnityPlugin", "onBiddingEnd: adError :" + r5.getErrorCode());
            TradplusUnityPlugin.UnityEvent.onBiddingEnd.Emit(new String[]{JSON.toJSONString(r4), r5.getErrorCode() + ""});
        }

        @Override // com.tradplus.ads.open.LoadAdEveryLayerListener
        public void onBiddingStart(TPAdInfo r4) {
            Log.i("BannerUnityPlugin", "onBiddingStart: ");
            TradplusUnityPlugin.UnityEvent.onBiddingStart.Emit(new String[]{JSON.toJSONString(r4)});
        }

        @Override // com.tradplus.ads.open.LoadAdEveryLayerListener
        public void oneLayerLoadFailed(TPAdError r4, TPAdInfo r5) {
            Log.i("BannerUnityPlugin", "oneLayerLoadFailed: msg : " + r4.getErrorMsg());
            TradplusUnityPlugin.UnityEvent.oneLayerLoadFailed.Emit(new String[]{JSON.toJSONString(r5), r4.getErrorMsg()});
        }

        @Override // com.tradplus.ads.open.LoadAdEveryLayerListener
        public void oneLayerLoadStart(TPAdInfo r4) {
            Log.i("BannerUnityPlugin", "oneLayerLoadStart: ");
            TradplusUnityPlugin.UnityEvent.oneLayerStartLoad.Emit(new String[]{JSON.toJSONString(r4)});
        }

        @Override // com.tradplus.ads.open.LoadAdEveryLayerListener
        public void oneLayerLoaded(TPAdInfo r4) {
            Log.i("BannerUnityPlugin", "oneLayerLoaded: ");
            TradplusUnityPlugin.UnityEvent.oneLayerLoaded.Emit(new String[]{JSON.toJSONString(r4)});
        }
    }

    class d implements Runnable {
        final /* synthetic */ boolean a;
        final /* synthetic */ BannerUnityPlugin b;

        d(BannerUnityPlugin r1, boolean r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.a == false) goto L5;
            TPBanner r0 = BannerUnityPlugin.access$100(this.b);
            int r1 = 8;
        L6:
            r0.setVisibility(r1);
            return;
        L5:
            r0 = BannerUnityPlugin.access$100(this.b);
            r1 = 0;
            goto L6
        }
    }

    class e implements Runnable {
        final /* synthetic */ BannerUnityPlugin a;

        e(BannerUnityPlugin r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (BannerUnityPlugin.access$100(this.a) != null) goto L5;
            return;
        L5:
            if (BannerUnityPlugin.access$000(this.a) == null) goto L10;
            BannerUnityPlugin.access$000(this.a).removeAllViews();
            BannerUnityPlugin.access$000(this.a).setVisibility(8);
            BannerUnityPlugin.access$100(this.a).onDestroy();
            return;
        }
    }

    public BannerUnityPlugin(String r1) {
        super(r1);
        this.hashMap = new HashMap();
        this.mBannerAdListener = new b(this);
        this.mLoadAdEveryLayerListener = new c(this);
    }

    static /* synthetic */ RelativeLayout access$000(BannerUnityPlugin r0) {
        return r0.mLayout;
    }

    static /* synthetic */ RelativeLayout access$002(BannerUnityPlugin r0, RelativeLayout r1) {
        r0.mLayout = r1;
        return r1;
    }

    static /* synthetic */ TPBanner access$100(BannerUnityPlugin r0) {
        return r0.tpBanner;
    }

    static /* synthetic */ int access$200(BannerUnityPlugin r0) {
        return r0.mWidth;
    }

    static /* synthetic */ int access$202(BannerUnityPlugin r0, int r1) {
        r0.mWidth = r1;
        return r1;
    }

    static /* synthetic */ int access$300(BannerUnityPlugin r0) {
        return r0.mHeight;
    }

    static /* synthetic */ int access$302(BannerUnityPlugin r0, int r1) {
        r0.mHeight = r1;
        return r1;
    }

    public void createBanner(int r2) {
        createBanner(r2, "");
    }

    public void createBanner(int r4, String r5) {
        if (this.tpBanner != null) goto L5;
        this.tpBanner = new TPBanner(TradplusUnityPlugin.getActivity());
    L5:
        this.tpBanner.setAdListener(this.mBannerAdListener);
        this.tpBanner.setAllAdLoadListener(this.mLoadAdEveryLayerListener);
        this.tpBanner.setDownloadListener(this);
        if (this.hashMap.isEmpty() == true) goto L8;
        this.tpBanner.setCustomParams(this.hashMap);
    L8:
        TPBanner r0 = this.tpBanner;
        String r1 = this.mAdUnitId;
        if (TextUtils.isEmpty(r5) == false) goto L11;
        r5 = "";
    L11:
        r0.loadAd(r1, r5, 0.0f);
        TradplusUnityPlugin.runSafelyOnUiThread(new a(this, r4));
    }

    public void destroyBanner() {
        TradplusUnityPlugin.runSafelyOnUiThread(new e(this));
    }

    public void entryAdScenario(String r2) {
        if (TextUtils.isEmpty(r2) == true) goto L5;
        this.mAdSceneId = r2;
    L5:
        TPBanner r0 = this.tpBanner;
        if (r0 == null) goto L9;
        r0.entryAdScenario(r2);
        return;
    }

    public void hideBanner(boolean r2) {
        if (this.tpBanner != null) goto L5;
        return;
    L5:
        TradplusUnityPlugin.runSafelyOnUiThread(new d(this, r2));
    }

    @Override // com.tradplus.ads.open.DownloadListener
    public void onDownloadFail(TPAdInfo r9, long r10, long r12, String r14, String r15) {
        NetworkInfo r7 = new NetworkInfo(r10, r12, r14, r15);
        TradplusUnityPlugin.UnityEvent.onDownloadFail.Emit(new String[]{JSON.toJSONString(r9), JSON.toJSONString(r7)});
    }

    @Override // com.tradplus.ads.open.DownloadListener
    public void onDownloadFinish(TPAdInfo r9, long r10, long r12, String r14, String r15) {
        NetworkInfo r7 = new NetworkInfo(r10, r12, r14, r15);
        TradplusUnityPlugin.UnityEvent.onDownloadFinish.Emit(new String[]{JSON.toJSONString(r9), JSON.toJSONString(r7)});
    }

    @Override // com.tradplus.ads.open.DownloadListener
    public void onDownloadPause(TPAdInfo r9, long r10, long r12, String r14, String r15) {
        NetworkInfo r7 = new NetworkInfo(r10, r12, r14, r15);
        TradplusUnityPlugin.UnityEvent.onDownloadPause.Emit(new String[]{JSON.toJSONString(r9), JSON.toJSONString(r7)});
    }

    @Override // com.tradplus.ads.open.DownloadListener
    public void onDownloadStart(TPAdInfo r9, long r10, long r12, String r14, String r15) {
        NetworkInfo r7 = new NetworkInfo(r10, r12, r14, r15);
        TradplusUnityPlugin.UnityEvent.onDownloadStart.Emit(new String[]{JSON.toJSONString(r9), JSON.toJSONString(r7)});
    }

    @Override // com.tradplus.ads.open.DownloadListener
    public void onDownloadUpdate(TPAdInfo r10, long r11, long r13, String r15, String r16, int r17) {
        NetworkInfo r8 = new NetworkInfo(r11, r13, r15, r16, r17);
        TradplusUnityPlugin.UnityEvent.onDownloadUpdate.Emit(new String[]{JSON.toJSONString(r10), JSON.toJSONString(r8)});
    }

    @Override // com.tradplus.ads.open.DownloadListener
    public void onInstalled(TPAdInfo r9, long r10, long r12, String r14, String r15) {
        NetworkInfo r7 = new NetworkInfo(r10, r12, r14, r15);
        TradplusUnityPlugin.UnityEvent.onInstalled.Emit(new String[]{JSON.toJSONString(r9), JSON.toJSONString(r7)});
    }

    public void reloadBannerAd() {
    }

    public void setCustomParams(String r5) {
        Log.i("BannerUnityPlugin", "setCustomParams: map" + r5);
    L12:
        e = move-exception;
        e.printStackTrace();
        Log.e("UnityPlugin", "Exception: " + e.getLocalizedMessage());
        return;
    L4:
        if (TextUtils.isEmpty(r5) == true) goto L17;
        HashMap<String, Object> r6 = (HashMap) JSON.parseObject(r5, HashMap.class);     // Catch: Exception -> L12
        this.hashMap = r6;     // Catch: Exception -> L12
        if (r6.containsKey("width") == false) goto L9;
        this.mWidth = ((Integer) this.hashMap.get("width")).intValue();     // Catch: Exception -> L12
        Log.i("BannerUnityPlugin", "local width : " + this.mWidth);     // Catch: Exception -> L12
    L9:
        if (this.hashMap.containsKey("height") == false) goto L18;
        this.mHeight = ((Integer) this.hashMap.get("height")).intValue();     // Catch: Exception -> L12
        Log.i("BannerUnityPlugin", "local height : " + this.mHeight);     // Catch: Exception -> L12
        return;
    L18:
        return;
    }
}
