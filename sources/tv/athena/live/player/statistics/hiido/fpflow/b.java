package tv.athena.live.player.statistics.hiido.fpflow;

import com.huawei.hms.framework.common.ContainerUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.yy.appbase.kvo.UserInfoKS;
import java.net.URLEncoder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final class b extends tv.athena.live.player.statistics.hiido.a {
    public static final a x = null;
    private tv.athena.live.player.statistics.hiido.a a;
    private long b;
    private int c;
    private String d;
    private String e;
    private String f;
    private int g;
    private String h;
    private String i;
    private String j;
    private String k;
    private String l;
    private String m;
    private String n;
    private String o;
    private String p;
    private String q;
    private String r;
    private String s;
    private int t;
    private int u;
    private String v;
    private int w;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    /* JADX INFO: renamed from: tv.athena.live.player.statistics.hiido.fpflow.b$b, reason: collision with other inner class name */
    @Metadata
    public static final class C2874b {
        private b a;

        public C2874b() {
            this.a = new b(null);
        }

        @NotNull
        public final b a() {
            return this.a;
        }

        @NotNull
        public final C2874b b(@NotNull tv.athena.live.player.statistics.hiido.a r2) {
            Intrinsics.g(r2, "hiidoContent");
            b.l(this.a, r2);
            return this;
        }

        @NotNull
        public final C2874b c(long r2) {
            b.b(this.a, r2);
            return this;
        }

        @NotNull
        public final C2874b d(@NotNull String r2) {
            Intrinsics.g(r2, "appinfo");
            b.c(this.a, r2);
            return this;
        }

        @NotNull
        public final C2874b e(@NotNull String r2) {
            Intrinsics.g(r2, "cdps");
            b.d(this.a, r2);
            return this;
        }

        @NotNull
        public final C2874b f(@NotNull String r2) {
            Intrinsics.g(r2, "cln");
            b.e(this.a, r2);
            return this;
        }

        @NotNull
        public final C2874b g(int r2) {
            b.f(this.a, r2);
            return this;
        }

        @NotNull
        public final C2874b h(int r2) {
            b.g(this.a, r2);
            return this;
        }

        @NotNull
        public final C2874b i(@NotNull String r2) {
            Intrinsics.g(r2, "euid");
            b.h(this.a, r2);
            return this;
        }

        @NotNull
        public final C2874b j(@NotNull String r2) {
            Intrinsics.g(r2, "fbl");
            b.x(this.a, r2);
            return this;
        }

        @NotNull
        public final C2874b k(@NotNull String r2) {
            Intrinsics.g(r2, "fd1");
            b.i(this.a, r2);
            return this;
        }

        @NotNull
        public final C2874b l(@NotNull String r2) {
            Intrinsics.g(r2, "fd2");
            b.j(this.a, r2);
            return this;
        }

        @NotNull
        public final C2874b m(@NotNull String r2) {
            Intrinsics.g(r2, "hdid");
            b.k(this.a, r2);
            return this;
        }

        @NotNull
        public final C2874b n(@NotNull String r2) {
            Intrinsics.g(r2, "info");
            b.m(this.a, r2);
            return this;
        }

        @NotNull
        public final C2874b o(int r2) {
            b.n(this.a, r2);
            return this;
        }

        @NotNull
        public final C2874b p(int r2) {
            b.o(this.a, r2);
            return this;
        }

        @NotNull
        public final C2874b q(@NotNull String r2) {
            Intrinsics.g(r2, "osv");
            b.p(this.a, r2);
            return this;
        }

        @NotNull
        public final C2874b r(@NotNull String r2) {
            Intrinsics.g(r2, "pkg");
            b.q(this.a, r2);
            return this;
        }

        @NotNull
        public final C2874b s(@NotNull String r2) {
            Intrinsics.g(r2, "qxd");
            b.r(this.a, r2);
            return this;
        }

        @NotNull
        public final C2874b t(int r2) {
            b.s(this.a, r2);
            return this;
        }

        @NotNull
        public final C2874b u(@NotNull String r2) {
            Intrinsics.g(r2, "transportType");
            b.t(this.a, r2);
            return this;
        }

        @NotNull
        public final C2874b v(@NotNull String r2) {
            Intrinsics.g(r2, "uuid");
            b.u(this.a, r2);
            return this;
        }

        @NotNull
        public final C2874b w(@NotNull String r2) {
            Intrinsics.g(r2, RemoteMessageConst.Notification.URL);
            b.v(this.a, r2);
            return this;
        }

        @NotNull
        public final C2874b x(@NotNull String r2) {
            Intrinsics.g(r2, "ver");
            b.w(this.a, r2);
            return this;
        }
    }

    static {
        x = new a(null);
    }

    private b() {
        this.b = -1;
        this.c = -1;
        this.d = "-1";
        this.e = "-1";
        this.f = "-1";
        this.g = -1;
        this.h = "-1";
        this.i = "-1";
        this.j = "-1";
        this.k = "-";
        this.l = "-1";
        this.m = "-1";
        this.n = "-1";
        this.o = "-1";
        this.p = "-1";
        this.q = "-1";
        this.r = "-1";
        this.s = "-1";
        this.t = -1;
        this.u = -1;
        this.v = "";
        this.w = -1;
    }

    public /* synthetic */ b(DefaultConstructorMarker r1) {
        this();
    }

    public static final /* synthetic */ void b(b r0, long r1) {
        r0.b = r1;
    }

    public static final /* synthetic */ void c(b r0, String r1) {
        r0.j = r1;
    }

    public static final /* synthetic */ void d(b r0, String r1) {
        r0.s = r1;
    }

    public static final /* synthetic */ void e(b r0, String r1) {
        r0.f = r1;
    }

    public static final /* synthetic */ void f(b r0, int r1) {
        r0.w = r1;
    }

    public static final /* synthetic */ void g(b r0, int r1) {
        r0.g = r1;
    }

    public static final /* synthetic */ void h(b r0, String r1) {
        r0.d = r1;
    }

    public static final /* synthetic */ void i(b r0, String r1) {
        r0.o = r1;
    }

    public static final /* synthetic */ void j(b r0, String r1) {
        r0.p = r1;
    }

    public static final /* synthetic */ void k(b r0, String r1) {
        r0.l = r1;
    }

    public static final /* synthetic */ void l(b r0, tv.athena.live.player.statistics.hiido.a r1) {
        r0.a = r1;
    }

    public static final /* synthetic */ void m(b r0, String r1) {
        r0.i = r1;
    }

    public static final /* synthetic */ void n(b r0, int r1) {
        r0.t = r1;
    }

    public static final /* synthetic */ void o(b r0, int r1) {
        r0.u = r1;
    }

    public static final /* synthetic */ void p(b r0, String r1) {
        r0.r = r1;
    }

    public static final /* synthetic */ void q(b r0, String r1) {
        r0.m = r1;
    }

    public static final /* synthetic */ void r(b r0, String r1) {
        r0.n = r1;
    }

    public static final /* synthetic */ void s(b r0, int r1) {
        r0.c = r1;
    }

    public static final /* synthetic */ void t(b r0, String r1) {
        r0.v = r1;
    }

    public static final /* synthetic */ void u(b r0, String r1) {
        r0.k = r1;
    }

    public static final /* synthetic */ void v(b r0, String r1) {
        r0.e = r1;
    }

    public static final /* synthetic */ void w(b r0, String r1) {
        r0.h = r1;
    }

    public static final /* synthetic */ void x(b r0, String r1) {
        r0.q = r1;
    }

    private final String y() {
        String r0 = HiAnalyticsConstant.HaKey.BI_KEY_APPID + ContainerUtils.KEY_VALUE_DELIMITER + this.b + ContainerUtils.FIELD_DELIMITER + UserInfoKS.kvo_scene + ContainerUtils.KEY_VALUE_DELIMITER + this.c + ContainerUtils.FIELD_DELIMITER + "euid" + ContainerUtils.KEY_VALUE_DELIMITER + URLEncoder.encode(this.d, "UTF-8") + ContainerUtils.FIELD_DELIMITER + RemoteMessageConst.Notification.URL + ContainerUtils.KEY_VALUE_DELIMITER + URLEncoder.encode(this.e, "UTF-8") + ContainerUtils.FIELD_DELIMITER + "cln" + ContainerUtils.KEY_VALUE_DELIMITER + URLEncoder.encode(this.f, "UTF-8") + ContainerUtils.FIELD_DELIMITER + "ctype" + ContainerUtils.KEY_VALUE_DELIMITER + this.g + ContainerUtils.FIELD_DELIMITER + "ver" + ContainerUtils.KEY_VALUE_DELIMITER + URLEncoder.encode(this.h, "UTF-8") + ContainerUtils.FIELD_DELIMITER + "info" + ContainerUtils.KEY_VALUE_DELIMITER + URLEncoder.encode(this.i, "UTF-8") + ContainerUtils.FIELD_DELIMITER + "appinfo" + ContainerUtils.KEY_VALUE_DELIMITER + URLEncoder.encode(this.j, "UTF-8") + ContainerUtils.FIELD_DELIMITER + "uuid" + ContainerUtils.KEY_VALUE_DELIMITER + URLEncoder.encode(this.k, "UTF-8") + ContainerUtils.FIELD_DELIMITER + "hdid" + ContainerUtils.KEY_VALUE_DELIMITER + URLEncoder.encode(this.l, "UTF-8") + ContainerUtils.FIELD_DELIMITER + "pkg" + ContainerUtils.KEY_VALUE_DELIMITER + URLEncoder.encode(this.m, "UTF-8") + ContainerUtils.FIELD_DELIMITER + "qxd" + ContainerUtils.KEY_VALUE_DELIMITER + URLEncoder.encode(this.n, "UTF-8") + ContainerUtils.FIELD_DELIMITER + "fd1" + ContainerUtils.KEY_VALUE_DELIMITER + URLEncoder.encode(this.o, "UTF-8") + ContainerUtils.FIELD_DELIMITER + "fd2" + ContainerUtils.KEY_VALUE_DELIMITER + URLEncoder.encode(this.p, "UTF-8") + ContainerUtils.FIELD_DELIMITER + "fbl" + ContainerUtils.KEY_VALUE_DELIMITER + URLEncoder.encode(this.q, "UTF-8") + ContainerUtils.FIELD_DELIMITER + "osv" + ContainerUtils.KEY_VALUE_DELIMITER + URLEncoder.encode(this.r, "UTF-8") + ContainerUtils.FIELD_DELIMITER + "cdps" + ContainerUtils.KEY_VALUE_DELIMITER + URLEncoder.encode(this.s, "UTF-8") + ContainerUtils.FIELD_DELIMITER + "lsq" + ContainerUtils.KEY_VALUE_DELIMITER + this.t + ContainerUtils.FIELD_DELIMITER + "mprotocol" + ContainerUtils.KEY_VALUE_DELIMITER + this.u + ContainerUtils.FIELD_DELIMITER + "transportType" + ContainerUtils.KEY_VALUE_DELIMITER + this.v + ContainerUtils.FIELD_DELIMITER + "codectype" + ContainerUtils.KEY_VALUE_DELIMITER + this.w;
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
        r0.append(y());
        return r0.toString();
    }
}
