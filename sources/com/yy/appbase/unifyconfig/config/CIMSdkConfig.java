package com.yy.appbase.unifyconfig.config;

import com.yy.appbase.unifyconfig.BssCode;
import com.yy.base.utils.DontProguardClass;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@DontProguardClass
public final class CIMSdkConfig extends a {

    @Nullable
    private CIMSdkConfigData configData;

    public CIMSdkConfig() {
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.CIM_SDK;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r5) {
        com.yy.base.logger.m.l(com.yy.appbase.extensions.b.a(this), "config: " + r5, new Object[0]);
        if (r5 == null) goto L11;
        this.configData = (CIMSdkConfigData) com.yy.base.utils.json.a.j(r5, CIMSdkConfigData.class);     // Catch: Exception -> L6
        com.yy.base.logger.m.l(com.yy.appbase.extensions.b.a(this), "parse CIMSdkConfigData success: " + this.configData, new Object[0]);     // Catch: Exception -> L6
        return;
    L6:
        e = move-exception;
        com.yy.base.logger.m.c(com.yy.appbase.extensions.b.a(this), "parse CIMSdkConfig failed!", e, new Object[0]);
        return;
    }
}
