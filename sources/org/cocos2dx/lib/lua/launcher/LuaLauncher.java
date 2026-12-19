package org.cocos2dx.lib.lua.launcher;

import android.app.Activity;
import java.util.Map;
import org.cocos2dx.lib.Log;
import org.cocos2dx.lib.common.IGameEngineBridge;
import org.cocos2dx.lib.common.YYRtExecutor;
import org.cocos2dx.lib.lua.Cocos2dxEditBoxHelper;
import org.cocos2dx.lib.lua.bridge.ILuaEngineBridge;
import org.cocos2dx.lib.lua.bridge.LuaEngineBridge;
import org.cocos2dx.lib.lua.common.ILuaEditBoxEventCallback;
import org.cocos2dx.lib.lua.common.LuaLauncherManager;
import org.cocos2dx.lib.lua.widget.LuaEditBox;
import org.cocos2dx.lib.lua.widget.LuaSurfaceView;

/* JADX INFO: loaded from: classes12.dex */
public class LuaLauncher extends AbsLuaLauncher<ILuaEngineBridge> {

    /* JADX INFO: renamed from: org.cocos2dx.lib.lua.launcher.LuaLauncher$1, reason: invalid class name */
    public class AnonymousClass1 implements ILuaEditBoxEventCallback {
        public final /* synthetic */ LuaLauncher this$0;

        public AnonymousClass1(LuaLauncher r1) {
            this.this$0 = r1;
        }

        public static /* synthetic */ void a(int r0) {
            lambda$editBoxEditingDidBegin$0(r0);
        }

        public static /* synthetic */ void b(int r0) {
            lambda$keyboardAdjustPan$4(r0);
        }

        public static /* synthetic */ void c(int r0, String r1, int r2) {
            lambda$editBoxEditingDidEnd$2(r0, r1, r2);
        }

        public static /* synthetic */ void d(int r0, int r1) {
            lambda$keyboardHeightChanged$3(r0, r1);
        }

        public static /* synthetic */ void e(int r0, String r1, int r2) {
            lambda$editBoxEditingChanged$1(r0, r1, r2);
        }

        private static /* synthetic */ void lambda$editBoxEditingChanged$1(int r0, String r1, int r2) {
            Cocos2dxEditBoxHelper.editBoxEditingChanged(r0, r1, r2);
        }

        private static /* synthetic */ void lambda$editBoxEditingDidBegin$0(int r0) {
            Cocos2dxEditBoxHelper.editBoxEditingDidBegin(r0);
        }

        private static /* synthetic */ void lambda$editBoxEditingDidEnd$2(int r0, String r1, int r2) {
            Cocos2dxEditBoxHelper.editBoxEditingDidEnd(r0, r1, r2);
        }

        private static /* synthetic */ void lambda$keyboardAdjustPan$4(int r0) {
            Cocos2dxEditBoxHelper.keyboardAdjustPan(r0);
        }

        private static /* synthetic */ void lambda$keyboardHeightChanged$3(int r0, int r1) {
            Cocos2dxEditBoxHelper.keyboardHeightChanged(r0, r1);
        }

        @Override // org.cocos2dx.lib.lua.common.ILuaEditBoxEventCallback
        public void editBoxEditingChanged(final int r3, final String r4, final int r5) {
            if (LuaLauncher.access$200(this.this$0) == null) goto L6;
            ((ILuaEngineBridge) LuaLauncher.access$300(this.this$0)).postToEventQueue(new k(r3, r4, r5));
            return;
        }

        @Override // org.cocos2dx.lib.lua.common.ILuaEditBoxEventCallback
        public void editBoxEditingDidBegin(final int r3) {
            if (LuaLauncher.access$000(this.this$0) == null) goto L6;
            ((ILuaEngineBridge) LuaLauncher.access$100(this.this$0)).postToEventQueue(new m(r3));
            return;
        }

        @Override // org.cocos2dx.lib.lua.common.ILuaEditBoxEventCallback
        public void editBoxEditingDidEnd(final int r3, final String r4, final int r5) {
            if (LuaLauncher.access$400(this.this$0) == null) goto L6;
            ((ILuaEngineBridge) LuaLauncher.access$500(this.this$0)).postToEventQueue(new l(r3, r4, r5));
            return;
        }

        @Override // org.cocos2dx.lib.lua.common.ILuaEditBoxEventCallback
        public void keyboardAdjustPan(final int r3) {
            if (LuaLauncher.access$800(this.this$0) == null) goto L6;
            ((ILuaEngineBridge) LuaLauncher.access$900(this.this$0)).postToEventQueue(new n(r3));
            return;
        }

        @Override // org.cocos2dx.lib.lua.common.ILuaEditBoxEventCallback
        public void keyboardHeightChanged(final int r3, final int r4) {
            if (LuaLauncher.access$600(this.this$0) == null) goto L6;
            ((ILuaEngineBridge) LuaLauncher.access$700(this.this$0)).postToEventQueue(new j(r3, r4));
            return;
        }

        @Override // org.cocos2dx.lib.lua.common.ILuaEditBoxEventCallback
        public void setBottomMargin(int r2) {
            LuaSurfaceView r0 = this.this$0.mSurfaceView;
            if (r0 == null) goto L6;
            r0.setBottomMargin(r2);
            return;
        }

        @Override // org.cocos2dx.lib.lua.common.ILuaEditBoxEventCallback
        public void setSoftKeyboardShown(boolean r2) {
            LuaSurfaceView r0 = this.this$0.mSurfaceView;
            if (r0 == null) goto L6;
            r0.setSoftKeyboardShown(r2);
            return;
        }
    }

    public LuaLauncher() {
        LuaLauncherManager.getInstance().setLauncherEvnContext(this);
    }

    public static /* synthetic */ IGameEngineBridge access$000(LuaLauncher r0) {
        return r0.mEngineBridge;
    }

    public static /* synthetic */ IGameEngineBridge access$100(LuaLauncher r0) {
        return r0.mEngineBridge;
    }

    public static /* synthetic */ IGameEngineBridge access$200(LuaLauncher r0) {
        return r0.mEngineBridge;
    }

    public static /* synthetic */ IGameEngineBridge access$300(LuaLauncher r0) {
        return r0.mEngineBridge;
    }

    public static /* synthetic */ IGameEngineBridge access$400(LuaLauncher r0) {
        return r0.mEngineBridge;
    }

    public static /* synthetic */ IGameEngineBridge access$500(LuaLauncher r0) {
        return r0.mEngineBridge;
    }

    public static /* synthetic */ IGameEngineBridge access$600(LuaLauncher r0) {
        return r0.mEngineBridge;
    }

    public static /* synthetic */ IGameEngineBridge access$700(LuaLauncher r0) {
        return r0.mEngineBridge;
    }

    public static /* synthetic */ IGameEngineBridge access$800(LuaLauncher r0) {
        return r0.mEngineBridge;
    }

    public static /* synthetic */ IGameEngineBridge access$900(LuaLauncher r0) {
        return r0.mEngineBridge;
    }

    private void cleanEngine(final Runnable r3) {
        if (this.mCurrentStage >= 7) goto L12;
        updateLauncherStage((byte) 7);
        LuaSurfaceView r0 = this.mSurfaceView;
        if (r0 == null) goto L7;
        r0.setFocusable(false);
        this.mSurfaceView.setEnabled(false);
    L7:
        Runnable r1 = new h(this, r3);
        T r4 = this.mEngineBridge;
        if (r4 == 0) goto L10;
        ((ILuaEngineBridge) r4).onDestroy(r1);
        return;
    L10:
        Log.i(this.mLogTag, "clean engine but mEngineBridge is null");
        r1.run();
        return;
    }

    public static /* synthetic */ void h(LuaLauncher r0, Runnable r1) {
        r0.lambda$null$0(r1);
    }

    public static /* synthetic */ void i(LuaLauncher r0, Runnable r1) {
        r0.lambda$cleanEngine$1(r1);
    }

    private /* synthetic */ void lambda$cleanEngine$1(final Runnable r2) {
        YYRtExecutor.postToMain(new i(this, r2));
    }

    private /* synthetic */ void lambda$null$0(Runnable r1) {
        if (r1 == null) goto L4;
        r1.run();
    L4:
        notifyExitSuccess();
    }

    @Override // org.cocos2dx.lib.ICocos2dxLauncher
    public boolean init(int r5, Activity r6, Map<String, Object> r7) {
        if (r6 != null) goto L7;
        Log.e(this.mLogTag, "init error, activity is null");
        return false;
    L7:
        if (matchAndUpdateStage((byte) 0, (byte) 1) == false) goto L14;
        initLauncher(r5, r6);
        this.mEngineBridge = initEngineBridge();
        initGameLayout(r6, r7);
        initEditBoxView();
        r7.put("game_type", 1);
        if (((ILuaEngineBridge) this.mEngineBridge).onStartRuntime(r6, r7, r5) == true) goto L12;
        notifyStartRuntimeFailure(2, "initEngine: Config object is invalid!");
        return false;
    L12:
        String r8 = (String) r7.get("gameName");
        this.mGameId = r8;
        com.hiyo.gamebase.a.a.a("gId", r8);
        notifyStartRuntimeSuccess();
        return true;
    L14:
        return false;
    }

    public void initEditBoxView() {
        LuaEditBox r0 = this.mGameView.getEditBox();
        Cocos2dxEditBoxHelper.setEditBoxHelperDelegate(r0);
        r0.setEventCallback(new AnonymousClass1(this));
    }

    @Override // org.cocos2dx.lib.lua.launcher.AbsLuaLauncher
    public /* bridge */ /* synthetic */ IGameEngineBridge initEngineBridge() {
        return initEngineBridge();
    }

    @Override // org.cocos2dx.lib.lua.launcher.AbsLuaLauncher
    public LuaEngineBridge initEngineBridge() {
        return new LuaEngineBridge(this);
    }

    @Override // org.cocos2dx.lib.common.launcher.BaseGameLauncher
    public String initLogTag() {
        return "LuaLauncher_" + this.mLauncherId;
    }

    @Override // org.cocos2dx.lib.ICocos2dxLauncher
    public void onDestroy() {
        cleanEngine(null);
    }

    @Override // org.cocos2dx.lib.ICocos2dxLauncher
    public void requestExit(Runnable r1) {
        cleanEngine(r1);
    }

    @Override // org.cocos2dx.lib.ICocos2dxLauncher
    public void startGame(Activity r4, Map<String, Object> r5) {
        if (matchAndUpdateStage((byte) 2, (byte) 4) == true) goto L6;
        notifyStartGameFailure(3, "call init first");
        return;
    L6:
        initGameView(r4, r5);
        ((ILuaEngineBridge) this.mEngineBridge).setFirstFrameListener(new AnonymousClass2(this));
        if (((ILuaEngineBridge) this.mEngineBridge).onStartGame(r4, r5) == true) goto L10;
        notifyStartGameFailure(2, "startGame: Config object is invalid!");
        return;
    }
}
