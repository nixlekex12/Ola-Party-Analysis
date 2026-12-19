package com.hiyo.webviewx.internal.robust;

import android.graphics.Bitmap;
import android.os.Build;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.applovin.impl.adview.f0;
import com.applovin.impl.sdk.d2;
import com.hiyo.webviewx.b;
import com.hiyo.webviewx.internal.report.event.RenderProcessGoneEvent;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class a implements com.hiyo.webviewx.internal.wrapper.a.b {

    @NotNull
    private static final C0527a e = null;

    @NotNull
    private final Function0<Unit> a;
    private final boolean b;

    @NotNull
    private final b.i c;

    @NotNull
    private final b.f d;

    /* JADX INFO: renamed from: com.hiyo.webviewx.internal.robust.a$a, reason: collision with other inner class name */
    @Metadata
    private static final class C0527a {
        private C0527a() {
        }

        public /* synthetic */ C0527a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        e = new C0527a(null);
    }

    public a(@NotNull b r2, @NotNull Function0<Unit> r3) {
        Intrinsics.checkNotNullParameter(r2, "config");
        Intrinsics.checkNotNullParameter(r3, "callback");
        this.a = r3;
        this.b = r2.d();
        b.i r4 = r2.i();
        this.c = r4;
        this.d = com.hiyo.webviewx.internal.report.a.a.a(r2.f(), r4);
    }

    @Override // com.hiyo.webviewx.internal.wrapper.a.b
    public boolean a(@Nullable WebView r6, @Nullable RenderProcessGoneDetail r7) {
        new RenderProcessGoneEvent(r6).c(this.d);
        if (Build.VERSION.SDK_INT < 26) goto L12;
        b.i r0 = this.c;
        StringBuilder r2 = new StringBuilder();
        r2.append("onRenderProcessGone: didCrash = ");
        Integer r3 = null;
        if (r7 == null) goto L7;
        Boolean r4 = Boolean.valueOf(f0.a(r7));
    L8:
        r2.append(r4);
        r2.append(", rendererPriorityAtExit = ");
        if (r7 == null) goto L11;
        r3 = Integer.valueOf(d2.a(r7));
    L11:
        r2.append(r3);
        r2.append(", enable = ");
        r2.append(this.b);
        r0.info("WebViewX.RoManager", r2.toString());
    L14:
        if (this.b == true) goto L17;
        return false;
    L17:
        if (r6 == null) goto L19;
        r6.destroy();
    L19:
        this.a.invoke();
        return true;
    L7:
        r4 = null;
        goto L8
    L12:
        this.c.info("WebViewX.RoManager", "onRenderProcessGone: enable = " + this.b);
        goto L14
    }

    @Override // com.hiyo.webviewx.internal.wrapper.a.b
    @NotNull
    public WebResourceResponse b(@Nullable WebView r1, @Nullable WebResourceRequest r2, @NotNull WebResourceResponse r3) {
        return com.hiyo.webviewx.internal.wrapper.a.b.C0529a.a(this, r1, r2, r3);
    }

    @Override // com.hiyo.webviewx.internal.wrapper.a.b
    public void c(@Nullable WebView r1, @Nullable WebResourceRequest r2, @Nullable WebResourceError r3) {
        com.hiyo.webviewx.internal.wrapper.a.b.C0529a.d(this, r1, r2, r3);
    }

    @Override // com.hiyo.webviewx.internal.wrapper.a.b
    public void onPageFinished(@Nullable WebView r1, @Nullable String r2) {
        com.hiyo.webviewx.internal.wrapper.a.b.C0529a.b(this, r1, r2);
    }

    @Override // com.hiyo.webviewx.internal.wrapper.a.b
    public void onPageStarted(@Nullable WebView r1, @Nullable String r2, @Nullable Bitmap r3) {
        com.hiyo.webviewx.internal.wrapper.a.b.C0529a.c(this, r1, r2, r3);
    }

    @Override // com.hiyo.webviewx.internal.wrapper.a.b
    public void onReceivedHttpError(@Nullable WebView r1, @Nullable WebResourceRequest r2, @Nullable WebResourceResponse r3) {
        com.hiyo.webviewx.internal.wrapper.a.b.C0529a.e(this, r1, r2, r3);
    }

    @Override // com.hiyo.webviewx.internal.wrapper.a.b
    @Nullable
    public WebResourceResponse shouldInterceptRequest(@Nullable WebView r1, @Nullable WebResourceRequest r2) {
        return com.hiyo.webviewx.internal.wrapper.a.b.C0529a.g(this, r1, r2);
    }
}
