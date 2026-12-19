package com.yy.transvod.player.mediafilter;

import android.media.MediaFormat;
import com.yy.transvod.player.core.QualityMonitor;
import com.yy.transvod.player.log.TLog;
import com.yy.transvod.player.mediacodec.MediaInfo;
import com.yy.transvod.player.mediacodec.NativeFfmpeg;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes10.dex */
final class AudioSwDecodeFilter extends NativeFfmpegFilter implements NativeFfmpeg.Callback {
    private final String tag;

    public AudioSwDecodeFilter(QualityMonitor r2) {
        this.tag = AudioSwDecodeFilter.class.getSimpleName();
        this.mQualityMonitor = new WeakReference(r2);
    }

    @Override // com.yy.transvod.player.mediafilter.CodecFilter
    public void handleCreateDecoder(MediaFormat r3, int r4) {
        this.mCodec.destroy();
        this.mPlayTaskID = r4;
        this.mCodec.setCallback(this);
        if (this.mCodec.create(5, r3) == 0) goto L6;
        errorReport(50);
    L6:
        MediaInfo r5 = MediaInfo.alloc(1, r3.getInteger("sample-rate"), r3.getInteger("channel-count"));
        if (r3.containsKey("samples") == false) goto L9;
        r5.samples = r3.getInteger("samples");
    L9:
        this.mFormat = r3;
        onFormatChanged(r5);
    }

    @Override // com.yy.transvod.player.mediafilter.CodecFilter
    public void handleFlushDecoder() {
    }

    @Override // com.yy.transvod.player.mediacodec.NativeFfmpeg.Callback
    public void onFormatChanged(MediaInfo r5) {
        TLog.info(this, r5.toString());
        if (this.mMediaInfo.isChanged(r5) == false) goto L13;
        this.mMediaInfo.copy(r5);
        if (this.mOutputBufferCapacity != 0) goto L7;
    L8:
        this.mOutputBufferCapacity = 32768;
        this.mInputBuffer = ByteBuffer.allocateDirect(32768);
        this.mOutputBuffer = ByteBuffer.allocateDirect(this.mOutputBufferCapacity);
    L9:
        this.mFormat.setInteger("samples", r5.samples);
        this.mFormat.setInteger("channel-count", r5.channels);
        this.mFormat.setInteger("sample-rate", r5.sampleRate);
        IMediaFilter r6 = this.mDownStream;
        if (r6 == null) goto L15;
        r6.config("setFormat", this.mFormat, this.mPlayTaskID, false);
        return;
    L15:
        return;
    L7:
        if (this.mInputBuffer != null) goto L9;
    L13:
        TLog.warn(this, "AudioSwDecodeFilter onFormatChanged false" + r5.toString());
    }
}
