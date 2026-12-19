package com.hiyo.networkcronet.impl;

import android.content.Context;
import com.hago.kmmbase.KsJsonUtils;
import com.hiyo.grace.Grace;
import com.hiyo.grace.p0;
import com.hiyo.grace.r0;
import com.hiyo.grace.u0;
import com.hiyo.grace.v0;
import com.hiyo.netlibbase.config.g;
import com.hiyo.networkcronet.k;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.z;
import kotlinx.serialization.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class e implements com.hiyo.netlibbase.d {

    @NotNull
    public static final a c = null;

    @NotNull
    private static final Map<Grace, com.hiyo.networkcronet.a> d = null;

    @NotNull
    private static final Map<com.hiyo.networkcronet.a, k> e = null;

    @Nullable
    private com.hiyo.netlibbase.config.c a;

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

    public e() {
    }

    @Override // com.hiyo.netlibbase.d
    @NotNull
    public r0<org.chromium.net.d> a(@NotNull p0 r24) {
        Intrinsics.checkNotNullParameter(r24, "context");
        r24.d("CronetCreator", "get real cronet begin");
        u0 r2 = r24.b().w();
        String r3 = r24.getConfig();
        a r4 = c;
        monitor-enter(r4);
    L45:
        th = move-exception;
        throw th;
    L5:
        if (Intrinsics.c(this.b, r3) == true) goto L12;
        if (r3 == null) goto L10;
        r24.d("CronetCreator", "create new cronet config");     // Catch: Throwable -> L45
        kotlinx.serialization.json.a r5 = KsJsonUtils.a.a();     // Catch: Throwable -> L45
        com.hiyo.netlibbase.config.c r6 = (com.hiyo.netlibbase.config.c) r5.d(h.b(r5.a(), z.g(com.hiyo.netlibbase.config.c.class)), r3);     // Catch: Throwable -> L45
        if (r6 != null) goto L11;
        r6 = new com.hiyo.netlibbase.config.c();     // Catch: Throwable -> L45
    L11:
        this.a = r6;     // Catch: Throwable -> L45
        this.b = r3;     // Catch: Throwable -> L45
        goto L12
    L10:
        r6 = new com.hiyo.netlibbase.config.c();     // Catch: Throwable -> L45
    L12:
        Unit r7 = Unit.a;     // Catch: Throwable -> L45
        monitor-exit(r4);
        com.hiyo.netlibbase.config.c r8 = this.a;
        if (r8 != null) goto L17;
        r8 = new com.hiyo.netlibbase.config.c();
    L17:
        v0 r9 = v0.a;
        Object r10 = r24.appContext();
        if ((r10 instanceof Context) == false) goto L20;
        Context r11 = (Context) r10;
    L21:
        g r12 = r8.n(r24, r9.b(r11));
        com.hiyo.networkcronet.a r15 = new com.hiyo.networkcronet.a(r2.h(), r2.i(), r12.d(), r12.e(), r12.f(), r8.s(), r8.b(), r8.c(), r2.d(), r8.r(), r8.k(), r8.l(), r8.q());
        monitor-enter(r4);
        Map<Grace, com.hiyo.networkcronet.a> r13 = d;     // Catch: Throwable -> L42
        com.hiyo.networkcronet.a r14 = r13.get(r24.b());     // Catch: Throwable -> L42
        if (r14 == null) goto L27;
        k r16 = e.get(r14);     // Catch: Throwable -> L42
    L26:
        k r17 = r16;     // Catch: Throwable -> L42
        if (r17 != null) goto L30;
        r17 = k.d.a().f(r15.a()).o(r15.i()).u(r15.m()).t(r15.l()).q(r15.g()).p(r15.f()).n(r15.h()).i(r15.c()).j(r15.d()).h(r15.b()).r(r15.j()).s(r15.k()).k(r15.e()).d(r24);     // Catch: Throwable -> L42
        Map<com.hiyo.networkcronet.a, k> r18 = e;     // Catch: Throwable -> L42
        Intrinsics.e(r17);     // Catch: Throwable -> L42
        r18.put(r15, r17);     // Catch: Throwable -> L42
        r13.put(r24.b(), r15);     // Catch: Throwable -> L42
        String r19 = "CronetCreator";
        String r1 = "new cronet for cache, key: " + r15;     // Catch: Throwable -> L42
    L34:
        r24.d(r19, r1);     // Catch: Throwable -> L42
    L37:
        if (r24.isDebuggable() == false) goto L39;
        r24.d("CronetCreator", "getRealCronet, key map size: " + r13.size() + ", data map size:" + e.size());     // Catch: Throwable -> L42
    L39:
        monitor-exit(r4);
        r24.d("CronetCreator", "get real cronet end");
        return r17;
    L30:
        if (Intrinsics.c(r17.e(), r24.b()) == true) goto L32;
    L33:
        r17 = r17.f().f(r15.a()).o(r15.i()).u(r15.m()).t(r15.l()).q(r15.g()).p(r15.f()).n(r15.h()).i(r15.c()).j(r15.d()).h(r15.b()).r(r15.j()).s(r15.k()).k(r15.e()).d(r24);     // Catch: Throwable -> L42
        Map<com.hiyo.networkcronet.a, k> r20 = e;     // Catch: Throwable -> L42
        Intrinsics.e(r17);     // Catch: Throwable -> L42
        r20.put(r15, r17);     // Catch: Throwable -> L42
        r13.put(r24.b(), r15);     // Catch: Throwable -> L42
        r19 = "CronetCreator";
        r1 = "update cronet for cache, key: " + r15;     // Catch: Throwable -> L42
        goto L34
    L32:
        if (Intrinsics.c(r14, r15) == true) goto L37;
    L27:
        r16 = e.get(r15);     // Catch: Throwable -> L42
    L42:
        th = move-exception;
        throw th;
    L20:
        r11 = null;
        goto L21
    }
}
