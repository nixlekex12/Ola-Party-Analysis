package com.yy.game.moduleloader;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.utils.DontProguardClass;
import com.yy.framework.core.a0;
import com.yy.game.component.ComponentGameModuleLoader;
import com.yy.game.game_open.OpenGameModuleLoader;
import com.yy.game.main.filter.GameCommonNoticeController;
import com.yy.game.main.moudle.recentplay.RecentPlayService;
import com.yy.game.main.moudle.source.GameSourceController;
import com.yy.hiyo.game.base.GameNotificationDef;
import com.yy.hiyo.game.framework.download.PreDownloadGameController;
import com.yy.hiyo.game.framework.download.version.GameVersion;
import com.yy.hiyo.game.framework.module.common.comhandlers.share.imageshare.GameImageCropController;
import com.yy.hiyo.game.framework.module.common.comhandlers.share.imageshare.GameMediaShareController;
import com.yy.hiyo.game.service.IGameService;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
@DontProguardClass
public class GameModuleLoader extends com.yy.appbase.core.a {
    Set<com.yy.hiyo.game.framework.j> mGameInnerModuleLoaders;

    public GameModuleLoader() {
        this.mGameInnerModuleLoaders = new HashSet();
    }

    private com.yy.hiyo.game.framework.j createComponentGameModule() {
        com.yy.hiyo.game.framework.j r0 = createModuleLoader("com.yy.game.component.ComponentGameModuleLoader");
        if (r0 == null) goto L5;
        return r0;
    L5:
        return new ComponentGameModuleLoader();
    }

    private com.yy.hiyo.game.framework.j createModuleLoader(String r7) {
        com.yy.base.logger.m.l("GameModuleLoader", "createModuleLoader:%s", new Object[]{r7});     // Catch: Throwable -> L8
        Object r3 = Class.forName(r7).newInstance();     // Catch: Throwable -> L8
        if ((r3 instanceof com.yy.hiyo.game.framework.j) == false) goto L7;
        return (com.yy.hiyo.game.framework.j) r3;
    L7:
        return null;
    L8:
        th = move-exception;
        com.yy.base.logger.m.l("ModulesCreator", "load className:%s", new Object[]{th.toString(), r7});
        return null;
    }

    private com.yy.hiyo.game.framework.j createMultiGameModule() {
        com.yy.hiyo.game.framework.j r0 = createModuleLoader("com.yy.game.MultiGameModuleLoader");
        if (r0 == null) goto L5;
        return r0;
    L5:
        return new com.yy.game.moduleloader.fakeloader.d();
    }

    private com.yy.hiyo.game.framework.j createOpenGameModule() {
        com.yy.hiyo.game.framework.j r0 = createModuleLoader("com.yy.game.game_open.OpenGameModuleLoader");
        if (r0 == null) goto L5;
        return r0;
    L5:
        return new OpenGameModuleLoader();
    }

    public static /* synthetic */ com.yy.hiyo.game.service.h g(com.yy.game.main.moudle.gameicon.e r0, com.yy.framework.core.m r1, c0 r2) {
        return lambda$registerGameIconNotifyController$7(r0, r1, r2);
    }

    public static /* synthetic */ com.yy.hiyo.game.service.g h(com.yy.framework.core.m r0, c0 r1) {
        return lambda$registerGameComposeService$8(r0, r1);
    }

    public static /* synthetic */ com.yy.hiyo.game.service.recentplay.a i(com.yy.framework.core.m r0, c0 r1) {
        return lambda$afterEnvInit$3(r0, r1);
    }

    private void initGameInnerModule() {
        initInnerGameModule(createComponentGameModule());
        initInnerGameModule(createMultiGameModule());
        initInnerGameModule(createOpenGameModule());
    }

    public static /* synthetic */ com.yy.hiyo.game.service.p j(com.yy.framework.core.m r0, c0 r1) {
        return lambda$afterEnvInit$2(r0, r1);
    }

    public static /* synthetic */ com.yy.hiyo.game.service.f k(com.yy.framework.core.m r0, c0 r1) {
        return lambda$afterEnvInit$1(r0, r1);
    }

    public static /* synthetic */ com.yy.hiyo.game.service.n l(com.yy.framework.core.m r0, c0 r1) {
        return lambda$afterStartup$4(r0, r1);
    }

    private static /* synthetic */ IGameService lambda$afterEnvInit$0(com.yy.framework.core.m r0, c0 r1) {
        return new com.yy.game.main.c(r0);
    }

    private static /* synthetic */ com.yy.hiyo.game.service.f lambda$afterEnvInit$1(com.yy.framework.core.m r0, c0 r1) {
        return new com.yy.game.main.b(r0);
    }

    private static /* synthetic */ com.yy.hiyo.game.service.p lambda$afterEnvInit$2(com.yy.framework.core.m r0, c0 r1) {
        return new com.yy.game.main.model.officialmsg.d(r0);
    }

    private static /* synthetic */ com.yy.hiyo.game.service.recentplay.a lambda$afterEnvInit$3(com.yy.framework.core.m r0, c0 r1) {
        return new RecentPlayService();
    }

    private static /* synthetic */ com.yy.hiyo.game.service.n lambda$afterStartup$4(com.yy.framework.core.m r0, c0 r1) {
        return new com.yy.game.main.model.gamemessage.a(r0);
    }

    private static /* synthetic */ com.yy.hiyo.game.service.j lambda$afterStartup$5(com.yy.framework.core.m r0, c0 r1) {
        return new com.yy.game.gameinvite.a(r0);
    }

    private static /* synthetic */ com.yy.hiyo.game.service.g lambda$registerGameComposeService$8(com.yy.framework.core.m r0, c0 r1) {
        return new com.yy.hiyo.game.framework.service.b(r0);
    }

    private static /* synthetic */ com.yy.hiyo.game.service.h lambda$registerGameIconNotifyController$7(com.yy.game.main.moudle.gameicon.e r0, com.yy.framework.core.m r1, c0 r2) {
        return r0;
    }

    private static /* synthetic */ com.yy.hiyo.game.service.q lambda$registerGameRankService$6(com.yy.framework.core.m r0, c0 r1) {
        return new com.yy.game.main.moudle.rank.a();
    }

    public static /* synthetic */ IGameService m(com.yy.framework.core.m r0, c0 r1) {
        return lambda$afterEnvInit$0(r0, r1);
    }

    public static /* synthetic */ com.yy.hiyo.game.service.q n(com.yy.framework.core.m r0, c0 r1) {
        return lambda$registerGameRankService$6(r0, r1);
    }

    public static /* synthetic */ com.yy.hiyo.game.service.j o(com.yy.framework.core.m r0, c0 r1) {
        return lambda$afterStartup$5(r0, r1);
    }

    private void registerCommonShareController() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.hiyo.game.framework.module.share.share.b.a, com.yy.hiyo.game.framework.module.share.share.b.b}, null, com.yy.hiyo.game.framework.module.share.share.a.class, new a());
    }

    private void registerGameCommonNoticeController() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(null, new int[]{com.yy.framework.core.e.i}, GameCommonNoticeController.class, new e());
    }

    private void registerGameComposeService() {
        ServiceManagerProxy.d().a(com.yy.hiyo.game.service.g.class, new h());
    }

    private void registerGameFileController() {
        int[] r0 = {com.yy.hiyo.game.a.c};
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(r0, new int[0], com.yy.game.main.moudle.remotedebug.game.b.class, new q());
    }

    private void registerGameIconNotifyController() {
        final com.yy.game.main.moudle.gameicon.e r0 = new com.yy.game.main.moudle.gameicon.e();
        ServiceManagerProxy.d().a(com.yy.hiyo.game.service.h.class, new o(r0));
    }

    private void registerGameImageCropController() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.framework.core.d.SHOW_GAME_IMAGE_CROP_WINDOW}, null, GameImageCropController.class, new g());
    }

    private void registerGameImageShareController() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.framework.core.d.SHOW_GAME_IMAGE_SHARE_WINDOW}, null, GameMediaShareController.class, new i());
    }

    private void registerGameRankService() {
        ServiceManagerProxy.d().a(com.yy.hiyo.game.service.q.class, new f());
    }

    private void registerGameReportController() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(null, new int[]{GameNotificationDef.GAME_MODLE_INIT}, com.yy.game.main.moudle.a.class, new k());
    }

    private void registerGameSourceController() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.appbase.a.t}, null, GameSourceController.class, new j());
    }

    private void registerPreloadGameController() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(null, new int[]{com.yy.framework.core.e.l, a0.V}, PreDownloadGameController.class, new p());
    }

    private void registerRemoteDebugController() {
        int[] r0 = {com.yy.hiyo.game.a.a, com.yy.hiyo.game.a.b};
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(r0, new int[0], com.yy.game.main.moudle.remotedebug.a.class, new n());
    }

    @Override // com.yy.appbase.core.a
    public void afterEnvInit() {
        if (com.yy.appbase.account.b.n() <= 0) goto L5;
        GameVersion.a.L(false);
    L5:
        initGameInnerModule();
        registerGameIconNotifyController();
        registerPreloadGameController();
        ServiceManagerProxy.d().a(IGameService.class, new r());
        ServiceManagerProxy.d().a(com.yy.hiyo.game.service.f.class, new b());
        ServiceManagerProxy.d().a(com.yy.hiyo.game.service.p.class, new c());
        ServiceManagerProxy.d().a(com.yy.hiyo.game.service.recentplay.a.class, new d());
        Iterator<com.yy.hiyo.game.framework.j> r0 = this.mGameInnerModuleLoaders.iterator();
    L7:
        if (r0.hasNext() == false) goto L9;
        r0.next().a();
        goto L7
    }

    @Override // com.yy.appbase.core.d
    public void afterStartup() {
        ServiceManagerProxy.d().a(com.yy.hiyo.game.service.n.class, new l());
        ServiceManagerProxy.d().a(com.yy.hiyo.game.service.j.class, new m());
        Iterator<com.yy.hiyo.game.framework.j> r0 = this.mGameInnerModuleLoaders.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().b();
        goto L4
    L6:
        registerGameCommonNoticeController();
    }

    @Override // com.yy.appbase.core.b
    public void afterStartupFiveSecond() {
        registerCommonShareController();
        Iterator<com.yy.hiyo.game.framework.j> r0 = this.mGameInnerModuleLoaders.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().c();
        goto L4
    L6:
        registerGameComposeService();
    }

    @Override // com.yy.appbase.core.e
    public void afterStartupOneSecond() {
        if (com.yy.base.utils.g.e() == false) goto L6;
    L7:
        registerRemoteDebugController();
        registerGameFileController();
    L8:
        registerGameReportController();
        registerGameRankService();
        return;
    L6:
        if (com.yy.base.utils.g.d() == false) goto L8;
        goto L7
    }

    @Override // com.yy.appbase.core.b
    public void afterStartupTenSecond() {
        registerGameSourceController();
        Iterator<com.yy.hiyo.game.framework.j> r0 = this.mGameInnerModuleLoaders.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().d();
        goto L4
    }

    @Override // com.yy.appbase.core.b
    public void afterStartupThreeSecond() {
        ((com.yy.hiyo.game.service.n) ServiceManagerProxy.getService(com.yy.hiyo.game.service.n.class)).vH();
        registerGameImageShareController();
        registerGameImageCropController();
    }

    public void initInnerGameModule(com.yy.hiyo.game.framework.j r2) {
        r2.e();
        this.mGameInnerModuleLoaders.add(r2);
    }
}
