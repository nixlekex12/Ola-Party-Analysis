package com.tradplus.ads.unity;

import android.app.Activity;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.tradplus.ads.base.bean.TPAdError;
import com.tradplus.ads.base.bean.TPAdInfo;
import com.tradplus.ads.base.bean.TPBaseAd;
import com.tradplus.ads.common.serialization.JSON;
import com.tradplus.ads.common.util.ResourceUtils;
import com.tradplus.ads.common.util.ScreenUtil;
import com.tradplus.ads.open.DownloadListener;
import com.tradplus.ads.open.LoadAdEveryLayerListener;
import com.tradplus.ads.open.nativead.NativeAdListener;
import com.tradplus.ads.open.nativead.TPNative;
import java.util.HashMap;

/* JADX INFO: loaded from: classes4.dex */
public class NativeUnityPlguin extends TradplusUnityPlugin implements DownloadListener {
    private Activity activity;
    private HashMap<String, Object> hashMap;
    private String mAdSceneId;
    private int mHeight;
    private LoadAdEveryLayerListener mLayerListener;
    private View mNaitveView;
    private RelativeLayout mRelativeLayout;
    private TPNative mTPNative;
    private int mWight;

    class a extends NativeAdListener {
        final /* synthetic */ int a;
        final /* synthetic */ int b;
        final /* synthetic */ NativeUnityPlguin c;

        /* JADX INFO: renamed from: com.tradplus.ads.unity.NativeUnityPlguin$a$a, reason: collision with other inner class name */
        class RunnableC0658a implements Runnable {
            final /* synthetic */ int a;
            final /* synthetic */ int b;
            final /* synthetic */ a c;

            RunnableC0658a(a r1, int r2, int r3) {
                this.c = r1;
                this.a = r2;
                this.b = r3;
            }

            @Override // java.lang.Runnable
            public void run() {
                float r0 = ScreenUtil.getScreenDensity(NativeUnityPlguin.access$200(this.c.c));
                NativeUnityPlguin r1 = this.c.c;
                NativeUnityPlguin.access$302(r1, ScreenUtil.prepLayout(0, NativeUnityPlguin.access$300(r1), TradplusUnityPlugin.getActivity()));
                NativeUnityPlguin.access$200(this.c.c).addContentView(NativeUnityPlguin.access$300(this.c.c), new ViewGroup.LayoutParams(-1, -1));
                FrameLayout r2 = new FrameLayout(NativeUnityPlguin.access$200(this.c.c));
                r2.setLayoutParams(new RelativeLayout.LayoutParams((int) (this.a * r0), (int) (this.b * r0)));
                r2.setX(this.c.a);
                r2.setY(this.c.b);
                NativeUnityPlguin.access$300(this.c.c).addView(r2);
                NativeUnityPlguin.access$300(this.c.c).setVisibility(0);
                if (NativeUnityPlguin.access$400(this.c.c) == null) goto L10;
                TPNative r3 = NativeUnityPlguin.access$400(this.c.c);
                int r4 = ResourceUtils.getLayoutIdByName(NativeUnityPlguin.access$200(this.c.c), "tp_native_ad_list_item");
                if (TextUtils.isEmpty(NativeUnityPlguin.access$500(this.c.c)) == false) goto L7;
                String r5 = "";
            L8:
                r3.showAd(r2, r4, r5);
                return;
            L7:
                r5 = NativeUnityPlguin.access$500(this.c.c);
                goto L8
            }
        }

        a(NativeUnityPlguin r1, int r2, int r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.tradplus.ads.open.nativead.NativeAdListener
        public void onAdClicked(TPAdInfo r4) {
            TradplusUnityPlugin.UnityEvent.onNativeAdClicked.Emit(new String[]{JSON.toJSONString(r4)});
        }

        @Override // com.tradplus.ads.open.nativead.NativeAdListener
        public void onAdClosed(TPAdInfo r4) {
            Log.i("NativeUnityPlguin", "onAdClosed: ");
            TradplusUnityPlugin.UnityEvent.onNativeAdClosed.Emit(new String[]{JSON.toJSONString(r4)});
        }

        @Override // com.tradplus.ads.open.nativead.NativeAdListener
        public void onAdImpression(TPAdInfo r4) {
            TradplusUnityPlugin.UnityEvent.onNativeAdImpression.Emit(new String[]{JSON.toJSONString(r4)});
        }

        @Override // com.tradplus.ads.open.nativead.NativeAdListener
        public void onAdLoadFailed(TPAdError r5) {
            Log.i("NativeUnityPlguin", "onAdLoadFailed: msg :" + r5.getErrorMsg());
            String r0 = this.c.mAdUnitId;
            if (r0 != null) goto L5;
            return;
        L5:
            TradplusUnityPlugin.UnityEvent.onNativeAdLoadFailed.Emit(new String[]{r0, r5.getErrorMsg()});
        }

        @Override // com.tradplus.ads.open.nativead.NativeAdListener
        public void onAdLoaded(TPAdInfo r6, TPBaseAd r7) {
            String r8 = r6.adSourceName;
            if (r8 != null) goto L5;
            return;
        L5:
            int r3 = 320;
            if (r8.equals("DisplayIO JSTag") == false) goto L8;
        L18:
            int r9 = 250;
            TradplusUnityPlugin.UnityEvent.onNativeAdLoaded.Emit(new String[]{JSON.toJSONString(r6), String.valueOf(250)});
        L19:
            Log.i("NativeUnityPlguin", "onAdLoaded XY: height :" + r9 + " ,width :" + r3);
            TradplusUnityPlugin.runSafelyOnUiThread(new RunnableC0658a(this, r3, r9));
            return;
        L8:
            if (r6.adSourceName.equals("PubNative JSTag") == true) goto L18;
            if (NativeUnityPlguin.access$000(this.c) != 0) goto L13;
        L16:
            r9 = 340;
        L17:
            TradplusUnityPlugin.UnityEvent.onNativeAdLoaded.Emit(new String[]{JSON.toJSONString(r6), String.valueOf(r9)});
            goto L19
        L13:
            if (NativeUnityPlguin.access$100(this.c) == 0) goto L16;
            r9 = NativeUnityPlguin.access$100(this.c);
            r3 = NativeUnityPlguin.access$000(this.c);
            goto L17
        }

        @Override // com.tradplus.ads.open.nativead.NativeAdListener
        public void onAdShowFailed(TPAdError r4, TPAdInfo r5) {
            Log.i("NativeUnityPlguin", "onAdShowFailed: ");
            TradplusUnityPlugin.UnityEvent.onNativeAdShowFailed.Emit(new String[]{JSON.toJSONString(r5), r4.getErrorMsg()});
        }

        @Override // com.tradplus.ads.open.nativead.NativeAdListener
        public void onAdVideoEnd(TPAdInfo r4) {
            Log.i("NativeUnityPlguin", "onAdVideoEnd: ");
            TradplusUnityPlugin.UnityEvent.onNativeAdVideoPlayEnd.Emit(new String[]{JSON.toJSONString(r4)});
        }

        @Override // com.tradplus.ads.open.nativead.NativeAdListener
        public void onAdVideoStart(TPAdInfo r4) {
            Log.i("NativeUnityPlguin", "onAdVideoStart: ");
            TradplusUnityPlugin.UnityEvent.onNativeAdVideoPlayStart.Emit(new String[]{JSON.toJSONString(r4)});
        }
    }

    class b extends NativeAdListener {
        final /* synthetic */ int a;
        final /* synthetic */ NativeUnityPlguin b;

        class a implements Runnable {
            final /* synthetic */ int a;
            final /* synthetic */ int b;
            final /* synthetic */ b c;

            a(b r1, int r2, int r3) {
                this.c = r1;
                this.a = r2;
                this.b = r3;
            }

            @Override // java.lang.Runnable
            public void run() {
                float r0 = ScreenUtil.getScreenDensity(NativeUnityPlguin.access$200(this.c.b));
                b r1 = this.c;
                NativeUnityPlguin r2 = r1.b;
                NativeUnityPlguin.access$302(r2, ScreenUtil.prepLayout(r1.a, NativeUnityPlguin.access$300(r2), NativeUnityPlguin.access$200(this.c.b)));
                NativeUnityPlguin.access$200(this.c.b).addContentView(NativeUnityPlguin.access$300(this.c.b), new ViewGroup.LayoutParams(-1, -1));
                FrameLayout r3 = new FrameLayout(NativeUnityPlguin.access$200(this.c.b));
                r3.setLayoutParams(new RelativeLayout.LayoutParams((int) (this.a * r0), (int) (this.b * r0)));
                Log.i("NativeUnityPlguin", "onAdLoaded: width : " + (this.a * r0) + ", height :" + (this.b * r0));
                NativeUnityPlguin.access$300(this.c.b).addView(r3);
                NativeUnityPlguin.access$300(this.c.b).setVisibility(0);
                if (NativeUnityPlguin.access$400(this.c.b) == null) goto L10;
                TPNative r4 = NativeUnityPlguin.access$400(this.c.b);
                int r5 = ResourceUtils.getLayoutIdByName(NativeUnityPlguin.access$200(this.c.b), "tp_native_ad_list_item");
                if (TextUtils.isEmpty(NativeUnityPlguin.access$500(this.c.b)) == false) goto L7;
                String r6 = "";
            L8:
                r4.showAd(r3, r5, r6);
                return;
            L7:
                r6 = NativeUnityPlguin.access$500(this.c.b);
                goto L8
            }
        }

        b(NativeUnityPlguin r1, int r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.tradplus.ads.open.nativead.NativeAdListener
        public void onAdClicked(TPAdInfo r4) {
            TradplusUnityPlugin.UnityEvent.onNativeAdClicked.Emit(new String[]{JSON.toJSONString(r4)});
        }

        @Override // com.tradplus.ads.open.nativead.NativeAdListener
        public void onAdClosed(TPAdInfo r4) {
            Log.i("NativeUnityPlguin", "onAdClosed: ");
            TradplusUnityPlugin.UnityEvent.onNativeAdClosed.Emit(new String[]{JSON.toJSONString(r4)});
        }

        @Override // com.tradplus.ads.open.nativead.NativeAdListener
        public void onAdImpression(TPAdInfo r4) {
            TradplusUnityPlugin.UnityEvent.onNativeAdImpression.Emit(new String[]{JSON.toJSONString(r4)});
        }

        @Override // com.tradplus.ads.open.nativead.NativeAdListener
        public void onAdLoadFailed(TPAdError r5) {
            Log.i("NativeUnityPlguin", "onAdLoadFailed: ");
            String r0 = this.b.mAdUnitId;
            if (r0 != null) goto L5;
            return;
        L5:
            TradplusUnityPlugin.UnityEvent.onNativeAdLoadFailed.Emit(new String[]{r0, r5.getErrorMsg()});
        }

        @Override // com.tradplus.ads.open.nativead.NativeAdListener
        public void onAdLoaded(TPAdInfo r6, TPBaseAd r7) {
            String r8 = r6.adSourceName;
            if (r8 != null) goto L5;
            return;
        L5:
            int r3 = 320;
            if (r8.equals("DisplayIO JSTag") == false) goto L8;
        L18:
            int r9 = 250;
            TradplusUnityPlugin.UnityEvent.onNativeAdLoaded.Emit(new String[]{JSON.toJSONString(r6), String.valueOf(250)});
        L19:
            Log.i("NativeUnityPlguin", "onAdLoaded alignment: height :" + r9 + " ,width :" + r3);
            TradplusUnityPlugin.runSafelyOnUiThread(new a(this, r3, r9));
            return;
        L8:
            if (r6.adSourceName.equals("PubNative JSTag") == true) goto L18;
            if (NativeUnityPlguin.access$000(this.b) != 0) goto L13;
        L16:
            r9 = 340;
        L17:
            TradplusUnityPlugin.UnityEvent.onNativeAdLoaded.Emit(new String[]{JSON.toJSONString(r6), String.valueOf(r9)});
            goto L19
        L13:
            if (NativeUnityPlguin.access$100(this.b) == 0) goto L16;
            r9 = NativeUnityPlguin.access$100(this.b);
            r3 = NativeUnityPlguin.access$000(this.b);
            goto L17
        }

        @Override // com.tradplus.ads.open.nativead.NativeAdListener
        public void onAdShowFailed(TPAdError r4, TPAdInfo r5) {
            Log.i("NativeUnityPlguin", "onAdShowFailed: ");
            TradplusUnityPlugin.UnityEvent.onNativeAdShowFailed.Emit(new String[]{JSON.toJSONString(r5), r4.getErrorMsg()});
        }

        @Override // com.tradplus.ads.open.nativead.NativeAdListener
        public void onAdVideoEnd(TPAdInfo r4) {
            Log.i("NativeUnityPlguin", "onAdVideoEnd: ");
            TradplusUnityPlugin.UnityEvent.onNativeAdVideoPlayEnd.Emit(new String[]{JSON.toJSONString(r4)});
        }

        @Override // com.tradplus.ads.open.nativead.NativeAdListener
        public void onAdVideoStart(TPAdInfo r4) {
            Log.i("NativeUnityPlguin", "onAdVideoStart: ");
            TradplusUnityPlugin.UnityEvent.onNativeAdVideoPlayStart.Emit(new String[]{JSON.toJSONString(r4)});
        }
    }

    class c implements Runnable {
        final /* synthetic */ boolean a;
        final /* synthetic */ NativeUnityPlguin b;

        c(NativeUnityPlguin r1, boolean r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.a == false) goto L5;
            RelativeLayout r0 = NativeUnityPlguin.access$300(this.b);
            int r1 = 8;
        L6:
            r0.setVisibility(r1);
            return;
        L5:
            r0 = NativeUnityPlguin.access$300(this.b);
            r1 = 0;
            goto L6
        }
    }

    class d implements Runnable {
        final /* synthetic */ NativeUnityPlguin a;

        d(NativeUnityPlguin r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (NativeUnityPlguin.access$400(this.a) != null) goto L5;
            return;
        L5:
            if (NativeUnityPlguin.access$300(this.a) == null) goto L10;
            NativeUnityPlguin.access$300(this.a).removeAllViews();
            NativeUnityPlguin.access$300(this.a).setVisibility(8);
            NativeUnityPlguin.access$400(this.a).onDestroy();
            NativeUnityPlguin.access$402(this.a, null);
            return;
        }
    }

    class e implements LoadAdEveryLayerListener {
        final /* synthetic */ NativeUnityPlguin a;

        e(NativeUnityPlguin r1) {
            this.a = r1;
        }

        @Override // com.tradplus.ads.open.LoadAdEveryLayerListener
        public void onAdAllLoaded(boolean r4) {
            Log.i("NativeUnityPlguin", "onAdAllLoaded: isSuccess :" + r4);
            if (this.a.mAdUnitId != null) goto L5;
            return;
        L5:
            TradplusUnityPlugin.UnityEvent.onNativeAdAllLoaded.Emit(new String[]{String.valueOf(r4), this.a.mAdUnitId});
        }

        @Override // com.tradplus.ads.open.LoadAdEveryLayerListener
        public void onAdIsLoading(String r3) {
            Log.i("NativeUnityPlguin", "onAdIsLoading Data : " + r3);
        }

        @Override // com.tradplus.ads.open.LoadAdEveryLayerListener
        public void onAdStartLoad(String r4) {
            Log.i("NativeUnityPlguin", "onAdStartLoad: ");
            TradplusUnityPlugin.UnityEvent.onNativeAdStartLoad.Emit(new String[]{this.a.mAdUnitId});
        }

        @Override // com.tradplus.ads.open.LoadAdEveryLayerListener
        public void onBiddingEnd(TPAdInfo r4, TPAdError r5) {
            Log.i("NativeUnityPlguin", "onBiddingEnd: adError :" + r5.getErrorCode());
            TradplusUnityPlugin.UnityEvent.onNativeBiddingEnd.Emit(new String[]{JSON.toJSONString(r4), r5.getErrorCode() + ""});
        }

        @Override // com.tradplus.ads.open.LoadAdEveryLayerListener
        public void onBiddingStart(TPAdInfo r4) {
            Log.i("NativeUnityPlguin", "onBiddingStart: ");
            TradplusUnityPlugin.UnityEvent.onNativeBiddingStart.Emit(new String[]{JSON.toJSONString(r4)});
        }

        @Override // com.tradplus.ads.open.LoadAdEveryLayerListener
        public void oneLayerLoadFailed(TPAdError r4, TPAdInfo r5) {
            Log.i("NativeUnityPlguin", "oneLayerLoadFailed: msg :" + r4.getErrorMsg());
            TradplusUnityPlugin.UnityEvent.oneNativeLayerLoadFailed.Emit(new String[]{JSON.toJSONString(r5), r4.getErrorMsg()});
        }

        @Override // com.tradplus.ads.open.LoadAdEveryLayerListener
        public void oneLayerLoadStart(TPAdInfo r4) {
            Log.i("NativeUnityPlguin", "oneLayerLoadStart: ");
            TradplusUnityPlugin.UnityEvent.oneNativeLayerStartLoad.Emit(new String[]{JSON.toJSONString(r4)});
        }

        @Override // com.tradplus.ads.open.LoadAdEveryLayerListener
        public void oneLayerLoaded(TPAdInfo r4) {
            Log.i("NativeUnityPlguin", "oneLayerLoaded: ");
            TradplusUnityPlugin.UnityEvent.oneNativeLayerLoaded.Emit(new String[]{JSON.toJSONString(r4)});
        }
    }

    public NativeUnityPlguin(String r1) {
        super(r1);
        this.activity = TradplusUnityPlugin.getActivity();
        this.hashMap = new HashMap();
        this.mLayerListener = new e(this);
    }

    static /* synthetic */ int access$000(NativeUnityPlguin r0) {
        return r0.mWight;
    }

    static /* synthetic */ int access$100(NativeUnityPlguin r0) {
        return r0.mHeight;
    }

    static /* synthetic */ Activity access$200(NativeUnityPlguin r0) {
        return r0.activity;
    }

    static /* synthetic */ RelativeLayout access$300(NativeUnityPlguin r0) {
        return r0.mRelativeLayout;
    }

    static /* synthetic */ RelativeLayout access$302(NativeUnityPlguin r0, RelativeLayout r1) {
        r0.mRelativeLayout = r1;
        return r1;
    }

    static /* synthetic */ TPNative access$400(NativeUnityPlguin r0) {
        return r0.mTPNative;
    }

    static /* synthetic */ TPNative access$402(NativeUnityPlguin r0, TPNative r1) {
        r0.mTPNative = r1;
        return r1;
    }

    static /* synthetic */ String access$500(NativeUnityPlguin r0) {
        return r0.mAdSceneId;
    }

    public void createNative(int r3, int r4, String r5) {
        if (this.mTPNative != null) goto L5;
        this.mTPNative = new TPNative(this.activity, this.mAdUnitId);
    L5:
        this.mTPNative.setAdListener(new a(this, r3, r4));
        this.mTPNative.setAllAdLoadListener(this.mLayerListener);
        this.mTPNative.setDownloadListener(this);
        if (this.hashMap.isEmpty() == true) goto L8;
        this.mTPNative.setCustomParams(this.hashMap);
    L8:
        this.mTPNative.loadAd();
    }

    public void createNative(int r3, String r4) {
        if (this.mTPNative != null) goto L5;
        this.mTPNative = new TPNative(TradplusUnityPlugin.getActivity(), this.mAdUnitId);
    L5:
        this.mTPNative.setAdListener(new b(this, r3));
        this.mTPNative.setAllAdLoadListener(this.mLayerListener);
        this.mTPNative.setDownloadListener(this);
        if (this.hashMap.isEmpty() == true) goto L8;
        this.mTPNative.setCustomParams(this.hashMap);
    L8:
        this.mTPNative.loadAd();
    }

    public void destroyNative() {
        TradplusUnityPlugin.runSafelyOnUiThread(new d(this));
    }

    public void entryAdScenario(String r2) {
        if (TextUtils.isEmpty(r2) == true) goto L5;
        this.mAdSceneId = r2;
    L5:
        TPNative r0 = this.mTPNative;
        if (r0 == null) goto L9;
        r0.entryAdScenario(r2);
        return;
    }

    public void hideNative(boolean r2) {
        if (this.mTPNative != null) goto L5;
        return;
    L5:
        TradplusUnityPlugin.runSafelyOnUiThread(new c(this, r2));
    }

    @Override // com.tradplus.ads.open.DownloadListener
    public void onDownloadFail(TPAdInfo r9, long r10, long r12, String r14, String r15) {
        NetworkInfo r7 = new NetworkInfo(r10, r12, r14, r15);
        TradplusUnityPlugin.UnityEvent.onNativeDownloadFail.Emit(new String[]{JSON.toJSONString(r9), JSON.toJSONString(r7)});
    }

    @Override // com.tradplus.ads.open.DownloadListener
    public void onDownloadFinish(TPAdInfo r9, long r10, long r12, String r14, String r15) {
        NetworkInfo r7 = new NetworkInfo(r10, r12, r14, r15);
        TradplusUnityPlugin.UnityEvent.onNativeDownloadFinish.Emit(new String[]{JSON.toJSONString(r9), JSON.toJSONString(r7)});
    }

    @Override // com.tradplus.ads.open.DownloadListener
    public void onDownloadPause(TPAdInfo r9, long r10, long r12, String r14, String r15) {
        NetworkInfo r7 = new NetworkInfo(r10, r12, r14, r15);
        TradplusUnityPlugin.UnityEvent.onNativeDownloadPause.Emit(new String[]{JSON.toJSONString(r9), JSON.toJSONString(r7)});
    }

    @Override // com.tradplus.ads.open.DownloadListener
    public void onDownloadStart(TPAdInfo r9, long r10, long r12, String r14, String r15) {
        NetworkInfo r7 = new NetworkInfo(r10, r12, r14, r15);
        TradplusUnityPlugin.UnityEvent.onNativeDownloadStart.Emit(new String[]{JSON.toJSONString(r9), JSON.toJSONString(r7)});
    }

    @Override // com.tradplus.ads.open.DownloadListener
    public void onDownloadUpdate(TPAdInfo r10, long r11, long r13, String r15, String r16, int r17) {
        NetworkInfo r8 = new NetworkInfo(r11, r13, r15, r16, r17);
        TradplusUnityPlugin.UnityEvent.onNativeDownloadUpdate.Emit(new String[]{JSON.toJSONString(r10), JSON.toJSONString(r8)});
    }

    @Override // com.tradplus.ads.open.DownloadListener
    public void onInstalled(TPAdInfo r9, long r10, long r12, String r14, String r15) {
        NetworkInfo r7 = new NetworkInfo(r10, r12, r14, r15);
        TradplusUnityPlugin.UnityEvent.onNativeInstalled.Emit(new String[]{JSON.toJSONString(r9), JSON.toJSONString(r7)});
    }

    public void reloadNativeAd() {
        TPNative r0 = this.mTPNative;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.reloadAd();
    }

    public void setCustomParams(String r3) {
        Log.i("NativeUnityPlguin", "setCustomParams: map" + r3);
    L7:
        e = move-exception;
        e.printStackTrace();
        return;
    L4:
        if (TextUtils.isEmpty(r3) == true) goto L12;
        this.hashMap = (HashMap) JSON.parseObject(r3, HashMap.class);     // Catch: Exception -> L7
        return;
    }

    public void setSize(int r4, int r5) {
        Log.i("NativeUnityPlguin", "setSize: width :" + r4 + ", height :" + r5);
        if (this.mTPNative != null) goto L5;
        this.mTPNative = new TPNative(this.activity, this.mAdUnitId);
    L5:
        this.mWight = r4;
        this.mHeight = r5;
        this.mTPNative.setAdSize(r4, r5);
    }
}
