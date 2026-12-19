package com.yy.appbase.unifyconfig.config;

import com.yy.appbase.unifyconfig.BssCode;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class n extends a {
    private o a;

    public n() {
    }

    @Nullable
    public final o a() {
        o r0 = this.a;
        if (r0 == null) goto L7;
        if (r0 != null) goto L8;
        Intrinsics.x("anchorLevelData");
        goto L7
    L8:
        return r0;
    L7:
        return null;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.ANCHOR_LEVEL;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r4) {
        Object r5 = com.yy.base.utils.json.a.j(r4, o.class);     // Catch: Exception -> L4
        Intrinsics.checkNotNullExpressionValue(r5, "parseJsonObject(configs,…horLevelData::class.java)");     // Catch: Exception -> L4
        this.a = (o) r5;     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        com.yy.base.logger.m.d(com.yy.appbase.extensions.b.a(this), "parseConfig exception, msg:" + e.getMessage(), new Object[0]);
    }
}
