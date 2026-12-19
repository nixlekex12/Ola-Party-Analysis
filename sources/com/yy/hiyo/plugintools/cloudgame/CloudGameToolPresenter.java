package com.yy.hiyo.plugintools.cloudgame;

import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.ui.dialog.f0;
import com.yy.appbase.ui.dialog.g0;
import com.yy.appbase.ui.dialog.h0;
import com.yy.appbase.ui.dialog.l;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.e0;
import com.yy.hiyo.channel.base.ChannelDefine;
import com.yy.hiyo.channel.base.bean.e;
import com.yy.hiyo.channel.cbase.module.radio.IRadioModulePresenter;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.AbsPluginPresenter;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.d;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.service.i;
import com.yy.hiyo.plugintools.AbsPlayToolsPresenter;
import com.yy.hiyo.proto.p0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.h;
import net.ihago.ymicro.srv.cloudgaming.GetRoomGameStatusReq;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class CloudGameToolPresenter extends AbsPlayToolsPresenter {

    @NotNull
    public static final a h = null;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements h0 {
        final /* synthetic */ CloudGameToolPresenter a;
        final /* synthetic */ GameInfo b;

        b(CloudGameToolPresenter r1, GameInfo r2) {
            this.a = r1;
            this.b = r2;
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
            e0 r0 = this.a.ef().getPanelLayer();
            FragmentActivity r2 = ((com.yy.hiyo.channel.cbase.context.c) this.a.getMvpContext()).getContext();
            Intrinsics.checkNotNullExpressionValue(r2, "mvpContext.context");
            String r3 = this.b.gid;
            Intrinsics.checkNotNullExpressionValue(r3, "nextGameInfo.gid");
            r0.xc(new GameIntroPanel(r2, r3, this.a), true);
        }
    }

    static {
        h = new a(null);
    }

    public CloudGameToolPresenter() {
    }

    private final d.a mf(GameInfo r2, GameInfo r3) {
        d.a r4 = ((AbsPluginPresenter) getPresenter(AbsPluginPresenter.class)).jf(r2, r3);
        Intrinsics.checkNotNullExpressionValue(r4, "getPresenter(AbsPluginPr…veWhileRunning(cur, next)");
        return r4;
    }

    private final boolean nf() {
        if (getChannel().R2().yf().mode == 102) goto L5;
    L7:
        return false;
    L5:
        if (((com.yy.hiyo.channel.service.bocaigame.b) getChannel().c3(com.yy.hiyo.channel.service.bocaigame.b.class)).Wh() == false) goto L7;
        return true;
    }

    private final void pf() {
        l r0 = l.c().l(true).r(true).m(x0.k(R.string.btn_ok)).p(x0.k(R.string.bocai_game_playing_cant_switch)).j();
        ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getDialogLinkManager().x(r0);
    }

    private final void qf(String r2, GameInfo r3) {
        f0 r4 = new f0.e().e(r2).c(true).g(true).h(x0.k(R.string.dialog_btn_no)).f(x0.k(R.string.dialog_btn_yes)).d(new b(this, r3)).a();
        ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getDialogLinkManager().x(r4);
    }

    private final void rf(final GameInfo r7) {
        if (isDestroyed() == false) goto L6;
        m.d("CloudGameToolPresenter", "startGame destroy", new Object[0]);
        return;
    L6:
        com.yy.hiyo.channel.component.redpoint.a.a.e(r7.gid, true);
        r7.setVoiceRoomFlag(-1);
        int r0 = getChannel().R2().yf().mode;
        m.l("CloudGameToolPresenter", "startGame curPluginMode: " + r0, new Object[0]);
        if (r0 != 14) goto L15;
        if (getChannel().t3().S1() == true) goto L15;
        if (getChannel().t3().N() == true) goto L15;
        ToastUtils.l(g.b, R.string.tips_radio_master_change_plguin);
        return;
    L15:
        if (ChannelDefine.g(r0) == true) goto L18;
        e0 r1 = ef().getPanelLayer();
        FragmentActivity r2 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext();
        Intrinsics.checkNotNullExpressionValue(r2, "mvpContext.context");
        String r8 = r7.gid;
        Intrinsics.checkNotNullExpressionValue(r8, "newGameInfo.gid");
        r1.xc(new GameIntroPanel(r2, r8, this), true);
        return;
    L18:
        if (r0 == 14) goto L20;
        String r3 = getChannel().R2().yf().getPluginId();
        m.l("CloudGameToolPresenter", "startGame curGameId: " + r3, new Object[0]);
        c0 r4 = ServiceManagerProxy.d();
        if (r4 == null) goto L33;
        i r5 = (i) r4.U(i.class);
        if (r5 == null) goto L33;
        GameInfo r6 = r5.getGameInfoByGid(r3);
    L34:
        if (r6 != null) goto L36;
    L38:
        d.a r9 = mf(r6, r7);
        if (r9.a == true) goto L41;
        String r10 = r9.b;
        if (TextUtils.isEmpty(r10) == false) goto L54;
        r10 = x0.k(R.string.short_tips_game_close_current);
    L54:
        ToastUtils.q(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext(), r10, 0);
        return;
    L41:
        if (nf() == false) goto L44;
        pf();
        return;
    L44:
        if (r6 == null) goto L46;
        String r11 = r6.getGname();
    L47:
        String r12 = r9.c;
        if (TextUtils.isEmpty(r12) == false) goto L50;
        r12 = p1.p(x0.k(R.string.tips_voice_room_switch_mode), new Object[]{r11, r7.getGname()});
    L50:
        Intrinsics.checkNotNullExpressionValue(r12, RemoteMessageConst.MessageBody.MSG);
        qf(r12, r7);
        return;
    L46:
        r11 = "";
        goto L47
    L36:
        if (p1.k(r6.gid, r7.gid) == false) goto L38;
        return;
    L33:
        r6 = null;
        goto L34
    L20:
        if (getChannel().R2().yf().isVideoMode() == true) goto L22;
    L26:
        ToastUtils.r(x0.k(R.string.tips_radioc_cloud_game_can_not_start));
        return;
    L22:
        if (((IRadioModulePresenter) getPresenter(IRadioModulePresenter.class)).vf() == true) goto L26;
        ((net.ihago.ymicro.srv.cloudgaming.a) p0.a.a(net.ihago.ymicro.srv.cloudgaming.a.class)).c(new GetRoomGameStatusReq()).d(getChannel().e()).a().a(new CloudGameToolPresenter$startGame$1(this, r7)).a(CloudGameToolPresenter$startGame$2.INSTANCE);
    }

    @Override // com.yy.hiyo.plugintools.AbsPlayToolsPresenter
    public void jf(@Nullable com.yy.appbase.callback.b<String> r3) {
        m.l("CloudGameToolPresenter", "onClose", new Object[0]);
        getChannel().R2().Dc(null);
    }

    @Override // com.yy.hiyo.plugintools.AbsPlayToolsPresenter
    public void lf(@NotNull e r6) {
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.DATA);
        m.l("CloudGameToolPresenter", "onStart", new Object[0]);
        String r1 = r6.c();
        GameInfo r3 = null;
        if (r1 != null) goto L8;
        Object r7 = r6.b().get("key_play_tools_url");
        if ((r7 instanceof String) == false) goto L7;
        r1 = (String) r7;
        goto L8
    L7:
        r1 = null;
    L8:
        m.l("CloudGameToolPresenter", "onStart gid: " + r1, new Object[0]);
        if (r1 != null) goto L11;
    L14:
        boolean r8 = true;
    L15:
        if (r8 == false) goto L18;
        m.d("CloudGameToolPresenter", "onStart gid is null", new Object[0]);
        return;
    L18:
        c0 r9 = ServiceManagerProxy.d();
        if (r9 == null) goto L23;
        i r10 = (i) r9.U(i.class);
        if (r10 == null) goto L23;
        r3 = r10.getGameInfoByGid(r1);
    L23:
        if (r3 != null) goto L26;
        m.d("CloudGameToolPresenter", "onStart info is null", new Object[0]);
        ToastUtils.r(x0.k(R.string.tips_start_cloud_game_null));
        return;
    L26:
        rf(r3);
        return;
    L11:
        if (h.C(r1) == true) goto L14;
        r8 = false;
        goto L15
    }
}
