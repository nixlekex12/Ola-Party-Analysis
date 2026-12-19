package org.conscrypt;

import javax.net.ssl.SSLSession;

/* JADX INFO: loaded from: classes12.dex */
public interface SSLClientSessionCache {
    byte[] getSessionData(String r1, int r2);

    void putSessionData(SSLSession r1, byte[] r2);
}
