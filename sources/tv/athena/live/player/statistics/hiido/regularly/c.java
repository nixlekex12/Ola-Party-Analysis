package tv.athena.live.player.statistics.hiido.regularly;

import com.huawei.hms.framework.common.ContainerUtils;
import java.net.URLEncoder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final class c extends tv.athena.live.player.statistics.hiido.a {
    public static final a j = null;
    private tv.athena.live.player.statistics.hiido.a a;
    private int b;
    private int c;
    private int d;
    private int e;
    private int f;
    private int g;
    private int h;
    private String i;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @Metadata
    public static final class b {
        private c a;

        public b() {
            this.a = new c(null);
        }

        @NotNull
        public final c a() {
            return this.a;
        }

        @NotNull
        public final b b(@NotNull String r2) {
            Intrinsics.g(r2, "a2upExt");
            c.c(this.a, r2);
            return this;
        }

        @NotNull
        public final b c(int r2) {
            c.b(this.a, r2);
            return this;
        }

        @NotNull
        public final b d(@NotNull tv.athena.live.player.statistics.hiido.a r2) {
            Intrinsics.g(r2, "abstractHiidoContent");
            c.d(this.a, r2);
            return this;
        }

        @NotNull
        public final b e(int r2) {
            c.e(this.a, r2);
            return this;
        }

        @NotNull
        public final b f(int r2) {
            c.f(this.a, r2);
            return this;
        }

        @NotNull
        public final b g(int r2) {
            c.g(this.a, r2);
            return this;
        }

        @NotNull
        public final b h(int r2) {
            c.h(this.a, r2);
            return this;
        }

        @NotNull
        public final b i(int r2) {
            c.i(this.a, r2);
            return this;
        }

        @NotNull
        public final b j(int r2) {
            c.j(this.a, r2);
            return this;
        }
    }

    static {
        j = new a(null);
    }

    private c() {
        this.b = -1;
        this.c = -1;
        this.d = -1;
        this.e = -1;
        this.f = -1;
        this.g = -1;
        this.h = -1;
        this.i = "";
    }

    public /* synthetic */ c(DefaultConstructorMarker r1) {
        this();
    }

    public static final /* synthetic */ void b(c r0, int r1) {
        r0.h = r1;
    }

    public static final /* synthetic */ void c(c r0, String r1) {
        r0.i = r1;
    }

    public static final /* synthetic */ void d(c r0, tv.athena.live.player.statistics.hiido.a r1) {
        r0.a = r1;
    }

    public static final /* synthetic */ void e(c r0, int r1) {
        r0.b = r1;
    }

    public static final /* synthetic */ void f(c r0, int r1) {
        r0.c = r1;
    }

    public static final /* synthetic */ void g(c r0, int r1) {
        r0.d = r1;
    }

    public static final /* synthetic */ void h(c r0, int r1) {
        r0.e = r1;
    }

    public static final /* synthetic */ void i(c r0, int r1) {
        r0.f = r1;
    }

    public static final /* synthetic */ void j(c r0, int r1) {
        r0.g = r1;
    }

    private final String k() {
        String r0 = "s1" + ContainerUtils.KEY_VALUE_DELIMITER + this.b + ContainerUtils.FIELD_DELIMITER + "s2" + ContainerUtils.KEY_VALUE_DELIMITER + this.c + ContainerUtils.FIELD_DELIMITER + "s3" + ContainerUtils.KEY_VALUE_DELIMITER + this.d + ContainerUtils.FIELD_DELIMITER + "s4" + ContainerUtils.KEY_VALUE_DELIMITER + this.e + ContainerUtils.FIELD_DELIMITER + "s5" + ContainerUtils.KEY_VALUE_DELIMITER + this.f + ContainerUtils.FIELD_DELIMITER + "a2up" + ContainerUtils.KEY_VALUE_DELIMITER + this.h + ContainerUtils.FIELD_DELIMITER + "a2upExt" + ContainerUtils.KEY_VALUE_DELIMITER + URLEncoder.encode(this.i, "UTF-8") + ContainerUtils.FIELD_DELIMITER + "s6" + ContainerUtils.KEY_VALUE_DELIMITER + this.g;
        Intrinsics.d(r0, "contents.toString()");
        return r0;
    }

    @Override // tv.athena.live.player.statistics.hiido.a
    @NotNull
    public String a() {
        StringBuilder r0 = new StringBuilder();
        tv.athena.live.player.statistics.hiido.a r1 = this.a;
        if (r1 == null) goto L5;
        String r2 = r1.a();
    L6:
        r0.append(r2);
        r0.append(ContainerUtils.FIELD_DELIMITER);
        r0.append(k());
        return r0.toString();
    L5:
        r2 = null;
        goto L6
    }
}
