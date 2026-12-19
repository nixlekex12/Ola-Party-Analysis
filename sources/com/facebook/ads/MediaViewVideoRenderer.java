package com.facebook.ads;

import android.annotation.TargetApi;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.FloatRange;
import androidx.annotation.IntRange;
import androidx.annotation.Keep;
import androidx.annotation.Nullable;
import com.facebook.ads.internal.api.AdComponentFrameLayout;
import com.facebook.ads.internal.api.AdViewConstructorParams;
import com.facebook.ads.internal.api.MediaViewVideoRendererApi;
import com.facebook.ads.internal.dynamicloading.DynamicLoaderFactory;

/* JADX INFO: loaded from: classes2.dex */
@Keep
public abstract class MediaViewVideoRenderer extends AdComponentFrameLayout {
    private MediaViewVideoRendererApi mMediaViewVideoRendererApi;

    @Nullable
    @Deprecated
    protected NativeAd nativeAd;

    @Deprecated
    protected VideoAutoplayBehavior videoAutoplayBehavior;

    public MediaViewVideoRenderer(Context r2) {
        super(r2);
        initialize(new AdViewConstructorParams(r2));
    }

    public MediaViewVideoRenderer(Context r2, AttributeSet r3) {
        super(r2, r3);
        initialize(new AdViewConstructorParams(r2, r3));
    }

    public MediaViewVideoRenderer(Context r2, AttributeSet r3, int r4) {
        super(r2, r3, r4);
        initialize(new AdViewConstructorParams(r2, r3, r4));
    }

    @TargetApi(21)
    public MediaViewVideoRenderer(Context r2, AttributeSet r3, int r4, int r5) {
        super(r2, r3, r4, r5);
        initialize(new AdViewConstructorParams(r2, r3, r4, r5));
    }

    private void initialize(AdViewConstructorParams r2) {
        MediaViewVideoRendererApi r0 = DynamicLoaderFactory.makeLoader(r2.getContext()).createMediaViewVideoRendererApi();
        this.mMediaViewVideoRendererApi = r0;
        attachAdComponentViewApi(r0);
        this.mMediaViewVideoRendererApi.initialize(r2, this);
    }

    @Override // com.facebook.ads.internal.api.AdComponentFrameLayout, android.view.ViewGroup, com.facebook.ads.internal.api.AdComponentView
    public void addView(View r1) {
    }

    @Override // com.facebook.ads.internal.api.AdComponentFrameLayout, android.view.ViewGroup, com.facebook.ads.internal.api.AdComponentView
    public void addView(View r1, int r2) {
    }

    @Override // com.facebook.ads.internal.api.AdComponentFrameLayout, android.view.ViewGroup, com.facebook.ads.internal.api.AdComponentView
    public void addView(View r1, int r2, int r3) {
    }

    @Override // com.facebook.ads.internal.api.AdComponentFrameLayout, android.view.ViewGroup, com.facebook.ads.internal.api.AdComponentView
    public void addView(View r1, int r2, ViewGroup.LayoutParams r3) {
    }

    @Override // com.facebook.ads.internal.api.AdComponentFrameLayout, android.view.ViewGroup, android.view.ViewManager, com.facebook.ads.internal.api.AdComponentView
    public void addView(View r1, ViewGroup.LayoutParams r2) {
    }

    @Deprecated
    public void destroy() {
    }

    public final void disengageSeek(VideoStartReason r2) {
        this.mMediaViewVideoRendererApi.disengageSeek(r2);
    }

    public final void engageSeek() {
        this.mMediaViewVideoRendererApi.engageSeek();
    }

    @IntRange
    public final int getCurrentTimeMs() {
        return this.mMediaViewVideoRendererApi.getCurrentTimeMs();
    }

    @IntRange
    public final int getDuration() {
        return this.mMediaViewVideoRendererApi.getDuration();
    }

    public MediaViewVideoRendererApi getMediaViewVideoRendererApi() {
        return this.mMediaViewVideoRendererApi;
    }

    @Deprecated
    final View getVideoView() {
        return this.mMediaViewVideoRendererApi.getVideoView();
    }

    @FloatRange
    public final float getVolume() {
        return this.mMediaViewVideoRendererApi.getVolume();
    }

    public void onCompleted() {
    }

    public void onError() {
    }

    public void onPaused() {
    }

    public void onPlayed() {
    }

    public void onPrepared() {
    }

    public void onSeek() {
    }

    public void onSeekDisengaged() {
    }

    public void onSeekEngaged() {
    }

    public void onVolumeChanged() {
    }

    public final void pause(boolean r2) {
        this.mMediaViewVideoRendererApi.pause(r2);
    }

    public final void play(VideoStartReason r2) {
        this.mMediaViewVideoRendererApi.play(r2);
    }

    public final void seekTo(@IntRange int r2) {
        this.mMediaViewVideoRendererApi.seekTo(r2);
    }

    @Deprecated
    final void setListener(Object r1) {
    }

    @Deprecated
    public void setNativeAd(NativeAd r1) {
        this.nativeAd = r1;
        this.videoAutoplayBehavior = r1.getVideoAutoplayBehavior();
    }

    public final void setVolume(@FloatRange float r2) {
        this.mMediaViewVideoRendererApi.setVolume(r2);
    }

    public boolean shouldAllowBackgroundPlayback() {
        return false;
    }

    public final boolean shouldAutoplay() {
        return this.mMediaViewVideoRendererApi.shouldAutoplay();
    }

    @Deprecated
    public void unsetNativeAd() {
        this.nativeAd = null;
        this.videoAutoplayBehavior = VideoAutoplayBehavior.DEFAULT;
    }
}
