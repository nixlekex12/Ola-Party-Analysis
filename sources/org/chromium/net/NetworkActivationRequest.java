package org.chromium.net;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkRequest;
import javax.annotation.concurrent.GuardedBy;
import org.chromium.base.annotations.CalledByNative;
import org.chromium.base.annotations.JNINamespace;

/* JADX INFO: loaded from: classes10.dex */
@JNINamespace
public class NetworkActivationRequest extends ConnectivityManager.NetworkCallback {
    private final ConnectivityManager a;
    private final Object b;

    @GuardedBy
    private long c;

    interface a {
        void a(long r1, long r3);
    }

    private NetworkActivationRequest(long r3, int r5) {
        this.b = new Object();
        ConnectivityManager r0 = (ConnectivityManager) org.chromium.base.c.d().getSystemService("connectivity");
        this.a = r0;
        if (r0 != null) goto L8;
        return;
    L8:
        r0.requestNetwork(new NetworkRequest.Builder().addTransportType(r5).addCapability(12).build(), this);     // Catch: SecurityException -> L7
        this.c = r3;     // Catch: SecurityException -> L7
        return;
    }

    @CalledByNative
    public static NetworkActivationRequest createMobileNetworkRequest(long r2) {
        return new NetworkActivationRequest(r2, 0);
    }

    @CalledByNative
    private void unregister() {
        Object r0 = this.b;
        monitor-enter(r0);
    L13:
        th = move-exception;
        throw th;
    L5:
        if (this.c == 0) goto L7;
        boolean r1 = true;
    L8:
        this.c = 0;     // Catch: Throwable -> L13
        monitor-exit(r0);     // Catch: Throwable -> L13
        if (r1 == false) goto L18;
        this.a.unregisterNetworkCallback(this);
        return;
    L18:
        return;
    L7:
        r1 = false;
        goto L8
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onAvailable(Network r7) {
        Object r0 = this.b;
        monitor-enter(r0);
    L11:
        th = move-exception;
        throw th;
    L5:
        if (this.c != 0) goto L8;
        monitor-exit(r0);     // Catch: Throwable -> L11
        return;
    L8:
        m.b().a(this.c, NetworkChangeNotifierAutoDetect.t(r7));     // Catch: Throwable -> L11
        monitor-exit(r0);     // Catch: Throwable -> L11
    }
}
