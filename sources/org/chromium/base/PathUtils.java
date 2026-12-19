package org.chromium.base;

import android.content.pm.ApplicationInfo;
import android.os.Build;
import android.os.Environment;
import android.os.storage.StorageManager;
import android.provider.MediaStore;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicBoolean;
import org.chromium.base.annotations.CalledByNative;
import org.chromium.base.annotations.MainDex;
import org.chromium.base.compat.r;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes10.dex */
@MainDex
public abstract class PathUtils {
    private static final AtomicBoolean a = null;
    private static FutureTask<String[]> b;

    static {
        a = new AtomicBoolean();
    }

    private PathUtils() {
    }

    private static String a(int r1) {
        return b()[r1];
    }

    private static String[] b() {
        if (b.isDone() == true) goto L20;
        n r0 = n.c();
        b.run();     // Catch: Throwable -> L8
        if (r0 == null) goto L20;
        r0.close();
    L8:
        th = move-exception;
        if (r0 != null) goto L24;
    L14:
        throw th;
    L24:
        r0.close();     // Catch: Throwable -> L12
    L12:
        th = move-exception;
        th.addSuppressed(th);
    L20:
        return b.get();
    L17:
        e = move-exception;
        throw new RuntimeException(e);
    }

    @NonNull
    private static String[] c(@NonNull List<File> r3) {
        ArrayList r0 = new ArrayList();
        Iterator<File> r4 = r3.iterator();
    L4:
        if (r4.hasNext() == false) goto L12;
        File r1 = r4.next();
        if (r1 == null) goto L4;
        if (TextUtils.isEmpty(r1.getAbsolutePath()) == true) goto L4;
        r0.add(r1.getAbsolutePath());
        goto L4
    L12:
        return (String[]) r0.toArray(new String[r0.size()]);
    }

    @NonNull
    @CalledByNative
    public static String[] getAllPrivateDownloadsDirectories() {
        List r0 = new ArrayList();
        n r1 = n.c();
        File[] r2 = c.d().getExternalFilesDirs(Environment.DIRECTORY_DOWNLOADS);     // Catch: Throwable -> L11
        if (r2 == null) goto L7;
        r0 = Arrays.asList(r2);     // Catch: Throwable -> L11
    L7:
        if (r1 == null) goto L10;
        r1.close();
    L10:
        return c(r0);
    L11:
        th = move-exception;
        if (r1 != null) goto L20;
    L17:
        throw th;
    L20:
        r1.close();     // Catch: Throwable -> L15
    L15:
        th = move-exception;
        th.addSuppressed(th);
        goto L17
    }

    @CalledByNative
    public static String getCacheDirectory() {
        return a(2);
    }

    @CalledByNative
    public static String getDataDirectory() {
        return a(0);
    }

    @NonNull
    @CalledByNative
    public static String getDownloadsDirectory() {
        n r0 = n.b();
    L16:
        th = move-exception;
        if (r0 != null) goto L23;
    L22:
        throw th;
    L23:
        r0.close();     // Catch: Throwable -> L20
    L20:
        th = move-exception;
        th.addSuppressed(th);
        goto L22
    L4:
        if (Build.VERSION.SDK_INT < 29) goto L12;
        String[] r1 = getAllPrivateDownloadsDirectories();     // Catch: Throwable -> L16
        if (r1.length != 0) goto L8;
        String r2 = "";
    L9:
        if (r0 == null) goto L11;
        r0.close();
    L11:
        return r2;
    L8:
        r2 = r1[0];     // Catch: Throwable -> L16
        goto L9
    L12:
        String r3 = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS).getPath();     // Catch: Throwable -> L16
        if (r0 == null) goto L15;
        r0.close();
    L15:
        return r3;
    }

    @NonNull
    @RequiresApi
    @CalledByNative
    public static String[] getExternalDownloadVolumesNames() {
        ArrayList r0 = new ArrayList();
        Iterator<String> r1 = org.chromium.base.compat.o.a(c.d()).iterator();
    L4:
        if (r1.hasNext() == false) goto L11;
        String r2 = r1.next();
        if (TextUtils.isEmpty(r2) == true) goto L4;
        if (r2.contains("external_primary") == true) goto L4;
        r0.add(new File(r.a((StorageManager) org.chromium.base.compat.d.e(c.d(), StorageManager.class), MediaStore.Files.getContentUri(r2)).getAbsolutePath(), Environment.DIRECTORY_DOWNLOADS));
        goto L4
    L11:
        return c(r0);
    }

    @CalledByNative
    public static String getExternalStorageDirectory() {
        return Environment.getExternalStorageDirectory().getAbsolutePath();
    }

    @CalledByNative
    private static String getNativeLibraryDirectory() {
        ApplicationInfo r0 = c.d().getApplicationInfo();
        int r1 = r0.flags;
        if ((r1 & TJ.FLAG_FORCESSE3) != 0) goto L10;
        if ((r1 & 1) == 0) goto L10;
        return "/system/lib/";
    L10:
        return r0.nativeLibraryDir;
    }

    @CalledByNative
    public static String getThumbnailCacheDirectory() {
        return a(1);
    }
}
