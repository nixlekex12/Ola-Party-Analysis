package com.iab.omid.library.tradplus.publisher;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.util.Log;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.iab.omid.library.tradplus.adsession.AdSessionContext;
import com.iab.omid.library.tradplus.adsession.VerificationScriptResource;
import com.iab.omid.library.tradplus.internal.g;
import com.iab.omid.library.tradplus.internal.h;
import com.iab.omid.library.tradplus.utils.c;
import com.iab.omid.library.tradplus.utils.f;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class b extends AdSessionStatePublisher {
    private WebView g;
    private Long h;
    private final Map<String, VerificationScriptResource> i;
    private final String j;

    class a extends WebViewClient {
        final /* synthetic */ b a;

        a(b r1) {
            this.a = r1;
        }

        @Override // android.webkit.WebViewClient
        public boolean onRenderProcessGone(WebView r3, RenderProcessGoneDetail r4) {
            Log.w("NativeBridge", "WebView renderer gone: " + r4.toString() + "for WebView: " + r3);
            if (this.a.getWebView() != r3) goto L5;
            Log.w("NativeBridge", "Deallocating the Native bridge as it is unusable. No further events will be generated for this session.");
            this.a.a(null);
        L5:
            r3.destroy();
            return true;
        }
    }

    /* JADX INFO: renamed from: com.iab.omid.library.tradplus.publisher.b$b, reason: collision with other inner class name */
    class RunnableC0548b implements Runnable {
        private final WebView a;
        final /* synthetic */ b b;

        RunnableC0548b(b r1) {
            this.b = r1;
            this.a = b.a(r1);
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.destroy();
        }
    }

    public b(String r1, Map<String, VerificationScriptResource> r2, String r3) {
        super(r1);
        this.h = null;
        this.i = r2;
        this.j = r3;
    }

    static /* synthetic */ WebView a(b r0) {
        return r0.g;
    }

    @Override // com.iab.omid.library.tradplus.publisher.AdSessionStatePublisher
    public void a(com.iab.omid.library.tradplus.adsession.a r6, AdSessionContext r7) {
        JSONObject r0 = new JSONObject();
        Map<String, VerificationScriptResource> r1 = r7.getInjectedResourcesMap();
        Iterator<String> r2 = r1.keySet().iterator();
    L4:
        if (r2.hasNext() == false) goto L6;
        String r3 = r2.next();
        c.a(r0, r3, r1.get(r3).toJsonObject());
        goto L4
    L6:
        a(r6, r7, r0);
    }

    @Override // com.iab.omid.library.tradplus.publisher.AdSessionStatePublisher
    public void b() {
        super.b();
        if (this.h != null) goto L5;
        long r3 = 4000;
    L6:
        new Handler().postDelayed(new RunnableC0548b(this), Math.max(4000 - r3, 2000));
        this.g = null;
        return;
    L5:
        r3 = TimeUnit.MILLISECONDS.convert(f.b() - this.h.longValue(), TimeUnit.NANOSECONDS);
        goto L6
    }

    @Override // com.iab.omid.library.tradplus.publisher.AdSessionStatePublisher
    public void i() {
        super.i();
        j();
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    void j() {
        WebView r0 = new WebView(g.b().a());
        this.g = r0;
        r0.getSettings().setJavaScriptEnabled(true);
        this.g.getSettings().setAllowContentAccess(false);
        this.g.getSettings().setAllowFileAccess(false);
        this.g.setWebViewClient(new a(this));
        a(this.g);
        h.a().c(this.g, this.j);
        Iterator<String> r1 = this.i.keySet().iterator();
    L4:
        if (r1.hasNext() == false) goto L6;
        String r2 = r1.next();
        String r3 = this.i.get(r2).getResourceUrl().toExternalForm();
        h.a().c(this.g, r3, r2);
        goto L4
    L6:
        this.h = Long.valueOf(f.b());
    }
}
