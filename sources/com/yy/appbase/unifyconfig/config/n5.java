package com.yy.appbase.unifyconfig.config;

import com.yy.appbase.unifyconfig.BssCode;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class n5 extends a {

    @NotNull
    private final String a;

    public n5() {
        this.a = "HiidoEventFilter";
    }

    @NotNull
    public final String a(@Nullable String r2, @Nullable String r3) {
        return r2 + '_' + r3;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.HIIDO_EVENT_FILTER;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r10) {
        if (r10 != null) goto L16;
        return;
    L16:
        this.mKeyAndValues.clear();     // Catch: Exception -> L13
        JSONObject r11 = com.yy.base.utils.json.a.f(r10);     // Catch: Exception -> L13
        Iterator<String> r1 = r11.keys();     // Catch: Exception -> L13
    L6:
        if (r1.hasNext() == false) goto L24;
        String r2 = r1.next();     // Catch: Exception -> L13
        JSONArray r3 = r11.optJSONArray(r2);     // Catch: Exception -> L13
        if (r3 == null) goto L6;
        int r4 = r3.length();     // Catch: Exception -> L13
        int r5 = 0;
    L10:
        if (r5 >= r4) goto L6;
        String r6 = r2 + '_' + r3.optString(r5);     // Catch: Exception -> L13
        HashMap<String, Object> r7 = this.mKeyAndValues;     // Catch: Exception -> L13
        Intrinsics.checkNotNullExpressionValue(r7, "mKeyAndValues");     // Catch: Exception -> L13
        r7.put(r6, Boolean.TRUE);     // Catch: Exception -> L13
        r5 = r5 + 1;
        goto L10
    L24:
        return;
    L13:
        e = move-exception;
        com.yy.base.logger.m.c(this.a, "parseConfig error", e, new Object[0]);
    }
}
