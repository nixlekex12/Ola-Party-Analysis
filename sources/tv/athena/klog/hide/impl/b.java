package tv.athena.klog.hide.impl;

import android.util.Log;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tv.athena.klog.api.ILog;
import tv.athena.klog.api.LogLevel;
import tv.athena.util.g;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final class b implements ILog {
    private boolean a;

    public b() {
        this.a = g.d;
    }

    private final boolean a(int r6) {
        int r0 = a.l.b();
        LogLevel r1 = LogLevel.INSTANCE;
        if (r6 != r1.getLEVEL_VERBOSE()) goto L8;
        if (r0 > r1.getLEVEL_VERBOSE()) goto L17;
    L6:
        return true;
    L17:
        return false;
    L8:
        if (r6 != r1.getLEVEL_DEBUG()) goto L13;
        if (r0 <= r1.getLEVEL_DEBUG()) goto L6;
        return false;
    L13:
        if (r6 != r1.getLEVEL_INFO()) goto L6;
        if (r0 <= r1.getLEVEL_INFO()) goto L6;
        return false;
    }

    @Override // tv.athena.klog.api.ILog
    public void d(@NotNull String r10, @NotNull String r11) {
        Intrinsics.g(r10, RemoteMessageConst.Notification.TAG);
        Intrinsics.g(r11, CrashHianalyticsData.MESSAGE);
        if (a(LogLevel.INSTANCE.getLEVEL_DEBUG()) == false) goto L6;
        tv.athena.klog.hide.writer.a r1 = tv.athena.klog.hide.writer.a.i;
        Thread r0 = Thread.currentThread();
        Intrinsics.d(r0, "Thread.currentThread()");
        r1.a(r10, "", "", 0, r0.getId(), r11);
        return;
    }

    @Override // tv.athena.klog.api.ILog
    public void d(@NotNull String r11, @NotNull String r12, @NotNull Object... r13) {
        Intrinsics.g(r11, RemoteMessageConst.Notification.TAG);
        Intrinsics.g(r12, "format");
        Intrinsics.g(r13, "args");
        if (a(LogLevel.INSTANCE.getLEVEL_DEBUG()) == false) goto L6;
        tv.athena.klog.hide.writer.a r1 = tv.athena.klog.hide.writer.a.i;
        Thread r0 = Thread.currentThread();
        Intrinsics.d(r0, "Thread.currentThread()");
        r1.b(r11, "", "", 0, r0.getId(), r12, Arrays.copyOf(r13, r13.length));
        return;
    }

    @Override // tv.athena.klog.api.ILog
    public void d(@NotNull String r10, @NotNull Function0<? extends Object> r11) {
        Intrinsics.g(r10, RemoteMessageConst.Notification.TAG);
        Intrinsics.g(r11, CrashHianalyticsData.MESSAGE);
        if (a(LogLevel.INSTANCE.getLEVEL_DEBUG()) == false) goto L6;
        tv.athena.klog.hide.writer.a r1 = tv.athena.klog.hide.writer.a.i;
        Thread r0 = Thread.currentThread();
        Intrinsics.d(r0, "Thread.currentThread()");
        r1.a(r10, "", "", 0, r0.getId(), String.valueOf(r11.invoke()));
        return;
    }

    @Override // tv.athena.klog.api.ILog
    public void e(@NotNull String r10, @NotNull String r11, @Nullable Throwable r12) {
        Intrinsics.g(r10, RemoteMessageConst.Notification.TAG);
        Intrinsics.g(r11, CrashHianalyticsData.MESSAGE);
        if (this.a == false) goto L8;
        if (r12 == null) goto L6;
        String r0 = r11 + " \nException occurs at " + Log.getStackTraceString(r12);
    L7:
        Log.e(r10, r0);
        goto L8
    L6:
        r0 = r11;
    L8:
        tv.athena.klog.hide.writer.a r1 = tv.athena.klog.hide.writer.a.i;
        Thread r2 = Thread.currentThread();
        Intrinsics.d(r2, "Thread.currentThread()");
        long r6 = r2.getId();
        if (r12 == null) goto L11;
        r11 = r11 + " \nException occurs at " + Log.getStackTraceString(r12);
    L11:
        r1.c(r10, "", "", 0, r6, r11);
    }

    @Override // tv.athena.klog.api.ILog
    public void e(@NotNull String r11, @NotNull String r12, @Nullable Throwable r13, @NotNull Object... r14) {
        Intrinsics.g(r11, RemoteMessageConst.Notification.TAG);
        Intrinsics.g(r12, "format");
        Intrinsics.g(r14, "args");
        if (this.a == false) goto L8;
        if (r13 == null) goto L6;
        String r2 = tv.athena.util.extension.a.a(r12 + " \nException occurs at " + Log.getStackTraceString(r13), Arrays.copyOf(r14, r14.length));
    L7:
        Log.e(r11, r2);
        goto L8
    L6:
        r2 = tv.athena.util.extension.a.a(r12, Arrays.copyOf(r14, r14.length));
    L8:
        tv.athena.klog.hide.writer.a r3 = tv.athena.klog.hide.writer.a.i;
        Thread r5 = Thread.currentThread();
        Intrinsics.d(r5, "Thread.currentThread()");
        long r6 = r5.getId();
        if (r13 == null) goto L11;
        r3.d(r11, "", "", 0, r6, r12 + " \nException occurs at " + Log.getStackTraceString(r13), Arrays.copyOf(r14, r14.length));
        return;
    L11:
        r3.d(r11, "", "", 0, r6, r12, Arrays.copyOf(r14, r14.length));
    }

    @Override // tv.athena.klog.api.ILog
    public void e(@NotNull String r12, @NotNull Function0<? extends Object> r13, @Nullable Throwable r14) {
        Intrinsics.g(r12, RemoteMessageConst.Notification.TAG);
        Intrinsics.g(r13, CrashHianalyticsData.MESSAGE);
        if (this.a == false) goto L8;
        if (r14 == null) goto L6;
        String r0 = r13 + " \nException occurs at " + Log.getStackTraceString(r14) + " \n";
    L7:
        Log.e(r12, r0);
        goto L8
    L6:
        r0 = String.valueOf(r13.invoke());
    L8:
        tv.athena.klog.hide.writer.a r3 = tv.athena.klog.hide.writer.a.i;
        Thread r1 = Thread.currentThread();
        Intrinsics.d(r1, "Thread.currentThread()");
        long r8 = r1.getId();
        if (r14 == null) goto L11;
        String r15 = r13 + " \nException occurs at " + Log.getStackTraceString(r14) + " \n";
    L12:
        r3.c(r12, "", "", 0, r8, r15);
        return;
    L11:
        r15 = String.valueOf(r13.invoke());
        goto L12
    }

    @Override // tv.athena.klog.api.ILog
    public void i(@NotNull String r10, @NotNull String r11) {
        Intrinsics.g(r10, RemoteMessageConst.Notification.TAG);
        Intrinsics.g(r11, CrashHianalyticsData.MESSAGE);
        if (this.a == false) goto L6;
        Log.i(r10, r11);
    L6:
        if (a(LogLevel.INSTANCE.getLEVEL_INFO()) == false) goto L9;
        tv.athena.klog.hide.writer.a r1 = tv.athena.klog.hide.writer.a.i;
        Thread r0 = Thread.currentThread();
        Intrinsics.d(r0, "Thread.currentThread()");
        r1.i(r10, "", "", 0, r0.getId(), r11);
        return;
    }

    @Override // tv.athena.klog.api.ILog
    public void i(@NotNull String r11, @NotNull String r12, @NotNull Object... r13) {
        Intrinsics.g(r11, RemoteMessageConst.Notification.TAG);
        Intrinsics.g(r12, "format");
        Intrinsics.g(r13, "args");
        if (this.a == false) goto L6;
        Log.i(r11, tv.athena.util.extension.a.a(r12, Arrays.copyOf(r13, r13.length)));
    L6:
        if (a(LogLevel.INSTANCE.getLEVEL_INFO()) == false) goto L9;
        tv.athena.klog.hide.writer.a r1 = tv.athena.klog.hide.writer.a.i;
        Thread r0 = Thread.currentThread();
        Intrinsics.d(r0, "Thread.currentThread()");
        r1.j(r11, "", "", 0, r0.getId(), r12, Arrays.copyOf(r13, r13.length));
        return;
    }

    @Override // tv.athena.klog.api.ILog
    public void i(@NotNull String r10, @NotNull Function0<? extends Object> r11) {
        Intrinsics.g(r10, RemoteMessageConst.Notification.TAG);
        Intrinsics.g(r11, CrashHianalyticsData.MESSAGE);
        if (this.a == false) goto L6;
        Log.i(r10, String.valueOf(r11.invoke()));
    L6:
        if (a(LogLevel.INSTANCE.getLEVEL_INFO()) == false) goto L9;
        tv.athena.klog.hide.writer.a r1 = tv.athena.klog.hide.writer.a.i;
        Thread r0 = Thread.currentThread();
        Intrinsics.d(r0, "Thread.currentThread()");
        r1.i(r10, "", "", 0, r0.getId(), String.valueOf(r11.invoke()));
        return;
    }

    @Override // tv.athena.klog.api.ILog
    public void logcatVisible(boolean r1) {
        this.a = r1;
    }

    @Override // tv.athena.klog.api.ILog
    public void v(@NotNull String r10, @NotNull String r11) {
        Intrinsics.g(r10, RemoteMessageConst.Notification.TAG);
        Intrinsics.g(r11, CrashHianalyticsData.MESSAGE);
        if (a(LogLevel.INSTANCE.getLEVEL_VERBOSE()) == false) goto L6;
        tv.athena.klog.hide.writer.a r1 = tv.athena.klog.hide.writer.a.i;
        Thread r0 = Thread.currentThread();
        Intrinsics.d(r0, "Thread.currentThread()");
        r1.t(r10, "", "", 0, r0.getId(), r11);
        return;
    }

    @Override // tv.athena.klog.api.ILog
    public void v(@NotNull String r11, @NotNull String r12, @NotNull Object... r13) {
        Intrinsics.g(r11, RemoteMessageConst.Notification.TAG);
        Intrinsics.g(r12, "format");
        Intrinsics.g(r13, "args");
        if (a(LogLevel.INSTANCE.getLEVEL_VERBOSE()) == false) goto L6;
        tv.athena.klog.hide.writer.a r1 = tv.athena.klog.hide.writer.a.i;
        Thread r0 = Thread.currentThread();
        Intrinsics.d(r0, "Thread.currentThread()");
        r1.u(r11, "", "", 0, r0.getId(), r12, Arrays.copyOf(r13, r13.length));
        return;
    }

    @Override // tv.athena.klog.api.ILog
    public void v(@NotNull String r10, @NotNull Function0<? extends Object> r11) {
        Intrinsics.g(r10, RemoteMessageConst.Notification.TAG);
        Intrinsics.g(r11, CrashHianalyticsData.MESSAGE);
        if (a(LogLevel.INSTANCE.getLEVEL_VERBOSE()) == false) goto L6;
        tv.athena.klog.hide.writer.a r1 = tv.athena.klog.hide.writer.a.i;
        Thread r0 = Thread.currentThread();
        Intrinsics.d(r0, "Thread.currentThread()");
        r1.t(r10, "", "", 0, r0.getId(), String.valueOf(r11.invoke()));
        return;
    }

    @Override // tv.athena.klog.api.ILog
    public void w(@NotNull String r10, @NotNull String r11) {
        Intrinsics.g(r10, RemoteMessageConst.Notification.TAG);
        Intrinsics.g(r11, CrashHianalyticsData.MESSAGE);
        if (this.a == false) goto L6;
        Log.w(r10, r11);
    L6:
        if (a(LogLevel.INSTANCE.getLEVEL_INFO()) == false) goto L9;
        tv.athena.klog.hide.writer.a r1 = tv.athena.klog.hide.writer.a.i;
        Thread r0 = Thread.currentThread();
        Intrinsics.d(r0, "Thread.currentThread()");
        r1.v(r10, "", "", 0, r0.getId(), r11);
        return;
    }

    @Override // tv.athena.klog.api.ILog
    public void w(@NotNull String r11, @NotNull String r12, @NotNull Object... r13) {
        Intrinsics.g(r11, RemoteMessageConst.Notification.TAG);
        Intrinsics.g(r12, "format");
        Intrinsics.g(r13, "args");
        if (this.a == false) goto L5;
        Log.w(r11, tv.athena.util.extension.a.a(r12, Arrays.copyOf(r13, r13.length)));
    L5:
        tv.athena.klog.hide.writer.a r1 = tv.athena.klog.hide.writer.a.i;
        Thread r0 = Thread.currentThread();
        Intrinsics.d(r0, "Thread.currentThread()");
        r1.w(r11, "", "", 0, r0.getId(), r12, Arrays.copyOf(r13, r13.length));
    }

    @Override // tv.athena.klog.api.ILog
    public void w(@NotNull String r10, @NotNull Function0<? extends Object> r11) {
        Intrinsics.g(r10, RemoteMessageConst.Notification.TAG);
        Intrinsics.g(r11, CrashHianalyticsData.MESSAGE);
        if (this.a == false) goto L5;
        Log.w(r10, String.valueOf(r11.invoke()));
    L5:
        tv.athena.klog.hide.writer.a r1 = tv.athena.klog.hide.writer.a.i;
        Thread r0 = Thread.currentThread();
        Intrinsics.d(r0, "Thread.currentThread()");
        r1.v(r10, "", "", 0, r0.getId(), String.valueOf(r11.invoke()));
    }
}
