package com.facebook.internal;

import android.net.Uri;
import com.facebook.LoggingBehavior;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class h0 {

    @NotNull
    public static final h0 a = null;
    private static final String b = null;
    private static b0 c;

    @Metadata
    private static final class a extends BufferedInputStream {

        @NotNull
        private HttpURLConnection a;

        public a(@Nullable InputStream r2, @NotNull HttpURLConnection r3) {
            Intrinsics.checkNotNullParameter(r3, "connection");
            super(r2, Segment.SIZE);
            this.a = r3;
        }

        @Override // java.io.BufferedInputStream, java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            super.close();
            z0 r0 = z0.a;
            z0.r(this.a);
        }
    }

    static {
        a = new h0();
        b = h0.class.getSimpleName();
    }

    private h0() {
    }

    @JvmStatic
    @NotNull
    public static final synchronized b0 a() throws IOException {
        monitor-enter(h0.class);
    L13:
        th = move-exception;
        throw th;
    L5:
        if (c != null) goto L7;
        String r2 = b;     // Catch: Throwable -> L13
        Intrinsics.checkNotNullExpressionValue(r2, "TAG");     // Catch: Throwable -> L13
        c = new b0(r2, new b0.e());     // Catch: Throwable -> L13
    L7:
        b0 r1 = c;     // Catch: Throwable -> L13
        if (r1 == null) goto L11;
        monitor-exit(h0.class);
        return r1;
    L11:
        Intrinsics.x("imageCache");     // Catch: Throwable -> L13
        throw null;     // Catch: Throwable -> L13
    }

    @JvmStatic
    @Nullable
    public static final InputStream b(@Nullable Uri r6) {
        if (r6 != null) goto L5;
        return null;
    L5:
        if (a.d(r6) == false) goto L14;
        b0 r1 = a();     // Catch: IOException -> L8
        String r7 = r6.toString();     // Catch: IOException -> L8
        Intrinsics.checkNotNullExpressionValue(r7, "uri.toString()");     // Catch: IOException -> L8
        return b0.g(r1, r7, null, 2, null);
    L8:
        e = move-exception;
        n0.a r2 = n0.e;
        LoggingBehavior r3 = LoggingBehavior.CACHE;
        String r4 = b;
        Intrinsics.checkNotNullExpressionValue(r4, "TAG");
        r2.a(r3, 5, r4, e.toString());
        return null;
    L14:
        return null;
    }

    @JvmStatic
    @Nullable
    public static final InputStream c(@NotNull HttpURLConnection r4) throws IOException {
        Intrinsics.checkNotNullParameter(r4, "connection");
        if (r4.getResponseCode() != 200) goto L9;
        Uri r0 = Uri.parse(r4.getURL().toString());
        InputStream r1 = r4.getInputStream();
        if (a.d(r0) == false) goto L14;
        b0 r2 = a();     // Catch: IOException -> L11
        String r3 = r0.toString();     // Catch: IOException -> L11
        Intrinsics.checkNotNullExpressionValue(r3, "uri.toString()");     // Catch: IOException -> L11
        return r2.h(r3, new a(r1, r4));
    L14:
        return r1;
    L16:
        return r1;
    L9:
        return null;
    }

    private final boolean d(Uri r6) {
        if (r6 == null) goto L16;
        String r7 = r6.getHost();
        if (r7 == null) goto L16;
        if (Intrinsics.c(r7, "fbcdn.net") == false) goto L9;
    L15:
        return true;
    L9:
        if (kotlin.text.h.y(r7, ".fbcdn.net", false, 2, null) == true) goto L15;
        if (kotlin.text.h.P(r7, "fbcdn", false, 2, null) == false) goto L16;
        if (kotlin.text.h.y(r7, ".akamaihd.net", false, 2, null) == true) goto L15;
    L16:
        return false;
    }
}
