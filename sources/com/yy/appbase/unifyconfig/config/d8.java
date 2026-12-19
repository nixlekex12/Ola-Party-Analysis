package com.yy.appbase.unifyconfig.config;

import com.yy.appbase.http.GraceConfigManager;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.base.utils.SystemUtils;

/* JADX INFO: loaded from: classes5.dex */
public class d8 extends a {
    public d8() {
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public BssCode getBssCode() {
        return BssCode.NETWORK;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(String r5) {
        if (com.yy.base.g.f == false) goto L5;
        com.yy.base.logger.m.l("NetworkConfig", " lang = " + SystemUtils.f(), new Object[0]);
        com.yy.base.logger.m.l("NetworkConfig", " network config = " + r5, new Object[0]);
    L5:
        GraceConfigManager.INSTANCE.setNetworkConfigJson(r5);
    }
}
