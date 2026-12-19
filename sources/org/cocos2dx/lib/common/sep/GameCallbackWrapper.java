package org.cocos2dx.lib.common.sep;

import android.os.DeadObjectException;
import android.view.MotionEvent;
import java.util.Map;
import org.cocos2dx.lib.Log;
import org.cocos2dx.lib.YYRtGameCallback;
import org.cocos2dx.lib.common.sep.service.YYRtServiceHelper;

/* JADX INFO: loaded from: classes12.dex */
public class GameCallbackWrapper extends YYRtGameCallback.Stub {
    private final YYRtGameCallback.Stub mCallback;

    public GameCallbackWrapper(YYRtGameCallback.Stub r1) {
        this.mCallback = r1;
    }

    private void handleDeadObjectException() {
        YYRtServiceHelper.checkMainProcessAliveAndKill();
    }

    @Override // org.cocos2dx.lib.YYRtGameCallback
    public void onAddGameResourceFailure(String r3, String r4) {
        this.mCallback.onAddGameResourceFailure(r3, r4);     // Catch: Exception -> L5 DeadObjectException -> L7
    L13:
        return;
    L7:
        e = move-exception;
        Log.e("LuaCallbackWrapper_DEADOBJ", "onAddGameResourceFailure", e);
        handleDeadObjectException();
        return;
    L5:
        e = move-exception;
        Log.e("LuaCallbackWrapper", "onAddGameResourceFailure", e);
    }

    @Override // org.cocos2dx.lib.YYRtGameCallback
    public void onAddGameResourceSuccess(String r3) {
        this.mCallback.onAddGameResourceSuccess(r3);     // Catch: Exception -> L5 DeadObjectException -> L7
    L13:
        return;
    L7:
        e = move-exception;
        Log.e("LuaCallbackWrapper_DEADOBJ", "onAddGameResourceSuccess", e);
        handleDeadObjectException();
        return;
    L5:
        e = move-exception;
        Log.e("LuaCallbackWrapper", "onAddGameResourceSuccess", e);
    }

    @Override // org.cocos2dx.lib.YYRtGameCallback
    public void onDestroyFailure(int r3) {
        this.mCallback.onDestroyFailure(r3);     // Catch: Exception -> L5 DeadObjectException -> L7
    L13:
        return;
    L7:
        e = move-exception;
        Log.e("LuaCallbackWrapper_DEADOBJ", "onDestroyFailure", e);
        handleDeadObjectException();
        return;
    L5:
        e = move-exception;
        Log.e("LuaCallbackWrapper", "onDestroyFailure", e);
    }

    @Override // org.cocos2dx.lib.YYRtGameCallback
    public void onDestroySuccess() {
        this.mCallback.onDestroySuccess();     // Catch: Exception -> L5 DeadObjectException -> L7
    L13:
        return;
    L7:
        e = move-exception;
        Log.e("LuaCallbackWrapper_DEADOBJ", "onDestroySuccess", e);
        handleDeadObjectException();
        return;
    L5:
        e = move-exception;
        Log.e("LuaCallbackWrapper", "onDestroySuccess", e);
    }

    @Override // org.cocos2dx.lib.YYRtGameCallback
    public void onHttpConnectionAbort(int r3) {
        this.mCallback.onHttpConnectionAbort(r3);     // Catch: Exception -> L5 DeadObjectException -> L7
    L13:
        return;
    L7:
        e = move-exception;
        Log.e("LuaCallbackWrapper_DEADOBJ", "onHttpConnectionAbort", e);
        handleDeadObjectException();
        return;
    L5:
        e = move-exception;
        Log.e("LuaCallbackWrapper", "onHttpConnectionAbort", e);
    }

    @Override // org.cocos2dx.lib.YYRtGameCallback
    public void onHttpConnectionSend(int r13, String r14, byte[] r15, String r16, int r17, int r18, int r19, int r20) {
        this.mCallback.onHttpConnectionSend(r13, r14, r15, r16, r17, r18, r19, r20);     // Catch: Exception -> L5 DeadObjectException -> L7
    L13:
        return;
    L7:
        e = move-exception;
        Log.e("LuaCallbackWrapper_DEADOBJ", "onHttpConnectionSend", e);
        handleDeadObjectException();
        return;
    L5:
        e = move-exception;
        Log.e("LuaCallbackWrapper", "onHttpConnectionSend", e);
    }

    @Override // org.cocos2dx.lib.YYRtGameCallback
    public void onInitFailure(int r3, String r4) {
        this.mCallback.onInitFailure(r3, r4);     // Catch: Exception -> L5 DeadObjectException -> L7
    L13:
        return;
    L7:
        e = move-exception;
        Log.e("LuaCallbackWrapper_DEADOBJ", "onInitFailure", e);
        handleDeadObjectException();
        return;
    L5:
        e = move-exception;
        Log.e("LuaCallbackWrapper", "onInitFailure", e);
    }

    @Override // org.cocos2dx.lib.YYRtGameCallback
    public void onInitSuccess() {
        this.mCallback.onInitSuccess();     // Catch: Exception -> L5 DeadObjectException -> L7
    L13:
        return;
    L7:
        e = move-exception;
        Log.e("LuaCallbackWrapper_DEADOBJ", "onInitSuccess", e);
        handleDeadObjectException();
        return;
    L5:
        e = move-exception;
        Log.e("LuaCallbackWrapper", "onInitSuccess", e);
    }

    @Override // org.cocos2dx.lib.YYRtGameCallback
    public void onNotifyNetProxySendData(String r3, byte[] r4, byte[] r5) {
        this.mCallback.onNotifyNetProxySendData(r3, r4, r5);     // Catch: Exception -> L5 DeadObjectException -> L7
    L13:
        return;
    L7:
        e = move-exception;
        Log.e("LuaCallbackWrapper_DEADOBJ", "onNotifyNetProxySendData", e);
        handleDeadObjectException();
        return;
    L5:
        e = move-exception;
        Log.e("LuaCallbackWrapper", "onNotifyNetProxySendData", e);
    }

    @Override // org.cocos2dx.lib.YYRtGameCallback
    public boolean onPreHandleTouchEvent(MotionEvent r3) {
        return this.mCallback.onPreHandleTouchEvent(r3);
    L7:
        e = move-exception;
        Log.e("LuaCallbackWrapper_DEADOBJ", "onPreHandleTouchEvent", e);
        handleDeadObjectException();
        return false;
    L5:
        e = move-exception;
        Log.e("LuaCallbackWrapper", "onPreHandleTouchEvent", e);
        return false;
    }

    @Override // org.cocos2dx.lib.YYRtGameCallback
    public void onReceiveMessage(String r3, Map r4, int r5) {
        this.mCallback.onReceiveMessage(r3, r4, r5);     // Catch: Exception -> L5 DeadObjectException -> L7
    L13:
        return;
    L7:
        e = move-exception;
        Log.e("LuaCallbackWrapper_DEADOBJ", "onReceiveMessage", e);
        handleDeadObjectException();
        return;
    L5:
        e = move-exception;
        Log.e("LuaCallbackWrapper", "onReceiveMessage", e);
    }

    @Override // org.cocos2dx.lib.YYRtGameCallback
    public String onReceiveMessageSync(String r3, Map r4, int r5) {
        return this.mCallback.onReceiveMessageSync(r3, r4, r5);
    L7:
        e = move-exception;
        Log.e("LuaCallbackWrapper_DEADOBJ", "onReceiveMessageSync", e);
        handleDeadObjectException();
        return "";
    L5:
        e = move-exception;
        Log.e("LuaCallbackWrapper", "onReceiveMessageSync", e);
        return "";
    }

    @Override // org.cocos2dx.lib.YYRtGameCallback
    public void onReportException(int r8, String r9, String r10, String r11, String r12) {
        this.mCallback.onReportException(r8, r9, r10, r11, r12);     // Catch: Exception -> L5 DeadObjectException -> L7
    L13:
        return;
    L7:
        e = move-exception;
        Log.e("LuaCallbackWrapper_DEADOBJ", "onReportException", e);
        handleDeadObjectException();
        return;
    L5:
        e = move-exception;
        Log.e("LuaCallbackWrapper", "onReportException", e);
    }

    @Override // org.cocos2dx.lib.YYRtGameCallback
    public void onSetCrashExtensionField(String r3) {
        this.mCallback.onSetCrashExtensionField(r3);     // Catch: Exception -> L5 DeadObjectException -> L7
    L13:
        return;
    L7:
        e = move-exception;
        Log.e("LuaCallbackWrapper_DEADOBJ", "onSetCrashExtensionField", e);
        handleDeadObjectException();
        return;
    L5:
        e = move-exception;
        Log.e("LuaCallbackWrapper", "onSetCrashExtensionField", e);
    }

    @Override // org.cocos2dx.lib.YYRtGameCallback
    public void onStartFailure(int r3, String r4) {
        this.mCallback.onStartFailure(r3, r4);     // Catch: Exception -> L5 DeadObjectException -> L7
    L13:
        return;
    L7:
        e = move-exception;
        Log.e("LuaCallbackWrapper_DEADOBJ", "onStartFailure", e);
        handleDeadObjectException();
        return;
    L5:
        e = move-exception;
        Log.e("LuaCallbackWrapper", "onStartFailure", e);
    }

    @Override // org.cocos2dx.lib.YYRtGameCallback
    public void onStartSuccess() {
        this.mCallback.onStartSuccess();     // Catch: Exception -> L5 DeadObjectException -> L7
    L13:
        return;
    L7:
        e = move-exception;
        Log.e("LuaCallbackWrapper_DEADOBJ", "onStartSuccess", e);
        handleDeadObjectException();
        return;
    L5:
        e = move-exception;
        Log.e("LuaCallbackWrapper", "onStartSuccess", e);
    }

    @Override // org.cocos2dx.lib.YYRtGameCallback
    public void onStatisticEvent(String r3, String r4) {
        this.mCallback.onStatisticEvent(r3, r4);     // Catch: Exception -> L5 DeadObjectException -> L7
    L13:
        return;
    L7:
        e = move-exception;
        Log.e("LuaCallbackWrapper_DEADOBJ", "onStatisticEvent", e);
        handleDeadObjectException();
        return;
    L5:
        e = move-exception;
        Log.e("LuaCallbackWrapper", "onStatisticEvent", e);
    }

    @Override // org.cocos2dx.lib.YYRtGameCallback
    public void onTryDownloadFile(String r3, int r4) {
        this.mCallback.onTryDownloadFile(r3, r4);     // Catch: Exception -> L5 DeadObjectException -> L7
    L13:
        return;
    L7:
        e = move-exception;
        Log.e("LuaCallbackWrapper_DEADOBJ", "onTryDownloadFile", e);
        handleDeadObjectException();
        return;
    L5:
        e = move-exception;
        Log.e("LuaCallbackWrapper", "onTryDownloadFile", e);
    }

    @Override // org.cocos2dx.lib.YYRtGameCallback
    public void onWebSocketRequestClose(int r3) {
        this.mCallback.onWebSocketRequestClose(r3);     // Catch: Exception -> L5 DeadObjectException -> L7
    L13:
        return;
    L7:
        e = move-exception;
        Log.e("LuaCallbackWrapper_DEADOBJ", "onWebSocketRequestClose", e);
        handleDeadObjectException();
        return;
    L5:
        e = move-exception;
        Log.e("LuaCallbackWrapper", "onWebSocketRequestClose", e);
    }

    @Override // org.cocos2dx.lib.YYRtGameCallback
    public void onWebSocketRequestOpen(String r3, String r4, int r5) {
        this.mCallback.onWebSocketRequestOpen(r3, r4, r5);     // Catch: Exception -> L5 DeadObjectException -> L7
    L13:
        return;
    L7:
        e = move-exception;
        Log.e("LuaCallbackWrapper_DEADOBJ", "onWebSocketRequestOpen", e);
        handleDeadObjectException();
        return;
    L5:
        e = move-exception;
        Log.e("LuaCallbackWrapper", "onWebSocketRequestOpen", e);
    }

    @Override // org.cocos2dx.lib.YYRtGameCallback
    public void onWebSocketRequestSendBinary(byte[] r3, int r4) {
        this.mCallback.onWebSocketRequestSendBinary(r3, r4);     // Catch: Exception -> L5 DeadObjectException -> L7
    L13:
        return;
    L7:
        e = move-exception;
        Log.e("LuaCallbackWrapper_DEADOBJ", "onWebSocketRequestSendBinary", e);
        handleDeadObjectException();
        return;
    L5:
        e = move-exception;
        Log.e("LuaCallbackWrapper", "onWebSocketRequestSendBinary", e);
    }

    @Override // org.cocos2dx.lib.YYRtGameCallback
    public void onWebSocketRequestSendString(String r3, int r4) {
        this.mCallback.onWebSocketRequestSendString(r3, r4);     // Catch: Exception -> L5 DeadObjectException -> L7
    L13:
        return;
    L7:
        e = move-exception;
        Log.e("LuaCallbackWrapper_DEADOBJ", "onWebSocketRequestSendString", e);
        handleDeadObjectException();
        return;
    L5:
        e = move-exception;
        Log.e("LuaCallbackWrapper", "onWebSocketRequestSendString", e);
    }
}
