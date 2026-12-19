package com.yy.im;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.utils.DontProguardClass;
import com.yy.framework.core.m;
import com.yy.framework.core.t;
import com.yy.framework.core.y;
import com.yy.hiyo.im.q;
import com.yy.hiyo.im.r;
import com.yy.im.chatim.ui.ImPageController;
import com.yy.im.guide.ChatImSimulationService;
import com.yy.im.module.room.game.ImGameService;
import com.yy.im.module.room.p;
import com.yy.im.pushnotify.n;

/* JADX INFO: loaded from: classes9.dex */
@DontProguardClass
public class ImModuleLoader extends com.yy.appbase.core.a implements t {
    public ImModuleLoader() {
    }

    public static /* synthetic */ com.yy.hiyo.im.d g(m r0, c0 r1) {
        return lambda$afterStartupFiveSecond$4(r0, r1);
    }

    public static /* synthetic */ com.yy.im.module.room.game.b h(com.yy.im.module.room.game.b r0, m r1, c0 r2) {
        return lambda$afterStartupOneSecond$2(r0, r1, r2);
    }

    public static /* synthetic */ com.yy.appbase.service.j i(m r0, c0 r1) {
        return lambda$afterEnvInit$0(r0, r1);
    }

    public static /* synthetic */ r j(m r0, c0 r1) {
        return lambda$afterStartup$1(r0, r1);
    }

    public static /* synthetic */ com.yy.hiyo.im.c k(m r0, c0 r1) {
        return lambda$afterStartupThreeSecond$3(r0, r1);
    }

    private static /* synthetic */ com.yy.appbase.service.j lambda$afterEnvInit$0(m r0, c0 r1) {
        return new com.yy.im.cim.m(r0);
    }

    private static /* synthetic */ r lambda$afterStartup$1(m r0, c0 r1) {
        return new com.yy.im.controller.a(r0);
    }

    private static /* synthetic */ com.yy.hiyo.im.d lambda$afterStartupFiveSecond$4(m r0, c0 r1) {
        return new com.yy.im.chatpanel.b();
    }

    private static /* synthetic */ com.yy.im.module.room.game.b lambda$afterStartupOneSecond$2(com.yy.im.module.room.game.b r0, m r1, c0 r2) {
        return r0;
    }

    private static /* synthetic */ com.yy.hiyo.im.c lambda$afterStartupThreeSecond$3(m r0, c0 r1) {
        return new ChatImSimulationService(r0);
    }

    private void registerMessagePageControllers() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.framework.core.d.IM_ROOM_SHOW, com.yy.im.msg.a.K, com.yy.framework.core.d.SHOW_BANNED_DIALOG, com.yy.hiyo.im.m.g, com.yy.im.msg.a.P}, new int[]{q.b, q.j}, ImPageController.class, new d());
    }

    private void registerNotifyPushControllers() {
        int[] r1 = {com.yy.framework.core.e.i};
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.framework.core.d.NOTIFY_RECEIVE_FRIEND, com.yy.framework.core.d.NOTIFY_RECEIVE_PK, com.yy.framework.core.d.MSG_RECHARGE_RESULT_NOTIFY_TOAST, com.yy.hiyo.im.m.d, com.yy.hiyo.im.m.e, com.yy.framework.core.d.VOICE_ROOM_INVITE_TOAST, com.yy.framework.core.d.MSG_SHOW_NOTIFY_TOAST, com.yy.framework.core.d.SHOW_GROUP_TOAST_MSG, com.yy.framework.core.d.CHANNEL_INVITE_TOAST, com.yy.framework.core.d.SHOW_CHANNEL_TOAST_MSG, com.yy.framework.core.d.SHOW_DEEPLINK_GAME_TOAST, com.yy.framework.core.d.OFFICIAL_GAME_TO_CHANNEL, com.yy.framework.core.d.MSG_BBS_TYPE, com.yy.framework.core.d.MSG_DISABLE_SHOW_NOTIFY_TOAST, com.yy.hiyo.im.m.s, com.yy.hiyo.im.m.t, com.yy.hiyo.im.m.u, com.yy.hiyo.im.m.v, com.yy.hiyo.im.m.w, com.yy.hiyo.im.m.x, com.yy.framework.core.d.MSG_SHOW_FOLLOW_MOST_ACTIVE_ROOM, com.yy.framework.core.d.SHOW_INTEREST_LABEL_NOTIFY_TOAST, com.yy.framework.core.d.IS_SHOW_MESSAGE_TOAST, com.yy.framework.core.d.SHOW_MESSAGE_TOAST}, r1, n.class, new c());
    }

    private void registerOfficialMessageController() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.appbase.a.m}, null, p.class, new j());
    }

    private void registerRechargeAccountController() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.appbase.a.n}, null, com.yy.im.recharge.a.class, new e());
    }

    @Override // com.yy.appbase.core.a
    public void afterEnvInit() {
        registerMessagePageControllers();
        registerNotifyPushControllers();
        ServiceManagerProxy.d().a(com.yy.appbase.service.j.class, new h());
    }

    @Override // com.yy.appbase.core.d
    public void afterStartup() {
        ServiceManagerProxy.d().a(r.class, new g());
    }

    @Override // com.yy.appbase.core.b
    public void afterStartupFiveSecond() {
        ServiceManagerProxy.d().a(com.yy.hiyo.im.d.class, new i());
    }

    @Override // com.yy.appbase.core.e
    public void afterStartupOneSecond() {
        final ImGameService r0 = new ImGameService();
        ServiceManagerProxy.d().a(com.yy.im.module.room.game.b.class, new f(r0));
        registerOfficialMessageController();
        registerRechargeAccountController();
    }

    @Override // com.yy.appbase.core.b
    public void afterStartupTenSecond() {
    }

    @Override // com.yy.appbase.core.b
    public void afterStartupThreeSecond() {
        ServiceManagerProxy.d().a(com.yy.hiyo.im.c.class, new k());
        ServiceManagerProxy.d().U(com.yy.hiyo.im.c.class);
    }

    @Override // com.yy.framework.core.t
    public void notify(y r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        if (r2.a != com.yy.appbase.notify.a.w0) goto L8;
        ((r) ServiceManagerProxy.d().U(r.class)).J3();
        return;
    }
}
