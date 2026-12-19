package tv.athena.live.player.statistics.hiido.regularly;

import com.huawei.hms.framework.common.ContainerUtils;
import java.net.URLEncoder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final class b extends tv.athena.live.player.statistics.hiido.a {
    public static final a d = null;
    private tv.athena.live.player.statistics.hiido.fpflow.b a;
    private String b;
    private String c;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    /* JADX INFO: renamed from: tv.athena.live.player.statistics.hiido.regularly.b$b, reason: collision with other inner class name */
    @Metadata
    public static final class C2876b {
        private b a;

        public C2876b() {
            this.a = new b(null);
        }

        @NotNull
        public final b a() {
            return this.a;
        }

        @NotNull
        public final C2876b b(@NotNull String r2) {
            Intrinsics.g(r2, "anchorUid");
            b.b(this.a, r2);
            return this;
        }

        @NotNull
        public final C2876b c(@NotNull tv.athena.live.player.statistics.hiido.fpflow.b r2) {
            Intrinsics.g(r2, "fpflowCommonContent");
            b.c(this.a, r2);
            return this;
        }

        @NotNull
        public final C2876b d(@NotNull String r2) {
            Intrinsics.g(r2, "os");
            b.d(this.a, r2);
            return this;
        }
    }

    static {
        d = new a(null);
    }

    private b() {
        this.b = "-1";
        this.c = "-1";
    }

    public /* synthetic */ b(DefaultConstructorMarker r1) {
        this();
    }

    public static final /* synthetic */ void b(b r0, String r1) {
        r0.c = r1;
    }

    public static final /* synthetic */ void c(b r0, tv.athena.live.player.statistics.hiido.fpflow.b r1) {
        r0.a = r1;
    }

    public static final /* synthetic */ void d(b r0, String r1) {
        r0.b = r1;
    }

    private final String e() {
        String r0 = "os" + ContainerUtils.KEY_VALUE_DELIMITER + URLEncoder.encode(this.b, "UTF-8") + ContainerUtils.FIELD_DELIMITER + "anchor_uid" + ContainerUtils.KEY_VALUE_DELIMITER + URLEncoder.encode(this.c, "UTF-8");
        Intrinsics.d(r0, "contents.toString()");
        return r0;
    }

    @Override // tv.athena.live.player.statistics.hiido.a
    @NotNull
    public String a() {
        StringBuilder r0 = new StringBuilder();
        tv.athena.live.player.statistics.hiido.fpflow.b r1 = this.a;
        if (r1 == null) goto L5;
        String r2 = r1.a();
    L6:
        r0.append(r2);
        r0.append(ContainerUtils.FIELD_DELIMITER);
        r0.append(e());
        return r0.toString();
    L5:
        r2 = null;
        goto L6
    }
}
