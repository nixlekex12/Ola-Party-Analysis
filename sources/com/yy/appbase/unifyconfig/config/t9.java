package com.yy.appbase.unifyconfig.config;

import com.yy.appbase.unifyconfig.BssCode;

/* JADX INFO: loaded from: classes5.dex */
public class t9 extends a {
    private u9 a;

    public t9() {
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public BssCode getBssCode() {
        return BssCode.RAMADAN;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(String r3) {
        this.a = (u9) com.yy.base.utils.json.a.j(r3, u9.class);     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        com.yy.base.logger.m.d("RamadanConfig", "parseConfig exception, msg:" + e.getMessage(), new Object[0]);
    }
}
