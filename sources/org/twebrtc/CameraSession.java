package org.twebrtc;

/* JADX INFO: loaded from: classes12.dex */
public interface CameraSession {

    public interface CreateSessionCallback {
        void onDone(CameraSession r1);

        void onFailure(FailureType r1, String r2);
    }

    public interface Events {
        void onCameraClosed(CameraSession r1);

        void onCameraDisconnected(CameraSession r1);

        void onCameraError(CameraSession r1, String r2);

        void onCameraOpening();

        void onFrameCaptured(CameraSession r1, VideoFrame r2);
    }

    public static final enum FailureType extends Enum<FailureType> {
        public static final /* synthetic */ FailureType[] $VALUES = null;
        public static final FailureType DISCONNECTED = null;
        public static final FailureType ERROR = null;

        static {
            FailureType r0 = new FailureType("ERROR", 0);
            ERROR = r0;
            FailureType r1 = new FailureType("DISCONNECTED", 1);
            DISCONNECTED = r1;
            $VALUES = new FailureType[]{r0, r1};
        }

        public FailureType(String r1, int r2) {
            super(r1, r2);
        }

        public static FailureType valueOf(String r1) {
            return (FailureType) Enum.valueOf(FailureType.class, r1);
        }

        public static FailureType[] values() {
            return (FailureType[]) $VALUES.clone();
        }
    }

    void stop();
}
