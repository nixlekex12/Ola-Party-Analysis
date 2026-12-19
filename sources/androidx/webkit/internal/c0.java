package androidx.webkit.internal;

import androidx.annotation.NonNull;
import java.lang.reflect.InvocationHandler;
import org.chromium.support_lib_boundary.WebMessagePortBoundaryInterface;

/* JADX INFO: loaded from: classes.dex */
public class c0 extends androidx.webkit.b {
    private WebMessagePortBoundaryInterface a;

    public c0(@NonNull InvocationHandler r2) {
        this.a = (WebMessagePortBoundaryInterface) org.chromium.support_lib_boundary.util.a.a(WebMessagePortBoundaryInterface.class, r2);
    }
}
