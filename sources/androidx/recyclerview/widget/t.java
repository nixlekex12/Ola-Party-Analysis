package androidx.recyclerview.widget;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
class t {
    final a a;

    interface a {
        androidx.recyclerview.widget.a.b a(int r1, int r2, int r3, Object r4);

        void b(androidx.recyclerview.widget.a.b r1);
    }

    t(a r1) {
        this.a = r1;
    }

    private int a(List<androidx.recyclerview.widget.a.b> r6) {
        int r0 = r6.size() - 1;
        boolean r2 = false;
    L3:
        if (r0 < 0) goto L10;
        if (r6.get(r0).a != 8) goto L8;
        if (r2 == false) goto L9;
        return r0;
    L9:
        r0 = r0 - 1;
        goto L3
    L8:
        r2 = true;
        goto L9
    L10:
        return -1;
    }

    private void c(List<androidx.recyclerview.widget.a.b> r5, int r6, androidx.recyclerview.widget.a.b r7, int r8, androidx.recyclerview.widget.a.b r9) {
        int r0 = r7.d;
        int r1 = r9.b;
        if (r0 >= r1) goto L5;
        int r2 = -1;
    L6:
        int r3 = r7.b;
        if (r3 >= r1) goto L9;
        r2 = r2 + 1;
    L9:
        if (r1 > r3) goto L11;
        r7.b = r3 + r9.d;
    L11:
        int r4 = r9.b;
        if (r4 > r0) goto L14;
        r7.d = r0 + r9.d;
    L14:
        r9.b = r4 + r2;
        r5.set(r6, r9);
        r5.set(r8, r7);
        return;
    L5:
        r2 = 0;
        goto L6
    }

    private void d(List<androidx.recyclerview.widget.a.b> r8, int r9, int r10) {
        androidx.recyclerview.widget.a.b r4 = r8.get(r9);
        androidx.recyclerview.widget.a.b r6 = r8.get(r10);
        int r0 = r6.a;
        if (r0 != 1) goto L5;
        c(r8, r9, r4, r10, r6);
        return;
    L5:
        if (r0 != 2) goto L7;
        e(r8, r9, r4, r10, r6);
        return;
    L7:
        if (r0 != 4) goto L15;
        f(r8, r9, r4, r10, r6);
        return;
    }

    void b(List<androidx.recyclerview.widget.a.b> r3) {
    L2:
        int r0 = a(r3);
        if (r0 == (-1)) goto L5;
        d(r3, r0, r0 + 1);
        goto L2
    }

    void e(List<androidx.recyclerview.widget.a.b> r10, int r11, androidx.recyclerview.widget.a.b r12, int r13, androidx.recyclerview.widget.a.b r14) {
        int r0 = r12.b;
        int r1 = r12.d;
        boolean r2 = false;
        int r4 = r14.b;
        if (r0 >= r1) goto L10;
        if (r4 == r0) goto L6;
    L8:
        boolean r3 = false;
    L16:
        int r5 = r14.b;
        if (r1 >= r5) goto L19;
        r14.b = r5 - 1;
    L25:
        int r6 = r12.b;
        int r7 = r14.b;
        androidx.recyclerview.widget.a.b r8 = null;
        if (r6 > r7) goto L28;
        r14.b = r7 + 1;
    L31:
        if (r2 == false) goto L34;
        r10.set(r11, r14);
        r10.remove(r13);
        this.a.b(r12);
        return;
    L34:
        if (r3 == false) goto L48;
        if (r8 == null) goto L42;
        int r9 = r12.b;
        if (r9 <= r8.b) goto L39;
        r12.b = r9 - r8.d;
    L39:
        int r15 = r12.d;
        if (r15 <= r8.b) goto L42;
        r12.d = r15 - r8.d;
    L42:
        int r16 = r12.b;
        if (r16 <= r14.b) goto L45;
        r12.b = r16 - r14.d;
    L45:
        int r17 = r12.d;
        if (r17 > r14.b) goto L60;
    L61:
        r10.set(r11, r14);
        if (r12.b == r12.d) goto L64;
        r10.set(r13, r12);
    L65:
        if (r8 == null) goto L69;
        r10.add(r11, r8);
        return;
    L69:
        return;
    L64:
        r10.remove(r13);
    L60:
        r12.d = r17 - r14.d;
        goto L61
    L48:
        if (r8 == null) goto L55;
        int r18 = r12.b;
        if (r18 < r8.b) goto L52;
        r12.b = r18 - r8.d;
    L52:
        int r19 = r12.d;
        if (r19 < r8.b) goto L55;
        r12.d = r19 - r8.d;
    L55:
        int r20 = r12.b;
        if (r20 < r14.b) goto L58;
        r12.b = r20 - r14.d;
    L58:
        r17 = r12.d;
        if (r17 < r14.b) goto L61;
    L28:
        int r21 = r14.d;
        if (r6 >= (r7 + r21)) goto L31;
        int r22 = (r7 + r21) - r6;
        r8 = this.a.a(2, r6 + 1, r22, null);
        r14.d = r12.b - r14.b;
        goto L31
    L19:
        int r23 = r14.d;
        if (r1 >= (r5 + r23)) goto L25;
        r14.d = r23 - 1;
        r12.a = 2;
        r12.d = 1;
        if (r14.d != 0) goto L68;
        r10.remove(r13);
        this.a.b(r14);
        return;
    L68:
        return;
    L6:
        if (r14.d != (r1 - r0)) goto L8;
        r3 = false;
    L14:
        r2 = true;
        goto L16
    L10:
        if (r4 == (r1 + 1)) goto L12;
    L15:
        r3 = true;
        goto L16
    L12:
        if (r14.d != (r0 - r1)) goto L15;
        r3 = true;
        goto L14
    }

    void f(List<androidx.recyclerview.widget.a.b> r9, int r10, androidx.recyclerview.widget.a.b r11, int r12, androidx.recyclerview.widget.a.b r13) {
        int r0 = r11.d;
        int r1 = r13.b;
        androidx.recyclerview.widget.a.b r3 = null;
        if (r0 >= r1) goto L5;
        r13.b = r1 - 1;
    L8:
        androidx.recyclerview.widget.a.b r2 = null;
    L9:
        int r4 = r11.b;
        int r5 = r13.b;
        if (r4 > r5) goto L12;
        r13.b = r5 + 1;
    L15:
        r9.set(r12, r11);
        if (r13.d <= 0) goto L18;
        r9.set(r10, r13);
    L19:
        if (r2 == null) goto L21;
        r9.add(r10, r2);
    L21:
        if (r3 == null) goto L24;
        r9.add(r10, r3);
        return;
    L24:
        return;
    L18:
        r9.remove(r10);
        this.a.b(r13);
        goto L19
    L12:
        int r6 = r13.d;
        if (r4 >= (r5 + r6)) goto L15;
        int r7 = (r5 + r6) - r4;
        r3 = this.a.a(4, r4 + 1, r7, r13.c);
        r13.d -= r7;
        goto L15
    L5:
        int r8 = r13.d;
        if (r0 >= (r1 + r8)) goto L8;
        r13.d = r8 - 1;
        r2 = this.a.a(4, r11.b, 1, r13.c);
        goto L9
    }
}
