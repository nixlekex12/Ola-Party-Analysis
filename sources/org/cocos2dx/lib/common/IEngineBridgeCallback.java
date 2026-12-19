package org.cocos2dx.lib.common;

/* JADX INFO: loaded from: classes12.dex */
public interface IEngineBridgeCallback {
    void onExceptionAndReqExit(int r1);

    void onExitFailure(int r1);

    void onExitSuccess();

    void onStartGameFailure(int r1);

    void onStartGameFailure(int r1, String r2);

    void onStartGameSuccess();

    void onStartRuntimeFailure(int r1);

    void onStartRuntimeSuccess();
}
