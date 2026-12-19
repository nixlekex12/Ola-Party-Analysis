package androidx.core.os;

import android.os.CancellationSignal;
import androidx.annotation.DoNotInline;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    private boolean a;
    private b b;
    private Object c;
    private boolean d;

    /* JADX INFO: renamed from: androidx.core.os.a$a, reason: collision with other inner class name */
    @RequiresApi
    static class C0042a {
        @DoNotInline
        static void a(Object r0) {
            ((CancellationSignal) r0).cancel();
        }

        @DoNotInline
        static CancellationSignal b() {
            return new CancellationSignal();
        }
    }

    public interface b {
        void onCancel();
    }

    public a() {
    }

    private void e() {
    L3:
        if (this.d == false) goto L7;
        wait();     // Catch: InterruptedException -> L6
        goto L3
    }

    public void a() {
        monitor-enter(this);
    L31:
        th = move-exception;
        throw th;
    L4:
        if (this.a == false) goto L7;
        monitor-exit(this);     // Catch: Throwable -> L31
        return;
    L7:
        this.a = true;     // Catch: Throwable -> L31
        this.d = true;     // Catch: Throwable -> L31
        b r0 = this.b;     // Catch: Throwable -> L31
        Object r1 = this.c;     // Catch: Throwable -> L31
        monitor-exit(this);     // Catch: Throwable -> L31
        if (r0 != null) goto L39;
    L14:
        if (r1 == null) goto L24;
        C0042a.a(r1);     // Catch: Throwable -> L12
    L12:
        th = move-exception;
        monitor-enter(this);
        this.d = false;     // Catch: Throwable -> L21
        notifyAll();     // Catch: Throwable -> L21
        throw th;
    L21:
        th = move-exception;
        throw th;
    L24:
        monitor-enter(this);
        this.d = false;     // Catch: Throwable -> L28
        notifyAll();     // Catch: Throwable -> L28
        monitor-exit(this);     // Catch: Throwable -> L28
        return;
    L28:
        th = move-exception;
        throw th;
    L39:
        r0.onCancel();     // Catch: Throwable -> L12
        goto L14
    }

    @Nullable
    public Object b() {
        monitor-enter(this);
    L11:
        th = move-exception;
        throw th;
    L4:
        if (this.c != null) goto L8;
        CancellationSignal r0 = C0042a.b();     // Catch: Throwable -> L11
        this.c = r0;     // Catch: Throwable -> L11
        if (this.a == false) goto L8;
        C0042a.a(r0);     // Catch: Throwable -> L11
    L8:
        Object r1 = this.c;     // Catch: Throwable -> L11
        monitor-exit(this);     // Catch: Throwable -> L11
        return r1;
    }

    public boolean c() {
        monitor-enter(this);
        boolean r0 = this.a;     // Catch: Throwable -> L6
        monitor-exit(this);     // Catch: Throwable -> L6
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    public void d(@Nullable b r2) {
        monitor-enter(this);
        e();     // Catch: Throwable -> L16
        if (this.b != r2) goto L7;
        monitor-exit(this);     // Catch: Throwable -> L16
        return;
    L7:
        this.b = r2;     // Catch: Throwable -> L16
        if (this.a == false) goto L14;
        if (r2 == null) goto L14;
        monitor-exit(this);     // Catch: Throwable -> L16
        r2.onCancel();
        return;
    L14:
        monitor-exit(this);     // Catch: Throwable -> L16
        return;
    L16:
        th = move-exception;
        throw th;
    }
}
