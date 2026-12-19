package com.yy.appbase.unifyconfig.config;

import com.yy.appbase.unifyconfig.BssCode;
import com.yy.base.utils.DontProguardClass;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class RechargeRiskTipsConfig extends com.yy.appbase.unifyconfig.config.a {

    @NotNull
    public static final a b = null;

    @Nullable
    private Map<String, Tips> a;

    @DontProguardClass
    public static final class Tips {

        @NotNull
        private String text;

        @NotNull
        private String warning;

        public Tips() {
            this.text = "";
            this.warning = "";
        }

        @NotNull
        public final String getText() {
            return this.text;
        }

        @NotNull
        public final String getWarning() {
            return this.warning;
        }

        public final void setText(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            this.text = r2;
        }

        public final void setWarning(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            this.warning = r2;
        }
    }

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        b = new a(null);
    }

    public RechargeRiskTipsConfig() {
    }

    @Nullable
    public final String a(int r2) {
        Map<String, Tips> r0 = this.a;
        Intrinsics.e(r0);
        Tips r3 = r0.get(String.valueOf(r2));
        if (r3 != null) goto L7;
        return null;
    L7:
        return r3.getText();
    }

    @Nullable
    public final String b(int r2) {
        Map<String, Tips> r0 = this.a;
        Intrinsics.e(r0);
        Tips r3 = r0.get(String.valueOf(r2));
        if (r3 != null) goto L7;
        return null;
    L7:
        return r3.getWarning();
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.RECHARGE_RISK_TIPS;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r11) {
        JSONObject r1 = com.yy.base.utils.json.a.f(r11);     // Catch: Throwable -> L16
        JSONArray r2 = r1.names();     // Catch: Throwable -> L16
        if (r2 == null) goto L6;
        Integer r3 = Integer.valueOf(r2.length());     // Catch: Throwable -> L16
    L7:
        Intrinsics.e(r3);     // Catch: Throwable -> L16
        if (r3.intValue() > 0) goto L10;
        return;
    L10:
        if (this.a != null) goto L12;
        this.a = new LinkedHashMap();     // Catch: Throwable -> L16
    L12:
        int r4 = r2.length();     // Catch: Throwable -> L16
        int r5 = 0;
    L13:
        if (r5 >= r4) goto L22;
        String r6 = r2.optString(r5);     // Catch: Throwable -> L16
        String r7 = r1.optString(r6);     // Catch: Throwable -> L16
        Map<String, Tips> r8 = this.a;     // Catch: Throwable -> L16
        Intrinsics.e(r8);     // Catch: Throwable -> L16
        Intrinsics.checkNotNullExpressionValue(r6, "key");     // Catch: Throwable -> L16
        Object r9 = new com.google.gson.e().l(r7, Tips.class);     // Catch: Throwable -> L16
        Intrinsics.checkNotNullExpressionValue(r9, "Gson().fromJson(valueJson, Tips::class.java)");     // Catch: Throwable -> L16
        r8.put(r6, (Tips) r9);     // Catch: Throwable -> L16
        r5 = r5 + 1;
        goto L13
    L22:
        return;
    L6:
        r3 = null;
    L16:
        com.yy.base.logger.m.l("RechargeRiskTipsConfig", "parseConfig error:" + r11, new Object[0]);
    }
}
