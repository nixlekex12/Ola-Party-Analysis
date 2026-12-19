package com.yy.hiyo.app.web.grace;

import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import com.hiyo.grace.Request;
import com.hiyo.grace.components.dispatcher.BizScenc;
import com.hiyo.grace.d0;
import com.hiyo.grace.r1;
import com.hiyo.grace.s1;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.logger.m;
import com.yy.base.okhttp.g;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.n;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class d implements com.yy.hiyo.app.web.grace.a {

    public static final class a extends Request.a<s1> {
        a() {
        }
    }

    public d() {
    }

    private final WebResourceResponse d(String r4, Map<String, String> r5) {
        File r6 = com.yy.hiyo.app.web.d.a.b(r4);
        boolean r0 = true;
        if (r6 != null) goto L5;
    L7:
        r0 = false;
    L8:
        if (r0 == false) goto L11;
        r5.put("content-type", "application/octet-stream");
        WebResourceResponse r1 = new WebResourceResponse("application/octet-stream", "", new FileInputStream(r6));
        r1.setResponseHeaders(r5);
        return r1;
    L11:
        return null;
    L5:
        if (r6.exists() != true) goto L7;
        goto L7
    }

    @Override // com.yy.hiyo.app.web.grace.a
    @NotNull
    public IWebResType a() {
        return IWebResType.RES_FILE;
    }

    @Override // com.yy.hiyo.app.web.grace.a
    @Nullable
    public WebResourceResponse b(@NotNull String r5, @NotNull WebResourceRequest r6, @Nullable String r7) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.Notification.URL);
        Intrinsics.checkNotNullParameter(r6, "webRequest");
        Result.a r1 = Result.Companion;     // Catch: Throwable -> L29
        HashMap<String, String> r2 = c(r6);     // Catch: Throwable -> L29
        WebResourceResponse r3 = d(r5, r2);     // Catch: Throwable -> L29
        if (r3 != null) goto L28;
        Request<s1> r8 = new a().url(r5).tag(new WebDispatchController.b()).group(BizScenc.WEB).addHeader(r6.getRequestHeaders()).build();     // Catch: Throwable -> L29
        r1 r9 = g.r().S(r8).execute();     // Catch: Throwable -> L29
        boolean r4 = true;
        if (r9 != null) goto L8;
    L10:
        r4 = false;
    L11:
        if (r4 == false) goto L26;
        s1 r10 = (s1) r9.c();     // Catch: Throwable -> L29
        if (r10 == null) goto L39;
        com.hiyo.grace.common.d r11 = r10.a();     // Catch: Throwable -> L29
        if (r11 == null) goto L40;
        InputStream r12 = d0.a(r11);     // Catch: Throwable -> L29
        if (r12 == null) goto L41;
        com.yy.hiyo.app.web.d.a.c(r5, r12, false);     // Catch: Throwable -> L21
        WebResourceResponse r13 = d(r5, r2);     // Catch: Throwable -> L21
        kotlin.io.b.a(r12, null);     // Catch: Throwable -> L29
        return r13;
    L21:
        th = move-exception;
        throw th;     // Catch: Throwable -> L23
    L23:
        th = move-exception;
        kotlin.io.b.a(r12, th);     // Catch: Throwable -> L29
        throw th;     // Catch: Throwable -> L29
    L41:
        return null;
    L40:
        return null;
    L39:
        return null;
    L26:
        return null;
    L8:
        if (r9.h() != true) goto L10;
    L28:
        return r3;
    L29:
        th = move-exception;
        Result.a r14 = Result.Companion;
        Throwable r15 = Result.m829exceptionOrNullimpl(Result.m826constructorimpl(n.a(th)));
        if (r15 == null) goto L33;
        m.c("StaticResGetter", "get res error", r15, new Object[0]);
    L33:
        return null;
    }

    @NotNull
    public HashMap<String, String> c(@NotNull WebResourceRequest r1) {
        return com.yy.hiyo.app.web.grace.a.C1048a.a(this, r1);
    }
}
