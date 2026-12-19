package com.yy.hiyo.channel.module.recommend.v2.specialtab.mychannel;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.callback.a0;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.r;
import com.yy.base.utils.x0;
import com.yy.framework.core.t;
import com.yy.framework.core.y;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.EntryInfo;
import com.yy.hiyo.channel.base.FirstEntType;
import com.yy.hiyo.channel.base.bean.MyJoinChannelItem;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.bean.s0;
import com.yy.hiyo.channel.base.l;
import com.yy.hiyo.channel.base.m;
import com.yy.hiyo.channel.base.p;
import com.yy.hiyo.channel.base.z;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class d implements t {

    @NotNull
    private final String a;

    @Nullable
    private MyChannelListPage b;

    @Nullable
    private l.c c;

    @NotNull
    private p d;

    public static final class a implements l.c {
        final /* synthetic */ d a;

        a(d r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.l.c
        public /* synthetic */ void Ej() {
            m.b(this);
        }

        @Override // com.yy.hiyo.channel.base.l.c
        public /* synthetic */ void WH(String r1, s0 r2) {
            m.d(this, r1, r2);
        }

        @Override // com.yy.hiyo.channel.base.l.c
        public /* synthetic */ void j8(String r1, int r2) {
            m.a(this, r1, r2);
        }

        @Override // com.yy.hiyo.channel.base.l.c
        public void x6() {
            com.yy.base.logger.m.l(d.g(this.a), "onMyJoinedChannelsListChange", new Object[0]);
            this.a.n(false);
        }

        @Override // com.yy.hiyo.channel.base.l.c
        public /* synthetic */ void zC(HashMap r1) {
            m.e(this, r1);
        }
    }

    public static final class b implements a0 {
        final /* synthetic */ ArrayList<MyJoinChannelItem> a;
        final /* synthetic */ d b;
        final /* synthetic */ long c;

        b(ArrayList<MyJoinChannelItem> r1, d r2, long r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        public static /* synthetic */ void c(d r0) {
            d(r0);
        }

        private static final void d(d r1) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            MyChannelListPage r2 = d.f(r1);
            if (r2 == null) goto L6;
            r2.showNetworkError();
            return;
        }

        @Override // com.yy.appbase.service.callback.a0
        public void a(int r2, @Nullable String r3, @Nullable String r4) {
            com.yy.base.logger.m.l(d.g(this.b), "convertChannelInfo getUserInfos onFailed: %s", new Object[]{r3});
            final d r5 = this.b;
            u.W(new e(r5));
        }

        @Override // com.yy.appbase.service.callback.a0
        public void b(int r10, @Nullable List<UserInfoKS> r11) {
            ArrayList r12 = new ArrayList();
            Iterator<MyJoinChannelItem> r0 = this.a.iterator();
        L4:
            if (r0.hasNext() == false) goto L16;
            MyJoinChannelItem r1 = r0.next();
            Intrinsics.checkNotNullExpressionValue(r1, "channelInfo");
            z r2 = new z(false, r1);
            if (r.f(r11) == true) goto L15;
            Intrinsics.e(r11);
            Iterator<UserInfoKS> r3 = r11.iterator();
        L9:
            if (r3.hasNext() == false) goto L15;
            UserInfoKS r4 = r3.next();
            if (r4 == null) goto L9;
            if (r2.ownerUid != r4.uid) goto L9;
            r2.a = r4.avatar;
            r2.c = r4.sex;
        L15:
            r12.add(r2);
            goto L4
        L16:
            d.h(this.b, r12, this.c);
        }

        @Override // com.yy.appbase.service.callback.a0
        public int id() {
            return 0;
        }
    }

    public static final class c implements p {
        final /* synthetic */ d a;
        final /* synthetic */ MyChannelListPage b;

        public static final class a implements com.yy.appbase.permission.helper.a {
            final /* synthetic */ d a;
            final /* synthetic */ Ref$ObjectRef<EnterParam> b;

            a(d r1, Ref$ObjectRef<EnterParam> r2) {
                this.a = r1;
                this.b = r2;
            }

            @Override // com.yy.appbase.permission.helper.a
            public void a(@NotNull String[] r2) {
                Intrinsics.checkNotNullParameter(r2, "permission");
            }

            @Override // com.yy.appbase.permission.helper.a
            public void b(@NotNull String[] r3) {
                Intrinsics.checkNotNullParameter(r3, "permission");
                d r4 = this.a;
                EnterParam r0 = this.b.element;
                Intrinsics.checkNotNullExpressionValue(r0, RemoteMessageConst.MessageBody.PARAM);
                d.e(r4, r0);
            }
        }

        c(d r1, MyChannelListPage r2) {
            this.a = r1;
            this.b = r2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v6, types: [T, com.yy.hiyo.channel.base.EnterParam, java.lang.Object] */
        @Override // com.yy.hiyo.channel.base.p
        public void a(@NotNull MyJoinChannelItem r11) {
            Intrinsics.checkNotNullParameter(r11, "channelInfo");
            com.yy.base.logger.m.l(d.g(this.a), "onChannelItemClick: %s %s", new Object[]{r11.cid, r11.name});
            Ref$ObjectRef r0 = new Ref$ObjectRef();
            ?? r1 = EnterParam.of(r11.cid).Z(32).a0(new EntryInfo(FirstEntType.MY_CHANNEL, null, null, 6, null)).V();
            r0.element = r1;
            ChannelPluginData r2 = r11.mPluginData;
            Integer r4 = null;
            if (r2 == null) goto L10;
            EnterParam r12 = (EnterParam) r1;
            if (r2 == null) goto L7;
            r4 = Integer.valueOf(r2.mode);
        L7:
            r1.setExtra("pluginType", r4);
        L8:
            d r13 = this.a;
            T r3 = r0.element;
            Intrinsics.checkNotNullExpressionValue(r3, RemoteMessageConst.MessageBody.PARAM);
            d.e(r13, (EnterParam) r3);
            return;
        L10:
            if ((r11 instanceof z) == false) goto L28;
            z r14 = (z) r11;
            if (r14.e() != null) goto L14;
            return;
        L14:
            if (r14.e().mPluginData == null) goto L32;
            EnterParam r5 = (EnterParam) r0.element;
            ChannelPluginData r6 = r14.e().mPluginData;
            if (r6 == null) goto L18;
            r4 = Integer.valueOf(r6.mode);
        L18:
            r5.setExtra("pluginType", r4);
            ChannelPluginData r7 = r14.e().mPluginData;
            if (r7 == null) goto L21;
            boolean r8 = Intrinsics.c(r7.getExt("is_video_open", Boolean.FALSE), Boolean.TRUE);
        L22:
            if (r8 == false) goto L8;
            Context r9 = this.b.getContext();
            Intrinsics.f(r9, "null cannot be cast to non-null type android.app.Activity");
            if (com.yy.appbase.permission.helper.e.q((Activity) r9) == true) goto L8;
            if (r14.e().ownerUid != com.yy.appbase.account.b.n()) goto L8;
            com.yy.base.logger.m.l(d.g(this.a), "click my room noCamerapermission", new Object[0]);
            Context r15 = this.b.getContext();
            Intrinsics.f(r15, "null cannot be cast to non-null type android.app.Activity");
            com.yy.appbase.permission.helper.e.D((Activity) r15, new a(this.a, r0));
            return;
        L21:
            r8 = false;
            goto L22
        L32:
            return;
        L28:
            d r16 = this.a;
            Intrinsics.checkNotNullExpressionValue(r1, RemoteMessageConst.MessageBody.PARAM);
            EnterParam r10 = (EnterParam) r1;
            d.e(r16, r1);
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.channel.module.recommend.v2.specialtab.mychannel.d$d, reason: collision with other inner class name */
    @SourceDebugExtension
    public static final class C1449d implements l.f {
        final /* synthetic */ d a;

        /* JADX INFO: renamed from: com.yy.hiyo.channel.module.recommend.v2.specialtab.mychannel.d$d$a */
        @SourceDebugExtension
        public static final class a implements Runnable {
            final /* synthetic */ d a;
            final /* synthetic */ ArrayList b;

            public a(d r1, ArrayList r2) {
                this.a = r1;
                this.b = r2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                d.j(this.a, this.b, 0, 2, null);
            }
        }

        C1449d(d r1) {
            this.a = r1;
        }

        public static /* synthetic */ void c(d r0) {
            d(r0);
        }

        private static final void d(d r1) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            MyChannelListPage r2 = d.f(r1);
            if (r2 == null) goto L6;
            r2.showNetworkError();
            return;
        }

        @Override // com.yy.hiyo.channel.base.l.f
        public void a(int r3, @Nullable Exception r4) {
            com.yy.base.logger.m.l(d.g(this.a), "refreshChannelList onError: %s", new Object[]{Integer.valueOf(r3)});
            final d r5 = this.a;
            u.W(new f(r5));
        }

        @Override // com.yy.hiyo.channel.base.l.f
        public void b(@Nullable ArrayList<MyJoinChannelItem> r12) {
            boolean r1 = true;
            com.yy.base.logger.m.l(d.g(this.a), "refreshChannelList success size: %s", new Object[]{Integer.valueOf(r.t(r12))});
            if (r12 != null) goto L5;
        L8:
            if (r1 == false) goto L11;
            this.a.r(new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList());
            return;
        L11:
            if (u.O() == false) goto L13;
            u.T(new a(this.a, r12), 0, com.yy.weight.extensions.a.C2724a.b.a());
            return;
        L13:
            d.j(this.a, r12, 0, 2, null);
            return;
        L5:
            if (r12.isEmpty() == true) goto L8;
            r1 = false;
            goto L8
        }
    }

    public d(@NotNull MyChannelListPage r2) {
        Intrinsics.checkNotNullParameter(r2, "page");
        this.a = "ChannelModule_ChannelListPresent";
        c r0 = new c(this, r2);
        this.d = r0;
        this.b = r2;
        if (r2 == null) goto L5;
        r2.setChannelItemClickListener(r0);
    L5:
        MyChannelListPage r3 = this.b;
        if (r3 == null) goto L8;
        r3.setOnStatusClickListener(new com.yy.hiyo.channel.module.recommend.v2.specialtab.mychannel.a(this));
    L8:
        this.c = new a(this);
        l r4 = l();
        if (r4 == null) goto L11;
        r4.dH(this.c);
    L11:
        com.yy.framework.core.z.i().p(com.yy.framework.core.e.r, this);
        com.yy.framework.core.z.i().p(com.yy.framework.core.e.q, this);
        com.yy.framework.core.z.i().p(com.yy.appbase.notify.a.x0, this);
    }

    public static /* synthetic */ Boolean a(MyJoinChannelItem r0) {
        return p(r0);
    }

    public static /* synthetic */ void b(d r0, List r1, List r2, List r3, List r4, List r5) {
        s(r0, r1, r2, r3, r4, r5);
    }

    public static /* synthetic */ void c(d r0, View r1) {
        d(r0, r1);
    }

    private static final void d(d r3, View r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        com.yy.base.logger.m.l(r3.a, "click retry", new Object[0]);
        o(r3, false, 1, null);
    }

    public static final /* synthetic */ void e(d r0, EnterParam r1) {
        r0.k(r1);
    }

    public static final /* synthetic */ MyChannelListPage f(d r0) {
        return r0.b;
    }

    public static final /* synthetic */ String g(d r0) {
        return r0.a;
    }

    public static final /* synthetic */ void h(d r0, List r1, long r2) {
        r0.t(r1, r2);
    }

    private final void i(ArrayList<MyJoinChannelItem> r6, long r7) {
        ArrayList r0 = new ArrayList();
        Intrinsics.e(r6);
        Iterator<MyJoinChannelItem> r1 = r6.iterator();
    L4:
        if (r1.hasNext() == false) goto L8;
        MyJoinChannelItem r2 = r1.next();
        if (r0.contains(Long.valueOf(r2.ownerUid)) == true) goto L4;
        r0.add(Long.valueOf(r2.ownerUid));
        goto L4
    L8:
        ((com.yy.appbase.kvomodule.module.c) com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.c.class)).z(r0, new b(r6, this, r7));
    }

    static /* synthetic */ void j(d r0, ArrayList r1, long r2, int r4, Object r5) {
        if ((r4 & 2) == 0) goto L5;
        r2 = com.yy.appbase.account.b.n();
    L5:
        r0.i(r1, r2);
    }

    private final void k(EnterParam r3) {
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L8;
        com.yy.hiyo.channel.base.t r1 = (com.yy.hiyo.channel.base.t) r0.U(com.yy.hiyo.channel.base.t.class);
        if (r1 == null) goto L9;
        r1.zd(r3);
        return;
    L9:
        return;
    }

    private final l l() {
        c0 r0 = ServiceManagerProxy.d();
        if (r0 != null) goto L7;
        return null;
    L7:
        return (l) r0.U(l.class);
    }

    private final void m(List<z> r7) {
        Iterator<T> r8 = r7.iterator();
    L4:
        if (r8.hasNext() == false) goto L15;
        z r0 = (z) r8.next();
        if (Intrinsics.c(r0.e().source, "hago.game") == false) goto L4;
        String r1 = r0.e().indieGameName;
        if (r1 == null) goto L13;
        Intrinsics.checkNotNullExpressionValue(r1, "indieGameName");
        if (r0.e().myRoleData.roleType != 15) goto L12;
        String r2 = x0.l(R.string.tag_channel_game_group_create, new Object[]{r1});
    L14:
        r0.i(r2);
        goto L4
    L12:
        r2 = x0.l(R.string.tag_channel_game_group_join, new Object[]{r1});
        goto L14
    L13:
        r2 = null;
        goto L14
    }

    public static /* synthetic */ void o(d r0, boolean r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L5;
        r1 = true;
    L5:
        r0.n(r1);
    }

    private static final Boolean p(MyJoinChannelItem r2) {
        if (Intrinsics.c(r2.source, "hago.game") == true) goto L5;
    L8:
        boolean r3 = true;
    L10:
        return Boolean.valueOf(r3);
    L5:
        if (r2.transClient == true) goto L8;
        r3 = false;
        goto L10
    }

    private static final void s(d r7, List r8, List r9, List r10, List r11, List r12) {
        Intrinsics.checkNotNullParameter(r7, "this$0");
        Intrinsics.checkNotNullParameter(r8, "$myChannelList");
        Intrinsics.checkNotNullParameter(r9, "$myRoomList");
        Intrinsics.checkNotNullParameter(r10, "$adminChannelList");
        Intrinsics.checkNotNullParameter(r11, "$manageRoomList");
        Intrinsics.checkNotNullParameter(r12, "$joinedChannelList");
        MyChannelListPage r0 = r7.b;
        if (r0 == null) goto L5;
        r0.hideAllStatus();
    L5:
        MyChannelListPage r1 = r7.b;
        if (r1 == null) goto L9;
        r1.jc(r8, r9, r10, r11, r12);
        return;
    }

    private final void t(List<z> r11, long r12) {
        ArrayList r1 = new ArrayList();
        ArrayList r2 = new ArrayList();
        ArrayList r3 = new ArrayList();
        ArrayList r4 = new ArrayList();
        ArrayList r5 = new ArrayList();
        Iterator<z> r13 = r11.iterator();
    L4:
        if (r13.hasNext() == false) goto L42;
        z r0 = r13.next();
        if (r0.myRoleData == null) goto L40;
        if (r0.isVideoAnchor(r12) == true) goto L9;
        int r6 = r0.myRoleData.roleType;
        String r9 = null;
        if (r6 == 15) goto L13;
        if (r6 != 10) goto L40;
        if (r0.e().mPluginData == null) goto L39;
        ChannelPluginData r7 = r0.e().mPluginData;
        if (r7 == null) goto L34;
        r9 = r7.getPluginId();
    L34:
        if (Intrinsics.c(r9, "base") == true) goto L39;
        if (r0.e().isGroupParty() == true) goto L4;
        r4.add(r0);
    L39:
        r3.add(r0);
        goto L4
    L13:
        if (r0.e().mPluginData == null) goto L25;
        ChannelPluginData r8 = r0.e().mPluginData;
        if (r8 == null) goto L18;
        r9 = r8.getPluginId();
    L18:
        if (Intrinsics.c(r9, "base") == true) goto L25;
        if (r0.e().isGroupParty() == false) goto L9;
        if (Intrinsics.c(r0.source, "hago.amongus-user") == false) goto L4;
    L25:
        r1.add(r0);
    L9:
        r2.add(r0);
    L40:
        r5.add(r0);
        goto L4
    L42:
        if (r.f(r1) == true) goto L45;
        kotlin.collections.r.y(r1);
        r1.get(r1.size() - 1).p(true);
    L45:
        if (r.f(r2) == true) goto L48;
        kotlin.collections.r.y(r2);
        r2.get(r2.size() - 1).p(true);
    L48:
        if (r.f(r3) == true) goto L51;
        kotlin.collections.r.y(r3);
        r3.get(r3.size() - 1).p(true);
    L51:
        if (r.f(r4) == true) goto L54;
        kotlin.collections.r.y(r4);
        r4.get(r4.size() - 1).p(true);
    L54:
        if (r.f(r5) == true) goto L56;
        kotlin.collections.r.y(r5);
        r5.get(r5.size() - 1).p(true);
    L56:
        r(r1, r2, r3, r4, r5);
    }

    public final void n(boolean r4) {
        if (r4 == false) goto L6;
        MyChannelListPage r0 = this.b;
        if (r0 == null) goto L6;
        r0.showLoading();
    L6:
        l r1 = l();
        if (r1 == null) goto L10;
        r1.zu(new C1449d(this), r4, new com.yy.hiyo.channel.module.recommend.v2.specialtab.mychannel.b());
        return;
    }

    @Override // com.yy.framework.core.t
    public void notify(@Nullable y r5) {
        if (r5 != null) goto L5;
    L7:
        boolean r2 = false;
    L8:
        if (r2 == false) goto L12;
        MyChannelListPage r6 = this.b;
        if (r6 == null) goto L20;
        r6.lc();
        return;
    L20:
        return;
    L12:
        if (r5 != null) goto L14;
    L16:
        boolean r7 = false;
    L17:
        if (r7 == false) goto L22;
        o(this, false, 1, null);
        return;
    L22:
        return;
    L14:
        if (r5.a != com.yy.framework.core.e.q) goto L16;
        r7 = true;
        goto L17
    L5:
        if (r5.a != com.yy.framework.core.e.r) goto L7;
        r2 = true;
        goto L8
    }

    public final void q() {
        com.yy.framework.core.z.i().t(com.yy.framework.core.e.r, this);
        com.yy.framework.core.z.i().t(com.yy.framework.core.e.q, this);
        this.b = null;
        this.c = null;
    }

    public final void r(@NotNull final List<z> r9, @NotNull final List<z> r10, @NotNull final List<z> r11, @NotNull final List<z> r12, @NotNull final List<z> r13) {
        Intrinsics.checkNotNullParameter(r9, "myChannelList");
        Intrinsics.checkNotNullParameter(r10, "myRoomList");
        Intrinsics.checkNotNullParameter(r11, "adminChannelList");
        Intrinsics.checkNotNullParameter(r12, "manageRoomList");
        Intrinsics.checkNotNullParameter(r13, "joinedChannelList");
        m(r9);
        m(r11);
        m(r13);
        u.W(new com.yy.hiyo.channel.module.recommend.v2.specialtab.mychannel.c(this, r9, r10, r11, r12, r13));
    }
}
