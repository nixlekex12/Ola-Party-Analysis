package org.cocos2dx.lib.lua.launcher;

import android.app.Activity;
import java.util.Map;
import org.cocos2dx.lib.ICocos2dxLauncherCallback;
import org.cocos2dx.lib.Log;
import org.cocos2dx.lib.LuaEditBoxEventCallback;
import org.cocos2dx.lib.common.IEngineBridgeCallback;
import org.cocos2dx.lib.common.IGameEngineBridge;
import org.cocos2dx.lib.common.StatConstants;
import org.cocos2dx.lib.common.YYRtExecutor;
import org.cocos2dx.lib.common.launcher.GameRestartHelper;
import org.cocos2dx.lib.common.launcher.LauncherEventCallback;
import org.cocos2dx.lib.common.sep.GameProxyWrapper;
import org.cocos2dx.lib.common.sep.SepGameEngineBridge;
import org.cocos2dx.lib.lua.Cocos2dxAudioFocusManager;
import org.cocos2dx.lib.lua.Cocos2dxEditBoxHelper;
import org.cocos2dx.lib.lua.data.GameConfigs;
import org.cocos2dx.lib.lua.sep.LuaEditBoxEventCallbackImpl;
import org.cocos2dx.lib.lua.sep.MainLuaEditBoxEventListener;
import org.cocos2dx.lib.lua.widget.LuaGameLayout;
import org.cocos2dx.lib.lua.widget.LuaSurfaceView;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes12.dex */
public class SepLuaLauncher extends AbsLuaLauncher<SepGameEngineBridge> implements IEngineBridgeCallback {
    private final GameConfigs mGameConfigs;

    /* JADX INFO: renamed from: org.cocos2dx.lib.lua.launcher.SepLuaLauncher$1, reason: invalid class name */
    public class AnonymousClass1 implements LauncherEventCallback {
        public final /* synthetic */ SepLuaLauncher this$0;
        public final /* synthetic */ Activity val$activity;

        public AnonymousClass1(SepLuaLauncher r1, Activity r2) {
            this.this$0 = r1;
            this.val$activity = r2;
        }

        public static /* synthetic */ void a(AnonymousClass1 r0, Activity r1) {
            r0.lambda$beforeStartGame$0(r1);
        }

        private /* synthetic */ void lambda$beforeStartGame$0(Activity r3) {
            this.this$0.initGameView(r3, getStartGameConfig());
        }

        @Override // org.cocos2dx.lib.common.launcher.LauncherEventCallback
        public /* synthetic */ void afterStartGame() {
            org.cocos2dx.lib.common.launcher.a.a(this);
        }

        @Override // org.cocos2dx.lib.common.launcher.LauncherEventCallback
        public /* synthetic */ void afterStartRuntime() {
            org.cocos2dx.lib.common.launcher.a.b(this);
        }

        @Override // org.cocos2dx.lib.common.launcher.LauncherEventCallback
        public void beforeStartGame() {
            final Activity r0 = this.val$activity;
            YYRtExecutor.postToMain(new q(this, r0));
        }

        @Override // org.cocos2dx.lib.common.launcher.LauncherEventCallback
        public /* synthetic */ void beforeStartRuntime() {
            org.cocos2dx.lib.common.launcher.a.d(this);
        }

        @Override // org.cocos2dx.lib.common.launcher.LauncherEventCallback
        public void doReport(JSONObject r3) {
            ICocos2dxLauncherCallback r0 = this.this$0.getCocos2dxLauncherCallback();
            if (r0 == null) goto L6;
            r0.onStatisticEvent(StatConstants.sStatisticsID, r3.toString());
            return;
        }

        @Override // org.cocos2dx.lib.common.launcher.LauncherEventCallback
        public Map<String, Object> getStartGameConfig() {
            return SepLuaLauncher.access$000(this.this$0).getStartConfigCache();
        }

        @Override // org.cocos2dx.lib.common.launcher.LauncherEventCallback
        public Map<String, Object> getStartRuntimeConfig() {
            return SepLuaLauncher.access$000(this.this$0).getStartConfigCache();
        }
    }

    public SepLuaLauncher() {
        this.mGameConfigs = new GameConfigs();
    }

    public static /* synthetic */ GameConfigs access$000(SepLuaLauncher r0) {
        return r0.mGameConfigs;
    }

    private void clean(final Runnable r3, final int r4) {
        if (this.mCurrentStage >= 7) goto L12;
        updateLauncherStage((byte) 7);
        Activity r0 = this.mActivity.get();
        if (r0 == null) goto L7;
        Cocos2dxAudioFocusManager.unregisterAudioFocusListener(r0);
    L7:
        Cocos2dxEditBoxHelper.clear();
        Runnable r1 = new o(this, r3, r4);
        T r5 = this.mEngineBridge;
        if (r5 == 0) goto L10;
        ((SepGameEngineBridge) r5).onDestroy(r1);
        return;
    L10:
        r1.run();
        return;
    }

    private void doRestartLogic(Activity r4, int r5) {
        this.mCurRestartTime++;
        LuaSurfaceView r0 = this.mSurfaceView;
        if (r0 == null) goto L5;
        r0.removeOnAttachStateChangeListener(this.mOnAttachStateChangeListener);
    L5:
        LuaGameLayout r1 = this.mGameView;
        if (r1 == null) goto L8;
        r1.removeView(this.mSurfaceView);
    L8:
        GameRestartHelper r2 = new GameRestartHelper(this, new AnonymousClass1(this, r4));
        Log.e(this.mLogTag, "doRestartLogic");
        if (r2.doRestartLogic(r4) == true) goto L12;
        Log.e(this.mLogTag, "doRestartLogic failed");
        clean(null, r5);
        return;
    }

    public static /* synthetic */ void h(SepLuaLauncher r0, Runnable r1, int r2) {
        r0.lambda$clean$1(r1, r2);
    }

    public static /* synthetic */ void i(SepLuaLauncher r0, Runnable r1, int r2) {
        r0.lambda$null$0(r1, r2);
    }

    private /* synthetic */ void lambda$clean$1(final Runnable r2, final int r3) {
        YYRtExecutor.postToMain(new p(this, r2, r3));
    }

    private /* synthetic */ void lambda$null$0(Runnable r1, int r2) {
        if (r1 == null) goto L4;
        r1.run();
    L4:
        if (r2 != 0) goto L6;
        notifyExitSuccess();
        return;
    L6:
        notifyExitFailure(r2);
    }

    @Override // org.cocos2dx.lib.ICocos2dxLauncher
    public boolean init(int r5, Activity r6, Map<String, Object> r7) {
        if (r6 != null) goto L7;
        Log.e("SepLuaLauncher", "init error, activity is null");
        return false;
    L7:
        if (matchAndUpdateStage((byte) 0, (byte) 1) == false) goto L13;
        initLauncher(r5, r6);
        this.mEngineBridge = initEngineBridge();
        initGameLayout(r6, r7);
        r7.put("game_type", 1);
        if (this.mGameConfigs.parseInitConfig(r7) == false) goto L11;
        this.mEnableRestart = this.mGameConfigs.isEnableAutoRestart();
        String r0 = this.mGameConfigs.getGameName();
        this.mGameId = r0;
        com.hiyo.gamebase.a.a.a("gId", r0);
        ((SepGameEngineBridge) this.mEngineBridge).onStartRuntime(r6, r7, r5);
        goto L13
    L11:
        notifyStartRuntimeFailure(2, "initEngine: Config object is invalid!");
        return false;
    L13:
        return true;
    }

    @Override // org.cocos2dx.lib.lua.launcher.AbsLuaLauncher
    public /* bridge */ /* synthetic */ IGameEngineBridge initEngineBridge() {
        return initEngineBridge();
    }

    @Override // org.cocos2dx.lib.lua.launcher.AbsLuaLauncher
    public SepGameEngineBridge initEngineBridge() {
        return new SepGameEngineBridge(this, this);
    }

    @Override // org.cocos2dx.lib.common.launcher.BaseGameLauncher
    public String initLogTag() {
        return "SepLuaLauncher_" + this.mLauncherId;
    }

    @Override // org.cocos2dx.lib.ICocos2dxLauncher
    public void onDestroy() {
        clean(null, 0);
    }

    @Override // org.cocos2dx.lib.common.IEngineBridgeCallback
    public void onExceptionAndReqExit(int r4) {
        Log.i(this.mLogTag, "onExceptionAndReqExit,code=" + r4);
        Activity r0 = getActivity();
        if (r0 != null) goto L5;
    L8:
        clean(null, r4);
        return;
    L5:
        if (isEnableRestart(r0) == false) goto L8;
        doRestartLogic(r0, r4);
    }

    @Override // org.cocos2dx.lib.common.IEngineBridgeCallback
    public void onExitFailure(int r1) {
        notifyExitFailure(r1);
    }

    @Override // org.cocos2dx.lib.common.IEngineBridgeCallback
    public void onExitSuccess() {
        notifyExitSuccess();
    }

    @Override // org.cocos2dx.lib.common.IEngineBridgeCallback
    public void onStartGameFailure(int r2) {
        notifyStartGameFailure(r2, AbsLuaLauncher.getInitErrorString(r2));
    }

    @Override // org.cocos2dx.lib.common.IEngineBridgeCallback
    public void onStartGameFailure(int r1, String r2) {
        notifyStartGameFailure(r1, r2);
    }

    @Override // org.cocos2dx.lib.common.IEngineBridgeCallback
    public void onStartGameSuccess() {
        GameProxyWrapper r0 = ((SepGameEngineBridge) this.mEngineBridge).getWrapper();
        if (r0 == null) goto L8;
        LuaEditBoxEventCallback r1 = r0.initLuaEditBoxEvent(new MainLuaEditBoxEventListener(this.mGameView.getEditBox()));
        if (r1 == null) goto L7;
        getLuaEditBoxDelegate().setEventCallback(new LuaEditBoxEventCallbackImpl(r1));
        goto L8
    L7:
        Log.e("SepLuaLauncher", "initLuaEditBoxEvent but result is null");
    L8:
        notifyStartGameSuccess();
    }

    @Override // org.cocos2dx.lib.common.IEngineBridgeCallback
    public void onStartRuntimeFailure(int r2) {
        notifyStartRuntimeFailure(r2, AbsLuaLauncher.getInitErrorString(r2));
    }

    @Override // org.cocos2dx.lib.common.IEngineBridgeCallback
    public void onStartRuntimeSuccess() {
        notifyStartRuntimeSuccess();
    }

    @Override // org.cocos2dx.lib.ICocos2dxLauncher
    public void requestExit(Runnable r2) {
        clean(r2, 0);
    }

    @Override // org.cocos2dx.lib.ICocos2dxLauncher
    public void startGame(Activity r3, Map<String, Object> r4) {
        if (matchAndUpdateStage((byte) 2, (byte) 4) == true) goto L6;
        notifyStartGameFailure(3, "call init first");
        return;
    L6:
        initGameView(r3, r4);
        if (this.mGameConfigs.parseStartGameConfig(r4) == false) goto L9;
        ((SepGameEngineBridge) this.mEngineBridge).onStartGame(r3, r4);
        return;
    L9:
        notifyStartGameFailure(2, "startGame: Config object is invalid!");
    }
}
