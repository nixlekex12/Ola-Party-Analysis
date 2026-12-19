package com.yy.appbase.unifyconfig.config;

import com.yy.appbase.unifyconfig.BssCode;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class p extends a {
    private int a;
    private boolean b;

    @Nullable
    private JSONArray c;

    public p() {
    }

    public final int a() {
        return this.a;
    }

    public final boolean b() {
        return this.b;
    }

    public final boolean c(@NotNull String r6) {
        Intrinsics.checkNotNullParameter(r6, "country");
        JSONArray r0 = this.c;
        if (r0 != null) goto L5;
        return false;
    L5:
        Intrinsics.e(r0);
        int r1 = r0.length();
        int r2 = 0;
    L6:
        if (r2 >= r1) goto L11;
        JSONArray r3 = this.c;
        Intrinsics.e(r3);
        if (kotlin.text.h.z(r3.getString(r2), r6, true) == true) goto L9;
        r2 = r2 + 1;
        goto L6
    L9:
        return true;
    L11:
        return false;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.APP_LIST_READ_REMIND_CONFIG;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r5) {
        com.yy.base.logger.m.l("AppListReadRemindConfig", "config " + r5, new Object[0]);
        if (r5 == null) goto L11;
        JSONObject r0 = new JSONObject(r5);     // Catch: Exception -> L6
        this.b = r0.optBoolean("switch", false);     // Catch: Exception -> L6
        this.a = r0.optInt("show_interval", 0);     // Catch: Exception -> L6
        this.c = r0.optJSONArray("country");     // Catch: Exception -> L6
        return;
    L6:
        e = move-exception;
        com.yy.base.logger.m.e("AppListReadRemindConfig", e);
        return;
    }
}
