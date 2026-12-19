package com.yy.game.gamemodule.teamgame.teammatch.module.panel;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import biz.PluginInfo;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.callback.a0;
import com.yy.appbase.service.callback.z;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.p1;
import com.yy.base.utils.r;
import com.yy.base.utils.x0;
import com.yy.game.gamemodule.teamgame.teammatch.module.TeamInviteServicesController;
import com.yy.hiyo.channel.base.bean.MyJoinChannelItem;
import com.yy.hiyo.channel.base.callback.l;
import com.yy.hiyo.game.base.bean.GameInfo;
import common.Header;
import ikxd.apigateway.ApiGateway;
import ikxd.apigateway.GetHFAFriendsReq;
import ikxd.apigateway.Uri;
import ikxd.apigateway.UserInfo;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import net.ihago.channel.srv.mgr.ChannelPlugin;

/* JADX INFO: loaded from: classes5.dex */
public class g {
    private com.yy.game.gamemodule.teamgame.teammatch.module.panel.view.g a;
    private Context b;
    private List<com.yy.game.gamemodule.teamgame.teammatch.module.panel.bean.b> c;
    private List<com.yy.game.gamemodule.teamgame.teammatch.module.panel.bean.c> d;
    private List<com.yy.game.gamemodule.teamgame.teammatch.module.panel.bean.a> e;
    private Set<Long> f;
    private com.yy.game.gamemodule.teamgame.teammatch.module.panel.view.f g;
    private com.yy.game.gamemodule.teamgame.teammatch.module.panel.b h;
    private String i;
    private Runnable j;
    private com.yy.game.gamemodule.teamgame.teammatch.module.panel.view.f k;

    class a implements com.yy.game.gamemodule.teamgame.teammatch.module.panel.view.f {
        final /* synthetic */ g a;

        /* JADX INFO: renamed from: com.yy.game.gamemodule.teamgame.teammatch.module.panel.g$a$a, reason: collision with other inner class name */
        class C0944a implements l {
            final /* synthetic */ com.yy.game.gamemodule.teamgame.teammatch.module.panel.bean.b a;
            final /* synthetic */ a b;

            C0944a(a r1, com.yy.game.gamemodule.teamgame.teammatch.module.panel.bean.b r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // com.yy.hiyo.channel.base.callback.l
            public void a(List<ChannelPlugin> r7) {
                this.a.a.e();
                int r1 = 0;
                if (r.f(g.h(this.b.a)) == false) goto L6;
                m.l("GameSharePresenter", "onChannelItemInviteClick onGetPluginInfoList but is empty", new Object[0]);
                ToastUtils.l(com.yy.base.g.b, R.string.tips_channel_invite_member_failed);
                return;
            L6:
                boolean r8 = false;
            L8:
                if (r1 >= g.h(this.b.a).size()) goto L28;
                com.yy.game.gamemodule.teamgame.teammatch.module.panel.bean.b r2 = (com.yy.game.gamemodule.teamgame.teammatch.module.panel.bean.b) g.h(this.b.a).get(r1);
                if (r2 == null) goto L26;
                com.yy.game.gamemodule.teamgame.teammatch.module.panel.bean.f r4 = r2.b;
                if (r4 == null) goto L26;
                if (r4.f == null) goto L26;
                if (p1.k(r4.cid, this.a.b.cid) == false) goto L26;
                if (r2.b.f.type.intValue() != 1) goto L24;
                this.a.a.f();
                g.c(this.b.a, this.a);
                if (g.f(this.b.a) == null) goto L23;
                g.f(this.b.a).a(this.a);
            L23:
                com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "game_share_invite_click").p("room_id", this.a.b.cid).p("game_id", this.b.a.t()));
                r8 = true;
                goto L26
            L24:
                g.g(this.b.a, this.a.b.f);
                return;
            L26:
                r1 = r1 + 1;
                goto L8
            L28:
                if (g.i(this.b.a) == null) goto L30;
                Collections.sort(g.h(this.b.a));
                g.i(this.b.a).C(g.h(this.b.a));
            L30:
                if (r8 == true) goto L40;
                ToastUtils.l(com.yy.base.g.b, R.string.tips_channel_invite_member_failed);
                return;
            }

            @Override // com.yy.hiyo.channel.base.callback.l
            public void onFailed(String r2) {
                ToastUtils.l(com.yy.base.g.b, R.string.tips_channel_invite_member_failed);
                this.a.a.e();
            }
        }

        a(g r1) {
            this.a = r1;
        }

        @Override // com.yy.game.gamemodule.teamgame.teammatch.module.panel.view.f
        public void a(com.yy.game.gamemodule.teamgame.teammatch.module.panel.bean.b r5) {
            Object[] r0 = new Object[3];
            com.yy.game.gamemodule.teamgame.teammatch.module.panel.bean.f r1 = r5.b;
            r0[0] = r1.cid;
            r0[1] = r1.name;
            PluginInfo r2 = r1.f;
            if (r2 != null) goto L5;
            Object r3 = "null";
        L6:
            r0[2] = r3;
            m.l("GameSharePresenter", "onChannelItemInviteClick channelId: %s, channelName: %s  plugin: %s", r0);
            if (r5.a() == true) goto L15;
            com.yy.game.gamemodule.teamgame.teammatch.module.panel.bean.f r6 = r5.b;
            if (r6 == null) goto L21;
            PluginInfo r7 = r6.f;
            if (r7 == null) goto L22;
            g.g(this.a, r7);
            return;
        L22:
            return;
        L21:
            return;
        L15:
            if (r5.a.b() == false) goto L17;
            return;
        L17:
            if (r5.a.c() == true) goto L24;
            r5.a.g();
            HashSet r4 = new HashSet(1);
            r4.add(r5.b.cid);
            g.j(this.a, r4, new C0944a(this, r5));
            return;
        L24:
            return;
        L5:
            r3 = r2.type;
            goto L6
        }

        @Override // com.yy.game.gamemodule.teamgame.teammatch.module.panel.view.f
        public void b(com.yy.game.gamemodule.teamgame.teammatch.module.panel.bean.c r4) {
            m.l("GameSharePresenter", "onFriendInviteClick uid: %s  name: %s  invited: %s", new Object[]{Long.valueOf(r4.b.i()), r4.b.c(), Boolean.valueOf(r4.a.b())});
            if (r4.a.b() == false) goto L5;
            return;
        L5:
            r4.a.f();
            g.c(this.a, r4);
            if (g.d(this.a) == true) goto L9;
            g.e(this.a, r4);
        L9:
            if (g.f(this.a) == null) goto L12;
            g.f(this.a).b(r4);
            return;
        }
    }

    class b extends com.yy.hiyo.proto.callback.d<ApiGateway> {
        final /* synthetic */ g d;

        b(g r1) {
            this.d = r1;
        }

        public static /* synthetic */ void m(b r0) {
            r0.o();
        }

        public static /* synthetic */ void n(b r0) {
            r0.p();
        }

        private /* synthetic */ void o() {
            this.d.J(Collections.emptyList());
        }

        private /* synthetic */ void p() {
            this.d.J(Collections.emptyList());
        }

        @Override // com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.b
        public /* bridge */ /* synthetic */ void e(@Nullable Object r1) {
            q((ApiGateway) r1);
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r2, String r3, int r4) {
            m.l("GameSharePresenter", "queryInviteFriendList retryWhenError", new Object[0]);
            u.W(new h(this));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r4) {
            m.l("GameSharePresenter", "queryInviteFriendList retryWhenTimeout", new Object[0]);
            u.W(new i(this));
            return false;
        }

        public void q(@Nullable ApiGateway r8) {
            if (r8 != null) goto L6;
            m.l("GameSharePresenter", "queryInviteFriendList error, proto is null", new Object[0]);
            return;
        L6:
            List<UserInfo> r9 = r8.get_hfa_friends_res.users;
            StringBuilder r2 = new StringBuilder();
            r2.append("[");
            g.l(this.d, new ArrayList(r.t(r9)));
            Iterator<UserInfo> r10 = r9.iterator();
        L8:
            if (r10.hasNext() == false) goto L13;
            UserInfo r3 = r10.next();
            if (r3 == null) goto L8;
            g.k(this.d).add(new com.yy.game.gamemodule.teamgame.teammatch.module.panel.bean.c(com.yy.appbase.kvo.a.A(r3)));
            r2.append("" + r3.uid + ", ");
            goto L8
        L13:
            r2.append("]");
            m.l("GameSharePresenter", "queryInviteFriendList success,size:%d, uids = %s", new Object[]{Integer.valueOf(g.k(this.d).size()), r2.toString()});
            g r11 = this.d;
            r11.J(g.k(r11));
        }
    }

    class c implements com.yy.hiyo.channel.base.l.f {
        final /* synthetic */ g a;

        c(g r1) {
            this.a = r1;
        }

        public static /* synthetic */ void c(c r0, ArrayList r1) {
            r0.d(r1);
        }

        private /* synthetic */ void d(ArrayList r2) {
            if (r.f(r2) == true) goto L6;
            g.m(this.a, r2);
            return;
        }

        @Override // com.yy.hiyo.channel.base.l.f
        public void a(int r3, Exception r4) {
            m.l("GameSharePresenter", "queryMyChannelList errorCode: %s , ex: %s", new Object[]{Integer.valueOf(r3), r4});
        }

        @Override // com.yy.hiyo.channel.base.l.f
        public void b(final ArrayList<MyJoinChannelItem> r4) {
            m.l("GameSharePresenter", "queryMyChannelList size: %s", new Object[]{Integer.valueOf(r.t(r4))});
            u.W(new j(this, r4));
        }
    }

    class d implements a0 {
        final /* synthetic */ g a;

        d(g r1) {
            this.a = r1;
        }

        public static /* synthetic */ void c(d r0) {
            r0.d();
        }

        private /* synthetic */ void d() {
            if (g.i(this.a) == null) goto L6;
            g.i(this.a).H();
            return;
        }

        @Override // com.yy.appbase.service.callback.a0
        public void a(int r1, String r2, String r3) {
            m.l("GameSharePresenter", "queryChannelAvatar onFail", new Object[0]);
        }

        @Override // com.yy.appbase.service.callback.a0
        public void b(int r11, List<UserInfoKS> r12) {
            m.l("GameSharePresenter", "queryChannelAvatar onSuccess size: %s", new Object[]{Integer.valueOf(r.t(r12))});
            if (r.f(r12) == false) goto L5;
            return;
        L5:
            int r13 = 0;
        L7:
            if (r13 >= g.h(this.a).size()) goto L19;
            com.yy.game.gamemodule.teamgame.teammatch.module.panel.bean.b r0 = (com.yy.game.gamemodule.teamgame.teammatch.module.panel.bean.b) g.h(this.a).get(r13);
            int r2 = 0;
        L10:
            if (r2 >= r12.size()) goto L18;
            UserInfoKS r3 = r12.get(r2);
            if (r3 == null) goto L17;
            long r4 = r3.uid;
            com.yy.game.gamemodule.teamgame.teammatch.module.panel.bean.f r6 = r0.b;
            if (r4 != r6.ownerUid) goto L17;
            r6.a = r3.avatar;
            r6.c = r3.sex;
        L17:
            r2 = r2 + 1;
        L18:
            r13 = r13 + 1;
            goto L7
        L19:
            u.W(new k(this));
        }

        @Override // com.yy.appbase.service.callback.a0
        public /* synthetic */ int id() {
            return z.a(this);
        }
    }

    class e implements l {
        final /* synthetic */ g a;

        e(g r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.callback.l
        public void a(List<ChannelPlugin> r2) {
            if (g.i(this.a) != null) goto L5;
            return;
        L5:
            if (r.f(r2) == true) goto L9;
            Collections.sort(g.h(this.a));
            g.i(this.a).C(g.h(this.a));
            return;
        }

        @Override // com.yy.hiyo.channel.base.callback.l
        public void onFailed(String r1) {
        }
    }

    class f implements l {
        final /* synthetic */ l a;
        final /* synthetic */ g b;

        f(g r1, l r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.channel.base.callback.l
        public void a(List<ChannelPlugin> r8) {
            if (r.f(r8) == true) goto L25;
            int r0 = 0;
        L6:
            if (r0 >= r8.size()) goto L26;
            ChannelPlugin r2 = r8.get(r0);
            if (r2 == null) goto L24;
            int r3 = 0;
        L12:
            if (r3 >= g.h(this.b).size()) goto L24;
            com.yy.game.gamemodule.teamgame.teammatch.module.panel.bean.b r4 = (com.yy.game.gamemodule.teamgame.teammatch.module.panel.bean.b) g.h(this.b).get(r3);
            if (r4 == null) goto L23;
            com.yy.game.gamemodule.teamgame.teammatch.module.panel.bean.f r5 = r4.b;
            if (r5 == null) goto L23;
            if (p1.k(r5.cid, r2.cid) == false) goto L23;
            PluginInfo r6 = r2.plugin_info;
            if (r6 == null) goto L23;
            r4.b.f = r6;
        L23:
            r3 = r3 + 1;
        L24:
            r0 = r0 + 1;
        L26:
            l r1 = this.a;
            if (r1 == null) goto L39;
            r1.a(r8);
            return;
        L39:
            return;
        L25:
            m.l("GameSharePresenter", "queryChannelCurPluginId size is 0", new Object[0]);
            goto L26
        }

        @Override // com.yy.hiyo.channel.base.callback.l
        public void onFailed(String r4) {
            m.l("GameSharePresenter", "queryChannelCurPluginId msg: %s", new Object[]{r4});
            l r0 = this.a;
            if (r0 == null) goto L6;
            r0.onFailed(r4);
            return;
        }
    }

    public g(com.yy.game.gamemodule.teamgame.teammatch.module.panel.view.g r2, Context r3, String r4) {
        this.j = new com.yy.game.gamemodule.teamgame.teammatch.module.panel.f(this);
        this.k = new a(this);
        this.a = r2;
        this.b = r3;
        this.i = r4;
    }

    private void A() {
        if (r.f(this.c) == false) goto L5;
        return;
    L5:
        ArrayList r0 = new ArrayList(this.c.size());
        int r1 = 0;
    L7:
        if (r1 >= this.c.size()) goto L9;
        r0.add(Long.valueOf(this.c.get(r1).b.ownerUid));
        r1 = r1 + 1;
        goto L7
    L9:
        ((com.yy.appbase.kvomodule.module.c) com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.c.class)).z(r0, new d(this));
    }

    private void B(HashSet<String> r3, l r4) {
        if (r.f(r3) == false) goto L5;
        return;
    L5:
        ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.d().U(com.yy.hiyo.channel.base.l.class)).ji(r3, new f(this, r4));
    }

    private void H(@NonNull PluginInfo r5) {
        GameInfo r6 = ((com.yy.hiyo.game.service.i) ServiceManagerProxy.d().U(com.yy.hiyo.game.service.i.class)).getGameInfoByGid(r5.pid);
        if (r6 == null) goto L6;
        ToastUtils.q(com.yy.base.g.b, p1.p(x0.k(R.string.tips_invite_channel_failed_by_plugin), new Object[]{r6.getGname()}), 0);
        return;
    }

    private void K(com.yy.game.gamemodule.teamgame.teammatch.module.panel.bean.a r5) {
        int r1 = -1;
        int r2 = 0;
        if ((r5 instanceof com.yy.game.gamemodule.teamgame.teammatch.module.panel.bean.c) == false) goto L16;
        int r0 = 0;
    L6:
        if (r0 >= this.d.size()) goto L11;
        if (this.d.get(r0) == r5) goto L9;
        r0 = r0 + 1;
        goto L6
    L9:
        r1 = r0;
    L11:
        com.yy.game.gamemodule.teamgame.teammatch.module.panel.view.g r6 = this.a;
        if (r6 == null) goto L30;
        if (r1 < 0) goto L31;
        r6.n(0, r1);
        return;
    L31:
        return;
    L30:
        return;
    L16:
        if (r2 >= this.c.size()) goto L21;
        if (this.c.get(r2) == r5) goto L19;
        r2 = r2 + 1;
        goto L16
    L19:
        r1 = r2;
    L21:
        com.yy.game.gamemodule.teamgame.teammatch.module.panel.view.g r7 = this.a;
        if (r7 == null) goto L33;
        if (r1 < 0) goto L34;
        r7.n(1, r1);
        return;
    L34:
        return;
    }

    public static /* synthetic */ void a(g r0, List r1) {
        r0.x(r1);
    }

    public static /* synthetic */ void b(g r0) {
        r0.w();
    }

    static /* synthetic */ void c(g r0, com.yy.game.gamemodule.teamgame.teammatch.module.panel.bean.a r1) {
        r0.K(r1);
    }

    static /* synthetic */ boolean d(g r0) {
        return r0.v();
    }

    static /* synthetic */ void e(g r0, com.yy.game.gamemodule.teamgame.teammatch.module.panel.bean.a r1) {
        r0.n(r1);
    }

    static /* synthetic */ com.yy.game.gamemodule.teamgame.teammatch.module.panel.view.f f(g r0) {
        return r0.g;
    }

    static /* synthetic */ void g(g r0, PluginInfo r1) {
        r0.H(r1);
    }

    static /* synthetic */ List h(g r0) {
        return r0.c;
    }

    static /* synthetic */ com.yy.game.gamemodule.teamgame.teammatch.module.panel.view.g i(g r0) {
        return r0.a;
    }

    static /* synthetic */ void j(g r0, HashSet r1, l r2) {
        r0.B(r1, r2);
    }

    static /* synthetic */ List k(g r0) {
        return r0.d;
    }

    static /* synthetic */ List l(g r0, List r1) {
        r0.d = r1;
        return r1;
    }

    static /* synthetic */ void m(g r0, List r1) {
        r0.p(r1);
    }

    private void n(com.yy.game.gamemodule.teamgame.teammatch.module.panel.bean.a r2) {
        if (this.e != null) goto L5;
        this.e = new ArrayList();
    L5:
        this.e.add(r2);
        o();
    }

    private void o() {
        u.Y(this.j);
        long r0 = System.currentTimeMillis();
        Iterator<com.yy.game.gamemodule.teamgame.teammatch.module.panel.bean.a> r2 = this.e.iterator();
        long r3 = Long.MAX_VALUE;
    L4:
        if (r2.hasNext() == false) goto L12;
        com.yy.game.gamemodule.teamgame.teammatch.module.panel.bean.a r5 = r2.next();
        if (r5.a.d(r0) == true) goto L7;
        long r6 = r0 - r5.a.a();
        if (r6 >= r3) goto L4;
        r3 = r6;
        goto L4
    L7:
        r2.remove();
        K(r5);
        goto L4
    L12:
        if (this.e.size() <= 0) goto L23;
        u.X(this.j, r3);
        return;
    }

    private void p(List<MyJoinChannelItem> r4) {
        this.c = new ArrayList(r4.size());
        int r0 = 0;
    L4:
        if (r0 >= r4.size()) goto L10;
        MyJoinChannelItem r1 = r4.get(r0);
        if (r1 == null) goto L9;
        com.yy.game.gamemodule.teamgame.teammatch.module.panel.bean.b r2 = new com.yy.game.gamemodule.teamgame.teammatch.module.panel.bean.b(new com.yy.game.gamemodule.teamgame.teammatch.module.panel.bean.f(r1));
        this.c.add(r2);
    L9:
        r0 = r0 + 1;
        goto L4
    L10:
        com.yy.game.gamemodule.teamgame.teammatch.module.panel.view.g r5 = this.a;
        if (r5 == null) goto L13;
        r5.C(this.c);
    L13:
        A();
        z();
    }

    private com.yy.game.gamemodule.teamgame.teammatch.module.panel.bean.e q() {
        com.yy.game.gamemodule.teamgame.teammatch.module.panel.bean.e r0 = new com.yy.game.gamemodule.teamgame.teammatch.module.panel.bean.e();
        com.yy.game.gamemodule.teamgame.teammatch.module.panel.view.c r1 = new com.yy.game.gamemodule.teamgame.teammatch.module.panel.view.c(this.b);
        r1.setItemClick(this.k);
        r0.a = r1;
        r0.b = x0.k(R.string.title_game_share_channel_tab);
        return r0;
    }

    private com.yy.game.gamemodule.teamgame.teammatch.module.panel.bean.e s() {
        com.yy.game.gamemodule.teamgame.teammatch.module.panel.bean.e r0 = new com.yy.game.gamemodule.teamgame.teammatch.module.panel.bean.e();
        com.yy.game.gamemodule.teamgame.teammatch.module.panel.view.e r1 = new com.yy.game.gamemodule.teamgame.teammatch.module.panel.view.e(this.b);
        r1.setItemClick(this.k);
        r0.a = r1;
        r0.b = x0.k(R.string.title_game_share_friend_tab);
        return r0;
    }

    private boolean v() {
        if (this.h == null) goto L5;
        return true;
    L5:
        return false;
    }

    private /* synthetic */ void w() {
        o();
    }

    private /* synthetic */ void x(List r1) {
        J(r1);
    }

    private void z() {
        if (r.f(this.c) == false) goto L5;
        return;
    L5:
        HashSet<String> r0 = new HashSet(this.c.size());
        int r1 = 0;
    L7:
        if (r1 >= this.c.size()) goto L15;
        com.yy.game.gamemodule.teamgame.teammatch.module.panel.bean.b r2 = this.c.get(r1);
        if (r2 == null) goto L14;
        com.yy.game.gamemodule.teamgame.teammatch.module.panel.bean.f r3 = r2.b;
        if (r3 == null) goto L14;
        r0.add(r3.cid);
    L14:
        r1 = r1 + 1;
        goto L7
    L15:
        B(r0, new e(this));
    }

    public void C() {
        if (v() == false) goto L5;
        return;
    L5:
        GetHFAFriendsReq r0 = new GetHFAFriendsReq.Builder().limit(40L).build();
        Header r1 = com.yy.hiyo.proto.r.o().l("ikxd_apigateway_d");
        ApiGateway r2 = new ApiGateway.Builder().header(r1).get_hfa_friends_req(r0).uri(Uri.kUriGetHFAFriendsReq).build();
        com.yy.hiyo.proto.r.o().G(r2, new b(this));
    }

    public void D() {
        ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.d().U(com.yy.hiyo.channel.base.l.class)).s7(new c(this), false);
    }

    public void E() {
        u.Z(this.j);
    }

    public void F() {
        if (r.t(this.e) > 0) goto L5;
        return;
    L5:
        if (v() == true) goto L9;
        o();
        return;
    }

    public void G(com.yy.game.gamemodule.teamgame.teammatch.module.panel.view.f r1) {
        this.g = r1;
    }

    public void I(com.yy.game.gamemodule.teamgame.teammatch.module.panel.bean.c r10) {
        if (r.f(this.d) == true) goto L24;
        if (r10 == null) goto L27;
        int r0 = -1;
        int r2 = 0;
    L8:
        if (r2 >= this.d.size()) goto L17;
        com.yy.game.gamemodule.teamgame.teammatch.module.panel.bean.c r3 = this.d.get(r2);
        if (r3.b.i() == r10.b.i()) goto L12;
        r2 = r2 + 1;
        goto L8
    L12:
        if (r10.a.b() == false) goto L14;
        r3.a.f();
    L15:
        r0 = r2;
        goto L17
    L14:
        r3.a.e();
    L17:
        com.yy.game.gamemodule.teamgame.teammatch.module.panel.view.g r11 = this.a;
        if (r11 == null) goto L25;
        if (r0 < 0) goto L26;
        r11.n(0, r0);
        return;
    L26:
        return;
    L25:
        return;
    L27:
        return;
    }

    public void J(List<com.yy.game.gamemodule.teamgame.teammatch.module.panel.bean.c> r2) {
        this.d = r2;
        com.yy.game.gamemodule.teamgame.teammatch.module.panel.view.g r0 = this.a;
        if (r0 == null) goto L6;
        r0.r(r2);
        return;
    }

    public void r(TeamInviteServicesController.InviteFriendContainer r4) {
        if (r4 == null) goto L5;
        m.l("GameSharePresenter", "need new GameShareDataAdapter", new Object[0]);
        com.yy.game.gamemodule.teamgame.teammatch.module.panel.b r0 = new com.yy.game.gamemodule.teamgame.teammatch.module.panel.b(r4);
        this.h = r0;
        r0.c(this);
        this.h.a();
        return;
    }

    public String t() {
        return this.i;
    }

    public List<com.yy.game.gamemodule.teamgame.teammatch.module.panel.bean.e> u() {
        ArrayList r0 = new ArrayList(2);
        r0.add(s());
        r0.add(q());
        return r0;
    }

    public void y(Set<Long> r7) {
        this.f = r7;
        int r1 = 0;
        m.l("GameSharePresenter", "onSeatChanged : %s  size: %s", new Object[]{r7, Integer.valueOf(r.t(this.d))});
        if (r.f(this.f) == false) goto L5;
        return;
    L5:
        if (r.f(this.d) == true) goto L27;
        final ArrayList r8 = new ArrayList(this.d.size());
    L9:
        if (r1 >= this.d.size()) goto L19;
        com.yy.game.gamemodule.teamgame.teammatch.module.panel.bean.c r0 = this.d.get(r1);
        if (r0 == null) goto L18;
        com.yy.appbase.kvo.a r2 = r0.b;
        if (r2 == null) goto L18;
        if (this.f.contains(Long.valueOf(r2.i())) == true) goto L18;
        r0.a.e();
        r8.add(r0);
    L18:
        r1 = r1 + 1;
        goto L9
    L19:
        u.W(new com.yy.game.gamemodule.teamgame.teammatch.module.panel.e(this, r8));
        return;
    }
}
