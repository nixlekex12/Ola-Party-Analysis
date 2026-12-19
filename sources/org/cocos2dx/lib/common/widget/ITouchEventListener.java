package org.cocos2dx.lib.common.widget;

/* JADX INFO: loaded from: classes12.dex */
public interface ITouchEventListener {
    void handleActionCancel(int[] r1, float[] r2, float[] r3);

    void handleActionDown(int r1, float r2, float r3);

    void handleActionMove(int[] r1, float[] r2, float[] r3);

    void handleActionUp(int r1, float r2, float r3);

    void handleKeyDown(int r1);

    void handleKeyUp(int r1);
}
