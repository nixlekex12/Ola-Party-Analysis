package com.yy.appbase.unifyconfig.config;

import com.yy.appbase.unifyconfig.BssCode;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class f extends a {
    private int a;

    public f() {
        this.a = 86400;
    }

    public int a() {
        return this.a;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public BssCode getBssCode() {
        return BssCode.ACCOUNT_ASYNC_TIME;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(String r7) {
        com.yy.base.logger.m.o();
        JSONObject r4 = com.yy.base.utils.json.a.f(r7);     // Catch: Throwable -> L8
        if (r4.has("account_async_time") == false) goto L6;
        this.a = r4.optInt("account_async_time");     // Catch: Throwable -> L8
    L6:
        com.yy.base.logger.m.l("AccountAsyncConfig", "parseConfig，accountAsyncTime:%s", new Object[]{Integer.valueOf(this.a)});     // Catch: Throwable -> L8
        return;
    L8:
        com.yy.base.logger.m.l("AccountAsyncConfig", "parseConfig %s error", new Object[]{r7});
    }
}
