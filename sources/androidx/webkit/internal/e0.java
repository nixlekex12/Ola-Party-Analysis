package androidx.webkit.internal;

import android.os.Build;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;

/* JADX INFO: loaded from: classes.dex */
public class e0 {

    private static class a {
        static final g0 a = null;

        static {
            a = e0.a();
        }
    }

    @NonNull
    static g0 a() {
        goto L9
    L4:
        return new h0((WebViewProviderFactoryBoundaryInterface) org.chromium.support_lib_boundary.util.a.a(WebViewProviderFactoryBoundaryInterface.class, b()));
    L13:
        e = move-exception;
        throw new RuntimeException(e);
    L5:
        e = move-exception;
        throw new RuntimeException(e);
    L10:
        e = move-exception;
        throw new RuntimeException(e);
    L9:
        return new x();
    }

    private static InvocationHandler b() throws IllegalAccessException, InvocationTargetException, ClassNotFoundException, NoSuchMethodException {
        return (InvocationHandler) Class.forName("org.chromium.support_lib_glue.SupportLibReflectionUtil", false, d()).getDeclaredMethod("createWebViewProviderFactory", new Class[0]).invoke(null, new Object[0]);
    }

    @NonNull
    public static g0 c() {
        return a.a;
    }

    @NonNull
    public static ClassLoader d() {
        if (Build.VERSION.SDK_INT < 28) goto L7;
        return n.b();
    L7:
        return e().getClass().getClassLoader();
    }

    private static Object e() {
        Method r0 = WebView.class.getDeclaredMethod("getFactory", new Class[0]);     // Catch: IllegalAccessException -> L4 InvocationTargetException -> L7 NoSuchMethodException -> L10
        r0.setAccessible(true);     // Catch: IllegalAccessException -> L4 InvocationTargetException -> L7 NoSuchMethodException -> L10
        return r0.invoke(null, new Object[0]);
    L4:
        e = move-exception;
        throw new RuntimeException(e);
    L10:
        e = move-exception;
        throw new RuntimeException(e);
    L7:
        e = move-exception;
        throw new RuntimeException(e);
    }
}
