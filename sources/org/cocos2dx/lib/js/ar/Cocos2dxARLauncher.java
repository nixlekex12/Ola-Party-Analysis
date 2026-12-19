package org.cocos2dx.lib.js.ar;

import android.app.Activity;
import android.graphics.Color;
import android.os.AsyncTask;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.live.party.R;
import com.yy.webgame.ar.ARGameRenderer;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import org.cocos2dx.lib.Cocos2dxUtils;
import org.cocos2dx.lib.ICocos2dxLauncher;
import org.cocos2dx.lib.ICocos2dxLauncherCallback;
import org.cocos2dx.lib.Log;
import org.cocos2dx.lib.js.CanvasRenderingContext2DImpl;
import org.cocos2dx.lib.js.Cocos2dxAudioFocusManager;
import org.cocos2dx.lib.js.Cocos2dxEditBox;
import org.cocos2dx.lib.js.Cocos2dxHelper;
import org.cocos2dx.lib.js.EngineLogic;
import org.cocos2dx.lib.js.UDPSocketHelper;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes12.dex */
public class Cocos2dxARLauncher implements ICocos2dxLauncher {
    private Handler mDebugViewHandler;
    private EngineLogic mEngineLogic;
    private ViewGroup mFrameLayout;
    private int mGameLauncherID;
    private ICocos2dxLauncherCallback mLauncherCallback;
    private boolean mUseAudioFocus;
    private boolean mWasOnDestroyCalled;
    private boolean mWasRequestExit;

    public static class OnGameInfoUpdatedListenerForDebugView implements Cocos2dxHelper.OnGameInfoUpdatedListener {
        private static final int BACKGROUND_COLOR = 0;
        private static final int[] TEXT_COLORS = null;
        private WeakReference<Cocos2dxARLauncher> mARLauncher;
        private TextView mFPSTextView;
        private TextView mGLOptModeTextView;
        private HashMap<Integer, TextView> mGameInfoTextViewMap;
        private int mGameLauncherID;
        private TextView mJSBInvocationTextView;
        private LinearLayout mLinearLayoutForDebugView;
        private LinearLayout.LayoutParams mLinearLayoutParam;
        private int mTextViewCounter;

        static {
            BACKGROUND_COLOR = Color.argb(TJ.FLAG_FORCESSE3, 0, 0, 0);
            TEXT_COLORS = new int[]{-65536, -16711936, -1, -65281, -256, -16711681};
        }

        public OnGameInfoUpdatedListenerForDebugView(Cocos2dxARLauncher r3) {
            this.mLinearLayoutParam = new LinearLayout.LayoutParams(-2, -2);
            this.mTextViewCounter = 0;
            this.mARLauncher = new WeakReference(r3);
            this.mGameLauncherID = Cocos2dxARLauncher.access$200(r3);
            this.mLinearLayoutParam.setMargins(30, 0, 0, 0);
        }

        public static /* synthetic */ TextView access$1100(OnGameInfoUpdatedListenerForDebugView r0) {
            return r0.mFPSTextView;
        }

        public static /* synthetic */ TextView access$1102(OnGameInfoUpdatedListenerForDebugView r0, TextView r1) {
            r0.mFPSTextView = r1;
            return r1;
        }

        public static /* synthetic */ TextView access$1200(OnGameInfoUpdatedListenerForDebugView r0) {
            return r0.mJSBInvocationTextView;
        }

        public static /* synthetic */ TextView access$1202(OnGameInfoUpdatedListenerForDebugView r0, TextView r1) {
            r0.mJSBInvocationTextView = r1;
            return r1;
        }

        public static /* synthetic */ WeakReference access$1300(OnGameInfoUpdatedListenerForDebugView r0) {
            return r0.mARLauncher;
        }

        public static /* synthetic */ LinearLayout access$1400(OnGameInfoUpdatedListenerForDebugView r0) {
            return r0.mLinearLayoutForDebugView;
        }

        public static /* synthetic */ LinearLayout access$1402(OnGameInfoUpdatedListenerForDebugView r0, LinearLayout r1) {
            r0.mLinearLayoutForDebugView = r1;
            return r1;
        }

        public static /* synthetic */ int access$1500(OnGameInfoUpdatedListenerForDebugView r0) {
            return r0.mGameLauncherID;
        }

        public static /* synthetic */ TextView access$1600(OnGameInfoUpdatedListenerForDebugView r0, Activity r1) {
            return r0.createTextView(r1);
        }

        public static /* synthetic */ LinearLayout.LayoutParams access$1700(OnGameInfoUpdatedListenerForDebugView r0) {
            return r0.mLinearLayoutParam;
        }

        public static /* synthetic */ TextView access$1800(OnGameInfoUpdatedListenerForDebugView r0) {
            return r0.mGLOptModeTextView;
        }

        public static /* synthetic */ TextView access$1802(OnGameInfoUpdatedListenerForDebugView r0, TextView r1) {
            r0.mGLOptModeTextView = r1;
            return r1;
        }

        public static /* synthetic */ HashMap access$1900(OnGameInfoUpdatedListenerForDebugView r0) {
            return r0.mGameInfoTextViewMap;
        }

        public static /* synthetic */ HashMap access$1902(OnGameInfoUpdatedListenerForDebugView r0, HashMap r1) {
            r0.mGameInfoTextViewMap = r1;
            return r1;
        }

        private TextView createTextView(Activity r4) {
            TextView r0 = new TextView(r4);
            r0.setBackgroundColor(BACKGROUND_COLOR);
            int[] r5 = TEXT_COLORS;
            r0.setTextColor(r5[this.mTextViewCounter % r5.length]);
            r0.setTextSize(1, 8.0f);
            this.mTextViewCounter++;
            return r0;
        }

        @Override // org.cocos2dx.lib.js.Cocos2dxHelper.OnGameInfoUpdatedListener
        public void onDisableBatchGLCommandsToNative() {
            Cocos2dxHelper.runOnUiThread(new AnonymousClass4(this));
        }

        @Override // org.cocos2dx.lib.js.Cocos2dxHelper.OnGameInfoUpdatedListener
        public void onFPSUpdated(final float r2) {
            Cocos2dxHelper.runOnUiThread(new AnonymousClass1(this, r2));
        }

        @Override // org.cocos2dx.lib.js.Cocos2dxHelper.OnGameInfoUpdatedListener
        public void onGameInfoUpdated(final int r2, final String r3) {
            Cocos2dxHelper.runOnUiThread(new AnonymousClass5(this, r2, r3));
        }

        @Override // org.cocos2dx.lib.js.Cocos2dxHelper.OnGameInfoUpdatedListener
        public void onJSBInvocationCountUpdated(final int r2) {
            Cocos2dxHelper.runOnUiThread(new AnonymousClass2(this, r2));
        }

        @Override // org.cocos2dx.lib.js.Cocos2dxHelper.OnGameInfoUpdatedListener
        public void onOpenDebugView() {
            Cocos2dxHelper.runOnUiThread(new AnonymousClass3(this));
        }
    }

    public static class PrintDebugInfoTask extends AsyncTask<Void, Void, Void> {
        private int mFDCount;
        private WeakReference<Cocos2dxARLauncher> mLauncher;
        private int mMaxFDCount;
        private WeakReference<TextView> mTextViewFDCount;
        private WeakReference<TextView> mTextViewThreadCount;
        private int mThreadCount;

        public PrintDebugInfoTask(Cocos2dxARLauncher r2, TextView r3, TextView r4) {
            this.mFDCount = 0;
            this.mMaxFDCount = 0;
            this.mThreadCount = 0;
            this.mLauncher = new WeakReference(r2);
            this.mTextViewFDCount = new WeakReference(r3);
            this.mTextViewThreadCount = new WeakReference(r4);
        }

        public static /* synthetic */ WeakReference access$400(PrintDebugInfoTask r0) {
            return r0.mLauncher;
        }

        public static /* synthetic */ WeakReference access$500(PrintDebugInfoTask r0) {
            return r0.mTextViewFDCount;
        }

        public static /* synthetic */ WeakReference access$600(PrintDebugInfoTask r0) {
            return r0.mTextViewThreadCount;
        }

        public static /* synthetic */ int access$700(PrintDebugInfoTask r0) {
            return r0.mFDCount;
        }

        public static /* synthetic */ int access$800(PrintDebugInfoTask r0) {
            return r0.mMaxFDCount;
        }

        public static /* synthetic */ int access$900(PrintDebugInfoTask r0) {
            return r0.mThreadCount;
        }

        @Override // android.os.AsyncTask
        public /* bridge */ /* synthetic */ Void doInBackground(Void[] r1) {
            return doInBackground2(r1);
        }

        /* JADX INFO: renamed from: doInBackground, reason: avoid collision after fix types in other method */
        public Void doInBackground2(Void... r1) {
            this.mFDCount = Cocos2dxHelper.getUsedFDCount();
            this.mMaxFDCount = Cocos2dxHelper.getMaxFDCount();
            this.mThreadCount = Cocos2dxHelper.getUsedThreadCount();
            return null;
        }

        @Override // android.os.AsyncTask
        public /* bridge */ /* synthetic */ void onPostExecute(Void r1) {
            onPostExecute2(r1);
        }

        /* JADX INFO: renamed from: onPostExecute, reason: avoid collision after fix types in other method */
        public void onPostExecute2(Void r4) {
            super.onPostExecute(r4);
            if (this.mLauncher.get() == null) goto L6;
            Cocos2dxARLauncher.access$1000(this.mLauncher.get()).postDelayed(new AnonymousClass1(this), 2000);
            return;
        }
    }

    public Cocos2dxARLauncher() {
        this.mWasRequestExit = false;
        this.mWasOnDestroyCalled = false;
        this.mGameLauncherID = 0;
        this.mUseAudioFocus = true;
        this.mDebugViewHandler = null;
    }

    public static /* synthetic */ ICocos2dxLauncherCallback access$000(Cocos2dxARLauncher r0) {
        return r0.mLauncherCallback;
    }

    public static /* synthetic */ ICocos2dxLauncherCallback access$002(Cocos2dxARLauncher r0, ICocos2dxLauncherCallback r1) {
        r0.mLauncherCallback = r1;
        return r1;
    }

    public static /* synthetic */ void access$100(Cocos2dxARLauncher r0) {
        r0.releaseEngine();
    }

    public static /* synthetic */ Handler access$1000(Cocos2dxARLauncher r0) {
        return r0.mDebugViewHandler;
    }

    public static /* synthetic */ Handler access$1002(Cocos2dxARLauncher r0, Handler r1) {
        r0.mDebugViewHandler = r1;
        return r1;
    }

    public static /* synthetic */ int access$200(Cocos2dxARLauncher r0) {
        return r0.mGameLauncherID;
    }

    public static /* synthetic */ ViewGroup access$300(Cocos2dxARLauncher r0) {
        return r0.mFrameLayout;
    }

    public static /* synthetic */ ViewGroup access$302(Cocos2dxARLauncher r0, ViewGroup r1) {
        r0.mFrameLayout = r1;
        return r1;
    }

    private void notifyExitGameFailure(final int r2, final String r3) {
        Cocos2dxHelper.runOnUiThread(new AnonymousClass2(this, r2, r3));
    }

    private void notifyStartGameFailure(final int r2, final String r3) {
        Cocos2dxHelper.recordStartGameFailure();
        Cocos2dxHelper.runOnUiThread(new AnonymousClass1(this, r2, r3));
    }

    private void releaseEngine() {
        Log.i("Cocos2dxARLauncher", "[memory] releaseEngine: available memory: " + Cocos2dxHelper.getAvailableMemory(this.mGameLauncherID));
        long r2 = System.nanoTime();
        String r0 = "{\"function_Id\":\"6\",\"event_time\":\"" + System.currentTimeMillis() + "\"}";
        ICocos2dxLauncherCallback r4 = this.mLauncherCallback;
        if (r4 == null) goto L6;
        r4.onStatisticEvent(Cocos2dxHelper.sStatisticsID, r0);
    L6:
        if (getRendererLogic() == null) goto L8;
        getRendererLogic().handleDestroy();
    L8:
        UDPSocketHelper.closeAllUDPSocket(this.mGameLauncherID);
        CanvasRenderingContext2DImpl.clearTypefaceCache();
        Log.i("Cocos2dxARLauncher", "Destroying engine wastes: " + ((System.nanoTime() - r2) / 1000000) + "ms, js-instance: " + Cocos2dxHelper.getInstanceIndex());
    }

    @Override // org.cocos2dx.lib.ICocos2dxLauncher
    public void addGameResource(String r2) {
        if (TextUtils.isEmpty(r2) == false) goto L6;
        Log.e("Cocos2dxARLauncher", "addGameResource : gameResPath is empty");
        return;
    L6:
        Cocos2dxHelper.addGameResource(this.mGameLauncherID, r2);
    }

    @Override // org.cocos2dx.lib.ICocos2dxLauncher
    public void evalString(String r2) {
        if (TextUtils.isEmpty(r2) == false) goto L5;
        return;
    L5:
        Cocos2dxHelper.evalString(this.mGameLauncherID, r2);
    }

    public void finalize() throws Throwable {
        super.finalize();
    }

    @Override // org.cocos2dx.lib.ICocos2dxLauncher
    public ICocos2dxLauncherCallback getCocos2dxLauncherCallback() {
        return this.mLauncherCallback;
    }

    public EngineLogic getEngineLogic() {
        return this.mEngineLogic;
    }

    @Override // org.cocos2dx.lib.ICocos2dxLauncher
    public View getGameView() {
        return this.mFrameLayout;
    }

    public RendererLogic getRendererLogic() {
        if (ARGameRenderer.getInstance() != null) goto L5;
        return null;
    L5:
        return ARGameRenderer.getInstance().getRendererLogic();
    }

    @Override // org.cocos2dx.lib.ICocos2dxLauncher
    public View getSurfaceView() {
        Log.e("Cocos2dxARLauncher", "Can not getSurfaceView on argame from engine");
        return null;
    }

    @Override // org.cocos2dx.lib.ICocos2dxLauncher
    public boolean init(int r30, Activity r31, Map<String, Object> r32) {
        Log.i("Cocos2dxARLauncher", "Cocos2dxARLauncher init, launcherID: " + r30);
        if (r31 != null) goto L5;
        return false;
    L5:
        this.mGameLauncherID = r30;
        String r4 = (String) r32.get("sharedWritableDir");
        String r5 = (String) r32.get("gameUrl");
        String r6 = (String) r32.get("gamePath");
        String r7 = (String) r32.get("gameCacheDir");
        String r8 = (String) r32.get("gameWritablePath");
        Boolean r9 = (Boolean) r32.get("fixLuaWebSocket");
        if (r9 == null) goto L8;
        boolean r10 = r9.booleanValue();
    L9:
        Boolean r11 = (Boolean) r32.get("transparentGLSurfaceView");
        if (r11 == null) goto L12;
        boolean r12 = r11.booleanValue();
    L13:
        Boolean r13 = (Boolean) r32.get("useTextureView");
        if (r13 == null) goto L16;
        boolean r23 = r13.booleanValue();
    L17:
        Boolean r14 = (Boolean) r32.get("useAudioFocus");
        if (r14 == null) goto L20;
        boolean r15 = r14.booleanValue();
    L21:
        this.mUseAudioFocus = r15;
        Boolean r16 = (Boolean) r32.get("useWebAudio");
        if (r16 == null) goto L24;
        boolean r17 = r16.booleanValue();
    L26:
        if (r32.containsKey("logLevel") == false) goto L28;
        int r18 = ((Integer) r32.get("logLevel")).intValue();
    L29:
        Boolean r19 = (Boolean) r32.get("separateThread");
        if (r19 == null) goto L32;
        boolean r24 = r19.booleanValue();
    L33:
        Boolean r110 = (Boolean) r32.get("enableThreadInspector");
        if (r110 == null) goto L36;
        boolean r111 = r110.booleanValue();
    L37:
        Boolean r112 = (Boolean) r32.get("isOpenDebugView");
        if (r112 == null) goto L40;
        boolean r113 = r112.booleanValue();
    L41:
        Boolean r114 = (Boolean) r32.get("localStorageInSubThread");
        if (r114 == null) goto L44;
        boolean r115 = r114.booleanValue();
    L45:
        if (r24 == false) goto L48;
        if (r115 == false) goto L48;
        boolean r21 = false;
    L49:
        Boolean r116 = (Boolean) r32.get("asyncDestroySLObject");
        if (r116 == null) goto L52;
        boolean r25 = r116.booleanValue();
    L53:
        Boolean r117 = (Boolean) r32.get("asyncWriteV8Bytecode");
        if (r117 == null) goto L56;
        boolean r26 = r117.booleanValue();
    L57:
        Boolean r118 = (Boolean) r32.get("invalidataFrameBuffer");
        if (r118 == null) goto L60;
        boolean r27 = r118.booleanValue();
    L61:
        boolean r20 = !r10;
        if (r32.containsKey("gameMode") == false) goto L64;
        int r119 = ((Number) r32.get("gameMode")).intValue();
    L66:
        if (TextUtils.isEmpty(r4) == false) goto L68;
    L86:
        Log.e("Cocos2dxARLauncher", "Invalid config object: sharedDir: runtime_shared, sharedWritableDir: " + r4 + ", gameUrl: " + r5 + ", gamePath: " + r6 + ", gameCacheDir: " + r7 + ", gameWritablePath: " + r8 + ", gameMode: " + r119);
        notifyStartGameFailure(2, "Invalid config object");
        return false;
    L68:
        if (TextUtils.isEmpty(r5) == true) goto L86;
        if (TextUtils.isEmpty(r7) == true) goto L86;
        if (TextUtils.isEmpty(r8) == true) goto L86;
        Cocos2dxHelper.initOnUiThread(r30, r31, this, "runtime_shared", r4, r5, r6, r7, r8, r20, r119, r12, r18, r17, r24, r111, r113, r21, r25, r26, true, r27);
        Cocos2dxHelper.registerBatteryLevelReceiver(r31);
        r31.setVolumeControlStream(3);
        this.mFrameLayout = (ViewGroup) r31.getLayoutInflater().inflate(R.layout.cc_game_view_layout, null);
        if (r23 == false) goto L77;
        String r0 = "not support GLTextureView in ARGame";
    L78:
        Log.i("Cocos2dxARLauncher", r0);
        if (r24 == false) goto L81;
        this.mEngineLogic = new EngineLogic();
    L81:
        new Cocos2dxEditBox(this.mGameLauncherID, this.mFrameLayout);
        if (this.mUseAudioFocus == false) goto L84;
        Cocos2dxAudioFocusManager.registerAudioFocusListener(this.mGameLauncherID, r31);
    L84:
        Cocos2dxHelper.setOnGameInfoUpdatedListener(this.mGameLauncherID, new OnGameInfoUpdatedListenerForDebugView(this));
        ARGameRenderer.setGameLauncherID(this.mGameLauncherID);
        return true;
    L77:
        r0 = "use GLSurfaceView";
        goto L78
    L64:
        r119 = -1;
        goto L66
    L60:
        r27 = false;
        goto L61
    L56:
        r26 = true;
        goto L57
    L52:
        r25 = true;
    L48:
        r21 = r115;
        goto L49
    L44:
        r115 = true;
        goto L45
    L40:
        r113 = false;
        goto L41
    L36:
        r111 = false;
        goto L37
    L32:
        r24 = false;
        goto L33
    L28:
        r18 = -1;
        goto L29
    L24:
        r17 = false;
        goto L26
    L20:
        r15 = true;
        goto L21
    L16:
        r23 = false;
        goto L17
    L12:
        r12 = false;
        goto L13
    L8:
        r10 = true;
        goto L9
    }

    @Override // org.cocos2dx.lib.ICocos2dxLauncher
    public void notifyDownloadFileFailure(int r2) {
        if (this.mWasRequestExit == false) goto L5;
        return;
    L5:
        if (this.mWasOnDestroyCalled == true) goto L10;
        Cocos2dxHelper.notifyDownloadFileFailure(this.mGameLauncherID, r2);
        return;
    }

    @Override // org.cocos2dx.lib.ICocos2dxLauncher
    public void notifyDownloadFileProgress(int r2, int r3, byte[] r4, int r5) {
        if (this.mWasRequestExit == false) goto L5;
        return;
    L5:
        if (this.mWasOnDestroyCalled == true) goto L10;
        Cocos2dxHelper.notifyDownloadFileProgress(this.mGameLauncherID, r2, r3, r4, r5);
        return;
    }

    @Override // org.cocos2dx.lib.ICocos2dxLauncher
    public void notifyDownloadFileSuccess(String r2, boolean r3, int r4) {
        if (this.mWasRequestExit == false) goto L5;
        return;
    L5:
        if (this.mWasOnDestroyCalled == true) goto L10;
        Cocos2dxHelper.notifyDownloadFileSuccess(this.mGameLauncherID, r2, r3, r4);
        return;
    }

    @Override // org.cocos2dx.lib.ICocos2dxLauncher
    public void notifyHttpConnectionFailure(String r2, int r3) {
        if (this.mWasRequestExit == false) goto L5;
        return;
    L5:
        if (this.mWasOnDestroyCalled == true) goto L10;
        Cocos2dxHelper.notifyHttpConnectionFailure(this.mGameLauncherID, r2, r3);
        return;
    }

    @Override // org.cocos2dx.lib.ICocos2dxLauncher
    public void notifyHttpConnectionResponse(int r2, String r3, byte[] r4, int r5) {
        if (this.mWasRequestExit == false) goto L5;
        return;
    L5:
        if (this.mWasOnDestroyCalled == true) goto L10;
        Cocos2dxHelper.notifyHttpConnectionResponse(this.mGameLauncherID, r2, r3, r4, r5);
        return;
    }

    @Override // org.cocos2dx.lib.ICocos2dxLauncher
    public void notifyNotDownloadFileRequest(int r2) {
        if (this.mWasRequestExit == false) goto L5;
        return;
    L5:
        if (this.mWasOnDestroyCalled == true) goto L10;
        Cocos2dxHelper.notifyNotDownloadFileRequest(this.mGameLauncherID, r2);
        return;
    }

    @Override // org.cocos2dx.lib.ICocos2dxLauncher
    public void notifyReceiveDataFromNetProxy(String r2, byte[] r3, byte[] r4) {
        if (this.mWasRequestExit == false) goto L5;
        return;
    L5:
        if (this.mWasOnDestroyCalled == true) goto L10;
        Cocos2dxHelper.notifyReceiveDataFromNetProxy(this.mGameLauncherID, r2, r3, r4);
        return;
    }

    @Override // org.cocos2dx.lib.ICocos2dxLauncher
    public void notifyWebSocketOnBinaryMessage(byte[] r2, int r3) {
        if (this.mWasRequestExit == false) goto L5;
        return;
    L5:
        if (this.mWasOnDestroyCalled == true) goto L10;
        Cocos2dxHelper.notifyWebSocketOnBinaryMessage(this.mGameLauncherID, r2, r3);
        return;
    }

    @Override // org.cocos2dx.lib.ICocos2dxLauncher
    public void notifyWebSocketOnClose(String r2, int r3) {
        if (this.mWasRequestExit == false) goto L5;
        return;
    L5:
        if (this.mWasOnDestroyCalled == true) goto L10;
        Cocos2dxHelper.notifyWebSocketOnClose(this.mGameLauncherID, r2, r3);
        return;
    }

    @Override // org.cocos2dx.lib.ICocos2dxLauncher
    public void notifyWebSocketOnError(String r2, int r3) {
        if (this.mWasRequestExit == false) goto L5;
        return;
    L5:
        if (this.mWasOnDestroyCalled == true) goto L10;
        Cocos2dxHelper.notifyWebSocketOnError(this.mGameLauncherID, r2, r3);
        return;
    }

    @Override // org.cocos2dx.lib.ICocos2dxLauncher
    public void notifyWebSocketOnOpen(String r2, int r3) {
        if (this.mWasRequestExit == false) goto L5;
        return;
    L5:
        if (this.mWasOnDestroyCalled == true) goto L10;
        Cocos2dxHelper.notifyWebSocketOnOpen(this.mGameLauncherID, r2, r3);
        return;
    }

    @Override // org.cocos2dx.lib.ICocos2dxLauncher
    public void notifyWebSocketOnStringMessage(String r2, int r3) {
        if (this.mWasRequestExit == false) goto L5;
        return;
    L5:
        if (this.mWasOnDestroyCalled == true) goto L10;
        Cocos2dxHelper.notifyWebSocketOnStringMessage(this.mGameLauncherID, r2, r3);
        return;
    }

    @Override // org.cocos2dx.lib.ICocos2dxLauncher
    public void onDestroy() {
        Log.i("Cocos2dxARLauncher", "onDestroy: start fail count: " + Cocos2dxHelper.getStartGameFailureCount());
        if (this.mWasRequestExit == false) goto L6;
        return;
    L6:
        if (this.mWasOnDestroyCalled == false) goto L8;
        return;
    L8:
        this.mWasOnDestroyCalled = true;
        Log.i("Cocos2dxARLauncher", "onDestroy begin ...");
        Activity r2 = Cocos2dxHelper.getActivity(this.mGameLauncherID);
        Handler r3 = this.mDebugViewHandler;
        if (r3 == null) goto L12;
        r3.removeCallbacksAndMessages(null);
    L12:
        if (this.mUseAudioFocus == false) goto L14;
        Cocos2dxAudioFocusManager.unregisterAudioFocusListener(this.mGameLauncherID, r2);
    L14:
        Cocos2dxHelper.unregisterBatteryLevelReceiver(r2);
        if (ARGameRenderer.getInstance() == null) goto L18;
        Cocos2dxHelper._runOnGLThread(this.mGameLauncherID, new AnonymousClass3(this));
    L18:
        if (getRendererLogic() == null) goto L25;
        if (getRendererLogic().isDestroyed() == true) goto L25;
        Log.i("Cocos2dxARLauncher", "Sleeping ...");     // Catch: InterruptedException -> L23
        Thread.sleep(50);     // Catch: InterruptedException -> L23
    L23:
        e = move-exception;
        e.printStackTrace();
    L25:
        Log.i("Cocos2dxARLauncher", "After ARGameRenderer.destroy ...");
        Cocos2dxHelper.end(this.mGameLauncherID);
        Cocos2dxHelper.destroyCocos2dxHelperInstance(this.mGameLauncherID);
        this.mFrameLayout = null;
        ICocos2dxLauncherCallback r4 = this.mLauncherCallback;
        if (r4 == null) goto L28;
        r4.onExitGameError(1);
    L29:
        Cocos2dxUtils.pauseStrictMode();
        Log.i("Cocos2dxARLauncher", "onDestroy end ...");
        this.mLauncherCallback = null;
        return;
    L28:
        Log.e("Cocos2dxARLauncher", "onDestroy: mLauncherCallback is null");
        goto L29
    }

    @Override // org.cocos2dx.lib.ICocos2dxLauncher
    public void onPause() {
        Log.i("Cocos2dxARLauncher", "onPause");
        Activity r0 = Cocos2dxHelper.getActivity(this.mGameLauncherID);
        if (this.mUseAudioFocus == false) goto L5;
        Cocos2dxAudioFocusManager.unregisterAudioFocusListener(this.mGameLauncherID, r0);
    L5:
        Cocos2dxHelper.onPause(this.mGameLauncherID);
    }

    @Override // org.cocos2dx.lib.ICocos2dxLauncher
    public void onResume() {
        Log.i("Cocos2dxARLauncher", "onResume");
        Activity r0 = Cocos2dxHelper.getActivity(this.mGameLauncherID);
        if (this.mUseAudioFocus == false) goto L5;
        Cocos2dxAudioFocusManager.registerAudioFocusListener(this.mGameLauncherID, r0);
    L5:
        Cocos2dxHelper.onResume(this.mGameLauncherID);
    }

    @Override // org.cocos2dx.lib.ICocos2dxLauncher
    public void onWindowFocusChanged(boolean r3) {
        Log.i("Cocos2dxARLauncher", "onWindowFocusChanged() mHasFocus=" + r3);
    }

    @Override // org.cocos2dx.lib.ICocos2dxLauncher
    public void requestExit(final Runnable r5) {
        Log.i("Cocos2dxARLauncher", "requestExit begin: start fail count: " + Cocos2dxHelper.getStartGameFailureCount());
        if (Cocos2dxHelper.isInitialized(this.mGameLauncherID) == true) goto L6;
        Log.w("Cocos2dxARLauncher", "requestExit: Cocos2dxHelper.isInitialized: false");
        notifyExitGameFailure(3, "Cocos2dxHelper is not initialized");
        return;
    L6:
        Activity r0 = Cocos2dxHelper.getActivity(this.mGameLauncherID);
        if (r0 != null) goto L11;
        Log.w("Cocos2dxARLauncher", "requestExit: Cocos2dxHelper.getActivity(): null");
        notifyExitGameFailure(1, "Activity is null");
        return;
    L11:
        if (this.mWasRequestExit == false) goto L13;
    L23:
        Log.w("Cocos2dxARLauncher", "requestExit: mWasRequestExit: " + this.mWasRequestExit + ", mWasOnDestroyCalled: " + this.mWasOnDestroyCalled);
        notifyExitGameFailure(8, "GameLauncher has already exited!");
        return;
    L13:
        if (this.mWasOnDestroyCalled == true) goto L23;
        this.mWasRequestExit = true;
        Log.i("Cocos2dxARLauncher", "requestExit: activity: " + r0);
        Handler r2 = this.mDebugViewHandler;
        if (r2 == null) goto L19;
        r2.removeCallbacksAndMessages(null);
    L19:
        if (this.mUseAudioFocus == false) goto L21;
        Cocos2dxAudioFocusManager.unregisterAudioFocusListener(this.mGameLauncherID, r0);
    L21:
        Cocos2dxHelper.unregisterBatteryLevelReceiver(r0);
        final int r1 = Cocos2dxHelper.getInstanceIndex();
        Log.i("Cocos2dxARLauncher", "requestExit before runOnGLThread");
        Cocos2dxHelper._runOnGLThread(this.mGameLauncherID, new AnonymousClass4(this, r1, r5));
        Log.i("Cocos2dxARLauncher", "requestExit: " + this + ", js-instance: " + r1);
    }

    @Override // org.cocos2dx.lib.ICocos2dxLauncher
    public void runOnGLThread(Runnable r3) {
        Log.i("Cocos2dxARLauncher", "runOnGLThread");
        Cocos2dxHelper._runOnGLThread(this.mGameLauncherID, r3);
    }

    @Override // org.cocos2dx.lib.ICocos2dxLauncher
    public void sendMessage(String r2, Map<String, Object> r3, int r4) {
        if (TextUtils.isEmpty(r2) == true) goto L8;
        if (r3 == null) goto L9;
        Cocos2dxHelper.sendMessageToGame(this.mGameLauncherID, r2, r3, r4);
        return;
    L9:
        return;
    }

    @Override // org.cocos2dx.lib.ICocos2dxLauncher
    public void setCocos2dxLauncherCallback(ICocos2dxLauncherCallback r1) {
        this.mLauncherCallback = r1;
    }

    @Override // org.cocos2dx.lib.ICocos2dxLauncher
    public void startGame(Activity r2, Map<String, Object> r3) {
        String r4 = (String) r3.get("gamePath");
        if (TextUtils.isEmpty(r4) == false) goto L6;
        Log.e("Cocos2dxARLauncher", "Invalid config object: gamePath + :" + r4);
        notifyStartGameFailure(2, "Invalid config object");
        return;
    L6:
        Cocos2dxHelper.getCocos2dxHelperData(this.mGameLauncherID).setGamePath(r4);
        Cocos2dxHelper.setStartGameInvoked(this.mGameLauncherID);
    }
}
