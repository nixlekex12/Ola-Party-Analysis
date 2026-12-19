package com.metabolt.view;

import android.R;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.media.ImageReader;
import android.os.Handler;
import android.os.Looper;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.metabolt.log.MetaBoltLog;
import com.unity3d.player.IUnityPlayerLifecycleEvents;
import com.unity3d.player.UnityPlayer;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes4.dex */
public class UnityPlayerMgr implements IUnityPlayerLifecycleEvents, SurfaceHolder.Callback {

    @SuppressLint({"StaticFieldLeak"})
    private static volatile UnityPlayerMgr mUnityPlayerManager;
    private ApplicationLifecycleCaller mAppLifecycleCaller;
    private AvatarControlView mAvatarControlView;
    private FrameLayout mControlViewLayout;
    private Method mDisplayChangedMethod;
    private WeakReference<Activity> mHolderActivityRef;
    private LinearLayout mHolderLayout;
    private ImageReader mImageReader;
    private SurfaceView mInnerSurfaceView;
    private Handler mMainHandler;
    private UnityPlayer mUnityPlayer;
    protected AtomicBoolean mUnityPlayerActive;
    private FrameLayout mUnityPlayerLayout;
    protected AtomicInteger mUnityPlayerState;

    static {
    }

    private UnityPlayerMgr() {
        this.mUnityPlayerState = new AtomicInteger(0);
        this.mUnityPlayerActive = new AtomicBoolean(false);
        this.mUnityPlayer = null;
        this.mUnityPlayerLayout = null;
        this.mAvatarControlView = null;
        this.mControlViewLayout = null;
        this.mHolderActivityRef = null;
        this.mMainHandler = new Handler(Looper.getMainLooper());
        Method r1 = UnityPlayer.class.getDeclaredMethod("updateDisplayInternal", new Class[]{Integer.TYPE, Surface.class});     // Catch: NoSuchMethodException -> L5
        this.mDisplayChangedMethod = r1;     // Catch: NoSuchMethodException -> L5
        r1.setAccessible(true);     // Catch: NoSuchMethodException -> L5
        return;
    L5:
        e = move-exception;
        e.printStackTrace();
        this.mDisplayChangedMethod = null;
    }

    static /* synthetic */ AvatarControlView access$000(UnityPlayerMgr r0) {
        return r0.mAvatarControlView;
    }

    static /* synthetic */ AvatarControlView access$002(UnityPlayerMgr r0, AvatarControlView r1) {
        r0.mAvatarControlView = r1;
        return r1;
    }

    static /* synthetic */ WeakReference access$100(UnityPlayerMgr r0) {
        return r0.mHolderActivityRef;
    }

    static /* synthetic */ FrameLayout access$200(UnityPlayerMgr r0) {
        return r0.mControlViewLayout;
    }

    static /* synthetic */ LinearLayout access$300(UnityPlayerMgr r0) {
        return r0.mHolderLayout;
    }

    private Activity findActivity(Context r3) {
        if (r3 != null) goto L6;
        return null;
    L6:
        if ((r3 instanceof ContextWrapper) == false) goto L11;
        if ((r3 instanceof Activity) == true) goto L11;
        r3 = ((ContextWrapper) r3).getBaseContext();
    L11:
        if ((r3 instanceof Activity) == true) goto L13;
        return null;
    L13:
        return (Activity) r3;
    }

    private void initUnityPlayer(Activity r5) {
        if (r5 != null) goto L4;
        return;
    L4:
        if (this.mUnityPlayer != null) goto L8;
        UnityPlayer r0 = new UnityPlayer(r5, this);
        this.mUnityPlayer = r0;
        this.mUnityPlayer.init(r0.getSettings().getInt("gles_mode", 1), false);
        this.mUnityPlayer.windowFocusChanged(true);
        MetaBoltLog.info("UnityPlayerMgr", "UnityPlayer.init setupMainSurface with " + r5);
        return;
    }

    public static UnityPlayerMgr instance() {
        if (mUnityPlayerManager != null) goto L6;
        mUnityPlayerManager = new UnityPlayerMgr();
    L6:
        return mUnityPlayerManager;
    }

    private void registerLifecycleCallbacks(Application r3) {
        if (this.mAppLifecycleCaller != null) goto L6;
        ApplicationLifecycleCaller r0 = new ApplicationLifecycleCaller(r3, instance());
        this.mAppLifecycleCaller = r0;
        r3.registerActivityLifecycleCallbacks(r0);
        return;
    }

    private void setUnityHolderActivity(Activity r5) {
        FrameLayout r0 = new FrameLayout(r5);
        this.mUnityPlayerLayout = r0;
        r0.setLayoutParams(new FrameLayout.LayoutParams(5, 9));
        this.mUnityPlayerLayout.addView(this.mUnityPlayer);
        FrameLayout r1 = new FrameLayout(r5);
        this.mControlViewLayout = r1;
        r1.setLayoutParams(new FrameLayout.LayoutParams(5, 9));
        LinearLayout r2 = new LinearLayout(r5);
        this.mHolderLayout = r2;
        r2.setOrientation(1);
        this.mHolderLayout.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        this.mHolderLayout.addView(this.mUnityPlayerLayout);
        this.mUnityPlayerLayout.bringToFront();
        this.mHolderLayout.addView(this.mControlViewLayout);
        this.mControlViewLayout.bringToFront();
        ((ViewGroup) ((ViewGroup) r5.findViewById(R.id.content)).getChildAt(0)).addView(this.mHolderLayout);
        MetaBoltLog.info("UnityPlayerMgr", "UnityPlayer.init setUnityOnActivity with " + r5);
    }

    private void unregisterLifecycleCallbacks(Application r2) {
        this.mAppLifecycleCaller.release();
        r2.unregisterActivityLifecycleCallbacks(this.mAppLifecycleCaller);
        this.mAppLifecycleCaller = null;
    }

    public synchronized void UnitySendMessage(String r3, String r4, String r5) {
        monitor-enter(this);
        boolean r0 = instance().getPlayerActive();     // Catch: Throwable -> L10
        int r1 = instance().getPlayerState();     // Catch: Throwable -> L10
        if (r0 == true) goto L6;
    L8:
        monitor-exit(this);
        return;
    L6:
        if (r1 != 1) goto L8;
        UnityPlayer.UnitySendMessage(r3, r4, r5);     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        throw th;
    }

    public void addControlView() {
        if (this.mAvatarControlView != null) goto L6;
        this.mMainHandler.post(new AnonymousClass2(this));
        return;
    }

    public void changeMainView() {
        if (this.mUnityPlayer.getChildCount() <= 0) goto L8;
        MetaBoltLog.warn("UnityPlayerMgr", "Force UnityPlayer MainView.");
        this.mUnityPlayer.removeAllViews();
        if (this.mInnerSurfaceView != null) goto L9;
        SurfaceView r1 = new SurfaceView(this.mHolderActivityRef.get());
        this.mInnerSurfaceView = r1;
        r1.getHolder().setFormat(1);
        this.mInnerSurfaceView.getHolder().addCallback(this);
        this.mUnityPlayer.addView(this.mInnerSurfaceView);
        this.mInnerSurfaceView.setZOrderOnTop(true);
        this.mInnerSurfaceView.setZOrderMediaOverlay(true);
        return;
    L9:
        return;
    }

    public synchronized boolean displayChanged(int r6, Surface r7) {
        monitor-enter(this);
        UnityPlayer r0 = this.mUnityPlayer;     // Catch: Throwable -> L21
        if (r0 != null) goto L8;
        monitor-exit(this);
        return false;
    L8:
        Method r2 = this.mDisplayChangedMethod;     // Catch: Throwable -> L21
        if (r2 != null) goto L24;
        boolean r8 = r0.displayChanged(r6, r7);     // Catch: Throwable -> L21
        monitor-exit(this);
        return r8;
    L24:
        r2.invoke(r0, new Object[]{Integer.valueOf(r6), r7});     // Catch: Exception -> L14 Throwable -> L21
        monitor-exit(this);
        return true;
    L14:
        e = move-exception;
        e.printStackTrace();     // Catch: Throwable -> L21
        return this.mUnityPlayer.displayChanged(r6, r7);
    L21:
        th = move-exception;
        throw th;
    }

    public synchronized boolean getPlayerActive() {
        monitor-enter(this);
        boolean r0 = this.mUnityPlayerActive.get();     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    public synchronized int getPlayerState() {
        monitor-enter(this);
        int r0 = this.mUnityPlayerState.get();     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    public int initHolder(Context r5) {
        WeakReference<Activity> r0 = this.mHolderActivityRef;
        if (r0 != null) goto L5;
    L13:
        MetaBoltLog.info("UnityPlayerMgr", "checkFirstActivity: " + r5);
        Activity r6 = findActivity(r5);
        if (r6 == null) goto L16;
        this.mMainHandler = new Handler(r6.getMainLooper());
        this.mHolderActivityRef = new WeakReference(r6);
        registerLifecycleCallbacks(r6.getApplication());
    L16:
        if (r6 != null) goto L18;
    L21:
        MetaBoltLog.error("UnityPlayerMgr", "activity: " + r6 + ", UnityPlayer: " + this.mUnityPlayer);
        return -2;
    L18:
        if (this.mUnityPlayer != null) goto L21;
        this.mUnityPlayerState.set(0);
        initUnityPlayer(this.mHolderActivityRef.get());
        setUnityHolderActivity(this.mHolderActivityRef.get());
        changeMainView();
        return 0;
    L5:
        if (r0.get() == null) goto L13;
        if (this.mUnityPlayer == null) goto L13;
        MetaBoltLog.warn("UnityPlayerMgr", "holder activity " + this.mHolderActivityRef.get() + " already exist, UnityPlayer:" + this.mUnityPlayer);
        if (this.mMainHandler != null) goto L11;
        this.mMainHandler = new Handler(this.mHolderActivityRef.get().getMainLooper());
    L11:
        registerLifecycleCallbacks(this.mHolderActivityRef.get().getApplication());
        onUnityPlayerResumed();
        return 0;
    }

    public synchronized void onUnityPlayerPaused() {
        monitor-enter(this);
    L8:
        th = move-exception;
        throw th;
    L4:
        if (this.mUnityPlayer == null) goto L6;
        MetaBoltLog.info("UnityPlayerMgr", "UnityPlayer pause : " + this.mUnityPlayer);     // Catch: Throwable -> L8
        this.mUnityPlayer.pause();     // Catch: Throwable -> L8
        this.mUnityPlayer.windowFocusChanged(true);     // Catch: Throwable -> L8
        this.mUnityPlayerState.set(2);     // Catch: Throwable -> L8
    L6:
        monitor-exit(this);
    }

    public void onUnityPlayerQuitted() {
    }

    public synchronized void onUnityPlayerResumed() {
        monitor-enter(this);
    L8:
        th = move-exception;
        throw th;
    L4:
        if (this.mUnityPlayer == null) goto L6;
        MetaBoltLog.info("UnityPlayerMgr", "UnityPlayer resume : " + this.mUnityPlayer);     // Catch: Throwable -> L8
        this.mUnityPlayer.resume();     // Catch: Throwable -> L8
        this.mUnityPlayer.windowFocusChanged(true);     // Catch: Throwable -> L8
        this.mUnityPlayerState.set(1);     // Catch: Throwable -> L8
    L6:
        monitor-exit(this);
    }

    public void onUnityPlayerUnloaded() {
    }

    public void removeControlView() {
        this.mControlViewLayout.removeView(this.mAvatarControlView);
        this.mAvatarControlView = null;
    }

    public synchronized void setPlayerActive(boolean r3) {
        monitor-enter(this);
        this.mUnityPlayerActive.set(r3);     // Catch: Throwable -> L6
        MetaBoltLog.info("UnityPlayerMgr", "UnityPlayer Active : " + this.mUnityPlayerActive.get());     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder r1, int r2, int r3, int r4) {
        MetaBoltLog.warn("UnityPlayerMgr", "UnityPlayerMgr.innerMainView.changed");
        displayChanged(0, r1.getSurface());
        onUnityPlayerResumed();
        setPlayerActive(true);
        this.mMainHandler.postDelayed(new AnonymousClass1(this), 500);
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder r2) {
        MetaBoltLog.warn("UnityPlayerMgr", "UnityPlayerMgr.innerMainView.created");
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder r2) {
        MetaBoltLog.warn("UnityPlayerMgr", "UnityPlayerMgr.innerMainView.destroyed");
        onUnityPlayerPaused();
        setPlayerActive(false);
        displayChanged(0, null);
    }

    public void unInitHolder() {
        StringBuilder r0 = new StringBuilder();
        r0.append("unInitHolder, activity: ");
        WeakReference<Activity> r1 = this.mHolderActivityRef;
        if (r1 == null) goto L5;
        Object r2 = r1.get();
    L6:
        r0.append(r2);
        MetaBoltLog.info("UnityPlayerMgr", r0.toString());
        this.mUnityPlayerState.set(0);
        WeakReference<Activity> r3 = this.mHolderActivityRef;
        if (r3 != null) goto L9;
        return;
    L9:
        if (r3.get() == null) goto L13;
        unregisterLifecycleCallbacks(this.mHolderActivityRef.get().getApplication());
        return;
    L13:
        return;
    L5:
        r2 = "null ref";
        goto L6
    }
}
