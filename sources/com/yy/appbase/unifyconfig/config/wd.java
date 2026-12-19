package com.yy.appbase.unifyconfig.config;

import android.graphics.Color;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.unifyconfig.BssCode;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class wd extends a {

    @NotNull
    private final String a;
    private boolean b;

    @NotNull
    private String c;

    @NotNull
    private String d;

    @NotNull
    private String e;

    @NotNull
    private String f;

    public wd() {
        this.a = "WelfareEntranceConfig";
        this.c = "";
        this.d = "";
        this.e = "";
        this.f = "";
    }

    public final int a() {
        return Color.parseColor(this.f);
    L4:
        return -1;
    }

    @NotNull
    public final String b() {
        return this.c;
    }

    @NotNull
    public final String c() {
        return this.d;
    }

    public final int d() {
        return Color.parseColor(this.e);
    L4:
        return -1;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.WELFARE_CENTER_CONFIG;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r3) {
        if (r3 == null) goto L10;
        JSONObject r4 = com.yy.base.utils.json.a.f(r3);     // Catch: Exception -> L5
        this.b = r4.optBoolean("entrance_switch", false);     // Catch: Exception -> L5
        String r0 = r4.optString(RemoteMessageConst.Notification.ICON);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r0, "json.optString(\"icon\")");     // Catch: Exception -> L5
        this.c = r0;     // Catch: Exception -> L5
        String r1 = r4.optString("text");     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "json.optString(\"text\")");     // Catch: Exception -> L5
        this.d = r1;     // Catch: Exception -> L5
        String r2 = r4.optString("textColor");     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r2, "json.optString(\"textColor\")");     // Catch: Exception -> L5
        this.e = r2;     // Catch: Exception -> L5
        String r5 = r4.optString("background");     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r5, "json.optString(\"background\")");     // Catch: Exception -> L5
        this.f = r5;     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        com.yy.base.logger.m.e(this.a, e);
        return;
    }
}
