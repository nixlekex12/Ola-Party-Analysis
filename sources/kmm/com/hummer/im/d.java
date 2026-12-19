package kmm.com.hummer.im;

import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kmm.com.hummer.im._internals.bridge.k;
import kmm.com.hummer.im._internals.bridge.l;
import kmm.com.hummer.im.service.MQService;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.z;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class d {

    @NotNull
    public static final d a = null;

    @Nullable
    private static Long b;

    @NotNull
    private static State c;

    @Nullable
    private static kmm.com.hummer.im.model.id.e d;

    @Nullable
    private static kmm.com.hummer.im._internals.e e;

    @NotNull
    private static final HashSet<Object> f = null;

    @NotNull
    private static final HashSet<kmm.com.hummer.im.g> g = null;

    @NotNull
    private static final HashSet<Object> h = null;

    @NotNull
    private static String i;

    @Nullable
    private static Set<String> j;

    @NotNull
    private static final kmm.com.hummer.im.service.a.e k = null;

    @Metadata
    public static final class a implements kmm.com.hummer.im.service.a.e {
        a() {
        }
    }

    @Metadata
    public static final class b implements kmm.com.hummer.im._internals.bridge.i {
        final /* synthetic */ kmm.com.hummer.im.g a;

        b(kmm.com.hummer.im.g r1) {
            this.a = r1;
        }

        @Override // kmm.com.hummer.im._internals.bridge.i
        public void run() {
            d.c().add(this.a);
            kmm.com.hummer.im._internals.bridge.h.a("HUMER", kmm.com.hummer.im._internals.log.trace.a.f.a("addStateListener").c("size", Integer.valueOf(d.c().size())));
            d.i(d.a, null);
        }
    }

    @Metadata
    public static final class c implements kmm.com.hummer.im._internals.bridge.i {
        final /* synthetic */ kmm.com.hummer.im.model.completion.f a;

        c(kmm.com.hummer.im.model.completion.f r1) {
            this.a = r1;
        }

        @Override // kmm.com.hummer.im._internals.bridge.i
        public void run() {
            if (d.e() == State.Opened) goto L6;
            kmm.com.hummer.im._internals.bridge.h.e("HUMER", kmm.com.hummer.im._internals.log.trace.a.f.a("close").e("Miss-match closing"));
            kmm.com.hummer.im.model.completion.a.a(this.a, new kmm.com.hummer.im.f(1011, "Miss-match closing"));
            return;
        L6:
            kmm.com.hummer.im._internals.log.trace.a.C2753a r0 = kmm.com.hummer.im._internals.log.trace.a.f;
            kmm.com.hummer.im._internals.bridge.h.d("HUMER", r0.a("close"));
            d r1 = d.a;
            d.i(r1, State.Closing);
            k r4 = k.a;
            kmm.com.hummer.im.service.a r5 = (kmm.com.hummer.im.service.a) r4.b(z.b(kmm.com.hummer.im.service.a.class));
            if (r5 == null) goto L9;
            r5.l(d.g());
        L9:
            r4.a();
            d.i(r1, State.Closed);
            d.k(null);
            d.l(null);
            kmm.com.hummer.im.model.completion.a.d(this.a);
            kmm.com.hummer.im._internals.bridge.h.d("HUMER", r0.a("close").e("finish"));
        }
    }

    /* JADX INFO: renamed from: kmm.com.hummer.im.d$d, reason: collision with other inner class name */
    @Metadata
    public static final class C2781d implements kmm.com.hummer.im._internals.bridge.i {
        C2781d() {
        }

        @Override // kmm.com.hummer.im._internals.bridge.i
        public void run() {
            d.l(null);
            d.k(null);
            d.i(d.a, State.Closed);
        }
    }

    @Metadata
    public static final class e implements kmm.com.hummer.im._internals.bridge.i {
        e() {
        }

        @Override // kmm.com.hummer.im._internals.bridge.i
        public void run() {
            d.i(d.a, State.Opened);
            Set<String> r0 = d.f();
            if (r0 == null) goto L7;
            kmm.com.hummer.im._internals.services.user.a r1 = (kmm.com.hummer.im._internals.services.user.a) k.a.b(z.b(kmm.com.hummer.im._internals.services.user.a.class));
            if (r1 == null) goto L7;
            r1.a(r0, null);
        L7:
            kmm.com.hummer.im._internals.bridge.h.d("HUMER", kmm.com.hummer.im._internals.log.trace.a.f.a("open").e("finish"));
        }
    }

    @Metadata
    public static final class f implements kmm.com.hummer.im._internals.bridge.i {
        final /* synthetic */ long a;
        final /* synthetic */ String b;

        f(long r1, String r3) {
            this.a = r1;
            this.b = r3;
        }

        @Override // kmm.com.hummer.im._internals.bridge.i
        public void run() {
            if (d.b(d.a) == false) goto L6;
            kmm.com.hummer.im._internals.bridge.h.b("HMR", kmm.com.hummer.im._internals.log.trace.a.f.a("init").c("Hummer already been initialized!", ""));
            return;
        L6:
            d.j(Long.valueOf(this.a));
            d.n(this.b);
            k r0 = k.a;
            if (r0.b(z.b(kmm.com.hummer.im.service.a.class)) != null) goto L10;
            kmm.com.hummer.im._internals.bridge.h.b("HMR", kmm.com.hummer.im._internals.log.trace.a.f.a("init").c("Hummer channel not been initialized!", ""));
            l.a("ChannelInitException", 0, 10);
            return;
        L10:
            r0.c();
            d.m(State.Closed);
        }
    }

    @Metadata
    public static final class g implements kmm.com.hummer.im.service.a.InterfaceC2784a {
        g() {
        }
    }

    @Metadata
    public static final class h implements kmm.com.hummer.im._internals.bridge.i {
        final /* synthetic */ State a;
        final /* synthetic */ State b;

        h(State r1, State r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // kmm.com.hummer.im._internals.bridge.i
        public void run() {
            Iterator r0 = d.c().iterator();
        L4:
            if (r0.hasNext() == false) goto L6;
            ((kmm.com.hummer.im.g) r0.next()).a(this.a, this.b);
            goto L4
        }
    }

    @Metadata
    public static final class i implements kmm.com.hummer.im._internals.bridge.i {
        final /* synthetic */ long a;
        final /* synthetic */ kmm.com.hummer.im.model.completion.f b;
        final /* synthetic */ MQService.FetchStrategy c;
        final /* synthetic */ String d;
        final /* synthetic */ String e;
        final /* synthetic */ Set<String> f;

        i(long r1, kmm.com.hummer.im.model.completion.f r3, MQService.FetchStrategy r4, String r5, String r6, Set<String> r7) {
            this.a = r1;
            this.b = r3;
            this.c = r4;
            this.d = r5;
            this.e = r6;
            this.f = r7;
        }

        @Override // kmm.com.hummer.im._internals.bridge.i
        public void run() {
            if (d.e() == State.Closed) goto L7;
            kmm.com.hummer.im._internals.bridge.h.e("HUMER", kmm.com.hummer.im._internals.log.trace.a.f.a("open").e("用户上下文重入").c("currentUID", d.d()).c("requestUID", Long.valueOf(this.a)));
            kmm.com.hummer.im.model.completion.a.a(this.b, new kmm.com.hummer.im.f(1011, "Replicated HMR.open"));
            return;
        L7:
            if (this.c == null) goto L11;
            MQService r0 = (MQService) k.a.b(z.b(MQService.class));
            if (r0 == null) goto L11;
            r0.p(this.c);
        L11:
            kmm.com.hummer.im.service.a r1 = (kmm.com.hummer.im.service.a) k.a.b(z.b(kmm.com.hummer.im.service.a.class));
            if (r1 == null) goto L15;
            r1.c(d.g());
        L15:
            if (this.d.length() <= 0) goto L17;
            boolean r2 = true;
        L18:
            if (r2 == false) goto L20;
            d.a.I(this.d, null);
        L20:
            d r3 = d.a;
            d.h(r3);
            d.a(r3, this.a, this.e, this.f, this.b);
            return;
        L17:
            r2 = false;
            goto L18
        }
    }

    @Metadata
    public static final class j implements kmm.com.hummer.im._internals.bridge.i {
        final /* synthetic */ kmm.com.hummer.im.g a;

        j(kmm.com.hummer.im.g r1) {
            this.a = r1;
        }

        @Override // kmm.com.hummer.im._internals.bridge.i
        public void run() {
            d.c().remove(this.a);
            kmm.com.hummer.im._internals.bridge.h.a("HUMER", kmm.com.hummer.im._internals.log.trace.a.f.a("removeStateListener").c("size", Integer.valueOf(d.c().size())));
        }
    }

    static {
        a = new d();
        c = State.Unavailable;
        f = new HashSet();
        g = new HashSet();
        h = new HashSet();
        i = "";
        k = new a();
    }

    private d() {
    }

    private final void A() {
        kmm.com.hummer.im.service.a r0 = (kmm.com.hummer.im.service.a) k.a.b(z.b(kmm.com.hummer.im.service.a.class));
        if (r0 == null) goto L6;
        r0.w(new g());
        return;
    }

    private final void E(State r3, State r4) {
        kmm.com.hummer.im._internals.bridge.f.a.c().b(new h(r3, r4));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void G(d r10, long r11, String r13, MQService.FetchStrategy r14, Set r15, String r16, kmm.com.hummer.im.a r17, int r18, Object r19) {
        if ((r18 & 4) == 0) goto L5;
        MQService.FetchStrategy r6 = null;
    L7:
        if ((r18 & 8) == 0) goto L9;
        Set r7 = null;
    L11:
        if ((r18 & 16) == 0) goto L13;
        String r8 = "";
    L14:
        r10.F(r11, r13, r6, r7, r8, r17);
        return;
    L13:
        r8 = r16;
        goto L14
    L9:
        r7 = r15;
        goto L11
    L5:
        r6 = r14;
        goto L7
    }

    private final void H() {
        if (t() == true) goto L6;
        kmm.com.hummer.im._internals.bridge.h.b("HMR", "Hummer.init has to be called before acquiring it's services.");
        return;
    }

    private final void K(State r2) {
        State r0 = c;
        if (r2 == null) goto L5;
        c = r2;
    L5:
        E(r0, c);
    }

    public static final /* synthetic */ void a(d r0, long r1, String r3, Set r4, kmm.com.hummer.im.model.completion.f r5) {
        r0.r(r1, r3, r4, r5);
    }

    public static final /* synthetic */ boolean b(d r0) {
        return r0.t();
    }

    public static final /* synthetic */ HashSet c() {
        return g;
    }

    public static final /* synthetic */ kmm.com.hummer.im.model.id.e d() {
        return d;
    }

    public static final /* synthetic */ State e() {
        return c;
    }

    public static final /* synthetic */ Set f() {
        return j;
    }

    public static final /* synthetic */ kmm.com.hummer.im.service.a.e g() {
        return k;
    }

    public static final /* synthetic */ void h(d r0) {
        r0.A();
    }

    public static final /* synthetic */ void i(d r0, State r1) {
        r0.K(r1);
    }

    public static final /* synthetic */ void j(Long r0) {
        b = r0;
    }

    public static final /* synthetic */ void k(kmm.com.hummer.im.model.id.e r0) {
        d = r0;
    }

    public static final /* synthetic */ void l(kmm.com.hummer.im._internals.e r0) {
        e = r0;
    }

    public static final /* synthetic */ void m(State r0) {
        c = r0;
    }

    public static final /* synthetic */ void n(String r0) {
        i = r0;
    }

    private final boolean p() {
        if (k.a.b(z.b(kmm.com.hummer.im.service.a.class)) != null) goto L6;
        kmm.com.hummer.im._internals.bridge.h.d("HUMER", kmm.com.hummer.im._internals.log.trace.a.f.a("checkChannelServiceAvailable").e("channel service not ready"));
        return true;
    L6:
        return false;
    }

    private final void r(long r4, String r6, Set<String> r7, kmm.com.hummer.im.model.completion.f r8) {
        kmm.com.hummer.im._internals.bridge.h.d("HUMER", kmm.com.hummer.im._internals.log.trace.a.f.a("open").e("open sdk").c("uid", Long.valueOf(r4)));
        K(State.Opening);
        d = new kmm.com.hummer.im.model.id.e(r4);
        if (r6 != null) goto L5;
    L8:
        boolean r5 = true;
    L9:
        if (r5 == true) goto L11;
        e = kmm.com.hummer.im._internals.e.d.b(r6);
    L11:
        j = r7;
        r8.h(new C2781d()).i(new e());
        k.a.d(r8);
        return;
    L5:
        if (r6.length() == 0) goto L8;
        r5 = false;
        goto L9
    }

    private final boolean t() {
        if (b == null) goto L5;
    L8:
        return true;
    L5:
        if (c != State.Unavailable) goto L8;
        return false;
    }

    @Nullable
    public final MQService.FetchStrategy B() {
        return null;
    }

    public final boolean C(@Nullable kmm.com.hummer.im.model.id.d r3) {
        return kmm.com.hummer.im.model.id.d.b.a(d, r3);
    }

    public final boolean D() {
        kmm.com.hummer.im.model.id.e r0 = d;
        if (c != State.Opened) goto L8;
        if (r0 == null) goto L8;
        if (r0.c() == true) goto L8;
        return true;
    L8:
        return false;
    }

    public final void F(long r11, @Nullable String r13, @Nullable MQService.FetchStrategy r14, @Nullable Set<String> r15, @NotNull String r16, @Nullable kmm.com.hummer.im.a r17) {
        Intrinsics.checkNotNullParameter(r16, "token");
        H();
        kmm.com.hummer.im.model.completion.f r4 = new kmm.com.hummer.im.model.completion.f(r17);
        kmm.com.hummer.im._internals.bridge.f.a.f().c(new i(r11, r4, r14, r16, r13, r15));
    }

    public final void I(@NotNull String r4, @Nullable kmm.com.hummer.im.a r5) {
        Intrinsics.checkNotNullParameter(r4, "token");
        kmm.com.hummer.im.model.completion.f r0 = new kmm.com.hummer.im.model.completion.f(r5);
        if (p() == false) goto L5;
        kmm.com.hummer.im.f r6 = new kmm.com.hummer.im.f(1001, "channel service not ready");
        kmm.com.hummer.im._internals.bridge.h.b("HUMER", "refreshToken | " + r6);
        kmm.com.hummer.im.model.completion.a.a(r0, r6);
    L5:
        kmm.com.hummer.im.service.a r7 = (kmm.com.hummer.im.service.a) k.a.b(z.b(kmm.com.hummer.im.service.a.class));
        if (r7 == null) goto L9;
        r7.u(r4, r0);
        return;
    }

    public final void J(@NotNull kmm.com.hummer.im.g r3) {
        Intrinsics.checkNotNullParameter(r3, "listener");
        kmm.com.hummer.im._internals.bridge.f.a.f().c(new j(r3));
    }

    public final void o(@NotNull kmm.com.hummer.im.g r3) {
        Intrinsics.checkNotNullParameter(r3, "listener");
        kmm.com.hummer.im._internals.bridge.f.a.f().c(new b(r3));
    }

    public final void q(@Nullable kmm.com.hummer.im.a r3) {
        H();
        kmm.com.hummer.im.model.completion.f r0 = new kmm.com.hummer.im.model.completion.f(r3);
        kmm.com.hummer.im._internals.bridge.f.a.f().c(new c(r0));
    }

    @Nullable
    public final Long s() {
        return b;
    }

    @Nullable
    public final kmm.com.hummer.im.model.id.e u() {
        return d;
    }

    @Nullable
    public final kmm.com.hummer.im._internals.e v() {
        return e;
    }

    @NotNull
    public final State w() {
        return c;
    }

    @NotNull
    public final List<String> x() {
        Set<String> r0 = j;
        if (r0 == null) goto L7;
        List<String> r1 = r.U0(r0);
        if (r1 == null) goto L7;
        return r1;
    L7:
        return r.m();
    }

    @NotNull
    public final String y() {
        return i;
    }

    public final void z(long r3, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, "version");
        kmm.com.hummer.im._internals.bridge.f.a.f().b(new f(r3, r5));
    }
}
