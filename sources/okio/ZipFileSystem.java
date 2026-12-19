package okio;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.zip.Inflater;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.internal.FixedLengthSource;
import okio.internal.ZipEntry;
import okio.internal.ZipKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class ZipFileSystem extends FileSystem {

    @NotNull
    private static final Companion Companion = null;

    @Deprecated
    @NotNull
    private static final Path ROOT = null;

    @Nullable
    private final String comment;

    @NotNull
    private final Map<Path, ZipEntry> entries;

    @NotNull
    private final FileSystem fileSystem;

    @NotNull
    private final Path zipPath;

    @Metadata
    private static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final Path getROOT() {
            return ZipFileSystem.access$getROOT$cp();
        }
    }

    static {
        Companion = new Companion(null);
        ROOT = Path.Companion.get$default(Path.Companion, "/", false, 1, null);
    }

    public ZipFileSystem(@NotNull Path r2, @NotNull FileSystem r3, @NotNull Map<Path, ZipEntry> r4, @Nullable String r5) {
        Intrinsics.checkNotNullParameter(r2, "zipPath");
        Intrinsics.checkNotNullParameter(r3, "fileSystem");
        Intrinsics.checkNotNullParameter(r4, "entries");
        this.zipPath = r2;
        this.fileSystem = r3;
        this.entries = r4;
        this.comment = r5;
    }

    public static final /* synthetic */ Path access$getROOT$cp() {
        return ROOT;
    }

    private final Path canonicalizeInternal(Path r3) {
        return ROOT.resolve(r3, true);
    }

    private final List<Path> list(Path r3, boolean r4) {
        ZipEntry r0 = this.entries.get(canonicalizeInternal(r3));
        if (r0 != null) goto L10;
        if (r4 == true) goto L8;
        return null;
    L8:
        throw new IOException("not a directory: " + r3);
    L10:
        return r.U0(r0.getChildren());
    }

    @Override // okio.FileSystem
    @NotNull
    public Sink appendingSink(@NotNull Path r1, boolean r2) {
        Intrinsics.checkNotNullParameter(r1, "file");
        throw new IOException("zip file systems are read-only");
    }

    @Override // okio.FileSystem
    public void atomicMove(@NotNull Path r2, @NotNull Path r3) {
        Intrinsics.checkNotNullParameter(r2, "source");
        Intrinsics.checkNotNullParameter(r3, "target");
        throw new IOException("zip file systems are read-only");
    }

    @Override // okio.FileSystem
    @NotNull
    public Path canonicalize(@NotNull Path r3) {
        Intrinsics.checkNotNullParameter(r3, "path");
        Path r0 = canonicalizeInternal(r3);
        if (this.entries.containsKey(r0) == false) goto L6;
        return r0;
    L6:
        throw new FileNotFoundException(String.valueOf(r3));
    }

    @Override // okio.FileSystem
    public void createDirectory(@NotNull Path r1, boolean r2) {
        Intrinsics.checkNotNullParameter(r1, "dir");
        throw new IOException("zip file systems are read-only");
    }

    @Override // okio.FileSystem
    public void createSymlink(@NotNull Path r2, @NotNull Path r3) {
        Intrinsics.checkNotNullParameter(r2, "source");
        Intrinsics.checkNotNullParameter(r3, "target");
        throw new IOException("zip file systems are read-only");
    }

    @Override // okio.FileSystem
    public void delete(@NotNull Path r1, boolean r2) {
        Intrinsics.checkNotNullParameter(r1, "path");
        throw new IOException("zip file systems are read-only");
    }

    @Override // okio.FileSystem
    @NotNull
    public List<Path> list(@NotNull Path r2) {
        Intrinsics.checkNotNullParameter(r2, "dir");
        List<Path> r3 = list(r2, true);
        Intrinsics.e(r3);
        return r3;
    }

    @Override // okio.FileSystem
    @Nullable
    public List<Path> listOrNull(@NotNull Path r2) {
        Intrinsics.checkNotNullParameter(r2, "dir");
        return list(r2, false);
    }

    @Override // okio.FileSystem
    @Nullable
    public FileMetadata metadataOrNull(@NotNull Path r15) {
        Intrinsics.checkNotNullParameter(r15, "path");
        ZipEntry r16 = this.entries.get(canonicalizeInternal(r15));
        Throwable r0 = null;
        if (r16 != null) goto L5;
        return null;
    L5:
        boolean r2 = !r16.isDirectory();
        boolean r3 = r16.isDirectory();
        if (r16.isDirectory() == false) goto L8;
        Long r5 = null;
    L9:
        FileMetadata r12 = new FileMetadata(r2, r3, null, r5, null, r16.getLastModifiedAtMillis(), null, null, TJ.FLAG_FORCESSE3, null);
        if (r16.getOffset() != (-1)) goto L12;
        return r12;
    L12:
        FileHandle r1 = this.fileSystem.openReadOnly(this.zipPath);
        BufferedSource r17 = Okio.buffer(r1.source(r16.getOffset()));     // Catch: Throwable -> L15
    L17:
        if (r1 != null) goto L30;
    L24:
        if (r0 != null) goto L27;
        Intrinsics.e(r17);
        return ZipKt.readLocalHeader(r17, r12);
    L27:
        throw r0;
    L30:
        r1.close();     // Catch: Throwable -> L20
    L20:
        th = move-exception;
        if (r0 != null) goto L23;
        r0 = th;
        goto L24
    L23:
        kotlin.e.a(r0, th);
    L15:
        th = move-exception;
        r0 = th;
        r17 = null;
        goto L17
    L8:
        r5 = Long.valueOf(r16.getSize());
        goto L9
    }

    @Override // okio.FileSystem
    @NotNull
    public FileHandle openReadOnly(@NotNull Path r2) {
        Intrinsics.checkNotNullParameter(r2, "file");
        throw new UnsupportedOperationException("not implemented yet!");
    }

    @Override // okio.FileSystem
    @NotNull
    public FileHandle openReadWrite(@NotNull Path r1, boolean r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r1, "file");
        throw new IOException("zip entries are not writable");
    }

    @Override // okio.FileSystem
    @NotNull
    public Sink sink(@NotNull Path r1, boolean r2) {
        Intrinsics.checkNotNullParameter(r1, "file");
        throw new IOException("zip file systems are read-only");
    }

    @Override // okio.FileSystem
    @NotNull
    public Source source(@NotNull Path r8) throws IOException {
        Intrinsics.checkNotNullParameter(r8, "file");
        ZipEntry r0 = this.entries.get(canonicalizeInternal(r8));
        if (r0 == null) goto L24;
        FileHandle r9 = this.fileSystem.openReadOnly(this.zipPath);
        Throwable r1 = null;
        BufferedSource r2 = Okio.buffer(r9.source(r0.getOffset()));     // Catch: Throwable -> L7
    L9:
        if (r9 != null) goto L25;
    L16:
        if (r1 != null) goto L22;
        Intrinsics.e(r2);
        ZipKt.skipLocalHeader(r2);
        if (r0.getCompressionMethod() != 0) goto L21;
        return new FixedLengthSource(r2, r0.getSize(), true);
    L21:
        return new FixedLengthSource(new InflaterSource(new FixedLengthSource(r2, r0.getCompressedSize(), true), new Inflater(true)), r0.getSize(), false);
    L22:
        throw r1;
    L25:
        r9.close();     // Catch: Throwable -> L12
    L12:
        th = move-exception;
        if (r1 != null) goto L15;
        r1 = th;
        goto L16
    L15:
        kotlin.e.a(r1, th);
    L7:
        th = move-exception;
        r2 = null;
        r1 = th;
        goto L9
    L24:
        throw new FileNotFoundException("no such file: " + r8);
    }
}
