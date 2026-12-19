package okhttp3;

import java.io.IOException;
import java.security.Principal;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.j;
import kotlin.jvm.JvmName;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import okhttp3.internal.Util;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class Handshake {

    @NotNull
    public static final Companion Companion = null;

    @NotNull
    private final CipherSuite cipherSuite;

    @NotNull
    private final List<Certificate> localCertificates;

    @NotNull
    private final j peerCertificates$delegate;

    @NotNull
    private final TlsVersion tlsVersion;

    @Metadata
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker r1) {
            this();
        }

        private final List<Certificate> toImmutableList(Certificate[] r2) {
            if (r2 == null) goto L5;
            return Util.immutableListOf(Arrays.copyOf(r2, r2.length));
        L5:
            return r.m();
        }

        @Deprecated
        @JvmName
        @NotNull
        /* JADX INFO: renamed from: -deprecated_get, reason: not valid java name */
        public final Handshake m888deprecated_get(@NotNull SSLSession r2) throws IOException {
            Intrinsics.checkNotNullParameter(r2, "sslSession");
            return get(r2);
        }

        @JvmStatic
        @JvmName
        @NotNull
        public final Handshake get(@NotNull SSLSession r6) throws IOException {
            Intrinsics.checkNotNullParameter(r6, "<this>");
            String r0 = r6.getCipherSuite();
            if (r0 == null) goto L26;
            if (Intrinsics.c(r0, "TLS_NULL_WITH_NULL_NULL") == false) goto L7;
            boolean r1 = true;
        L8:
            if (r1 == true) goto L24;
            CipherSuite r2 = CipherSuite.Companion.forJavaName(r0);
            String r3 = r6.getProtocol();
            if (r3 == null) goto L22;
            if (Intrinsics.c("NONE", r3) == true) goto L20;
            TlsVersion r4 = TlsVersion.Companion.forJavaName(r3);
            final List<Certificate> r5 = toImmutableList(r6.getPeerCertificates());     // Catch: SSLPeerUnverifiedException -> L16
        L18:
            return new Handshake(r4, r2, toImmutableList(r6.getLocalCertificates()), new Handshake$Companion$handshake$1(r5));
        L16:
            r5 = r.m();
            goto L18
        L20:
            throw new IOException("tlsVersion == NONE");
        L22:
            throw new IllegalStateException("tlsVersion == null".toString());
        L24:
            throw new IOException(Intrinsics.o("cipherSuite == ", r0));
        L7:
            r1 = Intrinsics.c(r0, "SSL_NULL_WITH_NULL_NULL");
            goto L8
        L26:
            throw new IllegalStateException("cipherSuite == null".toString());
        }

        @JvmStatic
        @NotNull
        public final Handshake get(@NotNull TlsVersion r3, @NotNull CipherSuite r4, @NotNull List<? extends Certificate> r5, @NotNull List<? extends Certificate> r6) {
            Intrinsics.checkNotNullParameter(r3, "tlsVersion");
            Intrinsics.checkNotNullParameter(r4, "cipherSuite");
            Intrinsics.checkNotNullParameter(r5, "peerCertificates");
            Intrinsics.checkNotNullParameter(r6, "localCertificates");
            final List r7 = Util.toImmutableList(r5);
            return new Handshake(r3, r4, Util.toImmutableList(r6), new Handshake$Companion$get$1(r7));
        }
    }

    static {
        Companion = new Companion(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Handshake(@NotNull TlsVersion r2, @NotNull CipherSuite r3, @NotNull List<? extends Certificate> r4, @NotNull final Function0<? extends List<? extends Certificate>> r5) {
        Intrinsics.checkNotNullParameter(r2, "tlsVersion");
        Intrinsics.checkNotNullParameter(r3, "cipherSuite");
        Intrinsics.checkNotNullParameter(r4, "localCertificates");
        Intrinsics.checkNotNullParameter(r5, "peerCertificatesFn");
        this.tlsVersion = r2;
        this.cipherSuite = r3;
        this.localCertificates = r4;
        this.peerCertificates$delegate = k.b(new AnonymousClass2(r5));
    }

    @JvmStatic
    @JvmName
    @NotNull
    public static final Handshake get(@NotNull SSLSession r1) throws IOException {
        return Companion.get(r1);
    }

    @JvmStatic
    @NotNull
    public static final Handshake get(@NotNull TlsVersion r1, @NotNull CipherSuite r2, @NotNull List<? extends Certificate> r3, @NotNull List<? extends Certificate> r4) {
        return Companion.get(r1, r2, r3, r4);
    }

    private final String getName(Certificate r2) {
        if ((r2 instanceof X509Certificate) == true) goto L7;
        String r3 = r2.getType();
        Intrinsics.checkNotNullExpressionValue(r3, "type");
        return r3;
    L7:
        return ((X509Certificate) r2).getSubjectDN().toString();
    }

    @Deprecated
    @JvmName
    @NotNull
    /* JADX INFO: renamed from: -deprecated_cipherSuite, reason: not valid java name */
    public final CipherSuite m882deprecated_cipherSuite() {
        return this.cipherSuite;
    }

    @Deprecated
    @JvmName
    @NotNull
    /* JADX INFO: renamed from: -deprecated_localCertificates, reason: not valid java name */
    public final List<Certificate> m883deprecated_localCertificates() {
        return this.localCertificates;
    }

    @Deprecated
    @JvmName
    @Nullable
    /* JADX INFO: renamed from: -deprecated_localPrincipal, reason: not valid java name */
    public final Principal m884deprecated_localPrincipal() {
        return localPrincipal();
    }

    @Deprecated
    @JvmName
    @NotNull
    /* JADX INFO: renamed from: -deprecated_peerCertificates, reason: not valid java name */
    public final List<Certificate> m885deprecated_peerCertificates() {
        return peerCertificates();
    }

    @Deprecated
    @JvmName
    @Nullable
    /* JADX INFO: renamed from: -deprecated_peerPrincipal, reason: not valid java name */
    public final Principal m886deprecated_peerPrincipal() {
        return peerPrincipal();
    }

    @Deprecated
    @JvmName
    @NotNull
    /* JADX INFO: renamed from: -deprecated_tlsVersion, reason: not valid java name */
    public final TlsVersion m887deprecated_tlsVersion() {
        return this.tlsVersion;
    }

    @JvmName
    @NotNull
    public final CipherSuite cipherSuite() {
        return this.cipherSuite;
    }

    public boolean equals(@Nullable Object r3) {
        if ((r3 instanceof Handshake) == false) goto L13;
        Handshake r4 = (Handshake) r3;
        if (r4.tlsVersion != this.tlsVersion) goto L13;
        if (Intrinsics.c(r4.cipherSuite, this.cipherSuite) == false) goto L13;
        if (Intrinsics.c(r4.peerCertificates(), peerCertificates()) == false) goto L13;
        if (Intrinsics.c(r4.localCertificates, this.localCertificates) == false) goto L13;
        return true;
    L13:
        return false;
    }

    public int hashCode() {
        return ((((((527 + this.tlsVersion.hashCode()) * 31) + this.cipherSuite.hashCode()) * 31) + peerCertificates().hashCode()) * 31) + this.localCertificates.hashCode();
    }

    @JvmName
    @NotNull
    public final List<Certificate> localCertificates() {
        return this.localCertificates;
    }

    @JvmName
    @Nullable
    public final Principal localPrincipal() {
        Object r0 = r.j0(this.localCertificates);
        if ((r0 instanceof X509Certificate) == false) goto L5;
        X509Certificate r1 = (X509Certificate) r0;
    L6:
        if (r1 != null) goto L9;
        return null;
    L9:
        return r1.getSubjectX500Principal();
    L5:
        r1 = null;
        goto L6
    }

    @JvmName
    @NotNull
    public final List<Certificate> peerCertificates() {
        return (List) this.peerCertificates$delegate.getValue();
    }

    @JvmName
    @Nullable
    public final Principal peerPrincipal() {
        Object r0 = r.j0(peerCertificates());
        if ((r0 instanceof X509Certificate) == false) goto L5;
        X509Certificate r1 = (X509Certificate) r0;
    L6:
        if (r1 != null) goto L9;
        return null;
    L9:
        return r1.getSubjectX500Principal();
    L5:
        r1 = null;
        goto L6
    }

    @JvmName
    @NotNull
    public final TlsVersion tlsVersion() {
        return this.tlsVersion;
    }

    @NotNull
    public String toString() {
        List<Certificate> r0 = peerCertificates();
        ArrayList r1 = new ArrayList(r.w(r0, 10));
        Iterator<T> r2 = r0.iterator();
    L4:
        if (r2.hasNext() == false) goto L6;
        r1.add(getName((Certificate) r2.next()));
        goto L4
    L6:
        String r3 = r1.toString();
        StringBuilder r4 = new StringBuilder();
        r4.append("Handshake{tlsVersion=");
        r4.append(this.tlsVersion);
        r4.append(" cipherSuite=");
        r4.append(this.cipherSuite);
        r4.append(" peerCertificates=");
        r4.append(r3);
        r4.append(" localCertificates=");
        List<Certificate> r5 = this.localCertificates;
        ArrayList r6 = new ArrayList(r.w(r5, 10));
        Iterator<T> r7 = r5.iterator();
    L8:
        if (r7.hasNext() == false) goto L10;
        r6.add(getName((Certificate) r7.next()));
        goto L8
    L10:
        r4.append(r6);
        r4.append('}');
        return r4.toString();
    }
}
