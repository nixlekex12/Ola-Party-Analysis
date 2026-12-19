package com.yy.appbase.unifyconfig.config;

import com.yy.appbase.unifyconfig.BssCode;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class q0 extends a {
    private r0 a;

    public q0() {
    }

    @Nullable
    public final r0 a() {
        r0 r0 = this.a;
        if (r0 == null) goto L7;
        if (r0 != null) goto L8;
        Intrinsics.x("bbsShareConfigData");
        goto L7
    L8:
        return r0;
    L7:
        return null;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.BBS_SHARE_CONFIG;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r5) {
        com.yy.base.logger.m.l("BbsShareConfig", "configs %s", new Object[]{r5});
        Object r6 = com.yy.base.utils.json.a.j(r5, r0.class);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r6, "parseJsonObject(configs,…reConfigData::class.java)");     // Catch: Exception -> L5
        this.a = (r0) r6;     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        com.yy.base.logger.m.d("BbsShareConfig", "parseConfig exception, msg:" + e.getMessage(), new Object[0]);
    }
}
