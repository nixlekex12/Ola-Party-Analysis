package com.hiyo.webviewx.internal.report;

import android.graphics.Bitmap;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.hiyo.webviewx.internal.e;
import com.hiyo.webviewx.internal.report.event.PageEvent;
import com.hiyo.webviewx.internal.report.event.ResourceErrorEvent;
import com.hiyo.webviewx.internal.report.event.ResourceRequestEvent;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class b {

    @Nullable
    private PageEvent a;

    @NotNull
    private final com.hiyo.webviewx.b.i b;

    @NotNull
    private final com.hiyo.webviewx.b.f c;
    private final boolean d;

    public b(@NotNull com.hiyo.webviewx.b r4) {
        Intrinsics.checkNotNullParameter(r4, "config");
        com.hiyo.webviewx.b.i r0 = r4.i();
        this.b = r0;
        this.c = a.a.a(r4.f(), r0);
        this.d = r4.d();
    }

    public void a(@Nullable WebView r5, @Nullable String r6) {
        monitor-enter(this);
        PageEvent r7 = this.a;     // Catch: Throwable -> L11
        if (r7 != null) goto L6;
    L9:
        monitor-exit(this);
        return;
    L6:
        if (r7.d() > 0) goto L9;
        r7.f(System.currentTimeMillis());     // Catch: Throwable -> L11
        r7.e(this.c);     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;
    }

    public void b(@Nullable WebView r21, @Nullable String r22, @Nullable Bitmap r23) {
        monitor-enter(this);
    L14:
        th = move-exception;
        throw th;
    L5:
        if (this.a != null) goto L11;
        String r4 = e.a.l(r21);     // Catch: Throwable -> L14
        if (r22 != null) goto L9;
        String r5 = "";
    L10:
        this.a = new PageEvent(r21, r4, r5, false, System.currentTimeMillis(), false, false, 0, null, this.d, false, 0, 3552, null);     // Catch: Throwable -> L14
        goto L11
    L9:
        r5 = r22;
    L11:
        Unit r0 = Unit.a;     // Catch: Throwable -> L14
        monitor-exit(this);
    }

    public void c(@Nullable WebView r11, @Nullable WebResourceRequest r12, @Nullable WebResourceError r13) {
        new ResourceErrorEvent(e.a.l(r11), r11, false, r12, r13, null, 32, null).c(this.c);
    }

    public void d(@Nullable WebView r11, @Nullable WebResourceRequest r12, @Nullable WebResourceResponse r13) {
        new ResourceErrorEvent(e.a.l(r11), r11, false, r12, null, r13, 16, null).c(this.c);
    }

    @Nullable
    public WebResourceResponse e(@Nullable WebView r16, @Nullable WebResourceRequest r17) {
        new ResourceRequestEvent(e.a.l(r16), r16, r17, false, 0, false, null, null, 0, null, 1008, null).c(this.c);
        return null;
    }
}
