package androidx.appcompat.widget;

/* JADX INFO: loaded from: classes.dex */
class z1 {
    private int a;
    private int b;
    private int c;
    private int d;
    private int e;
    private int f;
    private boolean g;
    private boolean h;

    z1() {
        this.c = Integer.MIN_VALUE;
        this.d = Integer.MIN_VALUE;
    }

    public int a() {
        if (this.g == false) goto L6;
        return this.a;
    L6:
        return this.b;
    }

    public int b() {
        return this.a;
    }

    public int c() {
        return this.b;
    }

    public int d() {
        if (this.g == false) goto L6;
        return this.b;
    L6:
        return this.a;
    }

    public void e(int r2, int r3) {
        this.h = false;
        if (r2 == Integer.MIN_VALUE) goto L5;
        this.e = r2;
        this.a = r2;
    L5:
        if (r3 == Integer.MIN_VALUE) goto L8;
        this.f = r3;
        this.b = r3;
        return;
    }

    public void f(boolean r2) {
        if (r2 != this.g) goto L5;
        return;
    L5:
        this.g = r2;
        if (this.h == true) goto L8;
        this.a = this.e;
    L24:
        int r3 = this.f;
    L25:
        this.b = r3;
        return;
    L8:
        if (r2 == false) goto L16;
        int r4 = this.d;
        if (r4 != Integer.MIN_VALUE) goto L13;
        r4 = this.e;
    L13:
        this.a = r4;
        r3 = this.c;
        if (r3 == Integer.MIN_VALUE) goto L24;
    L16:
        int r5 = this.c;
        if (r5 != Integer.MIN_VALUE) goto L20;
        r5 = this.e;
    L20:
        this.a = r5;
        r3 = this.d;
        if (r3 == Integer.MIN_VALUE) goto L24;
        goto L24
    }

    public void g(int r3, int r4) {
        this.c = r3;
        this.d = r4;
        this.h = true;
        if (this.g == false) goto L8;
        if (r4 == Integer.MIN_VALUE) goto L6;
        this.a = r4;
    L6:
        if (r3 == Integer.MIN_VALUE) goto L13;
        this.b = r3;
        return;
    L13:
        return;
    L8:
        if (r3 == Integer.MIN_VALUE) goto L10;
        this.a = r3;
    L10:
        if (r4 == Integer.MIN_VALUE) goto L15;
        this.b = r4;
        return;
    }
}
