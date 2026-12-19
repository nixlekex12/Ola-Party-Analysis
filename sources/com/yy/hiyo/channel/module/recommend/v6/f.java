package com.yy.hiyo.channel.module.recommend.v6;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.u;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.common.m;
import com.yy.appbase.common.n;
import com.yy.appbase.growth.l;
import com.yy.appbase.recommend.bean.p;
import com.yy.appbase.recommend.bean.r;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.framework.core.v;
import com.yy.hiyo.channel.base.service.c0;
import com.yy.hiyo.channel.module.recommend.base.t;
import com.yy.hiyo.channel.module.recommend.v2.data.ChannelListDiskCacheManager;
import com.yy.hiyo.channel.module.recommend.v2.data.TabDataRepository;
import com.yy.hiyo.channel.module.recommend.v3.ui.PartyTabView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class f implements t {

    @NotNull
    public static final f a = null;

    @NotNull
    private static final androidx.lifecycle.t<m<List<r>>> b = null;
    private static boolean c;
    private static boolean d;

    @Nullable
    private static volatile String e;

    static final class a<T> implements u {
        public static final a<T> a = null;

        static {
            a = new a();
        }

        a() {
        }

        public final void a(String r4) {
            if (Intrinsics.c(r4, f.g()) == true) goto L10;
            com.yy.base.logger.m.l("TopTabFactory", "observe raw deeplink: " + r4, new Object[0]);
            Object r5 = v.r().i(l.r0);
            if ((r5 instanceof Boolean) == true) goto L7;
            return;
        L7:
            if (((Boolean) r5).booleanValue() == false) goto L12;
            f.i(f.a, false);
            return;
        L12:
            return;
        }

        @Override // androidx.lifecycle.u
        public /* bridge */ /* synthetic */ void onChanged(Object r1) {
            a((String) r1);
        }
    }

    public static final class b implements com.yy.appbase.common.f<List<? extends r>> {
        b() {
        }

        public static /* synthetic */ void b(List r0) {
            d(r0);
        }

        private static final void d(List r1) {
            Intrinsics.checkNotNullParameter(r1, "$it");
            ChannelListDiskCacheManager.a.g(r1);
        }

        @Override // com.yy.appbase.common.f
        public void a(long r3, @NotNull String r5) {
            Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.MessageBody.MSG);
            f.k(false);
            if (f.f() == true) goto L6;
            f.h().q(m.a.a(r3, r5));
            f.j(true);
            return;
        }

        public void c(@Nullable final List<r> r4) {
            f.k(false);
            if (r4 != null) goto L5;
            return;
        L5:
            if (f.f() == true) goto L7;
            f.j(true);
            f.h().q(m.a.b(r4));
        L7:
            com.yy.base.taskexecutor.u.r(new g(r4), 8000);
        }

        @Override // com.yy.appbase.common.f
        public /* bridge */ /* synthetic */ void onSuccess(List<? extends r> r1) {
            c(r1);
        }
    }

    @SourceDebugExtension
    public static final class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (ChannelListDiskCacheManager.a.d() == false) goto L5;
            f.d(f.a);
            return;
        L5:
            com.yy.base.taskexecutor.u.X(new d(), 0);
        }
    }

    @SourceDebugExtension
    public static final class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            f.e(f.a);
        }
    }

    public static final class e implements com.yy.appbase.common.f<List<? extends r>> {
        e() {
        }

        public static /* synthetic */ void b(List r0) {
            d(r0);
        }

        private static final void d(List r1) {
            Intrinsics.checkNotNullParameter(r1, "$it");
            ChannelListDiskCacheManager.a.g(r1);
        }

        @Override // com.yy.appbase.common.f
        public void a(long r1, @NotNull String r3) {
            Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.MSG);
            f.k(false);
        }

        public void c(@Nullable final List<r> r3) {
            f.k(false);
            if (r3 == null) goto L6;
            f.h().q(m.a.b(r3));
            f.j(true);
            com.yy.base.taskexecutor.u.q(new h(r3));
            return;
        }

        @Override // com.yy.appbase.common.f
        public /* bridge */ /* synthetic */ void onSuccess(List<? extends r> r1) {
            c(r1);
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.channel.module.recommend.v6.f$f, reason: collision with other inner class name */
    @SourceDebugExtension
    public static final class RunnableC1499f implements Runnable {
        public RunnableC1499f() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (ServiceManagerProxy.e() == true) goto L5;
        L7:
            com.hgrouter.service.b r0 = null;
        L8:
            c0 r1 = (c0) r0;
            if (r1 == null) goto L12;
            r1.UG(a.a);
            return;
        L12:
            return;
        L5:
            if (ServiceManagerProxy.c().b(c0.class) == false) goto L7;
            r0 = ServiceManagerProxy.getService(c0.class);
            goto L8
        }
    }

    static {
        a = new f();
        b = new androidx.lifecycle.t();
        if (ServiceManagerProxy.e() == false) goto L5;
        long r0 = 500;
    L6:
        com.yy.base.taskexecutor.u.X(new RunnableC1499f(), r0);
        return;
    L5:
        r0 = 2000;
        goto L6
    }

    private f() {
    }

    public static /* synthetic */ void b(List r0) {
        p(r0);
    }

    public static /* synthetic */ void c() {
        q();
    }

    public static final /* synthetic */ void d(f r0) {
        r0.o();
    }

    public static final /* synthetic */ void e(f r0) {
        r0.r();
    }

    public static final /* synthetic */ boolean f() {
        return c;
    }

    public static final /* synthetic */ String g() {
        return e;
    }

    public static final /* synthetic */ androidx.lifecycle.t h() {
        return b;
    }

    public static final /* synthetic */ void i(f r0, boolean r1) {
        r0.v(r1);
    }

    public static final /* synthetic */ void j(boolean r0) {
        c = r0;
    }

    public static final /* synthetic */ void k(boolean r0) {
        d = r0;
    }

    private final com.yy.hiyo.channel.module.recommend.v3.base.b m(com.yy.hiyo.mvp.base.h r2, r r3) {
        return new PartyTabView(r2, r3);
    }

    private final void o() {
        final List<r> r0 = ChannelListDiskCacheManager.a.e();
        if (r0 != null) goto L5;
    L7:
        com.yy.base.taskexecutor.u.X(new com.yy.hiyo.channel.module.recommend.v6.e(), 3000);
        return;
    L5:
        if ((!r0.isEmpty()) == false) goto L7;
        com.yy.base.taskexecutor.u.W(new com.yy.hiyo.channel.module.recommend.v6.d(r0));
        goto L7
    }

    private static final void p(List r10) {
        if (c == true) goto L5;
        c = true;
        b.q(m.a.b(r10));
    L5:
        r r11 = (r) kotlin.collections.r.k0(r10, 0);
        if (r11 == null) goto L13;
        List<p> r12 = r11.c();
        if (r12 == null) goto L14;
        p r13 = (p) kotlin.collections.r.j0(r12);
        if (r13 == null) goto L15;
        com.yy.base.logger.m.l("TopTabFactory", "fetchFromCache() first tab: " + r13 + ", requestRefresh", new Object[0]);
        TabDataRepository.H(TabDataRepository.p.b(r13, null), true, "", "", 0, null, 24, null);
        return;
    L15:
        return;
    L14:
        return;
    }

    private static final void q() {
        a.r();
    }

    private final void r() {
        if (d == false) goto L5;
        return;
    L5:
        d = true;
        s();
        com.yy.hiyo.channel.module.recommend.v2.data.h.j(com.yy.hiyo.channel.module.recommend.v2.data.h.a, new b(), false, 2, null);
    }

    private final void s() {
        if (ServiceManagerProxy.e() == true) goto L5;
    L7:
        com.hgrouter.service.b r0 = null;
    L8:
        c0 r1 = (c0) r0;
        if (r1 == null) goto L12;
        e = r1.CM();
        return;
    L12:
        return;
    L5:
        if (ServiceManagerProxy.c().b(c0.class) == false) goto L7;
        r0 = ServiceManagerProxy.getService(c0.class);
        goto L8
    }

    private final void v(boolean r5) {
        if (d == false) goto L6;
        if (r5 == false) goto L6;
        return;
    L6:
        d = true;
        s();
        com.yy.hiyo.channel.module.recommend.v2.data.h.j(com.yy.hiyo.channel.module.recommend.v2.data.h.a, new e(), false, 2, null);
    }

    @Override // com.yy.hiyo.channel.module.recommend.base.t
    @NotNull
    public LiveData<m<List<r>>> a() {
        System.currentTimeMillis();
        if (c == true) goto L6;
        com.yy.weight.extensions.a.C2724a r2 = com.yy.weight.extensions.a.C2724a.b;
        com.yy.base.taskexecutor.u.T(new c(), 0, r2.a());
    L6:
        return b;
    }

    public final void l() {
    }

    @NotNull
    public final List<com.yy.hiyo.channel.module.recommend.v3.base.b> n(@NotNull com.yy.hiyo.mvp.base.h r4, @NotNull List<r> r5) {
        Intrinsics.checkNotNullParameter(r4, "mvpContext");
        Intrinsics.checkNotNullParameter(r5, "topTabs");
        ArrayList r0 = new ArrayList();
        Iterator<T> r6 = r5.iterator();
    L4:
        if (r6.hasNext() == false) goto L6;
        r r1 = (r) r6.next();
        r0.add(a.m(r4, r1));
        goto L4
    L6:
        return r0;
    }

    @Nullable
    public final p t(@NotNull String r6) {
        Intrinsics.checkNotNullParameter(r6, "gid");
        m<List<r>> r0 = b.f();
        if ((r0 instanceof n) == false) goto L5;
        n r1 = (n) r0;
    L6:
        if (r1 == null) goto L18;
        List r2 = (List) r1.a();
        if (r2 == null) goto L18;
        Iterator r3 = r2.iterator();
    L11:
        if (r3.hasNext() == false) goto L18;
        Iterator<T> r4 = ((r) r3.next()).c().iterator();
    L14:
        if (r4.hasNext() == false) goto L11;
        p r5 = (p) r4.next();
        if (r5.i().contains(r6) == false) goto L14;
        return r5;
    L18:
        return null;
    L5:
        r1 = null;
        goto L6
    }

    @Nullable
    public final List<p> u(int r5) {
        m<List<r>> r0 = b.f();
        if ((r0 instanceof n) == false) goto L5;
        n r1 = (n) r0;
    L6:
        if (r1 == null) goto L28;
        List r2 = (List) r1.a();
        if (r2 == null) goto L29;
        Iterator r3 = r2.iterator();
    L11:
        if (r3.hasNext() == false) goto L18;
        Object r4 = r3.next();
        if (((r) r4).d() != r5) goto L15;
        boolean r6 = true;
    L16:
        if (r6 == false) goto L11;
    L19:
        r r7 = (r) r4;
        if (r7 != null) goto L22;
        return null;
    L22:
        return r7.c();
    L15:
        r6 = false;
        goto L16
    L18:
        r4 = null;
        goto L19
    L29:
        return null;
    L28:
        return null;
    L5:
        r1 = null;
        goto L6
    }

    public final boolean w(int r4) {
        m<List<r>> r0 = b.f();
        if ((r0 instanceof n) == false) goto L5;
        n r1 = (n) r0;
    L6:
        if (r1 == null) goto L19;
        List r2 = (List) r1.a();
        if (r2 == null) goto L25;
        Iterator r3 = r2.iterator();
    L11:
        if (r3.hasNext() == false) goto L26;
        Iterator<T> r5 = ((r) r3.next()).c().iterator();
    L14:
        if (r5.hasNext() == false) goto L11;
        if (((p) r5.next()).q() != r4) goto L14;
        return true;
    L26:
        return false;
    L25:
        return false;
    L19:
        return false;
    L5:
        r1 = null;
        goto L6
    }

    public final void x() {
        v(true);
    }
}
