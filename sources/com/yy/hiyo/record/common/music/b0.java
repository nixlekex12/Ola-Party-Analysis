package com.yy.hiyo.record.common.music;

import android.content.Context;
import android.media.MediaPlayer;
import android.net.Uri;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.squareup.wire.AndroidMessage;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.utils.d1;
import com.yy.base.utils.n0;
import com.yy.base.utils.w1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.bbs.srv.mgr.PostMTVMusicEntranceReq;
import net.ihago.bbs.srv.mgr.PostMTVMusicEntranceRes;
import net.ihago.bbs.srv.mgr.PostMusicEntranceReq;
import net.ihago.bbs.srv.mgr.PostMusicEntranceRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class b0 implements MediaPlayer.OnPreparedListener, MediaPlayer.OnCompletionListener, MediaPlayer.OnErrorListener {

    @NotNull
    public static final b0 a = null;

    @Nullable
    private static MediaPlayer b;

    @NotNull
    private static final com.ycloud.common.e c = null;

    @NotNull
    private static String d;
    private static int f;
    private static boolean g;
    private static boolean h;
    private static boolean i;
    private static long j;

    @NotNull
    private static List<com.yy.hiyo.record.common.music.b> k;

    @NotNull
    private static List<com.yy.hiyo.record.common.music.a> l;

    public static final class a implements com.yy.appbase.callback.b<Boolean> {
        a() {
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(Boolean r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
        }

        public void a(@Nullable Boolean r1, @NotNull Object... r2) {
            Intrinsics.checkNotNullParameter(r2, "ext");
            b0.i(true);
        }
    }

    public static final class b extends com.yy.hiyo.proto.callback.k<PostMTVMusicEntranceRes> {
        b() {
            super("PostMTVMusicEntranceRes");
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((PostMTVMusicEntranceRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r4, int r5) {
            super.u(r4, r5);
            b0.j(false);
            com.yy.base.logger.m.l("MusicService", "PostMTVMusicEntranceRes onError=" + r4 + ", code=" + r5, new Object[0]);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((PostMTVMusicEntranceRes) r1, r2, r4);
        }

        public void x(@NotNull PostMTVMusicEntranceRes r3, long r4, @Nullable String r6) {
            Intrinsics.checkNotNullParameter(r3, CrashHianalyticsData.MESSAGE);
            boolean r5 = false;
            com.yy.base.logger.m.l("MusicService", "PostMTVMusicEntranceRes onResponse code=" + r4, new Object[0]);
            b0 r7 = b0.a;
            Long r8 = r3.result.errcode;
            if (r8 != null) goto L6;
        L8:
            b0.j(r5);
            d1.u(b0.g(b0.a), b0.h());
            return;
        L6:
            if (r8.longValue() != 0) goto L8;
            r5 = true;
            goto L8
        }
    }

    public static final class c extends com.yy.hiyo.proto.callback.k<PostMusicEntranceRes> {
        c() {
            super("PostMusicEntranceRes");
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((PostMusicEntranceRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r4, int r5) {
            super.u(r4, r5);
            b0.k(false);
            com.yy.base.logger.m.l("MusicService", "PostMusicEntranceRes onError=" + r4 + ", code=" + r5, new Object[0]);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((PostMusicEntranceRes) r1, r2, r4);
        }

        public void x(@NotNull PostMusicEntranceRes r3, long r4, @Nullable String r6) {
            Intrinsics.checkNotNullParameter(r3, CrashHianalyticsData.MESSAGE);
            boolean r5 = false;
            com.yy.base.logger.m.l("MusicService", "PostMusicEntranceRes onResponse code=" + r4, new Object[0]);
            b0 r7 = b0.a;
            Long r8 = r3.result.errcode;
            if (r8 != null) goto L6;
        L8:
            b0.k(r5);
            return;
        L6:
            if (r8.longValue() != 0) goto L8;
            r5 = true;
            goto L8
        }
    }

    static {
        a = new b0();
        c = new com.ycloud.common.e("music_player");
        d = "";
        f = com.yy.hiyo.record.common.music.a.a.b();
        k = new ArrayList();
        l = new ArrayList();
    }

    private b0() {
    }

    private static final void B(int r3) {
        MediaPlayer r0 = b;
        if (r0 == null) goto L7;
        if (r3 < 0) goto L8;
        r0.seekTo(r3);
        r0.start();
        com.yy.base.logger.m.l("MusicService", "seek = " + r3 + ' ' + r0.isPlaying(), new Object[0]);
        return;
    L8:
        return;
    }

    private static final void D() {
        MediaPlayer r0 = b;
        if (r0 == null) goto L5;
        Intrinsics.e(r0);
        r0.stop();
        MediaPlayer r1 = b;
        Intrinsics.e(r1);
        r1.release();
        b = null;
    L5:
        d = "";
        a.G(com.yy.hiyo.record.common.music.a.a.b());
    }

    private final void G(final int r4) {
        com.yy.base.logger.m.l("MusicService", "Music Playing State " + f + " -> " + r4, new Object[0]);
        f = r4;
        com.yy.base.taskexecutor.u.W(new y(r4));
    }

    private static final void H(int r2) {
        Iterator<T> r0 = l.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        ((com.yy.hiyo.record.common.music.a) r0.next()).onStateChanged(r2);
        goto L4
    }

    public static /* synthetic */ void a(int r0) {
        B(r0);
    }

    public static /* synthetic */ void b(int r0) {
        H(r0);
    }

    public static /* synthetic */ void c() {
        D();
    }

    public static /* synthetic */ void d(b0 r0, String r1, boolean r2) {
        v(r0, r1, r2);
    }

    public static /* synthetic */ void e() {
        s();
    }

    public static /* synthetic */ void f() {
        o();
    }

    public static final /* synthetic */ String g(b0 r0) {
        return r0.m();
    }

    public static final /* synthetic */ boolean h() {
        return h;
    }

    public static final /* synthetic */ void i(boolean r0) {
        i = r0;
    }

    public static final /* synthetic */ void j(boolean r0) {
        h = r0;
    }

    public static final /* synthetic */ void k(boolean r0) {
        g = r0;
    }

    private final String m() {
        return "MTVSHOW_" + com.yy.appbase.account.b.n();
    }

    private static final void o() {
        a.t();
    }

    private static final void s() {
        Context r0 = com.yy.base.g.b;
        String r1 = r0.getFilesDir().getPath();
        Intrinsics.checkNotNullExpressionValue(r1, "context.filesDir.path");
        String r3 = d1.o("KTV_EFFECT_KEY");
        Intrinsics.checkNotNullExpressionValue(r3, "getStringValue(KTV_EFFECT_KEY)");
        String r4 = r1 + "/ktv_effect/";
        String r2 = r1 + "/ktv_effect/unzip/";
        String r5 = r4 + "ktv_effect.zip";
        if (Intrinsics.c("d51ae90bd72f1582cce3978df4e9590f", r3) == false) goto L7;
        if (w1.j0(r5) == false) goto L7;
        return;
    L7:
        if (w1.p(r0, "ktv_effect.zip", r4, r2) == false) goto L11;
        String r6 = n0.d(r5);
        com.yy.base.logger.m.l("MusicService", "MD5===" + r6, new Object[0]);
        d1.y("KTV_EFFECT_KEY", r6);
        return;
    }

    private static final void v(b0 r3, String r4, boolean r5) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
    L16:
        th = move-exception;
        com.yy.base.logger.m.d("MusicService", "playMusic exception = " + th, new Object[0]);
        return;
    L4:
        if (b != null) goto L6;
        MediaPlayer r2 = new MediaPlayer();     // Catch: Throwable -> L16
        b = r2;     // Catch: Throwable -> L16
        Intrinsics.e(r2);     // Catch: Throwable -> L16
        r2.setOnPreparedListener(r3);     // Catch: Throwable -> L16
        MediaPlayer r6 = b;     // Catch: Throwable -> L16
        Intrinsics.e(r6);     // Catch: Throwable -> L16
        r6.setOnCompletionListener(r3);     // Catch: Throwable -> L16
        MediaPlayer r7 = b;     // Catch: Throwable -> L16
        Intrinsics.e(r7);     // Catch: Throwable -> L16
        r7.setOnErrorListener(r3);     // Catch: Throwable -> L16
    L6:
        Intrinsics.e(r4);     // Catch: Throwable -> L16
        d = r4;     // Catch: Throwable -> L16
        MediaPlayer r8 = b;     // Catch: Throwable -> L16
        Intrinsics.e(r8);     // Catch: Throwable -> L16
        r8.reset();     // Catch: Throwable -> L16
        MediaPlayer r9 = b;     // Catch: Throwable -> L16
        Intrinsics.e(r9);     // Catch: Throwable -> L16
        r9.setDataSource(d);     // Catch: Throwable -> L16
        if (r5 == false) goto L9;
        MediaPlayer r10 = b;     // Catch: Throwable -> L16
        Intrinsics.e(r10);     // Catch: Throwable -> L16
        r10.prepare();     // Catch: Throwable -> L16
    L10:
        StringBuilder r11 = new StringBuilder();     // Catch: Throwable -> L16
        r11.append("prepare ");     // Catch: Throwable -> L16
        r11.append(r4);     // Catch: Throwable -> L16
        r11.append("  ");     // Catch: Throwable -> L16
        r11.append(r5);     // Catch: Throwable -> L16
        r11.append(' ');     // Catch: Throwable -> L16
        MediaPlayer r12 = b;     // Catch: Throwable -> L16
        if (r12 == null) goto L13;
        Boolean r13 = Boolean.valueOf(r12.isPlaying());     // Catch: Throwable -> L16
    L14:
        r11.append(r13);     // Catch: Throwable -> L16
        com.yy.base.logger.m.l("MusicService", r11.toString(), new Object[0]);     // Catch: Throwable -> L16
        return;
    L13:
        r13 = null;
        goto L14
    L9:
        MediaPlayer r14 = b;     // Catch: Throwable -> L16
        Intrinsics.e(r14);     // Catch: Throwable -> L16
        r14.prepareAsync();     // Catch: Throwable -> L16
        goto L10
    }

    public final void A(final int r3) {
        c.c(new x(r3));     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        com.yy.base.logger.m.d("MusicService", "getDuration exception = " + th, new Object[0]);
    }

    public final void C() {
        G(com.yy.hiyo.record.common.music.a.a.c());
        c.c(new v());
    }

    public final void E(@NotNull com.yy.hiyo.record.common.music.a r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        l.remove(r2);
    }

    public final void F(@NotNull com.yy.hiyo.record.common.music.b r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        k.remove(r2);
    }

    @NotNull
    public final String l() {
        String r0 = com.yy.base.g.b.getFilesDir().getPath();
        Intrinsics.checkNotNullExpressionValue(r0, "context.filesDir.path");
        return (r0 + "/ktv_effect/unzip/") + "/effect0.ofeffect";
    }

    public final void n() {
        com.yy.base.logger.m.l("MusicService", "initRecordParaminitRecordParam", new Object[0]);
        long r3 = System.currentTimeMillis();
        if ((r3 - j) >= 5000) goto L6;
        com.yy.base.logger.m.l("MusicService", "initRecord too quickly", new Object[0]);
        return;
    L6:
        j = r3;
        y();
        z();
        r();
        com.yy.base.taskexecutor.u.r(new z(), 10000);
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public void onCompletion(@Nullable MediaPlayer r2) {
        Iterator<T> r3 = k.iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        ((com.yy.hiyo.record.common.music.b) r3.next()).xa();
        goto L4
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public boolean onError(@Nullable MediaPlayer r1, int r2, int r3) {
        Iterator<T> r4 = k.iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        ((com.yy.hiyo.record.common.music.b) r4.next()).k3();
        goto L4
    L6:
        return true;
    }

    @Override // android.media.MediaPlayer.OnPreparedListener
    public void onPrepared(@Nullable MediaPlayer r5) {
        if (b == null) goto L12;
        com.yy.base.logger.m.l("MusicService", "onPrepared : " + f + ",pauseMusic : ", new Object[0]);
        int r6 = f;
        com.yy.hiyo.record.common.music.a.C2266a r1 = com.yy.hiyo.record.common.music.a.a;
        if (r6 != r1.c()) goto L8;
        com.yy.base.logger.m.w("MusicService", "playState == PAUSE_STATE pause music.", new Object[0]);
        MediaPlayer r7 = b;
        Intrinsics.e(r7);
        r7.pause();
        return;
    L8:
        MediaPlayer r8 = b;
        Intrinsics.e(r8);
        r8.start();
        G(r1.a());
        Iterator<T> r9 = k.iterator();
    L10:
        if (r9.hasNext() == false) goto L14;
        ((com.yy.hiyo.record.common.music.b) r9.next()).I7();
        goto L10
    L14:
        return;
    }

    public final boolean p() {
        return g;
    }

    public final boolean q() {
        boolean r0 = h;
        if (r0 == true) goto L6;
        boolean r1 = d1.g(m(), false);
        com.yy.base.logger.m.l("MusicService", "isSupportMtvTab from sp==== " + r1, new Object[0]);
        return r1;
    L6:
        return r0;
    }

    public final void r() {
        com.yy.base.taskexecutor.u.q(new a0());
    }

    public final void t() {
        if (i == false) goto L5;
        return;
    L5:
        com.yy.hiyo.videorecord.u r0 = (com.yy.hiyo.videorecord.u) ServiceManagerProxy.c().U(com.yy.hiyo.videorecord.u.class);
        if (r0 == null) goto L9;
        r0.fC(new a());
        return;
    }

    public final void u(@Nullable final String r4) {
        if (com.yy.base.utils.r.e(r4) == false) goto L5;
        return;
    L5:
        String r0 = Uri.parse(r4).getScheme();
        if (r0 == null) goto L8;
    L10:
        final boolean r1 = false;
    L11:
        if (r0 == null) goto L13;
    L15:
        c.c(new w(this, r4, r1));
        return;
    L13:
        if (w1.j0(r4) == true) goto L15;
        return;
    L8:
        if (w1.j0(r4) == false) goto L10;
        r1 = true;
        goto L11
    }

    public final void w(@NotNull com.yy.hiyo.record.common.music.b r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        k.add(r2);
    }

    public final void x(@NotNull com.yy.hiyo.record.common.music.a r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        l.add(r2);
    }

    public final void y() {
        if (com.yy.appbase.account.b.n() > 0) goto L5;
    L9:
        com.yy.base.logger.m.l("MusicService", "requestMTV not login or guestlogin", new Object[0]);
        return;
    L5:
        if (com.yy.appbase.account.b.r() == true) goto L9;
        PostMTVMusicEntranceReq r0 = new PostMTVMusicEntranceReq.Builder().build();
        com.yy.hiyo.proto.r.o().M(r0, new b());
    }

    public final void z() {
        if (com.yy.appbase.account.b.n() > 0) goto L5;
    L9:
        com.yy.base.logger.m.l("MusicService", "requestMusic not login or guestlogin", new Object[0]);
        return;
    L5:
        if (com.yy.appbase.account.b.r() == true) goto L9;
        PostMusicEntranceReq r0 = new PostMusicEntranceReq.Builder().build();
        com.yy.hiyo.proto.r.o().M(r0, new c());
    }
}
