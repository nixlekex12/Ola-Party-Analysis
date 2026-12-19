package kotlin.io;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
class FilesKt__FileReadWriteKt extends h {
    public FilesKt__FileReadWriteKt() {
    }

    public static final void c(@NotNull File r2, @NotNull byte[] r3) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        Intrinsics.checkNotNullParameter(r3, "array");
        FileOutputStream r0 = new FileOutputStream(r2, true);
        r0.write(r3);     // Catch: Throwable -> L6
        Unit r4 = Unit.a;     // Catch: Throwable -> L6
        b.a(r0, null);
        return;
    L6:
        th = move-exception;
        throw th;     // Catch: Throwable -> L8
    L8:
        th = move-exception;
        b.a(r0, th);
        throw th;
    }

    public static void d(@NotNull File r1, @NotNull String r2, @NotNull Charset r3) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Intrinsics.checkNotNullParameter(r2, "text");
        Intrinsics.checkNotNullParameter(r3, "charset");
        byte[] r4 = r2.getBytes(r3);
        Intrinsics.checkNotNullExpressionValue(r4, "this as java.lang.String).getBytes(charset)");
        c(r1, r4);
    }

    public static /* synthetic */ void e(File r0, String r1, Charset r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = kotlin.text.b.b;
    L5:
        g.d(r0, r1, r2);
    }

    public static final void f(@NotNull File r3, @NotNull Charset r4, @NotNull Function1<? super String, Unit> r5) {
        Intrinsics.checkNotNullParameter(r3, "<this>");
        Intrinsics.checkNotNullParameter(r4, "charset");
        Intrinsics.checkNotNullParameter(r5, "action");
        TextStreamsKt.c(new BufferedReader(new InputStreamReader(new FileInputStream(r3), r4)), r5);
    }

    @NotNull
    public static byte[] g(@NotNull File r10) {
        Intrinsics.checkNotNullParameter(r10, "<this>");
        FileInputStream r0 = new FileInputStream(r10);
        long r1 = r10.length();     // Catch: Throwable -> L27
        if (r1 > 2147483647L) goto L26;
        int r2 = (int) r1;
        byte[] r3 = new byte[r2];     // Catch: Throwable -> L27
        int r4 = r2;
        int r6 = 0;
    L8:
        if (r4 <= 0) goto L13;
        int r7 = r0.read(r3, r6, r4);     // Catch: Throwable -> L27
        if (r7 < 0) goto L13;
        r4 = r4 - r7;
        r6 = r6 + r7;
    L13:
        if (r4 <= 0) goto L15;
        r3 = Arrays.copyOf(r3, r6);     // Catch: Throwable -> L27
        Intrinsics.checkNotNullExpressionValue(r3, "copyOf(this, newSize)");     // Catch: Throwable -> L27
    L21:
        b.a(r0, null);
        return r3;
    L15:
        int r5 = r0.read();     // Catch: Throwable -> L27
        if (r5 == (-1)) goto L21;
        d r8 = new d(8193);     // Catch: Throwable -> L27
        r8.write(r5);     // Catch: Throwable -> L27
        a.b(r0, r8, 0, 2, null);     // Catch: Throwable -> L27
        int r9 = r8.size() + r2;     // Catch: Throwable -> L27
        if (r9 < 0) goto L24;
        byte[] r11 = r8.a();     // Catch: Throwable -> L27
        byte[] r12 = Arrays.copyOf(r3, r9);     // Catch: Throwable -> L27
        Intrinsics.checkNotNullExpressionValue(r12, "copyOf(this, newSize)");     // Catch: Throwable -> L27
        r3 = kotlin.collections.j.g(r11, r12, r2, 0, r8.size());     // Catch: Throwable -> L27
        goto L21
    L24:
        throw new OutOfMemoryError("File " + r10 + " is too big to fit in memory.");     // Catch: Throwable -> L27
    L26:
        throw new OutOfMemoryError("File " + r10 + " is too big (" + r1 + " bytes) to fit in memory.");     // Catch: Throwable -> L27
    L27:
        th = move-exception;
        throw th;     // Catch: Throwable -> L29
    L29:
        th = move-exception;
        b.a(r0, th);
        throw th;
    }

    @NotNull
    public static final List<String> h(@NotNull File r2, @NotNull Charset r3) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        Intrinsics.checkNotNullParameter(r3, "charset");
        final ArrayList r0 = new ArrayList();
        f(r2, r3, new FilesKt__FileReadWriteKt$readLines$1(r0));
        return r0;
    }

    public static /* synthetic */ List i(File r0, Charset r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L6;
        r1 = kotlin.text.b.b;
    L6:
        return h(r0, r1);
    }

    @NotNull
    public static String j(@NotNull File r2, @NotNull Charset r3) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        Intrinsics.checkNotNullParameter(r3, "charset");
        InputStreamReader r0 = new InputStreamReader(new FileInputStream(r2), r3);
        String r4 = TextStreamsKt.f(r0);     // Catch: Throwable -> L6
        b.a(r0, null);
        return r4;
    L6:
        th = move-exception;
        throw th;     // Catch: Throwable -> L8
    L8:
        th = move-exception;
        b.a(r0, th);
        throw th;
    }

    public static /* synthetic */ String k(File r0, Charset r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L6;
        r1 = kotlin.text.b.b;
    L6:
        return g.j(r0, r1);
    }

    public static final void l(@NotNull File r1, @NotNull byte[] r2) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Intrinsics.checkNotNullParameter(r2, "array");
        FileOutputStream r0 = new FileOutputStream(r1);
        r0.write(r2);     // Catch: Throwable -> L6
        Unit r3 = Unit.a;     // Catch: Throwable -> L6
        b.a(r0, null);
        return;
    L6:
        th = move-exception;
        throw th;     // Catch: Throwable -> L8
    L8:
        th = move-exception;
        b.a(r0, th);
        throw th;
    }

    public static void m(@NotNull File r1, @NotNull String r2, @NotNull Charset r3) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Intrinsics.checkNotNullParameter(r2, "text");
        Intrinsics.checkNotNullParameter(r3, "charset");
        byte[] r4 = r2.getBytes(r3);
        Intrinsics.checkNotNullExpressionValue(r4, "this as java.lang.String).getBytes(charset)");
        l(r1, r4);
    }

    public static /* synthetic */ void n(File r0, String r1, Charset r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = kotlin.text.b.b;
    L5:
        g.m(r0, r1, r2);
    }
}
