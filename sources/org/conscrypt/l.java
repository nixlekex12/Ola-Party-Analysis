package org.conscrypt;

import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;

/* JADX INFO: loaded from: classes12.dex */
public final /* synthetic */ class l {
    public static /* bridge */ /* synthetic */ SSLSession a(SSLSocket r0) {
        return r0.getHandshakeSession();
    }
}
