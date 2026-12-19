package com.yy.hiyo.channel.plugins.radio.video.live;

import android.view.Window;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.unifyconfig.config.q9;
import com.yy.base.utils.s1;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.NotifyDataDefine;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.bean.u0;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.cbase.context.ChannelPageContext;
import com.yy.hiyo.channel.plugins.radio.RadioPage;
import com.yy.hiyo.channel.plugins.radio.video.RadioAudienceJankPresenter;
import com.yy.hiyo.channel.v2;
import com.yy.hiyo.voice.base.mediav1.bean.From;
import com.yy.hiyo.voice.base.mediav1.bean.StreamSubType;
import com.yy.hiyo.voice.base.mediav1.bean.StreamType;
import com.yy.mediaservice.PlayerStatus;
import com.yy.mediaservice.Status;
import com.yy.mediaservice.b0;
import com.yy.mediaservice.m0;
import com.yy.mediaservice.x0;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.edge.Notify;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class StreamAudiencePresenter extends BaseChannelPresenter<com.yy.hiyo.channel.plugins.voiceroom.b, ChannelPageContext<com.yy.hiyo.channel.plugins.voiceroom.b>> implements com.yy.framework.core.t, com.yy.hiyo.channel.base.service.plugin.a.b {

    @NotNull
    public static final a C = null;

    @NotNull
    private final Runnable A;

    @NotNull
    private final com.yy.hiyo.channel.base.service.y.g B;
    private VideoStreamManager h;
    private z i;
    private volatile boolean j;

    @NotNull
    private String k;

    @NotNull
    private final kotlin.j l;
    private boolean m;
    private int n;
    private long o;
    private boolean p;

    @NotNull
    private a0 q;
    private boolean r;
    private boolean s;
    private boolean t;

    @NotNull
    private com.yy.appbase.util.m u;

    @NotNull
    private final Runnable v;

    @NotNull
    private final Runnable w;

    @NotNull
    private final b x;

    @NotNull
    private final d y;

    @NotNull
    private final StreamAudiencePresenter$playerListener$1 z;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @SourceDebugExtension
    public static final class b implements com.yy.hiyo.channel.base.callback.forwardjoinnotify.a {
        final /* synthetic */ StreamAudiencePresenter a;

        b(StreamAudiencePresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.callback.forwardjoinnotify.a
        public void u(@NotNull Object r5) {
            Intrinsics.checkNotNullParameter(r5, "notify");
            if ((r5 instanceof Notify) == false) goto L12;
            Notify r6 = (Notify) r5;
            Map<Long, Boolean> r0 = r6.screen_capture_limit.limit_infos;
            Intrinsics.checkNotNullExpressionValue(r0, "notify.screen_capture_limit.limit_infos");
            if ((!r0.isEmpty()) == false) goto L18;
            Map<Long, Boolean> r7 = r6.screen_capture_limit.limit_infos;
            Intrinsics.checkNotNullExpressionValue(r7, "notify.screen_capture_limit.limit_infos");
            StreamAudiencePresenter r1 = this.a;
            Iterator<Map.Entry<Long, Boolean>> r8 = r7.entrySet().iterator();
        L8:
            if (r8.hasNext() == false) goto L19;
            Map.Entry<Long, Boolean> r2 = r8.next();
            if (Intrinsics.c(String.valueOf(r2.getKey()), r1.Of()) == false) goto L8;
            Boolean r3 = r2.getValue();
            Intrinsics.checkNotNullExpressionValue(r3, "it.value");
            StreamAudiencePresenter.If(r1, r3.booleanValue());
            StreamAudiencePresenter.Df(r1);
            goto L8
        L19:
            return;
        L18:
            return;
        }
    }

    public static final class c implements com.yy.appbase.callback.b<Map<Long, ? extends Boolean>> {
        final /* synthetic */ StreamAudiencePresenter a;
        final /* synthetic */ long b;

        c(StreamAudiencePresenter r1, long r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(Map<Long, ? extends Boolean> r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            StreamAudiencePresenter.If(this.a, false);
            Object r4 = kotlin.collections.j.H(r3);
            if ((r4 instanceof Boolean) == false) goto L5;
            StreamAudiencePresenter.Hf(this.a, ((Boolean) r4).booleanValue());
        L5:
            StreamAudiencePresenter.Df(this.a);
        }

        public void a(@Nullable Map<Long, Boolean> r4, @NotNull Object... r5) {
            Intrinsics.checkNotNullParameter(r5, "ext");
            StreamAudiencePresenter r0 = this.a;
            if (r4 == null) goto L7;
            Boolean r6 = r4.get(Long.valueOf(this.b));
            if (r6 == null) goto L7;
            boolean r7 = r6.booleanValue();
        L8:
            StreamAudiencePresenter.If(r0, r7);
            Object r8 = kotlin.collections.j.H(r5);
            if ((r8 instanceof Boolean) == false) goto L11;
            StreamAudiencePresenter.Hf(this.a, ((Boolean) r8).booleanValue());
        L11:
            StreamAudiencePresenter.Df(this.a);
            return;
        L7:
            r7 = false;
            goto L8
        }
    }

    public static final class d implements x0 {
        final /* synthetic */ StreamAudiencePresenter a;

        d(StreamAudiencePresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.mediaservice.x0
        public void a(@NotNull Status r7, @NotNull StreamType r8) {
            Intrinsics.checkNotNullParameter(r7, "status");
            Intrinsics.checkNotNullParameter(r8, "type");
            com.yy.base.logger.m.l("StreamAudiencePresenter", "onStreamManagerStatusChange " + r7 + ' ' + r8, new Object[0]);
            if (r8 == StreamType.STREAM_TYPE_CDN) goto L5;
            return;
        L5:
            if (r7 != Status.STATUS_END) goto L10;
            long r9 = q9.b.b();
            if (r9 <= 0) goto L9;
            com.yy.base.logger.m.l("StreamAudiencePresenter", "delay handleCdnEnd " + r9, new Object[0]);
            com.yy.base.taskexecutor.u.X(StreamAudiencePresenter.vf(this.a), r9);
            return;
        L9:
            StreamAudiencePresenter.Bf(this.a);
            return;
        L10:
            com.yy.base.taskexecutor.u.Y(StreamAudiencePresenter.vf(this.a));
        }

        @Override // com.yy.mediaservice.x0
        public void b(@NotNull List<? extends com.yy.hiyo.voice.base.mediav1.bean.c> r3, @NotNull StreamType r4) {
            Intrinsics.checkNotNullParameter(r3, "added");
            Intrinsics.checkNotNullParameter(r4, "type");
            com.yy.base.logger.m.l("StreamAudiencePresenter", "onStreamAdded " + r3 + ", playWhenReady: " + StreamAudiencePresenter.xf(this.a) + ", curAnchorUid: " + this.a.Of(), new Object[0]);
            com.yy.hiyo.channel.base.utils.c.c(this.a.getChannel().e()).a("VideoPlayer Stream Ready", new Object[0]);
            if (StreamAudiencePresenter.xf(this.a) == false) goto L6;
            StreamAudiencePresenter.Jf(this.a);
            return;
        }

        @Override // com.yy.mediaservice.x0
        public void c(@NotNull List<? extends com.yy.hiyo.voice.base.mediav1.bean.c> r2, @NotNull StreamType r3) {
            Intrinsics.checkNotNullParameter(r2, "removed");
            Intrinsics.checkNotNullParameter(r3, "type");
            com.yy.base.logger.m.l("StreamAudiencePresenter", "onStreamRemoved " + r2, new Object[0]);
        }
    }

    public static final class e implements com.yy.appbase.callback.b<Map<Long, ? extends Boolean>> {
        final /* synthetic */ StreamAudiencePresenter a;
        final /* synthetic */ long b;

        e(StreamAudiencePresenter r1, long r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(Map<Long, ? extends Boolean> r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            StreamAudiencePresenter.Ff(this.a, false);
            StreamAudiencePresenter.Df(this.a);
        }

        public void a(@Nullable Map<Long, Boolean> r3, @NotNull Object... r4) {
            Intrinsics.checkNotNullParameter(r4, "ext");
            StreamAudiencePresenter r5 = this.a;
            if (r3 == null) goto L7;
            Boolean r6 = r3.get(Long.valueOf(this.b));
            if (r6 == null) goto L7;
            boolean r7 = r6.booleanValue();
        L8:
            StreamAudiencePresenter.Ff(r5, r7);
            StreamAudiencePresenter.Df(this.a);
            return;
        L7:
            r7 = false;
            goto L8
        }
    }

    static {
        C = new a(null);
    }

    public StreamAudiencePresenter() {
        this.k = "";
        this.l = kotlin.k.b(StreamAudiencePresenter$listeners$2.INSTANCE);
        this.n = com.yy.hiyo.channel.cbase.module.radio.config.d.a.a(false);
        this.o = com.yy.hiyo.voice.base.channelvoice.c.a.b().getLong("audience_last_watch_live_time", 0);
        this.q = new a0(null, null, 3, null);
        this.u = new com.yy.appbase.util.m();
        this.v = new t(this);
        this.w = new u(this);
        this.x = new b(this);
        this.y = new d(this);
        this.z = new StreamAudiencePresenter$playerListener$1(this);
        this.A = new v(this);
        this.B = new w(this);
    }

    public static final /* synthetic */ a0 Af(StreamAudiencePresenter r0) {
        return r0.q;
    }

    public static final /* synthetic */ void Bf(StreamAudiencePresenter r0) {
        r0.Vf();
    }

    public static final /* synthetic */ void Cf(StreamAudiencePresenter r0, com.yy.hiyo.voice.base.mediav1.bean.c r1, int r2, int r3) {
        r0.Wf(r1, r2, r3);
    }

    public static final /* synthetic */ void Df(StreamAudiencePresenter r0) {
        r0.ag();
    }

    public static final /* synthetic */ void Ef(StreamAudiencePresenter r0, boolean r1) {
        r0.m = r1;
    }

    public static final /* synthetic */ void Ff(StreamAudiencePresenter r0, boolean r1) {
        r0.t = r1;
    }

    public static final /* synthetic */ void Gf(StreamAudiencePresenter r0, boolean r1) {
        r0.j = r1;
    }

    public static final /* synthetic */ void Hf(StreamAudiencePresenter r0, boolean r1) {
        r0.s = r1;
    }

    public static final /* synthetic */ void If(StreamAudiencePresenter r0, boolean r1) {
        r0.r = r1;
    }

    public static final /* synthetic */ void Jf(StreamAudiencePresenter r0) {
        r0.ng();
    }

    private final boolean Mf() {
        return getChannel().t().baseInfo.isLock();
    }

    private final CopyOnWriteArraySet<b0> Pf() {
        return (CopyOnWriteArraySet) this.l.getValue();
    }

    private final void Vf() {
        boolean r1 = false;
        com.yy.base.logger.m.l("StreamAudiencePresenter", "handleCdnEnd curAnchorUid: " + this.k, new Object[0]);
        a0.b(this.q, false, null, 2, null);
        if (this.k.length() <= 0) goto L5;
        r1 = true;
    L5:
        if (r1 == false) goto L8;
        ng();
        return;
    }

    private final void Wf(final com.yy.hiyo.voice.base.mediav1.bean.c r4, final int r5, final int r6) {
        com.yy.hiyo.channel.base.utils.c.c(getChannel().e()).a("VideoPlayer Video PreStart", new Object[0]);
        com.yy.base.taskexecutor.u.W(new q(this, r4, r5, r6));
        com.yy.base.taskexecutor.u.q(new r(this, r4));
    }

    private static final void Xf(StreamAudiencePresenter r6, com.yy.hiyo.voice.base.mediav1.bean.c r7, int r8, int r9) {
        Intrinsics.checkNotNullParameter(r6, "this$0");
        Intrinsics.checkNotNullParameter(r7, "$stream");
        final String r0 = r6.getChannel().e();
        com.yy.hiyo.channel.base.utils.c.c(r0).a("VideoPlayer Video Started", new Object[0]);
        RadioPage r1 = r6.Sf();
        if (r1 == null) goto L5;
        r1.O0(false);
    L5:
        EnterParam r2 = r6.getChannel().v();
        if (r2 == null) goto L8;
        r2.mChannelTimingStat.d(r7.c());
        r2.mChannelTimingStat.g(r6.getChannel().R2().yf().mode, r6.getChannel().R2().yf().getPluginId(), true, r6.getChannel().v().entry);
    L8:
        com.yy.base.taskexecutor.u.X(new x(r0), 1000);
        Iterator<T> r10 = r6.Pf().iterator();
    L10:
        if (r10.hasNext() == false) goto L12;
        ((b0) r10.next()).J3(r7, r8, r9);
        goto L10
    }

    private static final void Yf(String r2) {
        com.yy.hiyo.channel.base.utils.c.c(r2).c("End By VideoPlayer Video Start 3秒后", new Object[0]);
    }

    private static final void Zf(StreamAudiencePresenter r4, com.yy.hiyo.voice.base.mediav1.bean.c r5) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        Intrinsics.checkNotNullParameter(r5, "$stream");
        if (r4.p == true) goto L9;
        com.yy.hiyo.channel.cbase.channelhiido.f r0 = com.yy.hiyo.channel.cbase.channelhiido.f.a;
        if (u0.i(r4.n) == false) goto L7;
        int r1 = 1;
    L8:
        r0.o(r1);
        r4.p = true;
        goto L9
    L7:
        r1 = 2;
    L9:
        String r2 = com.yy.hiyo.channel.cbase.module.common.d.a.b(r4.n);
        String r3 = "src";
        if (r5.d() != StreamType.STREAM_TYPE_CDN) goto L20;
        r3 = r5.a();
        VideoStreamManager r6 = r4.h;
        if (r6 != null) goto L14;
        Intrinsics.x("streamManager");
        r6 = null;
    L14:
        Iterator<T> r7 = r6.i(r5.e(), r5.d()).iterator();
        String r8 = "sd";
    L16:
        if (r7.hasNext() == false) goto L21;
        if (Intrinsics.c(((com.yy.hiyo.voice.base.mediav1.bean.c) r7.next()).a(), "hd") == false) goto L16;
        r8 = "hd";
    L21:
        com.yy.hiyo.channel.cbase.channelhiido.f.a.R0(r2, r3, r8);
        return;
    L20:
        r8 = "src";
        goto L21
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void ag() {
        Object r0 = com.yy.framework.core.v.r().i(com.yy.hiyo.channel.b.t);
        Intrinsics.f(r0, "null cannot be cast to non-null type kotlin.Boolean");
        boolean r1 = ((Boolean) r0).booleanValue();
        Window r2 = ((ChannelPageContext) getMvpContext()).getContext().getWindow();
        if (r1 == false) goto L6;
        if (r2 == null) goto L27;
    L5:
        com.yy.appbase.screenshot.d.a.e(r2, false);
        return;
    L27:
        return;
    L6:
        if (r2 == null) goto L29;
        com.yy.base.logger.m.l("StreamAudiencePresenter", "setSecureScreen isSecureWhite:" + this.s + " secureScreen:" + this.r + " owner:" + getChannel().t3().S1(), new Object[0]);
        if (this.s == false) goto L12;
        com.yy.appbase.screenshot.d.a.e(r2, false);
        return;
    L12:
        if (this.r == false) goto L16;
        com.yy.appbase.screenshot.d.a.e(r2, true);
        return;
    L16:
        if (this.t == false) goto L20;
        com.yy.appbase.screenshot.d.a.e(r2, true);
        return;
    L20:
        if (getChannel().t3().S1() == false) goto L24;
        com.yy.appbase.screenshot.d.a.e(r2, false);
        return;
    L24:
        if (Mf() == false) goto L5;
        com.yy.base.logger.m.l("StreamAudiencePresenter", "setSecureScreen lock", new Object[0]);
        com.yy.appbase.screenshot.d.a.e(r2, true);
        return;
    }

    private static final void cg(StreamAudiencePresenter r3, NotifyDataDefine.SetJoinMode r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        com.yy.base.logger.m.l("StreamAudiencePresenter", "joinMode update:" + r4.joinmode, new Object[0]);
        int r5 = r4.joinmode;
        r3.ag();
    }

    private static final void dg(StreamAudiencePresenter r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.Vf();
    }

    private static final void eg(StreamAudiencePresenter r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (CommonExtensionsKt.k(r1.k) == false) goto L8;
        RadioPage r0 = r1.Sf();
        if (r0 == null) goto L9;
        r1.u.a(r0.a0());
        return;
    L9:
        return;
    }

    private static final void fg(StreamAudiencePresenter r4) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        com.yy.base.logger.m.l("StreamAudiencePresenter", "timeoutTask run!", new Object[0]);
        a0.b(r4.q, false, null, 2, null);
        if (r4.j == false) goto L6;
        r4.ng();
        return;
    }

    public static /* synthetic */ void jf(StreamAudiencePresenter r0) {
        dg(r0);
    }

    public static /* synthetic */ void kf(StreamAudiencePresenter r0) {
        eg(r0);
    }

    public static /* synthetic */ void lf(StreamAudiencePresenter r0) {
        fg(r0);
    }

    public static /* synthetic */ void mf(StreamAudiencePresenter r0, com.yy.hiyo.voice.base.mediav1.bean.c r1, int r2, int r3) {
        Xf(r0, r1, r2, r3);
    }

    private static final void mg(long r2) {
        com.yy.hiyo.voice.base.channelvoice.c.a.b().edit().putLong("audience_last_watch_live_time", r2).apply();
    }

    public static /* synthetic */ void nf(long r0) {
        mg(r0);
    }

    private final void ng() {
        com.yy.base.logger.m.l("StreamAudiencePresenter", "startWatchInner curAnchorUid: " + this.k, new Object[0]);
        RadioPage r0 = Sf();
        if (r0 != null) goto L6;
        com.yy.base.logger.m.d("StreamAudiencePresenter", "startWatchInner page is null", new Object[0]);
        return;
    L6:
        VideoStreamManager r2 = this.h;
        if (r2 != null) goto L9;
        Intrinsics.x("streamManager");
        r2 = null;
    L9:
        com.yy.hiyo.voice.base.mediav1.bean.c r10 = r2.g(this.k, this.q.f(), this.q.e(), com.yy.hiyo.channel.cbase.module.common.d.a.b(this.n));
        com.yy.base.logger.m.l("StreamAudiencePresenter", "startWatchInner stream[" + r10 + ']', new Object[0]);
        if (r10 != null) goto L13;
        this.j = true;
        return;
    L13:
        com.yy.base.taskexecutor.u.Y(this.w);
        com.yy.base.taskexecutor.u.Y(this.A);
        getChannel().R2().yf().putExt("radio_open_video_uid", Long.valueOf(Long.parseLong(r10.e())));
        this.j = false;
        com.yy.base.taskexecutor.u.X(this.v, 1500);
        z r1 = this.i;
        if (r1 != null) goto L16;
        Intrinsics.x("streamPlayer");
        z r9 = null;
    L17:
        z.j(r9, r10, r0.s0(), null, 4, null);
        if (Long.parseLong(this.k) != ((com.yy.hiyo.channel.plugins.radio.cloudgame.service.a) getChannel().c3(com.yy.hiyo.channel.plugins.radio.cloudgame.service.a.class)).Zh().getStreamInfo().a()) goto L23;
        com.yy.mediaservice.room.a r3 = getChannel().D3().N8();
        if (r3 == null) goto L24;
        r3.E(Long.parseLong(this.k), true);
        return;
    L24:
        return;
    L23:
        return;
    L16:
        r9 = r1;
        goto L17
    }

    public static /* synthetic */ void pf(String r0) {
        Yf(r0);
    }

    public static /* synthetic */ void pg(StreamAudiencePresenter r0, boolean r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L5;
        r1 = false;
    L5:
        r0.og(r1);
    }

    public static /* synthetic */ void qf(StreamAudiencePresenter r0, com.yy.hiyo.voice.base.mediav1.bean.c r1) {
        Zf(r0, r1);
    }

    public static /* synthetic */ void rf(StreamAudiencePresenter r0, NotifyDataDefine.SetJoinMode r1) {
        cg(r0, r1);
    }

    public static final /* synthetic */ boolean sf(StreamAudiencePresenter r0) {
        return r0.m;
    }

    public static final /* synthetic */ int tf(StreamAudiencePresenter r0) {
        return r0.n;
    }

    public static final /* synthetic */ CopyOnWriteArraySet uf(StreamAudiencePresenter r0) {
        return r0.Pf();
    }

    public static final /* synthetic */ Runnable vf(StreamAudiencePresenter r0) {
        return r0.w;
    }

    public static final /* synthetic */ Runnable wf(StreamAudiencePresenter r0) {
        return r0.A;
    }

    public static final /* synthetic */ boolean xf(StreamAudiencePresenter r0) {
        return r0.j;
    }

    public static final /* synthetic */ VideoStreamManager yf(StreamAudiencePresenter r0) {
        return r0.h;
    }

    public static final /* synthetic */ z zf(StreamAudiencePresenter r0) {
        return r0.i;
    }

    @Override // com.yy.hiyo.channel.base.service.plugin.a.b
    public /* synthetic */ void JI(boolean r1, ChannelDetailInfo r2, com.yy.hiyo.channel.base.bean.x r3) {
        com.yy.hiyo.channel.base.service.plugin.b.a(this, r1, r2, r3);
    }

    public final void Kf(@NotNull b0 r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        Pf().add(r2);
    }

    public final void Lf(int r11) {
        this.n = r11;
        String r12 = com.yy.hiyo.channel.cbase.module.common.d.a.b(r11);
        com.yy.base.logger.m.l("StreamAudiencePresenter", "changeCodeRate " + r12, new Object[0]);
        z r0 = this.i;
        z r2 = null;
        if (r0 != null) goto L5;
        Intrinsics.x("streamPlayer");
        r0 = null;
    L5:
        com.yy.hiyo.voice.base.mediav1.bean.c r1 = r0.f();
        if (r1 == null) goto L8;
        StreamType r3 = r1.d();
    L10:
        if (r3 != StreamType.STREAM_TYPE_CDN) goto L25;
        VideoStreamManager r4 = this.h;
        if (r4 != null) goto L14;
        Intrinsics.x("streamManager");
        r4 = null;
    L14:
        com.yy.hiyo.voice.base.mediav1.bean.c r13 = r4.g(this.k, r1.c(), com.yy.hiyo.voice.base.mediav1.protocal.a.a(), r12);
        if (r13 == null) goto L25;
        if (Intrinsics.c(r13, r1) == true) goto L25;
        com.yy.framework.core.z.i().l(com.yy.framework.core.y.a(com.yy.hiyo.channel.cbase.module.radio.c.h));
        this.m = true;
        com.yy.base.taskexecutor.u.Y(this.A);
        com.yy.base.taskexecutor.u.Y(this.w);
        RadioPage r5 = Sf();
        if (r5 == null) goto L27;
        z r6 = this.i;
        if (r6 != null) goto L23;
        Intrinsics.x("streamPlayer");
    L24:
        r2.i(r13, r5.s0(), new m0(false, From.CHANGE_CODE_RATE, 0, null, 12, null));
        return;
    L23:
        r2 = r6;
        goto L24
    L27:
        return;
    L25:
        com.yy.hiyo.channel.plugins.radio.w.a.c(this.n);
        return;
    L8:
        r3 = null;
        goto L10
    }

    public final int Nf() {
        return this.n;
    }

    @NotNull
    public final String Of() {
        return this.k;
    }

    @NotNull
    public final PlayerStatus Qf() {
        z r0 = this.i;
        if (r0 != null) goto L6;
        Intrinsics.x("streamPlayer");
        r0 = null;
    L6:
        return r0.e();
    }

    @Nullable
    public final com.yy.hiyo.voice.base.mediav1.bean.c Rf() {
        z r0 = this.i;
        if (r0 != null) goto L6;
        Intrinsics.x("streamPlayer");
        r0 = null;
    L6:
        return r0.f();
    }

    @Nullable
    protected final RadioPage Sf() {
        com.yy.hiyo.channel.cbase.c r0 = bf();
        if ((r0 instanceof RadioPage) == true) goto L7;
        return null;
    L7:
        return (RadioPage) r0;
    }

    public final int Tf() {
        z r0 = this.i;
        if (r0 != null) goto L6;
        Intrinsics.x("streamPlayer");
        r0 = null;
    L6:
        return r0.g();
    }

    public final int Uf() {
        z r0 = this.i;
        if (r0 != null) goto L6;
        Intrinsics.x("streamPlayer");
        r0 = null;
    L6:
        return r0.h();
    }

    public final boolean bg() {
        if (Uf() <= Tf()) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.yy.hiyo.channel.base.service.plugin.a.b
    public /* synthetic */ void fh(String r1, ChannelPluginData r2) {
        com.yy.hiyo.channel.base.service.plugin.b.b(this, r1, r2);
    }

    public void gg(@NotNull ChannelPageContext<com.yy.hiyo.channel.plugins.voiceroom.b> r5) {
        Intrinsics.checkNotNullParameter(r5, "mvpContext");
        super.mo751if(r5);
        getChannel().R2().Y2(this);
        VideoStreamManager r6 = new VideoStreamManager(getChannel());
        this.h = r6;
        r6.j(this.y);
        VideoStreamManager r7 = this.h;
        z r0 = null;
        if (r7 != null) goto L5;
        Intrinsics.x("streamManager");
        r7 = null;
    L5:
        r7.k();
        z r8 = new z(getChannel());
        this.i = r8;
        if (r8.e() != PlayerStatus.PLAYED) goto L19;
        z r9 = this.i;
        if (r9 != null) goto L10;
        Intrinsics.x("streamPlayer");
        r9 = null;
    L10:
        com.yy.hiyo.voice.base.mediav1.bean.c r10 = r9.f();
        if (r10 == null) goto L19;
        z r1 = this.i;
        if (r1 != null) goto L15;
        Intrinsics.x("streamPlayer");
        r1 = null;
    L15:
        int r2 = r1.h();
        z r3 = this.i;
        if (r3 != null) goto L18;
        Intrinsics.x("streamPlayer");
        r3 = null;
    L18:
        Wf(r10, r2, r3.g());
    L19:
        z r11 = this.i;
        if (r11 != null) goto L22;
        Intrinsics.x("streamPlayer");
    L23:
        r0.b(this.z);
        com.yy.framework.core.z.i().p(v2.c, this);
        getChannel().N2().D(this.x);
        return;
    L22:
        r0 = r11;
        goto L23
    }

    public final void hg(@NotNull b0 r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        Pf().remove(r2);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public /* bridge */ /* synthetic */ void mo751if(com.yy.hiyo.channel.cbase.context.c r1) {
        gg((ChannelPageContext) r1);
    }

    public final void ig(long r23) {
        com.yy.base.logger.m.l("StreamAudiencePresenter", "startCdnWatchWithNewUid uid: " + r23 + ", curAnchorUid: " + this.k + ", isVideoMode: " + getChannel().R2().yf().isVideoMode() + ", curType: " + this.q.f() + ", playWhenReady: " + this.j, new Object[0]);
        if (Intrinsics.c(String.valueOf(r23), this.k) == true) goto L5;
    L7:
        VideoStreamManager r1 = this.h;
        if (r1 != null) goto L10;
        Intrinsics.x("streamManager");
        VideoStreamManager r8 = null;
    L11:
        com.yy.base.logger.m.l("StreamAudiencePresenter", "startCdnWatchWithNewUid curManagerStreamInfo: " + VideoStreamManager.h(r8, this.k, this.q.f(), null, null, 12, null), new Object[0]);
        z r2 = this.i;
        if (r2 != null) goto L14;
        Intrinsics.x("streamPlayer");
        r2 = null;
    L14:
        com.yy.hiyo.voice.base.mediav1.bean.c r3 = r2.f();
        StringBuilder r9 = new StringBuilder();
        r9.append("startCdnWatchWithNewUid current streamPlayer: ");
        r9.append(r3);
        r9.append(", playerStatus: ");
        z r4 = this.i;
        if (r4 != null) goto L17;
        Intrinsics.x("streamPlayer");
        r4 = null;
    L17:
        r9.append(r4.e());
        r9.append(", playBackStatus: ");
        z r5 = this.i;
        if (r5 != null) goto L20;
        Intrinsics.x("streamPlayer");
        r5 = null;
    L20:
        r9.append(r5.d());
        com.yy.base.logger.m.l("StreamAudiencePresenter", r9.toString(), new Object[0]);
        z r6 = this.i;
        if (r6 != null) goto L23;
        Intrinsics.x("streamPlayer");
        r6 = null;
    L23:
        r6.l();
        this.q.c();
        if (kotlin.text.h.C(this.k) == false) goto L26;
        return;
    L26:
        this.k = String.valueOf(r23);
        VideoStreamManager r7 = this.h;
        if (r7 != null) goto L29;
        Intrinsics.x("streamManager");
        VideoStreamManager r10 = null;
    L30:
        com.yy.hiyo.voice.base.mediav1.bean.c r11 = VideoStreamManager.h(r10, this.k, this.q.f(), null, null, 12, null);
        if (r11 != null) goto L34;
        this.j = true;
        com.yy.base.logger.m.l("StreamAudiencePresenter", "startCdnWatchWithNewUid didn't find cdn stream for " + this.k, new Object[0]);
        return;
    L34:
        com.yy.base.logger.m.l("StreamAudiencePresenter", "startCdnWatchWithNewUid start cdn stream[" + r11 + ']', new Object[0]);
        com.yy.base.taskexecutor.u.Y(this.A);
        this.j = false;
        RadioPage r12 = Sf();
        if (r12 == null) goto L42;
        z r13 = this.i;
        if (r13 != null) goto L39;
        Intrinsics.x("streamPlayer");
        z r16 = null;
    L40:
        z.j(r16, r11, r12.s0(), null, 4, null);
        return;
    L39:
        r16 = r13;
        goto L40
    L42:
        return;
    L29:
        r10 = r7;
        goto L30
    L10:
        r8 = r1;
        goto L11
    L5:
        if (this.q.f() != StreamSubType.STREAM_SUBTYPE_CDN_FLV) goto L7;
    }

    public final void jg() {
        if (getChannel().R2().yf().isVideoMode() == true) goto L5;
        com.yy.base.logger.m.w("StreamAudiencePresenter", "it's not video mode, can't watch rtc stream", new Object[0]);
    L5:
        this.q.d();
        VideoStreamManager r1 = this.h;
        Unit r4 = null;
        if (r1 != null) goto L8;
        Intrinsics.x("streamManager");
        VideoStreamManager r5 = null;
    L9:
        com.yy.hiyo.voice.base.mediav1.bean.c r13 = VideoStreamManager.h(r5, this.k, this.q.f(), null, null, 12, null);
        if (r13 == null) goto L32;
        com.yy.base.logger.m.l("StreamAudiencePresenter", "startRtcWatch curAnchorUid[" + this.k + "], stream[" + r13 + ']', new Object[0]);
        z r2 = this.i;
        if (r2 != null) goto L14;
        Intrinsics.x("streamPlayer");
        r2 = null;
    L14:
        com.yy.hiyo.voice.base.mediav1.bean.c r3 = r2.f();
        if (r3 == null) goto L17;
        StreamType r6 = r3.d();
    L19:
        if (r6 != StreamType.STREAM_TYPE_CDN) goto L30;
        z r7 = this.i;
        if (r7 != null) goto L23;
        Intrinsics.x("streamPlayer");
        r7 = null;
    L23:
        r7.l();
        com.yy.base.taskexecutor.u.Y(this.A);
        this.j = false;
        RadioPage r8 = Sf();
        if (r8 == null) goto L32;
        z r9 = this.i;
        if (r9 != null) goto L28;
        Intrinsics.x("streamPlayer");
        z r12 = null;
    L29:
        z.j(r12, r13, r8.s0(), null, 4, null);
        r4 = Unit.a;
        goto L32
    L28:
        r12 = r9;
        goto L29
    L30:
        com.yy.base.logger.m.l("StreamAudiencePresenter", "already played rtc!", new Object[0]);
        return;
    L17:
        r6 = null;
    L32:
        if (r4 != null) goto L35;
        com.yy.base.logger.m.l("StreamAudiencePresenter", "startRtcWatch didn't find rtc stream for " + this.k, new Object[0]);
        return;
    L35:
        return;
    L8:
        r5 = r1;
        goto L9
    }

    public final void kg(long r23) {
        com.yy.base.logger.m.l("StreamAudiencePresenter", "startRtcWatchWithNewUid uid: " + r23 + ", curAnchorUid: " + this.k + ", isVideoMode: " + getChannel().R2().yf().isVideoMode() + ", curType: " + this.q.f() + ", playWhenReady: " + this.j, new Object[0]);
        if (Intrinsics.c(String.valueOf(r23), this.k) == true) goto L5;
    L7:
        VideoStreamManager r3 = this.h;
        if (r3 != null) goto L10;
        Intrinsics.x("streamManager");
        VideoStreamManager r8 = null;
    L11:
        com.yy.base.logger.m.l("StreamAudiencePresenter", "startRtcWatchWithNewUid curManagerStreamInfo: " + VideoStreamManager.h(r8, this.k, this.q.f(), null, null, 12, null), new Object[0]);
        z r4 = this.i;
        if (r4 != null) goto L14;
        Intrinsics.x("streamPlayer");
        r4 = null;
    L14:
        com.yy.hiyo.voice.base.mediav1.bean.c r5 = r4.f();
        StringBuilder r9 = new StringBuilder();
        r9.append("startRtcWatchWithNewUid current streamPlayer: ");
        r9.append(r5);
        r9.append(", playerStatus: ");
        z r6 = this.i;
        if (r6 != null) goto L17;
        Intrinsics.x("streamPlayer");
        r6 = null;
    L17:
        r9.append(r6.e());
        r9.append(", playBackStatus: ");
        z r7 = this.i;
        if (r7 != null) goto L20;
        Intrinsics.x("streamPlayer");
        r7 = null;
    L20:
        r9.append(r7.d());
        com.yy.base.logger.m.l("StreamAudiencePresenter", r9.toString(), new Object[0]);
        z r10 = this.i;
        if (r10 != null) goto L23;
        Intrinsics.x("streamPlayer");
        r10 = null;
    L23:
        r10.l();
        this.q.d();
        this.k = String.valueOf(r23);
        VideoStreamManager r11 = this.h;
        if (r11 != null) goto L26;
        Intrinsics.x("streamManager");
        VideoStreamManager r12 = null;
    L27:
        com.yy.hiyo.voice.base.mediav1.bean.c r13 = VideoStreamManager.h(r12, this.k, this.q.f(), null, null, 12, null);
        if (r13 != null) goto L31;
        this.j = true;
        com.yy.base.logger.m.l("StreamAudiencePresenter", "startRtcWatchWithNewUid didn't find rtc stream for " + this.k, new Object[0]);
        return;
    L31:
        com.yy.base.logger.m.l("StreamAudiencePresenter", "startRtcWatchWithNewUid start rtc stream[" + r13 + ']', new Object[0]);
        RadioPage r14 = Sf();
        if (r14 != null) goto L35;
        this.j = true;
        com.yy.base.logger.m.d("StreamAudiencePresenter", "startRtcWatchWithNewUid page is null", new Object[0]);
        return;
    L35:
        com.yy.base.taskexecutor.u.Y(this.A);
        this.j = false;
        z r15 = this.i;
        if (r15 != null) goto L38;
        Intrinsics.x("streamPlayer");
        z r16 = null;
    L39:
        z.j(r16, r13, r14.s0(), null, 4, null);
        com.yy.mediaservice.room.a r17 = getChannel().D3().N8();
        if (r17 == null) goto L43;
        r17.E(r23, true);
        return;
    L43:
        return;
    L38:
        r16 = r15;
        goto L39
    L26:
        r12 = r11;
        goto L27
    L10:
        r8 = r3;
        goto L11
    L5:
        if (this.q.f() != StreamSubType.STREAM_SUBTYPE_THUNDER_TRANS) goto L7;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void lg(long r5) {
        com.yy.base.logger.m.l("StreamAudiencePresenter", "startWatch uid[" + r5 + "], curAnchorUid: " + this.k, new Object[0]);
        if (Intrinsics.c(String.valueOf(r5), this.k) == false) goto L7;
        com.yy.hiyo.channel.cbase.c r6 = bf();
        Intrinsics.f(r6, "null cannot be cast to non-null type com.yy.hiyo.channel.plugins.radio.RadioPage");
        ((RadioPage) r6).N0(true);
        return;
    L7:
        if (this.k.length() <= 0) goto L9;
        boolean r0 = true;
    L10:
        if (r0 == false) goto L12;
        pg(this, false, 1, null);
    L12:
        com.yy.hiyo.channel.cbase.c r1 = bf();
        Intrinsics.f(r1, "null cannot be cast to non-null type com.yy.hiyo.channel.plugins.radio.RadioPage");
        ((RadioPage) r1).N0(true);
        if (r5 != 0) goto L15;
        String r2 = "";
    L16:
        this.k = r2;
        if (Sf() == null) goto L24;
        final long r3 = System.currentTimeMillis();
        if (s1.r(this.o, r3) == true) goto L21;
        com.yy.hiyo.channel.plugins.radio.w.a.c(this.n);
        com.yy.base.taskexecutor.u.q(new s(r3));
        this.o = r3;
    L21:
        this.q.g();
        com.yy.base.taskexecutor.u.X(this.A, 6000);
        ng();
        if (q9.b.c() == false) goto L24;
        getChannel().x().N1(this.B);
        com.yy.appbase.screenshot.d.a.d(kotlin.collections.r.e(Long.valueOf(r5)), new c(this, r5));
    L24:
        ((ChannelPageContext) getMvpContext()).getPresenter(RadioAudienceJankPresenter.class);
        return;
    L15:
        r2 = String.valueOf(r5);
        goto L16
    L9:
        r0 = false;
        goto L10
    }

    @Override // com.yy.hiyo.channel.base.service.plugin.a.b
    public void n9(@Nullable String r3, boolean r4) {
        com.yy.hiyo.channel.base.service.plugin.b.d(this, r3, r4);
        com.yy.base.logger.m.l("StreamAudiencePresenter", "onVideoModeChanged " + r4, new Object[0]);
        VideoStreamManager r5 = null;
        if (r4 == false) goto L9;
        VideoStreamManager r6 = this.h;
        if (r6 != null) goto L7;
        Intrinsics.x("streamManager");
    L8:
        r5.k();
        return;
    L7:
        r5 = r6;
        goto L8
    L9:
        VideoStreamManager r7 = this.h;
        if (r7 != null) goto L12;
        Intrinsics.x("streamManager");
    L13:
        r5.l();
        return;
    L12:
        r5 = r7;
        goto L13
    }

    @Override // com.yy.framework.core.t
    public void notify(@Nullable com.yy.framework.core.y r3) {
        boolean r0 = false;
        if (r3 != null) goto L5;
    L7:
        if (r0 == false) goto L10;
        ag();
        return;
    L10:
        return;
    L5:
        if (r3.a != v2.c) goto L7;
        r0 = true;
        goto L7
    }

    public final void og(boolean r7) {
        com.yy.base.logger.m.l("StreamAudiencePresenter", "stopWatch mute: " + r7, new Object[0]);
        com.yy.base.taskexecutor.u.Y(this.A);
        com.yy.base.taskexecutor.u.Y(this.w);
        com.yy.base.taskexecutor.u.Y(this.v);
        this.q.g();
        this.j = false;
        z r0 = this.i;
        z r2 = null;
        if (r0 != null) goto L6;
        Intrinsics.x("streamPlayer");
        r0 = null;
    L6:
        if (r0.e() == PlayerStatus.STOPPED) goto L19;
        z r1 = this.i;
        if (r1 != null) goto L10;
        Intrinsics.x("streamPlayer");
    L11:
        r2.l();
        com.yy.framework.core.z.i().l(com.yy.framework.core.y.b(com.yy.hiyo.channel.cbase.module.radio.c.g, e()));
        if (CommonExtensionsKt.k(this.k) == false) goto L19;
        com.yy.mediaservice.room.a r3 = getChannel().D3().N8();
        if (r3 == null) goto L16;
        r3.E(Long.parseLong(this.k), true);
    L16:
        RadioPage r4 = Sf();
        if (r4 == null) goto L19;
        this.u.b(r4.a0());
        goto L19
    L10:
        r2 = r1;
    L19:
        RadioPage r5 = Sf();
        if (r5 == null) goto L23;
        r5.O0(false);
    L23:
        if (q9.b.a() == false) goto L25;
        com.yy.base.logger.m.l("StreamAudiencePresenter", "api31, black surface workaround", new Object[0]);
    L26:
        getChannel().R2().yf().putExt("radio_open_video_uid", 0L);
        this.k = "";
        if (r7 == false) goto L32;
        com.yy.mediaservice.room.a r8 = getChannel().D3().N8();
        if (r8 == null) goto L33;
        r8.i0();
        return;
    L33:
        return;
    L32:
        return;
    L25:
        com.yy.hiyo.channel.cbase.c r6 = bf();
        Intrinsics.f(r6, "null cannot be cast to non-null type com.yy.hiyo.channel.plugins.radio.RadioPage");
        ((RadioPage) r6).N0(false);
        goto L26
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        this.j = false;
        com.yy.base.taskexecutor.u.Y(this.A);
        com.yy.base.taskexecutor.u.Y(this.w);
        getChannel().R2().k1(this);
        VideoStreamManager r0 = this.h;
        z r2 = null;
        if (r0 != null) goto L5;
        Intrinsics.x("streamManager");
        r0 = null;
    L5:
        r0.l();
        VideoStreamManager r1 = this.h;
        if (r1 != null) goto L8;
        Intrinsics.x("streamManager");
        r1 = null;
    L8:
        r1.j(null);
        z r3 = this.i;
        if (r3 != null) goto L11;
        Intrinsics.x("streamPlayer");
    L12:
        r2.k(this.z);
        com.yy.framework.core.z.i().t(v2.c, this);
        RadioPage r4 = Sf();
        if (r4 == null) goto L15;
        this.u.b(r4.a0());
    L15:
        com.yy.base.taskexecutor.u.Y(this.v);
        getChannel().x().D0(this.B);
        getChannel().N2().dd(this.x);
        super.onDestroy();
        return;
    L11:
        r2 = r3;
        goto L12
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(com.yy.hiyo.mvp.base.h r1) {
        gg((ChannelPageContext) r1);
    }

    @Override // com.yy.hiyo.channel.base.service.plugin.a.b
    public /* synthetic */ void q5(String r1, ChannelPluginData r2, ChannelPluginData r3) {
        com.yy.hiyo.channel.base.service.plugin.b.c(this, r1, r2, r3);
    }

    public final void qg(long r4) {
        if (r4 != 0) goto L5;
        this.t = false;
        ag();
        return;
    L5:
        if (q9.b.c() == false) goto L9;
        com.yy.appbase.screenshot.d.a.d(kotlin.collections.r.e(Long.valueOf(r4)), new e(this, r4));
        return;
    }
}
