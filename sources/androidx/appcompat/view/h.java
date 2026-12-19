package androidx.appcompat.view;

import android.view.View;
import android.view.animation.Interpolator;
import androidx.annotation.RestrictTo;
import androidx.core.view.e3;
import androidx.core.view.f3;
import androidx.core.view.g3;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public class h {
    final ArrayList<e3> a;
    private long b;
    private Interpolator c;
    f3 d;
    private boolean e;
    private final g3 f;

    class a extends g3 {
        private boolean a;
        private int b;
        final /* synthetic */ h c;

        a(h r1) {
            this.c = r1;
        }

        @Override // androidx.core.view.f3
        public void b(View r2) {
            int r3 = this.b + 1;
            this.b = r3;
            if (r3 != this.c.a.size()) goto L9;
            f3 r4 = this.c.d;
            if (r4 == null) goto L7;
            r4.b(null);
        L7:
            d();
            return;
        }

        @Override // androidx.core.view.g3, androidx.core.view.f3
        public void c(View r2) {
            if (this.a == false) goto L5;
            return;
        L5:
            this.a = true;
            f3 r3 = this.c.d;
            if (r3 == null) goto L9;
            r3.c(null);
            return;
        }

        void d() {
            this.b = 0;
            this.a = false;
            this.c.b();
        }
    }

    public h() {
        this.b = -1;
        this.f = new a(this);
        this.a = new ArrayList();
    }

    public void a() {
        if (this.e == true) goto L5;
        return;
    L5:
        Iterator<e3> r0 = this.a.iterator();
    L7:
        if (r0.hasNext() == false) goto L9;
        r0.next().c();
        goto L7
    L9:
        this.e = false;
    }

    void b() {
        this.e = false;
    }

    public h c(e3 r2) {
        if (this.e == true) goto L5;
        this.a.add(r2);
    L5:
        return this;
    }

    public h d(e3 r3, e3 r4) {
        this.a.add(r3);
        r4.m(r3.d());
        this.a.add(r4);
        return this;
    }

    public h e(long r2) {
        if (this.e == true) goto L5;
        this.b = r2;
    L5:
        return this;
    }

    public h f(Interpolator r2) {
        if (this.e == true) goto L5;
        this.c = r2;
    L5:
        return this;
    }

    public h g(f3 r2) {
        if (this.e == true) goto L5;
        this.d = r2;
    L5:
        return this;
    }

    public void h() {
        if (this.e == false) goto L5;
        return;
    L5:
        Iterator<e3> r0 = this.a.iterator();
    L7:
        if (r0.hasNext() == false) goto L18;
        e3 r1 = r0.next();
        long r2 = this.b;
        if (r2 < 0) goto L11;
        r1.i(r2);
    L11:
        Interpolator r3 = this.c;
        if (r3 == null) goto L15;
        r1.j(r3);
    L15:
        if (this.d == null) goto L17;
        r1.k(this.f);
    L17:
        r1.o();
        goto L7
    L18:
        this.e = true;
    }
}
