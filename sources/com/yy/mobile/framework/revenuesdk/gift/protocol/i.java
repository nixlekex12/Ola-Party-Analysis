package com.yy.mobile.framework.revenuesdk.gift.protocol;

import android.os.SystemClock;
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
public final class i {

    @NotNull
    public static final a p = null;

    @Nullable
    private final String a;
    private final boolean b;
    private int c;

    @NotNull
    private String d;
    private long e;
    private int f;
    private int g;

    @NotNull
    private String h;
    private int i;
    private int j;
    private int k;

    @NotNull
    private String l;

    @NotNull
    private String m;

    @NotNull
    private final List<com.yy.mobile.framework.revenuesdk.gift.bean.f> n;

    @NotNull
    private final List<com.yy.mobile.framework.revenuesdk.gift.bean.f> o;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        p = new a(null);
    }

    public i(@Nullable String r2, boolean r3) {
        this.a = r2;
        this.b = r3;
        this.d = "";
        this.h = "";
        this.i = 1;
        this.l = "";
        this.m = "";
        ArrayList r4 = new ArrayList();
        this.n = r4;
        this.o = r4;
        e(r2);
    }

    public /* synthetic */ i(String r1, boolean r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = false;
    L5:
        this(r1, r2);
    }

    private final void d(JSONArray r8) {
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.b("Revenue.GetPropsDetailResponse", "opt propsList start: " + r8.length() + " gifts");
        int r0 = r8.length();
        int r3 = 0;
    L3:
        if (r3 >= r0) goto L12;
        JSONObject r4 = r8.optJSONObject(r3);     // Catch: JSONException -> L9
        if (r4 == null) goto L11;
        this.n.add(new com.yy.mobile.framework.revenuesdk.gift.bean.f(r4));     // Catch: JSONException -> L9
    L11:
        r3 = r3 + 1;
    L9:
        e = move-exception;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.i("Revenue.GetPropsDetailResponse", "parse gift exception", new Object[]{e});
        goto L11
    }

    @NotNull
    public final String a() {
        return this.h;
    }

    @NotNull
    public final List<com.yy.mobile.framework.revenuesdk.gift.bean.f> b() {
        return this.o;
    }

    public final int c() {
        return this.g;
    }

    public void e(@Nullable String r11) {
        if (r11 != null) goto L46;
    L10:
        boolean r4 = true;
    L11:
        if (r4 == false) goto L14;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.h("Revenue.GetPropsDetailResponse", "parserResponse jsonMsg is empty");     // Catch: JSONException -> L8
        return;
    L14:
        JSONObject r5 = new JSONObject(r11);     // Catch: JSONException -> L8
        this.c = r5.optInt("cmd", this.c);     // Catch: JSONException -> L8
        String r12 = r5.optString("seq", this.d);     // Catch: JSONException -> L8
        Intrinsics.checkNotNullExpressionValue(r12, "jsonObject.optString(\"seq\", seq)");     // Catch: JSONException -> L8
        this.d = r12;     // Catch: JSONException -> L8
        this.e = r5.optLong("uid", this.e);     // Catch: JSONException -> L8
        this.f = r5.optInt("appId", this.f);     // Catch: JSONException -> L8
        this.g = r5.optInt("result", this.g);     // Catch: JSONException -> L8
        String r13 = r5.optString(CrashHianalyticsData.MESSAGE, this.h);     // Catch: JSONException -> L8
        Intrinsics.checkNotNullExpressionValue(r13, "jsonObject.optString(\"message\", message)");     // Catch: JSONException -> L8
        this.h = r13;     // Catch: JSONException -> L8
        this.i = r5.optInt("compress", this.i);     // Catch: JSONException -> L8
        this.j = r5.optInt("usedChannel", this.j);     // Catch: JSONException -> L8
        this.k = r5.optInt("liveCategoryId", this.k);     // Catch: JSONException -> L8
        String r14 = r5.optString("countryCode", this.l);     // Catch: JSONException -> L8
        Intrinsics.checkNotNullExpressionValue(r14, "jsonObject.optString(\"countryCode\", countryCode)");     // Catch: JSONException -> L8
        this.l = r14;     // Catch: JSONException -> L8
        String r15 = r5.optString("language", this.m);     // Catch: JSONException -> L8
        Intrinsics.checkNotNullExpressionValue(r15, "jsonObject.optString(\"language\", language)");     // Catch: JSONException -> L8
        this.m = r15;     // Catch: JSONException -> L8
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.c("Revenue.GetPropsDetailResponse", "parserResponse success: result = %d, message = %s, compress = %d", new Object[]{Integer.valueOf(this.g), this.h, Integer.valueOf(this.i)});     // Catch: JSONException -> L8
        JSONArray r16 = null;
        String r6 = r5.optString("compressData", "");     // Catch: JSONException -> L8
        if (this.i != 1) goto L36;
        Intrinsics.checkNotNullExpressionValue(r6, "compressData");     // Catch: JSONException -> L8
        if (r6.length() <= 0) goto L19;
        boolean r0 = true;
    L20:
        if (r0 == false) goto L36;
        long r7 = SystemClock.elapsedRealtime();     // Catch: JSONException -> L8
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.b("Revenue.GetPropsDetailResponse", "parse propsList from compressData start");     // Catch: JSONException -> L8
        JSONArray r8 = new JSONArray(com.yy.mobile.framework.revenuesdk.gift.util.a.b(Base64.decode(r6, 0)));     // Catch: JSONException -> L29 IllegalArgumentException -> L33
    L49:
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.b("Revenue.GetPropsDetailResponse", "parse propsList from compressData success: " + (SystemClock.elapsedRealtime() - r7) + "ms");     // Catch: JSONException -> L25 IllegalArgumentException -> L27
    L32:
        r16 = r8;
        goto L36
    L27:
        IllegalArgumentException e = e;
    L35:
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.i("Revenue.GetPropsDetailResponse", "parse propsList decode exception", new Object[]{e});     // Catch: JSONException -> L8
    L25:
        JSONException e2 = e;
    L31:
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.i("Revenue.GetPropsDetailResponse", "parse propsList json exception", new Object[]{e2});     // Catch: JSONException -> L8
    L33:
        e = move-exception;
        r8 = null;
        e = e;
    L29:
        e = move-exception;
        r8 = null;
        e2 = e;
        goto L31
    L19:
        r0 = false;
    L36:
        if (r16 != null) goto L38;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.b("Revenue.GetPropsDetailResponse", "parse propsList from json");     // Catch: JSONException -> L8
        r16 = r5.optJSONArray("propsList");     // Catch: JSONException -> L8
    L38:
        if (r16 == null) goto L40;
        d(r16);     // Catch: JSONException -> L8
        return;
    L40:
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.h("Revenue.GetPropsDetailResponse", "parse propsList is null");     // Catch: JSONException -> L8
        return;
    L46:
    L8:
        e = move-exception;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.d("Revenue.GetPropsDetailResponse", "parserResponse error", e);
        if (this.b == false) goto L51;
        throw e;
    L51:
        return;
    L5:
        if (r11.length() == 0) goto L10;
        r4 = false;
        goto L11
    }
}
