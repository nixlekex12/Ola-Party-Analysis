package com.yy.hiyo.channel.component.profile.profilecard.channel;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Message;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.appbase.data.relation.RelationInfo;
import com.yy.appbase.kvo.HeadFrameType;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.appbase.util.y;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.r;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.bean.UserTagLocation;
import com.yy.hiyo.channel.base.bean.e2;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.rolepermission.RolePermission;
import com.yy.hiyo.channel.base.rolepermission.RoleSession;
import com.yy.hiyo.channel.component.bottombar.BottomPresenter;
import com.yy.hiyo.channel.component.profile.profilecard.base.ProfileCardStyle;
import com.yy.hiyo.channel.component.profile.profilecard.base.j0;
import com.yy.hiyo.channel.component.profile.profilecard.base.v;
import com.yy.hiyo.channel.component.profile.profilecard.widget.HorFunctionListView;
import com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.IGameChannelFollowView;
import com.yy.hiyo.relation.base.RelationNumInfo;
import com.yy.hiyo.relation.base.follow.view.FollowView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import net.ihago.money.api.anchorlevel.AnchorLevelInfo;
import net.ihago.money.api.anchorlevel.GetAnchorLevelByUIDRes;
import net.ihago.money.api.anchorlevel.SubLevelConfig;

/* JADX INFO: loaded from: classes6.dex */
public class g extends com.yy.hiyo.channel.component.profile.profilecard.base.l {
    private com.yy.hiyo.channel.component.profile.profilecard.channel.a t;
    private l u;
    private com.yy.hiyo.channel.cbase.context.c v;
    private final com.yy.base.event.kvo.helper.a w;
    private com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.d x;
    private com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.d.b y;
    private IGameChannelFollowView z;

    class a implements com.yy.hiyo.relation.base.follow.view.a {
        final /* synthetic */ g a;

        a(g r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.relation.base.follow.view.a
        public boolean a(RelationInfo r2) {
            g.N0(this.a, r2);
            return true;
        }
    }

    class b implements com.yy.appbase.service.callback.c {
        final /* synthetic */ g a;

        b(g r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.c
        public void onError(int r3, String r4) {
            com.yy.base.logger.m.d("ChannelProfileCardManager", "onSuccess(): code = " + r3 + ",msg = " + r4, new Object[0]);
        }

        @Override // com.yy.appbase.service.callback.c
        public void onSuccess(int r5) {
            com.yy.base.logger.m.l("ChannelProfileCardManager", "onSuccess(): status = " + r5, new Object[0]);
            if (g.O0(this.a) == null) goto L5;
            g.P0(this.a).y0(y.a(r5));
            return;
        L5:
            com.yy.base.logger.m.d("ChannelProfileCardManager", "onSuccess(): updateStatusBadge failed mProfileCardDialog is null ", new Object[0]);
        }
    }

    class c implements com.yy.appbase.callback.b<List<e2>> {
        final /* synthetic */ long a;
        final /* synthetic */ g b;

        c(g r1, long r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(List<e2> r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, String r2, Object... r3) {
        }

        public void a(List<e2> r3, Object... r4) {
            if (g.Q0(this.b) == null) goto L6;
            g.R0(this.b).g0(r3, this.a);
            return;
        }
    }

    class d implements com.yy.appbase.callback.b<GetAnchorLevelByUIDRes> {
        final /* synthetic */ g a;

        d(g r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(GetAnchorLevelByUIDRes r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, String r2, Object... r3) {
        }

        public void a(GetAnchorLevelByUIDRes r5, Object... r6) {
            boolean r1 = false;
            if (r.o(new Object[]{g.S0(this.a), r5, r5.info}) == true) goto L5;
            return;
        L5:
            if (r5.punish_info.__isDefaultInstance() == false) goto L7;
        L11:
            if (r1 == true) goto L15;
            g r7 = this.a;
            AnchorLevelInfo r8 = r5.info;
            g.T0(r7, r8.level_icon_small, r8.level_name, r8.level_id.intValue());
            return;
        L15:
            return;
        L7:
            if (r5.punish_info.punish_level_info.__isDefaultInstance() == true) goto L11;
            SubLevelConfig r9 = r5.punish_info.punish_level_info;
            if (r9 == null) goto L11;
            g.T0(this.a, r9.level_icon_small, r9.level_name, r9.level_id.intValue());
            r1 = true;
            goto L11
        }
    }

    public g(@NonNull com.yy.hiyo.channel.cbase.context.c r2, @NonNull com.yy.hiyo.channel.component.profile.profilecard.channel.a r3) {
        super(r2.getContext(), r3);
        this.w = new com.yy.base.event.kvo.helper.a(this);
        this.x = null;
        this.y = null;
        this.z = null;
        this.v = r2;
        this.t = r3;
    }

    public static /* synthetic */ void I0(g r0, View r1) {
        r0.c1(r1);
    }

    public static /* synthetic */ void J0(g r0, View r1) {
        r0.d1(r1);
    }

    public static /* synthetic */ void K0(g r0, View r1) {
        r0.b1(r1);
    }

    public static /* synthetic */ void L0(g r0, View r1) {
        r0.e1(r1);
    }

    public static /* synthetic */ void M0(g r0, View r1) {
        r0.a1(r1);
    }

    static /* synthetic */ void N0(g r0, RelationInfo r1) {
        r0.M(r1);
    }

    static /* synthetic */ j0 O0(g r0) {
        return r0.c;
    }

    static /* synthetic */ j0 P0(g r0) {
        return r0.c;
    }

    static /* synthetic */ j0 Q0(g r0) {
        return r0.c;
    }

    static /* synthetic */ j0 R0(g r0) {
        return r0.c;
    }

    static /* synthetic */ j0 S0(g r0) {
        return r0.c;
    }

    static /* synthetic */ void T0(g r0, String r1, String r2, int r3) {
        r0.g1(r1, r2, r3);
    }

    private List<HorFunctionListView.b> V0(int r6) {
        ArrayList r0 = new ArrayList(2);
        if (m.a(r6, 1) == false) goto L6;
        r0.add(K(R.drawable.ic_channel_join_voice_call, R.string.btn_join_voice_call, new com.yy.hiyo.channel.component.profile.profilecard.channel.b(this)));
    L6:
        if (m.a(r6, 2) == false) goto L9;
        r0.add(K(R.drawable.ic_channel_leave_voice_call, R.string.btn_channel_profile_card_leave_voice_call, new com.yy.hiyo.channel.component.profile.profilecard.channel.c(this)));
    L9:
        if (m.a(r6, 4) == false) goto L12;
        r0.add(K(R.drawable.icon_profile_card_tick_out, R.string.btn_profile_card_bottom_tick_out, new com.yy.hiyo.channel.component.profile.profilecard.channel.d(this)));
    L12:
        if (m.a(r6, 8) == false) goto L15;
        r0.add(K(R.drawable.icon_profile_card_tick_out, R.string.btn_channel_remove_member, new e(this)));
    L15:
        if (m.a(r6, 16) == false) goto L17;
        r0.add(J());
    L17:
        return r0;
    }

    private void W0() {
        if (r.o(new Object[]{this.v.getChannel(), this.v.getChannel().R2(), this.v.getChannel().x(), this.v.getChannel().x().U5(null)}) == false) goto L14;
        ChannelPluginData r0 = this.v.getChannel().R2().yf();
        ChannelInfo r1 = this.v.getChannel().x().U5(null).baseInfo;
        if (r.o(new Object[]{r0, r1}) == true) goto L7;
        return;
    L7:
        if (com.yy.hiyo.channel.module.endpage.utils.a.a.c(r0) == true) goto L9;
        return;
    L9:
        if ("radio".equals(r0.getId()) == false) goto L17;
        long r2 = this.t.b;
        if (r2 != r1.ownerUid) goto L18;
        com.yy.hiyo.channel.module.anchorlevel.a.a.a(r2, new d(this));
        return;
    L18:
        return;
    L17:
        return;
    }

    private void X0() {
        ChannelDetailInfo r0 = ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).tm(this.t.c).x().a1();
        if (r0 == null) goto L6;
        s0(this.t.b, r0.baseInfo);
        return;
    }

    private void Y0() {
        u0(this.b.b, S());
    }

    private void Z0(long r4) {
        ((com.yy.hiyo.channel.base.service.l) ServiceManagerProxy.d().U(com.yy.hiyo.channel.base.service.l.class)).Zy(r4, UserTagLocation.LOCATION_MINI_CARD.getLocation(), new c(this, r4));
    }

    private /* synthetic */ void a1(View r5) {
        l r6 = this.u;
        if (r6 != null) goto L5;
    L8:
        ChannelPluginData r7 = this.v.getChannel().R2().yf();
        com.yy.hiyo.channel.cbase.channelhiido.a.a.X1(this.b.c, r7.getPluginId());
        H();
        Bundle r8 = new Bundle();
        Message r0 = Message.obtain();
        r0.what = com.yy.framework.core.d.IM_ROOM_SHOW;
        v r1 = this.b;
        if (r1 == null) goto L11;
        r8.putLong("target_uid", r1.b);
    L11:
        r8.putInt("bundle_im_from", 14);
        r8.putInt("im_page_source", 11);
        r0.setData(r8);
        com.yy.framework.core.v.r().n(r0);
        return;
    L5:
        if (r6.r() == false) goto L8;
        ToastUtils.l(com.yy.base.g.b, R.string.tips_can_not_click_in_game);
    }

    private /* synthetic */ void b1(View r3) {
        if (this.u == null) goto L6;
        H();
        this.u.z3(this.t.b);
        return;
    }

    private /* synthetic */ void c1(View r5) {
        if (this.u == null) goto L9;
        H();
        if (this.t.b != com.yy.appbase.account.b.n()) goto L7;
        this.u.T8(this.t.b);
        return;
    L7:
        this.u.d4(this.t.b);
        return;
    }

    private /* synthetic */ void d1(View r3) {
        if (this.u == null) goto L6;
        H();
        this.u.F3(this.t.b);
        return;
    }

    private /* synthetic */ void e1(View r4) {
        if (this.u == null) goto L10;
        H();
        if (this.t.h.getRole() != 10) goto L7;
        boolean r5 = true;
    L8:
        this.u.Uc(this.t.b, r5);
        return;
    L7:
        r5 = false;
        goto L8
    }

    private void g1(String r3, String r4, int r5) {
        if (r5 != 0) goto L4;
        return;
    L4:
        this.c.j0(r3, r4);
        com.yy.hiyo.channel.module.anchorlevel.hiido.a.a.b(r5, 1, this.t.b);
    }

    @Override // com.yy.hiyo.channel.component.profile.profilecard.base.l
    protected void F0(UserInfoKS r4) {
        super.F0(r4);
        j0 r0 = this.c;
        if (r0 == null) goto L10;
        r0.A0(r4, ProfileCardStyle.NONE);
        j0 r5 = this.c;
        v r1 = this.b;
        if (r1.m == false) goto L7;
        int r2 = r1.o;
    L8:
        v r3 = this.b;
        r5.x0(r2, r3.i, r3.m);
        return;
    L7:
        r2 = r1.h.getRole();
        goto L8
    }

    @Override // com.yy.hiyo.channel.component.profile.profilecard.base.l
    protected void O() {
        R();
        if (this.b.b == com.yy.appbase.account.b.n()) goto L5;
        Q();
    L5:
        ((g0) ServiceManagerProxy.d().U(g0.class)).xs(this.b.b, new b(this));
        Z0(this.t.b);
        W0();
        X0();
        N();
        Y0();
    }

    @Override // com.yy.hiyo.channel.component.profile.profilecard.base.l
    protected com.yy.hiyo.channel.base.service.j S() {
        com.yy.hiyo.channel.cbase.context.c r0 = this.v;
        if (r0 == null) goto L7;
        return r0.getChannel();
    L7:
        return super.S();
    }

    protected void U0(List<HorFunctionListView.b> r5) {
        com.yy.hiyo.channel.component.profile.profilecard.widget.a r0 = new com.yy.hiyo.channel.component.profile.profilecard.widget.a(this.a);
        r0.setOnClickListener(new f(this));
        FrameLayout.LayoutParams r1 = new FrameLayout.LayoutParams(-1, w0.d(40.0f));
        r5.add(HorFunctionListView.b.b(this.a).c(r0, r1).a());
    }

    @Override // com.yy.hiyo.channel.component.profile.profilecard.base.p0
    public boolean b() {
        return false;
    }

    @Override // com.yy.hiyo.channel.component.profile.profilecard.base.p0
    public List<HorFunctionListView.b> e() {
        ArrayList r0 = new ArrayList(2);
        if (this.t.b == com.yy.appbase.account.b.n()) goto L5;
        U0(r0);
        this.m = new FollowView(this.a, true);
        Drawable r1 = x0.e(R.drawable.select_ffc102_bg);
        this.m.setFollowingBg(r1);
        this.m.setWidthMathParent(true);
        this.m.setFollowEachBg(this.a.getResources().getDrawable(R.drawable.bg_follow_no_base));
        this.m.setTextSize(13.0f);
        this.m.Cc();
        this.m.setClickInterceptor(new a(this));
        FrameLayout.LayoutParams r2 = new FrameLayout.LayoutParams(-1, w0.d(40.0f));
        r0.add(HorFunctionListView.b.b(this.a).c(this.m, r2).a());
    L5:
        return r0;
    }

    @Override // com.yy.hiyo.channel.component.profile.profilecard.base.p0
    public List<HorFunctionListView.b> f() {
        long r0 = this.t.b;
        long r2 = com.yy.appbase.account.b.n();
        int r4 = 0;
        com.yy.hiyo.channel.component.profile.profilecard.channel.a r1 = this.t;
        if (r0 != r2) goto L8;
        if (r1.s == false) goto L60;
        r4 = 18;
    L60:
        return V0(r4);
    L8:
        if (r1.j.getRole() <= this.t.h.getRole()) goto L60;
        com.yy.hiyo.channel.component.profile.profilecard.channel.a r3 = this.t;
        if (r3.s == false) goto L29;
        RoleSession r5 = r3.j;
        RolePermission r6 = RolePermission.MANAGE_SEAT;
        if (r5.hasPermission(r6) == false) goto L15;
        r4 = 2;
    L15:
        if (this.t.j.hasPermission(RolePermission.KICK_OUT_CHANNEL) == false) goto L21;
        if (this.t.h.getRole() != 1) goto L21;
        int r7 = r4 | 4;
    L19:
        r4 = r7;
    L26:
        if (this.t.j.hasPermission(r6) == false) goto L60;
        r4 = r4 | 16;
    L21:
        if (this.t.j.hasPermission(RolePermission.SET_ROLE) == false) goto L26;
        if (this.t.h.getRole() <= 1) goto L26;
        r7 = r4 | 8;
        goto L19
    L29:
        if (r3.r == false) goto L48;
        if (r3.g == false) goto L48;
        if (r3.j.hasPermission(RolePermission.MANAGE_SEAT) == false) goto L38;
        if (this.t.t == false) goto L38;
        r4 = 1;
    L38:
        if (this.t.j.hasPermission(RolePermission.KICK_OUT_CHANNEL) == false) goto L43;
        if (this.t.h.getRole() != 1) goto L43;
        r4 = r4 | 4;
    L43:
        if (this.t.j.hasPermission(RolePermission.SET_ROLE) == false) goto L60;
        if (this.t.h.getRole() <= 1) goto L60;
        r4 = r4 | 8;
    L48:
        if (r3.g == false) goto L60;
        if (r3.j.hasPermission(RolePermission.KICK_OUT_CHANNEL) == false) goto L55;
        if (this.t.h.getRole() != 1) goto L55;
        r4 = 4;
    L55:
        if (this.t.j.hasPermission(RolePermission.SET_ROLE) == false) goto L60;
        if (this.t.h.getRole() <= 1) goto L60;
        r4 = 8;
        goto L60
    }

    public void f1(l r1) {
        w0(r1);
        this.u = r1;
    }

    @Override // com.yy.hiyo.channel.component.profile.profilecard.base.p0
    public List<HorFunctionListView.b> g() {
        return Collections.emptyList();
    }

    @Override // com.yy.hiyo.channel.component.profile.profilecard.base.p0
    public boolean h() {
        com.yy.hiyo.channel.cbase.context.c r0 = this.v;
        if (r0 != null) goto L5;
    L12:
        return true;
    L5:
        if (r0.getChannel() == null) goto L12;
        if (((BottomPresenter) this.v.getPresenter(BottomPresenter.class)).vh() == false) goto L12;
        if (this.v.getChannel().t3().d4() > 1) goto L12;
        return false;
    }

    @Override // com.yy.hiyo.channel.component.profile.profilecard.base.p0
    public boolean j() {
        return false;
    }

    @Override // com.yy.hiyo.channel.component.profile.profilecard.base.l
    protected void k0() {
        super.k0();
        if (this.t.b != com.yy.appbase.account.b.n()) goto L5;
        com.yy.base.event.kvo.a.a(((com.yy.appbase.kvomodule.module.c) com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.c.class)).p0(), this, "onMyHeadFrameTypeUpdate");
    L5:
        FollowView r0 = this.m;
        if (r0 == null) goto L8;
        r0.jc(this.t.b);
    L8:
        com.yy.hiyo.channel.component.profile.profilecard.channel.a r1 = this.t;
        r0(r1.c, r1.b, this.v.getChannel());
        com.yy.hiyo.relation.base.a r2 = (com.yy.hiyo.relation.base.a) ServiceManagerProxy.c().U(com.yy.hiyo.relation.base.a.class);
        r2.lC(this.t.b, null, null);
        RelationNumInfo r3 = r2.Eq(this.t.b);
        this.w.d(r3);
    }

    @Override // com.yy.hiyo.channel.component.profile.profilecard.base.l
    protected void l0() {
        super.l0();
        if (this.t.b != com.yy.appbase.account.b.n()) goto L5;
        com.yy.base.event.kvo.a.h(((com.yy.appbase.kvomodule.module.c) com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.c.class)).p0(), this, "onMyHeadFrameTypeUpdate");
    L5:
        FollowView r0 = this.m;
        if (r0 == null) goto L8;
        r0.uc();
    L8:
        this.w.a();
        com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.d r1 = this.x;
        if (r1 == null) goto L11;
        r1.g();
    L11:
        this.y = null;
        this.z = null;
    }

    @KvoMethodAnnotation(name = "headFrameType", sourceClass = HeadFrameType.class)
    public void onMyHeadFrameTypeUpdate(com.yy.base.event.kvo.b r6) {
        if (this.t.b == com.yy.appbase.account.b.n()) goto L5;
        return;
    L5:
        C0((int) ((HeadFrameType) r6.t()).headFrameType);
    }

    @KvoMethodAnnotation(name = "fansNum", sourceClass = RelationNumInfo.class, thread = 1)
    public void updateFansNumber(com.yy.base.event.kvo.b r4) {
        RelationNumInfo r5 = (RelationNumInfo) r4.t();
        com.yy.base.featurelog.d.b("FTVoiceRoomFollow", "profile card fans number: %s", new Object[]{Long.valueOf(r5.getFansNum())});
        com.yy.hiyo.channel.component.profile.profilecard.widget.b r0 = this.p;
        if (r0 == null) goto L6;
        r0.r(r5.getFansNum());
        return;
    }

    @KvoMethodAnnotation(name = "followNum", sourceClass = RelationNumInfo.class, thread = 1)
    public void updateFollowNumber(com.yy.base.event.kvo.b r5) {
        long r0 = ((RelationNumInfo) r5.t()).getFollowNum();
        if (r0 >= 0) goto L5;
        r0 = 0;
    L5:
        com.yy.base.featurelog.d.b("FTVoiceRoomFollow", "profile card follow number: %s", new Object[]{Long.valueOf(r0)});
        com.yy.hiyo.channel.component.profile.profilecard.widget.b r6 = this.o;
        if (r6 == null) goto L9;
        r6.r(r0);
        return;
    }
}
