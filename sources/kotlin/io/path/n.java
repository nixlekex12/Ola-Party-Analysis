package kotlin.io.path;

import java.nio.file.FileVisitOption;
import java.nio.file.LinkOption;
import java.util.Set;
import kotlin.collections.s0;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class n {

    @NotNull
    public static final n a = null;

    @NotNull
    private static final LinkOption[] b = null;

    @NotNull
    private static final LinkOption[] c = null;

    @NotNull
    private static final Set<FileVisitOption> d = null;

    @NotNull
    private static final Set<FileVisitOption> e = null;

    static {
        a = new n();
        b = new LinkOption[]{LinkOption.NOFOLLOW_LINKS};
        c = new LinkOption[0];
        d = s0.d();
        e = s0.c(FileVisitOption.FOLLOW_LINKS);
    }

    private n() {
    }

    @NotNull
    public final LinkOption[] a(boolean r1) {
        if (r1 == false) goto L5;
        return c;
    L5:
        return b;
    }

    @NotNull
    public final Set<FileVisitOption> b(boolean r1) {
        if (r1 == false) goto L5;
        return e;
    L5:
        return d;
    }
}
