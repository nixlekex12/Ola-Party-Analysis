package com.yy.appbase.unifyconfig.config;

import com.yy.appbase.unifyconfig.BssCode;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class f6 extends a {
    private volatile int a;

    public f6() {
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.IM_BOTTOM_RECOMMEND_CONFIG;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        String r3 = com.yy.base.utils.json.a.c(r2, "show_when_session_less_than");
        Intrinsics.checkNotNullExpressionValue(r3, "getValueFromKey(configs,…_when_session_less_than\")");
        Integer r4 = kotlin.text.h.n(r3);
        if (r4 == null) goto L7;
        int r5 = r4.intValue();
    L8:
        this.a = r5;
        return;
    L7:
        r5 = 0;
        goto L8
    }
}
