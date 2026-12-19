package okio.internal;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.Path;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class ZipEntry {

    @NotNull
    private final Path canonicalPath;

    @NotNull
    private final List<Path> children;

    @NotNull
    private final String comment;
    private final long compressedSize;
    private final int compressionMethod;
    private final long crc;
    private final boolean isDirectory;

    @Nullable
    private final Long lastModifiedAtMillis;
    private final long offset;
    private final long size;

    public ZipEntry(@NotNull Path r2, boolean r3, @NotNull String r4, long r5, long r7, long r9, int r11, @Nullable Long r12, long r13) {
        Intrinsics.checkNotNullParameter(r2, "canonicalPath");
        Intrinsics.checkNotNullParameter(r4, "comment");
        this.canonicalPath = r2;
        this.isDirectory = r3;
        this.comment = r4;
        this.crc = r5;
        this.compressedSize = r7;
        this.size = r9;
        this.compressionMethod = r11;
        this.lastModifiedAtMillis = r12;
        this.offset = r13;
        this.children = new ArrayList();
    }

    public /* synthetic */ ZipEntry(Path r14, boolean r15, String r16, long r17, long r19, long r21, int r23, Long r24, long r25, int r27, DefaultConstructorMarker r28) {
        if ((r27 & 2) == 0) goto L5;
        boolean r1 = false;
    L7:
        if ((r27 & 4) == 0) goto L9;
        String r2 = "";
    L10:
        long r4 = -1;
        if ((r27 & 8) == 0) goto L13;
        long r6 = -1;
    L15:
        if ((r27 & 16) == 0) goto L17;
        long r8 = -1;
    L19:
        if ((r27 & 32) == 0) goto L21;
        long r10 = -1;
    L23:
        if ((r27 & 64) == 0) goto L25;
        int r3 = -1;
    L27:
        if ((r27 & TJ.FLAG_FORCESSE3) == 0) goto L29;
        Long r12 = null;
    L31:
        if ((r27 & 256) != 0) goto L34;
        r4 = r25;
    L34:
        this(r14, r1, r2, r6, r8, r10, r3, r12, r4);
        return;
    L29:
        r12 = r24;
        goto L31
    L25:
        r3 = r23;
        goto L27
    L21:
        r10 = r21;
        goto L23
    L17:
        r8 = r19;
        goto L19
    L13:
        r6 = r17;
        goto L15
    L9:
        r2 = r16;
        goto L10
    L5:
        r1 = r15;
        goto L7
    }

    @NotNull
    public final Path getCanonicalPath() {
        return this.canonicalPath;
    }

    @NotNull
    public final List<Path> getChildren() {
        return this.children;
    }

    @NotNull
    public final String getComment() {
        return this.comment;
    }

    public final long getCompressedSize() {
        return this.compressedSize;
    }

    public final int getCompressionMethod() {
        return this.compressionMethod;
    }

    public final long getCrc() {
        return this.crc;
    }

    @Nullable
    public final Long getLastModifiedAtMillis() {
        return this.lastModifiedAtMillis;
    }

    public final long getOffset() {
        return this.offset;
    }

    public final long getSize() {
        return this.size;
    }

    public final boolean isDirectory() {
        return this.isDirectory;
    }
}
