package androidx.webkit.internal;

import android.webkit.WebView;
import androidx.annotation.NonNull;
import org.chromium.support_lib_boundary.DropDataContentProviderBoundaryInterface;
import org.chromium.support_lib_boundary.StaticsBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;

/* JADX INFO: loaded from: classes.dex */
public class h0 implements g0 {
    final WebViewProviderFactoryBoundaryInterface a;

    public h0(@NonNull WebViewProviderFactoryBoundaryInterface r1) {
        this.a = r1;
    }

    @Override // androidx.webkit.internal.g0
    @NonNull
    public String[] a() {
        return this.a.getSupportedFeatures();
    }

    @Override // androidx.webkit.internal.g0
    @NonNull
    public WebViewProviderBoundaryInterface createWebView(@NonNull WebView r3) {
        return (WebViewProviderBoundaryInterface) org.chromium.support_lib_boundary.util.a.a(WebViewProviderBoundaryInterface.class, this.a.createWebView(r3));
    }

    @Override // androidx.webkit.internal.g0
    @NonNull
    public DropDataContentProviderBoundaryInterface getDropDataProvider() {
        return (DropDataContentProviderBoundaryInterface) org.chromium.support_lib_boundary.util.a.a(DropDataContentProviderBoundaryInterface.class, this.a.getDropDataProvider());
    }

    @Override // androidx.webkit.internal.g0
    @NonNull
    public StaticsBoundaryInterface getStatics() {
        return (StaticsBoundaryInterface) org.chromium.support_lib_boundary.util.a.a(StaticsBoundaryInterface.class, this.a.getStatics());
    }
}
