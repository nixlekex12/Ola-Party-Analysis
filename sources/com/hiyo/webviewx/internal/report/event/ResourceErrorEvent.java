package com.hiyo.webviewx.internal.report.event;

import android.os.Build;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.applovin.impl.adview.g0;
import com.applovin.impl.adview.h0;
import com.hiyo.webviewx.b;
import com.hiyo.webviewx.internal.e;
import com.hiyo.webviewx.internal.error.ErrorDomain;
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
public final class ResourceErrorEvent {

    @NotNull
    private final String a;

    @Nullable
    private final WebView b;
    private final boolean c;

    @Nullable
    private final WebResourceRequest d;

    @Nullable
    private final WebResourceError e;

    @Nullable
    private final WebResourceResponse f;

    public ResourceErrorEvent(@NotNull String r2, @Nullable WebView r3, boolean r4, @Nullable WebResourceRequest r5, @Nullable WebResourceError r6, @Nullable WebResourceResponse r7) {
        Intrinsics.checkNotNullParameter(r2, "uuid");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
        this.e = r6;
        this.f = r7;
    }

    public /* synthetic */ ResourceErrorEvent(String r10, WebView r11, boolean r12, WebResourceRequest r13, WebResourceError r14, WebResourceResponse r15, int r16, DefaultConstructorMarker r17) {
        if ((r16 & 16) == 0) goto L5;
        WebResourceError r7 = null;
    L7:
        if ((r16 & 32) == 0) goto L9;
        WebResourceResponse r8 = null;
    L10:
        this(r10, r11, r12, r13, r7, r8);
        return;
    L9:
        r8 = r15;
        goto L10
    L5:
        r7 = r14;
        goto L7
    }

    public static final /* synthetic */ Map a(ResourceErrorEvent r0) {
        return r0.b();
    }

    private final Map<String, String> b() {
        LinkedHashMap r0 = new LinkedHashMap();
        r0.put(EventHelper.EventFiled.TYPE.getValue(), EventHelper.EventType.RES_ERROR.getType());
        r0.put(EventHelper.EventFiled.UUID.getValue(), this.a);
        String r1 = EventHelper.EventFiled.PAGE_URL.getValue();
        WebView r2 = this.b;
        String r3 = "";
        if (r2 == null) goto L6;
        String r4 = r2.getUrl();
        if (r4 == null) goto L6;
    L7:
        r0.put(r1, r4);
        WebResourceRequest r5 = this.d;
        if (r5 == null) goto L12;
        Map<String, String> r6 = EventHelper.a.a(r5);
        if (r6 == null) goto L12;
        r0.putAll(r6);
    L12:
        WebResourceResponse r7 = this.f;
        if (r7 == null) goto L18;
        Map<String, String> r8 = EventHelper.a.b(r7);
        if (r8 == null) goto L18;
        r0.putAll(r8);
    L18:
        if (this.c == false) goto L20;
        r0.put(EventHelper.EventFiled.IS_INTERCEPTED.getValue(), "true");
    L20:
        String r9 = EventHelper.EventFiled.ERROR_DOMAIN.getValue();
        if (this.f == null) goto L23;
        ErrorDomain r10 = ErrorDomain.HTTP;
    L24:
        r0.put(r9, r10.getValue());
        WebResourceResponse r11 = this.f;
        if (r11 == null) goto L30;
        int r12 = r11.getStatusCode();
        String r13 = this.f.getReasonPhrase();
        if (r13 == null) goto L40;
    L29:
        r3 = r13;
    L40:
        if (r12 == Integer.MAX_VALUE) goto L43;
        r0.put(EventHelper.EventFiled.ERROR_CODE.getValue(), String.valueOf(r12));
    L43:
        if (r3.length() <= 0) goto L45;
        boolean r14 = true;
    L46:
        if (r14 == false) goto L48;
        r0.put(EventHelper.EventFiled.ERROR_REASON.getValue(), r3);
    L48:
        return r0;
    L45:
        r14 = false;
        goto L46
    L30:
        WebResourceError r15 = this.e;
        if (r15 != null) goto L33;
    L39:
        r12 = Integer.MAX_VALUE;
        goto L40
    L33:
        if (Build.VERSION.SDK_INT < 23) goto L39;
        r12 = g0.a(r15);
        CharSequence r16 = h0.a(this.e);
        if (r16 == null) goto L40;
        r13 = r16.toString();
        if (r13 != null) goto L29;
    L23:
        r10 = ErrorDomain.WEBVIEW;
    L6:
        r4 = "";
        goto L7
    }

    public final void c(@NotNull final b.f r4) {
        Intrinsics.checkNotNullParameter(r4, "eventReporter");
        WebView r0 = this.b;
        if (r0 == null) goto L5;
        e.a.g(r0, new ResourceErrorEvent$report$1(r4, this));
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

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof ResourceErrorEvent) == true) goto L8;
        return false;
    L8:
        ResourceErrorEvent r6 = (ResourceErrorEvent) r5;
        if (Intrinsics.c(this.a, r6.a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.b, r6.b) == true) goto L15;
        return false;
    L15:
        if (this.c == r6.c) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.d, r6.d) == true) goto L21;
        return false;
    L21:
        if (Intrinsics.c(this.e, r6.e) == true) goto L24;
        return false;
    L24:
        if (Intrinsics.c(this.f, r6.f) == true) goto L26;
        return false;
    L26:
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [int] */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v4, types: [int] */
    public int hashCode() {
        int r0 = this.a.hashCode() * 31;
        WebView r1 = this.b;
        int r2 = 0;
        if (r1 != null) goto L5;
        int r3 = 0;
    L6:
        int r4 = (r0 + r3) * 31;
        boolean r5 = this.c;
        ?? r6 = r5;
        if (r5 == false) goto L9;
        r6 = 1;
    L9:
        int r7 = (r4 + r6) * 31;
        WebResourceRequest r8 = this.d;
        if (r8 != null) goto L12;
        int r9 = 0;
    L13:
        int r10 = (r7 + r9) * 31;
        WebResourceError r11 = this.e;
        if (r11 != null) goto L16;
        int r12 = 0;
    L17:
        int r13 = (r10 + r12) * 31;
        WebResourceResponse r14 = this.f;
        if (r14 == null) goto L22;
        r2 = r14.hashCode();
    L22:
        return r13 + r2;
    L16:
        r12 = a.a(r11);
        goto L17
    L12:
        r9 = r8.hashCode();
        goto L13
    L5:
        r3 = r1.hashCode();
        goto L6
    }

    @NotNull
    public String toString() {
        return "ResourceErrorEvent(uuid=" + this.a + ", webView=" + this.b + ", isIntercepted=" + this.c + ", resourceRequest=" + this.d + ", resourceError=" + this.e + ", errorResponse=" + this.f + ')';
    }
}
