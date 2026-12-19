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
public final class g {

    @NotNull
    public static final a t = null;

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

    @NotNull
    private String i;
    private int j;

    @NotNull
    private String k;
    private int l;
    private int m;
    private int n;

    @NotNull
    private String o;

    @NotNull
    private String p;

    @NotNull
    private String q;

    @NotNull
    private final List<com.yy.mobile.framework.revenuesdk.gift.bean.f> r;

    @NotNull
    private final List<com.yy.mobile.framework.revenuesdk.gift.bean.f> s;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        t = new a(null);
    }

    public g(@Nullable String r2, boolean r3) {
        this.a = r2;
        this.b = r3;
        this.d = "";
        this.h = "";
        this.i = "";
        this.k = "";
        this.l = 1;
        this.o = "";
        this.p = "";
        this.q = "";
        ArrayList r4 = new ArrayList();
        this.r = r4;
        this.s = r4;
        r(r2);
    }

    public /* synthetic */ g(String r1, boolean r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = false;
    L5:
        this(r1, r2);
    }

    private final void q(JSONArray r8) {
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.b("Revenue.GetPropsByAppIdResponse", "opt propsList start: " + r8.length() + " gifts");
        int r0 = r8.length();
        int r3 = 0;
    L3:
        if (r3 >= r0) goto L12;
        JSONObject r4 = r8.optJSONObject(r3);     // Catch: JSONException -> L9
        if (r4 == null) goto L11;
        this.r.add(new com.yy.mobile.framework.revenuesdk.gift.bean.f(r4));     // Catch: JSONException -> L9
    L11:
        r3 = r3 + 1;
    L9:
        e = move-exception;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.i("Revenue.GetPropsByAppIdResponse", "parse gift exception", new Object[]{e});
        goto L11
    }

    public final int a() {
        return this.f;
    }

    public final int b() {
        return this.c;
    }

    public final int c() {
        return this.l;
    }

    @NotNull
    public final String d() {
        return this.p;
    }

    @NotNull
    public final String e() {
        return this.o;
    }

    @NotNull
    public final String f() {
        return this.q;
    }

    public final int g() {
        return this.n;
    }

    @NotNull
    public final String h() {
        return this.k;
    }

    @NotNull
    public final String i() {
        return this.h;
    }

    @NotNull
    public final List<com.yy.mobile.framework.revenuesdk.gift.bean.f> j() {
        return this.s;
    }

    public final int k() {
        return this.g;
    }

    @NotNull
    public final String l() {
        return this.d;
    }

    public final int m() {
        return this.j;
    }

    public final long n() {
        return this.e;
    }

    @NotNull
    public final String o() {
        return this.i;
    }

    public final int p() {
        return this.m;
    }

    public void r(@Nullable String r11) {
        if (r11 != null) goto L46;
    L10:
        boolean r4 = true;
    L11:
        if (r4 == false) goto L14;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.h("Revenue.GetPropsByAppIdResponse", "parserResponse jsonMsg is empty");     // Catch: JSONException -> L8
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
        String r14 = r5.optString("urlPrefix", this.i);     // Catch: JSONException -> L8
        Intrinsics.checkNotNullExpressionValue(r14, "jsonObject.optString(\"urlPrefix\", urlPrefix)");     // Catch: JSONException -> L8
        this.i = r14;     // Catch: JSONException -> L8
        this.j = r5.optInt("specialList", this.j);     // Catch: JSONException -> L8
        String r15 = r5.optString("md5Version", this.k);     // Catch: JSONException -> L8
        Intrinsics.checkNotNullExpressionValue(r15, "jsonObject.optString(MD5_VERSION, md5Version)");     // Catch: JSONException -> L8
        this.k = r15;     // Catch: JSONException -> L8
        this.l = r5.optInt("compress", this.l);     // Catch: JSONException -> L8
        this.m = r5.optInt("usedChannel", this.m);     // Catch: JSONException -> L8
        this.n = r5.optInt("liveCategoryId", this.n);     // Catch: JSONException -> L8
        String r16 = r5.optString("expand", this.o);     // Catch: JSONException -> L8
        Intrinsics.checkNotNullExpressionValue(r16, "jsonObject.optString(\"expand\", expand)");     // Catch: JSONException -> L8
        this.o = r16;     // Catch: JSONException -> L8
        String r17 = r5.optString("countryCode", this.p);     // Catch: JSONException -> L8
        Intrinsics.checkNotNullExpressionValue(r17, "jsonObject.optString(\"countryCode\", countryCode)");     // Catch: JSONException -> L8
        this.p = r17;     // Catch: JSONException -> L8
        String r18 = r5.optString("language", this.q);     // Catch: JSONException -> L8
        Intrinsics.checkNotNullExpressionValue(r18, "jsonObject.optString(\"language\", language)");     // Catch: JSONException -> L8
        this.q = r18;     // Catch: JSONException -> L8
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.c("Revenue.GetPropsByAppIdResponse", "parserResponse success: result = %d, message = %s, urlPrefix = %s, md5Version = %s, compress = %d", new Object[]{Integer.valueOf(this.g), this.h, this.i, this.k, Integer.valueOf(this.l)});     // Catch: JSONException -> L8
        JSONArray r19 = null;
        String r6 = r5.optString("compressData", "");     // Catch: JSONException -> L8
        if (this.l != 1) goto L36;
        Intrinsics.checkNotNullExpressionValue(r6, "compressData");     // Catch: JSONException -> L8
        if (r6.length() <= 0) goto L19;
        boolean r0 = true;
    L20:
        if (r0 == false) goto L36;
        long r7 = SystemClock.elapsedRealtime();     // Catch: JSONException -> L8
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.b("Revenue.GetPropsByAppIdResponse", "parse propsList from compressData start");     // Catch: JSONException -> L8
        JSONArray r8 = new JSONArray(com.yy.mobile.framework.revenuesdk.gift.util.a.b(Base64.decode(r6, 0)));     // Catch: JSONException -> L29 IllegalArgumentException -> L33
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.b("Revenue.GetPropsByAppIdResponse", "parse propsList from compressData success: " + (SystemClock.elapsedRealtime() - r7) + "ms");     // Catch: JSONException -> L25 IllegalArgumentException -> L27
    L32:
        r19 = r8;
        goto L36
    L27:
        IllegalArgumentException e = e;
    L35:
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.i("Revenue.GetPropsByAppIdResponse", "parse propsList decode exception", new Object[]{e});     // Catch: JSONException -> L8
    L25:
        JSONException e2 = e;
    L31:
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.i("Revenue.GetPropsByAppIdResponse", "parse propsList json exception", new Object[]{e2});     // Catch: JSONException -> L8
        goto L32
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
        if (r19 != null) goto L38;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.b("Revenue.GetPropsByAppIdResponse", "parse propsList from json");     // Catch: JSONException -> L8
        r19 = r5.optJSONArray("propsList");     // Catch: JSONException -> L8
    L38:
        if (r19 == null) goto L40;
        q(r19);     // Catch: JSONException -> L8
        return;
    L40:
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.h("Revenue.GetPropsByAppIdResponse", "parse propsList is null");     // Catch: JSONException -> L8
        return;
    L46:
    L8:
        e = move-exception;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.d("Revenue.GetPropsByAppIdResponse", "parserResponse error", e);
        if (this.b == false) goto L51;
        throw e;
    L51:
        return;
    L5:
        if (r11.length() == 0) goto L10;
        r4 = false;
        goto L11
    }

    public final void s(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.k = r2;
    }
}
