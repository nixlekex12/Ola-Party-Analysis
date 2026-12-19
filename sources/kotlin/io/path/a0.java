package kotlin.io.path;

import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.attribute.BasicFileAttributes;

/* JADX INFO: loaded from: classes10.dex */
public final /* synthetic */ class a0 {
    public static /* bridge */ /* synthetic */ BasicFileAttributes a(Path r0, Class r1, LinkOption[] r2) {
        return Files.readAttributes(r0, r1, r2);
    }
}
