package com.yy.appbase.unifyconfig.config;

import com.yy.appbase.unifyconfig.BssCode;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class e7 extends a {

    @NotNull
    private final String a;

    @NotNull
    private f7 b;

    public e7() {
        this.a = "LogOptimizationConfigData";
        this.b = new f7(false, 0, 0, 7, null);
    }

    @NotNull
    public final f7 a() {
        return this.b;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.LOG_OPTIMIZATION_CONFIG;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r4) {
        if (r4 != null) goto L9;
        return;
    L9:
        Object r5 = com.yy.base.utils.json.a.j(r4, f7.class);     // Catch: Exception -> L6
        Intrinsics.checkNotNullExpressionValue(r5, "parseJsonObject(configs,…mizationData::class.java)");     // Catch: Exception -> L6
        this.b = (f7) r5;     // Catch: Exception -> L6
        return;
    L6:
        e = move-exception;
        com.yy.base.logger.m.d(this.a, "parse log optimization error: " + e, new Object[0]);
    }
}
