package kotlin.ranges;

import java.util.NoSuchElementException;
import kotlin.collections.q;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
public final class b extends q {
    private final int a;
    private final int b;
    private boolean c;
    private int d;

    public b(char r3, char r4, int r5) {
        this.a = r5;
        this.b = r4;
        boolean r0 = true;
        if (r5 <= 0) goto L8;
        if (Intrinsics.h(r3, r4) <= 0) goto L11;
    L10:
        r0 = false;
    L11:
        this.c = r0;
        if (r0 == true) goto L15;
        r3 = r4;
    L15:
        this.d = r3;
        return;
    L8:
        if (Intrinsics.h(r3, r4) < 0) goto L10;
        goto L10
    }

    @Override // kotlin.collections.q
    public char a() {
        int r0 = this.d;
        if (r0 == this.b) goto L5;
        this.d = this.a + r0;
    L11:
        return (char) r0;
    L5:
        if (this.c == false) goto L8;
        this.c = false;
        goto L11
    L8:
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.c;
    }
}
