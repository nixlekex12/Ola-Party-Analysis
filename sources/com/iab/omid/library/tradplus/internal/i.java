package com.iab.omid.library.tradplus.internal;

import android.content.Context;
import android.os.Handler;
import com.iab.omid.library.tradplus.walking.TreeWalker;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public class i implements d.a, com.iab.omid.library.tradplus.devicevolume.c {
    private static i f;
    private float a;
    private final com.iab.omid.library.tradplus.devicevolume.e b;
    private final com.iab.omid.library.tradplus.devicevolume.b c;
    private com.iab.omid.library.tradplus.devicevolume.d d;
    private c e;

    public i(com.iab.omid.library.tradplus.devicevolume.e r2, com.iab.omid.library.tradplus.devicevolume.b r3) {
        this.a = 0.0f;
        this.b = r2;
        this.c = r3;
    }

    private c a() {
        if (this.e != null) goto L6;
        this.e = c.c();
    L6:
        return this.e;
    }

    public static i c() {
        if (f != null) goto L6;
        com.iab.omid.library.tradplus.devicevolume.b r0 = new com.iab.omid.library.tradplus.devicevolume.b();
        f = new i(new com.iab.omid.library.tradplus.devicevolume.e(), r0);
    L6:
        return f;
    }

    @Override // com.iab.omid.library.tradplus.devicevolume.c
    public void a(float r3) {
        this.a = r3;
        Iterator<com.iab.omid.library.tradplus.adsession.a> r0 = a().a().iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().getAdSessionStatePublisher().a(r3);
        goto L4
    }

    public void a(Context r4) {
        com.iab.omid.library.tradplus.devicevolume.a r0 = this.c.a();
        this.d = this.b.a(new Handler(), r4, r0, this);
    }

    @Override // com.iab.omid.library.tradplus.internal.d.a
    public void a(boolean r1) {
        if (r1 == false) goto L4;
        TreeWalker.getInstance().h();
        return;
    L4:
        TreeWalker.getInstance().g();
    }

    public float b() {
        return this.a;
    }

    public void d() {
        b.g().a(this);
        b.g().e();
        TreeWalker.getInstance().h();
        this.d.c();
    }

    public void e() {
        TreeWalker.getInstance().j();
        b.g().f();
        this.d.d();
    }
}
