package androidx.webkit.internal;

import android.webkit.WebView;
import android.webkit.WebViewRenderProcess;
import android.webkit.WebViewRenderProcessClient;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes.dex */
@RequiresApi
public class j0 extends WebViewRenderProcessClient {
    private androidx.webkit.e a;

    public j0(@NonNull androidx.webkit.e r1) {
        this.a = r1;
    }

    public void onRenderProcessResponsive(@NonNull WebView r2, @Nullable WebViewRenderProcess r3) {
        this.a.a(r2, k0.a(r3));
    }

    public void onRenderProcessUnresponsive(@NonNull WebView r2, @Nullable WebViewRenderProcess r3) {
        this.a.b(r2, k0.a(r3));
    }
}
