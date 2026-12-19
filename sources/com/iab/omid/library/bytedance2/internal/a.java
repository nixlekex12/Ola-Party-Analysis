package com.iab.omid.library.bytedance2.internal;

import android.content.Context;
import androidx.annotation.NonNull;
import java.util.Date;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public class a implements d.a {
    private static a f;
    protected com.iab.omid.library.bytedance2.utils.f a;
    private Date b;
    private boolean c;
    private d d;
    private boolean e;

    static {
        f = new a(new d());
    }

    private a(d r2) {
        this.a = new com.iab.omid.library.bytedance2.utils.f();
        this.d = r2;
    }

    public static a a() {
        return f;
    }

    private void c() {
        if (this.c == true) goto L5;
        return;
    L5:
        if (this.b == null) goto L12;
        Iterator<com.iab.omid.library.bytedance2.adsession.a> r0 = c.c().a().iterator();
    L8:
        if (r0.hasNext() == false) goto L13;
        r0.next().getAdSessionStatePublisher().a(b());
        goto L8
    L13:
        return;
    }

    public void a(@NonNull Context r2) {
        if (this.c == true) goto L6;
        this.d.a(r2);
        this.d.a(this);
        this.d.e();
        this.e = this.d.c();
        this.c = true;
        return;
    }

    @Override // com.iab.omid.library.bytedance2.internal.d.a
    public void a(boolean r2) {
        if (this.e == true) goto L6;
        if (r2 == false) goto L6;
        d();
    L6:
        this.e = r2;
    }

    public Date b() {
        Date r0 = this.b;
        if (r0 != null) goto L5;
        return null;
    L5:
        return (Date) r0.clone();
    }

    public void d() {
        Date r0 = this.a.a();
        Date r1 = this.b;
        if (r1 != null) goto L5;
    L6:
        this.b = r0;
        c();
        return;
    L5:
        if (r0.after(r1) == true) goto L6;
    }
}
