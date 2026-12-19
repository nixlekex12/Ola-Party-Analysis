package com.facebook.ads.redexgen.X;

import android.widget.MediaController;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class R6 implements MediaController.MediaPlayerControl {
    public static String[] A01;
    public final /* synthetic */ TextureViewSurfaceTextureListenerC3404Ju A00;

    static {
        A01 = new String[]{"hSLXxwS3ED2PXa4HWxT5O8AkoZWeLCaL", "Gmogcdio2x0gXeHeLgUduGgoR45wUaaW", "srtP07DjK9aYu1B8NyoR8EE0J7RhN7X5", "MH7", "NBYiw3cvWUp2yNoHdye4I6uBFIshebL3", "osH0FOpWNHuyeeWL1EivPIw0cJCzEheb", "y4KJdcSo65PTSQflVKQ3KiIVJaTfePYu", "FLJEaU0xa"};
    }

    public R6(TextureViewSurfaceTextureListenerC3404Ju r1) {
        this.A00 = r1;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public final boolean canPause() {
        return true;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public final boolean canSeekBackward() {
        return true;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public final boolean canSeekForward() {
        return true;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public final int getAudioSessionId() {
        if (TextureViewSurfaceTextureListenerC3404Ju.A00(this.A00) != null) goto L5;
        return 0;
    L5:
        return TextureViewSurfaceTextureListenerC3404Ju.A00(this.A00).getAudioSessionId();
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public final int getBufferPercentage() {
        return 0;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public final int getCurrentPosition() {
        return this.A00.getCurrentPosition();
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public final int getDuration() {
        return this.A00.getDuration();
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public final boolean isPlaying() {
        if (TextureViewSurfaceTextureListenerC3404Ju.A00(this.A00) == null) goto L10;
        TextureViewSurfaceTextureListenerC3404Ju r3 = this.A00;
        if (A01[3].length() == 27) goto L12;
        A01[1] = "lkPRs4KbLtabABAzVL2ijXaoS745wM0q";
        if (TextureViewSurfaceTextureListenerC3404Ju.A00(r3).isPlaying() == false) goto L10;
        return true;
    L12:
        throw new RuntimeException();
    L10:
        return false;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public final void pause() {
        if (TextureViewSurfaceTextureListenerC3404Ju.A02(this.A00) == null) goto L6;
        TextureViewSurfaceTextureListenerC3404Ju.A02(this.A00).ACD();
        return;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public final void seekTo(int r2) {
        this.A00.seekTo(r2);
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public final void start() {
        if (TextureViewSurfaceTextureListenerC3404Ju.A02(this.A00) == null) goto L6;
        TextureViewSurfaceTextureListenerC3404Ju.A02(this.A00).ACE();
        return;
    }
}
