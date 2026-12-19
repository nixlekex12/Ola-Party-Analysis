package kotlin.io;

import java.io.File;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class FileAlreadyExistsException extends FileSystemException {
    public FileAlreadyExistsException(@NotNull File r2, @Nullable File r3, @Nullable String r4) {
        Intrinsics.checkNotNullParameter(r2, "file");
        super(r2, r3, r4);
    }

    public /* synthetic */ FileAlreadyExistsException(File r2, File r3, String r4, int r5, DefaultConstructorMarker r6) {
        if ((r5 & 2) == 0) goto L6;
        r3 = null;
    L6:
        if ((r5 & 4) == 0) goto L8;
        r4 = null;
    L8:
        this(r2, r3, r4);
    }
}
