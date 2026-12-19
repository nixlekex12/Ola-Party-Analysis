package com.yy.hiyo.game.base.config;

import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.config.a;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.p1;

/* JADX INFO: loaded from: classes8.dex */
public class FavorGameConfig extends a {
    private com.yy.hiyo.game.kvomodule.a data;

    public FavorGameConfig() {
    }

    static /* synthetic */ void access$000(FavorGameConfig r0, String r1) {
        r0.parseConfigInner(r1);
    }

    private void parseConfigInner(String r2) {
        if (p1.E(r2) == true) goto L8;
        com.yy.hiyo.game.kvomodule.a r3 = (com.yy.hiyo.game.kvomodule.a) com.yy.base.utils.json.a.j(r2, com.yy.hiyo.game.kvomodule.a.class);
        if (r3.a() == false) goto L9;
        this.data = r3;
        return;
    L9:
        return;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public BssCode getBssCode() {
        return BssCode.FAVOR_GAME;
    }

    public com.yy.hiyo.game.kvomodule.a getData() {
        return this.data;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(final String r2) {
        if (u.O() == false) goto L5;
        u.q(new AnonymousClass1(this, r2));
        return;
    L5:
        parseConfigInner(r2);
    }
}
