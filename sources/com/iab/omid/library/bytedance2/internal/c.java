package com.iab.omid.library.bytedance2.internal;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;

/* JADX INFO: loaded from: classes4.dex */
public class c {
    private static c c;
    private final ArrayList<com.iab.omid.library.bytedance2.adsession.a> a;
    private final ArrayList<com.iab.omid.library.bytedance2.adsession.a> b;

    static {
        c = new c();
    }

    private c() {
        this.a = new ArrayList();
        this.b = new ArrayList();
    }

    public static c c() {
        return c;
    }

    public Collection<com.iab.omid.library.bytedance2.adsession.a> a() {
        return Collections.unmodifiableCollection(this.b);
    }

    public void a(com.iab.omid.library.bytedance2.adsession.a r2) {
        this.a.add(r2);
    }

    public Collection<com.iab.omid.library.bytedance2.adsession.a> b() {
        return Collections.unmodifiableCollection(this.a);
    }

    public void b(com.iab.omid.library.bytedance2.adsession.a r3) {
        boolean r0 = d();
        this.a.remove(r3);
        this.b.remove(r3);
        if (r0 == true) goto L5;
        return;
    L5:
        if (d() == true) goto L9;
        h.c().e();
        return;
    }

    public void c(com.iab.omid.library.bytedance2.adsession.a r3) {
        boolean r0 = d();
        this.b.add(r3);
        if (r0 == true) goto L6;
        h.c().d();
        return;
    }

    public boolean d() {
        if (this.b.size() <= 0) goto L6;
        return true;
    L6:
        return false;
    }
}
