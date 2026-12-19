package kotlin.io.path;

import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;

/* JADX INFO: loaded from: classes10.dex */
public final /* synthetic */ class b {
    public static /* bridge */ /* synthetic */ boolean a(Path r0, LinkOption[] r1) {
        return Files.isDirectory(r0, r1);
    }
}
