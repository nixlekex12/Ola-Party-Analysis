package androidx.recyclerview.widget;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
class x {
    static int a(RecyclerView.x r1, u r2, View r3, View r4, RecyclerView.m r5, boolean r6) {
        if (r5.getChildCount() != 0) goto L5;
        return 0;
    L5:
        if (r1.c() == 0) goto L16;
        if (r3 == null) goto L17;
        if (r4 == null) goto L18;
        if (r6 == false) goto L11;
        int r7 = r2.d(r4) - r2.g(r3);
        return Math.min(r2.o(), r7);
    L11:
        return Math.abs(r5.getPosition(r3) - r5.getPosition(r4)) + 1;
    L18:
        return 0;
    L17:
        return 0;
    L16:
        return 0;
    }

    static int b(RecyclerView.x r4, u r5, View r6, View r7, RecyclerView.m r8, boolean r9, boolean r10) {
        if (r8.getChildCount() != 0) goto L5;
    L17:
        return 0;
    L5:
        if (r4.c() == 0) goto L17;
        if (r6 == null) goto L17;
        if (r7 == null) goto L17;
        int r0 = Math.min(r8.getPosition(r6), r8.getPosition(r7));
        int r2 = Math.max(r8.getPosition(r6), r8.getPosition(r7));
        if (r10 == false) goto L12;
        int r11 = Math.max(0, (r4.c() - r2) - 1);
    L13:
        if (r9 == true) goto L16;
        return r11;
    L16:
        return Math.round((r11 * (Math.abs(r5.d(r7) - r5.g(r6)) / (Math.abs(r8.getPosition(r6) - r8.getPosition(r7)) + 1))) + (r5.n() - r5.g(r6)));
    L12:
        r11 = Math.max(0, r0);
        goto L13
    }

    static int c(RecyclerView.x r1, u r2, View r3, View r4, RecyclerView.m r5, boolean r6) {
        if (r5.getChildCount() != 0) goto L5;
        return 0;
    L5:
        if (r1.c() == 0) goto L16;
        if (r3 == null) goto L17;
        if (r4 == null) goto L18;
        if (r6 == true) goto L13;
        return r1.c();
    L13:
        return (int) (((r2.d(r4) - r2.g(r3)) / (Math.abs(r5.getPosition(r3) - r5.getPosition(r4)) + 1)) * r1.c());
    L18:
        return 0;
    L17:
        return 0;
    L16:
        return 0;
    }
}
