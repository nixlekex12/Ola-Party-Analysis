package com.yy.mediaframework;

import android.graphics.ImageFormat;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.hardware.Camera;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.MotionEvent;
import com.yy.base.taskexecutor.hook.f;
import com.yy.base.taskexecutor.hook.h;
import com.yy.mediaframework.extra.YYSeiData;
import com.yy.mediaframework.model.Rect;
import com.yy.mediaframework.utils.VideoSizeUtils;
import com.yy.mediaframework.utils.YMFLog;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Queue;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes8.dex */
public class CameraInterface implements Runnable {
    private static volatile CameraInterface mInstance;
    public static int mSetCameraFpsParams;
    private final int FOCUS_AREA_SIZE;
    private final int FOCUS_AREA_SIZE_VIVO;
    Camera.ErrorCallback errorCallback;
    private boolean isFlashOn;
    private Boolean mAlreadyAttached;
    private final AutoFocusCallback mAutoFocusCallback;
    private CameraUtils.CameraFacing mBeforeCameraSwitching;
    private CameraUtils.CameraFacing mCameraFacing;
    private int[] mCameraFpsRange;
    private WeakReference<CameraListener> mCameraListener;
    private Object mCameraLock;
    private Camera.Size mCameraPreviewSize;
    private WeakReference<SurfaceTexture[]> mCameraPreviewSurfaceTextures;
    private Timer mCameraTimer;
    private Rect mCurrentFocusArea;
    private String mDefaultMasterFocusMode;
    private String mDefaultSlaveFocusMode;
    private int mDesiredFps;
    private int mDesiredHeight;
    private int mDesiredWidth;
    private String mDeviceBrand;
    private String mDeviceName;
    private PictureInPictureDisplayInfo mDisplayInfo;
    private boolean mDisplayPortrait;
    private int mDisplayRotation;
    Camera.FaceDetectionListener mFaceDetectListener;
    private boolean mFaceDetectSupported;
    private boolean mFaceFocusEnable;
    private boolean mFaceFocusRestart;
    private List<Camera.Area> mFocusArea;
    private boolean mFocusAreaSupported;
    private FocusListener mFocusListener;
    private TimerTask mFocusTimerTask;
    private CameraInterfaceHandler mHandler;
    private AtomicBoolean mIsMasterCameraOpened;
    private long mLastFaceDetectTime;
    private Camera mMasterCamera;
    private Camera.CameraInfo mMasterCameraInfo;
    private Matrix mMatrix;
    private Matrix mMatrixDriveToView;
    private List<Camera.Area> mMeteringArea;
    private boolean mMeteringAreaSupported;
    private TimerTask mMeteringTimerTask;
    private boolean mMirror;
    private CameraUtils.CameraFacing mOriginalCameraFacing;
    private WeakReference<Camera.PreviewCallback> mPreviewCallbackRef;
    private int mPreviewFormat;
    private WeakReference<SurfaceTexture.OnFrameAvailableListener> mPreviewFrameAvailableListenerRef;
    private VideoSizeUtils.Size mPreviewYuvSize;
    private ConcurrentHashMap<Long, YYSeiData> mPtsSeiMap;
    private CameraResolutionMode mResolutionMode;
    private float mResumeZoomValue;
    private int mRotation;
    private Camera mSlaveCamera;
    private Camera.CameraInfo mSlaveCameraInfo;
    private AtomicBoolean mStartLock;
    private int mSurfaceViewHeight;
    private int mSurfaceViewWidth;
    private Thread mThread;
    private Queue<YYSeiData> mYYSeiDataQueue;
    private WeakReference<byte[]> previewCallbackBuffer;

    private final class AutoFocusCallback implements Camera.AutoFocusCallback {
        final /* synthetic */ CameraInterface this$0;

        private AutoFocusCallback(CameraInterface r1) {
            this.this$0 = r1;
        }

        /* synthetic */ AutoFocusCallback(CameraInterface r1, AnonymousClass1 r2) {
            this(r1);
        }

        @Override // android.hardware.Camera.AutoFocusCallback
        public void onAutoFocus(boolean r3, final Camera r4) {
            YMFLog.info(this, "[CCapture]", "onAutoFocus...focused:" + r3);
            if (CameraInterface.access$1300(this.this$0) == null) goto L6;
            CameraInterface.access$1300(this.this$0).focusResult(r3);
        L6:
            if (CameraInterface.access$1400(this.this$0) == null) goto L9;
            CameraInterface.access$1502(this.this$0, new AnonymousClass1(this, r4));
            CameraInterface.access$1400(this.this$0).schedule(CameraInterface.access$1500(this.this$0), 3000);
            return;
        }
    }

    private static class CameraInterfaceHandler extends Handler {
        private WeakReference<CameraInterface> mWeakWay;

        private CameraInterfaceHandler(CameraInterface r2) {
            this.mWeakWay = new WeakReference(r2);
        }

        /* synthetic */ CameraInterfaceHandler(CameraInterface r1, AnonymousClass1 r2) {
            this(r1);
        }

        @Override // android.os.Handler
        public void handleMessage(Message r2) {
            if (r2.what != 0) goto L9;
            Looper r3 = Looper.myLooper();
            if (r3 == null) goto L12;
            r3.quit();
            removeCallbacksAndMessages(null);
            YMFLog.info(this, "[CCapture]", "message quit");
            return;
        L12:
            return;
        L9:
            if (this.mWeakWay.get() != null) goto L13;
            YMFLog.warn(this, "[CCapture]", "handleMessage: stateManager is null");
            return;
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

    public interface FocusListener {
        void focusResult(boolean r1);
    }

    static {
    }

    public CameraInterface() {
        this.mCameraFpsRange = new int[2];
        this.mDisplayPortrait = true;
        this.mLastFaceDetectTime = System.currentTimeMillis();
        this.mCurrentFocusArea = null;
        this.isFlashOn = false;
        this.mCameraListener = new WeakReference(null);
        this.mCameraLock = new Object();
        this.mYYSeiDataQueue = new LinkedBlockingQueue();
        this.mPtsSeiMap = new ConcurrentHashMap();
        this.mAlreadyAttached = Boolean.FALSE;
        this.mStartLock = new AtomicBoolean(false);
        this.FOCUS_AREA_SIZE = 300;
        this.FOCUS_AREA_SIZE_VIVO = 300;
        this.mFocusAreaSupported = false;
        this.mMeteringAreaSupported = false;
        this.mFaceDetectSupported = false;
        this.mFaceFocusEnable = false;
        this.mFaceFocusRestart = false;
        this.mMirror = false;
        this.mResumeZoomValue = 1.0f;
        this.mSurfaceViewWidth = 0;
        this.mSurfaceViewHeight = 0;
        this.mRotation = 90;
        this.mIsMasterCameraOpened = new AtomicBoolean(false);
        this.mAutoFocusCallback = new AutoFocusCallback(this, null);
        this.mBeforeCameraSwitching = CameraUtils.CameraFacing.NONE;
        this.errorCallback = new AnonymousClass1(this);
        this.mFaceDetectListener = new AnonymousClass2(this);
        this.mMasterCameraInfo = new Camera.CameraInfo();
        this.mSlaveCameraInfo = new Camera.CameraInfo();
        this.mMatrix = new Matrix();
        this.mMatrixDriveToView = new Matrix();
        this.mDeviceName = Build.MODEL.toLowerCase();
        this.mDeviceBrand = Build.BRAND.toLowerCase();
        this.mCameraTimer = new h("\u200bcom.yy.mediaframework.CameraInterface", "com.yy.mediaframework.CameraInterface#<init>");
        initThread();
    }

    static /* synthetic */ boolean access$1000(CameraInterface r0) {
        return r0.mFaceFocusEnable;
    }

    static /* synthetic */ CameraUtils.CameraFacing access$102(CameraInterface r0, CameraUtils.CameraFacing r1) {
        r0.mBeforeCameraSwitching = r1;
        return r1;
    }

    static /* synthetic */ Rect access$1102(CameraInterface r0, Rect r1) {
        r0.mCurrentFocusArea = r1;
        return r1;
    }

    static /* synthetic */ FocusListener access$1300(CameraInterface r0) {
        return r0.mFocusListener;
    }

    static /* synthetic */ Timer access$1400(CameraInterface r0) {
        return r0.mCameraTimer;
    }

    static /* synthetic */ TimerTask access$1500(CameraInterface r0) {
        return r0.mFocusTimerTask;
    }

    static /* synthetic */ TimerTask access$1502(CameraInterface r0, TimerTask r1) {
        r0.mFocusTimerTask = r1;
        return r1;
    }

    static /* synthetic */ String access$1600(CameraInterface r0) {
        return r0.mDefaultMasterFocusMode;
    }

    static /* synthetic */ WeakReference access$200(CameraInterface r0) {
        return r0.mCameraListener;
    }

    static /* synthetic */ int access$300(CameraInterface r0) {
        return r0.mDesiredWidth;
    }

    static /* synthetic */ int access$400(CameraInterface r0) {
        return r0.mDesiredHeight;
    }

    static /* synthetic */ int access$500(CameraInterface r0) {
        return r0.mDesiredFps;
    }

    static /* synthetic */ CameraUtils.CameraFacing access$600(CameraInterface r0) {
        return r0.mCameraFacing;
    }

    static /* synthetic */ CameraResolutionMode access$700(CameraInterface r0) {
        return r0.mResolutionMode;
    }

    static /* synthetic */ int access$800(CameraInterface r0) {
        return r0.mDisplayRotation;
    }

    static /* synthetic */ Matrix access$900(CameraInterface r0) {
        return r0.mMatrixDriveToView;
    }

    private void addCallbackBuffer(Camera r3, WeakReference<byte[]> r4) {
        if (r3 == null) goto L12;
        if (r4 != null) goto L5;
        return;
    L5:
        if (r4.get() != null) goto L7;
        return;
    L7:
        if (r4.get().length != 0) goto L9;
        return;
    L9:
        if (r4.get().length != getCurrentPreviewBufferSize()) goto L16;
        r3.addCallbackBuffer(r4.get());
        CameraUtils.setCameraBufferHashCode(r4.get().hashCode());
        return;
    L16:
        return;
    }

    private void calculateTapArea(int r5, int r6, float r7, android.graphics.Rect r8) {
        if (this.mDeviceName.contains("vivo") == true) goto L5;
        this.mDeviceName.contains("oppo");
    L5:
        int r9 = (int) (r7 * 300.0f);
        int r10 = CameraUtils.clamp(r5 - (r9 / 2), 0, this.mSurfaceViewWidth - r9);
        int r11 = CameraUtils.clamp(r6 - (r9 / 2), 0, this.mSurfaceViewHeight - r9);
        RectF r1 = new RectF(r10, r11, r10 + r9, r11 + r9);
        this.mMatrix.mapRect(r1);
        CameraUtils.rectFToRect(r1, r8);
    }

    public static CameraInterface getInstance() {
        if (mInstance != null) goto L15;
        monitor-enter(CameraInterface.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (mInstance != null) goto L9;
        mInstance = new CameraInterface();     // Catch: Throwable -> L11
    L9:
        monitor-exit(CameraInterface.class);     // Catch: Throwable -> L11
    L15:
        return mInstance;
    }

    private boolean isZoomSupport(Camera r6) {
        if (r6 != null) goto L23;
        YMFLog.error(this, "[CCapture]", "camera is null");
        return false;
    L23:
        Camera.Parameters r7 = this.mMasterCamera.getParameters();     // Catch: Throwable -> L20
        if (r7 != null) goto L9;
    L22:
        return false;
    L9:
        if (r7.isZoomSupported() == false) goto L22;
        List<Integer> r2 = r7.getZoomRatios();     // Catch: Throwable -> L20
        boolean r3 = true;
        if (r2 != null) goto L13;
    L17:
        r3 = false;
    L18:
        YMFLog.info(this, "[CCapture]", "isZoomSupport:" + r3 + ", getZoomRatios:" + r2);     // Catch: Throwable -> L20
        return r3;
    L13:
        if (r2.size() <= 0) goto L17;
        if (r2.size() != (r7.getMaxZoom() + 1)) goto L17;
    L20:
        th = move-exception;
        YMFLog.error(this, "[CCapture]", "isZoomSupport exception:" + th);
        goto L22
    }

    private int releaseCamera(Camera r7) {
        Object r0 = this.mCameraLock;
        monitor-enter(r0);
        Timer r1 = this.mCameraTimer;     // Catch: Throwable -> L25
        if (r1 == null) goto L7;
        r1.cancel();     // Catch: Throwable -> L25
        this.mCameraTimer = null;     // Catch: Throwable -> L25
    L7:
        TimerTask r2 = this.mMeteringTimerTask;     // Catch: Throwable -> L25
        if (r2 == null) goto L10;
        r2.cancel();     // Catch: Throwable -> L25
        this.mMeteringTimerTask = null;     // Catch: Throwable -> L25
    L10:
        TimerTask r3 = this.mFocusTimerTask;     // Catch: Throwable -> L25
        if (r3 == null) goto L13;
        r3.cancel();     // Catch: Throwable -> L25
        this.mFocusTimerTask = null;     // Catch: Throwable -> L25
    L13:
        int r4 = 0;
        if (r7 != null) goto L30;
    L20:
        boolean r5 = false;
    L21:
        if (r5 == false) goto L23;
        r4 = -1;
    L23:
        monitor-exit(r0);     // Catch: Throwable -> L25
        return r4;
    L30:
        r7.stopPreview();     // Catch: Throwable -> L17
        r7.setPreviewCallbackWithBuffer(null);     // Catch: Throwable -> L17
        CameraUtils.setCameraBufferHashCode(0);     // Catch: Throwable -> L17
        r7.release();     // Catch: Throwable -> L17
        mSetCameraFpsParams = 0;     // Catch: Throwable -> L17
        this.mAlreadyAttached = Boolean.FALSE;     // Catch: Throwable -> L17
        YMFLog.info(this, "[CCapture]", "releaseCamera done " + this.mAlreadyAttached);     // Catch: Throwable -> L17
    L17:
        th = move-exception;
        r5 = true;
        YMFLog.error(this, "[CCapture]", "releaseCamera exception:" + th);     // Catch: Throwable -> L25
    L25:
        th = move-exception;
        throw th;
    }

    private void resetFocusMeteringArea(Camera r3) {
        this.mFocusArea = null;
        this.mMeteringArea = null;
        if (r3 == null) goto L12;
        YMFLog.info(this, "[CCapture]", "resetFocusMeteringArea");
        Camera.Parameters r0 = r3.getParameters();
        if (this.mFocusAreaSupported == false) goto L8;
        r0.setFocusAreas(this.mFocusArea);
    L8:
        if (this.mMeteringAreaSupported == false) goto L10;
        r0.setMeteringAreas(this.mMeteringArea);
    L10:
        r3.setParameters(r0);
        return;
    }

    private boolean setCameraFlashMode(Camera r4, boolean r5) {
        if (r4 == null) goto L16;
        Camera.Parameters r1 = r4.getParameters();     // Catch: Throwable -> L11
        if (CameraUtils.isTorchSupported(r1) == false) goto L17;
        if (r5 == false) goto L8;
        String r2 = "torch";
    L9:
        r1.setFlashMode(r2);     // Catch: Throwable -> L11
        r4.setParameters(r1);     // Catch: Throwable -> L11
        this.isFlashOn = r5;     // Catch: Throwable -> L11
        return true;
    L8:
        r2 = "off";
        goto L9
    L17:
        return false;
    L11:
        th = move-exception;
        YMFLog.error(this, "[CCapture]", "setCameraFlashMode exception:" + th);
        return false;
    L16:
        return false;
    }

    private void setCameraPreviewTexture(Camera r2, SurfaceTexture r3, SurfaceTexture.OnFrameAvailableListener r4) {
        if (r2 != null) goto L6;
        YMFLog.error(this, "[CCapture]", "camera not available, should openCamera first!");     // Catch: Throwable -> L10
        return;
    L6:
        r3.setOnFrameAvailableListener(r4);     // Catch: Throwable -> L10
        r2.setPreviewTexture(r3);     // Catch: Throwable -> L10
        r2.startPreview();     // Catch: Throwable -> L10
        if (this.mFaceFocusRestart == false) goto L14;
        setCameraAutoFocusFaceModeEnabled(true);     // Catch: Throwable -> L10
        this.mFaceFocusRestart = false;     // Catch: Throwable -> L10
        return;
    L14:
        return;
    L10:
        th = move-exception;
        YMFLog.error(this, "[CCapture]", "setCameraPreviewTexture exception:" + th.toString());
    }

    private float setCameraZoom(Camera r7, int r8) {
        if (r7 != null) goto L30;
        YMFLog.error(this, "[CCapture]", "camera is null");
        return 5.0f;
    L30:
        Camera.Parameters r1 = r7.getParameters();     // Catch: Throwable -> L26
        if (r1 == null) goto L35;
        List<Integer> r2 = r1.getZoomRatios();     // Catch: Throwable -> L26
        if (r2 == null) goto L36;
        if (r8 < 0) goto L37;
        int r3 = 0;
        Iterator<Integer> r4 = r2.iterator();     // Catch: Throwable -> L26
    L13:
        if (r4.hasNext() == false) goto L21;
        if (r4.next().intValue() >= r8) goto L21;
        if (r3 == (r2.size() - 1)) goto L21;
        r3 = r3 + 1;     // Catch: Throwable -> L26
    L21:
        if (r3 == r1.getZoom()) goto L23;
        r1.setZoom(r3);     // Catch: Throwable -> L26
        r7.setParameters(r1);     // Catch: Throwable -> L26
    L23:
        float r9 = r2.get(r3).intValue();     // Catch: Throwable -> L26
        YMFLog.info(this, "[CCapture]", "setZoom:" + r8 + ", zoomidx: " + r3 + ", zoomRatio:" + r9);     // Catch: Throwable -> L26
        return r9 / 100.0f;
    L37:
        return 1.0f;
    L36:
        return 1.0f;
    L35:
        return 1.0f;
    L26:
        th = move-exception;
        YMFLog.error(this, "[CCapture]", "setZoom exception:" + th.toString());
        return 1.0f;
    }

    private int setFocusMetering(int r12, int r13) {
        int r4 = 0;
        if (this.mCameraFacing != CameraUtils.CameraFacing.FacingFront) goto L5;
        boolean r2 = true;
    L6:
        this.mMirror = r2;
        this.mCurrentFocusArea = null;
        TimerTask r3 = this.mMeteringTimerTask;
        if (r3 == null) goto L9;
        r3.cancel();
        this.mMeteringTimerTask = null;
    L9:
        TimerTask r5 = this.mFocusTimerTask;
        if (r5 == null) goto L12;
        r5.cancel();
        this.mFocusTimerTask = null;
    L12:
        final Camera r6 = this.mSlaveCamera;
        if (r6 != null) goto L15;
    L16:
        r6 = this.mMasterCamera;
    L17:
        setCameraAutoFocusFaceModeEnabled(false);
        if (r6 == null) goto L59;
        final Camera.Parameters r7 = r6.getParameters();     // Catch: Exception -> L52
        this.mFocusAreaSupported = CameraUtils.isFocusAreaSupported(r7);     // Catch: Exception -> L52
        this.mMeteringAreaSupported = CameraUtils.isMeteringAreaSupported(r7);     // Catch: Exception -> L52
        setMatrix();     // Catch: Exception -> L52
        if (this.mFocusArea == null) goto L22;
    L23:
        resetFocusMeteringArea(r6);     // Catch: Exception -> L52
    L24:
        r6.cancelAutoFocus();     // Catch: Exception -> L52
        if (this.mFocusAreaSupported == false) goto L27;
        ArrayList r8 = new ArrayList();     // Catch: Exception -> L52
        this.mFocusArea = r8;     // Catch: Exception -> L52
        r8.add(new Camera.Area(new android.graphics.Rect(), 1000));     // Catch: Exception -> L52
        calculateTapArea(r12, r13, 1.0f, this.mFocusArea.get(0).rect);     // Catch: Exception -> L52
        r7.setFocusAreas(this.mFocusArea);     // Catch: Exception -> L52
    L29:
        if (this.mMeteringAreaSupported == true) goto L31;
        YMFLog.warn(this, "[CCapture]", "metering areas not supported");     // Catch: Exception -> L52
    L35:
        if (r7.getSupportedFocusModes().contains("auto") == false) goto L37;
        r7.setFocusMode("auto");     // Catch: Exception -> L52
        YMFLog.info(this, "[CCapture]", "set FOCUS_MODE_AUTO, " + this.mDeviceName);     // Catch: Exception -> L52
    L37:
        r6.setParameters(r7);     // Catch: Exception -> L52
        if (this.mFocusAreaSupported == false) goto L45;
        if (this.mPreviewCallbackRef == null) goto L45;
        r6.autoFocus(this.mAutoFocusCallback);     // Catch: Exception -> L43
    L43:
        YMFLog.error(this, "[CCapture]", "auto focus error!");     // Catch: Exception -> L52
        r4 = -1;
    L45:
        if (this.mDeviceName.toLowerCase().contains("oppo") == true) goto L49;
        if (this.mDeviceName.toLowerCase().contains("vivo") == true) goto L49;
    L60:
        return r4;
    L49:
        if (this.mCameraTimer == null) goto L60;
        TimerTask r14 = new AnonymousClass3(this, r7, r6);     // Catch: Exception -> L52
        this.mMeteringTimerTask = r14;     // Catch: Exception -> L52
        this.mCameraTimer.schedule(r14, 20000);     // Catch: Exception -> L52
        goto L60
    L31:
        if (this.mMeteringArea != null) goto L35;
        ArrayList r9 = new ArrayList();     // Catch: Exception -> L52
        this.mMeteringArea = r9;     // Catch: Exception -> L52
        r9.add(new Camera.Area(new android.graphics.Rect(), 800));     // Catch: Exception -> L52
        calculateTapArea(r12, r13, 1.0f, this.mMeteringArea.get(0).rect);     // Catch: Exception -> L52
        r7.setMeteringAreas(this.mMeteringArea);     // Catch: Exception -> L52
        goto L35
    L27:
        YMFLog.warn(this, "[CCapture]", "focus areas not supported");     // Catch: Exception -> L52
        goto L29
    L22:
        if (this.mMeteringArea == null) goto L24;
    L52:
        e = move-exception;
        YMFLog.warn(this, "[CCapture]", "handleFocusMetering exception: " + e.getMessage());
        return -1;
    L59:
        return -1;
    L15:
        if (this.mCameraFacing != this.mOriginalCameraFacing) goto L17;
    L5:
        r2 = false;
        goto L6
    }

    private void setMatrix() {
        if (this.mSurfaceViewWidth != 0) goto L5;
        return;
    L5:
        if (this.mSurfaceViewHeight == 0) goto L9;
        Matrix r0 = new Matrix();
        CameraUtils.prepareMatrix(r0, this.mMirror, this.mRotation, this.mSurfaceViewWidth, this.mSurfaceViewHeight);
        this.mMatrixDriveToView = r0;
        r0.invert(this.mMatrix);
        return;
    }

    private void setMirror(boolean r1) {
        this.mMirror = r1;
        setMatrix();
    }

    private void setPreviewCallbackWithBuffer(Camera r5, Camera.PreviewCallback r6) {
        if (r5 != null) goto L5;
        YMFLog.error(this, "[CCapture]", "invalid camera.");
        return;
    L5:
        Camera.Size r0 = this.mCameraPreviewSize;
        int r1 = ((r0.width * r0.height) * ImageFormat.getBitsPerPixel(17)) / 8;
        int r2 = 0;
    L7:
        if (r2 >= 3) goto L9;
        byte[] r3 = new byte[r1];
        r5.addCallbackBuffer(r3);
        CameraUtils.setCameraBufferHashCode(r3.hashCode());
        r2 = r2 + 1;
        goto L7
    L9:
        r5.setPreviewCallbackWithBuffer(r6);
        this.mPreviewCallbackRef = new WeakReference(r6);
    }

    public void addCallbackBuffer(byte[] r5) {
        if (r5 != null) goto L5;
        YMFLog.error(this, "[CCapture]", "invalid callbackBuffer:null");
        return;
    L5:
        this.previewCallbackBuffer = new WeakReference(r5);
        Object r0 = this.mCameraLock;
        monitor-enter(r0);
    L24:
        th = move-exception;
        throw th;
    L8:
        if (r5.length != 0) goto L10;
    L21:
        YMFLog.error(this, "[CCapture]", "invalid callbackBuffer:" + r5.length);     // Catch: Throwable -> L24
        monitor-exit(r0);     // Catch: Throwable -> L24
        return;
    L10:
        if (r5.length != getCurrentPreviewBufferSize()) goto L21;
        Camera r1 = this.mSlaveCamera;     // Catch: Throwable -> L24
        if (r1 != null) goto L15;
    L18:
        this.mMasterCamera.addCallbackBuffer(r5);     // Catch: Throwable -> L24
        int r6 = r5.hashCode();     // Catch: Throwable -> L24
    L17:
        CameraUtils.setCameraBufferHashCode(r6);     // Catch: Throwable -> L24
        monitor-exit(r0);     // Catch: Throwable -> L24
        return;
    L15:
        if (this.mOriginalCameraFacing != CameraUtils.CameraFacing.FacingBack) goto L18;
        r1.addCallbackBuffer(r5);     // Catch: Throwable -> L24
        r6 = r5.hashCode();     // Catch: Throwable -> L24
        goto L17
    }

    public void changeCurZoomValue(float r1) {
        this.mResumeZoomValue = r1;
    }

    public void closeDualCamera() {
        Object r0 = this.mCameraLock;
        monitor-enter(r0);
        releaseCamera(this.mSlaveCamera);     // Catch: Throwable -> L11
        this.mSlaveCamera = null;     // Catch: Throwable -> L11
        releaseCamera(this.mMasterCamera);     // Catch: Throwable -> L11
        this.mMasterCamera = null;     // Catch: Throwable -> L11
        openCamera(this.mDesiredWidth, this.mDesiredHeight, this.mDesiredFps, this.mCameraFacing, this.mResolutionMode, this.mDisplayRotation);     // Catch: Throwable -> L11
        WeakReference<CameraListener> r1 = this.mCameraListener;     // Catch: Throwable -> L11
        if (r1 == null) goto L9;
        CameraListener r2 = r1.get();     // Catch: Throwable -> L11
        if (r2 == null) goto L9;
        r2.onDualOpen(false);     // Catch: Throwable -> L11
    L9:
        monitor-exit(r0);     // Catch: Throwable -> L11
        return;
    L11:
        th = move-exception;
        throw th;
    }

    public int getAndroidCameraFacing() {
        monitor-enter(this);
        CameraUtils.CameraFacing r0 = this.mBeforeCameraSwitching;     // Catch: Throwable -> L17
        int r2 = 1;
        if (r0 == CameraUtils.CameraFacing.NONE) goto L12;
        if (r0 == CameraUtils.CameraFacing.FacingFront) goto L9;
        r2 = 0;
    L9:
        monitor-exit(this);     // Catch: Throwable -> L17
        return r2;
    L12:
        if (this.mCameraFacing != CameraUtils.CameraFacing.FacingFront) goto L15;
        monitor-exit(this);     // Catch: Throwable -> L17
        return 1;
    L15:
        monitor-exit(this);     // Catch: Throwable -> L17
        return 0;
    L17:
        th = move-exception;
        throw th;
    }

    public CameraUtils.CameraFacing getCameraFacing() {
        return this.mCameraFacing;
    }

    public Camera.CameraInfo getCameraInfo() {
        if (this.mSlaveCamera == null) goto L9;
        if (this.mOriginalCameraFacing != CameraUtils.CameraFacing.FacingBack) goto L9;
        return this.mSlaveCameraInfo;
    L9:
        return this.mMasterCameraInfo;
    }

    public int getCameraPreviewDesiredHeight() {
        return this.mDesiredHeight;
    }

    public int getCameraPreviewDesiredWidth() {
        return this.mDesiredWidth;
    }

    public int getCurrentPreviewBufferSize() {
        Object r0 = this.mCameraLock;
        monitor-enter(r0);
    L14:
        th = move-exception;
        throw th;
    L5:
        if (this.mMasterCamera == null) goto L11;
        Camera.Size r1 = this.mCameraPreviewSize;     // Catch: Throwable -> L14
        if (r1 == null) goto L11;
        int r2 = ((r1.width * r1.height) * ImageFormat.getBitsPerPixel(17)) / 8;     // Catch: Throwable -> L14
        monitor-exit(r0);     // Catch: Throwable -> L14
        return r2;
    L11:
        monitor-exit(r0);     // Catch: Throwable -> L14
        return 0;
    }

    public int getDesiredFps() {
        return this.mDesiredFps;
    }

    public int getDisplayRotation() {
        return this.mDisplayRotation;
    }

    public float getMaxZoom() {
        Object r0 = this.mCameraLock;
        monitor-enter(r0);
        Camera r1 = this.mMasterCamera;     // Catch: Throwable -> L28
        if (r1 != null) goto L32;
    L25:
        monitor-exit(r0);     // Catch: Throwable -> L28
        return 1.0f;
    L32:
        Camera.Parameters r2 = r1.getParameters();     // Catch: Throwable -> L23
        if (r2 == null) goto L25;
        int r3 = r2.getMaxZoom();     // Catch: Throwable -> L23
        List<Integer> r4 = r2.getZoomRatios();     // Catch: Throwable -> L23
        if (r4 == null) goto L25;
        if (r4.size() <= 0) goto L25;
        if (r3 != (r4.size() - 1)) goto L25;
        YMFLog.info(this, "[CCapture]", "getMaxZoom:" + r3 + "， maxZoomRatio:" + r4.get(r4.size() - 1));     // Catch: Throwable -> L23
        float r5 = ((float) r4.get(r3).intValue()) / 100.0f;     // Catch: Throwable -> L23
        if (this.mDeviceBrand.contains("oppo") == true) goto L19;
        if (this.mDeviceBrand.contains("vivo") == true) goto L19;
    L21:
        monitor-exit(r0);     // Catch: Throwable -> L28
        return r5;
    L19:
        if (r5 <= 5.0f) goto L21;
        r5 = 5.0f;
    L23:
        th = move-exception;
        YMFLog.error(this, "[CCapture]", "getMaxZoom exceptiion:" + th);     // Catch: Throwable -> L28
    L28:
        th = move-exception;
        throw th;
    }

    public int getOrginalCameraFacing() {
        if (this.mOriginalCameraFacing != CameraUtils.CameraFacing.FacingFront) goto L6;
        return 1;
    L6:
        return 0;
    }

    public PictureInPictureDisplayInfo getPictureInPictureDisplayInfo() {
        return this.mDisplayInfo;
    }

    public int getPreviewFormat() {
        return this.mPreviewFormat;
    }

    public Camera.Size getPreviewSize() {
        return this.mCameraPreviewSize;
    }

    public VideoSizeUtils.Size getPreviewYuvSize() {
        return this.mPreviewYuvSize;
    }

    public ConcurrentHashMap<Long, YYSeiData> getPtsSeiMap() {
        return this.mPtsSeiMap;
    }

    public CameraResolutionMode getResolutionMode() {
        return this.mResolutionMode;
    }

    public int getRotation() {
        return this.mRotation;
    }

    public String getSettingDPI() {
        return this.mDesiredWidth + "x" + this.mDesiredHeight;
    }

    public Queue<YYSeiData> getYYSeiQueue() {
        return this.mYYSeiDataQueue;
    }

    public void handleFocusMetering(MotionEvent r2) {
        setFocusMetering(Math.round(r2.getX()), Math.round(r2.getY()));
    }

    public void initThread() {
        YMFLog.info(this, "[CCapture]", "initThread construct start.");
        f r0 = new f(this, "YYVideoLib-CameraInterface", "\u200bcom.yy.mediaframework.CameraInterface", "com.yy.mediaframework.CameraInterface#initThread");
        this.mThread = r0;
        f.h(r0, "\u200bcom.yy.mediaframework.CameraInterface").start();
        AtomicBoolean r1 = this.mStartLock;
        monitor-enter(r1);
    L13:
        th = move-exception;
        throw th;
    L5:
        if (this.mStartLock.get() == false) goto L18;
    L10:
        monitor-exit(r1);     // Catch: Throwable -> L13
        YMFLog.info(this, "[CCapture]", "initThread done.");
        return;
    L18:
        this.mStartLock.wait();     // Catch: InterruptedException -> L8 Throwable -> L13
    L8:
        e = move-exception;
        YMFLog.error(this, "[CCapture]", "GlManager construct exception:" + e.getMessage());     // Catch: Throwable -> L13
        goto L10
    }

    public boolean isCameraAutoFocusFaceModeSupported() {
        return this.mFaceDetectSupported;
    }

    public boolean isCameraManualExposurePositionSupported() {
        return this.mMeteringAreaSupported;
    }

    public boolean isCameraManualFocusPositionSupported() {
        return this.mFocusAreaSupported;
    }

    public boolean isCameraOpened() {
        return this.mIsMasterCameraOpened.get();
    }

    @Deprecated
    public boolean isDualCameraSupported() {
        return true;
    }

    public boolean isHasPermission(Camera r4) {
        Field r1 = r4.getClass().getDeclaredField("mHasPermission");     // Catch: Exception -> L5
        r1.setAccessible(true);     // Catch: Exception -> L5
        return ((Boolean) r1.get(r4)).booleanValue();
    L5:
        return true;
    }

    public boolean isTorchSupported() {
        Object r0 = this.mCameraLock;
        monitor-enter(r0);
        Camera.Parameters r1 = null;
    L16:
        th = move-exception;
        throw th;
    L6:
        if (this.mOriginalCameraFacing != CameraUtils.CameraFacing.FacingFront) goto L10;
        Camera r2 = this.mSlaveCamera;     // Catch: Throwable -> L16
        if (r2 == null) goto L13;
    L9:
        r1 = r2.getParameters();     // Catch: Throwable -> L16
    L13:
        boolean r3 = CameraUtils.isTorchSupported(r1);     // Catch: Throwable -> L16
        monitor-exit(r0);     // Catch: Throwable -> L16
        return r3;
    L10:
        r2 = this.mMasterCamera;     // Catch: Throwable -> L16
        if (r2 == null) goto L13;
        goto L13
    }

    public boolean isZoomSupport() {
        Object r0 = this.mCameraLock;
        monitor-enter(r0);
    L12:
        th = move-exception;
        throw th;
    L5:
        if (this.mOriginalCameraFacing != this.mCameraFacing) goto L9;
        boolean r1 = isZoomSupport(this.mMasterCamera);     // Catch: Throwable -> L12
        monitor-exit(r0);     // Catch: Throwable -> L12
        return r1;
    L9:
        boolean r2 = isZoomSupport(this.mSlaveCamera);     // Catch: Throwable -> L12
        monitor-exit(r0);     // Catch: Throwable -> L12
        return r2;
    }

    public int openCamera(int r9, int r10, int r11, CameraUtils.CameraFacing r12, CameraResolutionMode r13, int r14) {
        YMFLog.info(this, "[CCapture]", "openCamera desiredWidth:" + r9 + " ,desiredHeight:" + r10 + " cameraFacing:" + r12 + " ,displayRotation:" + r14 + " ,resMode:" + r13);
        Object r0 = this.mCameraLock;
        monitor-enter(r0);
        this.mResolutionMode = r13;     // Catch: Throwable -> L29
        this.mDesiredWidth = r9;     // Catch: Throwable -> L29
        this.mDesiredHeight = r10;     // Catch: Throwable -> L29
        this.mDesiredFps = r11;     // Catch: Throwable -> L29
        this.mCameraFacing = r12;     // Catch: Throwable -> L29
        this.mOriginalCameraFacing = r12;     // Catch: Throwable -> L29
        this.mDisplayRotation = r14;     // Catch: Throwable -> L29
        Camera r15 = this.mMasterCamera;     // Catch: Throwable -> L29
        if (r15 == null) goto L7;
        releaseCamera(r15);     // Catch: Throwable -> L29
    L7:
        Camera r16 = openCamera(r9, r10, r11, r12, this.mResolutionMode, this.mMasterCameraInfo);     // Catch: Throwable -> L29
        this.mMasterCamera = r16;     // Catch: Throwable -> L29
        if (r16 != null) goto L10;
    L23:
        Camera r17 = this.mMasterCamera;     // Catch: Throwable -> L29
        if (r17 == null) goto L26;
        releaseCamera(r17);     // Catch: Throwable -> L29
    L26:
        this.mIsMasterCameraOpened.set(false);     // Catch: Throwable -> L29
        monitor-exit(r0);     // Catch: Throwable -> L29
        return 4;
    L10:
        if (isHasPermission(r16) == false) goto L23;
        this.mIsMasterCameraOpened.set(true);     // Catch: Throwable -> L29
        this.mDefaultMasterFocusMode = this.mMasterCamera.getParameters().getFocusMode();     // Catch: Throwable -> L29
        setCameraZoom(this.mMasterCamera, (int) (this.mResumeZoomValue * 100.0f));     // Catch: Throwable -> L29
        YMFLog.info(this, "[CCapture]", "mDefaultMasterFocusMode:" + this.mDefaultMasterFocusMode);     // Catch: Throwable -> L29
        monitor-exit(r0);     // Catch: Throwable -> L29
        if (this.mMasterCamera == null) goto L22;
        WeakReference<CameraListener> r18 = this.mCameraListener;
        if (r18 == null) goto L22;
        CameraListener r19 = r18.get();
        if (r19 == null) goto L22;
        Camera.Size r110 = this.mCameraPreviewSize;
        if (r110 == null) goto L22;
        r19.notifyCameraPreviewParameter(r110.width, r110.height, CameraUtils.toAndroidCameraFacing(this.mCameraFacing), this.mResolutionMode);
    L22:
        return 0;
    L29:
        th = move-exception;
        throw th;
    }

    public Camera openCamera(int r22, int r23, int r24, CameraUtils.CameraFacing r25, CameraResolutionMode r26, Camera.CameraInfo r27) {
        if (this.mCameraTimer != null) goto L83;
        this.mCameraTimer = new h("\u200bcom.yy.mediaframework.CameraInterface", "com.yy.mediaframework.CameraInterface#openCamera");
    L83:
        CameraUtils.CameraFacing r11 = CameraUtils.CameraFacing.FacingFront;     // Catch: Throwable -> L78
        if (r25 != r11) goto L9;
        int r14 = 1;
    L11:
        if (CameraUtils.isCameraAvailable(r14) == true) goto L16;
        YMFLog.info(this, "[CCapture]", "current facing camera not available, change facing camera.");     // Catch: Throwable -> L78
        if (r25 != r11) goto L15;
        r11 = CameraUtils.CameraFacing.FacingBack;     // Catch: Throwable -> L78
    L15:
        this.mCameraFacing = r11;     // Catch: Throwable -> L78
    L17:
        Camera r2 = CameraUtils.openCamera(r11, r27);     // Catch: Throwable -> L78
        if (r2 != null) goto L21;
        YMFLog.error(this, "[CCapture]", "Unable to open camera");     // Catch: Throwable -> L78
        return null;
    L21:
        Camera.Parameters r15 = r2.getParameters();     // Catch: Throwable -> L78
        CameraUtils2.chooseBestAspectPreviewSize(this.mDisplayRotation, r22, r23, r15, 0.05d, this.mResolutionMode);     // Catch: Throwable -> L78
        YMFLog.info(this, "[CCapture]", "chooseBestAspectPreviewSize width:" + r15.getPreviewSize().width + ", height:" + r15.getPreviewSize().height);     // Catch: Throwable -> L78
        String r10 = Build.MODEL;     // Catch: Throwable -> L78
        CameraUtils.PreviewSize r12 = CameraUtils.getSpecialCameraPreviewSizeWithModel(r10, r15.getPreviewSize(), r11);     // Catch: Throwable -> L78
        if (r12 == null) goto L24;
        Camera.Parameters r16 = r15;
        r16.setPreviewSize(r12.width, r12.height);     // Catch: Throwable -> L78
    L25:
        List<String> r13 = r16.getSupportedFocusModes();     // Catch: Throwable -> L78
        if (r13.contains("continuous-video") == false) goto L29;
        r16.setFocusMode("continuous-video");     // Catch: Throwable -> L78
    L32:
        if (r16.isAutoWhiteBalanceLockSupported() == false) goto L35;
        r16.setAutoWhiteBalanceLock(false);     // Catch: Throwable -> L78
    L35:
        if (r16.isAutoExposureLockSupported() == false) goto L38;
        r16.setAutoExposureLock(false);     // Catch: Throwable -> L78
    L38:
        if (r16.isVideoStabilizationSupported() == false) goto L40;
        r16.setVideoStabilization(true);     // Catch: Throwable -> L78
    L40:
        this.mFocusAreaSupported = CameraUtils.isFocusAreaSupported(r16);     // Catch: Throwable -> L78
        this.mMeteringAreaSupported = CameraUtils.isMeteringAreaSupported(r16);     // Catch: Throwable -> L78
        this.mFaceDetectSupported = CameraUtils.isFaceDetectionSupported(r16);     // Catch: Throwable -> L78
        this.mFaceFocusEnable = false;     // Catch: Throwable -> L78
        Camera.Size r4 = r16.getPreviewSize();     // Catch: Throwable -> L78
        this.mCameraPreviewSize = r4;     // Catch: Throwable -> L78
        this.mPreviewYuvSize = new VideoSizeUtils.Size(r4.width, r4.height);     // Catch: Throwable -> L78
        r16.getPreviewFpsRange(this.mCameraFpsRange);     // Catch: Throwable -> L78
        YMFLog.info(this, "[CCapture]", "get PreviewFpsRange:" + (this.mCameraFpsRange[0] / 1000) + "-" + (this.mCameraFpsRange[1] / 1000));     // Catch: Throwable -> L78
        int[] r5 = this.mCameraFpsRange;     // Catch: Throwable -> L78
        int r6 = r5[0];     // Catch: Throwable -> L78
        int r17 = r24 * 1000;     // Catch: Throwable -> L78
        if (r6 > r17) goto L55;
        int r7 = r5[1];     // Catch: Throwable -> L78
        if (r7 < r17) goto L55;
    L53:
        th = move-exception;
        YMFLog.info(this, "[CCapture]", "set fps range exception:" + th.toString());     // Catch: Throwable -> L78
        int[] r0 = this.mCameraFpsRange;     // Catch: Throwable -> L78
        r16.setPreviewFpsRange(r0[0], r0[1]);     // Catch: Throwable -> L78
        mSetCameraFpsParams = -1;     // Catch: Throwable -> L78
        YMFLog.info(this, "[CCapture]", "set PreviewFpsRange:" + (this.mCameraFpsRange[0] / 1000) + "-" + (this.mCameraFpsRange[1] / 1000));     // Catch: Throwable -> L78
        goto L55
    L45:
        if (UploadStreamStateParams.mCaptureFpsMode != Constant.CaptureFpsMode.AlignEncoder) goto L47;
        r16.setPreviewFpsRange(r6, r17);     // Catch: Throwable -> L53
        YMFLog.info(this, "[CCapture]", "set PreviewFpsRange:" + (this.mCameraFpsRange[0] / 1000) + "-" + r24);     // Catch: Throwable -> L53
        mSetCameraFpsParams = r24;     // Catch: Throwable -> L53
    L49:
        if (r10.equals("SM-G570F") == false) goto L51;
        int[] r1 = this.mCameraFpsRange;     // Catch: Throwable -> L53
        r16.setPreviewFpsRange(r1[0], r1[1]);     // Catch: Throwable -> L53
    L51:
        r2.setParameters(r16);     // Catch: Throwable -> L53
    L47:
        r16.setPreviewFpsRange(r6, r7);     // Catch: Throwable -> L53
        mSetCameraFpsParams = this.mCameraFpsRange[1] / 1000;     // Catch: Throwable -> L53
        YMFLog.info(this, "[CCapture]", "set PreviewFpsRange:" + (this.mCameraFpsRange[0] / 1000) + "-" + (this.mCameraFpsRange[1] / 1000));     // Catch: Throwable -> L53
    L55:
        YMFLog.info(this, "[CCapture]", "getPreviewSize width:" + this.mCameraPreviewSize.width + ", height:" + this.mCameraPreviewSize.height);     // Catch: Throwable -> L78
        int r3 = this.mDisplayRotation;     // Catch: Throwable -> L78
        if (r3 != 0) goto L58;
    L68:
        Camera.Size r8 = this.mCameraPreviewSize;     // Catch: Throwable -> L78
        int r9 = r8.width;     // Catch: Throwable -> L78
        int r18 = r8.height;     // Catch: Throwable -> L78
        if (r9 <= r18) goto L71;
        int r19 = r18 + r9;     // Catch: Throwable -> L78
        r8.height = r19;     // Catch: Throwable -> L78
        int r20 = r19 - r9;     // Catch: Throwable -> L78
        r8.width = r20;     // Catch: Throwable -> L78
    L67:
        r8.height = r19 - r20;     // Catch: Throwable -> L78
    L71:
        YMFLog.info(this, "[CCapture]", "openCamera width:" + this.mCameraPreviewSize.width + ", height:" + this.mCameraPreviewSize.height + ", displayRotation:" + this.mDisplayRotation);     // Catch: Throwable -> L78
        if (r16.getSupportedPreviewFormats().contains(17) == true) goto L74;
    L76:
        this.mPreviewFormat = r16.getPreviewFormat();     // Catch: Throwable -> L78
        r2.setParameters(r16);     // Catch: Throwable -> L78
        CameraUtils.setCameraDisplayOrientation(this.mDisplayRotation, r2, r27);     // Catch: Throwable -> L78
        setMirror(this.mMirror);     // Catch: Throwable -> L78
        r2.setErrorCallback(this.errorCallback);     // Catch: Throwable -> L78
        this.mDefaultMasterFocusMode = r2.getParameters().getFocusMode();     // Catch: Throwable -> L78
        return r2;
    L74:
        if (r16.getPreviewFormat() == 17) goto L76;
        r16.setPreviewFormat(17);     // Catch: Throwable -> L78
        goto L76
    L58:
        if (r3 == 180) goto L68;
        if (r3 != 90) goto L63;
    L64:
        r8 = this.mCameraPreviewSize;     // Catch: Throwable -> L78
        int r21 = r8.width;     // Catch: Throwable -> L78
        int r28 = r8.height;     // Catch: Throwable -> L78
        if (r21 >= r28) goto L71;
        r19 = r28 + r21;     // Catch: Throwable -> L78
        r8.height = r19;     // Catch: Throwable -> L78
        r20 = r19 - r21;     // Catch: Throwable -> L78
        r8.width = r20;     // Catch: Throwable -> L78
        goto L67
    L63:
        if (r3 != 270) goto L71;
    L29:
        if (r13.contains("auto") == false) goto L32;
        r16.setFocusMode("auto");     // Catch: Throwable -> L78
        goto L32
    L24:
        r16 = r15;
        goto L25
    L16:
        r11 = r25;
        goto L17
    L9:
        r14 = 0;
    L78:
        th = move-exception;
        YMFLog.error(this, "[CCapture]", "openCamera exception:" + th);
        return null;
    }

    public int openDualCamera(int r12, int r13, int r14, PictureInPictureDisplayInfo r15) {
        if (isDualCameraSupported() == true) goto L6;
        YMFLog.error(this, "[CCapture]", "dont support dual camera.");
        return -1;
    L6:
        YMFLog.info(this, "[CCapture]", "openDualCamera.");
        this.mDisplayInfo = r15;
        Camera r16 = this.mSlaveCamera;
        if (r16 == null) goto L9;
        releaseCamera(r16);
    L9:
        int r17 = 0;
        CameraUtils.CameraFacing r0 = this.mCameraFacing;
        CameraUtils.CameraFacing r3 = CameraUtils.CameraFacing.FacingFront;
        if (r0 != r3) goto L12;
        CameraUtils.CameraFacing r1 = CameraUtils.CameraFacing.FacingBack;
    L13:
        YMFLog.info(this, "[CCapture]", "openDualCamera facing:" + r1);
        if (getPreviewSize().width > 0) goto L16;
    L18:
        int r5 = r12;
        int r6 = r13;
        YMFLog.info(this, "[CCapture]", "openDualCamera desiredWidth:" + r5 + " desiredHeight:" + r6);
        Camera r18 = openCamera(r5, r6, r14, r1, this.mResolutionMode, this.mSlaveCameraInfo);
        this.mSlaveCamera = r18;
        if (r18 == null) goto L22;
        this.mDefaultSlaveFocusMode = r18.getParameters().getFocusMode();
        YMFLog.info(this, "[CCapture]", "mDefaultSlaveFocusMode:" + this.mDefaultSlaveFocusMode);
    L22:
        if (this.mSlaveCamera != null) goto L24;
        YMFLog.error(this, "[CCapture]", "open rear camera failed.");
        r17 = -1;
    L24:
        if (r17 == (-1)) goto L41;
        WeakReference<CameraListener> r19 = this.mCameraListener;
        if (r19 == null) goto L31;
        CameraListener r110 = r19.get();
        if (r110 == null) goto L31;
        r110.onDualOpen(true);
    L31:
        if (this.mAlreadyAttached.booleanValue() == false) goto L41;
        WeakReference<SurfaceTexture[]> r111 = this.mCameraPreviewSurfaceTextures;
        if (r111 == null) goto L41;
        if (r111.get() == null) goto L41;
        WeakReference<SurfaceTexture.OnFrameAvailableListener> r112 = this.mPreviewFrameAvailableListenerRef;
        if (r112 == null) goto L41;
        if (r112.get() == null) goto L41;
        setCameraPreviewTexture(this.mSlaveCamera, this.mCameraPreviewSurfaceTextures.get()[1], this.mPreviewFrameAvailableListenerRef.get());
    L41:
        if (r1 != r3) goto L46;
        Camera r113 = this.mMasterCamera;
        if (r113 == null) goto L45;
        r113.setPreviewCallbackWithBuffer(null);
    L45:
        addCallbackBuffer(this.mSlaveCamera, this.previewCallbackBuffer);
    L46:
        resetPreviewCallBack();
        return r17;
    L16:
        if (getPreviewSize().height <= 0) goto L18;
        r12 = getPreviewSize().width;
        r13 = getPreviewSize().height;
        goto L18
    L12:
        r1 = r3;
        goto L13
    }

    public boolean post(Runnable r4) {
    L7:
        th = move-exception;
        YMFLog.error(this, "[CCapture]", "CameraInterfaceHandle PostRunnable exception:" + th.toString());
        return false;
    L4:
        if (this.mHandler.getLooper() == null) goto L12;
        return this.mHandler.post(r4);
    L12:
        return false;
    }

    public void reSetPreviewSurfaceTexture(SurfaceTexture[] r5) {
        monitor-enter(this);
        WeakReference<SurfaceTexture[]> r0 = this.mCameraPreviewSurfaceTextures;     // Catch: Throwable -> L13
        if (r0 == null) goto L6;
        SurfaceTexture[] r1 = r0.get();     // Catch: Throwable -> L13
    L7:
        if (r1 != null) goto L9;
    L11:
        monitor-exit(this);     // Catch: Throwable -> L13
        return;
    L9:
        if (r1[0].equals(r5[0]) == false) goto L11;
        this.mCameraPreviewSurfaceTextures = null;     // Catch: Throwable -> L13
        this.mPreviewFrameAvailableListenerRef = null;     // Catch: Throwable -> L13
        YMFLog.info(this, "[CCapture]", "clean reattachPreviewSurfaceTexture WeakReference:" + r5[0]);     // Catch: Throwable -> L13
        goto L11
    L6:
        r1 = null;
    L13:
        th = move-exception;
        throw th;
    }

    public void reattachPreviewSurfaceTexture() {
        YMFLog.info(this, "[CCapture]", "reattachPreviewSurfaceTexture");
        monitor-enter(this);
        WeakReference<SurfaceTexture.OnFrameAvailableListener> r0 = this.mPreviewFrameAvailableListenerRef;     // Catch: Throwable -> L21
        SurfaceTexture[] r1 = null;
        if (r0 == null) goto L7;
        SurfaceTexture.OnFrameAvailableListener r2 = r0.get();     // Catch: Throwable -> L21
    L8:
        if (r2 == null) goto L15;
        WeakReference<SurfaceTexture[]> r3 = this.mCameraPreviewSurfaceTextures;     // Catch: Throwable -> L21
        if (r3 == null) goto L13;
        r1 = r3.get();     // Catch: Throwable -> L21
    L13:
        if (r1 == null) goto L15;
        startPreviewWithSurfaceTexture(r1, r2);     // Catch: Throwable -> L21
        monitor-exit(this);     // Catch: Throwable -> L21
        return;
    L15:
        monitor-exit(this);     // Catch: Throwable -> L21
        YMFLog.error(this, "[CCapture]", "reattachPreviewSurfaceTexture exception:reattachPreviewSurfaceTexture error! mCameraPreviewSurfaceTextures get null");
        return;
    L7:
        r2 = null;
    L21:
        th = move-exception;
        throw th;
    }

    public void releaseCamera() {
        Object r0 = this.mCameraLock;
        monitor-enter(r0);
        releaseCamera(this.mMasterCamera);     // Catch: Throwable -> L12
        this.mMasterCamera = null;     // Catch: Throwable -> L12
        releaseCamera(this.mSlaveCamera);     // Catch: Throwable -> L12
        this.mSlaveCamera = null;     // Catch: Throwable -> L12
        this.mIsMasterCameraOpened.set(false);     // Catch: Throwable -> L12
        this.mBeforeCameraSwitching = CameraUtils.CameraFacing.NONE;     // Catch: Throwable -> L12
        monitor-exit(r0);     // Catch: Throwable -> L12
        WeakReference<CameraListener> r1 = this.mCameraListener;
        if (r1 == null) goto L17;
        CameraListener r2 = r1.get();
        if (r2 == null) goto L18;
        r2.onDualOpen(false);
        return;
    L18:
        return;
    L17:
        return;
    L12:
        th = move-exception;
        throw th;
    }

    public void resetPreviewCallBack() {
        YMFLog.info(this, "[CCapture]", "resetPreviewCallBack");
        WeakReference<Camera.PreviewCallback> r1 = this.mPreviewCallbackRef;
        if (r1 != null) goto L5;
    L7:
        YMFLog.error(this, "[CCapture]", "resetPreviewCallBack error! mPreviewCallbackRef:" + this.mCameraPreviewSurfaceTextures);
        return;
    L5:
        if (r1.get() == null) goto L7;
        setPreviewCallbackWithBuffer(this.mPreviewCallbackRef.get());
    }

    public void restart(int r9, int r10, int r11, CameraUtils.CameraFacing r12, int r13, CameraResolutionMode r14) {
        YMFLog.info(this, "[CCapture]", "restart camera... desiredWidth:" + r9 + " ,desiredHeight:" + r10 + " cameraFacing" + r12 + " displayRotation:" + r13);
        if (this.mSlaveCamera != null) goto L5;
        boolean r0 = false;
    L6:
        releaseCamera();
        this.mCameraFacing = r12;
        if (r13 == 0) goto L18;
        if (r13 != 1) goto L10;
        int r15 = 90;
    L17:
        this.mDisplayRotation = r15;
    L19:
        openCamera(r9, r10, r11, r12, r14, this.mDisplayRotation);
        if (r0 == false) goto L23;
        openDualCamera(r9, r10, r11, this.mDisplayInfo);
        return;
    L23:
        return;
    L10:
        if (r13 != 2) goto L12;
        r15 = 180;
        goto L17
    L12:
        if (r13 != 3) goto L19;
        r15 = 270;
        goto L17
    L18:
        this.mDisplayRotation = 0;
        goto L19
    L5:
        r0 = true;
        goto L6
    }

    public void restart(int r8, int r9, int r10, CameraUtils.CameraFacing r11, CameraResolutionMode r12) {
        YMFLog.info(this, "[CCapture]", "restart camera... desiredWidth:" + r8 + " ,desiredHeight:" + r9 + " cameraFacing:" + r11);
        if (this.mSlaveCamera != null) goto L5;
        boolean r13 = false;
    L6:
        releaseCamera();
        openCamera(r8, r9, r10, this.mCameraFacing, r12, this.mDisplayRotation);
        if (r13 == false) goto L10;
        openDualCamera(r8, r9, r10, this.mDisplayInfo);
        return;
    L10:
        return;
    L5:
        r13 = true;
        goto L6
    }

    public void resumeCameraAutoFocusFace(boolean r3) {
        YMFLog.info(this, "[CCapture]", "resume focus: " + this.mFaceFocusEnable);
        this.mFaceFocusRestart = r3 & this.mFaceFocusEnable;
    }

    @Override // java.lang.Runnable
    public void run() {
        Looper.prepare();     // Catch: Throwable -> L11
        this.mHandler = new CameraInterfaceHandler(this, null);     // Catch: Throwable -> L11
        AtomicBoolean r0 = this.mStartLock;     // Catch: Throwable -> L11
        monitor-enter(r0);     // Catch: Throwable -> L11
        this.mStartLock.set(true);     // Catch: Throwable -> L8
        this.mStartLock.notifyAll();     // Catch: Throwable -> L8
        monitor-exit(r0);     // Catch: Throwable -> L8
        Looper.loop();     // Catch: Throwable -> L11
    L7:
        YMFLog.info(this, "[CCapture]", "end looper!");
        return;
    L8:
        th = move-exception;
        throw th;     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        YMFLog.error(this, "[CCapture]", "end looper exception:" + th.getMessage() + " " + th.toString());     // Catch: Throwable -> L15
    L15:
        th = move-exception;
        YMFLog.info(this, "[CCapture]", "end looper!");
        throw th;
    }

    public int setCameraAutoFocusFaceModeEnabled(boolean r7) {
        Camera r0 = this.mSlaveCamera;
        if (r0 != null) goto L5;
    L6:
        r0 = this.mMasterCamera;
    L8:
        if (r0 != null) goto L28;
    L27:
        return -1;
    L28:
    L25:
        e = move-exception;
        e.printStackTrace();
        this.mFaceFocusEnable = false;
        goto L27
    L11:
        if (isCameraAutoFocusFaceModeSupported() == true) goto L13;
    L24:
        return 0;
    L13:
        if (r7 == true) goto L18;
        if (this.mFaceFocusEnable == false) goto L24;
        r0.setFaceDetectionListener(null);     // Catch: Exception -> L25
        r0.stopFaceDetection();     // Catch: Exception -> L25
        this.mFaceFocusEnable = false;     // Catch: Exception -> L25
        goto L24
    L18:
        if (this.mFaceFocusEnable == true) goto L24;
        if (this.mCameraFacing != CameraUtils.CameraFacing.FacingFront) goto L22;
        boolean r8 = true;
    L23:
        this.mMirror = r8;     // Catch: Exception -> L25
        setMirror(r8);     // Catch: Exception -> L25
        this.mCurrentFocusArea = null;     // Catch: Exception -> L25
        r0.setFaceDetectionListener(this.mFaceDetectListener);     // Catch: Exception -> L25
        r0.startFaceDetection();     // Catch: Exception -> L25
        this.mFaceFocusEnable = true;     // Catch: Exception -> L25
        goto L24
    L22:
        r8 = false;
        goto L23
    L5:
        if (this.mCameraFacing != this.mOriginalCameraFacing) goto L8;
        goto L6
    }

    public int setCameraExposurePosition(float r6, float r7) {
        int r8 = setFocusMetering(Math.round(r6), Math.round(r7));
        if (r8 != 0) goto L14;
        WeakReference<CameraListener> r9 = this.mCameraListener;
        if (r9 == null) goto L14;
        CameraListener r10 = r9.get();
        if (r10 == null) goto L14;
        Iterator<Camera.Area> r0 = this.mMeteringArea.iterator();     // Catch: Exception -> L12
        if (r0.hasNext() == false) goto L14;
        RectF r1 = new RectF(r0.next().rect);     // Catch: Exception -> L12
        this.mMatrixDriveToView.mapRect(r1);     // Catch: Exception -> L12
        r10.onCameraExposureAreaChanged(new Rect(r1.left, r1.top, r1.right, r1.bottom));     // Catch: Exception -> L12
    L12:
        e = move-exception;
        YMFLog.error(this, "[CCapture]", "setCameraExposurePosition exception:" + e.toString());
    L14:
        return r8;
    }

    public boolean setCameraFlashMode(boolean r4) {
        Object r0 = this.mCameraLock;
        monitor-enter(r0);
        YMFLog.info(this, "[CCapture]", "setCameraFlashMode.");     // Catch: Throwable -> L11
        if (this.mOriginalCameraFacing != CameraUtils.CameraFacing.FacingFront) goto L8;
        Camera r1 = this.mSlaveCamera;     // Catch: Throwable -> L11
    L7:
        boolean r5 = setCameraFlashMode(r1, r4);     // Catch: Throwable -> L11
        monitor-exit(r0);     // Catch: Throwable -> L11
        return r5;
    L8:
        r1 = this.mMasterCamera;     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;
    }

    public int setCameraFocusPosition(float r6, float r7) {
        int r8 = setFocusMetering(Math.round(r6), Math.round(r7));
        if (r8 != 0) goto L14;
        WeakReference<CameraListener> r9 = this.mCameraListener;
        if (r9 == null) goto L14;
        CameraListener r10 = r9.get();
        if (r10 == null) goto L14;
        Iterator<Camera.Area> r0 = this.mFocusArea.iterator();     // Catch: Exception -> L12
        if (r0.hasNext() == false) goto L14;
        RectF r1 = new RectF(r0.next().rect);     // Catch: Exception -> L12
        this.mMatrixDriveToView.mapRect(r1);     // Catch: Exception -> L12
        r10.onCameraFocusAreaChanged(new Rect(r1.left, r1.top, r1.right, r1.bottom));     // Catch: Exception -> L12
    L12:
        e = move-exception;
        YMFLog.error(this, "[CCapture]", "setCameraFocusPosition exception:" + e.toString());
    L14:
        return r8;
    }

    public void setCameraListener(CameraListener r3) {
        YMFLog.info(this, "[CCapture]", "setCameraListener:" + r3);
        if (r3 == null) goto L6;
        this.mCameraListener = new WeakReference(r3);
        return;
    }

    public void setFocusListen(FocusListener r1) {
        this.mFocusListener = r1;
    }

    public void setPreviewCallback(Camera.PreviewCallback r5) {
        Object r0 = this.mCameraLock;
        monitor-enter(r0);
        Camera r1 = this.mSlaveCamera;     // Catch: Throwable -> L15
        if (r1 != null) goto L7;
    L10:
        Camera r2 = this.mMasterCamera;     // Catch: Throwable -> L15
        if (r2 == null) goto L13;
        r2.setPreviewCallback(r5);     // Catch: Throwable -> L15
        WeakReference<Camera.PreviewCallback> r3 = new WeakReference(r5);     // Catch: Throwable -> L15
    L9:
        this.mPreviewCallbackRef = r3;     // Catch: Throwable -> L15
    L13:
        monitor-exit(r0);     // Catch: Throwable -> L15
        return;
    L7:
        if (this.mOriginalCameraFacing != CameraUtils.CameraFacing.FacingBack) goto L10;
        r1.setPreviewCallback(r5);     // Catch: Throwable -> L15
        this.mMasterCamera.setPreviewCallback(null);     // Catch: Throwable -> L15
        r3 = new WeakReference(r5);     // Catch: Throwable -> L15
    L15:
        th = move-exception;
        throw th;
    }

    public void setPreviewCallbackWithBuffer(Camera.PreviewCallback r4) {
        Object r0 = this.mCameraLock;
        monitor-enter(r0);
    L15:
        th = move-exception;
        throw th;
    L5:
        if (this.mSlaveCamera != null) goto L7;
    L12:
        Camera r1 = this.mMasterCamera;     // Catch: Throwable -> L15
    L11:
        setPreviewCallbackWithBuffer(r1, r4);     // Catch: Throwable -> L15
    L13:
        monitor-exit(r0);     // Catch: Throwable -> L15
        return;
    L7:
        if (this.mOriginalCameraFacing != CameraUtils.CameraFacing.FacingBack) goto L12;
        if (this.mCameraFacing != CameraUtils.CameraFacing.FacingFront) goto L13;
        this.mMasterCamera.setPreviewCallbackWithBuffer(null);     // Catch: Throwable -> L15
        r1 = this.mSlaveCamera;     // Catch: Throwable -> L15
        goto L11
    }

    public void setRotation(int r1) {
        this.mRotation = r1;
    }

    public void setSurfaceViewSize(int r3, int r4) {
        YMFLog.info(this, "[CCapture]", "setSurfaceViewSize...");
        if (this.mSurfaceViewWidth == r3) goto L5;
    L6:
        this.mSurfaceViewWidth = r3;
        this.mSurfaceViewHeight = r4;
        setMatrix();
        return;
    L5:
        if (this.mSurfaceViewHeight != r4) goto L6;
    }

    public float setZoom(int r4) {
        Object r0 = this.mCameraLock;
        monitor-enter(r0);
    L12:
        th = move-exception;
        throw th;
    L5:
        if (this.mOriginalCameraFacing != this.mCameraFacing) goto L8;
        float r5 = setCameraZoom(this.mMasterCamera, r4);     // Catch: Throwable -> L12
    L7:
        this.mResumeZoomValue = r5;     // Catch: Throwable -> L12
        float r6 = this.mResumeZoomValue;     // Catch: Throwable -> L12
        monitor-exit(r0);     // Catch: Throwable -> L12
        return r6;
    L8:
        r5 = setCameraZoom(this.mSlaveCamera, r4);     // Catch: Throwable -> L12
        goto L7
    }

    public void startPreviewWithSurfaceTexture(SurfaceTexture[] r5, SurfaceTexture.OnFrameAvailableListener r6) {
        YMFLog.info(this, "[CCapture]", "startPreviewWithSurfaceTexture mCameraFacing:" + this.mCameraFacing + " surfaces[0]:" + r5[0]);
        Object r0 = this.mCameraLock;
        monitor-enter(r0);
    L20:
        th = move-exception;
        throw th;
    L5:
        if (this.mMasterCamera != null) goto L7;
    L17:
        YMFLog.error(this, "[CCapture]", "master camera not available, should openCamera first or is preview:" + this.mAlreadyAttached);     // Catch: Throwable -> L20
        monitor-exit(r0);     // Catch: Throwable -> L20
        return;
    L7:
        if (this.mAlreadyAttached.booleanValue() == true) goto L17;
        setCameraPreviewTexture(this.mMasterCamera, r5[0], r6);     // Catch: Throwable -> L20
        this.mCameraPreviewSurfaceTextures = new WeakReference(r5);     // Catch: Throwable -> L20
        this.mPreviewFrameAvailableListenerRef = new WeakReference(r6);     // Catch: Throwable -> L20
        this.mAlreadyAttached = Boolean.TRUE;     // Catch: Throwable -> L20
        Camera r1 = this.mSlaveCamera;     // Catch: Throwable -> L20
        if (r1 != null) goto L14;
        YMFLog.info(this, "[CCapture]", "slave camera not available, should openCamera first!");     // Catch: Throwable -> L20
        monitor-exit(r0);     // Catch: Throwable -> L20
        return;
    L14:
        setCameraPreviewTexture(r1, r5[1], r6);     // Catch: Throwable -> L20
        monitor-exit(r0);     // Catch: Throwable -> L20
    }

    public void switchCamera() {
        this.mFaceFocusEnable = false;
        if (isDualCameraSupported() == true) goto L5;
    L17:
        this.mBeforeCameraSwitching = this.mCameraFacing;
        Camera r0 = this.mMasterCamera;
        if (r0 == null) goto L20;
        releaseCamera(r0);
    L20:
        CameraUtils.CameraFacing r1 = this.mCameraFacing;
        CameraUtils.CameraFacing r2 = CameraUtils.CameraFacing.FacingBack;
        if (r1 != r2) goto L23;
        r2 = CameraUtils.CameraFacing.FacingFront;
    L23:
        CameraUtils.CameraFacing r6 = r2;
        this.mCameraFacing = r6;
        this.mOriginalCameraFacing = r6;
        this.mMasterCamera = openCamera(this.mDesiredWidth, this.mDesiredHeight, this.mDesiredFps, r6, this.mResolutionMode, this.mMasterCameraInfo);
        WeakReference<CameraListener> r3 = this.mCameraListener;
        if (r3 == null) goto L30;
        CameraListener r4 = r3.get();
        if (r4 == null) goto L30;
        Camera.Size r5 = this.mCameraPreviewSize;
        if (r5 == null) goto L30;
        r4.notifyCameraPreviewParameter(r5.width, r5.height, CameraUtils.toAndroidCameraFacing(this.mCameraFacing), this.mResolutionMode);
    L30:
        reattachPreviewSurfaceTexture();
        resetPreviewCallBack();
        this.mBeforeCameraSwitching = CameraUtils.CameraFacing.NONE;
        return;
    L5:
        if (this.mSlaveCamera == null) goto L17;
        if (this.mMasterCamera == null) goto L17;
        WeakReference<CameraListener> r7 = this.mCameraListener;
        if (r7 == null) goto L13;
        CameraListener r8 = r7.get();
        if (r8 == null) goto L13;
        r8.onDualPictureSwitch();
    L13:
        CameraUtils.CameraFacing r9 = this.mCameraFacing;
        CameraUtils.CameraFacing r10 = CameraUtils.CameraFacing.FacingBack;
        if (r9 != r10) goto L16;
        r10 = CameraUtils.CameraFacing.FacingFront;
    L16:
        this.mCameraFacing = r10;
    }

    public void switchCameraFacing() {
        if (this.mMasterCamera == null) goto L9;
        CameraUtils.CameraFacing r0 = this.mCameraFacing;
        CameraUtils.CameraFacing r1 = CameraUtils.CameraFacing.FacingBack;
        if (r0 != r1) goto L7;
        r1 = CameraUtils.CameraFacing.FacingFront;
    L7:
        this.mCameraFacing = r1;
        YMFLog.info(this, "[CCapture]", "switchCameraFacing:" + this.mCameraFacing);
        return;
    }
}
