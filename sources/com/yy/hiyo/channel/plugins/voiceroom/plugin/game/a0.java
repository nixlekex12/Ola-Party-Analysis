package com.yy.hiyo.channel.plugins.voiceroom.plugin.game;

import android.os.SystemClock;
import com.yy.appbase.media.GameMediaExtInfo;
import com.yy.appbase.media.MediaExtInfo;
import com.yy.appbase.unifyconfig.config.s8;
import com.yy.hiyo.channel.base.bean.m1;
import com.yy.hiyo.channel.base.service.j1;
import com.yy.hiyo.channel.component.music.MusicHelper;
import com.yy.hiyo.game.base.wrapper.IGameWrapper;
import com.yy.hiyo.voice.base.MediaConstant$AudioStatus;
import com.yy.hiyo.voice.base.bean.BgMusicState;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.random.Random;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class a0 implements j1 {

    @NotNull
    public static final b n = null;

    @NotNull
    private final com.yy.hiyo.channel.base.service.j a;

    @NotNull
    private final a b;

    @NotNull
    private final GameMediaExtInfo c;

    @NotNull
    private final ConcurrentHashMap<Long, GameMediaExtInfo> d;

    @NotNull
    private MediaConstant$AudioStatus f;

    @NotNull
    private final ConcurrentHashMap<Long, Pair<Boolean, Long>> g;
    private boolean h;
    private long i;

    @NotNull
    private com.yy.base.taskexecutor.i j;

    @NotNull
    private final Runnable k;
    private boolean l;

    @NotNull
    private final c m;

    public interface a {
        boolean Lb();

        @Nullable
        IGameWrapper n7();
    }

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class c extends com.yy.mediaservice.rtc.callback.e {
        final /* synthetic */ a0 a;

        c(a0 r1) {
            this.a = r1;
        }

        @Override // com.yy.mediaservice.rtc.callback.e, com.yy.mediaservice.rtc.callback.b
        public void onAudioCaptureStatusChange(@NotNull MediaConstant$AudioStatus r5) {
            Intrinsics.checkNotNullParameter(r5, "curStatus");
            super.onAudioCaptureStatusChange(r5);
            if (a0.g(this.a) != r5) goto L5;
            return;
        L5:
            if (com.yy.hiyo.channel.base.e0.f(this.a.p().T2().H(com.yy.appbase.account.b.n())) == true) goto L9;
            if (r5 != MediaConstant$AudioStatus.AUDIO_SPEAKING) goto L9;
            return;
        L9:
            if (r5 != MediaConstant$AudioStatus.AUDIO_SPEAKING) goto L11;
            a0.h(this.a).setRand(Random.Default.nextInt(0, Integer.MAX_VALUE));
        L11:
            a0.k(this.a, r5);
        }

        @Override // com.yy.mediaservice.rtc.callback.e, com.yy.mediaservice.rtc.callback.b
        public void onRecvUserAppMsgData(@Nullable byte[] r9, @Nullable String r10) {
            super.onRecvUserAppMsgData(r9, r10);
            if (r9 != null) goto L5;
            return;
        L5:
            Charset r0 = StandardCharsets.UTF_8;
            Intrinsics.checkNotNullExpressionValue(r0, "UTF_8");
            boolean r3 = false;
            if (kotlin.text.h.P(new String(r9, r0), "virtual", false, 2, null) == false) goto L8;
            return;
        L8:
            ByteString r11 = ByteString.Companion.of(r9, 0, r9.length);
            Charset r1 = Charset.forName("utf-8");
            Intrinsics.checkNotNullExpressionValue(r1, "forName(\"utf-8\")");
            String r12 = r11.string(r1);
            if (r10 == null) goto L27;
            a0 r2 = this.a;
            Object r13 = com.yy.base.utils.json.a.l(r12, com.yy.appbase.media.a.class);     // Catch: Exception -> L24
            Intrinsics.checkNotNullExpressionValue(r13, "parseJsonTye(json, AppMsgData::class.java)");     // Catch: Exception -> L24
            com.yy.appbase.media.a r14 = (com.yy.appbase.media.a) r13;     // Catch: Exception -> L24
            if (r14.b() != 2) goto L22;
            Object r15 = com.yy.base.utils.json.a.l(r14.a(), GameMediaExtInfo.class);     // Catch: Exception -> L24
            Intrinsics.checkNotNullExpressionValue(r15, "parseJsonTye(payloadJson…MediaExtInfo::class.java)");     // Catch: Exception -> L24
            GameMediaExtInfo r16 = (GameMediaExtInfo) r15;     // Catch: Exception -> L24
            long r4 = Long.parseLong(r10);     // Catch: Exception -> L24
            if (Intrinsics.c(a0.i(r2).get(Long.valueOf(r4)), r16) == true) goto L18;
            IGameWrapper r17 = r2.o().n7();     // Catch: Exception -> L24
            if (r17 == null) goto L18;
            r17.onMediaExtInfoChange(MediaExtInfo.Companion.a(r4, r16));     // Catch: Exception -> L24
        L18:
            Long r18 = Long.valueOf(r4);     // Catch: Exception -> L24
            ConcurrentHashMap r5 = a0.e(r2);     // Catch: Exception -> L24
            if (r16.bgm() != 1) goto L21;
            r3 = true;
        L21:
            r5.put(r18, new Pair(Boolean.valueOf(r3), Long.valueOf(SystemClock.elapsedRealtime())));     // Catch: Exception -> L24
            Long r19 = Long.valueOf(r4);     // Catch: Exception -> L24
            a0.i(r2).put(r19, r16);     // Catch: Exception -> L24
            a0.j(r2);     // Catch: Exception -> L24
        L22:
            a0.d(r2);     // Catch: Exception -> L24
            com.yy.base.taskexecutor.u.Z(a0.f(r2));     // Catch: Exception -> L24
            com.yy.base.taskexecutor.u.r(a0.f(r2), 10000);     // Catch: Exception -> L24
            return;
        L28:
            return;
        }
    }

    static {
        n = new b(null);
    }

    public a0(@NotNull com.yy.hiyo.channel.base.service.j r3, @NotNull a r4) {
        Intrinsics.checkNotNullParameter(r3, "channel");
        Intrinsics.checkNotNullParameter(r4, "callback");
        this.a = r3;
        this.b = r4;
        this.c = new GameMediaExtInfo(0, 0, 2, null);
        this.d = new ConcurrentHashMap();
        this.f = MediaConstant$AudioStatus.AUDIO_SILENT;
        this.g = new ConcurrentHashMap();
        com.yy.base.taskexecutor.i r5 = com.yy.base.taskexecutor.u.j(new y(this), s8.b.e(), false);
        Intrinsics.checkNotNullExpressionValue(r5, "createAPollExecuter(\n   …          false\n        )");
        this.j = r5;
        this.k = new z(this);
        this.m = new c(this);
    }

    public static /* synthetic */ void a(a0 r0) {
        m(r0);
    }

    public static /* synthetic */ void b(a0 r0) {
        s(r0);
    }

    public static /* synthetic */ void c(a0 r0) {
        v(r0);
    }

    public static final /* synthetic */ void d(a0 r0) {
        r0.l();
    }

    public static final /* synthetic */ ConcurrentHashMap e(a0 r0) {
        return r0.g;
    }

    public static final /* synthetic */ Runnable f(a0 r0) {
        return r0.k;
    }

    public static final /* synthetic */ MediaConstant$AudioStatus g(a0 r0) {
        return r0.f;
    }

    public static final /* synthetic */ GameMediaExtInfo h(a0 r0) {
        return r0.c;
    }

    public static final /* synthetic */ ConcurrentHashMap i(a0 r0) {
        return r0.d;
    }

    public static final /* synthetic */ void j(a0 r0) {
        r0.q();
    }

    public static final /* synthetic */ void k(a0 r0, MediaConstant$AudioStatus r1) {
        r0.f = r1;
    }

    private final void l() {
        if (this.b.Lb() == true) goto L14;
        long r0 = SystemClock.elapsedRealtime();
        ArrayList r2 = new ArrayList();
        Iterator<Map.Entry<Long, Pair<Boolean, Long>>> r3 = this.g.entrySet().iterator();
    L6:
        if (r3.hasNext() == false) goto L10;
        Map.Entry<Long, Pair<Boolean, Long>> r4 = r3.next();
        if ((r0 - r4.getValue().getSecond().longValue()) <= 10000) goto L6;
        r2.add(r4.getKey());
        goto L6
    L10:
        Iterator r1 = r2.iterator();
    L12:
        if (r1.hasNext() == false) goto L21;
        long r5 = ((Number) r1.next()).longValue();
        this.g.remove(Long.valueOf(r5));
        goto L12
    L21:
        return;
    }

    private static final void m(a0 r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.l();
        r1.q();
    }

    private final void q() {
        if (this.b.Lb() == true) goto L14;
        Collection<Pair<Boolean, Long>> r0 = this.g.values();
        Intrinsics.checkNotNullExpressionValue(r0, "bgmStateCache.values");
        Iterator<T> r1 = r0.iterator();
    L6:
        if (r1.hasNext() == false) goto L10;
        Object r2 = r1.next();
        if (((Boolean) ((Pair) r2).getFirst()).booleanValue() == false) goto L6;
    L11:
        if (r2 != null) goto L14;
        boolean r3 = false;
    L16:
        if (r3 == this.h) goto L18;
    L19:
        this.i = SystemClock.elapsedRealtime();
        com.yy.base.logger.m.l("GameMediaExtInfoHandler", "handleBgmStateChange " + r3, new Object[0]);
        this.h = r3;
        IGameWrapper r4 = this.b.n7();
        if (r4 == null) goto L27;
        r4.onBgmStateChange(new BgMusicState(this.h ? 1 : 0));
        return;
    L27:
        return;
    L18:
        if ((SystemClock.elapsedRealtime() - this.i) > 5000) goto L19;
        return;
    L10:
        r2 = null;
    L14:
        r3 = true;
        goto L16
    }

    private static final void s(a0 r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.t();
    }

    private final void t() {
        com.yy.mediaservice.room.a r0 = this.a.D3().N8();
        if (r0 == null) goto L18;
        GameMediaExtInfo.a r1 = GameMediaExtInfo.Companion;
        boolean r4 = false;
        if (this.f != MediaConstant$AudioStatus.AUDIO_SPEAKING) goto L7;
        boolean r2 = true;
    L9:
        if (MusicHelper.c() != 1) goto L11;
        r4 = true;
    L11:
        int r3 = r1.a(r2, r4);
        if (r3 == this.c.getState()) goto L16;
        this.c.setState(r3);
        IGameWrapper r5 = this.b.n7();
        if (r5 == null) goto L16;
        r5.onMediaExtInfoChange(MediaExtInfo.Companion.a(com.yy.appbase.account.b.n(), this.c));
    L16:
        q();
        String r6 = com.yy.base.utils.json.a.o(this.c);
        com.yy.appbase.media.a r7 = new com.yy.appbase.media.a();
        r7.d(2);
        r7.c(r6);
        String r8 = com.yy.base.utils.json.a.o(r7);
        Intrinsics.checkNotNullExpressionValue(r8, "toJson(msgData)");
        Charset r9 = Charset.forName("utf-8");
        Intrinsics.checkNotNullExpressionValue(r9, "forName(\"utf-8\")");
        byte[] r10 = r8.getBytes(r9);
        Intrinsics.checkNotNullExpressionValue(r10, "this as java.lang.String).getBytes(charset)");
        r0.sendUserAppMsgData(r10);
        return;
    L7:
        r2 = false;
        goto L9
    }

    private static final void v(a0 r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.t();
    }

    public final void n() {
        com.yy.base.taskexecutor.u.Z(this.k);
        com.yy.mediaservice.room.a r0 = this.a.D3().N8();
        if (r0 == null) goto L5;
        r0.T(this.m);
    L5:
        w();
        this.a.T2().Q6(this);
    }

    @NotNull
    public final a o() {
        return this.b;
    }

    @Override // com.yy.hiyo.channel.base.service.j1
    public void onSeatUpdate(@Nullable List<m1> r9) {
        if (r9 == null) goto L31;
        Iterator<T> r10 = r9.iterator();
    L5:
        if (r10.hasNext() == false) goto L43;
        m1 r0 = (m1) r10.next();
        if (com.yy.hiyo.channel.base.e0.f(r0.c) == true) goto L5;
        boolean r5 = true;
        if (r0.b != com.yy.appbase.account.b.n()) goto L11;
        boolean r1 = true;
    L12:
        if (r1 == false) goto L14;
        GameMediaExtInfo r2 = this.c;
    L15:
        if (r2 == null) goto L5;
        if (r2.speaking() != 1) goto L5;
        if (r1 == false) goto L22;
        this.f = MediaConstant$AudioStatus.AUDIO_SILENT;
        if (MusicHelper.c() == 1) goto L28;
    L27:
        r5 = false;
    L28:
        r2.setState(GameMediaExtInfo.Companion.a(false, r5));
        com.yy.base.logger.m.l("GameMediaExtInfoHandler", r0.b + " close mic", new Object[0]);
        IGameWrapper r3 = this.b.n7();
        if (r3 == null) goto L5;
        r3.onMediaExtInfoChange(MediaExtInfo.Companion.a(r0.b, r2));
        goto L5
    L22:
        GameMediaExtInfo r4 = this.d.get(Long.valueOf(r0.b));
        if (r4 == null) goto L27;
        if (r4.bgm() != 1) goto L27;
    L14:
        r2 = this.d.get(Long.valueOf(r0.b));
        goto L15
    L11:
        r1 = false;
        goto L12
    L43:
        return;
    }

    @NotNull
    public final com.yy.hiyo.channel.base.service.j p() {
        return this.a;
    }

    public final void r() {
        com.yy.mediaservice.room.a r0 = this.a.D3().N8();
        if (r0 == null) goto L5;
        r0.c0(this.m);
    L5:
        u();
        this.a.T2().o2(this);
    }

    public final void u() {
        if (this.l == true) goto L5;
        com.yy.base.taskexecutor.u.q(new x(this));
    L5:
        this.l = true;
        this.j.start();
    }

    public final void w() {
        this.l = false;
        this.j.stop();
    }
}
