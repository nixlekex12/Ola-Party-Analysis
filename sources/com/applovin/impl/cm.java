package com.applovin.impl;

import android.net.Uri;
import android.text.TextUtils;
import android.webkit.URLUtil;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinAdLoadListener;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
class cm extends am {
    private final bq r;

    class a implements e1.a {
        final /* synthetic */ jq a;
        final /* synthetic */ cm b;

        a(cm r1, jq r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.applovin.impl.e1.a
        public void a(Uri r3) {
            if (r3 == null) goto L4;
            this.a.a(r3);
            cm.a(this.b).b(true);
            return;
        L4:
            com.applovin.impl.sdk.t r4 = this.b.c;
            if (com.applovin.impl.sdk.t.a() == false) goto L9;
            cm r5 = this.b;
            r5.c.b(r5.b, "Failed to cache static companion ad");
            return;
        }
    }

    class b implements am.e {
        final /* synthetic */ jq a;
        final /* synthetic */ cm b;

        b(cm r1, jq r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.applovin.impl.am.e
        public void a(String r2) {
            this.a.a(r2);
            cm.a(this.b).b(true);
        }
    }

    class c implements am.e {
        final /* synthetic */ jq a;
        final /* synthetic */ cm b;

        c(cm r1, jq r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.applovin.impl.am.e
        public void a(String r2) {
            this.a.a(r2);
            cm.a(this.b).b(true);
        }
    }

    class d implements e1.a {
        final /* synthetic */ pq a;
        final /* synthetic */ cm b;

        d(cm r1, pq r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.applovin.impl.e1.a
        public void a(Uri r5) {
            if (r5 == null) goto L7;
            com.applovin.impl.sdk.t r0 = this.b.c;
            if (com.applovin.impl.sdk.t.a() == false) goto L6;
            cm r1 = this.b;
            r1.c.a(r1.b, "Video file successfully cached into: " + r5);
        L6:
            this.a.a(r5);
            return;
        L7:
            com.applovin.impl.sdk.t r6 = this.b.c;
            if (com.applovin.impl.sdk.t.a() == false) goto L12;
            cm r7 = this.b;
            r7.c.b(r7.b, "Failed to cache video file: " + this.a);
            return;
        }
    }

    class e implements am.e {
        final /* synthetic */ cm a;

        e(cm r1) {
            this.a = r1;
        }

        @Override // com.applovin.impl.am.e
        public void a(String r5) {
            if (cm.a(this.a).isOpenMeasurementEnabled() == false) goto L5;
            r5 = this.a.a.Y().a(r5);
        L5:
            cm.a(this.a).b(r5);
            com.applovin.impl.sdk.t r6 = this.a.c;
            if (com.applovin.impl.sdk.t.a() == false) goto L9;
            cm r7 = this.a;
            r7.c.a(r7.b, "Finish caching HTML template " + cm.a(this.a).g1() + " for ad #" + cm.a(this.a).getAdIdNumber());
            return;
        }
    }

    public cm(bq r2, com.applovin.impl.sdk.k r3, AppLovinAdLoadListener r4) {
        super("TaskCacheVastAd", r2, r3, r4);
        this.r = r2;
    }

    static /* synthetic */ bq a(cm r0) {
        return r0.r;
    }

    private String d(String r8) {
        Iterator<String> r0 = StringUtils.getRegexMatches(StringUtils.match(r8, (String) this.a.a(oj.h5)), 1).iterator();
        String r1 = r8;
    L4:
        if (r0.hasNext() == false) goto L24;
        String r2 = r0.next();
        if (TextUtils.isEmpty(r2) == true) goto L4;
        if (this.h.shouldCancelHtmlCachingIfShown() == true) goto L11;
    L17:
        Uri r3 = a(r2, Collections.emptyList(), false);
        if (r3 != null) goto L19;
        if (com.applovin.impl.sdk.t.a() == false) goto L23;
        this.c.b(this.b, "Failed to cache JavaScript resource: " + r2);
    L23:
        this.i.a();
        goto L4
    L19:
        r1 = r1.replace(r2, r3.toString());
        this.h.a(r3);
        this.i.b();
        goto L4
    L11:
        if (this.h.hasShown() == false) goto L17;
        if (com.applovin.impl.sdk.t.a() == false) goto L15;
        this.c.a(this.b, "Cancelling HTML JavaScript caching due to ad being shown already");
    L15:
        this.i.c();
        return r8;
    L24:
        return r1;
    }

    private void m() {
        if (l() == false) goto L6;
        return;
    L6:
        if (this.r.t1() == false) goto L70;
        eq r0 = this.r.e1();
        if (r0 == null) goto L67;
        jq r1 = r0.d();
        if (r1 == null) goto L63;
        Uri r2 = r1.b();
        if (r2 == null) goto L14;
        String r3 = r2.toString();
    L15:
        String r4 = r1.a();
        if (URLUtil.isValidUrl(r3) == true) goto L24;
        if (StringUtils.isValidString(r4) == true) goto L24;
        if (com.applovin.impl.sdk.t.a() == false) goto L74;
        this.c.k(this.b, "Companion ad does not have any resources attached. Skipping...");
        return;
    L74:
        return;
    L24:
        if (r1.c() != jq.a.b) goto L36;
        if (com.applovin.impl.sdk.t.a() == false) goto L28;
        this.c.a(this.b, "Caching static companion ad at " + r3 + "...");
    L28:
        Uri r5 = a(r3, Collections.emptyList(), false);
        if (r5 == null) goto L33;
        r1.a(r5);
    L31:
        this.r.b(true);
        return;
    L33:
        if (com.applovin.impl.sdk.t.a() == false) goto L77;
        com.applovin.impl.sdk.t r6 = this.c;
        String r7 = this.b;
        String r8 = "Failed to cache static companion ad";
    L65:
        r6.b(r7, r8);
        return;
    L77:
        return;
    L36:
        if (r1.c() != jq.a.d) goto L58;
        if (StringUtils.isValidString(r3) == false) goto L51;
        if (com.applovin.impl.sdk.t.a() == false) goto L42;
        this.c.a(this.b, "Begin caching HTML companion ad. Fetching from " + r3 + "...");
    L42:
        r4 = d(r3, null, false);
        if (StringUtils.isValidString(r4) == false) goto L48;
        if (com.applovin.impl.sdk.t.a() == false) goto L56;
        this.c.a(this.b, "HTML fetched. Caching HTML now...");
    L56:
        r1.a(a(r4, Collections.emptyList(), this.r));
        goto L31
    L48:
        if (com.applovin.impl.sdk.t.a() == false) goto L78;
        this.c.b(this.b, "Unable to load companion ad resources from " + r3);
        return;
    L78:
        return;
    L51:
        if (com.applovin.impl.sdk.t.a() == false) goto L54;
        this.c.a(this.b, "Caching provided HTML for companion ad. No fetch required. HTML: " + r4);
    L54:
        if (((Boolean) this.a.a(oj.g5)).booleanValue() == false) goto L56;
        r4 = d(r4);
        goto L56
    L58:
        if (r1.c() == jq.a.c) goto L60;
        return;
    L60:
        if (com.applovin.impl.sdk.t.a() == false) goto L81;
        com.applovin.impl.sdk.t r9 = this.c;
        String r10 = this.b;
        String r11 = "Skip caching of iFrame resource...";
    L72:
        r9.a(r10, r11);
        return;
    L81:
        return;
    L14:
        r3 = "";
        goto L15
    L63:
        if (com.applovin.impl.sdk.t.a() == false) goto L82;
        r6 = this.c;
        r7 = this.b;
        r8 = "Failed to retrieve non-video resources from companion ad. Skipping...";
        goto L65
    L82:
        return;
    L67:
        if (com.applovin.impl.sdk.t.a() == false) goto L84;
        r9 = this.c;
        r10 = this.b;
        r11 = "No companion ad provided. Skipping...";
        goto L72
    L84:
        return;
    L70:
        if (com.applovin.impl.sdk.t.a() == false) goto L85;
        r9 = this.c;
        r10 = this.b;
        r11 = "Companion ad caching disabled. Skipping...";
        goto L72
    }

    private void n() {
        if (l() == false) goto L5;
        return;
    L5:
        if (nq.a(this.r) == true) goto L8;
        return;
    L8:
        if (this.r.h1() != null) goto L10;
        String r0 = this.r.g1();
    L15:
        if (StringUtils.isValidString(r0) == false) goto L23;
        String r1 = a(r0, this.r.X(), this.h);
        if (this.r.isOpenMeasurementEnabled() == false) goto L19;
        r1 = this.a.Y().a(r1);
    L19:
        this.r.b(r1);
        if (com.applovin.impl.sdk.t.a() == false) goto L28;
        com.applovin.impl.sdk.t r2 = this.c;
        String r3 = this.b;
        String r4 = "Finish caching HTML template " + this.r.g1() + " for ad #" + this.r.getAdIdNumber();
    L25:
        r2.a(r3, r4);
        return;
    L28:
        return;
    L23:
        if (com.applovin.impl.sdk.t.a() == false) goto L29;
        r2 = this.c;
        r3 = this.b;
        r4 = "Unable to load HTML template";
        goto L25
    L29:
        return;
    L10:
        if (com.applovin.impl.sdk.t.a() == false) goto L12;
        this.c.a(this.b, "Begin caching HTML template. Fetching from " + this.r.h1() + "...");
    L12:
        r0 = b(this.r.h1().toString(), this.r.X(), true);
        goto L15
    }

    private void o() {
        if (l() == false) goto L6;
        return;
    L6:
        if (this.r.u1() == false) goto L23;
        if (this.r.o1() == null) goto L26;
        pq r0 = this.r.p1();
        if (r0 == null) goto L27;
        Uri r1 = r0.d();
        if (r1 == null) goto L28;
        Uri r2 = c(r1.toString(), Collections.emptyList(), false);
        if (r2 == null) goto L20;
        if (com.applovin.impl.sdk.t.a() == false) goto L18;
        this.c.a(this.b, "Video file successfully cached into: " + r2);
    L18:
        r0.a(r2);
        return;
    L20:
        if (com.applovin.impl.sdk.t.a() == false) goto L30;
        this.c.b(this.b, "Failed to cache video file: " + r0);
        return;
    L30:
        return;
    L28:
        return;
    L27:
        return;
    L26:
        return;
    L23:
        if (com.applovin.impl.sdk.t.a() == false) goto L32;
        this.c.a(this.b, "Video caching disabled. Skipping...");
        return;
    }

    private c1 p() {
        if (this.r.t1() == false) goto L5;
        eq r0 = this.r.e1();
        if (r0 == null) goto L11;
        jq r1 = r0.d();
        if (r1 == null) goto L17;
        Uri r2 = r1.b();
        if (r2 == null) goto L23;
        String r3 = r2.toString();
    L24:
        String r4 = r3;
        String r5 = r1.a();
        if (URLUtil.isValidUrl(r4) == true) goto L33;
        if (StringUtils.isValidString(r5) == true) goto L33;
        if (com.applovin.impl.sdk.t.a() == false) goto L66;
        this.c.k(this.b, "Companion ad does not have any resources attached. Skipping...");
    L66:
        return null;
    L33:
        if (r1.c() != jq.a.b) goto L40;
        if (com.applovin.impl.sdk.t.a() == false) goto L38;
        this.c.a(this.b, "Caching static companion ad at " + r4 + "...");
    L38:
        return new e1(r4, this.r, Collections.emptyList(), false, this.i, this.a, new a(this, r1));
    L40:
        if (r1.c() != jq.a.d) goto L62;
        if (StringUtils.isValidString(r4) == false) goto L58;
        if (com.applovin.impl.sdk.t.a() == false) goto L46;
        this.c.a(this.b, "Begin caching HTML companion ad. Fetching from " + r4 + "...");
    L46:
        r5 = d(r4, null, false);
        if (StringUtils.isValidString(r5) == false) goto L55;
        if (com.applovin.impl.sdk.t.a() == false) goto L51;
        this.c.a(this.b, "HTML fetched. Caching HTML now...");
    L51:
        List r6 = Collections.emptyList();
        am.e r7 = new b(this, r1);
    L53:
        return a(r5, r6, r7);
    L55:
        if (com.applovin.impl.sdk.t.a() == false) goto L66;
        this.c.b(this.b, "Unable to load companion ad resources from " + r4);
        goto L66
    L58:
        if (com.applovin.impl.sdk.t.a() == false) goto L60;
        this.c.a(this.b, "Caching provided HTML for companion ad. No fetch required. HTML: " + r5);
    L60:
        r6 = Collections.emptyList();
        r7 = new c(this, r1);
        goto L53
    L62:
        if (r1.c() != jq.a.c) goto L66;
        if (com.applovin.impl.sdk.t.a() == false) goto L66;
        this.c.a(this.b, "Skip caching of iFrame resource...");
        goto L66
    L23:
        r3 = "";
        goto L24
    L17:
        if (com.applovin.impl.sdk.t.a() == false) goto L19;
        this.c.b(this.b, "Failed to retrieve non-video resources from companion ad. Skipping...");
    L19:
        return null;
    L11:
        if (com.applovin.impl.sdk.t.a() == false) goto L13;
        this.c.a(this.b, "No companion ad provided. Skipping...");
    L13:
        return null;
    L5:
        if (com.applovin.impl.sdk.t.a() == false) goto L7;
        this.c.a(this.b, "Companion ad caching disabled. Skipping...");
    L7:
        return null;
    }

    @Override // com.applovin.impl.am
    void a(int r2) {
        this.r.getAdEventTracker().f();
        super.a(r2);
    }

    @Override // com.applovin.impl.am
    void f() {
        this.r.getAdEventTracker().h();
        super.f();
    }

    protected d1 q() {
        if (TextUtils.isEmpty(this.r.g1()) == false) goto L10;
        if (com.applovin.impl.sdk.t.a() == false) goto L11;
        this.c.a(this.b, "Unable to load HTML template");
        return null;
    L11:
        return null;
    L10:
        return a(this.r.g1(), this.r.X(), new e(this));
    }

    protected e1 r() {
        if (this.r.u1() == true) goto L9;
        if (com.applovin.impl.sdk.t.a() == false) goto L7;
        this.c.a(this.b, "Video caching disabled. Skipping...");
    L7:
        return null;
    L9:
        if (this.r.o1() != null) goto L11;
        return null;
    L11:
        pq r0 = this.r.p1();
        if (r0 != null) goto L14;
        return null;
    L14:
        Uri r2 = r0.d();
        if (r2 != null) goto L18;
        return null;
    L18:
        if (com.applovin.impl.sdk.t.a() == false) goto L21;
        this.c.a(this.b, "Caching video file " + r0 + " creative...");
    L21:
        return a(r2.toString(), Collections.emptyList(), false, new d(this, r0));
    }

    @Override // com.applovin.impl.am, java.lang.Runnable
    public void run() {
        super.run();
        boolean r0 = this.r.G0();
        if (com.applovin.impl.sdk.t.a() == false) goto L9;
        com.applovin.impl.sdk.t r1 = this.c;
        String r2 = this.b;
        StringBuilder r3 = new StringBuilder();
        r3.append("Begin caching for VAST ");
        if (r0 == false) goto L7;
        String r4 = "streaming ";
    L8:
        r3.append(r4);
        r3.append("ad #");
        r3.append(this.h.getAdIdNumber());
        r3.append("...");
        r1.a(r2, r3.toString());
        goto L9
    L7:
        r4 = "";
    L9:
        if (r0 == false) goto L63;
        if (((Boolean) this.a.a(oj.c1)).booleanValue() == true) goto L13;
        j();
        if (this.r.r1() == false) goto L51;
        f();
    L51:
        bq.c r5 = this.r.i1();
        bq.c r6 = bq.c.a;
        if (r5 != r6) goto L54;
        m();
        n();
        a(this.r);
    L56:
        if (this.r.r1() == true) goto L59;
        f();
    L59:
        if (this.r.i1() != r6) goto L61;
        o();
    L80:
        if (com.applovin.impl.sdk.t.a() == false) goto L82;
        this.c.a(this.b, "Finished caching VAST ad #" + this.r.getAdIdNumber());
    L82:
        this.r.s1();
        k();
        return;
    L61:
        m();
        n();
        a(this.r);
        goto L80
    L54:
        o();
        goto L56
    L13:
        if (x3.f() == true) goto L16;
        a(e());
    L16:
        if (this.r.r1() == false) goto L27;
        f();
        ArrayList r7 = new ArrayList();
        c1 r8 = p();
        if (r8 == null) goto L20;
        r7.add(r8);
    L20:
        d1 r9 = q();
        if (r9 == null) goto L23;
        r7.add(r9);
    L23:
        e1 r10 = r();
        if (r10 == null) goto L26;
        r7.add(r10);
    L26:
        a(r7);
        goto L80
    L27:
        ArrayList r11 = new ArrayList();
        ArrayList r12 = new ArrayList();
        if (this.r.i1() != bq.c.a) goto L38;
        c1 r13 = p();
        if (r13 == null) goto L32;
        r11.add(r13);
    L32:
        d1 r14 = q();
        if (r14 == null) goto L35;
        r11.add(r14);
    L35:
        a(r11);
        f();
        c1 r15 = r();
        if (r15 != null) goto L46;
    L47:
        a(r12);
    L46:
        r12.add(r15);
        goto L47
    L38:
        e1 r16 = r();
        if (r16 == null) goto L41;
        r11.add(r16);
    L41:
        a(r11);
        f();
        c1 r17 = p();
        if (r17 == null) goto L44;
        r12.add(r17);
    L44:
        r15 = q();
        if (r15 == null) goto L47;
    L63:
        if (((Boolean) this.a.a(oj.c1)).booleanValue() == false) goto L77;
        ArrayList r18 = new ArrayList();
        if (x3.f() == true) goto L67;
        r18.addAll(e());
    L67:
        c1 r19 = p();
        if (r19 == null) goto L70;
        r18.add(r19);
    L70:
        e1 r20 = r();
        if (r20 == null) goto L73;
        r18.add(r20);
    L73:
        d1 r21 = q();
        if (r21 == null) goto L76;
        r18.add(r21);
    L76:
        a(r18);
    L78:
        f();
        goto L80
    L77:
        j();
        m();
        o();
        n();
        a(this.r);
        goto L78
    }
}
