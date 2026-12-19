package com.yy.appbase.unifyconfig.config;

import com.yy.appbase.unifyconfig.BssCode;
import org.json.JSONException;

/* JADX INFO: loaded from: classes5.dex */
public class x2 extends a {
    private String a;

    public x2() {
        this.a = "";
    }

    public String a() {
        return this.a;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public BssCode getBssCode() {
        return BssCode.CUSTOMER_SERVICE_DOMAIN;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(String r4) {
        this.a = com.yy.base.utils.json.a.f(r4).getString("domain");     // Catch: JSONException -> L4
        return;
    L4:
        e = move-exception;
        com.yy.base.logger.m.c("CustomerServiceDomainConfig", "客服中心 parse config error: %s", e, new Object[0]);
    }
}
