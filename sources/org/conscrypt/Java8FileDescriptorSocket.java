package org.conscrypt;

import java.io.IOException;
import java.net.InetAddress;
import java.net.Socket;
import java.util.List;
import java.util.function.BiFunction;
import javax.net.ssl.SSLSocket;

/* JADX INFO: loaded from: classes12.dex */
final class Java8FileDescriptorSocket extends ConscryptFileDescriptorSocket {
    private BiFunction<SSLSocket, List<String>, String> selector;

    Java8FileDescriptorSocket(String r1, int r2, InetAddress r3, int r4, SSLParametersImpl r5) throws IOException {
        super(r1, r2, r3, r4, r5);
    }

    Java8FileDescriptorSocket(String r1, int r2, SSLParametersImpl r3) throws IOException {
        super(r1, r2, r3);
    }

    Java8FileDescriptorSocket(InetAddress r1, int r2, InetAddress r3, int r4, SSLParametersImpl r5) throws IOException {
        super(r1, r2, r3, r4, r5);
    }

    Java8FileDescriptorSocket(InetAddress r1, int r2, SSLParametersImpl r3) throws IOException {
        super(r1, r2, r3);
    }

    Java8FileDescriptorSocket(Socket r1, String r2, int r3, boolean r4, SSLParametersImpl r5) throws IOException {
        super(r1, r2, r3, r4, r5);
    }

    Java8FileDescriptorSocket(SSLParametersImpl r1) throws IOException {
        super(r1);
    }

    private static ApplicationProtocolSelector toApplicationProtocolSelector(final BiFunction<SSLSocket, List<String>, String> r1) {
        if (r1 != null) goto L5;
        return null;
    L5:
        return new AnonymousClass1(r1);
    }

    @Override // javax.net.ssl.SSLSocket
    public BiFunction<SSLSocket, List<String>, String> getHandshakeApplicationProtocolSelector() {
        return this.selector;
    }

    @Override // javax.net.ssl.SSLSocket
    public void setHandshakeApplicationProtocolSelector(BiFunction<SSLSocket, List<String>, String> r1) {
        this.selector = r1;
        setApplicationProtocolSelector(toApplicationProtocolSelector(r1));
    }
}
