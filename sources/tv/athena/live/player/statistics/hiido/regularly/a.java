package tv.athena.live.player.statistics.hiido.regularly;

import com.huawei.hms.framework.common.ContainerUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final class a extends tv.athena.live.player.statistics.hiido.a {
    public static final C2875a e = null;
    private tv.athena.live.player.statistics.hiido.a a;
    private int b;
    private int c;
    private int d;

    /* JADX INFO: renamed from: tv.athena.live.player.statistics.hiido.regularly.a$a, reason: collision with other inner class name */
    @Metadata
    public static final class C2875a {
        private C2875a() {
        }

        public /* synthetic */ C2875a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @Metadata
    public static final class b {
        private final a a;

        public b() {
            this.a = new a(null);
        }

        @NotNull
        public final a a() {
            return this.a;
        }

        @NotNull
        public final b b(@NotNull tv.athena.live.player.statistics.hiido.a r2) {
            Intrinsics.g(r2, "hiidoContent");
            a.b(this.a, r2);
            return this;
        }

        @NotNull
        public final b c(int r2) {
            a.c(this.a, r2);
            return this;
        }

        @NotNull
        public final b d(int r2) {
            a.d(this.a, r2);
            return this;
        }

        @NotNull
        public final b e(int r2) {
            a.e(this.a, r2);
            return this;
        }
    }

    static {
        e = new C2875a(null);
    }

    private a() {
        this.b = -1;
        this.c = -1;
        this.d = -1;
    }

    public /* synthetic */ a(DefaultConstructorMarker r1) {
        this();
    }

    public static final /* synthetic */ void b(a r0, tv.athena.live.player.statistics.hiido.a r1) {
        r0.a = r1;
    }

    public static final /* synthetic */ void c(a r0, int r1) {
        r0.b = r1;
    }

    public static final /* synthetic */ void d(a r0, int r1) {
        r0.d = r1;
    }

    public static final /* synthetic */ void e(a r0, int r1) {
        r0.c = r1;
    }

    private final String f() {
        String r0 = "nt" + ContainerUtils.KEY_VALUE_DELIMITER + this.b + ContainerUtils.FIELD_DELIMITER + "sd1" + ContainerUtils.KEY_VALUE_DELIMITER + this.c + ContainerUtils.FIELD_DELIMITER + "pt" + ContainerUtils.KEY_VALUE_DELIMITER + this.d;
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
        r0.append(f());
        return r0.toString();
    }
}
