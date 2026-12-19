package com.iab.omid.library.bytedance2.internal;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.iab.omid.library.bytedance2.adsession.ErrorType;
import org.json.JSONObject;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes4.dex */
public class g {
    private static g a;

    class a implements Runnable {
        final /* synthetic */ WebView a;
        final /* synthetic */ String b;
        final /* synthetic */ g c;

        a(g r1, WebView r2, String r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.c.c(this.a, this.b);
        }
    }

    static {
        a = new g();
    }

    private g() {
    }

    public static final g a() {
        return a;
    }

    public void a(WebView r3) {
        a(r3, "finishSession", new Object[0]);
    }

    public void a(WebView r3, float r4) {
        a(r3, "setDeviceVolume", new Object[]{Float.valueOf(r4)});
    }

    public void a(WebView r3, ErrorType r4, String r5) {
        a(r3, "error", new Object[]{r4.toString(), r5});
    }

    public void a(WebView r3, String r4) {
        a(r3, "setNativeViewHierarchy", new Object[]{r4});
    }

    public void a(WebView r3, String r4, String r5) {
        if (r4 != null) goto L4;
        return;
    L4:
        if (TextUtils.isEmpty(r5) == true) goto L8;
        c(r3, "(function() {this.omidVerificationProperties = this.omidVerificationProperties || {};Object.defineProperty(this.omidVerificationProperties, 'injectionId', {get: function() {var currentScript = document && document.currentScript;return currentScript && currentScript.getAttribute('data-injection-id');}, configurable: true});var script = document.createElement('script');script.setAttribute(\"type\",\"text/javascript\");script.setAttribute(\"src\",\"%SCRIPT_SRC%\");script.setAttribute(\"data-injection-id\",\"%INJECTION_ID%\");document.body.appendChild(script);})();".replace("%SCRIPT_SRC%", r4).replace("%INJECTION_ID%", r5));
        return;
    }

    public void a(WebView r5, String r6, JSONObject r7) {
        if (r7 == null) goto L6;
        a(r5, "publishMediaEvent", new Object[]{r6, r7});
        return;
    L6:
        a(r5, "publishMediaEvent", new Object[]{r6});
    }

    public void a(WebView r3, String r4, JSONObject r5, JSONObject r6, JSONObject r7) {
        a(r3, "startSession", new Object[]{r4, r5, r6, r7});
    }

    @VisibleForTesting
    void a(WebView r3, String r4, Object... r5) {
        if (r3 == null) goto L5;
        StringBuilder r0 = new StringBuilder(TJ.FLAG_FORCESSE3);
        r0.append("if(window.omidBridge!==undefined){omidBridge.");
        r0.append(r4);
        r0.append("(");
        a(r0, r5);
        r0.append(")}");
        a(r3, r0);
        return;
    L5:
        com.iab.omid.library.bytedance2.utils.d.a("The WebView is null for ".concat(String.valueOf(r4)));
    }

    @VisibleForTesting
    void a(WebView r4, StringBuilder r5) {
        String r6 = r5.toString();
        Handler r0 = r4.getHandler();
        if (r0 != null) goto L5;
    L8:
        c(r4, r6);
        return;
    L5:
        if (Looper.myLooper() == r0.getLooper()) goto L8;
        r0.post(new a(this, r4, r6));
    }

    public void a(WebView r3, JSONObject r4) {
        a(r3, "init", new Object[]{r4});
    }

    @VisibleForTesting
    void a(StringBuilder r6, Object[] r7) {
        if (r7 != null) goto L4;
        return;
    L4:
        if (r7.length <= 0) goto L26;
        int r0 = r7.length;
        int r1 = 0;
    L6:
        if (r1 >= r0) goto L19;
        Object r2 = r7[r1];
        if (r2 != null) goto L12;
        r6.append('\"');
    L10:
        r6.append('\"');
    L18:
        r6.append(",");
        r1 = r1 + 1;
        goto L6
    L12:
        if ((r2 instanceof String) == false) goto L17;
        String r3 = r2.toString();
        if (r3.startsWith("{") == false) goto L16;
        r6.append(r3);
        goto L18
    L16:
        r6.append('\"');
        r6.append(r3);
        goto L10
    L17:
        r6.append(r2);
        goto L18
    L19:
        r6.setLength(r6.length() - 1);
        return;
    }

    public void b(WebView r3) {
        a(r3, "publishImpressionEvent", new Object[0]);
    }

    public void b(WebView r3, String r4) {
        a(r3, "setState", new Object[]{r4});
    }

    public void b(WebView r3, @NonNull JSONObject r4) {
        a(r3, "publishLoadedEvent", new Object[]{r4});
    }

    public void c(WebView r3) {
        a(r3, "publishLoadedEvent", new Object[0]);
    }

    public void c(WebView r3, @NonNull JSONObject r4) {
        a(r3, "setLastActivity", new Object[]{r4});
    }

    public boolean c(WebView r2, String r3) {
        if (r2 != null) goto L4;
        return false;
    L4:
        if (TextUtils.isEmpty(r3) == false) goto L13;
        return false;
    L13:
        r2.evaluateJavascript(r3, null);     // Catch: IllegalStateException -> L8
        return true;
    L8:
        r2.loadUrl("javascript: ".concat(String.valueOf(r3)));
        return true;
    }
}
