package com.yy.hiyo.share;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.hiyo.share.bbsshare.BBSShareController;
import com.yy.hiyo.share.hagoshare.selectpage.ShareSelectorController;
import com.yy.hiyo.share.hagoshare.selectpage.channellist.SelectChannelsController;
import java.util.Objects;

/* JADX INFO: loaded from: classes9.dex */
public class s extends com.yy.appbase.core.b {

    class a implements c0.a<com.yy.hiyo.share.base.c> {
        final /* synthetic */ s a;

        a(s r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.c0.a
        public /* bridge */ /* synthetic */ com.yy.hiyo.share.base.c a(com.yy.framework.core.m r1, c0 r2) {
            return b(r1, r2);
        }

        public com.yy.hiyo.share.base.c b(com.yy.framework.core.m r1, c0 r2) {
            return new u(r1);
        }
    }

    public s() {
    }

    public static /* synthetic */ com.yy.appbase.service.u g(com.yy.framework.core.m r0, c0 r1) {
        return h(r0, r1);
    }

    private static /* synthetic */ com.yy.appbase.service.u h(com.yy.framework.core.m r0, c0 r1) {
        return new com.yy.hiyo.share.invite.b();
    }

    private void i() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{t.d}, null, BBSShareController.class, new j());
    }

    private void j() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.framework.core.d.MSG_SHOW_PROFILE_SHARE, com.yy.framework.core.d.MSG_SHARE_FIND_FRIEND, com.yy.framework.core.d.MSG_SHARE_GAME_MASTER, com.yy.framework.core.d.MSG_SHARE_STREAK_WIN, com.yy.framework.core.d.MSG_SHARE_INVITE_FRIEND, com.yy.framework.core.d.MSG_SHARE_CARD_AR_GAME}, null, com.yy.hiyo.share.sharetype.v.class, new q());
    }

    private void k() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{t.a}, null, SelectChannelsController.class, new m());
    }

    private void l() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.framework.core.d.MSG_SHARE_SELECT_PAGE, t.c, com.yy.framework.core.d.MSG_SHARE_NATIVE_DIRECTLY, com.yy.framework.core.d.MSG_SHARE_FRIEND_PAGE}, null, ShareSelectorController.class, new k());
    }

    private void m() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{t.b}, null, com.yy.hiyo.share.hagoshare.selectpage.friendlist.a.class, new i());
    }

    private void n() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.framework.core.d.MSG_SHARE_LIST}, null, com.yy.hiyo.share.invite.c.class, new p());
    }

    private void o() {
        int[] r0 = {com.yy.framework.core.d.OPEN_SHARE_PANEL};
        com.yy.framework.service.d r1 = (com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class);
        Objects.requireNonNull(r1);
        r1.a0(r0, null, com.yy.hiyo.share.panel.c.class, new n());
        c0 r2 = ServiceManagerProxy.d();
        Objects.requireNonNull(r2);
        r2.a(com.yy.hiyo.share.panel.service.o.class, new o());
    }

    @Override // com.yy.appbase.core.b
    public void afterStartupFiveSecond() {
        j();
        ServiceManagerProxy.d().a(com.yy.appbase.service.u.class, new l());
    }

    @Override // com.yy.appbase.core.b
    public void afterStartupTenSecond() {
    }

    @Override // com.yy.appbase.core.b
    public void afterStartupThreeSecond() {
        n();
        l();
        k();
        m();
        i();
        ServiceManagerProxy.d().a(com.yy.hiyo.share.base.c.class, new a(this));
        ((com.yy.hiyo.share.base.c) ServiceManagerProxy.getService(com.yy.hiyo.share.base.c.class)).preload();
        o();
    }
}
