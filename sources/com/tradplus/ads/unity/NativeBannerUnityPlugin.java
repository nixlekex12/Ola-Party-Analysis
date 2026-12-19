package com.tradplus.ads.unity;

import android.app.Activity;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.tradplus.ads.base.CommonUtil;
import com.tradplus.ads.base.bean.TPAdError;
import com.tradplus.ads.base.bean.TPAdInfo;
import com.tradplus.ads.common.serialization.JSON;
import com.tradplus.ads.common.util.DeviceUtils;
import com.tradplus.ads.common.util.ResourceUtils;
import com.tradplus.ads.common.util.ScreenUtil;
import com.tradplus.ads.mgr.nativead.TPNativeAdRenderImpl;
import com.tradplus.ads.open.DownloadListener;
import com.tradplus.ads.open.LoadAdEveryLayerListener;
import com.tradplus.ads.open.banner.BannerAdListener;
import com.tradplus.ads.open.nativead.TPNativeBanner;
import java.util.HashMap;

/* JADX INFO: loaded from: classes4.dex */
public class NativeBannerUnityPlugin extends TradplusUnityPlugin implements DownloadListener {
    private Activity activity;
    private HashMap<String, Object> hashMap;
    private boolean isHide;
    private int mAlignment;
    BannerAdListener mBannerAdListener;
    private int mHeight;
    private String mLayoutIdByName;
    LoadAdEveryLayerListener mLoadAdEveryLayerListener;
    private RelativeLayout mMainRelativeLayout;
    private TPNativeBanner mTPNativeBanner;
    private int mWight;

    class a extends BannerAdListener {
        final /* synthetic */ NativeBannerUnityPlugin a;

        /* JADX INFO: renamed from: com.tradplus.ads.unity.NativeBannerUnityPlugin$a$a, reason: collision with other inner class name */
        class RunnableC0657a implements Runnable {
            final /* synthetic */ float a;
            final /* synthetic */ TPAdInfo b;
            final /* synthetic */ a c;

            RunnableC0657a(a r1, float r2, TPAdInfo r3) {
                this.c = r1;
                this.a = r2;
                this.b = r3;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (NativeBannerUnityPlugin.access$300(this.c.a) != null) goto L12;
                NativeBannerUnityPlugin r0 = this.c.a;
                NativeBannerUnityPlugin.access$302(r0, ScreenUtil.prepLayout(NativeBannerUnityPlugin.access$400(r0), NativeBannerUnityPlugin.access$300(this.c.a), NativeBannerUnityPlugin.access$200(this.c.a)));
                Log.i("NativeBannerPlugin", "alignment: " + NativeBannerUnityPlugin.access$400(this.c.a));
                NativeBannerUnityPlugin.access$200(this.c.a).addContentView(NativeBannerUnityPlugin.access$300(this.c.a), new FrameLayout.LayoutParams(-1, -1));
                NativeBannerUnityPlugin.access$300(this.c.a).removeAllViews();
                RelativeLayout r1 = new RelativeLayout(NativeBannerUnityPlugin.access$200(this.c.a));
                r1.setLayoutParams(new RelativeLayout.LayoutParams((int) (NativeBannerUnityPlugin.access$000(this.c.a) * this.a), -2));
                NativeBannerUnityPlugin.access$300(this.c.a).addView(r1);
                r1.removeAllViews();
                if (NativeBannerUnityPlugin.access$500(this.c.a).getParent() == null) goto L7;
                ((ViewGroup) NativeBannerUnityPlugin.access$500(this.c.a).getParent()).removeView(NativeBannerUnityPlugin.access$500(this.c.a));
            L7:
                r1.addView(NativeBannerUnityPlugin.access$500(this.c.a));
                RelativeLayout r2 = NativeBannerUnityPlugin.access$300(this.c.a);
                if (NativeBannerUnityPlugin.access$600(this.c.a) == false) goto L10;
                int r3 = 8;
            L11:
                r2.setVisibility(r3);
                goto L12
            L10:
                r3 = 0;
            L12:
                TPAdInfo r4 = this.b;
                if (r4.height == 0) goto L18;
                if ("audience-network".equals(r4.adSourceName) == false) goto L18;
                TradplusUnityPlugin.UnityEvent.onNativeBannerAdLoaded.Emit(new String[]{JSON.toJSONString(this.b), String.valueOf(this.b.height)});
                return;
            L18:
                if (NativeBannerUnityPlugin.access$500(this.c.a) == null) goto L32;
                View r5 = NativeBannerUnityPlugin.access$500(this.c.a).findViewById(CommonUtil.getResId(TradplusUnityPlugin.getActivity(), "tp_ll_nativebanner", "id"));
                View r6 = NativeBannerUnityPlugin.access$500(this.c.a).findViewById(CommonUtil.getResId(TradplusUnityPlugin.getActivity(), "tp_ll_ad_choices", "id"));
                if (r6 == null) goto L26;
                LinearLayout.LayoutParams r7 = (LinearLayout.LayoutParams) r6.getLayoutParams();
                if (NativeBannerUnityPlugin.access$000(this.c.a) != (-1)) goto L24;
                int r8 = DeviceUtils.getScreenWidth(TradplusUnityPlugin.getActivity());
            L25:
                r7.width = r8;
                r6.setLayoutParams(r7);
                goto L26
            L24:
                r8 = (int) (NativeBannerUnityPlugin.access$000(this.c.a) * this.a);
            L26:
                if (r5 == null) goto L32;
                LinearLayout.LayoutParams r9 = (LinearLayout.LayoutParams) r5.getLayoutParams();
                if (NativeBannerUnityPlugin.access$000(this.c.a) != (-1)) goto L30;
                int r10 = DeviceUtils.getScreenWidth(TradplusUnityPlugin.getActivity());
            L31:
                r9.width = r10;
                r9.height = (int) (NativeBannerUnityPlugin.access$100(this.c.a) * this.a);
                r5.setLayoutParams(r9);
                goto L32
            L30:
                r10 = (int) (NativeBannerUnityPlugin.access$000(this.c.a) * this.a);
            L32:
                TradplusUnityPlugin.UnityEvent.onNativeBannerAdLoaded.Emit(new String[]{JSON.toJSONString(this.b), String.valueOf(NativeBannerUnityPlugin.access$100(this.c.a))});
            }
        }

        a(NativeBannerUnityPlugin r1) {
            this.a = r1;
        }

        @Override // com.tradplus.ads.open.banner.BannerAdListener
        public void onAdClicked(TPAdInfo r4) {
            Log.i("NativeBannerPlugin", "onAdClicked: ");
            TradplusUnityPlugin.UnityEvent.onNativeBannerAdClicked.Emit(new String[]{JSON.toJSONString(r4)});
        }

        @Override // com.tradplus.ads.open.banner.BannerAdListener
        public void onAdClosed(TPAdInfo r4) {
            Log.i("NativeBannerPlugin", "onAdClosed: ");
            TradplusUnityPlugin.UnityEvent.onNativeBannerAdClosed.Emit(new String[]{JSON.toJSONString(r4)});
        }

        @Override // com.tradplus.ads.open.banner.BannerAdListener
        public void onAdImpression(TPAdInfo r4) {
            Log.i("NativeBannerPlugin", "onAdImpression: ");
            TradplusUnityPlugin.UnityEvent.onNativeBannerAdImpression.Emit(new String[]{JSON.toJSONString(r4)});
        }

        @Override // com.tradplus.ads.open.banner.BannerAdListener
        public void onAdLoadFailed(TPAdError r5) {
            Log.i("NativeBannerPlugin", "onAdLoadFailed: msg : " + r5.getErrorMsg());
            String r0 = this.a.mAdUnitId;
            if (r0 != null) goto L5;
            return;
        L5:
            TradplusUnityPlugin.UnityEvent.onNativeBannerAdLoadFailed.Emit(new String[]{r0, r5.getErrorMsg()});
        }

        @Override // com.tradplus.ads.open.banner.BannerAdListener
        public void onAdLoaded(TPAdInfo r4) {
            Log.i("NativeBannerPlugin", "onAdLoaded: ");
            if (NativeBannerUnityPlugin.access$000(this.a) == 0) goto L5;
        L7:
            Log.i("NativeBannerPlugin", "height :" + NativeBannerUnityPlugin.access$100(this.a));
            TradplusUnityPlugin.runSafelyOnUiThread(new RunnableC0657a(this, ScreenUtil.getScreenDensity(NativeBannerUnityPlugin.access$200(this.a)), r4));
            return;
        L5:
            if (NativeBannerUnityPlugin.access$100(this.a) != 0) goto L7;
            NativeBannerUnityPlugin.access$002(this.a, 320);
            NativeBannerUnityPlugin.access$102(this.a, 50);
            goto L7
        }

        @Override // com.tradplus.ads.open.banner.BannerAdListener
        public void onAdShowFailed(TPAdError r4, TPAdInfo r5) {
            Log.i("NativeBannerPlugin", "onAdShowFailed: ");
            TradplusUnityPlugin.UnityEvent.onNativeBannerShowFailed.Emit(new String[]{JSON.toJSONString(r5), r4.getErrorMsg()});
        }
    }

    class b implements LoadAdEveryLayerListener {
        final /* synthetic */ NativeBannerUnityPlugin a;

        b(NativeBannerUnityPlugin r1) {
            this.a = r1;
        }

        @Override // com.tradplus.ads.open.LoadAdEveryLayerListener
        public void onAdAllLoaded(boolean r4) {
            Log.i("NativeBannerPlugin", "onAdAllLoaded: isSuccess : " + r4);
            if (this.a.mAdUnitId != null) goto L5;
            return;
        L5:
            TradplusUnityPlugin.UnityEvent.onNativeBannerAdAllLoaded.Emit(new String[]{String.valueOf(r4), this.a.mAdUnitId});
        }

        @Override // com.tradplus.ads.open.LoadAdEveryLayerListener
        public void onAdIsLoading(String r3) {
            Log.i("NativeBannerPlugin", "onAdIsLoading Data : " + r3);
        }

        @Override // com.tradplus.ads.open.LoadAdEveryLayerListener
        public void onAdStartLoad(String r4) {
            Log.i("NativeBannerPlugin", "onAdStartLoad: ");
            TradplusUnityPlugin.UnityEvent.onNativeBannerAdStartLoad.Emit(new String[]{this.a.mAdUnitId});
        }

        @Override // com.tradplus.ads.open.LoadAdEveryLayerListener
        public void onBiddingEnd(TPAdInfo r4, TPAdError r5) {
            Log.i("NativeBannerPlugin", "onBiddingEnd: adError :" + r5.getErrorCode());
            TradplusUnityPlugin.UnityEvent.onNativeBannerBiddingEnd.Emit(new String[]{JSON.toJSONString(r4), r5.getErrorCode() + ""});
        }

        @Override // com.tradplus.ads.open.LoadAdEveryLayerListener
        public void onBiddingStart(TPAdInfo r4) {
            Log.i("NativeBannerPlugin", "onBiddingStart: ");
            TradplusUnityPlugin.UnityEvent.onNativeBannerBiddingStart.Emit(new String[]{JSON.toJSONString(r4)});
        }

        @Override // com.tradplus.ads.open.LoadAdEveryLayerListener
        public void oneLayerLoadFailed(TPAdError r4, TPAdInfo r5) {
            Log.i("NativeBannerPlugin", "oneLayerLoadFailed: msg : " + r4.getErrorMsg());
            TradplusUnityPlugin.UnityEvent.oneNativeBannerLayerLoadFailed.Emit(new String[]{JSON.toJSONString(r5), r4.getErrorMsg()});
        }

        @Override // com.tradplus.ads.open.LoadAdEveryLayerListener
        public void oneLayerLoadStart(TPAdInfo r4) {
            Log.i("NativeBannerPlugin", "oneLayerLoadStart: ");
            TradplusUnityPlugin.UnityEvent.oneNativeBannerLayerStartLoad.Emit(new String[]{JSON.toJSONString(r4)});
        }

        @Override // com.tradplus.ads.open.LoadAdEveryLayerListener
        public void oneLayerLoaded(TPAdInfo r4) {
            Log.i("NativeBannerPlugin", "oneLayerLoaded: ");
            TradplusUnityPlugin.UnityEvent.oneNativeBannerLayerLoaded.Emit(new String[]{JSON.toJSONString(r4)});
        }
    }

    class c implements Runnable {
        final /* synthetic */ NativeBannerUnityPlugin a;

        c(NativeBannerUnityPlugin r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (NativeBannerUnityPlugin.access$500(this.a) != null) goto L5;
            return;
        L5:
            Log.i("NativeBannerPlugin", "NativeBanner GONE");
            NativeBannerUnityPlugin.access$300(this.a).setVisibility(8);
        }
    }

    class d implements Runnable {
        final /* synthetic */ NativeBannerUnityPlugin a;

        d(NativeBannerUnityPlugin r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (NativeBannerUnityPlugin.access$500(this.a) != null) goto L5;
            return;
        L5:
            Log.i("NativeBannerPlugin", "NativeBanner VISIBLE");
            NativeBannerUnityPlugin.access$300(this.a).setVisibility(0);
        }
    }

    class e implements Runnable {
        final /* synthetic */ NativeBannerUnityPlugin a;

        e(NativeBannerUnityPlugin r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (NativeBannerUnityPlugin.access$500(this.a) != null) goto L5;
            return;
        L5:
            if (NativeBannerUnityPlugin.access$300(this.a) == null) goto L10;
            ((ViewGroup) NativeBannerUnityPlugin.access$300(this.a).getParent()).removeView(NativeBannerUnityPlugin.access$300(this.a));
            NativeBannerUnityPlugin.access$302(this.a, null);
            NativeBannerUnityPlugin.access$500(this.a).onDestroy();
            return;
        }
    }

    public NativeBannerUnityPlugin(String r1) {
        super(r1);
        this.activity = TradplusUnityPlugin.getActivity();
        this.hashMap = new HashMap();
        this.isHide = false;
        this.mBannerAdListener = new a(this);
        this.mLoadAdEveryLayerListener = new b(this);
    }

    static /* synthetic */ int access$000(NativeBannerUnityPlugin r0) {
        return r0.mWight;
    }

    static /* synthetic */ int access$002(NativeBannerUnityPlugin r0, int r1) {
        r0.mWight = r1;
        return r1;
    }

    static /* synthetic */ int access$100(NativeBannerUnityPlugin r0) {
        return r0.mHeight;
    }

    static /* synthetic */ int access$102(NativeBannerUnityPlugin r0, int r1) {
        r0.mHeight = r1;
        return r1;
    }

    static /* synthetic */ Activity access$200(NativeBannerUnityPlugin r0) {
        return r0.activity;
    }

    static /* synthetic */ RelativeLayout access$300(NativeBannerUnityPlugin r0) {
        return r0.mMainRelativeLayout;
    }

    static /* synthetic */ RelativeLayout access$302(NativeBannerUnityPlugin r0, RelativeLayout r1) {
        r0.mMainRelativeLayout = r1;
        return r1;
    }

    static /* synthetic */ int access$400(NativeBannerUnityPlugin r0) {
        return r0.mAlignment;
    }

    static /* synthetic */ TPNativeBanner access$500(NativeBannerUnityPlugin r0) {
        return r0.mTPNativeBanner;
    }

    static /* synthetic */ boolean access$600(NativeBannerUnityPlugin r0) {
        return r0.isHide;
    }

    public void createNativeBanner(int r2) {
        createNativeBanner(r2, "", "");
    }

    public void createNativeBanner(int r2, String r3) {
        createNativeBanner(r2, r3, "");
    }

    public void createNativeBanner(int r3, String r4, String r5) {
        Log.i("NativeBannerPlugin", "createNativeBanner: " + r5);
        this.mAlignment = r3;
        this.mLayoutIdByName = r5;
        if (this.mTPNativeBanner != null) goto L5;
        this.mTPNativeBanner = new TPNativeBanner(this.activity);
    L5:
        this.mTPNativeBanner.setAdListener(this.mBannerAdListener);
        this.mTPNativeBanner.setDownloadListener(this);
        this.mTPNativeBanner.setAllAdLoadListener(this.mLoadAdEveryLayerListener);
        if (this.hashMap.isEmpty() == true) goto L9;
        this.mTPNativeBanner.setCustomParams(this.hashMap);
    L9:
        if (TextUtils.isEmpty(this.mLayoutIdByName) == true) goto L11;
        this.mTPNativeBanner.setNativeAdRender(new TPNativeAdRenderImpl(this.activity, (ViewGroup) ((LayoutInflater) this.activity.getSystemService("layout_inflater")).inflate(ResourceUtils.getLayoutIdByName(this.activity, this.mLayoutIdByName), null)));
    L11:
        TPNativeBanner r6 = this.mTPNativeBanner;
        String r7 = this.mAdUnitId;
        if (TextUtils.isEmpty(r4) == false) goto L14;
        r4 = "";
    L14:
        r6.loadAd(r7, r4, 0.0f);
    }

    public void destroyNativeBanner() {
        TradplusUnityPlugin.runSafelyOnUiThread(new e(this));
    }

    public void displayNativeBanner() {
        this.isHide = false;
        TradplusUnityPlugin.runSafelyOnUiThread(new d(this));
    }

    public void entryAdScenario(String r3) {
        TPNativeBanner r0 = this.mTPNativeBanner;
        if (r0 != null) goto L5;
        return;
    L5:
        if (TextUtils.isEmpty(r3) == false) goto L7;
        r3 = "";
    L7:
        r0.entryAdScenario(r3);
    }

    public void hideNativeBanner() {
        this.isHide = true;
        TradplusUnityPlugin.runSafelyOnUiThread(new c(this));
    }

    @Override // com.tradplus.ads.open.DownloadListener
    public void onDownloadFail(TPAdInfo r9, long r10, long r12, String r14, String r15) {
        NetworkInfo r7 = new NetworkInfo(r10, r12, r14, r15);
        TradplusUnityPlugin.UnityEvent.onNativeBannerDownloadFail.Emit(new String[]{JSON.toJSONString(r9), JSON.toJSONString(r7)});
    }

    @Override // com.tradplus.ads.open.DownloadListener
    public void onDownloadFinish(TPAdInfo r9, long r10, long r12, String r14, String r15) {
        NetworkInfo r7 = new NetworkInfo(r10, r12, r14, r15);
        TradplusUnityPlugin.UnityEvent.onNativeBannerDownloadFinish.Emit(new String[]{JSON.toJSONString(r9), JSON.toJSONString(r7)});
    }

    @Override // com.tradplus.ads.open.DownloadListener
    public void onDownloadPause(TPAdInfo r9, long r10, long r12, String r14, String r15) {
        NetworkInfo r7 = new NetworkInfo(r10, r12, r14, r15);
        TradplusUnityPlugin.UnityEvent.onNativeBannerDownloadPause.Emit(new String[]{JSON.toJSONString(r9), JSON.toJSONString(r7)});
    }

    @Override // com.tradplus.ads.open.DownloadListener
    public void onDownloadStart(TPAdInfo r9, long r10, long r12, String r14, String r15) {
        NetworkInfo r7 = new NetworkInfo(r10, r12, r14, r15);
        TradplusUnityPlugin.UnityEvent.onNativeBannerDownloadStart.Emit(new String[]{JSON.toJSONString(r9), JSON.toJSONString(r7)});
    }

    @Override // com.tradplus.ads.open.DownloadListener
    public void onDownloadUpdate(TPAdInfo r8, long r9, long r11, String r13, String r14, int r15) {
        NetworkInfo r16 = new NetworkInfo(r9, r11, r13, r14);
        TradplusUnityPlugin.UnityEvent.onNativeBannerDownloadUpdate.Emit(new String[]{JSON.toJSONString(r8), JSON.toJSONString(r16)});
    }

    @Override // com.tradplus.ads.open.DownloadListener
    public void onInstalled(TPAdInfo r9, long r10, long r12, String r14, String r15) {
        NetworkInfo r7 = new NetworkInfo(r10, r12, r14, r15);
        TradplusUnityPlugin.UnityEvent.onNativeBannerInstalled.Emit(new String[]{JSON.toJSONString(r9), JSON.toJSONString(r7)});
    }

    public void reloadNativeBannerAd() {
    }

    public void setCustomParams(String r3) {
        Log.i("NativeBannerPlugin", "setCustomParams: map" + r3);
    L7:
        e = move-exception;
        e.printStackTrace();
        return;
    L4:
        if (TextUtils.isEmpty(r3) == true) goto L12;
        this.hashMap = (HashMap) JSON.parseObject(r3, HashMap.class);     // Catch: Exception -> L7
        return;
    }

    public void setNativeBannerSize(int r3, int r4) {
        Log.i("NativeBannerPlugin", "setSize: width :" + r3 + ", height :" + r4);
        this.mWight = r3;
        this.mHeight = r4;
    }
}
