package com.yy.mobile.framework.revenuesdk.baseapi.reporter.trace;

import com.yy.mobile.framework.revenuesdk.baseapi.reporter.c;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.j0;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class b {

    @NotNull
    public static final a b = null;

    @NotNull
    private static final b c = null;

    @Nullable
    private static com.yy.mobile.framework.revenuesdk.baseapi.reporter.b d;

    @NotNull
    private static String e;

    @NotNull
    private static String f;

    @NotNull
    private static String g;

    @NotNull
    private Map<String, Map<String, com.yy.mobile.framework.revenuesdk.baseapi.reporter.trace.a>> a;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final String a() {
            return b.a();
        }

        @NotNull
        public final String b() {
            return b.b();
        }

        @JvmStatic
        @NotNull
        public final b c() {
            return b.c();
        }

        @NotNull
        public final String d() {
            return b.d();
        }

        @JvmStatic
        public final void e(@NotNull c r2, @NotNull String r3) {
            Intrinsics.checkNotNullParameter(r2, "config");
            Intrinsics.checkNotNullParameter(r3, "clientVer");
            b.g(r2.c());
            g(r3);
            f(r2.a());
        }

        public final void f(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            b.e(r2);
        }

        public final void g(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            b.f(r2);
        }

        public final void h(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            b.h(r2);
        }
    }

    static {
        b = new a(null);
        c = new b();
        e = "";
        f = "";
        g = "";
    }

    private b() {
        this.a = new LinkedHashMap();
    }

    public static final /* synthetic */ String a() {
        return g;
    }

    public static final /* synthetic */ String b() {
        return f;
    }

    public static final /* synthetic */ b c() {
        return c;
    }

    public static final /* synthetic */ String d() {
        return e;
    }

    public static final /* synthetic */ void e(String r0) {
        g = r0;
    }

    public static final /* synthetic */ void f(String r0) {
        f = r0;
    }

    public static final /* synthetic */ void g(com.yy.mobile.framework.revenuesdk.baseapi.reporter.b r0) {
        d = r0;
    }

    public static final /* synthetic */ void h(String r0) {
        e = r0;
    }

    @JvmStatic
    @NotNull
    public static final b l() {
        return b.c();
    }

    @JvmStatic
    public static final void m(@NotNull c r1, @NotNull String r2) {
        b.e(r1, r2);
    }

    public final void i(@NotNull com.yy.mobile.framework.revenuesdk.baseapi.reporter.trace.a r4) {
        Intrinsics.checkNotNullParameter(r4, "info");
        Map<String, String> r0 = com.yy.mobile.framework.revenuesdk.baseapi.reporter.trace.a.D.a(r4);
        com.yy.mobile.framework.revenuesdk.baseapi.reporter.b r1 = d;
        if (r1 == null) goto L5;
        r1.b("hagopaydata", r0);
    L5:
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.f("Revenue.TraceReport", "TraceReport doReport() " + r4.a());
    }

    @NotNull
    public final String j() {
        String r0 = com.yy.mobile.framework.revenuesdk.baseapi.utils.b.a();
        Intrinsics.checkNotNullExpressionValue(r0, "newPageId()");
        e = r0;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.f("Revenue.TraceReport", "TraceReport generatePageId()");
        return e;
    }

    @Nullable
    public final synchronized com.yy.mobile.framework.revenuesdk.baseapi.reporter.trace.a k(@NotNull String r4, @NotNull String r5) {
        monitor-enter(this);
        Intrinsics.checkNotNullParameter(r4, "key");     // Catch: Throwable -> L9
        Intrinsics.checkNotNullParameter(r5, "traceId");     // Catch: Throwable -> L9
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.f("Revenue.TraceReport", "TraceReport getCacheInfo() " + r5 + ' ' + r4);     // Catch: Throwable -> L9
        Map<String, com.yy.mobile.framework.revenuesdk.baseapi.reporter.trace.a> r6 = this.a.get(r5);     // Catch: Throwable -> L9
        if (r6 != null) goto L6;
        r6 = j0.h();     // Catch: Throwable -> L9
    L6:
        com.yy.mobile.framework.revenuesdk.baseapi.reporter.trace.a r7 = r6.get(r4);     // Catch: Throwable -> L9
        monitor-exit(this);
        return r7;
    L9:
        th = move-exception;
        throw th;
    }

    public final synchronized void n(@NotNull String r4, @NotNull String r5, @NotNull com.yy.mobile.framework.revenuesdk.baseapi.reporter.trace.a r6) {
        monitor-enter(this);
        Intrinsics.checkNotNullParameter(r4, "key");     // Catch: Throwable -> L9
        Intrinsics.checkNotNullParameter(r5, "traceId");     // Catch: Throwable -> L9
        Intrinsics.checkNotNullParameter(r6, "info");     // Catch: Throwable -> L9
        Map<String, com.yy.mobile.framework.revenuesdk.baseapi.reporter.trace.a> r0 = this.a.get(r5);     // Catch: Throwable -> L9
        if (r0 != null) goto L6;
        r0 = new LinkedHashMap();     // Catch: Throwable -> L9
    L6:
        r0.put(r4, r6);     // Catch: Throwable -> L9
        this.a.put(r5, r0);     // Catch: Throwable -> L9
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.f("Revenue.TraceReport", "TraceReport setCacheInfo() " + r5 + ' ' + r4 + ' ' + r6.a());     // Catch: Throwable -> L9
        monitor-exit(this);
        return;
    L9:
        th = move-exception;
        throw th;
    }
}
