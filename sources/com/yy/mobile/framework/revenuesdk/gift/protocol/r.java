package com.yy.mobile.framework.revenuesdk.gift.protocol;

import android.util.Base64;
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
public final class r {

    @NotNull
    private static final a f = null;

    @Nullable
    private final String a;
    private int b;

    @NotNull
    private String c;

    @NotNull
    private String d;

    @NotNull
    private final List<com.yy.mobile.framework.revenuesdk.gift.callbackresult.i.a> e;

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

    public r(@Nullable String r2) {
        this.a = r2;
        this.c = "";
        this.d = "";
        this.e = new ArrayList();
        f(r2);
    }

    @NotNull
    public final com.yy.mobile.framework.revenuesdk.gift.callbackresult.i a() {
        return new com.yy.mobile.framework.revenuesdk.gift.callbackresult.i(this.b, this.c, this.e);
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
        return this.d;
    }

    public final boolean e() {
        if (this.b == 1) goto L7;
        return false;
    L7:
        return true;
    }

    public void f(@Nullable String r10) {
        int r1 = 0;
        if (r10 != null) goto L5;
    L8:
        boolean r3 = true;
    L10:
        if (r3 == false) goto L43;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.h("PropsDynamicResourceResponse", "parserResponse fail: jsonMsg is null or empty!");
        return;
    L43:
        JSONObject r4 = new JSONObject(r10);     // Catch: JSONException -> L40
        this.b = r4.optInt("result", this.b);     // Catch: JSONException -> L40
        String r11 = r4.optString(CrashHianalyticsData.MESSAGE, this.c);     // Catch: JSONException -> L40
        Intrinsics.checkNotNullExpressionValue(r11, "jsonObj.optString(\"message\", message)");     // Catch: JSONException -> L40
        this.c = r11;     // Catch: JSONException -> L40
        String r12 = r4.optString("seq", this.d);     // Catch: JSONException -> L40
        Intrinsics.checkNotNullExpressionValue(r12, "jsonObj.optString(\"seq\", seq)");     // Catch: JSONException -> L40
        this.d = r12;     // Catch: JSONException -> L40
        this.e.clear();     // Catch: JSONException -> L40
        JSONArray r13 = null;
        int r5 = r4.optInt("compress");     // Catch: JSONException -> L40
        String r6 = r4.optString("compressData");     // Catch: JSONException -> L40
        if (r5 != 1) goto L26;
        Intrinsics.checkNotNullExpressionValue(r6, "compressData");     // Catch: JSONException -> L40
        if (r6.length() <= 0) goto L18;
        boolean r0 = true;
    L19:
        if (r0 == false) goto L26;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.f("PropsDynamicResourceResponse", "decode from compressData");     // Catch: JSONException -> L22 IllegalArgumentException -> L24
        r13 = new JSONArray(com.yy.mobile.framework.revenuesdk.gift.util.a.b(Base64.decode(r6, 0)));     // Catch: JSONException -> L22 IllegalArgumentException -> L24
        goto L26
    L22:
        e = move-exception;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.i("PropsDynamicResourceResponse", "parse propsResourceList json exception", new Object[]{e});     // Catch: JSONException -> L40
    L24:
        e = move-exception;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.i("PropsDynamicResourceResponse", "parse propsResourceList decode exception", new Object[]{e});     // Catch: JSONException -> L40
        goto L26
    L18:
        r0 = false;
    L26:
        if (r13 != null) goto L28;
        r13 = r4.optJSONArray("propsResourceList");     // Catch: JSONException -> L40
    L28:
        if (r13 == null) goto L50;
        int r2 = r13.length();     // Catch: JSONException -> L40
    L30:
        if (r1 >= r2) goto L51;
        JSONObject r7 = r13.optJSONObject(r1);     // Catch: JSONException -> L40
        if (r7 == null) goto L39;
        List<com.yy.mobile.framework.revenuesdk.gift.callbackresult.i.a> r8 = this.e;     // Catch: JSONException -> L40
        int r9 = r7.optInt("propsId");     // Catch: JSONException -> L40
        JSONObject r14 = r7.optJSONObject("resource");     // Catch: JSONException -> L40
        if (r14 == null) goto L37;
        com.yy.mobile.framework.revenuesdk.gift.callbackresult.i.b r15 = new com.yy.mobile.framework.revenuesdk.gift.callbackresult.i.b(r14.optLong("cornerExpiryTime"));     // Catch: JSONException -> L40
    L38:
        r8.add(new com.yy.mobile.framework.revenuesdk.gift.callbackresult.i.a(r9, r15));     // Catch: JSONException -> L40
        goto L39
    L37:
        r15 = new com.yy.mobile.framework.revenuesdk.gift.callbackresult.i.b(0);     // Catch: JSONException -> L40
    L39:
        r1 = r1 + 1;
        goto L30
    L51:
        return;
    L50:
        return;
    L40:
        e = move-exception;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.d("PropsDynamicResourceResponse", "parserResponse fail", e);
        return;
    L5:
        if (r10.length() == 0) goto L8;
        r3 = false;
        goto L10
    }
}
