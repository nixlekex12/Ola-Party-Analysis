package kmm.com.hummer.im._internals.mq;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.inmobi.commons.core.configs.CrashConfig;
import java.util.ArrayList;
import java.util.Iterator;
import kmm.com.hummer.im._internals.proto.ImProto;
import kmm.com.hummer.im._internals.proto.x0;
import kmm.com.hummer.im._internals.proto.y0;
import kmm.com.hummer.im.service.MQService;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.z;
import kotlin.random.Random;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class w implements MQService.c {

    @NotNull
    public static final a g = null;

    @NotNull
    private final b a;

    @Nullable
    private Long b;

    @Nullable
    private Long c;
    private boolean d;

    @NotNull
    private final Random.Default e;

    @Nullable
    private Long f;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @Metadata
    public interface b {

        @Metadata
        public interface a {
            void a(long r1, @Nullable ImProto.c r3, long r4);
        }

        long a();

        void b(@NotNull a r1);

        void c(@NotNull kmm.com.hummer.im.model.completion.g<Long> r1);

        @Nullable
        Integer d();

        void e(@NotNull ImProto.c r1);

        boolean f();

        @Nullable
        MQService.FetchStrategy g();

        @NotNull
        kmm.com.hummer.im.service.a.c h(long r1, boolean r3, @NotNull kmm.com.hummer.im.model.completion.g<kmm.com.hummer.im._internals.services.mq.d> r4);

        void i(@NotNull ImProto.c r1);

        @Nullable
        Long j();

        void k(long r1, boolean r3);

        void l(@NotNull kmm.com.hummer.im.model.completion.g<Long> r1);

        @Nullable
        String m();

        @NotNull
        String name();

        void stop();
    }

    @Metadata
    public static final class c implements b {
        private final int a;

        @Nullable
        private final String b;

        @Nullable
        private kmm.com.hummer.im.service.a.b c;

        @Nullable
        private final MQService.FetchStrategy d;
        private final long e;

        @Nullable
        private Long f;

        @Nullable
        private Integer g;
        private long h;
        private boolean i;

        @Metadata
        public static final class a implements kmm.com.hummer.im.model.completion.d<Long> {
            final /* synthetic */ kmm.com.hummer.im.model.completion.g<Long> a;

            a(kmm.com.hummer.im.model.completion.g<Long> r1) {
                this.a = r1;
            }

            public void a(long r2) {
                kmm.com.hummer.im.model.completion.a.e(this.a, Long.valueOf(r2));
            }

            @Override // kmm.com.hummer.im.model.completion.d
            public /* bridge */ /* synthetic */ void onSuccess(Long r3) {
                a(r3.longValue());
            }
        }

        @Metadata
        public static final class b implements kmm.com.hummer.im.model.completion.b {
            final /* synthetic */ kmm.com.hummer.im.model.completion.g<Long> a;
            final /* synthetic */ c b;
            final /* synthetic */ int c;
            final /* synthetic */ int d;
            final /* synthetic */ String e;

            @Metadata
            public static final class a implements kmm.com.hummer.im._internals.bridge.i {
                final /* synthetic */ c a;
                final /* synthetic */ int b;
                final /* synthetic */ int c;
                final /* synthetic */ String d;
                final /* synthetic */ kmm.com.hummer.im.model.completion.g<Long> e;

                a(c r1, int r2, int r3, String r4, kmm.com.hummer.im.model.completion.g<Long> r5) {
                    this.a = r1;
                    this.b = r2;
                    this.c = r3;
                    this.d = r4;
                    this.e = r5;
                }

                @Override // kmm.com.hummer.im._internals.bridge.i
                public void run() {
                    c.n(this.a, this.b - 1, this.c, this.d, this.e);
                }
            }

            b(kmm.com.hummer.im.model.completion.g<Long> r1, c r2, int r3, int r4, String r5) {
                this.a = r1;
                this.b = r2;
                this.c = r3;
                this.d = r4;
                this.e = r5;
            }

            @Override // kmm.com.hummer.im.model.completion.b
            public void a(@NotNull kmm.com.hummer.im.f r10) {
                Intrinsics.checkNotNullParameter(r10, "error");
                if (r10.a == 1005) goto L5;
                kmm.com.hummer.im.model.completion.a.b(this.a, r10);
                return;
            L5:
                kmm.com.hummer.im._internals.bridge.f.a.f().a(3000, new a(this.b, this.c, this.d, this.e, this.a));
            }
        }

        /* JADX INFO: renamed from: kmm.com.hummer.im._internals.mq.w$c$c, reason: collision with other inner class name */
        @Metadata
        public static final class C2767c implements kmm.com.hummer.im.model.completion.d<Long> {
            final /* synthetic */ kmm.com.hummer.im.model.completion.g<Long> a;

            C2767c(kmm.com.hummer.im.model.completion.g<Long> r1) {
                this.a = r1;
            }

            public void a(long r2) {
                kmm.com.hummer.im.model.completion.a.e(this.a, Long.valueOf(r2));
            }

            @Override // kmm.com.hummer.im.model.completion.d
            public /* bridge */ /* synthetic */ void onSuccess(Long r3) {
                a(r3.longValue());
            }
        }

        @Metadata
        public static final class d implements kmm.com.hummer.im.model.completion.b {
            final /* synthetic */ kmm.com.hummer.im.model.completion.g<Long> a;
            final /* synthetic */ c b;
            final /* synthetic */ int c;
            final /* synthetic */ int d;
            final /* synthetic */ String e;

            @Metadata
            public static final class a implements kmm.com.hummer.im._internals.bridge.i {
                final /* synthetic */ c a;
                final /* synthetic */ int b;
                final /* synthetic */ int c;
                final /* synthetic */ String d;
                final /* synthetic */ kmm.com.hummer.im.model.completion.g<Long> e;

                a(c r1, int r2, int r3, String r4, kmm.com.hummer.im.model.completion.g<Long> r5) {
                    this.a = r1;
                    this.b = r2;
                    this.c = r3;
                    this.d = r4;
                    this.e = r5;
                }

                @Override // kmm.com.hummer.im._internals.bridge.i
                public void run() {
                    c.o(this.a, this.b, this.c - 1, this.d, this.e);
                }
            }

            d(kmm.com.hummer.im.model.completion.g<Long> r1, c r2, int r3, int r4, String r5) {
                this.a = r1;
                this.b = r2;
                this.c = r3;
                this.d = r4;
                this.e = r5;
            }

            @Override // kmm.com.hummer.im.model.completion.b
            public void a(@NotNull kmm.com.hummer.im.f r10) {
                Intrinsics.checkNotNullParameter(r10, "error");
                if (r10.a == 1005) goto L5;
                kmm.com.hummer.im.model.completion.a.b(this.a, r10);
                return;
            L5:
                kmm.com.hummer.im._internals.bridge.f.a.f().a(3000, new a(this.b, this.c, this.d, this.e, this.a));
            }
        }

        @Metadata
        public static final class e implements kmm.com.hummer.im.service.a.b {
            final /* synthetic */ c a;
            final /* synthetic */ b.a b;

            @Metadata
            public static final class a implements kmm.com.hummer.im._internals.bridge.i {
                final /* synthetic */ e a;
                final /* synthetic */ byte[] b;

                a(e r1, byte[] r2) {
                    this.a = r1;
                    this.b = r2;
                }

                @Override // kmm.com.hummer.im._internals.bridge.i
                public void run() {
                    e.b(this.a, this.b);
                }
            }

            e(c r1, b.a r2) {
                this.a = r1;
                this.b = r2;
            }

            public static final /* synthetic */ void b(e r0, byte[] r1) {
                r0.c(r1);
            }

            private final void c(byte[] r10) {
                y0 r11 = y0.Companion.a().b(r10).a();     // Catch: Throwable -> L22
                if (r11.a().length() <= 0) goto L6;
                boolean r1 = true;
            L7:
                if (r1 == false) goto L16;
                kmm.com.hummer.im._internals.e r2 = kmm.com.hummer.im.d.a.v();     // Catch: Throwable -> L22
                if (r2 != null) goto L12;
                kmm.com.hummer.im._internals.bridge.h.e(this.a.name(), kmm.com.hummer.im._internals.log.trace.a.f.a("handleNotify").e("localEnv is null"));     // Catch: Throwable -> L22
                return;
            L12:
                String r3 = r2.d() + '_' + r2.c() + '_' + r2.b();     // Catch: Throwable -> L22
                String r4 = r11.b() + '_' + r11.a() + '_' + kmm.com.hummer.im._internals.e.d.a(r11.d());     // Catch: Throwable -> L22
                if (kmm.com.hummer.im._internals.d.a.a(r4, r3) == true) goto L16;
                kmm.com.hummer.im._internals.bridge.h.d(this.a.name(), kmm.com.hummer.im._internals.log.trace.a.f.a("handleNotify").e("ignored because of different env").c("localEnv", r3).c("notifyEnv", r4));     // Catch: Throwable -> L22
                return;
            L16:
                kmm.com.hummer.im._internals.d r5 = kmm.com.hummer.im._internals.d.a;     // Catch: Throwable -> L22
                if (r5.a(this.a.s(), r11.f()) == true) goto L19;
                return;
            L19:
                if (r5.a(Integer.valueOf(this.a.r()), Integer.valueOf(r11.c())) == false) goto L27;
                kmm.com.hummer.im._internals.bridge.h.d(this.a.name(), kmm.com.hummer.im._internals.log.trace.a.f.a("handleNotify").e("end").c("topic", r11.f()).c("seq", Long.valueOf(r11.e())).c("queue", Integer.valueOf(r11.c())));     // Catch: Throwable -> L22
                this.b.a(0, null, r11.e());     // Catch: Throwable -> L22
                return;
            L27:
                return;
            L6:
                r1 = false;
            L22:
                th = move-exception;
                kmm.com.hummer.im._internals.bridge.h.b(this.a.name(), kmm.com.hummer.im._internals.log.trace.a.f.a("handleNotify").e("Failed parsing IMPushMsgRequest").c("Exception", th));
            }

            @Override // kmm.com.hummer.im.service.a.b
            public void a(@NotNull String r2, @NotNull String r3, @NotNull byte[] r4) {
                Intrinsics.checkNotNullParameter(r2, "serviceName");
                Intrinsics.checkNotNullParameter(r3, "functionName");
                Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
                if (Intrinsics.c("service_api_gateway/cim.proto.PushService.IMPushMsg", r2 + '/' + r3) == true) goto L5;
                return;
            L5:
                kmm.com.hummer.im._internals.bridge.f.a.f().c(new a(this, r4));
            }

            @NotNull
            public String toString() {
                return this.a.name();
            }
        }

        @Metadata
        public static final class f implements kmm.com.hummer.im._internals.bridge.i {
            final /* synthetic */ c a;
            final /* synthetic */ long b;
            final /* synthetic */ boolean c;

            f(c r1, long r2, boolean r4) {
                this.a = r1;
                this.b = r2;
                this.c = r4;
            }

            @Override // kmm.com.hummer.im._internals.bridge.i
            public void run() {
                kmm.com.hummer.im._internals.bridge.j.a.m(this.a, this.b);
                String r0 = this.a.name();
                kmm.com.hummer.im._internals.log.trace.a r1 = kmm.com.hummer.im._internals.log.trace.a.f.a("storeSeq").e("End -> " + this.b);
                if (this.c == false) goto L5;
                String r2 = "Yes";
            L6:
                kmm.com.hummer.im._internals.bridge.h.d(r0, r1.c("isForce", r2));
                return;
            L5:
                r2 = "No";
                goto L6
            }
        }

        public c(int r1, @Nullable String r2, @Nullable MQService.FetchStrategy r3, long r4) {
            this.a = r1;
            if (r2 != null) goto L5;
            r2 = "";
        L5:
            this.b = r2;
            this.d = r3;
            if (r4 >= 1) goto L8;
            r4 = 900000;
        L8:
            this.e = r4;
        }

        @JvmOverloads
        public c(@Nullable String r7, @Nullable MQService.FetchStrategy r8) {
            this(0, r7, r8, 900000);
        }

        public /* synthetic */ c(String r1, MQService.FetchStrategy r2, int r3, DefaultConstructorMarker r4) {
            if ((r3 & 2) == 0) goto L5;
            r2 = null;
        L5:
            this(r1, r2);
        }

        public c(@Nullable String r7, @Nullable MQService.FetchStrategy r8, long r9) {
            this(0, r7, r8, r9);
        }

        public static final /* synthetic */ void n(c r0, int r1, int r2, String r3, kmm.com.hummer.im.model.completion.g r4) {
            r0.p(r1, r2, r3, r4);
        }

        public static final /* synthetic */ void o(c r0, int r1, int r2, String r3, kmm.com.hummer.im.model.completion.g r4) {
            r0.q(r1, r2, r3, r4);
        }

        private final void p(int r11, int r12, String r13, kmm.com.hummer.im.model.completion.g<Long> r14) {
            if (r11 > 0) goto L5;
            kmm.com.hummer.im.model.completion.a.b(r14, new kmm.com.hummer.im.f(1005, "Failed fetching seqId: " + r13));
            return;
        L5:
            kmm.com.hummer.im.service.a r0 = (kmm.com.hummer.im.service.a) kmm.com.hummer.im._internals.bridge.k.a.b(z.b(kmm.com.hummer.im.service.a.class));
            if (r0 == null) goto L9;
            r0.r(new kmm.com.hummer.im._internals.mq.j(r12, r13, new kmm.com.hummer.im.model.completion.g().f(new a(r14)).e(new b(r14, this, r11, r12, r13))));
            return;
        }

        private final void q(int r11, int r12, String r13, kmm.com.hummer.im.model.completion.g<Long> r14) {
            if (r11 > 0) goto L5;
            kmm.com.hummer.im.model.completion.a.b(r14, new kmm.com.hummer.im.f(1005, "Failed fetching seqId: " + r13));
            return;
        L5:
            kmm.com.hummer.im.service.a r0 = (kmm.com.hummer.im.service.a) kmm.com.hummer.im._internals.bridge.k.a.b(z.b(kmm.com.hummer.im.service.a.class));
            if (r0 == null) goto L9;
            r0.r(new kmm.com.hummer.im._internals.mq.k(r12, r13, new kmm.com.hummer.im.model.completion.g().f(new C2767c(r14)).e(new d(r14, this, r12, r11, r13))));
            return;
        }

        @Override // kmm.com.hummer.im._internals.mq.w.b
        public long a() {
            return this.e;
        }

        @Override // kmm.com.hummer.im._internals.mq.w.b
        public void b(@NotNull b.a r4) {
            Intrinsics.checkNotNullParameter(r4, "notifyHandler");
            kmm.com.hummer.im._internals.bridge.h.a(name(), kmm.com.hummer.im._internals.log.trace.a.f.a("handleNotify").e("start"));
            e r0 = new e(this, r4);
            this.c = r0;
            kmm.com.hummer.im.service.a r5 = (kmm.com.hummer.im.service.a) kmm.com.hummer.im._internals.bridge.k.a.b(z.b(kmm.com.hummer.im.service.a.class));
            if (r5 == null) goto L6;
            r5.n(r0);
            return;
        }

        @Override // kmm.com.hummer.im._internals.mq.w.b
        public void c(@NotNull kmm.com.hummer.im.model.completion.g<Long> r4) {
            Intrinsics.checkNotNullParameter(r4, "completion");
            p(3, this.a, this.b, r4);
        }

        @Override // kmm.com.hummer.im._internals.mq.w.b
        @Nullable
        public Integer d() {
            return this.g;
        }

        @Override // kmm.com.hummer.im._internals.mq.w.b
        public void e(@NotNull ImProto.c r11) {
            Intrinsics.checkNotNullParameter(r11, RemoteMessageConst.MessageBody.MSG);
            kmm.com.hummer.im.service.a r0 = (kmm.com.hummer.im.service.a) kmm.com.hummer.im._internals.bridge.k.a.b(z.b(kmm.com.hummer.im.service.a.class));
            if (r0 == null) goto L6;
            r0.r(new kmm.com.hummer.im._internals.mq.g(this.b, this.h, r11.h(), 0, null));
            return;
        }

        public boolean equals(@Nullable Object r4) {
            if (this != r4) goto L6;
            return true;
        L6:
            if (r4 != null) goto L8;
            return false;
        L8:
            if ((r4 instanceof c) == false) goto L16;
            c r5 = (c) r4;
            if (this.a == r5.a) goto L14;
            return false;
        L14:
            return Intrinsics.c(this.b, r5.b);
        L16:
            return false;
        }

        @Override // kmm.com.hummer.im._internals.mq.w.b
        public boolean f() {
            return this.i;
        }

        @Override // kmm.com.hummer.im._internals.mq.w.b
        @Nullable
        public MQService.FetchStrategy g() {
            return this.d;
        }

        @Override // kmm.com.hummer.im._internals.mq.w.b
        @NotNull
        public kmm.com.hummer.im.service.a.c h(long r11, boolean r13, @NotNull kmm.com.hummer.im.model.completion.g<kmm.com.hummer.im._internals.services.mq.d> r14) {
            Intrinsics.checkNotNullParameter(r14, "completion");
            return new kmm.com.hummer.im._internals.mq.p(this.a, this.b, r13, r11, CrashConfig.DEFAULT_MAX_NO_OF_LINES, null, r14);
        }

        public int hashCode() {
            int r0 = this.a * 31;
            String r1 = this.b;
            if (r1 == null) goto L5;
            int r2 = r1.hashCode();
        L7:
            return r0 + r2;
        L5:
            r2 = 0;
            goto L7
        }

        @Override // kmm.com.hummer.im._internals.mq.w.b
        public void i(@NotNull ImProto.c r3) {
            Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.MSG);
            this.f = Long.valueOf(r3.i());
            this.g = Integer.valueOf(r3.d());
            this.h = r3.h();
        }

        @Override // kmm.com.hummer.im._internals.mq.w.b
        @Nullable
        public Long j() {
            return this.f;
        }

        @Override // kmm.com.hummer.im._internals.mq.w.b
        public void k(long r10, boolean r12) {
            kmm.com.hummer.im._internals.bridge.f.a.e().c(new f(this, r10, r12));
            if (g() != MQService.FetchStrategy.IgnoreBefore) goto L5;
            return;
        L5:
            kmm.com.hummer.im.service.a r0 = (kmm.com.hummer.im.service.a) kmm.com.hummer.im._internals.bridge.k.a.b(z.b(kmm.com.hummer.im.service.a.class));
            if (r0 == null) goto L9;
            r0.r(new s(this.a, this.b, r10, r12, null));
            return;
        }

        @Override // kmm.com.hummer.im._internals.mq.w.b
        public void l(@NotNull kmm.com.hummer.im.model.completion.g<Long> r4) {
            Intrinsics.checkNotNullParameter(r4, "completion");
            q(3, this.a, this.b, r4);
        }

        @Override // kmm.com.hummer.im._internals.mq.w.b
        @Nullable
        public String m() {
            return null;
        }

        @Override // kmm.com.hummer.im._internals.mq.w.b
        @NotNull
        public String name() {
            return "PS(" + this.a + ", " + this.b + ')';
        }

        public final int r() {
            return this.a;
        }

        @Nullable
        public final String s() {
            return this.b;
        }

        @Override // kmm.com.hummer.im._internals.mq.w.b
        public void stop() {
            kmm.com.hummer.im._internals.bridge.h.a(name(), kmm.com.hummer.im._internals.log.trace.a.f.a("stop"));
            kmm.com.hummer.im.service.a.b r0 = this.c;
            if (r0 == null) goto L8;
            kmm.com.hummer.im.service.a r1 = (kmm.com.hummer.im.service.a) kmm.com.hummer.im._internals.bridge.k.a.b(z.b(kmm.com.hummer.im.service.a.class));
            if (r1 == null) goto L9;
            r1.i(r0);
            return;
        L9:
            return;
        }
    }

    @Metadata
    public static final class d implements b {
        private final long a;
        private final int b;

        @Nullable
        private final String c;

        @Nullable
        private final String d;

        @Nullable
        private kmm.com.hummer.im.service.a.b e;

        @Nullable
        private final MQService.FetchStrategy f;
        private final long g;

        @Nullable
        private Long h;

        @Nullable
        private Integer i;
        private long j;
        private boolean k;

        @Metadata
        public static final class a implements kmm.com.hummer.im.model.completion.d<Long> {
            final /* synthetic */ kmm.com.hummer.im.model.completion.g<Long> a;

            a(kmm.com.hummer.im.model.completion.g<Long> r1) {
                this.a = r1;
            }

            public void a(long r2) {
                kmm.com.hummer.im.model.completion.a.e(this.a, Long.valueOf(r2));
            }

            @Override // kmm.com.hummer.im.model.completion.d
            public /* bridge */ /* synthetic */ void onSuccess(Long r3) {
                a(r3.longValue());
            }
        }

        @Metadata
        public static final class b implements kmm.com.hummer.im.model.completion.b {
            final /* synthetic */ kmm.com.hummer.im.model.completion.g<Long> a;
            final /* synthetic */ d b;
            final /* synthetic */ int c;
            final /* synthetic */ int d;
            final /* synthetic */ String e;

            @Metadata
            public static final class a implements kmm.com.hummer.im._internals.bridge.i {
                final /* synthetic */ d a;
                final /* synthetic */ int b;
                final /* synthetic */ int c;
                final /* synthetic */ String d;
                final /* synthetic */ kmm.com.hummer.im.model.completion.g<Long> e;

                a(d r1, int r2, int r3, String r4, kmm.com.hummer.im.model.completion.g<Long> r5) {
                    this.a = r1;
                    this.b = r2;
                    this.c = r3;
                    this.d = r4;
                    this.e = r5;
                }

                @Override // kmm.com.hummer.im._internals.bridge.i
                public void run() {
                    d.n(this.a, this.b - 1, this.c, this.d, this.e);
                }
            }

            b(kmm.com.hummer.im.model.completion.g<Long> r1, d r2, int r3, int r4, String r5) {
                this.a = r1;
                this.b = r2;
                this.c = r3;
                this.d = r4;
                this.e = r5;
            }

            @Override // kmm.com.hummer.im.model.completion.b
            public void a(@NotNull kmm.com.hummer.im.f r10) {
                Intrinsics.checkNotNullParameter(r10, "error");
                if (r10.a == 1005) goto L5;
                kmm.com.hummer.im.model.completion.a.b(this.a, r10);
                return;
            L5:
                kmm.com.hummer.im._internals.bridge.f.a.f().a(3000, new a(this.b, this.c, this.d, this.e, this.a));
            }
        }

        @Metadata
        public static final class c implements kmm.com.hummer.im.model.completion.d<Long> {
            final /* synthetic */ kmm.com.hummer.im.model.completion.g<Long> a;

            c(kmm.com.hummer.im.model.completion.g<Long> r1) {
                this.a = r1;
            }

            public void a(long r2) {
                kmm.com.hummer.im.model.completion.a.e(this.a, Long.valueOf(r2));
            }

            @Override // kmm.com.hummer.im.model.completion.d
            public /* bridge */ /* synthetic */ void onSuccess(Long r3) {
                a(r3.longValue());
            }
        }

        /* JADX INFO: renamed from: kmm.com.hummer.im._internals.mq.w$d$d, reason: collision with other inner class name */
        @Metadata
        public static final class C2768d implements kmm.com.hummer.im.model.completion.b {
            final /* synthetic */ kmm.com.hummer.im.model.completion.g<Long> a;
            final /* synthetic */ d b;
            final /* synthetic */ int c;

            /* JADX INFO: renamed from: kmm.com.hummer.im._internals.mq.w$d$d$a */
            @Metadata
            public static final class a implements kmm.com.hummer.im._internals.bridge.i {
                final /* synthetic */ d a;
                final /* synthetic */ int b;
                final /* synthetic */ kmm.com.hummer.im.model.completion.g<Long> c;

                a(d r1, int r2, kmm.com.hummer.im.model.completion.g<Long> r3) {
                    this.a = r1;
                    this.b = r2;
                    this.c = r3;
                }

                @Override // kmm.com.hummer.im._internals.bridge.i
                public void run() {
                    d r0 = this.a;
                    d.n(r0, this.b - 1, r0.t(), this.a.u(), this.c);
                }
            }

            C2768d(kmm.com.hummer.im.model.completion.g<Long> r1, d r2, int r3) {
                this.a = r1;
                this.b = r2;
                this.c = r3;
            }

            @Override // kmm.com.hummer.im.model.completion.b
            public void a(@NotNull kmm.com.hummer.im.f r7) {
                Intrinsics.checkNotNullParameter(r7, "error");
                if (r7.a == 1005) goto L5;
                kmm.com.hummer.im.model.completion.a.b(this.a, r7);
                return;
            L5:
                kmm.com.hummer.im._internals.bridge.f.a.f().a(3000, new a(this.b, this.c, this.a));
            }
        }

        @Metadata
        public static final class e implements kmm.com.hummer.im.model.completion.d<Long> {
            final /* synthetic */ kmm.com.hummer.im.model.completion.g<Long> a;

            e(kmm.com.hummer.im.model.completion.g<Long> r1) {
                this.a = r1;
            }

            public void a(long r2) {
                kmm.com.hummer.im.model.completion.a.e(this.a, Long.valueOf(r2));
            }

            @Override // kmm.com.hummer.im.model.completion.d
            public /* bridge */ /* synthetic */ void onSuccess(Long r3) {
                a(r3.longValue());
            }
        }

        @Metadata
        public static final class f implements kmm.com.hummer.im.model.completion.b {
            final /* synthetic */ kmm.com.hummer.im.model.completion.g<Long> a;
            final /* synthetic */ d b;
            final /* synthetic */ int c;
            final /* synthetic */ int d;
            final /* synthetic */ String e;

            @Metadata
            public static final class a implements kmm.com.hummer.im._internals.bridge.i {
                final /* synthetic */ d a;
                final /* synthetic */ int b;
                final /* synthetic */ int c;
                final /* synthetic */ String d;
                final /* synthetic */ kmm.com.hummer.im.model.completion.g<Long> e;

                a(d r1, int r2, int r3, String r4, kmm.com.hummer.im.model.completion.g<Long> r5) {
                    this.a = r1;
                    this.b = r2;
                    this.c = r3;
                    this.d = r4;
                    this.e = r5;
                }

                @Override // kmm.com.hummer.im._internals.bridge.i
                public void run() {
                    d.o(this.a, this.b - 1, this.c, this.d, this.e);
                }
            }

            f(kmm.com.hummer.im.model.completion.g<Long> r1, d r2, int r3, int r4, String r5) {
                this.a = r1;
                this.b = r2;
                this.c = r3;
                this.d = r4;
                this.e = r5;
            }

            @Override // kmm.com.hummer.im.model.completion.b
            public void a(@NotNull kmm.com.hummer.im.f r10) {
                Intrinsics.checkNotNullParameter(r10, "error");
                if (r10.a == 1005) goto L5;
                kmm.com.hummer.im.model.completion.a.b(this.a, r10);
                return;
            L5:
                kmm.com.hummer.im._internals.bridge.f.a.f().a(3000, new a(this.b, this.c, this.d, this.e, this.a));
            }
        }

        @Metadata
        public static final class g implements kmm.com.hummer.im.service.a.b {
            final /* synthetic */ d a;
            final /* synthetic */ b.a b;

            @Metadata
            public static final class a implements kmm.com.hummer.im._internals.bridge.i {
                final /* synthetic */ g a;
                final /* synthetic */ byte[] b;

                a(g r1, byte[] r2) {
                    this.a = r1;
                    this.b = r2;
                }

                @Override // kmm.com.hummer.im._internals.bridge.i
                public void run() {
                    g.b(this.a, this.b);
                }
            }

            g(d r1, b.a r2) {
                this.a = r1;
                this.b = r2;
            }

            public static final /* synthetic */ void b(g r0, byte[] r1) {
                r0.c(r1);
            }

            private final void c(byte[] r9) {
                x0 r10 = x0.Companion.a().b(r9).a();     // Catch: Throwable -> L27
                if (r10.a().length() <= 0) goto L6;
                boolean r0 = true;
            L7:
                if (r0 == false) goto L19;
                kmm.com.hummer.im._internals.e r1 = kmm.com.hummer.im.d.a.v();
                if (r1 != null) goto L12;
                kmm.com.hummer.im._internals.bridge.h.e(this.a.name(), kmm.com.hummer.im._internals.log.trace.a.f.a("onNotify").e("localEnv is null"));
                return;
            L12:
                StringBuilder r2 = new StringBuilder();
                r2.append(r1.d());
                r2.append('_');
                r2.append(r1.c());
                r2.append('_');
                String r4 = this.a.m();
                if (r4 != null) goto L15;
                r4 = r1.b();
            L15:
                r2.append(r4);
                String r3 = r2.toString();
                String r5 = r10.b() + '_' + r10.a() + '_' + kmm.com.hummer.im._internals.e.d.a(r10.g());
                if (kmm.com.hummer.im._internals.d.a.a(r5, r3) == true) goto L19;
                kmm.com.hummer.im._internals.bridge.h.d(this.a.name(), kmm.com.hummer.im._internals.log.trace.a.f.a("onNotify").e("Ignored becz of different env").c("localEnv", r3).c("notifyEnv", r5));
                return;
            L19:
                kmm.com.hummer.im._internals.d r6 = kmm.com.hummer.im._internals.d.a;
                if (r6.a(this.a.u(), r10.i()) == true) goto L22;
                return;
            L22:
                if (r6.a(Long.valueOf(this.a.s()), Long.valueOf(r10.c())) == true) goto L24;
                return;
            L24:
                if (r6.a(Integer.valueOf(this.a.t()), Integer.valueOf(r10.f())) == false) goto L34;
                kmm.com.hummer.im._internals.bridge.h.d(this.a.name(), kmm.com.hummer.im._internals.log.trace.a.f.a("onSSChanged").c("topic", r10.i()).c("group", Long.valueOf(r10.c())).c("seq", Long.valueOf(r10.h())).c("queue", Integer.valueOf(r10.f())));
                this.b.a(r10.e(), r10.d(), r10.h());
                return;
            L34:
                return;
            L6:
                r0 = false;
            L27:
                th = move-exception;
                kmm.com.hummer.im._internals.bridge.h.b(this.a.name(), kmm.com.hummer.im._internals.log.trace.a.f.a("handleNotify").e("Failed parsing IMPushGroupSysMsgRequest").c("Exception", th));
            }

            @Override // kmm.com.hummer.im.service.a.b
            public void a(@NotNull String r2, @NotNull String r3, @NotNull byte[] r4) {
                Intrinsics.checkNotNullParameter(r2, "serviceName");
                Intrinsics.checkNotNullParameter(r3, "functionName");
                Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
                if (Intrinsics.c("service_api_gateway/cim.proto.PushService.IMPushGroupSysMsg", r2 + '/' + r3) == true) goto L5;
                return;
            L5:
                kmm.com.hummer.im._internals.bridge.f.a.f().c(new a(this, r4));
            }

            @NotNull
            public String toString() {
                return this.a.name();
            }
        }

        @Metadata
        public static final class h implements kmm.com.hummer.im._internals.bridge.i {
            final /* synthetic */ d a;
            final /* synthetic */ long b;

            h(d r1, long r2) {
                this.a = r1;
                this.b = r2;
            }

            @Override // kmm.com.hummer.im._internals.bridge.i
            public void run() {
                kmm.com.hummer.im._internals.bridge.j.a.m(this.a, this.b);
            }
        }

        public d(long r10, @Nullable String r12) {
            this(r10, r12, null, null, 0, 900000);
        }

        public d(long r1, @Nullable String r3, @Nullable String r4, @Nullable MQService.FetchStrategy r5, int r6, long r7) {
            this.a = r1;
            if (r3 != null) goto L5;
            r3 = "";
        L5:
            this.c = r3;
            this.d = r4;
            this.f = r5;
            if (r7 >= 1) goto L8;
            r7 = 900000;
        L8:
            this.g = r7;
            this.b = r6;
        }

        public /* synthetic */ d(long r12, String r14, String r15, MQService.FetchStrategy r16, int r17, long r18, int r20, DefaultConstructorMarker r21) {
            if ((r20 & 4) == 0) goto L5;
            String r6 = null;
        L7:
            if ((r20 & 8) == 0) goto L9;
            MQService.FetchStrategy r7 = null;
        L11:
            if ((r20 & 16) == 0) goto L13;
            int r8 = 0;
        L15:
            if ((r20 & 32) == 0) goto L17;
            long r9 = 900000;
        L18:
            this(r12, r14, r6, r7, r8, r9);
            return;
        L17:
            r9 = r18;
            goto L18
        L13:
            r8 = r17;
            goto L15
        L9:
            r7 = r16;
            goto L11
        L5:
            r6 = r15;
            goto L7
        }

        public static final /* synthetic */ void n(d r0, int r1, int r2, String r3, kmm.com.hummer.im.model.completion.g r4) {
            r0.p(r1, r2, r3, r4);
        }

        public static final /* synthetic */ void o(d r0, int r1, int r2, String r3, kmm.com.hummer.im.model.completion.g r4) {
            r0.q(r1, r2, r3, r4);
        }

        private final void p(int r15, int r16, String r17, kmm.com.hummer.im.model.completion.g<Long> r18) {
            kmm.com.hummer.im._internals.bridge.h.a(name(), kmm.com.hummer.im._internals.log.trace.a.f.a("Shared fetchMaxSeqId"));
            if (r15 > 0) goto L6;
            kmm.com.hummer.im.model.completion.a.b(r18, new kmm.com.hummer.im.f(1005, "Shared Failed fetching maxSeqId: " + r17));
            return;
        L6:
            kmm.com.hummer.im._internals.mq.b.a.c().c(new kmm.com.hummer.im._internals.mq.l(r16, r17, this.a, m(), new kmm.com.hummer.im.model.completion.g().f(new a(r18)).e(new b(r18, this, r15, r16, r17))));
        }

        private final void q(int r15, int r16, String r17, kmm.com.hummer.im.model.completion.g<Long> r18) {
            kmm.com.hummer.im._internals.bridge.h.a(name(), kmm.com.hummer.im._internals.log.trace.a.f.a("Shared fetchSeqId"));
            if (r15 > 0) goto L6;
            kmm.com.hummer.im.model.completion.a.b(r18, new kmm.com.hummer.im.f(1005, "Shared Failed fetching seqId: " + r17));
            return;
        L6:
            kmm.com.hummer.im._internals.mq.b.a.e().c(new kmm.com.hummer.im._internals.mq.m(r16, r17, m(), this.a, new kmm.com.hummer.im.model.completion.g().f(new e(r18)).e(new f(r18, this, r15, r16, r17))));
        }

        private final String r() {
            return "hummer:" + kmm.com.hummer.im.d.a.s() + ':' + this.c + ':' + this.a;
        }

        @Override // kmm.com.hummer.im._internals.mq.w.b
        public long a() {
            return this.g;
        }

        @Override // kmm.com.hummer.im._internals.mq.w.b
        public void b(@NotNull b.a r4) {
            Intrinsics.checkNotNullParameter(r4, "notifyHandler");
            kmm.com.hummer.im._internals.bridge.h.a(name(), kmm.com.hummer.im._internals.log.trace.a.f.a("handleNotify").e("start"));
            g r0 = new g(this, r4);
            this.e = r0;
            kmm.com.hummer.im.service.a r5 = (kmm.com.hummer.im.service.a) kmm.com.hummer.im._internals.bridge.k.a.b(z.b(kmm.com.hummer.im.service.a.class));
            if (r5 == null) goto L5;
            r5.n(r0);
        L5:
            kmm.com.hummer.im._internals.mq.a.a.a().d(r(), true);
        }

        @Override // kmm.com.hummer.im._internals.mq.w.b
        public void c(@NotNull kmm.com.hummer.im.model.completion.g<Long> r10) {
            Intrinsics.checkNotNullParameter(r10, "completion");
            kmm.com.hummer.im._internals.bridge.h.a(name(), kmm.com.hummer.im._internals.log.trace.a.f.a("Shared fetchMaxSeqId"));
            kmm.com.hummer.im._internals.mq.l r0 = new kmm.com.hummer.im._internals.mq.l(this.b, this.c, this.a, m(), new kmm.com.hummer.im.model.completion.g().f(new c(r10)).e(new C2768d(r10, this, 3)));
            kmm.com.hummer.im._internals.mq.b.a.c().c(r0);
        }

        @Override // kmm.com.hummer.im._internals.mq.w.b
        @Nullable
        public Integer d() {
            return this.i;
        }

        @Override // kmm.com.hummer.im._internals.mq.w.b
        public void e(@NotNull ImProto.c r13) {
            Intrinsics.checkNotNullParameter(r13, RemoteMessageConst.MessageBody.MSG);
            kmm.com.hummer.im.service.a r0 = (kmm.com.hummer.im.service.a) kmm.com.hummer.im._internals.bridge.k.a.b(z.b(kmm.com.hummer.im.service.a.class));
            if (r0 == null) goto L6;
            r0.r(new kmm.com.hummer.im._internals.mq.f(this.a, this.c, this.j, r13.h(), 0, null));
            return;
        }

        public boolean equals(@Nullable Object r8) {
            if (this != r8) goto L6;
            return true;
        L6:
            if (r8 != null) goto L8;
        L35:
            return false;
        L8:
            if ((r8 instanceof d) == false) goto L35;
            d r9 = (d) r8;
            if (this.b == r9.b) goto L14;
            return false;
        L14:
            if (this.a == r9.a) goto L16;
            return false;
        L16:
            String r2 = this.c;
            if (r2 == null) goto L22;
            if (Intrinsics.c(r2, r9.c) == false) goto L23;
        L24:
            boolean r3 = false;
        L25:
            if (r3 == false) goto L28;
            return false;
        L28:
            if (m() == null) goto L31;
            return Intrinsics.c(m(), r9.m());
        L31:
            if (r9.m() == null) goto L37;
            return false;
        L37:
            return true;
        L23:
            r3 = true;
            goto L25
        L22:
            if (r9.c == null) goto L24;
            goto L23
        }

        @Override // kmm.com.hummer.im._internals.mq.w.b
        public boolean f() {
            return this.k;
        }

        @Override // kmm.com.hummer.im._internals.mq.w.b
        @Nullable
        public MQService.FetchStrategy g() {
            return this.f;
        }

        @Override // kmm.com.hummer.im._internals.mq.w.b
        @NotNull
        public kmm.com.hummer.im.service.a.c h(long r14, boolean r16, @NotNull kmm.com.hummer.im.model.completion.g<kmm.com.hummer.im._internals.services.mq.d> r17) {
            Intrinsics.checkNotNullParameter(r17, "completion");
            return new kmm.com.hummer.im._internals.mq.q(this.b, this.a, this.c, m(), r14, CrashConfig.DEFAULT_MAX_NO_OF_LINES, r16, r17);
        }

        public int hashCode() {
            int r0 = this.b * 31;
            long r1 = this.a;
            int r2 = (r0 + ((int) (r1 ^ (r1 >>> 32)))) * 31;
            String r3 = this.c;
            int r4 = 0;
            if (r3 == null) goto L5;
            int r5 = r3.hashCode();
        L6:
            int r6 = (r2 + r5) * 31;
            String r7 = m();
            if (r7 == null) goto L10;
            r4 = r7.hashCode();
        L10:
            return r6 + r4;
        L5:
            r5 = 0;
            goto L6
        }

        @Override // kmm.com.hummer.im._internals.mq.w.b
        public void i(@NotNull ImProto.c r3) {
            Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.MSG);
            this.h = Long.valueOf(r3.i());
            this.i = Integer.valueOf(r3.d());
            this.j = r3.h();
        }

        @Override // kmm.com.hummer.im._internals.mq.w.b
        @Nullable
        public Long j() {
            return this.h;
        }

        @Override // kmm.com.hummer.im._internals.mq.w.b
        public void k(long r11, boolean r13) {
            kmm.com.hummer.im._internals.bridge.f.a.e().c(new h(this, r11));
            if (g() != MQService.FetchStrategy.IgnoreBefore) goto L5;
            return;
        L5:
            t r14 = new t(this.b, this.c, m(), this.a, r11, null);
            kmm.com.hummer.im._internals.mq.b.a.f().c(r14);
        }

        @Override // kmm.com.hummer.im._internals.mq.w.b
        public void l(@NotNull kmm.com.hummer.im.model.completion.g<Long> r4) {
            Intrinsics.checkNotNullParameter(r4, "completion");
            q(3, this.b, this.c, r4);
        }

        @Override // kmm.com.hummer.im._internals.mq.w.b
        @Nullable
        public String m() {
            return this.d;
        }

        @Override // kmm.com.hummer.im._internals.mq.w.b
        @NotNull
        public String name() {
            return "SS(" + this.b + ',' + this.a + ',' + this.c + ')';
        }

        public final long s() {
            return this.a;
        }

        @Override // kmm.com.hummer.im._internals.mq.w.b
        public void stop() {
            kmm.com.hummer.im._internals.bridge.h.a(name(), kmm.com.hummer.im._internals.log.trace.a.f.a("stop"));
            kmm.com.hummer.im.service.a.b r0 = this.e;
            if (r0 == null) goto L7;
            kmm.com.hummer.im.service.a r1 = (kmm.com.hummer.im.service.a) kmm.com.hummer.im._internals.bridge.k.a.b(z.b(kmm.com.hummer.im.service.a.class));
            if (r1 == null) goto L7;
            r1.i(r0);
        L7:
            kmm.com.hummer.im._internals.mq.a.a.a().d(r(), false);
        }

        public final int t() {
            return this.b;
        }

        @Nullable
        public final String u() {
            return this.c;
        }
    }

    @Metadata
    public static final class e implements kmm.com.hummer.im._internals.bridge.i {
        final /* synthetic */ w a;
        final /* synthetic */ ImProto.c b;

        e(w r1, ImProto.c r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // kmm.com.hummer.im._internals.bridge.i
        public void run() {
            if (this.a.u().f() == true) goto L5;
            return;
        L5:
            Long r0 = this.a.u().j();
            Integer r1 = this.a.u().d();
            if (r0 == null) goto L16;
            if (r1 == null) goto L16;
            if (Intrinsics.i(r0.longValue(), this.b.i()) != 0) goto L16;
            if ((r1.intValue() + 1) == this.b.d()) goto L16;
            if (kmm.com.hummer.im.d.a.v() == null) goto L15;
            this.a.u().e(this.b);
            goto L16
        L15:
            kmm.com.hummer.im._internals.bridge.h.e(this.a.u().name(), kmm.com.hummer.im._internals.log.trace.a.f.a("checkIntegrity").e("did not call checkIntegrityRequest，becz region is null"));
        L16:
            this.a.u().i(this.b);
        }
    }

    @Metadata
    public static final class f implements kmm.com.hummer.im.model.completion.d<Long> {
        final /* synthetic */ kmm.com.hummer.im.model.id.e a;
        final /* synthetic */ w b;
        final /* synthetic */ int c;
        final /* synthetic */ long d;

        f(kmm.com.hummer.im.model.id.e r1, w r2, int r3, long r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        public void a(long r6) {
            kmm.com.hummer.im.d r0 = kmm.com.hummer.im.d.a;
            if (r0.C(this.a) == true) goto L6;
            kmm.com.hummer.im._internals.bridge.h.b(this.b.u().name(), kmm.com.hummer.im._internals.log.trace.a.f.a("correctSeqId").e("RPC overdue, return").c("me", r0.u()).c("user", this.a).c("rId", Integer.valueOf(this.c)));
            return;
        L6:
            String r1 = this.b.u().name();
            kmm.com.hummer.im._internals.log.trace.a r2 = kmm.com.hummer.im._internals.log.trace.a.f.a("correctSeqId").e("fetch max seqId end").c("rId", Integer.valueOf(this.c));
            kmm.com.hummer.im.model.id.e r3 = this.a;
            if (r3 == null) goto L9;
            Long r4 = Long.valueOf(r3.a());
        L10:
            kmm.com.hummer.im._internals.bridge.h.d(r1, r2.c("user", r4).c("loadedSeqId", Long.valueOf(this.d)).c("result", Long.valueOf(r6)));
            if (r6 >= this.d) goto L14;
            w.p(this.b, 0, true, true);
            kmm.com.hummer.im._internals.bridge.l.a("LocalSeqIdException", 0, 8);
            return;
        L14:
            return;
        L9:
            r4 = null;
            goto L10
        }

        @Override // kmm.com.hummer.im.model.completion.d
        public /* bridge */ /* synthetic */ void onSuccess(Long r3) {
            a(r3.longValue());
        }
    }

    @Metadata
    public static final class g implements kmm.com.hummer.im.model.completion.b {
        g() {
        }

        @Override // kmm.com.hummer.im.model.completion.b
        public void a(@NotNull kmm.com.hummer.im.f r2) {
            Intrinsics.checkNotNullParameter(r2, "error");
        }
    }

    @Metadata
    public static final class h implements kmm.com.hummer.im.model.completion.d<kmm.com.hummer.im._internals.services.mq.d> {
        final /* synthetic */ kmm.com.hummer.im.model.id.e a;
        final /* synthetic */ w b;
        final /* synthetic */ int c;
        final /* synthetic */ boolean d;
        final /* synthetic */ boolean e;
        final /* synthetic */ boolean f;
        final /* synthetic */ boolean g;
        final /* synthetic */ kmm.com.hummer.im._internals.bridge.i h;
        final /* synthetic */ MQService.a i;

        @Metadata
        public static final class a implements kmm.com.hummer.im._internals.bridge.i {
            final /* synthetic */ kmm.com.hummer.im.model.id.e a;
            final /* synthetic */ w b;
            final /* synthetic */ int c;
            final /* synthetic */ boolean d;
            final /* synthetic */ boolean e;
            final /* synthetic */ boolean f;
            final /* synthetic */ boolean g;
            final /* synthetic */ kmm.com.hummer.im._internals.services.mq.d h;
            final /* synthetic */ kmm.com.hummer.im._internals.bridge.i i;
            final /* synthetic */ MQService.a j;

            a(kmm.com.hummer.im.model.id.e r1, w r2, int r3, boolean r4, boolean r5, boolean r6, boolean r7, kmm.com.hummer.im._internals.services.mq.d r8, kmm.com.hummer.im._internals.bridge.i r9, MQService.a r10) {
                this.a = r1;
                this.b = r2;
                this.c = r3;
                this.d = r4;
                this.e = r5;
                this.f = r6;
                this.g = r7;
                this.h = r8;
                this.i = r9;
                this.j = r10;
            }

            @Override // kmm.com.hummer.im._internals.bridge.i
            public void run() {
                kmm.com.hummer.im.d r0 = kmm.com.hummer.im.d.a;
                long r2 = 0;
                if (r0.C(this.a) == true) goto L6;
                kmm.com.hummer.im._internals.bridge.h.b(this.b.u().name(), kmm.com.hummer.im._internals.log.trace.a.f.a("doPMsg").e("RPC overdue, return").c("me", r0.u()).c("user", this.a).c("rId", Integer.valueOf(this.c)));
                kmm.com.hummer.im._internals.bridge.l.a("ContextException", 0, 9);
                return;
            L6:
                String r1 = this.b.u().name();
                kmm.com.hummer.im._internals.log.trace.a.C2753a r3 = kmm.com.hummer.im._internals.log.trace.a.f;
                kmm.com.hummer.im._internals.bridge.h.d(r1, r3.a("doPMsg").e("end lastPullAt ->" + w.h(this.b)).c("fSeq", w.i(this.b)).c("isFP", Boolean.valueOf(this.d)).c("u", this.a).c("r", Integer.valueOf(this.c)).c("overdue", Boolean.valueOf(this.e)).c("reconnect", Boolean.valueOf(this.f)).c("change", Boolean.valueOf(this.g)).c("resp list", Integer.valueOf(this.h.c().size())).c("resp maxSeqId", this.h.b()).c("resp hasMore", Boolean.valueOf(this.h.a())));
                Long r4 = w.i(this.b);
                if (r4 != null) goto L10;
                kmm.com.hummer.im._internals.bridge.h.d(this.b.u().name(), r3.a("doPMsg").e("seqId is null, return"));
                return;
            L10:
                ArrayList r9 = new ArrayList();
                Iterator<ImProto.c> r5 = this.h.c().iterator();
            L12:
                if (r5.hasNext() == false) goto L18;
                ImProto.c r6 = r5.next();
                if (r6.h() <= r4.longValue()) goto L15;
                r9.add(r6);
                goto L12
            L15:
                kmm.com.hummer.im._internals.bridge.h.d(this.b.u().name(), kmm.com.hummer.im._internals.log.trace.a.f.a("doPMsg").e("BUGGY!! msgSeqId is less than localSeqId").c("lastPullAt -> ", w.h(this.b)).c("localSeqId", w.i(this.b)).c("msgSeqId", Long.valueOf(r6.h())));
                goto L12
            L18:
                if ((!this.h.c().isEmpty()) == false) goto L24;
                if (r9.size() > 0) goto L24;
                kmm.com.hummer.im._internals.bridge.h.d(this.b.u().name(), kmm.com.hummer.im._internals.log.trace.a.f.a("doPMsg").e("BUGGY!! no valid msgs").c("lastPullAt -> ", w.h(this.b)).c("localSeqId", w.i(this.b)).c("maxSeqId", this.h.b()).c("msgSize", Integer.valueOf(this.h.c().size())));
                this.i.run();
                return;
            L24:
                if (this.f == true) goto L35;
                if (this.e == true) goto L35;
                if (r9.isEmpty() == false) goto L40;
                if (this.g == false) goto L40;
                String r7 = "NotifyPullMessageEmpty";
            L33:
                kmm.com.hummer.im._internals.bridge.l.a(r7, 0, 0);
            L40:
                if (r9.size() > 0) goto L62;
            L48:
                w.o(this.b, Long.valueOf(kmm.com.hummer.im._internals.bridge.m.a.a()));
                if ((this.b.u() instanceof c) == false) goto L52;
                kmm.com.hummer.im._internals.bridge.h.d(this.b.u().name(), kmm.com.hummer.im._internals.log.trace.a.f.a("doPMsg").e("end update lastPullAt -> " + w.h(this.b)).c("r", Integer.valueOf(this.c)));
            L52:
                if (this.h.b() == null) goto L57;
                w.p(this.b, this.h.b().longValue(), true, false);
                if (this.h.a() == false) goto L60;
                w.e(this.b, this.j, this.h.b().longValue(), this.d, this.g, this.f, this.e, this.i);
                return;
            L60:
                this.i.run();
                return;
            L57:
                if (this.h.a() == false) goto L60;
                kmm.com.hummer.im._internals.bridge.h.b(this.b.u().name(), kmm.com.hummer.im._internals.log.trace.a.f.a("doPMsg").e("BUGGY!! 未知场景，hasMore为True, 但maxSeqId为null，无法确定下次拉取从哪开始"));
                goto L60
            L62:
                MQService.a r8 = this.j;     // Catch: Throwable -> L46
                w r10 = this.b;     // Catch: Throwable -> L46
                boolean r11 = this.g;     // Catch: Throwable -> L46
                Long r12 = w.g(r10);     // Catch: Throwable -> L46
                if (r12 == null) goto L44;
                r2 = r12.longValue();     // Catch: Throwable -> L46
            L44:
                r8.a(r9, r10, r11, r2);     // Catch: Throwable -> L46
            L46:
                th = move-exception;
                kmm.com.hummer.im._internals.bridge.h.b(this.b.u().name(), kmm.com.hummer.im._internals.log.trace.a.f.a("doPMsg").e("Exception while dispatching messages").c("exception", th.getMessage()));
            L35:
                if ((!r9.isEmpty()) == false) goto L40;
                if (this.g == true) goto L40;
                r7 = "ReconnectTimerPullMessage";
                goto L33
            }
        }

        h(kmm.com.hummer.im.model.id.e r1, w r2, int r3, boolean r4, boolean r5, boolean r6, boolean r7, kmm.com.hummer.im._internals.bridge.i r8, MQService.a r9) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
            this.e = r5;
            this.f = r6;
            this.g = r7;
            this.h = r8;
            this.i = r9;
        }

        public void a(@NotNull kmm.com.hummer.im._internals.services.mq.d r14) {
            Intrinsics.checkNotNullParameter(r14, "result");
            kmm.com.hummer.im._internals.bridge.f.a.f().c(new a(this.a, this.b, this.c, this.d, this.e, this.f, this.g, r14, this.h, this.i));
        }

        @Override // kmm.com.hummer.im.model.completion.d
        public /* bridge */ /* synthetic */ void onSuccess(kmm.com.hummer.im._internals.services.mq.d r1) {
            a(r1);
        }
    }

    @Metadata
    public static final class i implements kmm.com.hummer.im.model.completion.b {
        final /* synthetic */ w a;
        final /* synthetic */ boolean b;
        final /* synthetic */ kmm.com.hummer.im.model.id.e c;
        final /* synthetic */ int d;
        final /* synthetic */ boolean e;
        final /* synthetic */ boolean f;
        final /* synthetic */ boolean g;
        final /* synthetic */ kmm.com.hummer.im._internals.bridge.i h;

        i(w r1, boolean r2, kmm.com.hummer.im.model.id.e r3, int r4, boolean r5, boolean r6, boolean r7, kmm.com.hummer.im._internals.bridge.i r8) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
            this.e = r5;
            this.f = r6;
            this.g = r7;
            this.h = r8;
        }

        @Override // kmm.com.hummer.im.model.completion.b
        public void a(@NotNull kmm.com.hummer.im.f r5) {
            Intrinsics.checkNotNullParameter(r5, "error");
            kmm.com.hummer.im._internals.bridge.h.b(this.a.u().name(), kmm.com.hummer.im._internals.log.trace.a.f.a("doPMsg").e("failure").c("fSeq", w.i(this.a)).c("isFP", Boolean.valueOf(this.b)).c("u", this.c).c("r", Integer.valueOf(this.d)).c("overdue", Boolean.valueOf(this.e)).c("reconnect", Boolean.valueOf(this.f)).c("change", Boolean.valueOf(this.g)).c("resp code", Integer.valueOf(r5.a)).c("resp desc", r5.b));
            kmm.com.hummer.im._internals.bridge.f.a.f().c(this.h);
        }
    }

    @Metadata
    public static final class j implements kmm.com.hummer.im._internals.bridge.i {
        final /* synthetic */ w a;

        j(w r1) {
            this.a = r1;
        }

        @Override // kmm.com.hummer.im._internals.bridge.i
        public void run() {
            w.m(this.a, false);
        }
    }

    @Metadata
    public static final class k implements kmm.com.hummer.im.b<Long> {
        final /* synthetic */ kmm.com.hummer.im.model.completion.g<Long> a;
        final /* synthetic */ Ref$ObjectRef<Long> b;
        final /* synthetic */ w c;

        k(kmm.com.hummer.im.model.completion.g<Long> r1, Ref$ObjectRef<Long> r2, w r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        private final void b() {
            kmm.com.hummer.im.model.completion.a.e(this.a, this.b.element);
        }

        @Override // kmm.com.hummer.im.b
        public void a(@NotNull kmm.com.hummer.im.f r4) {
            Intrinsics.checkNotNullParameter(r4, "err");
            kmm.com.hummer.im._internals.bridge.h.b(this.c.u().name(), kmm.com.hummer.im._internals.log.trace.a.f.a("loadSeq").e("fetchAcquiredSeqId onFailed").c("error", r4));
            w.n(this.c, null);
            b();
        }

        public void c(long r5) {
            kmm.com.hummer.im._internals.bridge.h.d(this.c.u().name(), kmm.com.hummer.im._internals.log.trace.a.f.a("loadSeq").e("fetchAcquiredSeqId onSuccess").c("acquiredSeqId", Long.valueOf(r5)));
            w.n(this.c, Long.valueOf(r5));
            b();
        }

        @Override // kmm.com.hummer.im.b
        public /* bridge */ /* synthetic */ void onSuccess(Long r3) {
            c(r3.longValue());
        }
    }

    @Metadata
    public static final class l implements kmm.com.hummer.im._internals.bridge.i {
        final /* synthetic */ w a;
        final /* synthetic */ MQService.a b;

        l(w r1, MQService.a r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // kmm.com.hummer.im._internals.bridge.i
        public void run() {
            w.o(this.a, null);
            w.f(this.a, this.b, false, true);
        }
    }

    @Metadata
    public static final class m implements kmm.com.hummer.im._internals.bridge.i {
        final /* synthetic */ w a;
        final /* synthetic */ MQService.a b;

        m(w r1, MQService.a r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // kmm.com.hummer.im._internals.bridge.i
        public void run() {
            w r0 = this.a;
            if (w.k(r0, r0.u().a()) == false) goto L5;
            w.m(this.a, false);
        L5:
            w.f(this.a, this.b, false, false);
        }
    }

    @Metadata
    public static final class n implements b.a {
        final /* synthetic */ w a;
        final /* synthetic */ MQService.a b;

        @Metadata
        public static final class a implements kmm.com.hummer.im._internals.bridge.i {
            final /* synthetic */ ImProto.c a;
            final /* synthetic */ w b;
            final /* synthetic */ MQService.a c;
            final /* synthetic */ long d;
            final /* synthetic */ long e;

            a(ImProto.c r1, w r2, MQService.a r3, long r4, long r6) {
                this.a = r1;
                this.b = r2;
                this.c = r3;
                this.d = r4;
                this.e = r6;
            }

            @Override // kmm.com.hummer.im._internals.bridge.i
            public void run() {
                if (this.a != null) goto L6;
                w.f(this.b, this.c, true, false);
                return;
            L6:
                String r1 = this.b.u().name();
                kmm.com.hummer.im._internals.log.trace.a.C2753a r4 = kmm.com.hummer.im._internals.log.trace.a.f;
                kmm.com.hummer.im._internals.bridge.h.d(r1, r4.a("onNotify").c("pSeq", Long.valueOf(this.d)).c("seq", Long.valueOf(this.e)).c("isP", Boolean.valueOf(w.j(this.b))).c("lSeq", w.i(this.b)));
                Long r2 = w.i(this.b);
                if (r2 != null) goto L9;
                return;
            L9:
                if (w.j(this.b) == true) goto L27;
                long r5 = this.d;
                long r9 = 0;
                if (r5 != 0) goto L13;
                return;
            L13:
                if (r5 < r2.longValue()) goto L30;
                long r6 = this.d;
                Long r3 = w.i(this.b);
                if (r3 != null) goto L19;
            L24:
                kmm.com.hummer.im._internals.bridge.h.d(this.b.u().name(), r4.a("onNotify: Pull").c("pSeq", Long.valueOf(this.d)).c("seq", Long.valueOf(this.e)));
                w.f(this.b, this.c, true, false);
                return;
            L19:
                if (r6 != r3.longValue()) goto L24;
                kmm.com.hummer.im._internals.bridge.h.d(this.b.u().name(), r4.a("onNotify: Accept").c("seq", Long.valueOf(this.e)));
                ArrayList r12 = new ArrayList();
                r12.add(this.a);
                MQService.a r11 = this.c;
                w r13 = this.b;
                Long r7 = w.g(r13);
                if (r7 == null) goto L23;
                r9 = r7.longValue();
            L23:
                r11.a(r12, r13, true, r9);
                w.o(this.b, Long.valueOf(kmm.com.hummer.im._internals.bridge.m.a.a()));
                w.p(this.b, this.e, true, false);
                return;
            L30:
                return;
            }
        }

        n(w r1, MQService.a r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // kmm.com.hummer.im._internals.mq.w.b.a
        public void a(long r11, @Nullable ImProto.c r13, long r14) {
            kmm.com.hummer.im._internals.bridge.f.a.f().c(new a(r13, this.a, this.b, r11, r14));
        }
    }

    @Metadata
    public static final class o implements kmm.com.hummer.im.model.completion.d<Long> {
        final /* synthetic */ w a;
        final /* synthetic */ int b;
        final /* synthetic */ kmm.com.hummer.im.model.id.e c;
        final /* synthetic */ MQService.a d;

        @Metadata
        public static final class a implements kmm.com.hummer.im._internals.bridge.i {
            final /* synthetic */ kmm.com.hummer.im.model.id.e a;
            final /* synthetic */ w b;
            final /* synthetic */ int c;
            final /* synthetic */ long d;
            final /* synthetic */ MQService.a e;

            a(kmm.com.hummer.im.model.id.e r1, w r2, int r3, long r4, MQService.a r6) {
                this.a = r1;
                this.b = r2;
                this.c = r3;
                this.d = r4;
                this.e = r6;
            }

            @Override // kmm.com.hummer.im._internals.bridge.i
            public void run() {
                kmm.com.hummer.im.d r0 = kmm.com.hummer.im.d.a;
                if (r0.C(this.a) == true) goto L6;
                kmm.com.hummer.im._internals.bridge.h.b(this.b.u().name(), kmm.com.hummer.im._internals.log.trace.a.f.a("loadSeqId").e("RPC overdue, return").c("me", r0.u()).c("user", this.a).c("rId", Integer.valueOf(this.c)));
                kmm.com.hummer.im._internals.bridge.l.a("ContextException", 0, 9);
                return;
            L6:
                w r1 = this.b;
                long r2 = this.d;
                if (w.i(r1) != null) goto L9;
                boolean r3 = true;
            L10:
                w.p(r1, r2, r3, false);
                w.d(this.b, this.c, this.a, this.d);
                if (this.b.u().g() != MQService.FetchStrategy.IgnoreBefore) goto L13;
                return;
            L13:
                w.f(this.b, this.e, false, false);
                return;
            L9:
                r3 = false;
                goto L10
            }
        }

        o(w r1, int r2, kmm.com.hummer.im.model.id.e r3, MQService.a r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        public void a(long r10) {
            kmm.com.hummer.im._internals.bridge.h.d(this.a.u().name(), kmm.com.hummer.im._internals.log.trace.a.f.a("loadSeqId").e("end").c("u", kmm.com.hummer.im.d.a.u()).c("r", Integer.valueOf(this.b)).c("seq", Long.valueOf(r10)));
            kmm.com.hummer.im._internals.bridge.f.a.f().c(new a(this.c, this.a, this.b, r10, this.d));
        }

        @Override // kmm.com.hummer.im.model.completion.d
        public /* bridge */ /* synthetic */ void onSuccess(Long r3) {
            a(r3.longValue());
        }
    }

    @Metadata
    public static final class p implements kmm.com.hummer.im.model.completion.b {
        final /* synthetic */ kmm.com.hummer.im.model.id.e a;
        final /* synthetic */ w b;
        final /* synthetic */ int c;
        final /* synthetic */ MQService.a d;

        @Metadata
        public static final class a implements kmm.com.hummer.im._internals.bridge.i {
            final /* synthetic */ kmm.com.hummer.im.model.id.e a;
            final /* synthetic */ w b;
            final /* synthetic */ int c;
            final /* synthetic */ MQService.a d;

            a(kmm.com.hummer.im.model.id.e r1, w r2, int r3, MQService.a r4) {
                this.a = r1;
                this.b = r2;
                this.c = r3;
                this.d = r4;
            }

            @Override // kmm.com.hummer.im._internals.bridge.i
            public void run() {
                kmm.com.hummer.im.d r0 = kmm.com.hummer.im.d.a;
                if (r0.C(this.a) == true) goto L6;
                kmm.com.hummer.im._internals.bridge.h.b(this.b.u().name(), kmm.com.hummer.im._internals.log.trace.a.f.a("loadSeqId").e("RPC overdue, return").c("me", r0.u()).c("user", this.a).c("rId", Integer.valueOf(this.c)));
                return;
            L6:
                w.p(this.b, 0, false, false);
                if (this.b.u().g() != MQService.FetchStrategy.IgnoreBefore) goto L9;
                return;
            L9:
                w.f(this.b, this.d, false, false);
            }
        }

        p(kmm.com.hummer.im.model.id.e r1, w r2, int r3, MQService.a r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        @Override // kmm.com.hummer.im.model.completion.b
        public void a(@NotNull kmm.com.hummer.im.f r6) {
            Intrinsics.checkNotNullParameter(r6, "error");
            kmm.com.hummer.im._internals.bridge.f.a.f().c(new a(this.a, this.b, this.c, this.d));
        }
    }

    @Metadata
    public static final class q implements kmm.com.hummer.im._internals.bridge.i {
        final /* synthetic */ w a;
        final /* synthetic */ MQService.a b;

        q(w r1, MQService.a r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // kmm.com.hummer.im._internals.bridge.i
        public void run() {
            w.l(this.a, this.b);
        }
    }

    static {
        g = new a(null);
    }

    public w(@NotNull b r2) {
        Intrinsics.checkNotNullParameter(r2, "mode");
        this.a = r2;
        this.e = Random.Default;
    }

    private final void A(long r7, boolean r9, boolean r10) {
        Long r0 = this.b;
        if (r0 != null) goto L5;
    L8:
        b r2 = this.a;
        if ((r2 instanceof c) == false) goto L23;
        String r3 = r2.name();
        kmm.com.hummer.im._internals.log.trace.a r1 = kmm.com.hummer.im._internals.log.trace.a.f.a("setSeq");
        StringBuilder r4 = new StringBuilder();
        if (r0 == null) goto L13;
        long r5 = r0.longValue();
    L14:
        r4.append(r5);
        r4.append(" -> ");
        r4.append(r7);
        kmm.com.hummer.im._internals.log.trace.a r6 = r1.e(r4.toString());
        String r8 = "Yes";
        if (r9 == false) goto L17;
        Object r11 = "Yes";
    L18:
        kmm.com.hummer.im._internals.log.trace.a r12 = r6.c("toSP", r11);
        if (r10 == true) goto L22;
        r8 = "No";
    L22:
        kmm.com.hummer.im._internals.bridge.h.d(r3, r12.c("isForce", r8));
        goto L23
    L17:
        r11 = "No";
        goto L18
    L13:
        r5 = 0;
    L23:
        if (r9 == false) goto L25;
        this.a.k(r7, r10);
    L25:
        this.b = Long.valueOf(r7);
        return;
    L5:
        if (r0.longValue() != r7) goto L8;
        kmm.com.hummer.im._internals.bridge.h.e(this.a.name(), kmm.com.hummer.im._internals.log.trace.a.f.a("setSeq").e("ignore, seqId is equal"));
    }

    public static final /* synthetic */ void d(w r0, int r1, kmm.com.hummer.im.model.id.e r2, long r3) {
        r0.r(r1, r2, r3);
    }

    public static final /* synthetic */ void e(w r0, MQService.a r1, long r2, boolean r4, boolean r5, boolean r6, boolean r7, kmm.com.hummer.im._internals.bridge.i r8) {
        r0.s(r1, r2, r4, r5, r6, r7, r8);
    }

    public static final /* synthetic */ void f(w r0, MQService.a r1, boolean r2, boolean r3) {
        r0.t(r1, r2, r3);
    }

    public static final /* synthetic */ Long g(w r0) {
        return r0.f;
    }

    public static final /* synthetic */ Long h(w r0) {
        return r0.c;
    }

    public static final /* synthetic */ Long i(w r0) {
        return r0.b;
    }

    public static final /* synthetic */ boolean j(w r0) {
        return r0.d;
    }

    public static final /* synthetic */ boolean k(w r0, long r1) {
        return r0.w(r1);
    }

    public static final /* synthetic */ void l(w r0, MQService.a r1) {
        r0.y(r1);
    }

    public static final /* synthetic */ void m(w r0, boolean r1) {
        r0.d = r1;
    }

    public static final /* synthetic */ void n(w r0, Long r1) {
        r0.f = r1;
    }

    public static final /* synthetic */ void o(w r0, Long r1) {
        r0.c = r1;
    }

    public static final /* synthetic */ void p(w r0, long r1, boolean r3, boolean r4) {
        r0.A(r1, r3, r4);
    }

    private final void r(int r10, kmm.com.hummer.im.model.id.e r11, long r12) {
        if (this.a.g() != MQService.FetchStrategy.IgnoreBefore) goto L5;
        return;
    L5:
        if (this.a.g() == MQService.FetchStrategy.ReloadHistories) goto L17;
        b r0 = this.a;
        if ((r0 instanceof d) == false) goto L10;
        return;
    L10:
        String r1 = r0.name();
        kmm.com.hummer.im._internals.log.trace.a r2 = kmm.com.hummer.im._internals.log.trace.a.f.a("correctSeqId").e("fetch max seqId begin").c("rId", Integer.valueOf(r10));
        if (r11 == null) goto L13;
        Long r3 = Long.valueOf(r11.a());
    L14:
        kmm.com.hummer.im._internals.bridge.h.d(r1, r2.c("user", r3).c("loadedSeqId", Long.valueOf(r12)));
        this.a.c(new kmm.com.hummer.im.model.completion.g().f(new f(r11, this, r10, r12)).e(new g()));
        return;
    L13:
        r3 = null;
        goto L14
    }

    private final void s(MQService.a r17, long r18, boolean r20, boolean r21, boolean r22, boolean r23, kmm.com.hummer.im._internals.bridge.i r24) {
        kmm.com.hummer.im.model.id.e r11 = kmm.com.hummer.im.d.a.u();
        int r12 = this.e.nextInt();
        kmm.com.hummer.im._internals.bridge.h.d(this.a.name(), kmm.com.hummer.im._internals.log.trace.a.f.a("doPMsg").e("begin lastPullAt -> " + this.c).c("fSeq", this.b).c("isFP", Boolean.valueOf(r20)).c("u", r11).c("r", Integer.valueOf(r12)).c("overdue", Boolean.valueOf(r23)).c("reconnect", Boolean.valueOf(r22)).c("change", Boolean.valueOf(r21)));
        kmm.com.hummer.im.service.a.c r0 = this.a.h(r18, r20, new kmm.com.hummer.im.model.completion.g().f(new h(r11, this, r12, r20, r23, r22, r21, r24, r17)).e(new i(this, r20, r11, r12, r23, r22, r21, r24)));
        if ((this.a instanceof d) == false) goto L5;
        kmm.com.hummer.im._internals.mq.b.a.d().c(r0);
        return;
    L5:
        kmm.com.hummer.im.service.a r1 = (kmm.com.hummer.im.service.a) kmm.com.hummer.im._internals.bridge.k.a.b(z.b(kmm.com.hummer.im.service.a.class));
        if (r1 == null) goto L10;
        r1.r(r0);
        return;
    }

    private final void t(MQService.a r12, boolean r13, boolean r14) {
        boolean r9 = w(this.a.a());
        Long r0 = this.b;
        if (r0 == null) goto L16;
        long r4 = r0.longValue();
        if (this.d == false) goto L7;
        return;
    L7:
        if (r13 == true) goto L10;
        if (r9 == true) goto L10;
        return;
    L10:
        kmm.com.hummer.im._internals.bridge.h.d(this.a.name(), kmm.com.hummer.im._internals.log.trace.a.f.a("checkPState").c("seq", Long.valueOf(r4)).c("c", Boolean.valueOf(r13)).c("isP", Boolean.valueOf(this.d)).c("overdue", Boolean.valueOf(r9)));
        this.d = true;
        if (this.c != null) goto L13;
        boolean r6 = true;
    L14:
        s(r12, r4, r6, r13, r14, r9, new j(this));
        return;
    L13:
        r6 = false;
        goto L14
    }

    private final MQService.FetchStrategy v(b r2) {
        MQService.FetchStrategy r3 = r2.g();
        if (r3 == null) goto L5;
        return r3;
    L5:
        MQService r4 = (MQService) kmm.com.hummer.im._internals.bridge.k.a.b(z.b(MQService.class));
        if (r4 == null) goto L8;
        MQService.FetchStrategy r5 = r4.b();
    L9:
        if (r5 == null) goto L11;
        return r5;
    L11:
        return MQService.FetchStrategy.Continuously;
    L8:
        r5 = null;
        goto L9
    }

    private final boolean w(long r7) {
        long r0 = r7 / ((long) 30);
        long r2 = kmm.com.hummer.im._internals.bridge.m.a.a();
        Long r4 = this.c;
        if (r4 != null) goto L5;
    L8:
        return true;
    L5:
        if ((r2 - r4.longValue()) >= (r7 - r0)) goto L8;
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void x(MQService.FetchStrategy r10, kmm.com.hummer.im.model.completion.g<Long> r11) {
        Ref$ObjectRef r0 = new Ref$ObjectRef();
        if (r10 != MQService.FetchStrategy.Continuously) goto L11;
        Long r1 = kmm.com.hummer.im._internals.bridge.j.a.a(this.a);
        T r2 = r1;
        if (r1 == null) goto L13;
        long r6 = r1.longValue();
        r2 = r1;
        if (r6 != (-1)) goto L13;
        r2 = 0;
    L13:
        r0.element = r2;
    L14:
        kmm.com.hummer.im._internals.bridge.h.d(this.a.name(), kmm.com.hummer.im._internals.log.trace.a.f.a("loadSeq").c("localSeqId", r0.element).c("strategy", r10.name()));
        T r3 = r0.element;
        if (r3 != 0) goto L21;
        if (r10 != MQService.FetchStrategy.IgnoreBefore) goto L19;
        this.a.c(r11);
        return;
    L19:
        this.a.l(r11);
        return;
    L21:
        if (((Number) r3).longValue() <= 0) goto L23;
        this.a.l(new kmm.com.hummer.im.model.completion.g(new k(r11, r0, this)));
        return;
    L23:
        kmm.com.hummer.im.model.completion.a.e(r11, r0.element);
        return;
    L11:
        if (r10 != MQService.FetchStrategy.ReloadHistories) goto L14;
        r2 = 0L;
        goto L13
    }

    private final void y(MQService.a r7) {
        String r0 = this.a.name();
        kmm.com.hummer.im._internals.log.trace.a.C2753a r1 = kmm.com.hummer.im._internals.log.trace.a.f;
        kmm.com.hummer.im._internals.bridge.h.a(r0, r1.a("doStart"));
        this.d = false;
        this.c = null;
        this.a.b(new n(this, r7));
        kmm.com.hummer.im.model.id.e r2 = kmm.com.hummer.im.d.a.u();
        int r3 = this.e.nextInt();
        b r4 = this.a;
        if ((r4 instanceof c) == false) goto L5;
        kmm.com.hummer.im._internals.bridge.h.d(r4.name(), r1.a("loadSeqId").e("begin").c("u", r2).c("r", Integer.valueOf(r3)));
    L5:
        x(v(this.a), new kmm.com.hummer.im.model.completion.g().f(new o(this, r3, r2, r7)).e(new p(r2, this, r3, r7)));
    }

    private final void z() {
        kmm.com.hummer.im._internals.bridge.h.d(this.a.name(), kmm.com.hummer.im._internals.log.trace.a.f.a("doStop"));
        this.a.stop();
        this.d = false;
        this.c = null;
        this.b = null;
    }

    @Override // kmm.com.hummer.im.service.MQService.c
    public void a(@NotNull MQService.a r3) {
        Intrinsics.checkNotNullParameter(r3, "dispatcher");
        kmm.com.hummer.im._internals.bridge.f.a.f().c(new m(this, r3));
    }

    @Override // kmm.com.hummer.im.service.MQService.c
    public void b(@NotNull MQService.a r3) {
        Intrinsics.checkNotNullParameter(r3, "dispatcher");
        kmm.com.hummer.im._internals.bridge.f.a.f().c(new q(this, r3));
    }

    @Override // kmm.com.hummer.im.service.MQService.c
    public void c(@NotNull MQService.a r3) {
        Intrinsics.checkNotNullParameter(r3, "dispatcher");
        kmm.com.hummer.im._internals.bridge.f.a.f().c(new l(this, r3));
    }

    public boolean equals(@Nullable Object r2) {
        if (this != r2) goto L5;
        return true;
    L5:
        if (r2 != null) goto L7;
        return false;
    L7:
        if ((r2 instanceof w) == true) goto L10;
        return false;
    L10:
        return Intrinsics.c(this.a, ((w) r2).a);
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public final void q(@NotNull ImProto.c r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.MSG);
        kmm.com.hummer.im._internals.bridge.f.a.d().c(new e(this, r3));
    }

    @Override // kmm.com.hummer.im.service.MQService.c
    public void stop() {
        z();
    }

    @NotNull
    public String toString() {
        return this.a.name();
    }

    @NotNull
    public final b u() {
        return this.a;
    }
}
