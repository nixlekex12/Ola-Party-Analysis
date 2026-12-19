package kotlin.jvm.internal;

import java.util.NoSuchElementException;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
final class a extends kotlin.collections.o {

    @NotNull
    private final boolean[] a;
    private int b;

    public a(@NotNull boolean[] r2) {
        Intrinsics.checkNotNullParameter(r2, "array");
        this.a = r2;
    }

    @Override // kotlin.collections.o
    public boolean a() {
        boolean[] r0 = this.a;     // Catch: ArrayIndexOutOfBoundsException -> L4
        int r1 = this.b;     // Catch: ArrayIndexOutOfBoundsException -> L4
        this.b = r1 + 1;     // Catch: ArrayIndexOutOfBoundsException -> L4
        return r0[r1];
    L4:
        e = move-exception;
        this.b--;
        throw new NoSuchElementException(e.getMessage());
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        if (this.b >= this.a.length) goto L5;
        return true;
    L5:
        return false;
    }
}
