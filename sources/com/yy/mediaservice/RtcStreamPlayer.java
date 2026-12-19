package com.yy.mediaservice;

import android.os.Bundle;
import android.os.SystemClock;
import android.view.ViewGroup;
import com.thunder.livesdk.ThunderRtcVideoTransParam;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.voice.debug.MediaDebugInfoKey;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class RtcStreamPlayer extends g {

    @NotNull
    private final String k;

    @Nullable
    private volatile ViewGroup l;

    @Nullable
    private m0 m;
    private long n;
    private long o;
    private boolean p;

    @NotNull
    private final b q;

    @NotNull
    private final a r;

    @SourceDebugExtension
    public static final class a extends com.yy.mediaservice.rtc.callback.f {
        final /* synthetic */ RtcStreamPlayer a;

        a(RtcStreamPlayer r1) {
            this.a = r1;
        }

        @Override // com.yy.mediaservice.rtc.callback.f, com.yy.mediaservice.rtc.callback.d
        public void J(@Nullable String r1, @Nullable String r2, @Nullable ArrayList<ThunderRtcVideoTransParam> r3) {
        }

        @Override // com.yy.mediaservice.rtc.callback.f, com.yy.mediaservice.rtc.callback.d
        public void R0(@Nullable String r9, @NotNull com.yy.hiyo.voice.base.bean.e r10) {
            Intrinsics.checkNotNullParameter(r10, "stats");
            if (com.yy.base.utils.g.e() == false) goto L35;
            com.yy.hiyo.voice.base.mediav1.bean.c r0 = this.a.g();
            if (r0 == null) goto L7;
            String r1 = r0.e();
        L9:
            if (Intrinsics.c(r9, r1) == false) goto L36;
            com.yy.voice.debug.a r2 = (com.yy.voice.debug.a) ServiceManagerProxy.getService(com.yy.voice.debug.a.class);
            if (r2 == null) goto L37;
            if (r9 == null) goto L14;
            long r3 = Long.parseLong(r9);
        L15:
            HashMap<MediaDebugInfoKey, String> r4 = new HashMap();
            MediaDebugInfoKey r5 = MediaDebugInfoKey.UID;
            if (r9 != null) goto L18;
            r9 = "";
        L18:
            r4.put(r5, r9);
            MediaDebugInfoKey r11 = MediaDebugInfoKey.RESOLUTION;
            StringBuilder r6 = new StringBuilder();
            r6.append(r10.j());
            r6.append('X');
            r6.append(r10.e());
            r4.put(r11, r6.toString());
            MediaDebugInfoKey r12 = MediaDebugInfoKey.DECODE_TYPE;
            int r7 = r10.b();
            String r8 = "未知";
            if (r7 == 1) goto L23;
            if (r7 == 2) goto L22;
            String r13 = "未知";
        L24:
            r4.put(r12, r13);
            MediaDebugInfoKey r14 = MediaDebugInfoKey.CODEC_TYPE;
            int r15 = r10.a();
            if (r15 == 1) goto L32;
            if (r15 != 2) goto L28;
            r8 = "H264";
        L33:
            r4.put(r14, r8);
            r4.put(MediaDebugInfoKey.DECODE_RATE, String.valueOf(r10.g()));
            r4.put(MediaDebugInfoKey.FRAME_RATE, String.valueOf(r10.c()));
            r4.put(MediaDebugInfoKey.STREAM_TYPE, "源流");
            Unit r16 = Unit.a;
            r2.br(r3, "rtc", r4);
            return;
        L28:
            if (r15 != 3) goto L33;
            r8 = "H265";
            goto L33
        L32:
            r8 = "VP8";
            goto L33
        L22:
            r13 = "软解";
            goto L24
        L23:
            r13 = "硬解";
            goto L24
        L14:
            r3 = 0;
            goto L15
        L37:
            return;
        L36:
            return;
        L7:
            r1 = null;
            goto L9
        }

        @Override // com.yy.mediaservice.rtc.callback.f, com.yy.mediaservice.rtc.callback.d
        public void onRemoteVideoPlay(@NotNull String r7, int r8, int r9, int r10) {
            Intrinsics.checkNotNullParameter(r7, "uid");
            super.onRemoteVideoPlay(r7, r8, r9, r10);
            com.yy.hiyo.voice.base.mediav1.bean.c r0 = this.a.g();
            if (r0 == null) goto L5;
            String r1 = r0.e();
        L7:
            if (Intrinsics.c(r7, r1) == false) goto L29;
            com.yy.base.logger.m.l(RtcStreamPlayer.A(this.a), "onRemoteVideoPlay cur:" + this.a.g() + ", uid:" + r7 + ", w:" + r8 + ", h:" + r9 + ", el:" + r10, new Object[0]);
            if (RtcStreamPlayer.x(this.a) <= 0) goto L11;
            RtcStreamPlayer.C(this.a, SystemClock.elapsedRealtime() - RtcStreamPlayer.x(this.a));
            RtcStreamPlayer.D(this.a, 0);
        L11:
            this.a.r(PlayerStatus.PLAYED);
            this.a.t(r8);
            this.a.n(r9);
            this.a.q(PlaybackStatus.PLAYING);
            com.yy.hiyo.voice.base.mediav1.bean.c r11 = this.a.g();
            if (r11 == null) goto L30;
            RtcStreamPlayer r2 = this.a;
            Iterator<T> r3 = r2.h().iterator();
        L15:
            if (r3.hasNext() == false) goto L17;
            ((b0) r3.next()).J3(r11, r8, r9);
            goto L15
        L17:
            Iterator<T> r12 = r2.h().iterator();
        L19:
            if (r12.hasNext() == false) goto L22;
            ((b0) r12.next()).Ie(r11, r2.i());
            goto L19
        L22:
            if (com.yy.base.utils.g.e() == false) goto L31;
            com.yy.voice.debug.a r13 = (com.yy.voice.debug.a) ServiceManagerProxy.getService(com.yy.voice.debug.a.class);
            if (r13 == null) goto L32;
            r13.g3(Long.parseLong(r7), "rtc", new HashMap());
            return;
        L32:
            return;
        L31:
            return;
        L30:
            return;
        L29:
            return;
        L5:
            r1 = null;
            goto L7
        }

        @Override // com.yy.mediaservice.rtc.callback.f, com.yy.mediaservice.rtc.callback.d
        public void onRemoteVideoStopped(@NotNull String r4, boolean r5) {
            Intrinsics.checkNotNullParameter(r4, "uid");
            super.onRemoteVideoStopped(r4, r5);
            com.yy.hiyo.voice.base.mediav1.bean.c r0 = this.a.g();
            if (r0 == null) goto L5;
            String r1 = r0.e();
        L7:
            if (Intrinsics.c(r4, r1) == false) goto L15;
            if (r5 == false) goto L17;
            this.a.q(PlaybackStatus.END);
            com.yy.hiyo.voice.base.mediav1.bean.c r6 = this.a.g();
            if (r6 == null) goto L18;
            RtcStreamPlayer r7 = this.a;
            Iterator<T> r2 = r7.h().iterator();
        L13:
            if (r2.hasNext() == false) goto L19;
            ((b0) r2.next()).Ie(r6, r7.i());
            goto L13
        L19:
            return;
        L18:
            return;
        L17:
            return;
        L15:
            return;
        L5:
            r1 = null;
            goto L7
        }

        @Override // com.yy.mediaservice.rtc.callback.f, com.yy.mediaservice.rtc.callback.d
        public void onVideoSizeChanged(@NotNull String r4, int r5, int r6, int r7) {
            Intrinsics.checkNotNullParameter(r4, "uid");
            super.onVideoSizeChanged(r4, r5, r6, r7);
            com.yy.hiyo.voice.base.mediav1.bean.c r0 = this.a.g();
            if (r0 == null) goto L5;
            String r1 = r0.e();
        L7:
            if (Intrinsics.c(r4, r1) == false) goto L14;
            com.yy.base.logger.m.l(RtcStreamPlayer.A(this.a), "onVideoSizeChanged cur:" + this.a.g() + ", uid:" + r4 + ", w:" + r5 + ", h:" + r6 + ", r:" + r7, new Object[0]);
            this.a.t(r5);
            this.a.n(r6);
            com.yy.hiyo.voice.base.mediav1.bean.c r8 = this.a.g();
            if (r8 == null) goto L16;
            Iterator<T> r9 = this.a.h().iterator();
        L12:
            if (r9.hasNext() == false) goto L17;
            ((b0) r9.next()).W2(r8, r5, r6);
            goto L12
        L17:
            return;
        L16:
            return;
        L14:
            return;
        L5:
            r1 = null;
            goto L7
        }
    }

    public static final class b implements com.yy.mediaservice.room.b {
        final /* synthetic */ String a;
        final /* synthetic */ RtcStreamPlayer b;

        b(String r1, RtcStreamPlayer r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.mediaservice.room.b
        public void M7(@NotNull com.yy.mediaservice.room.a r2, int r3) {
            Intrinsics.checkNotNullParameter(r2, "room");
            if (Intrinsics.c(r2.a(), this.a) == true) goto L5;
            return;
        L5:
            if (r3 != com.yy.mediaservice.room.a.a8.a()) goto L9;
            this.b.stop();
            this.b.m();
            return;
        }
    }

    public RtcStreamPlayer(@NotNull com.yy.mediaservice.room.a r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r3, "mediaRoom");
        Intrinsics.checkNotNullParameter(r4, "cid");
        super(r3, r4);
        this.k = "RtcStreamPlayer_" + r4;
        b r0 = new b(r4, this);
        this.q = r0;
        r3.C(r0);
        this.r = new a(this);
    }

    public static final /* synthetic */ String A(RtcStreamPlayer r0) {
        return r0.k;
    }

    public static final /* synthetic */ void B(RtcStreamPlayer r0, ViewGroup r1, com.yy.hiyo.voice.base.mediav1.bean.c r2, m0 r3) {
        super.c(r1, r2, r3);
    }

    public static final /* synthetic */ void C(RtcStreamPlayer r0, long r1) {
        r0.o = r1;
    }

    public static final /* synthetic */ void D(RtcStreamPlayer r0, long r1) {
        r0.n = r1;
    }

    public static final /* synthetic */ void E(RtcStreamPlayer r0, ViewGroup r1) {
        r0.l = r1;
    }

    private final void F(final Function0<Unit> r2) {
        if (com.yy.voice.yyvoicemanager.b.e() == false) goto L5;
        r2.invoke();
        return;
    L5:
        com.yy.voice.yyvoicemanager.b.f(new u0(r2));
    }

    private static final void G(Function0 r1) {
        Intrinsics.checkNotNullParameter(r1, "$task");
        r1.invoke();
    }

    public static /* synthetic */ void v(Function0 r0) {
        G(r0);
    }

    public static final /* synthetic */ void w(RtcStreamPlayer r0, Function0 r1) {
        r0.F(r1);
    }

    public static final /* synthetic */ long x(RtcStreamPlayer r2) {
        return r2.n;
    }

    public static final /* synthetic */ a y(RtcStreamPlayer r0) {
        return r0.r;
    }

    public static final /* synthetic */ ViewGroup z(RtcStreamPlayer r0) {
        return r0.l;
    }

    @Override // com.yy.mediaservice.e, com.yy.mediaservice.w
    public void c(@NotNull final ViewGroup r4, @NotNull final com.yy.hiyo.voice.base.mediav1.bean.c r5, @NotNull final m0 r6) {
        Intrinsics.checkNotNullParameter(r4, "container");
        Intrinsics.checkNotNullParameter(r5, "stream");
        Intrinsics.checkNotNullParameter(r6, "options");
        com.yy.base.logger.m.l(this.k, "play container vg:" + r4 + ", stream:" + r5 + ", extra:" + r6.a(), new Object[0]);
        this.p = true;
        this.m = r6;
        F(new RtcStreamPlayer$play$1(r5, this, r4, r6));
    }

    @Override // com.yy.mediaservice.e
    public void m() {
        super.m();
        u().e0(this.q);
        if (this.p == false) goto L9;
        com.yy.base.logger.m.l(this.k, "release", new Object[0]);
        this.p = false;
        com.yy.voice.yyvoicemanager.d r0 = com.yy.voice.yyvoicemanager.d.a;
        long r1 = this.o;
        if (r1 <= 0) goto L7;
        String r5 = "0";
    L8:
        r0.f(r5, "/0", r1);
        this.o = 0;
        goto L9
    L7:
        r5 = "1";
    L9:
        p(null);
    }

    @Override // com.yy.mediaservice.e
    public void s(int r1) {
        super.s(r1);
        if (r1 > 0) goto L5;
        u().i0();
        return;
    L5:
        u().L();
    }

    @Override // com.yy.mediaservice.e, com.yy.mediaservice.w
    public void stop() {
        super.stop();
        u().k0(this.r);
        boolean r3 = false;
        com.yy.base.logger.m.l(this.k, "stop " + f(), new Object[0]);
        com.yy.hiyo.voice.base.mediav1.bean.c r1 = g();
        if (r1 == null) goto L35;
        if (com.yy.base.utils.g.e() == true) goto L7;
    L11:
        com.yy.hiyo.voice.base.mediav1.bean.c r4 = g();
        if (r4 == null) goto L16;
        com.yy.voice.debug.a r0 = (com.yy.voice.debug.a) ServiceManagerProxy.getService(com.yy.voice.debug.a.class);
        if (r0 == null) goto L16;
        r0.ay(Long.parseLong(r4.e()), "rtc");
    L16:
        u().N(Long.parseLong(r1.e()));
        m0 r2 = this.m;
        if (r2 == null) goto L23;
        Bundle r5 = r2.a();
        if (r5 == null) goto L23;
        if (r5.getBoolean("subscribe", false) != true) goto L23;
        r3 = true;
    L23:
        if (r3 == false) goto L35;
        com.yy.mediaservice.room.a r6 = u();
        m0 r7 = this.m;
        String r8 = "";
        if (r7 == null) goto L29;
        Bundle r9 = r7.a();
        if (r9 == null) goto L29;
        String r10 = r9.getString("cid", "");
    L30:
        if (r10 == null) goto L33;
        r8 = r10;
    L33:
        r6.j0(r8, kotlin.collections.r.e(Long.valueOf(Long.parseLong(r1.e()))));
    L29:
        r10 = null;
        goto L30
    L7:
        if (r1.e() == null) goto L11;
        com.yy.voice.debug.a r11 = (com.yy.voice.debug.a) ServiceManagerProxy.getService(com.yy.voice.debug.a.class);
        if (r11 == null) goto L11;
        r11.ay(Long.parseLong(r1.e()), "rtc");
    L35:
        if (f() == null) goto L37;
        com.yy.weight.extensions.k.w(this, new RtcStreamPlayer$stop$2$1(this));
    L37:
        p(null);
    }
}
