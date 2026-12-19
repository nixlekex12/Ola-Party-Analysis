package org.cocos2dx.lib.common.sep;

import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.MemoryFile;
import android.os.ParcelFileDescriptor;
import android.os.RemoteException;
import android.os.TransactionTooLargeException;
import android.util.Pair;
import android.view.Surface;
import java.io.IOException;
import java.util.Map;
import org.cocos2dx.lib.JsDebugInfoListener;
import org.cocos2dx.lib.JsEditBoxEventCallback;
import org.cocos2dx.lib.JsEditBoxEventListener;
import org.cocos2dx.lib.Log;
import org.cocos2dx.lib.LuaEditBoxEventCallback;
import org.cocos2dx.lib.LuaEditBoxEventListener;
import org.cocos2dx.lib.YYRtGameCallback;
import org.cocos2dx.lib.YYRtGameProxy;
import org.cocos2dx.lib.common.Utils;

/* JADX INFO: loaded from: classes12.dex */
public class GameProxyWrapper implements YYRtGameProxy {
    private FailureListener mFailureListener;
    private final YYRtGameProxy mProxy;

    public interface FailureListener {
        void startGameFailure();

        void startRuntimeFailure();
    }

    public GameProxyWrapper(YYRtGameProxy r1) {
        this.mProxy = r1;
    }

    private void handleHttpRespLargeExp(int r4, String r5, byte[] r6, int r7) {
        ParcelFileDescriptor r0 = null;
        Pair<ParcelFileDescriptor, MemoryFile> r8 = Utils.generateFd(r7 + ":" + r4, r6);     // Catch: Throwable -> L22 IOException -> L24
        ParcelFileDescriptor r1 = (ParcelFileDescriptor) r8.first;     // Catch: Throwable -> L22 IOException -> L24
        MemoryFile r9 = (MemoryFile) r8.second;     // Catch: Throwable -> L16 IOException -> L19
    L54:
        notifyHttpConnectionResponseLarge(r4, r5, r1, r7);     // Catch: Throwable -> L12 IOException -> L14
        if (r1 != null) goto L44;
    L10:
        if (r9 == null) goto L56;
    L32:
        r9.close();
        return;
    L56:
        return;
    L44:
        r1.close();     // Catch: IOException -> L9
        goto L10
    L14:
        e = e;
    L21:
        r0 = r1;
    L46:
        Log.e("TransLargeData", "notifyHttpConnectionResponse", e);     // Catch: Throwable -> L34
        if (r0 != null) goto L48;
    L31:
        if (r9 != null) goto L32;
        return;
    L48:
        r0.close();     // Catch: IOException -> L30
    L34:
        th = th;
    L35:
        if (r0 != null) goto L42;
    L39:
        if (r9 == null) goto L58;
        r9.close();
        throw th;
    L58:
        throw th;
    L42:
        r0.close();     // Catch: IOException -> L38
    L12:
        th = th;
    L18:
        r0 = r1;
    L19:
        e = e;
        r9 = null;
    L16:
        th = th;
        r9 = null;
        goto L18
    L24:
        e = e;
        r9 = null;
    L22:
        th = th;
        r9 = null;
        goto L35
    }

    private void handleNetDataTooLargeExp(String r3, byte[] r4, byte[] r5) {
        ParcelFileDescriptor r0 = null;
        Pair<ParcelFileDescriptor, MemoryFile> r6 = Utils.generateFd(r3, r5);     // Catch: Throwable -> L17
        ParcelFileDescriptor r1 = (ParcelFileDescriptor) r6.first;     // Catch: Throwable -> L17
        MemoryFile r7 = (MemoryFile) r6.second;     // Catch: Throwable -> L14
        notifyReceiveDataFromNetProxyLarge(r3, r4, r1);     // Catch: Throwable -> L12
        if (r1 != null) goto L37;
    L10:
        if (r7 == null) goto L49;
    L25:
        r7.close();
        return;
    L49:
        return;
    L37:
        r1.close();     // Catch: IOException -> L9
    L12:
        th = th;
    L16:
        r0 = r1;
    L39:
        Log.e("TransLargeData", "handleNetDataTooLargeExp", th);     // Catch: Throwable -> L27
        if (r0 != null) goto L41;
    L24:
        if (r7 != null) goto L25;
        return;
    L41:
        r0.close();     // Catch: IOException -> L23
    L27:
        th = move-exception;
        if (r0 != null) goto L45;
    L32:
        if (r7 == null) goto L51;
        r7.close();
        throw th;
    L51:
        throw th;
    L45:
        r0.close();     // Catch: IOException -> L31
    L14:
        th = th;
        r7 = null;
    L17:
        th = th;
        r7 = null;
        goto L39
    }

    private void handleWebSocketBinaryMsgTooLargeExp(byte[] r4, int r5) {
        ParcelFileDescriptor r0 = null;
        Pair<ParcelFileDescriptor, MemoryFile> r6 = Utils.generateFd(String.valueOf(r5), r4);     // Catch: Throwable -> L17
        ParcelFileDescriptor r1 = (ParcelFileDescriptor) r6.first;     // Catch: Throwable -> L17
        MemoryFile r7 = (MemoryFile) r6.second;     // Catch: Throwable -> L14
        notifyWebSocketOnBinaryMessageLarge(r1, r5);     // Catch: Throwable -> L12
        if (r1 != null) goto L37;
    L10:
        if (r7 == null) goto L49;
    L25:
        r7.close();
        return;
    L49:
        return;
    L37:
        r1.close();     // Catch: IOException -> L9
    L12:
        th = th;
    L16:
        r0 = r1;
    L45:
        Log.e("TransLargeData", "handleWebSocketBinaryMsgTooLargeExp", th);     // Catch: Throwable -> L27
        if (r0 != null) goto L41;
    L24:
        if (r7 != null) goto L25;
        return;
    L41:
        r0.close();     // Catch: IOException -> L23
    L27:
        th = move-exception;
        if (r0 != null) goto L43;
    L32:
        if (r7 == null) goto L51;
        r7.close();
        throw th;
    L51:
        throw th;
    L43:
        r0.close();     // Catch: IOException -> L31
    L14:
        th = th;
        r7 = null;
    L17:
        th = th;
        r7 = null;
        goto L45
    }

    @Override // org.cocos2dx.lib.YYRtGameProxy
    public void addGameResource(String r3) {
        this.mProxy.addGameResource(r3);     // Catch: RemoteException -> L5 DeadObjectException -> L7
    L13:
        return;
    L7:
        e = e;
        String r1 = "DeadObjectException";
    L9:
        Log.e(r1, "addGameResource", e);
        return;
    L5:
        e = e;
        r1 = "YYrtGameProxy";
        goto L9
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this.mProxy.asBinder();
    }

    @Override // org.cocos2dx.lib.YYRtGameProxy
    public void evalString(String r3) {
        this.mProxy.evalString(r3);     // Catch: RemoteException -> L5 DeadObjectException -> L7
    L13:
        return;
    L7:
        e = e;
        String r1 = "DeadObjectException";
    L9:
        Log.e(r1, "evalString", e);
        return;
    L5:
        e = e;
        r1 = "YYrtGameProxy";
        goto L9
    }

    @Override // org.cocos2dx.lib.YYRtGameProxy
    public void handleActionCancel(int[] r3, float[] r4, float[] r5) {
        this.mProxy.handleActionCancel(r3, r4, r5);     // Catch: RemoteException -> L5 DeadObjectException -> L7
    L13:
        return;
    L7:
        e = e;
        String r6 = "DeadObjectException";
    L9:
        Log.e(r6, "handleActionCancel", e);
        return;
    L5:
        e = e;
        r6 = "YYrtGameProxy";
        goto L9
    }

    @Override // org.cocos2dx.lib.YYRtGameProxy
    public void handleActionDown(int r3, float r4, float r5) {
        this.mProxy.handleActionDown(r3, r4, r5);     // Catch: RemoteException -> L5 DeadObjectException -> L7
    L13:
        return;
    L7:
        e = e;
        String r6 = "DeadObjectException";
    L9:
        Log.e(r6, "handleActionDown", e);
        return;
    L5:
        e = e;
        r6 = "YYrtGameProxy";
        goto L9
    }

    @Override // org.cocos2dx.lib.YYRtGameProxy
    public void handleActionMove(int[] r3, float[] r4, float[] r5) {
        this.mProxy.handleActionMove(r3, r4, r5);     // Catch: RemoteException -> L5 DeadObjectException -> L7
    L13:
        return;
    L7:
        e = e;
        String r6 = "DeadObjectException";
    L9:
        Log.e(r6, "handleActionMove", e);
        return;
    L5:
        e = e;
        r6 = "YYrtGameProxy";
        goto L9
    }

    @Override // org.cocos2dx.lib.YYRtGameProxy
    public void handleActionUp(int r3, float r4, float r5) {
        this.mProxy.handleActionUp(r3, r4, r5);     // Catch: RemoteException -> L5 DeadObjectException -> L7
    L13:
        return;
    L7:
        e = e;
        String r6 = "DeadObjectException";
    L9:
        Log.e(r6, "handleActionUp", e);
        return;
    L5:
        e = e;
        r6 = "YYrtGameProxy";
        goto L9
    }

    @Override // org.cocos2dx.lib.YYRtGameProxy
    public void handleKeyDown(int r3) {
        this.mProxy.handleKeyDown(r3);     // Catch: RemoteException -> L5 DeadObjectException -> L7
    L13:
        return;
    L7:
        e = e;
        String r1 = "DeadObjectException";
    L9:
        Log.e(r1, "handleKeyDown", e);
        return;
    L5:
        e = e;
        r1 = "YYrtGameProxy";
        goto L9
    }

    @Override // org.cocos2dx.lib.YYRtGameProxy
    public void handleKeyUp(int r3) {
        this.mProxy.handleKeyUp(r3);     // Catch: RemoteException -> L5 DeadObjectException -> L7
    L13:
        return;
    L7:
        e = e;
        String r1 = "DeadObjectException";
    L9:
        Log.e(r1, "handleKeyUp", e);
        return;
    L5:
        e = e;
        r1 = "YYrtGameProxy";
        goto L9
    }

    @Override // org.cocos2dx.lib.YYRtGameProxy
    public void init(Map r3, int r4, YYRtGameCallback r5) {
        this.mProxy.init(r3, r4, r5);     // Catch: RemoteException -> L5 DeadObjectException -> L7
        return;
    L7:
        e = e;
        String r6 = "DeadObjectException";
    L9:
        Log.e(r6, "init", e);
        FailureListener r7 = this.mFailureListener;
        if (r7 == null) goto L15;
        r7.startRuntimeFailure();
        return;
    L15:
        return;
    L5:
        e = e;
        r6 = "YYrtGameProxy";
        goto L9
    }

    @Override // org.cocos2dx.lib.YYRtGameProxy
    public JsEditBoxEventCallback initJsEditBoxEvent(JsEditBoxEventListener r3) {
        return this.mProxy.initJsEditBoxEvent(r3);
    L7:
        e = e;
        String r1 = "DeadObjectException";
    L9:
        Log.e(r1, "initJsEditBoxEvent", e);
        return null;
    L5:
        e = e;
        r1 = "YYrtGameProxy";
        goto L9
    }

    @Override // org.cocos2dx.lib.YYRtGameProxy
    public LuaEditBoxEventCallback initLuaEditBoxEvent(LuaEditBoxEventListener r3) {
        return this.mProxy.initLuaEditBoxEvent(r3);
    L7:
        e = e;
        String r1 = "DeadObjectException";
    L9:
        Log.e(r1, "initLuaEditBoxEvent", e);
        return null;
    L5:
        e = e;
        r1 = "YYrtGameProxy";
        goto L9
    }

    @Override // org.cocos2dx.lib.YYRtGameProxy
    public void notifyDownloadFileFailure(int r3) {
        this.mProxy.notifyDownloadFileFailure(r3);     // Catch: RemoteException -> L5 DeadObjectException -> L7
    L13:
        return;
    L7:
        e = e;
        String r1 = "DeadObjectException";
    L9:
        Log.e(r1, "notifyDownloadFileFailure", e);
        return;
    L5:
        e = e;
        r1 = "YYrtGameProxy";
        goto L9
    }

    @Override // org.cocos2dx.lib.YYRtGameProxy
    public void notifyDownloadFileProgress(int r3, int r4, byte[] r5, int r6) {
        this.mProxy.notifyDownloadFileProgress(r3, r4, r5, r6);     // Catch: RemoteException -> L5 DeadObjectException -> L7
    L13:
        return;
    L7:
        e = e;
        String r7 = "DeadObjectException";
    L9:
        Log.e(r7, "notifyDownloadFileProgress", e);
        return;
    L5:
        e = e;
        r7 = "YYrtGameProxy";
        goto L9
    }

    @Override // org.cocos2dx.lib.YYRtGameProxy
    public void notifyDownloadFileProgressLarge(int r3, int r4, ParcelFileDescriptor r5, int r6) {
        this.mProxy.notifyDownloadFileProgressLarge(r3, r4, r5, r6);     // Catch: RemoteException -> L5 DeadObjectException -> L7
    L13:
        return;
    L7:
        e = e;
        String r7 = "DeadObjectException";
    L9:
        Log.e(r7, "notifyDownloadFileProgressLarge", e);
        return;
    L5:
        e = e;
        r7 = "YYrtGameProxy";
        goto L9
    }

    @Override // org.cocos2dx.lib.YYRtGameProxy
    public void notifyDownloadFileSuccess(String r3, boolean r4, int r5) {
        this.mProxy.notifyDownloadFileSuccess(r3, r4, r5);     // Catch: RemoteException -> L5 DeadObjectException -> L7
    L13:
        return;
    L7:
        e = e;
        String r6 = "DeadObjectException";
    L9:
        Log.e(r6, "notifyDownloadFileSuccess", e);
        return;
    L5:
        e = e;
        r6 = "YYrtGameProxy";
        goto L9
    }

    @Override // org.cocos2dx.lib.YYRtGameProxy
    public void notifyHttpConnectionFailure(String r3, int r4) {
        this.mProxy.notifyHttpConnectionFailure(r3, r4);     // Catch: RemoteException -> L5 DeadObjectException -> L7
    L13:
        return;
    L7:
        e = e;
        String r5 = "DeadObjectException";
    L9:
        Log.e(r5, "notifyHttpConnectionFailure", e);
        return;
    L5:
        e = e;
        r5 = "YYrtGameProxy";
        goto L9
    }

    @Override // org.cocos2dx.lib.YYRtGameProxy
    public void notifyHttpConnectionResponse(int r3, String r4, byte[] r5, int r6) {
        this.mProxy.notifyHttpConnectionResponse(r3, r4, r5, r6);     // Catch: RemoteException -> L5 TransactionTooLargeException -> L7 DeadObjectException -> L8
    L15:
        return;
    L8:
        e = e;
        String r7 = "DeadObjectException";
    L10:
        Log.e(r7, "notifyHttpConnectionResponse", e);
        return;
    L7:
        handleHttpRespLargeExp(r3, r4, r5, r6);
        return;
    L5:
        e = e;
        r7 = "YYrtGameProxy";
        goto L10
    }

    @Override // org.cocos2dx.lib.YYRtGameProxy
    public void notifyHttpConnectionResponseLarge(int r3, String r4, ParcelFileDescriptor r5, int r6) {
        this.mProxy.notifyHttpConnectionResponseLarge(r3, r4, r5, r6);     // Catch: RemoteException -> L5 DeadObjectException -> L7
    L13:
        return;
    L7:
        e = e;
        String r7 = "DeadObjectException";
    L9:
        Log.e(r7, "notifyHttpConnectionResponseLarge", e);
        return;
    L5:
        e = e;
        r7 = "YYrtGameProxy";
        goto L9
    }

    @Override // org.cocos2dx.lib.YYRtGameProxy
    public void notifyNotDownloadFileRequest(int r3) {
        this.mProxy.notifyNotDownloadFileRequest(r3);     // Catch: RemoteException -> L5 DeadObjectException -> L7
    L13:
        return;
    L7:
        e = e;
        String r1 = "DeadObjectException";
    L9:
        Log.e(r1, "notifyNotDownloadFileRequest", e);
        return;
    L5:
        e = e;
        r1 = "YYrtGameProxy";
        goto L9
    }

    @Override // org.cocos2dx.lib.YYRtGameProxy
    public void notifyReceiveDataFromNetProxy(String r3, byte[] r4, byte[] r5) {
        this.mProxy.notifyReceiveDataFromNetProxy(r3, r4, r5);     // Catch: RemoteException -> L5 TransactionTooLargeException -> L7 DeadObjectException -> L8
    L15:
        return;
    L8:
        e = e;
        String r6 = "DeadObjectException";
    L10:
        Log.e(r6, "notifyReceiveDataFromNetProxy", e);
        return;
    L7:
        handleNetDataTooLargeExp(r3, r4, r5);
        return;
    L5:
        e = e;
        r6 = "YYrtGameProxy";
        goto L10
    }

    @Override // org.cocos2dx.lib.YYRtGameProxy
    public void notifyReceiveDataFromNetProxyLarge(String r3, byte[] r4, ParcelFileDescriptor r5) {
        this.mProxy.notifyReceiveDataFromNetProxyLarge(r3, r4, r5);     // Catch: RemoteException -> L5 DeadObjectException -> L7
    L13:
        return;
    L7:
        e = e;
        String r6 = "DeadObjectException";
    L9:
        Log.e(r6, "notifyReceiveDataFromNetProxyLarge", e);
        return;
    L5:
        e = e;
        r6 = "YYrtGameProxy";
        goto L9
    }

    @Override // org.cocos2dx.lib.YYRtGameProxy
    public void notifyWebSocketOnBinaryMessage(byte[] r3, int r4) {
        this.mProxy.notifyWebSocketOnBinaryMessage(r3, r4);     // Catch: RemoteException -> L5 DeadObjectException -> L7 TransactionTooLargeException -> L10
    L15:
        return;
    L7:
        e = e;
        String r5 = "DeadObjectException";
    L9:
        Log.e(r5, "notifyWebSocketOnBinaryMessage", e);
        return;
    L10:
        handleWebSocketBinaryMsgTooLargeExp(r3, r4);
        return;
    L5:
        e = e;
        r5 = "YYrtGameProxy";
        goto L9
    }

    @Override // org.cocos2dx.lib.YYRtGameProxy
    public void notifyWebSocketOnBinaryMessageLarge(ParcelFileDescriptor r3, int r4) {
        this.mProxy.notifyWebSocketOnBinaryMessageLarge(r3, r4);     // Catch: RemoteException -> L5 DeadObjectException -> L7
    L13:
        return;
    L7:
        e = e;
        String r5 = "DeadObjectException";
    L9:
        Log.e(r5, "notifyWebSocketOnBinaryMessageLarge", e);
        return;
    L5:
        e = e;
        r5 = "YYrtGameProxy";
        goto L9
    }

    @Override // org.cocos2dx.lib.YYRtGameProxy
    public void notifyWebSocketOnClose(String r3, int r4) {
        this.mProxy.notifyWebSocketOnClose(r3, r4);     // Catch: RemoteException -> L5 DeadObjectException -> L7
    L13:
        return;
    L7:
        e = e;
        String r5 = "DeadObjectException";
    L9:
        Log.e(r5, "notifyWebSocketOnClose", e);
        return;
    L5:
        e = e;
        r5 = "YYrtGameProxy";
        goto L9
    }

    @Override // org.cocos2dx.lib.YYRtGameProxy
    public void notifyWebSocketOnError(String r3, int r4) {
        this.mProxy.notifyWebSocketOnError(r3, r4);     // Catch: RemoteException -> L5 DeadObjectException -> L7
    L13:
        return;
    L7:
        e = e;
        String r5 = "DeadObjectException";
    L9:
        Log.e(r5, "notifyWebSocketOnError", e);
        return;
    L5:
        e = e;
        r5 = "YYrtGameProxy";
        goto L9
    }

    @Override // org.cocos2dx.lib.YYRtGameProxy
    public void notifyWebSocketOnOpen(String r3, int r4) {
        this.mProxy.notifyWebSocketOnOpen(r3, r4);     // Catch: RemoteException -> L5 DeadObjectException -> L7
    L13:
        return;
    L7:
        e = e;
        String r5 = "DeadObjectException";
    L9:
        Log.e(r5, "notifyWebSocketOnOpen", e);
        return;
    L5:
        e = e;
        r5 = "YYrtGameProxy";
        goto L9
    }

    @Override // org.cocos2dx.lib.YYRtGameProxy
    public void notifyWebSocketOnStringMessage(String r3, int r4) {
        this.mProxy.notifyWebSocketOnStringMessage(r3, r4);     // Catch: RemoteException -> L5 DeadObjectException -> L7
    L13:
        return;
    L7:
        e = e;
        String r5 = "DeadObjectException";
    L9:
        Log.e(r5, "notifyWebSocketOnStringMessage", e);
        return;
    L5:
        e = e;
        r5 = "YYrtGameProxy";
        goto L9
    }

    @Override // org.cocos2dx.lib.YYRtGameProxy
    public void onDestroy() {
        this.mProxy.onDestroy();     // Catch: RemoteException -> L5 DeadObjectException -> L7
    L13:
        return;
    L7:
        e = e;
        String r2 = "DeadObjectException";
    L9:
        Log.e(r2, "onDestroy", e);
        return;
    L5:
        e = e;
        r2 = "YYrtGameProxy";
        goto L9
    }

    @Override // org.cocos2dx.lib.YYRtGameProxy
    public void onPause() {
        this.mProxy.onPause();     // Catch: RemoteException -> L5 DeadObjectException -> L7
    L13:
        return;
    L7:
        e = e;
        String r2 = "DeadObjectException";
    L9:
        Log.e(r2, "onPause", e);
        return;
    L5:
        e = e;
        r2 = "YYrtGameProxy";
        goto L9
    }

    @Override // org.cocos2dx.lib.YYRtGameProxy
    public void onResume() {
        this.mProxy.onResume();     // Catch: RemoteException -> L5 DeadObjectException -> L7
    L13:
        return;
    L7:
        e = e;
        String r2 = "DeadObjectException";
    L9:
        Log.e(r2, "onResume", e);
        return;
    L5:
        e = e;
        r2 = "YYrtGameProxy";
        goto L9
    }

    @Override // org.cocos2dx.lib.YYRtGameProxy
    public void onSurfaceChange(Surface r3, int r4, int r5, int r6) {
        this.mProxy.onSurfaceChange(r3, r4, r5, r6);     // Catch: RemoteException -> L5 DeadObjectException -> L7
    L13:
        return;
    L7:
        e = e;
        String r7 = "DeadObjectException";
    L9:
        Log.e(r7, "onSurfaceChange", e);
        return;
    L5:
        e = e;
        r7 = "YYrtGameProxy";
        goto L9
    }

    @Override // org.cocos2dx.lib.YYRtGameProxy
    public void onSurfaceCreate(Surface r3) {
        this.mProxy.onSurfaceCreate(r3);     // Catch: RemoteException -> L5 DeadObjectException -> L7
    L13:
        return;
    L7:
        e = e;
        String r1 = "DeadObjectException";
    L9:
        Log.e(r1, "onSurfaceCreate", e);
        return;
    L5:
        e = e;
        r1 = "YYrtGameProxy";
        goto L9
    }

    @Override // org.cocos2dx.lib.YYRtGameProxy
    public void onSurfaceDestroy(Surface r3) {
        this.mProxy.onSurfaceDestroy(r3);     // Catch: RemoteException -> L5 DeadObjectException -> L7
    L13:
        return;
    L7:
        e = e;
        String r1 = "DeadObjectException";
    L9:
        Log.e(r1, "onSurfaceDestroy", e);
        return;
    L5:
        e = e;
        r1 = "YYrtGameProxy";
        goto L9
    }

    @Override // org.cocos2dx.lib.YYRtGameProxy
    public void sendMessage(String r3, Map r4, int r5) {
        this.mProxy.sendMessage(r3, r4, r5);     // Catch: RemoteException -> L5 DeadObjectException -> L7
    L13:
        return;
    L7:
        e = e;
        String r6 = "DeadObjectException";
    L9:
        Log.e(r6, "sendMessage", e);
        return;
    L5:
        e = e;
        r6 = "YYrtGameProxy";
        goto L9
    }

    public void setFailureListener(FailureListener r1) {
        this.mFailureListener = r1;
    }

    @Override // org.cocos2dx.lib.YYRtGameProxy
    public void setJsDebugInfoListener(JsDebugInfoListener r3) {
        this.mProxy.setJsDebugInfoListener(r3);     // Catch: RemoteException -> L5 DeadObjectException -> L7
    L13:
        return;
    L7:
        e = e;
        String r1 = "DeadObjectException";
    L9:
        Log.e(r1, "initJsEditBoxEvent", e);
        return;
    L5:
        e = e;
        r1 = "YYrtGameProxy";
        goto L9
    }

    @Override // org.cocos2dx.lib.YYRtGameProxy
    public boolean startGame(Map r3) {
        this.mProxy.startGame(r3);     // Catch: RemoteException -> L6 DeadObjectException -> L8
        return true;
    L8:
        e = e;
        String r1 = "DeadObjectException";
    L10:
        Log.e(r1, "startGame", e);
        FailureListener r4 = this.mFailureListener;
        if (r4 == null) goto L17;
        r4.startGameFailure();
        return false;
    L17:
        return false;
    L6:
        e = e;
        r1 = "YYrtGameProxy";
        goto L10
    }
}
