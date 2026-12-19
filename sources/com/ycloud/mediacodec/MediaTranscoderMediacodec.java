package com.ycloud.mediacodec;

import android.util.Log;
import com.ycloud.api.process.b;
import com.ycloud.api.process.d;
import com.ycloud.mediacodec.engine.IMediaTranscoder;
import com.ycloud.mediacodec.engine.MediaTranscoderEngine;
import com.ycloud.mediacodec.format.IMediaFormatStrategy;
import com.ycloud.mediacodec.format.MediaFormatStrategy;
import com.ycloud.toolbox.thread.a;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public class MediaTranscoderMediacodec implements IMediaTranscoder {
    private static final String TAG = "MediaTranscoderMediacodec";
    private MediaTranscoderEngine mEngine;
    private boolean mFixedResolution;
    private b mMediaListener;
    private IMediaFormatStrategy mOutFormatStrategy;
    private int mOutputHeight;
    private String mOutputPath;
    private int mOutputWidth;
    private int mRealHeight;
    private int mRealWidth;
    private String mSourcePath;

    static {
    }

    public MediaTranscoderMediacodec() {
        MediaFormatStrategy r0 = new MediaFormatStrategy();
        this.mOutFormatStrategy = r0;
        r0.setGopSize(6);
        this.mEngine = new MediaTranscoderEngine();
    }

    static /* synthetic */ b access$000(MediaTranscoderMediacodec r0) {
        return r0.mMediaListener;
    }

    static /* synthetic */ String access$100(MediaTranscoderMediacodec r0) {
        return r0.mSourcePath;
    }

    static /* synthetic */ void access$200(MediaTranscoderMediacodec r0, d r1) {
        r0.computeResolution(r1);
    }

    static /* synthetic */ int access$300(MediaTranscoderMediacodec r0) {
        return r0.mRealWidth;
    }

    static /* synthetic */ int access$400(MediaTranscoderMediacodec r0) {
        return r0.mRealHeight;
    }

    static /* synthetic */ IMediaFormatStrategy access$500(MediaTranscoderMediacodec r0) {
        return r0.mOutFormatStrategy;
    }

    static /* synthetic */ void access$600(MediaTranscoderMediacodec r0) throws IOException {
        r0.transcodeVideo();
    }

    private void computeResolution(d r12) {
        int r0 = this.mOutputWidth;
        this.mRealWidth = r0;
        int r1 = this.mOutputHeight;
        this.mRealHeight = r1;
        int r2 = r12.j;
        int r3 = r12.k;
        double r4 = r12.n;
        if (r4 != 90.0d) goto L5;
    L6:
        r3 = r2;
        r2 = r3;
    L8:
        if (r0 <= 0) goto L11;
        if (r1 <= 0) goto L11;
        float r6 = (float) ((((double) r0) * 1.0d) / ((double) r1));
    L12:
        if (r0 == 0) goto L15;
        if (r1 == 0) goto L15;
    L38:
        int r13 = this.mRealWidth;
        int r5 = 0;
        if ((r13 % 16) != 0) goto L41;
        int r7 = 0;
    L42:
        this.mRealWidth = r13 + r7;
        int r14 = this.mRealHeight;
        if ((r14 % 16) == 0) goto L46;
        r5 = 16 - (r14 % 16);
    L46:
        this.mRealHeight = r14 + r5;
        return;
    L41:
        r7 = 16 - (r13 % 16);
    L15:
        if (this.mFixedResolution == true) goto L38;
        if (r2 <= r3) goto L28;
        if (r3 <= 576) goto L20;
        r1 = 576;
    L23:
        this.mRealHeight = r1;
        if (r6 <= 0.0f) goto L26;
        int r15 = (int) (r1 / r6);
    L27:
        this.mRealWidth = r15;
        goto L38
    L26:
        r15 = (int) (((((double) r2) * 1.0d) * ((double) r1)) / ((double) r3));
        goto L27
    L20:
        if (r1 > 0) goto L23;
        r1 = r3;
        goto L23
    L28:
        if (r2 <= 576) goto L30;
        r0 = 576;
    L33:
        this.mRealWidth = r0;
        if (r6 <= 0.0f) goto L36;
        int r16 = (int) (r0 / r6);
    L37:
        this.mRealHeight = r16;
        goto L38
    L36:
        r16 = (int) (((((double) r3) * 1.0d) * ((double) r0)) / ((double) r2));
        goto L37
    L30:
        if (r0 > 0) goto L33;
        r0 = r2;
    L11:
        r6 = 0.0f;
        goto L12
    L5:
        if (r4 != 270.0d) goto L8;
        goto L6
    }

    private void transcodeVideo() throws IOException {
        FileInputStream r2 = new FileInputStream(this.mSourcePath);     // Catch: IOException -> L17
        FileDescriptor r1 = r2.getFD();     // Catch: IOException -> L15
        this.mEngine.setProgressCallback(new AnonymousClass1(this));
        this.mEngine.setDataSource(r1);
        this.mEngine.transcodeVideo(this.mOutputPath, this.mOutFormatStrategy);     // Catch: Exception -> L8
        this.mMediaListener.a();     // Catch: Exception -> L8
    L33:
        r2.close();     // Catch: IOException -> L12
        return;
    L12:
        e = move-exception;
        Log.e(TAG, "Can't close input stream: ", e);
        return;
    L8:
        e = move-exception;
        this.mMediaListener.onError(1, e.getMessage());
    L15:
        IOException e = e;
    L19:
        if (r2 != null) goto L31;
    L24:
        throw e;
    L31:
        r2.close();     // Catch: IOException -> L22
    L22:
        e = move-exception;
        Log.e(TAG, "Can't close input stream: ", e);
    L17:
        e = move-exception;
        r2 = null;
        e = e;
        goto L19
    }

    @Override // com.ycloud.mediacodec.engine.IMediaTranscoder
    public void cancel() {
    }

    @Override // com.ycloud.mediacodec.engine.IMediaTranscoder
    public void release() {
    }

    @Override // com.ycloud.mediacodec.engine.IMediaTranscoder
    public void setBitrate(int r2) {
        this.mOutFormatStrategy.setBitrate(r2);
    }

    @Override // com.ycloud.mediacodec.engine.IMediaTranscoder
    public void setBitrateRange(int r1, int r2, int r3) {
    }

    @Override // com.ycloud.mediacodec.engine.IMediaTranscoder
    public void setCrf(int r1) {
    }

    @Override // com.ycloud.mediacodec.engine.IMediaTranscoder
    public void setCropField(int r2, int r3, int r4, int r5) {
        this.mEngine.setCropField(r2, r3, r4, r5);
    }

    @Override // com.ycloud.mediacodec.engine.IMediaTranscoder
    public void setForceRotateAngle(float r1) {
    }

    @Override // com.ycloud.mediacodec.engine.IMediaTranscoder
    public void setFrameRate(int r2) {
        this.mOutFormatStrategy.setFrameRate(r2);
    }

    @Override // com.ycloud.mediacodec.engine.IMediaTranscoder
    public void setGop(int r2) {
        this.mOutFormatStrategy.setGopSize(r2);
    }

    @Override // com.ycloud.mediacodec.engine.IMediaTranscoder
    public void setMediaListener(b r1) {
        this.mMediaListener = r1;
    }

    @Override // com.ycloud.mediacodec.engine.IMediaTranscoder
    public void setMediaTime(float r2, float r3) {
        this.mEngine.setMediaTime(r2, r3);
    }

    @Override // com.ycloud.mediacodec.engine.IMediaTranscoder
    public void setNoAudio(boolean r2) {
        this.mEngine.setNoAudio(r2);
    }

    @Override // com.ycloud.mediacodec.engine.IMediaTranscoder
    public void setPath(String r1, String r2) {
        this.mSourcePath = r1;
        this.mOutputPath = r2;
    }

    @Override // com.ycloud.mediacodec.engine.IMediaTranscoder
    public void setSnapshotFileType(String r1) {
    }

    @Override // com.ycloud.mediacodec.engine.IMediaTranscoder
    public void setSnapshotFrequency(float r2) {
        this.mEngine.setSnapshotFrequency(r2);
    }

    @Override // com.ycloud.mediacodec.engine.IMediaTranscoder
    public void setSnapshotPath(String r2) {
        this.mEngine.setSnapshotPath(r2);
    }

    @Override // com.ycloud.mediacodec.engine.IMediaTranscoder
    public void setSnapshotPrefix(String r1) {
    }

    @Override // com.ycloud.mediacodec.engine.IMediaTranscoder
    public void setVideoSize(int r1, int r2) {
        this.mOutputWidth = r1;
        this.mOutputHeight = r2;
        this.mFixedResolution = true;
    }

    @Override // com.ycloud.mediacodec.engine.IMediaTranscoder
    public void transcode() {
        a.a(TAG).execute(new AnonymousClass2(this));
    }
}
