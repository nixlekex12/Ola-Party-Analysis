package tv.athena.klog.api;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final class KLog {
    public static final KLog INSTANCE = null;

    @Nullable
    private static ILog mLogImpl;

    static {
        INSTANCE = new KLog();
    }

    private KLog() {
    }

    @JvmStatic
    public static final void d(@NotNull String r1, @NotNull String r2) {
        Intrinsics.g(r1, RemoteMessageConst.Notification.TAG);
        Intrinsics.g(r2, CrashHianalyticsData.MESSAGE);
        ILog r0 = mLogImpl;
        if (r0 == null) goto L6;
        r0.d(r1, r2);
        return;
    }

    @JvmStatic
    public static final void d(@NotNull String r2, @NotNull String r3, @NotNull Object... r4) {
        Intrinsics.g(r2, RemoteMessageConst.Notification.TAG);
        Intrinsics.g(r3, "format");
        Intrinsics.g(r4, "args");
        ILog r0 = mLogImpl;
        if (r0 == null) goto L6;
        r0.d(r2, r3, Arrays.copyOf(r4, r4.length));
        return;
    }

    @JvmStatic
    public static final void d(@NotNull String r1, @NotNull Function0<? extends Object> r2) {
        Intrinsics.g(r1, RemoteMessageConst.Notification.TAG);
        Intrinsics.g(r2, CrashHianalyticsData.MESSAGE);
        ILog r0 = mLogImpl;
        if (r0 == null) goto L6;
        r0.d(r1, r2);
        return;
    }

    @JvmStatic
    public static final void e(@NotNull String r7, @NotNull String r8) {
        Intrinsics.g(r7, RemoteMessageConst.Notification.TAG);
        Intrinsics.g(r8, CrashHianalyticsData.MESSAGE);
        ILog r1 = mLogImpl;
        if (r1 == null) goto L6;
        ILog.DefaultImpls.e$default(r1, r7, r8, null, 4, null);
        return;
    }

    @JvmStatic
    public static final void e(@NotNull String r2, @NotNull String r3, @Nullable Throwable r4, @NotNull Object... r5) {
        Intrinsics.g(r2, RemoteMessageConst.Notification.TAG);
        Intrinsics.g(r3, "format");
        Intrinsics.g(r5, "args");
        ILog r0 = mLogImpl;
        if (r0 == null) goto L6;
        r0.e(r2, r3, r4, Arrays.copyOf(r5, r5.length));
        return;
    }

    @JvmStatic
    public static final void e(@NotNull String r3, @NotNull String r4, @NotNull Object... r5) {
        Intrinsics.g(r3, RemoteMessageConst.Notification.TAG);
        Intrinsics.g(r4, "format");
        Intrinsics.g(r5, "args");
        ILog r0 = mLogImpl;
        if (r0 == null) goto L6;
        r0.e(r3, r4, null, Arrays.copyOf(r5, r5.length));
        return;
    }

    @JvmStatic
    public static final void e(@NotNull String r1, @NotNull Function0<? extends Object> r2, @Nullable Throwable r3) {
        Intrinsics.g(r1, RemoteMessageConst.Notification.TAG);
        Intrinsics.g(r2, CrashHianalyticsData.MESSAGE);
        ILog r0 = mLogImpl;
        if (r0 == null) goto L6;
        r0.e(r1, r2, r3);
        return;
    }

    public static /* synthetic */ void e$default(String r0, String r1, Throwable r2, Object[] r3, int r4, Object r5) {
        if ((r4 & 4) == 0) goto L5;
        r2 = null;
    L5:
        e(r0, r1, r2, r3);
    }

    public static /* synthetic */ void e$default(String r0, Function0 r1, Throwable r2, int r3, Object r4) {
        if ((r3 & 4) == 0) goto L5;
        r2 = null;
    L5:
        e(r0, r1, r2);
    }

    @JvmStatic
    public static final void i(@NotNull String r1, @NotNull String r2) {
        Intrinsics.g(r1, RemoteMessageConst.Notification.TAG);
        Intrinsics.g(r2, CrashHianalyticsData.MESSAGE);
        ILog r0 = mLogImpl;
        if (r0 == null) goto L6;
        r0.i(r1, r2);
        return;
    }

    @JvmStatic
    public static final void i(@NotNull String r2, @NotNull String r3, @NotNull Object... r4) {
        Intrinsics.g(r2, RemoteMessageConst.Notification.TAG);
        Intrinsics.g(r3, "format");
        Intrinsics.g(r4, "args");
        ILog r0 = mLogImpl;
        if (r0 == null) goto L6;
        r0.i(r2, r3, Arrays.copyOf(r4, r4.length));
        return;
    }

    @JvmStatic
    public static final void i(@NotNull String r1, @NotNull Function0<? extends Object> r2) {
        Intrinsics.g(r1, RemoteMessageConst.Notification.TAG);
        Intrinsics.g(r2, CrashHianalyticsData.MESSAGE);
        ILog r0 = mLogImpl;
        if (r0 == null) goto L6;
        r0.i(r1, r2);
        return;
    }

    @JvmStatic
    public static final void v(@NotNull String r1, @NotNull String r2) {
        Intrinsics.g(r1, RemoteMessageConst.Notification.TAG);
        Intrinsics.g(r2, CrashHianalyticsData.MESSAGE);
        ILog r0 = mLogImpl;
        if (r0 == null) goto L6;
        r0.v(r1, r2);
        return;
    }

    @JvmStatic
    public static final void v(@NotNull String r2, @NotNull String r3, @NotNull Object... r4) {
        Intrinsics.g(r2, RemoteMessageConst.Notification.TAG);
        Intrinsics.g(r3, "format");
        Intrinsics.g(r4, "args");
        ILog r0 = mLogImpl;
        if (r0 == null) goto L6;
        r0.v(r2, r3, Arrays.copyOf(r4, r4.length));
        return;
    }

    @JvmStatic
    public static final void v(@NotNull String r1, @NotNull Function0<? extends Object> r2) {
        Intrinsics.g(r1, RemoteMessageConst.Notification.TAG);
        Intrinsics.g(r2, CrashHianalyticsData.MESSAGE);
        ILog r0 = mLogImpl;
        if (r0 == null) goto L6;
        r0.v(r1, r2);
        return;
    }

    @JvmStatic
    public static final void w(@NotNull String r1, @NotNull String r2) {
        Intrinsics.g(r1, RemoteMessageConst.Notification.TAG);
        Intrinsics.g(r2, CrashHianalyticsData.MESSAGE);
        ILog r0 = mLogImpl;
        if (r0 == null) goto L6;
        r0.w(r1, r2);
        return;
    }

    @JvmStatic
    public static final void w(@NotNull String r2, @NotNull String r3, @NotNull Object... r4) {
        Intrinsics.g(r2, RemoteMessageConst.Notification.TAG);
        Intrinsics.g(r3, "format");
        Intrinsics.g(r4, "args");
        ILog r0 = mLogImpl;
        if (r0 == null) goto L6;
        r0.w(r2, r3, Arrays.copyOf(r4, r4.length));
        return;
    }

    @JvmStatic
    public static final void w(@NotNull String r1, @NotNull Function0<? extends Object> r2) {
        Intrinsics.g(r1, RemoteMessageConst.Notification.TAG);
        Intrinsics.g(r2, CrashHianalyticsData.MESSAGE);
        ILog r0 = mLogImpl;
        if (r0 == null) goto L6;
        r0.w(r1, r2);
        return;
    }

    @Nullable
    public final ILog getMLogImpl() {
        return mLogImpl;
    }

    public final void setMLogImpl(@Nullable ILog r1) {
        mLogImpl = r1;
    }
}
