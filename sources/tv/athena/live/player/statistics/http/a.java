package tv.athena.live.player.statistics.http;

import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tv.athena.live.player.statistics.StatisticsReport;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public abstract class a {
    private static final String e = null;
    public static final C2877a f = null;
    private int a;
    private String b;
    private int c;
    private String d;

    /* JADX INFO: renamed from: tv.athena.live.player.statistics.http.a$a, reason: collision with other inner class name */
    @Metadata
    public static final class C2877a {
        private C2877a() {
        }

        public /* synthetic */ C2877a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        f = new C2877a(null);
        String r0 = a.class.getSimpleName();
        Intrinsics.d(r0, "AbstractStatisticsHttp::class.java.simpleName");
        e = r0;
    }

    public a() {
        this.a = 2;
    }

    private final boolean b(String r2, String r3) {
        this.c = -1;
        this.d = null;
        c.a r4 = c.a(r2, r3);
        this.c = r4.b;
        this.d = r4.c;
        return r4.a;
    }

    private final String c() {
        if (StatisticsReport.e.a().f() == false) goto L6;
        return d();
    L6:
        return e();
    }

    protected final boolean a(@NotNull String r2, @NotNull String r3) {
        Intrinsics.g(r2, "urlAddr");
        Intrinsics.g(r3, RemoteMessageConst.Notification.CONTENT);
        return b(r2, r3);
    }

    @Nullable
    public String d() {
        return this.b;
    }

    @Nullable
    protected abstract String e();

    protected abstract boolean f(@Nullable String r1, @Nullable String r2, int r3);

    public boolean g(@NotNull String r4) {
        Intrinsics.g(r4, RemoteMessageConst.Notification.CONTENT);
        tv.athena.live.utils.a.f(e, "to send content = " + r4);
        return h(r4);
    }

    protected final boolean h(@Nullable String r3) {
        return f(c(), r3, this.a);
    }
}
