package com.yy.appbase.unifyconfig.config;

import com.yy.appbase.unifyconfig.BssCode;
import com.yy.base.utils.DontProguardClass;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@DontProguardClass
public final class WebViewXSdkConfig extends a {

    @Nullable
    private WebViewXSdkConfigData configData;

    public WebViewXSdkConfig() {
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.WEBVIEWX_SDK;
    }

    @Nullable
    public final WebViewXSdkConfigData getConfigData() {
        return this.configData;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r5) {
        com.yy.base.logger.m.l(com.yy.appbase.extensions.b.a(this), "config: " + r5, new Object[0]);
        if (r5 == null) goto L13;
        this.configData = (WebViewXSdkConfigData) com.yy.base.utils.json.a.j(r5, WebViewXSdkConfigData.class);     // Catch: Exception -> L8
        com.yy.base.logger.m.l(com.yy.appbase.extensions.b.a(this), "parse WebViewXSdkConfig success: " + this.configData, new Object[0]);     // Catch: Exception -> L8
        if (this.configData == null) goto L14;
        com.yy.base.utils.d1.y("key_webviewx_config", r5);     // Catch: Exception -> L8
        return;
    L14:
        return;
    L8:
        e = move-exception;
        com.yy.base.logger.m.c(com.yy.appbase.extensions.b.a(this), "parse WebViewXSdkConfig failed!", e, new Object[0]);
        return;
    }

    public final void setConfigData(@Nullable WebViewXSdkConfigData r1) {
        this.configData = r1;
    }
}
