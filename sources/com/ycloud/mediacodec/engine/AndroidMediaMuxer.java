package com.ycloud.mediacodec.engine;

import android.annotation.TargetApi;
import android.media.MediaCodec;
import android.media.MediaFormat;
import android.media.MediaMuxer;
import com.ycloud.mediacodec.IMediaMuxer;
import com.ycloud.toolbox.log.c;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
@TargetApi(18)
public class AndroidMediaMuxer implements IMediaMuxer {
    private boolean mIsFailed;
    private long mLastTimestampUs;
    private MediaMuxer mMediaMuxer;
    private int mVideoTrack;

    @TargetApi(18)
    public AndroidMediaMuxer(String r2, int r3) throws IOException {
        this.mVideoTrack = -1;
        this.mMediaMuxer = new MediaMuxer(r2, r3);
    }

    @Override // com.ycloud.mediacodec.IMediaMuxer
    public int addTrack(MediaFormat r5) {
        int r2 = -1;
        if (this.mIsFailed == false) goto L12;
        return -1;
    L12:
        r2 = this.mMediaMuxer.addTrack(r5);     // Catch: Exception -> L9
        if (r5.getString("mime").equalsIgnoreCase("video/avc") == false) goto L11;
        this.mVideoTrack = r2;     // Catch: Exception -> L9
        c.l("AndroidMediaMuxer", "addTrack video : " + this.mVideoTrack);     // Catch: Exception -> L9
    L11:
        return r2;
    L9:
        e = move-exception;
        c.e("AndroidMediaMuxer", "MediaMuxer addTrack exception: " + e.toString());
        this.mIsFailed = true;
        goto L11
    }

    @Override // com.ycloud.mediacodec.IMediaMuxer
    public boolean isFailed() {
        return this.mIsFailed;
    }

    @Override // com.ycloud.mediacodec.IMediaMuxer
    public void release() {
        this.mMediaMuxer.release();
    }

    @Override // com.ycloud.mediacodec.IMediaMuxer
    public void setOrientationHint(int r2) {
        this.mMediaMuxer.setOrientationHint(r2);
    }

    @Override // com.ycloud.mediacodec.IMediaMuxer
    public void start() {
        this.mMediaMuxer.start();     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        c.e("AndroidMediaMuxer", "MediaMuxer start exception: " + e.toString());
        this.mIsFailed = true;
    }

    @Override // com.ycloud.mediacodec.IMediaMuxer
    public void stop() {
        this.mMediaMuxer.stop();     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        c.e("AndroidMediaMuxer", "MediaMuxer stop exception: " + e.toString());
    }

    @Override // com.ycloud.mediacodec.IMediaMuxer
    public void writeSampleData(int r5, ByteBuffer r6, MediaCodec.BufferInfo r7, long r8) {
        if (this.mIsFailed == false) goto L6;
        return;
    L6:
        if (r5 != this.mVideoTrack) goto L17;
        long r0 = r7.presentationTimeUs;
        if (r0 >= this.mLastTimestampUs) goto L11;
        c.e("AndroidMediaMuxer", "timestampUs " + r7.presentationTimeUs + " < lastTimestampUs " + this.mLastTimestampUs + " Drop it!");
        return;
    L11:
        this.mLastTimestampUs = r0;
    L17:
        this.mMediaMuxer.writeSampleData(r5, r6, r7);     // Catch: Exception -> L14
        return;
    L14:
        e = move-exception;
        c.e("AndroidMediaMuxer", "MediaMuxer write sample data exception: " + e.toString());
        this.mIsFailed = true;
    }
}
