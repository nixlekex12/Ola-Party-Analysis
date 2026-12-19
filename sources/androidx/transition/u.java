package androidx.transition;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewCompat;

/* JADX INFO: loaded from: classes.dex */
public class u extends z0 {
    private float b;
    private int c;

    public u() {
        this.b = 3.0f;
        this.c = 80;
    }

    private int h(View r7, int r8, int r9, int r10, int r11, int r12, int r13, int r14, int r15) {
        int r0 = this.c;
        boolean r4 = true;
        if (r0 != 8388611) goto L12;
        if (ViewCompat.G(r7) == 1) goto L8;
        r4 = false;
    L8:
        if (r4 == false) goto L10;
    L9:
        r0 = 5;
    L19:
        if (r0 == 3) goto L30;
        if (r0 == 5) goto L33;
        if (r0 == 48) goto L32;
        if (r0 == 80) goto L31;
        return 0;
    L31:
        return (r9 - r13) + Math.abs(r10 - r8);
    L32:
        return (r15 - r9) + Math.abs(r10 - r8);
    L33:
        return (r8 - r12) + Math.abs(r11 - r9);
    L30:
        return (r14 - r8) + Math.abs(r11 - r9);
    L10:
        r0 = 3;
        goto L19
    L12:
        if (r0 != 8388613) goto L19;
        if (ViewCompat.G(r7) == 1) goto L17;
        r4 = false;
    L17:
        if (r4 == false) goto L9;
        goto L9
    }

    private int i(ViewGroup r3) {
        int r0 = this.c;
        if (r0 == 3) goto L13;
        if (r0 == 5) goto L13;
        if (r0 == 8388611) goto L13;
        if (r0 == 8388613) goto L13;
        return r3.getHeight();
    L13:
        return r3.getWidth();
    }

    @Override // androidx.transition.y
    public long c(ViewGroup r17, Transition r18, b0 r19, b0 r20) {
        b0 r0 = r19;
        if (r0 != null) goto L6;
        if (r20 != null) goto L6;
        return 0;
    L6:
        Rect r1 = r18.getEpicenter();
        if (r20 != null) goto L9;
    L12:
        int r13 = -1;
    L13:
        int r3 = f(r0);
        int r4 = g(r0);
        int[] r5 = new int[2];
        r17.getLocationOnScreen(r5);
        int r6 = r5[0] + Math.round(r17.getTranslationX());
        int r7 = r5[1] + Math.round(r17.getTranslationY());
        int r8 = r6 + r17.getWidth();
        int r9 = r7 + r17.getHeight();
        if (r1 == null) goto L16;
        int r10 = r1.centerX();
        int r15 = r1.centerY();
    L17:
        float r2 = h(r17, r3, r4, r10, r15, r6, r7, r8, r9) / i(r17);
        long r11 = r18.getDuration();
        if (r11 >= 0) goto L21;
        r11 = 300;
    L21:
        return Math.round(((r11 * ((long) r13)) / this.b) * r2);
    L16:
        r10 = (r6 + r8) / 2;
        r15 = (r7 + r9) / 2;
        goto L17
    L9:
        if (e(r0) == 0) goto L12;
        r0 = r20;
        r13 = 1;
        goto L13
    }

    public void j(int r1) {
        this.c = r1;
    }
}
