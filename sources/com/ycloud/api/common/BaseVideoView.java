package com.ycloud.api.common;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import com.ycloud.api.config.i;
import com.ycloud.gpuimagefilter.filter.j0;
import com.ycloud.gpuimagefilter.param.x;
import com.ycloud.mediaprocess.k;
import com.ycloud.player.widget.MediaPlayerListener;
import com.ycloud.svplayer.DecoderFactory;
import com.ycloud.svplayer.MediaPlayer;
import com.ycloud.svplayer.SvVideoViewInternal;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes4.dex */
public class BaseVideoView extends SurfaceView implements SurfaceHolder.Callback, c {
    private static AtomicLong f;
    e a;
    Context b;
    private long c;
    private String d;

    static {
        f = new AtomicLong(1);
    }

    public BaseVideoView(Context r3) {
        super(r3);
        this.d = "BaseVideoView";
        this.b = r3;
        this.c = f.getAndIncrement();
        this.d = "BaseVideoView(playerid=" + this.c + ")";
        b();
    }

    public BaseVideoView(Context r3, AttributeSet r4) {
        this(r3, r4, 0);
        this.b = r3;
        this.c = f.getAndIncrement();
        this.d = "BaseVideoView(playerid=" + this.c + ")";
        b();
    }

    public BaseVideoView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        this.d = "BaseVideoView";
        this.b = r1;
        this.c = f.getAndIncrement();
        this.d = "BaseVideoView(playerid=" + this.c + ")";
        b();
    }

    private void b() {
        if (this.a == null) goto L5;
        return;
    L5:
        if (i.d().g() == false) goto L7;
        DecoderFactory.setDecodeMode(false);
    L9:
        if (com.ycloud.common.a.a(com.ycloud.toolbox.sys.d.a()) == false) goto L12;
        DecoderFactory.setDecodeMode(false);
    L12:
        if (i.d().e() == false) goto L14;
        com.ycloud.toolbox.log.c.l(this.d, "switch to ffmpeg decoder.");
        DecoderFactory.setDecodeMode(false);
    L14:
        SvVideoViewInternal r0 = new SvVideoViewInternal(this, this.c);
        this.a = r0;
        r0.initVideoView(this.b);
        return;
    L7:
        DecoderFactory.setDecodeMode(true);
        goto L9
    }

    public void a(int r1, int r2) {
        setMeasuredDimension(r1, r2);
    }

    public void c(boolean r4) {
        com.ycloud.toolbox.log.c.l(this.d, "enableRotate " + r4);
        e r0 = this.a;
        if ((r0 instanceof SvVideoViewInternal) == false) goto L6;
        ((SvVideoViewInternal) r0).enableRotate(r4);
        return;
    }

    @Override // com.ycloud.api.common.c
    public String getAudioFilePath() {
        e r0 = this.a;
        if (r0 != null) goto L7;
        return "";
    L7:
        return r0.getAudioFilePath();
    }

    @Override // com.ycloud.api.common.c
    public float getBackgroundMusicVolume() {
        e r0 = this.a;
        if (r0 != null) goto L7;
        return 0.0f;
    L7:
        return r0.getBackgroundMusicVolume();
    }

    @Override // com.ycloud.api.common.c
    public int getCurrentAudioPosition() {
        e r0 = this.a;
        if (r0 != null) goto L7;
        return 0;
    L7:
        return r0.getCurrentAudioPosition();
    }

    @Override // com.ycloud.api.common.c
    public int getCurrentPosition() {
        e r0 = this.a;
        if (r0 != null) goto L7;
        return 0;
    L7:
        return r0.getCurrentPosition();
    }

    @Override // com.ycloud.api.common.c
    public float getCurrentRotateAngle() {
        e r0 = this.a;
        if (r0 != null) goto L7;
        return 0.0f;
    L7:
        return r0.getCurrentRotateAngle();
    }

    @Override // com.ycloud.api.common.c
    public int getCurrentVideoPostion() {
        if (this.a != null) goto L7;
        return 0;
    L7:
        if (x.d().e() == false) goto L11;
        return this.a.getCurrentAudioPosition();
    L11:
        return this.a.getCurrentVideoPostion();
    }

    @Override // com.ycloud.api.common.c
    public RectF getCurrentVideoRect() {
        e r0 = this.a;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.getCurrentVideoRect();
    }

    @Override // com.ycloud.api.common.c
    public int getDuration() {
        e r0 = this.a;
        if (r0 != null) goto L7;
        return 0;
    L7:
        return r0.getDuration();
    }

    @Override // com.ycloud.api.common.c
    public j0 getPlayerFilterSessionWrapper() {
        e r0 = this.a;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.getPlayerFilterSessionWrapper();
    }

    @Override // com.ycloud.api.common.c
    public int getVideoHeight() {
        e r0 = this.a;
        if (r0 != null) goto L5;
        return 0;
    L5:
        return r0.getVideoHeight();
    }

    public e getVideoViewInternal() {
        return this.a;
    }

    @Override // com.ycloud.api.common.c
    public int getVideoWidth() {
        e r0 = this.a;
        if (r0 != null) goto L5;
        return 0;
    L5:
        return r0.getVideoWidth();
    }

    @Override // android.view.SurfaceView, android.view.View
    protected void onMeasure(int r1, int r2) {
        super.onMeasure(r1, r2);
    }

    @Override // com.ycloud.api.common.c
    public void pause() {
        if (this.a != null) goto L5;
        return;
    L5:
        com.ycloud.toolbox.log.c.l(this.d, "BaseVideoView.pause");
        this.a.pause();
    }

    @Override // com.ycloud.api.common.c
    public void seekTo(int r4) {
        if (this.a != null) goto L5;
        return;
    L5:
        com.ycloud.toolbox.log.c.l(this.d, "BaseVideoView.seekTo:" + r4);
        this.a.seekTo(r4);
    }

    @Override // com.ycloud.api.common.c
    public void setAVSyncBehavior(int r2) {
        e r0 = this.a;
        if (r0 == null) goto L6;
        r0.setAVSyncBehavior(r2);
        return;
    }

    @Override // com.ycloud.api.common.c
    public void setBackGroundBitmap(Bitmap r2) {
        e r0 = this.a;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.setBackGroundBitmap(r2);
    }

    @Override // com.ycloud.api.common.c
    public void setBackGroundColor(int r2) {
        e r0 = this.a;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.setBackGroundColor(r2);
    }

    @Override // com.ycloud.api.common.c
    public void setBackgroundMusicVolume(float r2) {
        e r0 = this.a;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.setBackgroundMusicVolume(r2);
    }

    @Override // com.ycloud.api.common.c
    public void setFaceMeshAvatarCallBack(com.ycloud.api.process.a r2) {
        e r0 = this.a;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.setFaceMeshAvatarCallBack(r2);
    }

    @Override // com.ycloud.api.common.c
    public void setLastRotateAngle(int r4) {
        e r0 = this.a;
        if (r0 != null) goto L6;
        return;
    L6:
        if (r4 != 90) goto L8;
    L14:
        r0.setLastRotateAngle(r4);
        return;
    L8:
        if (r4 == 180) goto L14;
        if (r4 == 270) goto L14;
        if (r4 == 0) goto L14;
        com.ycloud.toolbox.log.c.e(this.d, "setLastRotateAngle angle " + r4 + " failed. Invalid angle.");
    }

    @Override // com.ycloud.api.common.c
    public void setLayoutMode(int r2) {
        e r0 = this.a;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.setLayoutMode(r2);
    }

    @Override // com.ycloud.api.common.c
    public void setMediaInfoRequireListener(com.ycloud.api.videorecord.d r3) {
        if (this.a != null) goto L5;
        return;
    L5:
        com.ycloud.toolbox.log.c.l(this.d, "setMediaInfoRequireListener!!!");
        this.a.setMediaInfoRequireListener(r3);
    }

    @Override // com.ycloud.api.common.c
    public void setMediaPlayerListener(MediaPlayerListener r3) {
        if (this.a != null) goto L5;
        return;
    L5:
        com.ycloud.toolbox.log.c.l(this.d, "BaseVideoView.setMediaPlayerListener");
        this.a.setMediaPlayerListener(r3);
    }

    @Override // com.ycloud.api.common.c
    public void setOFModelPath(String r4) {
        if (this.a != null) goto L5;
        return;
    L5:
        com.ycloud.toolbox.log.c.l(this.d, "BaseVideoView.setOFModelPath:" + r4);
        this.a.setOFModelPath(r4);
    }

    @Override // com.ycloud.api.common.c
    public void setOnErrorListener(MediaPlayer.OnErrorListener r2) {
        e r0 = this.a;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.setOnErrorListener(r2);
    }

    @Override // com.ycloud.api.common.c
    public void setOnPreparedListener(MediaPlayer.OnPreparedListener r2) {
        e r0 = this.a;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.setOnPreparedListener(r2);
    }

    @Override // com.ycloud.api.common.c
    public void setOnRenderStartListener(MediaPlayer.OnRenderStartListener r2) {
        e r0 = this.a;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.setOnRenderStartListener(r2);
    }

    @Override // com.ycloud.api.common.c
    public void setPlaybackSpeed(float r4) {
        if (this.a != null) goto L5;
        return;
    L5:
        com.ycloud.toolbox.log.c.l(this.d, "setPlaybackSpeed " + r4);
        this.a.setPlaybackSpeed(r4);
    }

    public void setRotateDirection(boolean r4) {
        com.ycloud.toolbox.log.c.l(this.d, "setRotateDirection " + r4);
        e r0 = this.a;
        if ((r0 instanceof SvVideoViewInternal) == false) goto L6;
        ((SvVideoViewInternal) r0).setRotateDirection(r4);
        return;
    }

    @Override // com.ycloud.api.common.c
    public void setTimeEffectConfig(String r2) {
        e r0 = this.a;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.setTimeEffectConfig(r2);
    }

    @Override // com.ycloud.api.common.c
    public void setVFilters(k r3) {
        if (this.a != null) goto L5;
        return;
    L5:
        com.ycloud.toolbox.log.c.l(this.d, "BaseVideoView.setVFilters");
        this.a.setVFilters(r3);
    }

    @Override // com.ycloud.api.common.c
    public void setVideoPath(String r4) {
        if (this.a != null) goto L5;
        return;
    L5:
        com.ycloud.toolbox.log.c.l(this.d, "BaseVideoView.setVideoPath:" + r4);
        this.a.setVideoPath(r4);
    }

    @Override // com.ycloud.api.common.c
    public void setVideoVolume(float r2) {
        e r0 = this.a;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.setVideoVolume(r2);
    }

    @Override // com.ycloud.api.common.c
    public void start() {
        if (this.a != null) goto L5;
        return;
    L5:
        com.ycloud.toolbox.log.c.l(this.d, "BaseVideoView.start");
        this.a.start();
    }

    @Override // com.ycloud.api.common.c
    public void stopPlayback() {
        if (this.a != null) goto L5;
        return;
    L5:
        com.ycloud.toolbox.log.c.l(this.d, "BaseVideoView.stopPlayback");
        this.a.stopPlayback();
        this.a = null;
        this.b = null;
        if (getPlayerFilterSessionWrapper() == null) goto L9;
        com.ycloud.gpuimagefilter.filter.h.r().g(getPlayerFilterSessionWrapper().d());
        return;
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder r4, int r5, int r6, int r7) {
        if (this.a != null) goto L5;
        return;
    L5:
        com.ycloud.toolbox.log.c.l(this.d, "BaseVideoView.surfaceChanged, width=" + r6 + "height=" + r7);
        this.a.surfaceChanged(r4, r5, r6, r7);
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder r3) {
        if (this.a != null) goto L5;
        return;
    L5:
        com.ycloud.toolbox.log.c.l(this.d, "BaseVideoView.surfaceCreated");
        this.a.surfaceCreated(r3);
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder r3) {
        if (this.a != null) goto L5;
        return;
    L5:
        com.ycloud.toolbox.log.c.l(this.d, "BaseVideoView.surfaceDestroyed");
        this.a.surfaceDestroyed(r3);
    }

    @Override // com.ycloud.api.common.c
    public void updateVideoLayout(int r2) {
        e r0 = this.a;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.updateVideoLayout(r2);
    }
}
