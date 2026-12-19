package com.ycloud.mediarecord;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.OrientationEventListener;
import android.view.SurfaceHolder;
import com.ycloud.api.config.AspectRatioType;
import com.ycloud.api.config.ResolutionType;
import com.ycloud.api.config.TakePictureConfig;
import com.ycloud.api.config.TakePictureParam;
import com.ycloud.api.videorecord.CameraDataUtils;
import com.ycloud.api.videorecord.VideoSurfaceView;
import com.ycloud.api.videorecord.e;
import com.ycloud.api.videorecord.i;
import com.ycloud.audio.AudioPlayEditor;
import com.ycloud.common.d;
import com.ycloud.common.f;
import com.ycloud.gpuimagefilter.filter.h;
import com.ycloud.gpuimagefilter.filter.k0;
import com.ycloud.gpuimagefilter.filter.l0;
import com.ycloud.mediacodec.MeidacodecConfig;
import com.ycloud.mediacodec.VideoEncoderConfig;
import com.ycloud.mediacodec.videocodec.HardSurfaceEncoder;
import com.ycloud.mediafilters.AVSyncFilter;
import com.ycloud.mediafilters.AbstractYYMediaFilter;
import com.ycloud.mediafilters.AudioCaptureFilter;
import com.ycloud.mediafilters.AudioDataManagerFilter;
import com.ycloud.mediafilters.AudioEncoderFilter;
import com.ycloud.mediafilters.AudioFilterContext;
import com.ycloud.mediafilters.AudioProcessFilter;
import com.ycloud.mediafilters.AudioSpeedFilter;
import com.ycloud.mediafilters.CameraCaptureFilter;
import com.ycloud.mediafilters.ClipFilter;
import com.ycloud.mediafilters.FeedFrameFilter;
import com.ycloud.mediafilters.FrameConsumer;
import com.ycloud.mediafilters.IMediaSession;
import com.ycloud.mediafilters.MediaFilterContext;
import com.ycloud.mediafilters.MediaFormatAdapterFilter;
import com.ycloud.mediafilters.MediaMuxerFilter;
import com.ycloud.mediafilters.PreviewFilter;
import com.ycloud.mediafilters.VideoDataManagerFilter;
import com.ycloud.mediafilters.VideoEncoderGroupFilter;
import com.ycloud.mediafilters.VideoEndPointFilter;
import com.ycloud.mediarecord.mediacodec.MediaCodecTester;
import com.ycloud.toolbox.camera.b;
import com.ycloud.toolbox.camera.core.g;
import com.ycloud.toolbox.camera.core.j;
import com.ycloud.toolbox.log.c;
import com.ycloud.toolbox.video.VideoModeUtils;
import com.ycloud.ymrmodel.YYMediaSampleAlloc;
import com.yy.hiyo.aab.aop.a;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes4.dex */
public class NewVideoRecordSession implements j, SurfaceHolder.Callback, IMediaSession {
    private static final String TAG = null;
    private AVSyncFilter mAVSyncFilter;
    AudioCaptureFilter mAudioCaptureFilter;
    AudioDataManagerFilter mAudioDataManagerFilter;
    AudioEncoderFilter mAudioEncoderFilter;
    AudioFilterContext mAudioFilterContext;
    private AudioPlayEditor mAudioPlayEditor;
    private AudioPlayEditor.a mAudioPlayEditorListener;
    private Object mAudioPlayEditorLock;
    private float mAudioPlaySpeed;
    AudioProcessFilter mAudioProcessFilter;
    AudioSpeedFilter mAudioSpeedFilter;
    private volatile int mBackgroundMusicID;
    IBlurBitmapCallback mBlurBitmapCallback;
    CameraCaptureFilter mCameraCaptureFilter;
    private j mCameraEventCallback;
    private Object mCameraEventLock;
    protected g mCameraInfo;
    ClipFilter mClipFilter;
    protected Context mContext;
    protected AtomicLong mCurrentCameraLinkID;
    private boolean mEnableAudioFrequencyCalculate;
    private boolean mEnableBroadcast;
    private boolean mEnableVideoRecord;
    com.ycloud.api.videorecord.j mErrorListener;
    private EventHandler mEventHandler;
    FeedFrameFilter mFeedFrameFilter;
    private FocusAndMeteringDeal mFocusAndMeteringDeal;
    private AtomicBoolean mIsRecord;
    private AtomicBoolean mIsStoppingRecord;
    private final Handler mMainHandler;
    MediaFormatAdapterFilter mMediaFormatAdapterFilter;
    MediaMuxerFilter mMediaMuxerFilter;
    private String mModelPath;
    protected OrientationEventListener mOrientationEventListener;
    PreviewFilter mPreviewFilter;
    private int mPreviewFps;
    protected RecordConfig mRecordConfig;
    private Object mRecordConfigLock;
    private k0 mRecordFilterGroup;
    private l0 mRecordFilterSessionWrapper;
    i mRecordListener;
    private Object mRecordLock;
    boolean mRecoverReviewed;
    private AtomicBoolean mRelease;
    private AtomicBoolean mReleaseMuxFilter;
    private YYMediaSampleAlloc mSampleAllocator;
    private int mStopInstruction;
    private boolean mStoreDataInMemory;
    private VideoSurfaceView mSurfaceView;
    TakePictureConfig mTakePictureConfig;
    private com.ycloud.api.videorecord.g mTakePictureListener;
    VideoDataManagerFilter mVideoDataManagerFilter;
    VideoEncoderGroupFilter mVideoEncodeFilter;
    VideoEndPointFilter mVideoEndPointFilter;
    MediaFilterContext mVideoFilterContext;

    private class EventHandler extends Handler {
        final /* synthetic */ NewVideoRecordSession this$0;

        private EventHandler(NewVideoRecordSession r1) {
            this.this$0 = r1;
        }

        /* synthetic */ EventHandler(NewVideoRecordSession r1, AnonymousClass1 r2) {
            this(r1);
        }

        @Override // android.os.Handler
        public void handleMessage(Message r3) {
            int r0 = r3.what;
            if (r0 != 0) goto L5;
            Bitmap r4 = (Bitmap) r3.obj;
            IBlurBitmapCallback r1 = this.this$0.mBlurBitmapCallback;
            if (r1 == null) goto L37;
            r1.onBlurCallback(r4);
            return;
        L37:
            return;
        L5:
            if (r0 != 1) goto L7;
            c.l(NewVideoRecordSession.access$200(), "send onVideoRecordStart message");
            boolean r5 = ((Boolean) r3.obj).booleanValue();
            i r2 = this.this$0.mRecordListener;
            if (r2 == null) goto L35;
            r2.onStart(r5);
            return;
        L35:
            return;
        L7:
            if (r0 != 2) goto L9;
            float r6 = ((Float) r3.obj).floatValue();
            i r7 = this.this$0.mRecordListener;
            if (r7 == null) goto L33;
            r7.onProgress(r6);
            return;
        L33:
            return;
        L9:
            if (r0 != 3) goto L11;
            c.l(NewVideoRecordSession.access$200(), "send onVideoRecordStop message");
            boolean r8 = ((Boolean) r3.obj).booleanValue();
            i r9 = this.this$0.mRecordListener;
            if (r9 == null) goto L31;
            r9.onStop(r8);
            return;
        L31:
            return;
        L11:
            if (r0 != 4) goto L38;
            c.l(NewVideoRecordSession.access$200(), "send onVideoRecordError message");
            int r10 = r3.arg1;
            String r11 = (String) r3.obj;
            com.ycloud.api.videorecord.j r12 = this.this$0.mErrorListener;
            if (r12 == null) goto L29;
            r12.onVideoRecordError(r10, r11);
            return;
        L29:
            return;
        }
    }

    static final enum LifeStatus extends Enum<LifeStatus> {
        private static final /* synthetic */ LifeStatus[] $VALUES = null;
        public static final LifeStatus PAUSE = null;
        public static final LifeStatus RESUME = null;

        static {
            LifeStatus r0 = new LifeStatus("PAUSE", 0);
            PAUSE = r0;
            LifeStatus r1 = new LifeStatus("RESUME", 1);
            RESUME = r1;
            $VALUES = new LifeStatus[]{r0, r1};
        }

        private LifeStatus(String r1, int r2) {
            super(r1, r2);
        }

        public static LifeStatus valueOf(String r1) {
            return (LifeStatus) Enum.valueOf(LifeStatus.class, r1);
        }

        public static LifeStatus[] values() {
            return (LifeStatus[]) $VALUES.clone();
        }
    }

    static {
        TAG = NewVideoRecordSession.class.getSimpleName();
        com.ycloud.api.common.g.e(false);     // Catch: UnsatisfiedLinkError -> L5
        a.d("ffmpeg-neon");     // Catch: UnsatisfiedLinkError -> L5
        a.d("mfyuv");     // Catch: UnsatisfiedLinkError -> L5
        a.d("ycmedia");     // Catch: UnsatisfiedLinkError -> L5
        return;
    L5:
        e = move-exception;
        c.e("NewVideoRecordSession", "LoadLibrary failed, UnsatisfiedLinkError " + e.getMessage());
        if (e.getMessage() != null) goto L9;
        return;
    L9:
        if (e.getMessage().isEmpty() == false) goto L11;
        return;
    L11:
        if (e.getMessage().contains("unexpected e_machine: 40") == false) goto L18;
        com.ycloud.api.common.g.e(true);
        return;
    }

    public NewVideoRecordSession(Context r9, VideoSurfaceView r10, ResolutionType r11, String r12) {
        this.mRecordConfigLock = new Object();
        this.mCameraInfo = null;
        this.mCurrentCameraLinkID = new AtomicLong(-1);
        this.mRecordFilterSessionWrapper = null;
        this.mCameraCaptureFilter = null;
        this.mRecordFilterGroup = null;
        this.mPreviewFilter = null;
        this.mClipFilter = null;
        this.mVideoEncodeFilter = null;
        this.mFeedFrameFilter = null;
        this.mVideoEndPointFilter = null;
        this.mVideoFilterContext = null;
        this.mAudioFilterContext = null;
        this.mMediaMuxerFilter = null;
        this.mAudioCaptureFilter = null;
        this.mAudioEncoderFilter = null;
        this.mAudioProcessFilter = null;
        this.mAudioSpeedFilter = null;
        this.mMediaFormatAdapterFilter = null;
        this.mVideoDataManagerFilter = null;
        this.mAudioDataManagerFilter = null;
        this.mRecoverReviewed = true;
        this.mIsRecord = new AtomicBoolean(false);
        this.mIsStoppingRecord = new AtomicBoolean(false);
        this.mRelease = new AtomicBoolean(false);
        this.mReleaseMuxFilter = new AtomicBoolean(false);
        this.mRecordLock = new Object();
        this.mStoreDataInMemory = false;
        this.mAudioPlayEditorLock = new Object();
        this.mBackgroundMusicID = -1;
        this.mAudioPlaySpeed = 1.0f;
        this.mCameraEventCallback = null;
        this.mCameraEventLock = new Object();
        this.mEnableBroadcast = false;
        this.mEnableVideoRecord = true;
        this.mSampleAllocator = null;
        this.mStopInstruction = 0;
        this.mModelPath = null;
        this.mPreviewFps = 30;
        this.mMainHandler = new Handler(Looper.getMainLooper());
        this.mAudioPlayEditorListener = new AnonymousClass7(this);
        this.mTakePictureConfig = null;
        init(r9, r10, r11, r12, false);
    }

    public NewVideoRecordSession(Context r5, VideoSurfaceView r6, ResolutionType r7, String r8, boolean r9) {
        this.mRecordConfigLock = new Object();
        this.mCameraInfo = null;
        this.mCurrentCameraLinkID = new AtomicLong(-1);
        this.mRecordFilterSessionWrapper = null;
        this.mCameraCaptureFilter = null;
        this.mRecordFilterGroup = null;
        this.mPreviewFilter = null;
        this.mClipFilter = null;
        this.mVideoEncodeFilter = null;
        this.mFeedFrameFilter = null;
        this.mVideoEndPointFilter = null;
        this.mVideoFilterContext = null;
        this.mAudioFilterContext = null;
        this.mMediaMuxerFilter = null;
        this.mAudioCaptureFilter = null;
        this.mAudioEncoderFilter = null;
        this.mAudioProcessFilter = null;
        this.mAudioSpeedFilter = null;
        this.mMediaFormatAdapterFilter = null;
        this.mVideoDataManagerFilter = null;
        this.mAudioDataManagerFilter = null;
        this.mRecoverReviewed = true;
        this.mIsRecord = new AtomicBoolean(false);
        this.mIsStoppingRecord = new AtomicBoolean(false);
        this.mRelease = new AtomicBoolean(false);
        this.mReleaseMuxFilter = new AtomicBoolean(false);
        this.mRecordLock = new Object();
        this.mStoreDataInMemory = false;
        this.mAudioPlayEditorLock = new Object();
        this.mBackgroundMusicID = -1;
        this.mAudioPlaySpeed = 1.0f;
        this.mCameraEventCallback = null;
        this.mCameraEventLock = new Object();
        this.mEnableBroadcast = false;
        this.mEnableVideoRecord = true;
        this.mSampleAllocator = null;
        this.mStopInstruction = 0;
        this.mModelPath = null;
        this.mPreviewFps = 30;
        this.mMainHandler = new Handler(Looper.getMainLooper());
        this.mAudioPlayEditorListener = new AnonymousClass7(this);
        this.mTakePictureConfig = null;
        init(r5, r6, r7, r8, r9);
    }

    static /* synthetic */ Object access$100(NewVideoRecordSession r0) {
        return r0.mRecordConfigLock;
    }

    static /* synthetic */ AtomicBoolean access$1000(NewVideoRecordSession r0) {
        return r0.mIsStoppingRecord;
    }

    static /* synthetic */ AtomicBoolean access$1100(NewVideoRecordSession r0) {
        return r0.mIsRecord;
    }

    static /* synthetic */ EventHandler access$1200(NewVideoRecordSession r0) {
        return r0.mEventHandler;
    }

    static /* synthetic */ int access$1300(NewVideoRecordSession r0) {
        return r0.mStopInstruction;
    }

    static /* synthetic */ int access$1302(NewVideoRecordSession r0, int r1) {
        r0.mStopInstruction = r1;
        return r1;
    }

    static /* synthetic */ int access$1308(NewVideoRecordSession r2) {
        int r0 = r2.mStopInstruction;
        r2.mStopInstruction = r0 + 1;
        return r0;
    }

    static /* synthetic */ Object access$1400(NewVideoRecordSession r0) {
        return r0.mCameraEventLock;
    }

    static /* synthetic */ j access$1500(NewVideoRecordSession r0) {
        return r0.mCameraEventCallback;
    }

    static /* synthetic */ com.ycloud.api.videorecord.g access$1600(NewVideoRecordSession r0) {
        return r0.mTakePictureListener;
    }

    static /* synthetic */ String access$200() {
        return TAG;
    }

    static /* synthetic */ AtomicBoolean access$300(NewVideoRecordSession r0) {
        return r0.mRelease;
    }

    static /* synthetic */ String access$400(NewVideoRecordSession r0) {
        return r0.mModelPath;
    }

    static /* synthetic */ k0 access$500(NewVideoRecordSession r0) {
        return r0.mRecordFilterGroup;
    }

    static /* synthetic */ k0 access$502(NewVideoRecordSession r0, k0 r1) {
        r0.mRecordFilterGroup = r1;
        return r1;
    }

    static /* synthetic */ boolean access$600(NewVideoRecordSession r0) {
        return r0.mEnableVideoRecord;
    }

    static /* synthetic */ l0 access$700(NewVideoRecordSession r0) {
        return r0.mRecordFilterSessionWrapper;
    }

    static /* synthetic */ l0 access$702(NewVideoRecordSession r0, l0 r1) {
        r0.mRecordFilterSessionWrapper = r1;
        return r1;
    }

    static /* synthetic */ boolean access$800(NewVideoRecordSession r0) {
        return r0.mStoreDataInMemory;
    }

    static /* synthetic */ Object access$900(NewVideoRecordSession r0) {
        return r0.mRecordLock;
    }

    private CameraDataUtils.a getCameraConfig() {
        if (this.mRecordConfig != null) goto L6;
        return null;
    L6:
        CameraDataUtils.a r0 = new CameraDataUtils.a();
        r0.d = CameraDataUtils.CameraResolutionMode.CAMERA_RESOLUTION_PRECISE_MODE;
        r0.b = this.mRecordConfig.getCaptureWidth();
        r0.c = this.mRecordConfig.getCaptureHeight();
        r0.e = this.mPreviewFps;
        r0.a = b.f((Activity) this.mContext);
        return r0;
    }

    private void init(Context r5, VideoSurfaceView r6, ResolutionType r7, String r8, boolean r9) {
        com.ycloud.toolbox.statistics.b.b().d(2, System.currentTimeMillis());
        d.d().q(r7);
        com.ycloud.api.config.i.d().a();
        this.mSampleAllocator = new YYMediaSampleAlloc();
        this.mEventHandler = new EventHandler(this, null);
        h.r();
        this.mRecordConfig = new RecordConfig();
        this.mModelPath = r8;
        this.mContext = r5;
        this.mSurfaceView = r6;
        this.mEnableBroadcast = r9;
        if (com.ycloud.api.common.g.c() == false) goto L5;
    L7:
        boolean r10 = false;
    L8:
        this.mEnableVideoRecord = r10;
        this.mVideoFilterContext = new MediaFilterContext(r5, this.mSampleAllocator);
        b.n(r5);
        b.g().k(r5);
        if (this.mEnableVideoRecord == false) goto L11;
        this.mAudioFilterContext = new AudioFilterContext(this.mSampleAllocator);
    L11:
        this.mVideoFilterContext.setRecordConfig(this.mRecordConfig);
        if (this.mEnableVideoRecord == false) goto L14;
        this.mAudioFilterContext.setRecordConfig(this.mRecordConfig);
    L14:
        this.mCameraCaptureFilter = new CameraCaptureFilter(this.mContext, this.mVideoFilterContext);
        this.mRecordFilterSessionWrapper = new l0(this.mRecordConfig, this.mVideoFilterContext);
        k0 r11 = new k0(this.mContext, this.mRecordFilterSessionWrapper.w(), this.mVideoFilterContext.getGLManager().getLooper());
        this.mRecordFilterGroup = r11;
        r11.h0(this.mVideoFilterContext);
        this.mRecordFilterGroup.Q();
        this.mRecordFilterSessionWrapper.G(this.mRecordFilterGroup);
        if (this.mEnableBroadcast == false) goto L17;
        this.mFeedFrameFilter = new FeedFrameFilter(this.mVideoFilterContext);
    L17:
        this.mClipFilter = new ClipFilter();
        if (this.mEnableBroadcast == true) goto L20;
        this.mVideoEncodeFilter = new VideoEncoderGroupFilter(this.mVideoFilterContext, true);
    L20:
        this.mPreviewFilter = new PreviewFilter(this.mVideoFilterContext);
        if (this.mEnableVideoRecord == false) goto L25;
        this.mVideoEndPointFilter = new VideoEndPointFilter(this.mVideoFilterContext);
        MediaMuxerFilter r12 = new MediaMuxerFilter(this.mVideoFilterContext, true);
        this.mMediaMuxerFilter = r12;
        r12.setVideoAudioSync(true);
        this.mMediaMuxerFilter.setSingleStreamOfEndMode(true);
        MediaFormatAdapterFilter r13 = new MediaFormatAdapterFilter(this.mVideoFilterContext);
        this.mMediaFormatAdapterFilter = r13;
        r13.setNAL3ValidNAL4(true);
        boolean r14 = d.d().w();
        this.mStoreDataInMemory = r14;
        if (r14 == false) goto L25;
        this.mVideoDataManagerFilter = new VideoDataManagerFilter(this.mVideoFilterContext);
        this.mAudioDataManagerFilter = new AudioDataManagerFilter(this.mVideoFilterContext);
    L25:
        this.mVideoFilterContext.getGLManager().registerFilter(this.mCameraCaptureFilter);
        this.mVideoFilterContext.getGLManager().registerFilter(this.mRecordFilterGroup);
        this.mVideoFilterContext.getGLManager().registerFilter(this.mPreviewFilter);
        if (this.mEnableBroadcast == false) goto L28;
        this.mVideoFilterContext.getGLManager().registerFilter(this.mFeedFrameFilter);
    L28:
        this.mVideoFilterContext.getGLManager().registerFilter(this.mClipFilter);
        if (this.mEnableVideoRecord == false) goto L32;
        this.mVideoFilterContext.getGLManager().registerFilter(this.mVideoEncodeFilter);
        this.mVideoFilterContext.getGLManager().registerFilter(this.mVideoEndPointFilter);
        this.mVideoFilterContext.getGLManager().registerFilter(this.mMediaMuxerFilter);
    L32:
        if (this.mEnableVideoRecord == false) goto L34;
        AudioCaptureFilter r15 = new AudioCaptureFilter(this.mAudioFilterContext);
        this.mAudioCaptureFilter = r15;
        this.mCameraCaptureFilter.setAudioCaptureFilterRef(r15);
        this.mAudioEncoderFilter = new AudioEncoderFilter(this.mAudioFilterContext);
        this.mAudioProcessFilter = new AudioProcessFilter(this.mAudioFilterContext);
        this.mAudioSpeedFilter = new AudioSpeedFilter(this.mAudioFilterContext);
        this.mAudioFilterContext.getAudioManager().registerFilter(this.mAudioCaptureFilter);
        this.mAudioFilterContext.getAudioManager().registerFilter(this.mAudioProcessFilter);
        this.mAudioFilterContext.getAudioManager().registerFilter(this.mAudioEncoderFilter);
        this.mAudioFilterContext.getAudioManager().registerFilter(this.mAudioSpeedFilter);
        this.mAVSyncFilter = new AVSyncFilter();
    L34:
        this.mCameraCaptureFilter.addDownStream(this.mRecordFilterGroup);
        if (this.mEnableVideoRecord == false) goto L42;
        this.mClipFilter.addDownStream(this.mVideoEncodeFilter);
        if (this.mStoreDataInMemory == false) goto L39;
        AbstractYYMediaFilter r16 = this.mVideoEncodeFilter.getOutputFilter();
        MediaFormatAdapterFilter r17 = this.mMediaFormatAdapterFilter;
        AbstractYYMediaFilter r18 = this.mAVSyncFilter.addDownStream(this.mVideoDataManagerFilter);
    L40:
        r16.addDownStream(r17.addDownStream(r18.addDownStream(this.mMediaMuxerFilter)));
        goto L42
    L39:
        r16 = this.mVideoEncodeFilter.getOutputFilter();
        r17 = this.mMediaFormatAdapterFilter;
        r18 = this.mAVSyncFilter;
    L42:
        if (this.mEnableBroadcast == false) goto L44;
        this.mRecordFilterGroup.g0(this.mFeedFrameFilter, this.mPreviewFilter);
        this.mRecordFilterGroup.d0(true);
    L46:
        if (this.mEnableVideoRecord == true) goto L48;
    L52:
        this.mVideoFilterContext.getGLManager().setMediaSession(this);
        if (this.mEnableVideoRecord == false) goto L55;
        this.mAudioFilterContext.getAudioManager().setMediaSession(this);
    L55:
        MeidacodecConfig.loadConfig(this.mContext.getApplicationContext());
        VideoSurfaceView r19 = this.mSurfaceView;
        if (r19 != null) goto L58;
    L60:
        final Context r20 = this.mContext;
        this.mOrientationEventListener = new AnonymousClass1(this, r20);
        b.g().q(this);
        this.mFocusAndMeteringDeal = new FocusAndMeteringDeal();
        final WeakReference r21 = new WeakReference(this.mVideoFilterContext);
        this.mVideoFilterContext.getGLManager().post(new AnonymousClass2(this, r21));
        setFrameRate(this.mRecordConfig.getFrameRate());
        setBitRate(this.mRecordConfig.getBitRate());
        if (this.mEnableVideoRecord == false) goto L64;
        this.mVideoFilterContext.getGLManager().post(new AnonymousClass3(this));
        return;
    L64:
        return;
    L58:
        if (r19.getHolder() == null) goto L60;
        this.mSurfaceView.getHolder().addCallback(this);
        goto L60
    L48:
        if (this.mStoreDataInMemory == false) goto L50;
        AudioCaptureFilter r22 = this.mAudioCaptureFilter;
        AudioProcessFilter r23 = this.mAudioProcessFilter;
        AudioSpeedFilter r24 = this.mAudioSpeedFilter;
        AudioEncoderFilter r25 = this.mAudioEncoderFilter;
        AbstractYYMediaFilter r26 = this.mAVSyncFilter.addDownStream(this.mAudioDataManagerFilter);
    L51:
        r22.addDownStream(r23.addDownStream(r24.addDownStream(r25.addDownStream(r26.addDownStream(this.mMediaMuxerFilter)))));
        goto L52
    L50:
        r22 = this.mAudioCaptureFilter;
        r23 = this.mAudioProcessFilter;
        r24 = this.mAudioSpeedFilter;
        r25 = this.mAudioEncoderFilter;
        r26 = this.mAVSyncFilter;
        goto L51
    L44:
        this.mRecordFilterGroup.g0(this.mClipFilter, this.mPreviewFilter);
        goto L46
    L5:
        if (this.mEnableBroadcast == true) goto L7;
        r10 = true;
        goto L8
    }

    private void notifyFiltersLifeStatusChanged(final LifeStatus r4) {
        if (this.mVideoFilterContext != null) goto L5;
        return;
    L5:
        Object r0 = this.mRecordLock;
        monitor-enter(r0);
        this.mVideoFilterContext.getGLManager().post(new AnonymousClass19(this, r4));     // Catch: Throwable -> L10
        monitor-exit(r0);     // Catch: Throwable -> L10
        return;
    L10:
        th = move-exception;
        throw th;
    }

    private void openCamera() {
        c.l(TAG, "[camera] [trace] openCamera");
        CameraDataUtils.a r0 = getCameraConfig();
        long r1 = b.g().x(r0);
        this.mCurrentCameraLinkID.set(r1);
        this.mFocusAndMeteringDeal.setCameraLinkID(r1);
        if (r1 != (-1)) goto L6;
        c.d("[camera]", "VideoRecordInternalCamDecouple openCamera fail");
        return;
    }

    private void setEffectIsRestart(boolean r2) {
        this.mVideoFilterContext.getGLManager().post(new AnonymousClass16(this));
    }

    private void setupPreview() {
        MediaFilterContext r0 = this.mVideoFilterContext;
        if (r0 == null) goto L6;
        r0.getGLManager().getHandler().post(new AnonymousClass21(this));
        return;
    }

    private void startAudioCapture() {
        AudioFilterContext r0 = this.mAudioFilterContext;
        if (r0 != null) goto L6;
        return;
    L6:
        if (r0.getRecordConfig().getEnableAudioRecord() == false) goto L9;
        this.mAudioFilterContext.getAudioManager().post(new AnonymousClass18(this));
        return;
    }

    private void stopAudioCapture() {
        AudioFilterContext r0 = this.mAudioFilterContext;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.getAudioManager().post(new AnonymousClass20(this));
    }

    public int addAudioFileToPlay(String r14, long r15, long r17, boolean r19, long r20, boolean r22) {
        Object r2 = this.mAudioPlayEditorLock;
        monitor-enter(r2);
    L12:
        th = move-exception;
        throw th;
    L5:
        if (this.mAudioPlayEditor != null) goto L7;
        AudioPlayEditor r0 = new AudioPlayEditor();     // Catch: Throwable -> L12
        this.mAudioPlayEditor = r0;     // Catch: Throwable -> L12
        r0.o(this.mContext);     // Catch: Throwable -> L12
        this.mAudioPlayEditor.y(this.mAudioPlaySpeed);     // Catch: Throwable -> L12
        this.mAudioPlayEditor.g(this.mEnableAudioFrequencyCalculate);     // Catch: Throwable -> L12
    L7:
        int r1 = this.mAudioPlayEditor.e(r14, r15, r17, r19, r20);     // Catch: Throwable -> L12
        if (r22 == false) goto L10;
        this.mAudioPlayEditor.A();     // Catch: Throwable -> L12
    L10:
        monitor-exit(r2);     // Catch: Throwable -> L12
        return r1;
    }

    public void adjustVideoSize(final int r4, final int r5) {
        final WeakReference r0 = new WeakReference(this.mVideoFilterContext);
        this.mVideoFilterContext.getGLManager().post(new AnonymousClass40(this, r0, r4, r5));
        l0 r1 = this.mRecordFilterSessionWrapper;
        if (r1 == null) goto L6;
        r1.g(r4, r5);
        return;
    }

    public int audioFrequencyData(float[] r4, int r5) {
        if (this.mRecordConfig != null) goto L5;
    L25:
        return 0;
    L5:
        if (this.mIsRecord.get() == false) goto L25;
        if (this.mRecordConfig.getEnableAudioRecord() == false) goto L13;
        AudioCaptureFilter r0 = this.mAudioCaptureFilter;
        if (r0 != null) goto L12;
    L21:
        return 0;
    L12:
        return r0.audioFrequencyData(r4, r5);
    L13:
        Object r1 = this.mAudioPlayEditorLock;
        monitor-enter(r1);
        AudioPlayEditor r2 = this.mAudioPlayEditor;     // Catch: Throwable -> L22
        if (r2 == null) goto L20;
        int r6 = r2.i(r4, r5);     // Catch: Throwable -> L22
        monitor-exit(r1);     // Catch: Throwable -> L22
        return r6;
    L20:
        monitor-exit(r1);     // Catch: Throwable -> L22
    L22:
        th = move-exception;
        throw th;
    }

    @Override // com.ycloud.mediafilters.IMediaSession
    public void audioMgrCleanup() {
        if (this.mRelease.get() == false) goto L10;
        this.mAudioCaptureFilter = null;
        this.mAudioProcessFilter = null;
        this.mAudioEncoderFilter = null;
        if (this.mReleaseMuxFilter.get() == false) goto L7;
        c.l(TAG, "audioMgrCleanup set MediaMuxFilter null");
        this.mMediaMuxerFilter = null;
        AtomicBoolean r0 = this.mReleaseMuxFilter;
        boolean r1 = false;
    L8:
        r0.set(r1);
        c.l(TAG, "VideoRecordSession audioMgrCleanup");
        return;
    L7:
        r0 = this.mReleaseMuxFilter;
        r1 = true;
        goto L8
    }

    public void autoFocus(com.ycloud.toolbox.camera.core.h r2) {
        b.g().a(r2);
    }

    public void cancelFocusAndMetering() {
        this.mFocusAndMeteringDeal.cancelFocusAndMetering();
    }

    public void delayInitSTMobile() {
    }

    public void enableAudioFrequencyCalculate(boolean r3) {
        this.mEnableAudioFrequencyCalculate = r3;
        if (this.mAudioCaptureFilter == null) goto L14;
        RecordConfig r0 = this.mRecordConfig;
        if (r0 != null) goto L8;
        return;
    L8:
        if (r0.getEnableAudioRecord() == true) goto L10;
    L12:
        boolean r1 = false;
    L13:
        this.mAudioCaptureFilter.enableAudioFrequencyCalculate(r1);
        goto L14
    L10:
        if (this.mEnableAudioFrequencyCalculate == false) goto L12;
        r1 = true;
    L14:
        Object r2 = this.mAudioPlayEditorLock;
        monitor-enter(r2);
        AudioPlayEditor r4 = this.mAudioPlayEditor;     // Catch: Throwable -> L21
        if (r4 == null) goto L19;
        r4.g(r3);     // Catch: Throwable -> L21
    L19:
        monitor-exit(r2);     // Catch: Throwable -> L21
        return;
    L21:
        th = move-exception;
        throw th;
    }

    public void focusAndMetering(float r2, float r3, boolean r4) {
        this.mFocusAndMeteringDeal.focusAndMetering(r2, r3, r4);
    }

    public long getAudioPlayPositionInMS() {
        Object r0 = this.mAudioPlayEditorLock;
        monitor-enter(r0);
        AudioPlayEditor r1 = this.mAudioPlayEditor;     // Catch: Throwable -> L12
        if (r1 == null) goto L9;
        long r2 = r1.k();     // Catch: Throwable -> L12
        monitor-exit(r0);     // Catch: Throwable -> L12
        return r2;
    L9:
        monitor-exit(r0);     // Catch: Throwable -> L12
        return 0;
    L12:
        th = move-exception;
        throw th;
    }

    public synchronized CameraDataUtils.CameraFacing getCameraFacing() {
        monitor-enter(this);
    L13:
        th = move-exception;
        throw th;
    L4:
        if (this.mCurrentCameraLinkID.get() != (-1)) goto L6;
    L10:
        CameraDataUtils.CameraFacing r0 = b.g().e();     // Catch: Throwable -> L13
        c.l(TAG, "getCameraFacing2: " + r0);     // Catch: Throwable -> L13
        monitor-exit(this);
        return r0;
    L6:
        if (this.mCameraInfo == null) goto L10;
        c.l(TAG, "getCameraFacing1: " + this.mCameraInfo.a);     // Catch: Throwable -> L13
        CameraDataUtils.CameraFacing r1 = this.mCameraInfo.a;     // Catch: Throwable -> L13
        monitor-exit(this);
        return r1;
    }

    public Rect getCurrentVideoRect() {
        PreviewFilter r0 = this.mPreviewFilter;
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.getCurrentVideoRect();
    }

    public int getEffectFiltersTimestamp(int r2) {
        return this.mRecordFilterGroup.X(r2);
    }

    public Rect getFinalPreviewRectByAspect(AspectRatioType r2) {
        PreviewFilter r0 = this.mPreviewFilter;
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.getFinalPreviewRectByAspect(r2);
    }

    public int getMaxZoom() {
        if (this.mCurrentCameraLinkID.get() != (-1)) goto L5;
        return 0;
    L5:
        return b.g().i();
    }

    public String[] getRecordAudioPaths() {
        return null;
    }

    public l0 getRecordFilterSessionWrapper() {
        return this.mRecordFilterSessionWrapper;
    }

    public int getVideoHeight() {
        RecordConfig r0 = this.mRecordConfig;
        if (r0 != null) goto L7;
        return 0;
    L7:
        return r0.getVideoHeight();
    }

    public int getVideoWidth() {
        RecordConfig r0 = this.mRecordConfig;
        if (r0 != null) goto L7;
        return 0;
    L7:
        return r0.getVideoWidth();
    }

    public int getZoom() {
        if (this.mCurrentCameraLinkID.get() != (-1)) goto L5;
        return 0;
    L5:
        return b.g().j();
    }

    @Override // com.ycloud.mediafilters.IMediaSession
    public void glMgrCleanup() {
        if (this.mRelease.get() == false) goto L10;
        this.mCameraCaptureFilter = null;
        this.mRecordFilterGroup = null;
        this.mFeedFrameFilter = null;
        this.mClipFilter = null;
        this.mVideoEncodeFilter = null;
        this.mPreviewFilter = null;
        this.mVideoEndPointFilter = null;
        this.mVideoFilterContext = null;
        if (this.mReleaseMuxFilter.get() == false) goto L7;
        c.l(TAG, "glMgrCleanup set MediaMuxFilter null");
        this.mMediaMuxerFilter = null;
        AtomicBoolean r1 = this.mReleaseMuxFilter;
        boolean r2 = false;
    L8:
        r1.set(r2);
        this.mContext = null;
        this.mSurfaceView = null;
        c.l(TAG, "VideoRecordSession glMgrCleanup");
        return;
    L7:
        r1 = this.mReleaseMuxFilter;
        r2 = true;
        goto L8
    }

    public boolean isRecordEnabeled() {
        return MediaCodecTester.testHard264Enable();
    }

    @Override // com.ycloud.toolbox.camera.core.j
    public void onCameraOpenFail(final CameraDataUtils.CameraFacing r3, final String r4) {
        c.l("[camera]", "onCameraOpenFail cameraFacing=" + r3 + " reason=" + r4);
        this.mMainHandler.post(new AnonymousClass32(this, r4, r3));
    }

    @Override // com.ycloud.toolbox.camera.core.j
    public void onCameraOpenSuccess(final CameraDataUtils.CameraFacing r3) {
        c.l("[camera]", "onCameraOpenSuccess cameraFacing=" + r3);
        this.mMainHandler.post(new AnonymousClass31(this, r3));
    }

    @Override // com.ycloud.toolbox.camera.core.j
    public void onCameraPreviewParameter(final CameraDataUtils.CameraFacing r3, final g r4) {
        c.l("[camera]", "onCameraPreviewParameter cameraFacing=" + r3);
        MediaFilterContext r0 = this.mVideoFilterContext;
        if (r0 != null) goto L5;
    L7:
        setupPreview();
        this.mMainHandler.post(new AnonymousClass34(this, r3, r4));
        return;
    L5:
        if (r0.getGLManager() == null) goto L7;
        this.mVideoFilterContext.getGLManager().post(new AnonymousClass33(this, r4));
        goto L7
    }

    @Override // com.ycloud.toolbox.camera.core.j
    public void onCameraRelease(final CameraDataUtils.CameraFacing r3) {
        c.l("[camera]", "onCameraRelease cameraFacing=" + r3);
        MediaFilterContext r0 = this.mVideoFilterContext;
        if (r0 != null) goto L5;
    L7:
        this.mMainHandler.post(new AnonymousClass36(this, r3));
        return;
    L5:
        if (r0.getGLManager() == null) goto L7;
        this.mVideoFilterContext.getGLManager().post(new AnonymousClass35(this, r3));
        goto L7
    }

    public synchronized void onPause() {
        monitor-enter(this);
        String r0 = TAG;     // Catch: Throwable -> L16
        c.l(r0, "onPause");     // Catch: Throwable -> L16
        if (this.mRelease.get() == false) goto L6;
    L13:
        c.l(r0, "onPause after released , just return");     // Catch: Throwable -> L16
    L14:
        monitor-exit(this);
        return;
    L6:
        if (this.mCurrentCameraLinkID.get() == (-1)) goto L13;
        notifyFiltersLifeStatusChanged(LifeStatus.PAUSE);     // Catch: Throwable -> L16
        stopRecord();     // Catch: Throwable -> L16
        releaseCamera();     // Catch: Throwable -> L16
        if (this.mEnableVideoRecord == false) goto L10;
        stopAudioCapture();     // Catch: Throwable -> L16
    L10:
        l0 r1 = this.mRecordFilterSessionWrapper;     // Catch: Throwable -> L16
        if (r1 == null) goto L14;
        r1.n();     // Catch: Throwable -> L16
    L16:
        th = move-exception;
        throw th;
    }

    public synchronized void onResume() throws VideoRecordException {
        monitor-enter(this);
        c.l(TAG, "onResume");     // Catch: Throwable -> L15
        if (this.mRelease.get() == false) goto L6;
    L13:
        monitor-exit(this);
        return;
    L6:
        if (this.mCurrentCameraLinkID.get() != (-1)) goto L13;
        notifyFiltersLifeStatusChanged(LifeStatus.RESUME);     // Catch: Throwable -> L15
        f.d(true);     // Catch: Throwable -> L15
        openCamera();     // Catch: Throwable -> L15
        if (this.mEnableVideoRecord == false) goto L10;
        startAudioCapture();     // Catch: Throwable -> L15
    L10:
        this.mPreviewFilter.setPreviewStart(false);     // Catch: Throwable -> L15
        l0 r0 = this.mRecordFilterSessionWrapper;     // Catch: Throwable -> L15
        if (r0 == null) goto L13;
        r0.F();     // Catch: Throwable -> L15
    L15:
        th = move-exception;
        throw th;
    }

    public void pauseRecord() {
        long r0 = com.ycloud.datamanager.a.n().i();
        Object r2 = this.mAudioPlayEditorLock;
        monitor-enter(r2);
        AudioPlayEditor r3 = this.mAudioPlayEditor;     // Catch: Throwable -> L11
        if (r3 == null) goto L7;
        r3.n();     // Catch: Throwable -> L11
        r0 = this.mAudioPlayEditor.k() * 1000;     // Catch: Throwable -> L11
        boolean r4 = true;
    L8:
        monitor-exit(r2);     // Catch: Throwable -> L11
        this.mAVSyncFilter.stopRecord(new AnonymousClass8(this), r0, r4);
        c.l(TAG, "[tracer] pauseRecord!!!");
        return;
    L7:
        r4 = false;
    L11:
        th = move-exception;
        throw th;
    }

    public void recoverPreview() {
        this.mVideoFilterContext.getGLManager().post(new AnonymousClass37(this));
    }

    public synchronized void release() {
        monitor-enter(this);
        this.mRelease.set(true);     // Catch: Throwable -> L38
        String r0 = TAG;     // Catch: Throwable -> L38
        c.l(r0, "[tracer] release begin");     // Catch: Throwable -> L38
        OrientationEventListener r1 = this.mOrientationEventListener;     // Catch: Throwable -> L38
        if (r1 == null) goto L6;
        r1.disable();     // Catch: Throwable -> L38
        this.mOrientationEventListener = null;     // Catch: Throwable -> L38
    L6:
        Object r2 = this.mAudioPlayEditorLock;     // Catch: Throwable -> L38
        monitor-enter(r2);     // Catch: Throwable -> L38
        AudioPlayEditor r3 = this.mAudioPlayEditor;     // Catch: Throwable -> L35
        if (r3 == null) goto L11;
        r3.t();     // Catch: Throwable -> L35
        this.mAudioPlayEditor = null;     // Catch: Throwable -> L35
    L11:
        this.mBackgroundMusicID = -1;     // Catch: Throwable -> L35
        monitor-exit(r2);     // Catch: Throwable -> L35
        releaseRecorder();     // Catch: Throwable -> L38
        if (this.mEnableVideoRecord == false) goto L16;
        stopAudioCapture();     // Catch: Throwable -> L38
    L16:
        releaseCamera();     // Catch: Throwable -> L38
        b.g().q(null);     // Catch: Throwable -> L38
        stopRecord();     // Catch: Throwable -> L38
        HardSurfaceEncoder.releaseEncoder();     // Catch: Throwable -> L38
        MediaFilterContext r4 = this.mVideoFilterContext;     // Catch: Throwable -> L38
        if (r4 == null) goto L19;
        r4.getGLManager().post(new AnonymousClass29(this));     // Catch: Throwable -> L38
        this.mVideoFilterContext.getGLManager().quit();     // Catch: Throwable -> L38
    L19:
        AudioFilterContext r5 = this.mAudioFilterContext;     // Catch: Throwable -> L38
        if (r5 == null) goto L22;
        r5.getAudioManager().post(new AnonymousClass30(this));     // Catch: Throwable -> L38
    L22:
        AudioFilterContext r6 = this.mAudioFilterContext;     // Catch: Throwable -> L38
        if (r6 == null) goto L25;
        r6.getAudioManager().quit();     // Catch: Throwable -> L38
        this.mAudioFilterContext = null;     // Catch: Throwable -> L38
    L25:
        this.mBlurBitmapCallback = null;     // Catch: Throwable -> L38
        Object r7 = this.mRecordConfigLock;     // Catch: Throwable -> L38
        monitor-enter(r7);     // Catch: Throwable -> L38
        this.mRecordConfig.setRecordListener(null);     // Catch: Throwable -> L32
        this.mRecordConfig.setAudioRecordListener(null);     // Catch: Throwable -> L32
        this.mRecordConfig = null;     // Catch: Throwable -> L32
        monitor-exit(r7);     // Catch: Throwable -> L32
        c.l(r0, "[tracer] VideoRecordSession release end !!");     // Catch: Throwable -> L38
        MeidacodecConfig.unLoadConfig();     // Catch: Throwable -> L38
        setTakePictureListener(null);     // Catch: Throwable -> L38
        monitor-exit(this);
        return;
    L32:
        th = move-exception;
        throw th;     // Catch: Throwable -> L38
    L35:
        th = move-exception;
        throw th;     // Catch: Throwable -> L38
    L38:
        th = move-exception;
        throw th;
    }

    protected void releaseCamera() {
        c.l(TAG, "releaseCamera!!!");
        b.g().z();
        this.mCurrentCameraLinkID.set(-1);
    }

    protected void releaseRecorder() {
        OrientationEventListener r0 = this.mOrientationEventListener;
        if (r0 == null) goto L6;
        r0.disable();
        return;
    }

    public void removeAllAudioFile() {
        Object r0 = this.mAudioPlayEditorLock;
        monitor-enter(r0);
        AudioPlayEditor r1 = this.mAudioPlayEditor;     // Catch: Throwable -> L10
        if (r1 == null) goto L7;
        r1.f();     // Catch: Throwable -> L10
        this.mAudioPlayEditor.t();     // Catch: Throwable -> L10
        this.mAudioPlayEditor = null;     // Catch: Throwable -> L10
    L7:
        this.mBackgroundMusicID = -1;     // Catch: Throwable -> L10
        monitor-exit(r0);     // Catch: Throwable -> L10
        return;
    L10:
        th = move-exception;
        throw th;
    }

    public void removeAudioFile(int r3) {
        Object r0 = this.mAudioPlayEditorLock;
        monitor-enter(r0);
        AudioPlayEditor r1 = this.mAudioPlayEditor;     // Catch: Throwable -> L14
        if (r1 == null) goto L8;
        r1.u(r3);     // Catch: Throwable -> L14
    L8:
        if (this.mBackgroundMusicID != r3) goto L12;
        this.mBackgroundMusicID = -1;     // Catch: Throwable -> L14
        AudioPlayEditor r4 = this.mAudioPlayEditor;     // Catch: Throwable -> L14
        if (r4 == null) goto L12;
        r4.x(null);     // Catch: Throwable -> L14
    L12:
        monitor-exit(r0);     // Catch: Throwable -> L14
        return;
    L14:
        th = move-exception;
        throw th;
    }

    public void restoreVideoSize() {
        final WeakReference r0 = new WeakReference(this.mVideoFilterContext);
        this.mVideoFilterContext.getGLManager().post(new AnonymousClass41(this, r0));
        l0 r1 = this.mRecordFilterSessionWrapper;
        if (r1 == null) goto L6;
        r1.E();
        return;
    }

    public void seek(int r5) {
        Object r0 = this.mAudioPlayEditorLock;
        monitor-enter(r0);
        AudioPlayEditor r1 = this.mAudioPlayEditor;     // Catch: Throwable -> L9
        if (r1 == null) goto L7;
        r1.w(r5);     // Catch: Throwable -> L9
    L7:
        monitor-exit(r0);     // Catch: Throwable -> L9
        return;
    L9:
        th = move-exception;
        throw th;
    }

    public void setAspectRatio(AspectRatioType r2, int r3, int r4) {
        PreviewFilter r0 = this.mPreviewFilter;
        if (r0 == null) goto L5;
        r0.setAspectRatio(r2, r3, r4);
    L5:
        k0 r5 = this.mRecordFilterGroup;
        if (r5 == null) goto L9;
        r5.c0(r2);
        return;
    }

    public void setAspectRatioListener(com.ycloud.api.videorecord.c r2) {
        PreviewFilter r0 = this.mPreviewFilter;
        if (r0 == null) goto L6;
        r0.setAspectRatioListener(r2);
        return;
    }

    public void setAspectWithDynamicEffect(boolean r2) {
        PreviewFilter r0 = this.mPreviewFilter;
        if (r0 == null) goto L6;
        r0.setAspectWithDynamicEffect(r2);
        return;
    }

    public void setAudioFileVolume(int r3, float r4) {
        Object r0 = this.mAudioPlayEditorLock;
        monitor-enter(r0);
        AudioPlayEditor r1 = this.mAudioPlayEditor;     // Catch: Throwable -> L9
        if (r1 == null) goto L7;
        r1.z(r3, r4);     // Catch: Throwable -> L9
    L7:
        monitor-exit(r0);     // Catch: Throwable -> L9
        return;
    L9:
        th = move-exception;
        throw th;
    }

    public void setAudioPlaySpeed(float r3) {
        Object r0 = this.mAudioPlayEditorLock;
        monitor-enter(r0);
        AudioPlayEditor r1 = this.mAudioPlayEditor;     // Catch: Throwable -> L10
        if (r1 == null) goto L7;
        r1.y(r3);     // Catch: Throwable -> L10
    L7:
        this.mAudioPlaySpeed = r3;     // Catch: Throwable -> L10
        monitor-exit(r0);     // Catch: Throwable -> L10
        return;
    L10:
        th = move-exception;
        throw th;
    }

    public void setAudioRecordListener(com.ycloud.api.videorecord.a r2) {
        RecordConfig r0 = this.mRecordConfig;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.setAudioRecordListener(r2);
    }

    public int setBackgroundMusic(String r14, long r15, long r17, boolean r19, long r20) {
        Object r12 = this.mAudioPlayEditorLock;
        monitor-enter(r12);
        AudioPlayEditor r0 = this.mAudioPlayEditor;     // Catch: Throwable -> L10
        if (r0 == null) goto L7;
        r0.x(null);     // Catch: Throwable -> L10
        this.mAudioPlayEditor.n();     // Catch: Throwable -> L10
    L7:
        this.mBackgroundMusicID = addAudioFileToPlay(r14, r15, r17, r19, r20, false);     // Catch: Throwable -> L10
        this.mAudioPlayEditor.x(this.mAudioPlayEditorListener);     // Catch: Throwable -> L10
        int r1 = this.mBackgroundMusicID;     // Catch: Throwable -> L10
        monitor-exit(r12);     // Catch: Throwable -> L10
        return r1;
    L10:
        th = move-exception;
        throw th;
    }

    public void setBitRate(final int r4) {
        if (this.mVideoFilterContext == null) goto L6;
        final WeakReference r0 = new WeakReference(this.mVideoFilterContext);
        this.mVideoFilterContext.getGLManager().post(new AnonymousClass22(this, r0, r4));
        return;
    }

    public void setBitRateModel(final int r4) {
        if (this.mVideoFilterContext == null) goto L6;
        final WeakReference r0 = new WeakReference(this.mVideoFilterContext);
        this.mVideoFilterContext.getGLManager().post(new AnonymousClass13(this, r0, r4));
        return;
    }

    public void setBlurBitmapCallBack(IBlurBitmapCallback r1) {
        this.mBlurBitmapCallback = r1;
    }

    public void setCameraEventCallback(j r2) {
        Object r0 = this.mCameraEventLock;
        monitor-enter(r0);
        this.mCameraEventCallback = r2;     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public void setCameraFacing(CameraDataUtils.CameraFacing r3) {
        if (b.g().d() != 1) goto L5;
        r3 = CameraDataUtils.CameraFacing.FacingBack;
    L5:
        b.g().r(r3);
    }

    public void setCaptureSize(int r2, int r3) {
        RecordConfig r0 = this.mRecordConfig;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.setCaptureWidth(r2);
        this.mRecordConfig.setCaptureHeight(r3);
    }

    public void setEnableAudioRecord(boolean r2) {
        RecordConfig r0 = this.mRecordConfig;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.setEnableAudioRecord(r2);
        if (r2 == true) goto L8;
    L10:
        boolean r3 = false;
    L11:
        AudioCaptureFilter r1 = this.mAudioCaptureFilter;
        if (r1 == null) goto L15;
        r1.enableAudioFrequencyCalculate(r3);
        return;
    L15:
        return;
    L8:
        if (this.mEnableAudioFrequencyCalculate == false) goto L10;
        r3 = true;
        goto L11
    }

    public void setEnableProfile(final boolean r4) {
        if (this.mVideoFilterContext == null) goto L6;
        final WeakReference r0 = new WeakReference(this.mVideoFilterContext);
        this.mVideoFilterContext.getGLManager().post(new AnonymousClass15(this, r0, r4));
        return;
    }

    public void setEncodeType(final int r4) {
        if (this.mVideoFilterContext == null) goto L6;
        final WeakReference r0 = new WeakReference(this.mVideoFilterContext);
        this.mVideoFilterContext.getGLManager().post(new AnonymousClass12(this, r0, r4));
        return;
    }

    public void setErrorListener(com.ycloud.api.videorecord.j r2) {
        RecordConfig r0 = this.mRecordConfig;
        if (r0 != null) goto L5;
        return;
    L5:
        this.mErrorListener = r2;
        r0.setErrorListener(new AnonymousClass17(this));
    }

    public void setExposureCompensation(int r6) {
        if (this.mCurrentCameraLinkID.get() == (-1)) goto L6;
        b.g().s(r6);
        return;
    }

    public void setFaceDetectionListener(final com.ycloud.facedetection.b r3) {
        MediaFilterContext r0 = this.mVideoFilterContext;
        if (r0 == null) goto L6;
        r0.getGLManager().post(new AnonymousClass26(this, r3));
        return;
    }

    public void setFaceDetectionPointInfoListener(com.ycloud.facedetection.c r2) {
        k0 r0 = this.mRecordFilterGroup;
        if (r0 == null) goto L6;
        r0.f0(r2);
        return;
    }

    public void setFlashMode(CameraDataUtils.FlashMode r6) {
        if (this.mCurrentCameraLinkID.get() == (-1)) goto L6;
        b.g().t(r6);
        return;
    }

    public void setFrameConsumer(FrameConsumer r2) {
        k0 r0 = this.mRecordFilterGroup;
        if (r0 == null) goto L5;
        r0.setFrameConsumer(r2);
    L5:
        FeedFrameFilter r1 = this.mFeedFrameFilter;
        if (r1 == null) goto L9;
        r1.setFrameConsumer(r2);
        return;
    }

    public void setFrameRate(final int r4) {
        if (this.mVideoFilterContext == null) goto L6;
        final WeakReference r0 = new WeakReference(this.mVideoFilterContext);
        this.mVideoFilterContext.getGLManager().post(new AnonymousClass23(this, r0, r4));
        return;
    }

    public void setGopSize(final int r4) {
        if (this.mVideoFilterContext == null) goto L6;
        final WeakReference r0 = new WeakReference(this.mVideoFilterContext);
        this.mVideoFilterContext.getGLManager().post(new AnonymousClass14(this, r0, r4));
        return;
    }

    @Override // com.ycloud.mediafilters.IMediaSession
    public void setInputAudioFormat(MediaFormat r1) {
    }

    @Override // com.ycloud.mediafilters.IMediaSession
    public void setInputVideoFormat(MediaFormat r1) {
    }

    public void setLocalVideoMirrorMode(int r5) {
        if (this.mEnableBroadcast == true) goto L5;
        return;
    L5:
        if (this.mRecordFilterGroup == null) goto L25;
        PreviewFilter r0 = this.mPreviewFilter;
        if (r0 != null) goto L10;
        return;
    L10:
        if (r5 == 0) goto L21;
        if (r5 != 1) goto L13;
        r0.setPreviewFlipX(true);
    L20:
        this.mFeedFrameFilter.setFlipX(false);
        return;
    L13:
        if (r5 != 2) goto L15;
        r0.setPreviewFlipX(false);
        goto L20
    L15:
        if (r5 != 3) goto L28;
        r0.setPreviewFlipX(true);
    L22:
        this.mFeedFrameFilter.setFlipX(true);
        return;
    L28:
        return;
    L21:
        r0.setPreviewFlipX(false);
        goto L22
    }

    public void setMediaInfoRequireListener(com.ycloud.api.videorecord.d r2) {
        k0 r0 = this.mRecordFilterGroup;
        if (r0 == null) goto L6;
        r0.N(r2);
        return;
    }

    public void setOfDeviceLevel(int r4) {
        c.l(TAG, "setOfDeviceLevel:" + r4);
        RecordConfig r0 = this.mRecordConfig;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.setOfDeviceLevel(r4);
    }

    public void setOriginalPreviewSnapshotListener(e r2) {
        k0 r0 = this.mRecordFilterGroup;
        if (r0 == null) goto L6;
        r0.i0(r2);
        return;
    }

    public void setOutputPath(String r4) {
        c.l(TAG, "[tracer] setOutputPath:" + r4);
        RecordConfig r0 = this.mRecordConfig;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.setOutputPath(r4);
        k0 r1 = this.mRecordFilterGroup;
        if (r1 == null) goto L9;
        r1.O(r4, "sdcard/filter.json");
        return;
    }

    public void setPreviewAspectFitSize(int r1, int r2) {
        PreviewFilter r3 = this.mPreviewFilter;
        if (r3 == null) goto L6;
        r3.setPreviewAspectMode(VideoModeUtils.VideoMode.AspectFit);
        return;
    }

    public void setPreviewAspectMode(VideoModeUtils.VideoMode r2) {
        PreviewFilter r0 = this.mPreviewFilter;
        if (r0 == null) goto L6;
        r0.setPreviewAspectMode(r2);
        return;
    }

    public void setPreviewCallbackListener(com.ycloud.api.videorecord.b r2) {
        MediaFilterContext r0 = this.mVideoFilterContext;
        if (r0 != null) goto L6;
        c.e(TAG, " setPreviewCallbackListener failed, mVideoFilterContext == null.");
        return;
    L6:
        com.ycloud.facedetection.a.m(r0.getAndroidContext()).G(r2);
    }

    public void setPreviewFlipX() {
        PreviewFilter r0 = this.mPreviewFilter;
        if (r0 == null) goto L6;
        r0.setPreviewFlipX(true);
        return;
    }

    public void setPreviewFramerate(int r1) {
        this.mPreviewFps = r1;
    }

    public void setPreviewListener(com.ycloud.api.videorecord.h r2) {
        RecordConfig r0 = this.mRecordConfig;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.setPreviewListener(r2);
    }

    public void setPreviewRectOffset(int r2, int r3) {
        PreviewFilter r0 = this.mPreviewFilter;
        if (r0 == null) goto L6;
        r0.setPreviewRectOffset(r2, r3);
        return;
    }

    public void setPreviewSnapshotListener(com.ycloud.api.videorecord.f r2) {
        PreviewFilter r0 = this.mPreviewFilter;
        if (r0 == null) goto L6;
        r0.setPreviewSnapshotListener(r2);
        return;
    }

    public void setRecordListener(i r4) {
        String r0 = TAG;
        StringBuilder r1 = new StringBuilder();
        r1.append("setRecordListener ");
        if (r4 != null) goto L5;
        String r2 = "null";
    L6:
        r1.append(r2);
        c.l(r0, r1.toString());
        this.mRecordListener = r4;
        RecordConfig r5 = this.mRecordConfig;
        if (r5 != null) goto L9;
        return;
    L9:
        r5.setRecordListener(new AnonymousClass25(this));
        return;
    L5:
        r2 = "";
        goto L6
    }

    public void setRecordSpeed(final float r4) {
        RecordConfig r0 = this.mRecordConfig;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.setRecordSpeed(r4);
        AudioFilterContext r1 = this.mAudioFilterContext;
        if (r1 == null) goto L8;
        r1.getAudioManager().post(new AnonymousClass11(this, r4));
    L8:
        c.l(TAG, "[ymrsdk] set record speed:" + r4);
    }

    public void setResolutionType(ResolutionType r2) {
        RecordConfig r0 = this.mRecordConfig;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.setResolutionType(r2);
    }

    public void setTakePictureConfig(TakePictureConfig r2) {
        b.g().v(r2);
        this.mTakePictureConfig = r2;
        if (r2 == null) goto L6;
        setTakePictureListener(r2.a);
        r2.a = null;
        return;
    }

    public void setTakePictureListener(com.ycloud.api.videorecord.g r1) {
        this.mTakePictureListener = r1;
    }

    public void setVideoEncodeConfig(final VideoEncoderConfig r3) {
        this.mVideoFilterContext.getGLManager().post(new AnonymousClass4(this, r3));
    }

    public void setVideoSize(final int r4, final int r5) {
        RecordConfig r0 = this.mRecordConfig;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.setVideoWidth(r4);
        this.mRecordConfig.setVideoHeight(r5);
        com.ycloud.a.c().i(r4 + "x" + r5);
        if (this.mVideoFilterContext == null) goto L9;
        final WeakReference r1 = new WeakReference(this.mVideoFilterContext);
        this.mVideoFilterContext.getGLManager().post(new AnonymousClass24(this, r1, r4, r5));
        return;
    }

    public void setVideoSurfaceView(VideoSurfaceView r2) {
        VideoSurfaceView r0 = this.mSurfaceView;
        if (r0 != null) goto L5;
    L7:
        this.mSurfaceView = r2;
        if (r2 != null) goto L10;
        return;
    L10:
        if (r2.getHolder() == null) goto L14;
        this.mSurfaceView.getHolder().addCallback(this);
        return;
    L14:
        return;
    L5:
        if (r0.getHolder() == null) goto L7;
        this.mSurfaceView.getHolder().removeCallback(this);
        goto L7
    }

    public void setYyVersion(String r2) {
        com.ycloud.a.c().j(r2);
    }

    public void setZoom(int r6) {
        if (this.mCurrentCameraLinkID.get() == (-1)) goto L6;
        b.g().w(r6);
        return;
    }

    public void startRecord() throws VideoRecordException {
        long r0 = System.currentTimeMillis();
        String r2 = TAG;
        c.l(r2, "[tracer] startRecord");
        if (this.mIsRecord.getAndSet(true) == false) goto L7;
        String r1 = "[tracer] startRecord, but it is record state, just return!!!";
    L5:
        c.l(r2, r1);
        return;
    L7:
        com.ycloud.a.C0705a r3 = new com.ycloud.a.C0705a(b.g().e().getValue(), (int) (this.mRecordFilterSessionWrapper.t() * 100.0f));
        r3.b(this.mRecordFilterSessionWrapper.u());
        r3.a(0);
        com.ycloud.a.c().a(r3);
        Object r4 = this.mRecordConfigLock;
        monitor-enter(r4);
    L64:
        th = move-exception;
        throw th;
    L10:
        if (this.mRecordConfig != null) goto L14;
        c.l(r2, "[tracer] startRecord, but mRecordConfig is null!!!");     // Catch: Throwable -> L64
        monitor-exit(r4);     // Catch: Throwable -> L64
        return;
    L14:
        com.ycloud.a.c().i(this.mRecordConfig.getVideoWidth() + "x" + this.mRecordConfig.getVideoHeight());     // Catch: Throwable -> L64
        monitor-exit(r4);     // Catch: Throwable -> L64
        this.mMediaFormatAdapterFilter.init();
        this.mMediaMuxerFilter.deInit();
        this.mMediaMuxerFilter.init();
        if (this.mStoreDataInMemory == false) goto L19;
        this.mVideoDataManagerFilter.deInit();
        this.mVideoDataManagerFilter.init();
        this.mAudioDataManagerFilter.deInit();
        this.mAudioDataManagerFilter.init();
    L19:
        this.mAVSyncFilter.startRecord();
        Object r5 = this.mRecordLock;
        monitor-enter(r5);
        final WeakReference r6 = new WeakReference(this.mVideoFilterContext);     // Catch: Throwable -> L61
        this.mVideoFilterContext.getGLManager().post(new AnonymousClass5(this, r6));     // Catch: Throwable -> L61
        this.mRecordLock.wait();     // Catch: InterruptedException -> L24 Throwable -> L61
    L26:
        monitor-exit(r5);     // Catch: Throwable -> L61
        c.l(TAG, "start record.video encoder start success");
        Object r7 = this.mRecordLock;
        monitor-enter(r7);
    L58:
        th = move-exception;
        throw th;
    L30:
        if (this.mAudioFilterContext != null) goto L33;
        monitor-exit(r7);     // Catch: Throwable -> L58
        return;
    L33:
        final WeakReference r8 = new WeakReference(this.mAudioFilterContext);     // Catch: Throwable -> L58
        this.mAudioFilterContext.getAudioManager().post(new AnonymousClass6(this, r8));     // Catch: Throwable -> L58
        this.mRecordLock.wait();     // Catch: InterruptedException -> L36 Throwable -> L58
    L38:
        r2 = TAG;     // Catch: Throwable -> L58
        c.l(r2, "start record.audio encoder start success");     // Catch: Throwable -> L58
        monitor-exit(r7);     // Catch: Throwable -> L58
        Object r9 = this.mAudioPlayEditorLock;
        monitor-enter(r9);
        AudioPlayEditor r10 = this.mAudioPlayEditor;     // Catch: Throwable -> L55
        if (r10 == null) goto L45;
        r10.A();     // Catch: Throwable -> L55
    L45:
        monitor-exit(r9);     // Catch: Throwable -> L55
        if (this.mBackgroundMusicID != (-1)) goto L49;
        this.mAudioCaptureFilter.setEncodeEnable(true);
        this.mCameraCaptureFilter.setEncodeEnable(true);
    L49:
        RecordConfig r11 = this.mVideoFilterContext.getRecordConfig();
        if (r11 != null) goto L52;
    L54:
        r1 = "startRecord time:" + (System.currentTimeMillis() - r0);
        goto L5
    L52:
        if (r11.getRecordListener() == null) goto L54;
        r11.getRecordListener().onStart(true);
    L55:
        th = move-exception;
        throw th;
    L36:
        e = move-exception;
        c.e(TAG, "audio startRecord InterruptedException");     // Catch: Throwable -> L58
        e.printStackTrace();     // Catch: Throwable -> L58
        goto L38
    L24:
        e = move-exception;
        c.e(TAG, "video startRecord InterruptedException");     // Catch: Throwable -> L61
        e.printStackTrace();     // Catch: Throwable -> L61
    L61:
        th = move-exception;
        throw th;
    }

    public void stopRecord() {
        long r0 = System.currentTimeMillis();
        String r2 = TAG;
        c.l(r2, "[tracer] stopRecord");
        if (this.mIsRecord.get() == true) goto L7;
        String r1 = "[tracer] stopRecord, but it is not recording state, just return";
    L5:
        c.l(r2, r1);
        return;
    L7:
        this.mIsStoppingRecord.set(true);
        AtomicBoolean r3 = this.mIsStoppingRecord;
        monitor-enter(r3);
    L39:
        th = move-exception;
        throw th;
    L10:
        if (this.mAudioCaptureFilter == null) goto L13;
        c.l(r2, "stop audio capture");     // Catch: Throwable -> L39
        this.mAudioCaptureFilter.setEncodeEnable(false);     // Catch: Throwable -> L39
    L13:
        if (this.mCameraCaptureFilter == null) goto L15;
        c.l(r2, "stop video capture");     // Catch: Throwable -> L39
        this.mCameraCaptureFilter.setEncodeEnable(false);     // Catch: Throwable -> L39
    L15:
        monitor-exit(r3);     // Catch: Throwable -> L39
        Object r4 = this.mRecordLock;
        monitor-enter(r4);
        this.mVideoFilterContext.getGLManager().post(new AnonymousClass9(this));     // Catch: Throwable -> L36
        this.mRecordLock.wait();     // Catch: InterruptedException -> L21 Throwable -> L36
    L23:
        monitor-exit(r4);     // Catch: Throwable -> L36
        Object r5 = this.mRecordLock;
        monitor-enter(r5);
        this.mAudioFilterContext.getAudioManager().post(new AnonymousClass10(this));     // Catch: Throwable -> L33
        this.mRecordLock.wait();     // Catch: InterruptedException -> L29 Throwable -> L33
    L31:
        monitor-exit(r5);     // Catch: Throwable -> L33
        this.mMediaMuxerFilter.deInit();
        this.mIsStoppingRecord.set(false);
        this.mIsRecord.set(false);
        r2 = TAG;
        r1 = "stopRecord time:" + (System.currentTimeMillis() - r0);
        goto L5
    L29:
        e = move-exception;
        c.e(TAG, "video mAudioStopRecordLock ," + e.getMessage());     // Catch: Throwable -> L33
        e.printStackTrace();     // Catch: Throwable -> L33
    L33:
        th = move-exception;
        throw th;
    L21:
        e = move-exception;
        c.e(TAG, "video mVideoStopRecordLock ," + e.getMessage());     // Catch: Throwable -> L36
        e.printStackTrace();     // Catch: Throwable -> L36
    L36:
        th = move-exception;
        throw th;
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder r3, int r4, int r5, int r6) {
        c.l(TAG, "[tracer] surfaceChanged width " + r5 + " height " + r6 + " holder " + r3 + " surface " + r3.getSurface());
        final com.ycloud.toolbox.gles.model.a r7 = com.ycloud.toolbox.gles.core.b.d(r5, r6, r3);
        MediaFilterContext r8 = this.mVideoFilterContext;
        if (r8 == null) goto L5;
        r8.getGLManager().post(new AnonymousClass27(this, r7));
    L5:
        this.mFocusAndMeteringDeal.surfaceChanged(r5, r6);
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder r4) {
        c.l(TAG, "[tracer] surfaceCreated holder " + r4);
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder r4) {
        PreviewFilter r5 = this.mPreviewFilter;
        if (r5 == null) goto L5;
        r5.setSurfaceValid(false);
    L5:
        c.l(TAG, "[tracer] surfaceDestroyed mVideoFilterContext " + this.mVideoFilterContext + " mPreviewFilter = " + this.mPreviewFilter);
        if (this.mVideoFilterContext == null) goto L18;
        final com.ycloud.common.c r6 = new com.ycloud.common.c();
        if (this.mVideoFilterContext.getGLManager().post(new AnonymousClass28(this, r6)) == true) goto L16;
        return;
    L16:
        r6.a(6);     // Catch: InterruptedException -> L12
    L14:
        c.l(TAG, "surfaceDestroyed : blockUntilDelivered done");
        return;
    L12:
        e = move-exception;
        e.printStackTrace();
        c.e(TAG, "surfaceDestroyed : blockUntilDelivered error : " + e.getMessage());
        goto L14
    }

    public void switchCamera() {
        c.j(this, "[camera] [trace] switchCamera, current camera facing:" + b.g().e());
        com.ycloud.toolbox.statistics.b.b().d(3, System.currentTimeMillis());
        Object r0 = this.mRecordConfigLock;
        monitor-enter(r0);
    L11:
        th = move-exception;
        throw th;
    L5:
        if (this.mRelease.get() == false) goto L7;
    L9:
        monitor-exit(r0);     // Catch: Throwable -> L11
        return;
    L7:
        if (this.mRecordConfig == null) goto L9;
        com.ycloud.facedetection.a.m(this.mContext).w();     // Catch: Throwable -> L11
        b.g().A(getCameraConfig(), this.mTakePictureConfig);     // Catch: Throwable -> L11
        goto L9
    }

    public void syncFinalPreviewRect(int r2, int r3) {
        PreviewFilter r0 = this.mPreviewFilter;
        if (r0 == null) goto L6;
        r0.syncFinalPreviewRect(r2, r3);
        return;
    }

    public void takeOriginalPreviewSnapshot(String r8, int r9, int r10, int r11, int r12, boolean r13) {
        k0 r0 = this.mRecordFilterGroup;
        if (r0 == null) goto L6;
        r0.j0(r8, r9, r10, r11, r12, r13);
        return;
    }

    public void takePicture(TakePictureParam r3) {
        com.ycloud.api.videorecord.g r0 = new AnonymousClass38(this);
        b.g().u(r0);
        if (this.mRecoverReviewed == false) goto L6;
        this.mRecoverReviewed = false;
        b.g().B(r3);
        return;
    }

    public void takePreviewSnapshot(final String r12, final int r13, final int r14, final int r15, final int r16, final boolean r17) {
        MediaFilterContext r0 = this.mVideoFilterContext;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.getGLManager() == null) goto L10;
        this.mVideoFilterContext.getGLManager().post(new AnonymousClass39(this, r12, r13, r14, r15, r16, r17));
        return;
    }
}
