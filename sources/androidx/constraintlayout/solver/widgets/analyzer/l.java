package androidx.constraintlayout.solver.widgets.analyzer;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
class l {
    public static int g;
    public boolean a;
    WidgetRun b;
    WidgetRun c;
    ArrayList<WidgetRun> d;
    int e;
    int f;

    public l(WidgetRun r2, int r3) {
        this.d = new ArrayList();
        int r0 = g;
        this.e = r0;
        g = r0 + 1;
        this.b = r2;
        this.c = r2;
        this.f = r3;
    }

    private long c(DependencyNode r9, long r10) {
        WidgetRun r0 = r9.d;
        if ((r0 instanceof j) == false) goto L5;
        return r10;
    L5:
        int r1 = r9.k.size();
        int r2 = 0;
        long r3 = r10;
    L6:
        if (r2 >= r1) goto L15;
        d r5 = r9.k.get(r2);
        if ((r5 instanceof DependencyNode) == false) goto L13;
        DependencyNode r6 = (DependencyNode) r5;
        if (r6.d == r0) goto L13;
        r3 = Math.min(r3, c(r6, ((long) r6.f) + r10));
    L13:
        r2 = r2 + 1;
        goto L6
    L15:
        if (r9 != r0.i) goto L22;
        long r4 = r0.j();
        long r11 = r10 - r4;
        return Math.min(Math.min(r3, c(r0.h, r11)), r11 - ((long) r0.h.f));
    L22:
        return r3;
    }

    private long d(DependencyNode r9, long r10) {
        WidgetRun r0 = r9.d;
        if ((r0 instanceof j) == false) goto L5;
        return r10;
    L5:
        int r1 = r9.k.size();
        int r2 = 0;
        long r3 = r10;
    L6:
        if (r2 >= r1) goto L15;
        d r5 = r9.k.get(r2);
        if ((r5 instanceof DependencyNode) == false) goto L13;
        DependencyNode r6 = (DependencyNode) r5;
        if (r6.d == r0) goto L13;
        r3 = Math.max(r3, d(r6, ((long) r6.f) + r10));
    L13:
        r2 = r2 + 1;
        goto L6
    L15:
        if (r9 != r0.h) goto L22;
        long r4 = r0.j();
        long r11 = r10 + r4;
        return Math.max(Math.max(r3, d(r0.i, r11)), r11 - ((long) r0.i.f));
    L22:
        return r3;
    }

    public void a(WidgetRun r2) {
        this.d.add(r2);
        this.c = r2;
    }

    public long b(androidx.constraintlayout.solver.widgets.d r13, int r14) {
        WidgetRun r0 = this.b;
        long r2 = 0;
        if ((r0 instanceof c) == true) goto L5;
        if (r14 != 0) goto L12;
        if ((r0 instanceof k) == true) goto L14;
        return 0;
    L14:
        if (r14 != 0) goto L16;
        WidgetRun r1 = r13.e;
    L17:
        DependencyNode r3 = r1.h;
        if (r14 != 0) goto L20;
        WidgetRun r15 = r13.e;
    L21:
        DependencyNode r16 = r15.i;
        boolean r4 = r0.h.l.contains(r3);
        boolean r17 = this.b.i.l.contains(r16);
        long r5 = this.b.j();
        if (r4 == false) goto L34;
        if (r17 == false) goto L34;
        long r6 = d(this.b.h, 0);
        long r7 = c(this.b.i, 0);
        long r8 = r6 - r5;
        WidgetRun r18 = this.b;
        int r9 = r18.i.f;
        if (r8 < (-r9)) goto L27;
        r8 = r8 + ((long) r9);
    L27:
        int r10 = r18.h.f;
        long r11 = ((-r7) - r5) - ((long) r10);
        if (r11 < r10) goto L30;
        r11 = r11 - ((long) r10);
    L30:
        float r19 = r18.b.r(r14);
        if (r19 <= 0.0f) goto L33;
        r2 = (long) ((r11 / r19) + (r8 / (1.0f - r19)));
    L33:
        float r110 = r2;
        long r12 = (((long) ((r110 * r19) + 0.5f)) + r5) + ((long) ((r110 * (1.0f - r19)) + 0.5f));
        WidgetRun r111 = this.b;
        long r20 = ((long) r111.h.f) + r12;
    L41:
        return r20 - ((long) r111.i.f);
    L34:
        if (r4 == false) goto L37;
        DependencyNode r112 = this.b.h;
        long r113 = d(r112, r112.f);
        long r21 = ((long) this.b.h.f) + r5;
    L42:
        return Math.max(r113, r21);
    L37:
        if (r17 == false) goto L39;
        DependencyNode r114 = this.b.i;
        long r115 = c(r114, r114.f);
        r21 = ((long) (-this.b.i.f)) + r5;
        r113 = -r115;
        goto L42
    L39:
        WidgetRun r116 = this.b;
        r20 = ((long) r116.h.f) + r116.j();
        r111 = this.b;
        goto L41
    L20:
        r15 = r13.f;
        goto L21
    L16:
        r1 = r13.f;
        goto L17
    L12:
        if ((r0 instanceof m) == true) goto L14;
        return 0;
    L5:
        if (((c) r0).f == r14) goto L14;
        return 0;
    }
}
