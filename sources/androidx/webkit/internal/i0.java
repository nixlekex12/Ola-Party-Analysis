package androidx.webkit.internal;

import android.annotation.SuppressLint;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.lang.reflect.InvocationHandler;
import java.util.concurrent.Executor;
import org.chromium.support_lib_boundary.WebViewRendererClientBoundaryInterface;

/* JADX INFO: loaded from: classes.dex */
public class i0 implements WebViewRendererClientBoundaryInterface {
    private static final String[] c = null;
    private final Executor a;
    private final androidx.webkit.e b;

    class a implements Runnable {
        final /* synthetic */ androidx.webkit.e a;
        final /* synthetic */ WebView b;
        final /* synthetic */ androidx.webkit.d c;
        final /* synthetic */ i0 d;

        a(i0 r1, androidx.webkit.e r2, WebView r3, androidx.webkit.d r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.b(this.b, this.c);
        }
    }

    class b implements Runnable {
        final /* synthetic */ androidx.webkit.e a;
        final /* synthetic */ WebView b;
        final /* synthetic */ androidx.webkit.d c;
        final /* synthetic */ i0 d;

        b(i0 r1, androidx.webkit.e r2, WebView r3, androidx.webkit.d r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.a(this.b, this.c);
        }
    }

    static {
        c = new String[]{"WEB_VIEW_RENDERER_CLIENT_BASIC_USAGE"};
    }

    @SuppressLint({"LambdaLast"})
    public i0(@Nullable Executor r1, @Nullable androidx.webkit.e r2) {
        this.a = r1;
        this.b = r2;
    }

    @Override // org.chromium.support_lib_boundary.FeatureFlagHolderBoundaryInterface
    @NonNull
    public final String[] getSupportedFeatures() {
        return c;
    }

    @Override // org.chromium.support_lib_boundary.WebViewRendererClientBoundaryInterface
    public final void onRendererResponsive(@NonNull WebView r4, @NonNull InvocationHandler r5) {
        k0 r6 = k0.b(r5);
        androidx.webkit.e r0 = this.b;
        Executor r1 = this.a;
        if (r1 != null) goto L5;
        r0.a(r4, r6);
        return;
    L5:
        r1.execute(new b(this, r0, r4, r6));
    }

    @Override // org.chromium.support_lib_boundary.WebViewRendererClientBoundaryInterface
    public final void onRendererUnresponsive(@NonNull WebView r4, @NonNull InvocationHandler r5) {
        k0 r6 = k0.b(r5);
        androidx.webkit.e r0 = this.b;
        Executor r1 = this.a;
        if (r1 != null) goto L5;
        r0.b(r4, r6);
        return;
    L5:
        r1.execute(new a(this, r0, r4, r6));
    }
}
