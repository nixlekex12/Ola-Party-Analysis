package com.facebook.soloader;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import android.util.Log;
import dalvik.system.BaseDexClassLoader;
import java.io.DataOutput;
import java.io.File;
import java.io.FileDescriptor;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.TreeSet;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class q {

    @DoNotOptimize
    @TargetApi(14)
    public static class a {
        public static String a() {
            ClassLoader r0 = SoLoader.class.getClassLoader();
            if (r0 != null) goto L5;
        L14:
            return (String) BaseDexClassLoader.class.getMethod("getLdLibraryPath", new Class[0]).invoke((BaseDexClassLoader) r0, new Object[0]);
        L11:
            e = move-exception;
            throw new RuntimeException("Cannot call getLdLibraryPath", e);
        L5:
            if ((r0 instanceof BaseDexClassLoader) == true) goto L14;
            throw new IllegalStateException("ClassLoader " + r0.getClass().getName() + " should be of type BaseDexClassLoader");
        }
    }

    @DoNotOptimize
    @TargetApi(21)
    private static final class b {
        @DoNotOptimize
        public static void a(FileDescriptor r2, long r3) throws IOException {
            Os.posix_fallocate(r2, 0, r3);     // Catch: ErrnoException -> L5
            return;
        L5:
            e = move-exception;
            if (e.errno == OsConstants.EOPNOTSUPP) goto L15;
            int r4 = e.errno;
            if (r4 != OsConstants.ENOSYS) goto L11;
            return;
        L11:
            if (r4 != OsConstants.EINVAL) goto L14;
            return;
        L14:
            throw new IOException(e.toString(), e);
        }

        @DoNotOptimize
        public static String[] b() {
            String[] r0 = Build.SUPPORTED_ABIS;
            TreeSet r1 = new TreeSet();
            int r2 = 0;
        L17:
            e = move-exception;
            Log.e("SysUtil", String.format("Could not read /proc/self/exe. Falling back to default ABI list: %s. errno: %d Err msg: %s", new Object[]{Arrays.toString(r0), Integer.valueOf(e.errno), e.getMessage()}));
            return Build.SUPPORTED_ABIS;
        L4:
            if (c() == false) goto L7;
            r1.add(MinElf.ISA.AARCH64.toString());     // Catch: ErrnoException -> L17
            String r3 = MinElf.ISA.X86_64.toString();     // Catch: ErrnoException -> L17
        L6:
            r1.add(r3);     // Catch: ErrnoException -> L17
            ArrayList r4 = new ArrayList();
            int r5 = r0.length;
        L10:
            if (r2 >= r5) goto L16;
            String r6 = r0[r2];
            if (r1.contains(r6) == false) goto L14;
            r4.add(r6);
        L14:
            r2 = r2 + 1;
            goto L10
        L16:
            return (String[]) r4.toArray(new String[r4.size()]);
        L7:
            r1.add(MinElf.ISA.ARM.toString());     // Catch: ErrnoException -> L17
            r3 = MinElf.ISA.X86.toString();     // Catch: ErrnoException -> L17
            goto L6
        }

        @DoNotOptimize
        public static boolean c() throws ErrnoException {
            return Os.readlink("/proc/self/exe").contains("64");
        }
    }

    @DoNotOptimize
    @TargetApi(23)
    private static final class c {
        @DoNotOptimize
        public static String[] a() {
            String[] r0 = Build.SUPPORTED_ABIS;
            TreeSet r1 = new TreeSet();
            if (b() == false) goto L5;
            r1.add(MinElf.ISA.AARCH64.toString());
            MinElf.ISA r2 = MinElf.ISA.X86_64;
        L6:
            r1.add(r2.toString());
            ArrayList r3 = new ArrayList();
            int r4 = r0.length;
            int r5 = 0;
        L7:
            if (r5 >= r4) goto L13;
            String r6 = r0[r5];
            if (r1.contains(r6) == false) goto L11;
            r3.add(r6);
        L11:
            r5 = r5 + 1;
            goto L7
        L13:
            return (String[]) r3.toArray(new String[r3.size()]);
        L5:
            r1.add(MinElf.ISA.ARM.toString());
            r2 = MinElf.ISA.X86;
            goto L6
        }

        @DoNotOptimize
        public static boolean b() {
            return r.a();
        }

        private static boolean c(Context r5) throws IOException {
            ZipFile r6 = new ZipFile(new File(r5.getApplicationInfo().sourceDir));
            Enumeration<? extends ZipEntry> r0 = r6.entries();     // Catch: Throwable -> L19
        L4:
            boolean r2 = false;
            if (r0.hasMoreElements() == false) goto L17;
            ZipEntry r1 = r0.nextElement();     // Catch: Throwable -> L19
            if (r1 == null) goto L4;
            if (r1.getName().endsWith(".so") == false) goto L4;
            if (r1.getName().contains("/lib") == false) goto L4;
            if (r1.getMethod() != 0) goto L15;
            r2 = true;
        L15:
            r6.close();
            return r2;
        L17:
            r6.close();
            return false;
        L19:
            th = move-exception;
            r6.close();     // Catch: Throwable -> L22
        L24:
            throw th;
        L22:
            th = move-exception;
            th.addSuppressed(th);
            goto L24
        }

        public static boolean d(Context r1) {
            if (r1 != null) goto L4;
        L6:
            return false;
        L4:
            if ((r1.getApplicationInfo().flags & 268435456) != 0) goto L6;
            return true;
        }

        public static boolean e(Context r1, int r2) throws IOException {
            if (r2 != 2) goto L7;
            return c(r1);
        L7:
            return d(r1);
        }
    }

    static int a(DataOutput r4, InputStream r5, int r6, byte[] r7) throws IOException {
        int r1 = 0;
    L3:
        if (r1 >= r6) goto L7;
        int r2 = r5.read(r7, 0, Math.min(r7.length, r6 - r1));
        if (r2 == (-1)) goto L7;
        r4.write(r7, 0, r2);
        r1 = r1 + r2;
    L7:
        return r1;
    }

    public static void b(File r3) throws IOException {
        File r0 = r3.getParentFile();
        if (r0 == null) goto L10;
        if (r0.canWrite() == true) goto L10;
        if (r0.setWritable(true) == true) goto L10;
        Log.e("SysUtil", "Enable write permission failed: " + r0);
    L10:
        if (r3.delete() == false) goto L12;
        return;
    L12:
        if (r3.exists() == true) goto L15;
        return;
    L15:
        throw new IOException("Could not delete file " + r3);
    }

    public static void c(File r4) throws IOException {
        if (r4.isDirectory() == false) goto L10;
        File[] r0 = r4.listFiles();
        if (r0 != null) goto L7;
        return;
    L7:
        int r1 = r0.length;
        int r2 = 0;
    L8:
        if (r2 >= r1) goto L10;
        c(r0[r2]);
        r2 = r2 + 1;
    L10:
        b(r4);
    }

    public static void d(FileDescriptor r0, long r1) throws IOException {
        b.a(r0, r1);
    }

    public static int e(String[] r2, String r3) {
        int r0 = 0;
    L4:
        if (r0 >= r2.length) goto L11;
        String r1 = r2[r0];
        if (r1 == null) goto L10;
        if (r3.equals(r1) == false) goto L10;
        return r0;
    L10:
        r0 = r0 + 1;
        goto L4
    L11:
        return -1;
    }

    public static void f(File r3) throws IOException {
        if (r3.isDirectory() == false) goto L13;
        File[] r0 = r3.listFiles();
        if (r0 == null) goto L11;
        int r4 = 0;
    L8:
        if (r4 >= r0.length) goto L31;
        f(r0[r4]);
        r4 = r4 + 1;
        goto L8
    L31:
        return;
    L11:
        throw new IOException("cannot list directory " + r3);
    L13:
        if (r3.getPath().endsWith("_lock") == true) goto L30;
        RandomAccessFile r1 = new RandomAccessFile(r3, "r");
        r1.getFD().sync();     // Catch: Throwable -> L19
        r1.close();
        return;
    L19:
        th = move-exception;
        r1.close();     // Catch: Throwable -> L22
    L24:
        throw th;
    L22:
        th = move-exception;
        th.addSuppressed(th);
        goto L24
    }

    public static int g(Context r2) {
        PackageManager r0 = r2.getPackageManager();
        if (r0 != null) goto L8;
    L6:
        return 0;
    L8:
        return r0.getPackageInfo(r2.getPackageName(), 0).versionCode;
    }

    public static String h(String r2) {
        int r0 = r2.lastIndexOf(46);
        if (r0 > 0) goto L5;
        return r2;
    L5:
        return r2.substring(0, r0);
    }

    @Nullable
    private static k i(File r0, boolean r1) throws IOException {
        if (r1 == false) goto L6;
        return k.b(r0);
    L6:
        return k.c(r0);
    }

    @Nullable
    public static k j(File r7, File r8, boolean r9) throws IOException {
        boolean r3 = true;
        return i(r8, r9);
    L7:
        e = move-exception;
    L16:
        th = th;
    L17:
        if (r3 == true) goto L19;
    L21:
        throw th;
    L19:
        if (r7.setWritable(false) == true) goto L21;
        Log.w("SysUtil", "error removing " + r7.getCanonicalPath() + " write permission");
        goto L21
    L9:
        if (r7.setWritable(true) == false) goto L15;
        k r10 = i(r8, r9);     // Catch: Throwable -> L16
        if (r7.setWritable(false) == true) goto L14;
        Log.w("SysUtil", "error removing " + r7.getCanonicalPath() + " write permission");
    L14:
        return r10;
    L15:
        throw e;     // Catch: Throwable -> L16
    L5:
        th = th;
        r3 = false;
        goto L17
    }

    public static String[] k() {
        if (Build.VERSION.SDK_INT < 23) goto L7;
        return c.a();
    L7:
        return b.b();
    }

    @SuppressLint({"CatchGeneralException"})
    public static boolean l() {
        if (Build.VERSION.SDK_INT >= 23) goto L12;
        return b.c();
    L7:
        e = move-exception;
        Log.e("SysUtil", String.format("Could not read /proc/self/exe. Err msg: %s", new Object[]{e.getMessage()}));
        return false;
    L12:
        return c.b();
    }

    public static boolean m(Context r2, int r3) throws IOException {
        if (Build.VERSION.SDK_INT >= 23) goto L5;
        return false;
    L5:
        return c.e(r2, r3);
    }

    public static void n(File r3) throws IOException {
        if (r3.mkdirs() == false) goto L5;
        return;
    L5:
        if (r3.isDirectory() == false) goto L8;
        return;
    L8:
        throw new IOException("cannot mkdir: " + r3);
    }
}
