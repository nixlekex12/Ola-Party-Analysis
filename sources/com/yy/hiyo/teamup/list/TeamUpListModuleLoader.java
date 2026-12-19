package com.yy.hiyo.teamup.list;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.utils.DontProguardClass;
import com.yy.hiyo.teamup.list.player.TeamUpPlayerService;
import com.yy.hiyo.teamup.list.player.TeamUpPlayerService2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@DontProguardClass
public final class TeamUpListModuleLoader extends com.yy.appbase.core.a {
    public TeamUpListModuleLoader() {
    }

    public static /* synthetic */ com.yy.hiyo.teamup.list.base.d g(com.yy.framework.core.m r0, c0 r1) {
        return registerTeamUpPlayerListService$lambda$2(r0, r1);
    }

    public static /* synthetic */ TeamUpListController h(com.yy.framework.core.m r0) {
        return registerTeamUpListController$lambda$4(r0);
    }

    public static /* synthetic */ com.yy.hiyo.teamup.list.player.b i(com.yy.framework.core.m r0) {
        return registerTeamUpPlayerListController$lambda$6(r0);
    }

    public static /* synthetic */ com.yy.hiyo.teamup.list.base.b j(com.yy.framework.core.m r0, c0 r1) {
        return registerTeamUpListService$lambda$1(r0, r1);
    }

    public static /* synthetic */ com.yy.hiyo.teamup.list.base.c k(com.yy.framework.core.m r0, c0 r1) {
        return registerTeamUpPlayerListService$lambda$3(r0, r1);
    }

    public static /* synthetic */ com.yy.hiyo.teamup.list.base.a l(com.yy.framework.core.m r0, c0 r1) {
        return registerTeamUpActivityService$lambda$0(r0, r1);
    }

    public static /* synthetic */ p m(com.yy.framework.core.m r0) {
        return registerTeamUpRoomListController$lambda$5(r0);
    }

    private final void registerTeamUpActivityService() {
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L6;
        r0.a(com.yy.hiyo.teamup.list.base.a.class, new l());
        return;
    }

    private static final com.yy.hiyo.teamup.list.base.a registerTeamUpActivityService$lambda$0(com.yy.framework.core.m r0, c0 r1) {
        return new g();
    }

    private final void registerTeamUpListController() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.appbase.a.r.a, com.yy.appbase.a.r.f, com.yy.appbase.a.r.g}, null, TeamUpListController.class, new i());
    }

    private static final TeamUpListController registerTeamUpListController$lambda$4(com.yy.framework.core.m r1) {
        Intrinsics.checkNotNullParameter(r1, "env");
        return new TeamUpListController(r1);
    }

    private final void registerTeamUpListService() {
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L6;
        r0.a(com.yy.hiyo.teamup.list.base.b.class, new j());
        return;
    }

    private static final com.yy.hiyo.teamup.list.base.b registerTeamUpListService$lambda$1(com.yy.framework.core.m r0, c0 r1) {
        return new TeamUpListService();
    }

    private final void registerTeamUpPlayerListController() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.appbase.a.r.c, com.yy.appbase.a.r.d}, null, com.yy.hiyo.teamup.list.player.b.class, new h());
    }

    private static final com.yy.hiyo.teamup.list.player.b registerTeamUpPlayerListController$lambda$6(com.yy.framework.core.m r1) {
        Intrinsics.checkNotNullParameter(r1, "env");
        return new com.yy.hiyo.teamup.list.player.b(r1);
    }

    private final void registerTeamUpPlayerListService() {
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L5;
        r0.a(com.yy.hiyo.teamup.list.base.d.class, new m());
    L5:
        c0 r1 = ServiceManagerProxy.d();
        if (r1 == null) goto L9;
        r1.a(com.yy.hiyo.teamup.list.base.c.class, new n());
        return;
    }

    private static final com.yy.hiyo.teamup.list.base.d registerTeamUpPlayerListService$lambda$2(com.yy.framework.core.m r0, c0 r1) {
        return new TeamUpPlayerService();
    }

    private static final com.yy.hiyo.teamup.list.base.c registerTeamUpPlayerListService$lambda$3(com.yy.framework.core.m r0, c0 r1) {
        return new TeamUpPlayerService2();
    }

    private final void registerTeamUpRoomListController() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.appbase.a.r.b}, null, p.class, new k());
    }

    private static final p registerTeamUpRoomListController$lambda$5(com.yy.framework.core.m r1) {
        Intrinsics.checkNotNullParameter(r1, "env");
        return new p(r1);
    }

    @Override // com.yy.appbase.core.a
    public void afterEnvInit() {
        super.afterEnvInit();
        registerTeamUpListService();
        registerTeamUpListController();
    }

    @Override // com.yy.appbase.core.d
    public void afterStartup() {
        super.afterStartup();
        registerTeamUpActivityService();
    }

    @Override // com.yy.appbase.core.b
    public void afterStartupFiveSecond() {
        super.afterStartupFiveSecond();
        registerTeamUpPlayerListService();
        registerTeamUpRoomListController();
        registerTeamUpPlayerListController();
    }
}
