package com.ycloud.mediacodec.videocodec;

import android.media.MediaFormat;
import android.view.Surface;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes4.dex */
public class H264DecRender extends HardDecRender {
    static String mCodecName = "";
    private static final String[] supportedH264HwCodecPrefixes = null;
    private static final String[] unSupportedH264HwCodecPrefixes = null;

    static {
        supportedH264HwCodecPrefixes = new String[]{"OMX.qcom.video.", "OMX.TI.", "OMX.SEC.", "OMX.Exynos.", "OMX.Nvidia.", "OMX.IMG.", "OMX.amlogic", "OMX.MTK.", "OMX.k3."};
        unSupportedH264HwCodecPrefixes = new String[]{"OMX.Nvidia.h264.decode.secure", "OMX.SEC.avcdec", "OMX.TI.DUCATI1.VIDEO.DECODER", "OMX.SEC.AVC.Decoder"};
        OMXDecoderRank.DecoderInfo r0 = OMXDecoderRank.instance().getBestDecoder();
        if (r0 == null) goto L6;
        mCodecName = r0.name();
        return;
    }

    public H264DecRender(Surface r3) {
        this.mSurface = r3;
        initFields();
        reset(this.mSurface, this.mWidth, this.mHeight);
    }

    public H264DecRender(Surface r1, int r2, int r3) {
        this.mSurface = r1;
        this.mWidth = r2;
        this.mHeight = r3;
        initFields();
        reset(this.mSurface, this.mWidth, this.mHeight);
    }

    public static String getCodecName() {
        return mCodecName;
    }

    public static boolean isAvailable() {
        return HardDecRender.isAvailable(mCodecName);
    }

    public static boolean upDateCodecIgnoreCodecWhiteList() {
        String r0 = HardDecRender.findCodecName("video/avc", supportedH264HwCodecPrefixes, unSupportedH264HwCodecPrefixes, true);
        mCodecName = r0;
        if (r0 != null) goto L7;
        return false;
    L7:
        return true;
    }

    void initFields() {
        this.mSecondTsWriten = new AtomicBoolean(false);
        this.mCrashTsFirst = "H264DecRenderCrashTsFirst";
        this.mCrashTsSecond = "H264DecRenderCrashTsSecond";
        this.mNoFrameCnt = 0;
    }

    @Override // com.ycloud.mediacodec.videocodec.HardDecRender
    public long pushFrame(Surface r9, byte[] r10, long r11, boolean r13) {
        return pushFrame(r9, mCodecName, "video/avc", r10, r11, r13);
    }

    @Override // com.ycloud.mediacodec.videocodec.HardDecRender
    public int reset() {
        return reset(this.mSurface, this.mWidth, this.mHeight);
    }

    @Override // com.ycloud.mediacodec.videocodec.HardDecRender
    public int reset(Surface r7, int r8, int r9) {
        return reset(r7, mCodecName, "video/avc", r8, r9);
    }

    @Override // com.ycloud.mediacodec.videocodec.HardDecRender
    public int reset(Surface r2, MediaFormat r3) {
        return reset(r2, mCodecName, r3);
    }
}
