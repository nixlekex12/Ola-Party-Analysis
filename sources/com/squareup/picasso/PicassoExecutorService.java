package com.squareup.picasso;

import android.net.NetworkInfo;
import com.yy.base.taskexecutor.threadpool.d;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
class PicassoExecutorService extends ThreadPoolExecutor {

    private static final class PicassoFutureTask extends FutureTask<BitmapHunter> implements Comparable<PicassoFutureTask> {
        private final BitmapHunter hunter;

        PicassoFutureTask(BitmapHunter r2) {
            super(r2, null);
            this.hunter = r2;
        }

        /* JADX INFO: renamed from: compareTo, reason: avoid collision after fix types in other method */
        public int compareTo2(PicassoFutureTask r3) {
            Picasso.Priority r0 = this.hunter.getPriority();
            Picasso.Priority r1 = r3.hunter.getPriority();
            if (r0 != r1) goto L6;
            return this.hunter.sequence - r3.hunter.sequence;
        L6:
            return r1.ordinal() - r0.ordinal();
        }

        @Override // java.lang.Comparable
        public /* bridge */ /* synthetic */ int compareTo(PicassoFutureTask r1) {
            return compareTo2(r1);
        }
    }

    PicassoExecutorService() {
        super(3, 3, 0, TimeUnit.MILLISECONDS, new PriorityBlockingQueue(), d.d(new Utils.PicassoThreadFactory(), "\u200bcom.squareup.picasso.PicassoExecutorService"));
    }

    private void setThreadCount(int r1) {
        setCorePoolSize(r1);
        setMaximumPoolSize(r1);
    }

    void adjustThreadCount(NetworkInfo r4) {
        if (r4 != null) goto L5;
    L24:
        setThreadCount(3);
        return;
    L5:
        if (r4.isConnectedOrConnecting() == false) goto L24;
        int r1 = r4.getType();
        if (r1 == 0) goto L17;
        if (r1 != 1) goto L11;
    L15:
        int r5 = 4;
    L16:
        setThreadCount(r5);
        return;
    L11:
        if (r1 == 6) goto L15;
        if (r1 == 9) goto L15;
    L14:
        setThreadCount(3);
        return;
    L17:
        int r6 = r4.getSubtype();
        switch(r6) {
            case 1: goto L22;
            case 2: goto L22;
            case 3: goto L21;
            case 4: goto L21;
            case 5: goto L21;
            case 6: goto L21;
            default: goto L19;
        };
    L19:
        switch(r6) {
            case 12: goto L21;
            case 13: goto L14;
            case 14: goto L14;
            case 15: goto L14;
            default: goto L14;
        };
    L21:
        r5 = 2;
        goto L16
    L22:
        setThreadCount(1);
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public Future<?> submit(Runnable r2) {
        PicassoFutureTask r0 = new PicassoFutureTask((BitmapHunter) r2);
        execute(r0);
        return r0;
    }
}
