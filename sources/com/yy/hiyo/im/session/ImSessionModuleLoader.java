package com.yy.hiyo.im.session;

import com.yy.appbase.kvomodule.module.ImModule;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.utils.DontProguardClass;
import com.yy.hiyo.im.r;
import com.yy.hiyo.im.session.controller.NoticeStartShowController;
import com.yy.hiyo.im.session.controller.WhoHasSeenMeController;
import com.yy.hiyo.im.session.follow.FollowMeListController;
import com.yy.hiyo.im.session.friend.commonfollow.CommonFollowController;
import com.yy.hiyo.im.session.oas.OfficialAccountController;
import com.yy.hiyo.im.session.service.CheckExpireService;
import com.yy.hiyo.im.session.ui.gamehistory.GameHistorySessionService;
import com.yy.hiyo.im.session.ui.window.chattab.ChatPageService;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@DontProguardClass
@SourceDebugExtension
public final class ImSessionModuleLoader extends com.yy.appbase.core.a implements com.yy.framework.core.t {

    @SourceDebugExtension
    public static final class a<T> implements com.yy.base.callback.a {
        final /* synthetic */ Function1 a;

        /* JADX INFO: renamed from: com.yy.hiyo.im.session.ImSessionModuleLoader$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class C1947a<T> implements com.yy.base.callback.a {
            final /* synthetic */ Function1 a;

            public C1947a(Function1 r1) {
                this.a = r1;
            }

            /* JADX WARN: Incorrect types in method signature: (TT;)V */
            public final void a(com.hgrouter.service.b r3) {
                Function1 r0 = this.a;
                Intrinsics.checkNotNullExpressionValue(r3, "it");
                r0.invoke(r3);
            }

            @Override // com.yy.base.callback.a
            public /* bridge */ /* synthetic */ void onResponse(Object r1) {
                a((com.hgrouter.service.b) r1);
            }
        }

        public a(Function1 r1) {
            this.a = r1;
        }

        public final void a(com.yy.appbase.service.c0 r4) {
            r4.d(r.class, new C1947a(this.a));
        }

        @Override // com.yy.base.callback.a
        public /* bridge */ /* synthetic */ void onResponse(Object r1) {
            a((com.yy.appbase.service.c0) r1);
        }
    }

    @SourceDebugExtension
    public static final class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ServiceManagerProxy.getService(com.yy.hiyo.im.session.base.service.c.class);
        }
    }

    public ImSessionModuleLoader() {
    }

    public static /* synthetic */ CommonFollowController A(com.yy.framework.core.m r0) {
        return registerCommonFollowListController$lambda$12(r0);
    }

    public static /* synthetic */ ImModule g() {
        return registerImModule$lambda$2$lambda$1();
    }

    public static /* synthetic */ void h(ImSessionModuleLoader r0) {
        registerImModule$lambda$2(r0);
    }

    public static /* synthetic */ WhoHasSeenMeController i(com.yy.framework.core.m r0) {
        return registerWhoHasSeenMeController$lambda$14(r0);
    }

    public static /* synthetic */ com.yy.hiyo.im.session.base.c j(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return registerExpireService$lambda$21(r0, r1);
    }

    public static /* synthetic */ com.yy.hiyo.im.session.base.b k(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return registerChatSessionService$lambda$18(r0, r1);
    }

    public static /* synthetic */ com.yy.hiyo.im.session.controller.c l(com.yy.framework.core.m r0) {
        return registerChatSessionController$lambda$7(r0);
    }

    public static /* synthetic */ com.yy.hiyo.im.session.base.service.d m(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return registerSuggestService$lambda$3(r0, r1);
    }

    public static /* synthetic */ OfficialAccountController n(com.yy.framework.core.m r0) {
        return registerOfficialAccountController$lambda$13(r0);
    }

    public static /* synthetic */ com.yy.hiyo.im.session.base.service.b o(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return registerFbService$lambda$4(r0, r1);
    }

    public static /* synthetic */ FollowMeListController p(com.yy.framework.core.m r0) {
        return registerFollowListController$lambda$11(r0);
    }

    public static /* synthetic */ com.yy.hiyo.im.session.controller.f q(com.yy.framework.core.m r0) {
        return registerSearchFriendsPageControllers$lambda$9(r0);
    }

    public static /* synthetic */ com.yy.hiyo.im.session.base.service.c r(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return registerGameHistorySessionService$lambda$5(r0, r1);
    }

    private final void registerChatPageService() {
        ServiceManagerProxy.c().a(com.yy.hiyo.im.session.base.service.a.class, new u0());
    }

    private static final com.yy.hiyo.im.session.base.service.a registerChatPageService$lambda$17(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return new ChatPageService();
    }

    private final void registerChatService() {
        ServiceManagerProxy.c().a(com.yy.hiyo.im.session.base.a.class, new z0());
    }

    private static final com.yy.hiyo.im.session.base.a registerChatService$lambda$19(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return new d();
    }

    private final void registerChatSessionController() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.hiyo.im.m.f, com.yy.hiyo.im.m.q}, new int[]{com.yy.framework.core.e.h, com.yy.appbase.notify.a.H}, com.yy.hiyo.im.session.controller.c.class, new s0());
    }

    private static final com.yy.hiyo.im.session.controller.c registerChatSessionController$lambda$7(com.yy.framework.core.m r1) {
        return new com.yy.hiyo.im.session.controller.c(r1);
    }

    private final void registerChatSessionService() {
        ServiceManagerProxy.c().a(com.yy.hiyo.im.session.base.b.class, new q0());
    }

    private static final com.yy.hiyo.im.session.base.b registerChatSessionService$lambda$18(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return new ChatSessionService();
    }

    private final void registerCommonFollowListController() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.hiyo.im.m.i}, null, CommonFollowController.class, new p0());
    }

    private static final CommonFollowController registerCommonFollowListController$lambda$12(com.yy.framework.core.m r1) {
        return new CommonFollowController(r1);
    }

    private final void registerExpireService() {
        ServiceManagerProxy.c().a(com.yy.hiyo.im.session.base.c.class, new d1());
    }

    private static final com.yy.hiyo.im.session.base.c registerExpireService$lambda$21(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return new CheckExpireService();
    }

    private final void registerFbService() {
        ServiceManagerProxy.c().a(com.yy.hiyo.im.session.base.service.b.class, new r0());
    }

    private static final com.yy.hiyo.im.session.base.service.b registerFbService$lambda$4(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return new com.yy.hiyo.im.session.fb.a(r0);
    }

    private final void registerFindFriendManagerController() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.hiyo.im.m.l}, null, com.yy.hiyo.im.session.searchfriend.b.class, new w0());
    }

    private static final com.yy.hiyo.im.session.searchfriend.b registerFindFriendManagerController$lambda$8(com.yy.framework.core.m r2) {
        Intrinsics.checkNotNullExpressionValue(r2, "it");
        return new com.yy.hiyo.im.session.searchfriend.b(r2);
    }

    private final void registerFollowListController() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.hiyo.im.m.a}, null, FollowMeListController.class, new f1());
    }

    private static final FollowMeListController registerFollowListController$lambda$11(com.yy.framework.core.m r1) {
        return new FollowMeListController(r1);
    }

    private final void registerFriendListController() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.hiyo.im.m.h, com.yy.hiyo.im.session.constant.a.b, com.yy.hiyo.im.session.constant.a.c, com.yy.hiyo.im.session.constant.a.d}, new int[]{com.yy.hiyo.im.session.constant.b.n, com.yy.framework.core.e.j, com.yy.hiyo.im.session.constant.b.o}, com.yy.hiyo.im.session.friend.a.class, new y0());
    }

    private static final com.yy.hiyo.im.session.friend.a registerFriendListController$lambda$10(com.yy.framework.core.m r1) {
        return new com.yy.hiyo.im.session.friend.a(r1);
    }

    private final void registerGameHistorySessionService() {
        ServiceManagerProxy.c().a(com.yy.hiyo.im.session.base.service.c.class, new x0());
        com.yy.base.taskexecutor.u.X(new b(), 4000);
    }

    private static final com.yy.hiyo.im.session.base.service.c registerGameHistorySessionService$lambda$5(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return new GameHistorySessionService(r0);
    }

    private final void registerIMRecommendComponentService() {
        ServiceManagerProxy.c().a(com.yy.hiyo.im.session.viewmodel.i.class, new n0());
    }

    private static final com.yy.hiyo.im.session.viewmodel.i registerIMRecommendComponentService$lambda$20(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return new com.yy.hiyo.im.session.viewmodel.k();
    }

    private final void registerImModule() {
        if (com.yy.base.taskexecutor.u.O() == false) goto L5;
        com.yy.appbase.kvomodule.e.p(ImModule.class, new b1());
        com.yy.framework.core.z.i().p(com.yy.appbase.notify.a.w0, this);
        return;
    L5:
        com.yy.base.taskexecutor.u.W(new c1(this));
    }

    private static final ImModule registerImModule$lambda$0() {
        return new i0(new ImModuleData());
    }

    private static final void registerImModule$lambda$2(ImSessionModuleLoader r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.appbase.kvomodule.e.p(ImModule.class, new a1());
        com.yy.framework.core.z.i().p(com.yy.appbase.notify.a.w0, r2);
    }

    private static final ImModule registerImModule$lambda$2$lambda$1() {
        return new i0(new ImModuleData());
    }

    private final void registerNewMyVisitorsController() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.framework.core.d.OPEN_NEW_MY_VISITORS_LIST, com.yy.framework.core.d.CLOSE_NEW_MY_VISITORS_LIST}, null, com.yy.hiyo.im.session.whohasseenme.l.class, new v0());
    }

    private static final com.yy.hiyo.im.session.whohasseenme.l registerNewMyVisitorsController$lambda$16(com.yy.framework.core.m r1) {
        return new com.yy.hiyo.im.session.whohasseenme.l(r1);
    }

    private final void registerNoticeStartShowController() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.framework.core.d.OPEN_NOTICE_START_SHOW_LIST}, null, NoticeStartShowController.class, new h1());
    }

    private static final NoticeStartShowController registerNoticeStartShowController$lambda$15(com.yy.framework.core.m r2) {
        Intrinsics.checkNotNullExpressionValue(r2, "it");
        return new NoticeStartShowController(r2);
    }

    private final void registerOfficialAccountController() {
        int[] r1 = {com.yy.hiyo.im.q.q};
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.hiyo.im.m.n, com.yy.hiyo.im.m.o, com.yy.hiyo.im.m.p}, r1, OfficialAccountController.class, new o0());
    }

    private static final OfficialAccountController registerOfficialAccountController$lambda$13(com.yy.framework.core.m r2) {
        Intrinsics.checkNotNullExpressionValue(r2, "it");
        return new OfficialAccountController(r2);
    }

    private final void registerSearchFriendsPageControllers() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.hiyo.im.m.j, com.yy.hiyo.im.session.constant.a.e}, new int[]{com.yy.hiyo.im.session.constant.b.m, com.yy.hiyo.im.q.l}, com.yy.hiyo.im.session.controller.f.class, new t0());
    }

    private static final com.yy.hiyo.im.session.controller.f registerSearchFriendsPageControllers$lambda$9(com.yy.framework.core.m r1) {
        return new com.yy.hiyo.im.session.controller.f(r1);
    }

    private final void registerSuggestService() {
        ServiceManagerProxy.c().a(com.yy.hiyo.im.session.base.service.d.class, new g1());
    }

    private static final com.yy.hiyo.im.session.base.service.d registerSuggestService$lambda$3(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        Intrinsics.checkNotNullParameter(r0, "env");
        return new com.yy.hiyo.im.session.service.c(r0);
    }

    private final void registerWhoHasSeenMeController() {
        int[] r1 = {com.yy.framework.core.e.l};
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.framework.core.d.OPEN_WHO_HAS_SEEN_ME_LIST, com.yy.hiyo.im.session.constant.a.f}, r1, WhoHasSeenMeController.class, new e1());
    }

    private static final WhoHasSeenMeController registerWhoHasSeenMeController$lambda$14(com.yy.framework.core.m r2) {
        Intrinsics.checkNotNullExpressionValue(r2, "it");
        return new WhoHasSeenMeController(r2);
    }

    public static /* synthetic */ ImModule s() {
        return registerImModule$lambda$0();
    }

    public static /* synthetic */ com.yy.hiyo.im.session.base.a t(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return registerChatService$lambda$19(r0, r1);
    }

    public static /* synthetic */ NoticeStartShowController u(com.yy.framework.core.m r0) {
        return registerNoticeStartShowController$lambda$15(r0);
    }

    public static /* synthetic */ com.yy.hiyo.im.session.friend.a v(com.yy.framework.core.m r0) {
        return registerFriendListController$lambda$10(r0);
    }

    public static /* synthetic */ com.yy.hiyo.im.session.searchfriend.b w(com.yy.framework.core.m r0) {
        return registerFindFriendManagerController$lambda$8(r0);
    }

    public static /* synthetic */ com.yy.hiyo.im.session.base.service.a x(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return registerChatPageService$lambda$17(r0, r1);
    }

    public static /* synthetic */ com.yy.hiyo.im.session.whohasseenme.l y(com.yy.framework.core.m r0) {
        return registerNewMyVisitorsController$lambda$16(r0);
    }

    public static /* synthetic */ com.yy.hiyo.im.session.viewmodel.i z(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return registerIMRecommendComponentService$lambda$20(r0, r1);
    }

    @Override // com.yy.appbase.core.a
    public void afterEnvInit() {
        super.afterEnvInit();
        registerChatSessionController();
        registerFindFriendManagerController();
        registerImModule();
        registerChatService();
        registerSuggestService();
        registerOfficialAccountController();
        registerWhoHasSeenMeController();
        registerChatPageService();
        registerChatSessionService();
        registerNoticeStartShowController();
        registerIMRecommendComponentService();
        registerExpireService();
        registerGameHistorySessionService();
    }

    @Override // com.yy.appbase.core.b
    public void afterStartupFiveSecond() {
        super.afterStartupFiveSecond();
        registerFollowListController();
        registerNewMyVisitorsController();
        registerCommonFollowListController();
    }

    @Override // com.yy.appbase.core.e
    public void afterStartupOneSecond() {
        super.afterStartupOneSecond();
        registerFbService();
        registerFriendListController();
    }

    @Override // com.yy.appbase.core.b
    public void afterStartupThreeSecond() {
        super.afterStartupThreeSecond();
        registerSearchFriendsPageControllers();
    }

    @Override // com.yy.framework.core.t
    public void notify(@Nullable com.yy.framework.core.y r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        if (r2.a != com.yy.appbase.notify.a.w0) goto L8;
        ServiceManagerProxy.b(new a(AnonymousClass1.INSTANCE));
        return;
    }
}
