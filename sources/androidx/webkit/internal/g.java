package androidx.webkit.internal;

import android.content.pm.PackageInfo;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes.dex */
@RequiresApi
public class g {
    @NonNull
    @DoNotInline
    public static PackageInfo a() {
        return c.a();
    }

    @DoNotInline
    public static boolean b(@NonNull WebSettings r0) {
        return b.a(r0);
    }

    @Nullable
    @DoNotInline
    public static WebChromeClient c(@NonNull WebView r0) {
        return d.a(r0);
    }

    @Nullable
    @DoNotInline
    public static WebViewClient d(@NonNull WebView r0) {
        return e.a(r0);
    }

    @DoNotInline
    public static void e(@NonNull WebSettings r0, boolean r1) {
        f.a(r0, r1);
    }
}
