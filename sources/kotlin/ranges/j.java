package kotlin.ranges;

import java.util.NoSuchElementException;
import kotlin.collections.h0;

/* JADX INFO: loaded from: classes10.dex */
public final class j extends h0 {
    private final long a;
    private final long b;
    private boolean c;
    private long d;

    public j(long r6, long r8, long r10) {
        this.a = r10;
        this.b = r8;
        boolean r0 = true;
        if (r10 <= 0) goto L6;
        if (r6 <= r8) goto L9;
    L8:
        r0 = false;
    L9:
        this.c = r0;
        if (r0 == true) goto L13;
        r6 = r8;
    L13:
        this.d = r6;
        return;
    L6:
        if (r6 < r8) goto L8;
        goto L8
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.c;
    }

    @Override // kotlin.collections.h0
    public long nextLong() {
        long r0 = this.d;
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
