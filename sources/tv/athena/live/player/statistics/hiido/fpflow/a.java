package tv.athena.live.player.statistics.hiido.fpflow;

import com.huawei.hms.framework.common.ContainerUtils;
import java.net.URLEncoder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final class a extends tv.athena.live.player.statistics.hiido.a {
    public static final b i = null;
    private tv.athena.live.player.statistics.hiido.a a;
    private int b;
    private int c;
    private int d;
    private int e;
    private int f;
    private int g;
    private String h;

    /* JADX INFO: renamed from: tv.athena.live.player.statistics.hiido.fpflow.a$a, reason: collision with other inner class name */
    @Metadata
    public static final class C2873a {
        private final a a;

        public C2873a() {
            this.a = new a(null);
        }

        @NotNull
        public final a a() {
            return this.a;
        }

        @NotNull
        public final C2873a b(@NotNull tv.athena.live.player.statistics.hiido.a r2) {
            Intrinsics.g(r2, "hiidoContent");
            a.d(this.a, r2);
            return this;
        }

        @NotNull
        public final C2873a c(@NotNull String r2) {
            Intrinsics.g(r2, "anchorUid");
            a.b(this.a, r2);
            return this;
        }

        @NotNull
        public final C2873a d(int r2) {
            a.c(this.a, r2);
            return this;
        }

        @NotNull
        public final C2873a e(int r2) {
            a.e(this.a, r2);
            return this;
        }

        @NotNull
        public final C2873a f(int r2) {
            a.f(this.a, r2);
            return this;
        }

        @NotNull
        public final C2873a g(int r2) {
            a.g(this.a, r2);
            return this;
        }
    }

    @Metadata
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        i = new b(null);
    }

    private a() {
        this.b = -1;
        this.c = -1;
        this.d = -1;
        this.e = -1;
        this.f = -1;
        this.h = "-1";
    }

    public /* synthetic */ a(DefaultConstructorMarker r1) {
        this();
    }

    public static final /* synthetic */ void b(a r0, String r1) {
        r0.h = r1;
    }

    public static final /* synthetic */ void c(a r0, int r1) {
        r0.g = r1;
    }

    public static final /* synthetic */ void d(a r0, tv.athena.live.player.statistics.hiido.a r1) {
        r0.a = r1;
    }

    public static final /* synthetic */ void e(a r0, int r1) {
        r0.b = r1;
    }

    public static final /* synthetic */ void f(a r0, int r1) {
        r0.d = r1;
    }

    public static final /* synthetic */ void g(a r0, int r1) {
        r0.c = r1;
    }

    private final String h() {
        String r0 = "nt" + ContainerUtils.KEY_VALUE_DELIMITER + this.b + ContainerUtils.FIELD_DELIMITER + "sd1" + ContainerUtils.KEY_VALUE_DELIMITER + this.c + ContainerUtils.FIELD_DELIMITER + "pt" + ContainerUtils.KEY_VALUE_DELIMITER + this.d + ContainerUtils.FIELD_DELIMITER + "cets" + ContainerUtils.KEY_VALUE_DELIMITER + this.e + ContainerUtils.FIELD_DELIMITER + "setr" + ContainerUtils.KEY_VALUE_DELIMITER + this.f + ContainerUtils.FIELD_DELIMITER + "code" + ContainerUtils.KEY_VALUE_DELIMITER + this.g + ContainerUtils.FIELD_DELIMITER + "anchor_uid" + ContainerUtils.KEY_VALUE_DELIMITER + URLEncoder.encode(this.h, "UTF-8");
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
        r0.append(h());
        return r0.toString();
    }
}
