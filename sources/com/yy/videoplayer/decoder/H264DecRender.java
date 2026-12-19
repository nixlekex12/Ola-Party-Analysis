package com.yy.videoplayer.decoder;

import android.media.MediaCodec;
import android.view.Surface;
import com.applovin.impl.pw;
import com.yy.base.taskexecutor.hook.f;
import com.yy.videoplayer.utils.n;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes10.dex */
public class H264DecRender extends HardDecRender {
    static String mCodecName = "";
    private static final String[] supportedH264HwCodecPrefixes = null;
    private static final String[] unSupportedH264HwCodecPrefixes = null;

    static class DecodeInfoThread implements Runnable {
        DecodeInfoThread() {
        }

        @Override // java.lang.Runnable
        public void run() {
            OMXDecoderRank.DecoderInfo r2 = OMXDecoderRank.instance().getBestDecoder();     // Catch: Exception -> L7
            if (r2 == null) goto L12;
            H264DecRender.mCodecName = r2.name();     // Catch: Exception -> L7
            n.e(null, "[Decoder ]", "H264DecRender, DecoderInfo mCodecName:" + H264DecRender.mCodecName);     // Catch: Exception -> L7
            return;
        L12:
            return;
        L7:
            e = move-exception;
            n.c(null, "[Decoder ]", "H264DecRende, DecoderInfo Load exception:" + e.getMessage());
        }
    }

    static {
        supportedH264HwCodecPrefixes = new String[]{"OMX.qcom.video.", "OMX.TI.", "OMX.SEC.", "OMX.Exynos.", "OMX.Nvidia.", "OMX.IMG.", "OMX.amlogic", "OMX.MTK.", "OMX.k3."};
        unSupportedH264HwCodecPrefixes = new String[]{"OMX.Nvidia.h264.decode.secure", "OMX.SEC.avcdec", "OMX.TI.DUCATI1.VIDEO.DECODER", "OMX.SEC.AVC.Decoder"};
        getDecodeInfoAsync();
    }

    public H264DecRender(Surface r3) {
        this.mSurface = r3;
        InitFields();
        reset(this.mSurface, this.mWidth, this.mHeight);
    }

    public H264DecRender(Surface r1, int r2, int r3) {
        this.mSurface = r1;
        this.mWidth = r2;
        this.mHeight = r3;
        InitFields();
        reset(this.mSurface, this.mWidth, this.mHeight);
    }

    public H264DecRender(Surface r1, int r2, int r3, long r4, long r6) {
        this.mSurface = r1;
        this.mWidth = r2;
        this.mHeight = r3;
        InitFields();
        setGroupId(r4);
        setStreamId(r6);
        reset(this.mSurface, this.mWidth, this.mHeight);
    }

    public static boolean IsAvailable() {
        return HardDecRender.IsAvailable(mCodecName);
    }

    public static String getCodecName() {
        return mCodecName;
    }

    public static void getDecodeInfoAsync() {
        f.h(new f(new DecodeInfoThread(), "YY_yylivesdk_H264DecRenderDecodeInfo_Thread", "\u200bcom.yy.videoplayer.decoder.H264DecRender", "com.yy.videoplayer.decoder.H264DecRender#getDecodeInfoAsync"), "\u200bcom.yy.videoplayer.decoder.H264DecRender").start();
    }

    public static boolean upDateCodecIgnoreCodecWhiteList() {
        String r0 = HardDecRender.findCodecName("video/avc", supportedH264HwCodecPrefixes, unSupportedH264HwCodecPrefixes, true);
        mCodecName = r0;
        if (r0 != null) goto L7;
        return false;
    L7:
        return true;
    }

    void InitFields() {
        this.mSecondTsWriten = new AtomicBoolean(false);
        this.mCrashTsFirst = "H264DecRenderCrashTsFirst";
        this.mCrashTsSecond = "H264DecRenderCrashTsSecond";
        this.mNoFrameCnt = 0;
    }

    @Override // com.yy.videoplayer.decoder.HardDecRender
    public long PushFrame(Surface r10, byte[] r11, VideoConstant.ExtraData r12, long r13, boolean r15) {
        return PushFrame(r10, mCodecName, "video/avc", r11, r12, r13, r15);
    }

    @Override // com.yy.videoplayer.decoder.HardDecRender
    public String getCodeType() {
        return "video/avc";
    }

    @Override // com.yy.videoplayer.decoder.HardDecRender
    public int reset() {
        return reset(this.mSurface, this.mWidth, this.mHeight);
    }

    @Override // com.yy.videoplayer.decoder.HardDecRender
    public int reset(Surface r7, int r8, int r9) {
        return reset(r7, mCodecName, "video/avc", r8, r9);
    }

    @Override // com.yy.videoplayer.decoder.HardDecRender
    public void setOutputSurface(Surface r2) {
        this.mSurface = r2;
        MediaCodec r0 = this.mDecoder;
        if (r0 == null) goto L6;
        pw.a(r0, r2);
        return;
    }
}
