package com.yy.hiyo.record;

import android.media.MediaPlayer;
import android.text.TextUtils;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.record.base.AudioPlayInfo;
import java.io.IOException;

/* JADX INFO: loaded from: classes9.dex */
public class b {
    private MediaPlayer a;
    private AudioPlayInfo b;
    private com.yy.hiyo.record.g c;
    private boolean d;
    private com.yy.base.taskexecutor.j e;
    private j f;
    private Runnable g;
    private MediaPlayer.OnErrorListener h;
    private MediaPlayer.OnCompletionListener i;
    private MediaPlayer.OnPreparedListener j;

    class a implements j {
        final /* synthetic */ b a;

        a(b r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.record.j
        public void a(boolean r2) {
            if (b.a(this.a) == true) goto L6;
            if (r2 == false) goto L6;
            this.a.v();
        L6:
            b.b(this.a, r2);
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.record.b$b, reason: collision with other inner class name */
    class RunnableC2255b implements Runnable {
        final /* synthetic */ b a;

        RunnableC2255b(b r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (b.c(this.a) != null) goto L5;
            return;
        L5:
            if (b.c(this.a).isProgress == true) goto L7;
            return;
        L7:
            if (this.a.q() == false) goto L12;
            b.c(this.a).setTime(b.e(this.a).getCurrentPosition());
            b.g(this.a).execute(this, b.f(this.a));
            return;
        }
    }

    class c implements MediaPlayer.OnErrorListener {
        final /* synthetic */ b a;

        c(b r1) {
            this.a = r1;
        }

        @Override // android.media.MediaPlayer.OnErrorListener
        public boolean onError(MediaPlayer r4, int r5, int r6) {
            com.yy.base.logger.m.d("AudioPlayer", "MediaPlayer.OnErrorListener#onError what: %s, extra: %s", new Object[]{Integer.valueOf(r5), Integer.valueOf(r6)});
            if (b.c(this.a) == null) goto L5;
            b.h(this.a, 251, "mPlayer audio error, with what: " + r5);
        L5:
            b.i(this.a);
            return true;
        }
    }

    class d implements MediaPlayer.OnCompletionListener {
        final /* synthetic */ b a;

        d(b r1) {
            this.a = r1;
        }

        @Override // android.media.MediaPlayer.OnCompletionListener
        public void onCompletion(MediaPlayer r3) {
            com.yy.base.logger.m.l("AudioPlayer", "MediaPlayer.OnCompletionListener#onCompletion", new Object[0]);
            if (b.c(this.a) == null) goto L5;
            b.c(this.a).setState(AudioPlayInfo.State.COMPLETE);
        L5:
            b.i(this.a);
        }
    }

    class e implements MediaPlayer.OnPreparedListener {
        final /* synthetic */ b a;

        e(b r1) {
            this.a = r1;
        }

        @Override // android.media.MediaPlayer.OnPreparedListener
        public void onPrepared(MediaPlayer r3) {
            com.yy.base.logger.m.l("AudioPlayer", "MediaPlayer.OnPreparedListener#onPrepared", new Object[0]);
            b.j(this.a);
        }
    }

    class f implements Runnable {
        final /* synthetic */ b a;

        f(b r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            b.k(this.a);
        }
    }

    class g implements Runnable {
        final /* synthetic */ long a;
        final /* synthetic */ b b;

        g(b r1, long r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.b.q() == true) goto L5;
            return;
        L5:
            if (this.a < 0) goto L9;
            b.e(this.b).pause();
            b.l(this.b);
            return;
        }
    }

    class h implements Runnable {
        final /* synthetic */ long a;
        final /* synthetic */ b b;

        h(b r1, long r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.b.q() == false) goto L5;
            return;
        L5:
            if (this.a <= 0) goto L9;
            b.e(this.b).start();
            b.e(this.b).seekTo((int) this.a);
            b.d(this.b);
            return;
        }
    }

    class i implements Runnable {
        final /* synthetic */ b a;

        i(b r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            b.i(this.a);
        }
    }

    private b(AudioPlayInfo r2) {
        this.d = true;
        this.f = new a(this);
        this.g = new RunnableC2255b(this);
        this.h = new c(this);
        this.i = new d(this);
        this.j = new e(this);
        this.b = r2;
        this.e = u.k();
        this.a = new MediaPlayer();
    }

    static /* synthetic */ boolean a(b r0) {
        return r0.d;
    }

    static /* synthetic */ boolean b(b r0, boolean r1) {
        r0.d = r1;
        return r1;
    }

    static /* synthetic */ AudioPlayInfo c(b r0) {
        return r0.b;
    }

    static /* synthetic */ void d(b r0) {
        r0.t();
    }

    static /* synthetic */ MediaPlayer e(b r0) {
        return r0.a;
    }

    static /* synthetic */ long f(b r2) {
        return r2.o();
    }

    static /* synthetic */ com.yy.base.taskexecutor.j g(b r0) {
        return r0.e;
    }

    static /* synthetic */ void h(b r0, int r1, String r2) {
        r0.s(r1, r2);
    }

    static /* synthetic */ void i(b r0) {
        r0.z();
    }

    static /* synthetic */ void j(b r0) {
        r0.u();
    }

    static /* synthetic */ void k(b r0) {
        r0.x();
    }

    static /* synthetic */ void l(b r0) {
        r0.r();
    }

    public static b m(AudioPlayInfo r3) throws IllegalArgumentException {
        com.yy.base.logger.m.l("AudioPlayer", "createPlayer AudioPlayInfo: %s", new Object[]{r3});
        if (r3 == null) goto L7;
        return new b(r3);
    L7:
        throw new IllegalArgumentException("AudioPlayInfo must not be empty!");
    }

    private com.yy.hiyo.record.g n() {
        if (this.c != null) goto L14;
        monitor-enter(this);
    L10:
        th = move-exception;
        throw th;
    L6:
        if (this.c != null) goto L8;
        this.c = new com.yy.hiyo.record.g(this.b);     // Catch: Throwable -> L10
    L8:
        monitor-exit(this);     // Catch: Throwable -> L10
    L14:
        return this.c;
    }

    private long o() {
        AudioPlayInfo r0 = this.b;
        if (r0 == null) goto L7;
        long r1 = r0.progressInterval;
        if (r1 <= 0) goto L9;
        return r1;
    L9:
        return 200;
    L7:
        return 200;
    }

    private void p(AudioPlayInfo r3) throws IOException {
        this.a.setOnErrorListener(this.h);
        this.a.setOnCompletionListener(this.i);
        this.a.setOnPreparedListener(this.j);
        this.a.setDataSource(r3.getFilePath());
        this.a.setAudioStreamType(r3.streamType);
    }

    private void r() {
        this.b.setState(AudioPlayInfo.State.PAUSE);
        n().t();
        this.d = true;
    }

    private void s(int r3, String r4) {
        AudioPlayInfo r0 = this.b;
        r0.error = new com.yy.hiyo.record.base.a(r3, r4);
        this.b.setState(AudioPlayInfo.State.ERROR);
    }

    private void t() {
        this.b.setState(AudioPlayInfo.State.RESUME);
        this.e.execute(this.g, o());
        n().q(this.f);
    }

    private void u() {
        this.b.setState(AudioPlayInfo.State.START);
        this.e.execute(this.g, o());
        n().q(this.f);
    }

    private void x() {
        p(this.b);     // Catch: Exception -> L4
        this.a.prepare();     // Catch: Exception -> L4
        this.b.setTotalTime(this.a.getDuration());     // Catch: Exception -> L4
        this.a.start();     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        com.yy.base.logger.m.e("AudioPlayer", e);
        s(252, "playAudio failed, " + e.getMessage());
    }

    private void z() {
        com.yy.base.logger.m.l("AudioPlayer", "safeStop", new Object[0]);
        this.a.setOnErrorListener(null);     // Catch: Throwable -> L5 Exception -> L7
        this.a.setOnCompletionListener(null);     // Catch: Throwable -> L5 Exception -> L7
        this.a.setOnPreparedListener(null);     // Catch: Throwable -> L5 Exception -> L7
        this.a.stop();     // Catch: Throwable -> L5 Exception -> L7
        this.a.reset();     // Catch: Throwable -> L5 Exception -> L7
        this.a.release();     // Catch: Throwable -> L5 Exception -> L7
        this.b.setState(AudioPlayInfo.State.RELEASED);     // Catch: Throwable -> L5 Exception -> L7
    L9:
        n().t();
        this.d = true;
        return;
    L5:
        th = move-exception;
        n().t();
        this.d = true;
        throw th;
    L7:
        e = move-exception;
        com.yy.base.logger.m.c("AudioPlayer", "safeStop", e, new Object[0]);     // Catch: Throwable -> L5
        goto L9
    }

    public void A() {
        com.yy.base.logger.m.l("AudioPlayer", "stopPlay", new Object[0]);
        this.b.setState(AudioPlayInfo.State.STOP);
        this.e.execute(new i(this), 0);
    }

    public boolean q() {
        AudioPlayInfo r0 = this.b;
        if (r0 != null) goto L5;
        return false;
    L5:
        if (r0.getState() != AudioPlayInfo.State.START) goto L7;
    L9:
        MediaPlayer r1 = this.a;
        if (r1 != null) goto L12;
        return false;
    L12:
        if (r1.isPlaying() == false) goto L17;
        return true;
    L17:
        return false;
    L7:
        if (this.b.getState() == AudioPlayInfo.State.RESUME) goto L9;
        return false;
    }

    public long v() {
        long r0 = this.b.getTime();
        com.yy.base.logger.m.l("AudioPlayer", "pausePlay position: %d", new Object[]{Long.valueOf(r0)});
        this.e.execute(new g(this, r0), 0);
        return r0;
    }

    public void w() {
        com.yy.base.logger.m.l("AudioPlayer", "play", new Object[0]);
        if (TextUtils.isEmpty(this.b.getFilePath()) == false) goto L6;
        com.yy.base.logger.m.d("AudioPlayer", "can not play audio with empty filePath", new Object[0]);
        s(250, "can not play audio with empty filePath");
        return;
    L6:
        this.e.execute(new f(this), 0);
    }

    public long y() {
        com.yy.base.logger.m.l("AudioPlayer", "resumePlay", new Object[0]);
        long r0 = this.b.getTime();
        this.e.execute(new h(this, r0), 0);
        return r0;
    }
}
