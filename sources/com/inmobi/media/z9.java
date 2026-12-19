package com.inmobi.media;

import android.webkit.WebSettings;
import android.webkit.WebView;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final class z9 implements Runnable {

    @NotNull
    public final WeakReference<WebView> a;

    public z9(@NotNull WebView r2) {
        Intrinsics.checkNotNullParameter(r2, "webView");
        this.a = new WeakReference(r2);
    }

    @Override // java.lang.Runnable
    public void run() {
        WebView r0 = this.a.get();
        if (r0 != null) goto L5;
        WebSettings r1 = null;
    L6:
        if (r1 == null) goto L10;
        r1.setBlockNetworkLoads(true);
        return;
    L10:
        return;
    L5:
        r1 = r0.getSettings();
        goto L6
    }
}
