package kotlin.jvm.internal;

import kotlin.SinceKotlin;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@SinceKotlin
public final class y implements o {

    @NotNull
    private final Class<?> a;

    @NotNull
    private final String b;

    public y(@NotNull Class<?> r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, "jClass");
        Intrinsics.checkNotNullParameter(r3, "moduleName");
        this.a = r2;
        this.b = r3;
    }

    @Override // kotlin.jvm.internal.o
    @NotNull
    public Class<?> e() {
        return this.a;
    }

    public boolean equals(@Nullable Object r2) {
        if ((r2 instanceof y) == true) goto L5;
    L7:
        return false;
    L5:
        if (Intrinsics.c(e(), ((y) r2).e()) == false) goto L7;
        return true;
    }

    public int hashCode() {
        return e().hashCode();
    }

    @NotNull
    public String toString() {
        return e().toString() + " (Kotlin reflection is not available)";
    }
}
