package com.iab.omid.library.bytedance2.internal;

import android.annotation.SuppressLint;
import android.view.View;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public class b extends d {

    @SuppressLint({"StaticFieldLeak"})
    private static b d;

    static {
        d = new b();
    }

    private b() {
    }

    public static b g() {
        return d;
    }

    @Override // com.iab.omid.library.bytedance2.internal.d
    public void b(boolean r3) {
        Iterator<com.iab.omid.library.bytedance2.adsession.a> r0 = c.c().b().iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().getAdSessionStatePublisher().a(r3);
        goto L4
    }

    @Override // com.iab.omid.library.bytedance2.internal.d
    public boolean d() {
        Iterator<com.iab.omid.library.bytedance2.adsession.a> r0 = c.c().a().iterator();
    L4:
        if (r0.hasNext() == false) goto L11;
        View r1 = r0.next().c();
        if (r1 == null) goto L4;
        if (r1.hasWindowFocus() == false) goto L4;
        return true;
    L11:
        return false;
    }
}
