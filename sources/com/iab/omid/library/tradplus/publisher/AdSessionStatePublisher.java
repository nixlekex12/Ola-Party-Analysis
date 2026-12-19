package com.iab.omid.library.tradplus.publisher;

import android.webkit.WebView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.iab.omid.library.tradplus.adsession.AdEvents;
import com.iab.omid.library.tradplus.adsession.AdSessionConfiguration;
import com.iab.omid.library.tradplus.adsession.AdSessionContext;
import com.iab.omid.library.tradplus.adsession.ErrorType;
import com.iab.omid.library.tradplus.adsession.VerificationScriptResource;
import com.iab.omid.library.tradplus.adsession.media.MediaEvents;
import com.iab.omid.library.tradplus.internal.g;
import com.iab.omid.library.tradplus.internal.h;
import com.iab.omid.library.tradplus.utils.c;
import com.iab.omid.library.tradplus.utils.f;
import java.util.Date;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public abstract class AdSessionStatePublisher {
    private String a;
    private com.iab.omid.library.tradplus.weakreference.b b;
    private AdEvents c;
    private MediaEvents d;
    private a e;
    private long f;

    static final enum a extends Enum<a> {
        public static final a a = null;
        public static final a b = null;
        public static final a c = null;
        private static final /* synthetic */ a[] d = null;

        static {
            a r0 = new a("AD_STATE_IDLE", 0);
            a = r0;
            a r1 = new a("AD_STATE_VISIBLE", 1);
            b = r1;
            a r3 = new a("AD_STATE_NOTVISIBLE", 2);
            c = r3;
            d = new a[]{r0, r1, r3};
        }

        private a(String r1, int r2) {
            super(r1, r2);
        }

        public static a valueOf(String r1) {
            return (a) Enum.valueOf(a.class, r1);
        }

        public static a[] values() {
            return (a[]) d.clone();
        }
    }

    public AdSessionStatePublisher(String r2) {
        a();
        this.a = r2;
        this.b = new com.iab.omid.library.tradplus.weakreference.b(null);
    }

    public void a() {
        this.f = f.b();
        this.e = a.a;
    }

    public void a(float r4) {
        h.a().a(getWebView(), this.a, r4);
    }

    void a(WebView r2) {
        this.b = new com.iab.omid.library.tradplus.weakreference.b(r2);
    }

    public void a(AdEvents r1) {
        this.c = r1;
    }

    public void a(AdSessionConfiguration r4) {
        h.a().a(getWebView(), this.a, r4.toJsonObject());
    }

    public void a(ErrorType r4, String r5) {
        h.a().a(getWebView(), this.a, r4, r5);
    }

    public void a(com.iab.omid.library.tradplus.adsession.a r2, AdSessionContext r3) {
        a(r2, r3, null);
    }

    protected void a(com.iab.omid.library.tradplus.adsession.a r7, AdSessionContext r8, JSONObject r9) {
        String r2 = r7.getAdSessionId();
        JSONObject r3 = new JSONObject();
        c.a(r3, "environment", "app");
        c.a(r3, "adSessionType", r8.getAdSessionContextType());
        c.a(r3, "deviceInfo", com.iab.omid.library.tradplus.utils.b.d());
        c.a(r3, "deviceCategory", com.iab.omid.library.tradplus.utils.a.a().toString());
        JSONArray r10 = new JSONArray();
        r10.put("clid");
        r10.put("vlid");
        c.a(r3, "supports", r10);
        JSONObject r11 = new JSONObject();
        c.a(r11, "partnerName", r8.getPartner().getName());
        c.a(r11, "partnerVersion", r8.getPartner().getVersion());
        c.a(r3, "omidNativeInfo", r11);
        JSONObject r12 = new JSONObject();
        c.a(r12, "libraryVersion", "1.4.10-Tradplus");
        c.a(r12, "appId", g.b().a().getApplicationContext().getPackageName());
        c.a(r3, "app", r12);
        if (r8.getContentUrl() == null) goto L6;
        c.a(r3, "contentUrl", r8.getContentUrl());
    L6:
        if (r8.getCustomReferenceData() == null) goto L8;
        c.a(r3, "customReferenceData", r8.getCustomReferenceData());
    L8:
        JSONObject r4 = new JSONObject();
        Iterator<VerificationScriptResource> r13 = r8.getVerificationScriptResources().iterator();
    L10:
        if (r13.hasNext() == false) goto L12;
        VerificationScriptResource r14 = r13.next();
        c.a(r4, r14.getVendorKey(), r14.getVerificationParameters());
        goto L10
    L12:
        h.a().a(getWebView(), r2, r3, r4, r9);
    }

    public void a(MediaEvents r1) {
        this.d = r1;
    }

    public void a(String r2) {
        a(r2, null);
    }

    public void a(String r4, long r5) {
        if (r5 < this.f) goto L8;
        a r6 = this.e;
        a r7 = a.c;
        if (r6 == r7) goto L9;
        this.e = r7;
        h.a().a(getWebView(), this.a, r4);
        return;
    L9:
        return;
    }

    public void a(String r4, @Nullable JSONObject r5) {
        h.a().a(getWebView(), this.a, r4, r5);
    }

    public void a(@NonNull Date r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        JSONObject r0 = new JSONObject();
        c.a(r0, "timestamp", Long.valueOf(r4.getTime()));
        h.a().a(getWebView(), r0);
    }

    public void a(@Nullable JSONObject r4) {
        h.a().b(getWebView(), this.a, r4);
    }

    public void a(boolean r4) {
        if (e() == false) goto L9;
        if (r4 == false) goto L6;
        String r5 = "foregrounded";
    L7:
        h.a().b(getWebView(), this.a, r5);
        return;
    L6:
        r5 = "backgrounded";
        goto L7
    }

    public void b() {
        this.b.clear();
    }

    public void b(String r4, long r5) {
        if (r5 < this.f) goto L6;
        this.e = a.b;
        h.a().a(getWebView(), this.a, r4);
        return;
    }

    public AdEvents c() {
        return this.c;
    }

    public MediaEvents d() {
        return this.d;
    }

    public boolean e() {
        if (this.b.get() == null) goto L5;
        return true;
    L5:
        return false;
    }

    public void f() {
        h.a().a(getWebView(), this.a);
    }

    public void g() {
        h.a().b(getWebView(), this.a);
    }

    public WebView getWebView() {
        return this.b.get();
    }

    public void h() {
        a(null);
    }

    public void i() {
    }
}
