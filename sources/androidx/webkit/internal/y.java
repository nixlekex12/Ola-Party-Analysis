package androidx.webkit.internal;

import androidx.annotation.NonNull;
import java.lang.reflect.InvocationHandler;
import java.util.concurrent.Callable;
import org.chromium.support_lib_boundary.JsReplyProxyBoundaryInterface;

/* JADX INFO: loaded from: classes.dex */
public class y extends androidx.webkit.a {
    private JsReplyProxyBoundaryInterface a;

    class a implements Callable<Object> {
        final /* synthetic */ JsReplyProxyBoundaryInterface a;

        a(JsReplyProxyBoundaryInterface r1) {
            this.a = r1;
        }

        @Override // java.util.concurrent.Callable
        public Object call() {
            return new y(this.a);
        }
    }

    public y(@NonNull JsReplyProxyBoundaryInterface r1) {
        this.a = r1;
    }

    @NonNull
    public static y a(@NonNull InvocationHandler r1) {
        JsReplyProxyBoundaryInterface r2 = (JsReplyProxyBoundaryInterface) org.chromium.support_lib_boundary.util.a.a(JsReplyProxyBoundaryInterface.class, r1);
        return (y) r2.getOrCreatePeer(new a(r2));
    }
}
