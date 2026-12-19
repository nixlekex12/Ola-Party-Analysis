package com.yy.mediaframework.filters;

import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.yy.base.taskexecutor.hook.f;
import com.yy.mediaframework.model.YYMediaSample;
import com.yy.mediaframework.utils.YMFLog;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes8.dex */
public class VideoFileRecordFilter extends AbstractYYMediaFilter implements Runnable {
    public static int mFileIndex = 1;
    private int mCnt;
    DataOutputStream mDataOutput;
    private Handler mHandler;
    private boolean mReady;
    private Object mReadyFence;
    public Thread mTaskThread;

    private static class OutputStreamHandler extends Handler {
        private WeakReference<VideoFileRecordFilter> mWeakRecorder;

        public OutputStreamHandler(VideoFileRecordFilter r2) {
            this.mWeakRecorder = new WeakReference(r2);
        }

        @Override // android.os.Handler
        public void handleMessage(Message r4) {
            int r0 = r4.what;
            VideoFileRecordFilter r1 = this.mWeakRecorder.get();
            if (r1 != null) goto L7;
            YMFLog.warn(this, "[Encoder ]", "OutputStreamHandler handleMessage:encoder is null");
            return;
        L7:
            if (r0 != 1) goto L9;
            r1.OutputStreamToFile((byte[]) r4.obj);
            return;
        L9:
            if (r0 != 2) goto L14;
            if (Looper.myLooper() == null) goto L17;
            Looper.myLooper().quit();
            return;
        L17:
            return;
        L14:
            throw new RuntimeException("Unhandled msg what=" + r0);
        }
    }

    static {
    }

    public VideoFileRecordFilter() {
        this.mReadyFence = new Object();
        this.mReady = false;
        this.mHandler = null;
        this.mDataOutput = null;
        this.mCnt = 0;
    }

    public static String getVideoFileName() {
        String r0 = Environment.getExternalStorageDirectory().toString();
        StringBuilder r1 = new StringBuilder();
        r1.append(r0);
        String r2 = File.separator;
        r1.append(r2);
        r1.append("YYVideo");
        String r3 = r1.toString();
        File r4 = new File(r3);
        if (r4.exists() == false) goto L5;
    L7:
        StringBuilder r5 = new StringBuilder();
        r5.append(r3);
        r5.append(r2);
        r5.append("yyvideo-");
        r5.append(Thread.currentThread().getId());
        int r6 = mFileIndex;
        mFileIndex = r6 + 1;
        r5.append(r6);
        return r5.toString();
    L5:
        if (r4.isDirectory() == true) goto L7;
        r4.mkdir();
        goto L7
    }

    public void OutputStreamToFile(byte[] r4) {
        this.mDataOutput.write(r4, 0, r4.length);     // Catch: IOException -> L4
        this.mDataOutput.flush();     // Catch: IOException -> L4
        return;
    L4:
        e = move-exception;
        YMFLog.error(this, "[Encoder ]", "OutputStreamToFile exception:" + e.getMessage());
    }

    @Override // com.yy.mediaframework.filters.AbstractYYMediaFilter
    public void deInit() {
        this.mHandler.post(new AnonymousClass1(this));
        this.mTaskThread.join();     // Catch: InterruptedException -> L5
        return;
    L5:
        e = move-exception;
        YMFLog.info(this, "[Encoder ]", "deinit exception:" + e.getMessage());
    }

    public void init() {
        f r0 = new f(this, "YY_yyvideolib_H264FileStore_Thread", "\u200bcom.yy.mediaframework.filters.VideoFileRecordFilter", "com.yy.mediaframework.filters.VideoFileRecordFilter#init");
        this.mTaskThread = r0;
        f.h(r0, "\u200bcom.yy.mediaframework.filters.VideoFileRecordFilter").start();
        Object r1 = this.mReadyFence;
        monitor-enter(r1);
    L17:
    L12:
        th = move-exception;
        throw th;
    L5:
        if (this.mReady == true) goto L10;
        YMFLog.info(this, "[Encoder ]", "ready fence waitting");     // Catch: InterruptedException -> L8 Throwable -> L12
        this.mReadyFence.wait();     // Catch: InterruptedException -> L8 Throwable -> L12
        YMFLog.info(this, "[Encoder ]", "got ready fence ");     // Catch: InterruptedException -> L8 Throwable -> L12
    L8:
        e = move-exception;
        YMFLog.info(this, "[Encoder ]", "init exception:" + e.getMessage());     // Catch: Throwable -> L12
        goto L17
    L10:
        monitor-exit(r1);     // Catch: Throwable -> L12
    }

    public boolean processMediaData(ByteBuffer r5, int r6, int r7) {
        if (this.mHandler == null) goto L10;
        if (r5 == null) goto L10;
        if (r7 <= 0) goto L10;
        int r0 = this.mCnt;
        if (r0 > 14400) goto L10;
        this.mCnt = r0 + 1;
        byte[] r1 = new byte[r7];
        int r3 = r5.position();
        r5.position(r6);
        r5.get(r1, 0, r7);
        r5.position(r3);
        Handler r8 = this.mHandler;
        r8.sendMessage(r8.obtainMessage(1, r1));
    L10:
        return false;
    }

    @Override // com.yy.mediaframework.filters.AbstractYYMediaFilter, com.yy.mediaframework.IMediaFilter
    public boolean processMediaSample(YYMediaSample r5, Object r6) {
        if (this.mHandler == null) goto L10;
        int r7 = r5.mBufferSize;
        if (r7 <= 0) goto L10;
        int r1 = this.mCnt;
        if (r1 > 14400) goto L10;
        this.mCnt = r1 + 1;
        byte[] r8 = new byte[r7];
        r5.mDataByteBuffer.position(r5.mBufferOffset);
        r5.mDataByteBuffer.get(r8, 0, r5.mBufferSize);
        Handler r9 = this.mHandler;
        r9.sendMessage(r9.obtainMessage(1, r8));
    L10:
        return false;
    }

    @Override // java.lang.Runnable
    public void run() {
        YMFLog.info(this, "[Encoder ]", "run before prepare");
        Looper.prepare();
        Object r2 = this.mReadyFence;     // Catch: Throwable -> L25
        monitor-enter(r2);     // Catch: Throwable -> L25
        this.mReady = true;     // Catch: Throwable -> L22
        this.mReadyFence.notify();     // Catch: Throwable -> L22
        YMFLog.info(this, "[Encoder ]", "run notify ready");     // Catch: Throwable -> L22
        monitor-exit(r2);     // Catch: Throwable -> L22
        this.mHandler = new OutputStreamHandler(this);     // Catch: Throwable -> L25
        this.mDataOutput = new DataOutputStream(new FileOutputStream(getVideoFileName()));     // Catch: Throwable -> L25
        Looper.loop();     // Catch: Throwable -> L25
        YMFLog.info(this, "[Encoder ]", "encoder thread exiting");
        this.mDataOutput.flush();     // Catch: IOException -> L12
        this.mDataOutput.close();     // Catch: IOException -> L12
    L14:
        Object r3 = this.mReadyFence;
        monitor-enter(r3);
        this.mReady = false;     // Catch: Throwable -> L19
        this.mHandler = null;     // Catch: Throwable -> L19
        monitor-exit(r3);     // Catch: Throwable -> L19
        return;
    L19:
        th = move-exception;
        throw th;
    L12:
        e = move-exception;
        YMFLog.error(this, "[Encoder ]", "encoder thread exception:" + e.getMessage());
        goto L14
    L22:
        th = move-exception;
        throw th;     // Catch: Throwable -> L25
    L25:
        th = move-exception;
        YMFLog.error(this, "[Encoder ]", "encoder thread run exception:" + th.getMessage());     // Catch: Throwable -> L40
        YMFLog.info(this, "[Encoder ]", "encoder thread exiting");
        this.mDataOutput.flush();     // Catch: IOException -> L30
        this.mDataOutput.close();     // Catch: IOException -> L30
    L33:
        monitor-enter(this.mReadyFence);
        this.mReady = false;     // Catch: Throwable -> L37
        this.mHandler = null;     // Catch: Throwable -> L37
        return;
    L37:
        th = move-exception;
        throw th;
    L30:
        e = move-exception;
        YMFLog.error(this, "[Encoder ]", "encoder thread exception:" + e.getMessage());
    L40:
        th = move-exception;
        YMFLog.info(this, "[Encoder ]", "encoder thread exiting");
        this.mDataOutput.flush();     // Catch: IOException -> L44
        this.mDataOutput.close();     // Catch: IOException -> L44
    L47:
        monitor-enter(this.mReadyFence);
        this.mReady = false;     // Catch: Throwable -> L51
        this.mHandler = null;     // Catch: Throwable -> L51
        throw th;
    L51:
        th = move-exception;
        throw th;
    L44:
        e = move-exception;
        YMFLog.error(this, "[Encoder ]", "encoder thread exception:" + e.getMessage());
        goto L47
    }
}
