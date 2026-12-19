package org.cocos2dx.lib.common.launcher;

/* JADX INFO: loaded from: classes12.dex */
public interface IGameStageCallbackInterceptor {
    boolean onStartGameFailure(int r1, String r2);

    boolean onStartGameSuccess();

    boolean onStartRuntimeFailure(int r1, String r2);

    boolean onStartRuntimeSuccess();
}
