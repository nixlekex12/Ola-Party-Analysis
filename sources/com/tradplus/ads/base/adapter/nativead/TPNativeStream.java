package com.tradplus.ads.base.adapter.nativead;

/* JADX INFO: loaded from: classes4.dex */
public abstract class TPNativeStream {
    public TPNativeStream() {
    }

    public abstract void autoStart();

    public abstract void finish();

    public abstract Object getNetworkAdObject();

    public abstract String getVideoUrl();

    public abstract void pause(long r1);

    public abstract void play();

    public abstract void resume(long r1);

    public abstract void startError(int r1, int r2);

    public abstract void stop(long r1);

    public abstract void videoBreak(long r1);

    public abstract void videoError(long r1, int r3, int r4);
}
