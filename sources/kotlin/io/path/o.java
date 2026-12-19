package kotlin.io.path;

import java.nio.file.Path;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
final class o {

    @NotNull
    private final Path a;

    @Nullable
    private final Object b;

    @Nullable
    private final o c;

    @Nullable
    private Iterator<o> d;

    public o(@NotNull Path r2, @Nullable Object r3, @Nullable o r4) {
        Intrinsics.checkNotNullParameter(r2, "path");
        this.a = r2;
        this.b = r3;
        this.c = r4;
    }

    @Nullable
    public final Iterator<o> a() {
        return this.d;
    }

    @Nullable
    public final Object b() {
        return this.b;
    }

    @Nullable
    public final o c() {
        return this.c;
    }

    @NotNull
    public final Path d() {
        return this.a;
    }

    public final void e(@Nullable Iterator<o> r1) {
        this.d = r1;
    }
}
