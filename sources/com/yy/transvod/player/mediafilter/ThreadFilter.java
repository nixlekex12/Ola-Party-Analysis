package com.yy.transvod.player.mediafilter;

import android.os.Message;
import com.facebook.ads.AdError;
import com.yy.transvod.player.common.ConcurrentLinkedQueueX;
import com.yy.transvod.player.common.IQueue;
import com.yy.transvod.player.common.IYYThread;
import com.yy.transvod.player.common.VodConst;
import com.yy.transvod.player.common.YYThread;
import com.yy.transvod.player.common.YYThread2;
import com.yy.transvod.player.log.TLog;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes10.dex */
abstract class ThreadFilter extends MediaFilter implements IYYThread.Callback {
    private static final String TAG = "ThreadFilter";
    protected IQueue<ByteBuffer> mFreeQueue;
    protected IYYThread mThread;

    static {
    }

    protected ThreadFilter() {
        this.mFreeQueue = new ConcurrentLinkedQueueX();
        this.mThread = new YYThread2(TAG);
    }

    protected ThreadFilter(boolean r2) {
        this.mFreeQueue = new ConcurrentLinkedQueueX();
        if (r2 == false) goto L5;
        IYYThread r3 = new YYThread(TAG);
    L6:
        this.mThread = r3;
        return;
    L5:
        r3 = new YYThread2(TAG);
        goto L6
    }

    public void handleMessage(Message r4) {
        if (r4.what == 2102) goto L5;
        return;
    L5:
        if (this.mController.getStatus() != 4) goto L7;
        onInputAvailable();
        return;
    L7:
        this.mThread.removeMessages(2102);
        TLog.warn(this, String.format("player is not running. mCurrentState:%s", new Object[]{VodConst.PLAYER_STATE_TXT[this.mController.getStatus()]}));
    }

    @Override // com.yy.transvod.player.mediafilter.MediaFilter, com.yy.transvod.player.mediafilter.IMediaFilter
    public void handlerror(int r2) {
        int r3 = AdError.INTERNAL_ERROR_CODE;
    L4:
        if (r3 > 2002) goto L6;
        this.mThread.removeMessages(r3);
        r3 = r3 + 1;
        goto L4
    L6:
        int r4 = 2101;
    L8:
        if (r4 > 2403) goto L10;
        this.mThread.removeMessages(r4);
        r4 = r4 + 1;
        goto L8
    }

    protected abstract void onInputAvailable();

    public void onPause() {
    }

    public void onResume() {
        TLog.info(this, "ThreadFilter.onResume enter.");
        if (this.mInputQueue.isEmpty() == true) goto L5;
        this.mThread.sendEmptyMessage(2102);
    L5:
        TLog.info(this, "ThreadFilter.onResume leave.");
    }

    public void onStart() {
    }

    public void onStop() {
        TLog.warn(this, "ThreadFilter.onStop mFreeQueue.size() = " + this.mFreeQueue.getElementCount());
    }

    @Override // com.yy.transvod.player.mediafilter.MediaFilter, com.yy.transvod.player.mediafilter.IMediaFilter
    public void release() {
        TLog.info(this, "ThreadFilter.release enter.");
        this.mThread.stopAndrelease();
        TLog.info(this, "ThreadFilter.release leave.");
    }

    @Override // com.yy.transvod.player.mediafilter.IMediaFilter
    public void setup() {
        TLog.info(this, "ThreadFilter.setup enter.");
        this.mThread.setCallback(this);
        this.mThread.start();
        TLog.info(this, "ThreadFilter.setup leave.");
    }
}
