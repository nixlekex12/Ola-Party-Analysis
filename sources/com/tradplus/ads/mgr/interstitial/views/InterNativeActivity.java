package com.tradplus.ads.mgr.interstitial.views;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Outline;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.widget.FrameLayout;
import com.tradplus.ads.base.GlobalTradPlus;
import com.tradplus.ads.base.adapter.TPBaseAdapter;
import com.tradplus.ads.base.bean.TPBaseAd;
import com.tradplus.ads.base.common.TPTaskManager;
import com.tradplus.ads.base.util.PrivacyDataInfo;
import com.tradplus.ads.common.util.CustomLogUtils;
import com.tradplus.ads.common.util.DeviceUtils;
import com.tradplus.ads.common.util.ResourceUtils;
import com.tradplus.ads.core.cache.AdCache;
import com.tradplus.ads.core.track.LoadLifecycleCallback;
import com.tradplus.ads.core.track.ShowAdListener;
import com.tradplus.ads.mgr.interstitial.InterNativeMgr;
import com.tradplus.ads.mgr.nativead.TPNativeAdRenderImpl;
import com.tradplus.ads.open.nativead.TPNativeAdRender;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class InterNativeActivity extends Activity {
    private ViewGroup a;
    private int b;
    private int c;
    private String d;

    class a extends ViewOutlineProvider {
        final /* synthetic */ Context a;
        final /* synthetic */ InterNativeActivity b;

        a(InterNativeActivity r1, Context r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View r7, Outline r8) {
            r8.setRoundRect(0, 0, r7.getWidth(), r7.getHeight(), DeviceUtils.dip2px(this.a, 16.0f));
        }
    }

    class b implements Runnable {
        final /* synthetic */ View a;
        final /* synthetic */ LoadLifecycleCallback b;
        final /* synthetic */ TPBaseAdapter c;
        final /* synthetic */ String d;
        final /* synthetic */ InterNativeActivity e;

        class a implements View.OnClickListener {
            final /* synthetic */ b a;

            a(b r1) {
                this.a = r1;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View r3) {
                b r4 = this.a;
                LoadLifecycleCallback r0 = r4.b;
                if (r0 == null) goto L5;
                r0.videoEnd(r4.c, r4.d);
            L5:
                this.a.e.finish();
            }
        }

        b(InterNativeActivity r1, View r2, LoadLifecycleCallback r3, TPBaseAdapter r4, String r5) {
            this.e = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
        }

        @Override // java.lang.Runnable
        public void run() {
            View r0 = this.a;
            if (r0 == null) goto L5;
            r0.setVisibility(0);
            this.a.setOnClickListener(new a(this));
            return;
        L5:
            LoadLifecycleCallback r1 = this.b;
            if (r1 == null) goto L8;
            r1.videoEnd(this.c, this.d);
        L8:
            this.e.finish();
        }
    }

    class c extends ViewOutlineProvider {
        final /* synthetic */ Context a;
        final /* synthetic */ InterNativeActivity b;

        c(InterNativeActivity r1, Context r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View r7, Outline r8) {
            r8.setRoundRect(0, 0, r7.getWidth(), r7.getHeight(), DeviceUtils.dip2px(this.a, 8.0f));
        }
    }

    public InterNativeActivity() {
    }

    private int a() {
        DisplayMetrics r0 = getResources().getDisplayMetrics();
        int r1 = r0.widthPixels;
        this.b = r1;
        int r2 = r0.heightPixels;
        this.c = r2;
        if (r1 <= r2) goto L6;
        setRequestedOrientation(6);
        return 2;
    L6:
        setRequestedOrientation(1);
        return 1;
    }

    private void a(Context r4, ViewGroup r5) {
        r5.findViewById(ResourceUtils.getViewIdByName(r4, "tp_mopub_native_main_image")).setLayoutParams(new ViewGroup.LayoutParams(-1, DeviceUtils.dip2px(r4, 220.0f)));     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        th.printStackTrace();
    }

    private void a(View r8, LoadLifecycleCallback r9, TPBaseAdapter r10, String r11) {
        b r6 = new b(this, r8, r9, r10, r11);
        TPTaskManager.getInstance().runOnMainThreadDelayed(r6, 3000);
    }

    private void a(TPBaseAd r3, View r4, TPNativeAdRender r5) {
        if (r5.getCallToActionView() == null) goto L6;
        r5.getCallToActionView().setTag("tp_action");
    L6:
        if (r5.getIconView() == null) goto L9;
        r5.getIconView().setTag("tp_icon");
    L9:
        if (r5.getImageView() == null) goto L12;
        r5.getImageView().setTag("tp_image");
    L12:
        if (r5.getTitleView() == null) goto L15;
        r5.getTitleView().setTag("tp_title");
    L15:
        if (r5.getSubTitleView() == null) goto L18;
        r5.getSubTitleView().setTag("tp_subtitle");
    L18:
        if (r5.getAdChoicesContainer() == null) goto L21;
        r5.getAdChoicesContainer().setTag("tp_adchoices");
    L21:
        if (r5.getAdChoiceView() == null) goto L23;
        r5.getAdChoiceView().setTag("tp_adchoices_image");
    L23:
        if (r4 == null) goto L26;
        r3.registerClickView((ViewGroup) r4, r5.getClickViews());
        return;
    }

    private void b() {
        getWindow().getDecorView().setSystemUiVisibility(4102);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        th.printStackTrace();
    }

    private void b(Context r3, ViewGroup r4) {
        View r5 = r4.findViewById(ResourceUtils.getViewIdByName(r3, "tp_native_icon_image"));     // Catch: Throwable -> L7
        if (PrivacyDataInfo.getInstance().getOSVersion() < 21) goto L12;
        if (r5 == null) goto L13;
        r5.setOutlineProvider(new c(this, r3));     // Catch: Throwable -> L7
        r5.setClipToOutline(true);     // Catch: Throwable -> L7
        return;
    L13:
        return;
    L12:
        return;
    L7:
        th = move-exception;
        th.printStackTrace();
        CustomLogUtils.getInstance().log(CustomLogUtils.TradPlusLog.SHOW_ACTION, this.d + " layout inflate exception");
    }

    private void c() {
        Context r2 = GlobalTradPlus.getInstance().getContext();
        int r3 = a();
        this.d = getIntent().getStringExtra("adUnitId");
        InterNativeInfo r4 = InterNativeMgr.getInstance().getAdUnitId(this.d);
        if (r4 != null) goto L6;
        finish();
        return;
    L6:
        AdCache r5 = r4.getAdCache();
        if (r5 != null) goto L10;
        finish();
        return;
    L10:
        TPBaseAdapter r6 = r4.getAdapter();
        String r7 = r4.getAdSceneId();
        int r8 = r4.getFullScreen();
        LoadLifecycleCallback r9 = r4.getCallback();
        TPBaseAd r10 = r5.getAdObj();
        r10.setAdShowListener(new ShowAdListener(r9, r6, r7));
        LayoutInflater r11 = (LayoutInflater) getSystemService("layout_inflater");
        ViewGroup r12 = null;
        if (r8 == 1) goto L17;
        if (r3 != 1) goto L15;
        this.a = (ViewGroup) findViewById(ResourceUtils.getViewIdByName(this, "tp_ad_container_half"));     // Catch: Throwable -> L54
        int r0 = ResourceUtils.getLayoutIdByName(this, "tp_internative_half_ad");     // Catch: Throwable -> L54
    L16:
        ViewGroup r1 = (ViewGroup) r11.inflate(r0, null);     // Catch: Throwable -> L54
        c(r2, r1);     // Catch: Throwable -> L54
        String r13 = "initView: container half";
    L31:
        Log.i("NativeInterstital", r13);     // Catch: Throwable -> L54
        this.a.setVisibility(0);     // Catch: Throwable -> L54
        r10.beforeRender(this.a);     // Catch: Throwable -> L54
        b(r2, r1);     // Catch: Throwable -> L54
        View r14 = r1.findViewById(ResourceUtils.getViewIdByName(r2, "tp_icon_close"));     // Catch: Throwable -> L54
        TPNativeAdRenderImpl r15 = new TPNativeAdRenderImpl(this, r1);     // Catch: Throwable -> L54
    L37:
        th = move-exception;
        th.printStackTrace();
    L39:
        if (r12 != null) goto L42;
        r9.showAdEnd(r5, r7, "102", "layout view is null");
        CustomLogUtils.getInstance().log(CustomLogUtils.TradPlusLog.SHOW_ACTION, this.d + " layout view is null");
        finish();
        return;
    L42:
        this.a.removeAllViews();
        if (r12.getParent() == null) goto L45;
        ((ViewGroup) r12.getParent()).removeView(r12);
    L45:
        FrameLayout.LayoutParams r16 = new FrameLayout.LayoutParams(-1, -1);
        r16.gravity = 17;
        ViewGroup r17 = r10.getCustomAdContainer();
        if (r17 != null) goto L48;
        this.a.addView(r12, r16);
    L52:
        r10.registerClickAfterRender(this.a, r15.getClickViews());
        a(r14, r9, r6, r7);
        return;
    L48:
        if (r17.getParent() == null) goto L50;
        ((ViewGroup) r17.getParent()).removeView(r17);
    L50:
        r17.addView(r12, r16);
        this.a.addView(r17);
        goto L52
    L33:
        if (r10.getNativeAdType() != 0) goto L35;
        r12 = r15.renderAdView(r10.getTPNativeView());     // Catch: Throwable -> L37
        a(r10, r12, r15);     // Catch: Throwable -> L37
    L59:
        goto L39
    L35:
        Log.i("NativeInterstital", "NativeAdType: not normal native type.");     // Catch: Throwable -> L37
        goto L59
    L15:
        this.a = (ViewGroup) findViewById(ResourceUtils.getViewIdByName(this, "tp_ad_container_half_landscape"));     // Catch: Throwable -> L54
        r0 = ResourceUtils.getLayoutIdByName(this, "tp_internative_landscape_half_ad");     // Catch: Throwable -> L54
        goto L16
    L17:
        if (r3 != 1) goto L20;
        int r18 = ResourceUtils.getLayoutIdByName(this, "tp_internative_full_ad");     // Catch: Throwable -> L54
    L21:
        ViewGroup r19 = (ViewGroup) r11.inflate(r18, null);     // Catch: Throwable -> L54
        Map<String, Object> r20 = r6.getNetworkhashMap();     // Catch: Throwable -> L54
        if (r20 != null) goto L24;
    L30:
        this.a = (ViewGroup) findViewById(ResourceUtils.getViewIdByName(this, "tp_ad_container"));     // Catch: Throwable -> L54
        r13 = "initView: container full";
        r1 = r19;
        goto L31
    L24:
        if (r20.containsKey("native_need_hight") == false) goto L30;
        Object r21 = r20.get("native_need_hight");     // Catch: Throwable -> L54
        if ((r21 instanceof Boolean) == false) goto L30;
        if (((Boolean) r21).booleanValue() == false) goto L30;
        a(r2, r19);     // Catch: Throwable -> L54
        goto L30
    L20:
        r18 = ResourceUtils.getLayoutIdByName(this, "tp_internative_landscape_full_ad");     // Catch: Throwable -> L54
    L54:
        th = move-exception;
        th.printStackTrace();
        CustomLogUtils.getInstance().log(CustomLogUtils.TradPlusLog.SHOW_ACTION, this.d + " layout inflate exception");
        finish();
    }

    private void c(Context r3, ViewGroup r4) {
        View r5 = r4.findViewById(ResourceUtils.getViewIdByName(r3, "tp_ad_layout_ly"));     // Catch: Throwable -> L7
        if (PrivacyDataInfo.getInstance().getOSVersion() < 21) goto L12;
        if (r5 == null) goto L13;
        r5.setOutlineProvider(new a(this, r3));     // Catch: Throwable -> L7
        r5.setClipToOutline(true);     // Catch: Throwable -> L7
        return;
    L13:
        return;
    L12:
        return;
    L7:
        th = move-exception;
        th.printStackTrace();
        CustomLogUtils.getInstance().log(CustomLogUtils.TradPlusLog.SHOW_ACTION, this.d + " layout inflate exception");
    }

    public static void start(String r3) {
        Intent r0 = new Intent(GlobalTradPlus.getInstance().getContext(), InterNativeActivity.class);
        r0.putExtra("adUnitId", r3);
        r0.addFlags(268435456);
        GlobalTradPlus.getInstance().getContext().startActivity(r0);
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle r1) {
        super.onCreate(r1);
        b();
        setContentView(ResourceUtils.getLayoutIdByName(this, "tp_native_interstitial_layout"));
        c();
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        ViewGroup r0 = this.a;
        if (r0 == null) goto L5;
        r0.removeAllViews();
    L5:
        InterNativeMgr.getInstance().unRegister(this.d);
        super.onDestroy();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int r2, KeyEvent r3) {
        if (4 != r2) goto L7;
        return true;
    L7:
        return super.onKeyDown(r2, r3);
    }
}
