package com.inmobi.ads.rendering;

import android.R;
import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.app.Activity;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import com.google.android.gms.location.LocationRequest;
import com.huawei.hms.support.api.entity.core.CommonCode;
import com.inmobi.commons.core.configs.AdConfig;
import com.inmobi.media.c4;
import com.inmobi.media.c7;
import com.inmobi.media.g2;
import com.inmobi.media.g5;
import com.inmobi.media.h5;
import com.inmobi.media.i;
import com.inmobi.media.l5;
import com.inmobi.media.m3;
import com.inmobi.media.p7;
import com.inmobi.media.r3;
import com.inmobi.media.t;
import com.inmobi.media.u3;
import com.inmobi.media.ub;
import com.inmobi.media.vc;
import com.inmobi.media.w3;
import com.inmobi.media.w5;
import com.inmobi.media.wb;
import com.inmobi.media.xa;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import okio.Utf8;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
@SuppressLint({"ClickableViewAccessibility"})
public final class InMobiAdActivity extends Activity {

    @NotNull
    public static final a j = null;

    @NotNull
    public static final SparseArray<i> k = null;

    @Nullable
    public static ub l;

    @Nullable
    public static wb m;
    public h5 a;

    @Nullable
    public g5 b;

    @Nullable
    public ub c;
    public int d;
    public boolean e;
    public boolean f;
    public boolean g;

    @Nullable
    public l5 h;

    @TargetApi(33)
    public OnBackInvokedCallback i;

    public static final class a {
        public a() {
        }

        public final int a(@NotNull i r3) {
            Intrinsics.checkNotNullParameter(r3, "container");
            int r0 = r3.hashCode();
            InMobiAdActivity.k.put(r0, r3);
            return r0;
        }

        public final void a(@NotNull Object r2) {
            Intrinsics.checkNotNullParameter(r2, "container");
            InMobiAdActivity.k.remove(r2.hashCode());
        }
    }

    public static final class b {

        @NotNull
        public static final b a = null;

        @NotNull
        public static final Map<String, WeakReference<Object>> b = null;

        static {
            a = new b();
            b = new HashMap();
        }

        public b() {
        }
    }

    static {
        j = new a();
        k = new SparseArray();
    }

    public InMobiAdActivity() {
    }

    public static final void a(InMobiAdActivity r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.a();
    }

    public static final boolean a(InMobiAdActivity r2, View r3, MotionEvent r4) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (r4.getAction() != 1) goto L14;
        r3.setBackgroundColor(-7829368);
        ub r5 = r2.c;
        if (r5 == null) goto L11;
        c4 r6 = r5.r0;
        if (r6 == null) goto L11;
        r6.a("userclickClose");
    L11:
        r2.e = true;
        r2.finish();
        return true;
    L14:
        if (r4.getAction() != 0) goto L16;
        r3.setBackgroundColor(-16711681);
    L16:
        return true;
    }

    public static final boolean b(InMobiAdActivity r2, View r3, MotionEvent r4) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (r4.getAction() != 1) goto L17;
        r3.setBackgroundColor(-7829368);
        ub r5 = r2.c;
        if (r5 == null) goto L11;
        c4 r6 = r5.r0;
        if (r6 == null) goto L11;
        r6.a("userclickReload");
    L11:
        ub r7 = r2.c;
        if (r7 == null) goto L15;
        r7.reload();
    L15:
        return true;
    L17:
        if (r4.getAction() != 0) goto L19;
        r3.setBackgroundColor(-16711681);
    L19:
        return true;
    }

    public static final boolean c(InMobiAdActivity r2, View r3, MotionEvent r4) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (r4.getAction() != 1) goto L19;
        r3.setBackgroundColor(-7829368);
        ub r5 = r2.c;
        if (r5 != null) goto L8;
    L10:
        boolean r6 = false;
    L11:
        if (r6 == false) goto L16;
        ub r7 = r2.c;
        if (r7 == null) goto L17;
        r7.goBack();
    L17:
        return true;
    L16:
        r2.e = true;
        r2.finish();
        goto L17
    L8:
        if (r5.canGoBack() != true) goto L10;
        r6 = true;
        goto L11
    L19:
        if (r4.getAction() != 0) goto L21;
        r3.setBackgroundColor(-16711681);
    L21:
        return true;
    }

    public static final boolean d(InMobiAdActivity r2, View r3, MotionEvent r4) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (r4.getAction() != 1) goto L18;
        r3.setBackgroundColor(-7829368);
        ub r5 = r2.c;
        if (r5 != null) goto L8;
    L10:
        boolean r6 = false;
    L11:
        if (r6 == false) goto L16;
        ub r7 = r2.c;
        if (r7 == null) goto L16;
        r7.goForward();
    L16:
        return true;
    L8:
        if (r5.canGoForward() != true) goto L10;
        r6 = true;
        goto L11
    L18:
        if (r4.getAction() != 0) goto L20;
        r3.setBackgroundColor(-16711681);
    L20:
        return true;
    }

    public final void a() {
        l5 r0 = this.h;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNullExpressionValue("InMobiAdActivity", "TAG");
        r0.a("InMobiAdActivity", "onBackPressed");
    L6:
        int r1 = this.d;
        if (r1 != 102) goto L20;
        l5 r2 = this.h;
        if (r2 == null) goto L12;
        Intrinsics.checkNotNullExpressionValue("InMobiAdActivity", "TAG");
        r2.a("InMobiAdActivity", "back pressed on ad");
    L12:
        g5 r3 = this.b;
        if (r3 == null) goto L29;
        t r4 = r3.c;
        if (r4 == null) goto L30;
        r4.a();
        return;
    L30:
        return;
    L29:
        return;
    L20:
        if (r1 != 100) goto L28;
        l5 r5 = this.h;
        if (r5 == null) goto L25;
        Intrinsics.checkNotNullExpressionValue("InMobiAdActivity", "TAG");
        r5.a("InMobiAdActivity", "back pressed in browser");
    L25:
        this.e = true;
        finish();
        return;
    }

    public final void a(ViewGroup r5) {
        float r0 = w3.a.d().c;
        LinearLayout r1 = new LinearLayout(this);
        RelativeLayout.LayoutParams r2 = new RelativeLayout.LayoutParams(-1, (int) (48 * r0));
        r1.setOrientation(0);
        r1.setId(Utf8.REPLACEMENT_CODE_POINT);
        r1.setWeightSum(100.0f);
        r1.setBackgroundResource(R.drawable.bottom_bar);
        r1.setBackgroundColor(-7829368);
        r2.addRule(12);
        r5.addView(r1, r2);
        LinearLayout.LayoutParams r6 = new LinearLayout.LayoutParams(-1, -1);
        r6.weight = 25.0f;
        m3 r3 = new m3(this, (byte) 2, this.h);
        r3.setOnTouchListener(new com.inmobi.ads.rendering.b(this));
        r1.addView(r3, r6);
        m3 r4 = new m3(this, (byte) 3, this.h);
        r4.setOnTouchListener(new c(this));
        r1.addView(r4, r6);
        m3 r7 = new m3(this, (byte) 4, this.h);
        r7.setOnTouchListener(new d(this));
        r1.addView(r7, r6);
        m3 r8 = new m3(this, (byte) 6, this.h);
        r8.setOnTouchListener(new e(this));
        r1.addView(r8, r6);
    }

    @Override // android.app.Activity
    @Deprecated
    public void onBackPressed() {
        a();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(@NotNull Configuration r4) {
        Intrinsics.checkNotNullParameter(r4, "newConfig");
        l5 r0 = this.h;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNullExpressionValue("InMobiAdActivity", "TAG");
        r0.a("InMobiAdActivity", "onConfigChanged");
    L6:
        super.onConfigurationChanged(r4);
        h5 r5 = this.a;
        if (r5 == null) goto L10;
        r5.a();
        return;
    }

    @Override // android.app.Activity
    @TargetApi(23)
    public void onCreate(@Nullable Bundle r37) {
        super.onCreate(r37);
        l5 r0 = this.h;
        if (r0 == null) goto L7;
        Intrinsics.checkNotNullExpressionValue("InMobiAdActivity", "TAG");
        r0.c("InMobiAdActivity", "onCreate called");
    L7:
        if (vc.q() == true) goto L14;
        finish();
        l5 r1 = this.h;
        if (r1 == null) goto L12;
        Intrinsics.checkNotNullExpressionValue("InMobiAdActivity", "TAG");
        r1.b("InMobiAdActivity", "session not found. close");
    L12:
        p7.a((byte) 2, "InMobi", "Session not found, AdActivity will be closed");
        return;
    L14:
        this.f = false;
        if (Build.VERSION.SDK_INT < 29) goto L17;
        w3.b(this);
    L17:
        this.d = getIntent().getIntExtra("com.inmobi.ads.rendering.InMobiAdActivity.EXTRA_AD_ACTIVITY_TYPE", LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY);
        this.a = new h5(this);
        String r2 = getIntent().getStringExtra("loggerCacheKey");
        if (r2 == null) goto L28;
        b r3 = b.a;
        Intrinsics.checkNotNullParameter(r2, "key");
        WeakReference r4 = (WeakReference) ((HashMap) b.b).get(r2);     // Catch: ClassCastException -> L113
        if (r4 == null) goto L26;
        Object r5 = r4.get();     // Catch: ClassCastException -> L113
    L27:
        this.h = (l5) r5;
    L26:
        r5 = null;
    L28:
        int r6 = this.d;
        if (r6 == 100) goto L40;
        if (r6 != 102) goto L123;
        g5 r7 = new g5(this);
        l5 r8 = this.h;
        if (r8 == null) goto L36;
        Intrinsics.checkNotNullParameter(r8, "logger");
        r7.h = r8;
    L36:
        h5 r9 = this.a;
        if (r9 != null) goto L39;
        Intrinsics.x("orientationHandler");
        r9 = null;
    L39:
        r9.a(r7);
        Unit r10 = Unit.a;
        this.b = r7;
        Intent r11 = getIntent();
        Intrinsics.checkNotNullExpressionValue(r11, CommonCode.Resolution.HAS_RESOLUTION_FROM_APK);
        r7.a(r11, k);
        return;
    L123:
        return;
    L40:
        String r12 = getIntent().getStringExtra("com.inmobi.ads.rendering.InMobiAdActivity.IN_APP_BROWSER_URL");
        long r13 = getIntent().getLongExtra("placementId", Long.MIN_VALUE);
        long r14 = getIntent().getLongExtra("viewTouchTimestamp", -1);
        boolean r15 = getIntent().getBooleanExtra("allowAutoRedirection", false);
        String r16 = getIntent().getStringExtra("impressionId");
        String r17 = getIntent().getStringExtra("creativeId");
        String r18 = getIntent().getStringExtra("placementType");
        if (r18 != null) goto L43;
        String r21 = "";
    L44:
        String r19 = getIntent().getStringExtra("adType");
        if (r19 != null) goto L47;
        String r22 = "";
    L48:
        String r20 = getIntent().getStringExtra("markupType");
        if (r20 != null) goto L51;
        String r23 = "";
    L52:
        String r24 = getIntent().getStringExtra("creativeType");
        if (r24 != null) goto L55;
        String r25 = "";
    L56:
        String r26 = getIntent().getStringExtra("metaDataBlob");
        if (r26 != null) goto L59;
        String r27 = "";
    L60:
        c7 r28 = new c7(r13, r21, r22, r23, r25, r27, getIntent().getBooleanExtra("isRewarded", false), getIntent().getLongExtra("clickStartTime", System.currentTimeMillis()));
        wb r29 = ub.O0;
        ub r30 = l;
        if (r30 != null) goto L63;
        AdConfig r31 = null;
        Unit r32 = null;
    L64:
        if (r32 != null) goto L68;
        r31 = (AdConfig) r3.a.a(vc.b(), "ads");
        wb r33 = m;
        if (r33 == null) goto L68;
        Intrinsics.e(r33);
        AdConfig r110 = r31;
        wb r111 = r33;
    L114:
        wb r34 = r111;
        String r35 = "InMobiAdActivity";
        ub r36 = new ub(this, 1, null, r16, true, null, r14 + 4, null, r28, this.h, 164);     // Catch: Exception -> L103
        this.c = r36;     // Catch: Exception -> L103
        r36.setPlacementId(r13);     // Catch: Exception -> L103
        ub r38 = this.c;     // Catch: Exception -> L103
        if (r38 == null) goto L75;
        r38.setCreativeId(r17);     // Catch: Exception -> L103
    L75:
        ub r39 = this.c;     // Catch: Exception -> L103
        if (r39 == null) goto L79;
        r39.setAllowAutoRedirection(r15);     // Catch: Exception -> L103
    L79:
        ub r40 = this.c;     // Catch: Exception -> L103
        if (r40 != null) goto L82;
        wb r41 = r34;
    L88:
        ViewGroup r42 = new RelativeLayout(this);     // Catch: Exception -> L101
        RelativeLayout.LayoutParams r43 = new RelativeLayout.LayoutParams(-1, -1);     // Catch: Exception -> L101
        r43.addRule(10);     // Catch: Exception -> L101
        r43.addRule(2, Utf8.REPLACEMENT_CODE_POINT);     // Catch: Exception -> L101
        r42.setBackgroundColor(-1);     // Catch: Exception -> L101
        r42.addView(this.c, r43);     // Catch: Exception -> L101
        a(r42);     // Catch: Exception -> L101
        setContentView(r42);     // Catch: Exception -> L101
        ub r44 = this.c;     // Catch: Exception -> L101
        if (r44 == null) goto L92;
        Intrinsics.e(r12);     // Catch: Exception -> L101
        r44.loadUrl(r12);     // Catch: Exception -> L101
    L92:
        ub r45 = this.c;     // Catch: Exception -> L101
        if (r45 == null) goto L96;
        r45.setFullScreenActivityContext(this);     // Catch: Exception -> L101
    L96:
        h5 r46 = this.a;     // Catch: Exception -> L101
        if (r46 != null) goto L99;
        Intrinsics.x("orientationHandler");     // Catch: Exception -> L101
        r46 = null;
    L99:
        ub r47 = this.c;     // Catch: Exception -> L101
        Intrinsics.e(r47);     // Catch: Exception -> L101
        r46.a(r47);     // Catch: Exception -> L101
        return;
    L101:
        e = e;
    L107:
        l5 r48 = this.h;
        if (r48 == null) goto L111;
        String r49 = r35;
        Intrinsics.checkNotNullExpressionValue(r49, "TAG");
        r48.a(r49, "Exception while initializing In-App browser", e);
    L111:
        w5.a.a(new g2(e));
        r41.h();
        finish();
        return;
    L82:
        if (r110 != null) goto L85;
        Intrinsics.x("adConfig");     // Catch: Exception -> L103
        AdConfig r50 = null;
    L86:
        r41 = r34;
        r40.a(r41, r50);     // Catch: Exception -> L101
        goto L88
    L85:
        r50 = r110;
    L103:
        e = e;
        r41 = r34;
    L105:
        e = e;
        r41 = r111;
        r35 = "InMobiAdActivity";
    L68:
        r111 = r29;
        r110 = r31;
        goto L114
    L63:
        r29 = r30.getListener();
        r31 = r30.getAdConfig();
        r32 = Unit.a;
        goto L64
    L59:
        r27 = r26;
        goto L60
    L55:
        r25 = r24;
        goto L56
    L51:
        r23 = r20;
        goto L52
    L47:
        r22 = r19;
        goto L48
    L43:
        r21 = r18;
        goto L44
    }

    @Override // android.app.Activity
    public void onDestroy() {
        l5 r0 = this.h;
        if (r0 == null) goto L7;
        Intrinsics.checkNotNullExpressionValue("InMobiAdActivity", "TAG");
        r0.a("InMobiAdActivity", "onDestroy");
    L7:
        if (this.e == false) goto L28;
        int r1 = this.d;
        if (100 != r1) goto L21;
        ub r2 = this.c;
        if (r2 == null) goto L39;
        i.a r3 = r2.getFullScreenEventsListener();
        if (r3 == null) goto L39;
        r3.b(this.c);     // Catch: Exception -> L41
        ub r4 = this.c;     // Catch: Exception -> L41
        Intrinsics.e(r4);     // Catch: Exception -> L41
        r4.b();     // Catch: Exception -> L41
        h5 r5 = this.a;     // Catch: Exception -> L41
        if (r5 != null) goto L19;
        Intrinsics.x("orientationHandler");     // Catch: Exception -> L41
        r5 = null;
    L19:
        ub r6 = this.c;     // Catch: Exception -> L41
        Intrinsics.e(r6);     // Catch: Exception -> L41
        r5.b(r6);     // Catch: Exception -> L41
        this.c = null;     // Catch: Exception -> L41
    L39:
        super.onDestroy();
        return;
    L21:
        if (102 != r1) goto L39;
        g5 r7 = this.b;
        if (r7 == null) goto L38;
        h5 r8 = this.a;
        if (r8 != null) goto L37;
        Intrinsics.x("orientationHandler");
        r8 = null;
    L37:
        r8.b(r7);
        r7.c();
    L38:
        this.b = null;
        goto L39
    L28:
        int r9 = this.d;
        if (100 == r9) goto L39;
        if (102 != r9) goto L39;
        r7 = this.b;
        if (r7 == null) goto L38;
        r8 = this.a;
        if (r8 != null) goto L37;
        Intrinsics.x("orientationHandler");
        r8 = null;
        goto L37
    }

    @Override // android.app.Activity
    public void onMultiWindowModeChanged(boolean r5) {
        l5 r0 = this.h;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNullExpressionValue("InMobiAdActivity", "TAG");
        r0.a("InMobiAdActivity", Intrinsics.o("multiWindow mode - ", Boolean.valueOf(r5)));
    L6:
        super.onMultiWindowModeChanged(r5);
        if (r5 == true) goto L24;
        g5 r6 = this.b;
        if (r6 == null) goto L26;
        i r7 = r6.b;
        if (r7 != null) goto L15;
    L17:
        xa r8 = null;
    L18:
        if (r8 == null) goto L27;
        h5 r1 = this.a;
        if (r1 == null) goto L25;
        r1.a(r8);
        return;
    L25:
        return;
    L27:
        return;
    L15:
        if ((r7 instanceof ub) == false) goto L17;
        r8 = ((ub) r7).getOrientationProperties();
        goto L18
    L26:
        return;
    }

    @Override // android.app.Activity
    public void onMultiWindowModeChanged(boolean r2, @NotNull Configuration r3) {
        Intrinsics.checkNotNullParameter(r3, "newConfig");
        super.onMultiWindowModeChanged(r2, r3);
        onMultiWindowModeChanged(r2);
    }

    @Override // android.app.Activity
    public void onNewIntent(@NotNull Intent r5) {
        Intrinsics.checkNotNullParameter(r5, CommonCode.Resolution.HAS_RESOLUTION_FROM_APK);
        l5 r1 = this.h;
        if (r1 == null) goto L6;
        Intrinsics.checkNotNullExpressionValue("InMobiAdActivity", "TAG");
        r1.a("InMobiAdActivity", "onNewIntent");
    L6:
        super.onNewIntent(r5);
        this.f = false;
        this.c = null;
        setIntent(r5);
        g5 r2 = this.b;
        if (r2 == null) goto L14;
        SparseArray<i> r3 = k;
        Intrinsics.checkNotNullParameter(r5, CommonCode.Resolution.HAS_RESOLUTION_FROM_APK);
        Intrinsics.checkNotNullParameter(r3, "adContainers");
        r2.a(r5, r3);
        t r6 = r2.c;
        if (r6 == null) goto L15;
        r6.g();
        return;
    L15:
        return;
    }

    @Override // android.app.Activity
    public void onResume() {
        l5 r0 = this.h;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNullExpressionValue("InMobiAdActivity", "TAG");
        r0.a("InMobiAdActivity", "onResume");
    L6:
        super.onResume();
        if (this.e == true) goto L33;
        int r1 = this.d;
        if (100 != r1) goto L21;
        ub r2 = this.c;
        if (r2 == null) goto L36;
        i.a r3 = r2.getFullScreenEventsListener();
        if (r3 == null) goto L37;
        if (this.f == true) goto L34;
        this.f = true;     // Catch: Exception -> L30
        r3.a(this.c);     // Catch: Exception -> L30
        return;
    L34:
        return;
    L41:
        return;
    L37:
        return;
    L36:
        return;
    L21:
        if (102 != r1) goto L35;
        g5 r4 = this.b;
        if (r4 == null) goto L39;
        t r5 = r4.c;
        if (r5 == null) goto L40;
        r5.c();
        return;
    L40:
        return;
    L39:
        return;
    L35:
        return;
    }

    @Override // android.app.Activity
    public void onStart() {
        l5 r0 = this.h;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNullExpressionValue("InMobiAdActivity", "TAG");
        r0.a("InMobiAdActivity", "onStart");
    L6:
        super.onStart();
        u3 r1 = u3.a;
        InMobiAdActivity r2 = null;
        boolean r3 = false;
        if (r1.F() == false) goto L16;
        if (this.i != null) goto L11;
        this.i = new com.inmobi.ads.rendering.a(this);
    L11:
        OnBackInvokedDispatcher r4 = getOnBackInvokedDispatcher();
        OnBackInvokedCallback r5 = this.i;
        if (r5 != null) goto L14;
        Intrinsics.x("backInvokedCallback");
        r5 = null;
    L14:
        r4.registerOnBackInvokedCallback(0, r5);
    L16:
        if (this.e == false) goto L18;
        return;
    L18:
        if (102 != this.d) goto L48;
        g5 r6 = this.b;
        if (r6 == null) goto L52;
        t r7 = r6.c;
        if (r7 == null) goto L26;
        r7.g();
    L26:
        i r8 = r6.b;
        if (r8 != null) goto L30;
    L32:
        if (r3 == true) goto L34;
        return;
    L34:
        if (r1.D() == false) goto L36;
        return;
    L36:
        if (r1.x() == false) goto L51;
        Activity r9 = r6.a.get();
        if ((r9 instanceof InMobiAdActivity) == false) goto L40;
        r2 = (InMobiAdActivity) r9;
    L40:
        if (r2 == null) goto L53;
        Window r10 = r2.getWindow();
        if (r10 == null) goto L54;
        r10.getDecorView().setSystemUiVisibility(5638);
        return;
    L54:
        return;
    L53:
        return;
    L51:
        return;
    L30:
        if (r6.b(r8) != true) goto L32;
        r3 = true;
        goto L32
    L52:
        return;
    }

    @Override // android.app.Activity
    public void onStop() {
        l5 r0 = this.h;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNullExpressionValue("InMobiAdActivity", "TAG");
        r0.a("InMobiAdActivity", "onStop");
    L6:
        super.onStop();
        if (u3.a.F() == false) goto L15;
        if (this.i == null) goto L15;
        OnBackInvokedDispatcher r1 = getOnBackInvokedDispatcher();
        OnBackInvokedCallback r2 = this.i;
        if (r2 != null) goto L13;
        Intrinsics.x("backInvokedCallback");
        r2 = null;
    L13:
        r1.unregisterOnBackInvokedCallback(r2);
    L15:
        if (this.e == true) goto L24;
        g5 r3 = this.b;
        if (r3 == null) goto L25;
        t r4 = r3.c;
        if (r4 == null) goto L26;
        r4.d();
        return;
    L26:
        return;
    L25:
        return;
    }
}
