package androidx.webkit;

import android.annotation.SuppressLint;
import android.content.pm.PackageInfo;
import android.net.Uri;
import android.os.Build;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.UiThread;
import androidx.webkit.internal.d0;
import androidx.webkit.internal.e0;
import androidx.webkit.internal.f0;
import androidx.webkit.internal.g;
import androidx.webkit.internal.g0;
import androidx.webkit.internal.v;
import java.lang.reflect.InvocationTargetException;
import java.util.Set;
import org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface;

/* JADX INFO: loaded from: classes.dex */
public class c {
    private static final Uri a = null;
    private static final Uri b = null;

    public interface a {
        @UiThread
        void onPostMessage(@NonNull WebView r1, @NonNull WebMessageCompat r2, @NonNull Uri r3, boolean r4, @NonNull androidx.webkit.a r5);
    }

    static {
        a = Uri.parse("*");
        b = Uri.parse("");
    }

    public static void a(@NonNull WebView r1, @NonNull String r2, @NonNull Set<String> r3, @NonNull a r4) {
        if (d0.U.c() == false) goto L7;
        f(r1).a(r2, (String[]) r3.toArray(new String[0]), r4);
        return;
    L7:
        throw d0.a();
    }

    private static WebViewProviderBoundaryInterface b(WebView r1) {
        return d().createWebView(r1);
    }

    @Nullable
    @RestrictTo
    public static PackageInfo c() {
        if (Build.VERSION.SDK_INT >= 26) goto L5;
        return e();
    L8:
        return null;
    L5:
        return g.a();
    }

    private static g0 d() {
        return e0.c();
    }

    @SuppressLint({"PrivateApi"})
    private static PackageInfo e() throws ClassNotFoundException, NoSuchMethodException, InvocationTargetException, IllegalAccessException {
        return (PackageInfo) Class.forName("android.webkit.WebViewFactory").getMethod("getLoadedPackageInfo", new Class[0]).invoke(null, new Object[0]);
    }

    private static f0 f(WebView r1) {
        return new f0(b(r1));
    }

    public static boolean g() {
        if (d0.R.c() == false) goto L7;
        return d().getStatics().isMultiProcessEnabled();
    L7:
        throw d0.a();
    }

    public static void h(@NonNull WebView r1, @NonNull String r2) {
        if (d0.U.c() == false) goto L7;
        f(r1).b(r2);
        return;
    L7:
        throw d0.a();
    }

    public static void i(@NonNull WebView r1, boolean r2) {
        if (d0.f0.c() == false) goto L7;
        f(r1).c(r2);
        return;
    L7:
        throw d0.a();
    }

    public static void j(@NonNull WebView r2, @Nullable e r3) {
        androidx.webkit.internal.a.h r0 = d0.O;
        if (r0.b() == false) goto L6;
        v.e(r2, r3);
        return;
    L6:
        if (r0.c() == false) goto L10;
        f(r2).d(null, r3);
        return;
    L10:
        throw d0.a();
    }
}
