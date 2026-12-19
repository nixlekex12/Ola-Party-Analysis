package com.hiyo.webviewx.internal.reuse;

import android.content.Context;
import android.webkit.WebView;
import com.hiyo.webviewx.WebViewX;
import com.hiyo.webviewx.b;
import com.hiyo.webviewx.internal.e;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class WebViewReuseManager {

    @NotNull
    private static final a f = null;

    @NotNull
    private final Context a;

    @NotNull
    private final b.j b;

    @NotNull
    private final b.i c;

    @NotNull
    private final Set<WebViewX> d;
    private int e;

    @Metadata
    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        f = new a(null);
    }

    public WebViewReuseManager(@NotNull b r2) {
        Intrinsics.checkNotNullParameter(r2, "config");
        this.a = r2.a();
        b.j r0 = r2.l();
        this.b = r0;
        this.c = r2.i();
        this.d = new LinkedHashSet();
        this.e = r0.b();
    }

    private final boolean b(WebViewX r3) {
        if (r3.isDestroy() == false) goto L6;
        return false;
    L6:
        r3.o();
        r3.k();
        e r0 = e.a;
        r0.e(r3, WebViewReuseManager$cleanUp$1.INSTANCE);
        r0.g(r3, WebViewReuseManager$cleanUp$2.INSTANCE);
        return true;
    }

    public final int a() {
        Set<WebViewX> r0 = this.d;
        monitor-enter(r0);
        int r1 = this.d.size();     // Catch: Throwable -> L7
        monitor-exit(r0);
        return r1;
    L7:
        th = move-exception;
        throw th;
    }

    @NotNull
    public final WebViewX c() {
        Set<WebViewX> r0 = this.d;
        monitor-enter(r0);
        WebViewX r1 = (WebViewX) r.i0(this.d);     // Catch: Throwable -> L12
        if (r1 == null) goto L8;
        this.d.remove(r1);     // Catch: Throwable -> L12
        r1.l();     // Catch: Throwable -> L12
        b.i r2 = this.c;     // Catch: Throwable -> L12
        String r3 = "WebViewX.RManager";
        String r4 = "obtain from cache: reusesCount = " + r1.n();     // Catch: Throwable -> L12
    L7:
        r2.info(r3, r4);     // Catch: Throwable -> L12
        monitor-exit(r0);
        return r1;
    L8:
        r1 = new WebViewX(this.a, null, 2, null);     // Catch: Throwable -> L12
        r2 = this.c;     // Catch: Throwable -> L12
        r3 = "WebViewX.RManager";
        r4 = "obtain from new";
    L12:
        th = move-exception;
        throw th;
    }

    public final void d(int r5) {
        Set<WebViewX> r0 = this.d;
        monitor-enter(r0);
        int r1 = 0;
    L5:
        if (r1 >= r5) goto L11;
    L14:
        th = move-exception;
        throw th;
    L7:
        if (this.d.isEmpty() == true) goto L8;
        WebViewX r2 = (WebViewX) r.g0(this.d);     // Catch: Throwable -> L14
        this.d.remove(r2);     // Catch: Throwable -> L14
        r2.destroy();     // Catch: Throwable -> L14
        r1 = r1 + 1;     // Catch: Throwable -> L14
        goto L5
    L8:
        monitor-exit(r0);
        return;
    L11:
        Unit r6 = Unit.a;     // Catch: Throwable -> L14
        monitor-exit(r0);
    }

    public final boolean e(@NotNull WebView r11) {
        Intrinsics.checkNotNullParameter(r11, "webView");
        if ((r11 instanceof WebViewX) == true) goto L6;
        return false;
    L6:
        if (this.b.a() == true) goto L8;
        return false;
    L8:
        Set<WebViewX> r0 = this.d;
        monitor-enter(r0);
    L34:
        th = move-exception;
        throw th;
    L11:
        if (this.d.size() < this.e) goto L15;
        b.i.a.a(this.c, "WebViewX.RManager", "recycle " + r11 + " fail: reuse max count", null, 4, null);     // Catch: Throwable -> L34
        monitor-exit(r0);
        return false;
    L15:
        Unit r2 = Unit.a;     // Catch: Throwable -> L34
        monitor-exit(r0);
        WebViewX r1 = (WebViewX) r11;
        if (r1.n() < this.b.c()) goto L22;
        b.i.a.a(this.c, "WebViewX.RManager", "recycle " + r11 + " fail: max reuses count", null, 4, null);
        return false;
    L22:
        if (b(r1) == true) goto L25;
        b.i.a.a(this.c, "WebViewX.RManager", "recycle " + r11 + " fail: isDestroyed = " + r1.isDestroy(), null, 4, null);
        return false;
    L25:
        Set<WebViewX> r3 = this.d;
        monitor-enter(r3);
        this.d.add(r11);     // Catch: Throwable -> L31
        this.c.info("WebViewX.RManager", "recycle " + r11 + " suc: cachePool.size = " + this.d.size());     // Catch: Throwable -> L31
        monitor-exit(r3);
        return true;
    L31:
        th = move-exception;
        throw th;
    }

    public final void f(int r2) {
        if (this.e == r2) goto L6;
        this.e = r2;
        return;
    }
}
