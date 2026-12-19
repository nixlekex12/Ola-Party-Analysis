package co.touchlab.stately.isolate;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@Metadata
public final class c<T> extends d {
    private final T a;

    public c(T r2) {
        super(null);
        this.a = r2;
    }

    public final T a() {
        return this.a;
    }

    public boolean equals(@Nullable Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof c) == true) goto L9;
        return false;
    L9:
        if (Intrinsics.c(this.a, ((c) r4).a) == true) goto L11;
        return false;
    L11:
        return true;
    }

    public int hashCode() {
        T r0 = this.a;
        if (r0 != null) goto L6;
        return 0;
    L6:
        return r0.hashCode();
    }

    @NotNull
    public String toString() {
        return "Ok(result=" + this.a + ')';
    }
}
