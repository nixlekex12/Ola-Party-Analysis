package com.venus;

import android.content.res.AssetManager;
import com.yy.hiyo.aab.aop.a;

/* JADX INFO: loaded from: classes4.dex */
public class Venus {
    private static VN_LogListener mLogListener;

    public static class VNTransform {
        public float rotation;
        public float scale;
        public float translateX;
        public float translateY;

        public VNTransform() {
            this.scale = 1.0f;
        }
    }

    public static class VN_AvatarBeardInfo {
        public int bottom;
        public int leftAndRight;
        public int top;

        public VN_AvatarBeardInfo() {
        }
    }

    public static class VN_AvatarData {
        public VN_AvatarBeardInfo beardInfo;
        public byte[] blendShapes;
        public float[] faceRect;
        public float[] faceShapes;
        public int gender;
        public int glass;
        public VN_AvatarHairInfo hairInfo;
        public boolean has;
        public int headCraft;
        public float[] headPose;

        public VN_AvatarData() {
        }
    }

    public static class VN_AvatarHairInfo {
        public int bang;
        public int hairLine;
        public int length;
        public int ponyTail;
        public int shortStraightHair;

        public VN_AvatarHairInfo() {
        }
    }

    public static class VN_Avatar_BlendShapeType {
        private static final String[] mFaceBlendShapeName = null;

        static {
            mFaceBlendShapeName = new String[]{"BrownDown_R", "BrownDown_L", "BrownOuterUp_R", "BrownOuterUp_L", "BrownInnerUp", "EyeLookUp_L", "EyeLookUp_R", "EyeLookDown_L", "EyeLookDown_R", "EyeLookIn_L", "EyeLookIn_R", "EyeLookOut_L", "EyeLookOut_R", "EyeBlink_L", "EyeBlink_R", "EyeSquint_L", "EyeSquint_R", "EyeWide_L", "EyeWide_R", "CheekPuff", "CheekSquint_R", "CheekSquint_L", "NoseSneer_L", "NoseSneer_R", "JawOpen", "JawForward", "JawLeft", "JawRight", "MouthFunnel", "MouthPucker", "MouthLeft", "MouthRight", "MouthRollUpper", "MouthRollLower", "MouthShrugUpper", "MouthShrugLower", "MouthClose", "MouthSmile_L", "MouthSmile_R", "MouthFrown_L", "MouthFrown_R", "MouthDimple_L", "MouthDimple_R", "MouthUpperUp_L", "MouthUpperUp_R", "MouthLowerDown_L", "MouthLowerDown_R", "MouthPress_L", "MouthPress_R", "MouthStretch_L", "MouthStretch_R", "TongueOut", "MouthLipForward"};
        }

        public VN_Avatar_BlendShapeType() {
        }

        public static String getName(int r1) {
            if (r1 >= 53) goto L7;
            if (r1 >= 0) goto L6;
            return null;
        L6:
            return mFaceBlendShapeName[r1];
        L7:
            return null;
        }
    }

    public static class VN_Avatar_FaceShapeType {
        private static final String[] mFaceShapeName = null;

        static {
            mFaceShapeName = new String[]{"EyebrowThickness", "EyebrowLength", "EyebrowHeight", "EyebrowRotation", "EyeSize", "EyeHeight", "EyeRotation", "EyeDistance", "NoseWidth", "NoseHeight", "NoseRotationX", "NoseRotationY", "MouthPosition", "MouthWidth", "MouthThicknessUpper", "MouthThicknessLower", "MouthRotation", "UpperLipWidth", "LowerLipWidth", "JawWidth", "JawHeight", "CheeksWidth"};
        }

        public VN_Avatar_FaceShapeType() {
        }

        public static String getName(int r1) {
            if (r1 >= 22) goto L7;
            if (r1 >= 0) goto L6;
            return null;
        L6:
            return mFaceShapeName[r1];
        L7:
            return null;
        }
    }

    public static class VN_Avatar_Type {
        public VN_Avatar_Type() {
        }
    }

    public static class VN_BodyContourFrameData {
        public float[] bodyRect;
        public float bodyScores;
        public float[] landmarkPoints;
        public float[] landmarkScores;
        public int numLandmarks;

        public VN_BodyContourFrameData() {
        }
    }

    public static class VN_BodyContourFrameDataArr {
        public VN_BodyContourFrameData[] bodyContourArr;
        public int bodyCount;

        public VN_BodyContourFrameDataArr() {
        }
    }

    public static class VN_BodyFrameData {
        public float[] bodyPoints;
        public int bodyPointsCount;
        public float[] bodyPointsScore;
        public int type;

        public VN_BodyFrameData() {
        }
    }

    public static class VN_BodyFrameDataArr {
        public VN_BodyFrameData[] bodyArr;
        public int bodyCount;

        public VN_BodyFrameDataArr() {
        }
    }

    public class VN_Detect_Mode {
        final /* synthetic */ Venus this$0;

        public VN_Detect_Mode(Venus r1) {
            this.this$0 = r1;
        }
    }

    public static class VN_FaceFrameData {
        public int faceLandmarksNum;
        public float[] facePoints;
        public float[] faceRect;
        public float[] faceScores;
        public float scores;

        public VN_FaceFrameData() {
        }
    }

    public static class VN_FaceFrameDataArr {
        public int faceCount;
        public VN_FaceFrameData[] faceItemArr;

        public VN_FaceFrameDataArr() {
        }
    }

    public static class VN_GestureFrameData {
        public float height;
        public int type;
        public float width;
        public float x;
        public float y;

        public VN_GestureFrameData() {
        }
    }

    public static class VN_GestureFrameDataArr {
        public VN_GestureFrameData[] arr;
        public int count;

        public VN_GestureFrameDataArr() {
        }
    }

    public static class VN_ImageData {
        public int channel;
        public byte[] data;
        public int height;
        public int width;

        public VN_ImageData() {
        }
    }

    public static class VN_KCFData {
        public float[] kcfBoxPoints;

        public VN_KCFData() {
        }
    }

    public static class VN_LipSyncData {
        public byte[] blendshapes;
        public int flag;
        public float[] head_pose;

        public VN_LipSyncData() {
        }

        public byte[] blendshapes53() {
            byte[] r0 = this.blendshapes;
            if (r0 != null) goto L6;
            return null;
        L6:
            byte r5 = r0[8];
            byte r6 = r0[9];
            byte r3 = r0[7];
            byte r2 = r0[6];
            byte r4 = r0[45];
            return new byte[]{r0[1], r0[0], r0[5], r0[4], (byte) (((double) (r0[2] + r0[3])) * 0.5d), r5, r5, r6, r6, r3, r2, r2, r3, r0[10], r0[11], r0[14], r0[15], r0[12], r0[13], (byte) (((double) (r0[18] + r0[19])) * 0.5d), r0[17], r0[16], r0[20], r0[21], r0[22], r0[24], r0[25], r0[26], r0[44], r0[43], r0[27], r0[28], r4, r4, 0, r0[41], (byte) (r0[42] / 10), r0[31], r0[32], r0[33], r0[34], r0[29], r0[30], r0[37], r0[38], r0[39], r0[40], 0, 0, r0[35], r0[36], 0, r0[23]};
        }
    }

    public interface VN_LogListener {
        void logCallBackFunc(String r1);
    }

    public class VN_MobilenetData {
        public long costTime;
        public String name;
        public int probability;
        final /* synthetic */ Venus this$0;

        public VN_MobilenetData(Venus r1, String r2) {
            this.this$0 = r1;
            this.name = r2;
        }

        public VN_MobilenetData(Venus r1, String r2, int r3) {
            this.this$0 = r1;
            this.name = r2;
            this.probability = r3;
        }

        public void updateData(String r1, int r2) {
            this.name = r1;
            this.probability = r2;
        }
    }

    public class VN_OrientationFormat {
        final /* synthetic */ Venus this$0;

        public VN_OrientationFormat(Venus r1) {
            this.this$0 = r1;
        }
    }

    public class VN_PixelFormat {
        final /* synthetic */ Venus this$0;

        public VN_PixelFormat(Venus r1) {
            this.this$0 = r1;
        }
    }

    public static class VN_PointF {
        public float x;
        public float y;

        public VN_PointF() {
        }
    }

    public static class VN_PointI {
        public int x;
        public int y;

        public VN_PointI() {
        }
    }

    public static class VN_Rect {
        public float height;
        public float left;
        public float top;
        public float width;

        public VN_Rect() {
            this.width = 128.0f;
            this.height = 128.0f;
        }
    }

    public static class VN_RectHars {
        public int bottom;
        public int left;
        public int right;
        public int top;

        public VN_RectHars() {
        }
    }

    public static class VN_SegmentCacheData {
        public int bytes;
        public byte[] data;
        public long timestamp;

        public VN_SegmentCacheData() {
        }
    }

    static {
        a.d("venusjni");     // Catch: UnsatisfiedLinkError -> L4
        return;
    L4:
        e = move-exception;
        e.printStackTrace();
    }

    public Venus() {
    }

    public static native float[] applyAudioDenoise(int r0, float[] r1);

    public static native int applyAvatar(int r0, int r1, int r2, int r3, int r4, byte[] r5, VN_AvatarData r6);

    public static native int applyAvatarFaceDetection(int r0, int r1, int r2, int r3, int r4, byte[] r5, VN_AvatarData r6);

    public static native int applyFaceCpu(int r0, int r1, long r2, int r4, int r5, byte[] r6, VN_FaceFrameDataArr r7);

    public static native int applyFaceCpu2(int r0, int r1, int r2, int r3, int r4, byte[] r5, VN_FaceFrameDataArr r6);

    public static native int applyLipSync(int r0, byte[] r1, int r2, int r3, int r4, boolean r5, VN_LipSyncData r6);

    public static native int audioDenoiseResetLSTM(int r0);

    public static native void benchTest(String r0, int[] r1);

    public static native int createFaceCpu(String[] r0, int r1);

    public static native int destoryAudioDenoise(int r0);

    public static native int destoryAvatar(int r0);

    public static native int destoryLipSync(int r0);

    public static native int destroyFaceCpu(int r0);

    public static native long getAddrOfApplyAudioDenoise();

    public static native long getAddrOfApplyVenusFace();

    public static native String getLipSyncConfig(int r0, String r1);

    public static native int getLogLevel();

    public static native String getVersion();

    public static native int initAudioDenoise(String r0);

    public static native int initAudioDenoiseAsset(AssetManager r0, String r1);

    public static native int initAvatar(String[] r0, int r1);

    public static native int initLipSync(String[] r0);

    public static native int initLipSyncAsset(AssetManager r0, String[] r1);

    private static void logCallbackFunc(String r1) {
        VN_LogListener r0 = mLogListener;
        if (r0 == null) goto L6;
        r0.logCallBackFunc(r1);
        return;
    }

    public static native void processFaceResult(VN_FaceFrameDataArr r0, boolean r1, int r2);

    public static native void readFacePoint(String r0, VN_FaceFrameDataArr r1);

    public static native byte[] readOutput();

    public static native int resetLipSync(int r0);

    public static native void saveFacePoint(String r0, int r1, int r2, float[] r3);

    public static native int setAvatarConfig(int r0, String r1, float r2);

    public static native int setAvatarConfig(int r0, String r1, int r2);

    public static native int setAvatarConfig(int r0, String r1, String r2);

    public static native int setLipSyncConfig(int r0, String r1, String r2);

    public static native int setLogCallback(VN_LogListener r0);

    public static native int setLogLevel(int r0);

    private static void setLogListener(VN_LogListener r0) {
        mLogListener = r0;
    }
}
