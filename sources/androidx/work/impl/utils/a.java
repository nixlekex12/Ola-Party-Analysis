package androidx.work.impl.utils;

import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.annotation.WorkerThread;
import androidx.work.WorkInfo;
import androidx.work.impl.WorkDatabase;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public abstract class a implements Runnable {
    private final androidx.work.impl.c a;

    /* JADX INFO: renamed from: androidx.work.impl.utils.a$a, reason: collision with other inner class name */
    class C0101a extends a {
        final /* synthetic */ androidx.work.impl.j b;
        final /* synthetic */ UUID c;

        C0101a(androidx.work.impl.j r1, UUID r2) {
            this.b = r1;
            this.c = r2;
        }

        @Override // androidx.work.impl.utils.a
        @WorkerThread
        void h() {
            WorkDatabase r0 = this.b.o();
            r0.e();
            a(this.b, this.c.toString());     // Catch: Throwable -> L6
            r0.A();     // Catch: Throwable -> L6
            r0.i();
            g(this.b);
            return;
        L6:
            th = move-exception;
            r0.i();
            throw th;
        }
    }

    class b extends a {
        final /* synthetic */ androidx.work.impl.j b;
        final /* synthetic */ String c;

        b(androidx.work.impl.j r1, String r2) {
            this.b = r1;
            this.c = r2;
        }

        @Override // androidx.work.impl.utils.a
        @WorkerThread
        void h() {
            WorkDatabase r0 = this.b.o();
            r0.e();
            Iterator<String> r1 = r0.L().f(this.c).iterator();     // Catch: Throwable -> L10
        L5:
            if (r1.hasNext() == false) goto L7;
            String r2 = r1.next();     // Catch: Throwable -> L10
            a(this.b, r2);     // Catch: Throwable -> L10
            goto L5
        L7:
            r0.A();     // Catch: Throwable -> L10
            r0.i();
            g(this.b);
            return;
        L10:
            th = move-exception;
            r0.i();
            throw th;
        }
    }

    class c extends a {
        final /* synthetic */ androidx.work.impl.j b;
        final /* synthetic */ String c;
        final /* synthetic */ boolean d;

        c(androidx.work.impl.j r1, String r2, boolean r3) {
            this.b = r1;
            this.c = r2;
            this.d = r3;
        }

        @Override // androidx.work.impl.utils.a
        @WorkerThread
        void h() {
            WorkDatabase r0 = this.b.o();
            r0.e();
            Iterator<String> r1 = r0.L().c(this.c).iterator();     // Catch: Throwable -> L12
        L5:
            if (r1.hasNext() == false) goto L7;
            String r2 = r1.next();     // Catch: Throwable -> L12
            a(this.b, r2);     // Catch: Throwable -> L12
            goto L5
        L7:
            r0.A();     // Catch: Throwable -> L12
            r0.i();
            if (this.d == false) goto L18;
            g(this.b);
            return;
        L18:
            return;
        L12:
            th = move-exception;
            r0.i();
            throw th;
        }
    }

    public a() {
        this.a = new androidx.work.impl.c();
    }

    public static a b(@NonNull UUID r1, @NonNull androidx.work.impl.j r2) {
        return new C0101a(r2, r1);
    }

    public static a c(@NonNull String r1, @NonNull androidx.work.impl.j r2, boolean r3) {
        return new c(r2, r1, r3);
    }

    public static a d(@NonNull String r1, @NonNull androidx.work.impl.j r2) {
        return new b(r2, r1);
    }

    private void f(WorkDatabase r6, String r7) {
        androidx.work.impl.model.q r0 = r6.L();
        androidx.work.impl.model.b r8 = r6.D();
        LinkedList r1 = new LinkedList();
        r1.add(r7);
    L4:
        if (r1.isEmpty() == true) goto L11;
        String r9 = (String) r1.remove();
        WorkInfo.State r2 = r0.e(r9);
        if (r2 == WorkInfo.State.SUCCEEDED) goto L10;
        if (r2 == WorkInfo.State.FAILED) goto L10;
        r0.a(WorkInfo.State.CANCELLED, new String[]{r9});
    L10:
        r1.addAll(r8.b(r9));
        goto L4
    }

    void a(androidx.work.impl.j r2, String r3) {
        f(r2.o(), r3);
        r2.m().l(r3);
        Iterator<androidx.work.impl.e> r4 = r2.n().iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        r4.next().d(r3);
        goto L4
    }

    public androidx.work.l e() {
        return this.a;
    }

    void g(androidx.work.impl.j r3) {
        androidx.work.impl.f.b(r3.i(), r3.o(), r3.n());
    }

    abstract void h();

    @Override // java.lang.Runnable
    public void run() {
        h();     // Catch: Throwable -> L4
        this.a.a(androidx.work.l.a);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        this.a.a(new androidx.work.l.b.a(th));
    }
}
