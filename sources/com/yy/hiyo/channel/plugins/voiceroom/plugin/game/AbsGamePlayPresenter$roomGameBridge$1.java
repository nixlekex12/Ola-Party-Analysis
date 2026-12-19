package com.yy.hiyo.channel.plugins.voiceroom.plugin.game;

import android.net.Uri;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.data.relation.RelationInfo;
import com.yy.appbase.deeplink.DeepLinkService;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.cocosproxy.CocosProxyType;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.a1;
import com.yy.base.utils.g1;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.bean.SoundSpaceBean;
import com.yy.hiyo.channel.base.bean.VirtualRoomViewBean;
import com.yy.hiyo.channel.base.bean.w1;
import com.yy.hiyo.channel.base.service.h1;
import com.yy.hiyo.channel.base.service.z0;
import com.yy.hiyo.channel.cbase.channelhiido.RoomTrack;
import com.yy.hiyo.channel.cbase.publicscreen.callback.IPublicScreenModulePresenter;
import com.yy.hiyo.channel.cbase.publicscreen.msg.PureTextMsg;
import com.yy.hiyo.channel.cbase.tools.IRevenueToolsModulePresenter;
import com.yy.hiyo.channel.component.bottombar.BottomPresenter;
import com.yy.hiyo.channel.component.camp.ICampGamePresenter;
import com.yy.hiyo.channel.component.dragbar.game.RoomGamePublicScreenBgPresenter;
import com.yy.hiyo.channel.component.invite.InvitePresenter;
import com.yy.hiyo.channel.component.ktv.IKTV3dGamePresenter;
import com.yy.hiyo.channel.component.play.RoomGameAndActivityListPresenter;
import com.yy.hiyo.channel.component.profile.profilecard.base.ProfileCardPresenter;
import com.yy.hiyo.channel.component.theme.ThemePresenter;
import com.yy.hiyo.channel.component.topbar.TopPresenter;
import com.yy.hiyo.channel.plugins.voiceroom.common.virtualgame.IVirtualGamePresenter;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.assistgame.AssistGamePresenter;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.game.handler.GameComponentHandler;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.game.model.ChannelConfig;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.game.operation.GameOperationPresenter;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame.InteractiveGameFuncPresenter;
import com.yy.hiyo.game.base.GameComponentLocationBean;
import com.yy.hiyo.game.base.GameExtendMsg;
import com.yy.hiyo.game.base.RoomUserInfo;
import com.yy.hiyo.game.base.VoiceRoomData;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.bean.GameShowUrlData;
import com.yy.hiyo.game.base.module.jscallappmodule.IComGameCallAppCallBack;
import com.yy.hiyo.game.base.wrapper.IGameWrapper;
import com.yy.hiyo.user.base.profilecard.OpenProfileFrom;
import com.yy.hiyo.voice.base.bean.MicStatusBean;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.room.srv.follow.EPath;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class AbsGamePlayPresenter$roomGameBridge$1 implements com.yy.hiyo.game.service.callback.t {
    final /* synthetic */ AbsGamePlayPresenter a;

    public static final class a implements z0 {
        final /* synthetic */ long a;
        final /* synthetic */ boolean b;
        final /* synthetic */ IComGameCallAppCallBack c;

        a(long r1, boolean r3, IComGameCallAppCallBack r4) {
            this.a = r1;
            this.b = r3;
            this.c = r4;
        }

        @Override // com.yy.hiyo.channel.base.service.z0
        public void R(long r4) {
            com.yy.base.logger.m.d("AbsGamePlayPresenter", "禁麦 uid:%d用户禁麦:%b 失败", new Object[]{Long.valueOf(this.a), Boolean.valueOf(this.b)});
            JSONObject r0 = com.yy.base.utils.json.a.e();     // Catch: JSONException -> L7
            r0.put("code", r4);     // Catch: JSONException -> L7
            IComGameCallAppCallBack r5 = this.c;     // Catch: JSONException -> L7
            if (r5 == null) goto L12;
            r5.callGame(r0);     // Catch: JSONException -> L7
            return;
        L12:
            return;
        L7:
            e = move-exception;
            com.yy.base.logger.m.e("AbsGamePlayPresenter", e);
        }

        @Override // com.yy.hiyo.channel.base.service.z0
        public void onSuccess() {
            com.yy.base.logger.m.l("AbsGamePlayPresenter", "禁麦 uid:%d用户禁麦:%b 成功", new Object[]{Long.valueOf(this.a), Boolean.valueOf(this.b)});
            JSONObject r0 = com.yy.base.utils.json.a.e();     // Catch: JSONException -> L7
            r0.put("code", 0);     // Catch: JSONException -> L7
            IComGameCallAppCallBack r2 = this.c;     // Catch: JSONException -> L7
            if (r2 == null) goto L12;
            r2.callGame(r0);     // Catch: JSONException -> L7
            return;
        L12:
            return;
        L7:
            e = move-exception;
            com.yy.base.logger.m.e("AbsGamePlayPresenter", e);
        }
    }

    public static final class b implements z0 {
        final /* synthetic */ long a;
        final /* synthetic */ AbsGamePlayPresenter b;

        b(long r1, AbsGamePlayPresenter r3) {
            this.a = r1;
            this.b = r3;
        }

        @Override // com.yy.hiyo.channel.base.service.z0
        public void R(long r5) {
            if (r5 != 1) goto L5;
            ToastUtils.q(((com.yy.hiyo.channel.cbase.context.c) this.b.getMvpContext()).getContext(), x0.k(R.string.tips_channel_notice_no_permit), 0);
        L5:
            com.yy.base.logger.m.d("AbsGamePlayPresenter", "onMakeLeaveSeat fail reason = " + r5, new Object[0]);
        }

        @Override // com.yy.hiyo.channel.base.service.z0
        public void onSuccess() {
            com.yy.base.logger.m.l("AbsGamePlayPresenter", "makeStandUp uid:" + this.a, new Object[0]);
        }
    }

    public static final class c implements com.yy.hiyo.channel.base.callback.c {
        final /* synthetic */ IComGameCallAppCallBack a;

        c(IComGameCallAppCallBack r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.callback.c
        public void onFailed(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.MSG);
            this.a.callGame(Collections.EMPTY_LIST);
        }
    }

    public static final class d implements com.yy.appbase.ui.dialog.h0 {
        final /* synthetic */ AbsGamePlayPresenter a;
        final /* synthetic */ GameInfo b;

        d(AbsGamePlayPresenter r1, GameInfo r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onCancel() {
            com.yy.base.logger.m.l("AbsGamePlayPresenter", "changeRoomGame dialog click cancel.", new Object[0]);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onClose() {
            com.yy.appbase.ui.dialog.g0.a(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onDismiss() {
            com.yy.appbase.ui.dialog.g0.b(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onOk() {
            if (this.a.isDestroyed() == false) goto L5;
            return;
        L5:
            ((RoomGameAndActivityListPresenter) this.a.getPresenter(RoomGameAndActivityListPresenter.class)).If(this.b);
        }
    }

    AbsGamePlayPresenter$roomGameBridge$1(AbsGamePlayPresenter r1) {
        this.a = r1;
    }

    private static final void A(AbsGamePlayPresenter r8, com.yy.hiyo.channel.plugins.voiceroom.plugin.game.model.a r9) {
        Intrinsics.checkNotNullParameter(r8, "this$0");
        if (r8.isDestroyed() == false) goto L5;
        return;
    L5:
        IPublicScreenModulePresenter r1 = (IPublicScreenModulePresenter) r8.getPresenter(IPublicScreenModulePresenter.class);
        if (r1.pf() == null) goto L15;
        if (r9 == null) goto L16;
        long r2 = r9.a;
        com.yy.hiyo.channel.cbase.publicscreen.callback.g r3 = ((com.yy.hiyo.channel.cbase.publicscreen.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.cbase.publicscreen.c.class)).i8();
        if (r2 != 0) goto L12;
        String r4 = r8.getChannel().e();
        String r5 = r9.b;
        int r6 = 0;
        long r7 = 0;
    L13:
        PureTextMsg r10 = r3.j(r4, r5, r6, r7);
        r10.setMsgState(1);
        com.yy.hiyo.channel.cbase.publicscreen.callback.j r11 = r1.pf();
        Intrinsics.e(r11);
        r11.b8(r10);
        return;
    L12:
        r4 = r8.getChannel().e();
        r5 = r9.b;
        r6 = r8.getChannel().t3().H1(r9.a);
        r7 = r9.a;
        goto L13
    L16:
        return;
    }

    private static final void B(AbsGamePlayPresenter r1, List r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r1.isDestroyed() == false) goto L5;
        return;
    L5:
        IVirtualGamePresenter r3 = (IVirtualGamePresenter) r1.getPresenter(IVirtualGamePresenter.class);
        Intrinsics.checkNotNullExpressionValue(r2, "list");
        r3.wf(r2);
    }

    private static final void C(AbsGamePlayPresenter r1, int r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r1.isDestroyed() == false) goto L5;
        return;
    L5:
        BottomPresenter r3 = (BottomPresenter) r1.getPresenter(BottomPresenter.class);
        boolean r0 = true;
        if (1 == r2) goto L9;
        r0 = false;
    L9:
        r3.fi(r0);
    }

    private final void D(String r4, GameInfo r5) {
        if (p1.E(r5.getGname()) == false) goto L5;
        return;
    L5:
        ((com.yy.hiyo.channel.cbase.context.c) this.a.getMvpContext()).getDialogLinkManager().x(new com.yy.appbase.ui.dialog.f0.e().e(p1.p(x0.k(R.string.tips_voice_room_switch_mode), new Object[]{r4, r5.getGname()})).c(true).g(true).h(x0.k(R.string.dialog_btn_no)).f(x0.k(R.string.dialog_btn_yes)).d(new d(this.a, r5)).a());
    }

    private final void E() {
        com.yy.base.logger.m.l("AbsGamePlayPresenter", "showLimitChangeBocaiGameDialog", new Object[0]);
        com.yy.appbase.ui.dialog.l r0 = com.yy.appbase.ui.dialog.l.c().k(true).l(true).m(x0.k(R.string.btn_ok)).p(x0.k(R.string.bocai_game_playing_cant_switch)).j();
        ((com.yy.hiyo.channel.cbase.context.c) this.a.getMvpContext()).getDialogLinkManager().x(r0);
    }

    private static final void F(String[] r1, String r2) {
        Intrinsics.checkNotNullParameter(r1, "$url");
        Intrinsics.checkNotNullParameter(r2, "$param");
        r1[0] = ((GameShowUrlData) com.yy.base.utils.json.a.j(r2, GameShowUrlData.class)).getUrl();
    }

    private static final void G(AbsGamePlayPresenter r1, String[] r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$url");
        r1.Sf(r2[0]);
    }

    private static final void H(String r1, final AbsGamePlayPresenter r2, final GameInfo r3) {
        Intrinsics.checkNotNullParameter(r1, "$param");
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullParameter(r3, "$gameInfo");
        final com.yy.hiyo.channel.plugins.voiceroom.plugin.game.share.i r4 = (com.yy.hiyo.channel.plugins.voiceroom.plugin.game.share.i) com.yy.base.utils.json.a.j(r1, com.yy.hiyo.channel.plugins.voiceroom.plugin.game.share.i.class);
        com.yy.base.taskexecutor.u.W(new l(r2, r3, r4));
    }

    private static final void I(AbsGamePlayPresenter r1, GameInfo r2, com.yy.hiyo.channel.plugins.voiceroom.plugin.game.share.i r3) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$gameInfo");
        com.yy.hiyo.channel.plugins.voiceroom.plugin.game.share.h r4 = AbsGamePlayPresenter.qf(r1);
        if (r4 == null) goto L6;
        r4.n(r2, r3);
        return;
    }

    private static final void J(AbsGamePlayPresenter r1, int r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r1.isDestroyed() == false) goto L5;
        return;
    L5:
        TopPresenter r3 = (TopPresenter) r1.getPresenter(TopPresenter.class);
        boolean r0 = true;
        if (1 == r2) goto L9;
        r0 = false;
    L9:
        r3.ng(r0);
    }

    private static final void K(AbsGamePlayPresenter r1, List r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r1.isDestroyed() == false) goto L5;
        return;
    L5:
        IVirtualGamePresenter r3 = (IVirtualGamePresenter) r1.getPresenter(IVirtualGamePresenter.class);
        Intrinsics.checkNotNullExpressionValue(r2, "list");
        r3.zf(r2);
    }

    public static /* synthetic */ void a(AbsGamePlayPresenter r0, int r1) {
        J(r0, r1);
    }

    public static /* synthetic */ void b(GameComponentLocationBean[] r0, AbsGamePlayPresenter r1) {
        v(r0, r1);
    }

    public static /* synthetic */ void c(AbsGamePlayPresenter r0, int r1) {
        C(r0, r1);
    }

    public static /* synthetic */ void d(AbsGamePlayPresenter r0, long r1) {
        w(r0, r1);
    }

    public static /* synthetic */ void e(AbsGamePlayPresenter r0, boolean r1) {
        s(r0, r1);
    }

    public static /* synthetic */ void f(String[] r0, String r1) {
        F(r0, r1);
    }

    public static /* synthetic */ void g(AbsGamePlayPresenter r0, String[] r1) {
        G(r0, r1);
    }

    public static /* synthetic */ void h(AbsGamePlayPresenter r0, String r1) {
        z(r0, r1);
    }

    public static /* synthetic */ void i(AbsGamePlayPresenter r0, IComGameCallAppCallBack r1, w1 r2) {
        y(r0, r1, r2);
    }

    public static /* synthetic */ void j(AbsGamePlayPresenter r0, List r1) {
        K(r0, r1);
    }

    public static /* synthetic */ void k(AbsGamePlayPresenter r0, GameInfo r1, com.yy.hiyo.channel.plugins.voiceroom.plugin.game.share.i r2) {
        I(r0, r1, r2);
    }

    public static /* synthetic */ void l(String r0, AbsGamePlayPresenter r1, GameInfo r2) {
        H(r0, r1, r2);
    }

    public static /* synthetic */ void m(AbsGamePlayPresenter r0, com.yy.hiyo.channel.plugins.voiceroom.plugin.game.model.a r1) {
        A(r0, r1);
    }

    public static /* synthetic */ void n(IComGameCallAppCallBack r0, boolean r1) {
        x(r0, r1);
    }

    public static /* synthetic */ void o(AbsGamePlayPresenter r0, boolean r1) {
        r(r0, r1);
    }

    public static /* synthetic */ void p(GameComponentLocationBean[] r0, String r1) {
        u(r0, r1);
    }

    public static /* synthetic */ void q(AbsGamePlayPresenter r0, List r1) {
        B(r0, r1);
    }

    private static final void r(AbsGamePlayPresenter r1, boolean r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r1.isDestroyed() == false) goto L5;
        return;
    L5:
        ((IVirtualGamePresenter) r1.getPresenter(IVirtualGamePresenter.class)).uf(!r2);
    }

    private static final void s(AbsGamePlayPresenter r1, boolean r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r1.isDestroyed() == false) goto L5;
        return;
    L5:
        ((IVirtualGamePresenter) r1.getPresenter(IVirtualGamePresenter.class)).vf(!r2);
    }

    private final boolean t() {
        if (this.a.B() != 102) goto L11;
        com.yy.hiyo.channel.service.bocaigame.b r0 = (com.yy.hiyo.channel.service.bocaigame.b) this.a.getChannel().c3(com.yy.hiyo.channel.service.bocaigame.b.class);
        if (r0 == null) goto L7;
        Boolean r1 = Boolean.valueOf(r0.Wh());
    L9:
        if (com.yy.appbase.extension.a.a(r1) == false) goto L11;
        return true;
    L7:
        r1 = null;
    L11:
        return false;
    }

    private static final void u(GameComponentLocationBean[] r2, String r3) {
        Intrinsics.checkNotNullParameter(r2, "$bean");
        Intrinsics.checkNotNullParameter(r3, "$param");
        r2[0] = com.yy.base.utils.json.a.j(r3, GameComponentLocationBean.class);     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        com.yy.base.logger.m.e("AbsGamePlayPresenter", e);
    }

    private static final void v(GameComponentLocationBean[] r2, AbsGamePlayPresenter r3) {
        Intrinsics.checkNotNullParameter(r2, "$bean");
        Intrinsics.checkNotNullParameter(r3, "this$0");
        if (r2[0] == null) goto L6;
        GameComponentHandler r4 = r3.wf();
        GameComponentLocationBean r1 = r2[0];
        Intrinsics.e(r1);
        r4.c(r1.getConpomentName(), r2[0]);
        return;
    }

    private static final void w(AbsGamePlayPresenter r1, long r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r1.isDestroyed() == false) goto L5;
        return;
    L5:
        ((ProfileCardPresenter) r1.getPresenter(ProfileCardPresenter.class)).Af(r2, OpenProfileFrom.FROM_OTHER);
    }

    private static final void x(IComGameCallAppCallBack r5, boolean r6) {
        Intrinsics.checkNotNullParameter(r5, "$callback");
        JSONObject r0 = com.yy.base.utils.json.a.e();     // Catch: JSONException -> L12
        int r2 = 1;
        if (r6 == true) goto L6;
        boolean r4 = true;
    L7:
        r0.put("inSeat", r4);     // Catch: JSONException -> L12
        if (r6 == false) goto L10;
        r2 = 0;
    L10:
        r0.put("code", r2);     // Catch: JSONException -> L12
        r0.put("success", r6);     // Catch: JSONException -> L12
        r5.callGame(r0);     // Catch: JSONException -> L12
        return;
    L6:
        r4 = false;
    L12:
        e = move-exception;
        com.yy.base.logger.m.e("AbsGamePlayPresenter", e);
    }

    private static final void y(AbsGamePlayPresenter r7, IComGameCallAppCallBack r8, w1 r9) {
        Intrinsics.checkNotNullParameter(r7, "this$0");
        Intrinsics.checkNotNullParameter(r8, "$callback");
        if (r9 != null) goto L5;
    L7:
        boolean r10 = false;
    L21:
        JSONObject r5 = com.yy.base.utils.json.a.e();     // Catch: JSONException -> L18
        r5.put("inSeat", r10);     // Catch: JSONException -> L18
        if (r10 == false) goto L11;
        int r6 = 0;
    L12:
        r5.put("code", r6);     // Catch: JSONException -> L18
        r5.put("success", r10);     // Catch: JSONException -> L18
        if (r7.getChannel().T2().W8() == false) goto L15;
        r5.put("inSeat", true);     // Catch: JSONException -> L18
        r5.put("code", 0);     // Catch: JSONException -> L18
    L16:
        r8.callGame(r5);     // Catch: JSONException -> L18
        return;
    L15:
        r5.put("inSeat", false);     // Catch: JSONException -> L18
        r5.put("code", 1);     // Catch: JSONException -> L18
        goto L16
    L11:
        r6 = 1;
    L18:
        e = move-exception;
        com.yy.base.logger.m.e("AbsGamePlayPresenter", e);
        return;
    L5:
        if (r9.b() < 0) goto L7;
        com.yy.base.logger.m.l("AbsGamePlayPresenter", "operateAppSeat isSuccess: %s", new Object[]{Boolean.FALSE});
        r10 = true;
        goto L21
    }

    private static final void z(final AbsGamePlayPresenter r1, String r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$param");
        if (r1.isDestroyed() == false) goto L5;
        return;
    L5:
        final com.yy.hiyo.channel.plugins.voiceroom.plugin.game.model.a r3 = (com.yy.hiyo.channel.plugins.voiceroom.plugin.game.model.a) com.yy.base.utils.json.a.j(r2, com.yy.hiyo.channel.plugins.voiceroom.plugin.game.model.a.class);
        com.yy.base.taskexecutor.u.W(new j(r1, r3));
    }

    @Override // com.yy.hiyo.game.service.callback.t
    public void A0(@NotNull String r9) {
        Intrinsics.checkNotNullParameter(r9, RemoteMessageConst.MessageBody.PARAM);
        com.yy.base.logger.m.l("AbsGamePlayPresenter", "notifyAssistMember param: %s", new Object[]{r9});
        if (this.a.isDestroyed() == false) goto L6;
        return;
    L6:
        if (com.yy.base.utils.r.e(r9) == true) goto L18;
        JSONObject r10 = com.yy.base.utils.json.a.f(r9);     // Catch: JSONException -> L12
        boolean r0 = r10.getBoolean("isAdd");     // Catch: JSONException -> L12
        JSONArray r11 = r10.getJSONArray("uids");     // Catch: JSONException -> L12
        ArrayList r3 = new ArrayList(r11.length());     // Catch: JSONException -> L12
        int r4 = r11.length();     // Catch: JSONException -> L12
        int r5 = 0;
    L8:
        if (r5 >= r4) goto L10;
        r3.add(Long.valueOf(r11.getLong(r5)));     // Catch: JSONException -> L12
        r5 = r5 + 1;     // Catch: JSONException -> L12
        goto L8
    L10:
        ((AssistGamePresenter) this.a.getPresenter(AssistGamePresenter.class)).xf(r0, r3);     // Catch: JSONException -> L12
        return;
    L12:
        e = move-exception;
        com.yy.base.logger.m.c("AbsGamePlayPresenter", "notifyAssistGameState json ex: %s", e, new Object[0]);
        return;
    }

    @Override // com.yy.hiyo.game.service.callback.t
    public void B0(@NotNull String r3, @NotNull IComGameCallAppCallBack r4) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.PARAM);
        Intrinsics.checkNotNullParameter(r4, "callback");
        VoiceRoomData r5 = new VoiceRoomData();
        r5.setOwnerId(this.a.getChannel().getOwnerUid());
        r5.setRoomId(this.a.e());
        r5.setvId(this.a.Ze().baseInfo.cvid);
        r5.setRoomName(this.a.af());
        r4.callGame(r5);
    }

    @Override // com.yy.hiyo.game.service.callback.t
    public void C0(@NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.MessageBody.PARAM);
        com.yy.base.logger.m.l("AbsGamePlayPresenter", "notifyAssistGameState param: %s", new Object[]{r5});
        if (this.a.isDestroyed() == false) goto L6;
        return;
    L6:
        if (com.yy.base.utils.r.e(r5) == true) goto L14;
        ((AssistGamePresenter) this.a.getPresenter(AssistGamePresenter.class)).wf(com.yy.base.utils.json.a.f(r5).getInt("state"));     // Catch: JSONException -> L9
        return;
    L9:
        e = move-exception;
        com.yy.base.logger.m.c("AbsGamePlayPresenter", "notifyAssistGameState json ex: %s", e, new Object[0]);
        return;
    }

    @Override // com.yy.hiyo.game.service.callback.t
    public void D0(@Nullable IComGameCallAppCallBack r3) {
        if (r3 == null) goto L5;
        r3.callGame(((IKTV3dGamePresenter) this.a.getPresenter(IKTV3dGamePresenter.class)).kf());
        return;
    }

    @Override // com.yy.hiyo.game.service.callback.t
    public void E0(@NotNull String r9) {
        Intrinsics.checkNotNullParameter(r9, RemoteMessageConst.MessageBody.PARAM);
        com.yy.base.logger.m.l("AbsGamePlayPresenter", "notifyAssistGameStateAndMemberList param: %s", new Object[]{r9});
        if (this.a.isDestroyed() == false) goto L6;
        return;
    L6:
        if (com.yy.base.utils.r.e(r9) == true) goto L18;
        JSONObject r10 = com.yy.base.utils.json.a.f(r9);     // Catch: JSONException -> L12
        int r0 = r10.getInt("state");     // Catch: JSONException -> L12
        JSONArray r11 = r10.getJSONArray("uids");     // Catch: JSONException -> L12
        ArrayList r3 = new ArrayList(r11.length());     // Catch: JSONException -> L12
        int r4 = r11.length();     // Catch: JSONException -> L12
        int r5 = 0;
    L8:
        if (r5 >= r4) goto L10;
        r3.add(Long.valueOf(r11.getLong(r5)));     // Catch: JSONException -> L12
        r5 = r5 + 1;     // Catch: JSONException -> L12
        goto L8
    L10:
        ((AssistGamePresenter) this.a.getPresenter(AssistGamePresenter.class)).tf(r0, r3);     // Catch: JSONException -> L12
        return;
    L12:
        e = move-exception;
        com.yy.base.logger.m.c("AbsGamePlayPresenter", "notifyAssistGameStateAndMemberList json ex: %s", e, new Object[0]);
        return;
    }

    @Override // com.yy.hiyo.game.service.callback.t
    public void F0(@Nullable String r3) {
        if (p1.E(r3) == false) goto L5;
        return;
    L5:
        if (this.a.isDestroyed() == true) goto L18;
        JSONObject r4 = com.yy.base.utils.json.a.f(r3);     // Catch: JSONException -> L11
        boolean r1 = r4.has("clean");     // Catch: JSONException -> L11
        final boolean r5 = r4.getBoolean("clean");     // Catch: JSONException -> L11
        if (r1 == false) goto L17;
        final AbsGamePlayPresenter r0 = this.a;     // Catch: JSONException -> L11
        com.yy.base.taskexecutor.u.W(new m(r0, r5));     // Catch: JSONException -> L11
        return;
    L17:
        return;
    L11:
        e = move-exception;
        com.yy.base.logger.m.e("AbsGamePlayPresenter", e);
        return;
    }

    @Override // com.yy.hiyo.game.service.callback.t
    public void G0(@NotNull String r7) {
        Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.MessageBody.PARAM);
        com.yy.base.logger.m.l("AbsGamePlayPresenter", "notifyAssistGameResult param: %s", new Object[]{r7});
        if (this.a.isDestroyed() == false) goto L6;
        return;
    L6:
        if (com.yy.base.utils.r.e(r7) == false) goto L14;
        com.yy.base.logger.m.l("AbsGamePlayPresenter", "notifyAssistGameResult param null", new Object[0]);
        return;
    L14:
        JSONObject r8 = com.yy.base.utils.json.a.f(r7);     // Catch: JSONException -> L11
        ((AssistGamePresenter) this.a.getPresenter(AssistGamePresenter.class)).sf(com.yy.hiyo.channel.plugins.voiceroom.plugin.assistgame.base.a.a(r8.getInt("role")), r8.getBoolean("result"));     // Catch: JSONException -> L11
        return;
    L11:
        e = move-exception;
        com.yy.base.logger.m.l("AbsGamePlayPresenter", "notifyAssistGameResult json ex: %s", new Object[]{e});
    }

    @Override // com.yy.hiyo.game.service.callback.t
    public void H0(@NotNull String r11, @NotNull final IComGameCallAppCallBack r12) {
        Intrinsics.checkNotNullParameter(r11, RemoteMessageConst.MessageBody.PARAM);
        Intrinsics.checkNotNullParameter(r12, "callback");
        com.yy.base.logger.m.l("AbsGamePlayPresenter", "follow json: %s", new Object[]{r11});
        if (p1.E(r11) == false) goto L16;
        return;
    L16:
        JSONObject r13 = com.yy.base.utils.json.a.f(r11);     // Catch: JSONException -> L12
        long r5 = r13.optLong("uid", 0);     // Catch: JSONException -> L12
        boolean r14 = r13.optBoolean("isFollow");     // Catch: JSONException -> L12
        com.yy.hiyo.relation.base.a r4 = (com.yy.hiyo.relation.base.a) ServiceManagerProxy.getService(com.yy.hiyo.relation.base.a.class);     // Catch: JSONException -> L12
        if (r5 <= 0) goto L15;
        if (r4 == null) goto L15;
        if (r14 == false) goto L10;
        r4.Bd(r5, EPath.PATH_GAME.getValue(), new AbsGamePlayPresenter$roomGameBridge$1$follow$1(r12), new AbsGamePlayPresenter$roomGameBridge$1$follow$2(r12));     // Catch: JSONException -> L12
        goto L15
    L10:
        r4.sO(r5, new AbsGamePlayPresenter$roomGameBridge$1$follow$3(r12), new AbsGamePlayPresenter$roomGameBridge$1$follow$4(r12));     // Catch: JSONException -> L12
    L15:
        return;
    L12:
        e = move-exception;
        com.yy.base.logger.m.e("AbsGamePlayPresenter", e);
    }

    @Override // com.yy.hiyo.game.service.callback.t
    public void I0(@Nullable IComGameCallAppCallBack r3) {
        if (r3 == null) goto L5;
        r3.callGame(((IKTV3dGamePresenter) this.a.getPresenter(IKTV3dGamePresenter.class)).jf());
        return;
    }

    @Override // com.yy.hiyo.game.service.callback.t
    public void J0(int r3) {
        if (this.a.isDestroyed() == false) goto L5;
        return;
    L5:
        com.yy.hiyo.channel.service.bocaigame.b r0 = (com.yy.hiyo.channel.service.bocaigame.b) this.a.getChannel().c3(com.yy.hiyo.channel.service.bocaigame.b.class);
        if (r0 == null) goto L8;
        com.yy.hiyo.channel.service.bocaigame.a r1 = r0.Nh();
    L9:
        if (r1 == null) goto L13;
        r1.b(r3);
        return;
    L13:
        return;
    L8:
        r1 = null;
        goto L9
    }

    @Override // com.yy.hiyo.game.service.callback.t
    public void K0(@Nullable String r3) {
        if (p1.E(r3) == false) goto L5;
        return;
    L5:
        if (this.a.isDestroyed() == true) goto L18;
        JSONObject r4 = com.yy.base.utils.json.a.f(r3);     // Catch: JSONException -> L11
        boolean r1 = r4.has("show");     // Catch: JSONException -> L11
        final int r5 = r4.getInt("show");     // Catch: JSONException -> L11
        if (r1 == false) goto L17;
        final AbsGamePlayPresenter r0 = this.a;     // Catch: JSONException -> L11
        com.yy.base.taskexecutor.u.W(new f(r0, r5));     // Catch: JSONException -> L11
        return;
    L17:
        return;
    L11:
        e = move-exception;
        com.yy.base.logger.m.e("AbsGamePlayPresenter", e);
        return;
    }

    @Override // com.yy.hiyo.game.service.callback.t
    public void L0(@Nullable String r5) {
        if (p1.E(r5) == false) goto L5;
        return;
    L5:
        if (this.a.isDestroyed() == true) goto L21;
        JSONObject r6 = com.yy.base.utils.json.a.f(r5);     // Catch: JSONException -> L13
        boolean r1 = r6.has("uid");     // Catch: JSONException -> L13
        long r2 = r6.getLong("uid");     // Catch: JSONException -> L13
        if (r1 == true) goto L10;
        return;
    L10:
        if (r2 <= 0) goto L20;
        ((ProfileCardPresenter) this.a.getPresenter(ProfileCardPresenter.class)).F3(r2);     // Catch: JSONException -> L13
        return;
    L20:
        return;
    L13:
        e = move-exception;
        com.yy.base.logger.m.e("AbsGamePlayPresenter", e);
        return;
    }

    @Override // com.yy.hiyo.game.service.callback.t
    public void M0(@NotNull String r6, @NotNull IComGameCallAppCallBack r7) {
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.MessageBody.PARAM);
        Intrinsics.checkNotNullParameter(r7, "callback");
        RoomUserInfo r8 = new RoomUserInfo();
        r8.setUid(com.yy.appbase.account.b.n());
        if (this.a.getChannel().getOwnerUid() != com.yy.appbase.account.b.n()) goto L5;
        boolean r0 = true;
    L6:
        r8.setOwner(r0);
        r8.setCanControlGame(this.a.Ef(com.yy.appbase.account.b.n()));
        r7.callGame(r8);
        return;
    L5:
        r0 = false;
        goto L6
    }

    @Override // com.yy.hiyo.game.service.callback.t
    public void N0(@NotNull String r4, @NotNull IComGameCallAppCallBack r5) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.MessageBody.PARAM);
        Intrinsics.checkNotNullParameter(r5, "callback");
        com.yy.base.logger.m.l("AbsGamePlayPresenter", "getRoomViewParams param: %s", new Object[]{r4});
        if (this.a.isDestroyed() == false) goto L5;
        return;
    L5:
        ((AssistGamePresenter) this.a.getPresenter(AssistGamePresenter.class)).pf(r4, r5);
    }

    @Override // com.yy.hiyo.game.service.callback.t
    public void O0(@Nullable String r4) {
        if (p1.E(r4) == false) goto L5;
        return;
    L5:
        if (this.a.isDestroyed() == true) goto L18;
        JSONObject r5 = com.yy.base.utils.json.a.f(r4);     // Catch: JSONException -> L11
        boolean r1 = r5.has("musicName");     // Catch: JSONException -> L11
        String r6 = r5.getString("musicName");     // Catch: JSONException -> L11
        if (r1 == false) goto L17;
        IVirtualGamePresenter r2 = (IVirtualGamePresenter) this.a.getPresenter(IVirtualGamePresenter.class);     // Catch: JSONException -> L11
        Intrinsics.checkNotNullExpressionValue(r6, "musicName");     // Catch: JSONException -> L11
        r2.xf(r6);     // Catch: JSONException -> L11
        return;
    L17:
        return;
    L11:
        e = move-exception;
        com.yy.base.logger.m.e("AbsGamePlayPresenter", e);
        return;
    }

    @Override // com.yy.hiyo.game.service.callback.t
    public void P0(@NotNull final String r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.MessageBody.PARAM);
        final GameComponentLocationBean[] r0 = new GameComponentLocationBean[1];
        Runnable r1 = new o(r0, r4);
        final AbsGamePlayPresenter r5 = this.a;
        com.yy.base.taskexecutor.u.t(r1, new p(r0, r5));
    }

    @Override // com.yy.hiyo.game.service.callback.t
    public void Q0(@Nullable IComGameCallAppCallBack r4) {
        int r0 = this.a.getChannel().M2().a().getLevelInfo().b();
        JSONObject r1 = com.yy.base.utils.json.a.e();
        r1.put("level", r0);
        if (r4 == null) goto L6;
        r4.callGame(r1.toString());
        return;
    }

    @Override // com.yy.hiyo.game.service.callback.t
    @Deprecated
    public void R0(@NotNull CocosProxyType r20, @NotNull String r21, @NotNull IComGameCallAppCallBack r22, @NotNull String r23) {
        Intrinsics.checkNotNullParameter(r20, "type");
        Intrinsics.checkNotNullParameter(r21, RemoteMessageConst.MessageBody.PARAM);
        Intrinsics.checkNotNullParameter(r22, "callback");
        Intrinsics.checkNotNullParameter(r23, "gameCallAppType");
        com.yy.base.logger.m.l("AbsGamePlayPresenter", "onCommonGameReq type:" + r20, new Object[0]);
        if (r20 == CocosProxyType.getChannelConfig) goto L71;
        if (Intrinsics.c(r23, "hg.getChannelConfig") == true) goto L71;
        if (r20 != CocosProxyType.updateGameConfigToHago) goto L10;
    L53:
        com.yy.base.logger.m.l("AbsGamePlayPresenter", "updateGameConfigToHago config:%s, gInfo:%s", new Object[]{r21, this.a.Af()});
        boolean r0 = com.yy.base.utils.json.a.f(r21).optBoolean("showGuideAfterExitChannel", false);     // Catch: JSONException -> L68
        if (this.a.Af() != null) goto L57;
        return;
    L57:
        if (this.a.getChannel() == null) goto L100;
        EnterParam r2 = this.a.getChannel().v();     // Catch: JSONException -> L68
        if (r2 == null) goto L101;
        Intrinsics.e(r2);     // Catch: JSONException -> L68
        EnterParam.c r3 = null;
        String r4 = null;
        if (r0 == false) goto L66;
        GameInfo r5 = this.a.Af();     // Catch: JSONException -> L68
        if (r5 == null) goto L65;
        r4 = r5.gid;     // Catch: JSONException -> L68
    L65:
        r3 = new EnterParam.c(r4);     // Catch: JSONException -> L68
    L66:
        r2.guideGameConfig = r3;     // Catch: JSONException -> L68
        return;
    L101:
        return;
    L100:
        return;
    L68:
        e = move-exception;
        e.printStackTrace();
        com.yy.base.logger.m.d("AbsGamePlayPresenter", "updateGameConfigToHago error!!!:$e", new Object[0]);
        return;
    L10:
        if (Intrinsics.c(r23, "hg.updateGameConfigToHago") == true) goto L53;
        if (r20 != CocosProxyType.shareCurrentChannelToUser) goto L15;
    L48:
        com.yy.base.logger.m.l("AbsGamePlayPresenter", "shareCurrentChannelToUser config:%s", new Object[]{r21});
        JSONObject r1 = com.yy.base.utils.json.a.f(r21);     // Catch: JSONException -> L51
        ((InvitePresenter) this.a.getPresenter(InvitePresenter.class)).Hf(r1.optLong("uid", 0), AbsGamePlayPresenter.rf(this.a), r1.optString("transInfo", ""), null);     // Catch: JSONException -> L51
        return;
    L51:
        e = move-exception;
        e.printStackTrace();
        com.yy.base.logger.m.d("AbsGamePlayPresenter", "updateGameConfigToHago error!!!:$e", new Object[0]);
        return;
    L15:
        if (Intrinsics.c(r23, "hg.shareCurrentChannelToUser") == true) goto L48;
        if (r20 != CocosProxyType.getShareChannelTransInfo) goto L20;
    L42:
        JSONObject r6 = com.yy.base.utils.json.a.e();
        String r7 = g1.d().getString(AbsGamePlayPresenter.rf(this.a), "");
        com.yy.base.logger.m.l("AbsGamePlayPresenter", "getShareChannelTransInfo string:%s", new Object[]{r7});
        r6.put("transInfo", r7);     // Catch: JSONException -> L45
    L47:
        r22.callGame(r6);
        g1.d().edit().remove(AbsGamePlayPresenter.rf(this.a)).apply();
        return;
    L45:
        e = move-exception;
        e.printStackTrace();
        goto L47
    L20:
        if (Intrinsics.c(r23, "hg.getShareChannelTransInfo") == true) goto L42;
        if (r20 != CocosProxyType.sendMsgFromGameToH5) goto L25;
    L41:
        com.yy.appbase.service.c0 r8 = ServiceManagerProxy.d();
        Intrinsics.e(r8);
        ((com.yy.appbase.service.h0) r8.U(com.yy.appbase.service.h0.class)).Ih("", com.yy.appbase.web.h.p, r21);
        return;
    L25:
        if (Intrinsics.c(r23, "hg.sendMsgFromGameToH5") == true) goto L41;
        if (r20 != CocosProxyType.showExtendPanelBtn) goto L30;
    L37:
        JSONObject r9 = com.yy.base.utils.json.a.f(r21);     // Catch: JSONException -> L39
        String r10 = r9.getString(RemoteMessageConst.Notification.URL);     // Catch: JSONException -> L39
        int r11 = r9.getInt("height");     // Catch: JSONException -> L39
        GameOperationPresenter r12 = (GameOperationPresenter) this.a.getPresenter(GameOperationPresenter.class);     // Catch: JSONException -> L39
        Intrinsics.checkNotNullExpressionValue(r10, "panelUrl");     // Catch: JSONException -> L39
        r12.eg(r10, r11);     // Catch: JSONException -> L39
    L84:
        return;
    L30:
        if (Intrinsics.c(r23, "hg.showExtendPanelBtn") == true) goto L37;
        if (r20 != CocosProxyType.showExtendPanel) goto L35;
    L36:
        JSONObject r13 = com.yy.base.utils.json.a.f(r21);     // Catch: JSONException -> L39
        String r14 = r13.getString(RemoteMessageConst.Notification.URL);     // Catch: JSONException -> L39
        int r15 = r13.getInt("height");     // Catch: JSONException -> L39
        boolean r16 = r13.getBoolean("open");     // Catch: JSONException -> L39
        GameOperationPresenter r17 = (GameOperationPresenter) this.a.getPresenter(GameOperationPresenter.class);     // Catch: JSONException -> L39
        Intrinsics.checkNotNullExpressionValue(r14, "panelUrl");     // Catch: JSONException -> L39
        r17.bg(r16, r14, r15);     // Catch: JSONException -> L39
        goto L84
    L35:
        if (Intrinsics.c(r23, "hg.showExtendPanel") == true) goto L36;
        return;
    L39:
        e = move-exception;
        e.printStackTrace();
        return;
    L71:
        if (this.a.getChannel() != null) goto L73;
    L75:
        int r18 = 0;
        boolean r19 = false;
    L77:
        if (this.a.getMvpContext() != 0) goto L79;
    L81:
        int r24 = 0;
    L82:
        com.yy.base.logger.m.l("AbsGamePlayPresenter", "getChannelConfig entry:%d, mode:%d, isNewLudoUser:%b", new Object[]{Integer.valueOf(r18), Integer.valueOf(r24), Boolean.valueOf(r19)});
        r22.callGame(new ChannelConfig(r18, r24, r19));
        return;
    L79:
        if (((com.yy.hiyo.channel.cbase.context.c) this.a.getMvpContext()).Nd() == null) goto L81;
        r24 = ((com.yy.hiyo.channel.cbase.context.c) this.a.getMvpContext()).Nd().mode;
        goto L82
    L73:
        if (this.a.getChannel().v() == null) goto L75;
        r18 = this.a.getChannel().v().entry;
        r19 = this.a.getChannel().v().isLudoNewUser;
        goto L77
    }

    @Override // com.yy.hiyo.game.service.callback.t
    public void S0(@NotNull String r5, @NotNull final IComGameCallAppCallBack r6) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.MessageBody.PARAM);
        Intrinsics.checkNotNullParameter(r6, "callback");
        com.yy.base.logger.m.l("AbsGamePlayPresenter", "operateAppSeat json: %s", new Object[]{r5});
        if (p1.E(r5) == false) goto L5;
        return;
    L5:
        if (this.a.isDestroyed() == true) goto L23;
        h1 r0 = ((com.yy.hiyo.channel.cbase.context.c) this.a.getMvpContext()).getChannel().T2();
        if (r0 != null) goto L19;
        return;
    L19:
    L15:
        e = move-exception;
        com.yy.base.logger.m.e("AbsGamePlayPresenter", e);
        return;
    L11:
        if (com.yy.base.utils.json.a.f(r5).getBoolean("operateAppSeat") == false) goto L13;
        final AbsGamePlayPresenter r2 = this.a;     // Catch: JSONException -> L15
        r0.zc(-1, new h(r2, r6));     // Catch: JSONException -> L15
    L18:
        return;
    L13:
        r0.Yb(new i(r6));     // Catch: JSONException -> L15
        goto L18
    }

    @Override // com.yy.hiyo.game.service.callback.t
    public void T0(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "json");
        com.yy.base.featurelog.d.b("FTVoiceRoom", "show game rule,json:%s", new Object[]{r4});
        if (p1.E(r4) == true) goto L20;
        String r5 = com.yy.base.utils.json.a.f(r4).optString("gameId");     // Catch: JSONException -> L15
        if (p1.E(r5) == true) goto L13;
        com.yy.appbase.service.c0 r0 = ServiceManagerProxy.d();     // Catch: JSONException -> L15
        if (r0 == null) goto L11;
        com.yy.hiyo.game.service.i r1 = (com.yy.hiyo.game.service.i) r0.U(com.yy.hiyo.game.service.i.class);     // Catch: JSONException -> L15
        if (r1 == null) goto L11;
        GameInfo r6 = r1.getGameInfoByGid(r5);     // Catch: JSONException -> L15
    L12:
        this.a.showGameRule(r6);     // Catch: JSONException -> L15
    L11:
        r6 = null;
    L13:
        RoomTrack.INSTANCE.reportGameRuleBtnClick(this.a.e());     // Catch: JSONException -> L15
        return;
    L15:
        e = move-exception;
        com.yy.base.logger.m.e("AbsGamePlayPresenter", e);
        return;
    }

    @Override // com.yy.hiyo.game.service.callback.t
    public void U0(@NotNull String r4, @NotNull IComGameCallAppCallBack r5) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.MessageBody.PARAM);
        Intrinsics.checkNotNullParameter(r5, "callback");
        com.yy.base.logger.m.l("AbsGamePlayPresenter", "getRoomEntry json: %s", new Object[]{r4});
        JSONObject r0 = com.yy.base.utils.json.a.e();     // Catch: JSONException -> L9
        if (this.a.getChannel() != null) goto L6;
        return;
    L6:
        if (this.a.getChannel().v() == null) goto L15;
        r0.put("entry", this.a.getChannel().v().entry);     // Catch: JSONException -> L9
        r5.callGame(r0);     // Catch: JSONException -> L9
        return;
    L15:
        return;
    L9:
        e = move-exception;
        com.yy.base.logger.m.e("AbsGamePlayPresenter", e);
    }

    @Override // com.yy.hiyo.game.service.callback.t
    public void V0() {
        com.yy.base.featurelog.d.b("FTVoiceRoom", "playerHasLeftGame", new Object[0]);
        IGameWrapper r0 = this.a.vf();
        if (r0 == null) goto L6;
        r0.setUserHasLeftGame();
        return;
    }

    @Override // com.yy.hiyo.game.service.callback.t
    public void W0(@NotNull final String r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.MessageBody.PARAM);
        com.yy.base.featurelog.d.b("FTVoiceRoom", "send msg to public screen, param:" + r4, new Object[0]);
        final AbsGamePlayPresenter r0 = this.a;
        com.yy.base.taskexecutor.u.q(new u(r0, r4));
    }

    @Override // com.yy.hiyo.game.service.callback.t
    public void X0() {
        if (this.a.isDestroyed() == false) goto L5;
        return;
    L5:
        ((IVirtualGamePresenter) this.a.getPresenter(IVirtualGamePresenter.class)).yf();
    }

    @Override // com.yy.hiyo.game.service.callback.t
    public void Y0(@Nullable IComGameCallAppCallBack r8) {
        if (this.a.isDestroyed() == false) goto L5;
        return;
    L5:
        Uri r0 = DeepLinkService.a.o();
        String r1 = "";
        if (r0 == null) goto L17;
        String r2 = r0.toString();
        Intrinsics.checkNotNullExpressionValue(r2, "uri.toString()");
        if (kotlin.text.h.U(r2, "voiceRoom/myRoom", false, 2, null) == false) goto L10;
    L13:
        String r3 = r0.getQueryParameter("gameExtend");
        if (r3 == null) goto L17;
        r1 = r3;
        goto L17
    L10:
        if (kotlin.text.h.U(r2, "voiceRoom/room", false, 2, null) == true) goto L13;
        if (kotlin.text.h.U(r2, "channel/exactlyChannel", false, 2, null) == true) goto L13;
    L17:
        GameExtendMsg r4 = new GameExtendMsg("deeplink", r1);
        if (r8 == null) goto L21;
        r8.callGame(r4);
        return;
    }

    @Override // com.yy.hiyo.game.service.callback.t
    public void Z0(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.PARAM);
    }

    @Override // com.yy.hiyo.game.service.callback.t
    public void a1(@NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.MessageBody.PARAM);
        com.yy.base.logger.m.l("AbsGamePlayPresenter", "operateRoomSelfMic param", new Object[]{r5});
        if (this.a.isDestroyed() == false) goto L6;
        return;
    L6:
        if (com.yy.base.utils.r.e(r5) == true) goto L14;
        ((AssistGamePresenter) this.a.getPresenter(AssistGamePresenter.class)).uf(com.yy.base.utils.json.a.f(r5).getBoolean("open"));     // Catch: JSONException -> L9
        return;
    L9:
        e = move-exception;
        com.yy.base.logger.m.c("AbsGamePlayPresenter", "operateRoomSelfMic json ex: %s", e, new Object[0]);
        return;
    }

    @Override // com.yy.hiyo.game.service.callback.t
    public void b1(@NotNull String r7, @NotNull IComGameCallAppCallBack r8) {
        Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.MessageBody.PARAM);
        Intrinsics.checkNotNullParameter(r8, "callback");
        com.yy.base.logger.m.l("AbsGamePlayPresenter", "checkFollowStatus json: %s", new Object[]{r7});
        if (p1.E(r7) == false) goto L18;
        return;
    L18:
        long r4 = com.yy.base.utils.json.a.f(r7).optLong("uid", 0);     // Catch: JSONException -> L14
        com.yy.hiyo.relation.base.a r9 = (com.yy.hiyo.relation.base.a) ServiceManagerProxy.getService(com.yy.hiyo.relation.base.a.class);     // Catch: JSONException -> L14
        if (r4 <= 0) goto L17;
        if (r9 == null) goto L17;
        RelationInfo r10 = r9.zE(r4);     // Catch: JSONException -> L14
        JSONObject r0 = com.yy.base.utils.json.a.e();     // Catch: JSONException -> L11
        r0.put("isFollow", r10.isFollow());     // Catch: JSONException -> L11
        r8.callGame(r0);     // Catch: JSONException -> L11
    L11:
        e = move-exception;
        com.yy.base.logger.m.e("AbsGamePlayPresenter", e);     // Catch: JSONException -> L14
    L17:
        return;
    L14:
        e = move-exception;
        com.yy.base.logger.m.e("AbsGamePlayPresenter", e);
    }

    @Override // com.yy.hiyo.game.service.callback.t
    public void c1(@NotNull final String r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.MessageBody.PARAM);
        final String[] r0 = new String[1];
        Runnable r1 = new q(r0, r4);
        final AbsGamePlayPresenter r5 = this.a;
        com.yy.base.taskexecutor.u.t(r1, new r(r5, r0));
    }

    @Override // com.yy.hiyo.game.service.callback.t
    public void d1(@NotNull String r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "json");
        AbsGamePlayPresenter.sf(this.a, r2, r3);
    }

    @Override // com.yy.hiyo.game.service.callback.t
    public void e1(@NotNull String r7) {
        Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.MessageBody.PARAM);
        com.yy.base.logger.m.l("AbsGamePlayPresenter", "notifyGameSeat json: %s", new Object[]{r7});
        if (this.a.isDestroyed() == false) goto L6;
        return;
    L6:
        if (p1.E(r7) == false) goto L13;
        return;
    L13:
        boolean r1 = com.yy.base.utils.json.a.f(r7).optBoolean("inSeat", false);     // Catch: Exception -> L10
        this.a.xf().a = r1;     // Catch: Exception -> L10
        ((GameOperationPresenter) this.a.getPresenter(GameOperationPresenter.class)).Rf(r1);     // Catch: Exception -> L10
        return;
    L10:
        e = move-exception;
        com.yy.base.logger.m.c("AbsGamePlayPresenter", "param %s", e, new Object[]{r7});
    }

    @Override // com.yy.hiyo.game.service.callback.t
    public void f1(@NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.MessageBody.PARAM);
        com.yy.base.logger.m.l("AbsGamePlayPresenter", "changeGameContainerViewSize param: %s", new Object[]{r5});
        if (this.a.isDestroyed() == false) goto L6;
        return;
    L6:
        if (com.yy.base.utils.r.e(r5) == true) goto L14;
        ((AssistGamePresenter) this.a.getPresenter(AssistGamePresenter.class)).mf(com.yy.base.utils.json.a.f(r5).getBoolean("fullSize"));     // Catch: JSONException -> L9
        return;
    L9:
        e = move-exception;
        com.yy.base.logger.m.c("AbsGamePlayPresenter", "changeGameContainerViewSize json ex: %s", e, new Object[0]);
        return;
    }

    @Override // com.yy.hiyo.game.service.callback.t
    public void g1(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.MessageBody.PARAM);
        com.yy.base.logger.m.l("AbsGamePlayPresenter", "notifyGameStatus json: %s", new Object[]{r4});
        if (p1.E(r4) == false) goto L10;
        return;
    L10:
        JSONObject r5 = com.yy.base.utils.json.a.f(r4);     // Catch: Exception -> L7
        this.a.xf().b = r5.optInt("status");     // Catch: Exception -> L7
        this.a.zf().c(this.a.xf().b);     // Catch: Exception -> L7
        return;
    L7:
        e = move-exception;
        com.yy.base.logger.m.e("AbsGamePlayPresenter", e);
    }

    @Override // com.yy.hiyo.game.service.callback.t
    @Nullable
    public com.yy.hiyo.game.service.callback.a h1() {
        return (com.yy.hiyo.game.service.callback.a) this.a.getPresenter(ICampGamePresenter.class);
    }

    @Override // com.yy.hiyo.game.service.callback.t
    public void j0() {
        if (this.a.isDestroyed() == false) goto L5;
        return;
    L5:
        ((IRevenueToolsModulePresenter) ((com.yy.hiyo.channel.cbase.context.c) this.a.getMvpContext()).getPresenter(IRevenueToolsModulePresenter.class)).yf(9);
    }

    @Override // com.yy.hiyo.game.service.callback.t
    public void k0(final long r3) {
        final AbsGamePlayPresenter r0 = this.a;
        com.yy.base.taskexecutor.u.W(new k(r0, r3));
    }

    @Override // com.yy.hiyo.game.service.callback.t
    public void l0(@NotNull String r2, @NotNull IComGameCallAppCallBack r3) {
        Intrinsics.checkNotNullParameter(r2, "json");
        Intrinsics.checkNotNullParameter(r3, "callback");
        List<MicStatusBean> r4 = this.a.Bf();
        AbsGamePlayPresenter.tf(this.a, r4, r3);
    }

    @Override // com.yy.hiyo.game.service.callback.t
    public void m0(@Nullable IComGameCallAppCallBack r4) {
        boolean r0 = ((IKTV3dGamePresenter) this.a.getPresenter(IKTV3dGamePresenter.class)).lf();
        JSONObject r1 = com.yy.base.utils.json.a.e();
        r1.put("open", r0);
        if (r4 == null) goto L6;
        r4.callGame(r1.toString());
        return;
    }

    @Override // com.yy.hiyo.game.service.callback.t
    public void n0(@Nullable String r4) {
        if (p1.E(r4) == false) goto L5;
        return;
    L5:
        if (this.a.isDestroyed() == true) goto L20;
        final List r5 = com.yy.base.utils.json.a.i(r4, SoundSpaceBean.class);     // Catch: IllegalStateException -> L11 Throwable -> L13
        Intrinsics.checkNotNullExpressionValue(r5, "list");     // Catch: IllegalStateException -> L11 Throwable -> L13
        if ((!r5.isEmpty()) == false) goto L19;
        final AbsGamePlayPresenter r1 = this.a;     // Catch: IllegalStateException -> L11 Throwable -> L13
        com.yy.base.taskexecutor.u.W(new g(r1, r5));     // Catch: IllegalStateException -> L11 Throwable -> L13
        return;
    L19:
        return;
    L13:
        e = move-exception;
        com.yy.base.logger.m.e("AbsGamePlayPresenter", e);
        return;
    }

    @Override // com.yy.hiyo.game.service.callback.t
    @NotNull
    public com.yy.hiyo.game.service.callback.interactiveGame.a o0() {
        com.yy.hiyo.mvp.base.e r0 = this.a.getPresenter(InteractiveGameFuncPresenter.class);
        Intrinsics.checkNotNullExpressionValue(r0, "getPresenter(Interactive…uncPresenter::class.java)");
        return (com.yy.hiyo.game.service.callback.interactiveGame.a) r0;
    }

    @Override // com.yy.hiyo.game.service.callback.t
    public void p0(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "json");
        com.yy.base.featurelog.d.b("FTVoiceRoom", "show game showGameRuleList,json:%s", new Object[]{r4});
        if (p1.E(r4) == true) goto L13;
        String r5 = com.yy.base.utils.json.a.f(r4).optString("gameId");     // Catch: JSONException -> L8
        if (p1.E(r5) == true) goto L14;
        com.yy.appbase.service.c0 r0 = ServiceManagerProxy.d();     // Catch: JSONException -> L8
        Intrinsics.e(r0);     // Catch: JSONException -> L8
        this.a.showGameRuleViewPage(((com.yy.hiyo.game.service.i) r0.U(com.yy.hiyo.game.service.i.class)).getGameInfoByGid(r5));     // Catch: JSONException -> L8
        return;
    L14:
        return;
    L8:
        e = move-exception;
        com.yy.base.logger.m.e("AbsGamePlayPresenter", e);
        return;
    }

    @Override // com.yy.hiyo.game.service.callback.t
    public void q0(@Nullable String r3) {
        if (p1.E(r3) == false) goto L5;
        return;
    L5:
        if (this.a.isDestroyed() == true) goto L18;
        final List r4 = com.yy.base.utils.json.a.i(r3, VirtualRoomViewBean.class);     // Catch: JSONException -> L11
        Intrinsics.checkNotNullExpressionValue(r4, "list");     // Catch: JSONException -> L11
        if ((!r4.isEmpty()) == false) goto L17;
        final AbsGamePlayPresenter r0 = this.a;     // Catch: JSONException -> L11
        com.yy.base.taskexecutor.u.W(new n(r0, r4));     // Catch: JSONException -> L11
        return;
    L17:
        return;
    L11:
        e = move-exception;
        com.yy.base.logger.m.e("AbsGamePlayPresenter", e);
        return;
    }

    @Override // com.yy.hiyo.game.service.callback.t
    public void r0(@Nullable String r5) {
        if (p1.E(r5) == false) goto L5;
        return;
    L5:
        if (this.a.isDestroyed() == true) goto L21;
        JSONObject r6 = com.yy.base.utils.json.a.f(r5);     // Catch: JSONException -> L13
        boolean r1 = r6.has("uid");     // Catch: JSONException -> L13
        long r2 = r6.getLong("uid");     // Catch: JSONException -> L13
        if (r1 == true) goto L10;
        return;
    L10:
        if (r2 <= 0) goto L20;
        this.a.getChannel().T2().f2(r2, new b(r2, this.a));     // Catch: JSONException -> L13
        return;
    L20:
        return;
    L13:
        e = move-exception;
        com.yy.base.logger.m.e("AbsGamePlayPresenter", e);
        return;
    }

    @Override // com.yy.hiyo.game.service.callback.t
    public void s0(@NotNull String r10, @NotNull IComGameCallAppCallBack r11) {
        Intrinsics.checkNotNullParameter(r10, RemoteMessageConst.MessageBody.PARAM);
        Intrinsics.checkNotNullParameter(r11, "callback");
        boolean r0 = true;
        com.yy.base.logger.m.l("AbsGamePlayPresenter", "forbidMic json: %s", new Object[]{r10});
        if (p1.E(r10) == false) goto L5;
        return;
    L5:
        if (this.a.isDestroyed() == false) goto L8;
        return;
    L8:
        if (((com.yy.hiyo.channel.cbase.context.c) this.a.getMvpContext()).getChannel().D3() != null) goto L21;
        return;
    L21:
        JSONObject r12 = com.yy.base.utils.json.a.f(r10);     // Catch: JSONException -> L18
        boolean r1 = r12.optBoolean("isForbid");     // Catch: JSONException -> L18
        long r7 = r12.optLong("uid", 0);     // Catch: JSONException -> L18
        if (r7 == 0) goto L24;
        com.yy.hiyo.channel.base.service.t0 r13 = this.a.getChannel().D3();     // Catch: JSONException -> L18
        if (r1 == false) goto L16;
        r0 = false;
    L16:
        r13.f4(r7, r0, new a(r7, r1, r11));     // Catch: JSONException -> L18
        return;
    L24:
        return;
    L18:
        e = move-exception;
        com.yy.base.logger.m.e("AbsGamePlayPresenter", e);
    }

    @Override // com.yy.hiyo.game.service.callback.t
    public void t0(@Nullable String r1, @Nullable IComGameCallAppCallBack r2) {
        ((IKTV3dGamePresenter) this.a.getPresenter(IKTV3dGamePresenter.class)).mf();
    }

    @Override // com.yy.hiyo.game.service.callback.t
    public void u0(@NotNull final GameInfo r4, @NotNull final String r5) {
        Intrinsics.checkNotNullParameter(r4, "gameInfo");
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.MessageBody.PARAM);
        com.yy.base.featurelog.d.b("FTVoiceRoom", "open image share dialog, param:" + r5, new Object[0]);
        final AbsGamePlayPresenter r0 = this.a;
        com.yy.base.taskexecutor.u.q(new s(r5, r0, r4));
    }

    @Override // com.yy.hiyo.game.service.callback.t
    public void v0(@Nullable String r3) {
        if (p1.E(r3) == false) goto L5;
        return;
    L5:
        if (this.a.isDestroyed() == true) goto L18;
        JSONObject r4 = com.yy.base.utils.json.a.f(r3);     // Catch: JSONException -> L11
        boolean r1 = r4.has("clean");     // Catch: JSONException -> L11
        final boolean r5 = r4.getBoolean("clean");     // Catch: JSONException -> L11
        if (r1 == false) goto L17;
        final AbsGamePlayPresenter r0 = this.a;     // Catch: JSONException -> L11
        com.yy.base.taskexecutor.u.W(new e(r0, r5));     // Catch: JSONException -> L11
        return;
    L17:
        return;
    L11:
        e = move-exception;
        com.yy.base.logger.m.e("AbsGamePlayPresenter", e);
        return;
    }

    @Override // com.yy.hiyo.game.service.callback.t
    public void w0(@Nullable String r3) {
        if (p1.E(r3) == false) goto L5;
        return;
    L5:
        if (this.a.isDestroyed() == true) goto L18;
        JSONObject r4 = com.yy.base.utils.json.a.f(r3);     // Catch: JSONException -> L11
        boolean r1 = r4.has("show");     // Catch: JSONException -> L11
        final int r5 = r4.getInt("show");     // Catch: JSONException -> L11
        if (r1 == false) goto L17;
        final AbsGamePlayPresenter r0 = this.a;     // Catch: JSONException -> L11
        com.yy.base.taskexecutor.u.W(new t(r0, r5));     // Catch: JSONException -> L11
        return;
    L17:
        return;
    L11:
        e = move-exception;
        com.yy.base.logger.m.e("AbsGamePlayPresenter", e);
        return;
    }

    @Override // com.yy.hiyo.game.service.callback.t
    public void x0(@NotNull String r7) {
        Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.MessageBody.PARAM);
        com.yy.base.logger.m.l("AbsGamePlayPresenter", "changeRoomBackground json: %s", new Object[]{r7});
        if (this.a.isDestroyed() == false) goto L6;
        return;
    L6:
        if (p1.E(r7) == false) goto L15;
        return;
    L15:
        String r8 = com.yy.base.utils.json.a.f(r7).optString("bgUrl", "");     // Catch: JSONException -> L12
        if (com.yy.base.utils.r.e(r8) == true) goto L17;
        String r9 = r8 + x1.v(a1.f().m(), a1.f().e(), true);     // Catch: JSONException -> L12
        com.yy.base.logger.m.l("AbsGamePlayPresenter", "changeRoomBackground bgUrl: %s", new Object[]{r9});     // Catch: JSONException -> L12
        ((ThemePresenter) this.a.getPresenter(ThemePresenter.class)).Q9().q(new com.yy.hiyo.channel.base.bean.theme.a(r9));     // Catch: JSONException -> L12
        ((RoomGamePublicScreenBgPresenter) this.a.getPresenter(RoomGamePublicScreenBgPresenter.class)).kf(r9);     // Catch: JSONException -> L12
        return;
    L17:
        return;
    L12:
        e = move-exception;
        com.yy.base.logger.m.e("AbsGamePlayPresenter", e);
    }

    @Override // com.yy.hiyo.game.service.callback.t
    public void y0(@NotNull String r7) {
        String r0 = "";
        Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.MessageBody.PARAM);
        com.yy.base.logger.m.l("AbsGamePlayPresenter", "changeRoomGame json: %s", new Object[]{r7});
        if (p1.E(r7) == false) goto L36;
        return;
    L36:
        String r8 = com.yy.base.utils.json.a.f(r7).optString("gid", "");     // Catch: JSONException -> L7
        Intrinsics.checkNotNullExpressionValue(r8, "jo.optString(\"gid\", \"\")");     // Catch: JSONException -> L7
        r0 = r8;
    L10:
        if (com.yy.base.utils.r.e(r0) == false) goto L13;
        com.yy.base.logger.m.d("AbsGamePlayPresenter", "changeRoomGame gid empty", new Object[0]);
        return;
    L13:
        com.yy.hiyo.game.service.i r9 = (com.yy.hiyo.game.service.i) ServiceManagerProxy.getService(com.yy.hiyo.game.service.i.class);
        if (r9 == null) goto L38;
        GameInfo r2 = r9.getGameInfoByGid(r0);
        if (r2 != null) goto L19;
        com.yy.base.logger.m.d("AbsGamePlayPresenter", "changeRoomGame gameInfo null, gid:%s", new Object[]{r0});
        return;
    L19:
        com.yy.hiyo.channel.base.service.plugin.a r1 = this.a.getChannel().R2();
        if (r1 != null) goto L23;
        com.yy.base.logger.m.d("AbsGamePlayPresenter", "changeRoomGame pluginService null", new Object[0]);
        return;
    L23:
        GameInfo r10 = r9.getGameInfoByGid(r1.yf().getPluginId());
        if (r10 != null) goto L28;
        com.yy.base.logger.m.d("AbsGamePlayPresenter", "changeRoomGame currentGameInfo null", new Object[0]);
        return;
    L28:
        if (p1.k(r10.gid, r2.gid) == false) goto L32;
        com.yy.base.logger.m.l("AbsGamePlayPresenter", "changeRoomGame the same game.", new Object[0]);
        return;
    L32:
        if (t() == false) goto L34;
        E();
        return;
    L34:
        String r11 = r10.getGname();
        Intrinsics.checkNotNullExpressionValue(r11, "currentGameInfo.gname");
        D(r11, r2);
        return;
    L38:
        return;
    L7:
        e = move-exception;
        com.yy.base.logger.m.e("AbsGamePlayPresenter", e);
        goto L10
    }

    @Override // com.yy.hiyo.game.service.callback.t
    public void z0(@NotNull String r7, @NotNull IComGameCallAppCallBack r8) {
        Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.MessageBody.PARAM);
        Intrinsics.checkNotNullParameter(r8, "callback");
        com.yy.base.logger.m.l("AbsGamePlayPresenter", "queryChannelInfoById param: %s", new Object[]{r7});
        if (com.yy.base.utils.r.e(r7) == true) goto L15;
        JSONArray r9 = com.yy.base.utils.json.a.f(r7).getJSONArray("channelIds");     // Catch: JSONException -> L9
        HashSet<String> r0 = new HashSet(r9.length());     // Catch: JSONException -> L9
        int r3 = r9.length();     // Catch: JSONException -> L9
        int r4 = 0;
    L5:
        if (r4 >= r3) goto L7;
        r0.add(r9.getString(r4));     // Catch: JSONException -> L9
        r4 = r4 + 1;     // Catch: JSONException -> L9
        goto L5
    L7:
        com.yy.appbase.service.c0 r10 = ServiceManagerProxy.d();     // Catch: JSONException -> L9
        Intrinsics.e(r10);     // Catch: JSONException -> L9
        ((com.yy.hiyo.channel.base.l) r10.U(com.yy.hiyo.channel.base.l.class)).DK(r0, new c(r8));     // Catch: JSONException -> L9
        return;
    L9:
        e = move-exception;
        com.yy.base.logger.m.c("AbsGamePlayPresenter", "notifyAssistGameStateAndMemberList json ex: %s", e, new Object[0]);
        return;
    }
}
