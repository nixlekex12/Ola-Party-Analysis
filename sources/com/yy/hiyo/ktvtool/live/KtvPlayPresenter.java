package com.yy.hiyo.ktvtool.live;

import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.t;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.hago.media.MediaEntity;
import com.yy.hiyo.channel.base.service.j;
import com.yy.hiyo.channel.cbase.module.ktv.base.i;
import com.yy.hiyo.channel.cbase.module.ktv.live.f;
import com.yy.hiyo.voice.base.mediav1.bean.StreamType;
import com.yy.mediaservice.PlaybackStatus;
import com.yy.mediaservice.PlayerErrorReason;
import com.yy.mediaservice.Status;
import com.yy.mediaservice.b0;
import com.yy.mediaservice.g;
import com.yy.mediaservice.w;
import com.yy.mediaservice.x0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class KtvPlayPresenter implements com.yy.hiyo.channel.cbase.module.ktv.live.e {
    private final long a;

    @NotNull
    private final j b;

    @NotNull
    private final a c;
    private f d;
    private boolean f;
    private boolean g;
    private final long h;

    @NotNull
    private final Runnable i;
    private boolean j;

    @Nullable
    private com.yy.hiyo.voice.base.mediav1.bean.c k;

    @NotNull
    private final kotlin.j l;

    @NotNull
    private final kotlin.j m;

    @NotNull
    private final c n;

    @NotNull
    private final b o;

    public static final class a implements com.yy.hiyo.channel.cbase.module.ktv.base.c {
        a() {
        }
    }

    public static final class b implements b0 {
        final /* synthetic */ KtvPlayPresenter a;

        b(KtvPlayPresenter r1) {
            this.a = r1;
        }

        public static /* synthetic */ void a(KtvPlayPresenter r0) {
            b(r0);
        }

        private static final void b(KtvPlayPresenter r1) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            KtvPlayPresenter.o(r1);
            f r2 = KtvPlayPresenter.l(r1);
            if (r2 != null) goto L5;
            Intrinsics.x("mIKtvPlayView");
            r2 = null;
        L5:
            r2.S1(false);
        }

        @Override // com.yy.mediaservice.b0
        public void Ie(@NotNull com.yy.hiyo.voice.base.mediav1.bean.c r4, @NotNull PlaybackStatus r5) {
            Intrinsics.checkNotNullParameter(r4, "stream");
            Intrinsics.checkNotNullParameter(r5, "status");
            m.l("KtvPlayPresenter", "onPlaybackStatusChanged  status:" + r5 + ", stream:" + r4, new Object[0]);
            if (r5 == PlaybackStatus.END) goto L5;
            return;
        L5:
            if (KtvPlayPresenter.m(this.a, Long.parseLong(r4.e())) == false) goto L8;
            return;
        L8:
            if (Intrinsics.c(r4, KtvPlayPresenter.k(this.a)) == true) goto L10;
            return;
        L10:
            KtvPlayPresenter.h(this.a);
        }

        @Override // com.yy.mediaservice.b0
        public void J3(@NotNull com.yy.hiyo.voice.base.mediav1.bean.c r3, int r4, int r5) {
            Intrinsics.checkNotNullParameter(r3, "stream");
            m.l("KtvPlayPresenter", "onVideoStart anchorId:" + r3.e() + " myuid:" + com.yy.appbase.account.b.n(), new Object[0]);
            if (KtvPlayPresenter.m(this.a, Long.parseLong(r3.e())) == false) goto L5;
            return;
        L5:
            final KtvPlayPresenter r6 = this.a;
            u.W(new e(r6));
        }

        @Override // com.yy.mediaservice.b0
        public void W2(@NotNull com.yy.hiyo.voice.base.mediav1.bean.c r1, int r2, int r3) {
            Intrinsics.checkNotNullParameter(r1, "stream");
        }

        @Override // com.yy.mediaservice.b0
        public void Xd(@Nullable String r1, @NotNull MediaEntity r2) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        }

        @Override // com.yy.mediaservice.b0
        public void fe(@NotNull com.yy.hiyo.voice.base.mediav1.bean.c r2) {
            Intrinsics.checkNotNullParameter(r2, "stream");
        }

        @Override // com.yy.mediaservice.b0
        public void l9(@NotNull com.yy.hiyo.voice.base.mediav1.bean.c r2, @NotNull PlayerErrorReason r3) {
            Intrinsics.checkNotNullParameter(r2, "stream");
            Intrinsics.checkNotNullParameter(r3, "reason");
        }
    }

    @SourceDebugExtension
    public static final class c implements x0 {
        final /* synthetic */ KtvPlayPresenter a;

        c(KtvPlayPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.mediaservice.x0
        public void a(@NotNull Status r2, @NotNull StreamType r3) {
            Intrinsics.checkNotNullParameter(r2, "status");
            Intrinsics.checkNotNullParameter(r3, "type");
        }

        @Override // com.yy.mediaservice.x0
        public void b(@NotNull List<? extends com.yy.hiyo.voice.base.mediav1.bean.c> r5, @NotNull StreamType r6) {
            Intrinsics.checkNotNullParameter(r5, "added");
            Intrinsics.checkNotNullParameter(r6, "type");
            m.l("KtvPlayPresenter", "onStreamAdded added:" + r5, new Object[0]);
            ArrayList r7 = new ArrayList();
            Iterator<T> r8 = r5.iterator();
        L4:
            if (r8.hasNext() == false) goto L8;
            Object r0 = r8.next();
            if ((!Intrinsics.c(((com.yy.hiyo.voice.base.mediav1.bean.c) r0).e(), String.valueOf(com.yy.appbase.account.b.n()))) == false) goto L4;
            r7.add(r0);
            goto L4
        L8:
            KtvPlayPresenter r9 = this.a;
            Iterator r10 = r7.iterator();
        L10:
            if (r10.hasNext() == false) goto L12;
            KtvPlayPresenter.p(r9, (com.yy.hiyo.voice.base.mediav1.bean.c) r10.next());
            goto L10
        }

        @Override // com.yy.mediaservice.x0
        public void c(@NotNull List<? extends com.yy.hiyo.voice.base.mediav1.bean.c> r2, @NotNull StreamType r3) {
            Intrinsics.checkNotNullParameter(r2, "removed");
            Intrinsics.checkNotNullParameter(r3, "type");
        }
    }

    public KtvPlayPresenter(long r3, @NotNull j r5) {
        Intrinsics.checkNotNullParameter(r5, "channel");
        this.a = r3;
        this.b = r5;
        this.c = new a();
        this.h = 200;
        this.i = new com.yy.hiyo.ktvtool.live.b(this);
        this.l = k.b(new KtvPlayPresenter$streamManager$2(this));
        this.m = k.b(new KtvPlayPresenter$streamPlayer$2(this));
        c r4 = new c(this);
        this.n = r4;
        b r6 = new b(this);
        this.o = r6;
        u().b(r4);
        v().a(r6);
        Iterator<T> r7 = u().a().iterator();
    L4:
        if (r7.hasNext() == false) goto L8;
        Object r8 = r7.next();
        if ((!Intrinsics.c(((com.yy.hiyo.voice.base.mediav1.bean.c) r8).e(), String.valueOf(com.yy.appbase.account.b.n()))) == false) goto L4;
    L9:
        com.yy.hiyo.voice.base.mediav1.bean.c r9 = (com.yy.hiyo.voice.base.mediav1.bean.c) r8;
        if (r9 == null) goto L16;
        E(r9);
        return;
    L16:
        return;
    L8:
        r8 = null;
        goto L9
    }

    private final boolean A() {
        boolean r0 = com.yy.hiyo.channel.cbase.utils.preference.a.b().getBoolean("FirstShowVideo", true);
        if (r0 == false) goto L5;
        com.yy.hiyo.channel.cbase.utils.preference.a.b().edit().putBoolean("FirstShowVideo", false).apply();
    L5:
        return r0;
    }

    private final boolean C(long r4) {
        if (com.yy.appbase.account.b.n() != r4) goto L5;
        return true;
    L5:
        return false;
    }

    private final void D() {
        if (A() == false) goto L9;
        f r0 = this.d;
        if (r0 != null) goto L7;
        Intrinsics.x("mIKtvPlayView");
        r0 = null;
    L7:
        r0.T2();
        return;
    }

    private final void E(final com.yy.hiyo.voice.base.mediav1.bean.c r4) {
        if (this.k != null) goto L6;
        this.k = r4;
        u.W(new com.yy.hiyo.ktvtool.live.c(this, r4));
        u.Y(this.i);
        u.W(this.i);
        this.g = true;
        this.b.R2().yf().putExt("ktv_open_video_uid", Long.valueOf(Long.parseLong(r4.e())));
        return;
    }

    private static final void G(KtvPlayPresenter r11, com.yy.hiyo.voice.base.mediav1.bean.c r12) {
        Intrinsics.checkNotNullParameter(r11, "this$0");
        Intrinsics.checkNotNullParameter(r12, "$streamInfo");
        com.yy.hiyo.channel.base.utils.c.c(r11.b.e()).a("VideoPlayer Pre WatchLive", new Object[0]);
        r11.f = true;
        if (r11.j == true) goto L12;
        g r3 = r11.v();
        f r2 = r11.d;
        f r9 = null;
        if (r2 != null) goto L7;
        Intrinsics.x("mIKtvPlayView");
        r2 = null;
    L7:
        View r4 = r2.getPlayView();
        Intrinsics.f(r4, "null cannot be cast to non-null type android.view.ViewGroup");
        w.a.a(r3, (ViewGroup) r4, r12, null, 4, null);
        f r13 = r11.d;
        if (r13 != null) goto L10;
        Intrinsics.x("mIKtvPlayView");
    L11:
        r9.S1(true);
        goto L12
    L10:
        r9 = r13;
    L12:
        com.yy.hiyo.channel.base.utils.c.c(r11.b.e()).a("VideoPlayer After WatchLive", new Object[0]);
    }

    private final void I() {
        m.l("KtvPlayPresenter", "unsubscribeStreamInfo  mVideoOpen:" + this.f, new Object[0]);
        if (this.f == false) goto L9;
        this.f = false;
        u().i(this.n);
        f r0 = this.d;
        if (r0 != null) goto L7;
        Intrinsics.x("mIKtvPlayView");
        r0 = null;
    L7:
        r0.I1(false);
        v().stop();
        this.g = false;
        return;
    }

    public static /* synthetic */ void e(KtvPlayPresenter r0) {
        y(r0);
    }

    public static /* synthetic */ void f(KtvPlayPresenter r0, com.yy.hiyo.voice.base.mediav1.bean.c r1) {
        G(r0, r1);
    }

    public static /* synthetic */ void g(KtvPlayPresenter r0) {
        z(r0);
    }

    public static final /* synthetic */ void h(KtvPlayPresenter r0) {
        r0.r();
    }

    public static final /* synthetic */ j i(KtvPlayPresenter r0) {
        return r0.b;
    }

    public static final /* synthetic */ com.yy.hiyo.voice.base.mediav1.bean.c k(KtvPlayPresenter r0) {
        return r0.k;
    }

    public static final /* synthetic */ f l(KtvPlayPresenter r0) {
        return r0.d;
    }

    public static final /* synthetic */ boolean m(KtvPlayPresenter r0, long r1) {
        return r0.C(r1);
    }

    public static final /* synthetic */ void o(KtvPlayPresenter r0) {
        r0.D();
    }

    public static final /* synthetic */ void p(KtvPlayPresenter r0, com.yy.hiyo.voice.base.mediav1.bean.c r1) {
        r0.E(r1);
    }

    private final void r() {
        m.l("KtvPlayPresenter", "handleVideoStop", new Object[0]);
        this.k = null;
        List<com.yy.hiyo.voice.base.mediav1.bean.c> r0 = u().a();
        v().stop();
        if (r0.isEmpty() == false) goto L5;
        w();
        return;
    L5:
        com.yy.hiyo.voice.base.mediav1.bean.c r1 = (com.yy.hiyo.voice.base.mediav1.bean.c) r.j0(r0);
        if (r1 == null) goto L10;
        E(r1);
        return;
    }

    private final com.yy.mediaservice.f u() {
        return (com.yy.mediaservice.f) this.l.getValue();
    }

    private final g v() {
        return (g) this.m.getValue();
    }

    private final void w() {
        this.g = false;
        u.W(new d(this));
        this.b.R2().yf().putExt("ktv_open_video_uid", 0L);
    }

    private static final void y(KtvPlayPresenter r4) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        f r0 = r4.d;
        f r1 = null;
        if (r0 != null) goto L5;
        Intrinsics.x("mIKtvPlayView");
        r0 = null;
    L5:
        r0.I1(false);
        f r5 = r4.d;
        if (r5 != null) goto L8;
        Intrinsics.x("mIKtvPlayView");
    L9:
        r1.Y(false, false);
        return;
    L8:
        r1 = r5;
        goto L9
    }

    private static final void z(KtvPlayPresenter r5) {
        Intrinsics.checkNotNullParameter(r5, "this$0");
        m.l("KtvPlayPresenter", "execute mDelayShowRunnable", new Object[0]);
        f r1 = r5.d;
        f r2 = null;
        if (r1 != null) goto L5;
        Intrinsics.x("mIKtvPlayView");
        r1 = null;
    L5:
        r1.I1(true);
        f r6 = r5.d;
        if (r6 != null) goto L8;
        Intrinsics.x("mIKtvPlayView");
    L9:
        r2.Y(true, false);
        return;
    L8:
        r2 = r6;
        goto L9
    }

    @Override // com.yy.hiyo.channel.cbase.module.ktv.base.j
    public /* synthetic */ void D3() {
        i.a(this);
    }

    @Override // com.yy.hiyo.channel.cbase.module.ktv.base.j
    public void D6() {
        u.Y(this.i);
    }

    @Override // com.yy.hiyo.channel.cbase.module.ktv.live.e
    public void Q2(@NotNull f r2) {
        Intrinsics.checkNotNullParameter(r2, "view");
        this.d = r2;
        if (r2 != null) goto L5;
        Intrinsics.x("mIKtvPlayView");
        r2 = null;
    L5:
        r2.setPresenter(this);
    }

    @Override // com.yy.hiyo.channel.cbase.module.ktv.live.e
    public void X8() {
        f r1 = null;
        if (this.f == false) goto L12;
        f r0 = this.d;
        if (r0 != null) goto L7;
        Intrinsics.x("mIKtvPlayView");
        r0 = null;
    L7:
        r0.I1(false);
        f r2 = this.d;
        if (r2 != null) goto L10;
        Intrinsics.x("mIKtvPlayView");
    L11:
        r1.Y(false, true);
        v().stop();
        this.f = false;
        return;
    L10:
        r1 = r2;
        goto L11
    L12:
        com.yy.hiyo.voice.base.mediav1.bean.c r7 = (com.yy.hiyo.voice.base.mediav1.bean.c) r.j0(u().a());
        if (r7 == null) goto L22;
        this.f = true;
        u.Y(this.i);
        u.W(this.i);
        com.yy.hiyo.channel.base.utils.c.c(this.b.e()).a("VideoPlayer Pre WatchLive", new Object[0]);
        g r5 = v();
        f r3 = this.d;
        if (r3 != null) goto L17;
        Intrinsics.x("mIKtvPlayView");
        r3 = null;
    L17:
        View r4 = r3.getPlayView();
        Intrinsics.f(r4, "null cannot be cast to non-null type android.view.ViewGroup");
        w.a.a(r5, (ViewGroup) r4, r7, null, 4, null);
        com.yy.hiyo.channel.base.utils.c.c(this.b.e()).a("VideoPlayer After WatchLive", new Object[0]);
        f r6 = this.d;
        if (r6 != null) goto L20;
        Intrinsics.x("mIKtvPlayView");
    L21:
        r1.Y(true, true);
        return;
    L20:
        r1 = r6;
        goto L21
    L22:
        ToastUtils.l(com.yy.base.g.b, R.string.voice_room_no_video);
    }

    @Override // com.yy.hiyo.channel.cbase.module.ktv.live.b
    public boolean a() {
        if (this.f == true) goto L5;
    L7:
        return false;
    L5:
        if ((!u().a().isEmpty()) == false) goto L7;
        return true;
    }

    @Override // com.yy.hiyo.channel.cbase.module.ktv.live.g
    public void d() {
        I();
    }

    @Override // com.yy.hiyo.channel.cbase.module.ktv.live.b
    public void destroy() {
        m.l("KtvPlayPresenter", "destroy", new Object[0]);
        d();
        u.Y(this.i);
        f r0 = this.d;
        if (r0 != null) goto L5;
        Intrinsics.x("mIKtvPlayView");
        r0 = null;
    L5:
        r0.q();
        this.k = null;
        this.j = true;
        u().i(this.n);
    }

    @Override // com.yy.hiyo.mvp.base.callback.a
    @NotNull
    public LiveData<Boolean> isDestroyData() {
        t r0 = new t();
        r0.q(Boolean.TRUE);
        return r0;
    }

    @Override // com.yy.appbase.basecontract.a
    public void start() {
        u().b(this.n);
        this.f = true;
    }
}
