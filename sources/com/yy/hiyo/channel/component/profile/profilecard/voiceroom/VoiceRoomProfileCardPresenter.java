package com.yy.hiyo.channel.component.profile.profilecard.voiceroom;

import android.os.Bundle;
import android.os.Message;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import com.google.android.gms.location.LocationRequest;
import com.huawei.hms.framework.common.ContainerUtils;
import com.live.party.R;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.appbase.service.h0;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.h5;
import com.yy.appbase.unifyconfig.config.i2;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.a1;
import com.yy.base.utils.p1;
import com.yy.base.utils.t1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.bean.h1;
import com.yy.hiyo.channel.base.service.e0;
import com.yy.hiyo.channel.base.service.z0;
import com.yy.hiyo.channel.cbase.AbsChannelWindow;
import com.yy.hiyo.channel.cbase.channelhiido.RoomTrack;
import com.yy.hiyo.channel.cbase.module.radio.IRadioModulePresenter;
import com.yy.hiyo.channel.cbase.tools.IRevenueToolsModulePresenter;
import com.yy.hiyo.channel.component.invite.InvitePresenter;
import com.yy.hiyo.channel.component.profile.profilecard.base.ProfileCardPresenter;
import com.yy.hiyo.channel.component.seat.SeatPresenter;
import com.yy.hiyo.channel.component.seat.SeatTrack;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.multivideo.IMultiVideoPresenter;
import com.yy.hiyo.user.base.profilecard.OpenProfileFrom;
import com.yy.hiyo.wallet.base.revenue.gift.param.ShowGiftPanelParam;
import com.yy.webservice.WebEnvSettings;
import java.util.Collections;
import java.util.List;
import javax.annotation.Nonnull;

/* JADX INFO: loaded from: classes6.dex */
public class VoiceRoomProfileCardPresenter extends ProfileCardPresenter implements com.yy.hiyo.channel.component.profile.profilecard.voiceroom.a {

    class a implements z0 {
        final /* synthetic */ long a;
        final /* synthetic */ VoiceRoomProfileCardPresenter b;

        a(VoiceRoomProfileCardPresenter r1, long r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.channel.base.service.z0
        public void R(long r5) {
            if (r5 != 1) goto L5;
            ToastUtils.q(((com.yy.hiyo.channel.cbase.context.c) this.b.getMvpContext()).getContext(), x0.k(R.string.tips_channel_notice_no_permit), 0);
        L5:
            com.yy.base.logger.m.d("VoiceRoomProfileCardPresenter", "onMakeSit fail reason = " + r5, new Object[0]);
        }

        @Override // com.yy.hiyo.channel.base.service.z0
        public void onSuccess() {
            com.yy.base.logger.m.l("VoiceRoomProfileCardPresenter", "onMakeSit success uid = " + this.a, new Object[0]);
        }
    }

    class b implements z0 {
        final /* synthetic */ long a;
        final /* synthetic */ VoiceRoomProfileCardPresenter b;

        b(VoiceRoomProfileCardPresenter r1, long r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.channel.base.service.z0
        public void R(long r5) {
            if (r5 != 1) goto L5;
            ToastUtils.q(((com.yy.hiyo.channel.cbase.context.c) this.b.getMvpContext()).getContext(), x0.k(R.string.tips_channel_notice_no_permit), 0);
        L5:
            com.yy.base.logger.m.d("VoiceRoomProfileCardPresenter", "onMakeLeaveSeat fail reason = " + r5, new Object[0]);
        }

        @Override // com.yy.hiyo.channel.base.service.z0
        public void onSuccess() {
            com.yy.base.logger.m.l("VoiceRoomProfileCardPresenter", "onMakeLeaveSeat success uid = " + this.a, new Object[0]);
        }
    }

    class c implements z0 {
        final /* synthetic */ long a;
        final /* synthetic */ VoiceRoomProfileCardPresenter b;

        c(VoiceRoomProfileCardPresenter r1, long r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.channel.base.service.z0
        public void R(long r5) {
            if (r5 != 1) goto L5;
            ToastUtils.q(((com.yy.hiyo.channel.cbase.context.c) this.b.getMvpContext()).getContext(), x0.k(R.string.tips_channel_notice_no_permit), 0);
        L5:
            com.yy.base.logger.m.d("VoiceRoomProfileCardPresenter", "onMakeLeaveAndLockSeat makeStandUp fail reason = " + r5, new Object[0]);
        }

        @Override // com.yy.hiyo.channel.base.service.z0
        public void onSuccess() {
            com.yy.base.logger.m.l("VoiceRoomProfileCardPresenter", "onMakeLeaveAndLockSeat makeStandUp success uid = " + this.a, new Object[0]);
        }
    }

    class d implements z0 {
        final /* synthetic */ long a;
        final /* synthetic */ VoiceRoomProfileCardPresenter b;

        d(VoiceRoomProfileCardPresenter r1, long r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.channel.base.service.z0
        public void R(long r5) {
            if (r5 != 1) goto L5;
            ToastUtils.q(((com.yy.hiyo.channel.cbase.context.c) this.b.getMvpContext()).getContext(), x0.k(R.string.tips_channel_notice_no_permit), 0);
        L5:
            com.yy.base.logger.m.d("VoiceRoomProfileCardPresenter", "onMakeLeaveAndLockSeat lockSeat fail reason = " + r5, new Object[0]);
        }

        @Override // com.yy.hiyo.channel.base.service.z0
        public void onSuccess() {
            com.yy.base.logger.m.l("VoiceRoomProfileCardPresenter", "onMakeLeaveAndLockSeat lockSeat success uid = " + this.a, new Object[0]);
        }
    }

    class e implements com.yy.appbase.service.callback.a0 {
        final /* synthetic */ String a;
        final /* synthetic */ boolean b;
        final /* synthetic */ com.yy.appbase.ui.webview.a c;
        final /* synthetic */ int d;
        final /* synthetic */ VoiceRoomProfileCardPresenter f;

        e(VoiceRoomProfileCardPresenter r1, String r2, boolean r3, com.yy.appbase.ui.webview.a r4, int r5) {
            this.f = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
        }

        @Override // com.yy.appbase.service.callback.a0
        public void a(int r1, String r2, String r3) {
        }

        @Override // com.yy.appbase.service.callback.a0
        public void b(int r6, List<UserInfoKS> r7) {
            if (com.yy.base.utils.r.f(r7) == false) goto L5;
            return;
        L5:
            UserInfoKS r8 = r7.get(0);
            StringBuilder r0 = new StringBuilder();
            r0.append(this.a);
            if (this.a.contains("?") == false) goto L8;
            r0.append(ContainerUtils.FIELD_DELIMITER);
        L9:
            r0.append(UriProvider.e());
            r0.append(p1.p("&uid=%d", new Object[]{Long.valueOf(r8.uid)}));
            r0.append(p1.p("&userName=%s", new Object[]{t1.c(r8.nick)}));
            if (this.b == false) goto L12;
            r0.append(p1.p("&type=%s", new Object[]{"contribution"}));
        L12:
            String r9 = r0.toString();
            this.c.X();
            this.c.Y(r9, a1.f().m(), this.d);
            AbsChannelWindow r10 = this.f.ef();
            if (r10 == null) goto L16;
            r10.getPanelLayer().xc(this.c, true);
            return;
        L16:
            return;
        L8:
            r0.append("?");
            goto L9
        }

        @Override // com.yy.appbase.service.callback.a0
        public int id() {
            return 0;
        }
    }

    public VoiceRoomProfileCardPresenter() {
    }

    public static /* synthetic */ void Df(VoiceRoomProfileCardPresenter r0, long r1, OpenProfileFrom r3, Long r4) {
        r0.Tf(r1, r3, r4);
    }

    public static /* synthetic */ void Ef(VoiceRoomProfileCardPresenter r0, OpenProfileFrom r1, long r2, com.duowan.hiyo.dress.base.bean.j r4) {
        r0.Sf(r1, r2, r4);
    }

    public static /* synthetic */ void Ff(VoiceRoomProfileCardPresenter r0, long r1) {
        r0.Pf(r1);
    }

    public static /* synthetic */ void Gf(VoiceRoomProfileCardPresenter r0) {
        r0.Nf();
    }

    public static /* synthetic */ void Hf(VoiceRoomProfileCardPresenter r0, long r1, boolean r3) {
        r0.Rf(r1, r3);
    }

    public static /* synthetic */ void If(VoiceRoomProfileCardPresenter r0, long r1) {
        r0.Qf(r1);
    }

    public static /* synthetic */ void Jf(VoiceRoomProfileCardPresenter r0, long r1) {
        r0.Of(r1);
    }

    private void Mf(long r11, boolean r13) {
        FragmentActivity r0 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext();
        i2 r1 = (i2) UnifyConfig.INSTANCE.getConfigData(BssCode.CHARM_VALUE_JUMP);
        if (r1 != null) goto L5;
        return;
    L5:
        if (r1.a() == null) goto L24;
        float r2 = r1.a().a();
        if (r1.a().c() == false) goto L14;
        if (r2 <= 0.0f) goto L14;
        if (r2 > 1.0f) goto L14;
        int r3 = (int) (w0.g(r0) * r2);
        com.yy.appbase.ui.webview.a r4 = new com.yy.appbase.ui.webview.a(r0);
    L16:
        int r9 = r3;
        com.yy.appbase.ui.webview.a r8 = r4;
    L18:
        String r6 = r1.a().b();
        if (com.yy.base.utils.r.e(r6) == false) goto L21;
        return;
    L21:
        ((com.yy.appbase.kvomodule.module.c) com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.c.class)).p(r11, new e(this, r6, r13, r8, r9));
        return;
    L14:
        if (r2 <= 0.0f) goto L17;
        r3 = w0.d(r2);
        r4 = new com.yy.appbase.ui.webview.a(r0);
        goto L16
    L17:
        r8 = new com.yy.appbase.ui.webview.a(r0);
        r9 = 0;
        goto L18
    }

    private /* synthetic */ void Nf() {
        if (isDestroyed() == false) goto L5;
        return;
    L5:
        ((SeatPresenter) getPresenter(SeatPresenter.class)).pg(null);
        SeatTrack.INSTANCE.downVoiceClick(getChannel().e(), "3");
    }

    private /* synthetic */ void Of(long r5) {
        if (isDestroyed() == false) goto L5;
        return;
    L5:
        int r0 = getChannel().T2().Eb(r5);
        if (getChannel().T2().mg(r0) == false) goto L8;
        getChannel().T2().f2(r5, new c(this, r5));
    L9:
        SeatTrack.INSTANCE.onHostClickLeaveAndLock(getChannel().e(), getChannel().R2().yf().getPluginId());
        return;
    L8:
        getChannel().T2().F2(true, r0, new d(this, r5));
        goto L9
    }

    private /* synthetic */ void Pf(long r3) {
        if (isDestroyed() == false) goto L5;
        return;
    L5:
        getChannel().T2().f2(r3, new b(this, r3));
        SeatTrack.INSTANCE.downVoiceClick(getChannel().e(), "1");
    }

    private /* synthetic */ void Qf(long r4) {
        if (isDestroyed() == false) goto L5;
        return;
    L5:
        getChannel().T2().Z1(-1, r4, new a(this, r4));
        if (getChannel() != null) goto L8;
    L12:
        String r5 = "";
    L13:
        SeatTrack.INSTANCE.upVoiceClick(getChannel().e(), "1", r5);
        return;
    L8:
        if (getChannel().v() == null) goto L12;
        h1 r6 = (h1) getChannel().v().getExtra("from_recommend_info", null);
        if (r6 == null) goto L12;
        r5 = r6.a();
        goto L13
    }

    private /* synthetic */ void Rf(long r3, boolean r5) {
        if (isDestroyed() == false) goto L5;
        return;
    L5:
        ((InvitePresenter) getPresenter(InvitePresenter.class)).j();
        ShowGiftPanelParam r0 = new ShowGiftPanelParam(2);
        r0.setSelectedUid(Collections.singletonList(Long.valueOf(r3)));
        r0.setGiftCarouselAnim(r5);
        ((IRevenueToolsModulePresenter) getPresenter(IRevenueToolsModulePresenter.class)).zf(r0);
    }

    private /* synthetic */ void Sf(OpenProfileFrom r10, long r11, com.duowan.hiyo.dress.base.bean.j r13) {
        if (r13 != null) goto L4;
        return;
    L4:
        if (r13.a().size() <= 0) goto L8;
        long r0 = r13.a().get(0).a().getIdKey().b();
        com.yy.hiyo.channel.component.profile.profilecard.helper.b.a.m(getChannel(), r10, r11, true, String.valueOf(r0));
        return;
    }

    private /* synthetic */ void Tf(final long r9, final OpenProfileFrom r11, Long r12) {
        boolean r0 = com.yy.appbase.extensions.f.h(((g0) ServiceManagerProxy.getService(g0.class)).u3(r9));
        if (r12.longValue() == 0) goto L6;
        if (r0 == false) goto L6;
        ((com.duowan.hiyo.dress.base.b) ServiceManagerProxy.getService(com.duowan.hiyo.dress.base.b.class)).ht(r9, new y(this, r11, r9));
        return;
    L6:
        com.yy.hiyo.channel.component.profile.profilecard.helper.b.a.m(getChannel(), r11, r9, false, "0");
    }

    @Override // com.yy.hiyo.channel.component.profile.profilecard.base.ProfileCardPresenter
    public void Cf(final long r14, boolean r16, @Nonnull final OpenProfileFrom r17, @Nullable Boolean r18, @Nullable String r19, @Nullable Long r20) {
        String r1 = r19;
        if (isDestroyed() == false) goto L5;
        return;
    L5:
        com.yy.hiyo.channel.component.profile.profilecard.voiceroom.e r3 = Kf(r14, r17);
        r3.g = r16;
        if (r1 != null) goto L9;
        r1 = "";
    L9:
        r3.e = r1;
        if (r20 == null) goto L12;
        r3.f = r20.longValue();
    L14:
        if (getChannel().t3().K() == 0) goto L16;
        long r4 = getChannel().t3().K();
    L18:
        if (r14 == r4) goto L20;
    L25:
        w r2 = new w(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext(), r3, getChannel());
        r2.e2(this);
        r2.y0(qf());
        r2.x0(this);
        r2.z0();
        if (r18 == null) goto L35;
        if (r18.booleanValue() == true) goto L30;
    L32:
        boolean r5 = false;
    L33:
        r2.f2(r5);
        goto L35
    L30:
        if (r14 == com.yy.appbase.account.b.n()) goto L32;
        r5 = true;
    L35:
        if (getChannel().t3().d4() != 15) goto L39;
        String r6 = "1";
    L37:
        String r7 = r6;
        RoomTrack r8 = RoomTrack.INSTANCE;
        String r9 = e();
        if (r14 != com.yy.appbase.account.b.n()) goto L45;
        boolean r10 = true;
    L46:
        boolean r11 = r10;
        r8.pictureClick(r9, r7, r11, Lf(r17.getValue()), getChannel().R2().yf().isVideoMode(), r14);
        if (14 != getChannel().R2().yf().mode) goto L49;
        com.yy.hiyo.channel.component.profile.profilecard.helper.b.a.l(getChannel(), r17, r14, com.yy.hiyo.channel.cbase.channelhiido.f.a.k());
        return;
    L49:
        ((com.duowan.hiyo.soloshow.base.e) ServiceManagerProxy.getService(com.duowan.hiyo.soloshow.base.e.class)).UN(r14, new x(this, r14, r17));
        return;
    L45:
        r10 = false;
        goto L46
    L39:
        if (getChannel().T2().Fa(r14) == false) goto L41;
        r6 = "2";
        goto L37
    L41:
        r6 = "3";
        goto L37
    L20:
        if (14 != getChannel().R2().yf().mode) goto L25;
        r3.y = false;
        if (((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).Eb(IRadioModulePresenter.class) == false) goto L24;
        r3.y = ((IRadioModulePresenter) getPresenter(IRadioModulePresenter.class)).qf();
    L24:
        r3.z = r4;
        goto L25
    L16:
        r4 = getChannel().getOwnerUid();
        goto L18
    L12:
        r3.f = 0;
        goto L14
    }

    @Override // com.yy.hiyo.channel.component.profile.profilecard.voiceroom.a
    public void H0(com.yy.hiyo.channel.cbase.tools.f r2) {
        if (isDestroyed() == false) goto L5;
        return;
    L5:
        ((IRevenueToolsModulePresenter) getPresenter(IRevenueToolsModulePresenter.class)).H0(r2);
    }

    protected com.yy.hiyo.channel.component.profile.profilecard.voiceroom.e Kf(long r9, OpenProfileFrom r11) {
        e0 r0 = getChannel();
        com.yy.hiyo.channel.component.profile.profilecard.voiceroom.e r1 = new com.yy.hiyo.channel.component.profile.profilecard.voiceroom.e();
        r1.a = r11;
        r1.b = r9;
        r1.d = B();
        r1.c = r0.e();
        r1.l = r0.v().entry;
        r1.p = r0.v().extra;
        if (com.yy.base.utils.r.e(r0.v().postId) == false) goto L5;
    L7:
        r1.r = r0.T2().Fa(r9);
        r1.s = r0.T2().g6().isInOtherSeat(r9);
        r1.t = r0.T2().Eb(r9);
        r1.u = r0.T2().X1(r9);
        r1.j = r0.p3().y8(com.yy.appbase.account.b.n());
        r1.h = r0.p3().y8(r9);
        r1.o = r0.t3().H1(r9);
        r1.m = r0.t3().ig(r9);
        r1.n = r0.t3().N();
        r1.q = r0.x().U5(null).baseInfo.source;
        int r12 = r0.x().U5(null).baseInfo.version;
        int r3 = r1.h.getRole();
        boolean r6 = true;
        if (r12 != 1) goto L18;
        if (r3 == 15) goto L18;
        if (r3 == 10) goto L18;
        if (2 != r0.x().U5(null).baseInfo.type) goto L18;
        String r13 = r0.x().U5(null).baseInfo.pid;
        com.yy.hiyo.channel.base.service.j r14 = ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.d().U(com.yy.hiyo.channel.base.l.class)).tm(r13);
        if (r14 == null) goto L16;
        r3 = r14.t3().H1(r9);
        r14.t3().f7();
        goto L18
    L16:
        r3 = 1;
    L18:
        if (r3 == 10) goto L24;
        if (r3 == 15) goto L24;
        if (r3 == 5) goto L24;
        boolean r10 = false;
    L25:
        r1.i = r10;
        com.yy.hiyo.channel.component.profile.profilecard.base.r r15 = this.h;
        if (r15 != null) goto L28;
    L31:
        boolean r16 = true;
    L32:
        r1.w = r16;
        com.yy.hiyo.channel.component.profile.profilecard.base.r r17 = this.h;
        if (r17 != null) goto L35;
    L38:
        boolean r18 = true;
    L39:
        r1.v = r18;
        com.yy.hiyo.channel.component.profile.profilecard.base.r r19 = this.h;
        if (r19 != null) goto L42;
    L44:
        r6 = false;
    L45:
        r1.x = r6;
        return r1;
    L42:
        if (r19.r9() == false) goto L44;
    L35:
        if (r17.Tc() == true) goto L38;
        r18 = false;
        goto L39
    L28:
        if (r15.k9() == true) goto L31;
        r16 = false;
    L24:
        r10 = true;
        goto L25
    L5:
        if (r9 != r0.v().matchedUid) goto L7;
        r1.p.put("post_id", r0.v().postId);
        r1.p.put("post_token", r0.v().postToken);
        r1.p.put("post_page_source", r0.v().postPageSource);
        r1.p.put("post_creator_id", Long.valueOf(r0.v().matchedUid));
        goto L7
    }

    protected String Lf(int r2) {
        if (r2 != OpenProfileFrom.FROM_SEAT.getValue()) goto L7;
        return "1";
    L7:
        if (r2 != OpenProfileFrom.FROM_MICUP.getValue()) goto L10;
        return "2";
    L10:
        return "9";
    }

    @Override // com.yy.hiyo.channel.component.profile.profilecard.voiceroom.a
    public Boolean O5() {
        if (((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getChannel().R2().yf().getMode() != 14) goto L5;
    L8:
        boolean r0 = true;
    L10:
        return Boolean.valueOf(r0);
    L5:
        if (((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getChannel().R2().yf().getMode() == 15) goto L8;
        r0 = false;
        goto L10
    }

    @Override // com.yy.hiyo.channel.component.profile.profilecard.voiceroom.a
    public void Y(final long r2) {
        new c0(this, r2).a();
    }

    @Override // com.yy.hiyo.channel.component.profile.profilecard.voiceroom.a
    public void Z0(com.yy.hiyo.channel.cbase.tools.f r2) {
        if (isDestroyed() == false) goto L5;
        return;
    L5:
        ((IRevenueToolsModulePresenter) getPresenter(IRevenueToolsModulePresenter.class)).Z0(r2);
    }

    @Override // com.yy.hiyo.channel.component.profile.profilecard.voiceroom.a
    public void Zd(long r1) {
        new z(this).a();
    }

    @Override // com.yy.hiyo.channel.component.profile.profilecard.voiceroom.a
    public void c8(final long r2) {
        new b0(this, r2).a();
    }

    @Override // com.yy.hiyo.channel.component.profile.profilecard.voiceroom.a
    public void id(long r2) {
        if (isDestroyed() == false) goto L5;
        return;
    L5:
        Mf(r2, true);
        RoomTrack.INSTANCE.reportRichPeopleClick();
        com.yy.hiyo.channel.component.profile.profilecard.helper.b.a.g(getChannel());
    }

    @Override // com.yy.hiyo.channel.component.profile.profilecard.base.ProfileCardPresenter, com.yy.hiyo.channel.component.profile.profilecard.base.p
    public void l8(long r10, boolean r12) {
        int r3 = getChannel().T2().Eb(r10);
        if (((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).Eb(IMultiVideoPresenter.class) == false) goto L10;
        IMultiVideoPresenter r2 = (IMultiVideoPresenter) getPresenter(IMultiVideoPresenter.class);
        if (r10 != com.yy.appbase.account.b.n()) goto L7;
        boolean r7 = true;
    L8:
        r2.Cf(r3, r10, r12, r7, null);
        return;
    L7:
        r7 = false;
        goto L8
    }

    @Override // com.yy.hiyo.channel.component.profile.profilecard.voiceroom.a
    public void p9(long r2) {
        if (isDestroyed() == false) goto L5;
        return;
    L5:
        Mf(r2, false);
        RoomTrack.INSTANCE.reportCharmValueClick(getChannel().e());
        com.yy.hiyo.channel.component.profile.profilecard.helper.b.a.f(getChannel());
    }

    @Override // com.yy.hiyo.channel.component.profile.profilecard.voiceroom.a
    public void q4(long r3) {
        if (isDestroyed() == false) goto L5;
        return;
    L5:
        Message r4 = Message.obtain();
        Bundle r5 = new Bundle();
        r5.putInt("fromType", LocationRequest.PRIORITY_LOW_POWER);
        r4.setData(r5);
        r4.what = com.yy.appbase.a.f;
        com.yy.hiyo.wallet.base.pay.bean.e r6 = new com.yy.hiyo.wallet.base.pay.bean.e();
        r6.a(true);
        r4.obj = r6;
        com.yy.framework.core.v.r().v(r4);
    }

    @Override // com.yy.hiyo.channel.component.profile.profilecard.voiceroom.a
    public void v2(final long r2, final boolean r4) {
        new d0(this, r2, r4).a();
        com.yy.hiyo.channel.component.profile.profilecard.helper.b.a.h(getChannel());
    }

    @Override // com.yy.hiyo.channel.component.profile.profilecard.base.ProfileCardPresenter, com.yy.hiyo.channel.component.profile.profilecard.base.p
    public void v5(long r1) {
        if (((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).Eb(IMultiVideoPresenter.class) == false) goto L6;
        ((IMultiVideoPresenter) getPresenter(IMultiVideoPresenter.class)).Ef();
        return;
    }

    @Override // com.yy.hiyo.channel.component.profile.profilecard.voiceroom.a
    public void va(final long r2) {
        new a0(this, r2).a();
    }

    @Override // com.yy.hiyo.channel.component.profile.profilecard.voiceroom.a
    public void x8(long r8) {
        if (isDestroyed() == false) goto L5;
        return;
    L5:
        h5 r0 = (h5) UnifyConfig.INSTANCE.getConfigData(BssCode.GROWTH_BUSINESS);
        boolean r1 = false;
        if (r0 != null) goto L8;
    L17:
        RoomTrack r2 = RoomTrack.INSTANCE;
        if (com.yy.appbase.account.b.n() != r8) goto L20;
        r1 = true;
    L20:
        r2.reportProfileCardPayLevelClick(r1);
        return;
    L8:
        if (p1.G(r0.a().v().a()) == false) goto L17;
        String r3 = r0.a().v().a();
        StringBuilder r4 = new StringBuilder(r3);
        if (com.yy.appbase.account.b.n() == r8) goto L13;
        r4.append("#/intro");
    L13:
        if (r3.contains("?") == false) goto L15;
        r4.append(ContainerUtils.FIELD_DELIMITER);
    L16:
        r4.append(UriProvider.e());
        r4.append(p1.p("&uid=%d", new Object[]{Long.valueOf(r8)}));
        String r5 = r4.toString();
        WebEnvSettings r6 = new WebEnvSettings();
        r6.url = r5;
        r6.isFullScreen = false;
        r6.isShowBackBtn = true;
        r6.webViewBackgroundColor = -1;
        r6.usePageTitle = true;
        ((h0) ServiceManagerProxy.d().U(h0.class)).loadUrl(r6);
        goto L17
    L15:
        r4.append("?");
        goto L16
    }
}
