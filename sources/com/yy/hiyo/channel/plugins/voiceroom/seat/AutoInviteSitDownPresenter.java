package com.yy.hiyo.channel.plugins.voiceroom.seat;

import android.text.TextUtils;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.OnLifecycleEvent;
import biz.SourceEntry;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.base.utils.r;
import com.yy.base.utils.s1;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.cbase.c;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.cbase.context.ChannelPageContext;
import com.yy.hiyo.channel.cbase.model.bean.RoomData;
import com.yy.hiyo.channel.cbase.publicscreen.callback.IPublicScreenModulePresenter;
import com.yy.hiyo.channel.cbase.publicscreen.callback.j;
import com.yy.hiyo.channel.cbase.publicscreen.msg.PureTextMsg;
import com.yy.hiyo.channel.component.seat.SeatPresenter;
import com.yy.hiyo.channel.component.seat.bean.SeatItem;
import com.yy.hiyo.channel.component.seat.seattip.SeatTipsPresenter;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.mvp.base.callback.n;
import com.yy.hiyo.mvp.base.h;
import com.yy.yylite.commonbase.hiido.i;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class AutoInviteSitDownPresenter extends BaseChannelPresenter<c, com.yy.hiyo.channel.cbase.context.c<c>> {

    @NotNull
    public static final a k = null;
    private int h;
    private final Runnable i;
    private final Runnable j;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        k = new a(null);
    }

    public AutoInviteSitDownPresenter() {
        this.i = n.f(this, new com.yy.hiyo.channel.plugins.voiceroom.seat.a(this));
        this.j = n.f(this, new b(this));
    }

    public static /* synthetic */ void jf(AutoInviteSitDownPresenter r0) {
        mf(r0);
    }

    public static /* synthetic */ void kf(AutoInviteSitDownPresenter r0) {
        pf(r0);
    }

    private final void lf() {
        u.Y(this.j);
        u.X(this.j, 1000);
        qf();
    }

    private static final void mf(AutoInviteSitDownPresenter r5) {
        Intrinsics.checkNotNullParameter(r5, "this$0");
        if (r5.df() != null) goto L6;
        m.l("AutoInviteSitDownPresenter", "roomdata is null", new Object[0]);
        return;
    L6:
        RoomData r0 = r5.df();
        Intrinsics.e(r0);
        String r1 = r0.getGameInfo().getId();
        if (TextUtils.isEmpty(r1) == false) goto L11;
        m.l("AutoInviteSitDownPresenter", "autoInviteOnSitDownTask gid is null", new Object[0]);
        return;
    L11:
        if (r5.Ze().baseInfo.notAutoInviteMicro == false) goto L15;
        m.l("AutoInviteSitDownPresenter", "autoInviteOnSitDownTask gid notAutoInviteMicro switch close", new Object[0]);
        return;
    L15:
        if (d1.k("key_refuse_auto_invite_mic") < 3) goto L23;
        m.l("AutoInviteSitDownPresenter", "autoInviteOnSitDownTask user refuse times is 3", new Object[0]);
        return;
    L23:
        ((SeatPresenter) r5.getPresenter(SeatPresenter.class)).Df(r1);     // Catch: Exception -> L20
        return;
    L20:
        e = move-exception;
        m.c("AutoInviteSitDownPresenter", "autoInviteOnSitDownTask failed", e, new Object[0]);
    }

    private final boolean nf(List<? extends SeatItem> r12, UserInfoKS r13) {
        RoomData r0 = df();
        Intrinsics.e(r0);
        if (r0.getEnterParam().entry != SourceEntry.SE_FRIEND_BROADCAST.getValue()) goto L24;
        i.P(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "audience_screen_welcome_show"));
        String r1 = x0.k(R.string.channel_enter_welcome);
        if (r.f(r12) == false) goto L8;
        long r2 = Ze().baseInfo.ownerUid;
        Intrinsics.checkNotNullExpressionValue(r1, RemoteMessageConst.MessageBody.MSG);
        rf(r13, r2, r1);
        return true;
    L8:
        Iterator<? extends SeatItem> r14 = r12.iterator();
    L10:
        if (r14.hasNext() == false) goto L14;
        SeatItem r3 = r14.next();
        Intrinsics.e(r3);
        if (r3.roleType != 15) goto L10;
        long r7 = r3.uid;
    L16:
        if (r7 != com.yy.appbase.account.b.n()) goto L20;
        m.l("AutoInviteSitDownPresenter", "FromBroadcast enter room uid is self", new Object[0]);
        return false;
    L20:
        if (r7 == (-1)) goto L22;
        m.l("AutoInviteSitDownPresenter", "FromBroadcast enter room uid is = " + r7, new Object[0]);
        ((SeatTipsPresenter) getPresenter(SeatTipsPresenter.class)).rf(r7, x0.l(R.string.short_tips_location_seat, new Object[]{r13.nick}));
    L23:
        return true;
    L22:
        long r4 = Ze().baseInfo.ownerUid;
        Intrinsics.checkNotNullExpressionValue(r1, RemoteMessageConst.MessageBody.MSG);
        rf(r13, r4, r1);
        goto L23
    L14:
        r7 = -1;
        goto L16
    L24:
        return false;
    }

    private static final void pf(AutoInviteSitDownPresenter r9) {
        Intrinsics.checkNotNullParameter(r9, "this$0");
        boolean r2 = false;
        if (r9.getChannel().w3().g5() == false) goto L7;
        m.l("AutoInviteSitDownPresenter", "实验新用户 不显示旧样式欢迎进房", new Object[0]);
        return;
    L7:
        if (r9.getChannel() != null) goto L9;
    L72:
        m.l("AutoInviteSitDownPresenter", "addEnterWelcomePublicScreen  null", new Object[0]);
        return;
    L9:
        if (r9.getChannel().t3() == null) goto L72;
        if (r9.df() == null) goto L72;
        if (r9.Ze().baseInfo.isAmongUsUser() == false) goto L74;
        m.l("AutoInviteSitDownPresenter", "amongUs not need show", new Object[0]);
        return;
    L74:
        LiveData<List<SeatItem>> r0 = ((SeatPresenter) r9.getPresenter(SeatPresenter.class)).U8();     // Catch: Exception -> L66
        if (r0 == null) goto L76;
        List<SeatItem> r1 = r0.f();
        if (r1 == null) goto L77;
        UserInfoKS r3 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(com.yy.appbase.account.b.n());
        Intrinsics.checkNotNullExpressionValue(r3, "serviceOf<IUserInfoServi…nfo(AccountUtil.getUid())");
        if (r9.nf(r1, r3) == false) goto L26;
        return;
    L26:
        if (r.f(r1) == true) goto L64;
        SeatItem r4 = r1.get(0);
        Intrinsics.e(r4);
        if (r4.uid == 0) goto L64;
        SeatItem r5 = r1.get(0);
        Intrinsics.e(r5);
        long r6 = r5.uid;
        if (r6 != com.yy.appbase.account.b.n()) goto L34;
        m.l("AutoInviteSitDownPresenter", "seat index 0 is mySelf", new Object[0]);
        return;
    L34:
        RoomData r7 = r9.df();
        Intrinsics.e(r7);
        String r8 = r7.getGameInfo().getId();
        if (TextUtils.isEmpty(r8) == false) goto L39;
        m.l("AutoInviteSitDownPresenter", "addEnterWelcomePublicScreen gid is null", new Object[0]);
        return;
    L39:
        if (Intrinsics.c("chat", r8) == false) goto L44;
        int r10 = R.string.channel_enter_welcome_chat;
    L41:
        String r11 = x0.k(r10);
    L42:
        Intrinsics.checkNotNullExpressionValue(r11, "{\n                    Re…      )\n                }");
        if (r9.getChannel().R2().yf().getMode() != 100) goto L62;
        r11 = x0.k(R.string.channel_enter_welcome_play_game);
        Intrinsics.checkNotNullExpressionValue(r11, "getString(\n             …ame\n                    )");
    L62:
        r9.rf(r3, r6, r11);
        return;
    L44:
        if (Intrinsics.c("ktv", r8) == false) goto L47;
        r10 = R.string.channel_enter_welcome_sing;
        goto L41
    L47:
        if (GameInfo.ROOM_GAME_LIST.contains(r8) == true) goto L58;
        com.yy.hiyo.channel.base.service.plugin.a r12 = r9.getChannel().R2();
        if (r12 == null) goto L55;
        ChannelPluginData r13 = r12.yf();
        if (r13 == null) goto L55;
        if (r13.mode != 400) goto L55;
        r2 = true;
    L55:
        if (r2 == true) goto L58;
        return;
    L58:
        r11 = x0.k(R.string.channel_enter_welcome_play_game);
    L64:
        m.l("AutoInviteSitDownPresenter", "seat index 0 is empty", new Object[0]);
        return;
    L77:
        return;
    L76:
        return;
    L66:
        e = move-exception;
        if (g.f == true) goto L71;
        m.c("AutoInviteSitDownPresenter", "enterWelcomePublicScreenTask failed getPresenter(SeatPresenter)", e, new Object[0]);
        return;
    L71:
        throw e;
    }

    private final void qf() {
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.AUTO_INVITE_TRIGGER_TIME);
        String r2 = d1.p("key_first_enter_channel_day", "");
        this.h = d1.l("key_auto_invite_mic_count", 0);
        if (s1.r(d1.n("key_last_day_auto_invite_mic", 0), System.currentTimeMillis()) == true) goto L5;
        m.l("AutoInviteSitDownPresenter", "autoInviteOnSitDownTask not same day", new Object[0]);
        this.h = 0;
        d1.w("key_auto_invite_mic_count", 0);
    L5:
        boolean r5 = true;
        if (TextUtils.isEmpty(r2) == false) goto L9;
        d1.y("key_first_enter_channel_day", com.yy.base.utils.m.c(new Date(), "yyyy-MM-dd"));
    L12:
        int r1 = 30000;
        if ((r0 instanceof com.yy.appbase.unifyconfig.config.g0) == false) goto L27;
        com.yy.appbase.unifyconfig.config.g0 r3 = (com.yy.appbase.unifyconfig.config.g0) r0;
        if (r5 == false) goto L17;
        int r4 = r3.a();
    L19:
        if (this.h < r4) goto L22;
        m.l("AutoInviteSitDownPresenter", "autoInviteOnSitDownTask break already invite count = " + this.h + ",maxCount = " + r4, new Object[0]);
        return;
    L22:
        com.yy.appbase.unifyconfig.config.g0 r6 = (com.yy.appbase.unifyconfig.config.g0) r0;
        if (r5 == false) goto L25;
        int r7 = r6.b();
    L26:
        r1 = r7;
        goto L27
    L25:
        r7 = r6.d();
        goto L26
    L17:
        r4 = r3.c();
    L27:
        u.X(this.i, r1);
        return;
    L9:
        if (com.yy.base.utils.m.i(r2) < 3) goto L12;
        r5 = false;
        goto L12
    }

    private final void rf(UserInfoKS r12, long r13, String r15) {
        com.yy.hiyo.channel.base.service.d1 r0 = getChannel().t3();
        com.yy.hiyo.channel.cbase.publicscreen.c r1 = (com.yy.hiyo.channel.cbase.publicscreen.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.cbase.publicscreen.c.class);
        if (r1 != null) goto L5;
        return;
    L5:
        int r5 = r0.H1(r13);
        com.yy.hiyo.channel.cbase.publicscreen.callback.g r2 = r1.i8();
        String r3 = e();
        String r8 = r12.nick;
        Intrinsics.checkNotNullExpressionValue(r8, "myUserInfo.nick");
        PureTextMsg r14 = r2.d0(r3, r15, r5, r13, r8, r12.uid);
        r14.setMsgState(1);
        d1.u("key_has_sent_welcome_msg", true);     // Catch: Exception -> L10
        j r16 = ((IPublicScreenModulePresenter) getPresenter(IPublicScreenModulePresenter.class)).pf();     // Catch: Exception -> L10
        if (r16 == null) goto L18;
        r16.b8(r14);     // Catch: Exception -> L10
        return;
    L18:
        return;
    L10:
        e = move-exception;
        if (g.f == true) goto L15;
        m.c("AutoInviteSitDownPresenter", "enterWelcomePublicScreenTask appendLocalMsg", e, new Object[0]);
        return;
    L15:
        throw e;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void Fc(@NotNull c r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "page");
        super.Fc(r2, r3);
        if (r3 == true) goto L6;
        lf();
        return;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    @Nullable
    public RoomData df() {
        if ((getMvpContext() instanceof ChannelPageContext) == false) goto L5;
        T r0 = getMvpContext();
        Intrinsics.f(r0, "null cannot be cast to non-null type com.yy.hiyo.channel.cbase.context.ChannelPageContext<com.yy.hiyo.channel.cbase.AbsPage?>");
        return ((ChannelPageContext) r0).h();
    L5:
        return null;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public void mo751if(@NotNull com.yy.hiyo.channel.cbase.context.c<c> r2) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        super.mo751if(r2);
        if (hf() == false) goto L6;
        lf();
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(h r1) {
        mo751if((com.yy.hiyo.channel.cbase.context.c) r1);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public final void onPageHide() {
        u.Y(this.i);
        u.Z(this.j);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onPageShow() {
    }
}
