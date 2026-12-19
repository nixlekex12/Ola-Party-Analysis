package com.inmobi.media;

import android.R;
import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Paint;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.os.Build;
import android.os.Handler;
import android.os.SystemClock;
import android.util.Base64;
import android.view.GestureDetector;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.ConsoleMessage;
import android.webkit.GeolocationPermissions;
import android.webkit.JsPromptResult;
import android.webkit.JsResult;
import android.webkit.URLUtil;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.AbsoluteLayout;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.annotation.UiThread;
import androidx.annotation.WorkerThread;
import com.google.android.gms.location.LocationRequest;
import com.huawei.hms.api.ConnectionResult;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.support.api.entity.core.CommonCode;
import com.iab.omid.library.inmobi.Omid;
import com.iab.omid.library.inmobi.adsession.FriendlyObstructionPurpose;
import com.inmobi.adquality.models.AdQualityControl;
import com.inmobi.ads.WatermarkData;
import com.inmobi.ads.rendering.InMobiAdActivity;
import com.inmobi.commons.core.configs.AdConfig;
import com.inmobi.commons.core.configs.CrashConfig;
import com.inmobi.unification.sdk.model.Initialization.TimeoutConfigurations;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes4.dex */
@SuppressLint({"SetJavaScriptEnabled", "ViewConstructor", "ClickableViewAccessibility"})
public final class ub extends x1 implements com.inmobi.media.i, d2, c8.a, GestureDetector.OnGestureListener, GestureDetector.OnDoubleTapListener, ya, qc, qb {

    @NotNull
    public static final c N0 = null;

    @JvmField
    @NotNull
    public static final wb O0 = null;
    public static final String P0 = null;

    @NotNull
    public static final g1<Boolean> Q0 = null;

    @NotNull
    public static final g1<Boolean> R0 = null;
    public boolean A;

    @NotNull
    public String A0;
    public boolean B;

    @NotNull
    public final g B0;
    public boolean C;

    @NotNull
    public final f C0;
    public boolean D;

    @NotNull
    public final df D0;

    @NotNull
    public cf E;
    public boolean E0;
    public boolean F;

    @Nullable
    public Integer F0;
    public boolean G;

    @Nullable
    public Integer G0;

    @Nullable
    public String H;

    @NotNull
    public ConcurrentMap<Integer, JSONObject> H0;

    @NotNull
    public final AtomicBoolean I;

    @Nullable
    public c3 I0;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    @NotNull
    public final Object f848J;

    @NotNull
    public final com.inmobi.media.i.a J0;

    @NotNull
    public final Object K;

    @NotNull
    public final WebChromeClient K0;
    public boolean L;

    @NotNull
    public final d1 L0;
    public boolean M;

    @NotNull
    public JSONObject M0;

    @Nullable
    public View N;

    @Nullable
    public WebChromeClient.CustomViewCallback O;
    public int P;
    public long Q;

    @Nullable
    public String R;

    @NotNull
    public final AtomicBoolean S;

    @Nullable
    public ac T;

    @Nullable
    public String U;

    @Nullable
    public Map<View, ? extends FriendlyObstructionPurpose> V;

    @Nullable
    public c2 W;

    @Nullable
    public com.inmobi.media.i a0;
    public final byte b;
    public boolean b0;

    @Nullable
    public final Set<yd> c;
    public boolean c0;

    @Nullable
    public String d;

    @Nullable
    public y d0;
    public final boolean e;

    @Nullable
    public ye e0;

    @NotNull
    public String f;
    public boolean f0;
    public long g;
    public int g0;

    @Nullable
    public final xb h;

    @Nullable
    public String h0;

    @Nullable
    public final c7 i;

    @Nullable
    public int[] i0;

    @Nullable
    public final l5 j;
    public long j0;
    public byte k;
    public int k0;

    @Nullable
    public ub l;
    public int l0;

    @NotNull
    public WeakReference<Activity> m;
    public int m0;

    @Nullable
    public WeakReference<ViewGroup> n;

    @NotNull
    public final c8 n0;

    @Nullable
    public wb o;

    @NotNull
    public final GestureDetector o0;

    @NotNull
    public String p;
    public boolean p0;

    @Nullable
    public d8 q;

    @NotNull
    public final vb q0;

    @Nullable
    public g8 r;

    @Nullable
    public c4 r0;

    @Nullable
    public f8 s;

    @Nullable
    public a4 s0;
    public AdConfig t;

    @Nullable
    public String t0;
    public boolean u;

    @NotNull
    public xa u0;
    public boolean v;
    public f0 v0;

    @Nullable
    public o4 w;

    @NotNull
    public final AtomicBoolean w0;

    @Nullable
    public fc x;
    public boolean x0;

    @Nullable
    public JSONObject y;

    @Nullable
    public Map<String, p0> y0;

    @Nullable
    public JSONObject z;

    @NotNull
    public final e z0;

    public static final class a extends wb {
        public a() {
        }

        @Override // com.inmobi.media.wb
        public void a(@NotNull od r2) {
            Intrinsics.checkNotNullParameter(r2, "telemetryOnAdImpression");
        }

        @Override // com.inmobi.media.wb
        @NotNull
        public TimeoutConfigurations j() {
            return TimeoutConfigurations.Companion.a();
        }
    }

    public static final class b extends Lambda implements Function0<Boolean> {
        public static final b a = null;

        static {
            a = new b();
        }

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public Boolean invoke() {
            t6.a r0 = t6.b;
            Context r1 = vc.d();
            Intrinsics.e(r1);
            return Boolean.valueOf(r0.a(r1, "default").a("enableImraidLogs", false));
        }
    }

    public static final class c {
        public static final /* synthetic */ kotlin.reflect.l<Object>[] a = null;

        static {
            a = new kotlin.reflect.l[]{kotlin.jvm.internal.z.i(new PropertyReference1Impl(c.class, "areImraidLogsEnabled", "getAreImraidLogsEnabled()Z", 0))};
        }

        public c() {
        }

        public static final void a(c r0) {
            r0.getClass();
            ub.Q0.a();
        }
    }

    public static final class d implements df {
        public final /* synthetic */ ub a;

        public d(ub r1) {
            this.a = r1;
        }

        @Override // com.inmobi.media.df
        public void a(@NotNull View r2, boolean r3) {
            Intrinsics.checkNotNullParameter(r2, "view");
            if ((r2 instanceof ub) == true) goto L6;
            return;
        L6:
            if (this.a.hasWindowFocus() == false) goto L8;
            ub r4 = this.a;
        L9:
            r4.c(r3);
            return;
        L8:
            r4 = this.a;
            r3 = false;
            goto L9
        }
    }

    public static final class e implements e0 {
        public final /* synthetic */ ub a;

        public e(ub r1) {
            this.a = r1;
        }

        @Override // com.inmobi.media.e0
        public void a() {
            this.a.b("window.mraidview.broadcastEvent('AdReportFailed')");
        }

        @Override // com.inmobi.media.e0
        public void b() {
            this.a.b("window.mraidview.broadcastEvent('AdReportSuccess')");
        }

        @Override // com.inmobi.media.e0
        public void c() {
            this.a.b("window.mraidview.broadcastEvent('ScreenshotSuccess')");
        }
    }

    public static final class f implements f2 {
        public final /* synthetic */ ub a;

        public f(ub r1) {
            this.a = r1;
        }

        @Override // com.inmobi.media.f2
        public void a() {
            l5 r0 = this.a.j;
            if (r0 == null) goto L6;
            String r1 = ub.P0;
            Intrinsics.checkNotNullExpressionValue(r1, "TAG");
            r0.c(r1, "onCCTScreenDismissed");
        L6:
            this.a.C();
        }

        @Override // com.inmobi.media.f2
        public void a(@NotNull String r2, @NotNull String r3) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.URL);
            Intrinsics.checkNotNullParameter(r3, "api");
            this.a.getLandingPageHandler().a(r2, r3);
        }

        @Override // com.inmobi.media.f2
        public void b() {
            l5 r0 = this.a.j;
            if (r0 == null) goto L6;
            String r1 = ub.P0;
            Intrinsics.checkNotNullExpressionValue(r1, "TAG");
            r0.c(r1, "onCCTScreenDisplayed");
        L6:
            this.a.getListener().f(this.a);
            ub.a(this.a, null, null, null);
        }
    }

    public static final class g implements w6 {
        public final /* synthetic */ ub a;

        public g(ub r1) {
            this.a = r1;
        }

        @Override // com.inmobi.media.w6
        public void a() {
            this.a.getListener().a();
        }

        @Override // com.inmobi.media.w6
        public void a(@NotNull Intent r4) {
            Intrinsics.checkNotNullParameter(r4, CommonCode.Resolution.HAS_RESOLUTION_FROM_APK);
            r4.putExtra("creativeId", this.a.getCreativeId());
            r4.putExtra("impressionId", this.a.getImpressionId());
            r4.putExtra("placementId", this.a.getPlacementId());
            xb r0 = this.a.h;
            String r1 = null;
            if (r0 == null) goto L7;
            x r2 = r0.a;
            if (r2 == null) goto L7;
            String r3 = r2.m();
        L9:
            r4.putExtra("placementType", r3);
            r4.putExtra("adType", this.a.getAdType());
            r4.putExtra("markupType", this.a.getMarkupType());
            r4.putExtra("creativeType", this.a.t0);
            xb r5 = this.a.h;
            if (r5 == null) goto L13;
            r1 = r5.c;
        L13:
            r4.putExtra("metaDataBlob", r1);
            xb r6 = this.a.h;
            if (r6 != null) goto L16;
            boolean r7 = false;
        L17:
            r4.putExtra("isRewarded", r7);
            InMobiAdActivity.a r8 = InMobiAdActivity.j;
            ub r9 = this.a;
            InMobiAdActivity.l = r9;
            vc.a.a(r9.getContainerContext(), r4);
            return;
        L16:
            r7 = r6.f;
        L7:
            r3 = null;
            goto L9
        }

        @Override // com.inmobi.media.w6
        public void a(@Nullable String r2, @NotNull String r3, @Nullable String r4) {
            Intrinsics.checkNotNullParameter(r3, CrashHianalyticsData.MESSAGE);
            this.a.b(r2, r3, r4);
        }

        @Override // com.inmobi.media.w6
        public void b(@Nullable String r2, @Nullable String r3, @Nullable String r4) {
            ub.a(this.a, r2, r3, r4);
        }
    }

    public static final class h implements com.inmobi.media.i.a {
        public final /* synthetic */ ub a;

        public h(ub r1) {
            this.a = r1;
        }

        @Override // com.inmobi.media.i.a
        public void a() {
            l5 r0 = this.a.j;
            if (r0 == null) goto L6;
            String r1 = ub.P0;
            Intrinsics.checkNotNullExpressionValue(r1, "TAG");
            r0.c(r1, "onAdScreenDisplayFailed");
        L6:
            this.a.getListener().h();
        }

        @Override // com.inmobi.media.i.a
        public void a(@Nullable Object r3) {
            l5 r4 = this.a.j;
            if (r4 == null) goto L6;
            String r0 = ub.P0;
            Intrinsics.checkNotNullExpressionValue(r0, "TAG");
            r4.c(r0, "onAdScreenDisplayed");
        L6:
            ub r5 = this.a;
            if (r5.b == 0) goto L9;
        L16:
            this.a.getListener().f(this.a);
            return;
        L9:
            if (r5.getOriginalRenderView() == null) goto L13;
            ub r6 = this.a.getOriginalRenderView();
            if (r6 == null) goto L15;
        L14:
            r6.setAndUpdateViewState("Expanded");
        L15:
            this.a.L = false;
            goto L16
        L13:
            r6 = this.a;
            goto L14
        }

        @Override // com.inmobi.media.i.a
        public void b(@Nullable Object r3) {
            l5 r4 = this.a.j;
            if (r4 == null) goto L6;
            String r0 = ub.P0;
            Intrinsics.checkNotNullExpressionValue(r0, "TAG");
            r4.c(r0, "onAdScreenDismissed");
        L6:
            ub r5 = this.a;
            if (r5.b != 0) goto L13;
            r5.setAndUpdateViewState("Default");
            ub r6 = this.a.getOriginalRenderView();
            if (r6 == null) goto L15;
            r6.setAndUpdateViewState("Default");
        L15:
            this.a.C();
            return;
        L13:
            if (Intrinsics.c("Default", r5.getViewState()) == false) goto L15;
            this.a.setAndUpdateViewState("Hidden");
            goto L15
        }
    }

    public static final class i implements d1 {
        public final /* synthetic */ ub a;

        public i(ub r1) {
            this.a = r1;
        }

        @Override // com.inmobi.media.d1
        public void a(@NotNull com.inmobi.media.g r5) {
            Intrinsics.checkNotNullParameter(r5, "assetBatch");
            if (r5.c != null) goto L5;
            return;
        L5:
            if (r5.g.size() <= 0) goto L13;
            String r0 = "sendSaveContentResult(\"saveContent_" + r5.f + "\", 'success', \"" + r5.g.get(0).j + "\");";
            l5 r1 = this.a.j;
            if (r1 == null) goto L10;
            String r2 = ub.P0;
            Intrinsics.checkNotNullExpressionValue(r2, "TAG");
            r1.c(r2, Intrinsics.o("Success injection ", r0));
        L10:
            this.a.a(r5.c, r0);
            return;
        }

        @Override // com.inmobi.media.d1
        public void a(@NotNull com.inmobi.media.g r9, byte r10) {
            Intrinsics.checkNotNullParameter(r9, "assetBatch");
            if (r9.c != null) goto L5;
            return;
        L5:
            if (r9.g.size() <= 0) goto L19;
            JSONObject r11 = new JSONObject();
            r11.put(RemoteMessageConst.Notification.URL, r9.g.get(0).b);     // Catch: JSONException -> L9
            r11.put("reason", r9.g.get(0).l);     // Catch: JSONException -> L9
        L10:
            String r2 = r11.toString();
            Intrinsics.checkNotNullExpressionValue(r2, "result.toString()");
            String r12 = "sendSaveContentResult(\"saveContent_" + r9.f + "\", 'failed', \"" + kotlin.text.h.J(r2, "\"", "\\\"", false, 4, null) + "\");";
            l5 r0 = this.a.j;
            if (r0 == null) goto L14;
            String r1 = ub.P0;
            Intrinsics.checkNotNullExpressionValue(r1, "TAG");
            r0.b(r1, Intrinsics.o("Failure injection ", r12));
        L14:
            this.a.a(r9.c, r12);
            return;
        }
    }

    public static final class j extends WebChromeClient {
        public final /* synthetic */ ub a;

        public j(ub r1) {
            this.a = r1;
        }

        public static final void a(GeolocationPermissions.Callback r0, String r1, DialogInterface r2, int r3) {
            Intrinsics.checkNotNullParameter(r0, "$callback");
            Intrinsics.checkNotNullParameter(r1, "$origin");
            r0.invoke(r1, true, false);
        }

        public static final void a(JsResult r0, DialogInterface r1, int r2) {
            Intrinsics.checkNotNullParameter(r0, "$result");
            r0.confirm();
        }

        public static final boolean a(View r0, MotionEvent r1) {
            return true;
        }

        public static final boolean a(ub r0, j r1, View r2, int r3, KeyEvent r4) {
            Intrinsics.checkNotNullParameter(r0, "this$0");
            Intrinsics.checkNotNullParameter(r1, "this$1");
            if (4 == r4.getKeyCode()) goto L5;
            return false;
        L5:
            if (r4.getAction() != 0) goto L14;
            l5 r5 = r0.j;
            if (r5 == null) goto L10;
            String r6 = ub.P0;
            Intrinsics.checkNotNullExpressionValue(r6, "TAG");
            r5.c(r6, "Back pressed when HTML5 video is playing.");
        L10:
            r1.a();
            return true;
        L14:
            return false;
        }

        public static final void b(GeolocationPermissions.Callback r0, String r1, DialogInterface r2, int r3) {
            Intrinsics.checkNotNullParameter(r0, "$callback");
            Intrinsics.checkNotNullParameter(r1, "$origin");
            r0.invoke(r1, false, false);
        }

        public static final void b(JsResult r0, DialogInterface r1, int r2) {
            Intrinsics.checkNotNullParameter(r0, "$result");
            r0.confirm();
        }

        public static final void c(JsResult r0, DialogInterface r1, int r2) {
            Intrinsics.checkNotNullParameter(r0, "$result");
            r0.cancel();
        }

        public final void a() {
            ub r0 = this.a;
            if (r0.N != null) goto L5;
            return;
        L5:
            WebChromeClient.CustomViewCallback r1 = r0.O;
            if (r1 == null) goto L9;
            r1.onCustomViewHidden();
        L9:
            ub r2 = this.a;
            r2.O = null;
            View r3 = r2.N;
            if (r3 != null) goto L12;
            ViewParent r4 = null;
        L13:
            if (r4 == null) goto L27;
            View r5 = this.a.N;
            if (r5 != null) goto L17;
            ViewParent r6 = null;
        L19:
            if ((r6 instanceof ViewGroup) == false) goto L21;
            ViewGroup r7 = (ViewGroup) r6;
        L22:
            if (r7 == null) goto L25;
            r7.removeView(this.a.N);
        L25:
            this.a.N = null;
            return;
        L21:
            r7 = null;
            goto L22
        L17:
            r6 = r5.getParent();
            goto L19
        L27:
            return;
        L12:
            r4 = r3.getParent();
            goto L13
        }

        @Override // android.webkit.WebChromeClient
        @Nullable
        public Bitmap getDefaultVideoPoster() {
            Bitmap r0 = super.getDefaultVideoPoster();
            if (r0 == null) goto L5;
            return r0;
        L5:
            return Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888);
        }

        @Override // android.webkit.WebChromeClient
        public boolean onConsoleMessage(@NotNull ConsoleMessage r4) {
            Intrinsics.checkNotNullParameter(r4, "cm");
            String r5 = r4.message() + " -- From line " + r4.lineNumber() + " of " + r4.sourceId();
            l5 r0 = this.a.j;
            if (r0 == null) goto L8;
            String r1 = ub.P0;
            Intrinsics.checkNotNullExpressionValue(r1, "TAG");
            r0.a(r1, Intrinsics.o("Console message:", r5));
            return true;
        L8:
            return true;
        }

        @Override // android.webkit.WebChromeClient
        public void onGeolocationPermissionsShowPrompt(@NotNull final String r4, @NotNull final GeolocationPermissions.Callback r5) {
            Intrinsics.checkNotNullParameter(r4, "origin");
            Intrinsics.checkNotNullParameter(r5, "callback");
            if (this.a.m.get() == null) goto L5;
            new AlertDialog.Builder(this.a.m.get()).setTitle("Location Permission").setMessage("Allow location access").setPositiveButton(R.string.ok, new kl(r5, r4)).setNegativeButton(R.string.cancel, new ll(r5, r4)).create().show();
        L5:
            super.onGeolocationPermissionsShowPrompt(r4, r5);
        }

        @Override // android.webkit.WebChromeClient
        public void onHideCustomView() {
            a();
            super.onHideCustomView();
        }

        @Override // android.webkit.WebChromeClient
        public boolean onJsAlert(@NotNull WebView r4, @NotNull String r5, @NotNull String r6, @NotNull final JsResult r7) {
            Intrinsics.checkNotNullParameter(r4, "view");
            Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.Notification.URL);
            Intrinsics.checkNotNullParameter(r6, CrashHianalyticsData.MESSAGE);
            Intrinsics.checkNotNullParameter(r7, "result");
            l5 r8 = this.a.j;
            if (r8 == null) goto L7;
            String r0 = ub.P0;
            Intrinsics.checkNotNullExpressionValue(r0, "TAG");
            r8.c(r0, "jsAlert called with: " + r6 + r5);
        L7:
            if (ub.a(this.a, r7) == false) goto L14;
            Activity r9 = this.a.getFullScreenActivity();
            if (r9 == null) goto L11;
            new AlertDialog.Builder(r9).setMessage(r6).setTitle(r5).setPositiveButton(R.string.ok, new hl(r7)).setCancelable(false).create().show();
            return true;
        L11:
            r7.cancel();
            return true;
        L14:
            return true;
        }

        @Override // android.webkit.WebChromeClient
        public boolean onJsConfirm(@NotNull WebView r4, @NotNull String r5, @NotNull String r6, @NotNull final JsResult r7) {
            Intrinsics.checkNotNullParameter(r4, "view");
            Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.Notification.URL);
            Intrinsics.checkNotNullParameter(r6, CrashHianalyticsData.MESSAGE);
            Intrinsics.checkNotNullParameter(r7, "result");
            l5 r8 = this.a.j;
            if (r8 == null) goto L7;
            String r0 = ub.P0;
            Intrinsics.checkNotNullExpressionValue(r0, "TAG");
            r8.c(r0, "jsConfirm called with: " + r6 + r5);
        L7:
            if (ub.a(this.a, r7) == true) goto L9;
            return true;
        L9:
            if (this.a.getFullScreenActivity() == null) goto L11;
            new AlertDialog.Builder(this.a.getFullScreenActivity()).setMessage(r6).setPositiveButton(R.string.ok, new il(r7)).setNegativeButton(R.string.cancel, new jl(r7)).create().show();
            return true;
        L11:
            r7.cancel();
            return true;
        }

        @Override // android.webkit.WebChromeClient
        public boolean onJsPrompt(@NotNull WebView r3, @NotNull String r4, @NotNull String r5, @NotNull String r6, @NotNull JsPromptResult r7) {
            Intrinsics.checkNotNullParameter(r3, "view");
            Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.URL);
            Intrinsics.checkNotNullParameter(r5, CrashHianalyticsData.MESSAGE);
            Intrinsics.checkNotNullParameter(r6, "defaultValue");
            Intrinsics.checkNotNullParameter(r7, "result");
            l5 r8 = this.a.j;
            if (r8 == null) goto L7;
            String r9 = ub.P0;
            Intrinsics.checkNotNullExpressionValue(r9, "TAG");
            r8.c(r9, "jsPrompt called with: " + r5 + r4);
        L7:
            if (ub.a(this.a, r7) == true) goto L9;
            return true;
        L9:
            if (this.a.getFullScreenActivity() != null) goto L11;
            r7.cancel();
            return true;
        L11:
            return false;
        }

        @Override // android.webkit.WebChromeClient
        public void onProgressChanged(@Nullable WebView r5, int r6) {
            l5 r0 = this.a.j;
            if (r0 == null) goto L6;
            String r1 = ub.P0;
            Intrinsics.checkNotNullExpressionValue(r1, "TAG");
            r0.a(r1, Intrinsics.o("webview progress changed - ", Integer.valueOf(r6)));
        L6:
            super.onProgressChanged(r5, r6);
        }

        @Override // android.webkit.WebChromeClient
        public void onShowCustomView(@NotNull View r4, @NotNull WebChromeClient.CustomViewCallback r5) {
            Intrinsics.checkNotNullParameter(r4, "view");
            Intrinsics.checkNotNullParameter(r5, "callback");
            if (this.a.m.get() == null) goto L38;
            ub r0 = this.a;
            r0.N = r4;
            r0.O = r5;
            if (r4 == null) goto L8;
            r4.setOnTouchListener(new ml());
        L8:
            Activity r6 = this.a.m.get();
            if (r6 != null) goto L11;
            FrameLayout r7 = null;
        L12:
            View r8 = this.a.N;
            if (r8 == null) goto L16;
            r8.setBackgroundColor(-16777216);
        L16:
            if (r7 == null) goto L19;
            r7.addView(this.a.N, new AbsoluteLayout.LayoutParams(-1, -1, 0, 0));
        L19:
            View r9 = this.a.N;
            if (r9 == null) goto L23;
            r9.requestFocus();
        L23:
            final ub r10 = this.a;
            View r11 = r10.N;
            View.OnKeyListener r1 = new nl(r10, this);
            if (r11 == null) goto L28;
            r11.setOnKeyListener(r1);
        L28:
            if (r11 == null) goto L31;
            r11.setFocusable(true);
        L31:
            if (r11 == null) goto L34;
            r11.setFocusableInTouchMode(true);
        L34:
            if (r11 == null) goto L39;
            r11.requestFocus();
            return;
        L39:
            return;
        L11:
            r7 = (FrameLayout) r6.findViewById(R.id.content);
            goto L12
        }
    }

    static {
        N0 = new c();
        O0 = new a();
        P0 = ub.class.getSimpleName();
        g1<Boolean> r0 = new g1(Boolean.FALSE, b.a, false, true);
        Q0 = r0;
        R0 = r0;
    }

    public ub(@NotNull Context r3, byte r4, @Nullable Set<yd> r5, @Nullable String r6, boolean r7, @NotNull String r8, long r9, @Nullable xb r11, @Nullable c7 r12, @Nullable l5 r13) {
        Intrinsics.checkNotNullParameter(r3, "context");
        Intrinsics.checkNotNullParameter(r8, "landingScheme");
        Context r0 = r3.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(r0, "context.applicationContext");
        super(r0);
        this.b = r4;
        this.c = r5;
        this.d = r6;
        this.e = r7;
        this.f = r8;
        this.g = r9;
        this.h = r11;
        this.i = r12;
        this.j = r13;
        this.m = new WeakReference(null);
        this.p = "Default";
        boolean r10 = true;
        this.A = true;
        this.B = true;
        this.D = true;
        this.E = cf.a;
        this.I = new AtomicBoolean(false);
        this.f848J = new Object();
        this.K = new Object();
        this.M = true;
        this.P = -1;
        this.Q = Long.MIN_VALUE;
        this.S = new AtomicBoolean(false);
        this.l0 = Integer.MIN_VALUE;
        this.m0 = Integer.MIN_VALUE;
        this.w0 = new AtomicBoolean(true);
        this.z0 = new e(this);
        this.A0 = "html";
        this.B0 = new g(this);
        this.C0 = new f(this);
        this.D0 = new d(this);
        w3 r14 = w3.a;
        this.F0 = r14.g();
        this.G0 = r14.f();
        this.H0 = new ConcurrentHashMap();
        Intrinsics.checkNotNullExpressionValue(P0, "TAG");
        Intrinsics.o("init constructor ", this);
        c.a(N0);
        this.a0 = this;
        this.f0 = true;
        this.u0 = new xa();
        this.n0 = new c8(this);
        GestureDetector r15 = new GestureDetector(r3, this);
        r15.setOnDoubleTapListener(this);
        if (r4 == 1) goto L6;
        r10 = false;
    L6:
        r15.setIsLongpressEnabled(r10);
        Unit r16 = Unit.a;
        this.o0 = r15;
        if (r11 == null) goto L9;
        this.T = new ac(r11);
    L9:
        this.q0 = new vb(this.T, r13);
        sb.a.a(this, r13);
        this.J0 = new h(this);
        this.K0 = new j(this);
        this.L0 = new i(this);
        JSONObject r17 = new JSONObject();
        r17.put("left", 0);
        r17.put("top", 44);
        r17.put("right", 44);
        r17.put("bottom", 0);
        this.M0 = r17;
    }

    public /* synthetic */ ub(Context r16, byte r17, Set r18, String r19, boolean r20, String r21, long r22, xb r24, c7 r25, l5 r26, int r27) {
        if ((r27 & 4) == 0) goto L5;
        Set r6 = null;
    L7:
        if ((r27 & 8) == 0) goto L9;
        String r7 = null;
    L11:
        if ((r27 & 16) == 0) goto L13;
        boolean r8 = false;
    L15:
        if ((r27 & 32) == 0) goto L17;
        String r9 = "DEFAULT";
    L19:
        if ((r27 & 64) == 0) goto L21;
        long r10 = -1;
    L23:
        if ((r27 & TJ.FLAG_FORCESSE3) == 0) goto L25;
        xb r12 = null;
    L27:
        if ((r27 & 256) == 0) goto L29;
        c7 r13 = null;
    L30:
        this(r16, r17, r6, r7, r8, r9, r10, r12, r13, r26);
        return;
    L29:
        r13 = r25;
        goto L30
    L25:
        r12 = r24;
        goto L27
    L21:
        r10 = r22;
        goto L23
    L17:
        r9 = r21;
        goto L19
    L13:
        r8 = r20;
        goto L15
    L9:
        r7 = r19;
        goto L11
    L5:
        r6 = r18;
        goto L7
    }

    public static final void a(ub r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r1.isAttachedToWindow() == true) goto L9;
        l5 r2 = r1.j;
        if (r2 == null) goto L10;
        r2.a();
        return;
    L10:
        return;
    }

    public static final void a(ub r5, String r6) {
        Intrinsics.checkNotNullParameter(r5, "this$0");
        Intrinsics.checkNotNullParameter(r6, "$js");
    L15:
        e = move-exception;
        l5 r7 = r5.j;
        if (r7 == null) goto L25;
        String r1 = P0;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r7.b(r1, Intrinsics.o("SDK encountered an unexpected error injecting JavaScript in the Ad container; ", e.getMessage()));
        return;
    L25:
        return;
    L4:
        if (r5.I.get() == true) goto L23;
        String r8 = "javascript:try{" + r6 + "}catch(e){}";     // Catch: Exception -> L15
        l5 r2 = r5.j;     // Catch: Exception -> L15
        if (r2 == null) goto L9;
        String r3 = P0;     // Catch: Exception -> L15
        Intrinsics.checkNotNullExpressionValue(r3, "TAG");     // Catch: Exception -> L15
        r2.c(r3, Intrinsics.o("Injecting javascript:", r8));     // Catch: Exception -> L15
    L9:
        l5 r4 = r5.j;     // Catch: Exception -> L15
        if (r4 == null) goto L13;
        String r9 = P0;     // Catch: Exception -> L15
        Intrinsics.checkNotNullExpressionValue(r9, "TAG");     // Catch: Exception -> L15
        r4.a(r9, "evaluateScript " + r5 + ' ' + r8);     // Catch: Exception -> L15
    L13:
        r5.evaluateJavascript(r8, null);     // Catch: Exception -> L15
        return;
    }

    public static final void a(ub r3, String r4, String r5, String r6) {
        l5 r0 = r3.j;
        if (r0 == null) goto L6;
        String r1 = P0;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r0.c(r1, Intrinsics.o("onUserLandingCompleted ", r3));
    L6:
        r3.b("window.imraid.broadcastEvent('onUserLandingCompleted');");
        if (r5 == null) goto L11;
        r3.a(r5, "broadcastEvent('" + r4 + "Successful','" + r6 + "');");
        return;
    }

    public static final void a(ub r4, byte[] r5, WatermarkData r6) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        Intrinsics.checkNotNullParameter(r5, "$overlayBytes");
        Intrinsics.checkNotNullParameter(r6, "$watermarkData");
        if (r4.S.get() == true) goto L17;
        l5 r0 = r4.j;
        if (r0 == null) goto L8;
        String r1 = P0;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r0.a(r1, "adding overlay to renderview");
    L8:
        Context r2 = r4.getContext();
        Intrinsics.checkNotNullExpressionValue(r2, "context");
        float r7 = r6.getAlpha();
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r5, "watermarkBytes");
        BitmapDrawable r3 = new BitmapDrawable(BitmapFactory.decodeByteArray(r5, 0, r5.length));
        Shader.TileMode r8 = Shader.TileMode.REPEAT;
        r3.setTileModeXY(r8, r8);
        r3.setTargetDensity(r2.getResources().getDisplayMetrics());
        ViewGroup.LayoutParams r9 = new ViewGroup.LayoutParams(-1, -1);
        FrameLayout r10 = new FrameLayout(r2);
        r10.setLayoutParams(r9);
        r10.setBackground(r3);
        r10.setElevation(Float.MAX_VALUE);
        r10.setAlpha(r7);
        r10.setClickable(false);
        r10.setFocusable(false);
        Intrinsics.checkNotNullParameter(r10, "overlayLayout");
        Intrinsics.checkNotNullParameter(r4, "renderView");
        if (r4.getParent() == null) goto L15;
        ViewParent r11 = r4.getParent();
        if (r11 == null) goto L14;
        ((ViewGroup) r11).addView(r10, 0);
        goto L15
    L14:
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup");
    L15:
        r4.getViewableAd().a(r10, FriendlyObstructionPurpose.NOT_VISIBLE);
        r4.S.set(true);
        return;
    }

    public static final boolean a(ub r4, JsResult r5) {
        l5 r0 = r4.j;
        if (r0 == null) goto L7;
        String r2 = P0;
        Intrinsics.checkNotNullExpressionValue(r2, "TAG");
        r0.c(r2, Intrinsics.o("shouldRenderPopup ", r4));
    L7:
        if (r4.getRenderingConfig().shouldRenderPopup() == false) goto L9;
        return true;
    L9:
        r5.cancel();
        l5 r6 = r4.j;
        if (r6 == null) goto L13;
        String r1 = P0;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r6.c(r1, Intrinsics.o("firePopupBlockedEvent ", r4));
    L13:
        r4.b("window.mraidview.popupBlocked('popupBlocked')");
        return false;
    }

    public static /* synthetic */ void getAdType$annotations() {
    }

    public static /* synthetic */ void getImpressionType$annotations() {
    }

    public static /* synthetic */ void getMarkupType$annotations() {
    }

    public static /* synthetic */ void getMarkupTypeAdUnit$annotations() {
    }

    private final AdConfig.MraidConfig getMraidConfig() {
        AdConfig r0 = this.t;
        if (r0 != null) goto L6;
        Intrinsics.x("mAdConfig");
        r0 = null;
    L6:
        return r0.getMraidConfig();
    }

    public static /* synthetic */ void getNavBarTypeViaSettings$annotations() {
    }

    public static /* synthetic */ void getPlacementType$annotations() {
    }

    public static /* synthetic */ void getViewState$annotations() {
    }

    private final int getVisibilityTrackingMinPercentage() {
        AdConfig r1 = null;
        if (Intrinsics.c("audio", getAdType()) == false) goto L9;
        AdConfig r0 = this.t;
        if (r0 != null) goto L7;
        Intrinsics.x("mAdConfig");
    L15:
        return r1.getViewability().getAudioImpressionMinPercentageViewed();
    L7:
        r1 = r0;
        goto L15
    L9:
        AdConfig r2 = this.t;
        if (r2 != null) goto L12;
        Intrinsics.x("mAdConfig");
    L14:
        return r1.getViewability().getWebImpressionMinPercentageViewed();
    L12:
        r1 = r2;
        goto L14
    }

    private final void setSafeArea(JSONObject r4) {
        JSONObject r0 = r4.optJSONObject("1");
        if (r0 == null) goto L6;
        getSafeArea().put(1, r0);
    L6:
        JSONObject r5 = r4.optJSONObject("0");
        if (r5 == null) goto L11;
        getSafeArea().put(0, r5);
        return;
    }

    public final void A() {
        l5 r0 = this.j;
        if (r0 == null) goto L6;
        String r1 = P0;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r0.c(r1, Intrinsics.o("setFallbackImpressionType ", this));
    L6:
        String r2 = getAdType();
        AdConfig r3 = null;
        if (Intrinsics.c(r2, "banner") == false) goto L14;
        AdConfig r4 = this.t;
        if (r4 != null) goto L11;
        Intrinsics.x("mAdConfig");
    L12:
        byte r5 = r3.getViewability().getBannerImpressionType();
    L25:
        this.k = r5;
        return;
    L11:
        r3 = r4;
        goto L12
    L14:
        if (Intrinsics.c(r2, "audio") == false) goto L20;
        AdConfig r6 = this.t;
        if (r6 != null) goto L18;
        Intrinsics.x("mAdConfig");
    L19:
        r5 = r3.getViewability().getAudioImpressionType();
        goto L25
    L18:
        r3 = r6;
        goto L19
    L20:
        AdConfig r7 = this.t;
        if (r7 != null) goto L23;
        Intrinsics.x("mAdConfig");
    L24:
        r5 = r3.getViewability().getInterstitialImpressionType();
        goto L25
    L23:
        r3 = r7;
        goto L24
    }

    public final void B() {
        new q2(this, !this.C, !this.F, this.j).a();
    }

    public final void C() {
        getListener().e(this);
        l5 r0 = this.j;
        if (r0 == null) goto L6;
        String r1 = P0;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r0.c(r1, "ad dismissed");
    L6:
        l5 r2 = this.j;
        if (r2 == null) goto L10;
        r2.a();
    L10:
        f0 r3 = this.v0;
        if (r3 != null) goto L13;
        Intrinsics.x("adQualityManager");
        r3 = null;
    L13:
        r3.b();
    }

    public final void D() {
        l5 r0 = this.j;
        if (r0 == null) goto L6;
        String r1 = P0;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r0.c(r1, Intrinsics.o("updateActivitiesOrientationProperties ", this));
    L6:
        Activity r2 = this.m.get();
        if (r2 != null) goto L10;
        return;
    L10:
        if ((r2 instanceof InMobiAdActivity) == false) goto L16;
        xa r3 = this.u0;
        Intrinsics.checkNotNullParameter(r3, "orientationProperties");
        h5 r4 = ((InMobiAdActivity) r2).a;
        if (r4 != null) goto L14;
        Intrinsics.x("orientationHandler");
        r4 = null;
    L14:
        r4.a(r3);
        return;
    }

    @Override // com.inmobi.media.qc
    @Nullable
    public JSONObject a(int r2) {
        return this.H0.get(Integer.valueOf(r2));
    }

    @Override // com.inmobi.media.i
    public void a() {
        l5 r0 = this.j;
        if (r0 == null) goto L6;
        String r2 = P0;
        Intrinsics.checkNotNullExpressionValue(r2, "TAG");
        r0.c(r2, Intrinsics.o("dismissCurrentViewContainer ", this));
    L6:
        f8 r1 = this.s;
        ViewGroup r3 = null;
        if (r1 == null) goto L15;
        y7 r4 = r1.c;
        if (r4 == null) goto L13;
        r4.a();
    L13:
        r1.c = null;
    L15:
        if (Intrinsics.c("Expanded", this.p) == false) goto L61;
        l5 r5 = this.j;
        if (r5 == null) goto L21;
        String r7 = P0;
        Intrinsics.checkNotNullExpressionValue(r7, "TAG");
        r5.c(r7, Intrinsics.o("processCloseRequestOnExpandedRenderView ", this));
    L21:
        if (Intrinsics.c("Default", this.p) == true) goto L59;
        this.L = true;
        d8 r6 = this.q;
        if (r6 == null) goto L58;
        l5 r8 = r6.c;
        if (r8 == null) goto L31;
        String r9 = r6.d;
        Intrinsics.checkNotNullExpressionValue(r9, "TAG");
        r8.a(r9, "closeExpandedView");
    L31:
        if (r6.a.getOriginalRenderView() != null) goto L58;
        ViewGroup r10 = r6.e;
        if (r10 != null) goto L35;
        View r11 = null;
    L36:
        if (r11 == null) goto L58;
        View r12 = r11.findViewById(65535);
        ViewParent r13 = r6.a.getParent();
        if ((r13 instanceof ViewGroup) == false) goto L40;
        ViewGroup r14 = (ViewGroup) r13;
    L41:
        if (r14 == null) goto L44;
        r14.removeView(r6.a);
    L44:
        if (r12 != null) goto L46;
        ViewParent r15 = null;
    L48:
        if ((r15 instanceof ViewGroup) == false) goto L50;
        r3 = (ViewGroup) r15;
    L50:
        if (r3 == null) goto L53;
        r3.removeView(r12);
    L53:
        ViewGroup r16 = r6.e;
        if (r16 == null) goto L57;
        r16.addView(r6.a, r6.f, new RelativeLayout.LayoutParams(r16.getWidth(), r16.getHeight()));
    L57:
        r6.a.t();
        goto L58
    L46:
        r15 = r12.getParent();
        goto L48
    L40:
        r14 = null;
        goto L41
    L35:
        r11 = r10.getRootView();
    L58:
        j();
        this.L = false;
    L59:
        this.D = false;
    L130:
        if (p() == false) goto L136;
        y r17 = this.d0;
        if (r17 == null) goto L137;
        r17.a(this, getFullScreenActivity());
        return;
    L137:
        return;
    L136:
        return;
    L61:
        if (Intrinsics.c("Resized", this.p) == false) goto L122;
        l5 r18 = this.j;
        if (r18 == null) goto L67;
        String r19 = P0;
        Intrinsics.checkNotNullExpressionValue(r19, "TAG");
        r18.c(r19, Intrinsics.o("processCloseRequestOnResizedRenderView ", this));
    L67:
        if (Intrinsics.c("Default", this.p) == true) goto L130;
        this.L = true;
        g8 r20 = this.r;
        if (r20 == null) goto L120;
        l5 r21 = r20.b;
        if (r21 == null) goto L76;
        r21.a("MraidResizeProcession", "closeResizedView()");
    L76:
        ViewParent r22 = r20.a.getParent();
        if ((r22 instanceof ViewGroup) == false) goto L79;
        ViewGroup r23 = (ViewGroup) r22;
    L80:
        if (r23 != null) goto L82;
        View r24 = null;
    L83:
        if (r24 != null) goto L85;
        View r25 = null;
    L86:
        ViewGroup r26 = r20.c;
        if (r26 != null) goto L89;
        View r27 = null;
    L90:
        if (r27 != null) goto L92;
        View r28 = null;
    L93:
        if (r28 != null) goto L95;
        ViewParent r29 = null;
    L97:
        if ((r29 instanceof ViewGroup) == false) goto L99;
        ViewGroup r30 = (ViewGroup) r29;
    L100:
        if (r25 != null) goto L102;
        ViewParent r31 = null;
    L104:
        if ((r31 instanceof ViewGroup) == false) goto L106;
        r3 = (ViewGroup) r31;
    L106:
        if (r3 == null) goto L109;
        r3.removeView(r25);
    L109:
        if (r30 == null) goto L112;
        r30.removeView(r28);
    L112:
        if (r23 == null) goto L115;
        r23.removeView(r20.a);
    L115:
        ViewGroup r32 = r20.c;
        if (r32 == null) goto L119;
        r32.addView(r20.a, r20.d, new RelativeLayout.LayoutParams(r32.getWidth(), r32.getHeight()));
    L119:
        r20.a.t();
        goto L120
    L102:
        r31 = r25.getParent();
        goto L104
    L99:
        r30 = null;
        goto L100
    L95:
        r29 = r28.getParent();
        goto L97
    L92:
        r28 = r27.findViewById(65535);
        goto L93
    L89:
        r27 = r26.getRootView();
        goto L90
    L85:
        r25 = r24.findViewById(65534);
        goto L86
    L82:
        r24 = r23.getRootView();
        goto L83
    L79:
        r23 = null;
    L120:
        setAndUpdateViewState("Default");
        C();
        this.L = false;
        goto L130
    L122:
        if (Intrinsics.c("Default", this.p) == false) goto L130;
        setAndUpdateViewState("Hidden");
        ViewParent r33 = getParent();
        if (1 != this.b) goto L127;
        j();
        goto L130
    L127:
        if ((r33 instanceof ViewGroup) == false) goto L130;
        ((ViewGroup) r33).removeAllViews();
        goto L130
    }

    @Override // com.inmobi.media.i
    public void a(byte r4, @Nullable Map<String, String> r5) {
        l5 r6 = this.j;
        if (r6 == null) goto L7;
        String r0 = P0;
        Intrinsics.checkNotNullExpressionValue(r0, "TAG");
        r6.c(r0, "fireEvent " + this + ' ' + r4);
        return;
    }

    @Override // com.inmobi.media.c8.a
    public void a(@NotNull c8 r5) {
        Intrinsics.checkNotNullParameter(r5, "movementGestureDetector");
        if (getRenderingConfig().getSupportedGestures().contains(2) == true) goto L9;
        l5 r6 = this.j;
        if (r6 == null) goto L19;
        String r0 = P0;
        Intrinsics.checkNotNullExpressionValue(r0, "TAG");
        r6.a(r0, "Pan gesture is disabled from config");
        return;
    L19:
        return;
    L9:
        l5 r1 = this.j;
        if (r1 == null) goto L17;
        String r2 = P0;
        Intrinsics.checkNotNullExpressionValue(r2, "TAG");
        StringBuilder r3 = new StringBuilder();
        r3.append("onPanDetected\n ");
        JSONArray r4 = r5.j;
        if (r4 != null) goto L15;
        Integer r7 = null;
    L16:
        r3.append(r7);
        r3.append(" \n ");
        r3.append(r5.j);
        r1.c(r2, kotlin.text.h.f(r3.toString()));
        goto L17
    L15:
        r7 = Integer.valueOf(r4.length());
    L17:
        b("window.imraidview.onGestureDetected('2', '" + r5.j + "');");
    }

    @Override // com.inmobi.media.c8.a
    public void a(@NotNull c8 r7, @NotNull MotionEvent r8, @NotNull MotionEvent r9) {
        Intrinsics.checkNotNullParameter(r7, "movementGestureDetector");
        Intrinsics.checkNotNullParameter(r8, "initialEvent");
        Intrinsics.checkNotNullParameter(r9, "endEvent");
        if (getRenderingConfig().getSupportedGestures().contains(3) == true) goto L9;
        l5 r10 = this.j;
        if (r10 == null) goto L15;
        String r11 = P0;
        Intrinsics.checkNotNullExpressionValue(r11, "TAG");
        r10.a(r11, "Rotation gesture is disabled from config");
        return;
    L15:
        return;
    L9:
        l5 r0 = this.j;
        if (r0 == null) goto L13;
        String r2 = P0;
        Intrinsics.checkNotNullExpressionValue(r2, "TAG");
        r0.c(r2, kotlin.text.h.f(" Rotation detected " + r7.i + " \n " + r8 + " \n " + r9));
    L13:
        JSONArray r12 = new JSONArray();
        r12.put(new JSONArray(kotlin.collections.r.p(new Integer[]{Integer.valueOf(r2.a(r8.getX())), Integer.valueOf(r2.a(r8.getY()))})));
        r12.put(new JSONArray(kotlin.collections.r.p(new Integer[]{Integer.valueOf(r2.a(r8.getX(1))), Integer.valueOf(r2.a(r8.getY(1)))})));
        r12.put(new JSONArray(kotlin.collections.r.p(new Integer[]{Integer.valueOf(r2.a(r9.getX())), Integer.valueOf(r2.a(r9.getY()))})));
        r12.put(new JSONArray(kotlin.collections.r.p(new Integer[]{Integer.valueOf(r2.a(r9.getX(1))), Integer.valueOf(r2.a(r9.getY(1)))})));
        b("window.imraidview.onGestureDetected('3', '" + r12 + "');");
    }

    @Override // com.inmobi.media.ya
    public void a(@NotNull va r3) {
        Intrinsics.checkNotNullParameter(r3, "orientation");
        l5 r4 = this.j;
        if (r4 == null) goto L7;
        String r0 = P0;
        Intrinsics.checkNotNullExpressionValue(r0, "TAG");
        r4.c(r0, Intrinsics.o("onOrientationUpdate ", this));
    L7:
        if (Intrinsics.c("Resized", this.p) == true) goto L9;
        return;
    L9:
        if (this.x == null) goto L16;
        g8 r5 = this.r;
        if (r5 == null) goto L17;
        r5.a();
        return;
    L17:
        return;
    }

    @SuppressLint({"AddJavascriptInterface"})
    @TargetApi(ConnectionResult.SERVICE_MISSING_PERMISSION)
    public final void a(@Nullable wb r24, @NotNull AdConfig r25) {
        Intrinsics.checkNotNullParameter(r25, "adConfig");
        l5 r7 = this.j;
        if (r7 == null) goto L7;
        String r9 = P0;
        Intrinsics.checkNotNullExpressionValue(r9, "TAG");
        r7.a(r9, Intrinsics.o("initialize ", this));
    L7:
        if (Intrinsics.c(this.A0, "htmlUrl") == false) goto L9;
        getSettings().setMixedContentMode(2);
    L9:
        this.t = r25;
        l5 r8 = this.j;
        if (r8 == null) goto L14;
        String r10 = P0;
        Intrinsics.checkNotNullExpressionValue(r10, "TAG");
        r8.c(r10, Intrinsics.o("setImpressionParams ", this));
    L14:
        if (this.c != null) goto L144;
    L15:
        z();
    L90:
        this.o = r24;
        ViewParent r3 = getParent();
        if ((r3 instanceof ViewGroup) == false) goto L93;
        ViewGroup r4 = (ViewGroup) r3;
    L94:
        this.n = new WeakReference(r4);
        setBackgroundColor(getRenderingConfig().getWebviewBackgroundColor());
        new e8(getMraidConfig().getUrl(), getMraidConfig().getMaxRetries(), getMraidConfig().getRetryInterval(), getMraidConfig().getExpiry(), this.j).a();
        setImportantForAccessibility(2);
        setScrollable(false);
        if (this.E0 == false) goto L100;
        JSONObject r2 = w3.g;
        if (r2 == null) goto L100;
        setSafeArea(r2);
    L100:
        l5 r5 = this.j;
        if (r5 == null) goto L104;
        String r6 = P0;
        Intrinsics.checkNotNullExpressionValue(r6, "TAG");
        r5.c(r6, "safeArea Read from cache - " + this.H0 + " and navBarType - " + this.F0);
    L104:
        getSettings().setMediaPlaybackRequiresUserGesture(false);
        getSettings().setJavaScriptEnabled(true);
        getSettings().setDomStorageEnabled(getAdConfig().getRendering().getEnableDomStorage());
        getSettings().setGeolocationEnabled(true);
        if (this.e == false) goto L111;
        l5 r11 = this.j;
        if (r11 == null) goto L110;
        String r12 = P0;
        Intrinsics.checkNotNullExpressionValue(r12, "TAG");
        r11.a(r12, "view is in-app browser. Using EmbeddedBrowserViewClient.");
    L110:
        c4 r13 = new c4(this.j);
        this.r0 = r13;
        Unit r14 = Unit.a;
        WebViewClient r15 = r13;
    L135:
        setWebViewClient(r15);
        setWebChromeClient(this.K0);
        if (this.e == true) goto L142;
        n6 r16 = new n6(this, this.b);
        l5 r17 = this.j;
        if (r17 == null) goto L141;
        Intrinsics.checkNotNullParameter(r17, "logger");
        r16.d = r17;
    L141:
        addJavascriptInterface(r16, "sdkController");
    L142:
        this.q = new d8(this, getMarkupType(), this.j);
        this.r = new g8(this, this.j);
        this.s = new f8(this, this.j);
        this.w = new o4();
        this.x = new fc("top-right", true);
        this.v0 = new f0(r25.getAdQuality(), this.j);
        return;
    L111:
        l5 r18 = this.j;
        if (r18 == null) goto L115;
        String r19 = P0;
        Intrinsics.checkNotNullExpressionValue(r19, "TAG");
        r18.a(r19, "view is ad. Using RenderViewClient");
    L115:
        vb r20 = this.q0;
        String r21 = getAdType();
        if (Intrinsics.c(r21, "banner") == false) goto L123;
        AdConfig r22 = this.t;
        if (r22 != null) goto L120;
        Intrinsics.x("mAdConfig");
        AdConfig r110 = null;
    L121:
        int r23 = r110.getRendering().getBannerNetworkLoadsLimit();
    L134:
        r20.b = r23;
        r15 = this.q0;
        goto L135
    L120:
        r110 = r22;
        goto L121
    L123:
        if (Intrinsics.c(r21, "audio") == false) goto L129;
        AdConfig r26 = this.t;
        if (r26 != null) goto L127;
        Intrinsics.x("mAdConfig");
        AdConfig r111 = null;
    L128:
        r23 = r111.getRendering().getAudioNetworkLoadsLimit();
        goto L134
    L127:
        r111 = r26;
        goto L128
    L129:
        AdConfig r27 = this.t;
        if (r27 != null) goto L132;
        Intrinsics.x("mAdConfig");
        AdConfig r112 = null;
    L133:
        r23 = r112.getRendering().getOtherNetworkLoadsLimit();
        goto L134
    L132:
        r112 = r27;
        goto L133
    L93:
        r4 = null;
        goto L94
    L144:
        z();     // Catch: Exception -> L81 JSONException -> L86
        Iterator<yd> r28 = this.c.iterator();     // Catch: Exception -> L81 JSONException -> L86
    L19:
        if (r28.hasNext() == false) goto L90;
        yd r113 = r28.next();     // Catch: Exception -> L81 JSONException -> L86
        if (r113.a != 2) goto L19;
        if (r113.b.containsKey("type") == false) goto L30;
        Object r114 = r113.b.get("type");     // Catch: Exception -> L81 JSONException -> L86
        if (r114 == null) goto L29;
        this.k = (byte) ((Integer) r114).intValue();     // Catch: Exception -> L81 JSONException -> L86
    L32:
        if (r113.b.containsKey(CrashHianalyticsData.TIME) == false) goto L38;
        Object r115 = r113.b.get(CrashHianalyticsData.TIME);     // Catch: Exception -> L81 JSONException -> L86
        if (r115 == null) goto L37;
        this.l0 = ((Integer) r115).intValue();     // Catch: Exception -> L81 JSONException -> L86
    L40:
        if (r113.b.containsKey("view") == false) goto L46;
        Object r116 = r113.b.get("view");     // Catch: Exception -> L81 JSONException -> L86
        if (r116 == null) goto L45;
        this.m0 = ((Integer) r116).intValue();     // Catch: Exception -> L81 JSONException -> L86
    L48:
        if (this.k != 2) goto L19;
        if (r113.b.containsKey("pixel") == false) goto L56;
        Object r117 = r113.b.get("pixel");     // Catch: Exception -> L81 JSONException -> L86
        if (r117 == null) goto L55;
        this.k0 = ((Integer) r117).intValue();     // Catch: Exception -> L81 JSONException -> L86
    L58:
        if (r113.b.containsKey("frame") == true) goto L59;
        A();     // Catch: Exception -> L81 JSONException -> L86
        goto L19
    L59:
        Object r118 = r113.b.get("frame");     // Catch: Exception -> L81 JSONException -> L86
        if ((r118 instanceof JSONArray) == false) goto L62;
        JSONArray r119 = (JSONArray) r118;     // Catch: Exception -> L81 JSONException -> L86
    L63:
        if (r119 == null) goto L19;
        this.i0 = new int[r119.length()];     // Catch: Exception -> L81 JSONException -> L86
        int r120 = r119.length();     // Catch: Exception -> L81 JSONException -> L86
        if (r120 <= 0) goto L19;
        int r121 = 0;
    L68:
        int r122 = r121 + 1;     // Catch: Exception -> L81 JSONException -> L86
        int[] r123 = this.i0;     // Catch: Exception -> L81 JSONException -> L86
        if (r123 == null) goto L74;
        Object r124 = r119.get(r121);     // Catch: Exception -> L81 JSONException -> L86
        if (r124 == null) goto L78;
        r123[r121] = ((Integer) r124).intValue();     // Catch: Exception -> L81 JSONException -> L86
        goto L74
    L78:
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");     // Catch: Exception -> L81 JSONException -> L86
    L74:
        if (r122 >= r120) goto L19;
        r121 = r122;
        goto L68
    L62:
        r119 = null;
        goto L63
    L55:
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");     // Catch: Exception -> L81 JSONException -> L86
    L56:
        A();     // Catch: Exception -> L81 JSONException -> L86
        goto L58
    L45:
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");     // Catch: Exception -> L81 JSONException -> L86
    L46:
        x();     // Catch: Exception -> L81 JSONException -> L86
        goto L48
    L37:
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");     // Catch: Exception -> L81 JSONException -> L86
    L38:
        y();     // Catch: Exception -> L81 JSONException -> L86
        goto L40
    L29:
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");     // Catch: Exception -> L81 JSONException -> L86
    L30:
        A();     // Catch: Exception -> L81 JSONException -> L86
    L86:
        l5 r29 = this.j;
        if (r29 == null) goto L15;
        String r30 = P0;
        Intrinsics.checkNotNullExpressionValue(r30, "TAG");
        String r31 = "Exception in parsing the impressionType and pixel frame";
    L85:
        r29.b(r30, r31);
    L81:
        r29 = this.j;
        if (r29 == null) goto L15;
        r30 = P0;
        Intrinsics.checkNotNullExpressionValue(r30, "TAG");
        r31 = "SDK encountered an unexpected error in parsing impression parameters";
        goto L85
    }

    @Override // com.inmobi.media.qb
    public void a(@NotNull String r7) {
        Intrinsics.checkNotNullParameter(r7, "mraidApi");
        l5 r0 = this.j;
        if (r0 == null) goto L6;
        String r2 = P0;
        Intrinsics.checkNotNullExpressionValue(r2, "TAG");
        r0.c(r2, Intrinsics.o("sendFraudBeaconAndTelemetryEvent ", this));
    L6:
        l5 r1 = this.j;
        if (r1 == null) goto L10;
        String r3 = P0;
        Intrinsics.checkNotNullExpressionValue(r3, "TAG");
        r1.c(r3, "fireDetectAutoRedirectFraud " + this + ' ' + r7);
    L10:
        b("window.mraidview.fireRedirectFraudBeacon('" + r7 + "')");
        String r4 = getAdType();
        if (r4 != null) goto L13;
        r4 = "banner";
    L13:
        l5 r5 = this.j;
        if (r5 == null) goto L17;
        String r6 = P0;
        Intrinsics.checkNotNullExpressionValue(r6, "TAG");
        r5.a(r6, "sendTelemetryForAutoRedirectFraud " + this + ' ' + r7 + ' ' + r4);
    L17:
        HashMap r8 = new HashMap();
        String r9 = getCreativeId();
        if (r9 == null) goto L21;
        r8.put("creativeId", r9);
    L21:
        r8.put("trigger", r7);
        String r10 = getImpressionId();
        if (r10 == null) goto L25;
        r8.put("impressionId", r10);
    L25:
        r8.put("adType", r4);
        a("BlockAutoRedirection", r8);
    }

    public final void a(@Nullable String r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, "callback");
        l5 r0 = this.j;
        if (r0 == null) goto L6;
        String r1 = P0;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r0.c(r1, Intrinsics.o("fireJavaScriptCallback ", this));
    L6:
        if (r4 != null) goto L8;
        return;
    L8:
        b(r4 + '.' + r5);
    }

    @Override // com.inmobi.media.d2
    public void a(@NotNull String r4, @NotNull String r5, @NotNull String r6) {
        Intrinsics.checkNotNullParameter(r4, "jsCallbackNamespace");
        Intrinsics.checkNotNullParameter(r5, "callback");
        Intrinsics.checkNotNullParameter(r6, "blob");
        l5 r0 = this.j;
        if (r0 == null) goto L6;
        String r1 = P0;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r0.c(r1, "retrievedBlob");
    L6:
        a(r4, r5 + '(' + r6 + ");");
    }

    public final void a(String r4, Map<String, Object> r5) {
        l5 r0 = this.j;
        if (r0 == null) goto L6;
        String r1 = P0;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r0.c(r1, Intrinsics.o("processTelemetryEvent ", this));
    L6:
        getListener().b(r4, r5);
    }

    @Override // com.inmobi.media.qc
    public void a(@NotNull JSONObject r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "area");
        this.H0.put(Integer.valueOf(r3), r2);
    }

    public final void a(boolean r5) {
        l5 r0 = this.j;
        if (r0 == null) goto L6;
        String r2 = P0;
        Intrinsics.checkNotNullExpressionValue(r2, "TAG");
        r0.c(r2, Intrinsics.o("fireNextAdLoadComplete ", this));
    L6:
        String r6 = "window.imraidview.broadcastEvent('adLoadSuccess'," + r5 + ");";
        l5 r1 = this.j;
        if (r1 == null) goto L10;
        String r3 = P0;
        Intrinsics.checkNotNullExpressionValue(r3, "TAG");
        r1.a(r3, r6 + " Index: " + getCurrentRenderingPodAdIndex());
    L10:
        b(r6);
    }

    @Override // com.inmobi.media.i
    @TargetApi(11)
    public void b() {
        l5 r0 = this.j;
        if (r0 == null) goto L7;
        String r1 = P0;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r0.c(r1, Intrinsics.o("destroyContainer ", this));
    L7:
        if (this.I.get() == false) goto L10;
        return;
    L10:
        if (this.D == true) goto L13;
        this.D = true;
        return;
    L13:
        this.I.set(true);
        c3 r2 = this.I0;
        if (r2 == null) goto L17;
        r2.b();
    L17:
        this.L = true;
        this.P = -1;
        removeJavascriptInterface("sdkController");
        f8 r3 = this.s;
        AdConfig r4 = null;
        if (r3 == null) goto L33;
        w7 r5 = r3.d;
        if (r5 == null) goto L24;
        r5.a();
    L24:
        r3.d = null;
        w7 r6 = r3.e;
        if (r6 == null) goto L28;
        r6.a();
    L28:
        r3.e = null;
        w7 r7 = r3.f;
        if (r7 == null) goto L32;
        r7.a();
    L32:
        r3.f = null;
    L33:
        this.m.clear();
        WeakReference<ViewGroup> r8 = this.n;
        if (r8 == null) goto L37;
        r8.clear();
    L37:
        ye r9 = this.e0;
        if (r9 == null) goto L41;
        r9.e();
    L41:
        ye r10 = this.e0;
        if (r10 == null) goto L45;
        r10.a();
    L45:
        setFriendlyViews(null);
        this.s0 = null;
        this.o = null;
        this.a0 = null;
        this.d0 = null;
        ViewParent r11 = getParent();
        if (r11 == null) goto L48;
        ((ViewGroup) r11).removeView(this);
        removeAllViews();
    L48:
        AdConfig r12 = this.t;
        if (r12 != null) goto L51;
        Intrinsics.x("mAdConfig");
    L52:
        AdConfig.OmidConfig r13 = r4.getViewability().getOmidConfig();
        if (this.f0 == true) goto L55;
    L59:
        destroy();
        return;
    L55:
        if (r13.isOmidEnabled() == false) goto L59;
        ta.c.getClass();
        if (Omid.isActive() == false) goto L59;
        new yb(this, r13.getWebViewRetainTime()).a();
        return;
    L51:
        r4 = r12;
        goto L52
    }

    @Override // com.inmobi.media.c8.a
    public void b(@NotNull c8 r6, @NotNull MotionEvent r7, @NotNull MotionEvent r8) {
        Intrinsics.checkNotNullParameter(r6, "movementGestureDetector");
        Intrinsics.checkNotNullParameter(r7, "initialEvent");
        Intrinsics.checkNotNullParameter(r8, "endEvent");
        if (getRenderingConfig().getSupportedGestures().contains(4) == true) goto L9;
        l5 r9 = this.j;
        if (r9 == null) goto L15;
        String r10 = P0;
        Intrinsics.checkNotNullExpressionValue(r10, "TAG");
        r9.a(r10, "Pinch gesture is disabled from config");
        return;
    L15:
        return;
    L9:
        l5 r11 = this.j;
        if (r11 == null) goto L13;
        String r1 = P0;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r11.c(r1, kotlin.text.h.f(" onScaleDetected\n " + r7 + " \n " + r8));
    L13:
        JSONArray r12 = new JSONArray();
        float r0 = 2;
        r12.put(new JSONArray(kotlin.collections.r.p(new Integer[]{Integer.valueOf(r2.a((r8.getX() + r8.getX(1)) / r0)), Integer.valueOf(r2.a((r8.getY() + r8.getY(1)) / r0))})));
        b("window.imraidview.onGestureDetected('4', '" + r12 + "');");
    }

    @Override // com.inmobi.media.qc
    public void b(@NotNull va r5) {
        Intrinsics.checkNotNullParameter(r5, "orientation");
        l5 r1 = this.j;
        if (r1 == null) goto L6;
        String r2 = P0;
        Intrinsics.checkNotNullExpressionValue(r2, "TAG");
        r1.a(r2, Intrinsics.o("fireOnSafeAreaChanged ", this));
    L6:
        Integer r3 = this.F0;
        if (r3 != null) goto L11;
        r3 = this.G0;
        if (r3 != null) goto L11;
        return;
    L11:
        JSONObject r4 = this.H0.get(Integer.valueOf(r3.intValue()));
        JSONObject r6 = null;
        if (r4 != null) goto L14;
        JSONObject r7 = null;
    L15:
        if (r7 == null) goto L27;
        r6 = new JSONObject(r7.toString()).put("orientation", wa.a(r5));     // Catch: Exception -> L19
    L20:
        if (r6 == null) goto L28;
        b("window.imraid.broadcastEvent('onSafeAreaChange', " + r6 + ')');
        return;
    L28:
        return;
    L27:
        return;
    L14:
        r7 = r4.optJSONObject(String.valueOf(wa.a(r5)));
        goto L15
    }

    public final void b(@NotNull final String r5) {
        Intrinsics.checkNotNullParameter(r5, "js");
        l5 r0 = this.j;
        if (r0 == null) goto L6;
        String r1 = P0;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r0.a(r1, "injectJavaScript " + this + " - " + r5);
    L6:
        Intrinsics.checkNotNullParameter(r5, "value");
        new Handler(getContainerContext().getMainLooper()).postAtFrontOfQueue(new el(this, r5));
    }

    public final void b(@Nullable String r5, @NotNull String r6) {
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.Notification.URL);
        l5 r0 = this.j;
        if (r0 == null) goto L7;
        String r2 = P0;
        Intrinsics.checkNotNullExpressionValue(r2, "TAG");
        r0.c(r2, Intrinsics.o("processMediaPlaybackRequest ", this));
    L7:
        if (1 != this.b) goto L9;
    L15:
        Activity r1 = this.m.get();
        if (r1 != null) goto L23;
        l5 r7 = this.j;
        if (r7 == null) goto L21;
        String r3 = P0;
        Intrinsics.checkNotNullExpressionValue(r3, "TAG");
        r7.b(r3, "Media playback is  not allowed before it is visible! Ignoring request ...");
    L21:
        b(r5, "Media playback is  not allowed before it is visible! Ignoring request ...", "playVideo");
        return;
    L23:
        f8 r8 = this.s;
        if (r8 == null) goto L29;
        r8.a(r6, r1);
        return;
    L29:
        return;
    L9:
        if (Intrinsics.c("Expanded", this.p) == true) goto L15;
        l5 r9 = this.j;
        if (r9 == null) goto L28;
        String r10 = P0;
        Intrinsics.checkNotNullExpressionValue(r10, "TAG");
        r9.b(r10, "Media playback is only supported on full screen ads! Ignoring request ...");
        return;
    }

    public final void b(@Nullable String r5, @NotNull String r6, @Nullable String r7) {
        Intrinsics.checkNotNullParameter(r6, CrashHianalyticsData.MESSAGE);
        l5 r0 = this.j;
        if (r0 == null) goto L6;
        String r1 = P0;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r0.c(r1, "fireError " + this + " - " + r6 + " - " + r7);
    L6:
        if (r5 == null) goto L11;
        if (r7 == null) goto L12;
        a(r5, "broadcastEvent('error',\"" + r6 + "\", \"" + r7 + "\")");
        return;
    L12:
        return;
    }

    public final void b(boolean r5) {
        l5 r0 = this.j;
        if (r0 == null) goto L6;
        String r2 = P0;
        Intrinsics.checkNotNullExpressionValue(r2, "TAG");
        r0.a(r2, Intrinsics.o("fireNextAdShowComplete ", this));
    L6:
        String r6 = "window.imraidview.broadcastEvent('adShowSuccess'," + r5 + ");";
        l5 r1 = this.j;
        if (r1 == null) goto L10;
        String r3 = P0;
        Intrinsics.checkNotNullExpressionValue(r3, "TAG");
        r1.c(r3, r6 + " Index: " + getCurrentRenderingPodAdIndex());
    L10:
        b(r6);
    }

    public final void c(@Nullable String r8) {
        ac r0 = this.T;
        if (r0 == null) goto L6;
        r0.b();
    L6:
        l5 r1 = this.j;
        if (r1 == null) goto L10;
        String r2 = P0;
        Intrinsics.checkNotNullExpressionValue(r2, "TAG");
        r1.c(r2, Intrinsics.o("loadDataInWebView ", this));
    L10:
        this.L = false;
        if (this.I.get() == true) goto L14;
        Intrinsics.e(r8);
        loadDataWithBaseURL("", r8, "text/html", "UTF-8", null);
        return;
    }

    public final void c(@Nullable String r9, @NotNull String r10, @NotNull String r11) {
        Intrinsics.checkNotNullParameter(r10, "contentId");
        Intrinsics.checkNotNullParameter(r11, RemoteMessageConst.Notification.URL);
        l5 r1 = this.j;
        if (r1 == null) goto L6;
        String r3 = P0;
        Intrinsics.checkNotNullExpressionValue(r3, "TAG");
        r1.a(r3, Intrinsics.o("processSaveContentRequest ", this));
    L6:
        l5 r2 = this.j;
        if (r2 == null) goto L11;
        String r4 = P0;
        Intrinsics.checkNotNullExpressionValue(r4, "TAG");
        r2.c(r4, "saveContent called: content ID: " + r10 + "; URL: " + r11);
    L11:
        if (g("saveContent") == true) goto L20;
        l5 r5 = this.j;
        if (r5 == null) goto L16;
        String r6 = P0;
        Intrinsics.checkNotNullExpressionValue(r6, "TAG");
        r5.b(r6, "saveContent called despite the fact that it is not supported");
    L16:
        JSONObject r7 = new JSONObject();
        r7.put(RemoteMessageConst.Notification.URL, r11);     // Catch: JSONException -> L22
        r7.put("reason", 7);     // Catch: JSONException -> L22
    L18:
        String r8 = r7.toString();
        Intrinsics.checkNotNullExpressionValue(r8, "result.toString()");
        a(r9, "sendSaveContentResult(\"saveContent_" + r10 + "\", 'failed', \"" + kotlin.text.h.J(r8, "\"", "\\\"", false, 4, null) + "\");");
        return;
    L20:
        HashSet r12 = new HashSet();
        r12.add(new pb((byte) -1, r11));
        String r13 = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(r13, "randomUUID().toString()");
        com.inmobi.media.g r14 = new com.inmobi.media.g(r13, null, r12, this.L0, r10);
        r14.c = r9;
        c1.a.a(r14);
    }

    public final void c(boolean r15) {
        if (r15 == false) goto L4;
        cf r0 = cf.c;
    L6:
        if (this.E == r0) goto L85;
        l5 r1 = this.j;
        if (r1 == null) goto L12;
        String r4 = P0;
        Intrinsics.checkNotNullExpressionValue(r4, "TAG");
        r1.c(r4, "handleVisibilityChange " + r0 + ' ' + this);
    L12:
        if (this.L == true) goto L86;
        this.E = r0;
        if (r15 == false) goto L16;
        getListener().j(this);
    L16:
        l5 r2 = this.j;
        if (r2 == null) goto L20;
        String r3 = P0;
        Intrinsics.checkNotNullExpressionValue(r3, "TAG");
        r2.c(r3, "fireViewableChange " + this + ' ' + r15);
    L20:
        b("window.mraidview.broadcastEvent('viewableChange'," + r15 + ");");
        l5 r16 = this.j;
        if (r16 == null) goto L24;
        String r5 = P0;
        Intrinsics.checkNotNullExpressionValue(r5, "TAG");
        r16.a(r5, "fireAQSession");
    L24:
        l5 r17 = this.j;
        if (r17 == null) goto L28;
        String r6 = P0;
        Intrinsics.checkNotNullExpressionValue(r6, "TAG");
        r17.c(r6, "AQ - " + getAdType() + " type - sdk - " + Build.VERSION.SDK_INT);
    L28:
        boolean r7 = false;
        if (Intrinsics.c(getAdType(), "int") == true) goto L31;
    L59:
        f0 r18 = this.v0;
        if (r18 != null) goto L62;
        Intrinsics.x("adQualityManager");
        f0 r8 = null;
    L63:
        r8.getClass();
        Intrinsics.checkNotNullParameter(this, "adView");
        if (r8.c() == true) goto L69;
        l5 r19 = r8.b;
        if (r19 == null) goto L93;
    L68:
        r19.c("AdQualityManager", "session state invalid");
        return;
    L93:
        return;
    L69:
        l5 r110 = r8.b;
        if (r110 == null) goto L73;
        r110.c("AdQualityManager", "session start trigger...");
    L73:
        r8.c.set(true);
        AdQualityControl r111 = r8.g;
        if (r111 != null) goto L77;
    L79:
        if (r7 == false) goto L90;
        AdQualityControl r112 = r8.g;
        if (r112 == null) goto L94;
        r8.a(this, (long) (r112.getScreenshotDelayInSeconds() * 1000), false, null);
        return;
    L94:
        return;
    L90:
        return;
    L77:
        if (r111.getTakeScreenshot() != true) goto L79;
        r7 = true;
        goto L79
    L62:
        r8 = r18;
        goto L63
    L31:
        if (Build.VERSION.SDK_INT < 29) goto L59;
        Activity r9 = this.m.get();
        if (r9 == null) goto L59;
        f0 r113 = this.v0;
        if (r113 != null) goto L38;
        Intrinsics.x("adQualityManager");
        f0 r10 = null;
    L39:
        r10.getClass();
        Intrinsics.checkNotNullParameter(r9, "activity");
        if (r10.c() == true) goto L44;
        r19 = r10.b;
        if (r19 != null) goto L68;
        return;
    L44:
        l5 r114 = r10.b;
        if (r114 == null) goto L48;
        r114.c("AdQualityManager", "session start trigger...");
    L48:
        r10.c.set(true);
        AdQualityControl r115 = r10.g;
        if (r115 != null) goto L52;
    L54:
        if (r7 == false) goto L87;
        AdQualityControl r116 = r10.g;
        if (r116 == null) goto L92;
        r10.a(r9, (long) (r116.getScreenshotDelayInSeconds() * 1000), false, null);
        return;
    L92:
        return;
    L87:
        return;
    L52:
        if (r115.getTakeScreenshot() != true) goto L54;
        r7 = true;
        goto L54
    L38:
        r10 = r113;
        goto L39
    L86:
        return;
    L85:
        return;
    L4:
        r0 = cf.b;
        goto L6
    }

    @Override // com.inmobi.media.i
    public boolean c() {
        return this.I.get();
    }

    public final void d(String r5) {
        l5 r0 = this.j;
        if (r0 == null) goto L6;
        String r1 = P0;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r0.c(r1, "loadScript " + this + " - " + r5);
    L6:
        loadUrl(r5);
    }

    public final void d(boolean r5) {
        l5 r0 = this.j;
        if (r0 == null) goto L6;
        String r1 = P0;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r0.c(r1, "processDisableCloseRegionRequest " + this + ' ' + r5);
    L6:
        this.F = r5;
        B();
    }

    @Override // com.inmobi.media.qb
    public boolean d() {
        l5 r0 = this.j;
        if (r0 == null) goto L7;
        String r1 = P0;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r0.c(r1, "canRedirectExternally Called");
    L7:
        if (getRenderingConfig() != null) goto L10;
    L14:
        return false;
    L10:
        if (getRenderingConfig().getAutoRedirectionEnforcement() == true) goto L12;
    L15:
        return true;
    L12:
        if (o() == false) goto L14;
        goto L14
    }

    @Override // com.inmobi.media.i
    public void e() {
        l5 r1 = this.j;
        if (r1 == null) goto L6;
        String r3 = P0;
        Intrinsics.checkNotNullExpressionValue(r3, "TAG");
        r1.a(r3, Intrinsics.o("disableHardwareAcceleration called. ", this));
    L6:
        this.M = false;
        ub.class.getMethod("setLayerType", new Class[]{Integer.TYPE, Paint.class}).invoke(this, new Object[]{1, null});     // Catch: InvocationTargetException -> L9 IllegalAccessException -> L13 IllegalArgumentException -> L17 NoSuchMethodException -> L21
    L29:
        return;
    L13:
        e = e;
        l5 r4 = this.j;
        if (r4 == null) goto L31;
    L25:
        String r5 = P0;
        Intrinsics.checkNotNullExpressionValue(r5, "TAG");
        r4.a(r5, "disableHardwareAcceleration failed.", e);
        return;
    L31:
        return;
    L17:
        e = e;
        r4 = this.j;
        if (r4 != null) goto L25;
        return;
    L21:
        e = e;
        r4 = this.j;
        if (r4 != null) goto L25;
        return;
    L9:
        e = e;
        r4 = this.j;
        if (r4 != null) goto L25;
    }

    public final void e(@Nullable String r4) {
        ac r0 = this.T;
        if (r0 == null) goto L6;
        r0.b();
    L6:
        l5 r1 = this.j;
        if (r1 == null) goto L10;
        String r2 = P0;
        Intrinsics.checkNotNullExpressionValue(r2, "TAG");
        r1.c(r2, Intrinsics.o("loadUrlInWebView ", this));
    L10:
        this.L = false;
        if (this.I.get() == true) goto L16;
        if (r4 == null) goto L17;
        loadUrl(r4);
        return;
    L17:
        return;
    }

    public final void e(boolean r5) {
        l5 r0 = this.j;
        if (r0 == null) goto L6;
        String r1 = P0;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r0.c(r1, "processUseCustomCloseRequest " + this + ' ' + r5);
    L6:
        setUseCustomClose(r5);
        B();
    }

    @Override // com.inmobi.media.qc
    public void f() {
        Intrinsics.checkNotNullParameter(this, "renderView");
        View r0 = getRootView().findViewById(65532);
        RelativeLayout.LayoutParams r1 = null;
        if (r0 != null) goto L5;
        ViewGroup.LayoutParams r2 = null;
    L7:
        if ((r2 instanceof RelativeLayout.LayoutParams) == false) goto L9;
        RelativeLayout.LayoutParams r3 = (RelativeLayout.LayoutParams) r2;
    L11:
        if (r3 == null) goto L14;
        JSONObject r6 = getCloseAssetArea();
        r3.setMargins(0, r6.optInt("top"), r6.optInt("right"), 0);
        r0.setLayoutParams(r3);
    L14:
        View r4 = getRootView().findViewById(65531);
        if (r4 != null) goto L17;
        ViewGroup.LayoutParams r5 = null;
    L19:
        if ((r5 instanceof RelativeLayout.LayoutParams) == false) goto L21;
        r1 = (RelativeLayout.LayoutParams) r5;
    L21:
        if (r1 == null) goto L25;
        JSONObject r7 = getCloseAssetArea();
        r1.setMargins(0, r7.optInt("top"), r7.optInt("right"), 0);
        r4.setLayoutParams(r1);
        return;
    L25:
        return;
    L17:
        r5 = r4.getLayoutParams();
        goto L19
    L9:
        r3 = null;
        goto L11
    L5:
        r2 = r0.getLayoutParams();
        goto L7
    }

    public final void f(@Nullable String r20) {
        l5 r0 = this.j;
        if (r0 == null) goto L7;
        String r3 = P0;
        Intrinsics.checkNotNullExpressionValue(r3, "TAG");
        r0.a(r3, Intrinsics.o("processExpandRequest ", this));
    L7:
        if (Intrinsics.c("Default", this.p) == false) goto L9;
    L15:
        this.L = true;
        d8 r4 = this.q;
        if (r4 == null) goto L58;
        l5 r1 = r4.c;
        if (r1 == null) goto L23;
        String r5 = r4.d;
        Intrinsics.checkNotNullExpressionValue(r5, "TAG");
        r1.a(r5, "doExpand");
    L23:
        if (r4.e != null) goto L32;
        ViewParent r2 = r4.a.getParent();
        if ((r2 instanceof ViewGroup) == false) goto L27;
        ViewGroup r6 = (ViewGroup) r2;
    L28:
        r4.e = r6;
        if (r6 == null) goto L32;
        r4.f = r6.indexOfChild(r4.a);
        goto L32
    L27:
        r6 = null;
    L32:
        o4 r7 = r4.a.getExpandProperties();
        if (URLUtil.isValidUrl(r20) == true) goto L60;
        ViewGroup r8 = r4.e;
        if (r8 == null) goto L52;
        l5 r9 = r4.c;
        if (r9 == null) goto L51;
        String r10 = r4.d;
        Intrinsics.checkNotNullExpressionValue(r10, "TAG");
        r9.a(r10, "replaceRenderViewWithPlaceholder");
    L51:
        FrameLayout r11 = new FrameLayout(r4.a.getContainerContext());
        ViewGroup.LayoutParams r12 = new ViewGroup.LayoutParams(r4.a.getWidth(), r4.a.getHeight());
        r11.setId(65535);
        r8.addView(r11, r4.f, r12);
        r8.removeView(r4.a);
    L52:
        int r13 = InMobiAdActivity.j.a(r4.a);
    L53:
        r4.a.getListener().i();
        Intent r14 = new Intent(r4.a.getContainerContext(), InMobiAdActivity.class);
        r14.putExtra("com.inmobi.ads.rendering.InMobiAdActivity.EXTRA_AD_ACTIVITY_TYPE", LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY);
        r14.putExtra("com.inmobi.ads.rendering.InMobiAdActivity.EXTRA_AD_CONTAINER_INDEX", r13);
        if (Intrinsics.c(r4.b, "htmlUrl") == false) goto L56;
        int r15 = 202;
    L57:
        r14.putExtra("com.inmobi.ads.rendering.InMobiAdActivity.EXTRA_AD_CONTAINER_TYPE", r15);
        vc.a.a(r4.a.getContainerContext(), r14);
        goto L58
    L56:
        r15 = CrashConfig.DEFAULT_MAX_NO_OF_LINES;
        goto L57
    L60:
        ub r16 = new ub(r4.a.getContainerContext(), 0, null, r4.a.getImpressionId(), false, null, 0, null, null, r4.c, 500);     // Catch: Exception -> L38
        r16.a(r4.a.getListener(), r4.a.getAdConfig());     // Catch: Exception -> L38
        r16.setOriginalRenderView(r4.a);     // Catch: Exception -> L38
        Intrinsics.e(r20);     // Catch: Exception -> L38
        r16.loadUrl(r20);     // Catch: Exception -> L38
        r16.setPlacementId(r4.a.getPlacementId());     // Catch: Exception -> L38
        r16.setAllowAutoRedirection(r4.a.getAllowAutoRedirection());     // Catch: Exception -> L38
        r16.setCreativeId(r4.a.getCreativeId());     // Catch: Exception -> L38
        r13 = InMobiAdActivity.j.a(r16);     // Catch: Exception -> L38
        if (r7 == null) goto L53;
        r16.setUseCustomClose(r4.a.C);     // Catch: Exception -> L38
    L38:
        e = move-exception;
        l5 r17 = r4.c;
        if (r17 == null) goto L43;
        String r18 = r4.d;
        Intrinsics.checkNotNullExpressionValue(r18, "TAG");
        r17.a(r18, "Exception while initializing Expanded browser", e);
    L43:
        w5.a.a(new g2(e));
        r4.a.getListener().a(r4.a, 2176);
    L58:
        requestLayout();
        invalidate();
        setFocusable(true);
        setFocusableInTouchMode(true);
        requestFocus();
        return;
    L9:
        if (Intrinsics.c("Resized", this.p) == true) goto L15;
        l5 r19 = this.j;
        if (r19 == null) goto L62;
        String r21 = P0;
        Intrinsics.checkNotNullExpressionValue(r21, "TAG");
        r19.b(r21, Intrinsics.o("Render view state must be either DEFAULT or RESIZED to admit the expand request. Current state:", this.p));
        return;
    }

    @Override // com.inmobi.media.qc
    public boolean g() {
        return !Intrinsics.c("Hidden", this.p);
    }

    @TargetApi(16)
    public final boolean g(@Nullable String r6) {
        l5 r0 = this.j;
        if (r0 == null) goto L6;
        String r2 = P0;
        Intrinsics.checkNotNullExpressionValue(r2, "TAG");
        r0.a(r2, "supports " + this + ' ' + r6);
    L6:
        boolean r1 = true;
        if (r6 != null) goto L9;
    L37:
        return false;
    L9:
        switch(r6.hashCode()) {
            case -1886160473: goto L36;
            case -1647691422: goto L23;
            case 1137617595: goto L19;
            case 1509574865: goto L16;
            case 1642189884: goto L13;
            case 1772979069: goto L11;
            default: goto L37;
        };
    L11:
        r6.equals("redirectFraudDetection");
        goto L37
    L13:
        if (r6.equals("saveContent") == false) goto L37;
        return true;
    L16:
        if (r6.equals("html5video") == false) goto L37;
    L26:
        if (this.u == true) goto L28;
    L30:
        r1 = false;
    L31:
        l5 r7 = this.j;
        if (r7 == null) goto L43;
        String r3 = P0;
        Intrinsics.checkNotNullExpressionValue(r3, "TAG");
        r7.a(r3, Intrinsics.o("HTML5 video supported:", Boolean.valueOf(r1)));
        return r1;
    L43:
        return r1;
    L28:
        if (this.M == false) goto L30;
    L19:
        if (r6.equals("immersive") == false) goto L37;
        return this.E0;
    L23:
        if (r6.equals("inlineVideo") == true) goto L26;
    L36:
        if (r6.equals("playVideo") == false) goto L37;
        return true;
    }

    @Override // com.inmobi.media.i
    @NotNull
    public AdConfig getAdConfig() {
        AdConfig r0 = this.t;
        if (r0 != null) goto L6;
        Intrinsics.x("mAdConfig");
        return null;
    L6:
        return r0;
    }

    @Nullable
    public final y getAdPodHandler() {
        return this.d0;
    }

    @NotNull
    public final f0 getAdQualityManager() {
        f0 r0 = this.v0;
        if (r0 != null) goto L6;
        Intrinsics.x("adQualityManager");
        return null;
    L6:
        return r0;
    }

    @Override // com.inmobi.media.i
    @Nullable
    public String getAdType() {
        return this.U;
    }

    @Override // com.inmobi.media.qc
    @NotNull
    public Map<Integer, JSONObject> getAllSafeArea() {
        return this.H0;
    }

    public final boolean getAllowAutoRedirection() {
        return this.c0;
    }

    public final int getArea() {
        return getWidth() * getHeight();
    }

    @NotNull
    public JSONObject getCloseAssetArea() {
        return this.M0;
    }

    public final long getConfiguredArea() {
        return this.j0;
    }

    @NotNull
    public Context getContainerContext() {
        Activity r0 = this.m.get();
        if (r0 != null) goto L6;
        Context r1 = getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "context");
        return r1;
    L6:
        return r0;
    }

    @Nullable
    public final String getContentURL() {
        return this.h0;
    }

    @Nullable
    public final c3 getContextualDataHandler() {
        return this.I0;
    }

    @NotNull
    public final String getCreativeID() {
        String r0 = getCreativeId();
        if (r0 != null) goto L6;
        return "";
    L6:
        return r0;
    }

    @Override // com.inmobi.media.i
    @Nullable
    public String getCreativeId() {
        return this.R;
    }

    @NotNull
    public final String getCurrentPosition() {
        JSONObject r0 = this.z;
        if (r0 == null) goto L7;
        String r1 = r0.toString();
        if (r1 == null) goto L7;
        return r1;
    L7:
        return "";
    }

    @NotNull
    public final Object getCurrentPositionMonitor() {
        return this.K;
    }

    @WorkerThread
    public final int getCurrentRenderingPodAdIndex() {
        y r0 = this.d0;
        if (r0 != null) goto L6;
        return 0;
    L6:
        return r0.a(this);
    }

    @Override // com.inmobi.media.i
    @Nullable
    public Object getDataModel() {
        return null;
    }

    @NotNull
    public final String getDefaultPosition() {
        JSONObject r0 = this.y;
        if (r0 == null) goto L7;
        String r1 = r0.toString();
        if (r1 == null) goto L7;
        return r1;
    L7:
        return "";
    }

    @NotNull
    public final Object getDefaultPositionMonitor() {
        return this.f848J;
    }

    @Nullable
    public final a4 getEmbeddedBrowserJSCallbacks() {
        return this.s0;
    }

    @Nullable
    public final o4 getExpandProperties() {
        return this.w;
    }

    @Nullable
    public Map<View, FriendlyObstructionPurpose> getFriendlyViews() {
        return this.V;
    }

    @Nullable
    public final Activity getFullScreenActivity() {
        return this.m.get();
    }

    @Override // com.inmobi.media.i
    @NotNull
    public com.inmobi.media.i.a getFullScreenEventsListener() {
        return this.J0;
    }

    @Override // com.inmobi.media.i
    @Nullable
    public String getImpressionId() {
        return this.d;
    }

    public final byte getImpressionType() {
        return this.k;
    }

    @NotNull
    public final String getLandingScheme() {
        return this.f;
    }

    @NotNull
    public final wb getListener() {
        wb r0 = this.o;
        if (r0 != null) goto L10;
        l5 r1 = this.j;
        if (r1 == null) goto L8;
        String r2 = P0;
        Intrinsics.checkNotNullExpressionValue(r2, "TAG");
        r1.a(r2, Intrinsics.o("listener getter ", this));
    L8:
        wb r3 = O0;
        this.o = r3;
        return r3;
    L10:
        return r0;
    }

    @Override // com.inmobi.media.i
    @NotNull
    public String getMarkupType() {
        return this.A0;
    }

    @NotNull
    public final String getMarkupTypeAdUnit() {
        return this.A0;
    }

    @Nullable
    public final f8 getMediaProcessor() {
        return this.s;
    }

    public final int getMinimumPixelsPainted() {
        return this.k0;
    }

    @NotNull
    public final String getMraidJsString() {
        l5 r0 = this.j;
        if (r0 == null) goto L6;
        String r2 = P0;
        Intrinsics.checkNotNullExpressionValue(r2, "TAG");
        r0.a(r2, Intrinsics.o("mraidJsString getter ", this));
    L6:
        Context r3 = getContext();
        Intrinsics.checkNotNullExpressionValue(r3, "context");
        String r1 = new gb(r3, "mraid_js_store").a("mraid_js_string");
        if (r1 != null) goto L13;
        StringBuilder r4 = new StringBuilder(33078);
        r4.append("var imIsObjValid=function(a){return\"undefined\"!=typeof a&&null!=a?!0:!1},EventListeners=function(a){this.event=a;this.count=0;var b=[];this.add=function(a){b.push(a);++this.count};this.remove=function(a){var f=!1,d=this;b=b.filter(function(b){if(b=b===a)--d.count,f=!0;return!b});return f};this.removeAll=function(){b=[];this.count=0};this.broadcast=function(a){b.forEach(function(f){try{f.apply({},a)}catch(b){}})};this.toString=function(){var c=[a,\":\"];b.forEach(function(a){c.push(\"|\",String(a),\"|\")});\nreturn c.join(\"\")}},InmobiObj=function(){this.listeners=[];this.addEventListener=function(a,b){try{if(imIsObjValid(b)&&imIsObjValid(a)){var c=this.listeners;c[a]||(c[a]=new EventListeners);c[a].add(b);\"micIntensityChange\"==a&&window.imraidview.startListeningMicIntensity();\"deviceMuted\"==a&&window.imraidview.startListeningDeviceMuteEvents();\"deviceVolumeChange\"==a&&window.imraidview.startListeningDeviceVolumeChange();\"volumeChange\"==a&&window.imraidview.startListeningVolumeChange();\"headphones\"==a&&\nwindow.imraidview.startListeningHeadphonePluggedEvents();\"backButtonPressed\"==a&&window.imraidview.startListeningForBackButtonPressedEvent();\"downloadStatusChanged\"==a&&window.imraidview.registerDownloaderCallbacks()}}catch(f){this.log(f)}};this.removeEventListener=function(a,b){if(imIsObjValid(a)){var c=this.listeners;imIsObjValid(c[a])&&(imIsObjValid(b)?c[a].remove(b):c[a].removeAll());\"micIntensityChange\"==a&&0==c[a].count&&window.imraidview.stopListeningMicIntensity();\"deviceMuted\"==a&&0==c[a].count&&\nwindow.imraidview.stopListeningDeviceMuteEvents();\"deviceVolumeChange\"==a&&0==c[a].count&&window.imraidview.stopListeningDeviceVolumeChange();\"volumeChange\"==a&&0==c[a].count&&window.imraidview.stopListeningVolumeChange();\"headphones\"==a&&0==c[a].count&&window.imraidview.stopListeningHeadphonePluggedEvents();\"backButtonPressed\"==a&&0==c[a].count&&window.imraidview.stopListeningForBackButtonPressedEvent();\"downloadStatusChanged\"==a&&0==c[a].count&&window.imraidview.unregisterDownloaderCallbacks()}};\nthis.broadcastEvent=function(a){if(imIsObjValid(a)){for(var b=Array(arguments.length),c=0;c<arguments.length;c++)b[c]=arguments[c];c=b.shift();try{this.listeners[c]&&this.listeners[c].broadcast(b)}catch(f){}}};this.sendSaveContentResult=function(a){if(imIsObjValid(a)){for(var b=Array(arguments.length),c=0;c<arguments.length;c++)if(2==c){var f=arguments[c],f=JSON.parse(f);b[c]=f}else b[c]=arguments[c];f=b[1];\"success\"!=f&&(c=b[0].substring(b[0].indexOf(\"_\")+1),imraid.saveContentIDMap[c]&&delete imraid.saveContentIDMap[c]);\nwindow.imraid.broadcastEvent(b[0],b[1],b[2])}}},__im__iosNativeMessageHandler=void 0;window.webkit&&(window.webkit.messageHandlers&&window.webkit.messageHandlers.nativeMessageHandler)&&(__im__iosNativeMessageHandler=window.webkit.messageHandlers.nativeMessageHandler);\nvar __im__iosNativeCall={nativeCallInFlight:!1,nativeCallQueue:[],executeNativeCall:function(a){this.nativeCallInFlight?this.nativeCallQueue.push(a):(this.nativeCallInFlight=!0,imIsObjValid(__im__iosNativeMessageHandler)?__im__iosNativeMessageHandler.postMessage(a):window.location=a)},nativeCallComplete:function(a){0==this.nativeCallQueue.length?this.nativeCallInFlight=!1:(a=this.nativeCallQueue.shift(),imIsObjValid(__im__iosNativeMessageHandler)?__im__iosNativeMessageHandler.postMessage(a):window.location=\na)}},IOSNativeCall=function(){this.urlScheme=\"\";this.executeNativeCall=function(a){if(imIsObjValid(__im__iosNativeMessageHandler)){f={};f.command=a;f.scheme=this.urlScheme;for(var b={},c=1;c<arguments.length;c+=2)d=arguments[c+1],null!=d&&(b[arguments[c]]=\"\"+d);f.params=b}else for(var f=this.urlScheme+\"://\"+a,d,b=!0,c=1;c<arguments.length;c+=2)d=arguments[c+1],null!=d&&(b?(f+=\"?\",b=!1):f+=\"&\",f+=arguments[c]+\"=\"+escape(d));__im__iosNativeCall.executeNativeCall(f);return\"OK\"};this.nativeCallComplete=\nfunction(a){__im__iosNativeCall.nativeCallComplete(a);return\"OK\"};this.updateKV=function(a,b){this[a]=b;var c=this.broadcastMap[a];c&&this.broadcastEvent(c,b)}};\n(function(){var a=window.mraidview={};a.orientationProperties={allowOrientationChange:!0,forceOrientation:\"none\",direction:\"right\"};var b=[],c=!1;a.detectAndBlockFraud=function(c){a.isPossibleFraud()&&a.fireRedirectFraudBeacon(c);return!1};a.popupBlocked=function(c){a.firePopupBlockedBeacon(c)};a.zeroPad=function(a){var c=\"\";10>a&&(c+=\"0\");return c+a};a.supports=function(a){console.log(\"bridge: supports (MRAID)\");if(\"string\"!=typeof a)window.mraid.broadcastEvent(\"error\",\"Supports method expects string parameter\",\n\"supports\");else return\"false\"!=sdkController.supports(\"window.mraidview\",a)};a.useCustomClose=function(a){try{sdkController.useCustomClose(\"window.mraidview\",a)}catch(c){imraidview.showAlert(\"use CustomClose: \"+c)}};a.close=function(){try{sdkController.close(\"window.mraidview\")}catch(a){imraidview.showAlert(\"close: \"+a)}};a.stackCommands=function(a,d){c?b.push(a):(eval(a),d&&(c=!0))};a.expand=function(a){try{\"undefined\"==typeof a&&(a=null),sdkController.expand(\"window.mraidview\",a)}catch(c){imraidview.showAlert(\"executeNativeExpand: \"+\nc+\", URL = \"+a)}};a.setExpandProperties=function(c){try{c?this.props=c:c=null;if(\"undefined\"!=typeof c.lockOrientation&&null!=c.lockOrientation&&\"undefined\"!=typeof c.orientation&&null!=c.orientation){var b={};b.allowOrientationChange=!c.lockOrientation;b.forceOrientation=c.orientation;a.setOrientationProperties(b)}sdkController.setExpandProperties(\"window.mraidview\",a.stringify(c))}catch(e){imraidview.showAlert(\"executeNativesetExpandProperties: \"+e+\", props = \"+c)}};a.getExpandProperties=function(){try{return eval(\"(\"+\nsdkController.getExpandProperties(\"window.mraidview\")+\")\")}catch(a){imraidview.showAlert(\"getExpandProperties: \"+a)}};a.setOrientationProperties=function(c){try{c?(\"undefined\"!=typeof c.allowOrientationChange&&(a.orientationProperties.allowOrientationChange=c.allowOrientationChange),\"undefined\"!=typeof c.forceOrientation&&(a.orientationProperties.forceOrientation=c.forceOrientation)):c=null,sdkController.setOrientationProperties(\"window.mraidview\",a.stringify(a.orientationProperties))}catch(b){imraidview.showAlert(\"setOrientationProperties: \"+\nb+\", props = \"+c)}};a.getOrientationProperties=function(){return{forceOrientation:a.orientationProperties.forceOrientation,allowOrientationChange:a.orientationProperties.allowOrientationChange}};a.resizeProps=null;a.setResizeProperties=function(c){var b,e;try{b=parseInt(c.width);e=parseInt(c.height);if(isNaN(b)||isNaN(e)||1>b||1>e)throw\"Invalid\";c.width=b;c.height=e;a.resizeProps=c;sdkController.setResizeProperties(\"window.mraidview\",a.stringify(c))}catch(g){window.mraid.broadcastEvent(\"error\",\"Invalid properties.\",\n\"setResizeProperties\")}};a.getResizeProperties=function(){try{return eval(\"(\"+sdkController.getResizeProperties(\"window.mraidview\")+\")\")}catch(a){imraidview.showAlert(\"getResizeProperties: \"+a)}};a.open=function(a){\"undefined\"==typeof a&&(a=null);try{sdkController.open(\"window.mraidview\",a)}catch(c){imraidview.showAlert(\"open: \"+c)}};a.getScreenSize=function(){try{return eval(\"(\"+sdkController.getScreenSize(\"window.mraidview\")+\")\")}catch(a){imraidview.showAlert(\"getScreenSize: \"+a)}};a.getMaxSize=\nfunction(){try{return eval(\"(\"+sdkController.getMaxSize(\"window.mraidview\")+\")\")}catch(a){imraidview.showAlert(\"getMaxSize: \"+a)}};a.getCurrentPosition=function(){try{return eval(\"(\"+sdkController.getCurrentPosition(\"window.mraidview\")+\")\")}catch(a){imraidview.showAlert(\"getCurrentPosition: \"+a)}};a.getDefaultPosition=function(){try{return eval(\"(\"+sdkController.getDefaultPosition(\"window.mraidview\")+\")\")}catch(a){imraidview.showAlert(\"getDefaultPosition: \"+a)}};a.getState=function(){try{return String(sdkController.getState(\"window.mraidview\"))}catch(a){imraidview.showAlert(\"getState: \"+\na)}};a.isViewable=function(){if(imraidview.fallbackViewabilityEnabled())return imraidview.checkFallbackViewable();try{return sdkController.isViewable(\"window.mraidview\")}catch(a){imraidview.showAlert(\"isViewable: \"+a)}};a.getPlacementType=function(){return sdkController.getPlacementType(\"window.mraidview\")};a.close=function(){try{sdkController.close(\"window.mraidview\")}catch(a){imraidview.showAlert(\"close: \"+a)}};\"function\"!=typeof String.prototype.startsWith&&(String.prototype.startsWith=function(a){return 0==\nthis.indexOf(a)});a.playVideo=function(a){var c=\"\";null!=a&&(c=a);try{sdkController.playVideo(\"window.mraidview\",c)}catch(b){imraidview.showAlert(\"playVideo: \"+b)}};a.stringify=function(c){if(\"undefined\"===typeof JSON){var b=\"\",e;if(\"undefined\"==typeof c.length)return a.stringifyArg(c);for(e=0;e<c.length;e++)0<e&&(b+=\",\"),b+=a.stringifyArg(c[e]);return b+\"]\"}return JSON.stringify(c)};a.stringifyArg=function(a){var c,b,g;b=typeof a;c=\"\";if(\"number\"===b||\"boolean\"===b)c+=args;else if(a instanceof Array)c=\nc+\"[\"+a+\"]\";else if(a instanceof Object){b=!0;c+=\"{\";for(g in a)null!==a[g]&&(b||(c+=\",\"),c=c+'\"'+g+'\":',b=typeof a[g],c=\"number\"===b||\"boolean\"===b?c+a[g]:\"function\"===typeof a[g]?c+'\"\"':a[g]instanceof Object?c+this.stringify(args[i][g]):c+'\"'+a[g]+'\"',b=!1);c+=\"}\"}else a=a.replace(/\\\\/g,\"\\\\\\\\\"),a=a.replace(/\"/g,'\\\\\"'),c=c+'\"'+a+'\"';imraidview.showAlert(\"json:\"+c);return c};getPID=function(a){var c=\"\";null!=a&&(\"undefined\"!=typeof a.id&&null!=a.id)&&(c=a.id);return c};a.resize=function(){if(null==\na.resizeProps)window.mraid.broadcastEvent(\"error\",\"Valid resize dimensions must be provided before calling resize\",\"resize\");else try{sdkController.resize(\"window.mraidview\")}catch(c){imraidview.showAlert(\"resize called in bridge\")}};a.storePicture=function(c){console.log(\"bridge: storePicture\");if(\"string\"!=typeof c)window.mraid.broadcastEvent(\"error\",\"storePicture method expects url as string parameter\",\"storePicture\");else{if(a.supports(\"storePicture\"))return!window.confirm(\"Do you want to download the file?\")?\n(window.mraid.broadcastEvent(\"error\",\"Store picture on \"+c+\" was cancelled by user.\",\"storePicture\"),!1):sdkController.storePicture(\"window.mraidview\",c);window.mraid.broadcastEvent(\"error\",\"Store picture on \"+c+\" was cancelled because it is unsupported in this device/app.\",\"storePicture\")}};a.fireMediaTrackingEvent=function(a,c){};a.fireMediaErrorEvent=function(a,c){};a.fireMediaTimeUpdateEvent=function(a,c,b){};a.fireMediaCloseEvent=function(a,c,b){};a.fireMediaVolumeChangeEvent=function(a,c,b){};\na.broadcastEvent=function(){window.mraid.broadcastEvent.apply(window.mraid,arguments)}})();\n(function(){var a=window.mraid=new InmobiObj,b=window.mraidview,c=!1;b.isAdShownToUser=!1;b.onUserInteraction=function(){imraidview.onUserInteraction();c=!0};b.isPossibleFraud=function(){return a.supports(\"redirectFraudDetection\")&&(!b.isAdShownToUser||!c)};b.fireRedirectFraudBeacon=function(a){if(\"undefined\"!=typeof inmobi&&inmobi.recordEvent){var c={};c.trigger=a;c.isAdShown=b.isAdShownToUser.toString();inmobi.recordEvent(135,c)}};b.firePopupBlockedBeacon=function(a){if(\"undefined\"!=typeof inmobi&&\ninmobi.recordEvent){var c={};c.trigger=a;inmobi.recordEvent(136,c)}};window.onbeforeunload=function(){b.detectAndBlockFraud(\"redirect\")};a.addEventListener(\"viewableChange\",function(a){a&&!b.isAdShownToUser&&(b.isAdShownToUser=!0)});a.useCustomClose=b.useCustomClose;a.close=b.close;a.getExpandProperties=b.getExpandProperties;a.setExpandProperties=function(c){\"undefined\"!=typeof c&&(\"useCustomClose\"in c&&\"undefined\"!=typeof a.getState()&&\"expanded\"!=a.getState())&&a.useCustomClose(c.useCustomClose);\nb.setExpandProperties(c)};a.getResizeProperties=b.getResizeProperties;a.setResizeProperties=b.setResizeProperties;a.getOrientationProperties=b.getOrientationProperties;a.setOrientationProperties=b.setOrientationProperties;a.expand=b.expand;a.getMaxSize=b.getMaxSize;a.getState=b.getState;a.isViewable=b.isViewable;a.createCalendarEvent=function(a){window.mraid.broadcastEvent(\"error\",\"Method not supported\",\"createCalendarEvent\")};a.open=function(c){b.detectAndBlockFraud(\"mraid.open\")||(\"string\"!=typeof c?\na.broadcastEvent(\"error\",\"URL is required.\",\"open\"):b.open(c))};a.resize=b.resize;a.getVersion=function(){return\"2.0\"};a.getPlacementType=b.getPlacementType;a.playVideo=function(a){b.playVideo(a)};a.getScreenSize=b.getScreenSize;a.getCurrentPosition=b.getCurrentPosition;a.getDefaultPosition=b.getDefaultPosition;a.supports=function(a){return b.supports(a)};a.storePicture=function(c){\"string\"!=typeof c?a.broadcastEvent(\"error\",\"Request must specify a valid URL\",\"storePicture\"):b.storePicture(c)}})();\n(function(){var a=window.imraidview={},b=!1;a.setOrientationProperties=function(c){try{c?(\"undefined\"!=typeof c.allowOrientationChange&&(mraidview.orientationProperties.allowOrientationChange=c.allowOrientationChange),\"undefined\"!=typeof c.forceOrientation&&(mraidview.orientationProperties.forceOrientation=c.forceOrientation),\"undefined\"!=typeof c.direction&&(mraidview.orientationProperties.direction=c.direction)):c=null,sdkController.setOrientationProperties(\"window.imraidview\",mraidview.stringify(mraidview.orientationProperties))}catch(b){a.showAlert(\"setOrientationProperties: \"+\nb+\", props = \"+c)}};a.getOrientationProperties=function(){return mraidview.orientationProperties};a.firePostStatusEvent=function(a){window.imraid.broadcastEvent(\"postStatus\",a)};a.fireMediaTrackingEvent=function(a,b){var d={};d.name=a;var e=\"inmobi_media_\"+a;\"undefined\"!=typeof b&&(null!=b&&\"\"!=b)&&(e=e+\"_\"+b);window.imraid.broadcastEvent(e,d)};a.fireMediaErrorEvent=function(a,b){var d={name:\"error\"};d.code=b;var e=\"inmobi_media_\"+d.name;\"undefined\"!=typeof a&&(null!=a&&\"\"!=a)&&(e=e+\"_\"+a);window.imraid.broadcastEvent(e,\nd)};a.fireMediaTimeUpdateEvent=function(a,b,d){var e={name:\"timeupdate\",target:{}};e.target.currentTime=b;e.target.duration=d;b=\"inmobi_media_\"+e.name;\"undefined\"!=typeof a&&(null!=a&&\"\"!=a)&&(b=b+\"_\"+a);window.imraid.broadcastEvent(b,e)};a.saveContent=function(a,b,d){window.imraid.addEventListener(\"saveContent_\"+a,d);sdkController.saveContent(\"window.imraidview\",a,b)};a.cancelSaveContent=function(a){sdkController.cancelSaveContent(\"window.imraidview\",a)};a.disableCloseRegion=function(a){sdkController.disableCloseRegion(\"window.imraidview\",\na)};a.fireGalleryImageSelectedEvent=function(a,b,d){var e=new Image;e.src=\"data:image/jpeg;base64,\"+a;e.width=b;e.height=d;window.imraid.broadcastEvent(\"galleryImageSelected\",e)};a.fireCameraPictureCatpturedEvent=function(a,b,d){var e=new Image;e.src=\"data:image/jpeg;base64,\"+a;e.width=b;e.height=d;window.imraid.broadcastEvent(\"cameraPictureCaptured\",e)};a.fireMediaCloseEvent=function(a,b,d){var e={name:\"close\"};e.viaUserInteraction=b;e.target={};e.target.currentTime=d;b=\"inmobi_media_\"+e.name;\"undefined\"!=\ntypeof a&&(null!=a&&\"\"!=a)&&(b=b+\"_\"+a);window.imraid.broadcastEvent(b,e)};a.fireMediaVolumeChangeEvent=function(a,b,d){var e={name:\"volumechange\",target:{}};e.target.volume=b;e.target.muted=d;b=\"inmobi_media_\"+e.name;\"undefined\"!=typeof a&&(null!=a&&\"\"!=a)&&(b=b+\"_\"+a);window.imraid.broadcastEvent(b,e)};a.fireDeviceMuteChangeEvent=function(a){window.imraid.broadcastEvent(\"deviceMuted\",a)};a.fireDeviceVolumeChangeEvent=function(a){window.imraid.broadcastEvent(\"deviceVolumeChange\",a)};a.fireHeadphonePluggedEvent=\nfunction(a){window.imraid.broadcastEvent(\"headphones\",a)};a.showAlert=function(a){sdkController.showAlert(\"window.imraidview\",a)};a.openExternal=function(c,b){try{600<=getSdkVersionInt()?sdkController.openExternal(\"window.imraidview\",c,b):sdkController.openExternal(\"window.imraidview\",c)}catch(d){a.showAlert(\"openExternal: \"+d)}};a.log=function(c){try{sdkController.log(\"window.imraidview\",c)}catch(b){a.showAlert(\"log: \"+b)}};a.getPlatform=function(){return\"android\"};a.asyncPing=function(c){try{sdkController.asyncPing(\"window.imraidview\",\nc)}catch(b){a.showAlert(\"asyncPing: \"+b)}};a.startListeningDeviceMuteEvents=function(){sdkController.registerDeviceMuteEventListener(\"window.imraidview\")};a.stopListeningDeviceMuteEvents=function(){sdkController.unregisterDeviceMuteEventListener(\"window.imraidview\")};a.startListeningDeviceVolumeChange=function(){sdkController.registerDeviceVolumeChangeEventListener(\"window.imraidview\")};a.stopListeningDeviceVolumeChange=function(){sdkController.unregisterDeviceVolumeChangeEventListener(\"window.imraidview\")};\na.startListeningHeadphonePluggedEvents=function(){sdkController.registerHeadphonePluggedEventListener(\"window.imraidview\")};a.stopListeningHeadphonePluggedEvents=function(){sdkController.unregisterHead");
        r4.append("phonePluggedEventListener(\"window.imraidview\")};getSdkVersionInt=function(){for(var c=a.getSdkVersion().split(\".\"),b=c.length,d=\"\",e=0;e<b;e++)d+=c[e];return parseInt(d)};a.getSdkVersion=function(){return window._im_imaiview.getSdkVersion()};a.supports=function(a){console.log(\"bridge: supports (IMRAID)\");\nif(\"string\"!=typeof a)window.imraid.broadcastEvent(\"error\",\"Supports method expects string parameter\",\"supports\");else return\"false\"!=sdkController.supports(\"window.imraidview\",a)};a.postToSocial=function(c,b,d,e){window.imraid.broadcastEvent(\"error\",\"Method not supported\",\"postToSocial\");a.log(\"Method postToSocial not supported\")};a.incentCompleted=function(a){if(\"object\"!=typeof a||null==a)sdkController.incentCompleted(\"window.imraidview\",null);else try{sdkController.incentCompleted(\"window.imraidview\",\nJSON.stringify(a))}catch(b){sdkController.incentCompleted(\"window.imraidview\",null)}};a.getOrientation=function(){try{return String(sdkController.getOrientation(\"window.imraidview\"))}catch(c){a.showAlert(\"getOrientation: \"+c)}};a.acceptAction=function(c){try{sdkController.acceptAction(\"window.imraidview\",mraidview.stringify(c))}catch(b){a.showAlert(\"acceptAction: \"+b+\", params = \"+c)}};a.rejectAction=function(c){try{sdkController.rejectAction(\"window.imraidview\",mraidview.stringify(c))}catch(b){a.showAlert(\"rejectAction: \"+\nb+\", params = \"+c)}};a.updateToPassbook=function(c){window.imraid.broadcastEvent(\"error\",\"Method not supported\",\"updateToPassbook\");a.log(\"Method not supported\")};a.isDeviceMuted=function(){return\"false\"!=sdkController.isDeviceMuted(\"window.imraidview\")};a.getDeviceVolume=function(){return 603>=getSdkVersionInt()?-1:sdkController.getDeviceVolume(\"window.imraidview\")};a.isHeadPhonesPlugged=function(){return\"false\"!=sdkController.isHeadphonePlugged(\"window.imraidview\")};a.sendSaveContentResult=function(){window.imraid.sendSaveContentResult.apply(window.imraid,\narguments)};a.broadcastEvent=function(){window.imraid.broadcastEvent.apply(window.imraid,arguments)};a.disableBackButton=function(a){void 0==a||\"boolean\"!=typeof a?console.log(\"disableBackButton called with invalid params\"):sdkController.disableBackButton(\"window.imraidview\",a)};a.isBackButtonDisabled=function(){return sdkController.isBackButtonDisabled(\"window.imraidview\")};a.startListeningForBackButtonPressedEvent=function(){sdkController.registerBackButtonPressedEventListener(\"window.imraidview\")};\na.stopListeningForBackButtonPressedEvent=function(){sdkController.unregisterBackButtonPressedEventListener(\"window.imraidview\")};a.hideStatusBar=function(){};a.setOpaqueBackground=function(){};a.startDownloader=function(a,b,d){682<=getSdkVersionInt()&&sdkController.startDownloader(\"window.imraidview\",a,b,d)};a.registerDownloaderCallbacks=function(){682<=getSdkVersionInt()&&sdkController.registerDownloaderCallbacks(\"window.imraidview\")};a.unregisterDownloaderCallbacks=function(){682<=getSdkVersionInt()&&\nsdkController.unregisterDownloaderCallbacks(\"window.imraidview\")};a.getDownloadProgress=function(){return 682<=getSdkVersionInt()?sdkController.getDownloadProgress(\"window.imraidview\"):-1};a.getDownloadStatus=function(){return 682<=getSdkVersionInt()?sdkController.getDownloadStatus(\"window.imraidview\"):-1};a.fireEvent=function(a){700<=getSdkVersionInt()&&(\"fireSkip\"===a?sdkController.fireSkip(\"window.imraidview\"):\"fireComplete\"===a?sdkController.fireComplete(\"window.imraidview\"):\"showEndCard\"===a&&\nsdkController.showEndCard(\"window.imraidview\"))};a.saveBlob=function(a){700<=getSdkVersionInt()&&sdkController.saveBlob(\"window.imraidview\",a)};a.getBlob=function(a,b){700<=getSdkVersionInt()&&sdkController.getBlob(a,b)};a.setCloseEndCardTracker=function(a){700<=getSdkVersionInt()&&sdkController.setCloseEndCardTracker(\"window.imraidview\",a)};a.getRenderableAdIndexes=function(){try{if(917<=getSdkVersionInt())return sdkController.getRenderableAdIndexes(\"window.imraidview\")}catch(a){}return\"[]\"};a.getCurrentRenderingIndex=\nfunction(){try{if(917<=getSdkVersionInt())return sdkController.getCurrentRenderingIndex(\"window.imraidview\")}catch(a){}return-1};a.showAd=function(a){try{917<=getSdkVersionInt()&&sdkController.showAd(\"window.imraidview\",a)}catch(b){}};a.timeSinceShow=function(){try{if(917<=getSdkVersionInt())return sdkController.timeSinceShow(\"window.imraidview\")}catch(a){}return-1};a.getShowTimeStamp=function(){try{if(917<=getSdkVersionInt())return sdkController.getShowTimeStamp(\"window.imraidview\")}catch(a){}return-1};\na.closeAll=function(){try{917<=getSdkVersionInt()&&sdkController.closeAll(\"window.imraidview\")}catch(a){}};a.loadAd=function(a){try{917<=getSdkVersionInt()&&sdkController.loadAd(\"window.imraidview\",a)}catch(b){}};a.setAdContext=function(a){try{917<=getSdkVersionInt()&&sdkController.setAdContext(\"window.imraidview\",a)}catch(b){}};a.getAdContext=function(){try{if(917<=getSdkVersionInt())return sdkController.getAdContext(\"window.imraidview\")}catch(a){}return\"\"};a.openWithoutTracker=function(a){try{\"undefined\"==\ntypeof a&&(a=null),sdkController.openWithoutTracker(\"window.imraidview\",a)}catch(b){}};a.impressionRendered=function(){window.imraid.broadcastEvent(\"impressionRendered\")};a.customExpand=function(c,b,d,e,g){try{void 0==d||\"number\"!=typeof d?console.log(\"screenPercentage called with invalid params\"):void 0==b||\"number\"!=typeof b?console.log(\"inputType called with invalid params\"):void 0==e||\"boolean\"!=typeof e?console.log(\"topNavBarVisible called with invalid params\"):void 0==g||\"boolean\"!=typeof g?\nconsole.log(\"bottomNavBarVisible called with invalid params\"):sdkController.customExpand(\"window.imraidview\",c,b,d,e,g)}catch(h){a.showAlert(\"executeNativeCustomExpand: \"+h+\", input = \"+c+\", inputType = \"+b+\", screenPercentage = \"+d+\", bottomNavBarVisible = \"+g+\", topNavBarVisible = \"+e)}};a.closeCustomExpand=function(){try{sdkController.closeCustomExpand(\"window.imraidview\")}catch(a){}};a.onGestureDetected=function(a,b){window.imraid.broadcastEvent(\"onGestureDetected\",a,b)};a.onUserLandingCompleted=\nfunction(){window.imraid.broadcastEvent(\"onUserLandingCompleted\")};a.onUserInteraction=function(){window.imraid.broadcastEvent(\"onUserInteraction\")};a.impressionFired=function(){try{sdkController.impressionFired(\"window.imraidview\")}catch(a){}};a.getMaxDeviceVolume=function(){try{return sdkController.getMaxDeviceVolume(\"window.imraidview\")}catch(a){return 15}};a.zoom=function(a){try{sdkController.zoom(\"window.imraidview\",a)}catch(b){}};a.onAudioStateChanged=function(a){try{sdkController.onAudioStateChanged(\"window.imraidview\",\na)}catch(b){}};a.submitAdReport=function(a){try{sdkController.submitAdReport(\"window.imraidview\",void 0!=a.adQualityUrl?a.adQualityUrl:null,void 0!=a.enableUserAdReportScreenshot?a.enableUserAdReportScreenshot:null,void 0!=a.templateInfo?a.templateInfo:null)}catch(b){}};a.logTelemetryEvent=function(a){try{var b=void 0!=a.eventType?a.eventType:null,d=void 0!=a.payload?a.payload:null;a=null;null!=d&&(a=mraidview.stringify(d));sdkController.logTelemetryEvent(\"window.imraidview\",b,a)}catch(e){}};a.onUserAudioMuteInteraction=\nfunction(a){try{sdkController.onUserAudioMuteInteraction(\"window.imraidview\",a)}catch(b){}};a.enableFallbackViewabilityFunctionality=function(){b=!0;a.checkFallbackViewable()&&window.mraid.broadcastEvent(\"viewableChange\",!0);mraid.addEventListener(\"sizeChange\",function(){window.mraid.broadcastEvent(\"viewableChange\",a.checkFallbackViewable())})};a.checkFallbackViewable=function(){try{var b=mraidview.getCurrentPosition(),f=b.height;return 40<=b.width&&40<=f?!0:!1}catch(d){a.showAlert(\"checkFallbackViewable: \"+\nd)}};a.fallbackViewabilityEnabled=function(){return b};a.getSafeArea=function(){try{return JSON.parse(sdkController.getSafeArea(\"window.imraidview\"))}catch(a){return null}}})();\n(function(){var a=window.imraid=new InmobiObj,b=window.imraidview;a.getOrientation=b.getOrientation;a.setOrientationProperties=b.setOrientationProperties;a.getOrientationProperties=b.getOrientationProperties;a.saveContentIDMap={};a.saveContent=function(c,f,d){var e=arguments.length,g,h=null;if(3>e){if(\"function\"===typeof arguments[e-1])g=arguments[e-1];else return;h={reason:1}}else a.saveContentIDMap[c]&&(g=arguments[2],h={reason:11,url:arguments[1]});\"function\"!==!g&&(h?(window.imraid.addEventListener(\"saveContent_failed_\"+\nc,g),window.imraid.sendSaveContentResult(\"saveContent_failed_\"+c,\"failed\",JSON.stringify(h))):(a.removeEventListener(\"saveContent_\"+c),a.saveContentIDMap[c]=!0,b.saveContent(c,f,d)))};a.cancelSaveContent=function(a){b.cancelSaveContent(a)};a.asyncPing=function(c){\"string\"!=typeof c?a.broadcastEvent(\"error\",\"URL is required.\",\"asyncPing\"):b.asyncPing(c)};a.disableCloseRegion=b.disableCloseRegion;a.getSdkVersion=b.getSdkVersion;a.log=function(c){\"undefined\"==typeof c?a.broadcastEvent(\"error\",\"message is required.\",\n\"log\"):\"string\"==typeof c?b.log(c):b.log(JSON.stringify(c))};a.getInMobiAIVersion=function(){return\"2.0\"};a.getVendorName=function(){return\"inmobi\"};a.openExternal=function(a,f){console.log(\"openExternal is deprecated, will be removed in future version\");mraidview.detectAndBlockFraud(\"imraid.openExternal\")||b.openExternal(a,f)};a.updateToPassbook=function(c){mraidview.detectAndBlockFraud(\"imraid.updateToPassbook\")||(\"string\"!=typeof c?a.broadcastEvent(\"error\",\"Request must specify a valid URL\",\"updateToPassbook\"):\nb.updateToPassbook(c))};a.postToSocial=function(a,f,d,e){mraidview.detectAndBlockFraud(\"imraid.postToSocial\")||b.postToSocial(a,f,d,e)};a.getPlatform=b.getPlatform;a.incentCompleted=b.incentCompleted;a.loadSKStore=b.loadSKStore;a.showSKStore=function(a){mraidview.detectAndBlockFraud(\"imraid.showSKStore\")||b.showSKStore(a)};a.skoverlay=b.skoverlay;a.skoverlayWithSkan=b.skoverlayWithSkan;a.zoom=b.zoom;a.dismissSKOverlay=b.dismissSKOverlay;a.supports=function(a){return b.supports(a)};a.isDeviceMuted=\nfunction(){return!imIsObjValid(a.listeners.deviceMuted)?-1:b.isDeviceMuted()};a.isHeadPhonesPlugged=function(){return!imIsObjValid(a.listeners.headphones)?!1:b.isHeadPhonesPlugged()};a.getDeviceVolume=function(){return b.getDeviceVolume()};a.setDeviceVolume=function(a){b.setDeviceVolume(a)};a.hideStatusBar=function(){b.hideStatusBar()};a.setOpaqueBackground=function(){b.setOpaqueBackground()};a.getRenderableAdIndexes=b.getRenderableAdIndexes;a.getCurrentRenderingIndex=b.getCurrentRenderingIndex;a.showAd=\nb.showAd;a.timeSinceShow=b.timeSinceShow;a.closeAll=b.closeAll;a.loadAd=b.loadAd;a.setAdContext=b.setAdContext;a.getAdContext=b.getAdContext;a.getShowTimeStamp=b.getShowTimeStamp;a.disableBackButton=b.disableBackButton;a.isBackButtonDisabled=b.isBackButtonDisabled;a.startDownloader=b.startDownloader;a.getDownloadProgress=b.getDownloadProgress;a.getDownloadStatus=b.getDownloadStatus;a.fireEvent=b.fireEvent;a.saveBlob=b.saveBlob;a.getBlob=b.getBlob;a.setCloseEndCardTracker=b.setCloseEndCardTracker;\na.openWithoutTracker=b.openWithoutTracker;a.impressionRendered=b.impressionRendered;a.onGestureDetected=b.onGestureDetected;a.onUserLandingCompleted=b.onUserLandingCompleted;a.customExpand=b.customExpand;a.closeCustomExpand=b.closeCustomExpand;a.impressionFired=b.impressionFired;a.getImraidVersion=b.getImraidVersion;a.getMaxDeviceVolume=b.getMaxDeviceVolume;a.onAudioStateChanged=b.onAudioStateChanged;a.onUserAudioMuteInteraction=b.onUserAudioMuteInteraction;a.submitAdReport=b.submitAdReport;a.enableFallbackViewabilityFunctionality=\nb.enableFallbackViewabilityFunctionality;a.logTelemetryEvent=b.logTelemetryEvent;a.getSafeArea=b.getSafeArea})();\n(function(){var a=window._im_imaiview={ios:{}};window.imaiview=a;a.broadcastEvent=function(){for(var a=Array(arguments.length),c=0;c<arguments.length;c++)a[c]=arguments[c];c=a.shift();try{window.mraid.broadcastEvent(c,a)}catch(f){}};a.getPlatform=function(){return\"android\"};a.getPlatformVersion=function(){return sdkController.getPlatformVersion(\"window.imaiview\")};a.log=function(a){sdkController.log(\"window.imaiview\",a)};a.openEmbedded=function(a){sdkController.openEmbedded(\"window.imaiview\",a)};\na.openExternal=function(a,c){600<=getSdkVersionInt()?sdkController.openExternal(\"window.imaiview\",a,c):sdkController.openExternal(\"window.imaiview\",a)};a.ping=function(a,c){sdkController.ping(\"window.imaiview\",a,c)};a.pingInWebView=function(a,c){sdkController.pingInWebView(\"window.imaiview\",a,c)};a.getSdkVersion=function(){try{var a=sdkController.getSdkVersion(\"window.imaiview\");if(\"string\"==typeof a&&null!=a)return a}catch(c){return\"3.7.0\"}};a.onUserInteraction=function(a){if(\"object\"!=typeof a||\nnull==a)sdkController.onUserInteraction(\"window.imaiview\",null);else try{sdkController.onUserInteraction(\"window.imaiview\",JSON.stringify(a))}catch(c){sdkController.onUserInteraction(\"window.imaiview\",null)}};a.fireAdReady=function(){sdkController.fireAdReady(\"window.imaiview\")};a.fireAdFailed=function(){sdkController.fireAdFailed(\"window.imaiview\")};a.broadcastEvent=function(){window.imai.broadcastEvent.apply(window.imai,arguments)}})();\n(function(){var a=window._im_imaiview;window._im_imai=new InmobiObj;window._im_imai.ios=new InmobiObj;var b=window._im_imai;window.imai=window._im_imai;b.matchString=function(a,b){if(\"string\"!=typeof a||null==a||null==b)return-1;var d=-1;try{d=a.indexOf(b)}catch(e){}return d};b.isHttpUrl=function(a){return\"string\"!=typeof a||null==a?!1:0==b.matchString(a,\"http://\")?!0:0==b.matchString(a,\"https://\")?!0:!1};b.appendTapParams=function(a,f,d){if(!imIsObjValid(f)||!imIsObjValid(d))return a;b.isHttpUrl(a)&&\n(a=-1==b.matchString(a,\"?\")?a+(\"?u-tap-o=\"+f+\",\"+d):a+(\"&u-tap-o=\"+f+\",\"+d));return a};b.performAdClick=function(a,f){f=f||event;if(imIsObjValid(a)){var d=a.clickConfig,e=a.landingConfig;if(!imIsObjValid(d)&&!imIsObjValid(e))b.log(\"click/landing config are invalid, Nothing to process .\"),this.broadcastEvent(\"error\",\"click/landing config are invalid, Nothing to process .\");else{var g=null,h=null,k=null,m=null,n=null,l=null,q=null,p=null;if(imIsObjValid(f))try{m=f.changedTouches[0].pageX,n=f.changedTouches[0].pageY}catch(r){n=\nm=0}imIsObjValid(e)?imIsObjValid(d)?(l=e.url,q=e.fallbackUrl,p=e.urlType,g=d.url,h=d.pingWV,k=d.fr):(l=e.url,p=e.urlType):(l=d.url,p=d.urlType);d=b.getPlatform();try{if(\"boolean\"!=typeof k&&\"number\"!=typeof k||null==k)k=!0;if(0>k||1<k)k=!0;if(\"boolean\"!=typeof h&&\"number\"!=typeof h||null==h)h=!0;if(0>h||1<h)h=!0;if(\"number\"!=typeof p||null==p)p=0;g=b.appendTapParams(g,m,n);imIsObjValid(g)?!0==h?b.pingInWebView(g,k):b.ping(g,k):b.log(\"clickurl provided is null.\");if(imIsObjValid(l))switch(imIsObjValid(g)||\n(l=b.appendTapParams(l,m,n)),p){case 1:b.openEmbedded(l);break;case 2:\"ios\"==d?b.ios.openItunesProductView(l):this.broadcastEvent(\"error\",\"Cannot process openItunesProductView for os\"+d);break;default:b.openExternal(l,q)}else b.log(\"Landing url provided is null.\")}catch(s){}}}else b.log(\" invalid config, nothing to process .\"),this.broadcastEvent(\"error\",\"invalid config, nothing to process .\")};b.performActionClick=function(a,f){f=f||event;if(imIsObjValid(a)){var d=a.clickConfig,e=a.landingConfig;\nif(!imIsObjValid(d)&&!imIsObjValid(e))b.log(\"click/landing config are invalid, Nothing to process .\"),this.broadcastEvent(\"error\",\"click/landing config are invalid, Nothing to process .\");else{var g=null,h=null,k=null,m=null,n=null;if(imIsObjValid(f))try{m=f.changedTouches[0].pageX,n=f.changedTouches[0].pageY}catch(l){n=m=0}imIsObjValid(d)&&(g=d.url,h=d.pingWV,k=d.fr);try{if(\"boolean\"!=typeof k&&\"number\"!=typeof k||null==k)k=!0;if(0>k||1<k)k=!0;if(\"boolean\"!=typeof h&&\"number\"!=typeof h||null==h)h=\n!0;if(0>h||1<h)h=!0;g=b.appendTapParams(g,m,n);imIsObjValid(g)?!0==h?b.pingInWebView(g,k):b.ping(g,k):b.log(\"clickurl provided is null.\");b.onUserInteraction(e)}catch(q){}}}else b.log(\" invalid config, nothing to process .\"),this.broadcastEvent(\"error\",\"invalid config, nothing to process .\")};b.getVersion=function(){return\"1.0\"};b.getPlatform=a.getPlatform;b.getPlatformVersion=a.getPlatformVersion;b.log=a.log;b.openEmbedded=function(b){console.log(\"openEmbedded is deprecated, will be removed in future version\");\nmraidview.detectAndBlockFraud(\"imai.openEmbedded\")||a.openEmbedded(b)};b.openExternal=function(b,f){console.log(\"openExternal is deprecated, will be removed in future version\");mraidview.detectAndBlockFraud(\"imai.openExternal\")||a.openExternal(b,f)};b.ping=a.ping;b.pingInWebView=a.pingInWebView;b.onUserInteraction=a.onUserInteraction;b.getSdkVersion=a.getSdkVersion;b.loadSKStor");
        r4.append("e=a.loadSKStore;b.showSKStore=function(b){mraidview.detectAndBlockFraud(\"imai.showSKStore\")||a.showSKStore(b)};b.ios.openItunesProductView=\nfunction(b){mraidview.detectAndBlockFraud(\"imai.ios.openItunesProductView\")||a.ios.openItunesProductView(b)};b.fireAdReady=a.fireAdReady;b.fireAdFailed=a.fireAdFailed})();\n");
        r1 = r4.toString();
        l5 r5 = this.j;
        if (r5 == null) goto L17;
        String r6 = P0;
        Intrinsics.checkNotNullExpressionValue(r6, "TAG");
        String r7 = "Returning default Mraid Js string.";
    L12:
        r5.c(r6, r7);
    L17:
        return r1;
    L13:
        r5 = this.j;
        if (r5 == null) goto L17;
        r6 = P0;
        Intrinsics.checkNotNullExpressionValue(r6, "TAG");
        r7 = "Returning fetched Mraid Js string.";
        goto L12
    }

    @Override // com.inmobi.media.qc
    @Nullable
    public Integer getNavBarType() {
        Integer r0 = this.F0;
        if (r0 == null) goto L5;
        return r0;
    L5:
        return this.G0;
    }

    @Nullable
    public final Integer getNavBarTypeViaInsets() {
        return this.G0;
    }

    @Nullable
    public final Integer getNavBarTypeViaSettings() {
        return this.F0;
    }

    @NotNull
    public final xa getOrientationProperties() {
        l5 r0 = this.j;
        if (r0 == null) goto L7;
        String r1 = P0;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r0.c(r1, Intrinsics.o("getOrientationProperties ", this));
    L7:
        return this.u0;
    }

    @Nullable
    public final ub getOriginalRenderView() {
        return this.l;
    }

    public final long getPlacementId() {
        return this.Q;
    }

    @Override // com.inmobi.media.i
    public byte getPlacementType() {
        return this.b;
    }

    @Nullable
    public com.inmobi.media.i getReferenceContainer() {
        return this.a0;
    }

    @WorkerThread
    @NotNull
    public final JSONArray getRenderableAdIndexes() {
        y r0 = this.d0;
        if (r0 != null) goto L5;
        JSONArray r1 = null;
    L6:
        if (r1 == null) goto L8;
        return r1;
    L8:
        return new JSONArray();
    L5:
        r1 = r0.c();
        goto L6
    }

    @NotNull
    public final AdConfig.RenderingConfig getRenderingConfig() {
        AdConfig r0 = this.t;
        if (r0 != null) goto L6;
        Intrinsics.x("mAdConfig");
        r0 = null;
    L6:
        return r0.getRendering();
    }

    @Nullable
    public final fc getResizeProperties() {
        return this.x;
    }

    @NotNull
    public final ConcurrentMap<Integer, JSONObject> getSafeArea() {
        return this.H0;
    }

    @WorkerThread
    public final long getShowTimeStamp() {
        y r0 = this.d0;
        if (r0 != null) goto L6;
        return 0;
    L6:
        return r0.b();
    }

    @Nullable
    public Map<String, p0> getTelemetryManagerMap() {
        return this.y0;
    }

    @NotNull
    public od getTelemetryOnAdImpression() {
        Map<String, p0> r1 = getTelemetryManagerMap();
        if (r1 != null) goto L5;
        p0 r2 = null;
    L7:
        return new od(r2, getCreativeId(), getMarkupType());
    L5:
        r2 = r1.get("AdImpressionSuccessful");
        goto L7
    }

    @NotNull
    public final df getVISIBILITY_CHANGE_LISTENER() {
        return this.D0;
    }

    @Override // com.inmobi.media.i
    @Nullable
    public View getVideoContainerView() {
        return null;
    }

    @NotNull
    public final String getViewState() {
        return this.p;
    }

    @Override // com.inmobi.media.qb
    public long getViewTouchTimestamp() {
        return this.g;
    }

    @Override // com.inmobi.media.i
    @NotNull
    public ye getViewableAd() {
        l5 r1 = this.j;
        if (r1 == null) goto L7;
        String r3 = P0;
        Intrinsics.checkNotNullExpressionValue(r3, "TAG");
        r1.c(r3, Intrinsics.o("viewableAd getter ", this));
    L7:
        if (this.e0 != null) goto L49;
        this.e0 = new r5(this, new ze(this), new y4(this.k, this.t0, this.l0, this.m0, getVisibilityTrackingMinPercentage(), this.j), this.j);
        Set<yd> r2 = this.c;
        if (r2 == null) goto L49;
        Iterator<yd> r4 = r2.iterator();
    L12:
        if (r4.hasNext() == false) goto L49;
        yd r5 = r4.next();
    L44:
        e = move-exception;
        l5 r6 = this.j;
        if (r6 == null) goto L12;
        String r7 = P0;
        Intrinsics.checkNotNullExpressionValue(r7, "TAG");
        r6.b(r7, Intrinsics.o("Exception occurred while creating the HTML viewable ad : ", e.getMessage()));
        goto L12
    L15:
        if (r5.a != 3) goto L12;
        Object r8 = r5.b.get("omidAdSession");     // Catch: Exception -> L44
        String r9 = null;
        if ((r8 instanceof k0) == false) goto L19;
        k0 r10 = (k0) r8;     // Catch: Exception -> L44
    L21:
        if (r5.b.containsKey("deferred") == false) goto L29;
        Object r11 = r5.b.get("deferred");     // Catch: Exception -> L44
        if (r11 != null) goto L25;
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");     // Catch: Exception -> L44
    L25:
        if (((Boolean) r11).booleanValue() == false) goto L29;
        boolean r12 = true;
    L30:
        Object r13 = r5.b.get("customReferenceData");     // Catch: Exception -> L44
        if ((r13 instanceof String) == false) goto L33;
        r9 = (String) r13;     // Catch: Exception -> L44
    L33:
        if (r12 == false) goto L37;
        if (r10 == null) goto L37;
        r10.a(qa.h.a(this, this.h0, r9));     // Catch: Exception -> L44
    L37:
        if (r10 != null) goto L38;
        l5 r14 = this.j;     // Catch: Exception -> L44
        if (r14 == null) goto L12;
        String r15 = P0;     // Catch: Exception -> L44
        Intrinsics.checkNotNullExpressionValue(r15, "TAG");     // Catch: Exception -> L44
        r14.b(r15, "Did not find a OMID ad session; the IAB decorator will not be applied.");     // Catch: Exception -> L44
        goto L12
    L38:
        ye r16 = this.e0;     // Catch: Exception -> L44
        Intrinsics.e(r16);     // Catch: Exception -> L44
        this.e0 = new qa(this, r16, r10, this.j);     // Catch: Exception -> L44
    L29:
        r12 = false;
        goto L30
    L19:
        r10 = null;
    L49:
        ye r0 = this.e0;
        Intrinsics.e(r0);
        return r0;
    }

    @Nullable
    public final int[] getViewableFrameArray() {
        return this.i0;
    }

    @Override // com.inmobi.media.x1
    @NotNull
    public x6 h() {
        l5 r0 = this.j;
        if (r0 == null) goto L6;
        String r1 = P0;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r0.c(r1, Intrinsics.o("initLandingPageHandler ", this));
    L6:
        y6 r5 = new y6(this.e, this.f, getAdConfig().isCCTEnabled());
        Context r4 = getContext();
        Intrinsics.checkNotNullExpressionValue(r4, "context");
        return new x6(r4, r5, this.C0, this.B0, this, u(), this.j);
    }

    public final void i() {
        l5 r0 = this.j;
        if (r0 == null) goto L6;
        String r1 = P0;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r0.c(r1, Intrinsics.o("disableUrlsToOpenInExternalApp ", this));
    L6:
        this.v = true;
    }

    public final void j() {
        l5 r0 = this.j;
        if (r0 == null) goto L6;
        String r1 = P0;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r0.c(r1, Intrinsics.o("finishFullScreenActivity ", this));
    L6:
        InMobiAdActivity.j.a(this);
        if (getFullScreenActivity() == null) goto L31;
        y r2 = this.d0;
        if (r2 != null) goto L12;
    L14:
        boolean r3 = false;
    L15:
        if (r3 == true) goto L41;
        Activity r4 = getFullScreenActivity();
        if (r4 == null) goto L29;
        ((InMobiAdActivity) r4).e = true;
        Activity r5 = getFullScreenActivity();
        if (r5 == null) goto L23;
        r5.finish();
    L23:
        if (this.P == (-1)) goto L42;
        Activity r6 = getFullScreenActivity();
        if (r6 == null) goto L44;
        r6.overridePendingTransition(0, this.P);
        return;
    L44:
        return;
    L42:
        return;
    L29:
        throw new NullPointerException("null cannot be cast to non-null type com.inmobi.ads.rendering.InMobiAdActivity");
    L41:
        return;
    L12:
        if (r2.b(this) != true) goto L14;
        r3 = true;
        goto L15
    L31:
        if (this.b != 0) goto L37;
        setAndUpdateViewState("Default");
        ub r7 = this.l;
        if (r7 == null) goto L39;
        r7.setAndUpdateViewState("Default");
    L39:
        C();
        return;
    L37:
        if (Intrinsics.c("Default", this.p) == false) goto L39;
        setAndUpdateViewState("Hidden");
        goto L39
    }

    @WorkerThread
    public final void k() {
        ac r0 = this.T;
        if (r0 == null) goto L6;
        Map<String, Object> r1 = r0.a();
        long r2 = r0.b;
        ScheduledExecutorService r3 = me.a;
        r1.put("latency", Long.valueOf(SystemClock.elapsedRealtime() - r2));
        fd.a("FireAdReady", r1, null, 4);
    L6:
        l5 r4 = this.j;
        if (r4 == null) goto L10;
        String r5 = P0;
        Intrinsics.checkNotNullExpressionValue(r5, "TAG");
        r4.c(r5, Intrinsics.o("fireAdReady ", this));
    L10:
        this.p0 = true;
        if (this.k != 0) goto L13;
        m();
    L13:
        getListener().i(this);
    }

    public final void l() {
        l5 r0 = this.j;
        if (r0 == null) goto L6;
        String r2 = P0;
        Intrinsics.checkNotNullExpressionValue(r2, "TAG");
        r0.c(r2, Intrinsics.o("fireClickTrackers ", this));
    L6:
        c3 r1 = this.I0;
        if (r1 == null) goto L10;
        r1.c();
    L10:
        l5 r3 = this.j;
        if (r3 == null) goto L14;
        String r4 = P0;
        Intrinsics.checkNotNullExpressionValue(r4, "TAG");
        r3.c(r4, Intrinsics.o("fireOnUserInteraction ", this));
    L14:
        b("window.imraidview.onUserInteraction();");
        getListener().c(this);
    }

    public final void m() {
        l5 r0 = this.j;
        if (r0 == null) goto L7;
        String r1 = P0;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r0.c(r1, Intrinsics.o("fireImpression ", this));
    L7:
        if (Intrinsics.c("video", this.t0) == false) goto L9;
        return;
    L9:
        if (Intrinsics.c("audio", this.t0) == true) goto L14;
        r();
        b("window.imraidview.impressionRendered();");
        getListener().d(this);
        return;
    }

    public boolean n() {
        l5 r0 = this.j;
        if (r0 == null) goto L7;
        String r2 = P0;
        Intrinsics.checkNotNullExpressionValue(r2, "TAG");
        r0.c(r2, "hasUserInteracted Called");
    L7:
        if (getRenderingConfig() != null) goto L12;
        l5 r1 = this.j;
        if (r1 == null) goto L23;
        String r3 = P0;
        Intrinsics.checkNotNullExpressionValue(r3, "TAG");
        r1.b(r3, "hasUserInteracted renderingConfig = null");
    L23:
        return false;
    L12:
        l5 r4 = this.j;
        if (r4 == null) goto L17;
        String r5 = P0;
        Intrinsics.checkNotNullExpressionValue(r5, "TAG");
        r4.c(r5, "hasUserInteracted " + getViewTouchTimestamp() + ' ' + getRenderingConfig().getUserTouchResetTime());
    L17:
        if (getRenderingConfig().getAutoRedirectionEnforcement() == true) goto L19;
    L24:
        return true;
    L19:
        if (this.c0 == true) goto L24;
        if (o() == false) goto L23;
        goto L23
    }

    public final boolean o() {
        if (getViewTouchTimestamp() != (-1)) goto L5;
    L7:
        return false;
    L5:
        if ((SystemClock.elapsedRealtime() - getViewTouchTimestamp()) >= getRenderingConfig().getUserTouchResetTime()) goto L7;
        return true;
    }

    @Override // android.webkit.WebView, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        l5 r0 = this.j;
        if (r0 == null) goto L6;
        String r2 = P0;
        Intrinsics.checkNotNullExpressionValue(r2, "TAG");
        r0.c(r2, Intrinsics.o("onAttachedToWindow ", this));
    L6:
        super.onAttachedToWindow();
        f8 r1 = this.s;
        if (r1 == null) goto L21;
        w7 r3 = r1.d;
        if (r3 == null) goto L13;
        r3.b();
    L13:
        w7 r4 = r1.e;
        if (r4 == null) goto L17;
        r4.b();
    L17:
        w7 r5 = r1.f;
        if (r5 == null) goto L21;
        r5.b();
    L21:
        l5 r6 = this.j;
        if (r6 == null) goto L25;
        String r7 = P0;
        Intrinsics.checkNotNullExpressionValue(r7, "TAG");
        r6.a(r7, Intrinsics.o("setIsViewHardwareAccelerated ", this));
    L25:
        this.u = isHardwareAccelerated();
        if (this.n != null) goto L32;
        ViewParent r8 = getParent();
        if ((r8 instanceof ViewGroup) == false) goto L30;
        ViewGroup r9 = (ViewGroup) r8;
    L31:
        this.n = new WeakReference(r9);
        goto L32
    L30:
        r9 = null;
    L32:
        B();
        l5 r10 = this.j;
        if (r10 == null) goto L36;
        String r11 = P0;
        Intrinsics.checkNotNullExpressionValue(r11, "TAG");
        r10.c(r11, "==== CHECKPOINT REACHED - VISIBLE ====");
    L36:
        l5 r12 = this.j;
        if (r12 == null) goto L41;
        r12.b();
        return;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        l5 r0 = this.j;
        if (r0 == null) goto L6;
        String r2 = P0;
        Intrinsics.checkNotNullExpressionValue(r2, "TAG");
        r0.c(r2, Intrinsics.o("onDetachedFromWindow ", this));
    L6:
        c4 r1 = this.r0;
        if (r1 == null) goto L13;
        z6 r3 = r1.f;
        if (r3 == null) goto L13;
        r3.f();
    L13:
        f8 r4 = this.s;
        if (r4 == null) goto L28;
        w7 r5 = r4.d;
        if (r5 == null) goto L20;
        r5.a();
    L20:
        w7 r6 = r4.e;
        if (r6 == null) goto L24;
        r6.a();
    L24:
        w7 r7 = r4.f;
        if (r7 == null) goto L28;
        r7.a();
    L28:
        l5 r8 = this.j;
        if (r8 == null) goto L32;
        String r9 = P0;
        Intrinsics.checkNotNullExpressionValue(r9, "TAG");
        r8.c(r9, "Detached from window");
    L32:
        f0 r10 = this.v0;
        if (r10 != null) goto L35;
        Intrinsics.x("adQualityManager");
        r10 = null;
    L35:
        r10.b();
        if (this.w0.get() == false) goto L38;
        n4.a.b().schedule(new fl(this), 1, TimeUnit.SECONDS);
    L38:
        B();
        super.onDetachedFromWindow();     // Catch: IllegalArgumentException -> L41
        return;
    L41:
        e = move-exception;
        l5 r11 = this.j;
        if (r11 == null) goto L50;
        String r12 = P0;
        Intrinsics.checkNotNullExpressionValue(r12, "TAG");
        r11.b(r12, "Detaching WebView from window encountered an error ( " + e.getMessage() + " )");
        return;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTap(@NotNull MotionEvent r7) {
        Intrinsics.checkNotNullParameter(r7, "e");
        if (getRenderingConfig().getSupportedGestures().contains(1) == true) goto L9;
        l5 r8 = this.j;
        if (r8 == null) goto L8;
        String r0 = P0;
        Intrinsics.checkNotNullExpressionValue(r0, "TAG");
        r8.a(r0, "Double tap gesture is disabled from config");
    L8:
        return false;
    L9:
        l5 r1 = this.j;
        if (r1 == null) goto L13;
        String r4 = P0;
        Intrinsics.checkNotNullExpressionValue(r4, "TAG");
        r1.c(r4, Intrinsics.o("onDoubleTapEvent detected \n ", r7));
    L13:
        setViewTouchTimestamp(SystemClock.elapsedRealtime());
        if (r7.getAction() != 1) goto L24;
        JSONArray r2 = new JSONArray();
        r2.put(r2.a(r7.getX()));     // Catch: JSONException -> L18
        r2.put(r2.a(r7.getY()));     // Catch: JSONException -> L18
    L23:
        JSONArray r9 = new JSONArray();
        r9.put(r2);
        b("window.imraidview.onGestureDetected('1', '" + r9 + "');");
    L18:
        e = move-exception;
        l5 r3 = this.j;
        if (r3 == null) goto L23;
        String r5 = P0;
        Intrinsics.checkNotNullExpressionValue(r5, "TAG");
        r3.a(r5, "Exception in onDoubleTap", e);
    L24:
        return false;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTapEvent(@NotNull MotionEvent r2) {
        Intrinsics.checkNotNullParameter(r2, "e");
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onDown(@NotNull MotionEvent r2) {
        Intrinsics.checkNotNullParameter(r2, "e");
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onFling(@NotNull MotionEvent r1, @NotNull MotionEvent r2, float r3, float r4) {
        Intrinsics.checkNotNullParameter(r1, "e1");
        Intrinsics.checkNotNullParameter(r2, "e2");
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onLongPress(@NotNull MotionEvent r5) {
        Intrinsics.checkNotNullParameter(r5, "e");
        if (getRenderingConfig().getSupportedGestures().contains(5) == true) goto L9;
        l5 r6 = this.j;
        if (r6 == null) goto L25;
        String r0 = P0;
        Intrinsics.checkNotNullExpressionValue(r0, "TAG");
        r6.a(r0, "LongPress gesture is disabled from config");
        return;
    L25:
        return;
    L9:
        l5 r1 = this.j;
        if (r1 == null) goto L13;
        String r2 = P0;
        Intrinsics.checkNotNullExpressionValue(r2, "TAG");
        r1.c(r2, Intrinsics.o("onLongPress detected \n ", r5));
    L13:
        JSONArray r3 = new JSONArray();
        r3.put(r2.a(r5.getX()));     // Catch: JSONException -> L16
        r3.put(r2.a(r5.getY()));     // Catch: JSONException -> L16
    L21:
        JSONArray r7 = new JSONArray();
        r7.put(r3);
        b("window.imraidview.onGestureDetected('5', '" + r7 + "');");
        return;
    L16:
        e = move-exception;
        l5 r4 = this.j;
        if (r4 == null) goto L21;
        String r8 = P0;
        Intrinsics.checkNotNullExpressionValue(r8, "TAG");
        r4.a(r8, "Exception in onLongPress", e);
        goto L21
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onScroll(@NotNull MotionEvent r1, @NotNull MotionEvent r2, float r3, float r4) {
        Intrinsics.checkNotNullParameter(r1, "e1");
        Intrinsics.checkNotNullParameter(r2, "e2");
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onShowPress(@NotNull MotionEvent r2) {
        Intrinsics.checkNotNullParameter(r2, "e");
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public boolean onSingleTapConfirmed(@NotNull MotionEvent r6) {
        Intrinsics.checkNotNullParameter(r6, "e");
        if (getRenderingConfig().getSupportedGestures().contains(0) == true) goto L9;
        l5 r7 = this.j;
        if (r7 == null) goto L8;
        String r0 = P0;
        Intrinsics.checkNotNullExpressionValue(r0, "TAG");
        r7.a(r0, "Click gesture is disabled from config");
    L8:
        return false;
    L9:
        l5 r1 = this.j;
        if (r1 == null) goto L13;
        String r3 = P0;
        Intrinsics.checkNotNullExpressionValue(r3, "TAG");
        r1.c(r3, Intrinsics.o("onSingleTapConfirmed detected \n ", r6));
    L13:
        JSONArray r2 = new JSONArray();
        r2.put(r2.a(r6.getX()));     // Catch: JSONException -> L16
        r2.put(r2.a(r6.getY()));     // Catch: JSONException -> L16
    L21:
        JSONArray r8 = new JSONArray();
        r8.put(r2);
        b("window.imraidview.onGestureDetected('0', '" + r8 + "');");
        return false;
    L16:
        e = move-exception;
        l5 r4 = this.j;
        if (r4 == null) goto L21;
        String r5 = P0;
        Intrinsics.checkNotNullExpressionValue(r5, "TAG");
        r4.a(r5, "Exception in onSingleTapConfirmed", e);
        goto L21
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(@NotNull MotionEvent r4) {
        Intrinsics.checkNotNullParameter(r4, "e");
        l5 r0 = this.j;
        if (r0 == null) goto L6;
        String r1 = P0;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r0.c(r1, Intrinsics.o("onSingleTapUp detected \n ", r4));
    L6:
        setViewTouchTimestamp(SystemClock.elapsedRealtime());
        return false;
    }

    @Override // android.webkit.WebView, android.view.View
    public void onSizeChanged(int r5, int r6, int r7, int r8) {
        l5 r0 = this.j;
        if (r0 == null) goto L6;
        String r2 = P0;
        Intrinsics.checkNotNullExpressionValue(r2, "TAG");
        r0.a(r2, Intrinsics.o("onSizeChanged ", this));
    L6:
        super.onSizeChanged(r5, r6, r7, r8);
        l5 r9 = this.j;
        if (r9 == null) goto L10;
        String r10 = P0;
        Intrinsics.checkNotNullExpressionValue(r10, "TAG");
        r9.c(r10, "onSizeChanged (" + r5 + ", " + r6 + ')');
    L10:
        if (r5 == 0) goto L18;
        if (r6 == 0) goto L19;
        int r11 = w3.b(r5);
        int r12 = w3.b(r6);
        l5 r13 = this.j;
        if (r13 == null) goto L16;
        String r14 = P0;
        Intrinsics.checkNotNullExpressionValue(r14, "TAG");
        r13.c(r14, "fireSizeChanged " + this + " w-" + r11 + " h-" + r12);
    L16:
        b("window.mraidview.broadcastEvent('sizeChange'," + r11 + ',' + r12 + ");");
        return;
    L19:
        return;
    }

    @Override // android.webkit.WebView, android.view.View
    public boolean onTouchEvent(@NotNull MotionEvent r14) {
        Intrinsics.checkNotNullParameter(r14, "event");
        if (Float.isNaN(r14.getX()) == true) goto L89;
        if (Float.isNaN(r14.getY()) == true) goto L89;
        l5 r1 = this.j;
        if (r1 == null) goto L12;
        String r4 = P0;
        Intrinsics.checkNotNullExpressionValue(r4, "TAG");
        r1.c(r4, Intrinsics.o("onTouchEvent ", this));
    L12:
        if (this.b != 1) goto L86;
        c8 r2 = this.n0;
        r2.getClass();
        Intrinsics.checkNotNullParameter(r14, "event");
        int r0 = r14.getActionMasked();
        if (r0 != 0) goto L16;
        Intrinsics.checkNotNullExpressionValue(r2.b, "TAG");
        Intrinsics.o("ACTION_DOWN \n", r14);
        r2.g = r14.getPointerId(r14.getActionIndex());
        r2.j = new JSONArray();
        JSONArray r3 = new JSONArray(kotlin.collections.r.p(new Integer[]{Integer.valueOf(r2.a(r14.getX())), Integer.valueOf(r2.a(r14.getY()))}));
        JSONArray r5 = r2.j;
        if (r5 == null) goto L86;
        r5.put(r3);
        goto L86
    L16:
        if (r0 == 1) goto L77;
        float r11 = 0.0f;
        if (r0 != 2) goto L20;
        JSONArray r6 = r2.j;
        int r7 = r2.g;
        if (r7 != (-1)) goto L52;
    L67:
        if (r7 == (-1)) goto L86;
        if (r6 == null) goto L86;
        if (r6.length() <= 0) goto L86;
        if (r6.length() >= 50) goto L86;
        int r8 = r2.a(r14.getX());     // Catch: JSONException -> L97
        int r9 = r2.a(r14.getY());     // Catch: JSONException -> L97
        JSONArray r10 = r6.getJSONArray(r6.length() - 1);     // Catch: JSONException -> L97
        JSONArray r12 = new JSONArray(kotlin.collections.r.p(new Integer[]{Integer.valueOf(r8), Integer.valueOf(r9)}));     // Catch: JSONException -> L97
        if (r2.a(r10.getInt(0), r12.getInt(0), r10.getInt(1), r12.getInt(1)) <= 100) goto L86;
        r6.put(r12);     // Catch: JSONException -> L97
        goto L86
    L52:
        if (r2.h == (-1)) goto L67;
        int r13 = r14.findPointerIndex(r7);
        int r15 = r14.findPointerIndex(r2.h);
        if (r13 < 0) goto L56;
        float r16 = r14.getX(r13);
        float r17 = r14.getY(r13);
    L57:
        if (r15 < 0) goto L59;
        float r18 = r14.getX(r15);
        r11 = r14.getY(r15);
        float r19 = r18;
    L60:
        float r20 = ((float) Math.toDegrees(((float) Math.atan2(r2.d - r2.f, r2.c - r2.e)) - ((float) Math.atan2(r11 - r17, r19 - r16)))) % 360;
        if (r20 >= (-180.0f)) goto L64;
        r20 = r20 + 360.0f;
    L64:
        if (r20 <= 180.0f) goto L66;
        r20 = r20 - 360.0f;
    L66:
        r2.i = Math.abs(r20);
        goto L86
    L59:
        w5.a.a(new g2(new IllegalArgumentException("Index for mPtrID1=" + r2.h + " is " + r15 + " | Pointer count=" + r14.getPointerCount())));
        r19 = 0.0f;
        goto L60
    L56:
        w5.a.a(new g2(new IllegalArgumentException("Index for mPtrID1=" + r2.g + " is " + r13 + " | Pointer count=" + r14.getPointerCount())));
        r17 = 0.0f;
        r16 = 0.0f;
        goto L57
    L20:
        if (r0 == 3) goto L48;
        if (r0 != 5) goto L23;
        Intrinsics.checkNotNullExpressionValue(r2.b, "TAG");
        Intrinsics.o("ACTION_POINTER_DOWN \n", r14);
        r2.h = r14.getPointerId(r14.getActionIndex());
        r2.k = MotionEvent.obtain(r14);
        int r21 = r14.findPointerIndex(r2.g);
        int r22 = r14.findPointerIndex(r2.h);
        if (r21 < 0) goto L42;
        r2.e = r14.getX(r21);
        r2.f = r14.getY(r21);
    L43:
        if (r22 < 0) goto L45;
        r2.c = r14.getX(r22);
        r2.d = r14.getY(r22);
    L46:
        int r23 = r2.a(r2.e, r2.c, r2.f, r2.d);
    L47:
        r2.l = r23;
        goto L86
    L45:
        w5.a.a(new g2(new IllegalArgumentException("Index for mPtrID2=" + r2.h + " is " + r22 + " | Pointer count=" + r14.getPointerCount())));
        goto L46
    L42:
        w5.a.a(new g2(new IllegalArgumentException("Index for mPtrID1=" + r2.g + " is " + r21 + " | Pointer count=" + r14.getPointerCount())));
        goto L43
    L23:
        if (r0 != 6) goto L86;
        Intrinsics.checkNotNullExpressionValue(r2.b, "TAG");
        r14.toString();
        r2.h = -1;
        if (r2.i <= 30.0f) goto L33;
        MotionEvent r24 = r2.k;
        if (r24 == null) goto L31;
        r2.a.a(r2, r24, r14);
    L31:
        r2.i = 0.0f;
    L33:
        if (Math.abs(r2.a(r14.getX(), r14.getX(1), r14.getY(), r14.getY(1)) - r2.l) <= 500) goto L86;
        MotionEvent r25 = r2.k;
        if (r25 == null) goto L38;
        r2.a.b(r2, r25, r14);
    L38:
        r23 = Integer.MAX_VALUE;
        goto L47
    L48:
        Intrinsics.checkNotNullExpressionValue(r2.b, "TAG");
        r14.toString();
        r2.g = -1;
        r2.h = -1;
        goto L86
    L77:
        Intrinsics.checkNotNullExpressionValue(r2.b, "TAG");
        r14.toString();
        r2.g = -1;
        JSONArray r26 = r2.j;
        if (r26 == null) goto L86;
        if (r26.length() <= 5) goto L86;
        r2.a.a(r2);
        r2.j = new JSONArray();
    L86:
        this.o0.onTouchEvent(r14);
        setViewTouchTimestamp(SystemClock.elapsedRealtime());
        return super.onTouchEvent(r14);
    L89:
        if (this.x0 == true) goto L96;
        l5 r27 = this.j;
        if (r27 == null) goto L94;
        String r28 = P0;
        Intrinsics.checkNotNullExpressionValue(r28, "TAG");
        r27.b(r28, Intrinsics.o("onTouchEvent Invalid Coordinates ", r14));
    L94:
        this.x0 = true;
    L96:
        return super.onTouchEvent(r14);
    }

    @Override // android.webkit.WebView, android.view.View
    public void onWindowFocusChanged(boolean r5) {
        l5 r0 = this.j;
        if (r0 == null) goto L6;
        String r1 = P0;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r0.c(r1, "onWindowFocusChanged " + this + " - " + r5);
    L6:
        super.onWindowFocusChanged(r5);
        boolean r2 = false;
        if (r5 == false) goto L17;
        if (isShown() == false) goto L15;
        y4.a r6 = (y4.a) y4.k;
        if (r6.a(this, this, this.m0, null) == false) goto L15;
        if (r6.a(this, this, this.m0) == false) goto L15;
        r5 = true;
    L15:
        r5 = false;
    L17:
        if (Build.VERSION.SDK_INT <= 23) goto L26;
        Activity r3 = getFullScreenActivity();
        if (r3 != null) goto L22;
    L24:
        if (r2 == false) goto L26;
        return;
    L22:
        if (com.google.android.gms.ads.internal.util.d.a(r3) != true) goto L24;
        r2 = true;
    L26:
        c(r5);
    }

    @Override // android.webkit.WebView, android.view.View
    public void onWindowVisibilityChanged(int r5) {
        l5 r0 = this.j;
        if (r0 == null) goto L6;
        String r1 = P0;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r0.a(r1, "onWindowVisibilityChanged " + this + ' ' + r5);
    L6:
        super.onWindowVisibilityChanged(r5);
        boolean r2 = true;
        if (r5 != 0) goto L9;
        boolean r6 = true;
    L10:
        if (r6 == false) goto L19;
        int r7 = getVisibilityTrackingMinPercentage();
        if (isShown() == false) goto L18;
        y4.a r3 = (y4.a) y4.k;
        if (r3.a(this, this, r7, null) == false) goto L18;
        if (r3.a(this, this, r7) == false) goto L18;
    L20:
        c(r2);
        return;
    L18:
        r2 = false;
        goto L20
    L19:
        r2 = r6;
        goto L20
    L9:
        r6 = false;
        goto L10
    }

    public final boolean p() {
        if (this.E != cf.c) goto L5;
        return true;
    L5:
        return false;
    }

    public final void q() {
        l5 r0 = this.j;
        if (r0 == null) goto L7;
        String r2 = P0;
        Intrinsics.checkNotNullExpressionValue(r2, "TAG");
        r0.c(r2, Intrinsics.o("processResizeRequest ", this));
    L7:
        if (Intrinsics.c("Default", this.p) == true) goto L16;
        if (Intrinsics.c("Resized", this.p) == true) goto L16;
        l5 r1 = this.j;
        if (r1 == null) goto L28;
        String r3 = P0;
        Intrinsics.checkNotNullExpressionValue(r3, "TAG");
        r1.b(r3, "Render view state must be either DEFAULT or RESIZED to admit the resize request");
        return;
    L28:
        return;
    L16:
        if (this.x != null) goto L22;
        l5 r4 = this.j;
        if (r4 == null) goto L29;
        String r5 = P0;
        Intrinsics.checkNotNullExpressionValue(r5, "TAG");
        r4.b(r5, "Render view state can not resize with invalid resize properties");
        return;
    L29:
        return;
    L22:
        this.L = true;
        g8 r6 = this.r;
        if (r6 == null) goto L26;
        r6.a();
    L26:
        requestLayout();
        invalidate();
        setFocusable(true);
        setFocusableInTouchMode(true);
        requestFocus();
        setAndUpdateViewState("Resized");
        getListener().f(this);
        this.L = false;
    }

    public final void r() {
        l5 r0 = this.j;
        if (r0 == null) goto L6;
        String r1 = P0;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r0.c(r1, Intrinsics.o("recordContextualData ", this));
    L6:
        c3 r2 = this.I0;
        if (r2 == null) goto L11;
        r2.a();
        return;
    }

    public final void s() {
        l5 r0 = this.j;
        if (r0 == null) goto L6;
        String r1 = P0;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r0.c(r1, "replayToInterActive");
    L6:
        b("window.imraid.broadcastEvent('replay');");
    }

    public final void setAdPodHandler(@Nullable y r1) {
        this.d0 = r1;
    }

    public final void setAdSize(@NotNull String r6) {
        Intrinsics.checkNotNullParameter(r6, "adSize");
        l5 r0 = this.j;
        if (r0 == null) goto L6;
        String r1 = P0;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r0.c(r1, Intrinsics.o("setAdSize ", this));
    L6:
        w3 r2 = w3.a;
        Object[] r3 = new Regex("x").split(r6, 0).toArray(new String[0]);
        if (r3 == null) goto L15;
        this.g0 = r2.a(Integer.parseInt(((String[]) r3)[0]));
        Object[] r7 = new Regex("x").split(r6, 0).toArray(new String[0]);
        if (r7 == null) goto L13;
        this.j0 = r2.a(Integer.parseInt(((String[]) r7)[1])) * this.g0;
        return;
    L13:
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
    L15:
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
    }

    public void setAdType(@Nullable String r1) {
        this.U = r1;
    }

    public final void setAllowAutoRedirection(boolean r1) {
        this.c0 = r1;
    }

    public final void setAndUpdateViewState(@NotNull String r6) {
        Intrinsics.checkNotNullParameter(r6, "state");
        l5 r0 = this.j;
        if (r0 == null) goto L6;
        String r2 = P0;
        Intrinsics.checkNotNullExpressionValue(r2, "TAG");
        r0.a(r2, Intrinsics.o("setAndUpdateViewState ", this));
    L6:
        this.p = r6;
        l5 r1 = this.j;
        if (r1 == null) goto L10;
        String r3 = P0;
        Intrinsics.checkNotNullExpressionValue(r3, "TAG");
        r1.c(r3, Intrinsics.o("set state:", this.p));
    L10:
        Locale r4 = Locale.ENGLISH;
        Intrinsics.checkNotNullExpressionValue(r4, "ENGLISH");
        String r7 = r6.toLowerCase(r4);
        Intrinsics.checkNotNullExpressionValue(r7, "(this as java.lang.String).toLowerCase(locale)");
        l5 r5 = this.j;
        if (r5 == null) goto L14;
        String r8 = P0;
        Intrinsics.checkNotNullExpressionValue(r8, "TAG");
        r5.c(r8, "fireStateChange " + this + ' ' + r7);
    L14:
        b("window.mraidview.broadcastEvent('stateChange','" + r7 + "');");
    }

    public final void setBlobProvider(@Nullable c2 r4) {
        l5 r0 = this.j;
        if (r0 == null) goto L6;
        String r1 = P0;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r0.a(r1, Intrinsics.o("setBlobProvider ", this));
    L6:
        this.W = r4;
    }

    @Override // com.inmobi.media.qc
    public void setCloseAssetArea(@NotNull JSONObject r5) {
        Intrinsics.checkNotNullParameter(r5, "value");
        JSONObject r0 = new JSONObject();
        w3 r1 = w3.a;
        r0.put("left", r1.a(r5.optInt("left")));
        r0.put("top", r1.a(r5.optInt("top")));
        r0.put("right", r1.a(r5.optInt("right")));
        JSONObject r6 = r0.put("bottom", r1.a(r5.optInt("bottom")));
        Intrinsics.checkNotNullExpressionValue(r6, "updatedSafeArea");
        this.M0 = r6;
    }

    public final void setCloseEndCardTracker(@Nullable String r6) {
        l5 r0 = this.j;
        if (r0 == null) goto L6;
        String r2 = P0;
        Intrinsics.checkNotNullExpressionValue(r2, "TAG");
        r0.c(r2, Intrinsics.o("setCloseEndCardTracker ", this));
    L6:
        com.inmobi.media.i r1 = getReferenceContainer();
        if ((r1 instanceof s9) == false) goto L29;
        if (r6 == null) goto L32;
        s9 r3 = (s9) r1;
        r3.getClass();
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.Notification.URL);
        l5 r4 = r3.V;
        if (r4 == null) goto L14;
        String r5 = r3.W;
        Intrinsics.checkNotNullExpressionValue(r5, "TAG");
        r4.a(r5, Intrinsics.o("Setting close end tracker with URL : ", r6));
    L14:
        View r7 = r3.getVideoContainerView();
        if ((r7 instanceof w9) == false) goto L30;
        Object r8 = ((w9) r7).getVideoView().getTag();
        if ((r8 instanceof t9) == false) goto L19;
        t9 r9 = (t9) r8;
    L20:
        if (r9 == null) goto L31;
        ve r10 = r9.b();
        if (r10 == null) goto L33;
        oe r11 = r10.f();
        if (r11 == null) goto L34;
        r11.a(new p9(r6, 0, "closeEndCard", null));
        return;
    L34:
        return;
    L33:
        return;
    L31:
        return;
    L19:
        r9 = null;
        goto L20
    L30:
        return;
    L32:
        return;
    }

    public final void setCloseRegionDisabled(boolean r1) {
        this.F = r1;
    }

    public final void setConfiguredArea(long r3) {
        this.j0 = ((long) getWidth()) * ((long) getHeight());
    }

    public final void setContentURL(@Nullable String r1) {
        this.h0 = r1;
    }

    public final void setContextualDataHandler(@Nullable c3 r1) {
        this.I0 = r1;
    }

    public void setCreativeId(@Nullable String r1) {
        this.R = r1;
    }

    public final void setDisableBackButton(boolean r4) {
        l5 r0 = this.j;
        if (r0 == null) goto L6;
        String r1 = P0;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r0.c(r1, Intrinsics.o("setDisableBackButton ", this));
    L6:
        this.G = r4;
    }

    public final void setEmbeddedBrowserJSCallbacks(@Nullable a4 r1) {
        this.s0 = r1;
    }

    public void setExitAnimation(int r4) {
        l5 r0 = this.j;
        if (r0 == null) goto L6;
        String r1 = P0;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r0.a(r1, Intrinsics.o("setExitAnimation ", this));
    L6:
        this.P = r4;
    }

    public final void setExpandProperties(@NotNull o4 r4) {
        Intrinsics.checkNotNullParameter(r4, "expandProperties");
        l5 r0 = this.j;
        if (r0 == null) goto L7;
        String r1 = P0;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r0.c(r1, Intrinsics.o("setExpandProperties ", this));
    L7:
        if (r4.d == false) goto L9;
        setUseCustomClose(r4.c);
    L9:
        this.w = r4;
    }

    public void setFriendlyViews(@Nullable Map<View, ? extends FriendlyObstructionPurpose> r1) {
        this.V = r1;
    }

    @Override // com.inmobi.media.i
    public void setFullScreenActivityContext(@Nullable Activity r4) {
        l5 r0 = this.j;
        if (r0 == null) goto L6;
        String r1 = P0;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r0.c(r1, Intrinsics.o("setFullScreenActivityContext ", this));
    L6:
        this.m = new WeakReference(r4);
        D();
    }

    public final void setImmersiveMode(boolean r1) {
        this.E0 = r1;
    }

    public void setImpressionId(@Nullable String r1) {
        this.d = r1;
    }

    public final void setLandingScheme(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.f = r2;
    }

    public final void setMarkupTypeAdUnit(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.A0 = r2;
    }

    @Override // com.inmobi.media.qc
    public void setNavBarTypeByInsets(int r1) {
        setNavBarTypeViaInsets(Integer.valueOf(r1));
    }

    public final void setNavBarTypeViaInsets(@Nullable Integer r2) {
        if (Intrinsics.c(this.G0, r2) == true) goto L6;
        this.G0 = r2;
        w3.a.a(r2);
        return;
    }

    public final void setNavBarTypeViaSettings(@Nullable Integer r1) {
        this.F0 = r1;
    }

    @UiThread
    public final void setOrientationProperties(@NotNull xa r4) {
        Intrinsics.checkNotNullParameter(r4, "orientationProperties");
        l5 r0 = this.j;
        if (r0 == null) goto L6;
        String r1 = P0;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r0.c(r1, Intrinsics.o("setOrientationProperties ", this));
    L6:
        this.u0 = r4;
        D();
    }

    public final void setOriginalRenderView(@Nullable ub r1) {
        this.l = r1;
    }

    public final void setPlacementId(long r1) {
        this.Q = r1;
    }

    public final void setPreloadView(boolean r1) {
        this.b0 = r1;
    }

    public void setReferenceContainer(@Nullable com.inmobi.media.i r1) {
        this.a0 = r1;
    }

    public final void setRenderViewEventListener(@Nullable wb r4) {
        l5 r0 = this.j;
        if (r0 == null) goto L6;
        String r1 = P0;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r0.a(r1, Intrinsics.o("setRenderViewEventListener ", this));
    L6:
        this.o = r4;
    }

    public final void setResizeProperties(@Nullable fc r1) {
        this.x = r1;
    }

    public final void setScrollable(boolean r4) {
        l5 r0 = this.j;
        if (r0 == null) goto L6;
        String r1 = P0;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r0.a(r1, Intrinsics.o("setScrollable ", this));
    L6:
        setScrollContainer(r4);
        setVerticalScrollBarEnabled(r4);
        setHorizontalScrollBarEnabled(r4);
    }

    public void setTelemetryManagerMap(@Nullable Map<String, p0> r1) {
        this.y0 = r1;
    }

    public final void setUseCustomClose(boolean r5) {
        l5 r0 = this.j;
        if (r0 == null) goto L6;
        String r1 = P0;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r0.c(r1, "setUseCustomClose " + this + ' ' + r5);
    L6:
        this.C = r5;
    }

    public void setViewTouchTimestamp(long r1) {
        this.g = r1;
    }

    public final void setWatermark(@NotNull final WatermarkData r4) {
        Intrinsics.checkNotNullParameter(r4, "watermarkData");
        if (getAdConfig().getWatermarkEnabled() == false) goto L5;
        final byte[] r0 = Base64.decode(r4.getWatermarkBase64EncodedString(), 0);
        Intrinsics.checkNotNullExpressionValue(r0, "decode(watermarkData.wat…roid.util.Base64.DEFAULT)");
        getViewTreeObserver().addOnGlobalLayoutListener(new gl(this, r0, r4));
        return;
    L5:
        l5 r5 = this.j;
        if (r5 == null) goto L11;
        String r1 = P0;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r5.a(r1, "Watermark disabled from config. ignoring...");
        return;
    }

    @Override // android.webkit.WebView
    public void stopLoading() {
        l5 r0 = this.j;
        if (r0 == null) goto L7;
        String r1 = P0;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r0.c(r1, Intrinsics.o("stopLoading ", this));
    L7:
        if (this.I.get() == true) goto L10;
        super.stopLoading();
        return;
    }

    public final void t() {
        l5 r0 = this.j;
        if (r0 == null) goto L6;
        String r1 = P0;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r0.c(r1, Intrinsics.o("resetLayout ", this));
    L6:
        setVisibility(0);
        requestLayout();
    }

    @NotNull
    public final c7 u() {
        c7 r0 = this.i;
        if (r0 != null) goto L52;
        xb r1 = this.h;
        if (r1 == null) goto L9;
        x r2 = r1.a;
        if (r2 == null) goto L9;
        long r3 = r2.l();
    L10:
        long r4 = r3;
        xb r5 = this.h;
        if (r5 == null) goto L20;
        x r6 = r5.a;
        if (r6 == null) goto L20;
        String r7 = r6.m();
        if (r7 == null) goto L20;
        String r8 = r7;
    L22:
        xb r9 = this.h;
        if (r9 == null) goto L30;
        x r10 = r9.a;
        if (r10 == null) goto L30;
        String r11 = r10.b();
        if (r11 == null) goto L30;
        String r12 = r11;
    L32:
        xb r13 = this.h;
        if (r13 == null) goto L37;
        String r14 = r13.b;
        if (r14 == null) goto L37;
    L38:
        if (r13 == null) goto L42;
        String r15 = r13.e;
        if (r15 == null) goto L42;
    L43:
        if (r13 == null) goto L47;
        String r16 = r13.c;
        if (r16 == null) goto L47;
    L48:
        if (r13 != null) goto L50;
        boolean r17 = false;
    L51:
        String r18 = r8;
        String r19 = r12;
        String r20 = r14;
        String r21 = r15;
        String r22 = r16;
        boolean r23 = r17;
        r0 = new c7(r4, r18, r19, r20, r21, r22, r23, System.currentTimeMillis());
        goto L52
    L50:
        r17 = r13.f;
    L47:
        r16 = "";
    L42:
        r15 = "";
    L37:
        r14 = "";
    L30:
        r12 = "";
    L20:
        r8 = "";
    L9:
        r3 = 0;
    L52:
        return r0;
    }

    public final void v() {
        l5 r0 = this.j;
        if (r0 == null) goto L6;
        String r1 = P0;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r0.a(r1, Intrinsics.o("setCurrentPosition ", this));
    L6:
        this.z = new JSONObject();
        int[] r2 = new int[2];
        getLocationOnScreen(r2);
        JSONObject r3 = this.z;     // Catch: JSONException -> L31
        if (r3 == null) goto L11;
        r3.put("x", w3.b(r2[0]));     // Catch: JSONException -> L31
    L11:
        JSONObject r4 = this.z;     // Catch: JSONException -> L31
        if (r4 == null) goto L15;
        r4.put("y", w3.b(r2[1]));     // Catch: JSONException -> L31
    L15:
        int r5 = w3.b(getWidth());     // Catch: JSONException -> L31
        int r6 = w3.b(getHeight());     // Catch: JSONException -> L31
        JSONObject r7 = this.z;     // Catch: JSONException -> L31
        if (r7 == null) goto L19;
        r7.put("width", r5);     // Catch: JSONException -> L31
    L19:
        JSONObject r8 = this.z;     // Catch: JSONException -> L31
        if (r8 == null) goto L23;
        r8.put("height", r6);     // Catch: JSONException -> L31
    L23:
        Object r9 = this.K;
        monitor-enter(r9);
        this.B = false;     // Catch: Throwable -> L28
        getCurrentPositionMonitor().notifyAll();     // Catch: Throwable -> L28
        Unit r10 = Unit.a;     // Catch: Throwable -> L28
        monitor-exit(r9);
        return;
    L28:
        th = move-exception;
        throw th;
    }

    public final void w() {
        l5 r0 = this.j;
        if (r0 == null) goto L6;
        String r1 = P0;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r0.a(r1, Intrinsics.o("setDefaultPosition ", this));
    L6:
        int[] r2 = new int[2];
        this.y = new JSONObject();
        ViewGroup r3 = null;
        if (this.n != null) goto L13;
        ViewParent r4 = getParent();
        if ((r4 instanceof ViewGroup) == false) goto L11;
        ViewGroup r5 = (ViewGroup) r4;
    L12:
        this.n = new WeakReference(r5);
        goto L13
    L11:
        r5 = null;
    L13:
        WeakReference<ViewGroup> r6 = this.n;
        if (r6 == null) goto L81;
        r3 = r6.get();
    L81:
        if (r3 == null) goto L56;
        WeakReference<ViewGroup> r7 = this.n;
        if (r7 == null) goto L26;
        ViewGroup r8 = r7.get();
        if (r8 == null) goto L26;
        r8.getLocationOnScreen(r2);
    L26:
        JSONObject r9 = this.y;     // Catch: JSONException -> L80
        if (r9 == null) goto L30;
        r9.put("x", w3.b(r2[0]));     // Catch: JSONException -> L80
    L30:
        JSONObject r10 = this.y;     // Catch: JSONException -> L80
        if (r10 == null) goto L34;
        r10.put("y", w3.b(r2[1]));     // Catch: JSONException -> L80
    L34:
        WeakReference<ViewGroup> r11 = this.n;     // Catch: JSONException -> L80
        if (r11 == null) goto L39;
        ViewGroup r12 = r11.get();     // Catch: JSONException -> L80
        if (r12 == null) goto L39;
        int r13 = r12.getWidth();     // Catch: JSONException -> L80
    L41:
        int r14 = w3.b(r13);     // Catch: JSONException -> L80
        WeakReference<ViewGroup> r15 = this.n;     // Catch: JSONException -> L80
        if (r15 == null) goto L46;
        ViewGroup r16 = r15.get();     // Catch: JSONException -> L80
        if (r16 == null) goto L46;
        int r17 = r16.getHeight();     // Catch: JSONException -> L80
    L48:
        int r18 = w3.b(r17);     // Catch: JSONException -> L80
        JSONObject r19 = this.y;     // Catch: JSONException -> L80
        if (r19 == null) goto L52;
        r19.put("width", r14);     // Catch: JSONException -> L80
    L52:
        JSONObject r20 = this.y;     // Catch: JSONException -> L80
        if (r20 == null) goto L72;
        r20.put("height", r18);     // Catch: JSONException -> L80
    L46:
        r17 = 0;
    L39:
        r13 = 0;
        goto L41
    L56:
        JSONObject r21 = this.y;     // Catch: JSONException -> L80
        if (r21 == null) goto L60;
        r21.put("x", 0);     // Catch: JSONException -> L80
    L60:
        JSONObject r22 = this.y;     // Catch: JSONException -> L80
        if (r22 == null) goto L64;
        r22.put("y", 0);     // Catch: JSONException -> L80
    L64:
        JSONObject r23 = this.y;     // Catch: JSONException -> L80
        if (r23 == null) goto L68;
        r23.put("width", 0);     // Catch: JSONException -> L80
    L68:
        JSONObject r24 = this.y;     // Catch: JSONException -> L80
        if (r24 == null) goto L72;
        r24.put("height", 0);     // Catch: JSONException -> L80
    L72:
        Object r25 = this.f848J;
        monitor-enter(r25);
        this.A = false;     // Catch: Throwable -> L77
        getDefaultPositionMonitor().notifyAll();     // Catch: Throwable -> L77
        Unit r26 = Unit.a;     // Catch: Throwable -> L77
        monitor-exit(r25);
        return;
    L77:
        th = move-exception;
        throw th;
    }

    public final void x() {
        l5 r0 = this.j;
        if (r0 == null) goto L6;
        String r1 = P0;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r0.c(r1, Intrinsics.o("setFallbackImpressionMinPercentageViewed ", this));
    L6:
        AdConfig r2 = null;
        if (Intrinsics.c("video", this.t0) == false) goto L14;
        AdConfig r3 = this.t;
        if (r3 != null) goto L11;
        Intrinsics.x("mAdConfig");
    L12:
        int r4 = r2.getViewability().getVideoImpressionMinPercentageViewed();
    L30:
        this.m0 = r4;
        return;
    L11:
        r2 = r3;
        goto L12
    L14:
        if (Intrinsics.c("audio", this.t0) == true) goto L16;
        AdConfig r5 = this.t;
        if (r5 != null) goto L28;
    L27:
        Intrinsics.x("mAdConfig");
    L29:
        r4 = r2.getViewability().getWebImpressionMinPercentageViewed();
    L28:
        r2 = r5;
        goto L29
    L16:
        if (Intrinsics.c("audio", getAdType()) == false) goto L22;
        AdConfig r6 = this.t;
        if (r6 != null) goto L20;
        Intrinsics.x("mAdConfig");
    L21:
        r4 = r2.getViewability().getAudioImpressionMinPercentageViewed();
        goto L30
    L20:
        r2 = r6;
        goto L21
    L22:
        r5 = this.t;
        if (r5 != null) goto L28;
        goto L28
    }

    public final void y() {
        AdConfig r1 = null;
        if (Intrinsics.c("video", this.t0) == false) goto L10;
        AdConfig r0 = this.t;
        if (r0 != null) goto L7;
        Intrinsics.x("mAdConfig");
    L8:
        int r2 = r1.getViewability().getVideoImpressionMinTimeViewed();
    L26:
        this.l0 = r2;
        return;
    L7:
        r1 = r0;
        goto L8
    L10:
        if (Intrinsics.c("audio", this.t0) == true) goto L12;
        AdConfig r3 = this.t;
        if (r3 != null) goto L24;
    L23:
        Intrinsics.x("mAdConfig");
    L25:
        r2 = r1.getViewability().getWebImpressionMinTimeViewed();
    L24:
        r1 = r3;
        goto L25
    L12:
        if (Intrinsics.c("audio", getAdType()) == false) goto L18;
        AdConfig r4 = this.t;
        if (r4 != null) goto L16;
        Intrinsics.x("mAdConfig");
    L17:
        r2 = r1.getViewability().getAudioImpressionMinTimeViewed();
        goto L26
    L16:
        r1 = r4;
        goto L17
    L18:
        r3 = this.t;
        if (r3 != null) goto L24;
        goto L24
    }

    public final void z() {
        l5 r0 = this.j;
        if (r0 == null) goto L6;
        String r1 = P0;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r0.c(r1, Intrinsics.o("setFallbackImpressionParams ", this));
    L6:
        y();
        x();
        A();
    }
}
