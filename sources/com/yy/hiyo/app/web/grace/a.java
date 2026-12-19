package com.yy.hiyo.app.web.grace;

import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public interface a {

    /* JADX INFO: renamed from: com.yy.hiyo.app.web.grace.a$a, reason: collision with other inner class name */
    public static final class C1048a {
        @NotNull
        public static HashMap<String, String> a(@NotNull a r0, @NotNull WebResourceRequest r1) {
            Intrinsics.checkNotNullParameter(r1, "webRequest");
            String r2 = b.b(r1);
            if (r2 == null) goto L6;
            return b.a(r2);
        L6:
            return new HashMap();
        }
    }

    @NotNull
    IWebResType a();

    @Nullable
    WebResourceResponse b(@NotNull String r1, @NotNull WebResourceRequest r2, @Nullable String r3);
}
