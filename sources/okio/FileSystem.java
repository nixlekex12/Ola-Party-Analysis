package okio;

import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import okio.internal.ResourceFileSystem;
import okio.internal._FileSystemKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public abstract class FileSystem {

    @NotNull
    public static final Companion Companion = null;

    @JvmField
    @NotNull
    public static final FileSystem RESOURCES = null;

    @JvmField
    @NotNull
    public static final FileSystem SYSTEM = null;

    @JvmField
    @NotNull
    public static final Path SYSTEM_TEMPORARY_DIRECTORY = null;

    @Metadata
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker r1) {
            this();
        }
    }

    /* JADX INFO: renamed from: -write$default, reason: not valid java name */
    public static /* synthetic */ Object m989write$default(FileSystem r1, Path r2, boolean r3, Function1 r4, int r5, Object r6) throws IOException {
        if (r6 != null) goto L23;
        if ((r5 & 2) == 0) goto L6;
        r3 = false;
    L6:
        Intrinsics.checkNotNullParameter(r2, "file");
        Intrinsics.checkNotNullParameter(r4, "writerAction");
        BufferedSink r7 = Okio.buffer(r1.sink(r2, r3));
        Throwable r8 = null;
        Object r9 = r4.invoke(r7);     // Catch: Throwable -> L9
    L11:
        if (r7 != null) goto L24;
    L18:
        if (r8 != null) goto L21;
        Intrinsics.e(r9);
        return r9;
    L21:
        throw r8;
    L24:
        r7.close();     // Catch: Throwable -> L14
    L14:
        th = move-exception;
        if (r8 != null) goto L17;
        r8 = th;
        goto L18
    L17:
        kotlin.e.a(r8, th);
    L9:
        th = move-exception;
        r9 = null;
        r8 = th;
        goto L11
    L23:
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: write");
    }

    static {
        Companion = new Companion(null);
        Class.forName("java.nio.file.Files");     // Catch: ClassNotFoundException -> L5
        FileSystem r0 = new NioSystemFileSystem();     // Catch: ClassNotFoundException -> L5
    L6:
        SYSTEM = r0;
        Path.Companion r1 = Path.Companion;
        String r2 = System.getProperty("java.io.tmpdir");
        Intrinsics.checkNotNullExpressionValue(r2, "getProperty(\"java.io.tmpdir\")");
        SYSTEM_TEMPORARY_DIRECTORY = Path.Companion.get$default(r1, r2, false, 1, null);
        ClassLoader r3 = ResourceFileSystem.class.getClassLoader();
        Intrinsics.checkNotNullExpressionValue(r3, "ResourceFileSystem::class.java.classLoader");
        RESOURCES = new ResourceFileSystem(r3, false);
        return;
    L5:
        r0 = new JvmSystemFileSystem();
        goto L6
    }

    public FileSystem() {
    }

    public static /* synthetic */ Sink appendingSink$default(FileSystem r0, Path r1, boolean r2, int r3, Object r4) throws IOException {
        if (r4 != null) goto L9;
        if ((r3 & 2) == 0) goto L7;
        r2 = false;
    L7:
        return r0.appendingSink(r1, r2);
    L9:
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: appendingSink");
    }

    public static /* synthetic */ void createDirectories$default(FileSystem r0, Path r1, boolean r2, int r3, Object r4) throws IOException {
        if (r4 != null) goto L9;
        if ((r3 & 2) == 0) goto L6;
        r2 = false;
    L6:
        r0.createDirectories(r1, r2);
        return;
    L9:
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createDirectories");
    }

    public static /* synthetic */ void createDirectory$default(FileSystem r0, Path r1, boolean r2, int r3, Object r4) throws IOException {
        if (r4 != null) goto L9;
        if ((r3 & 2) == 0) goto L6;
        r2 = false;
    L6:
        r0.createDirectory(r1, r2);
        return;
    L9:
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createDirectory");
    }

    public static /* synthetic */ void delete$default(FileSystem r0, Path r1, boolean r2, int r3, Object r4) throws IOException {
        if (r4 != null) goto L9;
        if ((r3 & 2) == 0) goto L6;
        r2 = false;
    L6:
        r0.delete(r1, r2);
        return;
    L9:
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: delete");
    }

    public static /* synthetic */ void deleteRecursively$default(FileSystem r0, Path r1, boolean r2, int r3, Object r4) throws IOException {
        if (r4 != null) goto L9;
        if ((r3 & 2) == 0) goto L6;
        r2 = false;
    L6:
        r0.deleteRecursively(r1, r2);
        return;
    L9:
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: deleteRecursively");
    }

    public static /* synthetic */ Sequence listRecursively$default(FileSystem r0, Path r1, boolean r2, int r3, Object r4) {
        if (r4 != null) goto L9;
        if ((r3 & 2) == 0) goto L7;
        r2 = false;
    L7:
        return r0.listRecursively(r1, r2);
    L9:
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: listRecursively");
    }

    public static /* synthetic */ FileHandle openReadWrite$default(FileSystem r1, Path r2, boolean r3, boolean r4, int r5, Object r6) throws IOException {
        if (r6 != null) goto L12;
        if ((r5 & 2) == 0) goto L7;
        r3 = false;
    L7:
        if ((r5 & 4) == 0) goto L10;
        r4 = false;
    L10:
        return r1.openReadWrite(r2, r3, r4);
    L12:
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: openReadWrite");
    }

    public static /* synthetic */ Sink sink$default(FileSystem r0, Path r1, boolean r2, int r3, Object r4) throws IOException {
        if (r4 != null) goto L9;
        if ((r3 & 2) == 0) goto L7;
        r2 = false;
    L7:
        return r0.sink(r1, r2);
    L9:
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sink");
    }

    @JvmName
    /* JADX INFO: renamed from: -read, reason: not valid java name */
    public final <T> T m990read(@NotNull Path r3, @NotNull Function1<? super BufferedSource, ? extends T> r4) throws IOException {
        Intrinsics.checkNotNullParameter(r3, "file");
        Intrinsics.checkNotNullParameter(r4, "readerAction");
        BufferedSource r5 = Okio.buffer(source(r3));
        Throwable r0 = null;
        T r6 = r4.invoke(r5);     // Catch: Throwable -> L5
    L7:
        if (r5 != null) goto L18;
    L14:
        if (r0 != null) goto L17;
        Intrinsics.e(r6);
        return r6;
    L17:
        throw r0;
    L18:
        r5.close();     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        if (r0 != null) goto L13;
        r0 = th;
        goto L14
    L13:
        kotlin.e.a(r0, th);
    L5:
        th = move-exception;
        r0 = th;
        r6 = null;
        goto L7
    }

    @JvmName
    /* JADX INFO: renamed from: -write, reason: not valid java name */
    public final <T> T m991write(@NotNull Path r3, boolean r4, @NotNull Function1<? super BufferedSink, ? extends T> r5) throws IOException {
        Intrinsics.checkNotNullParameter(r3, "file");
        Intrinsics.checkNotNullParameter(r5, "writerAction");
        BufferedSink r6 = Okio.buffer(sink(r3, r4));
        Throwable r7 = null;
        T r8 = r5.invoke(r6);     // Catch: Throwable -> L5
    L7:
        if (r6 != null) goto L18;
    L14:
        if (r7 != null) goto L17;
        Intrinsics.e(r8);
        return r8;
    L17:
        throw r7;
    L18:
        r6.close();     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        if (r7 != null) goto L13;
        r7 = th;
        goto L14
    L13:
        kotlin.e.a(r7, th);
    L5:
        th = move-exception;
        r8 = null;
        r7 = th;
        goto L7
    }

    @NotNull
    public final Sink appendingSink(@NotNull Path r2) throws IOException {
        Intrinsics.checkNotNullParameter(r2, "file");
        return appendingSink(r2, false);
    }

    @NotNull
    public abstract Sink appendingSink(@NotNull Path r1, boolean r2) throws IOException;

    public abstract void atomicMove(@NotNull Path r1, @NotNull Path r2) throws IOException;

    @NotNull
    public abstract Path canonicalize(@NotNull Path r1) throws IOException;

    public void copy(@NotNull Path r2, @NotNull Path r3) throws IOException {
        Intrinsics.checkNotNullParameter(r2, "source");
        Intrinsics.checkNotNullParameter(r3, "target");
        _FileSystemKt.commonCopy(this, r2, r3);
    }

    public final void createDirectories(@NotNull Path r2) throws IOException {
        Intrinsics.checkNotNullParameter(r2, "dir");
        createDirectories(r2, false);
    }

    public final void createDirectories(@NotNull Path r2, boolean r3) throws IOException {
        Intrinsics.checkNotNullParameter(r2, "dir");
        _FileSystemKt.commonCreateDirectories(this, r2, r3);
    }

    public final void createDirectory(@NotNull Path r2) throws IOException {
        Intrinsics.checkNotNullParameter(r2, "dir");
        createDirectory(r2, false);
    }

    public abstract void createDirectory(@NotNull Path r1, boolean r2) throws IOException;

    public abstract void createSymlink(@NotNull Path r1, @NotNull Path r2) throws IOException;

    public final void delete(@NotNull Path r2) throws IOException {
        Intrinsics.checkNotNullParameter(r2, "path");
        delete(r2, false);
    }

    public abstract void delete(@NotNull Path r1, boolean r2) throws IOException;

    public final void deleteRecursively(@NotNull Path r2) throws IOException {
        Intrinsics.checkNotNullParameter(r2, "fileOrDirectory");
        deleteRecursively(r2, false);
    }

    public void deleteRecursively(@NotNull Path r2, boolean r3) throws IOException {
        Intrinsics.checkNotNullParameter(r2, "fileOrDirectory");
        _FileSystemKt.commonDeleteRecursively(this, r2, r3);
    }

    public final boolean exists(@NotNull Path r2) throws IOException {
        Intrinsics.checkNotNullParameter(r2, "path");
        return _FileSystemKt.commonExists(this, r2);
    }

    @NotNull
    public abstract List<Path> list(@NotNull Path r1) throws IOException;

    @Nullable
    public abstract List<Path> listOrNull(@NotNull Path r1);

    @NotNull
    public final Sequence<Path> listRecursively(@NotNull Path r2) {
        Intrinsics.checkNotNullParameter(r2, "dir");
        return listRecursively(r2, false);
    }

    @NotNull
    public Sequence<Path> listRecursively(@NotNull Path r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "dir");
        return _FileSystemKt.commonListRecursively(this, r2, r3);
    }

    @NotNull
    public final FileMetadata metadata(@NotNull Path r2) throws IOException {
        Intrinsics.checkNotNullParameter(r2, "path");
        return _FileSystemKt.commonMetadata(this, r2);
    }

    @Nullable
    public abstract FileMetadata metadataOrNull(@NotNull Path r1) throws IOException;

    @NotNull
    public abstract FileHandle openReadOnly(@NotNull Path r1) throws IOException;

    @NotNull
    public final FileHandle openReadWrite(@NotNull Path r2) throws IOException {
        Intrinsics.checkNotNullParameter(r2, "file");
        return openReadWrite(r2, false, false);
    }

    @NotNull
    public abstract FileHandle openReadWrite(@NotNull Path r1, boolean r2, boolean r3) throws IOException;

    @NotNull
    public final Sink sink(@NotNull Path r2) throws IOException {
        Intrinsics.checkNotNullParameter(r2, "file");
        return sink(r2, false);
    }

    @NotNull
    public abstract Sink sink(@NotNull Path r1, boolean r2) throws IOException;

    @NotNull
    public abstract Source source(@NotNull Path r1) throws IOException;
}
