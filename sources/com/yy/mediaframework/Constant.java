package com.yy.mediaframework;

/* JADX INFO: loaded from: classes8.dex */
public final class Constant {
    public static float[] mtxIdentity;

    public static class AlignmentMask {
        public AlignmentMask() {
        }
    }

    public static final enum AnchorStatus extends Enum<AnchorStatus> {
        private static final /* synthetic */ AnchorStatus[] $VALUES = null;
        public static final AnchorStatus AnchorStatus_Encoding = null;
        public static final AnchorStatus AnchorStatus_Previewing = null;

        static {
            AnchorStatus r0 = new AnchorStatus("AnchorStatus_Previewing", 0);
            AnchorStatus_Previewing = r0;
            AnchorStatus r1 = new AnchorStatus("AnchorStatus_Encoding", 1);
            AnchorStatus_Encoding = r1;
            $VALUES = new AnchorStatus[]{r0, r1};
        }

        private AnchorStatus(String r1, int r2) {
            super(r1, r2);
        }

        public static AnchorStatus valueOf(String r1) {
            return (AnchorStatus) Enum.valueOf(AnchorStatus.class, r1);
        }

        public static AnchorStatus[] values() {
            return (AnchorStatus[]) $VALUES.clone();
        }
    }

    public static final class CameraState {
        public CameraState() {
        }
    }

    public static final enum CaptureFpsMode extends Enum<CaptureFpsMode> {
        private static final /* synthetic */ CaptureFpsMode[] $VALUES = null;
        public static final CaptureFpsMode AlignEncoder = null;
        public static final CaptureFpsMode FullSpeed = null;

        static {
            CaptureFpsMode r0 = new CaptureFpsMode("AlignEncoder", 0);
            AlignEncoder = r0;
            CaptureFpsMode r1 = new CaptureFpsMode("FullSpeed", 1);
            FullSpeed = r1;
            $VALUES = new CaptureFpsMode[]{r0, r1};
        }

        private CaptureFpsMode(String r1, int r2) {
            super(r1, r2);
        }

        public static CaptureFpsMode valueOf(String r1) {
            return (CaptureFpsMode) Enum.valueOf(CaptureFpsMode.class, r1);
        }

        public static CaptureFpsMode[] values() {
            return (CaptureFpsMode[]) $VALUES.clone();
        }
    }

    public static final enum CaptureMode extends Enum<CaptureMode> {
        private static final /* synthetic */ CaptureMode[] $VALUES = null;
        public static final CaptureMode TextureMode = null;
        public static final CaptureMode YuvMode = null;

        static {
            CaptureMode r0 = new CaptureMode("TextureMode", 0);
            TextureMode = r0;
            CaptureMode r1 = new CaptureMode("YuvMode", 1);
            YuvMode = r1;
            $VALUES = new CaptureMode[]{r0, r1};
        }

        private CaptureMode(String r1, int r2) {
            super(r1, r2);
        }

        public static CaptureMode valueOf(String r1) {
            return (CaptureMode) Enum.valueOf(CaptureMode.class, r1);
        }

        public static CaptureMode[] values() {
            return (CaptureMode[]) $VALUES.clone();
        }
    }

    public static final enum CaptureStrategy extends Enum<CaptureStrategy> {
        private static final /* synthetic */ CaptureStrategy[] $VALUES = null;
        public static final CaptureStrategy AutoMode = null;
        public static final CaptureStrategy PerformanceMode = null;
        public static final CaptureStrategy QualityMode = null;

        static {
            CaptureStrategy r0 = new CaptureStrategy("AutoMode", 0);
            AutoMode = r0;
            CaptureStrategy r1 = new CaptureStrategy("PerformanceMode", 1);
            PerformanceMode = r1;
            CaptureStrategy r3 = new CaptureStrategy("QualityMode", 2);
            QualityMode = r3;
            $VALUES = new CaptureStrategy[]{r0, r1, r3};
        }

        private CaptureStrategy(String r1, int r2) {
            super(r1, r2);
        }

        public static CaptureStrategy valueOf(String r1) {
            return (CaptureStrategy) Enum.valueOf(CaptureStrategy.class, r1);
        }

        public static CaptureStrategy[] values() {
            return (CaptureStrategy[]) $VALUES.clone();
        }
    }

    public static class CaptureType {
        public CaptureType() {
        }
    }

    public static final class CaptureVideoOrientation {
        public CaptureVideoOrientation() {
        }
    }

    public static class CommonCfg {
        public CommonCfg() {
        }
    }

    public static final enum DegradationStrategy extends Enum<DegradationStrategy> {
        private static final /* synthetic */ DegradationStrategy[] $VALUES = null;
        public static final DegradationStrategy Quality = null;
        public static final DegradationStrategy Smoothly = null;

        static {
            DegradationStrategy r0 = new DegradationStrategy("Quality", 0);
            Quality = r0;
            DegradationStrategy r1 = new DegradationStrategy("Smoothly", 1);
            Smoothly = r1;
            $VALUES = new DegradationStrategy[]{r0, r1};
        }

        private DegradationStrategy(String r1, int r2) {
            super(r1, r2);
        }

        public static DegradationStrategy valueOf(String r1) {
            return (DegradationStrategy) Enum.valueOf(DegradationStrategy.class, r1);
        }

        public static DegradationStrategy[] values() {
            return (DegradationStrategy[]) $VALUES.clone();
        }
    }

    public static final enum EncodedStream extends Enum<EncodedStream> {
        private static final /* synthetic */ EncodedStream[] $VALUES = null;
        public static final EncodedStream CameraStream = null;
        public static final EncodedStream NoneStream = null;
        public static final EncodedStream OriginStream = null;
        public static final EncodedStream ScreenStream = null;

        static {
            EncodedStream r0 = new EncodedStream("NoneStream", 0);
            NoneStream = r0;
            EncodedStream r1 = new EncodedStream("CameraStream", 1);
            CameraStream = r1;
            EncodedStream r3 = new EncodedStream("ScreenStream", 2);
            ScreenStream = r3;
            EncodedStream r5 = new EncodedStream("OriginStream", 3);
            OriginStream = r5;
            $VALUES = new EncodedStream[]{r0, r1, r3, r5};
        }

        private EncodedStream(String r1, int r2) {
            super(r1, r2);
        }

        public static EncodedStream valueOf(String r1) {
            return (EncodedStream) Enum.valueOf(EncodedStream.class, r1);
        }

        public static EncodedStream[] values() {
            return (EncodedStream[]) $VALUES.clone();
        }
    }

    public static final enum EncoderFilterType extends Enum<EncoderFilterType> {
        private static final /* synthetic */ EncoderFilterType[] $VALUES = null;
        public static final EncoderFilterType ENCODER_FILTER_UNKNONWN = null;
        public static final EncoderFilterType ENCODER_HARDWARE_H264 = null;
        public static final EncoderFilterType ENCODER_SOFTWARE_H264 = null;

        static {
            EncoderFilterType r0 = new EncoderFilterType("ENCODER_FILTER_UNKNONWN", 0);
            ENCODER_FILTER_UNKNONWN = r0;
            EncoderFilterType r1 = new EncoderFilterType("ENCODER_HARDWARE_H264", 1);
            ENCODER_HARDWARE_H264 = r1;
            EncoderFilterType r3 = new EncoderFilterType("ENCODER_SOFTWARE_H264", 2);
            ENCODER_SOFTWARE_H264 = r3;
            $VALUES = new EncoderFilterType[]{r0, r1, r3};
        }

        private EncoderFilterType(String r1, int r2) {
            super(r1, r2);
        }

        public static EncoderFilterType valueOf(String r1) {
            return (EncoderFilterType) Enum.valueOf(EncoderFilterType.class, r1);
        }

        public static EncoderFilterType[] values() {
            return (EncoderFilterType[]) $VALUES.clone();
        }
    }

    public static final enum EncoderInputMode extends Enum<EncoderInputMode> {
        private static final /* synthetic */ EncoderInputMode[] $VALUES = null;
        public static final EncoderInputMode BUFFER = null;
        public static final EncoderInputMode SURFACE = null;
        public static final EncoderInputMode UDEF = null;

        static {
            EncoderInputMode r0 = new EncoderInputMode("SURFACE", 0);
            SURFACE = r0;
            EncoderInputMode r1 = new EncoderInputMode("BUFFER", 1);
            BUFFER = r1;
            EncoderInputMode r3 = new EncoderInputMode("UDEF", 2);
            UDEF = r3;
            $VALUES = new EncoderInputMode[]{r0, r1, r3};
        }

        private EncoderInputMode(String r1, int r2) {
            super(r1, r2);
        }

        public static EncoderInputMode valueOf(String r1) {
            return (EncoderInputMode) Enum.valueOf(EncoderInputMode.class, r1);
        }

        public static EncoderInputMode[] values() {
            return (EncoderInputMode[]) $VALUES.clone();
        }
    }

    public static class EncoderState {
        public EncoderState() {
        }

        public static boolean blockStream(int r1) {
            if (r1 == 3) goto L7;
            if (r1 == 0) goto L7;
            return false;
        L7:
            return true;
        }

        public static boolean isStart(int r2) {
            if (r2 != 1) goto L5;
            return true;
        L5:
            if (r2 == 2) goto L10;
            return false;
        L10:
            return true;
        }

        public static boolean isStoped(int r1) {
            if (r1 != 3) goto L5;
            return true;
        L5:
            return false;
        }
    }

    public static final enum ExtraPerformance extends Enum<ExtraPerformance> {
        private static final /* synthetic */ ExtraPerformance[] $VALUES = null;
        public static final ExtraPerformance PsnrMode = null;

        static {
            ExtraPerformance r0 = new ExtraPerformance("PsnrMode", 0);
            PsnrMode = r0;
            $VALUES = new ExtraPerformance[]{r0};
        }

        private ExtraPerformance(String r1, int r2) {
            super(r1, r2);
        }

        public static ExtraPerformance valueOf(String r1) {
            return (ExtraPerformance) Enum.valueOf(ExtraPerformance.class, r1);
        }

        public static ExtraPerformance[] values() {
            return (ExtraPerformance[]) $VALUES.clone();
        }
    }

    public static class HiidoEncCodecID {
        public HiidoEncCodecID() {
        }
    }

    public static class MIME {
        public MIME() {
        }
    }

    public static final class MediaLibraryPictureFormat {
        public MediaLibraryPictureFormat() {
        }
    }

    public static final class MediaLibraryVideoCodec {
        public MediaLibraryVideoCodec() {
        }
    }

    public static final enum MultiLianmaiMode extends Enum<MultiLianmaiMode> {
        private static final /* synthetic */ MultiLianmaiMode[] $VALUES = null;
        public static final MultiLianmaiMode EightPersonMode = null;
        public static final MultiLianmaiMode FivePersonMode = null;
        public static final MultiLianmaiMode FourPersonMode = null;
        public static final MultiLianmaiMode NinePersonMode = null;
        public static final MultiLianmaiMode NormalMode = null;
        public static final MultiLianmaiMode SevenPersonMode = null;
        public static final MultiLianmaiMode SixPersonMode = null;
        public static final MultiLianmaiMode ThreePersonMode = null;
        public static final MultiLianmaiMode TwoPersonMode = null;

        static {
            MultiLianmaiMode r0 = new MultiLianmaiMode("NormalMode", 0);
            NormalMode = r0;
            MultiLianmaiMode r1 = new MultiLianmaiMode("TwoPersonMode", 1);
            TwoPersonMode = r1;
            MultiLianmaiMode r3 = new MultiLianmaiMode("ThreePersonMode", 2);
            ThreePersonMode = r3;
            MultiLianmaiMode r5 = new MultiLianmaiMode("FourPersonMode", 3);
            FourPersonMode = r5;
            MultiLianmaiMode r7 = new MultiLianmaiMode("FivePersonMode", 4);
            FivePersonMode = r7;
            MultiLianmaiMode r9 = new MultiLianmaiMode("SixPersonMode", 5);
            SixPersonMode = r9;
            MultiLianmaiMode r11 = new MultiLianmaiMode("SevenPersonMode", 6);
            SevenPersonMode = r11;
            MultiLianmaiMode r13 = new MultiLianmaiMode("EightPersonMode", 7);
            EightPersonMode = r13;
            MultiLianmaiMode r15 = new MultiLianmaiMode("NinePersonMode", 8);
            NinePersonMode = r15;
            $VALUES = new MultiLianmaiMode[]{r0, r1, r3, r5, r7, r9, r11, r13, r15};
        }

        private MultiLianmaiMode(String r1, int r2) {
            super(r1, r2);
        }

        public static MultiLianmaiMode valueOf(String r1) {
            return (MultiLianmaiMode) Enum.valueOf(MultiLianmaiMode.class, r1);
        }

        public static MultiLianmaiMode[] values() {
            return (MultiLianmaiMode[]) $VALUES.clone();
        }
    }

    public static final enum OrientationType extends Enum<OrientationType> {
        private static final /* synthetic */ OrientationType[] $VALUES = null;
        public static final OrientationType Auto = null;
        public static final OrientationType Forace = null;
        public static final OrientationType Normal = null;

        static {
            OrientationType r0 = new OrientationType("Normal", 0);
            Normal = r0;
            OrientationType r1 = new OrientationType("Auto", 1);
            Auto = r1;
            OrientationType r3 = new OrientationType("Forace", 2);
            Forace = r3;
            $VALUES = new OrientationType[]{r0, r1, r3};
        }

        private OrientationType(String r1, int r2) {
            super(r1, r2);
        }

        public static OrientationType valueOf(String r1) {
            return (OrientationType) Enum.valueOf(OrientationType.class, r1);
        }

        public static OrientationType[] values() {
            return (OrientationType[]) $VALUES.clone();
        }
    }

    public static final enum PreviewMode extends Enum<PreviewMode> {
        private static final /* synthetic */ PreviewMode[] $VALUES = null;
        public static final PreviewMode CanvasMode = null;
        public static final PreviewMode GlSurfaceMode = null;
        public static final PreviewMode TextureMode = null;

        static {
            PreviewMode r0 = new PreviewMode("TextureMode", 0);
            TextureMode = r0;
            PreviewMode r1 = new PreviewMode("GlSurfaceMode", 1);
            GlSurfaceMode = r1;
            PreviewMode r3 = new PreviewMode("CanvasMode", 2);
            CanvasMode = r3;
            $VALUES = new PreviewMode[]{r0, r1, r3};
        }

        private PreviewMode(String r1, int r2) {
            super(r1, r2);
        }

        public static PreviewMode valueOf(String r1) {
            return (PreviewMode) Enum.valueOf(PreviewMode.class, r1);
        }

        public static PreviewMode[] values() {
            return (PreviewMode[]) $VALUES.clone();
        }
    }

    public static class ProgramType {
        public ProgramType() {
        }
    }

    public class PublishType {
        final /* synthetic */ Constant this$0;

        public PublishType(Constant r1) {
            this.this$0 = r1;
        }
    }

    public static class RGBFormat {
        public RGBFormat() {
        }
    }

    public static class RotateAngle {
        public RotateAngle() {
        }
    }

    public static final enum ScaleMode extends Enum<ScaleMode> {
        private static final /* synthetic */ ScaleMode[] $VALUES = null;
        public static final ScaleMode AspectFill = null;
        public static final ScaleMode AspectFit = null;
        public static final ScaleMode ScacleToFill = null;

        static {
            ScaleMode r0 = new ScaleMode("AspectFill", 0);
            AspectFill = r0;
            ScaleMode r1 = new ScaleMode("AspectFit", 1);
            AspectFit = r1;
            ScaleMode r3 = new ScaleMode("ScacleToFill", 2);
            ScacleToFill = r3;
            $VALUES = new ScaleMode[]{r0, r1, r3};
        }

        private ScaleMode(String r1, int r2) {
            super(r1, r2);
        }

        public static ScaleMode valueOf(String r1) {
            return (ScaleMode) Enum.valueOf(ScaleMode.class, r1);
        }

        public static ScaleMode[] values() {
            return (ScaleMode[]) $VALUES.clone();
        }
    }

    public static class TextureType {
        public TextureType() {
        }
    }

    public static class VideoCodecEncodedType {
        public VideoCodecEncodedType() {
        }
    }

    public static class VideoCommonConfigMode {
        public VideoCommonConfigMode() {
        }
    }

    public static class VideoEncodePreset {
        public VideoEncodePreset() {
        }
    }

    public static final class VideoFrameType {
        public VideoFrameType() {
        }
    }

    public static final enum VideoStreamType extends Enum<VideoStreamType> {
        private static final /* synthetic */ VideoStreamType[] $VALUES = null;
        public static final VideoStreamType Camera = null;
        public static final VideoStreamType OriginData = null;
        public static final VideoStreamType Screen = null;
        public static final VideoStreamType Undef = null;

        static {
            VideoStreamType r0 = new VideoStreamType("Camera", 0);
            Camera = r0;
            VideoStreamType r1 = new VideoStreamType("Screen", 1);
            Screen = r1;
            VideoStreamType r3 = new VideoStreamType("OriginData", 2);
            OriginData = r3;
            VideoStreamType r5 = new VideoStreamType("Undef", 3);
            Undef = r5;
            $VALUES = new VideoStreamType[]{r0, r1, r3, r5};
        }

        private VideoStreamType(String r1, int r2) {
            super(r1, r2);
        }

        public static VideoStreamType valueOf(String r1) {
            return (VideoStreamType) Enum.valueOf(VideoStreamType.class, r1);
        }

        public static VideoStreamType[] values() {
            return (VideoStreamType[]) $VALUES.clone();
        }
    }

    public static final enum WaterMarkOrigin extends Enum<WaterMarkOrigin> {
        private static final /* synthetic */ WaterMarkOrigin[] $VALUES = null;
        public static final WaterMarkOrigin LeftBottom = null;
        public static final WaterMarkOrigin LeftTop = null;
        public static final WaterMarkOrigin RightBottom = null;
        public static final WaterMarkOrigin RightTop = null;

        static {
            WaterMarkOrigin r0 = new WaterMarkOrigin("LeftTop", 0);
            LeftTop = r0;
            WaterMarkOrigin r1 = new WaterMarkOrigin("LeftBottom", 1);
            LeftBottom = r1;
            WaterMarkOrigin r3 = new WaterMarkOrigin("RightTop", 2);
            RightTop = r3;
            WaterMarkOrigin r5 = new WaterMarkOrigin("RightBottom", 3);
            RightBottom = r5;
            $VALUES = new WaterMarkOrigin[]{r0, r1, r3, r5};
        }

        private WaterMarkOrigin(String r1, int r2) {
            super(r1, r2);
        }

        public static WaterMarkOrigin valueOf(String r1) {
            return (WaterMarkOrigin) Enum.valueOf(WaterMarkOrigin.class, r1);
        }

        public static WaterMarkOrigin[] values() {
            return (WaterMarkOrigin[]) $VALUES.clone();
        }
    }

    public static class YMFScaleMode {
        public YMFScaleMode() {
        }
    }

    public static class YUVFormat {
        public YUVFormat() {
        }
    }

    static {
        mtxIdentity = new float[]{1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f};
    }

    public Constant() {
    }
}
