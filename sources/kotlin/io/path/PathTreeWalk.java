package kotlin.io.path;

import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.util.Iterator;
import kotlin.sequences.Sequence;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@ExperimentalPathApi
public final class PathTreeWalk implements Sequence<Path> {

    @NotNull
    private final Path a;

    @NotNull
    private final PathWalkOption[] b;

    public static final /* synthetic */ boolean b(PathTreeWalk r0) {
        return r0.h();
    }

    public static final /* synthetic */ boolean c(PathTreeWalk r0) {
        return r0.i();
    }

    public static final /* synthetic */ LinkOption[] d(PathTreeWalk r0) {
        return r0.j();
    }

    public static final /* synthetic */ Path e(PathTreeWalk r0) {
        return r0.a;
    }

    private final Iterator<Path> f() {
        return kotlin.sequences.k.a(new PathTreeWalk$bfsIterator$1(this, null));
    }

    private final Iterator<Path> g() {
        return kotlin.sequences.k.a(new PathTreeWalk$dfsIterator$1(this, null));
    }

    private final boolean h() {
        return kotlin.collections.j.B(this.b, PathWalkOption.FOLLOW_LINKS);
    }

    private final boolean i() {
        return kotlin.collections.j.B(this.b, PathWalkOption.INCLUDE_DIRECTORIES);
    }

    private final LinkOption[] j() {
        return n.a.a(h());
    }

    private final boolean k() {
        return kotlin.collections.j.B(this.b, PathWalkOption.BREADTH_FIRST);
    }

    @Override // kotlin.sequences.Sequence
    @NotNull
    public Iterator<Path> iterator() {
        if (k() == false) goto L6;
        return f();
    L6:
        return g();
    }
}
