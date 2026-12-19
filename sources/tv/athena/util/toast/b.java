package tv.athena.util.toast;

import android.content.Context;
import android.widget.Toast;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import tv.athena.util.g;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final class b {
    public static final b a = null;

    static {
        a = new b();
    }

    private b() {
    }

    private final Toast a(int r2) {
        String r3 = c().getString(r2);
        Intrinsics.d(r3, "sApplication.getString(resId)");
        return b(r3);
    }

    private final Toast b(String r4) {
        Toast r5 = a.b.b(c(), r4, 1);
        r5.setGravity(17, 0, 0);
        return r5;
    }

    private final Context c() {
        return g.b();
    }

    @JvmStatic
    public static final void d(int r1) {
        a.a(r1).show();
    }

    @JvmStatic
    public static final void e(@NotNull String r1) {
        Intrinsics.g(r1, CrashHianalyticsData.MESSAGE);
        a.b(r1).show();
    }

    @JvmStatic
    public static final void f(@NotNull String r1, int r2) {
        Intrinsics.g(r1, CrashHianalyticsData.MESSAGE);
        Toast r3 = a.b(r1);
        r3.setDuration(r2);
        r3.show();
    }
}
