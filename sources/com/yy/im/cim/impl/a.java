package com.yy.im.cim.impl;

import android.content.Context;
import com.yy.base.logger.m;
import com.yy.im.cim.CIMProxy;
import com.yy.im.cim.service.b;
import com.yy.im.cim.service.c;
import com.yy.im.cim.service.d;
import com.yy.im.cim.service.f;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kmm.com.hummer.im.g;
import kmm.com.hummer.im.model.id.e;
import kmm.com.hummer.im.service.MQService;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.z;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class a implements com.yy.im.cim.a {

    @NotNull
    public static final C2562a d = null;

    @Nullable
    private b a;

    @NotNull
    private final Map<CIMProxy.f0, g> b;

    @NotNull
    private final Map<e, CIMProxy.g0> c;

    /* JADX INFO: renamed from: com.yy.im.cim.impl.a$a, reason: collision with other inner class name */
    public static final class C2562a {
        private C2562a() {
        }

        public /* synthetic */ C2562a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        d = new C2562a(null);
    }

    public a() {
        this.b = new LinkedHashMap();
        this.c = new LinkedHashMap();
    }

    @Override // com.yy.im.cim.a
    @Nullable
    public <Service extends com.yy.im.cim.service.a> Service U(@NotNull Class<Service> r3) {
        Intrinsics.checkNotNullParameter(r3, "serviceClass");
        if (Intrinsics.c(r3, b.class) == false) goto L7;
        Service r4 = this.a;
    L5:
        Intrinsics.f(r4, "null cannot be cast to non-null type Service of com.yy.im.cim.impl.KMMApiService.getService");
        return r4;
    L7:
        if (Intrinsics.c(r3, f.class) == false) goto L10;
        r4 = CIMProxy.c0.b.a();
        goto L5
    L10:
        if (Intrinsics.c(r3, d.class) == false) goto L13;
        return new CIMProxy.m((MQService) kmm.com.hummer.im.e.d(z.b(MQService.class)));
    L13:
        if (Intrinsics.c(r3, c.class) == false) goto L16;
        return new CIMProxy.c((kmm.com.hummer.im.service.b) kmm.com.hummer.im.e.d(z.b(kmm.com.hummer.im.service.b.class)));
    L16:
        if (Intrinsics.c(r3, com.yy.im.cim.service.e.class) == true) goto L23;
        m.d("KMMApiService", "getService fail", new Object[0]);
        return null;
    L23:
        return new CIMProxy.w((kmm.com.hummer.im.service.c) kmm.com.hummer.im.e.d(z.b(kmm.com.hummer.im.service.c.class)));
    }

    @Override // com.yy.im.cim.a
    public void a(long r9, @NotNull String r11, @Nullable Set<String> r12, @Nullable CIMProxy.e r13) {
        Intrinsics.checkNotNullParameter(r11, "region");
        if (r13 == null) goto L5;
        kmm.com.hummer.im.a r14 = com.yy.im.cim.b.a.m(r13);
    L6:
        kmm.com.hummer.im.e.i(r9, r11, r12, null, r14, 8, null);
        return;
    L5:
        r14 = null;
        goto L6
    }

    @Override // com.yy.im.cim.a
    public void b(@Nullable CIMProxy.e r2) {
        if (r2 == null) goto L4;
        kmm.com.hummer.im.a r3 = com.yy.im.cim.b.a.m(r2);
    L5:
        kmm.com.hummer.im.e.b(r3);
        return;
    L4:
        r3 = null;
        goto L5
    }

    @Override // com.yy.im.cim.a
    public void c(@NotNull CIMProxy.f0 r3) {
        Intrinsics.checkNotNullParameter(r3, "listener");
        g r0 = com.yy.im.cim.b.a.n(r3);
        kmm.com.hummer.im.e.a(r0);
        this.b.put(r3, r0);
    }

    @Override // com.yy.im.cim.a
    public void d(@NotNull Context r2, long r3) {
        Intrinsics.checkNotNullParameter(r2, "appContext");
        kmm.com.hummer.im.e.g(r2, r3, null);
    }

    @Override // com.yy.im.cim.a
    @Nullable
    public CIMProxy.g0 e() {
        e r0 = kmm.com.hummer.im.e.c();
        if (r0 == null) goto L15;
        Map<e, CIMProxy.g0> r1 = this.c;
        monitor-enter(r1);
        CIMProxy.g0 r2 = this.c.get(r0);     // Catch: Throwable -> L12
        if (r2 != null) goto L9;
        r2 = com.yy.im.cim.b.a.l(r0);     // Catch: Throwable -> L12
        this.c.put(r0, r2);     // Catch: Throwable -> L12
    L9:
        Unit r3 = Unit.a;     // Catch: Throwable -> L12
        monitor-exit(r1);
        return r2;
    L12:
        th = move-exception;
        throw th;
    L15:
        return null;
    }

    @Override // com.yy.im.cim.a
    public void f(@NotNull CIMProxy.f0 r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        g r3 = this.b.remove(r2);
        if (r3 != null) goto L5;
        return;
    L5:
        kmm.com.hummer.im.e.k(r3);
    }

    @Override // com.yy.im.cim.a
    public void g(@NotNull b r2) {
        Intrinsics.checkNotNullParameter(r2, "channel");
        this.a = r2;
        kmm.com.hummer.im.e.j(com.yy.im.cim.b.a.u(r2));
    }

    @Override // com.yy.im.cim.a
    @NotNull
    public CIMProxy.State getState() {
        return com.yy.im.cim.b.a.j(kmm.com.hummer.im.e.e());
    }

    @Override // com.yy.im.cim.a
    @NotNull
    public String h() {
        return kmm.com.hummer.im.e.f();
    }
}
