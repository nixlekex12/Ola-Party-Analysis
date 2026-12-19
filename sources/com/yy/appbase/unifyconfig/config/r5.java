package com.yy.appbase.unifyconfig.config;

import android.text.TextUtils;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.BssCode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class r5 extends a {

    @NotNull
    private final String a;

    @NotNull
    private final String b;

    @NotNull
    private final String c;

    @NotNull
    private final String d;

    @NotNull
    private final String e;

    @NotNull
    private final String f;

    @NotNull
    private final String g;

    @NotNull
    private final String h;

    @NotNull
    private final String i;

    @NotNull
    private final String j;

    @NotNull
    private final String k;

    @NotNull
    private final String l;

    @NotNull
    private final String m;
    private boolean n;
    private boolean o;
    private long p;
    private long q;

    @NotNull
    private List<String> r;

    @NotNull
    private List<String> s;

    @NotNull
    private List<String> t;

    @NotNull
    private List<String> u;

    @NotNull
    private List<String> v;

    @NotNull
    private List<String> w;

    @NotNull
    private String x;

    public r5() {
        this.a = "HomePlanConfig";
        this.b = "isOn";
        this.c = "showDialog";
        this.d = "toastTime";
        this.e = "guestage";
        this.f = "hideChannelTags";
        this.g = "hideChannelPlugins";
        this.h = "hideActivities";
        this.i = "alertGameIds";
        this.j = "openType";
        this.k = "includeAreas";
        this.l = "excludeAreas";
        this.m = "toastIntervalTime";
        this.q = 3;
        this.r = kotlin.collections.r.m();
        this.s = kotlin.collections.r.m();
        this.t = kotlin.collections.r.m();
        this.u = kotlin.collections.r.m();
        this.v = kotlin.collections.r.m();
        this.w = kotlin.collections.r.m();
        this.x = "include";
    }

    private final List<String> g(JSONObject r4, String r5) {
        JSONArray r6 = r4.optJSONArray(r5);     // Catch: JSONException -> L14
        if (r6 == null) goto L13;
        if (r6.length() <= 0) goto L13;
        ArrayList r7 = new ArrayList(r6.length());     // Catch: JSONException -> L14
        int r0 = 0;
        int r1 = r6.length();     // Catch: JSONException -> L14
    L7:
        if (r0 >= r1) goto L21;
        String r2 = r6.optString(r0);     // Catch: JSONException -> L14
        if (r2 == null) goto L11;
        r7.add(r2);     // Catch: JSONException -> L14
    L11:
        r0 = r0 + 1;     // Catch: JSONException -> L14
        goto L7
    L21:
        return r7;
    L13:
        return kotlin.collections.r.m();
    L14:
        e = move-exception;
        com.yy.base.logger.m.e(this.a, e);
        return kotlin.collections.r.m();
    }

    public final boolean a(@Nullable String r2) {
        if (r2 != null) goto L4;
        return false;
    L4:
        return this.t.contains(r2);
    }

    public final boolean b(@Nullable String r2) {
        if (r2 != null) goto L4;
        return false;
    L4:
        return this.s.contains(r2);
    }

    public final boolean c(@Nullable String r2) {
        if (r2 != null) goto L4;
        return false;
    L4:
        return this.r.contains(r2);
    }

    public final boolean d() {
        if (this.n == true) goto L6;
        return false;
    L6:
        if (Intrinsics.c("include", this.x) == false) goto L19;
        if (this.v.contains("all") == false) goto L11;
        return true;
    L11:
        if (this.v.isEmpty() == false) goto L13;
        return false;
    L13:
        UserInfoKS r0 = ((com.yy.appbase.service.g0) ServiceManagerProxy.c().U(com.yy.appbase.service.g0.class)).u3(com.yy.appbase.account.b.n());
        Intrinsics.checkNotNullExpressionValue(r0, "getInstance().getService…nfo(AccountUtil.getUid())");
        com.yy.base.logger.m.l(this.a, "isHomePlanEnabled user country: " + r0.country, new Object[0]);
        if (TextUtils.isEmpty(r0.country) == false) goto L16;
        return false;
    L16:
        List<String> r1 = this.v;
        String r2 = r0.country;
        Intrinsics.checkNotNullExpressionValue(r2, "uinfo.country");
        Locale r3 = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(r3, "getDefault()");
        String r4 = r2.toLowerCase(r3);
        Intrinsics.checkNotNullExpressionValue(r4, "this as java.lang.String).toLowerCase(locale)");
        return r1.contains(r4);
    L19:
        if (Intrinsics.c("exclude", this.x) == true) goto L21;
        com.yy.base.logger.m.d(this.a, "invalid config: " + this.mConfigContent, new Object[0]);
        if (com.yy.base.g.f == true) goto L35;
        return false;
    L35:
        throw new RuntimeException(this.a + " invalid config: " + this.mConfigContent);
    L21:
        if (this.w.contains("all") == false) goto L24;
        return false;
    L24:
        if (this.w.isEmpty() == false) goto L26;
        return true;
    L26:
        UserInfoKS r5 = ((com.yy.appbase.service.g0) ServiceManagerProxy.c().U(com.yy.appbase.service.g0.class)).u3(com.yy.appbase.account.b.n());
        Intrinsics.checkNotNullExpressionValue(r5, "getInstance().getService…nfo(AccountUtil.getUid())");
        com.yy.base.logger.m.l(this.a, "isHomePlanEnabled user country: " + r5.country, new Object[0]);
        if (TextUtils.isEmpty(r5.country) == false) goto L29;
        return false;
    L29:
        List<String> r6 = this.w;
        String r7 = r5.country;
        Intrinsics.checkNotNullExpressionValue(r7, "uinfo.country");
        Locale r8 = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(r8, "getDefault()");
        String r9 = r7.toLowerCase(r8);
        Intrinsics.checkNotNullExpressionValue(r9, "this as java.lang.String).toLowerCase(locale)");
        return !r6.contains(r9);
    }

    public final boolean e(@Nullable String r2) {
        if (r2 != null) goto L4;
        return false;
    L4:
        return this.u.contains(r2);
    }

    public final boolean f() {
        return this.o;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.HOME_PLAN;
    }

    public final long h() {
        return this.q;
    }

    public final long i() {
        return this.p;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@NotNull String r8) {
        Intrinsics.checkNotNullParameter(r8, "config");
        com.yy.base.logger.m.l(this.a, "config: " + r8, new Object[0]);
        if (com.yy.base.utils.p1.E(r8) == false) goto L5;
        return;
    L5:
        if (com.yy.base.utils.p1.k(r8, "{}") == true) goto L27;
        this.mConfigContent = r8;
        JSONObject r9 = com.yy.base.utils.json.a.f(r8);     // Catch: JSONException -> L19
        this.n = r9.optString(this.b, "1").equals("1");     // Catch: JSONException -> L19
        this.o = r9.optString(this.c, "1").equals("1");     // Catch: JSONException -> L19
        this.p = r9.optLong(this.d, 2000);     // Catch: JSONException -> L19
        this.q = r9.optLong(this.m, 3);     // Catch: JSONException -> L19
        Intrinsics.checkNotNullExpressionValue(r9, "jo");     // Catch: JSONException -> L19
        this.r = g(r9, this.f);     // Catch: JSONException -> L19
        this.s = g(r9, this.g);     // Catch: JSONException -> L19
        this.t = g(r9, this.h);     // Catch: JSONException -> L19
        this.u = g(r9, this.i);     // Catch: JSONException -> L19
        List<String> r0 = g(r9, this.k);     // Catch: JSONException -> L19
        ArrayList r1 = new ArrayList(kotlin.collections.r.w(r0, 10));     // Catch: JSONException -> L19
        Iterator<T> r2 = r0.iterator();     // Catch: JSONException -> L19
    L11:
        if (r2.hasNext() == false) goto L13;
        String r3 = (String) r2.next();     // Catch: JSONException -> L19
        Locale r6 = Locale.getDefault();     // Catch: JSONException -> L19
        Intrinsics.checkNotNullExpressionValue(r6, "getDefault()");     // Catch: JSONException -> L19
        String r4 = r3.toLowerCase(r6);     // Catch: JSONException -> L19
        Intrinsics.checkNotNullExpressionValue(r4, "this as java.lang.String).toLowerCase(locale)");     // Catch: JSONException -> L19
        r1.add(r4);     // Catch: JSONException -> L19
        goto L11
    L13:
        this.v = r1;     // Catch: JSONException -> L19
        List<String> r5 = g(r9, this.l);     // Catch: JSONException -> L19
        ArrayList r7 = new ArrayList(kotlin.collections.r.w(r5, 10));     // Catch: JSONException -> L19
        Iterator<T> r10 = r5.iterator();     // Catch: JSONException -> L19
    L15:
        if (r10.hasNext() == false) goto L17;
        String r11 = (String) r10.next();     // Catch: JSONException -> L19
        Locale r12 = Locale.getDefault();     // Catch: JSONException -> L19
        Intrinsics.checkNotNullExpressionValue(r12, "getDefault()");     // Catch: JSONException -> L19
        String r13 = r11.toLowerCase(r12);     // Catch: JSONException -> L19
        Intrinsics.checkNotNullExpressionValue(r13, "this as java.lang.String).toLowerCase(locale)");     // Catch: JSONException -> L19
        r7.add(r13);     // Catch: JSONException -> L19
        goto L15
    L17:
        this.w = r7;     // Catch: JSONException -> L19
        String r14 = r9.optString(this.j, "include");     // Catch: JSONException -> L19
        Intrinsics.checkNotNullExpressionValue(r14, "jo.optString(KEY_OPEN_TYPE, \"include\")");     // Catch: JSONException -> L19
        this.x = r14;     // Catch: JSONException -> L19
        return;
    L19:
        e = move-exception;
        com.yy.base.logger.m.e(this.a, e);
        return;
    }
}
