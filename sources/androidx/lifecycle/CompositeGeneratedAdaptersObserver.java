package androidx.lifecycle;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes.dex */
class CompositeGeneratedAdaptersObserver implements l {
    private final h[] a;

    CompositeGeneratedAdaptersObserver(h[] r1) {
        this.a = r1;
    }

    @Override // androidx.lifecycle.l
    public void onStateChanged(@NonNull n r7, @NonNull Lifecycle.Event r8) {
        s r0 = new s();
        h[] r1 = this.a;
        int r2 = r1.length;
        int r3 = 0;
        int r4 = 0;
    L3:
        if (r4 >= r2) goto L5;
        r1[r4].a(r7, r8, false, r0);
        r4 = r4 + 1;
        goto L3
    L5:
        h[] r5 = this.a;
        int r6 = r5.length;
    L6:
        if (r3 >= r6) goto L8;
        r5[r3].a(r7, r8, true, r0);
        r3 = r3 + 1;
        goto L6
    }
}
