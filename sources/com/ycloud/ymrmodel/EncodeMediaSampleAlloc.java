package com.ycloud.ymrmodel;

import com.ycloud.toolbox.log.c;
import java.util.NoSuchElementException;
import java.util.concurrent.ConcurrentLinkedQueue;

/* JADX INFO: loaded from: classes5.dex */
public class EncodeMediaSampleAlloc {
    private ConcurrentLinkedQueue<EncodeMediaSample> mFreeDeque;

    public EncodeMediaSampleAlloc() {
        this.mFreeDeque = new ConcurrentLinkedQueue();
    }

    public EncodeMediaSample alloc() {
        EncodeMediaSample r0 = this.mFreeDeque.poll();     // Catch: NoSuchElementException -> L4
    L6:
        if (r0 != null) goto L11;
        EncodeMediaSample r1 = new EncodeMediaSample();
        c.j(this, "add more encodeSample");
        return r1;
    L11:
        return r0;
    L4:
        e = move-exception;
        c.j(this, "fail allocate a sample buffer, no buffer in pool, e=" + e.toString());
        r0 = null;
        goto L6
    }

    public void free(EncodeMediaSample r2) {
        if (r2 != null) goto L5;
        return;
    L5:
        if (this.mFreeDeque.add(r2) == true) goto L8;
        c.e(this, "EncodeMediaSampleAlloc.free failed");
        return;
    }
}
