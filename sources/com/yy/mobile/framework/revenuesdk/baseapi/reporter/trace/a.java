package com.yy.mobile.framework.revenuesdk.baseapi.reporter.trace;

import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class a {

    @NotNull
    public static final C2662a D = null;

    @NotNull
    private String A;

    @NotNull
    private String B;
    private long C;

    @NotNull
    private final String a;

    @NotNull
    private String b;

    @NotNull
    private String c;

    @NotNull
    private String d;

    @NotNull
    private String e;

    @NotNull
    private String f;

    @NotNull
    private String g;

    @NotNull
    private String h;

    @NotNull
    private String i;

    @NotNull
    private String j;

    @NotNull
    private String k;

    @NotNull
    private String l;

    @NotNull
    private String m;

    @NotNull
    private String n;

    @NotNull
    private String o;

    @NotNull
    private String p;

    @NotNull
    private String q;

    @NotNull
    private String r;

    @NotNull
    private String s;

    @NotNull
    private String t;

    @NotNull
    private final String u;

    @NotNull
    private final String v;

    @NotNull
    private String w;

    @NotNull
    private String x;
    private long y;

    @NotNull
    private final String z;

    /* JADX INFO: renamed from: com.yy.mobile.framework.revenuesdk.baseapi.reporter.trace.a$a, reason: collision with other inner class name */
    @Metadata
    public static final class C2662a {
        private C2662a() {
        }

        public /* synthetic */ C2662a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final Map<String, String> a(@NotNull a r5) {
            Intrinsics.checkNotNullParameter(r5, "info");
            LinkedHashMap r0 = new LinkedHashMap();
            r0.put("source", r5.y());     // Catch: Exception -> L5
            r0.put("uid", r5.B());     // Catch: Exception -> L5
            r0.put("hdid", r5.g());     // Catch: Exception -> L5
            r0.put("pageid", r5.m());     // Catch: Exception -> L5
            r0.put("traceid", r5.z());     // Catch: Exception -> L5
            r0.put("platform", r5.p());     // Catch: Exception -> L5
            r0.put("issatisfy", r5.h());     // Catch: Exception -> L5
            r0.put(RemoteMessageConst.Notification.URL, r5.C());     // Catch: Exception -> L5
            r0.put("result", r5.v());     // Catch: Exception -> L5
            r0.put("returncode", r5.w());     // Catch: Exception -> L5
            r0.put("paymentmsg", r5.n());     // Catch: Exception -> L5
            r0.put("type", r5.A());     // Catch: Exception -> L5
            r0.put("prodmsg", r5.s());     // Catch: Exception -> L5
            r0.put("prodid", r5.r());     // Catch: Exception -> L5
            r0.put("position", r5.q());     // Catch: Exception -> L5
            r0.put("ordermsg", r5.k());     // Catch: Exception -> L5
            r0.put("apporderid", r5.b());     // Catch: Exception -> L5
            r0.put("orderid", r5.j());     // Catch: Exception -> L5
            r0.put("paysourceorderid", r5.o());     // Catch: Exception -> L5
            r0.put("sdkversion", r5.x());     // Catch: Exception -> L5
            r0.put("clientversion", r5.d());     // Catch: Exception -> L5
            r0.put("receipt", r5.u());     // Catch: Exception -> L5
            r0.put("purchasetime", r5.t());     // Catch: Exception -> L5
            r0.put("completetime", String.valueOf(r5.e()));     // Catch: Exception -> L5
            r0.put("packagename", r5.l());     // Catch: Exception -> L5
            r0.put("datasource", r5.f());     // Catch: Exception -> L5
            r0.put("mode", r5.i());     // Catch: Exception -> L5
            r0.put("acttype", r5.a());     // Catch: Exception -> L5
            r0.put("apptime", String.valueOf(r5.c()));     // Catch: Exception -> L5
        L7:
            return r0;
        L5:
            e = move-exception;
            e.printStackTrace();
            goto L7
        }
    }

    static {
        D = new C2662a(null);
    }

    public a(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "actType");
        this.a = r3;
        this.b = "";
        this.c = "";
        this.d = "";
        b.a r0 = b.b;
        this.e = r0.d();
        this.f = "";
        this.g = "android";
        this.h = "";
        this.i = "";
        this.j = "";
        this.k = "";
        this.l = "";
        this.m = "androidsdk";
        this.n = "";
        this.o = "";
        this.p = "";
        this.q = "";
        this.r = "";
        this.s = "";
        this.t = "";
        this.u = "4.2.2";
        this.v = r0.b();
        this.w = "";
        this.x = "";
        this.z = r0.a();
        this.A = "";
        this.B = "";
        this.C = System.currentTimeMillis();
    }

    @NotNull
    public final String A() {
        return this.m;
    }

    @NotNull
    public final String B() {
        return this.c;
    }

    @NotNull
    public final String C() {
        return this.i;
    }

    public final void D(long r1) {
        this.C = r1;
    }

    public final void E(long r1) {
        this.y = r1;
    }

    public final void F(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.A = r2;
    }

    public final void G(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.h = r2;
    }

    public final void H(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.B = r2;
    }

    public final void I(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.s = r2;
    }

    public final void J(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.q = r2;
    }

    public final void K(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.e = r2;
    }

    public final void L(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.l = r2;
    }

    public final void M(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.t = r2;
    }

    public final void N(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.g = r2;
    }

    public final void O(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.p = r2;
    }

    public final void P(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.o = r2;
    }

    public final void Q(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.n = r2;
    }

    public final void R(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.x = r2;
    }

    public final void S(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.j = r2;
    }

    public final void T(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.k = r2;
    }

    public final void U(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.b = r2;
    }

    public final void V(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.f = r2;
    }

    public final void W(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.m = r2;
    }

    public final void X(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.c = r2;
    }

    public final void Y(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.i = r2;
    }

    @NotNull
    public final String a() {
        return this.a;
    }

    @NotNull
    public final String b() {
        return this.r;
    }

    public final long c() {
        return this.C;
    }

    @NotNull
    public final String d() {
        return this.v;
    }

    public final long e() {
        return this.y;
    }

    public boolean equals(@Nullable Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof a) == true) goto L9;
        return false;
    L9:
        if (Intrinsics.c(this.a, ((a) r4).a) == true) goto L11;
        return false;
    L11:
        return true;
    }

    @NotNull
    public final String f() {
        return this.A;
    }

    @NotNull
    public final String g() {
        return this.d;
    }

    @NotNull
    public final String h() {
        return this.h;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    @NotNull
    public final String i() {
        return this.B;
    }

    @NotNull
    public final String j() {
        return this.s;
    }

    @NotNull
    public final String k() {
        return this.q;
    }

    @NotNull
    public final String l() {
        return this.z;
    }

    @NotNull
    public final String m() {
        return this.e;
    }

    @NotNull
    public final String n() {
        return this.l;
    }

    @NotNull
    public final String o() {
        return this.t;
    }

    @NotNull
    public final String p() {
        return this.g;
    }

    @NotNull
    public final String q() {
        return this.p;
    }

    @NotNull
    public final String r() {
        return this.o;
    }

    @NotNull
    public final String s() {
        return this.n;
    }

    @NotNull
    public final String t() {
        return this.x;
    }

    @NotNull
    public String toString() {
        return "TraceInfo(actType=" + this.a + ')';
    }

    @NotNull
    public final String u() {
        return this.w;
    }

    @NotNull
    public final String v() {
        return this.j;
    }

    @NotNull
    public final String w() {
        return this.k;
    }

    @NotNull
    public final String x() {
        return this.u;
    }

    @NotNull
    public final String y() {
        return this.b;
    }

    @NotNull
    public final String z() {
        return this.f;
    }
}
