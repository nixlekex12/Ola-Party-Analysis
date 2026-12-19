package com.yy.appbase.unifyconfig.config;

import com.yy.appbase.unifyconfig.BssCode;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class r3 extends a {
    private s3 a;

    public r3() {
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.END_PAGE_CONFIG;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r5) {
        com.yy.base.logger.m.l("EndPageConfig", "configs %s", new Object[]{r5});
        if (r5 == null) goto L11;
        Object r6 = com.yy.base.utils.json.a.j(r5, s3.class);     // Catch: Exception -> L6
        Intrinsics.checkNotNullExpressionValue(r6, "parseJsonObject(it, EndPageConfigData::class.java)");     // Catch: Exception -> L6
        this.a = (s3) r6;     // Catch: Exception -> L6
        return;
    L6:
        e = move-exception;
        com.yy.base.logger.m.d("EndPageConfig", "parseConfig exception, msg:" + e.getMessage(), new Object[0]);
        return;
    }
}
