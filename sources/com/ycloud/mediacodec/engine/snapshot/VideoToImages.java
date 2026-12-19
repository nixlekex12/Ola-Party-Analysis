package com.ycloud.mediacodec.engine.snapshot;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.SurfaceTexture;
import android.media.MediaCodec;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.opengl.GLES20;
import android.os.Handler;
import android.util.Log;
import com.ycloud.mediacodec.engine.OutputSurface;
import com.ycloud.toolbox.gles.a;
import com.ycloud.toolbox.gles.c;
import com.ycloud.toolbox.gles.utils.e;
import com.yy.base.taskexecutor.hook.b;
import com.yy.base.taskexecutor.hook.f;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes4.dex */
@TargetApi(18)
public class VideoToImages {
    private static final String TAG = "VideoToImages";
    private MediaFormat mActualOutputFormat;
    private final MediaCodec.BufferInfo mBufferInfo;
    private ByteBuffer mByteBuffer;
    private MediaCodec mDecoder;
    private ByteBuffer[] mDecoderInputBuffers;
    private OutputSurface mDecoderOutputSurfaceWrapper;
    private boolean mDecoderStarted;
    private a mEncoderInputOffcreenSurface;
    private final MediaExtractor mExtractor;
    private e mFrameBuffer;
    int mHeight;
    private boolean mIsDecoderEOS;
    private boolean mIsExtractorEOS;
    private long mLastSnapshotTime;
    private int mRotation;
    Handler mSaveHandler;
    private int mSnapIndex;
    private float mSnapshotFrequency;
    private String mSnapshotPath;
    private SurfaceTexture mSurfaceTexture;
    private final int mTrackIndex;
    int mWidth;
    private long mWrittenPresentationTimeUs;

    static {
    }

    public VideoToImages(MediaExtractor r3, int r4, int r5) {
        this.mBufferInfo = new MediaCodec.BufferInfo();
        this.mLastSnapshotTime = 0;
        this.mFrameBuffer = null;
        this.mExtractor = r3;
        this.mTrackIndex = r4;
        this.mRotation = r5;
    }

    static /* synthetic */ int access$000(VideoToImages r0) {
        return r0.mSnapIndex;
    }

    static /* synthetic */ int access$008(VideoToImages r2) {
        int r0 = r2.mSnapIndex;
        r2.mSnapIndex = r0 + 1;
        return r0;
    }

    static /* synthetic */ String access$100(VideoToImages r0) {
        return r0.mSnapshotPath;
    }

    static /* synthetic */ String access$200() {
        return TAG;
    }

    private int drainDecoder(long r5) {
        boolean r1 = false;
        if (this.mIsDecoderEOS == false) goto L5;
        return 0;
    L5:
        int r6 = this.mDecoder.dequeueOutputBuffer(this.mBufferInfo, r5);
        if (r6 != (-3)) goto L8;
    L31:
        return 1;
    L8:
        if (r6 == (-2)) goto L31;
        if (r6 == (-1)) goto L30;
        MediaCodec.BufferInfo r7 = this.mBufferInfo;
        if ((r7.flags & 4) == 0) goto L15;
        this.mIsDecoderEOS = true;
        r7.size = 0;
    L15:
        if (r7.size <= 0) goto L17;
        r1 = true;
    L17:
        this.mDecoder.releaseOutputBuffer(r6, r1);
        if (r1 == false) goto L32;
        this.mDecoderOutputSurfaceWrapper.awaitNewImage();
        if (this.mFrameBuffer != null) goto L22;
        this.mFrameBuffer = new e(this.mWidth, this.mHeight);
    L22:
        this.mFrameBuffer.a();
        OutputSurface r8 = this.mDecoderOutputSurfaceWrapper;
        int r9 = this.mWidth;
        int r0 = this.mHeight;
        r8.drawImage(r9, r0, r9, r0);
        this.mEncoderInputOffcreenSurface.setPresentationTime(this.mBufferInfo.presentationTimeUs * 1000);
        long r10 = this.mLastSnapshotTime;
        if (r10 != 0) goto L25;
    L26:
        this.mLastSnapshotTime = this.mBufferInfo.presentationTimeUs;
        takePicture();
    L27:
        this.mEncoderInputOffcreenSurface.swapBuffers();
        this.mFrameBuffer.l();
        return 2;
    L25:
        if ((this.mBufferInfo.presentationTimeUs - r10) <= (1000000.0d / ((double) this.mSnapshotFrequency))) goto L27;
    L32:
        return 2;
    L30:
        return 0;
    }

    private int drainExtractor(long r11) {
        if (this.mIsExtractorEOS == false) goto L5;
        return 0;
    L5:
        int r0 = this.mExtractor.getSampleTrackIndex();
        if (r0 >= 0) goto L8;
    L10:
        int r4 = this.mDecoder.dequeueInputBuffer(r11);
        if (r4 >= 0) goto L14;
        return 0;
    L14:
        if (r0 >= 0) goto L17;
        this.mIsExtractorEOS = true;
        this.mDecoder.queueInputBuffer(r4, 0, 0, 0, 4);
        return 0;
    L17:
        int r6 = this.mExtractor.readSampleData(this.mDecoderInputBuffers[r4], 0);
        if ((this.mExtractor.getSampleFlags() & 1) == 0) goto L20;
        int r9 = 1;
    L21:
        this.mDecoder.queueInputBuffer(r4, 0, r6, this.mExtractor.getSampleTime(), r9);
        this.mExtractor.advance();
        return 2;
    L20:
        r9 = 0;
        goto L21
    L8:
        if (r0 == this.mTrackIndex) goto L10;
        return 0;
    }

    private void saveToFile(final Bitmap r3) {
        this.mSaveHandler.post(new AnonymousClass1(this, r3));
    }

    private static Bitmap transformBitmap(Bitmap r8, int r9) {
        Matrix r6 = new Matrix();
        r6.setValues(new float[]{1.0f, 0.0f, 0.0f, 0.0f, -1.0f, 0.0f, 0.0f, 0.0f, 1.0f});
        r6.postRotate(r9, r8.getWidth() / 2, r8.getHeight() / 2);
        return Bitmap.createBitmap(r8, 0, 0, r8.getWidth(), r8.getHeight(), r6, true);
    }

    public MediaFormat getDeterminedFormat() {
        return this.mActualOutputFormat;
    }

    public long getWrittenPresentationTimeUs() {
        return this.mWrittenPresentationTimeUs;
    }

    public boolean isFinished() {
        return this.mIsDecoderEOS;
    }

    public void release() {
        e r0 = this.mFrameBuffer;
        if (r0 == null) goto L5;
        r0.d();
        this.mFrameBuffer = null;
    L5:
        OutputSurface r1 = this.mDecoderOutputSurfaceWrapper;
        if (r1 == null) goto L8;
        r1.release();
        this.mDecoderOutputSurfaceWrapper = null;
    L8:
        a r2 = this.mEncoderInputOffcreenSurface;
        if (r2 == null) goto L11;
        r2.release();
        this.mEncoderInputOffcreenSurface = null;
    L11:
        MediaCodec r3 = this.mDecoder;
        if (r3 != null) goto L14;
    L17:
        Handler r4 = this.mSaveHandler;
        if (r4 == null) goto L21;
        r4.getLooper().quit();
        return;
    L21:
        return;
    L14:
        if (this.mDecoderStarted == false) goto L16;
        r3.stop();
    L16:
        this.mDecoder.release();
        this.mDecoder = null;
        goto L17
    }

    public void setup() {
        this.mExtractor.selectTrack(this.mTrackIndex);
        c r0 = new c();
        this.mEncoderInputOffcreenSurface = r0;
        r0.makeCurrent();
        MediaFormat r1 = this.mExtractor.getTrackFormat(this.mTrackIndex);
        this.mWidth = r1.getInteger("width");
        this.mHeight = r1.getInteger("height");
        if (r1.containsKey("rotation-degrees") == false) goto L5;
        r1.setInteger("rotation-degrees", 0);
    L5:
        this.mDecoderOutputSurfaceWrapper = new OutputSurface();
        MediaCodec r2 = MediaCodec.createDecoderByType(r1.getString("mime"));     // Catch: IOException -> L14
        this.mDecoder = r2;     // Catch: IOException -> L14
        r2.configure(r1, this.mDecoderOutputSurfaceWrapper.getSurface(), null, 0);
        this.mDecoder.start();
        this.mDecoderStarted = true;
        this.mDecoderInputBuffers = this.mDecoder.getInputBuffers();
        this.mSnapIndex = 0;
        this.mLastSnapshotTime = 0;
        File r3 = new File(this.mSnapshotPath);
        if (r3.exists() == true) goto L10;
    L11:
        r3.mkdirs();
    L12:
        b r4 = new b("ymrsdk_" + VideoToImages.class.getSimpleName(), "\u200bcom.ycloud.mediacodec.engine.snapshot.VideoToImages", "com.ycloud.mediacodec.engine.snapshot.VideoToImages#setup");
        f.h(r4, "\u200bcom.ycloud.mediacodec.engine.snapshot.VideoToImages").start();
        this.mSaveHandler = new Handler(r4.getLooper());
        return;
    L10:
        if (r3.isDirectory() == true) goto L12;
    L14:
        e = move-exception;
        throw new IllegalStateException(e);
    }

    public boolean stepPipeline() {
        boolean r0 = false;
    L3:
        int r3 = drainDecoder(0);
        if (r3 == 0) goto L6;
        r0 = true;
    L6:
        if (r3 == 1) goto L3;
    L8:
        if (drainExtractor(0) == 0) goto L10;
        r0 = true;
        goto L8
    L10:
        return r0;
    }

    public void takePicture() {
    L7:
        th = move-exception;
        Log.e(TAG, "takePicture error:" + th.toString());
        return;
    L3:
        if (this.mByteBuffer != null) goto L5;
        this.mByteBuffer = ByteBuffer.allocateDirect((this.mWidth * this.mHeight) * 4);     // Catch: Throwable -> L7
    L5:
        this.mByteBuffer.clear();     // Catch: Throwable -> L7
        this.mByteBuffer.order(ByteOrder.LITTLE_ENDIAN);     // Catch: Throwable -> L7
        GLES20.glReadPixels(0, 0, this.mWidth, this.mHeight, 6408, 5121, this.mByteBuffer);     // Catch: Throwable -> L7
        Bitmap r0 = Bitmap.createBitmap(this.mWidth, this.mHeight, Bitmap.Config.ARGB_8888);     // Catch: Throwable -> L7
        r0.copyPixelsFromBuffer(this.mByteBuffer);     // Catch: Throwable -> L7
        Bitmap r1 = transformBitmap(r0, this.mRotation);     // Catch: Throwable -> L7
        r0.recycle();     // Catch: Throwable -> L7
        saveToFile(r1);     // Catch: Throwable -> L7
    }
}
