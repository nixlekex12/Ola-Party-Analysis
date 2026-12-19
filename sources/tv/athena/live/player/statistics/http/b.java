package tv.athena.live.player.statistics.http;

import android.text.TextUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.Nullable;
import tv.athena.live.basesdk.config.BaseDataConfig;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final class b extends tv.athena.live.player.statistics.http.a {
    public static final a g = null;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        g = new a(null);
    }

    public b() {
    }

    @Override // tv.athena.live.player.statistics.http.a
    @Nullable
    public String d() {
        return "http://datatest.hiido.com/c.gif";
    }

    @Override // tv.athena.live.player.statistics.http.a
    @Nullable
    protected String e() {
        if (TextUtils.isEmpty(BaseDataConfig.x()) == false) goto L6;
        return "http://hlog.hiido.com/c.gif";
    L6:
        return BaseDataConfig.x();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    @Override // tv.athena.live.player.statistics.http.a
    protected boolean f(@Nullable String r6, @Nullable String r7, int r8) {
        if (r6 != null) goto L7;
        String r9 = "url == null";
    L5:
        tv.athena.live.utils.a.c("HiidoStatisticsHttpUtil", r9);
        return false;
    L7:
        if (r7 != null) goto L9;
        r9 = "content == null";
        goto L5
    L9:
        tv.athena.live.utils.a.f("HiidoStatisticsHttpUtil", "hiido service address is " + r6);
        ?? r10 = r6;
    L23:
    L17:
        th = move-exception;
        tv.athena.live.utils.a.d("HiidoStatisticsHttpUtil", "sendContent exception", th);
        ?? r11 = r10;
    L19:
        int r2 = r8 - 1;
        if (r8 <= 0) goto L21;
        r8 = r2;
        r10 = r11;
        goto L23
    L21:
        return false;
    L12:
        if (a(r10, r7) == false) goto L15;
        tv.athena.live.utils.a.f("HiidoStatisticsHttpUtil", "Successfully sent " + r7 + " to " + r10);     // Catch: Throwable -> L17
        r10 = 1;
        return true;
    L15:
        tv.athena.live.utils.a.f("HiidoStatisticsHttpUtil", "Failed to sent " + r7 + " to " + r10);     // Catch: Throwable -> L17
        r11 = r10;
        goto L19
    }
}
