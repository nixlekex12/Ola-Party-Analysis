package kmm.com.hummer.im._internals.shared;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import java.util.concurrent.Semaphore;

/* JADX INFO: loaded from: classes10.dex */
public final class a {
    public static final a b = null;
    public static final a c = null;
    public static final a d = null;
    public static final a e = null;
    public static final a f = null;
    private final Handler a;

    /* JADX INFO: renamed from: kmm.com.hummer.im._internals.shared.a$a, reason: collision with other inner class name */
    class RunnableC2779a implements Runnable {
        final /* synthetic */ Runnable a;
        final /* synthetic */ a b;

        RunnableC2779a(a r1, Runnable r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.run();
        }
    }

    class b implements Runnable {
        final /* synthetic */ Runnable a;
        final /* synthetic */ Semaphore b;
        final /* synthetic */ a c;

        b(a r1, Runnable r2, Semaphore r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.run();
            this.b.release();
        }
    }

    public interface c {
        Handler getHandler();
    }

    private static class d implements c {
        private final Handler a;

        public d(@NonNull Looper r2) {
            this.a = new Handler(r2);
        }

        @Override // kmm.com.hummer.im._internals.shared.a.c
        public Handler getHandler() {
            return this.a;
        }
    }

    private static class e implements c {
        private final String a;

        public e(String r1) {
            this.a = r1;
        }

        @Override // kmm.com.hummer.im._internals.shared.a.c
        public Handler getHandler() {
            com.yy.base.taskexecutor.hook.b r0 = new com.yy.base.taskexecutor.hook.b(this.a, "\u200bkmm.com.hummer.im._internals.shared.AndroidDispatchQueue$WorkerHandler", "kmm.com.hummer.im._internals.shared.AndroidDispatchQueue$WorkerHandler#getHandler");
            com.yy.base.taskexecutor.hook.f.h(r0, "\u200bkmm.com.hummer.im._internals.shared.AndroidDispatchQueue$WorkerHandler").start();
            return new Handler(r0.getLooper());
        }
    }

    static {
        b = new a(new d(Looper.getMainLooper()));
        c = new a(new e("HMR_CBC"));
        d = new a(new e("HMR_COR"));
        e = new a(new e("HMR_SCM"));
        f = new a(new e("HMR_REP"));
    }

    public a(c r1) {
        this.a = r1.getHandler();
    }

    public void a(@NonNull Runnable r3) {
        Handler r0 = this.a;
        if (r0 != null) goto L6;
        kmm.com.hummer.im._internals.bridge.h.d("DIPAQ", kmm.com.hummer.im._internals.log.trace.a.d("async").e("runnable, run"));
        r3.run();
        return;
    L6:
        r0.post(new RunnableC2779a(this, r3));
    }

    public void b(long r2, @NonNull Runnable r4) {
        Handler r0 = this.a;
        if (r0 == null) goto L9;
        r0.postDelayed(r4, r2);
        return;
    L9:
        Thread.sleep(r2);     // Catch: InterruptedException -> L8
    L5:
        r4.run();
    }

    public Handler c() {
        return this.a;
    }

    public void d(@NonNull Runnable r5) {
        if (this.a != null) goto L7;
        r5.run();
        return;
    L7:
        if (Looper.myLooper() != this.a.getLooper()) goto L9;
        boolean r0 = true;
    L10:
        if (r0 == false) goto L12;
        r5.run();
        return;
    L12:
        Semaphore r1 = new Semaphore(0);
        this.a.post(new b(this, r5, r1));
        r1.acquireUninterruptibly(1);
        return;
    L9:
        r0 = false;
        goto L10
    }
}
