package org.conscrypt;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLEngine;
import javax.net.ssl.SSLSocket;

/* JADX INFO: loaded from: classes12.dex */
final class ApplicationProtocolSelectorAdapter {
    private final SSLEngine engine;
    private final ApplicationProtocolSelector selector;
    private final SSLSocket socket;

    ApplicationProtocolSelectorAdapter(SSLEngine r2, ApplicationProtocolSelector r3) {
        this.engine = (SSLEngine) Preconditions.checkNotNull(r2, "engine");
        this.socket = null;
        this.selector = (ApplicationProtocolSelector) Preconditions.checkNotNull(r3, "selector");
    }

    ApplicationProtocolSelectorAdapter(SSLSocket r2, ApplicationProtocolSelector r3) {
        this.socket = (SSLSocket) Preconditions.checkNotNull(r2, "socket");
        this.selector = (ApplicationProtocolSelector) Preconditions.checkNotNull(r3, "selector");
    }

    int selectApplicationProtocol(byte[] r6) {
        if (r6 != null) goto L5;
    L22:
        return -1;
    L5:
        if (r6.length == 0) goto L22;
        List<String> r7 = Arrays.asList(SSLUtils.decodeProtocols(r6));
        SSLEngine r1 = this.engine;
        if (r1 == null) goto L10;
        String r2 = this.selector.selectApplicationProtocol(r1, r7);
    L11:
        if (r2 == null) goto L22;
        if (r2.isEmpty() == true) goto L22;
        int r3 = 0;
        Iterator<String> r8 = r7.iterator();
    L17:
        if (r8.hasNext() == false) goto L22;
        String r4 = r8.next();
        if (r2.equals(r4) == true) goto L20;
        r3 = r3 + (r4.length() + 1);
        goto L17
    L20:
        return r3;
    L10:
        r2 = this.selector.selectApplicationProtocol(this.socket, r7);
        goto L11
    }
}
