package com.yy.hiyo.channel.module.recommend;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.utils.DontProguardClass;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.channel.module.recommend.miniradio.MiniRadioController;
import com.yy.hiyo.channel.module.recommend.service.DiscoverChannelService;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@DontProguardClass
public final class ChannelListModuleLoader extends com.yy.appbase.core.a implements com.yy.framework.core.t {
    public ChannelListModuleLoader() {
    }

    private static final com.yy.hiyo.channel.module.recommend.base.f afterStartup$lambda$0(com.yy.framework.core.m r0, c0 r1) {
        return new com.yy.hiyo.channel.module.recommend.service.b();
    }

    private static final com.yy.hiyo.channel.module.recommend.base.s afterStartup$lambda$1(com.yy.framework.core.m r0, c0 r1) {
        return new com.yy.hiyo.channel.module.recommend.service.e();
    }

    private static final com.yy.hiyo.channel.module.recommend.base.i afterStartup$lambda$2(com.yy.framework.core.m r0, c0 r1) {
        Intrinsics.e(r0);
        return new com.yy.hiyo.channel.module.recommend.service.c(r0);
    }

    private static final com.yy.hiyo.channel.module.recommend.base.e afterStartup$lambda$3(com.yy.framework.core.m r0, c0 r1) {
        return new com.yy.hiyo.channel.module.recommend.service.a();
    }

    private static final com.yy.hiyo.channel.module.recommend.base.n afterStartup$lambda$4(com.yy.framework.core.m r0, c0 r1) {
        return new DiscoverChannelService();
    }

    private static final void afterStartup$lambda$5() {
        com.yy.hiyo.channel.module.recommend.v2.data.h.a.q();
    }

    public static /* synthetic */ void g() {
        afterStartup$lambda$5();
    }

    public static /* synthetic */ com.yy.hiyo.channel.module.recommend.friendbroadcast.l h(com.yy.framework.core.m r0) {
        return registerFriendBroadcastController$lambda$15(r0);
    }

    public static /* synthetic */ MiniRadioController i(com.yy.framework.core.m r0) {
        return registerChannelMiniRadioController$lambda$14(r0);
    }

    public static /* synthetic */ com.yy.hiyo.channel.module.recommend.discoverychannel.d j(com.yy.framework.core.m r0) {
        return registerMoreDiscoveryChannelController$lambda$17(r0);
    }

    public static /* synthetic */ com.yy.hiyo.channel.module.recommend.base.i k(com.yy.framework.core.m r0, c0 r1) {
        return afterStartup$lambda$2(r0, r1);
    }

    public static /* synthetic */ ChannelListController l(com.yy.framework.core.m r0) {
        return registerChannelRecommendListController$lambda$7(r0);
    }

    public static /* synthetic */ com.yy.hiyo.channel.module.recommend.v4.m m(com.yy.framework.core.m r0) {
        return registerNewChannelMoreListController$lambda$10(r0);
    }

    public static /* synthetic */ com.yy.hiyo.channel.module.recommend.v4.q n(com.yy.framework.core.m r0) {
        return registerDiscoveryGroupController$lambda$12(r0);
    }

    private static final void notify$lambda$18() {
        ((com.yy.hiyo.channel.module.recommend.base.f) ServiceManagerProxy.getService(com.yy.hiyo.channel.module.recommend.base.f.class)).Uw();
    }

    public static /* synthetic */ com.yy.hiyo.channel.module.recommend.base.s o(com.yy.framework.core.m r0, c0 r1) {
        return afterStartup$lambda$1(r0, r1);
    }

    public static /* synthetic */ com.yy.hiyo.channel.module.recommend.base.e p(com.yy.framework.core.m r0, c0 r1) {
        return afterStartup$lambda$3(r0, r1);
    }

    public static /* synthetic */ com.yy.hiyo.channel.module.recommend.v2.more.b q(com.yy.framework.core.m r0) {
        return registerChannelListMoreController$lambda$8(r0);
    }

    public static /* synthetic */ com.yy.hiyo.channel.module.recommend.category.d r(com.yy.framework.core.m r0) {
        return registerChannelCategoryListController$lambda$11(r0);
    }

    private final void registerBbsChannelMixController() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.appbase.a.t.a, com.yy.appbase.a.t.b}, null, a.class, new k());
    }

    private static final a registerBbsChannelMixController$lambda$6(com.yy.framework.core.m r2) {
        Intrinsics.checkNotNullExpressionValue(r2, "it");
        return new a(r2);
    }

    private final void registerChannelCategoryListController() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.appbase.a.d.j0}, null, com.yy.hiyo.channel.module.recommend.category.d.class, new d());
    }

    private static final com.yy.hiyo.channel.module.recommend.category.d registerChannelCategoryListController$lambda$11(com.yy.framework.core.m r2) {
        Intrinsics.checkNotNullExpressionValue(r2, "it");
        return new com.yy.hiyo.channel.module.recommend.category.d(r2);
    }

    private final void registerChannelListMoreController() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.hiyo.channel.module.recommend.v2.more.c.b, com.yy.hiyo.channel.module.recommend.v2.more.c.c, com.yy.hiyo.channel.module.recommend.v2.more.c.d, com.yy.hiyo.channel.module.recommend.v2.more.c.e}, null, com.yy.hiyo.channel.module.recommend.v2.more.b.class, new f());
    }

    private static final com.yy.hiyo.channel.module.recommend.v2.more.b registerChannelListMoreController$lambda$8(com.yy.framework.core.m r2) {
        Intrinsics.checkNotNullExpressionValue(r2, "it");
        return new com.yy.hiyo.channel.module.recommend.v2.more.b(r2);
    }

    private final void registerChannelMiniRadioController() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.framework.core.d.OPEN_MINIRADIO_CHANNEL}, null, MiniRadioController.class, new h());
    }

    private static final MiniRadioController registerChannelMiniRadioController$lambda$14(com.yy.framework.core.m r2) {
        Intrinsics.checkNotNullExpressionValue(r2, "it");
        return new MiniRadioController(r2);
    }

    private final void registerChannelMoreListController() {
    }

    private final void registerChannelRecommendListController() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.hiyo.channel.module.recommend.common.b.a, com.yy.hiyo.channel.module.recommend.common.b.b, com.yy.hiyo.channel.module.recommend.common.b.c, com.yy.hiyo.channel.module.recommend.base.u.a, com.yy.hiyo.channel.module.recommend.base.u.b, com.yy.hiyo.channel.module.recommend.common.b.d, com.yy.hiyo.channel.module.recommend.common.b.e, com.yy.hiyo.channel.module.recommend.common.b.f, com.yy.hiyo.channel.module.recommend.common.b.g, com.yy.hiyo.channel.module.recommend.common.b.h, com.yy.hiyo.channel.module.recommend.base.u.c, com.yy.hiyo.channel.b.b, com.yy.hiyo.channel.module.recommend.common.b.j, com.yy.hiyo.channel.module.recommend.common.b.k, com.yy.hiyo.channel.b.c, com.yy.hiyo.channel.module.recommend.common.b.i, com.yy.appbase.a.g.n, com.yy.appbase.a.g.o}, new int[]{com.yy.framework.core.e.r, com.yy.appbase.notify.a.H, com.yy.appbase.notify.a.I, com.yy.framework.core.e.h, com.yy.framework.core.e.i}, ChannelListController.class, new c());
    }

    private static final ChannelListController registerChannelRecommendListController$lambda$7(com.yy.framework.core.m r2) {
        Intrinsics.checkNotNullExpressionValue(r2, "it");
        return new ChannelListController(r2);
    }

    private final void registerDiscoveryChannelController() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.appbase.a.d.a1}, null, com.yy.hiyo.channel.module.recommend.discoverychannel.f.class, new e());
    }

    private static final com.yy.hiyo.channel.module.recommend.discoverychannel.f registerDiscoveryChannelController$lambda$16(com.yy.framework.core.m r2) {
        Intrinsics.checkNotNullExpressionValue(r2, "it");
        return new com.yy.hiyo.channel.module.recommend.discoverychannel.f(r2);
    }

    private final void registerDiscoveryGroupController() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.hiyo.channel.b.g}, null, com.yy.hiyo.channel.module.recommend.v4.q.class, new u());
    }

    private static final com.yy.hiyo.channel.module.recommend.v4.q registerDiscoveryGroupController$lambda$12(com.yy.framework.core.m r2) {
        Intrinsics.checkNotNullExpressionValue(r2, "it");
        return new com.yy.hiyo.channel.module.recommend.v4.q(r2);
    }

    private final void registerFriendBroadcastController() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.appbase.a.l.a, com.yy.appbase.a.l.b}, null, com.yy.hiyo.channel.module.recommend.friendbroadcast.l.class, new i());
    }

    private static final com.yy.hiyo.channel.module.recommend.friendbroadcast.l registerFriendBroadcastController$lambda$15(com.yy.framework.core.m r1) {
        Intrinsics.e(r1);
        return new com.yy.hiyo.channel.module.recommend.friendbroadcast.l(r1);
    }

    private final void registerMoreDiscoveryChannelController() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.appbase.a.d.b1}, null, com.yy.hiyo.channel.module.recommend.discoverychannel.d.class, new q());
    }

    private static final com.yy.hiyo.channel.module.recommend.discoverychannel.d registerMoreDiscoveryChannelController$lambda$17(com.yy.framework.core.m r2) {
        Intrinsics.checkNotNullExpressionValue(r2, "it");
        return new com.yy.hiyo.channel.module.recommend.discoverychannel.d(r2);
    }

    private final void registerNewChannelMoreListController() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.appbase.a.d.c0, com.yy.appbase.a.d.e0}, new int[]{com.yy.appbase.notify.a.H, com.yy.appbase.notify.a.I}, com.yy.hiyo.channel.module.recommend.v4.m.class, new t());
    }

    private static final com.yy.hiyo.channel.module.recommend.v4.m registerNewChannelMoreListController$lambda$10(com.yy.framework.core.m r2) {
        Intrinsics.checkNotNullExpressionValue(r2, "it");
        return new com.yy.hiyo.channel.module.recommend.v4.m(r2);
    }

    private final void registerPartyMasterController() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.appbase.a.d.x0}, null, com.yy.hiyo.channel.module.recommend.partymaster.e.class, new g());
    }

    private static final com.yy.hiyo.channel.module.recommend.partymaster.e registerPartyMasterController$lambda$13(com.yy.framework.core.m r2) {
        Intrinsics.checkNotNullExpressionValue(r2, "it");
        return new com.yy.hiyo.channel.module.recommend.partymaster.e(r2);
    }

    private final void registerPartyMasterHelpDialogController() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.hiyo.channel.module.recommend.base.b.a}, null, com.yy.hiyo.channel.module.recommend.partymaster.dialog.a.class, new s());
    }

    private static final com.yy.hiyo.channel.module.recommend.partymaster.dialog.a registerPartyMasterHelpDialogController$lambda$9(com.yy.framework.core.m r2) {
        Intrinsics.checkNotNullExpressionValue(r2, "it");
        return new com.yy.hiyo.channel.module.recommend.partymaster.dialog.a(r2);
    }

    public static /* synthetic */ com.yy.hiyo.channel.module.recommend.base.n s(com.yy.framework.core.m r0, c0 r1) {
        return afterStartup$lambda$4(r0, r1);
    }

    public static /* synthetic */ com.yy.hiyo.channel.module.recommend.partymaster.dialog.a t(com.yy.framework.core.m r0) {
        return registerPartyMasterHelpDialogController$lambda$9(r0);
    }

    public static /* synthetic */ com.yy.hiyo.channel.module.recommend.base.f u(com.yy.framework.core.m r0, c0 r1) {
        return afterStartup$lambda$0(r0, r1);
    }

    public static /* synthetic */ com.yy.hiyo.channel.module.recommend.discoverychannel.f v(com.yy.framework.core.m r0) {
        return registerDiscoveryChannelController$lambda$16(r0);
    }

    public static /* synthetic */ a w(com.yy.framework.core.m r0) {
        return registerBbsChannelMixController$lambda$6(r0);
    }

    public static /* synthetic */ void x() {
        notify$lambda$18();
    }

    public static /* synthetic */ com.yy.hiyo.channel.module.recommend.partymaster.e y(com.yy.framework.core.m r0) {
        return registerPartyMasterController$lambda$13(r0);
    }

    @Override // com.yy.appbase.core.a
    public void afterEnvInit() {
        super.afterEnvInit();
        if (com.yy.appbase.account.b.n() <= 0) goto L5;
        com.yy.hiyo.channel.module.recommend.v6.f.a.a();
    L5:
        registerChannelRecommendListController();
    }

    @Override // com.yy.appbase.core.d
    public void afterStartup() {
        super.afterStartup();
        GlobalVHManager.a.a();
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L5;
        r0.a(com.yy.hiyo.channel.module.recommend.base.f.class, new b());
    L5:
        c0 r1 = ServiceManagerProxy.d();
        if (r1 == null) goto L8;
        r1.a(com.yy.hiyo.channel.module.recommend.base.s.class, new l());
    L8:
        c0 r2 = ServiceManagerProxy.d();
        if (r2 == null) goto L11;
        r2.a(com.yy.hiyo.channel.module.recommend.base.i.class, new m());
    L11:
        c0 r3 = ServiceManagerProxy.d();
        if (r3 == null) goto L14;
        r3.a(com.yy.hiyo.channel.module.recommend.base.e.class, new n());
    L14:
        c0 r4 = ServiceManagerProxy.d();
        if (r4 == null) goto L18;
        r4.a(com.yy.hiyo.channel.module.recommend.base.n.class, new o());
    L18:
        if (com.yy.base.env.a.c() == false) goto L20;
        return;
    L20:
        if (com.yy.appbase.account.b.n() > 0) goto L22;
        z.i().p(com.yy.framework.core.e.q, this);
        return;
    L22:
        if (com.yy.base.utils.network.g.N(com.yy.base.g.b) == false) goto L27;
        com.yy.base.taskexecutor.u.W(new p());
        return;
    }

    @Override // com.yy.appbase.core.b
    public void afterStartupFiveSecond() {
        super.afterStartupFiveSecond();
        registerChannelMoreListController();
        registerChannelListMoreController();
        registerDiscoveryGroupController();
        registerDiscoveryChannelController();
        registerMoreDiscoveryChannelController();
    }

    @Override // com.yy.appbase.core.e
    public void afterStartupOneSecond() {
        super.afterStartupOneSecond();
        registerBbsChannelMixController();
    }

    @Override // com.yy.appbase.core.b
    public void afterStartupTenSecond() {
        super.afterStartupTenSecond();
        registerPartyMasterController();
        registerChannelMiniRadioController();
        registerFriendBroadcastController();
    }

    @Override // com.yy.appbase.core.b
    public void afterStartupThreeSecond() {
        super.afterStartupThreeSecond();
        registerNewChannelMoreListController();
        registerPartyMasterHelpDialogController();
        registerChannelCategoryListController();
    }

    @Override // com.yy.framework.core.t
    public void notify(@NotNull y r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.NOTIFICATION);
        if (com.yy.framework.core.e.q == r2.a) goto L5;
        return;
    L5:
        if (com.yy.base.utils.network.g.N(com.yy.base.g.b) == false) goto L9;
        com.yy.base.taskexecutor.u.W(new j());
        return;
    }
}
