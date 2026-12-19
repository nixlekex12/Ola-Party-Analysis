package com.yy.appbase.unifyconfig.config;

import com.yy.appbase.unifyconfig.BssCode;
import com.yy.base.utils.DontProguardClass;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@DontProguardClass
public final class FeedbackConfig extends a {

    @Nullable
    private FeedbackConfigData configData;

    public FeedbackConfig() {
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.FEEDBACK_CONFIG;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r5) {
        com.yy.base.logger.m.l(com.yy.appbase.extensions.b.a(this), "config: " + r5, new Object[0]);
        if (r5 == null) goto L13;
        this.configData = (FeedbackConfigData) com.yy.base.utils.json.a.j(r5, FeedbackConfigData.class);     // Catch: Exception -> L8
        com.yy.base.logger.m.l(com.yy.appbase.extensions.b.a(this), "parse FeedbackConfig success: " + this.configData, new Object[0]);     // Catch: Exception -> L8
        FeedbackConfigData r6 = this.configData;     // Catch: Exception -> L8
        if (r6 == null) goto L14;
        com.yy.base.utils.d1.u("key_feedback_enable_sdk", r6.getEnableSdk());     // Catch: Exception -> L8
        com.yy.base.utils.d1.u("key_feedback_asyncUploadZip", r6.getAsyncUploadZip());     // Catch: Exception -> L8
        com.yy.base.utils.d1.u("key_feedback_allowReduceZip", r6.getAllowReduceZip());     // Catch: Exception -> L8
        return;
    L14:
        return;
    L8:
        e = move-exception;
        com.yy.base.logger.m.c(com.yy.appbase.extensions.b.a(this), "parse FeedbackConfig failed!", e, new Object[0]);
        return;
    }
}
