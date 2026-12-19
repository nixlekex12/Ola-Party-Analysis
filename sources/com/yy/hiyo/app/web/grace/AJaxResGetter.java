package com.yy.hiyo.app.web.grace;

import android.webkit.CookieManager;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import com.hiyo.grace.Grace;
import com.hiyo.grace.Request;
import com.hiyo.grace.components.dispatcher.BizScenc;
import com.hiyo.grace.d0;
import com.hiyo.grace.r1;
import com.hiyo.grace.s1;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.logger.m;
import com.yy.base.okhttp.g;
import com.yy.base.utils.p1;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.r;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import kotlin.text.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class AJaxResGetter implements com.yy.hiyo.app.web.grace.a {

    @NotNull
    private final String a;

    @NotNull
    private final j b;

    public static final class a extends Request.a<s1> {
        a() {
        }
    }

    public AJaxResGetter() {
        this.a = "AjaxResGetter";
        this.b = k.b(AJaxResGetter$isEnableCache$2.INSTANCE);
    }

    private final boolean c() {
        return ((Boolean) this.b.getValue()).booleanValue();
    }

    @Override // com.yy.hiyo.app.web.grace.a
    @NotNull
    public IWebResType a() {
        return IWebResType.HTTP;
    }

    @Override // com.yy.hiyo.app.web.grace.a
    @Nullable
    public WebResourceResponse b(@NotNull String r13, @NotNull WebResourceRequest r14, @Nullable String r15) {
        Intrinsics.checkNotNullParameter(r13, RemoteMessageConst.Notification.URL);
        Intrinsics.checkNotNullParameter(r14, "webRequest");
        Grace r0 = g.r();
        Request.a<s1> r3 = new a().url(r13).tag(new WebDispatchController.b()).group(BizScenc.WEB).enableCache(c()).addHeader(r14.getRequestHeaders());     // Catch: Throwable -> L87
        boolean r5 = true;
        if (r14.getRequestHeaders().containsKey("Cookie") == true) goto L14;
        String r4 = CookieManager.getInstance().getCookie(r13);     // Catch: Throwable -> L87
        if (r4 != null) goto L8;
    L11:
        boolean r6 = true;
    L12:
        if (r6 == true) goto L14;
        Intrinsics.checkNotNullExpressionValue(r4, "cookie");     // Catch: Throwable -> L87
        r3.header("Cookie", r4);     // Catch: Throwable -> L87
        goto L14
    L8:
        if (r4.length() == 0) goto L11;
        r6 = false;
    L14:
        r1 r16 = r0.S(r3.build()).execute();     // Catch: Throwable -> L87
        if (r16 != null) goto L17;
    L19:
        boolean r1 = false;
    L20:
        if (r1 == false) goto L89;
        s1 r2 = (s1) r16.c();     // Catch: Throwable -> L87
        if (r2 == null) goto L89;
        String r7 = r14.getRequestHeaders().get("Accept");     // Catch: Throwable -> L87
        String r17 = r14.getRequestHeaders().get("encoding");     // Catch: Throwable -> L87
        if (r17 != null) goto L26;
        r17 = "utf-8";
    L26:
        com.hiyo.grace.a r8 = r16.j();     // Catch: Throwable -> L87
        if (r8 == null) goto L29;
        Map<String, List<String>> r9 = r8.d();     // Catch: Throwable -> L87
    L30:
        if (r9 == null) goto L32;
        List<String> r10 = r9.get("content-type");     // Catch: Throwable -> L87
    L33:
        if (r10 != null) goto L35;
    L38:
        boolean r11 = true;
    L39:
        if (r11 == true) goto L49;
        r7 = (String) r.h0(r10);     // Catch: Throwable -> L87
        List r12 = h.J0(r7, new String[]{";"}, false, 0, 6, null);     // Catch: Throwable -> L87
        if (r12.size() <= 1) goto L56;
        r7 = (String) r.h0(r12);     // Catch: Throwable -> L87
        if (h.P((String) r12.get(1), "charset=", false, 2, null) == false) goto L47;
        String r18 = (String) r12.get(1);     // Catch: Throwable -> L87
        String r19 = "charset=";
        String r20 = "";
    L45:
        r17 = h.J(r18, r19, r20, false, 4, null);     // Catch: Throwable -> L87
        goto L56
    L47:
        if (h.P((String) r12.get(1), " charset=", false, 2, null) == false) goto L56;
        r18 = (String) r12.get(1);     // Catch: Throwable -> L87
        r19 = " charset=";
        r20 = "";
    L56:
        if (r7 != null) goto L58;
        r7 = "*/*";
    L58:
        String r21 = r7;
        if (r9 == null) goto L81;
        HashMap r22 = new HashMap();     // Catch: Throwable -> L87
        Iterator<Map.Entry<String, List<String>>> r23 = r9.entrySet().iterator();     // Catch: Throwable -> L87
    L62:
        if (r23.hasNext() == false) goto L68;
        Map.Entry<String, List<String>> r24 = r23.next();     // Catch: Throwable -> L87
        String r25 = r24.getKey();     // Catch: Throwable -> L87
        List<String> r26 = r24.getValue();     // Catch: Throwable -> L87
        if ((!r26.isEmpty()) == false) goto L62;
        r22.put(r25, r.h0(r26));     // Catch: Throwable -> L87
        if (p1.n("Set-Cookie", r25) == false) goto L62;
        CookieManager r27 = CookieManager.getInstance();     // Catch: Throwable -> L87
        r27.setAcceptCookie(true);     // Catch: Throwable -> L87
        r27.setCookie(r13, (String) r.h0(r26));     // Catch: Throwable -> L87
        r27.flush();     // Catch: Throwable -> L87
        goto L62
    L68:
        String r110 = r16.i();     // Catch: Throwable -> L87
        if (r110 != null) goto L71;
    L75:
        r110 = "OK";
    L76:
        String r28 = r110;
        int r111 = r16.e();     // Catch: Throwable -> L87
        com.hiyo.grace.common.d r29 = r2.a();     // Catch: Throwable -> L87
        if (r29 == null) goto L79;
        InputStream r30 = d0.a(r29);     // Catch: Throwable -> L87
    L80:
        WebResourceResponse r112 = new WebResourceResponse(r21, r17, r111, r28, r22, r30);     // Catch: Throwable -> L87
    L86:
        return r112;
    L79:
        r30 = null;
        goto L80
    L71:
        if (h.f1(r110).toString().length() == 0) goto L74;
        r5 = false;
    L74:
        if (r5 == false) goto L76;
    L81:
        com.hiyo.grace.common.d r113 = r2.a();     // Catch: Throwable -> L87
        if (r113 == null) goto L84;
        InputStream r114 = d0.a(r113);     // Catch: Throwable -> L87
    L85:
        r112 = new WebResourceResponse(r21, r17, r114);     // Catch: Throwable -> L87
        goto L86
    L84:
        r114 = null;
        goto L85
    L49:
        if (r7 == null) goto L51;
        List r31 = h.J0(r7, new String[]{","}, false, 0, 6, null);     // Catch: Throwable -> L87
    L52:
        if (r31 == null) goto L56;
        if (r31.size() <= 1) goto L56;
        r7 = (String) r.h0(r31);     // Catch: Throwable -> L87
        goto L56
    L51:
        r31 = null;
        goto L52
    L35:
        if (r10.isEmpty() == true) goto L38;
        r11 = false;
        goto L39
    L32:
        r10 = null;
        goto L33
    L29:
        r9 = null;
    L89:
        return null;
    L17:
        if (r16.h() != true) goto L19;
        r1 = true;
    L87:
        th = move-exception;
        m.c(this.a, "get res error", th, new Object[0]);
        goto L89
    }
}
