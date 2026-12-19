package com.facebook.ads.redexgen.X;

import android.widget.MediaController;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class R2 implements MediaController.MediaPlayerControl {
    public static String[] A01;
    public final /* synthetic */ TextureViewSurfaceTextureListenerC3405Jv A00;

    static {
        A01 = new String[]{"T46fCpiGc88W2sm67KitVw29EyPc3", "CnzVRlVQiaWVzZBS", "ndpW2a6BPo0GfPTTlqn3VUL3zbZB353", "6dBvfVqLyh6nhF4N5m", "imXeYKfRY50epxOYIoCDJpdee5DGPOn9", "a2YCts1Ck8i", "mjIxnllGj7l0AybsaVU42LegCoMqgA9", "OPSSIwvLFtyh4B3JmayX8W92hCUnvGiN"};
    }

    public R2(TextureViewSurfaceTextureListenerC3405Jv r1) {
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
        if (TextureViewSurfaceTextureListenerC3405Jv.A01(this.A00) != null) goto L5;
        return 0;
    L5:
        return TextureViewSurfaceTextureListenerC3405Jv.A01(this.A00).A04();
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public final int getBufferPercentage() {
        if (TextureViewSurfaceTextureListenerC3405Jv.A01(this.A00) != null) goto L5;
        return 0;
    L5:
        return TextureViewSurfaceTextureListenerC3405Jv.A01(this.A00).A05();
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
        if (TextureViewSurfaceTextureListenerC3405Jv.A01(this.A00) != null) goto L5;
    L8:
        return false;
    L5:
        if (TextureViewSurfaceTextureListenerC3405Jv.A01(this.A00).A0J() == false) goto L8;
        return true;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public final void pause() {
        if (TextureViewSurfaceTextureListenerC3405Jv.A02(this.A00) == null) goto L10;
        RC r3 = TextureViewSurfaceTextureListenerC3405Jv.A02(this.A00);
        String[] r2 = A01;
        String r1 = r2[1];
        String r0 = r2[5];
        if (r1.length() == r0.length()) goto L9;
        A01[3] = "BHfWGVDMvGTMo8ZI3A6S5KtrLH6Ee";
        r3.ACD();
        return;
    L9:
        throw new RuntimeException();
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public final void seekTo(int r2) {
        this.A00.seekTo(r2);
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public final void start() {
        if (TextureViewSurfaceTextureListenerC3405Jv.A02(this.A00) == null) goto L6;
        TextureViewSurfaceTextureListenerC3405Jv.A02(this.A00).ACE();
        return;
    }
}
