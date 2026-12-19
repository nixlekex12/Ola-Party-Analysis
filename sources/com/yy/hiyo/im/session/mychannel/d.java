package com.yy.hiyo.im.session.mychannel;

import android.view.View;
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
import com.yy.hiyo.channel.base.bean.ChannelUser;
import com.yy.hiyo.channel.base.bean.MyJoinChannelItem;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.bean.s0;
import com.yy.hiyo.channel.base.l;
import com.yy.hiyo.channel.base.m;
import com.yy.hiyo.channel.base.z;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class d implements t {

    @NotNull
    private final String a;

    @Nullable
    private MyChannelListPage b;

    @Nullable
    private l.c c;

    @NotNull
    private h d;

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
            this.a.k(false);
        }

        @Override // com.yy.hiyo.channel.base.l.c
        public /* synthetic */ void zC(HashMap r1) {
            m.e(this, r1);
        }
    }

    public static final class b implements a0 {
        final /* synthetic */ ArrayList<MyJoinChannelItem> a;
        final /* synthetic */ d b;

        b(ArrayList<MyJoinChannelItem> r1, d r2) {
            this.a = r1;
            this.b = r2;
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
            ArrayList<MyJoinChannelItem> r0 = this.a;
            Intrinsics.e(r0);
            Iterator<MyJoinChannelItem> r1 = r0.iterator();
        L4:
            if (r1.hasNext() == false) goto L19;
            MyJoinChannelItem r2 = r1.next();
            if (r2 == null) goto L4;
            z r3 = new z(false, r2);
            if (r.f(r11) == true) goto L18;
            Intrinsics.e(r11);
            Iterator<UserInfoKS> r4 = r11.iterator();
        L12:
            if (r4.hasNext() == false) goto L18;
            UserInfoKS r5 = r4.next();
            if (r5 == null) goto L12;
            if (r3.ownerUid != r5.uid) goto L12;
            r3.a = r5.avatar;
            r3.c = r5.sex;
        L18:
            r12.add(r3);
            goto L4
        L19:
            d.h(this.b, r12);
        }

        @Override // com.yy.appbase.service.callback.a0
        public int id() {
            return 0;
        }
    }

    public static final class c implements h {
        final /* synthetic */ d a;

        c(d r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.im.session.mychannel.h
        public void a(@NotNull MyJoinChannelItem r6) {
            Intrinsics.checkNotNullParameter(r6, "channelInfo");
            com.yy.base.logger.m.l(d.g(this.a), "onChannelItemClick: %s %s", new Object[]{r6.cid, r6.name});
            EnterParam r0 = EnterParam.of(r6.cid).Z(69).a0(new EntryInfo(FirstEntType.IM, "3", "2")).V();
            ChannelPluginData r1 = r6.mPluginData;
            Integer r2 = null;
            if (r1 == null) goto L9;
            if (r1 == null) goto L7;
            int r7 = r1.mode;
        L6:
            r2 = Integer.valueOf(r7);
        L7:
            r0.setExtra("pluginType", r2);
        L17:
            c0 r8 = ServiceManagerProxy.d();
            if (r8 == null) goto L23;
            com.yy.hiyo.channel.base.t r9 = (com.yy.hiyo.channel.base.t) r8.U(com.yy.hiyo.channel.base.t.class);
            if (r9 == null) goto L24;
            r9.zd(r0);
            return;
        L24:
            return;
        L23:
            return;
        L9:
            if ((r6 instanceof z) == false) goto L17;
            z r10 = (z) r6;
            if (r10.e() == null) goto L17;
            if (r10.e().mPluginData == null) goto L17;
            ChannelPluginData r11 = r10.e().mPluginData;
            if (r11 == null) goto L7;
            r7 = r11.mode;
            goto L6
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.im.session.mychannel.d$d, reason: collision with other inner class name */
    @SourceDebugExtension
    public static final class C1959d implements l.f {
        final /* synthetic */ d a;

        /* JADX INFO: renamed from: com.yy.hiyo.im.session.mychannel.d$d$a */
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
                d.e(this.a, this.b);
            }
        }

        C1959d(d r1) {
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
        public void b(@Nullable ArrayList<MyJoinChannelItem> r9) {
            boolean r1 = true;
            com.yy.base.logger.m.l(d.g(this.a), "refreshChannelList success size: %s", new Object[]{Integer.valueOf(r.t(r9))});
            if (r9 != null) goto L5;
        L8:
            if (r1 == false) goto L11;
            this.a.n(new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList());
            return;
        L11:
            if (u.O() == false) goto L13;
            u.T(new a(this.a, r9), 0, com.yy.weight.extensions.a.C2724a.b.a());
            return;
        L13:
            d.e(this.a, r9);
            return;
        L5:
            if (r9.isEmpty() == true) goto L8;
            r1 = false;
            goto L8
        }
    }

    public d(@NotNull MyChannelListPage r2) {
        Intrinsics.checkNotNullParameter(r2, "page");
        this.a = "ImModule_ChannelListPresent";
        c r0 = new c(this);
        this.d = r0;
        this.b = r2;
        if (r2 == null) goto L5;
        r2.setChannelItemClickListener(r0);
    L5:
        MyChannelListPage r3 = this.b;
        if (r3 == null) goto L8;
        r3.setOnStatusClickListener(new com.yy.hiyo.im.session.mychannel.a(this));
    L8:
        this.c = new a(this);
        c0 r4 = ServiceManagerProxy.d();
        if (r4 == null) goto L13;
        l r5 = (l) r4.U(l.class);
        if (r5 == null) goto L13;
        r5.dH(this.c);
    L13:
        com.yy.framework.core.z.i().p(com.yy.framework.core.e.r, this);
        com.yy.framework.core.z.i().p(com.yy.framework.core.e.q, this);
        com.yy.framework.core.z.i().p(com.yy.appbase.notify.a.x0, this);
    }

    public static /* synthetic */ void a(d r0, View r1) {
        d(r0, r1);
    }

    public static /* synthetic */ Boolean b(MyJoinChannelItem r0) {
        return m(r0);
    }

    public static /* synthetic */ void c(d r0, List r1, List r2, List r3, List r4, List r5) {
        o(r0, r1, r2, r3, r4, r5);
    }

    private static final void d(d r3, View r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        com.yy.base.logger.m.l(r3.a, "click retry", new Object[0]);
        l(r3, false, 1, null);
    }

    public static final /* synthetic */ void e(d r0, ArrayList r1) {
        r0.i(r1);
    }

    public static final /* synthetic */ MyChannelListPage f(d r0) {
        return r0.b;
    }

    public static final /* synthetic */ String g(d r0) {
        return r0.a;
    }

    public static final /* synthetic */ void h(d r0, List r1) {
        r0.p(r1);
    }

    private final void i(ArrayList<MyJoinChannelItem> r6) {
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
        ((com.yy.appbase.kvomodule.module.c) com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.c.class)).z(r0, new b(r6, this));
    }

    private final void j(List<z> r7) {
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

    public static /* synthetic */ void l(d r0, boolean r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L5;
        r1 = true;
    L5:
        r0.k(r1);
    }

    private static final Boolean m(MyJoinChannelItem r2) {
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

    private static final void o(d r7, List r8, List r9, List r10, List r11, List r12) {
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
        r1.hc(r8, r9, r10, r11, r12);
        return;
    }

    private final void p(List<z> r11) {
        ArrayList r1 = new ArrayList();
        ArrayList r2 = new ArrayList();
        ArrayList r3 = new ArrayList();
        ArrayList r4 = new ArrayList();
        ArrayList r5 = new ArrayList();
        Iterator<z> r12 = r11.iterator();
    L4:
        if (r12.hasNext() == false) goto L33;
        z r0 = r12.next();
        ChannelUser r6 = r0.myRoleData;
        if (r6 == null) goto L31;
        int r7 = r6.roleType;
        String r9 = null;
        if (r7 == 15) goto L10;
        if (r7 != 10) goto L31;
        if (r0.e().mPluginData == null) goto L30;
        ChannelPluginData r8 = r0.e().mPluginData;
        if (r8 == null) goto L27;
        r9 = r8.getPluginId();
    L27:
        if (Intrinsics.c(r9, "base") == true) goto L30;
        r4.add(r0);
    L30:
        r3.add(r0);
        goto L4
    L10:
        if (r0.e().mPluginData == null) goto L18;
        ChannelPluginData r10 = r0.e().mPluginData;
        if (r10 == null) goto L15;
        r9 = r10.getPluginId();
    L15:
        if (Intrinsics.c(r9, "base") == true) goto L18;
        r2.add(r0);
    L18:
        r1.add(r0);
    L31:
        r5.add(r0);
        goto L4
    L33:
        if (r.f(r1) == true) goto L36;
        kotlin.collections.r.y(r1);
        r1.get(r1.size() - 1).p(true);
    L36:
        if (r.f(r2) == true) goto L39;
        kotlin.collections.r.y(r2);
        r2.get(r2.size() - 1).p(true);
    L39:
        if (r.f(r3) == true) goto L42;
        kotlin.collections.r.y(r3);
        r3.get(r3.size() - 1).p(true);
    L42:
        if (r.f(r4) == true) goto L45;
        kotlin.collections.r.y(r4);
        r4.get(r4.size() - 1).p(true);
    L45:
        if (r.f(r5) == true) goto L47;
        kotlin.collections.r.y(r5);
        r5.get(r5.size() - 1).p(true);
    L47:
        n(r1, r2, r3, r4, r5);
    }

    public final void k(boolean r4) {
        if (r4 == false) goto L6;
        MyChannelListPage r0 = this.b;
        if (r0 == null) goto L6;
        r0.showLoading();
    L6:
        c0 r1 = ServiceManagerProxy.d();
        if (r1 == null) goto L12;
        l r2 = (l) r1.U(l.class);
        if (r2 == null) goto L13;
        r2.zu(new C1959d(this), r4, new com.yy.hiyo.im.session.mychannel.b());
        return;
    L13:
        return;
    }

    public final void n(@NotNull final List<z> r9, @NotNull final List<z> r10, @NotNull final List<z> r11, @NotNull final List<z> r12, @NotNull final List<z> r13) {
        Intrinsics.checkNotNullParameter(r9, "myChannelList");
        Intrinsics.checkNotNullParameter(r10, "myRoomList");
        Intrinsics.checkNotNullParameter(r11, "adminChannelList");
        Intrinsics.checkNotNullParameter(r12, "manageRoomList");
        Intrinsics.checkNotNullParameter(r13, "joinedChannelList");
        j(r9);
        j(r11);
        j(r13);
        u.W(new com.yy.hiyo.im.session.mychannel.c(this, r9, r10, r11, r12, r13));
    }

    @Override // com.yy.framework.core.t
    public void notify(@Nullable y r5) {
        boolean r0 = true;
        if (r5 != null) goto L5;
    L7:
        boolean r2 = false;
    L8:
        if (r2 == false) goto L12;
        MyChannelListPage r6 = this.b;
        if (r6 == null) goto L27;
        r6.showNoData();
        return;
    L27:
        return;
    L12:
        if (r5 != null) goto L14;
    L16:
        boolean r3 = false;
    L17:
        if (r3 == false) goto L19;
        l(this, false, 1, null);
        return;
    L19:
        if (r5 != null) goto L21;
    L23:
        r0 = false;
    L24:
        if (r0 == false) goto L30;
        k(false);
        return;
    L30:
        return;
    L21:
        if (r5.a != com.yy.appbase.notify.a.x0) goto L23;
    L14:
        if (r5.a != com.yy.framework.core.e.q) goto L16;
        r3 = true;
        goto L17
    L5:
        if (r5.a != com.yy.framework.core.e.r) goto L7;
        r2 = true;
        goto L8
    }
}
