package com.thunder.livesdk.video;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import com.thunder.livesdk.log.ThunderLog;
import com.yy.mediaframework.Constant;
import com.yy.videoplayer.decoder.VideoConstant;

/* JADX INFO: loaded from: classes4.dex */
public abstract class VideoPlayerView extends FrameLayout {
    protected VideoConstant.MirrorMode mMirrorMode;
    public boolean mPrepared;
    protected VideoConstant.ScaleMode mScaleMode;
    protected View mUniformView;
    protected int mViewHeight;
    protected VideoConstant.ViewType mViewType;
    protected int mViewWidth;

    public VideoPlayerView(Context r1) {
        super(r1);
        this.mScaleMode = VideoConstant.ScaleMode.AspectFit;
        this.mMirrorMode = VideoConstant.MirrorMode.Disabled;
    }

    public VideoPlayerView(Context r1, AttributeSet r2) {
        super(r1, r2);
        this.mScaleMode = VideoConstant.ScaleMode.AspectFit;
        this.mMirrorMode = VideoConstant.MirrorMode.Disabled;
    }

    public VideoPlayerView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        this.mScaleMode = VideoConstant.ScaleMode.AspectFit;
        this.mMirrorMode = VideoConstant.MirrorMode.Disabled;
    }

    public abstract void enterMultiVideoViewMode(com.yy.videoplayer.view.a r1, Constant.MultiLianmaiMode r2);

    public abstract Bitmap getVideoScreenshot(int r1);

    public View getView() {
        return this.mUniformView;
    }

    public int getViewType() {
        if (this.mViewType != VideoConstant.ViewType.SURFACE_VIDEO_VIEW) goto L6;
        return 1;
    L6:
        return 0;
    }

    public View getYspVideoView() {
        return this.mUniformView;
    }

    public boolean isPrepared() {
        return this.mPrepared;
    }

    public abstract void leaveMultiVideoViewMode();

    public abstract int linkToStream(long r1, int r3, int r4);

    protected VideoConstant.MirrorMode mirrorModeConvert(int r3) {
        if (r3 == 0) goto L10;
        if (r3 == 1) goto L8;
        ThunderLog.warn("yvideo-Java", "invalid mirror mode %d", new Object[]{Integer.valueOf(r3)});
        return VideoConstant.MirrorMode.Disabled;
    L8:
        return VideoConstant.MirrorMode.Enabled;
    L10:
        return VideoConstant.MirrorMode.Disabled;
    }

    @Override // android.view.View
    protected void onSizeChanged(int r1, int r2, int r3, int r4) {
        super.onSizeChanged(r1, r2, r3, r4);
        this.mViewWidth = r1;
        this.mViewHeight = r2;
    }

    protected VideoConstant.ScaleMode scaleModeConvert(int r3) {
        if (r3 == 0) goto L18;
        if (r3 == 1) goto L16;
        if (r3 == 2) goto L14;
        if (r3 == 3) goto L12;
        ThunderLog.warn("yvideo-Java", "invalid scale mode %d", new Object[]{Integer.valueOf(r3)});
        return VideoConstant.ScaleMode.AspectFit;
    L12:
        return VideoConstant.ScaleMode.Original;
    L14:
        return VideoConstant.ScaleMode.ClipToBounds;
    L16:
        return VideoConstant.ScaleMode.AspectFit;
    L18:
        return VideoConstant.ScaleMode.FillParent;
    }

    public abstract void setMirrorMode(int r1, int r2);

    public abstract boolean setScaleMode(int r1, int r2);

    public abstract int switchDualVideoView(long r1, long r3, int r5);

    public abstract int unLinkFromStream(long r1, int r3, boolean r4);

    public abstract void updateMultiViewLayout(com.yy.videoplayer.view.a r1);
}
