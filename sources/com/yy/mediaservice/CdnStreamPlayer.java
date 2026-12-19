package com.yy.mediaservice;

import android.os.SystemClock;
import android.view.ViewGroup;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.q9;
import com.yy.appbase.unifyconfig.config.r9;
import com.yy.hiyo.channel.base.bean.ChannelCommonConfig;
import com.yy.hiyo.channel.base.bean.MyChannelControlConfig;
import com.yy.hiyo.voice.base.mediav1.bean.From;
import com.yy.hiyo.voice.base.mediav1.bean.StreamSubType;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;
import tv.athena.live.api.wath.bean.LineStreamInfo;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class CdnStreamPlayer extends d {

    @NotNull
    private final String k;

    @Nullable
    private m0 l;
    private long m;
    private long n;
    private boolean o;

    @NotNull
    private final Runnable p;

    @NotNull
    private final Runnable q;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a = null;
        public static final /* synthetic */ int[] b = null;

        static {
            int[] r0 = new int[From.values().length];
            r0[From.NORMAL.ordinal()] = 1;     // Catch: NoSuchFieldError -> L12
        L17:
            r0[From.CHANGE_CODE_RATE.ordinal()] = 2;     // Catch: NoSuchFieldError -> L13
        L23:
            r0[From.EXT_LIST_PREVIEW.ordinal()] = 3;     // Catch: NoSuchFieldError -> L14
        L7:
            a = r0;
            int[] r1 = new int[StreamSubType.values().length];
            r1[StreamSubType.STREAM_SUBTYPE_CDN_FLV.ordinal()] = 1;     // Catch: NoSuchFieldError -> L15
        L19:
            r1[StreamSubType.STREAM_SUBTYPE_CDN_DASH.ordinal()] = 2;     // Catch: NoSuchFieldError -> L16
        L10:
            b = r1;
        }
    }

    public static final class b implements com.yy.hiyo.videorecord.b1 {
        final /* synthetic */ CdnStreamPlayer a;
        final /* synthetic */ ViewGroup b;
        final /* synthetic */ com.yy.hiyo.voice.base.mediav1.bean.c c;
        final /* synthetic */ m0 d;

        b(CdnStreamPlayer r1, ViewGroup r2, com.yy.hiyo.voice.base.mediav1.bean.c r3, m0 r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        @Override // com.yy.hiyo.videorecord.b1
        public void a(boolean r4) {
            CdnStreamPlayer.J(this.a, this.b, this.c, this.d);
        }
    }

    public CdnStreamPlayer(@NotNull z r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, "rtcComponent");
        Intrinsics.checkNotNullParameter(r3, "cid");
        super(r2, r3);
        this.k = "CdnStreamPlayer_" + r3;
        this.p = new l(this);
        this.q = new m(this);
    }

    public static /* synthetic */ void A(CdnStreamPlayer r0) {
        Q(r0);
    }

    public static /* synthetic */ void B(CdnStreamPlayer r0, com.yy.hiyo.voice.base.mediav1.bean.a r1) {
        T(r0, r1);
    }

    public static /* synthetic */ void C(CdnStreamPlayer r0) {
        W(r0);
    }

    public static /* synthetic */ void D(CdnStreamPlayer r0, int r1) {
        U(r0, r1);
    }

    public static /* synthetic */ void E(CdnStreamPlayer r0) {
        V(r0);
    }

    public static final /* synthetic */ Runnable F(CdnStreamPlayer r0) {
        return r0.p;
    }

    public static final /* synthetic */ long G(CdnStreamPlayer r2) {
        return r2.n;
    }

    public static final /* synthetic */ long H(CdnStreamPlayer r2) {
        return r2.m;
    }

    public static final /* synthetic */ String I(CdnStreamPlayer r0) {
        return r0.k;
    }

    public static final /* synthetic */ void J(CdnStreamPlayer r0, ViewGroup r1, com.yy.hiyo.voice.base.mediav1.bean.c r2, m0 r3) {
        r0.R(r1, r2, r3);
    }

    public static final /* synthetic */ void K(CdnStreamPlayer r0, long r1) {
        r0.n = r1;
    }

    public static final /* synthetic */ void L(CdnStreamPlayer r0, long r1) {
        r0.m = r1;
    }

    public static final /* synthetic */ void M(CdnStreamPlayer r0, boolean r1) {
        r0.X(r1);
    }

    private final long N() {
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.RADIO_LIVE_CONFIG);
        if ((r0 instanceof q9) == false) goto L5;
        q9 r1 = (q9) r0;
    L6:
        if (r1 == null) goto L10;
        r9 r2 = r1.b();
        if (r2 == null) goto L10;
        return r2.o();
    L10:
        return 8000;
    L5:
        r1 = null;
        goto L6
    }

    private final long O() {
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.RADIO_LIVE_CONFIG);
        if ((r0 instanceof q9) == false) goto L5;
        q9 r1 = (q9) r0;
    L6:
        if (r1 == null) goto L10;
        r9 r2 = r1.b();
        if (r2 == null) goto L10;
        return r2.p();
    L10:
        return 8000;
    L5:
        r1 = null;
        goto L6
    }

    private final long P(StreamSubType r3) {
        int r4 = a.b[r3.ordinal()];
        if (r4 == 1) goto L9;
        if (r4 == 2) goto L11;
        return 8000;
    L11:
        return N();
    L9:
        return O();
    }

    private static final void Q(CdnStreamPlayer r4) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        com.yy.hiyo.voice.base.mediav1.bean.c r0 = r4.g();
        if (r0 == null) goto L11;
        r4.X(true);
        Iterator<T> r1 = r4.h().iterator();
    L6:
        if (r1.hasNext() == false) goto L8;
        ((b0) r1.next()).l9(r0, PlayerErrorReason.TIMEOUT);
        goto L6
    L8:
        com.yy.yylite.commonbase.hiido.i.I("live/streamselect", r4.P(r0.c()), "6");
        return;
    }

    private final void R(final ViewGroup r2, final com.yy.hiyo.voice.base.mediav1.bean.c r3, final m0 r4) {
        com.yy.voice.yyvoicemanager.b.c(new s(this, r4, r3, r2));
    }

    private static final void S(final CdnStreamPlayer r12, m0 r13, final com.yy.hiyo.voice.base.mediav1.bean.c r14, final ViewGroup r15) {
        Intrinsics.checkNotNullParameter(r12, "this$0");
        Intrinsics.checkNotNullParameter(r13, "$options");
        Intrinsics.checkNotNullParameter(r14, "$stream");
        Intrinsics.checkNotNullParameter(r15, "$container");
        r12.l = r13;
        r12.o = true;
        if ((r14 instanceof com.yy.hiyo.voice.base.mediav1.bean.a) == false) goto L5;
        com.yy.hiyo.voice.base.mediav1.bean.a r6 = (com.yy.hiyo.voice.base.mediav1.bean.a) r14;
    L6:
        if (r6 == null) goto L62;
        com.yy.base.logger.m.l(r12.k, "play(container" + r15 + " \n " + r6 + " \n " + r14.hashCode() + ") ", new Object[0]);
        if (r12.k() == PlayerStatus.STARTED) goto L12;
        if (r12.k() == PlayerStatus.PLAYED) goto L12;
    L14:
        com.yy.hiyo.voice.base.mediav1.bean.c r1 = r12.g();
        if (r1 == null) goto L17;
        String r2 = r1.a();
    L19:
        if (Intrinsics.c(r2, r14.a()) == false) goto L40;
        com.yy.hiyo.voice.base.mediav1.bean.c r3 = r12.g();
        if (r3 == null) goto L23;
        String r4 = r3.f();
    L25:
        if (Intrinsics.c(r4, r14.f()) == false) goto L40;
        com.yy.hiyo.voice.base.mediav1.bean.c r5 = r12.g();
        if (r5 == null) goto L29;
        String r7 = r5.e();
    L31:
        if (Intrinsics.c(r7, r14.e()) == false) goto L40;
        com.yy.hiyo.voice.base.mediav1.bean.c r8 = r12.g();
        if (r8 == null) goto L35;
        StreamSubType r9 = r8.c();
    L37:
        if (r9 != r14.c()) goto L40;
        com.yy.base.logger.m.w(r12.k, "Same stream, ignore! Maybe you should stop first", new Object[0]);
        return;
    L35:
        r9 = null;
        goto L37
    L29:
        r7 = null;
        goto L31
    L23:
        r4 = null;
    L40:
        r12.p(r6);
        com.yy.mediaservice.rtccomponent.e r10 = r12.u().c();
        if (r10 == null) goto L43;
        r10.stopAllRemoteVideoStreams(true);
    L43:
        super.c(r15, r14, r13);
        Iterator<T> r0 = r12.h().iterator();
    L45:
        if (r0.hasNext() == false) goto L48;
        ((b0) r0.next()).fe(r6);
        goto L45
    L48:
        if (r13.c() == 0) goto L51;
        long r11 = r13.c();
    L50:
        long r16 = r11;
        r12.o(r15);
        r12.m = SystemClock.elapsedRealtime();
        r12.u().b().a(r12.d(), r15, r6, r13.b().getSource(), r16, r13.d(), new CdnStreamPlayer$playInner$1$1$3(r12, r14));
        com.yy.base.taskexecutor.u.X(r12.p, r12.P(r14.c()));
        return;
    L51:
        x r17 = (x) ServiceManagerProxy.getService(x.class);
        if (r17 == null) goto L58;
        com.yy.mediaservice.room.a r18 = x.a.a(r17, r12.d(), false, 2, null);
        if (r18 == null) goto L58;
        Long r19 = r18.W();
        if (r19 == null) goto L58;
        r11 = r19.longValue();
    L58:
        r11 = com.yy.hiyo.voice.base.c.g;
        goto L50
    L17:
        r2 = null;
    L12:
        if (Intrinsics.c(r15, r12.f()) == true) goto L14;
        com.yy.weight.extensions.k.w(r12, new CdnStreamPlayer$playInner$1$1$1(r15, r12));
        goto L14
    L62:
        return;
    L5:
        r6 = null;
        goto L6
    }

    private static final void T(CdnStreamPlayer r1, com.yy.hiyo.voice.base.mediav1.bean.a r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$stream");
        r1.u().b().h(r2);
    }

    private static final void U(CdnStreamPlayer r1, int r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.u().b().g(r2);
    }

    private static final void V(CdnStreamPlayer r7) {
        Intrinsics.checkNotNullParameter(r7, "this$0");
        String r0 = r7.k;
        StringBuilder r1 = new StringBuilder();
        r1.append("stop ");
        ViewGroup r2 = r7.f();
        if (r2 == null) goto L5;
        Integer r3 = Integer.valueOf(r2.getChildCount());
    L6:
        r1.append(r3);
        r1.append(", visibility:");
        ViewGroup r4 = r7.f();
        if (r4 == null) goto L9;
        Integer r5 = Integer.valueOf(r4.getVisibility());
    L10:
        r1.append(r5);
        com.yy.base.logger.m.l(r0, r1.toString(), new Object[0]);
        com.yy.hiyo.voice.base.mediav1.bean.c r6 = r7.g();
        if (r6 != null) goto L13;
    L17:
        r7.p(null);
        ViewGroup r8 = r7.f();
        if (r8 == null) goto L28;
        com.yy.mediaservice.rtccomponent.b r9 = r7.u().b();
        m0 r10 = r7.l;
        if (r10 == null) goto L22;
        From r11 = r10.b();
    L24:
        if (r11 != From.SWIPE_LIST_PREVIEW) goto L26;
        boolean r12 = true;
    L27:
        r9.b(r8, r12);
        goto L28
    L26:
        r12 = false;
        goto L27
    L22:
        r11 = null;
    L28:
        r7.X(true);
        r7.o(null);
        r7.t(0);
        r7.n(0);
        com.yy.base.taskexecutor.u.Y(r7.p);
        return;
    L13:
        if (com.yy.base.utils.g.e() == false) goto L17;
        com.yy.voice.debug.a r13 = (com.yy.voice.debug.a) ServiceManagerProxy.getService(com.yy.voice.debug.a.class);
        if (r13 == null) goto L17;
        r13.ay(Long.parseLong(r6.e()), "cdn");
        goto L17
    L9:
        r5 = null;
        goto L10
    L5:
        r3 = null;
        goto L6
    }

    private static final void W(CdnStreamPlayer r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.u().b().stopPreload();
    }

    private final void X(final boolean r4) {
        com.yy.hiyo.voice.base.mediav1.bean.c r0 = g();
        LineStreamInfo r2 = null;
        if ((r0 instanceof com.yy.hiyo.voice.base.mediav1.bean.a) == false) goto L5;
        com.yy.hiyo.voice.base.mediav1.bean.a r1 = (com.yy.hiyo.voice.base.mediav1.bean.a) r0;
    L6:
        if (r1 == null) goto L8;
        Object r3 = r1.g();
    L10:
        if ((r3 instanceof LineStreamInfo) == false) goto L12;
        r2 = (LineStreamInfo) r3;
    L12:
        if (r2 == null) goto L24;
        Iterator<T> r5 = r2.getJoinUids().iterator();
    L15:
        if (r5.hasNext() == false) goto L30;
        ((Number) r5.next()).longValue();
        com.yy.appbase.service.c0 r6 = ServiceManagerProxy.d();
        if (r6 == null) goto L21;
        com.yy.hiyo.channel.base.l r7 = (com.yy.hiyo.channel.base.l) r6.U(com.yy.hiyo.channel.base.l.class);
        if (r7 == null) goto L21;
        r7.SJ(new r(this, r4));
    L21:
        com.yy.mediaservice.rtccomponent.c r8 = u().d();
        if (r8 == null) goto L15;
        r8.stopAllRemoteAudioStreams(!r4);
        goto L15
    L30:
        return;
    L24:
        return;
    L8:
        r3 = null;
        goto L10
    L5:
        r1 = null;
        goto L6
    }

    private static final void Y(CdnStreamPlayer r2, boolean r3, MyChannelControlConfig r4) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        boolean r0 = true;
        if (r4 == null) goto L9;
        ChannelCommonConfig r5 = r4.commonConfig;
        if (r5 == null) goto L9;
        if (r5.getEnableCompatibleParams() != true) goto L9;
    L10:
        if (r0 == false) goto L15;
        JSONObject r6 = com.yy.base.utils.json.a.e();
        r6.put("JoinWithSubscribeGroup", r3);
        com.yy.mediaservice.rtccomponent.d r7 = r2.u().h();
        if (r7 == null) goto L16;
        String r8 = r6.toString();
        Intrinsics.checkNotNullExpressionValue(r8, "jsonObject.toString()");
        r7.setParameters(r8);
        return;
    L16:
        return;
    L15:
        return;
    L9:
        r0 = false;
        goto L10
    }

    private static final void Z(CdnStreamPlayer r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        com.yy.hiyo.voice.base.mediav1.bean.c r0 = r3.g();
        if (r0 == null) goto L8;
        Iterator<T> r4 = r3.h().iterator();
    L6:
        if (r4.hasNext() == false) goto L10;
        ((b0) r4.next()).l9(r0, PlayerErrorReason.TIMEOUT);
        goto L6
    L10:
        return;
    }

    public static /* synthetic */ void x(CdnStreamPlayer r0) {
        Z(r0);
    }

    public static /* synthetic */ void y(CdnStreamPlayer r0, m0 r1, com.yy.hiyo.voice.base.mediav1.bean.c r2, ViewGroup r3) {
        S(r0, r1, r2, r3);
    }

    public static /* synthetic */ void z(CdnStreamPlayer r0, boolean r1, MyChannelControlConfig r2) {
        Y(r0, r1, r2);
    }

    @Override // com.yy.mediaservice.e, com.yy.mediaservice.w
    public void c(@NotNull ViewGroup r3, @NotNull com.yy.hiyo.voice.base.mediav1.bean.c r4, @NotNull m0 r5) {
        Intrinsics.checkNotNullParameter(r3, "container");
        Intrinsics.checkNotNullParameter(r4, "stream");
        Intrinsics.checkNotNullParameter(r5, "options");
        ((com.yy.hiyo.videorecord.s) ServiceManagerProxy.getService(com.yy.hiyo.videorecord.s.class)).Bj(new b(this, r3, r4, r5));
    }

    @Override // com.yy.mediaservice.e
    public void m() {
        super.m();
        com.yy.base.logger.m.l(this.k, "release", new Object[0]);
        com.yy.base.taskexecutor.u.Y(this.p);
        From r0 = null;
        p(null);
        if (this.o == true) goto L5;
        return;
    L5:
        if (this.n <= 0) goto L7;
        String r1 = "0";
    L8:
        m0 r2 = this.l;
        if (r2 == null) goto L11;
        r0 = r2.b();
    L11:
        if (r0 != null) goto L13;
        int r3 = -1;
    L15:
        if (r3 != 1) goto L17;
    L22:
        com.yy.voice.yyvoicemanager.d.a.a(r1, "/0", this.n);
        return;
    L17:
        if (r3 == 2) goto L22;
        if (r3 != 3) goto L22;
        com.yy.voice.yyvoicemanager.d.a.b(r1, this.n);
        return;
    L13:
        r3 = a.a[r0.ordinal()];
        goto L15
    L7:
        r1 = "1";
        goto L8
    }

    @Override // com.yy.mediaservice.e
    public void s(final int r2) {
        super.s(r2);
        com.yy.voice.yyvoicemanager.b.c(new o(this, r2));
    }

    @Override // com.yy.mediaservice.e, com.yy.mediaservice.w
    public void stop() {
        super.stop();
        com.yy.voice.yyvoicemanager.b.c(new p(this));
    }

    @Override // com.yy.mediaservice.d
    public void v(@NotNull final com.yy.hiyo.voice.base.mediav1.bean.a r2) {
        Intrinsics.checkNotNullParameter(r2, "stream");
        com.yy.voice.yyvoicemanager.b.c(new n(this, r2));
    }

    @Override // com.yy.mediaservice.d
    public void w() {
        com.yy.voice.yyvoicemanager.b.c(new q(this));
    }
}
