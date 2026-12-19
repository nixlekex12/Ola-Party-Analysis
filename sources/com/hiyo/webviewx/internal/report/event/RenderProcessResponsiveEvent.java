package com.hiyo.webviewx.internal.report.event;

import android.webkit.WebView;
import com.hiyo.webviewx.b;
import com.hiyo.webviewx.internal.e;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class RenderProcessResponsiveEvent {

    @Nullable
    private final WebView a;
    private final long b;
    private long c;

    public RenderProcessResponsiveEvent(@Nullable WebView r1, long r2, long r4) {
        this.a = r1;
        this.b = r2;
        this.c = r4;
    }

    public /* synthetic */ RenderProcessResponsiveEvent(WebView r7, long r8, long r10, int r12, DefaultConstructorMarker r13) {
        if ((r12 & 4) == 0) goto L5;
        r10 = 0;
    L5:
        this(r7, r8, r10);
    }

    public static final /* synthetic */ Map a(RenderProcessResponsiveEvent r0) {
        return r0.b();
    }

    private final Map<String, String> b() {
        LinkedHashMap r0 = new LinkedHashMap();
        r0.put(EventHelper.EventFiled.TYPE.getValue(), EventHelper.EventType.PAGE_RESPONSIVE.getType());
        WebView r1 = this.a;
        if (r1 == null) goto L5;
        String r2 = r1.getUrl();
    L6:
        if (r2 != null) goto L8;
    L11:
        boolean r3 = true;
    L12:
        if (r3 == true) goto L14;
        r0.put(EventHelper.EventFiled.PAGE_URL.getValue(), r2);
    L14:
        r0.put(EventHelper.EventFiled.UUID.getValue(), e.a.l(this.a));
        if (c() <= 0) goto L17;
        r0.put(EventHelper.EventFiled.DURATION.getValue(), String.valueOf(c()));
    L17:
        return r0;
    L8:
        if (r2.length() == 0) goto L11;
        r3 = false;
        goto L12
    L5:
        r2 = null;
        goto L6
    }

    private final long c() {
        return Math.max(0, this.c - this.b);
    }

    public final void d(@NotNull final b.f r4) {
        Intrinsics.checkNotNullParameter(r4, "eventReporter");
        WebView r0 = this.a;
        if (r0 == null) goto L5;
        e.a.g(r0, new RenderProcessResponsiveEvent$report$1(r4, this));
        Unit r1 = Unit.a;
    L6:
        if (r1 != null) goto L9;
        r4.a("webviewxperf", b());
        return;
    L9:
        return;
    L5:
        r1 = null;
        goto L6
    }

    public final void e(long r1) {
        this.c = r1;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof RenderProcessResponsiveEvent) == true) goto L8;
        return false;
    L8:
        RenderProcessResponsiveEvent r9 = (RenderProcessResponsiveEvent) r8;
        if (Intrinsics.c(this.a, r9.a) == true) goto L12;
        return false;
    L12:
        if (this.b == r9.b) goto L15;
        return false;
    L15:
        if (this.c == r9.c) goto L17;
        return false;
    L17:
        return true;
    }

    public int hashCode() {
        WebView r0 = this.a;
        if (r0 != null) goto L5;
        int r1 = 0;
    L7:
        return (((r1 * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.b)) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.c);
    L5:
        r1 = r0.hashCode();
        goto L7
    }

    @NotNull
    public String toString() {
        return "RenderProcessResponsiveEvent(webView=" + this.a + ", startTime=" + this.b + ", endTime=" + this.c + ')';
    }
}
