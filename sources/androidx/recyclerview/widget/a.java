package androidx.recyclerview.widget;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class a implements t.a {
    private androidx.core.util.e<b> a;
    final ArrayList<b> b;
    final ArrayList<b> c;
    final InterfaceC0080a d;
    Runnable e;
    final boolean f;
    final t g;
    private int h;

    /* JADX INFO: renamed from: androidx.recyclerview.widget.a$a, reason: collision with other inner class name */
    interface InterfaceC0080a {
        void a(int r1, int r2);

        void b(b r1);

        void c(b r1);

        RecyclerView.a0 d(int r1);

        void e(int r1, int r2);

        void f(int r1, int r2);

        void g(int r1, int r2);

        void h(int r1, int r2, Object r3);
    }

    static final class b {
        int a;
        int b;
        Object c;
        int d;

        b(int r1, int r2, int r3, Object r4) {
            this.a = r1;
            this.b = r2;
            this.d = r3;
            this.c = r4;
        }

        String a() {
            int r0 = this.a;
            if (r0 != 1) goto L5;
            return "add";
        L5:
            if (r0 != 2) goto L7;
            return "rm";
        L7:
            if (r0 != 4) goto L9;
            return "up";
        L9:
            if (r0 == 8) goto L12;
            return "??";
        L12:
            return "mv";
        }

        public boolean equals(Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if ((r5 instanceof b) == true) goto L8;
            return false;
        L8:
            b r6 = (b) r5;
            int r1 = this.a;
            if (r1 == r6.a) goto L12;
            return false;
        L12:
            if (r1 != 8) goto L21;
            if (Math.abs(this.d - this.b) != 1) goto L21;
            if (this.d != r6.b) goto L21;
            if (this.b != r6.d) goto L21;
            return true;
        L21:
            if (this.d == r6.d) goto L24;
            return false;
        L24:
            if (this.b == r6.b) goto L26;
            return false;
        L26:
            Object r2 = this.c;
            Object r7 = r6.c;
            if (r2 != null) goto L29;
            if (r7 == null) goto L33;
            return false;
        L33:
            return true;
        L29:
            if (r2.equals(r7) == true) goto L33;
            return false;
        }

        public int hashCode() {
            return (((this.a * 31) + this.b) * 31) + this.d;
        }

        public String toString() {
            return Integer.toHexString(System.identityHashCode(this)) + "[" + a() + ",s:" + this.b + "c:" + this.d + ",p:" + this.c + "]";
        }
    }

    a(InterfaceC0080a r2) {
        this(r2, false);
    }

    a(InterfaceC0080a r3, boolean r4) {
        this.a = new androidx.core.util.f(30);
        this.b = new ArrayList();
        this.c = new ArrayList();
        this.h = 0;
        this.d = r3;
        this.f = r4;
        this.g = new t(this);
    }

    private void c(b r1) {
        v(r1);
    }

    private void d(b r1) {
        v(r1);
    }

    private void f(b r11) {
        int r0 = r11.b;
        int r1 = r11.d + r0;
        byte r3 = -1;
        int r4 = r0;
        int r5 = 0;
    L4:
        if (r4 >= r1) goto L23;
        if (this.d.d(r4) == null) goto L8;
    L14:
        if (r3 != 0) goto L16;
        k(a(2, r0, r5, null));
        boolean r6 = true;
    L17:
        byte r7 = 1;
    L18:
        if (r6 == false) goto L20;
        r4 = r4 - r5;
        r1 = r1 - r5;
        r5 = 1;
    L21:
        r4 = r4 + 1;
        r3 = r7;
        goto L4
    L20:
        r5 = r5 + 1;
        goto L21
    L16:
        r6 = false;
        goto L17
    L8:
        if (h(r4) == true) goto L14;
        if (r3 != 1) goto L12;
        v(a(2, r0, r5, null));
        r6 = true;
    L13:
        r7 = 0;
        goto L18
    L12:
        r6 = false;
        goto L13
    L23:
        if (r5 == r11.d) goto L25;
        b(r11);
        r11 = a(2, r0, r5, null);
    L25:
        if (r3 != 0) goto L27;
        k(r11);
        return;
    L27:
        v(r11);
    }

    private void g(b r10) {
        int r0 = r10.b;
        int r1 = r10.d + r0;
        int r3 = r0;
        byte r4 = -1;
        int r5 = 0;
    L4:
        if (r0 >= r1) goto L18;
        if (this.d.d(r0) == null) goto L8;
    L13:
        if (r4 != 0) goto L15;
        k(a(4, r3, r5, r10.c));
        r3 = r0;
        r5 = 0;
    L15:
        r4 = 1;
    L16:
        r5 = r5 + 1;
        r0 = r0 + 1;
        goto L4
    L8:
        if (h(r0) == true) goto L13;
        if (r4 != 1) goto L12;
        v(a(4, r3, r5, r10.c));
        r3 = r0;
        r5 = 0;
    L12:
        r4 = 0;
        goto L16
    L18:
        if (r5 == r10.d) goto L20;
        Object r2 = r10.c;
        b(r10);
        r10 = a(4, r3, r5, r2);
    L20:
        if (r4 != 0) goto L22;
        k(r10);
        return;
    L22:
        v(r10);
    }

    private boolean h(int r8) {
        int r0 = this.c.size();
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L17;
        b r3 = this.c.get(r2);
        int r4 = r3.a;
        if (r4 == 8) goto L7;
        if (r4 != 1) goto L16;
        int r5 = r3.b;
        int r6 = r3.d + r5;
    L11:
        if (r5 >= r6) goto L16;
        if (n(r5, r2 + 1) == r8) goto L14;
        r5 = r5 + 1;
        goto L11
    L14:
        return true;
    L16:
        r2 = r2 + 1;
        goto L3
    L7:
        if (n(r3.d, r2 + 1) != r8) goto L16;
        return true;
    L17:
        return false;
    }

    private void k(b r13) {
        int r0 = r13.a;
        if (r0 == 1) goto L37;
        if (r0 == 8) goto L37;
        int r1 = z(r13.b, r0);
        int r2 = r13.b;
        int r3 = r13.a;
        if (r3 == 2) goto L12;
        if (r3 != 4) goto L11;
        int r4 = 1;
    L13:
        int r7 = 1;
        int r8 = 1;
    L15:
        if (r7 >= r13.d) goto L32;
        int r9 = z(r13.b + (r4 * r7), r13.a);
        int r10 = r13.a;
        if (r10 == 2) goto L23;
        if (r10 == 4) goto L21;
    L19:
        boolean r11 = false;
    L25:
        if (r11 == false) goto L27;
        r8 = r8 + 1;
    L31:
        r7 = r7 + 1;
        goto L15
    L27:
        b r5 = a(r10, r1, r8, r13.c);
        l(r5, r2);
        b(r5);
        if (r13.a != 4) goto L30;
        r2 = r2 + r8;
    L30:
        r1 = r9;
        r8 = 1;
        goto L31
    L21:
        if (r9 != (r1 + 1)) goto L19;
    L22:
        r11 = true;
        goto L25
    L23:
        if (r9 != r1) goto L19;
    L32:
        Object r6 = r13.c;
        b(r13);
        if (r8 <= 0) goto L41;
        b r14 = a(r13.a, r1, r8, r6);
        l(r14, r2);
        b(r14);
        return;
    L41:
        return;
    L11:
        throw new IllegalArgumentException("op should be remove or update." + r13);
    L12:
        r4 = 0;
    L37:
        throw new IllegalArgumentException("should not dispatch add or move for pre layout");
    }

    private void v(b r4) {
        this.c.add(r4);
        int r0 = r4.a;
        if (r0 != 1) goto L5;
        this.d.e(r4.b, r4.d);
        return;
    L5:
        if (r0 != 2) goto L7;
        this.d.g(r4.b, r4.d);
        return;
    L7:
        if (r0 != 4) goto L9;
        this.d.h(r4.b, r4.d, r4.c);
        return;
    L9:
        if (r0 != 8) goto L12;
        this.d.a(r4.b, r4.d);
        return;
    L12:
        throw new IllegalArgumentException("Unknown update op type for " + r4);
    }

    private int z(int r9, int r10) {
        int r0 = this.c.size() - 1;
    L4:
        if (r0 < 0) goto L44;
        b r3 = this.c.get(r0);
        int r4 = r3.a;
        if (r4 != 8) goto L32;
        int r2 = r3.b;
        int r5 = r3.d;
        if (r2 >= r5) goto L10;
        int r6 = r2;
        int r7 = r5;
    L11:
        if (r9 < r6) goto L26;
        if (r9 > r7) goto L26;
        if (r6 != r2) goto L20;
        if (r10 != 1) goto L17;
        int r8 = r5 + 1;
    L16:
        r3.d = r8;
    L19:
        r9 = r9 + 1;
    L43:
        r0 = r0 - 1;
        goto L4
    L17:
        if (r10 != 2) goto L19;
        r8 = r5 - 1;
        goto L16
    L20:
        if (r10 != 1) goto L23;
        int r11 = r2 + 1;
    L22:
        r3.b = r11;
    L25:
        r9 = r9 - 1;
        goto L43
    L23:
        if (r10 != 2) goto L25;
        r11 = r2 - 1;
    L26:
        if (r9 >= r2) goto L43;
        if (r10 != 1) goto L30;
        r3.b = r2 + 1;
        int r12 = r5 + 1;
    L29:
        r3.d = r12;
        goto L43
    L30:
        if (r10 != 2) goto L43;
        r3.b = r2 - 1;
        r12 = r5 - 1;
        goto L29
    L10:
        r7 = r2;
        r6 = r5;
        goto L11
    L32:
        int r13 = r3.b;
        if (r13 > r9) goto L38;
        if (r4 != 1) goto L36;
        r9 = r9 - r3.d;
        goto L43
    L36:
        if (r4 != 2) goto L43;
        r9 = r9 + r3.d;
        goto L43
    L38:
        if (r10 != 1) goto L41;
        int r14 = r13 + 1;
    L40:
        r3.b = r14;
        goto L43
    L41:
        if (r10 != 2) goto L43;
        r14 = r13 - 1;
        goto L40
    L44:
        int r15 = this.c.size() - 1;
    L45:
        if (r15 < 0) goto L56;
        b r1 = this.c.get(r15);
        if (r1.a != 8) goto L53;
        int r16 = r1.d;
        if (r16 == r1.b) goto L54;
        if (r16 < 0) goto L54;
    L55:
        r15 = r15 - 1;
    L54:
        this.c.remove(r15);
        b(r1);
        goto L55
    L53:
        if (r1.d > 0) goto L55;
    L56:
        return r9;
    }

    @Override // androidx.recyclerview.widget.t.a
    public b a(int r2, int r3, int r4, Object r5) {
        b r0 = this.a.a();
        if (r0 == null) goto L7;
        r0.a = r2;
        r0.b = r3;
        r0.d = r4;
        r0.c = r5;
        return r0;
    L7:
        return new b(r2, r3, r4, r5);
    }

    @Override // androidx.recyclerview.widget.t.a
    public void b(b r2) {
        if (this.f == true) goto L6;
        r2.c = null;
        this.a.b(r2);
        return;
    }

    public int e(int r6) {
        int r0 = this.b.size();
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L30;
        b r2 = this.b.get(r1);
        int r3 = r2.a;
        if (r3 == 1) goto L27;
        if (r3 != 2) goto L9;
        int r4 = r2.b;
        if (r4 > r6) goto L29;
        int r5 = r2.d;
        if ((r4 + r5) > r6) goto L23;
        r6 = r6 - r5;
        goto L29
    L23:
        return -1;
    L29:
        r1 = r1 + 1;
        goto L3
    L9:
        if (r3 != 8) goto L29;
        int r7 = r2.b;
        if (r7 != r6) goto L14;
        r6 = r2.d;
        goto L29
    L14:
        if (r7 >= r6) goto L17;
        r6 = r6 - 1;
    L17:
        if (r2.d > r6) goto L29;
        r6 = r6 + 1;
        goto L29
    L27:
        if (r2.b > r6) goto L29;
        r6 = r6 + r2.d;
        goto L29
    L30:
        return r6;
    }

    void i() {
        int r0 = this.c.size();
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L5;
        this.d.c(this.c.get(r2));
        r2 = r2 + 1;
        goto L3
    L5:
        x(this.c);
        this.h = 0;
    }

    void j() {
        i();
        int r0 = this.b.size();
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L21;
        b r3 = this.b.get(r2);
        int r4 = r3.a;
        if (r4 != 1) goto L7;
        this.d.c(r3);
        this.d.e(r3.b, r3.d);
    L17:
        Runnable r5 = this.e;
        if (r5 == null) goto L20;
        r5.run();
    L20:
        r2 = r2 + 1;
        goto L3
    L7:
        if (r4 != 2) goto L9;
        this.d.c(r3);
        this.d.f(r3.b, r3.d);
        goto L17
    L9:
        if (r4 != 4) goto L11;
        this.d.c(r3);
        this.d.h(r3.b, r3.d, r3.c);
        goto L17
    L11:
        if (r4 != 8) goto L17;
        this.d.c(r3);
        this.d.a(r3.b, r3.d);
        goto L17
    L21:
        x(this.b);
        this.h = 0;
    }

    void l(b r3, int r4) {
        this.d.b(r3);
        int r0 = r3.a;
        if (r0 != 2) goto L5;
        this.d.f(r4, r3.d);
        return;
    L5:
        if (r0 != 4) goto L8;
        this.d.h(r4, r3.d, r3.c);
        return;
    L8:
        throw new IllegalArgumentException("only remove and update ops can be dispatched in first pass");
    }

    int m(int r2) {
        return n(r2, 0);
    }

    int n(int r6, int r7) {
        int r0 = this.c.size();
    L3:
        if (r7 >= r0) goto L27;
        b r1 = this.c.get(r7);
        int r2 = r1.a;
        if (r2 != 8) goto L14;
        int r3 = r1.b;
        if (r3 != r6) goto L9;
        r6 = r1.d;
    L26:
        r7 = r7 + 1;
        goto L3
    L9:
        if (r3 >= r6) goto L12;
        r6 = r6 - 1;
    L12:
        if (r1.d > r6) goto L26;
        r6 = r6 + 1;
        goto L26
    L14:
        int r4 = r1.b;
        if (r4 > r6) goto L26;
        if (r2 != 2) goto L24;
        int r5 = r1.d;
        if (r6 < (r4 + r5)) goto L20;
        r6 = r6 - r5;
        goto L26
    L20:
        return -1;
    L24:
        if (r2 != 1) goto L26;
        r6 = r6 + r1.d;
        goto L26
    L27:
        return r6;
    }

    boolean o(int r2) {
        if ((r2 & this.h) == 0) goto L5;
        return true;
    L5:
        return false;
    }

    boolean p() {
        if (this.b.size() <= 0) goto L5;
        return true;
    L5:
        return false;
    }

    boolean q() {
        if (this.c.isEmpty() == false) goto L5;
    L7:
        return false;
    L5:
        if (this.b.isEmpty() == true) goto L7;
        return true;
    }

    boolean r(int r5, int r6, Object r7) {
        if (r6 >= 1) goto L5;
        return false;
    L5:
        this.b.add(a(4, r5, r6, r7));
        this.h |= 4;
        if (this.b.size() != 1) goto L9;
        return true;
    L9:
        return false;
    }

    boolean s(int r5, int r6) {
        if (r6 >= 1) goto L5;
        return false;
    L5:
        this.b.add(a(1, r5, r6, null));
        this.h |= 1;
        if (this.b.size() != 1) goto L9;
        return true;
    L9:
        return false;
    }

    boolean t(int r5, int r6, int r7) {
        if (r5 != r6) goto L6;
        return false;
    L6:
        if (r7 != 1) goto L12;
        this.b.add(a(8, r5, r6, null));
        this.h |= 8;
        if (this.b.size() != 1) goto L13;
        return true;
    L13:
        return false;
    L12:
        throw new IllegalArgumentException("Moving more than 1 item is not supported yet");
    }

    boolean u(int r6, int r7) {
        if (r7 >= 1) goto L5;
        return false;
    L5:
        this.b.add(a(2, r6, r7, null));
        this.h |= 2;
        if (this.b.size() != 1) goto L9;
        return true;
    L9:
        return false;
    }

    void w() {
        this.g.b(this.b);
        int r0 = this.b.size();
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L21;
        b r2 = this.b.get(r1);
        int r3 = r2.a;
        if (r3 != 1) goto L7;
        c(r2);
    L17:
        Runnable r4 = this.e;
        if (r4 == null) goto L20;
        r4.run();
    L20:
        r1 = r1 + 1;
        goto L3
    L7:
        if (r3 != 2) goto L9;
        f(r2);
        goto L17
    L9:
        if (r3 != 4) goto L11;
        g(r2);
        goto L17
    L11:
        if (r3 != 8) goto L17;
        d(r2);
        goto L17
    L21:
        this.b.clear();
    }

    void x(List<b> r4) {
        int r0 = r4.size();
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L5;
        b(r4.get(r1));
        r1 = r1 + 1;
        goto L3
    L5:
        r4.clear();
    }

    void y() {
        x(this.b);
        x(this.c);
        this.h = 0;
    }
}
