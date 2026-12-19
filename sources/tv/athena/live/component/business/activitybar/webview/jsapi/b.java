package tv.athena.live.component.business.activitybar.webview.jsapi;

import android.annotation.TargetApi;
import android.os.Handler;
import android.os.Looper;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import java.lang.ref.WeakReference;
import tv.athena.live.api.activitybar.service.IJsApiModule;
import tv.athena.live.api.activitybar.service.IJsSupportWebApi;

/* JADX INFO: loaded from: classes12.dex */
public class b {
    private WeakReference<WebView> a;
    private WeakReference<IJsSupportWebApi> b;
    private a c;
    private Handler d;

    public b(WebView r3, IJsSupportWebApi r4) {
        this.c = new a();
        this.d = new Handler(Looper.getMainLooper());
        if (r3 == null) goto L5;
        this.a = new WeakReference(r3);
    L5:
        if (r4 == null) goto L8;
        this.b = new WeakReference(r4);
        return;
    }

    public void a(IJsApiModule r2) {
        this.c.a(r2);
    }

    @TargetApi(11)
    public void b() {
        a r0 = this.c;
        if (r0 == null) goto L6;
        r0.c();
        return;
    }

    @JavascriptInterface
    public String invoke(String r7, String r8, String r9, String r10) {
        tv.athena.live.utils.a.f("JavaScriptInterface", "JavascriptInterface invoke module = " + r7 + ", name = " + r8 + ", parameters = " + r9 + ", callback = " + r10);
        IJsApiModule r0 = this.c.b(r7);     // Catch: Throwable -> L10
        if (r0 == null) goto L13;
        IJsSupportWebApi r4 = null;
        WeakReference<IJsSupportWebApi> r5 = this.b;     // Catch: Throwable -> L10
        if (r5 == null) goto L8;
        r4 = r5.get();     // Catch: Throwable -> L10
    L8:
        return r0.invoke(r8, r9, r10, r4);
    L13:
        return tv.athena.live.component.business.activitybar.webview.util.b.a(new tv.athena.live.component.business.activitybar.webview.model.a(-1));
    L10:
        th = move-exception;
        tv.athena.live.utils.a.d("JavaScriptInterface", "invoke module = " + r7 + ", name = " + r8 + ", parameters = " + r9 + ", error happen e = " + th, th);
        goto L13
    }
}
