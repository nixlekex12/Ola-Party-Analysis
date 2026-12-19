package com.squareup.picasso;

import android.util.Log;
import java.io.PrintWriter;
import java.io.StringWriter;

/* JADX INFO: loaded from: classes4.dex */
public class StatsSnapshot {
    public final long averageDownloadSize;
    public final long averageOriginalBitmapSize;
    public final long averageTransformedBitmapSize;
    public final long cacheHits;
    public final long cacheMisses;
    public final int downloadCount;
    public final int maxSize;
    public final int originalBitmapCount;
    public final int size;
    public final long timeStamp;
    public final long totalDownloadSize;
    public final long totalOriginalBitmapSize;
    public final long totalTransformedBitmapSize;
    public final int transformedBitmapCount;

    public StatsSnapshot(int r4, int r5, long r6, long r8, long r10, long r12, long r14, long r16, long r18, long r20, int r22, int r23, int r24, long r25) {
        this.maxSize = r4;
        this.size = r5;
        this.cacheHits = r6;
        this.cacheMisses = r8;
        this.totalDownloadSize = r10;
        this.totalOriginalBitmapSize = r12;
        this.totalTransformedBitmapSize = r14;
        this.averageDownloadSize = r16;
        this.averageOriginalBitmapSize = r18;
        this.averageTransformedBitmapSize = r20;
        this.downloadCount = r22;
        this.originalBitmapCount = r23;
        this.transformedBitmapCount = r24;
        this.timeStamp = r25;
    }

    public void dump() {
        StringWriter r0 = new StringWriter();
        dump(new PrintWriter(r0));
        Log.i("Picasso", r0.toString());
    }

    public void dump(PrintWriter r3) {
        r3.println("===============BEGIN PICASSO STATS ===============");
        r3.println("Memory Cache Stats");
        r3.print("  Max Cache Size: ");
        r3.println(this.maxSize);
        r3.print("  Cache Size: ");
        r3.println(this.size);
        r3.print("  Cache % Full: ");
        r3.println((int) Math.ceil((this.size / this.maxSize) * 100.0f));
        r3.print("  Cache Hits: ");
        r3.println(this.cacheHits);
        r3.print("  Cache Misses: ");
        r3.println(this.cacheMisses);
        r3.println("Network Stats");
        r3.print("  Download Count: ");
        r3.println(this.downloadCount);
        r3.print("  Total Download Size: ");
        r3.println(this.totalDownloadSize);
        r3.print("  Average Download Size: ");
        r3.println(this.averageDownloadSize);
        r3.println("Bitmap Stats");
        r3.print("  Total Bitmaps Decoded: ");
        r3.println(this.originalBitmapCount);
        r3.print("  Total Bitmap Size: ");
        r3.println(this.totalOriginalBitmapSize);
        r3.print("  Total Transformed Bitmaps: ");
        r3.println(this.transformedBitmapCount);
        r3.print("  Total Transformed Bitmap Size: ");
        r3.println(this.totalTransformedBitmapSize);
        r3.print("  Average Bitmap Size: ");
        r3.println(this.averageOriginalBitmapSize);
        r3.print("  Average Transformed Bitmap Size: ");
        r3.println(this.averageTransformedBitmapSize);
        r3.println("===============END PICASSO STATS ===============");
        r3.flush();
    }

    public String toString() {
        return "StatsSnapshot{maxSize=" + this.maxSize + ", size=" + this.size + ", cacheHits=" + this.cacheHits + ", cacheMisses=" + this.cacheMisses + ", downloadCount=" + this.downloadCount + ", totalDownloadSize=" + this.totalDownloadSize + ", averageDownloadSize=" + this.averageDownloadSize + ", totalOriginalBitmapSize=" + this.totalOriginalBitmapSize + ", totalTransformedBitmapSize=" + this.totalTransformedBitmapSize + ", averageOriginalBitmapSize=" + this.averageOriginalBitmapSize + ", averageTransformedBitmapSize=" + this.averageTransformedBitmapSize + ", originalBitmapCount=" + this.originalBitmapCount + ", transformedBitmapCount=" + this.transformedBitmapCount + ", timeStamp=" + this.timeStamp + '}';
    }
}
