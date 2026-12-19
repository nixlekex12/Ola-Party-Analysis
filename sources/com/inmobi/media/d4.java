package com.inmobi.media;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.SystemClock;
import android.view.MotionEvent;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.inmobi.commons.core.configs.AdConfig;
import java.util.HashMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class d4 extends x1 implements qb {
    public long b;

    @NotNull
    public final String c;

    @NotNull
    public final String d;

    @NotNull
    public final String e;

    @Nullable
    public final l5 f;
    public c4 g;
    public final String h;

    @NotNull
    public final AdConfig.RenderingConfig i;

    @NotNull
    public final kotlin.j j;

    @Nullable
    public c7 k;

    public static final class a extends Lambda implements Function0<AdConfig> {
        public static final a a = null;

        static {
            a = new a();
        }

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public AdConfig invoke() {
            return (AdConfig) u2.a.a("ads", vc.b(), null);
        }
    }

    public d4(@NotNull Context r2, long r3, @NotNull String r5, @NotNull String r6, @NotNull String r7, @Nullable l5 r8) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r5, "placementType");
        Intrinsics.checkNotNullParameter(r6, "impressionId");
        Intrinsics.checkNotNullParameter(r7, "creativeId");
        super(r2);
        this.b = r3;
        this.c = r5;
        this.d = r6;
        this.e = r7;
        this.f = r8;
        this.h = d4.class.getSimpleName();
        this.i = ((AdConfig) u2.a.a("ads", vc.b(), null)).getRendering();
        this.j = kotlin.k.b(a.a);
        i();
        j();
    }

    private final AdConfig getAdConfig() {
        return (AdConfig) this.j.getValue();
    }

    @Override // com.inmobi.media.qb
    public void a(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "triggerApi");
        HashMap r0 = new HashMap();
        r0.put("creativeId", this.e);
        r0.put("trigger", r4);
        r0.put("impressionId", this.d);
        r0.put("adType", this.c);
        fd.a("BlockAutoRedirection", r0, null, 4);
    }

    @Override // com.inmobi.media.qb
    public boolean d() {
        Intrinsics.checkNotNullExpressionValue(this.h, "TAG");
        if (getViewTouchTimestamp() != (-1)) goto L5;
    L7:
        boolean r0 = false;
    L9:
        if (this.i.getAutoRedirectionEnforcement() == false) goto L14;
        if (r0 == true) goto L15;
        return false;
    L15:
        return true;
    L14:
        return true;
    L5:
        if ((SystemClock.elapsedRealtime() - getViewTouchTimestamp()) >= this.i.getUserTouchResetTime()) goto L7;
        r0 = true;
        goto L9
    }

    @Nullable
    public final c7 getLandingPageTelemetryMetaData() {
        return this.k;
    }

    @Override // com.inmobi.media.qb
    public long getViewTouchTimestamp() {
        return this.b;
    }

    @Override // com.inmobi.media.x1
    @NotNull
    public x6 h() {
        y6 r2 = new y6(true, "DEFAULT", getAdConfig().isCCTEnabled());
        Context r1 = getContext();
        l5 r7 = this.f;
        c7 r6 = this.k;
        Intrinsics.checkNotNullExpressionValue(r1, "context");
        return new x6(r1, r2, null, null, this, r6, r7);
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    public final void i() {
        setImportantForAccessibility(2);
        getSettings().setJavaScriptEnabled(true);
        setVerticalScrollBarEnabled(false);
        setHorizontalScrollBarEnabled(false);
        getSettings().setMediaPlaybackRequiresUserGesture(false);
    }

    public final void j() {
        c4 r3 = null;
        AdConfig r0 = (AdConfig) u2.a.a("ads", vc.b(), null);
        c4 r1 = new c4(this.f);
        this.g = r1;
        r1.b = r0.getRendering().getOtherNetworkLoadsLimit();
        c4 r2 = this.g;
        if (r2 != null) goto L5;
        Intrinsics.x("embeddedBrowserViewClient");
    L6:
        setWebViewClient(r3);
        return;
    L5:
        r3 = r2;
        goto L6
    }

    @Override // android.webkit.WebView
    public void loadData(@NotNull String r2, @Nullable String r3, @Nullable String r4) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        super.loadData(r2, r3, r4);
        c4 r5 = this.g;
        if (r5 != null) goto L5;
        Intrinsics.x("embeddedBrowserViewClient");
        r5 = null;
    L5:
        r5.d = true;
    }

    @Override // android.webkit.WebView
    public void loadUrl(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.URL);
        super.loadUrl(r2);
        c4 r3 = this.g;
        if (r3 != null) goto L5;
        Intrinsics.x("embeddedBrowserViewClient");
        r3 = null;
    L5:
        r3.d = true;
    }

    @Override // android.webkit.WebView, android.view.View
    public boolean onTouchEvent(@Nullable MotionEvent r3) {
        setViewTouchTimestamp(SystemClock.elapsedRealtime());
        return super.onTouchEvent(r3);
    }

    public final void setLandingPageTelemetryMetaData(@Nullable c7 r1) {
        this.k = r1;
    }

    public void setViewTouchTimestamp(long r1) {
        this.b = r1;
    }
}
