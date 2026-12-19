package com.ycloud.mediarecord;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.util.Log;
import com.ycloud.gpuimagefilter.filter.e;
import com.ycloud.gpuimagefilter.filter.f;
import com.ycloud.player.annotations.CalledByNative;
import com.ycloud.svplayer.surface.MediacodecVideoDecoderForTransition;
import com.ycloud.toolbox.gles.a;
import com.ycloud.toolbox.gles.utils.d;
import com.ycloud.toolbox.gles.utils.h;
import com.ycloud.toolbox.log.c;
import com.ycloud.toolbox.transition.b;
import com.ycloud.ymrmodel.YYMediaSample;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class VideoGpuFilter {
    public static final String TAG = "VideoGpuFilter";
    private MediacodecVideoDecoderForTransition mCurrentVideoDecoder;
    private int mCurrentVideoIndex;
    private Object mDrawFrameClock;
    private e mFFmpegFilterGroup;
    private String mFilterJson;
    private f mFilterSession;
    private FfmpegGLThread mGlThread;
    private Object mInitReady;
    private String mModelPath;
    private MediacodecVideoDecoderForTransition mNextVideoDecoder;
    private a mOffsreenSurface;
    private int mOutputHeight;
    private int mOutputWidth;
    private ByteBuffer mRGBAByteBuffer;
    private YYMediaSample mSample;
    private h mTexture;
    private List<com.ycloud.api.common.h> mTransitionList;

    private class FfmpegGLThread extends HandlerThread implements Handler.Callback {
        private Handler mHandler;
        final /* synthetic */ VideoGpuFilter this$0;

        FfmpegGLThread(VideoGpuFilter r1, String r2) {
            this.this$0 = r1;
            super(com.yy.base.taskexecutor.hook.f.f(r2, "\u200bcom.ycloud.mediarecord.VideoGpuFilter$FfmpegGLThread"));
        }

        public void drawFrame(long r4) {
            Message r0 = Message.obtain();
            r0.what = 1;
            Bundle r1 = new Bundle();
            r1.putLong("unityPtsUs", r4);
            r0.setData(r1);
            this.mHandler.sendMessage(r0);
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message r3) {
            int r0 = r3.what;
            if (r0 != 1) goto L5;
            long r1 = r3.getData().getLong("unityPtsUs");
            VideoGpuFilter.access$000(this.this$0, r1);
            return false;
        L5:
            if (r0 != 2) goto L7;
            interrupt();
            quit();
            this.this$0.unInitInternal();
            return false;
        L7:
            if (r0 != 3) goto L9;
            boolean r4 = ((Boolean) r3.obj).booleanValue();
            VideoGpuFilter.access$100(this.this$0, r4);
            return false;
        L9:
            if (r0 != 4) goto L20;
            VideoGpuFilter.access$202(this.this$0, null);
            return false;
        L20:
            return false;
        }

        public void init(boolean r3) {
            Message r0 = Message.obtain();
            r0.what = 3;
            r0.obj = Boolean.valueOf(r3);
            this.mHandler.sendMessage(r0);
        }

        public void releaseBuffer() {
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

        public void unInit() {
            this.mHandler.sendEmptyMessage(2);
        }
    }

    static {
    }

    public VideoGpuFilter(int r2, int r3, Context r4, int r5, List<com.ycloud.api.common.h> r6, String r7) {
        this.mDrawFrameClock = new Object();
        this.mTexture = null;
        this.mInitReady = new Object();
        this.mModelPath = r7;
        this.mOutputWidth = r2;
        this.mOutputHeight = r3;
        this.mTransitionList = r6;
        this.mCurrentVideoIndex = -1;
        FfmpegGLThread r8 = new FfmpegGLThread(this, TAG);
        this.mGlThread = r8;
        com.yy.base.taskexecutor.hook.f.h(r8, "\u200bcom.ycloud.mediarecord.VideoGpuFilter").start();
        this.mFilterSession = new f(r5);
        e r9 = new e(r4, this.mFilterSession.b(), this.mGlThread.getLooper());
        this.mFFmpegFilterGroup = r9;
        r9.Q();
        this.mSample = new YYMediaSample();
        this.mRGBAByteBuffer = ByteBuffer.allocateDirect((this.mOutputWidth * this.mOutputHeight) * 4).order(ByteOrder.nativeOrder());
        FfmpegGLThread r10 = this.mGlThread;
        if (r6 != null) goto L5;
    L8:
        boolean r11 = false;
    L9:
        r10.init(r11);
        Object r12 = this.mInitReady;
        monitor-enter(r12);
        this.mInitReady.wait();     // Catch: Throwable -> L13 InterruptedException -> L15
    L17:
        monitor-exit(r12);     // Catch: Throwable -> L13
        Log.e(TAG, "VideoGpuFilter ready");
        return;
    L13:
        th = move-exception;
        throw th;
    L15:
        e = move-exception;
        e.printStackTrace();     // Catch: Throwable -> L13
        goto L17
    L5:
        if (r6.size() == 0) goto L8;
        r11 = true;
        goto L9
    }

    static /* synthetic */ void access$000(VideoGpuFilter r0, long r1) {
        r0.drawFrameInternal(r1);
    }

    static /* synthetic */ void access$100(VideoGpuFilter r0, boolean r1) {
        r0.initInternal(r1);
    }

    static /* synthetic */ ByteBuffer access$202(VideoGpuFilter r0, ByteBuffer r1) {
        r0.mRGBAByteBuffer = r1;
        return r1;
    }

    private void drawFrameInternal(long r9) {
        com.ycloud.toolbox.transition.a r0 = b.c(r9, this.mTransitionList);
        if (r0 != null) goto L52;
        ByteBuffer r3 = this.mRGBAByteBuffer;
        if (r3 != null) goto L37;
        return;
    L37:
        this.mTexture.j(r3, this.mOutputWidth, this.mOutputHeight, 6408, 5121);
        this.mSample.mTextureId = this.mTexture.f();
    L38:
        YYMediaSample r1 = this.mSample;
        r1.mWidth = this.mOutputWidth;
        r1.mHeight = this.mOutputHeight;
        float[] r2 = com.ycloud.toolbox.gles.utils.b.g;
        float[] r4 = r1.mTransform;
        System.arraycopy(r2, 0, r4, 0, r4.length);
        YYMediaSample r5 = this.mSample;
        long r6 = r9 / 1000;
        r5.mTimestampMs = r6;
        if ((r9 % 1000) == 0) goto L41;
        r5.mTimestampMs = r6 + 1;
    L41:
        ByteBuffer r10 = this.mRGBAByteBuffer;
        if (r10 != null) goto L44;
        return;
    L44:
        r5.mRgbaBytes = new byte[r10.remaining()];
        this.mRGBAByteBuffer.get(this.mSample.mRgbaBytes);
        this.mFFmpegFilterGroup.T(this.mSample);
        this.mFFmpegFilterGroup.U(this.mRGBAByteBuffer);
        Object r11 = this.mDrawFrameClock;
        monitor-enter(r11);
        this.mDrawFrameClock.notify();     // Catch: Throwable -> L49
        monitor-exit(r11);     // Catch: Throwable -> L49
        return;
    L49:
        th = move-exception;
        throw th;
    L52:
        int r7 = r0.a;     // Catch: IOException -> L17
        if (r7 == this.mCurrentVideoIndex) goto L20;
        this.mCurrentVideoIndex = r7;     // Catch: IOException -> L17
        MediacodecVideoDecoderForTransition r8 = this.mCurrentVideoDecoder;     // Catch: IOException -> L17
        if (r8 == null) goto L9;
        r8.release();     // Catch: IOException -> L17
    L9:
        MediacodecVideoDecoderForTransition r12 = this.mNextVideoDecoder;     // Catch: IOException -> L17
        if (r12 == null) goto L12;
        this.mCurrentVideoDecoder = r12;     // Catch: IOException -> L17
        r12.resetPosition();     // Catch: IOException -> L17
    L14:
        if ((this.mCurrentVideoIndex + 1) >= this.mTransitionList.size()) goto L20;
        this.mNextVideoDecoder = new MediacodecVideoDecoderForTransition(this.mTransitionList.get(this.mCurrentVideoIndex + 1).a);     // Catch: IOException -> L17
        goto L20
    L12:
        this.mCurrentVideoDecoder = new MediacodecVideoDecoderForTransition(this.mTransitionList.get(this.mCurrentVideoIndex).a);     // Catch: IOException -> L17
    L20:
        if (this.mCurrentVideoDecoder.isDecoderEOS() == true) goto L25;
        if (r0.b <= this.mCurrentVideoDecoder.getCurrentTimeUs()) goto L25;
        this.mCurrentVideoDecoder.decodeFrame();
    L25:
        if (r0.c != (-1)) goto L27;
        this.mSample.mTextureId1 = -1;
    L33:
        this.mSample.mTextureId = this.mCurrentVideoDecoder.getTextureId();
        this.mCurrentVideoDecoder.getTransformMatrix(this.mSample.mTransform);
    L27:
        if (this.mNextVideoDecoder.isDecoderEOS() == true) goto L31;
        if (r0.c <= this.mNextVideoDecoder.getCurrentTimeUs()) goto L31;
        this.mNextVideoDecoder.decodeFrame();
    L31:
        this.mSample.mTextureId1 = this.mNextVideoDecoder.getTextureId();
        this.mNextVideoDecoder.getTransformMatrix(this.mSample.mTransform1);
    L17:
        e = move-exception;
        e.printStackTrace();
        c.d(TAG, "drawFrame:" + e.getMessage());
        goto L20
    }

    private void initInternal(boolean r5) {
        d.a("init begin");
        com.ycloud.toolbox.gles.c r0 = new com.ycloud.toolbox.gles.c();
        this.mOffsreenSurface = r0;
        r0.makeCurrent();
        e r1 = this.mFFmpegFilterGroup;
        if (r1 == null) goto L7;
        r1.R(this.mOutputWidth, this.mOutputHeight, r5, this.mModelPath);
        String r6 = this.mFilterJson;
        if (r6 == null) goto L7;
        this.mFilterSession.c(r6);
    L7:
        this.mTexture = new h();
        Object r7 = this.mInitReady;
        monitor-enter(r7);
        this.mInitReady.notify();     // Catch: Throwable -> L12
        monitor-exit(r7);     // Catch: Throwable -> L12
        return;
    L12:
        th = move-exception;
        throw th;
    }

    @CalledByNative
    public void drawFrame(long r3) {
        Object r0 = this.mDrawFrameClock;
        monitor-enter(r0);
        this.mGlThread.drawFrame(r3);     // Catch: Throwable -> L11
        this.mDrawFrameClock.wait();     // Catch: InterruptedException -> L7 Throwable -> L11
    L9:
        monitor-exit(r0);     // Catch: Throwable -> L11
        return;
    L7:
        e = move-exception;
        e.printStackTrace();     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;
    }

    public void release() {
        this.mGlThread.releaseBuffer();
    }

    public void setBgmMusicRhythmInfo(String r2, int r3) {
        this.mFFmpegFilterGroup.P(r2, r3);
    }

    public void setMediaInfoRequireListener(com.ycloud.api.videorecord.d r2) {
        e r0 = this.mFFmpegFilterGroup;
        if (r0 == null) goto L6;
        r0.N(r2);
        return;
    }

    @CalledByNative
    public void unInit() {
        this.mGlThread.unInit();
    }

    public void unInitInternal() {
        String r0 = TAG;
        c.l(r0, "uninit begin");
        e r1 = this.mFFmpegFilterGroup;
        if (r1 == null) goto L5;
        r1.destroy();
        com.ycloud.gpuimagefilter.filter.h.r().H(this.mFFmpegFilterGroup, this.mFilterSession.b());
        this.mFFmpegFilterGroup = null;
    L5:
        this.mFilterSession = null;
        h r2 = this.mTexture;
        if (r2 == null) goto L8;
        r2.d();
        this.mTexture = null;
    L8:
        a r3 = this.mOffsreenSurface;
        if (r3 == null) goto L11;
        r3.release();
        this.mOffsreenSurface = null;
    L11:
        c.l(r0, "uninit end");
    }
}
