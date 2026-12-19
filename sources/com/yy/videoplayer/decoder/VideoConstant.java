package com.yy.videoplayer.decoder;

/* JADX INFO: loaded from: classes10.dex */
public final class VideoConstant {
    public static boolean powerfulCpuDevice;

    public static final enum CameraType extends Enum<CameraType> {
        private static final /* synthetic */ CameraType[] $VALUES = null;
        public static final CameraType FACING_BACK = null;
        public static final CameraType FACING_FRONT = null;

        static {
            CameraType r0 = new CameraType("FACING_FRONT", 0);
            FACING_FRONT = r0;
            CameraType r1 = new CameraType("FACING_BACK", 1);
            FACING_BACK = r1;
            $VALUES = new CameraType[]{r0, r1};
        }

        private CameraType(String r1, int r2) {
            super(r1, r2);
        }

        public static CameraType valueOf(String r1) {
            return (CameraType) Enum.valueOf(CameraType.class, r1);
        }

        public static CameraType[] values() {
            return (CameraType[]) $VALUES.clone();
        }
    }

    public static final class CaptureVideoOrientation {
        public CaptureVideoOrientation() {
        }
    }

    public static final class DecoderType {
        public DecoderType() {
        }
    }

    public static final class ErrorType {
        public ErrorType() {
        }
    }

    public static class ExtraData {
        public int[] layouts;
        public int ssrc;

        public ExtraData(int[] r1, int r2) {
            this.layouts = r1;
            this.ssrc = r2;
        }
    }

    public static final class MediaQualityLevel {
        public MediaQualityLevel() {
        }
    }

    public static final enum MirrorMode extends Enum<MirrorMode> {
        private static final /* synthetic */ MirrorMode[] $VALUES = null;
        public static final MirrorMode Disabled = null;
        public static final MirrorMode Enabled = null;

        static {
            MirrorMode r0 = new MirrorMode("Disabled", 0);
            Disabled = r0;
            MirrorMode r1 = new MirrorMode("Enabled", 1);
            Enabled = r1;
            $VALUES = new MirrorMode[]{r0, r1};
        }

        private MirrorMode(String r1, int r2) {
            super(r1, r2);
        }

        public static MirrorMode valueOf(String r1) {
            return (MirrorMode) Enum.valueOf(MirrorMode.class, r1);
        }

        public static MirrorMode[] values() {
            return (MirrorMode[]) $VALUES.clone();
        }
    }

    public static final enum OrientationType extends Enum<OrientationType> {
        private static final /* synthetic */ OrientationType[] $VALUES = null;
        public static final OrientationType Auto = null;
        public static final OrientationType Force = null;
        public static final OrientationType Normal = null;

        static {
            OrientationType r0 = new OrientationType("Normal", 0);
            Normal = r0;
            OrientationType r1 = new OrientationType("Auto", 1);
            Auto = r1;
            OrientationType r3 = new OrientationType("Force", 2);
            Force = r3;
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

    public static final class RenderType {
        public RenderType() {
        }
    }

    public static final enum RotationAngle extends Enum<RotationAngle> {
        private static final /* synthetic */ RotationAngle[] $VALUES = null;
        public static final RotationAngle ROTATION_0 = null;
        public static final RotationAngle ROTATION_180 = null;
        public static final RotationAngle ROTATION_270 = null;
        public static final RotationAngle ROTATION_90 = null;

        static {
            RotationAngle r0 = new RotationAngle("ROTATION_0", 0);
            ROTATION_0 = r0;
            RotationAngle r1 = new RotationAngle("ROTATION_90", 1);
            ROTATION_90 = r1;
            RotationAngle r3 = new RotationAngle("ROTATION_180", 2);
            ROTATION_180 = r3;
            RotationAngle r5 = new RotationAngle("ROTATION_270", 3);
            ROTATION_270 = r5;
            $VALUES = new RotationAngle[]{r0, r1, r3, r5};
        }

        private RotationAngle(String r1, int r2) {
            super(r1, r2);
        }

        public static RotationAngle valueOf(String r1) {
            return (RotationAngle) Enum.valueOf(RotationAngle.class, r1);
        }

        public static RotationAngle[] values() {
            return (RotationAngle[]) $VALUES.clone();
        }
    }

    public static final enum ScaleMode extends Enum<ScaleMode> {
        private static final /* synthetic */ ScaleMode[] $VALUES = null;
        public static final ScaleMode AspectFit = null;
        public static final ScaleMode ClipToBounds = null;
        public static final ScaleMode FillParent = null;
        public static final ScaleMode Original = null;

        static {
            ScaleMode r0 = new ScaleMode("FillParent", 0);
            FillParent = r0;
            ScaleMode r1 = new ScaleMode("AspectFit", 1);
            AspectFit = r1;
            ScaleMode r3 = new ScaleMode("ClipToBounds", 2);
            ClipToBounds = r3;
            ScaleMode r5 = new ScaleMode("Original", 3);
            Original = r5;
            $VALUES = new ScaleMode[]{r0, r1, r3, r5};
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

    public static final class VideoEncodePreset {
        public VideoEncodePreset() {
        }
    }

    public static final class VideoFormat {
        public VideoFormat() {
        }
    }

    public static final enum VideoViewMode extends Enum<VideoViewMode> {
        private static final /* synthetic */ VideoViewMode[] $VALUES = null;
        public static final VideoViewMode MultiMode = null;
        public static final VideoViewMode SingeMode = null;

        static {
            VideoViewMode r0 = new VideoViewMode("SingeMode", 0);
            SingeMode = r0;
            VideoViewMode r1 = new VideoViewMode("MultiMode", 1);
            MultiMode = r1;
            $VALUES = new VideoViewMode[]{r0, r1};
        }

        private VideoViewMode(String r1, int r2) {
            super(r1, r2);
        }

        public static VideoViewMode valueOf(String r1) {
            return (VideoViewMode) Enum.valueOf(VideoViewMode.class, r1);
        }

        public static VideoViewMode[] values() {
            return (VideoViewMode[]) $VALUES.clone();
        }
    }

    public static final enum VideoViewType extends Enum<VideoViewType> {
        private static final /* synthetic */ VideoViewType[] $VALUES = null;
        public static final VideoViewType CustomGLView = null;
        public static final VideoViewType GLView = null;
        public static final VideoViewType SFHardView = null;
        public static final VideoViewType SFView = null;
        public static final VideoViewType TXHardView = null;
        public static final VideoViewType TXView = null;

        static {
            VideoViewType r0 = new VideoViewType("GLView", 0);
            GLView = r0;
            VideoViewType r1 = new VideoViewType("SFView", 1);
            SFView = r1;
            VideoViewType r3 = new VideoViewType("TXView", 2);
            TXView = r3;
            VideoViewType r5 = new VideoViewType("SFHardView", 3);
            SFHardView = r5;
            VideoViewType r7 = new VideoViewType("TXHardView", 4);
            TXHardView = r7;
            VideoViewType r9 = new VideoViewType("CustomGLView", 5);
            CustomGLView = r9;
            $VALUES = new VideoViewType[]{r0, r1, r3, r5, r7, r9};
        }

        private VideoViewType(String r1, int r2) {
            super(r1, r2);
        }

        public static VideoViewType valueOf(String r1) {
            return (VideoViewType) Enum.valueOf(VideoViewType.class, r1);
        }

        public static VideoViewType[] values() {
            return (VideoViewType[]) $VALUES.clone();
        }
    }

    public static final class ViewState {
        public ViewState() {
        }
    }

    public static final enum ViewType extends Enum<ViewType> {
        private static final /* synthetic */ ViewType[] $VALUES = null;
        public static final ViewType CUSTOM_GL_VIDEO_VIEW_HIGH = null;
        public static final ViewType CUSTOM_GL_VIDEO_VIEW_HIGH_MULTIVIDEO = null;
        public static final ViewType CUSTOM_GL_VIDEO_VIEW_LOW = null;
        public static final ViewType CUSTOM_GL_VIDEO_VIEW_LOW_MULTIVIDEO = null;
        public static final ViewType GL_VIDEO_VIEW = null;
        public static final ViewType GL_VIDEO_VIEW_GLSURFACE = null;
        public static final ViewType GL_VIDEO_VIEW_MULTIVIDEO = null;
        public static final ViewType NO_GL_VIDEO_VIEW = null;
        public static final ViewType NO_GL_VIDEO_VIEW_MULTIVIDEO = null;
        public static final ViewType SURFACE_VIDEO_VIEW = null;

        static {
            ViewType r0 = new ViewType("SURFACE_VIDEO_VIEW", 0);
            SURFACE_VIDEO_VIEW = r0;
            ViewType r1 = new ViewType("NO_GL_VIDEO_VIEW", 1);
            NO_GL_VIDEO_VIEW = r1;
            ViewType r3 = new ViewType("NO_GL_VIDEO_VIEW_MULTIVIDEO", 2);
            NO_GL_VIDEO_VIEW_MULTIVIDEO = r3;
            ViewType r5 = new ViewType("CUSTOM_GL_VIDEO_VIEW_LOW", 3);
            CUSTOM_GL_VIDEO_VIEW_LOW = r5;
            ViewType r7 = new ViewType("CUSTOM_GL_VIDEO_VIEW_LOW_MULTIVIDEO", 4);
            CUSTOM_GL_VIDEO_VIEW_LOW_MULTIVIDEO = r7;
            ViewType r9 = new ViewType("CUSTOM_GL_VIDEO_VIEW_HIGH", 5);
            CUSTOM_GL_VIDEO_VIEW_HIGH = r9;
            ViewType r11 = new ViewType("CUSTOM_GL_VIDEO_VIEW_HIGH_MULTIVIDEO", 6);
            CUSTOM_GL_VIDEO_VIEW_HIGH_MULTIVIDEO = r11;
            ViewType r13 = new ViewType("GL_VIDEO_VIEW", 7);
            GL_VIDEO_VIEW = r13;
            ViewType r15 = new ViewType("GL_VIDEO_VIEW_MULTIVIDEO", 8);
            GL_VIDEO_VIEW_MULTIVIDEO = r15;
            ViewType r14 = new ViewType("GL_VIDEO_VIEW_GLSURFACE", 9);
            GL_VIDEO_VIEW_GLSURFACE = r14;
            $VALUES = new ViewType[]{r0, r1, r3, r5, r7, r9, r11, r13, r15, r14};
        }

        private ViewType(String r1, int r2) {
            super(r1, r2);
        }

        public static ViewType valueOf(String r1) {
            return (ViewType) Enum.valueOf(ViewType.class, r1);
        }

        public static ViewType[] values() {
            return (ViewType[]) $VALUES.clone();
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

    public VideoConstant() {
    }
}
