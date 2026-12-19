package okio;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.z;
import kotlin.sequences.Sequence;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public abstract class ForwardingFileSystem extends FileSystem {

    @NotNull
    private final FileSystem delegate;

    public ForwardingFileSystem(@NotNull FileSystem r2) {
        Intrinsics.checkNotNullParameter(r2, "delegate");
        this.delegate = r2;
    }

    @Override // okio.FileSystem
    @NotNull
    public Sink appendingSink(@NotNull Path r3, boolean r4) throws IOException {
        Intrinsics.checkNotNullParameter(r3, "file");
        Path r5 = onPathParameter(r3, "appendingSink", "file");
        return this.delegate.appendingSink(r5, r4);
    }

    @Override // okio.FileSystem
    public void atomicMove(@NotNull Path r4, @NotNull Path r5) throws IOException {
        Intrinsics.checkNotNullParameter(r4, "source");
        Intrinsics.checkNotNullParameter(r5, "target");
        Path r6 = onPathParameter(r4, "atomicMove", "source");
        Path r7 = onPathParameter(r5, "atomicMove", "target");
        this.delegate.atomicMove(r6, r7);
    }

    @Override // okio.FileSystem
    @NotNull
    public Path canonicalize(@NotNull Path r3) throws IOException {
        Intrinsics.checkNotNullParameter(r3, "path");
        Path r4 = onPathParameter(r3, "canonicalize", "path");
        return onPathResult(this.delegate.canonicalize(r4), "canonicalize");
    }

    @Override // okio.FileSystem
    public void createDirectory(@NotNull Path r3, boolean r4) throws IOException {
        Intrinsics.checkNotNullParameter(r3, "dir");
        Path r5 = onPathParameter(r3, "createDirectory", "dir");
        this.delegate.createDirectory(r5, r4);
    }

    @Override // okio.FileSystem
    public void createSymlink(@NotNull Path r4, @NotNull Path r5) throws IOException {
        Intrinsics.checkNotNullParameter(r4, "source");
        Intrinsics.checkNotNullParameter(r5, "target");
        Path r6 = onPathParameter(r4, "createSymlink", "source");
        Path r7 = onPathParameter(r5, "createSymlink", "target");
        this.delegate.createSymlink(r6, r7);
    }

    @JvmName
    @NotNull
    public final FileSystem delegate() {
        return this.delegate;
    }

    @Override // okio.FileSystem
    public void delete(@NotNull Path r3, boolean r4) throws IOException {
        Intrinsics.checkNotNullParameter(r3, "path");
        Path r5 = onPathParameter(r3, "delete", "path");
        this.delegate.delete(r5, r4);
    }

    @Override // okio.FileSystem
    @NotNull
    public List<Path> list(@NotNull Path r4) throws IOException {
        Intrinsics.checkNotNullParameter(r4, "dir");
        Path r5 = onPathParameter(r4, "list", "dir");
        List<Path> r6 = this.delegate.list(r5);
        ArrayList r0 = new ArrayList();
        Iterator<T> r7 = r6.iterator();
    L4:
        if (r7.hasNext() == false) goto L6;
        r0.add(onPathResult((Path) r7.next(), "list"));
        goto L4
    L6:
        r.y(r0);
        return r0;
    }

    @Override // okio.FileSystem
    @Nullable
    public List<Path> listOrNull(@NotNull Path r4) {
        Intrinsics.checkNotNullParameter(r4, "dir");
        Path r5 = onPathParameter(r4, "listOrNull", "dir");
        List<Path> r6 = this.delegate.listOrNull(r5);
        if (r6 != null) goto L6;
        return null;
    L6:
        ArrayList r0 = new ArrayList();
        Iterator<T> r7 = r6.iterator();
    L8:
        if (r7.hasNext() == false) goto L10;
        r0.add(onPathResult((Path) r7.next(), "listOrNull"));
        goto L8
    L10:
        r.y(r0);
        return r0;
    }

    @Override // okio.FileSystem
    @NotNull
    public Sequence<Path> listRecursively(@NotNull Path r3, boolean r4) {
        Intrinsics.checkNotNullParameter(r3, "dir");
        Path r5 = onPathParameter(r3, "listRecursively", "dir");
        return kotlin.sequences.k.x(this.delegate.listRecursively(r5, r4), new AnonymousClass1(this));
    }

    @Override // okio.FileSystem
    @Nullable
    public FileMetadata metadataOrNull(@NotNull Path r14) throws IOException {
        Intrinsics.checkNotNullParameter(r14, "path");
        Path r15 = onPathParameter(r14, "metadataOrNull", "path");
        FileMetadata r2 = this.delegate.metadataOrNull(r15);
        if (r2 != null) goto L7;
        return null;
    L7:
        if (r2.getSymlinkTarget() != null) goto L10;
        return r2;
    L10:
        return FileMetadata.copy$default(r2, false, false, onPathResult(r2.getSymlinkTarget(), "metadataOrNull"), null, null, null, null, null, 251, null);
    }

    @NotNull
    public Path onPathParameter(@NotNull Path r2, @NotNull String r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r2, "path");
        Intrinsics.checkNotNullParameter(r3, "functionName");
        Intrinsics.checkNotNullParameter(r4, "parameterName");
        return r2;
    }

    @NotNull
    public Path onPathResult(@NotNull Path r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, "path");
        Intrinsics.checkNotNullParameter(r3, "functionName");
        return r2;
    }

    @Override // okio.FileSystem
    @NotNull
    public FileHandle openReadOnly(@NotNull Path r3) throws IOException {
        Intrinsics.checkNotNullParameter(r3, "file");
        Path r4 = onPathParameter(r3, "openReadOnly", "file");
        return this.delegate.openReadOnly(r4);
    }

    @Override // okio.FileSystem
    @NotNull
    public FileHandle openReadWrite(@NotNull Path r3, boolean r4, boolean r5) throws IOException {
        Intrinsics.checkNotNullParameter(r3, "file");
        Path r6 = onPathParameter(r3, "openReadWrite", "file");
        return this.delegate.openReadWrite(r6, r4, r5);
    }

    @Override // okio.FileSystem
    @NotNull
    public Sink sink(@NotNull Path r3, boolean r4) throws IOException {
        Intrinsics.checkNotNullParameter(r3, "file");
        Path r5 = onPathParameter(r3, "sink", "file");
        return this.delegate.sink(r5, r4);
    }

    @Override // okio.FileSystem
    @NotNull
    public Source source(@NotNull Path r3) throws IOException {
        Intrinsics.checkNotNullParameter(r3, "file");
        Path r4 = onPathParameter(r3, "source", "file");
        return this.delegate.source(r4);
    }

    @NotNull
    public String toString() {
        return z.b(getClass()).f() + '(' + this.delegate + ')';
    }
}
