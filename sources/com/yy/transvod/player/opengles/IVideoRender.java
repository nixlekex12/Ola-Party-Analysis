package com.yy.transvod.player.opengles;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.View;
import com.yy.transvod.player.common.IYYThread;
import com.yy.transvod.player.mediacodec.MediaInfo;
import com.yy.transvod.player.mediacodec.MediaSample;

/* JADX INFO: loaded from: classes10.dex */
public interface IVideoRender {
    boolean available();

    void destroyWindow();

    void disableGlSurface(boolean r1);

    void draw(MediaSample r1);

    int getDisplayMode();

    Surface getInputSurface();

    SurfaceTexture getSurfaceTexture();

    View getView();

    Object getWindow();

    void init(Object r1);

    void setClearColor(float r1, float r2, float r3, float r4);

    void setDisplayMode(int r1);

    void setIsSpecialMp4WithAlpha(boolean r1);

    void setMode(int r1, int r2, int r3);

    void setOnOpenGLRenderMessageListener(OpenGLRender.OnOpenGLRenderMessageListener r1);

    void setOnViewSurfaceListener(IViewSurface r1);

    void setOrientateMode(int r1);

    void setRotateMode(int r1);

    void setVideoRTypeAndDARatio(int r1, float r2);

    void setYYThread(IYYThread r1);

    void setup();

    void stop();

    void updateInfo(MediaInfo r1);
}
