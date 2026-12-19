package com.yy.transvod.player.mediafilter;

/* JADX INFO: loaded from: classes10.dex */
public interface IController {
    void connect();

    void disconnect();

    int getAvSyncStrategy();

    int getStatus();

    void handlerror(int r1);

    boolean isAuidoSetuped();

    boolean isAvAlignEnabled();

    boolean isVideoSetuped();

    void release();

    void setAvAlignEnable(boolean r1);

    void setAvSyncStrategy(int r1);

    void setup();

    void stop();
}
