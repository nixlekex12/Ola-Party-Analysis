package com.yy.hiyo.bbs;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.utils.DontProguardClass;
import com.yy.hiyo.bbs.bussiness.liked.MyLikedPostController;
import com.yy.hiyo.bbs.bussiness.post.postdetail.PostDetailController;
import com.yy.hiyo.bbs.bussiness.post.postdetail.PostDetailNoticeController;
import com.yy.hiyo.bbs.bussiness.publish.PublishBBSController;
import com.yy.hiyo.bbs.bussiness.tag.tagdetail.TagDetailController;
import com.yy.hiyo.bbs.bussiness.tag.topicsquare.rank.TagRankController;
import com.yy.hiyo.bbs.bussiness.tag.topicsquare.squares.TagSquareController;
import com.yy.hiyo.bbs.bussiness.videolist.VideoListController;
import com.yy.hiyo.bbs.service.BbsService;
import com.yy.hiyo.bbs.service.BbsShareService;
import com.yy.hiyo.bbs.service.BbsVisitService;
import com.yy.hiyo.bbs.service.PostService;
import com.yy.hiyo.bbs.service.TopicService;
import com.yy.hiyo.bbs.service.discoverpeople.DiscoverNearbyShareService;
import com.yy.hiyo.bbs.service.discoverpeople.DiscoverPeopleService;

/* JADX INFO: loaded from: classes6.dex */
@DontProguardClass
public class BBSModuleLoader extends com.yy.appbase.core.a {

    class a implements Runnable {
        final /* synthetic */ BBSModuleLoader a;

        a(BBSModuleLoader r1) {
            this.a = r1;
        }

        public static /* synthetic */ void a() {
            b();
        }

        private static /* synthetic */ void b() {
            ((com.yy.hiyo.bbs.base.service.i) ServiceManagerProxy.getService(com.yy.hiyo.bbs.base.service.i.class)).Ry(com.yy.base.g.b);
        }

        @Override // java.lang.Runnable
        public void run() {
            ((com.yy.hiyo.bbs.base.service.d) ServiceManagerProxy.getService(com.yy.hiyo.bbs.base.service.d.class)).xb(new z0());
        }
    }

    public BBSModuleLoader() {
    }

    public static /* synthetic */ com.yy.hiyo.bbs.base.service.e g(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return lambda$afterStartup$2(r0, r1);
    }

    private com.yy.appbase.service.c0 getServiceManager() {
        return ServiceManagerProxy.d();
    }

    public static /* synthetic */ com.yy.hiyo.bbs.base.service.d h(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return lambda$afterStartupThreeSecond$7(r0, r1);
    }

    public static /* synthetic */ com.yy.hiyo.bbs.base.service.b i(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return lambda$afterEnvInit$0(r0, r1);
    }

    public static /* synthetic */ com.yy.hiyo.bbs.base.service.i j(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return lambda$afterStartupThreeSecond$4(r0, r1);
    }

    public static /* synthetic */ com.yy.hiyo.bbs.base.service.f k(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return lambda$afterStartup$1(r0, r1);
    }

    public static /* synthetic */ com.yy.hiyo.bbs.base.service.j l(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return lambda$afterStartupThreeSecond$5(r0, r1);
    }

    private static /* synthetic */ com.yy.hiyo.bbs.base.service.b lambda$afterEnvInit$0(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return new BbsService();
    }

    private static /* synthetic */ com.yy.hiyo.bbs.base.service.f lambda$afterStartup$1(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return new DiscoverPeopleService();
    }

    private static /* synthetic */ com.yy.hiyo.bbs.base.service.e lambda$afterStartup$2(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return new DiscoverNearbyShareService();
    }

    private static /* synthetic */ com.yy.hiyo.bbs.base.service.g lambda$afterStartup$3(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return new PostService(r0);
    }

    private static /* synthetic */ com.yy.hiyo.bbs.base.service.c lambda$afterStartupFiveSecond$8(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return new BbsShareService(r0);
    }

    private static /* synthetic */ com.yy.hiyo.bbs.base.service.i lambda$afterStartupThreeSecond$4(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return new com.yy.hiyo.bbs.bussiness.tag.square.y0();
    }

    private static /* synthetic */ com.yy.hiyo.bbs.base.service.j lambda$afterStartupThreeSecond$5(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return new TopicService();
    }

    private static /* synthetic */ com.yy.hiyo.bbs.base.service.h lambda$afterStartupThreeSecond$6(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return new com.yy.hiyo.bbs.service.g0();
    }

    private static /* synthetic */ com.yy.hiyo.bbs.base.service.d lambda$afterStartupThreeSecond$7(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return new BbsVisitService();
    }

    public static /* synthetic */ com.yy.hiyo.bbs.base.service.c m(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return lambda$afterStartupFiveSecond$8(r0, r1);
    }

    public static /* synthetic */ com.yy.hiyo.bbs.base.service.h n(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return lambda$afterStartupThreeSecond$6(r0, r1);
    }

    public static /* synthetic */ com.yy.hiyo.bbs.base.service.g o(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return lambda$afterStartup$3(r0, r1);
    }

    private void registerBBSHomeController() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.framework.core.d.OPEN_BBS_HOME_WINDOW}, null, com.yy.hiyo.bbs.home.a.class, new w0());
    }

    private void registerBbsAtAllNoticeListController() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.framework.core.d.OPEN_WINDOW_BBS_AT_ALL_NOTICE_LIST, com.yy.framework.core.d.CLOSE_WINDOW_BBS_AT_ALL_NOTICE_LIST}, null, com.yy.hiyo.bbs.bussiness.notice.b.class, new t());
    }

    private void registerBbsDiscoverPeopleController() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.appbase.a.s.f, com.yy.hiyo.im.m.y, com.yy.hiyo.bbs.a.a}, null, com.yy.hiyo.bbs.bussiness.discovery.f.class, new l());
    }

    private void registerBbsLikeListController() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.appbase.a.C0726a.d}, null, com.yy.hiyo.bbs.bussiness.notice.c.class, new z());
    }

    private void registerBbsNoticeListController() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.framework.core.d.OPEN_WINDOW_BBS_NOTICE_LIST, com.yy.framework.core.d.CLOSE_WINDOW_BBS_NOTICE_LIST}, null, com.yy.hiyo.bbs.bussiness.notice.f.class, new v());
    }

    private void registerChannelPostListController() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.appbase.a.C0726a.c, com.yy.appbase.a.C0726a.o, com.yy.appbase.a.C0726a.q}, null, com.yy.hiyo.bbs.bussiness.post.channelpost.a.class, new g0());
    }

    private void registerFollowingActiveHeaderController() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.framework.core.d.OPEN_FOLLOWING_ACTIVE_HEADER_PAGE, com.yy.framework.core.d.CLOSE_FOLLOWING_ACTIVE_HEADER_PAGE}, null, com.yy.hiyo.bbs.home.second.a.class, new i0());
    }

    private void registerFollowingChannelActController() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.framework.core.d.OPEN_FOLLOWING_PENDING_ACTIVITY_PAGE, com.yy.framework.core.d.CLOSE_FOLLOWING_PENDING_ACTIVITY_PAGE}, null, com.yy.hiyo.bbs.bussiness.tag.square.a.class, new m0());
    }

    private void registerFollowingCreateChannelController() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.framework.core.d.OPEN_FOLLOWING_RECENT_CREATE_PAGE, com.yy.framework.core.d.CLOSE_FOLLOWING_RECENT_CREATE_PAGE}, null, com.yy.hiyo.bbs.bussiness.tag.square.m.class, new i());
    }

    private void registerFollowingFollowController() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.framework.core.d.OPEN_FOLLOWING_RECENT_FOLLOW_PAGE, com.yy.framework.core.d.CLOSE_FOLLOWING_RECENT_FOLLOW_PAGE}, null, com.yy.hiyo.bbs.bussiness.tag.square.t.class, new w());
    }

    private void registerFollowingJoinChannelController() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.framework.core.d.OPEN_FOLLOWING_RECENT_JOINED_PAGE, com.yy.framework.core.d.CLOSE_FOLLOWING_RECENT_JOINED_PAGE}, null, com.yy.hiyo.bbs.bussiness.tag.square.d0.class, new q0());
    }

    private void registerFollowingPageController() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.hiyo.bbs.base.c.d}, null, com.yy.hiyo.bbs.home.second.l.class, new c0());
    }

    private void registerFollowingPartyHeaderController() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.framework.core.d.OPEN_FOLLOWING_PARTY_HEADER_PAGE, com.yy.framework.core.d.CLOSE_FOLLOWING_PARTY_HEADER_PAGE}, null, com.yy.hiyo.bbs.home.second.q.class, new d());
    }

    private void registerKtvMusicListController() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.appbase.a.C0726a.g}, null, com.yy.hiyo.bbs.bussiness.musiclist.c.class, new f());
    }

    private void registerLocationDetailController() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.appbase.a.C0726a.j}, null, com.yy.hiyo.bbs.bussiness.location.i.class, new y());
    }

    private void registerLocationMoreController() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.appbase.a.C0726a.k}, null, com.yy.hiyo.bbs.bussiness.location.more.h.class, new x());
    }

    private void registerMeSquareController() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.framework.core.d.OPEN_ME_SQUARE_PAGE, com.yy.framework.core.d.CLOSE_ME_SQUARE_PAGE}, null, com.yy.hiyo.bbs.me.m.class, new l0());
    }

    private void registerMusicMasterController() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.appbase.a.C0726a.h}, null, com.yy.hiyo.bbs.bussiness.musicmaster.f.class, new n0());
    }

    private void registerMyFamilyController() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.appbase.a.d.s, com.yy.appbase.a.d.t, com.yy.appbase.a.d.u}, null, com.yy.hiyo.bbs.bussiness.family.d.class, new u());
    }

    private void registerMyFamilyOnlineController() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.appbase.a.d.v}, null, com.yy.hiyo.bbs.bussiness.family.e.class, new c());
    }

    private void registerMyLikedPostController() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.appbase.a.C0726a.e}, null, MyLikedPostController.class, new j0());
    }

    private void registerNearbyShareController() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.framework.core.d.MSG_SHARE_NEARBY_PAGE}, null, com.yy.hiyo.bbs.bussiness.discovery.h0.class, new h0());
    }

    private void registerPostDetailController() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.appbase.a.C0726a.a}, null, PostDetailController.class, new e());
    }

    private void registerPostDetailNoticeController() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.appbase.a.C0726a.b}, null, PostDetailNoticeController.class, new k0());
    }

    private void registerPublishAtController() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.appbase.a.C0726a.l, com.yy.appbase.a.C0726a.m}, null, com.yy.hiyo.bbs.bussiness.publish.mention.c.class, new x0());
    }

    private void registerPublishBubbleController() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.appbase.a.C0726a.f, com.yy.appbase.a.C0726a.p}, new int[]{com.yy.appbase.notify.a.o0, com.yy.appbase.notify.a.p0, com.yy.appbase.notify.a.q0}, com.yy.hiyo.bbs.bussiness.publishbubble.c.class, new h());
    }

    private void registerPublishTopicController() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.appbase.a.v, com.yy.framework.core.d.GET_CHANNEL_SELECED, com.yy.appbase.a.K}, new int[]{com.yy.framework.core.e.j}, PublishBBSController.class, new j());
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.appbase.a.Q, com.yy.appbase.a.R}, null, com.yy.hiyo.bbs.bussiness.publish.cover.q.class, new k());
    }

    private void registerSquareController() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.appbase.a.s.c, com.yy.appbase.a.s.d, com.yy.appbase.a.s.p}, null, com.yy.hiyo.bbs.bussiness.tag.square.t0.class, new n());
    }

    private void registerSuggestUserPageController() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.hiyo.bbs.base.c.b}, null, com.yy.hiyo.bbs.bussiness.suggest.h.class, new r0());
    }

    private void registerTagChannelsController() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.appbase.a.s.b}, null, com.yy.hiyo.bbs.bussiness.tag.channels.a.class, new v0());
    }

    private void registerTagCreateController() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.appbase.a.s.g, com.yy.appbase.a.s.h}, null, com.yy.hiyo.bbs.bussiness.tag.tagcreate.b.class, new s());
    }

    private void registerTagDetailController() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.appbase.a.s.a}, null, TagDetailController.class, new a0());
    }

    private void registerTagEditController() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.appbase.a.s.i, com.yy.appbase.a.s.j}, null, com.yy.hiyo.bbs.bussiness.tag.tagedit.a.class, new b0());
    }

    private void registerTagRankController() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.appbase.a.C0726a.i}, null, TagRankController.class, new s0());
    }

    private void registerTagSearchController() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.appbase.a.s.k}, null, com.yy.hiyo.bbs.bussiness.tag.search.e.class, new u0());
    }

    private void registerTopContributionController() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.hiyo.bbs.base.c.c}, null, com.yy.hiyo.bbs.bussiness.tag.topcontribution.b.class, new g());
    }

    private void registerTopicSquareController() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.appbase.a.s.l, com.yy.appbase.a.s.n}, null, TagSquareController.class, new y0());
    }

    private void registerVideoListController() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.appbase.a.C0726a.n}, null, VideoListController.class, new p0());
    }

    @Override // com.yy.appbase.core.a
    public void afterEnvInit() {
        super.afterEnvInit();
        getServiceManager().a(com.yy.hiyo.bbs.base.service.b.class, new t0());
    }

    @Override // com.yy.appbase.core.d
    public void afterStartup() {
        com.yy.appbase.service.c0 r0 = ServiceManagerProxy.d();
        r0.a(com.yy.hiyo.bbs.base.service.f.class, new d0());
        r0.a(com.yy.hiyo.bbs.base.service.e.class, new e0());
        r0.a(com.yy.hiyo.bbs.base.service.g.class, new f0());
    }

    @Override // com.yy.appbase.core.b
    public void afterStartupFiveSecond() {
        registerBbsNoticeListController();
        registerBbsAtAllNoticeListController();
        registerChannelPostListController();
        registerBbsLikeListController();
        registerPublishBubbleController();
        registerMyLikedPostController();
        registerMusicMasterController();
        registerFollowingChannelActController();
        registerFollowingCreateChannelController();
        registerFollowingFollowController();
        registerFollowingJoinChannelController();
        registerFollowingPageController();
        registerFollowingPartyHeaderController();
        registerFollowingActiveHeaderController();
        getServiceManager().a(com.yy.hiyo.bbs.base.service.c.class, new o0());
    }

    @Override // com.yy.appbase.core.b
    public void afterStartupTenSecond() {
        registerPostDetailController();
        registerPostDetailNoticeController();
        registerTagDetailController();
        registerTagChannelsController();
        registerTopicSquareController();
        registerLocationDetailController();
        registerLocationMoreController();
        registerTagCreateController();
        registerTagEditController();
        registerTagSearchController();
        registerTagRankController();
        registerMyFamilyController();
        registerMyFamilyOnlineController();
    }

    @Override // com.yy.appbase.core.b
    public void afterStartupThreeSecond() {
        ServiceManagerProxy.d().a(com.yy.hiyo.bbs.base.service.i.class, new m());
        ServiceManagerProxy.d().a(com.yy.hiyo.bbs.base.service.j.class, new o());
        ServiceManagerProxy.d().a(com.yy.hiyo.bbs.base.service.h.class, new p());
        ServiceManagerProxy.d().a(com.yy.hiyo.bbs.base.service.d.class, new q());
        registerPublishTopicController();
        registerSquareController();
        registerBbsDiscoverPeopleController();
        registerKtvMusicListController();
        registerPublishAtController();
        if (com.yy.base.utils.network.g.N(com.yy.base.g.b) == true) goto L5;
    L7:
        registerVideoListController();
        registerSuggestUserPageController();
        registerTopContributionController();
        registerNearbyShareController();
        registerBBSHomeController();
        registerMeSquareController();
        return;
    L5:
        if (com.yy.appbase.account.b.n() <= 0) goto L7;
        com.yy.base.taskexecutor.u.W(new a(this));
        goto L7
    }
}
