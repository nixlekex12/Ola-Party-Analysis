package com.yy.appbase.unifyconfig.config;

import com.yy.appbase.unifyconfig.BssCode;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class s extends a {

    @NotNull
    private final String a;

    @NotNull
    private t b;

    public s() {
        this.a = "AppPrivacyConfig";
        this.b = new t(0, null, 3, null);
    }

    @NotNull
    public final t a() {
        return this.b;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.APP_POLICY_CONFIG;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r5) {
        com.yy.base.logger.m.l(this.a, "parseConfig: " + r5, new Object[0]);
        if (r5 != null) goto L5;
    L8:
        boolean r0 = true;
    L9:
        if (r0 == false) goto L16;
        return;
    L16:
        Object r6 = com.yy.base.utils.json.a.j(r5, t.class);     // Catch: Exception -> L13
        Intrinsics.checkNotNullExpressionValue(r6, "parseJsonObject(configs,…cyConfigData::class.java)");     // Catch: Exception -> L13
        this.b = (t) r6;     // Catch: Exception -> L13
        return;
    L13:
        e = move-exception;
        com.yy.base.logger.m.d(this.a, "parseConfig error: " + e, new Object[0]);
        return;
    L5:
        if (kotlin.text.h.C(r5) == true) goto L8;
        r0 = false;
        goto L9
    }
}
