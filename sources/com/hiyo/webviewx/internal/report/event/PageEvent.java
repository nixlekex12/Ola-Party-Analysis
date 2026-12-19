package com.hiyo.webviewx.internal.report.event;

import android.view.ViewParent;
import android.webkit.WebView;
import com.hiyo.webviewx.b;
import com.hiyo.webviewx.internal.e;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class PageEvent {

    @Nullable
    private final WebView a;

    @NotNull
    private final String b;

    @NotNull
    private final String c;
    private final boolean d;
    private final long e;
    private final boolean f;
    private final boolean g;
    private final long h;

    @NotNull
    private final String i;
    private final boolean j;
    private final boolean k;
    private long l;

    public PageEvent(@Nullable WebView r6, @NotNull String r7, @NotNull String r8, boolean r9, long r10, boolean r12, boolean r13, long r14, @NotNull String r16, boolean r17, boolean r18, long r19) {
        Intrinsics.checkNotNullParameter(r7, "uuid");
        Intrinsics.checkNotNullParameter(r8, "pageUrl");
        Intrinsics.checkNotNullParameter(r16, "networkLib");
        this.a = r6;
        this.b = r7;
        this.c = r8;
        this.d = r9;
        this.e = r10;
        this.f = r12;
        this.g = r13;
        this.h = r14;
        this.i = r16;
        this.j = r17;
        this.k = r18;
        this.l = r19;
    }

    public /* synthetic */ PageEvent(WebView r20, String r21, String r22, boolean r23, long r24, boolean r26, boolean r27, long r28, String r30, boolean r31, boolean r32, long r33, int r35, DefaultConstructorMarker r36) {
        if ((r35 & 32) == 0) goto L5;
        boolean r10 = false;
    L7:
        if ((r35 & 64) == 0) goto L9;
        boolean r11 = false;
    L11:
        if ((r35 & TJ.FLAG_FORCESSE3) == 0) goto L13;
        long r12 = -1;
    L15:
        if ((r35 & 256) == 0) goto L17;
        String r14 = "";
    L19:
        if ((r35 & 512) == 0) goto L21;
        boolean r15 = false;
    L23:
        if ((r35 & Segment.SHARE_MINIMUM) == 0) goto L25;
        boolean r16 = false;
    L27:
        if ((r35 & 2048) == 0) goto L29;
        long r17 = 0;
    L30:
        this(r20, r21, r22, r23, r24, r10, r11, r12, r14, r15, r16, r17);
        return;
    L29:
        r17 = r33;
        goto L30
    L25:
        r16 = r32;
        goto L27
    L21:
        r15 = r31;
        goto L23
    L17:
        r14 = r30;
        goto L19
    L13:
        r12 = r28;
        goto L15
    L9:
        r11 = r27;
        goto L11
    L5:
        r10 = r26;
        goto L7
    }

    public static final /* synthetic */ Map a(PageEvent r0) {
        return r0.b();
    }

    private final Map<String, String> b() {
        LinkedHashMap r0 = new LinkedHashMap();
        r0.put(EventHelper.EventFiled.TYPE.getValue(), EventHelper.EventType.PAGE_LOADED.getType());
        r0.put(EventHelper.EventFiled.UUID.getValue(), this.b);
        r0.put(EventHelper.EventFiled.PAGE_URL.getValue(), this.c);
        if (this.d == false) goto L6;
        r0.put(EventHelper.EventFiled.ENABLE_INTERCEPTION.getValue(), "true");
    L6:
        if (this.f == false) goto L9;
        r0.put(EventHelper.EventFiled.ENABLE_CACHE.getValue(), "true");
    L9:
        if (this.g == false) goto L12;
        r0.put(EventHelper.EventFiled.ENABLE_REFRESH_WEBVIEW.getValue(), "true");
    L12:
        if (this.h <= 0) goto L15;
        r0.put(EventHelper.EventFiled.REQUEST_TIMEOUT.getValue(), String.valueOf(this.h));
    L15:
        if (this.i.length() <= 0) goto L17;
        boolean r1 = true;
    L18:
        if (r1 == false) goto L21;
        r0.put(EventHelper.EventFiled.NETWORKLIB.getValue(), this.i);
    L21:
        if (this.j == false) goto L24;
        r0.put(EventHelper.EventFiled.ENABLE_HANDLE_RENDER_PROCESS_GONE.getValue(), "true");
    L24:
        if (this.k == false) goto L27;
        r0.put(EventHelper.EventFiled.ENABLE_CORS.getValue(), "true");
    L27:
        if (c() <= 0) goto L29;
        r0.put(EventHelper.EventFiled.DURATION.getValue(), String.valueOf(c()));
    L29:
        ViewParent r2 = this.a;
        if ((r2 instanceof com.hiyo.webviewx.a) == true) goto L32;
    L34:
        return r0;
    L32:
        if (((com.hiyo.webviewx.a) r2).isReused() == false) goto L34;
        r0.put(EventHelper.EventFiled.IS_REUSED_WEBVIEW.getValue(), "true");
        goto L34
    L17:
        r1 = false;
        goto L18
    }

    private final long c() {
        return Math.max(0, this.l - this.e);
    }

    public final long d() {
        return this.l;
    }

    public final void e(@NotNull final b.f r4) {
        Intrinsics.checkNotNullParameter(r4, "eventReporter");
        WebView r0 = this.a;
        if (r0 == null) goto L5;
        e.a.g(r0, new PageEvent$report$1(r4, this));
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

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof PageEvent) == true) goto L8;
        return false;
    L8:
        PageEvent r9 = (PageEvent) r8;
        if (Intrinsics.c(this.a, r9.a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.b, r9.b) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.c, r9.c) == true) goto L18;
        return false;
    L18:
        if (this.d == r9.d) goto L21;
        return false;
    L21:
        if (this.e == r9.e) goto L24;
        return false;
    L24:
        if (this.f == r9.f) goto L27;
        return false;
    L27:
        if (this.g == r9.g) goto L30;
        return false;
    L30:
        if (this.h == r9.h) goto L33;
        return false;
    L33:
        if (Intrinsics.c(this.i, r9.i) == true) goto L36;
        return false;
    L36:
        if (this.j == r9.j) goto L39;
        return false;
    L39:
        if (this.k == r9.k) goto L42;
        return false;
    L42:
        if (this.l == r9.l) goto L44;
        return false;
    L44:
        return true;
    }

    public final void f(long r1) {
        this.l = r1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12, types: [int] */
    /* JADX WARN: Type inference failed for: r0v14, types: [int] */
    /* JADX WARN: Type inference failed for: r0v20, types: [int] */
    /* JADX WARN: Type inference failed for: r0v22, types: [int] */
    /* JADX WARN: Type inference failed for: r0v8, types: [int] */
    /* JADX WARN: Type inference failed for: r1v10, types: [int] */
    /* JADX WARN: Type inference failed for: r1v15, types: [int] */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r1v24 */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r1v26 */
    /* JADX WARN: Type inference failed for: r1v5, types: [int] */
    /* JADX WARN: Type inference failed for: r1v8, types: [int] */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v2 */
    public int hashCode() {
        WebView r0 = this.a;
        if (r0 != null) goto L5;
        int r1 = 0;
    L6:
        int r2 = ((((r1 * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31;
        boolean r3 = this.d;
        ?? r4 = 1;
        ?? r5 = r3;
        if (r3 == false) goto L9;
        r5 = 1;
    L9:
        int r6 = (((r2 + r5) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.e)) * 31;
        boolean r7 = this.f;
        ?? r8 = r7;
        if (r7 == false) goto L12;
        r8 = 1;
    L12:
        int r9 = (r6 + r8) * 31;
        boolean r10 = this.g;
        ?? r11 = r10;
        if (r10 == false) goto L15;
        r11 = 1;
    L15:
        int r12 = (((((r9 + r11) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.h)) * 31) + this.i.hashCode()) * 31;
        boolean r13 = this.j;
        ?? r14 = r13;
        if (r13 == false) goto L18;
        r14 = 1;
    L18:
        int r15 = (r12 + r14) * 31;
        boolean r16 = this.k;
        if (r16 == true) goto L23;
        r4 = r16;
    L23:
        return ((r15 + r4) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.l);
    L5:
        r1 = r0.hashCode();
        goto L6
    }

    @NotNull
    public String toString() {
        return "PageEvent(webView=" + this.a + ", uuid=" + this.b + ", pageUrl=" + this.c + ", enableInterception=" + this.d + ", startTime=" + this.e + ", enableCache=" + this.f + ", enableRefreshWebView=" + this.g + ", requestTimeout=" + this.h + ", networkLib=" + this.i + ", enableHandleRenderProcessGone=" + this.j + ", enableCORS=" + this.k + ", endTime=" + this.l + ')';
    }
}
