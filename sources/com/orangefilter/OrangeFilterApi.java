package com.orangefilter;

import com.yy.hiyo.aab.aop.a;

/* JADX INFO: loaded from: classes4.dex */
public class OrangeFilterApi {
    private static BasketBallGameListener mBasketBallGameListener;

    public interface BasketBallGameListener {
        void basketBallGameCallbackFunc(int r1, OF_BasketballGameEventData r2);
    }

    public static class OF_BasketballGameData extends OF_GameData {
        public int gameMode;
        public int topScore;

        public OF_BasketballGameData() {
            this.type = 1;
        }
    }

    public static class OF_BasketballGameEventData {
        public int ballNo;
        public int finalScore;
        public int totalCombo;

        public OF_BasketballGameEventData() {
        }
    }

    public static class OF_FaceFrameData {
        public float[] facePoints;
        public float openMouthIntensity;

        public OF_FaceFrameData() {
        }
    }

    public static class OF_FrameData {
        public float[] cameraMat;
        public int curNode;
        public OF_FaceFrameData[] faceFrameDataArr;
        public boolean pickOn;
        public float[] pickPoint;
        public boolean pickResult;

        public OF_FrameData() {
            this.cameraMat = new float[16];
            this.pickPoint = new float[2];
        }
    }

    static abstract class OF_GameData {
        public int type;

        OF_GameData() {
        }
    }

    static {
        a.d("orangefilterjni");     // Catch: UnsatisfiedLinkError -> L4
        return;
    L4:
        e = move-exception;
        e.printStackTrace();
    }

    public OrangeFilterApi() {
    }

    public static native int apply3dArFilterRGB(int r0, int r1, int r2, int r3, int r4, int r5, int r6, int r7, int r8, OF_FrameData r9);

    public static native int applyArGiftRGB(int r0, int r1, int r2, int r3, int r4, int r5, int r6, int r7, int r8, OF_FrameData r9);

    public static native int applyBeautyRGB(int r0, int r1, int r2, int r3, int r4, int r5, int r6, int r7, int r8);

    public static native int applyCopyRGB(int r0, int r1, int r2, int r3, int r4, int r5, int r6, int r7, int r8);

    public static native int applyEffectRGB(int r0, int r1, int r2, int r3, int r4, int r5, int r6, int r7, int r8, OF_FrameData r9);

    public static native int applyFaceLiftingRGB(int r0, int r1, int r2, int r3, int r4, int r5, int r6, int r7, int r8, OF_FrameData r9);

    public static native int applyGameRGBA(int r0, int r1, int r2, int r3, int r4, int r5, int r6, int r7, int r8, int r9, OF_FrameData r10);

    public static native int applyLockedEffectRGB(int r0, int r1, int r2, int r3, int r4, int r5, int r6, int r7, int r8, OF_FrameData r9);

    public static native int applyLockingEffectRGB(int r0, int r1, int r2, int r3, int r4, int r5, int r6, int r7, int r8, OF_FrameData r9);

    public static native int applyLookupTableRGB(int r0, int r1, int r2, int r3, int r4, int r5, int r6, int r7, int r8);

    public static native int applySearchingEffectRGB(int r0, int r1, int r2, int r3, int r4, int r5, int r6, int r7, int r8, OF_FrameData r9);

    public static native int applyThinFaceRGB(int r0, int r1, int r2, int r3, int r4, int r5, int r6, int r7, int r8, OF_FrameData r9);

    public static void basketBallGameCallbackFunc(int r1, OF_BasketballGameEventData r2) {
        BasketBallGameListener r0 = mBasketBallGameListener;
        if (r0 == null) goto L6;
        r0.basketBallGameCallbackFunc(r1, r2);
        return;
    }

    public static native int createContext();

    public static native int createGameFromFile(int r0, String r1, String r2);

    public static native int destroyContext(int r0);

    public static native int destroyGame(int r0, int r1);

    public static void freeBasketBallGameListener(BasketBallGameListener r0) {
        mBasketBallGameListener = null;
    }

    public static native float getBeautyParamFromIndex(int r0, int r1);

    public static native int getCurrentEffectVersion(int r0);

    public static native float getEffectParam(int r0, int r1);

    public static native float getFaceLiftingValue(int r0, int r1);

    public static native float getThinFaceValue(int r0);

    public static native int nv12DownSample(byte[] r0, byte[] r1, int r2, int r3, int r4, int r5);

    public static native int pauseGame(int r0, int r1);

    public static native int remove3dArNode(int r0, int r1, int r2);

    public static native int restartArGiftAnimation(int r0);

    public static native int restartEffectAnimation(int r0);

    public static native int restartLockingAnimation(int r0);

    public static native int resumeGame(int r0, int r1);

    public static native int saveTexture(int r0, int r1, int r2, int r3, int r4, String r5);

    public static native int set3dArData(int r0, int r1, String r2, String r3);

    public static void setBasketBallGameListener(BasketBallGameListener r0) {
        mBasketBallGameListener = r0;
    }

    public static native int setBeautyParamFromIndex(int r0, int r1, float r2);

    public static native int setConfigBool(int r0, int r1, boolean r2);

    public static native int setConfigInt(int r0, int r1, int r2);

    public static native int setEffectParam(int r0, int r1, float r2);

    public static native int setFaceLiftingValue(int r0, int r1, float r2);

    public static native int setGameData(int r0, int r1, OF_GameData r2);

    public static native int setLookupTable(int r0, String r1);

    public static native int setLookupTableIntensity(int r0, float r1);

    public static native int setRadom3dArNode(int r0, int r1);

    public static native int setThinFaceValue(int r0, float r1);

    public static native int startGame(int r0, int r1);

    public static native int stopGame(int r0, int r1);

    public static native int updateArGiftFromData(int r0, String r1, String r2);

    public static native int updateArGiftFromFile(int r0, String r1, String r2);

    public static native int updateEffectFromData(int r0, String r1, String r2);

    public static native int updateEffectFromFile(int r0, String r1, String r2);

    public static native int updateLockedEffectFromData(int r0, String r1, String r2);

    public static native int updateLockedEffectFromFile(int r0, String r1, String r2);

    public static native int updateLockingEffectFromData(int r0, String r1, String r2);

    public static native int updateLockingEffectFromFile(int r0, String r1, String r2);

    public static native int updateSearchingEffectFromData(int r0, String r1, String r2);

    public static native int updateSearchingEffectFromFile(int r0, String r1, String r2);
}
