package com.yy.hiyo.coins;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.framework.core.a0;
import com.yy.framework.core.m;
import com.yy.hiyo.coins.gamecoins.k;
import com.yy.hiyo.coins.gamecoins.o;
import com.yy.hiyo.game.base.GameNotificationDef;

/* JADX INFO: loaded from: classes5.dex */
public class e extends com.yy.appbase.core.a {
    public e() {
    }

    public static /* synthetic */ com.yy.hiyo.coins.base.g g(m r0, c0 r1) {
        return h(r0, r1);
    }

    private static /* synthetic */ com.yy.hiyo.coins.base.g h(m r0, c0 r1) {
        return new g(r0);
    }

    private void i() {
        int[] r1 = {GameNotificationDef.GAME_MODLE_INIT, a0.D | 1073741824, com.yy.framework.core.e.h};
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.hiyo.game.a.C1819a.c, com.yy.hiyo.game.a.C1819a.f, com.yy.hiyo.game.a.C1819a.d, com.yy.hiyo.game.a.C1819a.g, com.yy.hiyo.game.a.C1819a.e}, r1, k.class, new a());
    }

    private void j() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.hiyo.coins.base.e.a, com.yy.hiyo.coins.base.e.b}, null, com.yy.hiyo.coins.gamecoins.guide.a.class, new b());
    }

    private void k() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.framework.core.d.MSG_CHECK_SELF_COIN_ENOUGH, com.yy.hiyo.coins.base.e.c}, new int[]{com.yy.framework.core.e.r, com.yy.framework.core.e.q, com.yy.framework.core.e.i}, o.class, new d());
    }

    @Override // com.yy.appbase.core.a
    public void afterEnvInit() {
        k();
        ServiceManagerProxy.d().a(com.yy.hiyo.coins.base.g.class, new c());
    }

    @Override // com.yy.appbase.core.d
    public void afterStartup() {
    }

    @Override // com.yy.appbase.core.b
    public void afterStartupFiveSecond() {
    }

    @Override // com.yy.appbase.core.e
    public void afterStartupOneSecond() {
        j();
        i();
    }

    @Override // com.yy.appbase.core.b
    public void afterStartupTenSecond() {
    }

    @Override // com.yy.appbase.core.b
    public void afterStartupThreeSecond() {
    }
}
