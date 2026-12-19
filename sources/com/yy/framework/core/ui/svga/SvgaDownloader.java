package com.yy.framework.core.ui.svga;

import com.hiyo.grace.s1;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.opensource.svgaplayer.SVGAParser;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.net.URL;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.n;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class SvgaDownloader extends SVGAParser.FileDownloader {

    @Nullable
    private e b;

    public SvgaDownloader() {
    }

    @Override // com.opensource.svgaplayer.SVGAParser.FileDownloader
    @NotNull
    public Function0<Unit> b(@NotNull URL r11, @NotNull Function1<? super InputStream, Unit> r12, @NotNull Function1<? super Exception, Unit> r13) {
        Intrinsics.checkNotNullParameter(r11, RemoteMessageConst.Notification.URL);
        Intrinsics.checkNotNullParameter(r12, "complete");
        Intrinsics.checkNotNullParameter(r13, "failure");
        Unit r1 = null;
        Result.a r2 = Result.Companion;     // Catch: Throwable -> L39
        String r3 = r11.toString();     // Catch: Throwable -> L39
        Intrinsics.checkNotNullExpressionValue(r3, "url.toString()");     // Catch: Throwable -> L39
        s1 r4 = com.yy.base.okhttp.g.o(r3).c();     // Catch: Throwable -> L39
        if (r4 == null) goto L36;
        com.hiyo.grace.common.d r5 = r4.a();     // Catch: Throwable -> L39
        if (r5 == null) goto L36;
        ByteArrayOutputStream r6 = new ByteArrayOutputStream();     // Catch: Throwable -> L39
        byte[] r7 = new byte[4096];     // Catch: Throwable -> L31
    L10:
        int r8 = r5.e(r7, 0, 4096);     // Catch: Throwable -> L31
        if (r8 == (-1)) goto L12;
        r6.write(r7, 0, r8);     // Catch: Throwable -> L31
        goto L10
    L12:
        ByteArrayInputStream r9 = new ByteArrayInputStream(r6.toByteArray());     // Catch: Throwable -> L31
        d.a.c(r3, r9, false);     // Catch: Throwable -> L24
        Unit r10 = Unit.a;     // Catch: Throwable -> L24
        kotlin.io.b.a(r9, null);     // Catch: Throwable -> L31
        ByteArrayInputStream r14 = new ByteArrayInputStream(r6.toByteArray());     // Catch: Throwable -> L31
        r12.invoke(r14);     // Catch: Throwable -> L19
        kotlin.io.b.a(r14, null);     // Catch: Throwable -> L31
        kotlin.io.b.a(r6, null);     // Catch: Throwable -> L39
    L37:
        Object r15 = Result.m826constructorimpl(r5);     // Catch: Throwable -> L39
    L41:
        Throwable r16 = Result.m829exceptionOrNullimpl(r15);
        if (r16 == null) goto L52;
        r13.invoke(new Exception(r16));
        e r17 = this.b;     // Catch: Throwable -> L49
        if (r17 == null) goto L47;
        String r18 = r11.toString();     // Catch: Throwable -> L49
        Intrinsics.checkNotNullExpressionValue(r18, "url.toString()");     // Catch: Throwable -> L49
        r17.a(r18, e.a.a(r16));     // Catch: Throwable -> L49
        r1 = Unit.a;     // Catch: Throwable -> L49
    L47:
        Result.m826constructorimpl(r1);     // Catch: Throwable -> L49
    L49:
        th = move-exception;
        Result.a r19 = Result.Companion;
        Result.m826constructorimpl(n.a(th));
    L52:
        return SvgaDownloader$resume$3.INSTANCE;
    L19:
        th = move-exception;
        throw th;     // Catch: Throwable -> L21
    L21:
        th = move-exception;
        kotlin.io.b.a(r14, th);     // Catch: Throwable -> L31
        throw th;     // Catch: Throwable -> L31
    L24:
        th = move-exception;
        throw th;     // Catch: Throwable -> L26
    L26:
        th = move-exception;
        kotlin.io.b.a(r9, th);     // Catch: Throwable -> L31
        throw th;     // Catch: Throwable -> L31
    L31:
        th = move-exception;
        throw th;     // Catch: Throwable -> L33
    L33:
        th = move-exception;
        kotlin.io.b.a(r6, th);     // Catch: Throwable -> L39
        throw th;     // Catch: Throwable -> L39
    L36:
        r5 = null;
    L39:
        th = move-exception;
        Result.a r20 = Result.Companion;
        r15 = Result.m826constructorimpl(n.a(th));
        goto L41
    }

    public final void d(@Nullable e r1) {
        this.b = r1;
    }
}
