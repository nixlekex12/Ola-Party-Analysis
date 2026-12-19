package com.yy.game.gamemodule.newuser;

import android.os.Message;
import com.yy.framework.core.k;
import com.yy.framework.core.m;
import com.yy.framework.core.y;

/* JADX INFO: loaded from: classes5.dex */
public class b extends k {
    boolean a;
    private int b;
    private a c;

    public b(m r1) {
        super(r1);
        this.b = 2;
        a r2 = new a();
        this.c = r2;
        r2.i();
    }

    private void tO() {
        if (this.a == false) goto L5;
        return;
    L5:
        this.c.g(com.yy.appbase.account.b.n());
    }

    private int uO() {
        if (this.a == true) goto L5;
        c r0 = this.c.e(com.yy.appbase.account.b.n());
        if (r0 != null) goto L9;
        return 0;
    L9:
        return r0.a;
    L5:
        return this.b;
    }

    private boolean vO() {
        if (this.a == false) goto L5;
        return true;
    L5:
        c r0 = this.c.e(com.yy.appbase.account.b.n());
        Object[] r2 = new Object[3];
        r2[0] = r0;
        if (r0 != null) goto L8;
    L10:
        boolean r4 = false;
    L11:
        r2[1] = Boolean.valueOf(r4);
        if (r0 == null) goto L14;
        int r1 = r0.a;
    L15:
        r2[2] = Integer.valueOf(r1);
        com.yy.base.logger.m.l("NewUserGameResultGuideController", "model:%s, newUser:%b, winCount:%d, abTest:%s ", r2);
        return false;
    L14:
        r1 = 0;
        goto L15
    L8:
        if (r0.b == false) goto L10;
        r4 = true;
        goto L11
    }

    private void wO() {
        long r0 = com.yy.appbase.account.b.n();
        if (com.yy.appbase.account.b.n() <= 0) goto L6;
        this.c.h(r0, com.yy.appbase.account.b.s());
        return;
    }

    @Override // com.yy.framework.core.b
    public Object handleMessageSync(Message r3) {
        int r0 = r3.what;
        if (r0 != com.yy.hiyo.game.framework.msg.a.q) goto L7;
        return Boolean.valueOf(vO());
    L7:
        if (r0 != com.yy.hiyo.game.framework.msg.a.r) goto L11;
        return Integer.valueOf(uO());
    L11:
        if (r0 != com.yy.hiyo.game.framework.msg.a.s) goto L14;
        tO();
    L14:
        return super.handleMessageSync(r3);
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.t
    public void notify(y r5) {
        super.notify(r5);
        if (r5.a == com.yy.framework.core.e.s) goto L5;
        return;
    L5:
        if (com.yy.appbase.account.b.n() <= 0) goto L9;
        wO();
        return;
    }
}
