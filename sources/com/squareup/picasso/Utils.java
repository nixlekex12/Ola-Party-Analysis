package com.squareup.picasso;

import android.annotation.TargetApi;
import android.app.ActivityManager;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.os.StatFs;
import android.provider.Settings;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.List;
import java.util.concurrent.ThreadFactory;
import okio.BufferedSource;
import okio.ByteString;

/* JADX INFO: loaded from: classes4.dex */
final class Utils {
    static final StringBuilder MAIN_THREAD_KEY_BUILDER = null;
    private static final ByteString WEBP_FILE_HEADER_RIFF = null;
    private static final ByteString WEBP_FILE_HEADER_WEBP = null;

    private static class PicassoThread extends Thread {
        PicassoThread(Runnable r2) {
            super(r2, "\u200bcom.squareup.picasso.Utils$PicassoThread");
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            Process.setThreadPriority(10);
            super.run();
        }
    }

    static class PicassoThreadFactory implements ThreadFactory {
        PicassoThreadFactory() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable r2) {
            return new PicassoThread(r2);
        }
    }

    static {
        MAIN_THREAD_KEY_BUILDER = new StringBuilder();
        WEBP_FILE_HEADER_RIFF = ByteString.encodeUtf8("RIFF");
        WEBP_FILE_HEADER_WEBP = ByteString.encodeUtf8("WEBP");
    }

    private Utils() {
    }

    @TargetApi(18)
    static long calculateDiskCacheSize(File r7) {
        StatFs r2 = new StatFs(r7.getAbsolutePath());     // Catch: IllegalArgumentException -> L5
        long r3 = (r2.getBlockCountLong() * r2.getBlockSizeLong()) / 50;     // Catch: IllegalArgumentException -> L5
    L7:
        return Math.max(Math.min(r3, 52428800), 5242880);
    L5:
        r3 = 5242880;
        goto L7
    }

    static int calculateMemoryCacheSize(Context r4) {
        ActivityManager r0 = (ActivityManager) getService(r4, "activity");
        if ((r4.getApplicationInfo().flags & 1048576) == 0) goto L5;
        boolean r5 = true;
    L6:
        if (r5 == false) goto L8;
        int r6 = r0.getLargeMemoryClass();
    L10:
        return (int) ((((long) r6) * 1048576) / 7);
    L8:
        r6 = r0.getMemoryClass();
        goto L10
    L5:
        r5 = false;
        goto L6
    }

    static void checkMain() {
        if (isMain() == false) goto L6;
        return;
    L6:
        throw new IllegalStateException("Method call should happen from the main thread.");
    }

    static void checkNotMain() {
        if (isMain() == true) goto L6;
        return;
    L6:
        throw new IllegalStateException("Method call should not happen from the main thread.");
    }

    static <T> T checkNotNull(T r0, String r1) {
        if (r0 == null) goto L5;
        return r0;
    L5:
        throw new NullPointerException(r1);
    }

    static File createDefaultCacheDir(Context r2) {
        File r0 = new File(r2.getApplicationContext().getCacheDir(), "picasso-cache");
        if (r0.exists() == true) goto L5;
        r0.mkdirs();
    L5:
        return r0;
    }

    static String createKey(Request r2) {
        StringBuilder r0 = MAIN_THREAD_KEY_BUILDER;
        String r3 = createKey(r2, r0);
        r0.setLength(0);
        return r3;
    }

    static String createKey(Request r4, StringBuilder r5) {
        String r0 = r4.stableKey;
        if (r0 == null) goto L6;
        r5.ensureCapacity(r0.length() + 50);
        String r1 = r4.stableKey;
    L5:
        r5.append(r1);
    L10:
        r5.append('\n');
        if (r4.rotationDegrees == 0.0f) goto L17;
        r5.append("rotation:");
        r5.append(r4.rotationDegrees);
        if (r4.hasRotationPivot == false) goto L15;
        r5.append('@');
        r5.append(r4.rotationPivotX);
        r5.append('x');
        r5.append(r4.rotationPivotY);
    L15:
        r5.append('\n');
    L17:
        if (r4.hasSize() == false) goto L20;
        r5.append("resize:");
        r5.append(r4.targetWidth);
        r5.append('x');
        r5.append(r4.targetHeight);
        r5.append('\n');
    L20:
        if (r4.centerCrop == false) goto L24;
        r5.append("centerCrop:");
        r5.append(r4.centerCropGravity);
    L22:
        r5.append('\n');
    L26:
        List<Transformation> r2 = r4.transformations;
        if (r2 == null) goto L32;
        int r3 = 0;
        int r6 = r2.size();
    L29:
        if (r3 >= r6) goto L32;
        r5.append(r4.transformations.get(r3).key());
        r5.append('\n');
        r3 = r3 + 1;
    L32:
        return r5.toString();
    L24:
        if (r4.centerInside == false) goto L26;
        r5.append("centerInside");
        goto L22
    L6:
        Uri r7 = r4.uri;
        if (r7 == null) goto L9;
        r1 = r7.toString();
        r5.ensureCapacity(r1.length() + 50);
        goto L5
    L9:
        r5.ensureCapacity(50);
        r5.append(r4.resourceId);
        goto L10
    }

    static void flushStackLocalLeaks(final Looper r3) {
        Handler r0 = new AnonymousClass1(r3);
        r0.sendMessageDelayed(r0.obtainMessage(), 1000);
    }

    static int getBitmapBytes(Bitmap r3) {
        int r0 = r3.getAllocationByteCount();
        if (r0 < 0) goto L6;
        return r0;
    L6:
        throw new IllegalStateException("Negative size: " + r3);
    }

    static String getLogIdsForHunter(BitmapHunter r1) {
        return getLogIdsForHunter(r1, "");
    }

    static String getLogIdsForHunter(BitmapHunter r4, String r5) {
        StringBuilder r0 = new StringBuilder(r5);
        Action r6 = r4.getAction();
        if (r6 == null) goto L5;
        r0.append(r6.request.logId());
    L5:
        List<Action> r7 = r4.getActions();
        if (r7 == null) goto L14;
        int r1 = 0;
        int r2 = r7.size();
    L8:
        if (r1 >= r2) goto L14;
        if (r1 > 0) goto L11;
        if (r6 != null) goto L11;
    L12:
        r0.append(r7.get(r1).request.logId());
        r1 = r1 + 1;
    L11:
        r0.append(", ");
    L14:
        return r0.toString();
    }

    static int getResourceId(Resources r6, Request r7) throws FileNotFoundException {
        int r0 = r7.resourceId;
        if (r0 != 0) goto L29;
        Uri r1 = r7.uri;
        if (r1 == null) goto L29;
        String r2 = r1.getAuthority();
        if (r2 == null) goto L28;
        List<String> r3 = r7.uri.getPathSegments();
        if (r3 == null) goto L26;
        if (r3.isEmpty() == true) goto L26;
        if (r3.size() != 1) goto L20;
        return Integer.parseInt(r3.get(0));
    L18:
        throw new FileNotFoundException("Last path segment is not a resource ID: " + r7.uri);
    L20:
        if (r3.size() != 2) goto L24;
        return r6.getIdentifier(r3.get(1), r3.get(0), r2);
    L24:
        throw new FileNotFoundException("More than two path segments: " + r7.uri);
    L26:
        throw new FileNotFoundException("No path segments: " + r7.uri);
    L28:
        throw new FileNotFoundException("No package provided: " + r7.uri);
    L29:
        return r0;
    }

    static Resources getResources(Context r2, Request r3) throws FileNotFoundException {
        if (r3.resourceId != 0) goto L16;
        Uri r0 = r3.uri;
        if (r0 == null) goto L16;
        String r1 = r0.getAuthority();
        if (r1 == null) goto L14;
        return r2.getPackageManager().getResourcesForApplication(r1);
    L12:
        throw new FileNotFoundException("Unable to obtain resources for package: " + r3.uri);
    L14:
        throw new FileNotFoundException("No package provided: " + r3.uri);
    L16:
        return r2.getResources();
    }

    static <T> T getService(Context r0, String r1) {
        return (T) r0.getSystemService(r1);
    }

    static boolean hasPermission(Context r0, String r1) {
        if (r0.checkCallingOrSelfPermission(r1) != 0) goto L5;
        return true;
    L5:
        return false;
    }

    static boolean isAirplaneModeOn(Context r2) {
        if (Settings.Global.getInt(r2.getContentResolver(), "airplane_mode_on", 0) == 0) goto L10;
        return true;
    L10:
        return false;
    L11:
        return false;
    }

    static boolean isMain() {
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) goto L5;
        return true;
    L5:
        return false;
    }

    static boolean isWebPFile(BufferedSource r3) throws IOException {
        if (r3.rangeEquals(0, WEBP_FILE_HEADER_RIFF) == true) goto L5;
    L7:
        return false;
    L5:
        if (r3.rangeEquals(8, WEBP_FILE_HEADER_WEBP) == false) goto L7;
        return true;
    }

    static void log(String r1, String r2, String r3) {
        log(r1, r2, r3, "");
    }

    static void log(String r0, String r1, String r2, String r3) {
    }
}
