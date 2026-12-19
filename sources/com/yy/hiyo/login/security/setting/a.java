package com.yy.hiyo.login.security.setting;

import com.yy.appbase.unifyconfig.BssCode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends com.yy.appbase.unifyconfig.config.a {

    @NotNull
    private String a;

    public a() {
        this.a = "";
    }

    @NotNull
    public final String a() {
        return this.a;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.ACCOUNT_SECURITY;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r1) {
        if (r1 != null) goto L4;
        r1 = "";
    L4:
        this.a = r1;
    }
}
