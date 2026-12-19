package org.cocos2dx.lib.common;

/* JADX INFO: loaded from: classes12.dex */
public interface ILauncherStageCallback {
    void onDestroyFailure(int r1);

    void onDestroySuccess();

    void onInitFailure(int r1, String r2);

    void onInitSuccess();

    void onStartFailure(int r1, String r2);

    void onStartSuccess();
}
