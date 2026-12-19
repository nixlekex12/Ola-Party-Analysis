package com.hiyo.networkokhttp.impl;

import android.content.Context;
import com.hago.kmmbase.KsJsonUtils;
import com.hiyo.grace.Grace;
import com.hiyo.grace.p0;
import com.hiyo.grace.r0;
import com.hiyo.grace.u0;
import com.hiyo.grace.v0;
import com.hiyo.netlibbase.config.g;
import com.hiyo.netlibbase.d;
import com.hiyo.networkokhttp.c;
import com.hiyo.networkokhttp.e;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.z;
import kotlinx.serialization.h;
import okhttp3.OkHttpClient;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class b implements d {

    @NotNull
    public static final a c = null;

    @NotNull
    private static final Map<Grace, e> d = null;

    @NotNull
    private static final Map<e, c> e = null;

    @Nullable
    private com.hiyo.netlibbase.config.d a;

    @Nullable
    private String b;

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
        d = new WeakHashMap();
        e = new WeakHashMap();
    }

    public b() {
    }

    @Override // com.hiyo.netlibbase.d
    @NotNull
    public r0<OkHttpClient> a(@NotNull p0 r29) {
        Intrinsics.checkNotNullParameter(r29, "context");
        r29.d("OkhttpCreator", "get real okhttp begin");
        u0 r2 = r29.b().w();
        String r3 = r29.getConfig();
        a r4 = c;
        monitor-enter(r4);
    L54:
        th = move-exception;
        throw th;
    L5:
        if (Intrinsics.c(this.b, r3) == true) goto L10;
        if (r3 == null) goto L8;
        r29.d("OkhttpCreator", "create new okhttp config");     // Catch: Throwable -> L54
        kotlinx.serialization.json.a r5 = KsJsonUtils.a.a();     // Catch: Throwable -> L54
        com.hiyo.netlibbase.config.d r6 = (com.hiyo.netlibbase.config.d) r5.d(h.b(r5.a(), z.m(com.hiyo.netlibbase.config.d.class)), r3);     // Catch: Throwable -> L54
    L9:
        this.a = r6;     // Catch: Throwable -> L54
        this.b = r3;     // Catch: Throwable -> L54
        goto L10
    L8:
        r6 = new com.hiyo.netlibbase.config.d();     // Catch: Throwable -> L54
    L10:
        Unit r7 = Unit.a;     // Catch: Throwable -> L54
        monitor-exit(r4);
        com.hiyo.netlibbase.config.d r8 = this.a;
        if (r8 != null) goto L15;
        r8 = new com.hiyo.netlibbase.config.d();
    L15:
        v0 r9 = v0.a;
        Object r10 = r29.appContext();
        if ((r10 instanceof Context) == false) goto L18;
        Context r11 = (Context) r10;
    L19:
        g r12 = r8.n(r29, r9.b(r11));
        if (r2.c() == null) goto L22;
        u0.b r13 = r2.c();
        Intrinsics.e(r13);
    L30:
        e r14 = new e(r2.h(), r2.i(), r12.d(), r12.e(), r12.f(), r2.j(), r29.b().Q(), r8.c(), r8.k(), r8.l(), r2.d(), r13, r8.b(), r2.f());
        monitor-enter(r4);
        Map<Grace, e> r15 = d;     // Catch: Throwable -> L51
        e r16 = r15.get(r29.b());     // Catch: Throwable -> L51
        if (r16 == null) goto L36;
        c r17 = e.get(r16);     // Catch: Throwable -> L51
    L35:
        c r18 = r17;     // Catch: Throwable -> L51
        if (r18 != null) goto L41;
        r18 = c.d.a().h(r14.a()).t(r14.h()).A(r14.k()).v(r14.g()).u(r14.f()).k(r14.b()).i(r13.b(), r13.a()).m(r14.d()).x(r14.i()).y(r14.j()).l(r14.c()).n(r14.e()).e(r29);     // Catch: Throwable -> L51
        Map<e, c> r19 = e;     // Catch: Throwable -> L51
        Intrinsics.e(r18);     // Catch: Throwable -> L51
        r19.put(r14, r18);     // Catch: Throwable -> L51
        r15.put(r29.b(), r14);     // Catch: Throwable -> L51
        String r20 = "OkhttpCreator";
        String r21 = "new okhttp for cache key: " + r14;     // Catch: Throwable -> L51
    L39:
        r29.d(r20, r21);     // Catch: Throwable -> L51
    L46:
        if (r29.isDebuggable() == false) goto L48;
        r29.d("OkhttpCreator", "getRealOkHttp, key map size: " + r15.size() + ", data map size:" + e.size());     // Catch: Throwable -> L51
    L48:
        monitor-exit(r4);
        r29.d("OkhttpCreator", "get real okhttp end");
        return r18;
    L41:
        if (Intrinsics.c(r18.e(), r29.b()) == true) goto L43;
    L44:
        r18 = r18.f().h(r14.a()).t(r14.h()).A(r14.k()).v(r14.g()).u(r14.f()).k(r14.b()).i(r13.b(), r13.a()).m(r14.d()).x(r14.i()).y(r14.j()).l(r14.c()).n(r14.e()).e(r29);     // Catch: Throwable -> L51
        Map<e, c> r22 = e;     // Catch: Throwable -> L51
        Intrinsics.e(r18);     // Catch: Throwable -> L51
        r22.put(r14, r18);     // Catch: Throwable -> L51
        r15.put(r29.b(), r14);     // Catch: Throwable -> L51
        r20 = "OkhttpCreator";
        r21 = "update okhttp for cache, key: " + r14;     // Catch: Throwable -> L51
        goto L39
    L43:
        if (Intrinsics.c(r16, r14) == true) goto L46;
    L36:
        r17 = e.get(r14);     // Catch: Throwable -> L51
    L51:
        th = move-exception;
        throw th;
    L22:
        com.hiyo.netlibbase.config.b r23 = r8.q();
        int r24 = 5;
        if (r23 == null) goto L25;
        int r25 = r23.b();
    L26:
        com.hiyo.netlibbase.config.b r26 = r8.q();
        if (r26 == null) goto L29;
        r24 = r26.a();
    L29:
        r13 = new u0.b(r25, r24);
        goto L30
    L25:
        r25 = 5;
        goto L26
    L18:
        r11 = null;
        goto L19
    }
}
