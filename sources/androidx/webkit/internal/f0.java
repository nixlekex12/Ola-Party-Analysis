package androidx.webkit.internal;

import android.annotation.SuppressLint;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.lang.reflect.InvocationHandler;
import java.util.concurrent.Executor;
import org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface;

/* JADX INFO: loaded from: classes.dex */
public class f0 {
    WebViewProviderBoundaryInterface a;

    public f0(@NonNull WebViewProviderBoundaryInterface r1) {
        this.a = r1;
    }

    public void a(@NonNull String r3, @NonNull String[] r4, @NonNull androidx.webkit.c.a r5) {
        this.a.addWebMessageListener(r3, r4, org.chromium.support_lib_boundary.util.a.c(new b0(r5)));
    }

    public void b(@NonNull String r2) {
        this.a.removeWebMessageListener(r2);
    }

    public void c(boolean r2) {
        this.a.setAudioMuted(r2);
    }

    @SuppressLint({"LambdaLast"})
    public void d(@Nullable Executor r2, @Nullable androidx.webkit.e r3) {
        if (r3 == null) goto L4;
        InvocationHandler r4 = org.chromium.support_lib_boundary.util.a.c(new i0(r2, r3));
    L5:
        this.a.setWebViewRendererClient(r4);
        return;
    L4:
        r4 = null;
        goto L5
    }
}
