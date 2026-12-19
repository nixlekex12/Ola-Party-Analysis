package org.conscrypt;

import java.math.BigInteger;
import java.security.PublicKey;

/* JADX INFO: loaded from: classes12.dex */
public interface CertBlocklist {
    boolean isPublicKeyBlockListed(PublicKey r1);

    boolean isSerialNumberBlockListed(BigInteger r1);
}
