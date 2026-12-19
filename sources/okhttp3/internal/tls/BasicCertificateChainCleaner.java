package okhttp3.internal.tls;

import java.security.GeneralSecurityException;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class BasicCertificateChainCleaner extends CertificateChainCleaner {

    @NotNull
    public static final Companion Companion = null;

    @NotNull
    private final TrustRootIndex trustRootIndex;

    @Metadata
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        Companion = new Companion(null);
    }

    public BasicCertificateChainCleaner(@NotNull TrustRootIndex r2) {
        Intrinsics.checkNotNullParameter(r2, "trustRootIndex");
        this.trustRootIndex = r2;
    }

    private final boolean verifySignature(X509Certificate r3, X509Certificate r4) {
        if (Intrinsics.c(r3.getIssuerDN(), r4.getSubjectDN()) == true) goto L9;
        return false;
    L9:
        r3.verify(r4.getPublicKey());     // Catch: GeneralSecurityException -> L8
        return true;
    L11:
        return false;
    }

    @Override // okhttp3.internal.tls.CertificateChainCleaner
    @NotNull
    public List<Certificate> clean(@NotNull List<? extends Certificate> r8, @NotNull String r9) throws SSLPeerUnverifiedException {
        Intrinsics.checkNotNullParameter(r8, "chain");
        Intrinsics.checkNotNullParameter(r9, "hostname");
        ArrayDeque r10 = new ArrayDeque(r8);
        ArrayList r11 = new ArrayList();
        Object r0 = r10.removeFirst();
        Intrinsics.checkNotNullExpressionValue(r0, "queue.removeFirst()");
        r11.add(r0);
        int r1 = 0;
        boolean r2 = false;
    L4:
        if (r1 >= 9) goto L31;
        r1 = r1 + 1;
        X509Certificate r3 = (X509Certificate) r11.get(r11.size() - 1);
        X509Certificate r4 = this.trustRootIndex.findByIssuerAndSignature(r3);
        if (r4 != null) goto L8;
        Iterator r5 = r10.iterator();
        Intrinsics.checkNotNullExpressionValue(r5, "queue.iterator()");
    L18:
        if (r5.hasNext() == false) goto L26;
        Object r6 = r5.next();
        if (r6 == null) goto L25;
        X509Certificate r7 = (X509Certificate) r6;
        if (verifySignature(r3, r7) == false) goto L18;
        r5.remove();
        r11.add(r7);
        goto L4
    L25:
        throw new NullPointerException("null cannot be cast to non-null type java.security.cert.X509Certificate");
    L26:
        if (r2 == false) goto L29;
        return r11;
    L29:
        throw new SSLPeerUnverifiedException(Intrinsics.o("Failed to find a trusted cert that signed ", r3));
    L8:
        if (r11.size() <= 1) goto L10;
    L11:
        r11.add(r4);
    L13:
        if (verifySignature(r4, r4) == true) goto L14;
        r2 = true;
        goto L4
    L14:
        return r11;
    L10:
        if (Intrinsics.c(r3, r4) == true) goto L13;
    L31:
        throw new SSLPeerUnverifiedException(Intrinsics.o("Certificate chain too long: ", r11));
    }

    public boolean equals(@Nullable Object r3) {
        if (r3 != this) goto L6;
        return true;
    L6:
        if ((r3 instanceof BasicCertificateChainCleaner) == true) goto L8;
    L10:
        return false;
    L8:
        if (Intrinsics.c(((BasicCertificateChainCleaner) r3).trustRootIndex, this.trustRootIndex) == false) goto L10;
        return true;
    }

    public int hashCode() {
        return this.trustRootIndex.hashCode();
    }
}
