package org.cocos2dx.lib.common.gl;

import java.util.Map;

/* JADX INFO: loaded from: classes12.dex */
public interface IAppToEngine {
    void addGameResource(String r1);

    void evalString(String r1);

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

    void sendMessage(String r1, Map<String, Object> r2, int r3);
}
