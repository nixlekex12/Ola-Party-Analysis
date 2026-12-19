package org.conscrypt;

import javax.net.ssl.SSLEngine;
import javax.net.ssl.SSLSession;

/* JADX INFO: loaded from: classes12.dex */
public final /* synthetic */ class g {
    public static /* bridge */ /* synthetic */ SSLSession a(SSLEngine r0) {
        return r0.getHandshakeSession();
    }
}
