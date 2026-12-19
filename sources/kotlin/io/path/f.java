package kotlin.io.path;

import java.nio.file.FileVisitor;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Set;

/* JADX INFO: loaded from: classes10.dex */
public final /* synthetic */ class f {
    public static /* bridge */ /* synthetic */ Path a(Path r0, Set r1, int r2, FileVisitor r3) {
        return Files.walkFileTree(r0, r1, r2, r3);
    }
}
