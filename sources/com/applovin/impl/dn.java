package com.applovin.impl;

import com.applovin.sdk.AppLovinAdLoadListener;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
class dn extends xl {
    private final fq h;
    private final AppLovinAdLoadListener i;

    dn(fq r2, AppLovinAdLoadListener r3, com.applovin.impl.sdk.k r4) {
        super("TaskRenderVastAd", r4);
        this.i = r3;
        this.h = r2;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (com.applovin.impl.sdk.t.a() == false) goto L5;
        this.c.a(this.b, "Rendering VAST ad...");
    L5:
        int r0 = this.h.a().size();
        HashSet r1 = new HashSet(r0);
        HashSet r2 = new HashSet(r0);
        Iterator r3 = this.h.a().iterator();
        String r4 = "";
        kq r5 = null;
        oq r6 = null;
        eq r7 = null;
        dq r8 = null;
        String r9 = "";
    L7:
        if (r3.hasNext() == false) goto L42;
        fs r10 = (fs) r3.next();
        if (nq.b(r10) == false) goto L11;
        String r11 = "Wrapper";
    L12:
        fs r12 = r10.b(r11);
        if (r12 != null) goto L14;
        if (com.applovin.impl.sdk.t.a() == false) goto L7;
        this.c.b(this.b, "Did not find wrapper or inline response for node: " + r10);
        goto L7
    L14:
        fs r13 = r12.b("AdSystem");
        if (r13 == null) goto L17;
        r5 = kq.a(r13, r5, this.a);
    L17:
        r4 = nq.a(r12, "AdTitle", r4);
        r9 = nq.a(r12, "Description", r9);
        nq.a(r12.a("Impression"), r1, this.h, this.a);
        fs r14 = r12.c("ViewableImpression");
        if (r14 == null) goto L20;
        nq.a(r14.a("Viewable"), r1, this.h, this.a);
    L20:
        fs r15 = r12.b("AdVerifications");
        if (r15 == null) goto L23;
        r8 = dq.a(r15, r8, this.h, this.a);
    L23:
        nq.a(r12.a("Error"), r2, this.h, this.a);
        fs r16 = r12.c("Creatives");
        if (r16 == null) goto L7;
        Iterator r17 = r16.b().iterator();
    L27:
        if (r17.hasNext() == false) goto L7;
        fs r18 = (fs) r17.next();
        fs r19 = r18.c("Linear");
        if (r19 != null) goto L30;
        fs r110 = r18.b("CompanionAds");
        if (r110 != null) goto L33;
        if (com.applovin.impl.sdk.t.a() == false) goto L27;
        this.c.b(this.b, "Received and will skip rendering for an unidentified creative: " + r18);
        goto L27
    L33:
        fs r111 = r110.b("Companion");
        if (r111 == null) goto L27;
        r7 = eq.a(r111, r7, this.h, this.a);
        goto L27
    L30:
        r6 = oq.a(r19, r6, this.h, this.a);
        goto L27
    L11:
        r11 = "InLine";
        goto L12
    L42:
        bq r20 = new bq.b().a(this.a).a(this.h.b()).b(this.h.e()).a(this.h.c()).b(r4).a(r9).a(r5).a(r6).a(r7).a(r8).b(r1).a(r8).a(r2).a();
        gq r21 = nq.c(r20);
        if (r21 == null) goto L45;
        nq.a(this.h, this.i, r21, -6, this.a);
        return;
    L45:
        if (com.applovin.impl.sdk.t.a() == false) goto L47;
        this.c.a(this.b, "Finished rendering VAST ad: " + r20);
    L47:
        r20.getAdEventTracker().e();
        this.a.l0().a(new cm(r20, this.a, this.i), sm.b.b);
    }
}
