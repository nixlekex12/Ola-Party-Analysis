package com.yy.hiyo.app.web.grace;

import android.content.Context;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import com.hiyo.hgimage.HgImageLoader;
import com.hiyo.hgimage.api.ImgTransformFormat;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.g;
import java.io.File;
import java.io.FileInputStream;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class c implements a {
    public c() {
    }

    @Override // com.yy.hiyo.app.web.grace.a
    @NotNull
    public IWebResType a() {
        return IWebResType.IMAGE;
    }

    @Override // com.yy.hiyo.app.web.grace.a
    @Nullable
    public WebResourceResponse b(@NotNull String r3, @NotNull WebResourceRequest r4, @Nullable String r5) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.URL);
        Intrinsics.checkNotNullParameter(r4, "webRequest");
        Context r6 = g.b;
        Intrinsics.checkNotNullExpressionValue(r6, "sApplicationContext");
        File r7 = HgImageLoader.r(r6).l(r3).c().j(ImgTransformFormat.WEBP).o();
        if (r7 != null) goto L6;
        return null;
    L6:
        WebResourceResponse r8 = new WebResourceResponse("application/octet-stream", "", new FileInputStream(r7));
        r8.setResponseHeaders(c(r4));
        return r8;
    }

    @NotNull
    public HashMap<String, String> c(@NotNull WebResourceRequest r1) {
        return a.C1048a.a(this, r1);
    }
}
