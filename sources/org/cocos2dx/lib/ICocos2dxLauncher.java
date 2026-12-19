package org.cocos2dx.lib;

import android.app.Activity;
import android.view.View;
import java.util.Map;

/* JADX INFO: loaded from: classes11.dex */
public interface ICocos2dxLauncher {
    void addGameResource(String r1);

    void evalString(String r1);

    ICocos2dxLauncherCallback getCocos2dxLauncherCallback();

    View getGameView();

    View getSurfaceView();

    boolean init(int r1, Activity r2, Map<String, Object> r3);

    void notifyDownloadFileFailure(int r1);

    void notifyDownloadFileProgress(int r1, int r2, byte[] r3, int r4);

    void notifyDownloadFileSuccess(String r1, boolean r2, int r3);

    void notifyHttpConnectionFailure(String r1, int r2);

    void notifyHttpConnectionResponse(int r1, String r2, byte[] r3, int r4);

    void notifyNotDownloadFileRequest(int r1);

    void notifyReceiveDataFromNetProxy(String r1, byte[] r2, byte[] r3);

    void notifyWebSocketOnBinaryMessage(byte[] r1, int r2);

    void notifyWebSocketOnClose(String r1, int r2);

    void notifyWebSocketOnError(String r1, int r2);

    void notifyWebSocketOnOpen(String r1, int r2);

    void notifyWebSocketOnStringMessage(String r1, int r2);

    void onDestroy();

    void onPause();

    void onResume();

    void onWindowFocusChanged(boolean r1);

    void requestExit(Runnable r1);

    void runOnGLThread(Runnable r1);

    void sendMessage(String r1, Map<String, Object> r2, int r3);

    void setCocos2dxLauncherCallback(ICocos2dxLauncherCallback r1);

    void startGame(Activity r1, Map<String, Object> r2);
}
