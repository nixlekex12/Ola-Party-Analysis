package androidx.constraintlayout.motion.utils;

import androidx.constraintlayout.motion.widget.r;

/* JADX INFO: loaded from: classes.dex */
public class h {
    float a;
    float b;
    float c;
    float d;
    float e;
    float f;

    static {
    }

    public h() {
    }

    public void a(float r19, float r20, int r21, int r22, float[] r23) {
        float r3 = r23[0];
        float r5 = r23[1];
        float r7 = (r19 - 0.5f) * 2.0f;
        float r6 = (r20 - 0.5f) * 2.0f;
        float r4 = r3 + this.c;
        float r8 = r5 + this.d;
        float r9 = r4 + (this.a * r7);
        float r10 = r8 + (this.b * r6);
        float r11 = (float) Math.toRadians(this.f);
        float r12 = (float) Math.toRadians(this.e);
        double r13 = r11;
        double r14 = r22 * r6;
        float r15 = r9 + (((float) ((((double) ((-r21) * r7)) * Math.sin(r13)) - (Math.cos(r13) * r14))) * r12);
        float r16 = r10 + (r12 * ((float) ((((double) (r21 * r7)) * Math.cos(r13)) - (r14 * Math.sin(r13)))));
        r23[0] = r15;
        r23[1] = r16;
    }

    public void b() {
        this.e = 0.0f;
        this.d = 0.0f;
        this.c = 0.0f;
        this.b = 0.0f;
        this.a = 0.0f;
    }

    public void c(androidx.constraintlayout.motion.widget.g r1, float r2) {
        if (r1 == null) goto L5;
        this.e = r1.b(r2);
        return;
    }

    public void d(r r2, float r3) {
        if (r2 == null) goto L5;
        this.e = r2.b(r3);
        this.f = r2.a(r3);
        return;
    }

    public void e(androidx.constraintlayout.motion.widget.g r1, androidx.constraintlayout.motion.widget.g r2, float r3) {
        if (r1 != null) goto L5;
        if (r2 != null) goto L5;
        return;
    L5:
        if (r1 != null) goto L7;
        this.a = r1.b(r3);
    L7:
        if (r2 != null) goto L10;
        this.b = r2.b(r3);
        return;
    }

    public void f(r r1, r r2, float r3) {
        if (r1 == null) goto L4;
        this.a = r1.b(r3);
    L4:
        if (r2 == null) goto L7;
        this.b = r2.b(r3);
        return;
    }

    public void g(androidx.constraintlayout.motion.widget.g r1, androidx.constraintlayout.motion.widget.g r2, float r3) {
        if (r1 == null) goto L4;
        this.c = r1.b(r3);
    L4:
        if (r2 == null) goto L7;
        this.d = r2.b(r3);
        return;
    }

    public void h(r r1, r r2, float r3) {
        if (r1 == null) goto L4;
        this.c = r1.b(r3);
    L4:
        if (r2 == null) goto L7;
        this.d = r2.b(r3);
        return;
    }
}
