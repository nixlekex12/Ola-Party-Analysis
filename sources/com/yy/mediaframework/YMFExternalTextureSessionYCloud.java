package com.yy.mediaframework;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import com.yy.mediaframework.api.YMFEncoderStatisticInfo;
import com.yy.mediaframework.api.YMFVideoEncodeFrame;
import com.yy.mediaframework.background.Background;
import com.yy.mediaframework.base.VideoEncoderConfig;
import com.yy.mediaframework.base.VideoEncoderType;
import com.yy.mediaframework.base.YMFLowStreamEncoderConfig;
import com.yy.mediaframework.filters.ClipFilter;
import com.yy.mediaframework.filters.LiveSessionType;
import com.yy.mediaframework.filters.OriginDataEntryFilter;
import com.yy.mediaframework.filters.VideoEncoderGroupFilter;
import com.yy.mediaframework.filters.VideoEndPointFilter;
import com.yy.mediaframework.filters.VideoLiveFilterContext;
import com.yy.mediaframework.inteligence.common.ResolutionModifyConfig;
import com.yy.mediaframework.inteligence.dynamictexture.IDynamicTexture;
import com.yy.mediaframework.model.DecodeVideoConfig;
import com.yy.mediaframework.model.DecodeVideoSample;
import com.yy.mediaframework.model.ExternalDecodeInfo;
import com.yy.mediaframework.model.ExternalYYMediaSample;
import com.yy.mediaframework.screenshot.ScreenShotCallback;
import com.yy.mediaframework.stat.UploadStatManager;
import com.yy.mediaframework.stat.VideoDataStatUtil;
import com.yy.mediaframework.utils.TimeUtil;
import com.yy.mediaframework.utils.YMFLog;
import com.yy.mediaframework.watermark.WaterMark;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes8.dex */
public class YMFExternalTextureSessionYCloud implements IEncoderListener, ILiveSession, IMediaCodecUpload {
    public ClipFilter mCliperFilter;
    public VideoEncoderGroupFilter mEncoderGroupFilter;
    private WeakReference<IEncoderListener> mEncoderListener;
    public VideoEndPointFilter mEndPointFilter;
    public VideoLiveFilterContext mFilterContext;
    private AtomicBoolean mHardwareEncoderAvailable;
    private OriginDataEntryFilter mOriginDataFilter;
    private AtomicBoolean mOriginInputTexture;
    private Object mSurfaceSync;
    private VideoEncoderConfig mVideoEncoderConfig;
    private float mWaterMakeH;
    private float mWaterMakeW;
    private float mWaterMakeX;
    private float mWaterMakeY;
    private Bitmap mWaterMarkBitmap;

    public YMFExternalTextureSessionYCloud(Context r4, Constant.VideoStreamType r5, Object r6) {
        this.mEncoderListener = new WeakReference(null);
        this.mHardwareEncoderAvailable = new AtomicBoolean(true);
        this.mVideoEncoderConfig = new VideoEncoderConfig();
        this.mSurfaceSync = new Object();
        this.mWaterMakeW = 0.0f;
        this.mWaterMakeH = 0.0f;
        this.mWaterMakeX = 0.0f;
        this.mWaterMakeY = 0.0f;
        this.mOriginDataFilter = null;
        this.mOriginInputTexture = new AtomicBoolean(false);
        Object r0 = this.mSurfaceSync;
        monitor-enter(r0);
        if (r6 != null) goto L6;
        this.mOriginInputTexture.set(false);     // Catch: Throwable -> L11
        this.mFilterContext = new VideoLiveFilterContext(r4, r5);     // Catch: Throwable -> L11
    L7:
        this.mFilterContext.setLiveMode(LiveSessionType.LIVE_MODE_NORMAL);     // Catch: Throwable -> L11
        this.mFilterContext.setAndroidContext(r4);     // Catch: Throwable -> L11
        this.mCliperFilter = new ClipFilter();     // Catch: Throwable -> L11
        this.mEncoderGroupFilter = new VideoEncoderGroupFilter(this.mFilterContext, this);     // Catch: Throwable -> L11
        this.mEndPointFilter = new VideoEndPointFilter(this.mFilterContext);     // Catch: Throwable -> L11
        this.mEncoderGroupFilter.setEncoderListener(this);     // Catch: Throwable -> L11
        monitor-exit(r0);     // Catch: Throwable -> L11
        this.mFilterContext.getGlManager().registerFilter(this.mCliperFilter);
        this.mFilterContext.getGlManager().registerFilter(this.mEncoderGroupFilter);
        this.mFilterContext.getGlManager().registerFilter(this.mEndPointFilter);
        YMFLog.info(this, "[Procedur]", "videoLiveSession #### use " + this.mFilterContext.getVideoFlowInfomation() + " isEmulator:" + YYVideoSDK.getInstance().mIsEmulator);
        return;
    L6:
        this.mOriginInputTexture.set(true);     // Catch: Throwable -> L11
        this.mFilterContext = new VideoLiveFilterContext(r4, r5, r6);     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;
    }

    static /* synthetic */ WeakReference access$002(YMFExternalTextureSessionYCloud r0, WeakReference r1) {
        r0.mEncoderListener = r1;
        return r1;
    }

    static /* synthetic */ VideoEncoderConfig access$100(YMFExternalTextureSessionYCloud r0) {
        return r0.mVideoEncoderConfig;
    }

    @Override // com.yy.mediaframework.ILiveSession
    public void adjustEncoderBitrate(int r3) {
        if (this.mEncoderGroupFilter == null) goto L6;
        YMFLog.info(this, "[Encoder ]", "setNetworkBitrateSuggest:" + r3);
        this.mEncoderGroupFilter.adjustBitRate((r3 + 999) / 1000);
        return;
    }

    public void assignEncoderConfig(VideoEncoderConfig r3) {
        YMFLog.info(this, "[Encoder ]", "setEncoderconfig:" + r3.toString());
        this.mVideoEncoderConfig = r3;
        if (YYVideoSDK.getInstance().mIsEmulator == false) goto L6;
        VideoEncoderConfig r4 = this.mVideoEncoderConfig;
        r4.mEncodeType = VideoEncoderType.SOFT_ENCODER_X264;
        r4.mEncodeParameter = "";
    L6:
        if (this.mFilterContext.getGLManager().checkSameThread() == true) goto L8;
        this.mFilterContext.getGLManager().post(new AnonymousClass12(this));
        return;
    L8:
        this.mFilterContext.getVideoEncoderConfig().assign(this.mVideoEncoderConfig);
        if (this.mFilterContext.mChangeEncoderFlag.get() == true) goto L11;
        return;
    L11:
        if (this.mEncoderGroupFilter.isEnable() == false) goto L16;
        this.mEncoderGroupFilter.stopEncode();
        this.mEncoderGroupFilter.startEncode(this.mVideoEncoderConfig);
        return;
    }

    public void enableColorChartLive(final boolean r3) {
        YMFLog.info(this, "[Encoder ]", "enableColorChartLive:" + r3);
        if (this.mFilterContext.getGLManager().checkSameThread() == false) goto L5;
        this.mFilterContext.setColorChartLiveEnable(r3);
        return;
    L5:
        this.mFilterContext.getGlManager().post(new AnonymousClass16(this, r3));
    }

    public void enableMirror(boolean r3) {
        YMFLog.info(this, "[Encoder ]", "enableEncodeMirror:" + r3);
        VideoLiveFilterContext r0 = this.mFilterContext;
        if (r0 == null) goto L6;
        r0.setMirrorFlag(r3);
        return;
    }

    public boolean getExternalType() {
        return this.mOriginInputTexture.get();
    }

    public void initOriginDataFilter() {
        if (this.mOriginDataFilter != null) goto L5;
        this.mOriginDataFilter = new OriginDataEntryFilter(this.mFilterContext);
        this.mFilterContext.getGlManager().registerFilter(this.mOriginDataFilter);
        this.mOriginDataFilter.addDownStream(this.mCliperFilter.addDownStream(this.mEncoderGroupFilter)).addDownStream(this.mEndPointFilter);
        String r0 = "initOriginDataFilter success!";
    L6:
        YMFLog.error(this, "[Encoder ]", r0);
        return;
    L5:
        r0 = "initOriginDataFilter is not null";
        goto L6
    }

    @Override // com.yy.mediaframework.ILiveSession
    public boolean isHardwareEncoderAvailable() {
        YMFLog.info(this, "[Encoder ]", "HardwareEncoderAvailable get status:" + this.mHardwareEncoderAvailable.get());
        return this.mHardwareEncoderAvailable.get();
    }

    @Override // com.yy.mediaframework.IEncoderListener
    public void onEncodeEncParam(String r2) {
        IEncoderListener r0 = this.mEncoderListener.get();
        if (r0 == null) goto L6;
        r0.onEncodeEncParam(r2);
        return;
    }

    @Override // com.yy.mediaframework.IEncoderListener
    public void onEncodeFirstFrame() {
        IEncoderListener r0 = this.mEncoderListener.get();
        if (r0 == null) goto L6;
        r0.onEncodeFirstFrame();
        return;
    }

    @Override // com.yy.mediaframework.IEncoderListener
    public void onEncodeFrameData(YMFVideoEncodeFrame r2) {
        IEncoderListener r0 = this.mEncoderListener.get();
        if (r0 == null) goto L6;
        r0.onEncodeFrameData(r2);
        return;
    }

    @Override // com.yy.mediaframework.IEncoderListener
    public void onEncodeResolution(int r2, int r3, int r4) {
        IEncoderListener r0 = this.mEncoderListener.get();
        if (r0 == null) goto L6;
        r0.onEncodeResolution(r2, r3, r4);
        return;
    }

    @Override // com.yy.mediaframework.IEncoderListener
    public void onEncodeStat(YMFEncoderStatisticInfo r2) {
        IEncoderListener r0 = this.mEncoderListener.get();
        if (r0 == null) goto L6;
        r0.onEncodeStat(r2);
        return;
    }

    @Override // com.yy.mediaframework.IEncoderListener
    public void onEncoderSwitch() {
    }

    @Override // com.yy.mediaframework.IEncoderListener
    public void onEncoderTypeChanged(int r2, int r3, VideoEncoderConfig r4) {
        IEncoderListener r0 = this.mEncoderListener.get();
        if (r0 == null) goto L6;
        r0.onEncoderTypeChanged(r2, r3, r4);
        return;
    }

    @Override // com.yy.mediaframework.IMediaCodecUpload
    public void onExternalVideoEnd() {
    }

    @Override // com.yy.mediaframework.IEncoderListener
    public void onHardEncoderError() {
        IEncoderListener r0 = this.mEncoderListener.get();
        if (r0 == null) goto L6;
        r0.onHardEncoderError();
        return;
    }

    @Override // com.yy.mediaframework.IMediaCodecUpload
    public void onPeripheralsVideoConfigReceived(DecodeVideoConfig r1) {
    }

    @Override // com.yy.mediaframework.IMediaCodecUpload
    public void onPeripheralsVideoDataReceived(DecodeVideoSample r1) {
    }

    @Override // com.yy.mediaframework.IMediaCodecUpload
    public void onPeripheralsVideoEnd() {
    }

    @Override // com.yy.mediaframework.IEncoderListener
    public void onWaterMarkSizeChange(int r13, int r14) {
        YMFLog.info(this, "[Beauty  ]", "onWaterMarkSizeChange w:" + r13 + " h:" + r14 + "(" + this.mWaterMakeX + "," + this.mWaterMakeY + "," + this.mWaterMakeW + "," + this.mWaterMakeH + ")");
        float r0 = this.mWaterMakeH;
        if (r0 == 0.0d) goto L11;
        float r1 = this.mWaterMakeW;
        if (r1 == 0.0d) goto L12;
        Bitmap r2 = this.mWaterMarkBitmap;
        if (r2 == null) goto L13;
        float r3 = r13;
        int r9 = (int) (this.mWaterMakeX * r3);
        float r4 = r14;
        int r10 = (int) (this.mWaterMakeY * r4);
        float r5 = ((int) (r3 * r1)) / r2.getWidth();
        float r6 = ((int) (r4 * r0)) / this.mWaterMarkBitmap.getHeight();
        Matrix r7 = new Matrix();
        r7.postScale(r5, r6);
        Bitmap r8 = this.mWaterMarkBitmap;
        setWaterMark(new WaterMark(Bitmap.createBitmap(r8, 0, 0, r8.getWidth(), this.mWaterMarkBitmap.getHeight(), r7, false), r13, r14, r9, r10, WaterMark.Align.LeftTop));
        return;
    L13:
        return;
    L12:
        return;
    }

    @Override // com.yy.mediaframework.IMediaCodecUpload
    public void pushEncodeExternalData(ExternalYYMediaSample r1) {
    }

    @Override // com.yy.mediaframework.IMediaCodecUpload
    public void pushExternalVideoDecodeInfo(ExternalDecodeInfo r1) {
    }

    @Override // com.yy.mediaframework.ILiveSession
    public void requestIFrame() {
        YMFLog.info(this, "[Encoder ]", "requestIFrame");
        if (this.mFilterContext.getGLManager().checkSameThread() == false) goto L7;
        VideoEncoderGroupFilter r0 = this.mEncoderGroupFilter;
        if (r0 == null) goto L9;
        r0.requestSyncFrame();
        return;
    L9:
        return;
    L7:
        this.mFilterContext.getGLManager().post(new AnonymousClass15(this));
    }

    public void setAbroadNetWorkStrategy(boolean r2) {
        VideoLiveFilterContext r0 = this.mFilterContext;
        if (r0 == null) goto L6;
        r0.setAbroadNetWorkStrategy(r2);
        return;
    }

    @Override // com.yy.mediaframework.IMediaCodecUpload
    public void setBackground(final Background r3) {
        StringBuilder r0 = new StringBuilder();
        r0.append("setBackground, background ==null? ");
        if (r3 != null) goto L5;
        String r1 = "y";
    L6:
        r0.append(r1);
        YMFLog.info(this, "[Preview ]", r0.toString());
        if (this.mFilterContext.getGLManager().checkSameThread() == false) goto L9;
        this.mFilterContext.setBackgroundTexture(r3);
        return;
    L9:
        this.mFilterContext.getGLManager().post(new AnonymousClass6(this, r3));
        return;
    L5:
        r1 = "n";
        goto L6
    }

    public void setDeltaYYPtsMillions(final long r3) {
        YMFLog.info(this, "[Encoder ]", "setDeltaYYPtsMillions:" + r3);
        if (this.mFilterContext.getGLManager().checkSameThread() == false) goto L5;
        YYVideoSDK.getInstance().setDeltaYYPtsMillions(r3);
        return;
    L5:
        this.mFilterContext.getGlManager().post(new AnonymousClass2(this, r3));
    }

    @Override // com.yy.mediaframework.ILiveSession
    public void setDynamicTexture(final IDynamicTexture r3) {
        if (this.mFilterContext.getGLManager().checkSameThread() == false) goto L5;
        YMFLog.info(this, "[Beauty  ]", "setDynamicTexture");
        this.mFilterContext.setDynamicTexture(r3);
        return;
    L5:
        this.mFilterContext.getGLManager().post(new AnonymousClass7(this, r3));
    }

    public void setEnableUnderflowStrategy(boolean r3) {
        YMFLog.error(this, "[Encoder ]", "setEnableUnderflowStrategy:" + r3);
        VideoLiveFilterContext r0 = this.mFilterContext;
        if (r0 == null) goto L6;
        r0.setEnableUnderflowStrategy(r3);
        return;
    }

    @Override // com.yy.mediaframework.ILiveSession
    public void setEncoderConfig(final VideoEncoderConfig r4) {
        YMFLog.info(this, "[Encoder ]", "setEncoderconfig:" + r4.toString());
        this.mVideoEncoderConfig = r4;
        if (this.mFilterContext != null) goto L7;
        YMFLog.info(this, "[Encoder ]", "setEncoderconfig: only save cfg" + r4.toString());
        return;
    L7:
        if (YYVideoSDK.getInstance().mIsEmulator == false) goto L10;
        VideoEncoderConfig r0 = this.mVideoEncoderConfig;
        r0.mEncodeType = VideoEncoderType.SOFT_ENCODER_X264;
        r0.mEncodeParameter = "";
    L10:
        if (this.mFilterContext.getGLManager().checkSameThread() == true) goto L12;
        this.mFilterContext.getGLManager().post(new AnonymousClass13(this, r4));
        return;
    L12:
        this.mFilterContext.getVideoEncoderConfig().assign(this.mVideoEncoderConfig);
        YMFLog.info(this, "[Encoder ]", "setEncoderConfig:" + this.mFilterContext.getVideoEncoderConfig().toString());
        this.mFilterContext.getDefaultVideoEncoderConfig().assign(this.mVideoEncoderConfig);
        this.mEncoderGroupFilter.init();
        if (this.mFilterContext.mChangeEncoderFlag.get() == true) goto L15;
    L17:
        UploadStatManager.getInstance().putSettingBitRate(r4.getBitRate());
        UploadStatManager.getInstance().putSettingDPI(r4.getRealDPI());
        UploadStatManager.getInstance().putSettingFrameRate(r4.getFrameRate());
        return;
    L15:
        if (this.mEncoderGroupFilter.isEnable() == false) goto L17;
        this.mEncoderGroupFilter.stopEncode();
        this.mEncoderGroupFilter.startEncode(this.mVideoEncoderConfig);
        goto L17
    }

    @Override // com.yy.mediaframework.ILiveSession
    public void setEncoderListener(final IEncoderListener r4) {
        if (r4 != null) goto L8;
        YMFLog.info(this, "[Encoder ]", "setEncoderlistener:" + r4);
        this.mEncoderListener = new WeakReference(r4);
        if (r4 == null) goto L12;
    L6:
        r4.onEncodeEncParam(this.mFilterContext.getEncodeParamTipsMgr().getParam());
        return;
    L12:
        return;
    L8:
        if (this.mFilterContext.getGLManager().checkSameThread() == false) goto L10;
        YMFLog.info(this, "[Encoder ]", "setEncoderlistener:" + r4);
        this.mEncoderListener = new WeakReference(r4);
        goto L6
    L10:
        this.mFilterContext.getGLManager().post(new AnonymousClass11(this, r4));
    }

    @Override // com.yy.mediaframework.IMediaCodecUpload
    public void setExternalDecodeInterface(ExternalInterface.IExternalDecode r1) {
    }

    @Override // com.yy.mediaframework.IMediaCodecUpload
    public void setExternalVideoInterface(ExternalInterface.IExternalCameraData r1) {
    }

    @Override // com.yy.mediaframework.IMediaCodecUpload
    public void setGLManagerRunnable(Runnable r2) {
        VideoLiveFilterContext r0 = this.mFilterContext;
        if (r0 == null) goto L6;
        r0.getGLManager().post(r2);
        return;
    }

    @Override // com.yy.mediaframework.ILiveSession
    public void setHardwareEncoderAvailable(boolean r3) {
        YMFLog.info(this, "[Encoder ]", "HardwareEncoderAvailable set status:" + r3);
        this.mHardwareEncoderAvailable.set(r3);
    }

    @Override // com.yy.mediaframework.ILiveSession
    public void setLowDelayMode(final boolean r3) {
        if (this.mFilterContext.getGLManager().checkSameThread() == false) goto L9;
        this.mFilterContext.getVideoEncoderConfig().mLowDelay = r3;
        YMFLog.info(this, "[Encoder ]", "setLowDelayMode:" + r3 + " config:" + this.mFilterContext.getVideoEncoderConfig().toString());
        if (this.mFilterContext.mChangeEncoderFlag.get() == true) goto L7;
        return;
    L7:
        if (this.mEncoderGroupFilter.isEnable() == false) goto L12;
        this.mEncoderGroupFilter.stopEncode();
        this.mEncoderGroupFilter.startEncode(this.mVideoEncoderConfig);
        return;
    L12:
        return;
    L9:
        this.mFilterContext.getGLManager().post(new AnonymousClass14(this, r3));
    }

    @Override // com.yy.mediaframework.ILiveSession
    public void setLowStreamEncoderConfigs(final List<YMFLowStreamEncoderConfig> r3, final boolean r4) {
        this.mFilterContext.getGLManager().post(new AnonymousClass9(this, r3, r4));
    }

    @Override // com.yy.mediaframework.ILiveSession
    public void setNetworkBitrateSuggest(final int r3) {
        YMFLog.info(this, "[Encoder ]", "setNetworkBitrateSuggest:" + r3);
        if (this.mFilterContext.getGLManager().checkSameThread() == false) goto L5;
        this.mEncoderGroupFilter.setNetworkBitrateSuggest(r3);
        return;
    L5:
        this.mFilterContext.getGLManager().post(new AnonymousClass8(this, r3));
    }

    public void setOriginFrameToEncode(byte[] r13, int r14, int r15, int r16, int r17, long r18, int r20) {
        if (this.mOriginDataFilter != null) goto L5;
        YMFLog.error(this, "[Encoder ]", "OriginDataFilter not init!");
        return;
    L5:
        if (r18 >= 0) goto L7;
        long r9 = TimeUtil.getTickCountLong();
    L8:
        this.mOriginDataFilter.setOriginFrameToEncode(r13, r14, r15, r16, r17, r9, r20);
        return;
    L7:
        r9 = r18;
        goto L8
    }

    public void setOriginTextureToEncode(int r14, int r15, float[] r16, int r17, int r18, long r19, int r21, int r22) {
        if (this.mOriginDataFilter != null) goto L5;
        YMFLog.error(this, "[Encoder ]", "OriginDataFilter not init!");
        return;
    L5:
        if (r19 >= 0) goto L7;
        long r9 = TimeUtil.getTickCountLong();
    L8:
        this.mOriginDataFilter.setOriginTextureToEncode(r14, r15, r16, r17, r18, r9, r21, r22);
        return;
    L7:
        r9 = r19;
        goto L8
    }

    @Override // com.yy.mediaframework.ILiveSession
    public void setResolutionModifyConfigs(final List<ResolutionModifyConfig> r4, final int r5) {
        if (this.mFilterContext.getGLManager().checkSameThread() == true) goto L5;
        this.mFilterContext.getGlManager().post(new AnonymousClass10(this, r4, r5));
        return;
    L5:
        if (YYVideoSDK.getInstance().mIsEmulator == false) goto L10;
        Iterator<ResolutionModifyConfig> r0 = r4.iterator();
    L8:
        if (r0.hasNext() == false) goto L10;
        ResolutionModifyConfig r1 = r0.next();
        r1.videoEncoderType = VideoEncoderType.SOFT_ENCODER_X264;
        r1.encoderParams = "";
    L10:
        this.mEncoderGroupFilter.setResolutionModifyConfigs(r4, r5);
    }

    @Override // com.yy.mediaframework.IMediaCodecUpload
    public void setVideoRenderPosition(VideoRenderPosition r1) {
    }

    @Override // com.yy.mediaframework.ILiveSession
    public void setWaterMark(Bitmap r19, int r20, int r21) {
        if (this.mVideoEncoderConfig != null) goto L5;
        return;
    L5:
        StringBuilder r4 = new StringBuilder();
        r4.append("setWaterMark, bitmap==null? ");
        if (r19 != null) goto L8;
        String r5 = "y";
    L9:
        r4.append(r5);
        r4.append("<");
        r4.append(r20);
        r4.append(".");
        r4.append(r21);
        r4.append(">");
        YMFLog.info(this, "[Beauty  ]", r4.toString());
        this.mWaterMarkBitmap = r19;
        if (r19 != null) goto L14;
        setWaterMark(null);
        return;
    L14:
        if ((r19.getWidth() + r20) > this.mVideoEncoderConfig.mEncodeWidth) goto L20;
        int r6 = r19.getHeight() + r21;
        VideoEncoderConfig r7 = this.mVideoEncoderConfig;
        int r8 = r7.mEncodeHeight;
        if (r6 > r8) goto L20;
        this.mWaterMakeX = r20 / r7.mEncodeWidth;
        this.mWaterMakeY = r21 / r8;
        this.mWaterMakeW = r19.getWidth() / this.mVideoEncoderConfig.mEncodeWidth;
        float r1 = r19.getHeight();
        VideoEncoderConfig r2 = this.mVideoEncoderConfig;
        int r3 = r2.mEncodeHeight;
        float r9 = r1 / r3;
        this.mWaterMakeH = r9;
        int r10 = r2.mEncodeWidth;
        int r11 = (int) (r10 * this.mWaterMakeX);
        int r12 = (int) (r3 * this.mWaterMakeY);
        float r13 = ((int) (r10 * this.mWaterMakeW)) / this.mWaterMarkBitmap.getWidth();
        float r14 = ((int) (r3 * r9)) / this.mWaterMarkBitmap.getHeight();
        Matrix r15 = new Matrix();
        r15.postScale(r13, r14);
        Bitmap r16 = this.mWaterMarkBitmap;
        Bitmap r17 = Bitmap.createBitmap(r16, 0, 0, r16.getWidth(), this.mWaterMarkBitmap.getHeight(), r15, false);
        VideoEncoderConfig r18 = this.mVideoEncoderConfig;
        setWaterMark(new WaterMark(r17, r18.mEncodeWidth, r18.mEncodeHeight, r11, r12, WaterMark.Align.LeftTop));
        return;
    L20:
        YMFLog.error(this, "[Beauty  ]", "setWaterMark error:" + r19.getWidth() + "(bitmapWigth)+" + r20 + "(offestX)>" + this.mVideoEncoderConfig.mEncodeWidth + "(encodeWidth) OR " + r19.getHeight() + "(bitmapHeight)+" + r21 + "(offsetY)>" + this.mVideoEncoderConfig.mEncodeHeight + "(encodeHeight)");
        setWaterMark(null);
        return;
    L8:
        r5 = "n";
        goto L9
    }

    @Override // com.yy.mediaframework.IMediaCodecUpload
    public void setWaterMark(final WaterMark r3) {
        StringBuilder r0 = new StringBuilder();
        r0.append("setWaterMark, waterMark==null? ");
        if (r3 != null) goto L5;
        String r1 = "y";
    L6:
        r0.append(r1);
        YMFLog.info(this, "[Beauty  ]", r0.toString());
        if (this.mFilterContext.getGLManager().checkSameThread() == false) goto L9;
        this.mFilterContext.setWaterMarkTexture(r3);
        return;
    L9:
        this.mFilterContext.getGLManager().post(new AnonymousClass3(this, r3));
        return;
    L5:
        r1 = "n";
        goto L6
    }

    @Override // com.yy.mediaframework.ILiveSession
    public void startEncoder() {
        if (this.mFilterContext.getGLManager().checkSameThread() == false) goto L16;
        this.mFilterContext.getUserLiveConfig();
        if (isHardwareEncoderAvailable() == true) goto L8;
        VideoEncoderConfig r0 = this.mFilterContext.mVideoEncoderConfig;
        r0.mEncodeType = VideoEncoderType.SOFT_ENCODER_X264;
        r0.mEncodeParameter = "";
    L8:
        if (this.mEncoderGroupFilter.isEnable() == false) goto L18;
        YMFLog.info(this, "[Encoder ]", "encoder is started already!!");
        return;
    L18:
    L14:
        e = move-exception;
        YMFLog.error(this, "[Encoder ]", "startEncode exception:" + e);
        return;
    L11:
        if (this.mEncoderGroupFilter.startEncode(this.mFilterContext.getVideoEncoderConfig()) == false) goto L21;
        UploadStatManager.getInstance().startStat();     // Catch: Exception -> L14
        return;
    L21:
        return;
    L16:
        this.mFilterContext.getGLManager().post(new AnonymousClass4(this));
    }

    @Override // com.yy.mediaframework.ILiveSession
    public void stopAndRelease() {
        YMFLog.info(this, "[Procedur]", "VideoLiveSession stopAndRelease begin");
        UploadStatManager.getInstance().setIGetCurrentCameraStatInfo(null);
        UploadStatManager.getInstance().setIGetImageFilterInfo(null);
        if (this.mFilterContext.getGLManager().checkSameThread() == true) goto L5;
        final CountDownLatch r1 = new CountDownLatch(1);
        this.mFilterContext.getGLManager().post(new AnonymousClass1(this, r1));
        r1.await(1500, TimeUnit.MILLISECONDS);     // Catch: InterruptedException -> L20
    L22:
        YMFLog.info(this, "[Procedur]", "VideoLiveSession stopAndRelease done");
        VideoDataStatUtil.clearPtsTimes(1001);
        return;
    L20:
        e = move-exception;
        YMFLog.error(this, "[Preview ]", "stopAndRelease timeout exception:" + e.toString());
        goto L22
    L5:
        if (this.mFilterContext.getScreenShot() == null) goto L8;
        this.mFilterContext.getScreenShot().deInit();
    L8:
        if (this.mFilterContext.getDynamicTexture() == null) goto L11;
        this.mFilterContext.getDynamicTexture().onRelease();
        this.mFilterContext.setDynamicTexture(null);
    L11:
        if (this.mFilterContext.getWaterMarkTexture() == null) goto L14;
        this.mFilterContext.getWaterMarkTexture().destroy();
        this.mFilterContext.setWaterMarkTexture(null);
    L14:
        if (this.mFilterContext.getBackgroundTexture() == null) goto L16;
        this.mFilterContext.getBackgroundTexture().destroy();
        this.mFilterContext.setBackgroundTexture(null);
    L16:
        UploadStatManager.getInstance().stopStat();
        this.mFilterContext.getGLManager().quit();
        goto L22
    }

    @Override // com.yy.mediaframework.ILiveSession
    public void stopEncoder() {
        if (this.mFilterContext.getGLManager().checkSameThread() == false) goto L7;
        UploadStatManager.getInstance().stopStat();
        if (this.mEncoderGroupFilter.isEnable() == false) goto L9;
        this.mEncoderGroupFilter.stopEncode();
        return;
    L9:
        return;
    L7:
        this.mFilterContext.getGLManager().post(new AnonymousClass5(this));
    }

    @Override // com.yy.mediaframework.ILiveSession
    public void takeScreenShot(ScreenShotCallback r1) {
    }
}
