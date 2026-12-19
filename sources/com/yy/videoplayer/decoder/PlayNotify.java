package com.yy.videoplayer.decoder;

import com.yy.base.taskexecutor.hook.f;
import com.yy.base.taskexecutor.hook.h;
import com.yy.videoplayer.utils.k;
import com.yy.videoplayer.utils.n;
import java.lang.ref.WeakReference;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: loaded from: classes10.dex */
public class PlayNotify {
    BlockingQueue<ViewNotifyEvent> eveq;
    long lastDraw;
    int lastStatus;
    private boolean mIsRunNotifyThread;
    long mStreamId;
    long mUserGroupId;
    WeakReference<PlayListner> mWpl;
    NotifyTask nTaskRua;
    Thread notifyThread;
    Timer playTimer;

    /* JADX INFO: renamed from: com.yy.videoplayer.decoder.PlayNotify$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    private class NotifyTask implements Runnable {
        final /* synthetic */ PlayNotify this$0;

        private NotifyTask(PlayNotify r1) {
            this.this$0 = r1;
        }

        /* synthetic */ NotifyTask(PlayNotify r1, AnonymousClass1 r2) {
            this(r1);
        }

        @Override // java.lang.Runnable
        public void run() {
        L4:
            if (PlayNotify.access$200(this.this$0) == false) goto L31;
            ViewNotifyEvent r1 = this.this$0.eveq.take();     // Catch: Exception -> L29
            n.f(this, "[Decoder ]", "videoview notify eventType:%d", new Object[]{Integer.valueOf(r1.type)});     // Catch: Exception -> L29
            YYVideoLibMgr r7 = YYVideoLibMgr.instance();     // Catch: Exception -> L29
            PlayNotify r2 = this.this$0;     // Catch: Exception -> L29
            r7.onViewPlayEventNotify(r2.mUserGroupId, r2.mStreamId, r1.type, r1.happenTime);     // Catch: Exception -> L29
            if (r1.type != (-1)) goto L9;
            n.e(this, "[Decoder ]", "view notify exit");     // Catch: Exception -> L29
            return;
        L9:
            WeakReference<PlayListner> r3 = this.this$0.mWpl;     // Catch: Exception -> L29
            if (r3 == null) goto L11;
            PlayListner r4 = r3.get();     // Catch: Exception -> L29
            if (r4 == null) goto L4;
            int r5 = r1.type;     // Catch: Exception -> L29
            if (r5 != (-2)) goto L16;
            n.e(this, "[Decoder ]", "view notify NOFRAME");     // Catch: Exception -> L29
            r4.OnNoFrameCnt(r1.noFrameCnt);     // Catch: Exception -> L29
            goto L4
        L16:
            if (r5 != 0) goto L17;
            n.e(this, "[Decoder ]", "view notify START");     // Catch: Exception -> L29
            r4.OnPlayStart(r1.happenTime);     // Catch: Exception -> L29
            goto L4
        L17:
            if (r5 != 1) goto L19;
            n.e(this, "[Decoder ]", "view notify END");     // Catch: Exception -> L29
            r4.OnPlayEnd();     // Catch: Exception -> L29
            goto L4
        L19:
            if (r5 != 2) goto L21;
            n.f(this, "[Decoder ]", "view notify PAUSE %d", new Object[]{Long.valueOf(r1.interval)});     // Catch: Exception -> L29
            r4.OnPlayPause(r1.interval);     // Catch: Exception -> L29
            goto L4
        L21:
            if (r5 != 3) goto L4;
            n.f(this, "[Decoder ]", "view notify RESUME %d", new Object[]{Long.valueOf(r1.interval)});     // Catch: Exception -> L29
            r4.OnPlayResume(r1.interval);     // Catch: Exception -> L29
            goto L4
        L11:
            n.e(this, "[Decoder ]", "view notify no event listner");     // Catch: Exception -> L29
        L29:
            e = move-exception;
            n.e(this, "[Decoder ]", "Failed to take ViewNotifyEvent, exception:" + e.toString());
            goto L4
        }
    }

    private class PlayCheckingTask extends TimerTask {
        final /* synthetic */ PlayNotify this$0;

        private PlayCheckingTask(PlayNotify r1) {
            this.this$0 = r1;
        }

        /* synthetic */ PlayCheckingTask(PlayNotify r1, AnonymousClass1 r2) {
            this(r1);
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            long r0 = System.currentTimeMillis();
            PlayNotify r2 = this.this$0;
            if ((r0 - r2.lastDraw) <= 2000) goto L17;
            int r1 = r2.lastStatus;
            if (r1 == 3) goto L7;
            if (r1 == 0) goto L7;
            return;
        L7:
            r2.lastStatus = 2;
        L12:
            e = move-exception;
            n.d(this, "[Decoder ]", "Failed to put START ViewNotifyEvent, exception:%s", new Object[]{e});
            return;
        L9:
            if (r2.eveq.remainingCapacity() <= 0) goto L19;
            PlayNotify r3 = this.this$0;     // Catch: Exception -> L12
            r3.eveq.put(new ViewNotifyEvent(r3.lastStatus, System.currentTimeMillis() - this.this$0.lastDraw, k.b()));     // Catch: Exception -> L12
            return;
        L19:
            return;
        }
    }

    public interface PlayListner {
        void OnNoFrameCnt(int r1);

        void OnPlayEnd();

        void OnPlayPause(long r1);

        void OnPlayResume(long r1);

        void OnPlayStart(long r1);
    }

    static class ViewNotifyEvent {
        long happenTime;
        long interval;
        int noFrameCnt;
        int type;

        ViewNotifyEvent(int r1, int r2) {
            this.type = r1;
            this.noFrameCnt = r2;
        }

        ViewNotifyEvent(int r1, long r2, long r4) {
            this.type = r1;
            this.interval = r2;
            this.happenTime = r4;
        }
    }

    public PlayNotify() {
        this.mIsRunNotifyThread = true;
        this.lastStatus = 1;
        this.lastDraw = System.currentTimeMillis();
        this.eveq = new LinkedBlockingQueue(10);
    }

    static /* synthetic */ boolean access$200(PlayNotify r0) {
        return r0.mIsRunNotifyThread;
    }

    public void DrawNotify() {
        int r0 = this.lastStatus;
        if (r0 == 2) goto L6;
        if (r0 == 1) goto L6;
    L14:
        this.lastDraw = System.currentTimeMillis();
        return;
    L6:
        if (this.eveq.remainingCapacity() <= 0) goto L14;
        this.lastStatus ^= 1;
    L12:
        e = move-exception;
        n.d(this, "[Decoder ]", "Failed to put START ViewNotifyEvent, exception:%s", new Object[]{e});
        goto L14
    L9:
        if (this.eveq.remainingCapacity() <= 0) goto L14;
        this.eveq.put(new ViewNotifyEvent(this.lastStatus, System.currentTimeMillis() - this.lastDraw, k.b()));     // Catch: Exception -> L12
        goto L14
    }

    public void EndPlay(boolean r9) {
        this.lastStatus = 1;
        if (r9 == false) goto L13;
    L8:
        e = move-exception;
        n.d(this, "[Decoder ]", "Failed to put END ViewNotifyEvent, exception:%s", new Object[]{e});
        return;
    L5:
        if (this.eveq.remainingCapacity() <= 0) goto L14;
        this.eveq.put(new ViewNotifyEvent(this.lastStatus, System.currentTimeMillis() - this.lastDraw, k.b()));     // Catch: Exception -> L8
        return;
    L14:
        return;
    }

    public void Init() {
        h r2 = new h("\u200bcom.yy.videoplayer.decoder.PlayNotify", "com.yy.videoplayer.decoder.PlayNotify#Init");     // Catch: Exception -> L5
        this.playTimer = r2;     // Catch: Exception -> L5
        AnonymousClass1 r8 = null;
        r2.schedule(new PlayCheckingTask(this, r8), 10, 1000);     // Catch: Exception -> L5
        this.nTaskRua = new NotifyTask(this, r8);     // Catch: Exception -> L5
        f r3 = new f(null, this.nTaskRua, "PlayNotify", 262144, "\u200bcom.yy.videoplayer.decoder.PlayNotify", "com.yy.videoplayer.decoder.PlayNotify#Init");     // Catch: Exception -> L5
        this.notifyThread = r3;     // Catch: Exception -> L5
        f.h(r3, "\u200bcom.yy.videoplayer.decoder.PlayNotify").start();     // Catch: Exception -> L5
        return;
    L5:
        n.c(this, "[Decoder ]", "failed to init notifier");
    }

    public void NoFrameNotify(int r4) {
        this.eveq.put(new ViewNotifyEvent(-2, r4));     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        n.d(this, "[Decoder ]", "Failed to put NOFRAME ViewNotifyEvent, exception:%s", new Object[]{e});
    }

    public void Release() {
        this.eveq.clear();     // Catch: Exception -> L4
        this.playTimer.cancel();     // Catch: Exception -> L4
        this.eveq.put(new ViewNotifyEvent(-1, System.currentTimeMillis() - this.lastDraw, k.b()));     // Catch: Exception -> L4
        this.mIsRunNotifyThread = false;     // Catch: Exception -> L4
        this.notifyThread.interrupt();     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        n.c(this, "[Decoder ]", "release exception:" + e.toString());
    }

    public long getStreamId() {
        return this.mStreamId;
    }

    public long getUserGroupId() {
        return this.mUserGroupId;
    }

    public void setPlayListner(PlayListner r2) {
        this.mWpl = new WeakReference(r2);
    }

    public void setVideoIds(long r1, long r3) {
        this.mUserGroupId = r1;
        this.mStreamId = r3;
    }
}
