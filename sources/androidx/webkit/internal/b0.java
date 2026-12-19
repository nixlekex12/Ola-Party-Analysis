package androidx.webkit.internal;

import android.net.Uri;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import androidx.webkit.WebMessageCompat;
import java.lang.reflect.InvocationHandler;
import org.chromium.support_lib_boundary.WebMessageBoundaryInterface;
import org.chromium.support_lib_boundary.WebMessageListenerBoundaryInterface;

/* JADX INFO: loaded from: classes.dex */
public class b0 implements WebMessageListenerBoundaryInterface {
    private androidx.webkit.c.a a;

    public b0(@NonNull androidx.webkit.c.a r1) {
        this.a = r1;
    }

    @Override // org.chromium.support_lib_boundary.FeatureFlagHolderBoundaryInterface
    @NonNull
    public String[] getSupportedFeatures() {
        return new String[]{"WEB_MESSAGE_LISTENER", "WEB_MESSAGE_ARRAY_BUFFER"};
    }

    @Override // org.chromium.support_lib_boundary.WebMessageListenerBoundaryInterface
    public void onPostMessage(@NonNull WebView r7, @NonNull InvocationHandler r8, @NonNull Uri r9, boolean r10, @NonNull InvocationHandler r11) {
        WebMessageCompat r2 = a0.b((WebMessageBoundaryInterface) org.chromium.support_lib_boundary.util.a.a(WebMessageBoundaryInterface.class, r8));
        if (r2 == null) goto L6;
        y r5 = y.a(r11);
        this.a.onPostMessage(r7, r2, r9, r10, r5);
        return;
    }
}
