package com.yy.videoplayer.decoder;

import android.graphics.Bitmap;
import android.media.MediaFormat;
import android.view.Surface;
import android.view.View;
import com.yy.videoplayer.VideoRenderNotify;
import com.yy.videoplayer.YMFStreamManager;
import com.yy.videoplayer.a;
import com.yy.videoplayer.c;
import com.yy.videoplayer.e;
import com.yy.videoplayer.render.YMFImageBuffer;
import com.yy.videoplayer.stat.f;
import com.yy.videoplayer.utils.ImageUtil;
import com.yy.videoplayer.utils.b;
import com.yy.videoplayer.utils.k;
import com.yy.videoplayer.utils.n;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes10.dex */
public class HardDecodeWayBuffer implements Runnable, HardDecodeWay, HardDecRender.IDecoderDataOutCallBack, HardDecRender.OnDecoderYUVListener {
    private boolean isFirstOnVideoConfig;
    public b mBytesVector;
    private long mCurTime;
    private int mDecodeCnt;
    private HashMap<Long, Long> mDecodeDiffMap;
    private c mDecoderListener;
    private boolean mFirstDecodedFrame;
    private boolean mFirstFrameOut;
    private boolean mFirstFrameRenderLibMgr;
    private boolean mFirstFrameRenderSdk;
    private int mFrames;
    private boolean mIgnoreStatistic;
    private YMFImageBuffer mImage;
    private boolean mIsDecoderNeedReconfig;
    private long mLastTime;
    private boolean mOnlyDecode;
    private HardDecRender mOuterDecoder;
    private AtomicBoolean mReady;
    private boolean mRecIFrame;
    private long mStreamId;
    public b mTmpBytesVector;
    private long mUserGroupId;
    private long mVideoDataCnt;
    private AtomicBoolean mVideoPlayRender;
    private ArrayList<VideoRenderNotify> mVideoRenderNotifys;
    private boolean mYUVDecodeMode;
    private int renderType;

    public HardDecodeWayBuffer() {
        this.mReady = new AtomicBoolean(false);
        this.mOuterDecoder = null;
        this.mUserGroupId = 0;
        this.mStreamId = 0;
        this.mFirstFrameOut = false;
        this.mFirstFrameRenderSdk = false;
        this.mFirstFrameRenderLibMgr = false;
        this.mYUVDecodeMode = false;
        this.mOnlyDecode = false;
        this.mFrames = 0;
        this.renderType = 0;
        this.mVideoDataCnt = 0;
        this.mRecIFrame = false;
        this.mCurTime = 0;
        this.mLastTime = 0;
        this.mDecodeCnt = 0;
        this.mBytesVector = null;
        this.mTmpBytesVector = null;
        this.mImage = null;
        this.isFirstOnVideoConfig = false;
        this.mFirstDecodedFrame = false;
        this.mDecodeDiffMap = new HashMap();
        this.mVideoRenderNotifys = new ArrayList();
        this.mIgnoreStatistic = false;
        this.mVideoPlayRender = new AtomicBoolean(false);
    }

    private String bin2hex(byte[] r8) {
        if (r8 != null) goto L5;
        int r1 = 0;
    L6:
        String r2 = null;
        int r3 = 0;
    L7:
        if (r3 >= r1) goto L13;
        if (r2 == null) goto L11;
        r2 = r2 + String.format("%02x ", new Object[]{Byte.valueOf(r8[r3])});
    L12:
        r3 = r3 + 1;
        goto L7
    L11:
        r2 = String.format("%02x ", new Object[]{Byte.valueOf(r8[r3])});
        goto L12
    L13:
        return r2;
    L5:
        r1 = r8.length;
        goto L6
    }

    private void notifyHardwareDecoderFrameRate() {
        this.mDecodeCnt++;
        long r0 = k.b();
        this.mCurTime = r0;
        if (this.mLastTime != 0) goto L6;
        this.mLastTime = r0;
    L6:
        if ((r0 - this.mLastTime) < 1000) goto L9;
        StateMonitor.NotifyDecoderFrameRateOUT(this.mStreamId, this.mDecodeCnt);
        this.mLastTime = this.mCurTime;
        this.mDecodeCnt = 0;
        return;
    }

    private void onVideoRenderNotify(long r16, long r18, long r20, long r22, long r24, boolean r26) {
        ArrayList<VideoRenderNotify> r1 = this.mVideoRenderNotifys;
        if (r1 != null) goto L5;
        return;
    L5:
        r1.add(new VideoRenderNotify(r16, r18, r20, r22, r24, r26));
        YYVideoLibMgr.instance().onVideoRenderNotify(this.mVideoRenderNotifys);
        this.mVideoRenderNotifys.clear();
    }

    private void resetParam() {
        this.mIsDecoderNeedReconfig = false;
        this.mFirstDecodedFrame = false;
        this.mFirstFrameRenderLibMgr = false;
        this.mFrames = 0;
        this.mVideoDataCnt = 0;
    }

    private void sendFrameToView(int r23, int r24, ByteBuffer r25, VideoConstant.ExtraData r26, long r27, int r29, MediaFormat r30) {
        if (this.mYUVDecodeMode == true) goto L5;
        return;
    L5:
        if (this.mDecoderListener == null) goto L51;
        notifyHardwareDecoderFrameRate();
        if (r29 != 19) goto L9;
    L14:
        int r6 = 2;
    L15:
        YMFImageBuffer r2 = this.mImage;
        if (r2 != null) goto L18;
    L21:
        if (r2 == null) goto L23;
        r2.mData = null;
        this.mImage = null;
    L23:
        this.mImage = new YMFImageBuffer(r23, r24, r6, false);
    L24:
        if (r30 != null) goto L26;
    L28:
        int r3 = 0;
        int r5 = 0;
        int r10 = 0;
        int r11 = 0;
    L29:
        if (r26 == null) goto L39;
        int[] r12 = r26.layouts;
        int r13 = r12[0];
        if (r13 < 0) goto L39;
        int r14 = r12[1];
        if (r14 < 0) goto L39;
        int r7 = r12[2];
        if (r7 <= 0) goto L39;
        int r15 = r12[3];
        if (r15 <= 0) goto L39;
        int r16 = r10 + r13;
        int r17 = r11 + r14;
        int r18 = (r7 + r16) - 1;
        int r19 = r16;
        int r110 = r17;
        int r111 = (r15 + r17) - 1;
        boolean r112 = true;
    L40:
        YMFImageBuffer r4 = this.mImage;
        if (r4.mClipWindow == r112) goto L43;
        r4.mChangeRenderMode = true;
    L44:
        long r113 = k.b();
        long r8 = this.mStreamId;
        if (r26 == null) goto L47;
        int r114 = r26.ssrc;
    L48:
        r4.assign(r25, r23, r24, r6, r27, r113, true, r8, r19, r18, r111, r110, r112, r114);
        this.mDecoderListener.c(this.mStreamId, this.mImage);
        return;
    L47:
        r114 = 0;
        goto L48
    L43:
        r4.mChangeRenderMode = false;
    L39:
        r18 = r3;
        r111 = r5;
        r19 = r10;
        r110 = r11;
        r112 = false;
        goto L40
    L26:
        if (r30.containsKey("crop-right") == false) goto L28;
        r3 = r30.getInteger("crop-right");
        r10 = r30.getInteger("crop-left");
        r11 = r30.getInteger("crop-top");
        r5 = r30.getInteger("crop-bottom");
        goto L29
    L18:
        if (r2.mWidth != r23) goto L21;
        if (r2.mHeight == r24) goto L24;
    L9:
        if (r29 != 21) goto L11;
    L13:
        r6 = 1;
        goto L15
    L11:
        if (r29 == 2141391876) goto L13;
        n.c(this, "[Decoder ]", "unsupported colorFormat:" + r29);
        goto L14
    }

    @Override // com.yy.videoplayer.decoder.HardDecRender.OnDecoderYUVListener
    public void OnDecoderYUVListener(int r24, int r25, ByteBuffer r26, int r27, VideoConstant.ExtraData r28, long r29, int r31, int r32, MediaFormat r33) {
        if (r33 != null) goto L5;
    L7:
        int r7 = r24;
        int r5 = 0;
        int r11 = 0;
        int r16 = 0;
        int r17 = 0;
        int r18 = 0;
    L8:
        long r19 = k.b();
        if (this.mFirstDecodedFrame == true) goto L12;
        YYVideoLibMgr.instance().onFirstFrameDecodeNotify(this.mStreamId, r29, r19);
        this.mFirstDecodedFrame = true;
    L12:
        e.d().e(this.mStreamId, r29);
        if (this.mYUVDecodeMode == true) goto L15;
        int r9 = r7;
    L28:
        if (this.mOnlyDecode == true) goto L30;
        return;
    L30:
        long r21 = System.currentTimeMillis();
        if (this.mBytesVector != null) goto L33;
        this.mBytesVector = new b(r27);
    L33:
        this.mBytesVector.d(r27);
        int r6 = (r11 - r16) + 1;
        int r8 = (r18 - r17) + 1;
        if (r32 == 21) goto L36;
        boolean r12 = true;
        if (r9 != r6) goto L50;
        if (r5 != r8) goto L50;
        r26.rewind();
        r26.get(this.mBytesVector.a(), 0, r27);
    L53:
        System.currentTimeMillis();
        YYVideoLibMgr.instance().onDecodedFrameData(this.mStreamId, r6, r8, this.mBytesVector.a(), (int) (((double) (r6 * r8)) * 1.5d), r29);
        if (this.mFirstFrameRenderLibMgr == true) goto L56;
        this.mFirstFrameRenderLibMgr = r12;
        f.a().c(0);
    L56:
        YMFStreamManager.g();
        if (YMFStreamManager.d(this.mStreamId) == true) goto L63;
        onVideoRenderNotify(this.mUserGroupId, this.mStreamId, r29, r19, r19, this.mIgnoreStatistic);
        if (this.mIgnoreStatistic == false) goto L61;
        n.e(this, "[Decoder ]", "IgnoreStat mStreamId:" + this.mStreamId + " pts:" + r29);
        this.mIgnoreStatistic = false;
    L61:
        com.yy.videoplayer.stat.e.c().n(this.mStreamId, 1);
        com.yy.videoplayer.stat.e.c().p(this.mStreamId, System.currentTimeMillis(), r29);
        com.yy.videoplayer.stat.e.c().o(this.mStreamId, (int) (System.currentTimeMillis() - r21));
        return;
    L63:
        return;
    L50:
        if (this.mTmpBytesVector != null) goto L52;
        this.mTmpBytesVector = new b(r27);
    L52:
        this.mTmpBytesVector.d(r27);
        r26.rewind();
        r26.get(this.mTmpBytesVector.a(), 0, r27);
        ImageUtil.YUV420ToYUV420WithStride(this.mTmpBytesVector.a(), this.mBytesVector.a(), r6, r8, r9, r5);
        goto L53
    L36:
        if (this.mTmpBytesVector != null) goto L38;
        this.mTmpBytesVector = new b(r27);
    L38:
        this.mTmpBytesVector.d(r27);
        r26.rewind();
        r12 = true;
        r26.get(this.mTmpBytesVector.a(), 0, r27);
        if (r9 != r6) goto L43;
        if (r5 != r8) goto L43;
        ImageUtil.NV12ToYUV420(this.mTmpBytesVector.a(), this.mBytesVector.a(), r6, r8);
    L43:
        ImageUtil.NV12ToYUV420WithStride(this.mTmpBytesVector.a(), this.mBytesVector.a(), r6, r8, r9, r5);
        goto L53
    L15:
        if (r27 != (((r24 * r25) * 3) / 2)) goto L18;
        int r1 = r24;
        int r2 = r25;
        r9 = r7;
    L17:
        sendFrameToView(r1, r2, r26, r28, r29, r32, r33);
        goto L28
    L18:
        r9 = r7;
        if (r9 == 0) goto L21;
        r1 = r9;
    L22:
        if (r5 == 0) goto L24;
        r2 = r5;
        goto L17
    L24:
        r2 = r25;
        goto L17
    L21:
        r1 = r24;
        goto L22
    L5:
        if (r33.containsKey("crop-right") == false) goto L7;
        int r0 = r33.getInteger("crop-right");
        int r3 = r33.getInteger("stride");
        int r4 = r33.getInteger("crop-left");
        int r10 = r33.getInteger("crop-top");
        int r13 = r33.getInteger("crop-bottom");
        r5 = r33.getInteger("slice-height");
        r11 = r0;
        r7 = r3;
        r16 = r4;
        r17 = r10;
        r18 = r13;
        goto L8
    }

    @Override // com.yy.videoplayer.decoder.HardDecodeWay
    public VideoDecoderCenterExt.HardDecoderStaffVersion getHardDecodeType() {
        return VideoDecoderCenterExt.HardDecoderStaffVersion.YUVBUFFER;
    }

    @Override // com.yy.videoplayer.decoder.HardDecodeWay
    public Bitmap getScreenShot() {
        return null;
    }

    @Override // com.yy.videoplayer.decoder.HardDecodeWay
    public long getUserGroupId() {
        return 0;
    }

    @Override // com.yy.videoplayer.decoder.HardDecodeWay
    public boolean isDecoderNeedReconfig() {
        return this.mIsDecoderNeedReconfig;
    }

    @Override // com.yy.videoplayer.decoder.HardDecodeWay
    public void onCreateRenderAhead(int r11, int r12, String r13) {
        n.e(this, "[Decoder]", "HardDecodeWayBuffer onCreateRenderAhead width:" + r11 + " ,height:" + r12 + " ,mime:" + r13 + " ,streamId:" + this.mStreamId);
        if (this.mOuterDecoder != null) goto L16;
        if (r11 == 0) goto L16;
        if (r12 == 0) goto L16;
        if ("video/hevc".equals(r13) == false) goto L10;
        this.mOuterDecoder = new H265DecRender(null, r11, r12, this.mUserGroupId, this.mStreamId);
        StateMonitor.NotifyCreateRender(this.mStreamId, 1);
    L15:
        this.mOuterDecoder.setStreamId(this.mStreamId);
        this.mOuterDecoder.setOnDecoderYUVListener(this);
        goto L16
    L10:
        if ("video/avc".equals(r13) == false) goto L13;
        this.mOuterDecoder = new H264DecRender(null, r11, r12, this.mUserGroupId, this.mStreamId);
        StateMonitor.NotifyCreateRender(this.mStreamId, 0);
        goto L15
    L13:
        if ("video/x-vnd.on2.vp8".equals(r13) == false) goto L15;
        this.mOuterDecoder = new VP8DecRender(null, r11, r12);
    L16:
        this.isFirstOnVideoConfig = true;
    }

    @Override // com.yy.videoplayer.decoder.HardDecRender.IDecoderDataOutCallBack
    public void onFirstDecodedDataOut() {
    }

    @Override // com.yy.videoplayer.decoder.HardDecodeWay
    public void onStreamEnd() {
    }

    @Override // com.yy.videoplayer.decoder.VideoSurfaceListener
    public void onSurfaceChanged(Surface r1, int r2, int r3, int r4, VideoConstant.OrientationType r5, VideoConstant.ScaleMode r6) {
    }

    @Override // com.yy.videoplayer.decoder.VideoSurfaceListener
    public void onSurfaceCreated(Surface r1) {
    }

    @Override // com.yy.videoplayer.decoder.VideoSurfaceListener
    public void onSurfaceDestroyed(Surface r1, boolean r2) {
    }

    @Override // com.yy.videoplayer.decoder.VideoSurfaceListener
    public void onSurfaceParentSizeChanged(View r1, int r2, int r3, int r4, VideoConstant.OrientationType r5, VideoConstant.ScaleMode r6) {
    }

    @Override // com.yy.videoplayer.decoder.VideoSurfaceListener
    public void onSurfaceRedraw() {
    }

    @Override // com.yy.videoplayer.decoder.HardDecodeWay
    public void onVideoConfig(byte[] r13, int r14, int r15, String r16) {
        n.e(this, "[Decoder ]", "OnVideoConfig width:" + r14 + " height:" + r15 + " mime:" + r16 + " streamId:" + this.mStreamId + " data:" + bin2hex(r13) + " isFirstOnVideoConfig:" + this.isFirstOnVideoConfig);
        if (this.isFirstOnVideoConfig == true) goto L8;
        HardDecRender r2 = this.mOuterDecoder;
        if (r2 == null) goto L8;
        r2.reset(null, r14, r15);
    L30:
        System.currentTimeMillis();
        this.mOuterDecoder.PushFrame(null, r13, null, 0, true);
        this.mOuterDecoder.ConfigDone();
        if (this.mOuterDecoder.GetAndClearExceptionFlag() == false) goto L33;
        this.mIsDecoderNeedReconfig = true;
        this.mOuterDecoder.EndofStream();
    L33:
        this.mFirstFrameOut = false;
        this.isFirstOnVideoConfig = false;
        if (this.mYUVDecodeMode == false) goto L37;
        YMFStreamManager.g().c(this.mStreamId, this);
        return;
    L37:
        return;
    L8:
        HardDecRender r3 = this.mOuterDecoder;
        if (r3 != null) goto L23;
        if ("video/hevc".equals(r16) == false) goto L14;
        this.mOuterDecoder = new H265DecRender(null, r14, r15, this.mUserGroupId, this.mStreamId);
        this.renderType = 1;
    L20:
        if (this.mYUVDecodeMode == false) goto L28;
    L29:
        this.mOuterDecoder.setStreamId(this.mStreamId);
        this.mOuterDecoder.setOnDecoderYUVListener(this);
    L28:
        StateMonitor.NotifyCreateRender(this.mStreamId, this.renderType);
        goto L29
    L14:
        if ("video/avc".equals(r16) == false) goto L17;
        this.mOuterDecoder = new H264DecRender(null, r14, r15, this.mUserGroupId, this.mStreamId);
        this.renderType = 0;
        goto L20
    L17:
        if ("video/x-vnd.on2.vp8".equals(r16) == false) goto L20;
        this.mOuterDecoder = new VP8DecRender(null, r14, r15);
        this.renderType = 5;
        goto L20
    L23:
        if (r14 == r3.mWidth) goto L25;
    L26:
        n.e(this, "[Decoder ]", "reset decoder because of width or height inequality!");
        this.mOuterDecoder.reset(null, r14, r15);
        if (this.mYUVDecodeMode == true) goto L29;
    L25:
        if (r15 == r3.mHeight) goto L30;
        goto L26
    }

    @Override // com.yy.videoplayer.decoder.HardDecodeWay
    public long onVideoDataArrived(byte[] r15, long r16, VideoConstant.ExtraData r18) {
        long r1 = this.mVideoDataCnt;
        this.mVideoDataCnt = 1 + r1;
        if ((r1 % 500) != 0) goto L5;
    L10:
        n.e(this, "[Decoder ]", "OnVideoDataArrived streamId:" + this.mStreamId + ", pts:" + r16);
    L11:
        HardDecRender r2 = this.mOuterDecoder;
        if (r2 != null) goto L14;
        return 0;
    L14:
        if (this.mFirstFrameOut == false) goto L18;
        if (this.mRecIFrame == false) goto L18;
    L49:
        this.mFrames++;
        this.mDecodeDiffMap.put(Long.valueOf(r16), Long.valueOf(System.currentTimeMillis()));
        long r3 = this.mOuterDecoder.PushFrame(null, r15, r18, r16, false);
        if (r3 > 0) goto L55;
        if (this.mOuterDecoder.GetAndClearExceptionFlag() == false) goto L62;
        n.p(this, "[Decoder ]", "handleOuterVideoData decoder exception! Need to recconfig!");
        this.mIsDecoderNeedReconfig = true;
        this.mOuterDecoder.EndofStream();
    L62:
        return r3;
    L55:
        if (this.mDecodeDiffMap.get(Long.valueOf(r16)) == null) goto L58;
        com.yy.videoplayer.stat.e.c().j(this.mStreamId, (int) (System.currentTimeMillis() - this.mDecodeDiffMap.get(Long.valueOf(r16)).longValue()));
    L58:
        if (this.mFirstFrameOut == true) goto L60;
        StateMonitor.instance().NotifyDecodeDelayFrameCountInfo(this.mStreamId, this.mFrames);
        f.a().b();
        n.e(this, "[Decoder ]", "handleOuterVideoData first frame out, frames:" + this.mFrames);
    L60:
        this.mFirstFrameOut = true;
    L18:
        if (this.mFrames > 50) goto L49;
        int r4 = 0;
        if ((r2 instanceof VP8DecRender) == false) goto L22;
        int r5 = 0;
    L42:
        if (r5 != 5) goto L44;
        this.mRecIFrame = true;
    L44:
        StringBuilder r6 = new StringBuilder();
        r6.append("handleOuterVideoData streamId:");
        r6.append(this.mStreamId);
        r6.append(", frames:");
        r6.append(this.mFrames);
        r6.append(", type:");
        r6.append(r5);
        r6.append(", len:");
        if (r15 == null) goto L48;
        r4 = r15.length;
    L48:
        r6.append(r4);
        r6.append(", pts:");
        r6.append(r16);
        n.e(this, "[Decoder ]", r6.toString());
        goto L49
    L22:
        if (r15 != null) goto L24;
        r5 = 255;
        goto L42
    L24:
        byte r7 = r15[0];
        if (r7 == 0) goto L27;
    L32:
        if (r7 == 0) goto L34;
    L40:
        r5 = -1;
        goto L42
    L34:
        if (r15[1] != 0) goto L40;
        if (r15[2] != 0) goto L40;
        if (r15[3] != 1) goto L40;
        byte r8 = r15[4];
    L31:
        r5 = r8 & 31;
        goto L42
    L27:
        if (r15[1] != 0) goto L32;
        if (r15[2] != 1) goto L32;
        r8 = r15[3];
        goto L31
    L5:
        if (this.mFirstFrameOut == false) goto L9;
        if (this.mRecIFrame == true) goto L11;
    L9:
        if (this.mFrames > 50) goto L11;
        goto L10
    }

    @Override // com.yy.videoplayer.decoder.HardDecodeWay
    public void quit() {
        if (this.mOuterDecoder == null) goto L9;
        if (this.mYUVDecodeMode == true) goto L7;
        StateMonitor.NotifyReleaseRender(this.mStreamId);
    L7:
        this.mOuterDecoder.release();
        this.mOuterDecoder.EndofStream();
        this.mOuterDecoder = null;
    L9:
        if (this.mYUVDecodeMode == false) goto L11;
        YMFStreamManager.g().k(this.mStreamId);
    L11:
        resetParam();
    }

    @Override // java.lang.Runnable
    public void run() {
    }

    public void setDecoderListener(c r1) {
        this.mDecoderListener = r1;
    }

    public void setOnlyDecoded(boolean r4) {
        n.e(this, "[Decoder ]", "setOnlyDecoded streamId:" + this.mStreamId + "," + r4);
        this.mIgnoreStatistic = r4;
        this.mOnlyDecode = r4;
        if (r4 == false) goto L6;
        com.yy.videoplayer.stat.e.c().h(this.mStreamId);
        return;
    }

    @Override // com.yy.videoplayer.decoder.HardDecodeWay
    public void setPlayNotify(PlayNotify r1) {
    }

    @Override // com.yy.videoplayer.decoder.HardDecodeWay
    public void setVideoIds(long r3, long r5) {
        n.e(this, "[Decoder ]", "SetVideoIds userGroupId:" + r3 + ", streamId:" + r5);
        this.mUserGroupId = r3;
        this.mStreamId = r5;
    }

    @Override // com.yy.videoplayer.decoder.HardDecodeWay
    public void setVideoInfoCallback(a r1) {
    }

    public void setVideoPlayRender(boolean r2) {
        this.mVideoPlayRender.set(r2);
    }

    @Override // com.yy.videoplayer.decoder.HardDecodeWay
    public void setVrStream(boolean r1) {
    }

    public void setYUVDecodeMode(boolean r4) {
        n.e(this, "[Decoder ]", "setYUVDecodeMode:" + this.mStreamId + "," + r4);
        this.mYUVDecodeMode = r4;
    }

    @Override // com.yy.videoplayer.decoder.HardDecodeWay
    public void start() {
    }
}
