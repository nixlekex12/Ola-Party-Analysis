package com.yy.hiyo.game.audio;

import android.media.MediaPlayer;
import android.text.TextUtils;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.j;
import com.yy.base.taskexecutor.u;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import java.io.IOException;

/* JADX INFO: loaded from: classes8.dex */
public class c {
    private static volatile c d;
    private static volatile c e;
    private static volatile c f;
    private MediaPlayer a;
    private volatile boolean b;
    private j c;

    class a extends u.i {
        final /* synthetic */ String a;
        final /* synthetic */ float b;
        final /* synthetic */ boolean c;
        final /* synthetic */ c d;

        a(c r1, String r2, float r3, boolean r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.d.j(this.a, this.b, this.c, null);
        }
    }

    class b extends u.i {
        final /* synthetic */ String a;
        final /* synthetic */ float b;
        final /* synthetic */ boolean c;
        final /* synthetic */ f d;
        final /* synthetic */ c f;

        b(c r1, String r2, float r3, boolean r4, f r5) {
            this.f = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f.k(this.a, this.b, this.c, this.d, false);
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.game.audio.c$c, reason: collision with other inner class name */
    class C1821c extends u.i {
        final /* synthetic */ String a;
        final /* synthetic */ float b;
        final /* synthetic */ boolean c;
        final /* synthetic */ boolean d;
        final /* synthetic */ f f;
        final /* synthetic */ c g;

        /* JADX INFO: renamed from: com.yy.hiyo.game.audio.c$c$a */
        class a implements MediaPlayer.OnCompletionListener {
            final /* synthetic */ C1821c a;

            /* JADX INFO: renamed from: com.yy.hiyo.game.audio.c$c$a$a, reason: collision with other inner class name */
            class RunnableC1822a implements Runnable {
                final /* synthetic */ a a;

                RunnableC1822a(a r1) {
                    this.a = r1;
                }

                @Override // java.lang.Runnable
                public void run() {
                    z.i().l(y.a(com.yy.appbase.notify.a.s));
                }
            }

            a(C1821c r1) {
                this.a = r1;
            }

            @Override // android.media.MediaPlayer.OnCompletionListener
            public void onCompletion(MediaPlayer r2) {
                if (this.a.d == false) goto L5;
                u.W(new RunnableC1822a(this));
            L5:
                C1821c r3 = this.a;
                f r0 = r3.f;
                if (r0 == null) goto L9;
                r0.a(r3.a);
                return;
            }
        }

        /* JADX INFO: renamed from: com.yy.hiyo.game.audio.c$c$b */
        class b implements MediaPlayer.OnPreparedListener {
            final /* synthetic */ C1821c a;

            b(C1821c r1) {
                this.a = r1;
            }

            @Override // android.media.MediaPlayer.OnPreparedListener
            public void onPrepared(MediaPlayer r2) {
                c.d(this.a.g, false);
                if (c.a(this.a.g) == null) goto L11;
                c.a(this.a.g).start();     // Catch: Exception -> L6
                return;
            L6:
                e = move-exception;
                m.e("MpsPlayHelper", e);
                return;
            }
        }

        C1821c(c r1, String r2, float r3, boolean r4, boolean r5, f r6) {
            this.g = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
            this.f = r6;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (TextUtils.isEmpty(this.a) == false) goto L6;
            m.d("Mp3PlayHelper", "playMp3WithPath filePath is empty", new Object[0]);
            c.b(this.g, null);
            c.d(this.g, false);
            return;
        L6:
            c.b(this.g, new MediaPlayer());
            c.a(this.g).setDataSource(this.a);     // Catch: IOException -> L9
            boolean r4 = true;
        L11:
            if (r4 == true) goto L24;
            c.b(this.g, null);
            return;
        L24:
            c.d(this.g, true);     // Catch: Exception -> L16 IllegalStateException -> L18
            c.a(this.g).prepareAsync();     // Catch: Exception -> L16 IllegalStateException -> L18
            MediaPlayer r0 = c.a(this.g);     // Catch: Exception -> L16 IllegalStateException -> L18
            float r5 = this.b;     // Catch: Exception -> L16 IllegalStateException -> L18
            r0.setVolume(r5, r5);     // Catch: Exception -> L16 IllegalStateException -> L18
            c.a(this.g).setLooping(this.c);     // Catch: Exception -> L16 IllegalStateException -> L18
            c.a(this.g).setOnCompletionListener(new a(this));     // Catch: Exception -> L16 IllegalStateException -> L18
            c.a(this.g).setOnPreparedListener(new b(this));     // Catch: Exception -> L16 IllegalStateException -> L18
        L26:
            return;
        L18:
            e = e;
            c.d(this.g, false);
            c.b(this.g, null);
        L20:
            m.e("Mp3PlayHelper", e);
            return;
        L16:
            e = e;
            c.d(this.g, false);
        L9:
            e = move-exception;
            m.c("Mp3PlayHelper", "[playMp3WithPath], setDataSource exception", e, new Object[0]);
            r4 = false;
            goto L11
        }
    }

    class d implements Runnable {
        final /* synthetic */ c a;

        d(c r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            c.d(this.a, false);
        L7:
            e = move-exception;
            m.e("Mp3PlayHelper", e);
            return;
        L4:
            if (c.a(this.a) == null) goto L12;
            c.a(this.a).stop();     // Catch: Exception -> L7
            c.a(this.a).release();     // Catch: Exception -> L7
            c.b(this.a, null);     // Catch: Exception -> L7
            return;
        }
    }

    class e implements Runnable {
        final /* synthetic */ g a;
        final /* synthetic */ c b;

        e(c r1, g r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (c.a(this.b) == null) goto L6;
            m.o();
        L6:
            if (c.a(this.b) != null) goto L8;
        L12:
            boolean r0 = false;
        L13:
            g r1 = this.a;
            if (r1 == null) goto L17;
            r1.a(r0);
            return;
        L17:
            return;
        L8:
            if (c.a(this.b).isPlaying() == false) goto L10;
        L11:
            r0 = true;
            goto L13
        L10:
            if (c.c(this.b) == false) goto L12;
            goto L11
        }
    }

    public interface f {
        void a(String r1);
    }

    public interface g {
        void a(boolean r1);
    }

    static {
    }

    public c() {
        this.c = u.k();
    }

    static /* synthetic */ MediaPlayer a(c r0) {
        return r0.a;
    }

    static /* synthetic */ MediaPlayer b(c r0, MediaPlayer r1) {
        r0.a = r1;
        return r1;
    }

    static /* synthetic */ boolean c(c r0) {
        return r0.b;
    }

    static /* synthetic */ boolean d(c r0, boolean r1) {
        r0.b = r1;
        return r1;
    }

    public static c e() {
        if (d == null) goto L7;
        return d;
    L7:
        monitor-enter(c.class);
    L14:
        th = move-exception;
        throw th;
    L9:
        if (d != null) goto L11;
        d = new c();     // Catch: Throwable -> L14
    L11:
        c r1 = d;     // Catch: Throwable -> L14
        monitor-exit(c.class);     // Catch: Throwable -> L14
        return r1;
    }

    public static c f() {
        if (e == null) goto L7;
        return e;
    L7:
        monitor-enter(c.class);
    L14:
        th = move-exception;
        throw th;
    L9:
        if (e != null) goto L11;
        e = new c();     // Catch: Throwable -> L14
    L11:
        c r1 = e;     // Catch: Throwable -> L14
        monitor-exit(c.class);     // Catch: Throwable -> L14
        return r1;
    }

    public static c g() {
        if (f == null) goto L7;
        return f;
    L7:
        monitor-enter(c.class);
    L14:
        th = move-exception;
        throw th;
    L9:
        if (f != null) goto L11;
        f = new c();     // Catch: Throwable -> L14
    L11:
        c r1 = f;     // Catch: Throwable -> L14
        monitor-exit(c.class);     // Catch: Throwable -> L14
        return r1;
    }

    public void h(g r5) {
        this.c.execute(new e(this, r5), 0);
    }

    public void i(String r3, float r4, boolean r5) {
        this.c.execute(new a(this, r3, r4, r5), 0);
    }

    public void j(String r9, float r10, boolean r11, f r12) {
        this.c.execute(new b(this, r9, r10, r11, r12), 0);
    }

    public void k(String r10, float r11, boolean r12, f r13, boolean r14) {
        this.c.execute(new C1821c(this, r10, r11, r14, r12, r13), 0);
    }

    public void l() {
        this.c.execute(new d(this), 0);
    }
}
