package androidx.core.view;

import android.view.View;
import android.view.ViewParent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public class p0 {
    private ViewParent a;
    private ViewParent b;
    private final View c;
    private boolean d;
    private int[] e;

    public p0(@NonNull View r1) {
        this.c = r1;
    }

    private boolean h(int r16, int r17, int r18, int r19, @Nullable int[] r20, int r21, @Nullable int[] r22) {
        if (m() == false) goto L25;
        ViewParent r4 = i(r21);
        if (r4 != null) goto L8;
        return false;
    L8:
        if (r16 != 0) goto L15;
        if (r17 != 0) goto L15;
        if (r18 != 0) goto L15;
        if (r19 != 0) goto L15;
        if (r20 == null) goto L25;
        r20[0] = 0;
        r20[1] = 0;
    L15:
        if (r20 == null) goto L17;
        this.c.getLocationInWindow(r20);
        int r5 = r20[0];
        int r13 = r5;
        int r14 = r20[1];
    L18:
        if (r22 != null) goto L20;
        int[] r6 = j();
        r6[0] = 0;
        r6[1] = 0;
        int[] r11 = r6;
    L21:
        c3.d(r4, this.c, r16, r17, r18, r19, r21, r11);
        if (r20 == null) goto L24;
        this.c.getLocationInWindow(r20);
        r20[0] = r20[0] - r13;
        r20[1] = r20[1] - r14;
    L24:
        return true;
    L20:
        r11 = r22;
        goto L21
    L17:
        r13 = 0;
        r14 = 0;
    L25:
        return false;
    }

    private ViewParent i(int r2) {
        if (r2 == 0) goto L10;
        if (r2 == 1) goto L8;
        return null;
    L8:
        return this.b;
    L10:
        return this.a;
    }

    private int[] j() {
        if (this.e != null) goto L6;
        this.e = new int[2];
    L6:
        return this.e;
    }

    private void o(int r2, ViewParent r3) {
        if (r2 != 0) goto L4;
        this.a = r3;
        return;
    L4:
        if (r2 != 1) goto L10;
        this.b = r3;
        return;
    }

    public boolean a(float r3, float r4, boolean r5) {
        if (m() == false) goto L8;
        ViewParent r0 = i(0);
        if (r0 == null) goto L8;
        return c3.a(r0, this.c, r3, r4, r5);
    L8:
        return false;
    }

    public boolean b(float r3, float r4) {
        if (m() == false) goto L8;
        ViewParent r0 = i(0);
        if (r0 == null) goto L8;
        return c3.b(r0, this.c, r3, r4);
    L8:
        return false;
    }

    public boolean c(int r7, int r8, @Nullable int[] r9, @Nullable int[] r10) {
        return d(r7, r8, r9, r10, 0);
    }

    public boolean d(int r11, int r12, @Nullable int[] r13, @Nullable int[] r14, int r15) {
        if (m() == false) goto L27;
        ViewParent r2 = i(r15);
        if (r2 != null) goto L8;
        return false;
    L8:
        if (r11 != 0) goto L13;
        if (r12 != 0) goto L13;
        if (r14 == null) goto L28;
        r14[0] = 0;
        r14[1] = 0;
        return false;
    L28:
        return false;
    L13:
        if (r14 == null) goto L15;
        this.c.getLocationInWindow(r14);
        int r3 = r14[0];
        int r8 = r3;
        int r9 = r14[1];
    L16:
        if (r13 != null) goto L18;
        r13 = j();
    L18:
        r13[0] = 0;
        r13[1] = 0;
        c3.c(r2, this.c, r11, r12, r13, r15);
        if (r14 == null) goto L22;
        this.c.getLocationInWindow(r14);
        r14[0] = r14[0] - r8;
        r14[1] = r14[1] - r9;
    L22:
        if (r13[0] == 0) goto L24;
    L25:
        return true;
    L24:
        if (r13[1] != 0) goto L25;
        return false;
    L15:
        r8 = 0;
        r9 = 0;
        goto L16
    L27:
        return false;
    }

    public void e(int r1, int r2, int r3, int r4, @Nullable int[] r5, int r6, @Nullable int[] r7) {
        h(r1, r2, r3, r4, r5, r6, r7);
    }

    public boolean f(int r9, int r10, int r11, int r12, @Nullable int[] r13) {
        return h(r9, r10, r11, r12, r13, 0, null);
    }

    public boolean g(int r9, int r10, int r11, int r12, @Nullable int[] r13, int r14) {
        return h(r9, r10, r11, r12, r13, r14, null);
    }

    public boolean k() {
        return l(0);
    }

    public boolean l(int r1) {
        if (i(r1) == null) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean m() {
        return this.d;
    }

    public void n(boolean r2) {
        if (this.d == false) goto L5;
        ViewCompat.g1(this.c);
    L5:
        this.d = r2;
    }

    public boolean p(int r2) {
        return q(r2, 0);
    }

    public boolean q(int r5, int r6) {
        if (l(r6) == false) goto L6;
        return true;
    L6:
        if (m() == false) goto L17;
        ViewParent r0 = this.c.getParent();
        View r2 = this.c;
    L8:
        if (r0 == null) goto L23;
        if (c3.f(r0, r2, this.c, r5, r6) == true) goto L11;
        if ((r0 instanceof View) == false) goto L16;
        r2 = (View) r0;
    L16:
        r0 = r0.getParent();
        goto L8
    L11:
        o(r6, r0);
        c3.e(r0, r2, this.c, r5, r6);
        return true;
    L23:
        return false;
    L17:
        return false;
    }

    public void r() {
        s(0);
    }

    public void s(int r3) {
        ViewParent r0 = i(r3);
        if (r0 == null) goto L6;
        c3.g(r0, this.c, r3);
        o(r3, null);
        return;
    }
}
