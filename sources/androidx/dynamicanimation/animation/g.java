package androidx.dynamicanimation.animation;

/* JADX INFO: loaded from: classes.dex */
public final class g extends b<g> {
    private h A;
    private float B;
    private boolean C;

    public <K> g(K r1, f<K> r2) {
        super(r1, r2);
        this.B = Float.MAX_VALUE;
    }

    private void o() {
        h r0 = this.A;
        if (r0 == null) goto L14;
        double r1 = r0.a();
        if (r1 > this.g) goto L12;
        if (r1 < this.h) goto L10;
        return;
    L10:
        throw new UnsupportedOperationException("Final position of the spring cannot be less than the min value.");
    L12:
        throw new UnsupportedOperationException("Final position of the spring cannot be greater than the max value.");
    L14:
        throw new UnsupportedOperationException("Incomplete SpringAnimation: Either final position or a spring force needs to be set.");
    }

    @Override // androidx.dynamicanimation.animation.b
    public void j() {
        o();
        this.A.g(e());
        super.j();
    }

    @Override // androidx.dynamicanimation.animation.b
    boolean l(long r21) {
        if (this.C == false) goto L10;
        float r1 = this.B;
        if (r1 == Float.MAX_VALUE) goto L7;
        this.A.e(r1);
        this.B = Float.MAX_VALUE;
    L7:
        this.b = this.A.a();
        this.a = 0.0f;
        this.C = false;
        return true;
    L10:
        if (this.B == Float.MAX_VALUE) goto L12;
        this.A.a();
        long r18 = r21 / 2;
        b.o r2 = this.A.h(this.b, this.a, r18);
        this.A.e(this.B);
        this.B = Float.MAX_VALUE;
        h r13 = this.A;
        double r14 = r2.a;
        double r16 = r2.b;
    L13:
        b.o r3 = r13.h(r14, r16, r18);
        this.b = r3.a;
        this.a = r3.b;
        float r4 = Math.max(this.b, this.h);
        this.b = r4;
        float r5 = Math.min(r4, this.g);
        this.b = r5;
        if (n(r5, this.a) == false) goto L17;
        this.b = this.A.a();
        this.a = 0.0f;
        return true;
    L17:
        return false;
    L12:
        r13 = this.A;
        r14 = this.b;
        r16 = this.a;
        r18 = r21;
        goto L13
    }

    public void m(float r2) {
        if (f() == false) goto L6;
        this.B = r2;
        return;
    L6:
        if (this.A != null) goto L8;
        this.A = new h(r2);
    L8:
        this.A.e(r2);
        j();
    }

    boolean n(float r2, float r3) {
        return this.A.c(r2, r3);
    }

    public g p(h r1) {
        this.A = r1;
        return this;
    }
}
