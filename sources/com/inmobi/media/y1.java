package com.inmobi.media;

import android.annotation.TargetApi;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.annotation.RequiresApi;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.vungle.ads.internal.protos.Sdk$SDKMetric;
import java.net.URLDecoder;
import java.util.LinkedHashMap;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public class y1 extends WebViewClient {

    @Nullable
    public final l5 a;
    public int b;
    public boolean c;
    public boolean d;

    @NotNull
    public AtomicBoolean e;

    public y1(@Nullable l5 r2) {
        this.a = r2;
        this.b = -1;
        this.e = new AtomicBoolean(false);
    }

    public static final void a(y1 r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.e.set(false);
    }

    public final void a(@NotNull View r4) {
        Intrinsics.checkNotNullParameter(r4, "view");
        this.e.set(true);
        r4.postDelayed(new mm(this), 1000);
    }

    public final void a(WebView r4) {
        int r0 = this.b;
        if ((-1) == r0) goto L24;
        if (r0 <= 0) goto L7;
        this.b = r0 - 1;
        return;
    L7:
        if (this.c == true) goto L26;
        new Handler(Looper.getMainLooper()).post(new z9(r4));
        this.c = true;
        if ((r4 instanceof ub) == false) goto L27;
        ub r5 = (ub) r4;
        l5 r1 = r5.j;
        if (r1 == null) goto L14;
        String r2 = ub.P0;
        Intrinsics.checkNotNullExpressionValue(r2, "TAG");
        r1.c(r2, Intrinsics.o("sendTelemetryEventForNetworkLoad ", r5));
    L14:
        LinkedHashMap r3 = new LinkedHashMap();
        String r6 = r5.getCreativeId();
        if (r6 == null) goto L18;
        r3.put("creativeId", r6);
    L18:
        String r7 = r5.getImpressionId();
        if (r7 == null) goto L22;
        r3.put("impressionId", r7);
    L22:
        r5.a("NetworkLoadLimitExceeded", r3);
        return;
    L27:
        return;
    L26:
        return;
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(@Nullable WebView r2, @Nullable String r3) {
        if (this.d == false) goto L8;
        this.d = false;
        if (r2 == null) goto L8;
        r2.clearHistory();
    L8:
        super.onPageFinished(r2, r3);
    }

    @Override // android.webkit.WebViewClient
    @TargetApi(Sdk$SDKMetric.SDKMetricType.AD_EXPIRED_BEFORE_PLAY_VALUE)
    public void onReceivedError(@NotNull WebView r1, int r2, @NotNull String r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r1, "view");
        Intrinsics.checkNotNullParameter(r3, "description");
        Intrinsics.checkNotNullParameter(r4, "failingUrl");
    }

    @Override // android.webkit.WebViewClient
    @TargetApi(23)
    public void onReceivedError(@NotNull WebView r2, @NotNull WebResourceRequest r3, @NotNull WebResourceError r4) {
        Intrinsics.checkNotNullParameter(r2, "view");
        Intrinsics.checkNotNullParameter(r3, "request");
        Intrinsics.checkNotNullParameter(r4, "error");
        com.applovin.impl.adview.g0.a(r4);
        Objects.toString(com.applovin.impl.adview.h0.a(r4));
        Objects.toString(r3.getUrl());
    }

    @Override // android.webkit.WebViewClient
    public boolean onRenderProcessGone(@NotNull WebView r3, @NotNull RenderProcessGoneDetail r4) {
        Intrinsics.checkNotNullParameter(r3, "view");
        Intrinsics.checkNotNullParameter(r4, "detail");
        if (Build.VERSION.SDK_INT >= 26) goto L6;
        return false;
    L6:
        p7.a((byte) 1, "BaseWebViewClient", "WebView crash detected, destroying ad");
        r3.destroy();
        return true;
    }

    @Override // android.webkit.WebViewClient
    @RequiresApi
    @Nullable
    public WebResourceResponse shouldInterceptRequest(@NotNull WebView r8, @NotNull WebResourceRequest r9) {
        Intrinsics.checkNotNullParameter(r8, "view");
        Intrinsics.checkNotNullParameter(r9, "request");
        a(r8);
        l5 r1 = this.a;
        Intrinsics.checkNotNullParameter(r9, "request");
        Intrinsics.checkNotNullParameter(r9, "<this>");
        WebResourceResponse r2 = null;
        if (kotlin.text.h.z("GET", r9.getMethod(), true) == false) goto L22;
        String r0 = r9.getUrl().toString();
        Intrinsics.checkNotNullExpressionValue(r0, "request.url.toString()");
        Intrinsics.checkNotNullParameter(r0, "urlRaw");
        if (r1 == null) goto L25;
        r1.a("IMResourceCacheManager", Intrinsics.o("shouldInterceptRequest ", r0));
    L25:
        if (r0 == null) goto L12;
        String r3 = URLDecoder.decode(kotlin.text.h.f1(r0).toString(), "UTF-8");     // Catch: Exception -> L13
    L14:
        if (r3 == null) goto L22;
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.URL);
        if (kotlin.text.h.U(r3, "inmobicache=true", false, 2, null) == true) goto L21;
        if (r1 == null) goto L22;
        r1.c("IMResourceCacheManager", Intrinsics.o("Cache is not enabled for URL: ", r3));
        goto L22
    L21:
        r2 = hf.a.a(r3, r1);
        goto L22
    L12:
        throw new NullPointerException("null cannot be cast to non-null type kotlin.CharSequence");     // Catch: Exception -> L13
    L13:
        r3 = null;
    L22:
        if (r2 == null) goto L24;
        return r2;
    L24:
        return super.shouldInterceptRequest(r8, r9);
    }

    @Override // android.webkit.WebViewClient
    @Deprecated
    @Nullable
    public WebResourceResponse shouldInterceptRequest(@NotNull WebView r8, @NotNull String r9) {
        Intrinsics.checkNotNullParameter(r8, "view");
        Intrinsics.checkNotNullParameter(r9, RemoteMessageConst.Notification.URL);
        l5 r1 = this.a;
        Intrinsics.checkNotNullParameter(r9, "urlRaw");
        if (r1 == null) goto L6;
        r1.a("IMResourceCacheManager", Intrinsics.o("shouldInterceptRequest ", r9));
    L6:
        WebResourceResponse r3 = null;
        if (r9 == null) goto L10;
        String r4 = URLDecoder.decode(kotlin.text.h.f1(r9).toString(), "UTF-8");     // Catch: Exception -> L11
    L12:
        if (r4 == null) goto L20;
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.URL);
        if (kotlin.text.h.U(r4, "inmobicache=true", false, 2, null) == true) goto L19;
        if (r1 == null) goto L20;
        r1.c("IMResourceCacheManager", Intrinsics.o("Cache is not enabled for URL: ", r4));
        goto L20
    L19:
        r3 = hf.a.a(r4, r1);
    L20:
        if (r3 == null) goto L22;
        return r3;
    L22:
        return super.shouldInterceptRequest(r8, r9);
    L10:
        throw new NullPointerException("null cannot be cast to non-null type kotlin.CharSequence");     // Catch: Exception -> L11
    L11:
        r4 = null;
        goto L12
    }
}
