package kotlin.io.path;

import java.nio.file.FileVisitResult;
import java.nio.file.Path;
import java.nio.file.SimpleFileVisitor;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
final class g extends SimpleFileVisitor<Path> {
    private final boolean a;

    @Nullable
    private o b;

    @NotNull
    private kotlin.collections.i<o> c;

    public g(boolean r1) {
        this.a = r1;
        this.c = new kotlin.collections.i();
    }

    @NotNull
    public FileVisitResult a(@NotNull Path r4, @NotNull BasicFileAttributes r5) {
        Intrinsics.checkNotNullParameter(r4, "dir");
        Intrinsics.checkNotNullParameter(r5, "attrs");
        o r0 = new o(r4, e.a(r5), this.b);
        this.c.add(r0);
        FileVisitResult r6 = super.preVisitDirectory(r4, r5);
        Intrinsics.checkNotNullExpressionValue(r6, "super.preVisitDirectory(dir, attrs)");
        return r6;
    }

    @NotNull
    public final List<o> b(@NotNull o r3) {
        Intrinsics.checkNotNullParameter(r3, "directoryNode");
        this.b = r3;
        f.a(r3.d(), n.a.b(this.a), 1, this);
        this.c.removeFirst();
        kotlin.collections.i<o> r4 = this.c;
        this.c = new kotlin.collections.i();
        return r4;
    }

    @NotNull
    public FileVisitResult c(@NotNull Path r4, @NotNull BasicFileAttributes r5) {
        Intrinsics.checkNotNullParameter(r4, "file");
        Intrinsics.checkNotNullParameter(r5, "attrs");
        o r0 = new o(r4, null, this.b);
        this.c.add(r0);
        FileVisitResult r6 = super.visitFile(r4, r5);
        Intrinsics.checkNotNullExpressionValue(r6, "super.visitFile(file, attrs)");
        return r6;
    }

    @Override // java.nio.file.SimpleFileVisitor, java.nio.file.FileVisitor
    public /* bridge */ /* synthetic */ FileVisitResult preVisitDirectory(Object r1, BasicFileAttributes r2) {
        return a((Path) r1, r2);
    }

    @Override // java.nio.file.SimpleFileVisitor, java.nio.file.FileVisitor
    public /* bridge */ /* synthetic */ FileVisitResult visitFile(Object r1, BasicFileAttributes r2) {
        return c((Path) r1, r2);
    }
}
