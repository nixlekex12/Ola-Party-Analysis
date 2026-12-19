package androidx.constraintlayout.motion.widget;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintAttribute;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
class p implements Comparable<p> {
    static String[] q;
    androidx.constraintlayout.motion.utils.c a;
    int b;
    float c;
    float d;
    float f;
    float g;
    float h;
    float i;
    float j;
    float k;
    int l;
    LinkedHashMap<String, ConstraintAttribute> m;
    int n;
    double[] o;
    double[] p;

    static {
        q = new String[]{"position", "x", "y", "width", "height", "pathRotate"};
    }

    public p() {
        this.j = Float.NaN;
        this.k = Float.NaN;
        this.l = c.f;
        this.m = new LinkedHashMap();
        this.n = 0;
        this.o = new double[18];
        this.p = new double[18];
    }

    public p(int r3, int r4, i r5, p r6, p r7) {
        this.j = Float.NaN;
        this.k = Float.NaN;
        this.l = c.f;
        this.m = new LinkedHashMap();
        this.n = 0;
        this.o = new double[18];
        this.p = new double[18];
        int r0 = r5.q;
        if (r0 != 1) goto L5;
        q(r5, r6, r7);
        return;
    L5:
        if (r0 == 2) goto L8;
        p(r5, r6, r7);
        return;
    L8:
        r(r3, r4, r5, r6, r7);
    }

    private boolean c(float r4, float r5) {
        if (Float.isNaN(r4) == true) goto L13;
        if (Float.isNaN(r5) == true) goto L13;
        if (Math.abs(r4 - r5) > 1.0E-6f) goto L17;
        return false;
    L17:
        return true;
    L13:
        if (Float.isNaN(r4) != Float.isNaN(r5)) goto L18;
        return false;
    L18:
        return true;
    }

    public void a(androidx.constraintlayout.widget.b.a r6) {
        this.a = androidx.constraintlayout.motion.utils.c.c(r6.c.c);
        androidx.constraintlayout.widget.b.c r0 = r6.c;
        this.l = r0.d;
        this.j = r0.g;
        this.b = r0.e;
        this.k = r6.b.e;
        Iterator<String> r1 = r6.f.keySet().iterator();
    L4:
        if (r1.hasNext() == false) goto L8;
        String r2 = r1.next();
        ConstraintAttribute r3 = r6.f.get(r2);
        if (r3.c() == ConstraintAttribute.AttributeType.STRING_TYPE) goto L4;
        this.m.put(r2, r3);
        goto L4
    }

    public int b(@NonNull p r2) {
        return Float.compare(this.d, r2.d);
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(@NonNull p r1) {
        return b(r1);
    }

    void d(p r4, boolean[] r5, String[] r6, boolean r7) {
        r5[0] = r5[0] | c(this.d, r4.d);
        r5[1] = r5[1] | (c(this.f, r4.f) | r7);
        boolean r0 = r5[2];
        r5[2] = (r7 | c(this.g, r4.g)) | r0;
        r5[3] = r5[3] | c(this.h, r4.h);
        boolean r8 = r5[4];
        r5[4] = c(this.i, r4.i) | r8;
    }

    void e(double[] r9, int[] r10) {
        int r3 = 0;
        float[] r1 = {this.d, this.f, this.g, this.h, this.i, this.j};
        int r2 = 0;
    L4:
        if (r3 >= r10.length) goto L9;
        int r4 = r10[r3];
        if (r4 >= 6) goto L8;
        r9[r2] = r1[r4];
        r2 = r2 + 1;
    L8:
        r3 = r3 + 1;
        goto L4
    }

    void f(int[] r10, double[] r11, float[] r12, int r13) {
        float r0 = this.f;
        float r1 = this.g;
        float r2 = this.h;
        float r3 = this.i;
        int r4 = 0;
    L4:
        if (r4 >= r10.length) goto L19;
        float r5 = (float) r11[r4];
        int r7 = r10[r4];
        if (r7 != 1) goto L8;
        r0 = r5;
    L18:
        r4 = r4 + 1;
        goto L4
    L8:
        if (r7 != 2) goto L10;
        r1 = r5;
        goto L18
    L10:
        if (r7 != 3) goto L12;
        r2 = r5;
        goto L18
    L12:
        if (r7 != 4) goto L18;
        r3 = r5;
        goto L18
    L19:
        r12[r13] = (r0 + (r2 / 2.0f)) + 0.0f;
        r12[r13 + 1] = (r1 + (r3 / 2.0f)) + 0.0f;
    }

    int g(String r6, double[] r7, int r8) {
        ConstraintAttribute r9 = this.m.get(r6);
        if (r9.f() != 1) goto L6;
        r7[r8] = r9.d();
        return 1;
    L6:
        int r0 = r9.f();
        float[] r1 = new float[r0];
        r9.e(r1);
        int r10 = 0;
    L7:
        if (r10 >= r0) goto L9;
        r7[r8] = r1[r10];
        r10 = r10 + 1;
        r8 = r8 + 1;
        goto L7
    L9:
        return r0;
    }

    int h(String r2) {
        return this.m.get(r2).f();
    }

    void i(int[] r9, double[] r10, float[] r11, int r12) {
        float r0 = this.f;
        float r1 = this.g;
        float r2 = this.h;
        float r3 = this.i;
        int r4 = 0;
    L4:
        if (r4 >= r9.length) goto L19;
        float r5 = (float) r10[r4];
        int r6 = r9[r4];
        if (r6 != 1) goto L8;
        r0 = r5;
    L18:
        r4 = r4 + 1;
        goto L4
    L8:
        if (r6 != 2) goto L10;
        r1 = r5;
        goto L18
    L10:
        if (r6 != 3) goto L12;
        r2 = r5;
        goto L18
    L12:
        if (r6 != 4) goto L18;
        r3 = r5;
        goto L18
    L19:
        float r7 = r2 + r0;
        float r8 = r3 + r1;
        Float.isNaN(Float.NaN);
        Float.isNaN(Float.NaN);
        float r13 = r0 + 0.0f;
        float r14 = r1 + 0.0f;
        float r15 = r7 + 0.0f;
        float r16 = r8 + 0.0f;
        int r17 = r12 + 1;
        r11[r12] = r13;
        int r18 = r17 + 1;
        r11[r17] = r14;
        int r19 = r18 + 1;
        r11[r18] = r15;
        int r110 = r19 + 1;
        r11[r19] = r1 + 0.0f;
        int r20 = r110 + 1;
        r11[r110] = r7 + 0.0f;
        int r111 = r20 + 1;
        r11[r20] = r16;
        int r21 = r111 + 1;
        r11[r111] = r0 + 0.0f;
        r11[r21] = r8 + 0.0f;
    }

    boolean o(String r2) {
        return this.m.containsKey(r2);
    }

    void p(i r18, p r19, p r20) {
        float r4 = r18.a / 100.0f;
        this.c = r4;
        this.b = r18.j;
        if (Float.isNaN(r18.k) == false) goto L5;
        float r5 = r4;
    L7:
        if (Float.isNaN(r18.l) == false) goto L9;
        float r6 = r4;
    L10:
        float r7 = r20.h;
        float r8 = r19.h;
        float r10 = r20.i;
        float r11 = r19.i;
        this.d = this.c;
        float r13 = r19.f;
        float r1 = r19.g;
        float r2 = r20.f + (r7 / 2.0f);
        float r3 = r2 - ((r8 / 2.0f) + r13);
        float r9 = (r20.g + (r10 / 2.0f)) - (r1 + (r11 / 2.0f));
        float r12 = (r7 - r8) * r5;
        float r14 = r12 / 2.0f;
        this.f = (int) ((r13 + (r3 * r4)) - r14);
        float r15 = (r10 - r11) * r6;
        float r16 = r15 / 2.0f;
        this.g = (int) ((r1 + (r9 * r4)) - r16);
        this.h = (int) (r8 + r12);
        this.i = (int) (r11 + r15);
        if (Float.isNaN(r18.m) == false) goto L13;
        float r17 = r4;
    L14:
        float r21 = 0.0f;
        if (Float.isNaN(r18.p) == false) goto L17;
        float r22 = 0.0f;
    L19:
        if (Float.isNaN(r18.n) == true) goto L23;
        r4 = r18.n;
    L23:
        if (Float.isNaN(r18.o) == true) goto L26;
        r21 = r18.o;
    L26:
        this.n = 2;
        this.f = (int) (((r19.f + (r17 * r3)) + (r21 * r9)) - r14);
        this.g = (int) (((r19.g + (r3 * r22)) + (r9 * r4)) - r16);
        this.a = androidx.constraintlayout.motion.utils.c.c(r18.h);
        this.l = r18.i;
        return;
    L17:
        r22 = r18.p;
        goto L19
    L13:
        r17 = r18.m;
        goto L14
    L9:
        r6 = r18.l;
        goto L10
    L5:
        r5 = r18.k;
        goto L7
    }

    void q(i r17, p r18, p r19) {
        float r4 = r17.a / 100.0f;
        this.c = r4;
        this.b = r17.j;
        if (Float.isNaN(r17.k) == false) goto L5;
        float r5 = r4;
    L7:
        if (Float.isNaN(r17.l) == false) goto L9;
        float r6 = r4;
    L10:
        float r7 = r19.h - r18.h;
        float r8 = r19.i - r18.i;
        this.d = this.c;
        if (Float.isNaN(r17.m) == true) goto L14;
        r4 = r17.m;
    L14:
        float r9 = r18.f;
        float r10 = r18.h;
        float r13 = r18.g;
        float r14 = r18.i;
        float r2 = r19.f + (r19.h / 2.0f);
        float r3 = r2 - ((r10 / 2.0f) + r9);
        float r1 = (r19.g + (r19.i / 2.0f)) - ((r14 / 2.0f) + r13);
        float r11 = r3 * r4;
        float r12 = r7 * r5;
        float r15 = r12 / 2.0f;
        this.f = (int) ((r9 + r11) - r15);
        float r16 = r4 * r1;
        float r20 = r8 * r6;
        float r21 = r20 / 2.0f;
        this.g = (int) ((r13 + r16) - r21);
        this.h = (int) (r10 + r12);
        this.i = (int) (r14 + r20);
        if (Float.isNaN(r17.n) == false) goto L17;
        float r22 = 0.0f;
    L18:
        this.n = 1;
        float r23 = (int) ((r18.f + r11) - r15);
        float r24 = (int) ((r18.g + r16) - r21);
        this.f = r23 + ((-r1) * r22);
        this.g = r24 + (r3 * r22);
        this.a = androidx.constraintlayout.motion.utils.c.c(r17.h);
        this.l = r17.i;
        return;
    L17:
        r22 = r17.n;
        goto L18
    L9:
        r6 = r17.l;
        goto L10
    L5:
        r5 = r17.k;
        goto L7
    }

    void r(int r18, int r19, i r20, p r21, p r22) {
        float r4 = r20.a / 100.0f;
        this.c = r4;
        this.b = r20.j;
        if (Float.isNaN(r20.k) == false) goto L5;
        float r5 = r4;
    L7:
        if (Float.isNaN(r20.l) == false) goto L9;
        float r6 = r4;
    L10:
        float r7 = r22.h;
        float r8 = r21.h;
        float r10 = r22.i;
        float r11 = r21.i;
        this.d = this.c;
        float r13 = r21.f;
        float r2 = r21.g;
        float r1 = r22.f + (r7 / 2.0f);
        float r3 = r22.g + (r10 / 2.0f);
        float r9 = (r7 - r8) * r5;
        this.f = (int) ((r13 + ((r1 - ((r8 / 2.0f) + r13)) * r4)) - (r9 / 2.0f));
        float r12 = (r10 - r11) * r6;
        this.g = (int) ((r2 + ((r3 - (r2 + (r11 / 2.0f))) * r4)) - (r12 / 2.0f));
        this.h = (int) (r8 + r9);
        this.i = (int) (r11 + r12);
        this.n = 3;
        if (Float.isNaN(r20.m) == true) goto L14;
        this.f = (int) (r20.m * ((int) (r18 - this.h)));
    L14:
        if (Float.isNaN(r20.n) == true) goto L16;
        this.g = (int) (r20.n * ((int) (r19 - this.i)));
    L16:
        this.a = androidx.constraintlayout.motion.utils.c.c(r20.h);
        this.l = r20.i;
        return;
    L9:
        r6 = r20.l;
        goto L10
    L5:
        r5 = r20.k;
        goto L7
    }

    void s(float r1, float r2, float r3, float r4) {
        this.f = r1;
        this.g = r2;
        this.h = r3;
        this.i = r4;
    }

    void t(float r13, float r14, float[] r15, int[] r16, double[] r17, double[] r18) {
        int r3 = 0;
        float r4 = 0.0f;
        float r5 = 0.0f;
        float r6 = 0.0f;
        float r7 = 0.0f;
    L4:
        if (r3 >= r16.length) goto L19;
        float r8 = (float) r17[r3];
        double r10 = r18[r3];
        int r11 = r16[r3];
        if (r11 != 1) goto L8;
        r4 = r8;
    L18:
        r3 = r3 + 1;
        goto L4
    L8:
        if (r11 != 2) goto L10;
        r6 = r8;
        goto L18
    L10:
        if (r11 != 3) goto L12;
        r5 = r8;
        goto L18
    L12:
        if (r11 != 4) goto L18;
        r7 = r8;
        goto L18
    L19:
        float r9 = r4 - ((0.0f * r5) / 2.0f);
        float r12 = r6 - ((0.0f * r7) / 2.0f);
        float r19 = (r5 * 1.0f) + r9;
        float r20 = (r7 * 1.0f) + r12;
        r15[0] = ((r9 * (1.0f - r13)) + (r19 * r13)) + 0.0f;
        r15[1] = ((r12 * (1.0f - r14)) + (r20 * r14)) + 0.0f;
    }

    void u(View r22, int[] r23, double[] r24, double[] r25, double[] r26) {
        float r3 = this.f;
        float r4 = this.g;
        float r5 = this.h;
        float r6 = this.i;
        if (r23.length != 0) goto L5;
    L7:
        Arrays.fill(this.o, Double.NaN);
        int r9 = 0;
    L9:
        if (r9 >= r23.length) goto L11;
        double[] r10 = this.o;
        int r11 = r23[r9];
        r10[r11] = r24[r9];
        this.p[r11] = r25[r9];
        r9 = r9 + 1;
        goto L9
    L11:
        int r12 = 0;
        float r13 = Float.NaN;
        float r14 = 0.0f;
        float r15 = 0.0f;
        float r16 = 0.0f;
        float r17 = 0.0f;
    L12:
        double[] r7 = this.o;
        if (r12 >= r7.length) goto L43;
        double r18 = 0.0d;
        if (Double.isNaN(r7[r12]) == false) goto L20;
        if (r26 != null) goto L18;
    L19:
        float r27 = r3;
    L36:
        r3 = r27;
    L42:
        r12 = r12 + 1;
        goto L12
    L18:
        if (r26[r12] == 0.0d) goto L19;
    L20:
        if (r26 == null) goto L23;
        r18 = r26[r12];
    L23:
        if (Double.isNaN(this.o[r12]) == true) goto L26;
        r18 = this.o[r12] + r18;
    L26:
        r27 = r3;
        float r2 = (float) r18;
        float r8 = (float) this.p[r12];
        if (r12 != 1) goto L29;
        r14 = r8;
        r3 = r2;
        goto L42
    L29:
        if (r12 != 2) goto L31;
        r4 = r2;
        r16 = r8;
        goto L36
    L31:
        if (r12 != 3) goto L33;
        r5 = r2;
        r15 = r8;
        goto L36
    L33:
        if (r12 != 4) goto L35;
        r6 = r2;
        r17 = r8;
        goto L36
    L35:
        if (r12 != 5) goto L36;
        r3 = r27;
        r13 = r2;
        goto L42
    L43:
        float r28 = r3;
        if (Float.isNaN(r13) == false) goto L48;
        float r19 = Float.NaN;
        if (Float.isNaN(Float.NaN) == true) goto L52;
    L47:
        r22.setRotation(r19);
    L52:
        float r20 = r28 + 0.5f;
        int r21 = (int) r20;
        float r29 = r4 + 0.5f;
        int r30 = (int) r29;
        int r31 = (int) (r20 + r5);
        int r32 = (int) (r29 + r6);
        int r33 = r31 - r21;
        int r34 = r32 - r30;
        if (r33 == r22.getMeasuredWidth()) goto L55;
    L58:
        boolean r110 = true;
    L59:
        if (r110 == false) goto L61;
        r22.measure(View.MeasureSpec.makeMeasureSpec(r33, 1073741824), View.MeasureSpec.makeMeasureSpec(r34, 1073741824));
    L61:
        r22.layout(r21, r30, r31, r32);
        return;
    L55:
        if (r34 != r22.getMeasuredHeight()) goto L58;
        r110 = false;
        goto L59
    L48:
        float r35 = Float.NaN;
        if (Float.isNaN(Float.NaN) == false) goto L51;
        r35 = 0.0f;
    L51:
        r19 = (float) (((double) r35) + (((double) r13) + Math.toDegrees(Math.atan2(r16 + (r17 / 2.0f), r14 + (r15 / 2.0f)))));
        goto L47
    L5:
        if (this.o.length > r23[r23.length - 1]) goto L7;
        int r36 = r23[r23.length - 1] + 1;
        this.o = new double[r36];
        this.p = new double[r36];
        goto L7
    }
}
