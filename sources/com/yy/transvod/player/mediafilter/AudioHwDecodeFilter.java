package com.yy.transvod.player.mediafilter;

import android.annotation.TargetApi;
import android.media.MediaCodec;
import android.media.MediaFormat;
import com.yy.transvod.player.core.QualityMonitor;
import com.yy.transvod.player.core.TransVodStatistic;
import com.yy.transvod.player.log.TLog;
import com.yy.transvod.player.mediacodec.MediaInfo;
import com.yy.transvod.player.mediacodec.MediaSample;
import java.lang.ref.WeakReference;
import java.nio.Buffer;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes10.dex */
@TargetApi(16)
final class AudioHwDecodeFilter extends MediaCodecDecodecFilter {
    private final String tag;

    public AudioHwDecodeFilter(QualityMonitor r2) {
        this.tag = AudioHwDecodeFilter.class.getSimpleName();
        this.mQualityMonitor = new WeakReference(r2);
    }

    private int processMediaCodecOutputBuffer(MediaSample r9) {
        long r0 = System.currentTimeMillis();
        int r10 = this.mCodec.dequeueOutputBuffer(this.mBufferInfo, 50000);
        if (r10 < 0) goto L19;
        ByteBuffer r3 = this.mCodecOutputBuffers[r10];
        int r4 = r3.remaining();
        MediaCodec.BufferInfo r5 = this.mBufferInfo;
        if (r4 == r5.size) goto L7;
        Buffer r6 = r3.position(r5.offset);
        MediaCodec.BufferInfo r7 = this.mBufferInfo;
        r6.limit(r7.offset + r7.size);
    L7:
        MediaSample r8 = pollOutputMediaSample(this.mBufferInfo.presentationTimeUs / 1000);
        if (r8 != null) goto L11;
        this.mCodec.releaseOutputBuffer(r10, false);
        return -4;
    L11:
        TransVodStatistic.plant(r8, 6);
        long r11 = r8.afterDecodeTick;
        r8.beforeDecodeTick = r11 - (r11 - r0);
        r8.info.copy(this.mMediaInfo);
        r8.info.data = r3;
        this.mOutputFrameCount++;
        if (r8.avFrame == null) goto L16;
        QualityMonitor r1 = this.mQualityMonitor.get();
        if (r1 == null) goto L16;
        r1.addReceiveAudioDataSizeInCycle((int) r8.avFrame.length);
    L16:
        this.mDownStream.processMediaSample(r8);
        this.mCodec.releaseOutputBuffer(r10, false);
        return 0;
    L19:
        if (r10 != (-3)) goto L22;
        this.mCodecOutputBuffers = this.mCodec.getOutputBuffers();
        TLog.info(this, "output buffers have been changed.");
    L28:
        return r10;
    L22:
        if (r10 != (-2)) goto L27;
        MediaFormat r2 = this.mCodec.getOutputFormat();
        TLog.info(this, "output format has been changed from " + this.mFormat + " to " + r2);
        this.mFormat = r2;
        MediaInfo r12 = this.mMediaInfo;
        r12.type = 1;
        r12.sampleRate = r2.getInteger("sample-rate");
        this.mMediaInfo.channels = this.mFormat.getInteger("channel-count");
        MediaInfo r13 = this.mMediaInfo;
        r13.dataLen = (r13.channels << 1) * 2048;
        IMediaFilter r14 = this.mDownStream;
        if (r14 == null) goto L28;
        r14.config("setFormat", r2, this.mPlayTaskID, false);
        goto L28
    L27:
        if (r10 == (-1)) goto L28;
        return -5;
    }

    @Override // com.yy.transvod.player.mediafilter.CodecFilter
    public void handleCreateDecoder(MediaFormat r3, int r4) {
        this.mFormat = r3;
        if (r3 == null) goto L9;
        MediaCodec r0 = this.mCodec;
        if (r0 == null) goto L7;
        r0.stop();
        this.mCodec.release();
        this.mCodec = null;
    L7:
        this.mPlayTaskID = r4;
        this.mCodec = createDecoder(null, r3);
        return;
    }

    @Override // com.yy.transvod.player.mediafilter.MediaCodecDecodecFilter
    public int mediaCodecProcessOutput(MediaSample r3, long r4) {
    L2:
        int r5 = processMediaCodecOutputBuffer(r3);
        if (r5 == (-3)) goto L2;
        if (r5 == (-2)) goto L2;
        if (r5 != 0) goto L11;
        return 1;
    L11:
        if (r5 != (-4)) goto L14;
    L12:
        return 0;
    L14:
        if (r5 != (-5)) goto L16;
        return -1;
    L16:
        if (r5 == (-1)) goto L12;
        return -2;
    }
}
