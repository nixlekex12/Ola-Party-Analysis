package com.iab.omid.library.bytedance2;

import android.content.Context;
import com.iab.omid.library.bytedance2.internal.f;
import com.iab.omid.library.bytedance2.internal.h;
import com.iab.omid.library.bytedance2.utils.e;
import com.iab.omid.library.bytedance2.utils.g;

/* JADX INFO: loaded from: classes4.dex */
public class b {
    private boolean a;

    public b() {
    }

    private void b(Context r2) {
        g.a(r2, "Application Context cannot be null");
    }

    String a() {
        return "1.4.4-Bytedance2";
    }

    void a(Context r2) {
        b(r2);
        if (b() == true) goto L6;
        a(true);
        h.c().a(r2);
        com.iab.omid.library.bytedance2.internal.b.g().a(r2);
        com.iab.omid.library.bytedance2.utils.a.a(r2);
        com.iab.omid.library.bytedance2.utils.c.a(r2);
        e.a(r2);
        f.b().a(r2);
        com.iab.omid.library.bytedance2.internal.a.a().a(r2);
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
        com.iab.omid.library.bytedance2.internal.a.a().d();
    }
}
