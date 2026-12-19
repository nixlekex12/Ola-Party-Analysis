package com.applovin.impl;

import android.net.Uri;
import android.webkit.WebView;
import com.applovin.mediation.MaxErrorCodes;
import com.applovin.sdk.AppLovinAdLoadListener;
import com.applovin.sdk.AppLovinSdkUtils;
import java.util.Iterator;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class um extends xl implements ue.a {
    private final com.applovin.impl.sdk.ad.a h;
    private AppLovinAdLoadListener i;
    private com.applovin.impl.adview.b j;

    static /* synthetic */ class a {
    }

    private class b extends com.applovin.impl.adview.c {
        final /* synthetic */ um d;

        private b(um r1, com.applovin.impl.sdk.k r2) {
            this.d = r1;
            super(null, r2);
        }

        /* synthetic */ b(um r1, com.applovin.impl.sdk.k r2, a r3) {
            this(r1, r2);
        }

        private boolean a(String r2, oj r3) {
            Iterator r4 = this.d.a.c(r3).iterator();
        L4:
            if (r4.hasNext() == false) goto L9;
            if (((String) r4.next()).equalsIgnoreCase(r2) == false) goto L4;
            return true;
        L9:
            return false;
        }

        @Override // com.applovin.impl.adview.c
        protected boolean a(WebView r5, String r6) {
            com.applovin.impl.sdk.t r0 = this.d.c;
            if (com.applovin.impl.sdk.t.a() == false) goto L5;
            um r1 = this.d;
            r1.c.d(r1.b, "Processing click on ad URL \"" + r6 + "\"");
        L5:
            if (r6 != null) goto L7;
            return true;
        L7:
            if ((r5 instanceof com.applovin.impl.adview.b) == false) goto L33;
            Uri r7 = Uri.parse(r6);
            String r8 = r7.getScheme();
            String r9 = r7.getHost();
            if (a(r8, oj.Z1) == true) goto L11;
            return true;
        L11:
            if (a(r9, oj.a2) == false) goto L20;
            com.applovin.impl.sdk.t r10 = this.d.c;
            if (com.applovin.impl.sdk.t.a() == false) goto L16;
            um r11 = this.d;
            r11.c.a(r11.b, "Ad load succeeded");
        L16:
            if (um.a(this.d) == null) goto L35;
            um.a(this.d).adReceived(um.b(this.d));
        L18:
            um.a(this.d, null);
            return true;
        L35:
            return true;
        L20:
            if (a(r9, oj.b2) == false) goto L27;
            com.applovin.impl.sdk.t r12 = this.d.c;
            if (com.applovin.impl.sdk.t.a() == false) goto L25;
            um r13 = this.d;
            r13.c.a(r13.b, "Ad load failed");
        L25:
            if (um.a(this.d) == null) goto L37;
            um.a(this.d).failedToReceiveAd(MaxErrorCodes.NO_FILL);
            goto L18
        L37:
            return true;
        L27:
            com.applovin.impl.sdk.t r14 = this.d.c;
            if (com.applovin.impl.sdk.t.a() == false) goto L38;
            um r15 = this.d;
            r15.c.b(r15.b, "Unrecognized webview event");
            return true;
        L38:
            return true;
        L33:
            return true;
        }
    }

    public um(JSONObject r2, JSONObject r3, AppLovinAdLoadListener r4, com.applovin.impl.sdk.k r5) {
        super("TaskProcessJavaScriptTagAd", r5);
        this.h = new com.applovin.impl.sdk.ad.a(r2, r3, r5);
        this.i = r4;
        r5.U().a(this);
    }

    static /* synthetic */ AppLovinAdLoadListener a(um r0) {
        return r0.i;
    }

    static /* synthetic */ AppLovinAdLoadListener a(um r0, AppLovinAdLoadListener r1) {
        r0.i = r1;
        return r1;
    }

    static /* synthetic */ com.applovin.impl.sdk.ad.a b(um r0) {
        return r0.h;
    }

    private /* synthetic */ void e() {
        a r0 = null;
        com.applovin.impl.adview.b r1 = new com.applovin.impl.adview.b(this.a, a());     // Catch: Throwable -> L6
        this.j = r1;     // Catch: Throwable -> L6
        r1.a(new b(this, this.a, r0));     // Catch: Throwable -> L6
        this.j.loadDataWithBaseURL(this.h.h(), this.h.e1(), "text/html", null, "");
        return;
    L6:
        th = move-exception;
        this.a.U().b(this);
        if (com.applovin.impl.sdk.t.a() == false) goto L10;
        this.c.a(this.b, "Failed to initialize WebView", th);
    L10:
        AppLovinAdLoadListener r2 = this.i;
        if (r2 == null) goto L16;
        r2.failedToReceiveAd(-1);
        this.i = null;
        return;
    }

    public static /* synthetic */ void e(um r0) {
        r0.e();
    }

    @Override // com.applovin.impl.ue.a
    public void a(be r2) {
        if (r2.Q().equalsIgnoreCase(this.h.H()) == false) goto L8;
        this.a.U().b(this);
        AppLovinAdLoadListener r3 = this.i;
        if (r3 == null) goto L9;
        r3.adReceived(this.h);
        this.i = null;
        return;
    L9:
        return;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (com.applovin.impl.sdk.t.a() == false) goto L5;
        this.c.a(this.b, "Rendering AppLovin ad #" + this.h.getAdIdNumber());
    L5:
        AppLovinSdkUtils.runOnUiThread(new b80(this));
    }
}
