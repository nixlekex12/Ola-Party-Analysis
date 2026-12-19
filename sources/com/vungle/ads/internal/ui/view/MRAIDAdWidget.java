package com.vungle.ads.internal.ui.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.RelativeLayout;
import androidx.annotation.VisibleForTesting;
import androidx.webkit.internal.r;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.vungle.ads.internal.util.j;
import com.vungle.ads.internal.util.o;
import com.vungle.ads.internal.util.t;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class MRAIDAdWidget extends RelativeLayout {

    @NotNull
    public static final b Companion = null;

    @Nullable
    private a closeDelegate;

    @Nullable
    private d onViewTouchListener;

    @Nullable
    private e orientationDelegate;

    @NotNull
    private final WebView webView;

    @Metadata
    @Retention(RetentionPolicy.RUNTIME)
    public @interface AdStopReason {

        @NotNull
        public static final a Companion = null;

        @Metadata
        public static final class a {
            static final /* synthetic */ a $$INSTANCE = null;

            static {
                $$INSTANCE = new a();
            }

            private a() {
            }
        }

        static {
            Companion = a.$$INSTANCE;
        }
    }

    @Metadata
    public interface a {
        void close();
    }

    @Metadata
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker r1) {
            this();
        }
    }

    @Metadata
    private static final class c implements Runnable {

        @NotNull
        private final WebView webView;

        public c(@NotNull WebView r2) {
            Intrinsics.checkNotNullParameter(r2, "webView");
            this.webView = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.webView.stopLoading();     // Catch: Throwable -> L7
            if (Build.VERSION.SDK_INT < 29) goto L5;
            r.a(this.webView, null);     // Catch: Throwable -> L7
        L5:
            this.webView.loadData("", null, null);     // Catch: Throwable -> L7
            this.webView.destroy();     // Catch: Throwable -> L7
            return;
        }
    }

    @Metadata
    public interface d {
        boolean onTouch(@Nullable MotionEvent r1);
    }

    @Metadata
    public interface e {
        void setOrientation(int r1);
    }

    static {
        Companion = new b(null);
    }

    public MRAIDAdWidget(@NotNull Context r3) throws InstantiationException {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3);
        ViewGroup.LayoutParams r0 = new RelativeLayout.LayoutParams(-1, -1);
        setLayoutParams(r0);
        WebView r4 = t.INSTANCE.getWebView(r3);
        this.webView = r4;
        r4.setLayoutParams(r0);
        r4.setTag("VungleWebView");
        addView(r4, r0);
        bindListeners();
        prepare();
    }

    public static /* synthetic */ boolean a(MRAIDAdWidget r0, View r1, MotionEvent r2) {
        return m152bindListeners$lambda0(r0, r1, r2);
    }

    private final void applyDefault(WebView r4) {
        WebSettings r0 = r4.getSettings();
        Intrinsics.checkNotNullExpressionValue(r0, "webView.settings");
        r0.setBuiltInZoomControls(false);
        r0.setJavaScriptEnabled(true);
        r0.setLoadWithOverviewMode(true);
        r0.setSaveFormData(true);
        r0.setUseWideViewPort(false);
        r0.setAllowFileAccess(true);
        r0.setAllowFileAccessFromFileURLs(true);
        r0.setAllowUniversalAccessFromFileURLs(true);
        r4.setVisibility(4);
        r0.setMediaPlaybackRequiresUserGesture(false);
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private final void bindListeners() {
        this.webView.setOnTouchListener(new com.vungle.ads.internal.ui.view.a(this));
    }

    /* JADX INFO: renamed from: bindListeners$lambda-0, reason: not valid java name */
    private static final boolean m152bindListeners$lambda0(MRAIDAdWidget r0, View r1, MotionEvent r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        d r3 = r0.onViewTouchListener;
        if (r3 != null) goto L7;
        return false;
    L7:
        return r3.onTouch(r2);
    }

    @VisibleForTesting
    public static /* synthetic */ void getCloseDelegate$vungle_ads_release$annotations() {
    }

    @VisibleForTesting
    public static /* synthetic */ void getOnViewTouchListener$vungle_ads_release$annotations() {
    }

    @VisibleForTesting
    public static /* synthetic */ void getOrientationDelegate$vungle_ads_release$annotations() {
    }

    private final void prepare() {
        WebView r0 = this.webView;
        r0.setLayerType(2, null);
        r0.setBackgroundColor(0);
        r0.getSettings().setMediaPlaybackRequiresUserGesture(false);
        r0.setVisibility(8);
    }

    public final void close() {
        a r0 = this.closeDelegate;
        if (r0 == null) goto L6;
        r0.close();
        return;
    }

    public final void destroyWebView(long r5) {
        WebView r0 = this.webView;
        r0.setWebChromeClient(null);
        removeAllViews();
        if (r5 > 0) goto L5;
        new c(r0).run();
        return;
    L5:
        new j().schedule(new c(r0), r5);
    }

    @Nullable
    public final a getCloseDelegate$vungle_ads_release() {
        return this.closeDelegate;
    }

    @Nullable
    public final d getOnViewTouchListener$vungle_ads_release() {
        return this.onViewTouchListener;
    }

    @Nullable
    public final e getOrientationDelegate$vungle_ads_release() {
        return this.orientationDelegate;
    }

    @Nullable
    public final String getUrl() {
        return this.webView.getUrl();
    }

    public final void linkWebView(@NotNull WebViewClient r2) {
        Intrinsics.checkNotNullParameter(r2, "vngWebViewClient");
        WebView r0 = this.webView;
        applyDefault(r0);
        r0.setWebViewClient(r2);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        ViewGroup.LayoutParams r0 = getLayoutParams();
        if (r0 == null) goto L5;
        r0.height = -1;
        r0.width = -1;
    L5:
        ViewGroup.LayoutParams r1 = this.webView.getLayoutParams();
        if (r1 == null) goto L9;
        r1.height = -1;
        r1.width = -1;
        return;
    }

    public final void pauseWeb() {
        this.webView.onPause();
    }

    public final void resumeWeb() {
        this.webView.onResume();
    }

    public final void setCloseDelegate(@NotNull a r2) {
        Intrinsics.checkNotNullParameter(r2, "closeDelegate");
        this.closeDelegate = r2;
    }

    public final void setCloseDelegate$vungle_ads_release(@Nullable a r1) {
        this.closeDelegate = r1;
    }

    public final void setOnViewTouchListener(@Nullable d r1) {
        this.onViewTouchListener = r1;
    }

    public final void setOnViewTouchListener$vungle_ads_release(@Nullable d r1) {
        this.onViewTouchListener = r1;
    }

    public final void setOrientation(int r2) {
        e r0 = this.orientationDelegate;
        if (r0 == null) goto L6;
        r0.setOrientation(r2);
        return;
    }

    public final void setOrientationDelegate(@Nullable e r1) {
        this.orientationDelegate = r1;
    }

    public final void setOrientationDelegate$vungle_ads_release(@Nullable e r1) {
        this.orientationDelegate = r1;
    }

    public final void showWebsite(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.URL);
        o.Companion.d("MRAIDAdWidget", "loadUrl: " + r4);
        WebView r0 = this.webView;
        r0.setVisibility(0);
        r0.loadUrl(r4);
    }
}
