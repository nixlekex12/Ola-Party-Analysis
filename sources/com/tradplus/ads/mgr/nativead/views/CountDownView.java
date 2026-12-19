package com.tradplus.ads.mgr.nativead.views;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tradplus.ads.base.bean.TPBaseAd;
import com.tradplus.ads.base.config.ConfigLoadManager;
import com.tradplus.ads.base.network.response.ConfigResponse;
import com.tradplus.ads.base.util.PrivacyDataInfo;
import com.tradplus.ads.common.util.ResourceUtils;
import com.tradplus.ads.core.cache.AdCache;
import com.tradplus.ads.core.track.LoadLifecycleCallback;

/* JADX INFO: loaded from: classes4.dex */
public class CountDownView extends RelativeLayout {
    private Handler a;
    private LinearLayout b;
    private LinearLayout c;
    private Context d;
    private int e;
    private LoadLifecycleCallback f;
    private AdCache g;
    private CountDownAnimiView h;
    private TextView i;
    private boolean j;
    private int k;
    private int l;
    private boolean m;
    private boolean n;
    private boolean o;
    private TPBaseAd p;
    private int q;

    class a implements View.OnClickListener {
        final /* synthetic */ CountDownView a;

        a(CountDownView r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r3) {
            if (CountDownView.a(this.a) != null) goto L5;
            return;
        L5:
            if (CountDownView.b(this.a) == false) goto L12;
            CountDownView.b(this.a, true);
            CountDownView.g(this.a).setVisibility(8);
            CountDownView.h(this.a).setVisibility(8);
            if (CountDownView.i(this.a) == null) goto L9;
            CountDownView.i(this.a).onStop();
        L9:
            CountDownView.a(this.a).onClickSkip(CountDownView.j(this.a).getAdapter());
            CountDownView.a(this.a).videoEnd(CountDownView.j(this.a).getAdapter(), null);
            return;
        }
    }

    class b implements CountDownAnimiView.c {
        final /* synthetic */ CountDownView a;

        b(CountDownView r1) {
            this.a = r1;
        }

        @Override // com.tradplus.ads.mgr.nativead.views.CountDownAnimiView.c
        public void a() {
            CountDownView.g(this.a).setVisibility(8);
            CountDownView.h(this.a).setVisibility(8);
            if (CountDownView.a(this.a) != null) goto L5;
            return;
        L5:
            if (CountDownView.f(this.a) == false) goto L7;
            return;
        L7:
            if (CountDownView.k(this.a) == false) goto L9;
            return;
        L9:
            if (CountDownView.i(this.a) == null) goto L11;
            CountDownView.i(this.a).onStop();
        L11:
            CountDownView.a(this.a).videoEnd(CountDownView.j(this.a).getAdapter(), null);
        }

        @Override // com.tradplus.ads.mgr.nativead.views.CountDownAnimiView.c
        public void a(int r3) {
            if (r3 == CountDownView.l(this.a)) goto L8;
            if (CountDownView.f(this.a) == true) goto L8;
            CountDownView.a(this.a, r3);
            CountDownView.a(this.a).onCountDown(CountDownView.j(this.a).getAdapter(), r3);
        L8:
            if ((CountDownView.m(this.a) - CountDownView.c(this.a)) >= r3) goto L10;
            return;
        L10:
            if (CountDownView.b(this.a) == false) goto L13;
            CountDownView.d(this.a).setVisibility(0);
        L13:
            if (CountDownView.e(this.a) == true) goto L17;
            CountDownView.a(this.a, true);
            CountDownView.a(this.a).onShowSkip(CountDownView.j(this.a).getAdapter());
            return;
        }
    }

    public CountDownView(Context r2, int r3) {
        super(r2);
        this.e = 5;
        this.k = 5;
        this.q = -1;
        this.l = r3;
        a(r2);
    }

    public CountDownView(Context r1, AttributeSet r2) {
        super(r1, r2);
        this.e = 5;
        this.k = 5;
        this.q = -1;
        a(r1);
    }

    public CountDownView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        this.e = 5;
        this.k = 5;
        this.q = -1;
        a(r1);
    }

    static /* synthetic */ int a(CountDownView r0, int r1) {
        r0.q = r1;
        return r1;
    }

    static /* synthetic */ LoadLifecycleCallback a(CountDownView r0) {
        return r0.f;
    }

    private void a(Context r3) {
        this.d = r3;
        this.a = new Handler(Looper.getMainLooper());
        if (this.l != 0) goto L5;
        String r0 = "tp_native_countdown";
    L6:
        View.inflate(r3, ResourceUtils.getLayoutIdByName(r3, r0), this);
        this.b = (LinearLayout) findViewById(ResourceUtils.getViewIdByName(r3, "tp_layout_render"));
        this.h = (CountDownAnimiView) findViewById(ResourceUtils.getViewIdByName(r3, "tp_tv_countdown"));
        this.i = (TextView) findViewById(ResourceUtils.getViewIdByName(r3, "tp_tv_skip"));
        this.c = (LinearLayout) findViewById(ResourceUtils.getViewIdByName(r3, "tp_layout_skip"));
        this.i.setOnClickListener(new a(this));
        return;
    L5:
        r0 = "tp_native_express_countdown";
        goto L6
    }

    static /* synthetic */ boolean a(CountDownView r0, boolean r1) {
        r0.n = r1;
        return r1;
    }

    static /* synthetic */ boolean b(CountDownView r0) {
        return r0.j;
    }

    static /* synthetic */ boolean b(CountDownView r0, boolean r1) {
        r0.m = r1;
        return r1;
    }

    static /* synthetic */ int c(CountDownView r0) {
        return r0.k;
    }

    static /* synthetic */ TextView d(CountDownView r0) {
        return r0.i;
    }

    static /* synthetic */ boolean e(CountDownView r0) {
        return r0.n;
    }

    static /* synthetic */ boolean f(CountDownView r0) {
        return r0.m;
    }

    static /* synthetic */ LinearLayout g(CountDownView r0) {
        return r0.c;
    }

    static /* synthetic */ LinearLayout h(CountDownView r0) {
        return r0.b;
    }

    static /* synthetic */ TPBaseAd i(CountDownView r0) {
        return r0.p;
    }

    public static boolean isZh(Context r2) {
        if (PrivacyDataInfo.getInstance().getPrivacyDeviceParam().containsKey("language") == false) goto L6;
        return true;
    L6:
        if (r2.getResources().getConfiguration().locale.getLanguage().endsWith("zh") == false) goto L8;
        return true;
    L8:
        return false;
    }

    static /* synthetic */ AdCache j(CountDownView r0) {
        return r0.g;
    }

    static /* synthetic */ boolean k(CountDownView r0) {
        return r0.o;
    }

    static /* synthetic */ int l(CountDownView r0) {
        return r0.q;
    }

    static /* synthetic */ int m(CountDownView r0) {
        return r0.e;
    }

    public boolean isClose() {
        return this.o;
    }

    public void setClose(boolean r1) {
        this.o = r1;
    }

    public ViewGroup setRenderAdView(View r2, String r3, AdCache r4, LoadLifecycleCallback r5) {
        this.g = r4;
        this.f = r5;
        this.p = r4.getAdObj();
        ConfigResponse r6 = ConfigLoadManager.getInstance().getLocalConfigResponse(r3);
        if (r6 != null) goto L5;
    L13:
        this.m = false;
        if (this.j == true) goto L16;
    L18:
        this.i.setVisibility(8);
    L19:
        ViewGroup r7 = (ViewGroup) r2.getParent();
        if (r7 == null) goto L22;
        r7.removeView(r2);
    L22:
        this.b.addView(r2);
        if (isZh(this.d) == false) goto L25;
        TextView r8 = this.i;
        String r9 = "跳过";
    L26:
        r8.setText(r9);
        this.h.setCountdownTime(this.e);
        this.h.setAddCountDownListener(new b(this));
        this.h.startCountDown();
        this.b.setVisibility(0);
        this.c.setVisibility(0);
        return this;
    L25:
        r8 = this.i;
        r9 = "Skip";
        goto L26
    L16:
        if (this.k != 0) goto L18;
        this.f.onShowSkip(this.g.getAdapter());
        this.i.setVisibility(0);
        goto L19
    L5:
        if (r6.getCountdown_time() != 0) goto L7;
        int r10 = 5;
    L8:
        this.e = r10;
        boolean r0 = true;
        if (r6.getIs_skip() == 1) goto L12;
        r0 = false;
    L12:
        this.j = r0;
        this.k = r6.getSkip_time();
        goto L13
    L7:
        r10 = r6.getCountdown_time();
        goto L8
    }
}
