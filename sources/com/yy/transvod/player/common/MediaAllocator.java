package com.yy.transvod.player.common;

import com.yy.transvod.player.log.TLog;
import com.yy.transvod.player.mediacodec.MediaSample;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicLong;
import okio.Segment;

/* JADX INFO: loaded from: classes10.dex */
public final class MediaAllocator {
    private static MediaAllocator singleton;
    private IQueue<MediaSample> mFreeDeque;
    private AtomicLong mIndex;
    private final String tag;

    static {
    }

    private MediaAllocator() {
        this.tag = MediaAllocator.class.getSimpleName();
        this.mIndex = new AtomicLong(0);
        this.mFreeDeque = new ConcurrentLinkedQueueX();
        int r0 = 0;
    L4:
        if (r0 >= 1024) goto L6;
        this.mFreeDeque.add(MediaSample.alloc(this.mIndex.getAndIncrement()));
        r0 = r0 + 1;
        goto L4
    }

    public static MediaAllocator getInstance() {
        if (singleton != null) goto L15;
        monitor-enter(MediaAllocator.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (singleton != null) goto L9;
        singleton = new MediaAllocator();     // Catch: Throwable -> L11
    L9:
        monitor-exit(MediaAllocator.class);     // Catch: Throwable -> L11
    L15:
        return singleton;
    }

    public MediaSample alloc(String r3) {
        MediaSample r0 = this.mFreeDeque.poll();
        if (r0 != null) goto L5;
        r0 = MediaSample.alloc(this.mIndex.getAndIncrement());
    L5:
        r0.reset();
        r0.tag = r3;
        return r0;
    }

    public MediaSample alloc(String r2, ByteBuffer r3) {
        MediaSample r4 = alloc(r2);
        r4.info.data = r3;
        return r4;
    }

    public void check() {
        int r0 = this.mFreeDeque.getElementCount();
        int r2 = (int) this.mIndex.get();
        TLog.info(this, String.format("capacity:%d, realCapacity:%d, sizeInQueue:%d, lostSize:%d", new Object[]{Integer.valueOf(Segment.SHARE_MINIMUM), Integer.valueOf(r2), Integer.valueOf(r0), Integer.valueOf(r2 - r0)}));
    }

    public void free(MediaSample r2) {
        r2.reset();
        this.mFreeDeque.add(r2);
    }
}
