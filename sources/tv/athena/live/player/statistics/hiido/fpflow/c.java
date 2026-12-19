package tv.athena.live.player.statistics.hiido.fpflow;

import com.huawei.hms.framework.common.ContainerUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final class c extends tv.athena.live.player.statistics.hiido.a {
    public static final a d = null;
    private tv.athena.live.player.statistics.hiido.a a;
    private int b;
    private boolean c;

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
        private final c a;

        public b() {
            this.a = new c(null);
        }

        @NotNull
        public final c a() {
            return this.a;
        }

        @NotNull
        public final b b(@NotNull tv.athena.live.player.statistics.hiido.a r2) {
            Intrinsics.g(r2, "hiidoContent");
            c.c(this.a, r2);
            return this;
        }

        @NotNull
        public final b c(int r2) {
            c.b(this.a, r2);
            return this;
        }

        @NotNull
        public final b d(boolean r2) {
            c.d(this.a, r2);
            return this;
        }
    }

    static {
        d = new a(null);
    }

    private c() {
        this.b = -1;
    }

    public /* synthetic */ c(DefaultConstructorMarker r1) {
        this();
    }

    public static final /* synthetic */ void b(c r0, int r1) {
        r0.b = r1;
    }

    public static final /* synthetic */ void c(c r0, tv.athena.live.player.statistics.hiido.a r1) {
        r0.a = r1;
    }

    public static final /* synthetic */ void d(c r0, boolean r1) {
        r0.c = r1;
    }

    private final String e() {
        String r0 = "chps" + ContainerUtils.KEY_VALUE_DELIMITER + this.b;
        Intrinsics.d(r0, "contents.toString()");
        return r0;
    }

    @Override // tv.athena.live.player.statistics.hiido.a
    @NotNull
    public String a() {
        if (this.c == false) goto L8;
        tv.athena.live.player.statistics.hiido.a r0 = this.a;
        if (r0 != null) goto L13;
        Intrinsics.x("mHiidoContent");
    L13:
        return r0.a();
    L8:
        StringBuilder r1 = new StringBuilder();
        tv.athena.live.player.statistics.hiido.a r2 = this.a;
        if (r2 != null) goto L11;
        Intrinsics.x("mHiidoContent");
    L11:
        r1.append(r2.a());
        r1.append(ContainerUtils.FIELD_DELIMITER);
        r1.append(e());
        return r1.toString();
    }
}
