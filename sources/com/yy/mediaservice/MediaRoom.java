package com.yy.mediaservice;

import android.graphics.Bitmap;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.audiodenoise.AudioDenoiseWrap;
import com.yy.hiyo.voice.base.bean.KtvAudioEffect;
import com.yy.mediaservice.rtc.bean.PreviewMode;
import com.yy.mediaservice.rtc.bean.PreviewQuality;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tv.athena.live.api.broadcast.ILivePublishQualityListener;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class MediaRoom implements com.yy.mediaservice.room.a, com.yy.mediaservice.rtc.callback.a, q0.a {

    @NotNull
    public static final a L = null;

    @Nullable
    private com.yy.mediaservice.d A;

    @NotNull
    private final Set<String> B;
    private int C;
    private boolean D;
    private long E;

    @NotNull
    private final y F;

    @NotNull
    private final Map<String, Set<Long>> G;
    private boolean H;

    @Nullable
    private Integer I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    @Nullable
    private Integer f1015J;

    @Nullable
    private Integer K;
    private final long a;

    @NotNull
    private final String b;

    @NotNull
    private final RtcProviderDef c;

    @NotNull
    private final f0 d;

    @NotNull
    private final String f;
    private boolean g;
    private int h;

    @NotNull
    private final kotlin.j i;

    @NotNull
    private final s0 j;

    @NotNull
    private z k;

    @NotNull
    private final kotlin.j l;

    @NotNull
    private final kotlin.j m;

    @NotNull
    private final kotlin.j n;

    @NotNull
    private final kotlin.j o;

    @Nullable
    private com.yy.mediaservice.rtc.api.d p;

    @Nullable
    private com.yy.mediaservice.rtc.api.d q;

    @NotNull
    private final kotlin.j r;

    @Nullable
    private Integer s;

    @Nullable
    private Integer t;

    @Nullable
    private Integer u;

    @Nullable
    private Long v;
    private boolean w;

    @NotNull
    private final kotlin.j x;

    @Nullable
    private g y;

    @Nullable
    private com.yy.mediaservice.c z;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public static final /* synthetic */ q0 a(a r0, com.yy.mediaservice.rtccomponent.c r1, q0.a r2) {
            return r0.d(r1, r2);
        }

        public static final /* synthetic */ q0 b(a r0, com.yy.mediaservice.rtc.api.b r1, com.yy.mediaservice.rtccomponent.c r2, y r3) {
            return r0.e(r1, r2, r3);
        }

        public static final /* synthetic */ q0 c(a r0, com.yy.mediaservice.rtc.api.b r1, com.yy.mediaservice.rtccomponent.c r2, y r3) {
            return r0.f(r1, r2, r3);
        }

        private final q0 d(com.yy.mediaservice.rtccomponent.c r2, q0.a r3) {
            return new q0(r2, r3);
        }

        private final q0 e(com.yy.mediaservice.rtc.api.b r2, com.yy.mediaservice.rtccomponent.c r3, y r4) {
            return new p0(r2, r3, r4);
        }

        private final q0 f(com.yy.mediaservice.rtc.api.b r2, com.yy.mediaservice.rtccomponent.c r3, y r4) {
            return new p0(r2, r3, r4);
        }
    }

    private static final class b implements AudioDenoiseWrap.a {

        @NotNull
        public static final a a = null;

        @NotNull
        private static String b;

        public static final class a {
            private a() {
            }

            public /* synthetic */ a(DefaultConstructorMarker r1) {
                this();
            }

            public final void a(@NotNull String r2) {
                Intrinsics.checkNotNullParameter(r2, "<set-?>");
                b.a(r2);
            }
        }

        static {
            a = new a(null);
            b = "MediaRoom_";
        }

        public b() {
        }

        public static final /* synthetic */ void a(String r0) {
            b = r0;
        }

        @Override // com.yy.audiodenoise.AudioDenoiseWrap.a
        public void logCallBackFunc(@Nullable String r4) {
            com.yy.base.logger.m.l(b, "AIDenoise " + r4, new Object[0]);
        }
    }

    public static final class c implements com.yy.mediaservice.room.b {
        final /* synthetic */ Runnable a;
        final /* synthetic */ MediaRoom b;

        c(Runnable r1, MediaRoom r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.mediaservice.room.b
        public void M7(@NotNull com.yy.mediaservice.room.a r2, int r3) {
            Intrinsics.checkNotNullParameter(r2, "room");
            if (r3 != com.yy.mediaservice.room.a.a8.d()) goto L5;
            this.a.run();
        L5:
            this.b.e0(this);
        }
    }

    public static final class d implements y {
        final /* synthetic */ MediaRoom a;

        d(MediaRoom r1) {
            this.a = r1;
        }

        @Override // com.yy.mediaservice.y
        public boolean a() {
            return this.a.p1();
        }
    }

    static {
        L = new a(null);
    }

    public MediaRoom(long r2, @NotNull String r4, @NotNull RtcProviderDef r5, @NotNull f0 r6) {
        Intrinsics.checkNotNullParameter(r4, "mRoomId");
        Intrinsics.checkNotNullParameter(r5, "mRtcProviderDef");
        Intrinsics.checkNotNullParameter(r6, "mRoomManager");
        this.a = r2;
        this.b = r4;
        this.c = r5;
        this.d = r6;
        String r7 = "MediaRoom_" + r4;
        this.f = r7;
        this.h = com.yy.mediaservice.room.a.a8.e();
        this.i = kotlin.k.b(MediaRoom$mStatusCallbackList$2.INSTANCE);
        this.j = new s0(r2, r4);
        this.k = r0.a.a(r5);
        this.l = kotlin.k.b(new MediaRoom$mRoomComponent$2(this));
        this.m = kotlin.k.b(new MediaRoom$mAudioComponent$2(this));
        this.n = kotlin.k.b(new MediaRoom$mVideoComponent$2(this));
        this.o = kotlin.k.b(new MediaRoom$mCdnComponent$2(this));
        this.r = kotlin.k.b(MediaRoom$mAudioPlayerCache$2.INSTANCE);
        this.x = kotlin.k.b(new MediaRoom$mRtcStreamManager$2(this));
        this.B = new LinkedHashSet();
        b.a.a(r7);
        this.F = new d(this);
        this.G = new LinkedHashMap();
        this.H = true;
    }

    public static final /* synthetic */ Integer A0(MediaRoom r0) {
        return r0.u;
    }

    public static final /* synthetic */ boolean B0(MediaRoom r0) {
        return r0.D;
    }

    public static final /* synthetic */ com.yy.mediaservice.rtccomponent.d C0(MediaRoom r0) {
        return r0.j1();
    }

    public static final /* synthetic */ String D0(MediaRoom r0) {
        return r0.b;
    }

    public static final /* synthetic */ f0 E0(MediaRoom r0) {
        return r0.d;
    }

    public static final /* synthetic */ com.yy.mediaservice.rtc.api.d F0(MediaRoom r0) {
        return r0.p;
    }

    public static final /* synthetic */ s0 G0(MediaRoom r0) {
        return r0.j;
    }

    public static final /* synthetic */ com.yy.mediaservice.rtc.api.d H0(MediaRoom r0) {
        return r0.q;
    }

    public static final /* synthetic */ f I0(MediaRoom r0) {
        return r0.k1();
    }

    public static final /* synthetic */ g J0(MediaRoom r0) {
        return r0.y;
    }

    public static final /* synthetic */ long K0(MediaRoom r2) {
        return r2.a;
    }

    public static final /* synthetic */ com.yy.mediaservice.rtccomponent.e L0(MediaRoom r0) {
        return r0.m1();
    }

    public static final /* synthetic */ Integer M0(MediaRoom r0) {
        return r0.K;
    }

    public static final /* synthetic */ z N0(MediaRoom r0) {
        return r0.k;
    }

    public static final /* synthetic */ Map O0(MediaRoom r0) {
        return r0.G;
    }

    public static final /* synthetic */ String P0(MediaRoom r0) {
        return r0.f;
    }

    public static final /* synthetic */ Set Q0(MediaRoom r0) {
        return r0.B;
    }

    public static final /* synthetic */ void S0(MediaRoom r0, String r1) {
        r0.s1(r1);
    }

    public static final /* synthetic */ void T0(MediaRoom r0, Integer r1) {
        r0.f1015J = r1;
    }

    public static final /* synthetic */ void U0(MediaRoom r0, Integer r1) {
        r0.I = r1;
    }

    public static final /* synthetic */ void V0(MediaRoom r0, boolean r1) {
        r0.H = r1;
    }

    public static final /* synthetic */ void W0(MediaRoom r0, long r1) {
        r0.E = r1;
    }

    public static final /* synthetic */ void X0(MediaRoom r0, Integer r1) {
        r0.t = r1;
    }

    public static final /* synthetic */ void Y0(MediaRoom r0, Integer r1) {
        r0.s = r1;
    }

    public static final /* synthetic */ void Z0(MediaRoom r0, Integer r1) {
        r0.u = r1;
    }

    public static final /* synthetic */ void a1(MediaRoom r0, boolean r1) {
        r0.D = r1;
    }

    public static final /* synthetic */ void b1(MediaRoom r0, Integer r1) {
        r0.K = r1;
    }

    private final void c1(final boolean r5, final int r6) {
        com.yy.base.logger.m.l(this.f, "doEnablePublishAudio isRoomJoined: " + y(), new Object[0]);
        Runnable r0 = new g0(this, r5, r6);
        if (y() == false) goto L6;
        r0.run();
        return;
    L6:
        if (o1() == false) goto L8;
        C(new c(r0, this));
        return;
    L8:
        com.yy.base.logger.m.d(this.f, "doEnablePublishAudio but not join room!", new Object[0]);
    }

    private static final void d1(MediaRoom r5, boolean r6, int r7) {
        Intrinsics.checkNotNullParameter(r5, "this$0");
        com.yy.base.logger.m.l(r5.f, "doEnablePublishAudio enable: " + r6 + ", current source: " + r5.C + ", add source: " + r7, new Object[0]);
        if (r6 == false) goto L5;
        int r8 = r5.C | r7;
    L7:
        if (r5.C != r8) goto L9;
        return;
    L9:
        if (r8 != 0) goto L14;
        r5.C = 0;
        com.yy.mediaservice.rtccomponent.c r9 = r5.g1();
        if (r9 == null) goto L23;
        r9.stopLocalAudioStream(true);
        return;
    L23:
        return;
    L14:
        com.yy.mediaservice.rtccomponent.c r10 = r5.g1();
        if (r10 == null) goto L24;
        Integer r0 = r10.stopLocalAudioStream(false);
        com.yy.base.logger.m.l(r5.f, "startLocalAudioStream, ret:" + r0 + ", newSrc:" + r8, new Object[0]);
        if (r0 != null) goto L20;
        return;
    L20:
        if (r0.intValue() != 0) goto L25;
        r10.setAudioSourceType(r8);
        r5.C = r8;
        return;
    L25:
        return;
    L24:
        return;
    L5:
        r8 = r5.C & (~r7);
        goto L7
    }

    private final void e1(final Function0<Unit> r2) {
        com.yy.voice.yyvoicemanager.b.c(new h0(r2));
    }

    private static final void f1(Function0 r1) {
        Intrinsics.checkNotNullParameter(r1, "$tmp0");
        r1.invoke();
    }

    private final com.yy.mediaservice.rtccomponent.c g1() {
        return (com.yy.mediaservice.rtccomponent.c) this.m.getValue();
    }

    private final CopyOnWriteArraySet<com.yy.mediaservice.rtc.api.d> h1() {
        return (CopyOnWriteArraySet) this.r.getValue();
    }

    private final com.yy.mediaservice.rtccomponent.b i1() {
        return (com.yy.mediaservice.rtccomponent.b) this.o.getValue();
    }

    private final com.yy.mediaservice.rtccomponent.d j1() {
        return (com.yy.mediaservice.rtccomponent.d) this.l.getValue();
    }

    private final f k1() {
        return (f) this.x.getValue();
    }

    public static /* synthetic */ void l0(MediaRoom r0, boolean r1, int r2) {
        d1(r0, r1, r2);
    }

    private final CopyOnWriteArrayList<com.yy.mediaservice.room.b> l1() {
        return (CopyOnWriteArrayList) this.i.getValue();
    }

    public static /* synthetic */ void m0(Function0 r0) {
        f1(r0);
    }

    private final com.yy.mediaservice.rtccomponent.e m1() {
        return (com.yy.mediaservice.rtccomponent.e) this.n.getValue();
    }

    public static final /* synthetic */ void n0(MediaRoom r0, boolean r1, int r2) {
        r0.c1(r1, r2);
    }

    public static final /* synthetic */ Integer o0(MediaRoom r0) {
        return r0.f1015J;
    }

    public static final /* synthetic */ Integer p0(MediaRoom r0) {
        return r0.I;
    }

    public static final /* synthetic */ boolean q0(MediaRoom r0) {
        return r0.H;
    }

    public static final /* synthetic */ long r0(MediaRoom r2) {
        return r2.E;
    }

    private final void r1(int r3) {
        this.h = r3;
        Iterator<T> r4 = l1().iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        ((com.yy.mediaservice.room.b) r4.next()).M7(this, this.h);
        goto L4
    L6:
        this.d.M7(this, this.h);
    }

    public static final /* synthetic */ com.yy.mediaservice.rtccomponent.c s0(MediaRoom r0) {
        return r0.g1();
    }

    private final void s1(String r3) {
        com.yy.base.logger.m.l(this.f, r3 + " onRoomExited", new Object[0]);
        r1(com.yy.mediaservice.room.a.a8.a());
        l1().clear();
    }

    public static final /* synthetic */ CopyOnWriteArraySet t0(MediaRoom r0) {
        return r0.h1();
    }

    private final void t1(String r4) {
        com.yy.base.logger.m.l(this.f, r4 + " onRoomJoining", new Object[0]);
        if (o1() == false) goto L5;
    L6:
        com.yy.base.logger.m.d(this.f, "onRoomJoining but room joined before", new Object[0]);
    L7:
        r1(com.yy.mediaservice.room.a.a8.b());
        return;
    L5:
        if (y() == false) goto L7;
        goto L6
    }

    public static final /* synthetic */ int u0(MediaRoom r0) {
        return r0.C;
    }

    public static final /* synthetic */ com.yy.mediaservice.rtccomponent.b v0(MediaRoom r0) {
        return r0.i1();
    }

    public static final /* synthetic */ com.yy.mediaservice.c w0(MediaRoom r0) {
        return r0.z;
    }

    public static final /* synthetic */ com.yy.mediaservice.d x0(MediaRoom r0) {
        return r0.A;
    }

    public static final /* synthetic */ Integer y0(MediaRoom r0) {
        return r0.t;
    }

    public static final /* synthetic */ Integer z0(MediaRoom r0) {
        return r0.s;
    }

    @Override // com.yy.mediaservice.rtc.api.b
    @Nullable
    public com.yy.mediaservice.rtc.api.d A() {
        if (n1() == false) goto L7;
        return null;
    L7:
        if (this.p != null) goto L21;
        monitor-enter(this);
    L17:
        th = move-exception;
        throw th;
    L10:
        if (this.p != null) goto L14;
        com.yy.mediaservice.rtccomponent.c r0 = g1();     // Catch: Throwable -> L17
        if (r0 == null) goto L14;
        this.p = a.c(L, this, r0, this.F);     // Catch: Throwable -> L17
    L14:
        Unit r1 = Unit.a;     // Catch: Throwable -> L17
        monitor-exit(this);
    L21:
        return this.p;
    }

    @Override // com.yy.mediaservice.room.a
    public boolean B() {
        return this.g;
    }

    @Override // com.yy.mediaservice.room.a
    public void C(@NotNull com.yy.mediaservice.room.b r3) {
        Intrinsics.checkNotNullParameter(r3, "listener");
        if (n1() == false) goto L7;
        com.yy.base.logger.m.d(this.f, "addStatusListener but room has exited", new Object[0]);
        return;
    L7:
        if (l1().contains(r3) == true) goto L10;
        l1().add(r3);
        return;
    }

    @Override // com.yy.mediaservice.rtc.api.b
    public void D(final int r2, final int r3) {
        e1(new MediaRoom$enableCapturePcmDataCallBack$1(this, r2, r3));
    }

    @Override // com.yy.mediaservice.rtc.api.c
    public void E(final long r2, final boolean r4) {
        e1(new MediaRoom$enableRemoteAudioStream$1(this, r2, r4));
    }

    @Override // com.yy.mediaservice.rtc.api.c
    public void F(@NotNull final String r2, @NotNull final List<Long> r3, final boolean r4) {
        Intrinsics.checkNotNullParameter(r2, "otherCid");
        Intrinsics.checkNotNullParameter(r3, "uids");
        e1(new MediaRoom$subscribeOtherRoomVoice$1(this, r2, r4, r3));
    }

    @Override // com.yy.mediaservice.q0.a
    public void G(@NotNull com.yy.mediaservice.rtc.api.d r2) {
        Intrinsics.checkNotNullParameter(r2, "audioPlayer");
        h1().remove(r2);
    }

    @Override // com.yy.mediaservice.rtc.api.b
    public void H() {
        e1(new MediaRoom$disableCapturePcmDataCallBack$1(this));
    }

    @Override // com.yy.mediaservice.rtc.api.b
    public void I(int r2, int r3) {
        if (n1() == false) goto L5;
        return;
    L5:
        u1(r2, r3, 0);
    }

    @Override // com.yy.mediaservice.rtc.callback.a
    public void J4(@Nullable String r5, int r6) {
        com.yy.base.logger.m.l(this.f, this.b + " onRoomJoinSuccess", new Object[0]);
        if (o1() == true) goto L6;
        com.yy.base.logger.m.d(this.f, "onRoomJoined but room not joining before", new Object[0]);
        return;
    L6:
        com.yy.voice.yyvoicemanager.d.a.h(r5, r6);
        r1(com.yy.mediaservice.room.a.a8.d());
    }

    @Override // com.yy.mediaservice.room.a
    public void K(@Nullable String r4, boolean r5, @Nullable String r6) {
        com.yy.base.logger.m.l(this.f, "join room " + this, new Object[0]);
        if (g0() == false) goto L5;
        return;
    L5:
        this.g = r5;
        t1(this.b);
        e1(new MediaRoom$join$1(this, r5, r6, r4));
    }

    @Override // com.yy.mediaservice.rtc.api.c
    public void L() {
        e1(new MediaRoom$startAllRemoteAudioStreams$1(this));
    }

    @Override // com.yy.mediaservice.rtc.api.b
    @Nullable
    public com.yy.mediaservice.rtc.api.d M() {
        if (n1() == false) goto L7;
        return null;
    L7:
        if (this.q != null) goto L21;
        monitor-enter(this);
    L17:
        th = move-exception;
        throw th;
    L10:
        if (this.q != null) goto L14;
        com.yy.mediaservice.rtccomponent.c r0 = g1();     // Catch: Throwable -> L17
        if (r0 == null) goto L14;
        this.q = a.b(L, this, r0, this.F);     // Catch: Throwable -> L17
    L14:
        Unit r1 = Unit.a;     // Catch: Throwable -> L17
        monitor-exit(this);
    L21:
        return this.q;
    }

    @Override // com.yy.mediaservice.rtc.api.e
    public void N(final long r2) {
        e1(new MediaRoom$stopPlayVideo$1(this, r2));
    }

    @Override // com.yy.mediaservice.rtc.api.f
    public void O(final int r2, final int r3, @NotNull final com.yy.appbase.callback.b<Bitmap> r4) {
        Intrinsics.checkNotNullParameter(r4, "callback");
        e1(new MediaRoom$captureLocalScreenShot$1(this, r2, r3, r4));
    }

    @Override // com.yy.mediaservice.room.a
    public boolean Q(@NotNull String r5, int r6, int r7) {
        Intrinsics.checkNotNullParameter(r5, "fileName");
        com.yy.base.logger.m.l(this.f, "startRecordAudio(" + r5 + ", " + r6 + ", " + r7 + ')', new Object[0]);
        if (n1() == false) goto L5;
        return false;
    L5:
        com.yy.mediaservice.rtccomponent.c r0 = g1();
        if (r0 == null) goto L11;
        Boolean r8 = r0.startAudioSaver(r5, r6, r7);
        if (r8 != null) goto L10;
        return false;
    L10:
        return r8.booleanValue();
    L11:
        return false;
    }

    @Override // com.yy.mediaservice.rtc.api.b
    public boolean R(int r2) {
        if ((this.C & r2) != r2) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.yy.mediaservice.room.a
    public void S(@NotNull com.yy.mediaservice.rtc.callback.d r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        if (n1() == false) goto L5;
        return;
    L5:
        this.j.d(r2);
    }

    @Override // com.yy.mediaservice.room.a
    public void T(@NotNull com.yy.mediaservice.rtc.callback.b r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        this.j.f(r2);
    }

    @Override // com.yy.mediaservice.rtc.api.b
    public void U(final int r2) {
        e1(new MediaRoom$enablePublishAudio$1(this, r2));
    }

    @Override // com.yy.mediaservice.room.a
    public boolean V() {
        com.yy.base.logger.m.l(this.f, "stopRecordAudio", new Object[0]);
        if (n1() == false) goto L5;
        return false;
    L5:
        com.yy.mediaservice.rtccomponent.c r0 = g1();
        if (r0 == null) goto L11;
        Boolean r1 = r0.stopAudioSaver();
        if (r1 != null) goto L10;
        return false;
    L10:
        return r1.booleanValue();
    L11:
        return false;
    }

    @Override // com.yy.mediaservice.room.a
    @Nullable
    public Long W() {
        return this.v;
    }

    @Override // com.yy.mediaservice.rtc.api.b
    @Nullable
    public com.yy.mediaservice.rtc.api.d X() {
        com.yy.base.logger.m.l(this.f, "createAudioPlayer", new Object[0]);
        com.yy.mediaservice.rtccomponent.c r0 = g1();
        if (r0 == null) goto L5;
        q0 r1 = a.a(L, r0, this);
    L6:
        if (r1 == null) goto L8;
        h1().add(r1);
    L8:
        return r1;
    L5:
        r1 = null;
        goto L6
    }

    @Override // com.yy.mediaservice.rtc.api.e
    public void Y(final long r8, @NotNull final ViewGroup r10, final int r11) {
        Intrinsics.checkNotNullParameter(r10, "container");
        e1(new MediaRoom$playVideo$1(this, r8, r10, r11));
    }

    @Override // com.yy.mediaservice.rtc.api.c
    public void Z(@NotNull final String r2) {
        Intrinsics.checkNotNullParameter(r2, "otherCid");
        e1(new MediaRoom$unsubscribeOtherRoomVoice$2(this, r2));
    }

    @Override // com.yy.mediaservice.room.a
    @NotNull
    public String a() {
        return this.b;
    }

    @Override // com.yy.mediaservice.room.a
    public void a0() {
        if (n1() == false) goto L5;
        return;
    L5:
        boolean r2 = false;
        com.yy.base.logger.m.l(this.f, "onRejoin publishToCdn[" + this.w + ']', new Object[0]);
        if (this.w == true) goto L8;
    L10:
        p(r2);
        return;
    L8:
        if (((d0) ServiceManagerProxy.getService(d0.class)).isStreaming() == false) goto L10;
        r2 = true;
        goto L10
    }

    @Override // com.yy.mediaservice.rtc.api.b
    public void b(final long r8, @NotNull final float[] r10, @NotNull final float[] r11) {
        Intrinsics.checkNotNullParameter(r10, "position");
        Intrinsics.checkNotNullParameter(r11, "axisForward");
        e1(new MediaRoom$updateAudioUidPosition$1(this, r8, r10, r11));
    }

    @Override // com.yy.mediaservice.rtc.api.b
    public void b0(final boolean r2) {
        e1(new MediaRoom$setEnableAIDenoise$1(this, r2));
    }

    @Override // com.yy.mediaservice.rtc.api.b
    public void c(final boolean r2) {
        e1(new MediaRoom$enableSpaceSound$1(this, r2));
    }

    @Override // com.yy.mediaservice.room.a
    public void c0(@NotNull com.yy.mediaservice.rtc.callback.b r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        if (n1() == false) goto L5;
        return;
    L5:
        this.j.a(r2);
    }

    @Override // com.yy.mediaservice.rtc.api.b
    public void d(final float r2) {
        e1(new MediaRoom$setAudioReceiveRange$1(this, r2));
    }

    @Override // com.yy.mediaservice.rtc.api.b
    public void d0(final int r2) {
        e1(new MediaRoom$disablePublishAudio$1(this, r2));
    }

    @Override // com.yy.mediaservice.rtc.api.b
    public void e(@NotNull final com.yy.hiyo.voice.base.bean.a r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.PARAM);
        e1(new MediaRoom$setCompressorParam$1(this, r2));
    }

    @Override // com.yy.mediaservice.room.a
    public void e0(@NotNull com.yy.mediaservice.room.b r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        l1().remove(r2);
    }

    @Override // com.yy.mediaservice.rtc.api.c
    public void enableAudioPlaySpectrum(final boolean r2) {
        e1(new AnonymousClass1(this, r2));
    }

    @Override // com.yy.mediaservice.rtc.api.c
    public void enableRenderPcmDataCallBack(final boolean r2, final int r3, final int r4) {
        e1(new C40461(this, r2, r3, r4));
    }

    @Override // com.yy.mediaservice.room.a
    public void exit() {
        e1(new C40471(this));
    }

    @Override // com.yy.mediaservice.rtc.api.b
    public int f(@NotNull String[] r3) {
        Intrinsics.checkNotNullParameter(r3, "modelPathList");
        if (n1() == false) goto L5;
        return -1;
    L5:
        com.yy.mediaservice.rtccomponent.c r0 = g1();
        if (r0 != null) goto L8;
        return -1;
    L8:
        return r0.f(r3);
    }

    @Override // com.yy.mediaservice.rtc.api.c
    public void f0(final long r2, final int r4) {
        e1(new MediaRoom$setRemoteAudioStreamVolume$1(this, r2, r4));
    }

    @Override // com.yy.mediaservice.rtc.api.e
    public void g(@NotNull final ArrayList<com.yy.hiyo.voice.base.bean.i> r8, @Nullable final com.yy.hiyo.voice.base.bean.i r9, @Nullable final Bitmap r10, @Nullable final ViewGroup r11) {
        Intrinsics.checkNotNullParameter(r8, "videoPositionWrappers");
        e1(new MediaRoom$updateMultiVideoViewLayoutParam$1(this, r8, r9, r10, r11));
    }

    @Override // com.yy.mediaservice.room.a
    public boolean g0() {
        if (this.h == com.yy.mediaservice.room.a.a8.e()) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.yy.mediaservice.room.a
    @NotNull
    public g h() {
        monitor-enter(this);
    L9:
        th = move-exception;
        throw th;
    L4:
        if (this.y != null) goto L6;
        this.y = new RtcStreamPlayer(this, this.b);     // Catch: Throwable -> L9
    L6:
        g r0 = this.y;     // Catch: Throwable -> L9
        Intrinsics.e(r0);     // Catch: Throwable -> L9
        monitor-exit(this);
        return r0;
    }

    @Override // com.yy.mediaservice.rtc.api.b
    public void h0(@NotNull KtvAudioEffect r11) {
        Intrinsics.checkNotNullParameter(r11, "effect");
        com.yy.base.logger.m.l(this.f, "setAudioEffect(" + r11 + ')', new Object[0]);
        if (n1() == false) goto L5;
        return;
    L5:
        setEnableEqualizer(r11.getMEnableEqualizer());
        int[] r0 = r11.getMEqGains();
        if (r0 == null) goto L8;
        setEqGains(r0);
    L8:
        setEnableReverb(r11.getMEnableReverbEx());
        float[] r1 = r11.getMReverbExGains();
        if (r1 != null) goto L11;
    L13:
        boolean r2 = false;
    L15:
        if (r2 == false) goto L17;
        com.yy.hiyo.voice.base.bean.f r3 = new com.yy.hiyo.voice.base.bean.f();
        float[] r8 = r11.getMReverbExGains();
        Intrinsics.e(r8);
        r3.a = r8[0];
        float[] r9 = r11.getMReverbExGains();
        Intrinsics.e(r9);
        r3.b = r9[1];
        float[] r10 = r11.getMReverbExGains();
        Intrinsics.e(r10);
        r3.c = r10[2];
        float[] r12 = r11.getMReverbExGains();
        Intrinsics.e(r12);
        r3.d = r12[3];
        float[] r13 = r11.getMReverbExGains();
        Intrinsics.e(r13);
        r3.e = r13[4];
        float[] r14 = r11.getMReverbExGains();
        Intrinsics.e(r14);
        r3.f = r14[5];
        float[] r15 = r11.getMReverbExGains();
        Intrinsics.e(r15);
        r3.g = r15[6];
        float[] r16 = r11.getMReverbExGains();
        Intrinsics.e(r16);
        r3.h = r16[7];
        float[] r17 = r11.getMReverbExGains();
        Intrinsics.e(r17);
        r3.i = r17[8];
        l(r3);
    L17:
        setEnableCompressor(r11.getMEnableCompressor());
        int[] r4 = r11.getMCompressorGains();
        if (r4 != null) goto L20;
    L22:
        boolean r5 = false;
    L23:
        if (r5 == false) goto L25;
        com.yy.hiyo.voice.base.bean.a r6 = new com.yy.hiyo.voice.base.bean.a();
        int[] r7 = r11.getMCompressorGains();
        Intrinsics.e(r7);
        r6.a = r7[0];
        int[] r18 = r11.getMCompressorGains();
        Intrinsics.e(r18);
        r6.b = r18[1];
        int[] r19 = r11.getMCompressorGains();
        Intrinsics.e(r19);
        r6.c = r19[2];
        int[] r20 = r11.getMCompressorGains();
        Intrinsics.e(r20);
        r6.d = r20[3];
        int[] r21 = r11.getMCompressorGains();
        Intrinsics.e(r21);
        r6.e = r21[4];
        int[] r22 = r11.getMCompressorGains();
        Intrinsics.e(r22);
        r6.f = r22[5];
        e(r6);
    L25:
        Integer r23 = this.t;
        int r24 = r11.getMCodingRate();
        if (r23 != null) goto L29;
    L36:
        u1(r11.getMCodingRate(), 2, 0);
        return;
    L29:
        if (r23.intValue() != r24) goto L36;
        Integer r25 = this.s;
        if (r25 == null) goto L36;
        if (r25.intValue() != 2) goto L36;
        return;
    L20:
        if (r4.length != 6) goto L22;
        r5 = true;
        goto L23
    L11:
        if (r1.length != 9) goto L13;
        r2 = true;
        goto L15
    }

    @Override // com.yy.mediaservice.rtc.api.f
    public int i(@NotNull ViewGroup r4, @NotNull com.yy.mediaservice.rtc.bean.b r5) {
        Intrinsics.checkNotNullParameter(r4, "previewView");
        Intrinsics.checkNotNullParameter(r5, "options");
        com.yy.base.logger.m.l(this.f, "startPreview " + r5, new Object[0]);
        com.yy.mediaservice.rtccomponent.e r0 = m1();
        if (r0 != null) goto L7;
        return -1;
    L7:
        return r0.i(r4, r5);
    }

    @Override // com.yy.mediaservice.rtc.api.c
    public void i0() {
        e1(new MediaRoom$stopAllRemoteAudioStreams$1(this));
    }

    @Override // com.yy.mediaservice.rtc.api.b
    public void j(final boolean r2) {
        e1(new MediaRoom$enableLipSync$1(this, r2));
    }

    @Override // com.yy.mediaservice.rtc.api.c
    public void j0(@NotNull final String r2, @NotNull final List<Long> r3) {
        Intrinsics.checkNotNullParameter(r2, "otherCid");
        Intrinsics.checkNotNullParameter(r3, "uids");
        e1(new MediaRoom$unsubscribeOtherRoomVoice$1(this, r2, r3));
    }

    @Override // com.yy.mediaservice.rtc.api.b
    public int k(@Nullable byte[] r3) {
        if (n1() == false) goto L5;
        return -1;
    L5:
        com.yy.mediaservice.rtccomponent.c r0 = g1();
        if (r0 != null) goto L8;
        return -1;
    L8:
        return r0.k(r3);
    }

    @Override // com.yy.mediaservice.room.a
    public void k0(@NotNull com.yy.mediaservice.rtc.callback.d r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        this.j.h(r2);
    }

    @Override // com.yy.mediaservice.rtc.api.b
    public void l(@NotNull final com.yy.hiyo.voice.base.bean.f r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.PARAM);
        e1(new MediaRoom$setReverbExParameter$1(this, r2));
    }

    @Override // com.yy.mediaservice.rtc.api.f
    public void m(final int r2) {
        e1(new MediaRoom$setRecordScreenRotation$1(this, r2));
    }

    @Override // com.yy.mediaservice.rtc.api.b
    public int n(boolean r5) {
        if (n1() == false) goto L5;
        return -1;
    L5:
        com.yy.base.logger.m.l(this.f, "switchRecordScreenAudio", new Object[0]);
        com.yy.mediaservice.rtccomponent.c r0 = g1();
        if (r0 != null) goto L8;
        return -1;
    L8:
        return r0.n(r5);
    }

    public boolean n1() {
        if (this.h != com.yy.mediaservice.room.a.a8.a()) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.yy.mediaservice.rtc.api.b
    public void o(@NotNull final com.yy.hiyo.voice.base.bean.b r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.PARAM);
        e1(new MediaRoom$setLimiterParam$1(this, r2));
    }

    public boolean o1() {
        if (this.h != com.yy.mediaservice.room.a.a8.b()) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.yy.mediaservice.rtc.api.f
    public void observeLivePublishQuality(final boolean r2, @Nullable final ILivePublishQualityListener r3) {
        e1(new C40481(this, r2, r3));
    }

    @Override // com.yy.mediaservice.rtc.api.f
    public void p(final boolean r2) {
        this.w = r2;
        e1(new MediaRoom$publishToCdn$1(this, r2));
    }

    public boolean p1() {
        com.yy.mediaservice.rtc.api.d r0 = this.q;
        if (r0 != null) goto L5;
    L22:
        return true;
    L5:
        if (this.p == null) goto L22;
        if (r0 != null) goto L10;
    L12:
        boolean r1 = false;
    L13:
        if (r1 == false) goto L22;
        com.yy.mediaservice.rtc.api.d r2 = this.p;
        if (r2 != null) goto L17;
    L19:
        boolean r3 = false;
    L20:
        if (r3 == false) goto L22;
        return false;
    L17:
        if (r2.h() != true) goto L19;
        r3 = true;
        goto L20
    L10:
        if (r0.h() != true) goto L12;
        r1 = true;
        goto L13
    }

    @Override // com.yy.mediaservice.rtc.api.b
    public void q(final int r2) {
        e1(new MediaRoom$destroyLipSync$1(this, r2));
    }

    @Override // com.yy.mediaservice.rtc.api.f
    public void q1() {
        e1(new MediaRoom$stopRecordScreen$1(this));
    }

    @Override // com.yy.mediaservice.rtc.api.f
    @Nullable
    public Integer r(@NotNull PreviewMode r4, @NotNull PreviewQuality r5) {
        Intrinsics.checkNotNullParameter(r4, "previewMode");
        Intrinsics.checkNotNullParameter(r5, "previewQuality");
        com.yy.base.logger.m.l(this.f, "setVideoEncoderConfig(" + r4 + ", " + r5 + ')', new Object[0]);
        com.yy.mediaservice.rtccomponent.e r0 = m1();
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.r(r4, r5);
    }

    @Override // com.yy.mediaservice.rtc.api.e
    @NotNull
    public com.yy.mediaservice.c s() {
        monitor-enter(this);
    L9:
        th = move-exception;
        throw th;
    L4:
        if (this.z != null) goto L6;
        this.z = new CdnStreamManager(this.k, this.b);     // Catch: Throwable -> L9
    L6:
        com.yy.mediaservice.c r0 = this.z;     // Catch: Throwable -> L9
        Intrinsics.e(r0);     // Catch: Throwable -> L9
        monitor-exit(this);
        return r0;
    }

    @Override // com.yy.mediaservice.room.a
    public void sendMediaExtraInfo(@NotNull final ByteBuffer r2, final int r3) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        e1(new C40491(this, r2, r3));
    }

    @Override // com.yy.mediaservice.room.a
    public void sendUserAppMsgData(@NotNull final byte[] r2) {
        Intrinsics.checkNotNullParameter(r2, "msgData");
        e1(new C40501(this, r2));
    }

    @Override // com.yy.mediaservice.rtc.api.b
    public void setEnableCompressor(final boolean r2) {
        e1(new C40511(this, r2));
    }

    @Override // com.yy.mediaservice.rtc.api.b
    public void setEnableEqualizer(final boolean r2) {
        e1(new C40521(this, r2));
    }

    @Override // com.yy.mediaservice.rtc.api.b
    public void setEnableLimiter(final boolean r2) {
        e1(new C40531(this, r2));
    }

    @Override // com.yy.mediaservice.rtc.api.b
    public void setEnableReverb(final boolean r2) {
        e1(new C40541(this, r2));
    }

    @Override // com.yy.mediaservice.rtc.api.b
    public void setEqGains(@NotNull final int[] r2) {
        Intrinsics.checkNotNullParameter(r2, "gains");
        e1(new C40551(this, r2));
    }

    @Override // com.yy.mediaservice.rtc.api.f
    public void setLocalVideoMirrorMode(final int r2) {
        e1(new C40561(this, r2));
    }

    @Override // com.yy.mediaservice.rtc.api.b
    public void setMicVolume(final int r2) {
        e1(new C40571(this, r2));
    }

    @Override // com.yy.mediaservice.rtc.api.e
    public void setMultiVideoViewAmount(final int r2) {
        e1(new C40581(this, r2));
    }

    @Override // com.yy.mediaservice.room.a
    public void setParameters(@NotNull final String r2) {
        Intrinsics.checkNotNullParameter(r2, "options");
        e1(new C40591(this, r2));
    }

    @Override // com.yy.mediaservice.rtc.api.e
    public void setRemoteCanvasScaleMode(@NotNull final String r2, final int r3) {
        Intrinsics.checkNotNullParameter(r2, "uid");
        e1(new C40601(this, r2, r3));
    }

    @Override // com.yy.mediaservice.room.a
    public void setRoomMode(final int r2) {
        e1(new C40611(this, r2));
    }

    @Override // com.yy.mediaservice.room.a
    public void setSceneId(final long r2) {
        this.v = Long.valueOf(r2);
        e1(new C40621(this, r2));
    }

    @Override // com.yy.mediaservice.rtc.api.b
    public void setSoundEffect(final int r2) {
        e1(new C40631(this, r2));
    }

    @Override // com.yy.mediaservice.rtc.api.b
    public void setVoiceChanger(final int r2) {
        e1(new C40641(this, r2));
    }

    @Override // com.yy.mediaservice.rtc.api.e
    public void startMultiRemotePreview(@NotNull final String r2, @NotNull final String r3, final int r4) {
        Intrinsics.checkNotNullParameter(r2, "sid");
        Intrinsics.checkNotNullParameter(r3, "remoteUid");
        e1(new C40651(this, r3, r2, r4));
    }

    @Override // com.yy.mediaservice.rtc.api.e
    public void stopAllRemoteVideoStreams(final boolean r2) {
        e1(new C40661(this, r2));
    }

    @Override // com.yy.mediaservice.rtc.api.f
    public void stopLocalVideoStream(final boolean r2) {
        e1(new C40671(this, r2));
    }

    @Override // com.yy.mediaservice.rtc.api.e
    public void stopMultiRemotePreview(@NotNull final String r2, @NotNull final String r3) {
        Intrinsics.checkNotNullParameter(r2, "sid");
        Intrinsics.checkNotNullParameter(r3, "remoteUid");
        e1(new C40681(this, r3, r2));
    }

    @Override // com.yy.mediaservice.rtc.api.f
    public void stopPreview() {
        e1(new C40691(this));
    }

    @Override // com.yy.mediaservice.rtc.api.f
    public void switchFrontCamera(final boolean r2) {
        e1(new C40701(this, r2));
    }

    @Override // com.yy.mediaservice.rtc.api.e
    @NotNull
    public com.yy.mediaservice.d t() {
        monitor-enter(this);
    L9:
        th = move-exception;
        throw th;
    L4:
        if (this.A != null) goto L6;
        this.A = new CdnStreamPlayer(this.k, this.b);     // Catch: Throwable -> L9
    L6:
        com.yy.mediaservice.d r0 = this.A;     // Catch: Throwable -> L9
        Intrinsics.e(r0);     // Catch: Throwable -> L9
        monitor-exit(this);
        return r0;
    }

    @NotNull
    public String toString() {
        return "{roomId: " + this.b + ", roomStatus: " + this.h + '}';
    }

    @Override // com.yy.mediaservice.rtc.api.b
    public int u(boolean r4) {
        int r1 = -1;
        if (n1() == false) goto L5;
        return -1;
    L5:
        com.yy.mediaservice.rtccomponent.c r0 = g1();
        if (r0 == null) goto L8;
        r1 = r0.u(r4);
    L8:
        com.yy.base.logger.m.l(this.f, "switchEarphoneMonitor result=" + r1, new Object[0]);
        return r1;
    }

    public void u1(final int r2, final int r3, final int r4) {
        e1(new MediaRoom$setAudioConfig$1(this, r2, r3, r4));
    }

    @Override // com.yy.mediaservice.room.a
    public void updateToken(@NotNull final byte[] r2) {
        Intrinsics.checkNotNullParameter(r2, "token");
        e1(new C40711(this, r2));
    }

    @Override // com.yy.mediaservice.room.a
    @NotNull
    public f v() {
        return k1();
    }

    public void v1(final int r2) {
        e1(new MediaRoom$setMediaMode$1(this, r2));
    }

    @Override // com.yy.mediaservice.rtc.api.b
    @Nullable
    public com.yy.mediaservice.rtc.bean.a w(int r8, @Nullable byte[] r9, int r10, int r11, int r12, boolean r13) {
        com.yy.mediaservice.rtccomponent.c r0 = g1();
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.w(r8, r9, r10, r11, r12, r13);
    }

    @Override // com.yy.mediaservice.rtc.api.f
    public void x(@NotNull final FragmentActivity r2, @Nullable final com.yy.appbase.callback.b<Boolean> r3) {
        Intrinsics.checkNotNullParameter(r2, "activity");
        e1(new MediaRoom$startRecordScreen$1(this, r2, r3));
    }

    @Override // com.yy.mediaservice.room.a
    public boolean y() {
        if (this.h != com.yy.mediaservice.room.a.a8.d()) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.yy.mediaservice.rtc.api.b
    public void z(@NotNull final float[] r2) {
        Intrinsics.checkNotNullParameter(r2, "gains");
        e1(new AnonymousClass2(this, r2));
    }
}
