package com.yy.appbase.unifyconfig.config;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.unifyconfig.BssCode;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class h0 extends a {
    private boolean a;

    @NotNull
    private String b;

    public h0() {
        this.b = "";
    }

    public final boolean a() {
        return this.a;
    }

    @NotNull
    public final String b() {
        return this.b;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.BACKFLOW_ENTRANCE_CONFIG;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r3) {
        if (r3 == null) goto L10;
        JSONObject r4 = com.yy.base.utils.json.a.f(r3);     // Catch: Exception -> L5
        this.a = r4.optBoolean("entrance_switch", false);     // Catch: Exception -> L5
        String r5 = r4.optString(RemoteMessageConst.Notification.ICON);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r5, "json.optString(\"icon\")");     // Catch: Exception -> L5
        this.b = r5;     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        com.yy.base.logger.m.e("BackflowEntranceConfig", e);
        return;
    }
}
