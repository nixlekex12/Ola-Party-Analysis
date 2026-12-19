package kotlin.io.path;

import java.nio.file.Path;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
final class PathsKt__PathRecursiveFunctionsKt$copyToRecursively$1 extends Lambda implements kotlin.jvm.functions.n {
    public static final PathsKt__PathRecursiveFunctionsKt$copyToRecursively$1 INSTANCE = null;

    static {
        INSTANCE = new PathsKt__PathRecursiveFunctionsKt$copyToRecursively$1();
    }

    PathsKt__PathRecursiveFunctionsKt$copyToRecursively$1() {
        super(3);
    }

    @Override // kotlin.jvm.functions.n
    public /* bridge */ /* synthetic */ Object invoke(Object r1, Object r2, Object r3) {
        return invoke((Path) r1, (Path) r2, (Exception) r3);
    }

    @NotNull
    public final Void invoke(@NotNull Path r2, @NotNull Path r3, @NotNull Exception r4) {
        Intrinsics.checkNotNullParameter(r2, "<anonymous parameter 0>");
        Intrinsics.checkNotNullParameter(r3, "<anonymous parameter 1>");
        Intrinsics.checkNotNullParameter(r4, "exception");
        throw r4;
    }
}
