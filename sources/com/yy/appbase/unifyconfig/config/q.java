package com.yy.appbase.unifyconfig.config;

import com.yy.appbase.unifyconfig.BssCode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class q extends a {

    @NotNull
    private r a;

    public q() {
        this.a = new r();
    }

    @NotNull
    public final r a() {
        return this.a;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.APP_OPEN_AD;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r5) {
        if (r5 != null) goto L5;
    L8:
        boolean r2 = true;
    L9:
        if (r2 == true) goto L20;
        r r3 = (r) com.yy.base.utils.json.a.j(r5, r.class);     // Catch: Exception -> L15
        if (r3 != null) goto L13;
        r3 = new r();     // Catch: Exception -> L15
    L13:
        this.a = r3;     // Catch: Exception -> L15
        com.yy.base.logger.m.l("AppOpenAdConfig", "config = " + r5, new Object[0]);     // Catch: Exception -> L15
        return;
    L15:
        e = move-exception;
        com.yy.base.logger.m.d("AppOpenAdConfig", "parseConfig error, " + e.getMessage(), new Object[0]);
        return;
    L20:
        return;
    L5:
        if (kotlin.text.h.C(r5) == true) goto L8;
        r2 = false;
        goto L9
    }
}
