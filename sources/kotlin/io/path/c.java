package kotlin.io.path;

import java.nio.file.CopyOption;
import java.nio.file.Files;
import java.nio.file.Path;

/* JADX INFO: loaded from: classes10.dex */
public final /* synthetic */ class c {
    public static /* bridge */ /* synthetic */ Path a(Path r0, Path r1, CopyOption[] r2) {
        return Files.copy(r0, r1, r2);
    }
}
