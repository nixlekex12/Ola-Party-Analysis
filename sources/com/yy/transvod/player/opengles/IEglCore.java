package com.yy.transvod.player.opengles;

/* JADX INFO: loaded from: classes10.dex */
public interface IEglCore {
    boolean available();

    boolean createSurface(Object r1);

    void destroySurface();

    int getDisplayHeight();

    int getDisplayWidth();

    Object getEglContext();

    int getSurfaceType();

    boolean isSurfaceValid(Object r1);

    boolean makeCurrent(boolean r1, boolean r2);

    void release();

    void setup(Object r1);

    boolean swapBuffer();
}
