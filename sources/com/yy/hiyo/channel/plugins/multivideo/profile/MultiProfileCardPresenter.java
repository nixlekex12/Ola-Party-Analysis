package com.yy.hiyo.channel.plugins.multivideo.profile;

import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.appbase.ui.dialog.f0;
import com.yy.appbase.ui.dialog.g0;
import com.yy.appbase.ui.dialog.h0;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.cbase.channelhiido.RoomTrack;
import com.yy.hiyo.channel.cbase.channelhiido.f;
import com.yy.hiyo.channel.cbase.context.c;
import com.yy.hiyo.channel.component.profile.profilecard.voiceroom.VoiceRoomProfileCardPresenter;
import com.yy.hiyo.channel.component.profile.profilecard.voiceroom.e;
import com.yy.hiyo.channel.plugins.multivideo.MultiVideoPresenter;
import com.yy.hiyo.user.base.profilecard.OpenProfileFrom;
import javax.annotation.Nonnull;

/* JADX INFO: loaded from: classes7.dex */
public class MultiProfileCardPresenter extends VoiceRoomProfileCardPresenter {

    class a implements h0 {
        final /* synthetic */ long a;
        final /* synthetic */ MultiProfileCardPresenter b;

        a(MultiProfileCardPresenter r1, long r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onCancel() {
            ((c) this.b.getMvpContext()).getDialogLinkManager().a();
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onClose() {
            g0.a(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onDismiss() {
            g0.b(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onOk() {
            MultiProfileCardPresenter.Uf(this.b, this.a);
            ((c) this.b.getMvpContext()).getDialogLinkManager().a();
        }
    }

    class b implements h0 {
        final /* synthetic */ long a;
        final /* synthetic */ MultiProfileCardPresenter b;

        b(MultiProfileCardPresenter r1, long r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onCancel() {
            ((c) this.b.getMvpContext()).getDialogLinkManager().a();
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onClose() {
            g0.a(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onDismiss() {
            g0.b(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onOk() {
            MultiProfileCardPresenter.Vf(this.b, this.a);
            ((c) this.b.getMvpContext()).getDialogLinkManager().a();
        }
    }

    public MultiProfileCardPresenter() {
    }

    static /* synthetic */ void Uf(MultiProfileCardPresenter r0, long r1) {
        super.Zd(r1);
    }

    static /* synthetic */ void Vf(MultiProfileCardPresenter r0, long r1) {
        super.Y(r1);
    }

    @Override // com.yy.hiyo.channel.component.profile.profilecard.voiceroom.VoiceRoomProfileCardPresenter, com.yy.hiyo.channel.component.profile.profilecard.base.ProfileCardPresenter
    public void Cf(long r9, boolean r11, @Nonnull OpenProfileFrom r12, @Nullable Boolean r13, @Nullable String r14, @Nullable Long r15) {
        if (isDestroyed() == false) goto L5;
        return;
    L5:
        e r16 = Kf(r9, r12);
        r16.g = r11;
        com.yy.hiyo.channel.plugins.multivideo.profile.a r17 = new com.yy.hiyo.channel.plugins.multivideo.profile.a(((c) getMvpContext()).getContext(), r16, getChannel());
        r17.e2(this);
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
        r0.pictureClick(r1, r2, r3, Lf(r12.getValue()), getChannel().R2().yf().isVideoMode(), r9);
        if (14 != getChannel().R2().yf().mode) goto L20;
        com.yy.hiyo.channel.component.profile.profilecard.helper.b.a.l(getChannel(), r12, r9, f.a.k());
        return;
    L20:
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

    @Override // com.yy.hiyo.channel.component.profile.profilecard.base.ProfileCardPresenter, com.yy.hiyo.channel.component.profile.profilecard.base.p
    public void Nc(long r4, boolean r6) {
        super.Nc(r4, r6);
        if (r4 != com.yy.appbase.account.b.n()) goto L5;
        com.yy.hiyo.channel.cbase.channelhiido.c.a.H(r6);
        return;
    L5:
        if (r6 == true) goto L9;
        com.yy.hiyo.channel.cbase.channelhiido.c.a.t();
        return;
    }

    @Override // com.yy.hiyo.channel.component.profile.profilecard.voiceroom.VoiceRoomProfileCardPresenter, com.yy.hiyo.channel.component.profile.profilecard.voiceroom.a
    public void Y(long r9) {
        f0 r7 = new f0(x0.k(R.string.tips_kick_off_seat_sure), x0.k(R.string.dialog_btn_yes), x0.k(R.string.dialog_btn_no), true, true, new b(this, r9));
        ((c) getMvpContext()).getDialogLinkManager().x(r7);
        com.yy.hiyo.channel.cbase.channelhiido.c.a.u();
    }

    @Override // com.yy.hiyo.channel.component.profile.profilecard.voiceroom.VoiceRoomProfileCardPresenter, com.yy.hiyo.channel.component.profile.profilecard.voiceroom.a
    public void Zd(long r9) {
        f0 r7 = new f0(x0.k(R.string.tips_leave_seat_sure), x0.k(R.string.dialog_btn_yes), x0.k(R.string.dialog_btn_no), true, true, new a(this, r9));
        ((c) getMvpContext()).getDialogLinkManager().x(r7);
        com.yy.hiyo.channel.cbase.channelhiido.c.a.I();
    }

    @Override // com.yy.hiyo.channel.component.profile.profilecard.voiceroom.VoiceRoomProfileCardPresenter, com.yy.hiyo.channel.component.profile.profilecard.base.ProfileCardPresenter, com.yy.hiyo.channel.component.profile.profilecard.base.p
    public void l8(long r4, boolean r6) {
        super.l8(r4, r6);
        long r0 = com.yy.appbase.account.b.n();
        com.yy.hiyo.channel.cbase.channelhiido.c r5 = com.yy.hiyo.channel.cbase.channelhiido.c.a;
        if (r4 != r0) goto L5;
        r5.J(r6);
        return;
    L5:
        r5.v(r6);
    }

    @Override // com.yy.hiyo.channel.component.profile.profilecard.voiceroom.VoiceRoomProfileCardPresenter, com.yy.hiyo.channel.component.profile.profilecard.base.ProfileCardPresenter, com.yy.hiyo.channel.component.profile.profilecard.base.p
    public void v5(long r1) {
        boolean r2 = ((MultiVideoPresenter) getPresenter(MultiVideoPresenter.class)).Ef();
        com.yy.hiyo.channel.cbase.channelhiido.c.a.G(r2);
    }
}
