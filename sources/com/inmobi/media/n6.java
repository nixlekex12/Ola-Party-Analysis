package com.inmobi.media;

import android.R;
import android.annotation.TargetApi;
import android.app.Activity;
import android.content.Context;
import android.media.AudioManager;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Log;
import android.view.View;
import android.view.ViewTreeObserver;
import android.webkit.JavascriptInterface;
import android.webkit.URLUtil;
import android.widget.FrameLayout;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.inmobi.commons.core.configs.AdConfig;
import com.tradplus.ads.inmobix.BuildConfig;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ScheduledExecutorService;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class n6 {

    @NotNull
    public final ub a;
    public final int b;

    @Nullable
    public xa c;

    @Nullable
    public l5 d;

    @TargetApi(16)
    public static final class a implements ViewTreeObserver.OnGlobalLayoutListener {

        @NotNull
        public final View a;

        @Nullable
        public final l5 b;
        public int c;
        public int d;

        public a(@NotNull View r2, @Nullable l5 r3) {
            Intrinsics.checkNotNullParameter(r2, "view");
            this.a = r2;
            this.b = r3;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            l5 r0 = this.b;     // Catch: Exception -> L14
            if (r0 == null) goto L6;
            String r1 = o6.a;     // Catch: Exception -> L14
            Intrinsics.checkNotNullExpressionValue(r1, "TAG");     // Catch: Exception -> L14
            r0.c(r1, "close called");     // Catch: Exception -> L14
        L6:
            this.c = w3.b(this.a.getWidth());     // Catch: Exception -> L14
            this.d = w3.b(this.a.getHeight());     // Catch: Exception -> L14
            this.a.getViewTreeObserver().removeOnGlobalLayoutListener(this);     // Catch: Exception -> L14
            Boolean r2 = Boolean.FALSE;     // Catch: Exception -> L14
            monitor-enter(r2);     // Catch: Exception -> L14
            r2.notify();     // Catch: Throwable -> L11
            Unit r3 = Unit.a;     // Catch: Throwable -> L11
            monitor-exit(r2);     // Catch: Exception -> L14
            return;
        L11:
            th = move-exception;
            throw th;     // Catch: Exception -> L14
        L14:
            e = move-exception;
            l5 r4 = this.b;
            if (r4 == null) goto L24;
            String r5 = o6.a;
            Intrinsics.checkNotNullExpressionValue(r5, "TAG");
            r4.b(r5, Intrinsics.o("SDK encountered unexpected error in JavaScriptBridge$1.onGlobalLayout(); ", e.getMessage()));
            return;
        }
    }

    public static final class b implements e1.a {
        public final /* synthetic */ n6 a;

        public b(n6 r1) {
            this.a = r1;
        }

        @Override // com.inmobi.media.e1.a
        public void a(@Nullable fa r3) {
            l5 r4 = this.a.d;
            if (r4 == null) goto L7;
            String r0 = o6.a;
            Intrinsics.checkNotNullExpressionValue(r0, "TAG");
            r4.b(r0, "asyncPing Failed");
            return;
        }

        @Override // com.inmobi.media.e1.a
        public void b(@Nullable fa r3) {
            l5 r4 = this.a.d;
            if (r4 == null) goto L7;
            String r0 = o6.a;
            Intrinsics.checkNotNullExpressionValue(r0, "TAG");
            r4.c(r0, "asyncPing Successful");
            return;
        }
    }

    public n6(@NotNull ub r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "mRenderView");
        this.a = r2;
        this.b = r3;
    }

    public static final void a(n6 r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (r2.a.getEmbeddedBrowserJSCallbacks() != null) goto L9;
        l5 r3 = r2.d;
        if (r3 == null) goto L14;
        String r0 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r0, "TAG");
        r3.b(r0, "Found a null instance of EmbeddedBrowserJSCallback instance to closeCustomExpand");
        return;
    L14:
        return;
    L9:
        a4 r4 = r2.a.getEmbeddedBrowserJSCallbacks();
        if (r4 == null) goto L15;
        r4.a();
        return;
    }

    public static final void a(n6 r1, int r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.a.setInitialScale(r2);
    }

    public static final void a(n6 r4, String r5) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        i r0 = r4.a.getReferenceContainer();     // Catch: Exception -> L8
        if (r0 == null) goto L16;
        r0.a();     // Catch: Exception -> L8
        return;
    L16:
        return;
    L8:
        e = move-exception;
        r4.a.b(r5, "Unexpected error", "close");
        p7.a((byte) 1, "InMobi", "Failed to close ad; SDK encountered an unexpected error");
        l5 r6 = r4.d;
        if (r6 == null) goto L18;
        String r7 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r7, "TAG");
        r6.b(r7, Intrinsics.o("SDK encountered an expected error in handling the close() request from creative; ", e.getMessage()));
        return;
    }

    public static final void a(n6 r13, String r14, int r15, String r16, float r17, boolean r18) {
        Intrinsics.checkNotNullParameter(r13, "this$0");
    L32:
        e = move-exception;
        r13.a.b(r16, "Unexpected error", "customExpand");
        p7.a((byte) 1, "InMobi", "Failed to custom expand ad; SDK encountered an unexpected error");
        l5 r1 = r13.d;
        if (r1 == null) goto L45;
        String r2 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r2, "TAG");
        r1.b(r2, Intrinsics.o("SDK encountered unexpected error in handling customExpand() request; ", e.getMessage()));
        return;
    L45:
        return;
    L4:
        if (r13.a.getEmbeddedBrowserJSCallbacks() != null) goto L10;
        l5 r0 = r13.d;     // Catch: Exception -> L32
        if (r0 == null) goto L39;
        String r3 = o6.a;     // Catch: Exception -> L32
        Intrinsics.checkNotNullExpressionValue(r3, "TAG");     // Catch: Exception -> L32
        r0.b(r3, "Found a null instance of EmbeddedBrowserJSCallback instance to customExpand");     // Catch: Exception -> L32
        return;
    L39:
        return;
    L10:
        l5 r4 = r13.d;     // Catch: Exception -> L32
        if (r4 == null) goto L14;
        String r5 = o6.a;     // Catch: Exception -> L32
        Intrinsics.checkNotNullExpressionValue(r5, "TAG");     // Catch: Exception -> L32
        r4.c(r5, Intrinsics.o("Custom expand called. Url: ", r14));     // Catch: Exception -> L32
    L14:
        z3 r6 = z3.values()[r15];     // Catch: Exception -> L32
        if (r6 == z3.a) goto L17;
        a4 r7 = r13.a.getEmbeddedBrowserJSCallbacks();     // Catch: Exception -> L32
        if (r7 == null) goto L44;
        long r8 = r13.a.getViewTouchTimestamp();     // Catch: Exception -> L32
        c7 r9 = r13.a.u();     // Catch: Exception -> L32
    L22:
        r7.a(r14, r6, r17, r18, r8, r9);     // Catch: Exception -> L32
        return;
    L44:
        return;
    L17:
        if (r13.a.getLandingPageHandler().d("customExpand", r16, r14) != 3) goto L23;
        r7 = r13.a.getEmbeddedBrowserJSCallbacks();     // Catch: Exception -> L32
        if (r7 == null) goto L40;
        r8 = r13.a.getViewTouchTimestamp();     // Catch: Exception -> L32
        r9 = r13.a.u();     // Catch: Exception -> L32
        goto L22
    L40:
        return;
    L23:
        a4 r10 = r13.a.getEmbeddedBrowserJSCallbacks();     // Catch: Exception -> L32
        if (r10 == null) goto L42;
        r10.a();     // Catch: Exception -> L32
        return;
    }

    public static final void a(n6 r3, String r4, String r5) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        r3.a.f(r4);     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        r3.a.b(r5, "Unexpected error", "expand");
        p7.a((byte) 1, "InMobi", "Failed to expand ad; SDK encountered an unexpected error");
        l5 r6 = r3.d;
        if (r6 == null) goto L14;
        String r7 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r7, "TAG");
        r6.b(r7, Intrinsics.o("SDK encountered unexpected error in handling expand() request; ", e.getMessage()));
        return;
    }

    public static final void a(n6 r3, boolean r4, String r5) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        r3.a.d(r4);     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        r3.a.b(r5, "Unexpected error", "disableCloseRegion");
        l5 r6 = r3.d;
        if (r6 == null) goto L14;
        String r7 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r7, "TAG");
        r6.b(r7, Intrinsics.o("SDK encountered unexpected error in handling disableCloseRegion() request from creative; ", e.getMessage()));
        return;
    }

    public static final void b(n6 r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        r3.a.v();     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        l5 r4 = r3.d;
        if (r4 == null) goto L14;
        String r1 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r4.b(r1, Intrinsics.o("SDK encountered unexpected error in getting/setting current position; ", e.getMessage()));
        return;
    }

    public static final void b(n6 r4, String r5) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        r4.a.q();     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        r4.a.b(r5, "Unexpected error", "resize");
        String r6 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r6, "TAG");
        p7.a((byte) 1, r6, "Could not resize ad; SDK encountered an unexpected error");
        l5 r7 = r4.d;
        if (r7 == null) goto L14;
        Intrinsics.checkNotNullExpressionValue(r6, "TAG");
        r7.b(r6, Intrinsics.o("SDK encountered an unexpected error in handling resize() request; ", e.getMessage()));
        return;
    }

    public static final void b(n6 r6, String r7, String r8) {
        Intrinsics.checkNotNullParameter(r6, "this$0");
        x6.a(r6.a.getLandingPageHandler(), "open", r7, r8, false, 8);
    }

    public static final void b(n6 r3, boolean r4, String r5) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        r3.a.e(r4);     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        r3.a.b(r5, "Unexpected error", "useCustomClose");
        l5 r6 = r3.d;
        if (r6 == null) goto L14;
        String r7 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r7, "TAG");
        r6.b(r7, Intrinsics.o("SDK encountered internal error in handling useCustomClose() request from creative; ", e.getMessage()));
        return;
    }

    public static final void c(n6 r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        r3.a.w();     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        l5 r4 = r3.d;
        if (r4 == null) goto L14;
        String r1 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r4.b(r1, Intrinsics.o("SDK encountered unexpected error in getting/setting default position; ", e.getMessage()));
        return;
    }

    public static final void c(n6 r6, String r7) {
        Intrinsics.checkNotNullParameter(r6, "this$0");
        Intrinsics.checkNotNullParameter(r7, "$orientationPropertiesString");
        xa r2 = r6.a.getOrientationProperties();
        if (r2 == null) goto L18;
        xa.a r3 = xa.e;
        Intrinsics.checkNotNullParameter(r7, "json");
        Intrinsics.checkNotNullParameter(r2, "op");
        xa r4 = new xa();
        r4.d = r7;
        JSONObject r5 = new JSONObject(r7);     // Catch: JSONException -> L16
        String r8 = r5.optString("forceOrientation", r2.b);     // Catch: JSONException -> L16
        Intrinsics.checkNotNullExpressionValue(r8, "jsonObject.optString(\n  …ion\n                    )");     // Catch: JSONException -> L16
        Intrinsics.checkNotNullParameter(r8, "<set-?>");     // Catch: JSONException -> L16
        r4.b = r8;     // Catch: JSONException -> L16
        r4.a = r5.optBoolean("allowOrientationChange", r2.a);     // Catch: JSONException -> L16
        String r9 = r5.optString(HiAnalyticsConstant.HaKey.BI_KEY_DIRECTION, r2.c);     // Catch: JSONException -> L16
        Intrinsics.checkNotNullExpressionValue(r9, "jsonObject.optString(\"direction\", op.direction)");     // Catch: JSONException -> L16
        Intrinsics.checkNotNullParameter(r9, "<set-?>");     // Catch: JSONException -> L16
        r4.c = r9;     // Catch: JSONException -> L16
        if (Intrinsics.c(r4.b, "portrait") == true) goto L11;
        if (Intrinsics.c(r4.b, "landscape") == true) goto L11;
        Intrinsics.checkNotNullParameter("none", "<set-?>");     // Catch: JSONException -> L16
        r4.b = "none";     // Catch: JSONException -> L16
    L11:
        if (Intrinsics.c(r4.c, "left") == false) goto L13;
    L17:
        r6.c = r4;
        goto L18
    L13:
        if (Intrinsics.c(r4.c, "right") == true) goto L17;
        Intrinsics.checkNotNullParameter("right", "<set-?>");     // Catch: JSONException -> L16
        r4.c = "right";     // Catch: JSONException -> L16
    L16:
        xa.a r10 = xa.e;
        r4 = null;
    L18:
        xa r11 = r6.c;
        if (r11 == null) goto L24;
        ub r12 = r6.a;
        Intrinsics.e(r11);
        r12.setOrientationProperties(r11);
        return;
    }

    public static final void c(n6 r3, String r4, String r5) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        r3.a.getLandingPageHandler().f("openEmbedded", r4, r5);     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        r3.a.b(r4, "Unexpected error", "openEmbedded");
        p7.a((byte) 1, "InMobi", "Failed to open URL; SDK encountered unexpected error");
        l5 r6 = r3.d;
        if (r6 == null) goto L14;
        String r7 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r7, "TAG");
        r6.b(r7, Intrinsics.o("SDK encountered unexpected error in handling openEmbedded() request from creative; ", e.getMessage()));
        return;
    }

    public static final void d(n6 r6, String r7, String r8) {
        Intrinsics.checkNotNullParameter(r6, "this$0");
        x6.a(r6.a.getLandingPageHandler(), "openWithoutTracker", r7, r8, false, 8);
    }

    public static final void e(n6 r8, String r9, String r10) {
        Intrinsics.checkNotNullParameter(r8, "this$0");
        ub r1 = r8.a;     // Catch: Exception -> L21
        int r2 = r10.length() - 1;     // Catch: Exception -> L21
        int r4 = 0;
        boolean r5 = false;
    L4:
        if (r4 > r2) goto L19;
        if (r5 == true) goto L7;
        int r6 = r4;
    L9:
        if (Intrinsics.h(r10.charAt(r6), 32) > 0) goto L11;
        boolean r7 = true;
    L12:
        if (r5 == false) goto L13;
        if (r7 == false) goto L19;
        r2 = r2 - 1;     // Catch: Exception -> L21
        goto L4
    L13:
        if (r7 == false) goto L14;
        r4 = r4 + 1;     // Catch: Exception -> L21
        goto L4
    L14:
        r5 = true;
        goto L4
    L11:
        r7 = false;
        goto L12
    L7:
        r6 = r2;
    L19:
        r1.b(r9, r10.subSequence(r4, r2 + 1).toString());     // Catch: Exception -> L21
        return;
    L21:
        e = move-exception;
        r8.a.b(r9, "Unexpected error", "playVideo");
        p7.a((byte) 1, "InMobi", "Error playing video; SDK encountered an unexpected error");
        l5 r11 = r8.d;
        if (r11 == null) goto L40;
        String r12 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r12, "TAG");
        r11.b(r12, Intrinsics.o("SDK encountered unexpected error in handling playVideo() request from creative; ", e.getMessage()));
        return;
    }

    @JavascriptInterface
    public final void asyncPing(@Nullable String r10, @NotNull String r11) {
        Intrinsics.checkNotNullParameter(r11, RemoteMessageConst.Notification.URL);
        l5 r0 = this.d;
        if (r0 == null) goto L7;
        String r2 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r2, "TAG");
        r0.c(r2, Intrinsics.o("asyncPing called: ", r11));
    L7:
        if (URLUtil.isValidUrl(r11) == true) goto L18;
        this.a.b(r10, "Invalid url", "asyncPing");
        return;
    L18:
        ea r1 = new ea("GET", r11, false, this.d, null);     // Catch: Exception -> L12
        r1.x = false;     // Catch: Exception -> L12
        r1.t = false;     // Catch: Exception -> L12
        r1.u = false;     // Catch: Exception -> L12
        e1 r12 = new e1(r1, new b(this));     // Catch: Exception -> L12
        r12.a.a(new f1(r12));     // Catch: Exception -> L12
        return;
    L12:
        e = move-exception;
        this.a.b(r10, "Unexpected error", "asyncPing");
        l5 r13 = this.d;
        if (r13 == null) goto L21;
        String r3 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r3, "TAG");
        r13.b(r3, Intrinsics.o("SDK encountered internal error in handling asyncPing() request from creative; ", e.getMessage()));
        return;
    }

    @JavascriptInterface
    public final void cancelSaveContent(@Nullable String r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "mediaId");
        l5 r5 = this.d;
        if (r5 == null) goto L7;
        String r0 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r0, "TAG");
        r5.c(r0, Intrinsics.o("cancelSaveContent called. mediaId:", r4));
        return;
    }

    @JavascriptInterface
    public final void close(@Nullable final String r4) {
        l5 r0 = this.d;
        if (r0 == null) goto L6;
        String r1 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r0.c(r1, "close called");
    L6:
        new Handler(this.a.getContainerContext().getMainLooper()).post(new ti(this, r4));
    }

    @JavascriptInterface
    public final void closeAll(@Nullable String r4) {
        l5 r5 = this.d;
        if (r5 == null) goto L6;
        String r1 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r5.c(r1, "closeAll is called");
    L6:
        ub r6 = this.a;
        l5 r2 = r6.j;
        if (r2 == null) goto L10;
        String r3 = ub.P0;
        Intrinsics.checkNotNullExpressionValue(r3, "TAG");
        r2.c(r3, Intrinsics.o("closeAll ", r6));
    L10:
        y r0 = r6.d0;
        if (r0 == null) goto L14;
        r0.f();
    L14:
        Activity r7 = r6.m.get();
        if (r7 == null) goto L19;
        r7.finish();
        return;
    }

    @JavascriptInterface
    public final void closeCustomExpand(@Nullable String r4) {
        l5 r5 = this.d;
        if (r5 == null) goto L7;
        String r1 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r5.c(r1, "closeCustomExpand called.");
    L7:
        if (this.b == 1) goto L14;
        l5 r6 = this.d;
        if (r6 == null) goto L22;
        String r2 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r2, "TAG");
        r6.b(r2, Intrinsics.o("closeCustomExpand called in incorrect Ad type: ", Integer.valueOf(this.b)));
        return;
    L22:
        return;
    L14:
        if (this.a != null) goto L20;
        l5 r7 = this.d;
        if (r7 == null) goto L23;
        String r3 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r3, "TAG");
        r7.b(r3, "Found a null instance of render view!");
        return;
    L23:
        return;
    L20:
        new Handler(this.a.getContainerContext().getMainLooper()).post(new gi(this));
    }

    @JavascriptInterface
    public final void customExpand(@Nullable final String r9, @Nullable final String r10, final int r11, final float r12, boolean r13, final boolean r14) {
        l5 r15 = this.d;
        if (r15 == null) goto L7;
        String r1 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r15.c(r1, "customExpand called");
    L7:
        if (this.b == 1) goto L14;
        l5 r16 = this.d;
        if (r16 == null) goto L64;
        String r17 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r17, "TAG");
        r16.b(r17, Intrinsics.o("customExpand called in incorrect Ad type: ", Integer.valueOf(this.b)));
        return;
    L64:
        return;
    L14:
        if (r10 == null) goto L52;
        int r0 = r10.length() - 1;
        int r3 = 0;
        boolean r4 = false;
    L16:
        if (r3 > r0) goto L32;
        if (r4 == true) goto L19;
        int r5 = r3;
    L21:
        if (Intrinsics.h(r10.charAt(r5), 32) > 0) goto L23;
        boolean r6 = true;
    L24:
        if (r4 == false) goto L25;
        if (r6 == false) goto L32;
        r0 = r0 - 1;
        goto L16
    L25:
        if (r6 == false) goto L26;
        r3 = r3 + 1;
        goto L16
    L26:
        r4 = true;
        goto L16
    L23:
        r6 = false;
        goto L24
    L19:
        r5 = r0;
    L32:
        if (r10.subSequence(r3, r0 + 1).toString().length() != 0) goto L34;
        boolean r2 = true;
    L35:
        if (r2 == true) goto L52;
        if (r11 >= 0) goto L39;
    L50:
        this.a.b(r9, "Invalid inputType", "customExpand");
        return;
    L39:
        if (r11 >= z3.values().length) goto L50;
        if (r12 >= 0.0f) goto L44;
    L48:
        this.a.b(r9, "Invalid screenPercentage", "customExpand");
        return;
    L44:
        if (r12 > 1.0f) goto L48;
        this.a.getLandingPageHandler().a("clickStartCalled", kotlin.collections.j0.m(new Pair[]{kotlin.o.a("trigger", x6.h.a(r10, this.a.getLandingPageHandler().b.b))}));
        new Handler(this.a.getContainerContext().getMainLooper()).post(new li(this, r10, r11, r9, r12, r14));
        return;
    L34:
        r2 = false;
    L52:
        this.a.b(r9, Intrinsics.o("Invalid ", Integer.valueOf(r11)), "customExpand");
    }

    @JavascriptInterface
    public final void disableBackButton(@Nullable String r4, boolean r5) {
        l5 r6 = this.d;
        if (r6 == null) goto L6;
        String r1 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r6.c(r1, "disableBackButton called");
    L6:
        ub r7 = this.a;
        if (r7 != null) goto L13;
        l5 r8 = this.d;
        if (r8 == null) goto L15;
        String r9 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r9, "TAG");
        r8.b(r9, "Found a null instance of render view!");
        return;
    L15:
        return;
    L13:
        r7.setDisableBackButton(r5);
    }

    @JavascriptInterface
    public final void disableCloseRegion(@Nullable final String r5, final boolean r6) {
        l5 r0 = this.d;
        if (r0 == null) goto L7;
        String r2 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r2, "TAG");
        r0.c(r2, "disableCloseRegion called");
    L7:
        if (this.a != null) goto L13;
        l5 r7 = this.d;
        if (r7 == null) goto L15;
        String r8 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r8, "TAG");
        r7.b(r8, "Found a null instance of render view!");
        return;
    L15:
        return;
    L13:
        new Handler(this.a.getContainerContext().getMainLooper()).post(new ji(this, r6, r5));
    }

    @JavascriptInterface
    public final void expand(@Nullable final String r6, @Nullable final String r7) {
        l5 r0 = this.d;
        if (r0 == null) goto L6;
        String r2 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r2, "TAG");
        r0.c(r2, "expand called");
    L6:
        boolean r3 = true;
        if (this.b == 1) goto L42;
        ub r1 = this.a;
        if (r1 != null) goto L16;
        l5 r8 = this.d;
        if (r8 == null) goto L41;
        String r9 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r9, "TAG");
        r8.b(r9, "Found a null instance of render view!");
        return;
    L41:
        return;
    L16:
        if (r1.n() == true) goto L19;
        this.a.a("expand");
        return;
    L19:
        l5 r4 = this.d;
        if (r4 == null) goto L24;
        String r5 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r5, "TAG");
        r4.c(r5, Intrinsics.o("expand called. Url:", r7));
    L24:
        if (this.a.p() == false) goto L39;
        if (r7 == null) goto L36;
        if (r7.length() > 0) goto L30;
        r3 = false;
    L30:
        if (r3 == false) goto L36;
        if (kotlin.text.h.P(r7, "http", false, 2, null) == true) goto L36;
        this.a.b(r6, "Invalid URL", "expand");
        return;
    L36:
        if (URLUtil.isValidUrl(r7) == false) goto L38;
        this.a.l();
    L38:
        new Handler(this.a.getContainerContext().getMainLooper()).post(new ii(this, r7, r6));
        return;
    L39:
        this.a.b(r6, "Creative is not visible. Ignoring request.", "expand");
        return;
    }

    @JavascriptInterface
    public final void fireAdFailed(@Nullable String r9) {
        l5 r1 = this.d;     // Catch: Exception -> L13
        if (r1 == null) goto L7;
        String r2 = o6.a;     // Catch: Exception -> L13
        Intrinsics.checkNotNullExpressionValue(r2, "TAG");     // Catch: Exception -> L13
        r1.c(r2, "fireAdFailed called.");     // Catch: Exception -> L13
    L7:
        ub r3 = this.a;     // Catch: Exception -> L13
        ac r4 = r3.T;     // Catch: Exception -> L13
        if (r4 == null) goto L11;
        Map<String, Object> r5 = r4.a();     // Catch: Exception -> L13
        long r6 = r4.b;     // Catch: Exception -> L13
        ScheduledExecutorService r7 = me.a;     // Catch: Exception -> L13
        r5.put("latency", Long.valueOf(SystemClock.elapsedRealtime() - r6));     // Catch: Exception -> L13
        fd.a("FireAdFailed", r5, null, 4);     // Catch: Exception -> L13
    L11:
        r3.getListener().h(r3);     // Catch: Exception -> L13
        return;
    L13:
        e = move-exception;
        this.a.b(r9, "Unexpected error", "fireAdFailed");
        l5 r10 = this.d;
        if (r10 == null) goto L22;
        String r8 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r8, "TAG");
        r10.b(r8, Intrinsics.o("SDK encountered unexpected error in handling fireAdFailed() signal from creative; ", e.getMessage()));
        return;
    }

    @JavascriptInterface
    public final void fireAdReady(@Nullable String r6) {
        l5 r1 = this.d;     // Catch: Exception -> L9
        if (r1 == null) goto L7;
        String r2 = o6.a;     // Catch: Exception -> L9
        Intrinsics.checkNotNullExpressionValue(r2, "TAG");     // Catch: Exception -> L9
        r1.c(r2, "fireAdReady called.");     // Catch: Exception -> L9
    L7:
        this.a.k();     // Catch: Exception -> L9
        return;
    L9:
        e = move-exception;
        this.a.b(r6, "Unexpected error", "fireAdReady");
        l5 r7 = this.d;
        if (r7 == null) goto L18;
        String r3 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r3, "TAG");
        r7.b(r3, Intrinsics.o("SDK encountered unexpected error in handling fireAdReady() signal from creative; ", e.getMessage()));
        return;
    }

    @JavascriptInterface
    public final void fireComplete(@Nullable String r5) {
        l5 r6 = this.d;
        if (r6 == null) goto L6;
        String r1 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r6.c(r1, "fireComplete is called");
    L6:
        ub r7 = this.a;
        if (r7 != null) goto L13;
        l5 r8 = this.d;
        if (r8 == null) goto L26;
        String r2 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r2, "TAG");
        r8.b(r2, "Found a null instance of render view!");
        return;
    L26:
        return;
    L13:
        l5 r3 = r7.j;
        if (r3 == null) goto L17;
        String r4 = ub.P0;
        Intrinsics.checkNotNullExpressionValue(r4, "TAG");
        r3.a(r4, Intrinsics.o("completeFromInterActive ", r7));
    L17:
        c3 r9 = r7.I0;
        if (r9 == null) goto L21;
        r9.d();
    L21:
        l5 r10 = r7.j;
        if (r10 == null) goto L27;
        String r11 = ub.P0;
        Intrinsics.checkNotNullExpressionValue(r11, "TAG");
        r10.c(r11, "completeFromInterActive");
        return;
    }

    @JavascriptInterface
    public final void fireSkip(@Nullable String r5) {
        l5 r6 = this.d;
        if (r6 == null) goto L7;
        String r1 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r6.c(r1, "fireSkip is called");
    L7:
        if (this.a != null) goto L12;
        l5 r7 = this.d;
        if (r7 == null) goto L12;
        String r2 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r2, "TAG");
        r7.b(r2, "Found a null instance of render view!");
    L12:
        ub r8 = this.a;
        l5 r3 = r8.j;
        if (r3 == null) goto L16;
        String r4 = ub.P0;
        Intrinsics.checkNotNullExpressionValue(r4, "TAG");
        r3.a(r4, Intrinsics.o("skipFromInterActive ", r8));
    L16:
        c3 r9 = r8.I0;
        if (r9 == null) goto L20;
        r9.e();
    L20:
        l5 r10 = r8.j;
        if (r10 == null) goto L25;
        String r11 = ub.P0;
        Intrinsics.checkNotNullExpressionValue(r11, "TAG");
        r10.c(r11, "skipFromInterActive");
        return;
    }

    @JavascriptInterface
    @Nullable
    public final String getAdContext(@Nullable String r3) {
        l5 r4 = this.d;
        if (r4 == null) goto L6;
        String r0 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r0, "TAG");
        r4.c(r0, "getAdContext is called");
    L6:
        y r5 = this.a.getAdPodHandler();
        if (r5 != null) goto L10;
        return null;
    L10:
        return r5.e();
    }

    @JavascriptInterface
    public final void getBlob(@Nullable String r5, @Nullable String r6) {
        l5 r0 = this.d;
        if (r0 == null) goto L6;
        String r2 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r2, "TAG");
        r0.c(r2, "getBlob is called");
    L6:
        ub r1 = this.a;
        if (r1 != null) goto L13;
        l5 r7 = this.d;
        if (r7 == null) goto L24;
        String r8 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r8, "TAG");
        r7.b(r8, "Found a null instance of render view!");
        return;
    L24:
        return;
    L13:
        l5 r3 = r1.j;
        if (r3 == null) goto L17;
        String r4 = ub.P0;
        Intrinsics.checkNotNullExpressionValue(r4, "TAG");
        r3.c(r4, "getBlob");
    L17:
        if (r5 == null) goto L25;
        if (r6 == null) goto L26;
        c2 r9 = r1.W;
        if (r9 == null) goto L27;
        r9.a(r5, r6, r1, r1.getImpressionId());
        return;
    L27:
        return;
    L26:
        return;
    }

    @JavascriptInterface
    @NotNull
    public final String getCurrentPosition(@Nullable String r3) {
        l5 r4 = this.d;
        if (r4 == null) goto L6;
        String r0 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r0, "TAG");
        r4.c(r0, "getCurrentPosition called");
    L6:
        ub r5 = this.a;
        if (r5 != null) goto L14;
        l5 r6 = this.d;
        if (r6 == null) goto L36;
        String r1 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r6.b(r1, "Found a null instance of render view!");
        return "";
    L36:
        return "";
    L14:
        Object r7 = r5.getCurrentPositionMonitor();
        monitor-enter(r7);
        this.a.B = true;     // Catch: Throwable -> L25
        new Handler(this.a.getContainerContext().getMainLooper()).post(new si(this));     // Catch: Throwable -> L25
    L17:
        ub r2 = this.a;     // Catch: Throwable -> L25
        if (r2.B == false) goto L21;
        r2.getCurrentPositionMonitor().wait();     // Catch: InterruptedException -> L28 Throwable -> L25
        goto L17
    L21:
        Unit r8 = Unit.a;     // Catch: Throwable -> L25
        monitor-exit(r7);
        return r2.getCurrentPosition();
    L25:
        th = move-exception;
        throw th;
    }

    @JavascriptInterface
    public final int getCurrentRenderingIndex(@Nullable String r3) {
        l5 r4 = this.d;
        if (r4 == null) goto L7;
        String r0 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r0, "TAG");
        r4.c(r0, "getCurrentRenderingIndex is called");
    L7:
        return this.a.getCurrentRenderingPodAdIndex();
    }

    @JavascriptInterface
    @NotNull
    public final String getDefaultPosition(@Nullable String r3) {
        l5 r4 = this.d;
        if (r4 == null) goto L6;
        String r0 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r0, "TAG");
        r4.c(r0, "getDefaultPosition called");
    L6:
        ub r5 = this.a;
        if (r5 != null) goto L14;
        l5 r6 = this.d;
        if (r6 == null) goto L12;
        String r1 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r6.b(r1, "Found a null instance of render view!");
    L12:
        String r7 = new JSONObject().toString();
        Intrinsics.checkNotNullExpressionValue(r7, "JSONObject().toString()");
        return r7;
    L14:
        Object r8 = r5.getDefaultPositionMonitor();
        monitor-enter(r8);
        this.a.A = true;     // Catch: Throwable -> L25
        new Handler(this.a.getContainerContext().getMainLooper()).post(new hi(this));     // Catch: Throwable -> L25
    L17:
        ub r2 = this.a;     // Catch: Throwable -> L25
        if (r2.A == false) goto L21;
        r2.getDefaultPositionMonitor().wait();     // Catch: InterruptedException -> L28 Throwable -> L25
        goto L17
    L21:
        Unit r9 = Unit.a;     // Catch: Throwable -> L25
        monitor-exit(r8);
        return r2.getDefaultPosition();
    L25:
        th = move-exception;
        throw th;
    }

    @JavascriptInterface
    public final int getDeviceVolume(@Nullable String r7) {
        l5 r0 = this.d;
        if (r0 == null) goto L6;
        String r2 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r2, "TAG");
        r0.c(r2, "getDeviceVolume called");
    L6:
        ub r1 = this.a;
        if (r1 != null) goto L48;
        l5 r8 = this.d;
        if (r8 == null) goto L12;
        String r3 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r3, "TAG");
        r8.b(r3, "Found a null instance of render view!");
    L12:
        return -1;
    L48:
        f8 r4 = r1.getMediaProcessor();     // Catch: Exception -> L42
        if (r4 == null) goto L47;
        l5 r5 = r4.b;     // Catch: Exception -> L42
        if (r5 == null) goto L20;
        r5.a("MraidMediaProcessor", "deviceVolume");     // Catch: Exception -> L42
    L20:
        Context r6 = vc.d();     // Catch: Exception -> L42
        if (r6 == null) goto L50;
        ub r9 = r4.a;     // Catch: Exception -> L42
        if (r9 == null) goto L28;
        AdConfig.RenderingConfig r10 = r9.getRenderingConfig();     // Catch: Exception -> L42
        if (r10 == null) goto L28;
        boolean r11 = r10.getEnablePubMuteControl();     // Catch: Exception -> L42
    L30:
        if (r11 == true) goto L32;
    L34:
        Object r12 = r6.getSystemService("audio");     // Catch: Exception -> L42
        if ((r12 instanceof AudioManager) == false) goto L37;
        AudioManager r13 = (AudioManager) r12;     // Catch: Exception -> L42
    L38:
        if (r13 == null) goto L52;
        return r13.getStreamVolume(3);
    L52:
        return -1;
    L37:
        r13 = null;
        goto L38
    L32:
        if (vc.o() == false) goto L34;
        return 0;
    L28:
        r11 = false;
        goto L30
    L50:
        return -1;
    L47:
        return -1;
    L42:
        e = move-exception;
        this.a.b(r7, "Unexpected error", "getDeviceVolume");
        l5 r14 = this.d;
        if (r14 == null) goto L47;
        String r15 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r15, "TAG");
        r14.b(r15, Intrinsics.o("SDK encountered unexpected error in handling getDeviceVolume() request from creative; ", e.getMessage()));
        goto L47
    }

    @JavascriptInterface
    @NotNull
    public final String getExpandProperties(@Nullable String r4) {
        l5 r5 = this.d;
        if (r5 == null) goto L6;
        String r1 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r5.c(r1, "getExpandedProperties called");
    L6:
        ub r6 = this.a;
        if (r6 != null) goto L14;
        l5 r7 = this.d;
        if (r7 == null) goto L16;
        String r2 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r2, "TAG");
        r7.b(r2, "Found a null instance of render view!");
        return "";
    L16:
        return "";
    L14:
        o4 r8 = r6.getExpandProperties();
        Intrinsics.e(r8);
        return r8.b;
    }

    @JavascriptInterface
    public final int getMaxDeviceVolume(@Nullable String r6) {
        l5 r0 = this.d;
        if (r0 == null) goto L15;
        String r2 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r2, "TAG");
        r0.c(r2, "getMaxDeviceVolume called");
    L15:
        return u3.a.m();
    L8:
        e = move-exception;
        this.a.b(r6, "Unexpected error", "getMaxDeviceVolume");
        l5 r7 = this.d;
        if (r7 == null) goto L17;
        String r3 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r3, "TAG");
        r7.b(r3, Intrinsics.o("SDK encountered unexpected error in handling getMaxDeviceVolume() request from creative; ", e.getMessage()));
        return 0;
    L17:
        return 0;
    }

    @JavascriptInterface
    @NotNull
    public final String getMaxSize(@Nullable String r7) {
        l5 r0 = this.d;
        if (r0 == null) goto L6;
        String r1 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r0.c(r1, "getMaxSize called");
    L6:
        JSONObject r2 = new JSONObject();
        Activity r3 = this.a.getFullScreenActivity();     // Catch: Exception -> L44
        if (r3 != null) goto L17;
        Context r4 = this.a.getContainerContext();     // Catch: Exception -> L44
        if ((r4 instanceof Activity) == false) goto L12;
        Activity r5 = (Activity) r4;     // Catch: Exception -> L44
    L13:
        if (r5 == null) goto L15;
        r3 = (Activity) this.a.getContainerContext();     // Catch: Exception -> L44
        goto L17
    L15:
        return getScreenSize(r7);
    L12:
        r5 = null;
    L17:
        FrameLayout r6 = (FrameLayout) r3.findViewById(R.id.content);     // Catch: Exception -> L44
        int r8 = w3.b(r6.getWidth());     // Catch: Exception -> L44
        int r9 = w3.b(r6.getHeight());     // Catch: Exception -> L44
        if (this.a.getFullScreenActivity() == null) goto L52;
        if (r8 == 0) goto L21;
        if (r9 != 0) goto L52;
    L21:
        Intrinsics.checkNotNullExpressionValue(r6, "contentView");     // Catch: Exception -> L44
        a r10 = new a(r6, this.d);     // Catch: Exception -> L44
        r6.getViewTreeObserver().addOnGlobalLayoutListener(r10);     // Catch: Exception -> L44
        Boolean r11 = Boolean.FALSE;     // Catch: Exception -> L44
        monitor-enter(r11);     // Catch: Exception -> L44
        r11.wait();     // Catch: Throwable -> L25 InterruptedException -> L51
    L25:
        th = move-exception;
        throw th;     // Catch: Exception -> L44
    L27:
        int r12 = r10.c;     // Catch: Throwable -> L25
        int r13 = r10.d;     // Catch: Throwable -> L25
        Unit r14 = Unit.a;     // Catch: Throwable -> L25
        monitor-exit(r11);     // Catch: Exception -> L44
        r9 = r13;
        r8 = r12;
        goto L52
    L52:
        r2.put("width", r8);     // Catch: JSONException -> L34 Exception -> L44
        r2.put("height", r9);     // Catch: JSONException -> L34 Exception -> L44
    L39:
        l5 r15 = this.d;     // Catch: Exception -> L44
        if (r15 == null) goto L49;
        String r16 = o6.a;     // Catch: Exception -> L44
        Intrinsics.checkNotNullExpressionValue(r16, "TAG");     // Catch: Exception -> L44
        r15.c(r16, Intrinsics.o("getMaxSize called:", r2));     // Catch: Exception -> L44
    L49:
        String r17 = r2.toString();
        Intrinsics.checkNotNullExpressionValue(r17, "maxSize.toString()");
        return r17;
    L34:
        e = move-exception;
        l5 r18 = this.d;     // Catch: Exception -> L44
        if (r18 == null) goto L39;
        String r19 = o6.a;     // Catch: Exception -> L44
        Intrinsics.checkNotNullExpressionValue(r19, "TAG");     // Catch: Exception -> L44
        r18.a(r19, "Error while creating max size Json.", e);     // Catch: Exception -> L44
    L44:
        e = move-exception;
        this.a.b(r7, "Unexpected error", "getMaxSize");
        l5 r20 = this.d;
        if (r20 == null) goto L49;
        String r21 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r21, "TAG");
        r20.b(r21, Intrinsics.o("SDK encountered unexpected error in handling getMaxSize() request from creative; ", e.getMessage()));
        goto L49
    }

    @JavascriptInterface
    @NotNull
    public final String getOrientation(@Nullable String r3) {
        l5 r4 = this.d;
        if (r4 == null) goto L6;
        String r0 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r0, "TAG");
        r4.c(r0, "getOrientation called");
    L6:
        byte r5 = w3.a.h();
        if (r5 != 1) goto L10;
        return "0";
    L10:
        if (r5 != 3) goto L13;
        return "90";
    L13:
        if (r5 != 2) goto L16;
        return "180";
    L16:
        if (r5 != 4) goto L18;
        return "270";
    L18:
        return "-1";
    }

    @JavascriptInterface
    @NotNull
    public final String getOrientationProperties(@Nullable String r4) {
        xa r5 = this.c;
        if (r5 != null) goto L5;
        String r6 = null;
    L6:
        l5 r0 = this.d;
        if (r0 == null) goto L10;
        String r1 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r0.c(r1, Intrinsics.o("getOrientationProperties called: ", r6));
    L10:
        Intrinsics.e(r6);
        return r6;
    L5:
        r6 = r5.d;
        goto L6
    }

    @JavascriptInterface
    @NotNull
    public final String getPlacementType(@Nullable String r3) {
        l5 r4 = this.d;
        if (r4 == null) goto L7;
        String r0 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r0, "TAG");
        r4.c(r0, "getPlacementType called");
    L7:
        if (1 != this.b) goto L9;
        return "interstitial";
    L9:
        return "inline";
    }

    @JavascriptInterface
    @NotNull
    public final String getPlatform(@Nullable String r3) {
        l5 r4 = this.d;
        if (r4 == null) goto L8;
        String r0 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r0, "TAG");
        r4.c(r0, "getPlatform. Platform:android");
        return "android";
    L8:
        return "android";
    }

    @JavascriptInterface
    @NotNull
    public final String getPlatformVersion(@Nullable String r4) {
        String r5 = String.valueOf(Build.VERSION.SDK_INT);
        l5 r0 = this.d;
        if (r0 == null) goto L6;
        String r1 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r0.c(r1, Intrinsics.o("getPlatformVersion. Version:", r5));
    L6:
        return r5;
    }

    @JavascriptInterface
    @NotNull
    public final String getRenderableAdIndexes(@Nullable String r4) {
        l5 r5 = this.d;
        if (r5 == null) goto L6;
        String r1 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r5.c(r1, "getRenderableAdIndexes is called");
    L6:
        JSONArray r6 = this.a.getRenderableAdIndexes();
        l5 r2 = this.d;
        if (r2 == null) goto L10;
        String r3 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r3, "TAG");
        r2.c(r3, Intrinsics.o("renderableAdIndexes called:", r6));
    L10:
        String r7 = r6.toString();
        Intrinsics.checkNotNullExpressionValue(r7, "renderableAdIndexes.toString()");
        return r7;
    }

    @JavascriptInterface
    @NotNull
    public final String getResizeProperties(@Nullable String r4) {
        l5 r5 = this.d;
        if (r5 == null) goto L6;
        String r1 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r5.c(r1, "getResizeProperties called");
    L6:
        ub r6 = this.a;
        if (r6 != null) goto L13;
        l5 r7 = this.d;
        if (r7 == null) goto L12;
        String r2 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r2, "TAG");
        r7.b(r2, "Found a null instance of render view!");
    L12:
        return "";
    L13:
        fc r8 = r6.getResizeProperties();
        if (r8 == null) goto L24;
        JSONObject r9 = new m6().a(r8);
        if (r9 == null) goto L25;
        String r10 = r9.toString();
        if (r10 != null) goto L23;
        return "";
    L23:
        return r10;
    L25:
        return "";
    L24:
        return "";
    }

    @JavascriptInterface
    @Nullable
    public final String getSafeArea(@Nullable String r5) {
        ub r6 = this.a;
        if (r6.E0 == true) goto L5;
        return null;
    L5:
        Integer r7 = r6.getNavBarTypeViaSettings();
        if (r7 != null) goto L8;
        r7 = this.a.getNavBarTypeViaInsets();
    L8:
        JSONObject r8 = this.a.getSafeArea().get(r7);
        l5 r0 = this.d;
        if (r0 == null) goto L12;
        String r2 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r2, "TAG");
        r0.c(r2, Intrinsics.o("getSafeArea called:", r8));
    L12:
        if (r8 != null) goto L15;
        return null;
    L15:
        return r8.toString();
    }

    @JavascriptInterface
    @NotNull
    public final String getScreenSize(@Nullable String r7) {
        JSONObject r1 = new JSONObject();
        w3 r3 = w3.a;     // Catch: Exception -> L5 JSONException -> L10
        r1.put("width", r3.i().a);     // Catch: Exception -> L5 JSONException -> L10
        r1.put("height", r3.i().b);     // Catch: Exception -> L5 JSONException -> L10
    L5:
        e = move-exception;
        this.a.b(r7, "Unexpected error", "getScreenSize");
        l5 r8 = this.d;
        if (r8 == null) goto L11;
        String r4 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r4, "TAG");
        r8.b(r4, Intrinsics.o("SDK encountered unexpected error while getting screen dimensions; ", e.getMessage()));
    L11:
        String r9 = r1.toString();
        Intrinsics.checkNotNullExpressionValue(r9, "screenSize.toString()");
        l5 r2 = this.d;
        if (r2 == null) goto L15;
        String r5 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r5, "TAG");
        r2.c(r5, Intrinsics.o("getScreenSize called:", r9));
    L15:
        return r9;
    }

    @JavascriptInterface
    @NotNull
    public final String getSdkVersion(@Nullable String r3) {
        l5 r4 = this.d;
        if (r4 == null) goto L8;
        String r0 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r0, "TAG");
        r4.c(r0, "getSdkVersion called. Version:10.7.5");
        return BuildConfig.NETWORK_VERSION;
    L8:
        return BuildConfig.NETWORK_VERSION;
    }

    @JavascriptInterface
    public final long getShowTimeStamp(@Nullable String r6) {
        l5 r7 = this.d;
        if (r7 == null) goto L6;
        String r1 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r7.c(r1, "getShowTimeStamp is called");
    L6:
        long r2 = this.a.getShowTimeStamp();
        l5 r8 = this.d;
        if (r8 == null) goto L10;
        String r3 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r3, "TAG");
        r8.c(r3, Intrinsics.o("getShowTimeStamp is ", Long.valueOf(r2)));
    L10:
        return r2;
    }

    @JavascriptInterface
    @NotNull
    public final String getState(@Nullable String r4) {
        String r5 = this.a.getViewState();
        Locale r0 = Locale.ENGLISH;
        Intrinsics.checkNotNullExpressionValue(r0, "ENGLISH");
        if (r5 == null) goto L10;
        String r6 = r5.toLowerCase(r0);
        Intrinsics.checkNotNullExpressionValue(r6, "(this as java.lang.String).toLowerCase(locale)");
        l5 r1 = this.d;
        if (r1 == null) goto L8;
        String r2 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r2, "TAG");
        r1.a(r2, Intrinsics.o("getState called:", r6));
    L8:
        return r6;
    L10:
        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
    }

    @JavascriptInterface
    @NotNull
    public final String getVersion(@Nullable String r3) {
        l5 r4 = this.d;
        if (r4 == null) goto L8;
        String r0 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r0, "TAG");
        r4.c(r0, "getVersion called. Version:2.0");
        return "2.0";
    L8:
        return "2.0";
    }

    @JavascriptInterface
    public final void impressionFired(@Nullable String r4) {
        l5 r5 = this.d;
        if (r5 == null) goto L6;
        String r1 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r5.c(r1, "impressionFired is called");
    L6:
        ub r6 = this.a;
        l5 r2 = r6.j;
        if (r2 == null) goto L10;
        String r3 = ub.P0;
        Intrinsics.checkNotNullExpressionValue(r3, "TAG");
        r2.c(r3, Intrinsics.o("onImpressionFired ", r6));
    L10:
        r6.r();
        r6.getListener().a(r6.getTelemetryOnAdImpression());
    }

    @JavascriptInterface
    public final void incentCompleted(@Nullable String r10, @Nullable String r11) {
        l5 r0 = this.d;
        if (r0 == null) goto L7;
        String r2 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r2, "TAG");
        r0.c(r2, Intrinsics.o("incentCompleted called. IncentData:", r11));
    L7:
        if (r11 == null) goto L41;
        JSONObject r4 = new JSONObject(r11);     // Catch: JSONException -> L32
        HashMap<Object, Object> r12 = new HashMap();     // Catch: JSONException -> L32
        Iterator<String> r5 = r4.keys();     // Catch: JSONException -> L32
        Intrinsics.checkNotNullExpressionValue(r5, "json.keys()");     // Catch: JSONException -> L32
    L18:
        if (r5.hasNext() == false) goto L43;
        String r6 = r5.next();     // Catch: JSONException -> L32
        if (r6 == null) goto L23;
        String r7 = r6;     // Catch: JSONException -> L32
        Object r8 = r4.get(r7);     // Catch: JSONException -> L32
        Intrinsics.checkNotNullExpressionValue(r8, "value");     // Catch: JSONException -> L32
        r12.put(r7, r8);     // Catch: JSONException -> L32
        goto L18
    L23:
        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");     // Catch: JSONException -> L32
    L43:
        this.a.getListener().b(r12);     // Catch: Exception -> L26
    L50:
        return;
    L26:
        e = move-exception;
        this.a.b(r10, "Unexpected error", "incentCompleted");     // Catch: JSONException -> L32
        l5 r9 = this.d;     // Catch: JSONException -> L32
        if (r9 == null) goto L49;
        String r13 = o6.a;     // Catch: JSONException -> L32
        Intrinsics.checkNotNullExpressionValue(r13, "TAG");     // Catch: JSONException -> L32
        r9.b(r13, Intrinsics.o("SDK encountered unexpected error in handling onUserInteraction() signal from creative; ", e.getMessage()));     // Catch: JSONException -> L32
        return;
    L49:
        return;
    L32:
        this.a.getListener().b(new HashMap());     // Catch: Exception -> L34
        return;
    L34:
        e = move-exception;
        this.a.b(r10, "Unexpected error", "incentCompleted");
        l5 r14 = this.d;
        if (r14 == null) goto L53;
        String r3 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r3, "TAG");
        r14.b(r3, Intrinsics.o("SDK encountered unexpected error in handling onUserInteraction() signal from creative; ", e.getMessage()));
        return;
    L53:
        return;
    L41:
        this.a.getListener().b(new HashMap());     // Catch: Exception -> L10
        return;
    L10:
        e = move-exception;
        this.a.b(r10, "Unexpected error", "incentCompleted");
        l5 r15 = this.d;
        if (r15 == null) goto L48;
        String r16 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r16, "TAG");
        r15.b(r16, Intrinsics.o("SDK encountered unexpected error in handling onUserInteraction() signal from creative; ", e.getMessage()));
        return;
    }

    @JavascriptInterface
    public final boolean isBackButtonDisabled(@Nullable String r4) {
        l5 r5 = this.d;
        if (r5 == null) goto L6;
        String r1 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r5.c(r1, "isBackButtonDisabled called");
    L6:
        ub r6 = this.a;
        if (r6 != null) goto L15;
        l5 r7 = this.d;
        if (r7 == null) goto L16;
        String r2 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r2, "TAG");
        r7.b(r2, "Found a null instance of render view!");
        return false;
    L16:
        return false;
    L15:
        return r6.G;
    }

    @JavascriptInterface
    @NotNull
    public final String isDeviceMuted(@Nullable String r5) {
        l5 r6 = this.d;
        if (r6 == null) goto L7;
        String r1 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r6.c(r1, "isDeviceMuted called");
    L7:
        if (this.a != null) goto L14;
        l5 r7 = this.d;
        if (r7 == null) goto L44;
        String r2 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r2, "TAG");
        r7.b(r2, "Found a null instance of render view!");
        return "false";
    L44:
        return "false";
    L14:
        l5 r8 = this.d;
        if (r8 == null) goto L18;
        String r3 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r3, "TAG");
        r8.c(r3, "JavaScript called: isDeviceMuted()");
    L18:
        boolean r9 = false;
        f8 r4 = this.a.getMediaProcessor();     // Catch: Exception -> L35
        Intrinsics.e(r4);     // Catch: Exception -> L35
        l5 r10 = r4.b;     // Catch: Exception -> L35
        if (r10 == null) goto L23;
        r10.a("MraidMediaProcessor", "isVolumeMuted");     // Catch: Exception -> L35
    L23:
        Context r11 = vc.d();     // Catch: Exception -> L35
        if (r11 == null) goto L41;
        Object r12 = r11.getSystemService("audio");     // Catch: Exception -> L35
        if ((r12 instanceof AudioManager) == false) goto L29;
        AudioManager r13 = (AudioManager) r12;     // Catch: Exception -> L35
    L30:
        if (r13 == null) goto L41;
        if (2 == r13.getRingerMode()) goto L41;
        r9 = true;
        goto L41
    L29:
        r13 = null;
    L41:
        return String.valueOf(r9);
    L35:
        e = move-exception;
        l5 r14 = this.d;
        if (r14 == null) goto L41;
        String r15 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r15, "TAG");
        r14.b(r15, Intrinsics.o("SDK encountered unexpected error in checking if device is muted; ", e.getMessage()));
        goto L41
    }

    @JavascriptInterface
    @NotNull
    public final String isHeadphonePlugged(@Nullable String r5) {
        l5 r6 = this.d;
        if (r6 == null) goto L7;
        String r1 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r6.c(r1, "isHeadphonePlugged called");
    L7:
        if (this.a != null) goto L14;
        l5 r7 = this.d;
        if (r7 == null) goto L39;
        String r2 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r2, "TAG");
        r7.b(r2, "Found a null instance of render view!");
        return "false";
    L39:
        return "false";
    L14:
        l5 r8 = this.d;
        if (r8 == null) goto L18;
        String r3 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r3, "TAG");
        r8.c(r3, "JavaScript called: isHeadphonePlugged()");
    L18:
        boolean r9 = false;
        f8 r4 = this.a.getMediaProcessor();     // Catch: Exception -> L30
        Intrinsics.e(r4);     // Catch: Exception -> L30
        r4.getClass();     // Catch: Exception -> L30
        Context r10 = vc.d();     // Catch: Exception -> L30
        if (r10 == null) goto L36;
        Object r11 = r10.getSystemService("audio");     // Catch: Exception -> L30
        if ((r11 instanceof AudioManager) == false) goto L25;
        AudioManager r12 = (AudioManager) r11;     // Catch: Exception -> L30
    L26:
        if (r12 == null) goto L36;
        if (r12.isWiredHeadsetOn() == false) goto L36;
        r9 = true;
        goto L36
    L25:
        r12 = null;
    L36:
        return String.valueOf(r9);
    L30:
        e = move-exception;
        l5 r13 = this.d;
        if (r13 == null) goto L36;
        String r14 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r14, "TAG");
        r13.b(r14, Intrinsics.o("SDK encountered unexpected error in checking if headphones are plugged-in; ", e.getMessage()));
        goto L36
    }

    @JavascriptInterface
    public final boolean isViewable(@Nullable String r4) {
        l5 r5 = this.d;
        if (r5 == null) goto L6;
        String r1 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r5.c(r1, "isViewable called");
    L6:
        ub r6 = this.a;
        if (r6 != null) goto L15;
        l5 r7 = this.d;
        if (r7 == null) goto L16;
        String r2 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r2, "TAG");
        r7.b(r2, "Found a null instance of render view!");
        return false;
    L16:
        return false;
    L15:
        return r6.p();
    }

    @JavascriptInterface
    public final void loadAd(@Nullable String r5, int r6) {
        l5 r7 = this.d;
        if (r7 == null) goto L6;
        String r1 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r7.c(r1, "loadAd is called");
    L6:
        ub r8 = this.a;
        l5 r2 = r8.j;
        if (r2 == null) goto L11;
        String r3 = ub.P0;
        Intrinsics.checkNotNullExpressionValue(r3, "TAG");
        r2.c(r3, Intrinsics.o("loadPodAd ", r8));
    L11:
        if (r8.p() == false) goto L15;
        y r4 = r8.d0;
        if (r4 == null) goto L15;
        r4.a(r6, r8);
        return;
    L15:
        l5 r9 = r8.j;
        if (r9 == null) goto L19;
        String r10 = ub.P0;
        Intrinsics.checkNotNullExpressionValue(r10, "TAG");
        r9.b(r10, "Cannot load index pod ad as the current ad is not viewable");
    L19:
        r8.a(false);
    }

    @JavascriptInterface
    public final void log(@Nullable String r5, @NotNull String r6) {
        Intrinsics.checkNotNullParameter(r6, CrashHianalyticsData.MESSAGE);
        l5 r7 = this.d;
        if (r7 == null) goto L6;
        String r0 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r0, "TAG");
        r7.a(r0, Intrinsics.o("Log called. Message:", r6));
    L6:
        ub r8 = this.a;
        r8.getClass();
        ub.c r1 = ub.N0;
        r1.getClass();
        if (ub.R0.getValue(r1, ub.c.a[0]).booleanValue() == false) goto L12;
        if (r6 == null) goto L13;
        r8.getListener().b(r6);
        return;
    L13:
        return;
    }

    @JavascriptInterface
    public final void logTelemetryEvent(@Nullable String r7, @Nullable String r8, @Nullable String r9) {
        if (r8 != null) goto L9;
        l5 r10 = this.d;
        if (r10 == null) goto L42;
        String r11 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r11, "TAG");
        r10.b(r11, "eventType is null");
        return;
    L42:
        return;
    L9:
        l5 r0 = this.d;
        if (r0 == null) goto L13;
        String r1 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r0.c(r1, Intrinsics.o("logTelemetryEvent is called: ", r8));
    L13:
        ub r12 = this.a;
        r12.getClass();
        Intrinsics.checkNotNullParameter(r8, "eventType");
        ac r13 = r12.T;
        if (r13 == null) goto L44;
        Intrinsics.checkNotNullParameter(r8, "eventType");
        if (r13.d.get() == true) goto L45;
        boolean r2 = true;
        if (r13.c.decrementAndGet() > 0) goto L22;
        r13.d.set(true);
        Map<String, Object> r14 = r13.a();
        long r3 = r13.b;
        ScheduledExecutorService r15 = me.a;
        r14.put("latency", Long.valueOf(SystemClock.elapsedRealtime() - r3));
        fd.a("TemplateEventDropped", r14, null, 4);
        return;
    L22:
        if (r9 != null) goto L40;
    L29:
        Map r4 = kotlin.collections.j0.m(new Pair[]{kotlin.o.a("plType", String.valueOf(r13.a.a.m())), kotlin.o.a("markupType", r13.a.b), kotlin.o.a("networkType", u3.q())});
        if (r9 == null) goto L33;
        r4.put("payload", r9);
    L33:
        if (r13.a.c.length() > 0) goto L36;
        r2 = false;
    L36:
        if (r2 == false) goto L38;
        r4.put("metadataBlob", r13.a.c);
    L38:
        fd.a(r8, r4, id.b);
        return;
    L40:
        if (new JSONObject(r9).length() != 0) goto L29;
    L28:
        r9 = null;
    L26:
        e = move-exception;
        Log.e(fd.b, Intrinsics.o("Error parsing JSON: ", e));
        goto L28
    L45:
        return;
    }

    @JavascriptInterface
    public final void onAudioStateChanged(@Nullable String r4, int r5) {
        l5 r6 = this.d;
        if (r6 == null) goto L6;
        String r0 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r0, "TAG");
        r6.c(r0, Intrinsics.o("onAudioStateChanged is called: ", Integer.valueOf(r5)));
    L6:
        com.inmobi.ads.banner.a r7 = com.inmobi.ads.banner.a.c.get(r5);
        if (r7 != null) goto L10;
        r7 = com.inmobi.ads.banner.a.d;
    L10:
        if (r7 == com.inmobi.ads.banner.a.d) goto L13;
        this.a.getListener().a(r7);
        return;
    }

    @JavascriptInterface
    public final void onOrientationChange(@Nullable String r3) {
        l5 r4 = this.d;
        if (r4 == null) goto L7;
        String r0 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r0, "TAG");
        r4.c(r0, ">>> onOrientationChange() >>> This API is deprecated!");
        return;
    }

    @JavascriptInterface
    public final void onUserAudioMuteInteraction(@Nullable String r4, boolean r5) {
        l5 r6 = this.d;
        if (r6 == null) goto L6;
        String r0 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r0, "TAG");
        r6.c(r0, Intrinsics.o("onAudioMuteInteraction is called: ", Boolean.valueOf(r5)));
    L6:
        this.a.getListener().a(r5);
    }

    @JavascriptInterface
    public final void onUserInteraction(@Nullable String r10, @Nullable String r11) {
        l5 r0 = this.d;
        if (r0 == null) goto L6;
        String r2 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r2, "TAG");
        r0.c(r2, "onUserInteraction called");
    L6:
        ub r1 = this.a;
        if (r1 != null) goto L9;
    L12:
        l5 r3 = this.d;
        if (r3 == null) goto L17;
        String r4 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r4, "TAG");
        r3.c(r4, Intrinsics.o("onUserInteraction called. Params:", r11));
    L17:
        if (r11 == null) goto L51;
        JSONObject r5 = new JSONObject(r11);     // Catch: JSONException -> L42
        HashMap<Object, Object> r12 = new HashMap();     // Catch: JSONException -> L42
        Iterator<String> r6 = r5.keys();     // Catch: JSONException -> L42
        Intrinsics.checkNotNullExpressionValue(r6, "json.keys()");     // Catch: JSONException -> L42
    L28:
        if (r6.hasNext() == false) goto L53;
        String r7 = r6.next();     // Catch: JSONException -> L42
        if (r7 == null) goto L33;
        String r8 = r7;     // Catch: JSONException -> L42
        Object r9 = r5.get(r8);     // Catch: JSONException -> L42
        Intrinsics.checkNotNullExpressionValue(r9, "value");     // Catch: JSONException -> L42
        r12.put(r8, r9);     // Catch: JSONException -> L42
        goto L28
    L33:
        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");     // Catch: JSONException -> L42
    L53:
        this.a.getListener().a(r12);     // Catch: Exception -> L36
    L60:
        return;
    L36:
        e = move-exception;
        this.a.b(r10, "Unexpected error", "onUserInteraction");     // Catch: JSONException -> L42
        l5 r13 = this.d;     // Catch: JSONException -> L42
        if (r13 == null) goto L59;
        String r14 = o6.a;     // Catch: JSONException -> L42
        Intrinsics.checkNotNullExpressionValue(r14, "TAG");     // Catch: JSONException -> L42
        r13.b(r14, Intrinsics.o("SDK encountered unexpected error in handling onUserInteraction() signal from creative; ", e.getMessage()));     // Catch: JSONException -> L42
        return;
    L59:
        return;
    L42:
        this.a.getListener().a(new HashMap());     // Catch: Exception -> L44
        return;
    L44:
        e = move-exception;
        this.a.b(r10, "Unexpected error", "onUserInteraction");
        l5 r15 = this.d;
        if (r15 == null) goto L63;
        String r16 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r16, "TAG");
        r15.b(r16, Intrinsics.o("SDK encountered unexpected error in handling onUserInteraction() signal from creative; ", e.getMessage()));
        return;
    L63:
        return;
    L51:
        this.a.getListener().a(new HashMap());     // Catch: Exception -> L20
        return;
    L20:
        e = move-exception;
        this.a.b(r10, "Unexpected error", "onUserInteraction");
        l5 r17 = this.d;
        if (r17 == null) goto L58;
        String r18 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r18, "TAG");
        r17.b(r18, Intrinsics.o("SDK encountered unexpected error in handling onUserInteraction() signal from creative; ", e.getMessage()));
        return;
    L58:
        return;
    L9:
        if (r1.n() == true) goto L12;
        this.a.a("onUserInteraction");
    }

    @JavascriptInterface
    public final void open(@Nullable final String r8, @Nullable final String r9) {
        l5 r0 = this.d;
        if (r0 == null) goto L6;
        String r1 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r0.c(r1, "open called");
    L6:
        String r2 = x6.h.a(r9, this.a.getLandingPageHandler().b.b);
        this.a.getLandingPageHandler().a("clickStartCalled", kotlin.collections.j0.m(new Pair[]{kotlin.o.a("trigger", r2)}));
        if (this.a.n() == true) goto L10;
        this.a.a("open");
        this.a.getLandingPageHandler().a("landingsStartFailed", kotlin.collections.j0.m(new Pair[]{kotlin.o.a("errorCode", 8), kotlin.o.a("trigger", r2)}));
        return;
    L10:
        this.a.l();
        ed.a(new oi(this, r8, r9));
    }

    @JavascriptInterface
    public final void openEmbedded(@Nullable final String r4, @Nullable final String r5) {
        l5 r0 = this.d;
        if (r0 == null) goto L7;
        String r1 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r0.c(r1, "openEmbedded called");
    L7:
        if (this.a.n() == true) goto L10;
        this.a.a("openEmbedded");
        return;
    L10:
        this.a.l();
        ed.a(new ri(this, r4, r5));
    }

    @JavascriptInterface
    public final void openExternal(@Nullable String r6, @NotNull String r7, @Nullable String r8) {
        Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.Notification.URL);
        l5 r0 = this.d;
        if (r0 == null) goto L6;
        String r2 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r2, "TAG");
        r0.c(r2, "open External");
    L6:
        ub r1 = this.a;
        if (r1 != null) goto L14;
        l5 r9 = this.d;
        if (r9 == null) goto L35;
        String r10 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r10, "TAG");
        r9.b(r10, "Found a null instance of render view!");
        return;
    L35:
        return;
    L14:
        if (r1.n() == true) goto L17;
        this.a.a("openExternal");
        return;
    L17:
        this.a.l();
        l5 r3 = this.d;
        if (r3 == null) goto L21;
        String r4 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r4, "TAG");
        r3.c(r4, Intrinsics.o("openExternal called with url: ", r7));
    L21:
        x6 r5 = this.a.getLandingPageHandler();
        r5.getClass();
        Intrinsics.checkNotNullParameter("openExternal", "api");
        if (r7 == null) goto L24;
        r5.a("openExternal", r6, r7, r8);
        return;
    L24:
        if (r8 == null) goto L26;
        r5.a("openExternal", r6, r8, null);
        return;
    L26:
        w6 r11 = r5.d;
        if (r11 == null) goto L30;
        r11.a(r6, "Empty url and fallback url", "openExternal");
    L30:
        l5 r12 = r5.g;
        if (r12 == null) goto L38;
        Intrinsics.checkNotNullExpressionValue("x6", "TAG");
        r12.b("x6", "Empty deeplink and fallback urls");
        return;
    }

    @JavascriptInterface
    public final void openWithoutTracker(@Nullable final String r10, @Nullable final String r11) {
        l5 r0 = this.d;
        if (r0 == null) goto L6;
        String r2 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r2, "TAG");
        r0.c(r2, "openWithoutTracker called");
    L6:
        String r1 = x6.h.a(r11, this.a.getLandingPageHandler().b.b);
        this.a.getLandingPageHandler().a("clickStartCalled", new HashMap());
        ub r3 = this.a;
        if (r3 != null) goto L15;
        l5 r12 = this.d;
        if (r12 == null) goto L12;
        String r13 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r13, "TAG");
        r12.b(r13, "Found a null instance of render view!");
    L12:
        this.a.getLandingPageHandler().a("landingsStartFailed", kotlin.collections.j0.m(new Pair[]{kotlin.o.a("errorCode", 11), kotlin.o.a("trigger", r1)}));
        return;
    L15:
        if (r3.n() == true) goto L18;
        this.a.a("openWithoutTracker");
        this.a.getLandingPageHandler().a("landingsStartFailed", kotlin.collections.j0.m(new Pair[]{kotlin.o.a("errorCode", 8), kotlin.o.a("trigger", r1)}));
        return;
    L18:
        ed.a(new qi(this, r10, r11));
    }

    @JavascriptInterface
    public final void ping(@Nullable String r10, @Nullable String r11, boolean r12) {
        l5 r0 = this.d;
        if (r0 == null) goto L7;
        String r2 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r2, "TAG");
        r0.c(r2, "ping called");
    L7:
        if (this.a != null) goto L14;
        l5 r13 = this.d;
        if (r13 == null) goto L64;
        String r14 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r14, "TAG");
        r13.b(r14, "Found a null instance of render view!");
        return;
    L64:
        return;
    L14:
        if (r11 == null) goto L50;
        int r3 = r11.length() - 1;
        boolean r4 = false;
        int r5 = 0;
        boolean r6 = false;
    L16:
        if (r5 > r3) goto L32;
        if (r6 == true) goto L19;
        int r7 = r5;
    L21:
        if (Intrinsics.h(r11.charAt(r7), 32) > 0) goto L23;
        boolean r8 = true;
    L24:
        if (r6 == false) goto L25;
        if (r8 == false) goto L32;
        r3 = r3 - 1;
        goto L16
    L25:
        if (r8 == false) goto L26;
        r5 = r5 + 1;
        goto L16
    L26:
        r6 = true;
        goto L16
    L23:
        r8 = false;
        goto L24
    L19:
        r7 = r3;
    L32:
        if (r11.subSequence(r5, r3 + 1).toString().length() != 0) goto L34;
        r4 = true;
    L34:
        if (r4 == true) goto L50;
        if (URLUtil.isValidUrl(r11) == false) goto L50;
        l5 r9 = this.d;
        if (r9 == null) goto L52;
        String r15 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r15, "TAG");
        r9.c(r15, "JavaScript called ping() URL: >>> " + r11 + " <<<");
    L52:
        m2.a.a(r11, r12, this.d);     // Catch: Exception -> L44
        return;
    L44:
        e = move-exception;
        this.a.b(r10, "Unexpected error", "ping");
        p7.a((byte) 1, "InMobi", "Failed to fire ping; SDK encountered unexpected error");
        l5 r16 = this.d;
        if (r16 == null) goto L66;
        String r17 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r17, "TAG");
        r16.b(r17, Intrinsics.o("SDK encountered unexpected error in handling ping() request from creative; ", e.getMessage()));
        return;
    L66:
        return;
    L50:
        this.a.b(r10, Intrinsics.o("Invalid URL:", r11), "ping");
    }

    @JavascriptInterface
    public final void pingInWebView(@Nullable String r10, @Nullable String r11, boolean r12) {
        l5 r0 = this.d;
        if (r0 == null) goto L7;
        String r2 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r2, "TAG");
        r0.c(r2, "openInWebView called");
    L7:
        if (this.a != null) goto L14;
        l5 r13 = this.d;
        if (r13 == null) goto L64;
        String r14 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r14, "TAG");
        r13.b(r14, "Found a null instance of render view!");
        return;
    L64:
        return;
    L14:
        if (r11 == null) goto L50;
        int r3 = r11.length() - 1;
        boolean r4 = false;
        int r5 = 0;
        boolean r6 = false;
    L16:
        if (r5 > r3) goto L32;
        if (r6 == true) goto L19;
        int r7 = r5;
    L21:
        if (Intrinsics.h(r11.charAt(r7), 32) > 0) goto L23;
        boolean r8 = true;
    L24:
        if (r6 == false) goto L25;
        if (r8 == false) goto L32;
        r3 = r3 - 1;
        goto L16
    L25:
        if (r8 == false) goto L26;
        r5 = r5 + 1;
        goto L16
    L26:
        r6 = true;
        goto L16
    L23:
        r8 = false;
        goto L24
    L19:
        r7 = r3;
    L32:
        if (r11.subSequence(r5, r3 + 1).toString().length() != 0) goto L34;
        r4 = true;
    L34:
        if (r4 == true) goto L50;
        if (URLUtil.isValidUrl(r11) == false) goto L50;
        l5 r9 = this.d;
        if (r9 == null) goto L52;
        String r15 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r15, "TAG");
        r9.c(r15, "JavaScript called pingInWebView() URL: >>> " + r11 + " <<<");
    L52:
        m2.a.b(r11, r12, this.d);     // Catch: Exception -> L44
        return;
    L44:
        e = move-exception;
        this.a.b(r10, "Unexpected error", "pingInWebView");
        p7.a((byte) 1, "InMobi", "Failed to fire ping; SDK encountered unexpected error");
        l5 r16 = this.d;
        if (r16 == null) goto L66;
        String r17 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r17, "TAG");
        r16.b(r17, Intrinsics.o("SDK encountered unexpected error in handling pingInWebView() request from creative; ", e.getMessage()));
        return;
    L66:
        return;
    L50:
        this.a.b(r10, Intrinsics.o("Invalid URL:", r11), "pingInWebView");
    }

    @JavascriptInterface
    public final void playVideo(@Nullable final String r9, @Nullable final String r10) {
        if (this.a != null) goto L9;
        l5 r11 = this.d;
        if (r11 == null) goto L58;
        String r12 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r12, "TAG");
        r11.b(r12, "Found a null instance of render view!");
        return;
    L58:
        return;
    L9:
        if (r10 == null) goto L46;
        boolean r2 = true;
        int r0 = r10.length() - 1;
        int r4 = 0;
        boolean r5 = false;
    L11:
        if (r4 > r0) goto L27;
        if (r5 == true) goto L14;
        int r6 = r4;
    L16:
        if (Intrinsics.h(r10.charAt(r6), 32) > 0) goto L18;
        boolean r7 = true;
    L19:
        if (r5 == false) goto L20;
        if (r7 == false) goto L27;
        r0 = r0 - 1;
        goto L11
    L20:
        if (r7 == false) goto L21;
        r4 = r4 + 1;
        goto L11
    L21:
        r5 = true;
        goto L11
    L18:
        r7 = false;
        goto L19
    L14:
        r6 = r0;
    L27:
        if (r10.subSequence(r4, r0 + 1).toString().length() == 0) goto L30;
        r2 = false;
    L30:
        if (r2 == true) goto L46;
        if (kotlin.text.h.P(r10, "http", false, 2, null) == false) goto L46;
        if (kotlin.text.h.y(r10, "mp4", false, 2, null) == false) goto L36;
    L40:
        l5 r1 = this.d;
        if (r1 == null) goto L44;
        String r3 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r3, "TAG");
        r1.c(r3, "JavaScript called: playVideo (" + r10 + ')');
    L44:
        new Handler(this.a.getContainerContext().getMainLooper()).post(new ki(this, r9, r10));
        return;
    L36:
        if (kotlin.text.h.y(r10, "avi", false, 2, null) == true) goto L40;
        if (kotlin.text.h.y(r10, "m4v", false, 2, null) == true) goto L40;
    L46:
        this.a.b(r9, "Null or empty or invalid media playback URL supplied", "playVideo");
    }

    @JavascriptInterface
    public final void registerBackButtonPressedEventListener(@Nullable String r6) {
        l5 r0 = this.d;
        if (r0 == null) goto L6;
        String r2 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r2, "TAG");
        r0.c(r2, "registerBackButtonPressedEventListener called");
    L6:
        ub r1 = this.a;
        if (r1 != null) goto L25;
        l5 r7 = this.d;
        if (r7 == null) goto L27;
        String r3 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r3, "TAG");
        r7.b(r3, "Found a null instance of render view!");
        return;
    L27:
        return;
    L25:
        l5 r4 = r1.j;     // Catch: Exception -> L19
        if (r4 == null) goto L17;
        String r5 = ub.P0;     // Catch: Exception -> L19
        Intrinsics.checkNotNullExpressionValue(r5, "TAG");     // Catch: Exception -> L19
        r4.c(r5, Intrinsics.o("registerBackButtonPressedEventListener ", r1));     // Catch: Exception -> L19
    L17:
        r1.H = r6;     // Catch: Exception -> L19
        return;
    L19:
        e = move-exception;
        this.a.b(r6, "Unexpected error", "registerBackButtonPressedEventListener");
        l5 r8 = this.d;
        if (r8 == null) goto L29;
        String r9 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r9, "TAG");
        r8.b(r9, Intrinsics.o("SDK encountered unexpected error in handling registerBackButtonPressedEventListener() request from creative; ", e.getMessage()));
        return;
    }

    @JavascriptInterface
    public final void registerDeviceMuteEventListener(@Nullable String r6) {
        l5 r0 = this.d;
        if (r0 == null) goto L6;
        String r2 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r2, "TAG");
        r0.c(r2, "registerDeviceMuteEventListener called");
    L6:
        ub r1 = this.a;
        if (r1 != null) goto L13;
        l5 r7 = this.d;
        if (r7 == null) goto L29;
        String r3 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r3, "TAG");
        r7.b(r3, "Found a null instance of render view!");
        return;
    L29:
        return;
    L13:
        if (r6 == null) goto L30;
        f8 r4 = r1.getMediaProcessor();     // Catch: Exception -> L21
        if (r4 == null) goto L31;
        Intrinsics.checkNotNullParameter(r6, "jsCallbackNamespace");     // Catch: Exception -> L21
        if (r4.d != null) goto L32;
        x7 r5 = new x7(new f8.b(r4, r6));     // Catch: Exception -> L21
        r4.d = r5;     // Catch: Exception -> L21
        r5.b();     // Catch: Exception -> L21
        return;
    L32:
        return;
    L31:
        return;
    L21:
        e = move-exception;
        this.a.b(r6, "Unexpected error", "registerDeviceMuteEventListener");
        l5 r8 = this.d;
        if (r8 == null) goto L34;
        String r9 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r9, "TAG");
        r8.b(r9, Intrinsics.o("SDK encountered unexpected error in handling registerDeviceMuteEventListener() request from creative; ", e.getMessage()));
        return;
    L34:
        return;
    }

    @JavascriptInterface
    public final void registerDeviceVolumeChangeEventListener(@Nullable String r8) {
        l5 r0 = this.d;
        if (r0 == null) goto L6;
        String r2 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r2, "TAG");
        r0.c(r2, "registerDeviceVolumeChangeEventListener called");
    L6:
        ub r1 = this.a;
        if (r1 != null) goto L13;
        l5 r9 = this.d;
        if (r9 == null) goto L32;
        String r3 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r3, "TAG");
        r9.b(r3, "Found a null instance of render view!");
        return;
    L32:
        return;
    L13:
        if (r8 == null) goto L33;
        f8 r4 = r1.getMediaProcessor();     // Catch: Exception -> L24
        if (r4 == null) goto L34;
        Intrinsics.checkNotNullParameter(r8, "jsCallbackNamespace");     // Catch: Exception -> L24
        Context r5 = vc.d();     // Catch: Exception -> L24
        if (r5 != null) goto L21;
        return;
    L21:
        if (r4.e != null) goto L36;
        x7 r6 = new x7(new f8.c(r4, r8, r5, new Handler(Looper.getMainLooper())));     // Catch: Exception -> L24
        r4.e = r6;     // Catch: Exception -> L24
        r6.b();     // Catch: Exception -> L24
        return;
    L36:
        return;
    L34:
        return;
    L24:
        e = move-exception;
        this.a.b(r8, "Unexpected error", "registerDeviceVolumeChangeEventListener");
        l5 r10 = this.d;
        if (r10 == null) goto L38;
        String r7 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r7, "TAG");
        r10.b(r7, Intrinsics.o("SDK encountered unexpected error in handling registerDeviceVolumeChangeEventListener() request from creative; ", e.getMessage()));
        return;
    L38:
        return;
    }

    @JavascriptInterface
    public final void registerHeadphonePluggedEventListener(@Nullable String r6) {
        l5 r0 = this.d;
        if (r0 == null) goto L6;
        String r2 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r2, "TAG");
        r0.c(r2, "registerHeadphonePluggedEventListener called");
    L6:
        ub r1 = this.a;
        if (r1 != null) goto L13;
        l5 r7 = this.d;
        if (r7 == null) goto L29;
        String r3 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r3, "TAG");
        r7.b(r3, "Found a null instance of render view!");
        return;
    L29:
        return;
    L13:
        if (r6 == null) goto L30;
        f8 r4 = r1.getMediaProcessor();     // Catch: Exception -> L21
        if (r4 == null) goto L31;
        Intrinsics.checkNotNullParameter(r6, "jsCallbackNamespace");     // Catch: Exception -> L21
        if (r4.f != null) goto L32;
        x7 r5 = new x7(new f8.a(r4, r6));     // Catch: Exception -> L21
        r4.f = r5;     // Catch: Exception -> L21
        r5.b();     // Catch: Exception -> L21
        return;
    L32:
        return;
    L31:
        return;
    L21:
        e = move-exception;
        this.a.b(r6, "Unexpected error", "registerHeadphonePluggedEventListener");
        l5 r8 = this.d;
        if (r8 == null) goto L34;
        String r9 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r9, "TAG");
        r8.b(r9, Intrinsics.o("SDK encountered unexpected error in handling registerHeadphonePluggedEventListener() request from creative; ", e.getMessage()));
        return;
    L34:
        return;
    }

    @JavascriptInterface
    public final void resize(@Nullable final String r5) {
        l5 r0 = this.d;
        if (r0 == null) goto L7;
        String r2 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r2, "TAG");
        r0.c(r2, "resize called");
    L7:
        if (this.b != 1) goto L9;
        return;
    L9:
        if (this.a != null) goto L15;
        l5 r6 = this.d;
        if (r6 == null) goto L17;
        String r1 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r6.b(r1, "Found a null instance of render view!");
        return;
    L17:
        return;
    L15:
        new Handler(Looper.getMainLooper()).post(new fi(this, r5));
    }

    @JavascriptInterface
    public final void saveBlob(@Nullable String r4, @Nullable String r5) {
        l5 r6 = this.d;
        if (r6 == null) goto L6;
        String r1 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r6.c(r1, "saveBlob is called");
    L6:
        ub r7 = this.a;
        if (r7 != null) goto L13;
        l5 r8 = this.d;
        if (r8 == null) goto L23;
        String r9 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r9, "TAG");
        r8.b(r9, "Found a null instance of render view!");
        return;
    L23:
        return;
    L13:
        l5 r2 = r7.j;
        if (r2 == null) goto L17;
        String r3 = ub.P0;
        Intrinsics.checkNotNullExpressionValue(r3, "TAG");
        r2.c(r3, "saveBlob");
    L17:
        if (r5 == null) goto L24;
        c2 r0 = r7.W;
        if (r0 == null) goto L25;
        r0.a(r5, r7.getImpressionId());
        return;
    L25:
        return;
    }

    @JavascriptInterface
    public final void saveContent(@Nullable String r10, @Nullable String r11, @Nullable String r12) {
        boolean r1 = false;
        if (r11 != null) goto L5;
    L8:
        boolean r3 = true;
    L10:
        if (r3 == true) goto L25;
        if (r12 != null) goto L13;
    L14:
        r1 = true;
    L15:
        if (r1 == true) goto L25;
        this.a.c(r10, r11, r12);     // Catch: Exception -> L19
        return;
    L19:
        e = move-exception;
        this.a.b(r10, "Unexpected error", "saveContent");
        l5 r13 = this.d;
        if (r13 == null) goto L46;
        String r14 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r14, "TAG");
        r13.b(r14, Intrinsics.o("SDK encountered unexpected error in handling saveContent() request from creative; ", e.getMessage()));
        return;
    L46:
        return;
    L13:
        if (r12.length() != 0) goto L15;
    L25:
        l5 r2 = this.d;
        if (r2 == null) goto L29;
        String r4 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r4, "TAG");
        r2.c(r4, "saveContent called with invalid parameters");
    L29:
        JSONObject r5 = new JSONObject();
        if (r12 != null) goto L43;
        r12 = "";
    L43:
        r5.put(RemoteMessageConst.Notification.URL, r12);     // Catch: JSONException -> L35
        r5.put("reason", 8);     // Catch: JSONException -> L35
    L36:
        String r6 = r5.toString();
        Intrinsics.checkNotNullExpressionValue(r6, "result.toString()");
        String r15 = kotlin.text.h.J(r6, "\"", "\\\"", false, 4, null);
        StringBuilder r7 = new StringBuilder();
        r7.append("sendSaveContentResult(\"saveContent_");
        if (r11 != null) goto L39;
        r11 = "";
    L39:
        r7.append(r11);
        r7.append("\", 'failed', \"");
        r7.append(r15);
        r7.append("\");");
        String r16 = r7.toString();
        this.a.a(r10, r16);
        return;
    L5:
        if (r11.length() == 0) goto L8;
        r3 = false;
        goto L10
    }

    @JavascriptInterface
    public final void setAdContext(@Nullable String r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "podAdContext");
        l5 r5 = this.d;
        if (r5 == null) goto L6;
        String r0 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r0, "TAG");
        r5.c(r0, Intrinsics.o("setAdContext is called ", r4));
    L6:
        y r6 = this.a.getAdPodHandler();
        if (r6 == null) goto L11;
        r6.a(r4);
        return;
    }

    @JavascriptInterface
    public final void setCloseEndCardTracker(@Nullable String r5, @Nullable String r6) {
        l5 r0 = this.d;
        if (r0 == null) goto L6;
        String r2 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r2, "TAG");
        r0.c(r2, "setCloseEndCardTracker is called");
    L6:
        ub r1 = this.a;
        if (r1 != null) goto L21;
        l5 r7 = this.d;
        if (r7 == null) goto L23;
        String r8 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r8, "TAG");
        r7.b(r8, "Found a null instance of render view!");
        return;
    L23:
        return;
    L21:
        r1.setCloseEndCardTracker(r6);     // Catch: Exception -> L15
        return;
    L15:
        e = move-exception;
        this.a.b(r5, "Unexpected error", "getDownloadStatus");
        l5 r9 = this.d;
        if (r9 == null) goto L25;
        String r3 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r3, "TAG");
        r9.b(r3, Intrinsics.o("SDK encountered unexpected error in handling getDownloadStatus() request from creative; ", e.getMessage()));
        return;
    }

    @JavascriptInterface
    public final void setExpandProperties(@Nullable String r5, @NotNull String r6) {
        Intrinsics.checkNotNullParameter(r6, "expandPropertiesString");
        l5 r0 = this.d;
        if (r0 == null) goto L6;
        String r2 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r2, "TAG");
        r0.c(r2, Intrinsics.o("setExpandProperties called. Params:", r6));
    L6:
        ub r1 = this.a;
        if (r1 != null) goto L14;
        l5 r7 = this.d;
        if (r7 == null) goto L30;
        String r8 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r8, "TAG");
        r7.b(r8, "Found a null instance of render view!");
        return;
    L30:
        return;
    L14:
        if (Intrinsics.c("Expanded", r1.getViewState()) == false) goto L28;
        l5 r9 = this.d;
        if (r9 == null) goto L31;
        String r10 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r10, "TAG");
        r9.b(r10, "setExpandProperties can't be called on an already expanded ad.");
        return;
    L31:
        return;
    L28:
        o4 r11 = o4.e.a(r6);     // Catch: Exception -> L22
        this.a.setExpandProperties(r11);     // Catch: Exception -> L22
        return;
    L22:
        e = move-exception;
        this.a.b(r5, "Unexpected error", "setExpandProperties");
        l5 r12 = this.d;
        if (r12 == null) goto L33;
        String r3 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r3, "TAG");
        r12.b(r3, Intrinsics.o("SDK encountered unexpected error in setExpandProperties(); ", e.getMessage()));
        return;
    }

    @JavascriptInterface
    public final void setOrientationProperties(@Nullable String r3, @NotNull final String r4) {
        Intrinsics.checkNotNullParameter(r4, "orientationPropertiesString");
        l5 r5 = this.d;
        if (r5 == null) goto L6;
        String r0 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r0, "TAG");
        r5.c(r0, Intrinsics.o("setOrientationProperties called: ", r4));
    L6:
        new Handler(this.a.getContainerContext().getMainLooper()).post(new ni(this, r4));
    }

    @JavascriptInterface
    public final void setResizeProperties(@Nullable String r5, @NotNull String r6) {
        Intrinsics.checkNotNullParameter(r6, "resizePropertiesString");
        l5 r0 = this.d;
        if (r0 == null) goto L7;
        String r2 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r2, "TAG");
        r0.c(r2, "setResizeProperties called");
    L7:
        if (this.a != null) goto L13;
        l5 r7 = this.d;
        if (r7 == null) goto L41;
        String r8 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r8, "TAG");
        r7.b(r8, "Found a null instance of render view!");
        return;
    L41:
        return;
    L13:
        l5 r1 = this.d;
        if (r1 == null) goto L17;
        String r3 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r3, "TAG");
        r1.c(r3, Intrinsics.o("setResizeProperties called. Properties:", r6));
    L17:
        fc r4 = this.a.getResizeProperties();
        fc.Companion.getClass();
        Intrinsics.checkNotNullParameter(r6, "json");
        JSONObject r9 = new JSONObject(r6);     // Catch: JSONException -> L33
        fc r10 = (fc) new m6().a(r9, fc.class);     // Catch: JSONException -> L33
        if (r10 != null) goto L21;
    L34:
        r10 = null;
    L35:
        if (r10 != null) goto L37;
        this.a.b(r5, "setResizeProperties", "All mandatory fields are not present");
    L37:
        this.a.setResizeProperties(r10);
        return;
    L21:
        if (r10.c() != null) goto L28;
        if (r4 == null) goto L26;
        String r11 = r4.c();     // Catch: JSONException -> L33
        if (r11 == null) goto L26;
    L27:
        r10.a(r11);     // Catch: JSONException -> L33
    L26:
        r11 = "top-right";
    L28:
        if (r4 != null) goto L30;
        boolean r12 = true;
    L31:
        r10.a(r12);     // Catch: JSONException -> L33
        goto L35
    L30:
        r12 = r4.b();     // Catch: JSONException -> L33
    L33:
        fc.a();
        goto L34
    }

    @JavascriptInterface
    public final void showAd(@Nullable String r6, int r7) {
        l5 r8 = this.d;
        if (r8 == null) goto L6;
        String r1 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r8.c(r1, "showAd is called");
    L6:
        ub r9 = this.a;
        l5 r2 = r9.j;
        if (r2 == null) goto L11;
        String r3 = ub.P0;
        Intrinsics.checkNotNullExpressionValue(r3, "TAG");
        r2.c(r3, "showPodAdAtIndex " + r9 + ' ' + r7);
    L11:
        if (r9.p() == false) goto L15;
        y r4 = r9.d0;
        if (r4 == null) goto L15;
        r4.a(r7, r9, r9.getFullScreenActivity());
        return;
    L15:
        l5 r10 = r9.j;
        if (r10 == null) goto L19;
        String r5 = ub.P0;
        Intrinsics.checkNotNullExpressionValue(r5, "TAG");
        r10.b(r5, "Cannot show index pod ad as the current ad is not viewable");
    L19:
        r9.b(false);
    }

    @JavascriptInterface
    public final void showAlert(@Nullable String r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "alert");
        l5 r5 = this.d;
        if (r5 == null) goto L7;
        String r0 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r0, "TAG");
        r5.c(r0, Intrinsics.o("showAlert: ", r4));
        return;
    }

    @JavascriptInterface
    public final void showEndCard(@Nullable String r4) {
        l5 r5 = this.d;
        if (r5 == null) goto L6;
        String r1 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r5.c(r1, "showEndCard is called");
    L6:
        ub r6 = this.a;
        if (r6 != null) goto L13;
        l5 r7 = this.d;
        if (r7 == null) goto L21;
        String r2 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r2, "TAG");
        r7.b(r2, "Found a null instance of render view!");
        return;
    L21:
        return;
    L13:
        l5 r3 = r6.j;
        if (r3 == null) goto L17;
        String r8 = ub.P0;
        Intrinsics.checkNotNullExpressionValue(r8, "TAG");
        r3.c(r8, "showEndCardFromInterActive");
    L17:
        i r9 = r6.getReferenceContainer();
        if ((r9 instanceof i8) == false) goto L22;
        ((i8) r9).v();
        return;
    }

    @JavascriptInterface
    public final void storePicture(@Nullable String r2, @Nullable String r3) {
        l5 r4 = this.d;
        if (r4 == null) goto L7;
        String r5 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r5, "TAG");
        r4.c(r5, "storePicture is deprecated and no-op. ");
        return;
    }

    @JavascriptInterface
    public final void submitAdReport(@Nullable String r11, @NotNull String r12, @NotNull String r13, @NotNull String r14) {
        Intrinsics.checkNotNullParameter(r12, "adQualityUrl");
        Intrinsics.checkNotNullParameter(r13, "enableUserAdReportScreenshot");
        Intrinsics.checkNotNullParameter(r14, "templateInfo");
        l5 r15 = this.d;
        if (r15 == null) goto L6;
        String r1 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r15.c(r1, "submitAdReport called");
    L6:
        ub r16 = this.a;
        boolean r7 = Intrinsics.c(r13, "1");
        r16.getClass();
        Intrinsics.checkNotNullParameter(r12, RemoteMessageConst.Notification.URL);
        Intrinsics.checkNotNullParameter(r14, "templateInfoStr");
        JSONObject r8 = new JSONObject(r14);     // Catch: Exception -> L21
        l5 r17 = r16.j;     // Catch: Exception -> L21
        if (r17 == null) goto L12;
        String r18 = ub.P0;     // Catch: Exception -> L21
        Intrinsics.checkNotNullExpressionValue(r18, "TAG");     // Catch: Exception -> L21
        r17.c(r18, "report - " + r16.getAdType() + " type - sdk - " + Build.VERSION.SDK_INT);     // Catch: Exception -> L21
    L12:
        if (Intrinsics.c(r16.getAdType(), "int") == true) goto L14;
    L19:
        c0.a.a(r16, r16, r12, r7, r8, r16.z0);     // Catch: Exception -> L21
        return;
    L14:
        if (Build.VERSION.SDK_INT < 29) goto L19;
        Activity r4 = r16.m.get();     // Catch: Exception -> L21
        if (r4 == null) goto L19;
        c0.a.a(r4, r16, r12, r7, r8, r16.z0);     // Catch: Exception -> L21
        return;
    L21:
        e = move-exception;
        l5 r19 = r16.j;
        if (r19 == null) goto L30;
        String r110 = ub.P0;
        Intrinsics.checkNotNullExpressionValue(r110, "TAG");
        r19.a(r110, "issue wile reporting ad", e);
        return;
    }

    @JavascriptInterface
    @NotNull
    public final String supports(@Nullable String r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "feature");
        l5 r5 = this.d;
        if (r5 == null) goto L7;
        String r0 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r0, "TAG");
        r5.c(r0, Intrinsics.o("Checking support for: ", r4));
    L7:
        return String.valueOf(this.a.g(r4));
    }

    @JavascriptInterface
    public final long timeSinceShow(@Nullable String r4) {
        l5 r5 = this.d;
        if (r5 == null) goto L6;
        String r1 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r5.c(r1, "timeSinceShow is called");
    L6:
        ub r6 = this.a;
        l5 r2 = r6.j;
        if (r2 == null) goto L10;
        String r3 = ub.P0;
        Intrinsics.checkNotNullExpressionValue(r3, "TAG");
        r2.a(r3, Intrinsics.o("timeSincePodShow ", r6));
    L10:
        y r7 = r6.d0;
        if (r7 != null) goto L14;
        return 0;
    L14:
        return r7.g();
    }

    @JavascriptInterface
    public final void unregisterBackButtonPressedEventListener(@Nullable String r6) {
        l5 r0 = this.d;
        if (r0 == null) goto L6;
        String r2 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r2, "TAG");
        r0.c(r2, "unregisterBackButtonPressedEventListener called");
    L6:
        ub r1 = this.a;
        if (r1 != null) goto L25;
        l5 r7 = this.d;
        if (r7 == null) goto L27;
        String r3 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r3, "TAG");
        r7.b(r3, "Found a null instance of render view!");
        return;
    L27:
        return;
    L25:
        l5 r4 = r1.j;     // Catch: Exception -> L19
        if (r4 == null) goto L17;
        String r5 = ub.P0;     // Catch: Exception -> L19
        Intrinsics.checkNotNullExpressionValue(r5, "TAG");     // Catch: Exception -> L19
        r4.c(r5, Intrinsics.o("unregisterBackButtonPressedEventListener ", r1));     // Catch: Exception -> L19
    L17:
        r1.H = null;     // Catch: Exception -> L19
        return;
    L19:
        e = move-exception;
        this.a.b(r6, "Unexpected error", "unregisterBackButtonPressedEventListener");
        l5 r8 = this.d;
        if (r8 == null) goto L29;
        String r9 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r9, "TAG");
        r8.b(r9, Intrinsics.o("SDK encountered unexpected error in handling unregisterBackButtonPressedEventListener() request from creative; ", e.getMessage()));
        return;
    }

    @JavascriptInterface
    public final void unregisterDeviceMuteEventListener(@Nullable String r6) {
        l5 r0 = this.d;
        if (r0 == null) goto L7;
        String r2 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r2, "TAG");
        r0.c(r2, "unregisterDeviceMuteEventListener called");
    L7:
        if (this.a != null) goto L13;
        l5 r7 = this.d;
        if (r7 == null) goto L34;
        String r1 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r7.b(r1, "Found a null instance of render view!");
        return;
    L34:
        return;
    L13:
        l5 r3 = this.d;
        if (r3 == null) goto L32;
        String r4 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r4, "TAG");
        r3.c(r4, "Unregister device mute event listener ...");
    L32:
        f8 r5 = this.a.getMediaProcessor();     // Catch: Exception -> L26
        if (r5 == null) goto L35;
        w7 r8 = r5.d;     // Catch: Exception -> L26
        if (r8 == null) goto L24;
        r8.a();     // Catch: Exception -> L26
    L24:
        r5.d = null;     // Catch: Exception -> L26
        return;
    L35:
        return;
    L26:
        e = move-exception;
        this.a.b(r6, "Unexpected error", "unRegisterDeviceMuteEventListener");
        l5 r9 = this.d;
        if (r9 == null) goto L37;
        String r10 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r10, "TAG");
        r9.b(r10, Intrinsics.o("SDK encountered unexpected error in handling unregisterDeviceMuteEventListener() request from creative; ", e.getMessage()));
        return;
    }

    @JavascriptInterface
    public final void unregisterDeviceVolumeChangeEventListener(@Nullable String r6) {
        l5 r0 = this.d;
        if (r0 == null) goto L7;
        String r2 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r2, "TAG");
        r0.c(r2, "unregisterDeviceVolumeChangeEventListener called");
    L7:
        if (this.a != null) goto L13;
        l5 r7 = this.d;
        if (r7 == null) goto L34;
        String r1 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r7.b(r1, "Found a null instance of render view!");
        return;
    L34:
        return;
    L13:
        l5 r3 = this.d;
        if (r3 == null) goto L32;
        String r4 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r4, "TAG");
        r3.c(r4, "Unregister device volume change listener ...");
    L32:
        f8 r5 = this.a.getMediaProcessor();     // Catch: Exception -> L26
        if (r5 == null) goto L35;
        w7 r8 = r5.e;     // Catch: Exception -> L26
        if (r8 == null) goto L24;
        r8.a();     // Catch: Exception -> L26
    L24:
        r5.e = null;     // Catch: Exception -> L26
        return;
    L35:
        return;
    L26:
        e = move-exception;
        this.a.b(r6, "Unexpected error", "unregisterDeviceVolumeChangeEventListener");
        l5 r9 = this.d;
        if (r9 == null) goto L37;
        String r10 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r10, "TAG");
        r9.b(r10, Intrinsics.o("SDK encountered unexpected error in handling unregisterDeviceVolumeChangeEventListener() request from creative; ", e.getMessage()));
        return;
    }

    @JavascriptInterface
    public final void unregisterHeadphonePluggedEventListener(@Nullable String r6) {
        l5 r0 = this.d;
        if (r0 == null) goto L7;
        String r2 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r2, "TAG");
        r0.c(r2, "unregisterHeadphonePluggedEventListener called");
    L7:
        if (this.a != null) goto L13;
        l5 r7 = this.d;
        if (r7 == null) goto L34;
        String r1 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r7.b(r1, "Found a null instance of render view!");
        return;
    L34:
        return;
    L13:
        l5 r3 = this.d;
        if (r3 == null) goto L32;
        String r4 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r4, "TAG");
        r3.c(r4, "Unregister headphone plugged event listener ...");
    L32:
        f8 r5 = this.a.getMediaProcessor();     // Catch: Exception -> L26
        if (r5 == null) goto L35;
        w7 r8 = r5.f;     // Catch: Exception -> L26
        if (r8 == null) goto L24;
        r8.a();     // Catch: Exception -> L26
    L24:
        r5.f = null;     // Catch: Exception -> L26
        return;
    L35:
        return;
    L26:
        e = move-exception;
        this.a.b(r6, "Unexpected error", "unregisterHeadphonePluggedEventListener");
        l5 r9 = this.d;
        if (r9 == null) goto L37;
        String r10 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r10, "TAG");
        r9.b(r10, Intrinsics.o("SDK encountered unexpected error in handling unregisterHeadphonePluggedEventListener() request from creative; ", e.getMessage()));
        return;
    }

    @JavascriptInterface
    public final void useCustomClose(@Nullable final String r5, final boolean r6) {
        l5 r0 = this.d;
        if (r0 == null) goto L6;
        String r1 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r0.c(r1, Intrinsics.o("useCustomClose called:", Boolean.valueOf(r6)));
    L6:
        new Handler(this.a.getContainerContext().getMainLooper()).post(new pi(this, r6, r5));
    }

    @JavascriptInterface
    public final void zoom(@NotNull String r5, final int r6) {
        Intrinsics.checkNotNullParameter(r5, "jsCallbackNamespace");
        l5 r0 = this.d;
        if (r0 == null) goto L6;
        String r1 = o6.a;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r0.c(r1, "zoom is called " + r5 + ' ' + r6);
    L6:
        ed.a(new mi(this, r6));
    }
}
