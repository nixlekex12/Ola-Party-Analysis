package tv.athena.klog.hide.writer;

import android.os.Looper;
import android.os.Process;
import android.util.Log;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.taskexecutor.hook.f;
import java.util.Arrays;
import java.util.Queue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import tv.athena.klog.api.IKLogFlush;
import tv.athena.klog.api.LogLevel;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final class a {
    private static AtomicBoolean a;
    private static int b;
    private static long c;
    private static Queue<tv.athena.klog.hide.util.a> d;
    private static b e;

    @NotNull
    private static final Lock f = null;

    @NotNull
    private static final Condition g = null;
    private static int h;
    public static final a i = null;

    static {
        i = new a();
        a = new AtomicBoolean(false);
        d = new LinkedBlockingQueue();
        ReentrantLock r0 = new ReentrantLock();
        f = r0;
        Condition r1 = r0.newCondition();
        Intrinsics.d(r1, "lock.newCondition()");
        g = r1;
        h = -2;
    }

    private a() {
    }

    private final void l(int r3, String r4, String r5, String r6, int r7, int r8, long r9, long r11, String r13) {
        tv.athena.klog.hide.util.a r0 = tv.athena.klog.hide.util.a.z.a();
        r0.U(7);
        r0.G(r3);
        r0.R(r4);
        r0.C(r5);
        r0.F(r6);
        r0.L(r13);
        r0.H(r7);
        r0.O(r8);
        r0.S(r9);
        r0.J(r11);
        o(r0);
    }

    private final void m(int r3, String r4, String r5, String r6, int r7, int r8, long r9, long r11, String r13, Object... r14) {
        tv.athena.klog.hide.util.a r0 = tv.athena.klog.hide.util.a.z.a();
        r0.U(7);
        r0.G(r3);
        r0.R(r4);
        r0.C(r5);
        r0.F(r6);
        r0.E(r13);
        r0.A(r14);
        r0.H(r7);
        r0.O(r8);
        r0.S(r9);
        r0.J(r11);
        o(r0);
    }

    private final void o(tv.athena.klog.hide.util.a r2) {
        d.add(r2);
        Lock r3 = f;     // Catch: Exception -> L10
        if (r3.tryLock() == false) goto L20;
        g.signal();     // Catch: Throwable -> L7
        r3.unlock();     // Catch: Exception -> L10
        return;
    L7:
        th = move-exception;
        f.unlock();     // Catch: Exception -> L10
        throw th;     // Catch: Exception -> L10
    L20:
        return;
    L10:
        e = move-exception;
        String r4 = e.getMessage();
        if (r4 != null) goto L15;
        r4 = "";
    L15:
        Log.w("postMessage", r4);
    }

    public final void a(@NotNull String r14, @NotNull String r15, @NotNull String r16, int r17, long r18, @NotNull String r20) {
        Intrinsics.g(r14, RemoteMessageConst.Notification.TAG);
        Intrinsics.g(r15, "fileName");
        Intrinsics.g(r16, "funcName");
        Intrinsics.g(r20, RemoteMessageConst.MessageBody.MSG);
        if (a.get() == true) goto L5;
        return;
    L5:
        l(LogLevel.INSTANCE.getLEVEL_DEBUG(), r14, r15, r16, r17, b, r18, c, r20);
    }

    public final void b(@NotNull String r16, @NotNull String r17, @NotNull String r18, int r19, long r20, @NotNull String r22, @NotNull Object... r23) {
        Intrinsics.g(r16, RemoteMessageConst.Notification.TAG);
        Intrinsics.g(r17, "fileName");
        Intrinsics.g(r18, "funcName");
        Intrinsics.g(r22, "format");
        Intrinsics.g(r23, "args");
        if (a.get() == true) goto L5;
        return;
    L5:
        m(LogLevel.INSTANCE.getLEVEL_DEBUG(), r16, r17, r18, r19, b, r20, c, r22, Arrays.copyOf(r23, r23.length));
    }

    public final void c(@NotNull String r14, @NotNull String r15, @NotNull String r16, int r17, long r18, @NotNull String r20) {
        Intrinsics.g(r14, RemoteMessageConst.Notification.TAG);
        Intrinsics.g(r15, "fileName");
        Intrinsics.g(r16, "funcName");
        Intrinsics.g(r20, RemoteMessageConst.MessageBody.MSG);
        if (a.get() == true) goto L5;
        return;
    L5:
        l(LogLevel.INSTANCE.getLEVEL_ERROR(), r14, r15, r16, r17, b, r18, c, r20);
    }

    public final void d(@NotNull String r16, @NotNull String r17, @NotNull String r18, int r19, long r20, @NotNull String r22, @NotNull Object... r23) {
        Intrinsics.g(r16, RemoteMessageConst.Notification.TAG);
        Intrinsics.g(r17, "fileName");
        Intrinsics.g(r18, "funcName");
        Intrinsics.g(r22, "format");
        Intrinsics.g(r23, "args");
        if (a.get() == true) goto L5;
        return;
    L5:
        m(LogLevel.INSTANCE.getLEVEL_ERROR(), r16, r17, r18, r19, b, r20, c, r22, Arrays.copyOf(r23, r23.length));
    }

    public final void e() {
        if (a.get() == true) goto L5;
        return;
    L5:
        tv.athena.klog.hide.util.a r0 = tv.athena.klog.hide.util.a.z.a();
        r0.U(2);
        o(r0);
    }

    public final void f(@NotNull IKLogFlush r3) {
        Intrinsics.g(r3, "flushCallback");
        if (a.get() == true) goto L5;
        return;
    L5:
        tv.athena.klog.hide.util.a r0 = tv.athena.klog.hide.util.a.z.a();
        r0.U(2);
        r0.D(r3);
        o(r0);
    }

    @NotNull
    public final Condition g() {
        return g;
    }

    @NotNull
    public final Lock h() {
        return f;
    }

    public final void i(@NotNull String r14, @NotNull String r15, @NotNull String r16, int r17, long r18, @NotNull String r20) {
        Intrinsics.g(r14, RemoteMessageConst.Notification.TAG);
        Intrinsics.g(r15, "fileName");
        Intrinsics.g(r16, "funcName");
        Intrinsics.g(r20, RemoteMessageConst.MessageBody.MSG);
        if (a.get() == true) goto L5;
        return;
    L5:
        l(LogLevel.INSTANCE.getLEVEL_INFO(), r14, r15, r16, r17, b, r18, c, r20);
    }

    public final void j(@NotNull String r16, @NotNull String r17, @NotNull String r18, int r19, long r20, @NotNull String r22, @NotNull Object... r23) {
        Intrinsics.g(r16, RemoteMessageConst.Notification.TAG);
        Intrinsics.g(r17, "fileName");
        Intrinsics.g(r18, "funcName");
        Intrinsics.g(r22, "format");
        Intrinsics.g(r23, "args");
        if (a.get() == true) goto L5;
        return;
    L5:
        m(LogLevel.INSTANCE.getLEVEL_INFO(), r16, r17, r18, r19, b, r20, c, r22, Arrays.copyOf(r23, r23.length));
    }

    public final void k() {
        if (a.get() == true) goto L14;
        b r0 = new b(d, h);
        e = r0;
        f.h(r0, "\u200btv.athena.klog.hide.writer.FileWriter").start();
        b r1 = e;
        if (r1 == null) goto L12;
        r1.setName(f.f("writer_klog", "\u200btv.athena.klog.hide.writer.FileWriter"));
    L12:
        com.yy.hiyo.aab.aop.a.d("yylog");     // Catch: Throwable -> L9
    L10:
        a.set(true);
        return;
    L9:
        Log.w("FileWriter", "load yylog.so failed!!!");
        a.set(false);
        goto L10
    }

    public final void n(@NotNull String r3, @NotNull String r4, @NotNull String r5, int r6, @NotNull String r7, boolean r8) {
        Intrinsics.g(r3, "logDir");
        Intrinsics.g(r4, "mmapDir");
        Intrinsics.g(r5, "namePrefix");
        Intrinsics.g(r7, "publicKey");
        if (a.get() == true) goto L5;
        return;
    L5:
        b = Process.myPid();
        Looper r0 = Looper.getMainLooper();
        Intrinsics.d(r0, "Looper.getMainLooper()");
        Thread r1 = r0.getThread();
        Intrinsics.d(r1, "Looper.getMainLooper().thread");
        c = r1.getId();
        tv.athena.klog.hide.util.a r2 = tv.athena.klog.hide.util.a.z.a();
        r2.U(1);
        r2.I(r3);
        r2.K(r4);
        r2.M(r5);
        r2.G(r6);
        r2.P(r7);
        r2.B(r8);
        o(r2);
    }

    public final void p(int r3) {
        if (a.get() == true) goto L5;
        return;
    L5:
        tv.athena.klog.hide.util.a r0 = tv.athena.klog.hide.util.a.z.a();
        r0.U(5);
        r0.Q(r3);
        o(r0);
    }

    public final void q(int r3) {
        if (a.get() == true) goto L5;
        return;
    L5:
        tv.athena.klog.hide.util.a r0 = tv.athena.klog.hide.util.a.z.a();
        r0.U(4);
        r0.G(r3);
        o(r0);
    }

    public final void r(int r1) {
        h = r1;
    }

    public final void s(boolean r2) {
        if (a.get() == true) goto L5;
        return;
    L5:
        tv.athena.klog.hide.util.a r0 = tv.athena.klog.hide.util.a.z.a();
        r0.T(r2);
        r0.U(6);
        o(r0);
    }

    public final void t(@NotNull String r14, @NotNull String r15, @NotNull String r16, int r17, long r18, @NotNull String r20) {
        Intrinsics.g(r14, RemoteMessageConst.Notification.TAG);
        Intrinsics.g(r15, "fileName");
        Intrinsics.g(r16, "funcName");
        Intrinsics.g(r20, RemoteMessageConst.MessageBody.MSG);
        if (a.get() == true) goto L5;
        return;
    L5:
        l(LogLevel.INSTANCE.getLEVEL_VERBOSE(), r14, r15, r16, r17, b, r18, c, r20);
    }

    public final void u(@NotNull String r16, @NotNull String r17, @NotNull String r18, int r19, long r20, @NotNull String r22, @NotNull Object... r23) {
        Intrinsics.g(r16, RemoteMessageConst.Notification.TAG);
        Intrinsics.g(r17, "fileName");
        Intrinsics.g(r18, "funcName");
        Intrinsics.g(r22, "format");
        Intrinsics.g(r23, "args");
        if (a.get() == true) goto L5;
        return;
    L5:
        m(LogLevel.INSTANCE.getLEVEL_VERBOSE(), r16, r17, r18, r19, b, r20, c, r22, Arrays.copyOf(r23, r23.length));
    }

    public final void v(@NotNull String r14, @NotNull String r15, @NotNull String r16, int r17, long r18, @NotNull String r20) {
        Intrinsics.g(r14, RemoteMessageConst.Notification.TAG);
        Intrinsics.g(r15, "fileName");
        Intrinsics.g(r16, "funcName");
        Intrinsics.g(r20, RemoteMessageConst.MessageBody.MSG);
        if (a.get() == true) goto L5;
        return;
    L5:
        l(LogLevel.INSTANCE.getLEVEL_WARN(), r14, r15, r16, r17, b, r18, c, r20);
    }

    public final void w(@NotNull String r16, @NotNull String r17, @NotNull String r18, int r19, long r20, @NotNull String r22, @NotNull Object... r23) {
        Intrinsics.g(r16, RemoteMessageConst.Notification.TAG);
        Intrinsics.g(r17, "fileName");
        Intrinsics.g(r18, "funcName");
        Intrinsics.g(r22, "format");
        Intrinsics.g(r23, "args");
        if (a.get() == true) goto L5;
        return;
    L5:
        m(LogLevel.INSTANCE.getLEVEL_WARN(), r16, r17, r18, r19, b, r20, c, r22, Arrays.copyOf(r23, r23.length));
    }
}
