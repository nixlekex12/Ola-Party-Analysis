package com.hiyo.kmm.feedback.internal.bridge;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.util.zip.ZipInputStream;
import java.util.zip.ZipOutputStream;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.j;
import kotlin.collections.r;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class c {

    @NotNull
    public static final c a = null;

    @Nullable
    private static File b;

    static {
        a = new c();
    }

    private c() {
    }

    @NotNull
    public final d a(@NotNull File r11) {
        Intrinsics.checkNotNullParameter(r11, "<this>");
        String r2 = r11.getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(r2, "absolutePath");
        boolean r3 = r11.exists();
        long r4 = r11.length();
        boolean r6 = r11.isDirectory();
        String r7 = r11.getName();
        Intrinsics.checkNotNullExpressionValue(r7, "name");
        return new d(r2, r3, r4, r6, r7, r11.lastModified());
    }

    public final void b(@NotNull String r5, @NotNull String r6, @NotNull Function1<? super String, Boolean> r7) {
        Intrinsics.checkNotNullParameter(r5, "inputFile");
        Intrinsics.checkNotNullParameter(r6, "outputFile");
        Intrinsics.checkNotNullParameter(r7, "filter");
        byte[] r1 = new byte[Segment.SIZE];
        OutputStream r3 = new FileOutputStream(r6);
        if ((r3 instanceof BufferedOutputStream) == false) goto L5;
        BufferedOutputStream r4 = (BufferedOutputStream) r3;
    L6:
        ZipOutputStream r2 = new ZipOutputStream(r4);
        InputStream r8 = new FileInputStream(r5);     // Catch: Throwable -> L35
        if ((r8 instanceof BufferedInputStream) == false) goto L10;
        BufferedInputStream r9 = (BufferedInputStream) r8;     // Catch: Throwable -> L35
    L11:
        ZipInputStream r10 = new ZipInputStream(r9);     // Catch: Throwable -> L35
    L40:
        ZipEntry r11 = r10.getNextEntry();     // Catch: Throwable -> L30
        if (r11 == null) goto L25;
        String r0 = r11.getName();     // Catch: Throwable -> L30
        if (r0 != null) goto L17;
        r0 = "";
    L19:
        if (r7.invoke(r0).booleanValue() == false) goto L40;
        r2.putNextEntry(r11);     // Catch: Throwable -> L30
    L21:
        int r12 = r10.read(r1);     // Catch: Throwable -> L30
        if (r12 <= 0) goto L24;
        r2.write(r1, 0, r12);     // Catch: Throwable -> L30
        goto L21
    L24:
        r2.closeEntry();     // Catch: Throwable -> L30
        goto L40
    L17:
        Intrinsics.checkNotNullExpressionValue(r0, "entry.name ?: \"\"");     // Catch: Throwable -> L30
        goto L19
    L25:
        r10.closeEntry();     // Catch: Throwable -> L30
        Unit r13 = Unit.a;     // Catch: Throwable -> L30
    L27:
        kotlin.io.b.a(r10, null);     // Catch: Throwable -> L35
        kotlin.io.b.a(r2, null);
        return;
    L30:
        th = move-exception;
        throw th;     // Catch: Throwable -> L32
    L32:
        th = move-exception;
        kotlin.io.b.a(r10, th);     // Catch: Throwable -> L35
        throw th;     // Catch: Throwable -> L35
    L10:
        r9 = new BufferedInputStream(r8, Segment.SIZE);     // Catch: Throwable -> L35
    L35:
        th = move-exception;
        throw th;     // Catch: Throwable -> L37
    L37:
        th = move-exception;
        kotlin.io.b.a(r2, th);
        throw th;
    L5:
        r4 = new BufferedOutputStream(r3, Segment.SIZE);
        goto L6
    }

    public final synchronized void c(@NotNull String r2) {
        monitor-enter(this);
        Intrinsics.checkNotNullParameter(r2, "filePath");     // Catch: Throwable -> L13
        if (r2.length() != 0) goto L6;
        boolean r0 = true;
    L7:
        if (r0 == false) goto L10;
        monitor-exit(this);
        return;
    L10:
        kotlin.io.g.w(new File(r2));     // Catch: Throwable -> L13
        monitor-exit(this);
        return;
    L6:
        r0 = false;
    L13:
        th = move-exception;
        throw th;
    }

    @NotNull
    public final d d(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "filePath");
        return a(new File(r2));
    }

    @NotNull
    public final List<i> e(@NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, "filePath");
        Enumeration<? extends ZipEntry> r6 = new ZipFile(r5).entries();
        if (r6 == null) goto L15;
        ArrayList r7 = Collections.list(r6);
        Intrinsics.checkNotNullExpressionValue(r7, "list(this)");
        if (r7 == null) goto L15;
        ArrayList r0 = new ArrayList(r.w(r7, 10));
        Iterator r8 = r7.iterator();
    L8:
        if (r8.hasNext() == false) goto L19;
        String r1 = ((ZipEntry) r8.next()).getName();
        if (r1 != null) goto L12;
        r1 = "";
    L13:
        r0.add(new i(r1));
        goto L8
    L12:
        Intrinsics.checkNotNullExpressionValue(r1, "it.name ?: \"\"");
        goto L13
    L19:
        return r0;
    L15:
        return r.m();
    }

    public final void f(@NotNull String r3, @NotNull Function1<? super d, Unit> r4) {
        Intrinsics.checkNotNullParameter(r3, "dirPath");
        Intrinsics.checkNotNullParameter(r4, "callback");
        File r0 = new File(r3);
        if (r0.exists() == true) goto L5;
        return;
    L5:
        if (r0.isDirectory() == false) goto L19;
        File[] r5 = r0.listFiles();
        if (r5 == null) goto L17;
        List r6 = j.E(r5);
        if (r6 == null) goto L18;
        Iterator r7 = r6.iterator();
    L13:
        if (r7.hasNext() == false) goto L20;
        File r1 = (File) r7.next();
        r4.invoke(a.a(r1));
        goto L13
    L20:
        return;
    L18:
        return;
    L17:
        return;
    }

    @NotNull
    public final String g(@NotNull String r3, boolean r4) {
        Intrinsics.checkNotNullParameter(r3, "dirName");
        File r0 = b;
        if (r0 != null) goto L5;
        r0 = com.hiyo.kmm.feedback.j.a.a().getCacheDir();
        b = r0;
    L5:
        File r1 = new File(r0, r3);
        if (r4 == false) goto L11;
        if (r1.exists() == false) goto L11;
        kotlin.io.g.w(r1);
    L11:
        if (r1.exists() == true) goto L13;
        r1.mkdirs();
    L13:
        String r5 = r1.getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(r5, "cacheDir.absolutePath");
        return r5;
    }

    @NotNull
    public final String h(@NotNull String r2, @NotNull String r3, boolean r4) {
        Intrinsics.checkNotNullParameter(r2, "dirPath");
        Intrinsics.checkNotNullParameter(r3, "fileName");
        File r0 = new File(r2, r3);
        if (r4 == false) goto L8;
        if (r0.exists() == false) goto L8;
        kotlin.io.g.w(r0);
    L8:
        if (r0.exists() == true) goto L10;
        r0.createNewFile();
    L10:
        String r5 = r0.getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(r5, "resultFile.absolutePath");
        return r5;
    }

    @NotNull
    public final synchronized String i(@NotNull String r3) {
        monitor-enter(this);
        Intrinsics.checkNotNullParameter(r3, "filePath");     // Catch: Throwable -> L14
        if (r3.length() != 0) goto L6;
        boolean r0 = true;
    L7:
        if (r0 == true) goto L9;
        String r4 = kotlin.io.g.k(new File(r3), null, 1, null);     // Catch: Throwable -> L14
        monitor-exit(this);
        return r4;
    L9:
        monitor-exit(this);
        return "";
    L6:
        r0 = false;
    L14:
        th = move-exception;
        throw th;
    }

    public final void j(@NotNull String r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r3, "filePath");
        Intrinsics.checkNotNullParameter(r4, "newFileName");
        if (r3.length() != 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L8;
        return;
    L8:
        File r1 = new File(r3);
        r1.renameTo(new File(r1.getParentFile(), r4));
        return;
    L5:
        r0 = false;
        goto L6
    }

    public final void k(@Nullable File r1) {
        b = r1;
    }

    public final synchronized boolean l(@NotNull String r4, @NotNull String r5) {
        monitor-enter(this);
        Intrinsics.checkNotNullParameter(r4, "filePath");     // Catch: Throwable -> L14
        Intrinsics.checkNotNullParameter(r5, "text");     // Catch: Throwable -> L14
        if (r4.length() != 0) goto L7;
        boolean r0 = true;
    L8:
        if (r0 == false) goto L11;
        monitor-exit(this);
        return false;
    L11:
        kotlin.io.g.n(new File(r4), r5, null, 2, null);     // Catch: Throwable -> L14
        monitor-exit(this);
        return true;
    L7:
        r0 = false;
    L14:
        th = move-exception;
        throw th;
    }

    public final void m(@NotNull List<String> r6, @NotNull String r7) {
        Intrinsics.checkNotNullParameter(r6, "inputFileList");
        Intrinsics.checkNotNullParameter(r7, "outputFile");
        byte[] r1 = new byte[Segment.SIZE];
        OutputStream r3 = new FileOutputStream(r7);
        if ((r3 instanceof BufferedOutputStream) == false) goto L5;
        BufferedOutputStream r4 = (BufferedOutputStream) r3;
    L6:
        ZipOutputStream r2 = new ZipOutputStream(r4);
        ArrayList r8 = new ArrayList(r.w(r6, 10));     // Catch: Throwable -> L29
        Iterator<T> r9 = r6.iterator();     // Catch: Throwable -> L29
    L9:
        if (r9.hasNext() == false) goto L11;
        r8.add(new File((String) r9.next()));     // Catch: Throwable -> L29
        goto L9
    L11:
        Iterator r10 = r8.iterator();     // Catch: Throwable -> L29
    L13:
        if (r10.hasNext() == false) goto L26;
        File r11 = (File) r10.next();     // Catch: Throwable -> L29
        r2.putNextEntry(new ZipEntry(r11.getName()));     // Catch: Throwable -> L29
        FileInputStream r5 = new FileInputStream(r11);     // Catch: Throwable -> L29
    L39:
        int r12 = r5.read(r1);     // Catch: Throwable -> L21
        if (r12 <= 0) goto L18;
        r2.write(r1, 0, r12);     // Catch: Throwable -> L21
        goto L39
    L18:
        Unit r13 = Unit.a;     // Catch: Throwable -> L21
        kotlin.io.b.a(r5, null);     // Catch: Throwable -> L29
        r2.closeEntry();     // Catch: Throwable -> L29
        goto L13
    L21:
        th = move-exception;
        throw th;     // Catch: Throwable -> L23
    L23:
        th = move-exception;
        kotlin.io.b.a(r5, th);     // Catch: Throwable -> L29
        throw th;     // Catch: Throwable -> L29
    L26:
        Unit r14 = Unit.a;     // Catch: Throwable -> L29
        kotlin.io.b.a(r2, null);
        return;
    L29:
        th = move-exception;
        throw th;     // Catch: Throwable -> L31
    L31:
        th = move-exception;
        kotlin.io.b.a(r2, th);
        throw th;
    L5:
        r4 = new BufferedOutputStream(r3, Segment.SIZE);
        goto L6
    }

    public final void n(@NotNull String r7, @NotNull String r8) {
        Intrinsics.checkNotNullParameter(r7, "inputFile");
        Intrinsics.checkNotNullParameter(r8, "outputDir");
        byte[] r1 = new byte[Segment.SIZE];
        InputStream r3 = new FileInputStream(r7);
        if ((r3 instanceof BufferedInputStream) == false) goto L5;
        BufferedInputStream r4 = (BufferedInputStream) r3;
    L6:
        ZipInputStream r2 = new ZipInputStream(r4);
    L38:
        ZipEntry r9 = r2.getNextEntry();     // Catch: Throwable -> L31
        if (r9 == null) goto L28;
        File r5 = new File(r8, r9.getName());     // Catch: Throwable -> L31
        if (r9.isDirectory() == true) goto L11;
        OutputStream r10 = new FileOutputStream(r5);     // Catch: Throwable -> L31
        if ((r10 instanceof BufferedOutputStream) == false) goto L16;
        BufferedOutputStream r11 = (BufferedOutputStream) r10;     // Catch: Throwable -> L31
    L36:
        int r6 = r2.read(r1);     // Catch: Throwable -> L23
        if (r6 <= 0) goto L20;
        r11.write(r1, 0, r6);     // Catch: Throwable -> L23
        goto L36
    L20:
        Unit r12 = Unit.a;     // Catch: Throwable -> L23
        kotlin.io.b.a(r11, null);     // Catch: Throwable -> L31
        goto L38
    L23:
        th = move-exception;
        throw th;     // Catch: Throwable -> L25
    L25:
        th = move-exception;
        kotlin.io.b.a(r11, th);     // Catch: Throwable -> L31
        throw th;     // Catch: Throwable -> L31
    L16:
        r11 = new BufferedOutputStream(r10, Segment.SIZE);     // Catch: Throwable -> L31
        goto L36
    L11:
        r5.mkdirs();     // Catch: Throwable -> L31
        goto L38
    L28:
        r2.closeEntry();     // Catch: Throwable -> L31
        Unit r13 = Unit.a;     // Catch: Throwable -> L31
        kotlin.io.b.a(r2, null);
        return;
    L31:
        th = move-exception;
        throw th;     // Catch: Throwable -> L33
    L33:
        th = move-exception;
        kotlin.io.b.a(r2, th);
        throw th;
    L5:
        r4 = new BufferedInputStream(r3, Segment.SIZE);
        goto L6
    }
}
