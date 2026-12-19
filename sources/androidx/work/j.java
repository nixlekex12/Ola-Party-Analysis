package androidx.work;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public abstract class j {
    private static j a = null;
    private static final int b = 20;

    public static class a extends j {
        private int c;

        public a(int r1) {
            super(r1);
            this.c = r1;
        }

        @Override // androidx.work.j
        public void a(String r1, String r2, Throwable... r3) {
        }

        @Override // androidx.work.j
        public void b(String r3, String r4, Throwable... r5) {
            if (this.c > 6) goto L10;
            if (r5 != null) goto L6;
        L8:
            Log.e(r3, r4);
            return;
        L6:
            if (r5.length < 1) goto L8;
            Log.e(r3, r4, r5[0]);
            return;
        }

        @Override // androidx.work.j
        public void d(String r3, String r4, Throwable... r5) {
            if (this.c > 4) goto L10;
            if (r5 != null) goto L6;
        L8:
            Log.i(r3, r4);
            return;
        L6:
            if (r5.length < 1) goto L8;
            Log.i(r3, r4, r5[0]);
            return;
        }

        @Override // androidx.work.j
        public void g(String r1, String r2, Throwable... r3) {
        }

        @Override // androidx.work.j
        public void h(String r3, String r4, Throwable... r5) {
            if (this.c > 5) goto L10;
            if (r5 != null) goto L6;
        L8:
            Log.w(r3, r4);
            return;
        L6:
            if (r5.length < 1) goto L8;
            Log.w(r3, r4, r5[0]);
            return;
        }
    }

    static {
    }

    public j(int r1) {
    }

    public static synchronized j c() {
        monitor-enter(j.class);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (a != null) goto L7;
        a = new a(3);     // Catch: Throwable -> L10
    L7:
        j r1 = a;     // Catch: Throwable -> L10
        monitor-exit(j.class);
        return r1;
    }

    public static synchronized void e(j r1) {
        monitor-enter(j.class);
        a = r1;     // Catch: Throwable -> L7
        monitor-exit(j.class);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public static String f(@NonNull String r3) {
        int r0 = r3.length();
        StringBuilder r1 = new StringBuilder(23);
        r1.append("WM-");
        int r2 = b;
        if (r0 < r2) goto L5;
        r3 = r3.substring(0, r2);
    L5:
        r1.append(r3);
        return r1.toString();
    }

    public abstract void a(String r1, String r2, Throwable... r3);

    public abstract void b(String r1, String r2, Throwable... r3);

    public abstract void d(String r1, String r2, Throwable... r3);

    public abstract void g(String r1, String r2, Throwable... r3);

    public abstract void h(String r1, String r2, Throwable... r3);
}
