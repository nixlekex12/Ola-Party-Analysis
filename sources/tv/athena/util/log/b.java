package tv.athena.util.log;

import android.util.Log;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final class b {

    @Nullable
    private static a a;
    public static final b b = null;

    static {
        b = new b();
    }

    private b() {
    }

    @JvmStatic
    public static final void a(@NotNull String r2, @NotNull String r3, @Nullable Throwable r4, @NotNull Object... r5) {
        Intrinsics.g(r2, RemoteMessageConst.Notification.TAG);
        Intrinsics.g(r3, "format");
        Intrinsics.g(r5, "args");
        a r0 = a;
        if (r0 == null) goto L6;
        if (r0 == null) goto L11;
        r0.e(r2, r3, r4, Arrays.copyOf(r5, r5.length));
        return;
    L11:
        return;
    L6:
        if (r4 == null) goto L8;
        String r6 = tv.athena.util.extension.a.a(r3 + " \nException occurs at " + Log.getStackTraceString(r4), Arrays.copyOf(r5, r5.length));
    L9:
        Log.e(r2, r6);
        return;
    L8:
        r6 = tv.athena.util.extension.a.a(r3, Arrays.copyOf(r5, r5.length));
        goto L9
    }

    @JvmStatic
    public static final void b(@NotNull String r2, @NotNull String r3, @NotNull Object... r4) {
        Intrinsics.g(r2, RemoteMessageConst.Notification.TAG);
        Intrinsics.g(r3, "format");
        Intrinsics.g(r4, "args");
        a r0 = a;
        if (r0 == null) goto L6;
        if (r0 == null) goto L8;
        r0.i(r2, r3, Arrays.copyOf(r4, r4.length));
        return;
    L8:
        return;
    L6:
        Log.i(r2, tv.athena.util.extension.a.a(r3, Arrays.copyOf(r4, r4.length)));
    }
}
