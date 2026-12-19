package com.yy.transvod.player.mediafilter;

import android.media.MediaFormat;
import com.yy.transvod.player.core.QualityMonitor;
import com.yy.transvod.player.log.TLog;
import com.yy.transvod.player.mediacodec.MediaInfo;
import com.yy.transvod.player.mediacodec.MediaUtils;
import com.yy.transvod.player.mediacodec.NativeIttiam;
import com.yy.transvod.player.opengles.IVideoRender;
import java.nio.ByteBuffer;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes10.dex */
class VideoIttiamDecodeFilter extends NativeH265SoftFilter implements NativeIttiam.Callback, VideoGopFilter.VideoGopFilterCallback {
    private final String TAG;
    private NativeIttiam mCodec;

    public VideoIttiamDecodeFilter(IVideoRender r1, QualityMonitor r2) {
        super(r1, r2);
        this.TAG = "VideoIttiamDecodeFilter";
        NativeIttiam r3 = new NativeIttiam();
        this.mCodec = r3;
        r3.setCallback(this);
        this.mVideoGopFilter = new VideoGopFilter(this);
    }

    @Override // com.yy.transvod.player.mediafilter.CodecFilter
    public void handleFlushDecoder() {
    }

    @Override // com.yy.transvod.player.mediafilter.NativeH265SoftFilter
    int nativeCreate(int r2, MediaFormat r3) {
        return this.mCodec.create(r2, r3);
    }

    @Override // com.yy.transvod.player.mediafilter.NativeH265SoftFilter
    int nativeDecode(ByteBuffer r9, boolean r10, ByteBuffer r11, long r12, ByteBuffer r14, TreeMap<String, Object> r15) {
        return this.mCodec.decode(r9, r10, r11, r12, r14, r15);
    }

    @Override // com.yy.transvod.player.mediafilter.NativeH265SoftFilter
    void nativeDestroy() {
        this.mCodec.destroy();
    }

    @Override // com.yy.transvod.player.mediafilter.VideoGopFilter.VideoGopFilterCallback
    public boolean onDecoderBuffer(ByteBuffer r9, long r10, long r12, boolean r14, byte[] r15) {
        this.mInputBuffer.clear();
        MediaUtils.avccToAnnexbCopy(r9, this.mInputBuffer);
        this.mInputBuffer.flip();
        if (r14 == false) goto L5;
        ByteBuffer r11 = ByteBuffer.wrap(r15);
    L6:
        this.mFrameInfoMap.clear();
        this.mOutputBuffer.clear();
        int r13 = nativeDecode(this.mInputBuffer, r14, r11, r12, this.mOutputBuffer, this.mFrameInfoMap);
        this.mInputBuffer.clear();
        this.mOutputBuffer.clear();
        if (r13 >= 0) goto L10;
        TLog.error(this, "onDecoderBuffer : ittiam decode error.maybe : " + r13 + " sample info : keyFrame = " + r14 + " pts " + r12 + " mOutputBuffer.size = " + this.mOutputBuffer.capacity());
        return false;
    L10:
        return true;
    L5:
        r11 = null;
        goto L6
    }

    @Override // com.yy.transvod.player.mediafilter.NativeH265SoftFilter, com.yy.transvod.player.mediacodec.NativeIttiam.Callback
    public void onFormatChanged(MediaInfo r1) {
        super.onFormatChanged(r1);
    }
}
