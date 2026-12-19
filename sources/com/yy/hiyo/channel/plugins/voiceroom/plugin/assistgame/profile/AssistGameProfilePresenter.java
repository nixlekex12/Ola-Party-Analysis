package com.yy.hiyo.channel.plugins.voiceroom.plugin.assistgame.profile;

import com.live.party.R;
import com.yy.appbase.ui.dialog.f0;
import com.yy.appbase.ui.dialog.g0;
import com.yy.appbase.ui.dialog.h0;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.dialog.frame.h;
import com.yy.hiyo.channel.component.profile.profilecard.voiceroom.VoiceRoomProfileCardPresenter;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.assistgame.AssistGamePresenter;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.game.GamePlayPresenter;
import com.yy.yylite.commonbase.hiido.i;
import net.ihago.game.srv.result.GameInnerStatus;

/* JADX INFO: loaded from: classes7.dex */
public class AssistGameProfilePresenter extends VoiceRoomProfileCardPresenter {

    class a implements h0 {
        final /* synthetic */ long a;
        final /* synthetic */ AssistGameProfilePresenter b;

        a(AssistGameProfilePresenter r1, long r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onCancel() {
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
            AssistGameProfilePresenter.Yf(this.b, this.a);
        }
    }

    public AssistGameProfilePresenter() {
    }

    public static /* synthetic */ void Uf(long r0, com.yy.base.callback.a r2, com.yy.hiyo.channel.base.bean.plugins.b r3) {
        ag(r0, r2, r3);
    }

    public static /* synthetic */ void Vf(AssistGameProfilePresenter r0, boolean r1, long r2, Boolean r4) {
        r0.dg(r1, r2, r4);
    }

    public static /* synthetic */ void Wf(AssistGameProfilePresenter r0, boolean r1, long r2, Boolean r4) {
        r0.cg(r1, r2, r4);
    }

    public static /* synthetic */ void Xf(AssistGameProfilePresenter r0, boolean r1, long r2, Boolean r4) {
        r0.bg(r1, r2, r4);
    }

    static /* synthetic */ void Yf(AssistGameProfilePresenter r0, long r1) {
        super.Zd(r1);
    }

    private void Zf(final long r3, final com.yy.base.callback.a<Boolean> r5) {
        if (getChannel() != null) goto L5;
    L7:
        r5.onResponse(Boolean.FALSE);
        return;
    L5:
        if (getChannel().R2() == null) goto L7;
        getChannel().R2().Oc(new b(r3, r5));
    }

    private static /* synthetic */ void ag(long r5, com.yy.base.callback.a r7, com.yy.hiyo.channel.base.bean.plugins.b r8) {
        if (r8 != null) goto L4;
    L11:
        Boolean r6 = Boolean.FALSE;
    L12:
        r7.onResponse(r6);
        return;
    L4:
        if (r8.a() == GameInnerStatus.StatusStart.getValue()) goto L8;
        if (r8.a() == GameInnerStatus.StatusGameingPing.getValue()) goto L8;
    L10:
        r6 = Boolean.TRUE;
    L8:
        if (r8.b().contains(Long.valueOf(r5)) == false) goto L10;
        goto L10
    }

    private /* synthetic */ void bg(boolean r1, long r2, Boolean r4) {
        if (r4.booleanValue() == false) goto L7;
        if (r1 == false) goto L6;
        super.F3(r2);
        return;
    L6:
        ToastUtils.l(g.b, R.string.tips_assist_gameing);
        return;
    L7:
        ToastUtils.l(g.b, R.string.tips_assist_game_ing_cannot_kickout);
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "partygame_cant_kick_news_show"));
    }

    private /* synthetic */ void cg(boolean r1, long r2, Boolean r4) {
        if (r4.booleanValue() == false) goto L7;
        if (r1 == false) goto L6;
        super.c8(r2);
        return;
    L6:
        ToastUtils.l(g.b, R.string.tips_assist_gameing);
        return;
    L7:
        ToastUtils.l(g.b, R.string.tips_assist_game_ing_cannot_kickout);
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "partygame_cant_kick_news_show"));
    }

    private /* synthetic */ void dg(boolean r1, long r2, Boolean r4) {
        if (r4.booleanValue() == false) goto L7;
        if (r1 == false) goto L6;
        super.Y(r2);
        return;
    L6:
        ToastUtils.l(g.b, R.string.tips_assist_gameing);
        return;
    L7:
        ToastUtils.l(g.b, R.string.tips_assist_game_ing_cannot_kickout);
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "partygame_cant_kick_news_show"));
    }

    @Override // com.yy.hiyo.channel.component.profile.profilecard.base.ProfileCardPresenter, com.yy.hiyo.channel.component.profile.profilecard.base.p
    public void F3(final long r5) {
        final boolean r0 = ((AssistGamePresenter) getPresenter(AssistGamePresenter.class)).lf(r5);
        m.l("AssistGameProfilePresen", "onKickOut uid: %s  canOP: %s", new Object[]{Long.valueOf(r5), Boolean.valueOf(r0)});
        Zf(r5, new com.yy.hiyo.channel.plugins.voiceroom.plugin.assistgame.profile.a(this, r0, r5));
    }

    @Override // com.yy.hiyo.channel.component.profile.profilecard.base.ProfileCardPresenter, com.yy.hiyo.channel.component.profile.profilecard.base.p
    public void Nc(long r6, boolean r8) {
        if (r6 != com.yy.appbase.account.b.n()) goto L6;
        m.l("AssistGameProfilePresen", "onChangeMic by self", new Object[0]);
        super.Nc(r6, r8);
        return;
    L6:
        boolean r0 = ((AssistGamePresenter) getPresenter(AssistGamePresenter.class)).lf(r6);
        m.l("AssistGameProfilePresen", "onKickOut uid: %s  open: %s canOP: %s", new Object[]{Long.valueOf(r6), Boolean.valueOf(r8), Boolean.valueOf(r0)});
        if (r0 == false) goto L9;
        super.Nc(r6, r8);
        return;
    L9:
        ToastUtils.l(g.b, R.string.tips_assist_gameing);
    }

    @Override // com.yy.hiyo.channel.component.profile.profilecard.base.ProfileCardPresenter, com.yy.hiyo.channel.component.profile.profilecard.base.p
    public void Uc(long r5, boolean r7) {
        boolean r0 = ((AssistGamePresenter) getPresenter(AssistGamePresenter.class)).lf(r5);
        m.l("AssistGameProfilePresen", "onRemoveMember uid: %s  canOP: %s", new Object[]{Long.valueOf(r5), Boolean.valueOf(r0)});
        if (r0 == false) goto L5;
        super.Uc(r5, r7);
        return;
    L5:
        ToastUtils.l(g.b, R.string.tips_assist_gameing);
    }

    @Override // com.yy.hiyo.channel.component.profile.profilecard.voiceroom.VoiceRoomProfileCardPresenter, com.yy.hiyo.channel.component.profile.profilecard.voiceroom.a
    public void Y(final long r5) {
        final boolean r0 = ((AssistGamePresenter) getPresenter(AssistGamePresenter.class)).lf(r5);
        m.l("AssistGameProfilePresen", "onMakeLeaveSeat uid: %s  canOP: %s", new Object[]{Long.valueOf(r5), Boolean.valueOf(r0)});
        Zf(r5, new c(this, r0, r5));
    }

    @Override // com.yy.hiyo.channel.component.profile.profilecard.voiceroom.VoiceRoomProfileCardPresenter, com.yy.hiyo.channel.component.profile.profilecard.voiceroom.a
    public void Zd(long r6) {
        if (getChannel().R2().yf().getPluginId().equals("ludoyuyinfang") == true) goto L5;
    L8:
        boolean r0 = ((AssistGamePresenter) getPresenter(AssistGamePresenter.class)).lf(r6);
        m.l("AssistGameProfilePresen", "onLeaveSeatSelf uid: %s  canOP: %s", new Object[]{Long.valueOf(r6), Boolean.valueOf(r0)});
        if (r0 == false) goto L11;
        super.Zd(r6);
        return;
    L11:
        ToastUtils.l(g.b, R.string.tips_assist_gameing);
        return;
    L5:
        if (((GamePlayPresenter) getPresenter(GamePlayPresenter.class)).Xf().a == false) goto L8;
        new h(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext()).x(new f0(x0.k(R.string.tips_ludoyuyinfang_standup_dialog), x0.k(R.string.contact_dialog_ok), x0.k(R.string.contact_dialog_cancel), new a(this, r6)));
    }

    @Override // com.yy.hiyo.channel.component.profile.profilecard.voiceroom.VoiceRoomProfileCardPresenter, com.yy.hiyo.channel.component.profile.profilecard.voiceroom.a
    public void c8(final long r5) {
        final boolean r0 = ((AssistGamePresenter) getPresenter(AssistGamePresenter.class)).lf(r5);
        m.l("AssistGameProfilePresen", "onMakeLeaveAndLockSeat uid: %s  canOP: %s", new Object[]{Long.valueOf(r5), Boolean.valueOf(r0)});
        Zf(r5, new d(this, r0, r5));
    }
}
