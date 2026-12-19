package kotlin.io.path;

import java.nio.file.Files;
import java.nio.file.Path;

/* JADX INFO: loaded from: classes10.dex */
public final /* synthetic */ class z {
    public static /* bridge */ /* synthetic */ boolean a(Path r0, Path r1) {
        return Files.isSameFile(r0, r1);
    }
}
