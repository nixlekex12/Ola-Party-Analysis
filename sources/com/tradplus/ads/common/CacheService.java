package com.tradplus.ads.common;

import android.content.Context;
import android.os.AsyncTask;
import com.tradplus.ads.common.util.CMData;
import com.tradplus.ads.common.util.DeviceUtils;
import com.tradplus.ads.common.util.LogUtil;
import com.tradplus.ads.common.util.Streams;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes4.dex */
public class CacheService {
    private static DiskLruCache sDiskLruCache;

    public interface DiskLruCacheGetListener {
        void onComplete(String r1, byte[] r2);
    }

    private static class DiskLruCacheGetTask extends AsyncTask<Void, Void, byte[]> {
        private final DiskLruCacheGetListener mDiskLruCacheGetListener;
        private final String mKey;

        DiskLruCacheGetTask(String r1, DiskLruCacheGetListener r2) {
            this.mDiskLruCacheGetListener = r2;
            this.mKey = r1;
        }

        @Override // android.os.AsyncTask
        protected /* bridge */ /* synthetic */ byte[] doInBackground(Void[] r1) {
            return doInBackground2(r1);
        }

        /* JADX INFO: renamed from: doInBackground, reason: avoid collision after fix types in other method */
        protected byte[] doInBackground2(Void... r1) {
            return CacheService.getFromDiskCache(this.mKey);
        }

        @Override // android.os.AsyncTask
        protected void onCancelled() {
            DiskLruCacheGetListener r0 = this.mDiskLruCacheGetListener;
            if (r0 == null) goto L6;
            r0.onComplete(this.mKey, null);
            return;
        }

        @Override // android.os.AsyncTask
        protected /* bridge */ /* synthetic */ void onPostExecute(byte[] r1) {
            onPostExecute2(r1);
        }

        /* JADX INFO: renamed from: onPostExecute, reason: avoid collision after fix types in other method */
        protected void onPostExecute2(byte[] r3) {
            if (isCancelled() == false) goto L6;
            onCancelled();
            return;
        L6:
            DiskLruCacheGetListener r0 = this.mDiskLruCacheGetListener;
            if (r0 == null) goto L10;
            r0.onComplete(this.mKey, r3);
            return;
        }
    }

    private static class DiskLruCachePutTask extends AsyncTask<Void, Void, Void> {
        private final byte[] mContent;
        private final String mKey;

        DiskLruCachePutTask(String r1, byte[] r2) {
            this.mKey = r1;
            this.mContent = r2;
        }

        @Override // android.os.AsyncTask
        protected /* bridge */ /* synthetic */ Void doInBackground(Void[] r1) {
            return doInBackground2(r1);
        }

        /* JADX INFO: renamed from: doInBackground, reason: avoid collision after fix types in other method */
        protected Void doInBackground2(Void... r2) {
            CacheService.putToDiskCache(this.mKey, this.mContent);
            return null;
        }
    }

    public CacheService() {
    }

    @Deprecated
    public static void clearAndNullCaches() {
        DiskLruCache r0 = sDiskLruCache;
        if (r0 != null) goto L9;
        return;
    L9:
        r0.delete();     // Catch: IOException -> L7
        sDiskLruCache = null;     // Catch: IOException -> L7
        return;
    L7:
        sDiskLruCache = null;
    }

    public static boolean containsKeyDiskCache(String r2) {
        DiskLruCache r0 = sDiskLruCache;
        if (r0 != null) goto L10;
        return false;
    L10:
        if (r0.get(createValidDiskCacheKey(r2)) == null) goto L12;
        return true;
    L12:
        return false;
    L13:
        return false;
    }

    public static String createValidDiskCacheKey(String r0) {
        return CMData.getS256(r0);
    }

    public static File getDiskCacheDirectory(Context r2) {
        File r3 = r2.getCacheDir();
        if (r3 != null) goto L7;
        return null;
    L7:
        return new File(r3.getPath() + File.separator + "flute-cache");
    }

    @Deprecated
    public static DiskLruCache getDiskLruCache() {
        return sDiskLruCache;
    }

    public static String getFilePathDiskCache(String r2) {
        if (sDiskLruCache != null) goto L7;
        return null;
    L7:
        return sDiskLruCache.getDirectory() + File.separator + createValidDiskCacheKey(r2) + ".0";
    }

    public static byte[] getFromDiskCache(String r6) {
        DiskLruCache r0 = sDiskLruCache;
        DiskLruCache.Snapshot r1 = null;
        byte[] r2 = null;
        r2 = null;
        r1 = null;
        if (r0 != null) goto L37;
        return null;
    L37:
        DiskLruCache.Snapshot r7 = r0.get(createValidDiskCacheKey(r6));     // Catch: Throwable -> L23 Exception -> L25
        if (r7 != null) goto L40;
        if (r7 == null) goto L9;
        r7.close();
    L9:
        return null;
    L40:
        InputStream r3 = r7.getInputStream(0);     // Catch: Throwable -> L19 Exception -> L21
        if (r3 == null) goto L30;
        r2 = new byte[(int) r7.getLength(0)];     // Catch: Throwable -> L19 Exception -> L21
        BufferedInputStream r4 = new BufferedInputStream(r3);     // Catch: Throwable -> L19 Exception -> L21
        Streams.readStream(r4, r2);     // Catch: Throwable -> L16
        Streams.closeStream(r4);     // Catch: Throwable -> L19 Exception -> L21
        goto L30
    L16:
        th = move-exception;
        Streams.closeStream(r4);     // Catch: Throwable -> L19 Exception -> L21
        throw th;     // Catch: Throwable -> L19 Exception -> L21
    L30:
        r7.close();
        return r2;
    L21:
        e = e;
        byte[] r5 = r2;
        r1 = r7;
        byte[] r8 = r5;
    L27:
        LogUtil.show("Unable to get from DiskLruCache", e);     // Catch: Throwable -> L23
        if (r1 == null) goto L41;
        DiskLruCache.Snapshot r9 = r1;
        r2 = r8;
        r7 = r9;
        goto L30
    L41:
        return r8;
    L19:
        th = th;
        r1 = r7;
    L32:
        if (r1 == null) goto L34;
        r1.close();
    L34:
        throw th;
    L25:
        e = e;
        r8 = null;
    L23:
        th = th;
        goto L32
    }

    public static void getFromDiskCacheAsync(String r1, DiskLruCacheGetListener r2) {
        new DiskLruCacheGetTask(r1, r2).execute(new Void[0]);
    }

    public static void initialize(Context r0) {
        initializeDiskCache(r0);
    }

    public static boolean initializeDiskCache(Context r5) {
        if (r5 != null) goto L6;
        return false;
    L6:
        if (sDiskLruCache != null) goto L16;
        File r6 = getDiskCacheDirectory(r5);
        if (r6 != null) goto L17;
        return false;
    L17:
        sDiskLruCache = DiskLruCache.open(r6, 1, 1, DeviceUtils.diskCacheSizeBytes(r6));     // Catch: IOException -> L13
    L13:
        e = move-exception;
        LogUtil.show("Unable to create DiskLruCache", e);
        return false;
    L16:
        return true;
    }

    public static boolean putToDiskCache(String r3, InputStream r4) {
        DiskLruCache r0 = sDiskLruCache;
        if (r0 != null) goto L5;
        return false;
    L5:
        DiskLruCache.Editor r2 = null;
        r2 = r0.edit(createValidDiskCacheKey(r3));     // Catch: Exception -> L12
        if (r2 != null) goto L9;
        return false;
    L9:
        BufferedOutputStream r5 = new BufferedOutputStream(r2.newOutputStream(0));     // Catch: Exception -> L12
        Streams.copyContent(r4, r5);     // Catch: Exception -> L12
        r5.flush();     // Catch: Exception -> L12
        r5.close();     // Catch: Exception -> L12
        sDiskLruCache.flush();     // Catch: Exception -> L12
        r2.commit();     // Catch: Exception -> L12
        return true;
    L12:
        e = move-exception;
        LogUtil.show("Unable to put to DiskLruCache", e);
        if (r2 != null) goto L18;
    L16:
        return false;
    L18:
        r2.abort();     // Catch: IOException -> L17
        goto L16
    }

    public static boolean putToDiskCache(String r1, byte[] r2) {
        return putToDiskCache(r1, new ByteArrayInputStream(r2));
    }

    public static void putToDiskCacheAsync(String r1, byte[] r2) {
        new DiskLruCachePutTask(r1, r2).execute(new Void[0]);
    }
}
