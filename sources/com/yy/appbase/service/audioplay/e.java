package com.yy.appbase.service.audioplay;

import android.app.Activity;
import android.media.MediaPlayer;
import android.media.audiofx.Visualizer;
import android.text.TextUtils;
import com.squareup.wire.internal.Internal;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.framework.core.t;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class e implements g, t {

    @NotNull
    public static final a i = null;

    @Nullable
    private MediaPlayer a;

    @Nullable
    private Visualizer b;

    @NotNull
    private final List<WeakReference<f>> c;

    @Nullable
    private Runnable d;

    @Nullable
    private String f;
    private int g;
    private int h;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.appbase.permission.helper.a {
        final /* synthetic */ e a;

        public static final class a implements Visualizer.OnDataCaptureListener {
            final /* synthetic */ e a;

            a(e r1) {
                this.a = r1;
            }

            @Override // android.media.audiofx.Visualizer.OnDataCaptureListener
            public void onFftDataCapture(@Nullable Visualizer r1, @Nullable byte[] r2, int r3) {
                Iterator r4 = Internal.copyOf(e.f(this.a)).iterator();
            L4:
                if (r4.hasNext() == false) goto L8;
                f r5 = (f) ((WeakReference) r4.next()).get();
                if (r5 == null) goto L4;
                r5.onDataCapture(r2);
                goto L4
            }

            @Override // android.media.audiofx.Visualizer.OnDataCaptureListener
            public void onWaveFormDataCapture(@Nullable Visualizer r1, @Nullable byte[] r2, int r3) {
            }
        }

        b(e r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.permission.helper.a
        public void a(@NotNull String[] r3) {
            Intrinsics.checkNotNullParameter(r3, "permission");
            m.d("AudioPlayerService", "enableVisualizer no record permission", new Object[0]);
        }

        @Override // com.yy.appbase.permission.helper.a
        public void b(@NotNull String[] r6) {
            Intrinsics.checkNotNullParameter(r6, "permission");
            if (e.h(this.a) != null) goto L6;
            m.l("AudioPlayerService", "enableVisualizer onPermissionGranted mMediaPlayer = null", new Object[0]);
            e.l(this.a);
        L6:
            if (e.i(this.a) == null) goto L11;
            Visualizer r7 = e.i(this.a);
            if (r7 == null) goto L10;
            r7.release();
        L10:
            e.n(this.a, null);
        L11:
            e r8 = this.a;
            MediaPlayer r3 = e.h(this.a);
            Intrinsics.e(r3);
            e.n(r8, new Visualizer(r3.getAudioSessionId()));
            Visualizer r9 = e.i(this.a);
            if (r9 == null) goto L15;
            r9.setCaptureSize(Visualizer.getCaptureSizeRange()[0]);
        L15:
            Visualizer r10 = e.i(this.a);
            if (r10 == null) goto L26;
            r10.setDataCaptureListener(new a(this.a), Visualizer.getMaxCaptureRate() / 2, false, true);
        L26:
            Visualizer r11 = e.i(this.a);     // Catch: Exception -> L23
            if (r11 == null) goto L28;
            r11.setEnabled(true);     // Catch: Exception -> L23
            return;
        L28:
            return;
        L23:
            e = move-exception;
            m.d("AudioPlayerService", "enableVisualizer error: " + e, new Object[0]);
        }
    }

    static {
        i = new a(null);
    }

    public e() {
        this.c = new ArrayList();
        this.h = -1;
    }

    private final void C() {
        MediaPlayer r0 = this.a;
        if (r0 == null) goto L12;
        Intrinsics.e(r0);
        if (r0.isPlaying() == false) goto L18;
        MediaPlayer r1 = this.a;
        Intrinsics.e(r1);
        int r2 = r1.getCurrentPosition();
        Iterator r3 = Internal.copyOf(this.c).iterator();
    L8:
        if (r3.hasNext() == false) goto L19;
        f r4 = (f) ((WeakReference) r3.next()).get();
        if (r4 == null) goto L8;
        r4.onProgressChanged(r2);
        goto L8
    L19:
        return;
    L18:
        return;
    }

    public static /* synthetic */ void b(e r0, MediaPlayer r1) {
        s(r0, r1);
    }

    public static /* synthetic */ void c(e r0) {
        y(r0);
    }

    public static /* synthetic */ boolean d(e r0, MediaPlayer r1, int r2, int r3) {
        return t(r0, r1, r2, r3);
    }

    public static /* synthetic */ void e(e r0, MediaPlayer r1) {
        q(r0, r1);
    }

    public static final /* synthetic */ List f(e r0) {
        return r0.c;
    }

    public static final /* synthetic */ MediaPlayer h(e r0) {
        return r0.a;
    }

    public static final /* synthetic */ Visualizer i(e r0) {
        return r0.b;
    }

    public static final /* synthetic */ void l(e r0) {
        r0.p();
    }

    public static final /* synthetic */ void n(e r0, Visualizer r1) {
        r0.b = r1;
    }

    private final void p() {
        if (this.a != null) goto L11;
        MediaPlayer r0 = new MediaPlayer();
        this.a = r0;
        r0.setOnCompletionListener(new com.yy.appbase.service.audioplay.b(this));
        MediaPlayer r1 = this.a;
        if (r1 == null) goto L7;
        r1.setOnPreparedListener(new c(this));
    L7:
        MediaPlayer r2 = this.a;
        if (r2 == null) goto L12;
        r2.setOnErrorListener(new d(this));
        return;
    L12:
        return;
    }

    private static final void q(e r0, MediaPlayer r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.z(true);
        r0.g = 5;
        r0.v();
        Iterator r2 = Internal.copyOf(r0.c).iterator();
    L4:
        if (r2.hasNext() == false) goto L8;
        f r3 = (f) ((WeakReference) r2.next()).get();
        if (r3 == null) goto L4;
        r3.onPlayComplete();
        goto L4
    }

    private static final void s(e r0, MediaPlayer r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.u();
        if (TextUtils.isEmpty(r0.f) == true) goto L6;
        r0.resume();
        return;
    }

    private static final boolean t(e r1, MediaPlayer r2, int r3, int r4) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        m.d("AudioPlayerService", "OnError - Error code: " + r3 + " Extra code: " + r4, new Object[0]);
        r1.g = -1;
        r1.release();
        return false;
    }

    private final void u() {
        MediaPlayer r0 = this.a;
        if (r0 != null) goto L5;
        return;
    L5:
        Intrinsics.e(r0);
        int r1 = r0.getDuration();
        Iterator r2 = Internal.copyOf(this.c).iterator();
    L7:
        if (r2.hasNext() == false) goto L14;
        WeakReference r3 = (WeakReference) r2.next();
        f r4 = (f) r3.get();
        if (r4 == null) goto L11;
        r4.onDurationChanged(r1);
    L11:
        f r5 = (f) r3.get();
        if (r5 == null) goto L7;
        r5.onProgressChanged(0);
        goto L7
    L14:
        this.g = 2;
        v();
    }

    private final void v() {
        m.l("AudioPlayerService", "notifyStatusChanged status: " + this.g, new Object[0]);
        Iterator r0 = Internal.copyOf(this.c).iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        f r1 = (f) ((WeakReference) r0.next()).get();
        if (r1 == null) goto L4;
        r1.onStateChanged(this.g);
        goto L4
    }

    private final void x() {
        if (this.d != null) goto L5;
        this.d = new com.yy.appbase.service.audioplay.a(this);
    L5:
        u.W(this.d);
    }

    private static final void y(e r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        r2.C();
        u.X(r2.d, 1000);
    }

    private final void z(boolean r3) {
        u.Y(this.d);
        if (r3 == false) goto L10;
        Iterator r4 = Internal.copyOf(this.c).iterator();
    L6:
        if (r4.hasNext() == false) goto L16;
        f r0 = (f) ((WeakReference) r4.next()).get();
        if (r0 == null) goto L6;
        r0.onProgressChanged(0);
        goto L6
    L16:
        return;
    }

    public void A() {
        z.i().t(com.yy.appbase.notify.a.A0, this);
    }

    @Override // com.yy.appbase.service.audioplay.g
    public void CA() {
        z.i().p(com.yy.appbase.notify.a.A0, this);
    }

    @Override // com.yy.appbase.service.audioplay.g
    public void E9(@Nullable f r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        if (this.c.size() <= 0) goto L17;
        Iterator<WeakReference<f>> r0 = this.c.iterator();
    L8:
        if (r0.hasNext() == false) goto L18;
        WeakReference<f> r1 = r0.next();
        if (r1.get() != r4) goto L8;
        this.c.remove(r1);
        return;
    L18:
        return;
    }

    @Override // com.yy.appbase.service.audioplay.g
    public int P2() {
        return this.g;
    }

    @Override // com.yy.appbase.service.audioplay.g
    public void S8(@Nullable f r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        Iterator<WeakReference<f>> r0 = this.c.iterator();
    L6:
        if (r0.hasNext() == false) goto L10;
        if (r0.next().get() != r3) goto L6;
        return;
    L10:
        this.c.add(new WeakReference(r3));
    }

    @Override // com.yy.appbase.service.audioplay.g
    public void X9(int r1) {
        this.h = r1;
    }

    @Override // com.yy.appbase.service.audioplay.g
    public boolean isPlaying() {
        int r0 = this.g;
        if (r0 != 3) goto L5;
    L8:
        return true;
    L5:
        if (r0 == 4) goto L8;
        return false;
    }

    @Override // com.yy.appbase.service.audioplay.g
    public void m8(boolean r3, @NotNull Activity r4) {
        Intrinsics.checkNotNullParameter(r4, "activity");
        Visualizer r0 = this.b;
        if (r0 != null) goto L5;
    L7:
        boolean r1 = false;
    L8:
        if (r1 == false) goto L10;
        return;
    L10:
        if (r3 == false) goto L12;
        com.yy.appbase.permission.helper.e.J(r4, new b(this));
        return;
    L12:
        Visualizer r5 = this.b;
        if (r5 == null) goto L18;
        r5.setEnabled(false);
        return;
    L18:
        return;
    L5:
        if (r0.getEnabled() != r3) goto L7;
        r1 = true;
        goto L8
    }

    @Override // com.yy.appbase.service.audioplay.g
    public int my() {
        return this.h;
    }

    @Override // com.yy.framework.core.t
    public void notify(@Nullable y r3) {
        boolean r0 = false;
        if (r3 != null) goto L5;
    L7:
        if (r0 == false) goto L10;
        release();
        return;
    L10:
        return;
    L5:
        if (r3.a != com.yy.appbase.notify.a.A0) goto L7;
        r0 = true;
        goto L7
    }

    @Override // com.yy.appbase.service.audioplay.g
    public void pause() {
        m.l("AudioPlayerService", "pause path: " + this.f, new Object[0]);
        MediaPlayer r0 = this.a;
        if (r0 != null) goto L5;
        return;
    L5:
        Intrinsics.e(r0);
        if (r0.isPlaying() == false) goto L9;
        MediaPlayer r1 = this.a;
        Intrinsics.e(r1);
        r1.pause();
        z(false);
        this.g = 4;
        v();
        return;
    }

    @Override // com.yy.appbase.service.audioplay.g
    public void play(@Nullable String r6) {
        if (TextUtils.isEmpty(r6) == false) goto L7;
        m.d("AudioPlayerService", "play path is empty", new Object[0]);
        return;
    L7:
        if (Intrinsics.c(r6, this.f) == true) goto L9;
    L12:
        m.l("AudioPlayerService", "play path: " + r6, new Object[0]);
        this.f = r6;
        p();
        this.g = 1;
        v();
        MediaPlayer r0 = this.a;     // Catch: Exception -> L23
        if (r0 == null) goto L16;
        r0.reset();     // Catch: Exception -> L23
    L16:
        MediaPlayer r1 = this.a;     // Catch: Exception -> L23
        if (r1 == null) goto L19;
        r1.setDataSource(r6);     // Catch: Exception -> L23
    L19:
        MediaPlayer r7 = this.a;     // Catch: Exception -> L23
        if (r7 == null) goto L28;
        r7.prepareAsync();     // Catch: Exception -> L23
        return;
    L28:
        return;
    L23:
        e = move-exception;
        m.c("AudioPlayerService", "play error", e, new Object[0]);
        return;
    L9:
        if (this.g != 1) goto L12;
        m.d("AudioPlayerService", "same resource loading path: " + r6, new Object[0]);
    }

    @Override // com.yy.appbase.service.audioplay.g
    public void release() {
        m.l("AudioPlayerService", "release path: " + this.f, new Object[0]);
        if (this.a != null) goto L5;
        return;
    L5:
        A();
        this.g = 8;
        v();
        z(true);
        Visualizer r0 = this.b;
        if (r0 == null) goto L8;
        r0.release();
    L8:
        this.b = null;
        MediaPlayer r1 = this.a;
        if (r1 == null) goto L11;
        r1.stop();
    L11:
        MediaPlayer r2 = this.a;
        if (r2 == null) goto L14;
        r2.release();
    L14:
        this.a = null;
        this.f = "";
        this.h = -1;
        this.c.clear();
    }

    @Override // com.yy.appbase.service.audioplay.g
    public void resume() {
        m.l("AudioPlayerService", "resume path: " + this.f, new Object[0]);
        MediaPlayer r0 = this.a;
        if (r0 != null) goto L5;
        return;
    L5:
        Intrinsics.e(r0);
        r0.start();
        x();
        this.g = 3;
        v();
    }

    @Override // com.yy.appbase.service.audioplay.g
    public void seekTo(int r2) {
        MediaPlayer r0 = this.a;
        if (r0 == null) goto L6;
        r0.seekTo(r2);
        return;
    }

    @Override // com.yy.appbase.service.audioplay.g
    public void stop() {
        m.l("AudioPlayerService", "stop path: " + this.f, new Object[0]);
        MediaPlayer r0 = this.a;
        if (r0 == null) goto L5;
        r0.stop();
    L5:
        z(true);
        this.g = 7;
        v();
    }

    @Override // com.yy.appbase.service.audioplay.g
    @Nullable
    public String zf() {
        return this.f;
    }
}
