package com.yy.hiyo.tools.revenue.redpacket;

import android.util.Pair;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.appbase.data.ImMessageDBBean;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.callback.a0;
import com.yy.base.env.l;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.x0;
import com.yy.hiyo.im.base.m;
import com.yy.hiyo.im.n;
import com.yy.hiyo.im.r;
import com.yy.hiyo.mvp.base.h;
import com.yy.hiyo.share.base.dataprovider.ShareDataProvider;
import com.yy.yylite.commonbase.hiido.i;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class d extends com.yy.hiyo.channel.component.invite.friend.behavior.a {
    private com.yy.hiyo.wallet.base.revenue.redpacket.room.bean.a d;
    private com.yy.hiyo.channel.base.bean.invite.c e;
    private f f;

    class a implements a0 {
        final /* synthetic */ com.yy.appbase.invite.a a;
        final /* synthetic */ com.yy.hiyo.channel.component.invite.callback.b b;
        final /* synthetic */ d c;

        a(d r1, com.yy.appbase.invite.a r2, com.yy.hiyo.channel.component.invite.callback.b r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        public static /* synthetic */ void c(a r0, com.yy.appbase.invite.a r1, List r2, String r3) {
            r0.f(r1, r2, r3);
        }

        public static /* synthetic */ void d(a r0, com.yy.appbase.invite.a r1, List r2, String r3) {
            r0.e(r1, r2, r3);
        }

        private /* synthetic */ void e(com.yy.appbase.invite.a r17, List r18, String r19) {
            n r2 = n.a;
            long r3 = r17.a.i();
            String r5 = r17.a.b();
            String r6 = r17.a.c();
            String r7 = this.c.k().c;
            String r8 = this.c.k().d;
            String r9 = ((UserInfoKS) r18.get(0)).avatar;
            if (d.o(this.c) != null) goto L5;
            String r11 = "";
        L7:
            if (d.o(this.c) != null) goto L9;
            String r12 = "";
        L10:
            d r1 = this.c;
            String r10 = r11;
            String r13 = r12;
            Pair<m, ImMessageDBBean> r4 = r2.c(r3, r5, r6, r7, r8, r9, r19, r10, r13, r1.j(r1.k().c), this.c.k().a, this.c.k().b);
            if (ServiceManagerProxy.d() == null) goto L14;
            ((r) ServiceManagerProxy.d().U(r.class)).wx().c((m) r4.first, (ImMessageDBBean) r4.second, null);
            return;
        L14:
            return;
        L9:
            r12 = d.o(this.c).a();
            goto L10
        L5:
            r11 = d.o(this.c).b();
            goto L7
        }

        private /* synthetic */ void f(final com.yy.appbase.invite.a r2, final List r3, final String r4) {
            u.q(new c(this, r2, r3, r4));
            d.n(this.c.k().c, 0);
        }

        @Override // com.yy.appbase.service.callback.a0
        public void a(int r2, String r3, String r4) {
            com.yy.base.logger.m.d("FTVoiceRoomRedPacketInviteBehavior", "onInviteFriend, uid=%d, getUserInfo error, %s", new Object[]{Integer.valueOf(r2), r3});
            com.yy.hiyo.channel.component.invite.callback.b r5 = this.b;
            if (r5 == null) goto L6;
            r5.a(3);
            return;
        }

        @Override // com.yy.appbase.service.callback.a0
        public void b(int r3, final List<UserInfoKS> r4) {
            com.yy.hiyo.channel.base.bean.invite.e r5 = this.c.k().j;
            final com.yy.appbase.invite.a r0 = this.a;
            r5.a(new b(this, r0, r4));
            com.yy.hiyo.channel.component.invite.callback.b r6 = this.b;
            if (r6 == null) goto L6;
            r6.onSuccess();
            return;
        }

        @Override // com.yy.appbase.service.callback.a0
        public int id() {
            return 0;
        }
    }

    public d(h r1, @NonNull com.yy.hiyo.wallet.base.revenue.redpacket.room.bean.a r2) {
        super(r1);
        this.d = r2;
    }

    public static /* synthetic */ String m() {
        return q();
    }

    static /* synthetic */ void n(String r0, int r1) {
        r(r0, r1);
    }

    static /* synthetic */ com.yy.hiyo.wallet.base.revenue.redpacket.room.bean.a o(d r0) {
        return r0.d;
    }

    private static com.yy.yylite.commonbase.hiido.a p(String r1) {
        return com.yy.yylite.commonbase.hiido.a.o().d(r1);
    }

    private static /* synthetic */ String q() {
        return "voice_room_packet_invite";
    }

    private static void r(String r3, int r4) {
        com.yy.yylite.commonbase.hiido.a r0 = p("20032603");
        if (l.v0() == false) goto L5;
        String r1 = "1";
    L6:
        i.O(r0.p("mode_key", r1).p("room_id", r3).p("app_type", " " + s(r4)).p("function_id", "share_app_click"));
        return;
    L5:
        r1 = "2";
        goto L6
    }

    private static int s(int r4) {
        if (r4 == 1) goto L13;
        if (r4 == 2) goto L12;
        if (r4 == 3) goto L11;
        if (r4 != 5) goto L8;
        return 3;
    L8:
        if (r4 == 9) goto L15;
        return 6;
    L15:
        return 5;
    L11:
        return 4;
    L12:
        return 2;
    L13:
        return 1;
    }

    @Override // com.yy.hiyo.channel.component.invite.friend.behavior.a, com.yy.hiyo.channel.component.invite.friend.behavior.g
    public void a(int r2) {
        super.a(r2);
        r(k().c, r2);
    }

    @Override // com.yy.hiyo.channel.component.invite.friend.behavior.g
    public String b() {
        return x0.k(R.string.short_title_share_red_packet_panel);
    }

    @Override // com.yy.hiyo.channel.component.invite.friend.behavior.g
    public com.yy.hiyo.channel.base.bean.invite.c c() {
        if (this.e != null) goto L6;
        com.yy.hiyo.channel.base.bean.invite.c r0 = new com.yy.hiyo.channel.base.bean.invite.c();
        this.e = r0;
        r0.f(k());
        List<com.yy.hiyo.share.base.a> r1 = ((com.yy.hiyo.share.base.c) ServiceManagerProxy.d().U(com.yy.hiyo.share.base.c.class)).r0(new com.yy.hiyo.tools.revenue.redpacket.a());
        this.e.e(r1);
    L6:
        return this.e;
    }

    @Override // com.yy.hiyo.channel.component.invite.friend.behavior.g
    public void d(com.yy.appbase.invite.a r5, com.yy.hiyo.channel.component.invite.callback.b r6) {
        com.yy.base.featurelog.d.b("FTVoiceRoomRedPacketInviteBehavior", "onInviteFriend uid=%d", new Object[]{Long.valueOf(r5.a.i())});
        if (k().i != null) goto L5;
    L9:
        ((com.yy.appbase.kvomodule.module.c) com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.c.class)).p(this.e.c().h, new a(this, r5, r6));
        return;
    L5:
        if (k().i.b() == true) goto L9;
        if (r6 == null) goto L11;
        r6.a(2);
        return;
    }

    @Override // com.yy.hiyo.channel.component.invite.friend.behavior.g
    public ShareDataProvider f() {
        if (this.f != null) goto L6;
        f r0 = new f();
        this.f = r0;
        r0.S(c());
        this.f.R(this.d.c());
    L6:
        return this.f;
    }
}
