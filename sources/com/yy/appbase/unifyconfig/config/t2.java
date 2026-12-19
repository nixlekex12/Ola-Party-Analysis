package com.yy.appbase.unifyconfig.config;

import com.yy.appbase.unifyconfig.BssCode;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class t2 extends a {

    @NotNull
    private String a;

    @NotNull
    private String b;

    @NotNull
    private String c;

    public t2() {
        this.a = "";
        this.b = "";
        this.c = "";
    }

    @NotNull
    public final String a() {
        return this.a;
    }

    @NotNull
    public final String b() {
        return this.c;
    }

    @NotNull
    public final String c() {
        return this.b;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.CRAWLER_GROUP_THEME_DEFAULT;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r4) {
        if (r4 == null) goto L11;
        JSONObject r5 = com.yy.base.utils.json.a.f(r4);     // Catch: Exception -> L6
        String r1 = r5.optString("bg", "");     // Catch: Exception -> L6
        Intrinsics.checkNotNullExpressionValue(r1, "json.optString(\"bg\", \"\")");     // Catch: Exception -> L6
        this.a = r1;     // Catch: Exception -> L6
        String r2 = r5.optString("top_bg", "");     // Catch: Exception -> L6
        Intrinsics.checkNotNullExpressionValue(r2, "json.optString(\"top_bg\", \"\")");     // Catch: Exception -> L6
        this.b = r2;     // Catch: Exception -> L6
        String r6 = r5.optString("bottom_bg", "");     // Catch: Exception -> L6
        Intrinsics.checkNotNullExpressionValue(r6, "json.optString(\"bottom_bg\", \"\")");     // Catch: Exception -> L6
        this.c = r6;     // Catch: Exception -> L6
        return;
    L6:
        e = move-exception;
        com.yy.base.logger.m.e("CrawlerGroupThemeConfig", e);
        return;
    }
}
