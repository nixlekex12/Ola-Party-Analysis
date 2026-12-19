package com.hiyo.webviewx.internal.report;

import android.webkit.WebView;
import androidx.webkit.d;
import androidx.webkit.e;
import com.hiyo.webviewx.internal.report.event.RenderProcessResponsiveEvent;
import com.hiyo.webviewx.internal.report.event.RenderProcessUnresponsiveEvent;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class c extends e {

    @NotNull
    private static final a e = null;

    @NotNull
    private final com.hiyo.webviewx.b.i a;

    @NotNull
    private final com.hiyo.webviewx.b.f b;

    @NotNull
    private final AtomicBoolean c;

    @Nullable
    private RenderProcessResponsiveEvent d;

    @Metadata
    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        e = new a(null);
    }

    public c(@NotNull com.hiyo.webviewx.b r3) {
        Intrinsics.checkNotNullParameter(r3, "config");
        com.hiyo.webviewx.b.i r0 = r3.i();
        this.a = r0;
        this.b = com.hiyo.webviewx.internal.report.a.a.a(r3.f(), r0);
        this.c = new AtomicBoolean(false);
    }

    @Override // androidx.webkit.e
    public void a(@NotNull WebView r3, @Nullable d r4) {
        Intrinsics.checkNotNullParameter(r3, "view");
        if (this.c.compareAndSet(true, false) == false) goto L8;
        RenderProcessResponsiveEvent r5 = this.d;
        if (r5 == null) goto L9;
        r5.e(System.currentTimeMillis());
        r5.d(this.b);
        return;
    L9:
        return;
    }

    @Override // androidx.webkit.e
    public void b(@NotNull WebView r10, @Nullable d r11) {
        Intrinsics.checkNotNullParameter(r10, "view");
        com.hiyo.webviewx.b.i.a.a(this.a, "WebViewX.TRenderProcessClient", "onRenderProcessUnresponsive", null, 4, null);
        if (this.c.compareAndSet(false, true) == false) goto L6;
        new RenderProcessUnresponsiveEvent(r10).c(this.b);
        this.d = new RenderProcessResponsiveEvent(r10, System.currentTimeMillis(), 0, 4, null);
        return;
    }
}
