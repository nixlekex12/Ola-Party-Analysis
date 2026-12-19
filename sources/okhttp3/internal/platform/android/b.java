package okhttp3.internal.platform.android;

import android.net.ssl.SSLSockets;
import javax.net.ssl.SSLSocket;

/* JADX INFO: loaded from: classes10.dex */
public final /* synthetic */ class b {
    public static /* bridge */ /* synthetic */ boolean a(SSLSocket r0) {
        return SSLSockets.isSupportedSocket(r0);
    }
}
