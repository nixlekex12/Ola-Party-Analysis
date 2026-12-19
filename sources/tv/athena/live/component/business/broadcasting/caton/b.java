package tv.athena.live.component.business.broadcasting.caton;

import com.huawei.hms.framework.common.ContainerUtils;
import java.net.URLEncoder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final class b extends tv.athena.live.player.statistics.hiido.a {
    public static final a u = null;
    private tv.athena.live.player.statistics.hiido.a a;
    private int b;
    private int c;
    private int d;
    private int e;
    private String f;
    private float g;
    private float h;
    private float i;
    private float j;
    private String k;
    private String l;
    private int m;
    private int n;
    private float o;
    private String p;
    private int q;
    private String r;
    private int s;
    private int t;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    /* JADX INFO: renamed from: tv.athena.live.component.business.broadcasting.caton.b$b, reason: collision with other inner class name */
    @Metadata
    public static final class C2858b {
        private b a;

        public C2858b() {
            this.a = new b(null);
        }

        @NotNull
        public final b a() {
            return this.a;
        }

        @NotNull
        public final C2858b b(@NotNull tv.athena.live.player.statistics.hiido.a r2) {
            Intrinsics.g(r2, "hiidoContent");
            b.n(this.a, r2);
            return this;
        }

        @NotNull
        public final C2858b c(float r2) {
            b.b(this.a, r2);
            return this;
        }

        @NotNull
        public final C2858b d(float r2) {
            b.c(this.a, r2);
            return this;
        }

        @NotNull
        public final C2858b e(@NotNull String r2) {
            Intrinsics.g(r2, "bttInfo");
            b.d(this.a, r2);
            return this;
        }

        @NotNull
        public final C2858b f(int r2) {
            b.e(this.a, r2);
            return this;
        }

        @NotNull
        public final C2858b g(int r2) {
            b.f(this.a, r2);
            return this;
        }

        @NotNull
        public final C2858b h(int r2) {
            b.g(this.a, r2);
            return this;
        }

        @NotNull
        public final C2858b i(int r2) {
            b.h(this.a, r2);
            return this;
        }

        @NotNull
        public final C2858b j(float r2) {
            b.i(this.a, r2);
            return this;
        }

        @NotNull
        public final C2858b k(@NotNull String r2) {
            Intrinsics.g(r2, "etinfo");
            b.j(this.a, r2);
            return this;
        }

        @NotNull
        public final C2858b l(@NotNull String r2) {
            Intrinsics.g(r2, "fmaxinfo");
            b.k(this.a, r2);
            return this;
        }

        @NotNull
        public final C2858b m(@NotNull String r2) {
            Intrinsics.g(r2, "frameinfo");
            b.l(this.a, r2);
            return this;
        }

        @NotNull
        public final C2858b n(int r2) {
            b.m(this.a, r2);
            return this;
        }

        @NotNull
        public final C2858b o(int r2) {
            b.o(this.a, r2);
            return this;
        }

        @NotNull
        public final C2858b p(float r2) {
            b.p(this.a, r2);
            return this;
        }

        @NotNull
        public final C2858b q(int r2) {
            b.q(this.a, r2);
            return this;
        }

        @NotNull
        public final C2858b r(int r2) {
            b.r(this.a, r2);
            return this;
        }

        @NotNull
        public final C2858b s(int r2) {
            b.s(this.a, r2);
            return this;
        }

        @NotNull
        public final C2858b t(@NotNull String r2) {
            Intrinsics.g(r2, "txqinfo");
            b.t(this.a, r2);
            return this;
        }

        @NotNull
        public final C2858b u(float r2) {
            b.u(this.a, r2);
            return this;
        }
    }

    static {
        u = new a(null);
    }

    private b() {
        this.b = -1;
        this.c = -1;
        this.d = -1;
        this.e = -1;
        this.f = "-1";
        this.g = -1.0f;
        this.h = -1.0f;
        this.i = -1.0f;
        this.j = -1.0f;
        this.k = "-1";
        this.l = "-1";
        this.m = -1;
        this.n = -1;
        this.o = -1.0f;
        this.p = "-1";
        this.q = -1;
        this.r = "-1";
        this.s = -1;
        this.t = -1;
    }

    public /* synthetic */ b(DefaultConstructorMarker r1) {
        this();
    }

    public static final /* synthetic */ void b(b r0, float r1) {
        r0.g = r1;
    }

    public static final /* synthetic */ void c(b r0, float r1) {
        r0.j = r1;
    }

    public static final /* synthetic */ void d(b r0, String r1) {
        r0.k = r1;
    }

    public static final /* synthetic */ void e(b r0, int r1) {
        r0.c = r1;
    }

    public static final /* synthetic */ void f(b r0, int r1) {
        r0.s = r1;
    }

    public static final /* synthetic */ void g(b r0, int r1) {
        r0.m = r1;
    }

    public static final /* synthetic */ void h(b r0, int r1) {
        r0.n = r1;
    }

    public static final /* synthetic */ void i(b r0, float r1) {
        r0.o = r1;
    }

    public static final /* synthetic */ void j(b r0, String r1) {
        r0.p = r1;
    }

    public static final /* synthetic */ void k(b r0, String r1) {
        r0.l = r1;
    }

    public static final /* synthetic */ void l(b r0, String r1) {
        r0.f = r1;
    }

    public static final /* synthetic */ void m(b r0, int r1) {
        r0.b = r1;
    }

    public static final /* synthetic */ void n(b r0, tv.athena.live.player.statistics.hiido.a r1) {
        r0.a = r1;
    }

    public static final /* synthetic */ void o(b r0, int r1) {
        r0.t = r1;
    }

    public static final /* synthetic */ void p(b r0, float r1) {
        r0.h = r1;
    }

    public static final /* synthetic */ void q(b r0, int r1) {
        r0.e = r1;
    }

    public static final /* synthetic */ void r(b r0, int r1) {
        r0.d = r1;
    }

    public static final /* synthetic */ void s(b r0, int r1) {
        r0.q = r1;
    }

    public static final /* synthetic */ void t(b r0, String r1) {
        r0.r = r1;
    }

    public static final /* synthetic */ void u(b r0, float r1) {
        r0.i = r1;
    }

    private final String v() {
        String r0 = "framerate" + ContainerUtils.KEY_VALUE_DELIMITER + this.b + ContainerUtils.FIELD_DELIMITER + "camera" + ContainerUtils.KEY_VALUE_DELIMITER + this.c + ContainerUtils.FIELD_DELIMITER + "sd" + ContainerUtils.KEY_VALUE_DELIMITER + this.d + ContainerUtils.FIELD_DELIMITER + "frameinfo" + ContainerUtils.KEY_VALUE_DELIMITER + URLEncoder.encode(this.f, "UTF-8") + ContainerUtils.FIELD_DELIMITER + "avg" + ContainerUtils.KEY_VALUE_DELIMITER + this.g + ContainerUtils.FIELD_DELIMITER + "median" + ContainerUtils.KEY_VALUE_DELIMITER + this.h + ContainerUtils.FIELD_DELIMITER + "variance" + ContainerUtils.KEY_VALUE_DELIMITER + this.i + ContainerUtils.FIELD_DELIMITER + "btt" + ContainerUtils.KEY_VALUE_DELIMITER + this.j + ContainerUtils.FIELD_DELIMITER + "bttinfo" + ContainerUtils.KEY_VALUE_DELIMITER + URLEncoder.encode(this.k, "UTF-8") + ContainerUtils.FIELD_DELIMITER + "fmaxinfo" + ContainerUtils.KEY_VALUE_DELIMITER + URLEncoder.encode(this.l, "UTF-8") + ContainerUtils.FIELD_DELIMITER + "dr1" + ContainerUtils.KEY_VALUE_DELIMITER + this.m + ContainerUtils.FIELD_DELIMITER + "dr2" + ContainerUtils.KEY_VALUE_DELIMITER + this.n + ContainerUtils.FIELD_DELIMITER + "et" + ContainerUtils.KEY_VALUE_DELIMITER + this.o + ContainerUtils.FIELD_DELIMITER + "etinfo" + ContainerUtils.KEY_VALUE_DELIMITER + URLEncoder.encode(this.p, "UTF-8") + ContainerUtils.FIELD_DELIMITER + "txq" + ContainerUtils.KEY_VALUE_DELIMITER + this.q + ContainerUtils.FIELD_DELIMITER + "txqinfo" + ContainerUtils.KEY_VALUE_DELIMITER + URLEncoder.encode(this.r, "UTF-8") + ContainerUtils.FIELD_DELIMITER + "conclusion" + ContainerUtils.KEY_VALUE_DELIMITER + this.s + ContainerUtils.FIELD_DELIMITER + "pt" + ContainerUtils.KEY_VALUE_DELIMITER + this.e + ContainerUtils.FIELD_DELIMITER + "ktype" + ContainerUtils.KEY_VALUE_DELIMITER + this.t;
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
        r0.append(v());
        return r0.toString();
    }
}
