package androidx.webkit.internal;

import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewRenderProcess;
import android.webkit.WebViewRenderProcessClient;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
@RequiresApi
public class v {
    @DoNotInline
    @Deprecated
    public static int a(@NonNull WebSettings r0) {
        return u.a(r0);
    }

    @Nullable
    @DoNotInline
    public static WebViewRenderProcess b(@NonNull WebView r0) {
        return p.a(r0);
    }

    @Nullable
    @DoNotInline
    public static WebViewRenderProcessClient c(@NonNull WebView r0) {
        return t.a(r0);
    }

    @DoNotInline
    @Deprecated
    public static void d(@NonNull WebSettings r0, int r1) {
        q.a(r0, r1);
    }

    @DoNotInline
    public static void e(@NonNull WebView r1, @Nullable androidx.webkit.e r2) {
        if (r2 == null) goto L4;
        j0 r0 = new j0(r2);
    L5:
        r.a(r1, r0);
        return;
    L4:
        r0 = null;
        goto L5
    }

    @DoNotInline
    public static void f(@NonNull WebView r1, @NonNull Executor r2, @Nullable androidx.webkit.e r3) {
        if (r3 == null) goto L4;
        j0 r0 = new j0(r3);
    L5:
        o.a(r1, r2, r0);
        return;
    L4:
        r0 = null;
        goto L5
    }

    @DoNotInline
    public static boolean g(@NonNull WebViewRenderProcess r0) {
        return s.a(r0);
    }
}
