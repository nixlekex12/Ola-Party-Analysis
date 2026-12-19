package com.hiyo.webviewx.internal.report.event;

import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import com.hiyo.webviewx.b;
import com.hiyo.webviewx.internal.e;
import com.hiyo.webviewx.internal.error.ErrorDomain;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class ResourceRequestEvent {

    @NotNull
    private final String a;

    @Nullable
    private final WebView b;

    @Nullable
    private final WebResourceRequest c;
    private final boolean d;
    private final long e;
    private final boolean f;

    @Nullable
    private final b.g.C0521b g;

    @Nullable
    private final ErrorDomain h;
    private final int i;

    @NotNull
    private final String j;

    public ResourceRequestEvent(@NotNull String r2, @Nullable WebView r3, @Nullable WebResourceRequest r4, boolean r5, long r6, boolean r8, @Nullable b.g.C0521b r9, @Nullable ErrorDomain r10, int r11, @NotNull String r12) {
        Intrinsics.checkNotNullParameter(r2, "uuid");
        Intrinsics.checkNotNullParameter(r12, HiAnalyticsConstant.HaKey.BI_KEY_ERRORREASON);
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
        this.e = r6;
        this.f = r8;
        this.g = r9;
        this.h = r10;
        this.i = r11;
        this.j = r12;
    }

    public /* synthetic */ ResourceRequestEvent(String r16, WebView r17, WebResourceRequest r18, boolean r19, long r20, boolean r22, b.g.C0521b r23, ErrorDomain r24, int r25, String r26, int r27, DefaultConstructorMarker r28) {
        if ((r27 & 16) == 0) goto L5;
        long r8 = 0;
    L7:
        if ((r27 & 32) == 0) goto L9;
        boolean r10 = false;
    L11:
        if ((r27 & 64) == 0) goto L13;
        b.g.C0521b r11 = null;
    L15:
        if ((r27 & TJ.FLAG_FORCESSE3) == 0) goto L17;
        ErrorDomain r12 = null;
    L19:
        if ((r27 & 256) == 0) goto L21;
        int r13 = Integer.MAX_VALUE;
    L23:
        if ((r27 & 512) == 0) goto L25;
        String r14 = "";
    L26:
        this(r16, r17, r18, r19, r8, r10, r11, r12, r13, r14);
        return;
    L25:
        r14 = r26;
        goto L26
    L21:
        r13 = r25;
        goto L23
    L17:
        r12 = r24;
        goto L19
    L13:
        r11 = r23;
        goto L15
    L9:
        r10 = r22;
        goto L11
    L5:
        r8 = r20;
        goto L7
    }

    public static final /* synthetic */ Map a(ResourceRequestEvent r0) {
        return r0.b();
    }

    private final Map<String, String> b() {
        LinkedHashMap r0 = new LinkedHashMap();
        r0.put(EventHelper.EventFiled.TYPE.getValue(), EventHelper.EventType.RES_REQ.getType());
        r0.put(EventHelper.EventFiled.UUID.getValue(), this.a);
        String r1 = EventHelper.EventFiled.PAGE_URL.getValue();
        WebView r2 = this.b;
        if (r2 == null) goto L6;
        String r3 = r2.getUrl();
        if (r3 == null) goto L6;
    L7:
        r0.put(r1, r3);
        WebResourceRequest r4 = this.c;
        if (r4 == null) goto L12;
        Map<String, String> r5 = EventHelper.a.a(r4);
        if (r5 == null) goto L12;
        r0.putAll(r5);
    L12:
        b.g.C0521b r6 = this.g;
        if (r6 == null) goto L18;
        Map<String, String> r7 = EventHelper.a.c(r6);
        if (r7 == null) goto L18;
        r0.putAll(r7);
    L18:
        if (this.d == false) goto L21;
        r0.put(EventHelper.EventFiled.IS_INTERCEPTED.getValue(), "true");
    L21:
        if (this.e <= 0) goto L24;
        r0.put(EventHelper.EventFiled.DURATION.getValue(), String.valueOf(this.e));
    L24:
        if (this.f == false) goto L27;
        r0.put(EventHelper.EventFiled.INJECTSCRIPT_STATUS.getValue(), "true");
    L27:
        if (this.h == null) goto L30;
        r0.put(EventHelper.EventFiled.ERROR_DOMAIN.getValue(), this.h.getValue());
    L30:
        if (this.i == Integer.MAX_VALUE) goto L33;
        r0.put(EventHelper.EventFiled.ERROR_CODE.getValue(), String.valueOf(this.i));
    L33:
        if (this.j.length() <= 0) goto L35;
        boolean r8 = true;
    L36:
        if (r8 == false) goto L38;
        r0.put(EventHelper.EventFiled.ERROR_REASON.getValue(), this.j);
    L38:
        return r0;
    L35:
        r8 = false;
    L6:
        r3 = "";
        goto L7
    }

    public final void c(@NotNull final b.f r4) {
        Intrinsics.checkNotNullParameter(r4, "eventReporter");
        WebView r0 = this.b;
        if (r0 == null) goto L5;
        e.a.g(r0, new ResourceRequestEvent$report$1(r4, this));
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
        if ((r8 instanceof ResourceRequestEvent) == true) goto L8;
        return false;
    L8:
        ResourceRequestEvent r9 = (ResourceRequestEvent) r8;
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
        if (Intrinsics.c(this.g, r9.g) == true) goto L30;
        return false;
    L30:
        if (this.h == r9.h) goto L33;
        return false;
    L33:
        if (this.i == r9.i) goto L36;
        return false;
    L36:
        if (Intrinsics.c(this.j, r9.j) == true) goto L38;
        return false;
    L38:
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [int] */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v7, types: [int] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [int] */
    /* JADX WARN: Type inference failed for: r3v2 */
    public int hashCode() {
        int r0 = this.a.hashCode() * 31;
        WebView r1 = this.b;
        int r2 = 0;
        if (r1 != null) goto L5;
        int r3 = 0;
    L6:
        int r4 = (r0 + r3) * 31;
        WebResourceRequest r5 = this.c;
        if (r5 != null) goto L9;
        int r6 = 0;
    L10:
        int r7 = (r4 + r6) * 31;
        boolean r8 = this.d;
        ?? r9 = 1;
        ?? r10 = r8;
        if (r8 == false) goto L13;
        r10 = 1;
    L13:
        int r11 = (((r7 + r10) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.e)) * 31;
        boolean r12 = this.f;
        if (r12 == true) goto L17;
        r9 = r12;
    L17:
        int r13 = (r11 + r9) * 31;
        b.g.C0521b r14 = this.g;
        if (r14 != null) goto L20;
        int r15 = 0;
    L21:
        int r16 = (r13 + r15) * 31;
        ErrorDomain r17 = this.h;
        if (r17 == null) goto L26;
        r2 = r17.hashCode();
    L26:
        return ((((r16 + r2) * 31) + this.i) * 31) + this.j.hashCode();
    L20:
        r15 = r14.hashCode();
        goto L21
    L9:
        r6 = r5.hashCode();
        goto L10
    L5:
        r3 = r1.hashCode();
        goto L6
    }

    @NotNull
    public String toString() {
        return "ResourceRequestEvent(uuid=" + this.a + ", webView=" + this.b + ", resourceRequest=" + this.c + ", isIntercepted=" + this.d + ", duration=" + this.e + ", injectScriptStatus=" + this.f + ", httpResponse=" + this.g + ", errorDomain=" + this.h + ", errorCode=" + this.i + ", errorReason=" + this.j + ')';
    }
}
