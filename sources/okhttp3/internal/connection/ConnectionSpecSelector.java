package okhttp3.internal.connection;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.UnknownServiceException;
import java.security.cert.CertificateException;
import java.util.Arrays;
import java.util.List;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSocket;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.ConnectionSpec;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class ConnectionSpecSelector {

    @NotNull
    private final List<ConnectionSpec> connectionSpecs;
    private boolean isFallback;
    private boolean isFallbackPossible;
    private int nextModeIndex;

    public ConnectionSpecSelector(@NotNull List<ConnectionSpec> r2) {
        Intrinsics.checkNotNullParameter(r2, "connectionSpecs");
        this.connectionSpecs = r2;
    }

    private final boolean isFallbackPossible(SSLSocket r5) {
        int r0 = this.nextModeIndex;
        int r1 = this.connectionSpecs.size();
    L3:
        if (r0 >= r1) goto L9;
        int r2 = r0 + 1;
        if (this.connectionSpecs.get(r0).isCompatible(r5) == true) goto L6;
        r0 = r2;
        goto L3
    L6:
        return true;
    L9:
        return false;
    }

    @NotNull
    public final ConnectionSpec configureSecureSocket(@NotNull SSLSocket r5) throws IOException {
        Intrinsics.checkNotNullParameter(r5, "sslSocket");
        int r0 = this.nextModeIndex;
        int r1 = this.connectionSpecs.size();
    L3:
        if (r0 >= r1) goto L8;
        int r2 = r0 + 1;
        ConnectionSpec r3 = this.connectionSpecs.get(r0);
        if (r3.isCompatible(r5) == true) goto L6;
        r0 = r2;
        goto L3
    L6:
        this.nextModeIndex = r2;
    L9:
        if (r3 == null) goto L12;
        this.isFallbackPossible = isFallbackPossible(r5);
        r3.apply$okhttp(r5, this.isFallback);
        return r3;
    L12:
        StringBuilder r4 = new StringBuilder();
        r4.append("Unable to find acceptable protocols. isFallback=");
        r4.append(this.isFallback);
        r4.append(", modes=");
        r4.append(this.connectionSpecs);
        r4.append(", supported protocols=");
        String[] r6 = r5.getEnabledProtocols();
        Intrinsics.e(r6);
        String r7 = Arrays.toString(r6);
        Intrinsics.checkNotNullExpressionValue(r7, "toString(this)");
        r4.append(r7);
        throw new UnknownServiceException(r4.toString());
    L8:
        r3 = null;
        goto L9
    }

    public final boolean connectionFailed(@NotNull IOException r4) {
        Intrinsics.checkNotNullParameter(r4, "e");
        this.isFallback = true;
        if (this.isFallbackPossible == true) goto L6;
    L4:
        return false;
    L6:
        if ((r4 instanceof ProtocolException) == true) goto L4;
        if ((r4 instanceof InterruptedIOException) == true) goto L4;
        if ((r4 instanceof SSLHandshakeException) == false) goto L17;
        if ((r4.getCause() instanceof CertificateException) == true) goto L4;
    L17:
        if ((r4 instanceof SSLPeerUnverifiedException) == true) goto L4;
        if ((r4 instanceof SSLException) == false) goto L4;
        return true;
    }
}
