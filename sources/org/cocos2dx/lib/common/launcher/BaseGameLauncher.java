package org.cocos2dx.lib.common.launcher;

import android.app.Activity;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import org.cocos2dx.lib.ICocos2dxLauncher;
import org.cocos2dx.lib.ICocos2dxLauncherCallback;
import org.cocos2dx.lib.Log;
import org.cocos2dx.lib.common.IGameEngineBridge;
import org.cocos2dx.lib.common.LauncherStage;
import org.cocos2dx.lib.common.LauncherStageObserver;

/* JADX INFO: loaded from: classes12.dex */
public abstract class BaseGameLauncher<T extends IGameEngineBridge> implements ICocos2dxLauncher, ILauncherEnvContext {
    public WeakReference<Activity> mActivity;
    public int mCurRestartTime;
    public volatile byte mCurrentStage;
    public boolean mEnableRestart;
    public T mEngineBridge;
    public String mGameId;
    public IGameStageCallbackInterceptor mGameStageCallbackInterceptor;
    public ICocos2dxLauncherCallback mLauncherCallback;
    public int mLauncherId;
    public String mLogTag;
    private final CopyOnWriteArrayList<LauncherStageObserver> stageObservers;

    public BaseGameLauncher() {
        this.mCurrentStage = 0;
        this.mLogTag = initLogTag();
        this.stageObservers = new CopyOnWriteArrayList();
        this.mLauncherId = -1;
        this.mCurRestartTime = 0;
        this.mEnableRestart = false;
    }

    @Override // org.cocos2dx.lib.common.launcher.ILauncherEnvContext
    public void addLauncherStageObserver(LauncherStageObserver r1) {
        addStageObserver(r1);
    }

    public void addStageObserver(LauncherStageObserver r2) {
        this.stageObservers.add(r2);
    }

    @Override // org.cocos2dx.lib.common.launcher.ILauncherEnvContext
    public Activity getActivity() {
        WeakReference<Activity> r0 = this.mActivity;
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.get();
    }

    @Override // org.cocos2dx.lib.ICocos2dxLauncher
    public ICocos2dxLauncherCallback getCocos2dxLauncherCallback() {
        return this.mLauncherCallback;
    }

    public IGameStageCallbackInterceptor getGameStageCallbackInterceptor() {
        return this.mGameStageCallbackInterceptor;
    }

    @Override // org.cocos2dx.lib.common.launcher.ILauncherEnvContext
    public ICocos2dxLauncherCallback getLauncherCallback() {
        return getCocos2dxLauncherCallback();
    }

    @Override // org.cocos2dx.lib.common.launcher.ILauncherEnvContext
    public int getLauncherId() {
        return this.mLauncherId;
    }

    public void initLauncher(int r2, Activity r3) {
        this.mActivity = new WeakReference(r3);
        this.mLauncherId = r2;
        this.mLogTag = initLogTag();
    }

    public String initLogTag() {
        return "BaseGameLauncher";
    }

    public boolean isEnableRestart(Activity r4) {
        if (r4.isDestroyed() == false) goto L5;
    L15:
        Log.i(this.mLogTag, "isEnableRestart:activity is finish");
        return false;
    L5:
        if (r4.isFinishing() == true) goto L15;
        Log.i(this.mLogTag, "isEnableRestart:" + this.mEnableRestart + ";curRestartTime:" + this.mCurRestartTime + ";curStage:" + this.mCurrentStage);
        if (this.mEnableRestart == true) goto L10;
        return false;
    L10:
        if (this.mCurRestartTime < 2) goto L12;
        return false;
    L12:
        if (isInRestartStage() == false) goto L19;
        return true;
    L19:
        return false;
    }

    public boolean isInRestartStage() {
        return matchStage(new byte[]{1, 4, 6});
    }

    public boolean matchAndUpdateStage(byte r4, byte r5) {
        if (this.mCurrentStage != r4) goto L6;
        updateLauncherStage(r5);
        return true;
    L6:
        Log.d(this.mLogTag, "stage not match, expected" + r4 + " and target:" + r5);
        return false;
    }

    public boolean matchStage(byte... r6) {
        int r0 = r6.length;
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L9;
        if (r6[r2] == this.mCurrentStage) goto L6;
        r2 = r2 + 1;
        goto L3
    L6:
        return true;
    L9:
        return false;
    }

    @Override // org.cocos2dx.lib.ICocos2dxLauncher
    public void setCocos2dxLauncherCallback(ICocos2dxLauncherCallback r1) {
        this.mLauncherCallback = r1;
    }

    public synchronized void updateLauncherStage(byte r4) {
        monitor-enter(this);
    L14:
        th = move-exception;
        throw th;
    L4:
        if (r4 == this.mCurrentStage) goto L10;
        Log.i(this.mLogTag, "onLauncherStageChanged:" + LauncherStage.getStageString(r4));     // Catch: Throwable -> L14
        this.mCurrentStage = r4;     // Catch: Throwable -> L14
        Iterator<LauncherStageObserver> r0 = this.stageObservers.iterator();     // Catch: Throwable -> L14
    L7:
        if (r0.hasNext() == false) goto L10;
        r0.next().onStageChange(r4);     // Catch: Throwable -> L14
    L10:
        if (r4 != 8) goto L12;
        this.stageObservers.clear();     // Catch: Throwable -> L14
    L12:
        monitor-exit(this);
    }
}
