package okhttp3.internal.platform.android;

import android.net.ssl.SSLSockets;
import javax.net.ssl.SSLSocket;

/* JADX INFO: loaded from: classes10.dex */
public final /* synthetic */ class a {
    public static /* bridge */ /* synthetic */ void a(SSLSocket r0, boolean r1) {
        SSLSockets.setUseSessionTickets(r0, r1);
    }
}
