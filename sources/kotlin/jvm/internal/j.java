package kotlin.jvm.internal;

import java.util.NoSuchElementException;
import kotlin.collections.h0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
final class j extends h0 {

    @NotNull
    private final long[] a;
    private int b;

    public j(@NotNull long[] r2) {
        Intrinsics.checkNotNullParameter(r2, "array");
        this.a = r2;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        if (this.b >= this.a.length) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // kotlin.collections.h0
    public long nextLong() {
        long[] r0 = this.a;     // Catch: ArrayIndexOutOfBoundsException -> L4
        int r1 = this.b;     // Catch: ArrayIndexOutOfBoundsException -> L4
        this.b = r1 + 1;     // Catch: ArrayIndexOutOfBoundsException -> L4
        return r0[r1];
    L4:
        e = move-exception;
        this.b--;
        throw new NoSuchElementException(e.getMessage());
    }
}
