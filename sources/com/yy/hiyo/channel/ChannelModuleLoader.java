package com.yy.hiyo.channel;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.utils.DontProguardClass;
import com.yy.hiyo.channel.base.service.r;
import com.yy.hiyo.channel.cbase.roomfollow.RoomFollowService;
import com.yy.hiyo.channel.component.bottombar.ChannelToolsService;
import com.yy.hiyo.channel.component.familygroup.familycall.serarch.ChannelSearchWindowController;
import com.yy.hiyo.channel.component.familygroup.setting.FamilyMemberListController;
import com.yy.hiyo.channel.component.familygroup.setting.FamilyMemberService;
import com.yy.hiyo.channel.component.hat.HatService;
import com.yy.hiyo.channel.component.invite.friendV2.recent.ShareRecentPlayerService;
import com.yy.hiyo.channel.component.invite.friendV2.recommend.RecommendPageService;
import com.yy.hiyo.channel.component.profile.giftflashlv.GfPrivilegeService;
import com.yy.hiyo.channel.component.profile.honor.ChannelHonorService;
import com.yy.hiyo.channel.component.setting.controller.ChannelAddBlackController;
import com.yy.hiyo.channel.component.setting.controller.ChannelAddWhiteController;
import com.yy.hiyo.channel.component.setting.controller.ChannelBlackListController;
import com.yy.hiyo.channel.component.setting.controller.ChannelEditAvatarController;
import com.yy.hiyo.channel.component.setting.controller.ChannelInviteListController;
import com.yy.hiyo.channel.component.setting.controller.ChannelMemberListController;
import com.yy.hiyo.channel.component.setting.controller.ChannelMiniSettingController;
import com.yy.hiyo.channel.component.setting.controller.ChannelPermissionSettingController;
import com.yy.hiyo.channel.component.setting.controller.ChannelProfileEditController;
import com.yy.hiyo.channel.component.setting.controller.ChannelSelectorController;
import com.yy.hiyo.channel.component.setting.controller.ChannelSettingController;
import com.yy.hiyo.channel.component.setting.controller.ChannelViewTextController;
import com.yy.hiyo.channel.component.setting.controller.ChannelWhiteListController;
import com.yy.hiyo.channel.component.setting.controller.RoomProfileController;
import com.yy.hiyo.channel.component.setting.theme.ChannelThemeController;
import com.yy.hiyo.channel.component.setting.theme.ChannelThemeService;
import com.yy.hiyo.channel.module.endpage.ChannelEndPageController;
import com.yy.hiyo.channel.module.mycreated.CreatedChannelService;
import com.yy.hiyo.channel.module.notice.newnotice.ChannelNoticeControllerNew;
import com.yy.hiyo.channel.module.search.ChannelSearchController;
import com.yy.hiyo.channel.module.secretcall.SecretCallService;
import com.yy.hiyo.channel.service.ChannelPushStatService;
import com.yy.hiyo.channel.service.channelgroup.GroupActivityService;
import com.yy.hiyo.channel.service.paidlive.PaidLiveService;
import com.yy.hiyo.channel.service.party3d.ChannelSceneHistoryService;
import com.yy.hiyo.channel.service.recommend.DeepLinkChannelService;
import com.yy.hiyo.channel.service.role.ChannelJoinStatusService;
import com.yy.hiyo.channel.service.roomrecord.ChannelRoomRecordService;

/* JADX INFO: loaded from: classes6.dex */
@DontProguardClass
public class ChannelModuleLoader extends com.yy.appbase.core.a {
    public ChannelModuleLoader() {
    }

    public static /* synthetic */ com.yy.appbase.service.n A(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return lambda$afterStartupThreeSecond$17(r0, r1);
    }

    public static /* synthetic */ com.yy.hiyo.channel.base.service.m B(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return lambda$afterStartupThreeSecond$24(r0, r1);
    }

    public static /* synthetic */ com.yy.hiyo.channel.base.q C(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return lambda$afterStartupThreeSecond$16(r0, r1);
    }

    public static /* synthetic */ com.yy.hiyo.channel.base.service.c0 D(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return lambda$afterEnvInit$1(r0, r1);
    }

    public static /* synthetic */ com.yy.hiyo.channel.component.invite.friendV2.recent.a E(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return lambda$afterStartupFiveSecond$29(r0, r1);
    }

    public static /* synthetic */ com.yy.hiyo.channel.base.service.n0 F(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return lambda$afterStartupThreeSecond$20(r0, r1);
    }

    public static /* synthetic */ com.yy.appbase.service.k G(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return lambda$afterStartupOneSecond$13(r0, r1);
    }

    public static /* synthetic */ com.yy.hiyo.channel.module.recommend.base.j H(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return lambda$afterStartup$6(r0, r1);
    }

    public static /* synthetic */ com.yy.hiyo.channel.follow.room.a I(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return lambda$afterStartupThreeSecond$23(r0, r1);
    }

    public static /* synthetic */ com.yy.hiyo.channel.family.b J(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return lambda$afterStartupThreeSecond$26(r0, r1);
    }

    public static /* synthetic */ com.yy.hiyo.channel.secretcall.a K(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return lambda$registerSecretCallService$33(r0, r1);
    }

    public static /* synthetic */ com.yy.hiyo.channel.base.service.a1 L(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return lambda$afterStartupThreeSecond$27(r0, r1);
    }

    public static /* synthetic */ com.yy.hiyo.channel.theme.a M(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return lambda$afterStartupThreeSecond$25(r0, r1);
    }

    public static /* synthetic */ com.yy.hiyo.channel.base.service.x N(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return lambda$afterStartup$5(r0, r1);
    }

    public static /* synthetic */ com.yy.hiyo.channel.component.hat.c g(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return lambda$afterStartupThreeSecond$22(r0, r1);
    }

    public static /* synthetic */ com.yy.hiyo.channel.base.service.f0 h(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return lambda$afterStartupOneSecond$11(r0, r1);
    }

    public static /* synthetic */ com.yy.hiyo.channel.base.service.e i(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return lambda$afterStartupFiveSecond$28(r0, r1);
    }

    public static /* synthetic */ com.yy.hiyo.channel.common.b j(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return lambda$afterStartupThreeSecond$18(r0, r1);
    }

    public static /* synthetic */ com.yy.hiyo.channel.component.invite.friendV2.recommend.a k(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return lambda$afterStartupFiveSecond$32(r0, r1);
    }

    public static /* synthetic */ com.yy.hiyo.channel.base.service.channelpartyactivity.b l(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return lambda$afterStartupThreeSecond$15(r0, r1);
    }

    private static /* synthetic */ com.yy.hiyo.channel.base.t lambda$afterEnvInit$0(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return new com.yy.hiyo.channel.cbase.h(r0);
    }

    private static /* synthetic */ com.yy.hiyo.channel.base.service.c0 lambda$afterEnvInit$1(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return new DeepLinkChannelService();
    }

    private static /* synthetic */ com.yy.hiyo.channel.base.l lambda$afterEnvInit$2(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return new com.yy.hiyo.channel.service.c0(r0);
    }

    private static /* synthetic */ com.yy.hiyo.channel.guide.manager.b lambda$afterStartup$10(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return new com.yy.hiyo.channel.guide.manager.a();
    }

    private static /* synthetic */ com.yy.hiyo.channel.common.b lambda$afterStartup$3(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return new com.yy.hiyo.channel.service.common.a();
    }

    private static /* synthetic */ com.yy.hiyo.channel.base.service.q1 lambda$afterStartup$4(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return new com.yy.hiyo.channel.service.theme.b();
    }

    private static /* synthetic */ com.yy.hiyo.channel.base.service.x lambda$afterStartup$5(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return new CreatedChannelService();
    }

    private static /* synthetic */ com.yy.hiyo.channel.module.recommend.base.j lambda$afterStartup$6(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return new ChannelRoomRecordService();
    }

    private static /* synthetic */ com.yy.hiyo.channel.base.service.n1 lambda$afterStartup$7(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return new com.yy.hiyo.channel.service.h0();
    }

    private static /* synthetic */ y2 lambda$afterStartup$8(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return new com.yy.hiyo.channel.module.roomrecordpage.e();
    }

    private static /* synthetic */ r lambda$afterStartup$9(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return new ChannelSceneHistoryService();
    }

    private static /* synthetic */ com.yy.hiyo.channel.base.service.e lambda$afterStartupFiveSecond$28(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return new com.yy.hiyo.channel.component.bigface.p();
    }

    private static /* synthetic */ com.yy.hiyo.channel.component.invite.friendV2.recent.a lambda$afterStartupFiveSecond$29(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return new ShareRecentPlayerService();
    }

    private static /* synthetic */ com.yy.hiyo.channel.component.invite.friendV2.b lambda$afterStartupFiveSecond$30(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return new com.yy.hiyo.channel.component.invite.friendV2.d();
    }

    private static /* synthetic */ com.yy.hiyo.channel.component.invite.friendV2.channel.d lambda$afterStartupFiveSecond$31(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return new com.yy.hiyo.channel.component.invite.friendV2.channel.f();
    }

    private static /* synthetic */ com.yy.hiyo.channel.component.invite.friendV2.recommend.a lambda$afterStartupFiveSecond$32(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return new RecommendPageService();
    }

    private static /* synthetic */ com.yy.hiyo.channel.base.service.f0 lambda$afterStartupOneSecond$11(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return new com.yy.hiyo.channel.service.family.luckybag.c();
    }

    private static /* synthetic */ com.yy.hiyo.channel.base.v lambda$afterStartupOneSecond$12(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return new com.yy.hiyo.channel.service.sign.a();
    }

    private static /* synthetic */ com.yy.appbase.service.k lambda$afterStartupOneSecond$13(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return new ChannelPushStatService();
    }

    private static /* synthetic */ com.yy.hiyo.channel.base.service.familypartyactivity.d lambda$afterStartupThreeSecond$14(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return new com.yy.hiyo.channel.service.family.party.c();
    }

    private static /* synthetic */ com.yy.hiyo.channel.base.service.channelpartyactivity.b lambda$afterStartupThreeSecond$15(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return new GroupActivityService();
    }

    private static /* synthetic */ com.yy.hiyo.channel.base.q lambda$afterStartupThreeSecond$16(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return new com.yy.hiyo.channel.service.g();
    }

    private static /* synthetic */ com.yy.appbase.service.n lambda$afterStartupThreeSecond$17(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return new com.yy.hiyo.channel.service.customemoji.a(r0);
    }

    private static /* synthetic */ com.yy.hiyo.channel.common.b lambda$afterStartupThreeSecond$18(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return new com.yy.hiyo.channel.service.common.a();
    }

    private static /* synthetic */ com.yy.hiyo.channel.base.service.l lambda$afterStartupThreeSecond$19(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return new ChannelHonorService();
    }

    private static /* synthetic */ com.yy.hiyo.channel.base.service.n0 lambda$afterStartupThreeSecond$20(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return new GfPrivilegeService();
    }

    private static /* synthetic */ com.yy.hiyo.channel.base.service.t lambda$afterStartupThreeSecond$21(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return new ChannelToolsService();
    }

    private static /* synthetic */ com.yy.hiyo.channel.component.hat.c lambda$afterStartupThreeSecond$22(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return new HatService();
    }

    private static /* synthetic */ com.yy.hiyo.channel.follow.room.a lambda$afterStartupThreeSecond$23(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return new RoomFollowService();
    }

    private static /* synthetic */ com.yy.hiyo.channel.base.service.m lambda$afterStartupThreeSecond$24(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return new ChannelJoinStatusService();
    }

    private static /* synthetic */ com.yy.hiyo.channel.theme.a lambda$afterStartupThreeSecond$25(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return new ChannelThemeService();
    }

    private static /* synthetic */ com.yy.hiyo.channel.family.b lambda$afterStartupThreeSecond$26(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return new FamilyMemberService();
    }

    private static /* synthetic */ com.yy.hiyo.channel.base.service.a1 lambda$afterStartupThreeSecond$27(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return new PaidLiveService();
    }

    private static /* synthetic */ com.yy.hiyo.channel.secretcall.a lambda$registerSecretCallService$33(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return new SecretCallService(r0);
    }

    public static /* synthetic */ com.yy.hiyo.channel.guide.manager.b m(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return lambda$afterStartup$10(r0, r1);
    }

    public static /* synthetic */ com.yy.hiyo.channel.component.invite.friendV2.b n(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return lambda$afterStartupFiveSecond$30(r0, r1);
    }

    public static /* synthetic */ com.yy.hiyo.channel.base.service.t o(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return lambda$afterStartupThreeSecond$21(r0, r1);
    }

    public static /* synthetic */ com.yy.hiyo.channel.base.service.l p(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return lambda$afterStartupThreeSecond$19(r0, r1);
    }

    public static /* synthetic */ y2 q(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return lambda$afterStartup$8(r0, r1);
    }

    public static /* synthetic */ com.yy.hiyo.channel.base.service.q1 r(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return lambda$afterStartup$4(r0, r1);
    }

    private void registerAddChannelMasterListController() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.appbase.a.d.O, com.yy.appbase.a.d.g0}, new int[]{com.yy.appbase.notify.a.I}, com.yy.hiyo.channel.component.setting.controller.c.class, new a0());
    }

    private void registerAnchorLevelUpgradeController() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.hiyo.channel.cbase.d.q}, null, com.yy.hiyo.channel.module.anchorlevel.b.class, new p1());
    }

    private void registerChannelActivityDetailController() {
        int[] r0 = {com.yy.appbase.a.d.V0};
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(r0, new int[0], com.yy.hiyo.channel.component.channelactivity.detail.a.class, new j1());
    }

    private void registerChannelActivityListController() {
        int[] r0 = {b.B};
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(r0, new int[0], com.yy.hiyo.channel.component.channelactivity.list.a.class, new h1());
    }

    private void registerChannelAddBlackController() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{b.k}, null, ChannelAddBlackController.class, new w0());
    }

    private void registerChannelAddMusicController() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.hiyo.channel.component.music.addmusic.d.a, com.yy.hiyo.channel.component.music.addmusic.d.c, com.yy.hiyo.channel.component.music.addmusic.d.b | 1073741824}, null, com.yy.hiyo.channel.component.music.addmusic.b.class, new p2());
    }

    private void registerChannelAddWhiteController() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{b.l}, null, ChannelAddWhiteController.class, new h2());
    }

    private void registerChannelBackgroundController() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.appbase.a.d.f871J}, new int[]{com.yy.appbase.notify.a.I}, com.yy.hiyo.channel.component.setting.controller.e.class, new q());
    }

    private void registerChannelBlackListController() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{b.m}, null, ChannelBlackListController.class, new n1());
    }

    private void registerChannelCategorySettingController() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.appbase.a.d.m0, com.yy.appbase.a.d.n0, com.yy.appbase.a.d.o0}, null, com.yy.hiyo.channel.component.setting.controller.d.class, new u2());
    }

    private void registerChannelController() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.appbase.a.d.f, com.yy.appbase.a.d.b, com.yy.appbase.a.d.c, com.yy.appbase.a.d.d, com.yy.appbase.a.d.e, com.yy.appbase.a.d.h, com.yy.appbase.a.d.a | 1073741824, com.yy.appbase.a.d.g | 1073741824, com.yy.framework.core.d.CHANNEL_NEED_FORBID_TOAST | 1073741824, com.yy.framework.core.d.STOP_VOICE_ROOM_MUSIC | 1073741824, com.yy.hiyo.channel.cbase.d.L | 1073741824, com.yy.hiyo.channel.cbase.d.M | 1073741824, com.yy.hiyo.channel.cbase.d.N | 1073741824, com.yy.hiyo.channel.cbase.d.O | 1073741824, com.yy.hiyo.channel.cbase.d.P | 1073741824, com.yy.appbase.a.d.d1 | 1073741824, com.yy.appbase.a.d.W0 | 1073741824, b.y | 1073741824, b.D | 1073741824, com.yy.hiyo.channel.cbase.d.h | 1073741824, com.yy.hiyo.channel.cbase.d.x | 1073741824, b.E | 1073741824, com.yy.hiyo.channel.cbase.d.i | 1073741824, com.yy.hiyo.channel.cbase.d.j | 1073741824, com.yy.hiyo.channel.cbase.d.k | 1073741824, com.yy.hiyo.channel.cbase.d.l | 1073741824, com.yy.hiyo.channel.cbase.d.g | 1073741824, b.u, com.yy.hiyo.channel.cbase.d.a, com.yy.appbase.a.d.k, b.a, b.w | 1073741824, com.yy.appbase.a.d.j, com.yy.appbase.a.d.F0 | 1073741824, com.yy.appbase.a.d.P0 | 1073741824, com.yy.appbase.a.d.O0 | 1073741824, com.yy.appbase.a.d.U0 | 1073741824, com.yy.appbase.a.d.l, com.yy.framework.core.d.OPEN_VOICE_ROOM_BY_DEEPLINK, com.yy.framework.core.d.SHOW_VOICE_ROOM_NO_MATCH_FROM_LINK, b.z, b.F, b.f924J, b.G, com.yy.hiyo.channel.cbase.d.D, com.yy.hiyo.channel.cbase.d.E, com.yy.hiyo.channel.cbase.d.F, com.yy.hiyo.channel.cbase.d.G, com.yy.hiyo.channel.cbase.d.H, com.yy.hiyo.channel.cbase.d.I, com.yy.hiyo.channel.cbase.d.f930J, com.yy.hiyo.channel.cbase.d.K, com.yy.hiyo.channel.cbase.d.R}, new int[]{com.yy.appbase.notify.a.G, com.yy.framework.core.e.j}, com.yy.hiyo.channel.module.main.m.class, new s1());
    }

    private void registerChannelEditAvatarController() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.appbase.a.d.f0}, null, ChannelEditAvatarController.class, new k1());
    }

    private void registerChannelEndPageController() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.appbase.a.r}, null, ChannelEndPageController.class, new v1());
    }

    private void registerChannelEnvController() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{b.A}, null, com.yy.hiyo.channel.component.debug.a.class, new i2());
    }

    private void registerChannelExtTextGroupController() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(null, new int[]{com.yy.framework.core.e.h}, com.yy.hiyo.channel.component.textgroup.extmodle.c.class, new f1());
    }

    private void registerChannelFamilySettingController() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.appbase.a.d.r}, new int[]{com.yy.appbase.notify.a.I}, com.yy.hiyo.channel.component.setting.controller.j.class, new e0());
    }

    private void registerChannelGameMatchController() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.hiyo.channel.module.main.enter.gameenter.roomgamematch.a.a, com.yy.hiyo.channel.module.main.enter.gameenter.roomgamematch.a.b, com.yy.hiyo.channel.module.main.enter.gameenter.roomgamematch.a.c, com.yy.hiyo.channel.module.main.enter.gameenter.roomgamematch.a.d}, null, com.yy.hiyo.channel.module.main.enter.gameenter.roomgamematch.b.class, new z());
    }

    private void registerChannelIntroController() {
        int[] r0 = {com.yy.appbase.a.d.c1};
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(r0, new int[0], com.yy.hiyo.channel.component.setting.controller.k.class, new m2());
    }

    private void registerChannelInviteController() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.appbase.a.d.L}, new int[]{com.yy.appbase.notify.a.I}, ChannelInviteListController.class, new o2());
    }

    private void registerChannelManageController() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.appbase.a.d.H}, new int[]{com.yy.appbase.notify.a.I}, com.yy.hiyo.channel.component.setting.controller.m.class, new r2());
    }

    private void registerChannelMembersController() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.appbase.a.d.C}, new int[]{com.yy.appbase.notify.a.I}, ChannelMemberListController.class, new b0());
    }

    private void registerChannelMiniController() {
        int[] r1 = {com.yy.appbase.notify.a.H, com.yy.appbase.notify.a.I, com.yy.hiyo.channel.cbase.module.radio.c.b, com.yy.hiyo.channel.cbase.module.radio.c.c, com.yy.hiyo.channel.cbase.module.radio.c.f, com.yy.hiyo.channel.cbase.module.radio.c.g, com.yy.hiyo.channel.cbase.module.radio.c.d};
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.framework.core.d.ADD_EXIT_CHANNEL_INTERCEPTOR, com.yy.framework.core.d.REAL_EXIT_CHANNEL, com.yy.framework.core.d.SHOW_MINI_EXIT_CHANNEL_DIALOG, com.yy.hiyo.channel.cbase.d.u, com.yy.hiyo.channel.cbase.d.v | 1073741824, com.yy.hiyo.channel.cbase.d.w | 1073741824, b.t, com.yy.hiyo.channel.cbase.d.Q}, r1, com.yy.hiyo.channel.module.mini.g.class, new t());
    }

    private void registerChannelMiniSettingController() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.appbase.a.d.E, com.yy.appbase.a.d.h0}, new int[]{com.yy.appbase.notify.a.I}, ChannelMiniSettingController.class, new g1());
    }

    private void registerChannelMusicPlaylistController() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.hiyo.channel.cbase.d.b, com.yy.hiyo.channel.cbase.d.c | 1073741824, com.yy.hiyo.channel.cbase.d.d, com.yy.hiyo.channel.cbase.d.e, com.yy.hiyo.channel.cbase.d.f}, null, com.yy.hiyo.channel.component.music.playlist.c.class, new e1());
    }

    private void registerChannelNoticeControllerNew() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.framework.core.d.OPEN_CHANNEL_NOTICE_PAGE_NEW}, new int[]{com.yy.appbase.notify.a.f879J, com.yy.framework.core.e.j, com.yy.framework.core.e.s}, ChannelNoticeControllerNew.class, new t1());
    }

    private void registerChannelPermissionController() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{b.j}, null, com.yy.hiyo.channel.component.setting.controller.s.class, new r1());
    }

    private void registerChannelPermissionListController() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.appbase.a.d.z}, new int[]{com.yy.appbase.notify.a.I}, com.yy.hiyo.channel.component.setting.controller.o0.class, new z0());
    }

    private void registerChannelPermissionSettingController() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.appbase.a.d.S, com.yy.appbase.a.d.T}, null, ChannelPermissionSettingController.class, new s());
    }

    private void registerChannelProfileEditController() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.appbase.a.d.a0}, null, ChannelProfileEditController.class, new f0());
    }

    private void registerChannelReminderListController() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.hiyo.relation.base.follow.a.c}, null, com.yy.hiyo.channel.module.follow.list.reminderlist.a.class, new q1());
    }

    private void registerChannelSearchController() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{b.i}, null, ChannelSearchController.class, new l1());
    }

    private void registerChannelSearchMusicController() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.hiyo.channel.component.music.searchmusic.a.a, com.yy.hiyo.channel.component.music.searchmusic.a.b | 1073741824}, null, com.yy.hiyo.channel.component.music.searchmusic.c.class, new y());
    }

    private void registerChannelSelectController() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{b.h}, null, com.yy.hiyo.channel.module.selectgroup.a.class, new b1());
    }

    private void registerChannelSelectorController() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.appbase.a.d.B, com.yy.appbase.a.d.A, com.yy.appbase.a.d.I, com.yy.appbase.a.d.K, com.yy.appbase.a.d.P, com.yy.appbase.a.d.Q, com.yy.appbase.a.d.R}, new int[]{com.yy.appbase.notify.a.I}, ChannelSelectorController.class, new c2());
    }

    private void registerChannelSettingController() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.appbase.a.d.m, com.yy.appbase.a.d.n, com.yy.appbase.a.d.Y, com.yy.appbase.a.d.Z}, new int[]{com.yy.appbase.notify.a.I}, ChannelSettingController.class, new v0());
    }

    private void registerChannelShareLinkController() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.appbase.a.d.p0}, null, com.yy.hiyo.channel.component.youtubeshare.palyer.a.class, new c1());
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.appbase.a.d.r0}, null, com.yy.hiyo.channel.component.youtubeshare.search.d.class, new d1());
    }

    private void registerChannelThemeController() {
        int[] r0 = {com.yy.appbase.a.d.e1, com.yy.appbase.a.d.f1, com.yy.appbase.a.d.g1, com.yy.appbase.a.d.h1};
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(r0, new int[0], ChannelThemeController.class, new j2());
    }

    private void registerChannelViewTextController() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.appbase.a.d.q, com.yy.appbase.a.d.w, com.yy.appbase.a.d.F, com.yy.appbase.a.d.M, com.yy.appbase.a.d.u0}, new int[]{com.yy.appbase.notify.a.I}, ChannelViewTextController.class, new g());
    }

    private void registerChannelWhiteListController() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{b.n}, null, ChannelWhiteListController.class, new q2());
    }

    private void registerCreatedChannelController() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.appbase.a.d.E0}, new int[]{com.yy.framework.core.e.k}, com.yy.hiyo.channel.module.mycreated.a.class, new h());
    }

    private void registerFamilyChannelSearchController() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.appbase.a.d.w0}, null, ChannelSearchWindowController.class, new x0());
    }

    private void registerFamilyLivingListController() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.hiyo.channel.cbase.d.t}, null, com.yy.hiyo.channel.component.familygroup.m.class, new o0());
    }

    private void registerFamilyMembersController() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.appbase.a.d.j1, com.yy.appbase.a.d.k1, com.yy.appbase.a.d.l1, com.yy.appbase.a.d.m1, com.yy.appbase.a.d.n1, com.yy.appbase.a.d.o1}, new int[]{com.yy.appbase.notify.a.I}, FamilyMemberListController.class, new l2());
    }

    private void registerFamilyPanelController() {
        int[] r0 = {com.yy.appbase.a.d.p1};
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(r0, new int[0], com.yy.hiyo.channel.component.familygroup.panel.j.class, new t2());
    }

    private void registerGroupBgPreviewController() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{b.r}, null, com.yy.hiyo.channel.component.setting.controller.h0.class, new m1());
    }

    private void registerGroupChatBgController() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{b.p, b.q}, null, com.yy.hiyo.channel.component.setting.controller.k0.class, new b2());
    }

    private void registerHistoryRecordController() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.appbase.a.f.a}, new int[]{com.yy.appbase.notify.a.H, com.yy.framework.core.e.s}, com.yy.hiyo.channel.module.roomrecordpage.historyrecord.b.class, new y0());
    }

    private void registerJoinedChannelsController() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.framework.core.d.OPEN_JOINED_CHANNEL}, null, com.yy.hiyo.channel.module.myjoined.a.class, new s2());
    }

    private void registerLobbyGameController() {
        int[] r2 = {com.yy.appbase.a.d.Z0};
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(r2, new int[0], com.yy.hiyo.channel.plugins.voiceroom.common.newgamelobby.b.class, new k2());
    }

    private void registerManageMasterController() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.appbase.a.d.x}, new int[]{com.yy.appbase.notify.a.I}, com.yy.hiyo.channel.component.setting.controller.l0.class, new c0());
    }

    private void registerMyChannelListController() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.framework.core.d.OPEN_MY_CHANNEL_LIST}, null, com.yy.hiyo.channel.component.setting.controller.m0.class, new o1());
    }

    private void registerPartyBackgroundController() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.appbase.a.d.i0}, new int[]{com.yy.appbase.notify.a.I}, com.yy.hiyo.channel.component.setting.controller.n0.class, new i1());
    }

    private void registerPvpShareController() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.appbase.a.d.q0}, null, com.yy.hiyo.channel.component.invite.pvp.o.class, new d0());
    }

    private void registerRandomRecommendController() {
    }

    private void registerRobotListController() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.hiyo.channel.cbase.d.r}, null, com.yy.hiyo.channel.component.robot.e.class, new n2());
    }

    private void registerRoomProfileController() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.appbase.a.d.W, com.yy.appbase.a.d.X}, new int[]{com.yy.appbase.notify.a.H, com.yy.appbase.notify.a.I}, RoomProfileController.class, new a1());
    }

    private void registerRoomRecordPageController() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{b.C}, null, com.yy.hiyo.channel.module.roomrecordpage.h.class, new g2());
    }

    private void registerSecretCallController() {
        int[] r2 = {com.yy.appbase.a.p.a, com.yy.appbase.a.p.b, com.yy.appbase.a.p.c, com.yy.appbase.a.p.f, com.yy.appbase.a.p.d, com.yy.appbase.a.p.e, com.yy.appbase.a.d.Q0, com.yy.appbase.a.d.T0, com.yy.appbase.a.d.R0, com.yy.appbase.a.d.S0};
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(r2, new int[0], com.yy.hiyo.channel.module.secretcall.b.class, new u1());
    }

    private void registerSecretCallService() {
        ServiceManagerProxy.d().a(com.yy.hiyo.channel.secretcall.a.class, new u());
    }

    public static /* synthetic */ com.yy.hiyo.channel.base.service.familypartyactivity.d s(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return lambda$afterStartupThreeSecond$14(r0, r1);
    }

    public static /* synthetic */ com.yy.hiyo.channel.base.v t(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return lambda$afterStartupOneSecond$12(r0, r1);
    }

    public static /* synthetic */ r u(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return lambda$afterStartup$9(r0, r1);
    }

    public static /* synthetic */ com.yy.hiyo.channel.base.l v(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return lambda$afterEnvInit$2(r0, r1);
    }

    public static /* synthetic */ com.yy.hiyo.channel.component.invite.friendV2.channel.d w(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return lambda$afterStartupFiveSecond$31(r0, r1);
    }

    public static /* synthetic */ com.yy.hiyo.channel.base.service.n1 x(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return lambda$afterStartup$7(r0, r1);
    }

    public static /* synthetic */ com.yy.hiyo.channel.common.b y(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return lambda$afterStartup$3(r0, r1);
    }

    public static /* synthetic */ com.yy.hiyo.channel.base.t z(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return lambda$afterEnvInit$0(r0, r1);
    }

    @Override // com.yy.appbase.core.a
    public void afterEnvInit() {
        super.afterEnvInit();
        ServiceManagerProxy.d().a(com.yy.hiyo.channel.base.t.class, new d2());
        ServiceManagerProxy.d().a(com.yy.hiyo.channel.base.service.c0.class, new e2());
        ServiceManagerProxy.d().a(com.yy.hiyo.channel.base.l.class, new f2());
        registerRandomRecommendController();
        registerChannelController();
    }

    @Override // com.yy.appbase.core.d
    public void afterStartup() {
        ServiceManagerProxy.d().a(com.yy.hiyo.channel.common.b.class, new i());
        registerCreatedChannelController();
        registerChannelExtTextGroupController();
        ServiceManagerProxy.d().a(com.yy.hiyo.channel.base.service.q1.class, new j());
        ServiceManagerProxy.d().a(com.yy.hiyo.channel.base.service.x.class, new k());
        ServiceManagerProxy.d().a(com.yy.hiyo.channel.module.recommend.base.j.class, new l());
        ServiceManagerProxy.d().a(com.yy.hiyo.channel.base.service.n1.class, new m());
        ServiceManagerProxy.d().a(y2.class, new n());
        ServiceManagerProxy.d().a(r.class, new o());
        ServiceManagerProxy.d().a(com.yy.hiyo.channel.guide.manager.b.class, new p());
        registerChannelActivityListController();
        registerChannelActivityDetailController();
        registerSecretCallService();
        registerSecretCallController();
        registerLobbyGameController();
    }

    @Override // com.yy.appbase.core.b
    public void afterStartupFiveSecond() {
        ServiceManagerProxy.d().a(com.yy.hiyo.channel.base.service.e.class, new w1());
        ServiceManagerProxy.d().a(com.yy.hiyo.channel.component.invite.friendV2.recent.a.class, new x1());
        ServiceManagerProxy.d().a(com.yy.hiyo.channel.component.invite.friendV2.b.class, new y1());
        ServiceManagerProxy.d().a(com.yy.hiyo.channel.component.invite.friendV2.channel.d.class, new z1());
        ServiceManagerProxy.d().a(com.yy.hiyo.channel.component.invite.friendV2.recommend.a.class, new a2());
        registerRoomRecordPageController();
        registerHistoryRecordController();
        registerChannelSettingController();
        registerChannelEndPageController();
        registerJoinedChannelsController();
        registerChannelMembersController();
        registerRoomProfileController();
        registerRobotListController();
        registerChannelFamilySettingController();
        registerChannelCategorySettingController();
        registerChannelEnvController();
        registerChannelIntroController();
        registerFamilyMembersController();
    }

    @Override // com.yy.appbase.core.e
    public void afterStartupOneSecond() {
        ((com.yy.hiyo.channel.base.service.q1) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.service.q1.class)).X3();
        ServiceManagerProxy.d().a(com.yy.hiyo.channel.base.service.f0.class, new v());
        ServiceManagerProxy.d().a(com.yy.hiyo.channel.base.v.class, new w());
        ServiceManagerProxy.d().a(com.yy.appbase.service.k.class, new x());
        ((y2) ServiceManagerProxy.d().U(y2.class)).G7();
    }

    @Override // com.yy.appbase.core.b
    public void afterStartupTenSecond() {
        registerChannelMusicPlaylistController();
        registerChannelAddMusicController();
        registerChannelSearchMusicController();
        registerChannelGameMatchController();
        registerChannelBackgroundController();
        registerAddChannelMasterListController();
        registerChannelReminderListController();
        registerChannelManageController();
        registerManageMasterController();
        registerChannelInviteController();
        registerChannelMiniSettingController();
        registerAnchorLevelUpgradeController();
        registerChannelProfileEditController();
        registerChannelEditAvatarController();
        registerPartyBackgroundController();
        registerChannelSelectController();
        registerChannelSearchController();
        registerChannelPermissionController();
        registerChannelBlackListController();
        registerChannelWhiteListController();
        registerChannelAddBlackController();
        registerChannelAddWhiteController();
        registerGroupChatBgController();
        registerGroupBgPreviewController();
        registerChannelShareLinkController();
        registerFamilyChannelSearchController();
        registerChannelThemeController();
        registerPvpShareController();
        registerFamilyPanelController();
    }

    @Override // com.yy.appbase.core.b
    public void afterStartupThreeSecond() {
        ServiceManagerProxy.d().a(com.yy.hiyo.channel.base.service.familypartyactivity.d.class, new g0());
        ServiceManagerProxy.d().a(com.yy.hiyo.channel.base.service.channelpartyactivity.b.class, new l0());
        ServiceManagerProxy.d().a(com.yy.hiyo.channel.base.q.class, new m0());
        ServiceManagerProxy.d().a(com.yy.appbase.service.n.class, new n0());
        ServiceManagerProxy.d().a(com.yy.hiyo.channel.common.b.class, new p0());
        ServiceManagerProxy.d().a(com.yy.hiyo.channel.base.service.l.class, new q0());
        ServiceManagerProxy.d().a(com.yy.hiyo.channel.base.service.n0.class, new r0());
        ServiceManagerProxy.d().a(com.yy.hiyo.channel.base.service.t.class, new s0());
        ServiceManagerProxy.d().a(com.yy.hiyo.channel.component.hat.c.class, new t0());
        ServiceManagerProxy.d().a(com.yy.hiyo.channel.follow.room.a.class, new u0());
        ServiceManagerProxy.d().a(com.yy.hiyo.channel.base.service.m.class, new h0());
        ServiceManagerProxy.d().a(com.yy.hiyo.channel.theme.a.class, new i0());
        ServiceManagerProxy.d().a(com.yy.hiyo.channel.family.b.class, new j0());
        ServiceManagerProxy.d().a(com.yy.hiyo.channel.base.service.a1.class, new k0());
        registerChannelNoticeControllerNew();
        registerChannelMiniController();
        registerChannelViewTextController();
        registerChannelSelectorController();
        registerChannelPermissionListController();
        registerMyChannelListController();
        registerChannelPermissionSettingController();
        registerFamilyLivingListController();
    }

    @Override // com.yy.appbase.core.a, com.yy.appbase.core.d, com.yy.appbase.core.e, com.yy.appbase.core.b, com.yy.appbase.core.c
    public void handleTimeEvent(int r1) {
        super.handleTimeEvent(r1);
    }
}
