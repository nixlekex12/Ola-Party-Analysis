package com.yy.webgame.ar;

/* JADX INFO: loaded from: classes10.dex */
public interface IARGameRendererCallback {
    void onPauseAudio(int r1);

    int onPlayAudio(String r1, boolean r2);

    void onResumeAudio(int r1);

    void onStopAudio(int r1);
}
