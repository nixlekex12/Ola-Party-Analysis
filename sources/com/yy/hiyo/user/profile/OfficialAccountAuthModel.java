package com.yy.hiyo.user.profile;

import androidx.annotation.AnyThread;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.data.OfficialAccountAuthDBBean;
import com.yy.appbase.service.ServiceManagerProxy;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.bbs.srv.mgr.GetOfficialAccountReq;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class OfficialAccountAuthModel implements com.yy.framework.core.t {

    @NotNull
    private final Object a;
    private volatile long b;

    @NotNull
    private volatile Set<Long> c;

    @NotNull
    private final Object d;
    private boolean f;

    @NotNull
    private final List<Function1<Boolean, Unit>> g;

    /* JADX INFO: renamed from: com.yy.hiyo.user.profile.OfficialAccountAuthModel$1, reason: invalid class name */
    @SourceDebugExtension
    static final class AnonymousClass1 extends Lambda implements Function1<com.yy.appbase.service.o, Unit> {
        final /* synthetic */ OfficialAccountAuthModel this$0;

        /* JADX INFO: renamed from: com.yy.hiyo.user.profile.OfficialAccountAuthModel$1$a */
        @SourceDebugExtension
        public static final class a implements Runnable {
            final /* synthetic */ OfficialAccountAuthModel a;
            final /* synthetic */ ArrayList b;

            public a(OfficialAccountAuthModel r1, ArrayList r2) {
                this.a = r1;
                this.b = r2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                Object r0 = OfficialAccountAuthModel.c(this.a);
                monitor-enter(r0);
                com.yy.base.logger.m.l("OfficialAccountAuthMode", "get officialAccountUidSet from db", new Object[0]);     // Catch: Throwable -> L29
                Intrinsics.checkNotNullExpressionValue(this.b, "officialAccountAuthDBBeanList");     // Catch: Throwable -> L29
                Object r1 = kotlin.collections.r.j0(this.b);     // Catch: Throwable -> L29
                if ((r1 instanceof OfficialAccountAuthDBBean) == false) goto L7;
                OfficialAccountAuthDBBean r2 = (OfficialAccountAuthDBBean) r1;     // Catch: Throwable -> L29
            L9:
                if (r2 == null) goto L11;
                long r3 = r2.getUpdateTimeMills();     // Catch: Throwable -> L29
            L13:
                if (r3 != 0) goto L15;
            L27:
                monitor-exit(r0);
                return;
            L15:
                if (r3 <= OfficialAccountAuthModel.a(this.a)) goto L27;
                Intrinsics.checkNotNullExpressionValue(this.b, "officialAccountAuthDBBeanList");     // Catch: Throwable -> L29
                ArrayList r4 = this.b;     // Catch: Throwable -> L29
                ArrayList r5 = new ArrayList();     // Catch: Throwable -> L29
                Iterator r6 = r4.iterator();     // Catch: Throwable -> L29
            L19:
                if (r6.hasNext() == false) goto L26;
                Object r7 = r6.next();     // Catch: Throwable -> L29
                if ((r7 instanceof OfficialAccountAuthDBBean) == false) goto L23;
                Long r8 = Long.valueOf(((OfficialAccountAuthDBBean) r7).uid);     // Catch: Throwable -> L29
            L24:
                if (r8 == null) goto L19;
                r5.add(r8);     // Catch: Throwable -> L29
                goto L19
            L23:
                r8 = null;
                goto L24
            L26:
                HashSet r9 = kotlin.collections.r.S0(r5);     // Catch: Throwable -> L29
                OfficialAccountAuthModel.f(this.a, r3);     // Catch: Throwable -> L29
                OfficialAccountAuthModel.g(this.a, r9);     // Catch: Throwable -> L29
                Unit r10 = Unit.a;     // Catch: Throwable -> L29
                goto L27
            L11:
                r3 = 0;
                goto L13
            L7:
                r2 = null;
            L29:
                th = move-exception;
                throw th;
            }
        }

        AnonymousClass1(OfficialAccountAuthModel r1) {
            this.this$0 = r1;
            super(1);
        }

        public static /* synthetic */ void a(OfficialAccountAuthModel r0, ArrayList r1) {
            invoke$lambda$3(r0, r1);
        }

        private static final void invoke$lambda$3(OfficialAccountAuthModel r8, ArrayList r9) {
            Intrinsics.checkNotNullParameter(r8, "this$0");
            if (r9 != null) goto L5;
        L8:
            boolean r1 = true;
        L9:
            if (r1 == false) goto L12;
            return;
        L12:
            if (com.yy.base.taskexecutor.u.O() == false) goto L14;
            com.yy.base.taskexecutor.u.S(new a(r8, r9));
            return;
        L14:
            Object r2 = OfficialAccountAuthModel.c(r8);
            monitor-enter(r2);
            com.yy.base.logger.m.l("OfficialAccountAuthMode", "get officialAccountUidSet from db", new Object[0]);     // Catch: Throwable -> L41
            Intrinsics.checkNotNullExpressionValue(r9, "officialAccountAuthDBBeanList");     // Catch: Throwable -> L41
            Object r0 = kotlin.collections.r.j0(r9);     // Catch: Throwable -> L41
            if ((r0 instanceof OfficialAccountAuthDBBean) == false) goto L19;
            OfficialAccountAuthDBBean r3 = (OfficialAccountAuthDBBean) r0;     // Catch: Throwable -> L41
        L21:
            if (r3 == null) goto L23;
            long r6 = r3.getUpdateTimeMills();     // Catch: Throwable -> L41
        L25:
            if (r6 != 0) goto L27;
        L39:
            monitor-exit(r2);
            return;
        L27:
            if (r6 <= OfficialAccountAuthModel.a(r8)) goto L39;
            ArrayList r4 = new ArrayList();     // Catch: Throwable -> L41
            Iterator r10 = r9.iterator();     // Catch: Throwable -> L41
        L31:
            if (r10.hasNext() == false) goto L38;
            Object r5 = r10.next();     // Catch: Throwable -> L41
            if ((r5 instanceof OfficialAccountAuthDBBean) == false) goto L35;
            Long r7 = Long.valueOf(((OfficialAccountAuthDBBean) r5).uid);     // Catch: Throwable -> L41
        L36:
            if (r7 == null) goto L31;
            r4.add(r7);     // Catch: Throwable -> L41
            goto L31
        L35:
            r7 = null;
            goto L36
        L38:
            HashSet r11 = kotlin.collections.r.S0(r4);     // Catch: Throwable -> L41
            OfficialAccountAuthModel.f(r8, r6);     // Catch: Throwable -> L41
            OfficialAccountAuthModel.g(r8, r11);     // Catch: Throwable -> L41
            Unit r12 = Unit.a;     // Catch: Throwable -> L41
            goto L39
        L23:
            r6 = 0;
            goto L25
        L19:
            r3 = null;
        L41:
            th = move-exception;
            throw th;
        L5:
            if (r9.isEmpty() == true) goto L8;
            r1 = false;
            goto L9
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(com.yy.appbase.service.o r1) {
            invoke2(r1);
            return Unit.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull com.yy.appbase.service.o r3) {
            Intrinsics.checkNotNullParameter(r3, "$this$serviceOf");
            com.yy.appbase.data.j r4 = r3.uc(OfficialAccountAuthDBBean.class);
            if (r4 == null) goto L6;
            final OfficialAccountAuthModel r0 = this.this$0;
            r4.F(new p0(r0));
            return;
        }
    }

    @SourceDebugExtension
    public static final class a implements Runnable {
        final /* synthetic */ OfficialAccountAuthModel a;
        final /* synthetic */ com.yy.appbase.service.callback.d b;
        final /* synthetic */ long c;

        public a(OfficialAccountAuthModel r1, com.yy.appbase.service.callback.d r2, long r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // java.lang.Runnable
        public final void run() {
            OfficialAccountAuthModel r0 = this.a;
            OfficialAccountAuthModel.i(r0, new OfficialAccountAuthModel$requestOfficialAccountAuth$2$1(this.b, r0, this.c));
        }
    }

    @SourceDebugExtension
    public static final class b implements Runnable {
        final /* synthetic */ com.yy.appbase.service.callback.d a;
        final /* synthetic */ boolean b;

        public b(com.yy.appbase.service.callback.d r1, boolean r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.a.a(this.b);
        }
    }

    @SourceDebugExtension
    public static final class c implements Runnable {
        final /* synthetic */ OfficialAccountAuthModel a;
        final /* synthetic */ com.yy.appbase.service.callback.e b;
        final /* synthetic */ List c;

        public c(OfficialAccountAuthModel r1, com.yy.appbase.service.callback.e r2, List r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // java.lang.Runnable
        public final void run() {
            OfficialAccountAuthModel r0 = this.a;
            OfficialAccountAuthModel.i(r0, new OfficialAccountAuthModel$requestOfficialAccountListAuth$3$1(this.b, r0, this.c));
        }
    }

    @SourceDebugExtension
    public static final class d implements Runnable {
        final /* synthetic */ com.yy.appbase.service.callback.e a;
        final /* synthetic */ Map b;

        public d(com.yy.appbase.service.callback.e r1, Map r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.a.a(this.b);
        }
    }

    @SourceDebugExtension
    public static final class e implements Runnable {
        final /* synthetic */ com.yy.appbase.service.callback.e a;

        public e(com.yy.appbase.service.callback.e r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.a.a(kotlin.collections.j0.h());
        }
    }

    @SourceDebugExtension
    public static final class f<T> implements com.yy.base.callback.a {
        final /* synthetic */ Function1 a;

        @SourceDebugExtension
        public static final class a<T> implements com.yy.base.callback.a {
            final /* synthetic */ Function1 a;

            public a(Function1 r1) {
                this.a = r1;
            }

            /* JADX WARN: Incorrect types in method signature: (TT;)V */
            public final void a(com.hgrouter.service.b r3) {
                Function1 r0 = this.a;
                Intrinsics.checkNotNullExpressionValue(r3, "it");
                r0.invoke(r3);
            }

            @Override // com.yy.base.callback.a
            public /* bridge */ /* synthetic */ void onResponse(Object r1) {
                a((com.hgrouter.service.b) r1);
            }
        }

        public f(Function1 r1) {
            this.a = r1;
        }

        public final void a(com.yy.appbase.service.c0 r4) {
            r4.d(com.yy.appbase.service.o.class, new a(this.a));
        }

        @Override // com.yy.base.callback.a
        public /* bridge */ /* synthetic */ void onResponse(Object r1) {
            a((com.yy.appbase.service.c0) r1);
        }
    }

    public OfficialAccountAuthModel() {
        this.a = new Object();
        this.c = kotlin.collections.s0.d();
        this.d = new Object();
        this.g = new ArrayList();
        ServiceManagerProxy.b(new f(new AnonymousClass1(this)));
        if (com.yy.appbase.account.b.n() <= 0) goto L5;
        n(AnonymousClass2.INSTANCE);
        return;
    L5:
        com.yy.framework.core.z.i().p(com.yy.framework.core.e.q, this);
    }

    public static final /* synthetic */ long a(OfficialAccountAuthModel r2) {
        return r2.b;
    }

    public static final /* synthetic */ Set b(OfficialAccountAuthModel r0) {
        return r0.c;
    }

    public static final /* synthetic */ Object c(OfficialAccountAuthModel r0) {
        return r0.a;
    }

    public static final /* synthetic */ Object d(OfficialAccountAuthModel r0) {
        return r0.d;
    }

    public static final /* synthetic */ List e(OfficialAccountAuthModel r0) {
        return r0.g;
    }

    public static final /* synthetic */ void f(OfficialAccountAuthModel r0, long r1) {
        r0.b = r1;
    }

    public static final /* synthetic */ void g(OfficialAccountAuthModel r0, Set r1) {
        r0.c = r1;
    }

    public static final /* synthetic */ void h(OfficialAccountAuthModel r0, boolean r1) {
        r0.f = r1;
    }

    public static final /* synthetic */ void i(OfficialAccountAuthModel r0, Function1 r1) {
        r0.n(r1);
    }

    private final boolean j() {
        if (this.b < (System.currentTimeMillis() - ((long) 28800000))) goto L5;
        return true;
    L5:
        return false;
    }

    private final void n(Function1<? super Boolean, Unit> r4) {
        com.yy.base.logger.m.l("OfficialAccountAuthMode", "updateAuthFromService", new Object[0]);
        Object r0 = this.d;
        monitor-enter(r0);
        this.g.add(r4);     // Catch: Throwable -> L12
        if (this.f == false) goto L9;
        monitor-exit(r0);
        return;
    L9:
        this.f = true;     // Catch: Throwable -> L12
        com.yy.hiyo.proto.p0.a r5 = com.yy.hiyo.proto.p0.a;     // Catch: Throwable -> L12
        Object r6 = net.ihago.bbs.srv.mgr.a.class.newInstance();     // Catch: Throwable -> L12
        Intrinsics.checkNotNullExpressionValue(r6, "T::class.java.newInstance()");     // Catch: Throwable -> L12
        GetOfficialAccountReq r1 = new GetOfficialAccountReq.Builder().build();     // Catch: Throwable -> L12
        Intrinsics.checkNotNullExpressionValue(r1, "Builder().build()");     // Catch: Throwable -> L12
        ((net.ihago.bbs.srv.mgr.a) ((com.yy.hiyo.proto.l) r6)).d(r1).a().a(new OfficialAccountAuthModel$updateAuthFromService$1$1(this)).a(new OfficialAccountAuthModel$updateAuthFromService$1$2(this));     // Catch: Throwable -> L12
        Unit r7 = Unit.a;     // Catch: Throwable -> L12
        monitor-exit(r0);
        return;
    L12:
        th = move-exception;
        throw th;
    }

    @AnyThread
    public final void k(long r3, @Nullable com.yy.appbase.service.callback.d r5) {
        if (j() == false) goto L17;
        if (r5 == null) goto L23;
        Object r0 = this.a;
        monitor-enter(r0);
        boolean r4 = this.c.contains(Long.valueOf(r3));     // Catch: Throwable -> L13
        monitor-exit(r0);
        if (com.yy.base.taskexecutor.u.O() == false) goto L12;
        r5.a(r4);
        return;
    L12:
        com.yy.base.taskexecutor.u.W(new b(r5, r4));
        return;
    L13:
        th = move-exception;
        throw th;
    L23:
        return;
    L17:
        if (com.yy.base.taskexecutor.u.O() == false) goto L19;
        com.yy.base.taskexecutor.u.S(new a(this, r5, r3));
        return;
    L19:
        i(this, new OfficialAccountAuthModel$requestOfficialAccountAuth$2$1(r5, this, r3));
    }

    @AnyThread
    public final void l(@NotNull List<Long> r7, @Nullable com.yy.appbase.service.callback.e r8) {
        Intrinsics.checkNotNullParameter(r7, "uids");
        if (r7.isEmpty() == false) goto L11;
        if (r8 != null) goto L6;
        return;
    L6:
        if (com.yy.base.taskexecutor.u.O() == false) goto L8;
        r8.a(kotlin.collections.j0.h());
        return;
    L8:
        com.yy.base.taskexecutor.u.W(new e(r8));
        return;
    L11:
        if (j() == false) goto L29;
        if (r8 == null) goto L38;
        Object r0 = this.a;
        monitor-enter(r0);
        ArrayList r1 = new ArrayList(kotlin.collections.r.w(r7, 10));     // Catch: Throwable -> L25
        Iterator<T> r9 = r7.iterator();     // Catch: Throwable -> L25
    L17:
        if (r9.hasNext() == false) goto L19;
        long r2 = ((Number) r9.next()).longValue();     // Catch: Throwable -> L25
        r1.add(kotlin.o.a(Long.valueOf(r2), Boolean.valueOf(this.c.contains(Long.valueOf(r2)))));     // Catch: Throwable -> L25
        goto L17
    L19:
        Map<Long, Boolean> r10 = kotlin.collections.j0.t(r1);     // Catch: Throwable -> L25
        monitor-exit(r0);
        if (com.yy.base.taskexecutor.u.O() == false) goto L24;
        r8.a(r10);
        return;
    L24:
        com.yy.base.taskexecutor.u.W(new d(r8, r10));
        return;
    L25:
        th = move-exception;
        throw th;
    L38:
        return;
    L29:
        if (com.yy.base.taskexecutor.u.O() == false) goto L31;
        com.yy.base.taskexecutor.u.S(new c(this, r8, r7));
        return;
    L31:
        i(this, new OfficialAccountAuthModel$requestOfficialAccountListAuth$3$1(r8, this, r7));
    }

    @AnyThread
    public final boolean m(long r3) {
        if (j() == true) goto L5;
        n(OfficialAccountAuthModel$requestOfficialAuthCache$1.INSTANCE);
    L5:
        Object r0 = this.a;
        monitor-enter(r0);
        boolean r4 = this.c.contains(Long.valueOf(r3));     // Catch: Throwable -> L10
        monitor-exit(r0);
        return r4;
    L10:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.framework.core.t
    public void notify(@NotNull com.yy.framework.core.y r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.NOTIFICATION);
        if (r2.a != com.yy.framework.core.e.q) goto L6;
        n(C40431.INSTANCE);
        return;
    }
}
