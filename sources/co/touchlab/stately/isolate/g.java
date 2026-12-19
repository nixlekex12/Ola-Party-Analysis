package co.touchlab.stately.isolate;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@Metadata
public final class g extends d {

    @NotNull
    private final Throwable a;

    public g(@NotNull Throwable r2) {
        Intrinsics.checkNotNullParameter(r2, "throwable");
        super(null);
        this.a = r2;
    }

    @NotNull
    public final Throwable a() {
        return this.a;
    }

    public boolean equals(@Nullable Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof g) == true) goto L9;
        return false;
    L9:
        if (Intrinsics.c(this.a, ((g) r4).a) == true) goto L11;
        return false;
    L11:
        return true;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    @NotNull
    public String toString() {
        return "Thrown(throwable=" + this.a + ')';
    }
}
