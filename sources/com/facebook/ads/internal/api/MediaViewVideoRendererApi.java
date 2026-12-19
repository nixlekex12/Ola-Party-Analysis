package com.facebook.ads.internal.api;

import android.view.View;
import androidx.annotation.FloatRange;
import androidx.annotation.IntRange;
import androidx.annotation.Keep;
import com.facebook.ads.MediaViewVideoRenderer;
import com.facebook.ads.VideoStartReason;

/* JADX INFO: loaded from: classes2.dex */
@Keep
public interface MediaViewVideoRendererApi extends AdComponentViewApiProvider {
    void destroy();

    void disengageSeek(VideoStartReason r1);

    void engageSeek();

    @IntRange
    int getCurrentTimeMs();

    @IntRange
    int getDuration();

    View getVideoView();

    @FloatRange
    float getVolume();

    void initialize(AdViewConstructorParams r1, MediaViewVideoRenderer r2);

    void pause(boolean r1);

    void play(VideoStartReason r1);

    void seekTo(@IntRange int r1);

    void setVolume(@FloatRange float r1);

    boolean shouldAutoplay();
}
