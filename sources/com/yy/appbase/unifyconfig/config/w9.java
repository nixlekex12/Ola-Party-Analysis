package com.yy.appbase.unifyconfig.config;

import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.unifyconfig.BssCode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class w9 extends a {

    @Nullable
    private x9 a;

    public w9() {
    }

    @Nullable
    public final x9 a() {
        return this.a;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.RANDOM_AVATAR_LIST;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r4) {
        if (CommonExtensionsKt.k(r4) == false) goto L11;
        this.a = (x9) com.yy.base.utils.json.a.j(r4, x9.class);     // Catch: Exception -> L6
        return;
    L6:
        e = move-exception;
        com.yy.base.logger.m.c("RandomAvatarConfig", "parseConfig error", e, new Object[0]);
        return;
    }
}
