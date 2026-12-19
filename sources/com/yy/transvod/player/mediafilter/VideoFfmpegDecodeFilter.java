package com.yy.transvod.player.mediafilter;

import android.media.MediaFormat;
import com.yy.transvod.player.core.QualityMonitor;
import com.yy.transvod.player.log.TLog;
import com.yy.transvod.player.mediacodec.MediaInfo;
import com.yy.transvod.player.mediacodec.MediaUtils;
import com.yy.transvod.player.mediacodec.NativeFfmpeg;
import com.yy.transvod.player.opengles.IVideoRender;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes10.dex */
final class VideoFfmpegDecodeFilter extends NativeFfmpegFilter implements NativeFfmpeg.Callback, VideoGopFilter.VideoGopFilterCallback {
    private final String TAG;
    private WeakReference<IVideoRender> mVideoRender;

    public VideoFfmpegDecodeFilter(IVideoRender r3, QualityMonitor r4) {
        this.TAG = VideoFfmpegDecodeFilter.class.getSimpleName();
        this.mThread.setPriority(-16);
        this.mQualityMonitor = new WeakReference(r4);
        this.mVideoRender = new WeakReference(r3);
        this.mVideoGopFilter = new VideoGopFilter(this);
    }

    @Override // com.yy.transvod.player.mediafilter.CodecFilter
    public void handleCreateDecoder(MediaFormat r2, int r3) {
        this.mPlayTaskID = r3;
        this.mCodec.setCallback(this);
        String r4 = r2.getString("mime");
        if (r4.compareTo("video/avc") != 0) goto L6;
        int r5 = 6;
    L10:
        if (this.mCodec.create(r5, r2) != 0) goto L12;
        this.mIsCodecAvailable = true;
    L13:
        onFormatChanged(MediaInfo.alloc(2, r2.getInteger("width"), r2.getInteger("height")));
        this.mCodec.resetMediaInfo();
        return;
    L12:
        errorReport(50);
        goto L13
    L6:
        if (r4.compareTo("video/hevc") != 0) goto L8;
        r5 = 7;
        goto L10
    L8:
        r5 = 0;
        goto L10
    }

    @Override // com.yy.transvod.player.mediafilter.CodecFilter
    public void handleFlushDecoder() {
    }

    @Override // com.yy.transvod.player.mediafilter.VideoGopFilter.VideoGopFilterCallback
    public boolean onDecoderBuffer(ByteBuffer r9, long r10, long r12, boolean r14, byte[] r15) {
        this.mInputBuffer.clear();
        MediaUtils.avccToAnnexbCopy(r9, this.mInputBuffer);
        this.mInputBuffer.flip();
        int r11 = this.mCodec.send_packet(this.mInputBuffer, r14, r15, r12, r10);
        this.mInputBuffer.clear();
        if (r11 < 0) goto L5;
        this.mOutputBuffer.clear();
        this.mSideDataMap.clear();
        this.mFFAVFrameInfoMap.clear();
        if (this.mCodec.receive_frame(this.mOutputBuffer, this.mSideDataMap, this.mFFAVFrameInfoMap) >= 0) goto L14;
        StringBuilder r13 = new StringBuilder();
        String r1 = "onDecoderBuffer : mCodec.receive_frame() failed :";
    L9:
        r13.append(r1);
        r13.append(r11);
        r13.append(" sample info : keyFrame = ");
        r13.append(r14);
        r13.append(" pts ");
        r13.append(r12);
        TLog.error(this, r13.toString());
        return false;
    L14:
        return true;
    L5:
        if (r11 != (-11)) goto L8;
        TLog.info(this, "onDecoderBuffer : mCodec.send_packet() no enough :" + r11 + " sample info : keyFrame = " + r14 + " pts " + r12);
        return true;
    L8:
        r13 = new StringBuilder();
        r1 = "onDecoderBuffer : mCodec.send_packet() failed :";
        goto L9
    }

    @Override // com.yy.transvod.player.mediacodec.NativeFfmpeg.Callback
    public void onFormatChanged(MediaInfo r5) {
        TLog.error(this.TAG, "onFormatChanged :" + r5.toString());
        monitor-enter(this);
    L24:
        th = move-exception;
        throw th;
    L5:
        if (this.mMediaInfo.isChanged(r5) == false) goto L7;
        MediaInfo r0 = this.mMediaInfo;     // Catch: Throwable -> L24
        checkVideoSizeChanged(r0.width, r0.height, r5);     // Catch: Throwable -> L24
        this.mMediaInfo.copy(r5);     // Catch: Throwable -> L24
    L7:
        IMediaFilter r1 = this.mDownStream;     // Catch: Throwable -> L24
        if (r1 != null) goto L10;
    L14:
        ByteBuffer r6 = this.mInputBuffer;     // Catch: Throwable -> L24
        if (r6 != null) goto L17;
    L18:
        this.mInputBuffer = ByteBuffer.allocateDirect(this.mMediaInfo.planeSize);     // Catch: Throwable -> L24
    L19:
        int r7 = ((((int) MediaUtils.roundup(this.mMediaInfo.planeWidth, 16)) * ((int) MediaUtils.roundup(this.mMediaInfo.planeHeight, 16))) * 3) >> 1;     // Catch: Throwable -> L24
        if (r7 <= this.mOutputBufferCapacity) goto L22;
        this.mOutputBufferCapacity = r7;     // Catch: Throwable -> L24
        this.mOutputBuffer = ByteBuffer.allocateDirect(r7);     // Catch: Throwable -> L24
    L22:
        monitor-exit(this);     // Catch: Throwable -> L24
        return;
    L17:
        if (r6.capacity() >= this.mMediaInfo.planeSize) goto L19;
    L10:
        if (r5.planeWidth == 0) goto L14;
        if (r5.planeHeight == 0) goto L14;
        r1.config("updateMediaInfo", r5, 0, false);     // Catch: Throwable -> L24
        goto L14
    }
}
