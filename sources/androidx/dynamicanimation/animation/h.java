package androidx.dynamicanimation.animation;

import androidx.annotation.FloatRange;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes.dex */
public final class h {
    double a;
    double b;
    private boolean c;
    private double d;
    private double e;
    private double f;
    private double g;
    private double h;
    private double i;
    private final b.o j;

    public h() {
        this.a = Math.sqrt(1500.0d);
        this.b = 0.5d;
        this.c = false;
        this.i = Double.MAX_VALUE;
        this.j = new b.o();
    }

    public h(float r3) {
        this.a = Math.sqrt(1500.0d);
        this.b = 0.5d;
        this.c = false;
        this.i = Double.MAX_VALUE;
        this.j = new b.o();
        this.i = r3;
    }

    private void b() {
        if (this.c == false) goto L6;
        return;
    L6:
        if (this.i == Double.MAX_VALUE) goto L18;
        double r0 = this.b;
        if (r0 <= 1.0d) goto L11;
        double r6 = this.a;
        this.f = ((-r0) * r6) + (r6 * Math.sqrt((r0 * r0) - 1.0d));
        double r1 = this.b;
        double r7 = this.a;
        this.g = ((-r1) * r7) - (r7 * Math.sqrt((r1 * r1) - 1.0d));
    L15:
        this.c = true;
        return;
    L11:
        if (r0 < 0.0d) goto L15;
        if (r0 >= 1.0d) goto L15;
        this.h = this.a * Math.sqrt(1.0d - (r0 * r0));
        goto L15
    L18:
        throw new IllegalStateException("Error: Final position of the spring must be set before the animation starts");
    }

    public float a() {
        return (float) this.i;
    }

    @RestrictTo
    public boolean c(float r5, float r6) {
        if (Math.abs(r6) < this.e) goto L5;
        return false;
    L5:
        if (Math.abs(r5 - a()) >= this.d) goto L10;
        return true;
    L10:
        return false;
    }

    public h d(@FloatRange float r3) {
        if (r3 < 0.0f) goto L7;
        this.b = r3;
        this.c = false;
        return this;
    L7:
        throw new IllegalArgumentException("Damping ratio must be non-negative");
    }

    public h e(float r3) {
        this.i = r3;
        return this;
    }

    public h f(@FloatRange float r3) {
        if (r3 <= 0.0f) goto L7;
        this.a = Math.sqrt(r3);
        this.c = false;
        return this;
    L7:
        throw new IllegalArgumentException("Spring stiffness constant must be positive.");
    }

    void g(double r3) {
        double r4 = Math.abs(r3);
        this.d = r4;
        this.e = r4 * 62.5d;
    }

    b.o h(double r16, double r18, long r20) {
        b();
        double r1 = r20 / 1000.0d;
        double r3 = r16 - this.i;
        double r5 = this.b;
        if (r5 <= 1.0d) goto L6;
        double r6 = this.g;
        double r11 = this.f;
        double r7 = r3 - (((r6 * r3) - r18) / (r6 - r11));
        double r4 = ((r3 * r6) - r18) / (r6 - r11);
        double r8 = (Math.pow(2.718281828459045d, r6 * r1) * r7) + (Math.pow(2.718281828459045d, this.f * r1) * r4);
        double r12 = this.g;
        double r9 = (r7 * r12) * Math.pow(2.718281828459045d, r12 * r1);
        double r13 = this.f;
        double r10 = r9 + ((r4 * r13) * Math.pow(2.718281828459045d, r13 * r1));
    L9:
        b.o r2 = this.j;
        r2.a = (float) (r8 + this.i);
        r2.b = (float) r10;
        return r2;
    L6:
        if (r5 != 1.0d) goto L8;
        double r14 = this.a;
        double r15 = r18 + (r14 * r3);
        double r17 = r3 + (r15 * r1);
        r8 = Math.pow(2.718281828459045d, (-r14) * r1) * r17;
        double r19 = r17 * Math.pow(2.718281828459045d, (-this.a) * r1);
        double r110 = this.a;
        r10 = (r15 * Math.pow(2.718281828459045d, (-r110) * r1)) + (r19 * (-r110));
        goto L9
    L8:
        double r21 = 1.0d / this.h;
        double r111 = this.a;
        double r22 = r21 * (((r5 * r111) * r3) + r18);
        double r23 = Math.pow(2.718281828459045d, ((-r5) * r111) * r1) * ((Math.cos(this.h * r1) * r3) + (Math.sin(this.h * r1) * r22));
        double r112 = this.a;
        double r24 = this.b;
        double r113 = ((-r112) * r23) * r24;
        double r25 = Math.pow(2.718281828459045d, ((-r24) * r112) * r1);
        double r114 = this.h;
        double r26 = ((-r114) * r3) * Math.sin(r114 * r1);
        double r27 = this.h;
        r10 = r113 + (r25 * (r26 + ((r22 * r27) * Math.cos(r27 * r1))));
        r8 = r23;
        goto L9
    }
}
