package com.inmobi.media;

import android.annotation.TargetApi;
import android.app.KeyguardManager;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.PowerManager;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.MediaController;
import android.widget.ProgressBar;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class v9 extends TextureView implements MediaController.MediaPlayerControl, q8.a {
    public static final String D = null;

    @NotNull
    public final MediaPlayer.OnBufferingUpdateListener A;

    @NotNull
    public final MediaPlayer.OnErrorListener B;

    @NotNull
    public final f C;

    @Nullable
    public Uri a;

    @Nullable
    public Map<String, String> b;

    @Nullable
    public Surface c;

    @Nullable
    public g9 d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;

    @Nullable
    public c j;

    @Nullable
    public b k;

    @Nullable
    public a l;
    public boolean m;

    @Nullable
    public d n;

    @Nullable
    public u9 o;
    public int p;
    public boolean q;
    public boolean r;
    public boolean s;

    @Nullable
    public Handler t;
    public boolean u;

    @NotNull
    public final q8 v;

    @NotNull
    public MediaPlayer.OnVideoSizeChangedListener w;

    @NotNull
    public e x;

    @NotNull
    public final MediaPlayer.OnCompletionListener y;

    @NotNull
    public final MediaPlayer.OnInfoListener z;

    public interface a {
        void a(int r1);
    }

    public interface b {
        void a(byte r1);
    }

    public interface c {
        void a(byte r1);
    }

    public static final class d extends Handler {

        @NotNull
        public final WeakReference<v9> a;

        public d(@NotNull v9 r2) {
            Intrinsics.checkNotNullParameter(r2, "videoView");
            super(Looper.getMainLooper());
            this.a = new WeakReference(r2);
        }

        @Override // android.os.Handler
        public void handleMessage(@NotNull Message r10) {
            Intrinsics.checkNotNullParameter(r10, RemoteMessageConst.MessageBody.MSG);
            v9 r0 = this.a.get();
            if (r0 != null) goto L5;
        L60:
            super.handleMessage(r10);
            return;
        L5:
            if (r10.what != 1) goto L60;
            int r1 = r0.getDuration();
            int r3 = r0.getCurrentPosition();
            if (r1 == (-1)) goto L59;
            if (r3 == 0) goto L59;
            Object r4 = r0.getTag();
            if ((r4 instanceof t9) == false) goto L12;
            t9 r5 = (t9) r4;
        L13:
            if (r5 == null) goto L59;
            Object r6 = r5.t.get("didCompleteQ1");
            if (r6 == null) goto L58;
            if (((Boolean) r6).booleanValue() == false) goto L19;
        L21:
            Object r7 = r5.t.get("didCompleteQ2");
            if (r7 == null) goto L56;
            if (((Boolean) r7).booleanValue() == false) goto L26;
        L31:
            Object r8 = r5.t.get("didCompleteQ3");
            if (r8 == null) goto L54;
            if (((Boolean) r8).booleanValue() == true) goto L42;
            if (((r3 * 4) - (r1 * 3)) < 0) goto L42;
            r5.t.put("didCompleteQ3", Boolean.TRUE);
            c r9 = r0.getQuartileCompletedListener();
            if (r9 == null) goto L42;
            r9.a((byte) 2);
        L42:
            if (((r3 / r1) * 100) <= r5.D) goto L59;
            Object r2 = r5.t.get("didQ4Fire");
            if (r2 == null) goto L52;
            if (((Boolean) r2).booleanValue() == true) goto L59;
            b r11 = r0.getPlaybackEventListener();
            if (r11 == null) goto L59;
            r11.a((byte) 5);
            goto L59
        L52:
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
        L54:
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
        L26:
            if (((r3 * 2) - r1) < 0) goto L31;
            r5.t.put("didCompleteQ2", Boolean.TRUE);
            c r12 = r0.getQuartileCompletedListener();
            if (r12 == null) goto L31;
            r12.a((byte) 1);
            goto L31
        L56:
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
        L19:
            if (((r3 * 4) - r1) < 0) goto L21;
            r5.t.put("didCompleteQ1", Boolean.TRUE);
            c r13 = r0.getQuartileCompletedListener();
            Intrinsics.e(r13);
            r13.a((byte) 0);
            goto L21
        L58:
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
        L12:
            r5 = null;
        L59:
            sendEmptyMessageDelayed(1, 1000);
            goto L60
        }
    }

    public static final class e implements MediaPlayer.OnPreparedListener {
        public final /* synthetic */ v9 a;

        public e(v9 r1) {
            this.a = r1;
        }

        @Override // android.media.MediaPlayer.OnPreparedListener
        public void onPrepared(@NotNull MediaPlayer r9) {
            Intrinsics.checkNotNullParameter(r9, "mp");
            if (this.a.getMediaPlayer() != null) goto L5;
            return;
        L5:
            g9 r0 = this.a.getMediaPlayer();
            if (r0 == null) goto L9;
            r0.a = 2;
        L9:
            v9 r1 = this.a;
            boolean r2 = true;
            r1.s = true;
            r1.r = true;
            r1.q = true;
            u9 r3 = r1.o;
            if (r3 == null) goto L13;
            r3.setEnabled(true);
        L13:
            this.a.f = r9.getVideoWidth();
            this.a.g = r9.getVideoHeight();
            Object r10 = this.a.getTag();
            Boolean r4 = null;
            if ((r10 instanceof t9) == false) goto L16;
            t9 r11 = (t9) r10;
        L18:
            if (r11 == null) goto L32;
            Object r5 = r11.t.get("didCompleteQ4");
            if (r5 == null) goto L31;
            if (((Boolean) r5).booleanValue() == false) goto L32;
            this.a.a(8, 0);
            Object r6 = r11.t.get("placementType");
            if (r6 == null) goto L29;
            if (((Byte) r6).byteValue() != 1) goto L32;
            return;
        L29:
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Byte");
        L31:
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
        L32:
            b r7 = this.a.getPlaybackEventListener();
            if (r7 == null) goto L36;
            r7.a((byte) 0);
        L36:
            if (r11 == null) goto L40;
            HashMap<String, Object> r8 = r11.t;
            if (r8 == null) goto L40;
            Object r12 = r8.get("didCompleteQ4");
        L43:
            if ((r12 instanceof Boolean) == false) goto L45;
            Boolean r13 = (Boolean) r12;
        L47:
            if (Intrinsics.c(r13, Boolean.FALSE) == false) goto L53;
            Object r14 = r11.t.get("seekPosition");
            if (r14 == null) goto L52;
            int r15 = ((Integer) r14).intValue();
        L54:
            v9 r16 = this.a;
            if (r16.f != 0) goto L57;
        L91:
            g9 r17 = r16.getMediaPlayer();
            if (r17 != null) goto L95;
        L97:
            r2 = false;
        L98:
            if (r2 == false) goto L115;
            if (r11 == null) goto L103;
            HashMap<String, Object> r18 = r11.t;
            if (r18 == null) goto L103;
            Object r19 = r18.get("isFullScreen");
        L106:
            if ((r19 instanceof Boolean) == false) goto L109;
            r4 = (Boolean) r19;
        L109:
            if (Intrinsics.c(r4, Boolean.TRUE) == false) goto L116;
            this.a.start();
            return;
        L116:
            return;
        L103:
            r19 = null;
            goto L106
        L115:
            return;
        L95:
            if (3 != r17.b) goto L97;
        L57:
            if (r16.g == 0) goto L91;
            g9 r20 = r16.getMediaPlayer();
            if (r20 != null) goto L62;
        L64:
            r2 = false;
        L65:
            if (r2 == false) goto L83;
            if (r11 == null) goto L70;
            HashMap<String, Object> r21 = r11.t;
            if (r21 == null) goto L70;
            Object r22 = r21.get("isFullScreen");
        L73:
            if ((r22 instanceof Boolean) == false) goto L76;
            r4 = (Boolean) r22;
        L76:
            if (Intrinsics.c(r4, Boolean.TRUE) == false) goto L78;
            this.a.start();
        L78:
            u9 r23 = this.a.o;
            if (r23 == null) goto L117;
            int r24 = u9.n;
        L90:
            r23.i();
            return;
        L117:
            return;
        L70:
            r22 = null;
            goto L73
        L83:
            if (this.a.isPlaying() == true) goto L112;
            if (r15 == 0) goto L86;
        L87:
            r23 = this.a.o;
            if (r23 != null) goto L90;
            return;
        L86:
            if (this.a.getCurrentPosition() > 0) goto L87;
            return;
        L112:
            return;
        L62:
            if (3 != r20.b) goto L64;
        L52:
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
        L53:
            r15 = 0;
            goto L54
        L45:
            r13 = null;
        L40:
            r12 = null;
            goto L43
        L16:
            r11 = null;
            goto L18
        }
    }

    public static final class f implements TextureView.SurfaceTextureListener {
        public final /* synthetic */ v9 a;

        public f(v9 r1) {
            this.a = r1;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        @TargetApi(16)
        public void onSurfaceTextureAvailable(@NotNull SurfaceTexture r1, int r2, int r3) {
            Intrinsics.checkNotNullParameter(r1, "texture");
            v9 r4 = this.a;
            r4.c = new Surface(r1);
            this.a.i();
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(@NotNull SurfaceTexture r2) {
            Intrinsics.checkNotNullParameter(r2, "texture");
            Surface r3 = this.a.c;
            if (r3 == null) goto L6;
            r3.release();
        L6:
            v9 r4 = this.a;
            r4.c = null;
            u9 r5 = r4.o;
            if (r5 == null) goto L10;
            r5.g();
        L10:
            this.a.a(true);
            return true;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureSizeChanged(@NotNull SurfaceTexture r4, int r5, int r6) {
            Intrinsics.checkNotNullParameter(r4, "surface");
            g9 r7 = this.a.getMediaPlayer();
            boolean r0 = true;
            if (r7 != null) goto L6;
        L8:
            boolean r8 = false;
        L9:
            if (r5 <= 0) goto L12;
            if (r6 <= 0) goto L12;
        L13:
            if (r8 == false) goto L31;
            if (r0 == false) goto L32;
            Object r9 = this.a.getTag();
            if ((r9 instanceof t9) == false) goto L29;
            Object r10 = ((t9) r9).t.get("seekPosition");
            if (r10 == null) goto L28;
            int r11 = ((Integer) r10).intValue();
            if (r11 == 0) goto L29;
            v9 r12 = this.a;
            if (r12.e() == false) goto L29;
            g9 r13 = r12.d;
            if (r13 == null) goto L29;
            r13.seekTo(r11);
            goto L29
        L28:
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
        L29:
            this.a.start();
            return;
        L32:
            return;
        L31:
            return;
        L12:
            r0 = false;
            goto L13
        L6:
            if (r7.b != 3) goto L8;
            r8 = true;
            goto L9
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureUpdated(@NotNull SurfaceTexture r2) {
            Intrinsics.checkNotNullParameter(r2, "texture");
        }
    }

    static {
        D = v9.class.getSimpleName();
    }

    public v9(@NotNull Context r3) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3);
        this.i = Integer.MIN_VALUE;
        Context r0 = getContext();
        Intrinsics.checkNotNullExpressionValue(r0, "getContext()");
        this.v = new q8(r0, this);
        requestLayout();
        invalidate();
        this.w = new sl(this);
        this.x = new e(this);
        this.y = new tl(this);
        this.z = new ul(this);
        this.A = new vl(this);
        this.B = new wl(this);
        this.C = new f(this);
    }

    public static final void a(v9 r17) {
        Intrinsics.checkNotNullParameter(r17, "this$0");
        String r0 = String.valueOf(r17.a);
        nc r1 = nc.a;
        a1 r2 = r1.a();
        r2.getClass();
        Intrinsics.checkNotNullParameter(r0, "diskUrl");
        List r3 = u1.a(r2, "disk_uri=? ", new String[]{r0}, null, null, "created_ts DESC ", 1, 12, null);
        if (r3.isEmpty() == false) goto L5;
        com.inmobi.media.f r4 = null;
    L6:
        int r5 = Integer.MAX_VALUE & new Random().nextInt();
        long r7 = System.currentTimeMillis();
        long r9 = System.currentTimeMillis();
        if (r4 == null) goto L13;
        String r6 = r4.b;
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.Notification.URL);
        long r11 = System.currentTimeMillis() + 0;
        if (r6 != null) goto L11;
        r6 = "";
    L11:
        r1.a().b2(new com.inmobi.media.f(r5, r6, null, 0, r7, r9, r11, 0));
        return;
    L13:
        return;
    L5:
        r4 = (com.inmobi.media.f) r3.get(0);
        goto L6
    }

    public static final void a(v9 r1, MediaPlayer r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.h();     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        Intrinsics.checkNotNullExpressionValue(D, "TAG");
        Intrinsics.o("SDK encountered unexpected error in handling the media playback complete event; ", e.getMessage());
        w5.a.a(new g2(e));
    }

    public static final void a(v9 r0, MediaPlayer r1, int r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.p = r2;
    }

    public static final boolean a(v9 r0, MediaPlayer r1, int r2, int r3) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullExpressionValue(D, "TAG");
        a r4 = r0.l;
        if (r4 == null) goto L6;
        r4.a(r2);
    L6:
        g9 r5 = r0.getMediaPlayer();
        if (r5 == null) goto L10;
        r5.a = -1;
    L10:
        g9 r6 = r0.getMediaPlayer();
        if (r6 == null) goto L14;
        r6.b = -1;
    L14:
        u9 r7 = r0.o;
        if (r7 == null) goto L18;
        r7.g();
    L18:
        r0.f();
        return true;
    }

    public static final void b(v9 r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.pause();
    }

    public static final boolean b(v9 r0, MediaPlayer r1, int r2, int r3) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        if (3 != r2) goto L7;
        r0.a(8, 8);
        return true;
    L7:
        return true;
    }

    public static final void c(v9 r0, MediaPlayer r1, int r2, int r3) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.f = r1.getVideoWidth();
        int r4 = r1.getVideoHeight();
        r0.g = r4;
        if (r0.f == 0) goto L7;
        if (r4 == 0) goto L8;
        r0.requestLayout();
        return;
    L8:
        return;
    }

    private final void setVideoPath(String r1) {
        setVideoURI(Uri.parse(r1));
    }

    private final void setVideoURI(Uri r1) {
        this.a = r1;
        this.b = null;
        i();
        requestLayout();
        invalidate();
    }

    @Override // com.inmobi.media.q8.a
    public void a() {
        k();
        u9 r0 = this.o;
        if (r0 == null) goto L7;
        r0.f();
        return;
    }

    public final void a(int r5) {
        if (this.u == false) goto L5;
        return;
    L5:
        if (4 != getState()) goto L8;
        return;
    L8:
        if (this.t != null) goto L10;
        this.t = new Handler(Looper.getMainLooper());
    L10:
        if (r5 <= 0) goto L15;
        this.u = true;
        g();
        Handler r0 = this.t;
        if (r0 == null) goto L20;
        r0.postDelayed(new xl(this), r5 * 1000);
        return;
    L20:
        return;
    L15:
        pause();
    }

    public final void a(int r4, int r5) {
        if (this.d == null) goto L25;
        ViewParent r0 = getParent();
        ImageView r2 = null;
        if ((r0 instanceof w9) == false) goto L7;
        w9 r1 = (w9) r0;
    L8:
        if (r1 != null) goto L10;
        ProgressBar r3 = null;
    L11:
        if (r3 == null) goto L14;
        r3.setVisibility(r4);
    L14:
        ViewParent r6 = getParent();
        if ((r6 instanceof w9) == false) goto L17;
        w9 r7 = (w9) r6;
    L18:
        if (r7 == null) goto L21;
        r2 = r7.getPosterImage();
    L21:
        if (r2 == null) goto L26;
        r2.setVisibility(r5);
        return;
    L26:
        return;
    L17:
        r7 = null;
        goto L18
    L10:
        r3 = r1.getProgressBar();
        goto L11
    L7:
        r1 = null;
        goto L8
    }

    public final void a(boolean r7) {
        d r0 = this.n;
        if (r0 == null) goto L6;
        r0.removeMessages(1);
    L6:
        q8 r1 = this.v;
        r1.a();
        if (Build.VERSION.SDK_INT < 26) goto L9;
        r1.f = null;
    L9:
        r1.g = null;
        Object r2 = getTag();
        boolean r3 = r2 instanceof t9;
        if (r3 == false) goto L12;
        ((t9) r2).t.put("seekPosition", Integer.valueOf(getCurrentPosition()));
    L12:
        g9 r4 = this.d;
        if (r4 == null) goto L16;
        r4.a = 0;
    L16:
        if (r7 == false) goto L20;
        if (r4 == null) goto L20;
        r4.b = 0;
    L20:
        if (r4 == null) goto L23;
        r4.reset();
    L23:
        g9 r8 = this.d;
        if (r8 == null) goto L27;
        r8.setOnPreparedListener(null);
        r8.setOnVideoSizeChangedListener(null);
        r8.setOnCompletionListener(null);
        r8.setOnErrorListener(null);
        r8.setOnInfoListener(null);
        r8.setOnBufferingUpdateListener(null);
    L27:
        if (r3 == false) goto L37;
        Object r9 = ((t9) r2).t.get("placementType");
        if (r9 == null) goto L36;
        if (((Byte) r9).byteValue() != 0) goto L41;
        g9 r10 = this.d;
        if (r10 == null) goto L41;
    L40:
        r10.a();
    L41:
        Intrinsics.checkNotNullExpressionValue(D, "TAG");
        this.d = null;
        return;
    L36:
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Byte");
    L37:
        r10 = this.d;
        if (r10 != null) goto L40;
        goto L40
    }

    @Override // com.inmobi.media.q8.a
    public void b() {
        if (isPlaying() == false) goto L9;
        l();
        u9 r0 = this.o;
        if (r0 == null) goto L10;
        r0.b();
        return;
    L10:
        return;
    }

    @Override // com.inmobi.media.q8.a
    public void c() {
        l();
        u9 r0 = this.o;
        if (r0 == null) goto L7;
        r0.b();
        return;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public boolean canPause() {
        return this.q;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public boolean canSeekBackward() {
        return this.r;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public boolean canSeekForward() {
        return this.s;
    }

    @Override // com.inmobi.media.q8.a
    public void d() {
        k();
        u9 r0 = this.o;
        if (r0 == null) goto L7;
        r0.f();
        return;
    }

    public final boolean e() {
        g9 r0 = this.d;
        if (r0 == null) goto L12;
        int r1 = r0.a;
        if (r1 == (-1)) goto L10;
        if (r1 == 0) goto L10;
        if (r1 == 1) goto L10;
        return true;
    L10:
        return false;
    L12:
        return true;
    }

    public final void f() {
    L6:
        Intrinsics.checkNotNullExpressionValue(D, "TAG");
        return;
    L3:
        if (this.a == null) goto L10;
        vc.a(new rl(this));     // Catch: Exception -> L6
        return;
    }

    public final void g() {
        if (this.d == null) goto L6;
        this.v.a();
        k();
        return;
    }

    @NotNull
    public final q8 getAudioFocusManager$media_release() {
        return this.v;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public int getAudioSessionId() {
        if (this.e != 0) goto L6;
        MediaPlayer r0 = new MediaPlayer();
        this.e = r0.getAudioSessionId();
        r0.release();
    L6:
        return this.e;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public int getBufferPercentage() {
        if (this.d != null) goto L6;
        return 0;
    L6:
        return this.p;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public int getCurrentPosition() {
        g9 r0 = this.d;
        if (r0 != null) goto L6;
    L8:
        return 0;
    L6:
        if (e() == false) goto L8;
        return r0.getCurrentPosition();
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public int getDuration() {
        g9 r0 = this.d;
        if (r0 != null) goto L6;
    L8:
        return -1;
    L6:
        if (e() == false) goto L8;
        return r0.getDuration();
    }

    public final int getLastVolume() {
        return this.i;
    }

    @NotNull
    public final MediaPlayer.OnVideoSizeChangedListener getMSizeChangedListener() {
        return this.w;
    }

    @Nullable
    public final u9 getMediaController() {
        return this.o;
    }

    @Nullable
    public final g9 getMediaPlayer() {
        return this.d;
    }

    public final boolean getPauseScheduled() {
        return this.u;
    }

    @Nullable
    public final b getPlaybackEventListener() {
        return this.k;
    }

    @Nullable
    public final c getQuartileCompletedListener() {
        return this.j;
    }

    public final int getState() {
        g9 r0 = this.d;
        if (r0 != null) goto L6;
        return 0;
    L6:
        return r0.a;
    }

    public final int getVideoVolume() {
        if (isPlaying() == true) goto L7;
        return -1;
    L7:
        return this.h;
    }

    public final int getVolume() {
        if (e() == true) goto L7;
        return -1;
    L7:
        return this.h;
    }

    public final void h() {
        g9 r0 = this.d;
        if (r0 == null) goto L6;
        r0.a = 5;
    L6:
        if (r0 == null) goto L9;
        r0.b = 5;
    L9:
        u9 r1 = this.o;
        if (r1 == null) goto L13;
        r1.g();
    L13:
        d r2 = this.n;
        if (r2 == null) goto L17;
        r2.removeMessages(1);
    L17:
        Object r3 = getTag();
        if ((r3 instanceof t9) == false) goto L43;
        t9 r4 = (t9) r3;
        Object r5 = r4.t.get("didCompleteQ4");
        if (r5 == null) goto L42;
        if (((Boolean) r5).booleanValue() == true) goto L27;
        r4.t.put("didCompleteQ4", Boolean.TRUE);
        c r6 = this.j;
        if (r6 == null) goto L27;
        r6.a((byte) 3);
    L27:
        r4.t.put("didSignalVideoCompleted", Boolean.TRUE);
        HashMap<String, Object> r7 = r4.t;
        if (r7 == null) goto L32;
        Boolean r8 = Boolean.FALSE;
        r7.put("didCompleteQ1", r8);
        r7.put("didCompleteQ2", r8);
        r7.put("didCompleteQ3", r8);
        r7.put("didPause", r8);
        r7.put("didStartPlaying", r8);
        r7.put("didQ4Fire", r8);
    L32:
        if (r4.B == false) goto L34;
        start();
        return;
    L34:
        this.v.a();
        Object r9 = r4.t.get("isFullScreen");
        if (r9 == null) goto L40;
        if (((Boolean) r9).booleanValue() == false) goto L45;
        a(8, 0);
        return;
    L45:
        return;
    L40:
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    L42:
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void i() {
        if (this.a != null) goto L5;
        return;
    L5:
        if (this.c != null) goto L8;
        return;
    L8:
        if (this.d != null) goto L101;
        Object r0 = getTag();
        if ((r0 instanceof t9) == false) goto L12;
        t9 r1 = (t9) r0;
    L13:
        if (r1 == null) goto L19;
        Object r2 = r1.t.get("placementType");
        if (r2 == null) goto L18;
        byte r3 = ((Byte) r2).byteValue();
    L20:
        if (1 != r3) goto L22;
        g9 r4 = new g9();
    L23:
        this.d = r4;
        int r5 = this.e;
        if (r5 == 0) goto L26;
        r4.setAudioSessionId(r5);
    L102:
        g9 r6 = this.d;     // Catch: IOException -> L32
        if (r6 == null) goto L101;
        Context r7 = getContext().getApplicationContext();     // Catch: IOException -> L32
        Uri r8 = this.a;     // Catch: IOException -> L32
        Intrinsics.e(r8);     // Catch: IOException -> L32
        r6.setDataSource(r7, r8, this.b);     // Catch: IOException -> L32
    L32:
        g9 r9 = this.d;
        if (r9 == null) goto L36;
        r9.a = -1;
    L36:
        if (r9 == null) goto L104;
        r9.b = -1;
        return;
    L104:
        return;
    L26:
        this.e = r4.getAudioSessionId();
        goto L102
    L22:
        r4 = g9.d.a();
        goto L23
    L18:
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Byte");
    L19:
        r3 = 1;
        goto L20
    L12:
        r1 = null;
    L101:
        g9 r10 = this.d;     // Catch: Exception -> L91
        if (r10 == null) goto L46;
        r10.setOnPreparedListener(this.x);     // Catch: Exception -> L91
        r10.setOnVideoSizeChangedListener(getMSizeChangedListener());     // Catch: Exception -> L91
        r10.setOnCompletionListener(this.y);     // Catch: Exception -> L91
        r10.setOnErrorListener(this.B);     // Catch: Exception -> L91
        r10.setOnInfoListener(this.z);     // Catch: Exception -> L91
        r10.setOnBufferingUpdateListener(this.A);     // Catch: Exception -> L91
        r10.setSurface(this.c);     // Catch: Exception -> L91
    L46:
        if (Build.VERSION.SDK_INT < 26) goto L51;
        g9 r11 = this.d;     // Catch: Exception -> L91
        if (r11 == null) goto L55;
        r11.setAudioAttributes(this.v.e);     // Catch: Exception -> L91
    L55:
        g9 r12 = this.d;     // Catch: Exception -> L91
        if (r12 == null) goto L59;
        r12.prepareAsync();     // Catch: Exception -> L91
    L59:
        this.p = 0;     // Catch: Exception -> L91
        g9 r13 = this.d;     // Catch: Exception -> L91
        if (r13 == null) goto L63;
        r13.a = 1;     // Catch: Exception -> L91
    L63:
        if (r13 == null) goto L68;
        u9 r14 = getMediaController();     // Catch: Exception -> L91
        if (r14 == null) goto L68;
        r14.setMediaPlayer(this);     // Catch: Exception -> L91
        r14.setEnabled(e());     // Catch: Exception -> L91
        r14.i();     // Catch: Exception -> L91
    L68:
        Object r15 = getTag();     // Catch: Exception -> L91
        if ((r15 instanceof t9) == false) goto L89;
        Object r16 = ((t9) r15).t.get("shouldAutoPlay");     // Catch: Exception -> L91
        if (r16 == null) goto L88;
        if (((Boolean) r16).booleanValue() == false) goto L79;
        g9 r17 = this.d;     // Catch: Exception -> L91
        if (r17 == null) goto L79;
        r17.b = 3;     // Catch: Exception -> L91
    L79:
        Object r18 = ((t9) r15).t.get("didCompleteQ4");     // Catch: Exception -> L91
        if (r18 == null) goto L86;
        if (((Boolean) r18).booleanValue() == false) goto L89;
        a(8, 0);     // Catch: Exception -> L91
        return;
    L86:
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");     // Catch: Exception -> L91
    L88:
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");     // Catch: Exception -> L91
    L89:
        a(0, 0);     // Catch: Exception -> L91
        return;
    L51:
        g9 r19 = this.d;     // Catch: Exception -> L91
        if (r19 == null) goto L55;
        r19.setAudioStreamType(3);     // Catch: Exception -> L91
    L91:
        e = move-exception;
        g9 r20 = this.d;
        if (r20 == null) goto L96;
        r20.a = -1;
    L96:
        if (r20 == null) goto L99;
        r20.b = -1;
    L99:
        this.B.onError(r20, 1, 0);
        w5.a.a(new g2(e));
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public boolean isPlaying() {
        if (e() == false) goto L14;
        g9 r0 = this.d;
        if (r0 != null) goto L8;
    L10:
        boolean r1 = false;
    L11:
        if (r1 == false) goto L15;
        return true;
    L15:
        return false;
    L8:
        if (r0.isPlaying() != true) goto L10;
        r1 = true;
        goto L11
    L14:
        return false;
    }

    public final void j() {
        Surface r0 = this.c;
        if (r0 == null) goto L6;
        r0.release();
    L6:
        this.c = null;
        a(true);
    }

    public final void k() {
        g9 r0 = this.d;
        if (r0 == null) goto L8;
        this.h = 0;
        r0.setVolume(0.0f, 0.0f);
        Object r1 = getTag();
        if ((r1 instanceof t9) == false) goto L9;
        ((t9) r1).t.put("currentMediaVolume", 0);
        return;
    L9:
        return;
    }

    public final void l() {
        g9 r0 = this.d;
        if (r0 == null) goto L8;
        this.h = 1;
        r0.setVolume(1.0f, 1.0f);
        Object r1 = getTag();
        if ((r1 instanceof t9) == false) goto L9;
        ((t9) r1).t.put("currentMediaVolume", 15);
        return;
    L9:
        return;
    }

    public final void m() {
        if (e() == false) goto L31;
        g9 r0 = this.d;
        boolean r2 = true;
        if (r0 != null) goto L8;
    L10:
        r2 = false;
    L11:
        if (r2 == false) goto L31;
        g9 r1 = this.d;
        if (r1 == null) goto L16;
        r1.pause();
    L16:
        g9 r3 = this.d;
        if (r3 == null) goto L20;
        r3.seekTo(0);
    L20:
        this.v.a();
        Object r4 = getTag();
        if ((r4 instanceof t9) == false) goto L23;
        t9 r5 = (t9) r4;
        HashMap<String, Object> r6 = r5.t;
        Boolean r7 = Boolean.TRUE;
        r6.put("didPause", r7);
        r5.t.put("seekPosition", 0);
        r5.t.put("didCompleteQ4", r7);
    L23:
        g9 r8 = this.d;
        if (r8 == null) goto L27;
        r8.a = 4;
    L27:
        b r9 = this.k;
        if (r9 == null) goto L31;
        r9.a((byte) 4);
        goto L31
    L8:
        if (r0.isPlaying() != true) goto L10;
    L31:
        g9 r10 = this.d;
        if (r10 == null) goto L36;
        r10.b = 4;
        return;
    }

    public final void n() {
        if (this.d != null) goto L5;
        return;
    L5:
        if (isPlaying() == false) goto L7;
        this.v.c();
        return;
    L7:
        l();
    }

    @Override // android.view.View
    public void onMeasure(int r6, int r7) {
        int r0 = View.getDefaultSize(this.f, r6);     // Catch: Exception -> L40
        int r1 = View.getDefaultSize(this.g, r7);     // Catch: Exception -> L40
        if (this.f > 0) goto L5;
    L38:
        setMeasuredDimension(r0, r1);     // Catch: Exception -> L40
        return;
    L5:
        if (this.g <= 0) goto L38;
        int r2 = View.MeasureSpec.getMode(r6);     // Catch: Exception -> L40
        int r8 = View.MeasureSpec.getSize(r6);     // Catch: Exception -> L40
        int r3 = View.MeasureSpec.getMode(r7);     // Catch: Exception -> L40
        int r9 = View.MeasureSpec.getSize(r7);     // Catch: Exception -> L40
        if (r2 != 1073741824) goto L15;
        if (r3 != 1073741824) goto L15;
        int r4 = this.f;     // Catch: Exception -> L40
        int r5 = r4 * r9;     // Catch: Exception -> L40
        int r10 = this.g;     // Catch: Exception -> L40
        int r11 = r8 * r10;     // Catch: Exception -> L40
        if (r5 >= r11) goto L12;
        int r12 = r11 / r4;     // Catch: Exception -> L40
    L37:
        r1 = r12;
    L21:
        r0 = r8;
        goto L38
    L12:
        if (r5 <= r11) goto L26;
        r0 = r5 / r10;     // Catch: Exception -> L40
    L28:
        r1 = r9;
    L26:
        r1 = r9;
    L15:
        if (r2 != 1073741824) goto L22;
        int r13 = (this.g * r8) / this.f;     // Catch: Exception -> L40
        if (r3 != Integer.MIN_VALUE) goto L20;
        if (r13 > r9) goto L26;
    L20:
        r1 = r13;
        goto L21
    L22:
        if (r3 != 1073741824) goto L29;
        int r14 = (this.f * r9) / this.g;     // Catch: Exception -> L40
        if (r2 != Integer.MIN_VALUE) goto L27;
        if (r14 > r8) goto L26;
    L27:
        r0 = r14;
        goto L28
    L29:
        int r15 = this.f;     // Catch: Exception -> L40
        int r16 = this.g;     // Catch: Exception -> L40
        if (r3 != Integer.MIN_VALUE) goto L33;
        if (r16 <= r9) goto L33;
        r14 = (r9 * r15) / r16;     // Catch: Exception -> L40
    L34:
        if (r2 != Integer.MIN_VALUE) goto L27;
        if (r14 <= r8) goto L27;
        r12 = (r16 * r8) / r15;     // Catch: Exception -> L40
    L33:
        r14 = r15;
        r9 = r16;
    L40:
        e = move-exception;
        Intrinsics.checkNotNullExpressionValue(D, "TAG");
        Intrinsics.o("SDK encountered unexpected error in handling the onMeasure event; ", e.getMessage());
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public void pause() {
        boolean r1 = true;
        if (e() == false) goto L13;
        g9 r0 = this.d;
        if (r0 != null) goto L8;
    L10:
        boolean r2 = false;
    L11:
        if (r2 == false) goto L13;
    L15:
        if (r1 == false) goto L31;
        g9 r3 = this.d;
        if (r3 == null) goto L20;
        r3.pause();
    L20:
        g9 r4 = this.d;
        if (r4 == null) goto L24;
        r4.a = 4;
    L24:
        this.v.a();
        Object r5 = getTag();
        if ((r5 instanceof t9) == false) goto L27;
        t9 r6 = (t9) r5;
        r6.t.put("didPause", Boolean.TRUE);
        r6.t.put("seekPosition", Integer.valueOf(getCurrentPosition()));
    L27:
        b r7 = this.k;
        if (r7 == null) goto L31;
        r7.a((byte) 2);
    L31:
        g9 r8 = this.d;
        if (r8 == null) goto L35;
        r8.b = 4;
    L35:
        this.u = false;
        return;
    L8:
        if (r0.isPlaying() != true) goto L10;
        r2 = true;
    L13:
        r1 = false;
        goto L15
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public void seekTo(int r1) {
    }

    public final void setIsLockScreen(boolean r1) {
        this.m = r1;
    }

    public final void setLastVolume(int r1) {
        this.i = r1;
    }

    public final void setMSizeChangedListener(@NotNull MediaPlayer.OnVideoSizeChangedListener r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.w = r2;
    }

    public final void setMediaController(@Nullable u9 r2) {
        if (r2 == null) goto L10;
        this.o = r2;
        if (this.d == null) goto L11;
        u9 r3 = getMediaController();
        if (r3 == null) goto L12;
        r3.setMediaPlayer(this);
        r3.setEnabled(e());
        r3.i();
        return;
    L12:
        return;
    L11:
        return;
    }

    public final void setMediaErrorListener(@Nullable a r1) {
        this.l = r1;
    }

    public final void setPlaybackEventListener(@Nullable b r1) {
        this.k = r1;
    }

    public final void setQuartileCompletedListener(@Nullable c r1) {
        this.j = r1;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    @TargetApi(20)
    public void start() {
        Object r0 = getContext().getSystemService("power");
        if (r0 == null) goto L114;
        PowerManager r1 = (PowerManager) r0;
        Object r2 = getContext().getSystemService("keyguard");
        if (r2 == null) goto L112;
        boolean r3 = ((KeyguardManager) r2).isKeyguardLocked();
        boolean r4 = r1.isInteractive();
        boolean r5 = e();
        Object r6 = getTag();
        if ((r6 instanceof t9) == false) goto L9;
        t9 r7 = (t9) r6;
    L10:
        boolean r8 = false;
        if (r7 == null) goto L20;
        Object r9 = r7.t.get("shouldAutoPlay");
        if (r9 == null) goto L19;
        if (((Boolean) r9).booleanValue() == true) goto L20;
        boolean r10 = false;
    L22:
        if (r5 == false) goto L26;
        if (r10 == true) goto L26;
        a(8, 0);
    L26:
        if (r5 == false) goto L106;
        if (r4 == false) goto L106;
        g9 r11 = this.d;
        if (r11 != null) goto L32;
    L34:
        boolean r12 = false;
    L35:
        if (r12 == false) goto L106;
        if (r10 == false) goto L106;
        if (this.m == true) goto L41;
        if (r3 == true) goto L106;
    L41:
        if (r7 == null) goto L53;
        Object r13 = r7.t.get("didCompleteQ4");
        if (r13 == null) goto L52;
        if (((Boolean) r13).booleanValue() == true) goto L53;
        Object r14 = r7.t.get("seekPosition");
        if (r14 == null) goto L50;
        int r15 = ((Integer) r14).intValue();
    L54:
        if (r7 == null) goto L56;
        boolean r16 = r7.a();
    L57:
        if (r16 == false) goto L59;
        this.v.c();
    L61:
        if (e() == false) goto L66;
        g9 r17 = this.d;
        if (r17 == null) goto L66;
        r17.seekTo(r15);
    L66:
        g9 r18 = this.d;
        if (r18 == null) goto L70;
        r18.start();
    L70:
        g9 r19 = this.d;
        if (r19 == null) goto L74;
        r19.a = 3;
    L74:
        a(8, 8);
        if (r7 == null) goto L102;
        HashMap<String, Object> r20 = r7.t;
        Boolean r21 = Boolean.FALSE;
        r20.put("didCompleteQ4", r21);
        Object r22 = r7.t.get("didPause");
        if (r22 == null) goto L101;
        if (((Boolean) r22).booleanValue() == false) goto L85;
        b r23 = this.k;
        if (r23 == null) goto L84;
        r23.a((byte) 3);
    L84:
        r7.t.put("didPause", r21);
    L89:
        d r24 = this.n;
        if (r24 != null) goto L93;
    L95:
        if (r8 == false) goto L102;
        d r25 = this.n;
        if (r25 == null) goto L102;
        r25.sendEmptyMessage(1);
        goto L102
    L93:
        if (r24.hasMessages(1) == true) goto L95;
        r8 = true;
        goto L95
    L85:
        b r26 = this.k;
        if (r26 == null) goto L89;
        r26.a((byte) 1);
        goto L89
    L101:
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    L102:
        u9 r27 = this.o;
        if (r27 == null) goto L106;
        int r28 = u9.n;
        r27.i();
        goto L106
    L59:
        g();
        goto L61
    L56:
        r16 = false;
        goto L57
    L50:
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
    L52:
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    L53:
        r15 = 0;
        goto L54
    L32:
        if (r11.isPlaying() == true) goto L34;
        r12 = true;
    L106:
        g9 r29 = this.d;
        if (r29 == null) goto L115;
        r29.b = 3;
        return;
    L115:
        return;
    L19:
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    L20:
        r10 = true;
        goto L22
    L9:
        r7 = null;
        goto L10
    L112:
        throw new NullPointerException("null cannot be cast to non-null type android.app.KeyguardManager");
    L114:
        throw new NullPointerException("null cannot be cast to non-null type android.os.PowerManager");
    }
}
