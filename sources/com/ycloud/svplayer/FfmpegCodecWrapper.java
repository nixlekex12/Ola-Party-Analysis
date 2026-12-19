package com.ycloud.svplayer;

import android.annotation.TargetApi;
import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.view.Surface;
import com.ycloud.toolbox.gles.b;
import com.ycloud.toolbox.gles.core.f;
import com.ycloud.toolbox.gles.d;
import com.ycloud.toolbox.gles.render.h;
import com.ycloud.toolbox.log.c;
import com.ycloud.toolbox.video.a;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes5.dex */
@TargetApi(17)
public class FfmpegCodecWrapper implements ICodec {
    private static int BUFFER_POOL_SIZE = 2;
    private static final String TAG = "FfmpegCodecWrapper";
    private byte[] mBytes;
    protected AtomicReference<Callback> mCallbacker;
    private boolean mConfigured;
    private f mEglCore;
    private NativeFfmpeg.Callback mExtFormatCallback;
    private FfmpegDecoderThread mFfmpegDecoderThread;
    private Object mFlushLock;
    private MediaFormat mFormat;
    private Handler mGLHandler;
    FfmpegBufferInfoPool mInputFfmpegBufferPool;
    private MediaInfo mMediaInfo;
    private NativeFfmpeg mNativeFfmpeg;
    FfmpegBufferInfoPool mOutputFfmpegBufferPool;
    private Object mReleaseLock;
    private Surface mSurface;
    private boolean mUseNativeWindow;
    private b mWindowSurface;
    private h mYuvToRgbRenderer;

    public interface Callback {
        void onError(int r1, String r2);
    }

    public static final class FfmpegBufferInfo {
        ByteBuffer buf;
        public int flags;
        public int index;
        public int offset;
        public long presentationTimeUs;
        public int size;

        public FfmpegBufferInfo() {
        }

        public void clear() {
            this.offset = 0;
            this.size = 0;
            this.presentationTimeUs = 0;
            this.flags = 0;
            this.buf.clear();
        }

        public void release() {
            this.buf = null;
        }
    }

    private class FfmpegBufferInfoPool {
        private int mBufSize;
        private int mCapacity;
        private ArrayList<FfmpegBufferInfo> mFfmpegBufferInfoArray;
        private ConcurrentLinkedQueue<Integer> mUnusedIndexQueue;
        private ConcurrentLinkedQueue<Integer> mUsedIndexQueue;
        final /* synthetic */ FfmpegCodecWrapper this$0;

        FfmpegBufferInfoPool(FfmpegCodecWrapper r3, int r4, int r5) {
            this.this$0 = r3;
            this.mCapacity = r4;
            this.mBufSize = r5;
            this.mFfmpegBufferInfoArray = new ArrayList();
            this.mUnusedIndexQueue = new ConcurrentLinkedQueue();
            this.mUsedIndexQueue = new ConcurrentLinkedQueue();
            int r6 = 0;
        L4:
            if (r6 >= this.mCapacity) goto L6;
            FfmpegBufferInfo r7 = new FfmpegBufferInfo();
            r7.index = r6;
            ByteBuffer r0 = ByteBuffer.allocateDirect(r5);
            r0.order(ByteOrder.nativeOrder());
            r0.clear();
            r7.buf = r0;
            this.mFfmpegBufferInfoArray.add(r7);
            this.mUnusedIndexQueue.add(new Integer(r6));
            r6 = r6 + 1;
            goto L4
        }

        public int dequeueUnusedByteBuffer() {
            if (this.mUnusedIndexQueue.size() > 0) goto L5;
            return -1;
        L5:
            return this.mUnusedIndexQueue.poll().intValue();
        }

        public int dequeueUsedByteBuffer() {
            if (this.mUsedIndexQueue.size() > 0) goto L5;
            return -1;
        L5:
            return this.mUsedIndexQueue.poll().intValue();
        }

        public FfmpegBufferInfo getFfmpegBufferInfo(int r2) {
            return this.mFfmpegBufferInfoArray.get(r2);
        }

        public int getUnusedBufferSize() {
            return this.mUnusedIndexQueue.size();
        }

        public int getUsedBufferSize() {
            return this.mUsedIndexQueue.size();
        }

        public void queueUnusedByteBuffer(int r3) {
            this.mFfmpegBufferInfoArray.get(r3).clear();
            this.mUnusedIndexQueue.add(new Integer(r3));
        }

        public void queueUsedByteBuffer(int r3) {
            this.mUsedIndexQueue.add(new Integer(r3));
        }

        public void release() {
            this.mUsedIndexQueue.clear();
            this.mUnusedIndexQueue.clear();
            int r0 = 0;
        L4:
            if (r0 >= this.mCapacity) goto L9;
            FfmpegBufferInfo r1 = this.mFfmpegBufferInfoArray.get(r0);
            if (r1 == null) goto L8;
            r1.clear();
            r1.release();
        L8:
            r0 = r0 + 1;
            goto L4
        }

        public void reset() {
            this.mUsedIndexQueue.clear();
            this.mUnusedIndexQueue.clear();
            int r0 = 0;
        L4:
            if (r0 >= this.mCapacity) goto L9;
            FfmpegBufferInfo r1 = this.mFfmpegBufferInfoArray.get(r0);
            if (r1 == null) goto L8;
            r1.clear();
        L8:
            this.mUnusedIndexQueue.add(new Integer(r0));
            r0 = r0 + 1;
            goto L4
        }
    }

    private class FfmpegDecoderThread extends HandlerThread implements Handler.Callback {
        private Handler mHandler;
        final /* synthetic */ FfmpegCodecWrapper this$0;

        FfmpegDecoderThread(FfmpegCodecWrapper r1, String r2) {
            this.this$0 = r1;
            super(com.yy.base.taskexecutor.hook.f.f(r2, "\u200bcom.ycloud.svplayer.FfmpegCodecWrapper$FfmpegDecoderThread"));
        }

        private void decodeFrameInternal() {
            FfmpegBufferInfoPool r0 = this.this$0.mInputFfmpegBufferPool;
            if (r0 != null) goto L5;
        L33:
            this.mHandler.sendEmptyMessageDelayed(1, 10);
            return;
        L5:
            if (r0.getUsedBufferSize() <= 0) goto L33;
            FfmpegBufferInfoPool r1 = this.this$0.mOutputFfmpegBufferPool;
            if (r1 == null) goto L33;
            if (r1.getUnusedBufferSize() <= 0) goto L33;
            int r2 = this.this$0.mInputFfmpegBufferPool.dequeueUsedByteBuffer();
            int r3 = this.this$0.mOutputFfmpegBufferPool.dequeueUnusedByteBuffer();
            FfmpegBufferInfo r4 = this.this$0.mInputFfmpegBufferPool.getFfmpegBufferInfo(r2);
            FfmpegBufferInfo r5 = this.this$0.mOutputFfmpegBufferPool.getFfmpegBufferInfo(r3);
            if (r4 == null) goto L32;
            if (r5 == null) goto L35;
            NativeFfmpeg r6 = FfmpegCodecWrapper.access$600(this.this$0);
            ByteBuffer r7 = r4.buf;
            ByteBuffer r8 = r5.buf;
            if ((r4.flags & 1) == 0) goto L17;
            boolean r9 = true;
        L18:
            int r10 = r6.decode(r7, r8, r9);
            if (r10 < 0) goto L21;
            if (r10 != 0) goto L29;
            c.l(FfmpegCodecWrapper.access$400(), "mNativeFfmpeg decoder null");
        L28:
            this.this$0.mOutputFfmpegBufferPool.queueUnusedByteBuffer(r3);
        L31:
            this.this$0.mInputFfmpegBufferPool.queueUnusedByteBuffer(r4.index);
            this.mHandler.sendEmptyMessage(1);
            return;
        L29:
            if (r10 <= 0) goto L31;
            r5.offset = 0;
            r5.presentationTimeUs = r4.presentationTimeUs;
            r5.size = r5.buf.limit();
            r5.flags = r4.flags;
            this.this$0.mOutputFfmpegBufferPool.queueUsedByteBuffer(r3);
            goto L31
        L21:
            if (r10 != (-1)) goto L24;
            c.e(FfmpegCodecWrapper.access$400(), "mNativeFfmpeg decoder error");
            FfmpegCodecWrapper.access$700(this.this$0, -8, "ffmpeg codec wrapper decoder error");
            goto L31
        L24:
            if (r10 != (-2)) goto L31;
            c.v(FfmpegCodecWrapper.access$400(), "capacity of output buffer is not enough. retry with new buffer.");
            goto L28
        L17:
            r9 = false;
            goto L18
        L35:
            return;
        }

        private void flushInternal() {
            Object r0 = FfmpegCodecWrapper.access$300(this.this$0);
            monitor-enter(r0);
            this.this$0.mInputFfmpegBufferPool.reset();     // Catch: Throwable -> L7
            this.this$0.mOutputFfmpegBufferPool.reset();     // Catch: Throwable -> L7
            FfmpegCodecWrapper.access$300(this.this$0).notify();     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return;
        L7:
            th = move-exception;
            throw th;
        }

        private void releaseInternal() {
            c.e(FfmpegCodecWrapper.access$400(), "releaseInternal");
            Object r0 = FfmpegCodecWrapper.access$500(this.this$0);
            monitor-enter(r0);
            FfmpegCodecWrapper.access$600(this.this$0).destroy();     // Catch: Throwable -> L13
            FfmpegBufferInfoPool r1 = this.this$0.mInputFfmpegBufferPool;     // Catch: Throwable -> L13
            if (r1 == null) goto L7;
            r1.release();     // Catch: Throwable -> L13
        L7:
            FfmpegCodecWrapper r2 = this.this$0;     // Catch: Throwable -> L13
            r2.mInputFfmpegBufferPool = null;     // Catch: Throwable -> L13
            FfmpegBufferInfoPool r3 = r2.mOutputFfmpegBufferPool;     // Catch: Throwable -> L13
            if (r3 == null) goto L10;
            r3.release();     // Catch: Throwable -> L13
        L10:
            FfmpegCodecWrapper r4 = this.this$0;     // Catch: Throwable -> L13
            r4.mOutputFfmpegBufferPool = null;     // Catch: Throwable -> L13
            FfmpegCodecWrapper.access$500(r4).notify();     // Catch: Throwable -> L13
            monitor-exit(r0);     // Catch: Throwable -> L13
            return;
        L13:
            th = move-exception;
            throw th;
        }

        public void flush() {
            this.mHandler.sendEmptyMessage(2);
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message r3) {
            int r4 = r3.what;
            if (r4 != 1) goto L5;
            decodeFrameInternal();
        L15:
            return true;
        L5:
            if (r4 != 2) goto L7;
            flushInternal();
            goto L15
        L7:
            if (r4 != 3) goto L9;
            this.mHandler.removeMessages(1);
            goto L15
        L9:
            if (r4 != 4) goto L15;
            releaseInternal();
            goto L15
        }

        public void release() {
            this.mHandler.sendEmptyMessage(4);
        }

        @Override // java.lang.Thread
        public synchronized void start() {
            monitor-enter(this);
            super.start();     // Catch: Throwable -> L6
            this.mHandler = new Handler(getLooper(), this);     // Catch: Throwable -> L6
            monitor-exit(this);
            return;
        L6:
            th = move-exception;
            throw th;
        }

        public void startDecode() {
            this.mHandler.sendEmptyMessage(1);
        }

        public void stopDecode() {
            this.mHandler.sendEmptyMessage(3);
        }
    }

    static {
    }

    public FfmpegCodecWrapper(f r3, boolean r4, NativeFfmpeg.Callback r5) {
        this.mCallbacker = new AtomicReference(null);
        this.mBytes = null;
        this.mEglCore = r3;
        this.mGLHandler = new Handler();
        this.mNativeFfmpeg = new NativeFfmpeg();
        this.mUseNativeWindow = r4;
        this.mExtFormatCallback = r5;
        String r6 = TAG;
        c.l(r6, "FfmpegCodecWrapper mUseNativeWindow " + this.mUseNativeWindow);
        this.mNativeFfmpeg.setCallback(new AnonymousClass1(this));
        FfmpegDecoderThread r7 = new FfmpegDecoderThread(this, r6);
        this.mFfmpegDecoderThread = r7;
        com.yy.base.taskexecutor.hook.f.h(r7, "\u200bcom.ycloud.svplayer.FfmpegCodecWrapper").start();
        this.mFlushLock = new Object();
        this.mReleaseLock = new Object();
        this.mConfigured = false;
    }

    static /* synthetic */ MediaInfo access$002(FfmpegCodecWrapper r0, MediaInfo r1) {
        r0.mMediaInfo = r1;
        return r1;
    }

    static /* synthetic */ NativeFfmpeg.Callback access$100(FfmpegCodecWrapper r0) {
        return r0.mExtFormatCallback;
    }

    static /* synthetic */ Handler access$200(FfmpegCodecWrapper r0) {
        return r0.mGLHandler;
    }

    static /* synthetic */ Object access$300(FfmpegCodecWrapper r0) {
        return r0.mFlushLock;
    }

    static /* synthetic */ String access$400() {
        return TAG;
    }

    static /* synthetic */ Object access$500(FfmpegCodecWrapper r0) {
        return r0.mReleaseLock;
    }

    static /* synthetic */ NativeFfmpeg access$600(FfmpegCodecWrapper r0) {
        return r0.mNativeFfmpeg;
    }

    static /* synthetic */ void access$700(FfmpegCodecWrapper r0, int r1, String r2) {
        r0.onError(r1, r2);
    }

    private void onError(int r2, String r3) {
        Callback r0 = this.mCallbacker.get();
        if (r0 == null) goto L6;
        r0.onError(r2, r3);
        return;
    }

    private void releaseWindowSurface() {
        b r0 = this.mWindowSurface;
        if (r0 != null) goto L5;
        return;
    L5:
        if (this.mYuvToRgbRenderer == null) goto L9;
        r0.makeCurrent();
        this.mYuvToRgbRenderer.a();
        this.mYuvToRgbRenderer = null;
        this.mWindowSurface.c(false);
        this.mWindowSurface = null;
        return;
    }

    @Override // com.ycloud.svplayer.ICodec
    public void configure(MediaFormat r2, Surface r3, MediaCrypto r4, int r5) {
        this.mFormat = r2;
        int r6 = a.a(r2);
        if (this.mNativeFfmpeg.create(r6, r2) >= 0) goto L5;
        c.e(TAG, "create ffmpeg decoder failed!!!");
        onError(-7, "ffmpeg codec wrapper create decoder failed.");
    L5:
        this.mInputFfmpegBufferPool = new FfmpegBufferInfoPool(this, BUFFER_POOL_SIZE, (getVideoWidth() * getVideoHeight()) * 4);
        this.mOutputFfmpegBufferPool = new FfmpegBufferInfoPool(this, BUFFER_POOL_SIZE, (getVideoWidth() * getVideoHeight()) * 2);
        this.mSurface = r3;
        if (this.mUseNativeWindow == false) goto L8;
    L12:
        this.mConfigured = true;
        c.l(TAG, "configure finish");
        return;
    L8:
        if (this.mEglCore == null) goto L10;
        d r7 = new d(this.mSurface, this.mEglCore);
    L11:
        this.mWindowSurface = r7;
        this.mWindowSurface.makeCurrent();
        h r8 = new h();
        this.mYuvToRgbRenderer = r8;
        r8.x(0, com.ycloud.toolbox.yuv.a.a);
        this.mYuvToRgbRenderer.j(true);
        goto L12
    L10:
        r7 = new d(this.mSurface);
        goto L11
    }

    @Override // com.ycloud.svplayer.ICodec
    public int dequeueInputBuffer(long r1) {
        return this.mInputFfmpegBufferPool.dequeueUnusedByteBuffer();
    }

    @Override // com.ycloud.svplayer.ICodec
    public int dequeueOutputBuffer(MediaCodec.BufferInfo r3, long r4) {
        int r5 = this.mOutputFfmpegBufferPool.dequeueUsedByteBuffer();
        if (r5 == (-1)) goto L6;
        FfmpegBufferInfo r6 = this.mOutputFfmpegBufferPool.getFfmpegBufferInfo(r5);
        r3.offset = r6.offset;
        r3.presentationTimeUs = r6.presentationTimeUs;
        r3.size = r6.size;
        r3.flags = r6.flags;
        return r5;
    L6:
        return -1;
    }

    @Override // com.ycloud.svplayer.ICodec
    public void flush() {
        c.l(TAG, "flush");
        if (this.mConfigured == false) goto L16;
        Object r0 = this.mFlushLock;
        monitor-enter(r0);
        this.mFfmpegDecoderThread.flush();     // Catch: Throwable -> L13
        this.mFlushLock.wait();     // Catch: InterruptedException -> L9 Throwable -> L13
    L11:
        monitor-exit(r0);     // Catch: Throwable -> L13
        return;
    L9:
        e = move-exception;
        e.printStackTrace();     // Catch: Throwable -> L13
        c.e(TAG, "flush error," + e.getMessage());     // Catch: Throwable -> L13
    L13:
        th = move-exception;
        throw th;
    }

    @Override // com.ycloud.svplayer.ICodec
    public MediaCodecInfo getCodecInfo() {
        return null;
    }

    @Override // com.ycloud.svplayer.ICodec
    public ByteBuffer getInputBuffer(int r2) {
        return this.mInputFfmpegBufferPool.getFfmpegBufferInfo(r2).buf;
    }

    @Override // com.ycloud.svplayer.ICodec
    @Deprecated
    public ByteBuffer[] getInputBuffers() {
        return null;
    }

    @Override // com.ycloud.svplayer.ICodec
    public String getName() {
        return "FfmpegCodecWrapper";
    }

    @Override // com.ycloud.svplayer.ICodec
    public ByteBuffer getOutputBuffer(int r2) {
        return this.mOutputFfmpegBufferPool.getFfmpegBufferInfo(r2).buf;
    }

    @Override // com.ycloud.svplayer.ICodec
    @Deprecated
    public ByteBuffer[] getOutputBuffers() {
        return null;
    }

    @Override // com.ycloud.svplayer.ICodec
    public MediaFormat getOutputFormat() {
        return null;
    }

    public int getVideoHeight() {
        if (this.mFormat.containsKey("height") == true) goto L5;
        return 0;
    L5:
        MediaFormat r0 = this.mFormat;
        if (r0 != null) goto L8;
        return 0;
    L8:
        return r0.getInteger("height");
    }

    public int getVideoRotation(MediaFormat r4) {
        int r1 = 0;
        if (r4 != null) goto L12;
    L9:
        if (r1 < 0) goto L11;
        return r1;
    L11:
        return r1 + 360;
    L12:
    L8:
        c.e(TAG, "get rotation-degrees fail");
        goto L9
    L5:
        if (r4.containsKey("rotation-degrees") == false) goto L9;
        r1 = r4.getInteger("rotation-degrees");     // Catch: Exception -> L8
        goto L9
    }

    public int getVideoWidth() {
        if (this.mFormat.containsKey("width") == true) goto L5;
        return 0;
    L5:
        MediaFormat r0 = this.mFormat;
        if (r0 != null) goto L8;
        return 0;
    L8:
        return r0.getInteger("width");
    }

    @Override // com.ycloud.svplayer.ICodec
    public void queueInputBuffer(int r2, int r3, int r4, long r5, int r7) {
        FfmpegBufferInfo r0 = this.mInputFfmpegBufferPool.getFfmpegBufferInfo(r2);
        if (r0 != null) goto L5;
        return;
    L5:
        r0.index = r2;
        r0.presentationTimeUs = r5;
        r0.offset = r3;
        r0.size = r4;
        r0.flags = r7;
        this.mInputFfmpegBufferPool.getFfmpegBufferInfo(r2).buf.position(this.mInputFfmpegBufferPool.getFfmpegBufferInfo(r2).buf.limit());
        this.mInputFfmpegBufferPool.queueUsedByteBuffer(r2);
    }

    @Override // com.ycloud.svplayer.ICodec
    public void release() {
        c.e(TAG, "release");
        releaseWindowSurface();
        this.mBytes = null;
        Object r0 = this.mReleaseLock;
        monitor-enter(r0);
        this.mFfmpegDecoderThread.release();     // Catch: Throwable -> L12
        this.mReleaseLock.wait();     // Catch: InterruptedException -> L7 Throwable -> L12
    L9:
        monitor-exit(r0);     // Catch: Throwable -> L12
        this.mConfigured = false;
        return;
    L7:
        e = move-exception;
        e.printStackTrace();     // Catch: Throwable -> L12
        c.e(TAG, "release error," + e.getMessage());     // Catch: Throwable -> L12
    L12:
        th = move-exception;
        throw th;
    }

    @Override // com.ycloud.svplayer.ICodec
    public void releaseOutputBuffer(int r8, boolean r9) {
        if (r9 == false) goto L21;
        FfmpegBufferInfo r10 = this.mOutputFfmpegBufferPool.getFfmpegBufferInfo(r8);
        if (r10 != null) goto L7;
        return;
    L7:
        if (this.mUseNativeWindow == true) goto L12;
        this.mWindowSurface.makeCurrent();
        MediaInfo r0 = this.mMediaInfo;
        if (r0 == null) goto L11;
        this.mYuvToRgbRenderer.w(r0.width, r0.height, r0.planeWidth, r0.planeHeight, r10.buf);
    L11:
        this.mWindowSurface.swapBuffers();
        goto L21
    L12:
        releaseWindowSurface();
        MediaInfo r1 = this.mMediaInfo;
        if (r1 != null) goto L15;
        return;
    L15:
        byte[] r2 = this.mBytes;
        if (r2 != null) goto L18;
    L19:
        this.mBytes = new byte[r1.dataLen];
    L20:
        r10.buf.get(this.mBytes, 0, r1.dataLen);
        NativeFfmpeg r11 = this.mNativeFfmpeg;
        byte[] r3 = this.mBytes;
        MediaInfo r4 = this.mMediaInfo;
        r11.nativeUploadToTex(r3, r4.planeWidth, r4.planeHeight, this.mSurface);
        goto L21
    L18:
        if (r2.length == r1.dataLen) goto L20;
    L21:
        this.mOutputFfmpegBufferPool.queueUnusedByteBuffer(r8);
    }

    @Override // com.ycloud.svplayer.ICodec
    public void reset() {
        flush();
    }

    public void setCallback(Callback r2) {
        this.mCallbacker.set(r2);
    }

    @Override // com.ycloud.svplayer.ICodec
    public void start() {
        this.mFfmpegDecoderThread.startDecode();
    }

    @Override // com.ycloud.svplayer.ICodec
    public void stop() {
        c.l(TAG, "stop decode");
        flush();
        this.mFfmpegDecoderThread.stopDecode();
    }
}
