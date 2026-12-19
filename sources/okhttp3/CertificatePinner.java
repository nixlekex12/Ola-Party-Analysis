package okhttp3;

import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import javax.net.ssl.SSLPeerUnverifiedException;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.collections.j;
import kotlin.collections.r;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.e0;
import kotlin.text.h;
import okhttp3.internal.HostnamesKt;
import okhttp3.internal.tls.CertificateChainCleaner;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class CertificatePinner {

    @NotNull
    public static final Companion Companion = null;

    @JvmField
    @NotNull
    public static final CertificatePinner DEFAULT = null;

    @Nullable
    private final CertificateChainCleaner certificateChainCleaner;

    @NotNull
    private final Set<Pin> pins;

    @Metadata
    public static final class Builder {

        @NotNull
        private final List<Pin> pins;

        public Builder() {
            this.pins = new ArrayList();
        }

        @NotNull
        public final Builder add(@NotNull String r6, @NotNull String... r7) {
            Intrinsics.checkNotNullParameter(r6, "pattern");
            Intrinsics.checkNotNullParameter(r7, "pins");
            int r0 = r7.length;
            int r1 = 0;
        L3:
            if (r1 >= r0) goto L5;
            String r2 = r7[r1];
            r1 = r1 + 1;
            getPins().add(new Pin(r6, r2));
            goto L3
        L5:
            return this;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @NotNull
        public final CertificatePinner build() {
            return new CertificatePinner(r.Z0(this.pins), null, 2, 0 == true ? 1 : 0);
        }

        @NotNull
        public final List<Pin> getPins() {
            return this.pins;
        }
    }

    @Metadata
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker r1) {
            this();
        }

        @JvmStatic
        @NotNull
        public final String pin(@NotNull Certificate r2) {
            Intrinsics.checkNotNullParameter(r2, "certificate");
            if ((r2 instanceof X509Certificate) == false) goto L7;
            return Intrinsics.o("sha256/", sha256Hash((X509Certificate) r2).base64());
        L7:
            throw new IllegalArgumentException("Certificate pinning requires X509 certificates".toString());
        }

        @JvmStatic
        @NotNull
        public final ByteString sha1Hash(@NotNull X509Certificate r8) {
            Intrinsics.checkNotNullParameter(r8, "<this>");
            ByteString.Companion r1 = ByteString.Companion;
            byte[] r2 = r8.getPublicKey().getEncoded();
            Intrinsics.checkNotNullExpressionValue(r2, "publicKey.encoded");
            return ByteString.Companion.of$default(r1, r2, 0, 0, 3, null).sha1();
        }

        @JvmStatic
        @NotNull
        public final ByteString sha256Hash(@NotNull X509Certificate r8) {
            Intrinsics.checkNotNullParameter(r8, "<this>");
            ByteString.Companion r1 = ByteString.Companion;
            byte[] r2 = r8.getPublicKey().getEncoded();
            Intrinsics.checkNotNullExpressionValue(r2, "publicKey.encoded");
            return ByteString.Companion.of$default(r1, r2, 0, 0, 3, null).sha256();
        }
    }

    @Metadata
    public static final class Pin {

        @NotNull
        private final ByteString hash;

        @NotNull
        private final String hashAlgorithm;

        @NotNull
        private final String pattern;

        public Pin(@NotNull String r12, @NotNull String r13) {
            Intrinsics.checkNotNullParameter(r12, "pattern");
            Intrinsics.checkNotNullParameter(r13, "pin");
            if (h.P(r12, "*.", false, 2, null) == false) goto L7;
            if (h.h0(r12, "*", 1, false, 4, null) != (-1)) goto L7;
        L12:
            boolean r0 = true;
        L14:
            if (r0 == false) goto L37;
            String r1 = HostnamesKt.toCanonicalHost(r12);
            if (r1 == null) goto L35;
            this.pattern = r1;
            if (h.P(r13, "sha1/", false, 2, null) == false) goto L25;
            this.hashAlgorithm = "sha1";
            ByteString.Companion r14 = ByteString.Companion;
            String r2 = r13.substring(5);
            Intrinsics.checkNotNullExpressionValue(r2, "this as java.lang.String).substring(startIndex)");
            ByteString r15 = r14.decodeBase64(r2);
            if (r15 == null) goto L23;
        L21:
            this.hash = r15;
            return;
        L23:
            throw new IllegalArgumentException(Intrinsics.o("Invalid pin hash: ", r13));
        L25:
            if (h.P(r13, "sha256/", false, 2, null) == false) goto L33;
            this.hashAlgorithm = "sha256";
            ByteString.Companion r16 = ByteString.Companion;
            String r3 = r13.substring(7);
            Intrinsics.checkNotNullExpressionValue(r3, "this as java.lang.String).substring(startIndex)");
            r15 = r16.decodeBase64(r3);
            if (r15 != null) goto L21;
            throw new IllegalArgumentException(Intrinsics.o("Invalid pin hash: ", r13));
        L33:
            throw new IllegalArgumentException(Intrinsics.o("pins must start with 'sha256/' or 'sha1/': ", r13));
        L35:
            throw new IllegalArgumentException(Intrinsics.o("Invalid pattern: ", r12));
        L37:
            throw new IllegalArgumentException(Intrinsics.o("Unexpected pattern: ", r12).toString());
        L7:
            if (h.P(r12, "**.", false, 2, null) == false) goto L11;
            if (h.h0(r12, "*", 2, false, 4, null) == (-1)) goto L12;
        L11:
            if (h.h0(r12, "*", 0, false, 6, null) == (-1)) goto L12;
            r0 = false;
            goto L14
        }

        public boolean equals(@Nullable Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if ((r5 instanceof Pin) == true) goto L8;
            return false;
        L8:
            Pin r6 = (Pin) r5;
            if (Intrinsics.c(this.pattern, r6.pattern) == true) goto L12;
            return false;
        L12:
            if (Intrinsics.c(this.hashAlgorithm, r6.hashAlgorithm) == true) goto L15;
            return false;
        L15:
            if (Intrinsics.c(this.hash, r6.hash) == true) goto L17;
            return false;
        L17:
            return true;
        }

        @NotNull
        public final ByteString getHash() {
            return this.hash;
        }

        @NotNull
        public final String getHashAlgorithm() {
            return this.hashAlgorithm;
        }

        @NotNull
        public final String getPattern() {
            return this.pattern;
        }

        public int hashCode() {
            return (((this.pattern.hashCode() * 31) + this.hashAlgorithm.hashCode()) * 31) + this.hash.hashCode();
        }

        public final boolean matchesCertificate(@NotNull X509Certificate r3) {
            Intrinsics.checkNotNullParameter(r3, "certificate");
            String r0 = this.hashAlgorithm;
            if (Intrinsics.c(r0, "sha256") == false) goto L7;
            ByteString r1 = this.hash;
            ByteString r4 = CertificatePinner.Companion.sha256Hash(r3);
        L11:
            return Intrinsics.c(r1, r4);
        L7:
            if (Intrinsics.c(r0, "sha1") == false) goto L9;
            r1 = this.hash;
            r4 = CertificatePinner.Companion.sha1Hash(r3);
            goto L11
        L9:
            return false;
        }

        public final boolean matchesHostname(@NotNull String r12) {
            Intrinsics.checkNotNullParameter(r12, "hostname");
            if (h.P(this.pattern, "**.", false, 2, null) == false) goto L11;
            int r7 = this.pattern.length() - 3;
            int r0 = r12.length() - r7;
            if (h.E(r12, r12.length() - r7, this.pattern, 3, r7, false, 16, null) == false) goto L19;
            if (r0 != 0) goto L8;
        L9:
            return true;
        L8:
            if (r12.charAt(r0 - 1) == '.') goto L9;
            return false;
        L19:
            return false;
        L11:
            if (h.P(this.pattern, "*.", false, 2, null) == false) goto L18;
            int r8 = this.pattern.length() - 1;
            int r1 = r12.length() - r8;
            if (h.E(r12, r12.length() - r8, this.pattern, 1, r8, false, 16, null) == true) goto L15;
            return false;
        L15:
            if (h.m0(r12, '.', r1 - 1, false, 4, null) == (-1)) goto L9;
            return false;
        L18:
            return Intrinsics.c(r12, this.pattern);
        }

        @NotNull
        public String toString() {
            return this.hashAlgorithm + '/' + this.hash.base64();
        }
    }

    static {
        Companion = new Companion(null);
        DEFAULT = new Builder().build();
    }

    public CertificatePinner(@NotNull Set<Pin> r2, @Nullable CertificateChainCleaner r3) {
        Intrinsics.checkNotNullParameter(r2, "pins");
        this.pins = r2;
        this.certificateChainCleaner = r3;
    }

    public /* synthetic */ CertificatePinner(Set r1, CertificateChainCleaner r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = null;
    L5:
        this(r1, r2);
    }

    @JvmStatic
    @NotNull
    public static final String pin(@NotNull Certificate r1) {
        return Companion.pin(r1);
    }

    @JvmStatic
    @NotNull
    public static final ByteString sha1Hash(@NotNull X509Certificate r1) {
        return Companion.sha1Hash(r1);
    }

    @JvmStatic
    @NotNull
    public static final ByteString sha256Hash(@NotNull X509Certificate r1) {
        return Companion.sha256Hash(r1);
    }

    public final void check(@NotNull final String r2, @NotNull final List<? extends Certificate> r3) throws SSLPeerUnverifiedException {
        Intrinsics.checkNotNullParameter(r2, "hostname");
        Intrinsics.checkNotNullParameter(r3, "peerCertificates");
        check$okhttp(r2, new AnonymousClass1(this, r3, r2));
    }

    @Deprecated
    public final void check(@NotNull String r2, @NotNull Certificate... r3) throws SSLPeerUnverifiedException {
        Intrinsics.checkNotNullParameter(r2, "hostname");
        Intrinsics.checkNotNullParameter(r3, "peerCertificates");
        check(r2, j.h0(r3));
    }

    public final void check$okhttp(@NotNull String r10, @NotNull Function0<? extends List<? extends X509Certificate>> r11) {
        Intrinsics.checkNotNullParameter(r10, "hostname");
        Intrinsics.checkNotNullParameter(r11, "cleanedPeerCertificatesFn");
        List<Pin> r0 = findMatchingPins(r10);
        if (r0.isEmpty() == false) goto L5;
        return;
    L5:
        List<? extends X509Certificate> r12 = r11.invoke();
        Iterator<? extends X509Certificate> r1 = r12.iterator();
    L7:
        if (r1.hasNext() == false) goto L27;
        X509Certificate r2 = r1.next();
        Iterator<Pin> r3 = r0.iterator();
        ByteString r4 = null;
        ByteString r5 = null;
    L10:
        if (r3.hasNext() == false) goto L7;
        Pin r6 = r3.next();
        String r7 = r6.getHashAlgorithm();
        if (Intrinsics.c(r7, "sha256") == true) goto L13;
        if (Intrinsics.c(r7, "sha1") == false) goto L26;
        if (r5 != null) goto L23;
        r5 = Companion.sha1Hash(r2);
    L23:
        if (Intrinsics.c(r6.getHash(), r5) == false) goto L10;
        return;
    L26:
        throw new AssertionError(Intrinsics.o("unsupported hashAlgorithm: ", r6.getHashAlgorithm()));
    L13:
        if (r4 != null) goto L16;
        r4 = Companion.sha256Hash(r2);
    L16:
        if (Intrinsics.c(r6.getHash(), r4) == false) goto L10;
        return;
    L27:
        StringBuilder r8 = new StringBuilder();
        r8.append("Certificate pinning failure!");
        r8.append("\n  Peer certificate chain:");
        Iterator<? extends X509Certificate> r13 = r12.iterator();
    L29:
        if (r13.hasNext() == false) goto L31;
        X509Certificate r9 = r13.next();
        r8.append("\n    ");
        r8.append(Companion.pin(r9));
        r8.append(": ");
        r8.append(r9.getSubjectDN().getName());
        goto L29
    L31:
        r8.append("\n  Pinned certificates for ");
        r8.append(r10);
        r8.append(":");
        Iterator<Pin> r14 = r0.iterator();
    L33:
        if (r14.hasNext() == false) goto L35;
        Pin r15 = r14.next();
        r8.append("\n    ");
        r8.append(r15);
        goto L33
    L35:
        String r16 = r8.toString();
        Intrinsics.checkNotNullExpressionValue(r16, "StringBuilder().apply(builderAction).toString()");
        throw new SSLPeerUnverifiedException(r16);
    }

    public boolean equals(@Nullable Object r3) {
        if ((r3 instanceof CertificatePinner) == false) goto L9;
        CertificatePinner r4 = (CertificatePinner) r3;
        if (Intrinsics.c(r4.pins, this.pins) == false) goto L9;
        if (Intrinsics.c(r4.certificateChainCleaner, this.certificateChainCleaner) == false) goto L9;
        return true;
    L9:
        return false;
    }

    @NotNull
    public final List<Pin> findMatchingPins(@NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, "hostname");
        Set<Pin> r0 = this.pins;
        List<Pin> r1 = r.m();
        Iterator<T> r2 = r0.iterator();
    L4:
        if (r2.hasNext() == false) goto L11;
        Object r3 = r2.next();
        if (((Pin) r3).matchesHostname(r5) == false) goto L4;
        if (r1.isEmpty() == false) goto L10;
        r1 = new ArrayList();
    L10:
        e0.c(r1).add(r3);
        goto L4
    L11:
        return r1;
    }

    @Nullable
    public final CertificateChainCleaner getCertificateChainCleaner$okhttp() {
        return this.certificateChainCleaner;
    }

    @NotNull
    public final Set<Pin> getPins() {
        return this.pins;
    }

    public int hashCode() {
        int r1 = (1517 + this.pins.hashCode()) * 41;
        CertificateChainCleaner r0 = this.certificateChainCleaner;
        if (r0 == null) goto L5;
        int r2 = r0.hashCode();
    L7:
        return r1 + r2;
    L5:
        r2 = 0;
        goto L7
    }

    @NotNull
    public final CertificatePinner withCertificateChainCleaner$okhttp(@NotNull CertificateChainCleaner r3) {
        Intrinsics.checkNotNullParameter(r3, "certificateChainCleaner");
        if (Intrinsics.c(this.certificateChainCleaner, r3) == false) goto L6;
        return this;
    L6:
        return new CertificatePinner(this.pins, r3);
    }
}
