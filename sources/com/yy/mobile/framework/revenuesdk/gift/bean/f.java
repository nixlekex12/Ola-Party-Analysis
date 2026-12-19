package com.yy.mobile.framework.revenuesdk.gift.bean;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.j0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class f {

    @NotNull
    public static final b n = null;

    @NotNull
    private final JSONObject a;
    private final int b;

    @NotNull
    private final String c;
    private final int d;
    private final int e;
    private final int f;
    private boolean g;
    private boolean h;

    @NotNull
    private final List<c> i;

    @NotNull
    private final List<c> j;

    @NotNull
    private final JSONObject k;

    @NotNull
    private final Map<String, Object> l;

    @NotNull
    private final String m;

    @Metadata
    public static final class a extends com.google.gson.reflect.a<Map<String, ? extends Object>> {
        a() {
        }
    }

    @Metadata
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker r1) {
            this();
        }
    }

    @Metadata
    public static final class c {
        private final double a;
        private final double b;
        private final int c;
        private final int d;

        public c(@NotNull JSONObject r6) {
            Intrinsics.checkNotNullParameter(r6, "jsonObject");
            this.a = r6.optDouble("currencyAmount", 0.0d);
            this.b = r6.optDouble("revenueAmount", 0.0d);
            this.c = r6.optInt("currencyType", 0);
            this.d = r6.optInt("userTypeLimit", 0);
        }

        public final double a() {
            return this.a;
        }

        public final int b() {
            return this.c;
        }

        public final int c() {
            return this.d;
        }
    }

    static {
        n = new b(null);
    }

    public f(@NotNull JSONObject r7) {
        Intrinsics.checkNotNullParameter(r7, "jsonObject");
        this.a = r7;
        int r1 = 0;
        this.b = r7.optInt("propsId", 0);
        String r2 = "";
        String r0 = r7.optString("name", "");
        Intrinsics.checkNotNullExpressionValue(r0, "jsonObject.optString(\"name\", \"\")");
        this.c = r0;
        this.d = r7.optInt("type", 0);
        this.e = r7.optInt("appId", 0);
        this.f = r7.optInt("version", 0);
        this.g = TextUtils.equals(r7.optString("visible", ""), "true");
        this.h = TextUtils.equals(r7.optString("usable", ""), "true");
        ArrayList r3 = new ArrayList();
        this.i = r3;
        this.j = r3;
        JSONObject r4 = r7.optJSONObject("expand");
        if (r4 != null) goto L5;
        r4 = new JSONObject();
    L5:
        this.k = r4;
        String r5 = r7.optString("desc", "");
        Intrinsics.checkNotNullExpressionValue(r5, "descJson");
        if (r5.length() <= 0) goto L8;
        boolean r6 = true;
    L9:
        if (r6 == false) goto L11;
        Object r8 = new com.google.gson.f().b().m(r5, new a().getType());
        Intrinsics.checkNotNullExpressionValue(r8, "GsonBuilder().create()\n …String, Any?>>() {}.type)");
        Map<String, Object> r9 = (Map) r8;
    L12:
        this.l = r9;
        JSONArray r10 = r7.optJSONArray("pricingList");
        if (r10 == null) goto L21;
        int r11 = r10.length();
    L15:
        if (r1 >= r11) goto L21;
        JSONObject r12 = r10.optJSONObject(r1);
        if (r12 == null) goto L20;
        Intrinsics.checkNotNullExpressionValue(r12, "array.optJSONObject(i) ?: continue");
        this.i.add(new c(r12));
    L20:
        r1 = r1 + 1;
    L21:
        Object r13 = this.l.get("cacheKey");
        if (r13 == null) goto L27;
        String r14 = r13.toString();
        if (r14 == null) goto L27;
        r2 = r14;
    L27:
        this.m = r2;
        return;
    L11:
        r9 = j0.h();
        goto L12
    L8:
        r6 = false;
        goto L9
    }

    public final int a() {
        return this.e;
    }

    @NotNull
    public final String b() {
        return this.m;
    }

    @NotNull
    public final Map<String, Object> c() {
        return this.l;
    }

    @NotNull
    public final JSONObject d() {
        return this.k;
    }

    @NotNull
    public final JSONObject e() {
        return this.a;
    }

    @NotNull
    public final String f() {
        return this.c;
    }

    @NotNull
    public final List<c> g() {
        return this.j;
    }

    public final int h() {
        return this.b;
    }

    public final int i() {
        return this.d;
    }

    public final boolean j() {
        return this.h;
    }

    public final int k() {
        return this.f;
    }

    public final boolean l() {
        return this.g;
    }

    public final void m(boolean r1) {
        this.h = r1;
    }

    public final void n(boolean r1) {
        this.g = r1;
    }
}
