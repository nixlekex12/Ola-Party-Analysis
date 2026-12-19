package androidx.loader.app;

import android.os.Bundle;
import android.os.Looper;
import android.util.Log;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.collection.i;
import androidx.lifecycle.d0;
import androidx.lifecycle.f0;
import androidx.lifecycle.h0;
import androidx.lifecycle.n;
import androidx.lifecycle.t;
import androidx.lifecycle.u;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.reflect.Modifier;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes.dex */
class b extends androidx.loader.app.a {
    static boolean c;

    @NonNull
    private final n a;

    @NonNull
    private final c b;

    public static class a<D> extends t<D> implements androidx.loader.content.c.InterfaceC0071c<D> {
        private final int l;

        @Nullable
        private final Bundle m;

        @NonNull
        private final androidx.loader.content.c<D> n;
        private n o;
        private C0069b<D> p;
        private androidx.loader.content.c<D> q;

        a(int r1, @Nullable Bundle r2, @NonNull androidx.loader.content.c<D> r3, @Nullable androidx.loader.content.c<D> r4) {
            this.l = r1;
            this.m = r2;
            this.n = r3;
            this.q = r4;
            r3.registerListener(r1, this);
        }

        @Override // androidx.loader.content.c.InterfaceC0071c
        public void a(@NonNull androidx.loader.content.c<D> r2, @Nullable D r3) {
            boolean r4 = b.c;
            if (Looper.myLooper() != Looper.getMainLooper()) goto L6;
            q(r3);
            return;
        L6:
            if (b.c == false) goto L8;
            Log.w("LoaderManager", "onLoadComplete was incorrectly called on a background thread");
        L8:
            n(r3);
        }

        @Override // androidx.lifecycle.LiveData
        protected void l() {
            boolean r0 = b.c;
            this.n.startLoading();
        }

        @Override // androidx.lifecycle.LiveData
        protected void m() {
            boolean r0 = b.c;
            this.n.stopLoading();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.lifecycle.LiveData
        public void o(@NonNull u<? super D> r1) {
            super.o(r1);
            this.o = null;
            this.p = null;
        }

        @Override // androidx.lifecycle.t, androidx.lifecycle.LiveData
        public void q(D r1) {
            super.q(r1);
            androidx.loader.content.c<D> r2 = this.q;
            if (r2 == null) goto L6;
            r2.reset();
            this.q = null;
            return;
        }

        @MainThread
        androidx.loader.content.c<D> r(boolean r3) {
            boolean r0 = b.c;
            this.n.cancelLoad();
            this.n.abandon();
            C0069b<D> r1 = this.p;
            if (r1 == null) goto L7;
            o(r1);
            if (r3 == false) goto L7;
            r1.c();
        L7:
            this.n.unregisterListener(this);
            if (r1 != null) goto L10;
        L11:
            if (r3 == false) goto L15;
        L12:
            this.n.reset();
            return this.q;
        L15:
            return this.n;
        L10:
            if (r1.b() == false) goto L12;
            goto L11
        }

        public void s(String r4, FileDescriptor r5, PrintWriter r6, String[] r7) {
            r6.print(r4);
            r6.print("mId=");
            r6.print(this.l);
            r6.print(" mArgs=");
            r6.println(this.m);
            r6.print(r4);
            r6.print("mLoader=");
            r6.println(this.n);
            this.n.dump(r4 + "  ", r5, r6, r7);
            if (this.p == null) goto L5;
            r6.print(r4);
            r6.print("mCallbacks=");
            r6.println(this.p);
            this.p.a(r4 + "  ", r6);
        L5:
            r6.print(r4);
            r6.print("mData=");
            r6.println(t().dataToString(f()));
            r6.print(r4);
            r6.print("mStarted=");
            r6.println(h());
        }

        @NonNull
        androidx.loader.content.c<D> t() {
            return this.n;
        }

        public String toString() {
            StringBuilder r0 = new StringBuilder(64);
            r0.append("LoaderInfo{");
            r0.append(Integer.toHexString(System.identityHashCode(this)));
            r0.append(" #");
            r0.append(this.l);
            r0.append(" : ");
            androidx.core.util.b.a(this.n, r0);
            r0.append("}}");
            return r0.toString();
        }

        void u() {
            n r0 = this.o;
            C0069b<D> r1 = this.p;
            if (r0 == null) goto L7;
            if (r1 == null) goto L8;
            super.o(r1);
            j(r0, r1);
            return;
        L8:
            return;
        }

        @NonNull
        @MainThread
        androidx.loader.content.c<D> v(@NonNull n r3, @NonNull androidx.loader.app.a.InterfaceC0068a<D> r4) {
            C0069b<D> r0 = new C0069b(this.n, r4);
            j(r3, r0);
            C0069b<D> r5 = this.p;
            if (r5 == null) goto L5;
            o(r5);
        L5:
            this.o = r3;
            this.p = r0;
            return this.n;
        }
    }

    /* JADX INFO: renamed from: androidx.loader.app.b$b, reason: collision with other inner class name */
    static class C0069b<D> implements u<D> {

        @NonNull
        private final androidx.loader.content.c<D> a;

        @NonNull
        private final androidx.loader.app.a.InterfaceC0068a<D> b;
        private boolean c;

        C0069b(@NonNull androidx.loader.content.c<D> r1, @NonNull androidx.loader.app.a.InterfaceC0068a<D> r2) {
            this.a = r1;
            this.b = r2;
        }

        public void a(String r1, PrintWriter r2) {
            r2.print(r1);
            r2.print("mDeliveredData=");
            r2.println(this.c);
        }

        boolean b() {
            return this.c;
        }

        @MainThread
        void c() {
            if (this.c == false) goto L6;
            boolean r0 = b.c;
            this.b.onLoaderReset(this.a);
            return;
        }

        @Override // androidx.lifecycle.u
        public void onChanged(@Nullable D r3) {
            boolean r0 = b.c;
            this.b.onLoadFinished(this.a, r3);
            this.c = true;
        }

        public String toString() {
            return this.b.toString();
        }
    }

    static class c extends d0 {
        private static final f0.b c = null;
        private i<a> a;
        private boolean b;

        static class a implements f0.b {
            a() {
            }

            @Override // androidx.lifecycle.f0.b
            @NonNull
            public <T extends d0> T create(@NonNull Class<T> r1) {
                return new c();
            }
        }

        static {
            c = new a();
        }

        c() {
            this.a = new i();
            this.b = false;
        }

        @NonNull
        static c Ze(h0 r2) {
            return (c) new f0(r2, c).a(c.class);
        }

        public void Xe(String r5, FileDescriptor r6, PrintWriter r7, String[] r8) {
            if (this.a.o() <= 0) goto L8;
            r7.print(r5);
            r7.println("Loaders:");
            String r0 = r5 + "    ";
            int r1 = 0;
        L6:
            if (r1 >= this.a.o()) goto L10;
            a r2 = this.a.p(r1);
            r7.print(r5);
            r7.print("  #");
            r7.print(this.a.k(r1));
            r7.print(": ");
            r7.println(r2.toString());
            r2.s(r0, r6, r7, r8);
            r1 = r1 + 1;
            goto L6
        L10:
            return;
        }

        void Ye() {
            this.b = false;
        }

        <D> a<D> af(int r2) {
            return this.a.g(r2);
        }

        boolean bf() {
            return this.b;
        }

        void cf() {
            int r0 = this.a.o();
            int r1 = 0;
        L3:
            if (r1 >= r0) goto L5;
            this.a.p(r1).u();
            r1 = r1 + 1;
            goto L3
        }

        void df(int r2, @NonNull a r3) {
            this.a.l(r2, r3);
        }

        void ef(int r2) {
            this.a.m(r2);
        }

        void ff() {
            this.b = true;
        }

        @Override // androidx.lifecycle.d0
        protected void onCleared() {
            super.onCleared();
            int r0 = this.a.o();
            int r1 = 0;
        L3:
            if (r1 >= r0) goto L5;
            this.a.p(r1).r(true);
            r1 = r1 + 1;
            goto L3
        L5:
            this.a.c();
        }
    }

    static {
    }

    b(@NonNull n r1, @NonNull h0 r2) {
        this.a = r1;
        this.b = c.Ze(r2);
    }

    @NonNull
    @MainThread
    private <D> androidx.loader.content.c<D> f(int r3, @Nullable Bundle r4, @NonNull androidx.loader.app.a.InterfaceC0068a<D> r5, @Nullable androidx.loader.content.c<D> r6) {
        this.b.ff();     // Catch: Throwable -> L16
        androidx.loader.content.c<D> r0 = r5.onCreateLoader(r3, r4);     // Catch: Throwable -> L16
        if (r0 == null) goto L15;
        if (r0.getClass().isMemberClass() == true) goto L7;
    L11:
        a r1 = new a(r3, r4, r0, r6);     // Catch: Throwable -> L16
        this.b.df(r3, r1);     // Catch: Throwable -> L16
        this.b.Ye();
        return r1.v(this.a, r5);
    L7:
        if (Modifier.isStatic(r0.getClass().getModifiers()) == true) goto L11;
        throw new IllegalArgumentException("Object returned from onCreateLoader must not be a non-static inner member class: " + r0);     // Catch: Throwable -> L16
    L15:
        throw new IllegalArgumentException("Object returned from onCreateLoader must not be null");     // Catch: Throwable -> L16
    L16:
        th = move-exception;
        this.b.Ye();
        throw th;
    }

    @Override // androidx.loader.app.a
    @MainThread
    public void a(int r3) {
        if (this.b.bf() == true) goto L13;
        if (Looper.getMainLooper() != Looper.myLooper()) goto L11;
        a r0 = this.b.af(r3);
        if (r0 == null) goto L14;
        r0.r(true);
        this.b.ef(r3);
        return;
    L14:
        return;
    L11:
        throw new IllegalStateException("destroyLoader must be called on the main thread");
    L13:
        throw new IllegalStateException("Called while creating a loader");
    }

    @Override // androidx.loader.app.a
    @Deprecated
    public void b(String r2, FileDescriptor r3, PrintWriter r4, String[] r5) {
        this.b.Xe(r2, r3, r4, r5);
    }

    @Override // androidx.loader.app.a
    @NonNull
    @MainThread
    public <D> androidx.loader.content.c<D> d(int r3, @Nullable Bundle r4, @NonNull androidx.loader.app.a.InterfaceC0068a<D> r5) {
        if (this.b.bf() == true) goto L15;
        if (Looper.getMainLooper() != Looper.myLooper()) goto L13;
        a<D> r0 = this.b.af(r3);
        if (r0 != null) goto L11;
        return f(r3, r4, r5, null);
    L11:
        return r0.v(this.a, r5);
    L13:
        throw new IllegalStateException("initLoader must be called on the main thread");
    L15:
        throw new IllegalStateException("Called while creating a loader");
    }

    @Override // androidx.loader.app.a
    public void e() {
        this.b.cf();
    }

    public String toString() {
        StringBuilder r0 = new StringBuilder(TJ.FLAG_FORCESSE3);
        r0.append("LoaderManager{");
        r0.append(Integer.toHexString(System.identityHashCode(this)));
        r0.append(" in ");
        androidx.core.util.b.a(this.a, r0);
        r0.append("}}");
        return r0.toString();
    }
}
