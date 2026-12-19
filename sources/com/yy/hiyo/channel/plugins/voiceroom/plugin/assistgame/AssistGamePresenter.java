package com.yy.hiyo.channel.plugins.voiceroom.plugin.assistgame;

import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.logger.m;
import com.yy.base.utils.r;
import com.yy.hiyo.channel.base.e0;
import com.yy.hiyo.channel.base.service.j1;
import com.yy.hiyo.channel.base.service.t0;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.cbase.publicscreen.callback.IPublicScreenModulePresenter;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.assistgame.base.GameRole;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.assistgame.bottom.AssistGameBottomPresenterV2;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.assistgame.bottom.AssistGameRightBannerPresenter;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.assistgame.game.AssistGameRoomPresenter;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.game.GamePlayPresenter;
import com.yy.hiyo.game.base.module.appcallgamemodle.AppNotifyGameDefine;
import com.yy.hiyo.game.base.module.jscallappmodule.IComGameCallAppCallBack;
import com.yy.hiyo.voice.base.bean.MicStatusBean;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final class AssistGamePresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> {

    @NotNull
    private final String h;
    private int i;

    @NotNull
    private Set<Long> j;
    private boolean k;
    private int l;

    @Nullable
    private JoinInviteStrategy m;

    @NotNull
    private j1 n;

    @NotNull
    private View.OnClickListener o;

    public AssistGamePresenter() {
        this.h = "AssistGamePresenter";
        this.j = new LinkedHashSet();
        this.l = -1;
        this.n = new d(this);
        this.i = 0;
        this.j.clear();
        this.k = false;
        this.l = -1;
        m.l("AssistGamePresenter", "init resetInitData", new Object[0]);
        this.o = new e(this);
    }

    public static /* synthetic */ void jf(AssistGamePresenter r0, List r1) {
        vf(r0, r1);
    }

    public static /* synthetic */ void kf(AssistGamePresenter r0, View r1) {
        rf(r0, r1);
    }

    private final boolean qf(long r2) {
        return this.j.contains(Long.valueOf(r2));
    }

    private static final void rf(AssistGamePresenter r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        m.l(r2.h, "click to expand the game view!!!", new Object[0]);
        JSONObject r4 = com.yy.base.utils.json.a.e();
        r4.put("fullSize", true);
        ((GamePlayPresenter) r2.getPresenter(GamePlayPresenter.class)).hd(AppNotifyGameDefine.NotifyGameViewChange, r4);
    }

    private static final void vf(AssistGamePresenter r5, List r6) {
        Intrinsics.checkNotNullParameter(r5, "this$0");
        if (r5.getChannel().T2().Fa(com.yy.appbase.account.b.n()) == true) goto L5;
    L11:
        r5.l = -1;
    L12:
        m.l(r5.h, "seatListener uid: %s micState: %s", new Object[]{Long.valueOf(com.yy.appbase.account.b.n()), Integer.valueOf(r5.l)});
        return;
    L5:
        if (r5.isDestroyed() == true) goto L11;
        if (e0.f(r5.getChannel().T2().H(com.yy.appbase.account.b.n())) == false) goto L9;
        r5.l = 1;
    L10:
        MicStatusBean r7 = new MicStatusBean(Long.valueOf(com.yy.appbase.account.b.n()), r5.l);
        ArrayList r2 = new ArrayList();
        r2.add(r7);
        ((GamePlayPresenter) r5.getPresenter(GamePlayPresenter.class)).hd(AppNotifyGameDefine.NotifyRoomMicState, r2);
        goto L12
    L9:
        r5.l = 0;
        goto L10
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void Fc(@NotNull com.yy.hiyo.channel.cbase.c r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "page");
        super.Fc(r2, r3);
        this.j.clear();
        getChannel().T2().o2(this.n);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void la(@Nullable com.yy.hiyo.channel.cbase.c r2) {
        super.la(r2);
        getChannel().T2().Q6(this.n);
    }

    public final boolean lf(long r4) {
        int r0 = this.i;
        if (r0 == 2) goto L10;
        if (r0 == 3) goto L10;
        if (r0 == 4) goto L10;
        return true;
    L10:
        if (getChannel().T2().X1(r4) == false) goto L14;
        m.l(this.h, "canOperateUser inFirstSeat cannot Operate", new Object[0]);
        return false;
    L14:
        if (qf(r4) == false) goto L17;
        m.l(this.h, "canOperateUser inAssistMember cannot Operate", new Object[0]);
        return false;
    L17:
        return true;
    }

    public final void mf(boolean r10) {
        this.k = r10;
        boolean r11 = qf(com.yy.appbase.account.b.n());
        m.l(this.h, "changeGameContainerViewSize isGameFullView: %s mGameState: %s isAssistMember: %s", new Object[]{Boolean.valueOf(this.k), Integer.valueOf(this.i), Boolean.valueOf(r11)});
        ((AssistGameRoomPresenter) getPresenter(AssistGameRoomPresenter.class)).vg(this.k, r11, this.i);
        if (this.i != 3) goto L5;
        boolean r2 = true;
    L6:
        if (r2 == false) goto L11;
        if (r11 == false) goto L11;
        if (this.k == true) goto L11;
        ((AssistGameRightBannerPresenter) getPresenter(AssistGameRightBannerPresenter.class)).pf(true);
        ((AssistGameRightBannerPresenter) getPresenter(AssistGameRightBannerPresenter.class)).mf(this.o);
    L12:
        boolean r12 = !this.k;
        ((AssistGameBottomPresenterV2) getPresenter(AssistGameBottomPresenterV2.class)).uj(r12);
        if (r12 == false) goto L18;
        View r13 = ((IPublicScreenModulePresenter) getPresenter(IPublicScreenModulePresenter.class)).kf();
        if (r13 == null) goto L24;
        r13.setVisibility(0);
        return;
    L24:
        return;
    L18:
        View r14 = ((IPublicScreenModulePresenter) getPresenter(IPublicScreenModulePresenter.class)).kf();
        if (r14 == null) goto L25;
        r14.setVisibility(8);
        return;
    L25:
        return;
    L11:
        ((AssistGameRightBannerPresenter) getPresenter(AssistGameRightBannerPresenter.class)).pf(false);
        goto L12
    L5:
        r2 = false;
        goto L6
    }

    public final int nf() {
        return this.i;
    }

    public final void pf(@NotNull String r2, @NotNull IComGameCallAppCallBack r3) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.PARAM);
        Intrinsics.checkNotNullParameter(r3, "callback");
        r3.callGame(((AssistGameRoomPresenter) getPresenter(AssistGameRoomPresenter.class)).yg());
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [com.yy.hiyo.mvp.base.h] */
    public final void sf(@NotNull GameRole r4, boolean r5) {
        Intrinsics.checkNotNullParameter(r4, "role");
        m.l(this.h, "notifyAssistGameResult, role=" + r4 + ", result=" + r5, new Object[0]);
        if (r4 != GameRole.ASSISTANT) goto L11;
        if (r5 == false) goto L12;
        JoinInviteStrategy r6 = this.m;
        if (r6 != null) goto L9;
        r6 = new JoinInviteStrategy(getChannel(), getMvpContext());
        this.m = r6;
    L9:
        String r7 = getChannel().R2().yf().getId();
        Intrinsics.checkNotNullExpressionValue(r7, "channel.pluginService.curPluginData.id");
        r6.d(r7);
        return;
    L12:
        return;
    }

    public final void tf(int r5, @NotNull List<Long> r6) {
        Intrinsics.checkNotNullParameter(r6, "uidList");
        m.l(this.h, "notifyAssistGameStateAndMemberList mState: %s  uidList: %s initState: %s", new Object[]{Integer.valueOf(r5), r6, Integer.valueOf(this.i)});
        this.i = r5;
        this.j.clear();
        this.j.addAll(r6);
    }

    public final void uf(boolean r6) {
        m.l(this.h, "operateRoomSelfMic open: %s", new Object[]{Boolean.valueOf(r6)});
        if (getChannel().T2().W8() == true) goto L5;
        m.l(this.h, "operateRoomSelfMic not in seat!!", new Object[0]);
        return;
    L5:
        if (r6 == false) goto L7;
        t0 r7 = getChannel().D3();
        Intrinsics.checkNotNullExpressionValue(r7, "channel.mediaService");
        t0.a.b(r7, 1, null, 2, null);
        return;
    L7:
        t0 r8 = getChannel().D3();
        Intrinsics.checkNotNullExpressionValue(r8, "channel.mediaService");
        t0.a.a(r8, 1, null, 2, null);
    }

    public final void wf(int r5) {
        m.l(this.h, "updateAssistState state: %s", new Object[]{Integer.valueOf(r5)});
        this.i = r5;
    }

    public final void xf(boolean r5, @NotNull List<Long> r6) {
        Intrinsics.checkNotNullParameter(r6, "uidList");
        m.l(this.h, "updateAssistUidList isAdd: %s  uidList: %s", new Object[]{Boolean.valueOf(r5), r6});
        if (r.f(r6) == false) goto L5;
        return;
    L5:
        if (r5 == false) goto L7;
        this.j.addAll(r6);
        return;
    L7:
        this.j.removeAll(r6);
    }
}
