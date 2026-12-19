package com.ycloud.api.videorecord;

import java.util.HashMap;

/* JADX INFO: loaded from: classes4.dex */
public class CameraDataUtils {
    public static final HashMap<FlashMode, String> a = null;

    public static final enum CameraDataFormat extends Enum<CameraDataFormat> {
        private static final /* synthetic */ CameraDataFormat[] $VALUES = null;
        public static final CameraDataFormat CameraDataGray8 = null;
        public static final CameraDataFormat CameraDataNV21 = null;
        public static final CameraDataFormat CameraDataRGBA8888 = null;
        public static final CameraDataFormat CameraDataUnknown = null;
        public static final CameraDataFormat CameraDataYUV_888_Skip1 = null;

        static {
            CameraDataFormat r0 = new CameraDataFormat("CameraDataUnknown", 0);
            CameraDataUnknown = r0;
            CameraDataFormat r1 = new CameraDataFormat("CameraDataNV21", 1);
            CameraDataNV21 = r1;
            CameraDataFormat r3 = new CameraDataFormat("CameraDataGray8", 2);
            CameraDataGray8 = r3;
            CameraDataFormat r5 = new CameraDataFormat("CameraDataRGBA8888", 3);
            CameraDataRGBA8888 = r5;
            CameraDataFormat r7 = new CameraDataFormat("CameraDataYUV_888_Skip1", 4);
            CameraDataYUV_888_Skip1 = r7;
            $VALUES = new CameraDataFormat[]{r0, r1, r3, r5, r7};
        }

        private CameraDataFormat(String r1, int r2) {
            super(r1, r2);
        }

        public static CameraDataFormat valueOf(String r1) {
            return (CameraDataFormat) Enum.valueOf(CameraDataFormat.class, r1);
        }

        public static CameraDataFormat[] values() {
            return (CameraDataFormat[]) $VALUES.clone();
        }
    }

    public static final enum CameraFacing extends Enum<CameraFacing> {
        private static final /* synthetic */ CameraFacing[] $VALUES = null;
        public static final CameraFacing FacingBack = null;
        public static final CameraFacing FacingFront = null;
        public static final CameraFacing FacingUnknown = null;
        private final int value;

        static {
            CameraFacing r0 = new CameraFacing("FacingUnknown", 0, -1);
            FacingUnknown = r0;
            CameraFacing r1 = new CameraFacing("FacingBack", 1, 0);
            FacingBack = r1;
            CameraFacing r3 = new CameraFacing("FacingFront", 2, 1);
            FacingFront = r3;
            $VALUES = new CameraFacing[]{r0, r1, r3};
        }

        private CameraFacing(String r1, int r2, int r3) {
            super(r1, r2);
            this.value = r3;
        }

        public static CameraFacing valueOf(String r1) {
            return (CameraFacing) Enum.valueOf(CameraFacing.class, r1);
        }

        public static CameraFacing[] values() {
            return (CameraFacing[]) $VALUES.clone();
        }

        public int getValue() {
            return this.value;
        }
    }

    public static final enum CameraResolutionMode extends Enum<CameraResolutionMode> {
        private static final /* synthetic */ CameraResolutionMode[] $VALUES = null;
        public static final CameraResolutionMode CAMERA_RESOLUTION_PRECISE_MODE = null;
        public static final CameraResolutionMode CAMERA_RESOLUTION_RANGE_MODE = null;

        static {
            CameraResolutionMode r0 = new CameraResolutionMode("CAMERA_RESOLUTION_PRECISE_MODE", 0);
            CAMERA_RESOLUTION_PRECISE_MODE = r0;
            CameraResolutionMode r1 = new CameraResolutionMode("CAMERA_RESOLUTION_RANGE_MODE", 1);
            CAMERA_RESOLUTION_RANGE_MODE = r1;
            $VALUES = new CameraResolutionMode[]{r0, r1};
        }

        private CameraResolutionMode(String r1, int r2) {
            super(r1, r2);
        }

        public static CameraResolutionMode valueOf(String r1) {
            return (CameraResolutionMode) Enum.valueOf(CameraResolutionMode.class, r1);
        }

        public static CameraResolutionMode[] values() {
            return (CameraResolutionMode[]) $VALUES.clone();
        }
    }

    public static final enum CameraState extends Enum<CameraState> {
        private static final /* synthetic */ CameraState[] $VALUES = null;
        public static final CameraState CameraStateClosed = null;
        public static final CameraState CameraStateOpen = null;
        public static final CameraState CameraStatePreview = null;
        private final int value;

        static {
            CameraState r0 = new CameraState("CameraStateClosed", 0, 0);
            CameraStateClosed = r0;
            CameraState r1 = new CameraState("CameraStateOpen", 1, 1);
            CameraStateOpen = r1;
            CameraState r3 = new CameraState("CameraStatePreview", 2, 2);
            CameraStatePreview = r3;
            $VALUES = new CameraState[]{r0, r1, r3};
        }

        private CameraState(String r1, int r2, int r3) {
            super(r1, r2);
            this.value = r3;
        }

        public static CameraState valueOf(String r1) {
            return (CameraState) Enum.valueOf(CameraState.class, r1);
        }

        public static CameraState[] values() {
            return (CameraState[]) $VALUES.clone();
        }

        public int getValue() {
            return this.value;
        }
    }

    public static final enum FlashMode extends Enum<FlashMode> {
        private static final /* synthetic */ FlashMode[] $VALUES = null;
        public static final FlashMode FlashAuto = null;
        public static final FlashMode FlashOff = null;
        public static final FlashMode FlashOn = null;
        public static final FlashMode FlashRedEye = null;
        public static final FlashMode FlashTorch = null;
        private final int value;

        static {
            FlashMode r0 = new FlashMode("FlashOff", 0, 0);
            FlashOff = r0;
            FlashMode r1 = new FlashMode("FlashOn", 1, 1);
            FlashOn = r1;
            FlashMode r3 = new FlashMode("FlashTorch", 2, 2);
            FlashTorch = r3;
            FlashMode r5 = new FlashMode("FlashAuto", 3, 3);
            FlashAuto = r5;
            FlashMode r7 = new FlashMode("FlashRedEye", 4, 4);
            FlashRedEye = r7;
            $VALUES = new FlashMode[]{r0, r1, r3, r5, r7};
        }

        private FlashMode(String r1, int r2, int r3) {
            super(r1, r2);
            this.value = r3;
        }

        public static FlashMode valueOf(String r1) {
            return (FlashMode) Enum.valueOf(FlashMode.class, r1);
        }

        public static FlashMode[] values() {
            return (FlashMode[]) $VALUES.clone();
        }

        public int getValue() {
            return this.value;
        }
    }

    public static class a {
        public int a;
        public int b;
        public int c;
        public CameraResolutionMode d;
        public int e;

        public a() {
            this.b = 720;
            this.c = 1280;
            this.d = CameraResolutionMode.CAMERA_RESOLUTION_PRECISE_MODE;
            this.e = 30;
        }
    }

    public static class b {
        public int a;
        public int b;

        public b(int r1, int r2) {
            this.a = r1;
            this.b = r2;
        }

        public b(b r2) {
            if (r2 == null) goto L6;
            this.a = r2.a;
            this.b = r2.b;
            return;
        }

        public String toString() {
            return this.a + "x" + this.b;
        }
    }

    static {
        HashMap<FlashMode, String> r0 = new HashMap();
        a = r0;
        r0.put(FlashMode.FlashOff, "off");
        r0.put(FlashMode.FlashOn, "on");
        r0.put(FlashMode.FlashTorch, "torch");
        r0.put(FlashMode.FlashAuto, "auto");
        r0.put(FlashMode.FlashRedEye, "red-eye");
    }
}
