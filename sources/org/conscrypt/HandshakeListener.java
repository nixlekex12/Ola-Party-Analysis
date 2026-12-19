package org.conscrypt;

import javax.net.ssl.SSLException;

/* JADX INFO: loaded from: classes12.dex */
public abstract class HandshakeListener {
    public HandshakeListener() {
    }

    public abstract void onHandshakeFinished() throws SSLException;
}
