package com.applovin.impl.mediation;

import android.app.Activity;
import android.os.Bundle;
import com.applovin.impl.de;
import com.applovin.impl.zp;

/* JADX INFO: loaded from: classes.dex */
public class a extends com.applovin.impl.p {
    private final com.applovin.impl.q a;
    private final com.applovin.impl.sdk.t b;
    private final String c;
    private InterfaceC0127a d;
    private de e;
    private boolean f;
    private int g;
    private boolean h;

    /* JADX INFO: renamed from: com.applovin.impl.mediation.a$a, reason: collision with other inner class name */
    public interface InterfaceC0127a {
        void b(de r1);
    }

    a(com.applovin.impl.sdk.k r2) {
        this.b = r2.L();
        this.a = r2.e();
        this.c = zp.l(com.applovin.impl.sdk.k.k());
    }

    public void a() {
        if (com.applovin.impl.sdk.t.a() == false) goto L5;
        this.b.a("AdActivityObserver", "Cancelling...");
    L5:
        this.a.b(this);
        this.d = null;
        this.e = null;
        this.g = 0;
        this.h = false;
    }

    public void a(de r4, InterfaceC0127a r5) {
        if (com.applovin.impl.sdk.t.a() == false) goto L5;
        this.b.a("AdActivityObserver", "Starting for ad " + r4.getAdUnitId() + "...");
    L5:
        a();
        this.d = r5;
        this.e = r4;
        this.a.a(this);
    }

    public void a(boolean r1) {
        this.f = r1;
    }

    @Override // com.applovin.impl.p, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity r4, Bundle r5) {
        if (r4.getClass().getName().equals(this.c) == false) goto L20;
        if (this.e.q0() == true) goto L9;
        if (this.f == false) goto L20;
    L9:
        if (com.applovin.impl.sdk.t.a() == false) goto L12;
        this.b.a("AdActivityObserver", "App relaunched via launcher without an ad hidden callback, manually invoking ad hidden");
    L12:
        if (this.d != null) goto L14;
    L17:
        a();
        return;
    L14:
        if (com.applovin.impl.sdk.t.a() == false) goto L16;
        this.b.a("AdActivityObserver", "Invoking callback...");
    L16:
        this.d.b(this.e);
    L20:
        if (this.h == true) goto L22;
        this.h = true;
    L22:
        this.g++;
        if (com.applovin.impl.sdk.t.a() == false) goto L26;
        this.b.a("AdActivityObserver", "Created Activity: " + r4 + ", counter is " + this.g);
        return;
    }

    @Override // com.applovin.impl.p, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity r5) {
        if (this.h == true) goto L5;
        return;
    L5:
        this.g--;
        if (com.applovin.impl.sdk.t.a() == false) goto L9;
        this.b.a("AdActivityObserver", "Destroyed Activity: " + r5 + ", counter is " + this.g);
    L9:
        if (this.g <= 0) goto L11;
        return;
    L11:
        if (com.applovin.impl.sdk.t.a() == false) goto L14;
        this.b.a("AdActivityObserver", "Last ad Activity destroyed");
    L14:
        if (this.d != null) goto L16;
    L19:
        a();
        return;
    L16:
        if (com.applovin.impl.sdk.t.a() == false) goto L18;
        this.b.a("AdActivityObserver", "Invoking callback...");
    L18:
        this.d.b(this.e);
        goto L19
    }
}
