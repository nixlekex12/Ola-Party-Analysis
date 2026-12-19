package androidx.recyclerview.widget;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes.dex */
public class e implements s {
    final s a;
    int b;
    int c;
    int d;
    Object e;

    public e(@NonNull s r2) {
        this.c = -1;
        this.d = -1;
        this.a = r2;
    }

    public void a() {
        int r0 = this.b;
        if (r0 != 0) goto L6;
        return;
    L6:
        if (r0 != 1) goto L8;
        this.a.onInserted(this.c, this.d);
    L15:
        this.e = null;
        this.b = 0;
        return;
    L8:
        if (r0 != 2) goto L10;
        this.a.onRemoved(this.c, this.d);
        goto L15
    L10:
        if (r0 != 3) goto L15;
        this.a.onChanged(this.c, this.d, this.e);
        goto L15
    }

    @Override // androidx.recyclerview.widget.s
    public void onChanged(int r6, int r7, Object r8) {
        if (this.b != 3) goto L12;
        int r0 = this.c;
        int r2 = this.d;
        if (r6 > (r0 + r2)) goto L12;
        int r3 = r6 + r7;
        if (r3 < r0) goto L12;
        if (this.e != r8) goto L12;
        this.c = Math.min(r6, r0);
        this.d = Math.max(r2 + r0, r3) - this.c;
        return;
    L12:
        a();
        this.c = r6;
        this.d = r7;
        this.e = r8;
        this.b = 3;
    }

    @Override // androidx.recyclerview.widget.s
    public void onInserted(int r5, int r6) {
        if (this.b != 1) goto L10;
        int r0 = this.c;
        if (r5 < r0) goto L10;
        int r2 = this.d;
        if (r5 > (r0 + r2)) goto L10;
        this.d = r2 + r6;
        this.c = Math.min(r5, r0);
        return;
    L10:
        a();
        this.c = r5;
        this.d = r6;
        this.b = 1;
    }

    @Override // androidx.recyclerview.widget.s
    public void onMoved(int r2, int r3) {
        a();
        this.a.onMoved(r2, r3);
    }

    @Override // androidx.recyclerview.widget.s
    public void onRemoved(int r4, int r5) {
        if (this.b != 2) goto L10;
        int r0 = this.c;
        if (r0 < r4) goto L10;
        if (r0 > (r4 + r5)) goto L10;
        this.d += r5;
        this.c = r4;
        return;
    L10:
        a();
        this.c = r4;
        this.d = r5;
        this.b = 2;
    }
}
