package androidx.browser.customtabs;

import android.app.PendingIntent;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public class n {

    @Nullable
    final android.support.customtabs.a a;

    @Nullable
    private final PendingIntent b;

    @Nullable
    private final c c;

    class a extends c {
        final /* synthetic */ n c;

        a(n r1) {
            this.c = r1;
        }

        @Override // androidx.browser.customtabs.c
        public void extraCallback(@NonNull String r2, @Nullable Bundle r3) {
            this.c.a.E(r2, r3);     // Catch: RemoteException -> L4
            return;
        L4:
            Log.e("CustomTabsSessionToken", "RemoteException during ICustomTabsCallback transaction");
        }

        @Override // androidx.browser.customtabs.c
        @NonNull
        public Bundle extraCallbackWithResult(@NonNull String r2, @Nullable Bundle r3) {
            return this.c.a.i(r2, r3);
        L4:
            Log.e("CustomTabsSessionToken", "RemoteException during ICustomTabsCallback transaction");
            return null;
        }

        @Override // androidx.browser.customtabs.c
        public void onActivityResized(int r2, int r3, @NonNull Bundle r4) {
            this.c.a.s(r2, r3, r4);     // Catch: RemoteException -> L4
            return;
        L4:
            Log.e("CustomTabsSessionToken", "RemoteException during ICustomTabsCallback transaction");
        }

        @Override // androidx.browser.customtabs.c
        public void onMessageChannelReady(@Nullable Bundle r2) {
            this.c.a.U(r2);     // Catch: RemoteException -> L4
            return;
        L4:
            Log.e("CustomTabsSessionToken", "RemoteException during ICustomTabsCallback transaction");
        }

        @Override // androidx.browser.customtabs.c
        public void onNavigationEvent(int r2, @Nullable Bundle r3) {
            this.c.a.v(r2, r3);     // Catch: RemoteException -> L4
            return;
        L4:
            Log.e("CustomTabsSessionToken", "RemoteException during ICustomTabsCallback transaction");
        }

        @Override // androidx.browser.customtabs.c
        public void onPostMessage(@NonNull String r2, @Nullable Bundle r3) {
            this.c.a.T(r2, r3);     // Catch: RemoteException -> L4
            return;
        L4:
            Log.e("CustomTabsSessionToken", "RemoteException during ICustomTabsCallback transaction");
        }

        @Override // androidx.browser.customtabs.c
        public void onRelationshipValidationResult(int r2, @NonNull Uri r3, boolean r4, @Nullable Bundle r5) {
            this.c.a.V(r2, r3, r4, r5);     // Catch: RemoteException -> L4
            return;
        L4:
            Log.e("CustomTabsSessionToken", "RemoteException during ICustomTabsCallback transaction");
        }
    }

    n(@Nullable android.support.customtabs.a r1, @Nullable PendingIntent r2) {
        if (r1 != null) goto L8;
        if (r2 != null) goto L8;
        throw new IllegalStateException("CustomTabsSessionToken must have either a session id or a callback (or both).");
    L8:
        this.a = r1;
        this.b = r2;
        if (r1 != null) goto L11;
        a r3 = null;
    L12:
        this.c = r3;
        return;
    L11:
        r3 = new a(this);
        goto L12
    }

    private IBinder b() {
        android.support.customtabs.a r0 = this.a;
        if (r0 == null) goto L7;
        return r0.asBinder();
    L7:
        throw new IllegalStateException("CustomTabSessionToken must have valid binder or pending session");
    }

    @Nullable
    IBinder a() {
        android.support.customtabs.a r0 = this.a;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.asBinder();
    }

    @Nullable
    PendingIntent c() {
        return this.b;
    }

    public boolean equals(Object r6) {
        if ((r6 instanceof n) == true) goto L5;
        return false;
    L5:
        n r7 = (n) r6;
        PendingIntent r0 = r7.c();
        PendingIntent r2 = this.b;
        boolean r3 = true;
        if (r2 != null) goto L8;
        boolean r4 = true;
    L9:
        if (r0 == null) goto L12;
        r3 = false;
    L12:
        if (r4 == r3) goto L14;
        return false;
    L14:
        if (r2 == null) goto L18;
        return r2.equals(r0);
    L18:
        return b().equals(r7.b());
    L8:
        r4 = false;
        goto L9
    }

    public int hashCode() {
        PendingIntent r0 = this.b;
        if (r0 == null) goto L7;
        return r0.hashCode();
    L7:
        return b().hashCode();
    }
}
