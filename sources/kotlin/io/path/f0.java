package kotlin.io.path;

import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;

/* JADX INFO: loaded from: classes10.dex */
public final /* synthetic */ class f0 {
    public static /* bridge */ /* synthetic */ DirectoryStream a(Path r0) {
        return Files.newDirectoryStream(r0);
    }
}
