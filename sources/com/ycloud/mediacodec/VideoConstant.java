package com.ycloud.mediacodec;

/* JADX INFO: loaded from: classes4.dex */
public class VideoConstant {
    public static float[] mtxIdentity;

    public static final class MediaLibraryPictureFormat {
        public MediaLibraryPictureFormat() {
        }
    }

    public static final enum ScaleMode extends Enum<ScaleMode> {
        private static final /* synthetic */ ScaleMode[] $VALUES = null;
        public static final ScaleMode AspectFit = null;
        public static final ScaleMode ClipToBounds = null;
        public static final ScaleMode FillParent = null;

        static {
            ScaleMode r0 = new ScaleMode("FillParent", 0);
            FillParent = r0;
            ScaleMode r1 = new ScaleMode("AspectFit", 1);
            AspectFit = r1;
            ScaleMode r3 = new ScaleMode("ClipToBounds", 2);
            ClipToBounds = r3;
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

    public static class VideoEncodePreset {
        public VideoEncodePreset() {
        }
    }

    public static final class VideoFrameType {
        public VideoFrameType() {
        }
    }

    static {
        mtxIdentity = new float[]{1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f};
    }

    public VideoConstant() {
    }
}
