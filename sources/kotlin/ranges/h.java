package kotlin.ranges;

import java.util.NoSuchElementException;
import kotlin.collections.g0;

/* JADX INFO: loaded from: classes10.dex */
public final class h extends g0 {
    private final int a;
    private final int b;
    private boolean c;
    private int d;

    public h(int r3, int r4, int r5) {
        this.a = r5;
        this.b = r4;
        boolean r0 = true;
        if (r5 <= 0) goto L6;
        if (r3 <= r4) goto L9;
    L8:
        r0 = false;
    L9:
        this.c = r0;
        if (r0 == true) goto L13;
        r3 = r4;
    L13:
        this.d = r3;
        return;
    L6:
        if (r3 < r4) goto L8;
        goto L8
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.c;
    }

    @Override // kotlin.collections.g0
    public int nextInt() {
        int r0 = this.d;
        if (r0 == this.b) goto L5;
        this.d = this.a + r0;
    L10:
        return r0;
    L5:
        if (this.c == false) goto L8;
        this.c = false;
        goto L10
    L8:
        throw new NoSuchElementException();
    }
}
