package com.ycloud.svplayer;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.RectF;
import android.media.MediaFormat;
import android.net.Uri;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.PowerManager;
import android.os.SystemClock;
import android.util.Log;
import android.view.Surface;
import android.view.SurfaceHolder;
import com.inmobi.commons.core.configs.CrashConfig;
import com.ycloud.api.common.b;
import com.ycloud.api.common.h;
import com.ycloud.api.process.a;
import com.ycloud.api.process.e;
import com.ycloud.common.d;
import com.ycloud.gpuimagefilter.param.x;
import com.ycloud.mediaprocess.k;
import com.ycloud.svplayer.surface.IPlayerGLManager;
import com.ycloud.svplayer.surface.PlayerGLManager;
import com.ycloud.toolbox.log.c;
import com.yy.base.taskexecutor.hook.f;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
@TargetApi(16)
public class MediaPlayer {
    private static Object mReleaseSyncLock;
    private static final Object mStopSyncLock = null;
    private static Object mSyncPrepareLock;
    private static String[] stateString;
    private int mAVSyncBehavior;
    private MediaExtractor mAudioExtractor;
    private MediaFormat mAudioFormat;
    private long mAudioMinPTS;
    private AudioPlayback mAudioPlayback;
    private int mAudioSessionId;
    private int mAudioStreamType;
    private int mAudioTrackIndex;
    private Bitmap mBackgoundBitmap;
    private int mBackgroundColor;
    private String mBackgroundMusicRhythmPath;
    private int mBackgroundMusicStart;
    private WeakReference<b> mBaseVideoScreenShotRef;
    private int mBufferPercentage;
    private boolean mClockWise;
    private Context mContext;
    private long mCurrentDecoderPosition;
    private State mCurrentState;
    private long mCurrentVideoDecoderPosition;
    private int mCurrentVideoIndex;
    private Decoders mDecoders;
    private boolean mEnableRotate;
    private EventHandler mEventHandler;
    private a mFaceMeshAvatarListener;
    private String mFilterJson;
    private int mFilterSID;
    private IPlayerGLManager mGLManger;
    private long mLastSeekTime;
    private int mLayoutMode;
    private VideoPlayInfo mNextPlayInfo;
    private String mOFModelPath;
    private OnBufferingUpdateListener mOnBufferingUpdateListener;
    private OnCompletionListener mOnCompletionListener;
    private OnErrorListener mOnErrorListener;
    private OnInfoListener mOnInfoListener;
    private OnPreparedListener mOnPreparedListener;
    private OnProgressListener mOnProgresslistener;
    private OnRenderStartListener mOnRenderStartListener;
    private OnSeekCompleteListener mOnSeekCompleteListener;
    private OnSeekListener mOnSeekListener;
    private OnVideoSizeChangedListener mOnVideoSizeChangedListener;
    private String mPath;
    private PlaybackThread mPlaybackThread;
    private PlayerGLManager mPlayerGLManager;
    private long mPlayerId;
    private long mRenderSleepCnt;
    private boolean mRepeatRender;
    private boolean mScreenOnWhilePlaying;
    private float mScreenShotScale;
    private boolean mSeekInTime;
    private SeekMode mSeekMode;
    private long mSeekTargetTime;
    private boolean mSeeking;
    private StandaloneMediaClock mStandaloneMediaClock;
    private boolean mStayAwake;
    private Surface mSurface;
    private SurfaceHolder mSurfaceHolder;
    private String mTAG;
    private List<h> mTransitionList;
    private boolean mUsedForRecordSession;
    private MediaExtractor mVideoExtractor;
    private MediaFormat mVideoFormat;
    private long mVideoMinPTS;
    private int mVideoTrackIndex;
    private int mVideoViewHeight;
    private int mVideoViewWidth;
    private int mViewPortHeight;
    private int mViewPortWidth;
    private float mVolumeLeft;
    private float mVolumeRight;
    private PowerManager.WakeLock mWakeLock;

    public class EventHandler extends Handler {
        final /* synthetic */ MediaPlayer this$0;

        public EventHandler(MediaPlayer r1) {
            this.this$0 = r1;
        }

        @Override // android.os.Handler
        public void handleMessage(Message r5) {
            int r0 = r5.what;
            if (r0 != 100) goto L5;
            c.e(MediaPlayer.access$200(this.this$0), "Error (" + r5.arg1 + "," + r5.arg2 + ")");
            if (MediaPlayer.access$1700(this.this$0) == null) goto L42;
            boolean r6 = MediaPlayer.access$1700(this.this$0).onError(this.this$0, r5.arg1, r5.arg2);
        L44:
            if (MediaPlayer.access$1400(this.this$0) == null) goto L47;
            if (r6 == true) goto L47;
            MediaPlayer.access$1400(this.this$0).onCompletion(this.this$0);
        L47:
            MediaPlayer.access$1500(this.this$0, false);
            return;
        L42:
            r6 = false;
            goto L44
        L5:
            if (r0 == 200) goto L36;
            switch(r0) {
                case 1: goto L31;
                case 2: goto L26;
                case 3: goto L22;
                case 4: goto L16;
                case 5: goto L12;
                case 6: goto L9;
                default: goto L7;
            };
        L7:
            return;
        L12:
            c.l(MediaPlayer.access$200(this.this$0), "onVideoSizeChanged");
            if (MediaPlayer.access$1600(this.this$0) == null) goto L50;
            MediaPlayer.access$1600(this.this$0).onVideoSizeChanged(this.this$0, r5.arg1, r5.arg2);
            return;
        L50:
            return;
        L16:
            c.l(MediaPlayer.access$200(this.this$0), "onSeekComplete");
            if (MediaPlayer.access$1200(this.this$0) == null) goto L19;
            MediaPlayer.access$1200(this.this$0).onSeekComplete(this.this$0);
        L19:
            MediaPlayer.access$1300(this.this$0);
            return;
        L26:
            c.l(MediaPlayer.access$200(this.this$0), "onPlaybackComplete");
            if (MediaPlayer.access$1400(this.this$0) == null) goto L29;
            MediaPlayer.access$1400(this.this$0).onCompletion(this.this$0);
        L29:
            MediaPlayer.access$1500(this.this$0, false);
            return;
        L31:
            c.l(MediaPlayer.access$200(this.this$0), "onPrepared");
            if (MediaPlayer.access$1100(this.this$0) == null) goto L51;
            MediaPlayer.access$1100(this.this$0).onPrepared(this.this$0);
            return;
        L51:
            return;
        L9:
            if (MediaPlayer.access$2100(this.this$0) == null) goto L49;
            MediaPlayer.access$2100(this.this$0).onRenderStart(this.this$0);
            return;
        L49:
            return;
        L22:
            if (MediaPlayer.access$1900(this.this$0) == null) goto L24;
            MediaPlayer.access$1900(this.this$0).onBufferingUpdate(this.this$0, r5.arg1);
        L24:
            MediaPlayer.access$2002(this.this$0, r5.arg1);
            return;
        L36:
            if (MediaPlayer.access$1800(this.this$0) == null) goto L52;
            MediaPlayer.access$1800(this.this$0).onInfo(this.this$0, r5.arg1, r5.arg2);
            return;
        }
    }

    public interface OnBufferingUpdateListener {
        void onBufferingUpdate(MediaPlayer r1, int r2);
    }

    public interface OnCompletionListener {
        void onCompletion(MediaPlayer r1);
    }

    public interface OnErrorListener {
        boolean onError(MediaPlayer r1, int r2, int r3);
    }

    public interface OnInfoListener {
        boolean onInfo(MediaPlayer r1, int r2, int r3);
    }

    public interface OnPreparedListener {
        void onPrepared(MediaPlayer r1);
    }

    public interface OnProgressListener {
        void onProgress(long r1);
    }

    public interface OnRenderStartListener {
        void onRenderStart(MediaPlayer r1);
    }

    public interface OnSeekCompleteListener {
        void onSeekComplete(MediaPlayer r1);
    }

    public interface OnSeekListener {
        void onSeek(MediaPlayer r1);
    }

    public interface OnVideoSizeChangedListener {
        void onVideoSizeChanged(MediaPlayer r1, int r2, int r3);
    }

    private static class PlaybackThread extends HandlerThread implements Handler.Callback {
        private boolean mAVLocked;
        private long mDropFrameCount;
        private Handler mHandler;
        private boolean mLastNeedCatchupAudioFlag;
        private long mLastTime;
        private final WeakReference<MediaPlayer> mMediaPlayer;
        private boolean mPaused;
        private boolean mPlaybackCompleted;
        private double mPlaybackSpeed;
        private boolean mReleasing;
        private boolean mRenderingStarted;
        private String mTAG;
        private FrameInfo mVideoFrameInfo;

        public class ProcessImagesInfo {
            String imageBasePath;
            int imageRate;
            final /* synthetic */ PlaybackThread this$0;

            public ProcessImagesInfo(PlaybackThread r1) {
                this.this$0 = r1;
            }
        }

        public PlaybackThread(MediaPlayer r5, long r6) {
            super(f.f("MediaPlayer(" + r6 + ")#" + PlaybackThread.class.getSimpleName(), "\u200bcom.ycloud.svplayer.MediaPlayer$PlaybackThread"), -16);
            this.mLastNeedCatchupAudioFlag = false;
            this.mLastTime = 0;
            this.mDropFrameCount = 0;
            this.mTAG = "MediaPlayer(" + r6 + ")";
            this.mMediaPlayer = new WeakReference(r5);
            this.mPaused = true;
            this.mReleasing = false;
            this.mRenderingStarted = true;
            this.mAVLocked = false;
            this.mPlaybackCompleted = false;
        }

        static /* synthetic */ void access$100(PlaybackThread r0) {
            r0.release();
        }

        private void loopInternal() throws IOException, InterruptedException {
            MediaPlayer r1 = this.mMediaPlayer.get();
            if (r1 != null) goto L6;
            return;
        L6:
            if (r1.getDecoders().getVideoDecoder() != null) goto L8;
        L22:
            long r7 = SystemClock.elapsedRealtime();
            if (this.mVideoFrameInfo != null) goto L25;
        L27:
            r1.setCurrentDecoderPosition(r1.getDecoders().getCurrentDecodingPTS());
            r1.setCurrentVideoDecoderPosition(r1.getDecoders().getCurrentVideoDecodingPTS());
            if (r1.getDecoders().getVideoDecoder() == null) goto L50;
            FrameInfo r2 = this.mVideoFrameInfo;
            if (r2 == null) goto L50;
            r2.unityPtsUs = com.ycloud.toolbox.transition.b.b(r2.presentationTimeUs, r1.getTransitionList(), r1.getCurrentVideoIndex());
            boolean r3 = renderVideoFrame(this.mVideoFrameInfo);
            if (r1.getAVSyncBehavior() != 1) goto L45;
            if (r3 == false) goto L36;
            this.mDropFrameCount++;
        L36:
            if (this.mLastNeedCatchupAudioFlag == true) goto L40;
            if (r3 == false) goto L40;
            this.mLastTime = System.currentTimeMillis();
        L40:
            if (this.mLastNeedCatchupAudioFlag == false) goto L43;
            if (r3 == true) goto L43;
            c.l(this.mTAG, "catch up cost time " + (System.currentTimeMillis() - this.mLastTime) + " mDropFrameCount " + this.mDropFrameCount);
            this.mLastTime = 0;
            this.mDropFrameCount = 0;
        L43:
            this.mLastNeedCatchupAudioFlag = r3;
        L45:
            if (r1.getOnProgresslistener() == null) goto L47;
            r1.getOnProgresslistener().onProgress(this.mVideoFrameInfo.unityPtsUs / 1000);
        L47:
            this.mVideoFrameInfo = null;
            if (this.mRenderingStarted == false) goto L52;
            this.mRenderingStarted = false;
            r1.getEventHandler().sendMessage(r1.getEventHandler().obtainMessage(CrashConfig.DEFAULT_MAX_NO_OF_LINES, 3, 0));
        L52:
            if (r1.getAudioPlayback() == null) goto L70;
            if (this.mPlaybackSpeed != r1.getStandaloneMediaClock().getSpeed()) goto L59;
            d.d().e();
            if (com.ycloud.api.config.h.L == true) goto L58;
        L62:
            long r4 = r1.getAudioPlayback().getCurrentPresentationTimeUs();
            if (r4 <= AudioPlayback.PTS_NOT_SET) goto L70;
            if (x.d().e() == true) goto L70;
            if (this.mVideoFrameInfo == null) goto L70;
            r1.getStandaloneMediaClock().startAtIncrase(r4);
            goto L70
        L58:
            if (r1.getStandaloneMediaClock().getSpeed() == r1.getAudioPlayback().getPlaybackRate()) goto L62;
        L59:
            this.mPlaybackSpeed = r1.getStandaloneMediaClock().getSpeed();
            if (x.d().e() == true) goto L62;
            r1.getAudioPlayback().setPlaybackSpeed((float) this.mPlaybackSpeed);
        L70:
            if (r1.getDecoders().isEOS() == false) goto L75;
            if (r1.getNextPlayInfo() == null) goto L75;
            r1.setCurrentVideoIndex(r1.getCurrentVideoIndex() + 1);
            MediaPlayer.access$900(r1, r1.getNextPlayInfo());
        L79:
            if (this.mPaused == true) goto L86;
            long r5 = ((long) (10 / r1.getStandaloneMediaClock().getSpeed())) - (SystemClock.elapsedRealtime() - r7);
            if (r5 <= 0) goto L84;
            if (r3 == true) goto L84;
            this.mHandler.sendEmptyMessageDelayed(4, r5);
            return;
        L84:
            this.mHandler.sendEmptyMessage(4);
            return;
        L86:
            return;
        L75:
            if (r1.getDecoders().isEOS() == false) goto L77;
            c.l(this.mTAG, "stopInternal");
            stopInternal();
            this.mPaused = true;
            r1.getEventHandler().sendEmptyMessage(2);
            this.mPlaybackCompleted = true;
            goto L79
        L77:
            this.mVideoFrameInfo = r1.getDecoders().decodeFrame(false);
        L50:
            r3 = false;
            goto L52
        L25:
            if (r1.getStandaloneMediaClock().getOffsetFrom(this.mVideoFrameInfo.presentationTimeUs) <= 60000) goto L27;
        L20:
            r1.getDecoders().decodeAudioFrame();
            this.mHandler.sendEmptyMessageDelayed(4, 10);
            return;
        L8:
            if (this.mVideoFrameInfo != null) goto L22;
            r1.getDecoders().getVideoDecoder().mLastExtractorSampleTime = -2;
            boolean r6 = r1.getDecoders().needSeekCorrect();
            this.mVideoFrameInfo = r1.getDecoders().decodeFrame(false);
            if (r6 == false) goto L17;
            if (r1.getDecoders().needSeekCorrect() == true) goto L17;
            if (r1.getLastSeekTime() == (-1)) goto L17;
            r1.getStandaloneMediaClock().startAt(r1.getDecoders().getCurrentVideoDecodingPTS());
            r1.setLastSeekTime(-1);
        L17:
            if (this.mVideoFrameInfo != null) goto L22;
            if (r1.getDecoders().isEOS() == true) goto L22;
            goto L20
        }

        private void pauseInternal() {
            pauseInternal(false);
        }

        private void pauseInternal(boolean r7) {
            MediaPlayer r0 = this.mMediaPlayer.get();
            if (r0 != null) goto L5;
            return;
        L5:
            this.mHandler.removeMessages(4);
            if (r0.getAudioPlayback() == null) goto L11;
            if (r7 == false) goto L9;
            this.mHandler.sendEmptyMessageDelayed(7, ((r0.getAudioPlayback().getQueueBufferTimeUs() + r0.getAudioPlayback().getPlaybackBufferTimeUs()) / 1000) + 1);
            return;
        L9:
            r0.getAudioPlayback().pause(false);
            return;
        }

        private void pauseInternalAudio() {
            MediaPlayer r0 = this.mMediaPlayer.get();
            if (r0 != null) goto L6;
            return;
        L6:
            if (r0.getAudioPlayback() == null) goto L9;
            r0.getAudioPlayback().pause();
            return;
        }

        private void playInternal() throws IOException, InterruptedException {
            c.l(this.mTAG, "playInternal");
            MediaPlayer r0 = this.mMediaPlayer.get();
            if (r0 != null) goto L5;
            return;
        L5:
            stopRepeatRenderInternal();
            if (r0.getDecoders().getVideoDecoder() == null) goto L9;
            c.l(this.mTAG, "reset videoDecoder last extract sample time.");
            r0.getDecoders().getVideoDecoder().mLastExtractorSampleTime = -2;
            r0.setSeekTargetTime(-1);
        L9:
            if (this.mPlaybackCompleted == false) goto L15;
            r0.setCurrentDecoderPosition(0);
            r0.setCurrentVideoDecoderPosition(0);
            r0.setCurrentVideoIndex(0);
            if (r0.getTransitionList() == null) goto L13;
            com.ycloud.toolbox.transition.a r4 = new com.ycloud.toolbox.transition.a();
            r4.a = 0;
            r4.c = 0;
            r4.b = 0;
            MediaPlayer.access$800(r0, MediaPlayer.access$500(r0, new UriSource(r0.getContext(), Uri.parse(r0.getTransitionList().get(r0.getCurrentVideoIndex()).a)), (int) r0.getTransitionList().get(r0.getCurrentVideoIndex()).c), r4);
        L14:
            this.mPlaybackCompleted = false;
            c.l(this.mTAG, "mAudioMinPTS:" + r0.getAudioMinPTS() + ", mVideoMinPTS" + r0.getVideoMinPTS());
            goto L15
        L13:
            r0.getDecoders().seekTo(SeekMode.FAST_TO_PREVIOUS_SYNC, 0);
            r0.getDecoders().renderFrames();
        L15:
            r0.getStandaloneMediaClock().startAt(r0.getDecoders().getCurrentVideoDecodingPTS());
            d.d().e();
            if (com.ycloud.api.config.h.L == false) goto L25;
            if (r0.getTransitionList() != null) goto L25;
            if (r0.getDecoders().getCurrentVideoDecodingPTS() == 0) goto L25;
            if (r0.getCurrentDecoderPosition() != 0) goto L25;
            r0.getStandaloneMediaClock().startAt(0);
        L25:
            if (r0.getAudioPlayback() == null) goto L27;
            this.mHandler.removeMessages(7);
            r0.getAudioPlayback().play();
        L27:
            this.mPlaybackSpeed = r0.getStandaloneMediaClock().getSpeed();
            if (r0.getAudioPlayback() != null) goto L30;
        L32:
            this.mHandler.removeMessages(4);
            loopInternal();
            return;
        L30:
            if (x.d().e() == true) goto L32;
            r0.getAudioPlayback().setPlaybackSpeed((float) this.mPlaybackSpeed);
            goto L32
        }

        private void prepareInternal() {
            c.l(this.mTAG, "prepareInternal");
            MediaPlayer r0 = this.mMediaPlayer.get();
            if (r0 != null) goto L26;
            return;
        L26:
            MediaPlayer.access$600(r0);     // Catch: IllegalArgumentException -> L8 IllegalStateException -> L10 IOException -> L13
            r0.setCurrentState(State.PREPARED);     // Catch: IllegalArgumentException -> L8 IllegalStateException -> L10 IOException -> L13
            r0.getEventHandler().sendEmptyMessage(1);     // Catch: IllegalArgumentException -> L8 IllegalStateException -> L10 IOException -> L13
        L16:
            Object r1 = MediaPlayer.access$700();
            monitor-enter(r1);
            MediaPlayer.access$700().notify();     // Catch: Throwable -> L21
            monitor-exit(r1);     // Catch: Throwable -> L21
            return;
        L21:
            th = move-exception;
            throw th;
        L13:
            e = move-exception;
            c.f(this.mTAG, "prepareAsync() failed: cannot decode stream(s)", new Object[]{e});
            r0.getEventHandler().sendMessage(r0.getEventHandler().obtainMessage(100, 1, -1004));
        L15:
            releaseInternal();
        L8:
            e = move-exception;
            c.f(this.mTAG, "prepareAsync() failed: surface might be gone", new Object[]{e});
        L12:
            r0.getEventHandler().sendMessage(r0.getEventHandler().obtainMessage(100, 1, 0));
        L10:
            e = move-exception;
            c.f(this.mTAG, "prepareAsync() failed: something is in a wrong state", new Object[]{e});
            goto L12
        }

        private void release() {
            if (isAlive() == true) goto L6;
            c.l(this.mTAG, "release is not in active");
            return;
        L6:
            c.l(this.mTAG, "release set mReleasing is true");
            this.mPaused = true;
            this.mReleasing = true;
            this.mHandler.sendEmptyMessage(6);
        }

        private void releaseInternal() {
            c.l(this.mTAG, "releaseInternal begin");
            MediaPlayer r0 = this.mMediaPlayer.get();
            if (r0 != null) goto L6;
            return;
        L6:
            if (r0.getDecoders() == null) goto L16;
            if (this.mVideoFrameInfo == null) goto L16;
            c.l(this.mTAG, "releaseFrame 1: " + this.mVideoFrameInfo);
            r0.getDecoders().getVideoDecoder().releaseFrame(this.mVideoFrameInfo);     // Catch: IllegalStateException -> L12
        L14:
            c.l(this.mTAG, "releaseFrame 2: " + this.mVideoFrameInfo);
            this.mVideoFrameInfo = null;
        L12:
            e = move-exception;
            r0.getDecoders().getVideoDecoder().releaseFrameInfo(this.mVideoFrameInfo);
            e.printStackTrace();
            c.d(this.mTAG, "decoder releaseInternal, releaseFrame IllegalStateException" + e.getMessage());
        L16:
            if (r0.getDecoders() == null) goto L19;
            c.l(this.mTAG, "releaseDecoder 1.");
            r0.getDecoders().release();
            c.l(this.mTAG, "releaseDecoder 2.");
        L19:
            if (r0.getAudioPlayback() == null) goto L21;
            c.l(this.mTAG, "stopAndRelease 1.");
            r0.getAudioPlayback().stopAndRelease();
            c.l(this.mTAG, "stopAndRelease 2.");
        L21:
            boolean r3 = true;
            if (r0.getAudioExtractor() == null) goto L24;
            boolean r1 = true;
        L26:
            if (r0.getAudioExtractor() != r0.getVideoExtractor()) goto L30;
            r3 = false;
        L30:
            if ((r1 & r3) == false) goto L33;
            c.l(this.mTAG, "audioExtractor release 1.");
            r0.getAudioExtractor().release();
            c.l(this.mTAG, "audioExtractor release 2.");
        L33:
            if (r0.getVideoExtractor() == null) goto L36;
            c.l(this.mTAG, "videoExtractor release 1.");
            r0.getVideoExtractor().release();
            c.l(this.mTAG, "videoExtractor release 2.");
        L36:
            if (r0.getPlayerGLManager() == null) goto L38;
            c.l(this.mTAG, "PlayerGLManager release 1.");
            r0.getPlayerGLManager().release();
            c.l(this.mTAG, "PlayerGLManager release 2.");
            r0.setPlayerGLManager(null);
        L38:
            r0.setSurface(null);
            r0.setSurfaceHolder(null);
            c.l(this.mTAG, "interrupt and quit to avoid all further execution of messages in the queue and exit");
            interrupt();
            quit();
            c.l(this.mTAG, "PlaybackThread destroyed");
            Object r2 = MediaPlayer.access$1000();
            monitor-enter(r2);
            c.l(this.mTAG, "releaseInternal mReleaseSyncLock notify");     // Catch: Throwable -> L43
            MediaPlayer.access$1000().notify();     // Catch: Throwable -> L43
            monitor-exit(r2);     // Catch: Throwable -> L43
            return;
        L43:
            th = move-exception;
            throw th;
        L24:
            r1 = false;
            goto L26
        }

        private void renderLastFrameInternal() {
            MediaPlayer r0 = this.mMediaPlayer.get();
            if (r0 != null) goto L5;
            return;
        L5:
            this.mHandler.removeMessages(12);
            if (r0.getPlayerGLManager() == null) goto L9;
            r0.getPlayerGLManager().renderLastFrame();
            return;
        }

        private boolean renderVideoFrame(FrameInfo r10) throws InterruptedException {
            MediaPlayer r0 = this.mMediaPlayer.get();
            if (r0 != null) goto L6;
            return false;
        L6:
            if (r10.endOfStream == false) goto L9;
            r0.getDecoders().getVideoDecoder().dismissFrame(r10);
            return false;
        L9:
            long r2 = r0.getStandaloneMediaClock().getOffsetFrom(r10.presentationTimeUs);
            if (r2 >= (-1000)) goto L18;
            r0.getEventHandler().sendMessage(r0.getEventHandler().obtainMessage(CrashConfig.DEFAULT_MAX_NO_OF_LINES, 700, 0));
            if (r0.getAVSyncBehavior() != 1) goto L18;
            if (r2 >= (-30000)) goto L18;
            c.l(this.mTAG, "dismiss video frame for catch up playback");
            r0.getDecoders().getVideoDecoder().dismissFrame(r10);
            return true;
        L18:
            if (r10.representationChanged == false) goto L21;
            IVideoDecoder r4 = (IVideoDecoder) r0.getDecoders().getVideoDecoder();
            r0.getEventHandler().sendMessage(r0.getEventHandler().obtainMessage(5, r4.getVideoWidth(), r4.getVideoHeight()));
        L21:
            if (r2 <= 5000) goto L23;
            r0.setRenderSleepCnt(r0.getRenderSleepCnt() + 1);
            Thread.sleep(r2 / 1000);
        L23:
            r0.getDecoders().renderVideoFrame(r10, r0.getTransitionList());
            return false;
        }

        private void repeatRenderInternal() {
            MediaPlayer r0 = this.mMediaPlayer.get();
            if (r0 != null) goto L5;
            return;
        L5:
            this.mHandler.removeMessages(10);
            if (r0.getPlayerGLManager() == null) goto L9;
            r0.getPlayerGLManager().repeatRenderFrame();
            return;
        }

        private void seekInternal(long r10) throws IOException, InterruptedException {
            c.l(this.mTAG, "seekInternal:" + r10);
            MediaPlayer r0 = this.mMediaPlayer.get();
            if (r0 != null) goto L5;
            return;
        L5:
            this.mPlaybackCompleted = false;
            if (this.mVideoFrameInfo == null) goto L9;
            r0.getDecoders().getVideoDecoder().dismissFrame(this.mVideoFrameInfo);
            this.mVideoFrameInfo = null;
        L9:
            if (r0.getAudioPlayback() == null) goto L12;
            r0.getAudioPlayback().pause(true);
        L12:
            if (r0.getAudioPlayback() == null) goto L15;
            r0.getAudioPlayback().seek(r10);
        L15:
            if (r0.getTransitionList() == null) goto L26;
            com.ycloud.toolbox.transition.a r2 = com.ycloud.toolbox.transition.b.c(r10, r0.getTransitionList());
            if (r2.a == r0.getCurrentVideoIndex()) goto L19;
            r0.setCurrentVideoIndex(r2.a);
            MediaPlayer.access$800(r0, MediaPlayer.access$500(r0, new UriSource(r0.getContext(), Uri.parse(r0.getTransitionList().get(r2.a).a)), (int) r2.b), r2);
        L34:
            r0.getDecoders().setCurrentVideoDecodingPTS(r10);
            r0.getStandaloneMediaClock().startAt(r0.getDecoders().getCurrentVideoDecodingPTS());
            boolean r3 = this.mHandler.hasMessages(5);
            if (r3 == true) goto L37;
        L39:
            r0.getDecoders().renderFrames();
        L41:
            if (r0.getDecoders().needSeekCorrect() == false) goto L43;
            r0.setLastSeekTime(r10);
        L43:
            if (r3 == true) goto L48;
            r0.setCurrentDecoderPosition(r0.getDecoders().getCurrentDecodingPTS());
            r0.setCurrentVideoDecoderPosition(r0.getDecoders().getCurrentVideoDecodingPTS());
            r0.setSeeking(false);
            this.mAVLocked = false;
            r0.getEventHandler().sendEmptyMessage(4);
            if (this.mPaused == true) goto L49;
            playInternal();
            return;
        L49:
            return;
        L48:
            return;
        L37:
            if (r0.isSeekInTime() == true) goto L39;
            r0.getDecoders().dismissFrames();
            goto L41
        L19:
            if (r0.getDecoders().getVideoDecoderForTransition() == null) goto L21;
            r0.getDecoders().getVideoDecoderForTransition().seekTo(r0.getSeekMode(), r2.c);
        L21:
            FrameInfo r4 = r0.getDecoders().seekTo(r0.getSeekMode(), r2.b);
            r4.unityPtsUs = com.ycloud.toolbox.transition.b.b(r4.presentationTimeUs, r0.getTransitionList(), r0.getCurrentVideoIndex());
            r4.needDrawImage = true;
            if (r2.c == (-1)) goto L34;
            r4.drawWithTwoSurface = true;
            goto L34
        L26:
            if (x.d().e() == false) goto L33;
            AudioDecoder r5 = r0.getDecoders().getAudioDecoder();
            if (r5 == null) goto L30;
            r5.seekTo(r0.getSeekMode(), r10);
        L30:
            MediaDecoder r6 = r0.getDecoders().getVideoDecoder();
            if (r6 == null) goto L34;
            r6.seekTo(r0.getSeekMode(), ((long) x.d().a(r10 / 1000)) * 1000);
            goto L34
        L33:
            r0.getDecoders().seekTo(r0.getSeekMode(), r10);
            goto L34
        }

        private void setVideoFilterInternal(k r5) throws IOException {
            MediaPlayer r0 = this.mMediaPlayer.get();
            if (r0 != null) goto L5;
            return;
        L5:
            MediaDecoder r1 = r0.getDecoders().getVideoDecoder();
            if (r1 != null) goto L8;
        L10:
            r0.setTransitionList(r5.d());
            r0.setCurrentVideoIndex(0);
            int r6 = r0.getCurrentVideoIndex() + 1;
            if (r0.getTransitionList() != null) goto L13;
        L15:
            VideoPlayInfo r7 = null;
        L16:
            r0.setNextPlayInfo(r7);
            if (r0.getNextPlayInfo() == null) goto L20;
            VideoDecoderWithEGL r8 = new VideoDecoderWithEGL(r0.getNextPlayInfo().mVideoExtractor, r0.getNextPlayInfo().mVideoTrackIndex, r0.getPlayerGLManager());
            r0.getDecoders().addVideoDecoderForTransition(r8);
            return;
        L20:
            return;
        L13:
            if (r6 >= r0.getTransitionList().size()) goto L15;
            r7 = MediaPlayer.access$500(r0, new UriSource(r0.getContext(), Uri.parse(r0.getTransitionList().get(r6).a)), (int) ((r0.getTransitionList().get(r6).c * 1000.0f) * 1000.0f));
            goto L16
        L8:
            if ((r1 instanceof VideoDecoderWithEGL) == false) goto L10;
            ((VideoDecoderWithEGL) r1).setVideoFilter(r5);
            goto L10
        }

        private void stopInternal() {
            MediaPlayer r0 = this.mMediaPlayer.get();
            if (r0 != null) goto L5;
            return;
        L5:
            this.mHandler.removeMessages(4);
            if (r0.getAudioPlayback() == null) goto L9;
            r0.getAudioPlayback().stop();
            return;
        }

        private void stopRepeatRenderInternal() {
            MediaPlayer r0 = this.mMediaPlayer.get();
            if (r0 != null) goto L5;
            return;
        L5:
            this.mHandler.removeMessages(10);
            if (r0.getPlayerGLManager() == null) goto L9;
            r0.getPlayerGLManager().stopRepeatRenderFrame();
            return;
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message r9) {
            MediaPlayer r0 = this.mMediaPlayer.get();
            if (r0 != null) goto L56;
            return true;
        L56:
        L42:
            e = move-exception;
            c.d(this.mTAG, "decoder error, codec can not be created" + e.getMessage());
            r0.getEventHandler().sendMessage(r0.getEventHandler().obtainMessage(100, 1, -1004));
        L54:
            releaseInternal();     // Catch: Exception -> L51
        L53:
            return true;
        L51:
            e = move-exception;
            e.printStackTrace();
            c.d(this.mTAG, "decoder error,releaseInternal fail,msg:" + r9.what + ":" + e.getMessage());
        L44:
            e = move-exception;
            e.printStackTrace();
            c.d(this.mTAG, "decoder error, too many instances?" + e.getMessage());
        L48:
            r0.getEventHandler().sendMessage(r0.getEventHandler().obtainMessage(100, 1, 0));
        L46:
            e = move-exception;
            c.l(this.mTAG, "decoder interrupted" + e.toString());
            goto L48
        L7:
            if (this.mReleasing == false) goto L14;
            if (9 != r9.what) goto L11;
            c.l(this.mTAG, "handleMessage mReleasing is true and mgs is PLAYBACK_PROCESS_IMAGES");     // Catch: IOException -> L42 IllegalStateException -> L44 InterruptedException -> L46
            processImagesInternal((ProcessImagesInfo) r9.obj);     // Catch: IOException -> L42 IllegalStateException -> L44 InterruptedException -> L46
        L11:
            releaseInternal();     // Catch: IOException -> L42 IllegalStateException -> L44 InterruptedException -> L46
            return true;
        L14:
            switch(r9.what) {
                case 1: goto L38;
                case 2: goto L36;
                case 3: goto L34;
                case 4: goto L32;
                case 5: goto L30;
                case 6: goto L28;
                case 7: goto L26;
                case 8: goto L24;
                case 9: goto L22;
                case 10: goto L20;
                case 11: goto L18;
                case 12: goto L16;
                default: goto L40;
            };     // Catch: IOException -> L42 IllegalStateException -> L44 InterruptedException -> L46
        L16:
            renderLastFrameInternal();     // Catch: IOException -> L42 IllegalStateException -> L44 InterruptedException -> L46
            return true;
        L18:
            stopRepeatRenderInternal();     // Catch: IOException -> L42 IllegalStateException -> L44 InterruptedException -> L46
            return true;
        L20:
            repeatRenderInternal();     // Catch: IOException -> L42 IllegalStateException -> L44 InterruptedException -> L46
            return true;
        L22:
            processImagesInternal((ProcessImagesInfo) r9.obj);     // Catch: IOException -> L42 IllegalStateException -> L44 InterruptedException -> L46
            return true;
        L24:
            setVideoFilterInternal((k) r9.obj);     // Catch: IOException -> L42 IllegalStateException -> L44 InterruptedException -> L46
            return true;
        L26:
            pauseInternalAudio();     // Catch: IOException -> L42 IllegalStateException -> L44 InterruptedException -> L46
            return true;
        L28:
            releaseInternal();     // Catch: IOException -> L42 IllegalStateException -> L44 InterruptedException -> L46
            return true;
        L30:
            seekInternal(((Long) r9.obj).longValue());     // Catch: IOException -> L42 IllegalStateException -> L44 InterruptedException -> L46
            return true;
        L32:
            loopInternal();     // Catch: IOException -> L42 IllegalStateException -> L44 InterruptedException -> L46
            return true;
        L34:
            pauseInternal();     // Catch: IOException -> L42 IllegalStateException -> L44 InterruptedException -> L46
            return true;
        L36:
            playInternal();     // Catch: IOException -> L42 IllegalStateException -> L44 InterruptedException -> L46
            return true;
        L38:
            prepareInternal();     // Catch: IOException -> L42 IllegalStateException -> L44 InterruptedException -> L46
            return true;
        L40:
            c.l(this.mTAG, "unknown/invalid message");     // Catch: IOException -> L42 IllegalStateException -> L44 InterruptedException -> L46
            return false;
        }

        public boolean isPaused() {
            return this.mPaused;
        }

        public void pause() {
            this.mPaused = true;
            this.mHandler.sendEmptyMessage(3);
        }

        public void play() {
            int r0 = 0;
            this.mPaused = false;
            MediaPlayer r1 = this.mMediaPlayer.get();
            if (r1 != null) goto L6;
            return;
        L6:
            if (r1.getCurrentPosition() == 0) goto L8;
            r0 = 20;
        L8:
            this.mHandler.sendEmptyMessageDelayed(2, r0);
        }

        public void prepare() {
            this.mHandler.sendEmptyMessage(1);
        }

        public void processImages(String r2, int r3) {
            ProcessImagesInfo r0 = new ProcessImagesInfo(this);
            r0.imageBasePath = r2;
            r0.imageRate = r3;
            c.l(this.mTAG, "processImagesMessage PLAYBACK_PROCESS_IMAGES");
            Handler r4 = this.mHandler;
            r4.sendMessage(r4.obtainMessage(9, r0));
        }

        public void processImagesInternal(ProcessImagesInfo r3) {
            MediaPlayer r0 = this.mMediaPlayer.get();
            if (r0 != null) goto L5;
            return;
        L5:
            IVideoDecoder r1 = (IVideoDecoder) r0.getDecoders().getVideoDecoder();
            if (r1 != null) goto L8;
            return;
        L8:
            if ((r1 instanceof VideoDecoderWithEGL) == false) goto L12;
            ((VideoDecoderWithEGL) r1).processImages(r3.imageBasePath, r3.imageRate);
            return;
        }

        public void renderLastFrame() {
            this.mPaused = true;
            this.mHandler.sendEmptyMessage(12);
        }

        public void seekTo(long r3) {
            this.mHandler.removeMessages(5);
            this.mHandler.obtainMessage(5, Long.valueOf(r3)).sendToTarget();
        }

        public void setVideoFilter(k r3) {
            Handler r0 = this.mHandler;
            r0.sendMessage(r0.obtainMessage(8, r3));
        }

        @Override // java.lang.Thread
        public synchronized void start() {
            monitor-enter(this);
            super.start();     // Catch: Throwable -> L6
            this.mHandler = new Handler(getLooper(), this);     // Catch: Throwable -> L6
            c.l(this.mTAG, "PlaybackThread started");     // Catch: Throwable -> L6
            monitor-exit(this);
            return;
        L6:
            th = move-exception;
            throw th;
        }

        public void startRepeatRender() {
            this.mPaused = true;
            this.mHandler.sendEmptyMessage(3);
            this.mHandler.sendEmptyMessage(10);
        }

        public void stopRepeatRender() {
            this.mHandler.sendEmptyMessage(11);
        }
    }

    public static final enum SeekMode extends Enum<SeekMode> {
        private static final /* synthetic */ SeekMode[] $VALUES = null;
        public static final SeekMode EXACT = null;
        public static final SeekMode FAST_TO_CLOSEST_SYNC = null;
        public static final SeekMode FAST_TO_NEXT_SYNC = null;
        public static final SeekMode FAST_TO_PREVIOUS_SYNC = null;
        public static final SeekMode PRECISE = null;
        private int baseSeekMode;

        static {
            SeekMode r0 = new SeekMode("FAST_TO_PREVIOUS_SYNC", 0, 0);
            FAST_TO_PREVIOUS_SYNC = r0;
            SeekMode r1 = new SeekMode("FAST_TO_NEXT_SYNC", 1, 1);
            FAST_TO_NEXT_SYNC = r1;
            SeekMode r3 = new SeekMode("FAST_TO_CLOSEST_SYNC", 2, 2);
            FAST_TO_CLOSEST_SYNC = r3;
            SeekMode r5 = new SeekMode("PRECISE", 3, 0);
            PRECISE = r5;
            SeekMode r7 = new SeekMode("EXACT", 4, 0);
            EXACT = r7;
            $VALUES = new SeekMode[]{r0, r1, r3, r5, r7};
        }

        private SeekMode(String r1, int r2, int r3) {
            super(r1, r2);
            this.baseSeekMode = r3;
        }

        public static SeekMode valueOf(String r1) {
            return (SeekMode) Enum.valueOf(SeekMode.class, r1);
        }

        public static SeekMode[] values() {
            return (SeekMode[]) $VALUES.clone();
        }

        public int getBaseSeekMode() {
            return this.baseSeekMode;
        }
    }

    public static final enum State extends Enum<State> {
        private static final /* synthetic */ State[] $VALUES = null;
        public static final State ERROR = null;
        public static final State IDLE = null;
        public static final State INITIALIZED = null;
        public static final State PREPARED = null;
        public static final State PREPARING = null;
        public static final State RELEASED = null;
        public static final State RELEASING = null;
        public static final State STOPPED = null;

        static {
            State r0 = new State("IDLE", 0);
            IDLE = r0;
            State r1 = new State("INITIALIZED", 1);
            INITIALIZED = r1;
            State r3 = new State("PREPARING", 2);
            PREPARING = r3;
            State r5 = new State("PREPARED", 3);
            PREPARED = r5;
            State r7 = new State("STOPPED", 4);
            STOPPED = r7;
            State r9 = new State("RELEASING", 5);
            RELEASING = r9;
            State r11 = new State("RELEASED", 6);
            RELEASED = r11;
            State r13 = new State("ERROR", 7);
            ERROR = r13;
            $VALUES = new State[]{r0, r1, r3, r5, r7, r9, r11, r13};
        }

        private State(String r1, int r2) {
            super(r1, r2);
        }

        public static State valueOf(String r1) {
            return (State) Enum.valueOf(State.class, r1);
        }

        public static State[] values() {
            return (State[]) $VALUES.clone();
        }
    }

    public static class VideoPlayInfo {
        MediaExtractor mAudioExtractor;
        MediaFormat mAudioFormat;
        long mAudioMinPTS;
        int mAudioTrackIndex;
        int mSeekPosition;
        MediaExtractor mVideoExtractor;
        MediaFormat mVideoFormat;
        long mVideoMinPTS;
        int mVideoTrackIndex;

        public VideoPlayInfo() {
        }
    }

    static {
        mStopSyncLock = new Object();
        mReleaseSyncLock = new Object();
        mSyncPrepareLock = new Object();
        stateString = new String[]{"IDLE", "INITIALIZED", "PREPARING", "PREPARED", "STOPPED", "RELEASING", "RELEASED", "ERROR"};
    }

    public MediaPlayer(Context r6, long r7) {
        this.mSeekInTime = true;
        this.mLastSeekTime = -1;
        this.mBaseVideoScreenShotRef = new WeakReference(null);
        this.mScreenShotScale = 1.0f;
        this.mSeekMode = SeekMode.FAST_TO_NEXT_SYNC;
        this.mLayoutMode = 0;
        this.mEnableRotate = false;
        this.mClockWise = false;
        this.mBackgroundColor = -1;
        this.mBackgoundBitmap = null;
        this.mVolumeLeft = 1.0f;
        this.mVolumeRight = 1.0f;
        this.mWakeLock = null;
        this.mFilterSID = -1;
        this.mRenderSleepCnt = 0;
        this.mBackgroundMusicRhythmPath = null;
        this.mBackgroundMusicStart = 0;
        this.mUsedForRecordSession = false;
        this.mGLManger = null;
        this.mAVSyncBehavior = 0;
        this.mOFModelPath = null;
        this.mFaceMeshAvatarListener = null;
        this.mPlaybackThread = null;
        this.mTAG = "MediaPlayer(playerid=" + r7 + ")";
        this.mPlayerId = r7;
        setEventHandler(new EventHandler(this));
        setStandaloneMediaClock(new StandaloneMediaClock());
        this.mCurrentState = State.IDLE;
        this.mAudioSessionId = 0;
        this.mAudioStreamType = 3;
        setContext(r6);
        com.ycloud.facedetection.a.j();
        this.mRepeatRender = false;
    }

    static /* synthetic */ void access$000(MediaPlayer r0) {
        r0.doRelease();
    }

    static /* synthetic */ Object access$1000() {
        return mReleaseSyncLock;
    }

    static /* synthetic */ OnPreparedListener access$1100(MediaPlayer r0) {
        return r0.mOnPreparedListener;
    }

    static /* synthetic */ OnSeekCompleteListener access$1200(MediaPlayer r0) {
        return r0.mOnSeekCompleteListener;
    }

    static /* synthetic */ void access$1300(MediaPlayer r0) {
        r0.doTakeScreenShot();
    }

    static /* synthetic */ OnCompletionListener access$1400(MediaPlayer r0) {
        return r0.mOnCompletionListener;
    }

    static /* synthetic */ void access$1500(MediaPlayer r0, boolean r1) {
        r0.stayAwake(r1);
    }

    static /* synthetic */ OnVideoSizeChangedListener access$1600(MediaPlayer r0) {
        return r0.mOnVideoSizeChangedListener;
    }

    static /* synthetic */ OnErrorListener access$1700(MediaPlayer r0) {
        return r0.mOnErrorListener;
    }

    static /* synthetic */ OnInfoListener access$1800(MediaPlayer r0) {
        return r0.mOnInfoListener;
    }

    static /* synthetic */ OnBufferingUpdateListener access$1900(MediaPlayer r0) {
        return r0.mOnBufferingUpdateListener;
    }

    static /* synthetic */ String access$200(MediaPlayer r0) {
        return r0.mTAG;
    }

    static /* synthetic */ int access$2002(MediaPlayer r0, int r1) {
        r0.mBufferPercentage = r1;
        return r1;
    }

    static /* synthetic */ OnRenderStartListener access$2100(MediaPlayer r0) {
        return r0.mOnRenderStartListener;
    }

    static /* synthetic */ WeakReference access$300(MediaPlayer r0) {
        return r0.mBaseVideoScreenShotRef;
    }

    static /* synthetic */ WeakReference access$302(MediaPlayer r0, WeakReference r1) {
        r0.mBaseVideoScreenShotRef = r1;
        return r1;
    }

    static /* synthetic */ float access$400(MediaPlayer r0) {
        return r0.mScreenShotScale;
    }

    static /* synthetic */ VideoPlayInfo access$500(MediaPlayer r0, MediaSource r1, int r2) throws IOException {
        return r0.getVideoPlayInfo(r1, r2);
    }

    static /* synthetic */ void access$600(MediaPlayer r0) throws IOException, IllegalStateException {
        r0.prepareInternal();
    }

    static /* synthetic */ Object access$700() {
        return mSyncPrepareLock;
    }

    static /* synthetic */ void access$800(MediaPlayer r0, VideoPlayInfo r1, com.ycloud.toolbox.transition.a r2) throws IOException {
        r0.initParamsAndSeekEx(r1, r2);
    }

    static /* synthetic */ void access$900(MediaPlayer r0, VideoPlayInfo r1) throws IOException {
        r0.initParamsAndSeek(r1);
    }

    private void doRelease() {
        c.l(this.mTAG, "MediaPlayer.release begin,  currentState=" + this.mCurrentState);
        State r0 = this.mCurrentState;
        State r1 = State.RELEASING;
        if (r0 != r1) goto L5;
        return;
    L5:
        if (r0 == State.RELEASED) goto L35;
        setCurrentState(r1);
        if (this.mPlaybackThread == null) goto L21;
        Object r2 = mReleaseSyncLock;
        monitor-enter(r2);
        PlaybackThread.access$100(this.mPlaybackThread);     // Catch: Throwable -> L13 InterruptedException -> L15
        this.mPlaybackThread = null;     // Catch: Throwable -> L13 InterruptedException -> L15
        c.l(this.mTAG, "release mReleaseSyncLock wait");     // Catch: Throwable -> L13 InterruptedException -> L15
        mReleaseSyncLock.wait();     // Catch: Throwable -> L13 InterruptedException -> L15
        c.l(this.mTAG, "release mReleaseSyncLock awake");     // Catch: Throwable -> L13 InterruptedException -> L15
    L17:
        monitor-exit(r2);     // Catch: Throwable -> L13
        goto L21
    L13:
        th = move-exception;
        throw th;
    L15:
        e = move-exception;
        c.d(this.mTAG, e.getMessage());     // Catch: Throwable -> L13
    L21:
        this.mOnRenderStartListener = null;
        setContext(null);
        stayAwake(false);
        com.ycloud.facedetection.a.i();
        setCurrentState(State.RELEASED);
        c.l(this.mTAG, "MediaPlayer.release end");
        Object r3 = mStopSyncLock;
        monitor-enter(r3);
        c.l(this.mTAG, "notifyAll PlayerThread Exit. ");     // Catch: Throwable -> L26
        r3.notifyAll();     // Catch: Throwable -> L26
        monitor-exit(r3);     // Catch: Throwable -> L26
        return;
    L26:
        th = move-exception;
        throw th;
    }

    private void doTakeScreenShot() {
        if (this.mPlaybackThread == null) goto L6;
        c.l(this.mTAG, " StartRotate isPaused: true .");
        f.h(new f(new AnonymousClass3(this), "\u200bcom.ycloud.svplayer.MediaPlayer", "com.ycloud.svplayer.MediaPlayer#doTakeScreenShot"), "\u200bcom.ycloud.svplayer.MediaPlayer").start();
        return;
    }

    private int getTrackIndex(MediaExtractor r6, String r7) {
        if (r6 != null) goto L5;
        return -1;
    L5:
        int r1 = 0;
    L7:
        if (r1 >= r6.getTrackCount()) goto L14;
        MediaFormat r2 = r6.getTrackFormat(r1);
        if (r2 == null) goto L13;
        c.l(this.mTAG, r2.toString());
        if (r2.getString("mime").startsWith(r7) == false) goto L13;
        return r1;
    L13:
        r1 = r1 + 1;
        goto L7
    L14:
        return -1;
    }

    private VideoPlayInfo getVideoPlayInfo(MediaSource r7, int r8) throws IOException {
        VideoPlayInfo r0 = new VideoPlayInfo();
        if (this.mUsedForRecordSession == false) goto L5;
    L7:
        r0.mVideoExtractor = r7.getVideoExtractor();
        MediaExtractor r9 = r7.getAudioExtractor();
    L8:
        r0.mAudioExtractor = r9;
        MediaExtractor r10 = r0.mVideoExtractor;
        if (r10 != null) goto L11;
    L13:
        r0.mVideoTrackIndex = getTrackIndex(r10, "video/");
        r0.mAudioTrackIndex = getTrackIndex(r0.mAudioExtractor, "audio/");
        int r11 = r0.mVideoTrackIndex;
        if (r11 == (-1)) goto L18;
        r0.mVideoExtractor.selectTrack(r11);
        r0.mVideoFormat = r0.mVideoExtractor.getTrackFormat(r0.mVideoTrackIndex);
        r0.mVideoMinPTS = r0.mVideoExtractor.getSampleTime();
        if (d.d().w() == false) goto L18;
        r0.mVideoMinPTS = 0;
    L18:
        int r12 = r0.mAudioTrackIndex;
        if (r12 == (-1)) goto L23;
        r0.mAudioExtractor.selectTrack(r12);
        r0.mAudioFormat = r0.mAudioExtractor.getTrackFormat(r0.mAudioTrackIndex);
        r0.mAudioMinPTS = r0.mAudioExtractor.getSampleTime();
        if (d.d().w() == false) goto L23;
        r0.mAudioMinPTS = 0;
    L23:
        r0.mSeekPosition = r8;
        return r0;
    L11:
        if (r0.mAudioExtractor != null) goto L13;
        r0.mAudioExtractor = r10;
        goto L13
    L5:
        if (d.d().w() == false) goto L7;
        r0.mVideoExtractor = new MediaExtractor(0);
        r9 = new MediaExtractor(1);
        goto L8
    }

    private void initExtractor(VideoPlayInfo r7) throws IOException {
        boolean r1 = true;
        if (getAudioExtractor() == null) goto L5;
        boolean r0 = true;
    L7:
        if (getAudioExtractor() != getVideoExtractor()) goto L11;
        r1 = false;
    L11:
        if ((r0 & r1) == false) goto L14;
        getAudioExtractor().release();
        setAudioExtractor(null);
    L14:
        if (getVideoExtractor() == null) goto L16;
        getVideoExtractor().release();
        setVideoExtractor(null);
    L16:
        setVideoExtractor(r7.mVideoExtractor);
        setAudioExtractor(r7.mAudioExtractor);
        if (getVideoExtractor() != null) goto L19;
    L21:
        int r2 = r7.mVideoTrackIndex;
        this.mVideoTrackIndex = r2;
        this.mAudioTrackIndex = r7.mAudioTrackIndex;
        if (r2 == (-1)) goto L25;
        getVideoExtractor().selectTrack(this.mVideoTrackIndex);
        this.mVideoFormat = r7.mVideoFormat;
        setVideoMinPTS(r7.mVideoMinPTS);
        c.l(this.mTAG, "selected video track #" + this.mVideoTrackIndex + " " + this.mVideoFormat.toString());
    L25:
        if (this.mAudioTrackIndex == (-1)) goto L28;
        getAudioExtractor().selectTrack(this.mAudioTrackIndex);
        this.mAudioFormat = r7.mAudioFormat;
        setAudioMinPTS(r7.mAudioMinPTS);
        c.l(this.mTAG, "selected audio track #" + this.mAudioTrackIndex + " " + this.mAudioFormat.toString());
    L28:
        if (this.mVideoTrackIndex != (-1)) goto L31;
        setVideoExtractor(null);
    L31:
        if (this.mAudioTrackIndex != (-1)) goto L33;
        setAudioExtractor(null);
    L33:
        int r8 = this.mVideoTrackIndex;
        if (r8 == (-1)) goto L36;
    L40:
        if (r8 != (-1)) goto L42;
        return;
    L42:
        if (this.mPlaybackThread == null) goto L44;
        return;
    L44:
        if (getSurface() != null) goto L49;
        c.l(this.mTAG, "no video output surface specified");
        return;
    L49:
        return;
    L36:
        if (this.mAudioTrackIndex != (-1)) goto L40;
        throw new IOException("invalid data source, no supported stream found");
    L19:
        if (getAudioExtractor() != null) goto L21;
        setAudioExtractor(getVideoExtractor());
        goto L21
    L5:
        r0 = false;
        goto L7
    }

    private void initParamsAndSeek(VideoPlayInfo r6) throws IOException {
        int r0 = getCurrentVideoIndex() + 1;
        if (getTransitionList() != null) goto L5;
    L7:
        VideoPlayInfo r1 = null;
    L8:
        setNextPlayInfo(r1);
        getDecoders().swapVideoDecoder(getNextPlayInfo());
        initExtractor(r6);
        getDecoders().setMinPts(r6.mVideoMinPTS, r6.mAudioMinPTS);
        getDecoders().getAudioDecoder().reinitCodec(r6.mAudioExtractor, r6.mAudioTrackIndex);
        getDecoders().getAudioDecoder().seekTo(getSeekMode(), r6.mSeekPosition);
        setCurrentDecoderPosition(getDecoders().getCurrentDecodingPTS());
        setCurrentVideoDecoderPosition(getDecoders().getCurrentVideoDecodingPTS());
        getStandaloneMediaClock().startAt(getDecoders().getCurrentDecodingPTS());
        return;
    L5:
        if (r0 >= getTransitionList().size()) goto L7;
        r1 = getVideoPlayInfo(new UriSource(getContext(), Uri.parse(getTransitionList().get(r0).a)), (int) ((getTransitionList().get(r0).c * 1000.0f) * 1000.0f));
        goto L8
    }

    private void initParamsAndSeekEx(VideoPlayInfo r9, com.ycloud.toolbox.transition.a r10) throws IOException {
        int r0 = getCurrentVideoIndex() + 1;
        if (getTransitionList() != null) goto L5;
    L7:
        VideoPlayInfo r1 = null;
    L8:
        setNextPlayInfo(r1);
        getDecoders().releaseVideoDecoderForTransition();
        if (getNextPlayInfo() == null) goto L14;
        VideoDecoderWithEGL r2 = new VideoDecoderWithEGL(getNextPlayInfo().mVideoExtractor, getNextPlayInfo().mVideoTrackIndex, getPlayerGLManager());
        if (r10.c == (-1)) goto L13;
        r2.seekTo(getSeekMode(), r10.c);
    L13:
        getDecoders().addVideoDecoderForTransition(r2);
    L14:
        getDecoders().reinitCodec(r9);
        initExtractor(r9);
        getDecoders().setMinPts(r9.mVideoMinPTS, r9.mAudioMinPTS);
        FrameInfo r11 = getDecoders().seekTo(getSeekMode(), r10.b);
        r11.unityPtsUs = com.ycloud.toolbox.transition.b.b(r11.presentationTimeUs, getTransitionList(), getCurrentVideoIndex());
        r11.needDrawImage = true;
        if (r10.c == (-1)) goto L17;
        r11.drawWithTwoSurface = true;
    L17:
        setCurrentDecoderPosition(getDecoders().getCurrentDecodingPTS());
        setCurrentVideoDecoderPosition(getDecoders().getCurrentVideoDecodingPTS());
        getStandaloneMediaClock().startAt(getDecoders().getCurrentDecodingPTS());
        return;
    L5:
        if (r0 >= getTransitionList().size()) goto L7;
        r1 = getVideoPlayInfo(new UriSource(getContext(), Uri.parse(getTransitionList().get(r0).a)), (int) ((getTransitionList().get(r0).c * 1000.0f) * 1000.0f));
        goto L8
    }

    private void prepareInternal() throws IOException, IllegalStateException {
        if (this.mCurrentState != State.RELEASING) goto L5;
        return;
    L5:
        setDecoders(new Decoders());
        if (this.mVideoTrackIndex != (-1)) goto L72;
    L33:
        c.l(this.mTAG, "prepareInternal, video decoder init finish .");
        if (this.mAudioTrackIndex == (-1)) goto L44;
        setAudioPlayback(new AudioPlayback());
        getAudioPlayback().setAudioSessionId(this.mAudioSessionId);
        setVolume(this.mVolumeLeft, this.mVolumeRight);
    L42:
        e = move-exception;
        Log.e(this.mTAG, "cannot create audio decoder: " + e.getMessage());
        setAudioPlayback(null);
        goto L44
    L37:
        if (getAudioExtractor() == null) goto L39;
        MediaExtractor r2 = getAudioExtractor();     // Catch: Exception -> L42
    L40:
        getDecoders().addDecoder(new AudioDecoder(r2, this.mAudioTrackIndex, getAudioPlayback()));     // Catch: Exception -> L42
        goto L44
    L39:
        r2 = getVideoExtractor();     // Catch: Exception -> L42
    L44:
        c.l(this.mTAG, "prepareInternal, audio decoder init finish .");
        if (getDecoders().getDecoders().isEmpty() == true) goto L69;
        getDecoders().setMinPts(getAudioMinPTS(), getVideoMinPTS());
        if (getAudioPlayback() == null) goto L50;
        this.mAudioSessionId = getAudioPlayback().getAudioSessionId();
        this.mAudioStreamType = getAudioPlayback().getAudioStreamType();
    L50:
        if (getDecoders().getVideoDecoder() == null) goto L58;
        IVideoDecoder r0 = (IVideoDecoder) getDecoders().getVideoDecoder();
        int r3 = r0.getVideoWidth();
        int r1 = r0.getVideoHeight();
        int r4 = getRotation();
        if (r4 > 0) goto L54;
    L56:
        getEventHandler().sendMessage(getEventHandler().obtainMessage(5, r3, r1));
        goto L58
    L54:
        if (r4 == 180) goto L56;
        r3 = r1;
        r1 = r3;
    L58:
        if (this.mCurrentState != State.RELEASING) goto L61;
        return;
    L61:
        if (getDecoders().getVideoDecoder() == null) goto L65;
        FrameInfo r5 = getDecoders().decodeFrame(true);
        if (r5 == null) goto L66;
        getDecoders().getVideoDecoder().releaseFrame(r5);
    L66:
        c.l(this.mTAG, "prepareInternal, return .");
        return;
    L65:
        getDecoders().decodeFrame(false);
        goto L66
    L69:
        throw new IOException("cannot decode any stream");
    L72:
    L31:
        e = move-exception;
        c.e(this.mTAG, "cannot create video decoder: " + e.getMessage());
        goto L33
    L8:
        if (this.mUsedForRecordSession == false) goto L10;
        VideoDecoderWithEGL r6 = new VideoDecoderWithEGL(getVideoExtractor(), this.mVideoTrackIndex, this.mGLManger);     // Catch: Exception -> L31
        Decoders r7 = getDecoders();     // Catch: Exception -> L31
    L25:
        r7.addDecoder(r6);     // Catch: Exception -> L31
        if (this.mEnableRotate == false) goto L33;
        getDecoders().setEnableRotate(this.mEnableRotate);     // Catch: Exception -> L31
        goto L33
    L10:
        if (getPlayerGLManager() != null) goto L24;
        int r8 = getVideoWidth();     // Catch: Exception -> L31
        int r9 = getVideoHeight();     // Catch: Exception -> L31
        int r10 = getRotation();     // Catch: Exception -> L31
        if (r10 != 90) goto L14;
    L17:
        int r11 = r8;
        int r12 = r9;
    L18:
        setPlayerGLManager(new PlayerGLManager(getContext(), getSurface(), r12, r11, this.mFilterSID, this.mVideoViewWidth, this.mVideoViewHeight, this.mEnableRotate, this.mClockWise, this.mBackgroundColor, this.mBackgoundBitmap, this.mOFModelPath, this.mFaceMeshAvatarListener));     // Catch: Exception -> L31
        getPlayerGLManager().addFilterJson(this.mFilterJson);     // Catch: Exception -> L31
        getPlayerGLManager().setBackgroundMusicRhythmInfo(this.mBackgroundMusicRhythmPath, this.mBackgroundMusicStart);     // Catch: Exception -> L31
        if (this.mEnableRotate == false) goto L22;
        getPlayerGLManager().setViewPortSize(this.mViewPortWidth, this.mViewPortHeight);     // Catch: Exception -> L31
        getPlayerGLManager().setLayoutMode(this.mLayoutMode);     // Catch: Exception -> L31
    L22:
        if (getEventHandler() == null) goto L24;
        getPlayerGLManager().setEventHandler(getEventHandler());     // Catch: Exception -> L31
        goto L24
    L14:
        if (r10 == 270) goto L17;
        r12 = r8;
        r11 = r9;
    L24:
        r6 = new VideoDecoderWithEGL(getVideoExtractor(), this.mVideoTrackIndex, getPlayerGLManager());     // Catch: Exception -> L31
        r7 = getDecoders();     // Catch: Exception -> L31
        goto L25
    }

    private static String stateDescription(State r4) {
        if (r4.ordinal() >= stateString.length) goto L7;
        StringBuilder r0 = new StringBuilder();
        r0.append(stateString[r4.ordinal()]);
        r0.append("(");
        int r5 = r4.ordinal();
    L5:
        r0.append(r5);
        r0.append(")");
        return r0.toString();
    L7:
        r0 = new StringBuilder();
        r0.append("State (");
        r0.append(r4.ordinal());
        r0.append(") is out of stateString length(");
        r5 = stateString.length;
        goto L5
    }

    private void stayAwake(boolean r2) {
        PowerManager.WakeLock r0 = this.mWakeLock;
        if (r0 == null) goto L12;
        if (r2 == true) goto L6;
    L8:
        if (r2 == true) goto L12;
        if (this.mWakeLock.isHeld() == false) goto L12;
        this.mWakeLock.release();
        goto L12
    L6:
        if (r0.isHeld() == true) goto L8;
        this.mWakeLock.acquire();
    L12:
        this.mStayAwake = r2;
        updateSurfaceScreenOn();
    }

    private void updateSurfaceScreenOn() {
        if (getSurfaceHolder() == null) goto L12;
        SurfaceHolder r0 = getSurfaceHolder();
        if (this.mScreenOnWhilePlaying == true) goto L7;
    L9:
        boolean r1 = false;
    L10:
        r0.setKeepScreenOn(r1);
        return;
    L7:
        if (this.mStayAwake == false) goto L9;
        r1 = true;
        goto L10
    }

    protected int getAVSyncBehavior() {
        return this.mAVSyncBehavior;
    }

    public MediaExtractor getAudioExtractor() {
        return this.mAudioExtractor;
    }

    public long getAudioMinPTS() {
        return this.mAudioMinPTS;
    }

    protected AudioPlayback getAudioPlayback() {
        return this.mAudioPlayback;
    }

    public int getAudioSessionId() {
        return this.mAudioSessionId;
    }

    public int getAudioStreamType() {
        return this.mAudioStreamType;
    }

    public int getBufferPercentage() {
        return this.mBufferPercentage;
    }

    public Context getContext() {
        return this.mContext;
    }

    public int getCurrentAudioPostion() {
        if (this.mCurrentState.ordinal() <= State.RELEASING.ordinal()) goto L7;
        State r0 = this.mCurrentState;
        setCurrentState(State.ERROR);
        c.e(this.mTAG, " getCurrentAudioPostion mCurrentState:" + stateDescription(r0));
        return 0;
    L7:
        if (isSeeking() == false) goto L11;
        return (int) (getSeekTargetTime() / 1000);
    L11:
        if (getAudioPlayback() != null) goto L14;
        return -1;
    L14:
        long r3 = getAudioPlayback().getCurrentPresentationTimeUs();
        if (getTransitionList() != null) goto L19;
        return (int) (r3 / 1000);
    L19:
        return (int) (com.ycloud.toolbox.transition.b.b(r3, getTransitionList(), getCurrentVideoIndex()) / 1000);
    }

    protected long getCurrentDecoderPosition() {
        return this.mCurrentDecoderPosition;
    }

    public int getCurrentPosition() {
        if (this.mCurrentState.ordinal() <= State.RELEASING.ordinal()) goto L7;
        State r0 = this.mCurrentState;
        setCurrentState(State.ERROR);
        c.e(this.mTAG, "getCurrentPosition mCurrentState:" + stateDescription(r0));
        return 0;
    L7:
        if (isSeeking() == true) goto L9;
        List<h> r1 = getTransitionList();
        long r3 = getCurrentDecoderPosition();
        if (r1 != null) goto L15;
        return (int) (r3 / 1000);
    L15:
        return (int) (com.ycloud.toolbox.transition.b.b(r3, getTransitionList(), getCurrentVideoIndex()) / 1000);
    L9:
        return (int) (getSeekTargetTime() / 1000);
    }

    public float getCurrentRotateAngle() {
        if (getPlayerGLManager() != null) goto L5;
        return 0.0f;
    L5:
        return getPlayerGLManager().getCurrentRotateAngle();
    }

    public State getCurrentState() {
        c.l(this.mTAG, "currentState " + stateDescription(this.mCurrentState));
        return this.mCurrentState;
    }

    protected long getCurrentVideoDecoderPosition() {
        return this.mCurrentVideoDecoderPosition;
    }

    public int getCurrentVideoIndex() {
        return this.mCurrentVideoIndex;
    }

    public int getCurrentVideoPostion() {
        if (this.mCurrentState.ordinal() <= State.RELEASING.ordinal()) goto L7;
        State r0 = this.mCurrentState;
        setCurrentState(State.ERROR);
        c.e(this.mTAG, " getCurrentVideoPostion mCurrentState:" + stateDescription(r0));
        return 0;
    L7:
        if (isSeeking() == true) goto L9;
        List<h> r1 = getTransitionList();
        long r3 = getCurrentVideoDecoderPosition();
        if (r1 != null) goto L15;
        return (int) (r3 / 1000);
    L15:
        return (int) (com.ycloud.toolbox.transition.b.b(r3, getTransitionList(), getCurrentVideoIndex()) / 1000);
    L9:
        return (int) (getSeekTargetTime() / 1000);
    }

    public RectF getCurrentVideoRect() {
        if (getPlayerGLManager() != null) goto L5;
        return null;
    L5:
        return getPlayerGLManager().getCurrentVideoRect();
    }

    public Decoders getDecoders() {
        return this.mDecoders;
    }

    public int getDuration() {
        if (this.mCurrentState.ordinal() > State.PREPARING.ordinal()) goto L9;
        if (this.mCurrentState.ordinal() < State.RELEASING.ordinal()) goto L9;
        State r0 = this.mCurrentState;
        setCurrentState(State.ERROR);
        c.e(this.mTAG, "getDuration mCurrentState:" + stateDescription(r0));
        return 0;
    L9:
        if (getTransitionList() != null) goto L27;
        if (getVideoExtractor() != null) goto L29;
        return 0;
    L29:
        this.mVideoFormat = getVideoExtractor().getTrackFormat(this.mVideoTrackIndex);     // Catch: Throwable -> L28
        this.mAudioFormat = getVideoExtractor().getTrackFormat(this.mAudioTrackIndex);     // Catch: Throwable -> L28
        MediaFormat r1 = this.mVideoFormat;
        if (r1 != null) goto L17;
    L20:
        MediaFormat r2 = this.mAudioFormat;
        if (r2 != null) goto L23;
        return 0;
    L23:
        if (r2.containsKey("durationUs") == false) goto L32;
        MediaFormat r3 = this.mAudioFormat;
    L25:
        return (int) (r3.getLong("durationUs") / 1000);
    L32:
        return 0;
    L17:
        if (r1.containsKey("durationUs") == false) goto L20;
        r3 = this.mVideoFormat;
    L33:
        return 0;
    L27:
        return (int) (com.ycloud.toolbox.transition.b.a(getTransitionList()) / 1000);
    }

    protected EventHandler getEventHandler() {
        return this.mEventHandler;
    }

    protected long getLastSeekTime() {
        return this.mLastSeekTime;
    }

    public VideoPlayInfo getNextPlayInfo() {
        return this.mNextPlayInfo;
    }

    protected OnProgressListener getOnProgresslistener() {
        return this.mOnProgresslistener;
    }

    public float getPlaybackSpeed() {
        return (float) getStandaloneMediaClock().getSpeed();
    }

    protected PlayerGLManager getPlayerGLManager() {
        return this.mPlayerGLManager;
    }

    protected long getRenderSleepCnt() {
        return this.mRenderSleepCnt;
    }

    public int getRotation() {
        int r1 = 0;
        MediaFormat r2 = this.mVideoFormat;     // Catch: Exception -> L9
        if (r2 == null) goto L11;
        if (r2.containsKey("rotation-degrees") == false) goto L11;
        r1 = this.mVideoFormat.getInteger("rotation-degrees");     // Catch: Exception -> L9
    L11:
        if (com.ycloud.toolbox.sys.d.a().equals("m1 note") == false) goto L13;
    L14:
        com.ycloud.api.process.d r0 = e.a(this.mPath, true);
        if (r0 == null) goto L17;
        r1 = (int) r0.n;
    L17:
        if (r1 < 0) goto L19;
        return r1;
    L19:
        return r1 + 360;
    L13:
        if (com.ycloud.toolbox.sys.d.a().equals("Meitu M4") == false) goto L17;
    L9:
        c.e(this.mTAG, "get rotation-degrees fail");
        goto L11
    }

    public SeekMode getSeekMode() {
        return this.mSeekMode;
    }

    public long getSeekTargetTime() {
        return this.mSeekTargetTime;
    }

    protected StandaloneMediaClock getStandaloneMediaClock() {
        return this.mStandaloneMediaClock;
    }

    protected Surface getSurface() {
        return this.mSurface;
    }

    protected SurfaceHolder getSurfaceHolder() {
        return this.mSurfaceHolder;
    }

    public List<h> getTransitionList() {
        return this.mTransitionList;
    }

    protected MediaExtractor getVideoExtractor() {
        return this.mVideoExtractor;
    }

    public int getVideoHeight() {
        if (this.mCurrentState.ordinal() < State.RELEASING.ordinal()) goto L6;
        State r0 = this.mCurrentState;
        setCurrentState(State.ERROR);
        c.e(this.mTAG, "getVideoHeight mCurrentState:" + stateDescription(r0));
        return 0;
    L6:
        MediaFormat r1 = this.mVideoFormat;
        if (r1 != null) goto L9;
        return 0;
    L9:
        return r1.getInteger("height");
    }

    protected long getVideoMinPTS() {
        return this.mVideoMinPTS;
    }

    public int getVideoWidth() {
        if (this.mCurrentState.ordinal() < State.RELEASING.ordinal()) goto L6;
        State r0 = this.mCurrentState;
        setCurrentState(State.ERROR);
        c.e(this.mTAG, "getVideoWidth mCurrentState:" + stateDescription(r0));
        return 0;
    L6:
        MediaFormat r1 = this.mVideoFormat;
        if (r1 != null) goto L9;
        return 0;
    L9:
        return (int) (r1.getInteger("height") * this.mVideoFormat.getFloat("mpx-dar"));
    }

    public boolean isPlaying() {
        if (this.mCurrentState.ordinal() < State.RELEASING.ordinal()) goto L6;
        setCurrentState(State.ERROR);
        c.e(this.mTAG, "MediaPlayer.isPlaying, currentState=" + stateDescription(this.mCurrentState) + " so throw a exception!!");
        return false;
    L6:
        PlaybackThread r0 = this.mPlaybackThread;
        if (r0 != null) goto L9;
        return false;
    L9:
        if (r0.isPaused() == true) goto L13;
        return true;
    L13:
        return false;
    }

    protected boolean isSeekInTime() {
        return this.mSeekInTime;
    }

    protected boolean isSeeking() {
        return this.mSeeking;
    }

    public void pause() {
        State r0 = this.mCurrentState;
        if (r0 == State.PREPARED) goto L7;
        setCurrentState(State.ERROR);
        c.l(this.mTAG, "MediaPlayer pause, backState=" + stateDescription(r0) + ", currentState=" + stateDescription(this.mCurrentState) + ", PREPARED state is needed, so throw a exception!!");
        return;
    L7:
        if (this.mRepeatRender == false) goto L9;
        this.mPlaybackThread.startRepeatRender();
    L10:
        stayAwake(false);
        return;
    L9:
        this.mPlaybackThread.pause();
        goto L10
    }

    public void prepare() throws IOException, IllegalStateException {
        State r0 = this.mCurrentState;
        if (r0 != State.INITIALIZED) goto L5;
    L8:
        setCurrentState(State.PREPARING);
        if (this.mPlaybackThread != null) goto L24;
        PlaybackThread r1 = new PlaybackThread(this, this.mPlayerId);
        this.mPlaybackThread = r1;
        f.h(r1, "\u200bcom.ycloud.svplayer.MediaPlayer").start();
        Object r2 = mSyncPrepareLock;
        monitor-enter(r2);
        this.mPlaybackThread.prepare();     // Catch: Throwable -> L21
        mSyncPrepareLock.wait();     // Catch: InterruptedException -> L17 Throwable -> L21
        setCurrentState(State.PREPARED);     // Catch: Throwable -> L21
        monitor-exit(r2);     // Catch: Throwable -> L21
        return;
    L17:
        e = move-exception;
        e.printStackTrace();     // Catch: Throwable -> L21
        c.e(this.mTAG, e.getMessage());     // Catch: Throwable -> L21
        setCurrentState(State.ERROR);     // Catch: Throwable -> L21
        return;
    L21:
        th = move-exception;
        throw th;
    L24:
        return;
    L5:
        if (r0 == State.STOPPED) goto L8;
        c.e(this.mTAG, "prepare mCurrentState:" + stateDescription(this.mCurrentState));
    }

    public void prepareAsync() throws IllegalStateException {
        State r0 = this.mCurrentState;
        if (r0 != State.INITIALIZED) goto L5;
    L8:
        setCurrentState(State.PREPARING);
        PlaybackThread r1 = new PlaybackThread(this, this.mPlayerId);
        this.mPlaybackThread = r1;
        f.h(r1, "\u200bcom.ycloud.svplayer.MediaPlayer").start();
        this.mPlaybackThread.prepare();
        return;
    L5:
        if (r0 == State.STOPPED) goto L8;
        c.e(this.mTAG, "prepareAsync mCurrentState:" + stateDescription(this.mCurrentState));
    }

    public void processImages(String r2, int r3) {
        PlaybackThread r0 = this.mPlaybackThread;
        if (r0 == null) goto L6;
        r0.processImages(r2, r3);
        return;
    }

    public void release() {
        if (Looper.myLooper() != Looper.getMainLooper()) goto L5;
        com.yy.base.taskexecutor.hook.b r0 = new com.yy.base.taskexecutor.hook.b("mediaplayer_release", "\u200bcom.ycloud.svplayer.MediaPlayer", "com.ycloud.svplayer.MediaPlayer#release");
        f.h(r0, "\u200bcom.ycloud.svplayer.MediaPlayer").start();
        final Handler r1 = new Handler(r0.getLooper());
        r1.post(new AnonymousClass1(this, r1));
        return;
    L5:
        doRelease();
    }

    public void renderLastFrame() {
        PlaybackThread r0 = this.mPlaybackThread;
        if (r0 == null) goto L6;
        r0.renderLastFrame();
        return;
    }

    public void reset() {
        stop();
        setCurrentState(State.IDLE);
    }

    public void seekTo(int r5) {
        seekTo(((long) r5) * 1000);
    }

    public void seekTo(long r5) {
        if (this.mCurrentState.ordinal() >= State.PREPARED.ordinal()) goto L9;
        if (this.mCurrentState.ordinal() < State.RELEASING.ordinal()) goto L9;
        State r6 = this.mCurrentState;
        setCurrentState(State.ERROR);
        c.e(this.mTAG, "seekTo mCurrentState:" + stateDescription(r6));
        return;
    L9:
        if (com.ycloud.toolbox.sys.d.a().equals("Mi Note 2") == true) goto L11;
    L14:
        c.l(this.mTAG, "seekTo " + r5 + " with video sample offset " + getVideoMinPTS());
        OnSeekListener r0 = this.mOnSeekListener;
        if (r0 == null) goto L17;
        r0.onSeek(this);
    L17:
        setSeeking(true);
        setSeekTargetTime(r5);
        PlaybackThread r7 = this.mPlaybackThread;
        if (r7 == null) goto L21;
        r7.seekTo(getSeekTargetTime());
        return;
    L21:
        return;
    L11:
        if (getSeekTargetTime() != r5) goto L14;
        c.l(this.mTAG, " seek to the same time as last seek. return. ");
    }

    public void setAVSyncBehavior(int r4) {
        this.mAVSyncBehavior = r4;
        c.l(this.mTAG, "setAVSyncBehavior " + r4);
    }

    protected void setAudioExtractor(MediaExtractor r1) {
        this.mAudioExtractor = r1;
    }

    public void setAudioMinPTS(long r1) {
        this.mAudioMinPTS = r1;
    }

    protected void setAudioPlayback(AudioPlayback r1) {
        this.mAudioPlayback = r1;
    }

    public void setAudioSessionId(int r3) {
        if (this.mCurrentState == State.IDLE) goto L6;
        c.e(this.mTAG, "setAudioSessionId mCurrentState:" + stateDescription(this.mCurrentState));
        return;
    L6:
        this.mAudioSessionId = r3;
    }

    public void setAudioStreamType(int r1) {
        this.mAudioStreamType = r1;
    }

    public void setBackgroundBitmap(Bitmap r1) {
        this.mBackgoundBitmap = r1;
    }

    public void setBackgroundColor(int r1) {
        this.mBackgroundColor = r1;
    }

    public void setBackgroundMusicRhythmInfo(String r2, int r3) {
        if (getPlayerGLManager() == null) goto L5;
        getPlayerGLManager().setBackgroundMusicRhythmInfo(r2, r3);
    L5:
        this.mBackgroundMusicRhythmPath = r2;
        this.mBackgroundMusicStart = r3;
    }

    public void setContext(Context r1) {
        this.mContext = r1;
    }

    protected void setCurrentDecoderPosition(long r1) {
        this.mCurrentDecoderPosition = r1;
    }

    public void setCurrentState(State r4) {
        c.l(this.mTAG, "currentState " + stateDescription(this.mCurrentState) + " -> " + stateDescription(r4));
        this.mCurrentState = r4;
    }

    protected void setCurrentVideoDecoderPosition(long r1) {
        this.mCurrentVideoDecoderPosition = r1;
    }

    public void setCurrentVideoIndex(int r1) {
        this.mCurrentVideoIndex = r1;
    }

    @Deprecated
    public void setDataSource(Context r2, Uri r3) throws IOException {
        setDataSource(r2, r3, null);
    }

    @Deprecated
    public void setDataSource(Context r2, Uri r3, Map<String, String> r4) throws IOException {
        setDataSource(new UriSource(r2, r3, r4));
    }

    public void setDataSource(MediaSource r3) throws IOException, IllegalStateException {
        if (this.mCurrentState == State.IDLE) goto L6;
        c.e(this.mTAG, "setDataSource mCurrentState:" + stateDescription(this.mCurrentState));
        return;
    L6:
        setCurrentVideoIndex(0);
        initExtractor(getVideoPlayInfo(r3, 0));
        setCurrentState(State.INITIALIZED);
    }

    public void setDecoders(Decoders r1) {
        this.mDecoders = r1;
    }

    public void setDisplay(SurfaceHolder r1) {
        setSurfaceHolder(r1);
        if (r1 == null) goto L5;
        Surface r2 = r1.getSurface();
    L6:
        setSurface(r2);
        return;
    L5:
        r2 = null;
        goto L6
    }

    public void setEnableRotate(boolean r4) {
        this.mEnableRotate = r4;
        c.l(this.mTAG, "setEnableRotate " + r4);
    }

    protected void setEventHandler(EventHandler r1) {
        this.mEventHandler = r1;
    }

    public void setFaceMeshAvatarCallBack(a r1) {
        this.mFaceMeshAvatarListener = r1;
    }

    public void setFilterJson(String r1) {
        this.mFilterJson = r1;
    }

    public void setFilterNGSid(int r1) {
        this.mFilterSID = r1;
    }

    protected void setLastSeekTime(long r1) {
        this.mLastSeekTime = r1;
    }

    public void setLastVideoRotate(int r2) {
        if (getPlayerGLManager() == null) goto L6;
        getPlayerGLManager().setLastVideoRotate(r2);
        return;
    }

    public void setLayoutMode(int r4) {
        c.l(this.mTAG, "setLayoutMode " + r4);
        this.mLayoutMode = r4;
        if (getPlayerGLManager() == null) goto L6;
        getPlayerGLManager().setLayoutMode(r4);
        return;
    }

    public void setMediaInfoRequireListener(com.ycloud.api.videorecord.d r2) {
        if (getPlayerGLManager() == null) goto L6;
        getPlayerGLManager().setMediaInfoRequireListener(r2);
        return;
    }

    public void setNextPlayInfo(VideoPlayInfo r1) {
        this.mNextPlayInfo = r1;
    }

    public void setOFModelPath(String r1) {
        this.mOFModelPath = r1;
    }

    public void setOnBufferingUpdateListener(OnBufferingUpdateListener r1) {
        this.mOnBufferingUpdateListener = r1;
    }

    public void setOnCompletionListener(OnCompletionListener r1) {
        this.mOnCompletionListener = r1;
    }

    public void setOnErrorListener(OnErrorListener r1) {
        this.mOnErrorListener = r1;
    }

    public void setOnInfoListener(OnInfoListener r1) {
        this.mOnInfoListener = r1;
    }

    public void setOnPreparedListener(OnPreparedListener r1) {
        this.mOnPreparedListener = r1;
    }

    public void setOnProgresslistener(OnProgressListener r1) {
        this.mOnProgresslistener = r1;
    }

    public void setOnRenderStartListener(OnRenderStartListener r1) {
        this.mOnRenderStartListener = r1;
    }

    public void setOnSeekCompleteListener(OnSeekCompleteListener r1) {
        this.mOnSeekCompleteListener = r1;
    }

    public void setOnSeekListener(OnSeekListener r1) {
        this.mOnSeekListener = r1;
    }

    public void setOnVideoSizeChangedListener(OnVideoSizeChangedListener r1) {
        this.mOnVideoSizeChangedListener = r1;
    }

    public void setPlaybackSpeed(float r4) {
        if (r4 < 0.0f) goto L7;
        getStandaloneMediaClock().setSpeed(r4);
        getStandaloneMediaClock().startAt(getCurrentDecoderPosition());
        return;
    L7:
        throw new IllegalArgumentException("speed cannot be negative");
    }

    public void setPlayerGLManager(IPlayerGLManager r1) {
        this.mGLManger = r1;
    }

    protected void setPlayerGLManager(PlayerGLManager r1) {
        this.mPlayerGLManager = r1;
    }

    protected void setRenderSleepCnt(long r1) {
        this.mRenderSleepCnt = r1;
    }

    public void setRotateDirection(boolean r1) {
        this.mClockWise = r1;
    }

    public void setScreenOnWhilePlaying(boolean r3) {
        if (this.mScreenOnWhilePlaying == r3) goto L10;
        if (r3 == true) goto L6;
    L8:
        this.mScreenOnWhilePlaying = r3;
        updateSurfaceScreenOn();
        return;
    L6:
        if (getSurfaceHolder() != null) goto L8;
        Log.w(this.mTAG, "setScreenOnWhilePlaying(true) is ineffective without a SurfaceHolder");
        goto L8
    }

    protected void setSeekInTime(boolean r1) {
        this.mSeekInTime = r1;
    }

    public void setSeekMode(SeekMode r1) {
        this.mSeekMode = r1;
    }

    public void setSeekTargetTime(long r1) {
        this.mSeekTargetTime = r1;
    }

    protected void setSeeking(boolean r1) {
        this.mSeeking = r1;
    }

    protected void setStandaloneMediaClock(StandaloneMediaClock r1) {
        this.mStandaloneMediaClock = r1;
    }

    public void setSurface(Surface r2) {
        this.mSurface = r2;
        if (getPlayerGLManager() == null) goto L6;
        getPlayerGLManager().asyncUpdateSurface(this.mSurface);
        return;
    }

    protected void setSurfaceHolder(SurfaceHolder r1) {
        this.mSurfaceHolder = r1;
    }

    public void setTransitionList(List<h> r1) {
        this.mTransitionList = r1;
    }

    public void setUsedForRecord(boolean r1) {
        this.mUsedForRecordSession = r1;
    }

    protected void setVideoExtractor(MediaExtractor r1) {
        this.mVideoExtractor = r1;
    }

    public void setVideoFilter(k r2) {
        PlaybackThread r0 = this.mPlaybackThread;
        if (r0 == null) goto L6;
        r0.setVideoFilter(r2);
        return;
    }

    protected void setVideoMinPTS(long r1) {
        this.mVideoMinPTS = r1;
    }

    public void setVideoPath(String r1) {
        this.mPath = r1;
    }

    public void setVideoPlaybackSpeed(float r4) {
        if (r4 < 0.0f) goto L7;
        getStandaloneMediaClock().setSpeed(r4);
        getStandaloneMediaClock().startAt(getCurrentVideoDecoderPosition());
        return;
    L7:
        throw new IllegalArgumentException("speed cannot be negative");
    }

    public void setVideoRotate(int r2) {
        if (getPlayerGLManager() == null) goto L6;
        getPlayerGLManager().setVideoRotate(r2);
        return;
    }

    public void setVideoViewSize(int r4, int r5) {
        this.mVideoViewWidth = r4;
        this.mVideoViewHeight = r5;
        c.l(this.mTAG, "setVideoViewSize w " + r4 + " h " + r5);
    }

    public void setViewPortSize(int r4, int r5) {
        c.l(this.mTAG, "setViewPortSize w " + r4 + " h " + r5);
        this.mViewPortWidth = r4;
        this.mViewPortHeight = r5;
        if (getPlayerGLManager() == null) goto L6;
        getPlayerGLManager().setViewPortSize(r4, r5);
        return;
    }

    public void setVolume(float r1) {
        setVolume(r1, r1);
    }

    public void setVolume(float r2, float r3) {
        this.mVolumeLeft = r2;
        this.mVolumeRight = r3;
        if (getAudioPlayback() == null) goto L6;
        getAudioPlayback().setStereoVolume(r2, r3);
        return;
    }

    public void setWakeMode(Context r4, int r5) {
        PowerManager.WakeLock r0 = this.mWakeLock;
        if (r0 != null) goto L5;
        boolean r1 = false;
    L10:
        PowerManager.WakeLock r6 = ((PowerManager) r4.getSystemService("power")).newWakeLock(r5 | 536870912, MediaPlayer.class.getName());
        this.mWakeLock = r6;
        r6.setReferenceCounted(false);
        if (r1 == false) goto L14;
        this.mWakeLock.acquire();
        return;
    L14:
        return;
    L5:
        if (r0.isHeld() == false) goto L7;
        r1 = true;
        this.mWakeLock.release();
    L8:
        this.mWakeLock = null;
        goto L10
    L7:
        r1 = false;
        goto L8
    }

    public void start() {
        c.l(this.mTAG, "MediaPlayer start");
        State r0 = this.mCurrentState;
        if (r0 == State.PREPARED) goto L6;
        setCurrentState(State.ERROR);
        c.l(this.mTAG, "MediaPlayer start, currentState=" + stateDescription(r0) + ", PREPARED State is needed, so throw a exception");
        return;
    L6:
        this.mPlaybackThread.play();
        stayAwake(true);
    }

    public void startRepeatRender() {
        c.l(this.mTAG, "startRepeatRender");
        this.mRepeatRender = true;
        PlaybackThread r0 = this.mPlaybackThread;
        if (r0 == null) goto L6;
        r0.startRepeatRender();
        return;
    }

    public void startRotate() {
        if (getPlayerGLManager() == null) goto L6;
        getPlayerGLManager().startRotate();
    L6:
        if (this.mPlaybackThread == null) goto L9;
        c.l(this.mTAG, " StartRotate isPaused: true .");
        f.h(new f(new AnonymousClass2(this), "\u200bcom.ycloud.svplayer.MediaPlayer", "com.ycloud.svplayer.MediaPlayer#startRotate"), "\u200bcom.ycloud.svplayer.MediaPlayer").start();
        return;
    }

    public void stop() {
        release();
        setCurrentState(State.STOPPED);
    }

    public void stopRepeatRender() {
        c.l(this.mTAG, "stopRepeatRender");
        this.mRepeatRender = false;
        PlaybackThread r0 = this.mPlaybackThread;
        if (r0 == null) goto L6;
        r0.stopRepeatRender();
        return;
    }

    public void stopSync() {
        Object r0 = mStopSyncLock;
        monitor-enter(r0);
        release();     // Catch: Throwable -> L11
        setCurrentState(State.STOPPED);     // Catch: Throwable -> L11
        c.l(this.mTAG, "Wait PlayerThread EXit.");     // Catch: InterruptedException -> L7 Throwable -> L11
        r0.wait();     // Catch: InterruptedException -> L7 Throwable -> L11
    L9:
        monitor-exit(r0);     // Catch: Throwable -> L11
        return;
    L7:
        e = move-exception;
        c.e(this.mTAG, "Exception: " + e.getMessage());     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;
    }

    public void takeScreenShot(b r2, float r3) {
        this.mBaseVideoScreenShotRef = new WeakReference(r2);
        this.mScreenShotScale = r3;
        doTakeScreenShot();
    }

    public void takeScreenShotAtTime(int r2, b r3, float r4) {
        this.mBaseVideoScreenShotRef = new WeakReference(r3);
        this.mScreenShotScale = r4;
        seekTo(r2);
    }
}
