package com.thunder.livesdk;

import android.os.Handler;
import android.os.HandlerThread;
import com.inmobi.commons.core.configs.CrashConfig;
import com.thunder.livesdk.helper.ThunderNative;
import com.thunder.livesdk.log.ThunderLog;
import com.yy.audioengine.MainHandler;

/* JADX INFO: loaded from: classes4.dex */
public class ThunderAudioFilePlayer implements Comparable<ThunderAudioFilePlayer> {

    @Deprecated
    private final int AUDIO_PLAY_EVENT_ERROR;

    @Deprecated
    private final int AUDIO_PLAY_EVENT_VOLUME;

    @Deprecated
    private final int PLAY_EVENT_PLAYING;
    private j mCallback;
    private Object mCallbackLock;
    private float mDistance;
    private int mElevation;
    private IThunderAudioFilePlayerEventCallback mEventCallback;
    private String mFilePath;
    private boolean mIsDestroy;
    private boolean mIsMixStandard;
    private Object mPlayerLock;
    private Handler mPlayerQueueHandler;
    private HandlerThread mPlayerQueueThread;
    private long nativeCtx;

    class a implements Runnable {
        final /* synthetic */ ThunderAudioFilePlayer a;

        a(ThunderAudioFilePlayer r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            ThunderNative.audioFileOpen(ThunderAudioFilePlayer.access$000(this.a), ThunderAudioFilePlayer.access$100(this.a));
        }
    }

    class b implements Runnable {
        final /* synthetic */ ThunderAudioFilePlayer a;

        b(ThunderAudioFilePlayer r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            ThunderNative.audioFileClose(ThunderAudioFilePlayer.access$000(this.a));
        }
    }

    class c implements Runnable {
        final /* synthetic */ ThunderAudioFilePlayer a;

        c(ThunderAudioFilePlayer r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            ThunderNative.audioFilePlay(ThunderAudioFilePlayer.access$000(this.a));
        }
    }

    class d implements Runnable {
        final /* synthetic */ ThunderAudioFilePlayer a;

        d(ThunderAudioFilePlayer r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            ThunderNative.audioFileStop(ThunderAudioFilePlayer.access$000(this.a));
        }
    }

    class e implements Runnable {
        final /* synthetic */ ThunderAudioFilePlayer a;

        e(ThunderAudioFilePlayer r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            ThunderNative.audioFilePause(ThunderAudioFilePlayer.access$000(this.a));
        }
    }

    class f implements Runnable {
        final /* synthetic */ ThunderAudioFilePlayer a;

        f(ThunderAudioFilePlayer r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            ThunderNative.audioFileResume(ThunderAudioFilePlayer.access$000(this.a));
        }
    }

    class g implements Runnable {
        final /* synthetic */ long a;
        final /* synthetic */ ThunderAudioFilePlayer b;

        g(ThunderAudioFilePlayer r1, long r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            ThunderNative.audioFileSeek(ThunderAudioFilePlayer.access$000(this.b), this.a);
        }
    }

    class h implements Runnable {
        final /* synthetic */ int a;
        final /* synthetic */ int b;
        final /* synthetic */ ThunderAudioFilePlayer c;

        h(ThunderAudioFilePlayer r1, int r2, int r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (ThunderAudioFilePlayer.access$200(this.c) == false) goto L5;
            return;
        L5:
            Object r0 = ThunderAudioFilePlayer.access$300(this.c);
            monitor-enter(r0);
        L28:
            th = move-exception;
            throw th;
        L8:
            if (ThunderAudioFilePlayer.access$400(this.c) == null) goto L24;
            switch(this.a) {
                case 1: goto L22;
                case 2: goto L18;
                case 3: goto L16;
                case 4: goto L15;
                case 5: goto L14;
                case 6: goto L13;
                case 7: goto L12;
                case 8: goto L26;
                case 9: goto L22;
                default: goto L26;
            };     // Catch: Throwable -> L28
        L12:
            ThunderAudioFilePlayer.access$400(this.c).f(this.b);     // Catch: Throwable -> L28
            goto L26
        L13:
            ThunderAudioFilePlayer.access$400(this.c).onAudioFilePlayEnd();     // Catch: Throwable -> L28
            goto L26
        L14:
            ThunderAudioFilePlayer.access$400(this.c).e();     // Catch: Throwable -> L28
            goto L26
        L15:
            ThunderAudioFilePlayer.access$400(this.c).c();     // Catch: Throwable -> L28
            goto L26
        L16:
            ThunderAudioFilePlayer.access$400(this.c).b();     // Catch: Throwable -> L28
            goto L26
        L22:
            j r1 = ThunderAudioFilePlayer.access$400(this.c);     // Catch: Throwable -> L28
            int r2 = this.b;     // Catch: Throwable -> L28
        L20:
            r1.a(r2);     // Catch: Throwable -> L28
        L26:
            monitor-exit(r0);     // Catch: Throwable -> L28
            return;
        L18:
            if (this.b == 0) goto L21;
            r1 = ThunderAudioFilePlayer.access$400(this.c);     // Catch: Throwable -> L28
            r2 = this.b;     // Catch: Throwable -> L28
            goto L20
        L21:
            ThunderAudioFilePlayer.access$400(this.c).d();     // Catch: Throwable -> L28
            goto L26
        L24:
            if (ThunderAudioFilePlayer.access$500(this.c) == null) goto L26;
            ThunderAudioFilePlayer.access$500(this.c).onAudioFileStateChange(this.a, this.b);     // Catch: Throwable -> L28
            goto L26
        }
    }

    class i implements Runnable {
        final /* synthetic */ long a;
        final /* synthetic */ long b;
        final /* synthetic */ long c;
        final /* synthetic */ ThunderAudioFilePlayer d;

        i(ThunderAudioFilePlayer r1, long r2, long r4, long r6) {
            this.d = r1;
            this.a = r2;
            this.b = r4;
            this.c = r6;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (ThunderAudioFilePlayer.access$200(this.d) == false) goto L6;
            ThunderLog.release("ycall-Java", " chorus: onAudioFileVolume mIsDestroy is true");
            return;
        L6:
            Object r0 = ThunderAudioFilePlayer.access$300(this.d);
            monitor-enter(r0);
        L28:
            th = move-exception;
            throw th;
        L9:
            if (ThunderAudioFilePlayer.access$400(this.d) == null) goto L18;
            if (ThunderLog.isInfoValid() == false) goto L13;
            ThunderLog.info("ycall-Java", " chorus: volume[%d], currentMs[%d], totalMs[%d].", new Object[]{Long.valueOf(this.a), Long.valueOf(this.b), Long.valueOf(this.c)});     // Catch: Throwable -> L28
        L13:
            ThunderAudioFilePlayer.access$400(this.d).onAudioFileVolume(this.a, this.b, this.c);     // Catch: Throwable -> L28
            if (this.d.isMixStandard() == false) goto L26;
            int r2 = (int) this.a;     // Catch: Throwable -> L28
            int r1 = (int) this.b;     // Catch: Throwable -> L28
            long r3 = this.c;     // Catch: Throwable -> L28
        L16:
            ThunderNative.sendAudioFilePlayerInfo(r2, r1, (int) r3);     // Catch: Throwable -> L28
        L26:
            monitor-exit(r0);     // Catch: Throwable -> L28
            return;
        L18:
            if (ThunderAudioFilePlayer.access$500(this.d) != null) goto L20;
            ThunderLog.release("ycall-Java", " chorus: onAudioFileVolume mIsDestroy is null");     // Catch: Throwable -> L28
            goto L26
        L20:
            if (ThunderLog.isInfoValid() == false) goto L22;
            ThunderLog.info("ycall-Java", " evt chorus: volume[%d], currentMs[%d], totalMs[%d].", new Object[]{Long.valueOf(this.a), Long.valueOf(this.b), Long.valueOf(this.c)});     // Catch: Throwable -> L28
        L22:
            ThunderAudioFilePlayer.access$500(this.d).onAudioFileVolume(this.a, this.b, this.c);     // Catch: Throwable -> L28
            if (this.d.isMixStandard() == false) goto L26;
            r2 = (int) this.a;     // Catch: Throwable -> L28
            r1 = (int) this.b;     // Catch: Throwable -> L28
            r3 = this.c;     // Catch: Throwable -> L28
            goto L16
        }
    }

    @Deprecated
    public interface j {
        void a(int r1);

        void b();

        void c();

        void d();

        void e();

        void f(int r1);

        void onAudioFilePlayEnd();

        void onAudioFileVolume(long r1, long r3, long r5);
    }

    public ThunderAudioFilePlayer() {
        this.mCallbackLock = new Object();
        this.mPlayerLock = new Object();
        this.mCallback = null;
        this.mEventCallback = null;
        this.nativeCtx = 0;
        this.mIsDestroy = false;
        this.mFilePath = null;
        this.mIsMixStandard = false;
        this.mElevation = 0;
        this.mDistance = 1.0f;
        this.PLAY_EVENT_PLAYING = 2;
        this.AUDIO_PLAY_EVENT_VOLUME = 8;
        this.AUDIO_PLAY_EVENT_ERROR = 9;
        this.nativeCtx = ThunderNative.createAudioFilePlayer(this);
        com.yy.base.taskexecutor.hook.b r0 = new com.yy.base.taskexecutor.hook.b("PlayerQueueThread", "\u200bcom.thunder.livesdk.ThunderAudioFilePlayer", "com.thunder.livesdk.ThunderAudioFilePlayer#<init>");
        this.mPlayerQueueThread = r0;
        com.yy.base.taskexecutor.hook.f.h(r0, "\u200bcom.thunder.livesdk.ThunderAudioFilePlayer").start();
        this.mPlayerQueueHandler = new Handler(this.mPlayerQueueThread.getLooper());
    }

    static /* synthetic */ long access$000(ThunderAudioFilePlayer r2) {
        return r2.nativeCtx;
    }

    static /* synthetic */ String access$100(ThunderAudioFilePlayer r0) {
        return r0.mFilePath;
    }

    static /* synthetic */ boolean access$200(ThunderAudioFilePlayer r0) {
        return r0.mIsDestroy;
    }

    static /* synthetic */ Object access$300(ThunderAudioFilePlayer r0) {
        return r0.mCallbackLock;
    }

    static /* synthetic */ j access$400(ThunderAudioFilePlayer r0) {
        return r0.mCallback;
    }

    static /* synthetic */ IThunderAudioFilePlayerEventCallback access$500(ThunderAudioFilePlayer r0) {
        return r0.mEventCallback;
    }

    public void close() {
        ThunderLog.release("ycall-Java", "ThunderAudioFilePlayer close");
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
    public int compareTo2(ThunderAudioFilePlayer r1) {
        r1.getClass();
        if (this != r1) goto L6;
        return 0;
    L6:
        return 1;
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(ThunderAudioFilePlayer r1) {
        return compareTo2(r1);
    }

    public void destroyAudioFilePlayer() {
        ThunderLog.release("ycall-Java", "ThunderAudioFilePlayer destroyAudioFilePlayer");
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
        ThunderLog.error("ycall-Java", "ThunderAudioFilePlayer destroyAudioFilePlayer, exception: " + e.getMessage());     // Catch: Throwable -> L9
        goto L13
    }

    public void enablePublish(boolean r6) {
        ThunderLog.release("ycall-Java", "ThunderAudioFilePlayer enablePublish: enable=%b", new Object[]{Boolean.valueOf(r6)});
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
        ThunderLog.release("ycall-Java", "ThunderAudioFilePlayer enableVolumeNotify enable = %b, interval=%d ", new Object[]{Boolean.valueOf(r6), Integer.valueOf(r7)});     // Catch: Throwable -> L20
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
        destroyAudioFilePlayer();
    }

    public int getAudioTrackCount() {
        ThunderLog.release("ycall-Java", "ThunderAudioFilePlayer getAudioTrackCount ");
        Object r0 = this.mPlayerLock;
        monitor-enter(r0);
    L12:
        th = move-exception;
        throw th;
    L5:
        if (this.mIsDestroy == true) goto L7;
        int r2 = (int) ThunderNative.audioFileGetAudioTrackCount(this.nativeCtx);     // Catch: Throwable -> L12
        monitor-exit(r0);     // Catch: Throwable -> L12
        return r2;
    L7:
        monitor-exit(r0);     // Catch: Throwable -> L12
        return 0;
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

    public synchronized boolean isMixStandard() {
        monitor-enter(this);
        boolean r0 = this.mIsMixStandard;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    public synchronized void notifyAudioFileInfo(int r2, int r3, int r4, int r5) {
        monitor-enter(this);
        IThunderAudioFilePlayerEventCallback r0 = this.mEventCallback;     // Catch: Throwable -> L8
        if (r0 == null) goto L6;
        r0.onAudioFileInfo(r2, r3, r4, r5);     // Catch: Throwable -> L8
    L6:
        monitor-exit(this);
        return;
    L8:
        th = move-exception;
        throw th;
    }

    public synchronized void onAudioFileVolume(long r11, long r13, long r15) {
        monitor-enter(this);
        MainHandler.getInstance().post(new i(this, r11, r13, r15));     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public void onPlayEvent(int r4, int r5) {
        ThunderLog.release("ycall-Java", "ThunderAudioFilePlayer onPlayEvent event = %d, errorCode = %d", new Object[]{Integer.valueOf(r4), Integer.valueOf(r5)});
        MainHandler.getInstance().post(new h(this, r4, r5));
    }

    public void open(String r5) {
        ThunderLog.release("ycall-Java", "ThunderAudioFilePlayer open path = %s", new Object[]{r5});
        this.mFilePath = r5;
        Object r0 = this.mPlayerLock;
        monitor-enter(r0);
    L15:
        th = move-exception;
        throw th;
    L5:
        if (this.mIsDestroy == true) goto L13;
        if (r5 == null) goto L13;
        Handler r6 = this.mPlayerQueueHandler;     // Catch: Throwable -> L15
        if (r6 == null) goto L11;
        r6.post(new a(this));     // Catch: Throwable -> L15
    L11:
        monitor-exit(r0);     // Catch: Throwable -> L15
        return;
    L13:
        monitor-exit(r0);     // Catch: Throwable -> L15
    }

    public void pause() {
        ThunderLog.release("ycall-Java", "ThunderAudioFilePlayer pause");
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
        ThunderLog.release("ycall-Java", "ThunderAudioFilePlayer play");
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

    public void resume() {
        ThunderLog.release("ycall-Java", "ThunderAudioFilePlayer resume");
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
        ThunderLog.release("ycall-Java", "ThunderAudioFilePlayer seek timems = %d ", new Object[]{Long.valueOf(r6)});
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

    public int selectAudioTrack(int r9) {
        int r5 = 0;
        ThunderLog.release("ycall-Java", "ThunderAudioFilePlayer selectAudioTrack audioTrack = %d", new Object[]{Integer.valueOf(r9)});
        Object r0 = this.mPlayerLock;
        monitor-enter(r0);
    L22:
        th = move-exception;
        throw th;
    L5:
        if (this.mIsDestroy == false) goto L8;
        monitor-exit(r0);     // Catch: Throwable -> L22
        return -1;
    L8:
        int r1 = getAudioTrackCount();     // Catch: Throwable -> L22
        if (r1 == 0) goto L20;
        if (r9 < 0) goto L20;
        if (r9 < r1) goto L15;
        r9 = r1 - 1;     // Catch: Throwable -> L22
    L15:
        if (ThunderNative.audioFileSelectAudioTrack(this.nativeCtx, r9) == 1) goto L18;
        r5 = -1;
    L18:
        monitor-exit(r0);     // Catch: Throwable -> L22
        return r5;
    L20:
        monitor-exit(r0);     // Catch: Throwable -> L22
        return -1;
    }

    public int setLooping(int r6) {
        ThunderLog.release("ycall-Java", "ThunderAudioFilePlayer setLooping cycle = %d", new Object[]{Integer.valueOf(r6)});
        Object r0 = this.mPlayerLock;
        monitor-enter(r0);
    L12:
        th = move-exception;
        throw th;
    L5:
        if (this.mIsDestroy == true) goto L7;
        int r7 = (int) ThunderNative.audioFileSetLooping(this.nativeCtx, r6);     // Catch: Throwable -> L12
        monitor-exit(r0);     // Catch: Throwable -> L12
        return r7;
    L7:
        monitor-exit(r0);     // Catch: Throwable -> L12
        return -1;
    }

    public synchronized void setMixStandard(boolean r5) {
        monitor-enter(this);
        ThunderNative.makeBehaviorEvent("af_player", "setMixStandard", String.valueOf(r5), 2);     // Catch: Throwable -> L16
        Object r0 = this.mPlayerLock;     // Catch: Throwable -> L16
        monitor-enter(r0);     // Catch: Throwable -> L16
        this.mIsMixStandard = r5;     // Catch: Throwable -> L13
        if (r5 == true) goto L8;
    L10:
        monitor-exit(r0);     // Catch: Throwable -> L13
        monitor-exit(this);
        return;
    L8:
        if (this.mIsDestroy == true) goto L10;
        ThunderNative.enableAudioFileVolumeCallback(this.nativeCtx, true, 1000);     // Catch: Throwable -> L13
    L13:
        th = move-exception;
        throw th;     // Catch: Throwable -> L16
    L16:
        th = move-exception;
        throw th;
    }

    public void setPlayVolume(int r6) {
        ThunderLog.release("ycall-Java", "ThunderAudioFilePlayer setPlayVolume volume = %d", new Object[]{Integer.valueOf(r6)});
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

    public synchronized void setPlayerEventCallback(IThunderAudioFilePlayerEventCallback r3) {
        monitor-enter(this);
        ThunderLog.release("ycall-Java", "ThunderAudioFilePlayer setPlayerEventCallback");     // Catch: Throwable -> L16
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
        ThunderLog.release("ycall-Java", "ThunderAudioFilePlayer setPlayerLocalVolume volume = %d", new Object[]{Integer.valueOf(r6)});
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

    @Deprecated
    public synchronized void setPlayerNotify(j r3) {
        monitor-enter(this);
        ThunderLog.release("ycall-Java", "ThunderAudioFilePlayer setPlayerNotify");     // Catch: Throwable -> L16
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
        ThunderLog.release("ycall-Java", "ThunderAudioFilePlayer setPlayerPublishVolume volume = %d", new Object[]{Integer.valueOf(r6)});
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
        ThunderLog.release("ycall-Java", "ThunderAudioFilePlayer setPositionExtra:(azimuth=%d, elevation=%d, distance=%f)", new Object[]{Integer.valueOf(r7), Integer.valueOf(r8), Float.valueOf(r9)});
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
        ThunderLog.release("ycall-Java", "ThunderAudioFilePlayer setSemitone val = %d", new Object[]{Integer.valueOf(r6)});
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
        ThunderLog.release("ycall-Java", "ThunderAudioFilePlayer setTempo tempo=%f", new Object[]{Float.valueOf(r8)});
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

    public void stop() {
        ThunderLog.release("ycall-Java", "ThunderAudioFilePlayer stop");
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
