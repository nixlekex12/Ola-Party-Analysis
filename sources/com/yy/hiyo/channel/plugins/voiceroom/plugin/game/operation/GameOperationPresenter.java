package com.yy.hiyo.channel.plugins.voiceroom.plugin.game.operation;

import android.content.Context;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.dialog.g0;
import com.yy.appbase.ui.dialog.h0;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.framework.core.v;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.EntryInfo;
import com.yy.hiyo.channel.base.FirstEntType;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelExtInfo;
import com.yy.hiyo.channel.base.bean.GameOperationData;
import com.yy.hiyo.channel.base.bean.ThemeItemBean;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.service.e0;
import com.yy.hiyo.channel.base.service.j0;
import com.yy.hiyo.channel.base.service.y;
import com.yy.hiyo.channel.base.service.z;
import com.yy.hiyo.channel.cbase.publicscreen.callback.IPublicScreenModulePresenter;
import com.yy.hiyo.channel.cbase.publicscreen.msg.PureTextMsg;
import com.yy.hiyo.channel.component.topbar.TopPresenter;
import com.yy.hiyo.channel.plugins.voiceroom.common.game.IGameOperationPresenter;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.assistgame.operation.AssistGameWebPresenter;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.game.GamePlayPresenter;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.game.f0;
import com.yy.hiyo.channel.service.assistgame.GameOperationService;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.module.appcallgamemodle.AppNotifyGameDefine;
import com.yy.weight.YYPlaceHolderView;
import java.util.Calendar;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.room.api.rrec.GameConveneStatus;
import net.ihago.room.api.rrec.MeetupNotify;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class GameOperationPresenter extends IGameOperationPresenter implements com.yy.hiyo.channel.cbase.context.e {

    @NotNull
    public static final a z = null;

    @Nullable
    private p h;
    private boolean i;
    private boolean j;
    private boolean k;
    private boolean l;

    @NotNull
    private String m;
    private int n;

    @NotNull
    private final com.yy.base.event.kvo.helper.a o;

    @NotNull
    private final kotlin.j p;

    @NotNull
    private final kotlin.j q;

    @Nullable
    private GiftEffectLimitPopWindow r;

    @NotNull
    private final f s;

    @NotNull
    private final h t;

    @NotNull
    private final g u;

    @NotNull
    private final Runnable v;

    @Nullable
    private r w;

    @NotNull
    private final Runnable x;

    @NotNull
    private final e y;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements h0 {
        final /* synthetic */ GameOperationPresenter a;

        b(GameOperationPresenter r1) {
            this.a = r1;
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
            Message r0 = Message.obtain();
            r0.what = com.yy.appbase.a.d.y0;
            r0.obj = this.a.getChannel().R2().yf().getId();
            v.r().v(r0);
        }
    }

    public static final class c implements h0 {
        final /* synthetic */ String a;

        c(String r1) {
            this.a = r1;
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
            EnterParam r0 = EnterParam.obtain(this.a, 163);
            r0.entryInfo = new EntryInfo(FirstEntType.INSIDE_CHANNEL, "8", null, 4, null);
            Message r1 = Message.obtain();
            r1.what = com.yy.appbase.a.d.f;
            r1.obj = r0;
            v.r().v(r1);
        }
    }

    public static final class d implements h0 {
        private final String a;
        final /* synthetic */ GameOperationPresenter b;

        d(GameOperationPresenter r1) {
            this.b = r1;
            this.a = r1.getChannel().R2().yf().getPluginId();
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onCancel() {
            com.yy.base.logger.m.l("GameOperationPresenter", "clickCloseGame onCancel", new Object[0]);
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
            if (this.b.isDestroyed() == false) goto L5;
            return;
        L5:
            com.yy.base.logger.m.l("GameOperationPresenter", "clickCloseGame onOk", new Object[0]);
            ((GamePlayPresenter) this.b.getPresenter(GamePlayPresenter.class)).hd(AppNotifyGameDefine.NotifyVoiceRoomPreMinimize, "");
            com.yy.hiyo.channel.base.service.plugin.a r0 = this.b.getChannel().R2();
            if (r0 == null) goto L9;
            r0.Dc(null);
            return;
        }
    }

    public static final class e implements r.a {
        final /* synthetic */ GameOperationPresenter a;

        e(GameOperationPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.game.operation.r.a
        public void a() {
            GameOperationPresenter.tf(this.a);
        }
    }

    public static final class f implements y.b {
        final /* synthetic */ GameOperationPresenter a;

        f(GameOperationPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.y.b
        public /* synthetic */ void Hc(String r1, long r2) {
            z.b(this, r1, r2);
        }

        @Override // com.yy.hiyo.channel.base.service.y.b
        public /* synthetic */ void aa(String r1, String r2) {
            z.d(this, r1, r2);
        }

        @Override // com.yy.hiyo.channel.base.service.y.b
        public /* synthetic */ void e4(String r1, List r2) {
            z.c(this, r1, r2);
        }

        @Override // com.yy.hiyo.channel.base.service.y.b
        public void g5(@Nullable String r1, @Nullable ChannelDetailInfo r2) {
            GameOperationPresenter.sf(this.a, false);
        }

        @Override // com.yy.hiyo.channel.base.service.y.b
        public /* synthetic */ void g9(String r1, com.yy.hiyo.channel.base.bean.p r2, List r3, List r4, ThemeItemBean r5) {
            z.e(this, r1, r2, r3, r4, r5);
        }
    }

    public static final class g implements f0 {
        final /* synthetic */ GameOperationPresenter a;

        g(GameOperationPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.game.f0
        public void a(int r4) {
            if (r4 != 1) goto L5;
            GameOperationPresenter.Af(this.a, true);
            if (GameOperationPresenter.wf(this.a) == false) goto L11;
            GameOperationPresenter.Cf(this.a);
        L11:
            GameOperationPresenter.Hf(this.a, false, 1, null);
            GameOperationPresenter.rf(this.a);
            u.Y(GameOperationPresenter.uf(this.a));
            return;
        L5:
            if (r4 != 2) goto L11;
            GameOperationPresenter.Af(this.a, false);
            goto L11
        }
    }

    public static final class h implements com.yy.hiyo.proto.callback.f<MeetupNotify> {
        final /* synthetic */ GameOperationPresenter a;

        h(GameOperationPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ long Yz() {
            return com.yy.hiyo.proto.notify.a.c(this);
        }

        public void a(@NotNull MeetupNotify r5) {
            Intrinsics.checkNotNullParameter(r5, "notify");
            if (r5.uri.getValue() != MeetupNotify.URI.REPORT_GAME_CONVENE_STATUS.getValue()) goto L13;
            com.yy.base.logger.m.l("GameOperationPresenter", "MeetupNotify: " + r5.report_game_convene_status_msg, new Object[0]);
            GameOperationPresenter r0 = this.a;
            Integer r6 = r5.report_game_convene_status_msg.status;
            int r2 = GameConveneStatus.GAME_CONVENE_STATUS_CONVENING.getValue();
            if (r6 != null) goto L8;
        L10:
            boolean r7 = false;
        L11:
            GameOperationPresenter.Bf(r0, r7);
            GameOperationPresenter.Hf(this.a, false, 1, null);
            return;
        L8:
            if (r6.intValue() != r2) goto L10;
            r7 = true;
            goto L11
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean g0() {
            return com.yy.hiyo.proto.callback.e.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        @NotNull
        public String h1() {
            return "net.ihago.room.api.rrec";
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean od() {
            return com.yy.hiyo.proto.notify.a.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* bridge */ /* synthetic */ void u(Object r1) {
            a((MeetupNotify) r1);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ Class zJ() {
            return com.yy.hiyo.proto.notify.a.b(this);
        }
    }

    static {
        z = new a(null);
    }

    public GameOperationPresenter() {
        this.m = "";
        this.o = new com.yy.base.event.kvo.helper.a(this);
        this.p = kotlin.k.b(new GameOperationPresenter$service$2(this));
        this.q = kotlin.k.b(new GameOperationPresenter$mModel$2(this));
        this.s = new f(this);
        this.t = new h(this);
        this.u = new g(this);
        this.v = new com.yy.hiyo.channel.plugins.voiceroom.plugin.game.operation.b(this);
        this.x = new com.yy.hiyo.channel.plugins.voiceroom.plugin.game.operation.c(this);
        this.y = new e(this);
    }

    public static final /* synthetic */ void Af(GameOperationPresenter r0, boolean r1) {
        r0.j = r1;
    }

    public static final /* synthetic */ void Bf(GameOperationPresenter r0, boolean r1) {
        r0.i = r1;
    }

    public static final /* synthetic */ void Cf(GameOperationPresenter r0) {
        r0.gg();
    }

    private static final void Df(GameOperationPresenter r19) {
        Intrinsics.checkNotNullParameter(r19, "this$0");
        if (r19.isDestroyed() == true) goto L19;
        p r1 = r19.h;
        if (r1 == null) goto L11;
        View r2 = r1.getChangeRoomView();
        if (r2 == null) goto L11;
        if (r2.getVisibility() != 0) goto L11;
        boolean r3 = true;
    L12:
        if (r3 == false) goto L20;
        p r4 = r19.h;
        if (r4 == null) goto L16;
        View r5 = r4.getChangeRoomView();
    L17:
        View r6 = r5;
        Intrinsics.e(r6);
        FragmentActivity r7 = ((com.yy.hiyo.channel.cbase.context.c) r19.getMvpContext()).getContext();
        Intrinsics.checkNotNullExpressionValue(r7, "mvpContext.context");
        String r8 = x0.k(R.string.tips_assist_game_change_room_guide);
        Intrinsics.checkNotNullExpressionValue(r8, "getString(R.string.tips_…t_game_change_room_guide)");
        com.yy.appbase.ui.widget.bubble.a.d(r6, r7, r8, com.yy.base.utils.i.e("#00d672"), 3000, 0, w0.d(5.0f), 4, 2, 0, 0, 0, null, 7680, null);
        d1.u("assist_game_change_room_tips", false);
        return;
    L16:
        r5 = null;
        goto L17
    L20:
        return;
    L11:
        r3 = false;
        goto L12
    }

    private final void Ef() {
        p r0 = this.h;
        boolean r2 = false;
        if (r0 == null) goto L9;
        View r1 = r0.getChangeRoomView();
        if (r1 == null) goto L9;
        if (r1.getVisibility() != 0) goto L9;
        r2 = true;
    L9:
        if (r2 == true) goto L11;
        return;
    L11:
        if (d1.g("assist_game_change_room_tips", true) == false) goto L15;
        u.X(this.v, 20000);
        return;
    }

    private final void Ff() {
        boolean r1 = false;
        if (B() != 102) goto L8;
        p r0 = this.h;
        if (r0 == null) goto L22;
    L6:
        r0.setChangeRoomShow(r1);
        return;
    L22:
        return;
    L8:
        if (Vf() == false) goto L13;
        r0 = this.h;
        if (r0 != null) goto L6;
        return;
    L13:
        if (this.j == true) goto L15;
    L19:
        r0 = this.h;
        if (r0 == null) goto L26;
        r1 = true;
        goto L6
    L26:
        return;
    L15:
        if (((GamePlayPresenter) getPresenter(GamePlayPresenter.class)).Xf().a == false) goto L19;
        r0 = this.h;
        if (r0 != null) goto L6;
    }

    private final void Gf(final boolean r2) {
        com.yy.weight.extensions.k.w(this, new GameOperationPresenter$checkShowView$1(this, r2));
    }

    static /* synthetic */ void Hf(GameOperationPresenter r0, boolean r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L5;
        r1 = true;
    L5:
        r0.Gf(r1);
    }

    private static final void Jf(GameOperationPresenter r9, String r10) {
        Intrinsics.checkNotNullParameter(r9, "this$0");
        if (com.yy.base.utils.r.e(r10) == false) goto L6;
        new com.yy.framework.core.ui.dialog.frame.h(((com.yy.hiyo.channel.cbase.context.c) r9.getMvpContext()).getContext()).x(new com.yy.appbase.ui.dialog.f0(x0.k(R.string.tip_create_game_room), x0.k(R.string.dialog_ok), x0.k(R.string.contact_dialog_cancel), true, new b(r9)));
        return;
    L6:
        if (Intrinsics.c(r10, "-1") == true) goto L10;
        new com.yy.framework.core.ui.dialog.frame.h(((com.yy.hiyo.channel.cbase.context.c) r9.getMvpContext()).getContext()).x(new com.yy.appbase.ui.dialog.f0(x0.k(R.string.tips_assist_game_change_room), x0.k(R.string.dialog_ok), x0.k(R.string.contact_dialog_cancel), true, new c(r10)));
        return;
    }

    private final void Of() {
        u.Y(this.x);
        r r0 = this.w;
        if (r0 == null) goto L10;
        p r1 = this.h;
        if (r1 == null) goto L7;
        int[] r2 = r1.getIconLocation();
    L8:
        r0.e(r2, new com.yy.hiyo.channel.plugins.voiceroom.plugin.game.operation.d(this));
        return;
    L7:
        r2 = null;
        goto L8
    }

    private static final void Pf(GameOperationPresenter r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        ((com.yy.hiyo.channel.cbase.context.c) r1.getMvpContext()).getDialogLinkManager().a();
    }

    private static final void Qf(GameOperationPresenter r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r1.w == null) goto L6;
        r1.Of();
        return;
    }

    private final GameOperationService Sf() {
        return (GameOperationService) this.q.getValue();
    }

    private final String Tf() {
        if (this.i == false) goto L6;
        return "1";
    L6:
        if (this.j == false) goto L8;
        return "2";
    L8:
        return "3";
    }

    private final j0 Uf() {
        return (j0) this.p.getValue();
    }

    private final boolean Vf() {
        if (Wf() == true) goto L5;
    L7:
        com.yy.hiyo.channel.base.service.d1 r0 = getChannel().t3();
        if (r0 != null) goto L10;
    L12:
        boolean r1 = false;
    L13:
        if (r1 == true) goto L23;
        com.yy.hiyo.channel.base.service.d1 r2 = getChannel().t3();
        if (r2 != null) goto L17;
    L19:
        boolean r3 = false;
    L20:
        if (r3 == true) goto L23;
        return false;
    L17:
        if (r2.N() != true) goto L19;
        r3 = true;
    L23:
        return true;
    L10:
        if (r0.O(com.yy.appbase.account.b.n()) != true) goto L12;
        r1 = true;
        goto L13
    L5:
        if (B() == 102) goto L7;
        return false;
    }

    private final boolean Wf() {
        if (getChannel().t().baseInfo.enterMode != 2) goto L5;
        return true;
    L5:
        return false;
    }

    private final boolean Xf() {
        if (B() != 102) goto L11;
        com.yy.hiyo.channel.service.bocaigame.b r0 = (com.yy.hiyo.channel.service.bocaigame.b) getChannel().c3(com.yy.hiyo.channel.service.bocaigame.b.class);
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

    private static final void ag(GameOperationPresenter r3, com.yy.hiyo.channel.cbase.context.c r4, Boolean r5) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        Intrinsics.checkNotNullParameter(r4, "$mvpContext");
        Intrinsics.checkNotNullExpressionValue(r5, RemoteMessageConst.DATA);
        r3.i = r5.booleanValue();
        boolean r0 = true;
        ChannelExtInfo r1 = null;
        Hf(r3, false, 1, null);
        ChannelDetailInfo r2 = r3.Ze();
        if (r2 == null) goto L9;
        ChannelExtInfo r6 = r2.extInfo;
        if (r6 == null) goto L9;
        if (r6.assistGameStartMatch != true) goto L9;
        boolean r7 = true;
    L10:
        if (r7 == false) goto L22;
        ChannelDetailInfo r8 = r3.Ze();
        if (r8 == null) goto L14;
        r1 = r8.extInfo;
    L14:
        if (r1 == null) goto L18;
        r1.assistGameStartMatch = false;
    L18:
        if (r3.i == false) goto L20;
        return;
    L20:
        if (r3.j == true) goto L36;
    L33:
        r3.gg();
        return;
    L36:
        return;
    L22:
        EnterParam r9 = r4.F7();
        if (r9 != null) goto L25;
    L27:
        r0 = false;
    L28:
        if (r0 == false) goto L37;
        com.yy.base.logger.m.l("GameOperationPresenter", "isLudoNewUser mIsMatching:" + r3.i + ", mIsGameStart:" + r3.j, new Object[0]);
        if (r3.i == false) goto L32;
        return;
    L32:
        if (r3.j == false) goto L33;
        return;
    L37:
        return;
    L25:
        if (r9.isLudoNewUser != true) goto L27;
    L9:
        r7 = false;
        goto L10
    }

    private final void cg() {
        if (Calendar.getInstance().get(6) == d1.k("key_assist_game_show_invite" + com.yy.appbase.account.b.n())) goto L6;
        Uf().Fr();
        return;
    }

    private final void dg() {
        if (this.w != null) goto L6;
        this.w = new r(this.y);
        ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getDialogLinkManager().x(this.w);
        u.Y(this.x);
        u.X(this.x, 5000);
        return;
    }

    private final void fg() {
        com.yy.base.logger.m.l("GameOperationPresenter", "showLimitChangeBocaiGameDialog", new Object[0]);
        com.yy.appbase.ui.dialog.l r0 = com.yy.appbase.ui.dialog.l.c().k(true).l(true).m(x0.k(R.string.btn_ok)).p(x0.k(R.string.bocai_game_playing_cant_switch)).j();
        ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getDialogLinkManager().x(r0);
    }

    private final void gg() {
        if (Wf() == false) goto L5;
        return;
    L5:
        Sf().bi(!this.i, getChannel().R2().yf().getId(), e(), new com.yy.hiyo.channel.plugins.voiceroom.plugin.game.operation.e(this));
    }

    private static final void hg(GameOperationPresenter r7, Boolean r8) {
        Intrinsics.checkNotNullParameter(r7, "this$0");
        if (Intrinsics.c(r8, Boolean.TRUE) == false) goto L37;
        boolean r9 = !r7.i;
        r7.i = r9;
        if (r9 == false) goto L35;
        com.yy.appbase.service.g0 r10 = (com.yy.appbase.service.g0) ServiceManagerProxy.c().U(com.yy.appbase.service.g0.class);
        if (r10 == null) goto L9;
        UserInfoKS r11 = r10.u3(com.yy.appbase.account.b.n());
    L10:
        com.yy.hiyo.channel.cbase.publicscreen.callback.g r3 = ((com.yy.hiyo.channel.cbase.publicscreen.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.cbase.publicscreen.c.class)).i8();
        String r4 = r7.e();
        Object[] r6 = new Object[1];
        if (r11 == null) goto L13;
        String r12 = r11.nick;
    L14:
        r6[0] = r12;
        String r13 = x0.l(R.string.tips_assist_game_start_match_msg, r6);
        e0 r5 = ((com.yy.hiyo.channel.cbase.context.c) r7.getMvpContext()).getChannel();
        if (r5 == null) goto L19;
        com.yy.hiyo.channel.base.service.d1 r14 = r5.t3();
        if (r14 == null) goto L19;
        int r15 = r14.d4();
    L20:
        PureTextMsg r16 = r3.Q(r4, r13, r15);
        if (r7.isDestroyed() == true) goto L26;
        com.yy.hiyo.channel.cbase.publicscreen.callback.j r17 = ((IPublicScreenModulePresenter) r7.getPresenter(IPublicScreenModulePresenter.class)).pf();
        if (r17 == null) goto L26;
        r17.w6(r16);
    L26:
        if (r7.k == true) goto L35;
        EnterParam r18 = r7.getChannel().v();
        if (r18 != null) goto L30;
    L32:
        boolean r19 = false;
    L33:
        if (r19 == false) goto L35;
        r7.k = true;
        r7.dg();
        goto L35
    L30:
        if (r18.isLudoNewUser != true) goto L32;
        r19 = true;
    L19:
        r15 = 0;
        goto L20
    L13:
        r12 = null;
        goto L14
    L9:
        r11 = null;
    L35:
        Hf(r7, false, 1, null);
        return;
    }

    public static /* synthetic */ void kf(GameOperationPresenter r0, Boolean r1) {
        hg(r0, r1);
    }

    public static /* synthetic */ void lf(GameOperationPresenter r0) {
        Df(r0);
    }

    public static /* synthetic */ void mf(GameOperationPresenter r0) {
        Qf(r0);
    }

    public static /* synthetic */ void nf(GameOperationPresenter r0) {
        Pf(r0);
    }

    public static /* synthetic */ void pf(GameOperationPresenter r0, com.yy.hiyo.channel.cbase.context.c r1, Boolean r2) {
        ag(r0, r1, r2);
    }

    public static /* synthetic */ void qf(GameOperationPresenter r0, String r1) {
        Jf(r0, r1);
    }

    public static final /* synthetic */ void rf(GameOperationPresenter r0) {
        r0.Ff();
    }

    public static final /* synthetic */ void sf(GameOperationPresenter r0, boolean r1) {
        r0.Gf(r1);
    }

    public static final /* synthetic */ void tf(GameOperationPresenter r0) {
        r0.Of();
    }

    public static final /* synthetic */ Runnable uf(GameOperationPresenter r0) {
        return r0.v;
    }

    public static final /* synthetic */ boolean vf(GameOperationPresenter r0) {
        return r0.j;
    }

    public static final /* synthetic */ boolean wf(GameOperationPresenter r0) {
        return r0.i;
    }

    public static final /* synthetic */ p xf(GameOperationPresenter r0) {
        return r0.h;
    }

    public static final /* synthetic */ String yf(GameOperationPresenter r0) {
        return r0.Tf();
    }

    public static final /* synthetic */ boolean zf(GameOperationPresenter r0) {
        return r0.Vf();
    }

    public final void If() {
        Sf().Th(e(), getChannel().R2().yf().getId(), new com.yy.hiyo.channel.plugins.voiceroom.plugin.game.operation.f(this));
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "partygame_top_roomswitch_btn_click"));
    }

    public final void Kf() {
        if (Xf() == false) goto L6;
        fg();
        return;
    L6:
        new com.yy.framework.core.ui.dialog.frame.h(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext()).x(new com.yy.appbase.ui.dialog.f0.e().e(x0.k(R.string.short_tips_room_minimize_confirm)).c(true).d(new d(this)).a());
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "partygame_endgame_btn_click").p("room_state", Tf());
        com.yy.hiyo.channel.base.service.plugin.a r1 = getChannel().R2();
        if (r1 == null) goto L11;
        ChannelPluginData r2 = r1.yf();
        if (r2 == null) goto L11;
        String r3 = r2.getPluginId();
    L12:
        com.yy.yylite.commonbase.hiido.i.O(r0.p("gid", r3));
        return;
    L11:
        r3 = null;
        goto L12
    }

    public final void Lf() {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "partygame_quickmatch_btn_click").p("room_state", Tf());
        com.yy.hiyo.channel.base.service.plugin.a r1 = getChannel().R2();
        if (r1 == null) goto L7;
        ChannelPluginData r2 = r1.yf();
        if (r2 == null) goto L7;
        String r3 = r2.getPluginId();
    L8:
        com.yy.yylite.commonbase.hiido.i.O(r0.p("gid", r3));
        gg();
        return;
    L7:
        r3 = null;
        goto L8
    }

    public final void Mf() {
        ((TopPresenter) getPresenter(TopPresenter.class)).Tf();
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "partygame_top_share_btn_click"));
    }

    @Nullable
    public final String Nf() {
        com.yy.hiyo.channel.base.service.plugin.a r0 = getChannel().R2();
        if (r0 == null) goto L7;
        ChannelPluginData r1 = r0.yf();
        if (r1 == null) goto L7;
        return r1.getPluginId();
    L7:
        return null;
    }

    public final void Rf(boolean r2) {
        u.Y(this.v);
        if (r2 == false) goto L5;
        Ef();
    L5:
        Ff();
    }

    public final void Yf() {
        com.yy.base.logger.m.l("GameOperationPresenter", "onClickActivity", new Object[0]);
        if (this.l == false) goto L5;
    L7:
        ((AssistGameWebPresenter) ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getPresenter(AssistGameWebPresenter.class)).nf();
    L8:
        this.l = !this.l;
        return;
    L5:
        if (TextUtils.isEmpty(this.m) == true) goto L7;
        ((AssistGameWebPresenter) ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getPresenter(AssistGameWebPresenter.class)).lf(this.m, this.n);
        goto L8
    }

    public final void Zf(@NotNull View r5) {
        Intrinsics.checkNotNullParameter(r5, "targetView");
        com.yy.base.logger.m.l("GameOperationPresenter", "onClickGiftSettings", new Object[0]);
        if (this.r != null) goto L5;
        Context r1 = r5.getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "targetView.context");
        this.r = new GiftEffectLimitPopWindow(r1);
    L5:
        GiftEffectLimitPopWindow r0 = this.r;
        if (r0 == null) goto L8;
        r0.f(r5, B(), cf(), new GameOperationPresenter$onClickGiftSettings$1(this));
    L8:
        com.yy.hiyo.channel.cbase.channelhiido.b.a.b(((com.yy.hiyo.channel.service.bocaigame.b) getChannel().c3(com.yy.hiyo.channel.service.bocaigame.b.class)).Wh());
    }

    public final void bg(boolean r3, @NotNull String r4, int r5) {
        Intrinsics.checkNotNullParameter(r4, "panelUrl");
        if (r3 == false) goto L5;
        ((AssistGameWebPresenter) ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getPresenter(AssistGameWebPresenter.class)).lf(r4, r5);
        return;
    L5:
        ((AssistGameWebPresenter) ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getPresenter(AssistGameWebPresenter.class)).nf();
    }

    public final void eg(@NotNull String r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "panelUrl");
        this.m = r2;
        this.n = r3;
        p r4 = this.h;
        if (r4 == null) goto L6;
        r4.R3();
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public void mo751if(@NotNull final com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> r5) {
        Intrinsics.checkNotNullParameter(r5, "mvpContext");
        super.mo751if(r5);
        ((GamePlayPresenter) getPresenter(GamePlayPresenter.class)).uf(this.u);
        Sf().Zh(getChannel().R2().yf().getId(), e(), new com.yy.hiyo.channel.plugins.voiceroom.plugin.game.operation.a(this, r5));
        com.yy.hiyo.proto.r.o().B(this.t);
        getChannel().x().c5(this.s);
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.common.game.IGameOperationPresenter
    public void jf(boolean r2, @Nullable String r3) {
        p r0 = this.h;
        if (r0 == null) goto L6;
        r0.V4(r2, r3);
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        this.o.a();
        com.yy.hiyo.proto.r.o().S(this.t);
        ((GamePlayPresenter) getPresenter(GamePlayPresenter.class)).Of(this.u);
        u.Y(this.v);
        GiftEffectLimitPopWindow r0 = this.r;
        if (r0 == null) goto L5;
        r0.e();
    L5:
        this.r = null;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(com.yy.hiyo.mvp.base.h r1) {
        mo751if((com.yy.hiyo.channel.cbase.context.c) r1);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.base.service.d1.m
    public void onRoleChanged(@Nullable String r3, long r4, int r6) {
        super.onRoleChanged(r3, r4, r6);
        if (r4 != com.yy.appbase.account.b.n()) goto L6;
        Hf(this, false, 1, null);
        Ff();
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.e
    public void ta(@NotNull View r4) {
        Intrinsics.checkNotNullParameter(r4, "container");
        if ((r4 instanceof YYPlaceHolderView) == true) goto L5;
        return;
    L5:
        FragmentActivity r1 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "mvpContext.context");
        p r0 = new p(r1);
        this.h = r0;
        r0.setPresenter(this);
        p r2 = this.h;
        if (r2 == null) goto L8;
        r2.P3(false);
    L8:
        p r3 = this.h;
        Intrinsics.e(r3);
        ((YYPlaceHolderView) r4).c(r3);
        com.yy.hiyo.channel.base.service.plugin.a r5 = getChannel().R2();
        String r6 = null;
        if (r5 == null) goto L13;
        ChannelPluginData r7 = r5.yf();
        if (r7 == null) goto L13;
        String r8 = r7.getPluginId();
    L14:
        com.yy.hiyo.game.service.i r9 = (com.yy.hiyo.game.service.i) ServiceManagerProxy.c().U(com.yy.hiyo.game.service.i.class);
        if (r9 == null) goto L17;
        GameInfo r10 = r9.getGameInfoByGid(r8);
    L18:
        p r11 = this.h;
        if (r11 == null) goto L23;
        if (r10 == null) goto L22;
        r6 = r10.getGname();
    L22:
        r11.setName(r6);
    L23:
        Ff();
        Uf().yI();
        this.o.d(Uf().a());
        cg();
        if (B() != 102) goto L26;
    L31:
        p r12 = this.h;
        if (r12 == null) goto L34;
        r12.S3();
    L34:
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "partygame_top_share_btn_show"));
        return;
    L26:
        if (B() != 103) goto L30;
        if (Intrinsics.c(cf(), "wangguojizhan_yuyinfang") == true) goto L31;
    L30:
        if (B() != 104) goto L34;
    L17:
        r10 = null;
    L13:
        r8 = null;
        goto L14
    }

    @KvoMethodAnnotation(name = "kvo_game_invite_status", sourceClass = GameOperationData.class)
    public final void updateInviteTip(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        if (r2.i() == false) goto L5;
        return;
    L5:
        Integer r3 = (Integer) r2.o();
        if (r3 != null) goto L9;
        return;
    L9:
        if (r3.intValue() != 1) goto L14;
        p r4 = this.h;
        if (r4 == null) goto L15;
        r4.T3();
        return;
    L15:
        return;
    }
}
