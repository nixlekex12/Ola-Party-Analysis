package com.applovin.impl.sdk;

import com.applovin.impl.h8;
import com.applovin.impl.ho;
import com.applovin.impl.oj;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public class b {
    private final k a;
    private final WeakReference b;
    private final WeakReference c;
    private ho d;

    private b(h8 r2, a.InterfaceC0138a r3, k r4) {
        this.b = new WeakReference(r2);
        this.c = new WeakReference(r3);
        this.a = r4;
    }

    public static b a(h8 r1, a.InterfaceC0138a r2, k r3) {
        b r0 = new b(r1, r2, r3);
        r0.a(r1.getTimeToLiveMillis());
        return r0;
    }

    public static /* synthetic */ void a(b r0) {
        r0.c();
    }

    private /* synthetic */ void c() {
        d();
        this.a.f().a(this);
    }

    public void a() {
        ho r0 = this.d;
        if (r0 == null) goto L6;
        r0.a();
        this.d = null;
        return;
    }

    public void a(long r3) {
        a();
        if (((Boolean) this.a.a(oj.o1)).booleanValue() == false) goto L5;
    L7:
        this.d = ho.a(r3, this.a, new d0(this));
        return;
    L5:
        if (this.a.f0().isApplicationPaused() == false) goto L7;
    }

    public h8 b() {
        return (h8) this.b.get();
    }

    public void d() {
        a();
        h8 r0 = b();
        if (r0 != null) goto L5;
        return;
    L5:
        r0.setExpired();
        a.InterfaceC0138a r1 = (a.InterfaceC0138a) this.c.get();
        if (r1 != null) goto L8;
        return;
    L8:
        r1.onAdExpired(r0);
    }
}
