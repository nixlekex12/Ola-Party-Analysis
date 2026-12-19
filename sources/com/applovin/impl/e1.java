package com.applovin.impl;

import android.net.Uri;
import android.text.TextUtils;
import java.io.File;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class e1 extends c1 {
    private final String f;
    private final com.applovin.impl.sdk.ad.b g;
    private final List h;
    private final boolean i;
    private final s2 j;
    private final com.applovin.impl.sdk.k k;
    private final a l;

    public interface a {
        void a(Uri r1);
    }

    public e1(String r9, com.applovin.impl.sdk.ad.b r10, s2 r11, com.applovin.impl.sdk.k r12, a r13) {
        this(r9, r10, r10.X(), true, r11, r12, r13);
    }

    public e1(String r2, com.applovin.impl.sdk.ad.b r3, List r4, boolean r5, s2 r6, com.applovin.impl.sdk.k r7, a r8) {
        super("AsyncTaskCacheResource", r7);
        this.f = r2;
        this.g = r3;
        this.h = r4;
        this.i = r5;
        this.j = r6;
        this.k = r7;
        this.l = r8;
    }

    private void a(Uri r2) {
        if (this.e.get() == false) goto L5;
        return;
    L5:
        a r0 = this.l;
        if (r0 == null) goto L9;
        r0.a(r2);
        return;
    }

    public Boolean b() {
        if (this.e.get() == true) goto L5;
        String r0 = this.k.D().a(a(), this.f, this.g.getCachePrefix(), this.h, this.i, this.j);
        if (TextUtils.isEmpty(r0) == false) goto L11;
        a(null);
        return Boolean.FALSE;
    L11:
        if (this.e.get() == true) goto L13;
        File r1 = this.k.D().a(r0, a());
        if (r1 != null) goto L22;
        if (com.applovin.impl.sdk.t.a() == false) goto L19;
        this.c.b(this.b, "Unable to retrieve File for cached filename = " + r0);
    L19:
        a(null);
        return Boolean.FALSE;
    L22:
        if (this.e.get() == true) goto L24;
        Uri r2 = Uri.fromFile(r1);
        if (r2 != null) goto L33;
        if (com.applovin.impl.sdk.t.a() == false) goto L30;
        this.c.b(this.b, "Unable to extract Uri from file");
    L30:
        a(null);
        return Boolean.FALSE;
    L33:
        if (this.e.get() == true) goto L35;
        a(r2);
        return Boolean.TRUE;
    L35:
        return Boolean.FALSE;
    L24:
        return Boolean.FALSE;
    L13:
        return Boolean.FALSE;
    L5:
        return Boolean.FALSE;
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Object call() {
        return b();
    }

    public boolean equals(Object r3) {
        if (this != r3) goto L5;
        return true;
    L5:
        if (r3 != null) goto L7;
        return false;
    L7:
        if (getClass() == r3.getClass()) goto L10;
        return false;
    L10:
        return this.f.equals(((e1) r3).f);
    }

    public int hashCode() {
        String r0 = this.f;
        if (r0 != null) goto L7;
        return 0;
    L7:
        return r0.hashCode();
    }
}
