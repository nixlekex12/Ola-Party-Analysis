package com.facebook.internal;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.VisibleForTesting;
import com.facebook.FacebookException;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class e0 {

    @NotNull
    public static final e0 a = null;

    @Nullable
    private static Handler b;

    @NotNull
    private static final h1 c = null;

    @NotNull
    private static final h1 d = null;

    @NotNull
    private static final Map<d, c> e = null;

    @Metadata
    private static final class a implements Runnable {

        @NotNull
        private final d a;
        private final boolean b;

        public a(@NotNull d r2, boolean r3) {
            Intrinsics.checkNotNullParameter(r2, "key");
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L18;
            return;
        L18:
        L13:
            th = move-exception;
            com.facebook.internal.instrument.crashshield.a.b(th, this);
            return;
        L6:
            if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L16;
            return;
        L16:
            e0.c(e0.a, this.a, this.b);     // Catch: Throwable -> L10
            return;
        L10:
            th = move-exception;
            com.facebook.internal.instrument.crashshield.a.b(th, this);     // Catch: Throwable -> L13
        }
    }

    @Metadata
    private static final class b implements Runnable {

        @NotNull
        private final d a;

        public b(@NotNull d r2) {
            Intrinsics.checkNotNullParameter(r2, "key");
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L18;
            return;
        L18:
        L13:
            th = move-exception;
            com.facebook.internal.instrument.crashshield.a.b(th, this);
            return;
        L6:
            if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L16;
            return;
        L16:
            e0.b(e0.a, this.a);     // Catch: Throwable -> L10
            return;
        L10:
            th = move-exception;
            com.facebook.internal.instrument.crashshield.a.b(th, this);     // Catch: Throwable -> L13
        }
    }

    @Metadata
    @VisibleForTesting
    public static final class c {

        @NotNull
        private f0 a;

        @Nullable
        private h1.b b;
        private boolean c;

        public c(@NotNull f0 r2) {
            Intrinsics.checkNotNullParameter(r2, "request");
            this.a = r2;
        }

        @NotNull
        public final f0 a() {
            return this.a;
        }

        @Nullable
        public final h1.b b() {
            return this.b;
        }

        public final boolean c() {
            return this.c;
        }

        public final void d(boolean r1) {
            this.c = r1;
        }

        public final void e(@NotNull f0 r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            this.a = r2;
        }

        public final void f(@Nullable h1.b r1) {
            this.b = r1;
        }
    }

    @Metadata
    @VisibleForTesting
    public static final class d {

        @NotNull
        public static final a c = null;

        @NotNull
        private Uri a;

        @NotNull
        private Object b;

        @Metadata
        public static final class a {
            private a() {
            }

            public /* synthetic */ a(DefaultConstructorMarker r1) {
                this();
            }
        }

        static {
            c = new a(null);
        }

        public d(@NotNull Uri r2, @NotNull Object r3) {
            Intrinsics.checkNotNullParameter(r2, "uri");
            Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.TAG);
            this.a = r2;
            this.b = r3;
        }

        @NotNull
        public final Object a() {
            return this.b;
        }

        @NotNull
        public final Uri b() {
            return this.a;
        }

        public boolean equals(@Nullable Object r4) {
            if (r4 != null) goto L5;
            return false;
        L5:
            if ((r4 instanceof d) == false) goto L13;
            d r5 = (d) r4;
            if (r5.a == this.a) goto L9;
            return false;
        L9:
            if (r5.b == this.b) goto L11;
            return false;
        L11:
            return true;
        L13:
            return false;
        }

        public int hashCode() {
            return ((1073 + this.a.hashCode()) * 37) + this.b.hashCode();
        }
    }

    static {
        a = new e0();
        c = new h1(8, null, 2, null);
        d = new h1(2, null, 2, null);
        e = new HashMap();
    }

    private e0() {
    }

    public static /* synthetic */ void a(f0 r0, Exception r1, boolean r2, Bitmap r3, f0.b r4) {
        l(r0, r1, r2, r3, r4);
    }

    public static final /* synthetic */ void b(e0 r0, d r1) {
        r0.e(r1);
    }

    public static final /* synthetic */ void c(e0 r0, d r1, boolean r2) {
        r0.m(r1, r2);
    }

    @JvmStatic
    public static final boolean d(@NotNull f0 r4) {
        Intrinsics.checkNotNullParameter(r4, "request");
        d r0 = new d(r4.c(), r4.b());
        Map<d, c> r5 = e;
        monitor-enter(r5);
        c r1 = r5.get(r0);     // Catch: Throwable -> L16
        boolean r2 = true;
        if (r1 == null) goto L12;
        h1.b r3 = r1.b();     // Catch: Throwable -> L16
        if (r3 != null) goto L9;
    L11:
        r1.d(true);     // Catch: Throwable -> L16
    L13:
        Unit r6 = Unit.a;     // Catch: Throwable -> L16
        monitor-exit(r5);
        return r2;
    L9:
        if (r3.cancel() == false) goto L11;
        r5.remove(r0);     // Catch: Throwable -> L16
        goto L13
    L12:
        r2 = false;
    L16:
        th = move-exception;
        throw th;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [int] */
    /* JADX WARN: Type inference failed for: r4v9 */
    private final void e(d r11) {
        ?? r0 = 0;
        InputStream r1 = null;
        r0 = 0;
        Bitmap r2 = null;
        boolean r3 = true;
        URLConnection r4 = new URL(r11.b().toString()).openConnection();     // Catch: Throwable -> L48 IOException -> L52
        if (r4 == null) goto L47;
        HttpURLConnection r5 = (HttpURLConnection) r4;     // Catch: Throwable -> L48 IOException -> L52
        r5.setInstanceFollowRedirects(false);     // Catch: Throwable -> L42 IOException -> L44
        ?? r6 = r5.getResponseCode();     // Catch: Throwable -> L42 IOException -> L44
        if (r6 != 200(0xc8, float:2.8E-43)) goto L9;
        InputStream r7 = h0.c(r5);     // Catch: Throwable -> L42 IOException -> L44
        Bitmap r8 = BitmapFactory.decodeStream(r7);     // Catch: Throwable -> L23 IOException -> L25
        Exception r9 = null;
    L40:
        r1 = r7;
    L41:
        z0.j(r1);
        z0.r(r5);
        r2 = r8;
    L55:
        if (r3 == false) goto L64;
        k(r11, r9, r2, false);
        return;
    L64:
        return;
    L9:
        if (r6 != 301(0x12d, float:4.22E-43)) goto L11;
    L59:
        String r10 = r5.getHeaderField("location");     // Catch: IOException -> L35 Throwable -> L42
        if (z0.e0(r10) == true) goto L34;
        Uri r12 = Uri.parse(r10);     // Catch: IOException -> L35 Throwable -> L42
        u0 r13 = u0.a;     // Catch: IOException -> L35 Throwable -> L42
        u0.a(r11.b(), r12);     // Catch: IOException -> L35 Throwable -> L42
        c r14 = n(r11);     // Catch: IOException -> L35 Throwable -> L42
        if (r14 == null) goto L34;
        if (r14.c() == true) goto L34;
        f0 r15 = r14.a();     // Catch: IOException -> L35 Throwable -> L42
        Intrinsics.checkNotNullExpressionValue(r12, "redirectUri");     // Catch: IOException -> L35 Throwable -> L42
        g(r15, new d(r12, r11.a()), false);     // Catch: IOException -> L35 Throwable -> L42
    L34:
        r8 = null;
        r9 = null;
        r3 = false;
    L35:
        e = e;
        r6 = 0;
        r3 = false;
    L54:
        z0.j(r6);
        z0.r(r5);
        r9 = e;
        goto L55
    L11:
        if (r6 == 302(0x12e, float:4.23E-43)) goto L59;
        r7 = r5.getErrorStream();     // Catch: Throwable -> L42 IOException -> L44
        StringBuilder r16 = new StringBuilder();     // Catch: Throwable -> L23 IOException -> L25
        if (r7 == null) goto L20;
        InputStreamReader r17 = new InputStreamReader(r7);     // Catch: Throwable -> L23 IOException -> L25
        char[] r18 = new char[TJ.FLAG_FORCESSE3];     // Catch: Throwable -> L23 IOException -> L25
    L16:
        int r19 = r17.read(r18, 0, TJ.FLAG_FORCESSE3);     // Catch: Throwable -> L23 IOException -> L25
        if (r19 <= 0) goto L19;
        r16.append(r18, 0, r19);     // Catch: Throwable -> L23 IOException -> L25
        goto L16
    L19:
        z0.j(r17);     // Catch: Throwable -> L23 IOException -> L25
    L21:
        r9 = new FacebookException(r16.toString());     // Catch: Throwable -> L23 IOException -> L25
        r8 = null;
        goto L40
    L20:
        r16.append("Unexpected error while downloading an image.");     // Catch: Throwable -> L23 IOException -> L25
    L25:
        e = e;
    L23:
        th = th;
        r0 = r6;
    L50:
        z0.j(r0);
        z0.r(r5);
        throw th;
    L44:
        e = e;
        r6 = 0;
    L42:
        th = th;
        goto L50
    L47:
        throw new NullPointerException("null cannot be cast to non-null type java.net.HttpURLConnection");     // Catch: Throwable -> L48 IOException -> L52
    L52:
        e = e;
        r5 = null;
        r6 = 0;
    L48:
        th = th;
        r5 = null;
        goto L50
    }

    @JvmStatic
    public static final void f(@Nullable f0 r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        d r0 = new d(r4.c(), r4.b());
        Map<d, c> r1 = e;
        monitor-enter(r1);
        c r2 = r1.get(r0);     // Catch: Throwable -> L17
        if (r2 == null) goto L13;
        r2.e(r4);     // Catch: Throwable -> L17
        r2.d(false);     // Catch: Throwable -> L17
        h1.b r5 = r2.b();     // Catch: Throwable -> L17
        if (r5 == null) goto L15;
        r5.a();     // Catch: Throwable -> L17
    L12:
        Unit r6 = Unit.a;     // Catch: Throwable -> L17
    L15:
        monitor-exit(r1);
        return;
    L13:
        a.g(r4, r0, r4.d());     // Catch: Throwable -> L17
    L17:
        th = move-exception;
        throw th;
    }

    private final void g(f0 r3, d r4, boolean r5) {
        i(r3, r4, d, new a(r4, r5));
    }

    private final void h(f0 r3, d r4) {
        i(r3, r4, c, new b(r4));
    }

    private final void i(f0 r4, d r5, h1 r6, Runnable r7) {
        Map<d, c> r0 = e;
        monitor-enter(r0);
        c r1 = new c(r4);     // Catch: Throwable -> L7
        r0.put(r5, r1);     // Catch: Throwable -> L7
        r1.f(h1.f(r6, r7, false, 2, null));     // Catch: Throwable -> L7
        Unit r8 = Unit.a;     // Catch: Throwable -> L7
        monitor-exit(r0);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    private final synchronized Handler j() {
        monitor-enter(this);
    L9:
        th = move-exception;
        throw th;
    L4:
        if (b != null) goto L6;
        b = new Handler(Looper.getMainLooper());     // Catch: Throwable -> L9
    L6:
        Handler r0 = b;     // Catch: Throwable -> L9
        monitor-exit(this);
        return r0;
    }

    private final void k(d r8, final Exception r9, final Bitmap r10, final boolean r11) {
        c r12 = n(r8);
        if (r12 != null) goto L5;
        return;
    L5:
        if (r12.c() == true) goto L18;
        final f0 r2 = r12.a();
        if (r2 != null) goto L9;
        f0.b r13 = null;
    L10:
        final f0.b r6 = r13;
        if (r6 == null) goto L19;
        Handler r14 = j();
        if (r14 == null) goto L20;
        r14.post(new d0(r2, r9, r11, r10, r6));
        return;
    L20:
        return;
    L19:
        return;
    L9:
        r13 = r2.a();
        goto L10
    }

    private static final void l(f0 r1, Exception r2, boolean r3, Bitmap r4, f0.b r5) {
        Intrinsics.checkNotNullParameter(r1, "$request");
        r5.a(new g0(r1, r2, r3, r4));
    }

    private final void m(d r4, boolean r5) {
        boolean r0 = false;
        f0 r1 = null;
        if (r5 == false) goto L9;
        u0 r6 = u0.a;
        Uri r7 = u0.c(r4.b());
        if (r7 == null) goto L9;
        InputStream r8 = h0.b(r7);
        if (r8 == null) goto L10;
        r0 = true;
    L10:
        if (r0 == true) goto L12;
        h0 r9 = h0.a;
        r8 = h0.b(r4.b());
    L12:
        if (r8 == null) goto L14;
        Bitmap r2 = BitmapFactory.decodeStream(r8);
        z0.j(r8);
        k(r4, null, r2, r0);
        return;
    L14:
        c r10 = n(r4);
        if (r10 == null) goto L18;
        r1 = r10.a();
    L18:
        if (r10 != null) goto L20;
        return;
    L20:
        if (r10.c() == true) goto L26;
        if (r1 == null) goto L27;
        h(r1, r4);
        return;
    L27:
        return;
    L26:
        return;
    L9:
        r8 = null;
        goto L10
    }

    private final c n(d r2) {
        Map<d, c> r0 = e;
        monitor-enter(r0);
        c r3 = r0.remove(r2);     // Catch: Throwable -> L7
        monitor-exit(r0);
        return r3;
    L7:
        th = move-exception;
        throw th;
    }
}
