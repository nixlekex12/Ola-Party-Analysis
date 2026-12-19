package com.vungle.ads.internal.platform;

import android.content.Context;
import android.util.AndroidRuntimeException;
import android.webkit.WebSettings;
import com.vungle.ads.internal.util.o;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class e {

    @NotNull
    public static final a Companion = null;
    private static final String TAG = null;

    @NotNull
    private final Context context;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        Companion = new a(null);
        TAG = e.class.getSimpleName();
    }

    public e(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        this.context = r2;
    }

    public final void getUserAgent(@NotNull androidx.core.util.a<String> r4) {
        Intrinsics.checkNotNullParameter(r4, "consumer");
        r4.accept(WebSettings.getDefaultUserAgent(this.context));     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        if ((e instanceof AndroidRuntimeException) == false) goto L9;
        o.a r0 = o.Companion;
        String r1 = TAG;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r0.e(r1, "WebView could be missing here");
    L9:
        r4.accept(null);
    }
}
