package com.yy.hiyo.channel.plugins.voiceroom;

import android.os.Message;
import android.view.View;
import androidx.annotation.CallSuper;
import androidx.lifecycle.d0;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.dialog.f0;
import com.yy.appbase.ui.dialog.g0;
import com.yy.appbase.ui.dialog.h0;
import com.yy.appbase.util.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.i;
import com.yy.base.utils.r;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.dialog.frame.h;
import com.yy.hiyo.channel.base.ChannelDefine;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.EntryInfo;
import com.yy.hiyo.channel.base.FirstEntType;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.service.e0;
import com.yy.hiyo.channel.base.service.j;
import com.yy.hiyo.channel.cbase.context.ChannelPageContext;
import com.yy.hiyo.channel.cbase.context.c;
import com.yy.hiyo.channel.cbase.tools.IRevenueToolsModulePresenter;
import com.yy.hiyo.channel.component.act.rightbanner.RightBannerActivityPresenter;
import com.yy.hiyo.channel.component.act.scrollact.ScrollActPresenter;
import com.yy.hiyo.channel.component.announcement.NoticePresenter;
import com.yy.hiyo.channel.component.barrage.BarragePresenter;
import com.yy.hiyo.channel.component.base.ProxyPresenter;
import com.yy.hiyo.channel.component.bottombar.BottomPresenter;
import com.yy.hiyo.channel.component.bottombar.ChannelToolsPresenter;
import com.yy.hiyo.channel.component.bottombar.toolsItem.turntable.TurnTablePresenter;
import com.yy.hiyo.channel.component.channelactivity.RoomActivityGuidePresenter;
import com.yy.hiyo.channel.component.channelbg.ChannelSvgaBgPresenter;
import com.yy.hiyo.channel.component.check.CheckPresenter;
import com.yy.hiyo.channel.component.contributionnew.NewContributionPresenter;
import com.yy.hiyo.channel.component.familygroup.FamilyGroupPresenter;
import com.yy.hiyo.channel.component.familygroup.panel.FamilyEntrancePresenter;
import com.yy.hiyo.channel.component.familyparty.FamilyPartyPresenter;
import com.yy.hiyo.channel.component.groupparty.GroupPartyPresenter;
import com.yy.hiyo.channel.component.guide.BottomPopWindowGuidePresenter;
import com.yy.hiyo.channel.component.invite.InvitePresenter;
import com.yy.hiyo.channel.component.invite.voiceroom.VoiceRoomInvitePresenter;
import com.yy.hiyo.channel.component.play.RoomGameAndActivityListPresenter;
import com.yy.hiyo.channel.component.play.activity.RoomActivityListPresenter;
import com.yy.hiyo.channel.component.profile.entranceshow.EntranceShowPresenter;
import com.yy.hiyo.channel.component.profile.profilecard.base.ProfileCardPresenter;
import com.yy.hiyo.channel.component.profile.profilecard.voiceroom.VoiceRoomProfileCardPresenter;
import com.yy.hiyo.channel.component.seat.SeatAnimPresenterProxy;
import com.yy.hiyo.channel.component.seat.SeatLocationPresenter;
import com.yy.hiyo.channel.component.seat.SeatPresenter;
import com.yy.hiyo.channel.component.seat.seattip.SeatTipsPresenter;
import com.yy.hiyo.channel.component.socialmatch.SocialMatchPresenter;
import com.yy.hiyo.channel.component.theme.ThemePresenter;
import com.yy.hiyo.channel.component.topact.ChannelTLCornerActPresenter;
import com.yy.hiyo.channel.component.topact.PlayToolsTopPresenter;
import com.yy.hiyo.channel.component.topbar.TopPresenter;
import com.yy.hiyo.channel.component.topbar.VoiceRoomTopPresenter;
import com.yy.hiyo.channel.component.topdyna.TopDynaActPresenter;
import com.yy.hiyo.channel.component.voicefilter.VoiceFilterPresenter;
import com.yy.hiyo.channel.component.yycode.YYCodeExpandParamPresenter;
import com.yy.hiyo.channel.module.follow.FollowPresenter;
import com.yy.hiyo.channel.module.follow.FollowStayPresenter;
import com.yy.hiyo.channel.module.main.channelnotify.ChannelDisbandPresenter;
import com.yy.hiyo.channel.module.main.channelnotify.ChannelUserRoleChangePresenter;
import com.yy.hiyo.channel.module.roomgamematch.GameMatchPresenter;
import com.yy.hiyo.channel.module.sharetipstrategy.ShareTipStrategyPresenter;
import com.yy.hiyo.channel.plugins.base.CommonPageStylePlugin;
import com.yy.hiyo.channel.plugins.base.CommonStylePage;
import com.yy.hiyo.channel.plugins.base.RoomProxyPresenter;
import com.yy.hiyo.channel.plugins.voiceroom.base.bottombar.v2.VoiceRoomBottomPresenterV2;
import com.yy.hiyo.channel.plugins.voiceroom.base.partytips.PartyTipsPresenter;
import com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.GameLobbyPresenter;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.AbsPluginPresenter;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.normal.EmptyPluginPresenter;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.normal.VoiceRoomSeatPresenter;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.radio.video.live.LiveCpuPresenter;
import com.yy.hiyo.channel.plugins.voiceroom.seat.AutoInviteSitDownPresenter;
import com.yy.hiyo.newchannellist.TabType;
import com.yy.hiyo.user.base.profilecard.OpenProfileFrom;
import com.yy.hiyo.wallet.base.revenue.gift.param.ShowGiftPanelParam;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.j0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.o;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public abstract class a<PAGE extends CommonStylePage, CONTEXT extends com.yy.hiyo.channel.cbase.context.c<PAGE>> extends CommonPageStylePlugin<PAGE, CONTEXT> {

    @NotNull
    private final m n;

    /* JADX INFO: renamed from: com.yy.hiyo.channel.plugins.voiceroom.a$a, reason: collision with other inner class name */
    public static final class RunnableC1659a implements Runnable {
        final /* synthetic */ a<PAGE, CONTEXT> a;
        final /* synthetic */ CONTEXT b;

        RunnableC1659a(a<PAGE, CONTEXT> r1, CONTEXT r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.a.p().isShowGamePanel == false) goto L6;
            this.a.p().isShowGamePanel = false;
            ((RoomGameAndActivityListPresenter) this.b.getPresenter(RoomGameAndActivityListPresenter.class)).Mf(2);
            return;
        }
    }

    public static final class b implements h0 {
        final /* synthetic */ a<PAGE, CONTEXT> a;

        b(a<PAGE, CONTEXT> r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onCancel() {
            com.yy.base.logger.m.l("AbsVoiceRoomPlugin", "showPartyEntryBackDialog minimise", new Object[0]);
            a.w0(this.a);
            a.A0(this.a);
            this.a.getChannel().x().D2("roombackchoice", 2);
            com.yy.hiyo.channel.cbase.channelhiido.a.a.h5();
            com.yy.hiyo.channel.ad.b.b(this.a.e());
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onClose() {
            com.yy.hiyo.channel.cbase.channelhiido.a.a.g5();
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onDismiss() {
            g0.b(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onOk() {
            com.yy.base.logger.m.l("AbsVoiceRoomPlugin", "showPartyEntryBackDialog toChannel", new Object[0]);
            a.y0(this.a);
            this.a.getChannel().x().D2("roombackchoice", 1);
            com.yy.hiyo.channel.cbase.channelhiido.a.a.j5();
        }
    }

    public a(@NotNull j r8, @NotNull EnterParam r9, @NotNull ChannelPluginData r10, @NotNull com.yy.framework.core.m r11, @NotNull com.yy.hiyo.channel.cbase.j r12) {
        Intrinsics.checkNotNullParameter(r8, "channel");
        Intrinsics.checkNotNullParameter(r9, "enterParam");
        Intrinsics.checkNotNullParameter(r10, "pluginData");
        Intrinsics.checkNotNullParameter(r11, "env");
        Intrinsics.checkNotNullParameter(r12, "pluginCallback");
        super((e0) r8, r9, r10, r11, r12);
        this.n = new m();
    }

    public static final /* synthetic */ void A0(a r0) {
        r0.u0();
    }

    private final String B0() {
        String r0 = p().backRoomId;
        if (r.e(r0) == false) goto L8;
        EnterParam r1 = (EnterParam) p().getExtra("bring_to_front_params", new EnterParam());
        if (r1 != null) goto L7;
        return r0;
    L7:
        return r1.backRoomId;
    L8:
        return r0;
    }

    private final void H0(CONTEXT r3) {
        if (p() != null) goto L5;
        return;
    L5:
        if (Intrinsics.c(p().extra.get("open_team_up_share_panel"), Boolean.TRUE) == false) goto L9;
        ((TopPresenter) r3.getPresenter(TopPresenter.class)).Tf();
        return;
    }

    private final void I0() {
        L0(this, getChannel().x().U5(null).baseInfo.pid, false, 2, null);
    }

    public static /* synthetic */ void L0(a r0, String r1, boolean r2, int r3, Object r4) {
        if (r4 != null) goto L9;
        if ((r3 & 2) == 0) goto L6;
        r2 = false;
    L6:
        r0.K0(r1, r2);
        return;
    L9:
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: openParentChannelAndParty");
    }

    private final void N0(Message r5) {
        Object r0 = r5.obj;
        if ((r0 instanceof Long) == false) goto L6;
        Intrinsics.f(r0, "null cannot be cast to non-null type kotlin.Long");
        long r1 = ((Long) r0).longValue();
        OpenProfileFrom r6 = OpenProfileFrom.of(r5.arg1);
        ((ProfileCardPresenter) r().getPresenter(ProfileCardPresenter.class)).Af(r1, r6);
        return;
    }

    private final void O0(CONTEXT r4) {
        u.X(new RunnableC1659a(this, r4), 1000);
    }

    private final void R0() {
        com.yy.base.logger.m.l("AbsVoiceRoomPlugin", "showPartyEntryBackDialog", new Object[0]);
        new h(r().getContext()).x(new f0.e().e(x0.k(R.string.title_partyentry_room_back_dialog)).c(true).i(true).h(x0.k(R.string.dialog_btn_no)).f(x0.k(R.string.dialog_btn_yes)).b(i.e("#999999")).d(new b(this)).a());
        com.yy.hiyo.channel.cbase.channelhiido.a.a.i5();
    }

    public static final /* synthetic */ void w0(a r0) {
        r0.t0();
    }

    public static final /* synthetic */ void y0(a r0) {
        r0.I0();
    }

    @NotNull
    protected Class<? extends AbsPluginPresenter> F0() {
        return EmptyPluginPresenter.class;
    }

    @Override // com.yy.hiyo.channel.plugins.base.CommonPageStylePlugin, com.yy.hiyo.channel.cbase.AbsPlugin
    public boolean K() {
        boolean r1 = false;
        if (EnterParam.useTextChannelAndVoiceCoexistence() == false) goto L5;
        String r0 = B0();
        if (r.e(r0) == true) goto L17;
        com.yy.base.logger.m.l("AbsVoiceRoomPlugin", "onBackClick, backRoomId:%s", new Object[]{r0});
        L0(this, r0, false, 2, null);
        return true;
    L17:
        EnterParam r2 = getChannel().v();
        if (r2 == null) goto L22;
        EntryInfo r3 = r2.entryInfo;
        if (r3 == null) goto L22;
        FirstEntType r4 = r3.getFirstEntType();
    L23:
        EnterParam r5 = getChannel().v();
        if (r5 == null) goto L28;
        EntryInfo r6 = r5.entryInfo;
        if (r6 == null) goto L28;
        String r7 = r6.getSecondEntType();
    L30:
        if (r4 != FirstEntType.CREATE_CHANNEL) goto L34;
        if (Intrinsics.c(r7, "2") == false) goto L34;
    L35:
        boolean r8 = true;
    L37:
        EnterParam r9 = getChannel().v();
        if (r9 != null) goto L40;
    L42:
        boolean r10 = false;
    L43:
        if (r10 == true) goto L59;
        EnterParam r11 = getChannel().v();
        if (r11 != null) goto L47;
    L49:
        boolean r12 = false;
    L50:
        if (r12 == true) goto L59;
        EnterParam r13 = getChannel().v();
        if (r13 != null) goto L54;
    L56:
        boolean r14 = false;
    L57:
        if (r14 == true) goto L59;
    L63:
        EnterParam r15 = getChannel().v();
        if (r15 != null) goto L66;
    L68:
        if (r1 == false) goto L70;
        com.yy.hiyo.newhome.v5.d.a.b((com.yy.hiyo.newhome.v5.d) ServiceManagerProxy.getService(com.yy.hiyo.newhome.v5.d.class), TabType.HOT, null, 2, null);
    L70:
        com.yy.hiyo.channel.cbase.channelhiido.a.a.h();
        return super.K();
    L66:
        if (r15.isFromMainListenTogether() != true) goto L68;
        r1 = true;
        goto L68
    L54:
        if (r13.isFromMakeTeamUp() != true) goto L56;
        r14 = true;
        goto L57
    L47:
        if (r11.isFromTeamUpGuide() != true) goto L49;
        r12 = true;
    L59:
        if (Nd().isVideoMode() == true) goto L63;
        if (r8 == true) goto L63;
        com.yy.base.logger.m.l("AbsVoiceRoomPlugin", "onBackClick, backRoomId null", new Object[0]);
        I0();
        return true;
    L40:
        if (r9.isFromChannelParty() != true) goto L42;
        r10 = true;
    L34:
        if (r4 == FirstEntType.IM) goto L35;
        r8 = false;
    L28:
        r7 = null;
    L22:
        r4 = null;
        goto L23
    L5:
        if (p().isFromChannelParty() == false) goto L70;
        Integer r16 = (Integer) getChannel().x().G0("roombackchoice", 0);
        if (r16 == null) goto L70;
        if (r16.intValue() != 0) goto L70;
        R0();
        return true;
    }

    protected final void K0(@Nullable String r2, boolean r3) {
        EnterParam.openBackChannelAndParty(getChannel(), r2, Boolean.valueOf(r3));
    }

    @Override // com.yy.hiyo.channel.plugins.base.CommonPageStylePlugin, com.yy.hiyo.channel.cbase.AbsPlugin
    public void P() {
        super.P();
        this.n.a(r().getContext());
    }

    @Override // com.yy.hiyo.channel.cbase.AbsPlugin
    public void Q() {
        super.Q();
        ((com.duowan.hiyo.dress.base.d) ServiceManagerProxy.getService(com.duowan.hiyo.dress.base.d.class)).hG();
    }

    @Override // com.yy.hiyo.channel.cbase.AbsPlugin
    @NotNull
    protected CONTEXT i(@NotNull ChannelPluginData r3) {
        Intrinsics.checkNotNullParameter(r3, "pluginData");
        return new ChannelPageContext(getChannel(), p());
    }

    @Override // com.yy.hiyo.channel.cbase.AbsPlugin
    @CallSuper
    @NotNull
    protected Map<Class<? extends d0>, Class<? extends d0>> k() {
        return j0.o(super.k(), j0.k(new Pair[]{o.a(AbsPluginPresenter.class, F0()), o.a(SeatPresenter.class, VoiceRoomSeatPresenter.class), o.a(TopPresenter.class, VoiceRoomTopPresenter.class), o.a(BottomPresenter.class, VoiceRoomBottomPresenterV2.class), o.a(ProfileCardPresenter.class, VoiceRoomProfileCardPresenter.class), o.a(InvitePresenter.class, VoiceRoomInvitePresenter.class), o.a(ProxyPresenter.class, RoomProxyPresenter.class)}));
    }

    @Override // com.yy.hiyo.channel.cbase.AbsPlugin
    public void l() {
        super.l();
        this.n.b(r().getContext());
    }

    @Override // com.yy.hiyo.channel.plugins.base.CommonPageStylePlugin
    protected void l0(@NotNull PAGE r7, @NotNull CONTEXT r8) {
        Intrinsics.checkNotNullParameter(r7, "page");
        Intrinsics.checkNotNullParameter(r8, "mvpContext");
        super.l0(r7, r8);
        boolean r0 = false;
        com.yy.base.logger.m.l("AbsVoiceRoomPlugin", "initAfterCommonPresenter", new Object[0]);
        View r1 = r7.m(R.id.giftContributeHolder);
        if (r1 == null) goto L5;
        ((NewContributionPresenter) r8.getPresenter(NewContributionPresenter.class)).ta(r1);
    L5:
        View r2 = r7.m(R.id.activityHolder);
        if (r2 == null) goto L8;
        ((RightBannerActivityPresenter) r8.getPresenter(RightBannerActivityPresenter.class)).ta(r2);
    L8:
        View r3 = r7.m(R.id.noticeHolder);
        if (r3 == null) goto L11;
        ((NoticePresenter) r8.getPresenter(NoticePresenter.class)).ta(r3);
    L11:
        View r4 = r7.m(R.id.topActHolder);
        if (r4 == null) goto L14;
        ((TopDynaActPresenter) r8.getPresenter(TopDynaActPresenter.class)).ta(r4);
    L14:
        View r5 = r7.m(R.id.playToolsHolder);
        if (r5 == null) goto L17;
        ((PlayToolsTopPresenter) r8.getPresenter(PlayToolsTopPresenter.class)).ta(r5);
    L17:
        GameMatchPresenter r6 = (GameMatchPresenter) r8.getPresenter(GameMatchPresenter.class);
        long r9 = p().roomGameMatchUid;
        String r10 = p().roomGameMatchNick;
        if (r10 != null) goto L20;
        r10 = "";
    L21:
        r6.wf(r9, r10, p().entry);
        View r11 = r7.m(R.id.topLeftActivityHolder);
        if (r11 == null) goto L24;
        ((ChannelTLCornerActPresenter) r8.getPresenter(ChannelTLCornerActPresenter.class)).ta(r11);
    L24:
        View r12 = r7.m(R.id.bgSvgaHolder);
        if (r12 == null) goto L27;
        ((ChannelSvgaBgPresenter) r8.getPresenter(ChannelSvgaBgPresenter.class)).ta(r12);
    L27:
        View r13 = r7.m(R.id.familyHolder);
        if (r13 != null) goto L30;
    L33:
        ((ChannelUserRoleChangePresenter) r8.getPresenter(ChannelUserRoleChangePresenter.class)).rf(r8.getChannel().l(), r8.getChannel().e());
        ((ChannelDisbandPresenter) r8.getPresenter(ChannelDisbandPresenter.class)).mf(r8.getChannel().l(), r8.getChannel().e());
        View r14 = r7.m(R.id.scrollActHolder);
        if (r14 == null) goto L36;
        ((ScrollActPresenter) r8.getPresenter(ScrollActPresenter.class)).ta(r14);
    L36:
        FamilyPartyPresenter r15 = (FamilyPartyPresenter) r8.getPresenter(FamilyPartyPresenter.class);
        if (r15.B() == 1) goto L39;
        r0 = true;
    L39:
        r15.Gf(r0);
        O0(r8);
        H0(r8);
        ((com.duowan.hiyo.dress.base.d) ServiceManagerProxy.getService(com.duowan.hiyo.dress.base.d.class)).E1();
        return;
    L30:
        if (com.yy.appbase.abtest.newab.d.l.x().matchB() == false) goto L32;
        ((FamilyEntrancePresenter) r8.getPresenter(FamilyEntrancePresenter.class)).ta(r13);
        goto L33
    L32:
        ((FamilyGroupPresenter) r8.getPresenter(FamilyGroupPresenter.class)).ta(r13);
        goto L33
    L20:
        Intrinsics.checkNotNullExpressionValue(r10, "enterParam.roomGameMatchNick ?: \"\"");
        goto L21
    }

    @Override // com.yy.hiyo.channel.plugins.base.CommonPageStylePlugin
    protected void m0(@NotNull PAGE r4, @NotNull CONTEXT r5) {
        Intrinsics.checkNotNullParameter(r4, "page");
        Intrinsics.checkNotNullParameter(r5, "mvpContext");
        super.m0(r4, r5);
        com.yy.base.logger.m.l("AbsVoiceRoomPlugin", "initCommonPresenter", new Object[0]);
        View r0 = r4.m(R.id.themeHolder);
        if (r0 == null) goto L5;
        ((ThemePresenter) r5.getPresenter(ThemePresenter.class)).ta(r0);
    L5:
        View r6 = r4.m(R.id.seatHolder);
        if (r6 == null) goto L8;
        ((SeatPresenter) r5.getPresenter(SeatPresenter.class)).ta(r6);
    L8:
        AbsPluginPresenter r7 = (AbsPluginPresenter) r5.getPresenter(AbsPluginPresenter.class);
    }

    @Override // com.yy.hiyo.channel.plugins.base.CommonPageStylePlugin
    protected void o0(@NotNull PAGE r4, @NotNull CONTEXT r5) {
        Intrinsics.checkNotNullParameter(r4, "page");
        Intrinsics.checkNotNullParameter(r5, "mvpContext");
        super.o0(r4, r5);
        boolean r6 = false;
        com.yy.base.logger.m.l("AbsVoiceRoomPlugin", "initFinalPresenter", new Object[0]);
        r5.getPresenter(SeatTipsPresenter.class);
        r5.getPresenter(EntranceShowPresenter.class);
        r5.getPresenter(RoomActivityListPresenter.class);
        r5.getPresenter(FollowPresenter.class);
        r5.getPresenter(RoomGameAndActivityListPresenter.class);
        r5.getPresenter(VoiceFilterPresenter.class);
        r5.getPresenter(SeatLocationPresenter.class);
        r5.getPresenter(PartyTipsPresenter.class);
        ChannelInfo r0 = r5.getChannel().t().baseInfo;
        if (r0 != null) goto L5;
    L7:
        if (r6 == false) goto L9;
        r5.getPresenter(GroupPartyPresenter.class);
    L9:
        r5.getPresenter(ShareTipStrategyPresenter.class);
        r5.getPresenter(SocialMatchPresenter.class);
        r5.getPresenter(FollowStayPresenter.class);
        r5.getPresenter(BarragePresenter.class);
        r5.getPresenter(BottomPopWindowGuidePresenter.class);
        r5.getPresenter(YYCodeExpandParamPresenter.class);
        r5.getPresenter(LiveCpuPresenter.class);
        r5.getPresenter(AutoInviteSitDownPresenter.class);
        r5.getPresenter(TurnTablePresenter.class);
        r5.getPresenter(CheckPresenter.class);
        r5.getPresenter(SeatAnimPresenterProxy.class);
        if (r5.getChannel().R2().yf().mode != 1) goto L12;
        r5.getPresenter(GameLobbyPresenter.class);
    L12:
        r5.getPresenter(ChannelToolsPresenter.class);
        if (ChannelDefine.l(r5.getChannel().R2().yf().mode) == false) goto L16;
        r5.getPresenter(RoomActivityGuidePresenter.class);
        return;
    L16:
        return;
    L5:
        if (r0.isGroupParty() != true) goto L7;
        r6 = true;
        goto L7
    }

    @Override // com.yy.hiyo.channel.plugins.base.CommonPageStylePlugin, com.yy.hiyo.channel.cbase.AbsPlugin
    public void y(@NotNull Message r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.MessageBody.MSG);
        super.y(r4);
        int r1 = r4.what;
        if (r1 != com.yy.hiyo.channel.b.y) goto L8;
        if ((r4.obj instanceof ShowGiftPanelParam) == false) goto L42;
        IRevenueToolsModulePresenter r0 = (IRevenueToolsModulePresenter) r().getPresenter(IRevenueToolsModulePresenter.class);
        Object r5 = r4.obj;
        Intrinsics.f(r5, "null cannot be cast to non-null type com.yy.hiyo.wallet.base.revenue.gift.param.ShowGiftPanelParam");
        r0.zf((ShowGiftPanelParam) r5);
        return;
    L42:
        return;
    L8:
        if (r1 != com.yy.hiyo.channel.b.D) goto L11;
        ((IRevenueToolsModulePresenter) r().getPresenter(IRevenueToolsModulePresenter.class)).Lf();
        return;
    L11:
        if (r1 != com.yy.hiyo.channel.cbase.d.h) goto L14;
        ((IRevenueToolsModulePresenter) r().getPresenter(IRevenueToolsModulePresenter.class)).uf(r4);
        return;
    L14:
        if (r1 != com.yy.hiyo.channel.b.E) goto L21;
        Object r6 = r4.obj;
        if ((r6 instanceof com.yy.hiyo.channel.base.bean.m) == false) goto L18;
        Intrinsics.f(r6, "null cannot be cast to non-null type com.yy.hiyo.channel.base.bean.ChannelEmjioParam");
        long r2 = ((com.yy.hiyo.channel.base.bean.m) r6).a();
    L19:
        ((BottomPresenter) r().getPresenter(BottomPresenter.class)).Y8(r2);
        return;
    L18:
        r2 = -1;
        goto L19
    L21:
        if (r1 != com.yy.hiyo.channel.b.F) goto L24;
        ((ChannelToolsPresenter) r().getPresenter(ChannelToolsPresenter.class)).Vf(r4);
        return;
    L24:
        if (r1 != com.yy.hiyo.channel.cbase.d.x) goto L27;
        ((ScrollActPresenter) r().getPresenter(ScrollActPresenter.class)).zf(r4);
        return;
    L27:
        if (r1 != com.yy.hiyo.channel.b.z) goto L32;
        if (r().isDestroy() == true) goto L49;
        ((TopPresenter) r().getPresenter(TopPresenter.class)).Tf();
        return;
    L49:
        return;
    L32:
        if (r1 != com.yy.hiyo.channel.b.f924J) goto L37;
        if (r().isDestroy() == true) goto L51;
        ((YYCodeExpandParamPresenter) r().getPresenter(YYCodeExpandParamPresenter.class)).jf(r4.obj);
        return;
    L51:
        return;
    L37:
        if (r1 == com.yy.hiyo.channel.b.G) goto L39;
        return;
    L39:
        if (r().isDestroy() == true) goto L54;
        N0(r4);
        return;
    }
}
