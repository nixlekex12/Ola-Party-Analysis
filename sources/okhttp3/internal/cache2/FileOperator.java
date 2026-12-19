package okhttp3.internal.cache2;

import java.io.IOException;
import java.nio.channels.FileChannel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okio.Buffer;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class FileOperator {

    @NotNull
    private final FileChannel fileChannel;

    public FileOperator(@NotNull FileChannel r2) {
        Intrinsics.checkNotNullParameter(r2, "fileChannel");
        this.fileChannel = r2;
    }

    public final void read(long r10, @NotNull Buffer r12, long r13) {
        Intrinsics.checkNotNullParameter(r12, "sink");
        if (r13 < 0) goto L9;
    L5:
        if (r13 <= 0) goto L7;
        long r2 = this.fileChannel.transferTo(r10, r13, r12);
        r10 = r10 + r2;
        r13 = r13 - r2;
        goto L5
    L7:
        return;
    L9:
        throw new IndexOutOfBoundsException();
    }

    public final void write(long r15, @NotNull Buffer r17, long r18) throws IOException {
        Intrinsics.checkNotNullParameter(r17, "source");
        if (r18 < 0) goto L13;
        if (r18 > r17.size()) goto L13;
        long r10 = r15;
        long r12 = r18;
    L8:
        if (r12 <= 0) goto L11;
        long r1 = this.fileChannel.transferFrom(r17, r10, r12);
        r10 = r10 + r1;
        r12 = r12 - r1;
        goto L8
    L11:
        return;
    L13:
        throw new IndexOutOfBoundsException();
    }
}
