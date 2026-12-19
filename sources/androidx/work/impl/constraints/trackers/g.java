package androidx.work.impl.constraints.trackers;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.core.net.ConnectivityManagerCompat;
import androidx.work.j;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public class g extends d<androidx.work.impl.constraints.b> {
    static final String j = null;
    private final ConnectivityManager g;

    @RequiresApi
    private b h;
    private a i;

    private class a extends BroadcastReceiver {
        final /* synthetic */ g a;

        a(g r1) {
            this.a = r1;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context r3, Intent r4) {
            if (r4 != null) goto L4;
            return;
        L4:
            if (r4.getAction() != null) goto L7;
            return;
        L7:
            if (r4.getAction().equals("android.net.conn.CONNECTIVITY_CHANGE") == false) goto L11;
            j.c().a(g.j, "Network broadcast received", new Throwable[0]);
            g r5 = this.a;
            r5.d(r5.g());
            return;
        }
    }

    @RequiresApi
    private class b extends ConnectivityManager.NetworkCallback {
        final /* synthetic */ g a;

        b(g r1) {
            this.a = r1;
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onCapabilitiesChanged(@NonNull Network r4, @NonNull NetworkCapabilities r5) {
            j.c().a(g.j, String.format("Network capabilities changed: %s", new Object[]{r5}), new Throwable[0]);
            g r6 = this.a;
            r6.d(r6.g());
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(@NonNull Network r4) {
            j.c().a(g.j, "Network connection lost", new Throwable[0]);
            g r5 = this.a;
            r5.d(r5.g());
        }
    }

    static {
        j = j.f("NetworkStateTracker");
    }

    public g(@NonNull Context r1, @NonNull androidx.work.impl.utils.taskexecutor.a r2) {
        super(r1, r2);
        this.g = (ConnectivityManager) this.b.getSystemService("connectivity");
        if (j() == false) goto L5;
        this.h = new b(this);
        return;
    L5:
        this.i = new a(this);
    }

    private static boolean j() {
        if (Build.VERSION.SDK_INT < 24) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // androidx.work.impl.constraints.trackers.d
    public /* bridge */ /* synthetic */ androidx.work.impl.constraints.b b() {
        return h();
    }

    @Override // androidx.work.impl.constraints.trackers.d
    public void e() {
        if (j() == true) goto L12;
        j.c().a(j, "Registering broadcast receiver", new Throwable[0]);
        this.b.registerReceiver(this.i, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
        return;
    L12:
        j.c().a(j, "Registering network callback", new Throwable[0]);     // Catch: SecurityException -> L6 Throwable -> L8
        f.a(this.g, this.h);     // Catch: SecurityException -> L6 Throwable -> L8
        return;
    L8:
        e = move-exception;
        j.c().b(j, "Received exception while registering network callback", new Throwable[]{e});
    }

    @Override // androidx.work.impl.constraints.trackers.d
    public void f() {
        if (j() == true) goto L12;
        j.c().a(j, "Unregistering broadcast receiver", new Throwable[0]);
        this.b.unregisterReceiver(this.i);
        return;
    L12:
        j.c().a(j, "Unregistering network callback", new Throwable[0]);     // Catch: SecurityException -> L6 Throwable -> L8
        this.g.unregisterNetworkCallback(this.h);     // Catch: SecurityException -> L6 Throwable -> L8
        return;
    L8:
        e = move-exception;
        j.c().b(j, "Received exception while unregistering network callback", new Throwable[]{e});
    }

    androidx.work.impl.constraints.b g() {
        NetworkInfo r0 = this.g.getActiveNetworkInfo();
        boolean r1 = true;
        if (r0 != null) goto L5;
    L7:
        boolean r3 = false;
    L8:
        boolean r4 = i();
        boolean r5 = ConnectivityManagerCompat.a(this.g);
        if (r0 != null) goto L11;
    L13:
        r1 = false;
    L15:
        return new androidx.work.impl.constraints.b(r3, r4, r5, r1);
    L11:
        if (r0.isRoaming() == true) goto L13;
    L5:
        if (r0.isConnected() == false) goto L7;
        r3 = true;
        goto L8
    }

    public androidx.work.impl.constraints.b h() {
        return g();
    }

    @VisibleForTesting
    boolean i() {
        if (Build.VERSION.SDK_INT >= 23) goto L15;
        return false;
    L15:
        NetworkCapabilities r2 = this.g.getNetworkCapabilities(e.a(this.g));     // Catch: SecurityException -> L12
        if (r2 == null) goto L17;
        if (r2.hasCapability(16) == false) goto L18;
        return true;
    L18:
        return false;
    L17:
        return false;
    L12:
        e = move-exception;
        j.c().b(j, "Unable to validate active network", new Throwable[]{e});
        return false;
    }
}
