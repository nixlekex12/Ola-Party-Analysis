package androidx.recyclerview.widget;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
class f {
    final b a;
    final a b;
    final List<View> c;

    static class a {
        long a;
        a b;

        a() {
        }

        private void c() {
            if (this.b != null) goto L6;
            this.b = new a();
            return;
        }

        void a(int r5) {
            if (r5 < 64) goto L7;
            a r1 = this.b;
            if (r1 == null) goto L9;
            r1.a(r5 - 64);
            return;
        L9:
            return;
        L7:
            this.a &= ~(1 << r5);
        }

        int b(int r7) {
            a r0 = this.b;
            if (r0 != null) goto L9;
            if (r7 < 64) goto L8;
            return Long.bitCount(this.a);
        L8:
            return Long.bitCount(this.a & ((1 << r7) - 1));
        L9:
            if (r7 >= 64) goto L13;
            return Long.bitCount(this.a & ((1 << r7) - 1));
        L13:
            return r0.b(r7 - 64) + Long.bitCount(this.a);
        }

        boolean d(int r5) {
            if (r5 < 64) goto L7;
            c();
            return this.b.d(r5 - 64);
        L7:
            if ((this.a & (1 << r5)) == 0) goto L9;
            return true;
        L9:
            return false;
        }

        void e(int r11, boolean r12) {
            if (r11 < 64) goto L5;
            c();
            this.b.e(r11 - 64, r12);
            return;
        L5:
            long r0 = this.a;
            if ((Long.MIN_VALUE & r0) == 0) goto L8;
            boolean r2 = true;
        L9:
            long r8 = (1 << r11) - 1;
            long r3 = r0 & r8;
            this.a = ((r0 & (~r8)) << 1) | r3;
            if (r12 == false) goto L12;
            h(r11);
        L13:
            if (r2 == false) goto L15;
        L16:
            c();
            this.b.e(0, r2);
            return;
        L15:
            if (this.b != null) goto L16;
            return;
        L12:
            a(r11);
            goto L13
        L8:
            r2 = false;
            goto L9
        }

        boolean f(int r13) {
            if (r13 < 64) goto L6;
            c();
            return this.b.f(r13 - 64);
        L6:
            long r2 = 1 << r13;
            long r4 = this.a;
            if ((r4 & r2) == 0) goto L9;
            boolean r6 = true;
        L10:
            long r5 = r4 & (~r2);
            this.a = r5;
            long r3 = r2 - 1;
            this.a = (r5 & r3) | Long.rotateRight((~r3) & r5, 1);
            a r14 = this.b;
            if (r14 != null) goto L13;
        L16:
            return r6;
        L13:
            if (r14.d(0) == false) goto L15;
            h(63);
        L15:
            this.b.f(0);
            goto L16
        L9:
            r6 = false;
            goto L10
        }

        void g() {
            this.a = 0;
            a r0 = this.b;
            if (r0 == null) goto L6;
            r0.g();
            return;
        }

        void h(int r5) {
            if (r5 < 64) goto L5;
            c();
            this.b.h(r5 - 64);
            return;
        L5:
            this.a |= 1 << r5;
        }

        public String toString() {
            if (this.b != null) goto L6;
            return Long.toBinaryString(this.a);
        L6:
            return this.b.toString() + "xx" + Long.toBinaryString(this.a);
        }
    }

    interface b {
        View a(int r1);

        void addView(View r1, int r2);

        void b(View r1);

        int c();

        RecyclerView.a0 d(View r1);

        void e(View r1, int r2, ViewGroup.LayoutParams r3);

        void f(int r1);

        int g(View r1);

        void h(View r1);

        void removeAllViews();

        void removeViewAt(int r1);
    }

    f(b r1) {
        this.a = r1;
        this.b = new a();
        this.c = new ArrayList();
    }

    private int h(int r5) {
        if (r5 >= 0) goto L5;
        return -1;
    L5:
        int r1 = this.a.c();
        int r2 = r5;
    L6:
        if (r2 >= r1) goto L14;
        int r3 = r5 - (r2 - this.b.b(r2));
        if (r3 == 0) goto L10;
        r2 = r2 + r3;
    L10:
        if (this.b.d(r2) == false) goto L12;
        r2 = r2 + 1;
        goto L10
    L12:
        return r2;
    L14:
        return -1;
    }

    private void l(View r2) {
        this.c.add(r2);
        this.a.b(r2);
    }

    private boolean t(View r2) {
        if (this.c.remove(r2) == false) goto L6;
        this.a.h(r2);
        return true;
    L6:
        return false;
    }

    void a(View r2, int r3, boolean r4) {
        if (r3 >= 0) goto L4;
        int r5 = this.a.c();
    L5:
        this.b.e(r5, r4);
        if (r4 == false) goto L8;
        l(r2);
    L8:
        this.a.addView(r2, r5);
        return;
    L4:
        r5 = h(r3);
        goto L5
    }

    void b(View r2, boolean r3) {
        a(r2, -1, r3);
    }

    void c(View r2, int r3, ViewGroup.LayoutParams r4, boolean r5) {
        if (r3 >= 0) goto L4;
        int r6 = this.a.c();
    L5:
        this.b.e(r6, r5);
        if (r5 == false) goto L8;
        l(r2);
    L8:
        this.a.e(r2, r6, r4);
        return;
    L4:
        r6 = h(r3);
        goto L5
    }

    void d(int r2) {
        int r3 = h(r2);
        this.b.f(r3);
        this.a.f(r3);
    }

    View e(int r6) {
        int r0 = this.c.size();
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L12;
        View r2 = this.c.get(r1);
        RecyclerView.a0 r3 = this.a.d(r2);
        if (r3.getLayoutPosition() != r6) goto L11;
        if (r3.isInvalid() == true) goto L11;
        if (r3.isRemoved() == true) goto L11;
        return r2;
    L11:
        r1 = r1 + 1;
        goto L3
    L12:
        return null;
    }

    View f(int r2) {
        int r3 = h(r2);
        return this.a.a(r3);
    }

    int g() {
        return this.a.c() - this.c.size();
    }

    View i(int r2) {
        return this.a.a(r2);
    }

    int j() {
        return this.a.c();
    }

    void k(View r4) {
        int r0 = this.a.g(r4);
        if (r0 < 0) goto L7;
        this.b.h(r0);
        l(r4);
        return;
    L7:
        throw new IllegalArgumentException("view is not a child, cannot hide " + r4);
    }

    int m(View r3) {
        int r4 = this.a.g(r3);
        if (r4 != (-1)) goto L6;
        return -1;
    L6:
        if (this.b.d(r4) == false) goto L9;
        return -1;
    L9:
        return r4 - this.b.b(r4);
    }

    boolean n(View r2) {
        return this.c.contains(r2);
    }

    void o() {
        this.b.g();
        int r0 = this.c.size() - 1;
    L3:
        if (r0 < 0) goto L5;
        this.a.h(this.c.get(r0));
        this.c.remove(r0);
        r0 = r0 - 1;
        goto L3
    L5:
        this.a.removeAllViews();
    }

    void p(View r3) {
        int r0 = this.a.g(r3);
        if (r0 >= 0) goto L6;
        return;
    L6:
        if (this.b.f(r0) == false) goto L8;
        t(r3);
    L8:
        this.a.removeViewAt(r0);
    }

    void q(int r3) {
        int r4 = h(r3);
        View r0 = this.a.a(r4);
        if (r0 != null) goto L6;
        return;
    L6:
        if (this.b.f(r4) == false) goto L8;
        t(r0);
    L8:
        this.a.removeViewAt(r4);
    }

    boolean r(View r4) {
        int r0 = this.a.g(r4);
        if (r0 != (-1)) goto L7;
        t(r4);
        return true;
    L7:
        if (this.b.d(r0) == false) goto L10;
        this.b.f(r0);
        t(r4);
        this.a.removeViewAt(r0);
        return true;
    L10:
        return false;
    }

    void s(View r4) {
        int r0 = this.a.g(r4);
        if (r0 < 0) goto L11;
        if (this.b.d(r0) == false) goto L9;
        this.b.a(r0);
        t(r4);
        return;
    L9:
        throw new RuntimeException("trying to unhide a view that was not hidden" + r4);
    L11:
        throw new IllegalArgumentException("view is not a child, cannot hide " + r4);
    }

    public String toString() {
        return this.b.toString() + ", hidden list:" + this.c.size();
    }
}
