package com.yy.hiyo.channel.component.setting.viewmodel;

import android.text.TextUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.callback.a0;
import com.yy.appbase.service.g0;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.hiyo.channel.base.bean.ChannelUser;
import com.yy.hiyo.channel.base.service.d1;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class j {

    @NotNull
    private final String a;

    @NotNull
    private final String b;

    @Nullable
    private com.yy.hiyo.channel.base.service.j c;

    @Nullable
    private com.yy.hiyo.channel.component.invite.online.data.e d;
    private long e;

    public interface a<T> {

        /* JADX INFO: renamed from: com.yy.hiyo.channel.component.setting.viewmodel.j$a$a, reason: collision with other inner class name */
        public static final class C1360a {
            public static <T> void a(@NotNull a<T> r0, @NotNull HashMap<Long, Boolean> r1) {
                Intrinsics.checkNotNullParameter(r1, RemoteMessageConst.DATA);
            }
        }

        void a(T r1, long r2);

        void b(@NotNull HashMap<Long, Boolean> r1);
    }

    public static final class b implements d1.i {
        final /* synthetic */ j a;
        final /* synthetic */ a<List<com.yy.hiyo.channel.component.setting.data.i>> b;

        b(j r1, a<List<com.yy.hiyo.channel.component.setting.data.i>> r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.i
        public void a(@Nullable com.yy.hiyo.channel.base.service.j r2, int r3, @Nullable String r4, @Nullable Exception r5) {
            com.yy.base.logger.m.d(j.f(this.a), "fetchGroupAllMember onFail, code: %d, errorTips: %s", new Object[]{Integer.valueOf(r3), r4});
            this.b.a(r.m(), 0);
        }

        @Override // com.yy.hiyo.channel.base.service.d1.i
        public void b(@Nullable com.yy.hiyo.channel.base.service.j r9, long r10, @Nullable List<? extends ChannelUser> r12) {
            com.yy.base.logger.m.l(j.f(this.a), "fetchGroupAllMember total: " + r10, new Object[0]);
            if (r12 == null) goto L6;
            j r2 = this.a;
            r2.o(r12, r10, j.g(r2, r12), this.b);
            return;
        }
    }

    public static final class c implements d1.i {
        final /* synthetic */ com.yy.base.callback.a<Long> a;
        final /* synthetic */ j b;

        c(com.yy.base.callback.a<Long> r1, j r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.i
        public void a(@Nullable com.yy.hiyo.channel.base.service.j r2, int r3, @Nullable String r4, @Nullable Exception r5) {
            com.yy.base.logger.m.d(j.f(this.b), "fetchGroupAllMemberCounts onFail, code: %d, errorTips: %s", new Object[]{Integer.valueOf(r3), r4});
            this.a.onResponse(0L);
        }

        @Override // com.yy.hiyo.channel.base.service.d1.i
        public void b(@Nullable com.yy.hiyo.channel.base.service.j r1, long r2, @Nullable List<? extends ChannelUser> r4) {
            this.a.onResponse(Long.valueOf(r2));
        }
    }

    public static final class d implements d1.i {
        final /* synthetic */ j a;
        final /* synthetic */ a<List<com.yy.hiyo.channel.component.setting.data.i>> b;
        final /* synthetic */ boolean c;

        d(j r1, a<List<com.yy.hiyo.channel.component.setting.data.i>> r2, boolean r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.i
        public void a(@Nullable com.yy.hiyo.channel.base.service.j r2, int r3, @Nullable String r4, @Nullable Exception r5) {
            com.yy.base.logger.m.d(j.f(this.a), "fetchGroupMembersByRole onFail, code: %d, errorTips: %s", new Object[]{Integer.valueOf(r3), r4});
            ToastUtils.l(com.yy.base.g.b, R.string.str_network_not_capable);
            this.b.a(r.m(), 0);
        }

        @Override // com.yy.hiyo.channel.base.service.d1.i
        public void b(@Nullable com.yy.hiyo.channel.base.service.j r10, long r11, @Nullable List<? extends ChannelUser> r13) {
            if (r13 == null) goto L7;
            j r12 = this.a;
            a<List<com.yy.hiyo.channel.component.setting.data.i>> r6 = this.b;
            boolean r7 = this.c;
            List<Long> r8 = j.g(r12, r13);
            r12.o(r13, r11, r8, r6);
            if (r7 == false) goto L8;
            j.e(r12, r8, r6);
            return;
        L8:
            return;
        }
    }

    public static final class e implements com.yy.appbase.common.e<com.yy.hiyo.channel.component.invite.online.data.g> {
        final /* synthetic */ com.yy.appbase.common.e<List<com.yy.hiyo.channel.component.setting.data.i>> a;
        final /* synthetic */ j b;

        e(com.yy.appbase.common.e<List<com.yy.hiyo.channel.component.setting.data.i>> r1, j r2) {
            this.a = r1;
            this.b = r2;
        }

        public void a(@Nullable com.yy.hiyo.channel.component.invite.online.data.g r4) {
            ArrayList r0 = new ArrayList();
            if (r4 == null) goto L5;
            List<com.yy.hiyo.channel.component.invite.base.b> r1 = r4.a();
        L7:
            if (com.yy.base.utils.r.f(r1) == false) goto L12;
            com.yy.appbase.common.e<List<com.yy.hiyo.channel.component.setting.data.i>> r5 = this.a;
            if (r5 == null) goto L16;
            r5.onResult(r0);
            return;
        L16:
            return;
        L12:
            com.yy.appbase.common.e<List<com.yy.hiyo.channel.component.setting.data.i>> r2 = this.a;
            if (r2 == null) goto L17;
            j r3 = this.b;
            Intrinsics.e(r4);
            List<com.yy.hiyo.channel.component.invite.base.b> r6 = r4.a();
            Intrinsics.checkNotNullExpressionValue(r6, "data!!.onlineList");
            r2.onResult(j.d(r3, r6));
            return;
        L17:
            return;
        L5:
            r1 = null;
            goto L7
        }

        @Override // com.yy.appbase.common.e
        public /* bridge */ /* synthetic */ void onResult(com.yy.hiyo.channel.component.invite.online.data.g r1) {
            a(r1);
        }
    }

    public static final class f implements com.yy.appbase.service.callback.h {
        final /* synthetic */ a<List<com.yy.hiyo.channel.component.setting.data.i>> a;
        final /* synthetic */ j b;

        f(a<List<com.yy.hiyo.channel.component.setting.data.i>> r1, j r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.service.callback.h
        public void b(@Nullable HashMap<Long, Boolean> r2) {
            if (r2 == null) goto L5;
            this.a.b(r2);
            return;
        }

        @Override // com.yy.appbase.service.callback.h
        public void c(@Nullable String r3, @Nullable Exception r4) {
            com.yy.base.logger.m.l(j.f(this.b), "fetchOnlineStatus failed, code: " + r3, new Object[0]);
        }
    }

    public static final class g implements a0 {
        final /* synthetic */ j a;
        final /* synthetic */ List<UserInfoKS> b;
        final /* synthetic */ ArrayList<ChannelUser> c;
        final /* synthetic */ a<List<com.yy.hiyo.channel.component.setting.data.i>> d;
        final /* synthetic */ long f;

        g(j r1, List<UserInfoKS> r2, ArrayList<ChannelUser> r3, a<List<com.yy.hiyo.channel.component.setting.data.i>> r4, long r5) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
            this.f = r5;
        }

        public static /* synthetic */ void c(j r0, ArrayList r1, List r2, a r3, long r4) {
            e(r0, r1, r2, r3, r4);
        }

        public static /* synthetic */ void d(a r0, List r1, long r2) {
            f(r0, r1, r2);
        }

        private static final void e(j r1, ArrayList r2, List r3, final a r4, final long r5) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            Intrinsics.checkNotNullParameter(r2, "$memberCopy");
            Intrinsics.checkNotNullParameter(r3, "$cacheUserInfoKSList");
            Intrinsics.checkNotNullParameter(r4, "$callback");
            final List r6 = j.c(r1, r2, r3);
            u.W(new l(r4, r6, r5));
        }

        private static final void f(a r1, List r2, long r3) {
            Intrinsics.checkNotNullParameter(r1, "$callback");
            Intrinsics.checkNotNullParameter(r2, "$result");
            r1.a(r2, r3);
        }

        @Override // com.yy.appbase.service.callback.a0
        public void a(int r3, @Nullable String r4, @Nullable String r5) {
            com.yy.base.logger.m.d(j.f(this.a), "fetchUserInfoById onFail, msg: %s, response: %s", new Object[]{r4, r5});
            this.d.a(r.m(), 0);
        }

        @Override // com.yy.appbase.service.callback.a0
        public void b(int r10, @Nullable List<UserInfoKS> r11) {
            String r12 = j.f(this.a);
            StringBuilder r0 = new StringBuilder();
            r0.append("fetchUserInfoById onSuccess, size: ");
            if (r11 == null) goto L5;
            Integer r1 = Integer.valueOf(r11.size());
        L6:
            r0.append(r1);
            com.yy.base.logger.m.l(r12, r0.toString(), new Object[0]);
            if (r11 == null) goto L10;
            final List<UserInfoKS> r5 = this.b;
            final j r3 = this.a;
            final ArrayList<ChannelUser> r4 = this.c;
            final a<List<com.yy.hiyo.channel.component.setting.data.i>> r6 = this.d;
            final long r7 = this.f;
            r5.addAll(r11);
            u.q(new k(r3, r4, r5, r6, r7));
            return;
        L10:
            return;
        L5:
            r1 = null;
            goto L6
        }

        @Override // com.yy.appbase.service.callback.a0
        public int id() {
            return 0;
        }
    }

    public j(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.CHANNEL_ID);
        this.a = r3;
        this.b = "GroupMemberListModel";
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L7;
        com.yy.hiyo.channel.base.l r1 = (com.yy.hiyo.channel.base.l) r0.U(com.yy.hiyo.channel.base.l.class);
        if (r1 == null) goto L7;
        com.yy.hiyo.channel.base.service.j r4 = r1.tm(r3);
    L8:
        this.c = r4;
        if (r4 == null) goto L12;
        this.d = new com.yy.hiyo.channel.component.invite.online.data.e(r4);
        return;
    L12:
        return;
    L7:
        r4 = null;
        goto L8
    }

    public static /* synthetic */ void a(a r0, List r1, long r2) {
        q(r0, r1, r2);
    }

    public static /* synthetic */ void b(j r0, List r1, List r2, a r3, long r4) {
        p(r0, r1, r2, r3, r4);
    }

    public static final /* synthetic */ List c(j r0, List r1, List r2) {
        return r0.h(r1, r2);
    }

    public static final /* synthetic */ List d(j r0, List r1) {
        return r0.i(r1);
    }

    public static final /* synthetic */ void e(j r0, List r1, a r2) {
        r0.n(r1, r2);
    }

    public static final /* synthetic */ String f(j r0) {
        return r0.b;
    }

    public static final /* synthetic */ List g(j r0, List r1) {
        return r0.t(r1);
    }

    private final List<com.yy.hiyo.channel.component.setting.data.i> h(List<? extends ChannelUser> r13, List<UserInfoKS> r14) {
        ArrayList r0 = new ArrayList();
        Iterator<? extends ChannelUser> r15 = r13.iterator();
    L4:
        if (r15.hasNext() == false) goto L8;
        ChannelUser r1 = r15.next();
        int r2 = s(r1.uid, r14);
        if (r2 == (-1)) goto L4;
        r0.add(new com.yy.hiyo.channel.component.setting.data.i(new com.yy.hiyo.channel.component.setting.data.g(ChannelUser.obtain(r1.uid, r1.roleType, r1.remark, r1.title, r1.status), r14.get(r2), 0, 4, null), 0, false, false, 14, null));
        goto L4
    L8:
        return r0;
    }

    private final List<com.yy.hiyo.channel.component.setting.data.i> i(List<? extends com.yy.hiyo.channel.component.invite.base.b> r12) {
        ArrayList r0 = new ArrayList();
        Iterator<? extends com.yy.hiyo.channel.component.invite.base.b> r13 = r12.iterator();
    L4:
        if (r13.hasNext() == false) goto L9;
        com.yy.hiyo.channel.component.invite.base.b r1 = r13.next();
        if (r1.h == true) goto L4;
        r0.add(new com.yy.hiyo.channel.component.setting.data.i(new com.yy.hiyo.channel.component.setting.data.g(ChannelUser.obtain(r1.a, r1.g), r1.c, 0, 4, null), 0, false, false, 14, null));
        goto L4
    L9:
        return r0;
    }

    private final void n(List<Long> r3, a<List<com.yy.hiyo.channel.component.setting.data.i>> r4) {
        ArrayList<Long> r0 = new ArrayList();
        r0.addAll(r3);
        c0 r5 = ServiceManagerProxy.d();
        if (r5 == null) goto L8;
        g0 r6 = (g0) r5.U(g0.class);
        if (r6 == null) goto L9;
        r6.oy(r0, new f(r4, this));
        return;
    L9:
        return;
    }

    private static final void p(j r1, List r2, List r3, final a r4, final long r5) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$members");
        Intrinsics.checkNotNullParameter(r3, "$cacheUserInfoKSList");
        Intrinsics.checkNotNullParameter(r4, "$callback");
        final List<com.yy.hiyo.channel.component.setting.data.i> r6 = r1.h(new ArrayList(r2), r3);
        u.W(new i(r4, r6, r5));
    }

    private static final void q(a r1, List r2, long r3) {
        Intrinsics.checkNotNullParameter(r1, "$callback");
        Intrinsics.checkNotNullParameter(r2, "$result");
        r1.a(r2, r3);
    }

    private final List<Long> r(List<Long> r5, List<UserInfoKS> r6) {
        ArrayList r0 = new ArrayList();
        g0 r1 = (g0) ServiceManagerProxy.getService(g0.class);
        if (r1 == null) goto L11;
        Iterator<Long> r7 = r5.iterator();
    L6:
        if (r7.hasNext() == false) goto L11;
        UserInfoKS r2 = r1.u3(r7.next().longValue());
        Intrinsics.checkNotNullExpressionValue(r2, "it.getUserInfo(uid)");
        if (TextUtils.isEmpty(r2.nick) == true) goto L9;
        r6.add(r2);
        goto L6
    L9:
        r0.add(Long.valueOf(r2.uid));
    L11:
        return r0;
    }

    private final int s(long r7, List<UserInfoKS> r9) {
        int r0 = r9.size();
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L8;
        if (r7 == r9.get(r2).uid) goto L6;
        r2 = r2 + 1;
        goto L3
    L6:
        return r2;
    L8:
        com.yy.base.logger.m.l(this.b, "findUser failed, uid: " + r7, new Object[0]);
        return -1;
    }

    private final List<Long> t(List<? extends ChannelUser> r4) {
        ArrayList r0 = new ArrayList();
        Iterator<? extends ChannelUser> r5 = r4.iterator();
    L4:
        if (r5.hasNext() == false) goto L6;
        r0.add(Long.valueOf(r5.next().uid));
        goto L4
    L6:
        return r0;
    }

    public final void j(int r3, int r4, @NotNull a<List<com.yy.hiyo.channel.component.setting.data.i>> r5) {
        Intrinsics.checkNotNullParameter(r5, "callback");
        com.yy.hiyo.channel.base.service.j r0 = this.c;
        if (r0 == null) goto L8;
        d1 r1 = r0.t3();
        if (r1 == null) goto L9;
        r1.Ha(r3, r4, new b(this, r5));
        return;
    L9:
        return;
    }

    public final void k(int r3, int r4, @NotNull com.yy.base.callback.a<Long> r5) {
        Intrinsics.checkNotNullParameter(r5, "callback");
        com.yy.hiyo.channel.base.service.j r0 = this.c;
        if (r0 == null) goto L8;
        d1 r1 = r0.t3();
        if (r1 == null) goto L9;
        r1.Ha(r3, r4, new c(r5, this));
        return;
    L9:
        return;
    }

    public final void l(int r3, int r4, int r5, boolean r6, @NotNull a<List<com.yy.hiyo.channel.component.setting.data.i>> r7) {
        Intrinsics.checkNotNullParameter(r7, "callback");
        com.yy.hiyo.channel.base.service.j r0 = this.c;
        if (r0 == null) goto L8;
        d1 r1 = r0.t3();
        if (r1 == null) goto L9;
        r1.vb(r3, r4, r5, new d(this, r7, r6));
        return;
    L9:
        return;
    }

    public final void m(@NotNull com.yy.hiyo.proto.r.d r3, @Nullable com.yy.appbase.common.e<List<com.yy.hiyo.channel.component.setting.data.i>> r4) {
        Intrinsics.checkNotNullParameter(r3, "page");
        com.yy.hiyo.channel.component.invite.online.data.e r0 = this.d;
        if (r0 == null) goto L6;
        r0.c(r3, new e(r4, this));
        return;
    }

    public final void o(@NotNull final List<? extends ChannelUser> r12, final long r13, @NotNull List<Long> r15, @NotNull final a<List<com.yy.hiyo.channel.component.setting.data.i>> r16) {
        Intrinsics.checkNotNullParameter(r12, "members");
        Intrinsics.checkNotNullParameter(r15, "uidList");
        Intrinsics.checkNotNullParameter(r16, "callback");
        ArrayList r5 = new ArrayList(r12);
        final ArrayList r4 = new ArrayList();
        List<Long> r0 = r(r15, r4);
        if ((!r0.isEmpty()) == false) goto L7;
        com.yy.appbase.kvomodule.module.c r1 = (com.yy.appbase.kvomodule.module.c) com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.c.class);
        if (r1 == null) goto L9;
        r1.z(r0, new g(this, r4, r5, r16, r13));
        return;
    L9:
        return;
    L7:
        u.q(new h(this, r12, r4, r16, r13));
    }

    public final void u(long r1) {
        this.e = r1;
    }
}
