package io.objectbox.android;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import io.objectbox.reactive.i;
import io.objectbox.reactive.j;
import java.util.ArrayDeque;
import java.util.Deque;

/* JADX INFO: loaded from: classes10.dex */
public class c extends Handler implements j {
    private static c b;
    private final Deque<a> a;

    class a implements Runnable {
        i<Object> a;
        Object b;
        final /* synthetic */ c c;

        a(c r1) {
            this.c = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.a(this.b);
            this.a = null;
            this.b = null;
            Deque r0 = c.b(this.c);
            monitor-enter(r0);
        L9:
            th = move-exception;
            throw th;
        L5:
            if (c.b(this.c).size() >= 20) goto L7;
            c.b(this.c).add(this);     // Catch: Throwable -> L9
        L7:
            monitor-exit(r0);     // Catch: Throwable -> L9
        }
    }

    public c(Looper r1) {
        super(r1);
        this.a = new ArrayDeque();
    }

    static /* synthetic */ Deque b(c r0) {
        return r0.a;
    }

    public static synchronized j c() {
        monitor-enter(c.class);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (b != null) goto L7;
        b = new c(Looper.getMainLooper());     // Catch: Throwable -> L10
    L7:
        c r1 = b;     // Catch: Throwable -> L10
        monitor-exit(c.class);
        return r1;
    }

    @Override // io.objectbox.reactive.j
    public <T> void a(@NonNull i<T> r3, @NonNull T r4) {
        Deque<a> r0 = this.a;
        monitor-enter(r0);
        a r1 = this.a.poll();     // Catch: Throwable -> L10
        monitor-exit(r0);     // Catch: Throwable -> L10
        if (r1 != null) goto L8;
        r1 = new a(this);
    L8:
        r1.a = r3;
        r1.b = r4;
        post(r1);
        return;
    L10:
        th = move-exception;
        throw th;
    }
}
