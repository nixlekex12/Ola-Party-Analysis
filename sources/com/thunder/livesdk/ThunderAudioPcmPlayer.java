package com.thunder.livesdk;

import android.os.Handler;
import android.os.HandlerThread;
import com.inmobi.commons.core.configs.CrashConfig;
import com.thunder.livesdk.helper.ThunderNative;
import com.thunder.livesdk.log.ThunderLog;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
public class ThunderAudioPcmPlayer implements Comparable<ThunderAudioPcmPlayer> {
    private i mCallback;
    private Object mCallbackLock;
    private float mDistance;
    private int mElevation;
    private IThunderAudioPcmPlayerEventCallback mEventCallback;
    private String mFilePath;
    private boolean mIsDestroy;
    private Object mPlayerLock;
    private Handler mPlayerQueueHandler;
    private HandlerThread mPlayerQueueThread;
    private long nativeCtx;

    class a implements Runnable {
        final /* synthetic */ int a;
        final /* synthetic */ int b;
        final /* synthetic */ ThunderAudioPcmPlayer c;

        a(ThunderAudioPcmPlayer r1, int r2, int r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            ThunderNative.audioPcmPlayerOpen(ThunderAudioPcmPlayer.access$000(this.c), ThunderAudioPcmPlayer.access$100(this.c), this.a, this.b);
        }
    }

    class b implements Runnable {
        final /* synthetic */ ThunderAudioPcmPlayer a;

        b(ThunderAudioPcmPlayer r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            ThunderNative.audioFileClose(ThunderAudioPcmPlayer.access$000(this.a));
        }
    }

    class c implements Runnable {
        final /* synthetic */ ThunderAudioPcmPlayer a;

        c(ThunderAudioPcmPlayer r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            ThunderNative.audioFilePlay(ThunderAudioPcmPlayer.access$000(this.a));
        }
    }

    class d implements Runnable {
        final /* synthetic */ ThunderAudioPcmPlayer a;

        d(ThunderAudioPcmPlayer r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            ThunderNative.audioFileStop(ThunderAudioPcmPlayer.access$000(this.a));
        }
    }

    class e implements Runnable {
        final /* synthetic */ ThunderAudioPcmPlayer a;

        e(ThunderAudioPcmPlayer r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            ThunderNative.audioFilePause(ThunderAudioPcmPlayer.access$000(this.a));
        }
    }

    class f implements Runnable {
        final /* synthetic */ ThunderAudioPcmPlayer a;

        f(ThunderAudioPcmPlayer r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            ThunderNative.audioFileResume(ThunderAudioPcmPlayer.access$000(this.a));
        }
    }

    class g implements Runnable {
        final /* synthetic */ long a;
        final /* synthetic */ ThunderAudioPcmPlayer b;

        g(ThunderAudioPcmPlayer r1, long r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            ThunderNative.audioFileSeek(ThunderAudioPcmPlayer.access$000(this.b), this.a);
        }
    }

    class h implements Runnable {
        final /* synthetic */ long a;
        final /* synthetic */ long b;
        final /* synthetic */ ThunderAudioPcmPlayer c;

        h(ThunderAudioPcmPlayer r1, long r2, long r4) {
            this.c = r1;
            this.a = r2;
            this.b = r4;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (ThunderAudioPcmPlayer.access$200(this.c) == null) goto L9;
            if (ThunderLog.isInfoValid() == false) goto L7;
            ThunderLog.info("ycall-Java", " chorus: volume[%d].", new Object[]{Long.valueOf(this.a)});
        L7:
            ThunderAudioPcmPlayer.access$200(this.c).b(this.a, this.b);
            return;
        L9:
            if (ThunderAudioPcmPlayer.access$300(this.c) != null) goto L11;
            ThunderLog.release("ycall-Java", " chorus: audioPcmVolumeInfoCallback mIsDestroy is null");
            return;
        L11:
            if (ThunderLog.isInfoValid() == false) goto L13;
            ThunderLog.info("ycall-Java", " evt chorus: volume[%d].", new Object[]{Long.valueOf(this.a)});
        L13:
            ThunderAudioPcmPlayer.access$300(this.c).onAudioPcmVolumeInfo(this.a, this.b);
        }
    }

    public interface i {
        int a(ByteBuffer r1);

        void b(long r1, long r3);
    }

    public ThunderAudioPcmPlayer() {
        this.mCallbackLock = new Object();
        this.mPlayerLock = new Object();
        this.mCallback = null;
        this.mEventCallback = null;
        this.nativeCtx = 0;
        this.mIsDestroy = false;
        this.mFilePath = null;
        this.mElevation = 0;
        this.mDistance = 1.0f;
        this.nativeCtx = ThunderNative.createAudioPcmPlayer(this);
        com.yy.base.taskexecutor.hook.b r0 = new com.yy.base.taskexecutor.hook.b("PcmPlayerQueueThread", "\u200bcom.thunder.livesdk.ThunderAudioPcmPlayer", "com.thunder.livesdk.ThunderAudioPcmPlayer#<init>");
        this.mPlayerQueueThread = r0;
        com.yy.base.taskexecutor.hook.f.h(r0, "\u200bcom.thunder.livesdk.ThunderAudioPcmPlayer").start();
        this.mPlayerQueueHandler = new Handler(this.mPlayerQueueThread.getLooper());
    }

    static /* synthetic */ long access$000(ThunderAudioPcmPlayer r2) {
        return r2.nativeCtx;
    }

    static /* synthetic */ String access$100(ThunderAudioPcmPlayer r0) {
        return r0.mFilePath;
    }

    static /* synthetic */ i access$200(ThunderAudioPcmPlayer r0) {
        return r0.mCallback;
    }

    static /* synthetic */ IThunderAudioPcmPlayerEventCallback access$300(ThunderAudioPcmPlayer r0) {
        return r0.mEventCallback;
    }

    public synchronized void audioPcmVolumeInfoCallback(long r10, long r12) {
        monitor-enter(this);
        Object r0 = this.mPlayerLock;     // Catch: Throwable -> L20
        monitor-enter(r0);     // Catch: Throwable -> L20
    L17:
        th = move-exception;
        throw th;     // Catch: Throwable -> L20
    L6:
        if (this.mIsDestroy == false) goto L11;
        ThunderLog.release("ycall-Java", " chorus: audioPcmVolumeInfoCallback mIsDestroy is true");     // Catch: Throwable -> L17
        monitor-exit(r0);     // Catch: Throwable -> L17
        monitor-exit(this);
        return;
    L11:
        Handler r1 = this.mPlayerQueueHandler;     // Catch: Throwable -> L17
        if (r1 == null) goto L14;
        r1.post(new h(this, r10, r12));     // Catch: Throwable -> L17
    L14:
        monitor-exit(r0);     // Catch: Throwable -> L17
        monitor-exit(this);
        return;
    L20:
        th = move-exception;
        throw th;
    }

    public void close() {
        ThunderLog.release("ycall-Java", "ThunderAudioPcmPlayer close");
        Object r0 = this.mPlayerLock;
        monitor-enter(r0);
    L16:
        th = move-exception;
        throw th;
    L5:
        if (this.mIsDestroy == false) goto L7;
    L14:
        monitor-exit(r0);     // Catch: Throwable -> L16
        return;
    L7:
        if (this.mFilePath == null) goto L14;
        Handler r1 = this.mPlayerQueueHandler;     // Catch: Throwable -> L16
        if (r1 == null) goto L12;
        r1.post(new b(this));     // Catch: Throwable -> L16
    L12:
        monitor-exit(r0);     // Catch: Throwable -> L16
    }

    /* JADX INFO: renamed from: compareTo, reason: avoid collision after fix types in other method */
    public int compareTo2(ThunderAudioPcmPlayer r1) {
        r1.getClass();
        if (this != r1) goto L6;
        return 0;
    L6:
        return 1;
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(ThunderAudioPcmPlayer r1) {
        return compareTo2(r1);
    }

    public void destroyAudioPcmPlayer() {
        ThunderLog.release("ycall-Java", "ThunderAudioPcmPlayer destroyAudioPcmPlayer");
        Object r0 = this.mPlayerLock;
        monitor-enter(r0);
        Handler r2 = this.mPlayerQueueHandler;     // Catch: Throwable -> L9 Exception -> L11
        if (r2 == null) goto L13;
        r2.removeCallbacksAndMessages(null);     // Catch: Throwable -> L9 Exception -> L11
        this.mPlayerQueueThread.quitSafely();     // Catch: Throwable -> L9 Exception -> L11
        this.mPlayerQueueThread.join();     // Catch: Throwable -> L9 Exception -> L11
        this.mPlayerQueueHandler = null;     // Catch: Throwable -> L9 Exception -> L11
        this.mPlayerQueueThread = null;     // Catch: Throwable -> L9 Exception -> L11
    L13:
        setPlayerNotify(null);     // Catch: Throwable -> L9
        setPlayerEventCallback(null);     // Catch: Throwable -> L9
        ThunderNative.destroyAudioFilePlayer(this.nativeCtx);     // Catch: Throwable -> L9
        this.mIsDestroy = true;     // Catch: Throwable -> L9
        this.nativeCtx = 0;     // Catch: Throwable -> L9
        monitor-exit(r0);     // Catch: Throwable -> L9
        return;
    L9:
        th = move-exception;
        throw th;
    L11:
        e = move-exception;
        ThunderLog.error("ycall-Java", "ThunderAudioPcmPlayer destroyAudioPcmPlayer, exception: " + e.getMessage());     // Catch: Throwable -> L9
        goto L13
    }

    public void enablePublish(boolean r6) {
        ThunderLog.release("ycall-Java", "ThunderAudioPcmPlayer enablePublish: enable=%b", new Object[]{Boolean.valueOf(r6)});
        Object r0 = this.mPlayerLock;
        monitor-enter(r0);
    L11:
        th = move-exception;
        throw th;
    L5:
        if (this.mIsDestroy == false) goto L8;
        monitor-exit(r0);     // Catch: Throwable -> L11
        return;
    L8:
        ThunderNative.audioFileEnablePublish(this.nativeCtx, r6);     // Catch: Throwable -> L11
        monitor-exit(r0);     // Catch: Throwable -> L11
    }

    public synchronized void enableVolumeIndication(boolean r6, int r7) {
        monitor-enter(this);
        ThunderLog.release("ycall-Java", "ThunderAudioPcmPlayer enableVolumeNotify enable = %b, interval=%d ", new Object[]{Boolean.valueOf(r6), Integer.valueOf(r7)});     // Catch: Throwable -> L20
        Object r0 = this.mPlayerLock;     // Catch: Throwable -> L20
        monitor-enter(r0);     // Catch: Throwable -> L20
    L17:
        th = move-exception;
        throw th;     // Catch: Throwable -> L20
    L6:
        if (this.mIsDestroy == false) goto L11;
        ThunderLog.release("ycall-Java", "chorus: enableVolumeIndication mIsDestroy is null");     // Catch: Throwable -> L17
        monitor-exit(r0);     // Catch: Throwable -> L17
        monitor-exit(this);
        return;
    L11:
        if (r7 > 0) goto L13;
        r7 = CrashConfig.DEFAULT_MAX_NO_OF_LINES;
    L13:
        ThunderNative.enableAudioFileVolumeCallback(this.nativeCtx, r6, r7);     // Catch: Throwable -> L17
        monitor-exit(r0);     // Catch: Throwable -> L17
        monitor-exit(this);
        return;
    L20:
        th = move-exception;
        throw th;
    }

    protected void finalize() {
        destroyAudioPcmPlayer();
    }

    public long getCurrentPlayTimeMS() {
        Object r0 = this.mPlayerLock;
        monitor-enter(r0);
    L12:
        th = move-exception;
        throw th;
    L5:
        if (this.mIsDestroy == true) goto L7;
        long r1 = ThunderNative.audioFileGetCurrentPlayTime(this.nativeCtx);     // Catch: Throwable -> L12
        monitor-exit(r0);     // Catch: Throwable -> L12
        return r1;
    L7:
        monitor-exit(r0);     // Catch: Throwable -> L12
        return 0;
    }

    public int getPlayerLocalVolume() {
        Object r0 = this.mPlayerLock;
        monitor-enter(r0);
        int r2 = (int) ThunderNative.audioFileGetPlayerLocalVolume(this.nativeCtx);     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r2;
    L7:
        th = move-exception;
        throw th;
    }

    public int getPlayerPublishVolume() {
        Object r0 = this.mPlayerLock;
        monitor-enter(r0);
        int r2 = (int) ThunderNative.audioFileGetPlayerPublishVolume(this.nativeCtx);     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r2;
    L7:
        th = move-exception;
        throw th;
    }

    public long getTotalPlayTimeMS() {
        Object r0 = this.mPlayerLock;
        monitor-enter(r0);
    L12:
        th = move-exception;
        throw th;
    L5:
        if (this.mIsDestroy == true) goto L7;
        long r1 = ThunderNative.audioFileGetTotalTime(this.nativeCtx);     // Catch: Throwable -> L12
        monitor-exit(r0);     // Catch: Throwable -> L12
        return r1;
    L7:
        monitor-exit(r0);     // Catch: Throwable -> L12
        return 0;
    }

    public void open(int r4, int r5) {
        ThunderLog.release("ycall-Java", "ThunderAudioPcmPlayer open sampleRate = " + r4 + " channels = " + r5);
        this.mFilePath = "pcm";
        Object r0 = this.mPlayerLock;
        monitor-enter(r0);
    L16:
        th = move-exception;
        throw th;
    L5:
        if (this.mIsDestroy == false) goto L7;
    L14:
        monitor-exit(r0);     // Catch: Throwable -> L16
        return;
    L7:
        if (this.mFilePath == null) goto L14;
        Handler r1 = this.mPlayerQueueHandler;     // Catch: Throwable -> L16
        if (r1 == null) goto L12;
        r1.post(new a(this, r4, r5));     // Catch: Throwable -> L16
    L12:
        monitor-exit(r0);     // Catch: Throwable -> L16
    }

    public void pause() {
        ThunderLog.release("ycall-Java", "ThunderAudioPcmPlayer pause");
        Object r0 = this.mPlayerLock;
        monitor-enter(r0);
    L13:
        th = move-exception;
        throw th;
    L5:
        if (this.mIsDestroy == false) goto L8;
        monitor-exit(r0);     // Catch: Throwable -> L13
        return;
    L8:
        Handler r1 = this.mPlayerQueueHandler;     // Catch: Throwable -> L13
        if (r1 == null) goto L11;
        r1.post(new e(this));     // Catch: Throwable -> L13
    L11:
        monitor-exit(r0);     // Catch: Throwable -> L13
    }

    public void play() {
        ThunderLog.release("ycall-Java", "ThunderAudioPcmPlayer play");
        Object r0 = this.mPlayerLock;
        monitor-enter(r0);
    L16:
        th = move-exception;
        throw th;
    L5:
        if (this.mIsDestroy == false) goto L7;
    L14:
        monitor-exit(r0);     // Catch: Throwable -> L16
        return;
    L7:
        if (this.mFilePath == null) goto L14;
        Handler r1 = this.mPlayerQueueHandler;     // Catch: Throwable -> L16
        if (r1 == null) goto L12;
        r1.post(new c(this));     // Catch: Throwable -> L16
    L12:
        monitor-exit(r0);     // Catch: Throwable -> L16
    }

    public synchronized int pullAudioPcmDataCallback(ByteBuffer r2) {
        monitor-enter(this);
        i r0 = this.mCallback;     // Catch: Throwable -> L16
        if (r0 == null) goto L8;
        int r3 = r0.a(r2);     // Catch: Throwable -> L16
        monitor-exit(this);
        return r3;
    L8:
        IThunderAudioPcmPlayerEventCallback r1 = this.mEventCallback;     // Catch: Throwable -> L16
        if (r1 == null) goto L14;
        int r4 = r1.onPullAudioPcmData(r2);     // Catch: Throwable -> L16
        monitor-exit(this);
        return r4;
    L14:
        monitor-exit(this);
        return 0;
    L16:
        th = move-exception;
        throw th;
    }

    public void resume() {
        ThunderLog.release("ycall-Java", "ThunderAudioPcmPlayer resume");
        Object r0 = this.mPlayerLock;
        monitor-enter(r0);
    L13:
        th = move-exception;
        throw th;
    L5:
        if (this.mIsDestroy == false) goto L8;
        monitor-exit(r0);     // Catch: Throwable -> L13
        return;
    L8:
        Handler r1 = this.mPlayerQueueHandler;     // Catch: Throwable -> L13
        if (r1 == null) goto L11;
        r1.post(new f(this));     // Catch: Throwable -> L13
    L11:
        monitor-exit(r0);     // Catch: Throwable -> L13
    }

    public void seek(long r6) {
        ThunderLog.release("ycall-Java", "ThunderAudioPcmPlayer seek timems = %d ", new Object[]{Long.valueOf(r6)});
        Object r0 = this.mPlayerLock;
        monitor-enter(r0);
    L16:
        th = move-exception;
        throw th;
    L5:
        if (this.mIsDestroy == false) goto L7;
    L14:
        monitor-exit(r0);     // Catch: Throwable -> L16
        return;
    L7:
        if (this.mFilePath == null) goto L14;
        Handler r1 = this.mPlayerQueueHandler;     // Catch: Throwable -> L16
        if (r1 == null) goto L12;
        r1.post(new g(this, r6));     // Catch: Throwable -> L16
    L12:
        monitor-exit(r0);     // Catch: Throwable -> L16
    }

    public void setPlayVolume(int r6) {
        ThunderLog.release("ycall-Java", "ThunderAudioPcmPlayer setPlayVolume volume = %d", new Object[]{Integer.valueOf(r6)});
        Object r0 = this.mPlayerLock;
        monitor-enter(r0);
    L16:
        th = move-exception;
        throw th;
    L5:
        if (this.mIsDestroy == false) goto L9;
        monitor-exit(r0);     // Catch: Throwable -> L16
        return;
    L9:
        if (r6 >= 0) goto L11;
        r6 = 0;
    L13:
        ThunderNative.audioFileSetPlayVolume(this.nativeCtx, r6);     // Catch: Throwable -> L16
        monitor-exit(r0);     // Catch: Throwable -> L16
        return;
    L11:
        if (r6 <= 100) goto L13;
        r6 = 100;
        goto L13
    }

    public synchronized void setPlayerEventCallback(IThunderAudioPcmPlayerEventCallback r3) {
        monitor-enter(this);
        ThunderLog.release("ycall-Java", "ThunderAudioPcmPlayer setPlayerEventCallback");     // Catch: Throwable -> L16
        if (this.mIsDestroy == false) goto L7;
        monitor-exit(this);
        return;
    L7:
        Object r0 = this.mCallbackLock;     // Catch: Throwable -> L16
        monitor-enter(r0);     // Catch: Throwable -> L16
        this.mEventCallback = r3;     // Catch: Throwable -> L13
        monitor-exit(r0);     // Catch: Throwable -> L13
        monitor-exit(this);
        return;
    L13:
        th = move-exception;
        throw th;     // Catch: Throwable -> L16
    L16:
        th = move-exception;
        throw th;
    }

    public int setPlayerLocalVolume(int r6) {
        ThunderLog.release("ycall-Java", "ThunderAudioPcmPlayer setPlayerLocalVolume volume = %d", new Object[]{Integer.valueOf(r6)});
        Object r0 = this.mPlayerLock;
        monitor-enter(r0);
    L12:
        th = move-exception;
        throw th;
    L5:
        if (this.mIsDestroy == true) goto L7;
        int r7 = ThunderNative.audioFileSetPlayerLocalVolume(this.nativeCtx, r6);     // Catch: Throwable -> L12
        monitor-exit(r0);     // Catch: Throwable -> L12
        return r7;
    L7:
        monitor-exit(r0);     // Catch: Throwable -> L12
        return -1;
    }

    public synchronized void setPlayerNotify(i r3) {
        monitor-enter(this);
        ThunderLog.release("ycall-Java", "ThunderAudioPcmPlayer setPlayerNotify");     // Catch: Throwable -> L16
        if (this.mIsDestroy == false) goto L7;
        monitor-exit(this);
        return;
    L7:
        Object r0 = this.mCallbackLock;     // Catch: Throwable -> L16
        monitor-enter(r0);     // Catch: Throwable -> L16
        this.mCallback = r3;     // Catch: Throwable -> L13
        monitor-exit(r0);     // Catch: Throwable -> L13
        monitor-exit(this);
        return;
    L13:
        th = move-exception;
        throw th;     // Catch: Throwable -> L16
    L16:
        th = move-exception;
        throw th;
    }

    public int setPlayerPublishVolume(int r6) {
        ThunderLog.release("ycall-Java", "ThunderAudioPcmPlayer setPlayerPublishVolume volume = %d", new Object[]{Integer.valueOf(r6)});
        Object r0 = this.mPlayerLock;
        monitor-enter(r0);
    L12:
        th = move-exception;
        throw th;
    L5:
        if (this.mIsDestroy == true) goto L7;
        int r7 = ThunderNative.audioFileSetPlayerPublishVolume(this.nativeCtx, r6);     // Catch: Throwable -> L12
        monitor-exit(r0);     // Catch: Throwable -> L12
        return r7;
    L7:
        monitor-exit(r0);     // Catch: Throwable -> L12
        return -1;
    }

    public void setPosition(int r3) {
        setPositionExtra(r3, this.mElevation, this.mDistance);
    }

    public void setPositionExtra(int r7, int r8, float r9) {
        ThunderLog.release("ycall-Java", "ThunderAudioPcmPlayer setPositionExtra:(azimuth=%d, elevation=%d, distance=%f)", new Object[]{Integer.valueOf(r7), Integer.valueOf(r8), Float.valueOf(r9)});
        Object r0 = this.mPlayerLock;
        monitor-enter(r0);
    L22:
        th = move-exception;
        throw th;
    L5:
        if (this.mIsDestroy == false) goto L9;
        monitor-exit(r0);     // Catch: Throwable -> L22
        return;
    L9:
        if (r7 >= (-180)) goto L11;
        r7 = -180;
    L14:
        if (r9 > 0.0f) goto L17;
        r9 = 1.0f;
    L19:
        this.mElevation = r8;     // Catch: Throwable -> L22
        this.mDistance = r9;     // Catch: Throwable -> L22
        ThunderNative.audioFileSetPosition(this.nativeCtx, r7, 0, r9);     // Catch: Throwable -> L22
        monitor-exit(r0);     // Catch: Throwable -> L22
        return;
    L17:
        if (r9 <= 100.0f) goto L19;
        r9 = 100.0f;
        goto L19
    L11:
        if (r7 <= 180) goto L14;
        r7 = 180;
        goto L14
    }

    public void setSemitone(int r6) {
        ThunderLog.release("ycall-Java", "ThunderAudioPcmPlayer setSemitone val = %d", new Object[]{Integer.valueOf(r6)});
        Object r0 = this.mPlayerLock;
        monitor-enter(r0);
    L16:
        th = move-exception;
        throw th;
    L5:
        if (this.mIsDestroy == false) goto L9;
        monitor-exit(r0);     // Catch: Throwable -> L16
        return;
    L9:
        if (r6 >= (-5)) goto L11;
        r6 = -5;
    L13:
        ThunderNative.audioFileSetSemitone(this.nativeCtx, r6);     // Catch: Throwable -> L16
        monitor-exit(r0);     // Catch: Throwable -> L16
        return;
    L11:
        if (r6 <= 5) goto L13;
        r6 = 5;
        goto L13
    }

    public void setTempo(float r8) {
        ThunderLog.release("ycall-Java", "ThunderAudioPcmPlayer setTempo tempo=%f", new Object[]{Float.valueOf(r8)});
        Object r0 = this.mPlayerLock;
        monitor-enter(r0);
    L17:
        th = move-exception;
        throw th;
    L5:
        if (this.mIsDestroy == false) goto L9;
        monitor-exit(r0);     // Catch: Throwable -> L17
        return;
    L9:
        if (r8 >= 0.5d) goto L12;
        r8 = 0.5f;
    L14:
        ThunderNative.audioFileSetTempo(this.nativeCtx, r8);     // Catch: Throwable -> L17
        monitor-exit(r0);     // Catch: Throwable -> L17
        return;
    L12:
        if (r8 <= 2.0f) goto L14;
        r8 = 2.0f;
        goto L14
    }

    public void setTotalPlayTimeMS(long r4) {
        Object r0 = this.mPlayerLock;
        monitor-enter(r0);
    L11:
        th = move-exception;
        throw th;
    L5:
        if (this.mIsDestroy == false) goto L8;
        monitor-exit(r0);     // Catch: Throwable -> L11
        return;
    L8:
        ThunderNative.audioPcmSetTotalTime(this.nativeCtx, r4);     // Catch: Throwable -> L11
        monitor-exit(r0);     // Catch: Throwable -> L11
    }

    public void stop() {
        ThunderLog.release("ycall-Java", "ThunderAudioPcmPlayer stop");
        Object r0 = this.mPlayerLock;
        monitor-enter(r0);
    L16:
        th = move-exception;
        throw th;
    L5:
        if (this.mIsDestroy == false) goto L7;
    L14:
        monitor-exit(r0);     // Catch: Throwable -> L16
        return;
    L7:
        if (this.mFilePath == null) goto L14;
        Handler r1 = this.mPlayerQueueHandler;     // Catch: Throwable -> L16
        if (r1 == null) goto L12;
        r1.post(new d(this));     // Catch: Throwable -> L16
    L12:
        monitor-exit(r0);     // Catch: Throwable -> L16
    }
}
