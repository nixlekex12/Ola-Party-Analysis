package com.applovin.impl;

import android.opengl.Matrix;

/* JADX INFO: loaded from: classes.dex */
final class i9 {
    private final float[] a;
    private final float[] b;
    private final fo c;
    private boolean d;

    public i9() {
        this.a = new float[16];
        this.b = new float[16];
        this.c = new fo();
    }

    public static void a(float[] r6, float[] r7) {
        Matrix.setIdentityM(r6, 0);
        float r2 = r7[10];
        float r4 = r7[8];
        float r3 = (float) Math.sqrt((r2 * r2) + (r4 * r4));
        float r5 = r7[10] / r3;
        r6[0] = r5;
        float r8 = r7[8];
        r6[2] = r8 / r3;
        r6[8] = (-r8) / r3;
        r6[10] = r5;
    }

    private static void b(float[] r12, float[] r13) {
        float r1 = r13[0];
        float r2 = -r13[1];
        float r14 = -r13[2];
        float r3 = Matrix.length(r1, r2, r14);
        if (r3 == 0.0f) goto L5;
        Matrix.setRotateM(r12, 0, (float) Math.toDegrees(r3), r1 / r3, r2 / r3, r14 / r3);
        return;
    L5:
        Matrix.setIdentityM(r12, 0);
    }

    public void a() {
        this.c.a();
        this.d = false;
    }

    public void a(long r2, float[] r4) {
        this.c.a(r2, r4);
    }

    public boolean a(float[] r8, long r9) {
        float[] r10 = (float[]) this.c.c(r9);
        if (r10 != null) goto L6;
        return false;
    L6:
        b(this.b, r10);
        if (this.d == true) goto L9;
        a(this.a, this.b);
        this.d = true;
    L9:
        Matrix.multiplyMM(r8, 0, this.a, 0, this.b, 0);
        return true;
    }
}
