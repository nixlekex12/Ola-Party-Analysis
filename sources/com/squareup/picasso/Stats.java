package com.squareup.picasso;

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.yy.base.taskexecutor.hook.b;
import com.yy.base.taskexecutor.hook.f;

/* JADX INFO: loaded from: classes4.dex */
class Stats {
    long averageDownloadSize;
    long averageOriginalBitmapSize;
    long averageTransformedBitmapSize;
    final Cache cache;
    long cacheHits;
    long cacheMisses;
    int downloadCount;
    final Handler handler;
    int originalBitmapCount;
    final HandlerThread statsThread;
    long totalDownloadSize;
    long totalOriginalBitmapSize;
    long totalTransformedBitmapSize;
    int transformedBitmapCount;

    private static class StatsHandler extends Handler {
        private final Stats stats;

        StatsHandler(Looper r1, Stats r2) {
            super(r1);
            this.stats = r2;
        }

        @Override // android.os.Handler
        public void handleMessage(final Message r4) {
            int r0 = r4.what;
            if (r0 != 0) goto L5;
            this.stats.performCacheHit();
            return;
        L5:
            if (r0 != 1) goto L7;
            this.stats.performCacheMiss();
            return;
        L7:
            if (r0 != 2) goto L9;
            this.stats.performBitmapDecoded(r4.arg1);
            return;
        L9:
            if (r0 != 3) goto L11;
            this.stats.performBitmapTransformed(r4.arg1);
            return;
        L11:
            if (r0 == 4) goto L13;
            Picasso.HANDLER.post(new AnonymousClass1(this, r4));
            return;
        L13:
            this.stats.performDownloadFinished((Long) r4.obj);
        }
    }

    Stats(Cache r5) {
        this.cache = r5;
        b r6 = new b("Picasso-Stats", 10, "\u200bcom.squareup.picasso.Stats", "com.squareup.picasso.Stats#<init>");
        this.statsThread = r6;
        f.h(r6, "\u200bcom.squareup.picasso.Stats").start();
        Utils.flushStackLocalLeaks(r6.getLooper());
        this.handler = new StatsHandler(r6.getLooper(), this);
    }

    private static long getAverage(int r2, long r3) {
        return r3 / ((long) r2);
    }

    private void processBitmap(Bitmap r3, int r4) {
        int r5 = Utils.getBitmapBytes(r3);
        Handler r0 = this.handler;
        r0.sendMessage(r0.obtainMessage(r4, r5, 0));
    }

    StatsSnapshot createSnapshot() {
        return new StatsSnapshot(this.cache.maxSize(), this.cache.size(), this.cacheHits, this.cacheMisses, this.totalDownloadSize, this.totalOriginalBitmapSize, this.totalTransformedBitmapSize, this.averageDownloadSize, this.averageOriginalBitmapSize, this.averageTransformedBitmapSize, this.downloadCount, this.originalBitmapCount, this.transformedBitmapCount, System.currentTimeMillis());
    }

    void dispatchBitmapDecoded(Bitmap r2) {
        processBitmap(r2, 2);
    }

    void dispatchBitmapTransformed(Bitmap r2) {
        processBitmap(r2, 3);
    }

    void dispatchCacheHit() {
        this.handler.sendEmptyMessage(0);
    }

    void dispatchCacheMiss() {
        this.handler.sendEmptyMessage(1);
    }

    void dispatchDownloadFinished(long r2) {
        Handler r0 = this.handler;
        r0.sendMessage(r0.obtainMessage(4, Long.valueOf(r2)));
    }

    void performBitmapDecoded(long r4) {
        int r0 = this.originalBitmapCount + 1;
        this.originalBitmapCount = r0;
        long r1 = this.totalOriginalBitmapSize + r4;
        this.totalOriginalBitmapSize = r1;
        this.averageOriginalBitmapSize = getAverage(r0, r1);
    }

    void performBitmapTransformed(long r3) {
        this.transformedBitmapCount++;
        long r0 = this.totalTransformedBitmapSize + r3;
        this.totalTransformedBitmapSize = r0;
        this.averageTransformedBitmapSize = getAverage(this.originalBitmapCount, r0);
    }

    void performCacheHit() {
        this.cacheHits++;
    }

    void performCacheMiss() {
        this.cacheMisses++;
    }

    void performDownloadFinished(Long r5) {
        this.downloadCount++;
        long r0 = this.totalDownloadSize + r5.longValue();
        this.totalDownloadSize = r0;
        this.averageDownloadSize = getAverage(this.downloadCount, r0);
    }

    void shutdown() {
        this.statsThread.quit();
    }
}
