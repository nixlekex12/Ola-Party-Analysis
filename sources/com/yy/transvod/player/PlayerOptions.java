package com.yy.transvod.player;

import com.yy.transvod.player.custom.ICustomGLRender;

/* JADX INFO: loaded from: classes10.dex */
public class PlayerOptions {
    public int audioCodec;
    public String cacheDirectory;
    public boolean clearRender;

    @Deprecated
    public boolean directRenderToSurface;
    public boolean forceUse601ColorStandard;
    private ICustomGLRender mCustomOpenGLRender;
    public int playerMode;
    public int samplerFilter;
    public boolean usingSurfaceView;
    public int videoCodec;
    public int videoSeekMode;

    public PlayerOptions() {
        this.videoCodec = 1;
        this.videoSeekMode = 1;
        this.playerMode = 1;
    }

    public ICustomGLRender getCustomOpenGLRender() {
        return this.mCustomOpenGLRender;
    }

    public void registerCustomOpenGLRender(ICustomGLRender r1) {
        this.mCustomOpenGLRender = r1;
    }
}
