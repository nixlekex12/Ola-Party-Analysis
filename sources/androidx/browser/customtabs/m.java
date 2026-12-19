package androidx.browser.customtabs;

import android.app.PendingIntent;
import android.content.ComponentName;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class m {
    private final Object a;
    private final android.support.customtabs.b b;
    private final android.support.customtabs.a c;
    private final ComponentName d;

    @Nullable
    private final PendingIntent e;

    class a extends android.support.customtabs.c.a {
        private final Handler a;
        final /* synthetic */ o b;
        final /* synthetic */ m c;

        a(m r1, o r2) {
            this.c = r1;
            this.b = r2;
            this.a = new Handler(Looper.getMainLooper());
        }

        public static /* synthetic */ void a0(o r0, int r1, Bundle r2) {
            d0(r0, r1, r2);
        }

        public static /* synthetic */ void b0(o r0, boolean r1, Bundle r2) {
            e0(r0, r1, r2);
        }

        public static /* synthetic */ void c0(o r0, boolean r1, Bundle r2) {
            f0(r0, r1, r2);
        }

        private static /* synthetic */ void d0(o r0, int r1, Bundle r2) {
            r0.onGreatestScrollPercentageIncreased(r1, r2);
        }

        private static /* synthetic */ void e0(o r0, boolean r1, Bundle r2) {
            r0.onSessionEnded(r1, r2);
        }

        private static /* synthetic */ void f0(o r0, boolean r1, Bundle r2) {
            r0.onVerticalScrollEvent(r1, r2);
        }

        @Override // android.support.customtabs.c
        public void onGreatestScrollPercentageIncreased(final int r4, final Bundle r5) {
            Handler r0 = this.a;
            final o r1 = this.b;
            r0.post(new l(r1, r4, r5));
        }

        @Override // android.support.customtabs.c
        public void onSessionEnded(final boolean r4, final Bundle r5) {
            Handler r0 = this.a;
            final o r1 = this.b;
            r0.post(new k(r1, r4, r5));
        }

        @Override // android.support.customtabs.c
        public void onVerticalScrollEvent(final boolean r4, final Bundle r5) {
            Handler r0 = this.a;
            final o r1 = this.b;
            r0.post(new j(r1, r4, r5));
        }
    }

    m(android.support.customtabs.b r2, android.support.customtabs.a r3, ComponentName r4, @Nullable PendingIntent r5) {
        this.a = new Object();
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.e = r5;
    }

    private void a(Bundle r3) {
        PendingIntent r0 = this.e;
        if (r0 == null) goto L6;
        r3.putParcelable("android.support.customtabs.extra.SESSION_ID", r0);
        return;
    }

    private Bundle b(@Nullable Bundle r2) {
        Bundle r0 = new Bundle();
        if (r2 == null) goto L5;
        r0.putAll(r2);
    L5:
        a(r0);
        return r0;
    }

    private android.support.customtabs.c.a c(@NonNull o r2) {
        return new a(this, r2);
    }

    @Nullable
    private Bundle d(@Nullable Uri r3) {
        Bundle r0 = new Bundle();
        if (r3 == null) goto L6;
        r0.putParcelable("target_origin", r3);
    L6:
        if (this.e == null) goto L9;
        a(r0);
    L9:
        if (r0.isEmpty() == false) goto L12;
        return null;
    L12:
        return r0;
    }

    IBinder e() {
        return this.c.asBinder();
    }

    ComponentName f() {
        return this.d;
    }

    @Nullable
    PendingIntent g() {
        return this.e;
    }

    public boolean h(@NonNull Bundle r3) throws RemoteException {
        return this.b.W(this.c, r3);
    L4:
        e = move-exception;
        throw new UnsupportedOperationException("This method isn't supported by the Custom Tabs implementation.", e);
    }

    public boolean i(@Nullable Uri r3, @Nullable Bundle r4, @Nullable List<Bundle> r5) {
        Bundle r6 = b(r4);
        return this.b.p(this.c, r3, r6, r5);
    L5:
        return false;
    }

    public int j(@NonNull String r4, @Nullable Bundle r5) {
        Bundle r6 = b(r5);
        Object r0 = this.a;
        monitor-enter(r0);
        int r7 = this.b.t(this.c, r4, r6);     // Catch: Throwable -> L7 RemoteException -> L9
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r7;
    L7:
        th = move-exception;
        throw th;
    L11:
        return -2;
    }

    public boolean k(@NonNull Uri r3) {
        return l(r3, null, new Bundle());
    }

    public boolean l(@NonNull Uri r2, @Nullable Uri r3, @NonNull Bundle r4) {
        Bundle r5 = d(r3);     // Catch: RemoteException -> L8
        if (r5 == null) goto L7;
        r4.putAll(r5);     // Catch: RemoteException -> L8
        return this.b.C(this.c, r2, r4);
    L7:
        return this.b.S(this.c, r2);
    L8:
        return false;
    }

    public boolean m(@NonNull o r3, @NonNull Bundle r4) throws RemoteException {
        android.support.customtabs.c.a r5 = c(r3);
        return this.b.k(this.c, r5.asBinder(), r4);
    L5:
        e = move-exception;
        throw new UnsupportedOperationException("This method isn't supported by the Custom Tabs implementation.", e);
    }

    public boolean n(int r4, @NonNull Uri r5, @Nullable Bundle r6) {
        if (r4 >= 1) goto L5;
    L10:
        return false;
    L5:
        if (r4 > 2) goto L10;
        Bundle r7 = b(r6);
        return this.b.b(this.c, r4, r5, r7);
    }
}
