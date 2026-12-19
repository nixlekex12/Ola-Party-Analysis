package com.yy.hiyo.channel.component.setting.manager;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.common.DataTransformGroup;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.r;
import com.yy.hiyo.channel.base.bean.ChannelUser;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class a {

    @NotNull
    private final String a;

    @NotNull
    private final String b;
    private final boolean c;

    @NotNull
    private final com.yy.hiyo.channel.component.setting.viewmodel.j d;

    @NotNull
    private final com.yy.hiyo.channel.component.setting.viewmodel.j e;

    @NotNull
    private final com.yy.hiyo.channel.component.setting.viewmodel.j f;
    private int g;

    @NotNull
    private final List<com.yy.hiyo.channel.component.setting.data.i> h;

    /* JADX INFO: renamed from: com.yy.hiyo.channel.component.setting.manager.a$a, reason: collision with other inner class name */
    public static final class C1352a implements com.yy.appbase.common.g<Integer> {
        final /* synthetic */ a a;
        final /* synthetic */ List<com.yy.hiyo.channel.component.setting.data.i> b;

        /* JADX INFO: renamed from: com.yy.hiyo.channel.component.setting.manager.a$a$a, reason: collision with other inner class name */
        public static final class C1353a implements com.yy.hiyo.channel.component.setting.viewmodel.j.a<List<? extends com.yy.hiyo.channel.component.setting.data.i>> {
            final /* synthetic */ List<com.yy.hiyo.channel.component.setting.data.i> a;
            final /* synthetic */ com.yy.appbase.common.c b;

            C1353a(List<com.yy.hiyo.channel.component.setting.data.i> r1, com.yy.appbase.common.c r2) {
                this.a = r1;
                this.b = r2;
            }

            @Override // com.yy.hiyo.channel.component.setting.viewmodel.j.a
            public /* bridge */ /* synthetic */ void a(List<? extends com.yy.hiyo.channel.component.setting.data.i> r1, long r2) {
                c(r1, r2);
            }

            @Override // com.yy.hiyo.channel.component.setting.viewmodel.j.a
            public void b(@NotNull HashMap<Long, Boolean> r1) {
                com.yy.hiyo.channel.component.setting.viewmodel.j.a.C1360a.a(this, r1);
            }

            public void c(@NotNull List<com.yy.hiyo.channel.component.setting.data.i> r1, long r2) {
                Intrinsics.checkNotNullParameter(r1, RemoteMessageConst.DATA);
                this.a.clear();
                this.a.addAll(r1);
                this.b.onFinish();
            }
        }

        C1352a(a r1, List<com.yy.hiyo.channel.component.setting.data.i> r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.common.g
        public /* bridge */ /* synthetic */ void a(Integer r1, com.yy.appbase.common.c r2) {
            b(r1.intValue(), r2);
        }

        public void b(int r8, @NotNull com.yy.appbase.common.c r9) {
            Intrinsics.checkNotNullParameter(r9, "callback");
            a.b(this.a).l(r8, Integer.MAX_VALUE, 0, false, new C1353a(this.b, r9));
        }
    }

    public static final class b implements com.yy.appbase.common.g<Integer> {
        final /* synthetic */ a a;

        /* JADX INFO: renamed from: com.yy.hiyo.channel.component.setting.manager.a$b$a, reason: collision with other inner class name */
        public static final class C1354a implements com.yy.hiyo.channel.component.setting.viewmodel.j.a<List<? extends com.yy.hiyo.channel.component.setting.data.i>> {
            final /* synthetic */ a a;
            final /* synthetic */ com.yy.appbase.common.c b;

            C1354a(a r1, com.yy.appbase.common.c r2) {
                this.a = r1;
                this.b = r2;
            }

            @Override // com.yy.hiyo.channel.component.setting.viewmodel.j.a
            public /* bridge */ /* synthetic */ void a(List<? extends com.yy.hiyo.channel.component.setting.data.i> r1, long r2) {
                c(r1, r2);
            }

            @Override // com.yy.hiyo.channel.component.setting.viewmodel.j.a
            public void b(@NotNull HashMap<Long, Boolean> r1) {
                com.yy.hiyo.channel.component.setting.viewmodel.j.a.C1360a.a(this, r1);
            }

            public void c(@NotNull List<com.yy.hiyo.channel.component.setting.data.i> r1, long r2) {
                Intrinsics.checkNotNullParameter(r1, RemoteMessageConst.DATA);
                a.c(this.a).clear();
                a.c(this.a).addAll(r1);
                this.b.onFinish();
            }
        }

        b(a r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.common.g
        public /* bridge */ /* synthetic */ void a(Integer r1, com.yy.appbase.common.c r2) {
            b(r1.intValue(), r2);
        }

        public void b(int r8, @NotNull com.yy.appbase.common.c r9) {
            Intrinsics.checkNotNullParameter(r9, "callback");
            a.d(this.a).l(r8, Integer.MAX_VALUE, 0, false, new C1354a(this.a, r9));
        }
    }

    public static final class c implements com.yy.appbase.common.c {
        final /* synthetic */ com.yy.base.callback.a<List<com.yy.hiyo.channel.component.setting.data.i>> a;
        final /* synthetic */ a b;
        final /* synthetic */ List<com.yy.hiyo.channel.component.setting.data.i> c;

        c(com.yy.base.callback.a<List<com.yy.hiyo.channel.component.setting.data.i>> r1, a r2, List<com.yy.hiyo.channel.component.setting.data.i> r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.appbase.common.c
        public void onFinish() {
            this.a.onResponse(this.b.k(this.c));
        }
    }

    public static final class d implements com.yy.appbase.common.e<List<? extends com.yy.hiyo.channel.component.setting.data.i>> {
        final /* synthetic */ com.yy.base.callback.a<List<com.yy.hiyo.channel.component.setting.data.i>> a;

        d(com.yy.base.callback.a<List<com.yy.hiyo.channel.component.setting.data.i>> r1) {
            this.a = r1;
        }

        public void a(@Nullable List<com.yy.hiyo.channel.component.setting.data.i> r2) {
            if (r.f(r2) == false) goto L7;
            com.yy.base.callback.a<List<com.yy.hiyo.channel.component.setting.data.i>> r3 = this.a;
            if (r3 == null) goto L11;
            r3.onResponse(new ArrayList());
            return;
        L11:
            return;
        L7:
            com.yy.base.callback.a<List<com.yy.hiyo.channel.component.setting.data.i>> r0 = this.a;
            if (r0 == null) goto L13;
            r0.onResponse(r2);
            return;
        }

        @Override // com.yy.appbase.common.e
        public /* bridge */ /* synthetic */ void onResult(List<? extends com.yy.hiyo.channel.component.setting.data.i> r1) {
            a(r1);
        }
    }

    public static final class e implements com.yy.hiyo.channel.component.setting.viewmodel.j.a<List<? extends com.yy.hiyo.channel.component.setting.data.i>> {
        final /* synthetic */ a a;
        final /* synthetic */ com.yy.base.callback.a<List<com.yy.hiyo.channel.component.setting.data.i>> b;

        e(a r1, com.yy.base.callback.a<List<com.yy.hiyo.channel.component.setting.data.i>> r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.channel.component.setting.viewmodel.j.a
        public /* bridge */ /* synthetic */ void a(List<? extends com.yy.hiyo.channel.component.setting.data.i> r1, long r2) {
            c(r1, r2);
        }

        @Override // com.yy.hiyo.channel.component.setting.viewmodel.j.a
        public void b(@NotNull HashMap<Long, Boolean> r1) {
            com.yy.hiyo.channel.component.setting.viewmodel.j.a.C1360a.a(this, r1);
        }

        public void c(@NotNull List<com.yy.hiyo.channel.component.setting.data.i> r2, long r3) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
            a r4 = this.a;
            a.f(r4, a.a(r4) + r2.size());
            this.b.onResponse(this.a.k(r2));
        }
    }

    public static final class f implements com.yy.appbase.common.g<List<com.yy.hiyo.channel.component.setting.data.i>> {
        final /* synthetic */ a a;

        f(a r1) {
            this.a = r1;
        }

        public static /* synthetic */ void b(com.yy.appbase.common.c r0, List r1, List r2) {
            d(r0, r1, r2);
        }

        private static final void d(com.yy.appbase.common.c r1, List r2, List r3) {
            Intrinsics.checkNotNullParameter(r1, "$callback");
            Intrinsics.checkNotNullParameter(r2, "$allMemberList");
            if (r3 == null) goto L5;
            r2.addAll(r3);
        L5:
            r1.onFinish();
        }

        @Override // com.yy.appbase.common.g
        public /* bridge */ /* synthetic */ void a(List<com.yy.hiyo.channel.component.setting.data.i> r1, com.yy.appbase.common.c r2) {
            c(r1, r2);
        }

        public void c(@NotNull final List<com.yy.hiyo.channel.component.setting.data.i> r3, @NotNull final com.yy.appbase.common.c r4) {
            Intrinsics.checkNotNullParameter(r3, "allMemberList");
            Intrinsics.checkNotNullParameter(r4, "callback");
            this.a.j(new com.yy.hiyo.channel.component.setting.manager.b(r4, r3));
        }
    }

    public static final class g implements com.yy.appbase.common.g<List<com.yy.hiyo.channel.component.setting.data.i>> {
        final /* synthetic */ a a;

        /* JADX INFO: renamed from: com.yy.hiyo.channel.component.setting.manager.a$g$a, reason: collision with other inner class name */
        public static final class C1355a implements com.yy.hiyo.channel.component.setting.viewmodel.j.a<List<? extends com.yy.hiyo.channel.component.setting.data.i>> {
            final /* synthetic */ List<com.yy.hiyo.channel.component.setting.data.i> a;
            final /* synthetic */ com.yy.appbase.common.c b;

            C1355a(List<com.yy.hiyo.channel.component.setting.data.i> r1, com.yy.appbase.common.c r2) {
                this.a = r1;
                this.b = r2;
            }

            @Override // com.yy.hiyo.channel.component.setting.viewmodel.j.a
            public /* bridge */ /* synthetic */ void a(List<? extends com.yy.hiyo.channel.component.setting.data.i> r1, long r2) {
                c(r1, r2);
            }

            @Override // com.yy.hiyo.channel.component.setting.viewmodel.j.a
            public void b(@NotNull HashMap<Long, Boolean> r1) {
                com.yy.hiyo.channel.component.setting.viewmodel.j.a.C1360a.a(this, r1);
            }

            public void c(@NotNull List<com.yy.hiyo.channel.component.setting.data.i> r1, long r2) {
                Intrinsics.checkNotNullParameter(r1, RemoteMessageConst.DATA);
                this.a.addAll(r1);
                this.b.onFinish();
            }
        }

        g(a r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.common.g
        public /* bridge */ /* synthetic */ void a(List<com.yy.hiyo.channel.component.setting.data.i> r1, com.yy.appbase.common.c r2) {
            b(r1, r2);
        }

        public void b(@NotNull List<com.yy.hiyo.channel.component.setting.data.i> r8, @NotNull com.yy.appbase.common.c r9) {
            Intrinsics.checkNotNullParameter(r8, "allMemberList");
            Intrinsics.checkNotNullParameter(r9, "callback");
            a.b(this.a).l(5, Integer.MAX_VALUE, 0, false, new C1355a(r8, r9));
        }
    }

    public static final class h implements com.yy.appbase.common.c {
        final /* synthetic */ a a;
        final /* synthetic */ List<com.yy.hiyo.channel.component.setting.data.i> b;
        final /* synthetic */ String c;
        final /* synthetic */ com.yy.base.callback.a<List<com.yy.hiyo.channel.component.setting.data.i>> d;

        h(a r1, List<com.yy.hiyo.channel.component.setting.data.i> r2, String r3, com.yy.base.callback.a<List<com.yy.hiyo.channel.component.setting.data.i>> r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        public static /* synthetic */ void a(com.yy.base.callback.a r0, List r1) {
            b(r0, r1);
        }

        private static final void b(com.yy.base.callback.a r1, List r2) {
            Intrinsics.checkNotNullParameter(r1, "$outerCallback");
            r1.onResponse(r2);
        }

        @Override // com.yy.appbase.common.c
        public void onFinish() {
            a r0 = this.a;
            List<com.yy.hiyo.channel.component.setting.data.i> r1 = this.b;
            String r2 = this.c;
            final com.yy.base.callback.a<List<com.yy.hiyo.channel.component.setting.data.i>> r3 = this.d;
            a.e(r0, r1, r2, new com.yy.hiyo.channel.component.setting.manager.c(r3));
        }
    }

    @SourceDebugExtension
    public static final class i implements Runnable {
        final /* synthetic */ List a;
        final /* synthetic */ String b;
        final /* synthetic */ com.yy.base.callback.a c;

        public i(List r1, String r2, com.yy.base.callback.a r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ArrayList r0 = new ArrayList();
            Iterator r1 = this.a.iterator();
        L4:
            if (r1.hasNext() == false) goto L16;
            com.yy.hiyo.channel.component.setting.data.i r2 = (com.yy.hiyo.channel.component.setting.data.i) r1.next();
            UserInfoKS r3 = r2.c().c();
            if (r3 == null) goto L8;
            String r4 = r3.nick;
        L9:
            boolean r5 = false;
            if (r4 != null) goto L12;
        L14:
            if (r5 == false) goto L4;
            r0.add(r2);
            goto L4
        L12:
            if (kotlin.text.h.S(r4, this.b, true) != true) goto L14;
            r5 = true;
            goto L14
        L8:
            r4 = null;
            goto L9
        L16:
            u.X(new j(this.c, r0), 0);
        }
    }

    @SourceDebugExtension
    public static final class j implements Runnable {
        final /* synthetic */ com.yy.base.callback.a a;
        final /* synthetic */ List b;

        public j(com.yy.base.callback.a r1, List r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.a.onResponse(this.b);
        }
    }

    public a(@NotNull String r2, @NotNull String r3, boolean r4) {
        Intrinsics.checkNotNullParameter(r2, "cid");
        Intrinsics.checkNotNullParameter(r3, "pid");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = new com.yy.hiyo.channel.component.setting.viewmodel.j(r3);
        this.e = new com.yy.hiyo.channel.component.setting.viewmodel.j(r2);
        this.f = new com.yy.hiyo.channel.component.setting.viewmodel.j(r2);
        this.h = new ArrayList();
    }

    public static final /* synthetic */ int a(a r0) {
        return r0.g;
    }

    public static final /* synthetic */ com.yy.hiyo.channel.component.setting.viewmodel.j b(a r0) {
        return r0.d;
    }

    public static final /* synthetic */ List c(a r0) {
        return r0.h;
    }

    public static final /* synthetic */ com.yy.hiyo.channel.component.setting.viewmodel.j d(a r0) {
        return r0.e;
    }

    public static final /* synthetic */ void e(a r0, List r1, String r2, com.yy.base.callback.a r3) {
        r0.n(r1, r2, r3);
    }

    public static final /* synthetic */ void f(a r0, int r1) {
        r0.g = r1;
    }

    private final void n(List<com.yy.hiyo.channel.component.setting.data.i> r3, String r4, com.yy.base.callback.a<List<com.yy.hiyo.channel.component.setting.data.i>> r5) {
        com.yy.weight.extensions.a.C2724a r0 = com.yy.weight.extensions.a.C2724a.b;
        u.T(new i(r3, r4, r5), 0, r0.a());
    }

    public final void g(@NotNull com.yy.base.callback.a<List<com.yy.hiyo.channel.component.setting.data.i>> r4) {
        Intrinsics.checkNotNullParameter(r4, "outerCallback");
        ArrayList r0 = new ArrayList();
        DataTransformGroup.f.a(10).h(new C1352a(this, r0)).h(new b(this)).o(new c(r4, this, r0));
    }

    public final void h(@Nullable com.yy.base.callback.a<List<com.yy.hiyo.channel.component.setting.data.i>> r4) {
        com.yy.hiyo.proto.r.d r0 = new com.yy.hiyo.proto.r.d();
        r0.a = 0;
        r0.b = 0;
        r0.c = Long.MAX_VALUE;
        this.f.m(r0, new d(r4));
    }

    public final void i(@NotNull com.yy.base.callback.a<List<com.yy.hiyo.channel.component.setting.data.i>> r8) {
        Intrinsics.checkNotNullParameter(r8, "callback");
        this.d.l(5, 20, this.g, false, new e(this, r8));
    }

    public final void j(@NotNull com.yy.base.callback.a<List<com.yy.hiyo.channel.component.setting.data.i>> r2) {
        Intrinsics.checkNotNullParameter(r2, "outerCallback");
        if (this.c == false) goto L5;
        g(r2);
        return;
    L5:
        h(r2);
    }

    @NotNull
    public final List<com.yy.hiyo.channel.component.setting.data.i> k(@NotNull List<com.yy.hiyo.channel.component.setting.data.i> r5) {
        Intrinsics.checkNotNullParameter(r5, "dataList");
        ArrayList r0 = new ArrayList();
        Iterator<T> r6 = r5.iterator();
    L4:
        if (r6.hasNext() == false) goto L12;
        com.yy.hiyo.channel.component.setting.data.i r1 = (com.yy.hiyo.channel.component.setting.data.i) r6.next();
        if (this.h.contains(r1) == true) goto L4;
        ChannelUser r2 = r1.c().a();
        if (r2 == null) goto L11;
        r2.roleType = 5;
    L11:
        r0.add(r1);
        goto L4
    L12:
        return r0;
    }

    public final void l() {
        this.g = 0;
    }

    public final void m(@NotNull String r4, @NotNull com.yy.base.callback.a<List<com.yy.hiyo.channel.component.setting.data.i>> r5) {
        Intrinsics.checkNotNullParameter(r4, "searchKey");
        Intrinsics.checkNotNullParameter(r5, "outerCallback");
        ArrayList r0 = new ArrayList();
        DataTransformGroup.f.a(r0).h(new f(this)).h(new g(this)).o(new h(this, r0, r4, r5));
    }
}
