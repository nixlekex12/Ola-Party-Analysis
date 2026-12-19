package com.yy.hiyo.virtualmetabolt;

import com.metabolt.IMTBLogCallback;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.hiyo.virtualmetaboltbase.MetaBoltData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class MetaBoltService implements com.yy.hiyo.virtualmetaboltbase.e, IMTBLogCallback {

    @NotNull
    public static final a g = null;

    @NotNull
    private final Map<String, com.yy.hiyo.virtualmetaboltbase.b> a;

    @NotNull
    private final Object b;
    private boolean c;
    private boolean d;

    @NotNull
    private final kotlin.j f;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.appbase.callback.b<Boolean> {
        final /* synthetic */ MetaBoltService a;
        final /* synthetic */ String b;
        final /* synthetic */ String c;
        final /* synthetic */ com.yy.hiyo.virtualmetaboltbase.b d;

        b(MetaBoltService r1, String r2, String r3, com.yy.hiyo.virtualmetaboltbase.b r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        public static /* synthetic */ void a(MetaBoltService r0, String r1, String r2, com.yy.hiyo.virtualmetaboltbase.b r3) {
            h(r0, r1, r2, r3);
        }

        public static /* synthetic */ void b(com.yy.hiyo.virtualmetaboltbase.b r0) {
            j(r0);
        }

        public static /* synthetic */ void c(com.yy.hiyo.virtualmetaboltbase.b r0) {
            k(r0);
        }

        public static /* synthetic */ void d(com.yy.hiyo.virtualmetaboltbase.b r0) {
            f(r0);
        }

        public static /* synthetic */ void e(com.yy.hiyo.virtualmetaboltbase.b r0, h r1) {
            i(r0, r1);
        }

        private static final void f(com.yy.hiyo.virtualmetaboltbase.b r1) {
            Intrinsics.checkNotNullParameter(r1, "$callback");
            r1.a(null);
        }

        private static final void h(MetaBoltService r2, String r3, String r4, final com.yy.hiyo.virtualmetaboltbase.b r5) {
            Intrinsics.checkNotNullParameter(r2, "this$0");
            Intrinsics.checkNotNullParameter(r3, "$sessionId");
            Intrinsics.checkNotNullParameter(r4, "$token");
            Intrinsics.checkNotNullParameter(r5, "$callback");
            final h r6 = MetaBoltService.l(r2, r3, r4);
            if (r6.w() == false) goto L5;
        L8:
            com.yy.base.logger.m.l("MetaBoltService", "init 初始化成功", new Object[0]);
            MetaBoltService.i(r2).getManagerList().add(r6);
            Runnable r7 = new r(r5, r6);
        L9:
            com.yy.base.taskexecutor.u.W(r7);
            return;
        L5:
            if (r6.m() == true) goto L8;
            com.yy.base.logger.m.l("MetaBoltService", "init 初始化失败", new Object[0]);
            r7 = new s(r5);
            goto L9
        }

        private static final void i(com.yy.hiyo.virtualmetaboltbase.b r1, h r2) {
            Intrinsics.checkNotNullParameter(r1, "$callback");
            Intrinsics.checkNotNullParameter(r2, "$manager");
            r1.a(r2);
        }

        private static final void j(com.yy.hiyo.virtualmetaboltbase.b r1) {
            Intrinsics.checkNotNullParameter(r1, "$callback");
            r1.a(null);
        }

        private static final void k(com.yy.hiyo.virtualmetaboltbase.b r1) {
            Intrinsics.checkNotNullParameter(r1, "$callback");
            r1.a(null);
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(Boolean r1, Object[] r2) {
            g(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r2, @Nullable String r3, @NotNull Object... r4) {
            Intrinsics.checkNotNullParameter(r4, "ext");
            com.yy.base.logger.m.d("MetaBoltService", "init onFail:" + r2 + ' ' + r3, new Object[0]);
            final com.yy.hiyo.virtualmetaboltbase.b r5 = this.d;
            com.yy.base.taskexecutor.u.W(new q(r5));
            MetaBoltService.p(this.a, false);
            MetaBoltService.n(this.a, this.b);
        }

        public void g(@Nullable Boolean r5, @NotNull Object... r6) {
            Intrinsics.checkNotNullParameter(r6, "ext");
            com.yy.base.logger.m.l("MetaBoltService", "init onSuccess:" + r5, new Object[0]);
            if (Intrinsics.c(r5, Boolean.TRUE) == false) goto L5;
            final MetaBoltService r7 = this.a;
            final String r8 = this.c;
            final String r1 = this.b;
            final com.yy.hiyo.virtualmetaboltbase.b r2 = this.d;
            t.c(new o(r7, r8, r1, r2));
        L6:
            MetaBoltService.p(this.a, false);
            MetaBoltService.n(this.a, this.b);
            return;
        L5:
            final com.yy.hiyo.virtualmetaboltbase.b r9 = this.d;
            com.yy.base.taskexecutor.u.W(new p(r9));
            goto L6
        }
    }

    static {
        g = new a(null);
    }

    public MetaBoltService() {
        this.a = new LinkedHashMap();
        this.b = new Object();
        this.f = kotlin.k.b(MetaBoltService$moduleData$2.INSTANCE);
    }

    private static final void A(Map.Entry r1, h r2) {
        Intrinsics.checkNotNullParameter(r1, "$it");
        Intrinsics.checkNotNullParameter(r2, "$manager");
        ((com.yy.hiyo.virtualmetaboltbase.b) r1.getValue()).a(r2);
    }

    private static final void C(Map.Entry r1) {
        Intrinsics.checkNotNullParameter(r1, "$it");
        ((com.yy.hiyo.virtualmetaboltbase.b) r1.getValue()).a(null);
    }

    public static /* synthetic */ void b(com.yy.hiyo.virtualmetaboltbase.b r0, List r1) {
        v(r0, r1);
    }

    public static /* synthetic */ void c(MetaBoltService r0, String r1, com.yy.hiyo.virtualmetaboltbase.b r2, String r3) {
        u(r0, r1, r2, r3);
    }

    public static /* synthetic */ void d(MetaBoltService r0, String r1) {
        z(r0, r1);
    }

    public static /* synthetic */ void e(MetaBoltService r0, String r1) {
        q(r0, r1);
    }

    public static /* synthetic */ void f(Map.Entry r0, h r1) {
        A(r0, r1);
    }

    public static /* synthetic */ void h(Map.Entry r0) {
        C(r0);
    }

    public static final /* synthetic */ MetaBoltData i(MetaBoltService r0) {
        return r0.t();
    }

    public static final /* synthetic */ h l(MetaBoltService r0, String r1, String r2) {
        return r0.x(r1, r2);
    }

    public static final /* synthetic */ void n(MetaBoltService r0, String r1) {
        r0.y(r1);
    }

    public static final /* synthetic */ void p(MetaBoltService r0, boolean r1) {
        r0.c = r1;
    }

    private static final void q(MetaBoltService r4, String r5) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        Intrinsics.checkNotNullParameter(r5, "$sessionId");
        ArrayList r0 = new ArrayList();
        r0.addAll(r4.t().getManagerList());
        ArrayList r1 = new ArrayList();
        Iterator r2 = r0.iterator();
    L4:
        if (r2.hasNext() == false) goto L9;
        Object r3 = r2.next();
        if (Intrinsics.c(((com.yy.hiyo.virtualmetaboltbase.c) r3).getSessionId(), r5) == false) goto L4;
        r1.add(r3);
        goto L4
    L9:
        if ((!r1.isEmpty()) == true) goto L11;
        return;
    L11:
        if ((kotlin.collections.r.h0(r1) instanceof h) == false) goto L13;
        Object r6 = kotlin.collections.r.h0(r1);
        Intrinsics.f(r6, "null cannot be cast to non-null type com.yy.hiyo.virtualmetabolt.MetaBoltManager");
        ((h) r6).u();
    L13:
        r4.t().getManagerList().remove(kotlin.collections.r.h0(r1));
    }

    private final synchronized h s(String r5) {
        monitor-enter(this);
        ArrayList r0 = new ArrayList();     // Catch: Throwable -> L19
        r0.addAll(t().getManagerList());     // Catch: Throwable -> L19
        ArrayList r1 = new ArrayList();     // Catch: Throwable -> L19
        Iterator r2 = r0.iterator();     // Catch: Throwable -> L19
    L5:
        if (r2.hasNext() == false) goto L10;
        Object r3 = r2.next();     // Catch: Throwable -> L19
        if (Intrinsics.c(((com.yy.hiyo.virtualmetaboltbase.c) r3).getSessionId(), r5) == false) goto L5;
        r1.add(r3);     // Catch: Throwable -> L19
        goto L5
    L10:
        if ((!r1.isEmpty()) == true) goto L12;
    L16:
        h r4 = new h();     // Catch: Throwable -> L19
        r4.A(r5);     // Catch: Throwable -> L19
        monitor-exit(this);
        return r4;
    L12:
        if ((kotlin.collections.r.h0(r1) instanceof h) == false) goto L16;
        Object r6 = kotlin.collections.r.h0(r1);     // Catch: Throwable -> L19
        Intrinsics.f(r6, "null cannot be cast to non-null type com.yy.hiyo.virtualmetabolt.MetaBoltManager");     // Catch: Throwable -> L19
        h r7 = (h) r6;     // Catch: Throwable -> L19
        monitor-exit(this);
        return r7;
    L19:
        th = move-exception;
        throw th;
    }

    private final MetaBoltData t() {
        return (MetaBoltData) this.f.getValue();
    }

    private static final void u(MetaBoltService r4, String r5, final com.yy.hiyo.virtualmetaboltbase.b r6, String r7) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        Intrinsics.checkNotNullParameter(r5, "$sessionId");
        Intrinsics.checkNotNullParameter(r6, "$callback");
        Intrinsics.checkNotNullParameter(r7, "$token");
        ArrayList r0 = new ArrayList();
        r0.addAll(r4.t().getManagerList());
        final ArrayList r1 = new ArrayList();
        Iterator r2 = r0.iterator();
    L4:
        if (r2.hasNext() == false) goto L9;
        Object r3 = r2.next();
        if (Intrinsics.c(((com.yy.hiyo.virtualmetaboltbase.c) r3).getSessionId(), r5) == false) goto L4;
        r1.add(r3);
        goto L4
    L9:
        if ((!r1.isEmpty()) == false) goto L15;
        if (((com.yy.hiyo.virtualmetaboltbase.c) kotlin.collections.r.h0(r1)).m() == false) goto L15;
        com.yy.base.taskexecutor.u.W(new j(r6, r1));
        return;
    L15:
        if (r4.c == false) goto L17;
        r4.a.put(r5, r6);
    L17:
        r4.c = true;
        ((com.yy.hiyo.videoeffect.venus.a) ServiceManagerProxy.getService(com.yy.hiyo.videoeffect.venus.a.class)).jK(new b(r4, r7, r5, r6));
    }

    private static final void v(com.yy.hiyo.virtualmetaboltbase.b r1, List r2) {
        Intrinsics.checkNotNullParameter(r1, "$callback");
        Intrinsics.checkNotNullParameter(r2, "$list");
        r1.a((com.yy.hiyo.virtualmetaboltbase.c) kotlin.collections.r.h0(r2));
    }

    private final h x(String r2, String r3) {
        String r0 = ((com.yy.hiyo.videoeffect.venus.a) ServiceManagerProxy.getService(com.yy.hiyo.videoeffect.venus.a.class)).TH();
        h r4 = s(r2);
        r4.x(r0, r3);
        return r4;
    }

    private final void y(final String r2) {
        t.c(new l(this, r2));
    }

    private static final void z(MetaBoltService r5, String r6) {
        Intrinsics.checkNotNullParameter(r5, "this$0");
        Intrinsics.checkNotNullParameter(r6, "$token");
        Object r0 = r5.b;
        monitor-enter(r0);
        Iterator<Map.Entry<String, com.yy.hiyo.virtualmetaboltbase.b>> r1 = r5.a.entrySet().iterator();     // Catch: Throwable -> L17
    L6:
        if (r1.hasNext() == false) goto L14;
        final Map.Entry<String, com.yy.hiyo.virtualmetaboltbase.b> r2 = r1.next();     // Catch: Throwable -> L17
        final h r3 = r5.x(r2.getKey(), r6);     // Catch: Throwable -> L17
        if (r3.w() == true) goto L13;
        if (r3.m() == true) goto L13;
        com.yy.base.taskexecutor.u.W(new n(r2));     // Catch: Throwable -> L17
    L13:
        com.yy.base.taskexecutor.u.W(new m(r2, r3));     // Catch: Throwable -> L17
        goto L6
    L14:
        r5.a.clear();     // Catch: Throwable -> L17
        Unit r7 = Unit.a;     // Catch: Throwable -> L17
        monitor-exit(r0);
        return;
    L17:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.hiyo.virtualmetaboltbase.e
    public void Sv() {
        if (this.d == false) goto L5;
        return;
    L5:
        this.d = true;
        com.yy.base.logger.m.l("MetaBoltService", "initLog", new Object[0]);
        com.metabolt.b.b(this);
    }

    @Override // com.yy.hiyo.virtualmetaboltbase.e
    public void ba(@NotNull final String r4, @NotNull final String r5, @NotNull final com.yy.hiyo.virtualmetaboltbase.b r6) {
        Intrinsics.checkNotNullParameter(r4, "sessionId");
        Intrinsics.checkNotNullParameter(r5, "token");
        Intrinsics.checkNotNullParameter(r6, "callback");
        com.yy.base.logger.m.l("MetaBoltService", "init sessionId:" + r4, new Object[0]);
        Sv();
        t.c(new i(this, r4, r6, r5));
    }

    @Override // com.yy.hiyo.virtualmetaboltbase.e
    public void g7(@NotNull final String r4) {
        Intrinsics.checkNotNullParameter(r4, "sessionId");
        com.yy.base.logger.m.l("MetaBoltService", "destroy sessionId:" + r4, new Object[0]);
        Object r0 = this.b;
        monitor-enter(r0);
        com.yy.hiyo.virtualmetaboltbase.b r1 = this.a.remove(r4);     // Catch: Throwable -> L8
        monitor-exit(r0);
        t.c(new k(this, r4));
        return;
    L8:
        th = move-exception;
        throw th;
    }

    @Override // com.metabolt.IMTBLogCallback
    public void onMTBLog(int r6, @Nullable String r7, @Nullable String r8) {
        if (r6 != 0) goto L5;
        com.yy.base.logger.m.u("MetaBoltService", "onMTBLog " + r6 + ' ' + r7 + ' ' + r8);
        return;
    L5:
        if (r6 != 2) goto L7;
        com.yy.base.logger.m.l("MetaBoltService", "onMTBLog " + r6 + ' ' + r7 + ' ' + r8, new Object[0]);
        return;
    L7:
        if (r6 != 3) goto L9;
        com.yy.base.logger.m.w("MetaBoltService", "onMTBLog " + r6 + ' ' + r7 + ' ' + r8, new Object[0]);
        return;
    L9:
        if (r6 != 4) goto L19;
        com.yy.base.logger.m.d("MetaBoltService", "onMTBLog " + r6 + ' ' + r7 + ' ' + r8, new Object[0]);
        return;
    }
}
