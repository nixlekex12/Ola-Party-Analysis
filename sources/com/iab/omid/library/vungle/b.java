package com.iab.omid.library.vungle;

import android.content.Context;
import com.iab.omid.library.vungle.internal.i;
import com.iab.omid.library.vungle.utils.e;
import com.iab.omid.library.vungle.utils.g;

/* JADX INFO: loaded from: classes4.dex */
public class b {
    private boolean a;

    public b() {
    }

    private void b(Context r2) {
        g.a(r2, "Application Context cannot be null");
    }

    String a() {
        return "1.4.12-Vungle";
    }

    void a(Context r2) {
        b(r2);
        if (b() == true) goto L6;
        a(true);
        i.c().a(r2);
        com.iab.omid.library.vungle.internal.b.g().a(r2);
        com.iab.omid.library.vungle.utils.a.a(r2);
        com.iab.omid.library.vungle.utils.c.a(r2);
        e.a(r2);
        com.iab.omid.library.vungle.internal.g.b().a(r2);
        com.iab.omid.library.vungle.internal.a.a().a(r2);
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
        com.iab.omid.library.vungle.internal.a.a().d();
    }
}
