package com.facebook.ads.redexgen.X;

import android.net.Uri;
import android.view.View;

/* JADX INFO: loaded from: assets/audience_network.dex */
public interface R9 {
    void A8Q();

    boolean A8b();

    boolean A8c();

    boolean A9B();

    void ADu(boolean r1, int r2);

    void AGN(int r1);

    void AGS(QM r1, int r2);

    void AGZ(int r1);

    void destroy();

    int getCurrentPosition();

    int getDuration();

    long getInitialBufferTime();

    QM getStartReason();

    RB getState();

    int getVideoHeight();

    int getVideoWidth();

    View getView();

    float getVolume();

    void seekTo(int r1);

    void setBackgroundPlaybackEnabled(boolean r1);

    void setControlsAnchorView(View r1);

    void setFullScreen(boolean r1);

    void setRequestedVolume(float r1);

    void setVideoMPD(String r1);

    void setVideoStateChangeListener(RC r1);

    void setup(Uri r1);
}
