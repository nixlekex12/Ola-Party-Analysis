package com.yy.appbase.unifyconfig.config;

import com.yy.appbase.unifyconfig.BssCode;
import com.yy.base.utils.DontProguardClass;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@DontProguardClass
public final class CoCosSdkConfig extends a {

    @Nullable
    private CoCosSdkConfigData configData;

    public CoCosSdkConfig() {
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.COCOS_SDK;
    }

    @Nullable
    public final CoCosSdkConfigData getConfigData() {
        return this.configData;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r5) {
        com.yy.base.logger.m.l(com.yy.appbase.extensions.b.a(this), "config: " + r5, new Object[0]);
        if (r5 == null) goto L13;
        this.configData = (CoCosSdkConfigData) com.yy.base.utils.json.a.j(r5, CoCosSdkConfigData.class);     // Catch: Exception -> L8
        com.yy.base.logger.m.l(com.yy.appbase.extensions.b.a(this), "parse CoCosSdkConfig success: " + this.configData, new Object[0]);     // Catch: Exception -> L8
        CoCosSdkConfigData r6 = this.configData;     // Catch: Exception -> L8
        if (r6 == null) goto L14;
        com.yy.base.utils.d1.u("key_game_fix_file_hash_conflict", r6.getFixFileHashConflict());     // Catch: Exception -> L8
        return;
    L14:
        return;
    L8:
        e = move-exception;
        com.yy.base.logger.m.c(com.yy.appbase.extensions.b.a(this), "parse CoCosSdkConfig failed!", e, new Object[0]);
        return;
    }

    public final void setConfigData(@Nullable CoCosSdkConfigData r1) {
        this.configData = r1;
    }
}
