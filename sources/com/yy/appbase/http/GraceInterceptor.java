package com.yy.appbase.http;

import com.hiyo.grace.Request;
import com.hiyo.grace.components.dispatcher.BizScenc;
import com.hiyo.grace.f0;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.p1;
import com.yy.base.utils.t1;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import okhttp3.Headers;
import okhttp3.Interceptor;
import okhttp3.Response;

/* JADX INFO: loaded from: classes5.dex */
public class GraceInterceptor implements com.yy.base.okhttp.g.r {
    public GraceInterceptor() {
    }

    private String checkGetNewUrl(String r4, String r5, boolean r6) {
        String r7 = t1.q(r4, r5);
        if (com.yy.base.g.f == false) goto L17;
        String r0 = "ihago";
        if (com.yy.base.utils.g.e() == false) goto L7;
        r0 = "ihago.net";
    L7:
        int r2 = r7.indexOf("?");
        if (r2 <= 0) goto L10;
        String r3 = r7.substring(0, r2);
    L12:
        if (r3.contains(r0) == false) goto L17;
        throw new IllegalArgumentException("在 ola 中使用 ihago.net");
    L10:
        r3 = r7;
    L17:
        if (r7.startsWith("http://") == false) goto L21;
        if (r6 == false) goto L21;
        r7 = t1.m(r7, r5);
    L21:
        if (com.yy.base.utils.g.e() == false) goto L26;
        if (r7 == null) goto L26;
        if (r7.contains("/ymicro/api") == true) goto L26;
        com.yy.base.logger.perf.a.a("Net_url:%s", new Object[]{r7});
    L26:
        com.yy.base.monitor.c.a.c(1, 0, r7, null).f();
        return r7;
    }

    @Override // com.hiyo.grace.q1
    public <T> Request<T> intercept(Request<T> r16) {
        Request.a<T> r0 = r16.H();
        Request.c r1 = r16.D();
        if (r1 == null) goto L5;
        int r2 = r1.group();
    L6:
        int r8 = r2;
        String r3 = r16.M();
        HashMap r9 = new HashMap();
        ArrayList r10 = new ArrayList(0);
        String r4 = com.hiyo.grace.bridge.d.d(r16.M());
        Object r5 = r16.J();
        if (com.yy.base.utils.g.e() == false) goto L9;
        String r6 = r16.F().toString();
    L10:
        boolean r7 = CommonHttpHeader.checkHttpHeaderUpdate(r3, r4, r5, r9, r10, r6, r8);
        f0 r11 = r16.F();
        if (r11 != null) goto L13;
    L15:
        boolean r12 = false;
    L16:
        if (r11 == null) goto L18;
        Set<String> r13 = r11.c();
    L19:
        Iterator r14 = r9.entrySet().iterator();
    L21:
        if (r14.hasNext() == false) goto L41;
        Map.Entry r15 = (Map.Entry) r14.next();
        if (r13 != null) goto L25;
    L37:
        boolean r17 = true;
    L38:
        if (r17 == false) goto L21;
        r0.header((String) r15.getKey(), (String) r15.getValue());
        goto L21
    L25:
        if (r13.isEmpty() == true) goto L37;
        if (r12 == false) goto L37;
        Iterator<String> r18 = r13.iterator();
    L29:
        if (r18.hasNext() == false) goto L37;
        String r19 = r18.next();
        if (r19 == null) goto L29;
        if (p1.g(r19, (String) r15.getKey()) == false) goto L29;
        if (r11.a(r19) == null) goto L29;
        r17 = false;
        goto L38
    L41:
        Iterator r20 = r10.iterator();
    L43:
        if (r20.hasNext() == false) goto L45;
        r0.removeHeader((String) r20.next());
        goto L43
    L45:
        r0.removeHeader("not_replace_custom_header");
        String r21 = checkGetNewUrl(r3, com.hiyo.grace.bridge.d.d(r16.M()), r7);
        if (p1.k(r3, r21) == false) goto L50;
        return r0.build();
    L50:
        return r0.url(r21).build();
    L18:
        r13 = null;
        goto L19
    L13:
        if (p1.k("1", r11.a("not_replace_custom_header")) == false) goto L15;
        r12 = true;
        goto L16
    L9:
        r6 = "";
        goto L10
    L5:
        r2 = BizScenc.NONE.group();
        goto L6
    }

    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain r17) throws IOException {
        okhttp3.Request r0 = r17.request();
        okhttp3.Request.Builder r1 = r0.newBuilder();
        String r2 = r0.url().toString();
        HashMap r10 = new HashMap();
        ArrayList r11 = new ArrayList(0);
        String r4 = r0.url().host();
        Object r5 = r0.tag();
        if (com.yy.base.utils.g.e() == false) goto L5;
        String r3 = r0.headers().toString();
    L6:
        boolean r6 = CommonHttpHeader.checkHttpHeaderUpdate(r2, r4, r5, r10, r11, r3, BizScenc.NONE.group());
        Headers r7 = r0.headers();
        if (r7 == null) goto L9;
        Set<String> r8 = r7.names();
    L11:
        if (r7 != null) goto L13;
    L15:
        boolean r9 = false;
    L16:
        Iterator r12 = r10.entrySet().iterator();
    L18:
        if (r12.hasNext() == false) goto L38;
        Map.Entry r13 = (Map.Entry) r12.next();
        if (r8 != null) goto L22;
    L34:
        boolean r14 = true;
    L35:
        if (r14 == false) goto L18;
        r1.header((String) r13.getKey(), (String) r13.getValue());
        goto L18
    L22:
        if (r8.isEmpty() == true) goto L34;
        if (r9 == false) goto L34;
        Iterator<String> r15 = r8.iterator();
    L26:
        if (r15.hasNext() == false) goto L34;
        String r16 = r15.next();
        if (r16 == null) goto L26;
        if (p1.g(r16, (String) r13.getKey()) == false) goto L26;
        if (r7.get(r16) == null) goto L26;
        r14 = false;
        goto L35
    L38:
        Iterator r18 = r11.iterator();
    L40:
        if (r18.hasNext() == false) goto L42;
        r1.removeHeader((String) r18.next());
        goto L40
    L42:
        r1.removeHeader("not_replace_custom_header");
        String r19 = checkGetNewUrl(r2, r0.url().host(), r6);
        if (p1.k(r2, r19) == false) goto L45;
        okhttp3.Request r20 = r1.build();
    L50:
        return r17.proceed(r20);
    L45:
        okhttp3.Request r21 = r1.url(r19).build();
        if (com.yy.base.g.f == false) goto L48;
        ToastUtils.q(com.yy.base.g.b, "URL域名替换，原始HOST：" + r21.url().host() + ", 新URL：" + r19, 1);
    L48:
        r20 = r21;
        goto L50
    L13:
        if (p1.k("1", r7.get("not_replace_custom_header")) == false) goto L15;
        r9 = true;
        goto L16
    L9:
        r8 = null;
        goto L11
    L5:
        r3 = "";
        goto L6
    }
}
