package com.vungle.ads.internal.util;

import androidx.annotation.VisibleForTesting;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class UnzipUtility {

    @NotNull
    public static final UnzipUtility INSTANCE = null;
    private static final String TAG = null;

    @Metadata
    public static final class ZipSecurityException extends IOException {
        public ZipSecurityException(@Nullable String r1) {
            super(r1);
        }
    }

    @Metadata
    public interface a {
        boolean matches(@Nullable String r1);
    }

    static {
        INSTANCE = new UnzipUtility();
        TAG = UnzipUtility.class.getCanonicalName();
    }

    private UnzipUtility() {
    }

    public static /* synthetic */ List unzip$default(UnzipUtility r0, String r1, String r2, a r3, int r4, Object r5) throws IOException {
        if ((r4 & 4) == 0) goto L6;
        r3 = null;
    L6:
        return r0.unzip(r1, r2, r3);
    }

    private final String validateFilename(String r4, String r5) throws IOException {
        String r6 = new File(r4).getCanonicalPath();
        String r7 = new File(r5).getCanonicalPath();
        Intrinsics.checkNotNullExpressionValue(r6, "canonicalPath");
        Intrinsics.checkNotNullExpressionValue(r7, "canonicalID");
        if (kotlin.text.h.P(r6, r7, false, 2, null) == false) goto L5;
        return r6;
    L5:
        o.a r8 = o.Companion;
        String r0 = TAG;
        Intrinsics.checkNotNullExpressionValue(r0, "TAG");
        r8.e(r0, "File is outside extraction target directory.");
        throw new ZipSecurityException("File is outside extraction target directory.");
    }

    @VisibleForTesting
    public final void extractFile(@NotNull InputStream r6, @Nullable String r7) throws IOException {
        Intrinsics.checkNotNullParameter(r6, "zipIn");
        File r0 = new File(r7);
        i.delete(r0);
        File r1 = r0.getParentFile();
        if (r1 == null) goto L30;
        if (r1.exists() == true) goto L30;
        r1.mkdirs();
    L30:
        FileOutputStream r2 = new FileOutputStream(r7);     // Catch: Throwable -> L22
        BufferedOutputStream r8 = new BufferedOutputStream(r2);     // Catch: Throwable -> L20
        byte[] r3 = new byte[4096];     // Catch: Throwable -> L18
    L12:
        int r4 = r6.read(r3);     // Catch: Throwable -> L18
        if (r4 == (-1)) goto L16;
        r8.write(r3, 0, r4);     // Catch: Throwable -> L18
        goto L12
    L16:
        i r5 = i.INSTANCE;
        r5.closeQuietly(r6);
        r5.closeQuietly(r8);
        r5.closeQuietly(r2);
        return;
    L18:
        Throwable th = th;
    L24:
        i r9 = i.INSTANCE;
        r9.closeQuietly(r6);
        r9.closeQuietly(r8);
        r9.closeQuietly(r2);
        throw th;
    L20:
        th = move-exception;
        th = th;
        r8 = null;
    L22:
        th = move-exception;
        r2 = null;
        th = th;
        r8 = null;
        goto L24
    }

    @JvmOverloads
    @NotNull
    public final List<File> unzip(@Nullable String r8, @NotNull String r9) throws IOException {
        Intrinsics.checkNotNullParameter(r9, "destDirectory");
        return unzip$default(this, r8, r9, null, 4, null);
    }

    @JvmOverloads
    @NotNull
    public final List<File> unzip(@Nullable String r6, @NotNull String r7, @Nullable a r8) throws IOException {
        Intrinsics.checkNotNullParameter(r7, "destDirectory");
        if (r6 != null) goto L5;
    L8:
        boolean r0 = true;
    L9:
        if (r0 == true) goto L43;
        File r1 = new File(r6);
        if (r1.exists() == false) goto L41;
        File r9 = new File(r7);
        if (r9.exists() == true) goto L15;
        r9.mkdirs();
    L15:
        ArrayList r2 = new ArrayList();
        ZipFile r3 = new ZipFile(r1);     // Catch: Throwable -> L35
        Enumeration<? extends ZipEntry> r10 = r3.entries();     // Catch: Throwable -> L33
    L18:
        if (r10.hasMoreElements() == false) goto L46;
        ZipEntry r4 = r10.nextElement();     // Catch: Throwable -> L33
        String r5 = r7 + File.separator + r4.getName();     // Catch: Throwable -> L33
        if (r8 == null) goto L24;
        if (r8.matches(r5) == false) goto L18;
    L24:
        validateFilename(r5, r7);     // Catch: Throwable -> L33
        if (r4.isDirectory() == true) goto L26;
        InputStream r11 = r3.getInputStream(r4);     // Catch: Throwable -> L33
        Intrinsics.checkNotNullExpressionValue(r11, "zipFile.getInputStream(entry)");     // Catch: Throwable -> L33
        extractFile(r11, r5);     // Catch: Throwable -> L33
        r2.add(new File(r5));     // Catch: Throwable -> L33
        goto L18
    L26:
        File r12 = new File(r5);     // Catch: Throwable -> L33
        if (r12.exists() == true) goto L18;
        r12.mkdirs();     // Catch: Throwable -> L33
        goto L18
    L46:
        r3.close();     // Catch: IOException -> L44
    L32:
        return r2;
    L33:
        Throwable th = th;
    L37:
        if (r3 != null) goto L50;
    L39:
        throw th;
    L50:
        r3.close();     // Catch: IOException -> L45
    L35:
        th = move-exception;
        r3 = null;
        th = th;
        goto L37
    L41:
        throw new IOException("File does not exist");
    L43:
        throw new IOException("Path is empty");
    L5:
        if (r6.length() == 0) goto L8;
        r0 = false;
        goto L9
    }
}
