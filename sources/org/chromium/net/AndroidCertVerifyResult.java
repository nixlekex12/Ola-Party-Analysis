package org.chromium.net;

import java.security.cert.CertificateEncodingException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.chromium.base.annotations.CalledByNative;
import org.chromium.base.annotations.JNINamespace;

/* JADX INFO: loaded from: classes10.dex */
@JNINamespace
public class AndroidCertVerifyResult {
    private final int a;
    private final boolean b;
    private final List<X509Certificate> c;

    public AndroidCertVerifyResult(int r1) {
        this.a = r1;
        this.c = Collections.emptyList();
    }

    public AndroidCertVerifyResult(int r1, boolean r2, List<X509Certificate> r3) {
        this.a = r1;
        this.b = r2;
        this.c = new ArrayList(r3);
    }

    @CalledByNative
    public byte[][] getCertificateChainEncoded() {
        byte[][] r0 = new byte[this.c.size()][];
        int r2 = 0;
    L10:
        if (r2 >= this.c.size()) goto L7;
        r0[r2] = this.c.get(r2).getEncoded();     // Catch: CertificateEncodingException -> L8
        r2 = r2 + 1;
        goto L10
    L7:
        return r0;
    L9:
        return new byte[0][];
    }

    @CalledByNative
    public int getStatus() {
        return this.a;
    }

    @CalledByNative
    public boolean isIssuedByKnownRoot() {
        return this.b;
    }
}
