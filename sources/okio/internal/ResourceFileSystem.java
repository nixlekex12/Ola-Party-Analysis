package okio.internal;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.URI;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.r;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import kotlin.o;
import kotlin.text.h;
import okio.FileHandle;
import okio.FileMetadata;
import okio.FileSystem;
import okio.Path;
import okio.Sink;
import okio.Source;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class ResourceFileSystem extends FileSystem {

    @NotNull
    private static final Companion Companion = null;

    @Deprecated
    @NotNull
    private static final Path ROOT = null;

    @NotNull
    private final j roots$delegate;

    @Metadata
    private static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker r1) {
            this();
        }

        public static final /* synthetic */ boolean access$keepPath(Companion r0, Path r1) {
            return r0.keepPath(r1);
        }

        private final boolean keepPath(Path r3) {
            return !h.x(r3.name(), ".class", true);
        }

        @NotNull
        public final Path getROOT() {
            return ResourceFileSystem.access$getROOT$cp();
        }

        @NotNull
        public final Path removeBase(@NotNull Path r8, @NotNull Path r9) {
            Intrinsics.checkNotNullParameter(r8, "<this>");
            Intrinsics.checkNotNullParameter(r9, "base");
            String r10 = r9.toString();
            return getROOT().resolve(h.I(h.y0(r8.toString(), r10), '\\', '/', false, 4, null));
        }

        @NotNull
        public final List<Pair<FileSystem, Path>> toClasspathRoots(@NotNull ClassLoader r7) {
            Intrinsics.checkNotNullParameter(r7, "<this>");
            Enumeration<URL> r0 = r7.getResources("");
            Intrinsics.checkNotNullExpressionValue(r0, "getResources(\"\")");
            ArrayList r1 = Collections.list(r0);
            Intrinsics.checkNotNullExpressionValue(r1, "list(this)");
            ArrayList r2 = new ArrayList();
            Iterator r3 = r1.iterator();
        L4:
            if (r3.hasNext() == false) goto L8;
            URL r4 = (URL) r3.next();
            Companion r5 = ResourceFileSystem.access$getCompanion$p();
            Intrinsics.checkNotNullExpressionValue(r4, "it");
            Pair<FileSystem, Path> r6 = r5.toFileRoot(r4);
            if (r6 == null) goto L4;
            r2.add(r6);
            goto L4
        L8:
            Enumeration<URL> r8 = r7.getResources("META-INF/MANIFEST.MF");
            Intrinsics.checkNotNullExpressionValue(r8, "getResources(\"META-INF/MANIFEST.MF\")");
            ArrayList r9 = Collections.list(r8);
            Intrinsics.checkNotNullExpressionValue(r9, "list(this)");
            ArrayList r10 = new ArrayList();
            Iterator r11 = r9.iterator();
        L10:
            if (r11.hasNext() == false) goto L15;
            URL r12 = (URL) r11.next();
            Companion r13 = ResourceFileSystem.access$getCompanion$p();
            Intrinsics.checkNotNullExpressionValue(r12, "it");
            Pair<FileSystem, Path> r14 = r13.toJarRoot(r12);
            if (r14 == null) goto L10;
            r10.add(r14);
            goto L10
        L15:
            return r.A0(r2, r10);
        }

        @Nullable
        public final Pair<FileSystem, Path> toFileRoot(@NotNull URL r6) {
            Intrinsics.checkNotNullParameter(r6, "<this>");
            if (Intrinsics.c(r6.getProtocol(), "file") == true) goto L6;
            return null;
        L6:
            return o.a(FileSystem.SYSTEM, Path.Companion.get$default(Path.Companion, new File(r6.toURI()), false, 1, null));
        }

        @Nullable
        public final Pair<FileSystem, Path> toJarRoot(@NotNull URL r10) {
            Intrinsics.checkNotNullParameter(r10, "<this>");
            String r11 = r10.toString();
            Intrinsics.checkNotNullExpressionValue(r11, "toString()");
            if (h.P(r11, "jar:file:", false, 2, null) == true) goto L5;
            return null;
        L5:
            int r0 = h.n0(r11, "!", 0, false, 6, null);
            if (r0 != (-1)) goto L8;
            return null;
        L8:
            Path.Companion r1 = Path.Companion;
            String r12 = r11.substring(4, r0);
            Intrinsics.checkNotNullExpressionValue(r12, "this as java.lang.String…ing(startIndex, endIndex)");
            return o.a(ZipKt.openZip(Path.Companion.get$default(r1, new File(URI.create(r12)), false, 1, null), FileSystem.SYSTEM, ResourceFileSystem$Companion$toJarRoot$zip$1.INSTANCE), getROOT());
        }
    }

    static {
        Companion = new Companion(null);
        ROOT = Path.Companion.get$default(Path.Companion, "/", false, 1, null);
    }

    public ResourceFileSystem(@NotNull final ClassLoader r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "classLoader");
        this.roots$delegate = k.b(new ResourceFileSystem$roots$2(r2));
        if (r3 == false) goto L6;
        getRoots().size();
        return;
    }

    public static final /* synthetic */ Companion access$getCompanion$p() {
        return Companion;
    }

    public static final /* synthetic */ Path access$getROOT$cp() {
        return ROOT;
    }

    private final Path canonicalizeInternal(Path r3) {
        return ROOT.resolve(r3, true);
    }

    private final List<Pair<FileSystem, Path>> getRoots() {
        return (List) this.roots$delegate.getValue();
    }

    private final String toRelativePath(Path r2) {
        return canonicalizeInternal(r2).relativeTo(ROOT).toString();
    }

    @Override // okio.FileSystem
    @NotNull
    public Sink appendingSink(@NotNull Path r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "file");
        throw new IOException(this + " is read-only");
    }

    @Override // okio.FileSystem
    public void atomicMove(@NotNull Path r2, @NotNull Path r3) {
        Intrinsics.checkNotNullParameter(r2, "source");
        Intrinsics.checkNotNullParameter(r3, "target");
        throw new IOException(this + " is read-only");
    }

    @Override // okio.FileSystem
    @NotNull
    public Path canonicalize(@NotNull Path r2) {
        Intrinsics.checkNotNullParameter(r2, "path");
        return canonicalizeInternal(r2);
    }

    @Override // okio.FileSystem
    public void createDirectory(@NotNull Path r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "dir");
        throw new IOException(this + " is read-only");
    }

    @Override // okio.FileSystem
    public void createSymlink(@NotNull Path r2, @NotNull Path r3) {
        Intrinsics.checkNotNullParameter(r2, "source");
        Intrinsics.checkNotNullParameter(r3, "target");
        throw new IOException(this + " is read-only");
    }

    @Override // okio.FileSystem
    public void delete(@NotNull Path r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "path");
        throw new IOException(this + " is read-only");
    }

    @Override // okio.FileSystem
    @NotNull
    public List<Path> list(@NotNull Path r11) {
        Intrinsics.checkNotNullParameter(r11, "dir");
        String r0 = toRelativePath(r11);
        LinkedHashSet r1 = new LinkedHashSet();
        Iterator<Pair<FileSystem, Path>> r2 = getRoots().iterator();
        boolean r3 = false;
    L4:
        if (r2.hasNext() == false) goto L19;
        Pair<FileSystem, Path> r4 = r2.next();
        FileSystem r5 = r4.component1();
        Path r6 = r4.component2();
        List<Path> r7 = r5.list(r6.resolve(r0));     // Catch: IOException -> L18
        ArrayList r8 = new ArrayList();     // Catch: IOException -> L18
        Iterator<T> r9 = r7.iterator();     // Catch: IOException -> L18
    L8:
        if (r9.hasNext() == false) goto L12;
        Object r10 = r9.next();     // Catch: IOException -> L18
        if (Companion.access$keepPath(Companion, (Path) r10) == false) goto L8;
        r8.add(r10);     // Catch: IOException -> L18
        goto L8
    L12:
        ArrayList r12 = new ArrayList(r.w(r8, 10));     // Catch: IOException -> L18
        Iterator r13 = r8.iterator();     // Catch: IOException -> L18
    L14:
        if (r13.hasNext() == false) goto L16;
        r12.add(Companion.removeBase((Path) r13.next(), r6));     // Catch: IOException -> L18
        goto L14
    L16:
        r.A(r1, r12);     // Catch: IOException -> L18
        r3 = true;
        goto L4
    L19:
        if (r3 == false) goto L23;
        return r.U0(r1);
    L23:
        throw new FileNotFoundException("file not found: " + r11);
    }

    @Override // okio.FileSystem
    @Nullable
    public List<Path> listOrNull(@NotNull Path r10) {
        Intrinsics.checkNotNullParameter(r10, "dir");
        String r11 = toRelativePath(r10);
        LinkedHashSet r0 = new LinkedHashSet();
        Iterator<Pair<FileSystem, Path>> r1 = getRoots().iterator();
        boolean r2 = false;
    L3:
        ArrayList r4 = null;
        if (r1.hasNext() == false) goto L20;
        Pair<FileSystem, Path> r3 = r1.next();
        FileSystem r5 = r3.component1();
        Path r6 = r3.component2();
        List<Path> r7 = r5.listOrNull(r6.resolve(r11));
        if (r7 == null) goto L18;
        ArrayList r8 = new ArrayList();
        Iterator<T> r9 = r7.iterator();
    L9:
        if (r9.hasNext() == false) goto L13;
        Object r12 = r9.next();
        Companion r13 = Companion;
        if (Companion.access$keepPath(r13, (Path) r12) == false) goto L9;
        r8.add(r12);
        goto L9
    L13:
        ArrayList r14 = new ArrayList(r.w(r8, 10));
        Iterator r15 = r8.iterator();
    L15:
        if (r15.hasNext() == false) goto L17;
        Path r16 = (Path) r15.next();
        r14.add(Companion.removeBase(r16, r6));
        goto L15
    L17:
        r4 = r14;
    L18:
        if (r4 == null) goto L3;
        r.A(r0, r4);
        r2 = true;
        goto L3
    L20:
        if (r2 == true) goto L22;
        return null;
    L22:
        return r.U0(r0);
    }

    @Override // okio.FileSystem
    @Nullable
    public FileMetadata metadataOrNull(@NotNull Path r5) {
        Intrinsics.checkNotNullParameter(r5, "path");
        if (Companion.access$keepPath(Companion, r5) == true) goto L5;
        return null;
    L5:
        String r6 = toRelativePath(r5);
        Iterator<Pair<FileSystem, Path>> r0 = getRoots().iterator();
    L7:
        if (r0.hasNext() == false) goto L12;
        Pair<FileSystem, Path> r2 = r0.next();
        FileMetadata r3 = r2.component1().metadataOrNull(r2.component2().resolve(r6));
        if (r3 == null) goto L7;
        return r3;
    L12:
        return null;
    }

    @Override // okio.FileSystem
    @NotNull
    public FileHandle openReadOnly(@NotNull Path r6) {
        Intrinsics.checkNotNullParameter(r6, "file");
        if (Companion.access$keepPath(Companion, r6) == false) goto L14;
        String r0 = toRelativePath(r6);
        Iterator<Pair<FileSystem, Path>> r2 = getRoots().iterator();
    L6:
        if (r2.hasNext() == false) goto L12;
        Pair<FileSystem, Path> r3 = r2.next();
        return r3.component1().openReadOnly(r3.component2().resolve(r0));
    L12:
        throw new FileNotFoundException("file not found: " + r6);
    L14:
        throw new FileNotFoundException("file not found: " + r6);
    }

    @Override // okio.FileSystem
    @NotNull
    public FileHandle openReadWrite(@NotNull Path r1, boolean r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r1, "file");
        throw new IOException("resources are not writable");
    }

    @Override // okio.FileSystem
    @NotNull
    public Sink sink(@NotNull Path r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "file");
        throw new IOException(this + " is read-only");
    }

    @Override // okio.FileSystem
    @NotNull
    public Source source(@NotNull Path r6) {
        Intrinsics.checkNotNullParameter(r6, "file");
        if (Companion.access$keepPath(Companion, r6) == false) goto L14;
        String r0 = toRelativePath(r6);
        Iterator<Pair<FileSystem, Path>> r2 = getRoots().iterator();
    L6:
        if (r2.hasNext() == false) goto L12;
        Pair<FileSystem, Path> r3 = r2.next();
        return r3.component1().source(r3.component2().resolve(r0));
    L12:
        throw new FileNotFoundException("file not found: " + r6);
    L14:
        throw new FileNotFoundException("file not found: " + r6);
    }
}
