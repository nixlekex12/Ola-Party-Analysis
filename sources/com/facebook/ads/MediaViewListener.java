package com.facebook.ads;

import androidx.annotation.Keep;

/* JADX INFO: loaded from: classes2.dex */
@Keep
public interface MediaViewListener {
    void onComplete(MediaView r1);

    void onEnterFullscreen(MediaView r1);

    void onExitFullscreen(MediaView r1);

    void onFullscreenBackground(MediaView r1);

    void onFullscreenForeground(MediaView r1);

    void onPause(MediaView r1);

    void onPlay(MediaView r1);

    void onVolumeChange(MediaView r1, float r2);
}
