package com.yy.videoplayer.decoder;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.NonNull;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import com.yy.base.taskexecutor.hook.f;
import com.yy.videoplayer.VideoPlayer;
import com.yy.videoplayer.utils.n;
import com.yy.videoplayer.view.e;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes10.dex */
public class StateMonitor implements Runnable {
    private static final byte[] SYNC_FLAG = null;
    private static StateMonitor mInstance;
    public static boolean mOnlyDeconded;
    public String mCurrentDecoderType;
    public int mCurrentFps;
    public int mCurrentHeight;
    public int mCurrentWidth;
    private StateMonitorHandler mHandler;
    private HashMap<Long, PlayerState> mPlayerStateMap;
    private AtomicBoolean mReady;
    public AtomicBoolean sConcurrentCheckSession;

    /* JADX INFO: renamed from: com.yy.videoplayer.decoder.StateMonitor$11, reason: invalid class name */
    static /* synthetic */ class AnonymousClass11 {
        static final /* synthetic */ int[] $SwitchMap$com$yy$videoplayer$decoder$VideoConstant$ViewType = null;

        static {
            int[] r0 = new int[VideoConstant.ViewType.values().length];
            $SwitchMap$com$yy$videoplayer$decoder$VideoConstant$ViewType = r0;
            r0[VideoConstant.ViewType.SURFACE_VIDEO_VIEW.ordinal()] = 1;     // Catch: NoSuchFieldError -> L14
        L26:
            $SwitchMap$com$yy$videoplayer$decoder$VideoConstant$ViewType[VideoConstant.ViewType.NO_GL_VIDEO_VIEW.ordinal()] = 2;     // Catch: NoSuchFieldError -> L15
        L32:
            $SwitchMap$com$yy$videoplayer$decoder$VideoConstant$ViewType[VideoConstant.ViewType.NO_GL_VIDEO_VIEW_MULTIVIDEO.ordinal()] = 3;     // Catch: NoSuchFieldError -> L16
        L42:
            $SwitchMap$com$yy$videoplayer$decoder$VideoConstant$ViewType[VideoConstant.ViewType.CUSTOM_GL_VIDEO_VIEW_LOW.ordinal()] = 4;     // Catch: NoSuchFieldError -> L17
        L28:
            $SwitchMap$com$yy$videoplayer$decoder$VideoConstant$ViewType[VideoConstant.ViewType.CUSTOM_GL_VIDEO_VIEW_LOW_MULTIVIDEO.ordinal()] = 5;     // Catch: NoSuchFieldError -> L18
        L34:
            $SwitchMap$com$yy$videoplayer$decoder$VideoConstant$ViewType[VideoConstant.ViewType.CUSTOM_GL_VIDEO_VIEW_HIGH.ordinal()] = 6;     // Catch: NoSuchFieldError -> L19
        L36:
            $SwitchMap$com$yy$videoplayer$decoder$VideoConstant$ViewType[VideoConstant.ViewType.CUSTOM_GL_VIDEO_VIEW_HIGH_MULTIVIDEO.ordinal()] = 7;     // Catch: NoSuchFieldError -> L20
        L38:
            $SwitchMap$com$yy$videoplayer$decoder$VideoConstant$ViewType[VideoConstant.ViewType.GL_VIDEO_VIEW.ordinal()] = 8;     // Catch: NoSuchFieldError -> L21
        L24:
            $SwitchMap$com$yy$videoplayer$decoder$VideoConstant$ViewType[VideoConstant.ViewType.GL_VIDEO_VIEW_MULTIVIDEO.ordinal()] = 9;     // Catch: NoSuchFieldError -> L22
        L30:
            $SwitchMap$com$yy$videoplayer$decoder$VideoConstant$ViewType[VideoConstant.ViewType.GL_VIDEO_VIEW_GLSURFACE.ordinal()] = 10;     // Catch: NoSuchFieldError -> L23
            return;
        }
    }

    private class BitRateInfo {
        String mBitRate;
        long mStreamId;
        final /* synthetic */ StateMonitor this$0;

        private BitRateInfo(StateMonitor r1) {
            this.this$0 = r1;
        }

        /* synthetic */ BitRateInfo(StateMonitor r1, AnonymousClass1 r2) {
            this(r1);
        }
    }

    private class BlueRayInfo {
        int mIsBlueRay;
        long mStreamId;
        final /* synthetic */ StateMonitor this$0;

        private BlueRayInfo(StateMonitor r1) {
            this.this$0 = r1;
        }

        /* synthetic */ BlueRayInfo(StateMonitor r1, AnonymousClass1 r2) {
            this(r1);
        }
    }

    private class DecodeDelayFrameInfo {
        int mCount;
        long mStreamId;
        final /* synthetic */ StateMonitor this$0;

        private DecodeDelayFrameInfo(StateMonitor r1) {
            this.this$0 = r1;
        }

        /* synthetic */ DecodeDelayFrameInfo(StateMonitor r1, AnonymousClass1 r2) {
            this(r1);
        }
    }

    private class DecodeLatencyInfo {
        int latency;
        long mStreamId;
        final /* synthetic */ StateMonitor this$0;

        private DecodeLatencyInfo(StateMonitor r1) {
            this.this$0 = r1;
        }

        /* synthetic */ DecodeLatencyInfo(StateMonitor r1, AnonymousClass1 r2) {
            this(r1);
        }
    }

    private class DecoderFormatDes {
        String mDecoderFormatDes;
        long mStreamId;
        final /* synthetic */ StateMonitor this$0;

        private DecoderFormatDes(StateMonitor r1) {
            this.this$0 = r1;
        }

        /* synthetic */ DecoderFormatDes(StateMonitor r1, AnonymousClass1 r2) {
            this(r1);
        }
    }

    private class DecoderState {
        private int bitDepth;
        private long mBitrate;
        private long mCreateDecoderTime;
        private long mException;
        private long mFirstDecodeOutTime;
        private List<frameRateInfo> mFrameIList;
        private List<frameRateInfo> mFrameOList;
        private long mHeight;
        private long mInputFrameTimestamp;
        private long mLevel;
        private String mName;
        private long mOutputFrameTimestamp;
        private long mProfile;
        private long mStreamId;
        private long mTotalI;
        private long mTotalO;
        private int mType;
        private int mViewState;
        private long mWidth;
        private int renderRendType;
        final /* synthetic */ StateMonitor this$0;

        private DecoderState(StateMonitor r2) {
            this.this$0 = r2;
            this.mFrameIList = new ArrayList(60);
            this.mFrameOList = new ArrayList(60);
        }

        /* synthetic */ DecoderState(StateMonitor r1, AnonymousClass1 r2) {
            this(r1);
        }

        static /* synthetic */ long access$1200(DecoderState r2) {
            return r2.mWidth;
        }

        static /* synthetic */ long access$1202(DecoderState r0, long r1) {
            r0.mWidth = r1;
            return r1;
        }

        static /* synthetic */ long access$1300(DecoderState r2) {
            return r2.mHeight;
        }

        static /* synthetic */ long access$1302(DecoderState r0, long r1) {
            r0.mHeight = r1;
            return r1;
        }

        static /* synthetic */ long access$1602(DecoderState r0, long r1) {
            r0.mBitrate = r1;
            return r1;
        }

        static /* synthetic */ long access$2000(DecoderState r2) {
            return r2.mCreateDecoderTime;
        }

        static /* synthetic */ long access$2002(DecoderState r0, long r1) {
            r0.mCreateDecoderTime = r1;
            return r1;
        }

        static /* synthetic */ List access$2600(DecoderState r0) {
            return r0.mFrameOList;
        }

        static /* synthetic */ long access$2700(DecoderState r2) {
            return r2.mOutputFrameTimestamp;
        }

        static /* synthetic */ long access$2702(DecoderState r0, long r1) {
            r0.mOutputFrameTimestamp = r1;
            return r1;
        }

        static /* synthetic */ int access$2900(DecoderState r0) {
            return r0.mViewState;
        }

        static /* synthetic */ int access$2902(DecoderState r0, int r1) {
            r0.mViewState = r1;
            return r1;
        }

        static /* synthetic */ String access$3100(DecoderState r0) {
            return r0.mName;
        }

        static /* synthetic */ String access$3102(DecoderState r0, String r1) {
            r0.mName = r1;
            return r1;
        }

        static /* synthetic */ List access$3400(DecoderState r0) {
            return r0.mFrameIList;
        }

        static /* synthetic */ long access$3500(DecoderState r2) {
            return r2.mInputFrameTimestamp;
        }

        static /* synthetic */ long access$3502(DecoderState r0, long r1) {
            r0.mInputFrameTimestamp = r1;
            return r1;
        }

        static /* synthetic */ long access$3700(DecoderState r2) {
            return r2.mStreamId;
        }

        static /* synthetic */ long access$3702(DecoderState r0, long r1) {
            r0.mStreamId = r1;
            return r1;
        }

        static /* synthetic */ int access$3800(DecoderState r0) {
            return r0.mType;
        }

        static /* synthetic */ int access$3802(DecoderState r0, int r1) {
            r0.mType = r1;
            return r1;
        }

        static /* synthetic */ int access$3900(DecoderState r0) {
            return r0.bitDepth;
        }

        static /* synthetic */ int access$3902(DecoderState r0, int r1) {
            r0.bitDepth = r1;
            return r1;
        }

        static /* synthetic */ int access$4000(DecoderState r0) {
            return r0.renderRendType;
        }

        static /* synthetic */ int access$4002(DecoderState r0, int r1) {
            r0.renderRendType = r1;
            return r1;
        }
    }

    public interface DecoderType {
    }

    private class FramePtsInfo {
        long mStreamId;
        long pts;
        final /* synthetic */ StateMonitor this$0;

        private FramePtsInfo(StateMonitor r1) {
            this.this$0 = r1;
        }

        /* synthetic */ FramePtsInfo(StateMonitor r1, AnonymousClass1 r2) {
            this(r1);
        }
    }

    private class HardRenderType {
        int mHardRenderType;
        long mStreamId;
        final /* synthetic */ StateMonitor this$0;

        private HardRenderType(StateMonitor r1) {
            this.this$0 = r1;
        }
    }

    private class LostFrameRender {
        private int mCount;
        private long mStreamID;
        final /* synthetic */ StateMonitor this$0;

        private LostFrameRender(StateMonitor r1, long r2, int r4) {
            this.this$0 = r1;
            this.mStreamID = r2;
            this.mCount = r4;
        }

        /* synthetic */ LostFrameRender(StateMonitor r1, long r2, int r4, AnonymousClass1 r5) {
            this(r1, r2, r4);
        }

        static /* synthetic */ long access$8300(LostFrameRender r2) {
            return r2.mStreamID;
        }

        static /* synthetic */ int access$8400(LostFrameRender r0) {
            return r0.mCount;
        }
    }

    private class LostRenderInfo {
        float mFrameRate;
        long mStreamId;
        final /* synthetic */ StateMonitor this$0;

        private LostRenderInfo(StateMonitor r1) {
            this.this$0 = r1;
        }

        /* synthetic */ LostRenderInfo(StateMonitor r1, AnonymousClass1 r2) {
            this(r1);
        }
    }

    private class MutiVideoPositionInfo {
        e backgroundPosition;
        final /* synthetic */ StateMonitor this$0;
        e[] videoPositions;

        private MutiVideoPositionInfo(StateMonitor r1) {
            this.this$0 = r1;
        }

        /* synthetic */ MutiVideoPositionInfo(StateMonitor r1, AnonymousClass1 r2) {
            this(r1);
        }
    }

    private class PlayerState {
        private DecoderState mDecoderState;
        private long mFirstFrameArrivedTime;
        private long mFirstFrameRendedTime;
        private boolean mFirstFrameRendered;
        private int mFormat;
        private int mFps;
        private boolean mFristFrameArrived;
        private long mGroupId;
        private int mHardDecoder;
        private long mMicPos;
        private RenderState mRenderState;
        private long mStreamID;
        private ViewState mViewState;
        final /* synthetic */ StateMonitor this$0;

        private PlayerState(StateMonitor r1, long r2) {
            this.this$0 = r1;
            this.mStreamID = r2;
        }

        /* synthetic */ PlayerState(StateMonitor r1, long r2, AnonymousClass1 r4) {
            this(r1, r2);
        }

        static /* synthetic */ DecoderState access$1000(PlayerState r0) {
            return r0.mDecoderState;
        }

        static /* synthetic */ DecoderState access$1002(PlayerState r0, DecoderState r1) {
            r0.mDecoderState = r1;
            return r1;
        }

        static /* synthetic */ long access$1700(PlayerState r2) {
            return r2.mFirstFrameRendedTime;
        }

        static /* synthetic */ long access$1702(PlayerState r0, long r1) {
            r0.mFirstFrameRendedTime = r1;
            return r1;
        }

        static /* synthetic */ boolean access$1802(PlayerState r0, boolean r1) {
            r0.mFirstFrameRendered = r1;
            return r1;
        }

        static /* synthetic */ long access$1900(PlayerState r2) {
            return r2.mFirstFrameArrivedTime;
        }

        static /* synthetic */ long access$1902(PlayerState r0, long r1) {
            r0.mFirstFrameArrivedTime = r1;
            return r1;
        }

        static /* synthetic */ boolean access$2100(PlayerState r0) {
            return r0.mFristFrameArrived;
        }

        static /* synthetic */ boolean access$2102(PlayerState r0, boolean r1) {
            r0.mFristFrameArrived = r1;
            return r1;
        }

        static /* synthetic */ RenderState access$3200(PlayerState r0) {
            return r0.mRenderState;
        }

        static /* synthetic */ RenderState access$3202(PlayerState r0, RenderState r1) {
            r0.mRenderState = r1;
            return r1;
        }

        static /* synthetic */ ViewState access$4200(PlayerState r0) {
            return r0.mViewState;
        }

        static /* synthetic */ ViewState access$4202(PlayerState r0, ViewState r1) {
            r0.mViewState = r1;
            return r1;
        }

        static /* synthetic */ long access$5600(PlayerState r2) {
            return r2.mStreamID;
        }

        static /* synthetic */ long access$5602(PlayerState r0, long r1) {
            r0.mStreamID = r1;
            return r1;
        }

        static /* synthetic */ long access$5700(PlayerState r2) {
            return r2.mGroupId;
        }

        static /* synthetic */ long access$5702(PlayerState r0, long r1) {
            r0.mGroupId = r1;
            return r1;
        }

        static /* synthetic */ long access$5800(PlayerState r2) {
            return r2.mMicPos;
        }

        static /* synthetic */ long access$5802(PlayerState r0, long r1) {
            r0.mMicPos = r1;
            return r1;
        }

        static /* synthetic */ int access$5900(PlayerState r0) {
            return r0.mFps;
        }

        static /* synthetic */ int access$5902(PlayerState r0, int r1) {
            r0.mFps = r1;
            return r1;
        }

        static /* synthetic */ int access$6000(PlayerState r0) {
            return r0.mFormat;
        }

        static /* synthetic */ int access$6002(PlayerState r0, int r1) {
            r0.mFormat = r1;
            return r1;
        }

        static /* synthetic */ int access$6100(PlayerState r0) {
            return r0.mHardDecoder;
        }

        static /* synthetic */ int access$6102(PlayerState r0, int r1) {
            r0.mHardDecoder = r1;
            return r1;
        }
    }

    private class RenderState {
        private long mException;
        private List<Integer> mFrameRateList;
        private List<Integer> mMissFrameList;
        private String mName;
        private long mStreamId;
        private long mTotalI;
        private long mTotalO;
        private int mType;
        final /* synthetic */ StateMonitor this$0;

        private RenderState(StateMonitor r2) {
            this.this$0 = r2;
            this.mFrameRateList = new ArrayList(20);
        }

        /* synthetic */ RenderState(StateMonitor r1, AnonymousClass1 r2) {
            this(r1);
        }

        static /* synthetic */ List access$3300(RenderState r0) {
            return r0.mFrameRateList;
        }

        static /* synthetic */ String access$4400(RenderState r0) {
            return r0.mName;
        }

        static /* synthetic */ String access$4402(RenderState r0, String r1) {
            r0.mName = r1;
            return r1;
        }

        static /* synthetic */ int access$4500(RenderState r0) {
            return r0.mType;
        }

        static /* synthetic */ int access$4502(RenderState r0, int r1) {
            r0.mType = r1;
            return r1;
        }

        static /* synthetic */ long access$4600(RenderState r2) {
            return r2.mStreamId;
        }

        static /* synthetic */ long access$4602(RenderState r0, long r1) {
            r0.mStreamId = r1;
            return r1;
        }
    }

    private class RenderTimeInfo {
        String mRenderMaxTime;
        String mRenderTime;
        long mStreamId;
        final /* synthetic */ StateMonitor this$0;

        private RenderTimeInfo(StateMonitor r1) {
            this.this$0 = r1;
        }
    }

    private static class StateMonitorHandler extends Handler {
        private WeakReference<StateMonitor> mWeakWay;

        private StateMonitorHandler(StateMonitor r2) {
            this.mWeakWay = new WeakReference(r2);
        }

        /* synthetic */ StateMonitorHandler(StateMonitor r1, AnonymousClass1 r2) {
            this(r1);
        }

        @Override // android.os.Handler
        public void handleMessage(Message r9) {
            int r0 = r9.what;
            if (r0 != 0) goto L8;
            Looper r10 = Looper.myLooper();
            if (r10 == null) goto L72;
            r10.quit();
            removeCallbacksAndMessages(null);
            return;
        L72:
            return;
        L8:
            StateMonitor r2 = this.mWeakWay.get();
            if (r2 != null) goto L12;
            n.p(this, "[Stat    ]", "handleMessage: stateManager is null");
            return;
        L12:
            switch(r0) {
                case 1: goto L68;
                case 2: goto L67;
                case 3: goto L64;
                case 4: goto L63;
                case 5: goto L60;
                case 6: goto L59;
                case 7: goto L58;
                case 8: goto L57;
                case 9: goto L54;
                case 10: goto L53;
                case 11: goto L50;
                case 12: goto L49;
                case 13: goto L46;
                case 14: goto L43;
                case 15: goto L40;
                case 16: goto L37;
                case 17: goto L34;
                case 18: goto L31;
                case 19: goto L30;
                case 20: goto L113;
                case 21: goto L113;
                case 22: goto L29;
                case 23: goto L113;
                case 24: goto L26;
                case 25: goto L23;
                case 26: goto L20;
                case 27: goto L17;
                case 28: goto L16;
                case 29: goto L15;
                case 30: goto L14;
                default: goto L113;
            };
        L14:
            StateMonitor.access$8600(r2, r9);
            return;
        L15:
            StateMonitor.access$6400(r2, (FramePtsInfo) r9.obj);
            return;
        L16:
            StateMonitor.access$700(r2, (StreamTimeInfo) r9.obj);
            return;
        L17:
            DecodeLatencyInfo r11 = (DecodeLatencyInfo) r9.obj;
            if (r11 == null) goto L76;
            StateMonitor.access$2800(r2, r11.mStreamId, r11.latency);
            return;
        L76:
            return;
        L20:
            ViewStateInfo r12 = (ViewStateInfo) r9.obj;
            if (r12 == null) goto L78;
            StateMonitor.access$7800(r2, r12.mStreamId, r12.viewState);
            return;
        L78:
            return;
        L23:
            VideoPlayerBitRateInfo r13 = (VideoPlayerBitRateInfo) r9.obj;
            if (r13 == null) goto L80;
            StateMonitor.access$8000(r2, r13.mStreamId, r13.mBitRate);
            return;
        L80:
            return;
        L26:
            frameRateInfo r14 = (frameRateInfo) r9.obj;
            if (r14 == null) goto L82;
        L56:
            StateMonitor.access$7300(r2, r14);
            return;
        L82:
            return;
        L29:
            StateMonitor.access$1400(r2, (BitRateInfo) r9.obj);
            return;
        L30:
            LostFrameRender r15 = (LostFrameRender) r9.obj;
            StateMonitor.access$8500(r2, LostFrameRender.access$8300(r15), LostFrameRender.access$8400(r15));
            return;
        L31:
            MutiVideoPositionInfo r16 = (MutiVideoPositionInfo) r9.obj;
            if (r16 == null) goto L85;
            StateMonitor.access$8200(r2, r16.videoPositions, r16.backgroundPosition);
            return;
        L85:
            return;
        L34:
            MutiVideoPositionInfo r17 = (MutiVideoPositionInfo) r9.obj;
            if (r17 == null) goto L87;
            StateMonitor.access$8100(r2, r17.videoPositions, r17.backgroundPosition);
            return;
        L87:
            return;
        L37:
            long r1 = ((Long) r9.obj).longValue();
            if (r1 == 0) goto L89;
            StateMonitor.access$7900(r2, r1);
            return;
        L89:
            return;
        L40:
            FramePtsInfo r18 = (FramePtsInfo) r9.obj;
            if (r18 == null) goto L91;
            StateMonitor.access$7700(r2, r18.mStreamId, r18.pts);
            return;
        L91:
            return;
        L43:
            resolutionInfo r19 = (resolutionInfo) r9.obj;
            if (r19 == null) goto L93;
            StateMonitor.access$1100(r2, r19);
            return;
        L93:
            return;
        L46:
            frameRateInfo r20 = (frameRateInfo) r9.obj;
            if (r20 == null) goto L95;
            StateMonitor.access$7600(r2, r20);
            return;
        L95:
            return;
        L49:
            StateMonitor.access$7500(r2, ((Long) r9.obj).longValue());
            return;
        L50:
            frameRateInfo r21 = (frameRateInfo) r9.obj;
            if (r21 == null) goto L98;
            StateMonitor.access$3000(r2, r21.mStreamId, r21.mFrameRate);
            return;
        L98:
            return;
        L53:
            StateMonitor.access$7400(r2, (StreamTimeInfo) r9.obj);
            return;
        L54:
            r14 = (frameRateInfo) r9.obj;
            if (r14 != null) goto L56;
            return;
        L57:
            StateMonitor.access$7200(r2, ((Long) r9.obj).longValue());
            return;
        L58:
            StateMonitor.access$7100(r2, (streamInfo) r9.obj);
            return;
        L59:
            StateMonitor.access$7000(r2, ((Long) r9.obj).longValue());
            return;
        L60:
            ViewState r22 = (ViewState) r9.obj;
            if (r22 == null) goto L106;
            StateMonitor.access$6900(r2, ViewState.access$5000(r22), ViewState.access$5100(r22), ViewState.access$4900(r22), ViewState.access$4800(r22));
            return;
        L106:
            return;
        L63:
            StateMonitor.access$6800(r2, ((Long) r9.obj).longValue());
            return;
        L64:
            RenderState r23 = (RenderState) r9.obj;
            if (r23 == null) goto L109;
            StateMonitor.access$6700(r2, RenderState.access$4600(r23), RenderState.access$4500(r23), RenderState.access$4400(r23));
            return;
        L109:
            return;
        L67:
            StateMonitor.access$6600(r2, ((Long) r9.obj).longValue());
            return;
        L68:
            DecoderState r24 = (DecoderState) r9.obj;
            if (r24 == null) goto L112;
            StateMonitor.access$4100(r2, r24);
            return;
        L112:
            return;
        }
    }

    private class StreamTimeInfo {
        private long mStreamId;
        private long mTimeStamp;
        final /* synthetic */ StateMonitor this$0;

        public StreamTimeInfo(StateMonitor r1, long r2, long r4) {
            this.this$0 = r1;
            this.mStreamId = r2;
            this.mTimeStamp = r4;
        }

        static /* synthetic */ long access$800(StreamTimeInfo r2) {
            return r2.mStreamId;
        }

        static /* synthetic */ long access$900(StreamTimeInfo r2) {
            return r2.mTimeStamp;
        }
    }

    private class VideoPlayerBitRateInfo {
        int mBitRate;
        long mStreamId;
        final /* synthetic */ StateMonitor this$0;

        private VideoPlayerBitRateInfo(StateMonitor r1) {
            this.this$0 = r1;
        }

        /* synthetic */ VideoPlayerBitRateInfo(StateMonitor r1, AnonymousClass1 r2) {
            this(r1);
        }
    }

    private class ViewState {
        private String mName;
        private long mStreamId;
        private VideoConstant.ViewType mType;
        private int mVideoIndex;
        final /* synthetic */ StateMonitor this$0;

        private ViewState(StateMonitor r1) {
            this.this$0 = r1;
        }

        /* synthetic */ ViewState(StateMonitor r1, AnonymousClass1 r2) {
            this(r1);
        }

        static /* synthetic */ String access$4800(ViewState r0) {
            return r0.mName;
        }

        static /* synthetic */ String access$4802(ViewState r0, String r1) {
            r0.mName = r1;
            return r1;
        }

        static /* synthetic */ VideoConstant.ViewType access$4900(ViewState r0) {
            return r0.mType;
        }

        static /* synthetic */ VideoConstant.ViewType access$4902(ViewState r0, VideoConstant.ViewType r1) {
            r0.mType = r1;
            return r1;
        }

        static /* synthetic */ long access$5000(ViewState r2) {
            return r2.mStreamId;
        }

        static /* synthetic */ long access$5002(ViewState r0, long r1) {
            r0.mStreamId = r1;
            return r1;
        }

        static /* synthetic */ int access$5100(ViewState r0) {
            return r0.mVideoIndex;
        }

        static /* synthetic */ int access$5102(ViewState r0, int r1) {
            r0.mVideoIndex = r1;
            return r1;
        }
    }

    private class ViewStateInfo {
        long mStreamId;
        final /* synthetic */ StateMonitor this$0;
        int viewState;

        private ViewStateInfo(StateMonitor r1) {
            this.this$0 = r1;
        }

        /* synthetic */ ViewStateInfo(StateMonitor r1, AnonymousClass1 r2) {
            this(r1);
        }
    }

    private class bitDepthInfo {
        int mBitDepth;
        long mStreamId;
        final /* synthetic */ StateMonitor this$0;

        private bitDepthInfo(StateMonitor r1) {
            this.this$0 = r1;
        }
    }

    private class frameRateInfo {
        int mFrameRate;
        int mFrameRateDecoder;
        long mStreamId;
        final /* synthetic */ StateMonitor this$0;

        private frameRateInfo(StateMonitor r1) {
            this.this$0 = r1;
        }

        /* synthetic */ frameRateInfo(StateMonitor r1, AnonymousClass1 r2) {
            this(r1);
        }
    }

    private class resolutionInfo {
        int mHeight;
        long mStreamId;
        int mWidth;
        final /* synthetic */ StateMonitor this$0;

        private resolutionInfo(StateMonitor r1) {
            this.this$0 = r1;
        }

        /* synthetic */ resolutionInfo(StateMonitor r1, AnonymousClass1 r2) {
            this(r1);
        }
    }

    private class streamInfo {
        int bHardDecoder;
        int fps;
        long mGroupId;
        long mStreamId;
        int micPos;
        final /* synthetic */ StateMonitor this$0;
        int vType;

        private streamInfo(StateMonitor r1) {
            this.this$0 = r1;
        }

        /* synthetic */ streamInfo(StateMonitor r1, AnonymousClass1 r2) {
            this(r1);
        }
    }

    static {
        SYNC_FLAG = new byte[1];
    }

    public StateMonitor() {
        this.mReady = new AtomicBoolean(false);
        this.sConcurrentCheckSession = new AtomicBoolean(false);
        this.mCurrentFps = 0;
        this.mCurrentDecoderType = "";
        this.mCurrentWidth = 0;
        this.mCurrentHeight = 0;
        this.mPlayerStateMap = new HashMap();
        InitThread();
    }

    private void InitThread() {
        f r0 = new f(this, "\u200bcom.yy.videoplayer.decoder.StateMonitor", "com.yy.videoplayer.decoder.StateMonitor#InitThread");
        r0.setName(f.f("YYVideoLib-StateMonitor", "\u200bcom.yy.videoplayer.decoder.StateMonitor"));
        byte[] r1 = SYNC_FLAG;
        monitor-enter(r1);
        f.h(r0, "\u200bcom.yy.videoplayer.decoder.StateMonitor").start();     // Catch: Throwable -> L6
    L8:
        monitor-exit(r1);     // Catch: Throwable -> L11
        n.e(this, "[Stat    ]", "construct done.");
        return;
    L6:
        th = move-exception;
        n.c(this, "[Stat    ]", "init thread exception:" + th.getMessage());     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;
    }

    public static void NotifyBiteRateInfo(long r1, int r3) {
        instance().notifyBiteRateInfo(r1, r3 + "");
    }

    public static void NotifyBlueRayInfo(long r1, int r3) {
        instance().notifyBlueRayInfo(r1, r3);
    }

    public static void NotifyClearPts(long r1) {
        instance().notifyClearPts(r1);
    }

    public static void NotifyCreateDecoder(long r9, int r11, long r12, int r14, int r15) {
        if (r11 == 0) goto L14;
        if (r11 == 1) goto L13;
        if (r11 == 2) goto L12;
        if (r11 != 3) goto L8;
        String r4 = "DEC_TYPE_H265_SW_ITTIAM";
    L15:
        n.f(null, "[Decoder ]", "NotifyCreateDecoder type:%d bitDepth:%d renderRendType:%d", new Object[]{Integer.valueOf(r11), Integer.valueOf(r14), Integer.valueOf(r15)});
        instance().addDecoder(r9, r11, r4, r12, r14, r15);
        return;
    L8:
        if (r11 == 4) goto L10;
        r4 = GrsBaseInfo.CountryCodeSource.UNKNOWN;
        goto L15
    L10:
        r4 = "DEC_TYPE_VP8_SW_DECVP8";
        goto L15
    L12:
        r4 = "DEC_TYPE_H264_SW_FFMPEG";
        goto L15
    L13:
        r4 = "DEC_TYPE_H265_HW_OFFSCREEEN";
        goto L15
    L14:
        r4 = "DEC_TYPE_H264_HW_OFFSCREEEN";
        goto L15
    }

    public static void NotifyCreateRender(long r2, int r4) {
        if (r4 != 0) goto L4;
        String r0 = "MediaCodec-H264DecRender";
    L17:
        instance().addRender(r2, r4, r0);
        return;
    L4:
        if (r4 != 1) goto L6;
        r0 = "MediaCodec-H265DecRender";
        goto L17
    L6:
        if (r4 != 2) goto L8;
        r0 = "RenderFramebuffer";
        goto L17
    L8:
        if (r4 != 3) goto L10;
        r0 = "Canvas";
        goto L17
    L10:
        if (r4 == 4) goto L12;
        r0 = GrsBaseInfo.CountryCodeSource.UNKNOWN;
        goto L17
    L12:
        r0 = "YMFRender";
        goto L17
    }

    public static void NotifyDecodeException(String r1) {
        com.yy.videoplayer.stat.f.a().e(r1);
    }

    public static void NotifyDecodeTime(long r1, long r3) {
        instance().notifyDecodeTime(r1, r3);
    }

    public static void NotifyDecoderFrameRate(long r1, int r3, int r4) {
        instance().NotifyFrameRate(r1, r3, r4);
    }

    public static void NotifyDecoderFrameRateOUT(long r1, int r3) {
        instance().notifyDecoderFrameRateO(r1, r3);
    }

    public static void NotifyFirstFrameArrived(long r1, long r3) {
        instance().notifyFirstFrameArrived(r1, r3);
    }

    public static void NotifyFirstFrameRendered(long r1, long r3) {
        instance().notifyFirstFrameRendered(r1, r3);
    }

    private void NotifyFrameRate(long r3, int r5, int r6) {
        if (this.mReady.get() == true) goto L5;
        return;
    L5:
        if (this.mHandler == null) goto L10;
        frameRateInfo r0 = new frameRateInfo(this, null);
        r0.mStreamId = r3;
        r0.mFrameRate = r5;
        r0.mFrameRateDecoder = r6;
        StateMonitorHandler r4 = this.mHandler;
        r4.sendMessage(r4.obtainMessage(24, r0));
        return;
    }

    public static void NotifyIsSvcData() {
    }

    public static void NotifyLastFrameNotRenderStatistic(long r1, int r3) {
        instance().notifyLastFrameNotRenderStatistic(r1, r3);
    }

    public static void NotifyMultiVideoOriginPosition(e[] r1, e r2) {
        instance().notifyMultiVideoOriginPosition(r1, r2);
    }

    public static void NotifyMultiVideoSurfaceChangePosition(e[] r1, e r2) {
        instance().notifyMultiVideoSurfaceChangePosition(r1, r2);
    }

    public static void NotifyPts(long r1, long r3) {
        instance().notifyPts(r1, r3);
    }

    public static void NotifyReleaseDecoder(long r1) {
        instance().removeDecoder(r1);
    }

    public static void NotifyReleaseRender(long r1) {
        instance().removeRender(r1);
    }

    public static void NotifyRenderLostRate(long r1, float r3) {
        instance().notifyRenderLostRate(r1, r3);
    }

    public static void NotifyResetStatistic(long r1, int r3) {
        instance().notifyResetStatistic(r1, r3);
    }

    public static void NotifyResolution(long r1, int r3, int r4) {
        instance().notifyResolution(r1, r3, r4);
    }

    public static void NotifyVideoPlayerBitrate(long r1, int r3) {
        instance().notifyVideoPlayerBitrate(r1, r3);
    }

    public static void NotifyVideoStreamEnd(long r1) {
        instance().streamEnd(r1);
    }

    public static void NotifyVideoStreamStart(long r9, long r11, int r13, int r14, int r15, int r16) {
        instance().streamStart(r9, r11, r13, r14, r15, r16);
    }

    public static void NotifyViewState(long r1, int r3) {
        instance().notifyViewState(r1, r3);
    }

    private void PrintFrameRate(long r5, String r7, List<Integer> r8) {
        if (r8 != null) goto L4;
        return;
    L4:
        int r0 = 0;
        String r2 = " ";
    L6:
        if (r0 >= r8.size()) goto L8;
        r2 = r2 + r8.get(r0) + ",";
        r0 = r0 + 1;
        goto L6
    L8:
        n.p(this, "[Decoder ]", "streamId:" + r5 + " " + r7 + "[" + r2 + "]");
    }

    private void PrintFrameRate2(long r5, String r7, List<frameRateInfo> r8) {
        if (r8 != null) goto L4;
        return;
    L4:
        int r0 = 0;
        String r2 = " ";
    L6:
        if (r0 >= r8.size()) goto L8;
        r2 = r2 + r8.get(r0).mFrameRate + ",";
        r0 = r0 + 1;
        goto L6
    L8:
        n.p(this, "[Decoder ]", "streamId:" + r5 + " " + r7 + "[" + r2 + "]");
    }

    static /* synthetic */ void access$1100(StateMonitor r0, resolutionInfo r1) {
        r0.handleResolution(r1);
    }

    static /* synthetic */ void access$1400(StateMonitor r0, BitRateInfo r1) {
        r0.handleSetBitRateInfo(r1);
    }

    static /* synthetic */ void access$2800(StateMonitor r0, long r1, int r3) {
        r0.handleDecoderLatency(r1, r3);
    }

    static /* synthetic */ void access$3000(StateMonitor r0, long r1, int r3) {
        r0.handleRenderFrameRate(r1, r3);
    }

    static /* synthetic */ void access$4100(StateMonitor r0, DecoderState r1) {
        r0.handleAddDecoder(r1);
    }

    static /* synthetic */ PlayerState access$5200(StateMonitor r0, long r1) {
        return r0.getPlayerState(r1);
    }

    static /* synthetic */ void access$5300(StateMonitor r0, long r1) {
        r0.handleConcurrentCheckStatistic(r1);
    }

    static /* synthetic */ void access$5400(StateMonitor r0, long r1) {
        r0.handleRefreshPlayerState(r1);
    }

    static /* synthetic */ void access$6400(StateMonitor r0, FramePtsInfo r1) {
        r0.handleResetStatistic(r1);
    }

    static /* synthetic */ void access$6600(StateMonitor r0, long r1) {
        r0.handleRemoveDecoder(r1);
    }

    static /* synthetic */ void access$6700(StateMonitor r0, long r1, int r3, String r4) {
        r0.handleAddRender(r1, r3, r4);
    }

    static /* synthetic */ void access$6800(StateMonitor r0, long r1) {
        r0.handleRemoveRender(r1);
    }

    static /* synthetic */ void access$6900(StateMonitor r0, long r1, int r3, VideoConstant.ViewType r4, String r5) {
        r0.handleAddView(r1, r3, r4, r5);
    }

    static /* synthetic */ void access$700(StateMonitor r0, StreamTimeInfo r1) {
        r0.handleNotifyDecodeTime(r1);
    }

    static /* synthetic */ void access$7000(StateMonitor r0, long r1) {
        r0.handleRemoveView(r1);
    }

    static /* synthetic */ void access$7100(StateMonitor r0, streamInfo r1) {
        r0.handleStreamStart(r1);
    }

    static /* synthetic */ void access$7200(StateMonitor r0, long r1) {
        r0.handleStreamEnd(r1);
    }

    static /* synthetic */ void access$7300(StateMonitor r0, frameRateInfo r1) {
        r0.handleTransInputFrameRate(r1);
    }

    static /* synthetic */ void access$7400(StateMonitor r0, StreamTimeInfo r1) {
        r0.handleNotifyFirstFrameArrive(r1);
    }

    static /* synthetic */ void access$7500(StateMonitor r0, long r1) {
        r0.handleNofityFirstFrameRendered(r1);
    }

    static /* synthetic */ void access$7600(StateMonitor r0, frameRateInfo r1) {
        r0.handleDecoderFrameRateO(r1);
    }

    static /* synthetic */ void access$7700(StateMonitor r0, long r1, long r3) {
        r0.handlePts(r1, r3);
    }

    static /* synthetic */ void access$7800(StateMonitor r0, long r1, int r3) {
        r0.handleViewState(r1, r3);
    }

    static /* synthetic */ void access$7900(StateMonitor r0, long r1) {
        r0.handleClearPts(r1);
    }

    static /* synthetic */ void access$8000(StateMonitor r0, long r1, int r3) {
        r0.handleVideoPlayerBitrate(r1, r3);
    }

    static /* synthetic */ void access$8100(StateMonitor r0, e[] r1, e r2) {
        r0.handleMultiVideoOriginPosition(r1, r2);
    }

    static /* synthetic */ void access$8200(StateMonitor r0, e[] r1, e r2) {
        r0.handleMultiVideoSurfaceChangePosition(r1, r2);
    }

    static /* synthetic */ void access$8500(StateMonitor r0, long r1, int r3) {
        r0.handleLastFrameNotRenderStatistic(r1, r3);
    }

    static /* synthetic */ void access$8600(StateMonitor r0, Message r1) {
        r0.handleNotifyDecoderFormat(r1);
    }

    private void addDecoder(long r3, int r5, String r6, long r7, int r9, int r10) {
        if (this.mReady.get() == true) goto L5;
        return;
    L5:
        if (this.mHandler == null) goto L10;
        DecoderState r0 = new DecoderState(this, null);
        DecoderState.access$3702(r0, r3);
        DecoderState.access$3802(r0, r5);
        DecoderState.access$3102(r0, r6);
        DecoderState.access$2002(r0, r7);
        DecoderState.access$3902(r0, r9);
        DecoderState.access$4002(r0, r10);
        StateMonitorHandler r4 = this.mHandler;
        r4.sendMessage(r4.obtainMessage(1, r0));
        return;
    }

    private void addRender(long r3, int r5, String r6) {
        if (this.mReady.get() == true) goto L5;
        return;
    L5:
        if (this.mHandler == null) goto L10;
        RenderState r0 = new RenderState(this, null);
        RenderState.access$4402(r0, r6);
        RenderState.access$4502(r0, r5);
        RenderState.access$4602(r0, r3);
        StateMonitorHandler r4 = this.mHandler;
        r4.sendMessage(r4.obtainMessage(3, r0));
        return;
    }

    private PlayerState getPlayerState(long r3) {
        if (this.mPlayerStateMap.containsKey(Long.valueOf(r3)) == true) goto L7;
        n.p(this, "[Stat    ]", "new PlayerState, streamId:" + r3);
        PlayerState r0 = new PlayerState(this, r3, null);
        this.mPlayerStateMap.put(Long.valueOf(r3), r0);
        return r0;
    L7:
        return this.mPlayerStateMap.get(Long.valueOf(r3));
    }

    private String getViewTypeName(VideoConstant.ViewType r2) {
        switch(AnonymousClass11.$SwitchMap$com$yy$videoplayer$decoder$VideoConstant$ViewType[r2.ordinal()]) {
            case 1: goto L24;
            case 2: goto L22;
            case 3: goto L20;
            case 4: goto L18;
            case 5: goto L16;
            case 6: goto L14;
            case 7: goto L12;
            case 8: goto L10;
            case 9: goto L8;
            case 10: goto L6;
            default: goto L4;
        };
    L4:
        return " unknow view type ";
    L6:
        return " YMFPlayerView ";
    L8:
        return " YGLVideoViewMutiVideo ";
    L10:
        return " YGLVideoViewExt ";
    L12:
        return " YCustomGLVideoViewHighEGLMultiVideo";
    L14:
        return " YCustomGLVideoViewHighEGLExt ";
    L16:
        return " YCustomGLVideoViewLowEGLMultiVideo ";
    L18:
        return " YCustomGLVideoViewLowEGLExt ";
    L20:
        return " YVideoViewMultiVideo ";
    L22:
        return " YVideoViewExt ";
    L24:
        return " YSurfaceVideoViewExt ";
    }

    private void handleAddDecoder(final DecoderState r15) {
        if (this.sConcurrentCheckSession.get() == false) goto L6;
        this.mHandler.postDelayed(new AnonymousClass6(this, r15), 50);
        n.e(this, "[Stat    ]", "StateMonitor delay handleAddDecoder ");
        return;
    L6:
        DecoderState r0 = new DecoderState(this, null);
        DecoderState.access$3102(r0, DecoderState.access$3100(r15));
        DecoderState.access$3802(r0, DecoderState.access$3800(r15));
        DecoderState.access$3702(r0, DecoderState.access$3700(r15));
        DecoderState.access$2002(r0, DecoderState.access$2000(r15));
        DecoderState.access$3902(r0, DecoderState.access$3900(r15));
        DecoderState.access$4002(r0, DecoderState.access$4000(r15));
        if (this.mPlayerStateMap.containsKey(Long.valueOf(DecoderState.access$3700(r15))) == false) goto L9;
        PlayerState.access$1002(this.mPlayerStateMap.get(Long.valueOf(DecoderState.access$3700(r15))), null);
    L9:
        VideoPlayer.c().e(DecoderState.access$3700(r15), -1, -1, -1, -1, -1, DecoderState.access$3800(r15), DecoderState.access$3900(r15), DecoderState.access$4000(r15));
        com.yy.videoplayer.stat.e.c().r(DecoderState.access$3700(r15), DecoderState.access$3800(r15));
        com.yy.videoplayer.stat.f.a().h(DecoderState.access$3700(r15), wrapperLocalDecodeId2HiidoDecodeId(DecoderState.access$3800(r15)), true);
        PlayerState.access$1002(getPlayerState(DecoderState.access$3700(r15)), r0);
        n.e(this, "[Decoder ]", "addDecoder, streamId:" + DecoderState.access$3700(r15) + " Decoder:" + DecoderState.access$3100(r15) + " type:" + DecoderState.access$3800(r15) + " addDecoderTime:" + DecoderState.access$2000(r15) + " bitDepth:" + DecoderState.access$3900(r15) + " renderRendType:" + DecoderState.access$4000(r15));
    }

    private void handleAddRender(long r5, int r7, String r8) {
        RenderState r0 = new RenderState(this, null);
        RenderState.access$4402(r0, r8);
        RenderState.access$4502(r0, r7);
        RenderState.access$4602(r0, r5);
        if (this.mPlayerStateMap.containsKey(Long.valueOf(r5)) == false) goto L5;
        handlerPrintfFramRate(r5);
        PlayerState.access$3202(this.mPlayerStateMap.get(Long.valueOf(r5)), null);
    L5:
        PlayerState.access$3202(getPlayerState(r5), r0);
        n.p(this, "[Render  ]", "addRender, streamId:" + r5 + " Render:" + r8 + " type:" + r7 + " (0-MediaCodec-H264DecRender 1.MediaCodec-H265DecRender 2-RenderFramebuffer 3-Canvas 4-YMFRender)");
    }

    private void handleAddView(long r5, int r7, VideoConstant.ViewType r8, String r9) {
        ViewState r0 = new ViewState(this, null);
        ViewState.access$4802(r0, r9);
        ViewState.access$4902(r0, r8);
        ViewState.access$5002(r0, r5);
        ViewState.access$5102(r0, r7);
        if (this.mPlayerStateMap.containsKey(Long.valueOf(r5)) == false) goto L5;
        PlayerState.access$4202(this.mPlayerStateMap.get(Long.valueOf(r5)), null);
    L5:
        PlayerState.access$4202(getPlayerState(r5), r0);
        n.p(this, "[PlayView]", "addView, streamId:" + r5 + " mVideoIndex:" + r7 + " View:" + r9 + " type:" + getViewTypeName(r8));
    }

    private void handleClearPts(long r1) {
    }

    private void handleConcurrentCheckStatistic(long r23) {
        PlayerState r3 = getPlayerState(r23);
        if (r3 != null) goto L5;
        return;
    L5:
        DecoderState r4 = PlayerState.access$1000(r3);
        if (r4 != null) goto L8;
        return;
    L8:
        long r5 = System.currentTimeMillis();
        List<frameRateInfo> r7 = DecoderState.access$3400(r4);
        if (DecoderState.access$3500(r4) == 0) goto L17;
        long r8 = (r5 - DecoderState.access$3500(r4)) / 1000;
        if (r8 <= 1) goto L18;
        int r11 = 0;
    L14:
        if (r11 >= (r8 - 1)) goto L16;
        frameRateInfo r12 = new frameRateInfo(this, null);
        r12.mStreamId = r23;
        r12.mFrameRate = 0;
        r12.mFrameRateDecoder = 0;
        r7.add(r12);
        r11 = r11 + 1;
        goto L14
    L16:
        DecoderState.access$3502(r4, r5);
    L18:
        List<frameRateInfo> r9 = DecoderState.access$2600(r4);
        if (DecoderState.access$2700(r4) == 0) goto L27;
        long r13 = (r5 - DecoderState.access$2700(r4)) / 1000;
        if (r13 <= 1) goto L28;
        int r10 = 0;
    L24:
        if (r10 >= (r13 - 1)) goto L26;
        frameRateInfo r14 = new frameRateInfo(this, null);
        r14.mStreamId = r23;
        r14.mFrameRate = 0;
        r14.mFrameRateDecoder = 0;
        r9.add(r14);
        r10 = r10 + 1;
        goto L24
    L26:
        DecoderState.access$2702(r4, r5);
    L28:
        PrintFrameRate2(r23, "Hiido-DecodeInputFrameRate", r7);
        PrintFrameRate2(r23, "Hiido-DecodeOutputFrameRate-" + DecoderState.access$2900(r4), r9);
        RenderState r6 = PlayerState.access$3200(r3);
        if (r6 == null) goto L36;
        List<Integer> r15 = RenderState.access$3300(r6);
        if (r15 == null) goto L37;
        PrintFrameRate(r23, "Hiido-RenderFrameRate", r15);
        return;
    L37:
        return;
    L36:
        return;
    L27:
        n.p(this, "[Stat    ]", "concurrentCheckStatistic catch OutputTimestamp=0 frame.");
        goto L28
    L17:
        n.p(this, "[Stat    ]", "concurrentCheckStatistic catch InputTimestamp=0 frame.");
        goto L18
    }

    private void handleDecoderFrameRateO(@NonNull frameRateInfo r24) {
        PlayerState r2 = getPlayerState(r24.mStreamId);
        if (r2 != null) goto L5;
        return;
    L5:
        DecoderState r3 = PlayerState.access$1000(r2);
        if (r3 != null) goto L8;
        return;
    L8:
        List r4 = DecoderState.access$2600(r3);
        long r5 = System.currentTimeMillis();
        if (DecoderState.access$2700(r3) == 0) goto L16;
        long r6 = (r5 - DecoderState.access$2700(r3)) / 1000;
        if (r6 <= 1) goto L16;
        int r11 = 0;
    L14:
        if (r11 >= (r6 - 1)) goto L16;
        frameRateInfo r12 = new frameRateInfo(this, null);
        r12.mStreamId = r24.mStreamId;
        r12.mFrameRate = 0;
        r12.mFrameRateDecoder = 0;
        r4.add(r12);
        r11 = r11 + 1;
    L16:
        r4.add(r24);
        DecoderState.access$2702(r3, r5);
        VideoPlayer.c().e(r24.mStreamId, -1, -1, -1, r24.mFrameRate, -1, -1, -1, -1);
    }

    private void handleDecoderLatency(final long r3, final int r5) {
        if (this.sConcurrentCheckSession.get() == false) goto L6;
        this.mHandler.postDelayed(new AnonymousClass4(this, r3, r5), 50);
        n.e(this, "[Stat    ]", "StateMonitor delay handleDecoderLatency ");
        return;
    L6:
        com.yy.videoplayer.stat.e.c().j(r3, r5);
    }

    private void handleLastFrameNotRenderStatistic(long r3, int r5) {
        n.p(this, "[Render  ]", "last Frame have not be Rendered, streamId:" + r3 + ", count:" + r5);
    }

    private void handleMultiVideoOriginPosition(e[] r7, e r8) {
        if (r7 == null) goto L8;
        int r3 = 0;
    L6:
        if (r3 >= r7.length) goto L8;
        n.e(this, "[PlayView]", "MultiVideo origin TotalVideoCnt:" + r7.length + " :index = " + r3 + " ( " + r7[r3].b + "," + r7[r3].c + "," + r7[r3].d + "," + r7[r3].e + ")");
        r3 = r3 + 1;
    L8:
        if (r8 == null) goto L12;
        n.e(this, "[PlayView]", "MultiVideo origin background:( " + r8.b + "," + r8.c + "," + r8.d + "," + r8.e + ")");
        return;
    }

    private void handleMultiVideoSurfaceChangePosition(e[] r7, e r8) {
        if (r7 == null) goto L8;
        int r3 = 0;
    L6:
        if (r3 >= r7.length) goto L8;
        n.e(this, "[PlayView]", "MultiVideo Surface change TotalVideoCnt:" + r7.length + ":index = " + r3 + " (" + r7[r3].b + "," + r7[r3].c + "," + r7[r3].d + "," + r7[r3].e + ")");
        r3 = r3 + 1;
    L8:
        if (r8 == null) goto L12;
        n.e(this, "[PlayView]", "MultiVideo surface change background:( " + r8.b + "," + r8.c + "," + r8.d + "," + r8.e + ")");
        return;
    }

    private void handleNofityFirstFrameRendered(long r7) {
        PlayerState r0 = getPlayerState(r7);
        if (r0 != null) goto L5;
        return;
    L5:
        DecoderState r1 = PlayerState.access$1000(r0);
        if (r1 != null) goto L8;
        return;
    L8:
        PlayerState.access$1802(r0, true);
        n.p(this, "[Decoder ]", "streamId:" + r7 + " First Frame Rendered. firstArrive - createDecoder " + (PlayerState.access$1900(r0) - DecoderState.access$2000(r1)) + " firstRender - createDecoder:" + (PlayerState.access$1700(r0) - DecoderState.access$2000(r1)));
    }

    private void handleNotifyDecodeTime(final StreamTimeInfo r6) {
        if (this.sConcurrentCheckSession.get() == false) goto L6;
        this.mHandler.postDelayed(new AnonymousClass1(this, r6), 50);
        n.e(this, "[Stat    ]", "StateMonitor delay handleNotifyDecodeTime ..");
        return;
    L6:
        com.yy.videoplayer.stat.e.c().m(StreamTimeInfo.access$800(r6), StreamTimeInfo.access$900(r6));
    }

    private void handleNotifyDecoderFormat(Message r4) {
        DecoderFormatDes r5 = (DecoderFormatDes) r4.obj;
        PlayerState r0 = getPlayerState(r5.mStreamId);
        if (r0 != null) goto L6;
        return;
    L6:
        if (PlayerState.access$1000(r0) != null) goto L8;
        return;
    L8:
        VideoPlayer.c().f(r5.mStreamId, r5.mDecoderFormatDes);
    }

    private void handleNotifyFirstFrameArrive(StreamTimeInfo r5) {
        PlayerState r0 = getPlayerState(StreamTimeInfo.access$800(r5));
        if (r0 != null) goto L5;
        return;
    L5:
        PlayerState.access$1902(r0, StreamTimeInfo.access$900(r5));
        PlayerState.access$2102(r0, true);
        n.p(this, "[Decoder ]", "streamId:" + StreamTimeInfo.access$800(r5) + " First Frame Arrived . " + PlayerState.access$2100(r0));
    }

    private void handlePts(long r1, long r3) {
    }

    private void handleRefreshPlayerState(long r2) {
        PlayerState r3 = getPlayerState(r2);
        if (r3 != null) goto L5;
        return;
    L5:
        DecoderState r4 = PlayerState.access$1000(r3);
        if (r4 != null) goto L9;
        return;
    L9:
        if (DecoderState.access$3400(r4) == null) goto L12;
        DecoderState.access$3400(r4).clear();
    L12:
        if (DecoderState.access$2600(r4) == null) goto L14;
        DecoderState.access$2600(r4).clear();
    L14:
        RenderState r5 = PlayerState.access$3200(r3);
        if (r5 != null) goto L18;
        return;
    L18:
        if (RenderState.access$3300(r5) == null) goto L21;
        RenderState.access$3300(r5).clear();
        return;
    }

    private void handleRemoveDecoder(long r7) {
        if (this.mPlayerStateMap.containsKey(Long.valueOf(r7)) == false) goto L16;
        PlayerState r0 = this.mPlayerStateMap.get(Long.valueOf(r7));
        if (r0 != null) goto L7;
        return;
    L7:
        n.e(this, "[Decoder ]", "handleRemoveDecoder ..");
        DecoderState r2 = PlayerState.access$1000(r0);
        com.yy.videoplayer.stat.f.a().h(r7, DecoderState.access$3800(r2), false);
        if (r2 == null) goto L11;
        n.p(this, "[Decoder ]", "removeDecoder, streamId:" + r7 + " Decoder:" + DecoderState.access$3100(r2));
        PlayerState.access$1002(r0, null);
    L11:
        if (PlayerState.access$4200(r0) == null) goto L13;
        return;
    L13:
        if (PlayerState.access$3200(r0) != null) goto L18;
        VideoPlayer.c().a(r7);
        removePlayerState(r7);
        return;
    L18:
        return;
    }

    private void handleRemoveRender(long r5) {
        if (this.mPlayerStateMap.containsKey(Long.valueOf(r5)) == false) goto L16;
        PlayerState r0 = this.mPlayerStateMap.get(Long.valueOf(r5));
        if (r0 != null) goto L7;
        return;
    L7:
        handlerPrintfFramRate(r5);
        RenderState r1 = PlayerState.access$3200(r0);
        if (r1 == null) goto L11;
        n.p(this, "[Render  ]", "removeRender, streamId:" + r5 + " Render:" + RenderState.access$4400(r1) + " type:" + RenderState.access$4500(r1) + " (0-MediaCodec-H264DecRender 1.MediaCodec-H265DecRender 2-RenderFramebuffer 3-Canvas)");
        PlayerState.access$3202(r0, null);
    L11:
        if (PlayerState.access$4200(r0) == null) goto L13;
        return;
    L13:
        if (PlayerState.access$1000(r0) != null) goto L18;
        VideoPlayer.c().a(r5);
        removePlayerState(r5);
        return;
    L18:
        return;
    }

    private void handleRemoveView(long r5) {
        if (this.mPlayerStateMap.containsKey(Long.valueOf(r5)) == false) goto L16;
        PlayerState r0 = this.mPlayerStateMap.get(Long.valueOf(r5));
        if (r0 != null) goto L7;
        return;
    L7:
        ViewState r1 = PlayerState.access$4200(r0);
        if (r1 == null) goto L11;
        n.p(this, "[PlayView]", "removeView, streamId:" + r5 + " View:" + ViewState.access$4800(r1) + " type:" + getViewTypeName(ViewState.access$4900(r1)));
        PlayerState.access$4202(r0, null);
    L11:
        if (PlayerState.access$3200(r0) == null) goto L13;
        return;
    L13:
        if (PlayerState.access$1000(r0) != null) goto L18;
        VideoPlayer.c().a(r5);
        removePlayerState(r5);
        return;
    L18:
        return;
    }

    private void handleRenderFrameRate(final long r13, final int r15) {
        if (this.sConcurrentCheckSession.get() == false) goto L6;
        this.mHandler.postDelayed(new AnonymousClass5(this, r13, r15), 50);
        n.e(this, "[Stat    ]", "StateMonitor delay handleRenderFrameRate ");
        return;
    L6:
        n.e(this, "[Stat    ]", "handleRenderFrameRate streamId:" + r13 + "   frameRate:" + r15);
        com.yy.videoplayer.stat.e.c().n(r13, r15);
        VideoPlayer.c().e(r13, -1, -1, r15, -1, -1, -1, -1, -1);
        PlayerState r14 = getPlayerState(r13);
        if (r14 != null) goto L9;
        return;
    L9:
        this.mCurrentFps = r15;
        if (PlayerState.access$1000(r14) == null) goto L12;
        String r16 = DecoderState.access$3100(PlayerState.access$1000(r14));
    L13:
        this.mCurrentDecoderType = r16;
        int r0 = 0;
        if (PlayerState.access$1000(r14) == null) goto L16;
        int r17 = (int) DecoderState.access$1200(PlayerState.access$1000(r14));
    L17:
        this.mCurrentWidth = r17;
        if (PlayerState.access$1000(r14) == null) goto L20;
        r0 = (int) DecoderState.access$1300(PlayerState.access$1000(r14));
    L20:
        this.mCurrentHeight = r0;
        RenderState r18 = PlayerState.access$3200(r14);
        if (r18 != null) goto L23;
        return;
    L23:
        List r19 = RenderState.access$3300(r18);
        if (r19 == null) goto L27;
        r19.add(Integer.valueOf(r15));
        return;
    L27:
        return;
    L16:
        r17 = 0;
        goto L17
    L12:
        r16 = "UNKOWN";
        goto L13
    }

    private void handleResetStatistic(final FramePtsInfo r6) {
        if (this.sConcurrentCheckSession.get() == false) goto L6;
        this.mHandler.postDelayed(new AnonymousClass10(this, r6), 50);
        return;
    L6:
        com.yy.videoplayer.stat.e.c().q(r6.mStreamId, r6.pts);
    }

    private void handleResolution(final resolutionInfo r19) {
        PlayerState r2 = getPlayerState(r19.mStreamId);
        if (r2 != null) goto L5;
        return;
    L5:
        DecoderState r3 = PlayerState.access$1000(r2);
        if (r3 != null) goto L9;
        return;
    L9:
        if (this.sConcurrentCheckSession.get() == false) goto L12;
        this.mHandler.postDelayed(new AnonymousClass2(this, r19), 50);
        n.e(this, "[Stat    ]", "StateMonitor delay handleResolution ");
        return;
    L12:
        DecoderState.access$1202(r3, r19.mWidth);
        DecoderState.access$1302(r3, r19.mHeight);
        com.yy.videoplayer.stat.e.c().l(r19.mStreamId, r19.mWidth);
        com.yy.videoplayer.stat.e.c().k(r19.mStreamId, r19.mHeight);
        VideoPlayer.c().e(r19.mStreamId, r19.mWidth, r19.mHeight, -1, -1, -1, -1, -1, -1);
        n.p(this, "[Decoder ]", "streamId:" + r19.mStreamId + " Resolution:" + DecoderState.access$1200(r3) + "x" + DecoderState.access$1300(r3));
    }

    private void handleSetBitRateInfo(final BitRateInfo r5) {
        if (this.sConcurrentCheckSession.get() == false) goto L6;
        this.mHandler.postDelayed(new AnonymousClass3(this, r5), 50);
        n.e(this, "[Stat    ]", "StateMonitor delay handleSetBitRateInfo ");
        return;
    L6:
        com.yy.videoplayer.stat.e.c().i(r5.mStreamId, Integer.parseInt(r5.mBitRate));
    }

    private void handleStreamEnd(long r3) {
        n.p(this, "[Decoder ]", "handleStreamEnd, streamId:" + r3);
    }

    private void handleStreamStart(streamInfo r4) {
        PlayerState r0 = getPlayerState(r4.mStreamId);
        if (r0 != null) goto L5;
        return;
    L5:
        PlayerState.access$5602(r0, r4.mStreamId);
        PlayerState.access$5702(r0, r4.mGroupId);
        PlayerState.access$5802(r0, r4.micPos);
        PlayerState.access$5902(r0, r4.fps);
        int r1 = r4.vType;
        int r2 = 2;
        if (r1 != 2) goto L8;
    L7:
        PlayerState.access$6002(r0, r2);
    L14:
        PlayerState.access$6102(r0, r4.bHardDecoder);
        n.p(this, "[Decoder ]", "handleStreamStart, streamId:" + PlayerState.access$5600(r0) + " groupId:" + PlayerState.access$5700(r0) + " micPos:" + PlayerState.access$5800(r0) + " fps:" + PlayerState.access$5900(r0) + " bHardDec:" + PlayerState.access$6100(r0) + " vType:" + PlayerState.access$6000(r0) + " [H.264(2) H.265(5)]");
        return;
    L8:
        r2 = 4;
        if (r1 == 4) goto L7;
        r2 = 5;
        if (r1 != 5) goto L14;
        goto L14
    }

    private void handleTransInputFrameRate(frameRateInfo r21) {
        PlayerState r2 = getPlayerState(r21.mStreamId);
        if (r2 != null) goto L5;
        return;
    L5:
        DecoderState r3 = PlayerState.access$1000(r2);
        if (r3 != null) goto L8;
        return;
    L8:
        List<frameRateInfo> r4 = DecoderState.access$3400(r3);
        long r5 = System.currentTimeMillis();
        long r14 = 1;
        if (DecoderState.access$3500(r3) == 0) goto L16;
        long r7 = (r5 - DecoderState.access$3500(r3)) / 1000;
        if (r7 <= 1) goto L16;
        int r10 = 0;
    L14:
        if (r10 >= (r7 - 1)) goto L16;
        frameRateInfo r11 = new frameRateInfo(this, null);
        r11.mStreamId = r21.mStreamId;
        r11.mFrameRate = 0;
        r11.mFrameRateDecoder = 0;
        r4.add(r11);
        r10 = r10 + 1;
    L16:
        DecoderState.access$3502(r3, r5);
        r4.add(r21);
        List<frameRateInfo> r8 = DecoderState.access$2600(r3);
        if (r21.mFrameRateDecoder == (-1)) goto L28;
        if (DecoderState.access$2700(r3) == 0) goto L26;
        long r12 = (r5 - DecoderState.access$2700(r3)) / 1000;
        if (r12 <= 1) goto L26;
        int r9 = 0;
    L24:
        if (r9 >= (r12 - r14)) goto L26;
        frameRateInfo r13 = new frameRateInfo(this, null);
        r13.mStreamId = r21.mStreamId;
        r13.mFrameRate = 0;
        r13.mFrameRateDecoder = 0;
        r8.add(r13);
        r9 = r9 + 1;
        r14 = 1;
    L26:
        DecoderState.access$2702(r3, r5);
        r8.add(r21);
    L28:
        if (((r5 / 1000) % 10) != 0) goto L40;
        PrintFrameRate2(r21.mStreamId, "TransfFrameRate", r4);
        if (r8 == null) goto L32;
        PrintFrameRate2(r21.mStreamId, "DecOutFrameRate-" + DecoderState.access$2900(r3), r8);
    L32:
        RenderState r6 = PlayerState.access$3200(r2);
        if (r6 == null) goto L41;
        List<Integer> r15 = RenderState.access$3300(r6);
        if (r15 == null) goto L42;
        PrintFrameRate(r21.mStreamId, "RenderFrameRate", r15);
        return;
    L42:
        return;
    L41:
        return;
    }

    private void handleVideoPlayerBitrate(long r12, int r14) {
        PlayerState r0 = getPlayerState(r12);
        if (r0 != null) goto L5;
        return;
    L5:
        DecoderState r1 = PlayerState.access$1000(r0);
        if (r1 != null) goto L8;
        return;
    L8:
        DecoderState.access$1602(r1, r14);
        VideoPlayer.c().e(r12, -1, -1, -1, -1, r14, -1, -1, -1);
        n.p(this, "[Decoder ]", "streamId:" + r12 + " bitrate:" + r14);
    }

    private void handleViewState(long r1, int r3) {
        PlayerState r2 = getPlayerState(r1);
        if (r2 != null) goto L5;
        return;
    L5:
        DecoderState r4 = PlayerState.access$1000(r2);
        if (r4 != null) goto L8;
        return;
    L8:
        DecoderState.access$2902(r4, r3);
    }

    private void handlerPrintfFramRate(long r5) {
        if (this.mPlayerStateMap.containsKey(Long.valueOf(r5)) == false) goto L19;
        PlayerState r0 = this.mPlayerStateMap.get(Long.valueOf(r5));
        if (r0 != null) goto L7;
        return;
    L7:
        DecoderState r1 = PlayerState.access$1000(r0);
        if (r1 != null) goto L10;
        return;
    L10:
        PrintFrameRate2(r5, "TransfFrameRate", DecoderState.access$3400(r1));
        List<frameRateInfo> r2 = DecoderState.access$2600(r1);
        if (r2 == null) goto L13;
        PrintFrameRate2(r5, "DecOutFrameRate", r2);
    L13:
        RenderState r3 = PlayerState.access$3200(r0);
        if (r3 == null) goto L20;
        List<Integer> r4 = RenderState.access$3300(r3);
        if (r4 == null) goto L21;
        PrintFrameRate(r5, "RenderFrameRate", r4);
        return;
    L21:
        return;
    L20:
        return;
    }

    public static StateMonitor instance() {
        if (mInstance != null) goto L15;
        byte[] r0 = SYNC_FLAG;
        monitor-enter(r0);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (mInstance != null) goto L9;
        mInstance = new StateMonitor();     // Catch: Throwable -> L11
    L9:
        monitor-exit(r0);     // Catch: Throwable -> L11
    L15:
        return mInstance;
    }

    private void notifyBiteRateInfo(long r3, String r5) {
        if (this.mReady.get() == true) goto L5;
        return;
    L5:
        if (this.mHandler == null) goto L10;
        BitRateInfo r0 = new BitRateInfo(this, null);
        r0.mStreamId = r3;
        r0.mBitRate = r5;
        StateMonitorHandler r4 = this.mHandler;
        r4.sendMessage(r4.obtainMessage(22, r0));
        return;
    }

    private void notifyBlueRayInfo(long r3, int r5) {
        if (this.mReady.get() == true) goto L5;
        return;
    L5:
        if (this.mHandler == null) goto L10;
        BlueRayInfo r0 = new BlueRayInfo(this, null);
        r0.mStreamId = r3;
        r0.mIsBlueRay = r5;
        StateMonitorHandler r4 = this.mHandler;
        r4.sendMessage(r4.obtainMessage(21, r0));
        return;
    }

    private void notifyClearPts(long r3) {
        if (this.mReady.get() == false) goto L9;
        StateMonitorHandler r0 = this.mHandler;
        if (r0 == null) goto L10;
        r0.sendMessage(r0.obtainMessage(16, Long.valueOf(r3)));
        return;
    L10:
        return;
    }

    private void notifyDecodeDelayFrameCountInfo(long r3, int r5) {
        if (this.mReady.get() == true) goto L5;
        return;
    L5:
        if (this.mHandler == null) goto L10;
        DecodeDelayFrameInfo r0 = new DecodeDelayFrameInfo(this, null);
        r0.mStreamId = r3;
        r0.mCount = r5;
        StateMonitorHandler r4 = this.mHandler;
        r4.sendMessage(r4.obtainMessage(23, r0));
        return;
    }

    private void notifyDecodeTime(long r8, long r10) {
        if (this.mReady.get() == true) goto L5;
        return;
    L5:
        if (this.mHandler == null) goto L10;
        StreamTimeInfo r0 = new StreamTimeInfo(this, r8, r10);
        StateMonitorHandler r9 = this.mHandler;
        r9.sendMessage(r9.obtainMessage(28, r0));
        return;
    }

    public static void notifyDecoderFormat(long r1, String r3) {
        instance().onNotifyDecoderFormat(r1, r3);
    }

    private void notifyDecoderFrameRateO(long r3, int r5) {
        if (this.mReady.get() == true) goto L5;
        return;
    L5:
        if (this.mHandler == null) goto L10;
        frameRateInfo r0 = new frameRateInfo(this, null);
        r0.mStreamId = r3;
        r0.mFrameRate = r5;
        StateMonitorHandler r4 = this.mHandler;
        r4.sendMessage(r4.obtainMessage(13, r0));
        return;
    }

    public static void notifyDecoderLatency(long r1, int r3) {
        instance().notifyDecoderLatencyState(r1, r3);
    }

    private void notifyDecoderLatencyState(long r3, int r5) {
        if (this.mReady.get() == true) goto L5;
        return;
    L5:
        if (this.mHandler == null) goto L10;
        DecodeLatencyInfo r0 = new DecodeLatencyInfo(this, null);
        r0.mStreamId = r3;
        r0.latency = r5;
        StateMonitorHandler r4 = this.mHandler;
        r4.sendMessage(r4.obtainMessage(27, r0));
        return;
    }

    private void notifyFirstFrameArrived(long r8, long r10) {
        if (this.mReady.get() == true) goto L5;
        return;
    L5:
        if (this.mHandler == null) goto L10;
        StreamTimeInfo r0 = new StreamTimeInfo(this, r8, r10);
        StateMonitorHandler r9 = this.mHandler;
        r9.sendMessage(r9.obtainMessage(10, r0));
        return;
    }

    private void notifyFirstFrameRendered(long r2, long r4) {
        if (this.mReady.get() == true) goto L5;
        return;
    L5:
        if (this.mHandler == null) goto L13;
        PlayerState r0 = getPlayerState(r2);
        if (r0 != null) goto L10;
        return;
    L10:
        PlayerState.access$1702(r0, r4);
        StateMonitorHandler r5 = this.mHandler;
        r5.sendMessage(r5.obtainMessage(12, Long.valueOf(r2)));
        return;
    }

    private void notifyLastFrameNotRenderStatistic(long r8, int r10) {
        LostFrameRender r6 = new LostFrameRender(this, r8, r10, null);
        StateMonitorHandler r9 = this.mHandler;
        r9.sendMessage(r9.obtainMessage(19, r6));
    }

    private void notifyMultiVideoOriginPosition(e[] r3, e r4) {
        if (this.mReady.get() == true) goto L5;
        return;
    L5:
        if (this.mHandler == null) goto L10;
        MutiVideoPositionInfo r0 = new MutiVideoPositionInfo(this, null);
        r0.videoPositions = r3;
        r0.backgroundPosition = r4;
        StateMonitorHandler r5 = this.mHandler;
        r5.sendMessage(r5.obtainMessage(17, r0));
        return;
    }

    private void notifyMultiVideoSurfaceChangePosition(e[] r3, e r4) {
        if (this.mReady.get() == true) goto L5;
        return;
    L5:
        if (this.mHandler == null) goto L10;
        MutiVideoPositionInfo r0 = new MutiVideoPositionInfo(this, null);
        r0.videoPositions = r3;
        r0.backgroundPosition = r4;
        StateMonitorHandler r5 = this.mHandler;
        r5.sendMessage(r5.obtainMessage(18, r0));
        return;
    }

    private void notifyPts(long r3, long r5) {
        if (this.mReady.get() == true) goto L5;
        return;
    L5:
        if (this.mHandler == null) goto L10;
        FramePtsInfo r0 = new FramePtsInfo(this, null);
        r0.mStreamId = r3;
        r0.pts = r5;
        StateMonitorHandler r4 = this.mHandler;
        r4.sendMessage(r4.obtainMessage(15, r0));
        return;
    }

    private void notifyRenderFrameRate(long r3, int r5) {
        if (this.mReady.get() == true) goto L5;
        return;
    L5:
        if (this.mHandler == null) goto L10;
        frameRateInfo r0 = new frameRateInfo(this, null);
        r0.mStreamId = r3;
        r0.mFrameRate = r5;
        StateMonitorHandler r4 = this.mHandler;
        r4.sendMessage(r4.obtainMessage(11, r0));
        return;
    }

    private void notifyRenderLostRate(long r3, float r5) {
        if (this.mReady.get() == true) goto L5;
        return;
    L5:
        if (this.mHandler == null) goto L10;
        LostRenderInfo r0 = new LostRenderInfo(this, null);
        r0.mStreamId = r3;
        r0.mFrameRate = r5;
        StateMonitorHandler r4 = this.mHandler;
        r4.sendMessage(r4.obtainMessage(20, r0));
        return;
    }

    private void notifyResetStatistic(long r3, int r5) {
        if (this.mReady.get() == true) goto L5;
        return;
    L5:
        if (this.mHandler == null) goto L10;
        FramePtsInfo r0 = new FramePtsInfo(this, null);
        r0.mStreamId = r3;
        r0.pts = r5;
        StateMonitorHandler r4 = this.mHandler;
        r4.sendMessage(r4.obtainMessage(29, r0));
        return;
    }

    private void notifyResolution(long r3, int r5, int r6) {
        if (this.mReady.get() == true) goto L5;
        return;
    L5:
        if (this.mHandler == null) goto L10;
        resolutionInfo r0 = new resolutionInfo(this, null);
        r0.mStreamId = r3;
        r0.mWidth = r5;
        r0.mHeight = r6;
        StateMonitorHandler r4 = this.mHandler;
        r4.sendMessage(r4.obtainMessage(14, r0));
        return;
    }

    private void notifyVideoPlayerBitrate(long r3, int r5) {
        if (this.mReady.get() == true) goto L5;
        return;
    L5:
        if (this.mHandler == null) goto L10;
        VideoPlayerBitRateInfo r0 = new VideoPlayerBitRateInfo(this, null);
        r0.mStreamId = r3;
        r0.mBitRate = r5;
        StateMonitorHandler r4 = this.mHandler;
        r4.sendMessage(r4.obtainMessage(25, r0));
        return;
    }

    private void notifyViewState(long r3, int r5) {
        if (this.mReady.get() == true) goto L5;
        return;
    L5:
        if (this.mHandler == null) goto L10;
        ViewStateInfo r0 = new ViewStateInfo(this, null);
        r0.mStreamId = r3;
        r0.viewState = r5;
        StateMonitorHandler r4 = this.mHandler;
        r4.sendMessage(r4.obtainMessage(26, r0));
        return;
    }

    private void onNotifyDecoderFormat(long r3, String r5) {
        if (this.mReady.get() == true) goto L5;
        return;
    L5:
        if (this.mHandler == null) goto L10;
        DecoderFormatDes r0 = new DecoderFormatDes(this, null);
        r0.mStreamId = r3;
        r0.mDecoderFormatDes = r5;
        StateMonitorHandler r4 = this.mHandler;
        r4.sendMessage(r4.obtainMessage(30, r0));
        return;
    }

    private void removeDecoder(long r3) {
        if (this.mReady.get() == false) goto L9;
        StateMonitorHandler r0 = this.mHandler;
        if (r0 == null) goto L10;
        r0.sendMessage(r0.obtainMessage(2, Long.valueOf(r3)));
        return;
    L10:
        return;
    }

    private void removePlayerState(long r3) {
        if (this.mPlayerStateMap.containsKey(Long.valueOf(r3)) == false) goto L6;
        n.p(this, "[Stat    ]", "remove PlayerState, streamId:" + r3);
        this.mPlayerStateMap.remove(Long.valueOf(r3));
        return;
    }

    private void removeRender(long r3) {
        if (this.mReady.get() == false) goto L9;
        StateMonitorHandler r0 = this.mHandler;
        if (r0 == null) goto L10;
        r0.sendMessage(r0.obtainMessage(4, Long.valueOf(r3)));
        return;
    L10:
        return;
    }

    private void streamEnd(long r3) {
        if (this.mReady.get() == false) goto L9;
        StateMonitorHandler r0 = this.mHandler;
        if (r0 == null) goto L10;
        r0.sendMessage(r0.obtainMessage(8, Long.valueOf(r3)));
        return;
    L10:
        return;
    }

    private void streamStart(long r3, long r5, int r7, int r8, int r9, int r10) {
        if (this.mReady.get() == true) goto L5;
        return;
    L5:
        if (this.mHandler == null) goto L10;
        streamInfo r0 = new streamInfo(this, null);
        r0.mStreamId = r3;
        r0.mGroupId = r5;
        r0.micPos = r7;
        r0.fps = r8;
        r0.bHardDecoder = r9;
        r0.vType = r10;
        StateMonitorHandler r4 = this.mHandler;
        r4.sendMessage(r4.obtainMessage(7, r0));
        return;
    }

    private static int wrapperLocalDecodeId2HiidoDecodeId(int r4) {
        if (r4 == 0) goto L12;
        if (r4 == 1) goto L11;
        if (r4 == 2) goto L10;
        if (r4 == 3) goto L9;
        if (r4 == 4) goto L14;
        return -1;
    L14:
        return 4;
    L9:
        return 2;
    L10:
        return 0;
    L11:
        return 3;
    L12:
        return 1;
    }

    public void NotifyAddView(long r3, int r5, VideoConstant.ViewType r6, String r7) {
        if (this.mReady.get() == true) goto L5;
        return;
    L5:
        if (this.mHandler == null) goto L10;
        ViewState r0 = new ViewState(this, null);
        ViewState.access$4802(r0, r7);
        ViewState.access$4902(r0, r6);
        ViewState.access$5002(r0, r3);
        ViewState.access$5102(r0, r5);
        StateMonitorHandler r4 = this.mHandler;
        r4.sendMessage(r4.obtainMessage(5, r0));
        return;
    }

    public void NotifyConcurrentCheckStatistic(final long r7) {
        if (this.mReady.get() == true) goto L5;
        return;
    L5:
        if (this.mHandler == null) goto L20;
        this.sConcurrentCheckSession.set(true);
        if (Thread.currentThread().getId() != this.mHandler.getLooper().getThread().getId()) goto L10;
        handleConcurrentCheckStatistic(r7);
        return;
    L10:
        final CountDownLatch r0 = new CountDownLatch(1);
        this.mHandler.post(new AnonymousClass8(this, r7, r0));
        r0.await(100, TimeUnit.MILLISECONDS);     // Catch: InterruptedException -> L13
        return;
    L13:
        e = move-exception;
        e.printStackTrace();
        return;
    }

    public void NotifyDecodeDelayFrameCountInfo(long r2, int r4) {
        instance().notifyDecodeDelayFrameCountInfo(r2, r4);
    }

    public void NotifyRefreshPlayerState(final long r6) {
        if (this.mReady.get() == true) goto L5;
        return;
    L5:
        if (this.mHandler == null) goto L14;
        this.sConcurrentCheckSession.set(false);
        if (Thread.currentThread().getId() != this.mHandler.getLooper().getThread().getId()) goto L10;
        handleRefreshPlayerState(r6);
        return;
    L10:
        this.mHandler.post(new AnonymousClass9(this, r6));
        return;
    }

    public void NotifyRemoveView(long r3) {
        if (this.mReady.get() == false) goto L9;
        StateMonitorHandler r0 = this.mHandler;
        if (r0 == null) goto L10;
        r0.sendMessage(r0.obtainMessage(6, Long.valueOf(r3)));
        return;
    L10:
        return;
    }

    public void NotifyRenderFrameRate(long r2, int r4) {
        instance().notifyRenderFrameRate(r2, r4);
    }

    public void deInit() {
    }

    public int getDecodeAverageFpsState(final long r12) {
        final int[] r7 = {0};
        final CountDownLatch r9 = new CountDownLatch(1);
        this.mHandler.post(new AnonymousClass7(this, r12, r7, r9));
        r9.await(100, TimeUnit.MILLISECONDS);     // Catch: InterruptedException -> L5
    L8:
        return r7[0];
    L5:
        e = move-exception;
        e.printStackTrace();
        goto L8
    }

    public void init() {
        n.e(this, "[Stat    ]", "Init.");
    }

    @Override // java.lang.Runnable
    public void run() {
        Looper.prepare();     // Catch: Throwable -> L5
        this.mHandler = new StateMonitorHandler(this, null);     // Catch: Throwable -> L5
        this.mReady.set(true);     // Catch: Throwable -> L5
        Looper.loop();     // Catch: Throwable -> L5
        this.mReady.set(false);     // Catch: Throwable -> L5
    L4:
        n.e(this, "[Stat    ]", "end!!!");
        deInit();
        return;
    L5:
        th = move-exception;
        n.c(this, "[Stat    ]", "end looper exception:" + th.getMessage() + " " + th.toString());     // Catch: Throwable -> L9
    L9:
        th = move-exception;
        n.e(this, "[Stat    ]", "end!!!");
        deInit();
        throw th;
    }
}
