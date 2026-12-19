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
public final class b {

    @NotNull
    public static final a v = null;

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
    private final List<com.yy.mobile.framework.revenuesdk.gift.bean.e> r;

    @NotNull
    private final List<com.yy.mobile.framework.revenuesdk.gift.bean.e> s;

    @NotNull
    private final List<com.yy.mobile.framework.revenuesdk.gift.bean.e> t;

    @NotNull
    private final List<com.yy.mobile.framework.revenuesdk.gift.bean.e> u;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        v = new a(null);
    }

    public b(@Nullable String r2, boolean r3) {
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
        ArrayList r5 = new ArrayList();
        this.t = r5;
        this.u = r5;
        h(r2);
    }

    public /* synthetic */ b(String r1, boolean r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = false;
    L5:
        this(r1, r2);
    }

    private final void f(JSONArray r8) {
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.b("Revenue.GetChannelPropsListResponse", "opt hidePropsList start: " + r8.length() + " gifts");
        int r0 = r8.length();
        int r3 = 0;
    L3:
        if (r3 >= r0) goto L12;
        JSONObject r4 = r8.optJSONObject(r3);     // Catch: JSONException -> L9
        if (r4 == null) goto L11;
        this.t.add(new com.yy.mobile.framework.revenuesdk.gift.bean.e(r4));     // Catch: JSONException -> L9
    L11:
        r3 = r3 + 1;
    L9:
        e = move-exception;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.i("Revenue.GetChannelPropsListResponse", "parse gift exception", new Object[]{e});
        goto L11
    }

    private final void g(JSONArray r8) {
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.b("Revenue.GetChannelPropsListResponse", "opt propsList start: " + r8.length() + " gifts");
        int r0 = r8.length();
        int r3 = 0;
    L3:
        if (r3 >= r0) goto L12;
        JSONObject r4 = r8.optJSONObject(r3);     // Catch: JSONException -> L9
        if (r4 == null) goto L11;
        this.r.add(new com.yy.mobile.framework.revenuesdk.gift.bean.e(r4));     // Catch: JSONException -> L9
    L11:
        r3 = r3 + 1;
    L9:
        e = move-exception;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.i("Revenue.GetChannelPropsListResponse", "parse gift exception", new Object[]{e});
        goto L11
    }

    @NotNull
    public final List<com.yy.mobile.framework.revenuesdk.gift.bean.e> a() {
        return this.u;
    }

    @Nullable
    public final String b() {
        return this.a;
    }

    @NotNull
    public final String c() {
        return this.h;
    }

    @NotNull
    public final List<com.yy.mobile.framework.revenuesdk.gift.bean.e> d() {
        return this.s;
    }

    public final int e() {
        return this.g;
    }

    public void h(@Nullable String r15) {
        if (r15 != null) goto L71;
    L10:
        boolean r6 = true;
    L11:
        if (r6 == false) goto L14;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.h("Revenue.GetChannelPropsListResponse", "parserResponse jsonMsg is empty");     // Catch: JSONException -> L8
        return;
    L14:
        JSONObject r7 = new JSONObject(r15);     // Catch: JSONException -> L8
        this.c = r7.optInt("cmd", this.c);     // Catch: JSONException -> L8
        String r16 = r7.optString("seq", this.d);     // Catch: JSONException -> L8
        Intrinsics.checkNotNullExpressionValue(r16, "jsonObject.optString(\"seq\", seq)");     // Catch: JSONException -> L8
        this.d = r16;     // Catch: JSONException -> L8
        this.e = r7.optLong("uid", this.e);     // Catch: JSONException -> L8
        this.f = r7.optInt("appId", this.f);     // Catch: JSONException -> L8
        this.g = r7.optInt("result", this.g);     // Catch: JSONException -> L8
        String r17 = r7.optString(CrashHianalyticsData.MESSAGE, this.h);     // Catch: JSONException -> L8
        Intrinsics.checkNotNullExpressionValue(r17, "jsonObject.optString(\"message\", message)");     // Catch: JSONException -> L8
        this.h = r17;     // Catch: JSONException -> L8
        String r18 = r7.optString("urlPrefix", this.i);     // Catch: JSONException -> L8
        Intrinsics.checkNotNullExpressionValue(r18, "jsonObject.optString(\"urlPrefix\", urlPrefix)");     // Catch: JSONException -> L8
        this.i = r18;     // Catch: JSONException -> L8
        this.j = r7.optInt("specialList", this.j);     // Catch: JSONException -> L8
        String r19 = r7.optString("md5Version", this.k);     // Catch: JSONException -> L8
        Intrinsics.checkNotNullExpressionValue(r19, "jsonObject.optString(MD5_VERSION, md5Version)");     // Catch: JSONException -> L8
        this.k = r19;     // Catch: JSONException -> L8
        this.l = r7.optInt("compress", this.l);     // Catch: JSONException -> L8
        this.m = r7.optInt("usedChannel", this.m);     // Catch: JSONException -> L8
        this.n = r7.optInt("liveCategoryId", this.n);     // Catch: JSONException -> L8
        String r110 = r7.optString("expand", this.o);     // Catch: JSONException -> L8
        Intrinsics.checkNotNullExpressionValue(r110, "jsonObject.optString(\"expand\", expand)");     // Catch: JSONException -> L8
        this.o = r110;     // Catch: JSONException -> L8
        String r111 = r7.optString("countryCode", this.p);     // Catch: JSONException -> L8
        Intrinsics.checkNotNullExpressionValue(r111, "jsonObject.optString(\"countryCode\", countryCode)");     // Catch: JSONException -> L8
        this.p = r111;     // Catch: JSONException -> L8
        String r112 = r7.optString("language", this.q);     // Catch: JSONException -> L8
        Intrinsics.checkNotNullExpressionValue(r112, "jsonObject.optString(\"language\", language)");     // Catch: JSONException -> L8
        this.q = r112;     // Catch: JSONException -> L8
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.c("Revenue.GetChannelPropsListResponse", "parserResponse success: result = %d, message = %s, urlPrefix = %s, compress = %d", new Object[]{Integer.valueOf(this.g), this.h, this.i, Integer.valueOf(this.l)});     // Catch: JSONException -> L8
        String r113 = r7.optString("compressData", "");     // Catch: JSONException -> L8
        JSONArray r9 = null;
        if (this.l != 1) goto L36;
        Intrinsics.checkNotNullExpressionValue(r113, "compressData");     // Catch: JSONException -> L8
        if (r113.length() <= 0) goto L20;
        boolean r2 = true;
    L21:
        if (r2 == false) goto L36;
        long r10 = SystemClock.elapsedRealtime();     // Catch: JSONException -> L8
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.b("Revenue.GetChannelPropsListResponse", "parse propsList from compressData start");     // Catch: JSONException -> L8
        JSONArray r3 = new JSONArray(com.yy.mobile.framework.revenuesdk.gift.util.a.b(Base64.decode(r113, 0)));     // Catch: JSONException -> L30 IllegalArgumentException -> L33
    L78:
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.b("Revenue.GetChannelPropsListResponse", "parse propsList from compressData success: " + (SystemClock.elapsedRealtime() - r10) + "ms");     // Catch: JSONException -> L26 IllegalArgumentException -> L28
    L37:
        if (r3 != null) goto L39;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.b("Revenue.GetChannelPropsListResponse", "parse propsList from json");     // Catch: JSONException -> L8
        r3 = r7.optJSONArray("propsList");     // Catch: JSONException -> L8
    L39:
        if (r3 == null) goto L41;
        g(r3);     // Catch: JSONException -> L8
    L42:
        String r114 = r7.optString("hideCompressData", "");     // Catch: JSONException -> L8
        if (this.l != 1) goto L61;
        Intrinsics.checkNotNullExpressionValue(r114, "hideCompressData");     // Catch: JSONException -> L8
        if (r114.length() <= 0) goto L47;
        boolean r0 = true;
    L48:
        if (r0 == false) goto L61;
        long r1 = SystemClock.elapsedRealtime();     // Catch: JSONException -> L8
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.b("Revenue.GetChannelPropsListResponse", "parse hidePropsList from hideCompressData start");     // Catch: JSONException -> L8
        JSONArray r4 = new JSONArray(com.yy.mobile.framework.revenuesdk.gift.util.a.b(Base64.decode(r114, 0)));     // Catch: JSONException -> L57 IllegalArgumentException -> L59
    L76:
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.b("Revenue.GetChannelPropsListResponse", "parse hidePropsList from hideCompressData success: " + (SystemClock.elapsedRealtime() - r1) + "ms");     // Catch: JSONException -> L53 IllegalArgumentException -> L55
        r9 = r4;
        goto L61
    L55:
        e = e;
        r9 = r4;
    L60:
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.i("Revenue.GetChannelPropsListResponse", "parse hidePropsList decode exception", new Object[]{e});     // Catch: JSONException -> L8
    L53:
        e = e;
        r9 = r4;
    L58:
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.i("Revenue.GetChannelPropsListResponse", "parse hidePropsList json exception", new Object[]{e});     // Catch: JSONException -> L8
    L59:
        e = e;
    L57:
        e = e;
        goto L58
    L47:
        r0 = false;
    L61:
        if (r9 != null) goto L63;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.b("Revenue.GetChannelPropsListResponse", "parse hidePropsList from json");     // Catch: JSONException -> L8
        r9 = r7.optJSONArray("hidePropsList");     // Catch: JSONException -> L8
    L63:
        if (r9 == null) goto L65;
        f(r9);     // Catch: JSONException -> L8
        return;
    L65:
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.h("Revenue.GetChannelPropsListResponse", "parse hidePropsList is null");     // Catch: JSONException -> L8
        return;
    L41:
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.h("Revenue.GetChannelPropsListResponse", "parse propsList is null");     // Catch: JSONException -> L8
        goto L42
    L28:
        e = e;
    L35:
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.i("Revenue.GetChannelPropsListResponse", "parse propsList decode exception", new Object[]{e});     // Catch: JSONException -> L8
    L26:
        e = e;
    L32:
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.i("Revenue.GetChannelPropsListResponse", "parse propsList json exception", new Object[]{e});     // Catch: JSONException -> L8
    L33:
        e = e;
        r3 = null;
    L30:
        e = e;
        r3 = null;
        goto L32
    L20:
        r2 = false;
    L36:
        r3 = null;
        goto L37
    L71:
    L8:
        e = move-exception;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.d("Revenue.GetChannelPropsListResponse", "parserResponse error", e);
        if (this.b == false) goto L80;
        throw e;
    L80:
        return;
    L5:
        if (r15.length() == 0) goto L10;
        r6 = false;
        goto L11
    }

    @NotNull
    public final g i() {
        return new g(this.a, false, 2, null);
    }
}
