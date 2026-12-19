package com.iab.omid.library.bytedance2.publisher;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.webkit.WebView;
import com.iab.omid.library.bytedance2.adsession.AdSessionContext;
import com.iab.omid.library.bytedance2.adsession.VerificationScriptResource;
import com.iab.omid.library.bytedance2.internal.g;
import com.iab.omid.library.bytedance2.utils.c;
import com.iab.omid.library.bytedance2.utils.f;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class b extends AdSessionStatePublisher {
    private WebView f;
    private Long g;
    private final Map<String, VerificationScriptResource> h;
    private final String i;

    class a implements Runnable {
        private final WebView a;
        final /* synthetic */ b b;

        a(b r1) {
            this.b = r1;
            this.a = b.a(r1);
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.destroy();
        }
    }

    public b(Map<String, VerificationScriptResource> r2, String r3) {
        this.g = null;
        this.h = r2;
        this.i = r3;
    }

    static /* synthetic */ WebView a(b r0) {
        return r0.f;
    }

    @Override // com.iab.omid.library.bytedance2.publisher.AdSessionStatePublisher
    public void a(com.iab.omid.library.bytedance2.adsession.a r6, AdSessionContext r7) {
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

    @Override // com.iab.omid.library.bytedance2.publisher.AdSessionStatePublisher
    public void b() {
        super.b();
        if (this.g != null) goto L5;
        long r3 = 4000;
    L6:
        new Handler().postDelayed(new a(this), Math.max(4000 - r3, 2000));
        this.f = null;
        return;
    L5:
        r3 = TimeUnit.MILLISECONDS.convert(f.b() - this.g.longValue(), TimeUnit.NANOSECONDS);
        goto L6
    }

    @Override // com.iab.omid.library.bytedance2.publisher.AdSessionStatePublisher
    public void i() {
        super.i();
        j();
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    void j() {
        WebView r0 = new WebView(com.iab.omid.library.bytedance2.internal.f.b().a());
        this.f = r0;
        r0.getSettings().setJavaScriptEnabled(true);
        this.f.getSettings().setAllowContentAccess(false);
        this.f.getSettings().setAllowFileAccess(false);
        a(this.f);
        g.a().c(this.f, this.i);
        Iterator<String> r1 = this.h.keySet().iterator();
    L4:
        if (r1.hasNext() == false) goto L6;
        String r2 = r1.next();
        String r3 = this.h.get(r2).getResourceUrl().toExternalForm();
        g.a().a(this.f, r3, r2);
        goto L4
    L6:
        this.g = Long.valueOf(f.b());
    }
}
