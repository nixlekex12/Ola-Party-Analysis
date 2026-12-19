package com.yy.hiyo.bbs.bussiness.share.helper;

import com.yy.appbase.data.n;
import com.yy.appbase.kvomodule.e;
import com.yy.appbase.kvomodule.module.ImModule;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.im.session.base.interfaces.IChatSession;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class d {

    @NotNull
    public static final d a = null;

    @Nullable
    private static com.yy.hiyo.relation.base.fans.c b;

    @Nullable
    private static List<com.yy.hiyo.share.base.bean.c> c;

    @Nullable
    private static List<com.yy.hiyo.share.base.bean.c> d;

    public static final class a implements com.yy.base.callback.a<com.yy.hiyo.share.base.bean.c> {

        @NotNull
        private final com.yy.base.callback.a<com.yy.hiyo.share.base.bean.c> a;

        public a(@NotNull com.yy.base.callback.a<com.yy.hiyo.share.base.bean.c> r2) {
            Intrinsics.checkNotNullParameter(r2, "callback");
            this.a = r2;
        }

        public void a(@Nullable com.yy.hiyo.share.base.bean.c r2) {
            this.a.onResponse(r2);
        }

        @Override // com.yy.base.callback.a
        public /* bridge */ /* synthetic */ void onResponse(com.yy.hiyo.share.base.bean.c r1) {
            a(r1);
        }
    }

    @SourceDebugExtension
    public static final class b implements com.yy.appbase.callback.b<n<com.yy.hiyo.relation.base.fans.b>> {
        final /* synthetic */ com.yy.base.callback.a<List<com.yy.hiyo.share.base.bean.c>> a;

        @SourceDebugExtension
        public static final class a implements Runnable {
            final /* synthetic */ com.yy.base.callback.a a;

            public a(com.yy.base.callback.a r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.a.onResponse(null);
            }
        }

        /* JADX INFO: renamed from: com.yy.hiyo.bbs.bussiness.share.helper.d$b$b, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class RunnableC1117b implements Runnable {
            final /* synthetic */ com.yy.base.callback.a a;
            final /* synthetic */ List b;

            public RunnableC1117b(com.yy.base.callback.a r1, List r2) {
                this.a = r1;
                this.b = r2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.a.onResponse(this.b);
            }
        }

        b(com.yy.base.callback.a<List<com.yy.hiyo.share.base.bean.c>> r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(n<com.yy.hiyo.relation.base.fans.b> r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r3, @Nullable String r4, @NotNull Object... r5) {
            Intrinsics.checkNotNullParameter(r5, "ext");
            u.X(new a(this.a), 0);
        }

        public void a(@Nullable n<com.yy.hiyo.relation.base.fans.b> r12, @NotNull Object... r13) {
            Intrinsics.checkNotNullParameter(r13, "ext");
            if (r12 == null) goto L33;
            com.yy.base.callback.a<List<com.yy.hiyo.share.base.bean.c>> r14 = this.a;
            List<com.yy.hiyo.relation.base.fans.b> r0 = r12.a();
            if (r0 != null) goto L7;
        L10:
            boolean r1 = true;
        L11:
            if (r1 == true) goto L34;
            ArrayList r2 = new ArrayList();
            List<com.yy.hiyo.relation.base.fans.b> r15 = r12.a();
            Intrinsics.checkNotNullExpressionValue(r15, "it.data");
            ArrayList r3 = new ArrayList();
            Iterator<T> r16 = r15.iterator();
        L14:
            if (r16.hasNext() == false) goto L21;
            Object r4 = r16.next();
            if (((com.yy.hiyo.relation.base.fans.b) r4).c() == null) goto L18;
            boolean r5 = true;
        L19:
            if (r5 == false) goto L14;
            r3.add(r4);
            goto L14
        L18:
            r5 = false;
            goto L19
        L21:
            Iterator r17 = r3.iterator();
        L23:
            if (r17.hasNext() == false) goto L25;
            com.yy.hiyo.relation.base.fans.b r6 = (com.yy.hiyo.relation.base.fans.b) r17.next();
            long r7 = r6.c().uid;
            String r8 = r6.c().avatar;
            Intrinsics.checkNotNullExpressionValue(r8, "userDetail.userInfoKS.avatar");
            String r9 = r6.c().nick;
            Intrinsics.checkNotNullExpressionValue(r9, "userDetail.userInfoKS.nick");
            r2.add(new com.yy.hiyo.share.base.bean.c(r7, r8, r9, 0, 8, null));
            goto L23
        L25:
            u.X(new RunnableC1117b(r14, r2), 0);
            return;
        L34:
            return;
        L7:
            if (r0.isEmpty() == true) goto L10;
            r1 = false;
            goto L11
        }
    }

    static {
        a = new d();
    }

    private d() {
    }

    public static /* synthetic */ void a(com.yy.base.callback.a r0, List r1) {
        k(r0, r1);
    }

    public static /* synthetic */ void b(com.yy.base.callback.a r0, List r1) {
        i(r0, r1);
    }

    public static /* synthetic */ void c(com.yy.base.callback.a r0, com.yy.hiyo.share.base.bean.c r1) {
        g(r0, r1);
    }

    private final com.yy.hiyo.share.base.bean.c e(List<com.yy.hiyo.share.base.bean.c> r8, int r9) {
        com.yy.hiyo.bbs.util.a r0 = com.yy.hiyo.bbs.util.a.a;
        int r1 = r0.g();
        int r2 = r0.e();
        com.yy.hiyo.share.base.bean.c r3 = null;
        if (r2 < 2) goto L9;
        r1 = r1 + 1;
        r0.i(0);
        r0.k(r1);
        StringBuilder r4 = new StringBuilder();
        r4.append("share count reach max! share next ");
        r4.append(r1);
        r4.append(' ');
        if (r8 == null) goto L7;
        Integer r6 = Integer.valueOf(r8.size());
    L8:
        r4.append(r6);
        r4.append(' ');
        m.b("ShareHelper", r4.toString(), new Object[0]);
        r2 = 0;
        goto L9
    L7:
        r6 = null;
    L9:
        if (r8 == null) goto L11;
        r3 = (com.yy.hiyo.share.base.bean.c) r.k0(r8, r1);
    L11:
        if (r3 == null) goto L13;
        r0.i(r2 + 1);
    L14:
        return r3;
    L13:
        r0.k(0);
        r0.l(r9);
        r0.i(0);
        goto L14
    }

    private static final void g(com.yy.base.callback.a r0, com.yy.hiyo.share.base.bean.c r1) {
        if (r1 == null) goto L5;
        if (r0 == null) goto L7;
        r0.onResponse(r1);
        return;
    L7:
        return;
    L5:
        d r2 = a;
        Intrinsics.e(r0);
        r2.p(r0);
    }

    private final void h(final com.yy.base.callback.a<com.yy.hiyo.share.base.bean.c> r2) {
        j(new com.yy.hiyo.bbs.bussiness.share.helper.b(r2));
    }

    private static final void i(com.yy.base.callback.a r6, List r7) {
        Intrinsics.checkNotNullParameter(r6, "$callback");
        d r0 = a;
        com.yy.hiyo.share.base.bean.c r8 = r0.e(r7, 0);
        StringBuilder r2 = new StringBuilder();
        r2.append("getFollowInfo ");
        if (r8 == null) goto L5;
        Long r4 = Long.valueOf(r8.c());
    L6:
        r2.append(r4);
        r2.append(' ');
        if (r8 == null) goto L9;
        String r5 = r8.a();
    L10:
        r2.append(r5);
        r2.append(' ');
        m.b("ShareHelper", r2.toString(), new Object[0]);
        if (r8 == null) goto L13;
        r6.onResponse(r8);
        return;
    L13:
        if ((r6 instanceof a) == false) goto L15;
        r6.onResponse(null);
        return;
    L15:
        r0.f(new a(r6));
        return;
    L9:
        r5 = null;
        goto L10
    L5:
        r4 = null;
        goto L6
    }

    private final void j(final com.yy.base.callback.a<List<com.yy.hiyo.share.base.bean.c>> r2) {
        List<com.yy.hiyo.share.base.bean.c> r0 = d;
        if (r0 == null) goto L5;
        r2.onResponse(r0);
        return;
    L5:
        l(new c(r2));
    }

    private static final void k(com.yy.base.callback.a r1, List r2) {
        Intrinsics.checkNotNullParameter(r1, "$callback");
        d = r2;
        r1.onResponse(r2);
    }

    private final void l(com.yy.base.callback.a<List<com.yy.hiyo.share.base.bean.c>> r9) {
        if (b != null) goto L5;
        com.hgrouter.service.b r0 = ServiceManagerProxy.getService(com.yy.hiyo.relation.base.friend.a.class);
        Intrinsics.checkNotNullExpressionValue(r0, "getService(IFriendServices::class.java)");
        b = com.yy.hiyo.relation.base.friend.a.C2279a.a((com.yy.hiyo.relation.base.friend.a) r0, com.yy.appbase.account.b.n(), false, 2, null);
    L5:
        com.yy.hiyo.relation.base.fans.c r1 = b;
        if (r1 == null) goto L9;
        com.yy.hiyo.relation.base.fans.c.a.a(r1, new b(r9), false, 2, null);
        return;
    }

    private final List<com.yy.hiyo.share.base.bean.c> m() {
        List<com.yy.hiyo.share.base.bean.c> r0 = c;
        if (r0 != null) goto L7;
        List<com.yy.hiyo.share.base.bean.c> r1 = n();
        c = r1;
        return r1;
    L7:
        return r0;
    }

    private final List<com.yy.hiyo.share.base.bean.c> n() {
        List<com.yy.hiyo.relation.base.friend.data.a> r0 = ((com.yy.hiyo.relation.base.friend.a) ServiceManagerProxy.getService(com.yy.hiyo.relation.base.friend.a.class)).Yf().getFriendList();
        if (com.yy.base.utils.r.f(r0) == true) goto L8;
        ArrayList r1 = new ArrayList();
        Iterator<T> r2 = r0.iterator();
    L6:
        if (r2.hasNext() == false) goto L11;
        com.yy.hiyo.relation.base.friend.data.a r3 = (com.yy.hiyo.relation.base.friend.data.a) r2.next();
        long r4 = r3.a().uid;
        String r6 = r3.a().avatar;
        Intrinsics.checkNotNullExpressionValue(r6, "it.userInfo.avatar");
        String r7 = r3.a().nick;
        Intrinsics.checkNotNullExpressionValue(r7, "it.userInfo.nick");
        r1.add(new com.yy.hiyo.share.base.bean.c(r4, r6, r7, 0, 8, null));
        goto L6
    L11:
        return r1;
    L8:
        return null;
    }

    private final void o(com.yy.base.callback.a<com.yy.hiyo.share.base.bean.c> r18) {
        List<?> r2 = ((ImModule) e.i(ImModule.class)).f0().f();
        String r3 = null;
        if (r2 != null) goto L5;
    L57:
        r18.onResponse(null);
        return;
    L5:
        if (r2.isEmpty() == true) goto L57;
        ArrayList r4 = new ArrayList();
        ArrayList r5 = new ArrayList();
        Iterator<T> r6 = r2.iterator();
    L9:
        if (r6.hasNext() == false) goto L13;
        Object r7 = r6.next();
        if ((r7 instanceof IChatSession) == false) goto L9;
        r5.add(r7);
        goto L9
    L13:
        ArrayList r8 = new ArrayList();
        Iterator r9 = r5.iterator();
    L14:
        boolean r10 = true;
        if (r9.hasNext() == false) goto L22;
        Object r11 = r9.next();
        if (((IChatSession) r11).g() == 0) goto L20;
        r10 = false;
    L20:
        if (r10 == false) goto L14;
        r8.add(r11);
        goto L14
    L22:
        Iterator r12 = r8.iterator();
    L24:
        if (r12.hasNext() == false) goto L30;
        IChatSession r13 = (IChatSession) r12.next();
        if (r13.c() == null) goto L24;
        if (r13.g() != 0) goto L24;
        long r14 = r13.c().uid;
        String r15 = r13.c().avatar;
        Intrinsics.checkNotNullExpressionValue(r15, "item.userInfo.avatar");
        String r16 = r13.c().nick;
        Intrinsics.checkNotNullExpressionValue(r16, "item.userInfo.nick");
        r4.add(new com.yy.hiyo.share.base.bean.c(r14, r15, r16, 0, 8, null));
        goto L24
    L30:
        com.yy.hiyo.bbs.util.a r17 = com.yy.hiyo.bbs.util.a.a;
        long r19 = r17.f();
        if (r19 <= 0) goto L40;
        com.yy.hiyo.share.base.bean.c r110 = (com.yy.hiyo.share.base.bean.c) r.j0(r4);
        if (r110 != null) goto L35;
    L37:
        boolean r20 = false;
    L38:
        if (r20 == true) goto L40;
        r(3);
        r17.j(0);
        goto L40
    L35:
        if (r110.c() != r19) goto L37;
        r20 = true;
    L40:
        int r21 = r17.h();
        if (r21 == 0) goto L44;
        if (r21 == 3) goto L44;
    L55:
        r18.onResponse(r3);
        return;
    L44:
        com.yy.hiyo.share.base.bean.c r22 = e(r4, 1);
        if (r22 == null) goto L47;
        r17.j(r4.get(0).c());
    L47:
        StringBuilder r23 = new StringBuilder();
        r23.append("Get ChatUser ");
        if (r22 == null) goto L50;
        Long r24 = Long.valueOf(r22.c());
    L51:
        r23.append(r24);
        r23.append(' ');
        if (r22 == null) goto L54;
        r3 = r22.a();
    L54:
        r23.append(r3);
        r23.append(' ');
        m.b("ShareHelper", r23.toString(), new Object[0]);
        r3 = r22;
        goto L55
    L50:
        r24 = null;
        goto L51
    }

    private final void p(com.yy.base.callback.a<com.yy.hiyo.share.base.bean.c> r7) {
        if (com.yy.hiyo.bbs.util.a.a.h() != 1) goto L15;
        com.yy.hiyo.share.base.bean.c r0 = e(m(), 2);
        StringBuilder r2 = new StringBuilder();
        r2.append("getShareFriendInfo ");
        String r3 = null;
        if (r0 == null) goto L7;
        Long r4 = Long.valueOf(r0.c());
    L8:
        r2.append(r4);
        r2.append(' ');
        if (r0 == null) goto L11;
        r3 = r0.a();
    L11:
        r2.append(r3);
        r2.append(' ');
        m.b("ShareHelper", r2.toString(), new Object[0]);
        if (r0 == null) goto L14;
        r7.onResponse(r0);
        return;
    L14:
        r(2);
        goto L15
    L7:
        r4 = null;
    L15:
        h(r7);
    }

    private final void r(int r3) {
        com.yy.hiyo.bbs.util.a r0 = com.yy.hiyo.bbs.util.a.a;
        r0.k(0);
        r0.l(r3);
        r0.i(0);
    }

    public final void d() {
        com.yy.hiyo.bbs.util.a.a.a();
    }

    public final void f(@Nullable final com.yy.base.callback.a<com.yy.hiyo.share.base.bean.c> r2) {
        o(new com.yy.hiyo.bbs.bussiness.share.helper.a(r2));
    }

    public final boolean q() {
        if (com.yy.hiyo.bbs.util.a.a.m() < 3) goto L6;
        return true;
    L6:
        return false;
    }
}
