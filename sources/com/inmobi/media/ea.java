package com.inmobi.media;

import androidx.annotation.CallSuper;
import com.huawei.hms.framework.common.ContainerUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.HashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class ea {

    @NotNull
    public final String a;

    @Nullable
    public final String b;

    @Nullable
    public final ce c;
    public boolean d;

    @Nullable
    public final l5 e;

    @NotNull
    public final String f;
    public final boolean g;
    public final String h;

    @JvmField
    @NotNull
    public final Map<String, String> i;

    @Nullable
    public Map<String, String> j;

    @JvmField
    @Nullable
    public Map<String, String> k;

    @Nullable
    public JSONObject l;

    @JvmField
    @Nullable
    public String m;

    @Nullable
    public fa n;
    public boolean o;
    public int p;
    public int q;
    public boolean r;
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;

    @Nullable
    public cc.d w;
    public boolean x;

    public static final class a implements hc<Object> {
        public final /* synthetic */ ea a;
        public final /* synthetic */ Function1<fa, Unit> b;

        /* JADX WARN: Multi-variable type inference failed */
        public a(ea r1, Function1<? super fa, Unit> r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.inmobi.media.hc
        public void a(@NotNull gc<Object> r3) {
            Intrinsics.checkNotNullParameter(r3, "response");
            fa r4 = p4.a(r3);
            ea r1 = this.a;
            Intrinsics.checkNotNullParameter(r4, "response");
            Intrinsics.checkNotNullParameter(r1, "request");
            this.b.invoke(r4);
        }
    }

    @JvmOverloads
    public ea(@NotNull String r2, @Nullable String r3, @Nullable ce r4, boolean r5, @Nullable l5 r6, @NotNull String r7, boolean r8) {
        Intrinsics.checkNotNullParameter(r2, "requestType");
        Intrinsics.checkNotNullParameter(r7, "requestContentType");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
        this.e = r6;
        this.f = r7;
        this.g = r8;
        this.h = ea.class.getSimpleName();
        this.i = new HashMap();
        this.m = vc.b();
        this.p = 60000;
        this.q = 60000;
        this.r = true;
        this.t = true;
        this.u = true;
        this.v = true;
        this.x = true;
        if (Intrinsics.c("GET", r2) == false) goto L6;
        this.j = new HashMap();
        return;
    L6:
        if (Intrinsics.c("POST", r2) == false) goto L10;
        this.k = new HashMap();
        this.l = new JSONObject();
        return;
    }

    public /* synthetic */ ea(String r11, String r12, ce r13, boolean r14, l5 r15, String r16, boolean r17, int r18) {
        if ((r18 & 8) == 0) goto L5;
        boolean r6 = false;
    L7:
        if ((r18 & 32) == 0) goto L9;
        String r8 = "application/x-www-form-urlencoded";
    L11:
        if ((r18 & 64) == 0) goto L13;
        boolean r9 = false;
    L14:
        this(r11, r12, r13, r6, r15, r8, r9);
        return;
    L13:
        r9 = r17;
        goto L14
    L9:
        r8 = r16;
        goto L11
    L5:
        r6 = r14;
        goto L7
    }

    public ea(@NotNull String r10, @NotNull String r11, boolean r12, @Nullable l5 r13, @Nullable ce r14) {
        Intrinsics.checkNotNullParameter(r10, "requestType");
        Intrinsics.checkNotNullParameter(r11, RemoteMessageConst.Notification.URL);
        this(r10, r11, null, false, r13, "application/x-www-form-urlencoded", false, 64);
        this.v = r12;
    }

    public final cc<Object> a() {
        String r0 = this.a;
        Intrinsics.checkNotNullParameter(r0, "type");
        if (Intrinsics.c(r0, "GET") == false) goto L6;
    L4:
        cc.b r1 = cc.b.a;
    L8:
        String r2 = this.b;
        Intrinsics.e(r2);
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.URL);
        Intrinsics.checkNotNullParameter(r1, "method");
        cc.a r3 = new cc.a(r2, r1);
        ha.a.a(this.i);
        Map<String, String> r4 = this.i;
        Intrinsics.checkNotNullParameter(r4, "header");
        r3.c = r4;
        r3.h = Integer.valueOf(this.p);
        r3.i = Integer.valueOf(this.q);
        r3.f = Boolean.valueOf(this.r);
        r3.j = Boolean.valueOf(this.s);
        cc.d r5 = this.w;
        if (r5 == null) goto L12;
        Intrinsics.checkNotNullParameter(r5, "retryPolicy");
        r3.g = r5;
    L12:
        int r6 = r1.ordinal();
        if (r6 != 0) goto L15;
        Map<String, String> r7 = this.j;
        if (r7 == null) goto L23;
        Intrinsics.checkNotNullParameter(r7, "queryParams");
        r3.d = r7;
    L23:
        return new cc(r3);
    L15:
        if (r6 != 1) goto L23;
        String r8 = c();
        Intrinsics.checkNotNullParameter(r8, "postBody");
        r3.e = r8;
        goto L23
    L6:
        if (Intrinsics.c(r0, "POST") == false) goto L4;
        r1 = cc.b.b;
        goto L8
    }

    public final void a(int r1) {
        this.p = r1;
    }

    public final void a(@NotNull fa r2) {
        Intrinsics.checkNotNullParameter(r2, "response");
        this.n = r2;
    }

    public final void a(@Nullable Map<String, String> r2) {
        if (r2 == null) goto L5;
        this.i.putAll(r2);
        return;
    }

    public final void a(@NotNull Function1<? super fa, Unit> r6) {
        Intrinsics.checkNotNullParameter(r6, "onResponse");
        l5 r0 = this.e;
        if (r0 == null) goto L6;
        String r2 = this.h;
        Intrinsics.checkNotNullExpressionValue(r2, "TAG");
        r0.c(r2, Intrinsics.o("executeAsync: ", this.b));
    L6:
        e();
        if (this.d == true) goto L14;
        l5 r1 = this.e;
        if (r1 == null) goto L12;
        String r3 = this.h;
        Intrinsics.checkNotNullExpressionValue(r3, "TAG");
        r1.a(r3, "Dropping REQUEST FOR GDPR");
    L12:
        fa r4 = new fa();
        r4.c = new ca(g4.l, "Network Request dropped as current request is not GDPR compliant.");
        r6.invoke(r4);
        return;
    L14:
        cc<?> r5 = a();
        a r7 = new a(this, r6);
        Intrinsics.checkNotNullParameter(r7, "responseListener");
        r5.l = r7;
        dc r8 = dc.a;
        Intrinsics.checkNotNullParameter(r5, "request");
        Intrinsics.checkNotNullParameter(r5, "request");
        dc.b.add(r5);
        r8.a(r5, 0);
    }

    public final void a(boolean r1) {
        this.o = r1;
    }

    @NotNull
    public final fa b() {
        l5 r0 = this.e;
        if (r0 == null) goto L6;
        String r2 = this.h;
        Intrinsics.checkNotNullExpressionValue(r2, "TAG");
        r0.a(r2, Intrinsics.o("executeRequest: ", this.b));
    L6:
        e();
        if (this.d == true) goto L15;
        l5 r1 = this.e;
        if (r1 == null) goto L12;
        String r3 = this.h;
        Intrinsics.checkNotNullExpressionValue(r3, "TAG");
        r1.a(r3, "Dropping REQUEST FOR GDPR");
    L12:
        fa r4 = new fa();
        r4.c = new ca(g4.l, "Network Request dropped as current request is not GDPR compliant.");
        return r4;
    L15:
        if (this.n == null) goto L26;
        l5 r5 = this.e;
        if (r5 == null) goto L24;
        String r6 = this.h;
        Intrinsics.checkNotNullExpressionValue(r6, "TAG");
        fa r7 = this.n;
        if (r7 != null) goto L22;
        ca r8 = null;
    L23:
        r5.a(r6, Intrinsics.o("response has been failed before execute - ", r8));
        goto L24
    L22:
        r8 = r7.c;
    L24:
        fa r9 = this.n;
        Intrinsics.e(r9);
        return r9;
    L26:
        fa r10 = p4.a(a().a());
        Intrinsics.checkNotNullParameter(r10, "response");
        Intrinsics.checkNotNullParameter(this, "request");
        return r10;
    }

    public final void b(@Nullable Map<String, String> r2) {
        if (r2 == null) goto L8;
        Map<String, String> r0 = this.k;
        if (r0 == null) goto L9;
        r0.putAll(r2);
        return;
    L9:
        return;
    }

    public final void b(boolean r1) {
        this.s = r1;
    }

    @NotNull
    public final String c() {
        String r0 = this.f;
        if (Intrinsics.c(r0, "application/json") == false) goto L6;
        return String.valueOf(this.l);
    L6:
        if (Intrinsics.c(r0, "application/x-www-form-urlencoded") == false) goto L15;
        ha r1 = ha.a;
        r1.a(this.k);
        String r2 = r1.a(this.k, ContainerUtils.FIELD_DELIMITER);
        l5 r3 = this.e;
        if (r3 == null) goto L11;
        String r4 = this.h;
        Intrinsics.checkNotNullExpressionValue(r4, "TAG");
        r3.a(r4, Intrinsics.o("Post body url: ", this.b));
    L11:
        l5 r5 = this.e;
        if (r5 == null) goto L19;
        String r6 = this.h;
        Intrinsics.checkNotNullExpressionValue(r6, "TAG");
        r5.a(r6, Intrinsics.o("Post body: ", r2));
        return r2;
    L19:
        return r2;
    L15:
        return "";
    }

    public final void c(Map<String, String> r3) {
        if (this.t == false) goto L14;
        if (r3 == null) goto L7;
        r3.putAll(w0.f);
    L7:
        if (r3 == null) goto L10;
        r3.putAll(u3.a.a(this.o));
    L10:
        if (r3 == null) goto L15;
        r3.putAll(d5.a.a());
        return;
    L15:
        return;
    }

    public final void c(boolean r1) {
        this.x = r1;
    }

    @NotNull
    public final String d() {
        String r0 = this.b;
        Map<String, String> r1 = this.j;
        if (r1 == null) goto L41;
        ha r2 = ha.a;
        r2.a(r1);
        String r3 = r2.a(this.j, ContainerUtils.FIELD_DELIMITER);
        l5 r4 = this.e;
        if (r4 == null) goto L8;
        String r5 = this.h;
        Intrinsics.checkNotNullExpressionValue(r5, "TAG");
        r4.a(r5, Intrinsics.o("Get params: ", r3));
    L8:
        boolean r6 = true;
        int r7 = r3.length() - 1;
        int r8 = 0;
        boolean r9 = false;
    L9:
        if (r8 > r7) goto L25;
        if (r9 == true) goto L12;
        int r10 = r8;
    L14:
        if (Intrinsics.h(r3.charAt(r10), 32) > 0) goto L16;
        boolean r11 = true;
    L17:
        if (r9 == false) goto L18;
        if (r11 == false) goto L25;
        r7 = r7 - 1;
        goto L9
    L18:
        if (r11 == false) goto L19;
        r8 = r8 + 1;
        goto L9
    L19:
        r9 = true;
        goto L9
    L16:
        r11 = false;
        goto L17
    L12:
        r10 = r7;
    L25:
        if (r3.subSequence(r8, r7 + 1).toString().length() > 0) goto L28;
        r6 = false;
    L28:
        if (r6 == false) goto L41;
        if (r0 != null) goto L32;
    L34:
        if (r0 != null) goto L36;
    L40:
        r0 = Intrinsics.o(r0, r3);
        goto L41
    L36:
        if (kotlin.text.h.y(r0, ContainerUtils.FIELD_DELIMITER, false, 2, null) == true) goto L40;
        if (kotlin.text.h.y(r0, "?", false, 2, null) == true) goto L40;
        r0 = Intrinsics.o(r0, ContainerUtils.FIELD_DELIMITER);
        goto L40
    L32:
        if (kotlin.text.h.U(r0, "?", false, 2, null) == true) goto L34;
        r0 = Intrinsics.o(r0, "?");
    L41:
        Intrinsics.e(r0);
        return r0;
    }

    public final void d(@Nullable Map<String, String> r5) {
        ce r0 = this.c;
        if (r0 == null) goto L22;
        if (r5 == null) goto L23;
        HashMap r1 = new HashMap();
        HashMap r2 = new HashMap();
    L17:
        Intrinsics.checkNotNullExpressionValue(ce.class.getSimpleName(), "UidMap::class.java.simpleName");
    L18:
        String r3 = new JSONObject(r2).toString();
        Intrinsics.checkNotNullExpressionValue(r3, "JSONObject(map).toString()");
        r1.put("u-id-map", r3);
        r5.putAll(r1);
        return;
    L8:
        if (r0.a.a() == false) goto L18;
        q0 r4 = be.a.b();     // Catch: Exception -> L17
        if (r4 == null) goto L18;
        String r6 = r4.a();     // Catch: Exception -> L17
        if (r6 == null) goto L18;
        Intrinsics.e(r6);     // Catch: Exception -> L17
        r2.put("GPID", r6);     // Catch: Exception -> L17
        goto L18
    L23:
        return;
    }

    public final void d(boolean r1) {
        this.u = r1;
    }

    public final void e() {
        f();
        this.i.put("User-Agent", vc.k());
        if (Intrinsics.c("POST", this.a) == false) goto L9;
        this.i.put("Content-Type", this.f);
        if (this.g == false) goto L7;
        this.i.put("Content-Encoding", "gzip");
        return;
    L7:
        this.i.put("Content-Length", String.valueOf(c().length()));
        return;
    }

    public final void e(boolean r1) {
        this.t = r1;
    }

    @CallSuper
    public void f() {
        s4 r0 = s4.a;
        r0.j();
        this.d = r0.a(this.d);
        if (Intrinsics.c("GET", this.a) == false) goto L8;
        c(this.j);
        Map<String, String> r1 = this.j;
        if (this.u == false) goto L13;
    L6:
        d(r1);
    L13:
        if (this.v == false) goto L27;
        JSONObject r2 = s4.c();
        if (r2 == null) goto L27;
        if (Intrinsics.c("GET", this.a) == false) goto L23;
        Map<String, String> r3 = this.j;
        if (r3 == null) goto L27;
    L21:
        String r4 = r2.toString();
        Intrinsics.checkNotNullExpressionValue(r4, "consentObject.toString()");
        String r5 = r3.put("consentObject", r4);
        goto L27
    L23:
        if (Intrinsics.c("POST", this.a) == false) goto L27;
        r3 = this.k;
        if (r3 != null) goto L21;
    L27:
        if (this.x == true) goto L29;
        return;
    L29:
        if (Intrinsics.c("GET", this.a) == false) goto L35;
        Map<String, String> r6 = this.j;
        if (r6 == null) goto L42;
    L33:
        String r7 = r6.put("u-appsecure", String.valueOf(w0.g));
        return;
    L42:
        return;
    L35:
        if (Intrinsics.c("POST", this.a) == false) goto L40;
        r6 = this.k;
        if (r6 != null) goto L33;
        return;
    L40:
        return;
    L8:
        if (Intrinsics.c("POST", this.a) == false) goto L13;
        c(this.k);
        r1 = this.k;
        if (this.u == false) goto L13;
        goto L6
    }
}
