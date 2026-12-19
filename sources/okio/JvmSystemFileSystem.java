package okio;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public class JvmSystemFileSystem extends FileSystem {
    public JvmSystemFileSystem() {
    }

    private final List<Path> list(Path r6, boolean r7) {
        File r0 = r6.toFile();
        String[] r1 = r0.list();
        if (r1 != null) goto L13;
        if (r7 == true) goto L6;
        return null;
    L6:
        if (r0.exists() == true) goto L10;
        throw new FileNotFoundException("no such file: " + r6);
    L10:
        throw new IOException("failed to list " + r6);
    L13:
        ArrayList r8 = new ArrayList();
        int r2 = 0;
        int r3 = r1.length;
    L14:
        if (r2 >= r3) goto L16;
        String r4 = r1[r2];
        Intrinsics.checkNotNullExpressionValue(r4, "it");
        r8.add(r6.resolve(r4));
        r2 = r2 + 1;
        goto L14
    L16:
        r.y(r8);
        return r8;
    }

    private final void requireCreate(Path r3) {
        if (exists(r3) == true) goto L6;
        return;
    L6:
        throw new IOException(r3 + " already exists.");
    }

    private final void requireExist(Path r3) {
        if (exists(r3) == false) goto L6;
        return;
    L6:
        throw new IOException(r3 + " doesn't exist.");
    }

    @Override // okio.FileSystem
    @NotNull
    public Sink appendingSink(@NotNull Path r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "file");
        if (r3 == false) goto L6;
        requireExist(r2);
    L6:
        return Okio.sink(r2.toFile(), true);
    }

    @Override // okio.FileSystem
    public void atomicMove(@NotNull Path r4, @NotNull Path r5) {
        Intrinsics.checkNotNullParameter(r4, "source");
        Intrinsics.checkNotNullParameter(r5, "target");
        if (r4.toFile().renameTo(r5.toFile()) == false) goto L6;
        return;
    L6:
        throw new IOException("failed to move " + r4 + " to " + r5);
    }

    @Override // okio.FileSystem
    @NotNull
    public Path canonicalize(@NotNull Path r5) {
        Intrinsics.checkNotNullParameter(r5, "path");
        File r6 = r5.toFile().getCanonicalFile();
        if (r6.exists() == false) goto L7;
        Path.Companion r0 = Path.Companion;
        Intrinsics.checkNotNullExpressionValue(r6, "canonicalFile");
        return Path.Companion.get$default(r0, r6, false, 1, null);
    L7:
        throw new FileNotFoundException("no such file");
    }

    @Override // okio.FileSystem
    public void createDirectory(@NotNull Path r4, boolean r5) {
        Intrinsics.checkNotNullParameter(r4, "dir");
        if (r4.toFile().mkdir() == true) goto L17;
        FileMetadata r0 = metadataOrNull(r4);
        boolean r1 = true;
        if (r0 != null) goto L7;
    L9:
        r1 = false;
    L10:
        if (r1 == false) goto L16;
        if (r5 == true) goto L14;
        return;
    L14:
        throw new IOException(r4 + " already exist.");
    L16:
        throw new IOException("failed to create directory: " + r4);
    L7:
        if (r0.isDirectory() != true) goto L9;
    }

    @Override // okio.FileSystem
    public void createSymlink(@NotNull Path r2, @NotNull Path r3) {
        Intrinsics.checkNotNullParameter(r2, "source");
        Intrinsics.checkNotNullParameter(r3, "target");
        throw new IOException("unsupported");
    }

    @Override // okio.FileSystem
    public void delete(@NotNull Path r3, boolean r4) {
        Intrinsics.checkNotNullParameter(r3, "path");
        File r0 = r3.toFile();
        if (r0.delete() == false) goto L5;
        return;
    L5:
        if (r0.exists() == true) goto L11;
        if (r4 == true) goto L9;
        return;
    L9:
        throw new FileNotFoundException("no such file: " + r3);
    L11:
        throw new IOException("failed to delete " + r3);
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
    public FileMetadata metadataOrNull(@NotNull Path r14) {
        Intrinsics.checkNotNullParameter(r14, "path");
        File r15 = r14.toFile();
        boolean r1 = r15.isFile();
        boolean r2 = r15.isDirectory();
        long r3 = r15.lastModified();
        long r5 = r15.length();
        if (r1 == true) goto L14;
        if (r2 == true) goto L14;
        if (r3 != 0) goto L14;
        if (r5 != 0) goto L14;
        if (r15.exists() == true) goto L14;
        return null;
    L14:
        return new FileMetadata(r1, r2, null, Long.valueOf(r5), null, Long.valueOf(r3), null, null, TJ.FLAG_FORCESSE3, null);
    }

    @Override // okio.FileSystem
    @NotNull
    public FileHandle openReadOnly(@NotNull Path r4) {
        Intrinsics.checkNotNullParameter(r4, "file");
        return new JvmFileHandle(false, new RandomAccessFile(r4.toFile(), "r"));
    }

    @Override // okio.FileSystem
    @NotNull
    public FileHandle openReadWrite(@NotNull Path r3, boolean r4, boolean r5) {
        Intrinsics.checkNotNullParameter(r3, "file");
        if (r4 == false) goto L7;
        if (r5 == false) goto L7;
        boolean r1 = false;
    L8:
        if (r1 == false) goto L16;
        if (r4 == false) goto L11;
        requireCreate(r3);
    L11:
        if (r5 == false) goto L14;
        requireExist(r3);
    L14:
        return new JvmFileHandle(true, new RandomAccessFile(r3.toFile(), "rw"));
    L16:
        throw new IllegalArgumentException("Cannot require mustCreate and mustExist at the same time.".toString());
    L7:
        r1 = true;
        goto L8
    }

    @Override // okio.FileSystem
    @NotNull
    public Sink sink(@NotNull Path r3, boolean r4) {
        Intrinsics.checkNotNullParameter(r3, "file");
        if (r4 == false) goto L6;
        requireCreate(r3);
    L6:
        return Okio.sink$default(r3.toFile(), false, 1, null);
    }

    @Override // okio.FileSystem
    @NotNull
    public Source source(@NotNull Path r2) {
        Intrinsics.checkNotNullParameter(r2, "file");
        return Okio.source(r2.toFile());
    }

    @NotNull
    public String toString() {
        return "JvmSystemFileSystem";
    }
}
