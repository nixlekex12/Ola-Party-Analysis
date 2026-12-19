package kotlin.io.path;

import java.nio.file.DirectoryStream;
import java.nio.file.FileSystemException;
import java.nio.file.FileVisitResult;
import java.nio.file.LinkOption;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.nio.file.SecureDirectoryStream;
import java.nio.file.attribute.BasicFileAttributeView;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.SinceKotlin;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
class o0 extends c0 {

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a = null;
        public static final /* synthetic */ int[] b = null;

        static {
            int[] r0 = new int[CopyActionResult.values().length];
            r0[CopyActionResult.CONTINUE.ordinal()] = 1;     // Catch: NoSuchFieldError -> L12
        L17:
            r0[CopyActionResult.TERMINATE.ordinal()] = 2;     // Catch: NoSuchFieldError -> L13
        L23:
            r0[CopyActionResult.SKIP_SUBTREE.ordinal()] = 3;     // Catch: NoSuchFieldError -> L14
        L7:
            a = r0;
            int[] r1 = new int[OnErrorResult.values().length];
            r1[OnErrorResult.TERMINATE.ordinal()] = 1;     // Catch: NoSuchFieldError -> L15
        L19:
            r1[OnErrorResult.SKIP_SUBTREE.ordinal()] = 2;     // Catch: NoSuchFieldError -> L16
        L10:
            b = r1;
        }
    }

    public o0() {
    }

    public static final /* synthetic */ FileVisitResult a(kotlin.jvm.functions.n r0, Path r1, Path r2, kotlin.jvm.functions.n r3, Path r4, BasicFileAttributes r5) {
        return c(r0, r1, r2, r3, r4, r5);
    }

    public static final /* synthetic */ FileVisitResult b(kotlin.jvm.functions.n r0, Path r1, Path r2, Path r3, Exception r4) {
        return e(r0, r1, r2, r3, r4);
    }

    private static final FileVisitResult c(kotlin.jvm.functions.n<? super kotlin.io.path.a, ? super Path, ? super Path, ? extends CopyActionResult> r1, Path r2, Path r3, kotlin.jvm.functions.n<? super Path, ? super Path, ? super Exception, ? extends OnErrorResult> r4, Path r5, BasicFileAttributes r6) {
        return m(r1.invoke(d.a, r5, d(r2, r3, r5)));
    L4:
        e = move-exception;
        return e(r4, r2, r3, r5, e);
    }

    private static final Path d(Path r0, Path r1, Path r2) {
        Path r3 = d0.a(r1, p0.o(r2, r0).toString());
        Intrinsics.checkNotNullExpressionValue(r3, "target.resolve(relativePath.pathString)");
        return r3;
    }

    private static final FileVisitResult e(kotlin.jvm.functions.n<? super Path, ? super Path, ? super Exception, ? extends OnErrorResult> r0, Path r1, Path r2, Path r3, Exception r4) {
        return n(r0.invoke(r3, d(r1, r2, r3), r4));
    }

    @SinceKotlin
    @ExperimentalPathApi
    public static final void f(@NotNull Path r2) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        List<Exception> r3 = g(r2);
        if ((!r3.isEmpty()) == false) goto L9;
        FileSystemException r0 = new FileSystemException("Failed to delete one or more files. See suppressed exceptions for details.");
        Iterator<T> r4 = r3.iterator();
    L6:
        if (r4.hasNext() == false) goto L8;
        kotlin.e.a(r0, (Exception) r4.next());
        goto L6
    L8:
        throw r0;
    }

    private static final List<Exception> g(Path r7) {
        boolean r1 = false;
        boolean r2 = true;
        l r0 = new l(0, 1, null);
        Path r4 = k.a(r7);
        if (r4 != null) goto L23;
    L19:
        if (r2 == false) goto L22;
        k(r7, r0);
    L22:
        return r0.d();
    L23:
        DirectoryStream r5 = f0.a(r4);     // Catch: Throwable -> L6
    L7:
        if (r5 == null) goto L19;
    L14:
        th = move-exception;
        throw th;     // Catch: Throwable -> L16
    L16:
        th = move-exception;
        kotlin.io.b.a(r5, th);
        throw th;
    L9:
        if ((r5 instanceof SecureDirectoryStream) == false) goto L11;
        r0.f(r4);     // Catch: Throwable -> L14
        Path r6 = j.a(r7);     // Catch: Throwable -> L14
        Intrinsics.checkNotNullExpressionValue(r6, "this.fileName");     // Catch: Throwable -> L14
        i((SecureDirectoryStream) r5, r6, r0);     // Catch: Throwable -> L14
    L12:
        Unit r3 = Unit.a;     // Catch: Throwable -> L14
        kotlin.io.b.a(r5, null);
        r2 = r1;
        goto L19
    L11:
        r1 = true;
    L6:
        r5 = null;
        goto L7
    }

    private static final void h(SecureDirectoryStream<Path> r4, Path r5, l r6) {
        SecureDirectoryStream r7 = m0.a(r4, r5, new LinkOption[]{LinkOption.NOFOLLOW_LINKS});     // Catch: Exception -> L5 NoSuchFileException -> L7
    L8:
        if (r7 == null) goto L30;
        Iterator r8 = n0.a(r7);     // Catch: Throwable -> L16
    L11:
        if (r8.hasNext() == false) goto L13;
        Path r0 = j.a((Path) r8.next());     // Catch: Throwable -> L16
        Intrinsics.checkNotNullExpressionValue(r0, "entry.fileName");     // Catch: Throwable -> L16
        i(r7, r0, r6);     // Catch: Throwable -> L16
        goto L11
    L13:
        Unit r9 = Unit.a;     // Catch: Throwable -> L16
        kotlin.io.b.a(r7, null);     // Catch: Exception -> L5
        return;
    L16:
        th = move-exception;
        throw th;     // Catch: Throwable -> L18
    L18:
        th = move-exception;
        kotlin.io.b.a(r7, th);     // Catch: Exception -> L5
        throw th;     // Catch: Exception -> L5
    L30:
        return;
    L5:
        e = move-exception;
        r6.a(e);
        return;
    L7:
        r7 = null;
        goto L8
    }

    private static final void i(SecureDirectoryStream<Path> r3, Path r4, l r5) {
        r5.b(r4);
    L11:
        e = move-exception;
        r5.a(e);
    L13:
        r5.c(r4);
        return;
    L18:
        if (l(r3, r4, new LinkOption[]{LinkOption.NOFOLLOW_LINKS}) == false) goto L9;
        int r0 = r5.e();     // Catch: Exception -> L11
        h(r3, r4, r5);     // Catch: Exception -> L11
        if (r0 != r5.e()) goto L13;
        g0.a(r3, r4);     // Catch: Exception -> L11 NoSuchFileException -> L15
    L8:
        Unit r6 = Unit.a;     // Catch: Exception -> L11 NoSuchFileException -> L15
        goto L13
    L9:
        h0.a(r3, r4);     // Catch: Exception -> L11 NoSuchFileException -> L15
        goto L8
    }

    private static final void j(Path r4, l r5) {
        DirectoryStream r6 = f0.a(r4);     // Catch: Exception -> L5 NoSuchFileException -> L7
    L8:
        if (r6 == null) goto L30;
        Iterator r1 = e0.a(r6);     // Catch: Throwable -> L16
    L11:
        if (r1.hasNext() == false) goto L13;
        Path r2 = (Path) r1.next();     // Catch: Throwable -> L16
        Intrinsics.checkNotNullExpressionValue(r2, "entry");     // Catch: Throwable -> L16
        k(r2, r5);     // Catch: Throwable -> L16
        goto L11
    L13:
        Unit r3 = Unit.a;     // Catch: Throwable -> L16
        kotlin.io.b.a(r6, null);     // Catch: Exception -> L5
        return;
    L16:
        th = move-exception;
        throw th;     // Catch: Throwable -> L18
    L18:
        th = move-exception;
        kotlin.io.b.a(r6, th);     // Catch: Exception -> L5
        throw th;     // Catch: Exception -> L5
    L30:
        return;
    L5:
        e = move-exception;
        r5.a(e);
        return;
    L7:
        r6 = null;
        goto L8
    }

    private static final void k(Path r4, l r5) {
    L10:
        e = move-exception;
        r5.a(e);
        return;
    L4:
        if (b.a(r4, (LinkOption[]) Arrays.copyOf(new LinkOption[]{LinkOption.NOFOLLOW_LINKS}, 1)) == false) goto L8;
        int r0 = r5.e();     // Catch: Exception -> L10
        j(r4, r5);     // Catch: Exception -> L10
        if (r0 != r5.e()) goto L13;
        i0.a(r4);     // Catch: Exception -> L10
    L13:
        return;
    L8:
        i0.a(r4);     // Catch: Exception -> L10
        goto L13
    }

    private static final boolean l(SecureDirectoryStream<Path> r2, Path r3, LinkOption... r4) {
        Boolean r5 = Boolean.valueOf(l0.a(k0.a((BasicFileAttributeView) j0.a(r2, r3, BasicFileAttributeView.class, (LinkOption[]) Arrays.copyOf(r4, r4.length)))));     // Catch: NoSuchFileException -> L4
    L5:
        if (r5 != null) goto L11;
        return false;
    L11:
        return r5.booleanValue();
    L4:
        r5 = null;
        goto L5
    }

    @ExperimentalPathApi
    private static final FileVisitResult m(CopyActionResult r1) {
        int r2 = a.a[r1.ordinal()];
        if (r2 == 1) goto L13;
        if (r2 == 2) goto L15;
        if (r2 != 3) goto L10;
        return FileVisitResult.SKIP_SUBTREE;
    L10:
        throw new NoWhenBranchMatchedException();
    L15:
        return FileVisitResult.TERMINATE;
    L13:
        return FileVisitResult.CONTINUE;
    }

    @ExperimentalPathApi
    private static final FileVisitResult n(OnErrorResult r1) {
        int r2 = a.b[r1.ordinal()];
        if (r2 == 1) goto L10;
        if (r2 != 2) goto L8;
        return FileVisitResult.SKIP_SUBTREE;
    L8:
        throw new NoWhenBranchMatchedException();
    L10:
        return FileVisitResult.TERMINATE;
    }
}
