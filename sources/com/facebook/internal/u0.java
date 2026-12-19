package com.facebook.internal;

import android.net.Uri;
import com.facebook.LoggingBehavior;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.util.HashSet;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class u0 {

    @NotNull
    public static final u0 a = null;

    @NotNull
    private static final String b = null;

    @NotNull
    private static final String c = null;

    @Nullable
    private static b0 d;

    static {
        a = new u0();
        String r0 = kotlin.jvm.internal.z.b(u0.class).f();
        if (r0 != null) goto L5;
        r0 = "UrlRedirectCache";
    L5:
        b = r0;
        c = Intrinsics.o(r0, "_Redirect");
    }

    private u0() {
    }

    @JvmStatic
    public static final void a(@Nullable Uri r5, @Nullable Uri r6) {
        if (r5 == null) goto L16;
        if (r6 == null) goto L20;
        OutputStream r0 = null;
        b0 r1 = b();     // Catch: Throwable -> L8 IOException -> L10
        String r7 = r5.toString();     // Catch: Throwable -> L8 IOException -> L10
        Intrinsics.checkNotNullExpressionValue(r7, "fromUri.toString()");     // Catch: Throwable -> L8 IOException -> L10
        r0 = r1.i(r7, c);     // Catch: Throwable -> L8 IOException -> L10
        String r8 = r6.toString();     // Catch: Throwable -> L8 IOException -> L10
        Intrinsics.checkNotNullExpressionValue(r8, "toUri.toString()");     // Catch: Throwable -> L8 IOException -> L10
        byte[] r9 = r8.getBytes(kotlin.text.b.b);     // Catch: Throwable -> L8 IOException -> L10
        Intrinsics.checkNotNullExpressionValue(r9, "(this as java.lang.String).getBytes(charset)");     // Catch: Throwable -> L8 IOException -> L10
        r0.write(r9);     // Catch: Throwable -> L8 IOException -> L10
    L12:
        z0.j(r0);
        return;
    L8:
        th = move-exception;
        z0.j(r0);
        throw th;
    L10:
        e = move-exception;
        n0.e.a(LoggingBehavior.CACHE, 4, b, Intrinsics.o("IOException when accessing cache: ", e.getMessage()));     // Catch: Throwable -> L8
        goto L12
    L20:
        return;
    }

    @JvmStatic
    @NotNull
    public static final synchronized b0 b() throws IOException {
        monitor-enter(u0.class);
        b0 r1 = d;     // Catch: Throwable -> L10
        if (r1 != null) goto L7;
        r1 = new b0(b, new b0.e());     // Catch: Throwable -> L10
    L7:
        d = r1;     // Catch: Throwable -> L10
        monitor-exit(u0.class);
        return r1;
    L10:
        th = move-exception;
        throw th;
    }

    /* JADX WARN: Not initialized variable reg: 5, insn: 0x00a6: MOVE (r0 I:??[OBJECT, ARRAY]) = (r5 I:??[OBJECT, ARRAY]), block:B:45:0x00a6 */
    @JvmStatic
    @Nullable
    public static final Uri c(@Nullable Uri r11) {
        InputStreamReader r0 = null;
        if (r11 != null) goto L5;
        return null;
    L5:
        String r12 = r11.toString();
        Intrinsics.checkNotNullExpressionValue(r12, "uri.toString()");
        HashSet r1 = new HashSet();
        r1.add(r12);
        b0 r2 = b();     // Catch: Throwable -> L37 IOException -> L39
        InputStream r3 = r2.f(r12, c);     // Catch: Throwable -> L37 IOException -> L39
        InputStreamReader r5 = null;
        boolean r6 = false;
    L8:
        if (r3 == null) goto L32;
        r6 = true;
        InputStreamReader r7 = new InputStreamReader(r3);     // Catch: IOException -> L30 Throwable -> L44
        char[] r8 = new char[TJ.FLAG_FORCESSE3];     // Catch: Throwable -> L26 IOException -> L28
        StringBuilder r9 = new StringBuilder();     // Catch: Throwable -> L26 IOException -> L28
    L13:
        int r10 = r7.read(r8, 0, TJ.FLAG_FORCESSE3);     // Catch: Throwable -> L26 IOException -> L28
        if (r10 <= 0) goto L16;
        r9.append(r8, 0, r10);     // Catch: Throwable -> L26 IOException -> L28
        goto L13
    L16:
        z0.j(r7);     // Catch: Throwable -> L26 IOException -> L28
        String r4 = r9.toString();     // Catch: Throwable -> L26 IOException -> L28
        Intrinsics.checkNotNullExpressionValue(r4, "urlBuilder.toString()");     // Catch: Throwable -> L26 IOException -> L28
        if (r1.contains(r4) == true) goto L19;
        r1.add(r4);     // Catch: Throwable -> L26 IOException -> L28
        r5 = r7;
        r3 = r2.f(r4, c);     // Catch: Throwable -> L26 IOException -> L28
        r12 = r4;
        goto L8
    L19:
        if (Intrinsics.c(r4, r12) == false) goto L21;
        r5 = r7;
        goto L32
    L21:
        n0.e.a(LoggingBehavior.CACHE, 6, b, "A loop detected in UrlRedirectCache");     // Catch: Throwable -> L26 IOException -> L28
        z0.j(r7);
        return null;
    L28:
        e = e;
        r5 = r7;
    L41:
        n0.e.a(LoggingBehavior.CACHE, 4, b, Intrinsics.o("IOException when accessing cache: ", e.getMessage()));     // Catch: Throwable -> L44
    L36:
        z0.j(r5);
        return null;
    L26:
        th = th;
        r0 = r7;
    L46:
        z0.j(r0);
        throw th;
    L30:
        e = e;
    L32:
        if (r6 == false) goto L36;
        Uri r13 = Uri.parse(r12);     // Catch: IOException -> L30 Throwable -> L44
        z0.j(r5);
        return r13;
    L44:
        th = th;
        r0 = r5;
    L39:
        e = e;
        r5 = null;
    L37:
        th = th;
        goto L46
    }
}
