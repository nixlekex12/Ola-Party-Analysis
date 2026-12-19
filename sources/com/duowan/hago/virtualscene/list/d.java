package com.duowan.hago.virtualscene.list;

import com.duowan.hago.virtualscene.list.module.VirtualSceneListDataService;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.unifyconfig.config.r1;
import com.yy.framework.core.m;
import com.yy.hiyo.game.base.channelgame.IChannelGameListModel;
import com.yy.hiyo.game.base.channelgame.IRoomGameListCallback;
import com.yy.hiyo.game.service.IGameService;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class d extends com.yy.appbase.core.d {

    public static final class a implements IRoomGameListCallback {
        final /* synthetic */ d a;

        a(d r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.game.base.channelgame.IRoomGameListCallback
        public void onSuccess(int r1) {
            d.j(this.a);
        }
    }

    public d() {
    }

    public static /* synthetic */ com.duowan.hago.virtualscenelist.base.d g(m r0, c0 r1) {
        return k(r0, r1);
    }

    public static /* synthetic */ com.duowan.hago.virtualscene.list.module.preview.a h(m r0) {
        return o(r0);
    }

    public static /* synthetic */ com.duowan.hago.virtualscenelist.base.c i(m r0, c0 r1) {
        return l(r0, r1);
    }

    public static final /* synthetic */ void j(d r0) {
        r0.m();
    }

    private static final com.duowan.hago.virtualscenelist.base.d k(m r0, c0 r1) {
        Intrinsics.checkNotNullParameter(r0, "env");
        return new com.duowan.hago.virtualscene.list.module.d(r0);
    }

    private static final com.duowan.hago.virtualscenelist.base.c l(m r0, c0 r1) {
        Intrinsics.checkNotNullParameter(r0, "env");
        return new VirtualSceneListDataService();
    }

    private final void m() {
        if (com.yy.appbase.account.b.n() > 0) goto L5;
        return;
    L5:
        if (r1.b.d() == false) goto L11;
        com.duowan.hago.virtualscenelist.base.d r0 = (com.duowan.hago.virtualscenelist.base.d) ServiceManagerProxy.getService(com.duowan.hago.virtualscenelist.base.d.class);
        if (r0 == null) goto L12;
        r0.oa("", false);
        return;
    L12:
        return;
    }

    private final void n() {
        int[] r0 = {com.yy.framework.core.d.SHOW_VIRTUAL_SCENE_PREVIEW};
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(r0, new int[0], com.duowan.hago.virtualscene.list.module.preview.a.class, new c());
    }

    private static final com.duowan.hago.virtualscene.list.module.preview.a o(m r1) {
        Intrinsics.e(r1);
        return new com.duowan.hago.virtualscene.list.module.preview.a(r1);
    }

    @Override // com.yy.appbase.core.d
    public void afterStartup() {
        super.afterStartup();
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L5;
        r0.a(com.duowan.hago.virtualscenelist.base.d.class, new com.duowan.hago.virtualscene.list.a());
    L5:
        c0 r1 = ServiceManagerProxy.d();
        if (r1 == null) goto L8;
        r1.a(com.duowan.hago.virtualscenelist.base.c.class, new b());
    L8:
        n();
        c0 r2 = ServiceManagerProxy.d();
        if (r2 == null) goto L16;
        IGameService r3 = (IGameService) r2.U(IGameService.class);
        if (r3 == null) goto L17;
        IChannelGameListModel r4 = r3.Lj();
        if (r4 == null) goto L18;
        r4.requestInVoiceRoomGameList(new a(this));
        return;
    L18:
        return;
    L17:
        return;
    }

    @Override // com.yy.appbase.core.b
    public void afterStartupFiveSecond() {
        super.afterStartupFiveSecond();
        m();
    }
}
