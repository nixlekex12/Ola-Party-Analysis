package org.cocos2dx.lib;

import android.view.MotionEvent;
import java.util.Map;

/* JADX INFO: loaded from: classes11.dex */
public interface ICocos2dxLauncherCallback {
    void onAddGameResourceFailure(String r1, String r2);

    void onAddGameResourceSuccess(String r1);

    void onExitGameError(int r1);

    void onExitGameFailure(int r1, String r2);

    void onExitGameSuccess();

    void onGameReady();

    void onHttpConnectionAbort(int r1);

    void onHttpConnectionSend(int r1, String r2, byte[] r3, String r4, int r5, int r6, int r7, int r8);

    void onNotifyNetProxySendData(String r1, byte[] r2, byte[] r3);

    boolean onPreHandleTouchEvent(MotionEvent r1);

    void onReceiveMessage(String r1, Map<String, Object> r2, int r3);

    Object onReceiveMessageSync(String r1, Map<String, Object> r2, int r3);

    void onReportException(int r1, String r2, String r3, String r4, String r5);

    void onSetCrashExtensionField(String r1);

    void onStartGameFailure(int r1, String r2);

    void onStartGameSuccess();

    void onStartRuntimeFailure(int r1, String r2);

    void onStartRuntimeSuccess();

    void onStatisticEvent(String r1, String r2);

    void onTryDownloadFile(String r1, int r2);

    void onWebSocketRequestClose(int r1);

    void onWebSocketRequestOpen(String r1, String r2, int r3);

    void onWebSocketRequestSendBinary(byte[] r1, int r2);

    void onWebSocketRequestSendString(String r1, int r2);
}
