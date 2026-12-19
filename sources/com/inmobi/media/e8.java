package com.inmobi.media;

import android.content.Context;
import java.io.UnsupportedEncodingException;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class e8 {

    @Nullable
    public final String a;
    public final int b;
    public final int c;
    public final long d;

    @Nullable
    public final l5 e;
    public final String f;

    @Nullable
    public ea g;

    public e8(@Nullable String r1, int r2, int r3, long r4, @Nullable l5 r6) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.e = r6;
        this.f = e8.class.getSimpleName();
    }

    public static final void a(e8 r11) {
        Intrinsics.checkNotNullParameter(r11, "this$0");
        ea r0 = r11.g;
        Context r1 = vc.d();
        if (r1 != null) goto L5;
    L7:
        boolean r2 = false;
    L8:
        if (r2 == false) goto L85;
        if (r0 == null) goto L86;
        int r3 = 0;
    L13:
        if (r3 > r11.b) goto L88;
        l5 r5 = r11.e;
        if (r5 == null) goto L18;
        String r7 = r11.f;
        Intrinsics.checkNotNullExpressionValue(r7, "TAG");
        r5.c(r7, "Attempting to get MRAID Js.");
    L18:
        Intrinsics.checkNotNullParameter(r0, "mRequest");
        fa r6 = r0.b();
        Context r8 = vc.d();
        if (r6.d() == true) goto L20;
        if (r8 == null) goto L13;
        gb r4 = new gb(r8, "mraid_js_store");
        Map<String, ? extends List<String>> r9 = r6.e;
        String r10 = null;
        if (r9 != null) goto L38;
        List<String> r12 = null;
    L39:
        if (r12 != null) goto L41;
        String r13 = null;
    L43:
        if (Intrinsics.c(r13, "gzip") == false) goto L61;
        l5 r14 = r11.e;
        if (r14 == null) goto L48;
        String r15 = r11.f;
        Intrinsics.checkNotNullExpressionValue(r15, "TAG");
        r14.c(r15, "Response is GZIP-compressed, uncompressing it");
    L48:
        byte[] r16 = ha.a.a(r6.c());
        if (r16 != null) goto L70;
    L66:
        if (r10 == null) goto L87;
        r4.b("mraid_js_string", r10);
        return;
    L87:
        return;
    L70:
        String r17 = new String(r16, kotlin.text.b.b);     // Catch: UnsupportedEncodingException -> L56
        l5 r18 = r11.e;     // Catch: UnsupportedEncodingException -> L56
        if (r18 == null) goto L55;
        String r19 = r11.f;     // Catch: UnsupportedEncodingException -> L56
        Intrinsics.checkNotNullExpressionValue(r19, "TAG");     // Catch: UnsupportedEncodingException -> L56
        r18.c(r19, "Getting MRAID Js from server succeeded.");     // Catch: UnsupportedEncodingException -> L56
    L55:
        r10 = r17;
    L56:
        e = move-exception;
        l5 r20 = r11.e;
        if (r20 == null) goto L66;
        String r110 = r11.f;
        Intrinsics.checkNotNullExpressionValue(r110, "TAG");
        r20.b(r110, Intrinsics.o("Failed to get MRAID JS \n", e.getMessage()));
        goto L66
    L61:
        l5 r21 = r11.e;
        if (r21 == null) goto L65;
        String r111 = r11.f;
        Intrinsics.checkNotNullExpressionValue(r111, "TAG");
        r21.c(r111, "Getting MRAID Js from server succeeded.");
    L65:
        r10 = r6.b();
        goto L66
    L41:
        r13 = r12.get(0);
        goto L43
    L38:
        r12 = r9.get("Content-Encoding");
        goto L39
    L20:
        l5 r22 = r11.e;
        if (r22 == null) goto L24;
        String r23 = r11.f;
        Intrinsics.checkNotNullExpressionValue(r23, "TAG");
        r22.b(r23, "Getting MRAID Js from server failed.");
    L24:
        r3 = r3 + 1;
        if (r3 > r11.b) goto L89;
        Thread.sleep(r11.c * 1000);     // Catch: InterruptedException -> L29
    L29:
        e = move-exception;
        l5 r24 = r11.e;
        if (r24 == null) goto L13;
        String r25 = r11.f;
        Intrinsics.checkNotNullExpressionValue(r25, "TAG");
        r24.a(r25, "MRAID Js client interrupted while sleeping.", e);
        goto L13
    L89:
        return;
    L88:
        return;
    L86:
        return;
    L85:
        return;
    L5:
        if (((System.currentTimeMillis() / ((long) 1000)) - new gb(r1, "mraid_js_store").b()) <= r11.d) goto L7;
        r2 = true;
        goto L8
    }

    public final void a() {
        String r2 = this.a;
        if (r2 != null) goto L9;
        l5 r0 = this.e;
        if (r0 == null) goto L11;
        String r1 = this.f;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r0.b(r1, "MRAID Js Url provided is invalid.");
        return;
    L11:
        return;
    L9:
        ea r6 = new ea("GET", r2, false, this.e, null);
        r6.t = false;
        r6.u = false;
        r6.x = false;
        Unit r3 = Unit.a;
        this.g = r6;
        n4.a.b().submit(new eg(this));
    }
}
