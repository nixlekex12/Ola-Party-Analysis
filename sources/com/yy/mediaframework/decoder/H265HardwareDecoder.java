package com.yy.mediaframework.decoder;

import androidx.annotation.NonNull;
import com.yy.mediaframework.model.DecodeVideoSample;

/* JADX INFO: loaded from: classes8.dex */
public class H265HardwareDecoder extends BaseHardwareDecoder {
    static String codeName;
    private static final String[] supportedH264HwCodecPrefixes = null;
    private static final String[] unSupportedH264HwCodecPrefixes = null;

    static {
        supportedH264HwCodecPrefixes = new String[]{"OMX.qcom.video.", "OMX.TI.", "OMX.SEC.", "OMX.Exynos.", "OMX.Nvidia.", "OMX.IMG.", "OMX.amlogic", "OMX.MTK.", "OMX.k3."};
        unSupportedH264HwCodecPrefixes = new String[]{"OMX.Nvidia.h264.decode.secure", "OMX.SEC.avcdec", "OMX.TI.DUCATI1.VIDEO.DECODER", "OMX.SEC.AVC.Decoder"};
        OMXDecoderRank.DecoderInfo r0 = OMXDecoderRank.instance().getBestH265Decoder();
        if (r0 == null) goto L6;
        codeName = r0.name();
        return;
    }

    public H265HardwareDecoder(int r3, int r4) {
        super(r3, r4, codeName, "video/hevc");
    }

    @Override // com.yy.mediaframework.decoder.BaseHardwareDecoder, com.yy.mediaframework.decoder.BaseDecoder
    public long drainDecoder(@NonNull DecodeVideoSample r3) {
        return super.drainDecoder(r3);
    }
}
