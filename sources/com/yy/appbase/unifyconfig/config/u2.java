package com.yy.appbase.unifyconfig.config;

import com.yy.appbase.unifyconfig.BssCode;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class u2 extends com.yy.appbase.unifyconfig.config.a {

    @NotNull
    public static final a d = null;

    @Nullable
    private String a;

    @NotNull
    private String b;

    @NotNull
    private String c;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        d = new a(null);
    }

    public u2() {
        this.b = "cafe";
        this.c = "";
    }

    @NotNull
    public final String a() {
        return this.c;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.CREATE_CHANNEL_CONFIG;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r5) {
        if (r5 != null) goto L5;
    L8:
        boolean r3 = true;
    L9:
        if (r3 == true) goto L22;
        JSONObject r4 = new JSONObject(r5);     // Catch: Exception -> L17
        this.a = r4.optString("three_party_default_scene_gid");     // Catch: Exception -> L17
        if (r4.has("defaultAutoCreateScene") == false) goto L14;
        String r6 = r4.optString("defaultAutoCreateScene");     // Catch: Exception -> L17
        Intrinsics.checkNotNullExpressionValue(r6, "json.optString(\"defaultAutoCreateScene\")");     // Catch: Exception -> L17
        this.b = r6;     // Catch: Exception -> L17
    L14:
        if (r4.has("defaultSoloShowScene") == false) goto L23;
        String r7 = r4.optString("defaultSoloShowScene");     // Catch: Exception -> L17
        Intrinsics.checkNotNullExpressionValue(r7, "json.optString(\"defaultSoloShowScene\")");     // Catch: Exception -> L17
        this.c = r7;     // Catch: Exception -> L17
        return;
    L23:
        return;
    L17:
        e = move-exception;
        com.yy.base.logger.m.d("CreateChannelConfig", "parseConfig error, " + e.getMessage(), new Object[0]);
        return;
    L22:
        return;
    L5:
        if (kotlin.text.h.C(r5) == true) goto L8;
        r3 = false;
        goto L9
    }
}
