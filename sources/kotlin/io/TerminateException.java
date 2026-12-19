package kotlin.io;

import java.io.File;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
final class TerminateException extends FileSystemException {
    public TerminateException(@NotNull File r8) {
        Intrinsics.checkNotNullParameter(r8, "file");
        super(r8, null, null, 6, null);
    }
}
