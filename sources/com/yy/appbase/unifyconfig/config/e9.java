package com.yy.appbase.unifyconfig.config;

import com.yy.appbase.http.dns.HTTPDnsUtils;
import com.yy.appbase.unifyconfig.BssCode;

/* JADX INFO: loaded from: classes5.dex */
public class e9 extends a {
    public e9() {
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public BssCode getBssCode() {
        return BssCode.PRE_RESOLVE_HOSTS;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(String r2) {
        HTTPDnsUtils.INSTANCE.setPreResolveHostConfig(r2);
    }
}
