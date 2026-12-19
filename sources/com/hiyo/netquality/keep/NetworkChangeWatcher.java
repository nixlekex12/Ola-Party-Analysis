package com.hiyo.netquality.keep;

import android.content.Context;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Build;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class NetworkChangeWatcher {

    @NotNull
    public static final a f = null;

    @Nullable
    private g a;
    private ConnectivityManager b;

    @Nullable
    private NetworkChangeReceiver c;

    @Nullable
    private ConnectivityManager.NetworkCallback d;
    private int e;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @Metadata
    public static final class b extends ConnectivityManager.NetworkCallback {
        final /* synthetic */ NetworkChangeWatcher a;

        b(NetworkChangeWatcher r1) {
            this.a = r1;
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onAvailable(@NotNull Network r2) {
            Intrinsics.checkNotNullParameter(r2, "network");
            NetworkChangeWatcher.c(this.a, r2);
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onCapabilitiesChanged(@NotNull Network r2, @NotNull NetworkCapabilities r3) {
            Intrinsics.checkNotNullParameter(r2, "network");
            Intrinsics.checkNotNullParameter(r3, "networkCapabilities");
            NetworkChangeWatcher.c(this.a, r2);
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(@NotNull Network r2) {
            Intrinsics.checkNotNullParameter(r2, "network");
            NetworkChangeWatcher.c(this.a, null);
        }
    }

    static {
        f = new a(null);
    }

    public NetworkChangeWatcher() {
        this.e = -1;
    }

    public static final /* synthetic */ int a(NetworkChangeWatcher r0) {
        return r0.e;
    }

    public static final /* synthetic */ g b(NetworkChangeWatcher r0) {
        return r0.a;
    }

    public static final /* synthetic */ void c(NetworkChangeWatcher r0, Network r1) {
        r0.f(r1);
    }

    public static final /* synthetic */ void d(NetworkChangeWatcher r0, int r1) {
        r0.e = r1;
    }

    private final void f(Network r5) {
        int r0 = -1;
        if (r5 != null) goto L8;
        this.e = -1;
        g r6 = this.a;
        if (r6 == null) goto L33;
        r6.c(-1);
        return;
    L33:
        return;
    L8:
        ConnectivityManager r1 = this.b;
        if (r1 != null) goto L11;
        Intrinsics.x("mConnectManager");
        r1 = null;
    L11:
        NetworkCapabilities r7 = r1.getNetworkCapabilities(r5);
        boolean r2 = true;
        if (r7 != null) goto L14;
    L16:
        boolean r3 = false;
    L17:
        if (r3 == false) goto L19;
        r0 = 1;
    L27:
        if (r0 == this.e) goto L31;
        g r8 = this.a;
        if (r8 == null) goto L31;
        r8.c(r0);
    L31:
        this.e = r0;
        return;
    L19:
        if (r7 != null) goto L21;
    L23:
        r2 = false;
    L24:
        if (r2 == false) goto L27;
        r0 = 0;
        goto L27
    L21:
        if (r7.hasTransport(0) != true) goto L23;
    L14:
        if (r7.hasTransport(1) != true) goto L16;
        r3 = true;
        goto L17
    }

    public final void e(@Nullable Context r9) {
        ConnectivityManager r0 = null;
        if (r9 == null) goto L5;
        Object r1 = r9.getSystemService("connectivity");
    L7:
        if ((r1 instanceof ConnectivityManager) == false) goto L36;
        ConnectivityManager r2 = (ConnectivityManager) r1;
        this.b = r2;
        int r3 = Build.VERSION.SDK_INT;
        if (r3 < 23) goto L14;
        if (r2 != null) goto L12;
        Intrinsics.x("mConnectManager");
        ConnectivityManager r4 = null;
    L13:
        Network r5 = androidx.work.impl.constraints.trackers.e.a(r4);
    L25:
        if (r5 == null) goto L28;
        f(r5);
    L28:
        if (r3 < 24) goto L30;
        b r10 = new b(this);
        this.d = r10;
        androidx.work.impl.constraints.trackers.f.a(r2, r10);
        return;
    L30:
        ConnectivityManager r6 = this.b;
        if (r6 != null) goto L33;
        Intrinsics.x("mConnectManager");
    L34:
        this.c = new NetworkChangeReceiver(r0, new NetworkChangeWatcher$doInit$2(this));
        r9.getApplicationContext().registerReceiver(this.c, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
        return;
    L33:
        r0 = r6;
        goto L34
    L12:
        r4 = r2;
        goto L13
    L14:
        if (r2 != null) goto L16;
        Intrinsics.x("mConnectManager");
        ConnectivityManager r7 = null;
    L17:
        Network[] r8 = r7.getAllNetworks();
        Intrinsics.checkNotNullExpressionValue(r8, "mConnectManager.allNetworks");
        if (r8.length != 0) goto L20;
        boolean r11 = true;
    L22:
        if ((!r11) == false) goto L24;
        r5 = r8[0];
        goto L25
    L24:
        r5 = null;
        goto L25
    L20:
        r11 = false;
        goto L22
    L16:
        r7 = r2;
        goto L17
    L36:
        return;
    L5:
        r1 = null;
        goto L7
    }

    public final void g(@Nullable g r1) {
        this.a = r1;
    }

    public final void h(@Nullable Context r2) {
        NetworkChangeReceiver r0 = this.c;
        if (r0 == null) goto L8;
        if (r2 == null) goto L8;
        Context r3 = r2.getApplicationContext();
        if (r3 == null) goto L8;
        r3.unregisterReceiver(r0);
    L8:
        ConnectivityManager.NetworkCallback r4 = this.d;
        if (r4 == null) goto L15;
        ConnectivityManager r1 = this.b;
        if (r1 != null) goto L13;
        Intrinsics.x("mConnectManager");
        r1 = null;
    L13:
        r1.unregisterNetworkCallback(r4);
        return;
    }
}
