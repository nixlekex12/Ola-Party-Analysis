package com.yy.hiyo.app.web.grace;

import android.webkit.WebResourceRequest;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.collections.j0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.o;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class b {
    @NotNull
    public static final HashMap<String, String> a(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "origin");
        return j0.j(new Pair[]{o.a("access-control-allow-credentials", "true"), o.a("access-control-allow-headers", "Content-Type, Content-Length, Accept-Encoding, X-CSRF-IsCheckToken, Authorization"), o.a("access-control-allow-methods", "POST, GET, OPTIONS, PUT, DELETE"), o.a("access-control-allow-origin", r3), o.a("access-control-expose-headers", "X-Trace-Id"), o.a("access-control-max-age", "600")});
    }

    @Nullable
    public static final String b(@NotNull WebResourceRequest r2) {
        Intrinsics.checkNotNullParameter(r2, "webRequest");
        String r0 = r2.getRequestHeaders().get("Origin");
        if (r0 == null) goto L5;
        return r0;
    L5:
        return r2.getRequestHeaders().get("origin");
    }
}
