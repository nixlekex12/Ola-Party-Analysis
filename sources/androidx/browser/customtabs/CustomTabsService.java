package androidx.browser.customtabs;

import android.app.PendingIntent;
import android.app.Service;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.List;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public abstract class CustomTabsService extends Service {
    final androidx.collection.h<IBinder, IBinder.DeathRecipient> a;
    private android.support.customtabs.b.a b;

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface FilePurpose {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface Relation {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface Result {
    }

    class a extends android.support.customtabs.b.a {
        final /* synthetic */ CustomTabsService a;

        a(CustomTabsService r1) {
            this.a = r1;
        }

        public static /* synthetic */ void a0(a r0, n r1) {
            r0.d0(r1);
        }

        @Nullable
        private PendingIntent b0(@Nullable Bundle r3) {
            if (r3 != null) goto L5;
            return null;
        L5:
            PendingIntent r1 = (PendingIntent) r3.getParcelable("android.support.customtabs.extra.SESSION_ID");
            r3.remove("android.support.customtabs.extra.SESSION_ID");
            return r1;
        }

        @Nullable
        private Uri c0(@Nullable Bundle r4) {
            if (r4 != null) goto L6;
            return null;
        L6:
            if (Build.VERSION.SDK_INT < 33) goto L10;
            Object r5 = androidx.browser.customtabs.a.a(r4, "target_origin", Uri.class);
        L9:
            return (Uri) r5;
        L10:
            r5 = r4.getParcelable("target_origin");
            goto L9
        }

        private /* synthetic */ void d0(n r2) {
            this.a.a(r2);
        }

        private boolean e0(@NonNull android.support.customtabs.a r5, @Nullable PendingIntent r6) {
            final n r0 = new n(r5, r6);
            IBinder.DeathRecipient r1 = new h(this, r0);     // Catch: RemoteException -> L12
            androidx.collection.h<IBinder, IBinder.DeathRecipient> r2 = this.a.a;     // Catch: RemoteException -> L12
            monitor-enter(r2);     // Catch: RemoteException -> L12
            r5.asBinder().linkToDeath(r1, 0);     // Catch: Throwable -> L9
            this.a.a.put(r5.asBinder(), r1);     // Catch: Throwable -> L9
            monitor-exit(r2);     // Catch: Throwable -> L9
        L8:
            return this.a.e(r0);
        L9:
            th = move-exception;
            throw th;     // Catch: RemoteException -> L12
        L12:
            return false;
        }

        @Override // android.support.customtabs.b
        public boolean C(@NonNull android.support.customtabs.a r4, @NonNull Uri r5, @NonNull Bundle r6) {
            return this.a.i(new n(r4, b0(r6)), r5, c0(r6), r6);
        }

        @Override // android.support.customtabs.b
        public boolean D(@NonNull android.support.customtabs.a r1, @Nullable Bundle r2) {
            return e0(r1, b0(r2));
        }

        @Override // android.support.customtabs.b
        public boolean S(@NonNull android.support.customtabs.a r4, @NonNull Uri r5) {
            return this.a.i(new n(r4, null), r5, null, new Bundle());
        }

        @Override // android.support.customtabs.b
        public boolean W(android.support.customtabs.a r4, @NonNull Bundle r5) {
            return this.a.c(new n(r4, b0(r5)), r5);
        }

        @Override // android.support.customtabs.b
        public boolean b(@NonNull android.support.customtabs.a r4, int r5, @NonNull Uri r6, @Nullable Bundle r7) {
            return this.a.l(new n(r4, b0(r7)), r5, r6, r7);
        }

        @Override // android.support.customtabs.b
        public boolean g(@NonNull android.support.customtabs.a r4, @NonNull Uri r5, int r6, @Nullable Bundle r7) {
            return this.a.g(new n(r4, b0(r7)), r5, r6, r7);
        }

        @Override // android.support.customtabs.b
        public boolean k(@NonNull android.support.customtabs.a r4, @NonNull IBinder r5, @NonNull Bundle r6) {
            p r7 = p.a(r5);
            return this.a.j(new n(r4, b0(r6)), r7, r6);
        }

        @Override // android.support.customtabs.b
        public boolean m(@NonNull android.support.customtabs.a r4, @Nullable Bundle r5) {
            return this.a.k(new n(r4, b0(r5)), r5);
        }

        @Override // android.support.customtabs.b
        public boolean p(@Nullable android.support.customtabs.a r4, @Nullable Uri r5, @Nullable Bundle r6, @Nullable List<Bundle> r7) {
            return this.a.d(new n(r4, b0(r6)), r5, r6, r7);
        }

        @Override // android.support.customtabs.b
        public boolean r(long r2) {
            return this.a.m(r2);
        }

        @Override // android.support.customtabs.b
        public int t(@NonNull android.support.customtabs.a r4, @NonNull String r5, @Nullable Bundle r6) {
            return this.a.f(new n(r4, b0(r6)), r5, r6);
        }

        @Override // android.support.customtabs.b
        public boolean u(@NonNull android.support.customtabs.a r2) {
            return e0(r2, null);
        }

        @Override // android.support.customtabs.b
        public Bundle y(@NonNull String r2, @Nullable Bundle r3) {
            return this.a.b(r2, r3);
        }
    }

    public CustomTabsService() {
        this.a = new androidx.collection.h();
        this.b = new a(this);
    }

    protected boolean a(@NonNull n r4) {
        androidx.collection.h<IBinder, IBinder.DeathRecipient> r1 = this.a;     // Catch: NoSuchElementException -> L16
        monitor-enter(r1);     // Catch: NoSuchElementException -> L16
        IBinder r5 = r4.a();     // Catch: Throwable -> L13
        if (r5 != null) goto L9;
        monitor-exit(r1);     // Catch: Throwable -> L13
        return false;
    L9:
        r5.unlinkToDeath(this.a.get(r5), 0);     // Catch: Throwable -> L13
        this.a.remove(r5);     // Catch: Throwable -> L13
        monitor-exit(r1);     // Catch: Throwable -> L13
        return true;
    L13:
        th = move-exception;
        throw th;     // Catch: NoSuchElementException -> L16
    L16:
        return false;
    }

    @Nullable
    protected abstract Bundle b(@NonNull String r1, @Nullable Bundle r2);

    protected boolean c(@NonNull n r1, @NonNull Bundle r2) {
        return false;
    }

    protected abstract boolean d(@NonNull n r1, @Nullable Uri r2, @Nullable Bundle r3, @Nullable List<Bundle> r4);

    protected abstract boolean e(@NonNull n r1);

    protected abstract int f(@NonNull n r1, @NonNull String r2, @Nullable Bundle r3);

    protected abstract boolean g(@NonNull n r1, @NonNull Uri r2, int r3, @Nullable Bundle r4);

    protected abstract boolean h(@NonNull n r1, @NonNull Uri r2);

    protected boolean i(@NonNull n r1, @NonNull Uri r2, @Nullable Uri r3, @NonNull Bundle r4) {
        return h(r1, r2);
    }

    protected boolean j(@NonNull n r1, @NonNull o r2, @NonNull Bundle r3) {
        return false;
    }

    protected abstract boolean k(@NonNull n r1, @Nullable Bundle r2);

    protected abstract boolean l(@NonNull n r1, int r2, @NonNull Uri r3, @Nullable Bundle r4);

    protected abstract boolean m(long r1);

    @Override // android.app.Service
    @NonNull
    public IBinder onBind(@Nullable Intent r1) {
        return this.b;
    }
}
