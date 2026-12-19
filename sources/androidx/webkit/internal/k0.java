package androidx.webkit.internal;

import android.webkit.WebViewRenderProcess;
import androidx.annotation.NonNull;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationHandler;
import java.util.WeakHashMap;
import java.util.concurrent.Callable;
import org.chromium.support_lib_boundary.WebViewRendererBoundaryInterface;

/* JADX INFO: loaded from: classes.dex */
public class k0 extends androidx.webkit.d {
    private static final WeakHashMap<WebViewRenderProcess, k0> c = null;
    private WebViewRendererBoundaryInterface a;
    private WeakReference<WebViewRenderProcess> b;

    class a implements Callable<Object> {
        final /* synthetic */ WebViewRendererBoundaryInterface a;

        a(WebViewRendererBoundaryInterface r1) {
            this.a = r1;
        }

        @Override // java.util.concurrent.Callable
        public Object call() {
            return new k0(this.a);
        }
    }

    static {
        c = new WeakHashMap();
    }

    public k0(@NonNull WebViewRenderProcess r2) {
        this.b = new WeakReference(r2);
    }

    public k0(@NonNull WebViewRendererBoundaryInterface r1) {
        this.a = r1;
    }

    @NonNull
    public static k0 a(@NonNull WebViewRenderProcess r2) {
        WeakHashMap<WebViewRenderProcess, k0> r0 = c;
        k0 r1 = r0.get(r2);
        if (r1 == null) goto L5;
        return r1;
    L5:
        k0 r3 = new k0(r2);
        r0.put(r2, r3);
        return r3;
    }

    @NonNull
    public static k0 b(@NonNull InvocationHandler r1) {
        WebViewRendererBoundaryInterface r2 = (WebViewRendererBoundaryInterface) org.chromium.support_lib_boundary.util.a.a(WebViewRendererBoundaryInterface.class, r1);
        return (k0) r2.getOrCreatePeer(new a(r2));
    }
}
