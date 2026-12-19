package com.inmobi.media;

import android.os.Build;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class jf extends WebViewClient {
    public jf() {
    }

    @Override // android.webkit.WebViewClient
    public boolean onRenderProcessGone(@NotNull WebView r7, @Nullable RenderProcessGoneDetail r8) {
        Intrinsics.checkNotNullParameter(r7, "view");
        Intrinsics.checkNotNullParameter(r7, "view");
        Intrinsics.checkNotNullParameter("safe_web_view", "source");
        boolean r4 = false;
        if (Build.VERSION.SDK_INT >= 26) goto L5;
        return false;
    L5:
        Pair[] r2 = new Pair[2];
        r2[0] = kotlin.o.a("source", "safe_web_view");
        if (r8 == null) goto L9;
        r4 = com.applovin.impl.adview.f0.a(r8);
    L9:
        r2[1] = kotlin.o.a("isCrashed", Boolean.valueOf(r4));
        fd.a("WebViewRenderProcessGoneEvent", kotlin.collections.j0.m(r2), null, 4);
        r7.destroy();
        return true;
    }
}
