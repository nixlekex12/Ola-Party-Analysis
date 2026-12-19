package com.ycloud.player;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.PowerManager;
import android.text.TextUtils;
import android.util.Log;
import android.view.Surface;
import android.view.SurfaceHolder;
import com.ycloud.player.annotations.AccessedByNative;
import com.ycloud.player.annotations.CalledByNative;
import com.ycloud.player.option.AvFormatOption;
import com.ycloud.player.pragma.DebugLog;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public final class IjkMediaPlayer extends SimpleMediaPlayer {
    private static final String TAG = "com.ycloud.player.IjkMediaPlayer";
    private static volatile boolean mIsLibLoaded;
    private static volatile boolean mIsNativeInitialized;
    private static IjkLibLoader sLocalLibLoader;
    private String mDataSource;
    private EventHandler mEventHandler;
    private String mFFConcatContent;

    @AccessedByNative
    private int mListenerContext;

    @AccessedByNative
    private long mNativeMediaPlayer;

    @AccessedByNative
    private int mNativeSurfaceTexture;
    private OnControlMessageListener mOnControlMessageListener;
    private OnMediaCodecSelectListener mOnMediaCodecSelectListener;
    private boolean mScreenOnWhilePlaying;
    private boolean mStayAwake;
    private SurfaceHolder mSurfaceHolder;
    private int mVideoHeight;
    private int mVideoSarDen;
    private int mVideoSarNum;
    private int mVideoWidth;
    private PowerManager.WakeLock mWakeLock;

    public static class DefaultMediaCodecSelector implements OnMediaCodecSelectListener {
        public static DefaultMediaCodecSelector sInstance;

        static {
            sInstance = new DefaultMediaCodecSelector();
        }

        public DefaultMediaCodecSelector() {
        }

        @Override // com.ycloud.player.IjkMediaPlayer.OnMediaCodecSelectListener
        @TargetApi(16)
        public String onMediaCodecSelect(IMediaPlayer r18, String r19, int r20, int r21) {
            if (TextUtils.isEmpty(r19) == false) goto L5;
            return null;
        L5:
            int r8 = 2;
            Log.i(IjkMediaPlayer.access$100(), String.format(Locale.US, "onSelectCodec: mime=%s, profile=%d, level=%d", new Object[]{r19, Integer.valueOf(r20), Integer.valueOf(r21)}));
            ArrayList r1 = new ArrayList();
            int r3 = MediaCodecList.getCodecCount();
            int r4 = 0;
        L6:
            if (r4 >= r3) goto L28;
            MediaCodecInfo r6 = MediaCodecList.getCodecInfoAt(r4);
            if (r6.isEncoder() == true) goto L26;
            String[] r9 = r6.getSupportedTypes();
            if (r9 == null) goto L26;
            int r10 = r9.length;
            int r11 = 0;
        L14:
            if (r11 >= r10) goto L26;
            String r12 = r9[r11];
            if (TextUtils.isEmpty(r12) == true) goto L25;
            if (r12.equalsIgnoreCase(r19) == false) goto L25;
            IjkMediaCodecInfo r13 = IjkMediaCodecInfo.setupCandidate(r6, r19);
            if (r13 == null) goto L25;
            r1.add(r13);
            String r14 = IjkMediaPlayer.access$100();
            Locale r15 = Locale.US;
            Object[] r16 = new Object[r8];
            r16[0] = r6.getName();
            r16[1] = Integer.valueOf(r13.mRank);
            Log.i(r14, String.format(r15, "candidate codec: %s rank=%d", r16));
            r13.dumpProfileLevels(r19);
        L25:
            r11 = r11 + 1;
            r8 = 2;
        L26:
            r4 = r4 + 1;
            r8 = 2;
            goto L6
        L28:
            if (r1.isEmpty() == false) goto L30;
            return null;
        L30:
            IjkMediaCodecInfo r0 = (IjkMediaCodecInfo) r1.get(0);
            Iterator r2 = r1.iterator();
        L32:
            if (r2.hasNext() == false) goto L37;
            IjkMediaCodecInfo r5 = (IjkMediaCodecInfo) r2.next();
            if (r5.mRank <= r0.mRank) goto L32;
            r0 = r5;
            goto L32
        L37:
            if (r0.mRank >= IjkMediaCodecInfo.RANK_LAST_CHANCE) goto L40;
            Log.w(IjkMediaPlayer.access$100(), String.format(Locale.US, "unaccetable codec: %s", new Object[]{r0.mCodecInfo.getName()}));
            return null;
        L40:
            Log.i(IjkMediaPlayer.access$100(), String.format(Locale.US, "selected codec: %s rank=%d", new Object[]{r0.mCodecInfo.getName(), Integer.valueOf(r0.mRank)}));
            return r0.mCodecInfo.getName();
        }
    }

    private static class EventHandler extends Handler {
        private WeakReference<IjkMediaPlayer> mWeakPlayer;

        EventHandler(IjkMediaPlayer r1, Looper r2) {
            super(r2);
            this.mWeakPlayer = new WeakReference(r1);
        }

        @Override // android.os.Handler
        public void handleMessage(Message r10) {
            IjkMediaPlayer r0 = this.mWeakPlayer.get();
            if (r0 == null) goto L60;
            long r3 = 0;
            if (IjkMediaPlayer.access$000(r0) == 0) goto L60;
            int r1 = r10.what;
            if (r1 != 0) goto L10;
            return;
        L10:
            if (r1 != 1) goto L12;
            r0.notifyOnPrepared();
            return;
        L12:
            if (r1 != 2) goto L14;
            r0.notifyOnCompletion();
            IjkMediaPlayer.access$200(r0, false);
            return;
        L14:
            if (r1 != 3) goto L16;
            long r2 = r10.arg1;
            if (r2 >= 0) goto L47;
            r2 = 0;
        L47:
            long r5 = r0.getDuration();
            long r7 = 100;
            if (r5 <= 0) goto L51;
            r3 = (r2 * 100) / r5;
        L51:
            if (r3 >= 100) goto L54;
            r7 = r3;
        L54:
            r0.notifyOnBufferingUpdate((int) r7);
            return;
        L16:
            if (r1 != 4) goto L18;
            r0.notifyOnSeekComplete();
            return;
        L18:
            if (r1 != 5) goto L20;
            IjkMediaPlayer.access$302(r0, r10.arg1);
            IjkMediaPlayer.access$402(r0, r10.arg2);
            r0.notifyOnVideoSizeChanged(IjkMediaPlayer.access$300(r0), IjkMediaPlayer.access$400(r0), IjkMediaPlayer.access$500(r0), IjkMediaPlayer.access$600(r0));
            return;
        L20:
            if (r1 != 99) goto L22;
            return;
        L22:
            if (r1 != 100) goto L24;
            DebugLog.e(IjkMediaPlayer.access$100(), "Error (" + r10.arg1 + "," + r10.arg2 + ")");
            if (r0.notifyOnError(r10.arg1, r10.arg2) == true) goto L38;
            r0.notifyOnCompletion();
        L38:
            IjkMediaPlayer.access$200(r0, false);
            return;
        L24:
            if (r1 == 200) goto L31;
            if (r1 == 10001) goto L29;
            DebugLog.e(IjkMediaPlayer.access$100(), "Unknown message type " + r10.what);
            return;
        L29:
            IjkMediaPlayer.access$502(r0, r10.arg1);
            IjkMediaPlayer.access$602(r0, r10.arg2);
            r0.notifyOnVideoSizeChanged(IjkMediaPlayer.access$300(r0), IjkMediaPlayer.access$400(r0), IjkMediaPlayer.access$500(r0), IjkMediaPlayer.access$600(r0));
            return;
        L31:
            if (r10.arg1 == 700) goto L33;
            DebugLog.i(IjkMediaPlayer.access$100(), "Info (" + r10.arg1 + "," + r10.arg2 + ")");
        L33:
            r0.notifyOnInfo(r10.arg1, r10.arg2);
            return;
        L60:
            DebugLog.w(IjkMediaPlayer.access$100(), "IjkMediaPlayer went away with unhandled events");
        }
    }

    public interface OnControlMessageListener {
        int onControlResolveSegmentCount();

        int onControlResolveSegmentDuration(int r1);

        String onControlResolveSegmentOfflineMrl(int r1);

        String onControlResolveSegmentUrl(int r1);
    }

    public interface OnMediaCodecSelectListener {
        String onMediaCodecSelect(IMediaPlayer r1, String r2, int r3, int r4);
    }

    static {
        sLocalLibLoader = new AnonymousClass1();
        mIsLibLoaded = false;
        mIsNativeInitialized = false;
    }

    public IjkMediaPlayer() {
        this(sLocalLibLoader);
    }

    public IjkMediaPlayer(IjkLibLoader r1) {
        initPlayer(r1);
    }

    private native String _getAudioCodecInfo();

    private static native String _getColorFormatName(int r0);

    private native Bundle _getMediaMeta();

    private native String _getVideoCodecInfo();

    private native void _pause() throws IllegalStateException;

    private native void _release();

    private native void _reset();

    private native void _setDataSource(String r1, String[] r2, String[] r3) throws IOException, IllegalArgumentException, SecurityException, IllegalStateException;

    private native void _setOption(int r1, String r2, long r3);

    private native void _setOption(int r1, String r2, String r3);

    private native int _setVFilters(String r1);

    private native void _setVideoSurface(Surface r1);

    private native void _start() throws IllegalStateException;

    private native void _stop() throws IllegalStateException;

    static /* synthetic */ long access$000(IjkMediaPlayer r2) {
        return r2.mNativeMediaPlayer;
    }

    static /* synthetic */ String access$100() {
        return TAG;
    }

    static /* synthetic */ void access$200(IjkMediaPlayer r0, boolean r1) {
        r0.stayAwake(r1);
    }

    static /* synthetic */ int access$300(IjkMediaPlayer r0) {
        return r0.mVideoWidth;
    }

    static /* synthetic */ int access$302(IjkMediaPlayer r0, int r1) {
        r0.mVideoWidth = r1;
        return r1;
    }

    static /* synthetic */ int access$400(IjkMediaPlayer r0) {
        return r0.mVideoHeight;
    }

    static /* synthetic */ int access$402(IjkMediaPlayer r0, int r1) {
        r0.mVideoHeight = r1;
        return r1;
    }

    static /* synthetic */ int access$500(IjkMediaPlayer r0) {
        return r0.mVideoSarNum;
    }

    static /* synthetic */ int access$502(IjkMediaPlayer r0, int r1) {
        r0.mVideoSarNum = r1;
        return r1;
    }

    static /* synthetic */ int access$600(IjkMediaPlayer r0) {
        return r0.mVideoSarDen;
    }

    static /* synthetic */ int access$602(IjkMediaPlayer r0, int r1) {
        r0.mVideoSarDen = r1;
        return r1;
    }

    public static String getColorFormatName(int r0) {
        return _getColorFormatName(r0);
    }

    private static void initNativeOnce() {
        monitor-enter(IjkMediaPlayer.class);
    L9:
        th = move-exception;
        throw th;
    L5:
        if (mIsNativeInitialized == true) goto L7;
        native_init();     // Catch: Throwable -> L9
        mIsNativeInitialized = true;     // Catch: Throwable -> L9
    L7:
        monitor-exit(IjkMediaPlayer.class);     // Catch: Throwable -> L9
    }

    private void initPlayer(IjkLibLoader r2) {
        loadLibrariesOnce(r2);
        initNativeOnce();
        Looper r3 = Looper.myLooper();
        if (r3 == null) goto L6;
        EventHandler r0 = new EventHandler(this, r3);
    L5:
        this.mEventHandler = r0;
    L10:
        native_setup(new WeakReference(this));
        return;
    L6:
        Looper r4 = Looper.getMainLooper();
        if (r4 == null) goto L9;
        r0 = new EventHandler(this, r4);
        goto L5
    L9:
        this.mEventHandler = null;
        goto L10
    }

    public static void loadLibrariesOnce(IjkLibLoader r2) {
        monitor-enter(IjkMediaPlayer.class);
    L11:
        th = move-exception;
        throw th;
    L5:
        if (mIsLibLoaded == true) goto L9;
        if (r2 != null) goto L8;
        r2 = sLocalLibLoader;     // Catch: Throwable -> L11
    L8:
        r2.loadLibrary("ffmpeg-neon");     // Catch: Throwable -> L11
        r2.loadLibrary("mfyuv");     // Catch: Throwable -> L11
        r2.loadLibrary("ijksdl");     // Catch: Throwable -> L11
        r2.loadLibrary("ijkplayer");     // Catch: Throwable -> L11
        mIsLibLoaded = true;     // Catch: Throwable -> L11
    L9:
        monitor-exit(IjkMediaPlayer.class);     // Catch: Throwable -> L11
    }

    private native void native_finalize();

    private static native void native_init();

    private native void native_message_loop(Object r1);

    private native void native_setup(Object r1);

    @CalledByNative
    private static int onControlResolveSegmentCount(Object r3) {
        DebugLog.ifmt(TAG, "onControlResolveSegmentCount", new Object[0]);
        if (r3 != null) goto L5;
    L15:
        return -1;
    L5:
        if ((r3 instanceof WeakReference) == false) goto L15;
        IjkMediaPlayer r4 = (IjkMediaPlayer) ((WeakReference) r3).get();
        if (r4 != null) goto L10;
        return -1;
    L10:
        OnControlMessageListener r5 = r4.mOnControlMessageListener;
        if (r5 != null) goto L14;
        return -1;
    L14:
        return r5.onControlResolveSegmentCount();
    }

    @CalledByNative
    private static int onControlResolveSegmentDuration(Object r4, int r5) {
        DebugLog.ifmt(TAG, "onControlResolveSegmentDuration %d", new Object[]{Integer.valueOf(r5)});
        if (r4 != null) goto L5;
    L15:
        return -1;
    L5:
        if ((r4 instanceof WeakReference) == false) goto L15;
        IjkMediaPlayer r6 = (IjkMediaPlayer) ((WeakReference) r4).get();
        if (r6 != null) goto L10;
        return -1;
    L10:
        OnControlMessageListener r7 = r6.mOnControlMessageListener;
        if (r7 != null) goto L14;
        return -1;
    L14:
        return r7.onControlResolveSegmentDuration(r5);
    }

    @CalledByNative
    private static String onControlResolveSegmentOfflineMrl(Object r4, int r5) {
        DebugLog.ifmt(TAG, "onControlResolveSegmentOfflineMrl %d", new Object[]{Integer.valueOf(r5)});
        if (r4 != null) goto L5;
    L15:
        return null;
    L5:
        if ((r4 instanceof WeakReference) == false) goto L15;
        IjkMediaPlayer r6 = (IjkMediaPlayer) ((WeakReference) r4).get();
        if (r6 != null) goto L10;
        return null;
    L10:
        OnControlMessageListener r7 = r6.mOnControlMessageListener;
        if (r7 != null) goto L14;
        return null;
    L14:
        return r7.onControlResolveSegmentOfflineMrl(r5);
    }

    @CalledByNative
    private static String onControlResolveSegmentUrl(Object r4, int r5) {
        DebugLog.ifmt(TAG, "onControlResolveSegmentUrl %d", new Object[]{Integer.valueOf(r5)});
        if (r4 != null) goto L5;
    L15:
        return null;
    L5:
        if ((r4 instanceof WeakReference) == false) goto L15;
        IjkMediaPlayer r6 = (IjkMediaPlayer) ((WeakReference) r4).get();
        if (r6 != null) goto L10;
        return null;
    L10:
        OnControlMessageListener r7 = r6.mOnControlMessageListener;
        if (r7 != null) goto L14;
        return null;
    L14:
        return r7.onControlResolveSegmentUrl(r5);
    }

    @CalledByNative
    private static String onSelectCodec(Object r2, String r3, int r4, int r5) {
        if (r2 != null) goto L5;
    L15:
        return null;
    L5:
        if ((r2 instanceof WeakReference) == false) goto L15;
        IjkMediaPlayer r6 = (IjkMediaPlayer) ((WeakReference) r2).get();
        if (r6 != null) goto L10;
        return null;
    L10:
        OnMediaCodecSelectListener r0 = r6.mOnMediaCodecSelectListener;
        if (r0 != null) goto L14;
        r0 = DefaultMediaCodecSelector.sInstance;
    L14:
        return r0.onMediaCodecSelect(r6, r3, r4, r5);
    }

    @CalledByNative
    private static void postEventFromNative(Object r1, int r2, int r3, int r4, Object r5) {
        if (r1 != null) goto L4;
        return;
    L4:
        IjkMediaPlayer r6 = (IjkMediaPlayer) ((WeakReference) r1).get();
        if (r6 != null) goto L8;
        return;
    L8:
        if (r2 == 200) goto L10;
    L12:
        EventHandler r0 = r6.mEventHandler;
        if (r0 == null) goto L16;
        Message r7 = r0.obtainMessage(r2, r3, r4, r5);
        r6.mEventHandler.sendMessage(r7);
        return;
    L16:
        return;
    L10:
        if (r3 != 2) goto L12;
        r6.start();
        goto L12
    }

    @SuppressLint({"Wakelock"})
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
        SurfaceHolder r0 = this.mSurfaceHolder;
        if (r0 != null) goto L5;
        return;
    L5:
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

    public native void _prepareAsync() throws IllegalStateException;

    protected void finalize() {
        native_finalize();
    }

    @Override // com.ycloud.player.IMediaPlayer
    public native long getCurrentPosition();

    @Override // com.ycloud.player.IMediaPlayer
    public String getDataSource() {
        return this.mDataSource;
    }

    @Override // com.ycloud.player.IMediaPlayer
    public native long getDuration();

    @Override // com.ycloud.player.IMediaPlayer
    public MediaInfo getMediaInfo() {
        MediaInfo r0 = new MediaInfo();
        r0.mMediaPlayerName = "ijkplayer";
        String r1 = _getVideoCodecInfo();
        if (TextUtils.isEmpty(r1) == true) goto L10;
        String[] r2 = r1.split(",");
        if (r2.length < 2) goto L8;
        r0.mVideoDecoder = r2[0];
        r0.mVideoDecoderImpl = r2[1];
        goto L10
    L8:
        if (r2.length < 1) goto L10;
        r0.mVideoDecoder = r2[0];
        r0.mVideoDecoderImpl = "";
    L10:
        String r3 = _getAudioCodecInfo();
        if (TextUtils.isEmpty(r3) == true) goto L21;
        String[] r4 = r3.split(",");
        if (r4.length < 2) goto L16;
        r0.mAudioDecoder = r4[0];
        r0.mAudioDecoderImpl = r4[1];
        goto L21
    L16:
        if (r4.length < 1) goto L21;
        r0.mAudioDecoder = r4[0];
        r0.mAudioDecoderImpl = "";
    L21:
        r0.mMeta = IjkMediaMeta.parse(_getMediaMeta());     // Catch: Throwable -> L20
    L19:
        return r0;
    }

    public Bundle getMediaMeta() {
        return _getMediaMeta();
    }

    @Override // com.ycloud.player.IMediaPlayer
    public int getVideoHeight() {
        return this.mVideoHeight;
    }

    @Override // com.ycloud.player.BaseMediaPlayer, com.ycloud.player.IMediaPlayer
    public int getVideoSarDen() {
        return this.mVideoSarDen;
    }

    @Override // com.ycloud.player.BaseMediaPlayer, com.ycloud.player.IMediaPlayer
    public int getVideoSarNum() {
        return this.mVideoSarNum;
    }

    @Override // com.ycloud.player.IMediaPlayer
    public int getVideoWidth() {
        return this.mVideoWidth;
    }

    @Override // com.ycloud.player.IMediaPlayer
    public native boolean isPlaying();

    @Override // com.ycloud.player.IMediaPlayer
    public void pause() throws IllegalStateException {
        stayAwake(false);
        _pause();
    }

    @Override // com.ycloud.player.IMediaPlayer
    public void prepareAsync() throws IllegalStateException {
        TextUtils.isEmpty(this.mFFConcatContent);
        _prepareAsync();
    }

    @Override // com.ycloud.player.IMediaPlayer
    public void release() {
        stayAwake(false);
        updateSurfaceScreenOn();
        resetListeners();
        _release();
    }

    @Override // com.ycloud.player.IMediaPlayer
    public void reset() {
        stayAwake(false);
        _reset();
        this.mEventHandler.removeCallbacksAndMessages(null);
        this.mVideoWidth = 0;
        this.mVideoHeight = 0;
    }

    @Override // com.ycloud.player.SimpleMediaPlayer
    public void resetListeners() {
        super.resetListeners();
        this.mOnMediaCodecSelectListener = null;
    }

    @Override // com.ycloud.player.IMediaPlayer
    public native void seekTo(long r1) throws IllegalStateException;

    @Override // com.ycloud.player.BaseMediaPlayer, com.ycloud.player.IMediaPlayer
    public void setAudioStreamType(int r1) {
    }

    @Deprecated
    public void setAutoPlayOnPrepared(boolean r4) {
        if (r4 == false) goto L4;
        long r0 = 1;
    L5:
        setOption(4, "start-on-prepared", r0);
        return;
    L4:
        r0 = 0;
        goto L5
    }

    @Deprecated
    public void setAvCodecOption(String r2, String r3) {
        setOption(2, r2, r3);
    }

    @Deprecated
    public void setAvFormatOption(String r2, String r3) {
        setOption(1, r2, r3);
    }

    @Deprecated
    public void setAvOption(AvFormatOption r2) {
        setAvFormatOption(r2.getName(), r2.getValue());
    }

    @Override // com.ycloud.player.IMediaPlayer
    public void setDataSource(String r2) throws IOException, IllegalArgumentException, SecurityException, IllegalStateException {
        this.mDataSource = r2;
        _setDataSource(r2, null, null);
    }

    public void setDataSourceAsFFConcatContent(String r1) {
        this.mFFConcatContent = r1;
    }

    @Override // com.ycloud.player.IMediaPlayer
    public void setDisplay(SurfaceHolder r1) {
        this.mSurfaceHolder = r1;
        if (r1 == null) goto L5;
        Surface r2 = r1.getSurface();
    L6:
        _setVideoSurface(r2);
        updateSurfaceScreenOn();
        return;
    L5:
        r2 = null;
        goto L6
    }

    @Deprecated
    public void setFrameDrop(int r4) {
        setOption(4, "framedrop", r4);
    }

    @Deprecated
    public void setMediaCodecEnabled(boolean r4) {
        if (r4 == false) goto L4;
        long r0 = 1;
    L5:
        setOption(4, "mediacodec", r0);
        return;
    L4:
        r0 = 0;
        goto L5
    }

    public void setOnControlMessageListener(OnControlMessageListener r1) {
        this.mOnControlMessageListener = r1;
    }

    public void setOnMediaCodecSelectListener(OnMediaCodecSelectListener r1) {
        this.mOnMediaCodecSelectListener = r1;
    }

    @Deprecated
    public void setOpenSLESEnabled(boolean r4) {
        if (r4 == false) goto L4;
        long r0 = 1;
    L5:
        setOption(4, "opengles", r0);
        return;
    L4:
        r0 = 0;
        goto L5
    }

    public void setOption(int r1, String r2, long r3) {
        _setOption(r1, r2, r3);
    }

    public void setOption(int r1, String r2, String r3) {
        _setOption(r1, r2, r3);
    }

    @Deprecated
    public void setOverlayFormat(int r4) {
        setOption(4, "overlay-format", r4);
    }

    @Override // com.ycloud.player.IMediaPlayer
    public void setScreenOnWhilePlaying(boolean r3) {
        if (this.mScreenOnWhilePlaying == r3) goto L10;
        if (r3 == true) goto L6;
    L8:
        this.mScreenOnWhilePlaying = r3;
        updateSurfaceScreenOn();
        return;
    L6:
        if (this.mSurfaceHolder != null) goto L8;
        DebugLog.w(TAG, "setScreenOnWhilePlaying(true) is ineffective without a SurfaceHolder");
        goto L8
    }

    @Override // com.ycloud.player.BaseMediaPlayer, com.ycloud.player.IMediaPlayer
    public void setSurface(Surface r3) {
        if (this.mScreenOnWhilePlaying == false) goto L6;
        if (r3 == null) goto L6;
        DebugLog.w(TAG, "setScreenOnWhilePlaying(true) is ineffective for Surface");
    L6:
        this.mSurfaceHolder = null;
        _setVideoSurface(r3);
        updateSurfaceScreenOn();
    }

    @Deprecated
    public void setSwScaleOption(String r2, String r3) {
        setOption(3, r2, r3);
    }

    public int setVFilters(String r1) {
        return _setVFilters(r1);
    }

    @Override // com.ycloud.player.IMediaPlayer
    public native void setVolume(float r1, float r2);

    @Override // com.ycloud.player.BaseMediaPlayer, com.ycloud.player.IMediaPlayer
    @SuppressLint({"Wakelock"})
    public void setWakeMode(Context r4, int r5) {
        PowerManager.WakeLock r0 = this.mWakeLock;
        if (r0 != null) goto L5;
        boolean r1 = false;
    L10:
        PowerManager.WakeLock r6 = ((PowerManager) r4.getSystemService("power")).newWakeLock(r5 | 536870912, IjkMediaPlayer.class.getName());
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

    @Override // com.ycloud.player.IMediaPlayer
    public void start() throws IllegalStateException {
        stayAwake(true);
        _start();
    }

    @Override // com.ycloud.player.IMediaPlayer
    public void stop() throws IllegalStateException {
        stayAwake(false);
        _stop();
    }
}
