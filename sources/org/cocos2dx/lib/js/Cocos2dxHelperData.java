package org.cocos2dx.lib.js;

import android.app.Activity;
import android.os.Vibrator;
import com.yy.base.taskexecutor.hook.f;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import org.cocos2dx.lib.ICocos2dxLauncher;
import org.cocos2dx.lib.js.adaptervibrator.VibratorInterface;
import org.cocos2dx.lib.js.adaptervibrator.VibratorNormal;
import org.cocos2dx.lib.js.adaptervibrator.VibratorThread;

/* JADX INFO: loaded from: classes12.dex */
public class Cocos2dxHelperData {
    public boolean isEnableRestart;
    public boolean mAccelerometerEnabled;
    public WeakReference<Activity> mActivity;
    public boolean mCloseLoadingViewByGame;
    public Cocos2dxAccelerometer mCocos2dxAccelerometer;
    public Cocos2dxDatabase mDatabase;
    public float[] mDeviceMotionValues;
    public WeakReference<Cocos2dxEditBox> mEditBox;
    public int mFpsLimit;
    public long mGLThreadID;
    public String mGameCacheDir;
    public int mGameMode;
    public String mGameName;
    public String mGamePath;
    public String mGameUrl;
    public String mGameWritablePath;
    public boolean mIsARGame;
    public boolean mIsAsyncDestroySLObject;
    public boolean mIsAsyncWriteV8Bytecode;
    public boolean mIsFixFileHashConflict;
    public boolean mIsInitialized;
    public boolean mIsInvalidataFrameBuffer;
    public boolean mIsLocalStorageInSubThread;
    public boolean mIsLocalStorageInited;
    public boolean mIsOpenDebugView;
    public boolean mIsSeparateThread;
    public boolean mIsStartGameCallbackInvoked;
    public boolean mIsStartGameInvoked;
    public boolean mIsThreadInspectorEnabled;
    public boolean mIsTransparentGLSurfaceView;
    public WeakReference<ICocos2dxLauncher> mLauncher;
    public Cocos2dxHelper.OnGameInfoUpdatedListener mOnGameInfoUpdatedListener;
    public int mScreenHeight;
    public int mScreenWidth;
    public String mSharedDir;
    public String mSharedWritableDir;
    public Map<String, Object> mStartGameConfigCache;
    public String mStartGameErrorMsg;
    public boolean mStopHandleTouchAndKeyEvents;
    public boolean mUseWebAudio;
    public boolean mUseWebSocketProxy;
    public boolean mVibratorInThread;
    public VibratorInterface mVibratorInterfaceNoraml;
    public VibratorInterface mVibratorInterfaceThread;
    public String mWritablePath;
    public boolean useTextureView;

    public Cocos2dxHelperData() {
        this.mGLThreadID = -1;
        this.mIsLocalStorageInited = false;
        this.mIsLocalStorageInSubThread = true;
        this.mIsAsyncDestroySLObject = true;
        this.mIsAsyncWriteV8Bytecode = true;
        this.mGameMode = -1;
        this.mUseWebSocketProxy = false;
        this.mIsTransparentGLSurfaceView = false;
        this.mUseWebAudio = false;
        this.mIsInitialized = false;
        this.mDeviceMotionValues = new float[9];
        this.mCloseLoadingViewByGame = false;
        this.mIsStartGameCallbackInvoked = false;
        this.mIsSeparateThread = false;
        this.mVibratorInThread = true;
        this.mVibratorInterfaceNoraml = null;
        this.mVibratorInterfaceThread = null;
        this.mIsThreadInspectorEnabled = false;
        this.mIsStartGameInvoked = false;
        this.mIsOpenDebugView = false;
        this.mIsARGame = false;
        this.mIsInvalidataFrameBuffer = false;
        this.mScreenWidth = 0;
        this.mScreenHeight = 0;
        this.mStopHandleTouchAndKeyEvents = false;
        this.mFpsLimit = 60;
        this.isEnableRestart = false;
        this.mIsFixFileHashConflict = false;
        this.mStartGameConfigCache = new HashMap();
    }

    public void endVibrator() {
        VibratorInterface r0 = this.mVibratorInterfaceNoraml;
        if (r0 == null) goto L5;
        r0.end();
        this.mVibratorInterfaceNoraml = null;
    L5:
        VibratorInterface r1 = this.mVibratorInterfaceThread;
        if (r1 == null) goto L9;
        r1.end();
        this.mVibratorInterfaceThread = null;
        return;
    }

    public Map<String, Object> getStartGameConfigCache() {
        return this.mStartGameConfigCache;
    }

    public VibratorInterface getVibratorInterface(int r1, Vibrator r2) {
        if (this.mVibratorInThread == false) goto L10;
        if (this.mVibratorInterfaceThread != null) goto L8;
        VibratorThread r3 = new VibratorThread(r2);
        this.mVibratorInterfaceThread = r3;
        f.h(r3, "\u200borg.cocos2dx.lib.js.Cocos2dxHelperData").start();
    L8:
        return this.mVibratorInterfaceThread;
    L10:
        if (this.mVibratorInterfaceNoraml != null) goto L13;
        this.mVibratorInterfaceNoraml = new VibratorNormal(r2);
    L13:
        return this.mVibratorInterfaceNoraml;
    }

    public void putConfigToCache(Map<String, Object> r2) {
        this.mStartGameConfigCache.putAll(r2);
    }

    public void setGamePath(String r1) {
        this.mGamePath = r1;
    }
}
