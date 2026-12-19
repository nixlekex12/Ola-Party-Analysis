package com.applovin.impl;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.browser.customtabs.CustomTabsIntent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class b5 extends androidx.browser.customtabs.i {
    private final com.applovin.impl.sdk.k a;
    private androidx.browser.customtabs.d b;

    private class a extends androidx.browser.customtabs.c {
        private final com.applovin.impl.adview.a a;
        final /* synthetic */ b5 b;

        public a(b5 r1, com.applovin.impl.adview.a r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // androidx.browser.customtabs.c
        public void onNavigationEvent(int r4, Bundle r5) {
            com.applovin.impl.sdk.ad.b r6 = this.a.i();
            if (r6 != null) goto L8;
            b5.a(this.b).L();
            if (com.applovin.impl.sdk.t.a() == false) goto L33;
            b5.a(this.b).L().b("CustomTabsManager", "Unable to track navigation event (" + r4 + "). No ad specified.");
            return;
        L33:
            return;
        L8:
            switch(r4) {
                case 1: goto L30;
                case 2: goto L27;
                case 3: goto L24;
                case 4: goto L21;
                case 5: goto L17;
                case 6: goto L13;
                default: goto L9;
            };
        L9:
            b5.a(this.b).L();
            if (com.applovin.impl.sdk.t.a() == false) goto L34;
            b5.a(this.b).L().a("CustomTabsManager", "Unknown navigation event: " + r4);
            return;
        L34:
            return;
        L13:
            if (r6.P0() == false) goto L15;
            b5.a(this.b).i().trackCustomTabsTabHidden(r6);
        L15:
            bc.a(this.a.e(), r6, this.a.k());
            return;
        L17:
            if (r6.P0() == false) goto L19;
            b5.a(this.b).i().trackCustomTabsTabShown(r6);
        L19:
            bc.c(this.a.e(), r6, this.a.k());
            return;
        L21:
            if (r6.P0() == false) goto L38;
            b5.a(this.b).i().trackCustomTabsNavigationAborted(r6);
            return;
        L38:
            return;
        L24:
            if (r6.P0() == false) goto L40;
            b5.a(this.b).i().trackCustomTabsNavigationFailed(r6);
            return;
        L40:
            return;
        L27:
            if (r6.P0() == false) goto L42;
            b5.a(this.b).i().trackCustomTabsNavigationFinished(r6);
            return;
        L42:
            return;
        L30:
            if (r6.P0() == false) goto L44;
            b5.a(this.b).i().trackCustomTabsNavigationStarted(r6);
            return;
        }

        @Override // androidx.browser.customtabs.c
        public void onRelationshipValidationResult(int r3, Uri r4, boolean r5, Bundle r6) {
            b5.a(this.b).L();
            if (com.applovin.impl.sdk.t.a() == false) goto L10;
            com.applovin.impl.sdk.t r7 = b5.a(this.b).L();
            StringBuilder r0 = new StringBuilder();
            r0.append("Validation ");
            if (r5 == false) goto L7;
            String r8 = "succeeded";
        L8:
            r0.append(r8);
            r0.append(" for session-URL relation(");
            r0.append(r3);
            r0.append("), requestedOrigin(");
            r0.append(r4);
            r0.append(")");
            r7.a("CustomTabsManager", r0.toString());
            return;
        L7:
            r8 = "failed";
            goto L8
        }
    }

    public b5(com.applovin.impl.sdk.k r3) {
        this.a = r3;
        if (((Boolean) r3.a(oj.x6)).booleanValue() == false) goto L13;
        Context r0 = com.applovin.impl.sdk.k.k();
        String r1 = androidx.browser.customtabs.d.d(r0, null);
        if (r1 != null) goto L10;
        r3.L();
        if (com.applovin.impl.sdk.t.a() == false) goto L12;
        r3.L().a("CustomTabsManager", "Cannot find a browser that supports Custom Tabs.");
        return;
    L12:
        return;
    L10:
        androidx.browser.customtabs.d.a(r0, r1, this);
        return;
    }

    private CustomTabsIntent a(com.applovin.impl.adview.a r5, Activity r6) {
        this.a.L();
        if (com.applovin.impl.sdk.t.a() == false) goto L5;
        this.a.L().a("CustomTabsManager", "Creating Custom Tabs intent");
    L5:
        com.applovin.impl.sdk.ad.b r0 = r5.i();
        CustomTabsIntent.b r1 = new CustomTabsIntent.b(r5.j());
        if (r0 == null) goto L8;
        c5 r7 = r0.x();
    L9:
        if (r7 == null) goto L36;
        Integer r2 = r7.l();
        if (r2 == null) goto L13;
        r1.e(new androidx.browser.customtabs.b.a().b(r2.intValue()).a());
    L13:
        Integer r3 = r7.a();
        if (r3 == null) goto L16;
        r1.c(2, new androidx.browser.customtabs.b.a().b(r3.intValue()).a());
    L16:
        Integer r4 = r7.j();
        Integer r8 = r7.k();
        if (r4 == null) goto L20;
        if (r8 == null) goto L20;
        r1.l(r6, r4.intValue(), r8.intValue());
    L20:
        Integer r9 = r7.c();
        Integer r10 = r7.d();
        if (r9 == null) goto L24;
        if (r10 == null) goto L24;
        r1.f(r6, r9.intValue(), r10.intValue());
    L24:
        Boolean r11 = r7.m();
        if (r11 == null) goto L27;
        r1.n(r11.booleanValue());
    L27:
        Boolean r12 = r7.i();
        if (r12 == null) goto L30;
        r1.k(r12.booleanValue());
    L30:
        Boolean r13 = r7.e();
        if (r13 == null) goto L33;
        r1.g(r13.booleanValue());
    L33:
        Integer r14 = r7.h();
        if (r14 == null) goto L36;
        r1.j(r14.intValue());
    L36:
        CustomTabsIntent r15 = r1.a();
        if (r7 == null) goto L44;
        String r16 = r7.f();
        if (r16 == null) goto L41;
        r15.a.putExtra("android.intent.extra.REFERRER", Uri.parse(r16));
    L41:
        Bundle r17 = r0.s();
        if (r17.isEmpty() == true) goto L44;
        r15.a.putExtra("com.android.browser.headers", r17);
    L44:
        return r15;
    L8:
        r7 = null;
        goto L9
    }

    static /* synthetic */ com.applovin.impl.sdk.k a(b5 r0) {
        return r0.a;
    }

    private /* synthetic */ void a(ComponentName r2) {
        androidx.browser.customtabs.d.a(com.applovin.impl.sdk.k.k(), r2.getPackageName(), this);
    }

    private void a(final androidx.browser.customtabs.m r2, final com.applovin.impl.sdk.ad.b r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        if (r3.z0() == false) goto L9;
        a("client warmup", new st(this, r3, r2));
        return;
    }

    private /* synthetic */ void a(com.applovin.impl.adview.a r1, Activity r2, String r3) {
        a(r1, r2).a(r2, Uri.parse(r3));
    }

    public static /* synthetic */ void a(b5 r0, com.applovin.impl.sdk.ad.b r1, androidx.browser.customtabs.m r2) {
        r0.a(r1, r2);
    }

    private /* synthetic */ void a(com.applovin.impl.sdk.ad.b r6, androidx.browser.customtabs.m r7) {
        this.b.h(0);
        c5 r8 = r6.x();
        if (r8 != null) goto L5;
        return;
    L5:
        Integer r0 = r8.g();
        String r9 = r8.b();
        if (r0 != null) goto L8;
        return;
    L8:
        if (TextUtils.isEmpty(r9) == false) goto L11;
        return;
    L11:
        if (r7 != null) goto L16;
        this.a.L();
        if (com.applovin.impl.sdk.t.a() == false) goto L21;
        this.a.L().b("CustomTabsManager", "Cannot validate session-URL relation because the session is null");
        return;
    L21:
        return;
    L16:
        this.a.L();
        if (com.applovin.impl.sdk.t.a() == false) goto L19;
        this.a.L().a("CustomTabsManager", "Validating session-URL relation: " + r0 + " with digital asset link: " + r9);
    L19:
        r7.n(r0.intValue(), Uri.parse(r9), null);
    }

    private void a(String r5, Runnable r6) {
        this.a.L();     // Catch: Throwable -> L10
        if (com.applovin.impl.sdk.t.a() == false) goto L6;
        this.a.L().a("CustomTabsManager", "Running operation: " + r5);     // Catch: Throwable -> L10
    L6:
        r6.run();     // Catch: Throwable -> L10
        this.a.L();     // Catch: Throwable -> L10
        if (com.applovin.impl.sdk.t.a() == false) goto L18;
        this.a.L().a("CustomTabsManager", "Finished operation: " + r5);     // Catch: Throwable -> L10
        return;
    L18:
        return;
    L10:
        th = move-exception;
        this.a.L();
        if (com.applovin.impl.sdk.t.a() == false) goto L14;
        this.a.L().a("CustomTabsManager", "Failed to run operation: " + r5, th);
    L14:
        this.a.B().a("CustomTabsManager", r5, th);
    }

    private /* synthetic */ void a(List r7, androidx.browser.customtabs.m r8) {
        this.a.L();
        if (com.applovin.impl.sdk.t.a() == false) goto L5;
        this.a.L().a("CustomTabsManager", "Warming up URLs: " + r7);
    L5:
        Iterator r0 = r7.iterator();
        String r2 = (String) r0.next();
        r0.remove();
        ArrayList r1 = new ArrayList(r7.size());
        Iterator r9 = r7.iterator();
    L7:
        if (r9.hasNext() == false) goto L9;
        String r3 = (String) r9.next();
        Bundle r4 = new Bundle();
        r4.putParcelable("android.support.customtabs.otherurls.URL", Uri.parse(r3));
        r1.add(r4);
        goto L7
    L9:
        boolean r10 = r8.i(Uri.parse(r2), null, r1);
        this.a.L();
        if (com.applovin.impl.sdk.t.a() == false) goto L18;
        com.applovin.impl.sdk.t r11 = this.a.L();
        StringBuilder r5 = new StringBuilder();
        r5.append("Warmup for URLs ");
        if (r10 == false) goto L14;
        String r12 = "succeeded";
    L15:
        r5.append(r12);
        r11.a("CustomTabsManager", r5.toString());
        return;
    L14:
        r12 = "failed";
        goto L15
    }

    public static /* synthetic */ void b(b5 r0, ComponentName r1) {
        r0.a(r1);
    }

    public static /* synthetic */ void c(b5 r0, List r1, androidx.browser.customtabs.m r2) {
        r0.a(r1, r2);
    }

    public static /* synthetic */ void d(b5 r0, com.applovin.impl.adview.a r1, Activity r2, String r3) {
        r0.a(r1, r2, r3);
    }

    public androidx.browser.customtabs.m a(com.applovin.impl.adview.a r5) {
        if (this.b != null) goto L8;
        this.a.L();
        if (com.applovin.impl.sdk.t.a() == false) goto L7;
        this.a.L().a("CustomTabsManager", "Custom Tabs service is not connected, cannot start session");
    L7:
        return null;
    L8:
        this.a.L();
        if (com.applovin.impl.sdk.t.a() == false) goto L19;
        this.a.L().a("CustomTabsManager", "Starting Custom Tabs session");
    L19:
        androidx.browser.customtabs.m r0 = this.b.f(new a(this, r5));     // Catch: Exception -> L14
        a(r0, r5.i());
        return r0;
    L14:
        e = move-exception;
        this.a.L();
        if (com.applovin.impl.sdk.t.a() == false) goto L18;
        this.a.L().a("CustomTabsManager", "Failed to create Custom Tabs session", e);
    L18:
        return null;
    }

    public void a(final String r2, final com.applovin.impl.adview.a r3, final Activity r4) {
        a("launch url", new rt(this, r3, r4, r2));
    }

    public void b(final List r2, final androidx.browser.customtabs.m r3) {
        if (r2.isEmpty() == false) goto L5;
        return;
    L5:
        if (r3 != null) goto L10;
        this.a.L();
        if (com.applovin.impl.sdk.t.a() == false) goto L12;
        this.a.L().a("CustomTabsManager", "Custom Tabs session is null, cannot warmup urls");
        return;
    L12:
        return;
    L10:
        a("warmup urls", new qt(this, r2, r3));
    }

    @Override // androidx.browser.customtabs.i
    public void onCustomTabsServiceConnected(ComponentName r4, androidx.browser.customtabs.d r5) {
        this.a.L();
        if (com.applovin.impl.sdk.t.a() == false) goto L5;
        this.a.L().a("CustomTabsManager", "Custom Tabs service connected for package: " + r4.getPackageName());
    L5:
        this.b = r5;
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(final ComponentName r8) {
        this.a.L();
        if (com.applovin.impl.sdk.t.a() == false) goto L5;
        this.a.L().a("CustomTabsManager", "Custom Tabs service disconnected");
    L5:
        this.b = null;
        Long r0 = (Long) this.a.a(oj.y6);
        if (r0.longValue() >= 0) goto L8;
        return;
    L8:
        kn r2 = new kn(this.a, "CustomTabsManager", new pt(this, r8));
        this.a.l0().a(r2, sm.b.f, r0.longValue());
    }
}
