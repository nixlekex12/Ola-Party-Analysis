package com.yy.hiyo.growth;

import android.os.CountDownTimer;
import android.os.Message;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.growth.AbsExperiment;
import com.yy.appbase.growth.l;
import com.yy.appbase.service.home.PageType;
import com.yy.appbase.service.home.PlayTabType;
import com.yy.appbase.unifyconfig.config.h5;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.framework.core.y;
import com.yy.hiyo.annotations.GrowthExperimentCreator;
import com.yy.hiyo.channel.module.recommend.base.widget.IFollowFloatView;
import com.yy.hiyo.proto.r;
import com.yy.pushsvc.BuildConfig;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.base.api.redpoint.PullRedPointsReq;
import net.ihago.base.api.redpoint.PullRedPointsRsp;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class ChannelTabNotifyExperiment extends AbsExperiment {

    @NotNull
    public static final a A = null;
    private long l;
    private boolean m;

    @Nullable
    private h5.d n;
    private volatile boolean o;
    private boolean p;
    private int q;

    @Nullable
    private WeakReference<com.yy.hiyo.growth.a> r;

    @Nullable
    private PlayTabType s;
    private boolean t;
    private boolean u;

    @Nullable
    private com.yy.hiyo.growth.panel.a v;

    @Nullable
    private CountDownTimer w;
    private int x;

    @NotNull
    private HashMap<Object, WeakReference<IFollowFloatView>> y;

    @Nullable
    private Long z;

    @GrowthExperimentCreator
    public static final class ChannelTabNotifyExperimentCreator extends com.yy.appbase.growth.d {
        public ChannelTabNotifyExperimentCreator() {
        }

        @Override // com.yy.appbase.growth.d
        @NotNull
        protected AbsExperiment p() {
            return new ChannelTabNotifyExperiment();
        }

        @Override // com.yy.appbase.growth.d
        protected boolean s() {
            return com.yy.base.env.a.c();
        }

        @Override // com.yy.appbase.growth.d
        public boolean t() {
            return true;
        }

        @Override // com.yy.appbase.growth.d
        protected boolean y() {
            return true;
        }
    }

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[PlayTabType.values().length];
            r0[PlayTabType.LIVE.ordinal()] = 1;     // Catch: NoSuchFieldError -> L7
        L9:
            r0[PlayTabType.PARTY.ordinal()] = 2;     // Catch: NoSuchFieldError -> L8
        L5:
            a = r0;
        }
    }

    public static final class c extends RecyclerView.q {
        final /* synthetic */ ChannelTabNotifyExperiment a;

        c(ChannelTabNotifyExperiment r1) {
            this.a = r1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.q
        public void onScrollStateChanged(@NotNull RecyclerView r3, int r4) {
            Intrinsics.checkNotNullParameter(r3, "recyclerView");
            if (r4 != 1) goto L5;
            ChannelTabNotifyExperiment.g0(this.a, true);
        L5:
            super.onScrollStateChanged(r3, r4);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.q
        public void onScrolled(@NotNull RecyclerView r2, int r3, int r4) {
            Intrinsics.checkNotNullParameter(r2, "recyclerView");
            super.onScrolled(r2, r3, r4);
            if (ChannelTabNotifyExperiment.X(this.a) == false) goto L14;
            if (ChannelTabNotifyExperiment.Y(this.a) == false) goto L14;
            ChannelTabNotifyExperiment.S(this.a);
            ChannelTabNotifyExperiment.c0(this.a, true);
            WeakReference r5 = ChannelTabNotifyExperiment.V(this.a);
            if (r5 == null) goto L30;
            com.yy.hiyo.growth.a r6 = (com.yy.hiyo.growth.a) r5.get();
            if (r6 == null) goto L31;
            RecyclerView r7 = r6.d();
            if (r7 == null) goto L32;
        L12:
            r7.removeOnScrollListener(this);
            return;
        L32:
            return;
        L31:
            return;
        L30:
            return;
        L14:
            if (ChannelTabNotifyExperiment.U(this.a) == (-1)) goto L34;
            WeakReference r8 = ChannelTabNotifyExperiment.V(this.a);
            boolean r9 = false;
            if (r8 == null) goto L22;
            com.yy.hiyo.growth.a r10 = (com.yy.hiyo.growth.a) r8.get();
            if (r10 == null) goto L22;
            if (r10.a(ChannelTabNotifyExperiment.U(this.a)) != true) goto L22;
            r9 = true;
        L22:
            if (r9 == false) goto L35;
            ChannelTabNotifyExperiment.S(this.a);
            ChannelTabNotifyExperiment.e0(this.a, true);
            ChannelTabNotifyExperiment.c0(this.a, true);
            WeakReference r11 = ChannelTabNotifyExperiment.V(this.a);
            if (r11 == null) goto L36;
            com.yy.hiyo.growth.a r12 = (com.yy.hiyo.growth.a) r11.get();
            if (r12 == null) goto L37;
            r7 = r12.d();
            if (r7 != null) goto L12;
            return;
        L37:
            return;
        L36:
            return;
        L35:
            return;
        }
    }

    public static final class d extends RecyclerView.i {
        final /* synthetic */ ChannelTabNotifyExperiment b;

        d(ChannelTabNotifyExperiment r1) {
            this.b = r1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public void onChanged() {
            if (ChannelTabNotifyExperiment.W(this.b) == true) goto L12;
            ChannelTabNotifyExperiment r0 = this.b;
            WeakReference r1 = ChannelTabNotifyExperiment.V(r0);
            if (r1 == null) goto L9;
            com.yy.hiyo.growth.a r2 = (com.yy.hiyo.growth.a) r1.get();
            if (r2 == null) goto L9;
            int r3 = r2.b();
        L10:
            ChannelTabNotifyExperiment.d0(r0, r3);
            return;
        L9:
            r3 = -1;
            goto L10
        }
    }

    @SourceDebugExtension
    public static final class e implements Runnable {
        final /* synthetic */ ChannelTabNotifyExperiment a;
        final /* synthetic */ boolean b;

        public e(ChannelTabNotifyExperiment r1, boolean r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Iterator r0 = ChannelTabNotifyExperiment.T(this.a).entrySet().iterator();
        L4:
            if (r0.hasNext() == false) goto L10;
            WeakReference r1 = (WeakReference) ((Map.Entry) r0.next()).getValue();
            if (r1 == null) goto L4;
            IFollowFloatView r2 = (IFollowFloatView) r1.get();
            if (r2 == null) goto L4;
            r2.gc(this.b);
            goto L4
        }
    }

    public static final class f extends CountDownTimer {
        final /* synthetic */ ChannelTabNotifyExperiment a;
        final /* synthetic */ h5.s b;

        f(ChannelTabNotifyExperiment r1, h5.s r2, long r3, long r5) {
            this.a = r1;
            this.b = r2;
            super(r3, r5);
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            ChannelTabNotifyExperiment.Z(this.a, this.b);
        }

        @Override // android.os.CountDownTimer
        public void onTick(long r1) {
        }
    }

    public static final class g extends CountDownTimer {
        final /* synthetic */ ChannelTabNotifyExperiment a;
        final /* synthetic */ h5.r b;

        g(ChannelTabNotifyExperiment r1, h5.r r2, long r3, long r5) {
            this.a = r1;
            this.b = r2;
            super(r3, r5);
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            ChannelTabNotifyExperiment.a0(this.a, this.b);
            h5 r0 = this.a.d();
            if (r0 == null) goto L10;
            h5.m r1 = r0.a();
            if (r1 == null) goto L11;
            h5.s r2 = r1.t();
            if (r2 == null) goto L12;
            ChannelTabNotifyExperiment.Z(this.a, r2);
            return;
        L12:
            return;
        L11:
            return;
        }

        @Override // android.os.CountDownTimer
        public void onTick(long r1) {
        }
    }

    public static final class h extends com.yy.hiyo.proto.callback.d<PullRedPointsRsp> {
        final /* synthetic */ ChannelTabNotifyExperiment d;

        h(ChannelTabNotifyExperiment r1) {
            this.d = r1;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r2, @Nullable String r3, int r4) {
            m.d("channelTabNotifyExperiment", "reportLogin failed,error:" + r3 + ",code:" + r4, new Object[0]);
            ChannelTabNotifyExperiment.f0(this.d, false);
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r4) {
            m.d("channelTabNotifyExperiment", "reportLogin failed,timeout!!", new Object[0]);
            ChannelTabNotifyExperiment.f0(this.d, false);
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(PullRedPointsRsp r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NotNull PullRedPointsRsp r2, long r3, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r2, CrashHianalyticsData.MESSAGE);
            super.l(r2, r3, r5);
            if (r.u(r3) == false) goto L5;
            ChannelTabNotifyExperiment.b0(this.d, r2);
        L5:
            ChannelTabNotifyExperiment.f0(this.d, false);
        }
    }

    static {
        A = new a(null);
    }

    public ChannelTabNotifyExperiment() {
        m("channelTabNotifyExperiment");
        L();
        this.x = -1;
        this.y = new HashMap();
    }

    public static final /* synthetic */ void S(ChannelTabNotifyExperiment r0) {
        r0.h0();
    }

    public static final /* synthetic */ HashMap T(ChannelTabNotifyExperiment r0) {
        return r0.y;
    }

    public static final /* synthetic */ int U(ChannelTabNotifyExperiment r0) {
        return r0.x;
    }

    public static final /* synthetic */ WeakReference V(ChannelTabNotifyExperiment r0) {
        return r0.r;
    }

    public static final /* synthetic */ boolean W(ChannelTabNotifyExperiment r0) {
        return r0.t;
    }

    public static final /* synthetic */ boolean X(ChannelTabNotifyExperiment r0) {
        return r0.n0();
    }

    public static final /* synthetic */ boolean Y(ChannelTabNotifyExperiment r0) {
        return r0.u;
    }

    public static final /* synthetic */ void Z(ChannelTabNotifyExperiment r0, h5.s r1) {
        r0.o0(r1);
    }

    public static final /* synthetic */ void a0(ChannelTabNotifyExperiment r0, h5.r r1) {
        r0.p0(r1);
    }

    public static final /* synthetic */ void b0(ChannelTabNotifyExperiment r0, PullRedPointsRsp r1) {
        r0.s0(r1);
    }

    public static final /* synthetic */ void c0(ChannelTabNotifyExperiment r0, boolean r1) {
        r0.t = r1;
    }

    public static final /* synthetic */ void d0(ChannelTabNotifyExperiment r0, int r1) {
        r0.x = r1;
    }

    public static final /* synthetic */ void e0(ChannelTabNotifyExperiment r0, boolean r1) {
        r0.o = r1;
    }

    public static final /* synthetic */ void f0(ChannelTabNotifyExperiment r0, boolean r1) {
        r0.m = r1;
    }

    public static final /* synthetic */ void g0(ChannelTabNotifyExperiment r0, boolean r1) {
        r0.u = r1;
    }

    private final void h0() {
        CountDownTimer r0 = this.w;
        if (r0 == null) goto L5;
        r0.cancel();
    L5:
        this.w = null;
        com.yy.hiyo.growth.panel.a r1 = this.v;
        if (r1 == null) goto L8;
        com.yy.hiyo.growth.panel.a.u(r1, false, 1, null);
    L8:
        this.v = null;
    }

    private final h5.d i0() {
        h5 r0 = d();
        if (r0 == null) goto L7;
        h5.m r1 = r0.a();
        if (r1 == null) goto L7;
        return r1.d();
    L7:
        return null;
    }

    private final PlayTabType j0() {
        RecentChannelAccessModel.RecentChannelAccessData r0 = RecentChannelAccessModel.a.d();
        if (r0.getLiveActiveDays() <= r0.getPartyActiveDays()) goto L6;
        return PlayTabType.LIVE;
    L6:
        return PlayTabType.PARTY;
    }

    private final void k0(Message r4) {
        Object r5 = r4.obj;
        if ((r5 instanceof IFollowFloatView) == false) goto L6;
        Intrinsics.f(r5, "null cannot be cast to non-null type com.yy.hiyo.channel.module.recommend.base.widget.IFollowFloatView");
        IFollowFloatView r6 = (IFollowFloatView) r5;
        this.y.put(r6.getViewTag(), new WeakReference(r6));
        return;
    }

    private final void l0(Message r2) {
        Object r3 = r2.obj;
        if ((r3 instanceof com.yy.hiyo.growth.a) == false) goto L13;
        this.r = new WeakReference(r3);
        if (this.o == false) goto L7;
        return;
    L7:
        RecyclerView r4 = ((com.yy.hiyo.growth.a) r3).d();
        r4.addOnScrollListener(new c(this));
        if (n0() == true) goto L14;
        RecyclerView.Adapter r5 = r4.getAdapter();
        if (r5 == null) goto L15;
        r5.registerAdapterDataObserver(new d(this));
        return;
    L15:
        return;
    L14:
        return;
    }

    private final void m0(PlayTabType r2) {
        if (r2 == null) goto L6;
        int r3 = b.a[r2.ordinal()];
        return;
    }

    private final boolean n0() {
        h5 r0 = d();
        boolean r1 = true;
        if (r0 == null) goto L11;
        h5.m r2 = r0.a();
        if (r2 == null) goto L11;
        h5.s r3 = r2.t();
        if (r3 == null) goto L11;
        if (r3.a() != true) goto L11;
    L12:
        m.l("channelTabNotifyExperiment", "IS show live " + r1, new Object[0]);
        return r1;
    L11:
        r1 = false;
        goto L12
    }

    private final void o0(h5.s r11) {
        long r0 = com.yy.appbase.account.a.a().getLong("GROWTH_PARTY_LIVE_GUIDE_LAST_SHOW_TIME", 0);
        long r2 = System.currentTimeMillis();
        m.l("channelTabNotifyExperiment", "the live panel lastShowTime " + r0 + ", currentTime " + r2 + ", the config time is " + r11.b() + " hour", new Object[0]);
        if (r2 < (r0 + ((r11.b() * ((long) BuildConfig.VERSION_CODE)) * ((long) 1000)))) goto L19;
        WeakReference<com.yy.hiyo.growth.a> r1 = this.r;
        if (r1 == null) goto L11;
        com.yy.hiyo.growth.a r3 = r1.get();
        if (r3 == null) goto L11;
        if (r3.c() == true) goto L11;
        boolean r4 = true;
    L12:
        if (r4 == false) goto L19;
        WeakReference<com.yy.hiyo.growth.a> r5 = this.r;
        if (r5 == null) goto L19;
        com.yy.hiyo.growth.a r6 = r5.get();
        if (r6 == null) goto L19;
        r6.e(1);
    L11:
        r4 = false;
    L19:
        if (this.u == false) goto L21;
        return;
    L21:
        if (n0() == false) goto L29;
        this.o = false;
        if (this.p == false) goto L30;
        int r7 = this.q;
        if (r7 >= 1) goto L31;
        this.q = r7 + 1;
        t0();
        return;
    L31:
        return;
    L30:
        return;
    }

    private final void p0(h5.r r9) {
        long r0 = com.yy.appbase.account.a.a().getLong("GROWTH_PARTY_GUIDE_LAST_SHOW_TIME", 0);
        if (System.currentTimeMillis() < (r0 + ((r9.a() * ((long) BuildConfig.VERSION_CODE)) * ((long) 1000)))) goto L18;
        WeakReference<com.yy.hiyo.growth.a> r1 = this.r;
        if (r1 == null) goto L11;
        com.yy.hiyo.growth.a r2 = r1.get();
        if (r2 == null) goto L11;
        if (r2.c() == true) goto L11;
        boolean r3 = true;
    L12:
        if (r3 == false) goto L18;
        WeakReference<com.yy.hiyo.growth.a> r4 = this.r;
        if (r4 == null) goto L18;
        com.yy.hiyo.growth.a r5 = r4.get();
        if (r5 == null) goto L18;
        r5.e(0);
    L11:
        r3 = false;
    L18:
        this.o = false;
        if (this.p == false) goto L24;
        int r6 = this.q;
        if (r6 >= 1) goto L25;
        this.q = r6 + 1;
        t0();
        return;
    L25:
        return;
    }

    private final void q0(boolean r4) {
        u.X(new e(this, r4), 0);
    }

    private final void r0() {
        if (this.n != null) goto L5;
        this.n = i0();
    L5:
        h5.d r0 = this.n;
        if (r0 == null) goto L10;
        Intrinsics.e(r0);
        if (r0.a() < 0) goto L10;
        h5.d r1 = this.n;
        Intrinsics.e(r1);
        int r2 = r1.a();
    L12:
        if ((System.currentTimeMillis() - this.l) >= (r2 * 1000)) goto L14;
        boolean r3 = true;
    L15:
        if (r3 == false) goto L17;
        return;
    L17:
        this.l = System.currentTimeMillis();
        u0();
        return;
    L14:
        r3 = false;
    L10:
        r2 = 30;
        goto L12
    }

    private final void s0(PullRedPointsRsp r7) {
        Long r0 = r7.red_point.uid;
        if (Intrinsics.c(r0, this.z) == false) goto L5;
        return;
    L5:
        this.z = r0;
        Boolean r1 = r7.is_blank;
        Intrinsics.checkNotNullExpressionValue(r1, "message.is_blank");
        boolean r2 = false;
        if (r1.booleanValue() == false) goto L8;
    L16:
        if (r2 == false) goto L19;
        q0(r2);
        j0();
        return;
    L19:
        return;
    L8:
        if (r0 == null) goto L14;
        if (r0.longValue() == 0) goto L16;
    L14:
        if (r7.red_point == null) goto L16;
        r2 = true;
        goto L16
    }

    private final void t0() {
        if (n0() == false) goto L18;
        h5 r0 = d();
        if (r0 == null) goto L30;
        h5.m r1 = r0.a();
        if (r1 == null) goto L32;
        h5.s r6 = r1.t();
        if (r6 != null) goto L11;
        return;
    L11:
        if (this.o == false) goto L13;
        return;
    L13:
        if (r6.c() <= 0) goto L31;
        this.o = true;
        CountDownTimer r2 = new f(this, r6, r6.c(), r6.c());
    L16:
        this.w = r2;
        r2.start();
        return;
    L31:
        return;
    L32:
        return;
    L30:
        return;
    L18:
        h5 r3 = d();
        if (r3 == null) goto L35;
        h5.m r4 = r3.a();
        if (r4 == null) goto L36;
        h5.r r7 = r4.o();
        if (r7 != null) goto L25;
        return;
    L25:
        if (this.o == false) goto L27;
        return;
    L27:
        if (r7.b() <= 0) goto L39;
        this.o = true;
        r2 = new g(this, r7, r7.b(), r7.b());
        goto L16
    L39:
        return;
    L36:
        return;
    }

    private final void u0() {
        if (this.m == false) goto L5;
        return;
    L5:
        this.m = true;
        PullRedPointsReq r0 = new PullRedPointsReq.Builder().build();
        r.o().M(r0, new h(this));
    }

    @Override // com.yy.appbase.growth.AbsExperiment
    public void E(@NotNull Message r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.MSG);
        int r0 = r3.what;
        if (r0 != l.C) goto L6;
        r0();
        return;
    L6:
        if (r0 != l.k0) goto L9;
        l0(r3);
        return;
    L9:
        if (r0 != com.yy.hiyo.channel.module.recommend.base.b.e) goto L12;
        k0(r3);
        return;
    L12:
        if (r0 != com.yy.hiyo.channel.module.recommend.base.b.i) goto L18;
        q0(false);
        return;
    }

    @Override // com.yy.appbase.growth.AbsExperiment
    @Nullable
    public Object F(@NotNull Message r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.MSG);
        if (r2.what == l.H) goto L5;
        return null;
    L5:
        return Boolean.TRUE;
    }

    @Override // com.yy.appbase.growth.AbsExperiment
    public void G(@NotNull y r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.NOTIFICATION);
    }

    @Override // com.yy.appbase.growth.AbsExperiment
    protected void H(@Nullable String r1, @Nullable String r2, @Nullable PlayTabType r3, @Nullable PlayTabType r4) {
        super.H(r1, r2, r3, r4);
        if (r3 != null) goto L6;
        if (r1 != null) goto L6;
        boolean r5 = true;
    L7:
        this.p = r5;
        if (r4 != PlayTabType.TODAY) goto L10;
        t0();
    L11:
        this.s = r4;
        m0(r4);
        return;
    L10:
        h0();
    L6:
        r5 = false;
        goto L7
    }

    @Override // com.yy.appbase.growth.AbsExperiment
    protected void I() {
        Q();
    }

    @Override // com.yy.appbase.growth.AbsExperiment
    protected void J(@Nullable String r2, @Nullable String r3, @Nullable PageType r4, @Nullable PageType r5) {
        super.J(r2, r3, r4, r5);
        if (w() == true) goto L5;
    L7:
        h0();
        return;
    L5:
        if (com.yy.appbase.account.b.n() <= 0) goto L7;
        r0();
        goto L7
    }
}
