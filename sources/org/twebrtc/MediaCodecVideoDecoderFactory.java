package org.twebrtc;

import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.os.Build;
import androidx.annotation.Nullable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes12.dex */
public class MediaCodecVideoDecoderFactory extends VideoDecoderFactoryBase {

    @Nullable
    public final Predicate<MediaCodecInfo> codecAllowedPredicate;

    @Nullable
    public final EglBase.Context sharedContext;

    public MediaCodecVideoDecoderFactory(@Nullable EglBase.Context r1, @Nullable Predicate<MediaCodecInfo> r2) {
        this.sharedContext = r1;
        this.codecAllowedPredicate = r2;
    }

    @Nullable
    private MediaCodecInfo findCodecForType(VideoCodecMimeType r6) {
        int r0 = 0;
    L3:
        MediaCodecInfo r2 = null;
        if (r0 >= MediaCodecList.getCodecCount()) goto L17;
        r2 = MediaCodecList.getCodecInfoAt(r0);     // Catch: IllegalArgumentException -> L7
    L9:
        if (r2 == null) goto L16;
        if (r2.isEncoder() == true) goto L16;
        if (isSupportedCodec(r2, r6) == false) goto L16;
        return r2;
    L16:
        r0 = r0 + 1;
    L7:
        e = move-exception;
        Logging.e("MediaCodecVideoDecoderFactory", "Cannot retrieve decoder codec info", e);
        goto L9
    L17:
        return null;
    }

    private boolean isCodecAllowed(MediaCodecInfo r2) {
        Predicate<MediaCodecInfo> r0 = this.codecAllowedPredicate;
        if (r0 != null) goto L7;
        return true;
    L7:
        return r0.test(r2);
    }

    private boolean isH264HighProfileSupported(MediaCodecInfo r4) {
        String r5 = r4.getName();
        int r0 = Build.VERSION.SDK_INT;
        if (r5.startsWith("OMX.qcom.") == false) goto L6;
        return true;
    L6:
        if (r0 >= 23) goto L8;
        return false;
    L8:
        if (r5.startsWith("OMX.Exynos.") == false) goto L12;
        return true;
    L12:
        return false;
    }

    private boolean isSkipColorFormatCheck(MediaCodecInfo r6) {
        if (this.sharedContext == null) goto L5;
        return true;
    L5:
        String r7 = r6.getName();
        String[] r0 = {"OMX.hisi"};
        int r3 = 0;
    L6:
        if (r3 >= 1) goto L11;
        if (r7.startsWith(r0[r3]) == true) goto L9;
        r3 = r3 + 1;
        goto L6
    L9:
        return true;
    L11:
        return false;
    }

    private boolean isSupportedCodec(MediaCodecInfo r3, VideoCodecMimeType r4) {
        r3.getName();
        if (MediaCodecUtils.codecSupportsType(r3, r4) == true) goto L7;
        Logging.d("MediaCodecVideoDecoderFactory", "check codecSupportsType faild!");
        return false;
    L7:
        if (isSkipColorFormatCheck(r3) == true) goto L12;
        if (MediaCodecUtils.selectColorFormat(MediaCodecUtils.DECODER_COLOR_FORMATS, r3.getCapabilitiesForType(r4.mimeType())) != null) goto L12;
        return false;
    L12:
        return isCodecAllowed(r3);
    }

    @Override // org.twebrtc.VideoDecoderFactory
    @Nullable
    public VideoDecoder createDecoder(VideoCodecInfo r8) {
        VideoCodecMimeType r3 = VideoCodecMimeType.fromSdpCodecName(r8.getName());
        MediaCodecInfo r9 = findCodecForType(r3);
        if (r9 != null) goto L6;
        return null;
    L6:
        MediaCodecInfo.CodecCapabilities r0 = r9.getCapabilitiesForType(r3.mimeType());
        Integer r1 = MediaCodecUtils.selectColorFormat(MediaCodecUtils.DECODER_COLOR_FORMATS, r0);
        if (r1 != null) goto L9;
        r1 = 0;
        StringBuilder r2 = com.android.tools.r8.a.a("color format is null, sharedContext ");
        r2.append(this.sharedContext);
        Logging.w("MediaCodecVideoDecoderFactory", r2.toString());
    L9:
        AndroidVideoDecoder r6 = new AndroidVideoDecoder(new MediaCodecWrapperFactoryImpl(), r9.getName(), r3, r1.intValue(), this.sharedContext);
        r6.setObserver(this.videoObserver);
        return r6;
    }

    @Override // org.twebrtc.VideoDecoderFactoryBase, org.twebrtc.VideoDecoderFactory
    public VideoCodecInfo[] getSupportedCodecs() {
        ArrayList r0 = new ArrayList();
        VideoCodecMimeType[] r2 = {VideoCodecMimeType.VP8, VideoCodecMimeType.VP9, VideoCodecMimeType.H264, VideoCodecMimeType.H265};
        int r3 = 0;
    L3:
        if (r3 >= 4) goto L14;
        VideoCodecMimeType r6 = r2[r3];
        MediaCodecInfo r7 = findCodecForType(r6);
        if (r7 == null) goto L12;
        String r8 = r6.name();
        if (r6 == VideoCodecMimeType.H264) goto L9;
    L11:
        r0.add(new VideoCodecInfo(r8, MediaCodecUtils.getCodecProperties(r6, false)));
        goto L12
    L9:
        if (isH264HighProfileSupported(r7) == false) goto L11;
        r0.add(new VideoCodecInfo(r8, MediaCodecUtils.getCodecProperties(r6, true)));
    L12:
        r3 = r3 + 1;
        goto L3
    L14:
        return (VideoCodecInfo[]) r0.toArray(new VideoCodecInfo[r0.size()]);
    }
}
