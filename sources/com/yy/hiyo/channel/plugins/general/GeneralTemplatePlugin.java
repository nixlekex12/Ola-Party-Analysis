package com.yy.hiyo.channel.plugins.general;

import android.os.Message;
import android.view.View;
import android.view.ViewParent;
import androidx.lifecycle.d0;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.utils.w0;
import com.yy.framework.core.m;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.service.j;
import com.yy.hiyo.channel.base.service.m1;
import com.yy.hiyo.channel.base.service.p1;
import com.yy.hiyo.channel.cbase.AbsChannelWindow;
import com.yy.hiyo.channel.cbase.context.ChannelPageContext;
import com.yy.hiyo.channel.cbase.module.game.IGamePlayPresenter;
import com.yy.hiyo.channel.cbase.publicscreen.callback.IPublicScreenModulePresenter;
import com.yy.hiyo.channel.component.announcement.NoticePresenter;
import com.yy.hiyo.channel.component.base.ProxyPresenter;
import com.yy.hiyo.channel.component.bottombar.BottomPresenter;
import com.yy.hiyo.channel.component.categorysettingguide.CategorySettingGuidePresenter;
import com.yy.hiyo.channel.component.channelactivity.ChannelPartyNotifyPresenter;
import com.yy.hiyo.channel.component.channelspace.ChannelZonePresenter;
import com.yy.hiyo.channel.component.compat.GroupOptPresenter;
import com.yy.hiyo.channel.component.familygroup.FamilyBannerActivityPresenter;
import com.yy.hiyo.channel.component.familyparty.FamilyPartyPresenter;
import com.yy.hiyo.channel.component.invite.InvitePresenter;
import com.yy.hiyo.channel.component.invite.channel.ChannelInvitePresenter;
import com.yy.hiyo.channel.component.notice.ChannelNoticePresenter;
import com.yy.hiyo.channel.component.profile.profilecard.base.ProfileCardPresenter;
import com.yy.hiyo.channel.component.profile.profilecard.channel.ChannelProfileCardPresenter;
import com.yy.hiyo.channel.component.seat.SeatPresenter;
import com.yy.hiyo.channel.component.tag.LinkTagPresenter;
import com.yy.hiyo.channel.component.textgroup.gameplay.tabchallenge.ChallengePresenter;
import com.yy.hiyo.channel.component.topbar.TopPresenter;
import com.yy.hiyo.channel.component.topnotice.RiskTipsPresenter;
import com.yy.hiyo.channel.component.voicechat.VoiceChatPresenter;
import com.yy.hiyo.channel.module.family.FamilyCommonPresent;
import com.yy.hiyo.channel.module.main.channeltitle.ChannelTitlePresenter;
import com.yy.hiyo.channel.module.main.member.ChannelMemberPresenter;
import com.yy.hiyo.channel.module.main.plugins.general.PartyPanelViewModel;
import com.yy.hiyo.channel.plugins.base.CommonPageStylePlugin;
import com.yy.hiyo.channel.plugins.base.CommonStylePage;
import com.yy.hiyo.channel.plugins.general.bg.BgPresenter;
import com.yy.hiyo.channel.plugins.general.bottombar.BasicBottomPresenter;
import com.yy.hiyo.channel.plugins.general.crawler.CrawlerPresenter;
import com.yy.hiyo.channel.plugins.general.family.FamilyInfoPresenter;
import com.yy.hiyo.channel.plugins.general.family.FamilyMallEntPresenter;
import com.yy.hiyo.channel.plugins.general.family.GeneralFamilyPresenter;
import com.yy.hiyo.channel.plugins.general.guide.FamilyLevelFeatureGuidePresenter;
import com.yy.hiyo.channel.plugins.general.innerpresenter.GameOpenChannelPresenter;
import com.yy.hiyo.channel.plugins.general.innerpresenter.GeneralNoticePresenter;
import com.yy.hiyo.channel.plugins.general.innerpresenter.GeneralProxyPresenter;
import com.yy.hiyo.channel.plugins.general.innerpresenter.GeneralVoiceChatPresenter;
import com.yy.hiyo.channel.plugins.general.innerpresenter.LevelGuidePresenter;
import com.yy.hiyo.channel.plugins.general.innerpresenter.SetAllMemberDisturbPresenter;
import com.yy.hiyo.channel.plugins.general.innerpresenter.VoiceCallPresenter;
import com.yy.hiyo.channel.plugins.general.online.OnlineBarPresenter;
import com.yy.hiyo.channel.plugins.general.online.OnlineEntPresenter;
import com.yy.hiyo.channel.plugins.general.party.main.PartyPresenter;
import com.yy.hiyo.channel.plugins.general.playpannel.BasicAssistGameRoomPresenter;
import com.yy.hiyo.channel.plugins.general.playpannel.BubblePanelPresenter;
import com.yy.hiyo.channel.plugins.general.playpannel.GroupPlayMiniPanelPresenter;
import com.yy.hiyo.channel.plugins.general.playpannel.GroupPlayMiniWaitPresenter;
import com.yy.hiyo.channel.plugins.general.playpannel.GroupPlayPanelPresenter;
import com.yy.hiyo.channel.plugins.general.playpannel.game.BasicRoomGamePlayPresenter;
import com.yy.hiyo.channel.plugins.general.seat.gamevoiceseat.ChannelGameVoiceSeatPresenter;
import com.yy.hiyo.channel.plugins.general.seat.voiceseat.ChannelGroupVoiceSeatPresenter;
import com.yy.hiyo.channel.plugins.general.task.TaskEntrancePresenter;
import com.yy.hiyo.channel.plugins.general.teamup.MakeTeamUpCardPanelPresenter;
import com.yy.hiyo.channel.plugins.general.teamup.MakeTeamUpEntPresenter;
import com.yy.hiyo.channel.plugins.general.topbar.GeneralTopPresenter;
import com.yy.hiyo.channel.plugins.general.vault.VaultEntrancePresenter;
import com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.GameLobbyPresenter;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.AbsPluginPresenter;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.assistgame.game.AssistGameRoomPresenter;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.game.GamePlayPresenter;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.service.i;
import com.yy.hiyo.voice.base.SceneAudioConfig;
import com.yy.weight.YYPlaceHolderView;
import java.util.Iterator;
import java.util.List;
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
public final class GeneralTemplatePlugin extends CommonPageStylePlugin<c, ChannelPageContext<c>> {

    @NotNull
    private final m n;
    private ChannelPageContext<c> o;
    private boolean p;

    public GeneralTemplatePlugin(@NotNull j r2, @NotNull EnterParam r3, @NotNull ChannelPluginData r4, @NotNull m r5, @NotNull com.yy.hiyo.channel.cbase.j r6) {
        Intrinsics.checkNotNullParameter(r2, "channel");
        Intrinsics.checkNotNullParameter(r3, "enterParam");
        Intrinsics.checkNotNullParameter(r4, "pluginData");
        Intrinsics.checkNotNullParameter(r5, "env");
        Intrinsics.checkNotNullParameter(r6, "pluginCallback");
        super(r2, r3, r4, r5, r6);
        this.n = r5;
    }

    private final void B0() {
        List<GameInfo> r0 = ((i) ServiceManagerProxy.getService(i.class)).getCreateRoomOuterGameList();
        Intrinsics.checkNotNullExpressionValue(r0, "gameInfoList");
        Iterator<T> r1 = r0.iterator();
    L4:
        if (r1.hasNext() == false) goto L6;
        GameInfo r2 = (GameInfo) r1.next();
        ((m1) ServiceManagerProxy.getService(m1.class)).F9(r2.gid, null);
        goto L4
    }

    private final void F0(ChannelPageContext<c> r4, c r5) {
        ChannelInfo r0 = r4.getChannel().t().baseInfo;
        boolean r1 = true;
        if (r0 != null) goto L5;
    L7:
        r1 = false;
    L8:
        if (r1 == true) goto L10;
        return;
    L10:
        YYPlaceHolderView r6 = r5.l(R.id.activityHolder);
        if (r6 == null) goto L14;
        ((FamilyBannerActivityPresenter) r4.getPresenter(FamilyBannerActivityPresenter.class)).ta(r6);
        return;
    L14:
        return;
    L5:
        if (r0.isFamily() != true) goto L7;
        goto L7
    }

    private final void I0(ChannelPageContext<c> r5, c r6) {
        ChannelPartyNotifyPresenter r0 = (ChannelPartyNotifyPresenter) r5.getPresenter(ChannelPartyNotifyPresenter.class);
        YYPlaceHolderView r1 = r6.l(R.id.channelPartyNoticeHolder);
        if (r1 == null) goto L5;
        r0.ta(r1);
    L5:
        YYPlaceHolderView r2 = r6.l(R.id.channelPartyEntranceGuideHolder);
        if (r2 == null) goto L8;
        r0.tf(r2);
    L8:
        ChannelInfo r3 = r5.getChannel().t().baseInfo;
        boolean r4 = true;
        if (r3 != null) goto L11;
    L13:
        boolean r7 = false;
    L14:
        if (r7 == true) goto L27;
        p1 r8 = r5.getChannel().s3();
        if (r8 != null) goto L18;
    L20:
        r4 = false;
    L21:
        if (r4 == true) goto L29;
        YYPlaceHolderView r9 = r6.l(R.id.channel_activity_display_holder);
        if (r9 == null) goto L28;
        r0.xf(r9);
        return;
    L28:
        return;
    L29:
        return;
    L18:
        if (r8.c4() != true) goto L20;
    L27:
        return;
    L11:
        if (r3.isFamily() != true) goto L13;
        r7 = true;
        goto L14
    }

    private final void K0(ChannelPageContext<c> r2, c r3) {
        ChannelNoticePresenter r4 = (ChannelNoticePresenter) r2.getPresenter(ChannelNoticePresenter.class);
        YYPlaceHolderView r5 = r3.l(R.id.channel_notice_holder);
        if (r5 == null) goto L6;
        r4.ta(r5);
        return;
    }

    private final void L0(ChannelPageContext<c> r4, c r5) {
        ChannelInfo r0 = r4.getChannel().t().baseInfo;
        boolean r1 = true;
        if (r0 != null) goto L5;
    L7:
        boolean r2 = false;
    L8:
        if (r2 == true) goto L21;
        p1 r3 = r4.getChannel().s3();
        if (r3 != null) goto L12;
    L14:
        r1 = false;
    L15:
        if (r1 == true) goto L23;
        ChannelZonePresenter r6 = (ChannelZonePresenter) r4.getPresenter(ChannelZonePresenter.class);
        YYPlaceHolderView r7 = r5.l(R.id.zone_display_holder);
        if (r7 == null) goto L22;
        r6.ta(r7);
        return;
    L22:
        return;
    L23:
        return;
    L12:
        if (r3.c4() != true) goto L14;
    L21:
        return;
    L5:
        if (r0.isFamily() != true) goto L7;
        r2 = true;
        goto L8
    }

    private final void O0(ChannelPageContext<c> r4, c r5) {
        ChannelInfo r0 = r4.getChannel().t().baseInfo;
        boolean r1 = true;
        if (r0 != null) goto L5;
    L7:
        r1 = false;
    L8:
        if (r1 == true) goto L10;
        return;
    L10:
        FamilyMallEntPresenter r6 = (FamilyMallEntPresenter) r4.getPresenter(FamilyMallEntPresenter.class);
        YYPlaceHolderView r7 = r5.l(R.id.family_mall_holder);
        if (r7 == null) goto L14;
        r6.ta(r7);
        return;
    L14:
        return;
    L5:
        if (r0.isFamily() != true) goto L7;
        goto L7
    }

    private final void R0(ChannelPageContext<c> r4, c r5) {
        ChannelInfo r0 = r4.getChannel().t().baseInfo;
        boolean r1 = true;
        if (r0 != null) goto L5;
    L7:
        r1 = false;
    L8:
        if (r1 == true) goto L10;
        return;
    L10:
        FamilyPartyPresenter r6 = (FamilyPartyPresenter) r4.getPresenter(FamilyPartyPresenter.class);
        YYPlaceHolderView r2 = r5.l(R.id.family_party_notice_holder);
        if (r2 == null) goto L13;
        r6.ta(r2);
    L13:
        YYPlaceHolderView r7 = r5.l(R.id.family_party_flag_holder);
        if (r7 == null) goto L17;
        r6.Af(r7);
        return;
    L17:
        return;
    L5:
        if (r0.isFamily() != true) goto L7;
        goto L7
    }

    private final void T0(c r3, ChannelPageContext<c> r4) {
        boolean r0 = getChannel().s3().c4();
        YYPlaceHolderView r5 = r3.l(R.id.miniPanelHolder);
        if (r0 == false) goto L6;
        if (r5 == null) goto L9;
        ((GroupPlayMiniWaitPresenter) r4.getPresenter(GroupPlayMiniWaitPresenter.class)).ta(r5);
        return;
    L9:
        return;
    L6:
        if (r5 == null) goto L11;
        ((GroupPlayMiniPanelPresenter) r4.getPresenter(GroupPlayMiniPanelPresenter.class)).ta(r5);
        return;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void U0(c r4) {
        YYPlaceHolderView r0 = r4.l(R.id.online_bar);
        if (r0 == null) goto L5;
        ((OnlineBarPresenter) ((ChannelPageContext) r()).getPresenter(OnlineBarPresenter.class)).ta(r0);
    L5:
        YYPlaceHolderView r5 = r4.l(R.id.onlineEnt);
        if (r5 == null) goto L9;
        ((OnlineEntPresenter) ((ChannelPageContext) r()).getPresenter(OnlineEntPresenter.class)).ta(r5);
        return;
    }

    private final void V0(View r9) {
        if (getChannel().s3().c4() == true) goto L5;
        return;
    L5:
        if ((r9.getParent() instanceof YYConstraintLayout) == false) goto L17;
        androidx.constraintlayout.widget.b r0 = new androidx.constraintlayout.widget.b();
        ViewParent r1 = r9.getParent();
        Intrinsics.f(r1, "null cannot be cast to non-null type com.yy.base.memoryrecycle.views.YYConstraintLayout");
        r0.l((YYConstraintLayout) r1);
        r0.j(R.id.playPanelHolder, 3);
        ChannelInfo r2 = getChannel().t().baseInfo;
        if (r2 == null) goto L9;
        Boolean r3 = Boolean.valueOf(r2.isFamily());
    L11:
        if (com.yy.appbase.extension.a.a(r3) == false) goto L13;
        float r4 = 160.0f;
    L14:
        r0.o(R.id.playPanelHolder, 3, R.id.topBarHolder, 4, w0.d(r4));
        ViewParent r10 = r9.getParent();
        Intrinsics.f(r10, "null cannot be cast to non-null type com.yy.base.memoryrecycle.views.YYConstraintLayout");
        r0.d((YYConstraintLayout) r10);
        return;
    L13:
        r4 = 112.0f;
        goto L14
    L9:
        r3 = null;
        goto L11
    }

    private final void X0(ChannelPageContext<c> r4, c r5) {
        ChannelInfo r0 = r4.getChannel().t().baseInfo;
        boolean r1 = true;
        if (r0 != null) goto L5;
    L7:
        r1 = false;
    L8:
        if (r1 == true) goto L10;
        return;
    L10:
        TaskEntrancePresenter r6 = (TaskEntrancePresenter) r4.getPresenter(TaskEntrancePresenter.class);
        r6.Ff("1");
        YYPlaceHolderView r7 = r5.l(R.id.task_holder);
        if (r7 == null) goto L13;
        r6.ta(r7);
    L13:
        r6.Gf();
        return;
    L5:
        if (r0.isFamily() != true) goto L7;
        goto L7
    }

    private final void Z0(c r3, ChannelPageContext<c> r4) {
        if (getChannel().s3().c4() == false) goto L11;
        YYPlaceHolderView r0 = r3.l(R.id.teamupEnt);
        if (r0 == null) goto L7;
        ((MakeTeamUpEntPresenter) r4.getPresenter(MakeTeamUpEntPresenter.class)).ta(r0);
    L7:
        YYPlaceHolderView r5 = r3.l(R.id.team_up_card_holder);
        if (r5 == null) goto L12;
        ((MakeTeamUpCardPanelPresenter) r4.getPresenter(MakeTeamUpCardPanelPresenter.class)).ta(r5);
        return;
    L12:
        return;
    }

    private final void a1(ChannelPageContext<c> r4, c r5) {
        ChannelInfo r0 = r4.getChannel().t().baseInfo;
        boolean r1 = true;
        if (r0 != null) goto L5;
    L7:
        r1 = false;
    L8:
        if (r1 == true) goto L10;
        return;
    L10:
        VaultEntrancePresenter r6 = (VaultEntrancePresenter) r4.getPresenter(VaultEntrancePresenter.class);
        r6.Wf("1");
        YYPlaceHolderView r7 = r5.l(R.id.vault_holder);
        if (r7 == null) goto L14;
        r6.ta(r7);
        return;
    L14:
        return;
    L5:
        if (r0.isFamily() != true) goto L7;
        goto L7
    }

    private static final void b1(GeneralTemplatePlugin r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        super.K();
    }

    public static /* synthetic */ void w0(GeneralTemplatePlugin r0) {
        b1(r0);
    }

    @NotNull
    protected ChannelPageContext<c> A0(@NotNull ChannelPluginData r3) {
        Intrinsics.checkNotNullParameter(r3, "pluginData");
        if (this.p == true) goto L5;
        this.o = new ChannelPageContext(getChannel(), p());
        this.p = true;
    L5:
        ChannelPageContext<c> r4 = this.o;
        if (r4 != null) goto L9;
        Intrinsics.x("channelContext");
        return null;
    L9:
        return r4;
    }

    protected void H0(@NotNull c r4, @NotNull ChannelPageContext<c> r5) {
        Intrinsics.checkNotNullParameter(r4, "page");
        Intrinsics.checkNotNullParameter(r5, "mvpContext");
        super.l0(r4, r5);
        ChannelInfo r0 = r5.getChannel().t().baseInfo;
        boolean r1 = true;
        if (r0 != null) goto L5;
    L7:
        r1 = false;
    L8:
        if (r1 == false) goto L10;
        r5.getPresenter(CrawlerPresenter.class);
    L10:
        ((BgPresenter) r5.getPresenter(BgPresenter.class)).kf();
        r5.getPresenter(GameLobbyPresenter.class);
        r5.getPresenter(ChallengePresenter.class);
        r5.getPresenter(NoticePresenter.class);
        r5.getPresenter(GroupOptPresenter.class);
        r5.getPresenter(RiskTipsPresenter.class);
        r5.getPresenter(LevelGuidePresenter.class);
        B0();
        if (getChannel().t3().d4() != 15) goto L13;
        r5.getPresenter(LinkTagPresenter.class);
    L13:
        F0(r5, r4);
        ((BasicBottomPresenter) r5.getPresenter(BasicBottomPresenter.class)).Nj(R.drawable.ico_bottom_add_white);
        getChannel().W2().n();
        return;
    L5:
        if (r0.isCrawler() != true) goto L7;
        goto L7
    }

    @Override // com.yy.hiyo.channel.cbase.AbsPlugin
    public boolean I() {
        return true;
    }

    @Override // com.yy.hiyo.channel.plugins.base.CommonPageStylePlugin, com.yy.hiyo.channel.cbase.AbsPlugin
    public boolean K() {
        ChannelPageContext<c> r1 = this.o;
        ChannelPageContext<c> r2 = null;
        if (r1 != null) goto L6;
        Intrinsics.x("channelContext");
        r1 = null;
    L6:
        if (r1.isDestroy() == true) goto L8;
        ChannelPageContext<c> r3 = this.o;
        if (r3 != null) goto L12;
        Intrinsics.x("channelContext");
        r3 = null;
    L12:
        ((IPublicScreenModulePresenter) r3.getPresenter(IPublicScreenModulePresenter.class)).qf();
        ChannelPageContext<c> r4 = this.o;
        if (r4 != null) goto L16;
        Intrinsics.x("channelContext");
        r4 = null;
    L16:
        if (((PartyPresenter) r4.getPresenter(PartyPresenter.class)).kf() == false) goto L23;
        ChannelPageContext<c> r5 = this.o;
        if (r5 != null) goto L20;
        Intrinsics.x("channelContext");
    L21:
        ((PartyPresenter) r2.getPresenter(PartyPresenter.class)).Df(true);
        return true;
    L20:
        r2 = r5;
        goto L21
    L23:
        ChannelPageContext<c> r0 = this.o;
        if (r0 != null) goto L26;
        Intrinsics.x("channelContext");
    L28:
        if (((BasicRoomGamePlayPresenter) r2.getPresenter(BasicRoomGamePlayPresenter.class)).Cf(new d(this)) == false) goto L31;
        return true;
    L31:
        return super.K();
    L26:
        r2 = r0;
        goto L28
    L8:
        return super.K();
    }

    protected void N0(@NotNull c r4, @NotNull ChannelPageContext<c> r5) {
        Intrinsics.checkNotNullParameter(r4, "page");
        Intrinsics.checkNotNullParameter(r5, "mvpContext");
        super.m0(r4, r5);
        YYFrameLayout r1 = (YYFrameLayout) r4.m(R.id.recordLayer);
        if (r1 == null) goto L5;
        ((VoiceChatPresenter) r5.getPresenter(VoiceChatPresenter.class)).mf(r1);
    L5:
        YYPlaceHolderView r2 = r4.l(R.id.vcHolder);
        if (r2 == null) goto L8;
        ((VoiceCallPresenter) r5.getPresenter(VoiceCallPresenter.class)).ta(r2);
    L8:
        r5.getPresenter(SetAllMemberDisturbPresenter.class);
        YYPlaceHolderView r3 = r4.l(R.id.bgHolder);
        if (r3 == null) goto L12;
        ((BgPresenter) r5.getPresenter(BgPresenter.class)).ta(r3);
    L12:
        if (((GameOpenChannelPresenter) r5.getPresenter(GameOpenChannelPresenter.class)).jf() == false) goto L16;
        YYPlaceHolderView r6 = r4.l(R.id.noticeHolder);
        if (r6 == null) goto L16;
        ((NoticePresenter) r5.getPresenter(NoticePresenter.class)).ta(r6);
    L16:
        a1(r5, r4);
        X0(r5, r4);
        R0(r5, r4);
        O0(r5, r4);
        I0(r5, r4);
        K0(r5, r4);
        L0(r5, r4);
        ((ChannelNoticePresenter) r5.getPresenter(ChannelNoticePresenter.class)).wf(r5.getChannel().t());
        r5.getPresenter(CategorySettingGuidePresenter.class);
        YYPlaceHolderView r7 = r4.l(R.id.playPanelHolder);
        if (r7 == null) goto L19;
        V0(r7);
        ((GroupPlayPanelPresenter) r5.getPresenter(GroupPlayPanelPresenter.class)).ta(r7);
    L19:
        T0(r4, r5);
        YYPlaceHolderView r8 = r4.l(R.id.bubblePanelHolder);
        if (r8 == null) goto L22;
        ((BubblePanelPresenter) r5.getPresenter(BubblePanelPresenter.class)).ta(r8);
    L22:
        Z0(r4, r5);
        U0(r4);
        ChannelInfo r9 = r5.getChannel().t().baseInfo;
        if (r9 == null) goto L25;
        Boolean r10 = Boolean.valueOf(r9.isFamily());
    L27:
        if (com.yy.appbase.extension.a.a(r10) == true) goto L29;
    L47:
        r5.getPresenter(ChannelMemberPresenter.class);
        r5.getPresenter(ChannelTitlePresenter.class);
        return;
    L29:
        if (r5.F7().forceShowHomePage == false) goto L31;
    L46:
        ((FamilyInfoPresenter) r5.getPresenter(FamilyInfoPresenter.class)).qf(new GeneralTemplatePlugin$initCommonPresenter$2(this));
        ((FamilyInfoPresenter) r5.getPresenter(FamilyInfoPresenter.class)).rf();
        goto L47
    L31:
        if (getChannel().t3().x4(com.yy.appbase.account.b.n()) == true) goto L47;
        if (r5.F7().joinChannel == true) goto L47;
        ChannelInfo r11 = r5.getChannel().t().baseInfo;
        boolean r12 = false;
        if (r11 != null) goto L37;
    L39:
        if (r12 == false) goto L47;
        if (r5.F7().entry == 47) goto L47;
        if (r5.F7().entry == EnterParam.e.t) goto L47;
        if (r5.F7().skipGroupInfoPage == true) goto L47;
    L37:
        if (r11.isCrawler() == true) goto L39;
        r12 = true;
        goto L39
    L25:
        r10 = null;
        goto L27
    }

    protected void S0(@NotNull c r2, @NotNull ChannelPageContext<c> r3) {
        Intrinsics.checkNotNullParameter(r2, "page");
        Intrinsics.checkNotNullParameter(r3, "mvpContext");
        super.o0(r2, r3);
        FamilyLevelFeatureGuidePresenter r4 = (FamilyLevelFeatureGuidePresenter) r3.getPresenter(FamilyLevelFeatureGuidePresenter.class);
    }

    @Override // com.yy.hiyo.channel.cbase.AbsPlugin
    public /* bridge */ /* synthetic */ com.yy.hiyo.channel.cbase.c h(AbsChannelWindow r1) {
        return y0(r1);
    }

    @Override // com.yy.hiyo.channel.cbase.AbsPlugin
    public /* bridge */ /* synthetic */ com.yy.hiyo.channel.cbase.context.c i(ChannelPluginData r1) {
        return A0(r1);
    }

    @Override // com.yy.hiyo.channel.cbase.AbsPlugin
    @NotNull
    protected Map<Class<? extends d0>, Class<? extends d0>> k() {
        return j0.o(super.k(), j0.k(new Pair[]{o.a(SeatPresenter.class, ChannelGroupVoiceSeatPresenter.class), o.a(SeatPresenter.class, ChannelGameVoiceSeatPresenter.class), o.a(ProfileCardPresenter.class, ChannelProfileCardPresenter.class), o.a(InvitePresenter.class, ChannelInvitePresenter.class), o.a(ProxyPresenter.class, GeneralProxyPresenter.class), o.a(TopPresenter.class, GeneralTopPresenter.class), o.a(BottomPresenter.class, BasicBottomPresenter.class), o.a(NoticePresenter.class, GeneralNoticePresenter.class), o.a(VoiceChatPresenter.class, GeneralVoiceChatPresenter.class), o.a(PartyPanelViewModel.class, PartyPresenter.class), o.a(FamilyCommonPresent.class, GeneralFamilyPresenter.class), o.a(IGamePlayPresenter.class, GamePlayPresenter.class), o.a(AssistGameRoomPresenter.class, BasicAssistGameRoomPresenter.class), o.a(AbsPluginPresenter.class, BasicRoomGamePlayPresenter.class)}));
    }

    @Override // com.yy.hiyo.channel.cbase.AbsPlugin
    public void l() {
        super.l();
        getChannel().W2().onLeave();
    }

    @Override // com.yy.hiyo.channel.plugins.base.CommonPageStylePlugin
    public /* bridge */ /* synthetic */ void l0(CommonStylePage r1, com.yy.hiyo.channel.cbase.context.c r2) {
        H0((c) r1, (ChannelPageContext) r2);
    }

    @Override // com.yy.hiyo.channel.plugins.base.CommonPageStylePlugin
    public /* bridge */ /* synthetic */ void m0(CommonStylePage r1, com.yy.hiyo.channel.cbase.context.c r2) {
        N0((c) r1, (ChannelPageContext) r2);
    }

    @Override // com.yy.hiyo.channel.plugins.base.CommonPageStylePlugin
    public /* bridge */ /* synthetic */ void o0(CommonStylePage r1, com.yy.hiyo.channel.cbase.context.c r2) {
        S0((c) r1, (ChannelPageContext) r2);
    }

    @Override // com.yy.hiyo.channel.cbase.AbsPlugin
    @NotNull
    public SceneAudioConfig u() {
        return SceneAudioConfig.Companion.g();
    }

    @NotNull
    protected c y0(@NotNull AbsChannelWindow r2) {
        Intrinsics.checkNotNullParameter(r2, "window");
        return new c(r2, this);
    }

    @Override // com.yy.hiyo.channel.plugins.base.CommonPageStylePlugin, com.yy.hiyo.channel.cbase.AbsPlugin
    @Nullable
    public Object z(@NotNull Message r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.MSG);
        if (r3.what != com.yy.hiyo.channel.b.o) goto L10;
        ChannelPageContext<c> r4 = this.o;
        if (r4 != null) goto L8;
        Intrinsics.x("channelContext");
        r4 = null;
    L8:
        return Boolean.valueOf(((GameOpenChannelPresenter) r4.getPresenter(GameOpenChannelPresenter.class)).jf());
    L10:
        return super.z(r3);
    }
}
