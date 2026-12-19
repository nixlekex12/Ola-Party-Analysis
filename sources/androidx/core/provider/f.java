package androidx.core.provider;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.collection.h;
import androidx.core.graphics.i;
import com.huawei.hms.android.HwBuildEx;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes.dex */
class f {
    static final androidx.collection.f<String, Typeface> a = null;
    private static final ExecutorService b = null;
    static final Object c = null;

    @GuardedBy
    static final h<String, ArrayList<androidx.core.util.a<e>>> d = null;

    class a implements Callable<e> {
        final /* synthetic */ String a;
        final /* synthetic */ Context b;
        final /* synthetic */ androidx.core.provider.e c;
        final /* synthetic */ int d;

        a(String r1, Context r2, androidx.core.provider.e r3, int r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        public e a() {
            return f.c(this.a, this.b, this.c, this.d);
        }

        @Override // java.util.concurrent.Callable
        public /* bridge */ /* synthetic */ e call() throws Exception {
            return a();
        }
    }

    class b implements androidx.core.util.a<e> {
        final /* synthetic */ androidx.core.provider.a a;

        b(androidx.core.provider.a r1) {
            this.a = r1;
        }

        public void a(e r2) {
            if (r2 != null) goto L4;
            r2 = new e(-3);
        L4:
            this.a.b(r2);
        }

        @Override // androidx.core.util.a
        public /* bridge */ /* synthetic */ void accept(e r1) {
            a(r1);
        }
    }

    class c implements Callable<e> {
        final /* synthetic */ String a;
        final /* synthetic */ Context b;
        final /* synthetic */ androidx.core.provider.e c;
        final /* synthetic */ int d;

        c(String r1, Context r2, androidx.core.provider.e r3, int r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        public e a() {
            return f.c(this.a, this.b, this.c, this.d);
        L5:
            return new e(-3);
        }

        @Override // java.util.concurrent.Callable
        public /* bridge */ /* synthetic */ e call() throws Exception {
            return a();
        }
    }

    class d implements androidx.core.util.a<e> {
        final /* synthetic */ String a;

        d(String r1) {
            this.a = r1;
        }

        public void a(e r5) {
            Object r0 = f.c;
            monitor-enter(r0);
            h<String, ArrayList<androidx.core.util.a<e>>> r1 = f.d;     // Catch: Throwable -> L15
            ArrayList<androidx.core.util.a<e>> r2 = r1.get(this.a);     // Catch: Throwable -> L15
            if (r2 != null) goto L8;
            monitor-exit(r0);     // Catch: Throwable -> L15
            return;
        L8:
            r1.remove(this.a);     // Catch: Throwable -> L15
            monitor-exit(r0);     // Catch: Throwable -> L15
            int r3 = 0;
        L12:
            if (r3 >= r2.size()) goto L14;
            r2.get(r3).accept(r5);
            r3 = r3 + 1;
            goto L12
        L14:
            return;
        L15:
            th = move-exception;
            throw th;
        }

        @Override // androidx.core.util.a
        public /* bridge */ /* synthetic */ void accept(e r1) {
            a(r1);
        }
    }

    static final class e {
        final Typeface a;
        final int b;

        e(int r1) {
            this.b = r1;
        }

        @SuppressLint({"WrongConstant"})
        e(@NonNull Typeface r1) {
            this.a = r1;
        }

        @SuppressLint({"WrongConstant"})
        boolean a() {
            if (this.b != 0) goto L5;
            return true;
        L5:
            return false;
        }
    }

    static {
        a = new androidx.collection.f(16);
        b = g.a("fonts-androidx", 10, HwBuildEx.VersionCodes.CUR_DEVELOPMENT);
        c = new Object();
        d = new h();
    }

    private static String a(@NonNull androidx.core.provider.e r1, int r2) {
        return r1.d() + "-" + r2;
    }

    @SuppressLint({"WrongConstant"})
    private static int b(@NonNull FontsContractCompat.a r5) {
        int r2 = 1;
        if (r5.c() != 0) goto L5;
        FontsContractCompat.b[] r6 = r5.b();
        if (r6 != null) goto L12;
    L23:
        return r2;
    L12:
        if (r6.length == 0) goto L23;
        int r0 = r6.length;
        r2 = 0;
        int r3 = 0;
    L15:
        if (r3 >= r0) goto L23;
        int r4 = r6[r3].b();
        if (r4 != 0) goto L18;
        r3 = r3 + 1;
        goto L15
    L18:
        if (r4 >= 0) goto L21;
        return -3;
    L21:
        return r4;
    L5:
        if (r5.c() == 1) goto L7;
        return -3;
    L7:
        return -2;
    }

    @NonNull
    static e c(@NonNull String r3, @NonNull Context r4, @NonNull androidx.core.provider.e r5, int r6) {
        androidx.collection.f<String, Typeface> r0 = a;
        Typeface r1 = r0.get(r3);
        if (r1 == null) goto L20;
        return new e(r1);
    L20:
        FontsContractCompat.a r7 = androidx.core.provider.d.e(r4, r5, null);     // Catch: PackageManager.NameNotFoundException -> L18
        int r2 = b(r7);
        if (r2 != 0) goto L11;
        Typeface r8 = i.b(r4, null, r7.b(), r6);
        if (r8 == null) goto L17;
        r0.put(r3, r8);
        return new e(r8);
    L17:
        return new e(-3);
    L11:
        return new e(r2);
    L19:
        return new e(-1);
    }

    static Typeface d(@NonNull Context r5, @NonNull androidx.core.provider.e r6, int r7, @Nullable Executor r8, @NonNull androidx.core.provider.a r9) {
        String r0 = a(r6, r7);
        Typeface r1 = a.get(r0);
        if (r1 == null) goto L6;
        r9.b(new e(r1));
        return r1;
    L6:
        b r2 = new b(r9);
        Object r10 = c;
        monitor-enter(r10);
        h<String, ArrayList<androidx.core.util.a<e>>> r3 = d;     // Catch: Throwable -> L20
        ArrayList<androidx.core.util.a<e>> r4 = r3.get(r0);     // Catch: Throwable -> L20
        if (r4 == null) goto L13;
        r4.add(r2);     // Catch: Throwable -> L20
        monitor-exit(r10);     // Catch: Throwable -> L20
        return null;
    L13:
        ArrayList<androidx.core.util.a<e>> r11 = new ArrayList();     // Catch: Throwable -> L20
        r11.add(r2);     // Catch: Throwable -> L20
        r3.put(r0, r11);     // Catch: Throwable -> L20
        monitor-exit(r10);     // Catch: Throwable -> L20
        c r12 = new c(r0, r5, r6, r7);
        if (r8 != null) goto L18;
        r8 = b;
    L18:
        g.b(r8, r12, new d(r0));
        return null;
    L20:
        th = move-exception;
        throw th;
    }

    static Typeface e(@NonNull Context r2, @NonNull androidx.core.provider.e r3, @NonNull androidx.core.provider.a r4, int r5, int r6) {
        String r0 = a(r3, r5);
        Typeface r1 = a.get(r0);
        if (r1 == null) goto L7;
        r4.b(new e(r1));
        return r1;
    L7:
        if (r6 != (-1)) goto L10;
        e r7 = c(r0, r2, r3, r5);
        r4.b(r7);
        return r7.a;
    L10:
        a r8 = new a(r0, r2, r3, r5);
        e r9 = (e) g.c(b, r8, r6);     // Catch: InterruptedException -> L13
        r4.b(r9);     // Catch: InterruptedException -> L13
        return r9.a;
    L13:
        r4.b(new e(-3));
        return null;
    }
}
