package androidx.lifecycle;

import android.os.Handler;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes.dex */
public class b0 {
    private final o a;
    private final Handler b;
    private a c;

    static class a implements Runnable {
        private final o a;
        final Lifecycle.Event b;
        private boolean c;

        a(@NonNull o r1, Lifecycle.Event r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.c == true) goto L6;
            this.a.h(this.b);
            this.c = true;
            return;
        }
    }

    public b0(@NonNull n r2) {
        this.a = new o(r2);
        this.b = new Handler();
    }

    private void f(Lifecycle.Event r3) {
        a r0 = this.c;
        if (r0 == null) goto L5;
        r0.run();
    L5:
        a r1 = new a(this.a, r3);
        this.c = r1;
        this.b.postAtFrontOfQueue(r1);
    }

    @NonNull
    public Lifecycle a() {
        return this.a;
    }

    public void b() {
        f(Lifecycle.Event.ON_START);
    }

    public void c() {
        f(Lifecycle.Event.ON_CREATE);
    }

    public void d() {
        f(Lifecycle.Event.ON_STOP);
        f(Lifecycle.Event.ON_DESTROY);
    }

    public void e() {
        f(Lifecycle.Event.ON_START);
    }
}
