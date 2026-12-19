package org.conscrypt;

import java.security.PublicKey;
import java.security.cert.TrustAnchor;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.security.auth.x500.X500Principal;

/* JADX INFO: loaded from: classes12.dex */
public final class TrustedCertificateIndex {
    private final Map<X500Principal, List<TrustAnchor>> subjectToTrustAnchors;

    public TrustedCertificateIndex() {
        this.subjectToTrustAnchors = new HashMap();
    }

    public TrustedCertificateIndex(Set<TrustAnchor> r2) {
        this.subjectToTrustAnchors = new HashMap();
        index(r2);
    }

    private static TrustAnchor findBySubjectAndPublicKey(X509Certificate r4, Collection<TrustAnchor> r5) {
        PublicKey r6 = r4.getPublicKey();
        Iterator<TrustAnchor> r7 = r5.iterator();
    L4:
        if (r7.hasNext() == false) goto L24;
        TrustAnchor r1 = r7.next();
        X509Certificate r2 = r1.getTrustedCert();     // Catch: Exception -> L23
        if (r2 == null) goto L9;
        PublicKey r3 = r2.getPublicKey();     // Catch: Exception -> L23
    L11:
        if (r3.equals(r6) == true) goto L12;
        if ("X.509".equals(r3.getFormat()) == false) goto L4;
        if ("X.509".equals(r6.getFormat()) == false) goto L4;
        byte[] r8 = r3.getEncoded();     // Catch: Exception -> L23
        byte[] r9 = r6.getEncoded();     // Catch: Exception -> L23
        if (r9 == null) goto L4;
        if (r8 == null) goto L4;
        if (Arrays.equals(r8, r9) == false) goto L4;
        return r1;
    L12:
        return r1;
    L9:
        r3 = r1.getCAPublicKey();     // Catch: Exception -> L23
        goto L11
    L24:
        return null;
    }

    private void index(Set<TrustAnchor> r2) {
        Iterator<TrustAnchor> r3 = r2.iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        index(r3.next());
        goto L4
    }

    public Set<TrustAnchor> findAllByIssuerAndSignature(X509Certificate r6) {
        X500Principal r0 = r6.getIssuerX500Principal();
        Map<X500Principal, List<TrustAnchor>> r1 = this.subjectToTrustAnchors;
        monitor-enter(r1);
        List<TrustAnchor> r2 = this.subjectToTrustAnchors.get(r0);     // Catch: Throwable -> L23
        if (r2 != null) goto L9;
        Set<TrustAnchor> r7 = Collections.emptySet();     // Catch: Throwable -> L23
        monitor-exit(r1);     // Catch: Throwable -> L23
        return r7;
    L9:
        HashSet r3 = new HashSet();     // Catch: Throwable -> L23
        Iterator<TrustAnchor> r4 = r2.iterator();     // Catch: Throwable -> L23
    L11:
        if (r4.hasNext() == false) goto L21;
        TrustAnchor r5 = r4.next();     // Catch: Throwable -> L23
        X509Certificate r8 = r5.getTrustedCert();     // Catch: Exception -> L26 Throwable -> L23
        if (r8 == null) goto L16;
        PublicKey r9 = r8.getPublicKey();     // Catch: Exception -> L26 Throwable -> L23
    L17:
        if (r9 == null) goto L11;
        r6.verify(r9);     // Catch: Exception -> L26 Throwable -> L23
        r3.add(r5);     // Catch: Exception -> L26 Throwable -> L23
        goto L11
    L16:
        r9 = r5.getCAPublicKey();     // Catch: Exception -> L26 Throwable -> L23
        goto L17
    L21:
        monitor-exit(r1);     // Catch: Throwable -> L23
        return r3;
    L23:
        th = move-exception;
        throw th;
    }

    public TrustAnchor findByIssuerAndSignature(X509Certificate r6) {
        X500Principal r0 = r6.getIssuerX500Principal();
        Map<X500Principal, List<TrustAnchor>> r1 = this.subjectToTrustAnchors;
        monitor-enter(r1);
        List<TrustAnchor> r2 = this.subjectToTrustAnchors.get(r0);     // Catch: Throwable -> L21
        if (r2 != null) goto L8;
        monitor-exit(r1);     // Catch: Throwable -> L21
        return null;
    L8:
        Iterator<TrustAnchor> r3 = r2.iterator();     // Catch: Throwable -> L21
    L10:
        if (r3.hasNext() == false) goto L19;
        TrustAnchor r4 = r3.next();     // Catch: Throwable -> L21
        X509Certificate r5 = r4.getTrustedCert();     // Catch: Exception -> L24 Throwable -> L21
        if (r5 == null) goto L15;
        PublicKey r7 = r5.getPublicKey();     // Catch: Exception -> L24 Throwable -> L21
    L16:
        r6.verify(r7);     // Catch: Exception -> L24 Throwable -> L21
        monitor-exit(r1);     // Catch: Throwable -> L21
        return r4;
    L15:
        r7 = r4.getCAPublicKey();     // Catch: Exception -> L24 Throwable -> L21
        goto L16
    L19:
        monitor-exit(r1);     // Catch: Throwable -> L21
        return null;
    L21:
        th = move-exception;
        throw th;
    }

    public TrustAnchor findBySubjectAndPublicKey(X509Certificate r4) {
        X500Principal r0 = r4.getSubjectX500Principal();
        Map<X500Principal, List<TrustAnchor>> r1 = this.subjectToTrustAnchors;
        monitor-enter(r1);
        List<TrustAnchor> r2 = this.subjectToTrustAnchors.get(r0);     // Catch: Throwable -> L12
        if (r2 == null) goto L7;
        TrustAnchor r5 = findBySubjectAndPublicKey(r4, r2);     // Catch: Throwable -> L12
        monitor-exit(r1);     // Catch: Throwable -> L12
        return r5;
    L7:
        monitor-exit(r1);     // Catch: Throwable -> L12
        return null;
    L12:
        th = move-exception;
        throw th;
    }

    public TrustAnchor index(X509Certificate r3) {
        TrustAnchor r0 = new TrustAnchor(r3, null);
        index(r0);
        return r0;
    }

    public void index(TrustAnchor r6) {
        X509Certificate r0 = r6.getTrustedCert();
        if (r0 == null) goto L5;
        X500Principal r1 = r0.getSubjectX500Principal();
    L6:
        Map<X500Principal, List<TrustAnchor>> r2 = this.subjectToTrustAnchors;
        monitor-enter(r2);
        List<TrustAnchor> r3 = this.subjectToTrustAnchors.get(r1);     // Catch: Throwable -> L22
        if (r3 != null) goto L11;
        r3 = new ArrayList(1);     // Catch: Throwable -> L22
        this.subjectToTrustAnchors.put(r1, r3);     // Catch: Throwable -> L22
    L19:
        r3.add(r6);     // Catch: Throwable -> L22
        monitor-exit(r2);     // Catch: Throwable -> L22
        return;
    L11:
        if (r0 == null) goto L19;
        Iterator<TrustAnchor> r4 = r3.iterator();     // Catch: Throwable -> L22
    L14:
        if (r4.hasNext() == false) goto L19;
        if (r0.equals(r4.next().getTrustedCert()) == false) goto L14;
        monitor-exit(r2);     // Catch: Throwable -> L22
        return;
    L22:
        th = move-exception;
        throw th;
    L5:
        r1 = r6.getCA();
        goto L6
    }

    public void reset() {
        Map<X500Principal, List<TrustAnchor>> r0 = this.subjectToTrustAnchors;
        monitor-enter(r0);
        this.subjectToTrustAnchors.clear();     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public void reset(Set<TrustAnchor> r2) {
        Map<X500Principal, List<TrustAnchor>> r0 = this.subjectToTrustAnchors;
        monitor-enter(r0);
        reset();     // Catch: Throwable -> L7
        index(r2);     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }
}
