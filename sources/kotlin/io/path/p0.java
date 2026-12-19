package kotlin.io.path;

import java.nio.file.Path;
import kotlin.SinceKotlin;
import kotlin.WasExperimental;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
class p0 extends o0 {
    public p0() {
    }

    @SinceKotlin
    @WasExperimental
    @NotNull
    public static final Path o(@NotNull Path r4, @NotNull Path r5) {
        Intrinsics.checkNotNullParameter(r4, "<this>");
        Intrinsics.checkNotNullParameter(r5, "base");
        return x.a.a(r4, r5);
    L5:
        e = move-exception;
        throw new IllegalArgumentException(e.getMessage() + "\nthis path: " + r4 + "\nbase path: " + r5, e);
    }
}
