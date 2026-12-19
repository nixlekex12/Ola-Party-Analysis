package com.yy.appbase.unifyconfig.config;

import com.yy.appbase.unifyconfig.BssCode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class q5 extends a {

    @NotNull
    private volatile String a;

    @NotNull
    private JSONObject b;

    public q5() {
        this.a = "{}";
        this.b = new JSONObject();
    }

    @NotNull
    public final String a() {
        return this.a;
    }

    @NotNull
    public final JSONObject b() {
        return this.b;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.HOME_CONFIG;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r4) {
        if (r4 != null) goto L4;
        String r0 = "{}";
    L5:
        this.a = r0;
        this.b = new JSONObject(this.a);     // Catch: Exception -> L8
        return;
    L8:
        e = move-exception;
        com.yy.base.logger.m.c("HomeConfigBoss", "e %s", e, new Object[]{r4});
        return;
    L4:
        r0 = r4;
        goto L5
    }
}
