package androidx.lifecycle;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes.dex */
public class w implements n {
    private static final w j = null;
    private int a;
    private int b;
    private boolean c;
    private boolean d;
    private Handler f;
    private final o g;
    private Runnable h;
    y.a i;

    class a implements Runnable {
        final /* synthetic */ w a;

        a(w r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.f();
            this.a.g();
        }
    }

    class b implements y.a {
        final /* synthetic */ w a;

        b(w r1) {
            this.a = r1;
        }

        @Override // androidx.lifecycle.y.a
        public void onCreate() {
        }

        @Override // androidx.lifecycle.y.a
        public void onResume() {
            this.a.b();
        }

        @Override // androidx.lifecycle.y.a
        public void onStart() {
            this.a.c();
        }
    }

    class c extends f {
        final /* synthetic */ w this$0;

        class a extends f {
            final /* synthetic */ c this$1;

            a(c r1) {
                this.this$1 = r1;
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityPostResumed(@NonNull Activity r1) {
                this.this$1.this$0.b();
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityPostStarted(@NonNull Activity r1) {
                this.this$1.this$0.c();
            }
        }

        c(w r1) {
            this.this$0 = r1;
        }

        @Override // androidx.lifecycle.f, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity r2, Bundle r3) {
            if (Build.VERSION.SDK_INT >= 29) goto L6;
            y.f(r2).h(this.this$0.i);
            return;
        }

        @Override // androidx.lifecycle.f, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity r1) {
            this.this$0.a();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        @RequiresApi
        public void onActivityPreCreated(@NonNull Activity r1, @Nullable Bundle r2) {
            x.a(r1, new a(this));
        }

        @Override // androidx.lifecycle.f, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity r1) {
            this.this$0.d();
        }
    }

    static {
        j = new w();
    }

    private w() {
        this.c = true;
        this.d = true;
        this.g = new o(this);
        this.h = new a(this);
        this.i = new b(this);
    }

    @NonNull
    public static n h() {
        return j;
    }

    static void i(Context r1) {
        j.e(r1);
    }

    void a() {
        int r0 = this.b - 1;
        this.b = r0;
        if (r0 != 0) goto L6;
        this.f.postDelayed(this.h, 700);
        return;
    }

    void b() {
        int r0 = this.b + 1;
        this.b = r0;
        if (r0 == 1) goto L5;
        return;
    L5:
        if (this.c == false) goto L7;
        this.g.h(Lifecycle.Event.ON_RESUME);
        this.c = false;
        return;
    L7:
        this.f.removeCallbacks(this.h);
    }

    void c() {
        int r0 = this.a + 1;
        this.a = r0;
        if (r0 == 1) goto L5;
        return;
    L5:
        if (this.d == false) goto L9;
        this.g.h(Lifecycle.Event.ON_START);
        this.d = false;
        return;
    }

    void d() {
        this.a--;
        g();
    }

    void e(Context r3) {
        this.f = new Handler();
        this.g.h(Lifecycle.Event.ON_CREATE);
        ((Application) r3.getApplicationContext()).registerActivityLifecycleCallbacks(new c(this));
    }

    void f() {
        if (this.b != 0) goto L6;
        this.c = true;
        this.g.h(Lifecycle.Event.ON_PAUSE);
        return;
    }

    void g() {
        if (this.a == 0) goto L5;
        return;
    L5:
        if (this.c == false) goto L9;
        this.g.h(Lifecycle.Event.ON_STOP);
        this.d = true;
        return;
    }

    @Override // androidx.lifecycle.n
    @NonNull
    public Lifecycle getLifecycle() {
        return this.g;
    }
}
