package kotlin.io.path;

import java.nio.file.CopyOption;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
final class PathsKt__PathRecursiveFunctionsKt$copyToRecursively$2 extends Lambda implements kotlin.jvm.functions.n<a, Path, Path, CopyActionResult> {
    final /* synthetic */ boolean $followLinks;

    PathsKt__PathRecursiveFunctionsKt$copyToRecursively$2(boolean r1) {
        this.$followLinks = r1;
        super(3);
    }

    @Override // kotlin.jvm.functions.n
    public /* bridge */ /* synthetic */ CopyActionResult invoke(a r1, Path r2, Path r3) {
        return invoke2(r1, r2, r3);
    }

    @NotNull
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final CopyActionResult invoke2(@NotNull a r5, @NotNull Path r6, @NotNull Path r7) {
        Intrinsics.checkNotNullParameter(r5, "$this$copyToRecursively");
        Intrinsics.checkNotNullParameter(r6, "src");
        Intrinsics.checkNotNullParameter(r7, "dst");
        LinkOption[] r8 = n.a.a(this.$followLinks);
        boolean r0 = b.a(r7, (LinkOption[]) Arrays.copyOf(new LinkOption[]{LinkOption.NOFOLLOW_LINKS}, 1));
        LinkOption[] r1 = (LinkOption[]) Arrays.copyOf(r8, r8.length);
        if (b.a(r6, (LinkOption[]) Arrays.copyOf(r1, r1.length)) == false) goto L5;
        if (r0 == false) goto L5;
    L9:
        return CopyActionResult.CONTINUE;
    L5:
        if (r0 == false) goto L7;
        o0.f(r7);
    L7:
        kotlin.jvm.internal.c0 r2 = new kotlin.jvm.internal.c0(2);
        r2.b(r8);
        r2.a(StandardCopyOption.REPLACE_EXISTING);
        CopyOption[] r9 = (CopyOption[]) r2.d(new CopyOption[r2.c()]);
        Intrinsics.checkNotNullExpressionValue(c.a(r6, r7, (CopyOption[]) Arrays.copyOf(r9, r9.length)), "copy(this, target, *options)");
        goto L9
    }
}
