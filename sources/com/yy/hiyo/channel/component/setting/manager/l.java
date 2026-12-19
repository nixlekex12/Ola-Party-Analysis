package com.yy.hiyo.channel.component.setting.manager;

import android.content.Context;
import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.callback.a0;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.r;
import com.yy.framework.core.t;
import com.yy.framework.core.y;
import com.yy.hiyo.bbs.base.bean.TagBean;
import com.yy.hiyo.channel.base.bean.ChannelUser;
import com.yy.hiyo.channel.base.bean.MyJoinChannelItem;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.bean.s0;
import com.yy.hiyo.channel.base.z;
import com.yy.hiyo.channel.component.setting.page.o1;
import com.yy.hiyo.channel.component.setting.window.MyChannelListWindow;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class l implements t {

    @NotNull
    private final String a;

    @Nullable
    private o1 b;

    @Nullable
    private MyChannelListWindow.a c;

    @NotNull
    private ArrayList<String> d;

    @Nullable
    private TagBean f;

    @NotNull
    private com.yy.hiyo.channel.base.l.c g;

    @NotNull
    private com.yy.hiyo.channel.component.setting.callback.j h;

    public static final class a implements a0 {
        final /* synthetic */ ArrayList<MyJoinChannelItem> a;
        final /* synthetic */ l b;

        a(ArrayList<MyJoinChannelItem> r1, l r2) {
            this.a = r1;
            this.b = r2;
        }

        public static /* synthetic */ void c(l r0) {
            d(r0);
        }

        private static final void d(l r1) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            o1 r2 = l.f(r1);
            if (r2 == null) goto L6;
            r2.showNetworkError();
            return;
        }

        @Override // com.yy.appbase.service.callback.a0
        public void a(int r2, @Nullable String r3, @Nullable String r4) {
            com.yy.base.logger.m.l(l.g(this.b), "convertChannelInfo getUserInfos onFailed: %s", new Object[]{r3});
            final l r5 = this.b;
            u.W(new k(r5));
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
            l.h(this.b, r12);
        }

        @Override // com.yy.appbase.service.callback.a0
        public int id() {
            return 0;
        }
    }

    public static final class b implements com.yy.hiyo.channel.base.l.c {
        final /* synthetic */ l a;

        b(l r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.l.c
        public /* synthetic */ void Ej() {
            com.yy.hiyo.channel.base.m.b(this);
        }

        @Override // com.yy.hiyo.channel.base.l.c
        public /* synthetic */ void WH(String r1, s0 r2) {
            com.yy.hiyo.channel.base.m.d(this, r1, r2);
        }

        @Override // com.yy.hiyo.channel.base.l.c
        public /* synthetic */ void j8(String r1, int r2) {
            com.yy.hiyo.channel.base.m.a(this, r1, r2);
        }

        @Override // com.yy.hiyo.channel.base.l.c
        public void x6() {
            com.yy.base.logger.m.l(l.g(this.a), "onMyJoinedChannelsListChange", new Object[0]);
            this.a.k();
        }

        @Override // com.yy.hiyo.channel.base.l.c
        public /* synthetic */ void zC(HashMap r1) {
            com.yy.hiyo.channel.base.m.e(this, r1);
        }
    }

    public static final class c implements com.yy.hiyo.channel.component.setting.callback.j {
        final /* synthetic */ l a;

        c(l r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.component.setting.callback.j
        public void a(@NotNull z r3, boolean r4, @Nullable TagBean r5) {
            Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
            if (r3.g() == false) goto L5;
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "synchro_pg_synchro_click"));
            if (r4 == false) goto L18;
            if (l.e(this.a).contains(r3.cid) == true) goto L22;
            l.e(this.a).add(r3.cid);
            return;
        L22:
            return;
        L18:
            if (l.e(this.a).contains(r3.cid) == false) goto L24;
            l.e(this.a).remove(r3.cid);
            return;
        L24:
            return;
        L5:
            if (r3.e().permissionRole != 3) goto L9;
            Context r6 = com.yy.base.g.b;
            int r7 = R.string.tips_channel_permission_owner;
        L7:
            ToastUtils.l(r6, r7);
            return;
        L9:
            if (r3.e().permissionRole != 2) goto L21;
            r6 = com.yy.base.g.b;
            r7 = R.string.tips_channel_permission_master;
            goto L7
        }
    }

    public static final class d implements com.yy.hiyo.channel.base.l.f {
        final /* synthetic */ l a;

        d(l r1) {
            this.a = r1;
        }

        public static /* synthetic */ void c(l r0) {
            e(r0);
        }

        public static /* synthetic */ void d(l r0, ArrayList r1) {
            f(r0, r1);
        }

        private static final void e(l r1) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            o1 r2 = l.f(r1);
            if (r2 == null) goto L6;
            r2.showNetworkError();
            return;
        }

        private static final void f(l r1, ArrayList r2) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            o1 r0 = l.f(r1);
            if (r0 == null) goto L5;
            r0.hideAllStatus();
        L5:
            l.d(r1, r2);
        }

        @Override // com.yy.hiyo.channel.base.l.f
        public void a(int r3, @Nullable Exception r4) {
            com.yy.base.logger.m.l(l.g(this.a), "refreshChannelList onError: %s", new Object[]{Integer.valueOf(r3)});
            final l r5 = this.a;
            u.W(new m(r5));
        }

        @Override // com.yy.hiyo.channel.base.l.f
        public void b(@Nullable final ArrayList<MyJoinChannelItem> r5) {
            com.yy.base.logger.m.l(l.g(this.a), "refreshChannelList success size: %s", new Object[]{Integer.valueOf(r.t(r5))});
            final l r0 = this.a;
            u.W(new n(r0, r5));
        }
    }

    public l(@NotNull o1 r2, @NotNull ArrayList<String> r3, @Nullable final TagBean r4) {
        Intrinsics.checkNotNullParameter(r2, "page");
        Intrinsics.checkNotNullParameter(r3, "channelIdList");
        this.a = "ChannelSettingListPresenter";
        this.d = new ArrayList();
        this.g = new b(this);
        c r0 = new c(this);
        this.h = r0;
        this.f = r4;
        this.d = r3;
        this.b = r2;
        if (r2 == null) goto L5;
        r2.setChannelItemClickListener(r0);
    L5:
        o1 r5 = this.b;
        if (r5 == null) goto L8;
        r5.setOnStatusClickListener(new i(r4, this));
    L8:
        com.yy.framework.core.z.i().p(com.yy.framework.core.e.r, this);
        com.yy.framework.core.z.i().p(com.yy.framework.core.e.q, this);
    }

    public static /* synthetic */ void a(TagBean r0, l r1, View r2) {
        c(r0, r1, r2);
    }

    public static /* synthetic */ void b(l r0, List r1, List r2, List r3, List r4, List r5) {
        n(r0, r1, r2, r3, r4, r5);
    }

    private static final void c(TagBean r1, l r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.base.logger.m.l(r1, "click retry", new Object[0]);
        r2.k();
    }

    public static final /* synthetic */ void d(l r0, ArrayList r1) {
        r0.i(r1);
    }

    public static final /* synthetic */ ArrayList e(l r0) {
        return r0.d;
    }

    public static final /* synthetic */ o1 f(l r0) {
        return r0.b;
    }

    public static final /* synthetic */ String g(l r0) {
        return r0.a;
    }

    public static final /* synthetic */ void h(l r0, List r1) {
        r0.m(r1);
    }

    private final void i(ArrayList<MyJoinChannelItem> r6) {
        if (r.f(r6) == false) goto L8;
        o1 r7 = this.b;
        if (r7 == null) goto L21;
        r7.uc();
        return;
    L21:
        return;
    L8:
        ArrayList r0 = new ArrayList();
        Intrinsics.e(r6);
        Iterator<MyJoinChannelItem> r1 = r6.iterator();
    L10:
        if (r1.hasNext() == false) goto L14;
        MyJoinChannelItem r2 = r1.next();
        if (r0.contains(Long.valueOf(r2.ownerUid)) == true) goto L10;
        r0.add(Long.valueOf(r2.ownerUid));
        goto L10
    L14:
        ((com.yy.appbase.kvomodule.module.c) com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.c.class)).z(r0, new a(r6, this));
    }

    private final void m(List<z> r13) {
        final ArrayList r2 = new ArrayList();
        final ArrayList r3 = new ArrayList();
        final ArrayList r4 = new ArrayList();
        final ArrayList r5 = new ArrayList();
        final ArrayList r6 = new ArrayList();
        Iterator<z> r14 = r13.iterator();
    L4:
        if (r14.hasNext() == false) goto L39;
        z r0 = r14.next();
        ChannelUser r7 = r0.myRoleData;
        if (r7 == null) goto L37;
        int r8 = r7.roleType;
        String r10 = null;
        if (r8 == 15) goto L10;
        if (r8 == 10) goto L22;
        if (r0.e().permissionRole == 1) goto L37;
        r0.q(false);
        goto L37
    L22:
        if (r0.e().permissionRole != 3) goto L25;
        r0.q(false);
    L25:
        if (r0.e().mPluginData == null) goto L33;
        ChannelPluginData r1 = r0.e().mPluginData;
        if (r1 == null) goto L30;
        r10 = r1.getPluginId();
    L30:
        if (Intrinsics.c(r10, "base") == true) goto L33;
        r5.add(r0);
    L33:
        r4.add(r0);
        goto L4
    L10:
        if (r0.e().mPluginData == null) goto L18;
        ChannelPluginData r9 = r0.e().mPluginData;
        if (r9 == null) goto L15;
        r10 = r9.getPluginId();
    L15:
        if (Intrinsics.c(r10, "base") == true) goto L18;
        r3.add(r0);
    L18:
        r2.add(r0);
    L37:
        r6.add(r0);
        goto L4
    L39:
        if (r.f(r2) == true) goto L42;
        kotlin.collections.r.y(r2);
        ((z) r2.get(r2.size() - 1)).p(true);
    L42:
        if (r.f(r3) == true) goto L45;
        kotlin.collections.r.y(r3);
        ((z) r3.get(r3.size() - 1)).p(true);
    L45:
        if (r.f(r4) == true) goto L48;
        kotlin.collections.r.y(r4);
        ((z) r4.get(r4.size() - 1)).p(true);
    L48:
        if (r.f(r5) == true) goto L51;
        kotlin.collections.r.y(r5);
        ((z) r5.get(r5.size() - 1)).p(true);
    L51:
        if (r.f(r6) == true) goto L53;
        kotlin.collections.r.y(r6);
        ((z) r6.get(r6.size() - 1)).p(true);
    L53:
        u.W(new j(this, r2, r3, r4, r5, r6));
    }

    private static final void n(l r7, List r8, List r9, List r10, List r11, List r12) {
        Intrinsics.checkNotNullParameter(r7, "this$0");
        Intrinsics.checkNotNullParameter(r8, "$myChannelList");
        Intrinsics.checkNotNullParameter(r9, "$myRoomList");
        Intrinsics.checkNotNullParameter(r10, "$managerChannelList");
        Intrinsics.checkNotNullParameter(r11, "$managerRoomList");
        Intrinsics.checkNotNullParameter(r12, "$joinChannelList");
        o1 r0 = r7.b;
        if (r0 == null) goto L5;
        r0.hideAllStatus();
    L5:
        o1 r1 = r7.b;
        if (r1 == null) goto L9;
        r1.qc(r8, r9, r10, r11, r12);
        return;
    }

    @NotNull
    public final ArrayList<String> j() {
        return this.d;
    }

    public final void k() {
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L8;
        com.yy.hiyo.channel.base.l r1 = (com.yy.hiyo.channel.base.l) r0.U(com.yy.hiyo.channel.base.l.class);
        if (r1 == null) goto L9;
        r1.s7(new d(this), true);
        return;
    L9:
        return;
    }

    public final void l(@Nullable MyChannelListWindow.a r1) {
        this.c = r1;
    }

    @Override // com.yy.framework.core.t
    public void notify(@Nullable y r5) {
        boolean r0 = true;
        if (r5 != null) goto L5;
    L7:
        boolean r2 = false;
    L8:
        if (r2 == false) goto L12;
        o1 r6 = this.b;
        if (r6 == null) goto L20;
        r6.uc();
        return;
    L20:
        return;
    L12:
        if (r5 != null) goto L14;
    L16:
        r0 = false;
    L17:
        if (r0 == false) goto L22;
        k();
        return;
    L22:
        return;
    L14:
        if (r5.a != com.yy.framework.core.e.q) goto L16;
    L5:
        if (r5.a != com.yy.framework.core.e.r) goto L7;
        r2 = true;
        goto L8
    }
}
