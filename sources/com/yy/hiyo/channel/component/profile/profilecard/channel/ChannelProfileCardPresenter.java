package com.yy.hiyo.channel.component.profile.profilecard.channel;

import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.appbase.ui.dialog.k0;
import com.yy.appbase.ui.dialog.l0;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.r;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.rolepermission.RoleSession;
import com.yy.hiyo.channel.base.service.z0;
import com.yy.hiyo.channel.cbase.channelhiido.RoomTrack;
import com.yy.hiyo.channel.component.profile.profilecard.base.ProfileCardPresenter;
import com.yy.hiyo.channel.component.seat.SeatPresenter;
import com.yy.hiyo.channel.plugins.general.innerpresenter.GameOpenChannelPresenter;
import com.yy.hiyo.user.base.profilecard.OpenProfileFrom;
import javax.annotation.Nonnull;

/* JADX INFO: loaded from: classes6.dex */
public class ChannelProfileCardPresenter extends ProfileCardPresenter implements l {
    protected com.yy.framework.core.ui.dialog.frame.h i;

    class a implements z0 {
        final /* synthetic */ long a;
        final /* synthetic */ ChannelProfileCardPresenter b;

        a(ChannelProfileCardPresenter r1, long r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.channel.base.service.z0
        public void R(long r5) {
            if (r5 != 1) goto L5;
            ToastUtils.q(((com.yy.hiyo.channel.cbase.context.c) this.b.getMvpContext()).getContext(), x0.k(R.string.tips_channel_notice_no_permit), 0);
        L5:
            com.yy.base.logger.m.d("ChannelProfileCardPresenter", "onMakeJoinVoiceCall fail uid = " + this.a, new Object[0]);
        }

        @Override // com.yy.hiyo.channel.base.service.z0
        public void onSuccess() {
            com.yy.base.logger.m.l("ChannelProfileCardPresenter", "onMakeJoinVoiceCall success uid = " + this.a, new Object[0]);
        }
    }

    class b implements l0 {
        final /* synthetic */ ChannelProfileCardPresenter a;

        b(ChannelProfileCardPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.ui.dialog.l0
        public void onOk() {
            this.a.i.a();
        }
    }

    class c implements z0 {
        final /* synthetic */ long a;
        final /* synthetic */ ChannelProfileCardPresenter b;

        c(ChannelProfileCardPresenter r1, long r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.channel.base.service.z0
        public void R(long r5) {
            if (r5 != 1) goto L5;
            ToastUtils.q(((com.yy.hiyo.channel.cbase.context.c) this.b.getMvpContext()).getContext(), x0.k(R.string.tips_channel_notice_no_permit), 0);
        L5:
            com.yy.base.logger.m.d("ChannelProfileCardPresenter", "onMakeLeaveVoiceCall fail uid = " + this.a, new Object[0]);
        }

        @Override // com.yy.hiyo.channel.base.service.z0
        public void onSuccess() {
            com.yy.base.logger.m.l("ChannelProfileCardPresenter", "onMakeLeaveVoiceCall success uid = " + this.a, new Object[0]);
        }
    }

    public ChannelProfileCardPresenter() {
    }

    public static /* synthetic */ void Df(ChannelProfileCardPresenter r0, long r1) {
        r0.Lf(r1);
    }

    public static /* synthetic */ void Ef(ChannelProfileCardPresenter r0, long r1) {
        r0.Mf(r1);
    }

    public static /* synthetic */ void Ff(ChannelProfileCardPresenter r0, Object r1) {
        r0.Jf(r1);
    }

    public static /* synthetic */ void Gf(ChannelProfileCardPresenter r0) {
        r0.Kf();
    }

    private com.yy.hiyo.channel.component.profile.profilecard.channel.a Hf(long r5, OpenProfileFrom r7) {
        com.yy.hiyo.channel.component.profile.profilecard.channel.a r0 = new com.yy.hiyo.channel.component.profile.profilecard.channel.a();
        r0.a = r7;
        r0.b = r5;
        r0.d = B();
        r0.c = getChannel().e();
        EnterParam r8 = getChannel().v();
        if (r8 == null) goto L9;
        r0.l = r8.entry;
        r0.p = r8.extra;
        if (r.e(r8.postId) == true) goto L9;
        if (r5 != r8.matchedUid) goto L9;
        r0.p.put("post_id", r8.postId);
        r0.p.put("post_token", r8.postToken);
        r0.p.put("post_page_source", r8.postPageSource);
        r0.p.put("post_creator_id", Long.valueOf(r8.matchedUid));
    L9:
        r0.s = getChannel().T2().Fa(r5);
        r0.r = getChannel().T2().T9();
        r0.j = getChannel().p3().y8(com.yy.appbase.account.b.n());
        r0.h = getChannel().p3().y8(r5);
        boolean r6 = true;
        r0.t = !getChannel().T2().ea();
        RoleSession r9 = r0.h;
        if (r9 == null) goto L20;
        int r10 = r9.getRole();
        if (r10 != 10) goto L14;
    L19:
        r0.i = r6;
        goto L20
    L14:
        if (r10 == 15) goto L19;
        if (r10 == 5) goto L19;
        r6 = false;
    L20:
        return r0;
    }

    private String If(int r2) {
        if (r2 != OpenProfileFrom.FROM_SEAT.getValue()) goto L7;
        return "1";
    L7:
        if (r2 != OpenProfileFrom.FROM_MICUP.getValue()) goto L10;
        return "2";
    L10:
        return "9";
    }

    private /* synthetic */ void Jf(Object r3) {
        if (getChannel().s3().c4() == false) goto L6;
        com.yy.hiyo.channel.cbase.channelhiido.a.a.w5(getChannel().e(), true);
        return;
    }

    private /* synthetic */ void Kf() {
        if (isDestroyed() == false) goto L5;
        return;
    L5:
        ((SeatPresenter) getPresenter(SeatPresenter.class)).pg(new k(this));
    }

    private /* synthetic */ void Lf(long r4) {
        if (isDestroyed() == false) goto L6;
        return;
    L6:
        if ("base".equals(getChannel().R2().yf().getPluginId()) == true) goto L8;
    L11:
        getChannel().T2().Z1(-1, r4, new a(this, r4));
        return;
    L8:
        if (getChannel().T2().Af().size() < 5) goto L11;
        Nf();
    }

    private /* synthetic */ void Mf(long r3) {
        if (isDestroyed() == false) goto L5;
        return;
    L5:
        getChannel().T2().f2(r3, new c(this, r3));
    }

    private void Nf() {
        if (this.i != null) goto L5;
        this.i = new com.yy.framework.core.ui.dialog.frame.h(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext());
    L5:
        this.i.a();
        k0 r0 = new k0(x0.k(R.string.tip_full_in_seat), true, new b(this), false);
        r0.f(false);
        r0.e(x0.k(R.string.tip_full_in_seat_ok));
        this.i.x(r0);
    }

    @Override // com.yy.hiyo.channel.component.profile.profilecard.base.ProfileCardPresenter
    public void Cf(long r9, boolean r11, @Nonnull OpenProfileFrom r12, @Nullable Boolean r13, @Nullable String r14, @Nullable Long r15) {
        if (isDestroyed() == false) goto L5;
        return;
    L5:
        com.yy.hiyo.channel.component.profile.profilecard.channel.a r16 = Hf(r9, r12);
        r16.g = r11;
        g r17 = new g((com.yy.hiyo.channel.cbase.context.c) getMvpContext(), r16);
        r17.f1(this);
        r17.y0(qf());
        r17.x0(this);
        r17.z0();
        if (getChannel().t3().d4() != 15) goto L10;
        String r18 = "1";
    L8:
        String r2 = r18;
        RoomTrack r0 = RoomTrack.INSTANCE;
        String r1 = e();
        if (r9 != com.yy.appbase.account.b.n()) goto L16;
        boolean r3 = true;
    L17:
        r0.pictureClick(r1, r2, r3, If(r12.getValue()), getChannel().R2().yf().isVideoMode(), r9);
        com.yy.hiyo.channel.component.profile.profilecard.helper.b.a.k(getChannel(), r12, r9);
        return;
    L16:
        r3 = false;
        goto L17
    L10:
        if (getChannel().T2().Fa(r9) == false) goto L12;
        r18 = "2";
        goto L8
    L12:
        r18 = "3";
        goto L8
    }

    @Override // com.yy.hiyo.channel.component.profile.profilecard.channel.l
    public void T8(long r1) {
        new h(this).a();
    }

    @Override // com.yy.hiyo.channel.component.profile.profilecard.channel.l
    public void d4(final long r2) {
        new j(this, r2).a();
    }

    @Override // com.yy.hiyo.channel.component.profile.profilecard.base.ProfileCardPresenter, com.yy.hiyo.channel.component.profile.profilecard.base.p
    public boolean r() {
        if (((GameOpenChannelPresenter) getPresenter(GameOpenChannelPresenter.class)).jf() == false) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // com.yy.hiyo.channel.component.profile.profilecard.channel.l
    public void z3(final long r2) {
        new i(this, r2).a();
    }
}
