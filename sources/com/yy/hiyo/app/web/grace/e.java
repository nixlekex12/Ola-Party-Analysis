package com.yy.hiyo.app.web.grace;

import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.logger.m;
import com.yy.framework.core.ui.svga.i;
import java.io.File;
import java.io.FileInputStream;
import java.util.HashMap;
import kotlin.Result;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.n;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class e implements a {
    public e() {
    }

    @Override // com.yy.hiyo.app.web.grace.a
    @NotNull
    public IWebResType a() {
        return IWebResType.SVGA;
    }

    @Override // com.yy.hiyo.app.web.grace.a
    @Nullable
    public WebResourceResponse b(@NotNull String r4, @NotNull WebResourceRequest r5, @Nullable String r6) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.URL);
        Intrinsics.checkNotNullParameter(r5, "webRequest");
        File r7 = i.f(r4);
        if (r7 == null) goto L14;
        Result.a r8 = Result.Companion;     // Catch: Throwable -> L6
        WebResourceResponse r9 = new WebResourceResponse("application/octet-stream", "", new FileInputStream(r7));     // Catch: Throwable -> L6
        r9.setResponseHeaders(c(r5));     // Catch: Throwable -> L6
        return r9;
    L6:
        th = move-exception;
        Result.a r10 = Result.Companion;
        Throwable r11 = Result.m829exceptionOrNullimpl(Result.m826constructorimpl(n.a(th)));
        if (r11 == null) goto L15;
        m.c("SvgaResGetter", "get res error", r11, new Object[0]);
        return null;
    L15:
        return null;
    L14:
        return null;
    }

    @NotNull
    public HashMap<String, String> c(@NotNull WebResourceRequest r1) {
        return a.C1048a.a(this, r1);
    }
}
