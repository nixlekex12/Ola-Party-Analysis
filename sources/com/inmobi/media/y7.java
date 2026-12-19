package com.inmobi.media;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.media.MediaPlayer;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.MediaController;
import android.widget.VideoView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.io.UnsupportedEncodingException;
import java.lang.ref.WeakReference;
import java.nio.charset.Charset;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@SuppressLint({"ViewConstructor"})
public final class y7 extends VideoView implements MediaPlayer.OnCompletionListener, MediaPlayer.OnPreparedListener, MediaPlayer.OnErrorListener, Application.ActivityLifecycleCallbacks {

    @Nullable
    public final l5 a;

    @Nullable
    public a b;

    @Nullable
    public Bitmap c;

    @Nullable
    public ViewGroup d;

    @Nullable
    public b e;
    public boolean f;

    @NotNull
    public final WeakReference<Activity> g;
    public int h;

    @Nullable
    public String i;

    @Nullable
    public String j;
    public int k;
    public int l;

    public static final class a extends MediaController {
        public a(@Nullable Context r1) {
            super(r1);
        }

        @Override // android.widget.MediaController
        public void show(int r1) {
            super.show(r1);
        }
    }

    public interface b {
        void a(@NotNull y7 r1);

        void b(@NotNull y7 r1);
    }

    public y7(@NotNull Activity r3, @Nullable l5 r4) {
        Intrinsics.checkNotNullParameter(r3, "activity");
        super(r3);
        this.a = r4;
        setZOrderOnTop(true);
        setFocusable(true);
        setFocusableInTouchMode(true);
        if (Build.VERSION.SDK_INT >= 28) goto L5;
        setDrawingCacheEnabled(true);
    L5:
        this.h = 100;
        this.k = -1;
        this.l = 0;
        this.g = new WeakReference(r3);
        vc.a(r3, this);
    }

    public static final void a(y7 r0, MediaPlayer r1, int r2, int r3) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        l5 r4 = r0.a;
        if (r4 == null) goto L7;
        r4.c("MediaRenderView", ">>> onVideoSizeChanged");
    L7:
        if (r0.b != null) goto L10;
        a r5 = new a(r0.getContext());
        r0.b = r5;
        r5.setAnchorView(r0);
        r0.setMediaController(r0.b);
        r0.requestLayout();
        r0.requestFocus();
        return;
    }

    public final void a() {
        l5 r0 = this.a;
        if (r0 == null) goto L6;
        r0.c("MediaRenderView", "Release the media render view");
    L6:
        stopPlayback();
        ViewGroup r1 = this.d;
        if (r1 == null) goto L24;
        ViewParent r2 = r1.getParent();
        if ((r2 instanceof ViewGroup) == false) goto L12;
        ViewGroup r3 = (ViewGroup) r2;
    L13:
        if (r3 == null) goto L16;
        r3.removeView(getViewContainer());
    L16:
        ViewParent r4 = getParent();
        if ((r4 instanceof ViewGroup) == false) goto L19;
        ViewGroup r5 = (ViewGroup) r4;
    L20:
        if (r5 == null) goto L23;
        r5.removeView(this);
    L23:
        setBackgroundColor(0);
        setViewContainer(null);
        goto L24
    L19:
        r5 = null;
        goto L20
    L12:
        r3 = null;
    L24:
        setMediaController(null);
        this.b = null;
        b r6 = this.e;
        if (r6 == null) goto L29;
        r6.b(this);
        return;
    }

    public final int getCurrentAudioVolume() {
        return this.h;
    }

    @Override // android.view.View
    @Nullable
    public final String getId() {
        return this.i;
    }

    @Nullable
    public final b getListener() {
        return this.e;
    }

    public final int getMCurrentPosition() {
        return this.l;
    }

    @Nullable
    public final String getPlaybackUrl() {
        return this.j;
    }

    public final int getPreviousPosition() {
        return this.k;
    }

    @Nullable
    public final ViewGroup getViewContainer() {
        return this.d;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(@NotNull Activity r1, @Nullable Bundle r2) {
        Intrinsics.checkNotNullParameter(r1, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(@NotNull Activity r2) {
        Intrinsics.checkNotNullParameter(r2, "activity");
        r2.getApplication().unregisterActivityLifecycleCallbacks(this);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(@NotNull Activity r2) {
        Intrinsics.checkNotNullParameter(r2, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(@NotNull Activity r2) {
        Intrinsics.checkNotNullParameter(r2, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(@NotNull Activity r2, @NotNull Bundle r3) {
        Intrinsics.checkNotNullParameter(r2, "activity");
        Intrinsics.checkNotNullParameter(r3, "bundle");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(@NotNull Activity r2) {
        Intrinsics.checkNotNullParameter(r2, "activity");
        if (this.g.get() != null) goto L5;
        return;
    L5:
        if (Intrinsics.c(this.g.get(), r2) == false) goto L9;
        this.f = false;
        start();
        return;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(@NotNull Activity r2) {
        Intrinsics.checkNotNullParameter(r2, "activity");
        Activity r0 = this.g.get();
        if (r0 != null) goto L5;
        return;
    L5:
        if (Intrinsics.c(r0, r2) == false) goto L12;
        this.f = true;
        if (getCurrentPosition() == 0) goto L9;
        this.l = getCurrentPosition();
    L9:
        pause();
        return;
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public void onCompletion(@NotNull MediaPlayer r3) {
        Intrinsics.checkNotNullParameter(r3, "mp");
        l5 r4 = this.a;
        if (r4 == null) goto L7;
        r4.c("MediaRenderView", ">>> onCompletion");
        return;
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public boolean onError(@NotNull MediaPlayer r3, int r4, int r5) {
        Intrinsics.checkNotNullParameter(r3, "mp");
        l5 r6 = this.a;
        if (r6 == null) goto L6;
        r6.b("MediaRenderView", ">>> onError (" + r4 + ", " + r5 + ')');
    L6:
        a();
        return false;
    }

    @Override // android.widget.VideoView, android.view.View
    public void onLayout(boolean r1, int r2, int r3, int r4, int r5) {
        super.onLayout(r1, r2, r3, r4, r5);
        getHolder().setSizeFromLayout();
    }

    @Override // android.media.MediaPlayer.OnPreparedListener
    public void onPrepared(@NotNull MediaPlayer r4) {
        Intrinsics.checkNotNullParameter(r4, "mp");
        l5 r0 = this.a;
        if (r0 == null) goto L6;
        r0.c("MediaRenderView", ">>> onPrepared");
    L6:
        r4.setOnVideoSizeChangedListener(new sm(this));
        int r5 = this.l;
        if (r5 >= getDuration()) goto L9;
        this.l = r5;
        seekTo(r5);
    L9:
        b r6 = this.e;
        if (r6 == null) goto L13;
        r6.a(this);
    L13:
        start();
    }

    @Override // android.view.View
    @TargetApi(16)
    public void onVisibilityChanged(@NotNull View r3, int r4) {
        Intrinsics.checkNotNullParameter(r3, "view");
        super.onVisibilityChanged(r3, r4);
        l5 r5 = this.a;
        if (r5 == null) goto L6;
        r5.c("MediaRenderView", ">>> onVisibilityChanged (" + r4 + ')');
    L6:
        if (r4 != 0) goto L11;
        Context r6 = vc.d();
        if (r6 == null) goto L12;
        setBackground(new BitmapDrawable(r6.getResources(), this.c));
        return;
    L12:
        return;
    }

    @Override // android.view.SurfaceView, android.view.View
    public void onWindowVisibilityChanged(int r4) {
        super.onWindowVisibilityChanged(r4);
        l5 r0 = this.a;
        if (r0 == null) goto L7;
        r0.c("MediaRenderView", ">>> onWindowVisibilityChanged (" + r4 + ')');
        return;
    }

    @Override // android.widget.VideoView, android.widget.MediaController.MediaPlayerControl
    public void pause() {
        l5 r0 = this.a;
        if (r0 == null) goto L6;
        r0.c("MediaRenderView", "Pause media playback");
    L6:
        super.pause();
    }

    public final void setAudioMuted(boolean r1) {
    }

    public final void setCurrentAudioVolume(int r1) {
        this.h = r1;
    }

    public final void setId(@Nullable String r1) {
        this.i = r1;
    }

    public final void setListener(@Nullable b r1) {
        this.e = r1;
    }

    public final void setMCurrentPosition(int r1) {
        this.l = r1;
    }

    public final void setPlaybackData(@NotNull String r11) {
        Intrinsics.checkNotNullParameter(r11, RemoteMessageConst.Notification.URL);
        Charset r0 = kotlin.text.b.b;
        if (r11 == null) goto L24;
        byte[] r12 = r11.getBytes(r0);
        Intrinsics.checkNotNullExpressionValue(r12, "(this as java.lang.String).getBytes(charset)");
        StringBuilder r1 = new StringBuilder();
        int r2 = r12.length;
        int r4 = 0;
    L6:
        if (r4 >= r2) goto L28;
        byte r7 = r12[r4];
        r4 = r4 + 1;
        if (((byte) (r7 & (-128))) > 0) goto L9;
        r1.append((char) r7);
        goto L6
    L9:
        r1.append("%");
        char[] r8 = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
        r1.append(new String(new char[]{r8[(r7 >> 4) & 15], r8[(byte) (r7 & 15)]}));
        goto L6
    L28:
        String r13 = r1.toString();     // Catch: UnsupportedEncodingException -> L13
        Intrinsics.checkNotNullExpressionValue(r13, "stringBuilder.toString()");     // Catch: UnsupportedEncodingException -> L13
        byte[] r14 = r13.getBytes(kotlin.text.b.b);     // Catch: UnsupportedEncodingException -> L13
        Intrinsics.checkNotNullExpressionValue(r14, "(this as java.lang.String).getBytes(charset)");     // Catch: UnsupportedEncodingException -> L13
        String r3 = new String(r14, kotlin.text.b.g);     // Catch: UnsupportedEncodingException -> L13
    L14:
        this.j = r3;
        this.i = "anonymous";
        if (this.c != null) goto L35;
        this.c = Bitmap.createBitmap(24, 24, Bitmap.Config.ARGB_8888);
        String r15 = this.j;
        Bitmap r5 = null;
        Class<?> r6 = Class.forName("android.media.ThumbnailUtils");     // Catch: Throwable -> L25
        Intrinsics.checkNotNullExpressionValue(r6, "forName(\"android.media.ThumbnailUtils\")");     // Catch: Throwable -> L25
        Object r16 = r6.getDeclaredMethod("createVideoThumbnail", new Class[]{String.class, Integer.TYPE}).invoke(null, new Object[]{r15, 1});     // Catch: Throwable -> L25
        if ((r16 instanceof Bitmap) == false) goto L21;
        r5 = (Bitmap) r16;     // Catch: Throwable -> L25
    L21:
        this.c = r5;
        return;
    L35:
        return;
    L13:
        r3 = "";
        goto L14
    L24:
        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
    }

    public final void setPlaybackUrl(@Nullable String r1) {
        this.j = r1;
    }

    public final void setPlayerPrepared(boolean r1) {
    }

    public final void setPreviousPosition(int r1) {
        this.k = r1;
    }

    public final void setViewContainer(@Nullable ViewGroup r1) {
        this.d = r1;
    }

    @Override // android.widget.VideoView, android.widget.MediaController.MediaPlayerControl
    public void start() {
        if (this.f == false) goto L5;
        return;
    L5:
        l5 r0 = this.a;
        if (r0 == null) goto L9;
        r0.c("MediaRenderView", "Start media playback");
    L9:
        super.start();
    }
}
