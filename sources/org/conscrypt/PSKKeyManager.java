package org.conscrypt;

import java.net.Socket;
import javax.crypto.SecretKey;
import javax.net.ssl.KeyManager;
import javax.net.ssl.SSLEngine;

/* JADX INFO: loaded from: classes12.dex */
@Deprecated
public interface PSKKeyManager extends KeyManager {
    String chooseClientKeyIdentity(String r1, Socket r2);

    String chooseClientKeyIdentity(String r1, SSLEngine r2);

    String chooseServerKeyIdentityHint(Socket r1);

    String chooseServerKeyIdentityHint(SSLEngine r1);

    SecretKey getKey(String r1, String r2, Socket r3);

    SecretKey getKey(String r1, String r2, SSLEngine r3);
}
