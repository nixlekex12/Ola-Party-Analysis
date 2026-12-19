package androidx.recyclerview.widget;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: loaded from: classes.dex */
class a0 {

    @VisibleForTesting
    final androidx.collection.h<RecyclerView.a0, a> a;

    @VisibleForTesting
    final androidx.collection.e<RecyclerView.a0> b;

    static class a {
        static androidx.core.util.e<a> d;
        int a;

        @Nullable
        RecyclerView.ItemAnimator.c b;

        @Nullable
        RecyclerView.ItemAnimator.c c;

        static {
            d = new androidx.core.util.f(20);
        }

        private a() {
        }

        static void a() {
        L3:
            if (d.a() != null) goto L3;
        }

        static a b() {
            a r0 = d.a();
            if (r0 == null) goto L5;
            return r0;
        L5:
            return new a();
        }

        static void c(a r1) {
            r1.a = 0;
            r1.b = null;
            r1.c = null;
            d.b(r1);
        }
    }

    interface b {
        void a(RecyclerView.a0 r1, @Nullable RecyclerView.ItemAnimator.c r2, RecyclerView.ItemAnimator.c r3);

        void b(RecyclerView.a0 r1);

        void c(RecyclerView.a0 r1, @NonNull RecyclerView.ItemAnimator.c r2, @Nullable RecyclerView.ItemAnimator.c r3);

        void d(RecyclerView.a0 r1, @NonNull RecyclerView.ItemAnimator.c r2, @NonNull RecyclerView.ItemAnimator.c r3);
    }

    a0() {
        this.a = new androidx.collection.h();
        this.b = new androidx.collection.e();
    }

    private RecyclerView.ItemAnimator.c l(RecyclerView.a0 r5, int r6) {
        int r7 = this.a.i(r5);
        if (r7 >= 0) goto L5;
        return null;
    L5:
        a r1 = this.a.p(r7);
        if (r1 == null) goto L21;
        int r2 = r1.a;
        if ((r2 & r6) == 0) goto L21;
        int r0 = (~r6) & r2;
        r1.a = r0;
        if (r6 != 4) goto L13;
        RecyclerView.ItemAnimator.c r8 = r1.b;
    L16:
        if ((r0 & 12) != 0) goto L18;
        this.a.n(r7);
        a.c(r1);
    L18:
        return r8;
    L13:
        if (r6 != 8) goto L20;
        r8 = r1.c;
        goto L16
    L20:
        throw new IllegalArgumentException("Must provide flag PRE or POST");
    L21:
        return null;
    }

    void a(RecyclerView.a0 r3, RecyclerView.ItemAnimator.c r4) {
        a r0 = this.a.get(r3);
        if (r0 != null) goto L5;
        r0 = a.b();
        this.a.put(r3, r0);
    L5:
        r0.a |= 2;
        r0.b = r4;
    }

    void b(RecyclerView.a0 r3) {
        a r0 = this.a.get(r3);
        if (r0 != null) goto L5;
        r0 = a.b();
        this.a.put(r3, r0);
    L5:
        r0.a |= 1;
    }

    void c(long r2, RecyclerView.a0 r4) {
        this.b.m(r2, r4);
    }

    void d(RecyclerView.a0 r3, RecyclerView.ItemAnimator.c r4) {
        a r0 = this.a.get(r3);
        if (r0 != null) goto L5;
        r0 = a.b();
        this.a.put(r3, r0);
    L5:
        r0.c = r4;
        r0.a |= 8;
    }

    void e(RecyclerView.a0 r3, RecyclerView.ItemAnimator.c r4) {
        a r0 = this.a.get(r3);
        if (r0 != null) goto L5;
        r0 = a.b();
        this.a.put(r3, r0);
    L5:
        r0.b = r4;
        r0.a |= 4;
    }

    void f() {
        this.a.clear();
        this.b.c();
    }

    RecyclerView.a0 g(long r2) {
        return this.b.i(r2);
    }

    boolean h(RecyclerView.a0 r2) {
        a r3 = this.a.get(r2);
        if (r3 != null) goto L5;
    L7:
        return false;
    L5:
        if ((r3.a & 1) == 0) goto L7;
        return true;
    }

    boolean i(RecyclerView.a0 r2) {
        a r3 = this.a.get(r2);
        if (r3 != null) goto L5;
    L7:
        return false;
    L5:
        if ((r3.a & 4) == 0) goto L7;
        return true;
    }

    void j() {
        a.a();
    }

    public void k(RecyclerView.a0 r1) {
        p(r1);
    }

    @Nullable
    RecyclerView.ItemAnimator.c m(RecyclerView.a0 r2) {
        return l(r2, 8);
    }

    @Nullable
    RecyclerView.ItemAnimator.c n(RecyclerView.a0 r2) {
        return l(r2, 4);
    }

    void o(b r7) {
        int r0 = this.a.size() - 1;
    L3:
        if (r0 < 0) goto L27;
        RecyclerView.a0 r1 = this.a.l(r0);
        a r2 = this.a.n(r0);
        int r3 = r2.a;
        if ((r3 & 3) != 3) goto L8;
    L6:
        r7.b(r1);
    L26:
        a.c(r2);
        r0 = r0 - 1;
        goto L3
    L8:
        if ((r3 & 1) == 0) goto L15;
        RecyclerView.ItemAnimator.c r4 = r2.b;
        if (r4 == null) goto L6;
        RecyclerView.ItemAnimator.c r5 = r2.c;
    L13:
        r7.c(r1, r4, r5);
        goto L26
    L15:
        if ((r3 & 14) != 14) goto L18;
    L16:
        r7.a(r1, r2.b, r2.c);
        goto L26
    L18:
        if ((r3 & 12) != 12) goto L21;
        r7.d(r1, r2.b, r2.c);
        goto L26
    L21:
        if ((r3 & 4) == 0) goto L24;
        r4 = r2.b;
        r5 = null;
        goto L13
    L24:
        if ((r3 & 8) == 0) goto L26;
    }

    void p(RecyclerView.a0 r2) {
        a r3 = this.a.get(r2);
        if (r3 != null) goto L5;
        return;
    L5:
        r3.a &= -2;
    }

    void q(RecyclerView.a0 r3) {
        int r0 = this.b.q() - 1;
    L3:
        if (r0 < 0) goto L8;
        if (r3 == this.b.r(r0)) goto L6;
        r0 = r0 - 1;
        goto L3
    L6:
        this.b.o(r0);
    L8:
        a r4 = this.a.remove(r3);
        if (r4 == null) goto L14;
        a.c(r4);
        return;
    }
}
