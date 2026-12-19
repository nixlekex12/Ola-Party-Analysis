package com.hiyo.webviewx.internal.report.event;

import android.webkit.WebView;
import com.hiyo.webviewx.b;
import com.hiyo.webviewx.internal.e;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class RenderProcessUnresponsiveEvent {

    @Nullable
    private final WebView a;

    public RenderProcessUnresponsiveEvent(@Nullable WebView r1) {
        this.a = r1;
    }

    public static final /* synthetic */ Map a(RenderProcessUnresponsiveEvent r0) {
        return r0.b();
    }

    private final Map<String, String> b() {
        LinkedHashMap r0 = new LinkedHashMap();
        r0.put(EventHelper.EventFiled.TYPE.getValue(), EventHelper.EventType.PAGE_UNRESPONSIVE.getType());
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
        return r0;
    L8:
        if (r2.length() == 0) goto L11;
        r3 = false;
        goto L12
    L5:
        r2 = null;
        goto L6
    }

    public final void c(@NotNull final b.f r4) {
        Intrinsics.checkNotNullParameter(r4, "eventReporter");
        WebView r0 = this.a;
        if (r0 == null) goto L5;
        e.a.g(r0, new RenderProcessUnresponsiveEvent$report$1(r4, this));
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

    public boolean equals(@Nullable Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof RenderProcessUnresponsiveEvent) == true) goto L9;
        return false;
    L9:
        if (Intrinsics.c(this.a, ((RenderProcessUnresponsiveEvent) r4).a) == true) goto L11;
        return false;
    L11:
        return true;
    }

    public int hashCode() {
        WebView r0 = this.a;
        if (r0 != null) goto L6;
        return 0;
    L6:
        return r0.hashCode();
    }

    @NotNull
    public String toString() {
        return "RenderProcessUnresponsiveEvent(webView=" + this.a + ')';
    }
}
