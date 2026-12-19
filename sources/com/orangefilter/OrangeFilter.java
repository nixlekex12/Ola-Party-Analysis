package com.orangefilter;

import android.content.res.AssetManager;
import android.util.Log;
import com.yy.hiyo.aab.aop.a;
import java.util.HashMap;

/* JADX INFO: loaded from: classes4.dex */
public class OrangeFilter {
    private static HashMap<String, ArCameraCallbackJsonHandler> mArCameraCallbackJsonHandlers;
    private static BasketBallGameListener mBasketBallGameListener;
    private static FaceGameListener mFaceGameListener;
    private static FoodGameListener mFoodGameListener;
    private static HashMap<Integer, GameEventCallbackJsonListener> mGameEventCallbackJsonListeners;
    private static OF_LogListener mLogListener;
    private static HashMap<Integer, MessageCallbackListener> mMessageCallbackListeners;
    private static PoseMatchGameListener mPoseMatchGameListener;
    private static WolfFaceGameListener mWolfFaceGameListener;

    public interface ArCameraCallbackJsonHandler {
        String onArCameraCallback(int r1, int r2, String r3);
    }

    public interface BasketBallGameListener {
        void basketBallGameCallbackFunc(int r1, BasketballGameEventData r2);
    }

    public static class BasketballGameData extends GameData {
        public int gameMode;
        public int topScore;

        public BasketballGameData() {
            this.type = 1;
        }
    }

    public static class BasketballGameEventData {
        public int ballNo;
        public int finalScore;
        public int totalCombo;

        public BasketballGameEventData() {
        }
    }

    public static class FaceGameData extends GameData {
        public int gameMode;
        public int initScore;
        public int initTime;
        public int isHideReady;
        public int isLowDevice;
        public int topScore;

        public FaceGameData() {
            this.type = 3;
        }
    }

    public static class FaceGameEventData {
        public FaceGameMatchFace[] matchFaces;

        public FaceGameEventData() {
        }
    }

    public static class FaceGameEventDataIn extends GameData {
        public String faceId;
        public int faceScore;
        public int faceType;
        public boolean matchEnable;
        public float moveSpeed;
        public int multipleCount;
        public float position;
        public int showScore;
        public int showTime;

        public FaceGameEventDataIn() {
            this.type = 3;
            this.faceId = "";
            this.position = 0.5f;
            this.moveSpeed = 170.0f;
            this.multipleCount = 1;
            this.matchEnable = true;
        }
    }

    public interface FaceGameListener {
        void onEvent(int r1, FaceGameEventData r2);
    }

    public static class FaceGameMatchFace {
        public String faceId;
        public float faceMatchTime;
        public int faceScore;
        public int faceType;

        public FaceGameMatchFace() {
        }
    }

    public static abstract class FilterExtData {
        public FilterExtData() {
        }
    }

    public static class FoodGameData extends GameData {
        public int faceIndex;
        public int gameMode;
        public int isLowDevice;
        public int isShowLogo;
        public int speedMode;
        public int topScore;

        public FoodGameData() {
            this.type = 2;
            this.gameMode = 4;
            this.faceIndex = -1;
            this.isShowLogo = 1;
        }
    }

    public static class FoodGameEventData {
        public int finalScore;
        public int goodCnt;
        public int perfectCnt;

        public FoodGameEventData() {
        }
    }

    public interface FoodGameListener {
        void foodGameCallbackFunc(int r1, FoodGameEventData r2);
    }

    public static abstract class GameData {
        public int type;

        public GameData() {
        }
    }

    public interface GameEventCallbackJsonListener {
        void onEvent(int r1, String r2);
    }

    public interface MessageCallbackListener {
        String onReceiveMessage(int r1, String r2);
    }

    public static class OF_ArCameraData {
        public float[] eulerAngles;
        public int state;
        public float[] transform;

        public OF_ArCameraData() {
            this.transform = new float[16];
            this.eulerAngles = new float[3];
        }
    }

    public static class OF_AudioFrameData {
        public float beat;
        public byte[] frequencyData;
        public float loudness;
        public float loudnessSmooth;
        public float microphoneVolume;
        public byte[] waveformData;

        public OF_AudioFrameData() {
        }
    }

    public static class OF_BodyFrameData {
        public float[] bodyPoints;
        public float[] bodyPointsScore;
        public float[] contourPoints;
        public float[] contourPointsScore;

        public OF_BodyFrameData() {
        }
    }

    public static class OF_EffectInfo {
        public String audioName;
        public int duration;
        public float fadeoutStart;
        public int filterCount;
        public int[] filterList;
        public boolean isFadeout;
        public int paramfCount;
        public String resPath;
        public int sceneCount;
        public int[] sceneList;
        public int version;

        public OF_EffectInfo() {
            this.filterList = new int[256];
            this.sceneList = new int[30];
        }
    }

    public static class OF_EffectTrackData {
        public int timestamp;
        public float x;
        public float y;

        public OF_EffectTrackData() {
        }
    }

    public static class OF_EffectTrackDataArr {
        public OF_EffectTrackData[] arr;

        public OF_EffectTrackDataArr() {
        }
    }

    public static class OF_FaceFrameData {
        public float[] facePoints;
        public boolean isBrowJump;
        public boolean isEyeBlink;
        public boolean isHeadPitch;
        public boolean isHeadYaw;
        public boolean isMouthOpen;
        public float openMouthIntensity;
        public float score;

        public OF_FaceFrameData() {
        }
    }

    public static class OF_FrameData {
        public OF_ArCameraData arCameraData;
        public OF_AudioFrameData audioFrameData;
        public OF_BodyFrameData[] bodyFrameDataArr;
        public float[] cameraMat;
        public int curNode;
        public OF_FaceFrameData[] faceFrameDataArr;
        public int format;
        public OF_GestureFrameData[] gestureFrameDataArr;
        public int height;
        public byte[] imageData;
        public boolean isUseOFFace;
        public boolean pickOn;
        public float[] pickPoint;
        public boolean pickResult;
        public int rotateType;
        public OF_SegmentFrameData segmentFrameData;
        public boolean trackOn;
        public int width;
        public int widthStep;

        public OF_FrameData() {
            this.format = 3;
            this.cameraMat = new float[16];
            this.pickPoint = new float[2];
        }
    }

    public static class OF_GestureFrameData {
        public float height;
        public int type;
        public float width;
        public float x;
        public float y;

        public OF_GestureFrameData() {
        }
    }

    public interface OF_LogListener {
        void logCallBackFunc(String r1);

        void logCallBackFunc2(String r1, int r2);
    }

    public interface OF_Param {
        String getName();

        int getType();
    }

    public static class OF_ParamBool implements OF_Param {
        public boolean defVal;
        public String name;
        public boolean val;

        public OF_ParamBool() {
        }

        @Override // com.orangefilter.OrangeFilter.OF_Param
        public String getName() {
            return this.name;
        }

        @Override // com.orangefilter.OrangeFilter.OF_Param
        public int getType() {
            return 2;
        }
    }

    public static class OF_ParamColor implements OF_Param {
        public float[] defVal;
        public String name;
        public float[] val;

        public OF_ParamColor() {
            this.val = new float[4];
            this.defVal = new float[4];
        }

        @Override // com.orangefilter.OrangeFilter.OF_Param
        public String getName() {
            return this.name;
        }

        @Override // com.orangefilter.OrangeFilter.OF_Param
        public int getType() {
            return 4;
        }
    }

    public static class OF_ParamEnum implements OF_Param {
        public int defVal;
        public String[] enumList;
        public String name;
        public int val;

        public OF_ParamEnum() {
        }

        @Override // com.orangefilter.OrangeFilter.OF_Param
        public String getName() {
            return this.name;
        }

        @Override // com.orangefilter.OrangeFilter.OF_Param
        public int getType() {
            return 3;
        }
    }

    public static class OF_ParamRes implements OF_Param {
        public String name;
        public String resName;
        public int resType;

        public OF_ParamRes() {
        }

        @Override // com.orangefilter.OrangeFilter.OF_Param
        public String getName() {
            return this.name;
        }

        @Override // com.orangefilter.OrangeFilter.OF_Param
        public int getType() {
            return 5;
        }
    }

    public static class OF_ParamString implements OF_Param {
        public String defVal;
        public String name;
        public String val;

        public OF_ParamString() {
        }

        @Override // com.orangefilter.OrangeFilter.OF_Param
        public String getName() {
            return this.name;
        }

        @Override // com.orangefilter.OrangeFilter.OF_Param
        public int getType() {
            return 7;
        }
    }

    public static class OF_Paramf implements OF_Param {
        public float defVal;
        public float maxVal;
        public float minVal;
        public String name;
        public float val;

        public OF_Paramf() {
        }

        @Override // com.orangefilter.OrangeFilter.OF_Param
        public String getName() {
            return this.name;
        }

        @Override // com.orangefilter.OrangeFilter.OF_Param
        public int getType() {
            return 0;
        }
    }

    public static class OF_Parami implements OF_Param {
        public int defVal;
        public int maxVal;
        public int minVal;
        public String name;
        public int val;

        public OF_Parami() {
        }

        @Override // com.orangefilter.OrangeFilter.OF_Param
        public String getName() {
            return this.name;
        }

        @Override // com.orangefilter.OrangeFilter.OF_Param
        public int getType() {
            return 1;
        }
    }

    public static class OF_ProfilerInfo {
        public float graphicsMemory;
        public float internalMemory;

        public OF_ProfilerInfo() {
        }
    }

    public static class OF_Rect {
        public float height;
        public float left;
        public float top;
        public float width;

        public OF_Rect() {
            this.width = 128.0f;
            this.height = 128.0f;
        }
    }

    public static class OF_SegmentFrameData {
        public OF_Texture bodyTexture;
        public OF_Texture clothesTexture;
        public OF_Texture hairTexture;

        public OF_SegmentFrameData() {
        }
    }

    public static class OF_Texture {
        public int format;
        public int height;
        public int target;
        public int textureID;
        public int width;

        public OF_Texture() {
        }
    }

    public static class OF_Transform {
        public float rotation;
        public float scale;
        public float translateX;
        public float translateY;

        public OF_Transform() {
            this.scale = 1.0f;
        }
    }

    public static class PoseMatchGameData extends GameData {
        public PoseMatchGameData() {
            this.type = 5;
        }
    }

    public static class PoseMatchGameEventData extends GameData {
        public int id;
        public String paramStr1;
        public String paramStr2;
        public String poseData;
        public float poseSimilarRatio;

        public PoseMatchGameEventData() {
            this.type = 5;
            this.poseData = "";
            this.paramStr1 = "";
            this.paramStr2 = "";
        }
    }

    public interface PoseMatchGameListener {
        void poseMatchGameCallbackFunc(int r1, PoseMatchGameEventData r2);
    }

    public static class TrackPlaneAnimFilterExtData extends FilterExtData {
        public int[] framePartition;
        public String[] musicFiles;
        public int timeInterval;

        public TrackPlaneAnimFilterExtData() {
            this.framePartition = new int[3];
            this.musicFiles = new String[3];
        }
    }

    public static class TrackTextFilterExtData extends FilterExtData {
        public String text;

        public TrackTextFilterExtData() {
        }
    }

    public static class WolfFaceGameData extends GameData {
        public int contentHeight;
        public int contentWidth;
        public int gameMode;
        public int initScore;
        public int initTime;
        public int isHideReady;
        public int isLowDevice;
        public int isShowDebugFace;
        public int topScore;

        public WolfFaceGameData() {
            this.type = 4;
            this.contentWidth = 1125;
        }
    }

    public static class WolfFaceGameEventData {
        public WolfFaceGameMatchFace[] matchFaces;

        public WolfFaceGameEventData() {
        }
    }

    public static class WolfFaceGameEventDataIn extends GameData {
        public String faceId;
        public int faceScore;
        public int faceStyle;
        public int faceType;
        public boolean isCleanUp;
        public int itemType;
        public boolean matchEnable;
        public float moveSpeed;
        public int multipleCount;
        public float position;
        public boolean showDoubleEnable;
        public int showScore;
        public int showTime;

        public WolfFaceGameEventDataIn() {
            this.type = 4;
            this.faceId = "";
            this.position = 0.5f;
            this.moveSpeed = 170.0f;
            this.multipleCount = 1;
            this.matchEnable = true;
        }
    }

    public interface WolfFaceGameListener {
        void onEvent(int r1, WolfFaceGameEventData r2);
    }

    public static class WolfFaceGameMatchFace {
        public String faceId;
        public float faceMatchTime;
        public int faceScore;
        public int faceType;
        public int itemType;

        public WolfFaceGameMatchFace() {
        }
    }

    static {
        mGameEventCallbackJsonListeners = new HashMap();
        mMessageCallbackListeners = new HashMap();
        mArCameraCallbackJsonHandlers = new HashMap();
        a.d("orangefilterjni");     // Catch: UnsatisfiedLinkError -> L5
        return;
    L5:
        e = move-exception;
        e.printStackTrace();
    }

    public OrangeFilter() {
    }

    public static native int apply3dArFilter(int r0, int r1, int r2, int r3, int r4, int r5, int r6, int r7, int r8, int r9, OF_FrameData r10);

    public static native int applyArCamera(int r0, int r1, Object r2, OF_ArCameraData r3);

    public static native int applyAvatar(int r0, int r1, OF_FrameData r2);

    public static native int applyDoubleEffect(int r0, int r1, int r2, float r3, boolean r4, int r5, int r6, int r7, int r8, int r9, int r10, int r11, int r12, OF_FrameData r13);

    public static native int applyEffect(int r0, int r1, int r2, int r3, int r4, int r5, int r6, int r7, int r8, int r9, OF_FrameData r10);

    public static native int applyFilter(int r0, int r1, int r2, int r3, int r4, int r5, int r6, int r7, int r8, int r9, OF_FrameData r10);

    public static native int applyFrame(int r0, int r1, OF_Texture[] r2, OF_Texture[] r3);

    public static native int applyFrameBatchTransit(int r0, int[] r1, int[] r2, int r3, float r4, OF_Texture[] r5, OF_Texture[] r6, int[] r7);

    public static native int applyFrameTransit(int r0, int r1, int r2, int r3, float r4, OF_Texture[] r5, OF_Texture[] r6);

    public static native int applyGameRGBA(int r0, int r1, int r2, int r3, int r4, int r5, int r6, int r7, int r8, int r9, OF_FrameData r10);

    public static void basketBallGameCallbackFunc(int r1, BasketballGameEventData r2) {
        BasketBallGameListener r0 = mBasketBallGameListener;
        if (r0 == null) goto L6;
        r0.basketBallGameCallbackFunc(r1, r2);
        return;
    }

    public static native int clearCachedResource(int r0);

    public static int createArCamera(int r1, int r2, ArCameraCallbackJsonHandler r3) {
        int r4 = createArCameraJni(r1, r2);
        if (r3 == null) goto L5;
        String r5 = getArCameraCallbackKey(r1, r4);
        mArCameraCallbackJsonHandlers.put(r5, r3);
    L5:
        return r4;
    }

    private static native int createArCameraJni(int r0, int r1);

    public static native int createAvatar(int r0, String r1, int r2);

    public static native int createContext();

    public static native int createContextExt(String r0);

    public static native int createEffectFromData(int r0, String r1, String r2);

    public static native int createEffectFromFile(int r0, String r1, String r2);

    public static native int createEffectFromPackage(int r0, String r1, String r2, String r3);

    public static native int createEffectFromPackageMemory(int r0, String r1, int r2, String r3, String r4);

    public static native int createFilter(int r0, String r1);

    public static native int createGameFromFile(int r0, String r1, String r2);

    public static int destroyArCamera(int r2, int r3) {
        String r0 = getArCameraCallbackKey(r2, r3);
        if (mArCameraCallbackJsonHandlers.containsKey(r0) == false) goto L6;
        mArCameraCallbackJsonHandlers.remove(r0);
    L6:
        return destroyArCameraJni(r2, r3);
    }

    private static native int destroyArCameraJni(int r0, int r1);

    public static native int destroyAvatar(int r0, int r1);

    public static native int destroyContext(int r0);

    public static native int destroyEffect(int r0, int r1);

    public static native int destroyFilter(int r0, int r1);

    public static native int destroyGame(int r0, int r1);

    public static native int extractAssetsDir(AssetManager r0, String r1, String r2);

    public static void faceGameCallbackFunc(int r1, FaceGameEventData r2) {
        FaceGameListener r0 = mFaceGameListener;
        if (r0 == null) goto L6;
        r0.onEvent(r1, r2);
        return;
    }

    public static void foodGameCallbackFunc(int r1, FoodGameEventData r2) {
        FoodGameListener r0 = mFoodGameListener;
        if (r0 == null) goto L6;
        r0.foodGameCallbackFunc(r1, r2);
        return;
    }

    public static void freeBasketBallGameListener(BasketBallGameListener r0) {
        mBasketBallGameListener = null;
    }

    public static void freeFaceGameListener() {
        mFoodGameListener = null;
    }

    public static void freeFoodGameListener(FoodGameListener r0) {
        mFoodGameListener = null;
    }

    public static void freeGameEventCallbackJsonListener(int r2) {
        if (mGameEventCallbackJsonListeners.containsKey(Integer.valueOf(r2)) == false) goto L6;
        mGameEventCallbackJsonListeners.remove(Integer.valueOf(r2));
        return;
    }

    public static void freeMessageCallbackListener(int r1, int r2) {
        if (mMessageCallbackListeners.containsKey(Integer.valueOf(r2)) == false) goto L5;
        mMessageCallbackListeners.remove(Integer.valueOf(r2));
        return;
    L5:
        Log.e("OrangeFilter", "freeMessageCallbackListener error: id not exist");
    }

    public static void freePoseMatchGameListener(PoseMatchGameListener r0) {
        mPoseMatchGameListener = null;
    }

    public static void freeWolfFaceGameListener() {
        mWolfFaceGameListener = null;
    }

    private static String getArCameraCallbackKey(int r1, int r2) {
        return r1 + ":" + r2;
    }

    public static native int getEffectInfo(int r0, int r1, OF_EffectInfo r2);

    public static native float getEffectParam(int r0, int r1, int r2);

    public static native float getFilterDefaultParamf(int r0, int r1, int r2);

    public static native int getFilterExtData(int r0, int r1, FilterExtData r2);

    public static native int getFilterParamCount(int r0, int r1);

    public static native OF_Param getFilterParamData(int r0, int r1, String r2);

    public static native float getFilterParamf(int r0, int r1, int r2);

    public static native int getFilterParamfData(int r0, int r1, int r2, OF_Paramf r3);

    public static native String getFilterSubType(int r0, int r1);

    public static native String getFilterType(int r0, int r1);

    public static native int getLogLevel();

    public static native int getProfilerInfo(int r0, int r1, OF_ProfilerInfo r2);

    public static native int getRequiredFrameData(int r0, int[] r1);

    public static native int getRequiredInputCount(int r0, int r1);

    public static native int getRequiredOutputCount(int r0, int r1);

    public static native int initFaceDanceGame();

    public static native boolean isAllowSameInputOutput(int r0, int r1);

    public static native int isSupportEffect(int r0, String r1);

    private static void logCallbackFunc(String r1) {
        OF_LogListener r0 = mLogListener;
        if (r0 == null) goto L6;
        r0.logCallBackFunc(r1);
        return;
    }

    private static void logCallbackFunc2(String r1, int r2) {
        OF_LogListener r0 = mLogListener;
        if (r0 == null) goto L6;
        r0.logCallBackFunc2(r1, r2);
        return;
    }

    public static native int nv12DownSample(byte[] r0, byte[] r1, int r2, int r3, int r4, int r5);

    public static String onArCameraCallbackJson(int r2, int r3, String r4) {
        String r0 = getArCameraCallbackKey(r2, r3);
        if (mArCameraCallbackJsonHandlers.containsKey(r0) == true) goto L5;
        return null;
    L5:
        return mArCameraCallbackJsonHandlers.get(r0).onArCameraCallback(r2, r3, r4);
    }

    public static void onGameEventCallbackJson(int r2, String r3) {
        if (mGameEventCallbackJsonListeners.containsKey(Integer.valueOf(r2)) == false) goto L6;
        mGameEventCallbackJsonListeners.get(Integer.valueOf(r2)).onEvent(r2, r3);
        return;
    }

    private static String onReceiveMessage(int r2, String r3) {
        if (mMessageCallbackListeners.containsKey(Integer.valueOf(r2)) == true) goto L5;
        return null;
    L5:
        return mMessageCallbackListeners.get(Integer.valueOf(r2)).onReceiveMessage(r2, r3);
    }

    public static native int pauseEffectAnimation(int r0, int r1);

    public static native int pauseGame(int r0, int r1);

    public static native int playEffectAnimation(int r0, int r1);

    public static void poseMatchGameCallbackFunc(int r1, PoseMatchGameEventData r2) {
        PoseMatchGameListener r0 = mPoseMatchGameListener;
        if (r0 == null) goto L6;
        r0.poseMatchGameCallbackFunc(r1, r2);
        return;
    }

    public static native int prepareFrameData(int r0, int r1, int r2, OF_FrameData r3);

    public static native int reconstructAvatar(int r0, int r1, OF_FrameData r2, String r3);

    public static native int restartEffectAnimation(int r0, int r1);

    public static native int resumeGame(int r0, int r1);

    public static native int seekEffectAnimation(int r0, int r1, int r2);

    public static native int sendGameEvent(int r0, int r1, int r2, GameData r3);

    public static native int sendGameEventJson(int r0, int r1, String r2);

    public static native String sendMessage(int r0, int r1, String r2);

    public static native int set3dArData(int r0, int r1, int r2, String r3, String r4);

    public static native int setAvatarConfigBool(int r0, int r1, int r2, boolean r3);

    public static void setBasketBallGameListener(BasketBallGameListener r0) {
        mBasketBallGameListener = r0;
    }

    public static native int setCheckHeadPoseEstimateResult(int r0, boolean r1);

    public static native int setConfigBool(int r0, int r1, boolean r2);

    public static native int setConfigFloat(int r0, int r1, float r2);

    public static native int setConfigInt(int r0, int r1, int r2);

    public static native int setEffectMirrorMode(int r0, int r1, int r2);

    public static native int setEffectParam(int r0, int r1, int r2, float r3);

    public static native int setEffectTrackData(int r0, int r1, OF_EffectTrackDataArr r2);

    public static void setFaceGameListener(FaceGameListener r0) {
        mFaceGameListener = r0;
    }

    public static native int setFilterExtData(int r0, int r1, FilterExtData r2);

    public static native int setFilterParamData(int r0, int r1, String r2, OF_Param r3);

    public static native float setFilterParamf(int r0, int r1, int r2, float r3);

    public static void setFoodGameListener(FoodGameListener r0) {
        mFoodGameListener = r0;
    }

    public static native int setGameData(int r0, int r1, GameData r2);

    public static void setGameEventCallbackJsonListener(int r1, GameEventCallbackJsonListener r2) {
        mGameEventCallbackJsonListeners.put(Integer.valueOf(r1), r2);
    }

    public static native int setLogCallback(OF_LogListener r0);

    public static native int setLogCallback2(OF_LogListener r0);

    public static native int setLogLevel(int r0);

    private static void setLogListener(OF_LogListener r0) {
        mLogListener = r0;
    }

    public static native int setLookupTable(int r0, int r1, String r2);

    private static native int setMessageCallbackListener(int r0, int r1);

    public static int setMessageCallbackListener(int r2, int r3, MessageCallbackListener r4) {
        if (mMessageCallbackListeners.containsKey(Integer.valueOf(r3)) == true) goto L5;
        int r5 = setMessageCallbackListener(r2, r3);
        mMessageCallbackListeners.put(Integer.valueOf(r3), r4);
        return r5;
    L5:
        Log.e("OrangeFilter", "setMessageCallbackListener error: id had exist");
        return 1;
    }

    public static void setPoseMatchGameListener(PoseMatchGameListener r0) {
        mPoseMatchGameListener = r0;
    }

    public static void setWolfFaceGameListener(WolfFaceGameListener r0) {
        mWolfFaceGameListener = r0;
    }

    public static native int startGame(int r0, int r1);

    public static native int stopGame(int r0, int r1);

    public static native int unInitFaceDanceGame();

    public static native int updateEffectFromData(int r0, int r1, String r2, String r3);

    public static native int updateEffectFromFile(int r0, int r1, String r2, String r3);

    public static native int updateFrameData(int r0, int[] r1, int r2, int r3, OF_FrameData r4);

    public static void wolfFaceGameCallbackFunc(int r1, WolfFaceGameEventData r2) {
        WolfFaceGameListener r0 = mWolfFaceGameListener;
        if (r0 == null) goto L6;
        r0.onEvent(r1, r2);
        return;
    }
}
