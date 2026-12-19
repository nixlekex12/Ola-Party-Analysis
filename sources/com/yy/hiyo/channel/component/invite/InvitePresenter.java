package com.yy.hiyo.channel.component.invite;

import android.annotation.SuppressLint;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.callback.t;
import com.yy.appbase.service.g0;
import com.yy.appbase.ui.dialog.k0;
import com.yy.appbase.ui.dialog.l0;
import com.yy.appbase.unifyconfig.config.eb;
import com.yy.base.logger.m;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.l;
import com.yy.hiyo.channel.base.ChannelDefine;
import com.yy.hiyo.channel.base.bean.ChannelUser;
import com.yy.hiyo.channel.base.bean.MyChannelControlConfig;
import com.yy.hiyo.channel.base.bean.invite.InviteData;
import com.yy.hiyo.channel.base.bean.z0;
import com.yy.hiyo.channel.base.service.y;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.cbase.publicscreen.callback.IPublicScreenModulePresenter;
import com.yy.hiyo.channel.component.familygroup.familycall.FamilyCallPresenter;
import com.yy.hiyo.channel.component.invite.friend.share.k;
import com.yy.hiyo.channel.component.invite.online.OnlineListWithInvite;
import com.yy.hiyo.channel.component.invite.online.o;
import com.yy.hiyo.channel.component.profile.profilecard.base.ProfileCardPresenter;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.game.prepare.GamePreparePresenter;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.ktv.IKTVPluginPresenter;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.share.base.ShareChannelIdDef;
import com.yy.hiyo.user.base.profilecard.OpenProfileFrom;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.annotation.Nullable;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public class InvitePresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> {

    @SuppressLint({"StaticFieldLeak"})
    protected l h;
    private com.yy.hiyo.channel.component.invite.online.c i;
    private com.yy.hiyo.channel.component.invite.friend.b j;
    protected com.yy.hiyo.channel.component.invite.online.data.f k;
    protected com.yy.hiyo.channel.component.invite.online.data.f l;
    private com.yy.hiyo.channel.component.invite.friend.data.j m;
    private com.yy.hiyo.channel.component.invite.online.search.d n;

    class a implements com.yy.hiyo.channel.component.invite.online.c {
        final /* synthetic */ InvitePresenter a;

        a(InvitePresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.component.invite.online.c
        public void a(com.yy.hiyo.channel.component.invite.base.b r6) {
            InvitePresenter.kf(this.a, r6.a, true, OpenProfileFrom.FROM_ONLINE);
            o.f(this.a.B(), this.a.cf(), this.a.e(), r6.a);
        }

        @Override // com.yy.hiyo.channel.component.invite.online.c
        public com.yy.hiyo.channel.base.service.j b() {
            return this.a.getChannel();
        }

        @Override // com.yy.hiyo.channel.component.invite.online.c
        public boolean c() {
            return false;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [com.yy.hiyo.mvp.base.h] */
        @Override // com.yy.hiyo.channel.component.invite.online.c
        @Nullable
        public com.yy.hiyo.mvp.base.h getMvpContext() {
            return this.a.getMvpContext();
        }
    }

    class b implements com.yy.hiyo.channel.component.invite.a {
        final /* synthetic */ com.yy.hiyo.channel.component.invite.online.handler.d a;
        final /* synthetic */ com.yy.hiyo.channel.component.invite.friend.behavior.g b;
        final /* synthetic */ com.yy.weight.tablayout.e c;
        final /* synthetic */ InvitePresenter d;

        b(InvitePresenter r1, com.yy.hiyo.channel.component.invite.online.handler.d r2, com.yy.hiyo.channel.component.invite.friend.behavior.g r3, com.yy.weight.tablayout.e r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [com.yy.hiyo.mvp.base.h] */
        /* JADX WARN: Type inference failed for: r1v9, types: [com.yy.hiyo.mvp.base.h] */
        @Override // com.yy.hiyo.channel.component.invite.a
        public List<com.yy.hiyo.channel.component.invite.b.a> a(@NonNull com.yy.hiyo.mvp.base.h r4) {
            ArrayList r5 = new ArrayList();
            com.yy.hiyo.channel.component.invite.online.i r0 = new com.yy.hiyo.channel.component.invite.online.i(this.d.getMvpContext());
            r0.z(this.a);
            r0.y(this.d.Bf());
            r0.A(InvitePresenter.lf(this.d, true));
            r5.add(new com.yy.hiyo.channel.component.invite.b.a(this.a.b(), r0));
            com.yy.hiyo.channel.component.invite.friend.f r1 = new com.yy.hiyo.channel.component.invite.friend.f(this.d.getMvpContext(), this.d.getChannel());
            this.b.h(InvitePresenter.mf(this.d));
            r1.setFriendInviteBehavior(this.b);
            r1.setFriendDataProvider(InvitePresenter.nf(this.d));
            r1.setListCallback(InvitePresenter.pf(this.d));
            r5.add(new com.yy.hiyo.channel.component.invite.b.a(x0.k(R.string.short_title_channel_invite_to_channel), r1));
            return r5;
        }

        @Override // com.yy.hiyo.channel.component.invite.a
        public com.yy.weight.tablayout.e b() {
            return this.c;
        }
    }

    class c implements com.yy.hiyo.channel.component.invite.a {
        final /* synthetic */ InvitePanelFrom a;
        final /* synthetic */ com.yy.hiyo.channel.component.invite.friend.behavior.g b;
        final /* synthetic */ InvitePresenter c;

        c(InvitePresenter r1, InvitePanelFrom r2, com.yy.hiyo.channel.component.invite.friend.behavior.g r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        /* JADX WARN: Type inference failed for: r1v13, types: [com.yy.hiyo.mvp.base.h] */
        /* JADX WARN: Type inference failed for: r3v0, types: [com.yy.hiyo.mvp.base.h] */
        @Override // com.yy.hiyo.channel.component.invite.a
        public List<com.yy.hiyo.channel.component.invite.b.a> a(@NonNull com.yy.hiyo.mvp.base.h r10) {
            ArrayList r11 = new ArrayList();
            if (com.yy.appbase.abtest.newab.d.f0.matchB() == false) goto L5;
        L8:
            this.b.h(InvitePresenter.mf(this.c));
            com.yy.hiyo.channel.component.invite.base.a r0 = new com.yy.hiyo.channel.component.invite.friendV2.e(this.c.getMvpContext(), this.c.getChannel(), this.b, InvitePresenter.pf(this.c), InvitePresenter.nf(this.c), this.a);
        L9:
            String r1 = this.b.b();
            if (this.c.Ze().baseInfo.isAmongUs() == false) goto L12;
            r1 = x0.k(R.string.among_us_invite_title);
        L12:
            r11.add(new com.yy.hiyo.channel.component.invite.b.a(r1, r0));
            return r11;
        L5:
            if (this.a == InvitePanelFrom.THREE_DIMEN_SHARE_CLICK) goto L8;
            com.yy.hiyo.channel.component.invite.friend.f r2 = new com.yy.hiyo.channel.component.invite.friend.f(this.c.getMvpContext(), this.c.getChannel());
            this.b.h(InvitePresenter.mf(this.c));
            r2.setFriendInviteBehavior(this.b);
            r2.setListCallback(InvitePresenter.pf(this.c));
            r2.setFriendDataProvider(InvitePresenter.nf(this.c));
            r2.setPanelFrom(this.a);
            r0 = r2;
            goto L9
        }

        @Override // com.yy.hiyo.channel.component.invite.a
        public com.yy.weight.tablayout.e b() {
            return null;
        }
    }

    class d implements com.yy.hiyo.channel.component.invite.online.c {
        final /* synthetic */ boolean a;
        final /* synthetic */ InvitePresenter b;

        d(InvitePresenter r1, boolean r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.channel.component.invite.online.c
        public void a(com.yy.hiyo.channel.component.invite.base.b r5) {
            InvitePresenter.kf(this.b, r5.a, true, OpenProfileFrom.FROM_ONLINE);
        }

        @Override // com.yy.hiyo.channel.component.invite.online.c
        public com.yy.hiyo.channel.base.service.j b() {
            return this.b.getChannel();
        }

        @Override // com.yy.hiyo.channel.component.invite.online.c
        public boolean c() {
            return this.a;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [com.yy.hiyo.mvp.base.h] */
        @Override // com.yy.hiyo.channel.component.invite.online.c
        @Nullable
        public com.yy.hiyo.mvp.base.h getMvpContext() {
            return this.b.getMvpContext();
        }
    }

    class e implements com.yy.hiyo.channel.component.invite.friend.b {
        final /* synthetic */ InvitePresenter a;

        e(InvitePresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.component.invite.friend.b
        public void U(long r4) {
            InvitePresenter.kf(this.a, r4, false, OpenProfileFrom.FROM_INVITE);
        }

        @Override // com.yy.hiyo.channel.component.invite.friend.b
        public void V() {
            ((FamilyCallPresenter) this.a.getPresenter(FamilyCallPresenter.class)).uf(1);
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("60080028").p("function_id", "entry_click"));
        }

        @Override // com.yy.hiyo.channel.component.invite.friend.b
        public void W(int r19) {
            if (r19 != (-1)) goto L5;
        L15:
            InvitePresenter.qf(this.a, r19);
            return;
        L5:
            if (r19 == 10) goto L15;
            if (ChannelDefine.n(this.a.getChannel().R2().yf().mode) == false) goto L15;
            if (((com.yy.hiyo.share.base.c) ServiceManagerProxy.d().U(com.yy.hiyo.share.base.c.class)).HF(r19) == false) goto L15;
            UserInfoKS r4 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(com.yy.appbase.account.b.n());
            String r12 = x0.l(R.string.short_tips_share_msg, new Object[]{r4.nick});
            if (ServiceManagerProxy.getService(com.yy.hiyo.channel.cbase.publicscreen.c.class) == null) goto L15;
            if (((IPublicScreenModulePresenter) this.a.getPresenter(IPublicScreenModulePresenter.class)).pf() == null) goto L15;
            BaseImMsg r3 = ((com.yy.hiyo.channel.cbase.publicscreen.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.cbase.publicscreen.c.class)).i8().O(this.a.e(), r12, ((com.yy.hiyo.channel.cbase.context.c) this.a.getMvpContext()).getChannel().t3().d4(), r4.uid, r4.avatar, 2);
            r3.setMsgState(1);
            ((IPublicScreenModulePresenter) this.a.getPresenter(IPublicScreenModulePresenter.class)).pf().w6(r3);
            goto L15
        }

        @Override // com.yy.hiyo.channel.component.invite.friend.b
        public void X(long r2) {
            InvitePresenter.rf(this.a, r2);
            new k(this.a.getChannel()).b(13);
        }

        @Override // com.yy.hiyo.channel.component.invite.friend.b
        public /* synthetic */ void c() {
            com.yy.hiyo.channel.component.invite.friend.a.a(this);
        }

        @Override // com.yy.hiyo.channel.component.invite.friend.b
        public /* synthetic */ void p() {
            com.yy.hiyo.channel.component.invite.friend.a.b(this);
        }
    }

    class f implements com.yy.hiyo.channel.component.invite.online.search.d {
        final /* synthetic */ InvitePresenter a;

        f(InvitePresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.component.invite.online.search.d
        public /* synthetic */ void a() {
            com.yy.hiyo.channel.component.invite.online.search.c.a(this);
        }

        @Override // com.yy.hiyo.channel.component.invite.online.search.d
        public void b(long r4) {
            InvitePresenter.kf(this.a, r4, true, OpenProfileFrom.FROM_ONLINE);
        }

        @Override // com.yy.hiyo.channel.component.invite.online.search.d
        public /* synthetic */ void c(z0 r1) {
            com.yy.hiyo.channel.component.invite.online.search.c.b(this, r1);
        }
    }

    class g extends com.yy.hiyo.channel.base.bean.invite.a {
        final /* synthetic */ InvitePresenter d;

        class a implements y.e {
            final /* synthetic */ com.yy.appbase.common.e a;
            final /* synthetic */ g b;

            a(g r1, com.yy.appbase.common.e r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // com.yy.hiyo.channel.base.service.y.e
            public void a(String r1, int r2, String r3, Exception r4) {
                m.d("FTVoiceRoomInvitePresenter", "getInviteEnterToken error, code=%d, msg=%d", new Object[]{Integer.valueOf(r2), r3});
                this.a.onResult("");
            }

            @Override // com.yy.hiyo.channel.base.service.y.e
            public void onSuccess(String r1, String r2) {
                this.a.onResult(r2);
            }
        }

        g(InvitePresenter r1) {
            this.d = r1;
        }

        @Override // com.yy.hiyo.channel.base.bean.invite.a
        public void f(@NotNull com.yy.appbase.common.e<String> r3) {
            if (this.d.isDestroyed() == false) goto L6;
            r3.onResult("");
            return;
        L6:
            this.d.getChannel().x().H5(new a(this, r3));
        }
    }

    class h implements com.yy.hiyo.channel.base.bean.invite.b {
        final /* synthetic */ InvitePresenter a;

        class a implements l0 {
            final /* synthetic */ h a;

            a(h r1) {
                this.a = r1;
            }

            @Override // com.yy.appbase.ui.dialog.l0
            public void onOk() {
            }
        }

        h(InvitePresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.bean.invite.b
        public boolean a() {
            return true;
        }

        @Override // com.yy.hiyo.channel.base.bean.invite.b
        public boolean b() {
            if (this.a.isDestroyed() == false) goto L6;
            return false;
        L6:
            if (InvitePresenter.sf(this.a) == true) goto L8;
        L15:
            return true;
        L8:
            if (InvitePresenter.tf(this.a) == true) goto L15;
            if (this.a.e0() == true) goto L15;
            if (this.a.getChannel().t3().N() == true) goto L15;
            k0 r0 = new k0(x0.k(R.string.short_tips_private_channel_invite), true, new a(this));
            r0.f(false);
            ((com.yy.hiyo.channel.cbase.context.c) this.a.getMvpContext()).getDialogLinkManager().x(r0);
            return false;
        }
    }

    class i implements t {
        final /* synthetic */ String a;
        final /* synthetic */ String b;
        final /* synthetic */ com.yy.hiyo.channel.component.invite.friend.behavior.e c;
        final /* synthetic */ com.yy.appbase.callback.b d;
        final /* synthetic */ InvitePresenter e;

        class a implements com.yy.hiyo.channel.component.invite.callback.b {
            final /* synthetic */ i a;

            a(i r1) {
                this.a = r1;
            }

            @Override // com.yy.hiyo.channel.component.invite.callback.b
            public void a(int r5) {
                m.d("FTVoiceRoomInvitePresenter", "inviteDir onFail code:%s", new Object[]{Integer.valueOf(r5)});
                com.yy.appbase.callback.b r0 = this.a.d;
                if (r0 == null) goto L6;
                r0.W8(r5, "", new Object[0]);
                return;
            }

            @Override // com.yy.hiyo.channel.component.invite.callback.b
            public void onSuccess() {
                com.yy.appbase.callback.b r0 = this.a.d;
                if (r0 == null) goto L6;
                r0.O1(Boolean.TRUE, new Object[0]);
                return;
            }
        }

        i(InvitePresenter r1, String r2, String r3, com.yy.hiyo.channel.component.invite.friend.behavior.e r4, com.yy.appbase.callback.b r5) {
            this.e = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
        }

        @Override // com.yy.appbase.service.callback.t
        public void a(String r6, long r7) {
            String r8 = p1.p("inviteDir onError reason %s, code %d", new Object[]{r6, Long.valueOf(r7)});
            m.d("FTVoiceRoomInvitePresenter", r8, new Object[0]);
            com.yy.appbase.callback.b r0 = this.d;
            if (r0 != null) goto L5;
            return;
        L5:
            if (r7 != (-1)) goto L7;
            r0.W8(-1, r8, new Object[0]);
            return;
        L7:
            r0.W8(-2, r8, new Object[0]);
        }

        @Override // com.yy.appbase.service.callback.t
        public void b(List<UserInfoKS> r3) {
            com.yy.appbase.invite.a r0 = new com.yy.appbase.invite.a(com.yy.appbase.kvo.a.z(r3.get(0)));
            r0.e = this.a;
            r0.f = this.b;
            this.c.d(r0, new a(this));
        }
    }

    public interface j {
        void a(long r1);
    }

    public InvitePresenter() {
    }

    private com.yy.hiyo.channel.component.invite.friend.b Af() {
        if (this.j != null) goto L6;
        this.j = new e(this);
    L6:
        return this.j;
    }

    private com.yy.hiyo.channel.component.invite.online.c Cf(boolean r2) {
        if (this.i != null) goto L6;
        this.i = new d(this, r2);
    L6:
        return this.i;
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [com.yy.hiyo.mvp.base.h] */
    /* JADX WARN: Type inference failed for: r3v6, types: [com.yy.hiyo.mvp.base.h] */
    private List<com.yy.hiyo.channel.component.invite.online.l.e> Df(@NonNull com.yy.hiyo.channel.component.invite.online.handler.d r9) {
        ArrayList r0 = new ArrayList();
        OnlineListWithInvite r1 = new OnlineListWithInvite(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext());
        com.yy.hiyo.channel.component.invite.online.i r2 = new com.yy.hiyo.channel.component.invite.online.i(getMvpContext());
        r2.z(r9);
        r2.y(Bf());
        r2.A(Cf(false));
        r1.r(r2);
        r0.add(new com.yy.hiyo.channel.component.invite.online.l.e(R.string.tab_online_user_num, r1, Bf().a()));
        if (Lf() == true) goto L5;
    L9:
        return r0;
    L5:
        if (B() == 1) goto L9;
        if (getChannel().T2().W8() == false) goto L9;
        com.yy.hiyo.channel.component.invite.online.i r3 = new com.yy.hiyo.channel.component.invite.online.i(getMvpContext());
        r3.r = true;
        o.i(B(), cf(), e(), getChannel().t3().H1(com.yy.appbase.account.b.n()));
        r3.z(r9);
        r3.y(Ff());
        r3.A(new a(this));
        r0.add(new com.yy.hiyo.channel.component.invite.online.l.e(R.string.tab_potential_online_user_num, r3, Ff().a()));
        goto L9
    }

    private int Ef(int r4) {
        if (r4 == 1) goto L14;
        if (r4 == 2) goto L13;
        if (r4 != 3) goto L7;
        return 3;
    L7:
        if (r4 != 7) goto L9;
        return 14;
    L9:
        if (r4 == 11) goto L11;
        return -1;
    L11:
        return 9;
    L13:
        return 2;
    L14:
        return 1;
    }

    private com.yy.hiyo.channel.component.invite.online.data.f Ff() {
        if (this.l != null) goto L6;
        this.l = new com.yy.hiyo.channel.component.invite.online.data.j(getChannel());
    L6:
        return this.l;
    }

    private com.yy.hiyo.channel.component.invite.online.search.d Gf() {
        if (this.n != null) goto L6;
        this.n = new f(this);
    L6:
        return this.n;
    }

    private boolean If() {
        return Ze().baseInfo.isAmongUs();
    }

    private boolean Kf() {
        return Ze().baseInfo.isPrivate;
    }

    private /* synthetic */ void Mf() {
        o.h(B(), cf(), e(), getChannel().t3().H1(com.yy.appbase.account.b.n()));
        o.g(B(), cf(), e(), getChannel().t3().H1(com.yy.appbase.account.b.n()));
    }

    private void Nf(long r2, boolean r4, OpenProfileFrom r5) {
        if (isDestroyed() == false) goto L5;
        return;
    L5:
        ((ProfileCardPresenter) getPresenter(ProfileCardPresenter.class)).Bf(r2, r4, r5);
    }

    private void Of(long r3) {
        if (ChannelDefine.b(getChannel().R2().yf().mode) == true) goto L6;
        ((com.yy.hiyo.user.base.service.c) ServiceManagerProxy.getService(com.yy.hiyo.user.base.service.c.class)).TN(e(), r3);
        return;
    }

    private void Pf(int r4) {
        if (ChannelDefine.b(getChannel().R2().yf().mode) == false) goto L5;
        return;
    L5:
        if (r4 != (-1)) goto L7;
        return;
    L7:
        if (r4 == 10) goto L18;
        int r2 = Ef(r4);
        if (r2 == (-1)) goto L14;
        com.yy.socialplatformbase.a r1 = com.yy.socialplatformbase.c.c().d(r2);
        if (r1 != null) goto L13;
        return;
    L13:
        if (r1.m() == true) goto L14;
        return;
    L14:
        ((com.yy.hiyo.user.base.service.c) ServiceManagerProxy.getService(com.yy.hiyo.user.base.service.c.class)).MD(e(), ShareChannelIdDef.c(r4));
        return;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [com.yy.hiyo.mvp.base.h] */
    private void Qf() {
        String r0 = getChannel().v().backRoomId;
        if (p1.E(r0) == false) goto L5;
        return;
    L5:
        com.yy.hiyo.channel.component.invite.friend.behavior.e r1 = new com.yy.hiyo.channel.component.invite.friend.behavior.e(getMvpContext(), null);
        r1.h(vf());
        ((com.yy.hiyo.channel.component.invite.friendV2.channel.d) ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getServiceManager().U(com.yy.hiyo.channel.component.invite.friendV2.channel.d.class)).pp(r0, r1);
    }

    private void Rf() {
        Tf(InvitePanelFrom.NONE, null);
        long r2 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).F7().enterUid;
        if (r2 != 0) goto L5;
        return;
    L5:
        Sf(r2, null);
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [com.yy.hiyo.mvp.base.h] */
    private void Vf(com.yy.hiyo.channel.component.invite.a r4, l.e r5) {
        if (yf() != null) goto L7;
        m.d("FTVoiceRoomInvitePresenter", "window is null", new Object[0]);
        return;
    L7:
        if (this.h == null) goto L9;
        yf().getPanelLayer().jc(this.h, true);
    L9:
        com.yy.hiyo.channel.component.invite.b r0 = new com.yy.hiyo.channel.component.invite.b(getMvpContext(), r4);
        r0.setListener(r5);
        yf().getPanelLayer().xc(r0, true);
        this.h = r0;
    }

    public static /* synthetic */ void jf(InvitePresenter r0) {
        r0.Mf();
    }

    static /* synthetic */ void kf(InvitePresenter r0, long r1, boolean r3, OpenProfileFrom r4) {
        r0.Nf(r1, r3, r4);
    }

    static /* synthetic */ com.yy.hiyo.channel.component.invite.online.c lf(InvitePresenter r0, boolean r1) {
        return r0.Cf(r1);
    }

    static /* synthetic */ InviteData mf(InvitePresenter r0) {
        return r0.vf();
    }

    static /* synthetic */ com.yy.hiyo.channel.component.invite.friend.data.j nf(InvitePresenter r0) {
        return r0.zf();
    }

    static /* synthetic */ com.yy.hiyo.channel.component.invite.friend.b pf(InvitePresenter r0) {
        return r0.Af();
    }

    static /* synthetic */ void qf(InvitePresenter r0, int r1) {
        r0.Pf(r1);
    }

    static /* synthetic */ void rf(InvitePresenter r0, long r1) {
        r0.Of(r1);
    }

    static /* synthetic */ boolean sf(InvitePresenter r0) {
        return r0.Kf();
    }

    static /* synthetic */ boolean tf(InvitePresenter r0) {
        return r0.If();
    }

    private String uf(int r8) {
        if (r8 != 2) goto L6;
        String r9 = Ze().baseInfo.roomAvatar;
    L10:
        if (p1.E(r9) == false) goto L12;
    L13:
        long r0 = getChannel().getOwnerUid();
        if (Ze().baseInfo.showUid == 0) goto L16;
        r0 = Ze().baseInfo.showUid;
    L16:
        UserInfoKS r1 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(r0);
        if (r1 != null) goto L19;
        return r9;
    L19:
        if (r1.ver > 0) goto L21;
        return r9;
    L21:
        return r1.avatar;
    L12:
        if ("https://o-static.ihago.net/ikxd/22e01f3a0ae739ace0d43f4216037839/groupframe.png".equals(r9) == true) goto L13;
        return r9;
    L6:
        if (r8 != 3) goto L8;
        r9 = Ze().baseInfo.avatar;
        goto L10
    L8:
        r9 = "";
        goto L10
    }

    private InviteData vf() {
        InviteData r2 = new InviteData();
        r2.a = cf();
        r2.b = B();
        r2.c = e();
        r2.d = af();
        r2.a(B());
        if (getChannel() == null) goto L8;
        if (getChannel().R2().yf() == null) goto L8;
        r2.b(getChannel().R2().yf());
    L8:
        if (getChannel() != null) goto L10;
    L12:
        r2.e = uf(r2.q);
        if (r2.q != 4) goto L22;
        r2.t = eb.b.a(cf());
        if (getChannel().R2() == null) goto L20;
        if (getChannel().R2().yf() == null) goto L20;
        r2.y = getChannel().R2().yf().getId();
    L20:
        if (getChannel().s3() == null) goto L22;
        r2.x = getChannel().s3().Tb();
    L22:
        r2.f = Ze().baseInfo.roleCount;
        r2.g = com.yy.appbase.account.b.n();
        r2.h = Ze().baseInfo.ownerUid;
        r2.k = Ze().baseInfo.isSameCity;
        r2.l = Ze().baseInfo.sameCityInfo;
        r2.m = Ze().baseInfo.region.region;
        r2.n = Ze().baseInfo.isFamily();
        r2.p = getChannel().E3();
        r2.A = Boolean.valueOf(getChannel().t3().N());
        r2.B = Boolean.valueOf(getChannel().T2().W8());
        int r3 = r2.r;
        if (r3 == 2) goto L33;
        if (r3 != 3) goto L40;
        if (getPresenter(IKTVPluginPresenter.class) == null) goto L40;
        if (((IKTVPluginPresenter) getPresenter(IKTVPluginPresenter.class)).uf() == null) goto L40;
        r2.w = ((IKTVPluginPresenter) getPresenter(IKTVPluginPresenter.class)).uf().getSongName();
    L40:
        if (getChannel().R2().yf().mode != 1) goto L46;
        List<ChannelUser> r0 = getChannel().t3().D3(8, 0);
        ArrayList r1 = new ArrayList(r0.size());
        Iterator<ChannelUser> r4 = r0.iterator();
    L43:
        if (r4.hasNext() == false) goto L45;
        r1.add(Long.valueOf(r4.next().uid));
        goto L43
    L45:
        r2.u = r1;
        long r5 = Ze().baseInfo.roleCount;
    L55:
        r2.v = (int) r5;
        r2.j = new g(this);
        r2.i = new h(this);
        r2.s = Ze().baseInfo.source;
        return r2;
    L46:
        List<Long> r6 = getChannel().T2().d6();
        ArrayList r7 = new ArrayList();
        Iterator<Long> r8 = r6.iterator();
    L48:
        if (r8.hasNext() == false) goto L54;
        Long r9 = r8.next();
        if (r9 == null) goto L48;
        if (r9.longValue() == 0) goto L48;
        r7.add(r9);
        goto L48
    L54:
        r2.u = r7;
        r5 = xf();
        goto L55
    L33:
        if (getPresenter(GamePreparePresenter.class) == null) goto L40;
        if (((GamePreparePresenter) getPresenter(GamePreparePresenter.class)).V() == null) goto L40;
        if (((GamePreparePresenter) getPresenter(GamePreparePresenter.class)).V().f() == null) goto L40;
        r2.x = ((GamePreparePresenter) getPresenter(GamePreparePresenter.class)).V().f().getGname();
        r2.y = ((GamePreparePresenter) getPresenter(GamePreparePresenter.class)).V().f().getGid();
        goto L40
    L10:
        if (getChannel().t3() == null) goto L12;
        r2.z = getChannel().t3().d4();
        goto L12
    }

    private long xf() {
        return Ze().dynamicInfo.onlines;
    }

    private DefaultWindow yf() {
        return (DefaultWindow) ((com.yy.appbase.service.h) ServiceManagerProxy.d().U(com.yy.appbase.service.h.class)).mN().k2().f();
    }

    private com.yy.hiyo.channel.component.invite.friend.data.j zf() {
        if (this.m != null) goto L6;
        this.m = new com.yy.hiyo.channel.component.invite.friend.data.j(getChannel());
    L6:
        return this.m;
    }

    protected com.yy.hiyo.channel.component.invite.online.data.f Bf() {
        if (this.k != null) goto L6;
        this.k = new com.yy.hiyo.channel.component.invite.online.data.e(getChannel());
    L6:
        return this.k;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void Fc(@NotNull com.yy.hiyo.channel.cbase.c r1, boolean r2) {
        super.Fc(r1, r2);
        if (r2 == false) goto L5;
        return;
    L5:
        if (getChannel().v() == null) goto L14;
        int r3 = getChannel().v().entry;
        if (r3 != 178) goto L10;
        Rf();
        return;
    L10:
        if (r3 != 191) goto L16;
        Qf();
        return;
    L16:
        return;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [com.yy.hiyo.mvp.base.h] */
    public void Hf(long r10, String r12, String r13, @androidx.annotation.Nullable com.yy.appbase.callback.b<Boolean> r14) {
        m.l("FTVoiceRoomInvitePresenter", "inviteDir uid:%s, key:%s, trans:%s", new Object[]{Long.valueOf(r10), r12, r13});
        com.yy.hiyo.channel.component.invite.friend.behavior.e r7 = new com.yy.hiyo.channel.component.invite.friend.behavior.e(getMvpContext(), null);
        r7.h(vf());
        ((g0) ServiceManagerProxy.getService(g0.class)).EB(r10, new i(this, r13, r12, r7, r14));
    }

    public boolean Jf() {
        if (getChannel().R2().yf().getMode() == 1) goto L7;
        return false;
    L7:
        return true;
    }

    protected boolean Lf() {
        MyChannelControlConfig r0 = ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).FK();
        if (r0 != null) goto L5;
        return false;
    L5:
        return r0.canShowPotential;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [com.yy.hiyo.mvp.base.h] */
    public void Sf(long r4, com.yy.hiyo.channel.component.invite.callback.b r6) {
        com.yy.hiyo.channel.component.invite.friend.behavior.e r0 = new com.yy.hiyo.channel.component.invite.friend.behavior.e(getMvpContext(), null);
        r0.h(vf());
        r0.d(new com.yy.appbase.invite.a(com.yy.appbase.kvo.a.z(((g0) ServiceManagerProxy.getService(g0.class)).u3(r4))), r6);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [com.yy.hiyo.mvp.base.h] */
    public void Tf(InvitePanelFrom r3, j r4) {
        Uf(new com.yy.hiyo.channel.component.invite.friend.behavior.e(getMvpContext(), r4), null, r3);
    }

    public void Uf(@NonNull com.yy.hiyo.channel.component.invite.friend.behavior.g r4, l.e r5, InvitePanelFrom r6) {
        m.l("FTVoiceRoomInvitePresenter", "showFriendInvitePanel", new Object[0]);
        Vf(new c(this, r6, r4), r5);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [com.yy.hiyo.mvp.base.h] */
    public void Wf(@NonNull com.yy.hiyo.channel.component.invite.online.handler.d r4) {
        Xf(r4, new com.yy.hiyo.channel.component.invite.friend.behavior.e(getMvpContext(), null));
    }

    public void Xf(@NonNull com.yy.hiyo.channel.component.invite.online.handler.d r2, @NonNull com.yy.hiyo.channel.component.invite.friend.behavior.g r3) {
        Yf(r2, r3, null);
    }

    public void Yf(@NonNull com.yy.hiyo.channel.component.invite.online.handler.d r2, @NonNull com.yy.hiyo.channel.component.invite.friend.behavior.g r3, com.yy.weight.tablayout.e r4) {
        Zf(r2, r3, r4, null);
    }

    public void Zf(@NonNull com.yy.hiyo.channel.component.invite.online.handler.d r4, @NonNull com.yy.hiyo.channel.component.invite.friend.behavior.g r5, com.yy.weight.tablayout.e r6, l.e r7) {
        m.l("FTVoiceRoomInvitePresenter", "showOnlineInvitePanel", new Object[0]);
        Vf(new b(this, r4, r5, r6), r7);
    }

    public void ag() {
        if (e0() == false) goto L5;
    L8:
        com.yy.hiyo.channel.component.invite.online.handler.d r0 = new com.yy.hiyo.channel.component.invite.voiceroom.d(getChannel());
    L9:
        bg(r0);
        return;
    L5:
        if (getChannel().t3().N() == true) goto L8;
        r0 = new com.yy.hiyo.channel.component.invite.online.handler.b();
        goto L9
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [com.yy.hiyo.mvp.base.h] */
    public void bg(@NonNull com.yy.hiyo.channel.component.invite.online.handler.d r6) {
        boolean r0 = false;
        m.l("FTVoiceRoomInvitePresenter", "showOnlineListPanel", new Object[0]);
        if (ef() != null) goto L7;
        m.d("FTVoiceRoomInvitePresenter", "window is null", new Object[0]);
        return;
    L7:
        if (this.h == null) goto L9;
        ef().getPanelLayer().jc(this.h, true);
    L9:
        com.yy.hiyo.channel.component.invite.online.l r1 = new com.yy.hiyo.channel.component.invite.online.l(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext(), getMvpContext());
        if (B() != 1) goto L12;
        r0 = true;
    L12:
        if (r0 == false) goto L14;
        r1.setHasShowSearchIconPermission(true);
    L15:
        r1.setInviteHandler(r6);
        r1.setPages(Df(r6));
        r1.setOnPotentialTabSelectListener(new com.yy.hiyo.channel.component.invite.c(this));
        r1.setSearchUiCallback(Gf());
        ef().getPanelLayer().xc(r1, true);
        this.h = r1;
        com.yy.hiyo.channel.component.invite.online.search.a.a.k(getChannel());
        return;
    L14:
        r1.setHasShowSearchIconPermission(getChannel().t3().O(com.yy.appbase.account.b.n()));
        goto L15
    }

    public void cg() {
        if (Lf() == false) goto L10;
        l r0 = this.h;
        if ((r0 instanceof com.yy.hiyo.channel.component.invite.online.l) == true) goto L7;
        return;
    L7:
        if (r0.isShowing() == false) goto L12;
        ((com.yy.hiyo.channel.component.invite.online.l) this.h).setTabIndex(1);
        return;
    L12:
        return;
    }

    protected boolean e0() {
        if (getChannel().t3().H1(com.yy.appbase.account.b.n()) != 15) goto L5;
    L8:
        return true;
    L5:
        if (getChannel().t3().H1(com.yy.appbase.account.b.n()) == 10) goto L8;
        return false;
    }

    public void j() {
        if (ef() != null) goto L7;
        m.d("FTVoiceRoomInvitePresenter", "window is null", new Object[0]);
        return;
    L7:
        if (this.h == null) goto L9;
        ef().getPanelLayer().jc(this.h, true);
    L9:
        this.h = null;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [com.yy.hiyo.mvp.base.h] */
    public void wf() {
        com.yy.hiyo.channel.component.invite.friend.behavior.e r0 = new com.yy.hiyo.channel.component.invite.friend.behavior.e(getMvpContext(), null);
        r0.h(vf());
        r0.a(10);
    }
}
