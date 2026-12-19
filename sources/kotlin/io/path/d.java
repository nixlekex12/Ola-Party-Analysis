package kotlin.io.path;

import java.nio.file.CopyOption;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@ExperimentalPathApi
final class d implements a {

    @NotNull
    public static final d a = null;

    static {
        a = new d();
    }

    private d() {
    }

    @Override // kotlin.io.path.a
    @NotNull
    public CopyActionResult a(@NotNull Path r5, @NotNull Path r6, boolean r7) {
        Intrinsics.checkNotNullParameter(r5, "<this>");
        Intrinsics.checkNotNullParameter(r6, "target");
        LinkOption[] r8 = n.a.a(r7);
        LinkOption[] r0 = (LinkOption[]) Arrays.copyOf(r8, r8.length);
        if (b.a(r5, (LinkOption[]) Arrays.copyOf(r0, r0.length)) == true) goto L5;
    L6:
        CopyOption[] r9 = (CopyOption[]) Arrays.copyOf(r8, r8.length);
        Intrinsics.checkNotNullExpressionValue(c.a(r5, r6, (CopyOption[]) Arrays.copyOf(r9, r9.length)), "copy(this, target, *options)");
    L8:
        return CopyActionResult.CONTINUE;
    L5:
        if (b.a(r6, (LinkOption[]) Arrays.copyOf(new LinkOption[]{LinkOption.NOFOLLOW_LINKS}, 1)) == true) goto L8;
        goto L6
    }
}
