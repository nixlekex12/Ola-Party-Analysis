package org.twebrtc;

import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.os.Build;
import androidx.annotation.Nullable;
import com.applovin.impl.hy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes12.dex */
public class HardwareVideoEncoderFactory implements VideoEncoderFactory {
    public static final VideoCodecMimeType[] CODEC_PROBE_LIST = null;
    public static final List<String> H264_HW_EXCEPTION_MODELS = null;

    @Nullable
    public final Predicate<MediaCodecInfo> codecAllowedPredicate;
    public final boolean enableH264HighProfile;
    public final boolean enableIntelVp8Encoder;

    @Nullable
    public final EglBase14.Context sharedContext;

    /* JADX INFO: renamed from: org.twebrtc.HardwareVideoEncoderFactory$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] $SwitchMap$org$twebrtc$VideoCodecMimeType = null;

        static {
            int[] r0 = new int[VideoCodecMimeType.values().length];
            $SwitchMap$org$twebrtc$VideoCodecMimeType = r0;
            r0[VideoCodecMimeType.VP8.ordinal()] = 1;     // Catch: NoSuchFieldError -> L9
        L14:
            $SwitchMap$org$twebrtc$VideoCodecMimeType[VideoCodecMimeType.VP9.ordinal()] = 2;     // Catch: NoSuchFieldError -> L10
        L18:
            $SwitchMap$org$twebrtc$VideoCodecMimeType[VideoCodecMimeType.H264.ordinal()] = 3;     // Catch: NoSuchFieldError -> L11
        L22:
            $SwitchMap$org$twebrtc$VideoCodecMimeType[VideoCodecMimeType.H265.ordinal()] = 4;     // Catch: NoSuchFieldError -> L12
        L16:
            $SwitchMap$org$twebrtc$VideoCodecMimeType[VideoCodecMimeType.AV1.ordinal()] = 5;     // Catch: NoSuchFieldError -> L13
            return;
        }
    }

    static {
        H264_HW_EXCEPTION_MODELS = Arrays.asList(new String[]{"SAMSUNG-SGH-I337", "Nexus 7", "Nexus 4"});
        CODEC_PROBE_LIST = new VideoCodecMimeType[]{VideoCodecMimeType.VP8, VideoCodecMimeType.VP9, VideoCodecMimeType.H264, VideoCodecMimeType.H265};
    }

    public HardwareVideoEncoderFactory(EglBase.Context r2, boolean r3, boolean r4) {
        this(r2, r3, r4, null);
    }

    public HardwareVideoEncoderFactory(EglBase.Context r2, boolean r3, boolean r4, @Nullable Predicate<MediaCodecInfo> r5) {
        if ((r2 instanceof EglBase14.Context) == false) goto L5;
        EglBase14.Context r6 = (EglBase14.Context) r2;
    L6:
        this.sharedContext = r6;
        this.enableIntelVp8Encoder = r3;
        this.enableH264HighProfile = r4;
        this.codecAllowedPredicate = r5;
        return;
    L5:
        Logging.w("HardwareVideoEncoderFactory", "No shared EglBase.Context.  Encoders will not use texture mode.");
        r6 = null;
        goto L6
    }

    @Deprecated
    public HardwareVideoEncoderFactory(boolean r2, boolean r3) {
        this(null, r2, r3);
    }

    private BitrateAdjuster createBitrateAdjuster(VideoCodecMimeType r2, String r3) {
        if (r3.startsWith("OMX.Exynos.") == false) goto L11;
        if (r2 != VideoCodecMimeType.VP8) goto L9;
        return new DynamicBitrateAdjuster();
    L9:
        return new FramerateBitrateAdjuster();
    L11:
        return new BaseBitrateAdjuster();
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
        if (r2.isEncoder() == false) goto L16;
        if (isSupportedCodec(r2, r6) == false) goto L16;
        return r2;
    L16:
        r0 = r0 + 1;
    L7:
        e = move-exception;
        Logging.e("HardwareVideoEncoderFactory", "Cannot retrieve encoder codec info", e);
        goto L9
    L17:
        return null;
    }

    private int getForcedKeyFrameIntervalMs(VideoCodecMimeType r2, String r3) {
        if (r2 == VideoCodecMimeType.VP8) goto L5;
        return 0;
    L5:
        if (r3.startsWith("OMX.qcom.") == false) goto L15;
        int r4 = Build.VERSION.SDK_INT;
        if (r4 >= 23) goto L9;
        return 15000;
    L9:
        if (r4 != 23) goto L12;
        return 20000;
    L12:
        return 15000;
    L15:
        return 0;
    }

    private boolean isH264HighProfileSupported(MediaCodecInfo r3) {
        if (this.enableH264HighProfile == true) goto L5;
    L9:
        return false;
    L5:
        if (Build.VERSION.SDK_INT <= 23) goto L9;
        if (r3.getName().startsWith("OMX.Exynos.") == false) goto L9;
        return true;
    }

    private boolean isHardwareSupportedInCurrentSdk(MediaCodecInfo r3, VideoCodecMimeType r4) {
        if (Build.VERSION.SDK_INT >= 29) goto L5;
        int r5 = r4.ordinal();
        if (r5 == 0) goto L23;
        if (r5 == 1) goto L21;
        if (r5 == 3) goto L19;
        if (r5 == 4) goto L17;
        return false;
    L17:
        return isHardwareSupportedInCurrentSdkH265(r3);
    L19:
        return isHardwareSupportedInCurrentSdkH264(r3);
    L21:
        return isHardwareSupportedInCurrentSdkVp9(r3);
    L23:
        return isHardwareSupportedInCurrentSdkVp8(r3);
    L5:
        return hy.a(r3);
    }

    private boolean isHardwareSupportedInCurrentSdkH264(MediaCodecInfo r1) {
        return true;
    }

    private boolean isHardwareSupportedInCurrentSdkH265(MediaCodecInfo r2) {
        String r3 = r2.getName();
        if (r3.startsWith("OMX.qcom.") == false) goto L6;
    L22:
        return true;
    L6:
        if (r3.startsWith("OMX.Exynos.") == true) goto L22;
        if (r3.equals("OMX.hisi.video.encoder.hevc") == true) goto L22;
        if (r3.equals("OMX.MTK.VIDEO.ENCODER.HEVC") == true) goto L22;
        if (r3.equals("c2.exynos.hevc.encoder") == true) goto L22;
        if (r3.equals("c2.qti.hevc.encoder") == true) goto L22;
        if (r3.equals("c2.mtk.hevc.encoder") == true) goto L22;
        if (r3.equals("OMX.rk.video_encoder.hevc") == true) goto L22;
        return false;
    }

    private boolean isHardwareSupportedInCurrentSdkVp8(MediaCodecInfo r3) {
        String r4 = r3.getName();
        if (r4.startsWith("OMX.qcom.") == false) goto L5;
    L24:
        return true;
    L5:
        if (r4.startsWith("OMX.Exynos.") == false) goto L9;
        if (Build.VERSION.SDK_INT >= 23) goto L24;
    L9:
        if (r4.startsWith("OMX.Intel.") == false) goto L13;
        if (this.enableIntelVp8Encoder == true) goto L24;
    L13:
        if (r4.startsWith("OMX.MTK.") == true) goto L24;
        if (r4.startsWith("OMX.hisi.") == true) goto L24;
        if (r4.equals("c2.exynos.vp8.encoder") == true) goto L24;
        if (r4.equals("c2.qti.vp8.encoder") == true) goto L24;
        if (r4.equals("c2.mtk.vp8.encoder") == true) goto L24;
        return false;
    }

    private boolean isHardwareSupportedInCurrentSdkVp9(MediaCodecInfo r3) {
        String r4 = r3.getName();
        if (r4.startsWith("OMX.qcom.") == true) goto L7;
        if (r4.startsWith("OMX.Exynos.") == true) goto L7;
    L9:
        if (r4.startsWith("OMX.MTK.") == false) goto L11;
    L20:
        return true;
    L11:
        if (r4.startsWith("OMX.hisi.") == true) goto L20;
        if (r4.equals("c2.exynos.vp9.encoder") == true) goto L20;
        if (r4.equals("c2.qti.vp9.encoder") == true) goto L20;
        if (r4.equals("c2.mtk.vp9.encoder") == true) goto L20;
        return false;
    L7:
        if (Build.VERSION.SDK_INT >= 24) goto L20;
        goto L20
    }

    private boolean isMediaCodecAllowed(MediaCodecInfo r2) {
        Predicate<MediaCodecInfo> r0 = this.codecAllowedPredicate;
        if (r0 != null) goto L7;
        return true;
    L7:
        return r0.test(r2);
    }

    private boolean isSupportedCodec(MediaCodecInfo r4, VideoCodecMimeType r5) {
        if (MediaCodecUtils.codecSupportsType(r4, r5) == true) goto L6;
        return false;
    L6:
        if (MediaCodecUtils.selectColorFormat(MediaCodecUtils.ENCODER_COLOR_FORMATS, r4.getCapabilitiesForType(r5.mimeType())) != null) goto L9;
        return false;
    L9:
        if (isHardwareSupportedInCurrentSdk(r4, r5) == true) goto L11;
        return false;
    L11:
        if (isMediaCodecAllowed(r4) == false) goto L15;
        return true;
    L15:
        return false;
    }

    @Override // org.twebrtc.VideoEncoderFactory
    @Nullable
    public VideoEncoder createEncoder(VideoCodecInfo r13) {
        VideoCodecMimeType r4 = VideoCodecMimeType.valueOf(r13.getName());
        MediaCodecInfo r0 = findCodecForType(r4);
        if (r0 != null) goto L5;
        return null;
    L5:
        String r3 = r0.getName();
        String r2 = r4.mimeType();
        Integer r5 = MediaCodecUtils.selectColorFormat(MediaCodecUtils.TEXTURE_COLOR_FORMATS, r0.getCapabilitiesForType(r2));
        Integer r6 = MediaCodecUtils.selectColorFormat(MediaCodecUtils.ENCODER_COLOR_FORMATS, r0.getCapabilitiesForType(r2));
        if (r4 != VideoCodecMimeType.H264) goto L16;
        boolean r7 = H264Utils.isSameH264Profile(r13.params, MediaCodecUtils.getCodecProperties(r4, true));
        boolean r8 = H264Utils.isSameH264Profile(r13.params, MediaCodecUtils.getCodecProperties(r4, false));
        if (r7 == true) goto L11;
        if (r8 == true) goto L11;
        return null;
    L11:
        if (r7 == false) goto L16;
        if (isH264HighProfileSupported(r0) == true) goto L16;
        return null;
    L16:
        return new HardwareVideoEncoder(new MediaCodecWrapperFactoryImpl(), r3, r4, r5, r6, r13.params, com.yy.pushsvc.BuildConfig.VERSION_CODE, getForcedKeyFrameIntervalMs(r4, r3), createBitrateAdjuster(r4, r3), this.sharedContext);
    }

    @Override // org.twebrtc.VideoEncoderFactory
    public /* synthetic */ VideoEncoderFactory.VideoEncoderSelector getEncoderSelector() {
        return z.a(this);
    }

    @Override // org.twebrtc.VideoEncoderFactory
    public /* synthetic */ VideoCodecInfo[] getImplementations() {
        return z.b(this);
    }

    @Override // org.twebrtc.VideoEncoderFactory
    public VideoCodecInfo[] getSupportedCodecs() {
        ArrayList r0 = new ArrayList();
        VideoCodecMimeType[] r1 = CODEC_PROBE_LIST;
        int r2 = r1.length;
        int r4 = 0;
    L3:
        if (r4 >= r2) goto L14;
        VideoCodecMimeType r5 = r1[r4];
        MediaCodecInfo r6 = findCodecForType(r5);
        if (r6 == null) goto L12;
        String r7 = r5.name();
        if (r5 == VideoCodecMimeType.H264) goto L9;
    L11:
        r0.add(new VideoCodecInfo(r7, MediaCodecUtils.getCodecProperties(r5, false)));
        goto L12
    L9:
        if (isH264HighProfileSupported(r6) == false) goto L11;
        r0.add(new VideoCodecInfo(r7, MediaCodecUtils.getCodecProperties(r5, true)));
    L12:
        r4 = r4 + 1;
        goto L3
    L14:
        return (VideoCodecInfo[]) r0.toArray(new VideoCodecInfo[r0.size()]);
    }
}
