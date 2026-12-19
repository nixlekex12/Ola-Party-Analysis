package kotlin.io.path;

import java.nio.file.Path;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
final class PathsKt__PathRecursiveFunctionsKt$copyToRecursively$4 extends Lambda implements kotlin.jvm.functions.n<a, Path, Path, CopyActionResult> {
    final /* synthetic */ boolean $followLinks;

    PathsKt__PathRecursiveFunctionsKt$copyToRecursively$4(boolean r1) {
        this.$followLinks = r1;
        super(3);
    }

    @Override // kotlin.jvm.functions.n
    public /* bridge */ /* synthetic */ CopyActionResult invoke(a r1, Path r2, Path r3) {
        return invoke2(r1, r2, r3);
    }

    @NotNull
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final CopyActionResult invoke2(@NotNull a r2, @NotNull Path r3, @NotNull Path r4) {
        Intrinsics.checkNotNullParameter(r2, "$this$null");
        Intrinsics.checkNotNullParameter(r3, "src");
        Intrinsics.checkNotNullParameter(r4, "dst");
        return r2.a(r3, r4, this.$followLinks);
    }
}
