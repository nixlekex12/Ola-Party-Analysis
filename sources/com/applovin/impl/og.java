package com.applovin.impl;

import android.text.TextUtils;
import android.webkit.WebView;
import com.applovin.impl.sdk.utils.StringUtils;
import com.iab.omid.library.applovin.adsession.AdSession;
import com.iab.omid.library.applovin.adsession.AdSessionConfiguration;
import com.iab.omid.library.applovin.adsession.AdSessionContext;
import com.iab.omid.library.applovin.adsession.CreativeType;
import com.iab.omid.library.applovin.adsession.ImpressionType;
import com.iab.omid.library.applovin.adsession.Owner;
import com.iab.omid.library.applovin.adsession.VerificationScriptResource;
import com.iab.omid.library.applovin.adsession.media.InteractionType;
import com.iab.omid.library.applovin.adsession.media.MediaEvents;
import com.iab.omid.library.applovin.adsession.media.Position;
import com.iab.omid.library.applovin.adsession.media.VastProperties;
import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public class og extends ig {
    static final /* synthetic */ boolean p = true;
    private final bq h;
    private final AtomicBoolean i;
    private MediaEvents j;
    private final VastProperties k;
    private final AtomicBoolean l;
    private final AtomicBoolean m;
    private final AtomicBoolean n;
    private final AtomicBoolean o;

    static {
    }

    public og(bq r7) {
        super(r7);
        this.i = new AtomicBoolean();
        this.l = new AtomicBoolean();
        this.m = new AtomicBoolean();
        this.n = new AtomicBoolean();
        this.o = new AtomicBoolean();
        this.h = r7;
        float r0 = r7.l1();
        if (r7.l1() != (-1)) goto L5;
        VastProperties r8 = VastProperties.createVastPropertiesForNonSkippableMedia(true, Position.STANDALONE);
    L6:
        this.k = r8;
        return;
    L5:
        r8 = VastProperties.createVastPropertiesForSkippableMedia(r0, true, Position.STANDALONE);
        goto L6
    }

    private /* synthetic */ void a(float r2, boolean r3) {
        MediaEvents r0 = this.j;
        if (r3 == false) goto L5;
        float r4 = 0.0f;
    L6:
        r0.start(r2, r4);
        return;
    L5:
        r4 = 1.0f;
        goto L6
    }

    private /* synthetic */ void a(boolean r2) {
        MediaEvents r0 = this.j;
        if (r2 == false) goto L5;
        float r3 = 0.0f;
    L6:
        r0.volumeChange(r3);
        return;
    L5:
        r3 = 1.0f;
        goto L6
    }

    public static /* synthetic */ void i(og r0) {
        r0.s();
    }

    public static /* synthetic */ void j(og r0) {
        r0.r();
    }

    private /* synthetic */ void k() {
        this.j.bufferFinish();
    }

    public static /* synthetic */ void k(og r0) {
        r0.n();
    }

    private /* synthetic */ void l() {
        this.j.bufferStart();
    }

    public static /* synthetic */ void l(og r0, float r1, boolean r2) {
        r0.a(r1, r2);
    }

    private /* synthetic */ void m() {
        this.j.adUserInteraction(InteractionType.CLICK);
    }

    public static /* synthetic */ void m(og r0) {
        r0.t();
    }

    private /* synthetic */ void n() {
        this.j.complete();
    }

    public static /* synthetic */ void n(og r0) {
        r0.k();
    }

    private /* synthetic */ void o() {
        this.j.firstQuartile();
    }

    public static /* synthetic */ void o(og r0) {
        r0.p();
    }

    private /* synthetic */ void p() {
        this.g.loaded(this.k);
    }

    public static /* synthetic */ void p(og r0) {
        r0.q();
    }

    private /* synthetic */ void q() {
        this.j.midpoint();
    }

    public static /* synthetic */ void q(og r0) {
        r0.l();
    }

    private /* synthetic */ void r() {
        this.j.pause();
    }

    public static /* synthetic */ void r(og r0) {
        r0.m();
    }

    private /* synthetic */ void s() {
        this.j.resume();
    }

    public static /* synthetic */ void s(og r0) {
        r0.o();
    }

    private /* synthetic */ void t() {
        this.j.skipped();
    }

    public static /* synthetic */ void t(og r0) {
        r0.u();
    }

    private /* synthetic */ void u() {
        this.j.thirdQuartile();
    }

    public static /* synthetic */ void u(og r0, boolean r1) {
        r0.a(r1);
    }

    public void A() {
        b("track resumed", new o10(this));
    }

    public void B() {
        b("track skipped", new w10(this));
    }

    public void C() {
        if (this.o.compareAndSet(false, true) == false) goto L6;
        b("track third quartile", new n10(this));
        return;
    }

    @Override // com.applovin.impl.ig
    protected AdSessionConfiguration a() {
        CreativeType r0 = CreativeType.VIDEO;     // Catch: Throwable -> L4
        ImpressionType r1 = ImpressionType.BEGIN_TO_RENDER;     // Catch: Throwable -> L4
        Owner r2 = Owner.NATIVE;     // Catch: Throwable -> L4
        return AdSessionConfiguration.createAdSessionConfiguration(r0, r1, r2, r2, false);
    L4:
        th = move-exception;
        if (com.applovin.impl.sdk.t.a() == false) goto L8;
        this.c.a(this.d, "Failed to create ad session configuration", th);
    L8:
        return null;
    }

    @Override // com.applovin.impl.ig
    protected AdSessionContext a(WebView r9) {
        if (p == false) goto L5;
    L9:
        ArrayList r10 = new ArrayList();
        Iterator r0 = this.h.d1().a().iterator();
    L11:
        if (r0.hasNext() == false) goto L51;
        cq r1 = (cq) r0.next();
        List r2 = r1.b();
        if (r2.isEmpty() == true) goto L14;
        ArrayList r3 = new ArrayList();
        Iterator r4 = r2.iterator();
    L18:
        if (r4.hasNext() == false) goto L23;
        iq r5 = (iq) r4.next();
        if ("omid".equalsIgnoreCase(r5.a()) == false) goto L18;
        r3.add(r5);
        goto L18
    L23:
        if (r3.isEmpty() == true) goto L24;
        ArrayList r6 = new ArrayList();
        Iterator r7 = r3.iterator();
    L27:
        if (r7.hasNext() == false) goto L36;
        r6.add(new URL(((iq) r7.next()).b()));     // Catch: Throwable -> L31
    L31:
        th = move-exception;
        if (com.applovin.impl.sdk.t.a() == false) goto L27;
        this.c.a(this.d, "Failed to parse JavaScript resource url", th);
        goto L27
    L36:
        if (r6.isEmpty() == true) goto L14;
        String r8 = r1.d();
        String r11 = r1.c();
        if (StringUtils.isValidString(r8) == false) goto L43;
        if (StringUtils.isValidString(r11) == false) goto L14;
    L43:
        Iterator r12 = r6.iterator();
    L45:
        if (r12.hasNext() == false) goto L11;
        URL r13 = (URL) r12.next();
        if (StringUtils.isValidString(r8) == false) goto L49;
        VerificationScriptResource r14 = VerificationScriptResource.createVerificationScriptResourceWithParameters(r11, r13, r8);
    L50:
        r10.add(r14);
        goto L45
    L49:
        r14 = VerificationScriptResource.createVerificationScriptResourceWithoutParameters(r13);
        goto L50
    L24:
        Set r15 = r1.a();
        gq r16 = gq.d;
    L15:
        nq.a(r15, r16, this.b);
    L14:
        r15 = r1.a();
        r16 = gq.f;
        goto L15
    L51:
        String r17 = this.b.Y().a();
        if (TextUtils.isEmpty(r17) == true) goto L54;
        return AdSessionContext.createNativeAdSessionContext(this.b.Y().b(), r17, r10, this.h.getOpenMeasurementContentUrl(), this.h.getOpenMeasurementCustomReferenceData());
    L59:
        th = move-exception;
        if (com.applovin.impl.sdk.t.a() == false) goto L91;
        this.c.a(this.d, "Failed to create ad session context", th);
        return null;
    L91:
        return null;
    L54:
        if (com.applovin.impl.sdk.t.a() == false) goto L56;
        this.c.b(this.d, "JavaScript SDK content not loaded successfully");
    L56:
        return null;
    L5:
        if (this.h.d1() != null) goto L9;
        throw new AssertionError();
    }

    @Override // com.applovin.impl.ig
    protected void a(AdSession r4) {
        this.j = MediaEvents.createMediaEvents(r4);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        if (com.applovin.impl.sdk.t.a() == false) goto L11;
        this.c.a(this.d, "Failed to create media events", th);
        return;
    }

    public void b(final float r4, final boolean r5) {
        if (this.l.compareAndSet(false, true) == false) goto L6;
        b("track started", new m10(this, r4, r5));
        return;
    }

    public void b(final boolean r2) {
        b("track volume changed", new u10(this, r2));
    }

    @Override // com.applovin.impl.ig
    public void h() {
        b("track loaded", new r10(this));
    }

    public void i() {
        if (this.i.compareAndSet(true, false) == false) goto L6;
        b("buffer finished", new s10(this));
        return;
    }

    public void j() {
        if (this.i.compareAndSet(false, true) == false) goto L6;
        b("buffer started", new x10(this));
        return;
    }

    public void v() {
        b("track clicked", new t10(this));
    }

    public void w() {
        b("track completed", new p10(this));
    }

    public void x() {
        if (this.m.compareAndSet(false, true) == false) goto L6;
        b("track first quartile", new q10(this));
        return;
    }

    public void y() {
        if (this.n.compareAndSet(false, true) == false) goto L6;
        b("track midpoint", new l10(this));
        return;
    }

    public void z() {
        b("track paused", new v10(this));
    }
}
