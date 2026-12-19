package com.hgrouter.navigate.core;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes3.dex */
public abstract class f {
    protected b a;

    class a implements e {
        final /* synthetic */ h a;
        final /* synthetic */ e b;
        final /* synthetic */ f c;

        a(f r1, h r2, e r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.hgrouter.navigate.core.e
        public void onComplete(int r2) {
            this.b.onComplete(r2);
        }

        @Override // com.hgrouter.navigate.core.e
        public void z() {
            this.c.d(this.a, this.b);
        }
    }

    public f() {
    }

    public f a(@NonNull g r2) {
        if (r2 != null) goto L4;
    L7:
        return this;
    L4:
        if (this.a != null) goto L6;
        this.a = new b();
    L6:
        this.a.c(r2);
        goto L7
    }

    public f b(g... r5) {
        if (r5 != null) goto L4;
    L11:
        return this;
    L4:
        if (r5.length <= 0) goto L11;
        if (this.a != null) goto L8;
        this.a = new b();
    L8:
        int r0 = r5.length;
        int r1 = 0;
    L9:
        if (r1 >= r0) goto L11;
        g r2 = r5[r1];
        this.a.c(r2);
        r1 = r1 + 1;
        goto L9
    }

    public void c(@NonNull h r6, @NonNull e r7) {
        if (e(r6) == false) goto L10;
        com.yy.base.a.l("UriHandler", "%s: handle request %s", new Object[]{this, r6});
        if (this.a != null) goto L7;
    L9:
        d(r6, r7);
        return;
    L7:
        if (r6.j() == true) goto L9;
        this.a.a(r6, new a(this, r6, r7));
        return;
    L10:
        com.yy.base.a.l("UriHandler", "%s: ignore request %s", new Object[]{this, r6});
        r7.z();
    }

    protected abstract void d(@NonNull h r1, @NonNull e r2);

    protected abstract boolean e(@NonNull h r1);

    public String toString() {
        return getClass().getSimpleName();
    }
}
