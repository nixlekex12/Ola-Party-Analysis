package androidx.dynamicanimation.animation;

import android.os.SystemClock;
import android.view.Choreographer;
import androidx.annotation.RequiresApi;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
class a {
    public static final ThreadLocal<a> g = null;
    private final androidx.collection.h<b, Long> a;
    final ArrayList<b> b;
    private final C0056a c;
    private c d;
    long e;
    private boolean f;

    /* JADX INFO: renamed from: androidx.dynamicanimation.animation.a$a, reason: collision with other inner class name */
    class C0056a {
        final /* synthetic */ a a;

        C0056a(a r1) {
            this.a = r1;
        }

        void a() {
            a r0 = this.a;
            r0.e = SystemClock.uptimeMillis();
            a r1 = this.a;
            r1.c(r1.e);
            if (this.a.b.size() <= 0) goto L6;
            this.a.e().a();
            return;
        }
    }

    interface b {
        boolean a(long r1);
    }

    static abstract class c {
        final C0056a a;

        c(C0056a r1) {
            this.a = r1;
        }

        abstract void a();
    }

    @RequiresApi
    private static class d extends c {
        private final Choreographer b;
        private final Choreographer.FrameCallback c;

        /* JADX INFO: renamed from: androidx.dynamicanimation.animation.a$d$a, reason: collision with other inner class name */
        class ChoreographerFrameCallbackC0057a implements Choreographer.FrameCallback {
            final /* synthetic */ d a;

            ChoreographerFrameCallbackC0057a(d r1) {
                this.a = r1;
            }

            @Override // android.view.Choreographer.FrameCallback
            public void doFrame(long r1) {
                this.a.a.a();
            }
        }

        d(C0056a r1) {
            super(r1);
            this.b = Choreographer.getInstance();
            this.c = new ChoreographerFrameCallbackC0057a(this);
        }

        @Override // androidx.dynamicanimation.animation.a.c
        void a() {
            this.b.postFrameCallback(this.c);
        }
    }

    static {
        g = new ThreadLocal();
    }

    a() {
        this.a = new androidx.collection.h();
        this.b = new ArrayList();
        this.c = new C0056a(this);
        this.e = 0;
        this.f = false;
    }

    private void b() {
        if (this.f == false) goto L15;
        int r0 = this.b.size() - 1;
    L5:
        if (r0 < 0) goto L10;
        if (this.b.get(r0) != null) goto L9;
        this.b.remove(r0);
    L9:
        r0 = r0 - 1;
        goto L5
    L10:
        this.f = false;
        return;
    }

    public static a d() {
        ThreadLocal<a> r0 = g;
        if (r0.get() != null) goto L6;
        r0.set(new a());
    L6:
        return r0.get();
    }

    private boolean f(b r5, long r6) {
        Long r0 = this.a.get(r5);
        if (r0 != null) goto L6;
        return true;
    L6:
        if (r0.longValue() >= r6) goto L9;
        this.a.remove(r5);
        return true;
    L9:
        return false;
    }

    public void a(b r4, long r5) {
        if (this.b.size() != 0) goto L6;
        e().a();
    L6:
        if (this.b.contains(r4) == true) goto L9;
        this.b.add(r4);
    L9:
        if (r5 <= 0) goto L12;
        this.a.put(r4, Long.valueOf(SystemClock.uptimeMillis() + r5));
        return;
    }

    void c(long r6) {
        long r0 = SystemClock.uptimeMillis();
        int r2 = 0;
    L4:
        if (r2 >= this.b.size()) goto L12;
        b r3 = this.b.get(r2);
        if (r3 == null) goto L11;
        if (f(r3, r0) == false) goto L11;
        r3.a(r6);
    L11:
        r2 = r2 + 1;
        goto L4
    L12:
        b();
    }

    c e() {
        if (this.d != null) goto L6;
        this.d = new d(this.c);
    L6:
        return this.d;
    }

    public void g(b r3) {
        this.a.remove(r3);
        int r4 = this.b.indexOf(r3);
        if (r4 < 0) goto L6;
        this.b.set(r4, null);
        this.f = true;
        return;
    }
}
