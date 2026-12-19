package kotlin.collections;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class IndexedValue<T> {
    private final int a;
    private final T b;

    public IndexedValue(int r1, T r2) {
        this.a = r1;
        this.b = r2;
    }

    public final int a() {
        return this.a;
    }

    public final T b() {
        return this.b;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof IndexedValue) == true) goto L8;
        return false;
    L8:
        IndexedValue r6 = (IndexedValue) r5;
        if (this.a == r6.a) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.b, r6.b) == true) goto L14;
        return false;
    L14:
        return true;
    }

    public int hashCode() {
        int r0 = this.a * 31;
        T r1 = this.b;
        if (r1 != null) goto L5;
        int r2 = 0;
    L7:
        return r0 + r2;
    L5:
        r2 = r1.hashCode();
        goto L7
    }

    @NotNull
    public String toString() {
        return "IndexedValue(index=" + this.a + ", value=" + this.b + ')';
    }
}
