package kmm.com.hummer.im._internals.mq;

import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kmm.com.hummer.im._internals.proto.ImProto;
import kmm.com.hummer.im.service.MQService;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.z;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class d implements MQService, MQService.a, kmm.com.hummer.im._internals.shared.h {

    @NotNull
    public static final a h = null;

    @NotNull
    private final HashSet<MQService.c> a;

    @Nullable
    private String b;
    private boolean c;

    @Nullable
    private Integer d;

    @Nullable
    private kmm.com.hummer.im.service.a.d e;

    @NotNull
    private MQService.FetchStrategy f;

    @NotNull
    private final List<MQService.b> g;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @Metadata
    public static final class b implements kmm.com.hummer.im._internals.bridge.i {
        final /* synthetic */ d a;
        final /* synthetic */ MQService.c b;

        b(d r1, MQService.c r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // kmm.com.hummer.im._internals.bridge.i
        public void run() {
            d.z(this.a, this.b);
            Integer r0 = d.B(this.a);
            if (r0 == null) goto L14;
            int r2 = 1;
            if (r0.intValue() <= 1) goto L19;
            int r1 = r0.intValue();
        L7:
            if (r2 >= r1) goto L20;
            MQService.c r3 = this.b;
            if ((r3 instanceof w) == false) goto L13;
            MQService.c r4 = d.y(this.a, r3, r2);
            if (r4 == null) goto L13;
            d.z(this.a, r4);
        L13:
            r2 = r2 + 1;
            goto L7
        L20:
            return;
        L19:
            return;
        }
    }

    @Metadata
    public static final class c implements kmm.com.hummer.im._internals.bridge.i {
        final /* synthetic */ d a;

        c(d r1) {
            this.a = r1;
        }

        @Override // kmm.com.hummer.im._internals.bridge.i
        public void run() {
            d.G(this.a);
        }
    }

    /* JADX INFO: renamed from: kmm.com.hummer.im._internals.mq.d$d, reason: collision with other inner class name */
    @Metadata
    public static final class C2766d implements kmm.com.hummer.im.model.completion.d<Integer> {
        final /* synthetic */ d a;

        C2766d(d r1) {
            this.a = r1;
        }

        public void a(int r4) {
            kmm.com.hummer.im._internals.bridge.h.d("MQSVC", kmm.com.hummer.im._internals.log.trace.a.f.a("openService").e("GetQueueConfig success, result: " + r4));
            d.I(this.a, Integer.valueOf(r4));
            if (r4 <= 1) goto L8;
            Iterator r5 = kotlin.collections.r.U0(d.D(this.a)).iterator();
        L6:
            if (r5.hasNext() == false) goto L10;
            d.x(this.a, (MQService.c) r5.next());
            goto L6
        L10:
            return;
        }

        @Override // kmm.com.hummer.im.model.completion.d
        public /* bridge */ /* synthetic */ void onSuccess(Integer r1) {
            a(r1.intValue());
        }
    }

    @Metadata
    public static final class e implements kmm.com.hummer.im.model.completion.b {
        final /* synthetic */ d a;

        e(d r1) {
            this.a = r1;
        }

        @Override // kmm.com.hummer.im.model.completion.b
        public void a(@NotNull kmm.com.hummer.im.f r4) {
            Intrinsics.checkNotNullParameter(r4, "error");
            kmm.com.hummer.im._internals.bridge.h.d("MQSVC", kmm.com.hummer.im._internals.log.trace.a.f.a("openService").e("GetQueueConfig fail").c("error", r4));
            d.I(this.a, null);
        }
    }

    @Metadata
    public static final class f implements kmm.com.hummer.im.service.a.d {
        final /* synthetic */ d a;

        @Metadata
        public static final class a implements kmm.com.hummer.im._internals.bridge.i {
            final /* synthetic */ d a;

            a(d r1) {
                this.a = r1;
            }

            @Override // kmm.com.hummer.im._internals.bridge.i
            public void run() {
                kmm.com.hummer.im._internals.bridge.h.e("MQSVC", kmm.com.hummer.im._internals.log.trace.a.f.a("onChannelConnected"));
                d.H(this.a, true);
                d.F(this.a);
            }
        }

        @Metadata
        public static final class b implements kmm.com.hummer.im._internals.bridge.i {
            final /* synthetic */ d a;

            b(d r1) {
                this.a = r1;
            }

            @Override // kmm.com.hummer.im._internals.bridge.i
            public void run() {
                kmm.com.hummer.im._internals.bridge.h.e("MQSVC", kmm.com.hummer.im._internals.log.trace.a.f.a("onChannelDisconnected"));
                d.H(this.a, false);
            }
        }

        f(d r1) {
            this.a = r1;
        }

        @Override // kmm.com.hummer.im.service.a.d
        public void a() {
        }

        @Override // kmm.com.hummer.im.service.a.d
        public void b() {
            kmm.com.hummer.im._internals.bridge.f.a.f().c(new a(this.a));
        }

        @Override // kmm.com.hummer.im.service.a.d
        public void onChannelDisconnected() {
            kmm.com.hummer.im._internals.bridge.f.a.f().c(new b(this.a));
        }
    }

    @Metadata
    public static final class g implements kmm.com.hummer.im._internals.bridge.i {
        final /* synthetic */ d a;
        final /* synthetic */ MQService.c b;

        g(d r1, MQService.c r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // kmm.com.hummer.im._internals.bridge.i
        public void run() {
            d.A(this.a, this.b);
            Integer r0 = d.B(this.a);
            if (r0 == null) goto L14;
            int r2 = 1;
            if (r0.intValue() <= 1) goto L19;
            int r1 = r0.intValue();
        L7:
            if (r2 >= r1) goto L20;
            MQService.c r3 = this.b;
            if ((r3 instanceof w) == false) goto L13;
            MQService.c r4 = d.y(this.a, r3, r2);
            if (r4 == null) goto L13;
            d.A(this.a, r4);
        L13:
            r2 = r2 + 1;
            goto L7
        L20:
            return;
        L19:
            return;
        }
    }

    @Metadata
    public static final class h implements kmm.com.hummer.im.model.completion.c {
        h() {
        }

        @Override // kmm.com.hummer.im.model.completion.c
        public void onSuccess() {
            kmm.com.hummer.im._internals.log.trace.a r0 = kmm.com.hummer.im._internals.log.trace.a.f.a("reportUserRegion").e("success");
            kmm.com.hummer.im.d r1 = kmm.com.hummer.im.d.a;
            kmm.com.hummer.im._internals.bridge.h.d("MQSVC", r0.c("user", r1.u()).c("region", r1.v()));
        }
    }

    @Metadata
    public static final class i implements kmm.com.hummer.im.model.completion.b {
        final /* synthetic */ d a;

        @Metadata
        public static final class a implements kmm.com.hummer.im._internals.bridge.i {
            final /* synthetic */ d a;

            a(d r1) {
                this.a = r1;
            }

            @Override // kmm.com.hummer.im._internals.bridge.i
            public void run() {
                d.G(this.a);
            }
        }

        i(d r1) {
            this.a = r1;
        }

        @Override // kmm.com.hummer.im.model.completion.b
        public void a(@NotNull kmm.com.hummer.im.f r6) {
            Intrinsics.checkNotNullParameter(r6, "error");
            kmm.com.hummer.im._internals.log.trace.a r1 = kmm.com.hummer.im._internals.log.trace.a.f.a("reportUserRegion").e("failed");
            kmm.com.hummer.im.d r2 = kmm.com.hummer.im.d.a;
            kmm.com.hummer.im._internals.log.trace.a r3 = r1.c("user", r2.u());
            Object r4 = r2.v();
            if (r4 != null) goto L5;
            r4 = "null";
        L5:
            kmm.com.hummer.im._internals.bridge.h.b("MQSVC", r3.c("region", r4).c("error", r6));
            kmm.com.hummer.im._internals.bridge.f.a.f().a(300000, new a(this.a));
        }
    }

    @Metadata
    public static final class j implements kmm.com.hummer.im._internals.bridge.i {
        final /* synthetic */ String a;
        final /* synthetic */ d b;
        final /* synthetic */ long c;

        j(String r1, d r2, long r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // kmm.com.hummer.im._internals.bridge.i
        public void run() {
            if (kmm.com.hummer.im._internals.d.a.a(this.a, d.C(this.b)) == true) goto L6;
            return;
        L6:
            if (d.E(this.b) == false) goto L11;
            Iterator r0 = d.D(this.b).iterator();
        L9:
            if (r0.hasNext() == false) goto L11;
            ((MQService.c) r0.next()).a(this.b);
        L11:
            kmm.com.hummer.im._internals.bridge.f.a.f().a(this.c, this);
        }
    }

    static {
        h = new a(null);
    }

    public d() {
        this.a = new HashSet();
        this.f = MQService.FetchStrategy.Continuously;
        this.g = new ArrayList();
    }

    public static final /* synthetic */ void A(d r0, MQService.c r1) {
        r0.N(r1);
    }

    public static final /* synthetic */ Integer B(d r0) {
        return r0.d;
    }

    public static final /* synthetic */ String C(d r0) {
        return r0.b;
    }

    public static final /* synthetic */ HashSet D(d r0) {
        return r0.a;
    }

    public static final /* synthetic */ boolean E(d r0) {
        return r0.c;
    }

    public static final /* synthetic */ void F(d r0) {
        r0.Q();
    }

    public static final /* synthetic */ void G(d r0) {
        r0.T();
    }

    public static final /* synthetic */ void H(d r0, boolean r1) {
        r0.c = r1;
    }

    public static final /* synthetic */ void I(d r0, Integer r1) {
        r0.d = r1;
    }

    private final void J(MQService.c r4) {
        Integer r0 = this.d;
        if (r0 == null) goto L12;
        int r1 = r0.intValue();
        int r2 = 1;
    L5:
        if (r2 >= r1) goto L17;
        if ((r4 instanceof w) == false) goto L11;
        MQService.c r3 = K(r4, r2);
        if (r3 == null) goto L11;
        L(r3);
    L11:
        r2 = r2 + 1;
        goto L5
    L17:
        return;
    }

    private final MQService.c K(MQService.c r12, int r13) {
        w r14 = (w) r12;
        if ((r14.u() instanceof w.c) == false) goto L6;
        w.c r15 = (w.c) r14.u();
        return new w(new w.c(r13, r15.s(), r15.g(), r15.a()));
    L6:
        if ((r14.u() instanceof w.d) == false) goto L8;
        w.b r16 = r14.u();
        w.d r1 = (w.d) r16;
        return new w(new w.d(r1.s(), r1.u(), r16.m(), r16.g(), r13, r16.a()));
    L8:
        return null;
    }

    private final void L(MQService.c r5) {
        kmm.com.hummer.im._internals.log.trace.a.C2753a r0 = kmm.com.hummer.im._internals.log.trace.a.f;
        kmm.com.hummer.im._internals.bridge.h.a("MQSVC", r0.a("addSource").c("source", r5));
        if (this.a.contains(r5) == false) goto L6;
        kmm.com.hummer.im._internals.bridge.h.e("MQSVC", r0.a("addSource").c("Duplicate source", r5));
        return;
    L6:
        this.a.add(r5);
        if (P() == false) goto L10;
        r5.b(this);
        return;
    }

    private final void M(kmm.com.hummer.im.model.completion.f r3) {
        Iterator<MQService.c> r0 = this.a.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().b(this);
        goto L4
    L6:
        U();
        kmm.com.hummer.im.model.completion.a.d(r3);
    }

    private final void N(MQService.c r3) {
        kmm.com.hummer.im._internals.bridge.h.a("MQSVC", kmm.com.hummer.im._internals.log.trace.a.f.a("removeSource").c("source", r3));
        MQService.c r4 = O(r3);
        if (P() == false) goto L5;
        r4.stop();
    L5:
        this.a.remove(r4);
    }

    private final MQService.c O(MQService.c r4) {
        Iterator<MQService.c> r0 = this.a.iterator();
    L4:
        if (r0.hasNext() == false) goto L9;
        MQService.c r1 = r0.next();
        if (Intrinsics.c(r1, r4) == false) goto L4;
        Intrinsics.checkNotNullExpressionValue(r1, "s");
        return r1;
    L9:
        return r4;
    }

    private final boolean P() {
        if (this.b == null) goto L5;
        return true;
    L5:
        return false;
    }

    private final void Q() {
        Iterator<MQService.c> r0 = this.a.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().c(this);
        goto L4
    }

    private final void R(ImProto.c r9, w r10, boolean r11, long r12) {
        Iterator<MQService.b> r0 = this.g.iterator();
    L4:
        if (r0.hasNext() == false) goto L10;
        r0.next().k(r9, r10, r11, r12);     // Catch: Exception -> L8
    L8:
        e = move-exception;
        kmm.com.hummer.im._internals.bridge.h.b("MQSVC", kmm.com.hummer.im._internals.log.trace.a.f.a("parseMsg").e("Parsing failed").c(RemoteMessageConst.MessageBody.MSG, r9).c("exception", e));
        goto L4
    }

    private final void S() {
        kmm.com.hummer.im.service.a.d r0 = this.e;
        if (r0 == null) goto L6;
        kmm.com.hummer.im._internals.bridge.h.b("MQServiceImpl", kmm.com.hummer.im._internals.log.trace.a.f.a("prepareChannel").c("channelStateListener exception", r0));
        return;
    L6:
        this.c = true;
        f r1 = new f(this);
        kmm.com.hummer.im.service.a r2 = (kmm.com.hummer.im.service.a) kmm.com.hummer.im._internals.bridge.k.a.b(z.b(kmm.com.hummer.im.service.a.class));
        if (r2 == null) goto L9;
        r2.q(r1);
    L9:
        this.e = r1;
    }

    private final void T() {
        kmm.com.hummer.im._internals.bridge.h.d("MQSVC", kmm.com.hummer.im._internals.log.trace.a.f.a("reportUserRegion").e("start"));
        kmm.com.hummer.im.service.a r0 = (kmm.com.hummer.im.service.a) kmm.com.hummer.im._internals.bridge.k.a.b(z.b(kmm.com.hummer.im.service.a.class));
        if (r0 == null) goto L6;
        r0.r(new u(new kmm.com.hummer.im.model.completion.f().m(new h()).l(new i(this))));
        return;
    }

    private final void U() {
        j r1 = new j(this.b, this, 10000);
        kmm.com.hummer.im._internals.bridge.f.a.f().a(10000, r1);
    }

    private final boolean V(MQService.c r3) {
        Iterator<MQService.c> r0 = this.a.iterator();
    L4:
        if (r0.hasNext() == false) goto L9;
        if (Intrinsics.c(r0.next(), r3) == false) goto L4;
        return true;
    L9:
        return false;
    }

    private final void W() {
        kmm.com.hummer.im.service.a.d r0 = this.e;
        if (r0 == null) goto L7;
        kmm.com.hummer.im.service.a r1 = (kmm.com.hummer.im.service.a) kmm.com.hummer.im._internals.bridge.k.a.b(z.b(kmm.com.hummer.im.service.a.class));
        if (r1 == null) goto L7;
        r1.j(r0);
    L7:
        this.e = null;
        this.c = false;
    }

    public static final /* synthetic */ void x(d r0, MQService.c r1) {
        r0.J(r1);
    }

    public static final /* synthetic */ MQService.c y(d r0, MQService.c r1, int r2) {
        return r0.K(r1, r2);
    }

    public static final /* synthetic */ void z(d r0, MQService.c r1) {
        r0.L(r1);
    }

    @Override // kmm.com.hummer.im.service.MQService.a
    public void a(@NotNull List<ImProto.c> r8, @NotNull w r9, boolean r10, long r11) {
        Intrinsics.checkNotNullParameter(r8, "messages");
        Intrinsics.checkNotNullParameter(r9, "fromSource");
        if (V(r9) == true) goto L6;
        kmm.com.hummer.im._internals.bridge.h.d("MQSVC", kmm.com.hummer.im._internals.log.trace.a.f.a("dispatch").e("interrupt dispatch for source disappear"));
        return;
    L6:
        Iterator<ImProto.c> r12 = r8.iterator();
    L8:
        if (r12.hasNext() == false) goto L10;
        R(r12.next(), r9, r10, r11);
        goto L8
    }

    @Override // kmm.com.hummer.im.service.MQService
    @NotNull
    public MQService.FetchStrategy b() {
        return this.f;
    }

    @Override // kmm.com.hummer.im._internals.shared.h
    @NotNull
    public kotlin.reflect.c<? extends Object>[] d() {
        return new kotlin.reflect.c[]{z.b(kmm.com.hummer.im.service.a.class)};
    }

    @Override // kmm.com.hummer.im._internals.shared.h
    public void f() {
        if (this.b != null) goto L6;
        kmm.com.hummer.im._internals.bridge.h.e("MQSVC", kmm.com.hummer.im._internals.log.trace.a.f.a("openService").e("在服务已关闭状态下调用了closeService方法"));
        return;
    L6:
        kmm.com.hummer.im.model.id.e r0 = kmm.com.hummer.im.d.a.u();
        if (r0 != null) goto L9;
    L17:
        this.b = null;
        return;
    L9:
        if (r0.c() == true) goto L17;
        Iterator<MQService.c> r1 = this.a.iterator();
    L13:
        if (r1.hasNext() == false) goto L15;
        r1.next().stop();
        goto L13
    L15:
        W();
        this.b = null;
    }

    @Override // kmm.com.hummer.im._internals.shared.h
    @NotNull
    public kotlin.reflect.c<? extends Object>[] g() {
        return new kotlin.reflect.c[]{z.b(kmm.com.hummer.im._internals.services.user.a.class), z.b(kmm.com.hummer.im._internals.bridge.j.class)};
    }

    @Override // kmm.com.hummer.im._internals.shared.h
    public void h() {
    }

    @Override // kmm.com.hummer.im.service.MQService
    public void k(@NotNull MQService.c r3) {
        Intrinsics.checkNotNullParameter(r3, "source");
        kmm.com.hummer.im._internals.bridge.f.a.f().c(new b(this, r3));
    }

    @Override // kmm.com.hummer.im.service.MQService
    public void m(@NotNull MQService.b r2) {
        Intrinsics.checkNotNullParameter(r2, "parser");
        this.g.add(r2);
    }

    @Override // kmm.com.hummer.im.service.MQService
    public void o(@NotNull MQService.c r3) {
        Intrinsics.checkNotNullParameter(r3, "source");
        kmm.com.hummer.im._internals.bridge.f.a.f().c(new g(this, r3));
    }

    @Override // kmm.com.hummer.im.service.MQService
    public void p(@NotNull MQService.FetchStrategy r2) {
        Intrinsics.checkNotNullParameter(r2, "strategy");
        this.f = r2;
    }

    @Override // kmm.com.hummer.im._internals.shared.h
    public void s(@NotNull kmm.com.hummer.im.model.completion.f r6) {
        Intrinsics.checkNotNullParameter(r6, "completion");
        if (this.b == null) goto L6;
        kmm.com.hummer.im._internals.bridge.h.e("MQSVC", kmm.com.hummer.im._internals.log.trace.a.f.a("openService").e("The openService method was called while the service was running"));
        return;
    L6:
        this.b = kmm.com.hummer.im._internals.bridge.n.a.a();
        kmm.com.hummer.im.d r0 = kmm.com.hummer.im.d.a;
        kmm.com.hummer.im.model.id.e r3 = r0.u();
        if (r3 != null) goto L11;
        kmm.com.hummer.im._internals.bridge.h.e("MQSVC", kmm.com.hummer.im._internals.log.trace.a.f.a("openService").e("Unable to obtain user information and unable to start service"));
        kmm.com.hummer.im.model.completion.a.a(r6, new kmm.com.hummer.im.f(1011, "Unable to obtain user information and unable to start service"));
        return;
    L11:
        if (r3.c() == false) goto L14;
        kmm.com.hummer.im.model.completion.a.d(r6);
        return;
    L14:
        S();
        if (r0.v() == null) goto L17;
        kmm.com.hummer.im._internals.bridge.f.a.f().c(new c(this));
    L17:
        kmm.com.hummer.im.service.a r1 = (kmm.com.hummer.im.service.a) kmm.com.hummer.im._internals.bridge.k.a.b(z.b(kmm.com.hummer.im.service.a.class));
        if (r1 == null) goto L20;
        r1.r(new n(new kmm.com.hummer.im.model.completion.g().f(new C2766d(this)).e(new e(this))));
    L20:
        M(r6);
    }

    @Override // kmm.com.hummer.im._internals.shared.h
    @Nullable
    public kotlin.reflect.c<? extends Object>[] v() {
        return null;
    }
}
