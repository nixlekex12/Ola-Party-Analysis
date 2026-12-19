package com.ycloud.mediacodec.engine;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.media.MediaCodec;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.opengl.GLES20;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import com.ycloud.common.d;
import com.ycloud.toolbox.gles.b;
import com.ycloud.toolbox.log.c;
import com.ycloud.toolbox.video.VideoModeUtils;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes4.dex */
@TargetApi(18)
public class VideoTrackTranscoder implements TrackTranscoder {
    private static final String TAG = "VideoTrackTranscoder";
    private MediaFormat mActualOutputFormat;
    private final MediaCodec.BufferInfo mBufferInfo;
    private ByteBuffer mByteBuffer;
    private int mCropHeight;
    private int mCropOffsetX;
    private int mCropOffsetY;
    private int mCropWidth;
    private MediaCodec mDecoder;
    private ByteBuffer[] mDecoderInputBuffers;
    private OutputSurface mDecoderOutputSurfaceWrapper;
    private boolean mDecoderStarted;
    private MediaCodec mEncoder;
    private b mEncoderInputSurfaceWrapper;
    private ByteBuffer[] mEncoderOutputBuffers;
    private boolean mEncoderStarted;
    private final MediaExtractor mExtractor;
    private int mInputHeight;
    private int mInputWidth;
    private boolean mIsDecoderEOS;
    private boolean mIsEncoderEOS;
    private boolean mIsExtractorEOS;
    private long mLastSnapshotTime;
    private final QueuedMuxer mMuxer;
    private final MediaFormat mOutputFormat;
    private int mOutputHeight;
    private int mOutputWidth;
    private int mRequestSyncCnt;
    private int mRotation;
    private int mSnapIndex;
    private float mSnapshotFrequency;
    private String mSnapshotPath;
    private float mStartTime;
    private float mTotalTime;
    private final int mTrackIndex;
    private long mWrittenPresentationTimeUs;

    static {
    }

    public VideoTrackTranscoder(MediaExtractor r3, int r4, MediaFormat r5, QueuedMuxer r6, int r7) {
        this.mBufferInfo = new MediaCodec.BufferInfo();
        this.mLastSnapshotTime = 0;
        this.mRequestSyncCnt = 0;
        this.mInputWidth = 0;
        this.mInputHeight = 0;
        this.mOutputWidth = 0;
        this.mOutputHeight = 0;
        this.mCropWidth = 0;
        this.mCropHeight = 0;
        this.mCropOffsetX = 0;
        this.mCropOffsetY = 0;
        this.mStartTime = -1.0f;
        this.mTotalTime = -1.0f;
        this.mExtractor = r3;
        this.mTrackIndex = r4;
        this.mOutputFormat = r5;
        this.mMuxer = r6;
        this.mRotation = r7;
    }

    private int drainDecoder(long r5) {
        if (this.mIsDecoderEOS == false) goto L5;
        return 0;
    L5:
        int r6 = this.mDecoder.dequeueOutputBuffer(this.mBufferInfo, r5);
        boolean r0 = true;
        if (r6 != (-3)) goto L8;
    L35:
        return 1;
    L8:
        if (r6 == (-2)) goto L35;
        if (r6 == (-1)) goto L34;
        MediaCodec.BufferInfo r7 = this.mBufferInfo;
        if ((r7.flags & 4) == 0) goto L14;
    L15:
        this.mEncoder.signalEndOfInputStream();
        this.mIsDecoderEOS = true;
        this.mBufferInfo.size = 0;
    L17:
        if (this.mBufferInfo.size > 0) goto L20;
        r0 = false;
    L20:
        this.mDecoder.releaseOutputBuffer(r6, r0);
        if (r0 == true) goto L23;
        return 2;
    L23:
        if (isValidTime(this.mBufferInfo.presentationTimeUs, false) == false) goto L37;
        this.mDecoderOutputSurfaceWrapper.awaitNewImage();
        this.mDecoderOutputSurfaceWrapper.drawImage(this.mInputWidth, this.mInputHeight, this.mOutputWidth, this.mOutputHeight);
        if (TextUtils.isEmpty(this.mSnapshotPath) == true) goto L31;
        float r8 = this.mSnapshotFrequency;
        if (r8 == 0.0f) goto L31;
        if ((this.mBufferInfo.presentationTimeUs - this.mLastSnapshotTime) <= (1000000.0d / ((double) r8))) goto L31;
        takePicture();
        this.mLastSnapshotTime = this.mBufferInfo.presentationTimeUs;
    L31:
        this.mEncoderInputSurfaceWrapper.setPresentationTime(this.mBufferInfo.presentationTimeUs * 1000);
        requestSyncFrame();
        this.mEncoderInputSurfaceWrapper.swapBuffers();
        return 2;
    L37:
        return 2;
    L14:
        if (isValidTime(r7.presentationTimeUs, true) == true) goto L17;
    L34:
        return 0;
    }

    private int drainEncoder(long r9) {
        if (this.mIsEncoderEOS == false) goto L5;
        return 0;
    L5:
        int r10 = this.mEncoder.dequeueOutputBuffer(this.mBufferInfo, r9);
        if (r10 != (-3)) goto L8;
        this.mEncoderOutputBuffers = this.mEncoder.getOutputBuffers();
        return 1;
    L8:
        if (r10 == (-2)) goto L26;
        if (r10 != (-1)) goto L12;
        return 0;
    L12:
        if (this.mActualOutputFormat == null) goto L23;
        MediaCodec.BufferInfo r2 = this.mBufferInfo;
        int r7 = r2.flags;
        if ((r7 & 4) == 0) goto L16;
        this.mIsEncoderEOS = true;
        r2.set(0, 0, 0, r7);
    L16:
        MediaCodec.BufferInfo r11 = this.mBufferInfo;
        if ((r11.flags & 2) == 0) goto L20;
        this.mEncoder.releaseOutputBuffer(r10, false);
        return 1;
    L20:
        this.mMuxer.writeSampleData(QueuedMuxer.SampleType.VIDEO, this.mEncoderOutputBuffers[r10], r11);
        this.mWrittenPresentationTimeUs = this.mBufferInfo.presentationTimeUs;
        this.mEncoder.releaseOutputBuffer(r10, false);
        return 2;
    L23:
        throw new RuntimeException("Could not determine actual output format.");
    L26:
        if (this.mActualOutputFormat != null) goto L30;
        MediaFormat r12 = this.mEncoder.getOutputFormat();
        this.mActualOutputFormat = r12;
        this.mMuxer.setOutputFormat(QueuedMuxer.SampleType.VIDEO, r12);
        return 1;
    L30:
        throw new RuntimeException("Video output format changed twice.");
    }

    private int drainExtractor(long r11) {
        int r0 = this.mExtractor.getSampleTrackIndex();
        if (this.mIsExtractorEOS == true) goto L5;
        if (r0 >= 0) goto L10;
    L12:
        int r4 = this.mDecoder.dequeueInputBuffer(r11);
        if (r4 >= 0) goto L16;
        return 0;
    L16:
        if (r0 >= 0) goto L19;
        this.mIsExtractorEOS = true;
        this.mDecoder.queueInputBuffer(r4, 0, 0, 0, 4);
        return 0;
    L19:
        int r6 = this.mExtractor.readSampleData(this.mDecoderInputBuffers[r4], 0);
        if ((this.mExtractor.getSampleFlags() & 1) == 0) goto L22;
        int r9 = 1;
    L23:
        this.mDecoder.queueInputBuffer(r4, 0, r6, this.mExtractor.getSampleTime(), r9);
        this.mExtractor.advance();
        return 2;
    L22:
        r9 = 0;
        goto L23
    L10:
        if (r0 == this.mTrackIndex) goto L12;
        return 0;
    L5:
        if (r0 != this.mTrackIndex) goto L7;
        this.mExtractor.advance();
    L7:
        return 0;
    }

    private boolean isValidTime(long r5, boolean r7) {
        float r0 = this.mStartTime;
        if (r0 == (-1.0f)) goto L19;
        float r3 = this.mTotalTime;
        if (r3 == (-1.0f)) goto L19;
        float r4 = r3 + r0;
        float r6 = (r5 / 1000.0f) / 1000.0f;
        if (r7 == false) goto L13;
        if (r6 > r4) goto L17;
        return true;
    L17:
        return false;
    L13:
        if (r6 >= r0) goto L15;
        return false;
    L15:
        if (r6 > r4) goto L21;
        return true;
    L21:
        return false;
    L19:
        return true;
    }

    private void saveToFile(Bitmap r5) {
        this.mSnapIndex++;
        String r0 = this.mSnapshotPath + File.separator + this.mSnapIndex + ".jpg";
        FileOutputStream r1 = new FileOutputStream(r0);     // Catch: FileNotFoundException -> L5
    L7:
        if (r1 != null) goto L9;
        return;
    L9:
        r5.compress(Bitmap.CompressFormat.JPEG, d.d().e().A, r1);
        r1.flush();     // Catch: Throwable -> L12 IOException -> L14
        r1.close();     // Catch: Throwable -> L12 IOException -> L14
    L18:
        return;
    L12:
        th = move-exception;
        throw th;
    L14:
        e = move-exception;
        c.e(TAG, "save to file failed: IOException happened:" + e.toString());     // Catch: Throwable -> L12
    L5:
        e = move-exception;
        c.e(TAG, r0 + "not found:" + e.toString());
        r1 = null;
        goto L7
    }

    private static Bitmap transformBitmap(Bitmap r8, int r9) {
        Matrix r6 = new Matrix();
        r6.setValues(new float[]{1.0f, 0.0f, 0.0f, 0.0f, -1.0f, 0.0f, 0.0f, 0.0f, 1.0f});
        r6.postRotate(r9, r8.getWidth() / 2, r8.getHeight() / 2);
        return Bitmap.createBitmap(r8, 0, 0, r8.getWidth(), r8.getHeight(), r6, true);
    }

    @Override // com.ycloud.mediacodec.engine.TrackTranscoder
    public MediaFormat getDeterminedFormat() {
        return this.mActualOutputFormat;
    }

    @Override // com.ycloud.mediacodec.engine.TrackTranscoder
    public long getWrittenPresentationTimeUs() {
        return this.mWrittenPresentationTimeUs;
    }

    @Override // com.ycloud.mediacodec.engine.TrackTranscoder
    public boolean isFinished() {
        return this.mIsEncoderEOS;
    }

    @Override // com.ycloud.mediacodec.engine.TrackTranscoder
    public void release() {
        OutputSurface r0 = this.mDecoderOutputSurfaceWrapper;
        if (r0 == null) goto L5;
        r0.release();
        this.mDecoderOutputSurfaceWrapper = null;
    L5:
        b r1 = this.mEncoderInputSurfaceWrapper;
        if (r1 == null) goto L8;
        r1.c(true);
        this.mEncoderInputSurfaceWrapper = null;
    L8:
        MediaCodec r2 = this.mDecoder;
        if (r2 != null) goto L11;
    L14:
        MediaCodec r3 = this.mEncoder;
        if (r3 != null) goto L17;
        return;
    L17:
        if (this.mEncoderStarted == false) goto L19;
        r3.stop();
    L19:
        this.mEncoder.release();
        this.mEncoder = null;
        return;
    L11:
        if (this.mDecoderStarted == false) goto L13;
        r2.stop();
    L13:
        this.mDecoder.release();
        this.mDecoder = null;
        goto L14
    }

    public void requestSyncFrame() {
        if (this.mEncoder != null) goto L5;
        return;
    L5:
        if (this.mEncoderStarted == true) goto L8;
        return;
    L8:
        if (Build.VERSION.SDK_INT >= 23) goto L19;
        int r0 = this.mRequestSyncCnt;
        this.mRequestSyncCnt = r0 + 1;
        if ((r0 % 30) != 0) goto L24;
        c.v(TAG, "[Encoder]requestSyncFrame is only available on Android API 19+, cnt=" + this.mRequestSyncCnt);
        return;
    L24:
        return;
    L19:
        Bundle r1 = new Bundle();     // Catch: Throwable -> L13
        r1.putInt("request-sync", 0);     // Catch: Throwable -> L13
        this.mEncoder.setParameters(r1);     // Catch: Throwable -> L13
        int r2 = this.mRequestSyncCnt;     // Catch: Throwable -> L13
        this.mRequestSyncCnt = r2 + 1;     // Catch: Throwable -> L13
        if ((r2 % 30) != 0) goto L22;
        c.l(TAG, "[Encoder]requestSyncFrame, cnt=" + this.mRequestSyncCnt);     // Catch: Throwable -> L13
        return;
    L22:
        return;
    L13:
        th = move-exception;
        c.e(this, "[Encoder][exception] requestSyncFrame: " + th.toString());
    }

    public void setCropField(int r1, int r2, int r3, int r4) {
        this.mCropWidth = r1;
        this.mCropHeight = r2;
        this.mCropOffsetX = r3;
        this.mCropOffsetY = r4;
    }

    @Override // com.ycloud.mediacodec.engine.TrackTranscoder
    public void setDuration(float r1) {
    }

    @Override // com.ycloud.mediacodec.engine.TrackTranscoder
    public void setMediaTime(float r3, float r4) {
        if (r3 >= 0.0f) goto L5;
        return;
    L5:
        if (r4 < 0.0f) goto L10;
        this.mStartTime = r3;
        this.mTotalTime = r4;
        return;
    }

    @Override // com.ycloud.mediacodec.engine.TrackTranscoder
    public void setSnapshotFrequency(float r1) {
        this.mSnapshotFrequency = r1;
    }

    @Override // com.ycloud.mediacodec.engine.TrackTranscoder
    public void setSnapshotPath(String r1) {
        this.mSnapshotPath = r1;
    }

    @Override // com.ycloud.mediacodec.engine.TrackTranscoder
    public void setup() {
        this.mExtractor.selectTrack(this.mTrackIndex);
        this.mEncoder = MediaCodec.createEncoderByType(this.mOutputFormat.getString("mime"));     // Catch: IOException -> L22
        this.mOutputWidth = this.mOutputFormat.getInteger("width");     // Catch: IOException -> L22
        this.mOutputHeight = this.mOutputFormat.getInteger("height");     // Catch: IOException -> L22
        this.mEncoder.configure(this.mOutputFormat, null, null, 1);
        com.ycloud.toolbox.gles.d r3 = new com.ycloud.toolbox.gles.d(this.mEncoder.createInputSurface());
        this.mEncoderInputSurfaceWrapper = r3;
        r3.makeCurrent();
        this.mEncoder.start();
        this.mEncoderStarted = true;
        this.mEncoderOutputBuffers = this.mEncoder.getOutputBuffers();
        MediaFormat r4 = this.mExtractor.getTrackFormat(this.mTrackIndex);
        OutputSurface r5 = new OutputSurface();
        this.mDecoderOutputSurfaceWrapper = r5;
        r5.setVideoMode(VideoModeUtils.VideoMode.AspectFit);
        this.mDecoder = MediaCodec.createDecoderByType(r4.getString("mime"));     // Catch: IOException -> L19
        this.mInputWidth = r4.getInteger("width");     // Catch: IOException -> L19
        int r0 = r4.getInteger("height");     // Catch: IOException -> L19
        this.mInputHeight = r0;     // Catch: IOException -> L19
        int r1 = this.mRotation;
        if (r1 != 90) goto L9;
    L10:
        int r2 = this.mInputWidth;
        this.mInputWidth = r0;
        this.mInputHeight = r2;
    L11:
        this.mDecoderOutputSurfaceWrapper.setCropField(this.mCropWidth, this.mCropHeight, this.mCropOffsetX, this.mCropOffsetY, this.mInputWidth, this.mInputHeight);
        this.mDecoder.configure(r4, this.mDecoderOutputSurfaceWrapper.getSurface(), null, 0);
        this.mDecoder.start();
        this.mDecoderStarted = true;
        this.mDecoderInputBuffers = this.mDecoder.getInputBuffers();
        this.mSnapIndex = 0;
        this.mLastSnapshotTime = 0;
        if (this.mSnapshotPath == null) goto L29;
        File r6 = new File(this.mSnapshotPath);
        if (r6.exists() == true) goto L16;
    L17:
        r6.mkdirs();
        return;
    L16:
        if (r6.isDirectory() == false) goto L17;
        return;
    L29:
        return;
    L9:
        if (r1 != 270) goto L11;
    L19:
        e = move-exception;
        throw new IllegalStateException(e);
    L22:
        e = move-exception;
        throw new IllegalStateException(e);
    }

    @Override // com.ycloud.mediacodec.engine.TrackTranscoder
    public boolean stepPipeline() {
        boolean r1 = false;
    L4:
        if (drainEncoder(0) == 0) goto L6;
        r1 = true;
    L6:
        int r4 = drainDecoder(0);
        if (r4 == 0) goto L9;
        r1 = true;
    L9:
        if (r4 == 1) goto L6;
    L11:
        if (drainExtractor(0) == 0) goto L13;
        r1 = true;
        goto L11
    L13:
        return r1;
    }

    public void takePicture() {
        int r0 = this.mOutputFormat.getInteger("width");
        int r1 = this.mOutputFormat.getInteger("height");
    L8:
        th = move-exception;
        c.e(TAG, "takePicture error:" + th.toString());
        return;
    L4:
        if (this.mByteBuffer != null) goto L6;
        this.mByteBuffer = ByteBuffer.allocateDirect((r0 * r1) * 4);     // Catch: Throwable -> L8
    L6:
        this.mByteBuffer.clear();     // Catch: Throwable -> L8
        this.mByteBuffer.order(ByteOrder.LITTLE_ENDIAN);     // Catch: Throwable -> L8
        GLES20.glReadPixels(0, 0, r0, r1, 6408, 5121, this.mByteBuffer);     // Catch: Throwable -> L8
        Bitmap r2 = Bitmap.createBitmap(r0, r1, Bitmap.Config.ARGB_8888);     // Catch: Throwable -> L8
        r2.copyPixelsFromBuffer(this.mByteBuffer);     // Catch: Throwable -> L8
        Bitmap r3 = transformBitmap(r2, this.mRotation);     // Catch: Throwable -> L8
        r2.recycle();     // Catch: Throwable -> L8
        saveToFile(r3);     // Catch: Throwable -> L8
        r3.recycle();     // Catch: Throwable -> L8
    }
}
