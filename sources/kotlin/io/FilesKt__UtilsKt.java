package kotlin.io;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okio.Segment;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
class FilesKt__UtilsKt extends i {
    public FilesKt__UtilsKt() {
    }

    private static final e A(e r2) {
        return new e(r2.a(), z(r2.b()));
    }

    @NotNull
    public static final String B(@NotNull File r3, @NotNull File r4) {
        Intrinsics.checkNotNullParameter(r3, "<this>");
        Intrinsics.checkNotNullParameter(r4, "base");
        String r0 = C(r3, r4);
        if (r0 == null) goto L6;
        return r0;
    L6:
        throw new IllegalArgumentException("this and base files have different roots: " + r3 + " and " + r4 + '.');
    }

    private static final String C(File r17, File r18) {
        e r0 = A(h.b(r17));
        e r1 = A(h.b(r18));
        if (Intrinsics.c(r0.a(), r1.a()) == true) goto L5;
        return null;
    L5:
        int r2 = r1.c();
        int r4 = r0.c();
        int r5 = 0;
        int r6 = Math.min(r4, r2);
    L6:
        if (r5 >= r6) goto L10;
        if (Intrinsics.c(r0.b().get(r5), r1.b().get(r5)) == false) goto L10;
        r5 = r5 + 1;
    L10:
        StringBuilder r7 = new StringBuilder();
        int r8 = r2 - 1;
        if (r5 <= r8) goto L13;
    L20:
        if (r5 >= r4) goto L25;
        if (r5 >= r2) goto L23;
        r7.append(File.separatorChar);
    L23:
        List r9 = r.a0(r0.b(), r5);
        String r10 = File.separator;
        Intrinsics.checkNotNullExpressionValue(r10, "separator");
        r.p0(r9, r7, r10, null, null, 0, null, null, 124, null);
    L25:
        return r7.toString();
    L13:
        if (Intrinsics.c(r1.b().get(r8).getName(), "..") == true) goto L14;
        r7.append("..");
        if (r8 == r5) goto L18;
        r7.append(File.separatorChar);
    L18:
        if (r8 == r5) goto L20;
        r8 = r8 - 1;
        goto L13
    L14:
        return null;
    }

    public static final boolean s(@NotNull File r11, @NotNull File r12, boolean r13, @NotNull final Function2<? super File, ? super IOException, ? extends OnErrorAction> r14) {
        Intrinsics.checkNotNullParameter(r11, "<this>");
        Intrinsics.checkNotNullParameter(r12, "target");
        Intrinsics.checkNotNullParameter(r14, "onError");
        if (r11.exists() == false) goto L5;
        Iterator<File> r0 = i.r(r11).h(new FilesKt__UtilsKt$copyRecursively$2(r14)).iterator();     // Catch: TerminateException -> L47
    L10:
        if (r0.hasNext() == false) goto L46;
        File r3 = r0.next();     // Catch: TerminateException -> L47
        if (r3.exists() == false) goto L15;
        File r5 = new File(r12, B(r3, r11));     // Catch: TerminateException -> L47
        if (r5.exists() == false) goto L39;
        if (r3.isDirectory() == true) goto L22;
    L23:
        if (r13 == true) goto L26;
    L24:
        boolean r4 = true;
    L34:
        if (r4 == false) goto L39;
        if (r14.invoke(r5, new FileAlreadyExistsException(r3, r5, "The destination file already exists.")) != OnErrorAction.TERMINATE) goto L10;
        return false;
    L26:
        if (r5.isDirectory() == false) goto L31;
        if (g.w(r5) == false) goto L24;
    L33:
        r4 = false;
        goto L34
    L31:
        if (r5.delete() == true) goto L33;
    L22:
        if (r5.isDirectory() == false) goto L23;
    L39:
        if (r3.isDirectory() == true) goto L40;
        if (g.v(r3, r5, r13, 0, 4, null).length() == r3.length()) goto L10;
        if (r14.invoke(r3, new IOException("Source file wasn't copied completely, length of destination file differs.")) != OnErrorAction.TERMINATE) goto L10;
        return false;
    L40:
        r5.mkdirs();     // Catch: TerminateException -> L47
        goto L10
    L15:
        if (r14.invoke(r3, new NoSuchFileException(r3, null, "The source file doesn't exist.", 2, null)) != OnErrorAction.TERMINATE) goto L10;
        return false;
    L46:
        return true;
    L47:
        return false;
    L5:
        if (r14.invoke(r11, new NoSuchFileException(r11, null, "The source file doesn't exist.", 2, null)) != OnErrorAction.TERMINATE) goto L69;
        return false;
    L69:
        return true;
    }

    public static /* synthetic */ boolean t(File r0, File r1, boolean r2, Function2 r3, int r4, Object r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = false;
    L6:
        if ((r4 & 4) == 0) goto L9;
        r3 = FilesKt__UtilsKt$copyRecursively$1.INSTANCE;
    L9:
        return s(r0, r1, r2, r3);
    }

    @NotNull
    public static final File u(@NotNull File r6, @NotNull File r7, boolean r8, int r9) {
        Intrinsics.checkNotNullParameter(r6, "<this>");
        Intrinsics.checkNotNullParameter(r7, "target");
        if (r6.exists() == false) goto L42;
        if (r7.exists() == false) goto L15;
        if (r8 == false) goto L13;
        if (r7.delete() == true) goto L15;
        throw new FileAlreadyExistsException(r6, r7, "Tried to overwrite the destination, but failed to delete it.");
    L13:
        throw new FileAlreadyExistsException(r6, r7, "The destination file already exists.");
    L15:
        if (r6.isDirectory() == true) goto L17;
        File r10 = r7.getParentFile();
        if (r10 == null) goto L24;
        r10.mkdirs();
    L24:
        FileInputStream r11 = new FileInputStream(r6);
        FileOutputStream r12 = new FileOutputStream(r7);     // Catch: Throwable -> L36
        a.a(r11, r12, r9);     // Catch: Throwable -> L31
    L28:
        b.a(r12, null);     // Catch: Throwable -> L36
        b.a(r11, null);
    L30:
        return r7;
    L31:
        th = move-exception;
        throw th;     // Catch: Throwable -> L33
    L33:
        th = move-exception;
        b.a(r12, th);     // Catch: Throwable -> L36
        throw th;     // Catch: Throwable -> L36
    L36:
        th = move-exception;
        throw th;     // Catch: Throwable -> L38
    L38:
        th = move-exception;
        b.a(r11, th);
        throw th;
    L17:
        if (r7.mkdirs() == true) goto L30;
        throw new FileSystemException(r6, r7, "Failed to create target directory.");
    L42:
        throw new NoSuchFileException(r6, null, "The source file doesn't exist.", 2, null);
    }

    public static /* synthetic */ File v(File r0, File r1, boolean r2, int r3, int r4, Object r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = false;
    L6:
        if ((r4 & 4) == 0) goto L9;
        r3 = Segment.SIZE;
    L9:
        return u(r0, r1, r2, r3);
    }

    public static boolean w(@NotNull File r4) {
        Intrinsics.checkNotNullParameter(r4, "<this>");
        Iterator<File> r5 = i.q(r4).iterator();
    L3:
        boolean r1 = true;
    L5:
        if (r5.hasNext() == false) goto L13;
        File r2 = r5.next();
        if (r2.delete() == true) goto L10;
        if (r2.exists() == false) goto L10;
    L12:
        r1 = false;
    L10:
        if (r1 == false) goto L12;
    L13:
        return r1;
    }

    @NotNull
    public static String x(@NotNull File r2) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        String r3 = r2.getName();
        Intrinsics.checkNotNullExpressionValue(r3, "name");
        return kotlin.text.h.V0(r3, '.', "");
    }

    @NotNull
    public static String y(@NotNull File r3) {
        Intrinsics.checkNotNullParameter(r3, "<this>");
        String r4 = r3.getName();
        Intrinsics.checkNotNullExpressionValue(r4, "name");
        return kotlin.text.h.e1(r4, ".", null, 2, null);
    }

    private static final List<File> z(List<? extends File> r4) {
        ArrayList r0 = new ArrayList(r4.size());
        Iterator<? extends File> r5 = r4.iterator();
    L4:
        if (r5.hasNext() == false) goto L15;
        File r1 = r5.next();
        String r2 = r1.getName();
        if (Intrinsics.c(r2, ".") == true) goto L4;
        if (Intrinsics.c(r2, "..") == false) goto L14;
        if (r0.isEmpty() == true) goto L14;
        if (Intrinsics.c(((File) r.t0(r0)).getName(), "..") == true) goto L14;
        r0.remove(r0.size() - 1);
    L14:
        r0.add(r1);
        goto L4
    L15:
        return r0;
    }
}
