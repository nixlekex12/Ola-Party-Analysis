package org.cocos2dx.lib.js;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ConfigurationInfo;
import android.content.res.AssetManager;
import android.media.AudioManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.Process;
import android.os.Vibrator;
import android.text.TextUtils;
import android.text.format.Formatter;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import com.yy.webgame.runtime.GameLauncherUtils;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import org.cocos2dx.lib.ICocos2dxLauncher;
import org.cocos2dx.lib.ICocos2dxLauncherCallback;
import org.cocos2dx.lib.Log;
import org.cocos2dx.lib.common.YYRtExecutor;
import org.cocos2dx.lib.js.ar.Cocos2dxARLauncher;
import org.cocos2dx.lib.js.ar.RendererLogic;
import org.cocos2dx.lib.js.birdge.IJsEngineBridge;
import org.cocos2dx.lib.js.launcher.AbsJsLauncher;
import org.cocos2dx.lib.js.launcher.JsLauncher;

/* JADX INFO: loaded from: classes12.dex */
public class Cocos2dxHelper {
    private static volatile Context sApplicationContext;
    private static float sBatteryLevel;
    private static BatteryReceiver sBatteryReceiver;
    private static int sBatteryReceiverRegisterCount;
    private static final Map<Integer, Cocos2dxHelperData> sCocos2dxHelperDataMap = null;
    private static volatile int sGLESVersion;
    private static int sInstanceIndex;
    private static boolean sIsAudioDeviceInfoSet;
    private static boolean sIsLogLevelNotified;
    private static int sLogLevel;
    private static final Object sLogLevelLock = null;
    private static int sMaxFDCount;
    private static int sPid;
    private static int sStartGameFailureCount;
    public static String sStatisticsID;

    public static class BatteryReceiver extends BroadcastReceiver {
        private BatteryReceiver() {
        }

        public /* synthetic */ BatteryReceiver(AnonymousClass1 r1) {
            this();
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context r1, Intent r2) {
            setBatteryLevelByIntent(r2);
        }

        public void setBatteryLevelByIntent(Intent r4) {
            if (r4 != null) goto L4;
            return;
        L4:
            Cocos2dxHelper.access$1602(Math.min(Math.max((r4.getIntExtra("level", 0) * 1.0f) / r4.getIntExtra("scale", 1), 0.0f), 1.0f));
        }
    }

    public interface OnGameInfoUpdatedListener {
        void onDisableBatchGLCommandsToNative();

        void onFPSUpdated(float r1);

        void onGameInfoUpdated(int r1, String r2);

        void onJSBInvocationCountUpdated(int r1);

        void onOpenDebugView();
    }

    static {
        sCocos2dxHelperDataMap = new HashMap();
        sLogLevelLock = new Object();
        sStatisticsID = "20027421";
        sBatteryLevel = 1.0f;
        sBatteryReceiverRegisterCount = 0;
        sInstanceIndex = 0;
        sPid = -1;
        sMaxFDCount = -1;
        sStartGameFailureCount = 0;
        sLogLevel = -1;
        sIsLogLevelNotified = false;
        sIsAudioDeviceInfoSet = false;
        sGLESVersion = -1;
        sApplicationContext = null;
    }

    public Cocos2dxHelper() {
    }

    public static void _runOnGLThread(int r5, Runnable r6) {
        Cocos2dxHelperData r7 = getCocos2dxHelperData(r5);
        if (r7 != null) goto L7;
        Log.e("Cocos2dxHelper", "runOnGLThread, data is null");
        return;
    L7:
        if (r7.mGLThreadID != Thread.currentThread().getId()) goto L10;
        r6.run();
        return;
    L10:
        runOnGLThreadWithHelperData(r7, r6);
    }

    public static /* synthetic */ void access$100(int r0, String r1, Map r2, int r3) {
        nativeSendMessageToGame(r0, r1, r2, r3);
    }

    public static /* synthetic */ void access$1000(int r0, int r1, String r2, byte[] r3, int r4) {
        nativeNotifyHttpConnectionResponse(r0, r1, r2, r3, r4);
    }

    public static /* synthetic */ void access$1100(int r0, String r1, int r2) {
        nativeNotifyHttpConnectionFailure(r0, r1, r2);
    }

    public static /* synthetic */ void access$1200(int r0, String r1, boolean r2, int r3) {
        nativeNotifyDownloadFileSuccess(r0, r1, r2, r3);
    }

    public static /* synthetic */ void access$1300(int r0, int r1) {
        nativeNotifyDownloadFileFailure(r0, r1);
    }

    public static /* synthetic */ void access$1400(int r0, int r1, int r2, byte[] r3, int r4) {
        nativeNotifyDownloadFileProgress(r0, r1, r2, r3, r4);
    }

    public static /* synthetic */ void access$1500(int r0, int r1) {
        nativeNotifyNotDownloadFileRequest(r0, r1);
    }

    public static /* synthetic */ float access$1602(float r0) {
        sBatteryLevel = r0;
        return r0;
    }

    public static /* synthetic */ void access$200(int r0, String r1) {
        nativeEvalString(r0, r1);
    }

    public static /* synthetic */ void access$300(int r0, String r1) {
        nativeAddGameResource(r0, r1);
    }

    public static /* synthetic */ void access$400(int r0, String r1, String r2, byte[] r3) {
        nativeNotifyReceiveDataFromNetProxy(r0, r1, r2, r3);
    }

    public static /* synthetic */ void access$500(int r0, String r1, int r2) {
        nativeNotifyWebSocketOnOpen(r0, r1, r2);
    }

    public static /* synthetic */ void access$600(int r0, String r1, int r2) {
        nativeNotifyWebSocketOnStringMessage(r0, r1, r2);
    }

    public static /* synthetic */ void access$700(int r0, byte[] r1, int r2) {
        nativeNotifyWebSocketOnBinaryMessage(r0, r1, r2);
    }

    public static /* synthetic */ void access$800(int r0, String r1, int r2) {
        nativeNotifyWebSocketOnError(r0, r1, r2);
    }

    public static /* synthetic */ void access$900(int r0, String r1, int r2) {
        nativeNotifyWebSocketOnClose(r0, r1, r2);
    }

    public static void addGameResource(final int r1, final String r2) {
        if (isInLogicThread(r1) == false) goto L5;
        nativeAddGameResource(r1, r2);
        return;
    L5:
        runOnEngineLogic(r1, new AnonymousClass3(r1, r2));
    }

    public static void clear(int r0) {
        end(r0);
        destroyCocos2dxHelperInstance(r0);
    }

    public static synchronized Cocos2dxHelperData createCocos2dxHelperInstance(int r4) {
        monitor-enter(Cocos2dxHelper.class);
        Cocos2dxHelperData r1 = new Cocos2dxHelperData();     // Catch: Throwable -> L7
        Map<Integer, Cocos2dxHelperData> r2 = sCocos2dxHelperDataMap;     // Catch: Throwable -> L7
        r2.put(Integer.valueOf(r4), r1);     // Catch: Throwable -> L7
        Log.i("Cocos2dxHelper", "sCocos2dxHelperDataMap size: " + r2.size());     // Catch: Throwable -> L7
        monitor-exit(Cocos2dxHelper.class);
        return r1;
    L7:
        th = move-exception;
        throw th;
    }

    private static byte[] decodeAACToPCMJNI(int r0, byte[] r1, int[] r2) {
        return CoCos2dxAACDecoder.decodeAACToPCM(r0, r1, r2);
    }

    public static synchronized void destroyCocos2dxHelperInstance(int r2) {
        monitor-enter(Cocos2dxHelper.class);
        sCocos2dxHelperDataMap.remove(Integer.valueOf(r2));     // Catch: Throwable -> L7
        monitor-exit(Cocos2dxHelper.class);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    private static void disableAccelerometerJNI(int r2) {
        Cocos2dxHelperData r0 = getCocos2dxHelperData(r2);
        if (r0 != null) goto L6;
        Log.w("Cocos2dxHelper", "disableAccelerometerJNI, Cocos2dxHelperData is null, gameLauncherID: " + r2);
        return;
    L6:
        r0.mAccelerometerEnabled = false;
        Cocos2dxAccelerometer r1 = r0.mCocos2dxAccelerometer;
        if (r1 == null) goto L10;
        r1.disable(r2);
        return;
    }

    private static void disableBatchGLCommandsToNativeJNI(int r2) {
        Cocos2dxHelperData r0 = getCocos2dxHelperData(r2);
        if (r0 != null) goto L6;
        Log.w("Cocos2dxHelper", "disableBatchGLCommandsToNativeJNI, Cocos2dxHelperData is null, gameLauncherID: " + r2);
        return;
    L6:
        OnGameInfoUpdatedListener r3 = r0.mOnGameInfoUpdatedListener;
        if (r3 == null) goto L10;
        r3.onDisableBatchGLCommandsToNative();
        return;
    }

    public static Cocos2dxHelperData doInit(Map<String, Object> r29, boolean r30, AbsJsLauncher<?> r31) {
        sInstanceIndex++;
        Activity r1 = r31.getActivity();
        Log.i("Cocos2dxHelper", "doInit: activity: " + r1 + ", js-instance: " + sInstanceIndex);
        if (r1 != null) goto L5;
        return null;
    L5:
        String r5 = (String) r29.get("gameName");
        String r7 = (String) r29.get("sharedWritableDir");
        String r8 = (String) r29.get("gameUrl");
        String r9 = (String) r29.get("gamePath");
        String r10 = (String) r29.get("gameCacheDir");
        String r11 = (String) r29.get("gameWritablePath");
        Boolean r12 = (Boolean) r29.get("fixLuaWebSocket");
        if (r12 == null) goto L8;
        boolean r13 = r12.booleanValue();
    L9:
        Boolean r14 = (Boolean) r29.get("transparentGLSurfaceView");
        if (r14 == null) goto L12;
        boolean r15 = r14.booleanValue();
    L13:
        Boolean r16 = (Boolean) r29.get("useTextureView");
        if (r16 == null) goto L16;
        boolean r17 = r16.booleanValue();
    L17:
        Boolean r18 = (Boolean) r29.get("useWebAudio");
        if (r18 == null) goto L20;
        boolean r19 = r18.booleanValue();
    L22:
        if (r29.containsKey("logLevel") == false) goto L24;
        int r3 = ((Integer) r29.get("logLevel")).intValue();
    L25:
        Boolean r2 = (Boolean) r29.get("separateThread");
        if (r2 == null) goto L28;
        boolean r4 = r2.booleanValue();
    L29:
        Boolean r6 = (Boolean) r29.get("enableThreadInspector");
        if (r6 == null) goto L32;
        boolean r20 = r6.booleanValue();
    L33:
        Boolean r110 = (Boolean) r29.get("isOpenDebugView");
        if (r110 == null) goto L36;
        boolean r111 = r110.booleanValue();
    L37:
        Boolean r21 = (Boolean) r29.get("localStorageInSubThread");
        if (r21 == null) goto L40;
        boolean r22 = r21.booleanValue();
    L41:
        if (r4 == false) goto L45;
        if (r22 == false) goto L45;
        r22 = false;
    L45:
        Boolean r112 = (Boolean) r29.get("asyncDestroySLObject");
        if (r112 == null) goto L48;
        boolean r24 = r112.booleanValue();
    L49:
        Boolean r113 = (Boolean) r29.get("asyncWriteV8Bytecode");
        if (r113 == null) goto L52;
        boolean r25 = r113.booleanValue();
    L53:
        Boolean r114 = (Boolean) r29.get("invalidataFrameBuffer");
        if (r114 == null) goto L56;
        boolean r26 = r114.booleanValue();
    L57:
        Boolean r115 = (Boolean) r29.get("auto_restart");
        if (r115 == null) goto L60;
        boolean r116 = r115.booleanValue();
    L61:
        boolean r117 = !r13;
        boolean r27 = r116;
        if (r29.containsKey("gameMode") == false) goto L64;
        int r118 = ((Number) r29.get("gameMode")).intValue();
    L65:
        Boolean r23 = (Boolean) r29.get("fixFileHashConflict");
        if (r23 == null) goto L68;
        boolean r28 = r23.booleanValue();
    L70:
        if (TextUtils.isEmpty(r7) == false) goto L72;
    L90:
        Log.e("Cocos2dxHelper", "Invalid config object: sharedDir: runtime_shared, sharedWritableDir: " + r7 + ", gameUrl: " + r8 + ", gameCacheDir: " + r10 + ", gameWritablePath: " + r11 + ", gameMode: " + r118);
        return null;
    L72:
        if (TextUtils.isEmpty(r8) == true) goto L90;
        if (TextUtils.isEmpty(r10) == true) goto L90;
        if (TextUtils.isEmpty(r11) == true) goto L90;
        if (sApplicationContext != null) goto L81;
        sApplicationContext = r1.getApplicationContext();
    L81:
        boolean r119 = r28;
        if (r29.containsKey("fpsLimit") == false) goto L84;
        int r32 = ((Number) r29.get("fpsLimit")).intValue();
    L85:
        initGLESVersion();
        Cocos2dxHelperData r0 = createCocos2dxHelperInstance(r31.getLauncherId());
        r0.mActivity = new WeakReference(r1);
        r0.mLauncher = new WeakReference(r31);
        r0.mWritablePath = ensurePathEndsWithSlash(r11);
        r0.mGameName = r5;
        r0.mSharedDir = "runtime_shared";
        r0.mSharedWritableDir = r7;
        r0.mGameUrl = r8;
        r0.mGamePath = r9;
        r0.mGameCacheDir = r10;
        r0.mGameWritablePath = r11;
        r0.mUseWebSocketProxy = r117;
        r0.mGameMode = r118;
        r0.mIsTransparentGLSurfaceView = r15;
        r0.mIsSeparateThread = r4;
        r0.mIsThreadInspectorEnabled = r20;
        r0.mIsOpenDebugView = r111;
        r0.mIsLocalStorageInSubThread = r22;
        r0.mIsAsyncDestroySLObject = r24;
        r0.mIsAsyncWriteV8Bytecode = r25;
        r0.mIsARGame = r30;
        r0.useTextureView = r17;
        r0.mIsInvalidataFrameBuffer = r26;
        r0.mFpsLimit = r32;
        r0.isEnableRestart = r27;
        r0.mIsFixFileHashConflict = r119;
        if (sLogLevel != (-1)) goto L88;
        sLogLevel = r3;
    L88:
        r0.mUseWebAudio = r19;
        r0.mCocos2dxAccelerometer = new Cocos2dxAccelerometer();
        r0.mIsInitialized = true;
        r0.putConfigToCache(r29);
        return r0;
    L84:
        r32 = 60;
        goto L85
    L68:
        r28 = false;
        goto L70
    L64:
        r118 = -1;
        goto L65
    L60:
        r116 = false;
        goto L61
    L56:
        r26 = false;
        goto L57
    L52:
        r25 = true;
        goto L53
    L48:
        r24 = true;
        goto L49
    L40:
        r22 = true;
        goto L41
    L36:
        r111 = false;
        goto L37
    L32:
        r20 = false;
        goto L33
    L28:
        r4 = false;
        goto L29
    L24:
        r3 = -1;
        goto L25
    L20:
        r19 = false;
        goto L22
    L16:
        r17 = false;
        goto L17
    L12:
        r15 = false;
        goto L13
    L8:
        r13 = true;
        goto L9
    }

    private static void dumpQueueEventJNI(int r0) {
    }

    private static void enableAccelerometerJNI(int r2) {
        Cocos2dxHelperData r0 = getCocos2dxHelperData(r2);
        if (r0 != null) goto L6;
        Log.w("Cocos2dxHelper", "enableAccelerometerJNI, Cocos2dxHelperData is null, gameLauncherID: " + r2);
        return;
    L6:
        r0.mAccelerometerEnabled = true;
        Cocos2dxAccelerometer r1 = r0.mCocos2dxAccelerometer;
        if (r1 == null) goto L10;
        r1.enable(r2);
        return;
    }

    public static void end(int r3) {
        Log.i("Cocos2dxHelper", "end, js-instance: " + sInstanceIndex);
        Cocos2dxHelperData r0 = getCocos2dxHelperData(r3);
        if (r0 != null) goto L6;
        Log.w("Cocos2dxHelper", "end, Cocos2dxHelperData is null, gameLauncherID: " + r3);
        return;
    L6:
        r0.endVibrator();
        Cocos2dxAccelerometer r1 = r0.mCocos2dxAccelerometer;
        if (r1 == null) goto L9;
        r1.disable(r3);
        r0.mCocos2dxAccelerometer = null;
    L9:
        r0.mCloseLoadingViewByGame = false;
        r0.mIsStartGameCallbackInvoked = false;
    }

    private static String ensurePathEndsWithSlash(String r2) {
        if (TextUtils.isEmpty(r2) == false) goto L6;
        return "";
    L6:
        String r0 = File.separator;
        if (r2.endsWith(r0) == false) goto L9;
        return r2;
    L9:
        return r2 + r0;
    }

    public static void evalString(final int r1, final String r2) {
        if (isInLogicThread(r1) == false) goto L5;
        nativeEvalString(r1, r2);
        return;
    L5:
        runOnEngineLogic(r1, new AnonymousClass2(r1, r2));
    }

    public static Activity getActivity(int r0) {
        Cocos2dxHelperData r1 = getCocos2dxHelperData(r0);
        if (r1 == null) goto L7;
        WeakReference<Activity> r2 = r1.mActivity;
        if (r2 == null) goto L7;
        return r2.get();
    L7:
        return null;
    }

    public static String getAvailableMemory(int r3) {
        Activity r4 = getActivity(r3);
        if (r4 != null) goto L10;
        return null;
    L10:
        ActivityManager r1 = (ActivityManager) r4.getSystemService("activity");     // Catch: Exception -> L7
        ActivityManager.MemoryInfo r2 = new ActivityManager.MemoryInfo();     // Catch: Exception -> L7
        r1.getMemoryInfo(r2);     // Catch: Exception -> L7
        return Formatter.formatFileSize(r4.getBaseContext(), r2.availMem);
    L7:
        e = move-exception;
        e.printStackTrace();
        return null;
    }

    private static float getBatteryLevelJNI(int r0) {
        return sBatteryLevel;
    }

    public static synchronized Cocos2dxHelperData getCocos2dxHelperData(int r2) {
        monitor-enter(Cocos2dxHelper.class);
        Cocos2dxHelperData r3 = sCocos2dxHelperDataMap.get(Integer.valueOf(r2));     // Catch: Throwable -> L7
        monitor-exit(Cocos2dxHelper.class);
        return r3;
    L7:
        th = move-exception;
        throw th;
    }

    public static String getCocos2dxWritablePath(int r3) {
        Cocos2dxHelperData r0 = getCocos2dxHelperData(r3);
        if (r0 != null) goto L6;
        Log.w("Cocos2dxHelper", "getCocos2dxWritablePath, Cocos2dxHelperData is null, gameLauncherID: " + r3);
        return "";
    L6:
        String r4 = r0.mWritablePath;
        if (r4 != null) goto L9;
        return "";
    L9:
        return r4;
    }

    private static String getCocos2dxWritablePathJNI(int r0) {
        return getCocos2dxWritablePath(r0);
    }

    private static String getCurrentLanguageJNI() {
        return Locale.getDefault().getLanguage();
    }

    private static int getDPIJNI(int r2) {
        Activity r3 = getActivity(r2);
        if (r3 != null) goto L5;
        return -1;
    L5:
        DisplayMetrics r1 = new DisplayMetrics();
        WindowManager r4 = r3.getWindowManager();
        if (r4 == null) goto L11;
        Display r5 = r4.getDefaultDisplay();
        if (r5 == null) goto L11;
        r5.getMetrics(r1);
        return (int) (r1.density * 160.0f);
    L11:
        return -1;
    }

    private static String getDeviceModelJNI() {
        return Build.MODEL;
    }

    private static float[] getDeviceMotionValueJNI(int r5) {
        Cocos2dxHelperData r0 = getCocos2dxHelperData(r5);
        if (r0 != null) goto L6;
        Log.w("Cocos2dxHelper", "getDeviceMotionValueJNI, Cocos2dxHelperData is null, gameLauncherID: " + r5);
        return new float[9];
    L6:
        Cocos2dxAccelerometer r6 = r0.mCocos2dxAccelerometer;
        if (r6 == null) goto L10;
        Cocos2dxAccelerometer.DeviceMotionEvent r7 = r6.getDeviceMotionEvent();
        float[] r1 = r0.mDeviceMotionValues;
        Cocos2dxAccelerometer.Acceleration r2 = r7.acceleration;
        r1[0] = r2.x;
        r1[1] = r2.y;
        r1[2] = r2.z;
        Cocos2dxAccelerometer.Acceleration r3 = r7.accelerationIncludingGravity;
        r1[3] = r3.x;
        r1[4] = r3.y;
        r1[5] = r3.z;
        Cocos2dxAccelerometer.RotationRate r8 = r7.rotationRate;
        r1[6] = r8.alpha;
        r1[7] = r8.beta;
        r1[8] = r8.gamma;
    L10:
        return r0.mDeviceMotionValues;
    }

    private static int getDeviceRotationJNI(int r2) {
        Activity r3 = getActivity(r2);
        if (r3 != null) goto L10;
        return 0;
    L10:
        return ((WindowManager) r3.getSystemService("window")).getDefaultDisplay().getRotation();
    L7:
        e = move-exception;
        e.printStackTrace();
        return 0;
    }

    public static synchronized int getGLESVersion() {
        monitor-enter(Cocos2dxHelper.class);
    L13:
        th = move-exception;
        throw th;
    L5:
        if (sGLESVersion != (-1)) goto L10;
        Log.e("Cocos2dxHelper", "GLES version is not initialized");     // Catch: Throwable -> L13
        monitor-exit(Cocos2dxHelper.class);
        return 2;
    L10:
        int r1 = sGLESVersion;     // Catch: Throwable -> L13
        monitor-exit(Cocos2dxHelper.class);
        return r1;
    }

    public static int getInstanceIndex() {
        return sInstanceIndex;
    }

    public static ICocos2dxLauncher getLauncher(int r1) {
        Cocos2dxHelperData r2 = getCocos2dxHelperData(r1);
        if (r2 == null) goto L8;
        WeakReference<ICocos2dxLauncher> r3 = r2.mLauncher;
        if (r3 != null) goto L7;
        return null;
    L7:
        return r3.get();
    L8:
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v17, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v22, types: [int] */
    /* JADX WARN: Type inference failed for: r3v23, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r3v26 */
    /* JADX WARN: Type inference failed for: r3v27 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8, types: [java.io.Closeable] */
    public static int getMaxFDCount() {
        if (sMaxFDCount != (-1)) goto L34;
        File r2 = new File("/proc/" + getPid() + "/limits");
        if (r2.exists() == false) goto L34;
        if (r2.isFile() == false) goto L34;
        if (r2.canRead() == false) goto L34;
        ?? r3 = 0;
        ?? r4 = 0;
        BufferedReader r5 = null;
        BufferedReader r6 = new BufferedReader(new InputStreamReader(new FileInputStream(r2)));     // Catch: Exception -> L27 Throwable -> L30
    L39:
        String r7 = r6.readLine();     // Catch: Throwable -> L23 Exception -> L25
        if (r7 == null) goto L21;
        r4 = r7.startsWith("Max open files");     // Catch: Throwable -> L23 Exception -> L25
        if (r4 == 0) goto L21;
        String[] r0 = r7.substring(14).trim().replaceAll("\\s{1,}", " ").split(" ");     // Catch: Throwable -> L23 Exception -> L25
        r4 = r0.length;     // Catch: Throwable -> L23 Exception -> L25
        if (r4 != 3) goto L19;
        sMaxFDCount = Integer.parseInt(r0[0]);     // Catch: Throwable -> L23 Exception -> L25
    L22:
        safeClose(r6);
        r3 = r4;
    L35:
        goto L34
    L19:
        StringBuilder r1 = new StringBuilder();     // Catch: Throwable -> L23 Exception -> L25
        r4 = "getMaxFDCount, wrong value: ";
        r1.append("getMaxFDCount, wrong value: ");     // Catch: Throwable -> L23 Exception -> L25
        r1.append(r7);     // Catch: Throwable -> L23 Exception -> L25
        Log.e("Cocos2dxHelper", r1.toString());     // Catch: Throwable -> L23 Exception -> L25
    L21:
        if (r7 != null) goto L39;
    L25:
        e = e;
        r5 = r6;
    L28:
        Log.e("Cocos2dxHelper", "getMaxFDCount failed", e);     // Catch: Throwable -> L30
        safeClose(r5);
        r3 = r5;
    L23:
        th = th;
        r3 = r6;
    L31:
        safeClose(r3);
        throw th;
    L30:
        th = th;
    L27:
        e = e;
    L34:
        return sMaxFDCount;
    }

    private static int getNetworkTypeJNI(int r2) {
        Activity r3 = getActivity(r2);
        if (r3 != null) goto L17;
        return 0;
    L17:
        NetworkInfo r4 = ((ConnectivityManager) r3.getSystemService("connectivity")).getActiveNetworkInfo();     // Catch: Exception -> L14
        if (r4 != null) goto L8;
        return 0;
    L8:
        int r5 = r4.getType();
        if (r5 != 0) goto L11;
        return 2;
    L11:
        if (r5 != 1) goto L20;
        return 1;
    L20:
        return 0;
    L14:
        e = move-exception;
        e.printStackTrace();
        return 0;
    }

    public static OnGameInfoUpdatedListener getOnGameInfoUpdatedListener(int r2) {
        Cocos2dxHelperData r0 = getCocos2dxHelperData(r2);
        if (r0 != null) goto L7;
        Log.w("Cocos2dxHelper", "getOnGameInfoUpdatedListener, Cocos2dxHelperData is null, gameLauncherID: " + r2);
        return null;
    L7:
        return r0.mOnGameInfoUpdatedListener;
    }

    public static int getPid() {
        if (sPid != (-1)) goto L6;
        sPid = Process.myPid();
    L6:
        return sPid;
    }

    private static int getSDKVersionJNI() {
        return Build.VERSION.SDK_INT;
    }

    public static String getStartGameErrorMsg(int r2) {
        Cocos2dxHelperData r0 = getCocos2dxHelperData(r2);
        if (r0 != null) goto L7;
        Log.w("Cocos2dxHelper", "getStartGameErrorMsg, Cocos2dxHelperData is null, gameLauncherID: " + r2);
        return "";
    L7:
        return r0.mStartGameErrorMsg;
    }

    public static int getStartGameFailureCount() {
        return sStartGameFailureCount;
    }

    private static String getSystemVersionJNI() {
        return Build.VERSION.RELEASE;
    }

    public static int getUsedFDCount() {
        File r0 = new File("/proc/" + getPid() + "/fd");
        if (r0.exists() == true) goto L5;
    L11:
        return 0;
    L5:
        if (r0.canRead() == false) goto L11;
        if (r0.isDirectory() == false) goto L11;
        File[] r1 = r0.listFiles();
        if (r1 == null) goto L11;
        return r1.length;
    }

    public static int getUsedThreadCount() {
        File r0 = new File("/proc/" + getPid() + "/status");
        int r2 = -1;
        if (r0.exists() == true) goto L5;
    L28:
        return r2;
    L5:
        if (r0.isFile() == false) goto L28;
        if (r0.canRead() == false) goto L28;
        BufferedReader r1 = null;
        BufferedReader r3 = new BufferedReader(new InputStreamReader(new FileInputStream(r0)));     // Catch: Exception -> L22 Throwable -> L25
    L32:
        String r4 = r3.readLine();     // Catch: Throwable -> L18 Exception -> L20
        if (r4 == null) goto L16;
        if (r4.startsWith("Threads:") == false) goto L16;
        r2 = Integer.parseInt(r4.substring(8).trim());     // Catch: Throwable -> L18 Exception -> L20
    L17:
        safeClose(r3);
        goto L28
    L16:
        if (r4 != null) goto L32;
    L20:
        e = e;
        r1 = r3;
    L23:
        Log.e("Cocos2dxHelper", "getUsedThreadCount failed", e);     // Catch: Throwable -> L25
        safeClose(r1);
    L18:
        th = th;
        r1 = r3;
    L26:
        safeClose(r1);
        throw th;
    L22:
        e = e;
    L25:
        th = th;
        goto L26
    }

    private static void initAudioConfig(int r6) {
        if (sIsAudioDeviceInfoSet == false) goto L5;
        return;
    L5:
        Activity r7 = getActivity(r6);
        if (r7 != null) goto L9;
        Log.e("Cocos2dxHelper", "initAudioConfig, activity is null");
        return;
    L9:
        boolean r1 = r7.getPackageManager().hasSystemFeature("android.hardware.audio.low_latency");
        Log.i("Cocos2dxHelper", "isSupportLowLatency:" + r1);
        int r2 = 44100;
        int r3 = 192;
        AudioManager r8 = (AudioManager) r7.getSystemService("audio");
        String r4 = r8.getProperty("android.media.property.OUTPUT_SAMPLE_RATE");     // Catch: Error -> L16 Throwable -> L18
        String r9 = r8.getProperty("android.media.property.OUTPUT_FRAMES_PER_BUFFER");     // Catch: Error -> L16 Throwable -> L18
        if (r4 == null) goto L13;
        r2 = Integer.parseInt(r4);     // Catch: Error -> L16 Throwable -> L18
    L13:
        if (r9 == null) goto L20;
        r3 = Integer.parseInt(r9);     // Catch: Error -> L16 Throwable -> L18
    L20:
        Log.i("Cocos2dxHelper", "sampleRate: " + r2 + ", framesPerBuffer: " + r3);
        nativeSetAudioDeviceInfo(r1, r2, r3);
        sIsAudioDeviceInfoSet = true;
        return;
    L18:
        e = move-exception;
        Log.e("Cocos2dxHelper", e.getMessage(), e);
        goto L20
    }

    private static synchronized void initGLESVersion() {
        monitor-enter(Cocos2dxHelper.class);
    L15:
        th = move-exception;
        throw th;
    L5:
        if (sGLESVersion == (-1)) goto L7;
    L13:
        monitor-exit(Cocos2dxHelper.class);
        return;
    L7:
        if (sApplicationContext == null) goto L13;
        ConfigurationInfo r1 = ((ActivityManager) sApplicationContext.getSystemService("activity")).getDeviceConfigurationInfo();     // Catch: Throwable -> L15
        if (r1.reqGlEsVersion < 196608) goto L11;
        int r2 = 3;
    L12:
        sGLESVersion = r2;     // Catch: Throwable -> L15
        Log.w("Cocos2dxHelper", "reqGlEsVersion: 0x" + Integer.toHexString(r1.reqGlEsVersion));     // Catch: Throwable -> L15
        goto L13
    L11:
        r2 = 2;
        goto L12
    }

    public static long initOnGLThread(int r5) {
        GameLauncherUtils.printDeviceInfo();
        Cocos2dxHelperData r0 = getCocos2dxHelperData(r5);
        if (r0 != null) goto L6;
        Log.w("Cocos2dxHelper", "initOnGLThread, Cocos2dxHelperData is null, gameLauncherID: " + r5);
        return 0;
    L6:
        r0.mGLThreadID = Thread.currentThread().getId();
        Activity r3 = getActivity(r5);
        if (r3 != null) goto L10;
        Log.e("Cocos2dxHelper", "initOnGLThread, activity is null");
        return 0;
    L10:
        nativeSetClassLoader(r3.getApplicationContext().getClassLoader());
        long r1 = nativeCreateGame(r5);
        initAudioConfig(r5);
        Object r6 = sLogLevelLock;
        monitor-enter(r6);
    L18:
        th = move-exception;
        throw th;
    L13:
        if (sIsLogLevelNotified == true) goto L15;
        sIsLogLevelNotified = true;     // Catch: Throwable -> L18
        nativeSetLogLevel(sLogLevel);     // Catch: Throwable -> L18
    L15:
        monitor-exit(r6);     // Catch: Throwable -> L18
        Log.i("Cocos2dxHelper", "log level: " + sLogLevel);
        nativeSetAssetManager(r3.getApplication().getAssets());
        nativeSetGameConfigInfo(r1, r0);
        return r1;
    }

    public static void initOnUiThread(int r4, Activity r5, ICocos2dxLauncher r6, String r7, String r8, String r9, String r10, String r11, String r12, boolean r13, int r14, boolean r15, int r16, boolean r17, boolean r18, boolean r19, boolean r20, boolean r21, boolean r22, boolean r23, boolean r24, boolean r25) {
        sInstanceIndex++;
        Log.i("Cocos2dxHelper", "initOnUiThread: activity: " + r5 + ", js-instance: " + sInstanceIndex);
        if (r5 != null) goto L6;
        return;
    L6:
        if (sApplicationContext != null) goto L8;
        sApplicationContext = r5.getApplicationContext();
    L8:
        initGLESVersion();
        Cocos2dxHelperData r1 = createCocos2dxHelperInstance(r4);
        r1.mActivity = new WeakReference(r5);
        r1.mLauncher = new WeakReference(r6);
        r1.mWritablePath = ensurePathEndsWithSlash(r12);
        r1.mSharedDir = r7;
        r1.mSharedWritableDir = r8;
        r1.mGameUrl = r9;
        r1.mGamePath = r10;
        r1.mGameCacheDir = r11;
        r1.mGameWritablePath = r12;
        r1.mUseWebSocketProxy = r13;
        r1.mGameMode = r14;
        r1.mIsTransparentGLSurfaceView = r15;
        r1.mIsSeparateThread = r18;
        r1.mIsThreadInspectorEnabled = r19;
        r1.mIsOpenDebugView = r20;
        r1.mIsLocalStorageInSubThread = r21;
        r1.mIsAsyncDestroySLObject = r22;
        r1.mIsAsyncWriteV8Bytecode = r23;
        r1.mIsARGame = r24;
        r1.mIsInvalidataFrameBuffer = r25;
        if (sLogLevel != (-1)) goto L11;
        sLogLevel = r16;
    L11:
        r1.mUseWebAudio = r17;
        r1.mCocos2dxAccelerometer = new Cocos2dxAccelerometer();
        r1.mIsInitialized = true;
    }

    public static boolean isCloseLoadingViewByGame(int r0) {
        return getCocos2dxHelperData(r0).mCloseLoadingViewByGame;
    }

    public static boolean isInLogicThread(int r6) {
        Cocos2dxHelperData r0 = getCocos2dxHelperData(r6);
        if (r0 != null) goto L7;
        Log.e("Cocos2dxHelper", "isInLogicThread, Cocos2dxHelperData is null!");
        return false;
    L7:
        if (r0.mIsSeparateThread == false) goto L18;
        ICocos2dxLauncher r7 = getLauncher(r6);
        if (r7 != null) goto L11;
        return false;
    L11:
        if ((r7 instanceof Cocos2dxARLauncher) == false) goto L15;
        EngineLogic r8 = ((Cocos2dxARLauncher) r7).getEngineLogic();
    L22:
        return r8.isInLogicMainThread();
    L15:
        if ((r7 instanceof JsLauncher) == false) goto L23;
        r8 = ((JsLauncher) r7).getEngineLogic();
        goto L22
    L23:
        return false;
    L18:
        if (Thread.currentThread().getId() != r0.mGLThreadID) goto L24;
        return true;
    L24:
        return false;
    }

    public static boolean isInitialized(int r2) {
        Cocos2dxHelperData r0 = getCocos2dxHelperData(r2);
        if (r0 != null) goto L7;
        Log.w("Cocos2dxHelper", "isInitialized, Cocos2dxHelperData is null, gameLauncherID: " + r2);
        return false;
    L7:
        return r0.mIsInitialized;
    }

    public static boolean isOrientationLandscape(int r1) {
        Cocos2dxHelperData r2 = getCocos2dxHelperData(r1);
        if (r2.mScreenWidth <= r2.mScreenHeight) goto L5;
        return true;
    L5:
        return false;
    }

    public static boolean isStartGameCallbackInvoked(int r0) {
        return getCocos2dxHelperData(r0).mIsStartGameCallbackInvoked;
    }

    public static boolean isStartGameInvoked(int r0) {
        return getCocos2dxHelperData(r0).mIsStartGameInvoked;
    }

    private static boolean isThreadRender(int r1) {
        Cocos2dxHelperData r2 = getCocos2dxHelperData(r1);
        if (r2 != null) goto L7;
        Log.e("Cocos2dxHelper", "isThreadRender, Cocos2dxHelperData is null!");
        return false;
    L7:
        return r2.mIsSeparateThread;
    }

    private static void logMessageJNI(int r0, String r1, String r2) {
        Log.logMessage(r0, r1, r2);
    }

    private static native void nativeAddGameResource(int r0, String r1);

    private static native long nativeCreateGame(int r0);

    private static native void nativeEvalString(int r0, String r1);

    private static native void nativeNotifyDownloadFileFailure(int r0, int r1);

    private static native void nativeNotifyDownloadFileProgress(int r0, int r1, int r2, byte[] r3, int r4);

    private static native void nativeNotifyDownloadFileSuccess(int r0, String r1, boolean r2, int r3);

    private static native void nativeNotifyHttpConnectionFailure(int r0, String r1, int r2);

    private static native void nativeNotifyHttpConnectionResponse(int r0, int r1, String r2, byte[] r3, int r4);

    private static native void nativeNotifyNotDownloadFileRequest(int r0, int r1);

    private static native void nativeNotifyReceiveDataFromNetProxy(int r0, String r1, String r2, byte[] r3);

    private static native void nativeNotifyWebSocketOnBinaryMessage(int r0, byte[] r1, int r2);

    private static native void nativeNotifyWebSocketOnClose(int r0, String r1, int r2);

    private static native void nativeNotifyWebSocketOnError(int r0, String r1, int r2);

    private static native void nativeNotifyWebSocketOnOpen(int r0, String r1, int r2);

    private static native void nativeNotifyWebSocketOnStringMessage(int r0, String r1, int r2);

    private static native void nativeSendMessageToGame(int r0, String r1, Map<String, Object> r2, int r3);

    public static native void nativeSetAssetManager(AssetManager r0);

    private static native void nativeSetAudioDeviceInfo(boolean r0, int r1, int r2);

    public static native void nativeSetClassLoader(ClassLoader r0);

    private static native void nativeSetGameConfigInfo(long r0, Cocos2dxHelperData r2);

    private static native void nativeSetLogLevel(int r0);

    public static void notifyDownloadFileFailure(final int r1, final int r2) {
        runOnEngineLogic(r1, new AnonymousClass13(r1, r2));
    }

    public static void notifyDownloadFileProgress(final int r7, final int r8, final int r9, final byte[] r10, final int r11) {
        runOnEngineLogic(r7, new AnonymousClass14(r7, r8, r9, r10, r11));
    }

    public static void notifyDownloadFileSuccess(final int r1, final String r2, final boolean r3, final int r4) {
        runOnEngineLogic(r1, new AnonymousClass12(r1, r2, r3, r4));
    }

    private static void notifyGameReadyJNI(int r1) {
        ICocos2dxLauncher r2 = getLauncher(r1);
        if (r2 == null) goto L9;
        ICocos2dxLauncherCallback r3 = r2.getCocos2dxLauncherCallback();
        if (r3 == null) goto L7;
        r3.onGameReady();
        return;
    L7:
        Log.e("Cocos2dxHelper", "notifyGameReadyJNI, ICocos2dxLauncherCallback is null!");
        return;
    }

    public static void notifyHttpConnectionFailure(final int r1, final String r2, final int r3) {
        runOnEngineLogic(r1, new AnonymousClass11(r1, r2, r3));
    }

    public static void notifyHttpConnectionResponse(final int r7, final int r8, final String r9, final byte[] r10, final int r11) {
        runOnEngineLogic(r7, new AnonymousClass10(r7, r8, r9, r10, r11));
    }

    public static void notifyNotDownloadFileRequest(final int r1, final int r2) {
        runOnEngineLogic(r1, new AnonymousClass15(r1, r2));
    }

    public static void notifyReceiveDataFromNetProxy(final int r2, final String r3, byte[] r4, final byte[] r5) {
        final String r0 = new String(r4, "UTF-8");     // Catch: Exception -> L7
        if (isInLogicThread(r2) == false) goto L5;
        nativeNotifyReceiveDataFromNetProxy(r2, r3, r0, r5);     // Catch: Exception -> L7
    L10:
        return;
    L5:
        runOnEngineLogic(r2, new AnonymousClass4(r2, r3, r0, r5));     // Catch: Exception -> L7
    L7:
        e = move-exception;
        Log.e("Cocos2dxHelper", "notifyReceiveDataFromNetProxy, convert header to string failed!", e);
    }

    private static void notifyRuntimeReadyJNI(int r2) {
        ICocos2dxLauncher r3 = getLauncher(r2);
        if (r3 != null) goto L5;
        return;
    L5:
        if ((r3 instanceof JsLauncher) == false) goto L8;
        ((JsLauncher) r3).notifyStartRuntimeSuccess();
        return;
    L8:
        ICocos2dxLauncherCallback r0 = r3.getCocos2dxLauncherCallback();
        if (r0 == null) goto L11;
        r0.onStartRuntimeSuccess();
    L13:
        if ((r3 instanceof Cocos2dxARLauncher) == false) goto L19;
        RendererLogic r4 = ((Cocos2dxARLauncher) r3).getRendererLogic();
        if (r4 == null) goto L20;
        r4.setRuntimeReady();
        return;
    L20:
        return;
    L19:
        return;
    L11:
        Log.e("Cocos2dxHelper", "notifyRuntimeReadyJNI, ICocos2dxLauncherCallback is null!");
        goto L13
    }

    public static void notifyStartGameFailure(final int r2) {
        Cocos2dxHelperData r0 = getCocos2dxHelperData(r2);
        if (r0 != null) goto L7;
        Log.e("Cocos2dxHelper", "notifyStartGameFailure, Cocos2dxHelperData is null, gameLauncherID: " + r2);
        return;
    L7:
        if (r0.mIsStartGameCallbackInvoked == true) goto L18;
        r0.mIsStartGameCallbackInvoked = true;
        ICocos2dxLauncher r1 = getLauncher(r2);
        if (r1 != null) goto L11;
        return;
    L11:
        if ((r1 instanceof JsLauncher) == false) goto L14;
        ((JsLauncher) r1).notifyStartGameFailure(6, getStartGameErrorMsg(r2));
        return;
    L14:
        final ICocos2dxLauncherCallback r3 = r1.getCocos2dxLauncherCallback();
        if (r3 == null) goto L20;
        runOnUiThread(new AnonymousClass18(r3, r2));
        return;
    L20:
        return;
    }

    private static void notifyStartGameFailureJNI(int r1, String r2) {
        Cocos2dxHelperData r0 = getCocos2dxHelperData(r1);
        if (r0 != null) goto L6;
        Log.e("Cocos2dxHelper", "notifyStartGameFailureJNI, Cocos2dxHelperData is null, gameLauncherID: " + r1);
        return;
    L6:
        r0.mStartGameErrorMsg = r2;
    }

    public static void notifyStartGameSuccessJNI(int r3) {
        Cocos2dxHelperData r0 = getCocos2dxHelperData(r3);
        if (r0 != null) goto L7;
        Log.e("Cocos2dxHelper", "notifyStartGameSuccessJNI, Cocos2dxHelperData is null, gameLauncherID: " + r3);
        return;
    L7:
        if (r0.mIsStartGameCallbackInvoked == true) goto L18;
        r0.mIsStartGameCallbackInvoked = true;
        ICocos2dxLauncher r4 = getLauncher(r3);
        if (r4 != null) goto L11;
        return;
    L11:
        if ((r4 instanceof JsLauncher) == false) goto L14;
        ((JsLauncher) r4).notifyStartGameSuccess();
        return;
    L14:
        final ICocos2dxLauncherCallback r5 = r4.getCocos2dxLauncherCallback();
        if (r5 == null) goto L20;
        r5.onStatisticEvent(sStatisticsID, "{\"function_Id\":\"2\",\"event_time\":\"" + System.currentTimeMillis() + "\"}");
        runOnUiThread(new AnonymousClass19(r5));
        return;
    L20:
        return;
    }

    public static void notifyWebSocketOnBinaryMessage(final int r1, final byte[] r2, final int r3) {
        runOnEngineLogic(r1, new AnonymousClass7(r1, r2, r3));
    }

    public static void notifyWebSocketOnClose(final int r1, final String r2, final int r3) {
        runOnEngineLogic(r1, new AnonymousClass9(r1, r2, r3));
    }

    public static void notifyWebSocketOnError(final int r1, final String r2, final int r3) {
        runOnEngineLogic(r1, new AnonymousClass8(r1, r2, r3));
    }

    public static void notifyWebSocketOnOpen(final int r1, final String r2, final int r3) {
        runOnEngineLogic(r1, new AnonymousClass5(r1, r2, r3));
    }

    public static void notifyWebSocketOnStringMessage(final int r1, final String r2, final int r3) {
        runOnEngineLogic(r1, new AnonymousClass6(r1, r2, r3));
    }

    private static void onAddGameResourceFailureJNI(int r0, String r1, String r2) {
        ICocos2dxLauncher r3 = getLauncher(r0);
        if (r3 == null) goto L8;
        ICocos2dxLauncherCallback r4 = r3.getCocos2dxLauncherCallback();
        if (r4 == null) goto L9;
        r4.onAddGameResourceFailure(r1, r2);
        return;
    L9:
        return;
    }

    private static void onAddGameResourceSuccessJNI(int r0, String r1) {
        ICocos2dxLauncher r2 = getLauncher(r0);
        if (r2 == null) goto L8;
        ICocos2dxLauncherCallback r3 = r2.getCocos2dxLauncherCallback();
        if (r3 == null) goto L9;
        r3.onAddGameResourceSuccess(r1);
        return;
    L9:
        return;
    }

    private static void onHttpConnectionAbortJNI(int r0, int r1) {
        ICocos2dxLauncher r2 = getLauncher(r0);
        if (r2 == null) goto L9;
        ICocos2dxLauncherCallback r3 = r2.getCocos2dxLauncherCallback();
        if (r3 == null) goto L7;
        r3.onHttpConnectionAbort(r1);
        return;
    L7:
        Log.e("Cocos2dxHelper", "onHttpConnectionAbortJNI, ICocos2dxLauncherCallback is null!");
        return;
    }

    private static void onHttpConnectionSendJNI(int r10, int r11, String r12, byte[] r13, String r14, int r15, int r16, int r17, int r18) {
        ICocos2dxLauncher r0 = getLauncher(r10);
        if (r0 == null) goto L9;
        ICocos2dxLauncherCallback r1 = r0.getCocos2dxLauncherCallback();
        if (r1 == null) goto L7;
        r1.onHttpConnectionSend(r11, r12, r13, r14, r15, r16, r17, r18);
        return;
    L7:
        Log.e("Cocos2dxHelper", "onHttpConnectionSendJNI, ICocos2dxLauncherCallback is null!");
        return;
    }

    private static void onLogicBeforeLoopJNI(int r1, float r2) {
        if (isThreadRender(r1) == true) goto L6;
        Log.w("Cocos2dxHelper", "calling onLogicBeforeLoopJNI but separateThread is not open!");
        return;
    L6:
        ICocos2dxLauncher r3 = getLauncher(r1);
        if (r3 != null) goto L9;
        return;
    L9:
        if ((r3 instanceof Cocos2dxARLauncher) == false) goto L14;
        EngineLogic r4 = ((Cocos2dxARLauncher) r3).getEngineLogic();
        if (r4 == null) goto L19;
    L12:
        r4.run(r2);
        return;
    L19:
        return;
    L14:
        if ((r3 instanceof JsLauncher) == false) goto L21;
        r4 = ((JsLauncher) r3).getEngineLogic();
        if (r4 != null) goto L12;
        return;
    }

    private static void onLogicStartJNI(int r1) {
        if (isThreadRender(r1) == true) goto L6;
        Log.w("Cocos2dxHelper", "calling onLogicStartJNI but separateThread is not open!");
        return;
    L6:
        ICocos2dxLauncher r2 = getLauncher(r1);
        if (r2 != null) goto L9;
        return;
    L9:
        if ((r2 instanceof Cocos2dxARLauncher) == false) goto L14;
        EngineLogic r3 = ((Cocos2dxARLauncher) r2).getEngineLogic();
        if (r3 == null) goto L19;
    L12:
        r3.onStart();
        return;
    L19:
        return;
    L14:
        if ((r2 instanceof JsLauncher) == false) goto L21;
        r3 = ((JsLauncher) r2).getEngineLogic();
        if (r3 != null) goto L12;
        return;
    }

    private static void onNotifyNetProxySendDataJNI(int r2, String r3, String r4, byte[] r5) {
        ICocos2dxLauncher r6 = getLauncher(r2);
        if (r6 == null) goto L14;
        ICocos2dxLauncherCallback r7 = r6.getCocos2dxLauncherCallback();
        if (r7 != null) goto L12;
        Log.e("Cocos2dxHelper", "onNotifyNetProxySendDataJNI, ICocos2dxLauncherCallback is null!");
        return;
    L12:
        r7.onNotifyNetProxySendData(r3, r4.getBytes("UTF-8"), r5);     // Catch: Exception -> L8
        return;
    L8:
        e = move-exception;
        Log.e("Cocos2dxHelper", "onNotifyNetProxySendDataJNI convert (" + r4 + ") failed!", e);
        return;
    }

    public static void onPause(int r2) {
        Cocos2dxHelperData r0 = getCocos2dxHelperData(r2);
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.mAccelerometerEnabled == false) goto L11;
        Cocos2dxAccelerometer r1 = r0.mCocos2dxAccelerometer;
        if (r1 == null) goto L12;
        r1.disable(r2);
        return;
    L12:
        return;
    }

    public static void onResume(int r2) {
        Cocos2dxHelperData r0 = getCocos2dxHelperData(r2);
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.mAccelerometerEnabled == false) goto L11;
        Cocos2dxAccelerometer r1 = r0.mCocos2dxAccelerometer;
        if (r1 == null) goto L12;
        r1.enable(r2);
        return;
    L12:
        return;
    }

    private static void onStatisticEventJNI(int r0, String r1, String r2) {
        ICocos2dxLauncher r3 = getLauncher(r0);
        if (r3 == null) goto L9;
        ICocos2dxLauncherCallback r4 = r3.getCocos2dxLauncherCallback();
        if (r4 == null) goto L7;
        r4.onStatisticEvent(r1, r2);
        return;
    L7:
        Log.e("Cocos2dxHelper", "onStatisticEventJNI, ICocos2dxLauncherCallback is null!");
        return;
    }

    private static void onTryDownloadFileJNI(int r0, String r1, int r2) {
        ICocos2dxLauncher r3 = getLauncher(r0);
        if (r3 == null) goto L9;
        ICocos2dxLauncherCallback r4 = r3.getCocos2dxLauncherCallback();
        if (r4 == null) goto L7;
        r4.onTryDownloadFile(r1, r2);
        return;
    L7:
        Log.e("Cocos2dxHelper", "onTryDownloadFileJNI, ICocos2dxLauncherCallback is null!");
        return;
    }

    private static void onWebSocketRequestCloseJNI(int r0, int r1) {
        ICocos2dxLauncher r2 = getLauncher(r0);
        if (r2 == null) goto L9;
        ICocos2dxLauncherCallback r3 = r2.getCocos2dxLauncherCallback();
        if (r3 == null) goto L7;
        r3.onWebSocketRequestClose(r1);
        return;
    L7:
        Log.e("Cocos2dxHelper", "onWebSocketRequestOpenJNI, ICocos2dxLauncherCallback is null!");
        return;
    }

    private static void onWebSocketRequestOpenJNI(int r0, String r1, String r2, int r3) {
        ICocos2dxLauncher r4 = getLauncher(r0);
        if (r4 == null) goto L9;
        ICocos2dxLauncherCallback r5 = r4.getCocos2dxLauncherCallback();
        if (r5 == null) goto L7;
        r5.onWebSocketRequestOpen(r1, r2, r3);
        return;
    L7:
        Log.e("Cocos2dxHelper", "onWebSocketRequestOpenJNI, ICocos2dxLauncherCallback is null!");
        return;
    }

    private static void onWebSocketRequestSendBinaryJNI(int r0, byte[] r1, int r2) {
        ICocos2dxLauncher r3 = getLauncher(r0);
        if (r3 == null) goto L9;
        ICocos2dxLauncherCallback r4 = r3.getCocos2dxLauncherCallback();
        if (r4 == null) goto L7;
        r4.onWebSocketRequestSendBinary(r1, r2);
        return;
    L7:
        Log.e("Cocos2dxHelper", "onWebSocketRequestOpenJNI, ICocos2dxLauncherCallback is null!");
        return;
    }

    private static void onWebSocketRequestSendStringJNI(int r0, String r1, int r2) {
        ICocos2dxLauncher r3 = getLauncher(r0);
        if (r3 == null) goto L9;
        ICocos2dxLauncherCallback r4 = r3.getCocos2dxLauncherCallback();
        if (r4 == null) goto L7;
        r4.onWebSocketRequestSendString(r1, r2);
        return;
    L7:
        Log.e("Cocos2dxHelper", "onWebSocketRequestOpenJNI, ICocos2dxLauncherCallback is null!");
        return;
    }

    private static void openDebugViewJNI(int r2) {
        ICocos2dxLauncher r0 = getLauncher(r2);
        if ((r0 instanceof JsLauncher) == false) goto L6;
        ((JsLauncher) r0).openDebugView();
        return;
    L6:
        Cocos2dxHelperData r1 = getCocos2dxHelperData(r2);
        if (r1 != null) goto L10;
        Log.w("Cocos2dxHelper", "openDebugViewJNI, Cocos2dxHelperData is null, gameLauncherID: " + r2);
        return;
    L10:
        OnGameInfoUpdatedListener r3 = r1.mOnGameInfoUpdatedListener;
        if (r3 == null) goto L14;
        r3.onOpenDebugView();
        return;
    }

    public static void recordStartGameFailure() {
        sStartGameFailureCount++;
    }

    public static void registerBatteryLevelReceiver(Context r3) {
        if (sBatteryReceiver != null) goto L5;
        Log.i("Cocos2dxHelper", "registerBatteryLevelReceiver");
        BatteryReceiver r0 = new BatteryReceiver(null);
        sBatteryReceiver = r0;
        sBatteryReceiver.setBatteryLevelByIntent(r3.registerReceiver(r0, new IntentFilter("android.intent.action.BATTERY_CHANGED")));
    L5:
        sBatteryReceiverRegisterCount++;
    }

    private static void reportExceptionJNI(int r6, int r7, String r8, String r9, String r10, String r11) {
        ICocos2dxLauncher r12 = getLauncher(r6);
        if (r12 == null) goto L9;
        ICocos2dxLauncherCallback r0 = r12.getCocos2dxLauncherCallback();
        if (r0 == null) goto L7;
        r0.onReportException(r7, r8, r9, r10, r11);
        return;
    L7:
        Log.e("Cocos2dxHelper", "reportExceptionJNI, ICocos2dxLauncherCallback is null!");
        return;
    }

    private static void reportScriptExceptionJNI(int r6, String r7, String r8, String r9) {
        ICocos2dxLauncher r10 = getLauncher(r6);
        if (r10 == null) goto L9;
        ICocos2dxLauncherCallback r0 = r10.getCocos2dxLauncherCallback();
        if (r0 == null) goto L7;
        r0.onReportException(0, r7, r8, r9, "");
        return;
    L7:
        Log.e("Cocos2dxHelper", "reportScriptExceptionJNI, ICocos2dxLauncherCallback is null!");
        return;
    }

    public static void runOnEngineLogic(int r5, Runnable r6) {
        Cocos2dxHelperData r0 = getCocos2dxHelperData(r5);
        if (r0 != null) goto L7;
        Log.e("Cocos2dxHelper", "runOnEngineLogic, Cocos2dxHelperData is null!");
        return;
    L7:
        if (r0.mIsSeparateThread == false) goto L9;
        ICocos2dxLauncher r7 = getLauncher(r5);
        if (r7 != null) goto L16;
        String r8 = "runOnEngineLogic, launcher is null!";
    L28:
        Log.e("Cocos2dxHelper", r8);
        return;
    L16:
        if ((r7 instanceof Cocos2dxARLauncher) == false) goto L22;
        EngineLogic r9 = ((Cocos2dxARLauncher) r7).getEngineLogic();
        if (r9 == null) goto L20;
    L19:
        r9.queueEvent(r6);
        return;
    L20:
        r8 = "runOnEngineLogic, Cocos2dxARLauncher, EngineLogic is null!";
        goto L28
    L22:
        if ((r7 instanceof JsLauncher) == false) goto L32;
        r9 = ((JsLauncher) r7).getEngineLogic();
        if (r9 != null) goto L19;
        r8 = "runOnEngineLogic, JsLauncher, EngineLogic is null!";
        goto L28
    L32:
        return;
    L9:
        if (r0.mGLThreadID != Thread.currentThread().getId()) goto L11;
        r6.run();
        return;
    L11:
        runOnGLThreadWithHelperData(r0, r6);
    }

    private static void runOnGLThreadWithHelperData(Cocos2dxHelperData r2, Runnable r3) {
        WeakReference<ICocos2dxLauncher> r4 = r2.mLauncher;
        if (r4 == null) goto L5;
        ICocos2dxLauncher r5 = r4.get();
    L7:
        if (r5 != null) goto L9;
        String r6 = "runOnGLThread, launcher is null!";
    L21:
        Log.e("Cocos2dxHelper", r6);
        return;
    L9:
        if ((r5 instanceof Cocos2dxARLauncher) == false) goto L15;
        RendererLogic r7 = ((Cocos2dxARLauncher) r5).getRendererLogic();
        if (r7 == null) goto L13;
        r7.queueGLEvent(r3);
        return;
    L13:
        r6 = "argame, runOnGLThread rendererLogic is null";
        goto L21
    L15:
        if ((r5 instanceof JsLauncher) == false) goto L24;
        IJsEngineBridge r8 = ((JsLauncher) r5).getGameEngineBridge();
        if (r8 == null) goto L19;
        r8.postToGlThread(r3);
        return;
    L19:
        r6 = "runOnGLThread, IJsEngineBridge is null!";
        goto L21
    L24:
        return;
    L5:
        r5 = null;
        goto L7
    }

    public static void runOnUiThread(Runnable r0) {
        YYRtExecutor.postToMain(r0);
    }

    public static void safeClose(Closeable r2) {
        r2.close();     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        Log.e("Cocos2dxHelper", "safeClose failed", e);
    }

    private static void sendMessageToAppJNI(final int r1, final String r2, final Map<String, Object> r3, final int r4) {
        if (TextUtils.isEmpty(r2) == false) goto L6;
        Log.e("Cocos2dxHelper", "sendMessageToAppJNI, type is null!");
        return;
    L6:
        runOnUiThread(new AnonymousClass17(r1, r2, r3, r4));
    }

    private static Object sendMessageToAppSyncJNI(int r2, String r3, Map<String, Object> r4, int r5) {
        if (TextUtils.isEmpty(r3) == false) goto L6;
        Log.e("Cocos2dxHelper", "sendMessageToAppSyncJNI, type is null!");
        return null;
    L6:
        ICocos2dxLauncher r6 = getLauncher(r2);
        if (r6 == null) goto L12;
        ICocos2dxLauncherCallback r7 = r6.getCocos2dxLauncherCallback();
        if (r7 == null) goto L12;
        return r7.onReceiveMessageSync(r3, r4, r5);
    L12:
        return null;
    }

    public static void sendMessageToGame(final int r1, final String r2, final Map<String, Object> r3, final int r4) {
        runOnEngineLogic(r1, new AnonymousClass1(r1, r2, r3, r4));
    }

    private static void setAccelerometerIntervalJNI(int r1, float r2) {
        Cocos2dxHelperData r0 = getCocos2dxHelperData(r1);
        if (r0 != null) goto L6;
        Log.w("Cocos2dxHelper", "setAccelerometerIntervalJNI, Cocos2dxHelperData is null, gameLauncherID: " + r1);
        return;
    L6:
        Cocos2dxAccelerometer r3 = r0.mCocos2dxAccelerometer;
        if (r3 == null) goto L10;
        r3.setInterval(r1, r2);
        return;
    }

    private static void setCloseLoadingViewByGameJNI(int r1) {
        getCocos2dxHelperData(r1).mCloseLoadingViewByGame = true;
    }

    public static synchronized void setGLESVersion(int r3) {
        monitor-enter(Cocos2dxHelper.class);
        Log.w("Cocos2dxHelper", "setGLESVersion: " + r3);     // Catch: Throwable -> L7
        sGLESVersion = r3;     // Catch: Throwable -> L7
        monitor-exit(Cocos2dxHelper.class);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public static void setGameConfigOnGLThread(long r1, int r3) {
        Cocos2dxHelperData r0 = getCocos2dxHelperData(r3);
        if (r0 != null) goto L6;
        Log.w("Cocos2dxHelper", "reInitOnGLThread, Cocos2dxHelperData is null, gameLauncherID: " + r3);
        return;
    L6:
        nativeSetGameConfigInfo(r1, r0);
    }

    private static void setGameInfoDebugViewTextJNI(int r1, int r2, String r3) {
        Cocos2dxHelperData r0 = getCocos2dxHelperData(r1);
        if (r0 != null) goto L6;
        Log.w("Cocos2dxHelper", "setGameInfoDebugViewTextJNI, Cocos2dxHelperData is null, gameLauncherID: " + r1);
        return;
    L6:
        OnGameInfoUpdatedListener r4 = r0.mOnGameInfoUpdatedListener;
        if (r4 == null) goto L10;
        r4.onGameInfoUpdated(r2, r3);
        return;
    }

    private static void setJSBInvocationCountJNI(int r1, int r2) {
        Cocos2dxHelperData r0 = getCocos2dxHelperData(r1);
        if (r0 != null) goto L6;
        Log.w("Cocos2dxHelper", "setJSBInvocationCountJNI, Cocos2dxHelperData is null, gameLauncherID: " + r1);
        return;
    L6:
        OnGameInfoUpdatedListener r3 = r0.mOnGameInfoUpdatedListener;
        if (r3 == null) goto L10;
        r3.onJSBInvocationCountUpdated(r2);
        return;
    }

    private static void setKeepScreenOnJNI(final int r1, final boolean r2) {
        runOnUiThread(new AnonymousClass16(r1, r2));
    }

    public static void setOnGameInfoUpdatedListener(int r1, OnGameInfoUpdatedListener r2) {
        Cocos2dxHelperData r0 = getCocos2dxHelperData(r1);
        if (r0 != null) goto L6;
        Log.w("Cocos2dxHelper", "setOnGameInfoUpdatedListener, Cocos2dxHelperData is null, gameLauncherID: " + r1);
        return;
    L6:
        r0.mOnGameInfoUpdatedListener = r2;
    }

    public static void setStartGameInvoked(int r1) {
        getCocos2dxHelperData(r1).mIsStartGameInvoked = true;
    }

    private static void setVibratorInThreadJNI(int r1, boolean r2) {
        Cocos2dxHelperData r0 = getCocos2dxHelperData(r1);
        if (r0 != null) goto L6;
        Log.e("Cocos2dxHelper", "setVibratorInThreadJNI, cocos2dxHelperData is null, gameLauncherID: " + r1);
        return;
    L6:
        r0.mVibratorInThread = r2;
    }

    public static void unregisterBatteryLevelReceiver(Context r2) {
        int r0 = sBatteryReceiverRegisterCount - 1;
        sBatteryReceiverRegisterCount = r0;
        if (r0 != 0) goto L16;
        Log.i("Cocos2dxHelper", "unregisterBatteryLevelReceiver");
        if (r2 != null) goto L14;
    L12:
        sBatteryReceiver = null;
        return;
    L14:
        BatteryReceiver r1 = sBatteryReceiver;     // Catch: Exception -> L10
        if (r1 == null) goto L12;
        r2.unregisterReceiver(r1);     // Catch: Exception -> L10
    L10:
        e = move-exception;
        Log.e("Cocos2dxHelper", "unregisterBatteryLevelReceiver failed!", e);
        goto L12
    }

    private static void vibrateWithPatternJNI(int r4, int[] r5, int r6) {
        Cocos2dxHelperData r0 = getCocos2dxHelperData(r4);
        if (r0 != null) goto L7;
        StringBuilder r7 = new StringBuilder();
        String r8 = "vibrateWithPatternJNI, cocos2dxHelperData is null, gameLauncherID: ";
    L5:
        r7.append(r8);
        r7.append(r4);
        Log.e("Cocos2dxHelper", r7.toString());
        return;
    L7:
        Activity r2 = getActivity(r4);
        if (r2 != null) goto L10;
        r7 = new StringBuilder();
        r8 = "vibrateWithPatternJNI, activity is null, gameLauncherID: ";
        goto L5
    L10:
        Vibrator r3 = (Vibrator) r2.getSystemService("vibrator");
        if (r3 != null) goto L13;
    L15:
        Log.w("Cocos2dxHelper", "vibrateWithPatternJNI, vibrator is null, gameLauncherID: " + r4);
        return;
    L13:
        if (r6 != (-1)) goto L15;
        r0.getVibratorInterface(r4, r3).vibrateWithPattern(r5, r6);
    }
}
