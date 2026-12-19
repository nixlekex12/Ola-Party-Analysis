package com.yy.transvod.player.mediafilter;

import android.media.MediaFormat;
import android.os.Message;
import com.yy.transvod.player.core.QualityMonitor;
import com.yy.transvod.player.mediacodec.MediaInfo;
import com.yy.transvod.player.mediacodec.MediaSample;
import com.yy.transvod.player.mediacodec.NativeOpenHEVC;
import com.yy.transvod.player.opengles.IVideoRender;
import java.nio.ByteBuffer;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes10.dex */
public class VideoOpenHEVCDecodeFilter extends NativeH265SoftFilter implements NativeOpenHEVC.Callback {
    private NativeOpenHEVC mCodec;

    public VideoOpenHEVCDecodeFilter(IVideoRender r1, QualityMonitor r2) {
        super(r1, r2);
        NativeOpenHEVC r3 = new NativeOpenHEVC();
        this.mCodec = r3;
        r3.setCallback(this);
    }

    @Override // com.yy.transvod.player.mediafilter.CodecFilter, com.yy.transvod.player.mediafilter.MediaFilter, com.yy.transvod.player.mediafilter.IMediaFilter
    public /* bridge */ /* synthetic */ void config(String r1, Object r2, int r3, boolean r4) {
        super.config(r1, r2, r3, r4);
    }

    @Override // com.yy.transvod.player.mediafilter.NativeH265SoftFilter, com.yy.transvod.player.mediafilter.CodecFilter
    public /* bridge */ /* synthetic */ void handleCreateDecoder(MediaFormat r1, int r2) {
        super.handleCreateDecoder(r1, r2);
    }

    @Override // com.yy.transvod.player.mediafilter.NativeH265SoftFilter, com.yy.transvod.player.mediafilter.CodecFilter
    public /* bridge */ /* synthetic */ void handleEndOfStream() {
        super.handleEndOfStream();
    }

    @Override // com.yy.transvod.player.mediafilter.CodecFilter
    public void handleFlushDecoder() {
    }

    @Override // com.yy.transvod.player.mediafilter.NativeH265SoftFilter, com.yy.transvod.player.mediafilter.CodecFilter, com.yy.transvod.player.mediafilter.ThreadFilter, com.yy.transvod.player.common.IYYThread.Callback
    public /* bridge */ /* synthetic */ void handleMessage(Message r1) {
        super.handleMessage(r1);
    }

    @Override // com.yy.transvod.player.mediafilter.ThreadFilter, com.yy.transvod.player.mediafilter.MediaFilter, com.yy.transvod.player.mediafilter.IMediaFilter
    public /* bridge */ /* synthetic */ void handlerror(int r1) {
        super.handlerror(r1);
    }

    @Override // com.yy.transvod.player.mediafilter.NativeH265SoftFilter, com.yy.transvod.player.mediafilter.CodecFilter
    public /* bridge */ /* synthetic */ int internalProcessInput(MediaSample r1) {
        return super.internalProcessInput(r1);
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

    @Override // com.yy.transvod.player.mediafilter.NativeH265SoftFilter, com.yy.transvod.player.mediacodec.NativeIttiam.Callback
    public void onFormatChanged(MediaInfo r1) {
        super.onFormatChanged(r1);
    }

    @Override // com.yy.transvod.player.mediafilter.ThreadFilter, com.yy.transvod.player.common.IYYThread.Callback
    public /* bridge */ /* synthetic */ void onPause() {
        super.onPause();
    }

    @Override // com.yy.transvod.player.mediafilter.ThreadFilter, com.yy.transvod.player.common.IYYThread.Callback
    public /* bridge */ /* synthetic */ void onResume() {
        super.onResume();
    }

    @Override // com.yy.transvod.player.mediafilter.ThreadFilter, com.yy.transvod.player.common.IYYThread.Callback
    public /* bridge */ /* synthetic */ void onStart() {
        super.onStart();
    }

    @Override // com.yy.transvod.player.mediafilter.ThreadFilter, com.yy.transvod.player.common.IYYThread.Callback
    public /* bridge */ /* synthetic */ void onStop() {
        super.onStop();
    }

    @Override // com.yy.transvod.player.mediafilter.CodecFilter
    public /* bridge */ /* synthetic */ void postSyncMessage() {
        super.postSyncMessage();
    }

    @Override // com.yy.transvod.player.mediafilter.CodecFilter, com.yy.transvod.player.mediafilter.ThreadFilter, com.yy.transvod.player.mediafilter.MediaFilter, com.yy.transvod.player.mediafilter.IMediaFilter
    public /* bridge */ /* synthetic */ void release() {
        super.release();
    }

    @Override // com.yy.transvod.player.mediafilter.CodecFilter, com.yy.transvod.player.mediafilter.ThreadFilter, com.yy.transvod.player.mediafilter.IMediaFilter
    public /* bridge */ /* synthetic */ void setup() {
        super.setup();
    }

    @Override // com.yy.transvod.player.mediafilter.CodecFilter, com.yy.transvod.player.mediafilter.MediaFilter, com.yy.transvod.player.mediafilter.IMediaFilter
    public /* bridge */ /* synthetic */ void stop() {
        super.stop();
    }
}
