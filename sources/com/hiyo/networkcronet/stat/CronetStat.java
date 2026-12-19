package com.hiyo.networkcronet.stat;

import android.content.Context;
import com.hiyo.grace.Grace;
import com.hiyo.grace.exception.CancelException;
import com.hiyo.grace.exception.UnknownException;
import com.hiyo.grace.r0;
import com.hiyo.grace.v0;
import com.hiyo.netlibbase.NetLibDef;
import com.hiyo.netlibbase.stat.c;
import com.hiyo.netlibbase.stat.d;
import com.hiyo.netlibbase.stat.e;
import com.hiyo.networkcronet.impl.f;
import com.yy.hago.cronet.n;
import com.yy.hago.cronet.p;
import java.net.URL;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.chromium.net.e0;
import org.chromium.net.x;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class CronetStat extends x.a {

    @NotNull
    private final r0.a b;

    @NotNull
    private final com.yy.hago.cronet.a c;

    @Nullable
    private final d d;
    private final long e;

    @NotNull
    private final com.hiyo.netlibbase.stat.a f;

    @NotNull
    private final j g;

    @NotNull
    private final Map<String, List<String>> h;

    public CronetStat(@NotNull final r0.a r3, @NotNull com.yy.hago.cronet.a r4, @Nullable d r5) {
        Intrinsics.checkNotNullParameter(r3, "mContext");
        Intrinsics.checkNotNullParameter(r4, "mCall");
        super(new a(r3));
        this.b = r3;
        this.c = r4;
        this.d = r5;
        this.e = System.currentTimeMillis();
        this.f = new e(r3);
        this.g = k.b(new CronetStat$mBizTag$2(this));
        Map<String, List<String>> r6 = r4.request().c().h();
        Intrinsics.checkNotNullExpressionValue(r6, "request.headers().toMultimap()");
        this.h = r6;
    }

    public static /* synthetic */ void c(r0.a r0, Runnable r1) {
        d(r0, r1);
    }

    private static final void d(r0.a r1, Runnable r2) {
        Intrinsics.checkNotNullParameter(r1, "$mContext");
        Grace r3 = r1.b();
        Intrinsics.checkNotNullExpressionValue(r2, "it");
        r3.X(r2);
    }

    public static final /* synthetic */ com.yy.hago.cronet.a e(CronetStat r0) {
        return r0.c;
    }

    private final c f() {
        return i();
    }

    private final String g(x r6) {
        n r1 = this.c.request();     // Catch: Exception -> L19
        if (r1 == null) goto L21;
        URL r2 = r1.h();     // Catch: Exception -> L19
        String r3 = r2.getHost();     // Catch: Exception -> L19
        String r4 = r1.b("Host");     // Catch: Exception -> L19
        if (r4 != null) goto L8;
    L11:
        boolean r5 = true;
    L12:
        if (r5 == true) goto L21;
        if (com.hiyo.grace.common.a.g(r3) == false) goto L21;
        String r7 = com.hiyo.grace.bridge.d.i(r2.toString(), r4);     // Catch: Exception -> L19
        if (r7 != null) goto L25;
        String r8 = r6.g();     // Catch: Exception -> L19
        Intrinsics.checkNotNullExpressionValue(r8, "requestFinishedInfo.url");     // Catch: Exception -> L19
        return r8;
    L25:
        return r7;
    L8:
        if (r4.length() == 0) goto L11;
        r5 = false;
    L21:
        String r9 = r6.g();
        Intrinsics.checkNotNullExpressionValue(r9, "requestFinishedInfo.url");
        return r9;
    L19:
        e = move-exception;
        e.printStackTrace();
        goto L21
    }

    private final String h(e0 r2) {
        if (r2.a() == null) goto L13;
        Map<String, List<String>> r3 = r2.a();
        if (r3 == null) goto L7;
        List<String> r4 = r3.get("x-cache-status");
    L8:
        if (r4 != null) goto L10;
        return "";
    L10:
        if (r4.size() <= 0) goto L16;
        String r5 = r4.get(0);
        Intrinsics.checkNotNullExpressionValue(r5, "list[0]");
        return r5;
    L16:
        return "";
    L7:
        r4 = null;
        goto L8
    L13:
        return "";
    }

    private final c i() {
        return (c) this.g.getValue();
    }

    private final Map<String, String> j(String r32, x r33) {
        x.b r2 = r33.d();
        HashMap r3 = new HashMap();
        if (r2 == null) goto L5;
        Date r5 = r2.d();
    L6:
        long r6 = s(r5, this.e);
        if (r2 == null) goto L9;
        Date r7 = r2.c();
    L10:
        long r8 = s(r7, this.e);
        if (r2 == null) goto L13;
        Date r9 = r2.m();
    L14:
        long r10 = s(r9, this.e);
        if (r2 == null) goto L17;
        Date r11 = r2.l();
    L18:
        long r12 = s(r11, this.e);
        if (r2 == null) goto L21;
        Date r13 = r2.b();
    L22:
        long r14 = s(r13, this.e);
        if (r2 == null) goto L25;
        Date r15 = r2.a();
    L26:
        long r4 = s(r15, this.e);
        if (r2 == null) goto L29;
        Date r16 = r2.j();
    L30:
        long r17 = s(r16, this.e);
        if (r2 == null) goto L33;
        Date r18 = r2.i();
    L34:
        long r19 = s(r18, this.e);
        if (r2 == null) goto L37;
        Date r20 = r2.h();
    L38:
        long r110 = s(r20, this.e);
        if (r2 == null) goto L41;
        Date r21 = r2.g();
    L42:
        long r111 = s(r21, this.e);
        if (r2 == null) goto L45;
        Date r22 = r2.f();
    L46:
        long r112 = s(r22, this.e);
        boolean r23 = true;
        if (r2 != null) goto L49;
    L51:
        boolean r113 = false;
    L52:
        long r28 = 0;
        if (r113 == false) goto L55;
    L60:
        if (r2 == null) goto L62;
        String r24 = r2.e();
    L64:
        if (r24 != null) goto L66;
        r24 = "";
        String r30 = r24;
    L67:
        r3.put("dnsstart", String.valueOf(r6));
        r3.put("dnsend", String.valueOf(r8));
        r3.put("secureconnstart", String.valueOf(r10));
        r3.put("secureconnend", String.valueOf(r12));
        r3.put("connstart", String.valueOf(r14));
        r3.put("connend", String.valueOf(r4));
        r3.put("connacquired", String.valueOf(r4));
        r3.put("reqheaderstart", String.valueOf(r17));
        r3.put("reqheaderend", String.valueOf(r19));
        r3.put("respheaderstart", String.valueOf(r110));
        r3.put("respheaderend", String.valueOf(r110));
        r3.put("respbodystart", String.valueOf(r110));
        r3.put("reqstart", String.valueOf(r111));
        r3.put("reqend", String.valueOf(r112));
        String r1 = "1";
        if (r23 == false) goto L70;
        Object r25 = "1";
    L71:
        r3.put("reuse", r25);
        r3.put("redirects", "-1");
        r3.put("remoteip", r24);
        e0 r26 = r33.e();
        if (r26 == null) goto L98;
        String r114 = r26.e();
        Intrinsics.checkNotNullExpressionValue(r114, "info.negotiatedProtocol");
        r28 = r26.f();
        r3.put("cacheStatus", h(r26));
        Map<String, List<String>> r27 = r26.a();
        if (r27 == null) goto L99;
        List<String> r29 = r27.get("X-Redirect-Ip");
        if (r29 != null) goto L78;
    L80:
        List<String> r31 = r27.get("Content-Encoding");
        if (r31 != null) goto L83;
    L93:
        List<String> r34 = r27.get("X-Request-Id");
        if (r34 == null) goto L99;
        if (r34.size() <= 0) goto L99;
        String r35 = r34.get(0);
        Intrinsics.checkNotNullExpressionValue(r35, "traceReqId[0]");
        r3.put("temp_s_1", r35);
        goto L99
    L83:
        if (r31.size() <= 0) goto L93;
        StringBuilder r36 = new StringBuilder();
        Iterator<String> r37 = r31.iterator();
        int r38 = 0;
    L86:
        if (r37.hasNext() == false) goto L92;
        int r39 = r38 + 1;
        String r115 = r37.next();
        if (r38 == 0) goto L91;
        r115 = ',' + r115;
    L91:
        r36.append(r115);
        r38 = r39;
        goto L86
    L92:
        String r40 = r36.toString();
        Intrinsics.checkNotNullExpressionValue(r40, "contentEncoding.toString()");
        r3.put("contentencoding", r40);
        goto L93
    L78:
        if (r29.size() <= 0) goto L80;
        String r41 = r29.get(0);
        Intrinsics.checkNotNullExpressionValue(r41, "redirectJson");
        r3.put("ips_redirect", r41);
    L99:
        r3.put("source", r114);
        r3.put("bodylength", String.valueOf(r28));
        r3.put("receivedbytecount", String.valueOf(r28));
        if ((r33 instanceof p) == false) goto L105;
        r3.put("redirects", String.valueOf(((p) r33).h()));     // Catch: Exception -> L104
    L105:
        n r42 = this.c.request();
        if (r42 != null) goto L108;
    L110:
        r1 = "0";
    L111:
        r3.put("use_direct", r1);
        v0 r43 = v0.a;
        Object r44 = this.b.appContext();
        if ((r44 instanceof Context) == false) goto L114;
        Context r45 = (Context) r44;
    L115:
        r3.put("device_net", String.valueOf(r43.a(r45)));
        return r3;
    L114:
        r45 = null;
        goto L115
    L108:
        if (com.hiyo.grace.common.a.g(r42.h().getHost()) == false) goto L110;
    L98:
        r114 = r30;
        goto L99
    L70:
        r25 = "0";
        goto L71
    L66:
        r30 = "";
        goto L67
    L62:
        r24 = null;
        goto L64
    L55:
        if (r4 <= 0) goto L57;
    L59:
        r23 = false;
        goto L60
    L57:
        if (r12 > 0) goto L59;
    L49:
        if (r2.k() != true) goto L51;
        r113 = true;
        goto L52
    L45:
        r22 = null;
        goto L46
    L41:
        r21 = null;
        goto L42
    L37:
        r20 = null;
        goto L38
    L33:
        r18 = null;
        goto L34
    L29:
        r16 = null;
        goto L30
    L25:
        r15 = null;
        goto L26
    L21:
        r13 = null;
        goto L22
    L17:
        r11 = null;
        goto L18
    L13:
        r9 = null;
        goto L14
    L9:
        r7 = null;
        goto L10
    L5:
        r5 = null;
        goto L6
    }

    private final boolean k() {
        return false;
    }

    private final boolean l(int r3) {
        if (200 <= r3) goto L5;
        return false;
    L5:
        if (r3 >= 300) goto L9;
        return true;
    L9:
        return false;
    }

    private final void m(String r4, Exception r5) {
        this.b.e("Grace", "mRetry=" + k() + " ,retry twice " + o() + ", url = " + r4 + " ,message = " + r5, r5);
    }

    private final String n() {
        String r0 = this.c.request().e();
        Intrinsics.checkNotNullExpressionValue(r0, "mCall.request().method()");
        return r0;
    }

    private final String o() {
        return null;
    }

    private final Map<String, List<String>> p() {
        return this.h;
    }

    private final void q(x r19, int r20, Exception r21, String r22, int r23) {
        List<String> r1 = p().get("X-Ymicro-Api-Service-Name");
        boolean r2 = true;
        if (r1 != null) goto L5;
    L8:
        boolean r4 = true;
    L9:
        String r5 = "";
        if (r4 == true) goto L12;
        String r14 = r1.get(0);
    L13:
        List<String> r3 = p().get("X-Ymicro-Api-Method-Name");
        if (r3 != null) goto L16;
    L19:
        if (r2 == true) goto L21;
        r5 = r3.get(0);
    L21:
        Map<String, String> r6 = j(r22, r19);
        com.hiyo.netlibbase.stat.a r7 = this.f;
        String r8 = NetLibDef.CRONET.getNetLibName();
        c r9 = f();
        String r12 = n();
        r7.b(r8, r9, r20, r23, r21, r12, r22, r14, r5, k(), r6);
        String r10 = String.valueOf(r6.get("remoteip"));
        if (l(r20) == false) goto L26;
        d r11 = this.d;
        if (r11 == null) goto L30;
        String r13 = this.c.request().h().getHost();
        Intrinsics.checkNotNullExpressionValue(r13, "mCall.request().url().host");
        r11.b(r13, r10);
        return;
    L30:
        return;
    L26:
        d r15 = this.d;
        if (r15 == null) goto L32;
        String r16 = this.c.request().h().getHost();
        Intrinsics.checkNotNullExpressionValue(r16, "mCall.request().url().host");
        r15.onError(r16, r10);
        return;
    L32:
        return;
    L16:
        if (r3.isEmpty() == true) goto L19;
        r2 = false;
        goto L19
    L12:
        r14 = "";
        goto L13
    L5:
        if (r1.isEmpty() == true) goto L8;
        r4 = false;
        goto L9
    }

    private final void r(String r3) {
        this.b.d("NetStat", r3);
    }

    private final long s(Date r5, long r6) {
        if (r5 == null) goto L5;
        long r2 = r5.getTime();
    L6:
        long r3 = r2 - r6;
        if (r3 >= 0) goto L10;
        return 0;
    L10:
        return r3;
    L5:
        r2 = 0;
        goto L6
    }

    @Override // org.chromium.net.x.a
    public void b(@NotNull x r9) {
        Intrinsics.checkNotNullParameter(r9, "requestFinishedInfo");
        String r0 = g(r9);
        if (r9.c() != 3) goto L18;
        e0 r1 = r9.e();
        if (this.b.isDebuggable() == false) goto L11;
        r("close!!!!!  url = " + r0);
        r("close!!!!!  getMetrics = " + r9.d());
        StringBuilder r4 = new StringBuilder();
        r4.append("close!!!!!  code = ");
        if (r1 == null) goto L9;
        int r5 = r1.c();
    L10:
        r4.append(r5);
        r(r4.toString());
        goto L11
    L9:
        r5 = -1;
    L11:
        if (r1 != null) goto L13;
        return;
    L13:
        if (r1.c() == 200) goto L15;
        int r6 = 0;
    L16:
        int r3 = r1.c();
        CancelException r7 = null;
    L17:
        q(r9, r3, r7, r0, r6);
        return;
    L15:
        r6 = 1;
        goto L16
    L18:
        CancelException r8 = null;
        if (r9.c() == 0) goto L30;
        if (r9.c() == 2) goto L30;
        if (r9.c() != 1) goto L47;
        Exception r2 = r9.b();
        if (r2 != null) goto L28;
        r2 = new UnknownException(null);
    L28:
        Exception r10 = r2;
        q(r9, f.a.a(r10), r10, r0, 1);
        m(r0, r10);
        return;
    L47:
        return;
    L30:
        if (r9.c() != 2) goto L32;
        boolean r11 = true;
    L33:
        e0 r12 = r9.e();
        if (r11 == false) goto L36;
        int r13 = 32;
    L39:
        if (r11 == false) goto L41;
        r8 = new CancelException(null, 1, null);
    L41:
        if (r11 == false) goto L43;
        int r14 = 2;
    L44:
        r3 = r13;
        r7 = r8;
        r6 = r14;
        goto L17
    L43:
        r14 = 0;
        goto L44
    L36:
        if (r12 == null) goto L38;
        r13 = r12.c();
        goto L39
    L38:
        r13 = 31;
        goto L39
    L32:
        r11 = false;
        goto L33
    }
}
