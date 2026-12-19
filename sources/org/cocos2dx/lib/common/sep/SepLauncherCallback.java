package org.cocos2dx.lib.common.sep;

import android.view.MotionEvent;
import java.util.Map;
import org.cocos2dx.lib.ICocos2dxLauncherCallback;
import org.cocos2dx.lib.Log;
import org.cocos2dx.lib.YYRtGameCallback;
import org.cocos2dx.lib.common.ILauncherStageCallback;
import org.cocos2dx.lib.common.gl.IEngineEventListener;

/* JADX INFO: loaded from: classes12.dex */
public class SepLauncherCallback implements IEngineEventListener, ILauncherStageCallback, ICocos2dxLauncherCallback {
    private final YYRtGameCallback mGameCallback;

    public SepLauncherCallback(YYRtGameCallback r1) {
        this.mGameCallback = r1;
    }

    @Override // org.cocos2dx.lib.common.gl.IEngineEventListener, org.cocos2dx.lib.ICocos2dxLauncherCallback
    public void onAddGameResourceFailure(String r2, String r3) {
        this.mGameCallback.onAddGameResourceFailure(r2, r3);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        Log.e("SepLauncherCallback", "onAddGameResourceFailure", th);
    }

    @Override // org.cocos2dx.lib.common.gl.IEngineEventListener, org.cocos2dx.lib.ICocos2dxLauncherCallback
    public void onAddGameResourceSuccess(String r3) {
        this.mGameCallback.onAddGameResourceSuccess(r3);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        Log.e("SepLauncherCallback", "onAddGameResourceSuccess", th);
    }

    @Override // org.cocos2dx.lib.common.ILauncherStageCallback
    public void onDestroyFailure(int r3) {
        this.mGameCallback.onDestroyFailure(r3);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        Log.e("SepLauncherCallback", "onDestroyFailure", th);
    }

    @Override // org.cocos2dx.lib.common.ILauncherStageCallback
    public void onDestroySuccess() {
        this.mGameCallback.onDestroySuccess();     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        Log.e("SepLauncherCallback", "onDestroySuccess", th);
    }

    @Override // org.cocos2dx.lib.ICocos2dxLauncherCallback
    public void onExitGameError(int r1) {
        onDestroyFailure(r1);
    }

    @Override // org.cocos2dx.lib.ICocos2dxLauncherCallback
    public void onExitGameFailure(int r1, String r2) {
        onDestroyFailure(r1);
    }

    @Override // org.cocos2dx.lib.ICocos2dxLauncherCallback
    public void onExitGameSuccess() {
        onDestroySuccess();
    }

    @Override // org.cocos2dx.lib.ICocos2dxLauncherCallback
    public void onGameReady() {
    }

    @Override // org.cocos2dx.lib.common.gl.IEngineEventListener, org.cocos2dx.lib.ICocos2dxLauncherCallback
    public void onHttpConnectionAbort(int r3) {
        this.mGameCallback.onHttpConnectionAbort(r3);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        Log.e("SepLauncherCallback", "onHttpConnectionAbort", th);
    }

    @Override // org.cocos2dx.lib.common.gl.IEngineEventListener, org.cocos2dx.lib.ICocos2dxLauncherCallback
    public void onHttpConnectionSend(int r12, String r13, byte[] r14, String r15, int r16, int r17, int r18, int r19) {
        this.mGameCallback.onHttpConnectionSend(r12, r13, r14, r15, r16, r17, r18, r19);     // Catch: Throwable -> L5
        return;
    L5:
        th = move-exception;
        Log.e("SepLauncherCallback", "onHttpConnectionSend", th);
    }

    @Override // org.cocos2dx.lib.common.ILauncherStageCallback
    public void onInitFailure(int r2, String r3) {
        this.mGameCallback.onInitFailure(r2, r3);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        Log.e("SepLauncherCallback", "onInitFailure", th);
    }

    @Override // org.cocos2dx.lib.common.ILauncherStageCallback
    public void onInitSuccess() {
        this.mGameCallback.onInitSuccess();     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        Log.e("SepLauncherCallback", "onInitSuccess", th);
    }

    @Override // org.cocos2dx.lib.common.gl.IEngineEventListener, org.cocos2dx.lib.ICocos2dxLauncherCallback
    public void onNotifyNetProxySendData(String r2, byte[] r3, byte[] r4) {
        this.mGameCallback.onNotifyNetProxySendData(r2, r3, r4);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        Log.e("SepLauncherCallback", "onReportException", th);
    }

    @Override // org.cocos2dx.lib.common.gl.IEngineEventListener, org.cocos2dx.lib.ICocos2dxLauncherCallback
    public boolean onPreHandleTouchEvent(MotionEvent r3) {
        this.mGameCallback.onPreHandleTouchEvent(r3);     // Catch: Throwable -> L4
        return false;
    L4:
        th = move-exception;
        Log.e("SepLauncherCallback", "onPreHandleTouchEvent", th);
        return false;
    }

    @Override // org.cocos2dx.lib.common.gl.IEngineEventListener, org.cocos2dx.lib.ICocos2dxLauncherCallback
    public void onReceiveMessage(String r2, Map<String, Object> r3, int r4) {
        this.mGameCallback.onReceiveMessage(r2, r3, r4);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        Log.e("SepLauncherCallback", "onReceiveMessage", th);
    }

    @Override // org.cocos2dx.lib.common.gl.IEngineEventListener, org.cocos2dx.lib.ICocos2dxLauncherCallback
    public Object onReceiveMessageSync(String r2, Map<String, Object> r3, int r4) {
        return this.mGameCallback.onReceiveMessageSync(r2, r3, r4);
    L4:
        th = move-exception;
        Log.e("SepLauncherCallback", "onReportException", th);
        return null;
    }

    @Override // org.cocos2dx.lib.common.gl.IEngineEventListener, org.cocos2dx.lib.ICocos2dxLauncherCallback
    public void onReportException(int r7, String r8, String r9, String r10, String r11) {
        this.mGameCallback.onReportException(r7, r8, r9, r10, r11);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        Log.e("SepLauncherCallback", "onReportException", th);
    }

    @Override // org.cocos2dx.lib.common.gl.IEngineEventListener, org.cocos2dx.lib.ICocos2dxLauncherCallback
    public void onSetCrashExtensionField(String r3) {
        this.mGameCallback.onSetCrashExtensionField(r3);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        Log.e("SepLauncherCallback", "onSetCrashExtensionField", th);
    }

    @Override // org.cocos2dx.lib.common.ILauncherStageCallback
    public void onStartFailure(int r2, String r3) {
        this.mGameCallback.onStartFailure(r2, r3);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        Log.e("SepLauncherCallback", "onStartFailure", th);
    }

    @Override // org.cocos2dx.lib.ICocos2dxLauncherCallback
    public void onStartGameFailure(int r1, String r2) {
        onStartFailure(r1, r2);
    }

    @Override // org.cocos2dx.lib.ICocos2dxLauncherCallback
    public void onStartGameSuccess() {
        onStartSuccess();
    }

    @Override // org.cocos2dx.lib.ICocos2dxLauncherCallback
    public void onStartRuntimeFailure(int r1, String r2) {
        onInitFailure(r1, r2);
    }

    @Override // org.cocos2dx.lib.ICocos2dxLauncherCallback
    public void onStartRuntimeSuccess() {
        onInitSuccess();
    }

    @Override // org.cocos2dx.lib.common.ILauncherStageCallback
    public void onStartSuccess() {
        this.mGameCallback.onStartSuccess();     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        Log.e("SepLauncherCallback", "onStartSuccess", th);
    }

    @Override // org.cocos2dx.lib.common.gl.IEngineEventListener, org.cocos2dx.lib.ICocos2dxLauncherCallback
    public void onStatisticEvent(String r2, String r3) {
        this.mGameCallback.onStatisticEvent(r2, r3);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        Log.e("SepLauncherCallback", "onStatisticEvent", th);
    }

    @Override // org.cocos2dx.lib.common.gl.IEngineEventListener, org.cocos2dx.lib.ICocos2dxLauncherCallback
    public void onTryDownloadFile(String r2, int r3) {
        this.mGameCallback.onTryDownloadFile(r2, r3);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        Log.e("SepLauncherCallback", "onTryDownloadFile", th);
    }

    @Override // org.cocos2dx.lib.common.gl.IEngineEventListener, org.cocos2dx.lib.ICocos2dxLauncherCallback
    public void onWebSocketRequestClose(int r3) {
        this.mGameCallback.onWebSocketRequestClose(r3);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        Log.e("SepLauncherCallback", "onWebSocketRequestClose", th);
    }

    @Override // org.cocos2dx.lib.common.gl.IEngineEventListener, org.cocos2dx.lib.ICocos2dxLauncherCallback
    public void onWebSocketRequestOpen(String r2, String r3, int r4) {
        this.mGameCallback.onWebSocketRequestOpen(r2, r3, r4);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        Log.e("SepLauncherCallback", "onWebSocketRequestOpen", th);
    }

    @Override // org.cocos2dx.lib.common.gl.IEngineEventListener, org.cocos2dx.lib.ICocos2dxLauncherCallback
    public void onWebSocketRequestSendBinary(byte[] r2, int r3) {
        this.mGameCallback.onWebSocketRequestSendBinary(r2, r3);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        Log.e("SepLauncherCallback", "onWebSocketRequestSendBinary", th);
    }

    @Override // org.cocos2dx.lib.common.gl.IEngineEventListener, org.cocos2dx.lib.ICocos2dxLauncherCallback
    public void onWebSocketRequestSendString(String r2, int r3) {
        this.mGameCallback.onWebSocketRequestSendString(r2, r3);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        Log.e("SepLauncherCallback", "onWebSocketRequestSendString", th);
    }
}
