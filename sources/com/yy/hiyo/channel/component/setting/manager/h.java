package com.yy.hiyo.channel.component.setting.manager;

import android.text.TextUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.common.DataTransformGroup;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.callback.a0;
import com.yy.appbase.service.g0;
import com.yy.appbase.service.u;
import com.yy.hiyo.channel.base.bean.ChannelUser;
import com.yy.hiyo.channel.base.service.d1;
import com.yy.hiyo.channel.component.setting.viewmodel.GroupSettingViewModel;
import com.yy.hiyo.proto.r;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class h {

    @NotNull
    public static final a g = null;

    @NotNull
    private final String a;

    @NotNull
    private final GroupSettingViewModel b;

    @NotNull
    private final com.yy.hiyo.channel.component.setting.viewmodel.j c;

    @NotNull
    private final List<UserInfoKS> d;

    @NotNull
    private final List<ChannelUser> e;

    @NotNull
    private final r.d f;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements u.a {
        final /* synthetic */ com.yy.hiyo.channel.component.setting.viewmodel.j.a<List<com.yy.hiyo.channel.component.setting.data.i>> a;
        final /* synthetic */ h b;

        public static final class a implements com.yy.appbase.common.g<List<? extends Long>> {
            final /* synthetic */ h a;

            a(h r1) {
                this.a = r1;
            }

            @Override // com.yy.appbase.common.g
            public /* bridge */ /* synthetic */ void a(List<? extends Long> r1, com.yy.appbase.common.c r2) {
                b(r1, r2);
            }

            public void b(@NotNull List<Long> r2, @NotNull com.yy.appbase.common.c r3) {
                Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
                Intrinsics.checkNotNullParameter(r3, "callback");
                h.c(this.a, r2, r3);
            }
        }

        /* JADX INFO: renamed from: com.yy.hiyo.channel.component.setting.manager.h$b$b, reason: collision with other inner class name */
        public static final class C1357b implements com.yy.appbase.common.g<List<? extends Long>> {
            final /* synthetic */ h a;
            final /* synthetic */ List<Long> b;

            C1357b(h r1, List<Long> r2) {
                this.a = r1;
                this.b = r2;
            }

            @Override // com.yy.appbase.common.g
            public /* bridge */ /* synthetic */ void a(List<? extends Long> r1, com.yy.appbase.common.c r2) {
                b(r1, r2);
            }

            public void b(@NotNull List<Long> r2, @NotNull com.yy.appbase.common.c r3) {
                Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
                Intrinsics.checkNotNullParameter(r3, "callback");
                h.a(this.a, this.b, r3);
            }
        }

        public static final class c implements com.yy.appbase.common.c {
            final /* synthetic */ com.yy.hiyo.channel.component.setting.viewmodel.j.a<List<com.yy.hiyo.channel.component.setting.data.i>> a;
            final /* synthetic */ h b;
            final /* synthetic */ List<com.yy.appbase.invite.a> c;

            c(com.yy.hiyo.channel.component.setting.viewmodel.j.a<List<com.yy.hiyo.channel.component.setting.data.i>> r1, h r2, List<com.yy.appbase.invite.a> r3) {
                this.a = r1;
                this.b = r2;
                this.c = r3;
            }

            @Override // com.yy.appbase.common.c
            public void onFinish() {
                com.yy.hiyo.channel.component.setting.viewmodel.j.a<List<com.yy.hiyo.channel.component.setting.data.i>> r0 = this.a;
                h r1 = this.b;
                r0.a(h.f(r1, h.e(r1), h.b(this.b), this.c), h.e(this.b).size());
                h.g(this.b);
            }
        }

        b(com.yy.hiyo.channel.component.setting.viewmodel.j.a<List<com.yy.hiyo.channel.component.setting.data.i>> r1, h r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.service.u.a
        public void a(@Nullable List<com.yy.appbase.invite.a> r5) {
            if (r5 != null) goto L5;
            this.a.a(kotlin.collections.r.m(), 0);
            return;
        L5:
            List r0 = h.d(this.b, r5);
            DataTransformGroup.f.a(r0).h(new a(this.b)).h(new C1357b(this.b, r0)).o(new c(this.a, this.b, r5));
        }

        @Override // com.yy.appbase.service.u.a
        public void b() {
            com.yy.base.logger.m.l("ChannelInviteMemberManager", "fetchFriendsData failed", new Object[0]);
        }
    }

    public static final class c implements a0 {
        final /* synthetic */ h a;
        final /* synthetic */ com.yy.appbase.common.c b;

        c(h r1, com.yy.appbase.common.c r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.service.callback.a0
        public void a(int r2, @Nullable String r3, @Nullable String r4) {
            com.yy.base.logger.m.d("ChannelInviteMemberManager", "fetchUserInfoById onFail, msg: %s, response: %s", new Object[]{r3, r4});
            this.b.onFinish();
        }

        @Override // com.yy.appbase.service.callback.a0
        public void b(int r2, @Nullable List<UserInfoKS> r3) {
            if (r3 == null) goto L5;
            h r4 = this.a;
            com.yy.appbase.common.c r0 = this.b;
            h.e(r4).addAll(r3);
            r0.onFinish();
            return;
        }

        @Override // com.yy.appbase.service.callback.a0
        public int id() {
            return 0;
        }
    }

    public static final class d implements d1.g {
        final /* synthetic */ com.yy.appbase.common.c a;
        final /* synthetic */ h b;

        d(com.yy.appbase.common.c r1, h r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.g
        public void a(@Nullable String r2, int r3, @Nullable String r4, @Nullable Exception r5) {
            this.a.onFinish();
            com.yy.base.logger.m.l("ChannelInviteMemberManager", "getRoles failed, channelId: " + r2 + " code: " + r3 + " tips: " + r4, new Object[0]);
        }

        @Override // com.yy.hiyo.channel.base.service.d1.g
        public void b(@Nullable String r3, @Nullable HashMap<Long, ChannelUser> r4) {
            if (r4 == null) goto L7;
            h r5 = this.b;
            Iterator<Map.Entry<Long, ChannelUser>> r6 = r4.entrySet().iterator();
        L5:
            if (r6.hasNext() == false) goto L7;
            Map.Entry<Long, ChannelUser> r0 = r6.next();
            h.b(r5).add(r0.getValue());
        L7:
            this.a.onFinish();
        }
    }

    static {
        g = new a(null);
    }

    public h(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.CHANNEL_ID);
        this.a = r3;
        this.b = new GroupSettingViewModel(r3);
        this.c = new com.yy.hiyo.channel.component.setting.viewmodel.j(r3);
        this.d = new ArrayList();
        this.e = new ArrayList();
        r.d r4 = new r.d();
        this.f = r4;
        r4.c = 20;
    }

    public static final /* synthetic */ void a(h r0, List r1, com.yy.appbase.common.c r2) {
        r0.i(r1, r2);
    }

    public static final /* synthetic */ List b(h r0) {
        return r0.e;
    }

    public static final /* synthetic */ void c(h r0, List r1, com.yy.appbase.common.c r2) {
        r0.k(r1, r2);
    }

    public static final /* synthetic */ List d(h r0, List r1) {
        return r0.l(r1);
    }

    public static final /* synthetic */ List e(h r0) {
        return r0.d;
    }

    public static final /* synthetic */ List f(h r0, List r1, List r2, List r3) {
        return r0.m(r1, r2, r3);
    }

    public static final /* synthetic */ void g(h r0) {
        r0.n();
    }

    private final void i(List<Long> r3, com.yy.appbase.common.c r4) {
        List<Long> r5 = j(r3, this.d);
        if ((!r5.isEmpty()) == false) goto L7;
        com.yy.appbase.kvomodule.module.c r0 = (com.yy.appbase.kvomodule.module.c) com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.c.class);
        if (r0 == null) goto L9;
        r0.z(r5, new c(this, r4));
        return;
    L9:
        return;
    L7:
        r4.onFinish();
    }

    private final List<Long> j(List<Long> r5, List<UserInfoKS> r6) {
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

    private final void k(List<Long> r3, com.yy.appbase.common.c r4) {
        this.b.F(r3, new d(r4, this));
    }

    private final List<Long> l(List<? extends com.yy.appbase.invite.a> r4) {
        ArrayList r0 = new ArrayList();
        Iterator<? extends com.yy.appbase.invite.a> r5 = r4.iterator();
    L4:
        if (r5.hasNext() == false) goto L6;
        r0.add(Long.valueOf(r5.next().a.i()));
        goto L4
    L6:
        return r0;
    }

    private final List<com.yy.hiyo.channel.component.setting.data.i> m(List<UserInfoKS> r18, List<ChannelUser> r19, List<com.yy.appbase.invite.a> r20) {
        ArrayList r0 = new ArrayList();
        Iterator<UserInfoKS> r1 = r18.iterator();
    L4:
        if (r1.hasNext() == false) goto L39;
        UserInfoKS r2 = r1.next();
        Iterator<T> r3 = r19.iterator();
    L6:
        Object r5 = null;
        if (r3.hasNext() == false) goto L14;
        Object r4 = r3.next();
        if (((ChannelUser) r4).uid != r2.uid) goto L11;
        boolean r8 = true;
    L12:
        if (r8 == false) goto L6;
    L15:
        ChannelUser r6 = (ChannelUser) r4;
        if (r6 == null) goto L18;
        int r7 = r6.roleType;
    L19:
        Iterator<T> r9 = r20.iterator();
    L21:
        if (r9.hasNext() == false) goto L28;
        Object r10 = r9.next();
        if (((com.yy.appbase.invite.a) r10).a.i() != r2.uid) goto L25;
        boolean r11 = true;
    L26:
        if (r11 == false) goto L21;
        r5 = r10;
        goto L28
    L25:
        r11 = false;
    L28:
        com.yy.appbase.invite.a r12 = (com.yy.appbase.invite.a) r5;
        if (r12 == null) goto L33;
        com.yy.appbase.kvo.a r13 = r12.a;
        if (r13 == null) goto L33;
        long r14 = r13.d();
    L34:
        com.yy.hiyo.channel.component.setting.data.g r15 = new com.yy.hiyo.channel.component.setting.data.g(r6, r2, r14);
        if (r7 > 1) goto L37;
        boolean r16 = true;
    L38:
        r0.add(new com.yy.hiyo.channel.component.setting.data.i(r15, 0, r16, false, 10, null));
        goto L4
    L37:
        r16 = false;
    L33:
        r14 = 0;
        goto L34
    L18:
        r7 = -1;
        goto L19
    L11:
        r8 = false;
        goto L12
    L14:
        r4 = null;
        goto L15
    L39:
        return r0;
    }

    private final void n() {
        this.d.clear();
        this.e.clear();
    }

    public final void h(@NotNull com.yy.hiyo.channel.component.setting.viewmodel.j.a<List<com.yy.hiyo.channel.component.setting.data.i>> r3) {
        Intrinsics.checkNotNullParameter(r3, "callback");
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L8;
        u r1 = (u) r0.U(u.class);
        if (r1 == null) goto L9;
        r1.c9(new b(r3, this), "");
        return;
    L9:
        return;
    }
}
