package com.thunder.livesdk.video;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.View;
import com.thunder.livesdk.ThunderRtcConstant;
import com.thunder.livesdk.log.ThunderLog;
import com.yy.mediaframework.Constant;
import com.yy.mediaframework.YYVideoSDK;
import com.yy.videoplayer.YMFPlayerAPI;
import com.yy.videoplayer.decoder.VideoConstant;

/* JADX INFO: loaded from: classes4.dex */
public class ThunderPlayerView extends VideoPlayerView {
    public final int INVALID_STREAM_ID;
    private final String TAG;
    private int mDynamicRangeType;
    private long mStreamId;
    private com.yy.videoplayer.view.a mYMFLayoutParams;
    private YMFPlayerAPI mYMFPlayerInstance;

    public ThunderPlayerView(Context r3) {
        super(r3);
        this.TAG = "ThunderPlayerView " + Integer.toHexString(hashCode());
        this.mStreamId = 0;
        this.mYMFPlayerInstance = null;
        this.INVALID_STREAM_ID = -1;
        this.mDynamicRangeType = ThunderRtcConstant.ThunderVideoDynamicRangeType.THUNDER_VIDEO_DYNAMIC_RANGE_SDR;
        createVideoView();
    }

    public ThunderPlayerView(Context r1, AttributeSet r2) {
        super(r1, r2);
        this.TAG = "ThunderPlayerView " + Integer.toHexString(hashCode());
        this.mStreamId = 0;
        this.mYMFPlayerInstance = null;
        this.INVALID_STREAM_ID = -1;
        this.mDynamicRangeType = ThunderRtcConstant.ThunderVideoDynamicRangeType.THUNDER_VIDEO_DYNAMIC_RANGE_SDR;
        createVideoView();
    }

    public ThunderPlayerView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        this.TAG = "ThunderPlayerView " + Integer.toHexString(hashCode());
        this.mStreamId = 0;
        this.mYMFPlayerInstance = null;
        this.INVALID_STREAM_ID = -1;
        this.mDynamicRangeType = ThunderRtcConstant.ThunderVideoDynamicRangeType.THUNDER_VIDEO_DYNAMIC_RANGE_SDR;
        createVideoView();
    }

    private void setUseMultiVideoView(com.yy.videoplayer.view.a r3) {
        if (ThunderLog.isInfoValid() == false) goto L5;
        ThunderLog.info(this.TAG, "setUseMultiVideoView");
    L5:
        this.mYMFLayoutParams = r3;
        YMFPlayerAPI r0 = this.mYMFPlayerInstance;
        if (r0 == null) goto L9;
        r0.h(this.mUniformView, r3);
        return;
    }

    public boolean createVideoView() {
        if (this.mYMFPlayerInstance != null) goto L5;
        this.mYMFPlayerInstance = YMFPlayerAPI.d();
    L5:
        View r0 = this.mYMFPlayerInstance.a(getContext());
        this.mUniformView = r0;
        if (r0 == null) goto L11;
        addView(r0);
        com.yy.videoplayer.view.a r1 = this.mYMFLayoutParams;
        if (r1 == null) goto L10;
        this.mYMFPlayerInstance.h(this.mUniformView, r1);
    L10:
        this.mYMFPlayerInstance.f(this.mUniformView, this.mScaleMode, -1);
        this.mPrepared = true;
    L11:
        return true;
    }

    @Override // com.thunder.livesdk.video.VideoPlayerView
    public void enterMultiVideoViewMode(com.yy.videoplayer.view.a r4, Constant.MultiLianmaiMode r5) {
        if (ThunderLog.isInfoValid() == false) goto L5;
        ThunderLog.info(this.TAG, "enterMultiVideoViewMode multiVideoViewParams = [" + r4 + "], lianmaiMode=" + r5);
    L5:
        if (r4 != null) goto L8;
        com.yy.videoplayer.view.a r6 = new com.yy.videoplayer.view.a(1);
        com.yy.videoplayer.view.e r7 = new com.yy.videoplayer.view.e();
        r7.a = 0;
        r7.b = 0;
        r7.c = 0;
        r7.e = -2;
        r7.d = -2;
        r6.b[0] = r7;
        setUseMultiVideoView(r6);
        return;
    L8:
        monitor-enter(this);
        YYVideoSDK.getInstance().setMultiVideoLianmaiMode(r5);     // Catch: Throwable -> L12
        setUseMultiVideoView(r4);     // Catch: Throwable -> L12
        monitor-exit(this);     // Catch: Throwable -> L12
        return;
    L12:
        th = move-exception;
        throw th;
    }

    public int getDynamicRangeType() {
        return this.mDynamicRangeType;
    }

    @Override // com.thunder.livesdk.video.VideoPlayerView
    public Bitmap getVideoScreenshot(int r3) {
        monitor-enter(this);
        YMFPlayerAPI r0 = this.mYMFPlayerInstance;     // Catch: Throwable -> L11
        if (r0 == null) goto L8;
        Bitmap r4 = r0.b(this.mUniformView, r3);     // Catch: Throwable -> L11
        monitor-exit(this);     // Catch: Throwable -> L11
        return r4;
    L8:
        monitor-exit(this);     // Catch: Throwable -> L11
        return null;
    L11:
        th = move-exception;
        throw th;
    }

    public boolean isViewLinkedToStream() {
        if (this.mStreamId == 0) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean isViewPrepared() {
        return this.mPrepared;
    }

    @Override // com.thunder.livesdk.video.VideoPlayerView
    public void leaveMultiVideoViewMode() {
        if (ThunderLog.isInfoValid() == false) goto L5;
        ThunderLog.info(this.TAG, "leaveMultiVideoViewMode ");
    L5:
        monitor-enter(this);
        setUseMultiVideoView(null);     // Catch: Throwable -> L10
        YYVideoSDK.getInstance().setMultiVideoLianmaiMode(Constant.MultiLianmaiMode.NormalMode);     // Catch: Throwable -> L10
        monitor-exit(this);     // Catch: Throwable -> L10
        return;
    L10:
        th = move-exception;
        throw th;
    }

    @Override // com.thunder.livesdk.video.VideoPlayerView
    public int linkToStream(long r11, int r13, int r14) {
        ThunderLog.release("yvideo-Java", this.TAG + " linkToStream mUniformView " + this.mUniformView + " linkToStream " + r11 + " videoIndex " + r13 + " dynamicRangeType " + r14);
        if (r11 != 0) goto L5;
        return -1;
    L5:
        if (r13 >= 0) goto L7;
        return -1;
    L7:
        View r5 = this.mUniformView;
        if (r5 != null) goto L10;
        return -1;
    L10:
        YMFPlayerAPI r4 = this.mYMFPlayerInstance;
        if (r4 != null) goto L13;
        return 0;
    L13:
        return r4.c(r5, r11, r13, r14);
    }

    public void linkToStream(long r7, int r9) {
        monitor-enter(this);
        YMFPlayerAPI r0 = this.mYMFPlayerInstance;     // Catch: Throwable -> L12
        if (r0 == null) goto L8;
        View r1 = this.mUniformView;     // Catch: Throwable -> L12
        if (r1 == null) goto L8;
        r0.c(r1, r7, -1, r9);     // Catch: Throwable -> L12
    L8:
        this.mStreamId = r7;     // Catch: Throwable -> L12
        this.mDynamicRangeType = r9;     // Catch: Throwable -> L12
        monitor-exit(this);     // Catch: Throwable -> L12
        ThunderLog.release("yvideo-Java", this.TAG + " linkToStream " + r7 + ", dynamicRangeType:" + r9);
        return;
    L12:
        th = move-exception;
        throw th;
    }

    public void setDynamicRangeType(int r1) {
        this.mDynamicRangeType = r1;
    }

    @Override // com.thunder.livesdk.video.VideoPlayerView
    public void setMirrorMode(int r3, int r4) {
        VideoConstant.MirrorMode r5 = mirrorModeConvert(r4);
        this.mMirrorMode = r5;
        YMFPlayerAPI r0 = this.mYMFPlayerInstance;
        if (r0 == null) goto L6;
        r0.e(this.mUniformView, r5, r3);
        return;
    }

    public boolean setScaleMode(int r4) {
        VideoConstant.ScaleMode r5 = scaleModeConvert(r4);
        this.mScaleMode = r5;
        YMFPlayerAPI r0 = this.mYMFPlayerInstance;
        if (r0 == null) goto L7;
        r0.f(this.mUniformView, r5, -1);
        return false;
    L7:
        return false;
    }

    @Override // com.thunder.livesdk.video.VideoPlayerView
    public boolean setScaleMode(int r3, int r4) {
        monitor-enter(this);
        VideoConstant.ScaleMode r5 = scaleModeConvert(r4);     // Catch: Throwable -> L9
        this.mScaleMode = r5;     // Catch: Throwable -> L9
        YMFPlayerAPI r0 = this.mYMFPlayerInstance;     // Catch: Throwable -> L9
        if (r0 == null) goto L6;
        r0.f(this.mUniformView, r5, r3);     // Catch: Throwable -> L9
    L6:
        monitor-exit(this);     // Catch: Throwable -> L9
        return false;
    L9:
        th = move-exception;
        throw th;
    }

    @Override // com.thunder.livesdk.video.VideoPlayerView
    public int switchDualVideoView(long r12, long r14, int r16) {
        if (r12 != 0) goto L5;
        return -1;
    L5:
        if (r14 == 0) goto L15;
        View r5 = this.mUniformView;
        if (r5 == null) goto L18;
        YMFPlayerAPI r4 = this.mYMFPlayerInstance;
        if (r4 == null) goto L16;
        if (r5 != null) goto L13;
        return -1;
    L13:
        return r4.i(r5, r12, r14, r16);
    L16:
        return -1;
    L18:
        return -1;
    L15:
        return -1;
    }

    @Override // com.thunder.livesdk.video.VideoPlayerView
    public int unLinkFromStream(long r11, int r13, boolean r14) {
        ThunderLog.release("yvideo-Java", this.TAG + " unLinkFromStream mUniformView " + this.mUniformView + " linkToStream " + r11 + " videoIndex " + r13 + " isKeepImage " + r14);
        if (r11 != 0) goto L5;
        return -1;
    L5:
        if (r13 >= 0) goto L7;
        return -1;
    L7:
        View r5 = this.mUniformView;
        if (r5 != null) goto L10;
        return -1;
    L10:
        YMFPlayerAPI r4 = this.mYMFPlayerInstance;
        if (r4 != null) goto L13;
        return 0;
    L13:
        return r4.j(r5, r11, r13, r14);
    }

    public void unLinkFromStream(long r7, boolean r9) {
        monitor-enter(this);
        YMFPlayerAPI r0 = this.mYMFPlayerInstance;     // Catch: Throwable -> L12
        if (r0 == null) goto L8;
        View r1 = this.mUniformView;     // Catch: Throwable -> L12
        if (r1 == null) goto L8;
        r0.j(r1, r7, -1, r9);     // Catch: Throwable -> L12
    L8:
        this.mStreamId = 0;     // Catch: Throwable -> L12
        monitor-exit(this);     // Catch: Throwable -> L12
        ThunderLog.release("yvideo-Java", this.TAG + " unLinkFromStream " + r7 + ", isKeepImage " + r9);
        return;
    L12:
        th = move-exception;
        throw th;
    }

    public void unLinkFromStream(boolean r7) {
        YMFPlayerAPI r0 = this.mYMFPlayerInstance;
        if (r0 == null) goto L7;
        View r1 = this.mUniformView;
        if (r1 == null) goto L7;
        r0.j(r1, this.mStreamId, -1, r7);
    L7:
        this.mStreamId = 0;
        ThunderLog.release("yvideo-Java", this.TAG + " unLinkFromStream() " + r7);
    }

    @Override // com.thunder.livesdk.video.VideoPlayerView
    public void updateMultiViewLayout(com.yy.videoplayer.view.a r3) {
        this.mYMFLayoutParams = r3;
        YMFPlayerAPI r0 = this.mYMFPlayerInstance;
        if (r0 == null) goto L6;
        r0.h(this.mUniformView, r3);
        return;
    }
}
