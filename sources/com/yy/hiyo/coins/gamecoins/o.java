package com.yy.hiyo.coins.gamecoins;

import android.os.Message;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.hiyo.game.base.bean.CheckGoinConifg;
import com.yy.hiyo.game.base.bean.GameInfo;

/* JADX INFO: loaded from: classes5.dex */
public class o extends com.yy.framework.core.k {
    private r a;

    class a implements a0.e {
        final /* synthetic */ CheckGoinConifg a;
        final /* synthetic */ o b;

        a(o r1, CheckGoinConifg r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.coins.gamecoins.a0.e
        public void a(GameInfo r2, boolean r3) {
            CheckGoinConifg r4 = this.a;
            r4.status = 1;
            com.yy.appbase.callback.b r5 = r4.callback;
            if (r5 == null) goto L6;
            r5.O1(r4, new Object[0]);
            return;
        }

        @Override // com.yy.hiyo.coins.gamecoins.a0.e
        public void b(GameInfo r3) {
            CheckGoinConifg r4 = this.a;
            r4.status = 2;
            com.yy.appbase.callback.b r0 = r4.callback;
            if (r0 == null) goto L6;
            r0.O1(r4, new Object[0]);
            return;
        }
    }

    class b implements com.yy.appbase.callback.b<Boolean> {
        final /* synthetic */ o a;

        b(o r1) {
            this.a = r1;
        }

        public static /* synthetic */ void a(com.yy.hiyo.newhome.v5.dialog.d r0) {
            b(r0);
        }

        private static /* synthetic */ void b(com.yy.hiyo.newhome.v5.dialog.d r0) {
            r0.lH();
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(Boolean r1, Object[] r2) {
            c(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, String r2, Object... r3) {
        }

        public void c(Boolean r2, Object... r3) {
            if (r2.booleanValue() == false) goto L6;
            ServiceManagerProxy.c().d(com.yy.hiyo.newhome.v5.dialog.d.class, new p());
            return;
        }
    }

    public o(com.yy.framework.core.m r1) {
        super(r1);
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(Message r5) {
        super.handleMessage(r5);
        int r0 = r5.what;
        if (r0 != com.yy.framework.core.d.MSG_CHECK_SELF_COIN_ENOUGH) goto L10;
        Object r6 = r5.obj;
        if (r6 != null) goto L7;
        return;
    L7:
        if ((r6 instanceof CheckGoinConifg) == false) goto L14;
        CheckGoinConifg r7 = (CheckGoinConifg) r6;
        com.yy.base.featurelog.d.b("FTGameCoins", " GameCoinsController MSG_CHECK_SELF_COIN_ENOUGH from: %s", new Object[]{Integer.valueOf(r7.fromType)});
        a0.e(r7.gameInfo, true, this.mDialogLinkManager, new a(this, r7));
        return;
    L14:
        return;
    L10:
        if (r0 != com.yy.hiyo.coins.base.e.c) goto L16;
        com.yy.hiyo.coins.base.f.b(getServiceManager(), "coinGame");
        return;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.t
    public void notify(com.yy.framework.core.y r11) {
        int r12 = r11.a;
        if (r12 != com.yy.framework.core.e.r) goto L6;
        ((com.yy.hiyo.coins.base.g) getServiceManager().U(com.yy.hiyo.coins.base.g.class)).Bt();
        return;
    L6:
        if (r12 != com.yy.framework.core.e.i) goto L12;
        if (this.a != null) goto L10;
        this.a = new r(this.mDialogLinkManager);
    L10:
        ((com.yy.hiyo.game.service.i) getServiceManager().U(com.yy.hiyo.game.service.i.class)).addGameInfoListener(this.a.b(), true);
        com.yy.base.logger.m.l("FTGameCoins", "N_STARTUP_FINISHED_AFTER_1_SECONDS,isGuest:%b", new Object[]{Boolean.valueOf(com.yy.appbase.account.b.r())});
        return;
    L12:
        if (r12 != com.yy.framework.core.e.q) goto L23;
        long r5 = com.yy.appbase.account.b.n();
        long r7 = com.yy.hiyo.coins.base.c.a();
        boolean r13 = com.yy.appbase.account.b.r();
        com.yy.base.featurelog.d.b("FTGameCoins", " GameCoinsController N_LOGIN_SUCCESS uid: %d, guestUid:%d, isGuestLogin:%b", new Object[]{Long.valueOf(r5), Long.valueOf(r7), Boolean.valueOf(r13)});
        if (r13 == false) goto L16;
        return;
    L16:
        if (r5 > 0) goto L18;
        return;
    L18:
        if (r5 != r7) goto L26;
        ((com.yy.hiyo.coins.base.g) getServiceManager().U(com.yy.hiyo.coins.base.g.class)).L5(new b(this));
        return;
    L26:
        return;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(AbstractWindow r1) {
        super.onWindowDetach(r1);
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowShown(AbstractWindow r1) {
        super.onWindowShown(r1);
    }
}
