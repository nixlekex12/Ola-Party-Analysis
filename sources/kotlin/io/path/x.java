package kotlin.io.path;

import java.nio.file.Path;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
final class x {

    @NotNull
    public static final x a = null;
    private static final Path b = null;
    private static final Path c = null;

    static {
        a = new x();
        b = p.a("", new String[0]);
        c = p.a("..", new String[0]);
    }

    private x() {
    }

    @NotNull
    public final Path a(@NotNull Path r7, @NotNull Path r8) {
        Intrinsics.checkNotNullParameter(r7, "path");
        Intrinsics.checkNotNullParameter(r8, "base");
        Path r9 = q.a(r8);
        Path r10 = q.a(r7);
        Path r0 = u.a(r9, r10);
        int r1 = Math.min(v.a(r9), v.a(r10));
        int r3 = 0;
    L3:
        if (r3 >= r1) goto L12;
        Path r4 = w.a(r9, r3);
        Path r5 = c;
        if (Intrinsics.c(r4, r5) == false) goto L12;
        if (Intrinsics.c(w.a(r10, r3), r5) == false) goto L10;
        r3 = r3 + 1;
        goto L3
    L10:
        throw new IllegalArgumentException("Unable to compute relative path");
    L12:
        if (Intrinsics.c(r10, r9) == false) goto L14;
    L16:
        String r11 = r0.toString();
        String r12 = s.a(r.a(r0));
        Intrinsics.checkNotNullExpressionValue(r12, "rn.fileSystem.separator");
        if (kotlin.text.h.y(r11, r12, false, 2, null) == false) goto L19;
        r10 = t.a(r.a(r0), kotlin.text.h.m1(r11, s.a(r.a(r0)).length()), new String[0]);
    L20:
        Intrinsics.checkNotNullExpressionValue(r10, "r");
        return r10;
    L19:
        r10 = r0;
        goto L20
    L14:
        if (Intrinsics.c(r9, b) == false) goto L16;
        goto L16
    }
}
