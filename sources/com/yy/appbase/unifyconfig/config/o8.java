package com.yy.appbase.unifyconfig.config;

import com.yy.appbase.unifyconfig.BssCode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class o8 extends a {

    @NotNull
    private String a;

    public o8() {
        this.a = "{}";
    }

    @NotNull
    public final String a() {
        return this.a;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.PK_GAME_TOOLS;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r1) {
        if (r1 != null) goto L4;
        r1 = "{}";
    L4:
        this.a = r1;
    }
}
