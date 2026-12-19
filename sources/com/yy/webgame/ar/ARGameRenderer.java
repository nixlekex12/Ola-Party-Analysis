package com.yy.webgame.ar;

import android.content.Context;
import android.util.Log;
import android.view.MotionEvent;
import com.inmobi.commons.core.configs.AdConfig;
import java.lang.ref.WeakReference;
import org.cocos2dx.lib.js.Cocos2dxHelper;
import org.cocos2dx.lib.js.ar.RendererLogic;

/* JADX INFO: loaded from: classes10.dex */
public class ARGameRenderer {
    private static final char[] HEX_ARRAY = null;
    private static int sFrameDataRequestType = 1;
    private static int sGameLauncherID;
    private static ARGameRenderer sInstance;
    private static final Object sInstanceLock = null;
    private FrameData mFrameData;
    private boolean mIsDebugEnabled;
    private boolean mIsRenderSizeDirty;
    private boolean mIsViewSizeDirty;
    private int mRenderHeight;
    private int mRenderWidth;
    private RendererLogic mRendererLogic;
    private int mViewHeight;
    private int mViewWidth;
    private WeakReference<IARGameRendererCallback> mWeakARGameRendererCallback;
    private WeakReference<Context> mWeakContext;

    public static class BodyFrameData {
        public float[] bodyPoints;
        public float[] bodyPointsScore;
        public float[] contourPoints;
        public float[] contourPointsScore;

        public BodyFrameData() {
        }
    }

    public static class FaceFrameData {
        public float[] facePoints;
        public boolean isBrowJump;
        public boolean isEyeBlink;
        public boolean isHeadPitch;
        public boolean isHeadYaw;
        public boolean isMouthOpen;
        public float openMouthIntensity;

        public FaceFrameData() {
        }
    }

    public static class FrameData {
        public int bodyCount;
        public final BodyFrameData[] bodyFrameDataArr;
        public float[] cameraMat;
        public int curNode;
        public int faceCount;
        public final FaceFrameData[] faceFrameDataArr;
        public int format;
        public int gestureCount;
        public final GestureFrameData[] gestureFrameDataArr;
        public final SegmentFrameData hairSegFrameData;
        public int height;
        public byte[] imageData;
        public boolean pickOn;
        public float[] pickPoint;
        public boolean pickResult;
        public int rotateType;
        public final SegmentFrameData segmentFrameData;
        public boolean trackOn;
        public int width;
        public int widthStep;

        public FrameData() {
            int r0 = 0;
            this.widthStep = 0;
            this.format = 3;
            this.rotateType = 0;
            this.faceFrameDataArr = new FaceFrameData[5];
            this.faceCount = 0;
            this.gestureFrameDataArr = new GestureFrameData[10];
            this.gestureCount = 0;
            this.bodyFrameDataArr = new BodyFrameData[5];
            this.bodyCount = 0;
            this.segmentFrameData = new SegmentFrameData();
            this.hairSegFrameData = new SegmentFrameData();
            this.cameraMat = new float[16];
            this.pickPoint = new float[2];
            int r1 = 0;
        L3:
            FaceFrameData[] r2 = this.faceFrameDataArr;
            if (r1 >= r2.length) goto L6;
            r2[r1] = new FaceFrameData();
            r1 = r1 + 1;
            goto L3
        L6:
            int r3 = 0;
        L7:
            GestureFrameData[] r4 = this.gestureFrameDataArr;
            if (r3 >= r4.length) goto L10;
            r4[r3] = new GestureFrameData();
            r3 = r3 + 1;
        L10:
            BodyFrameData[] r5 = this.bodyFrameDataArr;
            if (r0 >= r5.length) goto L13;
            r5[r0] = new BodyFrameData();
            r0 = r0 + 1;
            goto L10
        }
    }

    public static class GestureFrameData {
        public float height;
        public int type;
        public float width;
        public float x;
        public float y;

        public GestureFrameData() {
        }
    }

    public static class SegmentFrameData {
        public int segmentTextureHeight;
        public int segmentTextureID;
        public int segmentTextureTarget;
        public int segmentTextureWidth;

        public SegmentFrameData() {
        }
    }

    static {
        sInstanceLock = new Object();
        HEX_ARRAY = "0123456789ABCDEF".toCharArray();
    }

    public ARGameRenderer() {
        this.mIsDebugEnabled = false;
        this.mRendererLogic = null;
        this.mIsViewSizeDirty = false;
        this.mIsRenderSizeDirty = false;
        this.mFrameData = new FrameData();
        Log.i("ARGameRenderer", "constructor: " + this);
    }

    public static /* synthetic */ int access$000() {
        return sGameLauncherID;
    }

    public static /* synthetic */ void access$100(String r0, int r1) {
        nativeSendMessage(r0, r1);
    }

    public static /* synthetic */ FrameData access$200(ARGameRenderer r0) {
        return r0.mFrameData;
    }

    public static /* synthetic */ int access$300(FrameData r0, int r1) {
        return nativeUpdateFrameData(r0, r1);
    }

    public static String bytesToHex(byte[] r6) {
        char[] r0 = new char[r6.length * 3];
        int r1 = 0;
    L4:
        if (r1 >= r6.length) goto L7;
        int r2 = r6[r1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int r3 = r1 * 3;
        char[] r4 = HEX_ARRAY;
        r0[r3] = r4[r2 >>> 4];
        r0[r3 + 1] = r4[r2 & 15];
        r0[r3 + 2] = ',';
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r0);
    }

    private String floatArrayToString(float[] r4) {
        StringBuffer r0 = new StringBuffer();
        if (r4 == null) goto L12;
        r0.append("[");
        int r1 = 0;
    L6:
        if (r1 >= r4.length) goto L11;
        r0.append(r4[r1]);
        if (r1 == (r4.length - 1)) goto L10;
        r0.append(", ");
    L10:
        r1 = r1 + 1;
        goto L6
    L11:
        String r5 = "]";
    L13:
        r0.append(r5);
        return r0.toString();
    L12:
        r5 = "null";
        goto L13
    }

    public static synchronized ARGameRenderer getInstance() {
        monitor-enter(ARGameRenderer.class);
        ARGameRenderer r1 = sInstance;     // Catch: Throwable -> L7
        monitor-exit(ARGameRenderer.class);
        return r1;
    L7:
        th = move-exception;
        throw th;
    }

    private static native void nativeSendMessage(String r0, int r1);

    private static native int nativeUpdateFrameData(FrameData r0, int r1);

    private static void onPauseAudioJNI(int r2) {
        ARGameRenderer r0 = getInstance();
        if (r0 != null) goto L5;
        return;
    L5:
        WeakReference<IARGameRendererCallback> r1 = r0.mWeakARGameRendererCallback;
        if (r1 != null) goto L9;
        Log.e("ARGameRenderer", "callback was not set");
        return;
    L9:
        IARGameRendererCallback r3 = r1.get();
        if (r3 == null) goto L12;
        r3.onPauseAudio(r2);
        return;
    L12:
        Log.e("ARGameRenderer", "onPauseAudioJNI, cb is null");
    }

    private static int onPlayAudioJNI(String r3, boolean r4) {
        ARGameRenderer r0 = getInstance();
        if (r0 != null) goto L5;
        return -1;
    L5:
        WeakReference<IARGameRendererCallback> r1 = r0.mWeakARGameRendererCallback;
        if (r1 != null) goto L9;
        Log.e("ARGameRenderer", "callback was not set");
        return -1;
    L9:
        IARGameRendererCallback r2 = r1.get();
        if (r2 != null) goto L14;
        Log.e("ARGameRenderer", "onPlayAudioJNI, cb is null");
        return -1;
    L14:
        return r2.onPlayAudio(r3, r4);
    }

    private static void onResumeAudioJNI(int r2) {
        ARGameRenderer r0 = getInstance();
        if (r0 != null) goto L5;
        return;
    L5:
        WeakReference<IARGameRendererCallback> r1 = r0.mWeakARGameRendererCallback;
        if (r1 != null) goto L9;
        Log.e("ARGameRenderer", "callback was not set");
        return;
    L9:
        IARGameRendererCallback r3 = r1.get();
        if (r3 == null) goto L12;
        r3.onResumeAudio(r2);
        return;
    L12:
        Log.e("ARGameRenderer", "onResumeAudioJNI, cb is null");
    }

    private static void onSetFrameDataRequestTypeJNI(int r9) {
        sFrameDataRequestType = r9;
        boolean r1 = false;
        if ((r9 & 1) <= 0) goto L5;
        boolean r0 = true;
    L7:
        if ((r9 & 2) <= 0) goto L9;
        boolean r3 = true;
    L11:
        if ((r9 & 4) <= 0) goto L13;
        boolean r4 = true;
    L15:
        if ((r9 & 8) <= 0) goto L17;
        boolean r5 = true;
    L19:
        if ((r9 & 16) <= 0) goto L21;
        boolean r6 = true;
    L23:
        if ((r9 & 32) <= 0) goto L25;
        boolean r7 = true;
    L27:
        if (r9 != Integer.MAX_VALUE) goto L29;
        r1 = true;
    L29:
        Log.w("ARGameRenderer", "onSetFrameDataRequestTypeJNI: " + r9 + ", requestFaceLandMarker: " + r0 + ", requestGesture: " + r3 + ", requestBody: " + r4 + ", requestBackgroundSegment: " + r5 + ", requestHairSegment: " + r6 + ", requestCameraMat: " + r7 + ", requestAll: " + r1);
        return;
    L25:
        r7 = false;
        goto L27
    L21:
        r6 = false;
        goto L23
    L17:
        r5 = false;
        goto L19
    L13:
        r4 = false;
        goto L15
    L9:
        r3 = false;
        goto L11
    L5:
        r0 = false;
        goto L7
    }

    private static void onStopAudioJNI(int r2) {
        ARGameRenderer r0 = getInstance();
        if (r0 != null) goto L5;
        return;
    L5:
        WeakReference<IARGameRendererCallback> r1 = r0.mWeakARGameRendererCallback;
        if (r1 != null) goto L9;
        Log.e("ARGameRenderer", "callback was not set");
        return;
    L9:
        IARGameRendererCallback r3 = r1.get();
        if (r3 == null) goto L12;
        r3.onStopAudio(r2);
        return;
    L12:
        Log.e("ARGameRenderer", "onStopAudioJNI, cb is null");
    }

    public static void setGameLauncherID(int r2) {
        Log.w("ARGameRenderer", "setGameLauncherID: " + r2);
        Object r0 = sInstanceLock;
        monitor-enter(r0);
        sGameLauncherID = r2;     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    private void tryCreateRendererLogic() {
        if (this.mRendererLogic == null) goto L5;
        return;
    L5:
        if (sGameLauncherID == 0) goto L14;
        Log.w("ARGameRenderer", "tryCreateRendererLogic, id: " + sGameLauncherID);
        RendererLogic r0 = new RendererLogic(sGameLauncherID);
        this.mRendererLogic = r0;
        if (this.mIsRenderSizeDirty == false) goto L10;
        r0.renderSizeChanged(this.mRenderWidth, this.mRenderHeight);
        this.mIsRenderSizeDirty = false;
    L10:
        if (this.mIsViewSizeDirty == false) goto L15;
        this.mRendererLogic.viewSizeChanged(this.mViewWidth, this.mViewHeight);
        this.mIsViewSizeDirty = false;
        return;
    L15:
        return;
    }

    public void destroy() {
        Log.i("ARGameRenderer", "destroy");
        RendererLogic r0 = this.mRendererLogic;
        if (r0 == null) goto L5;
        r0.handleDestroy();
        this.mRendererLogic = null;
    L5:
        Log.i("ARGameRenderer", "Reset mGameLauncherID to 0");
        Object r1 = sInstanceLock;
        monitor-enter(r1);
        sGameLauncherID = 0;     // Catch: Throwable -> L11
        sInstance = null;     // Catch: Throwable -> L11
        monitor-exit(r1);     // Catch: Throwable -> L11
        return;
    L11:
        th = move-exception;
        throw th;
    }

    public FrameData getFrameData() {
        return this.mFrameData;
    }

    public int getFrameDataRequestType() {
        return sFrameDataRequestType;
    }

    public RendererLogic getRendererLogic() {
        return this.mRendererLogic;
    }

    public void handleFrameData() {
        if (this.mIsDebugEnabled == false) goto L5;
        printFrameData();
    L5:
        RendererLogic r0 = this.mRendererLogic;
        if (r0 != null) goto L8;
        return;
    L8:
        if (r0.canHandleEvent() == false) goto L12;
        Cocos2dxHelper.runOnEngineLogic(sGameLauncherID, new AnonymousClass2(this));
        return;
    }

    public void init(Context r3, IARGameRendererCallback r4) {
        Log.i("ARGameRenderer", "init");
        Object r0 = sInstanceLock;
        monitor-enter(r0);
        sInstance = this;     // Catch: Throwable -> L8
        monitor-exit(r0);     // Catch: Throwable -> L8
        this.mWeakContext = new WeakReference(r3);
        sFrameDataRequestType = 1;
        setARGameRendererCallback(r4);
        tryCreateRendererLogic();
        return;
    L8:
        th = move-exception;
        throw th;
    }

    public void pause() {
        RendererLogic r0 = this.mRendererLogic;
        if (r0 == null) goto L6;
        r0.handleOnPause();
        return;
    }

    public void printFrameData() {
        Log.i("ARGameRenderer", "--------------------------------------------");
        if (this.mFrameData.imageData == null) goto L5;
        String r1 = "> FrameData.imageData: " + bytesToHex(this.mFrameData.imageData);
    L6:
        Log.i("ARGameRenderer", r1);
        Log.i("ARGameRenderer", "> FrameData.width: " + this.mFrameData.width);
        Log.i("ARGameRenderer", "> FrameData.height: " + this.mFrameData.height);
        Log.i("ARGameRenderer", "> FrameData.withStep: " + this.mFrameData.widthStep);
        Log.i("ARGameRenderer", "> FrameData.format: " + this.mFrameData.format);
        Log.i("ARGameRenderer", "> FrameData.rotateType: " + this.mFrameData.rotateType);
        Log.i("ARGameRenderer", "> FrameData.pickOn: " + this.mFrameData.pickOn);
        Log.i("ARGameRenderer", "> FrameData.pickResult: " + this.mFrameData.pickResult);
        Log.i("ARGameRenderer", "> FrameData.trackOn: " + this.mFrameData.trackOn);
        Log.i("ARGameRenderer", "> FrameData.curNode: " + this.mFrameData.curNode);
        Log.i("ARGameRenderer", "> FrameData.cameraMat: " + floatArrayToString(this.mFrameData.cameraMat));
        Log.i("ARGameRenderer", "> FrameData.pickPoint: " + floatArrayToString(this.mFrameData.pickPoint));
        Log.i("ARGameRenderer", "> FrameData.faceFrameDataArr:");
        int r2 = 0;
        int r3 = 0;
    L7:
        FaceFrameData[] r4 = this.mFrameData.faceFrameDataArr;
        if (r3 >= r4.length) goto L10;
        FaceFrameData r5 = r4[r3];
        String r6 = ">> FrameData.faceFrameDataArr[" + r3 + "]";
        Log.i("ARGameRenderer", r6 + ".facePoints: " + floatArrayToString(r5.facePoints));
        Log.i("ARGameRenderer", r6 + ".openMouthIntensity: " + r5.openMouthIntensity);
        Log.i("ARGameRenderer", r6 + ".isMouthOpen: " + r5.isMouthOpen);
        Log.i("ARGameRenderer", r6 + ".isEyeBlink: " + r5.isEyeBlink);
        Log.i("ARGameRenderer", r6 + ".isHeadYaw: " + r5.isHeadYaw);
        Log.i("ARGameRenderer", r6 + ".isHeadPitch: " + r5.isHeadPitch);
        Log.i("ARGameRenderer", r6 + ".isBrowJump: " + r5.isBrowJump);
        r3 = r3 + 1;
        goto L7
    L10:
        Log.i("ARGameRenderer", "> FrameData.gestureFrameDataArr:");
        int r7 = 0;
    L11:
        GestureFrameData[] r8 = this.mFrameData.gestureFrameDataArr;
        if (r7 >= r8.length) goto L14;
        GestureFrameData r9 = r8[r7];
        String r10 = ">> FrameData.gestureFrameData[" + r7 + "]";
        Log.i("ARGameRenderer", r10 + ".type: " + r9.type);
        Log.i("ARGameRenderer", r10 + ".x: " + r9.x);
        Log.i("ARGameRenderer", r10 + ".y: " + r9.y);
        Log.i("ARGameRenderer", r10 + ".width: " + r9.width);
        Log.i("ARGameRenderer", r10 + ".height: " + r9.height);
        r7 = r7 + 1;
        goto L11
    L14:
        Log.i("ARGameRenderer", "> FrameData.bodyFrameDataArr:");
    L15:
        FrameData r11 = this.mFrameData;
        BodyFrameData[] r12 = r11.bodyFrameDataArr;
        if (r2 >= r12.length) goto L18;
        BodyFrameData r13 = r12[r2];
        String r14 = ">> FrameData.bodyFrameDataArr[" + r2 + "]";
        Log.i("ARGameRenderer", r14 + ".bodyPoints: " + floatArrayToString(r13.bodyPoints));
        Log.i("ARGameRenderer", r14 + ".bodyPointsScore: " + floatArrayToString(r13.bodyPointsScore));
        Log.i("ARGameRenderer", r14 + ".contourPoints: " + floatArrayToString(r13.contourPoints));
        Log.i("ARGameRenderer", r14 + ".contourPointsScore: " + floatArrayToString(r13.contourPointsScore));
        r2 = r2 + 1;
        goto L15
    L18:
        SegmentFrameData r15 = r11.segmentFrameData;
        Log.i("ARGameRenderer", "> FrameData.segmentFrameData.segmentTextureID: " + r15.segmentTextureID);
        Log.i("ARGameRenderer", "> FrameData.segmentFrameData.segmentTextureTarget: " + r15.segmentTextureTarget);
        Log.i("ARGameRenderer", "> FrameData.segmentFrameData.segmentTextureWidth: " + r15.segmentTextureWidth);
        Log.i("ARGameRenderer", "> FrameData.segmentFrameData.segmentTextureHeight: " + r15.segmentTextureHeight);
        SegmentFrameData r16 = this.mFrameData.hairSegFrameData;
        Log.i("ARGameRenderer", "> FrameData.hairSegFrameData.segmentTextureID: " + r16.segmentTextureID);
        Log.i("ARGameRenderer", "> FrameData.hairSegFrameData.segmentTextureTarget: " + r16.segmentTextureTarget);
        Log.i("ARGameRenderer", "> FrameData.hairSegFrameData.segmentTextureWidth: " + r16.segmentTextureWidth);
        Log.i("ARGameRenderer", "> FrameData.hairSegFrameData.segmentTextureHeight: " + r16.segmentTextureHeight);
        return;
    L5:
        r1 = "> FrameData.imageData: null";
        goto L6
    }

    public void render(int[] r2, int r3) {
        tryCreateRendererLogic();
        RendererLogic r0 = this.mRendererLogic;
        if (r0 == null) goto L6;
        r0.render(r2, r3);
        return;
    }

    public void renderSizeChanged(int r3, int r4) {
        Log.w("ARGameRenderer", "renderSizeChanged: width: " + r3 + ", height: " + r4);
        this.mRenderWidth = r3;
        this.mRenderHeight = r4;
        RendererLogic r0 = this.mRendererLogic;
        if (r0 == null) goto L5;
        r0.renderSizeChanged(r3, r4);
        return;
    L5:
        this.mIsRenderSizeDirty = true;
    }

    public void resume() {
        RendererLogic r0 = this.mRendererLogic;
        if (r0 == null) goto L6;
        r0.handleOnResume();
        return;
    }

    public void sendMessage(final String r3) {
        if (sGameLauncherID == 0) goto L10;
        RendererLogic r0 = this.mRendererLogic;
        if (r0 != null) goto L7;
        return;
    L7:
        if (r0.canHandleEvent() == false) goto L12;
        Cocos2dxHelper.runOnEngineLogic(sGameLauncherID, new AnonymousClass1(this, r3));
        return;
    L12:
        return;
    }

    public void setARGameRendererCallback(IARGameRendererCallback r2) {
        if (r2 == null) goto L4;
        this.mWeakARGameRendererCallback = new WeakReference(r2);
        return;
    L4:
        this.mWeakARGameRendererCallback = null;
    }

    public void setDebugEnabled(boolean r3) {
        Log.i("ARGameRenderer", "setDebugEnabled: " + r3);
        this.mIsDebugEnabled = r3;
    }

    public boolean touchEvent(MotionEvent r2) {
        RendererLogic r0 = this.mRendererLogic;
        if (r0 != null) goto L5;
        return true;
    L5:
        if (r0.canHandleEvent() == true) goto L7;
        return true;
    L7:
        return this.mRendererLogic.onTouchEvent(r2);
    }

    public void viewSizeChanged(int r3, int r4) {
        Log.w("ARGameRenderer", "viewSizeChanged: width: " + r3 + ", height: " + r4);
        this.mViewWidth = r3;
        this.mViewHeight = r4;
        RendererLogic r0 = this.mRendererLogic;
        if (r0 == null) goto L5;
        r0.viewSizeChanged(r3, r4);
        return;
    L5:
        this.mIsViewSizeDirty = true;
    }
}
