package com.ycloud.mediafilters;

import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.ycloud.toolbox.log.c;
import com.ycloud.ymrmodel.YYMediaSample;
import com.yy.base.taskexecutor.hook.f;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
public class VideoFileRecordFilter extends AbstractYYMediaFilter implements Runnable {
    public static int mFileIndex = 1;
    private int mCnt;
    DataOutputStream mDataOutput;
    private String mH264Name;
    private Handler mHandler;
    private boolean mReady;
    private Object mReadyFence;
    public Thread mTaskThread;

    private static class OutputStreamHandler extends Handler {
        private WeakReference<VideoFileRecordFilter> mWeakRecorder;

        OutputStreamHandler(VideoFileRecordFilter r2) {
            this.mWeakRecorder = new WeakReference(r2);
        }

        @Override // android.os.Handler
        public void handleMessage(Message r4) {
            int r0 = r4.what;
            VideoFileRecordFilter r1 = this.mWeakRecorder.get();
            if (r1 != null) goto L7;
            c.v(this, "OutputStreamHandler.handleMessage: encoder is null");
            return;
        L7:
            if (r0 != 1) goto L9;
            r1.outputStreamToFile((byte[]) r4.obj);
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
        this.mH264Name = null;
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

    @Override // com.ycloud.mediafilters.AbstractYYMediaFilter
    public void deInit() {
        this.mHandler.post(new AnonymousClass1(this));
        this.mTaskThread.join();     // Catch: InterruptedException -> L5
        return;
    L5:
        e = move-exception;
        e.printStackTrace();
    }

    public void init() {
        f r0 = new f(this, "ymrsdk_H264FileStore", "\u200bcom.ycloud.mediafilters.VideoFileRecordFilter", "com.ycloud.mediafilters.VideoFileRecordFilter#init");
        this.mTaskThread = r0;
        f.h(r0, "\u200bcom.ycloud.mediafilters.VideoFileRecordFilter").start();
        Object r1 = this.mReadyFence;
        monitor-enter(r1);
    L16:
    L10:
        th = move-exception;
        throw th;
    L5:
        if (this.mReady == true) goto L8;
        c.j(this, "[Encoder][thdsync] ready fence waitting");     // Catch: InterruptedException -> L13 Throwable -> L10
        this.mReadyFence.wait();     // Catch: InterruptedException -> L13 Throwable -> L10
        c.j(this, "[Encoder][thdsync] got ready fence ");     // Catch: InterruptedException -> L13 Throwable -> L10
        goto L16
    L8:
        monitor-exit(r1);     // Catch: Throwable -> L10
    }

    public void outputStreamToFile(byte[] r4) {
        this.mDataOutput.write(r4, 0, r4.length);     // Catch: IOException -> L4
        this.mDataOutput.flush();     // Catch: IOException -> L4
        return;
    L4:
        e = move-exception;
        c.e(this, "[Encoder][exception] OutputStreamToFile: " + e.toString());
        e.printStackTrace();
    }

    public boolean processMediaData(ByteBuffer r5, int r6, int r7) {
        if (this.mHandler == null) goto L10;
        if (r5 == null) goto L10;
        if (r7 <= 0) goto L10;
        int r0 = this.mCnt;
        if (r0 > 36000) goto L10;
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

    @Override // com.ycloud.mediafilters.AbstractYYMediaFilter, com.ycloud.mediafilters.IMediaFilter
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
        c.j(this, "[Encoder][tracer] run before prepare");
        Looper.prepare();
        Object r2 = this.mReadyFence;     // Catch: Throwable -> L28
        monitor-enter(r2);     // Catch: Throwable -> L28
        this.mReady = true;     // Catch: Throwable -> L25
        this.mReadyFence.notify();     // Catch: Throwable -> L25
        c.j(this, "[Encoder][tracer] run notify ready");     // Catch: Throwable -> L25
        monitor-exit(r2);     // Catch: Throwable -> L25
        this.mHandler = new OutputStreamHandler(this);     // Catch: Throwable -> L28
        String r4 = this.mH264Name;     // Catch: Throwable -> L28
        if (r4 != null) goto L11;
        r4 = getVideoFileName();     // Catch: Throwable -> L28
    L11:
        this.mDataOutput = new DataOutputStream(new FileOutputStream(r4));     // Catch: Throwable -> L28
        Looper.loop();     // Catch: Throwable -> L28
        c.j(this, "[Encoder][tracer] Encoder thread exiting");
        this.mDataOutput.flush();     // Catch: IOException -> L15
        this.mDataOutput.close();     // Catch: IOException -> L15
    L17:
        Object r3 = this.mReadyFence;
        monitor-enter(r3);
        this.mReady = false;     // Catch: Throwable -> L22
        this.mHandler = null;     // Catch: Throwable -> L22
        monitor-exit(r3);     // Catch: Throwable -> L22
        return;
    L22:
        th = move-exception;
        throw th;
    L15:
        e = move-exception;
        e.printStackTrace();
        goto L17
    L25:
        th = move-exception;
        throw th;     // Catch: Throwable -> L28
    L28:
        th = move-exception;
        c.e(this, "[Encoder][exception] exception occur, " + th.toString());     // Catch: Throwable -> L43
        c.j(this, "[Encoder][tracer] Encoder thread exiting");
        this.mDataOutput.flush();     // Catch: IOException -> L33
        this.mDataOutput.close();     // Catch: IOException -> L33
    L36:
        monitor-enter(this.mReadyFence);
        this.mReady = false;     // Catch: Throwable -> L40
        this.mHandler = null;     // Catch: Throwable -> L40
        return;
    L40:
        th = move-exception;
        throw th;
    L33:
        e = move-exception;
        e.printStackTrace();
    L43:
        th = move-exception;
        c.j(this, "[Encoder][tracer] Encoder thread exiting");
        this.mDataOutput.flush();     // Catch: IOException -> L47
        this.mDataOutput.close();     // Catch: IOException -> L47
    L50:
        monitor-enter(this.mReadyFence);
        this.mReady = false;     // Catch: Throwable -> L54
        this.mHandler = null;     // Catch: Throwable -> L54
        throw th;
    L54:
        th = move-exception;
        throw th;
    L47:
        e = move-exception;
        e.printStackTrace();
        goto L50
    }

    public void setH264Name(String r1) {
        this.mH264Name = r1;
    }
}
