package com.ycloud.mediacodec.engine;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.media.MediaCodec;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.media.MediaMetadataRetriever;
import android.opengl.GLES20;
import android.util.Log;
import com.ycloud.mediacodec.utils.MediaExtractorUtils;
import com.ycloud.toolbox.gles.a;
import com.ycloud.toolbox.gles.c;
import com.yy.base.taskexecutor.hook.f;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes4.dex */
@TargetApi(18)
public class FramesExtractorInternal implements Runnable {
    private static final String TAG = null;
    private MediaFormat mActualOutputFormat;
    private final MediaCodec.BufferInfo mBufferInfo;
    private ByteBuffer mByteBuffer;
    private MediaCodec mDecoder;
    private ByteBuffer[] mDecoderInputBuffers;
    private OutputSurface mDecoderOutputSurfaceWrapper;
    private boolean mDecoderStarted;
    private long mDurationUs;
    private MediaExtractor mExtractor;
    int mHeight;
    private boolean mIsDecoderEOS;
    private boolean mIsExtractorEOS;
    private a mOffscreenSurface;
    String mOutpath;
    private volatile float mProgress;
    private MediaTranscoderEngine.ProgressCallback mProgressCallback;
    private int mSnapIndex;
    private int mTrackIndex;
    String mVideoFilePath;
    int mWidth;
    private long mWrittenPresentationTimeUs;

    static {
        TAG = FramesExtractorInternal.class.getSimpleName();
    }

    public FramesExtractorInternal(String r2, String r3) {
        this.mBufferInfo = new MediaCodec.BufferInfo();
        this.mVideoFilePath = r2;
        this.mOutpath = r3;
        this.mSnapIndex = 0;
    }

    private int drainDecoder(long r4) {
        boolean r1 = false;
        if (this.mIsDecoderEOS == false) goto L5;
        return 0;
    L5:
        int r5 = this.mDecoder.dequeueOutputBuffer(this.mBufferInfo, r4);
        if (r5 != (-3)) goto L8;
    L23:
        return 1;
    L8:
        if (r5 == (-2)) goto L23;
        if (r5 == (-1)) goto L22;
        MediaCodec.BufferInfo r6 = this.mBufferInfo;
        if ((r6.flags & 4) == 0) goto L15;
        this.mIsDecoderEOS = true;
        r6.size = 0;
    L15:
        if (r6.size <= 0) goto L17;
        r1 = true;
    L17:
        this.mDecoder.releaseOutputBuffer(r5, r1);
        if (r1 == false) goto L24;
        this.mDecoderOutputSurfaceWrapper.awaitNewImage();
        OutputSurface r7 = this.mDecoderOutputSurfaceWrapper;
        int r8 = this.mWidth;
        int r0 = this.mHeight;
        r7.drawImage(r8, r0, r8, r0);
        this.mWrittenPresentationTimeUs = this.mBufferInfo.presentationTimeUs * 1000;
        this.mOffscreenSurface.swapBuffers();
        takePicture();
        return 2;
    L24:
        return 2;
    L22:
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

    private void eglInit() {
        c r0 = new c(null, 1);
        this.mOffscreenSurface = r0;
        r0.makeCurrent();
    }

    private void runPipelines() {
        if (this.mDurationUs > 0) goto L7;
        this.mProgress = -1.0f;
        MediaTranscoderEngine.ProgressCallback r1 = this.mProgressCallback;
        if (r1 == null) goto L7;
        r1.onProgress(-1.0f);
    L7:
        long r0 = 0;
    L9:
        if (this.mIsDecoderEOS == true) goto L25;
        boolean r4 = stepPipeline();
        r0 = r0 + 1;
        if (this.mDurationUs > 0) goto L13;
    L21:
        if (r4 == true) goto L9;
        Thread.sleep(10);     // Catch: InterruptedException -> L24
        goto L9
    L13:
        if ((r0 % 10) != 0) goto L21;
        double r9 = 1.0d;
        if (this.mIsDecoderEOS == true) goto L18;
        r9 = Math.min(1.0d, getWrittenPresentationTimeUs() / this.mDurationUs);
    L18:
        this.mProgress = (float) r9;
        MediaTranscoderEngine.ProgressCallback r5 = this.mProgressCallback;
        if (r5 == null) goto L21;
        r5.onProgress(this.mProgress);
        goto L21
    }

    private void saveToFile(Bitmap r5) {
        this.mSnapIndex++;
        String r0 = this.mOutpath + File.separator + this.mSnapIndex + ".jpg";
        FileOutputStream r1 = new FileOutputStream(r0);     // Catch: FileNotFoundException -> L5
    L7:
        if (r1 != null) goto L9;
        return;
    L9:
        r5.compress(Bitmap.CompressFormat.JPEG, 50, r1);
        r1.flush();     // Catch: Throwable -> L12 IOException -> L14
        r1.close();     // Catch: Throwable -> L12 IOException -> L14
    L18:
        return;
    L12:
        th = move-exception;
        throw th;
    L14:
        e = move-exception;
        Log.e(TAG, "save to file failed: IOException happened:" + e.toString());     // Catch: Throwable -> L12
    L5:
        e = move-exception;
        Log.e(TAG, r0 + "not found:" + e.toString());
        r1 = null;
        goto L7
    }

    public long getWrittenPresentationTimeUs() {
        return this.mWrittenPresentationTimeUs;
    }

    public void release() {
        OutputSurface r0 = this.mDecoderOutputSurfaceWrapper;
        if (r0 == null) goto L5;
        r0.release();
        this.mDecoderOutputSurfaceWrapper = null;
    L5:
        MediaCodec r1 = this.mDecoder;
        if (r1 != null) goto L8;
    L11:
        a r2 = this.mOffscreenSurface;
        if (r2 == null) goto L15;
        r2.release();
        this.mOffscreenSurface = null;
        return;
    L15:
        return;
    L8:
        if (this.mDecoderStarted == false) goto L10;
        r1.stop();
    L10:
        this.mDecoder.release();
        this.mDecoder = null;
        goto L11
    }

    @Override // java.lang.Runnable
    public void run() {
        FileInputStream r1 = new FileInputStream(this.mVideoFilePath);     // Catch: IOException -> L26
        FileDescriptor r2 = r1.getFD();     // Catch: IOException -> L24
        MediaMetadataRetriever r3 = new MediaMetadataRetriever();
        r3.setDataSource(r2);
        this.mDurationUs = Long.parseLong(r3.extractMetadata(9)) * 1000;     // Catch: NumberFormatException -> L8
    L9:
        MediaExtractor r4 = new MediaExtractor();
        this.mExtractor = r4;
        r4.setDataSource(r2);     // Catch: IOException -> L12
    L14:
        int r5 = MediaExtractorUtils.getFirstVideoTrack(this.mExtractor);
        this.mTrackIndex = r5;
        this.mExtractor.selectTrack(r5);
        MediaFormat r6 = this.mExtractor.getTrackFormat(this.mTrackIndex);
        this.mWidth = r6.getInteger("width");
        this.mHeight = r6.getInteger("height");
        if (r6.containsKey("rotation-degrees") == false) goto L17;
        r6.setInteger("rotation-degrees", 0);
    L17:
        eglInit();
        this.mDecoderOutputSurfaceWrapper = new OutputSurface();
        MediaCodec r7 = MediaCodec.createDecoderByType(r6.getString("mime"));     // Catch: IOException -> L21
        this.mDecoder = r7;     // Catch: IOException -> L21
        r7.configure(r6, this.mDecoderOutputSurfaceWrapper.getSurface(), null, 0);
        this.mDecoder.start();
        this.mDecoderStarted = true;
        this.mDecoderInputBuffers = this.mDecoder.getInputBuffers();
        runPipelines();
        return;
    L21:
        e = move-exception;
        throw new IllegalStateException(e);
    L12:
        e = move-exception;
        e.printStackTrace();
    L8:
        this.mDurationUs = -1;
    L24:
        IOException e = e;
    L28:
        e.printStackTrace();
        if (r1 == null) goto L47;
        r1.close();     // Catch: IOException -> L32
        return;
    L32:
        e = move-exception;
        Log.e(TAG, "Can't close input stream: ", e);
        return;
    L47:
        return;
    L26:
        e = move-exception;
        r1 = null;
        e = e;
        goto L28
    }

    public void start() {
        new f(this, "ymrsdk_" + FramesExtractorInternal.class.getSimpleName(), "\u200bcom.ycloud.mediacodec.engine.FramesExtractorInternal", "com.ycloud.mediacodec.engine.FramesExtractorInternal#start").run();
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
        saveToFile(r0);     // Catch: Throwable -> L7
    }
}
