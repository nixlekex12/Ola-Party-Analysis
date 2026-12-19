package com.yy.mobile.framework.revenuesdk.gift.protocol;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class d {

    @NotNull
    private static final a f = null;

    @Nullable
    private final String a;
    private int b;

    @NotNull
    private String c;

    @NotNull
    private final List<com.yy.mobile.framework.revenuesdk.gift.callbackresult.a.C2665a> d;

    @NotNull
    private String e;

    @Metadata
    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        f = new a(null);
    }

    public d(@Nullable String r3) {
        this.a = r3;
        this.c = "";
        this.d = new ArrayList();
        this.e = "";
        f(r3);
    }

    @NotNull
    public final com.yy.mobile.framework.revenuesdk.gift.callbackresult.a a() {
        return new com.yy.mobile.framework.revenuesdk.gift.callbackresult.a(this.b, this.c, this.d);
    }

    @NotNull
    public final String b() {
        return this.c;
    }

    public final int c() {
        return this.b;
    }

    @NotNull
    public final String d() {
        return this.e;
    }

    public final boolean e() {
        if (this.b == 1) goto L7;
        return false;
    L7:
        return true;
    }

    public void f(@Nullable String r12) {
        if (r12 != null) goto L5;
    L8:
        boolean r2 = true;
    L10:
        if (r2 == false) goto L25;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.h("GetClientChannelMappingResponse", "parserResponse fail: jsonMsg is null or empty!");
        return;
    L25:
        JSONObject r3 = new JSONObject(r12);     // Catch: JSONException -> L22
        this.b = r3.optInt("result", this.b);     // Catch: JSONException -> L22
        String r13 = r3.optString(CrashHianalyticsData.MESSAGE, this.c);     // Catch: JSONException -> L22
        Intrinsics.checkNotNullExpressionValue(r13, "jsonObj.optString(\"message\", message)");     // Catch: JSONException -> L22
        this.c = r13;     // Catch: JSONException -> L22
        String r14 = r3.optString("seq", this.e);     // Catch: JSONException -> L22
        Intrinsics.checkNotNullExpressionValue(r14, "jsonObj.optString(\"seq\", seq)");     // Catch: JSONException -> L22
        this.e = r14;     // Catch: JSONException -> L22
        this.d.clear();     // Catch: JSONException -> L22
        JSONArray r15 = r3.optJSONArray("mappingInfos");     // Catch: JSONException -> L22
        if (r15 == null) goto L30;
        int r4 = r15.length();     // Catch: JSONException -> L22
        int r5 = 0;
    L16:
        if (r5 >= r4) goto L31;
        JSONObject r6 = r15.optJSONObject(r5);     // Catch: JSONException -> L22
        if (r6 == null) goto L21;
        List<com.yy.mobile.framework.revenuesdk.gift.callbackresult.a.C2665a> r7 = this.d;     // Catch: JSONException -> L22
        String r8 = r6.optString("pluginId", "");     // Catch: JSONException -> L22
        Intrinsics.checkNotNullExpressionValue(r8, "mappingInfoJson.optString(\"pluginId\", \"\")");     // Catch: JSONException -> L22
        String r9 = r6.optString("sceneId", "");     // Catch: JSONException -> L22
        Intrinsics.checkNotNullExpressionValue(r9, "mappingInfoJson.optString(\"sceneId\", \"\")");     // Catch: JSONException -> L22
        r7.add(new com.yy.mobile.framework.revenuesdk.gift.callbackresult.a.C2665a(r8, r9, r6.optInt("channelType", 0)));     // Catch: JSONException -> L22
    L21:
        r5 = r5 + 1;
        goto L16
    L31:
        return;
    L30:
        return;
    L22:
        e = move-exception;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.d("GetClientChannelMappingResponse", "parserResponse fail", e);
        return;
    L5:
        if (r12.length() == 0) goto L8;
        r2 = false;
        goto L10
    }
}
