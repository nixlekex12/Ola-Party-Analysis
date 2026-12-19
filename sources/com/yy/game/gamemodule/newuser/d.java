package com.yy.game.gamemodule.newuser;

import android.content.SharedPreferences;
import android.os.Message;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.base.utils.SystemUtils;
import com.yy.base.utils.g1;
import com.yy.framework.core.k;
import com.yy.framework.core.m;
import com.yy.framework.core.y;
import com.yy.hiyo.game.base.GameNotificationDef;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.service.bean.i;
import com.yy.hiyo.game.service.bean.j;
import com.yy.hiyo.game.service.f;

/* JADX INFO: loaded from: classes5.dex */
public class d extends k {
    private static String j = "played_game";
    private e a;
    private boolean b;
    private f c;
    private boolean d;
    private boolean f;
    private boolean g;
    private boolean h;
    com.yy.hiyo.game.service.protocol.a i;

    class a extends com.yy.hiyo.game.service.protocol.a {
        final /* synthetic */ d a;

        a(d r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.game.service.protocol.a, com.yy.hiyo.game.service.protocol.c
        public void onGameExited(j r1, int r2) {
        }

        @Override // com.yy.hiyo.game.service.protocol.a, com.yy.hiyo.game.service.protocol.c
        public void onPreloadGame(j r5) {
            if (d.tO(this.a) == true) goto L5;
            SharedPreferences.Editor r0 = g1.d().edit();
            r0.putBoolean(d.vO() + com.yy.appbase.account.b.n(), true);
            r0.apply();
            d.uO(this.a, true);
        L5:
            UserInfoKS r1 = r5.getOtherUserInfo();
            GameInfo r2 = r5.getGameInfo();
            if (r2 == null) goto L9;
            d.wO(this.a, r2.getGid());
        L9:
            if (r5.getPkMatchContext() == null) goto L11;
            d.xO(this.a, r5.getPkMatchContext());
        L12:
            if (r1 == null) goto L18;
            long r3 = r1.uid;
            if (SystemUtils.r(r3) == false) goto L16;
            d.zO(this.a, r3);
            d.AO(this.a);
            return;
        L16:
            d.BO(this.a);
            d.CO(this.a, false);
            return;
        L18:
            return;
        L11:
            d.yO(this.a, false);
            goto L12
        }
    }

    static {
    }

    public d(m r6) {
        super(r6);
        this.a = new e();
        this.b = false;
        this.d = false;
        this.f = false;
        this.g = false;
        this.h = false;
        this.i = new a(this);
        if (com.yy.appbase.account.b.n() <= 0) goto L5;
        this.a.f(JO());
        this.h = g1.d().getBoolean(j + com.yy.appbase.account.b.n(), false);
    L5:
        FO();
    }

    static /* synthetic */ void AO(d r0) {
        r0.DO();
    }

    static /* synthetic */ void BO(d r0) {
        r0.EO();
    }

    static /* synthetic */ boolean CO(d r0, boolean r1) {
        r0.g = r1;
        return r1;
    }

    private void DO() {
        e r0 = this.a;
        r0.d(r0.a() + 1);
    }

    private void EO() {
        this.a.e(true);
    }

    private synchronized void FO() {
        monitor-enter(this);
    L10:
        th = move-exception;
        throw th;
    L4:
        if (this.c != null) goto L8;
        f r0 = (f) getServiceManager().U(f.class);     // Catch: Throwable -> L10
        this.c = r0;     // Catch: Throwable -> L10
        if (r0 == null) goto L8;
        r0.registerGameLifecycle(this.i);     // Catch: Throwable -> L10
    L8:
        monitor-exit(this);
    }

    private boolean GO() {
        if (this.b == false) goto L5;
        return true;
    L5:
        com.yy.base.logger.m.l("NewUserMatchAIController", "isFirstMatchAI isFirstPlay = %s, isAi = %s, isMatchAi = %s", new Object[]{Boolean.valueOf(this.d), Boolean.valueOf(this.g), Boolean.valueOf(this.f)});
        if (this.a.c() == false) goto L13;
        if (this.a.b() == true) goto L13;
        if (this.a.a() != 1) goto L13;
        return true;
    L13:
        if (this.d == false) goto L17;
        if (this.g == false) goto L17;
        return true;
    L17:
        if (this.f == true) goto L22;
        return false;
    L22:
        return true;
    }

    private void HO(String r2) {
        com.yy.hiyo.game.kvomodule.b r0 = (com.yy.hiyo.game.kvomodule.b) com.yy.appbase.kvomodule.e.i(com.yy.hiyo.game.kvomodule.b.class);
        if (r0 == null) goto L6;
        this.d = !r0.f(r2);
        return;
    }

    private void IO(i r5) {
        if (r5 != null) goto L6;
        this.f = false;
        return;
    L6:
        Boolean r1 = Boolean.FALSE;
        if (r5.getExtendValue("isMatchAi", r1) != null) goto L9;
    L11:
        this.f = false;
        return;
    L9:
        if (((Boolean) r5.getExtendValue("isMatchAi", r1)).booleanValue() == false) goto L11;
        r5.addExtendValue("isMatchAi", r1);
        this.f = true;
    }

    private boolean JO() {
        if (this.b == false) goto L5;
        return true;
    L5:
        com.yy.base.logger.m.l("NewUserMatchAIController", "isNewUserRegister playedGame = %s, is in 24h = %s", new Object[]{Boolean.valueOf(this.h), Boolean.valueOf(com.yy.appbase.account.b.q())});
        if (com.yy.appbase.account.b.q() == true) goto L8;
    L10:
        return false;
    L8:
        if (this.h == false) goto L10;
        return true;
    }

    private void KO(long r4) {
        if (r4 == 900000000) goto L5;
        boolean r5 = true;
    L6:
        this.g = r5;
        return;
    L5:
        r5 = false;
        goto L6
    }

    static /* synthetic */ boolean tO(d r0) {
        return r0.h;
    }

    static /* synthetic */ boolean uO(d r0, boolean r1) {
        r0.h = r1;
        return r1;
    }

    static /* synthetic */ String vO() {
        return j;
    }

    static /* synthetic */ void wO(d r0, String r1) {
        r0.HO(r1);
    }

    static /* synthetic */ void xO(d r0, i r1) {
        r0.IO(r1);
    }

    static /* synthetic */ boolean yO(d r0, boolean r1) {
        r0.f = r1;
        return r1;
    }

    static /* synthetic */ void zO(d r0, long r1) {
        r0.KO(r1);
    }

    @Override // com.yy.framework.core.b
    public Object handleMessageSync(Message r3) {
        if (r3.what != com.yy.hiyo.game.framework.msg.a.p) goto L7;
        return Boolean.valueOf(GO());
    L7:
        return super.handleMessageSync(r3);
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.t
    public void notify(y r5) {
        super.notify(r5);
        int r6 = r5.a;
        if (r6 != com.yy.framework.core.e.s) goto L9;
        if (com.yy.appbase.account.b.n() >= 0) goto L7;
        this.a.f(false);
        this.a.d(0);
        this.a.e(false);
        return;
    L7:
        this.a.f(JO());
        return;
    L9:
        if (r6 != GameNotificationDef.GAME_MODLE_INIT) goto L14;
        FO();
        return;
    }
}
