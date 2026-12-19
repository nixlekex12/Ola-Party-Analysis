package org.conscrypt;

import javax.net.ssl.SSLSession;

/* JADX INFO: loaded from: classes12.dex */
interface SSLServerSessionCache {
    byte[] getSessionData(byte[] r1);

    void putSessionData(SSLSession r1, byte[] r2);
}
