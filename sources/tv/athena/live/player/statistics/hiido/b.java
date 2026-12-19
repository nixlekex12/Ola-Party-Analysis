package tv.athena.live.player.statistics.hiido;

import com.huawei.hms.framework.common.ContainerUtils;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import java.net.URLEncoder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final class b extends tv.athena.live.player.statistics.hiido.a {
    public static final C2872b b = null;
    private String a;

    @Metadata
    public static final class a {
        private b a;

        public a() {
            this.a = new b(null);
        }

        @NotNull
        public final b a() {
            return this.a;
        }

        @NotNull
        public final a b(@NotNull String r2) {
            Intrinsics.g(r2, "act");
            b.b(this.a, r2);
            return this;
        }
    }

    /* JADX INFO: renamed from: tv.athena.live.player.statistics.hiido.b$b, reason: collision with other inner class name */
    @Metadata
    public static final class C2872b {
        private C2872b() {
        }

        public /* synthetic */ C2872b(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        b = new C2872b(null);
    }

    private b() {
        this.a = "-1";
    }

    public /* synthetic */ b(DefaultConstructorMarker r1) {
        this();
    }

    public static final /* synthetic */ void b(b r0, String r1) {
        r0.a = r1;
    }

    @Override // tv.athena.live.player.statistics.hiido.a
    @NotNull
    public String a() {
        StringBuilder r0 = new StringBuilder();
        r0.append("act");
        r0.append(ContainerUtils.KEY_VALUE_DELIMITER);
        r0.append(URLEncoder.encode(this.a, "UTF-8"));
        r0.append(ContainerUtils.FIELD_DELIMITER);
        String r4 = String.valueOf(System.currentTimeMillis() / ((long) 1000));
        r0.append(CrashHianalyticsData.TIME);
        r0.append(ContainerUtils.KEY_VALUE_DELIMITER);
        r0.append(URLEncoder.encode(r4, "UTF-8"));
        r0.append(ContainerUtils.FIELD_DELIMITER);
        r0.append("key");
        r0.append(ContainerUtils.KEY_VALUE_DELIMITER);
        r0.append(URLEncoder.encode(tv.athena.util.encode.b.f(this.a + r4 + "HiidoYYSystem"), "UTF-8"));
        String r1 = r0.toString();
        Intrinsics.d(r1, "contents.toString()");
        return r1;
    }
}
