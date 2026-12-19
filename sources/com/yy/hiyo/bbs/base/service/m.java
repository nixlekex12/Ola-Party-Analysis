package com.yy.hiyo.bbs.base.service;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.yy.appbase.data.FollowedTagDBBean;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.o;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.base.utils.s1;
import com.yy.framework.core.t;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$LongRef;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.bbs.srv.mgr.GetFollowTagListReq;
import net.ihago.bbs.srv.mgr.GetFollowTagListRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class m {

    @NotNull
    public static final m a = null;

    @Nullable
    private static com.yy.appbase.data.j<com.yy.appbase.data.b> b;

    static final class a implements t {
        public static final a a = null;

        static {
            a = new a();
        }

        a() {
        }

        @Override // com.yy.framework.core.t
        public final void notify(y r3) {
            monitor-enter("key_follow_cache_init_88");
        L10:
            th = move-exception;
            throw th;
        L5:
            if (r3.a != com.yy.framework.core.e.q) goto L7;
            m.e(null);     // Catch: Throwable -> L10
        L7:
            Unit r4 = Unit.a;     // Catch: Throwable -> L10
            monitor-exit("key_follow_cache_init_88");
        }
    }

    @SourceDebugExtension
    public static final class b extends com.yy.hiyo.proto.callback.d<GetFollowTagListRes> {
        final /* synthetic */ com.yy.appbase.callback.b<List<String>> d;
        final /* synthetic */ Ref$LongRef f;

        @SourceDebugExtension
        public static final class a implements Runnable {
            final /* synthetic */ Ref$LongRef a;
            final /* synthetic */ GetFollowTagListRes b;
            final /* synthetic */ com.yy.appbase.callback.b c;

            public a(Ref$LongRef r1, GetFollowTagListRes r2, com.yy.appbase.callback.b r3) {
                this.a = r1;
                this.b = r2;
                this.c = r3;
            }

            @Override // java.lang.Runnable
            public final void run() {
                long r0 = this.a.element;
                Long r2 = this.b.version;
                if (r2 == null) goto L8;
                if (r0 != r2.longValue()) goto L8;
            L27:
                u.X(new RunnableC1071b(this.c, this.b), 0);
                return;
            L8:
                monitor-enter("key_follow_cache_init_88");
                com.yy.appbase.data.j r1 = m.d(m.a);     // Catch: Throwable -> L24
                if (r1 == null) goto L22;
                r1.w();     // Catch: Throwable -> L24
                List<String> r3 = this.b.list;     // Catch: Throwable -> L24
                if (r3 == null) goto L18;
                ArrayList r4 = new ArrayList(r.w(r3, 10));     // Catch: Throwable -> L24
                Iterator<T> r5 = r3.iterator();     // Catch: Throwable -> L24
            L15:
                if (r5.hasNext() == false) goto L17;
                String r6 = (String) r5.next();     // Catch: Throwable -> L24
                FollowedTagDBBean r7 = new FollowedTagDBBean();     // Catch: Throwable -> L24
                r7.setTid(r6);     // Catch: Throwable -> L24
                r4.add(r7);     // Catch: Throwable -> L24
                goto L15
            L17:
                List r8 = r.U0(r4);     // Catch: Throwable -> L24
            L19:
                if (r8 == null) goto L21;
                r1.v(r8);     // Catch: Throwable -> L24
            L21:
                Long r9 = this.b.version;     // Catch: Throwable -> L24
                Intrinsics.checkNotNullExpressionValue(r9, "message.version");     // Catch: Throwable -> L24
                d1.x("key_follow_cache_init_88", r9.longValue());     // Catch: Throwable -> L24
                d1.x("key_follow_cache_init_timestamp_89", System.currentTimeMillis());     // Catch: Throwable -> L24
                d1.x("key_follow_cache_uid_00", com.yy.appbase.account.b.n());     // Catch: Throwable -> L24
                goto L22
            L18:
                r8 = null;
            L22:
                monitor-exit("key_follow_cache_init_88");
            L24:
                th = move-exception;
                throw th;
            }
        }

        /* JADX INFO: renamed from: com.yy.hiyo.bbs.base.service.m$b$b, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class RunnableC1071b implements Runnable {
            final /* synthetic */ com.yy.appbase.callback.b a;
            final /* synthetic */ GetFollowTagListRes b;

            public RunnableC1071b(com.yy.appbase.callback.b r1, GetFollowTagListRes r2) {
                this.a = r1;
                this.b = r2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                com.yy.appbase.callback.b r0 = this.a;
                if (r0 == null) goto L9;
                List<String> r1 = this.b.list;
                if (r1 != null) goto L7;
                r1 = r.m();
            L7:
                r0.O1(r1, new Object[0]);
                return;
            }
        }

        b(com.yy.appbase.callback.b<List<String>> r1, Ref$LongRef r2) {
            this.d = r1;
            this.f = r2;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r3, @Nullable String r4, int r5) {
            com.yy.base.logger.m.l("TagFollowService", "followListTagFromService retryWhenError", new Object[0]);
            com.yy.appbase.callback.b<List<String>> r6 = this.d;
            if (r6 == null) goto L5;
            r6.W8(-1, "retryWhenError", new Object[0]);
        L5:
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r5) {
            com.yy.base.logger.m.l("TagFollowService", "followListTagFromService retryWhenTimeout", new Object[0]);
            com.yy.appbase.callback.b<List<String>> r0 = this.d;
            if (r0 == null) goto L5;
            r0.W8(-1, "retryWhenTimeout", new Object[0]);
        L5:
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(GetFollowTagListRes r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NotNull GetFollowTagListRes r5, long r6, @Nullable String r8) {
            Intrinsics.checkNotNullParameter(r5, CrashHianalyticsData.MESSAGE);
            super.l(r5, r6, r8);
            if (com.yy.hiyo.proto.r.u(r6) == false) goto L33;
            Ref$LongRef r7 = this.f;
            com.yy.appbase.callback.b<List<String>> r9 = this.d;
            if (u.O() == false) goto L7;
            u.S(new a(r7, r5, r9));
            return;
        L7:
            long r0 = r7.element;
            Long r10 = r5.version;
            if (r10 == null) goto L13;
            if (r0 != r10.longValue()) goto L13;
        L32:
            u.X(new RunnableC1071b(r9, r5), 0);
            return;
        L13:
            monitor-enter("key_follow_cache_init_88");
            com.yy.appbase.data.j r11 = m.d(m.a);     // Catch: Throwable -> L29
            if (r11 == null) goto L27;
            r11.w();     // Catch: Throwable -> L29
            List<String> r1 = r5.list;     // Catch: Throwable -> L29
            if (r1 == null) goto L23;
            ArrayList r2 = new ArrayList(r.w(r1, 10));     // Catch: Throwable -> L29
            Iterator<T> r3 = r1.iterator();     // Catch: Throwable -> L29
        L20:
            if (r3.hasNext() == false) goto L22;
            String r4 = (String) r3.next();     // Catch: Throwable -> L29
            FollowedTagDBBean r12 = new FollowedTagDBBean();     // Catch: Throwable -> L29
            r12.setTid(r4);     // Catch: Throwable -> L29
            r2.add(r12);     // Catch: Throwable -> L29
            goto L20
        L22:
            List r13 = r.U0(r2);     // Catch: Throwable -> L29
        L24:
            if (r13 == null) goto L26;
            r11.v(r13);     // Catch: Throwable -> L29
        L26:
            Long r14 = r5.version;     // Catch: Throwable -> L29
            Intrinsics.checkNotNullExpressionValue(r14, "message.version");     // Catch: Throwable -> L29
            d1.x("key_follow_cache_init_88", r14.longValue());     // Catch: Throwable -> L29
            d1.x("key_follow_cache_init_timestamp_89", System.currentTimeMillis());     // Catch: Throwable -> L29
            d1.x("key_follow_cache_uid_00", com.yy.appbase.account.b.n());     // Catch: Throwable -> L29
            goto L27
        L23:
            r13 = null;
        L27:
            monitor-exit("key_follow_cache_init_88");
        L29:
            th = move-exception;
            throw th;
        L33:
            com.yy.base.logger.m.l("TagFollowService", "followListTagFromService onResponse failed code:" + r6 + " message:" + r5, new Object[0]);
            com.yy.appbase.callback.b<List<String>> r15 = this.d;
            if (r15 == null) goto L42;
            r15.W8((int) r6, r8, new Object[0]);
            return;
        }
    }

    @SourceDebugExtension
    public static final class c implements Runnable {
        final /* synthetic */ List a;
        final /* synthetic */ com.yy.appbase.callback.b b;

        public c(List r1, com.yy.appbase.callback.b r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            m.c(m.a, this.a, this.b);
        }
    }

    @SourceDebugExtension
    public static final class d implements com.yy.appbase.callback.b<List<? extends String>> {
        final /* synthetic */ List<String> a;
        final /* synthetic */ com.yy.appbase.callback.b<List<Boolean>> b;

        @SourceDebugExtension
        public static final class a implements Runnable {
            final /* synthetic */ List a;
            final /* synthetic */ com.yy.appbase.callback.b b;

            public a(List r1, com.yy.appbase.callback.b r2) {
                this.a = r1;
                this.b = r2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                m.c(m.a, this.a, this.b);
            }
        }

        d(List<String> r1, com.yy.appbase.callback.b<List<Boolean>> r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(List<? extends String> r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r4, @Nullable String r5, @NotNull Object... r6) {
            Intrinsics.checkNotNullParameter(r6, "ext");
            com.yy.base.logger.m.l("TagFollowService", "followState onResponse failed code:" + r4 + " message:" + r5, new Object[0]);
            this.b.W8(r4, r5, new Object[0]);
        }

        public void a(@Nullable List<String> r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            List<String> r4 = this.a;
            com.yy.appbase.callback.b<List<Boolean>> r5 = this.b;
            if (u.O() == false) goto L5;
            u.S(new a(r4, r5));
            return;
        L5:
            m.c(m.a, r4, r5);
        }
    }

    @SourceDebugExtension
    public static final class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            z.i().p(com.yy.framework.core.e.q, a.a);
        }
    }

    static {
        a = new m();
        if (u.O() == false) goto L5;
        z.i().p(com.yy.framework.core.e.q, a.a);
        return;
    L5:
        u.W(new e());
    }

    private m() {
    }

    public static /* synthetic */ void a(List r0, com.yy.appbase.callback.b r1, ArrayList r2) {
        g(r0, r1, r2);
    }

    public static /* synthetic */ void b(com.yy.appbase.callback.b r0) {
        i(r0);
    }

    public static final /* synthetic */ void c(m r0, List r1, com.yy.appbase.callback.b r2) {
        r0.f(r1, r2);
    }

    public static final /* synthetic */ com.yy.appbase.data.j d(m r0) {
        return r0.k();
    }

    public static final /* synthetic */ void e(com.yy.appbase.data.j r0) {
        b = r0;
    }

    private final void f(final List<String> r6, final com.yy.appbase.callback.b<List<Boolean>> r7) {
        monitor-enter("key_follow_cache_init_88");
        m r1 = a;     // Catch: Throwable -> L26
        if (r1.o() == true) goto L13;
        ArrayList r2 = new ArrayList(r.w(r6, 10));     // Catch: Throwable -> L26
        Iterator<T> r8 = r6.iterator();     // Catch: Throwable -> L26
    L8:
        if (r8.hasNext() == false) goto L10;
        String r3 = (String) r8.next();     // Catch: Throwable -> L26
        r2.add(Boolean.FALSE);     // Catch: Throwable -> L26
        goto L8
    L10:
        r7.O1(r2, new Object[0]);     // Catch: Throwable -> L26
        monitor-exit("key_follow_cache_init_88");
        return;
    L13:
        com.yy.appbase.data.j<com.yy.appbase.data.b> r4 = r1.k();     // Catch: Throwable -> L26
        if (r4 == null) goto L16;
        r4.I(r6, new l(r6, r7));     // Catch: Throwable -> L26
        Unit r5 = Unit.a;     // Catch: Throwable -> L26
    L17:
        if (r5 != null) goto L23;
        ArrayList r9 = new ArrayList(r.w(r6, 10));     // Catch: Throwable -> L26
        Iterator<T> r10 = r6.iterator();     // Catch: Throwable -> L26
    L20:
        if (r10.hasNext() == false) goto L22;
        String r11 = (String) r10.next();     // Catch: Throwable -> L26
        r9.add(Boolean.FALSE);     // Catch: Throwable -> L26
        goto L20
    L22:
        r7.O1(r9, new Object[0]);     // Catch: Throwable -> L26
    L23:
        Unit r12 = Unit.a;     // Catch: Throwable -> L26
        monitor-exit("key_follow_cache_init_88");
        return;
    L16:
        r5 = null;
    L26:
        th = move-exception;
        throw th;
    }

    private static final void g(List r9, com.yy.appbase.callback.b r10, ArrayList r11) {
        Intrinsics.checkNotNullParameter(r9, "$tid");
        Intrinsics.checkNotNullParameter(r10, "$callback");
        if (r11 == null) goto L9;
        ArrayList r1 = new ArrayList(r.w(r11, 10));
        Iterator r12 = r11.iterator();
    L6:
        if (r12.hasNext() == false) goto L8;
        Object r2 = r12.next();
        Intrinsics.f(r2, "null cannot be cast to non-null type com.yy.appbase.data.FollowedTagDBBean");
        r1.add(((FollowedTagDBBean) r2).getTid());
        goto L6
    L8:
        List r13 = r.I0(r1);
    L10:
        ArrayList r7 = new ArrayList(r.w(r9, 10));
        Iterator r14 = r9.iterator();
    L11:
        boolean r8 = false;
        if (r14.hasNext() == false) goto L19;
        String r3 = (String) r14.next();
        if (r13 == null) goto L18;
        if (r.l(r13, r3, 0, 0, 6, null) < 0) goto L18;
        r8 = true;
    L18:
        r7.add(Boolean.valueOf(r8));
        goto L11
    L19:
        r10.O1(r7, new Object[0]);
        return;
    L9:
        r13 = null;
        goto L10
    }

    private final void h(final com.yy.appbase.callback.b<List<String>> r2) {
        u.q(new k(r2));
    }

    private static final void i(com.yy.appbase.callback.b r9) {
        Ref$LongRef r0 = new Ref$LongRef();
        monitor-enter("key_follow_cache_init_88");
        long r3 = 0;
        if (d1.n("key_follow_cache_uid_00", 0) != com.yy.appbase.account.b.n()) goto L7;
        r3 = d1.n("key_follow_cache_init_88", 0);     // Catch: Throwable -> L11
    L7:
        r0.element = r3;     // Catch: Throwable -> L11
        Unit r2 = Unit.a;     // Catch: Throwable -> L11
        monitor-exit("key_follow_cache_init_88");
        GetFollowTagListReq r1 = new GetFollowTagListReq(Long.valueOf(r0.element));
        com.yy.base.logger.m.l("TagFollowService", "request followListTagFromService. version:" + r0.element, new Object[0]);
        com.yy.hiyo.proto.r.o().H(r1, new b(r9, r0));
        return;
    L11:
        th = move-exception;
        throw th;
    }

    private final com.yy.appbase.data.j<com.yy.appbase.data.b> k() {
        if (b != null) goto L6;
        b = ((o) ServiceManagerProxy.c().U(o.class)).Pk(FollowedTagDBBean.class);
    L6:
        return b;
    }

    private final boolean l() {
        return !s1.t(d1.n("key_follow_cache_init_timestamp_89", 0), System.currentTimeMillis());
    }

    private final boolean m() {
        if (d1.n("key_follow_cache_uid_00", 0) != com.yy.appbase.account.b.n()) goto L5;
        return true;
    L5:
        return false;
    }

    private final boolean o() {
        if (d1.n("key_follow_cache_init_88", 0) == 0) goto L5;
        return true;
    L5:
        return false;
    }

    public final void j(@NotNull List<String> r2, @NotNull com.yy.appbase.callback.b<List<Boolean>> r3) {
        Intrinsics.checkNotNullParameter(r2, "tid");
        Intrinsics.checkNotNullParameter(r3, "callback");
        if (n() == true) goto L5;
        h(new d(r2, r3));
        return;
    L5:
        if (u.O() == false) goto L7;
        u.S(new c(r2, r3));
        return;
    L7:
        c(a, r2, r3);
    }

    public final boolean n() {
        if (m() == true) goto L5;
    L9:
        return false;
    L5:
        if (o() == false) goto L9;
        if (l() == true) goto L9;
        return true;
    }
}
