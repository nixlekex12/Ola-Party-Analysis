package com.yy.appbase.unifyconfig.config;

import com.yy.appbase.unifyconfig.BssCode;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class s5 extends a {
    private t5 a;

    public s5() {
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.HOME_SCROLL_TOP;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r3) {
        if (r3 == null) goto L10;
        Object r4 = com.yy.base.utils.json.a.j(r3, t5.class);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r4, "parseJsonObject(it, HomeScrollTopData::class.java)");     // Catch: Exception -> L5
        this.a = (t5) r4;     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        com.yy.base.logger.m.d("HomeScrollTopConfig", "parseConfig exception, msg:" + e.getMessage(), new Object[0]);
        return;
    }
}
