package org.cocos2dx.lib.common.sep;

import android.app.Activity;
import android.os.ParcelFileDescriptor;
import android.view.Surface;
import java.io.ByteArrayOutputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Map;
import okio.Segment;
import org.cocos2dx.lib.ICocos2dxLauncher;
import org.cocos2dx.lib.JsDebugInfoListener;
import org.cocos2dx.lib.JsEditBoxEventCallback;
import org.cocos2dx.lib.JsEditBoxEventListener;
import org.cocos2dx.lib.Log;
import org.cocos2dx.lib.LuaEditBoxEventCallback;
import org.cocos2dx.lib.LuaEditBoxEventListener;
import org.cocos2dx.lib.YYRtGameCallback;
import org.cocos2dx.lib.YYRtGameProxy;
import org.cocos2dx.lib.js.Cocos2dxEditBox;
import org.cocos2dx.lib.js.launcher.JsGameProxyLauncher;
import org.cocos2dx.lib.js.sep.JsEditBoxEventCallbackStubWrapper;
import org.cocos2dx.lib.js.sep.SepJsEditBoxDelegate;
import org.cocos2dx.lib.lua.Cocos2dxEditBoxHelper;
import org.cocos2dx.lib.lua.launcher.LuaGameProxyLauncher;
import org.cocos2dx.lib.lua.sep.LuaEditBoxEventCallbackStubWrapper;
import org.cocos2dx.lib.lua.sep.SepLuaEditBoxDelegate;

/* JADX INFO: loaded from: classes12.dex */
public class GameProcessProxy extends YYRtGameProxy.Stub {
    public final String TAG;
    public Activity mActivity;
    public SepLauncherCallback mCallback;
    public ICocos2dxLauncher mLauncher;
    public MySurfaceProvider mProvider;

    public GameProcessProxy(Activity r2) {
        this.TAG = "GameProcessProxy";
        this.mProvider = new MySurfaceProvider();
        this.mActivity = r2;
    }

    public static /* synthetic */ void Z(GameProcessProxy r0) {
        r0.clear();
    }

    private void clear() {
        this.mCallback = null;
        this.mLauncher = null;
        this.mProvider = new MySurfaceProvider();
    }

    private byte[] getByteDataFromMemoryFile(ParcelFileDescriptor r5) throws IOException {
        ByteArrayOutputStream r0 = new ByteArrayOutputStream(Segment.SIZE);
        byte[] r1 = new byte[Segment.SIZE];     // Catch: Throwable -> L13
        FileInputStream r2 = new FileInputStream(r5.getFileDescriptor());     // Catch: Throwable -> L13
    L31:
        int r6 = r2.read(r1);     // Catch: Throwable -> L11
        if (r6 < 0) goto L7;
        r0.write(r1, 0, r6);     // Catch: Throwable -> L11
        goto L31
    L7:
        byte[] r7 = r0.toByteArray();     // Catch: Throwable -> L11
        r2.close();     // Catch: IOException -> L19
    L23:
        r0.close();     // Catch: IOException -> L20
    L10:
        return r7;
    L11:
        th = th;
    L15:
        if (r2 != null) goto L29;
    L25:
        r0.close();     // Catch: IOException -> L22
        throw th;
    L36:
        throw th;
    L29:
        r2.close();     // Catch: IOException -> L21
    L13:
        th = th;
        r2 = null;
        goto L15
    }

    @Override // org.cocos2dx.lib.YYRtGameProxy
    public void addGameResource(String r2) {
        ICocos2dxLauncher r0 = this.mLauncher;
        if (r0 == null) goto L6;
        r0.addGameResource(r2);
        return;
    }

    @Override // org.cocos2dx.lib.YYRtGameProxy
    public void evalString(String r2) {
        ICocos2dxLauncher r0 = this.mLauncher;
        if (r0 == null) goto L6;
        r0.evalString(r2);
        return;
    }

    @Override // org.cocos2dx.lib.YYRtGameProxy
    public void handleActionCancel(int[] r2, float[] r3, float[] r4) {
        this.mProvider.handleActionCancel(r2, r3, r4);
    }

    @Override // org.cocos2dx.lib.YYRtGameProxy
    public void handleActionDown(int r2, float r3, float r4) {
        this.mProvider.handleActionDown(r2, r3, r4);
    }

    @Override // org.cocos2dx.lib.YYRtGameProxy
    public void handleActionMove(int[] r2, float[] r3, float[] r4) {
        this.mProvider.handleActionMove(r2, r3, r4);
    }

    @Override // org.cocos2dx.lib.YYRtGameProxy
    public void handleActionUp(int r2, float r3, float r4) {
        this.mProvider.handleActionUp(r2, r3, r4);
    }

    @Override // org.cocos2dx.lib.YYRtGameProxy
    public void handleKeyDown(int r2) {
        this.mProvider.handleKeyDown(r2);
    }

    @Override // org.cocos2dx.lib.YYRtGameProxy
    public void handleKeyUp(int r2) {
        this.mProvider.handleKeyUp(r2);
    }

    @Override // org.cocos2dx.lib.YYRtGameProxy
    public void init(Map r4, int r5, YYRtGameCallback r6) {
        Log.d("GameProcessProxy", "init");
        this.mCallback = new SepLauncherCallback(r6);
        int r1 = ((Integer) r4.get("game_type")).intValue();     // Catch: Exception -> L10
        if (1 != r1) goto L7;
        ICocos2dxLauncher r2 = new LuaGameProxyLauncher(this.mProvider);     // Catch: Exception -> L10
    L6:
        this.mLauncher = r2;     // Catch: Exception -> L10
    L12:
        ICocos2dxLauncher r0 = this.mLauncher;
        if (r0 == null) goto L15;
        r0.setCocos2dxLauncherCallback(this.mCallback);
        this.mLauncher.init(r5, this.mActivity, r4);
        return;
    L15:
        this.mCallback.onInitFailure(2, "create launcher failed");
        return;
    L7:
        if (2 != r1) goto L12;
        r2 = new JsGameProxyLauncher(this.mProvider);     // Catch: Exception -> L10
    L10:
        e = move-exception;
        Log.e("GameProcessProxy", "init failed", e);
        this.mCallback.onInitFailure(2, "initEngine: Engine TYPE is invalid");
        goto L12
    }

    @Override // org.cocos2dx.lib.YYRtGameProxy
    public JsEditBoxEventCallback initJsEditBoxEvent(JsEditBoxEventListener r2) {
        Cocos2dxEditBox.setDelegate(new SepJsEditBoxDelegate(r2));
        return new JsEditBoxEventCallbackStubWrapper();
    }

    @Override // org.cocos2dx.lib.YYRtGameProxy
    public LuaEditBoxEventCallback initLuaEditBoxEvent(LuaEditBoxEventListener r2) {
        Cocos2dxEditBoxHelper.setEditBoxHelperDelegate(new SepLuaEditBoxDelegate(r2));
        return new LuaEditBoxEventCallbackStubWrapper();
    }

    @Override // org.cocos2dx.lib.YYRtGameProxy
    public void notifyDownloadFileFailure(int r2) {
        ICocos2dxLauncher r0 = this.mLauncher;
        if (r0 == null) goto L6;
        r0.notifyDownloadFileFailure(r2);
        return;
    }

    @Override // org.cocos2dx.lib.YYRtGameProxy
    public void notifyDownloadFileProgress(int r2, int r3, byte[] r4, int r5) {
        ICocos2dxLauncher r0 = this.mLauncher;
        if (r0 == null) goto L6;
        r0.notifyDownloadFileProgress(r2, r3, r4, r5);
        return;
    }

    @Override // org.cocos2dx.lib.YYRtGameProxy
    public void notifyDownloadFileProgressLarge(int r1, int r2, ParcelFileDescriptor r3, int r4) {
        notifyDownloadFileProgress(r1, r2, getByteDataFromMemoryFile(r3), r4);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        Log.e("GameProcessProxy", "notifyDownloadFileProgressLarge", th);
    }

    @Override // org.cocos2dx.lib.YYRtGameProxy
    public void notifyDownloadFileSuccess(String r2, boolean r3, int r4) {
        ICocos2dxLauncher r0 = this.mLauncher;
        if (r0 == null) goto L6;
        r0.notifyDownloadFileSuccess(r2, r3, r4);
        return;
    }

    @Override // org.cocos2dx.lib.YYRtGameProxy
    public void notifyHttpConnectionFailure(String r2, int r3) {
        ICocos2dxLauncher r0 = this.mLauncher;
        if (r0 == null) goto L6;
        r0.notifyHttpConnectionFailure(r2, r3);
        return;
    }

    @Override // org.cocos2dx.lib.YYRtGameProxy
    public void notifyHttpConnectionResponse(int r2, String r3, byte[] r4, int r5) {
        ICocos2dxLauncher r0 = this.mLauncher;
        if (r0 == null) goto L6;
        r0.notifyHttpConnectionResponse(r2, r3, r4, r5);
        return;
    }

    @Override // org.cocos2dx.lib.YYRtGameProxy
    public void notifyHttpConnectionResponseLarge(int r1, String r2, ParcelFileDescriptor r3, int r4) {
        notifyHttpConnectionResponse(r1, r2, getByteDataFromMemoryFile(r3), r4);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        Log.e("GameProcessProxy", "notifyHttpConnectionResponseLarge", th);
    }

    @Override // org.cocos2dx.lib.YYRtGameProxy
    public void notifyNotDownloadFileRequest(int r2) {
        ICocos2dxLauncher r0 = this.mLauncher;
        if (r0 == null) goto L6;
        r0.notifyNotDownloadFileRequest(r2);
        return;
    }

    @Override // org.cocos2dx.lib.YYRtGameProxy
    public void notifyReceiveDataFromNetProxy(String r2, byte[] r3, byte[] r4) {
        ICocos2dxLauncher r0 = this.mLauncher;
        if (r0 == null) goto L6;
        r0.notifyReceiveDataFromNetProxy(r2, r3, r4);
        return;
    }

    @Override // org.cocos2dx.lib.YYRtGameProxy
    public void notifyReceiveDataFromNetProxyLarge(String r1, byte[] r2, ParcelFileDescriptor r3) {
        notifyReceiveDataFromNetProxy(r1, r2, getByteDataFromMemoryFile(r3));     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        Log.e("GameProcessProxy", "notifyReceiveDataFromNetProxyLarge", th);
    }

    @Override // org.cocos2dx.lib.YYRtGameProxy
    public void notifyWebSocketOnBinaryMessage(byte[] r2, int r3) {
        ICocos2dxLauncher r0 = this.mLauncher;
        if (r0 == null) goto L6;
        r0.notifyWebSocketOnBinaryMessage(r2, r3);
        return;
    }

    @Override // org.cocos2dx.lib.YYRtGameProxy
    public void notifyWebSocketOnBinaryMessageLarge(ParcelFileDescriptor r2, int r3) {
        notifyWebSocketOnBinaryMessage(getByteDataFromMemoryFile(r2), r3);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        Log.e("GameProcessProxy", "notifyWebSocketOnBinaryMessageLarge", th);
    }

    @Override // org.cocos2dx.lib.YYRtGameProxy
    public void notifyWebSocketOnClose(String r2, int r3) {
        ICocos2dxLauncher r0 = this.mLauncher;
        if (r0 == null) goto L6;
        r0.notifyWebSocketOnClose(r2, r3);
        return;
    }

    @Override // org.cocos2dx.lib.YYRtGameProxy
    public void notifyWebSocketOnError(String r2, int r3) {
        ICocos2dxLauncher r0 = this.mLauncher;
        if (r0 == null) goto L6;
        r0.notifyWebSocketOnError(r2, r3);
        return;
    }

    @Override // org.cocos2dx.lib.YYRtGameProxy
    public void notifyWebSocketOnOpen(String r2, int r3) {
        ICocos2dxLauncher r0 = this.mLauncher;
        if (r0 == null) goto L6;
        r0.notifyWebSocketOnOpen(r2, r3);
        return;
    }

    @Override // org.cocos2dx.lib.YYRtGameProxy
    public void notifyWebSocketOnStringMessage(String r2, int r3) {
        ICocos2dxLauncher r0 = this.mLauncher;
        if (r0 == null) goto L6;
        r0.notifyWebSocketOnStringMessage(r2, r3);
        return;
    }

    @Override // org.cocos2dx.lib.YYRtGameProxy
    public void onDestroy() {
        Log.d("GameProcessProxy", "onDestroy");
        ICocos2dxLauncher r0 = this.mLauncher;
        if (r0 == null) goto L6;
        r0.requestExit(new a(this));
        return;
    }

    @Override // org.cocos2dx.lib.YYRtGameProxy
    public void onPause() {
        Log.d("GameProcessProxy", "onPause");
        ICocos2dxLauncher r0 = this.mLauncher;
        if (r0 == null) goto L6;
        r0.onPause();
        return;
    }

    @Override // org.cocos2dx.lib.YYRtGameProxy
    public void onResume() {
        Log.d("GameProcessProxy", "onResume");
        ICocos2dxLauncher r0 = this.mLauncher;
        if (r0 == null) goto L6;
        r0.onResume();
        return;
    }

    @Override // org.cocos2dx.lib.YYRtGameProxy
    public void onSurfaceChange(Surface r3, int r4, int r5, int r6) {
        Log.i("GameProcessProxy", "onSurfaceChange");
        MySurfaceProvider r0 = this.mProvider;
        if (r0 == null) goto L6;
        r0.onSurfaceChange(r3, r4, r5, r6);
        return;
    }

    @Override // org.cocos2dx.lib.YYRtGameProxy
    public void onSurfaceCreate(Surface r3) {
        Log.i("GameProcessProxy", "onSurfaceCreate");
        MySurfaceProvider r0 = this.mProvider;
        if (r0 == null) goto L6;
        r0.onSurfaceCreate(r3);
        return;
    }

    @Override // org.cocos2dx.lib.YYRtGameProxy
    public void onSurfaceDestroy(Surface r3) {
        Log.i("GameProcessProxy", "onSurfaceDestroy");
        MySurfaceProvider r0 = this.mProvider;
        if (r0 == null) goto L6;
        r0.onSurfaceDestroy(r3);
        return;
    }

    @Override // org.cocos2dx.lib.YYRtGameProxy
    public void sendMessage(String r2, Map r3, int r4) {
        ICocos2dxLauncher r0 = this.mLauncher;
        if (r0 == null) goto L6;
        r0.sendMessage(r2, r3, r4);
        return;
    }

    @Override // org.cocos2dx.lib.YYRtGameProxy
    public void setJsDebugInfoListener(JsDebugInfoListener r3) {
        ICocos2dxLauncher r0 = this.mLauncher;
        if ((r0 instanceof JsGameProxyLauncher) == false) goto L6;
        ((JsGameProxyLauncher) r0).setDebugInfoListener(r3);
        return;
    }

    @Override // org.cocos2dx.lib.YYRtGameProxy
    public boolean startGame(Map r3) {
        Log.d("GameProcessProxy", "startGame");
        ICocos2dxLauncher r0 = this.mLauncher;
        if (r0 == null) goto L7;
        r0.startGame(this.mActivity, r3);
        return true;
    L7:
        return true;
    }
}
