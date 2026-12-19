package com.yy.appbase.unifyconfig.config;

import com.yy.appbase.http.dns.HTTPDnsUtils;
import com.yy.appbase.unifyconfig.BssCode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class e3 extends a {
    public e3() {
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.DEFAULT_IP_CONFIG;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r2) {
        HTTPDnsUtils.INSTANCE.setDnsConfig(r2);
    }
}
