package com.inmobi.media;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.iab.omid.library.inmobi.adsession.media.Position;
import com.iab.omid.library.inmobi.adsession.media.VastProperties;
import com.inmobi.commons.core.configs.AdConfig;
import java.lang.ref.WeakReference;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class s9 extends i8 {

    @NotNull
    public final String T;

    @NotNull
    public final String U;

    @Nullable
    public final l5 V;
    public final String W;

    @NotNull
    public final String X;

    @Nullable
    public WeakReference<View> Y;

    @NotNull
    public final i.a Z;

    @NotNull
    public final df a0;

    public static final class a implements df {
        public final /* synthetic */ s9 a;

        public a(s9 r1) {
            this.a = r1;
        }

        @Override // com.inmobi.media.df
        public void a(@NotNull View r2, boolean r3) {
            Intrinsics.checkNotNullParameter(r2, "view");
            s9 r0 = this.a;
            if (r3 == false) goto L5;
            r0.x();
        L6:
            this.a.a(r2, r3);
            return;
        L5:
            r0.r();
            goto L6
        }
    }

    public static final class b implements i.a {
        public final /* synthetic */ s9 a;

        public b(s9 r1) {
            this.a = r1;
        }

        @Override // com.inmobi.media.i.a
        public void a() {
            Intrinsics.checkNotNullExpressionValue(this.a.W, "TAG");
            i8.b r0 = this.a.v;
            if (r0 == null) goto L7;
            r0.d();
            return;
        }

        @Override // com.inmobi.media.i.a
        public void a(@Nullable Object r7) {
            if (this.a.g() != null) goto L6;
            return;
        L6:
            if ((r7 instanceof t9) == false) goto L8;
            t9 r8 = (t9) r7;
        L9:
            Intrinsics.checkNotNullExpressionValue(this.a.W, "TAG");
            if (r8 == null) goto L16;
            HashMap<String, Object> r0 = r8.t;
            Boolean r2 = Boolean.TRUE;
            r0.put("didRequestFullScreen", r2);
            r0.put("isFullScreen", r2);
            r0.put("shouldAutoPlay", r2);
            o8 r1 = r8.w;
            if (r1 == null) goto L16;
            HashMap<String, Object> r3 = r1.t;
            r3.put("didRequestFullScreen", r2);
            r3.put("isFullScreen", r2);
            r3.put("shouldAutoPlay", r2);
        L16:
            s9 r4 = this.a;
            if (r4.a != 0) goto L25;
            ye r5 = r4.getViewableAd();
            if (r5 == null) goto L22;
            r5.a((byte) 1);
        L22:
            if (r8 == null) goto L25;
            r8.a("fullscreen", this.a.j(r8), null, this.a.V);
        L25:
            i8.b r9 = this.a.v;
            if (r9 == null) goto L30;
            r9.h();
            return;
        L30:
            return;
        L8:
            r8 = null;
            goto L9
        }

        @Override // com.inmobi.media.i.a
        public void b(@Nullable Object r6) {
            Intrinsics.checkNotNullExpressionValue(this.a.W, "TAG");
            if ((r6 instanceof t9) == false) goto L5;
            t9 r7 = (t9) r6;
        L6:
            if (r7 == null) goto L9;
            HashMap<String, Object> r0 = r7.t;
            Boolean r2 = Boolean.FALSE;
            r0.put("didRequestFullScreen", r2);
            r0.put("isFullScreen", r2);
            r7.w = null;
            HashMap<String, Object> r1 = r7.t;
            r1.put("didRequestFullScreen", r2);
            r1.put("isFullScreen", r2);
            r7.w = null;
        L9:
            s9 r3 = this.a;
            if (r3.a != 0) goto L25;
            ye r4 = r3.getViewableAd();
            if (r4 == null) goto L15;
            r4.a((byte) 2);
        L15:
            i8 r5 = this.a.u;
            if (r5 == null) goto L22;
            ye r8 = r5.getViewableAd();
            if (r8 == null) goto L22;
            r8.a((byte) 16);
        L22:
            if (r7 == null) goto L29;
            r7.a("exitFullscreen", this.a.j(r7), null, this.a.V);
        L29:
            i8.b r9 = this.a.v;
            if (r9 == null) goto L33;
            r9.c();
        L33:
            l5 r10 = this.a.V;
            if (r10 == null) goto L38;
            r10.a();
            return;
        L38:
            return;
        L25:
            ye r11 = r3.getViewableAd();
            if (r11 == null) goto L29;
            r11.a((byte) 3);
            goto L29
        L5:
            r7 = null;
            goto L6
        }
    }

    public s9(@NotNull Context r2, byte r3, @NotNull u8 r4, @NotNull String r5, @Nullable Set<yd> r6, @NotNull AdConfig r7, long r8, boolean r10, @NotNull String r11, @Nullable c3 r12, @Nullable c7 r13, @Nullable l5 r14) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r4, "dataModel");
        Intrinsics.checkNotNullParameter(r5, "impressionId");
        Intrinsics.checkNotNullParameter(r7, "adConfig");
        Intrinsics.checkNotNullParameter(r11, "creativeId");
        super(r2, r3, r4, r5, r6, r7, r8, r10, r11, r12, r13, r14);
        this.T = r5;
        this.U = r11;
        this.V = r14;
        this.W = s9.class.getSimpleName();
        this.X = "InMobi";
        this.Z = new b(this);
        this.a0 = new a(this);
    }

    public static final void a(t9 r4, boolean r5, s9 r6, v9 r7) {
        Intrinsics.checkNotNullParameter(r6, "this$0");
        r4.t.put("visible", Boolean.valueOf(r5));
        if (r5 == true) goto L5;
    L58:
        Intrinsics.checkNotNullExpressionValue(r7, "videoView");
        if (r6.a == 0) goto L61;
    L68:
        r7.a(r4.E);
        return;
    L61:
        if (r6.n() == true) goto L68;
        if (r6.t == true) goto L68;
        int r8 = r7.getVideoVolume();
        int r0 = r7.getLastVolume();
        if (r8 == r0) goto L68;
        if (r0 <= 0) goto L68;
        r6.a(true);
        r7.setLastVolume(r8);
        goto L68
    L5:
        if (r6.t == true) goto L58;
        r4.t.put("lastVisibleTimestamp", Long.valueOf(SystemClock.uptimeMillis()));
        if (r7.getPauseScheduled() == true) goto L9;
    L14:
        Handler r9 = r7.t;
        boolean r2 = false;
        if (r9 == null) goto L18;
        r9.removeMessages(0);
    L18:
        r7.u = false;
        Intrinsics.checkNotNullExpressionValue(r7, "videoView");
        if (r6.a != 0) goto L30;
        if (r6.n() == true) goto L30;
        int r10 = r7.getVideoVolume();
        if (r10 == r7.getLastVolume()) goto L30;
        if (r7.isPlaying() == false) goto L30;
        if (r10 > 0) goto L28;
        r2 = true;
    L28:
        r6.a(r2);
        r7.setLastVolume(r10);
    L30:
        if (r6.a != 0) goto L44;
        if (r6.n() == true) goto L44;
        if (r4.B == true) goto L44;
        if (r7.isPlaying() == true) goto L44;
        if (r7.getState() != 5) goto L44;
        int r11 = r7.getVideoVolume();
        int r3 = r7.getLastVolume();
        if (r11 == r3) goto L44;
        if (r3 <= 0) goto L44;
        r6.a(true);
        r7.setLastVolume(r11);
    L44:
        if (1 != r7.getState()) goto L50;
        g9 r12 = r7.getMediaPlayer();
        if (r12 == null) goto L74;
        r12.b = 3;
        return;
    L74:
        return;
    L50:
        if (2 != r7.getState()) goto L52;
    L57:
        r7.start();
        return;
    L52:
        if (4 == r7.getState()) goto L57;
        if (5 == r7.getState()) goto L56;
        return;
    L56:
        if (r4.B == true) goto L57;
        return;
    L9:
        if (r7.getMediaPlayer() == null) goto L14;
        if (r4.a() == false) goto L13;
        r7.n();
        goto L14
    L13:
        r7.g();
        goto L14
    }

    public final void a(View r4, final boolean r5) {
        final v9 r6 = (v9) r4.findViewById(Integer.MAX_VALUE);
        if (r6 == null) goto L11;
        Object r0 = r6.getTag();
        if ((r0 instanceof t9) == false) goto L7;
        final t9 r1 = (t9) r0;
    L8:
        if (r1 == null) goto L12;
        new Handler(Looper.getMainLooper()).post(new ak(r1, r5, this, r6));
        return;
    L12:
        return;
    L7:
        r1 = null;
        goto L8
    }

    public final void a(@NotNull t9 r5, int r6) {
        Intrinsics.checkNotNullParameter(r5, "videoAsset");
        if (this.s == false) goto L5;
        return;
    L5:
        l5 r0 = this.V;
        if (r0 == null) goto L9;
        String r2 = this.W;
        Intrinsics.checkNotNullExpressionValue(r2, "TAG");
        r0.c(r2, Intrinsics.o("Moat onVideoError + ", Integer.valueOf(r6)));
    L9:
        r5.a("error", j(r5), null, this.V);
        l5 r7 = this.V;
        if (r7 == null) goto L13;
        String r8 = this.W;
        Intrinsics.checkNotNullExpressionValue(r8, "TAG");
        r7.a(r8, "onVideoError");
    L13:
        ye r9 = this.o;
        if (r9 == null) goto L18;
        r9.a((byte) 17);
        return;
    }

    public final void a(t9 r7, v9 r8) {
        if (this.s == false) goto L5;
        return;
    L5:
        if (this.w.get() == null) goto L41;
        Object r0 = r7.t.get("didRequestFullScreen");
        if ((r0 instanceof Boolean) == false) goto L10;
        Boolean r1 = (Boolean) r0;
    L11:
        int r2 = 0;
        if (r1 != null) goto L14;
        boolean r3 = false;
    L15:
        if (r3 == true) goto L40;
        HashMap<String, Object> r4 = r7.t;
        Boolean r5 = Boolean.TRUE;
        r4.put("didRequestFullScreen", r5);
        r4.put("seekPosition", Integer.valueOf(r8.getCurrentPosition()));
        r4.put("lastMediaVolume", Integer.valueOf(r8.getVolume()));
        g9 r6 = r8.getMediaPlayer();
        boolean r9 = true;
        if (r6 != null) goto L20;
    L22:
        r9 = false;
    L23:
        if (r9 == false) goto L29;
        g9 r10 = r8.getMediaPlayer();
        if (r10 == null) goto L28;
        r10.pause();
    L28:
        r8.getAudioFocusManager$media_release().a();
    L29:
        g9 r11 = r8.getMediaPlayer();
        if (r11 == null) goto L33;
        r11.a = 4;
    L33:
        r7.t.put("isFullScreen", r5);
        HashMap<String, Object> r12 = r7.t;
        g9 r13 = r8.getMediaPlayer();
        if (r13 == null) goto L37;
        r2 = r13.getCurrentPosition();
    L37:
        r12.put("seekPosition", Integer.valueOf(r2));
        o();
        return;
    L20:
        if (r6.isPlaying() != true) goto L22;
    L40:
        return;
    L14:
        r3 = r1.booleanValue();
        goto L15
    L10:
        r1 = null;
        goto L11
    }

    public final void a(boolean r2) {
        if (this.a == 0) goto L5;
        return;
    L5:
        if (n() == true) goto L12;
        i8.b r0 = this.v;
        if (r0 == null) goto L13;
        r0.a(r2);
        return;
    L13:
        return;
    }

    @Override // com.inmobi.media.i8, com.inmobi.media.i
    public void b() {
        if (this.s == false) goto L5;
        return;
    L5:
        View r0 = getVideoContainerView();
        if ((r0 instanceof w9) == false) goto L8;
        w9 r1 = (w9) r0;
    L9:
        if (r1 == null) goto L15;
        v9 r2 = r1.getVideoView();
        if (r2 == null) goto L15;
        r2.a(true);
    L15:
        super.b();
        return;
    L8:
        r1 = null;
        goto L9
    }

    public final void b(@NotNull t9 r4) {
        Intrinsics.checkNotNullParameter(r4, "videoAsset");
        if (this.s == false) goto L5;
        return;
    L5:
        Object r0 = r4.t.get("didRequestFullScreen");
        if ((r0 instanceof Boolean) == false) goto L8;
        Boolean r1 = (Boolean) r0;
    L10:
        if (Intrinsics.c(r1, Boolean.TRUE) == false) goto L20;
        HashMap<String, Object> r2 = r4.t;
        Boolean r3 = Boolean.FALSE;
        r2.put("didRequestFullScreen", r3);
        o8 r5 = r4.w;
        if (r5 == null) goto L18;
        HashMap<String, Object> r6 = r5.t;
        if (r6 == null) goto L18;
        r6.put("didRequestFullScreen", r3);
    L18:
        a();
        r4.t.put("isFullScreen", r3);
        return;
    L20:
        return;
    L8:
        r1 = null;
        goto L10
    }

    public final void b(@NotNull t9 r3, @NotNull v9 r4) {
        Intrinsics.checkNotNullParameter(r3, "videoAsset");
        Intrinsics.checkNotNullParameter(r4, "videoView");
        l5 r5 = this.V;
        if (r5 == null) goto L6;
        String r0 = this.W;
        Intrinsics.checkNotNullExpressionValue(r0, "TAG");
        r5.a(r0, "onVideoViewCreated");
    L6:
        r4.setIsLockScreen(this.C);
        ViewParent r6 = r4.getParent();
        if ((r6 instanceof w9) == false) goto L9;
        w9 r7 = (w9) r6;
    L10:
        if (r7 == null) goto L17;
        this.Y = new WeakReference(r7);
        u9 r8 = r7.getVideoView().getMediaController();
        if (r8 == null) goto L18;
        r8.setVideoAd(this);
        return;
    L18:
        return;
    L17:
        return;
    L9:
        r7 = null;
        goto L10
    }

    @Override // com.inmobi.media.i8
    public void c(@Nullable View r11) {
        if (this.q == false) goto L5;
        return;
    L5:
        if (this.s == false) goto L7;
        return;
    L7:
        if ((r11 instanceof v9) == false) goto L75;
        boolean r0 = true;
        this.q = true;
        c3 r1 = this.h;
        if (r1 == null) goto L13;
        r1.a();
    L13:
        Object r12 = ((v9) r11).getTag();
        if ((r12 instanceof t9) == false) goto L74;
        Intrinsics.checkNotNullExpressionValue(this.W, "TAG");
        t9 r13 = (t9) r12;
        Object r2 = r13.t.get("didImpressionFire");
        if ((r2 instanceof Boolean) == false) goto L18;
        Boolean r3 = (Boolean) r2;
    L20:
        if (Intrinsics.c(r3, Boolean.TRUE) == true) goto L76;
        List<p9> r4 = r13.s;
        Map<String, String> r5 = j(r13);
        Iterator<T> r6 = r4.iterator();
        List r7 = null;
    L24:
        if (r6.hasNext() == false) goto L44;
        p9 r8 = (p9) r6.next();
        if (Intrinsics.c("VideoImpression", r8.c) == false) goto L24;
        if (kotlin.text.h.P(r8.e, "http", false, 2, null) == false) goto L30;
        r13.a(r8, r5, null, this.V);
    L30:
        Map<String, ? extends Object> r9 = r8.f;
        if (r9 != null) goto L33;
        Object r10 = null;
    L35:
        if ((r10 instanceof List) == false) goto L37;
        r7 = (List) r10;
    L38:
        if (r7 == null) goto L24;
        Iterator r14 = r7.iterator();
    L42:
        if (r14.hasNext() == false) goto L24;
        r13.a((String) r14.next(), r5, null, this.V);
        goto L42
    L37:
        r7 = null;
        goto L38
    L33:
        r10 = r9.get("referencedEvents");
        goto L35
    L44:
        if (r7 == null) goto L50;
        if (r7.isEmpty() == true) goto L50;
        r0 = false;
    L50:
        if (r0 == false) goto L52;
        r13.a("start", r5, null, this.V);
        r13.a("Impression", r5, this.N, this.V);
    L52:
        r8 r15 = this.b.f;
        if (r15 == null) goto L56;
        r15.a("Impression", j(r13), this.N, this.V);
    L56:
        r13.t.put("didImpressionFire", Boolean.TRUE);
        ye r16 = this.o;
        if (r16 == null) goto L60;
        r16.a((byte) 0);
    L60:
        i8.b r17 = this.v;
        if (r17 == null) goto L77;
        r17.i();
        return;
    L77:
        return;
    L76:
        return;
    L18:
        r3 = null;
        goto L20
    L74:
        return;
    }

    @Override // com.inmobi.media.i8
    public void c(@NotNull o8 r10) {
        Intrinsics.checkNotNullParameter(r10, "asset");
        byte r1 = r10.k;
        if (r1 == 0) goto L185;
        w9 r6 = null;
        t9 r7 = null;
        w9 r8 = null;
        t9 r9 = null;
        w9 r11 = null;
        if (r1 != 2) goto L35;
    L28:
        e = move-exception;
        l5 r2 = this.V;
        if (r2 == null) goto L33;
        String r3 = this.W;
        Intrinsics.checkNotNullExpressionValue(r3, "TAG");
        r2.b(r3, Intrinsics.o("Action 2 not valid for asset of type: ", r10.c));
    L33:
        w5.a.a(new g2(e));
        return;
    L8:
        if (1 != this.a) goto L23;
        super.c(r10);     // Catch: Exception -> L28
        if (Intrinsics.c("VIDEO", r10.c) == true) goto L16;
        l5 r0 = this.V;     // Catch: Exception -> L28
        if (r0 == null) goto L172;
        String r4 = this.W;     // Catch: Exception -> L28
        Intrinsics.checkNotNullExpressionValue(r4, "TAG");     // Catch: Exception -> L28
        r0.b(r4, Intrinsics.o("Action 2 not valid for asset of type: ", r10.c));     // Catch: Exception -> L28
        return;
    L172:
        return;
    L16:
        View r5 = getVideoContainerView();     // Catch: Exception -> L28
        if ((r5 instanceof w9) == false) goto L19;
        r6 = (w9) r5;     // Catch: Exception -> L28
    L19:
        if (r6 == null) goto L22;
        r6.getVideoView().g();     // Catch: Exception -> L28
        r6.getVideoView().m();     // Catch: Exception -> L28
    L22:
        z();     // Catch: Exception -> L28
        return;
    L23:
        i8.b r12 = this.v;     // Catch: Exception -> L28
        if (r12 == null) goto L22;
        r12.b();     // Catch: Exception -> L28
        goto L22
    L35:
        if (r1 == 3) goto L166;
        if (r1 != 1) goto L77;
        super.c(r10);
        return;
    L77:
        if (r1 != 4) goto L112;
    L105:
        e = move-exception;
        l5 r13 = this.V;
        if (r13 == null) goto L110;
        String r14 = this.W;
        Intrinsics.checkNotNullExpressionValue(r14, "TAG");
        r13.b(r14, Intrinsics.o("Encountered unexpected error in handling fullscreen action on video: ", e.getMessage()));
    L110:
        p7.a((byte) 2, this.X, "SDK encountered unexpected error in expanding video to fullscreen");
        w5 r15 = w5.a;
        g2 r16 = new g2(e);
    L73:
        r15.a(r16);
        return;
    L79:
        if (this.a != 0) goto L100;
        View r17 = getVideoContainerView();     // Catch: Exception -> L105
        if ((r17 instanceof w9) == false) goto L83;
        w9 r18 = (w9) r17;     // Catch: Exception -> L105
    L84:
        if (r18 == null) goto L179;
        v9 r19 = r18.getVideoView();     // Catch: Exception -> L105
        Object r20 = r19.getTag();     // Catch: Exception -> L105
        if ((r20 instanceof t9) == false) goto L89;
        r9 = (t9) r20;     // Catch: Exception -> L105
    L89:
        if (r19.getState() == 1) goto L180;
        if (r9 == null) goto L187;
        a(r9, r19);     // Catch: Exception -> L94
    L188:
        return;
    L94:
        e = move-exception;
        l5 r21 = this.V;     // Catch: Exception -> L105
        if (r21 == null) goto L99;
        String r22 = this.W;     // Catch: Exception -> L105
        Intrinsics.checkNotNullExpressionValue(r22, "TAG");     // Catch: Exception -> L105
        r21.b(r22, Intrinsics.o("SDK encountered unexpected error in handling the onVideoRequestedFullScreen event; ", e.getMessage()));     // Catch: Exception -> L105
    L99:
        w5.a.a(new g2(e));     // Catch: Exception -> L105
        return;
    L187:
        return;
    L180:
        return;
    L179:
        return;
    L83:
        r18 = null;
        goto L84
    L100:
        l5 r110 = this.V;     // Catch: Exception -> L105
        if (r110 == null) goto L182;
        String r23 = this.W;     // Catch: Exception -> L105
        Intrinsics.checkNotNullExpressionValue(r23, "TAG");     // Catch: Exception -> L105
        r110.b(r23, "Invalid action! Online inline videos can be expanded to fullscreen!");     // Catch: Exception -> L105
        return;
    L182:
        return;
    L112:
        if (r1 != 5) goto L169;
        View r111 = getVideoContainerView();     // Catch: Exception -> L129
        if ((r111 instanceof w9) == false) goto L116;
        w9 r112 = (w9) r111;     // Catch: Exception -> L129
    L117:
        if (r112 == null) goto L183;
        Object r24 = r112.getVideoView().getTag();     // Catch: Exception -> L129
        if ((r24 instanceof t9) == false) goto L121;
        r7 = (t9) r24;     // Catch: Exception -> L129
    L121:
        if (r7 == null) goto L127;
        HashMap<String, Object> r25 = r7.t;     // Catch: Exception -> L129
        Boolean r26 = Boolean.TRUE;     // Catch: Exception -> L129
        r25.put("shouldAutoPlay", r26);     // Catch: Exception -> L129
        o8 r27 = r7.w;     // Catch: Exception -> L129
        if (r27 == null) goto L127;
        r27.t.put("shouldAutoPlay", r26);     // Catch: Exception -> L129
    L127:
        r112.getVideoView().start();     // Catch: Exception -> L129
        return;
    L183:
        return;
    L116:
        r112 = null;
    L129:
        e = move-exception;
        l5 r28 = this.V;
        if (r28 == null) goto L134;
        String r29 = this.W;
        Intrinsics.checkNotNullExpressionValue(r29, "TAG");
        r28.b(r29, Intrinsics.o("Encountered unexpected error in handling play action on video: ", e.getMessage()));
    L134:
        p7.a((byte) 2, this.X, "SDK encountered unexpected error in playing video");
        r15 = w5.a;
        r16 = new g2(e);
        goto L73
    L169:
    L157:
        e = move-exception;
        l5 r30 = this.V;
        if (r30 == null) goto L162;
        String r31 = this.W;
        Intrinsics.checkNotNullExpressionValue(r31, "TAG");
        r30.b(r31, Intrinsics.o("Action 2 not valid for asset of type: ", r10.c));
    L162:
        w5.a.a(new g2(e));
        return;
    L136:
        if (1 != this.a) goto L151;
        super.c(r10);     // Catch: Exception -> L157
        if (Intrinsics.c("VIDEO", r10.c) == true) goto L144;
        l5 r32 = this.V;     // Catch: Exception -> L157
        if (r32 == null) goto L174;
        String r33 = this.W;     // Catch: Exception -> L157
        Intrinsics.checkNotNullExpressionValue(r33, "TAG");     // Catch: Exception -> L157
        r32.b(r33, Intrinsics.o("Action 2 not valid for asset of type: ", r10.c));     // Catch: Exception -> L157
        return;
    L174:
        return;
    L144:
        View r34 = getVideoContainerView();     // Catch: Exception -> L157
        if ((r34 instanceof w9) == false) goto L147;
        r8 = (w9) r34;     // Catch: Exception -> L157
    L147:
        if (r8 == null) goto L150;
        r8.getVideoView().g();     // Catch: Exception -> L157
        r8.getVideoView().m();     // Catch: Exception -> L157
    L150:
        z();     // Catch: Exception -> L157
        return;
    L151:
        i8.b r35 = this.v;     // Catch: Exception -> L157
        if (r35 == null) goto L150;
        r35.b();     // Catch: Exception -> L157
        goto L150
    L166:
    L67:
        e = move-exception;
        l5 r36 = this.V;
        if (r36 == null) goto L72;
        String r37 = this.W;
        Intrinsics.checkNotNullExpressionValue(r37, "TAG");
        r36.b(r37, Intrinsics.o("Encountered unexpected error in handling replay action on video: ", e.getMessage()));
    L72:
        p7.a((byte) 2, this.X, "SDK encountered unexpected error in replaying video");
        r15 = w5.a;
        r16 = new g2(e);
        goto L73
    L37:
        if (Intrinsics.c("VIDEO", r10.c) == true) goto L43;
        l5 r38 = this.V;     // Catch: Exception -> L67
        if (r38 == null) goto L173;
        String r39 = this.W;     // Catch: Exception -> L67
        Intrinsics.checkNotNullExpressionValue(r39, "TAG");     // Catch: Exception -> L67
        r38.b(r39, Intrinsics.o("Action 3 not valid for asset of type: ", r10.c));     // Catch: Exception -> L67
        return;
    L173:
        return;
    L43:
        ub r113 = this.G;     // Catch: Exception -> L67
        if (r113 == null) goto L47;
        r113.s();     // Catch: Exception -> L67
    L47:
        View r114 = h();     // Catch: Exception -> L67
        if (r114 == null) goto L60;
        o9 r40 = a(r114);     // Catch: Exception -> L67
        if (r40 == null) goto L53;
        r40.b();     // Catch: Exception -> L67
    L53:
        ViewParent r41 = r114.getParent();     // Catch: Exception -> L67
        if ((r41 instanceof ViewGroup) == false) goto L56;
        ViewGroup r42 = (ViewGroup) r41;     // Catch: Exception -> L67
    L57:
        if (r42 == null) goto L60;
        r42.removeView(r114);     // Catch: Exception -> L67
        goto L60
    L56:
        r42 = null;
    L60:
        View r115 = getVideoContainerView();     // Catch: Exception -> L67
        if ((r115 instanceof w9) == false) goto L63;
        r11 = (w9) r115;     // Catch: Exception -> L67
    L63:
        if (r11 == null) goto L176;
        r11.getVideoView().n();     // Catch: Exception -> L67
        r11.getVideoView().start();     // Catch: Exception -> L67
        return;
    L176:
        return;
    }

    public final void c(@NotNull t9 r5) {
        Intrinsics.checkNotNullParameter(r5, "videoAsset");
        l5 r0 = this.V;
        if (r0 == null) goto L6;
        String r2 = this.W;
        Intrinsics.checkNotNullExpressionValue(r2, "TAG");
        r0.a(r2, "Video completed; rewards, if any, will be unlocked and end-card displayed");
    L6:
        Object r1 = r5.t.get("didSignalVideoCompleted");
        if ((r1 instanceof Boolean) == false) goto L9;
        Boolean r3 = (Boolean) r1;
    L10:
        c3 r4 = this.h;
        if (r4 == null) goto L14;
        r4.d();
        this.h.b();
    L14:
        if (Intrinsics.c(r3, Boolean.TRUE) == false) goto L19;
        l5 r6 = this.V;
        if (r6 == null) goto L24;
        String r7 = this.W;
        Intrinsics.checkNotNullExpressionValue(r7, "TAG");
        r6.a(r7, "Ignoring callback onAdRewardsUnlocked(), as it is only fired after first time video is played.");
    L24:
        if (1 != this.a) goto L27;
        b(r5);
        return;
    L27:
        return;
    L19:
        y();
        i8.b r8 = this.v;
        if (r8 == null) goto L24;
        r8.g();
        goto L24
    L9:
        r3 = null;
        goto L10
    }

    public final void d(@NotNull t9 r6) {
        Intrinsics.checkNotNullParameter(r6, "videoAsset");
        l5 r0 = this.V;
        if (r0 == null) goto L6;
        String r2 = this.W;
        Intrinsics.checkNotNullExpressionValue(r2, "TAG");
        r0.a(r2, Intrinsics.o("Firing Q4 beacons for completion at ", Integer.valueOf(r6.D)));
    L6:
        r6.t.put("didQ4Fire", Boolean.TRUE);
        r6.a("complete", j(r6), null, this.V);
        ye r7 = this.o;
        if (r7 == null) goto L10;
        r7.a((byte) 12);
    L10:
        l5 r8 = this.V;
        if (r8 == null) goto L15;
        String r1 = this.W;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r8.a(r1, "onVideoQuartileEvent(Q4)");
        return;
    }

    public final void e(@NotNull t9 r5) {
        Intrinsics.checkNotNullParameter(r5, "videoAsset");
        if (this.s == false) goto L5;
        return;
    L5:
        r5.t.put("lastMediaVolume", 0);
        r5.a("mute", j(r5), null, this.V);
        l5 r6 = this.V;
        if (r6 == null) goto L9;
        String r0 = this.W;
        Intrinsics.checkNotNullExpressionValue(r0, "TAG");
        r6.a(r0, "onVideoMuted");
    L9:
        ye r7 = this.o;
        if (r7 == null) goto L14;
        r7.a((byte) 13);
        return;
    }

    public final void f(@NotNull t9 r5) {
        Intrinsics.checkNotNullParameter(r5, "videoAsset");
        if (this.s == false) goto L5;
        return;
    L5:
        b(h());
        r5.a("pause", j(r5), null, this.V);
        l5 r6 = this.V;
        if (r6 == null) goto L9;
        String r0 = this.W;
        Intrinsics.checkNotNullExpressionValue(r0, "TAG");
        r6.a(r0, "onVideoPaused");
    L9:
        ye r7 = this.o;
        if (r7 == null) goto L14;
        r7.a((byte) 7);
        return;
    }

    public final void g(@NotNull t9 r8) {
        Intrinsics.checkNotNullParameter(r8, "videoAsset");
        if (this.s == false) goto L5;
        return;
    L5:
        l5 r0 = this.V;
        if (r0 == null) goto L9;
        String r1 = this.W;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r0.a(r1, "onVideoPlayed");
    L9:
        Boolean r2 = null;
        if (this.a != 0) goto L46;
        Object r3 = r8.t.get("currentMediaVolume");
        if ((r3 instanceof Integer) == false) goto L14;
        Integer r4 = (Integer) r3;
    L15:
        int r5 = 0;
        if (r4 != null) goto L18;
        int r6 = 0;
    L19:
        Object r7 = r8.t.get("lastMediaVolume");
        if ((r7 instanceof Integer) == false) goto L22;
        Integer r9 = (Integer) r7;
    L23:
        if (r9 != null) goto L25;
        int r10 = 0;
    L26:
        if (r6 <= 0) goto L29;
        if (r10 != 0) goto L29;
        i(r8);
    L29:
        Object r11 = r8.t.get("currentMediaVolume");
        if ((r11 instanceof Integer) == false) goto L32;
        Integer r12 = (Integer) r11;
    L33:
        if (r12 != null) goto L35;
        int r13 = 0;
    L36:
        Object r14 = r8.t.get("lastMediaVolume");
        if ((r14 instanceof Integer) == false) goto L39;
        Integer r15 = (Integer) r14;
    L40:
        if (r15 == null) goto L43;
        r5 = r15.intValue();
    L43:
        if (r13 != 0) goto L46;
        if (r5 <= 0) goto L46;
        e(r8);
        goto L46
    L39:
        r15 = null;
        goto L40
    L35:
        r13 = r12.intValue();
        goto L36
    L32:
        r12 = null;
        goto L33
    L25:
        r10 = r9.intValue();
        goto L26
    L22:
        r9 = null;
        goto L23
    L18:
        r6 = r4.intValue();
        goto L19
    L14:
        r4 = null;
    L46:
        Object r16 = r8.t.get("didStartPlaying");
        if ((r16 instanceof Boolean) == false) goto L50;
        r2 = (Boolean) r16;
    L50:
        if (Intrinsics.c(r2, Boolean.FALSE) == false) goto L56;
        r8.t.put("didStartPlaying", Boolean.TRUE);
        ye r17 = getViewableAd();
        if (r17 == null) goto L57;
        r17.a((byte) 6);
        return;
    L57:
        return;
    }

    @Override // com.inmobi.media.i8, com.inmobi.media.i
    @NotNull
    public String getCreativeId() {
        return this.U;
    }

    @Override // com.inmobi.media.i8, com.inmobi.media.i
    @Nullable
    public i.a getFullScreenEventsListener() {
        return this.Z;
    }

    @Override // com.inmobi.media.i8, com.inmobi.media.i
    @NotNull
    public String getImpressionId() {
        return this.T;
    }

    @Override // com.inmobi.media.i8, com.inmobi.media.i
    @Nullable
    public View getVideoContainerView() {
        WeakReference<View> r0 = this.Y;
        if (r0 != null) goto L6;
        return null;
    L6:
        return r0.get();
    }

    @Override // com.inmobi.media.i8, com.inmobi.media.i
    @Nullable
    public ye getViewableAd() {
        Context r8 = k();
        if (this.o != null) goto L58;
        if (r8 == null) goto L58;
        d();
        this.o = new t5(this, new bf(this, this.V), this.V);
        Set<yd> r1 = this.d;
        if (r1 == null) goto L58;
        Iterator<T> r9 = r1.iterator();
    L10:
        if (r9.hasNext() == false) goto L58;
        yd r2 = (yd) r9.next();
        if (r2.a != 3) goto L10;
        Object r3 = r2.b.get("omidAdSession");     // Catch: Exception -> L51
        Integer r4 = null;
        if ((r3 instanceof k0) == false) goto L17;
        k0 r5 = (k0) r3;     // Catch: Exception -> L51
    L18:
        Object r6 = r2.b.get("videoAutoPlay");     // Catch: Exception -> L51
        if ((r6 instanceof Boolean) == false) goto L21;
        Boolean r7 = (Boolean) r6;     // Catch: Exception -> L51
    L22:
        int r10 = 0;
        if (r7 != null) goto L25;
        boolean r11 = false;
    L26:
        Object r12 = r2.b.get("videoSkippable");     // Catch: Exception -> L51
        if ((r12 instanceof Boolean) == false) goto L29;
        Boolean r13 = (Boolean) r12;     // Catch: Exception -> L51
    L30:
        if (r13 != null) goto L32;
        boolean r14 = false;
    L33:
        Object r15 = r2.b.get("videoSkipOffset");     // Catch: Exception -> L51
        if ((r15 instanceof Integer) == false) goto L36;
        r4 = (Integer) r15;     // Catch: Exception -> L51
    L36:
        if (r4 == null) goto L39;
        r10 = r4.intValue();     // Catch: Exception -> L51
    L39:
        if (r14 == false) goto L41;
        VastProperties r16 = VastProperties.createVastPropertiesForSkippableMedia(r10, r11, Position.STANDALONE);     // Catch: Exception -> L51
    L42:
        VastProperties r17 = r16;
        ye r18 = this.o;     // Catch: Exception -> L51
        if (r5 == null) goto L46;
        if (r18 == null) goto L46;
        Intrinsics.checkNotNullExpressionValue(r17, "vastProperties");     // Catch: Exception -> L51
        this.o = new sa(r8, r18, this, r5, r17, this.V);     // Catch: Exception -> L51
    L46:
        l5 r19 = this.V;     // Catch: Exception -> L51
        if (r19 == null) goto L10;
        String r20 = this.W;     // Catch: Exception -> L51
        Intrinsics.checkNotNullExpressionValue(r20, "TAG");     // Catch: Exception -> L51
        r19.b(r20, "Did not find a OMID video ad session; the OMID decorator will not be applied.");     // Catch: Exception -> L51
        goto L10
    L41:
        r16 = VastProperties.createVastPropertiesForNonSkippableMedia(r11, Position.STANDALONE);     // Catch: Exception -> L51
        goto L42
    L32:
        r14 = r13.booleanValue();     // Catch: Exception -> L51
        goto L33
    L29:
        r13 = null;
        goto L30
    L25:
        r11 = r7.booleanValue();     // Catch: Exception -> L51
        goto L26
    L21:
        r7 = null;
        goto L22
    L17:
        r5 = null;
    L51:
        e = move-exception;
        l5 r21 = this.V;
        if (r21 == null) goto L56;
        String r22 = this.W;
        Intrinsics.checkNotNullExpressionValue(r22, "TAG");
        r21.b(r22, Intrinsics.o("Exception occurred while creating the video viewable ad : ", e.getMessage()));
    L56:
        w5.a.a(new g2(e));
    L58:
        return this.o;
    }

    public final void h(@NotNull t9 r5) {
        Intrinsics.checkNotNullParameter(r5, "videoAsset");
        if (this.s == false) goto L5;
        return;
    L5:
        d(h());
        r5.a("resume", j(r5), null, this.V);
        l5 r6 = this.V;
        if (r6 == null) goto L9;
        String r0 = this.W;
        Intrinsics.checkNotNullExpressionValue(r0, "TAG");
        r6.a(r0, "onVideoResumed");
    L9:
        ye r7 = this.o;
        if (r7 == null) goto L14;
        r7.a((byte) 8);
        return;
    }

    public final void i(@NotNull t9 r5) {
        Intrinsics.checkNotNullParameter(r5, "videoAsset");
        if (this.s == false) goto L5;
        return;
    L5:
        r5.t.put("lastMediaVolume", 15);
        r5.a("unmute", j(r5), null, this.V);
        l5 r6 = this.V;
        if (r6 == null) goto L9;
        String r0 = this.W;
        Intrinsics.checkNotNullExpressionValue(r0, "TAG");
        r6.a(r0, "onVideoUnMuted");
    L9:
        ye r7 = this.o;
        if (r7 == null) goto L14;
        r7.a((byte) 14);
        return;
    }

    @Override // com.inmobi.media.i8
    @NotNull
    public df j() {
        return this.a0;
    }

    public final Map<String, String> j(t9 r16) {
        o8 r2 = r16.r;
        Integer r4 = null;
        if ((r2 instanceof r8) == false) goto L5;
        r8 r3 = (r8) r2;
    L6:
        HashMap r5 = new HashMap();
        WeakReference<View> r6 = this.Y;
        if (r6 != null) goto L9;
        View r7 = null;
    L11:
        if ((r7 instanceof w9) == false) goto L13;
        w9 r8 = (w9) r7;
    L15:
        if (r8 == null) goto L21;
        v9 r9 = r8.getVideoView();
        if (r9 == null) goto L21;
        String r10 = (String) r5.put("$MD", String.valueOf(kotlin.math.a.a((((double) r9.getDuration()) * 1.0d) / ((double) 1000))));
    L21:
        r5.put("[ERRORCODE]", "405");
        SecureRandom r11 = new SecureRandom();
        StringBuilder r12 = new StringBuilder();
        int r13 = 0;
    L23:
        if (r13 != 0) goto L25;
        r13 = (r11.nextInt() & Integer.MAX_VALUE) % 10;
        goto L23
    L25:
        r12.append(r13);
        int r14 = 1;
    L26:
        r14 = r14 + 1;
        r12.append((r11.nextInt() & Integer.MAX_VALUE) % 10);
        if (r14 <= 7) goto L26;
        String r15 = r12.toString();
        Intrinsics.checkNotNullExpressionValue(r15, "sb.toString()");
        r5.put("[CACHEBUSTING]", r15);
        ve r17 = r16.b();
        if (r17 == null) goto L35;
        String r18 = r17.a();
        if (r18 == null) goto L35;
        String r19 = (String) r5.put("[ASSETURI]", r18);
    L35:
        r5.put("$TS", String.valueOf(System.currentTimeMillis()));
        Object r1 = r16.t.get("seekPosition");
        if ((r1 instanceof Integer) == false) goto L38;
        r4 = (Integer) r1;
    L38:
        if (r4 != null) goto L40;
        int r20 = 0;
    L41:
        kotlin.jvm.internal.d0 r21 = kotlin.jvm.internal.d0.a;
        Locale r22 = Locale.US;
        TimeUnit r110 = TimeUnit.MILLISECONDS;
        long r111 = r20;
        String r23 = String.format(r22, "%02d:%02d:%02d.%03d", Arrays.copyOf(new Object[]{Long.valueOf(r110.toHours(r111)), Long.valueOf(r110.toMinutes(r111) - TimeUnit.HOURS.toMinutes(r110.toHours(r111))), Long.valueOf(r110.toSeconds(r111) - TimeUnit.MINUTES.toSeconds(r110.toMinutes(r111))), Long.valueOf(r111 - (r110.toSeconds(r111) * ((long) 1000)))}, 4));
        Intrinsics.checkNotNullExpressionValue(r23, "java.lang.String.format(locale, format, *args)");
        r5.put("[CONTENTPLAYHEAD]", r23);
        if (r3 == null) goto L45;
        String r24 = (String) r5.put("$STS", String.valueOf(r3.y));
    L45:
        Object r25 = this.b.u;
        if (r25 != null) goto L48;
        r25 = new HashMap();
    L48:
        r5.putAll(r25);
        return r5;
    L40:
        r20 = r4.intValue();
        goto L41
    L13:
        r8 = null;
        goto L15
    L9:
        r7 = r6.get();
        goto L11
    L5:
        r3 = null;
        goto L6
    }

    @Override // com.inmobi.media.i8
    public boolean n() {
        if (this.a == 0) goto L5;
    L7:
        return false;
    L5:
        if (g() == null) goto L7;
        return true;
    }

    @Override // com.inmobi.media.i8
    public void p() {
        super.p();
        View r0 = getVideoContainerView();
        if ((r0 instanceof w9) == false) goto L5;
        w9 r1 = (w9) r0;
    L6:
        if (r1 == null) goto L17;
        v9 r2 = r1.getVideoView();
        if (this.a == 0) goto L11;
    L15:
        r2.pause();
        return;
    L11:
        if (n() == true) goto L15;
        if (r2.getVideoVolume() <= 0) goto L15;
        r2.setLastVolume(-2);
        a(true);
        goto L15
    L17:
        return;
    L5:
        r1 = null;
        goto L6
    }

    @Override // com.inmobi.media.i8
    public boolean u() {
        return !this.z;
    }

    public final void z() {
        c3 r0 = this.h;
        if (r0 == null) goto L5;
        r0.e();
        this.h.b();
    L5:
        ye r1 = this.o;
        if (r1 == null) goto L10;
        r1.a((byte) 15);
        return;
    }
}
