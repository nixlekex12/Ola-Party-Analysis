package tv.athena.live.component.business.utils;

import android.os.Handler;
import android.os.Looper;
import com.huawei.hms.framework.common.ContainerUtils;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tv.athena.live.api.broadcast.bean.AthCatonPromptInfo;
import tv.athena.live.player.statistics.StatisticsReport;
import tv.athena.live.utils.i;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final class b {
    private static final Handler a = null;
    private static AthCatonPromptInfo b;
    private static String c;
    private static ConcurrentLinkedQueue<Integer> d;
    private static ConcurrentLinkedQueue<Integer> e;
    private static ConcurrentLinkedQueue<Integer> f;
    private static ConcurrentLinkedQueue<Integer> g;
    private static long h;
    private static int i;
    private static int j;

    @NotNull
    private static Runnable k;
    public static final b l = null;

    @Metadata
    public static final class a extends tv.athena.live.player.statistics.hiido.a {
        public static final C2864a d = null;
        private tv.athena.live.player.statistics.hiido.a a;
        private long b;
        private int c;

        /* JADX INFO: renamed from: tv.athena.live.component.business.utils.b$a$a, reason: collision with other inner class name */
        @Metadata
        public static final class C2864a {
            private C2864a() {
            }

            public /* synthetic */ C2864a(DefaultConstructorMarker r1) {
                this();
            }
        }

        /* JADX INFO: renamed from: tv.athena.live.component.business.utils.b$a$b, reason: collision with other inner class name */
        @Metadata
        public static final class C2865b {
            private a a;

            public C2865b() {
                this.a = new a(null);
            }

            @NotNull
            public final a a() {
                return this.a;
            }

            @NotNull
            public final C2865b b(@NotNull tv.athena.live.player.statistics.hiido.a r2) {
                Intrinsics.g(r2, "hiidoContent");
                a.b(this.a, r2);
                return this;
            }

            @NotNull
            public final C2865b c(int r2) {
                a.c(this.a, r2);
                return this;
            }

            @NotNull
            public final C2865b d(long r2) {
                a.d(this.a, r2);
                return this;
            }
        }

        static {
            d = new C2864a(null);
        }

        private a() {
            this.b = -1;
            this.c = -1;
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public static final /* synthetic */ void b(a r0, tv.athena.live.player.statistics.hiido.a r1) {
            r0.a = r1;
        }

        public static final /* synthetic */ void c(a r0, int r1) {
            r0.c = r1;
        }

        public static final /* synthetic */ void d(a r0, long r1) {
            r0.b = r1;
        }

        private final String e() {
            String r0 = "nt" + ContainerUtils.KEY_VALUE_DELIMITER + this.c + ContainerUtils.FIELD_DELIMITER + "vfvs" + ContainerUtils.KEY_VALUE_DELIMITER + this.b;
            Intrinsics.d(r0, "contents.toString()");
            return r0;
        }

        @Override // tv.athena.live.player.statistics.hiido.a
        @NotNull
        public String a() {
            StringBuilder r0 = new StringBuilder();
            tv.athena.live.player.statistics.hiido.a r1 = this.a;
            if (r1 != null) goto L5;
            Intrinsics.x("mHiidoContent");
        L5:
            r0.append(r1.a());
            r0.append(ContainerUtils.FIELD_DELIMITER);
            r0.append(e());
            return r0.toString();
        }
    }

    /* JADX INFO: renamed from: tv.athena.live.component.business.utils.b$b, reason: collision with other inner class name */
    @Metadata
    public static final class C2866b extends tv.athena.live.player.statistics.hiido.a {
        public static final a h = null;
        private tv.athena.live.player.statistics.hiido.a a;
        private float b;
        private int c;
        private int d;
        private int e;
        private long f;
        private int g;

        /* JADX INFO: renamed from: tv.athena.live.component.business.utils.b$b$a */
        @Metadata
        public static final class a {
            private a() {
            }

            public /* synthetic */ a(DefaultConstructorMarker r1) {
                this();
            }
        }

        /* JADX INFO: renamed from: tv.athena.live.component.business.utils.b$b$b, reason: collision with other inner class name */
        @Metadata
        public static final class C2867b {
            private C2866b a;

            public C2867b() {
                this.a = new C2866b(null);
            }

            @NotNull
            public final C2866b a() {
                return this.a;
            }

            @NotNull
            public final C2867b b(@NotNull tv.athena.live.player.statistics.hiido.a r2) {
                Intrinsics.g(r2, "hiidoContent");
                C2866b.d(this.a, r2);
                return this;
            }

            @NotNull
            public final C2867b c(int r2) {
                C2866b.b(this.a, r2);
                return this;
            }

            @NotNull
            public final C2867b d(int r2) {
                C2866b.c(this.a, r2);
                return this;
            }

            @NotNull
            public final C2867b e(int r2) {
                C2866b.e(this.a, r2);
                return this;
            }

            @NotNull
            public final C2867b f(float r2) {
                C2866b.f(this.a, r2);
                return this;
            }

            @NotNull
            public final C2867b g(long r2) {
                C2866b.g(this.a, r2);
                return this;
            }

            @NotNull
            public final C2867b h(int r2) {
                C2866b.h(this.a, r2);
                return this;
            }
        }

        static {
            h = new a(null);
        }

        private C2866b() {
            this.b = -1.0f;
            this.c = -1;
            this.d = -1;
            this.e = -1;
            this.f = -1;
            this.g = -1;
        }

        public /* synthetic */ C2866b(DefaultConstructorMarker r1) {
            this();
        }

        public static final /* synthetic */ void b(C2866b r0, int r1) {
            r0.d = r1;
        }

        public static final /* synthetic */ void c(C2866b r0, int r1) {
            r0.e = r1;
        }

        public static final /* synthetic */ void d(C2866b r0, tv.athena.live.player.statistics.hiido.a r1) {
            r0.a = r1;
        }

        public static final /* synthetic */ void e(C2866b r0, int r1) {
            r0.g = r1;
        }

        public static final /* synthetic */ void f(C2866b r0, float r1) {
            r0.b = r1;
        }

        public static final /* synthetic */ void g(C2866b r0, long r1) {
            r0.f = r1;
        }

        public static final /* synthetic */ void h(C2866b r0, int r1) {
            r0.c = r1;
        }

        private final String i() {
            String r0 = "nt" + ContainerUtils.KEY_VALUE_DELIMITER + this.g + ContainerUtils.FIELD_DELIMITER + "plr" + ContainerUtils.KEY_VALUE_DELIMITER + this.b + ContainerUtils.FIELD_DELIMITER + "rtt" + ContainerUtils.KEY_VALUE_DELIMITER + this.c + ContainerUtils.FIELD_DELIMITER + "pt" + ContainerUtils.KEY_VALUE_DELIMITER + this.f + ContainerUtils.FIELD_DELIMITER + "dr1" + ContainerUtils.KEY_VALUE_DELIMITER + this.d + ContainerUtils.FIELD_DELIMITER + "dr2" + ContainerUtils.KEY_VALUE_DELIMITER + this.e;
            Intrinsics.d(r0, "contents.toString()");
            return r0;
        }

        @Override // tv.athena.live.player.statistics.hiido.a
        @NotNull
        public String a() {
            StringBuilder r0 = new StringBuilder();
            tv.athena.live.player.statistics.hiido.a r1 = this.a;
            if (r1 != null) goto L5;
            Intrinsics.x("mHiidoContent");
        L5:
            r0.append(r1.a());
            r0.append(ContainerUtils.FIELD_DELIMITER);
            r0.append(i());
            return r0.toString();
        }
    }

    @Metadata
    static final class c implements Runnable {
        public static final c a = null;

        static {
            a = new c();
        }

        c() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            tv.athena.live.player.statistics.hiido.fpflow.b.C2874b r0 = new tv.athena.live.player.statistics.hiido.fpflow.b.C2874b().b(new tv.athena.live.player.statistics.hiido.b.a().b("lpfanchordownload").a());
            tv.athena.live.player.statistics.common.a r1 = tv.athena.live.player.statistics.common.a.d;
            tv.athena.live.player.statistics.hiido.fpflow.b.C2874b r2 = r0.c(Long.parseLong(r1.a()));
            b r3 = b.l;
            AthCatonPromptInfo r4 = b.a(r3);
            String r5 = "-1";
            if (r4 == null) goto L7;
            String r6 = r4.getEuid();
            if (r6 == null) goto L7;
        L8:
            tv.athena.live.player.statistics.hiido.fpflow.b.C2874b r7 = r2.i(r6);
            AthCatonPromptInfo r8 = b.a(r3);
            if (r8 == null) goto L13;
            String r9 = r8.getCln();
            if (r9 == null) goto L13;
        L14:
            tv.athena.live.player.statistics.hiido.fpflow.b.C2874b r10 = r7.f(r9);
            AthCatonPromptInfo r11 = b.a(r3);
            if (r11 == null) goto L19;
            String r12 = r11.getAppinfo();
            if (r12 == null) goto L19;
        L20:
            tv.athena.live.player.statistics.hiido.fpflow.b.C2874b r13 = r10.d(r12).r(r1.c());
            tv.athena.live.utils.d.a r14 = tv.athena.live.utils.d.b;
            tv.athena.live.player.statistics.hiido.fpflow.b.C2874b r15 = r13.j(r14.c(r1.b()));
            AthCatonPromptInfo r16 = b.a(r3);
            if (r16 == null) goto L25;
            String r17 = r16.getFd1();
            if (r17 == null) goto L25;
        L26:
            tv.athena.live.player.statistics.hiido.fpflow.b.C2874b r18 = r15.k(r17);
            AthCatonPromptInfo r19 = b.a(r3);
            if (r19 == null) goto L31;
            String r20 = r19.getFd2();
            if (r20 == null) goto L31;
        L32:
            tv.athena.live.player.statistics.hiido.fpflow.b.C2874b r21 = r18.l(r20);
            AthCatonPromptInfo r22 = b.a(r3);
            if (r22 == null) goto L37;
            String r23 = r22.getHdid();
            if (r23 == null) goto L37;
        L38:
            tv.athena.live.player.statistics.hiido.fpflow.b.C2874b r24 = r21.m(r23);
            StringBuilder r25 = new StringBuilder();
            r25.append(b.j(r3));
            r25.append('*');
            r25.append(b.i(r3));
            tv.athena.live.player.statistics.hiido.fpflow.b.C2874b r26 = r24.s(r25.toString()).v(b.h(r3)).h(2);
            AthCatonPromptInfo r27 = b.a(r3);
            if (r27 == null) goto L43;
            String r28 = r27.getVer();
            if (r28 == null) goto L43;
            r5 = r28;
        L43:
            tv.athena.live.player.statistics.hiido.fpflow.b r29 = r26.x(r5).q(r14.a()).n(r14.b()).a();
            int r30 = -1;
            int r31 = 0;
            if ((!b.c(r3).isEmpty()) == false) goto L52;
            Iterator r32 = b.c(r3).iterator();
            int r33 = 0;
        L47:
            if (r32.hasNext() == false) goto L49;
            Integer r34 = (Integer) r32.next();
            Intrinsics.d(r34, "it");
            r33 = r33 + r34.intValue();
            goto L47
        L49:
            int r35 = b.c(b.l).size();
            if (r35 <= 0) goto L52;
            int r36 = r33 / r35;
        L53:
            float r37 = -1.0f;
            b r38 = b.l;
            if ((!b.g(r38).isEmpty()) == false) goto L63;
            Iterator r39 = b.g(r38).iterator();
            int r40 = 0;
        L57:
            if (r39.hasNext() == false) goto L59;
            Integer r41 = (Integer) r39.next();
            Intrinsics.d(r41, "it");
            r40 = r40 + r41.intValue();
            goto L57
        L59:
            b r42 = b.l;
            int r43 = b.g(r42).size();
            if (r43 <= 0) goto L62;
            r37 = (r40 * 1.0f) / r43;
        L62:
            b.g(r42).clear();
        L63:
            b r44 = b.l;
            if ((!b.d(r44).isEmpty()) == false) goto L74;
            Iterator r45 = b.d(r44).iterator();
            int r46 = 0;
        L67:
            if (r45.hasNext() == false) goto L69;
            Integer r47 = (Integer) r45.next();
            Intrinsics.d(r47, "it");
            r46 = r46 + r47.intValue();
            goto L67
        L69:
            b r48 = b.l;
            int r49 = b.d(r48).size();
            if (r49 <= 0) goto L72;
            int r50 = r46 / r49;
        L73:
            b.d(r48).clear();
        L75:
            b r51 = b.l;
            if ((!b.f(r51).isEmpty()) == false) goto L85;
            Iterator r52 = b.f(r51).iterator();
        L79:
            if (r52.hasNext() == false) goto L81;
            Integer r53 = (Integer) r52.next();
            Intrinsics.d(r53, "it");
            r31 = r31 + r53.intValue();
            goto L79
        L81:
            b r54 = b.l;
            int r55 = b.f(r54).size();
            if (r55 <= 0) goto L84;
            r30 = r31 / r55;
        L84:
            b.f(r54).clear();
        L85:
            long r56 = System.currentTimeMillis() - b.e(b.l);
            if (r56 >= 0) goto L88;
            r56 = 0;
        L88:
            String r57 = new C2866b.C2867b().b(r29).h(r36).f(r37).c(r50).d(r30).g(r56).e(i.d(tv.athena.live.player.statistics.common.a.d.b())).a().a();
            tv.athena.live.utils.a.f("BroadcastReportUtil", "doUploadReport result = " + r57);
            StatisticsReport.e.a().e(r57);
            return;
        L72:
            r50 = -1;
            goto L73
        L74:
            r50 = -1;
        L52:
            r36 = -1;
        L37:
            r23 = "-1";
        L31:
            r20 = "-1";
        L25:
            r17 = "-1";
        L19:
            r12 = "-1";
        L13:
            r9 = "-1";
        L7:
            r6 = "-1";
            goto L8
        }
    }

    @Metadata
    public static final class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            b r0 = b.l;
            r0.m();
            b.b(r0).postDelayed(this, 60000);
        }
    }

    @Metadata
    static final class e implements Runnable {
        final /* synthetic */ AthCatonPromptInfo a;
        final /* synthetic */ String b;
        final /* synthetic */ long c;

        e(AthCatonPromptInfo r1, String r2, long r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // java.lang.Runnable
        public final void run() {
            tv.athena.live.player.statistics.hiido.fpflow.b.C2874b r0 = new tv.athena.live.player.statistics.hiido.fpflow.b.C2874b().b(new tv.athena.live.player.statistics.hiido.b.a().b("lpfanchorfirstaccess").a());
            tv.athena.live.player.statistics.common.a r1 = tv.athena.live.player.statistics.common.a.d;
            tv.athena.live.player.statistics.hiido.fpflow.b.C2874b r2 = r0.c(Long.parseLong(r1.a()));
            AthCatonPromptInfo r3 = this.a;
            String r4 = "-1";
            if (r3 == null) goto L7;
            String r5 = r3.getEuid();
            if (r5 == null) goto L7;
        L8:
            tv.athena.live.player.statistics.hiido.fpflow.b.C2874b r6 = r2.i(r5);
            AthCatonPromptInfo r7 = this.a;
            if (r7 == null) goto L13;
            String r8 = r7.getCln();
            if (r8 == null) goto L13;
        L14:
            tv.athena.live.player.statistics.hiido.fpflow.b.C2874b r9 = r6.f(r8);
            AthCatonPromptInfo r10 = this.a;
            if (r10 == null) goto L19;
            String r11 = r10.getAppinfo();
            if (r11 == null) goto L19;
        L20:
            tv.athena.live.player.statistics.hiido.fpflow.b.C2874b r12 = r9.d(r11).r(r1.c());
            tv.athena.live.utils.d.a r13 = tv.athena.live.utils.d.b;
            tv.athena.live.player.statistics.hiido.fpflow.b.C2874b r14 = r12.j(r13.c(r1.b()));
            AthCatonPromptInfo r15 = this.a;
            if (r15 == null) goto L25;
            String r16 = r15.getFd1();
            if (r16 == null) goto L25;
        L26:
            tv.athena.live.player.statistics.hiido.fpflow.b.C2874b r17 = r14.k(r16);
            AthCatonPromptInfo r18 = this.a;
            if (r18 == null) goto L31;
            String r19 = r18.getFd2();
            if (r19 == null) goto L31;
        L32:
            tv.athena.live.player.statistics.hiido.fpflow.b.C2874b r20 = r17.l(r19);
            AthCatonPromptInfo r21 = this.a;
            if (r21 == null) goto L37;
            String r22 = r21.getHdid();
            if (r22 == null) goto L37;
        L38:
            tv.athena.live.player.statistics.hiido.fpflow.b.C2874b r23 = r20.m(r22);
            StringBuilder r24 = new StringBuilder();
            b r25 = b.l;
            r24.append(b.j(r25));
            r24.append('*');
            r24.append(b.i(r25));
            tv.athena.live.player.statistics.hiido.fpflow.b.C2874b r26 = r23.s(r24.toString()).v(this.b).h(2);
            AthCatonPromptInfo r27 = this.a;
            if (r27 == null) goto L43;
            String r28 = r27.getVer();
            if (r28 == null) goto L43;
            r4 = r28;
        L43:
            String r29 = new a.C2865b().b(r26.x(r4).q(r13.a()).n(r13.b()).a()).d(this.c).c(i.d(r1.b())).a().a();
            tv.athena.live.utils.a.f("BroadcastReportUtil", "reportFirstLocalVideoFrameSent result = " + r29);
            StatisticsReport.e.a().e(r29);
            return;
        L37:
            r22 = "-1";
        L31:
            r19 = "-1";
        L25:
            r16 = "-1";
        L19:
            r11 = "-1";
        L13:
            r8 = "-1";
        L7:
            r5 = "-1";
            goto L8
        }
    }

    static {
        l = new b();
        a = new Handler(Looper.getMainLooper());
        c = "-1";
        d = new ConcurrentLinkedQueue();
        e = new ConcurrentLinkedQueue();
        f = new ConcurrentLinkedQueue();
        g = new ConcurrentLinkedQueue();
        h = -1;
        i = -1;
        j = -1;
        k = new d();
    }

    private b() {
    }

    public static final /* synthetic */ AthCatonPromptInfo a(b r0) {
        return b;
    }

    public static final /* synthetic */ Handler b(b r0) {
        return a;
    }

    public static final /* synthetic */ ConcurrentLinkedQueue c(b r0) {
        return d;
    }

    public static final /* synthetic */ ConcurrentLinkedQueue d(b r0) {
        return f;
    }

    public static final /* synthetic */ long e(b r2) {
        return h;
    }

    public static final /* synthetic */ ConcurrentLinkedQueue f(b r0) {
        return g;
    }

    public static final /* synthetic */ ConcurrentLinkedQueue g(b r0) {
        return e;
    }

    public static final /* synthetic */ String h(b r0) {
        return c;
    }

    public static final /* synthetic */ int i(b r0) {
        return j;
    }

    public static final /* synthetic */ int j(b r0) {
        return i;
    }

    public final void k() {
        a.postDelayed(k, 60000);
        h = System.currentTimeMillis();
    }

    public final void l() {
        a.removeCallbacks(k);
        h = -1;
    }

    public final void m() {
        StatisticsReport.e.a().c(c.a);
    }

    public final void n(int r2, int r3) {
        f.add(Integer.valueOf(r2));
        g.add(Integer.valueOf(r3));
    }

    public final void o(int r2, int r3) {
        d.add(Integer.valueOf(r2));
        e.add(Integer.valueOf(r3));
    }

    public final void p(int r1, int r2) {
        i = r1;
        j = r2;
    }

    public final void q(@NotNull String r3, long r4, @Nullable AthCatonPromptInfo r6) {
        Intrinsics.g(r3, "uuid");
        b = r6;
        c = r3;
        StatisticsReport.e.a().c(new e(r6, r3, r4));
    }
}
