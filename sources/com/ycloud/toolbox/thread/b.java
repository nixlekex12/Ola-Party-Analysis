package com.ycloud.toolbox.thread;

import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.os.Process;
import com.ycloud.toolbox.log.c;
import com.yy.base.taskexecutor.hook.f;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes5.dex */
public final class b {
    private static final String[] h = null;
    private Handler a;
    private HandlerThread b;
    private String c;
    private int d;
    private InterfaceC0720b e;
    private final Handler.Callback f;
    private AtomicInteger g;

    class a implements Handler.Callback {
        final /* synthetic */ b a;

        a(b r1) {
            this.a = r1;
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message r2) {
            switch(r2.what) {
                case -10004: goto L8;
                case -10003: goto L7;
                case -10002: goto L6;
                case -10001: goto L5;
                default: goto L4;
            };
        L4:
            b.c(this.a).handleMessage(r2);
            return false;
        L5:
            b.a(this.a);
            return false;
        L6:
            b.b(this.a);
            return false;
        L7:
            b.c(this.a).onPause();
            return false;
        L8:
            b.c(this.a).onResume();
            return false;
        }
    }

    /* JADX INFO: renamed from: com.ycloud.toolbox.thread.b$b, reason: collision with other inner class name */
    public interface InterfaceC0720b {
        void handleMessage(Message r1);

        void onPause();

        void onResume();

        void onStart();

        void onStop();
    }

    static {
        h = new String[]{"None", "Ready", "Running", "Paused", "Stopped"};
    }

    public b(String r3) {
        this.c = "ymrthread";
        this.d = -2;
        this.f = new a(this);
        this.g = new AtomicInteger(1);
        if (r3 == null) goto L6;
        this.c = r3;
        return;
    }

    static /* synthetic */ void a(b r0) {
        r0.e();
    }

    static /* synthetic */ void b(b r0) {
        r0.f();
    }

    static /* synthetic */ InterfaceC0720b c(b r0) {
        return r0.e;
    }

    private void e() {
        int r0 = Process.myTid();
        Thread r1 = Thread.currentThread();
        c.j(this, String.format("internalStart [%s] sdk_ver:%d, tid:%d, %d, priority:%d, %d", new Object[]{r1.getName(), Integer.valueOf(Build.VERSION.SDK_INT), Integer.valueOf(r0), Long.valueOf(r1.getId()), Integer.valueOf(Process.getThreadPriority(r0)), Integer.valueOf(r1.getPriority())}));
        this.e.onStart();
    }

    private void f() {
        this.e.onStop();
        int r0 = Build.VERSION.SDK_INT;
        int r1 = Process.myTid();
        Thread r2 = Thread.currentThread();
        c.j(this, String.format("internalStop [%s] sdk_ver:%d, tid:%d, %d, priority:%d, %d", new Object[]{r2.getName(), Integer.valueOf(r0), Integer.valueOf(r1), Long.valueOf(r2.getId()), Integer.valueOf(Process.getThreadPriority(r1)), Integer.valueOf(r2.getPriority())}));
    }

    private static int g(int r2) {
        if (r2 <= 19) goto L5;
        r2 = 19;
    L8:
        return ((r2 - 19) * 9) / (-27);
    L5:
        if (r2 >= (-8)) goto L8;
        r2 = -8;
        goto L8
    }

    public Handler d() {
        return this.a;
    }

    public void h(int r2) {
        monitor-enter(this);
        Handler r0 = this.a;     // Catch: Throwable -> L8
        if (r0 == null) goto L6;
        r0.removeMessages(r2);     // Catch: Throwable -> L8
    L6:
        monitor-exit(this);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        throw th;
    }

    public boolean i(int r3) {
        return j(r3, 0);
    }

    public boolean j(int r5, long r6) {
        monitor-enter(this);
        int r0 = this.g.get();     // Catch: Throwable -> L17
        Handler r1 = this.a;     // Catch: Throwable -> L17
        if (r1 == null) goto L10;
        if (r0 == 2) goto L7;
        if (r0 != 3) goto L10;
    L7:
        boolean r7 = r1.sendEmptyMessageDelayed(r5, r6);     // Catch: Throwable -> L17
        monitor-exit(this);     // Catch: Throwable -> L17
        return r7;
    L10:
        Object[] r8 = new Object[3];     // Catch: Throwable -> L17
        HandlerThread r2 = this.b;     // Catch: Throwable -> L17
        if (r2 == null) goto L13;
        String r3 = r2.getName();     // Catch: Throwable -> L17
    L14:
        r8[0] = r3;     // Catch: Throwable -> L17
        r8[1] = Integer.valueOf(r5);     // Catch: Throwable -> L17
        r8[2] = h[r0];     // Catch: Throwable -> L17
        c.e(this, String.format("[%s] sendEmptyMessageDelayed(%d) failed. mThreadStatus = %s", r8));     // Catch: Throwable -> L17
        monitor-exit(this);     // Catch: Throwable -> L17
        return false;
    L13:
        r3 = this.c;     // Catch: Throwable -> L17
    L17:
        th = move-exception;
        throw th;
    }

    public boolean k(Message r3) {
        return l(r3, 0);
    }

    public boolean l(Message r5, long r6) {
        monitor-enter(this);
        int r0 = this.g.get();     // Catch: Throwable -> L18
        Handler r1 = this.a;     // Catch: Throwable -> L18
        if (r1 == null) goto L11;
        if (r0 != 2) goto L7;
    L8:
        boolean r7 = r1.sendMessageDelayed(r5, r6);     // Catch: Throwable -> L18
        monitor-exit(this);     // Catch: Throwable -> L18
        return r7;
    L7:
        if (r0 == 3) goto L8;
    L11:
        Object[] r8 = new Object[2];     // Catch: Throwable -> L18
        HandlerThread r9 = this.b;     // Catch: Throwable -> L18
        if (r9 == null) goto L14;
        String r10 = r9.getName();     // Catch: Throwable -> L18
    L15:
        r8[0] = r10;     // Catch: Throwable -> L18
        r8[1] = h[r0];     // Catch: Throwable -> L18
        c.e(this, String.format("[%s] sendMessageDelayed() failed. mThreadStatus = %s", r8));     // Catch: Throwable -> L18
        monitor-exit(this);     // Catch: Throwable -> L18
        return false;
    L14:
        r10 = this.c;     // Catch: Throwable -> L18
    L18:
        th = move-exception;
        throw th;
    }

    public void m(InterfaceC0720b r2) {
        this.e = r2;
        if (r2 == null) goto L6;
        return;
    L6:
        throw new RuntimeException("mCallback is not set!");
    }

    public void n(int r2) {
        this.d = r2;
        monitor-enter(this);
        HandlerThread r3 = this.b;     // Catch: Throwable -> L9
        if (r3 == null) goto L7;
        r3.setPriority(this.d);     // Catch: Throwable -> L9
    L7:
        monitor-exit(this);     // Catch: Throwable -> L9
        return;
    L9:
        th = move-exception;
        throw th;
    }

    public void o() {
        if (this.e == null) goto L12;
        monitor-enter(this);
        this.g.set(2);     // Catch: Throwable -> L8
        com.yy.base.taskexecutor.hook.b r0 = new com.yy.base.taskexecutor.hook.b(this.c, this.d, "\u200bcom.ycloud.toolbox.thread.YMRThread", "com.ycloud.toolbox.thread.YMRThread#start");     // Catch: Throwable -> L8
        this.b = r0;     // Catch: Throwable -> L8
        r0.setPriority(g(this.d));     // Catch: Throwable -> L8
        f.h(this.b, "\u200bcom.ycloud.toolbox.thread.YMRThread").start();     // Catch: Throwable -> L8
        Handler r1 = new Handler(this.b.getLooper(), this.f);     // Catch: Throwable -> L8
        this.a = r1;     // Catch: Throwable -> L8
        c.j(this, String.format("start [%s] %s", new Object[]{this.c, r1.toString()}));     // Catch: Throwable -> L8
        this.a.sendEmptyMessage(-10001);     // Catch: Throwable -> L8
        monitor-exit(this);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        throw th;
    L12:
        throw new RuntimeException("mCallback is null");
    }

    public void p() {
        monitor-enter(this);
        int r0 = this.g.get();     // Catch: Throwable -> L23
        if (this.a == null) goto L7;
        if (r0 == 4) goto L7;
        this.g.set(4);     // Catch: Throwable -> L23
        this.a.removeMessages(-10002);     // Catch: Throwable -> L23
        this.a.sendEmptyMessage(-10002);     // Catch: Throwable -> L23
    L12:
        monitor-exit(this);     // Catch: Throwable -> L23
        if (r0 == 4) goto L30;
        HandlerThread r1 = this.b;
        if (r1 == null) goto L31;
        c.j(this, String.format("[%s] stop HandlerThread status (%d).", new Object[]{r1.getName(), Integer.valueOf(r0)}));
        this.b.quitSafely();     // Catch: InterruptedException -> L19
        int r2 = this.b.getThreadId();     // Catch: InterruptedException -> L19
        this.b.join();     // Catch: InterruptedException -> L19
        c.j(this, String.format("[%s] stop HandlerThread(%d).", new Object[]{this.b.getName(), Integer.valueOf(r2)}));     // Catch: InterruptedException -> L19
    L21:
        this.b = null;
        this.a = null;
        return;
    L19:
        e = move-exception;
        c.v(this, String.format("[%s] stop InterruptedException (%s).", new Object[]{this.b.getName(), e.getMessage()}));
        goto L21
    L31:
        return;
    L30:
        return;
    L7:
        Object[] r6 = new Object[2];     // Catch: Throwable -> L23
        HandlerThread r7 = this.b;     // Catch: Throwable -> L23
        if (r7 == null) goto L10;
        String r8 = r7.getName();     // Catch: Throwable -> L23
    L11:
        r6[0] = r8;     // Catch: Throwable -> L23
        r6[1] = h[r0];     // Catch: Throwable -> L23
        c.v(this, String.format("stop [%s] already stopped? mThreadStatus = %s", r6));     // Catch: Throwable -> L23
        goto L12
    L10:
        r8 = this.c;     // Catch: Throwable -> L23
    L23:
        th = move-exception;
        throw th;
    }
}
