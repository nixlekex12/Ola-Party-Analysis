package com.yy.hiyo.camera.audio;

import android.content.Context;
import android.media.MediaPlayer;
import android.net.Uri;
import android.util.Log;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.taskexecutor.u;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class o {

    @NotNull
    private final Context a;

    @NotNull
    private final Uri b;

    @NotNull
    private final p c;

    @Nullable
    private MediaPlayer d;
    private boolean e;
    private int f;

    @Nullable
    private Runnable g;

    public o(@NotNull Context r2, @NotNull Uri r3, @NotNull p r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "uri");
        Intrinsics.checkNotNullParameter(r4, "callback");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        final MediaPlayer r5 = new MediaPlayer();
        r5.setAudioStreamType(3);     // Catch: Exception -> L5
        r5.setDataSource(r2, r3);     // Catch: Exception -> L5
        r5.prepareAsync();     // Catch: Exception -> L5
        this.g = new j(this);     // Catch: Exception -> L5
        r5.setOnCompletionListener(new k(this, r5));     // Catch: Exception -> L5
        r5.setOnPreparedListener(new l(this, r5));     // Catch: Exception -> L5
        r5.setOnErrorListener(new m(r5, this));     // Catch: Exception -> L5
        this.e = true;     // Catch: Exception -> L5
    L6:
        this.d = r5;
        return;
    L5:
        com.yy.base.logger.m.d(com.yy.appbase.extensions.b.a(r5), "setDataSource error", new Object[0]);
        goto L6
    }

    public static /* synthetic */ boolean a(MediaPlayer r0, o r1, MediaPlayer r2, int r3, int r4) {
        return k(r0, r1, r2, r3, r4);
    }

    public static /* synthetic */ void b(o r0, MediaPlayer r1, MediaPlayer r2) {
        j(r0, r1, r2);
    }

    public static /* synthetic */ void c(o r0) {
        h(r0);
    }

    public static /* synthetic */ void d(o r0, MediaPlayer r1, MediaPlayer r2) {
        i(r0, r1, r2);
    }

    public static /* synthetic */ void e(o r0) {
        p(r0);
    }

    private static final void h(o r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        MediaPlayer r0 = r3.d;
        if (r0 == null) goto L5;
        r3.f = r0.getCurrentPosition();
        r3.c.b(r0.getCurrentPosition(), r0.getDuration());
    L5:
        u.X(r3.g, 100);
    }

    private static final void i(o r1, MediaPlayer r2, MediaPlayer r3) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$this_apply");
        r1.c.a();
        r1.c.b(0, r2.getDuration());
        r1.o();
    }

    private static final void j(o r0, MediaPlayer r1, MediaPlayer r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullParameter(r1, "$this_apply");
        r0.c.onPrepared();
        r1.start();
        r0.c.onStart();
        u.W(r0.g);
    }

    private static final boolean k(MediaPlayer r0, o r1, MediaPlayer r2, int r3, int r4) {
        Intrinsics.checkNotNullParameter(r0, "$this_apply");
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r0.reset();
        r1.c.onError();
        return true;
    }

    private final void l() {
        u.Z(this.g);
        MediaPlayer r0 = this.d;
        if (r0 == null) goto L5;
        r0.release();
    L5:
        this.d = null;
        this.e = false;
    }

    private final void o() {
        MediaPlayer r0 = this.d;
        if (r0 == null) goto L6;
        u.Z(this.g);
        r0.stop();
        r0.reset();
        this.f = 0;
        u.W(new n(this));
        return;
    }

    private static final void p(o r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.c.b(0, 0);
    }

    public int f() {
        MediaPlayer r0 = this.d;
        if (r0 != null) goto L7;
        return 0;
    L7:
        return r0.getCurrentPosition();
    }

    public boolean g() {
        MediaPlayer r0 = this.d;
        if (r0 != null) goto L7;
        return false;
    L7:
        return r0.isPlaying();
    }

    public void m() {
        MediaPlayer r0 = this.d;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.isPlaying() == false) goto L9;
        r0.pause();
        this.f = r0.getCurrentPosition();
        this.c.onPause();
        return;
    }

    public void n(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "path");
        Log.i(com.yy.appbase.extensions.b.a(this), "playMusic,path:" + r4);
        MediaPlayer r0 = this.d;
        if (r0 != null) goto L5;
        return;
    L5:
        if (this.e == true) goto L12;
        return;
    L12:
        if (CommonExtensionsKt.k(r4) == false) goto L15;
        o();     // Catch: Exception -> L11
        r0.setDataSource(r4);     // Catch: Exception -> L11
        r0.prepareAsync();     // Catch: Exception -> L11
        return;
    L15:
        return;
    }

    public void q() {
        MediaPlayer r0 = this.d;
        if (r0 == null) goto L6;
        r0.seekTo(this.f);
        this.c.onStart();
        r0.start();
        return;
    }

    public void r() {
        MediaPlayer r0 = this.d;
        if (r0 == null) goto L5;
        r0.stop();
        r0.reset();
        this.f = 0;
    L5:
        l();
    }
}
