package com.yy.hiyo.channel.component.invite.friend.behavior;

import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.appbase.data.ImMessageDBBean;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.callback.a0;
import com.yy.appbase.service.callback.t;
import com.yy.appbase.service.callback.z;
import com.yy.appbase.service.g0;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.r;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.cbase.channelhiido.RoomTrack;
import com.yy.hiyo.channel.component.invite.InvitePresenter;
import com.yy.hiyo.channel.component.invite.friend.share.ChannelShareDataProvider;
import com.yy.hiyo.im.n;
import com.yy.hiyo.mvp.base.h;
import com.yy.hiyo.share.base.dataprovider.ShareDataProvider;
import java.util.List;
import net.ihago.channel.srv.mgr.GetInviteIDReq;
import net.ihago.channel.srv.mgr.GetInviteIDRes;
import net.ihago.room.srv.follow.EPath;
import net.ihago.room.srv.follow.InviteFansReq;
import net.ihago.room.srv.follow.InviteFansRes;

/* JADX INFO: loaded from: classes6.dex */
public class e extends com.yy.hiyo.channel.component.invite.friend.behavior.a {
    private com.yy.hiyo.channel.base.bean.invite.c d;
    private ChannelShareDataProvider e;
    private InvitePresenter.j f;

    class a implements t {
        final /* synthetic */ com.yy.hiyo.channel.component.invite.callback.b a;
        final /* synthetic */ com.yy.appbase.invite.a b;
        final /* synthetic */ e c;

        a(e r1, com.yy.hiyo.channel.component.invite.callback.b r2, com.yy.appbase.invite.a r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.appbase.service.callback.t
        public void a(String r1, long r2) {
            com.yy.hiyo.channel.component.invite.callback.b r3 = this.a;
            if (r3 == null) goto L6;
            r3.a(3);
            return;
        }

        @Override // com.yy.appbase.service.callback.t
        public void b(@NonNull List<UserInfoKS> r5) {
            if (r.f(r5) == false) goto L8;
            com.yy.hiyo.channel.component.invite.callback.b r6 = this.a;
            if (r6 == null) goto L17;
            r6.a(3);
            return;
        L17:
            return;
        L8:
            String r7 = r5.get(0).region;
            String r1 = this.c.k().m;
            m.l("FTVoiceRoomDefaultFriendInviteBehavior", "channelRegion=%s,userRegion=%s", new Object[]{r1, r7});
            if (r.e(r7) == false) goto L11;
        L15:
            e.p(this.c, this.b, this.a);
            return;
        L11:
            if (com.yy.appbase.util.r.a(r1, r7) == false) goto L15;
            com.yy.hiyo.channel.component.invite.callback.b r8 = this.a;
            if (r8 == null) goto L18;
            r8.a(4);
            return;
        }
    }

    class b implements a0 {
        final /* synthetic */ com.yy.hiyo.channel.component.invite.callback.b a;
        final /* synthetic */ com.yy.appbase.invite.a b;
        final /* synthetic */ String c;
        final /* synthetic */ e d;

        b(e r1, com.yy.hiyo.channel.component.invite.callback.b r2, com.yy.appbase.invite.a r3, String r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // com.yy.appbase.service.callback.a0
        public void a(int r1, String r2, String r3) {
            m.d("FTVoiceRoomDefaultFriendInviteBehavior", "onInviteFriend get owner info error, " + r2, new Object[0]);
            com.yy.hiyo.channel.component.invite.callback.b r4 = this.a;
            if (r4 == null) goto L6;
            r4.a(3);
            return;
        }

        @Override // com.yy.appbase.service.callback.a0
        public void b(int r10, List<UserInfoKS> r11) {
            if (r.f(r11) == false) goto L9;
            m.d("FTVoiceRoomDefaultFriendInviteBehavior", "onInviteFriend get owner info error, list empty", new Object[0]);
            com.yy.hiyo.channel.component.invite.callback.b r12 = this.a;
            if (r12 == null) goto L15;
            r12.a(3);
            return;
        L15:
            return;
        L9:
            if ("base".equals(this.d.k().a) == true) goto L11;
        L13:
            e.q(this.d, this.b, this.c, r11.get(0), "", this.a);
            return;
        L11:
            if (this.d.k().z < 5) goto L13;
            this.d.r(this.b, this.c, r11.get(0), this.a);
        }

        @Override // com.yy.appbase.service.callback.a0
        public /* synthetic */ int id() {
            return z.a(this);
        }
    }

    class c extends com.yy.hiyo.proto.callback.d<GetInviteIDRes> {
        final /* synthetic */ com.yy.appbase.invite.a d;
        final /* synthetic */ String f;
        final /* synthetic */ UserInfoKS g;
        final /* synthetic */ com.yy.hiyo.channel.component.invite.callback.b h;
        final /* synthetic */ e i;

        c(e r1, com.yy.appbase.invite.a r2, String r3, UserInfoKS r4, com.yy.hiyo.channel.component.invite.callback.b r5) {
            this.i = r1;
            this.d = r2;
            this.f = r3;
            this.g = r4;
            this.h = r5;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r3, String r4, int r5) {
            m.l("FTVoiceRoomDefaultFriendInviteBehavior", "getInviteId retryWhenError, canRetry=%s, reason=%s, code=%s", new Object[]{Boolean.valueOf(r3), r4, Integer.valueOf(r5)});
            com.yy.hiyo.channel.component.invite.callback.b r6 = this.h;
            if (r6 == null) goto L5;
            r6.a(5);
        L5:
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r4) {
            m.l("FTVoiceRoomDefaultFriendInviteBehavior", "getInviteId retryWhenTimeout, canRetry=%s", new Object[]{Boolean.valueOf(r4)});
            com.yy.hiyo.channel.component.invite.callback.b r5 = this.h;
            if (r5 == null) goto L5;
            r5.a(5);
        L5:
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(@NonNull GetInviteIDRes r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NonNull GetInviteIDRes r7, long r8, String r10) {
            m.l("FTVoiceRoomDefaultFriendInviteBehavior", "getInviteId onResponse, code=%s, msg=%s", new Object[]{Long.valueOf(r8), r10});
            if (com.yy.hiyo.proto.r.u(r8) == false) goto L5;
            e.q(this.i, this.d, this.f, this.g, r7.invite_id, this.h);
            return;
        L5:
            com.yy.hiyo.channel.component.invite.callback.b r9 = this.h;
            if (r9 == null) goto L10;
            r9.a(5);
            return;
        }
    }

    class d extends com.yy.hiyo.proto.callback.d<InviteFansRes> {
        final /* synthetic */ com.yy.hiyo.channel.component.invite.callback.a d;
        final /* synthetic */ String f;
        final /* synthetic */ String g;
        final /* synthetic */ e h;

        d(e r1, com.yy.hiyo.channel.component.invite.callback.a r2, String r3, String r4) {
            this.h = r1;
            this.d = r2;
            this.f = r3;
            this.g = r4;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r3, String r4, int r5) {
            com.yy.hiyo.channel.component.invite.callback.a r0 = this.d;
            if (r0 == null) goto L5;
            r0.onError(r5);
        L5:
            m.l("FTVoiceRoomDefaultFriendInviteBehavior", "retryWhenError, canRetry=%s, reason=%s, code=%s", new Object[]{Boolean.valueOf(r3), r4, Integer.valueOf(r5)});
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r4) {
            com.yy.hiyo.channel.component.invite.callback.a r0 = this.d;
            if (r0 == null) goto L5;
            r0.onError(-1);
        L5:
            m.l("FTVoiceRoomDefaultFriendInviteBehavior", "retryWhenTimeout, canRetry=%s", new Object[]{Boolean.valueOf(r4)});
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(@NonNull InviteFansRes r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NonNull InviteFansRes r3, long r4, String r6) {
            m.l("FTVoiceRoomDefaultFriendInviteBehavior", "onResponse, code=%s, msg=%s", new Object[]{Long.valueOf(r4), r6});
            if (com.yy.hiyo.proto.r.u(r4) == false) goto L7;
            com.yy.hiyo.channel.component.invite.callback.a r5 = this.d;
            if (r5 == null) goto L11;
            r5.onSuccess(this.f, this.g);
            return;
        L11:
            return;
        L7:
            com.yy.hiyo.channel.component.invite.callback.a r7 = this.d;
            if (r7 == null) goto L13;
            r7.onError((int) r4);
            return;
        }
    }

    public e(h r1, InvitePresenter.j r2) {
        super(r1);
        this.f = r2;
    }

    public static /* synthetic */ String m() {
        return s();
    }

    public static /* synthetic */ void n(e r0, com.yy.hiyo.channel.component.invite.callback.b r1, com.yy.appbase.invite.a r2, String r3) {
        r0.t(r1, r2, r3);
    }

    public static /* synthetic */ void o(e r0, com.yy.appbase.invite.a r1, UserInfoKS r2, String r3, String r4) {
        r0.u(r1, r2, r3, r4);
    }

    static /* synthetic */ void p(e r0, com.yy.appbase.invite.a r1, com.yy.hiyo.channel.component.invite.callback.b r2) {
        r0.v(r1, r2);
    }

    static /* synthetic */ void q(e r0, com.yy.appbase.invite.a r1, String r2, UserInfoKS r3, String r4, com.yy.hiyo.channel.component.invite.callback.b r5) {
        r0.w(r1, r2, r3, r4, r5);
    }

    private static /* synthetic */ String s() {
        return "voice_room_enter_invite";
    }

    private /* synthetic */ void t(com.yy.hiyo.channel.component.invite.callback.b r5, com.yy.appbase.invite.a r6, String r7) {
        ((com.yy.appbase.kvomodule.module.c) com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.c.class)).p(k().h, new b(this, r5, r6, r7));
    }

    private /* synthetic */ void u(com.yy.appbase.invite.a r22, UserInfoKS r23, String r24, String r25) {
        n r1 = n.a;
        long r2 = r22.a.i();
        String r4 = r22.a.b();
        String r5 = r22.a.c();
        String r6 = k().c;
        String r7 = k().d;
        String r8 = r23.avatar;
        boolean r10 = k().k;
        if (k().l == null) goto L5;
        String r9 = k().l.getLocationTude();
    L6:
        Pair<com.yy.hiyo.im.base.m, ImMessageDBBean> r0 = r1.L(r2, r4, r5, r6, r7, r8, r24, r10, r9, j(k().c), r22.d, k().s, k().e, r22.f, r22.e, k().a, r25, k().b);
        ((com.yy.hiyo.im.r) ServiceManagerProxy.d().U(com.yy.hiyo.im.r.class)).wx().c((com.yy.hiyo.im.base.m) r0.first, (ImMessageDBBean) r0.second, null);
        return;
    L5:
        r9 = "";
        goto L6
    }

    private void v(final com.yy.appbase.invite.a r3, final com.yy.hiyo.channel.component.invite.callback.b r4) {
        k().j.a(new com.yy.hiyo.channel.component.invite.friend.behavior.b(this, r4, r3));
    }

    private void w(final com.yy.appbase.invite.a r8, final String r9, final UserInfoKS r10, final String r11, com.yy.hiyo.channel.component.invite.callback.b r12) {
        u.q(new com.yy.hiyo.channel.component.invite.friend.behavior.d(this, r8, r10, r9, r11));
        if (r12 == null) goto L6;
        r12.onSuccess();
        return;
    }

    @Override // com.yy.hiyo.channel.component.invite.friend.behavior.a, com.yy.hiyo.channel.component.invite.friend.behavior.g
    public void a(int r3) {
        super.a(r3);
        if (r3 != 10) goto L6;
        RoomTrack.INSTANCE.reportCopyLinkInviteClick(k().c);
        return;
    L6:
        if (r3 == 13) goto L10;
        RoomTrack.INSTANCE.reportPlatformInviteClick(k().c, r3);
        return;
    }

    @Override // com.yy.hiyo.channel.component.invite.friend.behavior.g
    public String b() {
        return x0.k(R.string.short_title_channel_invite_to_channel);
    }

    @Override // com.yy.hiyo.channel.component.invite.friend.behavior.g
    public com.yy.hiyo.channel.base.bean.invite.c c() {
        if (this.d != null) goto L6;
        com.yy.hiyo.channel.base.bean.invite.c r0 = new com.yy.hiyo.channel.base.bean.invite.c();
        this.d = r0;
        r0.f(k());
        List<com.yy.hiyo.share.base.a> r1 = ((com.yy.hiyo.share.base.c) ServiceManagerProxy.d().U(com.yy.hiyo.share.base.c.class)).r0(new com.yy.hiyo.channel.component.invite.friend.behavior.c());
        this.d.e(r1);
    L6:
        return this.d;
    }

    @Override // com.yy.hiyo.channel.component.invite.friend.behavior.g
    public void d(com.yy.appbase.invite.a r5, com.yy.hiyo.channel.component.invite.callback.b r6) {
        m.l("FTVoiceRoomDefaultFriendInviteBehavior", "onInviteFriend, uid=%d", new Object[]{Long.valueOf(r5.a.i())});
        if (k().i != null) goto L5;
    L9:
        InvitePresenter.j r0 = this.f;
        if (r0 == null) goto L15;
        com.yy.appbase.kvo.a r1 = r5.a;
        if (r1 == null) goto L15;
        r0.a(r1.i());
    L15:
        if (k().i != null) goto L17;
    L19:
        v(r5, r6);
        return;
    L17:
        if (k().i.a() == true) goto L19;
        ((g0) ServiceManagerProxy.getService(g0.class)).EB(r5.a.i(), new a(this, r6, r5));
        return;
    L5:
        if (k().i.b() == true) goto L9;
        if (r6 == null) goto L21;
        r6.a(2);
        return;
    }

    @Override // com.yy.hiyo.channel.component.invite.friend.behavior.g
    public ShareDataProvider f() {
        if (this.e != null) goto L6;
        ChannelShareDataProvider r0 = new ChannelShareDataProvider();
        this.e = r0;
        r0.V(c());
    L6:
        return this.e;
    }

    @Override // com.yy.hiyo.channel.component.invite.friend.behavior.a, com.yy.hiyo.channel.component.invite.friend.behavior.g
    public void i(String r4, String r5, com.yy.hiyo.channel.component.invite.callback.a r6) {
        m.l("FTVoiceRoomDefaultFriendInviteBehavior", "inviteAllFans, channelId=%s, pid=%s", new Object[]{r4, r5});
        if (TextUtils.isEmpty(r5) == true) goto L6;
        com.yy.hiyo.proto.r.o().I(r4, new InviteFansReq.Builder().pid(r5).path(Integer.valueOf(EPath.PATH_CHANNEL.getValue())).build(), new d(this, r6, r4, r5));
        return;
    }

    void r(com.yy.appbase.invite.a r11, String r12, UserInfoKS r13, com.yy.hiyo.channel.component.invite.callback.b r14) {
        m.l("FTVoiceRoomDefaultFriendInviteBehavior", "getInviteId", new Object[0]);
        GetInviteIDReq r0 = new GetInviteIDReq.Builder().cid(k().c).invitee_uid(Long.valueOf(r11.a.i())).build();
        com.yy.hiyo.proto.r.o().I(k().c, r0, new c(this, r11, r12, r13, r14));
    }
}
