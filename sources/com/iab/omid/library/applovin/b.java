package com.iab.omid.library.applovin;

import android.content.Context;
import com.iab.omid.library.applovin.internal.i;
import com.iab.omid.library.applovin.utils.e;
import com.iab.omid.library.applovin.utils.g;

/* JADX INFO: loaded from: classes4.dex */
public class b {
    private boolean a;

    public b() {
    }

    private void b(Context r2) {
        g.a(r2, "Application Context cannot be null");
    }

    String a() {
        return "1.4.12-Applovin";
    }

    void a(Context r2) {
        b(r2);
        if (b() == true) goto L6;
        a(true);
        i.c().a(r2);
        com.iab.omid.library.applovin.internal.b.g().a(r2);
        com.iab.omid.library.applovin.utils.a.a(r2);
        com.iab.omid.library.applovin.utils.c.a(r2);
        e.a(r2);
        com.iab.omid.library.applovin.internal.g.b().a(r2);
        com.iab.omid.library.applovin.internal.a.a().a(r2);
        return;
    }

    void a(boolean r1) {
        this.a = r1;
    }

    boolean b() {
        return this.a;
    }

    void c() {
        g.a();
        com.iab.omid.library.applovin.internal.a.a().d();
    }
}
