package com.inmobi.media;

import android.content.Context;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.inmobi.media.if, reason: invalid class name */
/* JADX INFO: loaded from: classes4.dex */
public final class Cif {

    @NotNull
    public final ea a;

    @NotNull
    public final WebViewClient b;

    @Nullable
    public a c;

    /* JADX INFO: renamed from: com.inmobi.media.if$a */
    public final class a extends WebView {

        @JvmField
        public boolean a;

        public a(Cif r2, @NotNull Context r3) {
            Intrinsics.checkNotNullParameter(r2, "this$0");
            Intrinsics.checkNotNullParameter(r3, "context");
            super(r3);
        }

        @Override // android.webkit.WebView
        public void destroy() {
            this.a = true;
            super.destroy();
        }
    }

    public Cif(@NotNull ea r2, @NotNull WebViewClient r3) {
        Intrinsics.checkNotNullParameter(r2, "mNetworkRequest");
        Intrinsics.checkNotNullParameter(r3, "mWebViewClient");
        this.a = r2;
        this.b = r3;
    }
}
